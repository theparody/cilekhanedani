import tr.com.febihub.cilek.*;
import java.util.*;
public class OrderTest {
    static void check(boolean c, String m) { System.out.println((c ? "OK   " : "HATA ") + m); if (!c) System.exit(1); }
    public static void main(String[] a) {
        Game g = Game.newGame(0, new Random(11)); g.tutorialStep = 10; g.xp = 214000; g.updateLandRights();
        for (int i = 0; i < 99; i++) { g.landRights = 100; g.buyLand(); }
        g.money = 1_000_000_000L;
        for (String b : new String[]{"jam_factory"}) g.build(b);
        g.prods.get("jam_factory").level = 8;
        g.prods.put("milk_factory", new Game.Prod()); g.prods.put("juice_bar", new Game.Prod());
        check(Math.abs(g.stockFactor("strawberry") - 1.0) < 1e-9, "stok 0: carpan 1");
        g.inv.put("strawberry", 6543L); check(g.stockFactor("strawberry") <= 0.151, "6543 cilek: carpan en dusuk (0.15)");
        g.inv.put("strawberry", 1000L); check(g.stockFactor("strawberry") > 0.39 && g.stockFactor("strawberry") < 0.41, "1000 cilek: ~0.40");
        // cilek payi ve fiyat
        int straw = 0, tot = 0; double rewLow = 0, rewHigh = 0; int nl = 0, nh = 0;
        for (int k = 0; k < 400; k++) {
            g.inv.put("strawberry", 100L); g.orders.clear(); g.fillOrders();
            for (Game.Order o : g.orders) { tot++; if (o.type.equals("strawberry")) { straw++; rewLow += (double) o.reward / o.amount; nl++; } }
            g.inv.put("strawberry", 6543L); g.orders.clear(); g.fillOrders();
            for (Game.Order o : g.orders) if (o.type.equals("strawberry")) { rewHigh += (double) o.reward / o.amount; nh++; assertCap(o); }
        }
        System.out.printf("cilek payi %%%d | adet fiyati stok100: %.0f, stok6543: %.0f%n", 100 * straw / tot, rewLow / nl, rewHigh / nh);
        check(100 * straw / tot <= 10, "cilek siparis payi %10 alti");
        check(rewHigh / nh < rewLow / nl * 0.3, "yuksek stokta birim fiyat <%30");
        // firin kurulunca hemen turta siparisi
        g.inv.put("strawberry", 100L); g.orders.clear(); g.fillOrders();
        boolean before = false; for (Game.Order o : g.orders) if (o.type.equals("pie")) before = true;
        g.rank = 2; g.xp = 100_000_000; g.inv.put("juice", 1000L); g.prods.get("juice_bar").level = 5; g.prods.get("milk_factory").level = 5; g.prods.get("jam_factory").level = 5;
        check(g.build("bakery"), "firin kuruldu");
        boolean after = false; for (Game.Order o : g.orders) if (o.type.equals("pie")) after = true;
        check(!before && after && g.orders.size() == g.maxOrders(), "firin kurulur kurulmaz turta siparisi geldi (once yoktu)");
        // kayit: flood korunur
        Game h = Game.load(g.serialize(), 1000, new Random(1));
        check(h.orders.size() == g.orders.size() && Math.abs(h.orders.get(0).flood - g.orders.get(0).flood) < 1e-9, "kayit/yukleme siparis doygunlugunu korur");
        // beceri zammi + otomasyon geri
        Defs.Skill grow = Defs.skill("grow");
        check(g.skillCost(grow, 0) == grow.baseCost * 3L && g.skillCost(grow, grow.maxLevel - 1) == grow.finalCost, "beceri maliyeti: ilk seviye taban x3, son seviye sabit 6 haneli");
        check(Defs.skill("auto_eng") == null, "Otomasyon Muhendisi yok");
        for (Defs.Skill s : Defs.SKILLS) check(s != null, "beceri dizisinde bosluk yok: " + s.id);
    }
    static void assertCap(Game.Order o) { if (o.amount > 100) { System.out.println("HATA cilek siparisi > 100"); System.exit(1); } }
}
