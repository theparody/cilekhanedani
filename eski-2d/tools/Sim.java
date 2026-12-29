import tr.com.febihub.cilek.*;
import java.util.*;

public class Sim {
    public static void main(String[] a) {
        long hours = a.length > 0 ? Long.parseLong(a[0]) : 4;
        Game g = Game.newGame(0, new Random(42)); g.skipTutorial();
        long t = 0, end = hours * 3600_000L; int exc = 0;
        while (t < end) {
            t += 1000; g.tick(t);
            try { bot(g); } catch (Exception e) { exc++; if (exc < 3) e.printStackTrace(); }
            g.msgs.clear(); g.sfx.clear(); g.fx.clear();
            if (t % 1800_000 == 0) {
                StringBuilder b = new StringBuilder();
                for (Map.Entry<String, Game.Prod> e : g.prods.entrySet()) b.append(e.getKey().substring(0, 3)).append(e.getValue().level).append(e.getValue().auto ? "a " : " ");
                System.out.printf("%4.1fh money=%-10d xp=%-9d cells=%-3d rank=%d quest#%-3d %s%n", t / 3600000.0, g.money, g.xp, g.totalCells(), g.rank, g.questIndex, b);
            }
        }
        String s = g.serialize(); Game h = Game.load(s, t, new Random(1));
        System.out.println("roundtrip: money " + (g.money == h.money) + " xp " + (g.xp == h.xp) + " prods " + (g.prods.size() == h.prods.size()) + " orders " + (g.orders.size() == h.orders.size()));
        System.out.println("exceptions=" + exc + " saveBytes=" + s.length() + " harvests=" + g.harvestCount);
    }
    static void bot(Game g) {
        if (g.questReady()) g.claimQuest(); else if (g.canReroll() && g.rerollLeftMs() == 0 && g.now % 600000 == 0) g.rerollQuest();
        int taps = 3;
        for (int pass = 4; pass >= 1 && taps > 0; pass--) for (int i = 0; i < g.farm.size() && taps > 0; i++) {
            int st = g.farm.get(i).state; if ((pass == 4 && st == 4) || (pass == 3 && st == 2 && g.inv("seed") > 0) || (pass == 2 && st == 1)) { g.tapTile(i); taps--; } }
        if (g.inv("seed") < g.farm.size() * 2 && g.money > 40) { g.buyMode = 5; g.buySeed(); }
        if (g.inv("tool") < 3 && g.money > 60) g.buyTool();
        if (g.totalCells() < g.landRights && g.money > g.landCost() * 2) g.buyLand();
        for (int i = g.orders.size() - 1; i >= 0; i--) { Game.Order o = g.orders.get(i);
            long keep = 0; for (Defs.Building b : Defs.BUILDINGS) if (!g.prods.containsKey(b.id) && b.buildItem != null && b.buildItem.equals(o.type)) keep = Math.max(keep, b.buildAmt);
            for (Defs.Building b : Defs.BUILDINGS) if (g.prods.containsKey(b.id) && g.prods.get(b.id).level < 10) { Game.Prod pp = g.prods.get(b.id); if (b.product.equals(o.type)) keep = Math.max(keep, g.upItemAmt(b, pp)); if (b.upRaw.equals(o.type)) keep = Math.max(keep, g.upRawAmt(b, pp)); }
            if (g.inv(o.type) - o.amount >= keep) g.deliverOrder(i); }
        for (Defs.Building b : Defs.BUILDINGS) {
            if (!g.prods.containsKey(b.id)) { if (g.money > b.cost * 1.2) g.build(b.id); continue; }
            Game.Prod p = g.prods.get(b.id);
            if (p.storage > 0) g.collect(b.id);
            if (p.maxStorage < 50 && !p.upgrading && p.produceEnd == 0 && g.money >= g.storageCost(p) * 3) g.startUpgrade(b.id, "storage");
            if (p.level >= 5 && p.maxStorage >= 50 && !p.autoCollect) g.toggleAutoCollect(b.id);
            if (!p.upgrading && p.level < 10 && g.money >= g.upMoney(b, p) && g.inv(b.upItem) >= g.upItemAmt(b, p) && g.inv(b.upRaw) >= g.upRawAmt(b, p)) {
                if (p.auto) g.toggleAuto(b.id);
                if (p.produceEnd == 0) g.startUpgrade(b.id, "level");
            }
            if (!p.upgrading && !p.auto && p.level >= 10 && p.produceEnd == 0) g.toggleAuto(b.id);
            if (!p.upgrading) g.startProduction(b.id, true);
        }
        if (g.merchantState.equals("here")) for (Game.MItem m : g.merchantItems) { int q = (int) Math.min(100, g.money / 8 / m.price); if (q > 0) g.buyMerch(m.id, q); }
        for (Defs.Skill s : Defs.SKILLS) if (g.money > g.skillCost(s, g.sk(s.id)) * 4 && g.xp >= g.skillXp(s, g.sk(s.id))) g.buySkill(s.id);
        g.buyRank();
    }
}
