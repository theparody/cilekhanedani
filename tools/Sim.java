import tr.com.febihub.cilek.*;
import java.util.*;

public class Sim {
    public static void main(String[] a) {
        long hours = a.length > 0 ? Long.parseLong(a[0]) : 4;
        Game g = Game.newGame(0, new Random(42));
        long t = 0, end = hours * 3600_000L; int exc = 0;
        while (t < end) {
            t += 1000; g.tick(t);
            try { bot(g); } catch (Exception e) { exc++; if (exc < 3) e.printStackTrace(); }
            g.msgs.clear(); g.sfx.clear(); g.fx.clear();
            if (t % 1800_000 == 0) {
                StringBuilder b = new StringBuilder();
                for (Map.Entry<String, Game.Prod> e : g.prods.entrySet()) b.append(e.getKey().substring(0, 3)).append(e.getValue().level).append(e.getValue().auto ? "a " : " ");
                System.out.printf("%4.1fh money=%-9d xp=%-8d cells=%-3d rank=%d quest#%-3d skills=%-3d %s%n", t / 3600000.0, g.money, g.xp, g.totalCells(), g.rank, g.questIndex, g.skills.values().stream().mapToInt(i -> i).sum(), b);
            }
        }
        // kayit gidis-donus
        String s = g.serialize(); Game h = Game.load(s, t, new Random(1));
        System.out.println("roundtrip: money " + (g.money == h.money) + " xp " + (g.xp == h.xp) + " cells " + (g.farm.size() == h.farm.size()) + " prods " + (g.prods.size() == h.prods.size()) + " quest " + (h.quest != null && g.quest.type.equals(h.quest.type)) + " orders " + (g.orders.size() == h.orders.size()));
        System.out.println("exceptions=" + exc + " saveBytes=" + s.length() + " harvests=" + g.harvestCount);
    }
    static void bot(Game g) {
        // gorev
        if (g.questReady()) g.claimQuest(); else if (g.canReroll() && g.rerollLeftMs() == 0 && g.now % 600000 == 0) g.rerollQuest();
        // tarla
        int taps = 3;
        for (int pass = 4; pass >= 1 && taps > 0; pass--) for (int i = 0; i < g.farm.size() && taps > 0; i++) {
            int st = g.farm.get(i).state; if ((pass == 4 && st == 4) || (pass == 3 && st == 2 && g.inv("seed") > 0) || (pass == 2 && st == 1)) { g.tapTile(i); taps--; } }
        if (g.inv("seed") < g.farm.size() * 2 && g.money > 40) { g.buyMode = 5; g.buySeed(); }
        if (g.inv("tool") < 3 && g.money > 60) g.buyTool();
        if (g.totalCells() < g.landRights && g.money > g.landCost() * 2) g.buyLand();
        // siparis
        for (int i = g.orders.size() - 1; i >= 0; i--) { Game.Order o = g.orders.get(i); long keep = 0; for (Defs.Building b : Defs.BUILDINGS) if (g.prods.containsKey(b.id) && g.prods.get(b.id).level < 20) { if (b.product.equals(o.type)) keep = Math.max(keep, g.upItemAmt(b, g.prods.get(b.id))); if (b.upRaw.equals(o.type)) keep = Math.max(keep, g.upRawAmt(b, g.prods.get(b.id))); }
            if (g.inv(o.type) - o.amount >= keep) { g.deliverOrder(i); } }
        // uretim
        for (Defs.Building b : Defs.BUILDINGS) {
            if (!g.prods.containsKey(b.id)) { if (g.money > b.cost * 1.5) g.build(b.id); continue; }
            Game.Prod p = g.prods.get(b.id);
            if (p.storage > 0) g.collect(b.id);
            if (p.level >= 5 - g.sk("auto_eng") && !p.auto) g.toggleAuto(b.id);
            if (p.level >= 10 - g.sk("auto_eng") && !p.autoCollect) g.toggleAutoCollect(b.id);
            if (!p.upgrading && g.money > 3000) {
                boolean afford = g.money >= g.upMoney(b, p) && g.inv(b.upItem) >= g.upItemAmt(b, p) && g.inv(b.upRaw) >= g.upRawAmt(b, p);
                if (afford && p.level < 20) { if (p.auto) g.toggleAuto(b.id); if (p.produceEnd == 0) { g.startUpgrade(b.id, "level"); } }
            }
            if (!p.upgrading && !p.auto && p.level >= 5 - g.sk("auto_eng") && p.produceEnd == 0) g.toggleAuto(b.id);
            if (!p.upgrading) g.startProduction(b.id, true);
        }
        // tuccar
        if (g.merchantState.equals("here")) for (Game.MItem m : g.merchantItems) { int q = (int) Math.min(60, g.money / 4 / m.price); if (q > 0) g.buyMerch(m.id, q); }
        // beceri
        for (Defs.Skill s : Defs.SKILLS) if (g.money > g.skillCost(s, g.sk(s.id)) * 2) g.buySkill(s.id);
        if (g.money > 1e6) g.buyRank();
    }
}
