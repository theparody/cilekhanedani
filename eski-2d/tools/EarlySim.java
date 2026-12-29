import tr.com.febihub.cilek.*;
import java.util.*;

/** Gercek bir oyuncuya yakin erken oyun botu: saniyede en fazla TAPS dokunus, siparisleri yetistirmeye calisir. */
public class EarlySim {
    public static void main(String[] a) {
        double taps = a.length > 0 ? Double.parseDouble(a[0]) : 1.5;
        int minutes = a.length > 1 ? Integer.parseInt(a[1]) : 60;
        long seedBase = 100;
        double sumMoney = 0, sumXp = 0, sumDelivered = 0, sumJamDel = 0, sumExpired = 0; int runs = 12;
        System.out.println("saniyede " + taps + " dokunus, " + minutes + " dk, " + runs + " tekrar");
        for (int run = 0; run < runs; run++) {
            Game g = Game.newGame(0, new Random(seedBase + run)); g.skipTutorial();
            long t = 0; double acc = 0; int delivered = 0, jamDel = 0, expired = 0; Set<Game.Order> seen = new HashSet<>();
            int jamSeen = 0, jamFeasible = 0;
            while (t < minutes * 60_000L) {
                t += 1000; g.tick(t); acc += taps;
                List<Game.Order> before = new ArrayList<>(g.orders);
                int n = (int) acc; acc -= n;
                for (int pass = 4; pass >= 1 && n > 0; pass--) for (int i = 0; i < g.farm.size() && n > 0; i++) {
                    int st = g.farm.get(i).state;
                    if ((pass == 4 && st == 4) || (pass == 3 && st == 2 && g.inv("seed") > 0) || (pass == 2 && st == 1)) { g.tapTile(i); n--; } }
                if (g.inv("seed") < g.farm.size() + 2 && g.money > 30) { g.buyMode = 1; for (int k = 0; k < 3; k++) g.buySeed(); }
                if (g.inv("tool") < 2 && g.money > 40) g.buyTool();
                if (g.totalCells() < g.landRights && g.money > g.landCost() + 150) g.buyLand();
                if (!g.prods.containsKey("jam_factory") && g.money >= 250 && g.xp >= 300) g.build("jam_factory");
                Game.Prod p = g.prods.get("jam_factory");
                if (p != null) { if (p.storage > 0) g.collect("jam_factory"); g.startProduction("jam_factory", false);
                    Defs.Building jb = Defs.building("jam_factory");
                    if (!p.upgrading && p.level < 5 && p.produceEnd == 0 && g.money >= g.upMoney(jb, p) + 100 && g.inv("jam") >= g.upItemAmt(jb, p) && g.inv("strawberry") >= g.upRawAmt(jb, p)) g.startUpgrade("jam_factory", "level"); }
                if (g.questReady()) g.claimQuest();
                for (Game.Order o : g.orders) if (seen.add(o) && o.type.equals("jam")) { jamSeen++; }
                for (int i = g.orders.size() - 1; i >= 0; i--) { Game.Order o = g.orders.get(i); if (g.inv(o.type) >= o.amount) { if (o.type.equals("jam")) jamDel++; delivered++; g.deliverOrder(i); } }
                for (Game.Order o : before) if (!g.orders.contains(o) && g.inv(o.type) < o.amount && !seenDelivered(o)) { /* sayim asagida */ }
                g.msgs.clear(); g.sfx.clear(); g.fx.clear();
                if (run == 0 && t % 600_000 == 0) System.out.printf("  [ornek] %2d dk: altin %d xp %d arazi %d recel %d cilek %d | siparisler: %s%n", t / 60000, g.money, g.xp, g.totalCells(), g.inv("jam"), g.inv("strawberry"), summarize(g));
            }
            sumMoney += g.money; sumXp += g.xp; sumDelivered += delivered; sumJamDel += jamDel;
        }
        System.out.printf("ORTALAMA %d dk sonunda: altin %.0f, xp %.0f, teslim edilen siparis %.1f (recel siparisi %.1f)%n", minutes, sumMoney / runs, sumXp / runs, sumDelivered / runs, sumJamDel / runs);
    }
    static boolean seenDelivered(Game.Order o) { return false; }
    static String summarize(Game g) { StringBuilder b = new StringBuilder(); for (Game.Order o : g.orders) b.append(o.type).append('x').append(o.amount).append(' '); return b.toString(); }
}
