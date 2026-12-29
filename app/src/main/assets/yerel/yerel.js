// Oyunun uygulamadaki köprüsü. Oyun kodundan önce çalışır; oyunun kendisi değişmez.
(() => {
    const yolla = (ad, veri = '', hemen = false) => { const x = new XMLHttpRequest(); x.open('POST', ad, !hemen); x.send(veri); };
    // ---- kayıt: asıl kopya uygulamanın dosyasında ----
    const L = window.localStorage, S = Storage.prototype, yaz = S.setItem, sil = S.removeItem;
    if (window.__KAYIT) { S.clear.call(L); for (const k in window.__KAYIT) yaz.call(L, k, window.__KAYIT[k]); } delete window.__KAYIT;
    let no = 0, sira = 0, giden = false; const hepsi = () => { const o = {}; for (let i = 0; i < L.length; i++) o[L.key(i)] = L.getItem(L.key(i)); return JSON.stringify(o); };
    const kaydet = () => { if (giden) { sira = 1; return; } giden = true; sira = 0; const x = new XMLHttpRequest(); x.open('POST', 'kayit?n=' + ++no); x.onloadend = () => { giden = false; if (x.status !== 200) setTimeout(kaydet, 2000); else if (sira) kaydet(); }; x.send(hepsi()); };
    const hemenKaydet = () => { try { yolla('kayit?n=' + ++no, hepsi(), true); } catch (_) {} };
    S.setItem = function (k, v) { yaz.call(this, k, v); if (this === L) kaydet(); };
    S.removeItem = function (k) { sil.call(this, k); if (this === L) hemenKaydet(); };
    document.addEventListener('visibilitychange', () => { if (document.hidden) setTimeout(hemenKaydet, 0); }); addEventListener('pagehide', hemenKaydet);
    // ---- titreşim ----
    Object.defineProperty(navigator, 'vibrate', { configurable: true, value: p => { const a = [].concat(p).filter(n => n >= 0); if (a.length) yolla('titre', a.join()); return true; } });
    // ---- geri tuşu: en üstteki pencereyi kapat ----
    const acik = id => { const e = document.getElementById(id); return !!e && e.classList.contains('open'); };
    function geri() {
        const M = document.querySelector('#custom-modal.open #modal-btns button:last-child'); if (M) return M.click();
        if (MK.on) return MK.cb ? yolla('cik') : mkDone(); if (CT.on) return CT.play ? catPlayEnd() : closeCat(); if (acik('fish')) return closeFish(); if (acik('bag')) return toggleBag(false); if (acik('seed-pop')) return toggleSeedPop();
        const d = document.querySelector('.header-dropdown.visible'); if (d) return d.classList.remove('visible'); if (World.placing) return World.cancelPlace(); if (document.body.classList.contains('sheet-open')) return World.closeSheet(); saveGame(); yolla('cik');
    }
    new EventSource('olay').onmessage = e => { if (e.data === 'geri') try { geri(); } catch (h) { yolla('hata', 'geri: ' + h.message); } };
    addEventListener('error', e => yolla('hata', `${e.message} ${e.filename || ''}:${e.lineno || 0}`)); addEventListener('unhandledrejection', e => yolla('hata', 'söz: ' + (e.reason && e.reason.message || e.reason)));
    // klavye ekranın yarısını kaplar: Enter kapatsın
    addEventListener('keydown', e => { if (e.key === 'Enter' && e.target.tagName === 'INPUT') e.target.blur(); });
    // uygulama zaten tam ekran
    addEventListener('DOMContentLoaded', () => { const s = document.createElement('style'); s.textContent = '.sr:has(#chk-full), #rotate { display: none !important; }'; document.head.append(s); const t = setInterval(() => { try { if (GAME.world && document.getElementById('splash-screen').style.display === 'none') { clearInterval(t); yolla('hazir', `${innerWidth}x${innerHeight} ${navigator.userAgent}`); } } catch (_) {} }, 400); });
})();
