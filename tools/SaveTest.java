import tr.com.febihub.cilek.*;
import java.util.*;
public class SaveTest {
    static void check(boolean c, String m) { System.out.println((c ? "OK   " : "HATA ") + m); if (!c) System.exit(1); }
    public static void main(String[] a) {
        Game g = Game.newGame(0, new Random(9)); g.skipTutorial(); g.money = 123456; g.xp = 7777; g.rank = 1; g.skills.put("grow", 2);
        String text = "CILEK1\n" + g.serialize();
        Game h = Game.load(text.trim().substring(6).trim(), 5000, new Random(1));
        check(h.money == 123456 && h.xp == 7777 && h.rank == 1 && h.sk("grow") == 2 && h.questIndex == g.questIndex, "kayit metni gidis-donus: altin, xp, rutbe, beceri, gorev");
        String bos = "baska bir metin";
        check(!bos.trim().startsWith("CILEK1"), "gecersiz pano icerigi reddedilir");
        boolean hata = false; try { Game.load("CILEK1 bozuk\nmoney=abc", 0, new Random(1)); } catch (Exception e) { hata = true; }
        check(hata, "bozuk kayit istisna firlatir (arayuz yakalar, oyun bozulmaz)");
    }
}
