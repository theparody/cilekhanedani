"""Nunito'nun oyunda kullanılan kalınlıklarını ayrı dosyalara çıkarır."""
import sys
from fontTools.ttLib import TTFont
from fontTools.varLib import instancer
for k in [400, 500, 550, 600, 650, 700, 750, 800, 850, 900, 1000]:
    f = TTFont('3D/nunito.woff2'); g = instancer.instantiateVariableFont(f, {'wght': k}); g.flavor = None; g.save(f'app/src/main/assets/yazi/n{k}.ttf')
