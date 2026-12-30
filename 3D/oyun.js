
        const store = (() => { try { const s = window.localStorage; s.getItem('x'); return s; } catch (_) { const m = {}; return { off: true, getItem: k => k in m ? m[k] : null, setItem: (k, v) => { m[k] = String(v); }, removeItem: k => { delete m[k]; } }; } })();
        // --- DATA ---
        const GAME = {
            money: 100,
            xp: 0,
            rank: 0, 
            inventory: { seed: 3, strawberry: 0, jam: 0, strawberry_milk: 0, pie: 0, juice: 0, icecream: 0, candy: 0, flour: 0, milk: 0, sugar: 0, ice: 0 },
            farm: [],
            totalCells: 1,
            harvestCount: 0,
            skills: {},
            producers: {}, 
            orders: [],
            flags: { shownLandWarning: false, cleanWarned: false },
            settings: { musicVol: 50, sfxVol: 50 },
            activeQuest: null,
            tutorialStep: 0,
            fixedQuestIndex: 0,
            orderRefreshesLeft: 0,
            lastQuestType: null,
            buyMode: 1, // 1, 5 veya 'max'
            activeMerchantItems: []
        };

const RANKS_DB = [
    { id: 0, name: 'Çırak Çiftçi', cost: 0, xp: 0, bonus: 0, desc: 'Henüz yolun başındasın.' },
    { id: 1, name: 'Kalfa', cost: 4000, xp: 10000, bonus: 0.05, desc: 'Tezgâh satışından %5 daha fazla kazan.' }, // %10 -> %5
    { id: 2, name: 'Usta', cost: 40000, xp: 45000, bonus: 0.10, desc: 'Tezgâh satışından %10 daha fazla kazan.' }, // %25 -> %10
    { id: 3, name: 'Toprak Ağası', cost: 200000, xp: 130000, bonus: 0.15, desc: 'Tezgâh satışından %15 daha fazla kazan.' }, // %50 -> %15
    { id: 4, name: 'Çilek Kralı', cost: 800000, xp: 300000, bonus: 0.20, desc: 'Tezgâh satışından %20 daha fazla kazan.' }, // %100 -> %20
    { id: 5, name: 'Efsane', cost: 20000000, xp: 1000000, bonus: 0.30, desc: 'Tezgâh satışından %30 daha fazla kazan.' } // %200 -> %30
];
        
        let nextLandXpCost = 100;

        const COSTS = { SEED: 20, TOOL: 10 };
        let landCost = 100;
        let MERCHANT_XP_REQ = 2000; 
        const SAVE_KEY = 'cilekhanedani';
        let merchantBuyAmount = 1; 

        const ITEMS_INFO = {
            tool: { icon:'<svg class=ic><use href=#i-tool></use></svg>', name:'Alet' }, seed: { icon:'<svg class=ic><use href=#i-seed></use></svg>', name:'Tohum' }, strawberry: { icon:'<svg class=ic><use href=#i-strawberry></use></svg>', name:'Çilek' },
            jam: { icon:'<svg class=ic><use href=#i-jam></use></svg>', name:'Reçel' }, strawberry_milk: { icon:'<svg class=ic><use href=#i-milkshake></use></svg>', name:'Çilekli Süt' }, pie: { icon:'<svg class=ic><use href=#i-pie></use></svg>', name:'Turta' }, juice: { icon:'<svg class=ic><use href=#i-juice></use></svg>', name:'M.Suyu' },
            icecream: { icon:'<svg class=ic><use href=#i-icecream></use></svg>', name:'Dondurma' }, candy: { icon:'<svg class=ic><use href=#i-candy></use></svg>', name:'Şeker' },
            flour: { icon:'<svg class=ic><use href=#i-flour></use></svg>', name:'Un' }, milk: { icon:'<svg class=ic><use href=#i-milk></use></svg>', name:'Süt' }, sugar: { icon:'<svg class=ic><use href=#i-sugar></use></svg>', name:'Toz Şeker' }, ice: { icon:'<svg class=ic><use href=#i-ice></use></svg>', name:'Buz' },
            tavuk: { icon:'<svg class=ic><use href=#i-drum></use></svg>', name:'Tavuk' },
            dag: { icon:'<svg class=ic><use href=#i-bdag></use></svg>', name:'Dağ Çileği' }, beyaz: { icon:'<svg class=ic><use href=#i-bbeyaz></use></svg>', name:'Beyaz Çilek' }, altin: { icon:'<svg class=ic><use href=#i-baltin></use></svg>', name:'Altın Çilek' }, balik: { icon:'<svg class=ic><use href=#i-fish></use></svg>', name:'Balık' }
        };

        const BUFFS = { sat: ['shop', 'Pazar bereketi', 'Tezgâh 10 dakika iki kat hızlı satar'], tarla: ['seed', 'Bereketli yağmur', 'Çilekler 10 dakika iki kat çabuk büyür'], tesis: ['factory', 'Usta günü', 'Tesisler 10 dakika %50 hızlı çalışır'] }, BUFF_MS = 600000, buffOn = k => !!GAME.buff && GAME.buff[k] > Date.now();
        // Bilgi Ağacı: 12 basamak, her birinde iki yoldan biri seçilir. fx: eski beceri adlarıyla etki gücü
        const SK12 = [
            { id: 'f1', cat: 'Çiftlik', xp: 400, cost: 300, o: [{ n: 'Çabuk Toprak', d: 'Çilekler %20 daha çabuk büyür', i: ['seed', 'hourglass'], fx: { grow: 4 } }, { n: 'Bol Hasat', d: 'Her hasatta 1 çilek fazla gelir', i: ['basket', '+1'], fx: { harvest_boost: 1 } }] },
            { id: 'f2', cat: 'Çiftlik', xp: 6000, cost: 6000, o: [{ n: 'Çevik Ekip', d: 'Tarla yardımcıları %50 hızlanır', i: ['farm', 'bolt'], fx: { crew_speed: 5 } }, { n: 'Altın Eller', d: 'Elinle topladığında 2 çilek fazla gelir', i: ['strawberry', '+2'], fx: { el2: 1 } }] },
            { id: 'f3', cat: 'Çiftlik', xp: 40000, cost: 45000, o: [{ n: 'Temiz Toprak', d: 'Boş tarlada ot 20 saniye yerine 4 dakikada çıkar', i: ['weed', 'hourglass'], fx: { auto_clean: 9 } }, { n: 'Güçlü Kollar', d: 'Engeller yarı sürede kalkar, her biri altın bırakır', i: ['tool', 'coin'], fx: { dig_speed: 8, dig2: 1 } }] },
            { id: 'f4', cat: 'Çiftlik', xp: 180000, cost: 500000, o: [{ n: 'Şanslı Hasat', d: 'Hasadın %15 ihtimalle ikiye katlanır', i: ['strawberry', 'x2'], fx: { lucky_harvest: 10 } }, { n: 'Nadir Tohumcu', d: 'Dağ, beyaz ve altın çilekten 1 tane fazla toplarsın', i: ['baltin', '+1'], fx: { kind2: 1 } }] },
            { id: 'u1', cat: 'Üretim', xp: 12000, cost: 10000, o: [{ n: 'Hızlı Kazan', d: 'Bütün tesisler %12 çabuk üretir', i: ['gear', 'bolt'], fx: { master: 5 } }, { n: 'Tutumlu Tarif', d: 'Üretimde %8 daha az malzeme harcanır', i: ['jam', '%'], fx: { recipe_saver: 8 } }] },
            { id: 'u2', cat: 'Üretim', xp: 35000, cost: 60000, o: [{ n: 'Çalışkan Ekip', d: 'Üretimcisi olan tesis %20 daha çabuk üretir', i: ['user', 'bolt'], fx: { staff_speed: 5 } }, { n: 'Çift Ürün', d: 'Üretim %10 ihtimalle iki ürün verir', i: ['jam', 'x2'], fx: { double_prod: 10 } }] },
            { id: 'u3', cat: 'Üretim', xp: 90000, cost: 220000, o: [{ n: 'Hızlı İnşaat', d: 'Tesis yükseltmeleri yarı sürede biter', i: ['construct', 'hourglass'], fx: { builder: 14 } }, { n: 'Ucuz Tadilat', d: 'Tesis yükseltmeleri %12 ucuzlar', i: ['hammer', '%'], fx: { upgrade_saver: 8 } }] },
            { id: 'u4', cat: 'Üretim', xp: 260000, cost: 1800000, o: [{ n: 'Gündüz Vardiyası', d: 'Sen oyundayken tesisler %20 çabuk üretir', i: ['sun', 'bolt'], fx: { day: 1 } }, { n: 'Gece Vardiyası', d: 'Sen yokken üretim ve satış %50 fazla olur', i: ['moon', '+'], fx: { nightw: 1 } }] },
            { id: 't1', cat: 'Ticaret', xp: 2500, cost: 2500, o: [{ n: 'Tatlı Dil', d: 'Tezgâhta her şey %6 pahalıya satılır', i: ['handshake', 'coin'], fx: { sell_boost: 6 } }, { n: 'Kalabalık Pazar', d: 'Tezgâhta satış %25 hızlanır', i: ['user', '+'], fx: { crowd: 1 } }] },
            { id: 't2', cat: 'Ticaret', xp: 15000, cost: 25000, o: [{ n: 'Geniş Tezgâh', d: 'Tezgâhına bir raf eklenir', i: ['crate', '+1'], fx: { order_slot: 1 } }, { n: 'Rağbet Avcısı', d: 'Köylünün aradığı ürün %40 yerine %65 pahalıya gider', i: ['star', 'coin'], fx: { refresh_orders: 5 } }] },
            { id: 't3', cat: 'Ticaret', xp: 60000, cost: 150000, o: [{ n: 'Sıkı Pazarlık', d: 'Gezgin tüccar her şeyi %10 ucuza verir', i: ['merchant', '%'], fx: { merchant: 5 } }, { n: 'Tüccar Dostu', d: 'Tüccar %30 sık gelir, altın verip hemen çağırabilirsin', i: ['tent', 'hourglass'], fx: { han: 7, merchant_call: 2 } }] },
            { id: 't4', cat: 'Ticaret', xp: 330000, cost: 2000000, o: [{ n: 'Çarşı', d: 'Tezgâhına iki raf daha eklenir', i: ['crate', '+2'], fx: { order_slot: 2 } }, { n: 'Meşhur Çiftlik', d: 'Kamyon ve köylüler %40 fazla öder', i: ['handshake', '+'], fx: { famous: 1 } }] }
        ];
        function getSkillLevel(id) { if (id === 'quick_buy') return 1; const k = GAME.sk; let s = 0; if (k) for (const n of SK12) { const c = k[n.id]; if (c !== undefined) s += n.o[c].fx[id] || 0; } return s; }
        const SKILLS_OLD = [
            { id: 'grow', cat: 'Çiftlik', name: 'Hızlı Büyüme', desc: "Büyüme süresi kısalır: {v}", vals: ['%5', '%10', '%14', '%19', '%23'], maxLevel: 5, baseCost: 100, finalCost: 120000, baseXP: 400 },
            { id: 'quick_buy', cat: 'Çiftlik', name: 'Hızlı Eller ', desc: 'Tohum ve Aleti toplu alma menüsünü açar.', maxLevel: 1, baseCost: 200, finalCost: 3000, baseXP: 600 }, 
            { id: 'crew_speed', cat: 'Çiftlik', name: 'Çevik Yardımcılar', desc: "Ekici, toplayıcı ve temizlikçi hızlanır: {v}", vals: ['%10', '%20', '%30', '%40', '%50'], maxLevel: 5, baseCost: 600, finalCost: 200000, baseXP: 3000 },
            { id: 'dig_speed', cat: 'Çiftlik', name: 'Güçlü Kollar', desc: "Taş, ağaç ve kütük kaldırma süresi kısalır: {v}", vals: ['%6', '%12', '%18', '%24', '%30'], maxLevel: 5, baseCost: 500, finalCost: 150000, baseXP: 2500 },
            { id: 'staff_speed', cat: 'Üretim', name: 'Çalışkan Ekip', desc: "Üretimcisi çalışan tesis daha hızlı üretir, tedarikçiler de hızlanır: {v}", vals: ['%4', '%8', '%12', '%16', '%20'], maxLevel: 5, baseCost: 1500, finalCost: 400000, baseXP: 25000 },
            { id: 'clean', cat: 'Çiftlik', name: 'Temizlikçi', desc: "Elle temizleme süresi kısalır (başlangıç 12 sn): {v}", vals: ['10 sn', '8 sn', '6 sn'], maxLevel: 3, baseCost: 250, finalCost: 100000, baseXP: 1200 },
            { id: 'auto_clean', cat: 'Çiftlik', name: 'Oto Bakım', desc: "Boş tarlada ot daha geç çıkar (başlangıç 20 sn): {v}", vals: ['45 sn', '70 sn', '95 sn'], maxLevel: 3, baseCost: 500, finalCost: 150000, baseXP: 4000 },
            { id: 'harvest_boost', cat: 'Çiftlik', name: 'Hasat Artışı <svg class=ic><use href=#i-basket></use></svg>', desc: "Hasatta ekstra çilek: {v}", vals: ['+1', '+2', '+4'], maxLevel: 3, baseCost: 1000, finalCost: 250000, baseXP: 10000 },
            { id: 'builder', cat: 'Üretim', name: 'Hızlı İnşaat', desc: "Bina yükseltme süresi kısalır: {v}", vals: ['%5', '%10', '%14'], maxLevel: 3, baseCost: 800, finalCost: 150000, baseXP: 12000 },
            { id: 'merchant', cat: 'Ticaret', name: 'Pazarlıkçı', desc: "Tüccar fiyatlarında indirim: {v}", vals: ['%2', '%4', '%6'], maxLevel: 3, baseCost: 250, finalCost: 120000, baseXP: 18000 },
            { id: 'han', cat: 'Ticaret', name: 'HAN (Otel)', desc: "Tüccarın gelme aralığı kısalır: {v}", vals: ['%5', '%10', '%14'], maxLevel: 3, baseCost: 300, finalCost: 120000, baseXP: 20000 },
            { id: 'refresh_orders', cat: 'Ticaret', name: 'Sıkı Pazarlık <svg class=ic><use href=#i-handshake></use></svg>', desc: "Rağbet gören ürün daha da pahalıya satılır: {v}", vals: ['+%5', '+%10', '+%15'], maxLevel: 3, baseCost: 1200, finalCost: 150000, baseXP: 24000 },
            { id: 'master', cat: 'Üretim', name: 'Usta', desc: "Üretim süresi kısalır: {v}", vals: ['%2,5', '%5', '%7,5', '%10', '%12,5'], maxLevel: 5, baseCost: 1000, finalCost: 300000, baseXP: 32000 },
            { id: 'seed_saver', cat: 'Çiftlik', name: 'Tohum Tasarrufu', desc: "Ekimde tohumun harcanmama şansı: {v}", vals: ['%2', '%4', '%6', '%8', '%10'], maxLevel: 5, baseCost: 300, finalCost: 100000, baseXP: 2000 },
            { id: 'harvest_gold', cat: 'Çiftlik', name: 'Pazar Tezgâhı', desc: "Her hasatta ek altın (pazar fiyatının yüzdesi): {v}", vals: ['%1,5', '%3', '%4,5', '%6', '%7,5'], maxLevel: 5, baseCost: 500, finalCost: 200000, baseXP: 5000 },
            { id: 'lucky_harvest', cat: 'Çiftlik', name: 'Şanslı Hasat', desc: "Hasatta çileğin ikiye katlanma şansı: {v}", vals: ['%1,5', '%3', '%4,5', '%6', '%7,5'], maxLevel: 5, baseCost: 700, finalCost: 250000, baseXP: 8000 },
            { id: 'double_prod', cat: 'Üretim', name: 'Çift Üretim', desc: "Üretimde çift ürün çıkma şansı: {v}", vals: ['%1', '%2', '%3', '%4', '%5'], maxLevel: 5, baseCost: 1000, finalCost: 300000, baseXP: 15000 },
            { id: 'cheap_seed', cat: 'Ticaret', name: 'Toptancı', desc: "Tohum fiyatı ucuzlar: {v}", vals: ['%1,5', '%3', '%4,5', '%6', '%7,5'], maxLevel: 5, baseCost: 400, finalCost: 100000, baseXP: 3000 },
            { id: 'sell_boost', cat: 'Ticaret', name: 'Tatlı Dil', desc: "Tezgâhta her ürün daha pahalıya satılır: {v}", vals: ['%1', '%2', '%3', '%4', '%5'], maxLevel: 5, baseCost: 800, finalCost: 250000, baseXP: 10000 },
            { id: 'order_slot', cat: 'Ticaret', name: 'Geniş Tezgâh', desc: "Tezgâha ek raf: {v}", vals: ['+1', '+2'], maxLevel: 2, baseCost: 1500, finalCost: 200000, baseXP: 25000 },
            { id: 'xp_boost', cat: 'Gelişim', name: 'Bilge Çiftçi', desc: "Kazanılan tüm XP artar: {v}", vals: ['%1,5', '%3', '%4,5', '%6', '%7,5'], maxLevel: 5, baseCost: 600, finalCost: 150000, baseXP: 6000 },
            { id: 'quest_master', cat: 'Gelişim', name: 'Görev Ustası', desc: "Görev değiştirme bekleme süresi (başlangıç 4 dk): {v}", vals: ['3 dk 30 sn', '3 dk', '2 dk 30 sn'], maxLevel: 3, baseCost: 600, finalCost: 100000, baseXP: 7000 },
            { id: 'xp_prod', cat: 'Üretim', name: 'Fabrika Tecrübesi', desc: "Her üretimde ek XP: {v}", vals: ['+3', '+6', '+9', '+12', '+15'], maxLevel: 5, baseCost: 500, finalCost: 150000, baseXP: 7000 },
            { id: 'recipe_saver', cat: 'Üretim', name: 'Verimli Tarif', desc: "Üretim malzemeleri daha az harcanır: {v}", vals: ['%1', '%2', '%3', '%4', '%5'], maxLevel: 5, baseCost: 900, finalCost: 200000, baseXP: 12000 },
            { id: 'upgrade_saver', cat: 'Üretim', name: 'Tasarruflu Tadilat', desc: "Bina yükseltme maliyeti (altın ve malzeme) azalır: {v}", vals: ['%1,5', '%3', '%4,5'], maxLevel: 3, baseCost: 1200, finalCost: 200000, baseXP: 20000 },
            { id: 'merchant_call', cat: 'Ticaret', name: 'Tüccar Çağrısı', desc: "Tüccarı altın karşılığı hemen çağırabilirsin. Çağırma ücreti normal tarifenin: {v}", vals: ['%100','%75','%50'], maxLevel: 3, baseCost: 1000, finalCost: 150000, baseXP: 20000 },
        ];

const BUILDINGS_DB = [
    //  GÜNCELLENDİ: Reçel Maliyeti 12 -> 8 Çilek oldu.
    { id: 'jam_factory', name: 'Reçel Fabrikası', cost: 350, xp: 300, rank: 0, icon: '<svg class=ic><use href=#i-factory></use></svg>', product: 'jam', baseRecipe: { strawberry: 8 }, output: 1, baseTime: 8000, desc: 'Reçel (<svg class=ic><use href=#i-jam></use></svg>) üretimi sağlar.', upgrade: { money: 300, item: 'jam', raw: 'strawberry', itemAmt: 4, rawAmt: 50 } },
    
    // Diğerleri aynı kalıyor:
    { id: 'milk_factory', name: 'Tarihi Çilekli Süt', cost: 20000, xp: 12000, rank: 1, buildItem: 'jam', buildAmt: 30, icon: '<svg class=ic><use href=#i-milkshake></use></svg>', product: 'strawberry_milk', baseRecipe: { strawberry: 7, milk: 15 }, output: 1, baseTime: 7000, desc: 'Efsanevi Çilekli Süt (<svg class=ic><use href=#i-milkshake></use></svg>) üretir.', upgrade: { money: 450, item: 'strawberry_milk', raw: 'milk', itemAmt: 4, rawAmt: 20 } },
    
    { id: 'juice_bar', name: 'Meyve Sıkacağı', cost: 65000, xp: 46000, rank: 2, buildItem: 'strawberry_milk', buildAmt: 30, icon: '<svg class=ic><use href=#i-juice></use></svg>', product: 'juice', baseRecipe: { strawberry: 11, sugar: 12 }, output: 1, baseTime: 6000, desc: 'Meyve Suyu (<svg class=ic><use href=#i-juice></use></svg>) üretimi sağlar.', upgrade: { money: 600, item: 'juice', raw: 'sugar', itemAmt: 5, rawAmt: 15 } },
    
    { id: 'bakery', name: 'Fırın', cost: 280000, xp: 95000, rank: 2, buildItem: 'juice', buildAmt: 30, icon: '<svg class=ic><use href=#i-bakery></use></svg>', product: 'pie', baseRecipe: { strawberry: 8, jam: 2, flour: 15, milk: 8 }, output: 1, baseTime: 12000, desc: 'Turta (<svg class=ic><use href=#i-pie></use></svg>) üretimi sağlar. Reçele ihtiyaç duyar!', upgrade: { money: 800, item: 'pie', raw: 'flour', itemAmt: 4, rawAmt: 25 } },

    { 
        id: 'icecream_shop', 
        name: 'Dondurmacı', 
        cost: 1100000, 
        xp: 170000, rank: 3, buildItem: 'pie', buildAmt: 25, 
        icon: '<svg class=ic><use href=#i-icecream></use></svg>', 
        product: 'icecream', 
        baseRecipe: { strawberry_milk: 4, ice: 15, sugar: 8 }, 
        output: 1, 
        baseTime: 10000, 
        desc: 'Dondurma (<svg class=ic><use href=#i-icecream></use></svg>) üretimi sağlar. Çilekli süte ihtiyaç duyar!', 
        upgrade: { money: 1200, item: 'icecream', raw: 'strawberry_milk', itemAmt: 4, rawAmt: 10 } 
    },
    
    { 
        id: 'candy_factory', 
        name: 'Şekerci', 
        cost: 4600000, 
        xp: 330000, rank: 4, buildItem: 'icecream', buildAmt: 20, 
        icon: '<svg class=ic><use href=#i-candy></use></svg>', 
        product: 'candy', 
        baseRecipe: { juice: 3, sugar: 20 }, 
        output: 2, 
        baseTime: 15000, 
        desc: 'Şeker (<svg class=ic><use href=#i-candy></use></svg>) üretimi sağlar. Meyve suyuna ihtiyaç duyar!', 
        upgrade: { money: 1500, item: 'candy', raw: 'juice', itemAmt: 8, rawAmt: 8 } 
    }
];
        // --- RPG QUEST NAMES ---
        const RPG_TITLES = [
            "Acemi Adımları", "İlk Hasat", "Toprakla Tanışma", "Çiftçinin Yolu", "Ticaretin Sırları", 
            "Genişleme Vakti", "Bereketli Topraklar", "Sanayi Devrimi", "Ustalık Yolu", "Tatlı Hayat",
            "Büyük Hedefler", "Efsanevi Lezzetler", "Krallığa Doğru", "Zenginlik Rüyası", "Toprak Ağası"
        ];

       // --- QUEST GENERATOR ---
const QTXT = {
    harvest:[["Büyük Hasat","{n} kez çilek hasat et."],["Bereket Zamanı","Tarlalardan {n} hasat yap."],["Sepetler Dolsun","{n} çilek topla."]],
    plant:[["Ekim Vakti","{n} adet tohum ek."],["Yeşil Başlangıç","Toprağa {n} tohum bırak."]],
    clean:[["Zararlı Mücadelesi","{n} kez ot veya zararlı temizle."],["Bahar Temizliği","Tarlada {n} temizlik yap."]],
    money:[["Ticari Hedef","{n} altın kazan."],["Kasa Doldur","Toplamda {n} altın gelir elde et."]],
    spend:[["Yatırım Yap","Tohum veya alet için {n} altın harca."],["Stok Yenile","{n} altınlık tohum/alet al."]],
    order:[["Tezgâh Bereketi","{n} ürün sat."],["Müşteri Memnuniyeti","Köylüye {n} ürün sat."]],
    merch:[["Pazarlıkçı","Gezgin Tüccardan {n} kez alışveriş yap."],["Tüccar Dostluğu","Tüccardan {n} ürün kalemi satın al."]],
    xp:[["Tecrübe Kazan","{n} XP kazan."],["Usta Yolu","Toplam {n} XP topla."]],
    skill:[["Kişisel Gelişim","Bilgi Ağacı'ndan 1 geliştirme satın al."]],
    land:[["Toprak Ağası","Yeni bir arazi satın al."]]
};
function qt(k, n) { const a = QTXT[k][Math.floor(Math.random() * QTXT[k].length)]; return { title: a[0], desc: a[1].replace('{n}', n) }; }

function usableGoods() {
    const g = ['strawberry']; const P = GAME.producers;
    if (P.milk_factory || P.bakery) g.push('milk');
    if (P.juice_bar || P.icecream_shop || P.candy_factory) g.push('sugar');
    if (P.bakery) g.push('flour');
    if (P.icecream_shop) g.push('ice');
    return g;
}
// Tek para birimi (altin degeri) -> altin / XP / ise yarar mal karisimi
function mkReward(v, bias) {
    v = Math.max(20, Math.round(v)); const r = {};
    const roll = bias || ['gold', 'gold', 'xp', 'goods'][Math.floor(Math.random() * 4)];
    if (roll === 'xp') { r.money = Math.max(5, Math.round(v * 0.4 / 5) * 5); r.xp = Math.max(5, Math.round(v * 0.35)); }
    else if (roll === 'goods') {
        const o = usableGoods(); const k = o[Math.floor(Math.random() * o.length)];
        r[k] = Math.max(1, Math.floor(v * 0.7 / itemValue(k))); r.money = Math.max(5, Math.round(v * 0.3 / 5) * 5);
    } else r.money = Math.max(5, Math.round(v / 5) * 5);
    return r;
}
function rehydrateQuest(q) {
    if (!q) return;
    if (!q.chk) {
        if (q.type === 'own_land') q.chk = { t: 'land' };
        else if (q.type.startsWith('build_')) q.chk = { t: 'build', id: q.type.slice(6) };
        else if (q.type === 'upgrade_jam') q.chk = { t: 'level', id: 'jam_factory' };
        else if (q.type === 'hold_check' && q.resource) q.chk = { t: 'hold', id: q.resource };
    }
    const c = q.chk; if (!c) return;
    if (c.t === 'land') q.checkFn = () => GAME.totalCells >= q.target;
    else if (c.t === 'build') q.checkFn = () => !!GAME.producers[c.id];
    else if (c.t === 'level') q.checkFn = () => !!GAME.producers[c.id] && GAME.producers[c.id].level >= q.target;
    else if (c.t === 'hold') q.checkFn = () => (GAME.inventory[c.id] || 0) >= q.target;
}
function syncQuest(q) {
    if (!q.checkFn) rehydrateQuest(q);
    const c = q.chk; if (!c) return;
    if (c.t === 'land') q.current = Math.min(q.target, GAME.totalCells);
    else if (c.t === 'level') q.current = Math.min(q.target, GAME.producers[c.id] ? GAME.producers[c.id].level : 0);
    else if (c.t === 'hold') q.current = Math.min(q.target, GAME.inventory[c.id] || 0);
    else if (c.t === 'build' && q.checkFn()) q.current = q.target;
}
function rerollHtml(isReady) {
    if (isReady || (GAME.tutorialStep !== 0 && GAME.tutorialStep < 10) || GAME.fixedQuestIndex < 6) return '';
    const left = Math.ceil(((GAME.questRerollAt || 0) - Date.now()) / 1000);
    if (left > 0) return `<div class="reroll-note">Görev değiştirme: ${Math.floor(left / 60)}:${('0' + (left % 60)).slice(-2)}</div>`;
    return `<button class="btn-reroll" onclick="rerollQuest()">Görevi Değiştir</button>`;
}
function rerollQuest() {
    if (Date.now() < (GAME.questRerollAt || 0)) return playSystemBeep('error');
    GAME.questRerollAt = Date.now() + 240000 - 30000 * getSkillLevel('quest_master');
    GAME.activeQuest = null; generateNewQuest(); playSystemBeep('click'); updateUI();
}

function getNextQuest(index) {
    // --- Ogretici (sabit) ---
    if (index === 0) return { title: "Hoşgeldin", type:'clean_land', text:"Tarlayı Temizle", target:1, reward:{seed:2}, desc: "Çiftçiliğe başlamak için önce tarlanı temizle." };
    if (index === 1) return { title: "İlk Ekim", type:'plant_seed', text:"Tohum Ek", target:1, reward:{money:15}, desc: "Temiz toprağa tohum ek." };
    if (index === 2) return { title: "Hasat Zamanı", type:'harvest_strawberry', text:"İlk Hasat", target:1, reward:{money:20, seed:2}, desc: "Çileklerin olgunlaştı, topla." };
    if (index === 3) return { title: "Ticaret", type:'money_gained', text:"Sermaye Yap", target:50, reward:{seed:5}, desc: "Pazarda tezgâha çilek koy, kasadan 50 altın topla." };
    if (index === 4) return { title: "Genişleme", type:'own_land', text:"Yeni Arazi", target:2, chk:{t:'land'}, reward:{money:90}, desc: "Malzeme bölümünden yeni bir arazi satın al." };
    if (index === 5) return { title: "Rutin İşler", type:'harvest_strawberry', text:"Çiftçilik", target:10, reward:{money:50, seed:5}, desc: "10 çilek hasat et." };

    return null;
}

        // --- STATE ---
        let merchantState = 'away'; 
        let nextMerchantTime = Date.now() + 20000;
        let tooltipTimeout;
        let orderRefreshTime = 240;
        
        const audioCtx = new (window.AudioContext || window.webkitAudioContext)();
        function startMusicOnInteraction() {
            if (audioCtx.state === 'suspended') audioCtx.resume();
            if (document.getElementById('fin') && GAME.settings.musicVol > 0 && !isMusicPlaying) startMusicLoop();
        }

function init() {
    loadGame(); extrasInit(); melInit(); paintInit(); raceInit(); seferInit(); chefInit(); jobsInit(); GAME.till = Object.assign({ t: GAME.lastSave || Date.now(), l: 1 }, GAME.till); stallInit(); GAME.catWear = GAME.catWear || []; for (const i of GAME.items) if (i.t === 'kedievi' && i.acc && !GAME.catWear.includes(i.acc)) GAME.catWear.push(i.acc); GAME.till = Object.assign({ t: GAME.lastSave || Date.now(), l: 1 }, GAME.till); v8Init(); v9Init(); v10Init(); v14Init();
    if(GAME.activeQuest) rehydrateQuest(GAME.activeQuest);
    for (const id in GAME.producers) { const pp = GAME.producers[id]; pp.level = Math.min(10, pp.level); pp.maxStorage = Math.max(pp.maxStorage || 5, depoAt(pp.level)); pp.storage = Math.min(pp.storage || 0, pp.maxStorage || 5); if (pp.level < 10) pp.auto = false; if (pp.level < 5) pp.autoCollect = false; }
    if(!GAME.startedAt) GAME.startedAt = Date.now();
    
    // 1. Yükleme Ekranı Gizleme
    setTimeout(() => {
        const screen = document.getElementById('loading-screen');
        if(screen) {
            screen.classList.add('fade-out'); 
            setTimeout(() => { screen.style.display = 'none'; }, 500);
        }
    }, 2000);
    
    // Splash Hide (Android)
    if (window.Capacitor && Capacitor.Plugins && Capacitor.Plugins.SplashScreen) {
        Capacitor.Plugins.SplashScreen.hide();
    }

    // Splash Bar Animasyonu
    let progress = 0; const spT = performance.now();
    const bar = document.getElementById('splash-bar');
    const txt = document.getElementById('loading-pct');
    const screen = document.getElementById('splash-screen');
    { const T = ['Tesisin üstündeki sol balon toplar, sağ balon üretir', 'Tezgâhtar tutarsan raflar sen yokken de dolar', 'Tesisin yanına tarla kurarsan daha hızlı üretir', 'Kedini okşa, kargaları kovalasın', 'Uzağa atılan oltaya nadir balık gelir', 'Art arda hasat yaparsan seri altın kazandırır']; document.getElementById('sp-tip').textContent = T[Math.floor(Math.random() * T.length)]; }
    const interval = setInterval(() => {
        { const t = Math.min(1, (performance.now() - spT) / 1900); progress = Math.round(100 * (1 - Math.pow(1 - t, 1.6))); } // yavaş telefonda uzamasın
        if (progress > 100) progress = 100;
        if (bar) bar.style.width = progress + '%';
        if (txt) txt.textContent = progress;
        if (progress >= 100) {
            clearInterval(interval);
            setTimeout(() => {
                if(screen) {
                    screen.classList.add('fade-out'); World.intro();
                    setTimeout(() => { screen.style.display = 'none'; }, 600);
                }
            }, 500);
        }
    }, 30);

    createInventoryUI();
    
    // ---  KRİTİK DÜZELTME BURADA YAPILDI  ---
    
    // 1. Önce Çiftliği Kur (Eğer yoksa)
    // Bu kod eskiden senin ayarını eziyordu, şimdi önce bu çalışıyor.
    if(GAME.farm.length === 0) {
        GAME.farm[0] = { state: 1, timestamp: Date.now(), hazard: 'weed' };
        GAME.totalCells = 1;
        GAME.tutorialStep = 0; // Varsayılan olarak 0 yapar
    }

    // 2. SONRA "Öğreticiyi Atla" Kontrolünü Yap (Varsa 10 yapıp ezer)
    if (store.getItem('SKIP_TUTORIAL') === 'true') {
        GAME.tutorialStep = 10; // Öğreticiyi atla
        GAME.fixedQuestIndex = 6; // Başlangıç görevlerini de atla (Zor Görevlere Geç)
        
        // Atlayanlara Ufak Bir Başlangıç Paketi (İsteğe bağlı)
        if(GAME.inventory.seed < 5) GAME.inventory.seed = 5;

        // Notu sil
        store.removeItem('SKIP_TUTORIAL');
    }
    // ---------------------------------------------
    
    guideInit();

    World.load(); // arazileri, tesisleri ve kasabayı yerleştir
    const now = Date.now();
    
    // Çevrimdışı Üretim
    processOfflineProduction();
    

    // Zararlı Limiti
    let hazardLimit = 20000; 
    let autoCleanLvl = getSkillLevel('auto_clean');
    if(autoCleanLvl > 0) hazardLimit += (autoCleanLvl * 25000);

    for(let i=0; i<GAME.totalCells; i++) {
        if(!GAME.farm[i]) GAME.farm[i] = { state: 1, timestamp: Date.now(), hazard: 'weed' };
        
        // Büyüme
        if(GAME.farm[i].state === 3) {
            let time = GAME.farm[i].grow || growMs(i);
            let passed = now - GAME.farm[i].timestamp;
            if(passed >= time) {
                GAME.farm[i].state = 4;
            } else {
                setTimeout(() => { if(GAME.farm[i].state===3) setTileState(i, 4); }, time - passed);
            }
        }
        // Temizlik
        else if(GAME.farm[i].state === 5) {
            createCell(i, 5);
            manualClean(i, true);
            continue; 
        }
        // Zararlı
        else if(GAME.farm[i].state === 2) {
            let passed = now - GAME.farm[i].timestamp;
            if (passed > hazardLimit) {
                if(Math.random() < 0.6) {
                    const hazards = ['weed', 'lizard', 'snake', 'mosquito']; 
                    GAME.farm[i].state = 1; 
                    GAME.farm[i].hazard = hazards[Math.floor(Math.random()*hazards.length)];
                    GAME.farm[i].timestamp = now; 
                }
            }
        }
        createCell(i, GAME.farm[i].state);
    }

    // Görev Üretme (Sadece öğretici bitmediyse veya hiç görev yoksa)
    if(!GAME.activeQuest) {
        // Eğer öğretici adımı 10 ise (atlandıysa) direkt normal görev ver
        if(GAME.tutorialStep >= 10) {
            generateNewQuest();
        } 
        // Öğretici aşamasındaysa ve görev yoksa
        else if(GAME.tutorialStep === 0 || GAME.tutorialStep === 1 || GAME.tutorialStep === 2) {
            generateNewQuest(); 
        }
    }

    if(!GAME.settings) GAME.settings = { musicVol: 50, sfxVol: 50 };
    document.getElementById('range-music').value = GAME.settings.musicVol;
    document.getElementById('disp-music').textContent = GAME.settings.musicVol + '%';
    document.getElementById('range-amb').value = GAME.settings.ambVol; document.getElementById('disp-amb').textContent = GAME.settings.ambVol + '%';
    document.getElementById('range-sfx').value = GAME.settings.sfxVol;
    document.getElementById('disp-sfx').textContent = GAME.settings.sfxVol + '%';
    { const hc = document.getElementById('chk-haptic');
      if (hc) { hc.checked = GAME.settings.haptic !== false;
        if (!hapticSupported()) { hc.disabled = true; hc.checked = false; document.getElementById('haptic-note').style.display = 'block'; } } }

    setInterval(updateMerchantTimer, 1000);
    setInterval(checkWeeds, 5000); 
    setInterval(autoLoop, 100); 
    setInterval(updateOrderTimer, 1000);
    setInterval(updateUpgradeTimers, 100); 
    setInterval(autoSave, 500); 
    setInterval(updateTutorial, 500); 

    window.addEventListener('click', function(e){  
        if(GAME.tutorialStep === 3 && document.getElementById('quest-dropdown').classList.contains('visible')) {
            e.stopPropagation(); e.preventDefault(); return; 
        }
        if(GAME.tutorialStep === 4 && document.getElementById('money-dropdown').classList.contains('visible')) {
            e.stopPropagation(); e.preventDefault(); return; 
        }				
        if (!document.getElementById('xp-wrapper').contains(e.target)){
            document.getElementById('quest-dropdown').classList.remove('visible');
        }
        if (!document.getElementById('money-wrapper').contains(e.target)){
            document.getElementById('money-dropdown').classList.remove('visible');
        }
        checkFarmLock();
    });

    // Hoşgeldin Modalı (Sadece öğretici 0 ise göster)
    // Eğer Reset ile geldiysek step 10 olacağı için bu çalışmayacak.
    if(false) {
        showModal("Hoşgeldin Çiftçi! ", "<p>Sana küçük bir çiftlik miras kaldı.</p><p>Kendi çilek imparatorluğunu kurmak için büyük fırsat.</p><p>Hadi işe koyulalım, parmağı (<svg class=ic><use href=#i-handdown></use></svg>) takip et!</p>", [
            {
                text:"Başlayalım", 
                bg:"#4caf50",
                fn: () => {
                    GAME.tutorialStep = 1; 
                    updateTutorial();
                }
            }
        ]);
    }

    document.getElementById('chk-night').checked = GAME.settings.night !== false; document.getElementById('sel-gfx').value = GAME.settings.gfx || 'auto'; World.setQuality(GAME.settings.gfx || 'auto');
    flushUI();
    checkAndBuyLandRight();
    
    if (GAME.buyMode === 'max') GAME.buyMode = 100;
    const btnMode = document.getElementById('btn-buy-mode');
    if(btnMode) {
        btnMode.textContent = (GAME.buyMode === 'max') ? "MAX" : GAME.buyMode + "x";
        if(GAME.buyMode !== 1) btnMode.classList.add('active');
    }
}

        // --- TUTORIAL SYSTEM ---
        function updateTutorial() {
            const ptr = document.getElementById('tutorial-pointer');
            const blocker = document.getElementById('tutorial-blocker');
            document.querySelectorAll('.tutorial-focus').forEach(el => el.classList.remove('tutorial-focus')); 
            document.body.classList.remove('tutorial-active');
            ptr.style.display = 'none';
            blocker.style.display = 'none';

            if(GAME.tutorialStep === 0) return;

            // Step 1: Arazi Temizle
            if(GAME.tutorialStep === 1) {
                if(GAME.farm[0].state === 1) {
                    pointToElement(World.cell(0), "Tarlayı Temizle");
                } 
            }
            // Step 2: Görevi Aç 
            else if(GAME.tutorialStep === 2) {
                const questDrop = document.getElementById('quest-dropdown');
                if(!questDrop.classList.contains('visible')) {
                    pointToElement(document.getElementById('xp-container'), "Görevi Aç");
                }
            }
            // Step 3: Ödülü Al
            else if(GAME.tutorialStep === 3) {
                 const claimBtn = document.querySelector('.btn-claim.ready');
                 if(claimBtn) {
                     pointToElement(claimBtn, "Ödülü Al!");
                 } else {
                     const questDrop = document.getElementById('quest-dropdown');
                     if(!questDrop.classList.contains('visible')) {
                        GAME.tutorialStep = 2; 
                     }
                 }
            }
            // Step 4: Rütbeni Gör
            else if(GAME.tutorialStep === 4) {
                 document.getElementById('quest-dropdown').classList.remove('visible');
                 const moneyDrop = document.getElementById('money-dropdown');
                 
                 if(!moneyDrop.classList.contains('visible')) {
                    pointToElement(document.getElementById('money-container'), "Rütbeni Gör");
                 } else {
                    const wrapper = document.getElementById('money-wrapper');
                    wrapper.classList.add('tutorial-focus');
                    document.body.classList.add('tutorial-active');
                 }
            }
            // Step 5: Tohum Ek
            else if(GAME.tutorialStep === 5) {
                document.getElementById('money-dropdown').classList.remove('visible'); 
                if(GAME.farm[0].state === 2) {
                    pointToElement(World.cell(0), "Tohum Ek");
                }
            }
            // Step 6: Bekle
            else if(GAME.tutorialStep === 6) {
                if(GAME.farm[0].state === 4) {
                    GAME.tutorialStep = 7;
                    updateTutorial();
                    return;
                }
                blocker.style.display = 'flex'; 
            }
            // Step 7: Hasat Et
            else if(GAME.tutorialStep === 7) {
                if(GAME.farm[0].state === 4) {
                    pointToElement(World.cell(0), "Hasat Et!");
                }
            }
        }

        function pointToElement(el, text) {
            if(!el) return;
            World.setTutTile(!!el.isTile); if(el.isTile) World.focusTile(0);
            const ptr = document.getElementById('tutorial-pointer');
            const msg = document.getElementById('tutorial-msg');
            const rect = el.getBoundingClientRect();
            
            if(text) msg.textContent = text;
            ptr.style.display = 'flex';
            
            let leftPos = rect.left + rect.width/2;
            ptr.style.left = leftPos + 'px'; 
            
            if (rect.top < 150) {
                 ptr.innerHTML = '<div class="tutorial-emoji"><svg class=ic><use href=#i-handup></use></svg></div><div class="tutorial-text" id="tutorial-msg">'+(text||'')+'</div>';
                 ptr.style.top = (rect.bottom + 10) + 'px';
            } else {
                 ptr.innerHTML = '<div class="tutorial-text" id="tutorial-msg">'+(text||'')+'</div><div class="tutorial-emoji"><svg class=ic><use href=#i-handdown></use></svg></div>';
                 ptr.style.top = (rect.top - 80) + 'px';
            }
            
            el.classList.add('tutorial-focus');
            document.body.classList.add('tutorial-active');
        }

let resetting = false;
function saveGame(manual = false) {
    if (resetting) return;
    try {
        GAME.lastSave = Date.now();

        //  YENİ: Tüccar Durumunu ve Süresini Kaydet
        // (Değişkenleri GAME nesnesine aktarıyoruz)
        GAME.merchantState = merchantState;
        GAME.nextMerchantTime = nextMerchantTime;

        store.setItem(SAVE_KEY, JSON.stringify(GAME));
        
        if(manual) { 
            showModal("Kaydedildi", "Oyun başarıyla kaydedildi.", [{text:"Tamam", bg:"#4caf50"}]); 
            playSystemBeep('high'); 
        }
    } catch(e) { 
        if(manual) showModal("Hata", "Kayıt yapılamadı!", [{text:"Kapat", bg:"#f44336"}]); 
    }
}
function loadGame() {
    const saved = store.getItem(SAVE_KEY);
    if(saved) {
        try {
            const parsed = JSON.parse(saved);
            
            // Verileri yükle
            Object.assign(GAME, parsed);
            
            //  YENİ: Tüccar Süresini Geri Yükle (Varsa)
            if(GAME.merchantState) {
                merchantState = GAME.merchantState;
            }
            if(GAME.nextMerchantTime) {
                nextMerchantTime = GAME.nextMerchantTime;
            }

            // --- Envanter Kontrolleri (Eski kodların) ---
            const allItems = [
                'seed', 
                'strawberry', 'jam', 'strawberry_milk', 'pie', 'juice', 'icecream', 'candy',
                'flour', 'milk', 'sugar', 'ice'
            ];
            if (!GAME.inventory) GAME.inventory = {};
            allItems.forEach(item => {
                if(typeof GAME.inventory[item] === 'undefined') {
                    GAME.inventory[item] = 0;
                }
            });

            // --- Diğer Kontroller ---
            if(typeof GAME.rank === 'undefined') GAME.rank = 0;
            if(typeof GAME.fixedQuestIndex === 'undefined') GAME.fixedQuestIndex = 0;
            if(typeof GAME.tutorialStep === 'undefined') GAME.tutorialStep = 0;
            if(typeof GAME.orderRefreshesLeft === 'undefined') GAME.orderRefreshesLeft = 0;
            if(typeof GAME.buyMode === 'undefined') GAME.buyMode = 1;
            if(typeof GAME.landRights === 'undefined') GAME.landRights = 1;
            if(typeof GAME.activeMerchantItems === 'undefined') GAME.activeMerchantItems = []; 
            if(typeof GAME.lastQuestType === 'undefined') GAME.lastQuestType = null;
            if (!GAME.totalCells) GAME.totalCells = 1;
            
            landCost = 100 * Math.pow(1.08, Math.max(0, GAME.totalCells - 1));
            landCost = Math.floor(landCost);

        } catch(e) {
            console.error("Kayıt dosyası yüklenirken hata oluştu:", e);
        }
    }
}
        function autoSave() { saveGame(false); }
        function confirmReset() { showModal("Emin misin?", "Tüm ilerlemen silinecek!", [{text:"Evet, Sıfırla", bg:"#f44336", fn: resetGame}, {text:"Vazgeç", bg:"#9e9e9e"}]); }
        function resetGame() { 
    // 1. Önce "Öğreticiyi Atla" notunu hafızaya kaydet
    
    // 2. Oyunun ana kaydını sil
    resetting = true; // sıfırlarken otomatik kayıt araya girmesin
    store.removeItem(SAVE_KEY); 
    
    // 3. Sayfayı yenile
    location.reload(); 
}

        const HAPTIC = { click: 6, normal: 10, hold: 14, coin: 14, error: [35, 40, 35], high: [25, 60, 25] };
        const NATIVE_H = { click: ['impact', 'LIGHT'], normal: ['impact', 'LIGHT'], hold: ['impact', 'MEDIUM'], coin: ['impact', 'MEDIUM'], error: ['notification', 'ERROR'], high: ['notification', 'SUCCESS'] };
        function nativeHaptics() { const C = (typeof window !== 'undefined') && window.Capacitor; return (C && C.Plugins && C.Plugins.Haptics) || null; }
        function hapticSupported() { return !!nativeHaptics() || (typeof navigator !== 'undefined' && !!navigator.vibrate); }
        function haptic(type) {
            if (GAME.settings && GAME.settings.haptic === false) return;
            const H = nativeHaptics();
            if (H) {
                try { const [k, v] = NATIVE_H[type] || NATIVE_H.normal;
                    Promise.resolve(k === 'impact' ? H.impact({ style: v }) : H.notification({ type: v })).catch(() => {}); } catch (_) {}
                return;
            }
            if (typeof navigator === 'undefined' || !navigator.vibrate) return;
            try { navigator.vibrate(HAPTIC[type] || 10); } catch (_) {}
        }
        let lastBeep = {};
        const SFX = { click: [[520, 0, .05, 'sine', .5]], normal: [[330, 0, .07, 'triangle', .9], [494, .045, .08, 'sine', .6]], coin: [[988, 0, .07, 'sine', .7], [1319, .06, .16, 'sine', .7]], high: [[523, 0, .12, 'triangle', .8], [659, .08, .12, 'triangle', .8], [784, .16, .14, 'triangle', .8], [1047, .24, .28, 'triangle', .8]], error: [[220, 0, .1, 'triangle', 1], [165, .09, .16, 'triangle', 1]] };
        function playSystemBeep(type) { try { beepNow(type); } catch (_) {} }
        function beepNow(type = 'normal') {
            if (helperMode) return; const nowMs = Date.now(); if (nowMs - (lastBeep[type] || 0) < 45) return; lastBeep[type] = nowMs;
            haptic(type); if (GAME.settings.sfxVol <= 0) return; if (audioCtx.state === 'suspended') audioCtx.resume();
            const t0 = audioCtx.currentTime, v = GAME.settings.sfxVol / 100 * .14;
            for (const [f, d, len, w, k] of SFX[type] || SFX.normal) { const o = audioCtx.createOscillator(), g = audioCtx.createGain(); o.type = w; o.frequency.value = f * (type === 'normal' ? .96 + Math.random() * .08 : 1); g.gain.setValueAtTime(0, t0 + d); g.gain.linearRampToValueAtTime(v * k, t0 + d + .008); g.gain.exponentialRampToValueAtTime(.0008, t0 + d + len); o.connect(g); g.connect(audioCtx.destination); o.start(t0 + d); o.stop(t0 + d + len + .02); }
        }
        function updateSetting(type, val) {
            if(type === 'night') { GAME.settings.night = !!val; return; }
            if(type === 'gfx') { GAME.settings.gfx = val; World.setQuality(val); return; }
            if(type === 'haptic') { GAME.settings.haptic = !!val; if(val) haptic('high'); return; }
            val = parseInt(val);
            if(type === 'amb') { GAME.settings.ambVol = val; document.getElementById('disp-amb').textContent = val + '%'; return; }
            if(type === 'music') {
                GAME.settings.musicVol = val;
                document.getElementById('disp-music').textContent = val + '%';
                if(val > 0 && !isMusicPlaying) startMusicLoop();
                if(val === 0) stopMusicLoop();
            } else if(type === 'sfx') {
                GAME.settings.sfxVol = val;
                document.getElementById('disp-sfx').textContent = val + '%'; { const r = document.querySelector('input[type=range][oninput*="sfx"]'); if (r && +r.value !== val) r.value = val; }
            }
        }

        // --- QUEST SYSTEM ---
        function generateNewQuest() {
		if(GAME.tutorialStep >= 3 && GAME.tutorialStep <= 6) {
                return; // Görev üretmeden hemen çık!
            }
            if (GAME.fixedQuestIndex >= 6) { GAME.activeQuest = null; updateQuestUI(); return; }
            const newQ = getNextQuest(GAME.fixedQuestIndex);
GAME.activeQuest = Object.assign({}, newQ, { current: 0, claimed: false });
            rehydrateQuest(GAME.activeQuest);

            // --- OTOMATİK EŞİTLEME (SYNC) ---
            
            // 1. Arazi Görevi Eşitlemesi
            if (GAME.activeQuest.type === 'own_land') {
                GAME.activeQuest.current = GAME.totalCells; 
            }

            // 2. Stok/Biriktirme Görevi Eşitlemesi
            if (GAME.activeQuest.type === 'hold_check' && GAME.activeQuest.resource) {
                // Envanterdeki mevcut sayıyı direkt ilerlemeye yaz
                GAME.activeQuest.current = GAME.inventory[GAME.activeQuest.resource] || 0;
            }
            // -------------------------------

            // Eğer görev zaten tamamlanmışsa (örn: elindeki sayı hedeften büyükse)
            if(GAME.activeQuest.checkFn) {
                if(GAME.activeQuest.checkFn()) GAME.activeQuest.current = GAME.activeQuest.target;
            }
            
            updateQuestUI();
        }

        function trackQuest(action, amount) {
            festTrack(action, amount); jobHit(action, amount);
            if (!GAME.activeQuest || GAME.activeQuest.claimed) return;
            if(GAME.activeQuest.type === action) {
                GAME.activeQuest.current += amount;
            }
            else if(GAME.activeQuest.checkFn) {
                 if(GAME.activeQuest.checkFn()) GAME.activeQuest.current = GAME.activeQuest.target;
            }
            else if (GAME.activeQuest.type === 'produce' && action.startsWith('produce_')) {
                GAME.activeQuest.current += amount;
            }
            if (GAME.activeQuest.current > GAME.activeQuest.target) GAME.activeQuest.current = GAME.activeQuest.target;
            updateQuestUI();
        }

        function claimQuestReward() {
    if (!GAME.activeQuest || GAME.activeQuest.current < GAME.activeQuest.target) return;
    const sq = GAME.activeQuest.supply;
    if (sq) {
        for (const k in sq) if ((GAME.inventory[k] || 0) < sq[k]) { playSystemBeep('error'); return showModal("Eksik Ürün", "Teslim için stoğun yetersiz.", [{text:"Tamam", bg:"#f44336"}]); }
        for (const k in sq) GAME.inventory[k] -= sq[k];
    }
    
    // Ödülleri Dağıt
    for(let key in GAME.activeQuest.reward) {
        if(key === 'money') {
                addMoney(GAME.activeQuest.reward[key]);
        } else if(key === 'xp') {
                addXP(GAME.activeQuest.reward[key]);
        } else {
                if(!GAME.inventory[key]) GAME.inventory[key] = 0;
                GAME.inventory[key] += GAME.activeQuest.reward[key];
        }
    }
    
    playSystemBeep('high');

    //  YENİ: EĞER BU GÖREV 'ALET SATIN AL' GÖREVİYSE, BAYRAĞI DİK!
    // Böylece getNextQuest fonksiyonu bunu görecek ve bir daha vermeyecek.
    if(GAME.activeQuest.type === 'spend_tool') {
        GAME.flags.tool_quest_done = true;
    }

    // Görev İlerlemesi
    if(GAME.tutorialStep === 3) {
        GAME.fixedQuestIndex = 1; 
    } else {
        GAME.fixedQuestIndex++; 
    }

    // Öğretici Kontrolü (Adım 3 ise yeni görev üretme, bekle)
    if (GAME.tutorialStep === 3) {
        GAME.tutorialStep = 4;
        document.getElementById('quest-dropdown').classList.remove('visible');
        checkFarmLock();
        saveGame();
        updateTutorial();
        updateQuestUI(); 
        return; 
    }
    
    generateNewQuest();
    updateUI();
}

        // Şeritteki "Ödülü al" tek dokunuşla verir, pencere açmaz
        let claimedAt = 0;
        function tapQuestLine(ev) {
            if (GAME.jobs && jobsOn()) { ev.stopPropagation(); const i = lineJob(), j = GAME.jobs.L[i]; if (Date.now() - claimedAt < 700) return; if (i < 0) return openBox(); if (j && jobDone(j)) { claimedAt = Date.now(); return claimJob(i, document.getElementById('quest-line')); } return openJobs(); }
            if (Date.now() - claimedAt < 700) return ev.stopPropagation(); const q = GAME.activeQuest; if (!q || q.current < q.target || (GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7)) return toggleQuestDropdown(ev);
            ev.stopPropagation(); const r = Object.keys(q.reward).map(k => '+' + fmtN(q.reward[k]) + ' ' + (k === 'money' ? 'altın' : k === 'xp' ? 'XP' : ITEMS_INFO[k] ? ITEMS_INFO[k].name : k)).join(', '), i = GAME.fixedQuestIndex; claimQuestReward(); if (GAME.fixedQuestIndex !== i) { claimedAt = Date.now(); renderQuestLine(); document.getElementById('quest-dropdown').classList.remove('visible'); toast(`<b>Görev tamam</b>${r}`); }
        }
        function toggleQuestDropdown(event) { 
            event.stopPropagation(); if (GAME.jobs && jobsOn()) return openJobs(); playSystemBeep('click'); 
            const drop = document.getElementById('quest-dropdown');
			// --- YENİ EKLENEN KISIM BAŞLANGIÇ ---
            // Eğer Adım 3 ise (Ödül bekleniyorsa) ve menü zaten açıksa,
            // kapatmaya çalışma, fonksiyondan çık.
            if(GAME.tutorialStep === 3 && drop.classList.contains('visible')) {
                return;
            }
            // --- YENİ EKLENEN KISIM BİTİŞ ---
            drop.classList.toggle('visible'); 
            document.getElementById('money-dropdown').classList.remove('visible'); 
            
            updateQuestUI();
            checkFarmLock(); // <-- YENİ EKLENDİ

            if(GAME.tutorialStep === 2 && drop.classList.contains('visible')) {
                GAME.tutorialStep = 3;
                updateTutorial();
            }
        }

        function toggleMoneyDropdown(event) {
            event.stopPropagation(); playSystemBeep('click');
            const drop = document.getElementById('money-dropdown');
            drop.classList.toggle('visible');
            document.getElementById('quest-dropdown').classList.remove('visible');
            
            updateRankUI();
            checkFarmLock(); // <-- YENİ EKLENDİ

            if(GAME.tutorialStep === 4 && drop.classList.contains('visible')) {
                 updateTutorial();
                 setTimeout(() => { 
                     if(GAME.tutorialStep === 4) {
                        GAME.tutorialStep = 5; 
                        drop.classList.remove('visible');
                        checkFarmLock(); // <-- Kapanınca kilidi açmak için
                        updateTutorial();
                     }
                 }, 2000);
            }
        }

        function updateQuestUI() {
    // 1. ÖĞRETİCİ BEKLEME MODU (Adım 3-6 Arası)
    // Bu aşamada görev kutusu kilitlidir.
    if(GAME.tutorialStep >= 3 && GAME.tutorialStep <= 6) {
        const container = document.getElementById('quest-dropdown');
        const badge = document.getElementById('xp-container');
        container.innerHTML = '<div style="padding:15px; text-align:center; color:#999; font-style:italic;">Yeni görev bekleniyor...<br><span style="font-size:0.8em">Öğreticiyi tamamla!</span></div>';
        badge.classList.remove('notify');
        return; 
    }

    const q = GAME.activeQuest;
    const container = document.getElementById('quest-dropdown');
    const badge = document.getElementById('xp-container');
    if (GAME.jobs && jobsOn()) { container.classList.remove('visible'); badge.classList.remove('notify'); return; }
    // 2. AKTİF GÖREV YOKSA (BOŞ DURUM)
    if(!q) {
        //  DÜZELTME BURADA:
        // Eğer öğretici bitmişse (Step >= 10), "Öğreticiyi tamamla" yazısını gösterme!
        let emptyMsg = 'Yeni görev bekleniyor...';
        
        if(GAME.tutorialStep < 10) {
            emptyMsg += '<br><span style="font-size:0.8em">Öğreticiyi tamamla!</span>';
        } else {
            // Eğer öğretici bitmiş ama görev yoksa, oyuncuya buton göster
            emptyMsg += '<br><button onclick="generateNewQuest()" style="margin-top:5px; font-size:0.8em; padding:5px 10px; cursor:pointer;">Görev Al</button>';
        }

        container.innerHTML = `<div style="padding:15px; text-align:center; color:#999; font-style:italic;">${emptyMsg}</div>`;
        badge.classList.remove('notify');
        return;
    }

    // 3. GÖREV VARSA (NORMAL DURUM)
    syncQuest(q);
    if(q.checkFn && q.checkFn()) q.current = q.target;

    const pct = Math.min(100, (q.current / q.target) * 100);
    const isReady = q.current >= q.target;
    
    if (isReady) badge.classList.add('notify'); else badge.classList.remove('notify');
    
    let rewardHtml = '';
    for(let key in q.reward) {
        let icon = ITEMS_INFO[key] ? ITEMS_INFO[key].icon : (key==='money'?'<svg class=ic><use href=#i-coin></use></svg>':(key==='xp'?'<svg class=ic><use href=#i-star></use></svg>':''));
        rewardHtml += `${icon}${q.reward[key]} `;
    }

    container.innerHTML = `<div class="quest-header-text">${q.title || 'GÖREV'} #${GAME.fixedQuestIndex + 1}</div><div class="quest-item"><div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:5px;"><span class="quest-title">${q.text}</span><span style="font-size:0.8em; font-weight:800; color:${isReady?'#4caf50':'#666'}">${q.current}/${q.target}</span></div><div style="font-size:0.8em; color:#666; margin-bottom:5px;">${q.desc || ''}</div><div class="quest-progress-bar"><div class="quest-progress-fill" style="width:${pct}%; background:${isReady?'#4caf50':'#8e24aa'}"></div></div><div class="quest-reward-box"><span class="reward-tag">Ödül: ${rewardHtml}</span>${isReady ? `<button class="btn-claim ready" onclick="claimQuestReward()">ÖDÜLÜ AL</button>` : `<span style="font-size:0.8em; opacity:0.5">Devam Et...</span>`}</div></div>`;
    container.insertAdjacentHTML('beforeend', rerollHtml(isReady));
}

        function rankMissingReq(n) {
    const P = GAME.producers;
    if (n.id === 5) { const st = checkAllBuildingsMaxed(); if (!st.isMaxed) return st.missingBuilding; }
    return null;
}
function rankUpReady() {
    const n = RANKS_DB[GAME.rank + 1];
    return !!n && GAME.money >= n.cost && GAME.xp >= n.xp && !rankMissingReq(n);
}
function updateRankUI() {

            const container = document.getElementById('rank-info-container');
            const currentRank = RANKS_DB[GAME.rank];
            const nextRank = RANKS_DB[GAME.rank + 1];

            let html = `<div class="rank-card">
                <span class="rank-title">${currentRank.name}</span>
                <span class="rank-bonus">+%${currentRank.bonus * 100} Kazanç</span>
                <p style="font-size:0.8em; color:#666;">${currentRank.desc}</p>
            </div>`;

            if(nextRank) {
                const missing = rankMissingReq(nextRank);
                const canBuy = GAME.money >= nextRank.cost && GAME.xp >= nextRank.xp && !missing;
                html += `<div style="margin-top:10px; border-top:1px dashed #ddd; padding-top:10px;">
                    <div style="font-weight:800; font-size:0.9em; margin-bottom:5px;">Sıradaki: ${nextRank.name}</div>
                    <div style="font-size:0.85em; color:#555; margin-bottom:5px;">Gereken: ${nextRank.cost.toLocaleString('tr-TR')}<svg class=ic><use href=#i-coin></use></svg> / ${nextRank.xp.toLocaleString('tr-TR')}<svg class=ic><use href=#i-star></use></svg></div>
                    ${missing ? `<div style="font-size:0.8em; color:#d32f2f; font-weight:800; margin-bottom:6px;">Eksik: ${missing}</div>` : ''}
                    <button class="btn-rankup" onclick="buyRank()" ${canBuy ? '' : 'disabled'}>
                        Rütbe Atla (${nextRank.cost.toLocaleString('tr-TR')}<svg class=ic><use href=#i-coin></use></svg>)
                    </button>
                </div>`;
            } else {
                html += `<div style="margin-top:10px; color:#4caf50; font-weight:800;">Maksimum Rütbe! <svg class=ic><use href=#i-crown></use></svg></div>`;
            }

            container.innerHTML = html;
        }

function showRankUp(r) {
    const nb = BUILDINGS_DB.filter(b => b.rank === r.id && !GAME.producers[b.id]), nx = RANKS_DB[r.id + 1]; World.confetti();
    showModal(`<span class="rk-b"><svg class="sh" viewBox="0 0 112 104"><path d="M56 3l20 9 22-2 3 21 10 19-13 17-5 21-21 1-16 12-16-12-21-1-5-21L1 50l10-19 3-21 22 2z" fill="#8c46bd" stroke="#ecdcf7" stroke-width="5" stroke-linejoin="round"/></svg>${svgI('crown')}</span>${r.name} oldun`, `<div class="rk"><p>Köyde adın artık böyle anılıyor.</p><div class="rk-g">${COIN}<div><small>Tezgâhta her satış</small><b>%${Math.round(r.bonus * 100)} daha kazançlı</b></div></div>${nb.length ? `<h4>Artık kurabilirsin</h4><div class="lv-n">${nb.map(b => `<div><span>${bimg(b.id)}</span><b>${b.name}</b></div>`).join('')}</div>` : ''}<div class="rk-s">${RANKS_DB.map(q => `<div class="${q.id < r.id ? 'ok' : q.id === r.id ? 'on' : ''}"><i>${q.id <= r.id ? '<svg viewBox="0 0 24 24"><path d="M5 13l5 5 9-11"/></svg>' : ''}</i>${q.name}</div>`).join('')}</div>${nx ? `<p class="rk-n">Sıradaki: <b>${nx.name}</b>, ${fmtN(nx.cost)}${COIN} ${fmtN(nx.xp)}${svgI('star')}</p>` : ''}</div>`, [{ text: 'Devam et', bg: '#35a04c' }]);
    const fill = () => { const e = document.querySelector('#modal-msg img[data-b]'); if (!e) return; const [id, k] = e.dataset.b.split('|'); e.src = BIMG[k] || (BIMG[k] = World.buildShot(id)); e.removeAttribute('data-b'); setTimeout(fill, 40); }; setTimeout(fill, 60);
}
function buyRank() {
    const nextRank = RANKS_DB[GAME.rank + 1];
    if(!nextRank) return;
    
    // ---  RÜTBE ATLAMA ŞARTLARI (BİNA KONTROLÜ)  ---
    let missingReq = null;
    if (nextRank.id === 5) { // Efsane
        // Tüm binaları kontrol eden fonksiyon
        const status = checkAllBuildingsMaxed();
        if (!status.isMaxed) missingReq = status.missingBuilding;
    }

    if (missingReq) {
        playSystemBeep('error');
        showModal("Rütbe Kilitli <svg class=ic><use href=#i-lock></use></svg>", 
            `<p><b>${nextRank.name}</b> olmak için şu şartı sağlamalısın:</p>
            <p style="color:#d32f2f; font-weight:800;">Eksik: ${missingReq}</p>
            <p>Efsane olmak için tüm tesisleri en üst seviyeye çıkarmalısın.</p>`, 
            [{text:"Tamam", bg:'#f44336'}]);
        return;
    }
    // ----------------------------------------------------
    
    // Para ve XP Kontrolü (Standart)
    if(GAME.money >= nextRank.cost && GAME.xp >= nextRank.xp) {
        playSystemBeep('high');
        addMoney(-nextRank.cost);
        GAME.rank++;
        
        if (GAME.rank === 5) { 
            showEndScreen();
        } else {
             showRankUp(nextRank);
        }
        
        updateUI();
        updateRankUI();
    } else {
        playSystemBeep('error');
    }
}

        function createInventoryUI() {
            const track = document.getElementById('inventory-track'); track.innerHTML = '';
            const ORD = ['seed', 'strawberry', 'dag', 'beyaz', 'altin', 'balik', 'tavuk'];
            for(let key of [...ORD, ...Object.keys(GAME.inventory).filter(k => !ORD.includes(k))]) { 
                if(key === 'tool') continue; 
                const info = ITEMS_INFO[key];
                if (!info) continue; 
                
                const div = document.createElement('div'); 
                div.className = 'inv-item'; 
                div.innerHTML = `<span class="inv-icon">${info.icon}</span><b class="inv-count" id="inv-${key}">0</b><small>${info.name}</small>`; div.style.display = 'none';
                track.appendChild(div); 
            }
        }
        function toggleBag(on) { const e = document.getElementById('bag'), o = e.classList.toggle('open', on); document.getElementById('seed-pop').classList.remove('open'); playSystemBeep('click'); return o; }
        document.addEventListener('pointerdown', e => { const b = document.getElementById('bag'); if (b && b.classList.contains('open') && !e.target.closest('#bag, #bag-chip')) b.classList.remove('open'); }, true);
        const bagTo = k => { const b = document.getElementById('bag'); return b.classList.contains('open') ? document.getElementById('inv-' + k) : document.getElementById('bag-chip'); };
        function scrollInv(dir) { document.getElementById('inventory-window').scrollBy({ left: dir * 150, behavior: 'smooth' }); playSystemBeep('click'); }
        function showGlobalTooltip(e, text) { const tooltip = document.getElementById('global-tooltip'); clearTimeout(tooltipTimeout); const rect = e.currentTarget.getBoundingClientRect(); tooltip.textContent = text; tooltip.style.top = (rect.bottom + 8) + 'px'; tooltip.style.left = (rect.left + rect.width/2) + 'px'; tooltip.classList.add('visible'); tooltipTimeout = setTimeout(() => tooltip.classList.remove('visible'), 500); }

        // Panelde parmak basılıyken yeniden çizme (yoksa dokunuş kaybolur)
        let uiDirty = false, uiPressed = false;
        function updateUI() { if (uiDirty) return; uiDirty = true; setTimeout(() => { uiDirty = false; flushUI(); }, 0); }
        function renderPanels() {
            if (uiPressed && !viewOpen('merchant')) { renderPanels.late = true; renderOrders.logicOnly = true; }
            else { renderBuildings(); renderSkills(); renderFarmShop(); }
            renderOrders(); renderOrders.logicOnly = false;
        }
        function flushUI() {
            { const o = flushUI.m; flushUI.m = GAME.money; if (o !== undefined && !helperMode) bigGain(GAME.money - o); } rollNum('ui-money', GAME.money);
            rollNum('ui-xp', GAME.xp);
            for(let k in GAME.inventory) { if(k==='tool') continue; const el = document.getElementById(`inv-${k}`); if(el) { const v = fmtN(GAME.inventory[k]); el.parentElement.style.display = GAME.inventory[k] > 0 ? '' : 'none'; if(el.textContent !== v) { el.textContent = v; if(!helperMode) { const p = el.parentElement; p.classList.remove('bump'); void p.offsetWidth; p.classList.add('bump'); } } } }
            
            if(merchantState === 'here') renderMerchantItems(); 

            updateButtonStates(); checkNotifications(); { const eb = document.getElementById('btn-endscreen'); if(eb) eb.style.display = GAME.rank >= 5 ? 'block' : 'none'; } renderPanels(); renderSeedChip(); renderShop(); updateQuestUI(); renderQuestLine();
        }

//  YENİ KOD:
function getMaxLand() { 
    // Eğer haklar henüz tanımlı değilse (yeni save) 1 döndür.
    if (typeof GAME.landRights === 'undefined') return 1; 
    
    // Kazanılan arazi haklarını döndür (MAX 100)
    return GAME.landRights;
}
        //  YENİ EKLENECEK KOD: XP harcamasıyla arazi hakkı veren/arttıran fonksiyon.
//  DENGELENMİŞ ARAZİ SİSTEMİ (0 -> 500.000 XP)
function checkAndBuyLandRight() {
    // 1. Hedefler
    const minLand = 5;
    const maxLand = 100;
    const targetXP = 420000; // 100 arazi için gereken XP
    
    // 2. Formül: (İstenen Arazi - 5) / 95'in Karesi * 500.000
    // Bu formül "yavaş başlayan ama sonlara doğru çok dikleşen" bir eğri çizer.
    
    let calculatedLimit = 5;
    
    // 5'er 5'er kontrol et (10, 15, 20... 100)
    for (let lands = 10; lands <= maxLand; lands += 5) {
        
        // Bu arazi miktarı için gereken XP'yi hesapla
        // Formül: 500.000 * ((Arazi - 5) / 95)^2
        // Karesini aldığımız için zorluk katlanarak artar.
        let xpRequired = Math.floor(targetXP * Math.pow((lands - 5) / 95, 2));
        
        // Eğer oyuncunun XP'si bu sınıra yetiyorsa limiti güncelle
        if (GAME.xp >= xpRequired) {
            calculatedLimit = lands;
        } else {
            // XP yetmediği an döngüyü kır, daha fazlasına bakmaya gerek yok
            break; 
        }
    }
    
    // 3. Hakkı Güncelle (Düşürme yapmaz, sadece artırır)
    if (typeof GAME.landRights === 'undefined') GAME.landRights = 5;
    if (calculatedLimit > GAME.landRights) {
        GAME.landRights = calculatedLimit;
        // Yeni hak kazanıldığında ufak bir ses/bildirim verilebilir ama UI update yeterli
    }
    
    updateUI();
}
        // --- YENİ ALIM MODU SİSTEMİ ---
        function toggleBuyMenu() {
            playSystemBeep('click');
            
            // Menüyü Aç/Kapa
            const drop = document.getElementById('buy-dropdown');
            drop.classList.toggle('visible');
            
            // Dışarı tıklayınca kapanması için
            if(drop.classList.contains('visible')) {
                setTimeout(() => {
                    const closeFn = function(e) {
                        if(!e.target.closest('.max-btn-wrapper')) {
                            drop.classList.remove('visible');
                            window.removeEventListener('click', closeFn);
                        }
                    };
                    window.addEventListener('click', closeFn);
                }, 100);
            }
        }

        function setBuyMode(mode) {
            playSystemBeep('click');
            GAME.buyMode = mode;
            
            // Buton metnini güncelle
            const btn = document.getElementById('btn-buy-mode');
            btn.textContent = (mode === 'max') ? "MAX" : mode + "x";
            
            if(mode !== 1) {
                btn.classList.add('active');
            } else {
                btn.classList.remove('active');
            }

            // Dropdown'ı kapat
            document.getElementById('buy-dropdown').classList.remove('visible');
            
            updateUI(); // Fiyatları güncelle
        }

        const COIN = '<svg class=ic><use href=#i-coin></use></svg>';
        function actBtn(l, p) { return `<span class=bl>${l}</span><span class=bp>${p}</span>`; }
        function fmtN(n) { n = Math.round(n); if (n >= 1e6) return (n / 1e6).toFixed(1).replace('.0', '') + 'M'; if (n >= 1e4) return (n / 1e3).toFixed(1).replace('.0', '') + 'K'; return String(n); }
        function updateButtonStates() {
            let maxLand = getMaxLand();
            const landBtn = document.getElementById('btn-land');
            
            // Arazi butonu
            if(GAME.totalCells >= maxLand) { landBtn.disabled = true; landBtn.innerHTML = actBtn('Arazi', 'Limit ' + maxLand); } 
            else if(GAME.money < landCost) { landBtn.disabled = true; landBtn.innerHTML = actBtn('+ Arazi', fmtN(landCost) + COIN); } 
            else { landBtn.disabled = false; landBtn.innerHTML = actBtn('+ Arazi', fmtN(landCost) + COIN); }
            
            document.getElementById('farm-count-display').textContent = `${GAME.totalCells}/${maxLand}`;
            
            const seedBtn = document.getElementById('btn-seed');
            
            // --- YENİ ALIM MANTIĞI ---
            let mode = GAME.buyMode; // 1, 5 veya 'max'
            
// 1. TOHUM HESABI
let seedAmount = 1;
let seedCost = 0; 

// Tekli tohumun dinamik maliyetini her zaman al
const singleSeedCost = getSeedCost(1);

if (mode === 'max') {
    //  MAX ALIM MANTIĞI: Paranın yettiği maksimum miktarı hesapla
    seedAmount = Math.floor(GAME.money / singleSeedCost);
    seedAmount = Math.max(1, seedAmount); // En az 1
    seedCost = singleSeedCost * seedAmount; 
} else {
    seedAmount = parseInt(mode);
    seedCost = singleSeedCost * seedAmount; // Dinamik maliyet hesabı
}
            
            const room = seedCap() - GAME.inventory.seed; if (room > 0 && room < seedAmount) { seedAmount = room; seedCost = singleSeedCost * room; }
            if (room <= 0) { seedBtn.disabled = true; seedBtn.innerHTML = actBtn('Çanta dolu', 'Ektikçe yer açılır'); }
            else if (GAME.money >= seedCost && seedAmount > 0) {
                seedBtn.disabled = false;
                seedBtn.innerHTML = actBtn('+' + (seedAmount > 1 ? seedAmount + ' ' : '') + 'Tohum', fmtN(seedCost) + COIN);
            } else {
                seedBtn.disabled = true;
                if(mode === 'max') seedBtn.innerHTML = actBtn('+0 Tohum', 'Yetersiz');
                else seedBtn.innerHTML = actBtn('+' + seedAmount + ' Tohum', fmtN(seedCost) + COIN);
            }


            const bulkDiv = document.getElementById('bulk-actions');
            const hasBulk = false;
            bulkDiv.style.display = hasBulk ? 'flex' : 'none';
            if(hasBulk) { 
                document.getElementById('btn-plant-all').style.display = getSkillLevel('plant_all') > 0 ? 'block' : 'none'; 
                document.getElementById('btn-harvest-all').style.display = getSkillLevel('harvest_all') > 0 ? 'block' : 'none'; 
                document.getElementById('btn-clean-all').style.display = getSkillLevel('clean_all') > 0 ? 'block' : 'none'; 
            }
        }
        function checkNotifications() {
            let canDeliver = stallNote(); toggleNotify('nav-orders', canDeliver);
            toggleNotify('nav-skills', !!GAME.sk && SK12.some(n => skState(n) === 'can'));
            
            let canBuild = false;
            BUILDINGS_DB.forEach((b,i) => {
                 let locked = (i > 0 && (!GAME.producers[BUILDINGS_DB[i-1].id] || GAME.producers[BUILDINGS_DB[i-1].id].level < 5)); 
                 if(!GAME.producers[b.id] && !locked && GAME.money>=b.cost && GAME.xp>=b.xp) canBuild = true;
            });
            toggleNotify('money-container', rankUpReady());
            toggleNotify('nav-prod', canBuild || Object.values(GAME.producers).some(d => d.storage > 0));
        }
        function toggleNotify(id, active) { World.notify(id, !!active); const el = document.getElementById(id); if(el) el.classList.toggle('notify', !!active); }
        
        // Arazi artık seçilen kareye (cx, cz) kurulur; fiyat ve limit kuralları aynı
        function buyLand(cx, cz) {
            let maxLand = getMaxLand();
            if(GAME.totalCells < maxLand && GAME.money >= landCost) {
                playSystemBeep('coin'); addMoney(-landCost); landCost = Math.floor(landCost * 1.08);
                const idx = GAME.totalCells;
                GAME.farm[idx] = { state: 1, timestamp: Date.now(), hazard: 'weed', cx, cz };
                GAME.totalCells++; World.addTile(idx); trackQuest('own_land', 1);
                if(!GAME.flags.shownLandWarning) { World.cancelPlace(); showModal("Yeni Arazi", "Temizlemeyi unutma!", [{text:"Tamam", bg:'#4caf50'}]); GAME.flags.shownLandWarning = true; }
                updateUI(); saveGame();
            } else { playSystemBeep('error'); if(GAME.totalCells>=maxLand) showLandLimitInfo(); }
        }
        
// forceOne: Eğer true gelirse, MAX/5x modunu yok sayıp sadece 1 tane alır.
// buySeed() fonksiyonunun GÜNCELLENMİŞ HALİ
// toprak bereketi: 4, 6 ve 8. seviyede her hasat bir çilek artar
const landYield = () => 1 + [4, 6, 8].filter(l => GAME.areaLvl >= l).length + getSkillLevel('harvest_boost'), seedCap = () => Math.max(40, GAME.totalCells * 3), sikOn = () => GAME.inventory.seed >= Math.max(20, GAME.totalCells * 1.5);
const seedBack = () => Math.floor((GAME.inventory.seed - seedCap()) * getSeedCost(1) / 2);
function sellSeeds() { if (GAME.inventory.seed <= seedCap()) return; const m = seedBack(); GAME.inventory.seed = seedCap(); addMoney(m); playSystemBeep('coin'); toast(`<b>Fazla tohum satıldı</b>+${fmtN(m)} altın`); updateUI(); saveGame(); }
function buySeed(forceOne = false) { 
    // 1. Güncel Tekil Fiyatı Al
    let singleCost = getSeedCost(1); 
    
    // 2. Alınacak Miktarı Hesapla
    let amount = 0;
    
    if (forceOne) {
        // Eğer fonksiyona "Zorla 1 tane al" denildiyse (Modallar için)
        amount = 1;
    } 
    else if (GAME.buyMode === 'max') {
        // Paramızın yettiği en fazla miktar (Aşağı yuvarla)
        amount = Math.floor(GAME.money / singleCost);
    } 
    else {
        // Sabit miktar (1x, 10x vb.)
        amount = parseInt(GAME.buyMode);
    }

    if (!forceOne) amount = Math.min(amount, seedCap() - (GAME.inventory.seed || 0));
    // 3. Güvenlik Kontrolü: Miktar 0 veya hatalıysa dur
    if (amount <= 0) {
        if(!forceOne) playSystemBeep('error'); // Sadece manuel basımda hata sesi ver
        return; 
    }

    // 4. Toplam Maliyet
    let totalCost = singleCost * amount;

    // 5. Satın Alma İşlemi
    if(GAME.money >= totalCost) { 
        playSystemBeep('coin'); 
        
        // Parayı Düş
        addMoney(-totalCost); 
        
        // Tohumu Ekle
        if(!GAME.inventory.seed) GAME.inventory.seed = 0;
        GAME.inventory.seed += amount; 
        
        // Görevleri İlerlet
        trackQuest('spend', totalCost); 
        // trackQuest('buy_seed', amount); 
        
        updateUI(); 
    } else { 
        playSystemBeep('error'); 
    }
}
        
        function addMoney(v) { GAME.money += v; if(v>0) trackQuest('money_gained', v); updateUI(); }
        function addXP(v) { if(getSkillLevel('xp1')>0) v+=1; { const xl = getSkillLevel('xp_boost'); if(xl > 0 && v > 0) v = Math.ceil(v * (1 + 0.015 * xl)); if (seferOn('konya') && v > 0) v = Math.ceil(v * 1.1); if(perkOn('aylin') && v > 0) v = Math.ceil(v * 1.03); } GAME.xp += v; trackQuest('xp_gained', v); checkAndBuyLandRight(); updateUI(); }

        function plantAll() { 
    playSystemBeep('click'); 
    { const kd = checkKind(); if (kd) { let n = 0; GAME.farm.forEach((t, i) => { if (t.state === 2 && GAME.seeds[kd] > 0) { GAME.seeds[kd]--; plantSeed(i, kd); n++; } }); updateUI(); if (n) return; } }
    let emptyCount = 0; 
    
    // Boş tarlaları say
    GAME.farm.forEach(t=>{if(t.state===2) emptyCount++}); 
    
    if(emptyCount===0) return showModal("Boş Yok", "Ekilecek alan yok."); 
    
    // Yeterince tohum varsa direkt ek
    if(GAME.inventory.seed >= emptyCount) {
        { let used = 0; const sv = 0.02 * getSkillLevel('seed_saver'); for(let k = 0; k < emptyCount; k++) if(Math.random() >= sv) used++; GAME.inventory.seed -= used; } 
        GAME.farm.forEach((t,i)=>{if(t.state===2) plantSeed(i)});
        updateUI();
    } else {
        // Yeterli tohum yoksa, eksikleri satın alıp ekmek için hesap yap
        let needed = emptyCount - GAME.inventory.seed;
        
        //  DÜZELTME: Sabit 20 ile çarpmak yerine dinamik fonksiyonu kullan
        // getSeedCost(needed) bize güncel fiyattan toplam maliyeti verir.
        let cost = getSeedCost(needed);
        
        if(GAME.money >= cost) {
            showModal("Tohum Yetersiz", `Hepsini ekmek için ${needed} tohum eksik.<br>Eksikleri güncel fiyattan (<b>${cost}<svg class=ic><use href=#i-coin></use></svg></b>) alıp ekelim mi?`, [
                { text: `Al ve Ek (-${cost}<svg class=ic><use href=#i-coin></use></svg>)`, bg: '#4caf50', fn: () => {
                    addMoney(-cost);
                    GAME.inventory.seed += needed;
                    trackQuest('spend', cost);
                    plantAll(); // Tekrar çağır, artık tohum var
                }},
                { text: "İptal", bg: '#f44336' }
            ]);
        } else {
            showModal("Yetersiz", `Hepsini ekmek için ${needed} tohum eksik ve paran yetmiyor. (Gereken: ${cost}<svg class=ic><use href=#i-coin></use></svg>)`);
        }
    }
}

        function harvestAll() { playSystemBeep('click'); let count=0; GAME.farm.forEach((t,i)=>{if(t.state===4){handleCellClick(i,World.cell(i));count++}}); if(count===0) showModal("Hasat Yok", "Toplanacak çilek yok."); }
function cleanAll() { 
    playSystemBeep('click'); 
    
    // 1. Tarladaki tüm otlu (state: 1) karelerin indeksini bul
    let weeds = []; 
    GAME.farm.forEach((t, i) => {
        if(t.state === 1) weeds.push(i);
    }); 
    
    // Ot yoksa çık
    if(weeds.length === 0) return showModal("Tertemiz", "Temizlenecek ot yok."); 
    
    // 2. Hesaplamalar
    let instant = weeds.length; // Aletin yettiği kadarını anında temizle
    let manual = weeds.length - instant;         // Geriye kalanlar elle temizlenecek
    
    // 3. ALETLE ANINDA TEMİZLİK KISMI
    if(instant > 0){
        
        for(let i=0; i<instant; i++){
            let idx = weeds[i]; 
            
            //  DİNAMİK ÖDÜL KISMI
            // Eğer getCleanReward fonksiyonunu eklediysen oradan hesaplar.
            // Eklemediysen veya hata olursa standart (5 Para, 2 XP) verir.
            let reward = { money: 5, xp: 2 };
            if(typeof getCleanReward === 'function') {
                reward = getCleanReward();
            }
            
            addXP(reward.xp); 
            addMoney(reward.money); 
            
            trackQuest('clean_land', 1); 
            setTileState(idx, 2); // Tarlayı ekime hazır hale getir
        }
    } 
    
    // 4. ALET YETMEYENLER (ELLE TEMİZLİK)
    if(manual > 0){
        for(let i=instant; i<weeds.length; i++){
            manualClean(weeds[i]); // Her biri için zamanlayıcı başlat
        } 
        
        // Kullanıcıyı bilgilendir (Sadece bir kere göster)
        if(!GAME.flags.cleanWarned){
            showModal("Bilgi", `${instant} yer aletle temizlendi, kalan ${manual} yer için işçiler çalışıyor (elle temizlik).`, [{text:"Tamam", bg:'#4caf50'}]); 
            GAME.flags.cleanWarned = true;
        }
    } 
    
    updateUI(); 
}
// Basili tutarak: tarlada kaydirarak ekim/temizlik/hasat, butonlarda tekrarli satin alma
// Android (Capacitor) koprusu: web surumunde hicbir sey yapmaz
function setupNative() {
    const C = (typeof window !== 'undefined') && window.Capacitor;
    if (!C || !C.isNativePlatform || !C.isNativePlatform()) return;
    const App = C.Plugins && C.Plugins.App; if (!App) return;
    App.addListener('backButton', () => {
        if (document.getElementById('endgame-screen').classList.contains('open')) return closeEndScreen();
        if (document.getElementById('custom-modal').classList.contains('open')) return; // pencere acikken geri tusu islem yapmaz
        const dd = document.querySelector('.header-dropdown.visible'); if (dd) { dd.classList.remove('visible'); return; }
        if (World.placing) return World.cancelPlace();
        if (document.getElementById('sheet').classList.contains('open')) return World.closeSheet();
        App.exitApp();
    });
    App.addListener('appStateChange', st => { if (!st.isActive) { try { saveGame(); } catch (_) {} } });
}
// Tuccar: Al dugmesine basili tutunca art arda satin alma (liste yeniden cizilse de calisir)
// basılı tutma: parmak kalkar kalkmaz durur. Dokunma olayı, silinse bile ilk dokunulan öğeye gelir; o yüzden hem orada hem pencerede dinlenir.
function holdRepeat(root, pick, buy, busy) {
    let cur = null, held = false, t1 = 0, t2 = 0, n = 0, tgt = null; const END = ['pointerup', 'pointercancel', 'touchend', 'touchcancel', 'lostpointercapture'];
    const stop = () => { clearTimeout(t1); clearTimeout(t2); if (tgt) END.forEach(ev => tgt.removeEventListener(ev, stop)); tgt = null; if (cur === null) return; cur = null; if (busy) busy(false); setTimeout(() => { held = false; }, 80); };
    const tick = () => { if (cur === null || document.hidden || !root.offsetParent || buy(cur) === false) return stop(); n++; const c0 = cur, w0 = performance.now(); requestAnimationFrame(() => { if (cur !== null && cur === c0) { clearTimeout(t2); t2 = setTimeout(tick, Math.max(75, 170 - n * 6, (performance.now() - w0) * 1.5)); } }); }; // ekran çizilip parmak olayları işlenmeden yeni alım yok
    const down = e => { if (e.pointerType === 'mouse' && e.button) return; stop(); const k = pick(e.target); if (k === null) return; cur = k; n = 0; held = false; tgt = e.target; END.forEach(ev => tgt.addEventListener(ev, stop)); if (busy) busy(true); t1 = setTimeout(() => { held = true; tick(); }, 420); };
    root.addEventListener('pointerdown', down); [...END, 'blur', 'pagehide'].forEach(ev => window.addEventListener(ev, stop, true)); document.addEventListener('visibilitychange', stop);
    // parmak ekranda değilse asla sürmez
    window.addEventListener('touchstart', e => { if (cur !== null && e.touches.length > 1) stop(); }, true); window.addEventListener('pointermove', e => { if (cur !== null && e.pointerType === 'mouse' && !e.buttons) stop(); }, true);
    root.addEventListener('click', e => { if (held) { e.stopPropagation(); e.preventDefault(); } }, true); root.addEventListener('contextmenu', e => e.preventDefault());
}
function setupMerchantHold() {
    const mc = document.getElementById('merchant-items');
    holdRepeat(mc, t => { const b = t.closest && t.closest('button[data-merch]'); return b && !b.disabled ? b.dataset.merch : null; }, id => { const it = (GAME.activeMerchantItems || []).find(x => x.id === id), q = merchantBuyAmount; if (!it || merchantState !== 'here' || GAME.money < it.unitPrice * q) return false; buyMerchItem(id, it.unitPrice * q, q); }, on => { merchHold = on; if (!on) setTimeout(renderMerchantItems, 90); });
}
function setupHoldControls() {
    for (const [id, fn, price] of [['btn-seed', buySeed, () => getSeedCost(1)]]) { const b = document.getElementById(id); if (b) holdRepeat(b, () => b.disabled ? null : id, () => { const m = GAME.money; if (m < price()) return false; fn(); if (GAME.money >= m) return false; }); }
}
function createCell(index) { World.tile(index); }
        function updateCellVisual(cell) { World.tile(+cell.dataset.index); }
        
        function handleCellClick(index, div) {
    // 1. Önce Tutorial Adım 6 kontrolü (Bekleme aşaması)
    if(GAME.tutorialStep === 6) return;

    // 2. GENEL KORUMA: Eğer menüler açıksa işlem yapma
    if(!helperMode && (document.getElementById('money-dropdown').classList.contains('visible') || 
       document.getElementById('quest-dropdown').classList.contains('visible'))) {
        return; 
    }
    if(!helperMode && document.querySelector('.header-dropdown.visible')) {
        return; 
    }

    // 3. TILE TANIMLAMASI
    const tile = GAME.farm[index];
    
    // --- DURUM 1: TEMİZLENMEMİŞ (OTLU) ---
    if(tile.state === 1) { 
        // 1. ALET VARSA: Hiç sorma, direkt kullan ve temizle
        { 
            playSystemBeep('normal'); 
            
            // Ödül Hesapla
            let reward = { money: 5, xp: 2 };
            if(typeof getCleanReward === 'function') reward = getCleanReward();

            addXP(reward.xp); 
            addMoney(reward.money);
            
            trackQuest('clean_land', 1);
            setTileState(index, 2); 
            
            if(GAME.tutorialStep === 1) { 
                GAME.tutorialStep = 2; 
                updateTutorial();
            } 
        } 
    }
    // --- DURUM 2: SÜRÜLMÜŞ (EKİME HAZIR) ---
    else if(tile.state === 2) { 
        if(!GAME.tutorialStep || GAME.tutorialStep > 7) { const kd = checkKind(); if (kd) { playSystemBeep('normal'); GAME.seeds[kd]--; plantSeed(index, kd); updateUI(); return; } }
        if(GAME.inventory.seed > 0) { 
            // Normal ekim (Elde tohum var)
            playSystemBeep('normal'); 
            if(Math.random() < 0.02 * getSkillLevel('seed_saver') + (curHelper ? eff(curHelper, 'tohum') : 0)) floatAt(div, 'Tohum kurtarıldı'); else GAME.inventory.seed--; 
            { const sk = sikOn() && !(GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7); plantSeed(index); if (sk) { GAME.inventory.seed--; tile.sik = 1; } }
            if (GAME.tutorialStep === 0 || GAME.tutorialStep === 5) {
                trackQuest('plant_seed', 1); 
            }
            updateUI(); 
            if(GAME.tutorialStep === 5) { 
                GAME.tutorialStep = 6; 
                updateTutorial();
            } 
        }
        else { 
            // Tohum yok: sormadan bir tane alıp eker, para yetmezse kısa uyarı
            const c = getSeedCost(1);
            if (helperMode) { if (curHelper !== 'ekici' || GAME.money < c * 5) return; addMoney(-c); plantSeed(index); updateUI(); return; }
            if (GAME.money < c) { playSystemBeep('error'); floatAt(div, 'Tohum için altın yetmiyor'); }
            else { buySeed(true); GAME.inventory.seed--; floatAt(div, `-${c} altın`); plantSeed(index); updateUI(); if (GAME.tutorialStep === 5) { GAME.tutorialStep = 6; updateTutorial(); } }
        }
    } 
    // --- DURUM 4: HASAT ZAMANI (ÇİLEK OLGUN) ---
    else if(tile.state === 4) { 
        if(GAME.tutorialStep === 4) return showModal("Ödül", "Önce görev ödülünü al!");

        let bonus = 0;
        let hLvl = getSkillLevel('harvest_boost');
        bonus = landYield() - 1;
        
        comboHit(div); 
        let got = 1 + bonus; if (!helperMode && getSkillLevel('el2')) { got += 2; bonus += 2; } if (tile.sik) { got++; bonus++; delete tile.sik; }
        if(curHelper && roll(curHelper, 'bereket')) got++;
        if(Math.random() < 0.015 * getSkillLevel('lucky_harvest')) { got *= 2; floatAt(div, 'Şanslı! x2'); }
        if(World.nearItem('kovan', index) && Math.random() < 0.15) { got += 1; floatAt(div, 'Arılar: +1'); }
        { const kd = tile.kind; festWeigh(kd, div); if (kd) { const fav = KINDS[kd].mevsim === seasonIdx(), n = 1 + (fav ? 1 : 0) + getSkillLevel('kind2') + (Math.random() < 0.015 * getSkillLevel('lucky_harvest') ? 1 : 0); GAME.inventory[kd] += n; GAME.stats['k_' + kd] += n; flyBerry(div, kd); if (n > 1) floatAt(div, '+' + n); bonus = 0; tile.kind = null; } else { GAME.inventory.strawberry += got; flyBerry(div); } }
        { const hg = getSkillLevel('harvest_gold'); if(hg > 0) addMoney(Math.max(1, Math.round(marketBase() * 0.015 * hg))); }
        
        addXP(curHelper ? Math.round(5 * (1 + eff(curHelper, 'merak')) + Math.random() * .49) : 5); 
        GAME.harvestCount++; if (!helperMode) { jobHit('el'); raceHit('el'); } 
        trackQuest('harvest_strawberry', 1); 
        setTileState(index, 2);
        
        if(GAME.tutorialStep === 7) {
            GAME.tutorialStep = 0; GAME.activeQuest = null; GAME.fixedQuestIndex = Math.max(1, GAME.fixedQuestIndex); generateNewQuest(); renderQuestLine(); saveGame();
            showModal("Harika! ", "Temelleri öğrendin. Artık görevleri takip ederek çiftliğini büyütebilirsin! <p>Unutma ekilmeyen arazilerde <b>zararlılar</b> oluşur.</p>", [
                {
                    text: "Tamam", 
                    bg: "#2196f3", 
                    timer: 3,
                    fn: () => {
                        showWorldTips();
                    }
                }
            ]);
            
            updateTutorial();
        }

        if(bonus > 0) {
            const floatTxt = document.createElement('div');
            floatTxt.className = 'float-harvest-text';
            floatTxt.innerHTML = `+${1+bonus}<svg class=ic><use href=#i-strawberry></use></svg>`;
            floatTxt.style.left = div.getBoundingClientRect().left + 'px';
            floatTxt.style.top = div.getBoundingClientRect().top + 'px';
            document.body.appendChild(floatTxt);
            setTimeout(() => floatTxt.remove(), 1500);
        }
    }
}
        function floatAt(el, text) {
            if(!el) return;
            const f = document.createElement('div'); f.className = 'float-harvest-text'; f.textContent = text;
            const r = el.getBoundingClientRect(); f.style.left = r.left + 'px'; f.style.top = r.top + 'px';
            document.body.appendChild(f); setTimeout(() => f.remove(), 1500);
        }
        function setTileState(index, state) { GAME.farm[index].state=state; GAME.farm[index].timestamp=Date.now(); updateCellVisual(World.cell(index), state); }
        function plantSeed(index, kind) { GAME.farm[index].kind = kind || null; setTileState(index, 3); const time = GAME.farm[index].grow = growMs(index); trackQuest('plant_seed', 1); setTimeout(() => { if(GAME.farm[index].state===3) setTileState(index, 4); }, time); }
        
        /**
 * Tüm binaların inşa edilip edilmediğini ve seviye 20'ye ulaşıp ulaşmadığını kontrol eder.
 * @returns {object} { isMaxed: boolean, missingBuilding: string | null }
 */
function checkAllBuildingsMaxed() {
    let allBuildingsMaxLevel = true;
    let missingBuilding = null;
    
    // BUILDINGS_DB içindeki her bir bina tanımını döngüye al
    for (const building of BUILDINGS_DB) {
        const data = GAME.producers[building.id]; // O binanın oyundaki mevcut durumu

        // 1. İnşa Edilme Kontrolü: Bina henüz inşa edilmemiş mi?
        if (!data) {
            allBuildingsMaxLevel = false;
            missingBuilding = `${building.name} (Henüz İnşa Edilmemiş)`;
            break; 
        } 
        
        // 2. Seviye Kontrolü: Bina seviyesi 10'un altında mı?
        else if (data.level < 10) {
            allBuildingsMaxLevel = false;
            missingBuilding = `${building.name} (Sv. ${data.level}/10)`;
            break; 
        }
        
        // NOT: İlerleyen binaların kilidinin açılıp açılmadığı (Sv. 5 şartı) 
        // buradaki kontrolün dışında, 'buildBuilding' veya 'renderBuildings' 
        // fonksiyonlarında zaten yapılıyor olmalıdır.
    }
    
    return {
        isMaxed: allBuildingsMaxLevel,
        missingBuilding: missingBuilding 
    };
}
        
       function manualClean(index, isResume = false) { 
    // 1. Toplam Süreyi Hesapla (Yeteneklere Göre)
    let totalDuration = 12; 
    let lvl = getSkillLevel('clean'); 
    if(lvl > 0) totalDuration = Math.max(2, 12 - (lvl * 2)); 
    
    // 2. Eğer YENİ BAŞLIYORSA (Resume değilse)
    if (!isResume) {
        // Bitiş zamanını hesapla ve kaydet
        GAME.farm[index].state = 5;
        GAME.farm[index].cleanEnd = Date.now() + (totalDuration * 1000);
        
        createCell(index, 5); // Görseli oluştur
        saveGame(); // HEMEN KAYDET! (Kapanırsa veri gitmesin)
    } 
    // Eğer RESUME ise ama 'cleanEnd' verisi yoksa (Eski save koruması)
    else if (!GAME.farm[index].cleanEnd) {
        GAME.farm[index].cleanEnd = Date.now() + (totalDuration * 1000);
    }

    // 3. Kalan Zamanı Hesapla
    const now = Date.now();
    let remainingMs = GAME.farm[index].cleanEnd - now;
    let remainingSeconds = Math.ceil(remainingMs / 1000);

    // 4. Sayaç Elementini Bul
    const timerEl = document.getElementById(`timer-${index}`); 
    if(timerEl) timerEl.textContent = remainingSeconds > 0 ? remainingSeconds : 0; 

    // EĞER SÜRE ZATEN BİTMİŞSE (Oyuncu yokken dolmuşsa)
    if (remainingSeconds <= 0) {
        finishCleaning(index);
        return;
    }

    // 5. Geri Sayımı Başlat
    const intv = setInterval(() => { 
        const currentNow = Date.now();
        let leftMs = GAME.farm[index].cleanEnd - currentNow;
        let leftSec = Math.ceil(leftMs / 1000);

        // Görseli güncelle
        const te = document.getElementById(`timer-${index}`); 
        if(te) te.textContent = leftSec; 
        
        // Süre Bitti mi?
        if(leftSec <= 0){
            clearInterval(intv); 
            finishCleaning(index);
        } 
    }, 1000); 
}

// Yardımcı Fonksiyon: Temizliği Bitir ve Ödülü Ver
function finishCleaning(index) {
    // Sadece state 5 ise işlem yap (Hata koruması)
    if(GAME.farm[index].state === 5) {
        // Dinamik Ödül
        const reward = (typeof getCleanReward === 'function') ? getCleanReward() : {money:5, xp:2};
        
        addXP(reward.xp); 
        addMoney(reward.money);
        
        trackQuest('clean_land', 1); 
        setTileState(index, 2); // Tarlayı ekime hazır yap
        delete GAME.farm[index].cleanEnd; // Artık bu veriye gerek yok, sil
        
        if(GAME.tutorialStep === 1) {
            GAME.tutorialStep = 2;
            updateTutorial();
        } 
        
        saveGame(); // Bittiğini de kaydet
        updateUI();
    }
}

function checkWeeds() { 
    if (seasonIdx() === 3) return; // kışın ot ve zararlı çıkmaz
    const now = Date.now(); 
    
    // 1. Baz Süre: 10 Saniye (Eskiden 45'ti)
    // Tarlayı boş bıraktıktan 10 sn sonra risk başlar.
    let limit = 20000; 
    
    let lvl = getSkillLevel('auto_clean'); 
    // 2. Beceri Bonusu: Seviye başı +20 Saniye (Eskiden 30'du)
    if(lvl > 0) limit += (lvl * 25000); 
    
    GAME.farm.forEach((t, i) => { 
        // Sadece sürülmüş (boş) tarlaları kontrol et
        if(t.state === 2 && (now - t.timestamp > limit)) { 
            
            // 3. Çıkma İhtimali: %75 (Eskiden %60'tı)
            // Süre dolduysa zararlı çıkma şansı çok yüksek.
            if(Math.random() < 0.6) { 
                const hazards = ['weed', 'lizard', 'snake', 'mosquito']; 
                GAME.farm[i].hazard = hazards[Math.floor(Math.random()*hazards.length)]; 
                setTileState(i, 1); 
            } 
        } 
    }); 
}
        //  YENİ EKLENECEK KOD:
function getSeedCost(amount = 1) {
    const cells = GAME.totalCells || 1;
    return Math.max(3, Math.floor(Math.min(120, 10 + Math.floor(cells * 0.5)) * (1 - 0.015 * getSkillLevel('cheap_seed')))) * amount;
}
// Tek referans fiyat: siparisler, tuccar ve gorev odulleri hep bundan turetilir.
function marketBase() { return 20 + 2 * Math.max(1, GAME.totalCells || 1); }
// Urun degerleri = girdi maliyeti x ~1.35 (islemek her zaman kazandirir)
const VALUE_MULT = { dag: 2.8, beyaz: 5, altin: 15, balik: 1.5, tavuk: 1.8, strawberry: 1.2, flour: 0.8, milk: 1.5, sugar: 0.5, ice: 0.3, seed: 0.4, tool: 0.35 };
// Cilek ihtiyaci ciftlikle buyur: 5 arazide x1, 100 arazide x3,75 (erken oyun hafif, gec oyun agir)
function strawScale() { return 1 + 2.75 * (Math.min(100, Math.max(5, GAME.totalCells || 1)) - 5) / 95; }
// Urun degeri = girdi maliyeti x1.35 (tarif olceklendigi icin deger de olceklenir)
function refreshValueMult() {
    for (const b of BUILDINGS_DB) {
        let v = 0;
        for (const k in b.baseRecipe) { let amt = b.baseRecipe[k]; if (k === 'strawberry') amt = Math.round(amt * strawScale()); v += amt * VALUE_MULT[k]; }
        VALUE_MULT[b.product] = 1.35 * v / b.output;
    }
    for (const k in DISH) { let v = 0; for (const q in DISH[k].ing) v += DISH[k].ing[q] * VALUE_MULT[q]; VALUE_MULT[k] = 1.2 * v * (DISH[k].m || 1) * (seferOn('antep') ? 1.15 : 1) * (1 + .15 * (dishLv(k) - 1)); }
}
function itemValue(k) { refreshValueMult(); return Math.max(1, Math.round(marketBase() * (VALUE_MULT[k] || 1))); }
        
        
        function getRecipeCost(bId, ingredient) { const b = BUILDINGS_DB.find(x=>x.id===bId); const data = GAME.producers[bId]; let base = b.baseRecipe[ingredient]; if (ingredient === 'strawberry') base = Math.round(base * strawScale()); if(!data) return base; const reduction = Math.floor(base * (0.03 * (data.level - 1) + 0.01 * getSkillLevel('recipe_saver'))); return Math.max(1, base - reduction); }
        
        function getUpgradeTime(id, level) {
            let base = 30000; 
            if(id === 'jam_factory') base = 20000;
            else if(id === 'milk_factory') base = 30000;
            else if(id === 'juice_bar') base = 45000;
            else if(id === 'bakery') base = 75000;
            else if(id === 'icecream_shop') base = 120000;
            else if(id === 'candy_factory') base = 180000;
            
            let time = base * Math.pow(level, 1.1);
            let buildLvl = getSkillLevel('builder');
            if(buildLvl > 0) time *= Math.pow(0.95, buildLvl);
            
            return Math.floor(time);
        }

        function formatTime(ms) {
            let s = Math.floor(ms/1000);
            if(s < 60) return s + "s";
            let m = Math.floor(s/60);
            return m + "dk";
        }

        function showBuildingInfo(id) { 
    playSystemBeep('click'); 
    
    const data = GAME.producers[id]; 
    const b = BUILDINGS_DB.find(x=>x.id===id); 
    
    // 1. Üretim Hızı Hesaplaması
    let currentSpeed = b.baseTime / 1000; 
    for(let i=1; i<data.level; i++) {
        currentSpeed *= 0.9; // Her seviyede %10 hız artışı (0.9 çarpanı)
    }

    // 2. İndirim Yüzdesi Hesaplaması (Yeni %4.5 kuralına göre)
    // 20. seviyede %90 indirim hedefleniyor.
    const currentDiscountPct = Math.min(40, Math.floor(3 * (data.level - 1) + 1 * getSkillLevel('recipe_saver')));

    // 3. Modal Mesajını Oluşturma
    const msg = `
        <p><b>Seviye ${data.level}</b></p>
        <hr style="border:0; border-top:1px dashed #ddd; margin: 10px 0;">
        
        <p>Üretim Hızı: <b>${currentSpeed.toFixed(1)}s</b> (Her seviyede %10 hızlanır)</p>
        <p>Malzeme İndirimi: <b>%${currentDiscountPct}</b></p>
        
        <hr style="border:0; border-top:1px dashed #ddd; margin: 10px 0;">
        
        <p><b><svg class=ic><use href=#i-unlock></use></svg> Kilitler:</b></p>
        <ul style="padding-left:20px; margin:5px 0;">
            <li>Sv. 1: Elle üretim</li>
            <li>Sv. 10: Üretimci işe alınır ${data.level >= 10 ? '<svg class=ic><use href=#i-check></use></svg>' : '<svg class=ic><use href=#i-lock></use></svg>'}</li>
            <li>Sv. 5 ve depo 50: Tedarikçi işe alınır ${data.level >= 5 ? '<svg class=ic><use href=#i-check></use></svg>' : '<svg class=ic><use href=#i-lock></use></svg>'}</li>
        </ul>
    `;
    
    showModal(b.name, "", [{text:"Tamam", bg:'#2196f3'}]); 
    document.getElementById('modal-msg').innerHTML = msg; 
}
        
const UP_TIER = [1, 2.5, 5, 9, 15, 24], upMoney = (b, L) => { const v = b.upgrade.money * L * Math.pow(1.28, L - 1) * UP_TIER[BUILDINGS_DB.indexOf(b)], k = Math.pow(10, Math.max(1, Math.floor(Math.log10(v)) - 1)); return Math.round(v / k) * k; };
        function upDisc(n) { return Math.max(1, Math.ceil(n * (1 - 0.015 * getSkillLevel('upgrade_saver')))); }
function startUpgrade(id, type) { 
    const data = GAME.producers[id]; 
    if (data.upgrading) return;
    const b = BUILDINGS_DB.find(x=>x.id===id); 
    
    let time = getUpgradeTime(id, data.level);

    // --- YENİ ZORLUK ÇARPANI BAŞLANGICI ---
    let costMultiplier = 1;
    if (id === 'jam_factory' && data.level >= 15) {
        costMultiplier = 2; // Sv. 15 ve sonrası için 2x zorluk
    }
    // --- YENİ ZORLUK ÇARPANI BİTİŞİ ---

    if(type === 'level') { 
        const cost = upDisc(upMoney(b, data.level)); 
        
        // Ürün miktarları zorluk çarpanı ile çarpılır
        const iAmt = upDisc(b.upgrade.itemAmt * data.level * costMultiplier); 
        const rAmt = upDisc(b.upgrade.rawAmt * data.level * costMultiplier); 
        
        if(GAME.money<cost || GAME.inventory[b.upgrade.item]<iAmt || GAME.inventory[b.upgrade.raw]<rAmt) return showModal("Yetersiz","Kaynak yetmiyor."); 
        
        addMoney(-cost); 
        GAME.inventory[b.upgrade.item]-=iAmt; 
        GAME.inventory[b.upgrade.raw]-=rAmt; 
    } else { 
        const cost = 200 + (Math.floor(data.maxStorage/5) * 100); 
        if(GAME.money<cost) return showModal("Yetersiz", "Para yetmiyor."); 
        addMoney(-cost); 
    } 
    playSystemBeep('normal'); 
    data.upgrading = true; 
    data.upgradeType = type; 
    data.upgradeEnd = Date.now() + time; 
    data.upgradeTotal = time; 
    updateUI(); 
}

        function updateUpgradeTimers() { const now = Date.now(); for(let id in GAME.producers) { const data = GAME.producers[id]; if(data.upgrading) { const timeLeft = Math.ceil((data.upgradeEnd - now) / 1000); const min = Math.floor(timeLeft / 60); const sec = timeLeft % 60;  if(now >= data.upgradeEnd) { data.upgrading = false; if(data.upgradeType === 'level') { data.level++; data.maxStorage = Math.max(data.maxStorage, depoAt(data.level)); toast(`<b>${BUILDINGS_DB.find(x=>x.id===id).name} Sv. ${data.level}</b>${data.level === 5 ? 'Artık tedarikçi alabilirsin' : data.level === 10 ? 'Artık üretimci alabilirsin' : 'Tadilat tamamlandı'}`); World.celebrate(id); trackQuest('upgrade_building', 1); } else { data.maxStorage += 5; toast(`<b>Depo genişledi</b>${BUILDINGS_DB.find(x=>x.id===id).name}: ${data.maxStorage}`); } playSystemBeep('high'); updateUI(); } } } }
        function autoLoop() { const now = Date.now(); for(let id in GAME.producers) { const data = GAME.producers[id]; const b = BUILDINGS_DB.find(x=>x.id===id); if(data.upgrading) continue; if(data.produceEnd > 0) { if(now >= data.produceEnd) { data.produceEnd = 0; if (data.auto) gainWork(id + '_p'); let dbl = Math.random() < 0.01 * getSkillLevel('double_prod') + (data.auto ? eff(id + '_p', 'cift') : 0) && (data.autoCollect || data.storage + 2 * b.output <= data.maxStorage); let outN = b.output * (dbl ? 2 : 1); if(data.autoCollect) { GAME.inventory[b.product] += outN; World.haul(id); const w = id + '_t'; gainWork(w); if (roll(w, 'bahsis')) addMoney(Math.round(marketBase() * 1.5)); if (roll(w, 'sans')) GAME.inventory.seed += 3; if (eff(w, 'merak')) addXP(Math.round(5 * eff(w, 'merak') + Math.random() * .99)); } else { data.storage = Math.min(data.maxStorage, data.storage + outN); if(!data.auto && !document.getElementById('production-view').classList.contains('active-view')) playSystemBeep('high'); } addXP(5 + 3 * getSkillLevel('xp_prod')); trackQuest('produce_' + b.product, outN); trackQuest('produce', outN); updateUI(); qNext(id, data); } } else qNext(id, data); } }
        
        // ============ TESİS PANELİ ============
        const secT = ms => (ms / 1000 < 10 ? (ms / 1000).toFixed(1).replace('.', ',') : Math.round(ms / 1000)) + ' sn', durT = ms => { const s = Math.ceil(ms / 1000); return s >= 60 ? Math.floor(s / 60) + ' dk' + (s % 60 ? ' ' + s % 60 + ' sn' : '') : s + ' sn'; };
        const depoAt = l => l * 5;
        function prodMs(id, lvl) { const b = BUILDINGS_DB.find(x => x.id === id), d = GAME.producers[id]; let t = b.baseTime * (1 - 0.025 * getSkillLevel('master')); if (d.auto) t *= (1 - 0.04 * getSkillLevel('staff_speed')) * (1 - eff(id + '_p', 'hizli')); return t * Math.pow(0.9, (lvl || d.level) - 1) * nearBonus(id) * (seferOn('bursa') ? .94 : 1) * (offlineRun.on ? (getSkillLevel('nightw') ? 1 / 1.5 : 1) : (getSkillLevel('day') ? 1 / 1.2 : 1) * (buffOn('tesis') ? 1 / 1.5 : 1)); }
        const discAt = l => Math.min(40, Math.floor(3 * (l - 1) + getSkillLevel('recipe_saver'))), MERCH = ['flour', 'milk', 'sugar', 'ice'];
        const needChip = (icon, have, need, name) => `<div class="fx-chip ${have >= need ? '' : 'miss'}" title="${name}">${icon}<span><b>${fmtN(have)}</b>/${fmtN(need)}</span></div>`;
        const BIMG = {}; const bimg = id => { const k = id + (GAME.producers[id] ? (GAME.producers[id].level >= 10 ? 3 : GAME.producers[id].level >= 5 ? 2 : 1) : 0); return BIMG[k] ? `<img alt="" src="${BIMG[k]}">` : `<img alt="" data-b="${id}|${k}">`; };
        function fillBimg() { const e = document.querySelector('#buildings-list img[data-b]'); if (!e) { fillBimg.on = 0; return; } const [id, k] = e.dataset.b.split('|'); e.src = BIMG[k] = World.buildShot(id); e.removeAttribute('data-b'); document.getElementById('buildings-list')._h = ''; requestAnimationFrame(fillBimg); }
        function upCard(o) { return `<div class="fx-up ${o.run ? 'run' : ''} ${o.max ? 'max' : ''}"><div class="fx-uh">${svgI(o.icon)}<b>${o.title}</b></div><div class="fx-lv">${o.from}${o.max ? '' : `<svg viewBox="0 0 24 24"><path d="M4 12h14M13 6l6 6-6 6"/></svg><em>${o.to}</em>`}</div>${o.info}${o.run ? `<div class="fx-wait"><i><s id="fx-upbar"></s></i><b id="fx-uptime"></b></div>` : o.max ? '<div class="fx-full">En yüksek</div>' : `<div class="fx-need">${o.need}</div><button class="fx-buy" onclick="${o.fn}" ${o.ok ? '' : 'disabled'}><span>${fmtN(o.cost)}${COIN}</span><small>${o.time}</small></button>`}</div>`; }
        function factoryHTML(id) {
            const b = BUILDINGS_DB.find(x => x.id === id), d = GAME.producers[id], I = GAME.inventory, ing = Object.keys(b.baseRecipe), miss = ing.filter(k => (I[k] || 0) < getRecipeCost(id, k)), full = d.storage >= d.maxStorage && !d.autoCollect, busy = d.produceEnd > 0, P = ITEMS_INFO[b.product], near = nearBonus(id) < 1, L = d.level, M = id === 'jam_factory' && L >= 15 ? 2 : 1;
            const c1 = upDisc(upMoney(b, L)), ia = upDisc(b.upgrade.itemAmt * L * M), ra = upDisc(b.upgrade.rawAmt * L * M), okI = I[b.upgrade.item] >= ia, okR = I[b.upgrade.raw] >= ra, up = d.upgrading, time = durT(getUpgradeTime(id, L));
            const label = up ? 'Tadilat sürüyor' : busy ? '' : full ? 'Depo dolu, önce topla' : miss.length ? 'Malzeme eksik' : `${fmtN(Math.max(1, Math.min(batchN(), canMake(id))) * b.output)} tane üret`;
            return `<div class="fx-hero">${bimg(id)}<div class="fx-badge"><small>Seviye</small><b>${L}</b></div><div class="fx-near ${near ? 'on' : ''}">${near ? 'Yakın tarlalar: %10 hızlı' : `Çevrede ${Math.min(NEAR_NEED, World.nearFields(id))}/${NEAR_NEED} arazi`}</div></div>
                <div class="fx-card"><div class="fx-line"><div class="fx-chips">${ing.map(k => needChip(ITEMS_INFO[k].icon, I[k] || 0, getRecipeCost(id, k), ITEMS_INFO[k].name)).join('')}</div><svg class="fx-arrow" viewBox="0 0 24 24"><path d="M4 12h14M13 6l6 6-6 6"/></svg><div class="fx-ring"><svg viewBox="0 0 80 80"><circle cx="40" cy="40" r="35"/><circle id="fx-ring" cx="40" cy="40" r="35" pathLength="100"/></svg>${P.icon}${b.output > 1 ? `<b>x${b.output}</b>` : ''}</div></div>
                ${!busy && !up && miss.length ? `<p class="fx-hint">${miss.map(k => `${fmtN(getRecipeCost(id, k) - (I[k] || 0))} ${ITEMS_INFO[k].name}`).join(', ')} eksik.${miss.some(k => MERCH.includes(k)) ? ' Gezgin tüccarda bulunur.' : ''}</p>` : ''}
                <button class="fx-go ${busy ? 'busy' : ''}" onclick="produceTap('${id}')" ${busy || up || full || miss.length ? 'disabled' : ''}><s id="fx-fill"></s><span id="fx-text">${label}</span></button>${up || prodAuto(d) ? '' : `<div class="fx-q">${busy ? `<span>${d.q ? `Sırada ${d.q} üretim var` : 'Sıra boş'}</span>${d.q ? `<button class="qx" onclick="clearQ('${id}')">Sırayı sil</button>` : ''}<button class="qa" onclick="addBatch('${id}')" ${(d.q || 0) >= QMAX - 1 || canMake(id) <= (d.q || 0) ? 'disabled' : ''}>+${batchN()} ekle</button>` : `<span>Bir dokunuşta kaç üretim?</span><div class="seg">${[1, 5, 10].map(n => `<button aria-pressed="${batchN() === n}" onclick="setBatch(${n})">${n}</button>`).join('')}</div>`}</div>`}</div>
                <div class="fx-card fx-store"><div class="fx-crate ${d.storage ? 'has' : ''}">${P.icon}</div><div class="fx-smid"><div class="fx-sh"><b>Depo</b><span>${d.storage}/${d.maxStorage}</span></div><i class="fx-bar ${full ? 'full' : ''}"><s style="width:${d.storage / d.maxStorage * 100}%"></s></i><small>${d.autoCollect ? STAFF[id].t.name + ' ürünleri çantana taşıyor' : full ? 'Dolu, üretim bekliyor' : P.name}</small></div>${d.autoCollect ? '' : `<button class="fx-get" onclick="collectTap('${id}', this)" ${d.storage ? '' : 'disabled'}>Topla</button>`}</div>
                ${upCard({ icon: 'hammer', title: L >= 10 ? 'Tesis' : 'Geliştir', from: 'Sv. ' + L, to: 'Sv. ' + (L + 1), max: L >= 10, run: up, info: `<div class="fx-gain"><div><small>Üretim</small><b>${secT(prodMs(id))}</b>${L < 10 ? `<em>${secT(prodMs(id, L + 1))}</em>` : ''}</div><div><small>Malzeme</small><b>-%${discAt(L)}</b>${L < 10 ? `<em>-%${discAt(L + 1)}</em>` : ''}</div><div><small>Depo</small><b>${d.maxStorage}</b>${L < 10 ? `<em>${Math.max(d.maxStorage, depoAt(L + 1))}</em>` : ''}</div><div><small>Satış</small><b>+%${(L - 1) * 3}</b>${L < 10 ? `<em>+%${L * 3}</em>` : ''}</div></div>${L === 4 ? '<p class="fx-new">5. seviyede tedarikçi alabilirsin</p>' : L === 9 ? '<p class="fx-new">10. seviyede üretimci alabilirsin</p>' : ''}`, need: needChip(ITEMS_INFO[b.upgrade.item].icon, I[b.upgrade.item], ia, '') + needChip(ITEMS_INFO[b.upgrade.raw].icon, I[b.upgrade.raw], ra, ''), cost: c1, time, ok: !up && GAME.money >= c1 && okI && okR, fn: `upTap('${id}')` })}
                <h3 class="fx-h">Çalışanlar</h3>${staffRows(id)}<button class="fx-move" onclick="World.startMove('${id}')">Tesisi taşı</button>`;
        }
        function upTap(id) { startUpgrade(id, 'level'); renderBuildings(); }
        function buildHTML() {
            const L = BUILDINGS_DB.filter(b => !GAME.producers[b.id]), yapi = '<h3>Çiftlik yapıları</h3>' + grid(['mutfak', 'fidanlik', 'golet', 'korkuluk', 'sera']); if (!L.length) return '<p class="empty">Bütün tesisler kuruldu. Geliştirmek için haritada tesise dokun.</p>' + yapi; const first = L[0];
            return L.map(b => { const lock = GAME.rank < b.rank, have = b.buildItem ? GAME.inventory[b.buildItem] || 0 : 0, okItem = !b.buildItem || have >= b.buildAmt, ok = !lock && GAME.money >= b.cost && GAME.xp >= b.xp && okItem, P = ITEMS_INFO[b.product], req = (t, k) => `<li class="${k ? 'ok' : ''}">${t}</li>`;
                return `<div class="fx-build ${lock ? 'lock' : ''} ${b === first ? 'next' : ''}"><div class="fx-pic">${bimg(b.id)}<span>${P.icon}</span></div><div class="fx-bi"><b>${b.name}</b><small>${P.name} üretir</small><ul>${b.rank ? req('Rütbe: ' + RANKS_DB[b.rank].name, !lock) : ''}${req(fmtN(b.xp) + ' XP', GAME.xp >= b.xp)}${b.buildItem ? req(`${ITEMS_INFO[b.buildItem].name} ${Math.min(have, b.buildAmt)}/${b.buildAmt}`, okItem) : ''}</ul></div><button class="fx-buy" onclick="World.startBuild('${b.id}')" ${ok ? '' : 'disabled'}><span>${fmtN(b.cost)}${COIN}</span><small>${ok ? 'Kur' : lock ? 'Kilitli' : GAME.xp >= b.xp && okItem ? 'Altın yetmiyor' : 'Eksik var'}</small></button></div>`; }).join('') + yapi;
        }
        function renderBuildings() {
            if (!viewOpen('production')) return; const id = World.focus; setHTML('buildings-list', id && GAME.producers[id] ? factoryHTML(id) : buildHTML()); fxTick(); if (!fillBimg.on) { fillBimg.on = 1; requestAnimationFrame(fillBimg); }
        }
        // halka, dolan düğme ve sayaçlar: yazı yeniden kurulmadan akar
        function fxTick() {
            const id = World.focus, d = id && GAME.producers[id]; if (!d || !viewOpen('production')) return; const now = Date.now(), r = document.getElementById('fx-ring'), f = document.getElementById('fx-fill'), t = document.getElementById('fx-text'); if (!r) return; const on = d.produceEnd > 0, left = Math.max(0, d.produceEnd - now), p = on ? Math.min(1, 1 - left / (d.produceMs || prodMs(id))) : 0;
            r.style.strokeDashoffset = 100 - p * 100; f.style.width = p * 100 + '%'; if (on && !d.upgrading) t.textContent = (d.auto && d.staff.p ? STAFF[id].p.name + ' üretiyor, ' : 'Üretiliyor, ') + secT(left);
            const u = document.getElementById('fx-upbar'); if (u && d.upgrading) { u.style.width = Math.min(100, 100 - (d.upgradeEnd - now) / d.upgradeTotal * 100) + '%'; document.getElementById('fx-uptime').textContent = durT(Math.max(0, d.upgradeEnd - now)); }
        }
        setInterval(fxTick, 90);
        // ============ HARİTADAN ÜRETİM: solda toplama, sağda üretim balonu ============
        const prodAuto = d => d.auto && d.staff && d.staff.p, prodMiss = id => { const b = BUILDINGS_DB.find(x => x.id === id); return Object.keys(b.baseRecipe).filter(k => (GAME.inventory[k] || 0) < getRecipeCost(id, k)); };
        const depoFull = d => d.storage >= d.maxStorage && !d.autoCollect;
        function popState(id) { const d = GAME.producers[id]; return !d || d.upgrading || d.autoCollect || !(d.storage > 0) ? '' : d.storage >= d.maxStorage ? 'full' : 'get'; }
        function makeState(id) { const d = GAME.producers[id]; if (!d || d.upgrading || depoFull(d)) return ''; if (d.produceEnd > 0) return 'busy'; return prodMiss(id).length ? 'need' : prodAuto(d) ? '' : 'make'; }
        function popKey(id, s) { return s + (id === 'market' ? fmtN(tillNow()) : GAME.producers[id].storage); }
        const makeKey = (id, s) => s + (s === 'need' ? prodMiss(id)[0] : s === 'busy' ? 'q' + (GAME.producers[id].q || 0) : s === 'make' ? 'n' + Math.min(batchN(), canMake(id)) : '');
        const popRing = id => { const d = GAME.producers[id]; return d && d.produceEnd > 0 && !d.upgrading ? clamp(1 - (d.produceEnd - Date.now()) / (d.produceMs || 8000), 0, 1) : 0; };
        function popHTML(id) { return id === 'market' ? `${COIN}<b>${fmtN(tillNow())}</b>` : `${ITEMS_INFO[BUILDINGS_DB.find(x => x.id === id).product].icon}<b>${GAME.producers[id].storage}</b>`; }
        function makeHTML(id, s) { return s === 'need' ? ITEMS_INFO[prodMiss(id)[0]].icon + '<b>!</b>' : s === 'busy' ? svgI('factory') + (GAME.producers[id].q > 0 ? `<b>${GAME.producers[id].q + 1}</b>` : '') : '<svg class="mk" viewBox="0 0 24 24"><path d="M8 4.500l12 7.500-12 7.500z"/></svg>' + (Math.min(batchN(), canMake(id)) > 1 ? `<b>${Math.min(batchN(), canMake(id))}</b>` : ''); }
        const popAria = s => ({ till: 'Kasayı topla' })[s] || 'Ürünleri topla', makeAria = s => ({ make: 'Üret', need: 'Malzeme eksik', busy: 'Üretiliyor' })[s];
        function needToast(id) { const L = prodMiss(id), b = BUILDINGS_DB.find(x => x.id === id); toast(`<b>${b.name}: malzeme eksik</b>${L.map(k => `${fmtN(getRecipeCost(id, k) - (GAME.inventory[k] || 0))} ${ITEMS_INFO[k].name}`).join(', ')} lazım${L.some(k => MERCH.includes(k)) ? '. Gezgin tüccarda bulunur' : ''}`); }
        function popTap(id, el) { if (popState(id) && !World.placing) collectTap(id, el); }
        function makeTap(id) { const s = makeState(id); if (!s || World.placing) return; World.bump(id); if (s === 'need') { playSystemBeep('error'); return needToast(id); } if (s === 'busy') return addBatch(id); if (s === 'make') { startBatch(id); playSystemBeep('normal'); } }
        function collectTap(id, el) { const d = GAME.producers[id], b = BUILDINGS_DB.find(x => x.id === id), n = d.storage; if (!n) return; collectProduct(id); World.bump(id); for (let i = 0; i < Math.min(6, n); i++) setTimeout(() => flyBerry(el, b.product), i * 70); floatAt(el, '+' + n); saveGame(); }
        function produceTap(id) { if (makeState(id) !== 'make') return; startBatch(id); playSystemBeep('normal'); World.bump(id); renderBuildings(); }
        const QMAX = 10, batchN = () => GAME.batch || 5, canMake = id => { const b = BUILDINGS_DB.find(x => x.id === id); return Math.min(...Object.keys(b.baseRecipe).map(k => Math.floor((GAME.inventory[k] || 0) / getRecipeCost(id, k)))); };
        function setBatch(n) { GAME.batch = n; playSystemBeep('click'); saveGame(); renderBuildings(); }
        function startBatch(id) { const d = GAME.producers[id], n = Math.max(1, Math.min(batchN(), canMake(id))); startProduction(id); if (d.produceEnd > 0) d.q = n - 1; }
        function addBatch(id) { const d = GAME.producers[id]; if (prodAuto(d) || !(d.produceEnd > 0)) return; const n = Math.min(batchN(), QMAX - 1 - (d.q || 0), canMake(id) - (d.q || 0)); if (n <= 0) { playSystemBeep('error'); return toast((d.q || 0) >= QMAX - 1 ? '<b>Sıra dolu</b>En çok 10 üretim sıraya girer' : '<b>Sıraya eklenemedi</b>Malzeme bu kadarına yetiyor'); } d.q = (d.q || 0) + n; playSystemBeep('normal'); World.bump(id); saveGame(); renderBuildings(); }
        function clearQ(id) { GAME.producers[id].q = 0; playSystemBeep('click'); saveGame(); renderBuildings(); }
        function qNext(id, d) { if (d.auto) return startProduction(id, true); if (!(d.q > 0)) return; if (prodMiss(id).length) { d.q = 0; return; } startProduction(id, true); if (d.produceEnd > 0) d.q--; }
        // tek düğme: bütün depoları toplar, duran tesislerde birer üretim başlatır
        const allList = () => Object.keys(GAME.producers).filter(id => popState(id) || makeState(id) === 'make');
        function allTap() { const L = allList(); L.forEach((id, i) => setTimeout(() => { if (popState(id)) collectTap(id, World.popEl(id) || document.getElementById('allbtn')); if (makeState(id) === 'make') { startBatch(id); World.bump(id); } }, i * 90)); if (L.length) playSystemBeep('coin'); }

        // ============ KASA: köylüler sen yokken de tezgâha para bırakır ============
        function oldTill(l = GAME.till.l) { let s = 0; BUILDINGS_DB.forEach((b, i) => { const d = GAME.producers[b.id]; if (d) s += d.level * (i + 1); }); return marketBase() * .9 * (1 + s * .2) * (1 + .2 * (l - 1)); }
        const tillNow = () => Math.floor(GAME.stall.cash), tillCost = () => { const c = oldTill() * 40 * GAME.till.l, k = Math.pow(10, Math.max(1, Math.floor(Math.log10(c)) - 1)); return Math.round(c / k) * k; };
        const inTutorialG = () => GAME.guide < 4 || GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7 || !GAME.tutorialStep && GAME.harvestCount < 1, tillOn = () => !inTutorialG();
        const tillState = () => { const n = tillNow(); if (!tillOn() || n <= 0) return ''; const e = !stallView().length; return e ? 'till full' : n >= marketBase() * 4 ? 'till' : ''; };
        function tillTap(el) { const n = tillNow(), S = GAME.stall; if (n <= 0) return; const x = Math.round(S.xp); S.cash = 0; S.xp = 0; addMoney(n); jobHit('kasa', n); if (x > 0) addXP(x); playSystemBeep('coin'); World.bump('market'); coinFly(el, 8); floatAt(el, `+${fmtN(n)}${x ? `, +${fmtN(x)} XP` : ''}`); saveGame(); renderStall(); }
        function tillUp() { const c = tillCost(); if (GAME.till.l >= STALL_MAX || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.till.l++; playSystemBeep('high'); World.celebrate('market'); toast(`<b>Tezgâh Sv. ${GAME.till.l}</b>Raflar büyüdü, satış hızlandı`); renderStall(); saveGame(); }
        // ============ İŞLER: köylülerin verdiği üç iş ve sandık ============
        // GAME.jobs: L üç iş (kısa, orta, büyük), st damga, box seçenekler, cd değiştirme beklemesi, jc sayaçlar
        const JSIZE = ['Kısa iş', 'Orta iş', 'Büyük hedef'], STAMPS = 5, JCD = 120000, jobsOn = () => GAME.fixedQuestIndex >= 6 && !busyTutorial();
        const ownB = () => BUILDINGS_DB.filter(b => GAME.producers[b.id]), jobVal = z => Math.max(marketBase() * 12, ...ownB().map(b => itemValue(b.product))) * [.9, 2, 4.2][z];
        const JC = { hc: () => GAME.harvestCount, land: () => GAME.totalCells, rank: () => GAME.rank, puan: () => Math.floor(beautyPoints()), kalp: () => heartSum(), tur: () => FISH.filter(f => f.kg && GAME.book.fish[f.n]).length };
        const jcount = c => JC[c] ? JC[c]() : c.startsWith('s:') ? GAME.stats[c.slice(2)] || 0 : c.startsWith('lv:') ? (GAME.producers[c.slice(3)] || { level: 0 }).level : (GAME.jobs.jc[c] || 0);
        function jobHit(c, n = 1) { if (!GAME.jobs) return; GAME.jobs.jc[c] = (GAME.jobs.jc[c] || 0) + n; }
        const jobRace = () => jobsOn() && GAME.jobs.L.some(j => j && j.race && j.s && !j.ok);
        function jobProg(j) {
            if (j.sup) { let h = 0, t = 0; for (const k in j.sup) { h += Math.min(j.sup[k], GAME.inventory[k] || 0); t += j.sup[k]; } return [h, t]; }
            if (j.ok) return [j.n, j.n]; if (j.race && !j.s) return [0, j.n]; if (j.c === 'seri') return [Math.min(j.n, j.m || 0), j.n]; return [Math.max(0, Math.min(j.n, Math.floor(jcount(j.c) - j.b))), j.n];
        }
        const jobDone = j => { const [a, b] = jobProg(j); return a >= b; };
        const WANT = [
            ['cemile', 'Kızımın düğünü var', 'Sofraya {x} lazım. Misafirler yola çıktı bile.'], ['cemile', 'Komşuya ikram', 'Yeni taşınan komşuya {x} götüreceğim.'], ['riza', 'Ustaların molası', 'Çatıda üç kişiyiz. Bize {x} iyi gelir.'], ['riza', 'Köprü bitti', 'Köprünün son çivisini çaktık. {x} ile kutlayalım.'],
            ['defne', 'Gizli kulüp', 'Kulüp toplantısı var, kimseye söyleme. {x} getirir misin?'], ['defne', 'Ağaç ev partisi', 'Ağaç evde parti veriyorum. {x} olmadan olmaz.'], ['nuri', 'Uzun gece', 'Bu gece göldeyim. Yanıma {x} alayım.'], ['nuri', 'Eski dostlar', 'Balıkçı arkadaşlar gelecek. {x} hazırlar mısın?'],
            ['aylin', 'Okul gezisi', 'Çocuklarla geziye çıkıyoruz. {x} lazım.'], ['aylin', 'Yıl sonu gösterisi', 'Gösteriden sonra ikram var. {x} yeter mi dersin?']
        ];
        const FEAST = [['aylin', 'Büyük kermes', 'Okulun damı için kermes yapıyoruz. {x} bağışlar mısın?'], ['cemile', 'Köy sofrası', 'Bütün köy aynı sofraya oturacak. {x} senden.'], ['riza', 'Hasat gecesi', 'Meydana masaları kurdum. {x} gelirse gece tamam.']];
        const supText = s => Object.keys(s).map(k => `${s[k]} ${ITEMS_INFO[k].name.toLocaleLowerCase('tr-TR')}`).join(', ').replace(/, ([^,]*)$/, ' ve $1');
        const pickR = a => a[Math.floor(Math.random() * a.length)];
        function supJob(id, list, sup) { const who = list.filter(w => isMet(w[0])), w = pickR(who.length ? who : list.filter(q => q[0] === 'cemile')); return { id, who: w[0], t: w[1], d: w[2].replace('{x}', supText(sup)), sup, val: Object.keys(sup).reduce((a, k) => a + sup[k] * itemValue(k), 0) }; }
        function jobPool(z) {
            const L = [], P = ownB(), cells = GAME.totalCells, lvl = GAME.areaLvl, met = (k, o = 'cemile') => isMet(k) ? k : o, add = (id, who, t, d, c, n, x) => L.push(Object.assign({ id, who, t, d: d.replace('{n}', fmtN(n)), c, n }, x));
            if (z === 0) {
                if (cells >= 6) add('yaris', met('defne'), 'Var mısın yarışa?', '60 saniyede elinle {n} tarla hasat et. Toplayıcı karışmaz.', 'el', Math.max(8, Math.min(40, Math.round(cells * 1.2))), { race: 60, k: 1.5 });
                if (cells >= 6 && (GAME.helpers.toplayici | 0) < 3) add('seri', met('defne'), 'Hiç durmadan', 'Hiç durmadan art arda {n} tarla hasat et.', 'seri', Math.max(5, Math.min(20, Math.round(cells * .5))), { k: 1.2 });
                add('elhasat', 'cemile', 'Kazan kaynıyor', 'Kazan boş kaldı. Elinle {n} tarla hasat et.', 'el', Math.max(8, Math.min(60, cells * 2)));
                for (const b of P) L.push(supJob('ver_' + b.product, WANT, { [b.product]: 2 + Math.min(8, Math.ceil(GAME.producers[b.id].level * .8)) }));
                for (const it of cats()) if (Date.now() - (it.pet || 0) > PET_MS) { add('sev', met('defne'), `${catName(it)} seni özledi`, `${catName(it)} mırlayana kadar sırtını sev.`, 'sev', 1, { go: 'kedi', esc: 1 }); break; }
                if (cats().length) add('oyna', met('defne'), 'Canı sıkılmış', `${catName(cats()[0])} evde tek başına. Onunla bir oyun oyna.`, 'oyna', 1, { go: 'kedi' });
                add('rafbos', 'cemile', 'Kapış kapış', 'Bir raftaki malı sonuna kadar sat.', 'bos', 1, { go: 'market' });
            } else if (z === 1) {
                const h = hotNow(), hn = h === 'strawberry' ? 25 : 8; add('ragbet', met('riza'), 'Köyün dilinde', 'Köylünün o an aradığı üründen {n} tane sat.', 'rag', hn, { go: 'market' });
                add('pahali', 'cemile', 'Malın iyisi', 'Pahalı fiyattan {n} ürün sat. Kaliten konuşsun.', 'pah', P.length ? 12 : 30, { go: 'market' });
                add('kasa', met('riza'), 'Kasa dolsun', 'Tezgâhın kasasından {n} altın topla.', 'kasa', Math.round(jobVal(1) * 1.6 / 50) * 50, { go: 'market' });
                for (const b of P) { const n = Math.max(4, Math.min(30, Math.round(200000 / prodMs(b.id)))) * b.output; add('uret_' + b.product, pickR(['cemile', met('aylin')]), `${ITEMS_INFO[b.product].name} zamanı`, `Bütün köy ${ITEMS_INFO[b.product].name.toLocaleLowerCase('tr-TR')} konuşuyor. {n} tane üret.`, 'produce_' + b.product, n, { go: b.id }); }
                if (countItem('golet')) { add('balik', 'nuri', 'Rastgele', 'Göl bugün cömert. {n} balık tut.', 's:fish', 3, { go: 'golet' }); if (JC.tur() < FISH.filter(f => f.kg).length) add('tur', 'nuri', 'Yeni bir tür', 'Daha önce hiç tutmadığın bir balık yakala.', 'tur', 1, { go: 'golet', k: 1.6 }); }
                if (lvl >= 3 && seasonIdx() !== 3) add('karga', met('defne'), 'Karga nöbeti', 'Kargalar çileklere göz dikti. {n} tanesini kovala.', 's:crows', 4);
                for (const k of Object.keys(KINDS)) if (kindOpen(k)) add('tur_' + k, 'cemile', `${KINDS[k].name} mevsimi`, `Özel tohumdan ek ve {n} ${KINDS[k].name.toLocaleLowerCase('tr-TR')} topla.`, 's:k_' + k, k === 'altin' || KINDS[k].kat > 2 ? 2 : KINDS[k].mel ? 4 : 6, { go: 'shop', k: 1.4 });
                if (GAME.obstacles.length >= 2) add('engel', met('riza'), 'Yolu aç', 'Haritada {n} engel kaldır. Altından ne çıkacağı belli olmaz.', 's:obstacles', 2);
                if (countItem('mutfak') && !dishLock('tatli')) { add('pisir', 'cemile', 'Yeni bir tat', 'Usta Mutfağında {n} porsiyon özel tat pişir.', 'pis', 4, { go: 'mutfak', k: 1.4 }); add('kivam', met('defne'), 'Tam kıvamında', 'Usta Mutfağında ibreyi {n} kez tam yeşilde durdur.', 'tam', 2, { go: 'mutfak', k: 1.5 }); }
                if (countItem('fidanlik')) add('melez', met('nuri'), 'Meraklı eller', 'Fidanlıkta iki çileği çaprazla, ne çıkacağına bak.', 'melez', 1, { go: 'fid', k: 1.2 });
                add('ziyaret', 'cemile', 'Misafir ağırla', 'Çiftliğe gelen bir köylünün isteğini karşıla.', 's:visits', 1);
                if (P.length > 1) { const [a, b] = [...P].sort(() => Math.random() - .5); L.push(supJob('iki', WANT, { [a.product]: 3 + GAME.producers[a.id].level, [b.product]: 3 + GAME.producers[b.id].level })); }
            } else {
                const nb = BUILDINGS_DB.find(b => !GAME.producers[b.id]), nr = RANKS_DB[GAME.rank + 1];
                if (nb && GAME.rank >= nb.rank && GAME.xp >= nb.xp * .5) add('tesis', met('riza'), `Sırada ${nb.name}`, `Temeli birlikte atalım. ${nb.name} tesisini kur.`, 'lv:' + nb.id, 1, { go: 'build', w: 4 });
                for (const b of P) { const l = GAME.producers[b.id].level, to = Math.min(10, l + (l < 3 ? 3 : 2)); if (l < 10) add('yuk_' + b.id, met('riza'), 'Tadilat vakti', `${b.name} tesisini seviye ${to} yap.`, 'lv:' + b.id, to - l, { go: b.id }); }
                if (GAME.totalCells + 3 <= getMaxLand()) add('arazi', 'cemile', 'Toprak bereketi', 'Çiftliğe {n} yeni arazi kat.', 'land', 3, { go: 'shop', k: cells < 9 ? .4 : 1 });
                if (nr && GAME.rank < 4 && GAME.xp >= nr.xp * .5) add('rutbe', met('aylin'), 'Adın duyulsun', `Köy seni ${nr.name} olarak anmak istiyor. Rütbeni yükselt.`, 'rank', 1, { w: 3 });
                if (lvl >= TRUCK_LEVEL) add('kamyon', met('nuri'), 'Şehre mal', 'Şehir kamyonunu {n} kez tam dolu gönder.', 's:trucks', 2);
                if (lvl >= 3) add('sus', met('defne'), 'Güzel bir köşe', 'Çiftliğe süs koy, güzelliği {n} puan artır.', 'puan', 8, { go: 'decor' });
                if (heartSum() < 25) add('kalp', met('aylin'), 'Gönül işi', 'Köyden biriyle dostluğunu bir kalp büyüt.', 'kalp', 1, { go: 'dost' });
                if (SK12.some(n => skState(n) !== 'own' && GAME.xp >= n.xp)) add('beceri', met('aylin'), 'Yeni bir yol', 'Bilgi Ağacında yeni bir beceri seç.', 'unlock_skill', 1, { go: 'tree' });
                add('buyuksat', 'cemile', 'Pazarın yıldızı', 'Tezgâhında {n} ürün sat.', 's:sold', P.length > 2 ? 200 : 120, { go: 'market' });
                if (P.length > 1) { const s = {}; [...P].sort(() => Math.random() - .5).slice(0, 3).forEach(b => s[b.product] = 5 + GAME.producers[b.id].level * 2); L.push(Object.assign(supJob('kermes', FEAST, s), { w: 2 })); }
            } return L;
        }
        function newJob(i) {
            const J = GAME.jobs, busy = J.L.filter((x, k) => x && k !== i).map(x => x.id), all = jobPool(i).filter(x => !busy.includes(x.id)), fresh = all.filter(x => !J.old.includes(x.id)), P = fresh.length ? fresh : all; let r = Math.random() * P.reduce((a, x) => a + (x.w || 1), 0), j = P[0]; for (const x of P) { r -= x.w || 1; if (r <= 0) { j = x; break; } }
            const v = Math.max(jobVal(i) * (j.k || 1), (j.val || 0) * 1.4), m = v * (.9 + Math.random() * .25), c = Math.pow(10, Math.max(0, Math.floor(Math.log10(m)) - 1)); j.rw = { money: Math.max(20, Math.round(m / c) * c), xp: Math.ceil(v * .02 + Math.sqrt(v) * 2.5) };
            const kd = Object.keys(KINDS).filter(kindOpen); if (i && kd.length && Math.random() < .35) j.rw.kd = [pickR(kd), i === 2 ? 6 : 3]; if (j.c && !j.race) j.b = jcount(j.c); delete j.val; delete j.w; delete j.k; J.L[i] = j; J.old.push(j.id); if (J.old.length > 12) J.old.shift(); return j;
        }
        function jobsInit() {
            const J = GAME.jobs = Object.assign({ L: [null, null, null], st: 0, done: 0, old: [], cd: [0, 0, 0], jc: {}, box: null }, GAME.jobs); if (!GAME.sk) { // v9.1: eski beceri altını ve alet parası geri verilir
                let back = 0; for (const s of SKILLS_OLD) for (let l = 0; l < Math.min(s.maxLevel, GAME.skills[s.id] || 0); l++) back += skillCostOf(s, l); const tool = (GAME.inventory.tool || 0) * 10; GAME.sk = {}; GAME.skills = {}; GAME.money += back + tool; if (GAME.totalCells > 5 || back) J.tell = [back, tool];
            } delete GAME.inventory.tool; for (const q of [GAME.activeQuest]) if (q && q.reward) delete q.reward.tool; if (jobsOn()) GAME.activeQuest = null;
        }
        function jobTick() {
            const J = GAME.jobs; if (J.tell && isFree()) { const [b, t] = J.tell; J.tell = 0; saveGame(); showModal('Çiftlikte yenilikler', `<div class="wb">${b + t ? `<div class="wb-g">${COIN}<b>${fmtN(b + t)}</b><small>Eski beceriler ve aletlerin parası geri verildi</small></div>` : ''}<div class="wb-l"><div>${svgI('scroll')}<span><b>Üç iş birden</b><small>Köylüler iş veriyor, 5 işte bir sandık açılıyor</small></span></div><div>${svgI('star')}<span><b>12 beceri, iki yol</b><small>Bilgi Ağacında yolunu yeniden seç</small></span></div><div>${svgI('crate')}<span><b>Görev malı ayrılır</b><small>Tezgâh, işe gereken ürüne dokunmaz</small></span></div></div></div>`, [{ text: 'Harika', bg: '#35a04c' }]); }
            if (!jobsOn()) return; let ch = false; for (let i = 0; i < 3; i++) {
                let j = J.L[i]; if (!j) { newJob(i); ch = true; continue; } if (j.sup) { if (!j.said && jobDone(j)) { j.said = 1; playSystemBeep('normal'); } continue; } if (j.ok) continue;
                if (j.c.startsWith('s:k_') && GAME.seeds[j.c.slice(4)] === undefined) { newJob(i); continue; } if (jobDone(j)) { j.ok = 1; playSystemBeep('high'); ch = true; if (j.race) toast(`<b>Yetiştin!</b>${j.t} tamam`); }
                else if (j.race && j.s && Date.now() > j.s + j.race * 1000) { j.s = 0; playSystemBeep('error'); toast('<b>Süre bitti</b>Hazır olunca yeniden dene'); ch = true; }
            } if (ch) saveGame(); renderQuestLine(); if (viewOpen('jobs') && !uiPressed) renderJobs();
        }
        const rwText = r => `+${fmtN(r.money)} altın, +${fmtN(r.xp)} XP${r.kd ? `, ${r.kd[1]} ${KINDS[r.kd[0]].name} tohumu` : ''}`;
        function claimJob(i, el) {
            const J = GAME.jobs, j = J.L[i]; if (!j || !jobDone(j)) return playSystemBeep('error'); if (j.sup) for (const k in j.sup) GAME.inventory[k] -= j.sup[k];
            addMoney(j.rw.money); addXP(j.rw.xp); if (j.rw.kd) GAME.seeds[j.rw.kd[0]] += j.rw.kd[1]; J.st++; J.done++; raceHit('is'); GAME.fixedQuestIndex++; playSystemBeep('coin'); coinFly(el, 8); toast(`<b>${j.t}</b>${rwText(j.rw)}`); J.cd[i] = 0; newJob(i); updateUI(); saveGame(); renderJobs(); renderQuestLine();
        }
        function skipJob(i) { const J = GAME.jobs; if (Date.now() < J.cd[i]) return playSystemBeep('error'); playSystemBeep('click'); J.cd[i] = Date.now() + JCD; newJob(i); saveGame(); renderJobs(); renderQuestLine(); }
        function startRace(i) { const j = GAME.jobs.L[i]; if (!j || !j.race) return; j.s = Date.now(); j.b = jcount(j.c); playSystemBeep('high'); World.closeSheet(); renderQuestLine(); }
        function goJob(i) {
            const g = GAME.jobs.L[i].go; if (!g) return; if (g === 'kedi') { const c = cats()[0]; if (c) return openCat(c.id); return openShop('hayvan'); } if (g === 'golet') { World.closeSheet(); return openFish(); } if (g === 'mutfak') return openChef(); if (g === 'fid') return openFid();
            if (['shop', 'build', 'decor'].includes(g)) return openShop(g); if (g === 'dost') { World.focus = null; return switchView('dost'); } World.closeSheet(); World.openObj(g);
        }
        function openBox() {
            const J = GAME.jobs; if (J.st < STAMPS) return playSystemBeep('error'); if (!J.box) { const m = Math.round(jobVal(2) * 1.2 / 10) * 10, kd = Object.keys(KINDS).filter(kindOpen), A = [['altin', m], ...Object.keys(BUFFS).filter(k => k !== 'tesis' || ownB().length).map(k => [k])]; if (kd.length) A.push(['kd', pickR(kd), 10]); J.box = A.sort(() => Math.random() - .5).slice(0, 3); saveGame(); }
            playSystemBeep('high'); showModal('Sandığı aç', `<p>Birini seç, senin olsun.</p><div class="bx">${J.box.map((b, i) => { const B = BUFFS[b[0]]; return `<button onclick="takeBox(${i})">${B ? svgI(B[0]) : b[0] === 'altin' ? COIN : ITEMS_INFO[b[1]].icon}<span><b>${B ? B[1] : b[0] === 'altin' ? fmtN(b[1]) + ' altın' : `${b[2]} ${KINDS[b[1]].name} tohumu`}</b><small>${B ? B[2] : b[0] === 'altin' ? 'Hemen kasana girer' : 'Köyde zor bulunur'}</small></span></button>`; }).join('')}</div>`, [{ text: 'Sonra seçerim', bg: '#7d8a83' }]);
        }
        function takeBox(i) { const J = GAME.jobs, b = (J.box || [])[i]; if (!b || J.st < STAMPS) return; document.querySelector('#modal-btns button').click(); if (b[0] === 'altin') addMoney(b[1]); else if (b[0] === 'kd') GAME.seeds[b[1]] += b[2]; else GAME.buff = Object.assign({}, GAME.buff, { [b[0]]: Math.max(Date.now(), (GAME.buff || {})[b[0]] || 0) + BUFF_MS }); J.box = null; J.st -= STAMPS; playSystemBeep('coin'); const B = BUFFS[b[0]]; toast(`<b>${B ? B[1] : 'Sandıktan çıktı'}</b>${B ? B[2] : b[0] === 'altin' ? `+${fmtN(b[1])} altın` : `${b[2]} ${KINDS[b[1]].name} tohumu`}`); updateUI(); saveGame(); renderJobs(); }
        function renderJobs() {
            if (!viewOpen('jobs')) return; const J = GAME.jobs, now = Date.now(); if (!jobsOn()) return setHTML('jobs-list', '<p class="empty">İlk görevleri bitirince köylüler de iş verecek.</p>'); const full = J.st >= STAMPS, bf = Object.keys(BUFFS).filter(buffOn);
            setHTML('jobs-list', `<div class="jb-top ${full ? 'full' : ''}"><div class="jb-s">${Array.from({ length: STAMPS }, (_, i) => `<i class="${i < J.st ? 'on' : ''}">${i < J.st ? '<svg viewBox="0 0 24 24"><path d="M5 13l5 5 9-11"/></svg>' : ''}</i>`).join('')}</div>${svgI('chest')}<div class="jb-t"><b>${full ? 'Sandık hazır' : `Sandığa ${STAMPS - J.st} iş kaldı`}</b>${full ? '<button class="pc-b gold" onclick="openBox()">Aç</button>' : '<small>5 işte bir ödülünü kendin seçersin</small>'}</div></div>${bf.map(k => `<div class="jb-b">${svgI(BUFFS[k][0])}<b>${BUFFS[k][1]}</b><span>${dkT(GAME.buff[k] - now)}</span></div>`).join('')}` + J.L.map((j, i) => {
                if (!j) return ''; const [a, n] = jobProg(j), ok = a >= n, w = j.race && j.s && !ok, cd = J.cd[i] - now; return `<article class="jb z${i} ${ok ? 'ok' : ''}"><div class="jb-h"><img alt="" src="${face(j.who)}"><div><small>${JSIZE[i]}, ${FRIENDS_DB[j.who].name}</small><b>${j.t}</b></div>${ok || w ? '' : `<button class="jb-x" onclick="skipJob(${i})" ${cd > 0 ? 'disabled' : ''} aria-label="Bu işi değiştir">${cd > 0 ? Math.ceil(cd / 1000) : svgI('refresh')}</button>`}</div><p>${j.d}</p>${j.sup ? `<div class="jb-g">${Object.keys(j.sup).map(k => `<span class="${GAME.inventory[k] >= j.sup[k] ? 'y' : ''}">${ITEMS_INFO[k].icon}${fmtN(Math.min(j.sup[k], GAME.inventory[k] || 0))}/${j.sup[k]}</span>`).join('')}</div>` : `<div class="jb-p"><i><s style="width:${a / n * 100}%"></s></i><span>${fmtN(a)}/${fmtN(n)}</span></div>`}<div class="jb-f"><div class="jb-r"><span>${COIN}${fmtN(j.rw.money)}</span><span>${svgI('star')}${fmtN(j.rw.xp)}</span>${j.rw.kd ? `<span>${ITEMS_INFO[j.rw.kd[0]].icon}${j.rw.kd[1]}</span>` : ''}</div>${ok ? `<button class="pc-b" onclick="claimJob(${i},this)">${j.sup ? 'Teslim et' : 'Ödülü al'}</button>` : j.race ? (w ? `<b class="jb-c">${Math.max(0, Math.ceil((j.s + j.race * 1000 - now) / 1000))} sn</b>` : `<button class="pc-b gold" onclick="startRace(${i})">Başla</button>`) : j.go ? `<button class="pc-b soft2" onclick="goJob(${i})">Git</button>` : ''}</div></article>`; }).join(''));
        }
        // üst şerit: önce süren yarış, sonra biten iş, sonra en yakın iş
        function lineJob() { const L = GAME.jobs.L; let b = L.findIndex(j => j && j.race && j.s && !j.ok); if (b >= 0) return b; b = L.findIndex(j => j && jobDone(j)); if (b >= 0) return b; if (GAME.jobs.st >= STAMPS) return -1; return Math.max(0, L.map((j, i) => [j ? jobProg(j)[0] / jobProg(j)[1] - i * .01 : -1, i]).sort((x, y) => y[0] - x[0])[0][1]); }
        function jobLine(e) {
            e.style.display = ''; const J = GAME.jobs, i = lineJob(), st = `<em class="ql-s">${svgI('chest')}${Math.min(J.st, STAMPS)}/${STAMPS}</em>`; if (i < 0) { e.classList.add('ok'); return setHTML('quest-line', `${st}<span>Sandık seni bekliyor</span><b>Aç</b><s style="width:100%"></s>`); } const j = J.L[i]; if (!j) return; const [a, n] = jobProg(j), ok = a >= n, w = j.race && j.s && !ok; e.classList.toggle('ok', ok);
            setHTML('quest-line', `${st}<span>${ok ? j.t : j.sup ? `${FRIENDS_DB[j.who].name.split(' ')[0]}: ${supText(j.sup)}` : j.d.split(/(?<=\.) /).sort((x, y) => /\d/.test(y) - /\d/.test(x))[0]}</span><b>${ok ? (j.sup ? 'Teslim et' : 'Ödülü al') : w ? `${a}/${n}, ${Math.max(0, Math.ceil((j.s + j.race * 1000 - Date.now()) / 1000))} sn` : `${fmtN(a)}/${fmtN(n)}`}</b><s style="width:${a / n * 100}%"></s>`);
        }
        function openJobs() { World.focus = null; switchView('jobs'); }
        // tezgâhın dokunmayacağı mal: işler, kamyon, misafir ve sıradaki tesis
        function needOf(k) {
            let n = 0; if (GAME.jobs && jobsOn()) for (const j of GAME.jobs.L) if (j && j.sup && j.sup[k]) n += j.sup[k]; const q = GAME.truck, v = GAME.visit; if (q && q.on) for (const i of q.items) if (i.k === k) n += i.n - i.have; if (v && v.who && v.k === k) n += v.n;
            { const S = GAME.sefer, p = S && CITY[S.pin]; if (p && p.g[k]) n += Math.max(0, ldLeft(S.pin, k)); } const b = BUILDINGS_DB.find(b => !GAME.producers[b.id]); if (b && b.buildItem === k && GAME.rank >= b.rank && GAME.xp >= b.xp * .7 && GAME.money >= b.cost * .3) n += b.buildAmt; return n;
        }
        const nextGood = k => { const b = BUILDINGS_DB.find(b => !GAME.producers[b.id]); return b && b.buildItem === k && GAME.rank >= b.rank && GAME.xp >= b.xp * .7 && GAME.money >= b.cost * .3 ? b.buildAmt : 0; };
        const freeOf = k => Math.max(0, (GAME.inventory[k] || 0) - needOf(k));
        function shelfBack(i) { const s = GAME.stall.s[i]; if (!s || !s.n) return; GAME.inventory[s.k] = (GAME.inventory[s.k] || 0) + s.n; s.n = 0; s.a = 0; s.off = 1; playSystemBeep('plop'); updateUI(); saveGame(); renderStall(); }

        // ============ KÖYLÜLERİN SÖZLERİ ============
        const LIFE_LINES = {
            riza: { tamir: ['Şu çiviyi de çakalım, tamamdır.', 'Tahta dediğin kuru olacak.', 'Bu kapı gıcırdıyor, yağlarım.', 'Sağlam oldu, on yıl gider.'], ort: ['Belim ağrıdı ama değdi.', 'Bir çay olsa da içsek.', 'Yapan el, yorulmaz derler.'] },
            defne: { oyun: ['Yakalayamazsın ki beni!', 'Hop, hop, hop!', 'Pisi pisi, gel buraya!', 'Bak, tek ayakta durabiliyorum!'], ort: ['Büyüyünce çilek çiftçisi olacağım.', 'Bir tane çilek yesem fark eder misin?', 'Ödevimi yaptım, gerçekten!'] },
            nuri: { olta: ['Şşş, balık ürker.', 'Sabreden derviş, balığı görmüş.', 'Geldi geldi... kaçtı kerata.', 'Bu gölde dev bir sazan var.'], ort: ['Rüzgâr döndü, balık oynar bugün.', 'Eskiden balıklar bu kadardı.', 'Göl beni bekler.'] },
            cemile: { tat: ['Mis gibi kokuyor buralar.', 'Reçelin sırrı kısık ateştir.', 'Şu çileklerin rengine bak hele.', 'Bir kaşık daha şeker ister bu.'], ort: ['Ninen görse çok sevinirdi.', 'Üşütme kendini evladım.', 'Akşama börek açacağım, uğra.'] },
            aylin: { oku: ['Bir sayfa daha, sonra kalkarım.', 'Çocuklar bu hikâyeyi çok sevecek.', 'Çilek aslında bir meyve değilmiş, biliyor muydun?', 'Ne güzel bir sessizlik.'], ort: ['Yarın sınıfça buraya gelsek mi?', 'Defne ödevini yaptı mı acaba?', 'Bu manzarayı resmetmeli.'] }
        }, LIFE_SEA = [['Bahar gelmiş, her yer çiçek.'], ['Sıcak bastı, bir gölge bulayım.'], ['Yapraklar ne güzel düşüyor.'], ['Kar tutmuş, dikkat et kayma.']];
        function lifeLine(id, act) { const r = Math.random(), L = LIFE_LINES[id]; if (GAME.weather && GAME.weather.rain && seasonIdx() !== 3 && r < .3) return 'Yağmur berekettir.'; if (r < .15) return pickR(LIFE_SEA[seasonIdx()]); if (r < .27 && GAME.race && raceRank() === 1) return 'Yarışta seni geçen yok, bravo!'; return pickR(r < .72 && L[act] ? L[act] : L.ort); }
        // dokununca konuşur, günde bir kez küçük bir hediye verir
        function lifeTap(id) {
            const d = dayKey(new Date()); GAME.lifeGift = GAME.lifeGift || {}; playSystemBeep('normal'); if (GAME.lifeGift[id] === d) return World.lifeSay(id, lifeLine(id));
            GAME.lifeGift[id] = d; const kd = Object.keys(KINDS).filter(kindOpen), at = document.getElementById('money-container'); let t; if (kd.length && Math.random() < .5) { const k = pickR(kd); GAME.seeds[k] += 2; t = `2 ${KINDS[k].name} tohumu`; } else { const m = Math.round(jobVal(0) * .5 / 10) * 10; addMoney(m); t = `${fmtN(m)} altın`; coinFly(at, 5); } World.lifeSay(id, pickR(['Tam da seni arıyordum. Al, bu senin.', 'Elim boş gelmedim, buyur.', 'Bugünlük payın hazır.'])); toast(`<b>${FRIENDS_DB[id].name} sana hediye verdi</b>+${t}. Her gün bir kez verir`); updateUI(); saveGame();
        }

        // ============ RENK TEMALARI ============
        // r çatılar, w ev duvarı, d kapı ve panjur, a tenteler, f çit
        const PAINTS = {
            klasik: { name: 'Klasik', c: 0, sw: ['#b94a34', '#fff4e0', '#4a8f5a'] },
            lavanta: { name: 'Lavanta', c: 60000, r: [0x7e5fae, 0x9a7cc6], w: 0xf6effb, d: 0x5b3f8c, a: [0x8a63b8, 0xc98fd0, 0x6f86c9], f: 0xe8dcf4, sw: ['#7e5fae', '#f6effb', '#5b3f8c'] },
            deniz: { name: 'Deniz', c: 150000, r: [0x2c6e9e, 0x3f93b8], w: 0xf4fafd, d: 0x1f5a86, a: [0x2f86b8, 0x4fb3c4, 0x26608f], f: 0xffffff, sw: ['#2c6e9e', '#f4fafd', '#4fb3c4'] },
            orman: { name: 'Orman', c: 400000, r: [0x3f6b3a, 0x5a8248], w: 0xf3ead2, d: 0x6b4426, a: [0x4c8a45, 0xb58a3c, 0x2f6a4a], f: 0xb98a58, sw: ['#3f6b3a', '#f3ead2', '#6b4426'] },
            gunbatimi: { name: 'Gün Batımı', c: 1000000, r: [0xe0703c, 0xe8954a], w: 0xffe3cf, d: 0xb8375a, a: [0xe8584f, 0xf2a03d, 0xd9477a], f: 0xffd9b8, sw: ['#e0703c', '#ffe3cf', '#b8375a'] },
            gece: { name: 'Gece Mavisi', c: 3000000, r: [0x25305c, 0x37437a], w: 0xdfe4f2, d: 0xe0b040, a: [0x2f3d78, 0xd9a93a, 0x4a3f86], f: 0x55618f, sw: ['#25305c', '#dfe4f2', '#e0b040'] },
            altin: { name: 'Hanedan Altını', c: 12000000, r: [0xd9a01f, 0xe8b93c], w: 0xfffaf0, d: 0xa31c3a, a: [0xe0a81f, 0xa31c3a, 0xf0c04a], f: 0xf0c850, sw: ['#d9a01f', '#fffaf0', '#a31c3a'] }
        }, PAINT_PART = { hepsi: 'Hepsi', ev: 'Ev', tesis: 'Tesisler', pazar: 'Pazar', cit: 'Çitler' }, PT = { part: 'hepsi', img: {}, on: 0 };
        function paintInit() { GAME.paint = Object.assign({ own: { klasik: 1 }, on: {} }, GAME.paint); }
        const paintParts = () => PT.part === 'hepsi' ? ['ev', 'tesis', 'pazar', 'cit'] : [PT.part], paintOn = k => paintParts().every(p => (GAME.paint.on[p] || 'klasik') === k);
        function paintPart(p) { PT.part = p; playSystemBeep('click'); renderFarmShop(); }
        function paintUse(k) {
            const P = GAME.paint, D = PAINTS[k]; if (!P.own[k]) { if (GAME.money < D.c) return playSystemBeep('error'); addMoney(-D.c); P.own[k] = 1; playSystemBeep('high'); toast(`<b>${D.name} senin oldu</b>İstediğin yere, istediğin kadar boyayabilirsin`); } else playSystemBeep('normal');
            for (const p of paintParts()) if ((P.on[p] || 'klasik') !== k) { P.on[p] = k; World.repaint(p); } for (const i in BIMG) delete BIMG[i]; delete SHOTS.cit; updateUI(); saveGame(); renderFarmShop();
        }
        function paintHTML() {
            if (!PT.on) { PT.on = 1; const L = Object.keys(PAINTS), f = () => { const k = L.find(q => !PT.img[q]); if (!k) return; if (viewOpen('decor')) { PT.img[k] = World.paintShot(k); if (!uiPressed) renderFarmShop(); } setTimeout(f, viewOpen('decor') ? 60 : 900); }; setTimeout(f, 60); }
            return `<h3>Çiftliğinin rengi</h3><div class="pn-t">${Object.keys(PAINT_PART).map(p => `<button aria-pressed="${PT.part === p}" onclick="paintPart('${p}')">${PAINT_PART[p]}</button>`).join('')}</div><div class="pn-g">${Object.keys(PAINTS).map(k => { const D = PAINTS[k], own = GAME.paint.own[k], on = paintOn(k); return `<div class="pn ${on ? 'on' : ''}"><div class="pn-i">${PT.img[k] ? `<img alt="" src="${PT.img[k]}">` : ''}<span>${D.sw.map(c => `<i style="background:${c}"></i>`).join('')}</span></div><b>${D.name}</b><button class="pc-b ${own ? 'soft2' : ''}" onclick="paintUse('${k}')" ${on || (!own && GAME.money < D.c) ? 'disabled' : ''}>${on ? 'Bu renk' : own ? 'Boya' : fmtN(D.c) + COIN}</button></div>`; }).join('')}</div>`;
        }

        // ============ HAFTALIK KÖY YARIŞI ============
        const RACE_CAT = { is: ['Köy işi bitir', 25], sat: ['Tezgâhta ürün sat', 1], el: ['Elinle hasat et', 1], pis: ['Özel tat pişir', 6], misafir: ['Misafir ağırla, kamyon yükle', 20], hayvan: ['Balık tut, hayvan besle', 6] }, RACE_DAY = ['hepsi', 'sat', 'el', 'is', 'pis', 'hayvan', 'misafir'];
        const RACERS = [['nuri', 'Balıkçı Nuri', .62], ['defne', 'Defne', .34], ['riza', 'Rıza Usta', .88], ['aylin', 'Aylin Öğretmen', .5], ['cemile', 'Cemile Teyze', 1.02], ['', 'Muhtar Kâzım', 1.18], ['', 'Bakkal Fatma', .75], ['', 'Çoban Yusuf', .22], ['', 'Değirmenci Hasan', .42]], RACE_PRIZE = [5, 3.5, 2.5, 1.5, 1.5, 1.5, .8, .8, .8, .8];
        const weekStart = (t = Date.now()) => { const d = new Date(t); d.setHours(0, 0, 0, 0); d.setDate(d.getDate() - (d.getDay() + 6) % 7); return d.getTime(); }, weekEnd = s => { const d = new Date(s); d.setDate(d.getDate() + 7); return d.getTime(); };
        const raceOpen = () => GAME.areaLvl >= 3 && jobsOn(), raceDay = () => RACE_DAY[new Date().getDay()];
        function raceNew(S) { const w = weekStart(), t0 = Date.now(), e = weekEnd(w), f = Math.max(.12, Math.min(1, (e - t0) / 6048e5)); return { w, t0, e, s: 0, S: Math.round(S * f / 10) * 10, got: [], sd: Math.random() * 100 }; }
        function raceInit() { GAME.cups = GAME.cups || 0; }
        function raceHit(c, n = 1) { const R = GAME.race; if (!R || !raceOpen() || !(n > 0)) return; const d = raceDay(); R.s += RACE_CAT[c][1] * n * (d === c || d === 'hepsi' ? 2 : 1); }
        const rivalPts = (R, i, now = Date.now()) => { const p = Math.max(0, Math.min(1, (now - R.t0) / (R.e - R.t0))), q = p + Math.sin(p * 21 + i * 2.3 + R.sd) * .025 * (1 - p) * p * 4; return Math.floor(R.S * RACERS[i][2] * (1 + Math.sin(R.sd * (i + 1)) * .1) * Math.max(0, q)); };
        const raceRows = (R = GAME.race, now) => [['ben', 'Sen', Math.floor(R.s), 1], ...RACERS.map((r, i) => [r[0], r[1], rivalPts(R, i, now)])].sort((a, b) => b[2] - a[2] || (b[3] ? 1 : -1)), raceRank = R => raceRows(R || GAME.race).findIndex(r => r[3]) + 1;
        const raceGoals = R => [.12, .35, .7, 1.1].map(k => Math.max(20, Math.round(R.S * k / 10) * 10)), RACE_GIFT = [['altin', 0], ['sat'], ['altin', 1], ['tesis']];
        function raceTick() {
            if (!raceOpen()) return; if (!GAME.race) { GAME.race = raceNew(12000); saveGame(); } const R = GAME.race;
            if (Date.now() >= R.e) { const L = raceRows(R, R.e), k = L.findIndex(r => r[3]) + 1, s = Math.floor(R.s); GAME.race = raceNew(Math.max(3000, Math.min(60000, s ? s * 1.05 : R.S * .6))); raceTick.r = 0; saveGame(); if (s > 0) raceEnd(k, s, L); return; }
            const r = raceRank(); if (raceTick.r && r < raceTick.r && R.s > 20 && !viewOpen('race')) { const L = raceRows(), p = L[r]; toast(`<b>${r}. sıraya çıktın</b>${p ? p[1] + ' arkanda kaldı' : ''}`); playSystemBeep('high'); } raceTick.r = r; if (viewOpen('race') && !uiPressed) renderRace();
        }
        function raceEnd(k, s, L) {
            const m = Math.round(jobVal(2) * RACE_PRIZE[k - 1] / 10) * 10; if (k === 1) GAME.cups++; addMoney(m); saveGame(); const pod = L.slice(0, 3), face2 = r => r[0] ? `<img alt="" src="${face(r[0])}">` : `<span class="rc-a">${r[1][0]}</span>`;
            whenFree(() => { if (k <= 3) World.confetti(); showModal(k === 1 ? 'Yarışı sen kazandın' : `Haftayı ${k}. bitirdin`, `<div class="rc-e"><div class="rc-p">${[1, 0, 2].map(i => `<div class="p${i} ${pod[i][3] ? 'me' : ''}">${face2(pod[i])}<b>${pod[i][1]}</b><small>${fmtN(pod[i][2])} puan</small><i>${i + 1}</i></div>`).join('')}</div><div class="rk-g">${COIN}<div><small>${fmtN(s)} puan topladın</small><b>+${fmtN(m)} altın</b></div></div>${k === 1 ? `<p>${svgI('trophy')} Altın Kupa kazandın. Süs düğmesinden çiftliğine koyabilirsin.</p>` : '<p>Yeni yarış başladı. Bu hafta kupayı sen al.</p>'}</div>`, [{ text: 'Yeni haftaya başla', bg: '#35a04c' }]); });
        }
        function raceTake(i) { const R = GAME.race, g = raceGoals(R)[i], q = RACE_GIFT[i]; if (R.got.includes(i) || R.s < g) return playSystemBeep('error'); R.got.push(i); if (q[0] === 'altin') { const m = Math.round(jobVal(q[1] ? 2 : 1) / 10) * 10; addMoney(m); toast(`<b>Yarış ödülü</b>+${fmtN(m)} altın`); } else { GAME.buff = Object.assign({}, GAME.buff, { [q[0]]: Math.max(Date.now(), (GAME.buff || {})[q[0]] || 0) + BUFF_MS }); toast(`<b>${BUFFS[q[0]][1]}</b>${BUFFS[q[0]][2]}`); } playSystemBeep('coin'); updateUI(); saveGame(); renderRace(); }
        const raceNote = () => !!GAME.race && raceOpen() && raceGoals(GAME.race).some((g, i) => GAME.race.s >= g && !GAME.race.got.includes(i));
        function renderRace() {
            if (!viewOpen('race')) return; const R = GAME.race; if (!R || !raceOpen()) return setHTML('race-list', '<p class="empty">Köy yarışı çiftlik 3. seviyeye gelince başlar.</p>'); const L = raceRows(), k = L.findIndex(r => r[3]) + 1, G = raceGoals(R), mx = G[3], d = raceDay(), h = Math.floor((R.e - Date.now()) / 36e5), left = h >= 24 ? `${Math.floor(h / 24)} gün ${h % 24} saat` : h ? `${h} saat` : 'Son saat', up = L[k - 2];
            setHTML('race-list', `<div class="rc-t"><div class="rc-k"><b>${k}</b><small>sıra</small></div><div><b>${fmtN(R.s)} puan</b><small>${up ? `${up[1]} ile aranda ${fmtN(up[2] - Math.floor(R.s) + 1)} puan` : 'Liderlik sende, bırakma'}</small></div><em>${left}</em></div>
                <div class="rc-d">${svgI('star')}<span><b>Bugün iki kat puan</b>${d === 'hepsi' ? 'Pazar günü her şey iki kat' : RACE_CAT[d][0]}</span></div>
                <div class="rc-g"><i><s style="width:${Math.min(100, R.s / mx * 100)}%"></s></i>${G.map((g, i) => { const got = R.got.includes(i), ok = R.s >= g; return `<button class="${got ? 'got' : ok ? 'ok' : ''}" style="left:${g / mx * 100}%" onclick="raceTake(${i})" ${ok && !got ? '' : 'disabled'}>${got ? '<svg viewBox="0 0 24 24"><path d="M5 13l5 5 9-11"/></svg>' : RACE_GIFT[i][0] === 'altin' ? COIN : svgI(BUFFS[RACE_GIFT[i][0]][0])}<small>${fmtN(g)}</small></button>`; }).join('')}</div>
                <div class="rc-l">${L.map((r, i) => `<div class="${r[3] ? 'me' : ''}"><i class="n${i}">${i + 1}</i>${r[0] ? `<img alt="" src="${face(r[0])}">` : `<span class="rc-a">${r[1][0]}</span>`}<b>${r[1]}</b><span>${fmtN(r[2])}</span></div>`).join('')}</div>
                <h3>Nasıl puan kazanırsın</h3><div class="rc-h">${Object.keys(RACE_CAT).map(c => `<div class="${d === c || d === 'hepsi' ? 'x2' : ''}"><b>+${RACE_CAT[c][1] * (d === c || d === 'hepsi' ? 2 : 1)}</b><span>${RACE_CAT[c][0]}</span></div>`).join('')}</div><p class="shop-hint">Yarış pazartesi başlar, pazar gecesi biter. Birinciye Altın Kupa verilir.${GAME.cups ? ` Şimdiye kadar ${GAME.cups} kupa aldın.` : ''}</p>`);
        }

        // ============ ÇİLEK YOLU: şehirlere sefer ============
        const CITY = {
            bursa:    { n: 'Bursa', dn: "Bursa'dan", x: 62.6, y: 50.9, lx: 6, ly: 14, c: 1e6, dk: 10, g: { jam: 40 }, s: 'Kestane Şekeri Kutusu', b: 'Tesisler %6 çabuk üretir' },
            izmir:    { n: 'İzmir', dn: "İzmir'den", x: 31.5, y: 90.7, lx: 5, ly: 11, c: 2e6, dk: 15, g: { strawberry_milk: 40 }, s: 'Boyoz Tepsisi', b: 'Tezgâhta her şey %5 pahalı' },
            ankara:   { n: 'Ankara', dn: "Ankara'dan", x: 127.4, y: 56.7, lx: 7, ly: 3, c: 35e5, dk: 20, g: { jam: 40, juice: 40 }, s: 'Tiftik Atkı', b: 'Tarla yardımcıları %15 hızlı' },
            antalya:  { n: 'Antalya', dn: "Antalya'dan", x: 92.3, y: 122.6, lx: 7, ly: 4, c: 6e6, dk: 30, g: { juice: 40, icecream: 20 }, s: 'Portakal Fidanı', b: 'Çilek %8 çabuk büyür' },
            trabzon:  { n: 'Trabzon', dn: "Trabzon'dan", x: 244.5, y: 34.4, lx: -18, ly: 15, c: 9e6, dk: 40, g: { pie: 40 }, s: 'Bakır Kazan', b: 'Mutfak %20 çabuk pişirir' },
            antep:    { n: 'Gaziantep', dn: "Gaziantep'ten", x: 204.9, y: 121.1, lx: -20, ly: -8, c: 13e6, dk: 50, g: { pie: 30, candy: 40 }, s: 'Baklava Tepsisi', b: 'Özel tatlar %15 pahalı' },
            konya:    { n: 'Konya', dn: "Konya'dan", x: 121.4, y: 103.1, lx: 7, ly: 3, c: 18e6, dk: 60, g: { tatli: 20, icecream: 30 }, s: 'Çini Tabak', b: 'Kazandığın XP %10 artar' },
            istanbul: { n: 'İstanbul', dn: "İstanbul'dan", x: 61.6, y: 30.8, lx: 7, ly: -3, c: 25e6, dk: 90, g: { dturta: 12, tatli: 20, candy: 40 }, s: 'Lale Vazosu', b: 'Tezgâhta her şey %10 pahalı' }
        }, CIDS = Object.keys(CITY), YOL_SVG = 'M11.1 40.5L16.2 16.9L27.4 9.7L44.5 10.1L47 20.3L62.4 27.7L83.8 28.6L102.6 24.1L118 14.6L136.8 9.7L165 7.9L169.3 17.3L186.4 25.4L201.8 30.4L222.3 33.8L244.5 32.2L259.9 29.9L275.3 20.9L292.4 22.5L308.7 29.3L312.9 51.8L330.9 61.9L323.2 91.1L329.2 112.5L321.5 119.9L290.7 119.9L266.8 120.8L232.6 129.4L206.9 129.8L193.2 127.1L190.7 140.6L183.8 148.5L177.8 138.4L183.8 125.3L173.6 132.1L157.3 127.1L145.4 140.6L126.5 144L112.9 133.4L90.6 125.3L86.4 138.8L65 137.9L47.9 129.8L33.3 122.6L30.8 106.9L17.1 93.4L25.7 82.1L22.2 70.9L12 66.4L13.7 54L32.5 45.7L58.1 46.1L68.4 38L54.7 32.6L35.9 33.8L23.1 45.7z', SF = { id: '' };
        const seferOn = k => !!GAME.sefer && !!GAME.sefer.done[k], seferAll = () => CIDS.every(seferOn), seferOpen = () => GAME.areaLvl >= 8, HOME = [185, 74], unAdd = () => .05 * (GAME.sefer ? GAME.sefer.un : 0);
        const seferCost = k => seferOn(k) ? Math.round(2e7 * Math.pow(1.12, GAME.sefer.un) / 1e6) * 1e6 : CITY[k].c, seferNext = () => CIDS.find(k => !seferOn(k)) || CIDS[GAME.sefer.un % CIDS.length];
        function seferInit() { GAME.sefer = Object.assign({ done: {}, on: null, un: 0, tot: 0, pin: '', ld: {} }, GAME.sefer); }
        const seferReady = () => GAME.sefer.on && Date.now() >= GAME.sefer.on.e;
        function seferPick(k) { SF.id = k; playSystemBeep('click'); renderSefer(); }
        const ldOf = (k, q) => (GAME.sefer.ld[k] || {})[q] || 0, ldLeft = (k, q) => CITY[k].g[q] - ldOf(k, q);
        // mallar parça parça yüklenir; kalanı tezgâh kendiliğinden ayırır
        function seferLoad(el) { const S = GAME.sefer, k = SF.id, C = CITY[k]; let t = 0; for (const q in C.g) { const n = Math.min(ldLeft(k, q), GAME.inventory[q] || 0); if (n > 0) { GAME.inventory[q] -= n; (S.ld[k] = S.ld[k] || {})[q] = ldOf(k, q) + n; t += n; } } S.pin = k; if (!t) return playSystemBeep('error'); playSystemBeep('plop'); floatAt(el, `${fmtN(t)} mal yüklendi`); updateUI(); saveGame(); renderSefer(); }
        function seferGo() { const S = GAME.sefer, C = CITY[SF.id], c = seferCost(SF.id); if (S.on || GAME.money < c || Object.keys(C.g).some(q => ldLeft(SF.id, q) > 0)) return playSystemBeep('error'); addMoney(-c); delete S.ld[SF.id]; const ms = C.dk * 60000; S.on = { k: SF.id, ms, e: Date.now() + ms }; S.pin = ''; playSystemBeep('high'); toast(`<b>Kervan ${C.n} yolunda</b>${C.dk} dakika sonra döner, sen yokken de yol alır`); updateUI(); saveGame(); renderSefer(); }
        function seferTake() {
            const S = GAME.sefer; if (!seferReady()) return playSystemBeep('error'); const k = S.on.k, C = CITY[k], ilk = !S.done[k]; S.on = null; S.tot++; S.done[k] = (S.done[k] || 0) + 1; if (!ilk) S.un++; const x = Math.round(jobVal(2) * .05 + 4000); addXP(x); World.confetti(); playSystemBeep('high'); SF.id = ''; saveGame(); updateUI();
            showModal(ilk ? `${C.n} seferi tamam` : 'Ünün büyüdü', `<div class="sf-m">${svgI(ilk ? 'chest' : 'crown')}<b>${ilk ? C.s : `Ün ${S.un}`}</b><p>${ilk ? C.b : `Tezgâhta her şey kalıcı olarak toplam %${S.un * 5} daha pahalı`}</p><small>+${fmtN(x)} XP</small></div>${ilk && seferAll() ? '<p>Bütün şehirler senin çileğini tanıyor. Artık her sefer ününü bir artırır.</p>' : ''}`, [{ text: 'Devam et', bg: '#35a04c', fn: () => renderSefer() }]);
        }
        function renderSefer() {
            if (!viewOpen('sefer')) return; if (!seferOpen()) return setHTML('sefer-list', `<div class="sf-l">${svgI('truck')}<b>Çilek Yolu</b><p>Çiftlik 8. seviyeye gelince kervanın yola çıkar. Sekiz şehre çileğini taşır, her birinden kalıcı bir kazanç getirirsin.</p></div>`);
            const S = GAME.sefer, all = seferAll(); if (!CITY[SF.id]) SF.id = S.on ? S.on.k : seferNext(); const k = SF.id, C = CITY[k], idx = CIDS.indexOf(k), lock = !all && !seferOn(k) && idx > CIDS.indexOf(seferNext()), again = seferOn(k) && !all, c = seferCost(k), full = Object.keys(C.g).every(q => ldLeft(k, q) <= 0), ok = GAME.money >= c && full, can = Object.keys(C.g).some(q => ldLeft(k, q) > 0 && GAME.inventory[q] > 0), on = S.on, rd = seferReady();
            const map = `<svg class="sf-map" viewBox="0 0 342 158"><path class="ld" d="${YOL_SVG}"/>${on ? `<path class="rt" d="M${HOME}L${CITY[on.k].x} ${CITY[on.k].y}"/>` : ''}${CIDS.map((q, i) => { const T = CITY[q], d = seferOn(q), lk = !all && !d && i > CIDS.indexOf(seferNext()); return `<g class="ct ${d ? 'ok' : lk ? 'lk' : 'nw'} ${q === k ? 'sel' : ''}" transform="translate(${T.x} ${T.y})" onclick="seferPick('${q}')"><circle r="15" fill="transparent"/><circle class="d" r="${q === k ? 6.5 : 5}"/><text x="${T.lx}" y="${T.ly}">${T.n}</text></g>`; }).join('')}<g class="ct" transform="translate(${HOME})"><circle r="6" fill="#e5383f" stroke="#fff" stroke-width="2"/><text x="9" y="4">Çiftliğin</text></g>${on ? '<g id="sf-c"><circle r="6.500" fill="#5b2a86" stroke="#fff" stroke-width="2"/></g>' : ''}</svg>`;
            const top = on ? `<div class="sf-r ${rd ? 'ok' : ''}">${svgI('truck')}<div><b>${rd ? `Kervan ${CITY[on.k].dn} döndü` : `Kervan ${CITY[on.k].n} yolunda`}</b><small id="sf-t"></small></div>${rd ? '<button class="pc-b" onclick="seferTake()">Karşıla</button>' : ''}</div>` : '';
            setHTML('sefer-list', `${map}${top}<div class="sf-k"><div class="sf-h"><div><b>${C.n}</b><small>${C.dk} dakika sürer</small></div><span class="${seferOn(k) ? 'ok' : ''}">${seferOn(k) ? 'Gidildi' : lock ? 'Sırada' : 'Yeni'}</span></div><div class="sf-g">${svgI(all ? 'crown' : 'chest')}<div><b>${all ? `Ün ${S.un + 1}` : C.s}</b><small>${all ? 'Tezgâhta her şey %5 daha pahalı olur, hep böyle kalır' : C.b}</small></div></div>${again ? '<p class="ds-m">Bu şehrin hediyesi sende. Sıradaki şehri seç.</p>' : lock ? `<p class="ds-m">Önce ${CITY[seferNext()].n} seferini tamamla</p>` : `<div class="ds-g">${Object.keys(C.g).map(q => `<span class="${ldLeft(k, q) <= 0 ? 'y' : ''}">${ITEMS_INFO[q].icon}${ldOf(k, q)}/${C.g[q]}</span>`).join('')}</div><div class="ds-f">${full ? '' : `<button class="pc-b ${can ? '' : 'soft2'}" onclick="seferLoad(this)" ${can ? '' : 'disabled'}>${can ? 'Elindekini yükle' : 'Elinde yok'}</button>`}<button class="pc-b" onclick="seferGo()" ${ok && !on ? '' : 'disabled'}>${on ? 'Kervan yolda' : `Yola çık ${fmtN(c)}${COIN}`}</button></div>${full ? '' : '<p class="ds-m">Parça parça yükleyebilirsin</p>'}`}</div>
                <h3>Şehirlerden gelenler</h3><div class="sf-s">${CIDS.map(q => `<div class="${seferOn(q) ? 'ok' : ''}">${svgI(seferOn(q) ? 'chest' : 'lock')}<span><b>${seferOn(q) ? CITY[q].s : CITY[q].n}</b><small>${CITY[q].b}</small></span></div>`).join('')}</div>`); seferTick();
        }
        function seferTick() { if (!GAME.sefer) return; const on = GAME.sefer.on, rd = seferReady(); if (seferTick.r === false && rd) { playSystemBeep('high'); if (!viewOpen('sefer')) toast('<b>Kervan döndü</b>Sefer düğmesinden karşıla'); seferTick.r = true; return renderSefer(); } seferTick.r = !!rd; if (!on || !viewOpen('sefer')) return; const p = Math.min(1, 1 - (on.e - Date.now()) / on.ms), q = p < .5 ? p * 2 : 2 - p * 2, C = CITY[on.k], c = document.getElementById('sf-c'), t = document.getElementById('sf-t'); if (c) c.setAttribute('transform', `translate(${HOME[0] + (C.x - HOME[0]) * q} ${HOME[1] + (C.y - HOME[1]) * q})`); if (t) t.textContent = rd ? 'Hediyeler seni bekliyor' : `${p < .5 ? 'Gidiyor' : 'Dönüyor'}, ${durT(Math.max(0, on.e - Date.now()))} kaldı`; }

        // ============ USTA MUTFAĞI: iki ürünü birleştirip özel tatlar pişirme ============
        const DISH = {
            tatli:   { name: 'Reçelli Tatlı', ing: { jam: 2, strawberry_milk: 2 }, sn: 60, learn: 0 },
            serbet:  { name: 'Dağ Şerbeti', ing: { juice: 3, dag: 3 }, sn: 90, learn: 80000, m: 1.7 },
            dturta:  { name: 'Dondurmalı Turta', ing: { pie: 2, icecream: 1 }, sn: 150, learn: 600000 },
            kadeh:   { name: 'Şekerli Kadeh', ing: { icecream: 2, candy: 3 }, sn: 180, learn: 1500000 },
            bpasta:  { name: 'Beyaz Pasta', ing: { pie: 2, beyaz: 4, strawberry_milk: 3 }, sn: 210, learn: 3000000, m: 2.6 },
            hpasta:  { name: 'Hanedan Pastası', ing: { pie: 3, icecream: 3, candy: 4, altin: 1 }, sn: 300, learn: 8000000, m: 1.4 },
            mtart:   { name: 'Mercan Tartı', ing: { pie: 2, mercan: 4 }, sn: 160, learn: 1200000, m: 1.7 },
            gkadeh:  { name: 'Gece Kadehi', ing: { icecream: 2, gece: 4 }, sn: 220, learn: 5000000, m: 1.5 }
        }, DISH_IC = { tatli: 'dtatli', serbet: 'dserbet', dturta: 'dturta', kadeh: 'dkadeh', bpasta: 'dbeyaz', hpasta: 'dhanedan', mtart: 'dmtart', gkadeh: 'dgkadeh' }, POT_COST = [0, 400000, 4000000], USTA_MAX = 5, CK = { g: null, raf: 0 };
        for (const k in DISH) ITEMS_INFO[k] = { icon: `<svg class=ic><use href=#i-${DISH_IC[k]}></use></svg>`, name: DISH[k].name };
        const dishLv = k => GAME.chef && GAME.chef.lv[k] || 1, dishMs = k => DISH[k].sn * 1000 * (seferOn('trabzon') ? .8 : 1) * Math.pow(.92, dishLv(k) - 1), ustaCost = k => Math.max(40000, DISH[k].learn * .6) * Math.pow(2, dishLv(k) - 1), ustaNeed = k => dishLv(k) * 4;
        const dishMiss = k => Object.keys(DISH[k].ing).filter(q => (GAME.inventory[q] || 0) < DISH[k].ing[q]);
        // tarifin istediği ürünü daha üretemiyorsan önce onu kurman gerekir
        const dishLock = k => { for (const q in DISH[k].ing) { if (KINDS[q]) { if (!kindOpen(q)) return KINDS[q].name; } else { const b = BUILDINGS_DB.find(b => b.product === q); if (!GAME.producers[b.id]) return b.name; } } return ''; };
        function chefInit() { GAME.chef = Object.assign({ p: [], pots: 1, known: { tatli: 1 }, lv: {}, made: {}, tot: 0, tam: 0 }, GAME.chef); for (const k in DISH) GAME.inventory[k] = GAME.inventory[k] || 0; }
        function openChef() { CK.g = null; World.focus = null; switchView('chef'); }
        const potReady = p => p && Date.now() >= p.end, chefReady = () => GAME.chef.p.filter(potReady).reduce((a, p) => a + p.n, 0);
        function cookAsk(k) {
            const C = GAME.chef; if (!C.known[k] || dishMiss(k).length) return playSystemBeep('error'); if (C.p.length >= C.pots) { playSystemBeep('error'); return toast('<b>Ocak boş değil</b>Pişenin bitmesini bekle ya da yeni ocak al'); }
            const i = Object.keys(DISH).indexOf(k); CK.g = { k, z: .22 + Math.random() * .56, w: .075, v: 1.55 + i * .16, t0: performance.now(), x: 0 }; playSystemBeep('click'); renderChef(); document.getElementById('sheet-body').scrollTop = 0; cancelAnimationFrame(CK.raf); const f = () => { const g = CK.g, n = document.getElementById('kv-n'); if (!g || g.done || !viewOpen('chef')) return; g.x = .5 - .5 * Math.cos((performance.now() - g.t0) / 1000 * g.v); if (n) n.style.left = g.x * 100 + '%'; CK.raf = requestAnimationFrame(f); }; f();
        }
        function cookStop() {
            const g = CK.g; if (!g || g.done) return; const C = GAME.chef, D = DISH[g.k]; if (dishMiss(g.k).length || C.p.length >= C.pots) { CK.g = null; return renderChef(); } const d = Math.abs(g.x - g.z), r = d <= g.w ? 2 : d <= g.w * 2.6 ? 1 : 0; g.done = 1; g.r = r;
            for (const q in D.ing) GAME.inventory[q] -= D.ing[q]; const ms = dishMs(g.k) * (r ? 1 : 1.4); C.p.push({ r: g.k, ms, end: Date.now() + ms, n: r === 2 ? 3 : 2, q: r }); if (r === 2) { C.tam++; jobHit('tam'); } playSystemBeep(r ? 'high' : 'normal'); haptic(r === 2 ? 'success' : 'click'); updateUI(); saveGame(); renderChef(); setTimeout(() => { CK.g = null; renderChef(); }, 1500);
        }
        function cookBack() { CK.g = null; playSystemBeep('click'); renderChef(); }
        function potTake(i, el) { const C = GAME.chef, p = C.p[i]; if (!potReady(p)) return; C.p.splice(i, 1); GAME.inventory[p.r] = (GAME.inventory[p.r] || 0) + p.n; C.made[p.r] = (C.made[p.r] || 0) + 1; C.tot += p.n; const v = itemValue(p.r) * p.n; addXP(Math.ceil(v * .01 + Math.sqrt(v))); jobHit('pis', p.n); raceHit('pis', p.n); trackQuest('produce', p.n); playSystemBeep('coin'); floatAt(el, `+${p.n} ${DISH[p.r].name}`); World.bump(chefId()); updateUI(); saveGame(); renderChef(); }
        function chefTakeAll(el) { for (let i = GAME.chef.p.length - 1; i >= 0; i--) potTake(i, el); }
        const chefId = () => { const it = GAME.items.find(q => q.t === 'mutfak'); return it ? 'it:' + it.id : ''; };
        function learnDish(k) { const c = DISH[k].learn; if (GAME.chef.known[k] || dishLock(k) || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.chef.known[k] = 1; playSystemBeep('high'); toast(`<b>${DISH[k].name}</b>Tarifi artık biliyorsun`); updateUI(); saveGame(); renderChef(); }
        function ustaUp(k) { const c = ustaCost(k); if (dishLv(k) >= USTA_MAX || (GAME.chef.made[k] || 0) < ustaNeed(k) || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.chef.lv[k] = dishLv(k) + 1; playSystemBeep('high'); toast(`<b>${DISH[k].name}: ustalık ${dishLv(k)}</b>%15 daha pahalı satılır, daha çabuk pişer`); updateUI(); saveGame(); renderChef(); }
        function potBuy() { const C = GAME.chef, c = POT_COST[C.pots]; if (C.pots > 1 && GAME.areaLvl < 9) { playSystemBeep('error'); return toast('<b>Üçüncü ocak</b>Çiftlik seviye 9 olunca açılır'); } if (!c || GAME.money < c) return playSystemBeep('error'); addMoney(-c); C.pots++; playSystemBeep('high'); toast('<b>Yeni ocak kuruldu</b>Aynı anda bir tarif daha pişer'); updateUI(); saveGame(); renderChef(); }
        function renderChef() {
            if (!viewOpen('chef')) return; const C = GAME.chef, g = CK.g, stars = k => `<div class="ds-s">${Array.from({ length: USTA_MAX }, (_, i) => `<svg viewBox="0 0 24 24" class="${i < dishLv(k) ? 'on' : ''}"><path d="M12 2l3 6.500 7 .800-5.200 4.800 1.500 7-6.300-3.600L5.700 21l1.500-7L2 9.300l7-.800z"/></svg>`).join('')}</div>`;
            const pots = Array.from({ length: 3 }, (_, i) => { const p = C.p[i]; if (i >= C.pots) return i === C.pots ? `<div class="pt lock">${svgI('lock')}<b>Yeni ocak</b><button class="pc-b" onclick="potBuy()" ${GAME.money >= POT_COST[i] ? '' : 'disabled'}>${fmtN(POT_COST[i])}${COIN}</button></div>` : ''; if (!p) return `<div class="pt"><div class="pt-r"><svg viewBox="0 0 80 80"><circle cx="40" cy="40" r="35"/></svg>${svgI('chef')}</div><b>Boş ocak</b><small>Aşağıdan tarif seç</small></div>`; const ok = potReady(p); return `<div class="pt ${ok ? 'ok' : 'on'}"><div class="pt-r"><svg viewBox="0 0 80 80"><circle cx="40" cy="40" r="35"/><circle class="v" id="pv${i}" cx="40" cy="40" r="35" pathLength="100"/></svg>${ITEMS_INFO[p.r].icon}<u>x${p.n}</u></div>${ok ? `<button class="pc-b" onclick="potTake(${i},this)">Al</button>` : `<b id="pt${i}"></b><small>${p.q === 2 ? 'Tam kıvamında' : p.q ? 'Kıvamı güzel' : 'Ağır pişiyor'}</small>`}</div>`; }).join('');
            const game = g ? `<div class="kv ${g.done ? 'r' + g.r : ''}"><div class="kv-h">${ITEMS_INFO[g.k].icon}<div><b>${g.done ? ['Kıvam kaçtı', 'Güzel oldu', 'Tam kıvamında!'][g.r] : 'Kıvamını tuttur'}</b><small>${g.done ? ['2 porsiyon, biraz geç pişecek', '2 porsiyon ocakta', '3 porsiyon ocakta'][g.r] : 'İbre yeşildeyken dokun, 1 porsiyon fazla çıkar'}</small></div></div><div class="kv-b"><i style="left:${(g.z - g.w * 2.6) * 100}%;width:${g.w * 520}%"></i><i class="g" style="left:${(g.z - g.w) * 100}%;width:${g.w * 200}%"></i><s id="kv-n" style="left:${g.done ? g.x * 100 : 0}%"></s></div>${g.done ? '' : `<div class="kv-f"><button class="pc-b soft2" onclick="cookBack()">Vazgeç</button><button class="pc-b kv-go" onpointerdown="cookStop()">Şimdi!</button></div>`}</div>` : '';
            const list = Object.keys(DISH).map(k => { const D = DISH[k], kn = C.known[k], lk = dishLock(k), miss = dishMiss(k), md = C.made[k] || 0, L = dishLv(k), c = ustaCost(k), nd = ustaNeed(k), chips = Object.keys(D.ing).map(q => `<span class="${(GAME.inventory[q] || 0) >= D.ing[q] ? 'y' : kn ? 'n' : ''}">${ITEMS_INFO[q].icon}${kn ? `${fmtN(Math.min(999, GAME.inventory[q] || 0))}/` : ''}${D.ing[q]}</span>`).join('');
                return `<article class="ds ${kn ? '' : 'un'}"><div class="ds-i">${ITEMS_INFO[k].icon}${GAME.inventory[k] ? `<u>${fmtN(GAME.inventory[k])}</u>` : ''}</div><div class="ds-t"><b>${D.name}</b>${kn ? stars(k) : ''}<small>Tanesi <b>${fmtN(unitPrice(k, 1, false))}</b>${COIN} ${durT(dishMs(k))}</small></div><div class="ds-g">${chips}</div><div class="ds-f">${kn ? `<button class="pc-b" onclick="cookAsk('${k}')" ${miss.length || C.p.length >= C.pots || g ? 'disabled' : ''}>${miss.length ? 'Malzeme eksik' : C.p.length >= C.pots ? 'Ocak dolu' : 'Pişir'}</button>${L >= USTA_MAX ? '<span class="ds-m">En usta sensin</span>' : md < nd ? `<span class="ds-m">Ustalık için ${md}/${nd} kez pişir</span>` : `<button class="pc-b gold" onclick="ustaUp('${k}')" ${GAME.money >= c ? '' : 'disabled'}>Ustalaş ${fmtN(c)}${COIN}</button>`}` : lk ? `<span class="ds-m">${svgI('lock')}Önce gereken: ${lk}</span>` : `<button class="pc-b gold" onclick="learnDish('${k}')" ${GAME.money >= D.learn ? '' : 'disabled'}>Tarifi öğren ${fmtN(D.learn)}${COIN}</button>`}</div></article>`; }).join('');
            setHTML('chef-list', `<div class="pts">${pots}</div>${game}<h3>Tarif defteri</h3>${list}<p class="shop-hint">Pişirdiklerini tezgâhında satarsın. Köylü özel tatları çok sever, hem pahalı hem çabuk gider.</p>`); chefTick();
        }
        function chefTick() { if (!GAME.chef) return; const now = Date.now(), n = GAME.chef.p.filter(potReady).length; const was = chefTick.n; chefTick.n = n; if (was !== undefined && n > was) { playSystemBeep('high'); if (!viewOpen('chef')) toast('<b>Mutfakta yemek hazır</b>Ocaktan alıp tezgâha koy'); if (!CK.g || CK.g.done) return renderChef(); } if (!viewOpen('chef')) return; GAME.chef.p.forEach((p, i) => { const v = document.getElementById('pv' + i), t = document.getElementById('pt' + i); if (v) v.style.strokeDashoffset = 100 - Math.min(1, 1 - (p.end - now) / p.ms) * 100; if (t) t.textContent = durT(Math.max(0, p.end - now)); }); }

        // ============ TEZGÂH: raflara ürün konur, köylüler sen yokken de alır ============
        // GAME.stall: s raflar {k ürün, n adet, p fiyat 0-2, a birikmiş süre}, cash, xp, auto tezgâhtar, hot rağbet
        const PRICE = [['Ucuz', .8, 1.3], ['Normal', 1, 1], ['Pahalı', 1.3, .7]], STALL_MAX = 10, SHELF_LV = [1, 1, 3, 5, 7, 10], AUTO_COST = 5000, HOT_MS = 12 * 60000, SV = { pick: -1 };
        const stallLv = () => GAME.till.l, shelfCount = () => SHELF_LV.filter(l => GAME.areaLvl >= l).length + getSkillLevel('order_slot'), smallK = k => k === 'strawberry';
        const shelfCap = (k, l = stallLv()) => Math.round((25 + 9 * (l - 1)) * (smallK(k) ? 1.6 : 1)), hotBonus = () => 1.4 + .05 * getSkillLevel('refresh_orders');
        function sellable() { return ['strawberry', ...Object.keys(KINDS), ...BUILDINGS_DB.filter(b => GAME.producers[b.id]).map(b => b.product), ...Object.keys(DISH)].filter(k => !KINDS[k] && !DISH[k] || GAME.inventory[k] > 0 || GAME.stall.s.some(s => s.k === k)); }
        function hotNow() { const S = GAME.stall, i = Math.floor(Date.now() / HOT_MS); if (!S.hot || S.hot.i !== i) { const pool = ['strawberry', ...BUILDINGS_DB.filter(b => GAME.producers[b.id]).map(b => b.product), ...(countItem('mutfak') ? Object.keys(DISH).filter(k => GAME.chef.known[k]).slice(-3) : [])], old = S.hot && S.hot.k, L = pool.length > 1 ? pool.filter(k => k !== old) : pool; S.hot = { i, k: S.nextHot && pool.includes(S.nextHot) ? S.nextHot : L[Math.floor(Math.random() * L.length)] }; S.nextHot = 0; if (old && viewOpen('orders')) toast(`<b>Rağbet değişti</b>Köylü şimdi ${ITEMS_INFO[S.hot.k].name} arıyor`); } return S.hot.k; }
        const hotLeft = () => HOT_MS - Date.now() % HOT_MS;
        function unitPrice(k, p = 1, hot = hotNow() === k) { return Math.max(1, Math.round(itemValue(k) * 1.08 * (1 + RANKS_DB[GAME.rank].bonus + .01 * getSkillLevel('sell_boost') + (seferOn('izmir') ? .05 : 0) + (seferOn('istanbul') ? .1 : 0) + unAdd() + lvBonus(k) + beautyBonus() + (perkOn('cemile') && (k === 'jam' || k === 'pie') ? .05 : 0)) * seasonPay(k) * PRICE[p][1] * (hot ? hotBonus() : 1))); }
        const slowV = k => { const v = itemValue(k) / marketBase(), r = VALUE_MULT[DISH[k] ? 'tatli' : 'jam'] || v; return Math.pow(v, .8) * Math.pow(r, .2); }, lvBonus = k => { const b = BUILDINGS_DB.find(q => q.product === k), d = b && GAME.producers[b.id]; return d ? .03 * (d.level - 1) : 0; }; // pahalı mal rafta daha çok kazandırır, tesis seviyesi ürünü değerlendirir
        const unitMs = (k, p = 1, hot = hotNow() === k) => (smallK(k) ? 6500 : (DISH[k] ? 195 : 780) * slowV(k)) / (hot ? Math.max(1, PRICE[p][2]) : PRICE[p][2]) / (hot ? 1.8 : 1) / (getSkillLevel('crowd') ? 1.25 : 1) / (GAME.guide < G_JOBS ? 4 : 1) / (buffOn('sat') && !offlineRun.on ? 2 : 1) / (1 + .08 * (stallLv() - 1)), unitXp = (k, u) => u * .015 + Math.sqrt(u) * (smallK(k) ? .5 : .7), keepOf = k => { // tezgâhtar üretime, yükseltmeye, işlere ve sıradaki tesise yetecek kadarını ayırır
            let n = (smallK(k) ? 40 : DISH[k] ? 0 : 6) + needOf(k); if (countItem('mutfak')) for (const d in DISH) if (GAME.chef.known[d] && DISH[d].ing[k]) n += DISH[d].ing[k]; for (const b of BUILDINGS_DB) { const d = GAME.producers[b.id]; if (!d) continue; if (b.baseRecipe[k]) n += getRecipeCost(b.id, k) * 3; if (d.level < 10) { if (b.upgrade.item === k) n += upDisc(b.upgrade.itemAmt * d.level); if (b.upgrade.raw === k) n += upDisc(b.upgrade.rawAmt * d.level); } } return n;
        };
        function stallRun(ms, live) { // geçen süredeki satışlar
            const S = GAME.stall; let gold = 0, cnt = 0; S.t = Date.now();
            S.s.slice(0, shelfCount()).forEach((s, i) => {
                if (!s.k) return; const cap = shelfCap(s.k), inv = () => Math.max(0, (GAME.inventory[s.k] || 0) - keepOf(s.k)); const tgt = Math.min(cap, s.m || wantOf(s)), half = () => Math.min(inv(), Math.floor((GAME.inventory[s.k] || 0) / 2)); if (live && S.auto && !S.rest && !s.off && s.n < tgt * .5 && half() > 0) { const q = Math.min(tgt - s.n, half()); s.n += q; GAME.inventory[s.k] -= q; updateUI(); }
                const hot = live ? hotNow() === s.k : false, iv = unitMs(s.k, s.p, hot), extra = !live && S.auto && !S.rest && !s.off ? half() : 0, have = s.n + extra; if (have <= 0) { s.a = 0; return; } s.a = (s.a || 0) + ms; const q = Math.min(have, Math.floor(s.a / iv)); if (q <= 0) return; s.a = q >= have ? 0 : s.a - q * iv; const fromShelf = Math.min(s.n, q); s.n -= fromShelf; if (q > fromShelf) GAME.inventory[s.k] -= q - fromShelf;
                if (!live && extra) { const r = Math.max(0, Math.min(tgt - s.n, half())); s.n += r; GAME.inventory[s.k] -= r; } const u = unitPrice(s.k, s.p, hot); S.cash += u * q; S.xp += unitXp(s.k, u) * q; gold += u * q; cnt += q; if (live) { if (hot) jobHit('rag', q); if (s.p === 2) jobHit('pah', q); } if (s.n <= 0 && fromShelf > 0) jobHit('bos'); raceHit('sat', smallK(s.k) ? q * .5 : q); const w = 1; GAME.stats.sold = (GAME.stats.sold || 0) + q * w; S.w = (S.w || 0) + q * w; if (live) World.sale(i, u * q);
            }); if (S.w >= 1) { const f = Math.floor(S.w); S.w -= f; trackQuest('sell_order', f); } return [gold, cnt];
        }
        function stallTick() { const S = GAME.stall, d = Date.now() - S.t; if (inTutorialG()) { S.t = Date.now(); return; } if (d > 45000) return; for (const s of S.s) if (s.k && s.n > 0) { const q = Math.min(s.n, Math.ceil(needOf(s.k) - (GAME.inventory[s.k] || 0))); if (q > 0) { s.n -= q; GAME.inventory[s.k] += q; toast(`<b>${fmtN(q)} ${ITEMS_INFO[s.k].name} raftan alındı</b>Bekleyen iş için ayrıldı`); updateUI(); } } stallRun(d, true); if (viewOpen('orders')) paintStall(); }
        // köylünün yakında alacağı kadar: çilekte 3, diğerlerinde 10 dakikalık satış; rafın en çok %70'i
        const wantOf = s => Math.max(1, Math.min(Math.ceil(shelfCap(s.k) * .7), Math.ceil(perMin(s) * (smallK(s.k) ? 3 : 10)))), roomOf = s => Math.max(0, Math.min(shelfCap(s.k) - s.n, freeOf(s.k)));
        const askOf = s => Math.max(0, Math.min(roomOf(s), wantOf(s) - s.n)), pickOf = s => { const r = roomOf(s); return r <= 0 ? 0 : Math.max(1, Math.min(r, s.q || askOf(s) || 1)); };
        function shelfQty(i, d) { const s = GAME.stall.s[i], r = roomOf(s), k = r > 40 ? 5 : 1; let q = pickOf(s); q = d === 'ist' ? askOf(s) : d === 'hep' ? r : k > 1 ? (d > 0 ? Math.floor(q / k) + 1 : Math.ceil(q / k) - 1) * k : q + d; s.q = Math.max(1, Math.min(r, q)); playSystemBeep('click'); renderStall(); }
        function shelfFill(i, n) { const s = GAME.stall.s[i]; if (!s || !s.k) return; const q = Math.min(roomOf(s), n || pickOf(s)); if (q <= 0) return playSystemBeep('error'); s.off = 0; s.n += q; s.m = s.n; s.q = 0; GAME.inventory[s.k] -= q; playSystemBeep('plop'); updateUI(); saveGame(); renderStall(); }
        function fillAll() { let t = 0; GAME.stall.s.slice(0, shelfCount()).forEach(s => { if (!s.k) return; const q = askOf(s); if (q > 0) { s.off = 0; s.n += q; s.m = s.n; s.q = 0; GAME.inventory[s.k] -= q; t += q; } }); playSystemBeep(t ? 'plop' : 'error'); if (t) toast(`<b>${fmtN(t)} ürün rafta</b>Köylünün istediği kadar kondu`); updateUI(); saveGame(); renderStall(); }
        function shelfPrice(i, p) { GAME.stall.s[i].p = p; GAME.stall.s[i].a = 0; playSystemBeep('click'); saveGame(); renderStall(); }
        function shelfPick(i) { SV.pick = SV.pick === i ? -1 : i; playSystemBeep('click'); renderStall(); if (SV.pick >= 0) document.getElementById('sheet-body').scrollTop = 0; }
        function shelfSet(k) { const s = GAME.stall.s[SV.pick]; if (!s) return; if (s.k && s.n) GAME.inventory[s.k] = (GAME.inventory[s.k] || 0) + s.n; Object.assign(s, { k, n: 0, a: 0, off: 0, q: 0, m: 0 }); SV.pick = -1; playSystemBeep('click'); updateUI(); saveGame(); renderStall(); }
        function hireSeller() { const S = GAME.stall; if (S.auto) { S.rest = !S.rest; playSystemBeep('click'); } else { if (GAME.money < AUTO_COST || GAME.areaLvl < 3) return playSystemBeep('error'); addMoney(-AUTO_COST); S.auto = 1; playSystemBeep('high'); toast('<b>Tezgâhtar işe başladı</b>Boşalan rafları çantandan doldurur'); } saveGame(); renderStall(); }
        const stallView = () => GAME.stall.s.slice(0, shelfCount()).filter(s => s.k && s.n > 0).map(s => ({ type: s.k, amount: s.n, ok: hotNow() === s.k })), stallSub = () => { const L = stallView(); return L.length ? `${fmtN(L.reduce((a, s) => a + s.amount, 0))} ürün satışta` : 'Tezgâh boş'; };
        const stallNote = () => tillOn() && !stallView().length && GAME.stall.s.slice(0, shelfCount()).some(s => s.k ? s.n < 1 && freeOf(s.k) > 0 : sellable().some(k => freeOf(k) > 5 && !GAME.stall.s.some(q => q.k === k)));
        const perMin = s => 60000 / unitMs(s.k, s.p), cutT = m => m >= 60 ? `${Math.floor(m / 60)} sa ${Math.round(m % 60)} dk` : m >= 1 ? `${Math.round(m)} dk` : `${Math.max(1, Math.round(m * 60))} sn`;
        function renderStall() {
            if (!viewOpen('orders')) return; const S = GAME.stall, n = shelfCount(), hot = hotNow(), l = stallLv(), mx = l >= STALL_MAX, c = tillCost(), P = ITEMS_INFO[hot]; while (S.s.length < n) S.s.push({ k: '', n: 0, p: 1, a: 0 });
            const pick = SV.pick >= 0 ? `<div class="sp"><div class="sp-h"><b>Rafa ne koyalım?</b><button onclick="shelfPick(${SV.pick})">Vazgeç</button></div><div class="sp-g">${sellable().map(k => { const used = S.s.some((s, i) => s.k === k && i !== SV.pick), h = GAME.inventory[k] || 0; return `<button onclick="shelfSet('${k}')" ${used ? 'disabled' : ''}>${ITEMS_INFO[k].icon}${k === hot ? '<em>Rağbette</em>' : ''}<b>${ITEMS_INFO[k].name}</b><small>${used ? 'Başka rafta' : `Elinde ${fmtN(h)}`}</small><span>${fmtN(unitPrice(k))}${COIN}</span></button>`; }).join('')}</div>${S.s[SV.pick].k ? `<button class="sp-x" onclick="shelfSet('')">Rafı boşalt</button>` : ''}</div>` : '';
            const sh = S.s.slice(0, n).map((s, i) => { if (!s.k) return `<button class="sf empty" onclick="shelfPick(${i})"><i>+</i><b>Boş raf</b><small>Dokun, ürün seç</small></button>`; const Q = ITEMS_INFO[s.k], cap = shelfCap(s.k), room = roomOf(s), ask = askOf(s), q = pickOf(s), nd = Math.min(needOf(s.k), GAME.inventory[s.k] || 0), u = unitPrice(s.k, s.p); return `<div class="sf ${s.k === hot ? 'hot' : ''} ${s.n ? '' : 'out'}"><button class="sf-i" onclick="shelfPick(${i})" aria-label="Ürünü değiştir">${Q.icon.repeat(Math.max(1, Math.min(3, Math.ceil(s.n / cap * 3))))}${s.k === hot ? '<em>Rağbette</em>' : ''}<u>${svgI('refresh')}</u></button><b>${Q.name}</b><div class="sf-n"><i><s id="sb${i}" style="width:${s.n / cap * 100}%"></s></i><span id="sn${i}">${fmtN(s.n)}/${fmtN(cap)}</span></div><div class="sf-p">${PRICE.map((p, j) => `<button aria-pressed="${s.p === j}" onclick="shelfPrice(${i},${j})">${p[0]}</button>`).join('')}</div><div class="sf-u"><span><b>${fmtN(u)}</b>${COIN}</span><small id="st${i}"></small></div>${nd ? `<div class="sf-k">${fmtN(nd)} tanesi iş için ayrıldı</div>` : ''}${room > 0 ? `<div class="sf-d">Köylü yakında <b>${fmtN(wantOf(s))}</b> tane alır</div><div class="sq"><button onclick="shelfQty(${i},-1)" ${q <= 1 ? 'disabled' : ''} aria-label="Azalt">−</button><b>${fmtN(q)}</b><button onclick="shelfQty(${i},1)" ${q >= room ? 'disabled' : ''} aria-label="Artır">+</button></div><div class="sc"><button aria-pressed="${ask > 0 && q === ask}" onclick="shelfQty(${i},'ist')" ${ask ? '' : 'disabled'}>İstenen<br>${fmtN(ask)}</button><button aria-pressed="${q === room && q !== ask}" onclick="shelfQty(${i},'hep')">En çok<br>${fmtN(room)}</button></div>` : ''}<button class="pc-b" id="sg${i}" onclick="shelfFill(${i})" ${room > 0 ? '' : 'disabled'}>${s.n >= cap ? 'Raf dolu' : room > 0 ? `${fmtN(q)} tane koy` : nd ? 'Kalanı ayrıldı' : 'Elinde yok'}</button><button class="sf-b" onclick="shelfBack(${i})" ${s.n ? '' : 'disabled'}>Raftan geri al</button></div>`; }).join('');
            const nx = SHELF_LV.find(v => v > GAME.areaLvl), lock = nx ? `<div class="sf lock">${svgI('lock')}<b>Yeni raf</b><small>Çiftlik seviye ${nx}</small></div>` : '', any = S.s.slice(0, n).some(s => s.k && askOf(s) > 0);
            setHTML('orders-list', `<div class="hb"><div class="hb-i">${P.icon}</div><div><small>Köylü bunu arıyor</small><b>${P.name}</b><span>%${Math.round((hotBonus() - 1) * 100)} pahalıya ve hızlı satılır</span></div><em id="hot-t"></em></div>${pick}<div class="cs"><div><small>Kasa</small><b><span id="cs-n">${fmtN(tillNow())}</span>${COIN}</b></div><button class="pc-b gold" id="cs-b" onclick="tillTap(this)" ${tillNow() ? '' : 'disabled'}>Topla</button>${any ? '<button class="pc-b" onclick="fillAll()">İsteneni koy</button>' : ''}</div><div class="sfs">${sh}${lock}</div>
                <div class="hc sl"><span class="hc-i ico">${svgI('user')}</span><div class="hc-t"><b>Tezgâhtar</b><small>${S.auto ? S.rest ? 'Molada' : 'Rafı en son koyduğun adede tamamlıyor, elindekinin yarısını hep sana bırakıyor' : GAME.areaLvl < 3 ? 'Çiftlik seviye 3 gerekli' : 'Sen yokken de rafları çantandan doldurur'}</small></div><button class="pc-b ${S.auto && !S.rest ? 'soft2' : ''}" onclick="hireSeller()" ${!S.auto && (GAME.money < AUTO_COST || GAME.areaLvl < 3) ? 'disabled' : ''}>${S.auto ? S.rest ? 'Çalıştır' : 'Durdur' : `${fmtN(AUTO_COST)}${COIN}<i>İşe al</i>`}</button></div>
                <div class="hc sl"><span class="hc-i ico">${svgI('shop')}<b>Sv. ${l}</b></span><div class="hc-t"><b>Tezgâhı büyüt</b><small>${mx ? 'En yüksek seviye' : `Raflar ${shelfCap('jam')} yerine ${shelfCap('jam', l + 1)} ürün alır, satış %8 hızlanır`}</small></div><button class="pc-b" onclick="tillUp()" ${mx || GAME.money < c ? 'disabled' : ''}>${mx ? 'Tamam' : `${fmtN(c)}${COIN}`}</button></div>`); paintStall();
        }
        function paintStall() { const S = GAME.stall, set = (id, v) => { const e = document.getElementById(id); if (e && e.textContent !== v) e.textContent = v; }; S.s.slice(0, shelfCount()).forEach((s, i) => { if (!s.k) return; const cap = shelfCap(s.k), b = document.getElementById('sb' + i); if (!b) return; b.style.width = s.n / cap * 100 + '%'; set('sn' + i, `${fmtN(s.n)}/${fmtN(cap)}`); const m = perMin(s); set('st' + i, s.n ? `${m < 2 ? 'Saatte ' + Math.round(m * 60) : 'Dakikada ' + (m >= 10 ? Math.round(m) : m.toFixed(1).replace('.', ','))} satılır, ${cutT(s.n / m)} yeter` : 'Raf boşaldı'); }); set('cs-n', fmtN(tillNow())); const b = document.getElementById('cs-b'); if (b) b.disabled = !tillNow(); set('hot-t', dkT(hotLeft())); }
        function stallInit() { // eski kayıt: bekleyen kasa ve siparişler tezgâha geçer
            GAME.stats.sold = GAME.stats.sold === undefined ? (GAME.stats.orders || 0) * 10 : GAME.stats.sold; if (GAME.stall && GAME.stall.s) { GAME.orders = []; return; } const old = GAME.till && GAME.lastSave ? Math.floor(Math.min(120 + 40 * ((GAME.till.l || 1) - 1), Math.max(0, Date.now() - GAME.till.t) / 60000) * oldTill()) : 0; GAME.stall = { s: [], cash: old, xp: 0, t: Date.now(), auto: 0 }; const L = ['strawberry', ...BUILDINGS_DB.filter(b => GAME.producers[b.id]).map(b => b.product).reverse()]; for (let i = 0; i < 2; i++) GAME.stall.s.push({ k: L[i] || '', n: 0, p: 1, a: 0 }); GAME.orders = []; if (GAME.totalCells > 5) GAME.stall.tell = 1;
        }
        function stallTell() { if (!GAME.stall.tell || !isFree()) return; GAME.stall.tell = 0; saveGame(); showModal('Pazar yenilendi', `<div class="wb"><p>Sipariş listesi kalktı, artık kendi tezgâhın var.</p><div class="wb-l"><div>${svgI('crate')}<span><b>Raflara ürün koy</b><small>Köylüler sen yokken de alır</small></span></div><div>${svgI('coin')}<span><b>Fiyatını sen seç</b><small>Ucuz çabuk, pahalı yavaş satılır</small></span></div><div>${svgI('star')}<span><b>Rağbeti takip et</b><small>Aranan ürün çok daha pahalıya gider</small></span></div></div></div>`, [{ text: 'Tezgâhı aç', bg: '#35a04c', fn: () => World.openObj('market') }]); }

        // ============ SEN YOKKEN ============
        const OFF_MAX = 8 * 3600e3;
        function offlineRun(diff) { // geçen süreyi işler, özet döner
            offlineRun.last = Date.now(); const ms = Math.min(diff, OFF_MAX), R = []; if (ms < 10000) return R; offlineRun.on = true; try { offlineDo(ms, R); } finally { offlineRun.on = false; } updateUI(); return R;
        }
        function offlineDo(ms, R) {
            // tarla ekibi: ekici ve toplayıcı birlikte çalışıyorsa eldeki tohumla devam eder
            if (helperOn('ekici') && helperOn('toplayici')) {
                const lv = Math.min(GAME.helpers.ekici, GAME.helpers.toplayici), per = Math.max(3.4 / (1 + .35 * (lv - 1)), 14 / Math.max(1, GAME.totalCells)), n = Math.min(GAME.inventory.seed + Math.floor(GAME.money * .1 / getSeedCost(1)), Math.floor(ms / 1000 / per * .5));
                if (n > 0) { const own = Math.min(n, GAME.inventory.seed); GAME.inventory.seed -= own; GAME.money -= (n - own) * getSeedCost(1); const got = n * landYield(); GAME.inventory.strawberry += got; GAME.harvestCount += n; addXP(n * 5); gainWork('ekici', n); gainWork('toplayici', n); R.push([ITEMS_INFO.strawberry.icon, 'Çilek', got, `${fmtN(n)} tohum ekildi`]); }
            }
            for (const def of BUILDINGS_DB) {
                const id = def.id, d = GAME.producers[id]; if (!d || d.upgrading || !d.auto && !(d.q > 0)) continue; let c = Math.floor(ms / prodMs(id)); if (!d.auto) c = Math.min(c, d.q); for (const k in def.baseRecipe) c = Math.min(c, Math.floor((GAME.inventory[k] || 0) / getRecipeCost(id, k)));
                if (!d.autoCollect) c = Math.min(c, Math.floor((d.maxStorage - d.storage) / def.output)); if (c <= 0) continue; for (const k in def.baseRecipe) GAME.inventory[k] -= getRecipeCost(id, k) * c; const out = c * def.output;
                if (d.auto) gainWork(id + '_p', c); else d.q -= c; if (d.autoCollect) { gainWork(id + '_t', c); GAME.inventory[def.product] = (GAME.inventory[def.product] || 0) + out; addXP(c * (5 + 3 * getSkillLevel('xp_prod'))); } else d.storage += out;
                R.push([ITEMS_INFO[def.product].icon, ITEMS_INFO[def.product].name, out, d.autoCollect ? 'Çantanda' : 'Depoda bekliyor']);
            } { const q = stallRun(ms * (getSkillLevel('nightw') ? 1.5 : 1)); if (q[1]) R.push([COIN, 'Tezgâh satışı', q[0], `${fmtN(q[1])} ürün satıldı, kasada`]); }
        }
        function processOfflineProduction() { const d = Date.now() - (GAME.lastSave || Date.now()); offlineRun.last = Date.now(); if (d < 10000) return; const R = offlineRun(d); if (d >= 180000) setTimeout(() => welcome(d, R), 2600); }
        // telefon uykuya geçince sayaçlar durur; aradaki süre burada tamamlanır
        function gapCheck() { const now = Date.now(), g = now - (offlineRun.last || now); offlineRun.last = now; if (g > 45000) { const R = offlineRun(g); if (g >= 300000) setTimeout(() => welcome(g, R), 600); } }
        function welcome(ms, R) {
            const m = Math.floor(ms / 60000), t = m >= 60 ? `${Math.floor(m / 60)} saat${m % 60 ? ` ${m % 60} dk` : ''}` : m + ' dk', g = tillOn() ? tillNow() : 0; if (!g && !R.length) return;
            whenFree(() => showModal('Tekrar hoş geldin', `<div class="wb"><p>${t} yoktun, çiftlik boş durmadı.</p>${g ? `<div class="wb-g">${COIN}<b id="wb-n">${fmtN(g)}</b><small>Kasada bekliyor</small></div>` : ''}${R.length ? `<div class="wb-l">${R.map((r, i) => `<div style="animation-delay:${.15 + i * .08}s">${r[0]}<span><b>${r[1]}</b><small>${r[3]}</small></span><em>+${fmtN(r[2])}</em></div>`).join('')}</div>` : ''}</div>`, [{ text: g ? 'Topla' : 'Devam et', bg: '#35a04c', fn: () => { if (g) tillTap(document.getElementById('modal-title')); } }]));
        }

        // ============ HİS: akan sayılar, uçan altınlar, hasat serisi ============
        const roll0 = {}; function rollNum(id, v) { const e = document.getElementById(id), o = roll0[id]; if (o === undefined || document.hidden || Math.abs(v - o.to) < 2 && !o.raf) { roll0[id] = { v, to: v }; e.textContent = v.toLocaleString('tr-TR'); return; } if (o.to === v) return; o.from = o.v; o.to = v; o.t0 = performance.now(); if (o.raf) return; const f = t => { const k = Math.min(1, Math.max(0, (t - o.t0) / 480)), q = 1 - Math.pow(1 - k, 3); o.v = o.from + (o.to - o.from) * q; e.textContent = Math.round(o.v).toLocaleString('tr-TR'); if (k < 1) o.raf = requestAnimationFrame(f); else { o.v = o.to; o.raf = 0; } }; o.raf = requestAnimationFrame(f); }
        const lastTap = { x: 0, y: 0, t: 0 }; window.addEventListener('pointerdown', e => { lastTap.x = e.clientX; lastTap.y = e.clientY; lastTap.t = Date.now(); }, true);
        const calm = () => document.hidden || matchMedia('(prefers-reduced-motion: reduce)').matches;
        function coinFly(el, n = 6) { if (calm() || !el || !el.getBoundingClientRect) return; const a = el.getBoundingClientRect(), to = document.getElementById('money-container').getBoundingClientRect(); if (!to.width) return; const x0 = a.left + (a.width || 40) / 2, y0 = a.top + (a.height || 20) / 2, x1 = to.left + 20, y1 = to.top + to.height / 2; for (let i = 0; i < n; i++) { const f = document.createElement('div'); f.className = 'cfly'; f.innerHTML = COIN; document.body.appendChild(f); const an = i / n * 6.28, r = 34 + Math.random() * 30, mx = x0 + Math.cos(an) * r, my = y0 + Math.sin(an) * r; f.animate([{ transform: `translate(${x0}px,${y0}px) scale(.4)`, opacity: 0 }, { transform: `translate(${mx}px,${my}px) scale(1.15)`, opacity: 1, offset: .32, easing: 'ease-in' }, { transform: `translate(${x1}px,${y1}px) scale(.75)`, opacity: 1 }], { duration: 620 + i * 45, easing: 'ease-out', fill: 'both' }).onfinish = () => { f.remove(); if (i === 0 || i === n - 1) { const b = document.getElementById('money-container'); b.classList.remove('hit'); void b.offsetWidth; b.classList.add('hit'); } }; } }
        function bigGain(d) { if (d >= marketBase() * 2 && Date.now() - lastTap.t < 900 && !document.querySelector('.cfly')) coinFly({ getBoundingClientRect: () => ({ left: lastTap.x, top: lastTap.y, width: 1, height: 1 }) }, Math.min(9, 4 + Math.floor(Math.log10(d)))); }
        const combo = { n: 0, t: 0 }; function comboHit(el) { if (helperMode) return; const now = Date.now(); combo.n = now - combo.t < 1100 ? combo.n + 1 : 1; combo.t = now; if (GAME.jobs) for (const j of GAME.jobs.L) if (j && j.c === 'seri') { j.r = now - (j.lt || 0) < 2500 ? (j.r || 0) + 1 : 1; j.lt = now; j.m = Math.max(j.m || 0, j.r); } SFX.pick = [[660 * Math.pow(1.0595, Math.min(19, [0, 2, 4, 7, 9][combo.n % 5] + 12 * Math.min(1, Math.floor(combo.n / 5)))), 0, .13, 'sine', .8], [1320, .03, .06, 'triangle', .25]]; lastBeep.pick = 0; playSystemBeep('pick'); if (combo.n >= 5 && combo.n % 5 === 0) { floatAt(el, `${combo.n} seri!`); addMoney(Math.round(marketBase() * .2)); } }
        function v23Tick() { gapCheck(); stallTell(); jobTick(); chefTick(); raceTick(); seferTick(); fidTick(); { const q = document.getElementById('quest-line'), r = q.getBoundingClientRect(), h = Math.round((r.height ? r.bottom : document.getElementById('money-container').getBoundingClientRect().bottom) + 10); if (h > 40 && h !== v23Tick.h) { v23Tick.h = h; document.documentElement.style.setProperty('--hd', h + 'px'); } } const L = allList(), e = document.getElementById('allbtn'), on = L.length > 1 && !World.placing && isFree(); e.classList.toggle('on', on); if (on) setHTML('allbtn', `${svgI('crate')}<b>${L.length}</b><span>Topla, üret</span>`); }

        // ============ GEZGİN TÜCCAR ============
        const MRATIO = { flour: .8, sugar: .5, milk: 1.5, ice: .3 }, MUSE = k => { const b = BUILDINGS_DB.find(b => GAME.producers[b.id] && b.baseRecipe[k]) || BUILDINGS_DB.find(b => b.baseRecipe[k]); return b ? b.name : ''; };
        const merchPer = k => BUILDINGS_DB.reduce((a, b) => a + (GAME.producers[b.id] && b.baseRecipe[k] ? getRecipeCost(b.id, k) : 0), 0), merchSay = () => { const L = GAME.activeMerchantItems || []; if (merchantState !== 'here') return 'Yoldayım, tezgâhını hazır tut.'; const low = L.filter(it => (GAME.inventory[it.id] || 0) < merchPer(it.id)); return low.length ? `Görüyorum ki ${low.map(i => ITEMS_INFO[i.id].name.toLocaleLowerCase('tr-TR')).slice(0, 2).join(' ve ')} azalmış. Tam vaktinde geldim.` : L.length ? 'Hoş gördük komşu. Buyur, malın iyisi burada.' : 'Tesislerin büyüdükçe sana göre mal getiririm.'; };
        let mShot = ''; let merchHold = false;
        function merchHero() { if (!viewOpen('merchant')) return; if (!mShot) { mShot = World.cartShot(); document.getElementById('mt-img').src = mShot; } setHTML('mt-say', merchSay()); const T = merchantState === 'here' ? 120 : 240 * Math.pow(.95, getSkillLevel('han')), l = Math.max(0, (nextMerchantTime - Date.now()) / 1000); document.getElementById('mt-ring').style.strokeDashoffset = 100 - Math.min(100, l / T * 100); document.getElementById('mt-hero').classList.toggle('away', merchantState !== 'here'); const e = document.getElementById('mt-next'); setHTML('mt-next', merchantState === 'here' ? '' : `<h3>Gelince getirecekleri</h3><div class="mt-l">${neededMerchantGoods().map(k => `<div>${ITEMS_INFO[k].icon}<b>${ITEMS_INFO[k].name}</b><small>Elinde ${fmtN(GAME.inventory[k] || 0)}</small></div>`).join('')}</div>`); }
        // tüccar her gelişinde sınırlı çilek satar, fazlasını da yarı fiyatına alır
        const berryN = () => Math.max(0, GAME.totalCells * 6 - (GAME.berryB || 0)), berryP = () => Math.ceil(itemValue('strawberry') * 3), berryQ = () => Math.max(0, Math.min(GAME.totalCells * 20 - (GAME.berryS || 0), (GAME.inventory.strawberry || 0) - Math.max(300, keepOf('strawberry')))), berryG = () => Math.max(1, Math.floor(itemValue('strawberry') * .5));
        function berryBuy() { const n = berryN(), c = n * berryP(); if (merchantState !== 'here' || n < 1 || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.inventory.strawberry += n; GAME.berryB = (GAME.berryB || 0) + n; playSystemBeep('coin'); updateUI(); saveGame(); renderMerchantItems(); }
        function berrySell() { const n = berryQ(); if (merchantState !== 'here' || n < 1) return playSystemBeep('error'); GAME.inventory.strawberry -= n; GAME.berryS = (GAME.berryS || 0) + n; addMoney(n * berryG()); playSystemBeep('coin'); updateUI(); saveGame(); renderMerchantItems(); }
        function berryHTML() {
            const a = berryN(), c = a * berryP(), q = berryQ(), P = ITEMS_INFO.strawberry, card = (n, t, s, h, f, ok, v, l) => `<div class="mt-c"><div class="mt-i">${P.icon}<b>x${fmtN(n)}</b></div><div class="mt-t"><b>${t}</b><small>${s}</small><span>${h}</span></div><button class="pc-b" onclick="${f}()" ${ok ? '' : 'disabled'}>${fmtN(v)}${COIN}<i>${l}</i></button></div>`;
            return (a > 0 && q < 1 ? card(a, 'Çilek', 'Çileğin yetişmediğinde', `Elinde ${fmtN(GAME.inventory.strawberry || 0)}`, 'berryBuy', GAME.money >= c, c, 'Satın al') : '') + (q > 0 ? card(q, 'Fazla çilek', 'Tüccar yarı fiyatına alır', 'Sana lazım olanı ayırdık', 'berrySell', true, q * berryG(), 'Sat') : '');
        }
        function merchHTML() { return merchGoods() + berryHTML(); }
        function merchGoods() {
            const L = GAME.activeMerchantItems; if (!L.length) return '<p class="empty">Şu an işine yarayacak bir malı yok. Yeni tesis kurunca burada görünecek.</p>';
            return L.map(it => { const q = merchantBuyAmount, t = it.unitPrice * q, P = ITEMS_INFO[it.id], have = GAME.inventory[it.id] || 0, per = merchPer(it.id), r = it.unitPrice / (marketBase() * MRATIO[it.id] * (1 - .02 * getSkillLevel('merchant'))), tag = have < per ? '<em class="no">Bitmek üzere</em>' : r < .96 ? '<em class="ok">Ucuz</em>' : r > 1.05 ? '<em>Pahalı</em>' : '';
                return `<div class="mt-c"><div class="mt-i">${P.icon}<b>x${q}</b></div><div class="mt-t"><b>${P.name}</b>${tag}<small>${MUSE(it.id)} kullanır</small><span>Elinde <u data-mh="${it.id}">${fmtN(have)}</u>${per ? `, ${fmtN(Math.floor(have / per))} üretimlik` : ''}</span></div><button class="pc-b" data-merch="${it.id}" onclick="buyMerchItem('${it.id}', ${t}, ${q})" ${GAME.money >= t ? '' : 'disabled'}>${fmtN(t)}${COIN}<i>Satın al</i></button></div>`; }).join('');
        }

        // ============ SİPARİŞ KARTLARI ============

function buildBuilding(id, pos) { 
    const b = BUILDINGS_DB.find(x=>x.id===id); 
    if (GAME.producers[id] || GAME.money < b.cost || GAME.xp < b.xp || GAME.rank < b.rank || (b.buildItem && (GAME.inventory[b.buildItem] || 0) < b.buildAmt)) return playSystemBeep('error');
    playSystemBeep('high'); 
    addMoney(-b.cost); 
    if (b.buildItem) GAME.inventory[b.buildItem] -= b.buildAmt;
    
    GAME.producers[id] = { staff: { t: 0, p: 0 }, level: 1, storage: 0, maxStorage: 5, auto: false, autoCollect: false, upgrading: false, produceEnd: 0, pos }; 
    { const S = GAME.stall; S.hot = { i: Math.floor(Date.now() / HOT_MS), k: b.product }; const e = S.s.find(s => !s.k); if (e) Object.assign(e, { k: b.product, n: 0, p: 1, a: 0 }); }
    
    // Görev takibi
    trackQuest('build_' + id, 1); 
    
    // ---  YENİ BİNA BİLDİRİMİ (TEŞVİK) ---
    let extraMsg = "";
    if(id === 'milk_factory') extraMsg = "Çilekli Süt, Reçelden <b>3 KAT</b> daha kârlıdır! Tezgâhında bir rafı ona ayır.";
    if(id === 'icecream_shop') extraMsg = "Dondurma bu oyunun en değerli ürünüdür. Artık zenginlik kapıda!";
    if(id === 'candy_factory') extraMsg = "Şeker Fabrikası tek seferde 2 ürün verir! Sürümden kazanacaksın.";

    showModal("Tesis Kuruldu! ", 
        `<p><b>${b.name}</b> başarıyla inşa edildi.</p>
         <p>${extraMsg}</p>
         <p style="font-size:0.9em; color:#666;">İpucu: Bu binayı yükselterek daha da fazla kazanabilirsin.</p>`,
         [{text:"Hemen Üretime Başla", bg:"#4caf50", fn: () => World.openObj(id)}]
    );
    // ----------------------------------------

    updateUI(); 
}        function startProduction(id, isAuto=false) { const b = BUILDINGS_DB.find(x=>x.id===id); const data = GAME.producers[id]; if(data.produceEnd > 0) return; if(data.storage >= data.maxStorage && !data.autoCollect) { if(!isAuto) showModal("Depo Dolu", "Tedarik etmelisin."); return; } for(let ing in b.baseRecipe) { let cost = getRecipeCost(id, ing); if(GAME.inventory[ing] < cost + (data.auto ? nextGood(ing) : 0)) { if(!isAuto) showModal("Eksik", "Malzeme yetersiz."); return; } } if (!(data.auto && roll(id + '_p', 'idare'))) for(let ing in b.baseRecipe) { let cost = getRecipeCost(id, ing); GAME.inventory[ing] -= cost; } updateUI(); const time = prodMs(id); data.produceMs = time; data.produceEnd = Date.now() + time; }
        function collectProduct(id) { playSystemBeep('coin'); const data = GAME.producers[id]; const b = BUILDINGS_DB.find(x=>x.id===id); GAME.inventory[b.product] += data.storage; data.storage = 0; updateUI(); }
        // --- MERCHANT FUNCTIONS ---
function neededMerchantGoods() {
    const GOODS = ['flour', 'milk', 'sugar', 'ice'], need = new Set();
    BUILDINGS_DB.forEach((b, i) => {
        const owned = !!GAME.producers[b.id];
        const prev = i > 0 ? GAME.producers[BUILDINGS_DB[i - 1].id] : null;
        const next = !owned && GAME.rank >= b.rank && GAME.xp >= b.xp;
        if (!owned && !next) return;
        Object.keys(b.baseRecipe).forEach(k => need.add(k));
        if (owned && b.upgrade) { need.add(b.upgrade.item); need.add(b.upgrade.raw); }
    });
    return GOODS.filter(g => need.has(g));
}
function callMerchantCost() { return Math.max(20, Math.round(marketBase() * 4 * [1, 0.75, 0.5][Math.max(0, getSkillLevel('merchant_call') - 1)] / 5) * 5); }
function callMerchant() {
    if (merchantState !== 'away' || getSkillLevel('merchant_call') < 1) return;
    const c = callMerchantCost();
    if (GAME.money < c) return playSystemBeep('error');
    addMoney(-c); nextMerchantTime = Date.now(); playSystemBeep('coin'); updateMerchantTimer();
}
function generateMerchantItems() { 
    GAME.berryB = 0; GAME.berryS = 0;
    // 1. Listeyi temizle
    GAME.activeMerchantItems = []; 
    
    // Satılacak malların tam listesi
    const items = neededMerchantGoods(); 
    
    // 2. Enflasyon Bazını Al (Tohum Fiyatı)
    let baseRef = marketBase(); 

    const priceRatios = {
        'flour': 0.8,  
        'sugar': 0.5,  
        'milk': 1.5,   
        'ice': 0.3     
    };

    // 3. RASTGELE SEÇME YOK -> HEPSİNİ DÖNGÜYE AL
    items.forEach(type => {
        // Fiyat Hesapla
        let dynamicPrice = Math.ceil(baseRef * priceRatios[type] * (0.9 + Math.random() * 0.2));
        dynamicPrice = Math.max(5, Math.ceil(dynamicPrice * (1 - 0.02 * getSkillLevel('merchant'))));

        // Listeye Ekle
        GAME.activeMerchantItems.push({
            id: type,
            unitPrice: dynamicPrice
        }); 
    }); 
    
    saveGame();
}

        function renderMerchantItems() { 
            if(merchantState !== 'here' || !viewOpen('merchant')) return; 

            const container = document.getElementById('merchant-items'); 
            container.style.display = 'block'; 
            if (merchHold) { document.querySelectorAll('#merchant-items [data-mh]').forEach(e => { const v = fmtN(GAME.inventory[e.dataset.mh] || 0); if (e.textContent !== v) e.textContent = v; }); return; } setHTML('merchant-items', merchHTML());
        }

        function buyMerchItem(id, total, qty) {
            if(merchantState !== 'here' || GAME.money < total) return playSystemBeep('error');
            playSystemBeep('coin');
            addMoney(-total);
            GAME.inventory[id] = (GAME.inventory[id] || 0) + qty;
            trackQuest('buy_merch', 1);
            updateUI();
        }

        function toggleMerchantQty(val, btn) {
            playSystemBeep('click');
            merchantBuyAmount = val;
            document.querySelectorAll('.btn-qty').forEach(b => b.classList.remove('active'));
            btn.classList.add('active');
            
            if(merchantState === 'here') renderMerchantItems();
        }

        function updateMerchantTimer() { 
    // 1. Şartları Kontrol Et
    const hasXP = GAME.rank >= 1;
    const hasFactory = GAME.producers['milk_factory']; 

    // 2. Kilit Ekranı Kontrolü
    if(!hasXP || !hasFactory) { 
        document.getElementById('merchant-locked').style.display = 'block'; 
        document.getElementById('merchant-unlocked').style.display = 'none'; 
        
        let xpColor = hasXP ? '#4caf50' : '#d32f2f';
        let xpIcon = hasXP ? '<svg class=ic><use href=#i-check></use></svg>' : '<svg class=ic><use href=#i-cross></use></svg>';
        let factoryColor = hasFactory ? '#4caf50' : '#d32f2f';
        let factoryIcon = hasFactory ? '<svg class=ic><use href=#i-check></use></svg>' : '<svg class=ic><use href=#i-cross></use></svg>';

setHTML('merchant-locked', `<div class="mt-lock">${svgI('merchant')}<b>Tüccar daha uğramıyor</b><p>Yolunun buraya düşmesi için iki şart var:</p><div class="${hasXP ? 'ok' : ''}">${hasXP ? svgI('check') : svgI('lock')}<span><b>Kalfa rütbesi</b><small>Şimdi: ${RANKS_DB[GAME.rank].name}</small></span></div><div class="${hasFactory ? 'ok' : ''}">${hasFactory ? svgI('check') : svgI('lock')}<span><b>Tarihi Çilekli Süt</b><small>${hasFactory ? 'Kuruldu' : 'Bu tesisi kur'}</small></span></div></div>`);        return; 
    } 
    
    // 3. Şartlar Tamam: Tüccar Ekranını Göster
    document.getElementById('merchant-locked').style.display = 'none'; 
    document.getElementById('merchant-unlocked').style.display = 'block'; 
    
    const qtyBar = document.querySelector('.merchant-qty-bar');
    
    // --- DÜZELTME BURADA YAPILDI ---
    // Buradaki hatalı "if(here) showModal..." bloğunu sildik.
    // Artık sadece görseli kontrol ediyoruz.
    
    if(merchantState === 'here' && (!GAME.activeMerchantItems || !GAME.activeMerchantItems.length) && neededMerchantGoods().length) {
        generateMerchantItems(); renderMerchantItems(); // sonradan tesis kurulduysa mallar eklenir
    }
    if(merchantState === 'here' && GAME.activeMerchantItems && GAME.activeMerchantItems.length) {
        qtyBar.style.display = 'flex';
    } else {
        qtyBar.style.display = 'none';
    }

    // 4. Zamanlayıcı Mantığı
    const now = Date.now(); 
    let diff = Math.ceil((nextMerchantTime - now) / 1000); 
    
    if(diff <= 0) { 
        if(merchantState === 'away') { 
            // Tüccar Geldi!
            merchantState = 'here'; 
            nextMerchantTime = now + 120000; // 2 dakika duracak
            
            generateMerchantItems(); // Yeni enflasyonlu fiyatlarla mal üret
            renderMerchantItems();

            if(GAME.activeMerchantItems.length) { toggleNotify('nav-merchant', true); playSystemBeep('high'); }
        } else { 
            // Tüccar Gitti!
            merchantState = 'away'; 
            let waitTime = 240000; // 5 Dakika sonra gelecek
            let hanLvl = getSkillLevel('han'); 
            if(hanLvl > 0) waitTime *= Math.pow(0.95, hanLvl); 
            nextMerchantTime = now + waitTime; 
            
            document.getElementById('merchant-items').style.display = 'none'; 
            toggleNotify('nav-merchant', false); 
        } 
    } 
    
    // 5. Sayaç Yazısı
    const min = Math.floor(Math.abs(diff) / 60); 
    const sec = Math.abs(diff) % 60; 
    document.getElementById('merchant-countdown').textContent = `${min}:${sec<10?'0':''}${sec}`; 
    document.getElementById('merchant-status-text').textContent = merchantState === 'away' ? 'Yolda' : 'Tezgâh açık'; if (merchantState === 'away') document.getElementById('merchant-items').style.display = 'none'; merchHero();
    const cb = document.getElementById('btn-call-merchant');
    if(cb) {
        if(merchantState === 'away' && getSkillLevel('merchant_call') > 0) { const cc = callMerchantCost(); cb.style.display = 'inline-block'; cb.innerHTML = 'Hemen çağır ' + fmtN(cc) + COIN; cb.disabled = GAME.money < cc || diff <= 15; }
        else cb.style.display = 'none';
    }
    const ht = document.getElementById('merchant-call-hint');
    if(ht) ht.style.display = (merchantState === 'away' && getSkillLevel('merchant_call') < 1) ? 'block' : 'none';
}
        
        function updateOrderTimer() { stallTick(); }

const FLOOD_REF = { dag: 60, beyaz: 40, altin: 20, strawberry: 250, jam: 40, strawberry_milk: 30, juice: 30, pie: 20, icecream: 15, candy: 20 };
// Elde fazla stok varsa piyasa doyar: birim fiyat duser (enflasyon mantigi). 1 = tam fiyat, en az 0.15
function stockFactor(type) {
    const ref = FLOOD_REF[type] || 30, st = GAME.inventory[type] || 0;
    if (st <= ref) return 1;
    return Math.max(0.15, 1 / (1 + (st - ref) / (ref * 2)));
}
const SKILL_COST_MULT = 3, SKILL_COST_GROWTH = 1.8;
function skillCostOf(s, lvl) {
    const first = s.baseCost * SKILL_COST_MULT;
    if (!s.finalCost) return Math.floor(first * Math.pow(SKILL_COST_GROWTH, lvl));
    if (s.maxLevel <= 1) return s.finalCost;
    return Math.floor(first * Math.pow(s.finalCost / first, lvl / (s.maxLevel - 1)));   // ilk seviyeden son seviyeye ussel artis
}
function renderOrders() { if (!renderOrders.logicOnly) renderStall(); }
        
        const SHEET_TITLES = { shop: 'Malzeme', crew: 'Ekip', hayvan: 'Hayvanlar', decor: 'Süsler', ach: 'Başarımlar', dost: 'Köy', book: 'Çiftlik Defteri', race: 'Köy', sefer: 'Çilek Yolu', jobs: 'İşler', chef: 'Usta Mutfağı', fid: 'Fidanlık', wear: 'Gardırop', cat: 'Kedi', worker: 'Çalışan', truck: 'Kamyon', production: 'Tesisler', skills: 'Bilgi Ağacı', orders: 'Tezgâhın', merchant: 'Gezgin Tüccar', settings: 'Çiftlik Evi' };
        // Mağaza: malzeme (arazi, tohum, alet) ve inşaat (tesisler) bölümleri
        function openShop(tab) { World.focus = null; switchView(tab === 'build' ? 'production' : tab); }
        function pickBuyMode(m) { if (m !== 1 && getSkillLevel('quick_buy') < 1) return toggleBuyMenu(); setBuyMode(m); }
        function renderShop() {
            document.querySelectorAll('.shop-qty button').forEach(b => { b.classList.toggle('active', +b.dataset.m === GAME.buyMode); b.classList.toggle('locked', +b.dataset.m !== 1 && getSkillLevel('quick_buy') < 1); });
            document.getElementById('shop-land').textContent = `${GAME.totalCells}/${getMaxLand()} arazi`;
            setHTML('shop-seed', `Elinde ${GAME.inventory.seed}/${seedCap()}. ${sikOn() ? 'Sık ekim açık: 2 tohum ekilir, 1 çilek fazla gelir' : `${Math.ceil(Math.max(20, GAME.totalCells * 1.5))} tohumu geçince sık ekim başlar`}` + (GAME.inventory.seed > seedCap() ? `<button class="sd-x" onclick="sellSeeds()">Fazla ${fmtN(GAME.inventory.seed - seedCap())} tohumu sat, +${fmtN(seedBack())}${COIN}</button>` : ''));
        }
        // Navigasyon çubuğu yok: paneller 3D dünyadaki yapılara dokununca açılır. 'farm' = paneli kapat
        function viewOpen(id) { return document.getElementById(`${id}-view`).classList.contains('active-view'); }
        function switchView(id) {
            playSystemBeep('click');
            document.querySelectorAll('.view-section').forEach(e => e.classList.remove('active-view'));
            document.body.classList.toggle('sheet-open', id !== 'farm'); document.body.classList.toggle('wear', id === 'wear'); document.body.classList.toggle('fac', id !== 'farm' && id !== 'wear');
            document.getElementById('sheet').classList.toggle('open', id !== 'farm');
            if (id === 'farm') { World.focus = null; return; }
            document.getElementById(`${id}-view`).classList.add('active-view');
            const b = id === 'production' && World.focus ? BUILDINGS_DB.find(x => x.id === World.focus) : null;
            document.getElementById('sheet-title').textContent = b ? b.name : SHEET_TITLES[id];
            document.getElementById('shop-tabs').style.display = ['shop', 'crew', 'hayvan', 'decor'].includes(id) || (id === 'production' && !b) ? '' : 'none';
            document.getElementById('ach-tabs').style.display = ['dost', 'race'].includes(id) ? '' : 'none';
            for (const [t, v] of [['shop', 'shop'], ['build', 'production'], ['crew', 'crew'], ['hayvan', 'hayvan'], ['decor', 'decor'], ['dost', 'dost'], ['race', 'race']]) document.getElementById('tab-' + t).setAttribute('aria-pressed', id === v);
            document.getElementById('sheet-body').scrollTop = 0;
            renderPanels(); updateMerchantTimer(); renderMerchantItems(); if (id === 'settings') renderSet();
        }
        const modalQ = [];
        function showModal(title, msg, btns = [{ text: "Tamam", bg: "#4caf50" }]) { 
    if (SOFT.includes(title) && btns.length < 2) { playSystemBeep('error'); return toast(`<b>${title}</b>${msg}`); }
    { const o = document.getElementById('custom-modal').classList.contains('open'), k = title + msg; if (o && !showModal.next) { if (showModal.now !== k && !modalQ.some(m => m[0] + m[1] === k)) modalQ.push([title, msg, btns]); return; } showModal.now = k; }
    document.getElementById('modal-title').innerHTML = title; 
    document.getElementById('modal-msg').innerHTML = msg; 
    const con = document.getElementById('modal-btns'); 
    con.innerHTML = ''; 

    btns.forEach(b => { 
        const btn = document.createElement('button'); 
        btn.className = 'modal-btn'; 
        btn.style.background = b.bg; 
        
        if (b.timer) {
            let timeLeft = b.timer;
            const originalText = b.text;
            
            btn.disabled = true;
            btn.textContent = `${originalText} (${timeLeft})`;
            btn.style.opacity = "0.5"; 
            btn.style.cursor = "wait";

            const timerInt = setInterval(() => {
                timeLeft--;
                if (timeLeft <= 0) {
                    clearInterval(timerInt);
                    btn.textContent = originalText;
                    btn.disabled = false;
                    btn.style.opacity = "1";
                    btn.style.cursor = "pointer";
                    
                    if(typeof playSystemBeep === 'function') playSystemBeep('click'); 
                } else {
                    btn.textContent = `${originalText} (${timeLeft})`;
                }
            }, 1000);
        } else {
            btn.innerHTML = b.text; 
            if(b.disabled) btn.disabled=true; 
        }

        btn.onclick = () => { 
            playSystemBeep('click'); 
            document.getElementById('custom-modal').classList.remove('open'); 
            try { if(b.fn) b.fn(); } finally { if (modalQ.length && !document.getElementById('custom-modal').classList.contains('open')) showModal(...modalQ.shift()); }
        }; 
        con.appendChild(btn); 
    }); 
    
    document.getElementById('custom-modal').classList.add('open'); 
}
        
        function skillDesc(s, lvl) {
            if (!s.vals) return s.desc;
            const v = s.vals.map((x, i) => (i + 1 === lvl) ? `<b style="color:#2196f3">${x}</b>` : x).join(' / ');
            return s.desc.replace('{v}', v);
        }
        // ============ BİLGİ AĞACI ============
        const SK_CAT = { 'Çiftlik': ['#2f9148', '#dff2df', 'farm'], 'Üretim': ['#c8691a', '#fdebd3', 'factory'], 'Ticaret': ['#2476b3', '#dcedf9', 'coin'] }, SK = { img: '' };
        const skPrev = n => { const i = SK12.indexOf(n), p = SK12[i - 1]; return p && p.cat === n.cat ? p : null; }, skHas = n => GAME.sk[n.id] !== undefined, skSwap = n => Math.round(n.cost * .3);
        const skState = n => skHas(n) ? 'own' : (skPrev(n) && !skHas(skPrev(n))) || GAME.xp < n.xp ? 'lock' : GAME.money >= n.cost ? 'can' : 'poor';
        const skIcon = o => { const [a, b] = o.i; return `<span class="sk-i">${svgI(a)}<i class="sk-m">${/^[+x%]/.test(b) ? b : svgI(b)}</i></span>`; };
        function learnSkill(id, k) {
            const n = SK12.find(x => x.id === id), st = skState(n), own = st === 'own', c = own ? skSwap(n) : n.cost; if (own && GAME.sk[id] === k) return; if (st === 'lock' || GAME.money < c) return playSystemBeep('error');
            const go = () => { if (GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.sk[id] = k; playSystemBeep('high'); if (!own) trackQuest('unlock_skill', 1); World.celebrate('tree'); toast(`<b>${n.o[k].n}</b>${n.o[k].d}`); if (n.o[k].fx.han && merchantState === 'away') nextMerchantTime = Date.now() + Math.max(0, nextMerchantTime - Date.now()) * .7; updateUI(); renderSkills(); saveGame(); };
            if (own) showModal('Yolunu değiştir', `<p><b>${n.o[1 - k].n}</b> yerine <b>${n.o[k].n}</b> geçsin mi?</p><p>Bedeli ${fmtN(c)} altın.</p>`, [{ text: 'Değiştir', bg: '#35a04c', fn: go }, { text: 'Vazgeç', bg: '#7d8a83' }]); else go();
        }
        function renderSkills() {
            if (!viewOpen('skills')) return; if (!SK.img) SK.img = World.treeShot(); const have = SK12.filter(skHas).length, can = SK12.filter(n => skState(n) === 'can').length;
            setHTML('skills-list', `<div class="sk-top"><img alt="" src="${SK.img}"><div><b>${have}/12 beceri seçildi</b><i class="cbar"><s style="width:${have / 12 * 100}%"></s></i><small>${can ? `Şimdi seçebileceğin ${can} beceri var` : have === 12 ? 'Bütün yollar açık' : 'Her basamakta iki yoldan birini seç'}</small></div></div>` + Object.keys(SK_CAT).map(c => {
                const L = SK12.filter(n => n.cat === c), [col, bg, ic] = SK_CAT[c]; let shut = false;
                return `<section class="sk-c" style="--c:${col};--b:${bg}"><div class="sk-h">${svgI(ic)}<b>${c}</b><span>${L.filter(skHas).length}/${L.length}</span></div>${L.map((n, i) => {
                    const st = skState(n), own = GAME.sk[n.id]; if (shut) return `<div class="s2 far">${svgI('lock')}<span>${i + 1}. basamak</span></div>`; if (st !== 'own') shut = true;
                    return `<div class="s2 ${st}"><div class="s2-h"><u>${i + 1}</u><span>${st === 'own' ? 'Seçildi' : st === 'lock' ? 'Henüz kapalı' : 'Birini seç'}</span>${st === 'own' ? '' : st === 'lock' ? `<em>${fmtN(GAME.xp)}/${fmtN(n.xp)}${svgI('star')}</em>` : `<em>${fmtN(n.cost)}${COIN}</em>`}</div>${st === 'lock' ? `<i class="cbar"><s style="width:${Math.min(100, GAME.xp / n.xp * 100)}%"></s></i>` : ''}<div class="s2-g">${n.o.map((o, k) => `<button class="${own === k ? 'on' : own !== undefined ? 'off' : ''}" onclick="learnSkill('${n.id}',${k})" ${st === 'lock' || (st === 'poor') ? 'disabled' : ''}>${skIcon(o)}<b>${o.n}</b><small>${o.d}</small>${own === k ? '<q>Seçili</q>' : own !== undefined ? `<q class="sw">Değiştir ${fmtN(skSwap(n))}${COIN}</q>` : st === 'can' ? '<q class="go">Seç</q>' : st === 'poor' ? `<q class="sw">${fmtN(n.cost - GAME.money)} altın eksik</q>` : ''}</button>`).join('')}</div></div>`; }).join('')}</section>`; }).join(''));
        }


function checkFarmLock() {
            const moneyOpen = document.getElementById('money-dropdown').classList.contains('visible');
            const questOpen = document.getElementById('quest-dropdown').classList.contains('visible');
            if (moneyOpen || questOpen) {
                document.body.classList.add('farm-disabled');
            } else {
                document.body.classList.remove('farm-disabled');
            }
        }
		
function getDynamicOrderTime() {
            const minTime = 300 // Başlangıç: 5 Dakika
            const maxTime = 600// Bitiş: 10 Dakika
            
            // Her 200 XP'de 1 saniye ekle
            let bonusSeconds = Math.floor(GAME.xp / 200);
            
            let total = minTime + bonusSeconds;
            
            // Asla 480 saniye (8 dakikayı) geçmesin
            return Math.min(maxTime, total);
        }
function showEndScreen() {
            playSystemBeep('high');
            let lv = 0; for (const id in GAME.producers) lv += GAME.producers[id].level;
            const ms = Date.now() - (GAME.startedAt || Date.now());
            const h = Math.floor(ms / 3600000), m = Math.floor(ms / 60000) % 60;
            const row = (k, v) => `<div class=eg-row><span>${k}</span><b>${v}</b></div>`;
            document.getElementById('eg-stats').innerHTML =
                row('Oynama süresi', h > 0 ? `${h} sa ${m} dk` : `${m} dk`) +
                row('Toplam hasat', (GAME.harvestCount || 0).toLocaleString('tr-TR')) +
                row('Arazi', GAME.totalCells) +
                row('Tesis seviyeleri toplamı', lv) +
                row('Tamamlanan iş', GAME.fixedQuestIndex) +
                row('Kasa', GAME.money.toLocaleString('tr-TR') + ' ' + COIN) +
                row('Tecrübe', GAME.xp.toLocaleString('tr-TR') + ' <svg class=ic><use href=#i-star></use></svg>');
            document.getElementById('endgame-screen').classList.add('open');
        }
        function closeEndScreen() { playSystemBeep('click'); document.getElementById('endgame-screen').classList.remove('open'); }

        // --- ÇİFTLİK SEVİYESİ: XP kazandıkça açık alan genişler ---
        // alan: [sol, üst, sağ, alt] kare sınırları (harita 32x32 kare)
        const FARM_AREAS = [
            { xp: 0,      alan: [9, 10, 23, 27] },
            { xp: 500,    alan: [8, 9, 24, 27] },
            { xp: 2000,   alan: [7, 8, 25, 27] },
            { xp: 6000,   alan: [6, 7, 26, 27] },
            { xp: 15000,  alan: [5, 6, 27, 28] },
            { xp: 32000,  alan: [4, 5, 28, 28] },
            { xp: 65000,  alan: [3, 4, 29, 29] },
            { xp: 120000, alan: [2, 3, 30, 30] },
            { xp: 220000, alan: [1, 1, 31, 31] },
            { xp: 400000, alan: [0, 0, 32, 32] }
        ];
        function farmLevelFor(xp) { let l = 1; FARM_AREAS.forEach((a, i) => { if (xp >= a.xp) l = i + 1; }); return l; }
        function areaText(l) { const a = FARM_AREAS[l - 1].alan; return `${a[2] - a[0]}x${a[3] - a[1]}`; }
        // Bildirimler sırayla görünür, üst üste binmez
        const toastQ = []; let toastOn = false;
        function toast(html) { if (toastQ.length < 5) toastQ.push(html); if (!toastOn) nextToast(); }
        function nextToast() { const h = toastQ.shift(); if (!h) { toastOn = false; return; } toastOn = true; const e = document.createElement('div'); e.className = 'toast'; e.innerHTML = h; document.body.appendChild(e); setTimeout(() => { e.classList.add('bye'); setTimeout(() => { e.remove(); nextToast(); }, 260); }, toastQ.length ? 1900 : 3400); }
        function checkFarmLevel() {
            const l = farmLevelFor(GAME.xp);
            if (l > GAME.areaLvl && !World.placing) {
                GAME.areaLvl = l; World.expand(FARM_AREAS[l - 1].alan); playSystemBeep('high'); saveGame();
                toast(`<b>Çiftlik Seviye ${l}</b>Arazin genişledi: ${areaText(l)} kare`);
            }
            const n = FARM_AREAS[GAME.areaLvl], p = FARM_AREAS[GAME.areaLvl - 1].xp;
            document.getElementById('farm-level').textContent = 'Seviye ' + GAME.areaLvl;
            document.getElementById('farm-level-bar').style.width = (n ? Math.max(0, Math.min(100, (GAME.xp - p) / (n.xp - p) * 100)) : 100) + '%';
        }
        // ============ YARDIMCILAR ============
        const HELPERS_DB = {
            ekici:      { name: 'Ekici', cost: 3000, desc: 'Boş ve temiz arazilere elindeki tohumları eker.' },
            toplayici:  { name: 'Toplayıcı', cost: 4000, desc: 'Olgunlaşan çilekleri toplar.' },
            temizlikci: { name: 'Temizlikçi', cost: 2500, desc: 'Ot ve zararlıları senin yerine temizler.' }
        };
        const HELPER_MAX = 5, HELPER_LEVEL = 2; // en yüksek seviye, gereken çiftlik seviyesi
        function digMs(o) { return OBSTACLES_DB[o.t].sn * 1000 * (perkOn('riza') ? 0.8 : 1) * (1 - 0.06 * getSkillLevel('dig_speed')); }
        function helperCost(t) { return Math.round(HELPERS_DB[t].cost * Math.pow(3.2, GAME.helpers[t] | 0) / 100) * 100; }
        function hireHelper(t) {
            const l = GAME.helpers[t] | 0, c = helperCost(t);
            if (l >= HELPER_MAX || GAME.areaLvl < HELPER_LEVEL || GAME.money < c) return playSystemBeep('error');
            addMoney(-c); GAME.helpers[t] = l + 1; playSystemBeep('high'); toast(l ? `<b>${HELPERS_DB[t].name} Sv. ${l + 1}</b>Artık daha hızlı` : `<b>${HELPERS_DB[t].name} işe başladı</b>Tarlada çalışıyor`); saveGame();
        }
        let helperMode = false; // yardımcı çalışırken ses ve titreşim yok, açık menü engellemez
        let curHelper = null;
        function helperDo(t, i, crew) {
            helperMode = true; curHelper = crew ? t : null;
            try {
                if (t === 'temizlikci') { const r = getCleanReward(); World.quiet(true); addXP(Math.round(r.xp * (1 + (crew ? eff(t, 'merak') : 0)))); addMoney(Math.round(r.money * (1 + (crew ? eff(t, 'titiz') : 0)))); trackQuest('clean_land', 1); setTileState(i, 2); World.quiet(false); updateUI(); }
                else handleCellClick(i, World.cell(i));
                if (crew) gainWork(t);
            } finally { helperMode = false; curHelper = null; }
        }

        // ============ EŞYALAR: hayvanlar ve süsler ============
        // puan: güzellik puanı, carp: her alışta fiyat katı, max: en fazla adet, chain: art arda konur
        const ITEMS_DB = {
            kovan:    { grup: 'hayvan', name: 'Arı Kovanı', cost: 6000, carp: 1.6, max: 6, lvl: 7, size: [1, 1], puan: 3, alan: 3, desc: '3 kare çevresindeki hasatlarda %15 ihtimalle +1 çilek.' },
            kumes:    { grup: 'hayvan', name: 'Tavuk Kümesi', cost: 4000, carp: 1.5, max: 3, lvl: 4, size: [2, 2], puan: 8, alan: 4, desc: 'Balıkla besle: tavuk yetiştirir, 4 kare çevredeki otları temizler.' },
            kedievi:  { grup: 'hayvan', name: 'Kedi Evi', cost: 3000, carp: 1.5, max: 3, lvl: 3, size: [2, 1], puan: 7, desc: 'Kedine isim ver, sev, besle. Karnı tokken kargaları kovalar.' },
            golet:    { grup: 'sera', name: 'Balık Göleti', cost: 9000, max: 1, lvl: 4, size: [3, 3], puan: 12, desc: 'Dört mini oyun. Balık tut, hayvanlarını besle.' },
            fidanlik: { grup: 'sera', name: 'Fidanlık', cost: 60000, max: 1, lvl: 7, size: [2, 2], puan: 10, desc: 'İki çileği çaprazla, yeni türler keşfet.' },
            mutfak:   { grup: 'sera', name: 'Usta Mutfağı', cost: 40000, max: 1, lvl: 6, size: [2, 2], puan: 10, desc: 'Ürünlerini birleştirip özel tatlar pişir, tezgâhta çok pahalıya sat.' },
            korkuluk: { grup: 'sera', name: 'Korkuluk', cost: 1500, carp: 1.3, max: 12, lvl: 3, size: [1, 1], puan: 2, alan: 3, desc: '3 kare çevresinde çilek %15 çabuk büyür, karga hiç konmaz.' },
            sera:     { grup: 'sera', name: 'Sera', cost: 8000, carp: 1.6, max: 6, lvl: 5, size: [2, 2], puan: 6, alan: 3, desc: 'Kışın 3 kare çevresindeki tarlalar yavaşlamaz.' },
            yol:      { grup: 'sus', name: 'Taş Yol', cost: 60, size: [1, 1], puan: 0.3, chain: true },
            cit:      { grup: 'sus', name: 'Çit', cost: 80, size: [1, 1], puan: 0.4, chain: true },
            ciceklik: { grup: 'sus', name: 'Çiçeklik', cost: 250, size: [1, 1], puan: 1.5, chain: true },
            bank:     { grup: 'sus', name: 'Bank', cost: 400, size: [1, 1], puan: 2 },
            lamba:    { grup: 'sus', name: 'Sokak Lambası', cost: 600, size: [1, 1], puan: 2.5, desc: 'Geceleri çevresini aydınlatır.' },
            kupa:     { grup: 'sus', name: 'Altın Kupa', cost: 0, get max() { return GAME.cups || 0; }, size: [1, 1], puan: 15, desc: 'Köy yarışını kazanana verilir.' },
            heykel:   { grup: 'sus', name: 'Altın Çilek Heykeli', cost: 5000, size: [1, 1], puan: 10 },
            cesme:    { grup: 'sus', name: 'Çeşme', cost: 12000, size: [2, 2], puan: 18 }
        };
        const ITEM_LIMIT = 150;
        const countItem = t => GAME.items.filter(i => i.t === t).length;
        function itemCost(t) { const d = ITEMS_DB[t]; return Math.round(d.cost * Math.pow(d.carp || 1, d.carp ? countItem(t) : 0) / 10) * 10; }
        function itemBlock(t) { const d = ITEMS_DB[t]; if (t === 'kupa' && countItem(t) >= d.max) return 'En fazla'; if (d.lvl && GAME.areaLvl < d.lvl) return `Seviye ${d.lvl} gerekli`; if ((d.max && countItem(t) >= d.max) || GAME.items.length >= ITEM_LIMIT) return 'En fazla'; return ''; }
        function startItem(t) { if (itemBlock(t) || GAME.money < itemCost(t)) return playSystemBeep('error'); World.startBuild('new:' + t); }
        function buyItem(t, pos) {
            const c = itemCost(t); if (itemBlock(t) || GAME.money < c) { playSystemBeep('error'); return null; }
            addMoney(-c); const it = { id: GAME.itemSeq = (GAME.itemSeq || 0) + 1, t, ...pos }; GAME.items.push(it); playSystemBeep('coin'); saveGame(); return it;
        }
        function sellItem(it) { const back = Math.floor(ITEMS_DB[it.t].cost / 2); GAME.items.splice(GAME.items.indexOf(it), 1); World.dropItem('it:' + it.id); GAME.money += back; playSystemBeep('coin'); toast(`<b>${ITEMS_DB[it.t].name} kaldırıldı</b>+${back.toLocaleString('tr-TR')} altın geri aldın`); updateUI(); saveGame(); }
        function tapItem(it, at) {
            if (it.t === 'fidanlik') { openFid(); if (fidReady()) fidOpen(); return; } if (it.t === 'mutfak') { if (chefReady()) { chefTakeAll(at); return; } return openChef(); } if (it.t === 'golet') return openFish(); if (it.t === 'kedievi') return openCat(it.id); if (it.t === 'kumes') { henGrow(it); return it.hs > 0 ? henTake(it, at) : feedItem(it, at); }
            playSystemBeep('click'); const s = { kovan: 'Vızzz', korkuluk: 'Çevresinde çilek %15 çabuk büyür' }[it.t]; if (s) floatAt(at, s);
        }
        // Güzellik: süsler siparişlerin ödemesini en fazla %10 artırır
        function beautyPoints() { return (perkOn('defne') ? 10 : 0) + GAME.items.reduce((a, i) => a + (ITEMS_DB[i.t] ? ITEMS_DB[i.t].puan : 0), 0); }
        function beautyBonus() { return Math.min(0.10, beautyPoints() * 0.001); }
        // Yakınlık: çevresinde en az 6 arazi olan tesis %10 hızlı üretir
        const NEAR_NEED = 6;
        function nearBonus(id) { return World.nearFields(id) >= NEAR_NEED ? 0.9 : 1; }

        // ============ KAMYON SİPARİŞİ ============
        const TRUCK_LEVEL = 6, TRUCK_STAY = 5 * 60000, TRUCK_GAP = 6 * 60000;
        function truckTick() {
            const now = Date.now(); if (GAME.areaLvl < TRUCK_LEVEL) return;
            if (!GAME.truck) GAME.truck = { on: false, next: now + 20000 };
            const q = GAME.truck;
            if (q.on && now >= q.until) return truckLeave(false);
            if (!q.on && now >= q.next) {
                const own = BUILDINGS_DB.filter(b => GAME.producers[b.id]).sort(() => Math.random() - 0.5).slice(0, 2);
                const items = [{ k: 'strawberry', n: Math.min(150, Math.max(15, Math.round(GAME.totalCells * 2.5))), have: 0 }].concat(own.map(b => ({ k: b.product, n: Math.round(3 + GAME.producers[b.id].level * 1.5), have: 0 })));
                const v = items.reduce((a, i) => a + i.n * itemValue(i.k), 0);
                GAME.truck = { on: true, until: now + TRUCK_STAY, items, reward: Math.round(v * .9 * (getSkillLevel('famous') ? 1.4 : 1) * (1 + RANKS_DB[GAME.rank].bonus) / 10) * 10, xp: Math.ceil(v * 0.015 + Math.sqrt(v) * 4) };
                toast('<b>Kamyon geliyor</b>Büyük siparişi süre bitmeden yükle'); playSystemBeep('high'); saveGame();
            }
        }
        function truckLoad(k) {
            const q = GAME.truck; if (!q || !q.on) return; const i = q.items.find(x => x.k === k), n = Math.min(i.n - i.have, GAME.inventory[k] || 0);
            if (n <= 0) return playSystemBeep('error'); GAME.inventory[k] -= n; i.have += n; playSystemBeep('coin'); if (q.items.every(x => x.have >= x.n)) truckLeave(true); updateUI(); saveGame();
        }
        function truckLeave(full) {
            const q = GAME.truck, next = Date.now() + TRUCK_GAP;
            if (full) { addMoney(q.reward); addXP(q.xp); GAME.stats.trucks++; raceHit('misafir'); trackQuest('sell_order', 15); toast(`<b>Kamyon yola çıktı</b>+${q.reward.toLocaleString('tr-TR')} altın, +${q.xp.toLocaleString('tr-TR')} XP`); playSystemBeep('high'); if (viewOpen('truck')) World.closeSheet(); }
            else { const v = Math.round(q.items.reduce((a, i) => a + i.have * itemValue(i.k), 0) * 0.6); if (v > 0) addMoney(v); toast(`<b>Kamyon gitti</b>${v > 0 ? `Yüklediklerin için +${v.toLocaleString('tr-TR')} altın` : 'Bir dahaki sefere yetiştir'}`); }
            GAME.truck = { on: false, next }; updateUI(); saveGame();
        }

        // ============ MEVSİMLER ============
        // buyume: büyüme süresi katı, odeme: sipariş ödemesi katı (hepsi = bütün ürünler)
        const SEASON_MS = 12 * 60000;
        const SEASONS = [
            { name: 'İlkbahar', icon: 'flower', buyume: 0.85, odeme: {}, txt: 'Çilekler %15 hızlı büyür, sık yağmur yağar.' },
            { name: 'Yaz', icon: 'sun', buyume: 1, odeme: { icecream: 1.15, juice: 1.15, strawberry_milk: 1.15 }, txt: 'Dondurma, meyve suyu ve çilekli süt %15 pahalıya satılır.' },
            { name: 'Sonbahar', icon: 'leaf', buyume: 1, odeme: { hepsi: 1.08 }, txt: 'Hasat şenliği: her şey %8 pahalıya satılır.' },
            { name: 'Kış', icon: 'snow', buyume: 1.5, odeme: { jam: 1.2, pie: 1.2 }, txt: 'Çilekler %50 yavaş büyür, sera çevresindekiler etkilenmez. Ot ve zararlı çıkmaz. Reçel ve turta %20 pahalıya satılır.' }
        ];
        function seasonIdx() { return Math.floor(Math.max(0, Date.now() - (GAME.yearStart || Date.now())) / SEASON_MS) % 4; }
        function seasonLeft() { return SEASON_MS - Math.max(0, Date.now() - GAME.yearStart) % SEASON_MS; }
        function seasonPay(type) { const o = SEASONS[seasonIdx()].odeme; return (o.hepsi || 1) * (o[type] || 1); }
        function seasonTick() {
            const s = seasonIdx(), d = SEASONS[s]; setHTML('season', `${svgI(d.icon)}<span>${d.name}</span>`);
            if (s === GAME.seasonSeen) return; GAME.seasonSeen = s; GAME.stats.seasons++; if (s === 3) rainSound(false);
            if (!(GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7)) { toast(`<b>${d.name} geldi</b>${d.txt}`); playSystemBeep('high'); } saveGame();
        }
        function showSeasons() { playSystemBeep('click'); const s = seasonIdx(); showModal('Mevsimler', `<p>${SEASONS[(s + 1) % 4].name} için kalan süre: <b>${sureYaz(seasonLeft())}</b></p>` + SEASONS.map((d, i) => `<div class="sea ${i === s ? 'now' : ''}">${svgI(d.icon)}<div><b>${d.name}</b>${d.txt}</div></div>`).join('')); }

        // ============ HAVA ============
        const RAIN_MS = 75000, RAIN_GROW = 0.7;
        function weatherTick() {
            const now = Date.now(); if (!GAME.weather || GAME.weather.until < now - 600000) GAME.weather = { rain: false, until: now + 240000 };
            if (now < GAME.weather.until) return; const rain = !GAME.weather.rain;
            GAME.weather = { rain, until: now + (rain ? RAIN_MS : (seasonIdx() === 0 ? 150000 : 300000) + Math.random() * 180000) }; const kar = seasonIdx() === 3; if (!kar) rainSound(rain);
            if (rain && !(GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7)) toast(kar ? '<b>Kar yağıyor</b>Çiftlik bembeyaz' : '<b>Yağmur başladı</b>Ektiğin çilekler %30 hızlı büyür');
        }
        function growMs(i) { const kd = GAME.farm[i] && KINDS[GAME.farm[i].kind], s = seasonIdx(), kis = s === 3 && !(kd && kd.mevsim === 3); return (buffOn('tarla') ? .5 : 1) * (World.nearItem('korkuluk', i) ? .85 : 1) * (seferOn('antalya') ? .92 : 1) * 8000 * (kd ? kd.sure : 1) * Math.pow(0.95, getSkillLevel('grow')) * (s === 3 && (!kis || World.nearItem('sera', i)) ? 1 : SEASONS[s].buyume) * (!kis && GAME.weather && GAME.weather.rain ? RAIN_GROW : 1); }
        let rainNode = null;
        function rainSound(on) {
            try {
                if (!on) { if (rainNode) { rainNode.g.gain.linearRampToValueAtTime(0, audioCtx.currentTime + 1.5); const n = rainNode; setTimeout(() => n.s.stop(), 1700); rainNode = null; } return; }
                if (rainNode || GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running') return;
                const b = audioCtx.createBuffer(1, audioCtx.sampleRate * 2, audioCtx.sampleRate), d = b.getChannelData(0); for (let i = 0; i < d.length; i++) d[i] = Math.random() * 2 - 1;
                const s = audioCtx.createBufferSource(), f = audioCtx.createBiquadFilter(), g = audioCtx.createGain(); s.buffer = b; s.loop = true; f.type = 'lowpass'; f.frequency.value = 1400; g.gain.setValueAtTime(0, audioCtx.currentTime); g.gain.linearRampToValueAtTime(0.035 * GAME.settings.sfxVol / 100, audioCtx.currentTime + 2); s.connect(f); f.connect(g); g.connect(audioCtx.destination); s.start(); rainNode = { s, g };
            } catch (_) { }
        }

        // ============ BAŞARIMLAR ============
        const ACH_DB = [
            { id: 'hasat', name: 'Çilek Avcısı', txt: '{n} hasat yap', val: () => GAME.harvestCount || 0, n: [50, 500, 5000] },
            { id: 'siparis', name: 'Pazarın Gözdesi', txt: '{n} ürün sat', val: () => Math.floor(GAME.stats.sold || 0), n: [100, 2000, 15000] },
            { id: 'engel', name: 'Yol Açan', txt: '{n} engel kaldır', val: () => GAME.stats.obstacles, n: [5, 25, 80] },
            { id: 'arazi', name: 'Toprak Sevdalısı', txt: '{n} arazin olsun', val: () => GAME.totalCells, n: [10, 40, 100] },
            { id: 'tesis', name: 'Sanayici', txt: '{n} tesis kur', val: () => Object.keys(GAME.producers).length, n: [1, 3, 6] },
            { id: 'seviye', name: 'Orman Bekçisi', txt: 'Çiftlik seviyesi {n} ol', val: () => GAME.areaLvl, n: [3, 6, 10] },
            { id: 'kamyon', name: 'Nakliyeci', txt: '{n} kamyon doldur', val: () => GAME.stats.trucks, n: [1, 10, 40] },
            { id: 'guzel', name: 'Bahçe Mimarı', txt: '{n} güzellik puanına ulaş', val: () => Math.floor(beautyPoints()), n: [10, 40, 100] },
            { id: 'mevsim', name: 'Dört Mevsim', txt: '{n} mevsim geçir', val: () => GAME.stats.seasons, n: [4, 12, 40] },
            { id: 'karga', name: 'Korkusuz', txt: '{n} karga kovala', val: () => GAME.stats.crows, n: [10, 60, 250] },
            { id: 'balik', name: 'Usta Balıkçı', txt: '{n} balık tut', val: () => GAME.stats.fish, n: [5, 40, 150] },
            { id: 'senlik', name: 'Şenlik Birincisi', txt: '{n} şenlik kazan', val: () => GAME.stats.fests, n: [1, 5, 15] },
            { id: 'melez', name: 'Melez Ustası', txt: '{n} yeni çilek türü bul', val: () => GAME.mel ? Object.keys(GAME.mel.found).length : 0, n: [1, 4, 7] },
            { id: 'kupa', name: 'Yarış Şampiyonu', txt: 'Köy yarışında {n} kupa kazan', val: () => GAME.cups | 0, n: [1, 3, 8] },
            { id: 'sefer', name: 'Çilek Yolu', txt: '{n} sefer tamamla', val: () => GAME.sefer ? GAME.sefer.tot : 0, n: [1, 4, 8] },
            { id: 'asci', name: 'Usta Aşçı', txt: '{n} porsiyon özel tat pişir', val: () => GAME.chef.tot, n: [6, 60, 250] },
            { id: 'dost', name: 'Köyün Sevgilisi', txt: '{n} dostluk kalbi topla', val: () => heartSum(), n: [5, 15, 25] },
            { id: 'ekip', name: 'İyi Patron', txt: 'Yardımcı seviyelerin toplamı {n} olsun', val: () => Object.values(GAME.helpers).reduce((a, b) => a + b, 0), n: [1, 6, 15] }
        ];
        const ACH_GOLD = [200, 5000, 50000], ACH_XP = [100, 800, 5000];
        function achReady(a) { const s = GAME.ach[a.id] | 0; return s < 3 && a.val() >= a.n[s]; }
        function claimAch(id) { const a = ACH_DB.find(x => x.id === id), s = GAME.ach[id] | 0; if (!achReady(a)) return; GAME.ach[id] = s + 1; addMoney(ACH_GOLD[s]); addXP(ACH_XP[s]); playSystemBeep('high'); toast(`<b>${a.name}</b>+${ACH_GOLD[s].toLocaleString('tr-TR')} altın, +${ACH_XP[s].toLocaleString('tr-TR')} XP`); renderPanels(); saveGame(); }

        // ============ GÜNLÜK ÖDÜL ============
        const DAILY = [{ m: 5 }, { m: 8, seed: 5 }, { m: 15 }, { m: 16, seed: 10 }, { m: 24 }, { m: 26, seed: 20 }, { m: 55, seed: 20 }];
        const dayKey = d => `${d.getFullYear()}-${d.getMonth() + 1}-${d.getDate()}`;
        function checkDaily() {
            const now = new Date(), today = dayKey(now); if (!GAME.daily) { if (guiding() || GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7 || (GAME.tutorialStep === 0 && GAME.fixedQuestIndex === 0)) return; GAME.daily = { d: '', s: 0 }; } if (GAME.daily.d === today) return;
            const y = new Date(now); y.setDate(y.getDate() - 1); const s = GAME.daily.d === dayKey(y) ? GAME.daily.s % 7 : 0, amt = r => Math.round(marketBase() * r.m / 10) * 10;
            whenFree(() => GAME.daily.d === today ? 0 : showModal('Günlük Ödül', `<p>Her gün gel, ödül büyüsün.</p><div class="daily">${DAILY.map((r, i) => `<div class="${i < s ? 'got' : i === s ? 'now' : ''}"><small>${i + 1}. gün</small>${COIN}<b>${fmtN(amt(r))}</b>${r.seed ? `<small>+${r.seed} tohum</small>` : ''}</div>`).join('')}</div>`, [{ text: 'Ödülü Al', bg: '#3d9142', fn: () => { if (GAME.daily.d === today) return; const r = DAILY[s]; GAME.daily = { d: today, s: s + 1 }; addMoney(amt(r)); GAME.inventory.seed += r.seed || 0; playSystemBeep('high'); updateUI(); saveGame(); } }]));
        }
        function whenFree(fn) { if (document.getElementById('custom-modal').classList.contains('open') || document.getElementById('endgame-screen').classList.contains('open')) return setTimeout(() => whenFree(fn), 700); fn(); }

        // ============ ÇİLEK TÜRLERİ ============
        // sure: büyüme süresi katı, deger: pazar taban fiyatının katı, tohum: tohum fiyatı katı, mevsim: sevdiği mevsim (+1 çilek)
        const KINDS = {
            dag:   { name: 'Dağ Çileği', sure: 2, deger: 2.8, tohum: 0.7, mevsim: 2, lvl: 6, desc: 'Küçük ama kokulu.' },
            beyaz: { name: 'Beyaz Çilek', sure: 3, deger: 5, tohum: 1.3, mevsim: 3, lvl: 7, desc: 'Soğuğa dayanır, kışın yavaşlamaz.' },
            altin: { name: 'Altın Çilek', sure: 7, deger: 15, tohum: 4, mevsim: 1, dost: ['cemile', 4], desc: 'Zehra Nine\'nin efsane çileği.' },
            yaban:   { name: 'Yaban Yakutu', sure: 3, deger: 7, tohum: 1.4, mevsim: 2, kat: 2, mel: ['cilek', 'dag'], ip: 'Bahçe ile yamaç bir araya gelirse', desc: 'Dağın kokusu, bahçenin tadı.' },
            inci:    { name: 'Pembe İnci', sure: 3, deger: 10, tohum: 2, mevsim: 0, kat: 2, mel: ['cilek', 'beyaz'], ip: 'Kırmızı ile beyazın arası', desc: 'Şeker gibi tatlı, inci gibi parlak.' },
            ayaz:    { name: 'Ayaz Çileği', sure: 4, deger: 15, tohum: 3, mevsim: 3, kat: 2, mel: ['dag', 'beyaz'], ip: 'Soğuğu seven iki komşu', desc: 'Buz mavisi, kışın yavaşlamaz.' },
            mercan:  { name: 'Mercan Çileği', sure: 5, deger: 24, tohum: 5, mevsim: 1, kat: 3, mel: ['yaban', 'inci'], ip: 'İki genç melez tanışırsa', desc: 'Turuncu ile pembe arasında, yazın coşar.' },
            bal:     { name: 'Bal Çileği', sure: 6, deger: 36, tohum: 7, mevsim: 2, kat: 3, mel: ['cilek', 'altin'], ip: 'Altının yanına en sade olanı koy', desc: 'Bal gibi akar, arılar bayılır.' },
            gece:    { name: 'Gece Moru', sure: 7, deger: 52, tohum: 10, mevsim: 3, kat: 3, mel: ['ayaz', 'mercan'], ip: 'Buzun mavisi ile denizin turuncusu', desc: 'Koyu mor, ay ışığında parlar.' },
            hanedan: { name: 'Hanedan Çileği', sure: 10, deger: 130, tohum: 22, mevsim: 1, kat: 4, mel: ['altin', 'gece'], ip: 'En parlak ile en karanlık', desc: 'Yalnız senin çiftliğinde yetişir.' }
        };
        for (const k in KINDS) if (KINDS[k].mel) VALUE_MULT[k] = KINDS[k].deger;
        // ============ REHBER: Cemile Teyze ilk dakikaları oynatarak öğretir, sonra yeni şeyler açıldıkça kısa ipuçları gelir ============
        const G_JOBS = 8, G_END = 99, guiding = () => GAME.guide < G_END, sheetOn = () => document.body.classList.contains('sheet-open'), $id = i => document.getElementById(i), lblEl = i => World.labelEl(i);
        const G_DOT = [0, 0, 1, 2, 3, 3, 4, 5, 6], GUIDE = [
            { t: '', on: () => { const story = () => dialog(STORY_INTRO, null, () => { GAME.flags.storyIntro = true; if (GAME.guide === 0) guideGo(1); }); GAME.flags.made ? story() : openMaker(story); }, ok: () => false },
            { t: 'Şu tarlayı otlar basmış. Dokun, temizleyelim.', at: () => World.cell(0), ok: () => GAME.farm[0].state !== 1, on: () => World.focusTile(0) },
            { t: 'Tertemiz oldu. Bir daha dokun, tohum ek.', at: () => World.cell(0), ok: () => GAME.farm[0].state > 2 },
            { t: () => GAME.farm[0].state === 4 ? 'Oldu bile! Dokun, topla.' : 'Birkaç saniyede büyür. Bekleyelim.', at: () => GAME.farm[0].state === 4 ? World.cell(0) : null, ok: () => GAME.harvestCount > 0 },
            { t: 'Ellerine sağlık! Al, 9 çilek de benden. Pazara dokun, satalım.', at: () => lblEl('market'), on: () => { if (!GAME.flags.gGift) { GAME.flags.gGift = 1; GAME.inventory.strawberry += 9; } if (!GAME.stall.s[0].k) GAME.stall.s[0].k = 'strawberry'; World.flyObj('market'); updateUI(); }, ok: () => viewOpen('orders') },
            { t: 'Çileklerini rafa koy. Kaç tane olacağını sen seçersin.', at: () => viewOpen('orders') ? $id('sg0') : lblEl('market'), ok: () => GAME.stall.s[0].n > 0 || GAME.stall.cash > 0 },
            { t: () => GAME.stall.cash > 0 ? 'Satıldı! Altınlar kasada birikir. Topla.' : 'Köylü geliyor, biraz bekle.', at: () => GAME.stall.cash > 0 ? (viewOpen('orders') ? $id('cs-b') : lblEl('market')) : null, ok: () => (GAME.jobs.jc.kasa || 0) > 0 },
            { t: () => World.placing ? 'Çimende boş bir yere dokun, tarlan oraya kurulsun.' : viewOpen('shop') ? 'Bu düğmeye dokun, araziyi al.' : 'Tek tarla yetmez. Malzemeye dokun, yeni arazi alalım.', at: () => World.placing ? null : viewOpen('shop') ? $id('btn-land') : $id('btn-shop'), on: () => { World.closeSheet(); World.focusTile(0); if (GAME.money < landCost) GAME.money = landCost; updateUI(); }, ok: () => GAME.totalCells > 1 },
            { t: 'Köylüler sana iş verir. Beş işi bitir, sandık aç. Şeride dokun, bak.', at: () => $id('quest-line'), on: () => { World.cancelPlace(); World.closeSheet(); }, ok: () => viewOpen('jobs') }
        ];
        // yeni bir şey açılınca bir kez gösterilen ipuçları
        const HINTS = [
            ['arazi', 'cemile', 'Altınını araziye yatır, tarlan büyüsün. İlk 5 arazi hemen açık.', () => $id('btn-shop'), () => GAME.totalCells < 5 && GAME.money >= landCost && GAME.jobs.done >= 1],
            ['fabrika', 'cemile', 'Reçel Fabrikası kurabilirsin! Tesis düğmesine dokun. Reçel, çilekten çok daha pahalıya satılır.', () => $id('btn-build'), () => !GAME.producers.jam_factory && GAME.money >= BUILDINGS_DB[0].cost && GAME.xp >= 300],
            ['uret', 'cemile', 'Fabrikan hazır! Turuncu oka dokun, çilekler reçel olsun.', () => World.makeEl('jam_factory'), () => GAME.producers.jam_factory && makeState('jam_factory') === 'make'],
            ['topla', 'cemile', 'Reçelin hazır. Üstündeki baloncuğa dokunup çantana al.', () => World.popEl('jam_factory'), () => GAME.producers.jam_factory && popState('jam_factory')],
            ['recel', 'cemile', 'Reçeli de tezgâha koy. Boş rafa dokunup ürünü seçersin.', () => lblEl('market'), () => GAME.inventory.jam >= 3 && !GAME.stall.s.some(s => s.k === 'jam' && s.n > 0)],
            ['canta', 'cemile', 'Topladığın her şey çantanda. Buradan bakabilirsin.', () => $id('bag-chip'), () => GAME.harvestCount >= 15],
            ['engel', 'riza', 'Taşa, ağaca, kütüğe dokun, baltanı alıp kaldır. Üstüne dokundukça daha hızlı vurursun.', null, () => isMet('riza') && GAME.stats.obstacles < 1],
            ['ekip', 'riza', 'Yalnız yorulma. Ekip düğmesinden yardımcı tut, senin yerine eksin toplasın.', () => $id('btn-crew'), () => GAME.areaLvl >= HELPER_LEVEL && !Object.values(GAME.helpers).some(v => v > 0) && Object.keys(HELPERS_DB).some(t => GAME.money >= helperCost(t))],
            ['beceri', 'cemile', 'Bilgi Ağacında bir beceri seçebilirsin. Her basamakta iki yoldan biri senin.', () => lblEl('tree'), () => SK12.some(n => skState(n) === 'can')],
            ['rutbe', 'cemile', 'Rütbe atlayabilirsin! Altınına dokun. Yeni rütbe yeni tesis demek.', () => $id('money-container'), () => rankUpReady()],
            ['yukselt', 'riza', 'Reçel Fabrikasını yükselt. Daha hızlı üretir, daha az malzeme harcar.', () => lblEl('jam_factory'), () => { const d = GAME.producers.jam_factory; return d && d.level === 1 && !d.upgrading && GAME.money >= upMoney(BUILDINGS_DB[0], 1) * 1.5 && GAME.inventory.jam >= 4 && GAME.inventory.strawberry >= 50; }],
            ['tezgahtar', 'cemile', 'Tezgâhtar tutarsan raflar sen yokken de dolar. Pazarda en altta.', () => lblEl('market'), () => GAME.areaLvl >= 3 && !GAME.stall.auto && GAME.money >= AUTO_COST * 1.6],
            ['yaris', 'defne', 'Haftalık köy yarışı başladı! Kaçıncı olduğuna bak.', () => $id('btn-koy'), () => !!GAME.race && raceOpen()],
            ['tuccar', 'cemile', 'Gezgin tüccar uğramaya başladı. Süt, un, şeker ondan alınır.', () => lblEl('merchant'), () => World.merchantOpen() && merchantState === 'here'],
            ['mutfak', 'cemile', 'Usta Mutfağını kurabilirsin. İki ürünü birleştirip çok pahalı tatlar yaparız.', () => $id('btn-build'), () => !countItem('mutfak') && !itemBlock('mutfak') && GAME.money >= itemCost('mutfak') && !dishLock('tatli')],
            ['fidanlik', 'nuri', 'Fidanlıkta iki çileği çaprazlayıp yeni tür bulabilirsin. Tesis bölümünde.', () => $id('btn-build'), () => !countItem('fidanlik') && !itemBlock('fidanlik') && GAME.money >= itemCost('fidanlik')],
            ['sefer', 'nuri', 'Kervanın hazır. Sefer düğmesinden şehirlere mal gönder.', () => $id('btn-sefer'), () => seferOpen() && GAME.money >= 5e5]
        ];
        const CO = { h: null, last: 0, el: null };
        function guideInit() {
            GAME.hints = GAME.hints || {}; if (GAME.guide === undefined) { const eski = GAME.harvestCount > 0 || GAME.farm.length > 1 || GAME.totalCells > 1; GAME.guide = eski ? (GAME.fixedQuestIndex >= 6 || GAME.harvestCount > 30 ? G_END : G_JOBS) : 0; if (GAME.harvestCount > 100) for (const h of HINTS) if (!['yaris', 'mutfak', 'fidanlik', 'sefer', 'tezgahtar'].includes(h[0])) GAME.hints[h[0]] = 1; }
            if (GAME.fixedQuestIndex < 6 || GAME.tutorialStep < 10) { GAME.tutorialStep = 10; GAME.fixedQuestIndex = Math.max(6, GAME.fixedQuestIndex); GAME.activeQuest = null; } if (guiding()) { GAME.flags.tips3d = true; GAME.flags.tipsOb = true; }
        }
        function guideGo(n) { GAME.guide = n; CO.st = 0; saveGame(); if (n >= GUIDE.length) guideEnd(); else { const s = GUIDE[n]; if (s.on) s.on(); guideTick(); } }
        function guideEnd(skip) { GAME.guide = G_END; coachHide(); const m = 150; addMoney(m); GAME.inventory.seed += 10; if (skip) { GAME.flags.storyIntro = GAME.flags.storyIntro || false; if (!GAME.flags.gGift) { GAME.flags.gGift = 1; GAME.inventory.strawberry += 9; } } CO.last = Date.now() + (skip ? 4000 : -15000); toast(`<b>${skip ? 'Öğretici geçildi' : 'İşi öğrendin'}</b>+${m} altın, +10 tohum. Sıradaki hedefin solda yazıyor`); playSystemBeep('high'); updateUI(); saveGame(); }
        function guideSkip() { playSystemBeep('click'); World.cancelPlace(); World.closeSheet(); guideEnd(true); }
        function hintDone() { if (!CO.h) return; GAME.hints[CO.h[0]] = 1; CO.h = null; CO.last = Date.now(); playSystemBeep('click'); coachHide(); saveGame(); }
        function coachHide() { $id('coach').className = ''; $id('coach-p').style.display = 'none'; if (CO.el) { CO.el.classList && CO.el.classList.remove('co-f'); CO.el = null; } }
        function coachShow(who, t, el, btn, gi) {
            const c = $id('coach'); setHTML('coach', `<img alt="" src="${face(who)}"><div><b>${FRIENDS_DB[who].name}</b><p>${t}</p>${gi ? `<div class="co-d">${[0, 1, 2, 3, 4, 5, 6].map(i => `<i class="${i < G_DOT[gi] ? 'd' : i === G_DOT[gi] ? 'n' : ''}"></i>`).join('')}</div>` : ''}</div>${btn}`); if (CO.el && CO.el !== el && CO.el.classList) CO.el.classList.remove('co-f'); CO.el = el || null; let up = false; const p = $id('coach-p');
            if (el) { let r = el.getBoundingClientRect(); if (el.closest && el.closest('#sheet-body') && (r.bottom > innerHeight - 20 || r.top < 130)) { el.scrollIntoView({ block: 'center' }); r = el.getBoundingClientRect(); } const vis = r.width > 0 && r.bottom > 0 && r.top < innerHeight && r.right > 0 && r.left < innerWidth; if (vis) { if (el.classList && !el.isTile) el.classList.add('co-f'); const x = Math.max(26, Math.min(innerWidth - 26, r.left + r.width / 2)), dn = !el.isTile && r.top < (document.body.classList.contains('yt') ? 96 : 170); p.style.display = 'block'; p.className = dn ? 'dn' : ''; p.style.transform = `translate(${x}px,${el.isTile ? r.top + r.height * .62 : dn ? r.bottom + 4 : r.top - 4}px)`; up = r.top + r.height / 2 > innerHeight * .5; } else p.style.display = 'none'; } else p.style.display = 'none';
            c.className = 'on ' + (up ? 'up' : 'lo') + (sheetOn() ? ' sh' : '');
        }
        function guideTick() {
            { const c = document.body.classList; c.toggle('guiding', guiding()); c.toggle('g-shop', GAME.guide === 7); }
            if ($id('splash-screen') && $id('splash-screen').style.display !== 'none') return; const modal = $id('custom-modal').classList.contains('open');
            if (guiding()) { if (dlgOpen() || modal || MK.on) return coachHide(); let s = GUIDE[GAME.guide]; if (!s) return; if (!CO.st) { CO.st = 1; if (s.on) s.on(); if (GAME.guide === 0) return; } if (s.ok()) return guideGo(GAME.guide + 1); const t = typeof s.t === 'function' ? s.t() : s.t; if (t) coachShow('cemile', t, s.at && s.at(), '<button class="co-x" onclick="guideSkip()">Atla</button>', GAME.guide); return; }
            if (CO.h) { if (CO.h[4]() && !modal && !dlgOpen() && !World.placing && !CT.on && !fish) { if (sheetOn()) { GAME.hints[CO.h[0]] = 1; CO.h = null; CO.last = Date.now(); return coachHide(); } return coachShow(CO.h[1], CO.h[2], CO.h[3] && CO.h[3](), '<button class="co-k" onclick="hintDone()">Tamam</button>'); } if (!CO.h[4]()) { GAME.hints[CO.h[0]] = 1; CO.h = null; CO.last = Date.now(); } return coachHide(); }
            if (Date.now() - CO.last < 20000 || !isFree() || modal) return; const h = HINTS.find(q => !GAME.hints[q[0]] && q[4]()); if (h) { CO.h = h; playSystemBeep('normal'); if (h[0] === 'uret' || h[0] === 'topla' || h[0] === 'yukselt') World.flyObj('jam_factory'); else if (h[0] === 'recel' || h[0] === 'tezgahtar') World.flyObj('market'); else if (h[0] === 'beceri') World.flyObj('tree'); }
        }

        // ============ ENGEL KALDIRMA (elle) ============
        const OB_HIT = { cali: 4, tas: 8, kutuk: 10, kalas: 12, agac: 18, kaya: 34, hazine: 7 };
        const obNeed = o => Math.max(2, Math.round(OB_HIT[o.t] * digMs(o) / (OBSTACLES_DB[o.t].sn * 1000)));
        function obDone(o) {
            const d = OBSTACLES_DB[o.t], at = World.obRect(o); World.removeOb(o); addXP(d.xp); if (o.t === 'hazine') openChest(at, o.cx, o.cz); else { let txt = `+${d.xp} XP`; const luck = Math.random(); GAME.stats.obstacles++; digFind(at); if (luck < .35 || getSkillLevel('dig2')) { const m = Math.max(obstacleCost(o), marketBase() * 2); addMoney(m); txt += `, +${m} altın`; } floatAt(at, txt); playSystemBeep('high'); } updateUI(); saveGame();
        }
        function chop(rock) { try { if (GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running') return; const g = audioCtx.createGain(), t = audioCtx.currentTime + .005; g.gain.value = GAME.settings.sfxVol / 100 * .5; g.connect(audioCtx.destination); if (rock) { vNoise(audioCtx, g, t, .05, 4200, 2600, 3, 1.6); const s = audioCtx.createOscillator(), e = audioCtx.createGain(); s.frequency.value = 1750 + Math.random() * 300; e.gain.setValueAtTime(.16, t); e.gain.exponentialRampToValueAtTime(.001, t + .16); s.connect(e); e.connect(g); s.start(t); s.stop(t + .18); } else { vNoise(audioCtx, g, t, .09, 620, 260, 1.2, 3); vNoise(audioCtx, g, t, .03, 2200, 1500, 1.5, 1.2); } } catch (_) {} }
        // haritadaki kedinin sesi; odadaki sesle aynı ton
        function catVoice(it, k) { try { if (!it || CT.on || !VOICE[k] || GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running') return; const g = audioCtx.createGain(); g.gain.value = GAME.settings.sfxVol / 100 * .26; g.connect(audioCtx.destination); VOICE[k](audioCtx, g, audioCtx.currentTime + .01, catTone(it)); } catch (_) {} }
        function catMet(it) { if (Date.now() - (it.met || 0) < 300000) return; it.met = Date.now(); catLove(it, 1); saveGame(); }
        // ============ ÇİFTÇİNİ OLUŞTUR ============
        const YUZ = { sade: 'Sade', cil: 'Çilli', biyik: 'Bıyık', pala: 'Pala bıyık', sakal: 'Sakal', kirpik: 'Kirpik' }, BOY = ['Kısa', 'Orta', 'Uzun'], YAPI = ['İnce', 'Orta', 'Geniş'];
        const MK = { on: false, tab: 'yuz', yaw: 0, cb: null }, hexC = v => '#' + v.toString(16).padStart(6, '0');
        const swRow = c => `<div class="mk-r"><b>${COLORS[c][0]}</b><div class="sw">${COLORS[c][1].map((v, i) => `<button aria-label="${COLORS[c][0]} ${i + 1}" class="${GAME.look[c] === i ? 'on' : ''}" style="--c:${hexC(v)}" onclick="mkSet('${c}',${i})"></button>`).join('')}</div></div>`;
        const chRow = (n, c, L) => `<div class="mk-r"><b>${n}</b><div class="mk-c">${L.map(([k, t]) => `<button aria-pressed="${GAME.look[c] === k}" onclick="mkSet('${c}',${typeof k === 'number' ? k : `'${k}'`})">${t}</button>`).join('')}</div></div>`;
        function lookFix() { const L = GAME.look; if (L.yuz === undefined) L.yuz = 'sade'; if (L.boy === undefined) L.boy = 1; if (L.yapi === undefined) L.yapi = 1; if (L.ad === undefined) L.ad = ''; }
        function openMaker(cb) { lookFix(); Object.assign(MK, { on: true, tab: 'yuz', yaw: 0, cb, key: '' }); World.closeSheet(); document.body.classList.add('making'); document.getElementById('maker').classList.add('open'); renderMaker(); }
        function mkSet(c, v) { GAME.look[c] = v; playSystemBeep('click'); if (c !== 'ad') renderMaker(); }
        function mkTab(t) { MK.tab = t; playSystemBeep('click'); renderMaker(); }
        function mkTurn(d) { MK.yaw = (MK.yaw + d + 8) % 8; renderMaker(); }
        function mkRandom() { const r = n => Math.floor(Math.random() * n), L = GAME.look, p = a => a[r(a.length)]; Object.assign(L, { yuz: p(Object.keys(YUZ)), sac: p(['kisa', 'uzun', 'topuz', 'orgu']), boy: r(3), yapi: r(3), sapka: p(['hasir', 'hasir', 'yok']) }); for (const c in COLORS) L[c] = r(COLORS[c][1].length); playSystemBeep('normal'); renderMaker(); }
        function renderMaker() {
            if (!MK.on) return; const L = GAME.look, key = JSON.stringify(L) + MK.yaw; if (MK.key !== key) { MK.key = key; MK.img = World.farmerShot(L, MK.yaw * Math.PI / 4 - .3); }
            const T = [['yuz', 'Yüz'], ['sac', 'Saç'], ['vucut', 'Vücut'], ['giysi', 'Giysi']], hats = Object.keys(WEAR.sapka.l).filter(k => wearOpen('sapka', k)).map(k => [k, WEAR.sapka.l[k][0]]);
            const body = MK.tab === 'yuz' ? chRow('Yüz', 'yuz', Object.entries(YUZ)) + swRow('ten') : MK.tab === 'sac' ? chRow('Saç', 'sac', Object.keys(WEAR.sac.l).map(k => [k, WEAR.sac.l[k][0]])) + swRow('sacR') : MK.tab === 'vucut' ? chRow('Boy', 'boy', BOY.map((n, i) => [i, n])) + chRow('Yapı', 'yapi', YAPI.map((n, i) => [i, n])) : chRow('Şapka', 'sapka', hats) + swRow('ust') + swRow('alt');
            setHTML('mk-pic', `<img alt="Çiftçin" src="${MK.img}">`); setHTML('mk-tabs', T.map(([k, n]) => `<button aria-pressed="${MK.tab === k}" onclick="mkTab('${k}')">${n}</button>`).join('')); setHTML('mk-body', body); const i = document.getElementById('mk-ad'); if (document.activeElement !== i) i.value = L.ad || ''; document.getElementById('mk-ok').textContent = MK.cb ? 'Çiftliğe başla' : 'Tamam';
        }
        function mkDone() { if (!MK.on) return; GAME.look.ad = String(document.getElementById('mk-ad').value).trim().slice(0, 14); MK.on = false; GAME.flags.made = true; document.body.classList.remove('making'); document.getElementById('maker').classList.remove('open'); playSystemBeep('high'); delete FACES.ben; World.dressFarmer(); mePic(); saveGame(); const c = MK.cb; MK.cb = null; if (c) c(); else if (viewOpen('wear')) renderWear(); }
        function mePic() { const e = document.getElementById('me-pic'); if (!e || !GAME.world) return; lookFix(); setHTML('me-pic', `<img alt="Çiftçin" src="${face('ben')}"><b>${esc(GAME.look.ad || 'Çiftçi')}</b>`); }
        // ============ YATAY OYUN ============
        function layoutMode() { document.body.classList.toggle('yt', innerWidth > innerHeight * 1.05); document.body.classList.toggle('dik', innerWidth <= innerHeight * 1.05 && matchMedia('(pointer: coarse)').matches && !layoutMode.skip); }
        async function goWide() { playSystemBeep('click'); const d = document.documentElement; try { if (!document.fullscreenElement && d.requestFullscreen) await d.requestFullscreen({ navigationUI: 'hide' }); } catch (_) {} try { await screen.orientation.lock('landscape'); } catch (_) { if (innerWidth <= innerHeight) document.getElementById('rot-m').textContent = 'Bu telefon kendisi çevirmiyor. Ekran döndürme kilidini kapatıp telefonu yan tut.'; } setTimeout(layoutMode, 300); }
        function stayTall() { layoutMode.skip = 1; playSystemBeep('click'); layoutMode(); }
        addEventListener('resize', layoutMode); layoutMode();

        // ============ BİLDİRİMLER: kurulabilen tesis ve alınabilen arazi ============
        const canBuildList = () => BUILDINGS_DB.filter(b => !GAME.producers[b.id] && GAME.rank >= b.rank && GAME.money >= b.cost && GAME.xp >= b.xp && (!b.buildItem || (GAME.inventory[b.buildItem] || 0) >= b.buildAmt));
        const canItemList = () => ['mutfak', 'fidanlik'].filter(t => !countItem(t) && !itemBlock(t) && GAME.money >= itemCost(t));
        function canLandN() { let n = 0, c = landCost, m = GAME.money; const left = getMaxLand() - GAME.totalCells; while (n < left && m >= c && n < 99) { m -= c; c = Math.floor(c * 1.08); n++; } return n; }
        const badge = (id, n) => { const e = document.getElementById(id); if (!e) return; if (n > 0) e.dataset.n = n > 9 ? '9+' : n; else delete e.dataset.n; };
        let landSeen = 0;
        function notifyTick() {
            if (guiding() || !GAME.world) { badge('btn-build', 0); badge('btn-shop', 0); return; } const B = canBuildList(), I = canItemList(), n = canLandN(); badge('btn-build', B.length + I.length); landSeen = viewOpen('shop') ? n : Math.min(landSeen, n); badge('btn-shop', n > landSeen ? n : 0); setGoal(); // görülen sayı bir daha uyarı olmaz
            const T = GAME.told = GAME.told || {}; if (!isFree()) return; const b = B.find(b => !T[b.id]), i = I.find(t => !T[t]);
            if (b || i) { const N = [...B.filter(b => !T[b.id]).map(b => b.name), ...I.filter(t => !T[t]).map(t => ITEMS_DB[t].name)]; for (const b of B) T[b.id] = 1; for (const t of I) T[t] = 1; playSystemBeep('high'); return toast(`<b>${N.length > 1 ? `${N.length} yeni yapı` : N[0]} kurabilirsin</b>Tesis düğmesine dokun`); }
            if (n > 0) { if (!T.land || GAME.totalCells >= 5 && T.landAt !== getMaxLand() && Date.now() - T.land > 120000) { T.land = Date.now(); T.landAt = getMaxLand(); playSystemBeep('high'); toast(`<b>${n > 1 ? `${n} yeni arazi alabilirsin` : 'Yeni arazi alabilirsin'}</b>Malzeme düğmesine dokun`); } }
        }
        // sıradaki hedef: ekranda hep duran küçük kart
        function goalNow() {
            const jam = GAME.producers.jam_factory, F = GAME.flags; if (!jam && GAME.totalCells < 3) return ['land', 'Üç tarlan olsun', `${GAME.totalCells}/3 tarla`, "openShop('shop')", GAME.totalCells / 3];
            if (jam && !F.gJam) { if ((GAME.inventory.jam || 0) > 0) F.gJam = 1; else return ['jam', 'İlk reçelini yap', makeState('jam_factory') === 'busy' ? 'Kaynıyor' : jam.storage > 0 ? 'Hazır, topla' : 'Turuncu oka dokun', "World.openObj('jam_factory')", makeState('jam_factory') === 'busy' ? .6 : 0]; }
            if (jam && !F.gSold) { if (GAME.stall.s.some(s => s.k === 'jam' && s.n > 0) || GAME.xp > 4000) F.gSold = 1; else return ['jam', 'Reçeli tezgâha koy', 'Pazara dokun', "World.openObj('market')", .5]; }
            const b = BUILDINGS_DB.find(b => !GAME.producers[b.id]); if (!b) return null; const go = "openShop('build')", f = (a, n, t) => `${fmtN(Math.min(a, n))}/${fmtN(n)} ${t}`;
            if (GAME.rank < b.rank) return ['rank', b.name + ' için', `Önce ${RANKS_DB[b.rank].name} ol`, "document.getElementById('money-container').click()", Math.min(1, GAME.money / RANKS_DB[b.rank].cost, GAME.xp / Math.max(1, RANKS_DB[b.rank].xp))];
            const L = [[GAME.xp, b.xp, 'XP'], [b.buildItem ? GAME.inventory[b.buildItem] || 0 : 1, b.buildItem ? b.buildAmt : 1, b.buildItem ? ITEMS_INFO[b.buildItem].name : ''], [GAME.money, b.cost, 'altın']].filter(q => q[1] > 0); const w = L.reduce((a, q) => q[0] / q[1] < a[0] / a[1] ? q : a), ok = w[0] >= w[1];
            return ['build', b.name, ok ? 'Hazır, kur' : f(w[0], w[1], w[2]), go, Math.min(1, w[0] / w[1])];
        }
        function setGoal() { const g = goalNow(), e = document.getElementById('goal'); if (!e || uiPressed) return; e.style.display = g ? '' : 'none'; if (!g) return; e.classList.toggle('ok', g[4] >= 1); e.setAttribute('onclick', `playSystemBeep('click');${g[3]}`); setHTML('goal', `${svgI({ land: 'land', jam: 'jam', rank: 'crown', build: 'factory' }[g[0]])}<span><em>Hedef</em><b>${g[1]}</b><small>${g[2]}</small><i><s style="width:${Math.round(g[4] * 100)}%"></s></i></span>`); }
        // ============ AYARLAR ============
        function setRange(e) { e.style.setProperty('--v', (e.value - e.min) / (e.max - e.min) * 100 + '%'); }
        function setMute(t) { const e = document.getElementById('range-' + t), v = +e.value; if (v > 0) { e.dataset.old = v; e.value = 0; } else e.value = e.dataset.old || 50; updateSetting(t, e.value); setRange(e); playSystemBeep('click'); renderSet(); }
        function setGfx(v) { document.getElementById('sel-gfx').value = v; updateSetting('gfx', v); playSystemBeep('click'); renderSet(); saveGame(); }
        async function setFull() { playSystemBeep('click'); try { if (document.fullscreenElement) await document.exitFullscreen(); else await document.documentElement.requestFullscreen({ navigationUI: 'hide' }); } catch (_) { toast('<b>Tam ekran açılamadı</b>Bu tarayıcı izin vermiyor'); } setTimeout(renderSet, 250); }
        function renderSet() {
            if (!viewOpen('settings')) return; for (const t of ['music', 'amb', 'sfx']) { const e = document.getElementById('range-' + t); setRange(e); document.getElementById('mu-' + t).classList.toggle('off', +e.value === 0); }
            const n = FARM_AREAS[GAME.areaLvl]; setHTML('set-me', `<img alt="" src="${face('ben')}"><div><b>${esc(GAME.look.ad || 'Çiftçi')}</b><small>${RANKS_DB[GAME.rank].name}, çiftlik seviyesi ${GAME.areaLvl}</small></div><button class="pc-b" onclick="openWear()">Giydir</button>`);
            setHTML('set-gfx', [['auto', 'Otomatik'], ['low', 'Düşük'], ['mid', 'Orta'], ['high', 'Yüksek']].map(([k, t]) => `<button aria-pressed="${(GAME.settings.gfx || 'auto') === k}" onclick="setGfx('${k}')">${t}</button>`).join('')); document.getElementById('chk-full').checked = !!document.fullscreenElement;
        }

        // ============ FİDANLIK: iki çileği çaprazlayıp yeni tür bulma ============
        const MEL_ALL = Object.keys(KINDS).filter(k => KINDS[k].mel), MEL_N = 4, FD = { a: '', b: '', slot: 0 }, bInv = k => k === 'cilek' ? 'strawberry' : k, bName = k => k === 'cilek' ? 'Çilek' : KINDS[k].name, pairKey = (a, b) => [a, b].sort().join('+');
        for (const k of MEL_ALL) ITEMS_INFO[k] = { icon: `<svg class=ic><use href=#i-b${k}></use></svg>`, name: KINDS[k].name };
        const melOf = (a, b) => MEL_ALL.find(k => pairKey(...KINDS[k].mel) === pairKey(a, b)) || '', melTier = k => k ? KINDS[k].kat : 1, melFound = k => !!GAME.mel.found[k];
        const melChance = p => Math.min(1, .5 + .25 * (GAME.mel.tr[p] || 0)), melCost = (a, b) => { const t = Math.max(a === 'cilek' ? 1 : KINDS[a].kat || 1, b === 'cilek' ? 1 : KINDS[b].kat || 1); return Math.round(marketBase() * 25 * Math.pow(3, t - 1) / 10) * 10; }, melMs = (a, b) => { const t = Math.max(a === 'cilek' ? 1 : KINDS[a].kat || 1, b === 'cilek' ? 1 : KINDS[b].kat || 1); return [0, 90, 240, 480][t] * 1000; };
        const melPool = () => ['cilek', ...Object.keys(KINDS).filter(kindOpen)];
        function melInit() { GAME.mel = Object.assign({ found: {}, tr: {}, no: {}, on: null, tot: 0 }, GAME.mel); GAME.seeds = GAME.seeds || {}; GAME.stats = GAME.stats || {}; for (const k of MEL_ALL) { GAME.inventory[k] = GAME.inventory[k] || 0; GAME.seeds[k] = GAME.seeds[k] || 0; GAME.stats['k_' + k] = GAME.stats['k_' + k] || 0; } }
        const fidReady = () => GAME.mel && GAME.mel.on && Date.now() >= GAME.mel.on.e;
        function openFid() { World.focus = null; switchView('fid'); }
        function fidSlot(i) { FD.slot = i; FD[i ? 'b' : 'a'] = ''; playSystemBeep('click'); renderFid(); }
        function fidPick(k) { if ((GAME.inventory[bInv(k)] || 0) < MEL_N) { playSystemBeep('error'); return toast(`<b>${bName(k)} yetmiyor</b>Çaprazlamak için ${MEL_N} tane lazım`); } const o = FD.slot ? 'a' : 'b'; if (FD[o] === k) { playSystemBeep('error'); return toast('<b>Aynı çilek olmaz</b>İki farklı tür seç'); } FD[FD.slot ? 'b' : 'a'] = k; FD.slot = !FD.a ? 0 : !FD.b ? 1 : FD.slot; playSystemBeep('plop'); renderFid(); }
        function fidGo() { const M = GAME.mel, { a, b } = FD; if (!a || !b || M.on) return playSystemBeep('error'); const c = melCost(a, b); if (GAME.money < c || [a, b].some(k => (GAME.inventory[bInv(k)] || 0) < MEL_N)) return playSystemBeep('error'); addMoney(-c); for (const k of [a, b]) GAME.inventory[bInv(k)] -= MEL_N; const ms = melMs(a, b); M.on = { a, b, ms, e: Date.now() + ms, r: Math.random() }; FD.a = FD.b = ''; FD.slot = 0; playSystemBeep('high'); jobHit('melez'); updateUI(); saveGame(); renderFid(); }
        function fidOpen() {
            const M = GAME.mel; if (!fidReady()) return playSystemBeep('error'); const { a, b, r } = M.on, p = pairKey(a, b), k = melOf(a, b); M.on = null; M.tot++; let t, h, ic, ok = false; const back = () => { const q = Math.random() < .5 ? a : b; if (q === 'cilek') { GAME.inventory.seed += 10; return '10 çilek tohumu'; } GAME.seeds[q] += 3; return `3 ${KINDS[q].name} tohumu`; };
            if (k && (melFound(k) || r < melChance(p))) { const ilk = !melFound(k), n = ilk ? 6 : 8; GAME.seeds[k] += n; M.found[k] = 1; delete M.tr[p]; ok = true; ic = ITEMS_INFO[k].icon; t = ilk ? 'Yeni bir tür buldun' : 'Filizler tuttu'; h = `<b>${KINDS[k].name}</b><p>${KINDS[k].desc}</p><small>${n} tohum kazandın${ilk ? '. Artık mağazadan da alabilirsin' : ''}</small>`; if (ilk) { World.confetti(); addXP(Math.round(500 * Math.pow(4, KINDS[k].kat))); const m = Math.round(jobVal(2) * KINDS[k].kat / 2 / 10) * 10; addMoney(m); h += `<div class="rk-g">${COIN}<div><small>Keşif ödülü</small><b>+${fmtN(m)} altın</b></div></div>`; if (MEL_ALL.every(melFound)) h += '<p><b>Bütün melezleri buldun. Zehra Nine görse gurur duyardı.</b></p>'; } }
            else if (k) { M.tr[p] = (M.tr[p] || 0) + 1; ic = svgI('seed'); t = 'Çok yaklaştın'; h = `<b>Bu ikisi uyuşuyor!</b><p>Filiz bu kez tutmadı. Bir daha dene, şansın artık %${Math.round(melChance(p) * 100)}.</p><small>${back()} geri geldi</small>`; }
            else { M.no[p] = 1; ic = svgI('weed'); t = 'Uyuşmadılar'; h = `<b>${bName(a)} ile ${bName(b)}</b><p>Bu ikisinden yeni tür çıkmıyor. Deftere not ettik.</p><small>${back()} geri geldi</small>`; }
            playSystemBeep(ok ? 'high' : 'normal'); updateUI(); saveGame(); showModal(t, `<div class="fd-m ${ok ? 'ok' : ''}">${ic}${h}</div>`, [{ text: ok ? 'Harika' : 'Tamam', bg: '#35a04c', fn: () => renderFid() }]);
        }
        function renderFid() {
            if (!viewOpen('fid')) return; const M = GAME.mel, on = M.on, { a, b } = FD, p = a && b ? pairKey(a, b) : '', k = p ? melOf(a, b) : '', known = k && melFound(k), c = p ? melCost(a, b) : 0, slot = i => { const q = FD[i ? 'b' : 'a']; return `<button class="fd-s ${q ? 'has' : ''} ${FD.slot === i && !q ? 'cur' : ''}" onclick="fidSlot(${i})">${q ? ITEMS_INFO[bInv(q)].icon + `<b>${bName(q)}</b>` : '<i>+</i><b>Çilek seç</b>'}</button>`; };
            const top = on ? `<div class="fd-t"><div class="fd-g ${fidReady() ? 'ok' : ''}"><svg viewBox="0 0 80 80"><circle cx="40" cy="40" r="35"/><circle class="v" id="fd-r" cx="40" cy="40" r="35" pathLength="100"/></svg>${svgI('seed')}</div><b>${bName(on.a)} ile ${bName(on.b)}</b><small id="fd-c"></small>${fidReady() ? '<button class="pc-b" onclick="fidOpen()">Filize bak</button>' : ''}</div>`
                : `<div class="fd-t"><div class="fd-p">${slot(0)}<em>x</em>${slot(1)}</div><p>${!p ? `İki farklı çilek seç, ${MEL_N} tanesi harcanır` : known ? `<b>${KINDS[k].name}</b> çıkar, 8 tohum verir` : M.no[p] ? 'Bunu denedin, uyuşmuyorlar' : M.tr[p] ? `Bu ikisi uyuşuyor, şansın %${Math.round(melChance(p) * 100)}` : 'Henüz denenmedi, bakalım ne çıkacak'}</p><button class="pc-b" onclick="fidGo()" ${p && !M.no[p] && GAME.money >= c ? '' : 'disabled'}>${p ? `Çaprazla ${fmtN(c)}${COIN}` : 'Çaprazla'}</button></div>
                <div class="fd-l">${melPool().map(q => { const n = GAME.inventory[bInv(q)] || 0, used = q === a || q === b; return `<button class="${used ? 'on' : ''}" onclick="fidPick('${q}')" ${n < MEL_N ? 'disabled' : ''}>${ITEMS_INFO[bInv(q)].icon}<b>${bName(q)}</b><small>${fmtN(n)}</small></button>`; }).join('')}</div>`;
            setHTML('fid-list', `${top}<h3>Melez defteri ${MEL_ALL.filter(melFound).length}/${MEL_ALL.length}</h3><div class="fd-b">${MEL_ALL.map(q => { const D = KINDS[q], f = melFound(q), t = M.tr[pairKey(...D.mel)]; return `<div class="${f ? 'ok' : ''}"><span>${ITEMS_INFO[q].icon}</span><div><b>${f ? D.name : '???'}</b>${f ? `<small class="fd-e">${D.mel.map(x => ITEMS_INFO[bInv(x)].icon + bName(x)).join('<u>x</u>')}</small><small>${String(Math.round(D.deger / 1.2)).replace('.', ',')} kat değerli, ${GAME.seeds[q]} tohum</small>` : `<small>${t ? `${bName(D.mel[0])} ile ${bName(D.mel[1])} uyuşuyor, bir daha dene` : 'İpucu: ' + D.ip}</small>`}</div></div>`; }).join('')}</div>`); fidTick();
        }
        function fidTick() { if (!GAME.mel) return; const on = GAME.mel.on, rd = !!fidReady(); if (fidTick.r === false && rd) { playSystemBeep('high'); if (!viewOpen('fid')) toast('<b>Filiz hazır</b>Fidanlıkta ne çıktığına bak'); fidTick.r = true; return renderFid(); } fidTick.r = on ? rd : undefined; if (!on || !viewOpen('fid')) return; const v = document.getElementById('fd-r'), t = document.getElementById('fd-c'); if (v) v.style.strokeDashoffset = Math.max(0, (on.e - Date.now()) / on.ms * 100); if (t) t.textContent = rd ? 'Filiz toprağı deldi!' : `Filizleniyor, ${durT(Math.max(0, on.e - Date.now()))}`; }

        function kindOpen(k) { const d = KINDS[k]; if (d.mel) return !!(GAME.mel && GAME.mel.found[k]); if (GAME.seeds[k] > 0 || GAME.stats['k_' + k] > 0) return true; return d.dost ? (GAME.hearts[d.dost[0]] | 0) >= d.dost[1] : GAME.areaLvl >= d.lvl; }
        function kindLock(k) { const d = KINDS[k]; if (d.mel) return 'Fidanlıkta bulunur'; return d.dost ? `${FRIENDS_DB[d.dost[0]].name} ile ${d.dost[1]} kalp` : `Seviye ${d.lvl} gerekli`; }
        function kindCost(k) { return Math.max(5, Math.round(marketBase() * KINDS[k].tohum / 5) * 5); }
        function buyKind(k) { const n = GAME.buyMode === 'max' ? 1 : GAME.buyMode, c = kindCost(k) * n; if (!kindOpen(k) || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.seeds[k] += n; trackQuest('spend', c); playSystemBeep('coin'); if (!GAME.plantType) pickKind(k); updateUI(); }
        const seedPop = () => '<b>Ekilecek tohum</b>' + ['', ...Object.keys(KINDS).filter(k => !KINDS[k].mel || kindOpen(k))].map(k => { const n = k ? GAME.seeds[k] : GAME.inventory.seed, lk = k && !kindOpen(k); return `<button class="${(GAME.plantType || '') === k ? 'on' : ''}" ${lk || (k && !n) ? 'disabled' : ''} onclick="pickKind('${k}')">${ITEMS_INFO[k || 'strawberry'].icon}<span>${k ? KINDS[k].name : 'Çilek'}<small>${lk ? kindLock(k) : n + ' tohum'}</small></span></button>`; }).join('');
        function pickKind(k) { GAME.plantType = k || null; document.getElementById('seed-pop').classList.remove('open'); renderSeedChip(); }
        function checkKind() { const k = GAME.plantType; if (k && !(GAME.seeds[k] > 0)) { GAME.plantType = null; toast(`<b>${KINDS[k].name} tohumu bitti</b>Normal çilek ekiliyor`); renderSeedChip(); } return GAME.plantType; }
        function renderSeedChip() { const k = GAME.plantType; setHTML('bag-chip', `${svgI('bag')}<span>${fmtN(GAME.inventory.strawberry)}</span>`); setHTML('seed-chip', `${k ? ITEMS_INFO[k].icon : svgI('seed')}<span>${fmtN(k ? GAME.seeds[k] : GAME.inventory.seed)}</span>`); }
        function toggleSeedPop() {
            playSystemBeep('click'); const e = document.getElementById('seed-pop'); if (e.classList.toggle('open')) setHTML('seed-pop', seedPop());
        }
        function kindRows() { return '<h3>Özel tohumlar</h3>' + Object.keys(KINDS).map(k => { const d = KINDS[k], op = kindOpen(k), n = GAME.buyMode === 'max' ? 1 : GAME.buyMode, c = kindCost(k) * n; return `<div class="shop-item"><span class="big">${ITEMS_INFO[k].icon}</span><div><b>${d.name}</b><span>${GAME.seeds[k]} tohum, ${sureYaz(8000 * d.sure)}</span><small>${d.desc} Değeri ${String(Math.round(d.deger / 1.2 * 10) / 10).replace('.', ',')} kat. ${SEASONS[d.mevsim].name} mevsiminde +1 verir.</small></div><button class="buy" onclick="buyKind('${k}')" ${!op || GAME.money < c ? 'disabled' : ''}>${op ? `${n > 1 ? n + ' tane<br>' : ''}${fmtN(c)}${COIN}` : kindLock(k)}</button></div>`; }).join(''); }

        // ============ MÜDAVİMLER VE HİKÂYE ============
        const FRIENDS_DB = {
            cemile: { name: 'Cemile Teyze', job: 'Reçel ustası', perk: 'Reçel ve turta %5 pahalıya satılır', gift: () => { GAME.seeds.dag += 15; return '15 dağ çileği tohumu'; } },
            riza:   { name: 'Rıza Usta', job: 'Köyün marangozu', perk: 'Engeller %20 daha çabuk kalkar', gift: () => { const m = marketBase() * 40; addMoney(m); return fmtN(m) + ' altın'; } },
            defne:  { name: 'Defne', job: 'Kedi sevdalısı', perk: 'Güzellik puanı +10', gift: () => { GAME.inventory.balik += 12; return '12 balık'; } },
            nuri:   { name: 'Balıkçı Nuri', job: 'Göletin eskisi', perk: 'Olta yemi iki kat çabuk dolar', gift: () => { GAME.inventory.balik += 15; return '15 balık'; } },
            aylin:  { name: 'Aylin Öğretmen', job: 'Köy okulunun öğretmeni', perk: 'Kazandığın XP %3 artar', gift: () => { GAME.seeds.beyaz += 15; return '15 beyaz çilek tohumu'; } }
        };
        // Sahneler: [konuşan, söz]. ben = oyuncu, zehra = ninenin defteri, kerem = Kerem Bey
        const STORY_INTRO = [['cemile', 'Hoş geldin evladım. Demek Zehra\'nın torunu sensin. Ben Cemile, ninenle kırk yıl reçel kaynattık.'], ['cemile', 'Bu vadide eskiden her yıl Büyük Çilek Şenliği olurdu. Otuz yıldır yapılmıyor.'], ['cemile', 'Şimdi Kerem Bey diye biri vadiyi satın alıp otel yapmak istiyor. Çiftlik ayakta kalırsa köy de ayakta kalır.'], ['ben', 'Ninemin çiftliğini bırakmaya niyetim yok.'], ['cemile', 'Aynı onun gibi konuştun. Köylüler ara sıra uğrar, bir şey ister. Gönüllerini hoş tut, bu vadiyi birlikte kurtarırız.']];
        const SCENES = {
            cemile: [
                [['cemile', 'Bu çileklerin kokusu ninenin çilekleri gibi. Yıllardır böylesini bulamamıştım.'], ['cemile', 'Zehra her kavanozun altına bir not yazardı. Birkaçı hâlâ kilerimde.']],
                [['cemile', 'Kavanozun altından çıkan notu getirdim.'], ['zehra', '"Halil bugün de gelmedi. Şenlik onsuz olmuyor."'], ['ben', 'Halil kim?'], ['cemile', 'Ninenin ortağıydı. Şenliği birlikte kurmuşlardı. Sonra araları açıldı, vadiden gitti.']],
                [['cemile', 'Halil ile Zehra bir çilek yüzünden küstü. Altın gibi parlayan bir çilek.'], ['cemile', 'İkisi de "ben yetiştirdim" dedi. O yıl şenlik kavgayla bitti, bir daha da yapılmadı.']],
                [['cemile', 'Kilerin en arkasında bir kavanoz daha varmış. İçi reçel değil, tohum dolu.'], ['zehra', '"Altın çileğin tohumu. Halil ile birlikte bulduk. Bir gün barışırsak yine ekeriz."'], ['cemile', 'Demek ikisi birlikte bulmuş. Bu tohumlar artık senin. İyi bak onlara.']],
                [['cemile', 'Altın çileği yeniden görmek nasipmiş. Zehra görseydi ağlardı.'], ['cemile', 'Şenliği yeniden yapalım. Kazanlar benden, çilekler senden.']]
            ],
            riza: [
                [['riza', 'Selam. Çatıyı uzaktan gördüm, iyi durmuş. Otuz yıl önce ben çakmıştım o tahtaları.'], ['riza', 'Bir ihtiyacın olursa seslen. Karşılığında çilek alırım, para istemem.']],
                [['riza', 'Ormanı açarken eski direkler bulursan atma. Şenlik meydanının direkleri onlar.'], ['ben', 'Meydan burada mıydı?'], ['riza', 'Tam pazarın olduğu yerde. Bütün vadi sığardı.']],
                [['riza', 'Kerem Bey bana iş teklif etti. Otelin bütün ahşabını ben yapacakmışım.'], ['ben', 'Kabul ettin mi?'], ['riza', 'Para iyiydi. Ama ninen bana ilk çekicimi vermişti. "Hayır" dedim, bir de çay ısmarladım.']],
                [['riza', 'Sahneyi çizdim. Direkleri zımparaladım, sağlam hepsi.'], ['riza', 'Ahşabın içinde iki isim kazılı çıktı: Zehra ve Halil. Silmeye elim varmadı.']],
                [['riza', 'Sahne hazır, masalar hazır. Yalnız bir sandalye fazla yaptım.'], ['ben', 'Kimin için?'], ['riza', 'Bilmem. Belki biri gelir.']]
            ],
            defne: [
                [['defne', 'Kedim yok, annem alerjik. O yüzden seninkileri seviyorum.'], ['defne', 'Her gün uğrayabilir miyim? Söz, çilekleri ezmem.']],
                [['defne', 'Kedilere balık verince kargaları kovalıyorlar. Gözümle gördüm!'], ['defne', 'Bir defter tutuyorum. Adı "Vadinin Bütün Kedileri". Şu an on dört sayfa.']],
                [['defne', 'Otel yapılırsa kediler nereye gidecek?'], ['ben', 'Otel yapılmayacak.'], ['defne', 'Söz mü? Deftere yazıyorum bak. Sözünü yazdım.']],
                [['defne', 'Kerem Bey\'i gördüm! Yolun kenarında durmuş, senin tarlaya bakıyordu.'], ['defne', 'Üzgün gibiydi. Yanına bir kedi gitti, onu sevdi. Kötü biri kedi sever mi?']],
                [['defne', 'Şenlik için kâğıt fener yaptım. Elli iki tane! Parmaklarım yapış yapış.'], ['defne', 'Bir tanesinin üstüne "Zehra Nine" yazdım. Onu en yükseğe asalım.']]
            ],
            nuri: [
                [['nuri', 'Balık acele edeni sevmez. İbre yeşile gelince çek, önce değil.'], ['nuri', 'Her mevsimin balığı başkadır, dördünü de görmeden usta olunmaz.']],
                [['nuri', 'Göletin dibinde eski bir sandık var derlerdi. Kimse çıkaramadı.'], ['nuri', 'Halil gitmeden önceki gece suya bir şey atmış. Dedikodu işte.']],
                [['nuri', 'Oltama bir teneke kutu takıldı. İçinde ıslanmış bir fotoğraf.'], ['nuri', 'Zehra ile Halil sahnede, ellerinde altın bir çilek. İkisi de gülüyor. Arkasında "ortak emeğimiz" yazıyor.']],
                [['nuri', 'Fotoğrafı kuruttum. Halil\'in kucağında bir çocuk var. Üç yaşında ya var ya yok.'], ['nuri', 'Kaşları tanıdık geldi. Şu otelci Kerem\'in kaşları.'], ['ben', 'Kerem Bey, Halil\'in torunu mu?']],
                [['nuri', 'Kerem göletin başına geldi, fotoğrafı gösterdim. Uzun süre konuşmadı.'], ['nuri', '"Dedem ölürken bu vadiyi geri al dedi" diye mırıldandı. Meğer satın al dememiş çocuk, geri dön demiş.']]
            ],
            aylin: [
                [['aylin', 'Yine ben. Çocuklarla çileğin büyümesini yazıyoruz, örnek toplayabilir miyim?'], ['aylin', 'Bu yıl sınıfta on bir öğrencim var. Geçen yıl on beşti. Köy küçülüyor.']],
                [['aylin', 'Okulun arşivinde eski şenlik afişlerini buldum.'], ['aylin', 'Birinde "Zehra ve Halil\'in Altın Çileği" yazıyor. İkisinin adı yan yana, aynı büyüklükte.']],
                [['aylin', 'Vadinin tapusunu araştırdım. Burası yıllarca iki kişinin ortak malıymış.'], ['aylin', 'Halil payını satmamış, Zehra\'ya bırakmış. Yanında bir mektup: "Bana değil toprağa küstüm sanmasın."']],
                [['aylin', 'Mektubu Zehra Nine hiç görmemiş. Postaneden bizim okulun kutusuna düşmüş, otuz yıl orada beklemiş.'], ['ben', 'Yani ikisi de barışmak istemiş.'], ['aylin', 'Ve ikisi de karşıdakinin istemediğini sanmış.']],
                [['aylin', 'Çocuklarla şenlik davetiyelerini yazdık. Komşu köyler de geliyor.'], ['aylin', 'Bir davetiye boş kaldı. Kerem Bey\'e yazalım mı, sen karar ver.']]
            ]
        };
        const FINALE = [['aylin', 'Bak şu kalabalığa. Okula iki yeni öğrenci yazıldı bugün.'], ['cemile', 'Kazanlar kaynıyor, koku bütün vadiyi sardı.'], ['riza', 'Sahne sağlam. Zıplayabilirsiniz.'], ['defne', 'Zehra Nine\'nin fenerini en yükseğe astım!'], ['nuri', 'Yolun başında biri var. Gelsem mi gelmesem mi diye duruyor.'], ['kerem', 'Dedemin mektubunu okudum. Ben vadiyi geri almaya geldim sanıyordum. Meğer geri dönmem gerekiyormuş.'], ['kerem', 'Otelden vazgeçtim. Yalnızca bir kez olsun altın çileği görmek istiyorum. İzin verirseniz.']];
        const ENDINGS = {
            sofra: { btn: 'Sofraya buyur et', scene: [['ben', 'Rıza Usta bir sandalye fazla yapmıştı. Galiba senin içinmiş.'], ['kerem', 'Dedem hep anlatırdı. Demek kokusu böyleymiş.'], ['cemile', 'Otur evladım. Soğumadan ye.']], title: 'Ortak Emek', text: 'Kerem Bey o gece sandalyesinden kalkmadı. Ertesi sabah kollarını sıvayıp tarlaya indi. Vadi yeniden iki ailenin oldu, sahnedeki iki isim bir daha hiç silinmedi. Büyük Çilek Şenliği o günden sonra her yıl yapıldı.' },
            yol:   { btn: 'Bir sepet ver, uğurla', scene: [['ben', 'Buyur, bir sepet altın çilek. Dedenin payı.'], ['kerem', 'Teşekkür ederim. Fazlasını istemeye yüzüm yok.'], ['nuri', 'Yol hep burada. Bir gün geri gelirsin.']], title: 'Dedenin Payı', text: 'Kerem Bey sepeti alıp sessizce yola çıktı. Otelin tabelası bir daha hiç dikilmedi. Her yıl şenlik gecesi köye isimsiz bir davetiye parası geldi, kimse kimden olduğunu sormadı. Fazla yapılan sandalye ise hep boş ve hep hazır bekledi.' }
        };
        const VISIT_GAP = 130000, VISIT_STAY = 240000, GOLD_NEED = 10;
        const heartSum = () => Object.keys(FRIENDS_DB).reduce((a, k) => a + (GAME.hearts[k] | 0), 0);
        const perkOn = k => (GAME.hearts[k] | 0) >= 5;
        function visitTick() {
            const now = Date.now(); if (busyTutorial() || GAME.harvestCount < 5) return;
            if (!GAME.visit) GAME.visit = { next: now + 15000 }; const v = GAME.visit;
            if (v.who) { if (now > v.until && !dlgOpen()) GAME.visit = { next: now + VISIT_GAP, last: v.who }; return; }
            if (now < v.next) return;
            const met = Object.keys(FRIENDS_DB).filter(isMet), rest = met.filter(k => k !== v.last), ids = rest.length ? rest : met, low = ids.filter(k => (GAME.hearts[k] | 0) < 5 && reqDone(k)), from = low.length ? low : ids, min = Math.min(...from.map(k => GAME.hearts[k] | 0)), near = from.filter(k => (GAME.hearts[k] | 0) <= min + 1);
            const who = heartSum() === 0 ? 'cemile' : near[Math.floor(Math.random() * near.length)], h = GAME.hearts[who] | 0;
            const own = BUILDINGS_DB.filter(b => GAME.producers[b.id]).map(b => b.product), kinds = Object.keys(KINDS).filter(k => kindOpen(k) && GAME.stats['k_' + k]), pool = ['strawberry', ...own, ...kinds]; if (who === 'nuri' || who === 'defne') if (countItem('golet')) pool.push('balik');
            const k = heartSum() < 2 ? 'strawberry' : pool[Math.floor(Math.random() * pool.length)], n = k === 'strawberry' ? Math.min(120, Math.round(4 + h * 3 + GAME.totalCells * 0.4)) : k === 'altin' ? 1 + (h >> 1) : 2 + h;
            const val = (k === 'balik' ? marketBase() * 2 : itemValue(k)) * n;
            GAME.visit = { who, until: now + VISIT_STAY, k, n, money: Math.round(val * 1.1 * (getSkillLevel('famous') ? 1.4 : 1) / 5) * 5, xp: Math.ceil(val * 0.015 + Math.sqrt(val) + 8) }; playSystemBeep('normal'); saveGame();
        }
        const ASK = { cemile: 'Kazan ocakta bekliyor. Şunları bana getirebilir misin?', riza: 'Bugün çok çalıştım, şunlar iyi gelirdi.', defne: 'Şunlardan alabilir miyim? Harçlığım var!', nuri: 'Göle dönmeden şunları alayım diyorum.', aylin: 'Okulda çocuklara ikram edeceğim, yardımcı olur musun?' };
        function openVisit() {
            const v = GAME.visit; if (!v || !v.who) return; playSystemBeep('click');
            const ask = () => { const have = GAME.inventory[v.k] || 0; dialog([[v.who, `${ASK[v.who]}<div class="ask">${ITEMS_INFO[v.k].icon}<b>${v.n} ${ITEMS_INFO[v.k].name}</b><small><span id="ask-have"></span> Karşılığı ${fmtN(v.money)} altın, ${fmtN(v.xp)} XP</small></div>`]], [{ t: 'Teslim et', off: have < v.n, fn: giveVisit }, { t: 'Sonra', soft: true }]); dlg.ask = v; askTick(); };
            if (!GAME.flags.storyIntro) dialog(STORY_INTRO, null, () => { GAME.flags.storyIntro = true; ask(); }); else ask();
        }
        function askTick() {
            const v = dlg && dlg.ask, e = document.getElementById('ask-have'); if (!v || !e) return; const have = GAME.inventory[v.k] || 0, ok = have >= v.n, t = ok ? `Elinde ${fmtN(have)}, yeterli.` : `Elinde ${fmtN(have)}, ${fmtN(v.n - have)} eksik.`, b = document.querySelector('#dlg .dbtn button');
            if (e.textContent !== t) e.textContent = t; e.parentElement.parentElement.classList.toggle('ok', ok); if (b.disabled === ok) { b.disabled = !ok; dlg.choices[0].off = !ok; if (ok) playSystemBeep('high'); }
        }
        setInterval(askTick, 150); { const t = setInterval(() => { if (GAME.world && document.getElementById('me-pic') && World.dbg && World.dbg.me()) { clearInterval(t); mePic(); } }, 300); } setInterval(() => { if (GAME.world && $id('coach')) guideTick(); }, 200);
        function giveVisit() {
            const v = GAME.visit; if (!v || !v.who || (GAME.inventory[v.k] || 0) < v.n) return playSystemBeep('error'); const who = v.who, d = FRIENDS_DB[who], h = GAME.hearts[who] | 0;
            GAME.inventory[v.k] -= v.n; addMoney(v.money); addXP(v.xp); GAME.visit = { next: Date.now() + VISIT_GAP, last: who }; GAME.stats.visits++; raceHit('misafir'); trackQuest('sell_order', 8); playSystemBeep('coin'); World.friendJoy(who);
            if (h < 5 && !reqDone(who)) { const q = heartReqs(who).find(q => q.v < q.n); toast(`<b>${d.name} memnun kaldı</b>Sıradaki kalp için: ${q.t}`); }
            else if (h < 5) { GAME.hearts[who] = h + 1; dialog(SCENES[who][h], null, () => { let t = `<b>${d.name}: ${h + 1} kalp</b>`; if (h + 1 === 3) t += 'Hediye: ' + d.gift(); else if (h + 1 === 5) t += d.perk; else if (who === 'cemile' && h + 1 === 4) { GAME.seeds.altin += 5; t += '5 altın çilek tohumu verdi'; } else t += 'Dostluğunuz ilerledi'; toast(t); playSystemBeep('high'); updateUI(); saveGame(); if (heartSum() === 25) toast('<b>Bütün köy yanında</b>Büyük Şenlik için Dostlar sayfasına bak'); }); }
            else { const g = ['dag', 'beyaz', 'altin'][Math.floor(Math.random() * 3)]; if (kindOpen(g)) { GAME.seeds[g] += 2; toast(`<b>${d.name}</b>2 ${KINDS[g].name} tohumu hediye etti`); } } updateUI(); saveGame();
        }
        function finaleReady() { return heartSum() >= 25 && (GAME.inventory.altin || 0) >= GOLD_NEED; }
        function startFinale() {
            if (!finaleReady()) return playSystemBeep('error'); GAME.inventory.altin -= GOLD_NEED; World.closeSheet(); World.finale(true); playSystemBeep('high'); updateUI();
            setTimeout(() => dialog(FINALE, Object.keys(ENDINGS).map(e => ({ t: ENDINGS[e].btn, fn: () => dialog(ENDINGS[e].scene, null, () => showFinale(e)) }))), 1800);
        }
        function showFinale(e) {
            GAME.ending = e; GAME.flags.storyDone = true; saveGame(); const E = ENDINGS[e], ms = Date.now() - (GAME.startedAt || Date.now()), h = Math.floor(ms / 3600000), m = Math.floor(ms / 60000) % 60;
            document.getElementById('fin-box').innerHTML = `<small>Çilek Hanedanı</small><h1>${E.title}</h1><p>${E.text}</p><div class="cast">${Object.keys(FRIENDS_DB).concat('kerem').map(k => `<figure><img alt="" src="${face(k)}"><figcaption>${k === 'kerem' ? 'Kerem Bey' : FRIENDS_DB[k].name}</figcaption></figure>`).join('')}</div><p class="nums">${h ? h + ' saat ' : ''}${m} dakika, ${(GAME.harvestCount || 0).toLocaleString('tr-TR')} hasat, ${GAME.stats.visits} ziyaret</p><h2>Son</h2><button class="buy" onclick="closeFinale()">Çiftliğe Devam Et</button>`; document.getElementById('fin').classList.add('open');
        }
        function closeFinale() { document.getElementById('fin').classList.remove('open'); World.finale(false); playSystemBeep('click'); toast('<b>Hikâye tamamlandı</b>Çiftlik senin, istediğin kadar oyna'); }
        // --- diyalog penceresi ---
        const FACES = {}, WHO = { kerem: 'Kerem Bey', ben: 'Sen', zehra: 'Zehra Nine\'nin notu', halil: 'Halil\'in notu', ikisi: 'Zehra ve Halil' }, NOTES = ['zehra', 'halil', 'ikisi']; function face(k) { return FACES[k] || (FACES[k] = World.face(k)); }
        let dlg = null; const dlgOpen = () => !!dlg;
        function dialog(lines, choices, done) { dlg = { lines, choices, done, i: 0 }; document.body.classList.add('talking'); World.closeSheet(); showLine(); }
        function showLine() {
            const [w, t] = dlg.lines[dlg.i], last = dlg.i === dlg.lines.length - 1, e = document.getElementById('dlg'); e.className = 'open ' + (NOTES.includes(w) ? 'note' : w === 'ben' ? 'me' : '');
            e.innerHTML = `${NOTES.includes(w) ? '' : `<img alt="" src="${face(w)}">`}<div class="say"><b>${WHO[w] || FRIENDS_DB[w].name}</b><p>${t}</p><div class="dbtn">${last && dlg.choices ? dlg.choices.map((c, i) => `<button class="${c.soft ? 'soft' : ''}" ${c.off ? 'disabled' : ''} onclick="dlgPick(${i})">${c.t}</button>`).join('') : `<button onclick="dlgNext()">${last ? 'Tamam' : 'Devam'}</button>`}</div></div>`;
        }
        function dlgNext() { if (!dlg) return; playSystemBeep('click'); if (++dlg.i < dlg.lines.length) return showLine(); closeDlg(); }
        function dlgPick(i) { const c = dlg.choices[i]; closeDlg(true); playSystemBeep('click'); if (c.fn) c.fn(); }
        function closeDlg(skip) { const d = dlg; dlg = null; document.getElementById('dlg').className = ''; document.body.classList.remove('talking'); if (!skip && d && d.done) d.done(); }
        function readStory(k) { const h = GAME.hearts[k] | 0; dialog((k === 'cemile' ? STORY_INTRO : []).concat(...SCENES[k].slice(0, h)), null, () => { switchView('dost'); }); }
        function heartsHtml(n) { return `<span class="hearts">${[0, 1, 2, 3, 4].map(i => `<svg viewBox="0 0 24 24" class="${i < n ? 'on' : ''}"><path d="M12 21C5 15.500 2 12 2 8.200A5.200 5.200 0 0 1 12 6a5.200 5.200 0 0 1 10 2.200C22 12 19 15.500 12 21z"/></svg>`).join('')}</span>`; }
        function renderFriends() {
            const s = heartSum(), g = GAME.inventory.altin || 0, end = GAME.flags.storyDone;
            setHTML('dost-list', `<div class="beauty"><b>${end ? ENDINGS[GAME.ending].title : 'Büyük Çilek Şenliği'}</b>${end ? 'Hikâye tamamlandı. Dostların uğramaya devam ediyor.' : `Bütün köyle dost ol ve ${GOLD_NEED} altın çilek yetiştir, otuz yıllık şenliği geri getir.`}<i><s style="width:${s * 4}%"></s></i><small>${s}/25 kalp, ${Math.min(g, GOLD_NEED)}/${GOLD_NEED} altın çilek</small><button class="buy fin-go" onclick="startFinale()" ${finaleReady() ? '' : 'disabled'}>${end ? 'Şenliği Tekrar Yap' : 'Şenliği Başlat'}</button></div>` + Object.keys(FRIENDS_DB).map(k => { const d = FRIENDS_DB[k], h = GAME.hearts[k] | 0; if (!isMet(k)) return `<div class="shop-item friend lock"><img alt="" src="${face(k)}"><div><b>Henüz tanışmadın</b><span>Çiftlik seviyesi ${FRIEND_LVL[k]} olunca gelir</span></div></div>`; return `<div class="shop-item friend"><img alt="" src="${face(k)}"><div><b>${d.name}</b><span>${d.job}</span>${heartsHtml(h)}<small>${h >= 5 ? d.perk : '5 kalpte: ' + d.perk}</small>${h < 5 && isMet(k) ? `<div class="reqs">${heartReqs(k).map(q => `<span class="${q.v >= q.n ? 'ok' : ''}">${q.t}${q.v >= q.n ? '' : ` (${q.v}/${q.n})`}</span>`).join('') || '<span class="ok">Bir sonraki ziyarette kalp verir</span>'}</div>` : ''}</div>${h ? `<button class="buy" onclick="readStory('${k}')">Hikâyesi</button>` : ''}</div>`; }).join(''));
        }

        // ============ MEVSİM ŞENLİKLERİ ============ (her mevsimin son 3 dakikası)
        const FEST_MS = 180000;
        const FESTS = [
            { name: 'Ekim Yarışı', txt: 'Süre bitene kadar en çok tohumu sen ek.', act: 'plant_seed', unit: 'tohum', goal: c => c * (1.3 + Math.random() * 1.7) },
            { name: 'En İri Çilek', txt: 'Hasat ettikçe çileklerin tartılır, en irisi yarışır.', act: 'iri', unit: 'gram', goal: () => 44 + Math.random() * 13 },
            { name: 'Üretim Şenliği', txt: 'Tesislerinde en çok ürünü sen üret. Tesisin yoksa hasat sayılır.', act: 'produce', unit: 'ürün', goal: () => { const n = Object.values(GAME.producers); return n.length ? n.reduce((a, p) => a + 3 + p.level, 0) * (0.8 + Math.random()) : GAME.totalCells * (1 + Math.random() * 1.5); } },
            { name: 'Kış Pazarı', txt: 'Tezgâhında en çok ürünü sen sat. Köylüler ve kamyon da sayılır.', act: 'sell_order', unit: 'satış', goal: () => 18 + Math.random() * 40 }
        ];
        const RIVALS = ['Komşu Hatice', 'Değirmenci Osman', 'Yukarı Köy Ekibi'];
        function festCycle() { return Math.floor(Math.max(0, Date.now() - GAME.yearStart) / SEASON_MS); }
        function festOn() { return !!GAME.fest && !GAME.fest.done && Date.now() < GAME.fest.end; }
        function festTick() {
            const now = Date.now(), f = GAME.fest; if (f && !f.done && now >= f.end) return festEnd();
            if (busyTutorial() || GAME.areaLvl < 5 || (f && !f.done)) return; const c = festCycle(), left = seasonLeft(); if (left > FEST_MS || left < 40000 || (f && f.cyc === c)) return;
            const kind = seasonIdx(), D = FESTS[kind]; GAME.fest = { cyc: c, kind, end: now + left - 1500, start: now, score: 0, riv: RIVALS.map(n => [n, Math.max(1, Math.round(D.goal(GAME.totalCells)))]) }; toast(`<b>Şenlik: ${D.name}</b>${D.txt}`); playSystemBeep('high'); saveGame();
        }
        function festTrack(act, n) { const f = GAME.fest; if (!festOn()) return; let a = FESTS[f.kind].act; if (a === 'produce' && !Object.keys(GAME.producers).length) a = 'harvest_strawberry'; if (a === act) f.score += n; }
        function festWeigh(kind, el) {
            const g = Math.round(17 + 40 * Math.pow(Math.random(), 2.4) + (kind ? 3 + Math.random() * 4 : 0)), b = GAME.book.berry[kind || 'cilek'] || (GAME.book.berry[kind || 'cilek'] = { n: 0, g: 0 }), f = GAME.fest; b.n++; if (g > b.g) b.g = g;
            if (festOn() && FESTS[f.kind].act === 'iri' && g > f.score) { f.score = g; floatAt(el, g + ' gram'); }
        }
        function festRows(now = Date.now()) { const f = GAME.fest, p = Math.min(1, (now - f.start) / (f.end - f.start)); return [['Sen', f.score, 1], ...f.riv.map(([n, g], i) => [n, Math.round(FESTS[f.kind].act === 'iri' ? g * Math.min(1, 0.55 + p * 0.6) : g * p), 0])].sort((a, b) => b[1] - a[1] || b[2] - a[2]); }
        function festTable(rows, unit) { return `<div class="rank">${rows.map((r, i) => `<div class="${r[2] ? 'me' : ''}"><b>${i + 1}</b><span>${r[0]}</span><em>${r[1].toLocaleString('tr-TR')} ${unit}</em></div>`).join('')}</div>`; }
        function showFest() { playSystemBeep('click'); const f = GAME.fest; if (!festOn()) return; const D = FESTS[f.kind]; showModal(D.name, `<p>${D.txt}</p>${festTable(festRows(), D.unit)}<p>Kalan süre: <b>${sureYaz(f.end - Date.now())}</b></p>`); }
        function festEnd() {
            const f = GAME.fest; f.done = true; const D = FESTS[f.kind]; if (!f.score) { toast(`<b>${D.name} bitti</b>Bu sefer katılmadın`); return saveGame(); }
            const rows = festRows(f.end), r = rows.findIndex(x => x[2]), gold = Math.round(marketBase() * [40, 20, 10, 4][r] / 10) * 10; let ex = ''; { const b = GAME.book.fest[f.kind] || (GAME.book.fest[f.kind] = { w: 0, best: 0 }); if (r === 0) b.w++; if (f.score > b.best) b.best = f.score; } if (r === 0) { GAME.stats.fests++; const k = kindOpen('beyaz') ? 'beyaz' : 'dag'; GAME.seeds[k] += 10; ex = ` ve 10 ${KINDS[k].name} tohumu`; } addMoney(gold); addXP(Math.round(gold / 4)); saveGame();
            whenFree(() => { playSystemBeep('high'); if (r === 0) World.confetti(); showModal(r === 0 ? 'Şenliği Kazandın' : `Şenlikte ${r + 1}. oldun`, festTable(rows, D.unit) + `<p>Ödülün: <b>${gold.toLocaleString('tr-TR')} altın</b>${ex}</p>`); });
        }

        // ============ KARGALAR ============
        function crowTick() {
            const now = Date.now(); if (busyTutorial() || GAME.areaLvl < 3 || seasonIdx() === 3 || World.placing) return; if (!GAME.crowNext) GAME.crowNext = now + 120000; if (now < GAME.crowNext) return;
            const n = World.crows(Math.min(6, 2 + Math.floor(GAME.totalCells / 12))); GAME.crowNext = now + (n ? 200000 + Math.random() * 140000 : 20000); if (n) { toast('<b>Kargalar geldi</b>Dokunup kovala, yoksa olgun çilekleri yerler'); caw(); }
        }
        function crowAte(i) { const t = GAME.farm[i]; if (!t || t.state !== 4) return; helperMode = true; setTileState(i, 2); helperMode = false; floatAt(World.cell(i), 'Karga yedi'); updateUI(); }
        function crowGone(by, el) { GAME.stats.crows++; const x = 4 + GAME.areaLvl; if (by === 'sen') { addXP(x); floatAt(el, `+${x} XP`); } else floatAt(el, 'Kedi kovaladı'); caw(); updateUI(); }
        function caw() { try { if (GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running') return; const t = audioCtx.currentTime, v = GAME.settings.sfxVol / 100 * .05; for (const d of [0, .22]) { const o = audioCtx.createOscillator(), g = audioCtx.createGain(), f = audioCtx.createBiquadFilter(); o.type = 'sawtooth'; o.frequency.setValueAtTime(560, t + d); o.frequency.linearRampToValueAtTime(390, t + d + .15); f.type = 'bandpass'; f.frequency.value = 1100; g.gain.setValueAtTime(0, t + d); g.gain.linearRampToValueAtTime(v, t + d + .02); g.gain.linearRampToValueAtTime(0, t + d + .16); o.connect(f); f.connect(g); g.connect(audioCtx.destination); o.start(t + d); o.stop(t + d + .18); } } catch (_) { } }

        // ============ BESLEME ============ kedi: kargaları kovalar, tavuk: çevredeki otları temizler
        const FED_MS = 10 * 60000;
        const isFed = it => (it.fed || 0) > Date.now();
        // ============ KÜMES: tok tavuklar yetişir, kediye verilir ============
        const HEN_MS = 4 * 60000, HEN_MAX = 4, coops = () => GAME.items.filter(i => i.t === 'kumes');
        function henGrow(it) { const now = Date.now(), end = Math.min(now, it.fed || 0), from = it.ht || now; it.ht = now; if (it.hs === undefined) { it.hs = 0; it.hg = 0; } if (it.hs >= HEN_MAX) { it.hg = 0; return; } if (end > from) it.hg += end - from; while (it.hg >= HEN_MS && it.hs < HEN_MAX) { it.hg -= HEN_MS; it.hs++; } }
        function henTake(it, el) { if (!it || !(it.hs > 0)) return; const n = it.hs; it.hs = 0; GAME.inventory.tavuk = (GAME.inventory.tavuk || 0) + n; playSystemBeep('coin'); for (let i = 0; i < n; i++) setTimeout(() => flyBerry(el, 'tavuk'), i * 80); floatAt(el, `+${n} tavuk`); updateUI(); saveGame(); renderFarmShop(); }
        const henLeft = it => isFed(it) && it.hs < HEN_MAX ? HEN_MS - (it.hg || 0) : 0;

        function feedItem(it, at) {
            const now = Date.now(); if (isFed(it) && it.fed - now > FED_MS * 2) { playSystemBeep('click'); return floatAt(at, 'Karnı tok'); }
            if (!(GAME.inventory.balik > 0)) { playSystemBeep('error'); return floatAt(at, countItem('golet') ? 'Balık lazım, gölete git' : 'Balık lazım'); }
            if (it.t === 'kumes') henGrow(it); GAME.inventory.balik--; it.fed = Math.max(now, it.fed || 0) + FED_MS; GAME.stats.feeds++; raceHit('hayvan'); playSystemBeep('coin'); floatAt(at, it.t === 'kedievi' ? 'Miyav, teşekkürler' : 'Gıt gıt, afiyetle'); updateUI(); saveGame();
        }
        let henT = 0;
        function henTick() {
            const now = Date.now(); coops().forEach(henGrow); if (now < henT) return; henT = now + 12000;
            for (const it of GAME.items) if (it.t === 'kumes' && isFed(it)) { const i = GAME.farm.findIndex((t, i) => t.state === 1 && World.inRange(it, i)); if (i < 0) continue; World.henTo(it, i); setTimeout(() => { if (GAME.farm[i] && GAME.farm[i].state === 1) { helperDo('temizlikci', i); floatAt(World.cell(i), 'Tavuk temizledi'); } }, 2600); }
        }

        // ============ GÖLET ============
        const BAIT_MAX = 10; function baitMs() { return perkOn('nuri') ? 45000 : 90000; }
        function baits() { const b = GAME.bait || (GAME.bait = { n: BAIT_MAX, t: Date.now() }), now = Date.now(); const g = Math.floor((now - b.t) / baitMs()); if (g > 0) { b.n = Math.min(BAIT_MAX, b.n + g); b.t += g * baitMs(); } if (b.n >= BAIT_MAX) b.t = now; return b.n; }
        // s: hangi mevsimde çıkar, kg: ağırlık aralığı, v: güç, d: en az kaç metrede, h: gövde yüksekliği
        const FISH = [{ n: 'Sazan', w: 40, b: 1, v: 1, d: 0, h: .44, kg: [.8, 4], c: '#c79443' }, { n: 'Kızılkanat', w: 24, b: 1, v: 1.1, d: 0, h: .46, fin: '#e2472f', kg: [.2, .9], c: '#c9a08a' }, { n: 'Turna', w: 10, b: 3, v: 1.6, d: 30, h: .25, dots: '#dfe8a8', kg: [1.5, 7], c: '#5f8a4a' },
            { n: 'Dere Alası', w: 22, b: 2, v: 1.3, d: 12, h: .33, dots: '#c8432f', s: 0, kg: [.3, 1.6], c: '#8fa88f' }, { n: 'Tatlı Su Levreği', w: 22, b: 2, v: 1.35, d: 12, h: .42, bars: 1, fin: '#e0692f', s: 1, kg: [.4, 2], c: '#8aa653' }, { n: 'Yayın', w: 22, b: 3, v: 1.45, d: 12, h: .32, whisk: 1, s: 2, kg: [3, 18], c: '#6c7480' }, { n: 'Göl Alası', w: 22, b: 2, v: 1.4, d: 12, h: .35, dots: '#4c607c', s: 3, kg: [.6, 3.5], c: '#9db4cd' },
            { n: 'Altın Balık', w: 4, b: 1, v: 1.7, d: 44, h: .5, big: 1, gold: 25, kg: [.1, .3], c: '#f5a623' }, { n: 'Eski Çizme', w: 7, b: 0, v: .8, tool: 5 }];
        const PGAMES = {
            olta: { n: 'Olta', d: 'Vurunca çek, misinayı koparma', bait: 1, need: 0 }, tas: { n: 'Taş Sektir', d: 'Suya değdiği an dokun', bait: 0, need: 0 },
            kepce: { n: 'Kepçe', d: '25 saniyede yakalayabildiğin kadar', bait: 2, need: 3 }, derin: { n: 'Derin Olta', d: 'Dibe in, dönerken balıkları topla', bait: 3, need: 8 }
        };
        const PICO = {
            olta: '<path d="M8 40C14 18 30 7 46 6" stroke="#8a5a30" stroke-width="3.500" fill="none"/><path d="M46 6v24" stroke="#5b6f78" stroke-width="1.500"/><circle cx="46" cy="33" r="5.500" fill="#fff"/><path d="M40.500 33a5.500 5.500 0 0 1 11 0z" fill="#e53935"/><path d="M28 44q9-5 18 0t18 0" stroke="#fff" stroke-width="3" fill="none"/>',
            tas: '<path d="M6 40q10-22 20 0 7-15 15 0 5-9 9 0" stroke="#fff" stroke-width="2.500" stroke-dasharray="4 4" fill="none"/><ellipse cx="52" cy="26" rx="8" ry="4.500" fill="#6f7a80"/><ellipse cx="50" cy="24.500" rx="4" ry="1.500" fill="#a9b4b9"/><ellipse cx="26" cy="42" rx="8" ry="2.500" fill="none" stroke="#fff" stroke-width="2"/>',
            kepce: '<path d="M36 26L56 6" stroke="#8a5a30" stroke-width="4.500"/><circle cx="25" cy="30" r="15" fill="#ffffff66" stroke="#c9862f" stroke-width="4"/><path d="M15 24l20 12M14 32l14 11M22 17l16 9M20 42l15-22M13 35l14-19M29 43l9-14" stroke="#fff" stroke-width="1.300"/><path d="M17 31c4-6 11-6 14-1l4-3v7l-4-2c-4 5-10 5-14-1z" fill="#f0862a"/>',
            derin: '<path d="M32 0v30" stroke="#fff" stroke-width="2"/><path d="M32 28v10a7 7 0 1 1-14 0l4 3" stroke="#e4eaed" stroke-width="3.500" fill="none"/><path d="M42 20c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1zM6 14c3-4 8-4 10-1l4-3v7l-4-2c-3 4-7 4-10-1z" fill="#ffcf4a"/>'
        };
        SFX.plop = [[460, 0, .05, 'sine', .8], [190, .04, .14, 'sine', .9]]; SFX.reel = [[1500, 0, .012, 'square', .12]]; SFX.skip = [[760, 0, .05, 'sine', .8], [380, .03, .12, 'sine', .5]]; SFX.nib = [[620, 0, .04, 'sine', .4]]; HAPTIC.reel = 4; HAPTIC.nib = 8;
        let fish = null; // açık olan mini oyun
        const pnd = () => GAME.pond = Object.assign({ net: 0, deep: 0, skip: 0, at: 0 }, GAME.pond), clamp = (v, a, b) => v < a ? a : v > b ? b : v, mix = (a, b, t) => a + (b - a) * t, rnd = (a, b) => a + Math.random() * (b - a);
        function shade(h, k) { const n = parseInt(h.slice(1), 16), t = k < 0 ? 0 : 255, p = Math.abs(k); return 'rgb(' + [n >> 16, n >> 8 & 255, n & 255].map(v => Math.round(v + (t - v) * p)).join() + ')'; }
        function mixHex(a, b, t) { const A = parseInt(a.slice(1), 16), B = parseInt(b.slice(1), 16); return 'rgb(' + [16, 8, 0].map(s => Math.round(mix(A >> s & 255, B >> s & 255, t))).join() + ')'; }

        // --- ödül kuralları ---
        function pickFish(far = .5, box) {
            if (box !== false && GAME.stats.fish >= 5 && !GAME.book.letters.includes(7) && Math.random() < .3) return { n: 'Paslı Kutu', b: 0, v: 1.2, box: 1 };
            const L = FISH.filter(x => (x.s === undefined || x.s === seasonIdx()) && (box !== false || x.kg)), W = x => x.w * (x.w <= 10 && x.kg ? .3 + 1.5 * far : 1); let r = Math.random() * L.reduce((a, x) => a + W(x), 0); for (const x of L) { if (r < W(x)) return x; r -= W(x); } return L[0];
        }
        function logFish(f) { const kg = Math.round((f.kg[0] + (f.kg[1] - f.kg[0]) * Math.pow(Math.random(), 1.8)) * 10) / 10, neu = !GAME.book.fish[f.n], e = GAME.book.fish[f.n] || (GAME.book.fish[f.n] = { n: 0, kg: 0 }), rec = !neu && kg > e.kg; e.n++; if (kg > e.kg) e.kg = kg; GAME.stats.fish++; raceHit('hayvan'); let gold = 0; if (f.gold) { gold = marketBase() * f.gold; addMoney(gold); } return { kg, neu, rec, gold }; }
        function landFish(f) {
            const r = { f, t: f.n, s: '' }; GAME.inventory.balik += f.b;
            if (f.kg) { Object.assign(r, logFish(f)); r.s = `${String(r.kg).replace('.', ',')} kg, +${f.b} balık${r.gold ? `, +${fmtN(r.gold)} altın` : ''}`; } if (f.tool) { const m = marketBase() * 4; addMoney(m); r.s = `İçinden ${fmtN(m)} altın çıktı`; } if (f.box) r.s = 'İçinde bir şey var';
            addXP(10 + f.b * 5); updateUI(); saveGame(); return r;
        }

        // --- ekran ---
        const PD = { W: 0, H: 0, c: null, inp: { d: false, x: 0, y: 0 }, P: [], tx: [] };
        function openFish() {
            playSystemBeep('click'); World.closeSheet(); const e = document.getElementById('fish'); e.classList.add('open'); document.body.classList.add('talking'); window.POND_ON = true;
            if (!PD.c) {
                e.innerHTML = '<canvas id="pd-c"></canvas><div class="pd-top"><button class="pd-x" onclick="pondBack()" aria-label="Geri"></button><div><b id="pd-title"></b><small id="pd-sub"></small></div><span class="pd-chip" id="pd-chip"></span></div><div id="pd-msg"></div><div id="pd-bot"></div>';
                const cv = document.getElementById('pd-c'); PD.cv = cv; PD.c = cv.getContext('2d');
                const at = ev => { PD.inp.x = ev.clientX; PD.inp.y = ev.clientY; };
                cv.addEventListener('pointerdown', ev => { ev.preventDefault(); try { cv.setPointerCapture(ev.pointerId); } catch (_) {} at(ev); PD.inp.d = true; pondDown(); }); cv.addEventListener('pointermove', at);
                for (const n of ['pointerup', 'pointercancel', 'lostpointercapture']) cv.addEventListener(n, () => { if (PD.inp.d) { PD.inp.d = false; pondUp(); } }); cv.addEventListener('contextmenu', ev => ev.preventDefault()); window.addEventListener('resize', () => { if (fish) { pondSize(); } });
            }
            PD.man = null; const im = new Image(); im.onload = () => PD.man = im; try { im.src = World.farmerShot(GAME.look, 1.05); } catch (_) {}
            pondSize(); pondHub(); PD.last = performance.now(); cancelAnimationFrame(PD.raf); PD.raf = requestAnimationFrame(pondLoop);
        }
        function closeFish() { cancelAnimationFrame(PD.raf); fish = null; window.POND_ON = false; document.getElementById('fish').classList.remove('open'); document.body.classList.remove('talking'); saveGame(); }
        function pondBack() { playSystemBeep('click'); if (!fish || fish.k === 'hub') return closeFish(); pondHub(); }
        function pondSize() { const r = PD.cv.getBoundingClientRect(), q = Math.min(2, window.devicePixelRatio || 1); PD.W = r.width || 400; PD.H = r.height || 800; PD.q = q; PD.cv.width = PD.W * q; PD.cv.height = PD.H * q; PD.bg = {}; }
        function pondLoop(t) { if (!fish) return; PD.raf = requestAnimationFrame(pondLoop); const dt = clamp((t - PD.last) / 1000, 0, .05); PD.last = t; pondStep(dt); pondDraw(); }
        function pondMsg(m, cls = '') { const e = document.getElementById('pd-msg'); e.className = cls; setHTML('pd-msg', m ? `<span>${m}</span>` : ''); }
        function pondHead(t, s) { setHTML('pd-title', t); setHTML('pd-sub', s || ''); }
        function pondHub() { PD.P = []; PD.tx = []; fish = { k: 'hub', t: 0, fs: [0, 1, 2, 3, 4].map(i => ({ f: pickFish(.5, false), x: Math.random(), y: Math.random(), v: rnd(.03, .07) * (i % 2 ? 1 : -1), p: Math.random() * 6 })) }; pondMsg(''); hubCards(); }
        function hubCards() {
            const n = baits(), R = pnd(), done = GAME.stats.fish, rec = { olta: `${FISH.filter(f => f.kg && GAME.book.fish[f.n]).length}/${FISH.filter(f => f.kg).length} tür`, tas: R.skip ? `Rekor ${R.skip}` : '', kepce: R.net ? `Rekor ${R.net}` : '', derin: R.deep ? `Rekor ${R.deep} m` : '' };
            pondHead('Balık Göleti', n < BAIT_MAX ? `Yeni yem ${sureYaz(baitMs() - (Date.now() - GAME.bait.t))}` : 'Yem kutusu dolu'); setHTML('pd-chip', `${svgI('fish')}${fmtN(GAME.inventory.balik)}<i></i>Yem ${n}/${BAIT_MAX}`);
            setHTML('pd-bot', `<div class="pd-g">${Object.keys(PGAMES).map(k => { const g = PGAMES[k], lock = done < g.need, no = n < g.bait; return `<button class="pd-card ${k}" onclick="pondPlay('${k}')" ${lock || no ? 'disabled' : ''}><svg viewBox="0 0 64 50">${PICO[k]}</svg><b>${g.n}</b><small>${lock ? `${g.need - done} balık daha tut, açılsın` : g.d}</small><em>${lock ? 'Kilitli' : no ? `${g.bait} yem lazım` : g.bait ? g.bait + ' yem' : 'Yemsiz'}${rec[k] && !lock ? `<u>${rec[k]}</u>` : ''}</em></button>`; }).join('')}</div>`);
        }
        function pondPlay(k) {
            const g = PGAMES[k]; if (baits() < g.bait || GAME.stats.fish < g.need) return playSystemBeep('error'); playSystemBeep('click'); PD.P = []; PD.tx = []; PD.inp.d = false; setHTML('pd-bot', '');
            if (k !== 'olta') { GAME.bait.n -= g.bait; if (g.bait) saveGame(); } document.getElementById('fish').dataset.g = k; PGO[k].start(); setHTML('pd-chip', `Yem ${GAME.bait.n}/${BAIT_MAX}`);
        }
        function pondEnd(o) {
            const k = fish.k, g = PGAMES[k], can = baits() >= g.bait; fish.st = 'end'; pondMsg(''); playSystemBeep(o.win ? 'high' : 'error'); updateUI(); saveGame(); setHTML('pd-chip', `${svgI('fish')}${fmtN(GAME.inventory.balik)}<i></i>Yem ${GAME.bait.n}/${BAIT_MAX}`);
            const e = document.getElementById('pd-bot'); e._h = null; setHTML('pd-bot', `<div class="pd-res ${o.win ? 'win' : ''}">${o.pic ? `<div class="pd-pic">${o.pic}${o.tag ? `<i>${o.tag}</i>` : ''}</div>` : ''}<b>${o.t}</b><p>${o.s}</p><div class="pd-b">${o.box ? `<button class="pc-b" onclick="closeFish();findLetter(7)">Kutuyu aç</button>` : `<button class="pc-b soft" onclick="pondHub()">Oyunlar</button><button class="pc-b" onclick="pondPlay('${k}')" ${can ? '' : 'disabled'}>${can ? 'Tekrar oyna' : `${g.bait} yem lazım`}</button>`}</div></div>`);
        }
        const FPIC = {}; function fishPic(f, off) { const k = f.n + (off ? 1 : 0); if (FPIC[k]) return FPIC[k]; const cv = document.createElement('canvas'); cv.width = 300; cv.height = 170; const c = cv.getContext('2d'); if (!c) return ''; c.translate(158, 86); fishArt(c, f, f.kg ? 232 : 165, .6, off ? '#b9ab95' : 0); return FPIC[k] = `<img alt="" src="${cv.toDataURL()}">`; }

        // --- çizim parçaları ---
        function fishArt(c, f, L, ph, sil) { // burun sağda, orta nokta 0,0
            c.save(); c.lineJoin = c.lineCap = 'round';
            if (f.tool) { c.scale(L / 60, L / 60); c.fillStyle = sil || '#6b4a30'; c.beginPath(); c.moveTo(-14, -26); c.lineTo(8, -26); c.lineTo(8, 2); c.quadraticCurveTo(26, 4, 27, 18); c.lineTo(-15, 18); c.closePath(); c.fill(); if (!sil) { c.fillStyle = '#3f2a1b'; c.fillRect(-16, 17, 44, 6); c.fillStyle = '#8a6242'; c.fillRect(-16, -29, 26, 7); } return c.restore(); }
            if (f.box || f.chest) { c.scale(L / 60, L / 60); c.fillStyle = sil || '#8a5a30'; c.fillRect(-24, -10, 48, 26); c.fillStyle = sil || '#a8713f'; c.beginPath(); c.moveTo(-24, -10); c.quadraticCurveTo(-22, -26, 0, -26); c.quadraticCurveTo(22, -26, 24, -10); c.fill(); if (!sil) { c.fillStyle = '#f2c14a'; c.fillRect(-26, -12, 52, 4); c.fillRect(-5, -13, 10, 12); c.fillStyle = '#5a3a1c'; c.fillRect(-1.5, -9, 3, 5); } return c.restore(); }
            const H = L * f.h, w = Math.sin(ph) * L * .07, dk = sil || shade(f.c, -.3), fin = sil || f.fin || shade(f.c, -.18), tl = f.big ? 1.5 : 1;
            c.fillStyle = fin; c.beginPath(); c.moveTo(-L * .3, w * .4); c.quadraticCurveTo(-L * .42, -H * .1 + w, -L * .5 * (f.big ? 1.12 : 1), -H * .5 * tl + w * 1.6); c.quadraticCurveTo(-L * .43, w * 1.4, -L * .5 * (f.big ? 1.12 : 1), H * .5 * tl + w * 1.6); c.quadraticCurveTo(-L * .42, H * .1 + w, -L * .3, w * .4); c.fill();
            const back = f.h < .3 ? -.22 : .04; c.beginPath(); c.moveTo(L * (back + .12), -H * .42); c.quadraticCurveTo(L * (back - .04), -H * .86, L * (back - .2), -H * .72); c.lineTo(L * (back - .18), -H * .3); c.fill(); c.beginPath(); c.moveTo(-L * .08, H * .36); c.lineTo(-L * .2, H * .68); c.lineTo(-L * .22, H * .22); c.fill();
            const body = () => { c.beginPath(); c.moveTo(L * .5, H * .04); c.bezierCurveTo(L * .38, -H * .5, L * .1, -H * .62, -L * .1, -H * .4); c.quadraticCurveTo(-L * .24, -H * .2, -L * .36, -H * .12 + w * .6); c.lineTo(-L * .36, H * .12 + w * .6); c.quadraticCurveTo(-L * .22, H * .24, -L * .08, H * .38); c.bezierCurveTo(L * .12, H * .6, L * .4, H * .46, L * .5, H * .04); c.closePath(); };
            body(); if (sil) { c.fillStyle = sil; c.fill(); return c.restore(); } const g = c.createLinearGradient(0, -H * .55, 0, H * .55); g.addColorStop(0, shade(f.c, -.3)); g.addColorStop(.4, f.c); g.addColorStop(.72, shade(f.c, .45)); g.addColorStop(1, shade(f.c, .7)); c.fillStyle = g; c.fill();
            c.save(); body(); c.clip(); if (f.bars) { c.strokeStyle = 'rgba(40,60,25,.5)'; c.lineWidth = L * .035; for (let i = 0; i < 5; i++) { c.beginPath(); c.moveTo(L * (.2 - i * .1), -H * .6); c.lineTo(L * (.18 - i * .1), H * .12); c.stroke(); } } if (f.dots) { c.fillStyle = f.dots; for (let i = 0; i < 15; i++) { c.beginPath(); c.arc(L * (.2 - (i * 37 % 100) / 100 * .5), H * (-.3 + (i * 53 % 100) / 100 * .42), L * .012 + (i % 3) * L * .004, 0, 7); c.fill(); } }
            if (!f.bars && !f.dots) { c.strokeStyle = 'rgba(0,0,0,.13)'; c.lineWidth = L * .008; for (let x = 0; x < 6; x++) for (let y = 0; y < 4; y++) { c.beginPath(); c.arc(L * (.14 - x * .075), H * (-.3 + y * .2 + (x % 2) * .1), L * .04, -1.2, 1.2); c.stroke(); } } c.restore();
            c.strokeStyle = dk; c.lineWidth = L * .012; c.beginPath(); c.arc(L * .2, 0, H * .36, -1, 1); c.stroke(); c.fillStyle = fin; c.save(); c.translate(L * .13, H * .14); c.rotate(.5 + Math.sin(ph * .7) * .25); c.beginPath(); c.ellipse(-L * .07, 0, L * .08, H * .13, 0, 0, 7); c.fill(); c.restore();
            if (f.whisk) { c.strokeStyle = dk; c.lineWidth = L * .012; for (const s of [-1, 1]) { c.beginPath(); c.moveTo(L * .46, H * .12); c.quadraticCurveTo(L * .56, H * (.25 + s * .2), L * .6, H * (.5 + s * .3)); c.stroke(); } }
            const er = Math.max(1.6, Math.min(H * .1, L * .04)); c.fillStyle = '#fff'; c.beginPath(); c.arc(L * .33, -H * .1, er * 1.35, 0, 7); c.fill(); c.fillStyle = '#1b1b1b'; c.beginPath(); c.arc(L * .34, -H * .1, er * .85, 0, 7); c.fill(); c.restore();
        }
        function sideFish(c, f, x, y, L, dir, ph, a = 1, sil) { c.save(); c.globalAlpha = a; c.translate(x, y); c.scale(dir, 1); fishArt(c, f, L, ph, sil); c.restore(); }
        const SKY = [['#8fd3f4', '#eaf7ee', '#7fb77a', '#a9d18e'], ['#6cc3f5', '#fff4d6', '#6fae5f', '#9ccb74'], ['#f0b483', '#fdebc9', '#b9793f', '#dba15a'], ['#a9c4da', '#f2f7fa', '#c5d5df', '#e6eef2']];
        function layer(name, w, h, fn) { if (PD.bg[name]) return PD.bg[name]; const cv = document.createElement('canvas'); cv.width = Math.ceil(w * PD.q); cv.height = Math.ceil(h * PD.q); const c = cv.getContext('2d'); c.scale(PD.q, PD.q); fn(c, w, h); return PD.bg[name] = cv; }
        function skyArt(c, W, S) { // gökyüzü, tepeler, karşı kıyı; iki yanı birleşir
            const p = SKY[seasonIdx()], g = c.createLinearGradient(0, 0, 0, S); g.addColorStop(0, p[0]); g.addColorStop(1, p[1]); c.fillStyle = g; c.fillRect(0, 0, W, S);
            c.fillStyle = 'rgba(255,255,255,.85)'; for (const [x, y, r] of [[.2, .42, 17], [.72, .3, 22]]) for (const [a, b, k] of [[-1.2, .25, .7], [0, 0, 1], [1.1, .2, .75], [2, .35, .5]]) { c.beginPath(); c.arc(W * x + a * r, S * y + b * r, r * k, 0, 7); c.fill(); }
            const hill = (y, a, n, o, col) => { c.fillStyle = col; c.beginPath(); c.moveTo(0, S); for (let x = 0; x <= W; x += 4) c.lineTo(x, y + Math.sin(x / W * 6.2832 * n + o) * a); c.lineTo(W, S); c.fill(); }; hill(S * .72, S * .07, 1, 1, shadeRgb(p[2], .45)); hill(S * .83, S * .05, 2, 3, shadeRgb(p[2], .2));
            for (let i = 0; i < 17; i++) { const x = (i + .5) / 17 * W, r = 12 + i * 7 % 9; c.fillStyle = shade(i % 3 ? p[2] : p[3], i % 2 ? -.12 : 0); if (i % 4 === 1) { c.beginPath(); c.moveTo(x, S - r * 3.6); c.lineTo(x + r * .85, S - 6); c.lineTo(x - r * .85, S - 6); c.fill(); } else { c.fillRect(x - 1.5, S - r, 3, r); for (const [a, b, k] of [[-.5, -1.1, .75], [.5, -1.05, .75], [0, -1.6, .8]]) { c.beginPath(); c.arc(x + a * r, S + b * r, r * k, 0, 7); c.fill(); } } }
            c.fillStyle = p[3]; c.fillRect(0, S - 9, W, 9); c.fillStyle = 'rgba(70,50,20,.35)'; c.fillRect(0, S - 2, W, 2);
        }
        const shadeRgb = (h, k) => shade(h, k);
        function waterArt(c, W, h) { const g = c.createLinearGradient(0, 0, 0, h); g.addColorStop(0, '#54b8cf'); g.addColorStop(.35, '#2b8fb0'); g.addColorStop(1, '#0f4a6b'); c.fillStyle = g; c.fillRect(0, 0, W, h);
            c.fillStyle = '#0c3b52'; c.beginPath(); c.moveTo(0, h); for (let x = 0; x <= W; x += 6) c.lineTo(x, h - 26 - Math.sin(x * .02) * 10 - Math.sin(x * .051) * 6); c.lineTo(W, h); c.fill(); for (let i = 0; i < 12; i++) { c.fillStyle = i % 2 ? '#1c5670' : '#174a60'; c.beginPath(); c.ellipse(i * 83 % W, h - 20 - i % 3 * 5, 14 + i % 4 * 6, 9 + i % 3 * 4, 0, 0, 7); c.fill(); } }
        function rays(c, S, h) { c.save(); c.globalCompositeOperation = 'lighter'; for (let i = 0; i < 5; i++) { const x = PD.W * (.1 + i * .22) + Math.sin(fish.t * .3 + i) * 18, g = c.createLinearGradient(0, S, 0, S + h * .7); g.addColorStop(0, 'rgba(190,240,255,.11)'); g.addColorStop(1, 'rgba(190,240,255,0)'); c.fillStyle = g; c.beginPath(); c.moveTo(x, S); c.lineTo(x + 26, S); c.lineTo(x - 20, S + h * .7); c.lineTo(x - 90, S + h * .7); c.fill(); } c.restore(); }
        function weeds(c) { const { W, H } = PD; c.lineCap = 'round'; for (let i = 0; i < 11; i++) { const x = (i * 97 + 20) % W, h = 40 + i * 31 % 50; c.strokeStyle = i % 2 ? '#2f7d5c' : '#256a55'; c.lineWidth = 5; c.beginPath(); c.moveTo(x, H - 14); c.bezierCurveTo(x + Math.sin(fish.t + i) * 6, H - 14 - h * .4, x - Math.sin(fish.t + i) * 10, H - 14 - h * .7, x + Math.sin(fish.t * 1.1 + i) * 14, H - 14 - h); c.stroke(); } }
        function surf(c, S) { const { W } = PD, t = fish.t; for (const [a, s, col, dy] of [[4, .022, 'rgba(255,255,255,.35)', 0], [3, .035, 'rgba(255,255,255,.18)', 9]]) { c.strokeStyle = col; c.lineWidth = dy ? 2 : 3; c.beginPath(); for (let x = 0; x <= W; x += 8) c.lineTo(x, S + dy + Math.sin(x * s + t * 1.7 + dy) * a * .6); c.stroke(); } }
        function sideScene(c, S, hud) { const { W, H } = PD; c.drawImage(layer('sky' + S, W, S, skyArt), 0, 0, W, S); c.drawImage(layer('wat' + S, W, H - S, waterArt), 0, S, W, H - S); rays(c, S, H - S); weeds(c); }
        function jetty(c, S) { // iskele ve çiftçi
            const w = PD.W * .33, y = S - 24; c.fillStyle = '#6e4a2b'; for (const x of [16, w - 24]) c.fillRect(x, y, 11, 90); const m = PD.man, h = 176; if (m) { c.drawImage(m, w * .52 - h / 2, y - h * .955, h, h); } c.fillStyle = '#b27c48'; c.fillRect(-4, y, w + 4, 13); c.fillStyle = '#8f5f34'; c.fillRect(-4, y + 10, w + 4, 6); c.strokeStyle = 'rgba(70,40,15,.45)'; c.lineWidth = 1.5; for (let x = 18; x < w; x += 22) { c.beginPath(); c.moveTo(x, y); c.lineTo(x, y + 11); c.stroke(); }
            return { x: w * .52 + 26, y: y - 72, w };
        }
        function rod(c, S, bend, tx, ty) { const j = jetty(c, S), ax = j.x, ay = j.y, ex = ax + 74 + bend * 8, ey = ay - 82 + bend * 46; c.lineCap = 'round'; c.strokeStyle = '#7a4a22'; c.lineWidth = 4; c.beginPath(); c.moveTo(ax - 12, ay + 14); c.quadraticCurveTo(ax + 28, ay - 50, ex, ey); c.stroke(); c.strokeStyle = '#d9a25c'; c.lineWidth = 1.5; c.stroke(); if (tx !== undefined) { c.strokeStyle = 'rgba(255,255,255,.9)'; c.lineWidth = 1.4; c.beginPath(); c.moveTo(ex, ey); c.quadraticCurveTo((ex + tx) / 2, (ey + ty) / 2 + (1 - bend) * 34, tx, ty); c.stroke(); } return { x: ex, y: ey }; }
        function bobber(c, x, y, r = 9) { c.fillStyle = '#fff'; c.beginPath(); c.arc(x, y, r, 0, 7); c.fill(); c.fillStyle = '#e53935'; c.beginPath(); c.arc(x, y, r, Math.PI, 0); c.fill(); c.strokeStyle = 'rgba(0,0,0,.25)'; c.lineWidth = 1; c.beginPath(); c.arc(x, y, r, 0, 7); c.stroke(); c.fillStyle = '#e53935'; c.fillRect(x - 1.5, y - r - 6, 3, 7); }
        function big(c, s, x, y, sz = 26, col = '#fff', a = 1) { c.save(); c.globalAlpha = a; c.font = `900 ${sz}px Nunito, sans-serif`; c.textAlign = 'center'; c.textBaseline = 'middle'; c.lineJoin = 'round'; c.lineWidth = sz * .24; c.strokeStyle = 'rgba(16,52,72,.85)'; c.strokeText(s, x, y); c.fillStyle = col; c.fillText(s, x, y); c.restore(); }
        function pop(s, x, y, col, sz) { PD.tx.push({ s, x: clamp(x, 60, PD.W - 60), y, t: 0, col, sz }); }
        function splash(x, y, n = 12, v = 150) { for (let i = 0; i < n; i++) PD.P.push({ x, y, vx: rnd(-.6, .6) * v, vy: -rnd(.4, 1.2) * v, r: rnd(1.5, 4), t: 0, g: 420, l: .7 }); PD.P.push({ x, y, ring: 1, t: 0, l: .8 }); }
        function bubbles(x, y, n = 3) { for (let i = 0; i < n; i++) PD.P.push({ x: x + rnd(-8, 8), y, vx: rnd(-8, 8), vy: -rnd(30, 70), r: rnd(1.5, 4), t: 0, g: 0, l: 1, b: 1 }); }
        function fxStep(dt) { for (const p of PD.P) { p.t += dt; if (!p.ring) { p.x += p.vx * dt; p.y += p.vy * dt; p.vy += p.g * dt; } } PD.P = PD.P.filter(p => p.t < p.l).slice(-140); for (const t of PD.tx) { t.t += dt; t.y -= dt * 34; } PD.tx = PD.tx.filter(t => t.t < 1.1); }
        function fxDraw(c, flat = .32) { for (const p of PD.P) { const a = 1 - p.t / p.l; if (p.ring) { c.strokeStyle = `rgba(255,255,255,${a * .8})`; c.lineWidth = 2.5; c.beginPath(); c.ellipse(p.x, p.y, 8 + p.t * 60, (8 + p.t * 60) * flat, 0, 0, 7); c.stroke(); } else { c.globalAlpha = a; c.beginPath(); c.arc(p.x, p.y, p.r, 0, 7); if (p.b) { c.strokeStyle = '#d8f5ff'; c.lineWidth = 1.3; c.stroke(); } else { c.fillStyle = '#e6f8ff'; c.fill(); } c.globalAlpha = 1; } } for (const t of PD.tx) big(c, t.s, t.x, t.y, t.sz || 24, t.col || '#fff', clamp((1.1 - t.t) * 3, 0, 1)); }
        function gauge(c, x, y, w, h, v, col, label) { c.fillStyle = 'rgba(10,40,58,.72)'; c.beginPath(); c.roundRect(x - 5, y - 5, w + 10, h + 10, h / 2 + 5); c.fill(); c.fillStyle = 'rgba(255,255,255,.2)'; c.beginPath(); c.roundRect(x, y, w, h, h / 2); c.fill(); if (v > .01) { c.fillStyle = col; c.beginPath(); c.roundRect(x, y, Math.max(h, w * clamp(v, 0, 1)), h, h / 2); c.fill(); } if (label) big(c, label, x + w / 2, y - 19, 15); }

        function pondStep(dt) { if (!fish) return; fish.t += dt; fxStep(dt); (PGO[fish.k] || PGO.hub).step(dt); }
        function pondDraw() { if (!fish) return; const c = PD.c; c.setTransform(PD.q, 0, 0, PD.q, 0, 0); PGO[fish.k].draw(c); }
        function pondDown() { if (fish && PGO[fish.k].down) PGO[fish.k].down(PD.inp.x, PD.inp.y); }
        function pondUp() { if (fish && PGO[fish.k].up) PGO[fish.k].up(); }
        window.addEventListener('keydown', e => { if (!fish) return; if (e.code === 'Space' && !e.repeat && fish.k !== 'hub' && fish.st !== 'end') { e.preventDefault(); PD.inp.d = true; pondDown(); } }); window.addEventListener('keyup', e => { if (fish && e.code === 'Space' && PD.inp.d) { PD.inp.d = false; pondUp(); } });

        const PGO = {
            hub: {
                step(dt) { for (const f of fish.fs) { f.x += f.v * dt; if (f.x > 1.2) f.v = -Math.abs(f.v); if (f.x < -.2) f.v = Math.abs(f.v); } if (Math.floor(fish.t) !== fish.sec) { fish.sec = Math.floor(fish.t); hubCards(); } },
                draw(c) { const S = Math.round(PD.H * .36); sideScene(c, S); for (const f of fish.fs) sideFish(c, f.f, f.x * PD.W, S + 34 + f.y * 60, 62, Math.sign(f.v), fish.t * 6 + f.p, .92); surf(c, S); const bx = PD.W * .76, by = S + Math.sin(fish.t * 2) * 2.5; rod(c, S, 0, bx, by - 14); bobber(c, bx, by); fxDraw(c); }
            },
            // ---- OLTA: at, vuruşu yakala, gerginliği ayarla ----
            olta: {
                S: () => Math.round(PD.H * .42), x: p => mix(PD.W * .48, PD.W * .89, p),
                start() { fish = { k: 'olta', st: 'aim', t: 0, sc: 0, p: 0, bend: 0, sh: [.08, .5, .92].map(p => ({ p, f: pickFish(p), d: rnd(0, 6), y: rnd(56, 130) })) }; pondHead('Olta', 'Uzaktaki gölgeler daha nadir'); pondMsg('Basılı tut, işaret bir gölgenin üstündeyken bırak'); },
                down() { const o = fish; if (o.st === 'aim') { o.hold = o.t; } else if (o.st === 'wait') { if (o.ph === 'bite') return this.hook(); if (o.ph === 'nib') { o.sc++; playSystemBeep('error'); splash(o.bx, this.S(), 6, 80); if (o.sc > 1) return this.lose('Balık ürktü', 'Küçük kıpırtılara aldırma, şamandıra iyice batınca dokun.'); o.ph = 'gone'; o.pt = 0; pondMsg('Erken oldu. Şamandıra iyice batsın'); } } },
                up() { const o = fish; if (o.st !== 'aim' || o.hold === undefined) return; if (baits() < 1) return pondHub(); GAME.bait.n--; setHTML('pd-chip', `Yem ${GAME.bait.n}/${BAIT_MAX}`); o.st = 'fly'; o.ft = 0; o.bx = this.x(o.p); playSystemBeep('normal'); pondMsg(''); o.s = o.sh.slice().sort((a, b) => Math.abs(a.p - o.p) - Math.abs(b.p - o.p))[0]; o.near = Math.abs(o.s.p - o.p) < .13; o.fx = this.x(o.s.p); o.fy = this.S() + o.s.y; },
                hook() { const o = fish; Object.assign(o, { st: 'reel', pr: 0, ten: .3, run: 0, nx: 1.1, slack: 0, tk: 0, x0: o.bx }); haptic('hold'); playSystemBeep('coin'); splash(o.bx, this.S(), 18, 200); pop('Yakaladın', o.bx, this.S() - 50, '#ffe27a', 28); pondMsg('Basılı tut ve sar'); },
                lose(t, s) { pondEnd({ t, s }); },
                step(dt) {
                    const o = fish, S = this.S(); for (const s of o.sh) s.d += dt;
                    if (o.st === 'aim') { o.p = o.hold === undefined ? 0 : .5 - .5 * Math.cos((o.t - o.hold) * 2.3); }
                    if (o.st === 'fly') { o.ft += dt / .6; if (o.ft >= 1) { o.st = 'wait'; o.ph = 'come'; o.pt = 0; o.n = Math.floor(rnd(0, 3)); splash(o.bx, S); playSystemBeep('plop'); pondMsg('Şamandıra iyice batınca dokun'); } }
                    if (o.st === 'wait') {
                        o.pt += dt; const ty = S + 38, side = o.fx > o.bx ? 1 : -1; o.side = o.side || side; const tx = o.bx + o.side * 34, go = (x, y, v) => { const dx = x - o.fx, dy = y - o.fy, d = Math.hypot(dx, dy); if (d < 3) return true; const k = Math.min(1, v * dt / d); o.fx += dx * k; o.fy += dy * k; return false; };
                        if (o.ph === 'come') { if (go(tx, ty, o.near ? 95 : 48)) { o.ph = 'nib'; o.pt = 0; o.gap = rnd(.5, 1.1); } }
                        else if (o.ph === 'nib') { if (o.pt > o.gap) { if (o.n-- > 0) { o.dip = .3; o.pt = 0; o.gap = rnd(.7, 1.4); playSystemBeep('nib'); PD.P.push({ x: o.bx, y: S, ring: 1, t: .3, l: .8 }); } else { o.ph = 'bite'; o.pt = 0; playSystemBeep('plop'); haptic('high'); splash(o.bx, S, 8, 110); } } }
                        else if (o.ph === 'bite') { if (o.pt > (o.s.f.v > 1.5 ? .8 : 1)) { o.sc++; if (o.sc > 1) return this.lose('Balık kaçtı', 'Şamandıra batar batmaz dokun.'); o.ph = 'gone'; o.pt = 0; pondMsg('Kaçırdın, geri geliyor'); } }
                        else if (go(o.bx + o.side * 130, S + 110, 130)) { o.ph = 'come'; o.n = Math.floor(rnd(0, 2)); } o.dip = Math.max(0, (o.dip || 0) - dt);
                    }
                    if (o.st === 'reel') {
                        const f = o.s.f, h = PD.inp.d; o.nx -= dt; if (o.run > 0) { o.run -= dt; if (o.run <= 0) { o.nx = rnd(1.1, 2.3) / Math.sqrt(f.v); pondMsg('Basılı tut ve sar'); } } else if (o.nx <= 0) { o.run = rnd(.8, 1.2) * Math.sqrt(f.v); haptic('hold'); splash(this.fxp(), S, 14, 170); playSystemBeep('plop'); pondMsg('Çırpınıyor, parmağını kaldır', 'warn'); }
                        if (h) { if (o.run > 0) { o.ten += dt * .75 * Math.sqrt(f.v); o.pr += dt * .05; } else { o.ten += dt * .2; o.pr += dt * .235 / (.65 + .35 * f.v); } if ((o.tk -= dt) < 0) { o.tk = .11; playSystemBeep('reel'); } } else { o.ten -= dt * .7; if (o.run > 0) o.pr = Math.max(0, o.pr - dt * .05); }
                        o.ten = Math.max(0, o.ten); o.slack = o.ten < .03 && !(o.run > 0) ? o.slack + dt : 0; if (o.slack > 1.2) pondMsg('Misina gevşedi, sar', 'warn');
                        if (o.ten >= 1) { splash(this.fxp(), S, 10); return this.lose('Misina koptu', 'Balık çırpınırken parmağını kaldır, sakinleşince sar.'); } if (o.slack > 3) return this.lose('Balık kancadan kurtuldu', 'Misinayı uzun süre gevşek bırakma.');
                        if (o.pr >= 1) { o.st = 'land'; o.ft = 0; splash(this.fxp(), S, 24, 240); playSystemBeep('coin'); pondMsg(''); }
                    }
                    if (o.st === 'land') { o.ft += dt / .75; if (o.ft >= 1) { const r = landFish(o.s.f); o.done = 1; pondEnd({ win: 1, pic: fishPic(o.s.f), tag: r.neu ? 'Yeni tür' : r.rec ? 'Yeni rekor' : '', t: r.t, s: r.s, box: o.s.f.box }); } }
                    o.bend += ((o.st === 'reel' ? .25 + o.ten * .75 : o.st === 'land' ? .5 : 0) - o.bend) * Math.min(1, dt * 9);
                },
                fxp() { const o = fish; return mix(o.x0, PD.W * .44, o.pr) + (o.run > 0 ? Math.sin(o.t * 22) * 9 : 0); },
                draw(c) {
                    const o = fish, S = this.S(), W = PD.W; sideScene(c, S); const len = f => f.kg ? 46 + Math.min(44, Math.sqrt(f.kg[1]) * 13) : 40;
                    for (const s of o.sh) if (o.st === 'aim' || s !== o.s) { const x = this.x(s.p) + Math.sin(s.d * .5) * 16, dir = Math.cos(s.d * .5) > 0 ? 1 : -1; sideFish(c, s.f, x, S + s.y, len(s.f), dir, s.d * 5, .55, '#0b3c55'); }
                    let tx, ty, bob = 1; if (o.st === 'aim') { tx = undefined; } else if (o.st === 'fly') { const t = o.ft; tx = mix(W * .38, o.bx, t); ty = S - 120 * (1 - t) - Math.sin(t * Math.PI) * 70; } else if (o.st === 'wait') { tx = o.bx; ty = S + Math.sin(o.t * 2.4) * 2.5 + (o.dip ? Math.sin(o.dip / .3 * Math.PI) * 7 : 0) + (o.ph === 'bite' ? 26 : 0); } else if (o.st === 'reel') { tx = this.fxp(); ty = S + 46 - o.pr * 18 + (o.run > 0 ? Math.sin(o.t * 17) * 8 : Math.sin(o.t * 3) * 4); bob = 0; } else if (o.st === 'land') { tx = mix(W * .44, W * .5, o.ft); ty = S + 28 - Math.sin(o.ft * 2.2) * 150; bob = 0; }
                    if (o.st === 'wait') sideFish(c, o.s.f, o.fx, o.fy, len(o.s.f), o.ph === 'gone' ? o.side : -o.side, o.t * 8, .8, '#0b3c55');
                    if (o.st === 'reel') sideFish(c, o.s.f, tx + len(o.s.f) * .42, ty + 5, len(o.s.f) * 1.1, -1, o.t * (o.run > 0 ? 26 : 9)); surf(c, S); if (o.st === 'end') rod(c, S, 0); else rod(c, S, o.bend, tx, bob && ty !== undefined ? ty - 14 : ty); if (o.st === 'land') { c.save(); c.translate(tx, ty + 34); c.rotate(-1.2 + Math.sin(o.t * 18) * .2); fishArt(c, o.s.f, len(o.s.f) * 1.35, o.t * 22); c.restore(); }
                    if (tx !== undefined && bob) bobber(c, tx, ty);
                    if (o.st === 'aim') { const x = this.x(o.p), hit = o.sh.some(s => Math.abs(s.p - o.p) < .13); c.strokeStyle = hit && o.hold !== undefined ? '#ffe27a' : '#fff'; c.lineWidth = 3.5; c.beginPath(); c.ellipse(x, S, 25, 8, 0, 0, 7); c.stroke(); c.setLineDash([5, 7]); c.lineWidth = 2; c.beginPath(); c.moveTo(x, S + 10); c.lineTo(x, S + 140); c.stroke(); c.setLineDash([]); }
                    fxDraw(c); if (o.st === 'wait' && o.ph === 'bite') big(c, 'Şimdi!', o.bx, S - 54 - Math.sin(o.t * 20) * 4, 38, '#ffe27a');
                    if (o.st === 'reel') { const w = Math.min(320, W - 60), x = (W - w) / 2, y = PD.H - 74; gauge(c, x, y, w, 22, o.ten, o.ten > .72 ? '#ff4d3d' : o.ten > .5 ? '#ffb52e' : '#5fd06a', 'Misina gerginliği'); gauge(c, x, y - 62, w, 14, o.pr, '#ffe27a', 'Kıyıya'); }
                }
            },
            // ---- KEPÇE: üstten görünüş, süreli ----
            kepce: {
                start() { fish = { k: 'kepce', st: 'play', t: 0, left: 25, pts: 0, fs: [], sp: 0, net: null, pads: Array.from({ length: 7 }, (_, i) => ({ x: (i * .37 + .08) % 1, y: .16 + (i * .53 % 1) * .7, r: rnd(24, 38), a: rnd(0, 6) })), swipes: 0 }; for (let i = 0; i < 6; i++) this.add(true); pondHead('Kepçe', 'Altın balık 3 puan, kurbağa 3 saniye götürür'); pondMsg('Balıkların üstüne dokun'); },
                add(any) { const { W, H } = PD, r = Math.random(), ty = r < .09 ? 'gold' : r < .23 ? 'frog' : 'koi', sd = Math.random() < .5 ? 0 : 1, x = any ? rnd(.1, .9) * W : sd ? W + 40 : -40, y = rnd(.2, .88) * H; fish.fs.push({ ty, x, y, a: (sd ? Math.PI : 0) + rnd(-.5, .5), v: ty === 'gold' ? 150 : ty === 'frog' ? 38 : rnd(48, 95), p: rnd(0, 6), c: ['#f0782a', '#e8503a', '#f2efe6', '#5f86a8', '#8a6bb0'][Math.floor(rnd(0, 5))], c2: ['#fff3df', '#ffd9a0', '#f0782a', '#cfe3f0', '#ecdcf7'][Math.floor(rnd(0, 5))], fear: 0 }); },
                down(x, y) { const o = fish; if (o.st !== 'play' || o.net || y < 80) return; o.net = { x, y, t: 0 }; pondMsg(''); },
                step(dt) {
                    const o = fish; if (o.st !== 'play') return; o.left -= dt; o.sp -= dt; if (o.sp <= 0 && o.fs.length < 11) { o.sp = .5; this.add(); }
                    for (const f of o.fs) { f.fear = Math.max(0, f.fear - dt); f.p += dt * (f.fear ? 18 : 9); f.a += Math.sin(f.p * .23 + f.v) * dt * .9; const v = f.v * (f.fear ? 2.1 : 1); f.x += Math.cos(f.a) * v * dt; f.y += Math.sin(f.a) * v * dt; if (f.y < 130 && Math.sin(f.a) < 0 || f.y > PD.H - 50 && Math.sin(f.a) > 0) f.a = -f.a; } o.fs = o.fs.filter(f => f.x > -60 && f.x < PD.W + 60);
                    const n = o.net; if (n) { const was = n.t; n.t += dt; if (was < .13 && n.t >= .13) {
                        splash(n.x, n.y, 9, 90); const got = o.fs.filter(f => Math.hypot(f.x - n.x, f.y - n.y) < 46); n.got = got; o.fs = o.fs.filter(f => !got.includes(f)); const frog = got.some(f => f.ty === 'frog'), p = got.reduce((a, f) => a + (f.ty === 'gold' ? 3 : f.ty === 'koi' ? 1 : 0), 0), ex = p && got.length > 1 && !frog ? got.length - 1 : 0;
                        if (frog) { o.left -= 3; pop('-3 sn', n.x, n.y - 40, '#ff9c8f'); playSystemBeep('error'); } if (p) { o.pts += p + ex; pop(ex ? `${got.length} birden +${p + ex}` : '+' + p, n.x, n.y - (frog ? 70 : 40), p >= 3 ? '#ffe27a' : '#fff', ex ? 28 : 24); playSystemBeep('coin'); } if (!got.length) { playSystemBeep('plop'); for (const f of o.fs) if (Math.hypot(f.x - n.x, f.y - n.y) < 130) { f.fear = 1; f.a = Math.atan2(f.y - n.y, f.x - n.x); } }
                    } if (n.t > .42) o.net = null; }
                    if (o.left <= 0) { o.left = 0; const b = Math.min(4, Math.floor(o.pts / 5)), R = pnd(), rec = o.pts > R.net; if (rec) R.net = o.pts; GAME.inventory.balik += b; GAME.stats.fish += b; addXP(5 + o.pts); pondEnd({ win: o.pts > 4, t: `${o.pts} puan`, tag: rec ? 'Yeni rekor' : '', pic: b ? `<span class="pd-n">${svgI('fish').repeat(b)}</span>` : '', s: b ? `+${b} balık kazandın${b < 4 ? `. ${(b + 1) * 5} puanda bir balık daha` : ', en yüksek ödül'}` : 'Her 5 puan bir balık kazandırır.' }); }
                },
                draw(c) {
                    const o = fish, { W, H } = PD; c.drawImage(layer('top', W, H, (c, W, H) => { const g = c.createRadialGradient(W / 2, H * .5, 40, W / 2, H * .5, H * .62); g.addColorStop(0, '#2f9bb8'); g.addColorStop(.7, '#3fb0bf'); g.addColorStop(1, '#8fd3c0'); c.fillStyle = g; c.fillRect(0, 0, W, H); for (let i = 0; i < 46; i++) { c.fillStyle = `rgba(20,80,100,${.06 + i % 3 * .03})`; c.beginPath(); c.ellipse(i * 71 % W, i * 137 % H, 9 + i % 5 * 4, 6 + i % 4 * 3, i, 0, 7); c.fill(); } for (let i = 0; i < 44; i++) { const e = i % 4, t = i * 61 % 100 / 100, x = e < 2 ? (e ? W : 0) : t * W, y = e < 2 ? t * H : e === 2 ? H : 74; c.fillStyle = ['#a9b0ad', '#c3c6bd', '#8d9794'][i % 3]; c.beginPath(); c.ellipse(x, y, 20 + i % 3 * 6, 15 + i % 4 * 4, i, 0, 7); c.fill(); c.fillStyle = 'rgba(255,255,255,.25)'; c.beginPath(); c.ellipse(x - 4, y - 5, 9, 5, i, 0, 7); c.fill(); } }), 0, 0, W, H);
                    c.strokeStyle = 'rgba(255,255,255,.13)'; c.lineWidth = 3; for (let i = 0; i < 9; i++) { const x = i * 113 % W, y = (i * 191 + o.t * 9) % H; c.beginPath(); c.arc(x, y, 26 + i % 3 * 10, o.t * .3 + i, o.t * .3 + i + 1.4); c.stroke(); }
                    for (const f of o.fs) this.top(c, f); for (const p of o.pads) this.pad(c, p.x * W, p.y * H, p.r, p.a + Math.sin(o.t * .5 + p.a) * .1);
                    fxDraw(c, .9); const n = o.net; if (n) { const k = n.t < .13 ? n.t / .13 : 1, up = n.t > .2 ? (n.t - .2) / .22 : 0; c.save(); c.translate(n.x + (1 - k) * 60 + up * 40, n.y + (1 - k) * 80 - up * 50); c.globalAlpha = 1 - up * .8; c.scale(1 + (1 - k) * .4 + up * .3, 1 + (1 - k) * .4 + up * .3); c.strokeStyle = '#8a5a30'; c.lineWidth = 9; c.lineCap = 'round'; c.beginPath(); c.moveTo(30, 34); c.lineTo(120, 150); c.stroke(); c.fillStyle = 'rgba(255,255,255,.25)'; c.beginPath(); c.arc(0, 0, 44, 0, 7); c.fill(); c.save(); c.clip(); c.strokeStyle = 'rgba(255,255,255,.75)'; c.lineWidth = 1.3; for (let i = -44; i < 90; i += 11) { c.beginPath(); c.moveTo(i - 44, -44); c.lineTo(i + 44, 44); c.moveTo(i + 44, -44); c.lineTo(i - 44, 44); c.stroke(); } c.restore(); if (n.got) for (const f of n.got) this.top(c, { ...f, x: (f.x - n.x) * .5, y: (f.y - n.y) * .5, p: o.t * 30 }); c.strokeStyle = '#d9983f'; c.lineWidth = 7; c.beginPath(); c.arc(0, 0, 44, 0, 7); c.stroke(); c.restore(); }
                    if (o.st === 'play') { gauge(c, 24, 96, W - 48, 14, o.left / 25, o.left < 6 ? '#ff4d3d' : '#ffe27a'); big(c, String(o.pts), W / 2, 142, 44); }
                },
                pad(c, x, y, r, a) { c.save(); c.translate(x, y); c.fillStyle = 'rgba(10,50,70,.25)'; c.beginPath(); c.arc(4, 7, r, 0, 7); c.fill(); c.rotate(a); c.fillStyle = '#4f9f57'; c.beginPath(); c.moveTo(0, 0); c.arc(0, 0, r, .25, 6.03); c.closePath(); c.fill(); c.strokeStyle = '#7cc27a'; c.lineWidth = 1.6; for (let i = 0; i < 7; i++) { c.beginPath(); c.moveTo(0, 0); c.lineTo(Math.cos(.7 + i * .8) * r * .85, Math.sin(.7 + i * .8) * r * .85); c.stroke(); } if (r > 32) for (const [n, k, col] of [[7, .4, '#f5a9c6'], [5, .24, '#fdd9e6']]) { c.fillStyle = col; for (let i = 0; i < n; i++) { c.save(); c.rotate(i / n * 6.283); c.beginPath(); c.ellipse(r * k * .7, 0, r * k * .7, r * .13, 0, 0, 7); c.fill(); c.restore(); } } c.restore(); },
                top(c, f) { c.save(); c.translate(f.x, f.y); c.rotate(f.a); if (f.ty === 'frog') { const k = Math.max(0, Math.sin(f.p * .7)); c.strokeStyle = '#3f8a3a'; c.lineWidth = 6; c.lineCap = 'round'; for (const s of [-1, 1]) { c.beginPath(); c.moveTo(-10, s * 9); c.lineTo(-20 - k * 8, s * (20 - k * 8)); c.lineTo(-30 - k * 12, s * (12 - k * 3)); c.moveTo(9, s * 9); c.lineTo(17, s * 17); c.stroke(); } c.fillStyle = '#5cb04f'; c.beginPath(); c.ellipse(0, 0, 19, 14, 0, 0, 7); c.fill(); c.fillStyle = '#7fcb6d'; c.beginPath(); c.ellipse(-3, 0, 11, 6, 0, 0, 7); c.fill(); for (const s of [-1, 1]) { c.fillStyle = '#fff'; c.beginPath(); c.arc(13, s * 8, 5, 0, 7); c.fill(); c.fillStyle = '#1b1b1b'; c.beginPath(); c.arc(15, s * 8, 2.6, 0, 7); c.fill(); } return c.restore(); }
                    const G = f.ty === 'gold', w = Math.sin(f.p) * 6, s = G ? .85 : 1.05; c.scale(s, s); c.fillStyle = 'rgba(10,50,70,.22)'; c.beginPath(); c.ellipse(2, 9, 25, 9, 0, 0, 7); c.fill(); if (G) { c.fillStyle = `rgba(255,226,122,${.28 + Math.sin(f.p) * .1})`; c.beginPath(); c.arc(0, 0, 34, 0, 7); c.fill(); } const a = G ? '#f7b21c' : f.c, b = G ? '#fff0b0' : f.c2; c.fillStyle = b; for (const q of [-1, 1]) { c.beginPath(); c.ellipse(7, q * 11, 9, 4, q * .9, 0, 7); c.fill(); } c.beginPath(); c.moveTo(-18, 0); c.quadraticCurveTo(-32, w - 9, -40, w * 1.7 - 9); c.quadraticCurveTo(-33, w * 1.4, -40, w * 1.7 + 9); c.quadraticCurveTo(-32, w + 9, -18, 0); c.fill(); c.fillStyle = a; c.beginPath(); c.moveTo(27, 0); c.bezierCurveTo(20, -14, -4, -12, -24, w * .5); c.bezierCurveTo(-4, 12, 20, 14, 27, 0); c.fill(); c.fillStyle = b; c.beginPath(); c.ellipse(2, -2, 8, 4.5, .4, 0, 7); c.fill(); c.beginPath(); c.ellipse(-11, 2, 4, 3, 0, 0, 7); c.fill(); c.fillStyle = '#1b1b1b'; for (const q of [-1, 1]) { c.beginPath(); c.arc(18, q * 6, 2.3, 0, 7); c.fill(); } c.restore(); }
            },
            // ---- DERİN OLTA: inerken kaç, çıkarken topla ----
            derin: {
                M: 24, MAX: 60, S: 0,
                start() { const o = fish = { k: 'derin', st: 'down', t: 0, y: 30, x: PD.W / 2, got: [], es: [], cam: -PD.H * .42, v: 60, inv: 0, max: 0 }, M = this.M; PD.inp.x = PD.W / 2;
                    for (let y = 280; y < (this.MAX + 6) * M; y += rnd(74, 108)) { const d = y / M; if (d > 9 && Math.random() < .17) { o.es.push({ log: 1, x: rnd(.15, .85) * PD.W, y, v: rnd(-26, 26), p: rnd(0, 6), r: 30 }); continue; } const L = FISH.filter(f => f.kg && f.d <= d && (f.s === undefined || f.s === seasonIdx())), W = f => f.w * (f.d ? 1 + d / 24 : 1 - d / 90); let r = Math.random() * L.reduce((a, f) => a + W(f), 0), f = L[0]; for (const q of L) { if (r < W(q)) { f = q; break; } r -= W(q); } const len = 44 + Math.min(40, Math.sqrt(f.kg[1]) * 11); o.es.push({ f, len, x: rnd(.1, .9) * PD.W, y, v: rnd(30, 62) * f.v * (Math.random() < .5 ? -1 : 1), p: rnd(0, 6) }); }
                    if (Math.random() < .4) o.es.push({ f: { n: 'Sandık', chest: 1 }, len: 54, x: rnd(.2, .8) * PD.W, y: (this.MAX - 2) * M, v: 0, p: 0 }); pondHead('Derin Olta', 'Kütüğe çarparsan son balığın düşer'); pondMsg('Parmağını kaydır, inerken balıklardan kaç'); },
                turn() { const o = fish; o.st = 'up'; o.max = Math.round(o.y / this.M); o.v = -30; haptic('hold'); pondMsg(o.got.length < 5 ? 'Şimdi topla, en fazla 5 balık' : ''); },
                step(dt) {
                    const o = fish; if (o.st !== 'down' && o.st !== 'up') return; const M = this.M, dn = o.st === 'down'; o.inv = Math.max(0, o.inv - dt); o.x += (clamp(PD.inp.x, 20, PD.W - 20) - o.x) * Math.min(1, dt * 11); o.v += ((dn ? 225 : -185) - o.v) * Math.min(1, dt * 2.2); o.y += o.v * dt; o.cam += (o.y - PD.H * (dn ? .4 : .58) - o.cam) * Math.min(1, dt * 5); if (Math.random() < dt * 3) bubbles(o.x, o.y - o.cam - 10, 1); if (o.t > 2.6 && dn) pondMsg('');
                    for (const e of o.es) { e.p += dt * 7; e.x += e.v * dt; if (e.x < 26 && e.v < 0 || e.x > PD.W - 26 && e.v > 0) e.v = -e.v; }
                    for (const e of o.es) { const hw = e.log ? 32 : e.len * (dn ? .3 : .46), hh = e.log ? 15 : Math.max(13, e.len * (e.f.h || .8) * .5); if (Math.abs(e.x - o.x) > hw + 9 || Math.abs(e.y - o.y) > hh + 9 || o.inv > 0 || Math.abs(e.y - o.cam) > 2000) continue;
                        if (e.log) { o.inv = 1; playSystemBeep('error'); const l = o.got.pop(); pop(l ? 'Balık düştü' : 'Kütük', o.x, o.y - o.cam - 40, '#ff9c8f'); if (dn) this.turn(); continue; } if (o.got.length >= 5) continue; if (dn) this.turn(); e.gone = 1; o.got.push(e); playSystemBeep('coin'); pop(e.f.n, o.x, o.y - o.cam - 44, e.f.gold || e.f.chest ? '#ffe27a' : '#fff', 22); if (o.got.length === 5) pondMsg('Kanca doldu, kütüklerden kaç'); o.inv = .12; } o.es = o.es.filter(e => !e.gone);
                    if (o.st === 'down' && o.y >= this.MAX * M) { o.y = this.MAX * M; this.turn(); } if (o.st === 'up' && o.y <= 6) this.finish();
                },
                finish() { const o = fish, R = pnd(), rec = o.max > R.deep; if (rec) R.deep = o.max; let gold = 0, neu = 0, n = 0; const pics = []; for (const e of o.got) { if (e.f.chest) { const g = marketBase() * 12; addMoney(g); gold += g; } else { const r = logFish(e.f); n++; gold += r.gold; if (r.neu) neu++; } pics.push(fishPic(e.f)); } GAME.inventory.balik += n; addXP(5 + o.got.length * 5); splash(o.x, -o.cam, 20, 200);
                    const names = [...new Set(o.got.filter(e => !e.f.chest).map(e => e.f.n))].join(', '); pondEnd({ win: o.got.length, t: `${o.max} metreye indin`, tag: neu ? 'Yeni tür' : rec ? 'Yeni rekor' : '', pic: pics.length ? `<span class="pd-many">${pics.join('')}</span>` : '', s: o.got.length ? [n ? `+${n} balık (${names})` : '', gold ? `+${fmtN(gold)} altın` : ''].filter(Boolean).join(', ') : 'Dönüş yolunda balıkların üstünden geç.' }); },
                draw(c) {
                    const o = fish, { W, H } = PD, M = this.M, top = -o.cam, d = clamp(o.cam / (this.MAX * M), 0, 1), g = c.createLinearGradient(0, 0, 0, H); g.addColorStop(0, mixHex('#4fb4cd', '#0d3a5c', clamp(d * 1.5, 0, 1))); g.addColorStop(1, mixHex('#1f7fa3', '#051c33', clamp(d * 1.3 + .1, 0, 1))); c.fillStyle = g; c.fillRect(0, 0, W, H);
                    if (d < .45) { c.globalAlpha = 1 - d / .45; rays(c, Math.max(0, top), H); c.globalAlpha = 1; } for (let i = 0; i < 16; i++) { const y = ((i * 211 - o.cam * .6) % (H + 80) + H + 80) % (H + 80) - 40, s = i % 2; c.fillStyle = 'rgba(0,20,40,.22)'; c.beginPath(); c.ellipse(s ? W + 6 : -6, y, 30 + i % 4 * 12, 46 + i % 3 * 14, 0, 0, 7); c.fill(); }
                    if (top > 0) { c.save(); c.translate(0, top - H * .64); c.drawImage(layer('dsky', W, H * .64, skyArt), 0, 0, W, H * .64); c.restore(); surf(c, top); }
                    const by = (this.MAX + 3) * M - o.cam; if (by < H + 60) { c.fillStyle = '#0a2636'; c.beginPath(); c.moveTo(0, H); for (let x = 0; x <= W; x += 8) c.lineTo(x, by + Math.sin(x * .03) * 9); c.lineTo(W, H); c.fill(); }
                    c.fillStyle = 'rgba(255,255,255,.55)'; c.textAlign = 'left'; c.font = '800 13px Nunito, sans-serif'; for (let m = 10; m <= this.MAX; m += 10) { const y = m * M - o.cam; if (y > 80 && y < H) { c.fillRect(0, y, 12, 2); c.fillText(m + ' m', 17, y + 5); } }
                    if (d > .3) { const L = c.createRadialGradient(o.x, o.y - o.cam, 10, o.x, o.y - o.cam, 190); L.addColorStop(0, `rgba(190,235,255,${(d - .3) * .5})`); L.addColorStop(1, 'rgba(190,235,255,0)'); c.fillStyle = L; c.fillRect(0, 0, W, H); }
                    for (const e of o.es) { const y = e.y - o.cam; if (y < -60 || y > H + 60) continue; if (e.log) { c.save(); c.translate(e.x, y); c.rotate(Math.sin(e.p * .2) * .12); c.fillStyle = '#6b4526'; c.beginPath(); c.roundRect(-38, -13, 76, 26, 12); c.fill(); c.strokeStyle = '#4c2f18'; c.lineWidth = 2; for (const q of [-5, 4]) { c.beginPath(); c.moveTo(-26, q); c.lineTo(18, q); c.stroke(); } c.fillStyle = '#d9ab74'; c.beginPath(); c.ellipse(31, 0, 8, 12, 0, 0, 7); c.fill(); c.strokeStyle = '#a87842'; c.beginPath(); c.ellipse(31, 0, 4, 6, 0, 0, 7); c.stroke(); c.restore(); } else sideFish(c, e.f, e.x, y, e.len, e.v < 0 ? -1 : 1, e.p); }
                    const hy = o.y - o.cam; c.strokeStyle = 'rgba(255,255,255,.8)'; c.lineWidth = 1.6; c.beginPath(); c.moveTo(W / 2, Math.max(0, top)); c.quadraticCurveTo(mix(W / 2, o.x, .7), hy * .5, o.x, hy - 16); c.stroke(); o.got.forEach((e, i) => { c.save(); c.translate(o.x + (i - (o.got.length - 1) / 2) * 13, hy + 18); c.rotate(-1.57 + (i - (o.got.length - 1) / 2) * .3 + Math.sin(o.t * 9 + i) * .08); c.translate(-e.len * .36, 0); fishArt(c, e.f, e.len * .85, o.t * 14 + i); c.restore(); });
                    c.globalAlpha = o.inv > .2 && Math.sin(o.t * 40) > 0 ? .4 : 1; c.strokeStyle = '#eef3f5'; c.lineWidth = 4.5; c.lineCap = 'round'; c.beginPath(); c.moveTo(o.x, hy - 16); c.lineTo(o.x, hy + 4); c.arc(o.x - 8, hy + 4, 8, 0, 2.7); c.stroke(); c.globalAlpha = 1; fxDraw(c);
                    if (o.st !== 'end') { big(c, `${Math.max(0, Math.round(o.y / M))} m`, W / 2, 112, 36); if (o.st === 'up') for (let i = 0; i < 5; i++) { c.fillStyle = i < o.got.length ? '#ffe27a' : 'rgba(255,255,255,.3)'; c.beginPath(); c.arc(W / 2 + (i - 2) * 24, 144, 8, 0, 7); c.fill(); } }
                }
            },
            // ---- TAŞ SEKTİRME: ritim ----
            tas: {
                S: () => Math.round(PD.H * .56),
                start() { fish = { k: 'tas', st: 'ready', t: 0, n: 0, m: 0, wx: 0, cam: 0, tp: false, pf: 0, rings: [] }; const ms = 120000 - (Date.now() - pnd().at); pondHead('Taş Sektir', ms > 0 ? `Altın ödülü ${sureYaz(ms)} sonra, rekor her zaman` : 'Altın ödülü hazır'); pondMsg('Atmak için dokun'); },
                win() { return Math.max(.085, .17 - fish.n * .006); },
                fly(q) { const o = fish; o.T = Math.max(.5, 1.05 * Math.pow(.955, o.n)); o.h = 95 * Math.max(.4, Math.pow(.95, o.n)) * (q ? 1.12 : 1); o.dx = 165 + (q ? 28 : 0); o.x0 = o.wx; o.ft = 0; o.tp = null; },
                down() { const o = fish; if (o.st === 'ready') { o.st = 'fly'; this.fly(); o.T = .95; o.ft = .3; playSystemBeep('normal'); return pondMsg('Halka taşa değdiği an dokun'); } if (o.st !== 'fly' || o.tp !== null) return; const e = o.ft - o.T; if (e < -.42) return; o.tp = Math.abs(e); if (e >= 0) this.touch(); else if (o.tp > this.win()) pop('Erken', PD.W * .36, this.S() - 90, '#ff9c8f'); },
                touch() { const o = fish, S = this.S(), W = this.win(); if (o.tp === null || o.tp > W) { o.st = 'sink'; o.ft = 0; splash(PD.W * .36, S, 20, 170); playSystemBeep('plop'); return; } const q = o.tp < W * .42; o.n++; o.pf = q ? o.pf + 1 : 0; o.m += rnd(2.6, 3.4) + (q ? 1.2 : 0); o.wx = o.x0 + o.dx; o.rings.push({ x: o.wx, t: 0 }); splash(PD.W * .36, S, q ? 16 : 9, q ? 170 : 110); playSystemBeep(q ? 'coin' : 'skip'); pop(q ? o.pf > 1 ? `Tam isabet x${o.pf}` : 'Tam isabet' : 'Güzel', PD.W * .36, S - 96, q ? '#ffe27a' : '#fff'); pondMsg(''); this.fly(q); },
                step(dt) { const o = fish; for (const r of o.rings) r.t += dt; o.rings = o.rings.filter(r => r.t < 2.4);
                    if (o.st === 'fly') { o.ft += dt; const k = Math.min(1, o.ft / o.T); o.wx = o.x0 + o.dx * k; if (o.ft >= o.T) { if (o.tp !== null) this.touch(); else if (o.ft >= o.T + Math.min(.11, this.win())) this.touch(); } } o.cam += (o.wx - o.cam) * Math.min(1, dt * 12);
                    if (o.st === 'sink') { o.ft += dt; if (o.ft > .8) { const R = pnd(), rec = o.n > R.skip, pay = o.n > 0 && Date.now() - R.at >= 120000; if (rec) R.skip = o.n; let s = `${Math.round(o.m)} metre gitti`; if (pay) { const g = Math.round(marketBase() * .5 * Math.min(12, o.n)); R.at = Date.now(); addMoney(g); addXP(o.n * 2); s += `, +${fmtN(g)} altın`; } pondEnd({ win: o.n > 2, t: o.n ? `${o.n} kez sekti` : 'Taş battı', tag: '', s: rec && o.n ? s + '. Yeni rekor!' : s }); } } },
                draw(c) {
                    const o = fish, S = this.S(), { W, H } = PD, sx = W * .36, wrap = (v, w) => (v % w + w) % w; const sk = layer('tsky', W, S, skyArt), ox = wrap(o.cam * .16, W); c.drawImage(sk, -ox, 0, W, S); c.drawImage(sk, W - ox - .5, 0, W, S); c.drawImage(layer('twat', W, H - S, (c, W, h) => { const g = c.createLinearGradient(0, 0, 0, h); g.addColorStop(0, '#8fd6e2'); g.addColorStop(.3, '#47aac6'); g.addColorStop(1, '#1b6f95'); c.fillStyle = g; c.fillRect(0, 0, W, h); }), 0, S, W, H - S);
                    for (let i = 0; i < 26; i++) { const z = i / 26, y = S + 8 + z * z * (H - S), x = wrap(i * 173 - o.cam * (.4 + z * 1.3), W + 160) - 80; c.fillStyle = `rgba(255,255,255,${.2 + z * .1})`; c.beginPath(); c.ellipse(x, y, 16 + z * 46, 1.5 + z * 3, 0, 0, 7); c.fill(); }
                    for (let i = 0; i < 4; i++) { const x = wrap(i * 260 + 60 - o.cam * 1.35, 1040) - 120; PGO.kepce.pad.call(0, { __proto__: null, save() { c.save(); }, restore() { c.restore(); }, translate(a, b) { c.translate(a, b); c.scale(1, .36); }, rotate(a) { c.rotate(a); }, beginPath() { c.beginPath(); }, arc(...a) { c.arc(...a); }, moveTo(...a) { c.moveTo(...a); }, lineTo(...a) { c.lineTo(...a); }, closePath() { c.closePath(); }, fill() { c.fill(); }, stroke() { c.stroke(); }, ellipse(...a) { c.ellipse(...a); }, set fillStyle(v) { c.fillStyle = v; }, set strokeStyle(v) { c.strokeStyle = v; }, set lineWidth(v) { c.lineWidth = v; } }, x, S + (H - S) * (.4 + i % 2 * .28), 34 + i % 3 * 12, i); }
                    for (const r of o.rings) { c.strokeStyle = `rgba(255,255,255,${.7 * (1 - r.t / 2.4)})`; c.lineWidth = 3; for (const k of [1, .55]) { c.beginPath(); c.ellipse(sx + r.x - o.cam, S + 40, (14 + r.t * 42) * k, (14 + r.t * 42) * k * .3, 0, 0, 7); c.stroke(); } }
                    const G = S + 40; if (o.st === 'fly') { const lx = sx + o.x0 + o.dx - o.cam, r = Math.max(0, (o.T - o.ft)) / o.T, hot = Math.abs(o.ft - o.T) < this.win(); c.strokeStyle = hot ? '#ffe27a' : '#fff'; c.lineWidth = hot ? 6 : 4; c.beginPath(); c.ellipse(lx, G, 22 + r * 78, (22 + r * 78) * .34, 0, 0, 7); c.stroke(); c.fillStyle = hot ? 'rgba(255,226,122,.55)' : 'rgba(255,255,255,.28)'; c.beginPath(); c.ellipse(lx, G, 22, 7.5, 0, 0, 7); c.fill(); }
                    let y = G - 60, x = sx; if (o.st === 'fly') { const k = Math.min(1, o.ft / o.T); y = G - 6 - 4 * o.h * k * (1 - k); x = sx + o.wx - o.cam; } else if (o.st === 'sink') y = G + o.ft * 50; if (o.st !== 'end') { if (o.st !== 'sink') { c.fillStyle = 'rgba(10,50,70,.28)'; c.beginPath(); c.ellipse(x, G, 15, 4, 0, 0, 7); c.fill(); } c.save(); c.globalAlpha = o.st === 'sink' ? clamp(1 - o.ft * 1.6, 0, 1) : 1; c.translate(x, y); c.rotate(-.12 + Math.sin(o.t * 24) * .07); c.fillStyle = '#5d686e'; c.beginPath(); c.ellipse(0, 2, 19, 9, 0, 0, 7); c.fill(); c.fillStyle = '#8b979d'; c.beginPath(); c.ellipse(0, -1, 18, 7, 0, 0, 7); c.fill(); c.fillStyle = '#b6c0c5'; c.beginPath(); c.ellipse(-5, -3, 8, 2.4, -.1, 0, 7); c.fill(); c.restore(); }
                    fxDraw(c); if (o.st !== 'end') { big(c, String(o.n), W / 2, 140, 64); big(c, `${Math.round(o.m)} m`, W / 2, 186, 20, '#dff5ff'); }
                }
            }
        };

        // ============ OLAY DÜĞMELERİ ============
        function busyTutorial() { return GAME.guide < G_JOBS || (GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7) || (GAME.tutorialStep === 0 && GAME.fixedQuestIndex === 0); }
        function renderEvents() {
            const now = Date.now(), L = [], v = GAME.visit, m = ms => mmssT(ms); if (v && v.who) L.push(`<button onclick="World.look('visit');openVisit()"><img alt="" src="${face(v.who)}"><span>${FRIENDS_DB[v.who].name}<small>${m(v.until - now)}</small></span></button>`);
            if (festOn()) { const r = festRows().findIndex(x => x[2]) + 1; L.push(`<button class="fe" onclick="showFest()">${svgI('trophy')}<span>${FESTS[GAME.fest.kind].name}<small>${r}. sıra, ${m(GAME.fest.end - now)}</small></span></button>`); } const c = World.crowCount(); if (c) L.push(`<button class="cr" onclick="World.look('crow')">${svgI('crow')}<span>${c} karga<small>Kovala</small></span></button>`);
            if (GAME.obstacles.some(o => o.t === 'hazine' && !o.end)) L.push(`<button onclick="World.look('hazine')">${svgI('chest')}<span>Hazine<small>Kazmaya git</small></span></button>`); const q = GAME.truck; if (q && q.on) L.push(`<button onclick="World.openObj('truck')">${svgI('truck')}<span>Kamyon<small>${m(q.until - now)}</small></span></button>`); if (finaleReady() && !GAME.flags.storyDone) L.push(`<button class="fe" onclick="switchView('dost')">${svgI('crown')}<span>Büyük Şenlik<small>Hazır</small></span></button>`); if (!uiPressed) setHTML('events', L.join(''));
        }
        const mmssT = ms => { const s = Math.max(0, Math.ceil(ms / 1000)); return Math.floor(s / 60) + ':' + ('0' + s % 60).slice(-2); };
        function v8Init() { GAME.seeds = Object.assign({ dag: 0, beyaz: 0, altin: 0 }, GAME.seeds); GAME.hearts = GAME.hearts || {}; for (const id in GAME.producers) { delete GAME.producers[id].left; delete GAME.producers[id].hold; } for (const k of ['dag', 'beyaz', 'altin', 'balik', 'tavuk']) GAME.inventory[k] = GAME.inventory[k] || 0; GAME.stats = Object.assign({ visits: 0, fests: 0, crows: 0, fish: 0, feeds: 0, k_dag: 0, k_beyaz: 0, k_altin: 0 }, GAME.stats); }
        function v8Tick() { visitTick(); festTick(); crowTick(); henTick(); renderEvents(); renderSeedChip(); if (viewOpen('dost') && !uiPressed) renderFriends(); }
        // ============ KALP ŞARTLARI: hikâye çiftlikle birlikte ilerler ============
        const FRIEND_LVL = { cemile: 1, riza: 2, defne: 3, nuri: 4, aylin: 5 };
        const isMet = k => GAME.areaLvl >= FRIEND_LVL[k] && (k === 'cemile' || GAME.introLvl >= FRIEND_LVL[k]) || (GAME.hearts[k] | 0) > 0;
        const RQ = {
            lvl: n => ({ t: `Çiftlik seviyesi ${n}`, v: GAME.areaLvl, n }), tesis: n => ({ t: `${n} tesis kur`, v: Object.keys(GAME.producers).length, n }), sv: (id, n) => ({ t: `${BUILDINGS_DB.find(b => b.id === id).name} Sv. ${n}`, v: GAME.producers[id] ? GAME.producers[id].level : 0, n }),
            engel: n => ({ t: `${n} engel kaldır`, v: GAME.stats.obstacles, n }), besle: n => ({ t: `Hayvanları ${n} kez besle`, v: GAME.stats.feeds, n }), karga: n => ({ t: `${n} karga kovala`, v: GAME.stats.crows, n }), guzel: n => ({ t: `${n} güzellik puanı`, v: Math.floor(beautyPoints()), n }), balik: n => ({ t: `${n} balık tut`, v: GAME.stats.fish, n }),
            harita: () => ({ t: 'Hazine haritasını tamamla', v: GAME.stats.treasure || GAME.stats.maps ? 4 : GAME.book.map, n: 4 }), hazine: () => ({ t: 'Gömülü hazineyi bul', v: GAME.stats.treasure, n: 1 }), mektup: n => ({ t: `${n} kayıp mektup bul`, v: GAME.book.letters.length, n }), mevsim: n => ({ t: `${n} mevsim geçir`, v: GAME.stats.seasons, n }), altin: n => ({ t: `${n} altın çilek yetiştir`, v: GAME.stats.k_altin, n })
        };
        const HEART_REQ = { // [2., 3., 4., 5. kalp]
            cemile: [() => [RQ.lvl(3)], () => [RQ.lvl(5), RQ.sv('jam_factory', 5)], () => [RQ.lvl(7), RQ.tesis(3)], () => [RQ.lvl(8), RQ.altin(5)]],
            riza:   [() => [RQ.lvl(4)], () => [RQ.lvl(6), RQ.engel(20)], () => [RQ.tesis(4)], () => [RQ.tesis(6)]],
            defne:  [() => [RQ.lvl(4), RQ.besle(1)], () => [RQ.lvl(6), RQ.besle(8)], () => [RQ.lvl(7), RQ.guzel(40)], () => [RQ.lvl(8), RQ.karga(20)]],
            nuri:   [() => [RQ.lvl(5), RQ.balik(3)], () => [RQ.lvl(6), RQ.balik(8)], () => [RQ.lvl(7), RQ.harita()], () => [RQ.lvl(8), RQ.hazine()]],
            aylin:  [() => [RQ.lvl(6)], () => [RQ.lvl(6), RQ.mektup(3)], () => [RQ.lvl(7), RQ.mevsim(8)], () => [RQ.lvl(8), RQ.mektup(8)]]
        };
        function heartReqs(k) { const h = GAME.hearts[k] | 0; return h < 1 || h > 4 ? [] : HEART_REQ[k][h - 1](); }
        function reqDone(k) { return heartReqs(k).every(q => q.v >= q.n); }

        // ============ TANITIMLAR: her yenilik kendi seviyesinde, bir köylüyle gelir ============
        const UNLOCKS = { 2: 'Rıza Usta ve yardımcılar', 3: 'Defne, kargalar, korkuluk, kedi evi ve kayıp mektuplar', 4: 'Bereketli toprak (her hasatta 2 çilek), Balıkçı Nuri, balık göleti ve tavuk kümesi', 5: 'Aylin Öğretmen, mevsim şenlikleri ve sera', 6: 'Usta Mutfağı, Bereketli toprak (her hasatta 3 çilek), Dağ çileği ve kamyon siparişi', 7: 'Fidanlık, beyaz çilek ve arı kovanı', 8: 'Sefer kervanı, Bereketli toprak (her hasatta 4 çilek)', 9: 'Üçüncü ocak', 10: 'Altıncı raf' };
        const INTROS = {
            2: { s: [['riza', 'Kolay gelsin. Ben Rıza, köyün marangozuyum. Bu çiftliğin çatısını ben çakmıştım.'], ['riza', 'Tek başına yetişemezsin bu kadar işe. Köyden sana yardımcı bulurum. Ekip düğmesine bak.'], ['riza', 'Al şu parayı da, ilk yardımcının masrafına say.']], g: () => { addMoney(400); return '400 altın'; } },
            3: { s: [['defne', 'Hey! Çileklerine kargalar göz koymuş, gördüm! Ben Defne.'], ['defne', 'Dokunursan kaçarlar. Korkuluk da dikebilirsin. Ama en iyisi kedi, balık verince hepsini kovalar!'], ['defne', 'Bir de engellerin altına iyi bak. Zehra Nine toprağa bir şeyler gömermiş, dedem söyledi.']], g: () => { addMoney(1500); return 'Korkuluk için 1.500 altın'; } },
            4: { s: [['nuri', 'Selamünaleyküm. Bana Balıkçı Nuri derler. Bu vadinin göletini ninenle birlikte kazmıştık.'], ['nuri', 'Yenisini kur, balığı benden. Tuttuğunu kediye ver, tavuğa ver, ikisi de işine yarar.']], g: () => { GAME.inventory.balik += 5; return '5 balık'; } },
            5: { s: [['aylin', 'Merhaba, ben Aylin. Köy okulunun öğretmeniyim.'], ['aylin', 'Köylü eskiden her mevsimin sonunda küçük bir yarışma yaparmış. Onu yeniden başlatıyoruz, sen de katıl.'], ['aylin', 'Bu arada kış sert geçer buralarda. Tarlalarının yanına bir sera iyi olur.']], g: () => { GAME.inventory.seed += 20; return '20 tohum'; } },
            6: { s: [['cemile', 'Evladım, yukarı yamaçtan sana bir şey getirdim. Dağ çileği tohumu.'], ['cemile', 'Küçüktür ama kokusu bütün odayı sarar. En çok sonbaharı sever.'], ['cemile', 'Adın duyuldu artık. Şehirden kamyon da gelecekmiş, büyük sipariş isterlermiş.']], g: () => { GAME.seeds.dag += 8; return '8 dağ çileği tohumu'; } },
            7: { s: [['aylin', 'Okulun eski dolabında ninenin kuru bitki defterini buldum. Arasında beyaz çilek tohumları vardı.'], ['zehra', '"Beyazı kışa sakla. Herkes üşürken o tatlanır."'], ['aylin', 'Yanına bir de arı kovanı koyarsan tarlaların şenlenir.']], g: () => { GAME.seeds.beyaz += 8; return '8 beyaz çilek tohumu'; } },
            8: { s: [['nuri', 'Ninenin eski kervan arabasını ahırda buldum. Tekerleğini yağladım, yola hazır.'], ['nuri', 'Sefer düğmesinden şehirlere mal gönder. Her şehir sana kalıcı bir şey kazandırır.']], g: () => { addMoney(100000); return 'Yol masrafı için 100.000 altın'; } },
            9: { s: [['cemile', 'Mutfağa bir ocak daha sığdırdık evladım. Üç tencere birden kaynar artık.'], ['cemile', 'Köylü ustalık isteyen tatları da sormaya başladı. Rağbete bak, ona göre pişir.']], g: () => { GAME.seeds.altin += 4; return '4 altın çilek tohumu'; } },
            10: { s: [['riza', 'Tezgâhına bir raf daha çaktım. Bundan sonrası için vadide tahta kalmadı!'], ['cemile', 'Zehra görseydi gözleri dolardı. Bu çiftlik artık vadinin en büyüğü.']], g: () => { addMoney(1500000); return '1.500.000 altın'; } }
        };
        // ============ SEVİYE VE ARAZİ EKRANLARI ============
        const landNeed = n => Math.floor(420000 * Math.pow((n - 5) / 95, 2)); // checkAndBuyLandRight ile aynı formül
        const NEWS_IC = [['Rıza', '@riza'], ['Defne', '@defne'], ['Nuri', '@nuri'], ['Aylin', '@aylin'], ['yardımcı', 'user'], ['karga', 'crow'], ['korkuluk', '#korkuluk'], ['kedi evi', '#kedievi'], ['mektup', 'scroll'], ['gölet', '#golet'], ['mutfağı', '#mutfak'], ['ocak', '#mutfak'], ['raf', 'shop'], ['sefer', 'truck'], ['fidanlık', '#fidanlik'], ['kümes', '#kumes'], ['şenlik', 'tent'], ['sera', '#sera'], ['Dağ çileği', 'bdag'], ['kamyon', 'truck'], ['Beyaz', 'bbeyaz'], ['kovan', '#kovan']], NFACE = {};
        function newsHTML(l) { const t = UNLOCKS[l]; if (!t) return ''; return t.split(/, | ve /).map(p => { const k = (NEWS_IC.find(q => p.toLocaleLowerCase('tr-TR').includes(q[0].toLocaleLowerCase('tr-TR'))) || [0, 'star'])[1], im = k[0] === '@' ? `<img alt="" src="${NFACE[k] || (NFACE[k] = World.face(k.slice(1)))}">` : k[0] === '#' ? thumb(k.slice(1)) : svgI(k); return `<div><span>${im}</span><b>${p[0].toLocaleUpperCase('tr-TR') + p.slice(1)}</b></div>`; }).join(''); }
        const xpBar = (a, b) => `<div class="lv-x"><i><s style="width:${Math.max(3, Math.min(100, (GAME.xp - a) / (b - a) * 100)).toFixed(1)}%"></s></i><div><span>${svgI('star')}<b>${GAME.xp.toLocaleString('tr-TR')}</b> / ${b.toLocaleString('tr-TR')}</span><em>${Math.max(0, b - GAME.xp).toLocaleString('tr-TR')} XP kaldı</em></div></div>`;
        function miniMap(l) { // gerçek harita: açık alan, sıradaki alan, tarlalar ve tesisler
            const r = (a, c) => `<rect x="${a[0]}" y="${a[1]}" width="${a[2] - a[0]}" height="${a[3] - a[1]}" rx="1.500" ${c}/>`, n = FARM_AREAS[l]; let h = '<rect width="32" height="32" rx="3" fill="#3f7d3a"/>'; for (let i = 0; i < 46; i++) h += `<circle cx="${(i * 7.3 + i % 5) % 32}" cy="${(i * 11.7) % 32}" r="${1 + i % 3 * .3}" fill="${i % 2 ? '#35702f' : '#4c8d43'}"/>`;
            if (n) h += r(n.alan, 'fill="#a9d977" fill-opacity=".55" stroke="#fff3b0" stroke-width=".5" stroke-dasharray="1.300 1"'); h += r(FARM_AREAS[l - 1].alan, 'fill="#9fd069" stroke="#fff" stroke-width=".5"'); for (const t of GAME.farm) if (t.cx !== undefined) h += `<rect x="${t.cx + .08}" y="${t.cz + .08}" width=".84" height=".84" rx=".15" fill="#7a4a2a"/>`;
            for (const [x, z, c] of World.spots()) h += `<rect x="${x - 1.3}" y="${z - 1.2}" width="2.600" height="2.400" rx=".5" fill="${c}" stroke="#fff" stroke-width=".25"/>`; return `<svg class="lv-map" viewBox="0 0 32 32" role="img" aria-label="Çiftliğin haritası">${h}</svg>`;
        }
        function showFarmLevel() {
            playSystemBeep('click'); const l = GAME.areaLvl, n = FARM_AREAS[l], news = n ? newsHTML(l + 1) : '';
            showModal(`<span class="lv-b"><svg viewBox="0 0 100 96"><path d="M50 3l14 29 32 4-23 22 6 32-29-16-29 16 6-32L4 36l32-4z"/></svg><b>${l}</b></span>Çiftlik Seviyesi`, `<div class="lv">${n ? xpBar(FARM_AREAS[l - 1].xp, n.xp) : '<p class="lv-max">En yüksek seviyedesin, haritanın tamamı senin.</p>'}<div class="lv-a">${miniMap(l)}<div><div class="now"><small>Açık alan</small><b>${areaText(l).replace('x', ' x ')}</b></div>${n ? `<div class="nx"><small>Seviye ${l + 1}</small><b>${areaText(l + 1).replace('x', ' x ')}</b><em>Orman geri çekilir</em></div>` : ''}</div></div>${news ? `<h4>Seviye ${l + 1} ile gelecekler</h4><div class="lv-n">${news}</div>` : ''}<div class="lv-r">${FARM_AREAS.map((a, i) => `<i class="${i + 1 < l ? 'ok' : i + 1 === l ? 'on' : ''}">${i + 1}</i>`).join('')}</div></div>`, [{ text: 'Tamam', bg: '#35a04c' }]);
        }
        function showLandLimitInfo() {
            playSystemBeep('click'); const m = getMaxLand(), c = GAME.totalCells, free = Math.max(0, m - c), nx = m + 5, can = free > 0 && GAME.money >= landCost;
            showModal('Arazilerin', `<div class="lv"><div class="ld-g">${Array.from({ length: 100 }, (_, i) => `<i class="${i < c ? 'own' : i < m ? 'free' : i < nx ? 'next' : ''}"></i>`).join('')}</div><div class="ld-c"><div class="own"><b>${c}</b><small>Senin</small></div><div class="free"><b>${free}</b><small>Alabilirsin</small></div><div class="lock"><b>${100 - m}</b><small>Kilitli</small></div></div>${m < 100 ? `<h4>Sıradaki 5 arazi hakkı</h4>${xpBar(m <= 5 ? 0 : landNeed(m), landNeed(nx))}` : '<p class="lv-max">Bütün arazi haklarını kazandın.</p>'}</div>`, [{ text: free ? 'Kapat' : 'Tamam', bg: free ? '#7c8a83' : '#35a04c' }, ...(free ? [{ text: `Arazi al ${fmtN(landCost)}`, bg: can ? '#35a04c' : '#a9b5ae', fn: () => { if (GAME.money < landCost) { playSystemBeep('error'); return toast('<b>Altın yetmiyor</b>Tezgâhta satış yapıp biriktir'); } World.closeSheet(); World.startLand(); } }] : [])]);
        }

        const isFree = () => !dlgOpen() && !fish && !CT.on && !World.placing && !World.obSel && !document.body.classList.contains('sheet-open') && !document.body.classList.contains('finale') && !document.getElementById('custom-modal').classList.contains('open') && !document.querySelector('.header-dropdown.visible') && !busyTutorial();
        function later(fn, wait = 0) { const go = () => isFree() ? fn() : setTimeout(go, 600); setTimeout(go, wait); }
        let introT = 0;
        function introTick() {
            if (GAME.introLvl >= GAME.areaLvl) { introT = 0; return; } const n = GAME.introLvl + 1; if (!INTROS[n]) { GAME.introLvl = n; return; } if (!isFree() || guiding()) return; if (!introT) { introT = Date.now(); return; } if (Date.now() - introT < 2600) return; introT = 0;
            GAME.introLvl = n; dialog(INTROS[n].s, null, () => { const g = INTROS[n].g(); toast(`<b>Yeni: ${UNLOCKS[n]}</b>Hediye: ${g}`); updateUI(); saveGame(); });
        }

        // ============ KAYIP MEKTUPLAR VE HAZİNE ============
        const LETTERS = { 1: ['zehra', 'Halil, bu mektubu da gömüyorum. Postaya verecek cesaretim yok, toprağa var.'], 2: ['zehra', 'Bugün senin tarlanda ot bitti. Yolmadım. Belki kızar da gelirsin diye bekledim. Gelmedin, ben yoldum.'], 3: ['zehra', 'Altın çileği kim buldu diye sordular yine. Bu sefer "Halil" dedim. Kimse inanmadı. Sen olsan gülerdin.'], 4: ['zehra', 'Rıza\'ya ilk çekicini verdim. Eli sana benziyor, acele ediyor. Sabrı artık benden öğrenecek.'], 5: ['zehra', 'Köyde bir bebek doğdu, adını Defne koydular. Şenliği hiç görmeden büyüyecek. Buna ikimizin de hakkı yoktu.'], 6: ['zehra', 'Yazın torunum geldi. Çilekleri ezmeden topladı. Çiftliği ona bırakacağım Halil. Bizim yapamadığımızı belki o yapar.'], 7: ['halil', 'Zehra, "çileğin yarısı senin, yarısı benim" dedim, yanlış dedim. Hepsi ikimizindi. Yüzüne söyleyemediğim için suya söylüyorum.'], 8: ['ikisi', 'Hazine arıyorsan yanlış yeri kazdın. Hazine yukarıda, ayağının bastığı toprakta. Yine de emeğine sayalım diye biraz altın bıraktık. İlk şenliğin yılı.'] };
        const FIND_SEQ = ['L1', 'M', 'L2', 'M', 'L3', 'M', 'L4', 'M', 'L5', 'L6'];
        function findLetter(n) { if (GAME.book.letters.includes(n)) return; GAME.book.letters.push(n); GAME.book.letters.sort((a, b) => a - b); saveGame(); later(() => { playSystemBeep('high'); dialog([LETTERS[n]], null, () => toast(`<b>Kayıp mektup ${GAME.book.letters.length}/8</b>Koleksiyon defterine eklendi`)); }, 500); }
        function digFind(at) {
            if (GAME.areaLvl < 3) return; GAME.book.luck = (GAME.book.luck | 0) + 1; const i = GAME.book.seq | 0, more = i < FIND_SEQ.length;
            if (Math.random() > (more ? 0.25 + 0.25 * GAME.book.luck : 0.3)) return; if (!more && GAME.obstacles.some(o => o.t === 'hazine')) return; GAME.book.luck = 0; const f = more ? FIND_SEQ[i] : 'M'; if (f === 'M' && GAME.book.map >= 4) return; if (more) GAME.book.seq = i + 1;
            if (f[0] === 'L') return findLetter(+f.slice(1)); GAME.book.map++; floatAt(at, 'Harita parçası'); toast(`<b>Harita parçası ${GAME.book.map}/4</b>${GAME.book.map < 4 ? 'Engellerin altına bakmaya devam et' : 'Harita tamam, hazinenin yeri işaretlendi'}`); if (GAME.book.map >= 4) GAME.stats.maps++; saveGame();
        }
        function treasureTick() { if (GAME.book.map >= 4 && !GAME.obstacles.some(o => o.t === 'hazine') && World.addOb('hazine')) saveGame(); }
        function openChest(at, cx, cz) {
            const first = !GAME.stats.treasure, gold = Math.round(marketBase() * (first ? 150 : 60) / 10) * 10; GAME.stats.treasure++; GAME.book.map = 0; addMoney(gold); GAME.seeds.beyaz += 5; GAME.seeds.dag += 5; World.confetti(); World.chest(cx, cz); playSystemBeep('high'); saveGame();
            const fin = () => toast(`<b>Hazine bulundu</b>+${gold.toLocaleString('tr-TR')} altın, 5 dağ ve 5 beyaz çilek tohumu`); if (first) { GAME.book.letters.push(8); later(() => dialog([['ben', 'Sandığın içinde altınların üstünde bir kâğıt var.'], LETTERS[8]], null, fin), 900); } else fin();
        }

        // ============ KOLEKSİYON DEFTERİ ============
        const BOOK_SETS = {
            fish: { name: 'Balıklar', rw: 'Balıkçı şapkası', all: () => FISH.filter(f => f.kg).length, have: () => FISH.filter(f => f.kg && GAME.book.fish[f.n]).length, gold: 25000 }, berry: { name: 'Çilekler', rw: 'Çilek bere', all: () => 4, have: () => ['cilek', 'dag', 'beyaz', 'altin'].filter(k => GAME.book.berry[k]).length, gold: 25000 },
            fest: { name: 'Şenlikler', rw: 'Altın taç', all: () => 4, have: () => [0, 1, 2, 3].filter(k => GAME.book.fest[k] && GAME.book.fest[k].w).length, gold: 50000 }, let: { name: 'Kayıp Mektuplar', rw: 'Zehra Nine\'nin şalı', all: () => 8, have: () => GAME.book.letters.length, gold: 50000 }
        };
        function renderBook() {
            const B = GAME.book, cell = (ok, pic, t, sub) => `<div class="bk ${ok ? '' : 'no'}">${pic}<b>${ok ? t : '???'}</b><small>${sub}</small></div>`, head = id => { const S = BOOK_SETS[id], a = S.all(), h = S.have(), got = B.got[id]; return `<div class="bkh"><h3>${S.name} ${h}/${a}</h3>${got ? '<span>Ödül alındı</span>' : h >= a ? `<button class="buy" onclick="claimBook('${id}')">Ödülü al</button>` : `<span>Ödül: ${S.rw}</span>`}</div>`; }, kg = v => String(v).replace('.', ',') + ' kg';
            const map = [0, 1, 2, 3].map(i => `<path d="${['M2 2h46v14q8 4 0 8v24H34q-4-8-8 0H2z', 'M52 2h46v46H74q-4-8-8 0H52V24q8-4 0-8z', 'M2 52h24q4-8 8 0h14v14q8 4 0 8v24H2z', 'M52 52h14q4-8 8 0h24v46H52V74q8-4 0-8z'][i]}" fill="${i < B.map ? '#e8c98a' : '#d9ccb4'}" stroke="#8a5a30" stroke-width="1.200" opacity="${i < B.map ? 1 : .45}"/>`).join('');
            setHTML('book-list', head('fish') + '<div class="bkg">' + FISH.filter(f => f.kg).map(f => { const e = B.fish[f.n]; return cell(e, fishPic(f, !e), f.n, e ? `${e.n} adet, ${kg(e.kg)}` : f.s !== undefined ? SEASONS[f.s].name + ' balığı' : 'Her mevsim'); }).join('') + '</div>' +
                head('berry') + '<div class="bkg">' + ['cilek', 'dag', 'beyaz', 'altin'].map(k => { const e = B.berry[k], i = ITEMS_INFO[k === 'cilek' ? 'strawberry' : k]; return cell(e, i.icon, i.name, e ? `${fmtN(e.n)} hasat, en irisi ${e.g} gr` : KINDS[k] ? kindLock(k) : 'Hasat et'); }).join('') + '</div>' +
                head('fest') + '<div class="bkg">' + FESTS.map((f, i) => { const e = B.fest[i]; return cell(e && e.w, svgI('trophy'), f.name, e ? `${e.w} kupa, rekor ${fmtN(e.best)} ${f.unit}` : SEASONS[i].name + ' sonunda'); }).join('') + '</div>' +
                head('let') + `<div class="bkm"><svg viewBox="0 0 100 100">${map}${B.map >= 4 ? '<path d="M44 44l12 12M56 44l-12 12" stroke="#c62828" stroke-width="5" stroke-linecap="round"/>' : ''}</svg><div><b>Hazine haritası ${B.map}/4</b><small>${B.map >= 4 ? 'Hazinenin yeri haritada işaretli, dokunup kaz.' : 'Mektuplar ve harita parçaları engellerin altından çıkar.'} Bulunan hazine: ${GAME.stats.treasure}</small></div></div>` + [1, 2, 3, 4, 5, 6, 7, 8].map(n => B.letters.includes(n) ? `<button class="letter" onclick="dialog([LETTERS[${n}]],null,()=>switchView('book'))"><b>${n}. mektup</b>${LETTERS[n][1].slice(0, 46)}...</button>` : `<div class="letter no"><b>${n}. mektup</b>${n === 7 ? 'Göletin dibinde bir yerde' : n === 8 ? 'Hazine sandığında' : 'Toprağın altında'}</div>`).join(''));
        }
        function claimBook(id) { const S = BOOK_SETS[id]; if (GAME.book.got[id] || S.have() < S.all()) return; GAME.book.got[id] = 1; addMoney(S.gold); playSystemBeep('high'); toast(`<b>${S.name} tamamlandı</b>${S.rw} ve ${S.gold.toLocaleString('tr-TR')} altın`); renderBook(); saveGame(); }

        // ============ ÇİFTÇİ VE GARDIROP ============
        const WEAR = {
            sapka: { name: 'Şapka', l: { hasir: ['Hasır'], yok: ['Şapkasız'], kasket: ['Kasket', 1500], bere: ['Bere', 4000], kovboy: ['Kovboy', 15000], cicek: ['Çiçek tacı', 'Defne ile 3 kalp', () => (GAME.hearts.defne | 0) >= 3], kova: ['Balıkçı', 'Balık defterini tamamla', () => GAME.book.got.fish], cilek: ['Çilek bere', 'Çilek defterini tamamla', () => GAME.book.got.berry], tac: ['Altın taç', 'Dört şenliği de kazan', () => GAME.book.got.fest] } },
            sac: { name: 'Saç', l: { kisa: ['Kısa'], uzun: ['Uzun'], topuz: ['Topuz'], orgu: ['İki yandan'] } },
            aks: { name: 'Aksesuar', l: { yok: ['Yok'], gozluk: ['Gözlük', 1200], onluk: ['Önlük', 2500], atki: ['Atkı', 4000], sepet: ['Sırt sepeti', 12000], sal: ['Zehra\'nın şalı', 'Bütün mektupları bul', () => GAME.book.got.let] } },
            kesim: { name: 'Kıyafet', l: { duz: ['Gömlek'], tulum: ['Tulum', 5000], yelek: ['Yelek', 12000] } }
        };
        const COLORS = { ust: ['Üst rengi', [0xd9363e, 0x3f7fb5, 0x5f9a4a, 0xffb534, 0xf3f0e8, 0x8a5fb0, 0xe07a9a, 0x2f3b4a]], alt: ['Alt rengi', [0x35506b, 0x5a4632, 0x4a4f5c, 0x3f6b52, 0x7a3b32, 0xd8c49a]], sacR: ['Saç rengi', [0x4a2f1f, 0x1f1a1a, 0x8a4a22, 0xd9a552, 0xb9b2aa, 0xb5432f]], ten: ['Ten rengi', [0xf3c6a0, 0xe9b48c, 0xc98f62, 0x9a6540, 0x6b4430]] };
        // ============ MÜZİK VE ORTAM SESİ ============
        // Her mevsimin kendi ezgisi var. mel: sekizlik notalar (kök sesten yarım ses farkı, '.' sus)
        const SONGS = [
            { bpm: 104, root: 60, bell: 0, ch: [[0, 4, 7], [-5, -1, 2], [-3, 0, 4], [-7, -3, 0], [0, 4, 7], [-5, -1, 2], [-7, -3, 0], [-5, -1, 2]], mel: '7 . 4 7 12 . 11 . 11 . 7 . 14 . 11 . 12 . 9 12 16 . 14 . 12 . 9 . 5 . 7 9 7 . 4 7 12 . 16 . 14 . 11 . 7 . 11 14 12 . 9 . 17 . 16 14 14 . . . 11 . . .' },
            { bpm: 116, root: 62, bell: 0, ch: [[0, 4, 7], [-5, -1, 2], [-3, 0, 4], [-7, -3, 0], [0, 4, 7], [-5, -1, 2], [-7, -3, 0], [-5, -1, 2]], mel: '4 4 . 7 . 9 7 . 2 . 7 . 2 . 7 . 9 9 . 12 . 16 12 . 9 . 5 . 4 . 0 . 4 4 . 7 . 9 7 . 11 . 14 . 11 . 7 . 5 . 9 . 12 . 9 . 11 . 14 . 7 . . .' },
            { bpm: 84, root: 57, bell: 0, ch: [[0, 3, 7], [-4, 0, 3], [3, 7, 10], [-2, 2, 5], [0, 3, 7], [5, 8, 12], [-5, -1, 2], [0, 3, 7]], mel: '12 . . 10 . . 7 . 8 . . 7 . . 3 . 7 . . 10 . . 7 . 5 . . 2 . . 5 . 12 . . 14 . . 15 . 17 . . 12 . . 8 . 11 . . 7 . . 11 . 12 . . . . . . .' },
            { bpm: 72, root: 64, bell: 1, ch: [[0, 3, 7], [-4, 0, 3], [3, 7, 10], [-2, 2, 5], [0, 3, 7], [-4, 0, 3], [5, 8, 12], [-5, -1, 2]], mel: '7 . . . 3 . 7 . 8 . . . 3 . . . 10 . . . 7 . 3 . 5 . . . 2 . . . 7 . . . 12 . 10 . 8 . . . 7 . 3 . 5 . . . 8 . 12 . 11 . . . . . . .' },
            { bpm: 128, root: 62, bell: 0, drum: 1, ch: [[0, 4, 7], [1, 5, 8], [0, 4, 7], [-2, 1, 5], [0, 4, 7], [1, 5, 8], [-2, 1, 5], [0, 4, 7]], mel: '0 1 4 5 7 . 5 4 5 4 1 5 8 . 5 . 7 8 7 5 4 . 7 . 5 4 1 -2 1 . . . 12 . 10 8 7 . 8 7 8 7 5 4 5 . 8 . 5 4 1 4 5 7 5 1 4 1 0 4 0 . . .' }
        ].map(s => ({ ...s, mel: s.mel.split(' ').map(x => x === '.' ? null : +x) }));
        const AU = { on: false, step: 0, next: 0, song: 0, bar: 0 }; let isMusicPlaying = false;
        function auInit() {
            if (AU.bus) return; const A = audioCtx; AU.bus = A.createGain(); AU.bus.gain.value = 0; AU.comp = A.createDynamicsCompressor(); AU.comp.threshold.value = -16; AU.bus.connect(AU.comp); AU.comp.connect(A.destination);
            const n = Math.floor(A.sampleRate * 1.7), ir = A.createBuffer(2, n, A.sampleRate); for (let c = 0; c < 2; c++) { const d = ir.getChannelData(c); for (let i = 0; i < n; i++) d[i] = (Math.random() * 2 - 1) * Math.pow(1 - i / n, 2.8); } AU.rev = A.createConvolver(); AU.rev.buffer = ir; AU.wet = A.createGain(); AU.wet.gain.value = .22; AU.rev.connect(AU.wet); AU.wet.connect(AU.bus); AU.amb = A.createGain(); AU.amb.connect(A.destination);
        }
        const hz = m => 440 * Math.pow(2, (m - 69) / 12);
        function voice(f, t, len, vol, type, o = {}) { const A = audioCtx, os = A.createOscillator(), g = A.createGain(); os.type = type; os.frequency.value = f; if (o.det) os.detune.value = o.det; g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(vol, t + (o.a || .008)); if (o.hold) { g.gain.setValueAtTime(vol, t + len * .6); g.gain.linearRampToValueAtTime(0, t + len); } else g.gain.exponentialRampToValueAtTime(vol * .002 + 1e-5, t + len); let out = g; if (o.lp) { const q = A.createBiquadFilter(); q.type = 'lowpass'; q.frequency.value = o.lp; g.connect(q); out = q; } os.connect(g); out.connect(AU.bus); if (o.rev) out.connect(AU.rev); os.start(t); os.stop(t + len + .05); }
        function drum(t, low) { const A = audioCtx, o = A.createOscillator(), g = A.createGain(); o.frequency.setValueAtTime(low ? 130 : 420, t); o.frequency.exponentialRampToValueAtTime(low ? 58 : 300, t + .1); g.gain.setValueAtTime(low ? .3 : .09, t); g.gain.exponentialRampToValueAtTime(.001, t + (low ? .22 : .07)); o.connect(g); g.connect(AU.bus); o.start(t); o.stop(t + .25); }
        function wantSong() { return document.body.classList.contains('finale') || festOn() ? 4 : seasonIdx(); }
        function songStep(S, i, t, dt, dark, rest) {
            const bar = i >> 3, q = i & 7, c = S.ch[bar], n = S.mel[i];
            if (n !== null && !rest) { const f = hz(S.root + 12 + n), v = (dark ? .085 : .13); if (S.bell) { voice(f, t, 2.2, v, 'sine', { rev: 1 }); voice(f * 2.76, t, .8, v * .22, 'sine', { rev: 1 }); } else { voice(f, t, .95, v, 'triangle', { rev: 1 }); voice(f * 2, t, .4, v * .28, 'sine', { rev: 1 }); } }
            if (!(dark && q % 2)) voice(hz(S.root + c[[0, 1, 2, 1, 0, 2, 1, 2][q]]), t, .5, dark ? .035 : .05, 'triangle', { lp: 1500, rev: 1 }); if (q === 0 || q === 4) voice(hz(S.root - 24 + (q ? c[2] - (c[2] > 6 ? 12 : 0) : c[0])), t, dt * 3.6, .15, 'sine');
            if (q === 0) for (const k of c) for (const d of [-7, 7]) voice(hz(S.root + k), t, dt * 8.2, .012, 'sawtooth', { det: d, lp: dark ? 420 : 680, a: dt * 2, hold: 1, rev: 1 }); if (S.drum) { if (q === 0 || q === 3) drum(t, 1); if (q === 2 || q === 5 || q === 6) drum(t, 0); }
        }
        function musicTick() {
            if (!AU.on || audioCtx.state !== 'running') return; const v = GAME.settings.musicVol / 100 * .85; AU.bus.gain.setTargetAtTime(v, audioCtx.currentTime, .15); if (AU.next < audioCtx.currentTime) AU.next = audioCtx.currentTime + .08;
            while (AU.next < audioCtx.currentTime + .45) { if (AU.step % 8 === 0) { const w = wantSong(); if (w !== AU.song) { AU.song = w; AU.step = 0; AU.bar = 0; } } const S = SONGS[AU.song], dt = 30 / S.bpm; songStep(S, AU.step, AU.next, dt, World.night() > .5, AU.bar % 3 === 2 && !S.drum); AU.next += dt; if (++AU.step >= 64) { AU.step = 0; AU.bar++; } }
        }
        function startMusicLoop() { auInit(); AU.on = true; isMusicPlaying = true; if (!AU.t) AU.t = setInterval(musicTick, 110); }
        function stopMusicLoop() { AU.on = false; isMusicPlaying = false; if (AU.bus) AU.bus.gain.setTargetAtTime(0, audioCtx.currentTime, .1); }
        function chirp() { const A = audioCtx, t0 = A.currentTime + .02, p = A.createStereoPanner(), n = 2 + Math.floor(Math.random() * 5), b = 2300 + Math.random() * 2200, up = Math.random() < .5; p.pan.value = Math.random() * 1.6 - .8; p.connect(AU.amb); const vol = .02 + Math.random() * .03, gap = .09 + Math.random() * .09; for (let i = 0; i < n; i++) { const o = A.createOscillator(), g = A.createGain(), t = t0 + i * gap, f = b * (1 + (i % 2) * .16); o.frequency.setValueAtTime(f, t); o.frequency.exponentialRampToValueAtTime(f * (up ? 1.35 : .72), t + gap * .7); g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(vol, t + .012); g.gain.exponentialRampToValueAtTime(.0004, t + gap * .85); o.connect(g); g.connect(p); o.start(t); o.stop(t + gap); } }
        function cricket() { const A = audioCtx, t0 = A.currentTime + .02, p = A.createStereoPanner(), f = 4100 + Math.random() * 500; p.pan.value = Math.random() * 1.8 - .9; p.connect(AU.amb); for (let i = 0; i < 3; i++) { const o = A.createOscillator(), g = A.createGain(), t = t0 + i * .055; o.frequency.value = f; g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(.012, t + .01); g.gain.linearRampToValueAtTime(0, t + .042); o.connect(g); g.connect(p); o.start(t); o.stop(t + .05); } }
        function owl() { const A = audioCtx, t0 = A.currentTime + .02; for (const [d, l] of [[0, .22], [.4, .5]]) { const o = A.createOscillator(), g = A.createGain(); o.frequency.setValueAtTime(390, t0 + d); o.frequency.linearRampToValueAtTime(345, t0 + d + l); g.gain.setValueAtTime(0, t0 + d); g.gain.linearRampToValueAtTime(.045, t0 + d + .06); g.gain.linearRampToValueAtTime(0, t0 + d + l); o.connect(g); g.connect(AU.amb); g.connect(AU.rev); o.start(t0 + d); o.stop(t0 + d + l + .05); } }
        function windOn(on) { const A = audioCtx; if (on && !AU.wind) { const b = A.createBuffer(1, A.sampleRate * 4, A.sampleRate), d = b.getChannelData(0); let y = 0; for (let i = 0; i < d.length; i++) { y += (Math.random() * 2 - 1 - y) * .08; d[i] = y * 3; } const s = A.createBufferSource(), f = A.createBiquadFilter(), g = A.createGain(), l = A.createOscillator(), lg = A.createGain(); s.buffer = b; s.loop = true; f.type = 'bandpass'; f.frequency.value = 420; f.Q.value = .8; l.frequency.value = .11; lg.gain.value = 190; l.connect(lg); lg.connect(f.frequency); g.gain.value = 0; g.gain.linearRampToValueAtTime(.07, A.currentTime + 3); s.connect(f); f.connect(g); g.connect(AU.amb); s.start(); l.start(); AU.wind = { s, l, g }; } else if (!on && AU.wind) { const w = AU.wind; AU.wind = null; w.g.gain.setTargetAtTime(0, A.currentTime, .8); setTimeout(() => { w.s.stop(); w.l.stop(); }, 4000); } }
        function ambTick() {
            if (audioCtx.state !== 'running' || document.hidden) return; auInit(); const v = GAME.settings.ambVol / 100; AU.amb.gain.setTargetAtTime(v, audioCtx.currentTime, .1); const kis = seasonIdx() === 3; windOn(kis && v > 0); if (v <= 0) return; const n = World.night(), rain = GAME.weather && GAME.weather.rain;
            if (n < .4 && !kis && !rain) { if (Math.random() < (seasonIdx() === 0 ? .2 : .12)) chirp(); } else if (n > .5 && !kis) { if (!rain && Math.random() < .75) cricket(); if (Math.random() < .012) owl(); }
        }

        // ============ BAŞLANGIÇ ============
        function v9Init() {
            GAME.book = Object.assign({ fish: {}, berry: {}, fest: {}, letters: [], map: 0, seq: 0, luck: 0, got: {} }, GAME.book); GAME.stats = Object.assign({ treasure: 0, maps: 0 }, GAME.stats); GAME.look = Object.assign({ sapka: 'hasir', sac: 'kisa', aks: 'yok', kesim: 'duz', ust: 0, alt: 0, sacR: 0, ten: 1 }, GAME.look); GAME.owned = GAME.owned || []; if (GAME.settings.ambVol === undefined) GAME.settings.ambVol = 50;
            if (GAME.introLvl === undefined) { GAME.introLvl = Math.max(1, GAME.areaLvl | 0, farmLevelFor(GAME.xp)); for (const k of ['dag', 'beyaz', 'altin']) if (GAME.stats['k_' + k]) GAME.book.berry[k] = { n: GAME.stats['k_' + k], g: 0 }; if (GAME.harvestCount) GAME.book.berry.cilek = { n: GAME.harvestCount, g: 0 }; }
        }
        function v9Tick() { introTick(); treasureTick(); if (viewOpen('book') && !uiPressed) renderBook(); }
        document.addEventListener('visibilitychange', () => { try { if (document.hidden) { audioCtx.suspend(); saveGame(); } else audioCtx.resume(); } catch (_) { } });
        // ============ FABRİKA ÇALIŞANLARI: her tesisin kendi üretimcisi ve tedarikçisi ============
        // Tedarikçi Sv. 5, üretimci Sv. 10
        const STAFF = {
            jam_factory:   { t: { name: 'Cevat', cost: 4000, o: { shirt: 0xb5423a, pants: 0x3f4a5c, hat: 0xd9b46a } }, p: { name: 'Hatice', cost: 15000, o: { shirt: 0xf3f0e8, pants: 0x7a3b52, hair: 0x5a3320, bun: 1, apron: 0xd9466a } } },
            milk_factory:  { t: { name: 'Yusuf', cost: 40000, o: { shirt: 0x5b8fc4, pants: 0x4a4032, hair: 0x2a1a12, beard: 0x2a1a12 } }, p: { name: 'Gülsüm', cost: 100000, o: { shirt: 0xf6b8c8, pants: 0x4a5a7a, hair: 0x8a4a22, tails: 1, apron: 0xffffff } } },
            juice_bar:     { t: { name: 'Emre', cost: 50000, o: { shirt: 0xf08a2a, pants: 0x35506b, hair: 0x1f1a1a, skin: 0xc98f62 } }, p: { name: 'Selin', cost: 125000, o: { shirt: 0x7ab648, pants: 0x5a4632, hair: 0xd9a552, long: 1, apron: 0xffd45a } } },
            bakery:        { t: { name: 'Kadir', cost: 80000, o: { shirt: 0x8a6a4a, pants: 0x3f3f46, hat: 0xb9b2aa } }, p: { name: 'Osman Usta', cost: 200000, o: { shirt: 0xffffff, pants: 0x5a6470, hair: 0x6b4a32, beard: 0x6b4a32, toque: 1, apron: 0xe9dcc0 } } },
            icecream_shop: { t: { name: 'Deniz', cost: 200000, o: { shirt: 0x4fc0b8, pants: 0xf0e6d2, hair: 0xb5432f } }, p: { name: 'Melis', cost: 500000, o: { shirt: 0xc9a2e8, pants: 0x5a4a7a, hair: 0x3a2418, bun: 1, glass: 1, apron: 0xffffff } } },
            candy_factory: { t: { name: 'Hakan', cost: 600000, o: { shirt: 0x9a3f8a, pants: 0x2f3b4a, hat: 0xe07ab0 } }, p: { name: 'Şirin', cost: 1500000, o: { shirt: 0xff8fb5, pants: 0x8a3f6a, hair: 0xd9a552, tails: 1, apron: 0xfff0f6 } } }
        };
        const ROLE = { t: { name: 'Tedarikçi', key: 'autoCollect', desc: 'Çıkan ürünü çantana taşır, depo dolmaz.' }, p: { name: 'Üretimci', key: 'auto', desc: 'Malzeme oldukça üretimi kendisi başlatır.' } };
        const SFACE = {}; function staffFace(id, r) { return SFACE[id + r] || (SFACE[id + r] = World.staffShot(id, r)); }
        function staffLock(id, r) { const d = GAME.producers[id]; if (r === 'p') return d.level < 10 ? `Tesis Sv. 10 olmalı (şimdi ${d.level})` : ''; return d.level < 5 ? `Tesis Sv. 5 olmalı (şimdi ${d.level})` : ''; }
        function hireStaff(id, r) {
            const d = GAME.producers[id], s = STAFF[id][r]; if (!d || d.staff[r] || staffLock(id, r) || GAME.money < s.cost) return playSystemBeep('error');
            addMoney(-s.cost); d.staff[r] = 1; d[ROLE[r].key] = true; if (r === 't' && d.storage > 0) collectProduct(id); playSystemBeep('high'); toast(`<b>${s.name} işe başladı</b>${BUILDINGS_DB.find(b => b.id === id).name}: ${ROLE[r].name}`); updateUI(); saveGame();
        }
        function restStaff(id, r) { const d = GAME.producers[id], k = ROLE[r].key; if (!d || !d.staff[r]) return; d[k] = !d[k]; if (r === 't' && d[k] && d.storage > 0) collectProduct(id); playSystemBeep('click'); updateUI(); saveGame(); }
        function staffRows(id) {
            const d = GAME.producers[id]; return '<div class="staff">' + ['t', 'p'].map(r => { const s = STAFF[id][r], on = d.staff[r], lk = !on && staffLock(id, r), work = d[ROLE[r].key];
                return `<div class="st ${on ? 'on' : ''}"><img alt="" src="${staffFace(id, r)}"><div><b>${s.name}</b><i>${ROLE[r].name}</i><small>${lk || ROLE[r].desc}</small>${masterChip(id + '_' + r)}</div>${on ? `<label class="switch" aria-label="${s.name} çalışsın"><input type="checkbox" ${work ? 'checked' : ''} onchange="restStaff('${id}','${r}')"><span class="slider"></span></label>` : lk ? svgI('lock') : `<button class="buy" onclick="hireStaff('${id}','${r}')" ${GAME.money < s.cost ? 'disabled' : ''}>İşe al<br>${fmtN(s.cost)}${COIN}</button>`}</div>`; }).join('') + '</div>';
        }
        function staffShop() { const L = BUILDINGS_DB.filter(b => GAME.producers[b.id]); return '<h3>Fabrika çalışanları</h3>' + (L.length ? L.map(b => `<div class="stb"><h4>${b.icon} ${b.name}</h4>${staffRows(b.id)}</div>`).join('') : '<p class="empty">Tesis kurunca çalışanları burada görünür.</p>'); }

        const helperOn = t => (GAME.helpers[t] | 0) > 0 && !GAME.rest[t];
        function restHelper(t) { GAME.rest[t] = !GAME.rest[t]; playSystemBeep('click'); renderFarmShop(); saveGame(); }
        function crewCount() { let on = 0, all = 0; for (const t in HELPERS_DB) if (GAME.helpers[t] > 0) { all++; if (helperOn(t)) on++; } for (const id in GAME.producers) for (const r in ROLE) if (GAME.producers[id].staff && GAME.producers[id].staff[r]) { all++; if (GAME.producers[id][ROLE[r].key]) on++; } return [on, all]; }
        function restAll() {
            const go = crewCount()[0] === 0; for (const t in HELPERS_DB) GAME.rest[t] = !go; for (const id in GAME.producers) for (const r in ROLE) { const d = GAME.producers[id]; if (d.staff && d.staff[r]) { d[ROLE[r].key] = go; if (go && r === 't' && d.storage > 0) collectProduct(id); } }
            playSystemBeep(go ? 'high' : 'click'); toast(go ? '<b>Herkes işbaşında</b>Çalışanlar işe döndü' : '<b>Mola</b>Bütün çalışanlar durdu'); updateUI(); renderFarmShop(); saveGame();
        }
        function crewBar() { const [on, all] = crewCount(); return all ? `<div class="crewbar"><div><b>${on ? `${on} çalışan işbaşında` : 'Herkes molada'}</b><small>Toplam ${all} çalışan</small></div><button class="buy ${on ? 'stop' : ''}" onclick="restAll()">${on ? 'Hepsini durdur' : 'Hepsini çalıştır'}</button></div>` : ''; }
        const esc = s => String(s).replace(/[&<>"']/g, c => '&#' + c.charCodeAt(0) + ';');
        // ============ KEDİLER: isim, sevgi, süt, balık ve tavuk ============
        const COATS = ['Sarman', 'Gri tekir', 'Kara', 'Pamuk', 'Krem', 'Üç renk'], CAT_NAMES = ['Tarçın', 'Duman', 'Zeytin', 'Pamuk', 'Bal', 'Lokum'];
        const CAT_FOOD = { sut: { name: 'Süt', ses: 'sütü', love: 4, dk: 6, icon: 'milk' }, balik: { name: 'Balık', ses: 'balığı', love: 5, dk: 10, icon: 'fish' }, tavuk: { name: 'Tavuk', ses: 'tavuğu', love: 7, dk: 12, icon: 'drum' } };
        const CAT_HEART = [10, 30, 60, 100, 150], CAT_PERK = ['Çağırınca yanına gelir', 'Karnı daha uzun tok kalır', 'Arada sana hediye getirir', 'Kargaları daha uzaktan görür', 'Karnı açken de karga kovalar, hediyesi ikiye katlanır'], PET_MS = 45000;
        const CT = { id: 0 }, cats = () => GAME.items.filter(i => i.t === 'kedievi'), catOf = id => GAME.items.find(i => i.id === id);
        const catHeart = it => CAT_HEART.filter(n => (it.love || 0) >= n).length, catName = it => it.name || CAT_NAMES[(it.coat === undefined ? it.id % 3 : it.coat)], catFav = it => ['balik', 'tavuk', 'sut'][it.id % 3], catCoat = it => it.coat === undefined ? it.id % 3 : it.coat, catEye = it => it.eye === undefined ? [0, 0, 1, 2, 0, 0][catCoat(it)] : it.eye, catKey = it => 'cat' + catCoat(it) + catEye(it);
        const foodCost = f => f !== 'sut' ? 0 : Math.max(5, Math.round(marketBase() * (f === 'sut' ? .8 : 1.8) / 5) * 5);
        function catLove(it, n) { const a = catHeart(it); it.love = Math.min(150, (it.love || 0) + n); const b = catHeart(it); if (b > a) { playSystemBeep('high'); toast(`<b>${esc(catName(it))}: ${b}. kalp</b>${CAT_PERK[b - 1]}`); } }
        // ============ KEDİ ODASI ============
        const CSPOT = { sirt: 'sırtını', bas: 'başının üstünü', cene: 'çenesinin altını', govde: 'göğsünü' }, catSpot = it => ['cene', 'bas', 'govde'][(it.id * 7 + 1) % 3];
        function openCat(id) { const it = catOf(id); if (!it) return; Object.assign(CT, { id, tab: 'besle', play: '', tool: false, poke: 0, on: true, joy: 0, dist: 0, fav: 0, z: '', full: 0 }); playSystemBeep('click'); World.closeSheet(); document.body.classList.add('catm'); document.getElementById('catx').classList.add('open'); World.catRoom.open(catCoat(it), { acc: it.acc, eye: catEye(it), trait: catTrait(it), hungry: !isFed(it), need: nd(it), sleep: !!it.slp }); renderCat(); catLayout(); World.catRoom.onsize = catLayout; catJoy(); bindCat(); if (audioCtx.state === 'suspended') audioCtx.resume(); setTimeout(() => { if (!CT.on || CT.id !== id) return; const a = World.catRoom.st.act; if (a === 'sit' || a === 'tilt') { World.catRoom.meow(); catSay(isFed(it) ? 'mrrp' : 'aglan'); } }, 650); }
        function closeCat() { if (!CT.on) return; if (CT.play) { CT.play = ''; document.getElementById('catx').classList.remove('play'); document.getElementById('cx-end').innerHTML = ''; } nd(catOf(CT.id) || {}); CT.on = false; CT.tryA = 0; lullaby(true); const a = document.activeElement; if (a && a.className === 'catname') a.blur(); purrSet(0); World.catRoom.close(); document.body.classList.remove('catm'); document.getElementById('catx').classList.remove('open'); World.catHappy(catOf(CT.id)); saveGame(); }
        function catLayout() { const p = document.getElementById('cx-pan').getBoundingClientRect(), t = document.getElementById('cx-top').getBoundingClientRect(); document.body.style.setProperty('--cxb', window.innerHeight - p.top + 52 + 'px'); if (document.body.classList.contains('yt')) return World.catRoom.layout(Math.min(t.bottom, 150) - 6, window.innerHeight - 50, (window.innerWidth - p.left) / 2); World.catRoom.layout(Math.min(t.bottom, 150) + 4, Math.max(t.bottom + 120, window.innerWidth >= 900 ? window.innerHeight - 90 : p.top - 52)); }
        function bindCat() {
            if (CT.bound) return; CT.bound = 1; const e = document.getElementById('cx-pad'); let d = false, x = 0, y = 0;
            e.addEventListener('pointerdown', ev => { ev.preventDefault(); if (document.activeElement) document.activeElement.blur(); try { e.setPointerCapture(ev.pointerId); } catch (_) {} if (audioCtx.state === 'suspended') audioCtx.resume(); d = true; x = ev.clientX; y = ev.clientY; if (CT.play) return World.catRoom.ptr('down', x, y); if (CT.tool) brushAt(x, y, true); if (World.catRoom.yarn(x, y)) { haptic('nib'); return; } const wasSleep = World.catRoom.st.act === 'sleep', z = World.catRoom.touch(x, y, 0, 0); CT.bad = 0; if (catNo(z)) catMad(z, x, y); else if (!z && !CT.tool && World.catRoom.spin('down')) { CT.spin = 1; } else if (z && !catCross()) { if (wasSleep) { const n0 = Date.now(); CT.pokes = (CT.pokes || []).filter(q => n0 - q < 5000); CT.pokes.push(n0); if (CT.pokes.length > 3) { CT.pokes = []; return catMad(z, x, y); } } haptic('nib'); purrSet(.5); if (!wasSleep && Math.random() < .55) { World.catRoom.st.meow = .35; catSay(Math.random() < .5 ? 'mik' : 'mrrp'); } if (it0().acc === 1) catSay('zil'); } });
            e.addEventListener('pointermove', ev => { if (!d) return; const dx = ev.clientX - x, dy = ev.clientY - y; x = ev.clientX; y = ev.clientY; if (CT.play) return World.catRoom.ptr('move', x, y); if (CT.spin) { World.catRoom.spin('move', dx); return; } if (CT.tool) brushAt(x, y, true); rubCat(x, y, dx, dy); }); for (const n of ['pointerup', 'pointercancel', 'lostpointercapture']) e.addEventListener(n, () => { if (d && CT.play) World.catRoom.ptr('up', x, y); if (CT.spin) { CT.spin = 0; World.catRoom.spin('up'); catSay('mrrp'); renderCat(); } d = false; brushAt(0, 0, false); });
        }
        const it0 = () => catOf(CT.id) || {};
        function rubCat(x, y, dx, dy) {
            const it = catOf(CT.id), m = Math.min(140, Math.hypot(dx, dy)); if (!it || m < .5 || World.catRoom.st.eat > 0) return; const z = World.catRoom.touch(x, y, dx, dy); if (!z || catCross()) return; if (catNo(z)) { CT.bad = (CT.bad || 0) + m; if (CT.bad > 34) { CT.bad = 0; catMad(z, x, y); } return; } CT.pokes = []; if (CT.tool) brushRub(it, z, x, y, m); const fav = z === catSpot(it) || z === 'sirt' || z === 'gobek', k = m / Math.min(430, window.innerWidth); CT.last = Date.now(); purrSet(1);
            if (!CT.full) CT.joy = Math.min(1, CT.joy + k / (fav ? 2.8 : 4.5)); if (fav) { CT.fav += k; if (z !== 'sirt' && z !== 'gobek' && CT.fav > 1 && !it.spot) { it.spot = 1; toast(`<b>${esc(catName(it))} ${CSPOT[z]} okşatmayı çok sever</b>Keyfi daha hızlı yerine gelir`); renderCat(); saveGame(); } }
            CT.dist += m; if (CT.dist > (fav ? 55 : 85)) { CT.dist = 0; heartAt(x, y, fav); haptic('reel'); if (Math.random() < .07) catSay('mrrp'); } if (CT.joy >= 1 && !CT.full) catFull(it, x, y); catJoy();
        }
        // kuyruk ve göbek yasak: tıslar, üst üste yapılırsa küsüp sırtını döner
        const bellyOK = () => World.catRoom.lying() || !!CT.full || CT.joy >= .3, catNo = z => z === 'kuyruk' || z === 'gobek' && !bellyOK();
        const catCross = () => World.catRoom.st.mad > 0 || World.catRoom.st.sulk > 0;
        function catMad(z, x, y) {
            if (catCross() || World.catRoom.st.eat > 0) return; const it = catOf(CT.id), now = Date.now(); purrSet(0);
            if (World.catRoom.st.act === 'sleep') { if (CT.waking) return; CT.waking = 1; it.slp = 0; lullaby(true); World.catRoom.startle(); catSay('mik'); haptic('hold'); setTimeout(() => { CT.waking = 0; if (!CT.on) return; CT.woke = Date.now(); World.catRoom.setAct('sit', 3); catMad(z, x, y); renderCat(); }, 520); return; }
            World.catRoom.anger(z); hiss(); haptic('error'); CT.joy = Math.max(0, CT.joy - .4); CT.full = 0; CT.mads = (CT.mads || []).filter(t => now - t < 25000); CT.mads.push(now); const f = document.createElement('i'); f.className = 'cx-mad'; f.textContent = now - (CT.woke || 0) < 900 ? 'Uyandırdın!' : z === 'gobek' ? 'Pat!' : 'Tıss!'; f.style.cssText = `left:${Math.max(50, Math.min(window.innerWidth - 50, x))}px;top:${y - 30}px`; f.onanimationend = () => f.remove(); document.getElementById('catx').appendChild(f);
            if (CT.mads.length >= 3) { CT.mads = []; setTimeout(() => { if (!CT.on) return; World.catRoom.sulk(6); toast(`<b>${esc(catName(it))} sana küstü</b>Biraz bekle, sonra başını okşa`); }, 1500); } catJoy();
        }
        function catFull(it, x, y) { jobHit('sev'); CT.full = Date.now(); World.catRoom.hop(); playSystemBeep('coin'); setTimeout(() => catSay('miyav'), 200); haptic('high'); for (let i = 0; i < 12; i++) setTimeout(() => CT.on && heartAt(x + (Math.random() - .5) * 170, y + (Math.random() - .5) * 90, 1), i * 45); if (Date.now() - (it.pet || 0) > PET_MS && (it.love || 0) < 150) { it.pet = Date.now(); const n = CT.fav > 1 ? 5 : 4; catLove(it, n); floatAt({ getBoundingClientRect: () => ({ left: window.innerWidth / 2 - 30, top: Math.max(120, y - 80) }) }, `+${n} sevgi`); saveGame(); } CT.fav = 0; renderCat(); }
        function heartAt(x, y, big) { const h = document.createElement('i'); h.className = 'cx-h'; const s = (big ? 24 : 17) + Math.random() * 12; h.style.cssText = `left:${x}px;top:${y - 20}px;width:${s}px;height:${s}px;--dx:${(Math.random() - .5) * 90}px;color:${['#ff4f7b', '#ff7d9c', '#e2385f'][Math.random() * 3 | 0]}`; h.innerHTML = HEART; h.onanimationend = () => h.remove(); document.getElementById('catx').appendChild(h); }
        const HEART = '<svg viewBox="0 0 24 24"><path d="M12 21C5 15.500 2 12 2 8a5 5 0 0 1 10-1.500A5 5 0 0 1 22 8c0 4-3 7.500-10 13z" fill="currentColor"/></svg>';
        function catJoy() { const it = catOf(CT.id); if (!it) return; const w = PET_MS - (Date.now() - (it.pet || 0)), mx = (it.love || 0) >= 150; World.catRoom.st.joy = CT.full ? 1 : CT.joy; World.catRoom.st.hungry = !isFed(it); World.catRoom.st.okb = bellyOK(); document.getElementById('cx-bar').style.width = (CT.full ? 100 : CT.joy * 100) + '%'; document.getElementById('cx-joy').classList.toggle('mad', catCross()); setHTML('cx-hint', World.catRoom.st.mad > 0 ? Date.now() - (CT.woke || 0) < 2400 ? 'Uykusunu böldün!' : (World.catRoom.st.mz === 'kuyruk' ? 'Kuyruğuna dokunma!' : 'Önce başını okşa, mutlu olunca göbeğini açar') : World.catRoom.st.sulk > 0 ? 'Sana küstü, biraz bekle' : CT.full ? 'Keyfi yerine geldi' : CT.joy > .02 ? World.catRoom.st.act === 'sleep' ? 'Uykusunda mırıldanıyor' : World.catRoom.lying() ? 'Göbeğini sevmene bayılıyor' : CT.joy >= .3 ? 'Keyfi yerinde, göbeğini de sev' : 'Mırıldanıyor, devam et' : ACTT[World.catRoom.st.act] ? ACTT[World.catRoom.st.act] : mx ? 'Seni çok seviyor' : w > 0 ? `Yeni sevgi ${dkT(w)} sonra` : 'Parmağını tüylerinde gezdir'); }
        function catLive(dt) { if (!CT.on) return; simTick(dt); if (CT.play) return purrSet(0); const now = Date.now(), idle = now - (CT.last || 0) > 350; if (idle) purrSet(CT.full ? .6 : 0); if (CT.full && now - CT.full > 2200) { CT.full = 0; CT.joy = 0; } else if (idle && !CT.full) CT.joy = Math.max(0, CT.joy - dt * .06); catJoy(); const it = catOf(CT.id); const S = World.catRoom.st; if (it && idle && !catCross() && S.eat <= 0 && S.act !== 'sleep' && S.act !== 'yawn' && S.act !== 'beg' && Math.random() < dt / (catTrait(it) === 3 ? 9 : isFed(it) ? 24 : 13)) Math.random() < .7 ? meow() : catSay('mrrp'); }
        setInterval(() => catLive(.1), 100);
        function catTab(t) { if (t !== 'gorun') dropTry(); CT.tab = t; playSystemBeep('click'); document.getElementById('cat-list')._h = null; renderCat(); document.getElementById('cat-list').scrollTop = 0; }
        function feedCat(f) {
            const it = catOf(CT.id), d = CAT_FOOD[f], now = Date.now(), c = foodCost(f); if (!it || World.catRoom.st.eat > 0) return; const key = f === 'sut' ? 'milk' : f, stock = GAME.inventory[key] > 0;
            if (it.fed - now > FED_MS * 2) { playSystemBeep('error'); return toast(`<b>${esc(catName(it))} çok tok</b>Biraz sonra yine yer`); } if (!stock && (f !== 'sut' || GAME.money < c)) return playSystemBeep('error');
            if (stock) GAME.inventory[key]--; else addMoney(-c); const fav = catFav(it) === f; it.fed = Math.max(now, it.fed || 0) + d.dk * 60000 * (catHeart(it) >= 2 ? 1.3 : 1); GAME.stats.feeds++; raceHit('hayvan'); it.seen = it.seen || {}; const ilk = !it.seen[f]; it.seen[f] = 1; catLove(it, fav ? d.love * 2 : d.love); playSystemBeep('plop'); if (it.slp) { it.slp = 0; lullaby(true); } if (World.catRoom.st.turned) World.catRoom.turnBack(false); catSay('mrrp'); World.catRoom.eat(f); setTimeout(() => CT.on && catSay('miyav'), 3300); for (let i = 1; i < 8; i++) setTimeout(() => CT.on && catSay('ye'), i * 300); if (fav && ilk) toast(`<b>${esc(catName(it))} ${d.ses} çok sever</b>Sevgisi iki kat artar`); updateUI(); saveGame(); renderCat();
        }
        function nameCat(v) { const it = catOf(CT.id); if (!it) return; v = String(v).trim().slice(0, 14); if (v) it.name = v; saveGame(); setHTML('cx-name', esc(catName(it))); }
        function coatCat(i) { const it = catOf(CT.id); it.coat = i; playSystemBeep('click'); World.recoat(); World.catRoom.coat(i); saveGame(); renderCat(); }
        function callCat() { const it = catOf(CT.id); closeCat(); World.callCat(it); }
        const COATC = ['#e8953f,#b5601c', '#a3a9af,#575e66', '#454147,#1d1b1f', '#ffffff,#ece4d6', '#f1ddb8,#d2b27e', '#fff 34%,#db863e 35% 67%,#3a3230 68%'];
        function renderCat() {
            const it = catOf(CT.id); if (!it || !CT.on) return; const h = catHeart(it), fed = isFed(it), left = Math.max(0, it.fed - Date.now()), next = CAT_HEART[h], pk = catCoat(it), T = CT.tab;
            setHTML('cx-name', esc(catName(it))); setHTML('cx-hearts', [0, 1, 2, 3, 4].map(i => `<span class="${i < h ? 'on' : ''}">${HEART}</span>`).join('') + `<small>${next ? `${it.love || 0}/${next}` : 'Tam'}</small>`); setHTML('cx-fed', fed ? `Tok<b>${dkT(left)}</b>` : 'Karnı<b>aç</b>'); document.getElementById('cx-fed').classList.toggle('hungry', !fed);
            setHTML('cx-snd', svgI('sound')); document.getElementById('cx-snd').classList.toggle('off', !(GAME.settings.sfxVol > 0)); document.getElementById('cx-turn').classList.toggle('on', !!World.catRoom.st.turned); setHTML('cx-tabs', [['besle', 'Besle'], ['oyna', 'Oyna'], ['bakim', 'Bakım'], ['gorun', 'Görünüm'], ['bag', 'Bağınız']].map(([k, n]) => `<button aria-pressed="${T === k}" onclick="catTab('${k}')">${n}</button>`).join(''));
            setHTML('cat-list', T === 'besle' ? `<div class="foods">${Object.keys(CAT_FOOD).map(f => { const d = CAT_FOOD[f], s = GAME.inventory[f === 'sut' ? 'milk' : f] || 0, c = foodCost(f), dis = f !== 'sut' ? !s : !s && GAME.money < c, fav = it.seen && it.seen[f] && catFav(it) === f; return `<div class="pc food ${dis ? 'lock' : ''}"><div class="pc-i ico">${svgI(d.icon)}${fav ? '<span class="pc-n">En sevdiği</span>' : ''}</div><b>${d.name}</b><small>${d.dk} dk tok, +${fav ? d.love * 2 : d.love} sevgi</small><button class="pc-b" onclick="feedCat('${f}')" ${dis ? 'disabled' : ''}>${s ? `Ver<i>${fmtN(s)} tane var</i>` : f === 'balik' ? 'Yok<i>Gölden tut</i>' : f === 'tavuk' ? `Yok<i>${coops().length ? 'Kümesten topla' : 'Kümes kur'}</i>` : fmtN(c) + COIN}</button></div>`; }).join('')}</div>`
                : T === 'oyna' ? oynaHTML(it) : T === 'bakim' ? bakimHTML(it) : T === 'gorun' ? `<label class="cx-l">Adı<input class="catname" maxlength="14" value="${esc(catName(it))}" onchange="nameCat(this.value)"></label><div class="coats">${COATS.map((n, i) => `<button aria-pressed="${pk === i}" onclick="coatCat(${i})"><i style="background:linear-gradient(135deg,${COATC[i]})"></i>${n}</button>`).join('')}</div><h4 class="cx-h4">Göz rengi</h4><div class="eyes">${EYES.map(([n, c], i) => `<button aria-pressed="${catEye(it) === i}" onclick="eyeCat(${i})" aria-label="${n}"><i style="background:${i === 6 ? `linear-gradient(90deg,${c})` : c}"></i>${n}</button>`).join('')}</div><h4 class="cx-h4">Kıyafet ve takı</h4>${CT.tryA ? `<div class="acb"><span><b>${CACC[CT.tryA][0]}</b><small>${GAME.money >= CACC[CT.tryA][1] ? 'Deniyor, yakıştı mı?' : `${fmtN(CACC[CT.tryA][1] - GAME.money)} altın eksik`}</small></span><button class="pc-b" onclick="buyAcc()" ${GAME.money >= CACC[CT.tryA][1] ? '' : 'disabled'}>${fmtN(CACC[CT.tryA][1])}${COIN}<i>Satın al</i></button></div>` : ''}<div class="coats">${ACC_ORD.map(i => { const o = accOwn(i), on = CT.tryA ? CT.tryA === i : (it.acc | 0) === i; return `<button class="${CT.tryA && CT.tryA === i ? 'try' : ''}" aria-pressed="${on}" onclick="accCat(${i})">${CACC[i][0]}<small>${!i ? '' : o ? 'Senin' : fmtN(CACC[i][1]) + COIN}</small></button>`; }).join('')}</div>`
                : `${h ? '<button class="pc-b cx-call" onclick="callCat()">Tarlaya, yanına çağır</button>' : ''}<ul class="perks">${CAT_PERK.map((p, i) => `<li class="${i < h ? 'on' : ''}">${HEART}<div><b>${i + 1}. kalp</b>${p}</div>${i < h ? '' : `<em>${CAT_HEART[i]}</em>`}</li>`).join('')}</ul><p class="cx-n"><b>Huyu: ${CTRAIT[catTrait(it)]}.</b> ${CTRAITT[catTrait(it)]}.</p><p class="cx-n">${it.spot ? `${esc(catName(it))} en çok ${CSPOT[catSpot(it)]} okşatmayı sever.` : 'Bir yerini okşatmayı daha çok seviyor. Okşayarak bul.'}</p>`);
        }
        // ============ KEDİ SESLERİ: hepsi oyunun içinde üretilir, her kedinin tonu ayrı ============
        const curveOf = (p, t, dur, pts) => { p.setValueAtTime(pts[0][1], t); for (const [k, v] of pts.slice(1)) p.linearRampToValueAtTime(v, t + k * dur); };
        let NOISE = null; const noiseBuf = A => { if (NOISE && NOISE.sampleRate === A.sampleRate) return NOISE; const b = NOISE = A.createBuffer(1, A.sampleRate * 2, A.sampleRate), d = b.getChannelData(0); for (let i = 0; i < d.length; i++) d[i] = Math.random() * 2 - 1; return b; };
        function vMeow(A, out, t, o) { // gırtlak sesi + üç ağız rezonansı: m-i-a-u
            const s = A.createOscillator(), s2 = A.createOscillator(), src = A.createGain(), env = A.createGain(), vb = A.createOscillator(), vg = A.createGain(); s.type = 'sawtooth'; s2.type = 'triangle'; const P = o.p.map(([k, v]) => [k, v * o.tone]); curveOf(s.frequency, t, o.d, P); curveOf(s2.frequency, t, o.d, P); vb.frequency.value = o.trill || 6.5; vg.gain.value = o.trill ? 60 : 9; vb.connect(vg); vg.connect(s.frequency); vg.connect(s2.frequency); s.connect(src); s2.connect(src);
            const n = A.createBufferSource(), ng = A.createGain(); n.buffer = noiseBuf(A); n.loop = true; ng.gain.value = o.breath || .1; n.connect(ng); ng.connect(src); for (const [pts, q, g] of [[o.f1, 5, 1], [o.f2, 7, .75], [[[0, 3100], [1, 3400]], 8, .22]]) { const f = A.createBiquadFilter(), fg = A.createGain(); f.type = 'bandpass'; f.Q.value = q; curveOf(f.frequency, t, o.d, pts); fg.gain.value = g; src.connect(f); f.connect(fg); fg.connect(env); } const dry = A.createGain(); dry.gain.value = .07; src.connect(dry); dry.connect(env);
            env.gain.setValueAtTime(0, t); for (const [k, v] of o.e || [[.12, .8], [.35, 1], [.7, .75], [1, 0]]) env.gain.linearRampToValueAtTime(v * o.v, t + k * o.d); env.connect(out); for (const x of [s, s2, vb, n]) { x.start(t); x.stop(t + o.d + .03); }
        }
        function vNoise(A, out, t, d, f0, f1, q, v, am) { const n = A.createBufferSource(), f = A.createBiquadFilter(), g = A.createGain(); n.buffer = noiseBuf(A); n.loop = true; n.playbackRate.value = .9 + Math.random() * .2; f.type = 'bandpass'; f.Q.value = q; f.frequency.setValueAtTime(f0, t); f.frequency.linearRampToValueAtTime(f1, t + d); g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(v, t + d * .3); g.gain.linearRampToValueAtTime(0, t + d); n.connect(f); f.connect(g); if (am) { const m = A.createGain(), o = A.createOscillator(), og = A.createGain(); m.gain.value = .5; og.gain.value = .5; o.frequency.value = am; o.connect(og); og.connect(m.gain); g.connect(m); m.connect(out); o.start(t); o.stop(t + d); } else g.connect(out); n.start(t, Math.random()); n.stop(t + d + .02); }
        const A1 = [[0, 380], [.35, 950], [.7, 880], [1, 420]], A2 = [[0, 1000], [.22, 2300], [.55, 1550], [1, 850]];
        const VOICE = {
            miyav: (A, o, t, k) => { const j = .94 + Math.random() * .14, d = .55 + Math.random() * .3; vMeow(A, o, t, { d, tone: k * j, v: .9, f1: A1, f2: A2, p: Math.random() < .5 ? [[0, 480], [.25, 730], [.6, 660], [1, 420]] : [[0, 560], [.35, 640], [.75, 800], [1, 690]] }); },
            aglan: (A, o, t, k) => vMeow(A, o, t, { d: 1 + Math.random() * .3, tone: k, v: .9, f1: A1, f2: A2, p: [[0, 520], [.2, 800], [.65, 860], [1, 470]], e: [[.1, .7], [.3, 1], [.8, .85], [1, 0]] }),
            mik: (A, o, t, k) => vMeow(A, o, t, { d: .24, tone: k * (1 + Math.random() * .15), v: .75, f1: [[0, 500], [.5, 900], [1, 600]], f2: [[0, 1700], [.5, 2400], [1, 1800]], p: [[0, 680], [.5, 930], [1, 740]] }),
            mrrp: (A, o, t, k) => vMeow(A, o, t, { d: .42, tone: k, v: .85, trill: 27, breath: .16, f1: [[0, 420], [1, 800]], f2: [[0, 1100], [1, 2100]], p: [[0, 400], [.6, 520], [1, 800]] }),
            cik: (A, o, t, k) => { for (let i = 0, n = 4 + Math.random() * 3; i < n; i++) vMeow(A, o, t + i * .115, { d: .065, tone: k * (1 + (i % 2) * .06), v: .7, breath: .3, f1: [[0, 900], [1, 700]], f2: [[0, 2500], [1, 2000]], p: [[0, 900], [1, 720]] }); },
            esne: (A, o, t, k) => { vMeow(A, o, t + .25, { d: 1.2, tone: k, v: .45, breath: .5, f1: [[0, 500], [.4, 1050], [1, 450]], f2: [[0, 1500], [.4, 1700], [1, 900]], p: [[0, 760], [.4, 640], [1, 360]] }); vNoise(A, o, t, 1.5, 1800, 700, 1.2, .5); },
            yala: (A, o, t) => vNoise(A, o, t, .13, 2100, 3600, 1.6, 1.7), horla: (A, o, t) => { vNoise(A, o, t, 1.3, 420, 640, 1.4, 2.8, 24); vNoise(A, o, t + 1.7, 1.2, 900, 500, 1.4, 1.1); },
            tara: (A, o, t) => vNoise(A, o, t, .2, 1700, 3000, .9, 1.1), pat: (A, o, t) => vNoise(A, o, t, .11, 480, 260, 1, 3), ye: (A, o, t) => { vNoise(A, o, t, .07, 1500, 900, 1.2, 2.2); vNoise(A, o, t + .09, .06, 2600, 1500, 1.5, 1.4); },
            tis: (A, o, t) => { vNoise(A, o, t, .85, 5200, 3300, .7, 1.1); vNoise(A, o, t, .5, 1900, 1300, 1.5, .4); }, homur: (A, o, t, k) => vMeow(A, o, t, { d: .8, tone: k * .42, v: .8, trill: 31, breath: .35, f1: [[0, 420], [1, 380]], f2: [[0, 1100], [1, 900]], p: [[0, 420], [.5, 500], [1, 380]] }),
            zil: (A, o, t) => { for (const [f, v] of [[2637, .3], [3951, .2], [5274, .1]]) { const s = A.createOscillator(), g = A.createGain(); s.frequency.value = f * (1 + Math.random() * .01); g.gain.setValueAtTime(v, t); g.gain.exponentialRampToValueAtTime(.001, t + .28); s.connect(g); g.connect(o); s.start(t); s.stop(t + .3); } }
        };
        const catTone = it => .86 + (it.id * 37 % 100) / 100 * .34, sayT = {};
        function catSay(k) { try { const it = catOf(CT.id), now = Date.now(); if (!it || !CT.on || !VOICE[k] || GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running' || now - (sayT[k] || 0) < 90) return; sayT[k] = now; const g = audioCtx.createGain(); g.gain.value = GAME.settings.sfxVol / 100 * .42; g.connect(audioCtx.destination); VOICE[k](audioCtx, g, audioCtx.currentTime + .01, catTone(it)); } catch (_) {} }
        function meow() { World.catRoom.meow(); catSay('miyav'); }
        const hiss = () => { catSay('tis'); if (Math.random() < .5) setTimeout(() => catSay('homur'), 450); };
        // mırıltı: 25 Hz'lik vuruşlar, telefon hoparlörünün verebildiği 180-900 Hz bandında; nefes alıp verirken tonu değişir
        function purrBuf(A) { const R = A.sampleRate, n = Math.floor(R * 2.4), b = A.createBuffer(1, n, R), d = b.getChannelData(0); let l1 = 0, l2 = 0, h = 0; for (let i = 0; i < n; i++) { const t = i / R, inh = t < 1.1, br = Math.pow(Math.sin(Math.PI * (inh ? t / 1.1 : (t - 1.1) / 1.3)), .5), hz = inh ? 27 : 24, ph = t * hz % 1, pl = Math.exp(-ph * 7), c = inh ? .16 : .1; const x = (Math.random() * 2 - 1) * pl; l1 += (x - l1) * c; l2 += (l1 - l2) * c; h += (l2 - h) * .02; const body = Math.sin(6.2832 * (inh ? 270 : 215) * t) * pl * .22 + Math.sin(6.2832 * (inh ? 410 : 330) * t) * pl * .12; d[i] = ((l2 - h) * 3.4 + body) * br * (inh ? .85 : 1); } let m = 0; for (const v of d) m = Math.max(m, Math.abs(v)); for (let i = 0; i < n; i++) d[i] /= m; return b; }
        let PR = null; function purrSet(v) { try { if (!PR) { if (!v || audioCtx.state !== 'running') return; const s = audioCtx.createBufferSource(), m = audioCtx.createGain(); s.buffer = purrBuf(audioCtx); s.loop = true; s.playbackRate.value = .95; m.gain.value = 0; s.connect(m); m.connect(audioCtx.destination); s.start(); PR = { m, v: 0 }; } const t = v * GAME.settings.sfxVol / 100 * .5; if (PR.v !== t) { PR.v = t; PR.m.gain.setTargetAtTime(t, audioCtx.currentTime, .18); } } catch (_) {} }
        const CTRAIT = ['Uykucu', 'Oyuncu', 'Meraklı', 'Konuşkan'], CTRAITT = ['Fırsat buldukça uyur', 'Yumağının peşini bırakmaz', 'Kelebekleri kovalar', 'Her şeye miyavlar'], catTrait = it => (it.id * 5 + 1) % 4;
        const ACTT = { sleep: 'Uyuyor, usulca okşa', turn: 'Sırtını okşa', flop: 'Yan yattı, keyfi yerinde', sirt: 'Göbeğini açtı, sevmeni bekliyor', gez: 'Odada geziniyor', gerin: 'Geriniyor', groom: 'Patisini temizliyor', window: 'Dışarıyı izliyor', play: 'Yumağıyla oynuyor', fly: 'Kelebek gördü', yawn: 'Esniyor', tilt: 'Seni dinliyor', beg: 'Acıktım diyor' };
const CACC = [['Takısız', 0], ['Zilli tasma', 2000], ['Papyon', 6000], ['Çiçek tacı', 15000], ['Çilek şapka', 40000], ['Atkı', 10000], ['Kral tacı', 250000]], ACC_ORD = [0, 1, 2, 5, 3, 4, 6], accOwn = i => !i || (GAME.catWear || (GAME.catWear = [])).includes(i);
        function accCat(i) { const it = catOf(CT.id); playSystemBeep('click'); World.catRoom.acc(i); World.catRoom.hop(); setTimeout(() => catSay(i === 1 ? 'zil' : 'mrrp'), 120); if (accOwn(i)) { it.acc = i; CT.tryA = 0; saveGame(); } else CT.tryA = i; renderCat(); }
        function buyAcc() { const it = catOf(CT.id), i = CT.tryA, c = i && CACC[i][1]; if (!i || GAME.money < c) return playSystemBeep('error'); addMoney(-c); GAME.catWear.push(i); it.acc = i; CT.tryA = 0; playSystemBeep('coin'); haptic('high'); setTimeout(() => catSay('miyav'), 200); toast(`<b>${CACC[i][0]} artık senin</b>Bütün kedilerin takabilir`); saveGame(); renderCat(); }
        function dropTry() { if (!CT.tryA) return; CT.tryA = 0; const it = catOf(CT.id); if (it && CT.on) World.catRoom.acc(it.acc | 0); }
        const EYES = [['Yeşil', '#9ccc4a'], ['Kehribar', '#f0b52e'], ['Mavi', '#4fb0e0'], ['Bakır', '#cf7a30'], ['Turkuaz', '#35c4ae'], ['Gümüş', '#aab7c2'], ['İki renk', '#4fb0e0 50%, #f0b52e 50%']];
        function eyeCat(i) { const it = catOf(CT.id); it.eye = i; playSystemBeep('click'); World.catRoom.eyes(i); World.recoat(); World.catRoom.hop(); saveGame(); renderCat(); }
        function catSound() { const on = GAME.settings.sfxVol > 0; if (on) CT.vol = GAME.settings.sfxVol; updateSetting('sfx', on ? 0 : CT.vol || 60); GAME.settings.sfxVol = on ? 0 : CT.vol || 60; if (audioCtx.state === 'suspended') audioCtx.resume(); if (on) purrSet(0); else setTimeout(() => catSay('miyav'), 150); saveGame(); renderCat(); }
        // ============ KEDİ BAKIMI: ihtiyaçlar, oyunlar, tarama, uyku ============
        // e enerji, f eğlence, c temizlik (0-100); karnı "fed" süresinden okunur
        const NEED = [['karin', 'fish', 'Karnı', 'Besle sekmesinden yemek ver'], ['e', 'bolt', 'Enerjisi', 'Uyuyunca dolar, oyun oynadıkça azalır'], ['f', 'paw', 'Eğlencesi', 'Oyna sekmesinden oyun seç'], ['c', 'broom', 'Temizliği', 'Bakım sekmesinden tüylerini tara']];
        function nd(it) { // zamanla azalır; oda kapalıyken kendi kendine dinlenir
            const now = Date.now(), n = it.nd || (it.nd = { e: 80, f: 55, c: 75, t: now, r: {} }), m = Math.min(720, (now - n.t) / 60000); n.t = now; if (m <= 0) return n; const live = CT.on && CT.id === it.id && m < 1, sl = it.slp; n.e = sl ? Math.min(100, n.e + m * 18) : live ? Math.max(4, n.e - m * .8) : Math.min(90, n.e + m * .8); n.f = Math.max(12, n.f - m * (sl ? .1 : .45)); n.c = Math.max(12, n.c - m * .22); if (sl && !live && n.e >= 100) it.slp = 0; return n;
        }
        const needV = (it, k) => k === 'karin' ? Math.min(100, Math.max(0, it.fed - Date.now()) / FED_MS * 100) : nd(it)[k];
        function needAdd(it, k, v) { const n = nd(it), o = n[k]; n[k] = Math.max(0, Math.min(100, n[k] + v)); if (o < 95 && n[k] >= 95 && Date.now() - (n.r[k] || 0) > 15 * 60000) { n.r[k] = Date.now(); catLove(it, 3); toast(`<b>${esc(catName(it))} çok mutlu</b>${{ f: 'Oyuna doydu', c: 'Tüyleri pırıl pırıl', e: 'Uykusunu aldı' }[k]}, +3 sevgi`); } }
        function needsHTML(it) { return NEED.map(([k, ic, n]) => { const v = Math.round(needV(it, k)); return `<button class="${v < 30 ? 'low' : ''}" style="--v:${v}" onclick="needTip('${k}')" aria-label="${n} yüzde ${v}">${svgI(ic)}</button>`; }).join(''); }
        function needTip(k) { const q = NEED.find(n => n[0] === k), it = catOf(CT.id); playSystemBeep('click'); toast(`<b>${q[2]} %${Math.round(needV(it, k))}</b>${q[3]}`); }
        const CPLAY = { lazer: { n: 'Lazer', d: 'Işığı gezdir, yakalasın', h: 'Parmağını yerde gezdir', u: 'yakalama' }, tuy: { n: 'Tüylü olta', d: 'Havada salla, zıplasın', h: 'Tüyü kaldır, zıplasın', u: 'kapma' }, top: { n: 'Yumak at', d: 'Fırlat, getirsin', h: 'Yumağı ileri fırlat', u: 'getirme' }, kutu: { n: 'Hangi kutuda', d: 'Saklansın, bul', h: 'Kediyi takip et', u: 'doğru' } };
        const CPIC = {
            lazer: '<ellipse cx="44" cy="40" rx="15" ry="5" fill="#ff3b3b" opacity=".3"/><ellipse cx="44" cy="40" rx="6" ry="2.500" fill="#ff2a2a"/><path d="M14 12l30 28" stroke="#ff4a4a" stroke-width="2.500"/><rect x="2" y="2" width="20" height="9" rx="4" transform="rotate(40 8 8)" fill="#4a5a66"/>',
            tuy: '<path d="M6 44L40 8" stroke="#9a6a3a" stroke-width="3.500"/><path d="M40 8q12 6 8 16" stroke="#fff" stroke-width="1.500" fill="none"/><path d="M48 23c-9 4-10 15-5 22 7-4 11-14 5-22z" fill="#ff5a7d"/><path d="M48 23c9 2 13 11 10 19-8-2-13-10-10-19z" fill="#ffc531"/>',
            top: '<circle cx="34" cy="28" r="16" fill="#f0a53c"/><path d="M19 24q16-10 30 0M19 32q15-10 30 2M26 14q12 12 6 30M40 13q-12 12-4 30" stroke="#c97f1c" stroke-width="2.200" fill="none"/><path d="M4 42q12 6 20-1" stroke="#f0a53c" stroke-width="2.500" fill="none"/>',
            kutu: '<path d="M10 20h44v26H10z" fill="#d3a266"/><path d="M7 14h50v8H7z" fill="#b98a50"/><path d="M29 22h6v24h-6z" fill="#e8c591"/><path d="M18 14l4-11 7 7h7l6-7 4 11z" fill="#8f959c"/><circle cx="27" cy="12" r="1.800" fill="#1c1c1c"/><circle cx="38" cy="12" r="1.800" fill="#1c1c1c"/>'
        };
        function oynaHTML(it) { const t = nd(it).e < 14; return `<div class="cg">${Object.keys(CPLAY).map(k => { const g = CPLAY[k], r = (it.rec || {})[k]; return `<button onclick="catPlay('${k}')" ${t ? 'disabled' : ''}><svg viewBox="0 0 64 50" class="${k}">${CPIC[k]}</svg><span><b>${g.n}</b><small>${t ? 'Çok yorgun' : g.d}</small>${r ? `<em>Rekor ${r}</em>` : ''}</span></button>`; }).join('')}</div>`; }
        function bakimHTML(it) { const n = nd(it), s = it.slp, B = (ic, b, d, fn, on, dis) => `<button class="${on ? 'on' : ''}" onclick="${fn}" ${dis ? 'disabled' : ''}>${ic}<span><b>${b}</b><small>${d}</small></span></button>`;
            return `<div class="cb">${B('<svg viewBox="0 0 48 48"><rect x="6" y="6" width="36" height="13" rx="6" fill="#d9576d"/><path d="M10 19v14M16 19v17M22 19v18M28 19v18M34 19v17M39 19v14" stroke="#8a5a30" stroke-width="3" stroke-linecap="round"/></svg>', CT.tool ? 'Tarağı bırak' : 'Tüylerini tara', CT.tool ? 'Tarağı tüylerinde gezdir' : `Temizlik %${Math.round(n.c)}, ${['bahar tüyü', 'yaz tüyü, kısa', 'tüyleri kalınlaşıyor', 'kış kürkü, kabarık'][seasonIdx()]}`, 'catTool()', CT.tool, s)}${B(svgI('note'), s ? 'Uyandır' : 'Ninniyle uyut', s ? `Dinleniyor, enerji %${Math.round(n.e)}` : n.e > 85 ? 'Hiç uykusu yok' : `Enerji %${Math.round(n.e)}`, s ? 'catWake()' : 'catSleep()', s, !s && n.e > 85)}</div>`; }
        function catTool() { const it = catOf(CT.id); CT.tool = !CT.tool; playSystemBeep('click'); if (CT.tool && !World.catRoom.st.turned) { World.catRoom.turnBack(true); } else if (!CT.tool) World.catRoom.turnBack(false); renderCat(); }
        function catTurn() { const it = catOf(CT.id); if (it.slp || World.catRoom.st.act === 'sleep') return toast(`<b>${esc(catName(it))} uyuyor</b>Uyanınca döner`); if (catCross() || World.catRoom.st.eat > 0) return; const v = !World.catRoom.st.turned; CT.tool = false; playSystemBeep('click'); catSay('mrrp'); World.catRoom.turnBack(v); renderCat(); }
        function catSleep() { const it = catOf(CT.id); CT.tool = false; it.slp = 1; World.catRoom.sleep(); lullaby(); renderCat(); saveGame(); }
        function catWake(soft = true) { const it = catOf(CT.id); if (!it) return; it.slp = 0; lullaby(true); if (soft) World.catRoom.wake(); renderCat(); saveGame(); }
        // müzik kutusu ninnisi (bu oyun için yazıldı)
        const LUL = [[0, 76], [.5, 79], [1, 83], [2, 81], [2.5, 79], [3, 76], [4, 74], [4.5, 76], [5, 79], [6, 76], [8, 72], [8.5, 76], [9, 79], [10, 78], [10.5, 76], [11, 74], [12, 71], [12.5, 74], [13, 76], [14, 76]], LBASS = [[0, 52], [2, 57], [4, 50], [6, 52], [8, 48], [10, 50], [12, 47], [14, 52]]; let LG = null;
        function lullaby(stop) { try { if (LG) { const g = LG; LG = null; g.gain.setTargetAtTime(0, audioCtx.currentTime, .3); } if (stop || GAME.settings.sfxVol <= 0 || audioCtx.state !== 'running') return; const A = audioCtx, g = LG = A.createGain(); g.gain.value = GAME.settings.sfxVol / 100 * .16; g.connect(A.destination); const N = (t, m, v, d) => { for (const [k, q] of [[1, 1], [3.01, .22]]) { const o = A.createOscillator(), e = A.createGain(); o.frequency.value = 440 * Math.pow(2, (m - 69) / 12) * k; e.gain.setValueAtTime(0, t); e.gain.linearRampToValueAtTime(v * q, t + .008); e.gain.exponentialRampToValueAtTime(.0008, t + d / k); o.connect(e); e.connect(g); o.start(t); o.stop(t + d); } }, B = .62, t0 = A.currentTime + .15; for (let r = 0; r < 2; r++) { for (const [b, m] of LUL) N(t0 + (b + r * 16) * B, m, .8, 1.7); for (const [b, m] of LBASS) N(t0 + (b + r * 16) * B, m + 12, .4, 2.2); } } catch (_) {} }
        // ---- oyun ekranı ----
        function catPlay(k) { jobHit('oyna'); dropTry(); const it = catOf(CT.id), n = nd(it); if (n.e < 14) return toast(`<b>${esc(catName(it))} çok yorgun</b>Önce biraz uyusun`); if (it.slp) catWake(false); CT.tool = false; CT.play = k; CT.pres = null; playSystemBeep('click'); purrSet(0); World.catRoom.st.turned = false; World.catRoom.st.tired = n.e < 35; World.catRoom.play(k); document.getElementById('catx').classList.add('play'); catHud(); setTimeout(() => catSay('mrrp'), 300); }
        function catPlayEnd() { playSystemBeep('click'); CT.play = ''; World.catRoom.stopPlay(); document.getElementById('catx').classList.remove('play'); document.getElementById('cx-end').innerHTML = ''; CT.tab = 'oyna'; renderCat(); requestAnimationFrame(catLayout); }
        function catHud(msg) { const G = World.catRoom.G; if (!G || !CT.play) return; const g = CPLAY[CT.play]; setHTML('cx-pn', `<b>${G.n}</b><small>${g.u}</small>`); setHTML('cx-pt', G.left > 0 || CT.play === 'lazer' || CT.play === 'tuy' ? `<i><s style="width:${Math.max(0, G.left / 30 * 100)}%"></s></i>` : `<em>${CT.play === 'top' ? `Atış ${Math.min(G.max, G.th)}/${G.max}` : `Tur ${Math.min(G.max, G.r + 1)}/${G.max}`}</em>`); setHTML('cx-ph', G.done ? '' : `<span>${G.k === 'kutu' ? { mix: 'Gözünü ayırma', pick: 'Hangi kutuda? Dokun', show: G.ok ? 'Buldun!' : 'Orada değilmiş' }[G.s] || g.h : G.t > 5 && G.n ? '' : g.h}</span>`.replace('<span></span>', '')); }
        function catEvt(e, n) {
            const it = catOf(CT.id); if (!it || !CT.play) return; if (e === 'catch') { playSystemBeep('coin'); haptic('hold'); needAdd(it, 'f', 4); if (Math.random() < .45) catSay(Math.random() < .5 ? 'mik' : 'cik'); const b = document.getElementById('cx-pn'); b.classList.remove('hit'); void b.offsetWidth; b.classList.add('hit'); } if (e === 'miss' && Math.random() < .3) catSay('mik'); if (e === 'pick') playSystemBeep('normal');
            if (e === 'end') { const g = CPLAY[CT.play], rec = n > ((it.rec || {})[CT.play] || 0), now = Date.now(), n0 = nd(it), good = n >= (CT.play === 'kutu' ? 3 : CT.play === 'top' ? 4 : 5), ok = good && now - (it.pg || 0) > 120000 && (it.love || 0) < 150; it.rec = it.rec || {}; if (rec) it.rec[CT.play] = n; needAdd(it, 'f', 14); needAdd(it, 'e', -13); needAdd(it, 'c', -3); if (ok) { it.pg = now; catLove(it, 5); } World.catRoom.st.tired = n0.e < 35; playSystemBeep('high'); setTimeout(() => catSay('miyav'), 250); saveGame();
                document.getElementById('cx-end').innerHTML = `<div class="pd-res win"><b>${n} ${g.u}</b><p>${rec ? 'Yeni rekor! ' : ''}${ok ? '+5 sevgi. ' : ''}Eğlencesi %${Math.round(n0.f)}, enerjisi %${Math.round(n0.e)}</p><div class="pd-b"><button class="pc-b soft" onclick="catPlayEnd()">Bitir</button><button class="pc-b" onclick="document.getElementById('cx-end').innerHTML='';catPlay('${CT.play}')" ${n0.e < 14 ? 'disabled' : ''}>${n0.e < 14 ? 'Çok yoruldu' : 'Tekrar oyna'}</button></div></div>`; }
        }
        // ---- tarama ----
        function brushRub(it, z, x, y, m) { const n = nd(it); CT.br = (CT.br || 0) + m; if (CT.br < 46) return; CT.br = 0; catSay('tara'); haptic('nib'); if (n.c >= 100) return; needAdd(it, 'c', z === 'sirt' ? 2.6 : 1.7); const h = document.createElement('i'); h.className = 'cx-hair'; h.style.cssText = `left:${x}px;top:${y}px;--dx:${(Math.random() - .5) * 120}px;--r:${Math.random() * 360}deg;color:${COATC[catCoat(it)].split(/[ ,]/)[0]}`; h.innerHTML = '<svg viewBox="0 0 24 24"><path d="M3 14c5-9 9 5 13-3 2-4 4-4 5-3M5 19c4-6 8 2 13-4" stroke="currentColor" stroke-width="2.200" fill="none" stroke-linecap="round"/></svg>'; h.onanimationend = () => h.remove(); document.getElementById('catx').appendChild(h); }
        function brushAt(x, y, on) { const e = document.getElementById('cx-brush'); e.style.display = CT.tool && on ? 'block' : 'none'; e.style.transform = `translate(${x - 34}px,${y - 54}px)`; }
        function simTick(dt) { const it = catOf(CT.id); if (!it || !CT.on) return; const n = nd(it), S = World.catRoom.st; S.need = n; if (!CT.play) { setHTML('cx-nd', needsHTML(it)); document.getElementById('catx').classList.toggle('night', !!it.slp); if (S.act === 'sleep' && !it.slp && S.at > 6 && n.e < 70) { it.slp = 1; S.ad = 1e9; renderCat(); } if (it.slp && n.e >= 100) { needAdd(it, 'e', 0); catWake(); toast(`<b>${esc(catName(it))} uykusunu aldı</b>Oynamaya hazır`); } } else catHud(); }
        const dkT = ms => { const s = Math.ceil(ms / 1000); return s >= 60 ? Math.ceil(s / 60) + ' dk' : s + ' sn'; };
        function catTick() { // 3 kalpten sonra tok kedi hediye getirir
            const now = Date.now(); for (const it of cats()) { if (catHeart(it) < 3 || !isFed(it)) { it.gift = 0; continue; } if (!it.gift) it.gift = now + 420000 + Math.random() * 300000; if (now < it.gift || !isFree()) continue; it.gift = 0; const x = catHeart(it) >= 5 ? 2 : 1, r = Math.random(); let t; if (r < .5) { const m = Math.round(marketBase() * 5 / 5) * 5 * x; addMoney(m); t = m.toLocaleString('tr-TR') + ' altın'; } else if (r < .8) { GAME.inventory.seed += 8 * x; t = 8 * x + ' tohum'; } else { const m = marketBase() * 8 * x; addMoney(m); t = m.toLocaleString('tr-TR') + ' altın'; } World.catHappy(it); playSystemBeep('coin'); toast(`<b>${esc(catName(it))} sana hediye getirdi</b>${t}`); updateUI(); saveGame(); }
        }

        // ============ ÇALIŞANLARIN USTALIĞI ============
        const MASTER = ['Acemi', 'Çırak', 'Kalfa', 'Usta', 'Büyük Usta'], MASTER_N = { tarla: [0, 400, 2500, 9000, 25000], temiz: [0, 40, 150, 400, 900], fab: [0, 60, 250, 800, 2000] };
        // n: her ustalık seviyesinde kazandırdığı (yüzde)
        const TRAIT = { hizli: ['Eli Çabuk', 4, '%{n} daha hızlı çalışır'], tohum: ['Tutumlu', 3, '%{n} ihtimalle tohum harcamadan eker'], bereket: ['Bereketli El', 3, '%{n} ihtimalle fazladan 1 çilek toplar'], titiz: ['Titiz', 12, 'Temizlikte %{n} fazla altın bulur'], merak: ['Meraklı', 10, 'İşinden %{n} fazla XP kazandırır'], cift: ['Becerikli', 1.5, '%{n} ihtimalle çift ürün çıkarır'], idare: ['İsraf Etmez', 2, '%{n} ihtimalle malzeme harcamaz'], bahsis: ['Güler Yüzlü', 3, '%{n} ihtimalle bahşiş alır'], sans: ['Şanslı', 3, '%{n} ihtimalle yolda tohum bulur'] };
        const BORN = { ekici: ['hizli', 'tohum', 'merak'], toplayici: ['hizli', 'bereket', 'merak'], temizlikci: ['hizli', 'titiz', 'merak'], jam_factory_t: ['bahsis', 'sans', 'merak'], jam_factory_p: ['cift', 'hizli', 'idare'], milk_factory_t: ['sans', 'bahsis', 'merak'], milk_factory_p: ['idare', 'cift', 'hizli'], juice_bar_t: ['merak', 'bahsis', 'sans'], juice_bar_p: ['hizli', 'cift', 'idare'], bakery_t: ['bahsis', 'merak', 'sans'], bakery_p: ['cift', 'idare', 'hizli'], icecream_shop_t: ['sans', 'merak', 'bahsis'], icecream_shop_p: ['hizli', 'idare', 'cift'], candy_factory_t: ['bahsis', 'sans', 'merak'], candy_factory_p: ['idare', 'hizli', 'cift'] };
        const steps = k => k === 'temizlikci' ? MASTER_N.temiz : HELPERS_DB[k] ? MASTER_N.tarla : MASTER_N.fab, workLvl = k => steps(k).filter(n => (GAME.work[k] || 0) >= n).length, traits = k => [BORN[k][0], ...(GAME.pick[k] ? [GAME.pick[k]] : [])];
        const eff = (k, t) => GAME.work && BORN[k] && traits(k).includes(t) ? TRAIT[t][1] * workLvl(k) / 100 : 0, roll = (k, t) => Math.random() < eff(k, t);
        const workName = k => { if (HELPERS_DB[k]) return HELPERS_DB[k].name; const r = k.slice(-1); return STAFF[k.slice(0, -2)][r].name; }, hired = k => HELPERS_DB[k] ? (GAME.helpers[k] | 0) > 0 : !!(GAME.producers[k.slice(0, -2)] && GAME.producers[k.slice(0, -2)].staff && GAME.producers[k.slice(0, -2)].staff[k.slice(-1)]), needPick = k => hired(k) && workLvl(k) >= 3 && !GAME.pick[k];
        function gainWork(k, n = 1) { const a = workLvl(k); GAME.work[k] = (GAME.work[k] || 0) + n; const b = workLvl(k); if (b > a) toast(`<b>${workName(k)} artık ${MASTER[b - 1]}</b>${needPick(k) ? 'Ona yeni bir özellik seç' : 'Özelliği güçlendi'}`); }
        function openWorker(k) { WK.k = k; WK.back = World.focus; playSystemBeep('click'); World.focus = null; switchView('worker'); renderWorker(); }
        const WK = { k: '' }, workerPic = k => HELPERS_DB[k] ? thumb(k) : `<img alt="" src="${staffFace(k.slice(0, -2), k.slice(-1))}">`;
        const traitText = (t, l) => TRAIT[t][2].replace('{n}', String(Math.round(TRAIT[t][1] * l * 10) / 10).replace('.', ','));
        function pickTrait(t) { if (!needPick(WK.k) || !BORN[WK.k].includes(t)) return; GAME.pick[WK.k] = t; playSystemBeep('high'); toast(`<b>${workName(WK.k)}: ${TRAIT[t][0]}</b>${traitText(t, workLvl(WK.k))}`); saveGame(); renderWorker(); }
        function renderWorker() {
            const k = WK.k, l = workLvl(k), S = steps(k), n = GAME.work[k] || 0, nx = S[l], card = (t, x) => `<div class="trait"><b>${TRAIT[t][0]}</b>${traitText(t, l)}${l < 5 ? `<small>Sonraki ustalıkta: ${traitText(t, l + 1)}</small>` : ''}${x || ''}</div>`; document.getElementById('sheet-title').textContent = workName(k);
            setHTML('worker-list', `<div class="wkhead">${workerPic(k)}<div><b>${MASTER[l - 1]}</b><span>${HELPERS_DB[k] ? 'Tarla yardımcısı' : BUILDINGS_DB.find(b => b.id === k.slice(0, -2)).name + ', ' + ROLE[k.slice(-1)].name}</span><i class="cbar"><s style="width:${nx ? (n - S[l - 1]) / (nx - S[l - 1]) * 100 : 100}%"></s></i><small>${nx ? `${n.toLocaleString('tr-TR')}/${nx.toLocaleString('tr-TR')} iş, sonra ${MASTER[l]}` : 'En yüksek ustalık'}</small></div></div><h3>Özellikleri</h3>${traits(k).map(t => card(t)).join('')}${GAME.pick[k] ? '' : l >= 3 ? `<h3>Yeni özellik seç</h3>${BORN[k].slice(1).map(t => card(t, `<button class="buy" onclick="pickTrait('${t}')">Bunu öğrensin</button>`)).join('')}` : '<p class="empty">Kalfa olunca ikinci bir özellik seçeceksin.</p>'}<p class="wknote">Çalıştıkça ustalaşır, ustalaştıkça özellikleri güçlenir.</p>`);
        }
        const masterChip = k => hired(k) ? `<button class="mchip ${needPick(k) ? 'new' : ''}" onclick="openWorker('${k}')">${needPick(k) ? 'Özellik seç' : MASTER[workLvl(k) - 1] + ', ' + TRAIT[BORN[k][0]][0]}</button>` : '';
        function v14Init() { GAME.work = GAME.work || {}; GAME.pick = GAME.pick || {}; }
        function v14Tick() { catTick(); if (document.getElementById('seed-pop').classList.contains('open') && !uiPressed) setHTML('seed-pop', seedPop()); if (CT.on && !uiPressed && document.activeElement.className !== 'catname') renderCat(); if (viewOpen('worker') && !uiPressed) renderWorker(); document.getElementById('btn-crew').classList.toggle('note', Object.keys(BORN).some(needPick)); }
        // ============ GARDIROP: önce üstünde gör, beğenirsen al ============
        const W = { tab: 'sapka', pv: null, pick: null, yaw: 1 }, TH = {};
        const wearOpen = (c, k) => { const w = WEAR[c].l[k]; return !w[1] || GAME.owned.includes(c + k) || !!(w[2] && w[2]()); };
        function openWear() { World.focus = null; W.pv = W.pick = null; switchView('wear'); renderWear(); }
        function wearTab(t) { playSystemBeep('click'); W.tab = t; W.pv = W.pick = null; renderWear(); document.getElementById('sheet-body').scrollTop = 0; }
        function wearTurn(d) { W.yaw = (W.yaw + d + 8) % 8; renderWear(); }
        function pickWear(c, k) { playSystemBeep('click'); if (wearOpen(c, k)) { GAME.look[c] = k; W.pv = W.pick = null; return lookChanged(); } W.pv = { ...GAME.look, [c]: k }; W.pick = [c, k]; renderWear(); }
        function dropWear() { playSystemBeep('click'); W.pv = W.pick = null; renderWear(); }
        function buyWear() { if (!W.pick) return; const [c, k] = W.pick, w = WEAR[c].l[k]; if (w[2] || GAME.money < w[1]) return playSystemBeep('error'); addMoney(-w[1]); GAME.owned.push(c + k); GAME.look[c] = k; W.pv = W.pick = null; playSystemBeep('coin'); lookChanged(); updateUI(); }
        function setColor(c, i) { GAME.look[c] = i; playSystemBeep('click'); lookChanged(); }
        function lookChanged() { delete FACES.ben; World.dressFarmer(); renderWear(); mePic(); saveGame(); }
        const thKey = (c, k) => { const L = GAME.look; return [c, k, L.ust, L.alt, L.sacR, L.ten, c === 'sac' ? '' : L.sac, c === 'kesim' ? '' : L.kesim].join(); };
        function fillThumbs() { const e = document.querySelector('#wear-list img[data-k]:not([src])'); if (!e || !viewOpen('wear')) { fillThumbs.on = 0; return; } const [c, k] = e.dataset.k.split('|'); e.src = TH[thKey(c, k)] = World.wearShot(c, k); requestAnimationFrame(fillThumbs); }
        function renderWear() {
            const L = W.pv || GAME.look, hex = v => '#' + v.toString(16).padStart(6, '0'), key = JSON.stringify(L) + W.yaw; if (W.key !== key) { W.key = key; W.img = World.farmerShot(L, W.yaw * Math.PI / 4 - .4); }
            const tabs = [...Object.keys(WEAR).map(c => [c, WEAR[c].name]), ['renk', 'Renkler']]; let body, foot = '';
            if (W.tab === 'renk') body = '<div class="wcol">' + Object.keys(COLORS).map(c => `<div><b>${COLORS[c][0]}</b><div class="sw">${COLORS[c][1].map((v, i) => `<button aria-label="${COLORS[c][0]} ${i + 1}" class="${GAME.look[c] === i ? 'on' : ''}" style="--c:${hex(v)}" onclick="setColor('${c}',${i})"></button>`).join('')}</div></div>`).join('') + '</div>';
            else { const c = W.tab; body = '<div class="wgrid">' + Object.keys(WEAR[c].l).map(k => { const w = WEAR[c].l[k], op = wearOpen(c, k), on = GAME.look[c] === k, sel = L[c] === k, src = TH[thKey(c, k)]; return `<button class="wc ${sel ? 'sel' : ''}" aria-pressed="${sel}" onclick="pickWear('${c}','${k}')"><img alt="" data-k="${c}|${k}" ${src ? `src="${src}"` : ''}><b>${w[0]}</b><small>${on ? 'Üstünde' : op ? 'Senin' : w[2] ? svgI('lock') + 'Kilitli' : fmtN(w[1]) + COIN}</small></button>`; }).join('') + '</div>'; }
            if (W.pick) { const w = WEAR[W.pick[0]].l[W.pick[1]], poor = !w[2] && GAME.money < w[1]; foot = `<div class="wfoot"><div><b>${w[0]}</b><small>${w[2] ? w[1] + ', açılır' : poor ? `${(w[1] - GAME.money).toLocaleString('tr-TR')} altın daha gerek` : 'Deniyorsun, henüz almadın'}</small></div><button class="wno" onclick="dropWear()">Vazgeç</button>${w[2] ? '' : `<button class="buy" onclick="buyWear()" ${poor ? 'disabled' : ''}>Satın al ${w[1].toLocaleString('tr-TR')}${COIN}</button>`}</div>`; }
            setHTML('wear-list', `<div class="wtop"><div class="wstage"><button class="wt" onclick="wearTurn(-1)" aria-label="Sola çevir"><svg viewBox="0 0 24 24"><path d="M15 5l-7 7 7 7"/></svg></button><img alt="Çiftçin" src="${W.img}"><button class="wt" onclick="wearTurn(1)" aria-label="Sağa çevir"><svg viewBox="0 0 24 24"><path d="M9 5l7 7-7 7"/></svg></button></div><div class="wtabs"><button onclick="openMaker()">Yüz, vücut</button>${tabs.map(([t, n]) => `<button class="${W.tab === t ? 'on' : ''}" onclick="wearTab('${t}')">${n}</button>`).join('')}</div></div><div class="wbody" id="wbody">${body}</div>${foot}`); { const w = document.getElementById('wbody'); if (w) { if (W.st && W.st[0] === W.tab) w.scrollTop = W.st[1]; w.onscroll = () => { W.st = [W.tab, w.scrollTop]; }; } }
            if (!fillThumbs.on) { fillThumbs.on = 1; requestAnimationFrame(fillThumbs); }
        }
        // kısa uyarılar pencere açmaz, üstte görünüp kaybolur
        const SOFT = ['Yetersiz', 'Eksik', 'Depo Dolu', 'Meşgul', 'Eksik Ürün', 'Depoyu Yükselt'];
        function v10Init() {
            const old = { plant_all: 150000, harvest_all: 250000, clean_all: 200000 }; let back = 0; for (const k in old) if (GAME.skills[k]) { back += old[k]; delete GAME.skills[k]; }
            if (back) { GAME.money += back; setTimeout(() => toast(`<b>Toplu beceriler kalktı</b>+${back.toLocaleString('tr-TR')} altın geri ödendi`), 4500); }
            for (const id in GAME.producers) { const d = GAME.producers[id]; if (!d.staff) d.staff = { t: d.autoCollect ? 1 : 0, p: d.level >= 10 ? 1 : 0 }; } // eskiden açılmış olan bedava gelir
        }
        function healQuest() { const i = GAME.fixedQuestIndex | 0, q = GAME.activeQuest; if ((GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7) || i < 1 || i > 5) return; const w = getNextQuest(i); if (!q || q.type !== w.type || q.target !== w.target) { GAME.activeQuest = null; generateNewQuest(); saveGame(); } }
        // ============ PANELLER ============
        function setHTML(id, h) { const e = document.getElementById(id); if (e._h !== h) { e._h = h; e.innerHTML = h; } }
        const svgI = n => `<svg class=ic><use href=#i-${n}></use></svg>`, SHOTS = {};
        function thumb(t) { return `<img alt="" src="${SHOTS[t] || (SHOTS[t] = World.shot(t))}">`; }
        function shopRow(t, title, sub, desc, btn, fn, dis) { return `<div class="shop-item">${thumb(t)}<div><b>${title}</b><span>${sub}</span>${desc ? `<small>${desc}</small>` : ''}</div><button class="buy" onclick="${fn}" ${dis ? 'disabled' : ''}>${btn}</button></div>`; }
        function itemRow(t) { const d = ITEMS_DB[t], bl = itemBlock(t), c = itemCost(t), n = countItem(t); return shopRow(t, d.name, `${d.max ? `${n}/${d.max}` : n + ' adet'}, güzellik +${String(d.puan).replace('.', ',')}`, d.desc, bl || fmtN(c) + COIN, `startItem('${t}')`, bl || GAME.money < c); }
        // ============ MAĞAZA KARTLARI ============
        const CIMG = {}, catImg = it => { const c = catKey(it); return CIMG[c] || (CIMG[c] = World.catShot(c)); };
        const puanT = p => String(p).replace('.', ',');
        function itemCard(t) {
            const d = ITEMS_DB[t], bl = itemBlock(t), c = itemCost(t), n = countItem(t), lock = bl && bl.startsWith('Seviye'), full = bl && !lock, poor = !bl && GAME.money < c;
            return `<div class="pc ${lock ? 'lock' : ''}"><div class="pc-i">${thumb(t)}${n ? `<b class="pc-n">${d.max ? n + '/' + d.max : 'x' + n}</b>` : ''}<span class="pc-f">${svgI('flower')}${puanT(d.puan)}</span></div><b>${d.name}</b>${d.desc ? `<small>${d.desc}</small>` : ''}<button class="pc-b" onclick="startItem('${t}')" ${bl || poor ? 'disabled' : ''}>${lock ? svgI('lock') + bl.replace(' gerekli', '') : full ? 'Hepsi sende' : c ? fmtN(c) + COIN : 'Yerleştir'}</button></div>`;
        }
        const grid = L => `<div class="pc-g">${L.map(itemCard).join('')}</div>`;
        function kindCards() {
            return '<h3>Özel tohumlar</h3><div class="pc-g three">' + Object.keys(KINDS).filter(k => !KINDS[k].mel || kindOpen(k)).map(k => { const d = KINDS[k], op = kindOpen(k), n = GAME.buyMode === 'max' ? 1 : GAME.buyMode, c = kindCost(k) * n, s = SEASONS[d.mevsim]; return `<div class="pc ${op ? '' : 'lock'}"><div class="pc-i ico">${ITEMS_INFO[k].icon}${GAME.seeds[k] ? `<b class="pc-n">${GAME.seeds[k]}</b>` : ''}</div><b>${d.name}</b><small>${sureYaz(8000 * d.sure)}, ${String(Math.round(d.deger / 1.2 * 10) / 10).replace('.', ',')} kat değerli. ${s.name} çileği.</small><button class="pc-b" onclick="buyKind('${k}')" ${!op || GAME.money < c ? 'disabled' : ''}>${op ? (n > 1 ? `<i>${n} tane</i>` : '') + fmtN(c) + COIN : svgI('lock') + `<i>${kindLock(k)}</i>`}</button></div>`; }).join('') + '</div>';
        }
        function fedBar(it) { const left = Math.max(0, (it.fed || 0) - Date.now()), p = Math.min(100, left / (FED_MS * 2) * 100); return `<i class="fed"><s style="width:${left ? Math.max(6, p) : 0}%"></s></i><small>${left ? 'Tok, ' + dkT(left) + ' kaldı' : 'Karnı aç'}</small>`; }
        function feedFrom(id, el) { const it = GAME.items.find(i => i.id === id); if (it) { feedItem(it, el); renderFarmShop(); } }
        function animalHTML() {
            const C = cats(), H = GAME.items.filter(i => i.t === 'kumes'), B = countItem('kovan'), fish = GAME.inventory.balik || 0, pond = countItem('golet'), hungry = [...C, ...H].filter(i => !isFed(i)).length, own = C.length + H.length + B;
            return `<div class="an-top"><div class="an-fish">${svgI('fish')}<b>${fmtN(fish)}</b></div><div><b>${own ? hungry ? `${hungry} hayvanın aç` : 'Hepsinin keyfi yerinde' : 'Henüz hayvanın yok'}</b><small>${pond ? 'Balıkla kedileri ve tavukları besle' : itemBlock('golet').startsWith('Seviye') ? 'Balık göleti 4. seviyede açılır' : 'Balık için bir gölet kur'}</small></div>${pond ? '<button class="pc-b" onclick="openFish()">Balık tut</button>' : itemBlock('golet') ? '' : `<button class="pc-b" onclick="openShop('build')">Göleti gör</button>`}</div>
                ${own ? '<h3>Hayvanların</h3>' : ''}${C.map(it => `<button class="an-c" onclick="openCat(${it.id})"><span class="an-i"><img alt="" src="${catImg(it)}"></span><span class="an-t"><b>${esc(catName(it))}</b>${heartsHtml(catHeart(it))}${fedBar(it)}</span><span class="an-go">${isFed(it) ? 'Sev' : 'Besle'}</span></button>`).join('')}${H.map((it, i) => `<div class="an-c"><span class="an-i">${thumb('kumes')}</span><span class="an-t"><b>Tavuklar${H.length > 1 ? ' ' + (i + 1) : ''}</b><small>${it.hs ? `${it.hs} tavuk hazır` : isFed(it) ? `Yeni tavuk ${dkT(henLeft(it))} sonra` : 'Besle, tavuk yetiştirsin'}</small>${fedBar(it)}</span>${it.hs ? `<button class="an-go get" onclick="henTake(catOf(${it.id}), this)">Topla ${it.hs}</button>` : ''}<button class="an-go" onclick="feedFrom(${it.id}, this)" ${fish ? '' : 'disabled'}>${fish ? 'Besle' : 'Balık yok'}</button></div>`).join('')}${B ? `<div class="an-c"><span class="an-i">${thumb('kovan')}</span><span class="an-t"><b>${B} arı kovanı</b><small>Yakındaki hasatlarda %15 ihtimalle fazladan çilek. Beslenmeleri gerekmez.</small></span></div>` : ''}
                <h3>Yeni yuva al</h3>${grid(['kedievi', 'kumes', 'kovan'])}`;
        }
        function helperCard(t) {
            const d = HELPERS_DB[t], l = GAME.helpers[t] | 0, c = helperCost(t), lk = GAME.areaLvl < HELPER_LEVEL, mx = l >= HELPER_MAX, on = helperOn(t);
            return `<div class="hc ${l ? '' : 'new'}"><span class="hc-i">${thumb(t)}</span><div class="hc-t"><b>${d.name}</b><em>${[0, 1, 2, 3, 4].map(i => `<s class="${i < l ? 'on' : ''}"></s>`).join('')}</em><small>${d.desc}</small></div><button class="pc-b" onclick="hireHelper('${t}')" ${mx || lk || GAME.money < c ? 'disabled' : ''}>${mx ? 'En yüksek' : lk ? svgI('lock') + 'Seviye ' + HELPER_LEVEL : `<i>${l ? 'Hızlandır' : 'İşe al'}</i>${fmtN(c)}${COIN}`}</button>${l ? `<div class="hc-f"><label class="wk"><span class="switch"><input type="checkbox" ${on ? 'checked' : ''} onchange="restHelper('${t}')"><span class="slider"></span></span>${on ? 'Çalışıyor' : 'Molada'}</label>${masterChip(t)}</div>` : ''}</div>`;
        }
        function decorHTML() {
            const p = beautyPoints(), b = beautyBonus() * 100; return `<div class="be-top"><div class="be-r"><svg viewBox="0 0 80 80"><circle cx="40" cy="40" r="34"/><circle class="v" cx="40" cy="40" r="34" pathLength="100" style="stroke-dashoffset:${100 - Math.min(100, p)}"/></svg><b>${Math.floor(p)}</b></div><div><b>Çiftliğin güzelliği</b><small>${b >= 10 ? 'Tam puan! Tezgâhta her şey %10 pahalıya satılıyor.' : `Tezgâhta her şey %${b.toFixed(1).replace('.', ',')} pahalıya satılıyor. 100 puanda %10 olur.`}</small></div></div>${paintHTML()}<h3>Süsler</h3>${grid(Object.keys(ITEMS_DB).filter(t => ITEMS_DB[t].grup === 'sus' && (t !== 'kupa' || GAME.cups)))}`;
        }
        function renderFarmShop() {
            if (viewOpen('book')) renderBook(); if (viewOpen('wear')) renderWear(); if (viewOpen('dost')) renderFriends(); if (viewOpen('race')) renderRace(); if (viewOpen('fid')) renderFid(); if (viewOpen('sefer')) renderSefer(); if (viewOpen('chef') && !(CK.g && !CK.g.done)) renderChef(); if (viewOpen('jobs')) renderJobs(); if (viewOpen('shop')) { setHTML('kind-list', kindCards()); const m = getMaxLand(); setHTML('land-bar', `<i class="cbar"><s style="width:${GAME.totalCells / 100 * 100}%"></s><u style="width:${m}%"></u></i><small>${GAME.totalCells < m ? `${m - GAME.totalCells} arazi daha alabilirsin` : m >= 100 ? 'Bütün araziler senin' : 'XP kazandıkça yeni arazi hakkı açılır'}</small>`); }
            if (viewOpen('crew')) setHTML('crew-list', crewBar() + '<h3>Tarla yardımcıları</h3>' + Object.keys(HELPERS_DB).map(helperCard).join('') + staffShop());
            if (viewOpen('hayvan')) setHTML('animal-list', animalHTML()); if (viewOpen('decor')) setHTML('decor-list', decorHTML());
            if (viewOpen('ach')) setHTML('ach-list', ACH_DB.map(a => { const s = GAME.ach[a.id] | 0, v = a.val(), done = s >= 3, n = a.n[Math.min(2, s)]; return `<div class="ach ${done ? 'done' : ''}"><div class="stars">${[0, 1, 2].map(i => `<svg viewBox="0 0 24 24" class="${i < s ? 'on' : ''}"><path d="M12 2l3 6.500 7 .800-5.200 4.800 1.500 7-6.300-3.600L5.700 21l1.500-7L2 9.300l7-.800z"/></svg>`).join('')}</div><div class="at"><b>${a.name}</b><span>${a.txt.replace('{n}', n.toLocaleString('tr-TR'))}</span><i><s style="width:${done ? 100 : Math.min(100, v / n * 100)}%"></s></i><small>${done ? 'Tamamlandı' : `${Math.min(v, n).toLocaleString('tr-TR')}/${n.toLocaleString('tr-TR')}, ödül ${fmtN(ACH_GOLD[s])} altın ve ${fmtN(ACH_XP[s])} XP`}</small></div>${achReady(a) ? `<button class="buy" onclick="claimAch('${a.id}')">Al</button>` : ''}</div>`; }).join(''));
            if (viewOpen('truck')) { const q = GAME.truck; setHTML('truck-list', !q || !q.on ? '<p class="empty">Kamyon şu an yolda değil.</p>' : `<div class="beauty"><b>Büyük sipariş</b>Ödül: ${q.reward.toLocaleString('tr-TR')} ${COIN} ve ${q.xp.toLocaleString('tr-TR')} ${svgI('star')}<br><small>Tamamlanmazsa yüklediğin malların %60 değeri ödenir.</small></div>` + q.items.map(i => { const have = GAME.inventory[i.k] || 0, full = i.have >= i.n; return `<div class="shop-item"><span class="big">${ITEMS_INFO[i.k].icon}</span><div><b>${ITEMS_INFO[i.k].name}</b><span>Yüklenen ${i.have}/${i.n}</span><small>Elinde ${have}</small><i class="bar"><s style="width:${i.have / i.n * 100}%"></s></i></div><button class="buy" onclick="truckLoad('${i.k}')" ${full || !have ? 'disabled' : ''}>${full ? 'Tamam' : 'Yükle'}</button></div>`; }).join('')); }
        }
        function renderQuestLine() {
            if (GAME.jobs && jobsOn()) return jobLine(document.getElementById('quest-line')); const q = GAME.activeQuest, e = document.getElementById('quest-line'), hide = !q || (GAME.tutorialStep >= 1 && GAME.tutorialStep <= 7); e.style.display = hide ? 'none' : ''; if (hide) return;
            const ok = q.current >= q.target; e.classList.toggle('ok', ok); setHTML('quest-line', `<span>${q.desc || q.text}</span><b>${ok ? (q.supply ? 'Teslim et' : 'Ödülü al') : `${fmtN(q.current)}/${fmtN(q.target)}`}</b><s style="width:${Math.min(100, q.current / q.target * 100)}%"></s>`);
        }
        // Toplanan çilek envantere uçar
        let flying = 0;
        function flyBerry(el, kind) {
            if (flying > 9 || document.hidden || matchMedia('(prefers-reduced-motion: reduce)').matches) return; const to = bagTo(kind || 'strawberry'); if (!to || !el || !el.getBoundingClientRect) return;
            const a = el.getBoundingClientRect(), b = to.getBoundingClientRect(); if (a.left < -60 || a.left > innerWidth || a.top < 0 || a.top > innerHeight) return; const f = document.createElement('div'); f.className = 'fly'; f.innerHTML = kind ? ITEMS_INFO[kind].icon : svgI('strawberry'); document.body.appendChild(f); flying++;
            const x0 = a.left + 12, y0 = a.top, x1 = b.left + b.width / 2 - 12, y1 = b.top + b.height / 2 - 12, an = f.animate([{ transform: `translate(${x0}px,${y0}px) scale(1.2)` }, { transform: `translate(${(x0 + x1) / 2 + 40}px,${Math.min(y0, y1) + Math.abs(y0 - y1) * .35}px) scale(1.35)`, offset: .5 }, { transform: `translate(${x1}px,${y1}px) scale(.7)` }], { duration: 620, easing: 'ease-in' }); an.onfinish = () => { f.remove(); flying--; to.classList.remove('hit'); void to.offsetWidth; to.classList.add('hit'); };
        }
        function extrasInit() { GAME.stats = Object.assign({ orders: 0, trucks: 0, obstacles: 0, seasons: 0 }, GAME.stats); GAME.helpers = GAME.helpers || {}; GAME.rest = GAME.rest || {}; GAME.ach = GAME.ach || {}; GAME.items = GAME.items || [];
            // eski kayıt: köpek kulübesi kedi evine döner, inekler ödenen parayla geri alınır
            GAME.items.forEach(i => { if (i.t === 'kulube') i.t = 'kedievi'; }); const cows = GAME.items.filter(i => i.t === 'inek').length;
            if (cows) { let back = 0; for (let i = 0; i < cows; i++) back += Math.round(15000 * Math.pow(1.8, i) / 10) * 10; GAME.items = GAME.items.filter(i => i.t !== 'inek'); GAME.money += back; setTimeout(() => toast(`<b>İnekler emekli oldu</b>+${back.toLocaleString('tr-TR')} altın geri ödendi`), 4000); }
            if (!GAME.yearStart) GAME.yearStart = Date.now(); if (GAME.seasonSeen === undefined) GAME.seasonSeen = seasonIdx(); }
        function extrasTick() {
            healQuest();
            notifyTick(); seasonTick(); v8Tick(); v9Tick(); v14Tick(); v23Tick(); truckTick(); weatherTick(); const r = ACH_DB.some(achReady); { const a = raceNote(), c = !!GAME.sefer && !!seferReady(); document.getElementById('tab-race').classList.toggle('note', a); document.getElementById('btn-sefer').classList.toggle('note', c); document.getElementById('btn-sefer').classList.toggle('new', !seferOpen()); document.getElementById('btn-book').classList.toggle('note', Object.keys(BOOK_SETS).some(k => !GAME.book.got[k] && BOOK_SETS[k].have() >= BOOK_SETS[k].all())); } document.getElementById('btn-koy').classList.toggle('note', raceNote()); document.getElementById('btn-ach').classList.toggle('note', r); if (viewOpen('truck') || viewOpen('shop') || viewOpen('crew') || viewOpen('decor') || viewOpen('hayvan') || viewOpen('ach')) if (!uiPressed) renderFarmShop();
            const today = dayKey(new Date()); if (GAME.daily && GAME.daily.d && GAME.daily.d !== today && !extrasTick.asked) { extrasTick.asked = today; checkDaily(); }
        }
        // --- ENGELLER: araziye ve tesise yer açmak için kaldırılır ---
        // size: kapladığı kare, sn: söküm süresi, fiyat: pazar taban fiyatının katı, start: ilk haritadaki sayı
        const OBSTACLES_DB = {
            cali:  { name: 'Çalı', size: [1, 1], sn: 15, fiyat: 0.5, xp: 3, start: 11, h: 1.1 },
            tas:   { name: 'Taş', size: [1, 1], sn: 30, fiyat: 1, xp: 6, start: 9, h: 0.9 },
            kutuk: { name: 'Kütük', size: [1, 1], sn: 45, fiyat: 1.2, xp: 8, start: 7, h: 0.8 },
            kalas: { name: 'Kalas Yığını', size: [2, 1], sn: 60, fiyat: 1.6, xp: 12, start: 6, h: 1.1 },
            agac:  { name: 'Ağaç', size: [2, 2], sn: 120, fiyat: 3, xp: 25, start: 7, h: 4.6 },
            kaya:  { name: 'Büyük Kaya', size: [2, 2], sn: 300, fiyat: 6, xp: 60, start: 5, h: 2 },
            hazine: { name: 'Gömülü Hazine', size: [1, 1], sn: 25, fiyat: 0, xp: 150, start: 0, h: 1.2 }
        };
        const OBSTACLE_WORKERS = 2;             // aynı anda sökülebilecek engel
        const OBSTACLE_RESPAWN = 10 * 60000;    // 10 dakikada bir yeni engel çıkar...
        const OBSTACLE_LIMIT = 16;              // ...ama haritada bu sayıdan az engel kaldıysa
        function obstacleCost(o) { return o.t === 'hazine' ? 0 : Math.max(5, Math.round(marketBase() * OBSTACLES_DB[o.t].fiyat / 5) * 5); }
        function obstacleBusy() { return GAME.obstacles.filter(o => o.end).length; }
        function clearObstacle() {
            const o = World.obSel; if (!o || o.end) return;
            const c = obstacleCost(o);
            if (GAME.money < c || obstacleBusy() >= OBSTACLE_WORKERS) return playSystemBeep('error');
            addMoney(-c); o.ms = digMs(o); o.end = Date.now() + o.ms; o.paid = c;
            playSystemBeep('normal'); World.closeOb(); saveGame();
        }
        function obstacleTick() {
            const now = Date.now(); let changed = false;
            for (const o of GAME.obstacles) if (o.end) { delete o.end; o.hp = 1; } // eski kayıtta işçi çalışıyordu
            // eksilenlerin yerine zamanla yenileri çıkar (oyun kapalıyken de sayılır)
            if (!GAME.obsNext) GAME.obsNext = now + OBSTACLE_RESPAWN;
            for (let i = 0; i < OBSTACLE_LIMIT && now >= GAME.obsNext; i++) {
                GAME.obsNext += OBSTACLE_RESPAWN;
                if (GAME.obstacles.filter(o => o.t !== 'hazine').length < OBSTACLE_LIMIT) { World.addOb(['cali', 'cali', 'tas', 'tas', 'kutuk', 'kalas', 'agac'][Math.floor(Math.random() * 7)]); changed = true; }
            }
            if (now >= GAME.obsNext) GAME.obsNext = now + OBSTACLE_RESPAWN;
            if (changed) { updateUI(); saveGame(); }
        }
        function sureYaz(ms) { const s = Math.max(0, Math.ceil(ms / 1000)); return s < 60 ? s + ' sn' : Math.floor(s / 60) + ' dk' + (s % 60 ? ' ' + s % 60 + ' sn' : ''); }
        function renderObBar(o) {
            const d = OBSTACLES_DB[o.t], c = obstacleCost(o), busy = obstacleBusy(), full = busy >= OBSTACLE_WORKERS, msg = document.getElementById('ob-msg'), btn = document.getElementById('ob-clear');
            const m = `<b>${d.name}</b><br>` + (o.end ? `Kaldırılıyor, ${sureYaz(o.end - Date.now())} kaldı` : `Süre ${sureYaz(digMs(o))}, ödül ${d.xp} XP<br><small>${full ? 'İki işçi de meşgul, birinin bitmesini bekle' : `Boşta işçi: ${OBSTACLE_WORKERS - busy}/${OBSTACLE_WORKERS}`}</small>`);
            if (msg.innerHTML !== m) msg.innerHTML = m;
            btn.style.display = o.end ? 'none' : ''; btn.disabled = full || GAME.money < c; const t = o.t === 'hazine' ? 'Kaz' : `Kaldır ${fmtN(c)}${COIN}`; if (btn.dataset.t !== t) { btn.dataset.t = t; btn.innerHTML = t; }
        }
        // 3D dünyanın kısa tanıtımı (bir kez)
        function showWorldTips(full) {
            setTimeout(() => { if (!full) document.querySelectorAll('#modal-msg .tips li').forEach(li => { const b = li.querySelector('b'); if (b && ['Köylüler', 'Kargalar', 'Mevsimler', 'Kamyon'].includes(b.textContent)) li.remove(); }); }, 0);
            GAME.flags.tips3d = true; World.closeSheet(); World.overview();
            showModal("Çiftliğini Tanı", `<ul class="tips">
                <li><b>Pazar</b>: tezgâhın burada. Raflara ürün koy, köylüler alsın.</li>
                <li><b>Alttaki düğmeler</b>: malzeme, tesis, ekip, hayvan ve süs. Yeni şeyler seviye atladıkça açılır.</li>
                <li><b>Köylüler</b>: yoldan gelip bir şey isterler. Dost oldukça hikâyeyi öğrenirsin. Hepsiyle dost olunca Büyük Şenlik yapılır.</li>
                <li><b>Kargalar</b> olgun çileği yer, dokunup kovala. <b>Gölette</b> tuttuğun balıkla kedileri ve tavukları besle.</li>
                <li><b>Mevsimler</b>: 12 dakikada bir değişir. Üstteki mevsime dokunup etkilerini gör.</li>
                <li><b>Kamyon</b>: seviye 6'dan sonra gelir, büyük siparişi süresinde yükle.</li>
                <li><b>Düzenle</b>: arazileri ve yapıları sürükleyerek taşı, çevir, geri al.</li>
                <li><b>Seviye</b>: XP kazandıkça orman açılır, arazin genişler.</li>
                <li><b>Taş, ağaç, kütük ve kalaslar</b> yer kaplar. Dokun, çiftçin gidip kaldırsın. Dokundukça hızlanır.</li>
                <li><b>Bilgi Ağacı</b>: beceriler. <b>Çiftlik Evi</b>: ayarlar. <b>Köy</b>: dostların ve defterin.</li>
                <li><b>Tüccar Durağı</b>: tüccar arabasıyla yoldan buraya gelir.</li>
                <li>Kaydırarak gez, iki parmakla yaklaş ve döndür. Tarlaya basılı tutup sürükleyerek art arda ek, topla, temizle.</li>
                <li><b>Çiftçin</b> haritada gezer. Boş yere dokun, oraya yürür. Ona dokunup kıyafetini değiştir.</li></ul>`, [{ text: "Tamam", bg: "#4caf50" }]);
        }
        function showAbout() {
            playSystemBeep('click');
            
            const content = `
                <div style="text-align:left; font-size:0.9em; line-height:1.5;">
                    <p><b><svg class=ic><use href=#i-strawberry></use></svg> Süper Çilek Çiftliği'ne Hoşgeldin!</b></p>
                    <p>Amacın, küçük bir bahçeden başlayıp devasa bir sanayi imparatorluğu kurmak.</p>
                    
                    <hr style="border:0; border-top:1px dashed #ccc; margin:10px 0;">
                    
                    <p><b><svg class=ic><use href=#i-gear></use></svg> OYUN MANTIĞI:</b></p>
                    <ul style="padding-left:20px; margin:5px 0;">
                        <li><b>Ekim & Hasat:</b> Çilek ekerek sermaye yap.</li>
                        <li><b>Tezgâh:</b> Altın ve XP kazanmanın en iyi yolu raflarını dolu tutmaktır.</li>
                        <li><b>Tedarik Zinciri:</b> Basit ürünleri birleştir! 
                            <br><i>Örn: Çilek → Toz şeker → Meyve suyu</i></li>
                        <li><b>Gezgin Tüccar:</b> Hammaddeleri (Süt, Un, Buz) sadece tüccardan ucuza alabilirsin. Stok yapmayı unutma!</li>
                    </ul>

                    <hr style="border:0; border-top:1px dashed #ccc; margin:10px 0;">

                    <p><b><svg class=ic><use href=#i-trophy></use></svg> NASIL KAZANIRIM?</b></p>
                    <p>Oyunun nihai hedefi <b>"Efsane"</b> rütbesine (Rank 5) ulaşmak ve tüm fabrikaları son seviyeye getirmektir.</p>
                    <p><i>İyi eğlenceler, Çilek Kralı!</i></p>
                </div>
            `;

            showModal("Hakkında", content, [{text:"Anladım, Teşekkürler", bg:"#2196f3"}]);
        }
        
        
        // --- MOBİL İÇİN TAMİR FONKSİYONU ---
        function fixQuestMobile() {
            if (GAME.activeQuest) {
                GAME.activeQuest.current = GAME.activeQuest.target; // İlerlemeyi fulle
                updateQuestUI(); // Ekranı güncelle
                showModal("Tamir Edildi", "Görev başarıyla tamamlandı sayıldı! Şimdi 'Ödülü Al' butonuna basabilirsin.", [{text:"Süper", bg:"#4caf50"}]);
            } else {
                showModal("Hata", "Şu an aktif bir görev yok.", [{text:"Tamam", bg:"#f44336"}]);
            }
        }

     // --- YENİ YARDIMCI FONKSİYON ---
const TOOL_REPLACEMENT_ITEMS = ['jam', 'strawberry_milk', 'pie', 'juice', 'icecream', 'candy', 'flour', 'milk', 'sugar', 'ice'];

/**
 * Görev 30'dan sonra rastgele bir envanter öğesi döndürür.
 * Tool yerine kullanılacak.
 */
// --- GELİŞMİŞ ÖDÜL SİSTEMİ ---
function getAlternativeReward(amount) {
    // 1. Rastgele Seçim Havuzu (Tüm ürünler)
    const possibleItems = [
        'jam', 'strawberry_milk', 'pie', 'juice', 'icecream', 'candy', // Üretilenler
        'flour', 'milk', 'sugar', 'ice' // Tüccar Malzemeleri
    ];

    // 2. Rastgele birini seç
    let pickedItem = possibleItems[Math.floor(Math.random() * possibleItems.length)];
    let finalRewardKey = pickedItem;
    let finalAmount = amount;

    // 3. KONTROL: Oyuncu bunu üretebilir mi?
    // Ürünlerin hangi binada üretildiğini tanımlıyoruz
    const productionMap = {
        'jam': 'jam_factory',           // Reçel -> Reçel Fabrikası
        'strawberry_milk': 'milk_factory', // Çilekli Süt -> Süt Fabrikası
        'juice': 'juice_bar',           // Meyve Suyu -> Meyve Barı
        'pie': 'bakery',                // Turta -> Fırın
        'icecream': 'icecream_shop',    // Dondurma -> Dondurmacı
        'candy': 'candy_factory'        // Şeker -> Şekerci
    };

    // Eğer seçilen ürün bir üretim ürünüyse (Listede varsa)
    if (productionMap[pickedItem]) {
        const requiredBuilding = productionMap[pickedItem];
        
        // BİNA KONTROLÜ: Bina yoksa veya henüz inşa edilmediyse
        if (!GAME.producers[requiredBuilding]) {
            // Ödülü TOHUM'a çevir!
            finalRewardKey = 'seed';
            
            // Tohum ucuz olduğu için miktarı arttır (2 katı ver)
            // Böylece oyuncu "Boş ödül aldım" demez, sevinir.
            finalAmount = Math.ceil(amount * 2); 
        }
    }

    // 4. Ödül Objesini Oluştur ve Gönder
    let reward = {};
    
    // Miktar güvenliği (En az 1 olsun)
    finalAmount = Math.max(1, Math.floor(finalAmount));
    
    reward[finalRewardKey] = finalAmount;
    return reward;
}
        //  YENİ: Temizlik Ödülünü Hesapla (Geliştikçe Artar)
function getCleanReward() {
    // 1. Standart Başlangıç Ödülü
    let money = 8;
    let xp = 3;

    // 2. XP Bonusu (Tecrübeli çiftçi daha iyi temizler)
    // Her 500 XP için +1 Altın ekle
    money += Math.round(marketBase() * 0.12);

    // 3. Rütbe Bonusu
    // Her rütbe seviyesi için +3 Altın ve +1 XP ekle
    money += (GAME.rank * 3);
    xp += (GAME.rank * 1);

    return { money: money, xp: xp };
}
        //  YENİ: Çevrimdışı Üretim Hesaplayıcısı
        document.getElementById('sheet').addEventListener('pointerdown', () => { uiPressed = true; });
        ['pointerup', 'pointercancel'].forEach(ev => window.addEventListener(ev, () => setTimeout(() => { uiPressed = false; if (renderPanels.late) { renderPanels.late = false; renderPanels(); } }, 40)));
        // Önce açılış ekranı görünsün, sonra dünya kurulsun
        requestAnimationFrame(() => setTimeout(() => {
            try { World.create(); } catch (e) {
                console.error(e); document.querySelector('.loading-text').textContent = 'Bu cihaz 3D görüntüyü açamadı.'; return;
            }
            init(); World.start(GAME.settings.gfx);
            setupHoldControls(); setupMerchantHold(); setupNative();
            document.addEventListener('pointerdown', e => { if (!e.target.closest('#seed-pop, #seed-chip')) document.getElementById('seed-pop').classList.remove('open'); });
            if (store.off) setTimeout(() => toast('<b>Burada kayıt tutulamıyor</b>İlerlemen için oyunu tarayıcıda aç'), 5000);
            setTimeout(checkDaily, 3600); extrasTick(); setInterval(extrasTick, 500); checkFarmLevel(); setInterval(checkFarmLevel, 500); obstacleTick(); setInterval(obstacleTick, 500); setInterval(ambTick, 450);
            if (false) setTimeout(() => showModal('Haritada Engeller Var', '<p>Çiftliğin çevresinde taş, ağaç, kütük ve kalaslar var. Bunların üstüne arazi veya tesis kuramazsın.</p><p>Engele dokun, çiftçin kaldırsın. Yer açılır, XP kazanırsın ve bazen altın çıkar.</p>'), 3200);
            GAME.flags.tipsOb = true;

        }, 30));

