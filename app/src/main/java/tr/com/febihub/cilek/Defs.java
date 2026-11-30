package tr.com.febihub.cilek;

// OTOMATIK URETILDI (web surumundeki veri tablolarindan). Elle degistirmeyin.
public final class Defs {
    public static final class Item { public final String id, name; Item(String i, String n) { id = i; name = n; } }
    public static final class Building {
        public String id, name, product, desc, upItem, upRaw, buildItem;
        public int cost, output, upMoney, upItemAmt, upRawAmt, rank, buildAmt;
        public long xp, baseTime;
        public String[] recipeKeys; public int[] recipeAmts;
    }
    public static final class Skill {
        public String id, cat, name, desc; public String[] vals;
        public int maxLevel, baseCost, baseXP, finalCost; public boolean special;
    }
    public static final class Rank { public final String name, desc; public final long cost, xp; public final double bonus;
        Rank(String n, long c, long x, double b, String d) { name = n; cost = c; xp = x; bonus = b; desc = d; } }

    public static final Item[] ITEMS = {
        new Item("tool", "Alet"),
        new Item("seed", "Tohum"),
        new Item("strawberry", "Çilek"),
        new Item("jam", "Reçel"),
        new Item("strawberry_milk", "Çilekli Süt"),
        new Item("pie", "Turta"),
        new Item("juice", "M.Suyu"),
        new Item("icecream", "Dondurma"),
        new Item("candy", "Şeker"),
        new Item("flour", "Un"),
        new Item("milk", "Süt"),
        new Item("sugar", "Toz Şeker"),
        new Item("ice", "Buz"),
    };

    public static final Building[] BUILDINGS = new Building[6];
    static {
        { Building b = new Building(); b.id="jam_factory"; b.name="Reçel Fabrikası"; b.cost=250; b.xp=300L; b.rank=0; b.product="jam"; b.output=1; b.baseTime=8000L; b.desc="Reçel üretimi sağlar.";
          b.recipeKeys=new String[]{"strawberry"}; b.recipeAmts=new int[]{30};
          b.upMoney=300; b.upItem="jam"; b.upRaw="strawberry"; b.upItemAmt=4; b.upRawAmt=50; BUILDINGS[0]=b; }
        { Building b = new Building(); b.id="milk_factory"; b.name="Tarihi Çilekli Süt"; b.cost=400000; b.xp=30000L; b.rank=1; b.buildItem="jam"; b.buildAmt=200; b.product="strawberry_milk"; b.output=1; b.baseTime=7000L; b.desc="Efsanevi Çilekli Süt üretir.";
          b.recipeKeys=new String[]{"strawberry","milk"}; b.recipeAmts=new int[]{25,15};
          b.upMoney=450; b.upItem="strawberry_milk"; b.upRaw="milk"; b.upItemAmt=4; b.upRawAmt=20; BUILDINGS[1]=b; }
        { Building b = new Building(); b.id="juice_bar"; b.name="Meyve Sıkacağı"; b.cost=500000; b.xp=120000L; b.rank=2; b.buildItem="strawberry_milk"; b.buildAmt=150; b.product="juice"; b.output=1; b.baseTime=6000L; b.desc="Meyve Suyu üretimi sağlar.";
          b.recipeKeys=new String[]{"strawberry","sugar"}; b.recipeAmts=new int[]{40,12};
          b.upMoney=600; b.upItem="juice"; b.upRaw="sugar"; b.upItemAmt=5; b.upRawAmt=15; BUILDINGS[2]=b; }
        { Building b = new Building(); b.id="bakery"; b.name="Fırın"; b.cost=800000; b.xp=200000L; b.rank=2; b.buildItem="juice"; b.buildAmt=150; b.product="pie"; b.output=1; b.baseTime=12000L; b.desc="Turta üretimi sağlar. Reçele ihtiyaç duyar!";
          b.recipeKeys=new String[]{"strawberry","jam","flour","milk"}; b.recipeAmts=new int[]{30,2,15,8};
          b.upMoney=800; b.upItem="pie"; b.upRaw="flour"; b.upItemAmt=4; b.upRawAmt=25; BUILDINGS[3]=b; }
        { Building b = new Building(); b.id="icecream_shop"; b.name="Dondurmacı"; b.cost=1200000; b.xp=400000L; b.rank=3; b.buildItem="pie"; b.buildAmt=100; b.product="icecream"; b.output=1; b.baseTime=10000L; b.desc="Dondurma üretimi sağlar. Çilekli süte ihtiyaç duyar!";
          b.recipeKeys=new String[]{"strawberry_milk","ice","sugar"}; b.recipeAmts=new int[]{4,15,8};
          b.upMoney=1200; b.upItem="icecream"; b.upRaw="strawberry_milk"; b.upItemAmt=4; b.upRawAmt=10; BUILDINGS[4]=b; }
        { Building b = new Building(); b.id="candy_factory"; b.name="Şekerci"; b.cost=2000000; b.xp=800000L; b.rank=4; b.buildItem="icecream"; b.buildAmt=100; b.product="candy"; b.output=2; b.baseTime=15000L; b.desc="Şeker üretimi sağlar. Meyve suyuna ihtiyaç duyar!";
          b.recipeKeys=new String[]{"juice","sugar"}; b.recipeAmts=new int[]{3,20};
          b.upMoney=1500; b.upItem="candy"; b.upRaw="juice"; b.upItemAmt=8; b.upRawAmt=8; BUILDINGS[5]=b; }
    }

    public static final Skill[] SKILLS = new Skill[26];
    static {
        { Skill s = new Skill(); s.id="grow"; s.cat="Çiftlik"; s.name="Hızlı Büyüme"; s.desc="Büyüme süresi kısalır: {v}"; s.vals=new String[]{"%5","%10","%14","%19","%23"}; s.maxLevel=5; s.baseCost=100; s.finalCost=120000; s.baseXP=400; s.special=false; SKILLS[0]=s; }
        { Skill s = new Skill(); s.id="quick_buy"; s.cat="Çiftlik"; s.name="Hızlı Eller"; s.desc="Tohum ve Aleti toplu alma menüsünü açar."; s.vals=null; s.maxLevel=1; s.baseCost=200; s.finalCost=25000; s.baseXP=600; s.special=false; SKILLS[1]=s; }
        { Skill s = new Skill(); s.id="clean"; s.cat="Çiftlik"; s.name="Temizlikçi"; s.desc="Elle temizleme süresi (başlangıç 12 sn): {v}"; s.vals=new String[]{"10 sn","8 sn","6 sn"}; s.maxLevel=3; s.baseCost=250; s.finalCost=100000; s.baseXP=1200; s.special=false; SKILLS[2]=s; }
        { Skill s = new Skill(); s.id="auto_clean"; s.cat="Çiftlik"; s.name="Oto Bakım"; s.desc="Boş tarlada ot çıkma süresi (başlangıç 20 sn): {v}"; s.vals=new String[]{"45 sn","70 sn","95 sn"}; s.maxLevel=3; s.baseCost=500; s.finalCost=150000; s.baseXP=4000; s.special=false; SKILLS[3]=s; }
        { Skill s = new Skill(); s.id="harvest_boost"; s.cat="Çiftlik"; s.name="Hasat Artışı"; s.desc="Hasatta ekstra çilek: {v}"; s.vals=new String[]{"+1","+2","+4"}; s.maxLevel=3; s.baseCost=1000; s.finalCost=250000; s.baseXP=10000; s.special=false; SKILLS[4]=s; }
        { Skill s = new Skill(); s.id="builder"; s.cat="Üretim"; s.name="Hızlı İnşaat"; s.desc="Bina yükseltme süresi kısalır: {v}"; s.vals=new String[]{"%5","%10","%14"}; s.maxLevel=3; s.baseCost=800; s.finalCost=150000; s.baseXP=12000; s.special=false; SKILLS[5]=s; }
        { Skill s = new Skill(); s.id="merchant"; s.cat="Ticaret"; s.name="Pazarlıkçı"; s.desc="Tüccar fiyatlarında indirim: {v}"; s.vals=new String[]{"%2","%4","%6"}; s.maxLevel=3; s.baseCost=250; s.finalCost=120000; s.baseXP=18000; s.special=false; SKILLS[6]=s; }
        { Skill s = new Skill(); s.id="han"; s.cat="Ticaret"; s.name="HAN (Otel)"; s.desc="Tüccarın gelme aralığı kısalır: {v}"; s.vals=new String[]{"%5","%10","%14"}; s.maxLevel=3; s.baseCost=300; s.finalCost=120000; s.baseXP=20000; s.special=false; SKILLS[7]=s; }
        { Skill s = new Skill(); s.id="refresh_orders"; s.cat="Ticaret"; s.name="Sıkı Pazarlık"; s.desc="Her sipariş tahtasında yenileme hakkı: {v}"; s.vals=new String[]{"1","2","3"}; s.maxLevel=3; s.baseCost=1200; s.finalCost=150000; s.baseXP=24000; s.special=false; SKILLS[8]=s; }
        { Skill s = new Skill(); s.id="master"; s.cat="Üretim"; s.name="Usta"; s.desc="Üretim süresi kısalır: {v}"; s.vals=new String[]{"%2,5","%5","%7,5","%10","%12,5"}; s.maxLevel=5; s.baseCost=1000; s.finalCost=300000; s.baseXP=32000; s.special=false; SKILLS[9]=s; }
        { Skill s = new Skill(); s.id="plant_all"; s.cat="Gelişim"; s.name="Toplu Ekim"; s.desc="Tek tıkla tüm boş alanları ek."; s.vals=null; s.maxLevel=1; s.baseCost=8000; s.finalCost=150000; s.baseXP=40000; s.special=true; SKILLS[10]=s; }
        { Skill s = new Skill(); s.id="harvest_all"; s.cat="Gelişim"; s.name="Toplu Hasat"; s.desc="Tek tıkla tüm çilekleri topla."; s.vals=null; s.maxLevel=1; s.baseCost=12000; s.finalCost=250000; s.baseXP=48000; s.special=true; SKILLS[11]=s; }
        { Skill s = new Skill(); s.id="clean_all"; s.cat="Gelişim"; s.name="Toplu Temizlik"; s.desc="Tek tıkla tüm otları temizle."; s.vals=null; s.maxLevel=1; s.baseCost=10000; s.finalCost=200000; s.baseXP=60000; s.special=true; SKILLS[12]=s; }
        { Skill s = new Skill(); s.id="seed_saver"; s.cat="Çiftlik"; s.name="Tohum Tasarrufu"; s.desc="Ekimde tohumun harcanmama şansı: {v}"; s.vals=new String[]{"%2","%4","%6","%8","%10"}; s.maxLevel=5; s.baseCost=300; s.finalCost=100000; s.baseXP=2000; s.special=false; SKILLS[13]=s; }
        { Skill s = new Skill(); s.id="harvest_gold"; s.cat="Çiftlik"; s.name="Pazar Tezgâhı"; s.desc="Her hasatta ek altın (pazar fiyatının yüzdesi): {v}"; s.vals=new String[]{"%1,5","%3","%4,5","%6","%7,5"}; s.maxLevel=5; s.baseCost=500; s.finalCost=200000; s.baseXP=5000; s.special=false; SKILLS[14]=s; }
        { Skill s = new Skill(); s.id="lucky_harvest"; s.cat="Çiftlik"; s.name="Şanslı Hasat"; s.desc="Hasatta çileğin ikiye katlanma şansı: {v}"; s.vals=new String[]{"%1,5","%3","%4,5","%6","%7,5"}; s.maxLevel=5; s.baseCost=700; s.finalCost=250000; s.baseXP=8000; s.special=false; SKILLS[15]=s; }
        { Skill s = new Skill(); s.id="double_prod"; s.cat="Üretim"; s.name="Çift Üretim"; s.desc="Üretimde çift ürün çıkma şansı: {v}"; s.vals=new String[]{"%1","%2","%3","%4","%5"}; s.maxLevel=5; s.baseCost=1000; s.finalCost=300000; s.baseXP=15000; s.special=false; SKILLS[16]=s; }
        { Skill s = new Skill(); s.id="cheap_seed"; s.cat="Ticaret"; s.name="Toptancı"; s.desc="Tohum fiyatı ucuzlar: {v}"; s.vals=new String[]{"%1,5","%3","%4,5","%6","%7,5"}; s.maxLevel=5; s.baseCost=400; s.finalCost=100000; s.baseXP=3000; s.special=false; SKILLS[17]=s; }
        { Skill s = new Skill(); s.id="sell_boost"; s.cat="Ticaret"; s.name="Tatlı Dil"; s.desc="Siparişler daha fazla öder: {v}"; s.vals=new String[]{"%1","%2","%3","%4","%5"}; s.maxLevel=5; s.baseCost=800; s.finalCost=250000; s.baseXP=10000; s.special=false; SKILLS[18]=s; }
        { Skill s = new Skill(); s.id="order_slot"; s.cat="Ticaret"; s.name="Geniş Tezgâh"; s.desc="Sipariş tahtasına ek sipariş: {v}"; s.vals=new String[]{"+1","+2"}; s.maxLevel=2; s.baseCost=1500; s.finalCost=200000; s.baseXP=25000; s.special=false; SKILLS[19]=s; }
        { Skill s = new Skill(); s.id="xp_boost"; s.cat="Gelişim"; s.name="Bilge Çiftçi"; s.desc="Kazanılan tüm XP artar: {v}"; s.vals=new String[]{"%1,5","%3","%4,5","%6","%7,5"}; s.maxLevel=5; s.baseCost=600; s.finalCost=150000; s.baseXP=6000; s.special=false; SKILLS[20]=s; }
        { Skill s = new Skill(); s.id="quest_master"; s.cat="Gelişim"; s.name="Görev Ustası"; s.desc="Görev değiştirme bekleme süresi (başlangıç 4 dk): {v}"; s.vals=new String[]{"3 dk 30 sn","3 dk","2 dk 30 sn"}; s.maxLevel=3; s.baseCost=600; s.finalCost=100000; s.baseXP=7000; s.special=false; SKILLS[21]=s; }
        { Skill s = new Skill(); s.id="xp_prod"; s.cat="Üretim"; s.name="Fabrika Tecrübesi"; s.desc="Her üretimde ek XP: {v}"; s.vals=new String[]{"+3","+6","+9","+12","+15"}; s.maxLevel=5; s.baseCost=500; s.finalCost=150000; s.baseXP=7000; s.special=false; SKILLS[22]=s; }
        { Skill s = new Skill(); s.id="recipe_saver"; s.cat="Üretim"; s.name="Verimli Tarif"; s.desc="Üretim malzemeleri daha az harcanır: {v}"; s.vals=new String[]{"%1","%2","%3","%4","%5"}; s.maxLevel=5; s.baseCost=900; s.finalCost=200000; s.baseXP=12000; s.special=false; SKILLS[23]=s; }
        { Skill s = new Skill(); s.id="upgrade_saver"; s.cat="Üretim"; s.name="Tasarruflu Tadilat"; s.desc="Bina yükseltme maliyeti (altın ve malzeme) azalır: {v}"; s.vals=new String[]{"%1,5","%3","%4,5"}; s.maxLevel=3; s.baseCost=1200; s.finalCost=200000; s.baseXP=20000; s.special=false; SKILLS[24]=s; }
        { Skill s = new Skill(); s.id="merchant_call"; s.cat="Ticaret"; s.name="Tüccar Çağrısı"; s.desc="Tüccarı altın karşılığı hemen çağırabilirsin. Çağırma ücreti normal tarifenin: {v}"; s.vals=new String[]{"%100","%75","%50"}; s.maxLevel=3; s.baseCost=1000; s.finalCost=150000; s.baseXP=20000; s.special=false; SKILLS[25]=s; }
    }

    public static final Rank[] RANKS = {
        new Rank("Çırak Çiftçi", 0L, 0L, 0, "Henüz yolun başındasın."),
        new Rank("Kalfa", 10000L, 25000L, 0.05, "Siparişlerden %5 daha fazla kazan."),
        new Rank("Usta", 50000L, 100000L, 0.1, "Siparişlerden %10 daha fazla kazan."),
        new Rank("Toprak Ağası", 250000L, 300000L, 0.15, "Siparişlerden %15 daha fazla kazan."),
        new Rank("Çilek Kralı", 1000000L, 700000L, 0.2, "Siparişlerden %20 daha fazla kazan."),
        new Rank("Efsane", 5000000L, 1500000L, 0.3, "Siparişlerden %30 daha fazla kazan."),
    };

    public static Item item(String id) { for (Item i : ITEMS) if (i.id.equals(id)) return i; return null; }
    public static String itemName(String id) { Item i = item(id); return i == null ? id : i.name; }
    public static Building building(String id) { for (Building b : BUILDINGS) if (b.id.equals(id)) return b; return null; }
    public static Skill skill(String id) { for (Skill s : SKILLS) if (s.id.equals(id)) return s; return null; }
}