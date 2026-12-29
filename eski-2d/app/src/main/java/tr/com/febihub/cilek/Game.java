package tr.com.febihub.cilek;

import java.util.*;
import java.util.function.Supplier;

/** Cilek Hanedani oyun motoru. Android'e bagimli degildir; zaman disaridan (tick) verilir. */
public class Game {
    public static final int TOOL_COST = 10;
    public static final long MERCHANT_XP_REQ = 2000;
    public static final String[] HAZARDS = {"weed", "lizard", "snake", "mosquito"};

    public static class Tile { public int state = 2; public String hazard; public long ts, readyAt, cleanEnd; }
    public static class Prod {
        public int level = 1, storage, maxStorage = 5; public boolean auto, autoCollect, upgrading;
        public long produceEnd, upgradeEnd, upgradeTotal; public String upgradeType = "";
    }
    public static class Order { public String type, deal = "normal"; public int amount; public long reward, xp; public double flood = 1.0; }
    public static class MItem { public String id; public int price; }
    public static class Quest {
        public String type, text, title, desc, chkT, chkId, resource;
        public long target, current;
        public Map<String, Long> reward = new LinkedHashMap<>();
        public Map<String, Long> supply;
    }

    public final Random rnd;
    public Game() { this(new Random()); }
    public Game(Random r) { rnd = r; }

    // ---- durum ----
    public long now, money = 100, xp = 0, harvestCount, startedAt, lastSave;
    public int rank = 0, landRights = 5, buyMode = 1, refreshesLeft, questIndex;
    public Map<String, Long> inv = new LinkedHashMap<>();
    public List<Tile> farm = new ArrayList<>();
    public Map<String, Integer> skills = new HashMap<>();
    public Map<String, Prod> prods = new LinkedHashMap<>();
    public List<Order> orders = new ArrayList<>();
    public long orderRefreshAt, nextMerchantTime, questRerollAt, lastWeedCheck;
    public String merchantState = "away";
    public List<MItem> merchantItems = new ArrayList<>();
    public Quest quest;
    public List<String> recentQ = new ArrayList<>();
    public boolean shownNoTool, endShown, haptic = true;
    /** Ogretici: 0 karsilama, 1..7 adimlar, 10 bitti/atlandi. Eski kayitlar 10 sayilir. */
    public int tutorialStep = 10;
    public int sfxVol = 50;

    // ---- UI olay kuyrugu ----
    public final List<String> sfx = new ArrayList<>(), msgs = new ArrayList<>(), fx = new ArrayList<>();
    private void snd(String s) { sfx.add(s); }
    private void msg(String s) { msgs.add(s); }

    // ================= yardimcilar =================
    public long inv(String k) { Long v = inv.get(k); return v == null ? 0 : v; }
    public void addInv(String k, long n) { inv.put(k, inv(k) + n); }
    public int sk(String id) { Integer v = skills.get(id); return v == null ? 0 : v; }
    public int totalCells() { return farm.size(); }
    public int prodLevel(String id) { Prod p = prods.get(id); return p == null ? 0 : p.level; }

    public long marketBase() { return 20 + 2L * Math.max(1, totalCells()); }
    private static double rawValue(String k) {
        switch (k) { case "strawberry": return 1.2; case "flour": return 0.8; case "milk": return 1.5; case "sugar": return 0.5; case "ice": return 0.3;
            case "seed": return 0.4; case "tool": return 0.35; default: return -1; }
    }
    /** Urun degeri = girdi maliyeti x1.35 (tarif arazi sayisiyla olceklendigi icin deger de olceklenir). */
    public double valueMult(String k) {
        double r = rawValue(k); if (r >= 0) return r;
        for (Defs.Building b : Defs.BUILDINGS) if (b.product.equals(k)) {
            double v = 0; for (int i = 0; i < b.recipeKeys.length; i++) v += baseAmt(b, i) * valueMult(b.recipeKeys[i]);
            return 1.35 * v / b.output;
        }
        return 1;
    }
    public long itemValue(String k) { return Math.max(1, Math.round(marketBase() * valueMult(k))); }
    public int seedCost(int amount) {
        int base = Math.min(120, 10 + totalCells() / 2);
        return Math.max(3, (int) Math.floor(base * (1 - 0.015 * sk("cheap_seed")))) * amount;
    }
    public long landCost() { return (long) Math.floor(100 * Math.pow(1.08, Math.max(0, totalCells() - 1))); }

    public void addMoney(long v) { money += v; if (v > 0) track("money_gained", v); }
    public void addXp(long v) {
        int xl = sk("xp_boost");
        if (xl > 0 && v > 0) v = (long) Math.ceil(v * (1 + 0.015 * xl));
        xp += v; track("xp_gained", v); updateLandRights();
    }
    public void updateLandRights() {
        int limit = 5;
        for (int lands = 10; lands <= 100; lands += 5) {
            long req = (long) Math.floor(500000 * Math.pow((lands - 5) / 95.0, 2));
            if (xp >= req) limit = lands; else break;
        }
        if (limit > landRights) landRights = limit;
    }

    // ================= yeni oyun =================
    public static Game newGame(long now, Random r) {
        Game g = new Game(r);
        g.now = now; g.startedAt = now; g.lastSave = now; g.tutorialStep = 0;
        for (Defs.Item it : Defs.ITEMS) g.inv.put(it.id, 0L);
        g.inv.put("tool", 1L); g.inv.put("seed", 3L);
        Tile t = new Tile(); t.state = 1; t.hazard = "weed"; t.ts = now; g.farm.add(t);
        g.orderRefreshAt = now + 300000;
        g.fillOrders();
        g.quest = g.nextQuest(0);
        return g;
    }

    // ================= tarla =================
    public long growTime() { return (long) (8000 * Math.pow(0.95, sk("grow"))); }
    public int cleanSeconds() { int l = sk("clean"); return l > 0 ? Math.max(2, 12 - l * 2) : 12; }
    public long weedLimit() { return 20000 + 25000L * sk("auto_clean"); }

    private void setState(int i, int st) { Tile t = farm.get(i); t.state = st; t.ts = now; }
    private void plantTile(int i) {
        setState(i, 3); farm.get(i).readyAt = now + growTime(); track("plant_seed", 1);
    }
    private void finishClean(int i) {
        long m = 8 + xp / 500 + rank * 3L, x = 3 + rank;
        addXp(x); addMoney(m); track("clean_land", 1);
        Tile t = farm.get(i); t.hazard = null; t.cleanEnd = 0; setState(i, 2);
        if (i == 0 && tutorialStep == 1) tutorialStep = 2;
    }

    /** Bir kareye dokunma. Donus: yapilan islem (UI icin), yoksa null. */
    public String tapTile(int i) {
        if (tutorialStep > 0 && tutorialStep < 10) {
            boolean ok = (tutorialStep == 1 || tutorialStep == 5 || tutorialStep == 7) && i == 0;
            if (!ok) return null;
        }
        String r = tapTileInner(i);
        if (r != null && i == 0) {
            if (tutorialStep == 5 && r.equals("plant")) tutorialStep = 6;
            else if (tutorialStep == 7 && r.equals("harvest")) tutorialStep = 10;
        }
        return r;
    }
    public void skipTutorial() {
        tutorialStep = 10; questIndex = 6;
        if (inv("tool") < 2) inv.put("tool", 2L);
        if (inv("seed") < 5) inv.put("seed", 5L);
        quest = nextQuest(6); syncQuest();
    }
    private String tapTileInner(int i) {
        if (i < 0 || i >= farm.size()) return null;
        Tile t = farm.get(i);
        if (t.state == 1) {
            if (inv("tool") > 0) {
                addInv("tool", -1); snd("normal"); finishClean(i); return "clean";
            }
            snd("error");
            t.state = 5; t.cleanEnd = now + cleanSeconds() * 1000L; t.ts = now;
            if (!shownNoTool) { shownNoTool = true; msg("Aletin yok, tarla elle temizleniyor. Alet almak süreyi kısaltır."); }
            return "manual";
        }
        if (t.state == 2) {
            if (inv("seed") > 0) {
                snd("normal");
                if (rnd.nextDouble() < 0.02 * sk("seed_saver")) fx.add(i + "|Tohum kurtarıldı"); else addInv("seed", -1);
                plantTile(i); return "plant";
            }
            snd("error"); msg("Tohumun yok. Yukarıdaki + Tohum butonuyla satın al."); return "noseed";
        }
        if (t.state == 4) {
            int bonus = 0, h = sk("harvest_boost");
            if (h == 1) bonus = 1; else if (h == 2) bonus = 2; else if (h >= 3) bonus = 4;
            snd("coin");
            long got = 1 + bonus;
            if (rnd.nextDouble() < 0.015 * sk("lucky_harvest")) { got *= 2; fx.add(i + "|Şanslı! x2"); }
            addInv("strawberry", got);
            int hg = sk("harvest_gold");
            if (hg > 0) addMoney(Math.max(1, Math.round(marketBase() * 0.015 * hg)));
            addXp(5); harvestCount++; track("harvest_strawberry", 1);
            setState(i, 2);
            if (bonus > 0) fx.add(i + "|+" + got);
            return "harvest";
        }
        return null;
    }
    public int plantAll() {
        if (sk("plant_all") < 1) return 0;
        int empty = 0; for (Tile t : farm) if (t.state == 2) empty++;
        if (empty == 0) { msg("Ekilecek boş alan yok."); return 0; }
        long need = empty - inv("seed");
        if (need > 0) {
            int cost = seedCost((int) need);
            if (money < cost) { snd("error"); msg("Hepsini ekmek için " + need + " tohum eksik, paran yetmiyor."); return 0; }
            addMoney(-cost); addInv("seed", need); track("spend", cost);
            msg(need + " tohum satın alındı (-" + cost + ").");
        }
        int n = 0;
        for (int i = 0; i < farm.size(); i++) if (farm.get(i).state == 2) { if ("plant".equals(tapTile(i))) n++; }
        snd("click"); return n;
    }
    public int harvestAll() {
        if (sk("harvest_all") < 1) return 0;
        int n = 0; for (int i = 0; i < farm.size(); i++) if (farm.get(i).state == 4) { tapTile(i); n++; }
        snd("click"); return n;
    }
    public int cleanAll() {
        if (sk("clean_all") < 1) return 0;
        int n = 0; for (int i = 0; i < farm.size(); i++) if (farm.get(i).state == 1) { tapTile(i); n++; }
        snd("click"); return n;
    }
    public int buyAmount(int unit) {
        if (sk("quick_buy") < 1) return 1;
        return buyMode <= 0 ? 100 : buyMode;
    }
    public boolean buySeed() {
        int unit = seedCost(1), amt = buyAmount(unit);
        if (amt <= 0 || money < (long) unit * amt) { snd("error"); return false; }
        snd("coin"); long cost = (long) unit * amt; addMoney(-cost); addInv("seed", amt); track("spend", cost); return true;
    }
    public boolean buyTool() {
        int amt = buyAmount(TOOL_COST);
        if (amt <= 0 || money < (long) TOOL_COST * amt) { snd("error"); return false; }
        snd("coin"); long cost = (long) TOOL_COST * amt; addMoney(-cost); addInv("tool", amt); track("spend", cost); return true;
    }
    public boolean buyLand() {
        if (totalCells() >= landRights) { snd("error"); msg("Arazi sınırına ulaştın. XP kazandıkça sınır artar."); return false; }
        long c = landCost();
        if (money < c) { snd("error"); return false; }
        snd("coin"); addMoney(-c);
        Tile t = new Tile(); t.state = 2; t.ts = now; farm.add(t); track("own_land", 1); return true;
    }
    /** Bir sonraki arazi limiti icin gereken XP (0 = sinir yok). */
    public long nextLandXp() {
        if (landRights >= 100) return 0;
        return (long) Math.floor(500000 * Math.pow((landRights + 5 - 5) / 95.0, 2));
    }

    // ================= uretim =================
    public Defs.Building[] unlockedBuildings() { return Defs.BUILDINGS; }
    /** Cilek ihtiyaci ciftlikle birlikte buyur: 5 arazide x1, 100 arazide x3,75 (erken oyun hafif, gec oyun agir). */
    public double strawScale() { return 1 + 2.75 * (Math.min(100, Math.max(5, totalCells())) - 5) / 95.0; }
    public int baseAmt(Defs.Building b, int idx) {
        int a = b.recipeAmts[idx];
        return b.recipeKeys[idx].equals("strawberry") ? (int) Math.round(a * strawScale()) : a;
    }
    public int recipeCost(Defs.Building b, int idx) {
        int base = baseAmt(b, idx); Prod p = prods.get(b.id); if (p == null) return base;
        int red = (int) Math.floor(base * (0.03 * (p.level - 1) + 0.01 * sk("recipe_saver")));
        return Math.max(1, base - red);
    }
    public long upgradeTime(String id, int level) {
        long base;
        switch (id) { case "jam_factory": base = 20000; break; case "milk_factory": base = 30000; break; case "juice_bar": base = 45000; break;
            case "bakery": base = 75000; break; case "icecream_shop": base = 120000; break; case "candy_factory": base = 180000; break; default: base = 30000; }
        double t = base * Math.pow(level, 1.1);
        int bl = sk("builder"); if (bl > 0) t *= Math.pow(0.95, bl);
        return (long) Math.floor(t);
    }
    private long upDisc(double n) { return Math.max(1, (long) Math.ceil(n * (1 - 0.015 * sk("upgrade_saver")))); }
    public long upMoney(Defs.Building b, Prod p) { return upDisc((double) b.upMoney * p.level); }
    public long upItemAmt(Defs.Building b, Prod p) { return upDisc((double) b.upItemAmt * p.level * (b.id.equals("jam_factory") && p.level >= 15 ? 2 : 1)); }
    public long upRawAmt(Defs.Building b, Prod p) { return upDisc((double) b.upRawAmt * p.level * (b.id.equals("jam_factory") && p.level >= 15 ? 2 : 1)); }
    public long storageCost(Prod p) { return 200 + (p.maxStorage / 5) * 100L; }

    public String buildLock(Defs.Building b) {
        if (prods.containsKey(b.id)) return null;
        if (rank < b.rank) return Defs.RANKS[b.rank].name + " rütbesi gerekli";
        if (xp < b.xp) return b.xp + " XP gerekli";
        return null;
    }
    public boolean build(String id) {
        Defs.Building b = Defs.building(id);
        if (b == null || buildLock(b) != null || money < b.cost || (b.buildItem != null && inv(b.buildItem) < b.buildAmt)) { snd("error"); return false; }
        snd("high"); addMoney(-b.cost); if (b.buildItem != null) addInv(b.buildItem, -b.buildAmt); prods.put(id, new Prod()); track("build_" + id, 1); injectOrder(b.product); return true;
    }
    public boolean startProduction(String id, boolean isAuto) {
        Defs.Building b = Defs.building(id); Prod p = prods.get(id);
        if (b == null || p == null || p.produceEnd > 0 || p.upgrading) return false;
        if (p.storage >= p.maxStorage && !p.autoCollect) { if (!isAuto) msg("Depo dolu, önce tedarik et."); return false; }
        for (int i = 0; i < b.recipeKeys.length; i++)
            if (inv(b.recipeKeys[i]) < recipeCost(b, i)) { if (!isAuto) { msg("Malzeme yetersiz."); snd("error"); } return false; }
        for (int i = 0; i < b.recipeKeys.length; i++) addInv(b.recipeKeys[i], -recipeCost(b, i));
        double time = b.baseTime * (1 - 0.025 * sk("master"));
        for (int i = 1; i < p.level; i++) time *= 0.9;
        p.produceEnd = now + (long) time; if (!isAuto) snd("click");
        return true;
    }
    public void collect(String id) {
        Defs.Building b = Defs.building(id); Prod p = prods.get(id); if (p == null || p.storage <= 0) return;
        snd("coin"); addInv(b.product, p.storage); p.storage = 0;
    }
    public void toggleAuto(String id) { Prod p = prods.get(id); if (p != null && p.level >= 10) { p.auto = !p.auto; snd("click"); } }
    public void toggleAutoCollect(String id) { Prod p = prods.get(id); if (p != null && p.level >= 5) {
            if (!p.autoCollect && p.maxStorage < 50) { snd("error"); msg("Oto tedarik için önce depoyu en üst seviyeye (50) yükselt. Şu an: " + p.maxStorage + "/50"); return; }
            p.autoCollect = !p.autoCollect; snd("click"); } }
    public boolean startUpgrade(String id, String type) {
        Defs.Building b = Defs.building(id); Prod p = prods.get(id);
        if (b == null || p == null || p.upgrading) return false;
        if (p.produceEnd > 0) { msg("Önce üretim tamamlanmalı."); return false; }
        long time = upgradeTime(id, p.level);
        if (type.equals("level")) {
            if (p.level >= 10) return false;
            long cost = upMoney(b, p), ia = upItemAmt(b, p), ra = upRawAmt(b, p);
            if (money < cost || inv(b.upItem) < ia || inv(b.upRaw) < ra) { snd("error"); msg("Kaynak yetmiyor."); return false; }
            addMoney(-cost); addInv(b.upItem, -ia); addInv(b.upRaw, -ra);
        } else {
            if (p.maxStorage >= 50) return false;
            long cost = storageCost(p);
            if (money < cost) { snd("error"); msg("Para yetmiyor."); return false; }
            addMoney(-cost);
        }
        snd("normal"); p.upgrading = true; p.upgradeType = type; p.upgradeEnd = now + time; p.upgradeTotal = time; return true;
    }
    public Set<String> neededMerchantGoods() {
        List<String> goods = Arrays.asList("flour", "milk", "sugar", "ice"); Set<String> need = new HashSet<>();
        for (int i = 0; i < Defs.BUILDINGS.length; i++) {
            Defs.Building b = Defs.BUILDINGS[i]; boolean owned = prods.containsKey(b.id);
            boolean next = !owned && rank >= b.rank && xp >= b.xp;
            if (!owned && !next) continue;
            need.addAll(Arrays.asList(b.recipeKeys));
            if (owned) { need.add(b.upItem); need.add(b.upRaw); }
        }
        Set<String> out = new LinkedHashSet<>(); for (String g : goods) if (need.contains(g)) out.add(g); return out;
    }

    // ================= siparisler =================
    public long orderRefreshSeconds() { return Math.min(600, 300 + xp / 200); }
    private String forcedOrderType;
    /** Elde fazla stok varsa piyasa doyar: birim fiyat duser (1 = tam fiyat, en az 0.15). */
    public double stockFactor(String type) {
        double ref;
        switch (type) { case "strawberry": ref = 250; break; case "jam": ref = 40; break; case "strawberry_milk": case "juice": ref = 30; break; case "icecream": ref = 15; break; default: ref = 20; }
        long st = inv(type); if (st <= ref) return 1;
        return Math.max(0.15, 1.0 / (1 + (st - ref) / (ref * 2)));
    }
    private void injectOrder(String type) {
        int idx = -1; for (int i = 0; i < orders.size(); i++) if (orders.get(i).type.equals("strawberry")) { idx = i; break; }
        if (!orders.isEmpty()) orders.remove(idx >= 0 ? idx : orders.size() - 1);
        forcedOrderType = type; fillOrders();
    }
    public int maxOrders() { int m = 3 + sk("order_slot"); if (xp > 5000) m = Math.max(m, 4); if (xp > 50000) m = Math.max(m, 5); return m; }
    public void fillOrders() {
        int max = maxOrders(); long amountCap = Math.min(500, 30 + (long) Math.sqrt(xp));
        while (orders.size() < max) {
            List<String> types = new ArrayList<>(); List<Double> w = new ArrayList<>();
            types.add("strawberry"); w.add(prods.size() <= 2 ? 14.0 : 6.0);
            double[][] cfg = {{0, 0}, {80, 50}, {80, 55}, {70, 45}, {90, 60}, {100, 70}};
            String[] ptype = {"jam", "strawberry_milk", "pie", "juice", "icecream", "candy"};
            String[] pbld = {"jam_factory", "milk_factory", "bakery", "juice_bar", "icecream_shop", "candy_factory"};
            for (int i = 0; i < ptype.length; i++) {
                Prod p = prods.get(pbld[i]); if (p == null) continue;
                double wt = i == 0 ? Math.max(10, 40 - p.level * 1.5) : (p.level < 5 ? cfg[i][0] : cfg[i][1]);
                types.add(ptype[i]); w.add(wt);
            }
            double total = 0; for (double d : w) total += d;
            double r = rnd.nextDouble() * total; String sel = "strawberry";
            for (int i = 0; i < types.size(); i++) { if (r < w.get(i)) { sel = types.get(i); break; } r -= w.get(i); }
            if (forcedOrderType != null && types.contains(forcedOrderType)) { sel = forcedOrderType; forcedOrderType = null; }
            else {
                List<String> missing = new ArrayList<>();
                for (String t : types) { boolean present = false; for (Order oo : orders) if (oo.type.equals(t)) present = true; if (!t.equals("strawberry") && !present) missing.add(t); }
                if (!missing.isEmpty() && rnd.nextDouble() < 0.75) sel = missing.get(rnd.nextInt(missing.size()));
            }
            long owned = inv(sel); int minReq = 3; long safeMax;
            if (sel.equals("strawberry")) {
                safeMax = Math.min(amountCap, Math.max(13, (long) Math.floor(owned * 0.4)));
                safeMax = Math.min(safeMax, 100);
            } else {
                int blv = 1; for (Defs.Building bb : Defs.BUILDINGS) if (bb.product.equals(sel)) blv = Math.max(1, prodLevel(bb.id));
                long levelCap = 2 + 2L * blv;    // Sv.1: en fazla 4, Sv.5: 12, Sv.10: 22
                safeMax = Math.min(amountCap, Math.max(levelCap, (long) Math.floor(owned * 0.4)));
                minReq = (int) Math.min(2, safeMax);
            }
            int amount = (int) (rnd.nextInt((int) (safeMax - minReq + 1)) + minReq);
            double mult = 0.95 + rnd.nextDouble() * 0.30;
            long unitBase = Math.max(2, (long) Math.floor(marketBase() * mult));
            long unit = (long) Math.floor(unitBase * valueMult(sel));
            double flood = stockFactor(sel); unit = Math.max(1, (long) Math.floor(unit * flood));
            long reward = amount * unit;
            reward = (long) Math.floor(reward * (1 + Defs.RANKS[rank].bonus + 0.01 * sk("sell_boost")));
            Order o = new Order(); o.type = sel; o.amount = amount; o.reward = reward; o.flood = flood;
            o.xp = Math.max(1, (long) Math.ceil(reward * 0.015 + Math.sqrt(reward) * 2));
            o.deal = mult * flood < 1.0 ? "bad" : (mult * flood >= 1.20 ? "good" : "normal");
            orders.add(o);
        }
    }
    public void deliverOrder(int i) {
        if (i < 0 || i >= orders.size()) return; Order o = orders.get(i);
        if (inv(o.type) < o.amount) { snd("error"); return; }
        snd("coin"); addInv(o.type, -o.amount); addMoney(o.reward); addXp(o.xp); orders.remove(i); track("sell_order", 1); fillOrders();
    }
    public void resetOrders() {
        List<Order> keep = new ArrayList<>(); for (Order o : orders) if (inv(o.type) >= o.amount) keep.add(o);
        orders = keep; fillOrders(); orderRefreshAt = now + orderRefreshSeconds() * 1000; refreshesLeft = sk("refresh_orders");
    }
    public boolean forceRefreshOrders() {
        if (refreshesLeft <= 0) return false; refreshesLeft--; orders.clear(); fillOrders(); snd("click"); return true;
    }

    // ================= tuccar =================
    public boolean merchantUnlocked() { return rank >= 1 && prods.containsKey("milk_factory"); }
    public long merchantWait() { return (long) (240000 * Math.pow(0.95, sk("han"))); }
    public void generateMerchantItems() {
        merchantItems = new ArrayList<>(); double[] ratio; 
        for (String type : neededMerchantGoods()) {
            double r = type.equals("flour") ? 0.8 : type.equals("sugar") ? 0.5 : type.equals("milk") ? 1.5 : 0.3;
            long p = (long) Math.ceil(marketBase() * r * (0.9 + rnd.nextDouble() * 0.2));
            p = Math.max(5, (long) Math.ceil(p * (1 - 0.02 * sk("merchant"))));
            MItem m = new MItem(); m.id = type; m.price = (int) p; merchantItems.add(m);
        }
    }
    public long callMerchantCost() {
        int l = Math.max(1, sk("merchant_call")); double[] f = {1, 0.75, 0.5};
        return Math.max(20, Math.round(marketBase() * 4 * f[Math.min(2, l - 1)] / 5.0) * 5);
    }
    public boolean callMerchant() {
        if (!merchantState.equals("away") || sk("merchant_call") < 1) return false;
        long c = callMerchantCost(); if (money < c) { snd("error"); return false; }
        addMoney(-c); nextMerchantTime = now; snd("coin"); return true;
    }
    public boolean buyMerch(String id, int qty) {
        if (!merchantState.equals("here")) return false;
        for (MItem m : merchantItems) if (m.id.equals(id)) {
            long total = (long) m.price * qty;
            if (qty <= 0 || money < total) { snd("error"); return false; }
            snd("coin"); addMoney(-total); addInv(id, qty); track("buy_merch", 1); return true;
        }
        return false;
    }

    // ================= beceri / rutbe =================
    public long skillCost(Defs.Skill s, int lvl) {
        double first = s.baseCost * 3.0;
        if (s.finalCost <= 0) return (long) Math.floor(first * Math.pow(1.8, lvl));
        if (s.maxLevel <= 1) return s.finalCost;
        return (long) Math.floor(first * Math.pow(s.finalCost / first, lvl / (double) (s.maxLevel - 1)));
    }
    public long skillXp(Defs.Skill s, int lvl) { return (long) s.baseXP * (lvl + 1); }
    public boolean buySkill(String id) {
        Defs.Skill s = Defs.skill(id); int l = sk(id); if (s == null || l >= s.maxLevel) return false;
        if (money < skillCost(s, l) || xp < skillXp(s, l)) { snd("error"); return false; }
        snd("high"); addMoney(-skillCost(s, l)); skills.put(id, l + 1);
        if (id.equals("refresh_orders")) refreshesLeft++;
        if (id.equals("han") && merchantState.equals("away")) nextMerchantTime = Math.min(nextMerchantTime, now + merchantWait());
        track("unlock_skill", 1); return true;
    }
    /** Rutbe icin yalnizca para + XP gerekir. Tek istisna Efsane: tum tesisler en ust seviyede (Sv.10). */
    public String rankLock() {
        if (rank >= 5) return null;
        if (rank + 1 == 5) for (Defs.Building b : Defs.BUILDINGS) { if (!prods.containsKey(b.id)) return b.name; if (prodLevel(b.id) < 10) return b.name + " (Sv.10)"; }
        return null;
    }
    public boolean rankUpReady() {
        if (rank >= 5 || rankLock() != null) return false;
        Defs.Rank r = Defs.RANKS[rank + 1];
        return money >= r.cost && xp >= r.xp;
    }
    public boolean buyRank() {
        if (rank >= 5 || rankLock() != null) { snd("error"); return false; }
        Defs.Rank r = Defs.RANKS[rank + 1];
        if (money < r.cost || xp < r.xp) { snd("error"); return false; }
        snd("high"); addMoney(-r.cost); rank++; return true;
    }

    // ================= gorevler =================
    private static final String[][][] QTXT = {
        /*0 harvest*/ {{"Büyük Hasat", "{n} kez çilek hasat et."}, {"Bereket Zamanı", "Tarlalardan {n} hasat yap."}, {"Sepetler Dolsun", "{n} çilek topla."}},
        /*1 plant*/ {{"Ekim Vakti", "{n} adet tohum ek."}, {"Yeşil Başlangıç", "Toprağa {n} tohum bırak."}},
        /*2 clean*/ {{"Zararlı Mücadelesi", "{n} kez ot veya zararlı temizle."}, {"Bahar Temizliği", "Tarlada {n} temizlik yap."}},
        /*3 money*/ {{"Ticari Hedef", "{n} altın kazan."}, {"Kasa Doldur", "Toplamda {n} altın gelir elde et."}},
        /*4 spend*/ {{"Yatırım Yap", "Tohum veya alet için {n} altın harca."}, {"Stok Yenile", "{n} altınlık tohum/alet al."}},
        /*5 order*/ {{"Hızlı Teslimat", "{n} siparişi teslim et."}, {"Müşteri Memnuniyeti", "{n} sipariş tamamla."}},
        /*6 merch*/ {{"Pazarlıkçı", "Gezgin Tüccardan {n} kez alışveriş yap."}, {"Tüccar Dostluğu", "Tüccardan {n} ürün kalemi satın al."}},
        /*7 xp*/ {{"Tecrübe Kazan", "{n} XP kazan."}, {"Usta Yolu", "Toplam {n} XP topla."}},
        /*8 skill*/ {{"Kişisel Gelişim", "Beceriler sekmesinden 1 geliştirme satın al."}},
        /*9 land*/ {{"Toprak Ağası", "Yeni bir arazi satın al."}}
    };
    private String[] qt(int k, long n) { String[] a = QTXT[k][rnd.nextInt(QTXT[k].length)]; return new String[]{a[0], a[1].replace("{n}", String.valueOf(n))}; }

    private List<String> usableGoods() {
        List<String> g = new ArrayList<>(); g.add("strawberry");
        if (prods.containsKey("milk_factory") || prods.containsKey("bakery")) g.add("milk");
        if (prods.containsKey("juice_bar") || prods.containsKey("icecream_shop") || prods.containsKey("candy_factory")) g.add("sugar");
        if (prods.containsKey("bakery")) g.add("flour");
        if (prods.containsKey("icecream_shop")) g.add("ice");
        return g;
    }
    private Map<String, Long> mkReward(double v, String bias) {
        long val = Math.max(20, Math.round(v)); Map<String, Long> r = new LinkedHashMap<>();
        String roll = bias != null ? bias : new String[]{"gold", "gold", "xp", "goods"}[rnd.nextInt(4)];
        if (roll.equals("xp")) { r.put("money", Math.max(5, Math.round(val * 0.4 / 5) * 5)); r.put("xp", Math.max(5, Math.round(val * 0.35))); }
        else if (roll.equals("goods")) {
            List<String> o = usableGoods(); String k = o.get(rnd.nextInt(o.size()));
            r.put(k, Math.max(1, (long) Math.floor(val * 0.7 / itemValue(k)))); r.put("money", Math.max(5, Math.round(val * 0.3 / 5) * 5));
        } else r.put("money", Math.max(5, Math.round(val / 5.0) * 5));
        return r;
    }
    private Quest mk(String type, String text, long target, double value, String[] tx, String bias) {
        Quest q = new Quest(); q.type = type; q.text = text; q.target = target; q.title = tx[0]; q.desc = tx[1]; q.reward = mkReward(value, bias); return q;
    }
    private Quest fixed(String type, String text, long target, String title, String desc, Map<String, Long> reward) {
        Quest q = new Quest(); q.type = type; q.text = text; q.target = target; q.title = title; q.desc = desc; q.reward = reward; return q;
    }
    private static Map<String, Long> rw(Object... kv) { Map<String, Long> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], ((Number) kv[i + 1]).longValue()); return m; }

    private static class PoolItem { String id; int w; Supplier<Quest> fn; PoolItem(String i, int w, Supplier<Quest> f) { id = i; this.w = w; fn = f; } }

    public Quest nextQuest(int index) {
        if (index == 0) return fixed("clean_land", "Tarlayı Temizle", 1, "Hoşgeldin", "Çiftçiliğe başlamak için önce tarlanı temizle.", rw("seed", 1, "tool", 1));
        if (index == 1) return fixed("plant_seed", "Tohum Ek", 1, "İlk Ekim", "Temiz toprağa tohum ek.", rw("tool", 1, "money", 10));
        if (index == 2) return fixed("harvest_strawberry", "İlk Hasat", 1, "Hasat Zamanı", "Çileklerin olgunlaştı, topla.", rw("money", 20, "seed", 2));
        if (index == 3) return fixed("money_gained", "Sermaye Yap", 50, "Ticaret", "Çilek satarak veya temizleyerek 50 altın biriktir.", rw("seed", 5));
        if (index == 4) { Quest q = fixed("own_land", "Yeni Arazi", 2, "Genişleme", "Yeni bir arazi satın al.", rw("tool", 5, "money", 50)); q.chkT = "land"; return q; }
        if (index == 5) return fixed("harvest_strawberry", "Çiftçilik", 10, "Rutin İşler", "10 çilek hasat et.", rw("money", 50, "seed", 5));

        final long U = marketBase(); final long cap = Math.max(5, totalCells()); final int dm = Math.min(6, 2 + index / 15);
        List<Defs.Building> owned = new ArrayList<>(); for (Defs.Building b : Defs.BUILDINGS) if (prods.containsKey(b.id)) owned.add(b);
        // kilometre tasi: siradaki bina (zorunlu degil, havuza girer; pahali tesis gorev akisini kilitlemez)
        Supplier<Quest> buildQ = null;
        for (int i = 0; i < Defs.BUILDINGS.length; i++) {
            final Defs.Building b = Defs.BUILDINGS[i]; if (prods.containsKey(b.id)) continue;
            if (rank >= b.rank && xp >= b.xp) {
                buildQ = () -> {
                    Quest q = mk("build_" + b.id, "Tesis Kur: " + b.name, 1, Math.min(b.cost * 0.8, U * 80), new String[]{"Sanayi Devrimi", "Yeni bir tesis kur: " + b.name}, "xp");
                    q.chkT = "build"; q.chkId = b.id; return q;
                };
            }
            break;
        }
        List<PoolItem> pool = new ArrayList<>();
        if (buildQ != null) pool.add(new PoolItem("build", 12, buildQ));
        pool.add(new PoolItem("harvest", 10, () -> { long n = Math.min(150, cap * dm); return mk("harvest_strawberry", "Hasat", n, n * U * 0.35, qt(0, n), null); }));
        pool.add(new PoolItem("plant", 7, () -> { long n = Math.min(150, cap * dm); return mk("plant_seed", "Ekim", n, n * U * 0.25, qt(1, n), null); }));
        pool.add(new PoolItem("clean", 6, () -> { long n = Math.min(60, Math.max(5, cap * dm / 2)); return mk("clean_land", "Temizlik", n, n * U * 0.5, qt(2, n), null); }));
        if (money >= landCost() && totalCells() < landRights)
            pool.add(new PoolItem("land", 12, () -> { Quest q = mk("own_land", "Yeni Arazi", totalCells() + 1, U * 6, qt(9, 1), "goods"); q.chkT = "land"; return q; }));
        pool.add(new PoolItem("money", 6, () -> { long n = Math.round(cap * U * dm * 1.5 / 10) * 10; return mk("money_gained", "Ticari Hedef", n, n * 0.12, qt(3, n), null); }));
        pool.add(new PoolItem("spend", 5, () -> { long n = (long) seedCost(1) * cap * dm; return mk("spend", "Yatırım", n, n * 0.25, qt(4, n), null); }));
        pool.add(new PoolItem("xp", 5, () -> { long n = Math.max(100, Math.round(xp * 0.04 + cap * dm * 20)); return mk("xp_gained", "Tecrübe", n, n * 0.8, qt(7, n), "gold"); }));
        if (xp >= 100) pool.add(new PoolItem("order", 9, () -> { long n = Math.min(8, 2 + index / 15); return mk("sell_order", "Teslimat", n, n * U, qt(5, n), null); }));
        if (merchantUnlocked() && !neededMerchantGoods().isEmpty())
            pool.add(new PoolItem("merch", 5, () -> { long n = Math.min(10, 2 + index / 15); return mk("buy_merch", "Pazarlık", n, n * U * 0.6, qt(6, n), null); }));
        for (Defs.Building b : owned) {
            final String pk = b.product, pn = Defs.itemName(pk); final long iv = itemValue(pk); final int lv = prodLevel(b.id);
            pool.add(new PoolItem("prod_" + pk, 8, () -> { long n = (2 + dm) * (lv > 5 ? 3 : 1);
                return mk("produce_" + pk, "Sanayi Üretimi", n, n * iv * 0.25, new String[]{"Sanayi Üretimi", n + " adet " + pn + " üret."}, null); }));
            pool.add(new PoolItem("supply_" + pk, 7, () -> { long n = 3 + dm * 2L;
                Quest q = mk("supply", "Kooperatif Siparişi", n, n * iv * 1.3, new String[]{"Kooperatif Siparişi", "Kooperatif " + n + " adet " + pn + " istiyor. Stoğundan teslim et."}, "gold");
                q.chkT = "hold"; q.chkId = pk; q.supply = rw(pk, n); return q; }));
        }
        List<Defs.Building> lv = new ArrayList<>(), low = new ArrayList<>();
        for (Defs.Building b : owned) if (prodLevel(b.id) < 10) { lv.add(b); if (prodLevel(b.id) < 5) low.add(b); }
        if (!lv.isEmpty()) {
            List<Defs.Building> src = low.isEmpty() ? lv : low; final Defs.Building b = src.get(rnd.nextInt(src.size()));
            pool.add(new PoolItem("level", low.isEmpty() ? 5 : 14, () -> { int L = prodLevel(b.id) + 1;
                Quest q = mk("upgrade_lvl", b.name + " Sv." + L, L, b.upMoney * (L - 1) * 0.8, new String[]{"Tadilat Vakti", b.name + " binasını Sv." + L + " yap."}, "goods");
                q.chkT = "level"; q.chkId = b.id; return q; }));
        }
        List<String> hk = new ArrayList<>(); hk.add("strawberry"); for (Defs.Building b : owned) hk.add(b.product);
        hk.removeIf(k -> inv(k) < 20);
        if (!hk.isEmpty()) { final String k = hk.get(rnd.nextInt(hk.size()));
            pool.add(new PoolItem("hold", 3, () -> { long n = (long) Math.floor(inv(k) * 1.3) + 10;
                Quest q = mk("hold_check", "Stokçu", n, n * itemValue(k) * 0.2, new String[]{"Stokçu", "Envanterinde " + n + " adet " + Defs.itemName(k) + " biriktir."}, null);
                q.chkT = "hold"; q.chkId = k; q.resource = k; return q; })); }
        boolean anySkill = false; for (Defs.Skill s : Defs.SKILLS) if (sk(s.id) < s.maxLevel) anySkill = true;
        if (money > 1500 && anySkill) pool.add(new PoolItem("skill", 3, () -> mk("unlock_skill", "Gelişim", 1, U * 8, qt(8, 1), null)));

        List<PoolItem> cand = new ArrayList<>();
        for (PoolItem p : pool) if (!recentQ.contains(p.id.split("_")[0])) cand.add(p);
        if (cand.size() < 2) cand = pool;
        double tw = 0; for (PoolItem p : cand) tw += p.w;
        double r = rnd.nextDouble() * tw; PoolItem pick = cand.get(0);
        for (PoolItem p : cand) { if (r < p.w) { pick = p; break; } r -= p.w; }
        recentQ.add(pick.id.split("_")[0]); while (recentQ.size() > 3) recentQ.remove(0);
        return pick.fn.get();
    }

    public void track(String type, long n) {
        if (quest == null || quest.chkT != null) return;
        if (quest.type.equals(type)) { quest.current = Math.min(quest.target, quest.current + n); }
    }
    public void syncQuest() {
        Quest q = quest; if (q == null || q.chkT == null) return;
        switch (q.chkT) {
            case "land": q.current = Math.min(q.target, totalCells()); break;
            case "level": q.current = Math.min(q.target, prodLevel(q.chkId)); break;
            case "hold": q.current = Math.min(q.target, inv(q.chkId)); break;
            case "build": q.current = prods.containsKey(q.chkId) ? q.target : 0; break;
        }
    }
    public boolean questReady() { return quest != null && quest.current >= quest.target; }
    public boolean claimQuest() {
        if (!questReady()) return false;
        if (quest.supply != null) {
            for (Map.Entry<String, Long> e : quest.supply.entrySet()) if (inv(e.getKey()) < e.getValue()) { snd("error"); msg("Teslim için stoğun yetersiz."); return false; }
            for (Map.Entry<String, Long> e : quest.supply.entrySet()) addInv(e.getKey(), -e.getValue());
        }
        snd("high");
        for (Map.Entry<String, Long> e : quest.reward.entrySet()) {
            if (e.getKey().equals("money")) addMoney(e.getValue()); else if (e.getKey().equals("xp")) addXp(e.getValue()); else addInv(e.getKey(), e.getValue());
        }
        if (tutorialStep == 3) tutorialStep = 4;
        questIndex++; quest = nextQuest(questIndex); syncQuest(); return true;
    }
    public boolean canReroll() { return questIndex >= 6 && !questReady(); }
    public long rerollLeftMs() { return Math.max(0, questRerollAt - now); }
    public boolean rerollQuest() {
        if (!canReroll() || now < questRerollAt) { snd("error"); return false; }
        questRerollAt = now + 240000 - 30000L * sk("quest_master"); quest = nextQuest(questIndex); syncQuest(); snd("click"); return true;
    }

    // ================= ana dongu =================
    public void tick(long t) {
        // uygulama arka planda uzun sure donduysa gecen sureyi cevrimdisi say
        if (now > 0 && t - now > 30000) { lastSave = now; processOffline(t); }
        now = t; lastSave = t;
        for (int i = 0; i < farm.size(); i++) {
            Tile tile = farm.get(i);
            if (tile.state == 3 && now >= tile.readyAt) setState(i, 4);
            else if (tile.state == 5 && now >= tile.cleanEnd) finishClean(i);
        }
        if (tutorialStep == 6 && !farm.isEmpty() && farm.get(0).state == 4) tutorialStep = 7;
        boolean tut = tutorialStep > 0 && tutorialStep < 10;
        if (!tut && now - lastWeedCheck >= 5000) {
            lastWeedCheck = now;
            for (int i = 0; i < farm.size(); i++) {
                Tile tile = farm.get(i);
                if (tile.state == 2 && now - tile.ts > weedLimit() && rnd.nextDouble() < 0.6) { tile.hazard = HAZARDS[rnd.nextInt(4)]; setState(i, 1); }
            }
        }
        for (Defs.Building b : Defs.BUILDINGS) {
            Prod p = prods.get(b.id); if (p == null) continue;
            if (p.upgrading) {
                if (now >= p.upgradeEnd) {
                    p.upgrading = false;
                    if (p.upgradeType.equals("level")) { p.level++; track("upgrade_building", 1); } else p.maxStorage += 5;
                    snd("high"); msg(b.name + (p.upgradeType.equals("level") ? " seviye atladı!" : " deposu genişledi!"));
                }
                continue;
            }
            if (p.produceEnd > 0) {
                if (now >= p.produceEnd) {
                    p.produceEnd = 0;
                    boolean dbl = rnd.nextDouble() < 0.01 * sk("double_prod") && (p.autoCollect || p.storage + 2 * b.output <= p.maxStorage);
                    int out = b.output * (dbl ? 2 : 1);
                    if (p.autoCollect) addInv(b.product, out); else { p.storage = Math.min(p.maxStorage, p.storage + out); if (!p.auto) snd("high"); }
                    addXp(5 + 3L * sk("xp_prod")); track("produce_" + b.product, out); track("produce", out);
                    if (p.auto) startProduction(b.id, true);
                }
            } else if (p.auto) startProduction(b.id, true);
        }
        if (now >= orderRefreshAt) resetOrders();
        if (merchantUnlocked()) {
            if (nextMerchantTime == 0) nextMerchantTime = now + merchantWait();
            if (merchantState.equals("away") && now >= nextMerchantTime) {
                merchantState = "here"; nextMerchantTime = now + 120000; generateMerchantItems(); if (!merchantItems.isEmpty()) snd("high");
            } else if (merchantState.equals("here")) {
                if (now >= nextMerchantTime) { merchantState = "away"; nextMerchantTime = now + merchantWait(); merchantItems.clear(); }
                else if (merchantItems.isEmpty() && !neededMerchantGoods().isEmpty()) generateMerchantItems();
            }
        }
        syncQuest();
    }

    /** Cevrimdisi ilerleme: otomatik uretim (web surumundeki mantik). */
    public void processOffline(long t) {
        long diff = t - lastSave; if (diff < 10000) return;
        for (Defs.Building b : Defs.BUILDINGS) {
            Prod p = prods.get(b.id); if (p == null || !p.auto || p.upgrading) continue;
            long byTime = diff / b.baseTime; if (byTime <= 0) continue;
            long byRes = Long.MAX_VALUE;
            for (int i = 0; i < b.recipeKeys.length; i++) byRes = Math.min(byRes, inv(b.recipeKeys[i]) / recipeCost(b, i));
            long byStore = p.autoCollect ? Long.MAX_VALUE : (p.maxStorage - p.storage) / b.output;
            long cycles = Math.min(byTime, Math.min(byRes, byStore)); if (cycles <= 0) continue;
            for (int i = 0; i < b.recipeKeys.length; i++) addInv(b.recipeKeys[i], -(long) recipeCost(b, i) * cycles);
            long out = b.output * cycles;
            if (p.autoCollect) addInv(b.product, out); else p.storage = Math.min(p.maxStorage, p.storage + (int) out);
            addXp(cycles * (5 + 3L * sk("xp_prod")));
            msg("Sen yokken " + b.name + ": +" + out + " " + Defs.itemName(b.product));
        }
    }

    // ================= kayit =================
    private static final String SEP = "\u0001";
    public String serialize() {
        StringBuilder s = new StringBuilder();
        BiConsumerKV kv = (k, v) -> s.append(k).append('=').append(v).append('\n');
        kv.put("money", money); kv.put("xp", xp); kv.put("rank", rank); kv.put("landRights", landRights); kv.put("harvest", harvestCount);
        kv.put("questIndex", questIndex); kv.put("orderRefreshAt", orderRefreshAt); kv.put("refreshesLeft", refreshesLeft);
        kv.put("merchantState", merchantState); kv.put("nextMerchant", nextMerchantTime); kv.put("questRerollAt", questRerollAt);
        kv.put("shownNoTool", shownNoTool); kv.put("endShown", endShown); kv.put("startedAt", startedAt); kv.put("lastSave", now);
        kv.put("buyMode", buyMode); kv.put("haptic", haptic); kv.put("sfxVol", sfxVol); kv.put("tutorial", tutorialStep); kv.put("recentQ", String.join(",", recentQ));
        for (Map.Entry<String, Long> e : inv.entrySet()) kv.put("inv." + e.getKey(), e.getValue());
        for (Map.Entry<String, Integer> e : skills.entrySet()) kv.put("skill." + e.getKey(), e.getValue());
        for (int i = 0; i < farm.size(); i++) { Tile t = farm.get(i);
            kv.put("tile." + i, t.state + SEP + (t.hazard == null ? "" : t.hazard) + SEP + t.ts + SEP + t.readyAt + SEP + t.cleanEnd); }
        for (Map.Entry<String, Prod> e : prods.entrySet()) { Prod p = e.getValue();
            kv.put("prod." + e.getKey(), p.level + SEP + p.storage + SEP + p.maxStorage + SEP + p.auto + SEP + p.autoCollect + SEP + p.upgrading + SEP + p.produceEnd + SEP + p.upgradeEnd + SEP + p.upgradeTotal + SEP + p.upgradeType); }
        for (int i = 0; i < orders.size(); i++) { Order o = orders.get(i); kv.put("order." + i, o.type + SEP + o.amount + SEP + o.reward + SEP + o.xp + SEP + o.deal + SEP + o.flood); }
        for (int i = 0; i < merchantItems.size(); i++) kv.put("mitem." + i, merchantItems.get(i).id + SEP + merchantItems.get(i).price);
        if (quest != null) { Quest q = quest;
            kv.put("quest", q.type + SEP + q.text + SEP + q.title + SEP + q.desc + SEP + q.target + SEP + q.current + SEP + nz(q.chkT) + SEP + nz(q.chkId) + SEP + nz(q.resource));
            for (Map.Entry<String, Long> e : q.reward.entrySet()) kv.put("qreward." + e.getKey(), e.getValue());
            if (q.supply != null) for (Map.Entry<String, Long> e : q.supply.entrySet()) kv.put("qsupply." + e.getKey(), e.getValue()); }
        return s.toString();
    }
    private interface BiConsumerKV { void put(String k, Object v); }
    private static String nz(String s) { return s == null ? "" : s; }
    private static String nn(String s) { return s.isEmpty() ? null : s; }

    public static Game load(String data, long now, Random r) {
        Game g = new Game(r); g.now = now;
        Map<String, String> m = new LinkedHashMap<>();
        for (String line : data.split("\n")) { int i = line.indexOf('='); if (i > 0) m.put(line.substring(0, i), line.substring(i + 1)); }
        g.money = Long.parseLong(m.getOrDefault("money", "100")); g.xp = Long.parseLong(m.getOrDefault("xp", "0"));
        g.rank = Integer.parseInt(m.getOrDefault("rank", "0")); g.landRights = Integer.parseInt(m.getOrDefault("landRights", "5"));
        g.harvestCount = Long.parseLong(m.getOrDefault("harvest", "0")); g.questIndex = Integer.parseInt(m.getOrDefault("questIndex", "0"));
        g.orderRefreshAt = Long.parseLong(m.getOrDefault("orderRefreshAt", "0")); g.refreshesLeft = Integer.parseInt(m.getOrDefault("refreshesLeft", "0"));
        g.merchantState = m.getOrDefault("merchantState", "away"); g.nextMerchantTime = Long.parseLong(m.getOrDefault("nextMerchant", "0"));
        g.questRerollAt = Long.parseLong(m.getOrDefault("questRerollAt", "0"));
        g.shownNoTool = Boolean.parseBoolean(m.getOrDefault("shownNoTool", "false")); g.endShown = Boolean.parseBoolean(m.getOrDefault("endShown", "false"));
        g.startedAt = Long.parseLong(m.getOrDefault("startedAt", String.valueOf(now))); g.lastSave = Long.parseLong(m.getOrDefault("lastSave", String.valueOf(now)));
        g.buyMode = Integer.parseInt(m.getOrDefault("buyMode", "1")); if (g.buyMode <= 0) g.buyMode = 100; g.haptic = Boolean.parseBoolean(m.getOrDefault("haptic", "true"));
        g.sfxVol = Integer.parseInt(m.getOrDefault("sfxVol", "50"));
        g.tutorialStep = Integer.parseInt(m.getOrDefault("tutorial", "10"));
        String rq = m.getOrDefault("recentQ", ""); if (!rq.isEmpty()) g.recentQ.addAll(Arrays.asList(rq.split(",")));
        for (Defs.Item it : Defs.ITEMS) g.inv.put(it.id, 0L);
        Map<Integer, Tile> tiles = new TreeMap<>(); Map<Integer, Order> ords = new TreeMap<>(); Map<Integer, MItem> mits = new TreeMap<>();
        for (Map.Entry<String, String> e : m.entrySet()) {
            String k = e.getKey(), v = e.getValue();
            if (k.startsWith("inv.")) g.inv.put(k.substring(4), Long.parseLong(v));
            else if (k.startsWith("skill.")) g.skills.put(k.substring(6), Integer.parseInt(v));
            else if (k.startsWith("tile.")) { String[] f = v.split(SEP, -1); Tile t = new Tile(); t.state = Integer.parseInt(f[0]); t.hazard = nn(f[1]);
                t.ts = Long.parseLong(f[2]); t.readyAt = Long.parseLong(f[3]); t.cleanEnd = Long.parseLong(f[4]); tiles.put(Integer.parseInt(k.substring(5)), t); }
            else if (k.startsWith("prod.")) { String[] f = v.split(SEP, -1); Prod p = new Prod(); p.level = Integer.parseInt(f[0]); p.storage = Integer.parseInt(f[1]);
                p.maxStorage = Integer.parseInt(f[2]); p.auto = Boolean.parseBoolean(f[3]); p.autoCollect = Boolean.parseBoolean(f[4]); p.upgrading = Boolean.parseBoolean(f[5]);
                p.produceEnd = Long.parseLong(f[6]); p.upgradeEnd = Long.parseLong(f[7]); p.upgradeTotal = Long.parseLong(f[8]); p.upgradeType = f[9]; g.prods.put(k.substring(5), p); }
            else if (k.startsWith("order.")) { String[] f = v.split(SEP, -1); Order o = new Order(); o.type = f[0]; o.amount = Integer.parseInt(f[1]);
                o.reward = Long.parseLong(f[2]); o.xp = Long.parseLong(f[3]); o.deal = f[4]; o.flood = f.length > 5 ? Double.parseDouble(f[5]) : 1.0; ords.put(Integer.parseInt(k.substring(6)), o); }
            else if (k.startsWith("mitem.")) { String[] f = v.split(SEP, -1); MItem mi = new MItem(); mi.id = f[0]; mi.price = Integer.parseInt(f[1]); mits.put(Integer.parseInt(k.substring(6)), mi); }
        }
        g.farm.addAll(tiles.values()); g.orders.addAll(ords.values()); g.merchantItems.addAll(mits.values());
        for (Prod pp : g.prods.values()) { pp.level = Math.min(10, pp.level); pp.storage = Math.min(pp.storage, pp.maxStorage); if (pp.level < 10) pp.auto = false; if (pp.level < 5 || pp.maxStorage < 50) pp.autoCollect = false; }
        if (g.farm.isEmpty()) { Tile t = new Tile(); t.state = 2; t.ts = now; g.farm.add(t); }
        String q = m.get("quest");
        if (q != null) { String[] f = q.split(SEP, -1); Quest qu = new Quest(); qu.type = f[0]; qu.text = f[1]; qu.title = f[2]; qu.desc = f[3];
            qu.target = Long.parseLong(f[4]); qu.current = Long.parseLong(f[5]); qu.chkT = nn(f[6]); qu.chkId = nn(f[7]); qu.resource = nn(f[8]);
            for (Map.Entry<String, String> e : m.entrySet()) {
                if (e.getKey().startsWith("qreward.")) qu.reward.put(e.getKey().substring(8), Long.parseLong(e.getValue()));
                if (e.getKey().startsWith("qsupply.")) { if (qu.supply == null) qu.supply = new LinkedHashMap<>(); qu.supply.put(e.getKey().substring(8), Long.parseLong(e.getValue())); }
            }
            g.quest = qu;
        } else g.quest = g.nextQuest(g.questIndex);
        g.updateLandRights(); g.fillOrders();
        g.processOffline(now); g.lastSave = now;
        return g;
    }
}
