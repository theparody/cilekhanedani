import tr.com.febihub.cilek.*;
import java.util.*;
public class TutTest {
    static void check(boolean c, String m) { System.out.println((c ? "OK   " : "HATA ") + m); if (!c) System.exit(1); }
    public static void main(String[] a) {
        long t = 0; Game g = Game.newGame(t, new Random(3));
        check(g.tutorialStep == 0, "yeni oyun adim 0");
        g.tutorialStep = 1;
        check(g.farm.size() == 1 && g.farm.get(0).state == 1, "tarla otlu baslar");
        check(g.tapTile(0).equals("clean") && g.tutorialStep == 2, "adim1: temizle -> 2");
        check(g.questReady() && g.quest.type.equals("clean_land"), "gorev 0 hazir");
        g.tutorialStep = 3;                                   // arayuz: gorev paneli acildi
        check(g.claimQuest() && g.tutorialStep == 4, "adim3: odul al -> 4");
        g.tutorialStep = 5;                                   // arayuz: rutbe paneli kapandi
        for (long i = 0; i < 30; i++) g.tick(t += 1000);
        check(g.farm.get(0).state == 2, "20+ sn sonra ot cikmadi (ogretici koruması)");
        check(g.tapTile(0).equals("plant") && g.tutorialStep == 6, "adim5: tohum ek -> 6");
        for (int i = 0; i < 12; i++) g.tick(t += 1000);
        check(g.tutorialStep == 7 && g.farm.get(0).state == 4, "buyuyunce -> 7");
        check(g.tapTile(0).equals("harvest") && g.tutorialStep == 10, "adim7: hasat -> bitti");
        String s = g.serialize(); Game h = Game.load(s, t, new Random(1));
        check(h.tutorialStep == 10, "kayit/yukleme adimi korur");
        Game old = Game.load(s.replace("tutorial=10\n", ""), t, new Random(1));
        check(old.tutorialStep == 10, "eski kayit (anahtarsiz) ogreticisiz");
        Game sk = Game.newGame(0, new Random(5)); sk.skipTutorial();
        check(sk.tutorialStep == 10 && sk.questIndex == 6 && sk.inv("seed") >= 5, "atla: baslangic paketi");
        sk.tick(1000); check(sk.tapTile(0) != null, "atladiktan sonra dokunus serbest");
    }
}
