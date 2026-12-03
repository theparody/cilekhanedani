import tr.com.febihub.cilek.*;
import java.util.*;
public class RulesTest {
    static void check(boolean c, String m) { System.out.println((c ? "OK   " : "HATA ") + m); if (!c) System.exit(1); }
    static Game fresh() { Game g = Game.newGame(0, new Random(7)); g.skipTutorial(); g.money = 1_000_000_000L; return g; }
    public static void main(String[] a) {
        Game g = fresh();
        Defs.Building jam = Defs.building("jam_factory"), milk = Defs.building("milk_factory"), bak = Defs.building("bakery"), cand = Defs.building("candy_factory");
        check(g.buildLock(jam) == null || jam.xp > g.xp, "Recel Fabrikasi rutbe istemez");
        g.xp = 10_000_000; g.updateLandRights();
        check(g.build("jam_factory"), "Recel Fabrikasi rutbe 0'da kurulur");
        check(g.buildLock(milk) != null && g.buildLock(milk).contains("Kalfa") && !g.build("milk_factory"), "Sut fabrikasi rutbe 0'da kilitli (Kalfa gerekli)");
        check(!g.merchantUnlocked(), "rutbe 0: tuccar kilitli");
        check(g.rankLock() == null && g.buyRank() && g.rank == 1, "Kalfa icin tesis sarti yok, para+XP yeter");
        g.inv.put("jam", 199L); check(!g.build("milk_factory"), "Sut fabrikasi 199 recel ile kurulmaz (200 gerekir)");
        g.inv.put("jam", 200L); long before = g.money; check(g.build("milk_factory"), "Kalfa + 200 recel: sut fabrikasi kurulur");
        check(before - g.money == 400000 && g.inv("jam") == 0, "insa bedeli 400.000 altin ve 200 recel dusuldu");
        check(g.merchantUnlocked(), "Kalfa + sut fabrikasi: tuccar acik");
        check(g.buildLock(bak) != null && g.buildLock(bak).contains("Usta"), "Firin Usta ister");
        g.xp = 100; check(g.buildLock(Defs.building("juice_bar")) != null, "XP yetmeyince kilitli");
        g.xp = 10_000_000; g.buyRank(); g.inv.put("juice", 150L); check(g.rank == 2 && g.build("bakery"), "Usta + 150 meyve suyu: firin kurulur");
        check(g.buildLock(cand) != null && g.buildLock(cand).contains("Çilek Kralı"), "Sekerci Cilek Krali ister");
        // otomasyon
        Game.Prod p = g.prods.get("jam_factory");
        p.level = 4; g.toggleAutoCollect("jam_factory"); check(!p.autoCollect, "Sv.4: oto tedarik kapali");
        p.level = 5; p.maxStorage = 20; g.toggleAutoCollect("jam_factory"); check(!p.autoCollect, "Sv.5 ama depo 20/50: oto tedarik acilmaz");
        p.maxStorage = 50; g.toggleAutoCollect("jam_factory"); check(p.autoCollect, "Sv.5 + depo 50/50: oto tedarik acilir");
        p.level = 9; g.toggleAuto("jam_factory"); check(!p.auto, "Sv.9: oto uretim kapali");
        p.level = 10; g.toggleAuto("jam_factory"); check(p.auto, "Sv.10: oto uretim acilir");
        check(Defs.skill("auto_eng") == null, "Otomasyon Muhendisi yok");
        // seviye 10
        p.auto = false; p.produceEnd = 0; g.inv.put("jam", 10000L); g.inv.put("strawberry", 100000L);
        check(!g.startUpgrade("jam_factory", "level"), "Sv.10: yukseltme yok (maks)");
        // tarif: seviye 10'da ~%27 indirim, taban asilmaz
        p.level = 1; check(g.recipeCost(jam, 0) == 8, "5 arazide Recel Sv1 cilek ihtiyaci 8 (erken oyun)");
        while (g.farm.size() < 100) g.farm.add(new Game.Tile());
        check(g.recipeCost(jam, 0) == 30, "100 arazide Recel Sv1 cilek ihtiyaci 30");
        p.level = 10; check(g.recipeCost(jam, 0) == 22, "100 arazide Recel Sv10 cilek ihtiyaci 22");
        while (g.farm.size() > 5) g.farm.remove(g.farm.size() - 1);
        p.level = 1;
        // depo: Sekerci 4/5
        g.rank = 4; g.inv.put("icecream", 100L); g.build("candy_factory"); Game.Prod c = g.prods.get("candy_factory");
        c.storage = 4; g.inv.put("juice", 100L); g.inv.put("sugar", 1000L);
        check(g.startProduction("candy_factory", false), "Sekerci depo 4/5: uretim baslar");
        g.tick(g.now + 3_600_000); check(c.storage <= c.maxStorage, "depo tasmaz (" + c.storage + "/" + c.maxStorage + ")");
        // beceriler
        Defs.Skill pa = Defs.skill("plant_all");
        check(g.skillCost(pa, 0) == 150000 && pa.baseXP == 40000, "Toplu Ekim: 150.000 altin, 40.000 XP");
        check(g.skillCost(Defs.skill("harvest_all"), 0) == 250000 && g.skillCost(Defs.skill("clean_all"), 0) == 200000, "Toplu Hasat 250.000, Toplu Temizlik 200.000");
        for (Defs.Skill sk : Defs.SKILLS) if (sk.maxLevel > 1) check(g.skillCost(sk, sk.maxLevel - 1) >= 100000, "son seviye 6 haneli: " + sk.id + " " + g.skillCost(sk, sk.maxLevel - 1));
        check(Defs.skill("xp_boost").baseXP == 6000 && Defs.skill("xp_boost").vals[4].equals("%7,5"), "XP becerisi %7,5'e iner");
        check(Defs.skill("double_prod").vals[4].equals("%5") && Defs.skill("grow").vals[4].equals("%23"), "yuzdeler yarilandi (Hizli Buyume haric)");
        for (Defs.Building bb : Defs.BUILDINGS) check(!bb.desc.contains("()"), "bina aciklamasi bos parantezsiz: " + bb.id);
        Game q = fresh(); q.skills.put("harvest_boost", 3); q.farm.get(0).state = 4; q.inv.put("strawberry", 0L); q.tapTile(0);
        check(q.inv("strawberry") == 5 || q.inv("strawberry") == 10, "Hasat Artisi Sv3: +4 (toplam 5, sansli 10): " + q.inv("strawberry"));
        // yeni degerler
        System.out.printf("urun degerleri: recel %.1f sut %.1f meyve suyu %.1f turta %.1f dondurma %.1f seker %.1f%n", g.valueMult("jam"), g.valueMult("strawberry_milk"), g.valueMult("juice"), g.valueMult("pie"), g.valueMult("icecream"), g.valueMult("candy"));
        // rutbe efsane: tum tesisler Sv.10
        Game e = fresh(); e.xp = 100_000_000; e.rank = 4; for (Defs.Building b : Defs.BUILDINGS) { Game.Prod pp = new Game.Prod(); pp.level = 9; e.prods.put(b.id, pp); }
        check(e.rankLock() != null && !e.buyRank(), "Efsane: tesisler Sv.10 olmadan alinamaz");
        for (Game.Prod pp : e.prods.values()) pp.level = 10; check(e.rankLock() == null && e.buyRank() && e.rank == 5, "Efsane: tum tesisler Sv.10 ile alinir");
        // eski kayit normallestirme
        Game old = Game.load(e.serialize().replaceFirst("prod\\.jam_factory=10", "prod.jam_factory=17"), 5000, new Random(1));
        check(old.prods.get("jam_factory").level <= 10, "eski kayit: seviye 10'a indirilir");
    }
}
