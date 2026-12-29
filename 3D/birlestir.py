"""3D klasöründeki parçalardan dağıtım dosyaları üretir (Python 3, ek paket gerekmez).

python3 3D/birlestir.py        -> cikti/tek/index.html   tek dosya
                                  cikti/site/            InfinityFree için üç dosya (her biri 1 MB altında)
"""
import base64, pathlib, re
K = pathlib.Path(__file__).parent; C = K.parent / 'cikti'
oku = lambda n: (K / n).read_text(encoding='utf8')
b64 = lambda n: base64.b64encode((K / n).read_bytes()).decode()
JS = ['motor.js', 'dunya.js', 'oyun.js']; etiket = lambda n: f'<script charset="utf-8" src="{n}"></script>'

h = oku('index.html')
for n in ('kapak-yatay.webp', 'kapak-dik.webp'): h = h.replace(f'"{n}"', f'"data:image/webp;base64,{b64(n)}"')
h = h.replace('<link rel="stylesheet" href="stil.css">', '<style>' + oku('stil.css').replace('nunito.woff2', 'data:font/woff2;base64,' + b64('nunito.woff2')) + '</style>')
tek = h
for n in JS: tek = tek.replace(etiket(n), '<script>' + oku(n) + '</script>')
(C / 'tek').mkdir(parents=True, exist_ok=True); (C / 'tek/index.html').write_text(tek, encoding='utf8')

surum = re.search(r'v([0-9.]+) \(3D\)', h).group(1); S = C / 'site'; S.mkdir(parents=True, exist_ok=True)
site = h.replace(etiket('motor.js'), f'<script charset="utf-8" src="motor.js?v={surum}"></script>').replace(etiket('dunya.js'), '').replace(etiket('oyun.js'), f'<script charset="utf-8" src="oyun.js?v={surum}"></script>')
(S / 'index.html').write_text(site, encoding='utf8'); (S / 'motor.js').write_text(oku('motor.js'), encoding='utf8'); (S / 'oyun.js').write_text(oku('dunya.js') + '\n;\n' + oku('oyun.js'), encoding='utf8')
for f in sorted(S.iterdir()):
    b = f.stat().st_size; print(f.name, b // 1000, 'KB'); assert b < 1_000_000, f.name + ' 1 MB sınırını aştı'
print('sürüm', surum)
