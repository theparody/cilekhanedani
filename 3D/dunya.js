
/* ============================================================
   ÇİLEK HANEDANI 3D DÜNYASI (three.js)
   Oyun kuralları game bölümünde; burası yalnızca dünyayı çizer,
   yerleştirmeyi ve dokunmayı yönetir. Dışarıya açık olanlar en altta.
   ============================================================ */
const World = (() => {
  const T = THREE;
  const CELL = 2, N = 32, HALF = N * CELL / 2;      // 32x32 karelik yerleşim alanı
  const MAX_TILES = 100;
  const $ = id => document.getElementById(id);
  const clamp = (v, a, b) => Math.min(b, Math.max(a, v));
  const lerp = (a, b, t) => a + (b - a) * t;
  const smooth = (a, b, x) => { const t = clamp((x - a) / (b - a), 0, 1); return t * t * (3 - 2 * t); };
  let seed = 7; const rnd = () => { seed = (seed * 16807) % 2147483647; return (seed - 1) / 2147483646; };
  const rr = (a, b) => a + (b - a) * rnd();
  const roadZ = x => 14 + 2.6 * Math.sin(x * 0.055 + 0.4);

  let renderer, scene, camera, sun, M = {}, uT = { value: 0 }, noise2;

  // ---------- DOKULAR (kodla üretilir, dosya gerekmez) ----------
  function fbm(S, base, oct) {
    const out = new Float32Array(S * S); let amp = 1, tot = 0;
    for (let o = 0; o < oct; o++) {
      const P = base << o; if (P > S) break;
      const L = new Float32Array(P * P); for (let i = 0; i < L.length; i++) L[i] = rnd();
      for (let y = 0; y < S; y++) {
        const fy = y * P / S, y0 = fy | 0, ty = fy - y0, sy = ty * ty * (3 - 2 * ty), a = y0 * P, b = ((y0 + 1) % P) * P;
        for (let x = 0; x < S; x++) {
          const fx = x * P / S, x0 = fx | 0, tx = fx - x0, sx = tx * tx * (3 - 2 * tx), x1 = (x0 + 1) % P;
          const p = L[a + x0] + (L[a + x1] - L[a + x0]) * sx, q = L[b + x0] + (L[b + x1] - L[b + x0]) * sx;
          out[y * S + x] += (p + (q - p) * sy) * amp;
        }
      }
      tot += amp; amp *= 0.55;
    }
    for (let i = 0; i < out.length; i++) out[i] /= tot;
    return out;
  }
  function canvasTex(cv, srgb) {
    const t = new T.CanvasTexture(cv); t.wrapS = t.wrapT = T.RepeatWrapping; t.anisotropy = 8;
    if (srgb) t.colorSpace = T.SRGBColorSpace; return t;
  }
  // f(x,y,i) -> [r,g,b,yükseklik] (0..1); renk + normal haritası döner
  function makeTex(S, f, strength) {
    const mk = () => { const c = document.createElement('canvas'); c.width = c.height = S; return c; };
    const c1 = mk(), c2 = mk(), g1 = c1.getContext('2d'), g2 = c2.getContext('2d');
    const d1 = g1.createImageData(S, S), d2 = g2.createImageData(S, S), H = new Float32Array(S * S);
    for (let y = 0; y < S; y++) for (let x = 0; x < S; x++) {
      const i = y * S + x, v = f(x, y, i);
      d1.data[i * 4] = v[0] * 255; d1.data[i * 4 + 1] = v[1] * 255; d1.data[i * 4 + 2] = v[2] * 255; d1.data[i * 4 + 3] = 255; H[i] = v[3];
    }
    for (let y = 0; y < S; y++) for (let x = 0; x < S; x++) {
      const i = y * S + x, k = strength * S / 256;
      const dx = (H[y * S + (x + 1) % S] - H[y * S + (x + S - 1) % S]) * k, dy = (H[((y + 1) % S) * S + x] - H[((y + S - 1) % S) * S + x]) * k;
      const l = 1 / Math.hypot(dx, dy, 1);
      d2.data[i * 4] = (-dx * l * .5 + .5) * 255; d2.data[i * 4 + 1] = (dy * l * .5 + .5) * 255; d2.data[i * 4 + 2] = (l * .5 + .5) * 255; d2.data[i * 4 + 3] = 255;
    }
    g1.putImageData(d1, 0, 0); g2.putImageData(d2, 0, 0);
    return { map: canvasTex(c1, true), normalMap: canvasTex(c2, false) };
  }
  const gray = (v, h) => [v, v, v, h];

  // Rüzgâr: yükseğe çıktıkça sallanır. flat: iki yüz de aynı ışığı alır (yaprak/çimen)
  function windy(mat, amt, flat, extra) {
    mat.onBeforeCompile = s => {
      s.uniforms.uT = uT;
      s.vertexShader = 'uniform float uT;\n' + s.vertexShader.replace('#include <begin_vertex>', `#include <begin_vertex>
        #ifdef USE_INSTANCING
          vec3 wp = (instanceMatrix * vec4(0.,0.,0.,1.)).xyz;
        #else
          vec3 wp = vec3(0.);
        #endif
        float wk = max(position.y, 0.) * ${amt.toFixed(3)};
        transformed.x += sin(uT*1.6 + wp.x*.45 + wp.z*.3 + position.x*.8) * wk;
        transformed.z += cos(uT*1.3 + wp.z*.5 + position.z*.8) * wk * .7;
        ${extra || ''}`);
      if (flat) s.fragmentShader = s.fragmentShader.replace('#include <normal_fragment_begin>',
        T.ShaderChunk.normal_fragment_begin.replace('gl_FrontFacing ? 1.0 : - 1.0', '1.0'));
    };
    mat.customProgramCacheKey = () => 'w' + amt + flat + (extra || '');
    return mat;
  }

  function leafCanvas(S, draw) { const c = document.createElement('canvas'); c.width = c.height = S; draw(c.getContext('2d'), S); return c; }
  function drawLeaf(g, x, y, len, a, col, vein) {
    g.save(); g.translate(x, y); g.rotate(a); g.fillStyle = col; g.beginPath(); g.moveTo(0, 0);
    g.quadraticCurveTo(len * .45, -len * .42, len, 0); g.quadraticCurveTo(len * .45, len * .42, 0, 0); g.fill();
    g.strokeStyle = vein; g.lineWidth = Math.max(1, len * .03); g.beginPath(); g.moveTo(0, 0); g.lineTo(len * .92, 0); g.stroke(); g.restore();
  }

  function makeMaterials() {
    const S = 256;
    const n1 = fbm(S, 4, 6), n2 = fbm(S, 16, 4), n3 = fbm(S, 64, 2); noise2 = fbm(128, 4, 5);
    const std = (o, tint) => new T.MeshStandardMaterial(Object.assign({ vertexColors: tint !== false, roughness: .85 }, o));
    const nrm = (t, s) => { t.normalScale = new T.Vector2(s, s); return t; };

    const grass = makeTex(S, (x, y, i) => {
      const b = n3[i] * .55 + n2[i] * .45, k = .62 + b * .55, y1 = n1[i];
      return [clamp(k * (.33 + y1 * .15), 0, 1), clamp(k * (.485 + y1 * .1), 0, 1), clamp(k * .17, 0, 1), b];
    }, 5);
    M.ground = std(nrm({ ...grass, roughness: 1, envMapIntensity: .5 }, 1.0));
    const soil = makeTex(S, (x, y, i) => { const h = n2[i] * .6 + n3[i] * .4, k = .5 + h * .75; return [k * .92, k * .86, k * .8, h]; }, 9);
    M.soil = std(nrm({ ...soil, roughness: 1, envMapIntensity: .45 }, 1.3));
    const road = makeTex(S, (x, y, i) => {
      const u = x / S, rut = Math.exp(-(((u - .3) / .085) ** 2)) + Math.exp(-(((u - .7) / .085) ** 2)), peb = n3[i] > .74 ? .2 : 0;
      const k = .62 + n2[i] * .4 + peb - rut * .13; return [clamp(k * .86, 0, 1), clamp(k * .72, 0, 1), clamp(k * .53, 0, 1), n2[i] * .5 + n3[i] * .5 - rut * .55 + peb];
    }, 7);
    // yol kenarı çimene karışsın
    const am = leafCanvas(S, (g) => { const d = g.createImageData(S, S); for (let y = 0; y < S; y++) for (let x = 0; x < S; x++) { const i = y * S + x, e = Math.min(x, S - 1 - x) / S; const a = smooth(.02, .16, e + (n2[i] - .5) * .16) * 255; d.data[i * 4] = d.data[i * 4 + 1] = d.data[i * 4 + 2] = a; d.data[i * 4 + 3] = 255; } g.putImageData(d, 0, 0); });
    M.road = std(nrm({ ...road, alphaMap: canvasTex(am), transparent: true, depthWrite: false, roughness: 1, polygonOffset: true, polygonOffsetFactor: -2, polygonOffsetUnits: -2, envMapIntensity: .5 }, .55), false);

    M.plaster = std(nrm({ ...makeTex(S, (x, y, i) => gray(.88 + n1[i] * .14, n1[i] * .6 + n3[i] * .4), 3), roughness: .92 }, .6));
    M.brick = std(nrm({ ...makeTex(S, (x, y, i) => {
      const r = Math.floor(y / 32), xx = (x + (r % 2) * 32) % S, bx = xx % 64, by = y % 32, e = Math.min(bx, 63 - bx, by, 31 - by), m = smooth(1, 4, e), id = Math.sin((Math.floor(xx / 64) * 7 + r * 13) * 12.9) * .5 + .5;
      const v = (.72 + id * .22 + n3[i] * .14) * m + (1 - m) * .95; return [v, v * (m ? .97 : 1), v * (m ? .95 : 1), m * .8 + n3[i] * .25];
    }, 5), roughness: .9 }, 1));
    M.stone = std(nrm({ ...makeTex(S, (x, y, i) => {
      const r = Math.floor(y / 64), w = 128, xx = (x + (r % 2) * 64 + r * 32) % S, bx = xx % w, by = y % 64, e = Math.min(bx, w - 1 - bx, by, 63 - by) + (n2[i] - .5) * 8, m = smooth(1, 8, e), id = Math.sin((Math.floor(xx / w) * 5 + r * 11) * 7.7) * .5 + .5;
      return gray((.66 + id * .16 + n1[i] * .2) * m + (1 - m) * .5, m + n2[i] * .5);
    }, 6), roughness: .95 }, 1));
    M.rock = std(nrm({ ...makeTex(S, (x, y, i) => { const v = .72 + n1[i] * .3 + (n3[i] - .5) * .16; return [v, v * .985, v * .95, n2[i] * .6 + n3[i] * .5]; }, 6), roughness: .95 }, .9));
    M.wood = std(nrm({ ...makeTex(S, (x, y, i) => {
      const p = Math.floor(y / 42.67), by = y % 42.67, e = Math.min(by, 42.67 - by), m = smooth(0, 2.4, e), g = n2[(y * S + ((x >> 3) + p * 37) % S) % (S * S)], id = Math.sin(p * 4.3 + 1) * .5 + .5;
      return gray((.68 + g * .32 + id * .1) * (.45 + .55 * m), m * .9 + g * .5);
    }, 4), roughness: .8 }, .9));
    M.roof = std(nrm({ ...makeTex(S, (x, y, i) => gray(.8 + n2[i] * .25, n3[i]), 2), roughness: .72 }, .6));
    M.paint = std({ roughness: .42 });
    M.matte = std({ roughness: .85 });
    M.skin = std({ roughness: .6 });
    M.metal = std({ roughness: .3, metalness: .85 });
    M.gold = std({ roughness: .22, metalness: 1 });
    M.glass = std({ roughness: .06, metalness: .1, envMapIntensity: 1.6 });
    M.clear = std({ roughness: .05, transparent: true, opacity: .32, depthWrite: false, envMapIntensity: 1.8 });
    M.cloth = std({ roughness: .95, side: T.DoubleSide });
    M.clear2 = std({ roughness: .08, transparent: true, opacity: .2, depthWrite: false, side: T.DoubleSide, envMapIntensity: 1.4 });
    M.pool = new T.MeshBasicMaterial({ map: canvasTex(leafCanvas(128, (g, s) => { const r = g.createRadialGradient(s / 2, s / 2, 2, s / 2, s / 2, s / 2); r.addColorStop(0, 'rgba(255,205,120,1)'); r.addColorStop(.4, 'rgba(255,180,90,.42)'); r.addColorStop(1, 'rgba(255,170,80,0)'); g.fillStyle = r; g.fillRect(0, 0, s, s); }), true), transparent: true, opacity: 0, depthWrite: false, blending: T.AdditiveBlending });
    M.water = std({ roughness: .08, metalness: .15, envMapIntensity: 1.7 });
    M.lamp = std({ emissive: 0xffc36a, emissiveIntensity: .9, roughness: .5 });

    // Çilek: çekirdekli yüzey
    const seeds = []; for (let r = 0; r < 9; r++) for (let c = 0; c < 10; c++) seeds.push([(c + (r % 2) * .5) / 10 * 128, (r + .5) / 9 * 128]);
    const berryMat = (A, o) => std(nrm({ ...makeTex(128, (x, y) => {
      let d = 99; for (const s of seeds) { let dx = Math.abs(x - s[0]); dx = Math.min(dx, 128 - dx); const e = Math.hypot(dx, (y - s[1]) * .7); if (e < d) d = e; }
      const t = y / 128, sd = d < 1.7; const w = smooth(.88, 1, t);
      return sd ? [.98, .8, .36, .75] : [A[0] + w * .1, A[1] + w * .5, A[2] + w * .35, smooth(1.5, 5, d)];
    }, 4), roughness: .28, envMapIntensity: 1.2, ...o }, .8));
    M.berry = berryMat([.86, .05, .07]); M.b_dag = berryMat([.52, .02, .1]); M.b_beyaz = berryMat([.97, .87, .83]); M.b_altin = berryMat([1, .7, .1], { metalness: .55, roughness: .22 }); M.b_yaban = berryMat([.72, .03, .2]); M.b_inci = berryMat([1, .42, .62], { roughness: .2 }); M.b_ayaz = berryMat([.45, .78, .98], { roughness: .18 }); M.b_mercan = berryMat([1, .33, .2]); M.b_bal = berryMat([.93, .5, .05], { roughness: .2 }); M.b_gece = berryMat([.24, .08, .5], { roughness: .2 }); M.b_hanedan = berryMat([.85, .02, .3], { metalness: .6, roughness: .18 });

    // Çilek yaprağı (damarlı, dişli kenar)
    const lf = leafCanvas(128, (g, s) => {
      g.fillStyle = '#3f8a2c'; g.beginPath(); const P = 26;
      for (let k = 0; k <= P * 2; k++) { const t = k / (P * 2), side = t < .5 ? 1 : -1, u = t < .5 ? t * 2 : 2 - t * 2; const w = Math.sin(Math.PI * Math.pow(u, .72)) * .46 * s * (k % 2 ? 1 : .9); g.lineTo(s / 2 + side * w, s * (1 - u) * .98 + 1); }
      g.fill(); g.globalCompositeOperation = 'source-atop';
      const gr = g.createLinearGradient(0, 0, 0, s); gr.addColorStop(0, 'rgba(150,205,80,.55)'); gr.addColorStop(1, 'rgba(20,70,20,.45)'); g.fillStyle = gr; g.fillRect(0, 0, s, s);
      g.strokeStyle = 'rgba(190,225,130,.75)'; g.lineWidth = 2.4; g.beginPath(); g.moveTo(s / 2, s); g.lineTo(s / 2, 4); g.stroke(); g.lineWidth = 1.3;
      for (let k = 1; k < 8; k++) { const y = s - k * s / 8.4; for (const d of [-1, 1]) { g.beginPath(); g.moveTo(s / 2, y); g.quadraticCurveTo(s / 2 + d * s * .2, y - 8, s / 2 + d * s * .42, y - 24); g.stroke(); } }
    });
    M.leaf = windy(std({ map: canvasTex(lf, true), alphaTest: .4, side: T.DoubleSide, roughness: .6 }), .05, true);
    // Ağaç yaprak kümesi
    const cluster = (cols, vein, n) => canvasTex(leafCanvas(256, (g, s) => {
      for (let k = 0; k < n; k++) { const a = rnd() * 6.28, r = Math.sqrt(rnd()) * s * .3; drawLeaf(g, s / 2 + Math.cos(a) * r, s / 2 + Math.sin(a) * r, rr(34, 52), a + rr(-.9, .9), cols[(rnd() * cols.length) | 0], vein); }
    }), true);
    M.foliage = windy(std({ map: cluster(['#4c8a2e', '#5d9c37', '#3d7526', '#6fae42', '#548f30'], 'rgba(30,70,20,.35)', 60), alphaTest: .38, side: T.DoubleSide, roughness: .8, envMapIntensity: .6 }), .012, true);
    M.blossom = windy(std({ map: canvasTex(leafCanvas(256, (g, s) => {
      for (let k = 0; k < 46; k++) { const a = rnd() * 6.28, r = Math.sqrt(rnd()) * s * .38, x = s / 2 + Math.cos(a) * r, y = s / 2 + Math.sin(a) * r, z = rr(8, 14); const c = ['#ffc4dc', '#ffd9e8', '#f79fc4', '#fff0f6'][(rnd() * 4) | 0];
        if (k % 6 === 0) drawLeaf(g, x, y, 34, a, '#6aa03c', 'rgba(30,70,20,.3)');
        for (let p = 0; p < 5; p++) { g.fillStyle = c; g.beginPath(); g.arc(x + Math.cos(p * 1.257) * z * .62, y + Math.sin(p * 1.257) * z * .62, z * .55, 0, 7); g.fill(); } g.fillStyle = '#e0568c'; g.beginPath(); g.arc(x, y, z * .25, 0, 7); g.fill(); }
    }), true), alphaTest: .38, side: T.DoubleSide, roughness: .85, envMapIntensity: .7 }), .012, true);
    M.bark = std(nrm({ ...makeTex(S, (x, y, i) => { const g = n2[(((y >> 2) * S) + x) % (S * S)]; return gray(.55 + g * .5, g); }, 8), roughness: 1 }, 1.2));
    M.blade = windy(std({ side: T.DoubleSide, roughness: .9, envMapIntensity: .5 }), .16, true);
    M.blade2 = windy(std({ side: T.DoubleSide, roughness: .9 }), .1, true);
    M.weed = windy(std({ side: T.DoubleSide, roughness: .85 }), .07, true);
    M.snake = windy(std({ roughness: .45 }), 0, false, 'transformed.x += sin(position.z*5.0 - uT*5.0) * .09;');
  }

  // ---------- MEVSİM GÖRÜNÜMÜ: kar üst yüzeyleri örter, yaprak ve çimen renk değiştirir ----------
  const V3 = (a, b, c) => ({ value: new T.Vector3(a, b, c) }), SEA = { snow: { value: 0 }, grass: { c: V3(1, 1, 1), m: { value: 0 } }, leafy: { c: V3(1, 1, 1), m: { value: 0 } }, bloom: { c: V3(1, 1, 1), m: { value: 0 } } };
  function seasonal(mat, amt, grp) {
    const old = mat.onBeforeCompile, ok = mat.customProgramCacheKey.bind(mat), hasOwn = Object.prototype.hasOwnProperty.call(mat, 'customProgramCacheKey');
    mat.onBeforeCompile = sh => {
      if (hasOwn) old.call(mat, sh); sh.uniforms.uSnow = SEA.snow; if (grp) { sh.uniforms.uSea = SEA[grp].c; sh.uniforms.uMix = SEA[grp].m; }
      sh.fragmentShader = 'uniform float uSnow;' + (grp ? 'uniform vec3 uSea; uniform float uMix;' : '') + '\n' + sh.fragmentShader.replace('#include <normal_fragment_maps>', `#include <normal_fragment_maps>
        ${grp ? `float lm = dot(diffuseColor.rgb, vec3(.3,.6,.1)); vec3 sc = uSea; ${grp === 'leafy' ? 'sc *= mix(vec3(1.,1.55,1.),vec3(1.05,.62,1.),fract(vColor.r*5.+vColor.g*3.));' : ''} diffuseColor.rgb = mix(diffuseColor.rgb, lm*sc, uMix);` : ''}
        float up = inverseTransformDirection(normal, viewMatrix).y; diffuseColor.rgb = mix(diffuseColor.rgb, vec3(1.3,1.33,1.38), uSnow*${amt.toFixed(2)}*smoothstep(.25,.75,up));`);
    };
    mat.customProgramCacheKey = () => (hasOwn ? ok() : '') + 's' + amt + (grp || '');
  }
  function makeSeasonal() { for (const [m, a, g] of [['ground', .9, 'grass'], ['blade', .7, 'grass'], ['foliage', .55, 'leafy'], ['blossom', .85, 'bloom'], ['road', .22], ['soil', .14], ['roof', .95], ['stone', .35], ['rock', .55], ['wood', .55], ['bark', .5], ['brick', .6], ['plaster', .6], ['cloth', .18], ['weed', .3]]) seasonal(M[m], a, g); }

  // ---------- PARÇA BİRLEŞTİRİCİ: aynı malzemeli parçalar tek çizimde ----------
  function boxUV(g, s) {
    const p = g.attributes.position, n = g.attributes.normal, uv = new Float32Array(p.count * 2);
    for (let i = 0; i < p.count; i++) {
      const ax = Math.abs(n.getX(i)), ay = Math.abs(n.getY(i)), az = Math.abs(n.getZ(i));
      let u, v; if (ay > ax && ay > az) { u = p.getX(i); v = p.getZ(i); } else if (ax > az) { u = p.getZ(i); v = p.getY(i); } else { u = p.getX(i); v = p.getY(i); }
      uv[i * 2] = u * s; uv[i * 2 + 1] = v * s;
    }
    g.setAttribute('uv', new T.BufferAttribute(uv, 2)); return g;
  }
  const G = {
    box: (w, h, d, r = .04, s = .5) => boxUV(new T.RoundedBoxGeometry(w, h, d, 1, Math.min(r, w * .45, h * .45, d * .45)), s),
    cyl: (a, b, h, n = 24) => new T.CylinderGeometry(a, b, h, n),
    sph: (r, n = 24) => new T.SphereGeometry(r, n, Math.round(n * .7)),
    cap: (r, l, n = 12) => new T.CapsuleGeometry(r, l, 6, n),
    tor: (R, r, n = 32, arc = Math.PI * 2) => new T.TorusGeometry(R, r, 10, n, arc),
    lathe: (pts, n = 32) => new T.LatheGeometry(new T.SplineCurve(pts.map(p => new T.Vector2(p[0], p[1]))).getPoints(pts.length * (n > 24 ? 4 : 2)), n),
    lathe0: (pts, n = 32) => new T.LatheGeometry(pts.map(p => new T.Vector2(p[0], p[1])), n),
    tube: (pts, r, seg = 24, n = 8) => new T.TubeGeometry(new T.CatmullRomCurve3(pts.map(p => new T.Vector3(...p))), seg, r, n),
    blob: (r, k, n = 20) => { const g = new T.SphereGeometry(r, n, n), p = g.attributes.position; for (let i = 0; i < p.count; i++) { const x = p.getX(i), y = p.getY(i), z = p.getZ(i), f = 1 + k * (Math.sin(x * 5 / r + 1) * Math.cos(y * 4 / r) + Math.sin(z * 6 / r + y * 3 / r) * .6); p.setXYZ(i, x * f, y * f, z * f); } g.computeVertexNormals(); return g; },
    // gerçek kiremit dalgası
    tiles: (w, len) => {
      const nx = Math.round(w / .3), ny = Math.max(3, Math.round(len / .42)), sx = nx * 6, sy = ny * 3, g = new T.PlaneGeometry(1, 1, sx, sy), p = g.attributes.position;
      for (let j = 0; j <= sy; j++) for (let i = 0; i <= sx; i++) {
        const u = i / sx, row = Math.min(ny - 1, Math.floor((j - .01) / 3)), f = clamp(j / 3 - row, 0, 1), ph = u * nx * Math.PI;
        const v = j === 0 ? 0 : (row + (j % 3 === 1 ? .04 : j % 3 === 2 ? .5 : 1)) / ny;
        p.setXYZ(j * (sx + 1) + i, (u - .5) * w, .03 + Math.abs(Math.sin(ph)) * .085 + (j % 3 === 1 ? 0 : f * .07), v * len);
      }
      const ix = g.index; for (let i = 0; i < ix.count; i += 3) { const a = ix.getX(i); ix.setX(i, ix.getX(i + 2)); ix.setX(i + 2, a); }
      const pa = g.attributes.uv; for (let i = 0; i < p.count; i++) pa.setXY(i, p.getX(i) * .5, p.getZ(i) * .5);
      g.computeVertexNormals(); const nn = g.attributes.normal; if (nn.getY(10) < 0) { for (let i = 0; i < ix.count; i += 3) { const a = ix.getX(i); ix.setX(i, ix.getX(i + 2)); ix.setX(i + 2, a); } g.computeVertexNormals(); }
      return g;
    }
  };
  const _c = new T.Color();
  function paintGeo(g, col) {
    if (g.attributes.color) return g;
    _c.set(col === undefined ? 0xffffff : col); const n = g.attributes.position.count, a = new Float32Array(n * 3);
    for (let i = 0; i < n; i++) { a[i * 3] = _c.r; a[i * 3 + 1] = _c.g; a[i * 3 + 2] = _c.b; }
    g.setAttribute('color', new T.BufferAttribute(a, 3)); return g;
  }
  function fixGeo(g) {
    if (!g.index) { const n = g.attributes.position.count, a = new Uint32Array(n); for (let i = 0; i < n; i++) a[i] = i; g.setIndex(new T.BufferAttribute(a, 1)); }
    if (!g.attributes.uv) g.setAttribute('uv', new T.BufferAttribute(new Float32Array(g.attributes.position.count * 2), 2));
    for (const k in g.attributes) if (!['position', 'normal', 'uv', 'color'].includes(k)) g.deleteAttribute(k);
    g.clearGroups && g.clearGroups(); return g;
  }
  class Kit {
    constructor() { this.parts = new Map(); this.m = new T.Matrix4(); }
    add(geo, mat, col, x = 0, y = 0, z = 0, rx = 0, ry = 0, rz = 0, sx = 1, sy = sx, sz = sx) {
      fixGeo(geo); paintGeo(geo, tintOf(col));
      const m = new T.Matrix4().compose(new T.Vector3(x, y, z), new T.Quaternion().setFromEuler(new T.Euler(rx, ry, rz, 'YXZ')), new T.Vector3(sx, sy, sz));
      geo.applyMatrix4(m.premultiply(this.m)); if (!this.parts.has(mat)) this.parts.set(mat, []); this.parts.get(mat).push(geo); return this;
    }
    at(x, y, z, ry, fn) { const old = this.m; this.m = old.clone().multiply(new T.Matrix4().makeRotationY(ry).setPosition(x, y, z)); fn(this); this.m = old; return this; }
    geo(mat) { return T.mergeGeometries(this.parts.get(mat)); }
    build(shadow = true) {
      const g = new T.Group();
      for (const [mat, list] of this.parts) { const me = new T.Mesh(T.mergeGeometries(list), mat); me.castShadow = shadow && mat !== M.clear && mat !== M.clear2 && mat !== M.pool; me.receiveShadow = true; if (mat === M.pool) me.renderOrder = 2; g.add(me); }
      return g;
    }
  }
  const mergeVC = list => T.mergeGeometries(list.map(fixGeo));

  // ---------- ORTAK PARÇALAR ----------
  const berryPts = [[.001, -1], [.22, -.93], [.5, -.62], [.74, -.15], [.82, .25], [.7, .58], [.38, .74], [.001, .76]];
  const berryGeo = (n = 28) => n > 16 ? G.lathe(berryPts, n) : G.lathe0(berryPts, n);
  function bigBerry(k, x, y, z, s, rz = 0) {
    k.add(berryGeo(32), M.berry, 0xffffff, x, y, z, 0, 0, rz, s);
    for (let i = 0; i < 7; i++) { const a = i / 7 * 6.283; k.add(leafBlade(.62, .2, .5), M.leafPaint, 0x4c9a2f, x - Math.sin(rz) * .74 * s, y + Math.cos(rz) * .74 * s, z, 0, a, rz * 0, s); }
    k.add(G.tube([[0, 0, 0], [.03, .2, 0], [.14, .38, 0]], .06, 8), M.matte, 0x5f9a3a, x - Math.sin(rz) * .74 * s, y + Math.cos(rz) * .74 * s, z, 0, 0, rz, s);
  }
  // z yönünde uzanan kıvrık yaprak
  function leafBlade(len, wid, droop, segL = 5, segW = 2, lift = .12) {
    const g = new T.PlaneGeometry(1, 1, segW, segL), p = g.attributes.position, uv = g.attributes.uv, full = droop < 0;
    for (let i = 0; i < p.count; i++) {
      const u = 1 - (p.getY(i) + .5), v = p.getX(i) * 2, uu = 1 - u;
      const w = full ? wid : Math.sin(Math.PI * Math.pow(clamp(uu, .02, .98), .75)) * wid, d = Math.abs(droop);
      p.setXYZ(i, v * w, lift * Math.sin(uu * 2.2) - d * uu * uu * len + Math.abs(v) * .16 * w, uu * len); uv.setXY(i, v * .5 + .5, uu);
    }
    g.computeVertexNormals(); return g;
  }
  function gable(k, w, d, y, rise, col, wallMat, wallCol, over = .35) {
    const a = Math.atan2(rise, d / 2), len = Math.hypot(rise, d / 2) + over, W = w + over * 1.6;
    for (const s of [0, Math.PI]) k.at(0, y + rise + .1, 0, s, k => {
      k.add(G.tiles(W, len), M.roof, col, 0, 0, 0, a); k.add(G.box(W - .06, .1, len, .03), M.wood, 0x8a5a36, 0, -Math.sin(a) * len / 2 - .02, Math.cos(a) * len / 2, a);
      for (const e of [-1, 1]) k.add(G.box(.12, .2, len + .02, .03), M.paint, 0xf3e8d6, e * W / 2, -Math.sin(a) * len / 2, Math.cos(a) * len / 2, a);
    });
    k.add(G.cap(.11, W, 10), M.roof, col, 0, y + rise + .16, 0, 0, 0, Math.PI / 2);
    const sh = new T.Shape(); sh.moveTo(-d / 2, 0); sh.lineTo(d / 2, 0); sh.lineTo(0, rise); sh.closePath();
    const eg = new T.ExtrudeGeometry(sh, { depth: w - .1, bevelEnabled: false }); eg.computeVertexNormals(); boxUV(eg, .5);
    k.add(eg, wallMat, wallCol, -(w - .1) / 2, y, 0, 0, Math.PI / 2, 0);
  }
  function win(k, x, y, z, ry, w, h, o = {}) {
    k.at(x, y, z, ry, k => {
      const f = o.frame || 0xfff8ec;
      k.add(G.box(w, h, .06, .01), M.glass, 0x2b4a5c, 0, 0, .01);
      k.add(G.box(w * .9, h * .4, .03, .01), M.lamp, 0xffd9a0, 0, -h * .24, .028);
      for (const s of [-1, 1]) { k.add(G.box(.09, h + .16, .14), M.paint, f, s * w / 2, 0, .04); k.add(G.box(w + .2, .09, .14), M.paint, f, 0, s * h / 2, .04); }
      k.add(G.box(.05, h, .1), M.paint, f, 0, 0, .04); k.add(G.box(w, .05, .1), M.paint, f, 0, h * .08, .04);
      k.add(G.box(w + .34, .08, .26), M.stone, 0xe8dfd0, 0, -h / 2 - .07, .1);
      if (o.shut) for (const s of [-1, 1]) for (let i = 0; i < 6; i++) k.add(G.box(w * .42, h / 6.4, .05, .015), M.paint, o.shut, s * (w / 2 + w * .25), -h / 2 + (i + .5) * h / 6, .05, .3);
      if (o.flowers) { k.add(G.box(w + .1, .18, .24), M.wood, 0x9a6638, 0, -h / 2 - .02, .22); for (let i = 0; i < 9; i++) { k.add(G.sph(.075, 10), M.matte, [0xe8433f, 0xffffff, 0xff8fb5, 0xffc93c][i % 4], (i / 8 - .5) * w, -h / 2 + rr(.1, .2), .22 + rr(-.07, .09)); k.add(G.sph(.07, 8), M.matte, 0x4e8a34, (i / 8 - .5) * w + .04, -h / 2 + .08, .24); } }
    });
  }
  function door(k, x, z, ry, w, h, col, y = 0) {
    k.at(x, y, z, ry, k => {
      k.add(G.box(w, h, .1), M.wood, col, 0, h / 2, .03); for (const s of [-1, 1]) k.add(G.box(.13, h + .13, .2), M.paint, 0xf0e4d0, s * (w / 2 + .05), h / 2, .04);
      k.add(G.box(w + .36, .14, .24), M.paint, 0xf0e4d0, 0, h + .06, .05); k.add(G.sph(.05, 12), M.gold, 0xffd070, w * .34, h * .48, .12);
      k.add(G.box(w * .5, h * .26, .04, .02), M.glass, 0x35566a, 0, h * .74, .08); k.add(G.box(w + .5, .12, .6), M.stone, 0xcfc4b2, 0, .06, .34);
    });
  }
  function awning(k, x, y, z, ry, w, d, c1, c2, drop = .5) {
    const n = Math.round(w / .34), nx = n * 4, nz = 7, g = new T.PlaneGeometry(1, 1, nx, nz).toNonIndexed(), p = g.attributes.position, col = new Float32Array(p.count * 3), A = new T.Color(tintOf(c1)), B = new T.Color(c2);
    for (let t = 0; t < p.count; t += 3) { const cx = (p.getX(t) + p.getX(t + 1) + p.getX(t + 2)) / 3 + .5, c = Math.floor(cx * n) % 2 ? A : B; for (let q = 0; q < 3; q++) { col[(t + q) * 3] = c.r; col[(t + q) * 3 + 1] = c.g; col[(t + q) * 3 + 2] = c.b; } }
    for (let i = 0; i < p.count; i++) {
      const u = p.getX(i) + .5, v = .5 - p.getY(i), s = Math.min(1, v / .84), e = v > .84 ? (v - .84) / .16 : 0;
      p.setXYZ(i, (u - .5) * w, -drop * Math.pow(s, 1.25) - e * (.1 + .14 * Math.abs(Math.sin(u * n * Math.PI))), s * d);
    }
    g.deleteAttribute('normal'); const gi = T.mergeVertices(g, 1e-4); gi.computeVertexNormals(); const gg = gi.toNonIndexed(); gg.setAttribute('color', new T.BufferAttribute(col, 3));
    k.at(x, y, z, ry, k => k.add(gg, M.cloth, 0));
  }
  function barrel(k, x, y, z, s = 1, col = 0x9a6234) { k.add(G.lathe([[.24, 0], [.31, .2], [.33, .36], [.31, .54], [.24, .72]], 20), M.wood, col, x, y, z, 0, 0, 0, s); k.add(G.cyl(.24, .24, .03, 20), M.wood, 0x7a4a26, x, y + .69 * s, z, 0, 0, 0, s); for (const h of [.14, .56]) k.add(G.tor(.31, .02, 24), M.metal, 0x6d6d70, x, y + h * s, z, Math.PI / 2, 0, 0, s); }
  function crate(k, x, y, z, ry, fill, s = 1) {
    k.at(x, y, z, ry, k => {
      for (const h of [.09, .23, .37]) { for (const e of [-1, 1]) { k.add(G.box(.8 * s, .11 * s, .04, .012), M.wood, 0xc99a5e, 0, h * s, e * .27 * s); k.add(G.box(.04, .11 * s, .54 * s, .012), M.wood, 0xbd8d52, e * .4 * s, h * s, 0); } }
      k.add(G.box(.8 * s, .04, .54 * s, .01), M.wood, 0xa87a45, 0, .03, 0);
      if (fill) for (let i = 0; i < 15; i++) { const px = ((i % 5) / 4 - .5) * .6 * s, pz = (Math.floor(i / 5) / 2 - .5) * .36 * s, py = (.36 + rnd() * .08) * s;
        if (fill === 'berry') k.add(berryGeo(9), M.berry, 0xffffff, px, py, pz, rr(-1, 1), rr(0, 6), rr(-1, 1), .1 * s); else k.add(G.sph(.085 * s, 12), M.paint, fill, px, py, pz); }
    });
  }
  function pot(k, x, z, s, cols) { k.add(G.lathe([[.001, 0], [.2, 0], [.27, .3], [.32, .36], [.27, .36]], 20), M.roof, 0xc9683f, x, 0, z, 0, 0, 0, s); for (let i = 0; i < 16; i++) { const a = rnd() * 6.3, r = rnd() * .3; k.add(G.sph(rr(.07, .12), 9), M.matte, i % 3 ? 0x4f8c37 : cols[i % cols.length], x + Math.cos(a) * r * s, (.42 + rnd() * .25) * s, z + Math.sin(a) * r * s, 0, 0, 0, s); } }
  function jar(k, x, y, z, s, col = 0xc2185b, lid = 0xffca28) {
    k.add(G.lathe0([[.001, 0], [.42, 0], [.5, .07], [.52, .2], [.52, .8], [.46, .95], [.38, 1.02], [.38, 1.08]], 32), M.glass, col, x, y, z, 0, 0, 0, s);
    k.add(G.lathe0([[.42, 1.06], [.45, 1.08], [.45, 1.26], [.4, 1.31], [.001, 1.33]], 32), M.metal, lid, x, y, z, 0, 0, 0, s);
    const lb = new T.CylinderGeometry(.535, .535, .44, 24, 1, true, -.9, 1.8); k.add(lb, M.cloth, 0xfff4e2, x, y + .5 * s, z, 0, 0, 0, s); bigBerry(k, x, y + .5 * s, z + .53 * s, .17 * s);
  }
  function chimney(k, x, y, z, h) { k.add(G.box(.55, h, .55, .03), M.brick, 0xb5563a, x, y + h / 2, z); k.add(G.box(.72, .16, .72, .04), M.stone, 0xd8cdbb, x, y + h, z); k.add(G.cyl(.16, .2, .3, 16), M.roof, 0xa9552f, x, y + h + .2, z); }
  function plinth(k, w, d, col = 0xb9ad98) { k.add(G.box(w, .36, d, .05), M.stone, col, 0, .12, 0); }
  function yard(k, w, d, col = 0xc9b99c) { k.add(G.box(w, .12, d, .06), M.stone, col, 0, .0, 0); }
  function lampPost(k, x, z) { k.add(new T.CircleGeometry(3, 32).rotateX(-Math.PI / 2), M.pool, 0xffffff, x, .13, z); k.add(G.lathe([[.001, 0], [.13, 0], [.12, .14], [.05, .24], [.04, 1.2], [.045, 2.1]], 14), M.paint, 0x2f5a46, x, 0, z); k.add(G.sph(.17, 18), M.lamp, 0xffe2ac, x, 2.24, z); k.add(G.lathe([[.24, 0], [.12, .14], [.001, .2]], 20), M.paint, 0x2f5a46, x, 2.32, z); }
  function signBoard(k, x, y, z, w, h, col) { k.add(G.box(w, h, .12, .08), M.wood, col, x, y, z); k.add(G.box(w - .16, h - .16, .06, .05), M.paint, 0xfff3dc, x, y, z + .05); }

  // ---------- TESİSLER ----------  (her biri 3x3 kare = 6x6 birim)
  const FACT = {
    jam_factory(k) {
      yard(k, 5.7, 5.7); plinth(k, 4.7, 3.5, 0xa89c88);
      k.at(0, 0, -.7, 0, k => {
        k.add(G.box(4.4, 2.5, 3.1, .05), M.brick, 0xc4573c, 0, 1.5, 0); for (const x of [-2.15, 2.15]) k.add(G.box(.32, 2.5, 3.24, .04), M.stone, 0xe2d5bf, x, 1.5, 0);
        k.add(G.box(4.7, .2, 3.4, .06), M.stone, 0xe9dcc6, 0, 2.8, 0); gable(k, 4.5, 3.3, 2.85, 1.25, 0x8f3b2c, M.brick, 0xc4573c);
        win(k, -1.2, 1.65, 1.56, 0, .95, 1.1, { flowers: 1 }); win(k, 1.35, 1.65, 1.56, 0, .95, 1.1, { flowers: 1 }); door(k, .08, 1.55, 0, .95, 1.75, 0x8a2f3c, .2);
        for (const s of [-1, 1]) win(k, s * 2.33, 1.65, 0, s * Math.PI / 2, 1, 1);
        chimney(k, -1.4, 2.9, -.7, 2.1);
      });
      jar(k, 1.75, .06, 1.75, 1.05); jar(k, .85, .06, 2.15, .55, 0xb01445, 0xffffff); awning(k, .08, 2.45, .92, 0, 1.6, .8, 0xd32f45, 0xfff6ea, .35);
      crate(k, -1.9, .06, 1.75, .3, 'berry'); crate(k, -1.2, .06, 2.2, -.2, 'berry'); barrel(k, -2.35, .06, 1, .9);
      return { smoke: [-1.4, 5.5, -1.4], fill: 0xc2185b };
    },
    milk_factory(k) {
      yard(k, 5.7, 5.7, 0xd0c3aa); 
      k.at(-.55, 0, -.6, 0, k => {
        plinth(k, 3.9, 3.5); k.add(G.box(3.6, 2.3, 3.2, .05), M.stone, 0xe7dac2, 0, 1.4, 0); gable(k, 3.7, 3.4, 2.55, 1.5, 0x4f7f9c, M.stone, 0xe7dac2);
        const arch = x => { k.add(G.tor(.42, .09, 20, Math.PI), M.stone, 0xffffff, x, 1.75, 1.64); win(k, x, 1.42, 1.6, 0, .74, .85, { frame: 0x3f6e8c }); };
        arch(-1.05); arch(1.05); door(k, 0, 1.62, 0, .85, 1.7, 0x3f6e8c, .2); k.add(G.tor(.5, .1, 24, Math.PI), M.stone, 0xffffff, 0, 2.02, 1.66);
        win(k, 0, 3.05, 1.72, 0, .5, .5, { frame: 0x3f6e8c }); win(k, -1.86, 1.5, 0, -Math.PI / 2, .9, .9, { shut: 0x3f6e8c });
      });
      // süt silosu
      k.add(G.lathe0([[.001, 0], [.95, 0], [.95, 3.3], [.93, 3.45], [.8, 3.8], [.5, 4.08], [.001, 4.18]], 40), M.metal, 0xe9eef2, 1.9, .05, -1.3); for (const y of [.5, 1.3, 2.1, 2.9]) k.add(G.tor(.96, .035, 40), M.metal, 0xb9c4cc, 1.9, y, -1.3, Math.PI / 2);
      k.add(G.cyl(.965, .965, .7, 40), M.paint, 0xf48fb1, 1.9, 1.7, -1.3); k.add(G.tube([[1.9, 3.9, -1.3], [1.2, 4.3, -1.2], [.4, 3.7, -1], [.2, 3.2, -.9]], .09, 24), M.metal, 0xc7d0d6);
      // dev milkshake
      k.at(1.75, .06, 1.45, 0, k => { k.add(G.lathe0([[.001, 0], [.36, 0], [.4, .06], [.52, 1.15], [.55, 1.2]], 32), M.glass, 0xf58fb4); k.add(G.lathe([[.55, 1.18], [.6, 1.32], [.44, 1.5], [.3, 1.62], [.1, 1.82], [.001, 1.86]], 32), M.matte, 0xffffff); k.add(G.cyl(.05, .05, 1.1, 12), M.paint, 0xe53935, .26, 1.8, 0, 0, 0, -.3); bigBerry(k, -.12, 1.98, .1, .2, .2); });
      for (const [x, z, s] of [[-2, 1.8, 1], [-1.45, 2.15, .85], [-2.35, 2.35, .8]]) { k.add(G.lathe0([[.001, 0], [.25, 0], [.27, .05], [.27, .5], [.15, .68], [.15, .78], [.21, .8], [.21, .88], [.001, .9]], 24), M.metal, 0xd9dfe3, x, .06, z, 0, 0, 0, s); }
      pot(k, .3, 2.3, .8, [0xffffff, 0xf48fb1]);
      return { smoke: [1.9, 4.4, -1.3], fill: 0xf48fb1 };
    },
    juice_bar(k) {
      yard(k, 5.7, 5.7, 0xd6b98e);
      k.at(-.5, 0, -.8, 0, k => {
        plinth(k, 4.2, 3.1, 0xb08a5a); k.add(G.box(3.9, 2.3, 2.8, .06), M.wood, 0xf2a44b, 0, 1.4, 0); for (const x of [-1.9, 1.9]) for (const z of [-1.35, 1.35]) k.add(G.cyl(.12, .12, 2.5, 16), M.paint, 0xfff0d6, x, 1.45, z);
        k.add(G.box(4.4, .22, 3.3, .08), M.wood, 0xfff0d6, 0, 2.65, 0); k.add(G.box(4, .5, 2.9, .1), M.wood, 0xdd5b3a, 0, 2.98, 0);
        k.add(G.box(2.3, 1.05, .1, .02), M.glass, 0x243c44, -.45, 1.75, 1.4); k.add(G.box(2.6, .12, .6, .04), M.wood, 0xfff0d6, -.45, 1.18, 1.6); door(k, 1.35, 1.42, 0, .8, 1.7, 0xd5472f, .2);
        for (let i = 0; i < 4; i++) { k.add(G.lathe0([[.001, 0], [.09, 0], [.13, .3]], 16), M.glass, [0xe53935, 0xff8a3c, 0xf06292, 0xffc23c][i], -1.3 + i * .5, 1.25, 1.65); k.add(G.cyl(.012, .012, .36, 6), M.paint, 0xffffff, -1.26 + i * .5, 1.5, 1.65, 0, 0, -.2); }
      });
      awning(k, -.95, 2.55, .65, 0, 2.9, 1.15, 0xe5432f, 0xfff6ea, .45);
      // dev bardak (çatıda) ve pres kazanı
      k.at(-.6, 3.2, -.8, 0, k => { k.add(G.lathe0([[.001, 0], [.5, 0], [.55, .08], [.72, 1.45]], 36), M.glass, 0xef3b39); k.add(G.lathe0([[.735, 1.45], [.76, 1.75], [.72, 1.78]], 36), M.clear, 0xffffff); k.add(G.cyl(.71, .71, .04, 32), M.glass, 0xff6a5e, 0, 1.44, 0); k.add(G.tube([[.1, 1.2, 0], [.35, 2.2, 0], [.45, 2.45, 0], [.95, 2.6, 0]], .07, 20), M.paint, 0xffffff); bigBerry(k, -.62, 1.85, .15, .32, .5); });
      k.at(1.95, 0, -.7, 0, k => { for (let i = 0; i < 3; i++) k.add(G.cyl(.05, .05, .7, 10), M.metal, 0x8c8c8c, Math.cos(i * 2.1) * .5, .35, Math.sin(i * 2.1) * .5); k.add(G.lathe([[.001, .5], [.5, .6], [.7, 1], [.7, 1.8], [.5, 2.2], [.001, 2.3]], 32), M.metal, 0xd98a4e); k.add(G.tor(.7, .04), M.gold, 0xffc87a, 0, 1.4, 0, Math.PI / 2); k.add(G.tube([[0, .6, .3], [0, .4, .7], [0, .3, .95]], .06, 12), M.metal, 0xb0b6ba); k.add(G.tube([[0, 2.25, 0], [-.1, 2.8, 0], [-.9, 2.9, 0]], .07, 16), M.metal, 0xb0b6ba); });
      crate(k, 1.7, .06, 1.6, -.3, 'berry'); crate(k, 1.75, .5, 1.62, .1, 'berry', .9); barrel(k, .75, .06, 2.1, .85); barrel(k, -2.3, .06, 1.9, .9);
      return { smoke: [1.95, 2.9, -.7], fill: 0xef5350 };
    },
    bakery(k) {
      yard(k, 5.7, 5.7);
      k.at(-.3, 0, -.7, 0, k => {
        plinth(k, 4.5, 3.4); k.add(G.box(4.2, 2.3, 3.1, .06), M.plaster, 0xfbe6bf, 0, 1.4, 0);
        for (const x of [-2.05, -.72, .72, 2.05]) k.add(G.box(.16, 2.3, .12, .03), M.wood, 0x7a4a2a, x, 1.4, 1.55); for (const y of [.35, 2.5]) k.add(G.box(4.3, .17, .13, .03), M.wood, 0x7a4a2a, 0, y, 1.55);
        gable(k, 4.3, 3.3, 2.55, 1.75, 0xcb6a3a, M.plaster, 0xfbe6bf);
        win(k, -1.38, 1.55, 1.56, 0, .85, .95, { flowers: 1 }); win(k, 1.38, 1.55, 1.56, 0, .85, .95, { flowers: 1 }); door(k, 0, 1.55, 0, .9, 1.7, 0x9a5a2c, .2); win(k, 2.12, 1.5, 0, Math.PI / 2, 1, .95, { shut: 0x6d8f4a });
      });
      awning(k, -.3, 2.4, .85, 0, 4.2, .75, 0xe9a23b, 0xfff6ea, .3);
      // taş fırın
      k.at(1.95, 0, 1.45, -.35, k => { k.add(G.box(1.4, .75, 1.3, .06), M.stone, 0xc9bda8, 0, .38, 0); k.add(new T.SphereGeometry(.72, 32, 16, 0, 6.3, 0, Math.PI / 2), M.plaster, 0xe2b98d, 0, .74, 0, 0, 0, 0, 1, 1.05, .95); k.add(G.tor(.3, .09, 20, Math.PI), M.brick, 0xb5563a, 0, .78, .6); k.add(G.cyl(.27, .27, .1, 20), M.lamp, 0xff7a2a, 0, .84, .62, Math.PI / 2); k.add(G.cyl(.12, .15, .7, 16), M.brick, 0xb5563a, -.1, 1.6, -.2); });
      const pie = (x, y, z, s) => { k.add(G.lathe0([[.001, 0], [.38, 0], [.5, .2], [.54, .22], [.5, .27], [.44, .24]], 30), M.matte, 0xd59a4e, x, y, z, 0, 0, 0, s); k.add(G.lathe([[.45, .22], [.3, .3], [.001, .33]], 30), M.glass, 0xc62035, x, y, z, 0, 0, 0, s); for (let i = -2; i <= 2; i++) { const L = Math.sqrt(.2 - (i * .15) ** 2) * 2; k.add(G.box(L, .05, .07, .02), M.matte, 0xe8b468, x, y + .33 * s, z + i * .15 * s, 0, 0, 0, s); k.add(G.box(.07, .05, L, .02), M.matte, 0xe8b468, x + i * .15 * s, y + .35 * s, z, 0, 0, 0, s); } };
      k.add(G.box(1.7, .1, .7, .03), M.wood, 0xb98048, -1.7, .85, 1.75); for (const x of [-2.4, -1]) k.add(G.box(.1, .85, .6, .02), M.wood, 0x8a5a30, x, .42, 1.75); pie(-2.15, .9, 1.75, .7); pie(-1.4, .9, 1.78, .8);
      k.add(G.box(1.9, .5, 1, .05), M.wood, 0x8a5a30, -.1, 4.25, -.7); pie(-.1, 4.48, -.7, 1.75);
      chimney(k, -1.6, 3, -1.4, 2); return { smoke: [1.85, 2.1, 1.3], fill: 0xd59a4e };
    },
    icecream_shop(k) {
      yard(k, 5.7, 5.7, 0xe7d6d0);
      k.at(0, 0, -.8, 0, k => {
        plinth(k, 4.6, 3.2, 0xf3e6df); k.add(G.box(4.3, 2.4, 2.9, .25), M.plaster, 0xbfe9e0, 0, 1.45, 0); k.add(G.box(4.6, .24, 3.2, .1), M.paint, 0xffffff, 0, 2.72, 0); k.add(G.box(4.2, .55, 2.8, .2), M.paint, 0xf8a9c4, 0, 3.05, 0);
        for (const x of [-1.25, 1.25]) { k.add(G.box(1.35, 1.2, .1, .05), M.glass, 0x2f5560, x, 1.6, 1.45); for (const s of [-1, 1]) k.add(G.box(.1, 1.4, .16), M.paint, 0xffffff, x + s * .7, 1.6, 1.46); for (const s of [-1, 1]) k.add(G.box(1.5, .1, .16), M.paint, 0xffffff, x, 1.6 + s * .65, 1.46); }
        door(k, 0, 1.45, 0, .8, 1.8, 0xf27ba6, .2); win(k, 2.16, 1.6, 0, Math.PI / 2, 1, 1, { frame: 0xffffff }); win(k, -2.16, 1.6, 0, -Math.PI / 2, 1, 1, { frame: 0xffffff });
      });
      awning(k, 0, 2.65, .68, 0, 4.3, .95, 0xf27ba6, 0xffffff, .38);
      k.at(0, 3.3, -.8, 0, k => { // dev külah
        k.add(G.lathe0([[.001, 0], [.08, .02], [.72, 1.75], [.78, 1.8], [.74, 1.86], [.001, 1.86]], 36), M.matte, 0xd99a52); for (let i = 0; i < 9; i++) for (const s of [-1, 1]) { const pts = []; for (let j = 0; j <= 8; j++) { const t = j / 8, a = i * .698 + s * t * 1.1, r = .1 + t * .63; pts.push([Math.cos(a) * r, .06 + t * 1.68, Math.sin(a) * r]); } k.add(G.tube(pts, .025, 12, 5), M.matte, 0xb87734); }
        k.add(G.blob(.72, .025, 32), M.matte, 0xf8b4cc, -.32, 2.15, .1); k.add(G.blob(.72, .025, 32), M.matte, 0xfff3dc, .36, 2.18, -.05); k.add(G.blob(.7, .025, 32), M.matte, 0xe0607f, .02, 2.95, .05); bigBerry(k, .05, 3.95, .05, .34, -.15);
        for (let i = 0; i < 40; i++) { const a = rnd() * 6.28, b = rr(.2, 1.3); k.add(G.cap(.022, .09, 6), M.paint, [0xffd54f, 0x4fc3f7, 0xffffff, 0x81c784][i % 4], .02 + Math.sin(b) * Math.cos(a) * .71, 2.95 + Math.cos(b) * .71, .05 + Math.sin(b) * Math.sin(a) * .71, rnd() * 3, rnd() * 3); }
      });
      for (const x of [-1.7, 1.7]) { k.add(G.cyl(.5, .5, .06, 28), M.paint, 0xffffff, x, .8, 1.9); k.add(G.cyl(.05, .05, .8, 12), M.metal, 0xb9c4cc, x, .4, 1.9); for (const s of [-1, 1]) { k.add(G.cyl(.2, .2, .07, 20), M.paint, 0xf27ba6, x + s * .72, .5, 1.95); k.add(G.cyl(.03, .1, .5, 10), M.metal, 0xb9c4cc, x + s * .72, .25, 1.95); } k.add(G.lathe0([[.001, 0], [.1, .02], [.05, .12], [.15, .25]], 16), M.clear, 0xffffff, x, .83, 1.9); k.add(G.sph(.12, 14), M.matte, 0xf8b4cc, x, 1.12, 1.9); }
      pot(k, 0, 2.4, .75, [0xffffff, 0x8fd3f4]); return { smoke: [1.8, 3.6, -1.6], fill: 0xf8b4cc };
    },
    candy_factory(k) {
      yard(k, 5.7, 5.7, 0xdccde6);
      k.at(-.2, 0, -.8, 0, k => {
        plinth(k, 4.6, 3.3, 0xe9ddf0); k.add(G.box(4.3, 2.7, 3, .12), M.plaster, 0xd9b8ee, 0, 1.6, 0); for (let i = 0; i < 9; i++) k.add(G.box(.24, 2.72, .06, .03), M.paint, 0xfff4fb, -2 + i * .5, 1.6, 1.5);
        for (let i = 0; i < 16; i++) k.add(G.sph(.17, 16), M.paint, [0xf06292, 0xffd54f, 0x4fc3f7, 0x81c784][i % 4], -2.2 + i * .293, 2.5, 1.62);
        gable(k, 4.4, 3.1, 2.95, 1.3, 0xe85f93, M.plaster, 0xd9b8ee);
        win(k, -1.25, 1.75, 1.54, 0, .95, 1.1, { frame: 0xf06292 }); win(k, 1.25, 1.75, 1.54, 0, .95, 1.1, { frame: 0xf06292 }); door(k, 0, 1.55, 0, .95, 1.8, 0x8e4cb8, .2);
      });
      const swirl = (x, z, h, r, a, b) => { k.add(G.cyl(.05, .05, h, 12), M.paint, 0xffffff, x, h / 2, z); k.add(G.sph(r, 32), M.glass, a, x, h + r * .85, z, 0, 0, 0, 1, 1, .3); for (const f of [1, -1]) { const p = []; for (let i = 0; i <= 40; i++) { const t = i / 40, q = t * 15, rad = r * .93 * t; p.push([Math.cos(q) * rad * f, Math.sin(q) * rad, Math.sqrt(Math.max(0, 1 - (rad / r) ** 2)) * r * .3 * f]); } k.add(G.tube(p, .045, 90, 6), M.paint, b, x, h + r * .85, z); } };
      swirl(2.15, 1.5, 1.5, .62, 0xf06292, 0xffffff); swirl(-2.3, 1.4, 1.2, .5, 0x4fc3f7, 0xffffff); swirl(1.45, 2.2, .85, .36, 0xffd54f, 0xff7043);
      const cane = (x, z, f) => { const c = []; for (let i = 0; i <= 14; i++) c.push(i < 9 ? [0, i * .2, 0] : [f * (.28 - .28 * Math.cos((i - 8) / 6 * Math.PI)), 1.6 + .28 * Math.sin((i - 8) / 6 * Math.PI), 0]); const g = new T.TubeGeometry(new T.CatmullRomCurve3(c.map(p => new T.Vector3(...p))), 60, .1, 12).toNonIndexed(), uv = g.attributes.uv, n = uv.count, col = new Float32Array(n * 3), A = C(0xe53950), B = C(0xffffff); for (let i = 0; i < n; i += 3) { const u = (uv.getX(i) + uv.getX(i + 1) + uv.getX(i + 2)) / 3, v = (uv.getY(i) + uv.getY(i + 1) + uv.getY(i + 2)) / 3, q = ((u * 7 + v) % 1) < .5 ? A : B; for (let j = 0; j < 3; j++) col.set([q.r, q.g, q.b], (i + j) * 3); } g.setAttribute('color', new T.BufferAttribute(col, 3)); k.add(g, M.paint, 0, x, 0, z); };
      cane(-1.05, 1.25, 1); cane(.75, 1.25, -1);
      k.add(G.cyl(.42, .5, 2.3, 28), M.paint, 0xfff4fb, 1.4, 4.2, -1.5); for (const y of [3.6, 4.2, 4.8]) k.add(G.cyl(.475, .485, .26, 28), M.paint, 0xf06292, 1.4, y, -1.5);
      for (let i = 0; i < 5; i++) { const x = -1.8 + i * .55, c = [0xf06292, 0xffd54f, 0x4fc3f7, 0x81c784, 0xab47bc][i]; k.add(G.sph(.17, 18), M.glass, c, x, .22, 2.4); for (const s of [-1, 1]) k.add(new T.ConeGeometry(.13, .2, 14), M.paint, c, x + s * .24, .22, 2.4, 0, 0, s * Math.PI / 2); }
      return { smoke: [1.4, 5.5, -1.5], fill: 0xab47bc };
    }
  };
  const C = h => new T.Color(h);

  // ---------- KASABA YAPILARI ----------
  const TOWN = {
    market(k) {
      yard(k, 9.8, 5.7, 0xd4c5a9);
      const stall = (x, c, goods) => k.at(x, 0, -1.1, 0, k => {
        for (const a of [-1.2, 1.2]) for (const b of [-.8, .8]) k.add(G.cyl(.06, .07, b > 0 ? 2.2 : 2.65, 12), M.wood, 0x9a6638, a, b > 0 ? 1.1 : 1.32, b);
        k.add(G.box(2.6, .1, 1.1, .03), M.wood, 0xc08a50, 0, .95, .5); k.add(G.box(2.5, .85, .06, .02), M.wood, 0xa87240, 0, .5, 1); awning(k, 0, 2.72, -1, 0, 2.8, 2.35, c, 0xfff6ea, .62);
        k.add(G.box(2.5, 1.7, .06, .02), M.wood, 0xb98048, 0, 1.2, -.85); goods(k);
      });
      stall(-3.2, 0xd9363e, k => { for (const x of [-.8, 0, .8]) crate(k, x, 1, .5, 0, 'berry', .85); });
      stall(0, 0x3f8f4a, k => { for (let i = 0; i < 5; i++) jar(k, -1 + i * .5, 1, .35, .34, [0xc2185b, 0xd3543a, 0x9c1650][i % 3]); for (let i = 0; i < 4; i++) k.add(G.lathe0([[.001, 0], [.1, 0], [.1, .28], [.04, .4], [.04, .5]], 16), M.glass, 0xf5a3bf, -.75 + i * .5, 1, .8); });
      stall(3.2, 0xe59a2f, k => { for (let i = 0; i < 4; i++) { k.add(G.lathe0([[.001, 0], [.2, 0], [.28, .12], [.24, .15], [.001, .2]], 22), M.matte, 0xd59a4e, -.9 + i * .6, 1, .4); k.add(G.sph(.12, 14), M.paint, [0xf06292, 0x4fc3f7, 0xffd54f, 0xab47bc][i], -.7 + i * .45, 1.1, .82); } });
      // flamalar
      for (const x of [-4.7, 4.7]) { k.add(G.cyl(.05, .07, 3.6, 12), M.wood, 0x8a5a30, x, 1.8, 1.9); k.add(G.sph(.1, 14), M.gold, 0xffd070, x, 3.65, 1.9); }
      const pts = []; for (let i = 0; i <= 14; i++) { const t = i / 14; pts.push([-4.7 + t * 9.4, 3.5 - Math.sin(t * Math.PI) * .75, 1.9]); } k.add(G.tube(pts, .015, 60, 5), M.matte, 0xffffff);
      for (let i = 0; i < 22; i++) { const t = (i + .5) / 22, s = new T.Shape(); s.moveTo(-.16, 0); s.lineTo(.16, 0); s.lineTo(0, -.36); s.closePath(); k.add(new T.ShapeGeometry(s), M.cloth, [0xe53950, 0xffffff, 0xf4b63c, 0x4aa05a][i % 4], -4.7 + t * 9.4, 3.48 - Math.sin(t * Math.PI) * .75, 1.9); }
      // sipariş panosu
      k.at(4.1, 0, 1.75, -.45, k => { for (const s of [-1, 1]) k.add(G.box(.1, 1.9, .1, .02), M.wood, 0x7a4a26, s * .62, .95, 0); k.add(G.box(1.4, 1, .08, .03), M.wood, 0xb98048, 0, 1.4, 0); for (let i = 0; i < 5; i++) k.add(G.box(.32, .36, .01, .004), M.matte, 0xfffaf0, -.42 + (i % 3) * .42, 1.63 - Math.floor(i / 3) * .44, .05, 0, 0, rr(-.1, .1)); });
      barrel(k, -4.5, .06, .4); pot(k, -4.4, 2.3, .8, [0xffffff, 0xe53950]); lampPost(k, -1.6, 2.5); lampPost(k, 1.6, 2.5);
    },
    house(k) {
      k.at(0, 0, -.3, 0, k => {
        plinth(k, 5.6, 3.9); k.add(G.box(5.2, 2.6, 3.5, .06), M.plaster, 0xfff4e0, 0, 1.55, 0); gable(k, 5.3, 3.7, 2.85, 2, 0xb94a34, M.plaster, 0xfff4e0, .45);
        win(k, -1.6, 1.7, 1.76, 0, 1, 1.1, { shut: 0x4a8f5a, flowers: 1 }); win(k, 1.6, 1.7, 1.76, 0, 1, 1.1, { shut: 0x4a8f5a, flowers: 1 }); door(k, 0, 1.75, 0, 1, 1.9, 0x4a8f5a, .3);
        win(k, 2.61, 1.7, 0, Math.PI / 2, 1, 1.1, { shut: 0x4a8f5a }); win(k, 2.66, 3.6, 0, Math.PI / 2, .7, .8); win(k, -2.61, 1.7, 0, -Math.PI / 2, 1, 1.1, { shut: 0x4a8f5a }); chimney(k, 1.5, 3.4, -.8, 2.1);
        // veranda
        k.add(G.box(3, .16, 1.3, .04), M.wood, 0xb98048, 0, .26, 2.35); for (const x of [-1.4, 1.4]) k.add(G.cyl(.08, .08, 2.2, 14), M.paint, 0xffffff, x, 1.4, 2.85); k.at(0, 2.75, 1.75, 0, k => { k.add(G.tiles(3.4, 1.5), M.roof, 0xb94a34, 0, .05, 0, .25); k.add(G.box(3.4, .08, 1.5, .02), M.wood, 0x8a5a36, 0, -.17, .72, .25); });
      });
      k.at(-3, 0, 2.2, 0, k => { k.add(G.box(.09, 1, .09, .02), M.wood, 0x8a5a30, 0, .5, 0); k.add(G.cap(.18, .34, 14), M.paint, 0xd9363e, 0, 1.12, 0, Math.PI / 2); });
      pot(k, -1.9, 2.4, .9, [0xe53950, 0xffc93c]); pot(k, 1.9, 2.4, .9, [0xffffff, 0xff8fb5]); 
    },
    tree(k) {
      k.add(G.lathe0([[1.9, 0], [1.9, .3], [1.86, .34], [1.66, .34], [1.62, .2]], 48), M.plaster, 0xdccfb8, 0, 0, 0); { const sg = new T.CircleGeometry(1.66, 40).rotateX(-Math.PI / 2); boxUV(sg, .55); k.add(sg, M.soil, 0x6b4426, 0, .25, 0); }
      const br = treeBranches(k, M.bark, 0x8a6248, 1.35); foliage(k, M.blossom, 0xffffff, br, 1.45, 430, 1.35);
      for (let i = 0; i < 44; i++) { const a = i * 2.4, r = .62 + .95 * Math.sqrt(i / 44), x = Math.cos(a) * r, z = Math.sin(a) * r, h = rr(.16, .3), c = [0xffc93c, 0xffffff, 0xff7fae, 0xb98cff][i % 4];
        k.add(G.cyl(.01, .012, h, 5), M.cloth, 0x5c9a3c, x, .25 + h / 2, z); for (let q = 0; q < 4; q++) k.add(leafBlade(.2, .04, .1, 3, 2, .08), M.cloth, 0x4e8a34, x, .26, z, -.4, q * 1.6 + i);
        for (let q = 0; q < 6; q++) k.add(leafBlade(.1, .035, .15, 2, 2, .02), M.cloth, c, x, .25 + h, z, 0, q * 1.047); k.add(G.sph(.028, 7), M.cloth, 0xffd54f, x, .265 + h, z); }
    }
  };
  function treeBranches(k, mat, col, s) {
    k.add(G.lathe0([[.42, -.2], [.3, .25], [.22, .9], [.19, 1.7], [.13, 2.3]], 14), mat, col, 0, 0, 0, 0, 0, 0, s); const tips = [[0, 3.1, 0, 1.05]];
    for (let i = 0; i < 6; i++) { const a = i * 1.05 + rr(-.2, .2), r = rr(.95, 1.35), h = rr(2.2, 3.1), y0 = rr(1.1, 1.9); k.add(G.tube([[0, y0, 0], [Math.cos(a) * r * .5, y0 + (h - y0) * .4, Math.sin(a) * r * .5], [Math.cos(a) * r, h, Math.sin(a) * r]], .07, 8, 7), mat, col, 0, 0, 0, 0, 0, 0, s); tips.push([Math.cos(a) * r, h, Math.sin(a) * r, rr(.72, .95)]); }
    return tips.map(t => t.map(v => v * s));
  }
  function foliage(k, mat, col, tips, size, n, spread = 1) {
    const cy = tips.reduce((a, t) => a + t[1], 0) / tips.length, dir = new T.Vector3();
    for (let i = 0; i < n; i++) {
      const t = tips[i % tips.length], u = rnd() * 2 - 1, a = rnd() * 6.283, q = Math.sqrt(1 - u * u), r = t[3] * spread * .82 * Math.cbrt(rr(.45, 1));
      const x = t[0] + q * Math.cos(a) * r, y = t[1] + u * r * .85, z = t[2] + q * Math.sin(a) * r, g = new T.PlaneGeometry(size * rr(.55, .8), size * rr(.55, .8));
      g.rotateX(rr(-1.2, 1.2)); g.rotateY(rnd() * 6.28);
      dir.set(x, (y - cy) * 1.1 + .7, z).normalize(); const N0 = g.attributes.normal; for (let j = 0; j < 4; j++) N0.setXYZ(j, dir.x, dir.y, dir.z);
      const sh = lerp(.62, 1.1, clamp((y - cy) / 2 + .5, 0, 1)) * rr(.9, 1.08); const c = new T.Color(col).multiplyScalar(sh); k.add(g, mat, c, x, y, z);
    }
  }

  // ---------- ENGELLER (taş, kaya, ağaç, kütük, kalas, çalı) ----------
  function rockGeo(r, flat = .8, n = 30) { // düzlemlerle yontulmuş, kenarları yumuşak kaya
    const P = []; for (let i = 0; i < 13; i++) { const u = rnd() * 2 - 1, a = rnd() * 6.283, q = Math.sqrt(1 - u * u); P.push([q * Math.cos(a), u, q * Math.sin(a), rr(.7, .92)]); }
    const g = new T.SphereGeometry(1, n, Math.round(n * .7)), p = g.attributes.position;
    for (let i = 0; i < p.count; i++) { const x = p.getX(i), y = p.getY(i), z = p.getZ(i); let d = 1; for (const q of P) { const c = x * q[0] + y * q[1] + z * q[2]; if (c > .05) { const e = q[3] / c; if (e < d + .12) d = Math.min(d, e) - .02 * smooth(.12, 0, Math.abs(d - e)); } } d *= 1 + .025 * Math.sin(x * 9 + 1) * Math.cos(z * 8 + y * 7); p.setXYZ(i, x * d * r, y * d * r * flat, z * d * r); }
    g.computeVertexNormals(); return boxUV(g, .6);
  }
  function log(k, x, y, z, r, L, ry = 0) { k.at(x, y, z, ry, k => { k.add(G.cyl(r, r * 1.04, L, 22), M.bark, 0x8d6544, 0, 0, 0, 0, 0, Math.PI / 2); for (const e of [-1, 1]) { k.add(G.cyl(r * .93, r * .93, .02, 22), M.matte, 0xdcb27a, e * (L / 2 + .006), 0, 0, 0, 0, Math.PI / 2); for (const q of [.35, .65]) k.add(G.tor(r * q, .008, 20), M.matte, 0xb5854e, e * (L / 2 + .016), 0, 0, 0, Math.PI / 2); } }); }
  function mushroom(k, x, z, s) { k.add(G.lathe([[.001, 0], [.05, 0], [.035, .1], [.04, .16]], 14), M.matte, 0xfff3df, x, 0, z, 0, 0, 0, s); k.add(G.lathe([[.001, .12], [.13, .13], [.11, .2], [.001, .25]], 18), M.paint, 0xd8372c, x, 0, z, 0, 0, 0, s); for (let i = 0; i < 5; i++) k.add(G.sph(.017, 7), M.matte, 0xffffff, x + Math.cos(i * 1.3) * .075 * s, .215 * s, z + Math.sin(i * 1.3) * .075 * s); }
  const OBM = {
    cali(k) { foliage(k, M.foliage, 0xffffff, [[0, .42, 0, .55], [.42, .32, .12, .42], [-.38, .34, .18, .44], [.02, .36, -.38, .44]], .8, 80, 1); for (let i = 0; i < 9; i++) { const a = i * 2.4; k.add(G.sph(.05, 9), M.paint, 0xc92f55, Math.cos(a) * .62, .3 + (i % 3) * .22, Math.sin(a) * .62); } },
    tas(k) { k.add(rockGeo(.55), M.rock, 0xb3aca2, -.12, .26, -.08); k.add(rockGeo(.32), M.rock, 0xa29b92, .48, .14, .3); k.add(rockGeo(.2, .8, 20), M.rock, 0xbdb6ab, .02, .1, .62); for (let i = 0; i < 5; i++) k.add(leafBlade(.34, .025, .2, 3, 2, .02), M.cloth, 0x5f9332, -.5, 0, .4, -1.1, i * 1.2); },
    kutuk(k) { k.add(G.lathe0([[.62, -.05], [.5, .06], [.42, .2], [.4, .55]], 26), M.bark, 0x8d6544); k.add(G.cyl(.39, .39, .03, 26), M.matte, 0xdcb27a, 0, .55, 0); for (const q of [.12, .22, .31]) k.add(G.tor(q, .01, 26), M.matte, 0xb5854e, 0, .567, 0, Math.PI / 2); for (let i = 0; i < 5; i++) { const a = i * 1.257 + .4; k.add(G.tube([[Math.cos(a) * .36, .16, Math.sin(a) * .36], [Math.cos(a) * .62, .06, Math.sin(a) * .62], [Math.cos(a + .2) * .85, -.05, Math.sin(a + .2) * .85]], .085, 8, 8), M.bark, 0x8d6544); } mushroom(k, .55, .5, 1.25); mushroom(k, .72, .28, .85); },
    kalas(k) { log(k, 0, .27, -.34, .27, 3.1); log(k, .1, .27, .24, .27, 3); log(k, -.05, .72, -.05, .26, 2.9); k.add(G.box(2.9, .09, .3, .02), M.wood, 0xd9a566, .1, .1, .68, 0, .06); k.add(G.box(2.6, .09, .3, .02), M.wood, 0xc99455, -.1, .19, .7, 0, -.05); for (const x of [-.9, .9]) k.add(G.tor(.62, .025, 28), M.matte, 0xcbb48a, x, .43, -.05, 0, Math.PI / 2, 0, 1, .86, 1); },
    agac(k) { const br = treeBranches(k, M.bark, 0x7d5a3e, 1.3); foliage(k, M.foliage, 0xffffff, br, 1.55, 260, 1.2); for (let i = 0; i < 6; i++) { const a = i * 1.05; k.add(G.tube([[Math.cos(a) * .3, .22, Math.sin(a) * .3], [Math.cos(a) * .65, .05, Math.sin(a) * .65], [Math.cos(a) * .95, -.08, Math.sin(a) * .95]], .09, 8, 8), M.bark, 0x7d5a3e); } },
    hazine(k) { k.add(G.blob(.72, .04, 26), M.soil, 0x7a4e2c, 0, .02, 0, 0, 0, 0, 1, .3, 1); for (const s of [-1, 1]) k.add(G.box(1.15, .07, .24, .03), M.wood, 0xd9363e, 0, .25, 0, 0, s * Math.PI / 4); k.add(G.cyl(.035, .035, 1.1, 10), M.wood, 0xc08a50, .55, .62, -.4, .18, 0, -.22); k.add(G.box(.26, .34, .04, .03), M.metal, 0xb4bec6, .44, .12, -.3, .18, 0, -.22); k.add(G.cyl(.02, .02, .22, 8), M.wood, 0xc08a50, .67, 1.16, -.5, 0, 0, Math.PI / 2 - .22); },
    kaya(k) { k.add(rockGeo(1.25, .95, 44), M.rock, 0xa8a198, -.15, .62, -.2); k.add(rockGeo(.8, .85, 34), M.rock, 0x989188, .95, .34, .55); k.add(rockGeo(.55, .8), M.rock, 0xb3aca2, -.95, .22, .95); k.add(rockGeo(.3, .8, 20), M.rock, 0xbdb6ab, .1, .12, 1.3); for (let i = 0; i < 9; i++) k.add(G.sph(rr(.08, .17), 12), M.matte, 0x75854f, -.15 + rr(-.6, .6), 1.62 + rr(-.1, .02), -.2 + rr(-.5, .5), 0, 0, 0, 1.3, .35, 1.3); for (let i = 0; i < 7; i++) k.add(leafBlade(.45, .03, .2, 3, 2, .02), M.cloth, 0x5f9332, 1.3, 0, -.5, -1.1, i * .9); }
  };
  const obI = {}, isOb = v => typeof v === 'string' && v.slice(0, 3) === 'ob:'; const OBMAX = 30;
  function makeObstacles() { for (const t in OBM) { const k = new Kit(); OBM[t](k); obI[t] = [...k.parts.keys()].map(m => inst(k.geo(m), m, OBMAX, true)); } }
  const obSize = o => { const q = OBSTACLES_DB[o.t].size; return o.r % 2 ? [q[1], q[0]] : q; }, obCenter = o => center(o.cx, o.cz, ...obSize(o)), obFind = id => GAME.obstacles.find(o => 'ob:' + o.id === id);
  // Engelleri çiz: sökülen taş ufalır, ağaç sonunda devrilir
  function drawObs(now) {
    const n = {}; for (const t in obI) n[t] = 0;
    for (const o of GAME.obstacles) {
      if (n[o.t] === undefined || n[o.t] >= OBMAX || (fin && obCenter(o)[1] > roadZ(0))) continue; const [x, z] = obCenter(o), v = .92 + (o.id % 5) * .04; let s = v, rx = 0, rz = 0, dy = 0;
      if (o.hp !== undefined) { const p = clamp(1 - o.hp / obNeed(o), 0, 1), q = performance.now() - (o.hitT || -1e4), sh = q < 320 ? Math.sin(q * .045) * (1 - q / 320) * .07 : 0; rz = sh + (o.t === 'agac' ? p * p * .3 : 0); if (o.t !== 'agac') s *= 1 - p * .42; } // vuruş titremesi
      const i = n[o.t]++; for (const m of obI[o.t]) setM(m, i, x, dy, z, o.r * Math.PI / 2 + (o.t === 'kalas' ? 0 : (o.id * 1.7) % 6.28), s, s, rx, rz);
    }
    for (const t in obI) for (const m of obI[t]) { m.count = n[t]; m.visible = n[t] > 0; m.instanceMatrix.needsUpdate = true; }
  }
  function addOb(t, free, pred) { // boş bir yere yeni engel; free: başlangıçta çiftliğin çevresi açık kalır
    const q = OBSTACLES_DB[t].size, r = Math.random() < .5 ? 0 : 1, [w, d] = r ? [q[1], q[0]] : q; for (let i = 0; i < 90; i++) { const cx = area[0] + Math.floor(Math.random() * (area[2] - area[0] - w + 1)), cz = area[1] + Math.floor(Math.random() * (area[3] - area[1] - d + 1)); if (free && Math.abs(cx - 15) < 4 && Math.abs(cz - 14) < 4) continue; if (!isFree(cx, cz, w, d) || (pred && !pred(cx, cz))) continue; const o = { id: GAME.obsId = (GAME.obsId || 0) + 1, t, cx, cz, r }; GAME.obstacles.push(o); mark('ob:' + o.id, cx, cz, w, d); return o; } return null;
  }
  function loadObs() { const L = GAME.obstacles; GAME.obstacles = []; if (!Array.isArray(L)) { let n = 0; for (let x = area[0]; x < area[2]; x++) for (let z = area[1]; z < area[3]; z++) if (!blocked.has(key(x, z))) n++; for (let i = obCount(n); i > 0; i--) addOb(pickOb(), true); return; } for (const o of L) { if (!OBSTACLES_DB[o.t]) continue; const [w, d] = obSize(o); if (isFree(o.cx, o.cz, w, d)) { GAME.obstacles.push(o); mark('ob:' + o.id, o.cx, o.cz, w, d); } } }
  function removeOb(o) { const [x, z] = obCenter(o), rock = o.t === 'tas' || o.t === 'kaya' || o.t === 'hazine'; unmark('ob:' + o.id); GAME.obstacles.splice(GAME.obstacles.indexOf(o), 1); const c = rock ? [0xb3aca2, 0x8f8880, 0xcfc9c0] : [0x8d6544, 0xdcb27a, 0x6fae42]; burst(x, z, c, 26, .7); if (obSel === o) closeOb(); if (labels['ob' + o.id]) { labels['ob' + o.id].e.remove(); delete labels['ob' + o.id]; } }
  let obSel = null;
  function openOb(o) { return digAt(o); }
  function openObOld(o) { closeSheet(); obSel = o; playSystemBeep('click'); const [w, d] = obSize(o), [x, z] = obCenter(o); pad.visible = true; pad.position.set(x, .12, z); pad.scale.set(w * CELL, 1, d * CELL); pad.material.color.set(0xffd54f); pad.material.opacity = .5; document.body.classList.add('ob-open'); renderObBar(o); }
  function closeOb() { if (!obSel) return; obSel = null; pad.visible = false; document.body.classList.remove('ob-open'); }

  // ---------- KİŞİLER ve TÜCCAR ----------
  function person(k, o) {
    const S = o.skin || 0xe9b48c;
    if (o.sit) for (const s of [-1, 1]) { k.add(G.tube([[s * .1, .6, -.02], [s * .11, .61, .2], [s * .115, .57, .33], [s * .115, .42, .37], [s * .115, .2, .37]], .083, 18, 12), M.cloth, o.pants); k.add(G.box(.15, .11, .27, .05), M.matte, 0x4a3526, s * .115, .155, .42); }
    else if (!o.split) for (const s of [-1, 1]) { k.add(G.cap(.085, .38, 12), M.cloth, o.pants, s * .11, .36, 0); k.add(G.box(.15, .11, .27, .05), M.matte, 0x4a3526, s * .11, .06, .05); }
    k.add(G.lathe([[.001, .5], [.22, .53], [.23, .75], [.21, 1], [.13, 1.16], [.001, 1.2]], 24), M.cloth, o.shirt, 0, 0, 0, 0, 0, 0, 1, 1, .8);
    if (o.apron) apronOn(k, o.apron, C(o.apron).multiplyScalar(.72));
    if (!o.split) for (const s of [-1, 1]) if (o.hold) { k.add(G.sph(.062, 14), M.cloth, o.shirt, s * .2, 1.03, 0); k.add(G.tube([[s * .2, 1.03, 0], [s * .285, .88, .08], [s * .27, .8, .27]], .058, 10, 10), M.cloth, o.shirt); k.add(G.sph(.066, 12), M.skin, S, s * .262, .785, .33); } else if (o.work) { k.add(G.sph(.059, 14), M.cloth, o.shirt, s * .2, 1.04, 0); k.add(G.tube([[s * .2, 1.04, 0], [s * .27, .86, .14], [s * .07, .79, .32 + s * .06]], .058, 10, 10), M.cloth, o.shirt); k.add(G.sph(.066, 12), M.skin, S, s * .05, .79, .36 + s * .07); } else { k.add(G.cap(.062, .34, 12), M.cloth, o.shirt, s * .27, .9, .06, -.35, 0, s * .22); k.add(G.sph(.066, 12), M.skin, S, s * .32, .69, .16); }
    k.add(G.cyl(.065, .075, .12, 14), M.skin, S, 0, 1.2, 0); k.add(G.sph(.19, 28), M.skin, S, 0, 1.4, 0, 0, 0, 0, 1, 1.08, 1); k.add(G.sph(.03, 10), M.skin, S, 0, 1.38, .195);
    for (const s of [-1, 1]) { k.add(G.sph(.024, 10), M.paint, 0x2a1d18, s * .07, 1.43, .172); k.add(G.sph(.035, 10), M.skin, 0xe88f7c, s * .11, 1.355, .145, 0, 0, 0, 1, .8, .5); }
    k.add(G.tor(.05, .01, 12, Math.PI), M.skin, 0xa3423c, 0, 1.345, .175, 0, 0, Math.PI);
    if (o.hat) { k.add(G.lathe([[.4, 0], [.3, .02], [.2, .05], [.19, .15], [.12, .22], [.001, .23]], 28), M.cloth, o.hat, 0, 1.51, 0); k.add(G.tor(.195, .02, 24), M.cloth, 0xc0392b, 0, 1.57, 0, Math.PI / 2); }
    if (o.under || (o.hat && !o.split)) k.add(new T.SphereGeometry(.207, 28, 10, 0, 6.3, 1.22, .5), M.matte, o.hair || o.beard || 0x4a2f1f, 0, 1.43, -.02, -.35, 0, 0, 1, 1.05, 1.02); else if (!o.hat) k.add(new T.SphereGeometry(.21, o.long ? 56 : 24, o.long ? 28 : 14, 0, 6.3, 0, 1.7), M.matte, o.hair || o.beard || 0x4a2f1f, 0, 1.43, -.025, -.35, 0, 0, 1, 1.05, 1.02);
    folkExtra(k, o);
  }
  const PEOPLE = [{ shirt: 0x3f7fb5, pants: 0x4a4f5c, hair: 0x4a2f1f }, { shirt: 0xe07a9a, pants: 0x6b4a7a, hair: 0x8a4a22, apron: 0xffffff }, { shirt: 0x5f9a4a, pants: 0x5a4632, hat: 0xe9cf8a }, { shirt: 0xe0a030, pants: 0x35506b, hair: 0x1f1a1a, skin: 0xb97a50 }, { shirt: 0xf3f0e8, pants: 0x7a3b32, hair: 0xb9b2aa }, { shirt: 0x8a5fb0, pants: 0x3f3f46, hat: 0x7a5a3a, skin: 0xd49a70 }, { shirt: 0xd9363e, pants: 0x4a5a3a, hair: 0x2a1a12 }];

  let cart, legs = [], wheels = [];
  function makeCart() {
    const g = new T.Group(), k = new Kit(); // +x yönüne gider
    k.add(G.box(2.7, .12, 1.5, .03), M.wood, 0x9a6638, -.2, .82, 0); for (const s of [-1, 1]) { k.add(G.box(2.7, .5, .08, .03), M.wood, 0xb5432f, -.2, 1.12, s * .74); k.add(G.box(2.7, .08, .11, .02), M.wood, 0xf0c060, -.2, 1.38, s * .74); } k.add(G.box(.08, .5, 1.5, .03), M.wood, 0xb5432f, -1.53, 1.12, 0);
    // tente (yarım silindir, çizgili)
    const cv = new T.CylinderGeometry(.92, .92, 2.3, 28, 16, true, 0, Math.PI).toNonIndexed(), p = cv.attributes.position, col = new Float32Array(p.count * 3), A = C(0xdd3b3b), B = C(0xfff6ea);
    for (let i = 0; i < p.count; i += 3) { const y = (p.getY(i) + p.getY(i + 1) + p.getY(i + 2)) / 3, q = Math.floor((y + 1.15) / 2.3 * 8) % 2 ? A : B; for (let j = 0; j < 3; j++) col.set([q.r, q.g, q.b], (i + j) * 3); }
    cv.setAttribute('color', new T.BufferAttribute(col, 3)); cv.rotateY(-Math.PI / 2); cv.rotateX(0); cv.rotateZ(Math.PI / 2);
    cv.computeBoundingBox(); if (cv.boundingBox.max.y < .5) cv.rotateX(Math.PI); k.add(cv, M.cloth, 0, -.4, 1.45, 0, 0, 0, 0, 1, 1.1, .86);
    barrel(k, -.95, .88, .28, .8); barrel(k, -.95, .88, -.32, .8); crate(k, -.2, .88, .25, 0, 0xf0e0c0, .8); for (const z of [-.3, .1]) k.add(G.blob(.3, .03, 18), M.cloth, 0xe6d3a8, .15, 1.15, z, 0, 0, 0, .8, 1, .8);
    k.add(G.box(.5, .1, 1.2, .03), M.wood, 0x8a5a30, .95, 1.25, 0); k.at(1, .78, 0, Math.PI / 2, k => person(k, { shirt: 0x2f7a6b, pants: 0x5a4632, hat: 0x8a5a30, sit: 1, work: 1 }));
    for (const s of [-1, 1]) k.add(G.tube([[1.1, .8, s * .5], [2, .85, s * .42], [3.1, .95, s * .4]], .045, 16), M.wood, 0x8a5a30);
    // eşek
    const D = 0x8d8178, L = 0xe4dad0;
    k.at(2.75, 0, 0, 0, k => {
      k.add(G.cap(.36, .85, 20), M.matte, D, 0, 1.12, 0, 0, 0, Math.PI / 2); k.add(G.sph(.33, 20), M.matte, L, 0, 1.0, 0, 0, 0, 0, 1.6, .85, .9); k.add(G.cap(.2, .5, 16), M.matte, D, .68, 1.48, 0, 0, 0, -.6);
      k.add(G.lathe([[.001, 0], [.18, .06], [.2, .22], [.15, .42], [.13, .55], [.001, .62]], 20), M.matte, D, .78, 1.84, 0, 0, 0, -1.95); k.add(G.sph(.14, 18), M.matte, L, 1.27, 1.66, 0, 0, 0, 0, 1.1, .95, .95);
      for (const s of [-1, 1]) { k.add(G.sph(.033, 12), M.paint, 0x1c1512, 1.0, 1.86, s * .155); k.add(G.sph(.1, 14), M.matte, D, .74, 2.12, s * .11, s * .25, 0, .25, .55, 2.3, .8); k.add(G.sph(.02, 8), M.matte, 0x4a3a34, 1.39, 1.7, s * .06); }
      for (let i = 0; i < 9; i++) k.add(G.sph(.085, 10), M.matte, 0x4a3f3a, .8 - i * .08, 1.98 - i * .085, 0, 0, 0, 0, .8, 1.3, .55); k.add(G.tube([[-.75, 1.25, 0], [-.92, 1.05, 0], [-.93, .7, 0]], .04, 10), M.matte, D); k.add(G.sph(.09, 10), M.matte, 0x4a3f3a, -.93, .65, 0, 0, 0, 0, .8, 1.6, .8);
      k.add(G.tor(.32, .05, 24), M.matte, 0xb5432f, .5, 1.28, 0, 0, Math.PI / 2, .3); { const by = (r, l, x, c, a) => k.add(new T.CylinderGeometry(r, r, l, 40, 1, true, Math.PI / 2 - a, a * 2), M.cloth, c, x, 1.12, 0, 0, 0, Math.PI / 2); by(.376, .58, -.06, 0xb5432f, 1.42); for (const x of [-.31, .19]) { by(.381, .05, x, 0xf0d9a0, 1.42); by(.381, .02, x + (x < 0 ? .05 : -.05), 0xf0d9a0, 1.42); } for (const s of [-1, 1]) for (let i = 0; i < 8; i++) k.add(G.cap(.013, .05, 6), M.cloth, 0xf0d9a0, -.32 + i * .0745, 1.145, s * .378); }
    });
    g.add(k.build());
    for (const [x, z] of [[.33, .19], [.33, -.19], [-.4, .19], [-.4, -.19]]) { const l = new Kit(); l.add(G.cap(.09, .6, 12), M.matte, D, 0, -.38, 0); l.add(G.cyl(.08, .1, .12, 14), M.matte, 0x3a302a, 0, -.79, 0); const m = l.build(); m.position.set(2.75 + x, .86, z); g.add(m); legs.push(m); }
    for (const [x, z] of [[-1, .9], [-1, -.9], [.7, .9], [.7, -.9]]) { const w = new Kit(); w.add(G.tor(.52, .06, 36), M.wood, 0x6b4020); w.add(G.tor(.575, .022, 36), M.metal, 0x77777c); w.add(G.cyl(.11, .11, .18, 16), M.wood, 0xf0c060, 0, 0, 0, Math.PI / 2); for (let i = 0; i < 5; i++) w.add(G.cyl(.03, .03, 1.02, 8), M.wood, 0x9a6638, 0, 0, 0, 0, 0, i * Math.PI / 5); const m = w.build(); m.position.set(x, .6, z); g.add(m); wheels.push(m); }
    g.scale.setScalar(.95); g.visible = false; scene.add(g); return g;
  }

  // ---------- ARAZİ, YOL, AĞAÇLAR ----------
  function hillH(x, z) {
    const d = Math.max(Math.abs(x), Math.abs(z)) * .6 + Math.hypot(x, z) * .4, e = smooth(37, 80, d); if (e <= 0) return 0;
    const n = noise2[((((z * .35 + 200) | 0) % 128) * 128) + (((x * .35 + 200) | 0) % 128)], c = smooth(4, 22, Math.abs(z - roadZ(x)));
    return e * c * (4 + 9 * (.5 + .5 * Math.sin(x * .05 + 1) * Math.cos(z * .045)) + n * 2.5);
  }
  function makeTerrain() {
    const S = 320, g = new T.PlaneGeometry(S, S, 160, 160); g.rotateX(-Math.PI / 2); const p = g.attributes.position, uv = g.attributes.uv, col = new Float32Array(p.count * 3);
    for (let i = 0; i < p.count; i++) {
      const x = p.getX(i), z = p.getZ(i); p.setY(i, hillH(x, z) - .001); uv.setXY(i, x / 5, z / 5);
      const n = noise2[((((z + 160) * .8 | 0) % 128) * 128) + (((x + 160) * .8 | 0) % 128)], v = .55 + n * .9; col.set([v * (.93 + n * .2), v, v * .85], i * 3);
    }
    g.setAttribute('color', new T.BufferAttribute(col, 3)); g.computeVertexNormals(); const m = new T.Mesh(g, M.ground); m.receiveShadow = true; scene.add(m);
    // yol şeridi
    const pos = [], uvs = [], idx = [], nor = []; let i = 0; for (let x = -150; x <= 150; x += 1.5) { const z = roadZ(x), t = 2.6 * .055 * Math.cos(x * .055 + .4), l = Math.hypot(1, t), nx = -t / l, nz = 1 / l; for (const s of [-1, -.5, 0, .5, 1]) { const X = x + nx * s * 2.5, Z = z + nz * s * 2.5; pos.push(X, hillH(X, Z) + .03, Z); nor.push(0, 1, 0); uvs.push(s * .5 + .5, x / 5); } if (i) for (let q = 0; q < 4; q++) { const a = (i - 1) * 5 + q, b = i * 5 + q; idx.push(a, a + 1, b, b, a + 1, b + 1); } i++; }
    const rg = new T.BufferGeometry(); rg.setAttribute('position', new T.Float32BufferAttribute(pos, 3)); rg.setAttribute('normal', new T.Float32BufferAttribute(nor, 3)); rg.setAttribute('uv', new T.Float32BufferAttribute(uvs, 2)); rg.setIndex(idx);
    const rm = new T.Mesh(rg, M.road); rm.material.side = T.DoubleSide; rm.receiveShadow = true; rm.renderOrder = 1; scene.add(rm);
  }
  const _m = new T.Matrix4(), _q = new T.Quaternion(), _e = new T.Euler(0, 0, 0, 'YXZ'), _v = new T.Vector3(), _s = new T.Vector3();
  const setM = (im, i, x, y, z, ry, s, sy = s, rx = 0, rz = 0) => { _m.compose(_v.set(x, y, z), _q.setFromEuler(_e.set(rx, ry, rz)), _s.set(s, sy, s)); im.setMatrixAt(i, _m); };
  const ZERO = new T.Matrix4().makeScale(0, 0, 0);
  function inst(geo, mat, n, cast) { const im = new T.InstancedMesh(geo, mat, n); im.castShadow = cast; im.receiveShadow = true; im.frustumCulled = false; for (let i = 0; i < n; i++) im.setMatrixAt(i, ZERO); scene.add(im); return im; }

  function makeForest() {
    const spots = [];
    for (let i = 0; i < 900 && spots.length < 96; i++) { const a = rnd() * 6.283, d = rr(35, 76), x = Math.cos(a) * d * 1.12, z = Math.sin(a) * d * 1.05; if (Math.max(Math.abs(x), Math.abs(z)) < 35.4 || Math.abs(z - roadZ(x)) < 5.5 || spots.some(s => Math.hypot(s[0] - x, s[1] - z) < 4.6)) continue; spots.push([x, z]); }
    for (let gx = -32; gx <= 32; gx += 4.4) for (let gz = -32; gz <= 32; gz += 4.4) { const x = gx + rr(-1.3, 1.3), z = gz + rr(-1.3, 1.3); if (Math.abs(z - roadZ(x)) > 5.2 && !inRect(FARM_AREAS[0].alan, x, z, 2.4)) spots.push([x, z]); }
    for (let v = 0; v < 2; v++) {
      const k = new Kit(), br = treeBranches(k, M.bark, v ? 0x9a8468 : 0x7d5a3e, 1.25); foliage(k, M.foliage, 0xffffff, br, 1.55, v ? 190 : 240, v ? 1 : 1.2);
      const list = spots.filter((_, i) => i % 2 === v), a = inst(k.geo(M.bark), M.bark, list.length, true), b = inst(k.geo(M.foliage), M.foliage, list.length, true);
      list.forEach(([x, z], i) => { const s = rr(1.25, 2.1) * (z > roadZ(x) && Math.max(Math.abs(x), Math.abs(z)) < 36 ? .42 : 1), sy = v ? s * rr(1.15, 1.4) : s, r = rnd() * 6.3, y = hillH(x, z) - .1; for (const m of [a, b]) setM(m, i, x, y, z, r, s, sy); if (Math.max(Math.abs(x), Math.abs(z)) < 36) trees.push({ x, z, y, r, s, sy, i, m: [a, b], on: 1 }); b.setColorAt(i, C(0xffffff).setRGB(rr(.8, 1.15), rr(.85, 1.05), rr(.7, .95))); });
    }
    // kayalar
    const rock = inst(paintGeo(G.blob(.6, .07, 18), 0xffffff), M.stone, 40, true); for (let i = 0; i < 40; i++) { const a = rnd() * 6.28, d = rr(34, 52), x = Math.cos(a) * d * 1.1, z = Math.sin(a) * d; if (Math.abs(z - roadZ(x)) < 3.6 || Math.max(Math.abs(x), Math.abs(z)) < 34.5) continue; setM(rock, i, x, hillH(x, z), z, rnd() * 6, rr(.5, 1.6), rr(.4, 1)); rock.setColorAt(i, C(0xb4aca0)); }
    // çit
    const fk = new Kit(); fk.add(G.box(.16, 1.15, .16, .03), M.wood, 0xffffff, 0, .5, 0); for (const y of [.4, .82]) fk.add(G.box(3.34, .13, .07, .02), M.wood, 0xffffff, 1.67, y, .04, 0, 0, 0);
    fence = inst(fk.geo(M.wood), M.wood, 90, true);
  }

  let tufts, tuftData = [], flowers, flowerData = [];
  function makeGrass() {
    const list = []; for (let b = 0; b < 6; b++) { const g = new T.PlaneGeometry(1, 1, 1, 2), p = g.attributes.position, a = rnd() * 6.28, h = rr(.2, .42), bend = rr(.05, .2), w = rr(.02, .035), ox = rr(-.2, .2), oz = rr(-.2, .2), col = new Float32Array(p.count * 3); for (let i = 0; i < p.count; i++) { const t = p.getY(i) + .5, s = p.getX(i) * 2 * w * (1 - t * .92), k = t * t * bend; p.setXYZ(i, ox + Math.cos(a) * s - Math.sin(a) * k, t * h, oz + Math.sin(a) * s + Math.cos(a) * k); g.attributes.normal.setXYZ(i, 0, 1, 0); const c = .55 + t * .75; col.set([c, c, c], i * 3); } g.setAttribute('color', new T.BufferAttribute(col, 3)); list.push(g); }
    const n = 12000; tufts = inst(mergeVC(list), M.blade, n, false);
    for (let i = 0; i < n; i++) { const x = rr(-39, 39), z = rr(-39, 39); tuftData.push([x, z, rnd() * 6.3, rr(.6, 1.25), hillH(x, z)]); tufts.setColorAt(i, C(0).setRGB(rr(.13, .24), rr(.25, .36), rr(.03, .07))); }
    const fk = new Kit(); fk.add(G.cyl(.012, .015, .34, 5), M.weed, 0x5c9a3c, 0, .17, 0); for (let p = 0; p < 6; p++) fk.add(leafBlade(.12, .04, .2, 2, 2, .03), M.weed, 0xffffff, 0, .34, 0, 0, p * 1.047); fk.add(G.sph(.035, 8), M.weed, 0xffc830, 0, .355, 0);
    const fg = fk.geo(M.weed); for (let i = 0; i < fg.attributes.normal.count; i++) fg.attributes.normal.setXYZ(i, 0, 1, 0); flowers = inst(fg, M.blade2, 500, false); for (let i = 0; i < 500; i++) { const cx = rr(-37, 37), cz = rr(-37, 37); flowerData.push([cx, cz, rnd() * 6, rr(.8, 1.4), hillH(cx, cz)]); flowers.setColorAt(i, C([0xffffff, 0xffe27a, 0xffb3cc, 0xffffff, 0xc9b6ff][i % 5])); }
  }
  function refreshGrass() {
    const put = (im, D) => { D.forEach((d, i) => { const [cx, cz] = cellOf(d[0], d[1]); if (i >= im.count) return; if ((occ.has(key(cx, cz)) && !isOb(occ.get(key(cx, cz)))) || Math.abs(d[1] - roadZ(d[0])) < 2.05) im.setMatrixAt(i, ZERO); else setM(im, i, d[0], d[4], d[1], d[2], d[3], inArea(cx, cz) ? d[3] : d[3] * 1.9); }); im.instanceMatrix.needsUpdate = true; };
    put(tufts, tuftData); put(flowers, flowerData);
  }

  // ---------- TARLALAR ----------
  const KN = ['dag', 'beyaz', 'altin', 'yaban', 'inci', 'ayaz', 'mercan', 'bal', 'gece', 'hanedan']; let F = {}; const PL = [[-.48, -.5], [-.48, .48], [.48, -.48], [.48, .5]];
  function plantGeo() {
    const leaves = [], stems = [];
    for (let i = 0; i < 9; i++) {
      const a = i * 2.4 + rr(-.2, .2), t = i / 9, R = lerp(.13, .36, t), h = lerp(.42, .2, t) + rr(-.03, .03), c = Math.cos(a), s = Math.sin(a);
      stems.push(paintGeo(new T.TubeGeometry(new T.QuadraticBezierCurve3(new T.Vector3(0, 0, 0), new T.Vector3(c * R * .35, h * .95, s * R * .35), new T.Vector3(c * R, h, s * R)), 3, .01, 3), 0x7aa84a));
      for (const f of [-1.15, 0, 1.15]) { const g = leafBlade(f ? .19 : .22, .1, -.45, 4, 2, .05); g.rotateY(Math.PI / 2 - a + f); g.translate(c * R, h, s * R); leaves.push(paintGeo(g, C(0xffffff).multiplyScalar(lerp(1.12, .72, t) * rr(.92, 1.08)))); }
    }
    const L = mergeVC(leaves), p = L.attributes.position, n = L.attributes.normal; for (let i = 0; i < p.count; i++) { _v.set(p.getX(i) * 1.4, .5, p.getZ(i) * 1.4).normalize().multiplyScalar(.6); _v.x += n.getX(i) * .4 * Math.sign(n.getY(i) || 1); _v.y += Math.abs(n.getY(i)) * .4; _v.z += n.getZ(i) * .4 * Math.sign(n.getY(i) || 1); _v.normalize(); n.setXYZ(i, _v.x, _v.y, _v.z); }
    return { L, S: mergeVC(stems) };
  }
  function makeFields() {
    const g = new T.PlaneGeometry(1.94, 1.94, 28, 14); g.rotateX(-Math.PI / 2); const p = g.attributes.position;
    for (let i = 0; i < p.count; i++) { const x = p.getX(i), z = p.getZ(i), e = smooth(.97, .84, Math.max(Math.abs(x), Math.abs(z))), r = Math.exp(-(((x + .48) / .25) ** 2)) + Math.exp(-(((x - .48) / .25) ** 2)); p.setXYZ(i, x + (1 - e) * rr(-.03, .03), e * (.05 + r * .17 + rr(-.012, .012)) - (1 - e) * .02, z + (1 - e) * rr(-.03, .03)); } g.computeVertexNormals(); boxUV(g, .55);
    F.bed = inst(paintGeo(g, 0xffffff), M.soil, MAX_TILES + 4, false);
    const { L, S } = plantGeo(); F.leaf = inst(L, M.leaf, MAX_TILES * 4, true); F.stem = inst(S, M.weed, MAX_TILES * 4, false);
    const bl = [], cl = []; for (let i = 0; i < 6; i++) { const a = i * 1.05 + .3, r = rr(.27, .36), y = rr(.09, .17), s = rr(.085, .11), b = G.lathe0([[.001, -1], [.3, -.88], [.62, -.42], [.8, .1], [.74, .5], [.4, .74], [.001, .77]], 8); const e = new T.Euler(rr(-.4, .4), a, rr(-.5, .5)); b.scale(s, s, s); b.rotateX(e.x); b.rotateZ(e.z); b.translate(Math.cos(a) * r, y, Math.sin(a) * r); bl.push(paintGeo(b, 0xffffff)); for (let q = 0; q < 5; q++) { const l = leafBlade(.6, .2, .35, 2, 1, .1); l.rotateY(q * 1.257); l.translate(0, .74, 0); l.scale(s, s, s); l.rotateX(e.x); l.rotateZ(e.z); l.translate(Math.cos(a) * r, y, Math.sin(a) * r); cl.push(paintGeo(l, 0x5aa336)); } }
    const BG = mergeVC(bl); F.berry = inst(BG, M.berry, MAX_TILES * 4, true); for (const k of KN) F['b_' + k] = inst(BG, M['b_' + k], MAX_TILES * 4, true); F.calyx = inst(mergeVC(cl), M.weed, MAX_TILES * 4, false);
    // otlar ve zararlılar
    const w = new Kit(); for (let i = 0; i < 13; i++) { const a = i * 2.4; w.add(leafBlade(rr(.3, .55), rr(.03, .06), rr(.1, .4), 4, 2, .02), M.weed, [0x6f9a34, 0x57852b, 0x87a53d][i % 3], 0, 0, 0, -rr(.5, 1.35), a); } for (let i = 0; i < 3; i++) { const x = rr(-.14, .14), z = rr(-.14, .14), h = rr(.4, .6); w.add(G.cyl(.012, .016, h, 5), M.weed, 0x6f8a3a, x, h / 2, z); w.add(G.sph(.05, 9), M.weed, 0xe6c84a, x, h, z, 0, 0, 0, 1, .7, 1); } F.weed = inst(w.geo(M.weed), M.weed, MAX_TILES * 4, true);
    const sp = []; for (let i = 0; i <= 16; i++) sp.push([Math.sin(i * .7) * .16, .09 + (i > 13 ? (i - 13) * .08 : 0), -.75 + i * .09]);
    const sg = new T.TubeGeometry(new T.CatmullRomCurve3(sp.map(q => new T.Vector3(...q))), 70, .075, 12), su = sg.attributes.uv, spp = sg.attributes.position, sc = new Float32Array(su.count * 3), cur = new T.CatmullRomCurve3(sp.map(q => new T.Vector3(...q))); for (let i = 0; i < su.count; i++) { const u = su.getX(i), f = Math.min(1, u * 4) * .9 + .1, c = cur.getPointAt(clamp(u, 0, 1)); spp.setXYZ(i, c.x + (spp.getX(i) - c.x) * f, c.y + (spp.getY(i) - c.y) * f, c.z + (spp.getZ(i) - c.z) * f); const q = Math.sin(u * 60) > .1 ? C(0x6f8f2c) : C(0x3c4f1c); sc.set([q.r, q.g, q.b], i * 3); } sg.setAttribute('color', new T.BufferAttribute(sc, 3)); sg.computeVertexNormals();
    const sk = new Kit(), h = sp[16]; sk.add(sg, M.snake, 0); sk.add(G.sph(.115, 20), M.snake, 0x6f8f2c, h[0], h[1] + .01, h[2] + .06, 0, 0, 0, .9, .7, 1.25); for (const s of [-1, 1]) sk.add(G.sph(.024, 8), M.snake, 0x111111, h[0] + s * .07, h[1] + .05, h[2] + .12); sk.add(G.box(.014, .008, .16, .003), M.snake, 0xd32f2f, h[0], h[1] - .01, h[2] + .26); F.snake = inst(sk.geo(M.snake), M.snake, MAX_TILES, true);
    const lk = new Kit(), GR = 0x6fae34; lk.add(G.lathe([[.001, 0], [.05, .12], [.13, .4], [.11, .62], [.14, .76], [.09, .9], [.001, .97]], 18), M.paint, GR, 0, .15, -.35, Math.PI / 2); lk.add(G.tube([[0, .13, -.3], [.06, .1, -.55], [-.05, .07, -.8], [.06, .05, -1]], .04, 16), M.paint, GR); for (const s of [-1, 1]) { lk.add(G.sph(.04, 12), M.paint, 0xffe082, s * .085, .24, .42); lk.add(G.sph(.022, 8), M.paint, 0x111111, s * .105, .25, .445); for (const z of [-.02, .3]) lk.add(G.tube([[s * .08, .13, z], [s * .22, .17, z + .04], [s * .27, .02, z + .1]], .028, 8, 7), M.paint, 0x5d9629); } for (let i = 0; i < 6; i++) lk.add(G.sph(.03, 8), M.paint, 0xb7d95a, 0, .25 + Math.sin(i / 5 * 3) * .03, -.15 + i * .1); F.lizard = inst(lk.geo(M.paint), M.paint, MAX_TILES, true);
    const mk = new Kit(); mk.add(G.cap(.045, .3, 12), M.paint, 0x4a4038, 0, 0, -.1, 1.25); mk.add(G.sph(.075, 14), M.paint, 0x3a342e, 0, .05, .1); mk.add(G.sph(.055, 12), M.paint, 0x2b2622, 0, .05, .2); for (const s of [-1, 1]) { mk.add(G.sph(.028, 10), M.paint, 0xb02a2a, s * .035, .07, .235); mk.add(leafBlade(.42, .075, .02, 5, 2, .06), M.paint, 0xdfe9ee, s * .03, .11, .06, 0, s * 1.9); for (let i = 0; i < 3; i++) mk.add(G.tube([[s * .03, .02, .06 + i * .03], [s * .16, .06, .03 + i * .1 - .1], [s * .2, -.2, i * .14 - .14]], .008, 7, 4), M.paint, 0x2b2622); } mk.add(G.cyl(.004, .008, .2, 6), M.paint, 0x2b2622, 0, -.02, .3, -.95); F.mosquito = inst(mk.geo(M.paint), M.paint, MAX_TILES, true);
  }
  // ---------- TEMİZLİK: çapalı işçi tek tek otları söker ----------
  const CLEAN_MS = 1300, ORDER = [0, 1, 3, 2], cleaning = new Map(), swings = new Map(), flee = []; let worker = [], hoe = [], axe = [], pickx = [];
  function makeWorkers() {
    const k = new Kit(); person(k, { shirt: 0x3f7fb5, pants: 0x35506b, hat: 0xe9cf8a, work: true }); k.add(bodyShell(.5, .78, () => [0, 6.2832], .014, 8, 28), M.cloth, 0x35506b); k.add(bodyShell(.75, 1, t => [-.82 + t * .14, .82 - t * .14], .014, 8, 16), M.cloth, 0x35506b); k.add(bodyShell(.75, .95, t => [Math.PI - .7 + t * .22, Math.PI + .7 - t * .22], .014, 8, 16), M.cloth, 0x35506b); for (const s of [-1, 1]) k.add(G.tube([[.56, .98], [.66, 1.07], [1.1, 1.125], [1.9, 1.125], [2.5, 1.06], [2.72, .935]].map(([a, y]) => onBody(s * a, y, .018)), .019, 18, 6), M.cloth, 0x35506b);
    for (const mat of k.parts.keys()) worker.push(inst(k.geo(mat), mat, MAX_TILES, true));
    const h = new Kit(); h.add(G.cyl(.024, .028, 1.1, 10), M.wood, 0xc08a50, 0, 0, .41, Math.PI / 2); h.add(G.box(.05, .08, .09, .015), M.metal, 0x8a949c, 0, -.02, .95); h.add(G.box(.26, .24, .03, .01), M.metal, 0xb4bec6, 0, -.13, .97, .18);
    for (const mat of h.parts.keys()) hoe.push(inst(h.geo(mat), mat, MAX_TILES, true)); 
    const a = new Kit(); a.add(G.cyl(.026, .03, 1, 10), M.wood, 0xc08a50, 0, 0, .36, Math.PI / 2); a.add(G.box(.05, .3, .17, .02), M.metal, 0xc3ccd3, 0, -.12, .8); a.add(G.box(.07, .12, .13, .02), M.metal, 0xb03a2e, 0, .06, .8); for (const mat of a.parts.keys()) axe.push(inst(a.geo(mat), mat, 8, true));
    const p = new Kit(); p.add(G.cyl(.026, .03, .98, 10), M.wood, 0xc08a50, 0, 0, .37, Math.PI / 2); p.add(G.tube([[0, .36, .68], [0, .16, .82], [0, 0, .85], [0, -.18, .82], [0, -.4, .66]], .04, 16, 8), M.metal, 0xaeb8c0); for (const mat of p.parts.keys()) pickx.push(inst(p.geo(mat), mat, 8, true));
    for (const m of [...worker, ...hoe, ...axe, ...pickx]) m.count = 0;
  }
  // bir karenin temizlik durumu: {p: 0..1, ms} ya da null
  function cleanState(i, now) {
    const t = GAME.farm[i]; if (t.state === 5 && t.cleanEnd) { const ms = Math.max(2, 12 - 2 * getSkillLevel('clean')) * 1000; return { p: clamp(1 - (t.cleanEnd - now) / ms, 0, 1), ms }; }
    if (t.state === 2 && cleaning.has(i)) { const p = (now - cleaning.get(i)) / CLEAN_MS; if (p < 1) return { p, ms: CLEAN_MS }; cleaning.delete(i); swings.delete(i); } return null;
  }
  function stepWorkers(now) {
    let n = 0; GAME.farm.forEach((t, i) => {
      if (n >= MAX_TILES || t.cx === undefined || (t.state !== 5 && !cleaning.has(i))) return; const c = cleanState(i, now); if (!c) return;
      const [x, z] = center(t.cx, t.cz, 1, 1), q = Math.min(3.999, c.p * 4), j = q | 0, u = q - j, per = Math.max(1, Math.round(c.ms / 4 / 800)), sw = u * per, f = sw % 1;
      const A = a => Math.atan2(PL[ORDER[a]][0], PL[ORDER[a]][1]), ry = lerp(A(Math.max(0, j - 1)), A(j), j ? smooth(0, .3 / per, u) : 1), hit = f < .5 ? 1 - smooth(0, .42, f) : smooth(.5, .66, f);
      const sc = Math.min(1, c.p * c.ms / 140, (1 - c.p) * c.ms / 140) * 1.05, fx = Math.sin(ry), fz = Math.cos(ry), wx = x - fx * .3, wz = z - fz * .3, y = .12, lean = hit * .2;
      const hf = .34 + lean * .75;
      const id = j * per + Math.floor(sw), key2 = id + (f > .62 ? .5 : 0); if (swings.get(i) !== key2) { swings.set(i, key2); if (f > .62) { const w = PL[ORDER[j]]; burst(x + w[0], z + w[1], [0x7a4e2c, 0x5e3a20, 0x7cb342], 6, .12); } }
    });
    const nh = n, c2 = { a: 0, p: 0 }; // engel söken işçiler
    for (const o of GAME.obstacles) {
      if (1) break; const [x, z] = obCenter(o), [w, d] = obSize(o), p = clamp(1 - (o.end - now) / o.ms, 0, .999), sw = (now % 1e7) / 900, f = sw % 1, side = Math.floor(p * 4) % 2, hit = f < .5 ? 1 - smooth(0, .42, f) : smooth(.5, .66, f), rock = o.t === 'tas' || o.t === 'kaya' || o.t === 'hazine';
      const ax = w >= d ? 0 : 1, R0 = Math.min(w, d) * CELL / 2 * (o.t === 'agac' ? .55 : .8) + .35, sg = side ? -1 : 1, wx = x + (ax ? sg * R0 : 0), wz = z + (ax ? 0 : sg * R0), ry = Math.atan2(x - wx, z - wz), lean = hit * .2, sc = 1.1, y = .02, hf = .34 + lean * .75, fx = Math.sin(ry), fz = Math.cos(ry);
      for (const m of worker) setM(m, n, wx, y, wz, ry, sc, sc, lean); n++; const tl = rock ? pickx : axe, i = rock ? c2.p++ : c2.a++; if (i < 8) for (const m of tl) setM(m, i, wx + fx * hf * sc, y + (.8 - lean * .12) * sc, wz + fz * hf * sc, ry, sc, sc, lerp(-.95, .4, hit));
      const k2 = 'o' + o.id, q = Math.floor(sw) + (f > .62 ? .5 : 0); if (swings.get(k2) !== q) { swings.set(k2, q); if (f > .62) burst(wx + fx * 1.1, wz + fz * 1.1, rock ? [0xb3aca2, 0xd8d2c8] : [0xdcb27a, 0x8d6544], 5, .15); }
    }
    for (const [L, c] of [[worker, n], [hoe, nh], [axe, Math.min(8, c2.a)], [pickx, Math.min(8, c2.p)]]) for (const m of L) { m.count = c; m.visible = c > 0; m.instanceMatrix.needsUpdate = true; }
  }
  const bedCol = { 1: C(0x6f5a36), 2: C(0x7a4e2c), 3: C(0x5e3a20), 4: C(0x68432a), 5: C(0x7a5c38) };
  const pop = new Map(); let dyn = new Set();
  const PESTS = ['snake', 'lizard', 'mosquito'];
  const dirtyInst = () => { const n = GAME.farm.length; const on = {}; for (const t of GAME.farm) if (t.kind && t.state === 4) on['b_' + t.kind] = 1; for (const k in F) if (!PESTS.includes(k)) { const bk = k.startsWith('b_'); if (bk) { F[k].visible = !!on[k]; if (!on[k]) continue; } F[k].count = k === 'bed' ? n : n * 4; F[k].instanceMatrix.needsUpdate = true; } };
  function growTime(t) { return t.grow || 8000; }
  const _bc = new T.Color(), shift = new Map(); // shift: düzenleme modunda sürüklenen araziler
  function writeTile(i, now) {
    const t = GAME.farm[i]; if (!t || t.cx === undefined) return; const sf = shift.get(i), [x, z] = center(t.cx + (sf ? sf[0] : 0), t.cz + (sf ? sf[1] : 0), 1, 1), Y = sf ? .22 : 0, st = t.state, k = i * 4, cl = cleanState(i, now);
    const a = pop.has(i) ? (now - pop.get(i)) / 380 : 1, b = a < 1 ? 1 + Math.sin(a * Math.PI) * .22 : 1; if (a >= 1) pop.delete(i);
    setM(F.bed, i, x, .02 + Y, z, 0, 1, cl ? lerp(.5, 1, cl.p) : st === 1 ? .5 : 1); F.bed.setColorAt(i, cl ? _bc.copy(bedCol[1]).lerp(bedCol[2], cl.p) : bedCol[st]); F.bed.instanceColor.needsUpdate = true;
    let g = 0; if (st === 3) g = lerp(.16, .92, smooth(0, 1, (now - t.timestamp) / growTime(t))); else if (st === 4) g = 1.05 * b;
    for (let j = 0; j < 4; j++) {
      const n = k + j, px = x + PL[j][0], pz = z + PL[j][1], r = (i * 7 + j * 13) % 6.28, v = .92 + ((i * 3 + j * 5) % 7) * .025;
      if (g) { setM(F.leaf, n, px, .2 + Y, pz, r, g * v); F.stem.setMatrixAt(n, _m); } else { F.leaf.setMatrixAt(n, ZERO); F.stem.setMatrixAt(n, ZERO); }
      for (const q of KN) F['b_' + q].setMatrixAt(n, ZERO); if (st === 4) { setM(F.berry, n, px, .2 + Y, pz, r, g * v); F.calyx.setMatrixAt(n, _m); if (t.kind) { F['b_' + t.kind].setMatrixAt(n, _m); F.berry.setMatrixAt(n, ZERO); } } else { F.berry.setMatrixAt(n, ZERO); F.calyx.setMatrixAt(n, ZERO); }
      const hz = t.hazard || 'weed', wd = (st === 1 || cl) && (hz === 'weed' || j < 2 || cl);
      if (wd) { // sökülen ot havaya fırlar, döner ve küçülür
        const u = cl ? clamp((cl.p * 4 - ORDER.indexOf(j) - .55) / .45 * Math.max(1, cl.ms / 4 / 700), 0, 1) : 0; setM(F.weed, n, x + PL[j][0] * (1 + .3 * Math.sin(i + j)), .06 + Y + Math.sin(u * 2.4) * .75, z + PL[j][1] * (1 + .3 * Math.cos(i * 2 + j)), r + u * 3, (hz === 'weed' ? 1.15 : .8) * v * (1 - u * u), undefined, u * 2.5);
      } else F.weed.setMatrixAt(n, ZERO);
    }
    if (st === 3 || st === 5 || pop.has(i) || cl) dyn.add(i); else dyn.delete(i);
  }

  // Zararlılar her karede hareket eder; yalnızca var olanlar çizilir
  function stepPests(dt) {
    const T0 = uT.value, n = { snake: 0, lizard: 0, mosquito: 0 };
    GAME.farm.forEach((t, i) => {
      if (t.state !== 1 || n[t.hazard] === undefined || t.cx === undefined) return; const sf = shift.get(i), [x, z] = center(t.cx + (sf ? sf[0] : 0), t.cz + (sf ? sf[1] : 0), 1, 1), h = t.hazard, j = n[h]++;
      if (h === 'mosquito') setM(F[h], j, x + Math.sin(T0 * 1.7 + i) * .45, .85 + Math.sin(T0 * 3.1 + i) * .12, z + Math.cos(T0 * 1.3 + i) * .4, Math.sin(T0 * .9 + i) * 2, 1.25);
      else if (h === 'snake') { const q = T0 * .35 + i; setM(F[h], j, x + Math.cos(q) * .18, .13, z + Math.sin(q) * .18, -q, 1); }
      else { const q = Math.floor(T0 * .4 + i), f = smooth(.75, 1, (T0 * .4 + i) % 1); setM(F[h], j, x, .14, z, lerp(q * 1.9, (q + 1) * 1.9, f) + Math.sin(T0 * 14) * .1 * (f > 0 && f < 1), .95); }
    });
    // temizlenen tarladan kaçan zararlılar
    for (let q = flee.length - 1; q >= 0; q--) { const e = flee[q]; e.t += dt; if (e.t > 1.1) { flee.splice(q, 1); continue; } if (n[e.h] >= MAX_TILES) continue; const d = e.t * e.t * 3.4 + e.t, s = 1 - smooth(.7, 1.1, e.t); setM(F[e.h], n[e.h]++, e.x + Math.sin(e.a) * d, e.h === 'mosquito' ? .85 + e.t * 2.2 : .13, e.z + Math.cos(e.a) * d, e.a + (e.h === 'lizard' ? Math.sin(e.t * 30) * .15 : 0), s); }
    for (const h in n) { F[h].count = n[h]; F[h].visible = n[h] > 0; F[h].instanceMatrix.needsUpdate = true; }
  }

  // ---------- AÇIK ALAN: çiftlik seviyesiyle genişler, dışı orman ----------
  let area = [0, 0, N, N], fence, trees = [], opening = null;
  const inArea = (x, z) => x >= area[0] && z >= area[1] && x < area[2] && z < area[3];
  const inRect = (r, x, z, m) => x > r[0] * CELL - HALF - m && x < r[2] * CELL - HALF + m && z > r[1] * CELL - HALF - m && z < r[3] * CELL - HALF + m;
  function drawArea() {
    let n = 0; const [a, b, c, d] = area.map(v => v * CELL - HALF), side = (x0, z0, L, r) => { const q = Math.max(1, Math.round(L / 3.34)), st = L / q; for (let i = 0; i < q; i++) { const x = x0 + (r ? 0 : i * st), z = z0 + (r ? i * st : 0); if (r && Math.abs(z + st / 2 - roadZ(x)) < 4.3) continue; setM(fence, n, x, 0, z, r, st / 3.34, 1); fence.setColorAt(n++, C(0xb98a5a).multiplyScalar(.88 + (i * 7 % 5) * .05)); } };
    const m = .5; side(a - m, b - m, c - a + 2 * m, 0); side(a - m, d + m, c - a + 2 * m, 0); side(a - m, b - m, d - b + 2 * m, -Math.PI / 2); side(c + m, b - m, d - b + 2 * m, -Math.PI / 2);
    fence.count = n; fence.instanceMatrix.needsUpdate = true; if (fence.instanceColor) fence.instanceColor.needsUpdate = true;
    const pts = []; for (let x = area[0]; x <= area[2]; x++) pts.push(x * CELL - HALF, 0, b, x * CELL - HALF, 0, d); for (let z = area[1]; z <= area[3]; z++) pts.push(a, 0, z * CELL - HALF, c, 0, z * CELL - HALF); grid.geometry.dispose(); grid.geometry = new T.BufferGeometry(); grid.geometry.setAttribute('position', new T.Float32BufferAttribute(pts, 3)); grid.frustumCulled = false;
    DMAX = Math.min(92, 50 + (area[2] - area[0]) * 1.5); drawTrees(1);
  }
  // k: 1 = son hal; 0..1 = yeni açılan bölgedeki ağaçlar devrilip kaybolur
  function drawTrees(k) {
    for (const t of trees) { const open = inRect(area, t.x, t.z, 2.4) || (fin && t.z > roadZ(t.x)), was = opening && !inRect(opening.old, t.x, t.z, 2.4); if (!open) { if (t.on !== 1) { t.on = 1; for (const m of t.m) setM(m, t.i, t.x, t.y, t.z, t.r, t.s, t.sy); } } else if (was && k < 1) { t.on = 2; const u = clamp(k * 1.5 - (t.i % 5) * .1, 0, 1), s = 1 - smooth(.6, 1, u); for (const m of t.m) setM(m, t.i, t.x, t.y, t.z, t.r, t.s * s, t.sy * s, 0, smooth(0, .7, u) * 1.45); } else if (t.on !== 0) { t.on = 0; for (const m of t.m) m.setMatrixAt(t.i, ZERO); } }
    for (const m of new Set(trees.flatMap(t => t.m))) m.instanceMatrix.needsUpdate = true;
  }
  const obCount = cells => Math.round(cells * .055), OB_POOL = () => Object.entries(OBSTACLES_DB).flatMap(([k, v]) => Array(v.start).fill(k)), pickOb = () => { const p = OB_POOL(); return p[Math.floor(Math.random() * p.length)]; };
  // Seviye atlandı: çit ileri kayar, orman açılır, yeni bölgede engeller belirir
  function expand(r) {
    const old = area; area = r.slice(); opening = { old, t: 0 }; let n = 0; for (let x = area[0]; x < area[2]; x++) for (let z = area[1]; z < area[3]; z++) if (!(x >= old[0] && z >= old[1] && x < old[2] && z < old[3]) && !blocked.has(key(x, z))) n++;
    for (let i = obCount(n); i > 0; i--) addOb(pickOb(), false, (x, z) => !(x >= old[0] && z >= old[1] && x < old[2] && z < old[3])); drawArea(); for (const t of trees) if (inRect(area, t.x, t.z, 2.4) && !inRect(old, t.x, t.z, 2.4)) t.on = 2; drawTrees(0); refreshGrass();
    if (!place && !obSel && !$('sheet').classList.contains('open')) { cam.tdist = clamp(cam.tdist, W < H ? 52 : 40, DMAX); }
  }
  function stepArea(dt) { if (!opening) return; opening.t += dt / 2; const k = Math.min(1, opening.t); drawTrees(k); if (k >= 1) { opening = null; } }

  // ---------- YERLEŞİM ----------
  const occ = new Map(), key = (x, z) => x * 100 + z; let blocked;
  const center = (cx, cz, w, d) => [(cx + w / 2) * CELL - HALF, (cz + d / 2) * CELL - HALF];
  const cellOf = (x, z) => [Math.floor((x + HALF) / CELL), Math.floor((z + HALF) / CELL)];
  const SIZE = { market: [5, 3], house: [4, 3], tree: [2, 2] }, isItem = v => typeof v === 'string' && (v.slice(0, 3) === 'it:' || v.slice(0, 4) === 'new:'), sizeOf = id => SIZE[id] || (isItem(id) ? ITEMS_DB[typeOf(id)].size : [3, 3]);
  const rot = (id, r) => { const s = sizeOf(id); return r % 2 ? [s[1], s[0]] : s; };
  const START = { market: { cx: 17, cz: 18, r: 0 }, tree: { cx: 10, cz: 13, r: 0 }, house: { cx: 17, cz: 10, r: 0 } };
  const NAMES = { market: 'Pazar', house: 'Çiftlik Evi', tree: 'Bilgi Ağacı' };
  const objs = {};  // id -> { g, pos, h, label ... }
  function isFree(cx, cz, w, d, ignore) {
    for (let x = cx; x < cx + w; x++) for (let z = cz; z < cz + d; z++) { if (!inArea(x, z) || blocked.has(key(x, z))) return false; const o = occ.get(key(x, z)); if (o !== undefined && o !== ignore) return false; } return true;
  }
  function mark(id, cx, cz, w, d) { for (let x = cx; x < cx + w; x++) for (let z = cz; z < cz + d; z++) occ.set(key(x, z), id); }
  function unmark(id) { for (const [k, v] of occ) if (v === id) occ.delete(k); }
  function nearestFree(cx, cz, w, d) { let best = null, bd = 1e9; for (let x = 0; x <= N - w; x++) for (let z = 0; z <= N - d; z++) { const e = Math.hypot(x - cx, z - cz); if (e < bd && isFree(x, z, w, d)) { bd = e; best = [x, z]; } } return best; }
  function posOf(id) { if (isItem(id)) return itemFind(id); return SIZE[id] ? GAME.world[id] : GAME.producers[id] && GAME.producers[id].pos; }

  function makeModel(id) {
    if (isItem(id)) return itemModel(id);
    const g = new T.Group(), k = new Kit(), o = { id, g, h: 4 };
    if (TOWN[id]) painted(id === 'house' ? 'ev' : id === 'market' ? 'pazar' : '', 0, () => TOWN[id](k)); else Object.assign(o, painted('tesis', BUILDINGS_DB.findIndex(b => b.id === id), () => FACT[id](k)));
    g.add(k.build()); const bb = new T.Box3().setFromObject(g); o.h = bb.max.y; 
    if (FACT[id]) {
      o.fills = []; for (let i = 0; i < 4; i++) { const f = new Kit(); crate(f, 2.45, .06 + (i % 2) * .42, -.15 + (i >> 1) * .75 - .2, Math.PI / 2, o.fill, .85); const m = f.build(); m.visible = false; g.add(m); o.fills.push(m); }
      const a = new Kit(); lampPost(a, -2.7, .3); lampPost(a, 2.7, 2.7); o.lv5 = a.build();
      const b = new Kit(); b.add(G.cyl(.34, .42, .5, 28), M.stone, 0xffffff, -2.45, .3, -2.4 + 5); b.add(berryGeo(28), M.gold, 0xffc94a, -2.45, 1.02, 2.6, 0, 0, 0, .5); o.lv10 = b.build(); o.lv5.visible = o.lv10.visible = false; g.add(o.lv5, o.lv10);
      const s = new Kit(); for (const x of [-2.75, 0, 2.75]) for (const z of [-2.75, 2.45]) s.add(G.cyl(.05, .05, 4.2, 8), M.wood, 0xd6a765, x, 2.1, z); for (const y of [1.4, 2.8, 4]) { for (const z of [-2.75, 2.45]) { s.add(G.cyl(.04, .04, 5.6, 8), M.wood, 0xd6a765, 0, y, z, 0, 0, Math.PI / 2); s.add(G.box(5.6, .06, .55, .02), M.wood, 0xc99a5e, 0, y + .05, z + (z > 0 ? -.2 : .2)); } for (const x of [-2.75, 2.75]) s.add(G.cyl(.04, .04, 5.3, 8), M.wood, 0xd6a765, x, y, -.15, Math.PI / 2); } o.scaf = s.build(); o.scaf.visible = false; g.add(o.scaf);
    }
    if (id === 'market') { o.people = PEOPLE.map((p, i) => { const q = new Kit(); person(q, p); const m = q.build(); m.position.set(i < 5 ? -3.7 + i * 1.7 : -2.8 + (i - 5) * 3.4, .06, i < 5 ? 1.1 + (i % 2) * .6 : 2.45); m.rotation.y = i % 2 ? .5 - (i % 3) * .4 : Math.PI + .5; m.scale.setScalar(1.05); g.add(m); return m; }); const s = new Kit(); person(s, { shirt: 0xf3f0e8, pants: 0x4a4f5c, apron: 0xd9363e, hat: 0xe9cf8a }); const m = s.build(); m.position.set(-3.2, .06, -1.35); g.add(m); const s2 = new Kit(); person(s2, { shirt: 0x5f9a4a, pants: 0x4a4f5c, apron: 0xfff6ea, hair: 0x8a4a22 }); const m2 = s2.build(); m2.position.set(.2, .06, -1.35); g.add(m2); }
    return o;
  }
  function placeObj(id) {
    const o = objs[id] || (objs[id] = makeModel(id)), p = posOf(id), [w, d] = rot(id, p.r), [x, z] = center(p.cx, p.cz, w, d);
    unmark(id); mark(id, p.cx, p.cz, w, d); o.g.position.set(x, 0, z); o.g.rotation.y = p.r * Math.PI / 2; if (!o.g.parent) scene.add(o.g);
    o.x = x; o.z = z; o.box = new T.Box3(new T.Vector3(x - w + .15, 0, z - d + .15), new T.Vector3(x + w - .15, Math.min(o.h, 3.6), z + d - .15));
  }
  // Kayıttan dünyayı kur; konumu olmayan eski kayıtlar için otomatik yerleştir
  function load() {
    blocked = new Set(); for (let x = 0; x < N; x++) for (let z = 0; z < N; z++) { const [X, Z] = center(x, z, 1, 1); if (Math.abs(Z - roadZ(X)) < 2.9 || (Math.abs(X - STOP - 1.5) < 3.2 && Math.abs(Z - roadZ(STOP) + 3.1) < 1.3)) blocked.add(key(x, z)); }
    GAME.areaLvl = clamp(Math.max(GAME.areaLvl | 0, farmLevelFor(GAME.xp)), 1, FARM_AREAS.length); area = FARM_AREAS[GAME.areaLvl - 1].alan.slice(); const room = (x, z, w, d) => { let f; while (!(f = nearestFree(x, z, w, d)) && GAME.areaLvl < FARM_AREAS.length) area = FARM_AREAS[GAME.areaLvl++].alan.slice(); return f; };
    GAME.world = Object.assign({}, GAME.world); delete GAME.world.office; const okPos = p => p && Number.isInteger(p.cx) && Number.isInteger(p.cz);
    GAME.farm.length = Math.min(GAME.farm.length, Math.max(1, GAME.totalCells));
    const all = Object.keys(SIZE).concat(BUILDINGS_DB.map(b => b.id).filter(id => GAME.producers[id])), wait = [];
    for (const id of all) { let p = posOf(id); if (SIZE[id] && !okPos(p)) p = GAME.world[id] = { ...START[id] }; if (okPos(p)) { p.r = p.r | 0; const [w, d] = rot(id, p.r); if (isFree(p.cx, p.cz, w, d)) { placeObj(id); continue; } } wait.push(id); }
    GAME.farm.forEach((t, i) => { if (okPos(t) && isFree(t.cx, t.cz, 1, 1)) mark(i, t.cx, t.cz, 1, 1); else delete t.cx; });
    const spots = [[10, 17], [6, 12], [23, 15], [6, 8], [24, 7], [17, 4]];
    wait.forEach((id, n) => { const s = spots[n % 6], f = room(s[0], s[1], ...sizeOf(id)), p = { cx: f[0], cz: f[1], r: 0 }; if (SIZE[id]) GAME.world[id] = p; else GAME.producers[id].pos = p; placeObj(id); });
    for (let i = 0; i < GAME.totalCells; i++) { const t = GAME.farm[i]; if (t && t.cx === undefined) { const f = room(15, 14, 1, 1); t.cx = f[0]; t.cz = f[1]; mark(i, t.cx, t.cz, 1, 1); } }
    loadItems(); loadObs(); drawArea(); dressFarmer(); { const h = objs.house, [cx, cz] = cellOf(h.x, h.z + 5), f = nearestFree(cx, cz, 1, 1); if (f) [me.x, me.z] = center(f[0], f[1], 1, 1); }
    if (merchantOpen() && merchantState === 'here') { cartX = STOP; cartPhase = 'here'; }
    refreshGrass(); const t0 = GAME.farm[0], [x, z] = center(t0.cx, t0.cz, 1, 1); Object.assign(cam, { x: x + 1, z: z + 2, tx: x + 1, tz: z + 2 }); ready = true;
  }

  // ---------- PARÇACIKLAR ----------
  let parts, partData = [], smokeS = [];
  function makeFx() {
    parts = inst(paintGeo(G.sph(.06, 8), 0xffffff), M.matte, 140, false); for (let i = 0; i < 140; i++) { partData.push({ l: 0 }); parts.setColorAt(i, C(0xffffff)); }
    const tx = new T.CanvasTexture(leafCanvas(64, (g) => { const r = g.createRadialGradient(32, 32, 2, 32, 32, 31); r.addColorStop(0, 'rgba(255,255,255,.75)'); r.addColorStop(1, 'rgba(255,255,255,0)'); g.fillStyle = r; g.fillRect(0, 0, 64, 64); }));
    for (let i = 0; i < 36; i++) { const s = new T.Sprite(new T.SpriteMaterial({ map: tx, transparent: true, depthWrite: false, opacity: 0, color: 0xf6f2ec })); s.visible = false; scene.add(s); smokeS.push({ s, l: 0 }); }
  }
  let pi = 0; function burst(x, z, cols, n, R = .4) { for (let i = 0; i < n; i++) { const p = partData[pi = (pi + 1) % 140], a = Math.random() * 6.28, v = .6 + Math.random() * 1.6; Object.assign(p, { l: .75, x: x + Math.cos(a) * R, y: .25, z: z + Math.sin(a) * R, vx: Math.cos(a) * v, vy: 2.2 + Math.random() * 1.8, vz: Math.sin(a) * v, s: .7 + Math.random() }); parts.setColorAt(pi, _c.set(cols[i % cols.length])); } parts.instanceColor.needsUpdate = true; }
  let smokeT = 0; const bumps = {}, bump = id => { if (objs[id]) bumps[id] = .42; };
  function celebrate(id) { const o = objs[id]; if (!o) return; bump(id); burst(o.x, o.z, [0xffd54f, 0xff5a6e, 0x6ec6ff, 0xa5e06a], 34, 2); for (let i = 0; i < 3; i++) setTimeout(() => firework(o.x + rr(-2, 2), rr(6, 9), o.z + rr(-1, 1), 30, 4.500), i * 260); }
  function stepBump(dt) { for (const id in GAME.producers) { const o = objs[id], d = GAME.producers[id]; if (!o || !o.g) continue; if (o.sc0 === undefined) o.sc0 = o.g.scale.y; const b = bumps[id] > 0 ? bumps[id] : 0, w = !d.upgrading && d.produceEnd > 0 ? Math.sin(uT.value * 9) * .008 : 0, q = b ? Math.sin((1 - b / .42) * Math.PI * 2.5) * (b / .42) * .13 : 0; o.g.scale.set(o.sc0 * (1 + q * .6), o.sc0 * (1 - q + w), o.sc0 * (1 + q * .6)); if (b) bumps[id] -= dt; } const m = objs.market; if (m && bumps.market > 0) { bumps.market -= dt; const b = Math.max(0, bumps.market), q = Math.sin((1 - b / .42) * Math.PI * 2.5) * (b / .42) * .08; m.g.scale.set(1 + q * .5, 1 - q, 1 + q * .5); } }
  // bulut gölgeleri: sahnenin üstünden süzülür
  let cloudP = null; function stepClouds(dt) {
    if (!cloudP) { const cv = document.createElement('canvas'); cv.width = cv.height = 256; const c = cv.getContext('2d'); let sd = 7; const rn = () => (sd = sd * 16807 % 2147483647) / 2147483647; for (let i = 0; i < 9; i++) { const X = rn() * 256, Y = rn() * 256; for (let k = 0; k < 9; k++) { const x = X + (rn() - .5) * 62, y = Y + (rn() - .5) * 34, r = 12 + rn() * 20; for (const a of [-256, 0, 256]) for (const b of [-256, 0, 256]) { if (x + a < -40 || x + a > 296 || y + b < -40 || y + b > 296) continue; const g = c.createRadialGradient(x + a, y + b, 0, x + a, y + b, r); g.addColorStop(0, 'rgba(255,255,255,.4)'); g.addColorStop(1, 'rgba(255,255,255,0)'); c.fillStyle = g; c.fillRect(x + a - r, y + b - r, r * 2, r * 2); } } } const t = new T.CanvasTexture(cv); t.wrapS = t.wrapT = T.RepeatWrapping; t.repeat.set(2.2, 2.2); cloudP = new T.Mesh(new T.PlaneGeometry(260, 260), new T.MeshBasicMaterial({ color: 0x14203a, alphaMap: t, transparent: true, depthWrite: false, depthTest: false, fog: false, opacity: 0 })); cloudP.rotation.x = -Math.PI / 2; cloudP.position.y = 9; cloudP.renderOrder = 50; scene.add(cloudP); }
    const o = cloudP.material.alphaMap.offset; o.x = cam.x / 260 * 2.2 + uT.value * .0045; o.y = -cam.z / 260 * 2.2 + uT.value * .0018; cloudP.position.x = cam.x; cloudP.position.z = cam.z; cloudP.material.opacity = (.2 - seaK[3] * .13) * smooth(17, 30, cam.dist) * (1 - night) * (1 - finK); cloudP.visible = cloudP.material.opacity > .01;
  }
  let introT = 0, introA = null; function intro() { if (inTutorial() || matchMedia('(prefers-reduced-motion: reduce)').matches) return; introT = 2.6; introA = [cam.tdist, cam.tyaw]; }
  function stepFx(dt) {
    let any = false; partData.forEach((p, i) => { if (p.l <= 0) return; any = true; p.l -= dt; p.vy -= 9 * dt; p.x += p.vx * dt; p.y = Math.max(.04, p.y + p.vy * dt); p.z += p.vz * dt; if (p.l <= 0) parts.setMatrixAt(i, ZERO); else setM(parts, i, p.x, p.y, p.z, 0, p.s * Math.min(1, p.l * 4)); }); if (any) parts.instanceMatrix.needsUpdate = true;
    smokeT += dt; if (smokeT > .32) { smokeT = 0; const now = Date.now(); for (const id in GAME.producers) { const o = objs[id], d = GAME.producers[id]; if (!o || !o.smoke || !(d.produceEnd > now)) continue; const f = smokeS.find(q => q.l <= 0); if (!f) break; _v.set(...o.smoke).applyMatrix4(o.g.matrixWorld); f.s.position.copy(_v); f.l = f.L = 2.4; f.vx = .25 + Math.random() * .2; } }
    for (const f of smokeS) if (f.l > 0) { f.l -= dt; const t = 1 - f.l / f.L; f.s.visible = f.l > 0; f.s.position.y += dt * (.9 - t * .3); f.s.position.x += dt * f.vx; f.s.scale.setScalar(.35 + t * 1.5); f.s.material.opacity = .55 * Math.sin(Math.min(1, t * 1.15) * Math.PI); }
  }

  // ---------- KARE (tarla) KÖPRÜSÜ: oyun kodu eski <div> hücresi gibi kullanır ----------
  let hush = false; const proxies = [], lastState = []; const noCls = { add() { }, remove() { }, contains: () => false };
  function cell(i) { return proxies[i] || (proxies[i] = { dataset: { index: i }, classList: noCls, isTile: true, getBoundingClientRect() { const t = GAME.farm[i], [x, z] = center(t.cx, t.cz, 1, 1), a = project(x, .5, z); const s = 26; return { left: a.x - s, right: a.x + s, top: a.y - s, bottom: a.y + s, width: s * 2, height: s * 2 }; } }); }
  const timers = {};
  function tile(i) {
    const t = GAME.farm[i]; if (!t || t.cx === undefined) return; const now = Date.now(), st = t.state, old = lastState[i], [x, z] = center(t.cx, t.cz, 1, 1);
    if (old !== undefined && old !== st) { if (st === 4 || st === 3) pop.set(i, now); if (old === 4 && st === 2) { const c = { dag: 0x8a1030, beyaz: 0xfff0ea, altin: 0xffc93c, yaban: 0xb80d35, inci: 0xff8fb0, ayaz: 0x8fd0f5, mercan: 0xff6a45, bal: 0xf0921a, gece: 0x5a2fa0, hanedan: 0xe01858 }[t.kind] || 0xe53935; burst(x, z, [c, c, 0x66a83a], 12); } else if (old === 1 && st === 2) { if (hush) burst(x, z, [0x7cb342, 0x8a5a34], 7); else cleaning.set(i, now); } else if (old === 5 && st === 2) burst(x, z, [0x7cb342, 0x8a5a34, 0x5d8a2c], 12); else if (st === 3) burst(x, z, [0x7a4e2c, 0x5e3a20], 7); }
    if (old === 1 && (st === 2 || st === 5) && t.hazard !== 'weed' && t.hazard) flee.push({ h: t.hazard, x, z, a: Math.random() * 6.28, t: 0 }); if (st !== 2) cleaning.delete(i); if (old !== st) swings.delete(i);
    if (old !== undefined && old !== st) farmerTile(i, st, old);
    lastState[i] = st; writeTile(i, now); dirtyInst();
    if (st === 5 && !timers[i]) { const e = timers[i] = document.createElement('div'); e.className = 'w-timer'; e.innerHTML = `<span id="timer-${i}">...</span>`; $('labels').appendChild(e); } else if (st !== 5 && timers[i]) { timers[i].remove(); delete timers[i]; }
  }
  function addTile(i) { const t = GAME.farm[i]; mark(i, t.cx, t.cz, 1, 1); lastState[i] = 0; pop.set(i, Date.now()); refreshGrass(); tile(i); }

  // ---------- KAMERA ----------
  let DMAX = 92, finK = 0;
  const cam = { x: 0, z: 0, tx: 0, tz: 0, dist: 34, tdist: 34, yaw: .38, tyaw: .38, vx: 0, vz: 0, offX: 0, offY: 0 }; let ready = false, W = 1, H = 1, DMIN = 11;
  function project(x, y, z) { _v.set(x, y, z).project(camera); return { x: (_v.x * .5 + .5) * W, y: (-_v.y * .5 + .5) * H, behind: _v.z > 1 }; }
  function updateCam(dt) {
    if (introT > 0) { if (ptrs.size || sheetOpenC()) introT = 0; else { introT = Math.max(0, introT - dt); const q = Math.pow(introT / 2.6, 3); cam.dist = cam.tdist = introA[0] + q * 62; cam.yaw = cam.tyaw = introA[1] - q * 1.1; } if (introT <= 0) { cam.tdist = introA[0]; cam.tyaw = introA[1]; } }
    const k = 1 - Math.exp(-dt * 9); if (!ptrs.size) { cam.tx += cam.vx * dt; cam.tz += cam.vz * dt; const f = Math.exp(-dt * 5); cam.vx *= f; cam.vz *= f; }
    cam.tx = clamp(cam.tx, area[0] * CELL - HALF - 2, area[2] * CELL - HALF + 2); cam.tz = clamp(cam.tz, area[1] * CELL - HALF - 2, area[3] * CELL - HALF + 2); cam.x += (cam.tx - cam.x) * k; cam.z += (cam.tz - cam.z) * k; cam.dist += (cam.tdist - cam.dist) * k; cam.yaw += (cam.tyaw - cam.yaw) * k;
    finK += ((fin ? 1 : 0) - finK) * k * .5; const pitch = lerp(lerp(.62, 1.0, smooth(DMIN, 70, cam.dist)), .24, finK), c = Math.cos(pitch) * cam.dist; camera.position.set(cam.x + Math.sin(cam.yaw) * c, Math.sin(pitch) * cam.dist, cam.z + Math.cos(cam.yaw) * c); camera.lookAt(cam.x, .4 + finK * 4.2, cam.z);
    const sh = $('sheet'), op = sh.classList.contains('open'), wide = W >= 900 || W > H * 1.05, ox = op && wide ? sh.offsetWidth / 2 : 0, oy = op && !wide ? (sh.offsetHeight - $('game-header').offsetHeight + 14) / 2 : 0; cam.offX += (ox - cam.offX) * k; cam.offY += (oy - cam.offY) * k;
    camera.setViewOffset(W, H, cam.offX, cam.offY, W, H); camera.updateMatrixWorld();
    scene.fog.near = cam.dist + 38; scene.fog.far = cam.dist + 190; const s = clamp(cam.dist * .62, 14, 52); const sc = sun.shadow.camera; if (Math.abs(sc.right - s) > .5) { sc.left = sc.bottom = -s; sc.right = sc.top = s; sc.updateProjectionMatrix(); }
    const q = s * 2 / sun.shadow.mapSize.x * 8, sx = Math.round(cam.x / q) * q, sz = Math.round(cam.z / q) * q; sun.target.position.set(sx, 0, sz); sun.position.set(sx - 34, 58, sz + 26); sun.target.updateMatrixWorld();
  }
  const sheetOpenC = () => document.body.classList.contains('sheet-open');
  function flyTo(x, z, d) { cam.tx = x; cam.tz = z; cam.vx = cam.vz = 0; if (d) cam.tdist = d; }

  // ---------- DOKUNMA ----------
  const ray = new T.Raycaster(), nd = new T.Vector2(), plane = new T.Plane(new T.Vector3(0, 1, 0), -.12), hitV = new T.Vector3(), ptrs = new Map();
  function setRay(x, y) { nd.set(x / W * 2 - 1, -(y / H) * 2 + 1); ray.setFromCamera(nd, camera); }
  function groundAt(x, y) { setRay(x, y); return ray.ray.intersectPlane(plane, hitV) ? hitV.clone() : null; }
  const obBox = new T.Box3();
  function pick(x, y) {
    const g = groundAt(x, y); let best = g ? g.distanceTo(camera.position) : 1e9, res = null; if (g) { const [cx, cz] = cellOf(g.x, g.z), o = occ.get(key(cx, cz)); if (typeof o === 'number') res = { tile: o }; else if (isOb(o)) res = { ob: obFind(o) }; else if (o) res = { obj: o }; }
    for (const id in objs) { const p = ray.ray.intersectBox(objs[id].box, _s); if (p) { const d = p.distanceTo(camera.position); if (d < best - .01) { best = d; res = { obj: id }; } } }
    for (const o of GAME.obstacles) { const [w, d] = obSize(o), [x, z] = obCenter(o), e = o.t === 'agac' ? .5 : .9; obBox.min.set(x - w * e, 0, z - d * e); obBox.max.set(x + w * e, OBSTACLES_DB[o.t].h, z + d * e); const p = ray.ray.intersectBox(obBox, _s); if (p) { const q = p.distanceTo(camera.position); if (q < best - .01) { best = q; res = { ob: o }; } } }
    if (truck.visible) { const p = ray.ray.intersectBox(truckBox, _s); if (p && p.distanceTo(camera.position) < best) { best = p.distanceTo(camera.position); res = { obj: 'truck' }; } }
    for (const b of [stopBox, cart.visible ? cartBox : null]) if (b) { const p = ray.ray.intersectBox(b, _s); if (p && p.distanceTo(camera.position) < best) { best = p.distanceTo(camera.position); res = { obj: 'merchant' }; } } return res;
  }
  let g0 = null, paint = null, holdT = 0, moved = false, pinch = null;
  const inTutorial = () => GAME.guide < 4;
  function act(i) { if (!paint || paint.seen.has(i)) return; paint.seen.add(i); handleCellClick(i, cell(i)); if ($('custom-modal').classList.contains('open')) paint = null; }
  function bindInput(cv) {
    const two = () => { const [a, b] = [...ptrs.values()]; return { d: Math.hypot(a.x - b.x, a.y - b.y), a: Math.atan2(b.y - a.y, b.x - a.x), x: (a.x + b.x) / 2, y: (a.y + b.y) / 2 }; };
    cv.addEventListener('pointerdown', e => {
      if (!ready) return; try { cv.setPointerCapture(e.pointerId); } catch (_) { } ptrs.set(e.pointerId, { x: e.clientX, y: e.clientY, x0: e.clientX, y0: e.clientY, btn: e.button, t: performance.now() }); cam.vx = cam.vz = 0; clearTimeout(holdT);
      if (ptrs.size === 1) { moved = false; paint = null; g0 = groundAt(e.clientX, e.clientY); const h = pick(e.clientX, e.clientY); if (place && place.kind === 'edit' && !e.button) dragStart(e.clientX, e.clientY, h); if (!place && !e.button && h && h.tile !== undefined) holdT = setTimeout(() => { if (ptrs.size === 1 && !moved) { paint = { seen: new Set() }; haptic('hold'); act(h.tile); } }, 260); } else { moved = true; paint = null; if (place && place.drag) dragEnd(true); pinch = two(); }
    });
    cv.addEventListener('pointermove', e => {
      const p = ptrs.get(e.pointerId); if (!p) { if (place && e.pointerType === 'mouse' && !place.fixed) hoverGhost(e.clientX, e.clientY); return; }
      const dx = e.clientX - p.x, dy = e.clientY - p.y; p.x = e.clientX; p.y = e.clientY;
      if (ptrs.size === 1) {
        if (paint) { const h = pick(p.x, p.y); if (h && h.tile !== undefined) act(h.tile); return; }
        if (!moved && Math.hypot(p.x - p.x0, p.y - p.y0) < 9) return; if (!moved) { moved = true; clearTimeout(holdT); g0 = groundAt(p.x, p.y); if (inTutorial()) return; }
        if (place && place.drag) return dragMove(p.x, p.y);
        if (inTutorial()) return; if (p.btn === 2 || p.btn === 1) { cam.tyaw -= dx * .006; return; }
        // zemini parmağa yapıştır
        const old = groundAt(p.x - dx, p.y - dy), nw = groundAt(p.x, p.y); if (old && nw) { let mx = old.x - nw.x, mz = old.z - nw.z; const l = Math.hypot(mx, mz), m = cam.dist * .2; if (l > m) { mx *= m / l; mz *= m / l; } cam.tx += mx; cam.tz += mz; cam.x += mx * .75; cam.z += mz * .75; const t = performance.now(), q = Math.max(8, t - p.t); p.t = t; cam.vx = lerp(cam.vx, mx / q * 1000, .4); cam.vz = lerp(cam.vz, mz / q * 1000, .4); }
      } else if (ptrs.size === 2 && pinch) { if (inTutorial()) return; const n = two(); cam.tdist = clamp(cam.tdist * pinch.d / Math.max(20, n.d), DMIN, DMAX); let da = n.a - pinch.a; if (da > Math.PI) da -= 6.283; if (da < -Math.PI) da += 6.283; cam.tyaw += da; const s = cam.dist * .0011, cx = Math.cos(cam.yaw), sx = Math.sin(cam.yaw), mx = pinch.x - n.x, my = pinch.y - n.y; cam.tx += (mx * cx + my * sx) * s; cam.tz += (-mx * sx + my * cx) * s; pinch = n; }
    });
    const up = e => { const p = ptrs.get(e.pointerId); if (!p) return; ptrs.delete(e.pointerId); clearTimeout(holdT); if (ptrs.size === 1) { pinch = null; const q = [...ptrs.values()][0]; q.x0 = q.x; q.y0 = q.y; } if (place && place.drag && !ptrs.size) { const cancel = e.type === 'pointercancel'; if (moved || cancel) return dragEnd(cancel); place.drag = null; } if (e.type === 'pointercancel') { paint = null; return; } if (performance.now() - p.t > 90) cam.vx = cam.vz = 0; if (paint) { paint = null; return; } if (!moved && !ptrs.size && p.btn === 0) tap(p.x, p.y); };
    cv.addEventListener('pointerup', up); cv.addEventListener('pointercancel', up); cv.addEventListener('contextmenu', e => e.preventDefault());
    cv.addEventListener('wheel', e => { e.preventDefault(); if (inTutorial()) return; if (e.shiftKey) cam.tyaw += (e.deltaY || e.deltaX) * .0015; else cam.tdist = clamp(cam.tdist * Math.exp(e.deltaY * .0011), DMIN, DMAX); }, { passive: false });
    const keys = { ArrowLeft: [-1, 0], a: [-1, 0], ArrowRight: [1, 0], d: [1, 0], ArrowUp: [0, -1], w: [0, -1], ArrowDown: [0, 1], s: [0, 1] };
    window.addEventListener('keydown', e => { if (e.key === 'Escape') { if (place) cancelPlace(); else { closeOb(); closeSheet(); } return; } if (e.target.tagName === 'INPUT' || inTutorial()) return; if (e.key === 'q') cam.tyaw += .15; if (e.key === 'e') cam.tyaw -= .15; const k = keys[e.key]; if (k) { const s = cam.dist * .07, c = Math.cos(cam.yaw), n = Math.sin(cam.yaw); cam.tx += (k[0] * c + k[1] * n) * s; cam.tz += (-k[0] * n + k[1] * c) * s; } if (e.key === 'r') rotatePlace(); });
  }
  function tap(x, y) {
    if (fin || dlgOpen()) return; if (!place && !inTutorial()) { setRay(x, y); for (const c of crowsA) if (c.st !== 'out') { const b = _v.set(c.x, c.y, c.z); if (ray.ray.distanceSqToPoint(b) < .85) { shoo(c, 'sen'); return haptic('hold'); } } if (vis && vis.st !== 'out' && ray.ray.distanceSqToPoint(_v.set(vis.x, .9, vis.z)) < 1) return openVisit(); { const q = lifeHit(); if (q) { closeOb(); return lifeTap(q); } } if (me && !farmerOnTile() && ray.ray.distanceSqToPoint(_v.set(me.x, .95, me.z)) < .42) { closeOb(); return openWear(); } for (const a of actors) if (a.t.slice(0, 3) === 'cat' && ray.ray.distanceSqToPoint(_v.set(a.x, .4, a.z)) < .22) { closeOb(); return openCat(a.it.id); } { let bt = '', bd = .5; for (const t in crew) if (crew[t].g.visible) { const c = crew[t], d = Math.min(ray.ray.distanceSqToPoint(_v.set(c.x, .6, c.z)), ray.ray.distanceSqToPoint(_v.set(c.x, 1.3, c.z))); if (d < bd) { bd = d; bt = t; } } if (bt) { closeOb(); const c = crew[bt]; flyTo(c.x, c.z, clamp(cam.tdist, 16, 26)); return openWorker(bt); } } for (const n in staffG) if (staffG[n].g.visible && ray.ray.distanceSqToPoint(_v.set(staffG[n].x, .95, staffG[n].z)) < .34) { closeOb(); return openWorker(n.slice(0, -1) + '_' + n.slice(-1)); } }
    const h = pick(x, y); if (place) return tapPlace(x, y, h);
    if (document.querySelector('.header-dropdown.visible')) return;
    const was = obSel; closeOb(); { const c = h && h.tile !== undefined && crowsA.find(c => c.tile === h.tile && c.st === 'eat'); if (c) return shoo(c, 'sen'); } if (h && h.tile !== undefined) { closeSheet(); return handleCellClick(h.tile, cell(h.tile)); }
    if (inTutorial()) return; if (h && h.ob) return digAt(h.ob); if (h) return openObj(h.obj); const so = $('sheet').classList.contains('open'); closeSheet(); if (!so && !was) { const g = groundAt(x, y); if (g && inArea(...cellOf(g.x, g.z))) { dig = null; farmerTo(g.x, g.z); burst(g.x, g.z, [0xfff3c4, 0xffffff], 5, .1); } }
  }
  const VIEW = { market: 'orders', tree: 'skills', house: 'settings', merchant: 'merchant', truck: 'truck' };
  let focus = null;
  function openObj(id) { closeOb(); if (isItem(id)) { closeSheet(); const o = objs[id]; return tapItem(itemFind(id), { getBoundingClientRect: () => { const a = project(o.x, 1.4, o.z); return { left: a.x - 30, top: a.y }; } }); } const o = id === 'truck' ? { x: TRX, z: roadZ(TRX) } : id === 'merchant' ? { x: STOP + 1, z: roadZ(STOP) - 1 } : objs[id]; focus = VIEW[id] ? null : id; flyTo(o.x, o.z, W < H ? clamp(cam.tdist, 34, 42) : clamp(cam.tdist, 22, 32)); switchView(VIEW[id] || 'production'); }
  function closeSheet() { if ($('sheet').classList.contains('open')) switchView('farm'); }

  // ---------- YERLEŞTİRME / TAŞIMA ----------
  let place = null, grid, pad, ghostTile;
  function makeGhost() {
    const pts = []; for (let i = 0; i <= N; i++) { const a = i * CELL - HALF; pts.push(a, 0, -HALF, a, 0, HALF, -HALF, 0, a, HALF, 0, a); } const g = new T.BufferGeometry(); g.setAttribute('position', new T.Float32BufferAttribute(pts, 3)); grid = new T.LineSegments(g, new T.LineBasicMaterial({ color: 0xffffff, transparent: true, opacity: .38, depthWrite: false })); grid.position.y = .06; grid.visible = false; scene.add(grid);
    pad = new T.Mesh(new T.PlaneGeometry(1, 1).rotateX(-Math.PI / 2), new T.MeshBasicMaterial({ color: 0x66dd55, transparent: true, opacity: .55, depthWrite: false })); pad.renderOrder = 3; pad.position.y = .1; pad.visible = false; scene.add(pad);
    pads = new T.InstancedMesh(pad.geometry, pad.material.clone(), MAX_TILES); pads.renderOrder = 3; pads.material.depthTest = false; pads.frustumCulled = false; pads.visible = false; scene.add(pads); rangePad = new T.Mesh(pad.geometry, new T.MeshBasicMaterial({ color: 0xffe082, transparent: true, opacity: .3, depthWrite: false, depthTest: false })); rangePad.renderOrder = 2; rangePad.visible = false; scene.add(rangePad);
    ghostTile = new T.Mesh(F.bed.geometry, M.soil); ghostTile.visible = false; scene.add(ghostTile);
  }
  let pads, rangePad; const undo = [];
  function setPlace(p) { // p: {kind:'land'} | {kind:'build', id} | {kind:'edit', group, sel, drag}
    closeSheet(); closeOb(); place = p; grid.visible = true; document.body.classList.add('placing'); cam.tdist = Math.max(cam.tdist, W < H ? 36 : 28);
    if (p.kind === 'build') { const [w, d] = rot(p.id, p.r), [cx, cz] = cellOf(cam.tx, cam.tz), f = nearestFree(clamp(cx - (w >> 1), 0, N), clamp(cz - (d >> 1), 0, N), w, d); if (!f) { endPlace(); playSystemBeep('error'); showModal('Yer Yok', '<p>Bu tesis için boş yer kalmadı. Bir engeli kaldır, düzeni değiştir veya seviye atlayıp araziyi genişlet.</p>'); return; } p.cx = f[0]; p.cz = f[1]; const [x, z] = center(p.cx, p.cz, w, d); flyTo(x, z); p.model = makeModel(p.id); scene.add(p.model.g); }
    syncGhost(); placeUI();
  }
  const ghostSize = () => place.kind === 'land' ? [1, 1] : rot(place.id, place.r || 0);
  function syncGhost() {
    const p = place; if (!p || p.kind === 'edit' || p.cx === undefined) { pad.visible = ghostTile.visible = false; return; }
    const [w, d] = ghostSize(), [x, z] = center(p.cx, p.cz, w, d); p.ok = isFree(p.cx, p.cz, w, d); pad.visible = true; pad.position.set(x, .3, z); pad.scale.set(w * CELL + .1, 1, d * CELL + .1); pad.material.color.set(p.ok ? 0x66dd55 : 0xe5483d);
    ghostTile.visible = p.kind === 'land'; ghostTile.position.set(x, .08, z); if (p.model) { p.model.g.position.set(x, .25, z); p.model.g.rotation.y = (p.r || 0) * Math.PI / 2; }
    const b = $('place-ok'); if (b) b.disabled = !p.ok;
  }
  function moveGhost(x, y) { const g = groundAt(x, y); if (!g) return; const [w, d] = ghostSize(); place.cx = clamp(Math.round((g.x + HALF) / CELL - w / 2), 0, N - w); place.cz = clamp(Math.round((g.z + HALF) / CELL - d / 2), 0, N - d); syncGhost(); }
  function hoverGhost(x, y) { if (place.kind === 'land') moveGhost(x, y); }

  // seçim: [{tile}|{id}] ; grup modunda bitişik bütün araziler birlikte
  const itemPos = it => it.tile !== undefined ? { cx: GAME.farm[it.tile].cx, cz: GAME.farm[it.tile].cz, r: 0 } : posOf(it.id), itemKey = it => it.tile !== undefined ? it.tile : it.id, itemSize = (it, r) => it.tile !== undefined ? [1, 1] : rot(it.id, r === undefined ? itemPos(it).r : r);
  function selectAt(h) {
    if (!h || h.ob || h.obj === 'merchant' || h.obj === 'truck') return null; if (h.obj) return [{ id: h.obj }]; if (!place.group) return [{ tile: h.tile }];
    const seen = new Set([h.tile]), q = [h.tile]; while (q.length) { const t = GAME.farm[q.pop()]; for (const [a, b] of [[1, 0], [-1, 0], [0, 1], [0, -1]]) { const o = occ.get(key(t.cx + a, t.cz + b)); if (typeof o === 'number' && !seen.has(o)) { seen.add(o); q.push(o); } } } return [...seen].map(tile => ({ tile }));
  }
  function fits(sel, dx, dz, r) { const own = new Set(sel.map(itemKey)); return sel.every(it => { const p = itemPos(it), [w, d] = itemSize(it, r); for (let x = p.cx + dx; x < p.cx + dx + w; x++) for (let z = p.cz + dz; z < p.cz + dz + d; z++) { if (!inArea(x, z) || blocked.has(key(x, z))) return false; const o = occ.get(key(x, z)); if (o !== undefined && !own.has(o)) return false; } return true; }); }
  function showSel(dx = 0, dz = 0) {
    const sel = place && place.kind === 'edit' && place.sel; shift.clear(); if (!sel) { pads.visible = false; return; } const ok = fits(sel, dx, dz), now = Date.now(); let n = 0;
    for (const it of sel) { const p = itemPos(it), [w, d] = itemSize(it), [x, z] = center(p.cx + dx, p.cz + dz, w, d); _m.compose(_v.set(x, it.id ? .13 : .55, z), _q.identity(), _s.set(w * CELL, 1, d * CELL)); pads.setMatrixAt(n++, _m); if (it.id) { objs[it.id].g.position.set(x, dx || dz ? .3 : 0, z); } else if (dx || dz) shift.set(it.tile, [dx, dz]); }
    pads.count = n; pads.visible = true; pads.instanceMatrix.needsUpdate = true; pads.material.color.set(ok ? 0x66dd55 : 0xe5483d); for (const it of sel) if (it.tile !== undefined) writeTile(it.tile, now); dirtyInst(); return ok;
  }
  function applyPos(list) { // [{it, cx, cz, r}]
    for (const e of list) unmark(itemKey(e.it)); for (const e of list) { if (e.it.tile !== undefined) { const t = GAME.farm[e.it.tile]; t.cx = e.cx; t.cz = e.cz; mark(e.it.tile, e.cx, e.cz, 1, 1); } else { Object.assign(posOf(e.it.id), { cx: e.cx, cz: e.cz, r: e.r }); placeObj(e.it.id); } }
    shift.clear(); refreshGrass(); showSel(); const now = Date.now(); for (const e of list) if (e.it.tile !== undefined) writeTile(e.it.tile, now); dirtyInst(); saveGame(); placeUI();
  }
  const snap = sel => sel.map(it => ({ it, ...itemPos(it) }));
  function moveSel(dx, dz) { const p = place; if ((!dx && !dz) || !fits(p.sel, dx, dz)) { if (dx || dz) playSystemBeep('error'); showSel(); return; } const old = snap(p.sel); undo.push(old); applyPos(old.map(e => ({ ...e, cx: e.cx + dx, cz: e.cz + dz }))); playSystemBeep('normal'); }
  function undoMove() { if (!undo.length) return playSystemBeep('error'); const u = undo.pop(); place.sel = u.map(e => e.it); applyPos(u); playSystemBeep('click'); }
  function toggleGroup() { place.group = !place.group; place.sel = null; showSel(); placeUI(); playSystemBeep('click'); }
  // sürükleme
  function dragStart(x, y, h) { const p = place, sel = p.sel && h && p.sel.some(it => itemKey(it) === (h.tile !== undefined ? h.tile : h.obj)) ? p.sel : selectAt(h); if (!sel) return false; p.sel = sel; p.drag = { g: groundAt(x, y), dx: 0, dz: 0, x, y }; showSel(); placeUI(); return true; }
  function dragMove(x, y) { const D = place.drag, g = groundAt(x, y); D.x = x; D.y = y; if (!g || !D.g) return; const dx = Math.round((g.x - D.g.x) / CELL), dz = Math.round((g.z - D.g.z) / CELL); if (dx !== D.dx || dz !== D.dz) { D.dx = dx; D.dz = dz; showSel(dx, dz); } }
  function dragEnd(cancel) { const D = place && place.drag; if (!D) return; place.drag = null; if (cancel) showSel(); else moveSel(D.dx, D.dz); placeUI(); }
  function edgePan(dt) { const D = place && place.drag; if (!D) return; const m = 56, ex = D.x < m ? -1 : D.x > W - m ? 1 : 0, ey = D.y < 150 ? -1 : D.y > H - 150 ? 1 : 0; if (!moved || (!ex && !ey)) return; const s = cam.dist * .45 * dt, c = Math.cos(cam.yaw), n = Math.sin(cam.yaw); cam.tx += (ex * c + ey * n) * s; cam.tz += (-ex * n + ey * c) * s; dragMove(D.x, D.y); }

  function tapPlace(x, y, h) {
    const p = place; if (p.kind === 'edit') {
      const sel = selectAt(h); if (sel) { p.sel = sel; showSel(); playSystemBeep('click'); return placeUI(); }
      if (p.sel && !h) { const g = groundAt(x, y); if (!g) return; const [cx, cz] = cellOf(g.x, g.z), a = p.sel.length > 1 ? itemPos(p.sel[p.sel.length >> 1]) : itemPos(p.sel[0]), [w, d] = itemSize(p.sel[0]); moveSel(cx - a.cx - (w >> 1), cz - a.cz - (d >> 1)); } return;
    }
    moveGhost(x, y); placeUI(); if (!p.ok && !inArea(p.cx, p.cz)) $('place-msg').innerHTML = 'Burası henüz kapalı. Seviye atladıkça arazin genişler.'; else if (!p.ok) { const [w, d] = ghostSize(); let b = null; for (let i = 0; i < w; i++) for (let j = 0; j < d; j++) { const v = occ.get(key(p.cx + i, p.cz + j)); if (isOb(v)) b = b || obFind(v); } if (b) $('place-msg').innerHTML = `Burada bir engel var: <b>${OBSTACLES_DB[b.t].name}</b>. Önce onu kaldır.`; }
    if (p.kind === 'land') { if (!p.ok) return playSystemBeep('error'); const c0 = GAME.totalCells; buyLand(p.cx, p.cz); if (GAME.totalCells > c0) p.n = (p.n || 0) + 1; if (place) { pad.visible = ghostTile.visible = false; if (GAME.totalCells >= getMaxLand() || GAME.money < landCost) endPlace(); else placeUI(); } } else if (p.chain && p.ok) confirmPlace(); else playSystemBeep(p.ok ? 'click' : 'error');
  }
  function confirmPlace() {
    const p = place; if (!p || p.kind !== 'build' || !p.ok) return playSystemBeep('error'); const pos = { cx: p.cx, cz: p.cz, r: p.r || 0 };
    if (isItem(p.id)) { const cost = itemCost(typeOf(p.id)), it = buyItem(typeOf(p.id), pos); if (!it) return; if (p.chain) (p.done = p.done || []).push([it, cost]); const id = 'it:' + it.id; if (!p.chain) { scene.remove(p.model.g); p.model = null; endPlace(); } placeObj(id); refreshGrass(); syncActors(); const o = objs[id]; burst(o.x, o.z, [0xd8c6a0, 0xffffff, 0x8bc34a], 10); if (p.chain) { syncGhost(); placeUI(); } return; }
    objs[p.id] = p.model; p.model = null; endPlace(); buildBuilding(p.id, pos);
    if (GAME.producers[p.id]) { placeObj(p.id); refreshGrass(); burst(objs[p.id].x, objs[p.id].z + 2.5, [0xd8c6a0, 0xffffff], 30); } else { scene.remove(objs[p.id].g); delete objs[p.id]; }
  }
  function rotatePlace() {
    const p = place; if (!p) return; if (p.kind === 'build') { const [a, b] = ghostSize(); p.r = (p.r + 1) % 4; const [w, d] = ghostSize(); p.cx = clamp(p.cx + ((a - w) >> 1), 0, N - w); p.cz = clamp(p.cz + ((b - d) >> 1), 0, N - d); playSystemBeep('click'); return syncGhost(); }
    if (p.kind !== 'edit' || !p.sel || !p.sel[0].id) return; const it = p.sel[0], q = itemPos(it), r = (q.r + 1) % 4;
    for (const [dx, dz] of [[0, 0], [1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [-1, -1], [1, -1], [-1, 1], [2, 0], [0, 2], [-2, 0], [0, -2]]) if (fits(p.sel, dx, dz, r)) { undo.push(snap(p.sel)); applyPos([{ it, cx: q.cx + dx, cz: q.cz + dz, r }]); return playSystemBeep('click'); } playSystemBeep('error');
  }
  function undoPlace() { const p = place, u = p && p.done && p.done.pop(); if (!u) return playSystemBeep('error'); const k = GAME.items.indexOf(u[0]); if (k >= 0) { GAME.items.splice(k, 1); dropItem('it:' + u[0].id); GAME.money += u[1]; toast(`<b>Geri alındı</b>+${fmtN(u[1])} altın iade`); } playSystemBeep('click'); updateUI(); saveGame(); syncGhost(); placeUI(); }
  function cancelPlace() { if (!place) return; if (place.drag) dragEnd(true); if (place.model) scene.remove(place.model.g); endPlace(); }
  function endPlace() { place = null; undo.length = 0; showSel(); grid.visible = pad.visible = ghostTile.visible = false; document.body.classList.remove('placing'); }
  function placeUI() {
    const p = place; if (!p) return; const nameOf = id => NAMES[id] || (isItem(id) && ITEMS_DB[typeOf(id)].name) || BUILDINGS_DB.find(b => b.id === id).name, B = (t, f, c = '', x = '') => `<button class="pb ${c}" ${x} onclick="World.${f}()">${t}</button>`;
    if (p.kind === 'edit') { const s = p.sel; $('place-msg').innerHTML = `<b>Düzenleme modu</b><br>${!s ? 'Arazi veya yapıyı sürükleyip taşı' : s[0].id ? nameOf(s[0].id) + ' seçili' : s.length > 1 ? s.length + ' arazi seçili' : 'Arazi seçili'}`; $('place-btns').innerHTML = (s && s[0].id ? B('Çevir', 'rotatePlace') : B(p.group ? 'Grup taşı' : 'Tek tek taşı', 'toggleGroup', p.group ? 'on' : '')) + (s && s[0].id && isItem(s[0].id) ? B('Kaldır', 'removeSel', 'no') : '') + B('Geri al', 'undoMove', '', undo.length ? '' : 'disabled') + B('Bitti', 'cancelPlace', 'ok'); return; }
    $('place-msg').innerHTML = p.kind === 'land' ? `Araziyi kurmak istediğin yere dokun <b>${fmtN(landCost)}${COIN}</b>` : p.chain ? (itemBlock(typeOf(p.id)) || GAME.money < itemCost(typeOf(p.id)) ? `<b>${nameOf(p.id)}</b>: ${itemBlock(typeOf(p.id)) ? 'daha fazla koyamazsın' : 'altının yetmiyor'}` : `<b>${nameOf(p.id)}</b>: koymak istediğin yerlere dokun <b>${fmtN(itemCost(typeOf(p.id)))}${COIN}</b>`) + `<small class="pm">${p.done && p.done.length ? `${p.done.length} tane koydun. Yanlış olduysa geri al, parası döner.` : 'Dokunmadan altın harcanmaz'}</small>` : `<b>${nameOf(p.id)}</b>: yerini seç, sonra onayla`;
    $('place-btns').innerHTML = p.kind === 'land' ? (p.n ? B('Bitti', 'cancelPlace', 'ok') : B('Vazgeç', 'cancelPlace', 'no')) : p.chain ? B('Çevir', 'rotatePlace') + (p.done && p.done.length ? B('Geri al', 'undoPlace') + B('Bitti', 'cancelPlace', 'ok') : B('Vazgeç', 'cancelPlace', 'no')) : B('Çevir', 'rotatePlace') + B('Buraya Kur', 'confirmPlace', 'ok', 'id="place-ok"' + (p.ok ? '' : ' disabled')) + B('Vazgeç', 'cancelPlace', 'no');
  }
  function startLand() { if (GAME.totalCells >= getMaxLand()) { playSystemBeep('error'); return showLandLimitInfo(); } if (GAME.money < landCost) return playSystemBeep('error'); playSystemBeep('click'); setPlace({ kind: 'land' }); }
  function startBuild(id) { playSystemBeep('click'); setPlace({ kind: 'build', id, r: 0, chain: isItem(id) && !!ITEMS_DB[typeOf(id)].chain }); }
  function startEdit() { playSystemBeep('click'); undo.length = 0; setPlace({ kind: 'edit', group: false, sel: null }); }
  function startMove(id) { startEdit(); place.sel = [{ id }]; showSel(); placeUI(); flyTo(objs[id].x, objs[id].z); }

  // ---------- TÜCCAR ----------
  const STOP = -4; let stopBox, cartBox = new T.Box3(), cartX = -95, cartPhase = 'gone', cartV = 0;
  function makeStop() {
    const z = roadZ(STOP) - 3.1, k = new Kit(); k.add(G.cyl(.07, .09, 2.5, 14), M.wood, 0x8a5a30, 0, 1.25, 0); signBoard(k, 0, 2.2, .06, 1.5, .8, 0xb5432f); k.add(G.tor(.2, .045, 24), M.wood, 0x8a5a30, .28, 2.08, .16); k.add(new T.CylinderGeometry(.3, .3, .5, 20, 1, false, 0, Math.PI), M.cloth, 0xdd3b3b, .28, 2.22, .14, 0, 0, Math.PI / 2, 1, 1, .12); k.add(G.box(1.5, .1, .5, .03), M.wood, 0xb98048, 1.7, .5, .1); for (const x of [1.1, 2.3]) k.add(G.box(.1, .5, .45, .02), M.wood, 0x8a5a30, x, .25, .1); pot(k, -.9, .1, .8, [0xe53950, 0xffffff]); lampPost(k, 2.9, 0);
    const g = k.build(); g.position.set(STOP + .5, 0, z); scene.add(g); stopBox = new T.Box3(new T.Vector3(STOP - .7, 0, z - .6), new T.Vector3(STOP + 3.6, 2.7, z + .8));
  }
  const merchantOpen = () => GAME.rank >= 1 && !!GAME.producers.milk_factory;
  function stepCart(dt) {
    const left = (nextMerchantTime - Date.now()) / 1000, here = merchantOpen() && merchantState === 'here', A = -78, Bx = 84, LEAD = 13; let v = 0;
    if (cartPhase === 'gone') { if (here) { cartPhase = 'in'; cartX = A + 40; } else if (merchantOpen() && left < LEAD) { cartPhase = 'in'; cartX = A; } }
    if (cartPhase === 'in') { const d = STOP - cartX, t = here ? 2.2 : Math.max(.6, left); v = clamp(d / t, 0, 26); v = Math.min(v, d * 1.6 + .4); cartX += v * dt; if (d < .05) { cartPhase = 'here'; } }
    if (cartPhase === 'here' && !here && !(merchantOpen() && left < LEAD)) { cartPhase = 'out'; cartV = 0; }
    if (cartPhase === 'out') { cartV = Math.min(7, cartV + dt * 2.5); v = cartV; cartX += v * dt; if (cartX > Bx || here) { if (here) { cartPhase = 'in'; cartX = A + 40; } else cartPhase = 'gone'; } }
    cart.visible = cartPhase !== 'gone'; if (!cart.visible) return; const x = cartX, z = roadZ(x), s = 2.6 * .055 * Math.cos(x * .055 + .4); cart.position.set(x, hillH(x, z) + .03 + Math.abs(Math.sin(x * 2)) * .02 * Math.min(1, v), z - .7); cart.rotation.y = -Math.atan(s);
    wheels.forEach(w => { w.rotation.z -= v * dt / .57; }); const g = Math.min(1, v / 2) * .55, ph = x * 2.1; legs.forEach((l, i) => { l.rotation.z = Math.sin(ph + (i === 0 || i === 3 ? 0 : Math.PI)) * g; }); cartBox.min.set(x - 1.8, 0, z - 1); cartBox.max.set(x + 4, 2.7, z + 1);
  }

  // ---------- ETİKETLER ----------
  const labels = {}, notif = {}, NOTE = { market: 'nav-orders', tree: 'nav-skills', merchant: 'nav-merchant' };
  function label(id) { if (labels[id]) return labels[id]; const e = document.createElement('div'); e.className = 'w-label'; e.innerHTML = '<b></b><small></small><i><s></s></i>'; $('labels').appendChild(e); return labels[id] = { e, b: e.children[0], s: e.children[1], bar: e.children[2], fill: e.children[2].firstChild, bub: [] }; }
  function put(e, x, y, z, s = 1) { const p = project(x, y, z); if (p.behind || p.x < -90 || p.x > W + 90 || p.y < hdrH || p.y > H + 40) { e.style.display = 'none'; return; } e.style.display = ''; e.style.transform = `translate(${p.x.toFixed(1)}px,${p.y.toFixed(1)}px) translate(-50%,-100%) scale(${s.toFixed(2)})`; }
  let hdrH = 20; let labT = 0; const setTxt = (n, v) => { if (n.textContent !== v) n.textContent = v; };
  const mmss = s => { s = Math.max(0, Math.ceil(s)); return Math.floor(s / 60) + ':' + ('0' + s % 60).slice(-2); };
  function stepLabels(dt) {
    const s = clamp(40 / cam.dist, .84, 1), now = Date.now(); labT -= dt; $('labels').classList.toggle('far', cam.dist > 60); const slow = labT <= 0; if (slow) { labT = .2; hdrH = fin ? 20 : $('game-header').offsetHeight + 14; }
    for (const id in objs) {
      const o = objs[id]; if (isItem(id)) { itemLabel(id, o, s, slow); continue; } const L = label(id), t = SIZE[id]; if (!o.g.parent) { L.e.style.display = 'none'; continue; } put(L.e, o.g.position.x, Math.min(o.h, 5.4) + .4, o.g.position.z, s);
      if (slow) {
        let sub = '', pct = -1, note = !!notif[NOTE[id]]; const d = GAME.producers[id];
        if (id === 'market') sub = stallSub(); else if (id === 'tree') sub = 'Beceriler'; else if (id === 'house') sub = 'Ayarlar';
        else if (d) { note = false; if (d.upgrading) { sub = 'Tadilat ' + mmss((d.upgradeEnd - now) / 1000); pct = 1 - (d.upgradeEnd - now) / d.upgradeTotal; } else if (d.produceEnd > now) { sub = `Sv.${d.level}  Depo ${d.storage}/${d.maxStorage}`; const b = BUILDINGS_DB.find(q => q.id === id); const tm = d.produceMs || b.baseTime; pct = 1 - (d.produceEnd - now) / tm; } else sub = `Sv.${d.level}  Depo ${d.storage}/${d.maxStorage}`;
          o.scaf.visible = !!d.upgrading; o.lv5.visible = d.level >= 5; o.lv10.visible = d.level >= 10; o.fills.forEach((f, i) => { f.visible = d.storage > i * d.maxStorage / 4; }); }
        if (d || id === 'market') {
          const off = place || inTutorial() || fin; if (!L.pops) { L.pops = document.createElement('div'); L.pops.className = 'w-pops'; L.e.appendChild(L.pops); for (const k of ['pop', 'mk']) { const b = L[k] = document.createElement('button'); b.className = 'w-pop'; b.style.display = 'none'; L.pops.appendChild(b); } L.pop.onclick = e => { e.stopPropagation(); if (d) popTap(id, L.pop); else tillTap(L.pop); labT = 0; }; L.mk.onclick = e => { e.stopPropagation(); makeTap(id); labT = 0; }; }
          const up = (b, st, key, html, aria) => { const pk = st && st + key(); if (b.pk !== pk) { b.pk = pk; b.style.display = st ? '' : 'none'; const cn = 'w-pop ' + st; if (b.className !== cn) b.className = cn; if (st) { b.innerHTML = html(); b.setAttribute('aria-label', aria()); } } };
          const st = off ? '' : d ? popState(id) : tillState(), mk = off || !d ? '' : makeState(id); up(L.pop, st, () => popKey(id, st), () => popHTML(id), () => popAria(st.split(' ')[0])); up(L.mk, mk, () => makeKey(id, mk), () => makeHTML(id, mk), () => makeAria(mk)); if (mk) L.mk.style.setProperty('--p', popRing(id).toFixed(3));
        } setTxt(L.b, t ? NAMES[id] : BUILDINGS_DB.find(q => q.id === id).name); setTxt(L.s, sub); L.e.classList.toggle('note', note); L.bar.style.display = pct >= 0 ? '' : 'none'; if (pct >= 0) L.fill.style.width = clamp(pct * 100, 0, 100) + '%';
      }
    }
    lifeLabels(s); truckLabel(s, slow); { const L = label('visit'); if (vis && vis.st !== 'out' && !fin && !dlgOpen()) { put(L.e, vis.x, 2.05, vis.z, s); if (slow) { setTxt(L.b, FRIENDS_DB[vis.id].name); setTxt(L.s, vis.st === 'here' ? 'Seninle konuşmak istiyor' : 'Geliyor'); L.bar.style.display = 'none'; { const v = GAME.visit; L.e.classList.toggle('note', vis.st === 'here' && !!v && !!v.who && GAME.inventory[v.k] >= v.n); } } } else L.e.style.display = 'none'; }
    { const L = label('merchant'); put(L.e, STOP + .5, 3.1, roadZ(STOP) - 3.1, s); if (slow) { const op = merchantOpen(); setTxt(L.b, 'Tüccar Durağı'); setTxt(L.s, !op ? 'Kilitli' : (merchantState === 'here' ? 'Tüccar burada ' : 'Geliyor ') + mmss((nextMerchantTime - now) / 1000)); L.e.classList.toggle('note', merchantState === 'here' && (GAME.activeMerchantItems || []).some(it => (GAME.inventory[it.id] || 0) < merchPer(it.id) && GAME.money >= it.unitPrice)); L.bar.style.display = 'none'; } }
    // müşteri balonları: her müşteri bir sipariş
    const mk = objs.market, L = label('market'), O = stallView(); mk.people.forEach((p, i) => {
      const o = O[i]; p.visible = !!o; let b = L.bub[i]; if (!o) { if (b) b.style.display = 'none'; return; } p.position.y = .06 + Math.abs(Math.sin(uT.value * 1.8 + i * 1.3)) * .03; p.rotation.z = Math.sin(uT.value * 1.1 + i) * .025;
      if (cam.dist > 64) { if (b) b.style.display = 'none'; return; } if (!b) { b = L.bub[i] = document.createElement('div'); b.className = 'w-bubble'; $('labels').appendChild(b); }
      const ok = o.ok, k = o.type + ok; if (b.dataset.k !== k) { b.dataset.k = k; b.innerHTML = ITEMS_INFO[o.type].icon; b.classList.toggle('ok', ok); } _v.set(0, 1.95, 0).applyMatrix4(p.matrixWorld); put(b, _v.x, _v.y, _v.z, s * .95);
    });
    for (const o of GAME.obstacles) if (o === dig || o.hp !== undefined && labels['ob' + o.id]) { const L = label('ob' + o.id), [x, z] = obCenter(o); L.e.style.display = o === dig ? '' : 'none'; if (o !== dig) continue; put(L.e, x, OBSTACLES_DB[o.t].h + .5, z, s); setTxt(L.b, OBSTACLES_DB[o.t].name); setTxt(L.s, 'Dokun, hızlan'); L.fill.style.width = clamp(100 - o.hp / obNeed(o) * 100, 0, 100) + '%'; }
    if (slow && obSel) renderObBar(obSel);
    for (const i in timers) { const t = GAME.farm[i], [x, z] = center(t.cx, t.cz, 1, 1); put(timers[i], x, 2.15, z, s); }
    if (inTutorial() && tutTile) { const r = cell(0).getBoundingClientRect(), q = $('tutorial-pointer'); if (q.style.display !== 'none') { q.style.left = (r.left + r.width / 2) + 'px'; q.style.top = (r.top - q.offsetHeight - 2) + 'px'; } }
  }
  let tutTile = false;
  function canBuildAny() { return BUILDINGS_DB.some(b => !GAME.producers[b.id] && GAME.rank >= b.rank && GAME.money >= b.cost && GAME.xp >= b.xp && (!b.buildItem || (GAME.inventory[b.buildItem] || 0) >= b.buildAmt)); }

  // ---------- EŞYALAR: süsler ve hayvanlar (mağazadan alınır, istenen yere konur) ----------
  const itemFind = id => GAME.items.find(q => 'it:' + q.id === id), typeOf = id => id.startsWith('new:') ? id.slice(4) : isItem(id) ? (itemFind(id) || {}).t : id;
  const railing = (k, L, y = 0) => { for (const h of [.32, .66]) k.add(G.box(L, .1, .06, .02), M.wood, 0xf4ead8, 0, y + h, 0); const n = Math.round(L / .95); for (let i = 0; i <= n; i++) k.add(G.box(.11, .92, .11, .03), M.wood, 0xf4ead8, (i / n - .5) * (L - .11), y + .44, 0); };
  const ITM = {
    yol(k) { let q = 5; const r = () => (q = q * 16807 % 2147483647) / 2147483647; for (let i = 0; i < 4; i++) for (let j = 0; j < 4; j++) k.add(G.box(.46 + r() * .05, .09, .46 + r() * .05, .045), M.rock, [0xc9bda9, 0xb8ab97, 0xd6cbb8][(r() * 3) | 0], -.75 + i * .5, .035 + r() * .015, -.75 + j * .5, 0, r() * .12 - .06); },
    cit(k) { railing(k, 2); },
    ciceklik(k) { k.add(G.box(1.7, .4, .95, .06), M.wood, 0x9a6638, 0, .2, 0); k.add(G.box(1.55, .06, .8, .02), M.soil, 0x6b4426, 0, .4, 0); for (let i = 0; i < 22; i++) { const x = (i % 6 / 5 - .5) * 1.35 + rr(-.08, .08), z = ((i / 6 | 0) / 3 - .5) * .6 + rr(-.06, .06), h = rr(.18, .4), c = [0xe53950, 0xffc93c, 0xffffff, 0xff7fae, 0x9b6bff][i % 5]; k.add(G.cyl(.012, .014, h, 5), M.cloth, 0x5c9a3c, x, .42 + h / 2, z); for (let p = 0; p < 6; p++) k.add(leafBlade(.12, .042, .15, 2, 2, .02), M.cloth, c, x, .42 + h, z, 0, p * 1.047); k.add(G.sph(.032, 7), M.cloth, 0xffd54f, x, .435 + h, z); k.add(leafBlade(.22, .04, .1, 3, 2, .08), M.cloth, 0x4e8a34, x, .42, z, -.5, i * 2.1); } },
    lamba(k) { lampPost(k, 0, 0); },
    bank(k) { for (const y of [0, .16, .32]) k.add(G.box(1.6, .11, .06, .02), M.wood, 0xb98048, 0, .72 + y, -.26 - y * .25, -.2); for (const z of [-.12, .06, .24]) k.add(G.box(1.6, .06, .15, .02), M.wood, 0xc89056, 0, .5, z); for (const x of [-.65, .65]) { k.add(G.box(.09, .5, .09, .02), M.metal, 0x3f4a50, x, .25, .24); k.add(G.box(.09, 1.05, .09, .02), M.metal, 0x3f4a50, x, .52, -.26, -.12); k.add(G.box(.09, .06, .56, .02), M.metal, 0x3f4a50, x, .74, 0); } },
    kupa(k) { k.add(G.box(1.2, .22, 1.2, .05), M.stone, 0xe6dccb, 0, .11, 0); k.add(G.box(.82, .62, .82, .05), M.wood, 0x6b3a22, 0, .5, 0); k.add(G.box(.5, .24, .03, .01), M.gold, 0xffd24a, 0, .5, .42); k.add(G.lathe0([[.001, .82], [.3, .82], [.3, .9], [.1, .98], [.075, 1.2], [.13, 1.27], [.34, 1.45], [.44, 1.75], [.46, 2.05], [.49, 2.08], [.44, 2.1], [.4, 1.78], [.001, 1.5]], 36), M.gold, 0xffc93a); for (const q of [-1, 1]) k.add(G.tor(.2, .04, 22), M.gold, 0xffc93a, q * .5, 1.78, 0, 0, 0, 0, .8, 1.1, 1); k.add(berryGeo(18), M.berry, 0xffffff, 0, 2.2, 0, 0, 0, 0, .24); },
    heykel(k) { k.add(G.box(1.25, .3, 1.25, .06), M.stone, 0xe6dccb, 0, .15, 0); k.add(G.lathe0([[.45, .3], [.36, .42], [.34, 1], [.46, 1.12], [.46, 1.22], [.001, 1.24]], 32), M.plaster, 0xf3ecdf); k.add(berryGeo(32), M.gold, 0xffc94a, 0, 1.92, 0, 0, 0, 0, .72); for (let i = 0; i < 7; i++) k.add(leafBlade(.45, .15, .5), M.gold, 0xffdf8a, 0, 2.46, 0, 0, i * .9); },
    cesme(k) { k.add(G.lathe0([[1.75, 0], [1.75, .5], [1.68, .58], [1.52, .58], [1.48, .5], [1.48, .2]], 48), M.plaster, 0xeae1d1); k.add(G.cyl(1.5, 1.5, .04, 40), M.glass, 0x5ab7d8, 0, .42, 0); k.add(G.lathe0([[.4, .2], [.24, .5], [.2, 1.15], [.32, 1.3], [.85, 1.5], [.9, 1.62], [.8, 1.6], [.2, 1.45]], 36), M.plaster, 0xeae1d1); k.add(G.cyl(.8, .8, .03, 32), M.glass, 0x6cc4e2, 0, 1.55, 0); k.add(G.lathe0([[.14, 1.5], [.1, 2.05], [.36, 2.2], [.3, 2.22], [.001, 2.16]], 28), M.plaster, 0xeae1d1); for (let i = 0; i < 10; i++) { const a = i * .628, c = Math.cos(a), s = Math.sin(a); k.add(G.tube([[c * .1, 2.2, s * .1], [c * .3, 2.5, s * .3], [c * .55, 2.2, s * .55], [c * .66, 1.58, s * .66]], .022, 12, 5), M.clear, 0xdff5ff); k.add(G.tube([[c * .88, 1.6, s * .88], [c * 1.05, 1.5, s * 1.05], [c * 1.2, .45, s * 1.2]], .024, 10, 5), M.clear, 0xdff5ff); } },
    kedievi(k) { // yuvarlak kapılı ev, tırmalama direği, minder
      k.add(G.box(1.5, 1.05, 1.3, .1), M.plaster, 0xf6d7c3, -.95, .55, 0); k.at(-.95, 0, 0, 0, k => { gable(k, 1.5, 1.3, 1.05, .62, 0x7a5aa6, M.plaster, 0xf6d7c3, .14); for (const s of [-1, 1]) { k.add(G.lathe([[.2, 0], [.17, .12], [.1, .28], [.03, .39], [.001, .41]], 28), M.paint, 0x7a5aa6, s * .5, 1.72, 0, 0, 0, -s * .16, 1, 1, .6); k.add(G.lathe([[.12, 0], [.1, .09], [.05, .2], [.001, .28]], 24), M.paint, 0xf3a9c0, s * .5, 1.76, .07, 0, 0, -s * .16, 1, 1, .5); } }); k.add(G.cyl(.34, .34, .05, 30), M.matte, 0x2f221a, -.95, .5, .65, Math.PI / 2); k.add(G.tor(.35, .05, 30), M.paint, 0xfffaf0, -.95, .5, .67);
      k.add(G.box(1, .1, 1, .05), M.wood, 0xc89056, .85, .06, -.15); k.add(G.cyl(.13, .13, 1.25, 20), M.matte, 0xd9c49a, .85, .7, -.15); for (let i = 0; i < 11; i++) k.add(G.tor(.132, .016, 18), M.matte, 0xb99c66, .85, .15 + i * .11, -.15, Math.PI / 2); k.add(G.lathe([[.001, 0], [.42, 0], [.48, .08], [.42, .16], [.001, .13]], 26), M.cloth, 0xe58aa8, .85, 1.32, -.15); k.add(G.cyl(.006, .006, .4, 5), M.matte, 0xffffff, 1.2, 1.15, .05); k.add(G.sph(.08, 14), M.cloth, 0xffc93c, 1.2, .93, .05);
      k.add(G.lathe0([[.001, 0], [.19, 0], [.23, .1], [.18, .1], [.16, .04], [.001, .04]], 24), M.paint, 0x4aa3c7, .1, .02, .62); k.add(G.sph(.14, 18), M.cloth, 0xd9363e, 1.35, .14, .6); },
    sera(k) { // cam sera: kışın çevresini korur
      k.add(G.box(3.6, .3, 3.5, .05), M.brick, 0xc4705a, 0, .15, 0); k.add(G.box(3.3, .08, 3.2, .02), M.soil, 0x6b4426, 0, .31, 0); const W2 = 1.7, L = 3.3, H0 = 1.35;
      for (let i = 0; i <= 4; i++) { const z = (i / 4 - .5) * L; for (const s of [-1, 1]) k.add(G.box(.08, H0, .08, .02), M.paint, 0xffffff, s * W2, .3 + H0 / 2, z); const p = []; for (let j = 0; j <= 10; j++) { const a = j / 10 * Math.PI; p.push([Math.cos(a) * W2, .3 + H0 + Math.sin(a) * .95, z]); } k.add(G.tube(p, .042, 26, 8), M.paint, 0xffffff); }
      for (const a of [.0, .5, 1, 1.57, 2.14, 2.64, 3.14]) k.add(G.box(.06, .06, L, .015), M.paint, 0xffffff, Math.cos(a) * W2, .3 + H0 + Math.sin(a) * .95, 0); const v = new T.CylinderGeometry(1, 1, L, 30, 1, true, 0, Math.PI); v.rotateZ(Math.PI / 2); v.rotateY(Math.PI / 2); v.computeBoundingBox(); if (v.boundingBox.min.y < -.5) v.rotateX(Math.PI); v.scale(W2 - .02, .93, 1); k.add(v, M.clear2, 0xe4fbff, 0, .3 + H0, 0);
      for (const s of [-1, 1]) { k.add(G.box(.03, H0, L, .005), M.clear2, 0xe4fbff, s * W2, .3 + H0 / 2, 0); const sh = new T.Shape(); sh.moveTo(-W2, 0); sh.lineTo(W2, 0); sh.lineTo(W2, H0); for (let j = 0; j <= 14; j++) { const a = j / 14 * Math.PI; sh.lineTo(Math.cos(a) * W2, H0 + Math.sin(a) * .95); } sh.closePath(); k.add(new T.ShapeGeometry(sh), M.clear2, 0xe4fbff, 0, .3, s * L / 2); }
      k.add(G.box(.9, 1.7, .06, .02), M.clear2, 0xbfeaf5, 0, 1.15, L / 2 + .04); for (const s of [-1, 1]) k.add(G.box(.08, 1.75, .1, .02), M.paint, 0x3f8f4a, s * .47, 1.17, L / 2 + .04); k.add(G.box(1.02, .08, .1, .02), M.paint, 0x3f8f4a, 0, 2.05, L / 2 + .04);
      for (let i = 0; i < 9; i++) { const x = (i % 3 - 1) * 1, z = ((i / 3 | 0) - 1) * 1; for (let q = 0; q < 8; q++) k.add(leafBlade(.42, .13, .3, 4, 2, .28), M.cloth, q % 2 ? 0x4c9a2f : 0x3d8526, x, .36, z, -.25, q * .785 + i); for (let q = 0; q < 4; q++) k.add(berryGeo(12), M.berry, 0xffffff, x + Math.cos(q * 1.6 + i) * .3, .5, z + Math.sin(q * 1.6 + i) * .3, 0, 0, 0, .1); } },
    fidanlik(k) { // fidanlık: cam fanus altında melez filiz, saksılı raflar
      k.add(G.box(3.7, .14, 3.6, .05), M.wood, 0xb98048, 0, .07, 0); for (let i = 0; i < 9; i++) k.add(G.box(.37, .04, 3.5, .015), M.wood, [0xc89056, 0xb98048, 0xd2a068][i % 3], -1.64 + i * .41, .155, 0);
      for (const s of [0, 1]) { const y = .75 + s * .62, z = -1.35 - s * .22; k.add(G.box(3.4, .08, .5, .02), M.wood, 0x9a6638, 0, y, z); for (let i = 0; i < 6; i++) { const x = -1.4 + i * .56, c = [0xe5383f, 0x8e1238, 0xfff1ec, 0xffc42e, 0xff8fb0, 0x7a4fb5][(i + s * 2) % 6]; k.add(G.lathe0([[.001, 0], [.13, 0], [.18, .22], [.2, .22], [.2, .27], [.15, .27], [.001, .24]], 18), M.roof, 0xc9683f, x, y + .04, z); for (let q = 0; q < 6; q++) k.add(leafBlade(.24, .075, .3, 4, 2, .2), M.cloth, q % 2 ? 0x4c9a2f : 0x3d8526, x, y + .28, z, -.4, q * 1.047 + i); for (let q = 0; q < 2; q++) k.add(berryGeo(10), M.paint, c, x + (q ? .12 : -.1), y + .3, z + .14, 0, 0, 0, .075); } }
      for (const x of [-1.6, 1.6]) k.add(G.box(.1, 1.75, .9, .02), M.wood, 0x8a5a30, x, .95, -1.42);
      k.add(G.cyl(.62, .7, .12, 34), M.wood, 0x8f5c34, 0, .78, .45); k.add(G.lathe0([[.001, .16], [.34, .16], [.2, .3], [.14, .72], [.001, .74]], 28), M.wood, 0x9a6638, 0, 0, .45); k.add(G.lathe0([[.001, .84], [.2, .84], [.29, 1.08], [.31, 1.1], [.24, 1.12], [.001, 1.08]], 28), M.plaster, 0xf3ecdf, 0, 0, .45); k.add(G.cyl(.23, .23, .03, 24), M.soil, 0x5a3820, 0, 1.1, .45);
      k.add(G.cyl(.02, .03, .3, 8), M.cloth, 0x4c9a2f, 0, 1.24, .45); for (let q = 0; q < 7; q++) k.add(leafBlade(.34, .12, .25, 4, 2, .25), M.cloth, q % 2 ? 0x5cb03a : 0x3f8f2a, 0, 1.32, .45, -.5, q * .9); for (let q = 0; q < 3; q++) k.add(berryGeo(14), M.paint, [0xff7fae, 0xffc42e, 0x8a5fd0][q], Math.cos(q * 2.1) * .2, 1.33, .45 + Math.sin(q * 2.1) * .2, 0, 0, 0, .09);
      k.add(G.lathe0([[.5, .85], [.52, 1.2], [.46, 1.55], [.28, 1.8], [.001, 1.88]], 34), M.clear2, 0xe4fbff, 0, 0, .45); k.add(G.tor(.51, .03, 34), M.gold, 0xe0b040, 0, .86, .45, Math.PI / 2); k.add(G.sph(.06, 14), M.gold, 0xe0b040, 0, 1.92, .45);
      for (const x of [-1.62, 1.62]) k.add(G.cyl(.055, .065, 2.7, 10), M.wood, 0x9a6638, x, 1.45, 1.5); for (const x of [-1.62, 1.62]) k.add(G.cyl(.055, .065, 2.9, 10), M.wood, 0x9a6638, x, 1.55, -1.7); for (const x of [-1.62, 1.62]) k.add(G.box(.1, .1, 3.4, .02), M.wood, 0x8f5c34, x, 2.85, -.1, .06); for (let i = 0; i < 8; i++) k.add(G.box(3.6, .06, .1, .02), M.wood, 0xb98048, 0, 2.8 + (7 - i) * .028, 1.5 - i * .46);
      for (let i = 0; i < 34; i++) { const x = rr(-1.75, 1.75), z = rr(-1.75, 1.6); k.add(leafBlade(rr(.25, .4), .1, .4, 3, 2, .1), M.cloth, i % 2 ? 0x5a9a38 : 0x457f2c, x, 2.93, z, rr(-.2, .5), rr(0, 6.3)); } for (let i = 0; i < 12; i++) k.add(G.sph(.055, 8), M.cloth, [0xff9ec2, 0xffffff][i % 2], rr(-1.7, 1.7), rr(2.72, 2.95), rr(-.2, 1.65));
      k.add(G.lathe0([[.001, .16], [.2, .16], [.24, .2], [.22, .5], [.18, .52]], 20), M.metal, 0x8fb0bd, 1.15, 0, 1.1); k.add(G.tube([[1.36, .3, 1.1], [1.55, .42, 1.1], [1.64, .58, 1.1]], .028, 10, 8), M.metal, 0x8fb0bd); k.add(G.tor(.14, .02, 18, Math.PI), M.metal, 0x7a9aa8, 1.15, .52, 1.1); },
    mutfak(k) { // usta mutfağı: taş ocak, davlumbaz, tezgâh ve tenteli çatı
      k.add(G.box(3.7, .16, 3.6, .05), M.stone, 0xd9cdb8, 0, .08, 0); for (let i = 0; i < 4; i++) for (let j = 0; j < 4; j++) k.add(G.box(.86, .05, .84, .03), M.stone, [0xcfc0a6, 0xe2d6c0, 0xc7b89d][(i * 3 + j) % 3], -1.35 + i * .9, .175, -1.32 + j * .88);
      k.add(G.box(3.5, 1.9, .32, .04), M.brick, 0xc4705a, 0, 1.1, -1.55); k.add(G.box(3.66, .16, .5, .04), M.stone, 0xe9dcc6, 0, 2.1, -1.55);
      k.add(G.box(1.5, 1.15, 1.1, .06), M.stone, 0xd2c4ab, -.95, .76, -.95); k.add(G.cyl(.4, .4, .12, 28), M.matte, 0x2a1a14, -.95, .72, -.38, Math.PI / 2); k.add(G.cyl(.3, .3, .1, 24), M.lamp, 0xff8a3c, -.95, .68, -.355, Math.PI / 2); k.add(G.tor(.42, .07, 26, Math.PI), M.brick, 0xb5563a, -.95, .72, -.36);
      k.add(G.lathe0([[.72, 1.95], [.6, 2.2], [.34, 2.7], [.27, 3.3], [.001, 3.32]], 4), M.metal, 0xb9743c, -.95, 0, -1.15, 0, Math.PI / 4); k.add(G.cyl(.2, .22, .5, 16), M.brick, 0xa84e34, -.95, 3.45, -1.15); k.add(G.cyl(.3, .3, .08, 16), M.stone, 0xe2d5bf, -.95, 3.72, -1.15);
      k.add(G.lathe0([[.001, 1.34], [.36, 1.34], [.43, 1.5], [.43, 1.78], [.47, 1.8], [.47, 1.84], [.39, 1.84], [.38, 1.7], [.001, 1.7]], 30), M.metal, 0xc8763a, -.95, 0, -.85); k.add(G.cyl(.37, .37, .03, 26), M.paint, 0xd2203f, -.95, 1.73, -.85); for (const s of [-1, 1]) k.add(G.tor(.1, .025, 14), M.metal, 0x8a4d22, -.95 + s * .5, 1.66, -.85, 0, Math.PI / 2); k.add(G.cyl(.025, .03, .8, 8), M.wood, 0xc89056, -.78, 2.05, -.78, .3, 0, -.4);
      k.add(G.box(1.65, .95, .95, .05), M.wood, 0x8f5c34, .85, .64, -.98); k.add(G.box(1.8, .1, 1.08, .03), M.stone, 0xf0e8da, .85, 1.16, -.98); for (const x of [.45, 1.25]) { k.add(G.box(.68, .7, .04, .02), M.wood, 0xb98048, x, .64, -.49); k.add(G.sph(.04, 10), M.gold, 0xe0b040, x + (x < 1 ? .24 : -.24), .7, -.455); }
      k.add(G.cyl(.4, .4, .2, 30), M.cloth, 0xf6d9a8, .55, 1.31, -.95); k.add(G.cyl(.41, .41, .07, 30), M.paint, 0xfff4ee, .55, 1.42, -.95); k.add(G.cyl(.27, .27, .16, 28), M.cloth, 0xf2a4b8, .55, 1.52, -.95); k.add(berryGeo(16), M.berry, 0xffffff, .55, 1.72, -.95, 0, 0, 0, .15); for (let i = 0; i < 6; i++) k.add(berryGeo(10), M.berry, 0xffffff, .55 + Math.cos(i * 1.047) * .32, 1.49, -.95 + Math.sin(i * 1.047) * .32, 0, 0, 0, .075);
      for (let i = 0; i < 3; i++) { k.add(G.cyl(.1, .1, .22, 16), M.clear2, 0xe4fbff, 1.2 + i * .23, 1.33, -1.2); k.add(G.cyl(.085, .085, .15, 16), M.paint, [0xc2185b, 0xf0a030, 0xe53950][i], 1.2 + i * .23, 1.3, -1.2); k.add(G.cyl(.11, .11, .05, 16), M.cloth, 0xfff0d0, 1.2 + i * .23, 1.45, -1.2); }
      for (const x of [-1.62, 1.62]) { k.add(G.cyl(.07, .08, 2.35, 12), M.wood, 0x9a6638, x, 1.3, 1.3); } k.add(G.box(3.5, .13, .13, .03), M.wood, 0x8f5c34, 0, 2.45, 1.3);
      for (let i = 0; i < 9; i++) k.add(G.box(.405, .05, 1.9, .02), M.cloth, i % 2 ? 0xfffaf0 : 0xd9364e, -1.62 + i * .405, 2.62, .72, .13); for (let i = 0; i < 9; i++) k.add(G.cyl(.2, .2, .05, 18), M.cloth, i % 2 ? 0xfffaf0 : 0xd9364e, -1.62 + i * .405, 2.44, 1.67, Math.PI / 2);
      k.add(G.cyl(.55, .55, .09, 30), M.wood, 0xc89056, .7, .85, .75); k.add(G.cyl(.08, .14, .7, 14), M.wood, 0x8f5c34, .7, .5, .75); k.add(G.cyl(.3, .3, .03, 26), M.paint, 0xffffff, .7, .91, .75); k.add(G.blob(.2, .02, 18), M.cloth, 0xf5b8c8, .7, 1.03, .75); k.add(berryGeo(12), M.berry, 0xffffff, .7, 1.24, .75, 0, 0, 0, .09);
      barrel(k, -1.35, .16, 1.0, .7); k.add(G.box(.62, .5, .05, .02), M.wood, 0x6b4426, -.35, 1.1, 1.36); k.add(G.box(.52, .4, .02, .01), M.matte, 0x24372c, -.35, 1.1, 1.395); k.add(G.cyl(.03, .03, .9, 8), M.wood, 0x8f5c34, -.35, .5, 1.34); },
    korkuluk(k) { k.add(G.cyl(.06, .075, 2.1, 12), M.wood, 0x9a6638, 0, 1.05, 0); k.add(G.cyl(.045, .045, 1.7, 12), M.wood, 0x9a6638, 0, 1.42, 0, 0, 0, Math.PI / 2); k.add(G.lathe([[.001, .75], [.36, .78], [.3, 1.15], [.2, 1.52], [.001, 1.6]], 24), M.cloth, 0x3f7fb5, 0, 0, 0, 0, 0, 0, 1, 1, .7); for (const s of [-1, 1]) { k.add(G.lathe([[.17, 0], [.15, .3], [.12, .52]], 18), M.cloth, 0x3f7fb5, s * .72, 1.42, 0, 0, 0, s * Math.PI / 2); for (let i = 0; i < 7; i++) k.add(leafBlade(.26, .02, .15, 3, 2, 0), M.cloth, 0xe5c25c, s * .74, 1.42, 0, i * .2 - .6, s * Math.PI / 2 + (i - 3) * .16); } k.add(G.box(.2, .2, .02, .005), M.cloth, 0xe53950, .1, 1.1, .235, -.1, 0, .2); k.add(G.blob(.23, .03, 22), M.cloth, 0xe9d2a0, 0, 1.8, 0); for (const s of [-1, 1]) k.add(G.sph(.028, 10), M.paint, 0x2a1d18, s * .08, 1.84, .205); k.add(G.tor(.08, .012, 14, Math.PI), M.matte, 0x7a3b22, 0, 1.76, .205, 0, 0, Math.PI); k.add(new T.ConeGeometry(.03, .14, 12), M.paint, 0xf28a2c, 0, 1.8, .27, Math.PI / 2); k.add(G.lathe([[.44, 0], [.32, .02], [.21, .06], [.17, .26], [.001, .4]], 26), M.cloth, 0xb8863c, 0, 1.93, 0); k.add(G.tor(.2, .022, 24), M.cloth, 0xb5432f, 0, 2.0, 0, Math.PI / 2); },
    golet(k) { const R0 = a => 2.45 + Math.sin(a * 3 + 1) * .16 + Math.cos(a * 2) * .14, sh = new T.Shape(); for (let i = 0; i <= 60; i++) { const a = i / 60 * 6.2832; sh[i ? 'lineTo' : 'moveTo'](Math.cos(a) * R0(a), Math.sin(a) * R0(a)); } k.add(new T.ShapeGeometry(sh).rotateX(-Math.PI / 2), M.water, 0x2f8fb0, 0, .07, 0); for (let i = 0; i < 30; i++) { const a = i / 30 * 6.2832; if (a > 1.35 && a < 1.8) continue; k.add(rockGeo(rr(.2, .34), .7, 16), M.rock, [0xb3aca2, 0xc4bcae, 0x9d958b][i % 3], Math.cos(a) * (R0(a) + .1), .06, Math.sin(a) * (R0(a) + .1), 0, a * 3); }
      for (const [x, z, s] of [[-1.1, -.7, .42], [-.5, -1.3, .34], [1.2, -.9, .38], [-1.5, .5, .3]]) { const c = new T.CircleGeometry(s, 26, .35, 5.6).rotateX(-Math.PI / 2); k.add(c, M.cloth, 0x4f9a3c, x, .1, z, 0, x * 3); } for (let p = 0; p < 9; p++) k.add(leafBlade(.2, .06, -.05, 3, 2, .12), M.cloth, 0xffb3d1, -1.1, .12, -.7, -.35, p * .698); k.add(G.sph(.05, 10), M.cloth, 0xffd54f, -1.1, .17, -.7);
      for (let i = 0; i < 13; i++) { const a = 3.6 + (i % 7) * .13 + (i > 6 ? 1.7 : 0), r = 2.15 + (i % 3) * .1, h = rr(.9, 1.5), x = Math.cos(a) * r, z = Math.sin(a) * r; k.add(G.cyl(.014, .02, h, 6), M.weed, 0x6f9a3c, x, h / 2, z); k.add(G.cap(.045, .2, 10), M.matte, 0x7a4a26, x, h, z); k.add(leafBlade(.8, .035, .3, 4, 2, .5), M.weed, 0x5f8f34, x, .1, z, -.9, i); }
      k.at(0, 0, 1.75, 0, k => { for (let i = 0; i < 7; i++) k.add(G.box(1, .07, .23, .015), M.wood, 0xc08a50, 0, .3, .95 - i * .26); for (const x of [-.45, .45]) for (const z of [-.6, .3, .95]) k.add(G.cyl(.06, .06, .75, 12), M.wood, 0x8a5a30, x, .2, z); k.add(G.tube([[.38, .3, -.5], [.4, 1.2, -.8], [.35, 1.75, -1.5]], .018, 14, 6), M.wood, 0x8a5a30); k.add(G.tube([[.35, 1.75, -1.5], [.3, .8, -1.9], [.28, .1, -2]], .005, 8, 4), M.matte, 0xffffff); k.add(G.sph(.06, 12), M.paint, 0xe53950, .28, .1, -2); k.add(G.lathe0([[.001, 0], [.15, 0], [.19, .3], [.16, .3], [.13, .05]], 20), M.metal, 0xb9c4cc, -.28, .34, .5); }); },
    kumes(k) { k.at(-.5, 0, -.5, 0, k => { for (const x of [-.8, .8]) for (const z of [-.6, .6]) k.add(G.box(.12, .7, .12, .02), M.wood, 0x8a5a30, x, .35, z); k.add(G.box(1.9, 1.2, 1.5, .04), M.wood, 0xe3b26a, 0, 1.2, 0); gable(k, 1.95, 1.6, 1.8, .7, 0x4f7f9c, M.wood, 0xe3b26a, .2); k.add(G.box(.6, .7, .05, .02), M.matte, 0x3a2a20, .4, 1.05, .76); win(k, -.45, 1.3, .77, 0, .45, .4); k.add(G.box(.55, .06, 1.35, .02), M.wood, 0xa87240, .4, .36, 1.3, .55); for (let i = 0; i < 5; i++) k.add(G.box(.55, .05, .05, .01), M.wood, 0x8a5a30, .4, .64 - i * .15, .9 + i * .24, .55); }); k.add(G.blob(.42, .05, 18), M.matte, 0xe5c25c, 1.2, .1, .9, 0, 0, 0, 1, .4, 1); },
    kovan(k) { k.add(G.box(.95, .3, .95, .03), M.wood, 0x9a6638, 0, .2, 0); for (let i = 0; i < 3; i++) k.add(G.box(.86 - i * .02, .34, .86 - i * .02, .04), M.wood, [0xffd166, 0xfff1cf, 0xffc24a][i], 0, .52 + i * .35, 0); k.add(G.box(1.05, .1, 1.05, .04), M.metal, 0xc9d2d6, 0, 1.44, 0); k.add(G.box(.42, .06, .06, .01), M.matte, 0x3a2a20, 0, .44, .43); for (const x of [-.7, .7]) for (let p = 0; p < 6; p++) k.add(leafBlade(.16, .05, .15, 2, 2, .02), M.cloth, 0xb98cff, x, .34, .6, 0, p * 1.047); }
  };
  const protos = {};
  function itemModel(id) { const t = typeOf(id); if (!protos[t]) { const k = new Kit(); painted(t === 'cit' ? 'cit' : '', 0, () => ITM[t](k)); protos[t] = k.build(); protos[t].userData.h = new T.Box3().setFromObject(protos[t]).max.y; } const g = protos[t].clone(); return { id, g, h: protos[t].userData.h }; }
  function loadItems() { const L = GAME.items || []; GAME.items = []; for (const it of L) { const D = ITEMS_DB[it.t]; if (!D) continue; GAME.items.push(it); const [w, d] = rot('it:' + it.id, it.r | 0); if (!Number.isInteger(it.cx) || !isFree(it.cx, it.cz, w, d)) { const f = nearestFree(it.cx | 0, it.cz | 0, w, d); if (!f) { GAME.items.pop(); GAME.money += D.cost; continue; } it.cx = f[0]; it.cz = f[1]; } placeObj('it:' + it.id); } syncActors(); }
  function dropItem(id) { const o = objs[id]; if (o) { scene.remove(o.g); delete objs[id]; } unmark(id); if (labels[id]) { labels[id].e.remove(); delete labels[id]; } syncActors(); refreshGrass(); }
  function removeSel() { const s = place && place.sel; if (!s || !s[0].id || !isItem(s[0].id)) return; place.sel = null; showSel(); undo.length = 0; sellItem(itemFind(s[0].id)); placeUI(); }
  // bir yapının çevresindeki arazi sayısı / bir arazinin yakınındaki kovan
  function nearFields(id, R = 2) { const p = posOf(id); if (!p) return 0; const [w, d] = rot(id, p.r | 0); let n = 0; for (let x = p.cx - R; x < p.cx + w + R; x++) for (let z = p.cz - R; z < p.cz + d + R; z++) if (typeof occ.get(key(x, z)) === 'number') n++; return n; }
  function inRange(q, i) { const t = GAME.farm[i], [w, d] = rot('it:' + q.id, q.r | 0), R = ITEMS_DB[q.t].alan; return t.cx >= q.cx - R && t.cx < q.cx + w + R && t.cz >= q.cz - R && t.cz < q.cz + d + R; }
  function henTo(it, i) { const t = GAME.farm[i], [x, z] = center(t.cx, t.cz, 1, 1); for (const a of actors) if (a.it === it) { a.tx = x + rr(-.5, .5); a.tz = z + rr(-.5, .5); a.wait = 0; a.run = 1; } }
  function nearItem(type, i) { const t = GAME.farm[i], D = ITEMS_DB[type]; return GAME.items.some(q => { if (q.t !== type) return false; const [w, d] = rot('it:' + q.id, q.r | 0), R = D.alan; return t.cx >= q.cx - R && t.cx < q.cx + w + R && t.cz >= q.cz - R && t.cz < q.cz + d + R; }); }
  // etki alanı olan eşyayı yerleştirirken alanını göster
  function showRange() { const p = place; let id = null, cx, cz, r = 0; if (p && p.kind === 'build' && isItem(p.id)) { id = p.id; cx = p.cx; cz = p.cz; r = p.r; } else if (p && p.kind === 'edit' && p.sel && p.sel[0].id && isItem(p.sel[0].id)) { id = p.sel[0].id; const q = itemPos(p.sel[0]), D = p.drag; cx = q.cx + (D ? D.dx : 0); cz = q.cz + (D ? D.dz : 0); r = q.r; } const R = id && ITEMS_DB[typeOf(id)].alan; rangePad.visible = !!R; if (!R) return; const [w, d] = rot(id, r | 0), [x, z] = center(cx, cz, w, d); rangePad.position.set(x, .32, z); rangePad.scale.set((w + 2 * R) * CELL, 1, (d + 2 * R) * CELL); }

  // ---------- GEZEN CANLILAR: köpek, tavuk, arı ----------
  let actors = []; const actProto = {};
  function actorModel(t) {
    if (!actProto[t]) {
      const k = new Kit(); if (t.slice(0, 3) === 'cat') {
        const [c, D, L] = [[0xe8953f, 0xb8621c, 0xfff1dc], [0x8f959c, 0x5c636b, 0xf2f2f0], [0x2e2c30, 0x1c1b1e, 0xffffff], [0xf6f2ea, 0xe6dccb, 0xffffff], [0xe8d0a6, 0xc9a874, 0xfff8ea], [0xf4efe6, 0xd9823a, 0xffffff]][+t[3] || 0]; k.add(G.cap(.125, .36, 18), M.matte, c, 0, .32, 0, Math.PI / 2); k.add(G.sph(.115, 14), M.matte, L, 0, .28, .14, 0, 0, 0, .9, .9, 1.3); for (let i = 0; i < 4; i++) k.add(G.tor(.122, .017, 18, 2.4), M.matte, D, 0, .325, -.2 + i * .11, 0, 0, .37);
        if (t[3] === '5') { k.add(G.sph(.1, 16), M.matte, 0xd9823a, .06, .37, -.1, 0, 0, 0, .9, .7, 1.1); k.add(G.sph(.09, 16), M.matte, 0x3a3230, -.06, .38, .08, 0, 0, 0, .8, .7, 1); k.add(G.sph(.1, 16), M.matte, 0x3a3230, .075, .6, .3, 0, 0, 0, .9, .75, .9); k.add(G.sph(.09, 16), M.matte, 0xd9823a, -.085, .6, .3, 0, 0, 0, .9, .75, .9); } k.add(G.sph(.155, 22), M.matte, c, 0, .53, .32, 0, 0, 0, 1.08, .95, .95); k.add(G.sph(.07, 14), M.matte, L, 0, .49, .44, 0, 0, 0, 1.25, .8, .8); k.add(G.sph(.02, 8), M.paint, 0xe88a94, 0, .515, .497); for (const s of [-1, 1]) { k.add(new T.ConeGeometry(.066, .14, 14), M.matte, c, s * .1, .69, .3, 0, 0, -s * .25); k.add(new T.ConeGeometry(.038, .09, 12), M.matte, 0xf3a9ae, s * .099, .685, .325, 0, 0, -s * .25); k.add(G.sph(.031, 12), M.paint, [0x7cc142, 0xf0b52e, 0x4fb0e0, 0xcf7a30, 0x35c4ae, 0xaab7c2, s < 0 ? 0x4fb0e0 : 0xf0b52e][+t[4] || 0], s * .068, .56, .447); k.add(G.sph(.017, 8), M.paint, 0x111111, s * .069, .56, .472, 0, 0, 0, .6, 1.2, .6); for (const q of [-1, 0, 1]) k.add(G.tube([[s * .06, .5, .47], [s * .22, .5 + q * .035, .46]], .0035, 3, 4), M.matte, 0xffffff); for (const z of [-.17, .16]) { k.add(G.cap(.038, .2, 9), M.matte, c, s * .07, .14, z); k.add(G.sph(.045, 10), M.matte, L, s * .07, .035, z + .015); } }
        k.add(G.tube([[0, .36, -.28], [0, .46, -.44], [.02, .68, -.48], [.07, .82, -.41]], .034, 18), M.matte, c); k.add(G.sph(.04, 10), M.matte, L, .07, .83, -.4); }
      else if (t === 'hen') { const c = 0xfffaf0; k.add(G.sph(.2, 18), M.matte, c, 0, .28, 0, 0, 0, 0, .85, .85, 1.15); k.add(G.cap(.085, .16, 12), M.matte, c, 0, .47, .17, .25); k.add(G.sph(.095, 14), M.matte, c, 0, .6, .21); k.add(new T.ConeGeometry(.035, .1, 10), M.paint, 0xf2a02c, 0, .59, .33, Math.PI / 2); for (let i = 0; i < 3; i++) k.add(G.sph(.034, 8), M.matte, 0xd9302c, 0, .7 - Math.abs(i - 1) * .015, .15 + i * .05); k.add(G.sph(.03, 8), M.matte, 0xd9302c, 0, .53, .29); for (const s of [-1, 1]) { k.add(G.sph(.014, 6), M.paint, 0x1c1512, s * .07, .62, .26); k.add(G.sph(.13, 12), M.matte, 0xf0e4cf, s * .14, .3, -.02, 0, 0, 0, .35, .75, 1.1); k.add(G.cyl(.012, .012, .14, 6), M.paint, 0xf2a02c, s * .06, .07, 0); } for (let i = 0; i < 4; i++) k.add(leafBlade(.24, .06, -.1, 3, 2, .1), M.cloth, c, 0, .34, -.16, -.7, Math.PI + (i - 1.5) * .3); }
      else for (let i = 0; i < 1; i++) { k.add(G.sph(.05, 10), M.paint, 0xffc62e, 0, 0, 0, 0, 0, 0, .9, .9, 1.4); k.add(G.tor(.045, .012, 12), M.paint, 0x2b2118, 0, 0, -.01); for (const s of [-1, 1]) k.add(leafBlade(.1, .035, .02, 2, 2, .02), M.cloth, 0xeef6fa, s * .02, .04, 0, 0, s * 1.5); }
      actProto[t] = k.build();
    } return actProto[t].clone();
  }
  function syncActors() { const want = []; for (const it of GAME.items) { const n = it.t === 'kedievi' ? [catKey(it)] : it.t === 'kumes' ? ['hen', 'hen', 'hen'] : it.t === 'kovan' ? ['bee', 'bee', 'bee'] : []; n.forEach((t, i) => want.push({ k: it.id + t + i, t, it })); } actors = actors.filter(a => { if (want.some(w => w.k === a.k)) return true; scene.remove(a.g); return false; }); for (const w of want) if (!actors.some(a => a.k === w.k)) { const [x, z] = center(w.it.cx, w.it.cz, ...rot('it:' + w.it.id, w.it.r | 0)); const g = actorModel(w.t); scene.add(g); actors.push({ ...w, g, x, z, tx: x, tz: z, wait: Math.random() * 3, ry: 0 }); } }
  const walkTo = (a, tx, tz, v, dt) => { const dx = tx - a.x, dz = tz - a.z, d = Math.hypot(dx, dz); if (d < .06) return true; const s = Math.min(d, v * dt); a.x += dx / d * s; a.z += dz / d * s; let q = Math.atan2(dx, dz) - a.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); a.ry += q * Math.min(1, dt * 9); a.ph = (a.ph || 0) + s; return false; };
  function stepActors(dt) {
    const T0 = uT.value; for (const a of actors) {
      const home = a.it; if (a.t === 'bee') { const [hx, hz] = center(home.cx, home.cz, 1, 1), q = T0 * .7 + a.k.length + a.k.charCodeAt(a.k.length - 1) * 2.1; a.g.position.set(hx + Math.sin(q) * 2.4 * Math.sin(q * .37 + 1), 1.1 + Math.sin(q * 2.3) * .35, hz + Math.cos(q * 1.2) * 2.4 * Math.cos(q * .31)); a.g.rotation.y = q * 1.7; a.g.visible = night < .5; continue; }
      if (a.t !== 'hen' && a.t.slice(0, 3) === 'cat' && !a.run && catGreet(a, dt)) continue;
      if (a.wait > 0) { a.wait -= dt; a.g.rotation.x = a.t === 'hen' ? Math.max(0, Math.sin(T0 * 7 + a.x)) * .55 : 0; } else if (walkTo(a, a.tx, a.tz, (a.run ? (a.t !== 'hen' ? 5.5 : 3.2) : a.t !== 'hen' ? 2.3 : 1.1), dt)) { a.run = 0; a.wait = (a.t === 'hen' ? 1 : 2.5) + Math.random() * 5; const R = a.t !== 'hen' ? 7 : 4; for (let i = 0; i < 8; i++) { const cx = home.cx + Math.round((Math.random() * 2 - 1) * R), cz = home.cz + Math.round((Math.random() * 2 - 1) * R), o = occ.get(key(cx, cz)); if (inArea(cx, cz) && (o === undefined || (typeof o === 'number' && a.t !== 'hen'))) { const [x, z] = center(cx, cz, 1, 1); a.tx = x + rr(-.6, .6); a.tz = z + rr(-.6, .6); break; } } }
      a.g.position.set(a.x, a.wait > 0 ? 0 : Math.abs(Math.sin((a.ph || 0) * (a.t !== 'hen' ? 3.6 : 8))) * (a.t !== 'hen' ? .13 : .05), a.z); a.g.rotation.y = a.ry; if (a.wait <= 0) a.g.rotation.x = 0;
    }
  }

  // ---------- YARDIMCILAR: ekici, toplayıcı, temizlikçi ----------
  const crew = {};
  const wants = { ekici: (t, i) => t.state === 2 && (GAME.inventory.seed > 0 || GAME.money >= getSeedCost(1) * 5 || (GAME.plantType && GAME.seeds[GAME.plantType] > 0)) && !cleaning.has(i), toplayici: t => t.state === 4 && !jobRace(), temizlikci: t => t.state === 1 };
  function crewModel(t) { const k = new Kit(), o = { ekici: { shirt: 0x4f9a52, pants: 0x5a4632, hat: 0xe9cf8a, apron: 0xf3e3bd }, toplayici: { shirt: 0xd9363e, pants: 0x35506b, hat: 0xfff2d8, apron: 0xffffff, hold: 1 }, temizlikci: { shirt: 0xe08a2a, pants: 0x4a4f5c, hat: 0xc9a25a, work: true } }[t]; person(k, o); if (t === 'toplayici') { k.add(G.lathe0([[.001, 0], [.2, 0], [.27, .22], [.24, .22], [.18, .04]], 20), M.wood, 0xc08a50, 0, .62, .36); for (let i = 0; i < 17; i++) { const r = Math.sqrt((i + .3) / 17) * .19; k.add(berryGeo(9), M.berry, 0xffffff, Math.cos(i * 2.4) * r, .85 - r * .22, .36 + Math.sin(i * 2.4) * r, i, i, 0, .08); } } if (t === 'ekici') { k.add(G.blob(.17, .05, 14), M.cloth, 0xd8bd86, .3, .62, .06); k.add(G.tube([[2.2, .74], [2.7, .9], [3.6, 1.06], [4.5, 1.12], [5.3, 1.1], [6.05, .98], [6.9, .82], [7.55, .72]].map(([a, y]) => onBody(a, y, .05)), .02, 40, 8), M.cloth, 0xa8854e); } if (t === 'temizlikci') { k.at(0, .8, .3, 0, k => { k.add(G.cyl(.024, .028, 1.05, 10), M.wood, 0xc08a50, 0, -.09, .5, Math.PI / 2 + .2); k.add(G.box(.26, .24, .03, .01), M.metal, 0xb4bec6, 0, -.29, 1, .1); }); } return k.build(); }
  function stepCrew(dt) {
    const home = objs.house; for (const t in HELPERS_DB) {
      const L = (GAME.helpers || {})[t] | 0; let h = crew[t]; if (!L) { if (h) h.g.visible = false; continue; }
      if (!h) { h = crew[t] = { g: crewModel(t), x: home.x, z: home.z + 3.4, ry: 0, tile: -1, work: 0, scan: 0, tx: 0, tz: 0 }; h.g.scale.setScalar(1.05); scene.add(h.g); } h.g.visible = true; let lean = 0, y = 0; const fast = 1 + .1 * getSkillLevel('crew_speed') + (seferOn('ankara') ? .15 : 0) + eff(t, 'hizli');
      const ok = i => { const q = GAME.farm[i]; return q && q.cx !== undefined && wants[t](q, i); };
      if (inTutorial() || place) { h.work = 0; h.tile = -1; }
      else if (GAME.rest && GAME.rest[t]) { h.work = 0; h.tile = -1; h.tx = 0; const k = Object.keys(HELPERS_DB).indexOf(t); if (walkTo(h, home.x - 1.6 + k * 1.6, home.z + 4.1, 3 * fast, dt)) { const q = Math.atan2(Math.sin(-h.ry), Math.cos(-h.ry)); h.ry += q * Math.min(1, dt * 5); } else y = Math.abs(Math.sin((h.ph || 0) * 2.6)) * .09; }
      else if (h.work > 0) { h.work -= dt; lean = Math.abs(Math.sin(h.work * 9)) * .45; if (h.work <= 0) { if (ok(h.tile)) helperDo(t, h.tile, true); h.tile = -1; h.scan = 0; } }
      else if (h.tile >= 0) { if (!ok(h.tile)) h.tile = -1; else { const q = GAME.farm[h.tile], [x, z] = center(q.cx, q.cz, 1, 1); if (walkTo(h, x, z + .5, (3 + L * 1.1) * fast, dt)) h.work = Math.max(.35, 1.15 - L * .16) / fast; y = Math.abs(Math.sin((h.ph || 0) * 2.6)) * .11; } }
      else { h.scan -= dt; if (h.scan <= 0) { h.scan = .5; let bd = 1e9; GAME.farm.forEach((q, i) => { if (!ok(i)) return; const [x, z] = center(q.cx, q.cz, 1, 1), d = Math.hypot(x - h.x, z - h.z); if (d < bd) { bd = d; h.tile = i; } }); if (h.tile < 0) { const f = GAME.farm[Math.floor(Math.random() * GAME.farm.length)]; if (Math.random() < .1 && f) [h.tx, h.tz] = center(f.cx, f.cz, 1, 1); } } else if (h.tx && !walkTo(h, h.tx, h.tz, 1.5, dt)) y = Math.abs(Math.sin((h.ph || 0) * 2.6)) * .07; }
      h.g.position.set(h.x, .06 + y, h.z); h.g.rotation.set(lean, h.ry, Math.sin((h.ph || 0) * 2.6) * (y ? .05 : 0), 'YXZ');
    }
  }

  // ---------- KAMYON ----------
  const TRX = 9; let truck, truckX = 90, truckPh = 'gone', truckV = 0; const truckW = [], truckBox = new T.Box3();
  function makeTruck() {
    const g = new T.Group(), k = new Kit(); // -x yönüne gider
    k.add(G.box(5, .22, 1.7, .05), M.metal, 0x3f4a50, 0, .72, 0); k.add(G.box(1.5, .75, 1.75, .16), M.paint, 0x1f7a8c, -2, 1.12, 0); k.add(G.box(1.35, 1.25, 1.8, .2), M.paint, 0x1f7a8c, -.95, 1.6, 0); k.add(G.box(.08, .62, 1.45, .03), M.glass, 0x2b4a5c, -1.62, 1.78, 0, 0, 0, -.12); for (const s of [-1, 1]) { k.add(G.box(.8, .55, .05, .03), M.glass, 0x2b4a5c, -.95, 1.8, s * .9); k.add(G.sph(.16, 16), M.lamp, 0xfff2c8, -2.74, 1.15, s * .58, 0, 0, 0, .5, 1, 1); k.add(G.tor(.5, .09, 24, Math.PI), M.paint, 0x155a68, -1.75, .55, s * .86); k.add(G.box(.4, .1, .1, .03), M.metal, 0xd9dfe3, -2.7, .82, s * .5); }
    k.add(G.box(.1, .45, .9, .03), M.metal, 0xd9dfe3, -2.76, 1.1, 0); k.add(G.box(.12, .16, 1.85, .04), M.metal, 0xd9dfe3, -2.78, .72, 0); k.add(G.box(2.9, .1, 1.8, .02), M.wood, 0x9a6638, 1.1, .9, 0); for (const s of [-1, 1]) for (const y of [1.1, 1.36, 1.62]) k.add(G.box(2.9, .2, .06, .02), M.wood, 0xd9a566, 1.1, y, s * .88); for (const x of [-.3, 2.52]) for (const y of [1.1, 1.36, 1.62]) k.add(G.box(.06, .2, 1.76, .02), M.wood, 0xd9a566, x, y, 0); for (const x of [-.3, 1.1, 2.5]) for (const s of [-1, 1]) k.add(G.box(.09, .9, .09, .02), M.wood, 0x8a5a30, x, 1.3, s * .92);
    crate(k, .4, .96, .3, 0, 'berry', .9); crate(k, 1.4, .96, -.3, .1, 0xc2185b, .9); crate(k, 2, .96, .35, 0, 0xffd54f, .85); barrel(k, .5, .96, -.42, .8); k.at(-.95, .5, -.35, -Math.PI / 2, k => person(k, { shirt: 0x7a4a2a, pants: 0x35506b, hair: 0x2a1a12, sit: 1, work: 1 })); g.add(k.build());
    for (const [x, z] of [[-1.75, .82], [-1.75, -.82], [1.7, .82], [1.7, -.82]]) { const w = new Kit(); w.add(G.tor(.32, .15, 30), M.matte, 0x26282b); w.add(G.cyl(.24, .24, .16, 24), M.metal, 0xd9dfe3, 0, 0, 0, Math.PI / 2); for (let i = 0; i < 5; i++) w.add(G.sph(.03, 8), M.metal, 0x8a949c, Math.cos(i * 1.257) * .13, Math.sin(i * 1.257) * .13, z > 0 ? .09 : -.09); const m = w.build(); m.position.set(x, .47, z); g.add(m); truckW.push(m); } g.visible = false; scene.add(g); return g;
  }
  function stepTruck(dt) {
    const on = !!(GAME.truck && GAME.truck.on); let v = 0; if (truckPh === 'gone') { if (!on) return; truckPh = 'in'; truckX = 74; } if (truckPh === 'in') { const d = truckX - TRX; v = Math.min(13, d * 1.4 + .3); truckX -= Math.min(d, v * dt); if (d < .05) truckPh = 'here'; } if ((truckPh === 'here' || truckPh === 'in') && !on) { truckPh = 'out'; truckV = v; } if (truckPh === 'out') { truckV = Math.min(12, truckV + dt * 4); v = truckV; truckX -= v * dt; if (truckX < -84) truckPh = 'gone'; }
    truck.visible = truckPh !== 'gone'; const x = truckX, z = roadZ(x) + 1.25, s = 2.6 * .055 * Math.cos(x * .055 + .4); truck.position.set(x, hillH(x, z) + .02 + Math.sin(uT.value * 22) * .008, z); truck.rotation.y = -Math.atan(s); for (const w of truckW) w.rotation.z += v * dt / .47; truckBox.min.set(x - 3, 0, z - 1.1); truckBox.max.set(x + 2.8, 2.5, z + 1.1);
  }
  function truckLabel(s, slow) { const L = label('truck'), q = GAME.truck; if (!truck.visible || !q || !q.on) { L.e.style.display = 'none'; return; } put(L.e, truckX, 3, roadZ(truckX) + 1.25, s); if (slow) { const n = q.items.reduce((a, i) => a + i.n, 0), h = q.items.reduce((a, i) => a + i.have, 0); setTxt(L.b, 'Kamyon'); setTxt(L.s, 'Kalkış ' + mmss((q.until - Date.now()) / 1000)); L.fill.style.width = h / n * 100 + '%'; L.e.classList.toggle('note', q.items.some(i => i.have < i.n && GAME.inventory[i.k] > 0)); } }
  function fidLabel(id, o, s, slow) { const L = label(id); if (cam.dist > 64) { L.e.style.display = 'none'; return; } put(L.e, o.x, o.h + .3, o.z, s); if (!slow) return; const q = GAME.mel.on, rd = fidReady(); setTxt(L.b, 'Fidanlık'); setTxt(L.s, rd ? 'Filiz hazır' : q ? 'Filizleniyor ' + mmss((q.e - Date.now()) / 1000) : 'Dokun, çaprazla'); L.e.classList.toggle('note', !!rd); L.bar.style.display = q && !rd ? '' : 'none'; if (q) L.fill.style.width = clamp(100 - (q.e - Date.now()) / q.ms * 100, 0, 100) + '%'; }
  function chefLabel(id, o, s, slow) {
    const L = label(id); if (cam.dist > 64) { L.e.style.display = 'none'; return; } put(L.e, o.x, o.h + .4, o.z, s); if (!slow) return; if (!L.pop) { const w = document.createElement('div'); w.className = 'w-pops'; L.pop = document.createElement('button'); L.pop.className = 'w-pop get'; L.pop.setAttribute('aria-label', 'Yemekleri al'); L.pop.onclick = e => { e.stopPropagation(); chefTakeAll(L.pop); }; w.appendChild(L.pop); L.e.appendChild(w); }
    const C = GAME.chef, n = place || inTutorial() ? 0 : chefReady(), p = C.p.filter(q => !potReady(q)).sort((a, b) => a.end - b.end)[0]; const k = n + (n ? C.p.find(potReady).r : ''); if (L.pk !== k) { L.pk = k; L.pop.style.display = n ? '' : 'none'; if (n) L.pop.innerHTML = ITEMS_INFO[C.p.find(potReady).r].icon + `<b>${n}</b>`; }
    setTxt(L.b, 'Usta Mutfağı'); setTxt(L.s, n ? 'Yemek hazır' : p ? 'Pişiyor ' + mmss((p.end - Date.now()) / 1000) : 'Dokun, pişir'); L.bar.style.display = p ? '' : 'none'; if (p) L.fill.style.width = clamp(100 - (p.end - Date.now()) / p.ms * 100, 0, 100) + '%';
  }
  function itemLabel(id, o, s, slow) { const it = itemFind(id); if (it && it.t === 'mutfak') return chefLabel(id, o, s, slow); if (it && it.t === 'fidanlik') return fidLabel(id, o, s, slow); if (!it || (it.t !== 'kedievi' && it.t !== 'kumes')) return; const cat = it.t === 'kedievi', f = isFed(it), sh = cat || f || it.hs > 0 || GAME.inventory.balik > 0; const L = label(id); if (!sh || cam.dist > 60) { L.e.style.display = 'none'; return; } put(L.e, o.x, o.h + .5, o.z, s); if (slow) { if (!cat) { if (!L.pop) { const w = document.createElement('div'); w.className = 'w-pops'; L.pop = document.createElement('button'); L.pop.className = 'w-pop get'; L.pop.setAttribute('aria-label', 'Tavukları topla'); L.pop.onclick = e => { e.stopPropagation(); henTake(it, L.pop); }; w.appendChild(L.pop); L.e.appendChild(w); } const n = place || inTutorial() ? 0 : it.hs | 0; if (L.pk !== n) { L.pk = n; L.pop.style.display = n ? '' : 'none'; L.pop.innerHTML = svgI('drum') + `<b>${n}</b>`; } } setTxt(L.b, cat ? catName(it) : f ? it.hs >= HEN_MAX ? 'Kümes dolu' : 'Tavuk ' + mmss(henLeft(it) / 1000) : 'Tavuklar acıktı'); setTxt(L.s, f ? 'Tok ' + mmss((it.fed - Date.now()) / 1000) : cat ? 'Acıktı, dokun' : 'Dokun, balık ver'); L.bar.style.display = 'none'; } }

  // ---------- GECE, GÜNDÜZ, YAĞMUR ----------
  let night = 0, wet = 0, rainMesh, snowMesh, drift, flies, hemi, skyMat; const seaK = [1, 0, 0, 0]; const cA = new T.Color(), cB = new T.Color();
  function makeWeather() {
    const n = 900, p = new Float32Array(n * 6), e = new Float32Array(n * 2); for (let i = 0; i < n; i++) { const x = rr(-34, 34), y = rr(0, 26), z = rr(-34, 34); p.set([x, y, z, x, y, z], i * 6); e[i * 2 + 1] = 1; } const g = new T.BufferGeometry(); g.setAttribute('position', new T.BufferAttribute(p, 3)); g.setAttribute('e', new T.BufferAttribute(e, 1));
    rainMesh = new T.LineSegments(g, new T.ShaderMaterial({ transparent: true, depthWrite: false, uniforms: { uT, uA: { value: 0 } }, vertexShader: 'attribute float e; uniform float uT; void main(){ vec3 p=position; p.y=mod(p.y-uT*24.,26.)+e*.9; p.x+=e*.12; gl_Position=projectionMatrix*modelViewMatrix*vec4(p,1.); }', fragmentShader: 'uniform float uA; void main(){ gl_FragColor=vec4(.82,.9,1.,uA); }' })); rainMesh.frustumCulled = false; rainMesh.visible = false; scene.add(rainMesh);
    const sn = 1400, sp = new Float32Array(sn * 3); for (let i = 0; i < sn; i++) sp.set([rr(-34, 34), rr(0, 24), rr(-34, 34)], i * 3); const sg = new T.BufferGeometry(); sg.setAttribute('position', new T.BufferAttribute(sp, 3));
    snowMesh = new T.Points(sg, new T.ShaderMaterial({ transparent: true, depthWrite: false, uniforms: { uT, uA: { value: 0 }, uP: { value: 1 } }, vertexShader: 'uniform float uT,uP; void main(){ vec3 p=position; p.y=mod(p.y-uT*(1.6+fract(p.x*7.)),24.); p.x+=sin(uT*.8+p.z)*.7; p.z+=cos(uT*.6+p.x)*.5; vec4 v=modelViewMatrix*vec4(p,1.); gl_Position=projectionMatrix*v; gl_PointSize=clamp(uP*(70.+60.*fract(p.z*3.))/-v.z,1.5,9.*uP); }', fragmentShader: 'uniform float uA; void main(){ float d=length(gl_PointCoord-.5); gl_FragColor=vec4(1.,1.,1.,uA*smoothstep(.5,.15,d)); }' })); snowMesh.frustumCulled = false; snowMesh.visible = false; scene.add(snowMesh);
    drift = inst(paintGeo(leafBlade(.26, .09, .15, 3, 2, .05), 0xffffff), new T.MeshStandardMaterial({ side: T.DoubleSide, roughness: .8 }), 46, false); drift.visible = false;
    flies = inst(paintGeo(G.sph(.045, 6), 0xffffff), new T.MeshBasicMaterial({ color: 0xe8ff8a, transparent: true, opacity: 0 }), 50, false); flies.visible = false;
  }
  // seaK: ilkbahar, yaz, sonbahar, kış ağırlıkları; mevsim değişince yavaşça geçer
  function stepSeason(dt, jump) {
    const cur = seasonIdx(), k = jump ? 1 : Math.min(1, dt * .5); for (let i = 0; i < 4; i++) seaK[i] += ((i === cur ? 1 : 0) - seaK[i]) * k; const [sp, su, au, wi] = seaK;
    SEA.snow.value = wi; SEA.grass.m.value = su * .3 + au * .72; SEA.grass.c.value.set(lerp(1.9, 2.15, au), lerp(1.6, 1.3, au), .3); SEA.leafy.m.value = au * .95 + wi * .35; SEA.leafy.c.value.set(lerp(3.1, .9, wi), lerp(1.05, 1, wi), lerp(.12, .8, wi)); SEA.bloom.m.value = su * .85 + au * .85 + wi * .4; SEA.bloom.c.value.set(su * .32 + au * 1.35 + wi * 1.1 + sp, su * .72 + au * .5 + wi * 1.1 + sp, su * .14 + au * .1 + wi * 1.2 + sp);
    flowers.visible = wi < .5; const fc = Math.round(500 * clamp(1 - au * .75 - wi, 0, 1)); flowers.count = fc;
    snowMesh.visible = wi > .05; if (snowMesh.visible) { snowMesh.material.uniforms.uA.value = wi * (.35 + wet * .55); snowMesh.material.uniforms.uP.value = renderer.getPixelRatio() * H / 900; snowMesh.position.set(cam.x, 0, cam.z); }
    const dr = Math.max(sp, au); drift.visible = dr > .4 && wet < .5; if (drift.visible) { drift.material.color.set(sp > au ? 0xffb9d2 : 0xd9691e); const T0 = uT.value; for (let i = 0; i < 46; i++) { const a = i * 2.4, r = 3 + (i * 11 % 24), f = (T0 * .09 + i * .137) % 1; setM(drift, i, cam.x + Math.cos(a) * r + Math.sin(T0 * .7 + i) * 1.6 + f * 4, (1 - f) * 8 + .05, cam.z + Math.sin(a) * r + Math.cos(T0 * .5 + i) * 1.2, T0 + i, sp > au ? .6 : 1, undefined, T0 * 1.3 + i, Math.sin(T0 + i)); } drift.instanceMatrix.needsUpdate = true; }
  }
  const DAY_MS = 10 * 60000;
  function stepWeather(dt) {
    stepSeason(dt); const wi = seaK[3], au = seaK[2];
    const t = Date.now() % DAY_MS / DAY_MS, on = GAME.settings.night !== false, tn = on ? smooth(.6, .7, t) * (1 - smooth(.92, 1, t)) : 0, dusk = on ? Math.max(0, 1 - Math.abs(t - .62) / .07) + Math.max(0, 1 - Math.abs(t - .97) / .05) : 0; night = fin ? 1 : tn; wet += ((GAME.weather && GAME.weather.rain ? 1 : 0) - wet) * Math.min(1, dt * .8);
    sun.intensity = lerp(3.3, 1.3, night) * (1 - wet * .4); sun.color.copy(cA.set(0xffe6bd)).lerp(cB.set(0xff9a55), Math.min(1, dusk) * .75).lerp(cB.set(0xffd3a0), au * .4).lerp(cB.set(0xfff3e2), wi * .7).lerp(cB.set(0x9fbcff), night); sun.intensity *= 1 + wi * .12; hemi.intensity = lerp(.55, 1.05, night); hemi.color.set(0xcfe6ff).lerp(cB.set(0x6f8fd8), night); scene.environmentIntensity = lerp(.62, .3, night) * (1 - wet * .15);
    scene.fog.color.set(0xbfd8e6).lerp(cB.set(0xf0b48c), Math.min(1, dusk) * .5).lerp(cB.set(0x24375e), night).lerp(cB.set(0x8c9ba6), wet * .5); skyMat.uniforms.uN.value = night; skyMat.uniforms.uD.value = Math.min(1, dusk); skyMat.uniforms.uW.value = wet; M.lamp.emissiveIntensity = lerp(.7, 2.2, night); M.pool.opacity = night * .62;
    rainMesh.visible = wet > .03 && wi < .5; if (rainMesh.visible) { rainMesh.material.uniforms.uA.value = wet * .6; rainMesh.position.set(cam.x, 0, cam.z); }
    flies.visible = night > .05; if (flies.visible) { flies.material.opacity = night; const T0 = uT.value; for (let i = 0; i < 50; i++) { const a = i * 2.4, r = 3 + (i * 7 % 23); setM(flies, i, cam.x + Math.cos(a) * r + Math.sin(T0 * .5 + i) * 1.4, .8 + Math.sin(T0 * .9 + i * 1.7) * .55, cam.z + Math.sin(a) * r + Math.cos(T0 * .4 + i * 2) * 1.4, 0, .4 + Math.max(0, Math.sin(T0 * 2 + i * 3)) * .9); } flies.instanceMatrix.needsUpdate = true; }
  }

  // ---------- KÖYLÜLER ----------
  const FOLK = { cemile: { shirt: 0x9a4a6a, pants: 0x5a3f4a, hair: 0xb9b2aa, bun: 1, apron: 0xfff3dc, glass: 1 }, riza: { shirt: 0xb5662c, pants: 0x3f4a55, hair: 0x6d655e, beard: 0x7d756e, apron: 0x8a6a45 }, defne: { shirt: 0xffb534, pants: 0x4aa3c7, hair: 0x5a3018, tails: 1 }, nuri: { shirt: 0x2f6f8f, pants: 0x4a4f3a, hat: 0xd8c28a, beard: 0xe4e0d8 }, aylin: { shirt: 0x3f8f7a, pants: 0x35405a, hair: 0x2e1a12, long: 1, glass: 1 }, kerem: { shirt: 0x2c3140, pants: 0x232733, hair: 0x201a18, tie: 1 }, ben: { shirt: 0xd9363e, pants: 0x35506b, hat: 0xe9cf8a } };
  function folkExtra(k, o) {
    const H = o.hair || 0x4a2f1f; if (o.bun) { if (o.under) k.add(G.sph(.095, 18), M.matte, H, 0, 1.33, -.215); else k.add(G.sph(.1, 18), M.matte, H, 0, 1.62, -.12); } if (o.long) { k.add(G.lathe([[.001, 0], [.11, .012], [.175, .1], [.203, .24], [.2, .35], [.13, .46]], 56), M.matte, H, 0, 1.06, -.072, 0, 0, 0, 1, 1, .78); }
    if (o.tails) for (const s of [-1, 1]) { k.add(G.sph(.045, 12), M.paint, 0xe53950, s * .2, 1.42, -.05); k.add(G.lathe([[.001, 0], [.04, .05], [.07, .16], [.03, .26]], 16), M.matte, H, s * .245, 1.15, -.06, 0, 0, s * .22); }
    if (o.beard) { k.add(G.sph(.13, 20), M.matte, o.beard, 0, 1.315, .085, 0, 0, 0, 1.1, .75, .9); for (const s of [-1, 1]) k.add(G.cap(.018, .06, 8), M.matte, o.beard, s * .04, 1.372, .2, 0, 0, s * 1.2 + Math.PI / 2 * 0); }
    if (o.glass) { for (const s of [-1, 1]) k.add(G.tor(.046, .008, 22), M.metal, 0x4a3a30, s * .07, 1.43, .197); k.add(G.cyl(.006, .006, .05, 6), M.metal, 0x4a3a30, 0, 1.435, .2, 0, 0, Math.PI / 2); }
    if (o.tie) { const w = (a, y0, y1, c, off) => k.add(bodyShell(y0, y1, a, off), M.cloth, c); w(t => [-.03 - t * .5, .03 + t * .5], .84, 1.15, 0xf7f7f4, .008); w(t => [-.1 + t * .05, .1 - t * .05], .86, 1.1, 0xb3202c, .016); k.add(G.sph(.026, 12), M.cloth, 0xb3202c, ...onBody(0, 1.112, .006), 0, 0, 0, 1, .9, .6); for (const s of [-1, 1]) k.add(G.tube([0, .3, .6, 1].map(t => onBody(s * (.05 + t * .52), .83 + t * .31, .012)), .012, 14, 7), M.cloth, C(o.shirt).multiplyScalar(.75)); }
    if (o.toque) { k.add(G.lathe0([[.196, 0], [.2, .12], [.19, .12], [.185, 0]], 30), M.cloth, 0xffffff, 0, 1.53, -.02); k.add(G.sph(.225, 26), M.cloth, 0xffffff, 0, 1.71, -.02, 0, 0, 0, 1, .55, 1); for (let i = 0; i < 9; i++) k.add(G.sph(.085, 14), M.cloth, 0xffffff, Math.cos(i * .698) * .155, 1.72, -.02 + Math.sin(i * .698) * .155); }
  }
  function folkModel(id) { const k = new Kit(), o = FOLK[id]; person(k, o); const g = k.build(); if (id === 'defne') g.scale.setScalar(.8); return g; }
  const folk = {}; let vis = null; const VX = 5.2, VZ = x => roadZ(x) - 1.95;
  function getFolk(id) { if (!folk[id]) { folk[id] = { id, g: folkModel(id), ph: 0, ry: 0, joy: 0 }; folk[id].g.visible = false; scene.add(folk[id].g); } return folk[id]; }
  function stepVisit(dt) {
    const v = GAME.visit, who = v && v.who; if (fin) return; if (who && (!vis || vis.id !== who) && !life[who]) { if (vis) vis.g.visible = false; vis = getFolk(who); vis.x = 34; vis.z = VZ(34); vis.ph = 0; vis.st = 'in'; } if (!vis) return; vis.g.visible = true;
    let y = 0; if (who === vis.id && vis.st !== 'out') { if (walkTo(vis, VX, VZ(VX) + 0, 3.6, dt)) { vis.st = 'here'; let q = cam.yaw - vis.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); vis.ry += q * Math.min(1, dt * 4); } else { vis.z = VZ(vis.x); y = Math.abs(Math.sin(vis.ph * 2.6)) * .1; } }
    else { vis.st = 'out'; if (vis.joy > 0) { vis.joy -= dt; y = Math.abs(Math.sin(vis.joy * 9)) * .35; } else if (!dlgOpen()) { if (walkTo(vis, 40, VZ(40), 3.6, dt)) { vis.g.visible = false; vis = null; return; } vis.z = VZ(vis.x); y = Math.abs(Math.sin(vis.ph * 2.6)) * .1; } }
    vis.g.position.set(vis.x, hillH(vis.x, vis.z) + .03 + y, vis.z); vis.g.rotation.set(0, vis.ry, y ? Math.sin(vis.ph * 2.6) * .06 : 0);
  }
  // ---------- KÖYLÜLERİN GÜNLÜK HAYATI: gündüz çiftlikte dolaşır, işlerine bakar, gece eve döner ----------
  const life = {}, LIFE_OF = {
    riza: () => { const f = BUILDINGS_DB.filter(b => GAME.producers[b.id]).map(b => b.id), up = f.filter(i => GAME.producers[i].upgrading); return ['tamir', up.length ? up[0] : f.concat('house')[Math.random() * (f.length + 1) | 0]]; },
    defne: () => { const a = GAME.items.filter(i => i.t === 'kedievi' || i.t === 'kumes' || i.t === 'cesme').map(i => 'it:' + i.id); return a.length ? ['oyun', a[Math.random() * a.length | 0]] : ['oyun', 'tree']; },
    nuri: () => { const g = GAME.items.find(i => i.t === 'golet'); return g ? ['olta', 'it:' + g.id] : ['bak', 'house']; },
    cemile: () => { const m = GAME.items.find(i => i.t === 'mutfak'), a = ['market', ...(GAME.producers.jam_factory ? ['jam_factory'] : []), ...(m ? ['it:' + m.id] : [])]; return ['tat', a[Math.random() * a.length | 0]]; },
    aylin: () => { const a = GAME.items.filter(i => i.t === 'bank' || i.t === 'fidanlik' || i.t === 'ciceklik' || i.t === 'heykel').map(i => 'it:' + i.id).concat('tree'); return ['oku', a[Math.random() * a.length | 0]]; }
  };
  const PROP = {
    riza(k) { k.add(G.cyl(.022, .026, .42, 10), M.wood, 0xc08a50, .24, .86, .42, 1.1); k.add(G.box(.1, .1, .2, .02), M.metal, 0x7d868c, .24, .97, .6, 1.1); },
    nuri(k) { k.add(G.cyl(.01, .026, 1.9, 10), M.wood, 0xb98048, .16, 1.42, 1.0, 1.02); k.add(G.cyl(.004, .004, 1.75, 5), M.paint, 0xffffff, .16, 1.0, 1.82); k.add(G.sph(.05, 12), M.paint, 0xe53935, .16, .12, 1.82); },
    aylin(k) { for (const s of [-1, 1]) k.add(G.box(.2, .02, .27, .008), M.cloth, 0xfffaf0, s * .1, .99, .36, .55, 0, s * .2); k.add(G.box(.42, .018, .3, .008), M.cloth, 0xb23a5a, 0, .97, .352, .55); },
    cemile(k) { k.add(G.lathe0([[.001, 0], [.16, 0], [.2, .13], [.17, .14], [.15, .04]], 20), M.wood, 0xc08a50, 0, .8, .36); for (let i = 0; i < 6; i++) k.add(berryGeo(9), M.berry, 0xffffff, Math.cos(i) * .08, .93, .36 + Math.sin(i) * .08, 0, i, 0, .065); }
  };
  function sideCell(id) { // yapının hemen yanındaki boş kare
    const p = posOf(id); if (!p) return null; const [w, d] = rot(id, p.r | 0), L = []; for (let x = p.cx - 1; x <= p.cx + w; x++) for (let z = p.cz - 1; z <= p.cz + d; z++) { if (x >= p.cx && x < p.cx + w && z >= p.cz && z < p.cz + d) continue; if (inArea(x, z) && occ.get(key(x, z)) === undefined && !blocked.has(key(x, z))) L.push([x, z]); } if (!L.length) return null;
    const f = L.filter(q => q[1] >= p.cz + d), M2 = f.length && Math.random() < .92 ? f : L, q = M2[Math.random() * M2.length | 0], c = center(q[0], q[1], 1, 1), o = center(p.cx, p.cz, w, d); return { x: c[0] + rr(-.4, .4), z: c[1] + rr(-.3, .3), ox: o[0], oz: o[1] };
  }
  const lifeOK = id => isMet(id) && !fin && !inTutorial() && !(vis && vis.id === id) && ready, roadIn = () => [34, 26, 18, 11, VX].map(x => [x, VZ(x)]);
  function lifePick(a) { for (let i = 0; i < 4; i++) { const [act, o] = LIFE_OF[a.id](), s = sideCell(o); if (!s) continue; a.act = act; a.o = o; a.to = s; return s; } return null; }
  function stepLife(dt) {
    const v = GAME.visit, lim = qn === 'low' ? 2 : 5; let n = 0; for (const id of Object.keys(FRIENDS_DB)) {
      let a = life[id]; if (!lifeOK(id) || n >= lim) { if (a) { if (!(vis && vis.id === id)) a.f.g.visible = false; if (a.prop) a.prop.visible = false; delete life[id]; } continue; } n++;
      const f = getFolk(id), call = v && v.who === id, sleep = night > .55; if (!a) { if (call || sleep) continue; a = life[id] = { id, f, x: 0, z: 0, ry: 0, ph: Math.random() * 6, st: 'do', t: rr(8, 45), path: [], say: rr(8, 30) }; f.g.visible = true; const s = lifePick(a); if (!s) { delete life[id]; f.g.visible = false; continue; } if (stepLife.seen && stepLife.seen[id]) { a.x = 34; a.z = VZ(34); a.path = [...roadIn(), ...findPath(VX, VZ(VX), s.x, s.z)]; a.st = 'walk'; } else { a.x = s.x; a.z = s.z; } (stepLife.seen = stepLife.seen || {})[id] = 1; if (!a.f.prop && PROP[id]) { const k = new Kit(); PROP[id](k); a.f.prop = k.build(); a.f.g.add(a.f.prop); } }
      const pr = f.prop; let y = 0, lean = 0, tw = 0; a.t -= dt;
      if ((call || sleep) && a.st !== 'go') { a.st = 'go'; a.path = [...findPath(a.x, a.z, VX, VZ(VX)), ...(call ? [] : roadIn().reverse())]; }
      if (a.st === 'go' && !call && !sleep) { a.st = 'do'; a.t = 0; }
      if (a.st === 'walk' || a.st === 'go') { if (a.path.length) { const [x, z] = a.path[0]; if (walkTo(a, x, z, a.st === 'go' && call ? 4 : id === 'defne' ? 2.7 : 2, dt)) a.path.shift(); y = Math.abs(Math.sin(a.ph * 2.6)) * .085; tw = Math.sin(a.ph * 2.6) * .05; } else if (a.st === 'go') { if (call) { vis = f; f.x = a.x; f.z = a.z; f.ry = a.ry; f.ph = a.ph; f.st = 'in'; if (pr) pr.visible = false; delete life[id]; continue; } f.g.visible = false; if (pr) pr.visible = false; delete life[id]; continue; } else { a.st = 'do'; a.t = rr(35, 85); } }
      else {
        let q = Math.atan2(a.to.ox - a.x, a.to.oz - a.z) - a.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); a.ry += q * Math.min(1, dt * 4); const T0 = uT.value + a.ph;
        if (a.act === 'tamir') { lean = Math.max(0, Math.sin(T0 * 6)) * .16; if (Math.sin(T0 * 6) > .97 && !a.hit) { a.hit = 1; burst(a.x + Math.sin(a.ry) * .7, a.z + Math.cos(a.ry) * .7, [0xffe0a0, 0xd8b080], 3, .05); } if (Math.sin(T0 * 6) < 0) a.hit = 0; }
        else if (a.act === 'oyun') { const j = T0 % 5; y = j < 2.4 ? Math.abs(Math.sin(j * 5.2)) * .28 : 0; tw = j < 2.4 ? Math.sin(j * 5.2) * .09 : 0; }
        else if (a.act === 'olta') lean = -.04 + Math.sin(T0 * .7) * .03; else if (a.act === 'tat') { lean = Math.max(0, Math.sin(T0 * .9)) * .12; tw = Math.sin(T0 * 1.3) * .025; } else lean = .05 + Math.sin(T0 * .5) * .02;
        if (a.t <= 0 || !posOf(a.o)) { const s = lifePick(a); if (s) { a.path = findPath(a.x, a.z, s.x, s.z); a.st = 'walk'; } a.t = 20; }
      }
      if (pr) pr.visible = a.st === 'do' && !(id === 'nuri' && a.act !== 'olta') && !(id === 'riza' && a.act !== 'tamir') || id === 'cemile'; a.lean = a.lean === undefined ? lean : lerp(a.lean, lean, Math.min(1, dt * 10)); f.g.visible = true; f.g.position.set(a.x, hillH(a.x, a.z) + .05 + y, a.z); f.g.rotation.set(a.lean, a.ry, tw, 'YXZ');
      // arada bir kendi kendine konuşur
      if (a.until > Date.now()) continue; a.say -= dt; if (a.say <= 0) { a.say = rr(28, 60); if (cam.dist < 62 && !place && !document.hidden && !sheetOpenC() && !Object.values(life).some(q => q.until > Date.now())) lifeSay(id, lifeLine(id, a.act)); }
    }
  }
  function lifeSay(id, t) { const a = life[id]; if (!a) return; a.txt = t; a.until = Date.now() + 2600 + t.length * 45; }
  function lifeLabels(s) { const now = Date.now(); for (const id of Object.keys(FRIENDS_DB)) { const a = life[id], f = folk[id]; if (!f) continue; let e = f.say; const on = a && a.until > now && !place && !fin && cam.dist < 64; if (!on) { if (e) e.style.display = 'none'; continue; } if (!e) { e = f.say = document.createElement('div'); e.className = 'w-talk'; $('labels').appendChild(e); } if (e.textContent !== a.txt) e.textContent = a.txt; put(e, a.x, id === 'defne' ? 1.65 : 1.95, a.z, Math.max(.92, s)); } }
  function lifeHit() { for (const id in life) { const a = life[id]; if (a.f.g.visible && ray.ray.distanceSqToPoint(_v.set(a.x, .9, a.z)) < .3) return id; } return ''; }

  // ---------- RENK TEMALARI: çatı, duvar, kapı, tente ve çit rengi ----------
  let TINT = null; const tintOf = c => TINT && typeof c === 'number' && TINT.has(c) ? TINT.get(c) : c;
  const ROOFS = [0xb94a34, 0x8f3b2c, 0x4f7f9c, 0xcb6a3a, 0xe85f93], AWN = [0xd9363e, 0x3f8f4a, 0xe59a2f, 0xd32f45, 0xe5432f, 0xe9a23b, 0xf27ba6];
  function painted(part, i, fn, force) { const t = PAINTS[force || (GAME.paint && GAME.paint.on[part])]; if (!t || !t.r) return fn(); TINT = new Map(); for (const c of ROOFS) TINT.set(c, t.r[i % t.r.length]); AWN.forEach((c, j) => TINT.set(c, t.a[(i + (part === 'pazar' ? j : 0)) % t.a.length])); TINT.set(0x4a8f5a, t.d); TINT.set(0x8a2f3c, t.d); if (part === 'ev') TINT.set(0xfff4e0, t.w); if (part === 'cit') TINT.set(0xf4ead8, t.f); try { return fn(); } finally { TINT = null; } }
  function repaint(part) {
    const L = part === 'ev' ? ['house'] : part === 'pazar' ? ['market'] : part === 'tesis' ? BUILDINGS_DB.map(b => b.id).filter(i => objs[i]) : GAME.items.filter(i => i.t === 'cit').map(i => 'it:' + i.id); if (part === 'cit') delete protos.cit;
    const one = () => { const id = L.shift(); if (!id) return; const o = objs[id]; if (o) { scene.remove(o.g); if (!isItem(id)) o.g.traverse(m => m.geometry && m.geometry.dispose()); delete objs[id]; placeObj(id); if (part !== 'cit') burst(objs[id].x, objs[id].z + 2, [0xffffff, 0xffe08a, 0xff9ab5], 16); } setTimeout(one, part === 'cit' ? 0 : 60); }; one();
  }
  function paintShot(t) { const k = new Kit(); painted('ev', 0, () => TOWN.house(k), t); const g = new T.Group(); g.add(k.build()); return shot('house', g, 150); }

  function faceShot(id) { const g = id === 'ben' ? farmerModel().g : folkModel(id); if (id !== 'ben') g.scale.setScalar(1); return snapshot(g, new T.Vector3(0, 1.36 * (id === 'ben' ? g.scale.y : 1), 0), .86, id === 'ben' ? -.35 : .3); }
  function snapshot(g, c, r, yaw, n = 240) {
    const rt = new T.WebGLRenderTarget(n, n, { colorSpace: T.SRGBColorSpace, samples: 4 }), sc = new T.Scene(), cm = new T.PerspectiveCamera(30, 1, .1, 50); sc.environment = scene.environment; sc.environmentIntensity = .9; const l = new T.DirectionalLight(0xfff0d8, 2.6); l.position.set(-3, 5, 5); sc.add(l, new T.HemisphereLight(0xffffff, 0xb0a080, .9), g); cm.position.set(c.x + Math.sin(yaw) * r * 2, c.y + .12, c.z + Math.cos(yaw) * r * 2); cm.lookAt(c);
    const sn = SEA.snow.value; SEA.snow.value = 0; renderer.setRenderTarget(rt); renderer.setClearColor(0, 0); renderer.clear(); renderer.render(sc, cm); const px = new Uint8Array(n * n * 4); renderer.readRenderTargetPixels(rt, 0, 0, n, n, px); renderer.setRenderTarget(null); renderer.setClearColor(0, 1); rt.dispose(); SEA.snow.value = sn;
    const cv = document.createElement('canvas'); cv.width = cv.height = n; const x = cv.getContext('2d'), im = x.createImageData(n, n); for (let i = 0; i < n; i++) im.data.set(px.subarray((n - 1 - i) * n * 4, (n - i) * n * 4), i * n * 4); x.putImageData(im, 0, 0); return cv.toDataURL('image/png');
  }

  // ---------- KEDİ ODASI: yakından, tüylü, dokununca tepki veren kedi ----------
  const catRoom = (() => {
    let R = null, on = false, coat = -1; const V = T.Vector3, v1 = new V(), rc = new T.Raycaster(), nd = new T.Vector2(), hx = c => new T.Color(c);
    const uni = { uPt: { value: new V(0, -9, 0) }, uDr: { value: new V() }, uTm: { value: 0 }, uFN: { value: 13 }, uPf: { value: 1 } };
    // [ana renk, koyu çizgi, açık renk, göz]
    const PAL = [[0xe8953f, 0xb5601c, 0xfff0dc, 0x9ccc4a], [0x9aa0a6, 0x575e66, 0xf4f4f2, 0xb9d24f], [0x3a373c, 0x262428, 0xffffff, 0xf0c13a], [0xf8f4ec, 0xeee6d8, 0xffffff, 0x5fb4dc], [0xeed8b0, 0xd2b27e, 0xfffaf0, 0x7fc06a], [0xf6f1e8, 0xdb863e, 0xffffff, 0x9ccc4a]];
    const sm = (a, b, x) => { x = Math.min(1, Math.max(0, (x - a) / (b - a))); return x * x * (3 - 2 * x); };
    function furMat() {
      const m = new T.MeshStandardMaterial({ vertexColors: true, roughness: .95, envMapIntensity: .55 }); 
      m.onBeforeCompile = s => { Object.assign(s.uniforms, uni); s.vertexShader = s.vertexShader.replace('#include <common>', '#include <common>\nattribute float aLen; varying vec3 vFP; varying float vFH; varying float vFL; uniform vec3 uPt, uDr; uniform float uTm, uFN, uPf;').replace('#include <begin_vertex>', `#include <begin_vertex>
          float fh = float(gl_InstanceID) / uFN; vFP = position; vFH = fh; vFL = aLen; vec3 fw = (modelMatrix * vec4(position, 1.)).xyz; float fk = exp(-dot(fw - uPt, fw - uPt) * 16.);
          transformed += normal * aLen * uPf * fh * (1. - .45 * fk * min(1., length(uDr))) + (vec3(0., -.55, 0.) + vec3(sin(uTm * 1.3 + position.y * 4.), 0., 0.) * .1 + uDr * fk * 1.5) * aLen * fh * fh;`);
        s.fragmentShader = s.fragmentShader.replace('#include <common>', `#include <common>
          varying vec3 vFP; varying float vFH; varying float vFL; vec3 fhs(vec3 p){ p = fract(p * vec3(.1031, .1030, .0973)); p += dot(p, p.yxz + 33.33); return fract((p.xxy + p.yxx) * p.zyx); }`).replace('#include <color_fragment>', `#include <color_fragment>
          vec3 fq = mat3(.36, .48, -.8, -.8, .6, 0., .48, .64, .6) * vFP * 64. + sin(vFP.yzx * 31.) * .9 + sin(vFP.zxy * 57.) * .5; vec3 fi = floor(fq); vec3 fr = fhs(fi + 17.); float fd = length(fract(fq) - .5 - (fr - .5) * .35); float ft = .35 + .65 * fr.x; if (vFH > .001 && fd > .74 * (1. - vFH / ft)) discard;
          diffuseColor.rgb *= mix(.6, 1.1, vFH) * (.93 + .14 * fr.y);`); }; return m;
    }
    // ---- ayakta gövde: yürür, koşar, zıplar ----
    function stand(c, a, b, w, dk, tab, cal, leg, blob, mixc, S) {
      const P = (...k) => new V(...k), g = R.std = new T.Group(), tor = R.tor = new T.Group(); g.add(tor);
      const sb = p => { let o = a; if (tab) o = mixc(a, b, sm(.2, .7, Math.sin(p.z * 19 + Math.sin(p.y * 7) * .6)) * sm(.5, .66, p.y) * .9); if (cal) { o = mixc(o, b, blob(p, P(.1, .82, -.25), .36)); o = mixc(o, dk, blob(p, P(-.12, .82, .25), .32)); } return mixc(o, w, 1 - sm(.4, .52, p.y)); };
      tor.add(fur([[S(48, 32), [0, .62, 0], 0, [.265, .255, .52], sb, .065], [S(40, 28), [0, .63, .32], 0, [.255, .27, .26], sb, .07], [S(40, 28), [0, .62, -.34], 0, [.27, .275, .27], sb, .065], [S(32, 24), [0, .77, .46], [.5, 0, 0], [.185, .24, .19], sb, .075]]));
      R.lg4 = [[-1, 1], [1, 1], [-1, -1], [1, -1]].map(([s, f]) => { const p = new T.Group(); p.position.set(s * .15, .52, f > 0 ? .33 : -.37); const lc = q => leg(new V(q.x, q.y + .52, q.z)), L = [[new T.CapsuleGeometry(.08, .32, 8, 22, 8), [0, -.22, 0], 0, 0, lc, .03], [S(26, 18), [0, -.455, .045], 0, [.105, .068, .135], w, .022]]; if (f < 0) L.push([S(30, 22), [0, -.05, -.01], 0, [.12, .21, .18], q => sb(new V(q.x, q.y + .6, q.z - .37)), .05]); p.add(fur(L)); tor.add(p); return p; });
      const tl = R.tl2 = new T.Group(); tl.position.set(0, .7, -.56); const cv = new T.CatmullRomCurve3([[0, 0, .04], [0, .12, -.16], [.02, .4, -.27], [.06, .68, -.22], [.12, .84, -.1]].map(p => P(...p))), tp = p => { let o = tab ? mixc(a, b, sm(.2, .7, Math.sin(p.y * 19)) * .85) : cal ? mixc(b, dk, sm(.3, .6, p.y)) : a; return mixc(o, c < 3 ? w : o, sm(.6, .74, p.y)); }; tl.add(fur([[new T.TubeGeometry(cv, 50, .07, 16, false), [0, 0, 0], 0, 0, tp, .055], [S(18, 14), [.12, .84, -.1], 0, [.072, .072, .072], tp, .055]])); tor.add(tl); g.visible = false; R.cat.add(g);
    }
    const M = { x: 0, z: 0, ry: 0, v: 0, ph: 0, jy: 0, std: 0, rk: 0, pitch: 0, up: 0, sc: 1, cf: 1 }, ang = d => Math.atan2(Math.sin(d), Math.cos(d));
    // hedefe yürü: kalan mesafeyi döner
    function move(dt, tx, tz, sp) { const dx = tx - M.x, dz = tz - M.z, d = Math.hypot(dx, dz); if (d < .015) { M.v = 0; return 0; } const s = Math.min(d, sp * dt); M.ry += ang(Math.atan2(dx, dz) - M.ry) * Math.min(1, dt * 11); M.x += dx / d * s; M.z += dz / d * s; M.v = s / Math.max(dt, .001); M.ph += s * (sp > 1.6 ? 5.2 : 8.5); return d - s; }
    const turn = (dt, a) => { M.ry += ang(a - M.ry) * Math.min(1, dt * 7); };
    function rigStep(dt) {
      M.rk += (M.std - M.rk) * Math.min(1, dt * 12); if (Math.abs(M.std - M.rk) < .01) M.rk = M.std; const s = M.rk > .5, k = M.rk; R.body.visible = R.tail.visible = !s; R.std.visible = s; const q = 1 - .24 * Math.sin(Math.PI * k); R.cat.scale.set(1 + (1 - q) * .35, q, 1 + (1 - q) * .35);
      const run = M.v > 1.6, amp = Math.min(.75, M.v * (run ? .3 : .62)), up = M.up; R.lg4.forEach((l, i) => { const f = i < 2, off = run ? (f ? 0 : 2.3) + (i % 2) * .35 : (i === 0 || i === 3 ? 0 : Math.PI); l.rotation.x = Math.sin(M.ph + off) * amp + (f ? -up * 1.9 : up * .25); }); R.tor.rotation.x = -M.pitch + (run ? Math.sin(M.ph + 1) * .07 : 0); R.tor.position.y = Math.abs(Math.sin(M.ph)) * (run ? .06 : .018) * Math.min(1, M.v) + up * .02; R.tl2.rotation.z = Math.sin(st.t * 2.3) * .22; R.tl2.rotation.x = run ? -.75 : Math.sin(st.t * 1.7) * .1;
      const hp = R.head.position, cp = Math.cos(M.pitch), sp = Math.sin(M.pitch); hp.y += k * (-.21 + R.tor.position.y + sp * .56 - (1 - cp) * .7); hp.z += k * (.47 * cp - sp * .1); R.head.rotation.x -= k * M.pitch * .35;
      const cd = Math.hypot(M.x, M.z * 1.12), gy = -.26 * Math.max(1 - M.cf, sm(.6, .95, cd)); R.root.position.set(M.x, gy + M.jy + (M.cf > .5 ? Math.sin(sm(.55, 1, cd) * Math.PI) * .14 : 0), M.z); R.root.rotation.y = M.ry; R.root.scale.setScalar(M.sc); M.v = 0;
    }
    // ---- kamera: oda ve oyun görünümü ----
    function camStep(dt) {
      const H1 = R.home; if (!H1) return; const want = st.pm ? 1 : 0; R.ck = R.ck === undefined ? want : R.ck + (want - R.ck) * Math.min(1, dt * 4.5); if (Math.abs(want - R.ck) < .002) R.ck = want; const k = R.ck, kk = 2 * Math.tan(28 * Math.PI / 360), asp = W / H, D = wideD(), e = .6; if (R.rug) R.rug.scale.set(1 + k * 1.05, 1, 1 + k * .45); R.cm.aspect = asp; R.cm.position.set(0, mix3(1.35, .3 + Math.sin(e) * D, k), mix3(H1.d, .6 + Math.cos(e) * D, k)); R.cm.lookAt(0, mix3(1, .3, k), mix3(0, .6, k)); R.cm.setViewOffset(W, H, (H1.ox || 0) * (1 - k), H1.off * (1 - k), W, H); R.cm.updateProjectionMatrix(); R.cm.updateMatrixWorld();
      M.cf += ((st.pm ? 0 : 1) - M.cf) * Math.min(1, dt * 5); if (M.cf > .995) M.cf = 1; R.cush.position.set((1 - M.cf) * .3, 0, (1 - M.cf) * -1.45); R.cush.scale.setScalar(1 - (1 - M.cf) * .25);
    }
    function props2() {
      R.sun.shadow.camera.left = R.sun.shadow.camera.bottom = -5; R.sun.shadow.camera.right = R.sun.shadow.camera.top = 5; R.sun.shadow.camera.updateProjectionMatrix();
      const add = o => { o.visible = false; R.sc.add(o); return o; }, gl = tex(64, 64, c => { const g = c.createRadialGradient(32, 32, 1, 32, 32, 31); g.addColorStop(0, 'rgba(255,255,255,1)'); g.addColorStop(.22, 'rgba(255,60,60,1)'); g.addColorStop(1, 'rgba(255,0,0,0)'); c.fillStyle = g; c.fillRect(0, 0, 64, 64); });
      const dt = new T.Mesh(new T.PlaneGeometry(.34, .34), new T.MeshBasicMaterial({ map: gl, transparent: true, depthWrite: false, toneMapped: false })); dt.rotation.x = -Math.PI / 2; dt.renderOrder = 5; R.dot = add(dt);
      const wd = R.wand = add(new T.Group()); R.stick = mesh(new T.CylinderGeometry(.018, .03, 1, 10), flat(0x9a6a3a, .7)); R.str = mesh(new T.CylinderGeometry(.005, .005, 1, 6), flat(0xffffff)); R.fea = new T.Group(); for (let i = 0; i < 7; i++) { const l = mesh(leafBlade(.34 + i % 3 * .05, .09, .05, 5, 2, .06), flat([0xff5a7d, 0xffc531, 0x4fb8d8, 0xa66be0][i % 4], .8, { side: T.DoubleSide })); l.rotation.set(1.45, i * .9, 0, 'YXZ'); R.fea.add(l); } R.fea.add(mesh(new T.SphereGeometry(.04, 14, 10), flat(0xf5b82e, .3))); wd.add(R.stick, R.str, R.fea);
      const kt = tex(256, 256, (c, w, h) => { c.fillStyle = '#d3a266'; c.fillRect(0, 0, w, h); c.strokeStyle = 'rgba(120,75,30,.18)'; for (let y = 6; y < h; y += 8) { c.beginPath(); c.moveTo(0, y); c.lineTo(w, y); c.stroke(); } c.fillStyle = '#e8c591'; c.fillRect(w / 2 - 22, 0, 44, h); c.fillStyle = 'rgba(110,62,22,.75)'; const q = (x, y, r) => { c.beginPath(); c.arc(x, y, r, 0, 7); c.fill(); }; q(128, 148, 26); q(94, 112, 12); q(117, 94, 13); q(141, 94, 13); q(163, 112, 12); });
      const mt = flat(0xffffff, .9, { map: kt }); R.box = [0, 1, 2].map(() => { const g = add(new T.Group()); g.add(mesh(new T.BoxGeometry(.78, .82, .72), mt, 0, .41, 0), mesh(new T.BoxGeometry(.82, .05, .76), flat(0xc08f55, .9), 0, .8, 0)); return g; });
    }
    const stretch = (m, a, b) => { m.position.copy(a).add(b).multiplyScalar(.5); v1.copy(b).sub(a); const l = v1.length(); m.scale.set(1, l, 1); m.quaternion.setFromUnitVectors(new V(0, 1, 0), v1.divideScalar(l || 1)); };
    const plane = (x, y, axis, c) => { nd.set(x / W * 2 - 1, 1 - y / H * 2); rc.setFromCamera(nd, R.cm); const o = rc.ray.origin, d = rc.ray.direction, t = (c - o[axis]) / d[axis]; return rc.ray.at(t, new V()); };
    // ---- oyunlar ----
    let G = null; let BX = 1.12, B0 = -.75, B1 = 2.15; const wideD = () => { const kk = 2 * Math.tan(28 * Math.PI / 360), asp = W / H; return Math.max(3.9 / (kk * asp), (asp > 1.05 ? 5.1 : 5.6) / kk); };
    function startPlay(k) { { const kk = 2 * Math.tan(28 * Math.PI / 360), hw = wideD() * kk * W / H / 2; BX = clamp(hw * .74, 1.3, 3.5); B0 = -1.75; B1 = 2.35; }
      G = { k, t: 0, n: 0, left: k === 'lazer' || k === 'tuy' ? 30 : 0, cd: 1, pause: 0, jump: 0, on: false, p: new V(0, 0, 1), dist: 0 }; st.pm = k; st.touch = 0; setAct('sit', 1e9); M.sc = 1; R.dot.visible = R.wand.visible = false; R.box.forEach(b => b.visible = false); R.bowl.visible = R.fly.visible = R.zz.visible = false; R.root.visible = true;
      if (k === 'tuy') { G.f = new V(0, 1.1, .9); G.fv = new V(); G.p.set(0, 1.5, .9); R.wand.visible = true; } if (k === 'top') { G.s = 'wait'; G.b = new V(0, .23, 1.75); G.bv = new V(); G.max = 6; G.th = 0; } if (k === 'kutu') { G.max = 5; G.r = 0; { const q = clamp(BX * .72, .88, 1.7); G.bx = [-q, 0, q]; } G.c = 1; G.s = 'enter'; G.st = 0; R.box.forEach((b, i) => { b.visible = true; b.position.set(G.bx[i], .04, .45); }); }
    }
    function stopPlay() { G = null; st.pm = ''; M.sc = 1; M.jy = M.pitch = M.up = 0; R.root.visible = true; R.dot.visible = R.wand.visible = false; R.box.forEach(b => b.visible = false); setAct('sit', 5); }
    function ptr(e, x, y) {
      if (!G || G.done) return; const p = G.k === 'tuy' ? plane(x, y, 'z', .9) : plane(x, y, 'y', .05); if (e !== 'up') { if (G.k === 'tuy') G.p.set(clamp(p.x, -BX, BX), clamp(p.y, .55, 2.75), .9); else if (G.k === 'lazer') G.p.set(clamp(p.x, -BX, BX), 0, clamp(p.z, B0, B1)); G.on = true; } else G.on = false;
      if (G.k === 'top') { if (e === 'down') { G.tr = [[st.t, p.x, p.z]]; } else if (e === 'move' && G.tr) { G.tr.push([st.t, p.x, p.z]); if (G.tr.length > 7) G.tr.shift(); } else if (e === 'up' && G.tr && G.s === 'wait') { const a = G.tr[0], b = G.tr.at(-1), d = Math.max(.03, b[0] - a[0] || .08); let vx = (b[1] - a[1]) / d * .6, vz = (b[2] - a[2]) / d * .6; const l = Math.hypot(vx, vz); if (l < .8) { vx = (Math.random() - .5) * 2; vz = -2.6; } else if (l > 5.5) { vx *= 5.5 / l; vz *= 5.5 / l; } G.bv.set(vx, 1.6, vz); G.s = 'fly'; G.st = 0; G.th++; G.tr = null; catSay('pat'); } }
      if (G.k === 'kutu' && e === 'down' && G.s === 'pick') { let bi = 0, bd = 9; R.box.forEach((b, i) => { const q = b.position.clone(); q.y = .45; q.project(R.cm); const d = Math.hypot((q.x + 1) / 2 * W - x, (1 - q.y) / 2 * H - y); if (d < bd) { bd = d; bi = i; } }); if (bd > W * .26) return; G.pk = bi; G.s = 'show'; G.st = 0; G.ok = bi === G.c; if (G.ok) { G.n++; catEvt('catch'); } else catEvt('miss'); }
    }
    const look = (x, y, z, dt) => { const a = clamp(ang(Math.atan2(x - M.x, z - M.z) - M.ry), -1, 1), e = clamp(Math.atan2(y - (.9 + M.jy), Math.hypot(x - M.x, z - M.z) + .2), -.7, .8); G.lx = (G.lx || 0) + (a - (G.lx || 0)) * Math.min(1, dt * 10); G.ly = (G.ly || 0) + (e - (G.ly || 0)) * Math.min(1, dt * 10); R.head.rotation.y += G.lx * .8; R.head.rotation.x -= G.ly * .7; };
    function playStep(dt) {
      if (!G) return; const t = G.t += dt, tired = st.tired ? .72 : 1; G.cd -= dt; for (const q of R.eye) q.pu.scale.set(.075, .072, .048); if (G.left > 0 && !G.done && R.ck > .9) { G.left -= dt; if (G.left <= 0) { G.done = 1; catEvt('end', G.n); } }
      const X = M.x, Z = M.z;
      if (G.k === 'lazer') {
        const on = G.on && !G.done, px = G.p.x, pz = G.p.z; R.dot.visible = on; R.dot.position.set(px + Math.sin(t * 40) * .006, .062, pz); const dx = px - M.x, dz = pz - M.z, d = Math.hypot(dx, dz) || 1, REACH = .55;
        if (G.jump > 0) { G.jump -= dt; const k = 1 - Math.max(0, G.jump) / .36; M.x = mix3(G.a[0], G.b2[0], k); M.z = mix3(G.a[1], G.b2[1], k); M.jy = Math.sin(k * Math.PI) * .32; M.up = Math.sin(k * Math.PI) * .7; M.pitch = Math.cos(k * Math.PI) * .3; M.std = 1; if (G.jump <= 0) { M.jy = M.up = M.pitch = 0; const hx = M.x + Math.sin(M.ry) * REACH, hz = M.z + Math.cos(M.ry) * REACH, hit = on && Math.hypot(px - hx, pz - hz) < .32; catSay('pat'); if (hit) { G.n++; G.pause = .5; G.last = [px, pz]; catEvt('catch'); } else { G.pause = .14; catEvt('miss'); } G.cd = .35; } }
        else if (G.pause > 0) { G.pause -= dt; M.std = 1; M.up = G.last ? .16 + Math.abs(Math.sin(t * 16)) * .12 : 0; }
        else if (on) { M.up = 0; const fresh = !G.last || Math.hypot(px - G.last[0], pz - G.last[1]) > .5; if (fresh) G.last = null; M.std = fresh || d > .9 ? 1 : 0; G.idle = 0; if (!fresh) turn(dt, Math.atan2(dx, dz)); else if (d < 1.15 && G.cd < 0) { M.ry = Math.atan2(dx, dz); const k = Math.max(0, d - REACH) / d; G.a = [M.x, M.z]; G.b2 = [M.x + dx * k, M.z + dz * k]; G.jump = .36; } else if (d > 1) move(dt, px, pz, (2.9 + (BX - 1.12) * .55) * tired); else { turn(dt, Math.atan2(dx, dz)); R.tor.rotation.z = Math.sin(t * 22) * .03; } }
        else { G.idle = (G.idle || 0) + dt; if (G.idle > .8) { M.std = 0; turn(dt, 0); } } look(on ? px : 0, on ? 0 : 1.6, on ? pz : 5, dt);
      } else if (G.k === 'tuy') {
        const F = G.f, tx = G.p.x, ty = G.p.y - .42; G.fv.x += ((tx - F.x) * 46 - G.fv.x * 5) * dt; G.fv.y += ((ty - F.y) * 60 - G.fv.y * 8) * dt; F.x += G.fv.x * dt; F.y = Math.max(.12, F.y + G.fv.y * dt); if (G.hold > 0) { G.hold -= dt; F.x += (M.x - F.x) * Math.min(1, dt * 20); F.y += (.9 + M.jy - F.y) * Math.min(1, dt * 20); } R.fea.position.copy(F); R.fea.rotation.z = clamp(-G.fv.x * .3, -1, 1); R.fea.rotation.y += dt * 2; stretch(R.str, G.p, F); stretch(R.stick, G.p, new V(G.p.x * .5 + 1.9, G.p.y + 2, 1.5));
        if (G.jump > 0) { G.jump -= dt; const k = 1 - Math.max(0, G.jump) / .6; M.jy = Math.sin(k * Math.PI) * G.jh; M.up = Math.sin(k * Math.PI) * 1.15; M.pitch = Math.sin(k * Math.PI) * .75; M.std = 1; if (!G.chk && k >= .42) { G.chk = 1; if (Math.abs(F.x - M.x) < .34 && Math.abs(F.y - (1.05 + M.jy)) < .5) { G.n++; G.hold = .3; catEvt('catch'); } else catEvt('miss'); } if (G.jump <= 0) { M.jy = M.up = M.pitch = 0; G.cd = .3 + Math.random() * .35; catSay('pat'); } }
        else { const d = Math.abs(F.x - M.x); M.std = 1; if (d > .2) move(dt, F.x, .5, (2.4 + (BX - 1.12) * .5) * tired); else { turn(dt, 0); if (G.cd < 0 && !G.done) { G.jump = .6; G.chk = 0; G.jh = clamp(F.y - .8, .1, 1.3); catEvt('jump'); } } if (G.done) { M.std = 0; turn(dt, 0); } } look(F.x, F.y, 1.1, dt);
      } else if (G.k === 'top') {
        const b = G.b, v = G.bv, Y = R.yarn; if (G.s === 'fly') { G.st += dt; v.y -= 9 * dt; b.addScaledVector(v, dt); if (b.y < .23) { b.y = .23; if (v.y < -1) catSay('pat'); v.y = Math.abs(v.y) > .8 ? -v.y * .45 : 0; } const f = Math.exp(-dt * 1.15); v.x *= f; v.z *= f; if (Math.abs(b.x) > BX) { b.x = Math.sign(b.x) * BX; v.x *= -.7; } if (b.z < B0 || b.z > B1) { b.z = clamp(b.z, B0, B1); v.z *= -.7; } Y.rotation.x += v.z * dt / .19; Y.rotation.z -= v.x * dt / .19;
          if (G.st > .25) { M.std = 1; const dx = b.x - M.x, dz = b.z - M.z, d = Math.hypot(dx, dz) || 1; if (d > .55) move(dt, b.x + v.x * .15, b.z + v.z * .15, (3 + (BX - 1.12) * .5) * tired); else { turn(dt, Math.atan2(dx, dz)); if (Math.hypot(v.x, v.z) < 2.2 && b.y < .5) { G.s = 'bite'; G.st = 0; catEvt('catch'); G.n++; } } } }
        else if (G.s === 'bite') { G.st += dt; M.pitch = -.35 * Math.sin(Math.min(1, G.st / .35) * Math.PI); if (G.st > .4) { G.s = 'bring'; M.pitch = 0; } }
        else if (G.s === 'bring') { M.std = 1; const d = move(dt, 0, .85, 1.5 * tired); if (d < .05) { turn(dt, 0); if (Math.abs(ang(M.ry)) < .15) { G.s = 'drop'; G.st = 0; catSay('mrrp'); } } }
        else if (G.s === 'drop') { G.st += dt; b.lerp(v1.set(0, .23, 1.75), Math.min(1, dt * 7)); Y.rotation.x += dt * 5; if (G.st > .6) { G.s = 'wait'; if (G.th >= G.max && !G.done) { G.done = 1; catEvt('end', G.n); } } }
        else { M.std = 0; if (Math.hypot(M.x, M.z - .5) > .06 && G.th === 0) { M.std = 1; move(dt, 0, .5, 1.5); } else turn(dt, 0); }
        if (G.s === 'bite' && G.st > .2 || G.s === 'bring') { b.set(M.x + Math.sin(M.ry) * 1.1, .74 + Math.abs(Math.sin(M.ph)) * .02, M.z + Math.cos(M.ry) * 1.1); } Y.position.copy(b); look(b.x, b.y - .3, b.z, G.s === 'bring' ? 0 : dt);
      } else if (G.k === 'kutu') {
        G.st += dt; const B = R.box, s = G.st, lift = (i, h) => { B[i].position.y += (.04 + h - B[i].position.y) * Math.min(1, dt * 11); }; M.sc += (.44 - M.sc) * Math.min(1, dt * 6); M.std = 0;
        const inBox = () => { M.x = B[G.c].position.x; M.z = .45; };
        if (G.s === 'enter') { lift(G.c, 1); const d = move(dt, B[G.c].position.x, .45, 1.2); M.std = d > .03 ? 1 : 0; if (d < .03) turn(dt, 0); if (d < .03 && s > 1.3 && R.ck > .9) { G.s = 'cover'; G.st = 0; catSay('mik'); } }
        else if (G.s === 'cover') { inBox(); turn(dt, 0); B.forEach((b, i) => lift(i, 0)); if (s > .5) { G.s = 'mix'; G.st = 0; G.sw = 3 + G.r; G.cur = null; R.root.visible = false; catEvt('mix'); } }
        else if (G.s === 'mix') { const D = Math.max(.24, .5 - G.r * .06); if (!G.cur) { if (G.sw-- <= 0) { G.s = 'pick'; G.st = 0; catEvt('pick'); } else { const a = Math.floor(Math.random() * 3); G.cur = [a, (a + 1 + Math.floor(Math.random() * 2)) % 3, B.map(b => b.position.x), 0]; catSay('pat'); } } else { const [a, b, x, q] = G.cur, k = Math.min(1, q / D), e = k * k * (3 - 2 * k), z = Math.sin(k * Math.PI) * .55; B[a].position.x = mix3(x[a], x[b], e); B[b].position.x = mix3(x[b], x[a], e); B[a].position.z = .45 + z; B[b].position.z = .45 - z; G.cur[3] += dt; if (k >= 1) G.cur = null; } }
        else if (G.s === 'pick') { const b = B[G.c]; if (s % 3 > 2.7) b.rotation.z = Math.sin(s * 40) * .012; }
        else if (G.s === 'show') { B.forEach(b => b.rotation.z = 0); inBox(); R.root.visible = true; turn(dt, 0); lift(G.pk, 1.05); if (!G.ok && s > .55) lift(G.c, 1.05); if (G.ok && s < .5) M.jy = Math.sin(s / .5 * Math.PI) * .3; else M.jy = 0; if (s > 1.7) { G.r++; if (G.r >= G.max) { if (!G.done) { G.done = 1; catEvt('end', G.n); } } else { G.s = 'cover'; G.st = 0; } } }
      } if (G) G.dist += Math.hypot(M.x - X, M.z - Z);
    }
    // evdeyken: gezinti sonrası minderine döner
    function homeStep(dt) {
      M.jy = M.pitch = M.up = 0; M.sc += (1 - M.sc) * Math.min(1, dt * 6); const a = st.act;
      if (a === 'gez') { const w = [[-.3, .95], [.42, .95], [0, 0]], i = st.wp | 0; M.std = 1; if (i > 2) return setAct('sit'); if (move(dt, w[i][0], w[i][1], .75) < .04) { st.wp = i + 1; if (i < 2) catSay(Math.random() < .5 ? 'mrrp' : 'mik'); } return; }
      if (a === 'gerin') { M.std = 1; const k = Math.sin(Math.min(1, st.at / 3) * Math.PI); M.pitch = -.42 * k; M.up = .75 * k; turn(dt, .75); return; }
      const d = Math.hypot(M.x, M.z); if (d > .02) { M.std = 1; move(dt, 0, 0, d > 1.4 ? 2 : 1.1); } else { M.x = M.z = 0; M.std = 0; turn(dt, 0); }
    }
    // parçaları birleştir: renk işlevi konuma göre boyar, len tüy boyu
    function fur(parts) {
      const L = parts.map(([g, p, r, s, col, len]) => { g = g.clone(); g.deleteAttribute('uv'); g.applyMatrix4(new T.Matrix4().compose(new V(...p), new T.Quaternion().setFromEuler(new T.Euler(...(r || [0, 0, 0]))), new V(...(s || [1, 1, 1])))); g.computeVertexNormals(); const P = g.attributes.position, n = P.count, C = new Float32Array(n * 3), A = new Float32Array(n); for (let i = 0; i < n; i++) { v1.fromBufferAttribute(P, i); const c = typeof col === 'function' ? col(v1) : col; C.set([c.r, c.g, c.b], i * 3); A[i] = typeof len === 'function' ? len(v1) : len; } g.setAttribute('color', new T.BufferAttribute(C, 3)); g.setAttribute('aLen', new T.BufferAttribute(A, 1)); return g; });
      const b = T.mergeGeometries(L), q = new T.InstancedBufferGeometry(); q.index = b.index; for (const k in b.attributes) q.setAttribute(k, b.attributes[k]); q.instanceCount = R.N; q.isFur = true; const m = new T.Mesh(q, R.fm); m.frustumCulled = false; const sh = new T.Mesh(b, R.sm); sh.castShadow = true; m.receiveShadow = true; const G0 = new T.Group(); G0.add(m, sh); return G0;
    }
    const flat = (c, r = .6, x = {}) => new T.MeshStandardMaterial({ color: c, roughness: r, envMapIntensity: .6, ...x });
    const tex = (w, h, fn, rx, ry) => { const cv = document.createElement('canvas'); cv.width = w; cv.height = h; fn(cv.getContext('2d'), w, h); const t = new T.CanvasTexture(cv); t.colorSpace = T.SRGBColorSpace; t.anisotropy = 4; if (rx) { t.wrapS = t.wrapT = T.RepeatWrapping; t.repeat.set(rx, ry); } return t; };
    const mesh = (g, m, x = 0, y = 0, z = 0, rx = 0, ry = 0, rz = 0) => { const o = new T.Mesh(g, m); o.position.set(x, y, z); o.rotation.set(rx, ry, rz); o.castShadow = o.receiveShadow = true; return o; };
    function room() {
      const S = R.sc, add = (...a) => S.add(...a);
      const wood = tex(512, 512, (c, w, h) => { for (let i = 0; i < 4; i++) { c.fillStyle = ['#c9935a', '#bf884f', '#d09c63', '#c48d54'][i]; c.fillRect(i * 128, 0, 128, h); c.strokeStyle = 'rgba(110,65,25,.16)'; for (let k = 0; k < 16; k++) { c.lineWidth = 1 + k % 3; c.beginPath(); const x = i * 128 + 6 + k * 7.6; c.moveTo(x, 0); c.bezierCurveTo(x + 7, h * .3, x - 7, h * .6, x, h); c.stroke(); } c.fillStyle = 'rgba(70,38,12,.55)'; c.fillRect(i * 128, 0, 3, h); c.fillRect(i * 128, i * 131 % 512, 128, 3); } }, 6.75, 5.4);
      add(mesh(new T.PlaneGeometry(36, 18), flat(0xffffff, .55, { map: wood }), 0, 0, 5, -Math.PI / 2)); const wall = tex(256, 256, (c, w, h) => { c.fillStyle = '#f3dfc0'; c.fillRect(0, 0, w, h); c.fillStyle = '#ecd3ae'; for (let i = 0; i < 4; i++) c.fillRect(i * 64, 0, 30, h); c.fillStyle = '#d9576d'; for (let i = 0; i < 4; i++) for (let j = 0; j < 4; j++) { const x = i * 64 + 47, y = j * 64 + 20 + i % 2 * 32; c.beginPath(); c.moveTo(x, y + 8); c.quadraticCurveTo(x - 9, y - 1, x - 5, y - 5); c.quadraticCurveTo(x, y - 7, x + 5, y - 5); c.quadraticCurveTo(x + 9, y - 1, x, y + 8); c.fill(); } c.fillStyle = '#6fa457'; for (let i = 0; i < 4; i++) for (let j = 0; j < 4; j++) c.fillRect(i * 64 + 44, j * 64 + 12 + i % 2 * 32, 6, 3); }, 15.75, 5); add(mesh(new T.PlaneGeometry(36, 11), flat(0xffffff, .95, { map: wall }), 0, 5.4, -2.3)); const pn = flat(0xfffaf0, .6);
      add(mesh(new T.BoxGeometry(36, .95, .08), pn, 0, .47, -2.25), mesh(new T.BoxGeometry(36, .1, .16), pn, 0, .98, -2.22)); for (let i = -18; i <= 17; i++) add(mesh(new T.BoxGeometry(.04, .8, .02), flat(0xe6dac6, .7), i * .9 + .45, .48, -2.2));
      R.win = mesh(new T.PlaneGeometry(1.9, 1.7), new T.MeshBasicMaterial({ toneMapped: false }), 0, 2.3, -2.27); R.win.castShadow = false; add(R.win); for (const [w, h, x, y] of [[2.14, .13, 0, .9], [2.3, .15, 0, -.92], [.13, 1.9, -1, 0], [.13, 1.9, 1, 0], [.06, 1.8, 0, 0], [2, .06, 0, .1]]) add(mesh(new T.BoxGeometry(w, h, .14), pn, x, 2.3 + y, -2.2));
      const cu = flat(0xd9576d, .9, { side: T.DoubleSide }); for (const s of [-1, 1]) { const g = new T.PlaneGeometry(.62, 2.15, 24, 6), P = g.attributes.position; for (let i = 0; i < P.count; i++) { const y = P.getY(i), x = P.getX(i), k = 1 - .3 * Math.exp(-((y + .35) ** 2) * 8); P.setX(i, x * k); P.setZ(i, Math.sin(x * 34) * .05); } g.computeVertexNormals(); add(mesh(g, cu, s * 1.12, 2.32, -2.05)); } add(mesh(new T.CylinderGeometry(.03, .03, 3.1, 12), flat(0x9a6a3a), 0, 3.41, -2.05, 0, 0, Math.PI / 2));
      const fr = (x, y, w, h, c) => add(mesh(new T.BoxGeometry(w, h, .07), flat(0x9a6a3a), x, y, -2.24), mesh(new T.PlaneGeometry(w - .13, h - .13), flat(0xffffff, .9, { map: tex(128, 128, c) }), x, y, -2.19)); fr(-2.35, 2.55, .82, .82, (c, w, h) => { c.fillStyle = '#fff6e2'; c.fillRect(0, 0, w, h); c.fillStyle = '#d9304a'; c.beginPath(); c.moveTo(64, 108); c.bezierCurveTo(14, 76, 20, 36, 64, 42); c.bezierCurveTo(108, 36, 114, 76, 64, 108); c.fill(); c.fillStyle = '#4c9a3a'; for (let i = -2; i <= 2; i++) { c.beginPath(); c.ellipse(64 + i * 13, 40 - Math.abs(i) * -3, 6, 14, i * .5, 0, 7); c.fill(); } c.fillStyle = '#ffe08a'; for (let i = 0; i < 9; i++) c.fillRect(40 + i * 17 % 48, 58 + i * 11 % 34, 3, 5); });
      const rug = tex(512, 512, (c, w) => { for (const [r, k] of [[256, '#a63a55'], [240, '#f6e3c4'], [222, '#d9576d'], [180, '#f6e3c4'], [168, '#5f9a6a'], [136, '#f6e3c4'], [124, '#d9576d']]) { c.fillStyle = k; c.beginPath(); c.arc(256, 256, r, 0, 7); c.fill(); } c.fillStyle = '#f6e3c4'; for (let i = 0; i < 22; i++) { const a = i / 22 * 6.283; c.beginPath(); c.arc(256 + Math.cos(a) * 201, 256 + Math.sin(a) * 201, 9, 0, 7); c.fill(); } c.strokeStyle = 'rgba(80,20,30,.12)'; for (let r = 4; r < 256; r += 5) { c.beginPath(); c.arc(256, 256, r, 0, 7); c.stroke(); } }); add(R.rug = mesh(new T.CylinderGeometry(1.85, 1.87, .04, 64), [flat(0xa63a55, 1), flat(0xffffff, 1, { map: rug }), flat(0xa63a55, 1)], 0, .02, .1));
      const cs = new T.SphereGeometry(1, 48, 24), P = cs.attributes.position; for (let i = 0; i < P.count; i++) { const y = P.getY(i), k = Math.sign(y) * Math.pow(Math.abs(y), .8), a = Math.atan2(P.getZ(i), P.getX(i)); P.setY(i, k * (.18 + Math.sin(a * 9) * .012 * (1 - Math.abs(y)))); P.setX(i, P.getX(i) * .92); P.setZ(i, P.getZ(i) * .76); } cs.computeVertexNormals(); R.cush = new T.Group(); R.cush.add(mesh(cs, flat(0x5b86ae, .95), 0, .2, -.02), mesh(new T.TorusGeometry(.8, .02, 10, 80), flat(0xf6e3c4, .9), 0, .2, -.02, Math.PI / 2)); R.cush.children[1].scale.set(1.15, .95, 1); add(R.cush); R.root = new T.Group(); add(R.root);
      // saksıda çilek
      const pot = new T.Group(); pot.add(mesh(new T.LatheGeometry([[.001, 0], [.19, 0], [.27, .38], [.3, .38], [.3, .46], [.25, .46], [.23, .4]].map(p => new T.Vector2(...p)), 32), flat(0xc4693d, .8))); const lf = flat(0x4f9a3f, .7, { side: T.DoubleSide }), bg = berryGeo(28); for (let i = 0; i < 13; i++) { const a = i * 2.4, l = mesh(leafBlade(.42 + i % 3 * .08, .15, .16, 5, 2, .3), lf, 0, .42, 0); l.rotation.set(-.25 - i % 3 * .3, a, 0, 'YXZ'); pot.add(l); } const rb = flat(0xd9263c, .35); for (let i = 0; i < 5; i++) { const a = i * 1.25 + .4, b = mesh(bg, rb, Math.sin(a) * .31, .42 + i % 2 * .06, Math.cos(a) * .31); b.scale.setScalar(.085); pot.add(b); } pot.position.set(-1.35, 0, -1.3); pot.scale.setScalar(1.35); add(pot);
      R.bowl = new T.Group(); R.bowl.add(mesh(new T.LatheGeometry([[.001, .02], [.2, .02], [.25, 0], [.29, .02], [.26, .14], [.24, .14], [.17, .05], [.001, .045]].map(p => new T.Vector2(...p)), 40), flat(0x3f8fbf, .35))); R.food = { sut: mesh(new T.CylinderGeometry(.21, .19, .02, 32), flat(0xffffff, .25), 0, .1, 0), balik: new T.Group(), tavuk: new T.Group() };
      const fg = R.food.balik, fb = mesh(new T.SphereGeometry(1, 24, 16), flat(0x5f9fc0, .3), 0, .15, 0); fb.scale.set(.17, .06, .075); fg.add(fb); const ft = mesh(new T.ConeGeometry(.075, .12, 3), flat(0x3f7fa3, .4), -.2, .15, 0, 0, 0, -Math.PI / 2); fg.add(ft, mesh(new T.SphereGeometry(.013, 8, 8), flat(0x111111), .11, .175, .05)); const tg = R.food.tavuk, tb = mesh(new T.SphereGeometry(1, 24, 16), flat(0xb8652a, .45), .05, .16, 0); tb.scale.set(.12, .08, .09); tg.add(tb, mesh(new T.CapsuleGeometry(.02, .14, 6, 10), flat(0xfff3dc), -.12, .15, 0, 0, 0, Math.PI / 2), mesh(new T.SphereGeometry(.03, 12, 10), flat(0xfff3dc), -.2, .165, .015), mesh(new T.SphereGeometry(.03, 12, 10), flat(0xfff3dc), -.2, .14, -.015)); for (const k in R.food) { R.food[k].visible = false; R.bowl.add(R.food[k]); } R.bowl.position.set(0, .31, .84); R.bowl.scale.setScalar(.88); R.bowl.visible = false; add(R.bowl);
      const l = R.sun = new T.DirectionalLight(0xffe9c8, 2.7); l.position.set(3.2, 5.2, 4.6); l.target.position.set(0, .8, 0); l.castShadow = true; l.shadow.mapSize.set(1024, 1024); Object.assign(l.shadow.camera, { left: -3, right: 3, top: 3.4, bottom: -2.2, near: 1, far: 14 }); l.shadow.bias = -.0012; l.shadow.normalBias = .03; l.shadow.radius = 4; const rim = new T.DirectionalLight(0xbfe0ff, 1.1); rim.position.set(-3, 3, -2); add(l, l.target, rim, new T.HemisphereLight(0xfff4e2, 0xd8b48c, 1.35)); S.environment = scene.environment; S.environmentIntensity = .28;
    }
    function build(c) {
      if (R.cat) { R.root.remove(R.cat); R.cat.traverse(o => { if (o.geometry) o.geometry.dispose(); }); } coat = c; const [A, B, C, E] = PAL[c], a = hx(A), b = hx(B), w = hx(C), cal = c === 5, dk = hx(0x3a3230), tm = new T.Color(), S = (n = 40, m = 28) => new T.SphereGeometry(1, n, m), tab = c < 2 || c === 4;
      const blob = (p, q, r) => 1 - sm(r * .75, r, p.distanceTo(q)), P = (...k) => new V(...k), mixc = (x, y, k) => tm.copy(x).lerp(y, k).clone();
      const body = p => { let o = a; if (tab) o = mixc(a, b, sm(.25, .75, Math.sin(p.y * 21 + Math.sin(p.x * 5) * .8)) * sm(-.12, -.3, p.z - Math.abs(p.x) * .75) * .9); if (cal) { o = mixc(o, b, blob(p, P(-.36, .5, -.1), .36)); o = mixc(o, dk, blob(p, P(.38, .62, -.1), .34)); } return mixc(o, w, sm(.06, .24, p.z - Math.abs(p.x) * .55 - .02) * sm(.2, .4, p.y)); };
      const leg = p => { let o = tab ? mixc(a, b, sm(.3, .8, Math.sin(p.y * 34)) * .75) : cal && p.x > 0 ? mixc(a, b, sm(.25, .4, p.y)) : a; return mixc(o, w, 1 - sm(.12, .2, p.y)); };
      const cat = R.cat = new T.Group(), bd = R.body = new T.Group(); cat.add(bd); const L = [[S(48, 36), [0, .62, 0], 0, [.35, .5, .32], body, .075], [S(48, 32), [0, .4, -.17], 0, [.46, .4, .45], body, .075], [S(), [0, .74, .15], [.2, 0, 0], [.27, .3, .22], body, .1]];
      const legs = s => [[new T.CapsuleGeometry(.098, .44, 8, 24, 10), [s * .15, .33, .27], [-.06, 0, s * .05], 0, leg, .035], [S(28, 18), [s * .16, .085, .36], 0, [.125, .09, .16], w, .025]]; L.push(...legs(-1)); for (const s of [-1, 1]) L.push([S(), [s * .33, .29, .06], [0, s * .25, 0], [.2, .27, .33], p => { const o = body(p.clone().setZ(p.z - .3)); return tab ? mixc(a, b, sm(.3, .8, Math.sin(p.y * 24 + p.z * 8)) * .7) : cal ? mixc(a, s < 0 ? b : dk, blob(p, P(s * .5, .4, 0), .3)) : o; }, .06], [S(28, 18), [s * .36, .075, .3], [0, s * .3, 0], [.11, .08, .19], w, .025]);
      bd.add(fur(L)); const lg = R.leg = new T.Group(), lin = new T.Group(); lg.position.set(.15, .56, .24); lin.position.set(-.15, -.56, -.24); lin.add(fur(legs(1))); lg.add(lin); bd.add(lg); const pd = flat(0x7a5a55, .7); for (const s of [-1, 1]) for (const q of [-.045, .045]) { const m = mesh(new T.CapsuleGeometry(.006, .05, 4, 6), pd, s * .16 + q, .1, .522, .75); m.castShadow = false; (s > 0 ? lin : bd).add(m); }
      const tl = R.tail = new T.Group(); tl.position.set(0, .14, -.5); const cv = new T.CatmullRomCurve3([[0, 0, 0], [.32, -.03, -.06], [.6, -.04, .16], [.7, -.04, .48], [.6, -.02, .78], [.44, .02, .9]].map(p => P(...p))), tg = new T.TubeGeometry(cv, 60, .078, 18, false), tp = p => { const t = sm(.62, .8, p.z); let o = tab ? mixc(a, b, sm(.2, .7, Math.sin((p.x + p.z) * 17)) * .85) : cal ? mixc(b, dk, sm(.2, .5, p.x) * (1 - sm(.3, .6, p.z))) : a; return mixc(o, c === 2 || c === 0 || c === 1 ? w : o, t); }; tl.add(fur([[tg, [0, 0, 0], 0, 0, tp, .06], [S(20, 14), [.44, .02, .9], 0, [.08, .08, .08], tp, .06]])); cat.add(tl);
      const hd = R.head = new T.Group(); hd.position.set(0, 1.04, .08); cat.add(hd); const eye = [P(-.17, .25, .47), P(.17, .25, .47)], hl = l => p => l * Math.min(sm(.075, .15, p.distanceTo(eye[0])), sm(.075, .15, p.distanceTo(eye[1]))) * sm(.03, .1, p.distanceTo(P(0, .15, .52)));
      const hc = p => { let o = a; if (tab) { const st = sm(.35, .8, Math.sin(Math.abs(p.x) * 42 + 1.4)) * sm(.36, .46, p.y) * (1 - sm(.24, .3, Math.abs(p.x))); const ck = sm(.4, .8, Math.sin(p.y * 40 + Math.abs(p.x) * 10)) * sm(.29, .36, Math.abs(p.x)) * (1 - sm(.3, .42, p.y)); o = mixc(a, b, Math.max(st, ck) * .9); } if (cal) { o = mixc(o, b, blob(p, P(-.28, .42, .2), .33)); o = mixc(o, dk, blob(p, P(.3, .42, .16), .33)); } return mixc(o, w, c === 3 ? 1 : Math.max((1 - sm(.02, .2, p.y + Math.abs(p.x) * .25)) * sm(.1, .3, p.z), (1 - sm(.03, .085, Math.abs(p.x) + Math.max(0, p.y - .2) * .25)) * (c === 0 || c === 2 ? sm(.2, .35, p.z) * (1 - sm(.36, .46, p.y)) : 0))); };
      const H = [[S(56, 44), [0, .22, .1], 0, [.44, .37, .375], hc, hl(.055)]]; for (const s of [-1, 1]) H.push([S(36, 26), [s * .2, .1, .2], 0, [.215, .175, .22], hc, hl(.075)], [S(24, 18), [s * .075, .085, .42], 0, [.1, .078, .085], w, hl(.022)]); H.push([S(20, 14), [0, .02, .37], 0, [.085, .06, .08], w, .03]); hd.add(fur(H));
      R.ear = [-1, 1].map(s => { const e = new T.Group(); e.position.set(s * .27, .46, .09); const cg = new T.ConeGeometry(.17, .33, 28, 8), p = cg.attributes.position; for (let i = 0; i < p.count; i++) { const k = (p.getY(i) + .165) / .33, r = 1 + Math.sin(k * 3.1) * .22; p.setX(i, p.getX(i) * r); p.setZ(i, p.getZ(i) * r * .45 - k * k * .02); } const ec = cal ? (s < 0 ? b : dk) : tab ? mixc(a, b, .35) : a; e.add(fur([[cg, [0, .11, 0], 0, 0, ec, .035]])); const ig = cg.clone(); ig.scale(.66, .74, .5); e.add(mesh(ig, flat(0xf0a6a6, .9), 0, .085, .062)); hd.add(e); return e; });
      const bk = flat(0x15110f, .12), hi = new T.MeshBasicMaterial({ color: 0xffffff }); R.iris = []; R.eye = [-1, 1].map(s => { const g = new T.Group(); g.position.set(s * .17, .25, .402); g.rotation.set(-.05, s * .2, 0); g.scale.z = .84; const ig = S(32, 24), p = ig.attributes.position, C2 = new Float32Array(p.count * 3); R.iris.push(ig); ig.setAttribute('color', new T.BufferAttribute(C2, 3)); const ball = mesh(ig, new T.MeshStandardMaterial({ vertexColors: true, roughness: .08, envMapIntensity: 1.2 })); ball.scale.setScalar(.108); ball.castShadow = false; const pu = mesh(S(24, 16), bk, 0, 0, .062); pu.castShadow = false; const h1 = mesh(S(10, 8), hi, .028, .036, .103), h2 = mesh(S(8, 6), hi, -.026, -.03, .102); h1.scale.setScalar(.017); h2.scale.setScalar(.009); h1.castShadow = h2.castShadow = false;
        const lid = new T.Group(), dm = new T.SphereGeometry(.119, 36, 14, 0, Math.PI * 2, 0, Math.PI / 2), lc = cal ? (s < 0 ? b : dk) : a; lid.add(fur([[dm, [0, 0, 0], 0, 0, lc, p => .02 * sm(0, .03, p.y)]]), mesh(new T.TorusGeometry(.118, .009, 8, 40), flat(c === 2 ? 0x0c0b0c : 0x4a3428, .7), 0, 0, 0, Math.PI / 2)); lid.children[0].children[1].castShadow = false; lid.children[1].castShadow = false; g.add(ball, pu, h1, h2, lid); lid.rotation.order = 'ZXY'; hd.add(g); return { g, pu, lid, s, h: [h1, h2] }; });
      const ns = mesh(S(24, 16), flat(0xe2808c, .35), 0, .155, .505); ns.scale.set(.042, .028, .026); hd.add(ns); const ml = flat(0x5a3a35, .8), tb = (pts, r) => { const m = mesh(new T.TubeGeometry(new T.CatmullRomCurve3(pts.map(p => P(...p))), 16, r, 6), ml); m.castShadow = false; return m; }; hd.add(tb([[0, .13, .52], [0, .1, .523]], .006)); for (const s of [-1, 1]) hd.add(tb([[0, .1, .523], [s * .03, .076, .524], [s * .068, .076, .518], [s * .1, .094, .5]], .006));
      R.mouth = mesh(S(20, 14), flat(0x8a2f3a, .6), 0, .062, .472); R.mouth.scale.set(.001, .001, .001); hd.add(R.mouth); R.tong = mesh(S(16, 12), flat(0xf08a9a, .6), 0, .05, .53); R.tong.castShadow = false; hd.add(R.tong); R.fang = [-1, 1].map(s => { const f = mesh(new T.ConeGeometry(.013, .046, 10), flat(0xffffff, .3), s * .04, .084, .522, Math.PI); f.castShadow = false; f.visible = false; hd.add(f); return f; }); const wm = new T.MeshBasicMaterial({ color: c === 3 || c === 4 ? 0xcfc4b4 : 0xffffff }); for (const s of [-1, 1]) for (const q of [-1, 0, 1]) { const m = new T.Mesh(new T.TubeGeometry(new T.CatmullRomCurve3([P(s * .12, .09 + q * .018, .48), P(s * .34, .1 + q * .055, .5), P(s * .58, .06 + q * .1, .42)]), 14, .0032, 5), wm); hd.add(m); }
      stand(c, a, b, w, dk, tab, cal, leg, blob, mixc, S); paintEyes(R.ey); R.root.add(cat);
    }
    // dokunma bölgeleri: [grup, merkez, yarıçap, ad]
    const HIT = () => M.rk > .5 ? [[R.head, [0, .2, .12], [.5, .44, .46], 'h'], [R.tor, [0, .62, 0], [.33, .33, .62], 't'], [R.tl2, [.04, .45, -.2], [.16, .5, .2], 'kuyruk']] : [[R.head, [0, .2, .12], [.5, .44, .46], 'h'], [R.ear[0], [0, .1, 0], [.18, .22, .12], 'bas'], [R.ear[1], [0, .1, 0], [.18, .22, .12], 'bas'], [R.body, [0, .55, 0], [.44, .6, .42], 'b'], [R.body, [0, .32, .02], [.58, .36, .5], 'b'], [R.tail, [.3, 0, -.02], [.36, .14, .15], 'kuyruk'], [R.tail, [.64, -.01, .4], [.15, .15, .56], 'kuyruk']];
    function hit(x, y) { nd.set(x / W * 2 - 1, 1 - y / H * 2); rc.setFromCamera(nd, R.cm); let best = null; const im = new T.Matrix4(), o = new V(), d = new V(); for (const [g, c, r, z] of HIT()) { im.copy(g.matrixWorld).invert(); o.copy(rc.ray.origin).applyMatrix4(im); d.copy(rc.ray.direction).transformDirection(im); o.set((o.x - c[0]) / r[0], (o.y - c[1]) / r[1], (o.z - c[2]) / r[2]); d.set(d.x / r[0], d.y / r[1], d.z / r[2]); const a = d.dot(d), b = o.dot(d), q = b * b - a * (o.dot(o) - 1); if (q < 0) continue; const t = (-b - Math.sqrt(q)) / a; if (t > 0 && (!best || t < best.t)) { const p = rc.ray.at(t, new V()); best = { t, p, z: z === 'h' ? (g.worldToLocal(p.clone()).y < .13 ? 'cene' : 'bas') : z === 'b' ? (q => q.z < -.04 ? 'sirt' : Math.abs(q.x) < .32 && q.y < (PZ.bk > .5 ? .95 : .56) && q.z > (PZ.bk > .5 ? -.1 : 0) ? 'gobek' : 'govde')(g.worldToLocal(p.clone())) : z === 't' ? (g.worldToLocal(p.clone()).y > .62 ? 'sirt' : 'gobek') : z }; } } return best; }
    const st = { t: 0, joy: 0, touch: 0, lx: 0, ly: 0, hx: 0, hy: 0, hz: 0, blink: 2, bl: 0, ear: 0, eat: 0, meow: 0, hungry: false, px: 0, py: 0, hop: 0, mad: 0, sulk: 0, swat: 0, mz: '' };
function layout(top, bot, ox = 0) { const h = bot - top, k = 2 * Math.tan(28 * Math.PI / 360), c = (top + bot) / 2; R.home = { d: Math.max(2.12 / (k * h / H), 1.9 / (k * (W - 2 * ox) / H)), ox, off: H / 2 - c - h * .02 }; R.lay = [top, bot]; camStep(0); }
    function step(dt) {
      st.t += dt; const t = st.t, e = (a, b, k) => a + (b - a) * Math.min(1, dt * k), tc = st.touch > 0; st.touch -= dt; uni.uTm.value = t; const D = uni.uDr.value; D.multiplyScalar(Math.max(0, 1 - dt * (tc ? 2 : 5)));
      const eat = st.eat > 0; if (eat) { st.eat -= dt; if (st.eat < .5) for (const k in R.food) R.food[k].visible = false; if (st.eat <= 0) { R.bowl.visible = false; st.hop = .5; } }
      const joy = st.joy, look = tc ? 0 : 1, wx = eat ? 0 : tc ? st.lx * .3 : Math.sin(t * .37) * .22 * Math.max(0, Math.sin(t * .21)), wy = eat ? .62 + Math.sin(t * 13) * .05 : tc ? st.zone === 'cene' ? -.34 : .1 + joy * .06 : Math.sin(t * .29) * .05, wz = eat ? 0 : tc ? -st.lx * .32 : Math.sin(t * .23) * .05; st.hx = e(st.hx, wx, 6); st.hy = e(st.hy, wy, eat ? 7 : 6); st.hz = e(st.hz, wz, 6);
      R.leg.rotation.x = R.leg.rotation.z = 0; const br = Math.sin(t * (tc ? 2.6 : 1.8)) * .012, rub = tc ? Math.sin(t * 9) * .012 * joy : 0; st.hop = Math.max(0, st.hop - dt); R.cat.position.y = .3 + Math.sin(st.hop / .5 * Math.PI) * .09; R.body.scale.set(1 + br, 1 + br * .6, 1 + br); R.head.rotation.set(st.hy, st.hx, st.hz + rub, 'YXZ'); R.head.position.set(st.lx * (tc ? .05 : 0), 1.04 + br * .5 - (eat ? .16 : 0), .08 + (eat ? .2 : 0)); R.tail.rotation.y = Math.sin(t * (1.1 + joy * 1.6)) * (.1 + joy * .1); R.tail.rotation.z = Math.max(0, Math.sin(t * .9)) * .08;
      st.ear -= dt; if (st.ear < -.25) st.ear = 1.5 + Math.random() * 4; const fl = tc && st.zone === 'bas' ? .5 : 0; R.ear.forEach((g, i) => { const s = i ? 1 : -1; g.rotation.z = e(g.rotation.z, -s * (.3 + fl), 9); g.rotation.y = st.ear < 0 && i === (t * 3 | 0) % 2 ? Math.sin(st.ear * 40) * .3 : 0; g.rotation.x = -fl * .3; });
      st.blink -= dt; if (st.blink < 0) { st.blink = 2 + Math.random() * 4; st.bl = .16; } st.bl = Math.max(0, st.bl - dt); const cl = eat ? .75 : tc ? .4 + .6 * sm(.04, .25, joy) : sm(.4, 1, joy) * .6, want = Math.max(cl, st.bl > 0 ? 1 : 0); st.lid = st.bl > 0 ? 1 : e(st.lid || 0, want, 8); for (const q of R.eye) { q.lid.rotation.x = mix3(-.8, .98, st.lid); const wide = st.hungry ? 1 : .55, pw = e(q.pw || .5, tc ? .45 : wide, 4); q.pw = pw; q.pu.scale.set(.03 + pw * .038, .062 + pw * .008, .048); q.g.children[1].position.x = (tc ? st.lx : Math.sin(t * .37) * .3) * .014; for (const h of q.h) h.visible = st.lid < .62; }
      st.meow = Math.max(0, st.meow - dt); const mo = eat ? Math.abs(Math.sin(t * 13)) * .5 : Math.sin(Math.min(1, st.meow / .6) * Math.PI); R.mouth.scale.set(.045 * mo + .001, .045 * mo + .001, .05 * mo + .001);
    }
    // ---- hâller: her açılışta ve arada başka bir şey yapar ----
    const Z0 = { by: 1, hx: 0, hy: 0, hz: 0, rx: 0, ry: 0, rz: 0, lid: 0, wide: 0, px: 0, pz: 0, cy: 0, mo: 0, tg: 0, ear: 0, tl: 0, fz: 0, bk: 0 }, PZ = { ...Z0 }, DUR = { sirt: 12, flop: 11, gez: 1e9, gerin: 3.1, sleep: 26, groom: 7, play: 9, window: 9, fly: 9, yawn: 1.9, tilt: 2.6, beg: 6 };
    const setAct = (a, d) => { st.act = a; st.at = 0; st.ad = d || DUR[a] || 3 + Math.random() * 3; st.beat = 0; st.wp = 0; if (a === 'sleep') st.ob = !st.hungry; };
    function nextAct(first) {
      if (st.act && st.act !== 'sit' && st.act !== 'yawn' && !first) return setAct(st.act === 'sleep' ? 'yawn' : st.act === 'wake' && st.turned ? 'turn' : 'sit'); if (st.turned) return setAct('turn', 1e9); const h = new Date().getHours(), night = h >= 22 || h < 7, tr = st.trait || 0, w = { sleep: (night ? 6 : 1.6) * (tr === 0 ? 2.4 : 1), groom: 3, play: tr === 1 ? 6 : 2.4, window: 2, fly: tr === 2 ? 5 : 2, yawn: 1.6, tilt: tr === 3 ? 4 : 2, beg: st.hungry ? 9 : 0, flop: .9, sirt: st.hungry ? .4 : 3, gez: 3.4, gerin: 1.8 }, N = st.need || {}; if (N.e < 30) { w.sleep *= 5; w.yawn *= 2; w.play *= .3; } if (N.c < 40) w.groom *= 2.5; if (N.f < 35) { w.play *= 2; w.gez *= 1.6; } if (N.e > 75) w.sleep *= .25; if (st.hungry) w.sleep *= .3; if (!first) w.sleep *= .45; delete w[st.prev];
      let r = Math.random() * Object.values(w).reduce((a, b) => a + b, 0); for (const k in w) { if (r < w[k]) { st.prev = k; return setAct(k); } r -= w[k]; } setAct('sit');
    }
    function mood(dt) {
      const t = st.t, tc = st.touch > 0, busy = st.eat > 0 || st.mad > 0 || st.sulk > 0, P = { ...Z0 }; st.at += dt; const at = st.at, every = (s, f) => { if (at >= st.beat + s) { st.beat = at; f(); } };
      if (busy && st.act !== 'sit' && st.act !== 'turn') setAct('sit'); else if (tc && st.act !== 'sit' && !['yawn', 'turn', 'flop', 'wake', 'sirt'].includes(st.act) && (st.act !== 'sleep' || (st.joy > .8 && !(st.need.e < 60)))) setAct(st.act === 'sleep' ? 'yawn' : 'sit', st.act === 'sleep' ? 0 : 5); else if (at > st.ad && !tc) nextAct();
      let yx = 1.12, yz = .35; const a = st.act; R.fly.visible = a === 'fly'; R.zz.visible = a === 'sleep' && at > 1;
      if (a === 'sleep') { const q = Math.sin(t * 1.5); Object.assign(P, st.ob ? { bk: 1, by: 1 + q * .012, lid: 1, rz: .22, rx: -.18, px: -1.15 + q * .03, pz: -.25, ear: .1 } : { by: .62 + q * .014, hy: -.53 + q * .01, hz: .4, hx: .06, rx: .12, rz: .2, lid: 1, ear: .12 }); R.zz.children.forEach((s, i) => { const k = (t * .33 + i / 3) % 1; s.position.set(.5 + k * .35 + Math.sin(k * 6) * .06, .95 + k * .85, .5); s.scale.setScalar(.1 + k * .16); s.material.opacity = Math.sin(k * Math.PI); }); every(4.2, () => catSay('horla')); }
      else if (a === 'turn') Object.assign(P, { cy: st.cyT === undefined ? Math.PI : st.cyT, ry: st.spin ? 0 : tc ? .15 : Math.sin(at * .5) * .7, rx: tc ? -.34 : -.05, lid: tc ? .9 : 0, by: tc ? 1.05 + Math.sin(t * 7) * .012 : 1, hy: tc ? .05 : 0, tl: tc ? 1.6 : .4 });
      else if (a === 'flop') { const k = Math.sin(at * 2.2); Object.assign(P, { fz: 1.34, ry: -.2, rz: -.35, rx: k * .06, lid: tc ? 1 : .35, px: -.5 + k * .3, pz: .2, tl: 1 }); if (!st.beat) { st.beat = 1; catSay('mrrp'); } }
      else if (a === 'sirt') { const k = Math.sin(at * 2.4), w = tc ? 1 : Math.max(0, Math.sin(at * .8)); Object.assign(P, { bk: 1, lid: tc ? 1 : .5, rz: .16 + k * .1 * w, rx: -.14, ry: k * .12 * w, px: -1.05 + Math.sin(at * (tc ? 9 : 5)) * .28 * w, pz: -.2 + k * .15 * w, tl: 1 }); if (!st.beat) { st.beat = 1; catSay('mrrp'); } }
      else if (a === 'wake') Object.assign(P, { by: 1.08, hy: .06, wide: 1.2, ear: -.1 });
      else if (a === 'groom') { const q = Math.sin(at * 8.5); Object.assign(P, { px: -1.98 + q * .1, pz: -.42, rx: .3 + q * .09, rz: -.14, ry: .26, hy: -.05, lid: .62, tg: q > -.2 ? 1 : .3 }); every(.74, () => catSay('yala')); }
      else if (a === 'window') Object.assign(P, { cy: 2.35, ry: Math.sin(at * .7) * .35, rx: -.12 + Math.sin(at * 1.1) * .06, tl: 1 });
      else if (a === 'play') { const k = Math.min(1, at / .7) * Math.min(1, Math.max(0, st.ad - at) / .7); yx = mix3(1.12, Math.sin(at * 2.1) * .5 + .08, k); yz = mix3(.35, 1.02, k); const hit = Math.max(0, Math.cos(at * 2.1 - .5)); Object.assign(P, { ry: yx * .62 * k, rx: .4 * k, hy: -.07 * k, hz: .08 * k, wide: 1, px: -1.05 * Math.pow(hit, 5) * k, pz: Math.sin(at * 2.1) * .3 * k, tl: 1, rz: Math.sin(at * 4.2) * .05 }); every(2.99, () => { catSay('pat'); if (Math.random() < .4) catSay('mik'); }); }
      else if (a === 'fly') { const x = Math.sin(at * .95) * .72, y = 1.95 + Math.sin(at * 2.3) * .2; R.fly.position.set(x, y, .95); R.fly.rotation.y = Math.cos(at * .95) * .9; const f = Math.sin(t * 24) * 1.05; R.fly.children[0].rotation.y = f; R.fly.children[1].rotation.y = -f; const lunge = Math.pow(Math.max(0, Math.sin(at * 1.4 - 1)), 9); Object.assign(P, { ry: x * .75, rx: -.3, wide: 1, tl: 1, px: -2.5 * lunge, hy: .03 + lunge * .04 }); every(2.6, () => catSay('cik')); }
      else if (a === 'yawn') { const k = Math.sin(Math.min(1, at / 1.8) * Math.PI); Object.assign(P, { mo: 1.75 * k, lid: k > .12 ? .95 : 0, rx: -.3 * k, ear: .3 * k, hy: .03 * k }); if (!st.beat) { st.beat = 1; catSay('esne'); } }
      else if (a === 'tilt') { const s = st.side = st.side || (Math.random() < .5 ? -1 : 1); Object.assign(P, { rz: s * .42, ry: -s * .12, wide: 1 }); if (!st.beat) { st.beat = 1; catSay('mik'); st.meow = .3; } }
      else if (a === 'beg') { const k = Math.pow(Math.max(0, Math.sin(at * 3.4)), 3); Object.assign(P, { rx: -.16, wide: 1, px: -.75 * k, rz: Math.sin(at * 1.2) * .1 }); if (st.eat <= 0) R.bowl.visible = true; every(2.4, () => { catSay('aglan'); st.meow = .6; }); } if (a !== 'tilt') st.side = 0; if (a !== 'beg' && st.eat <= 0) R.bowl.visible = false;
      const sp = Math.min(1, dt * (a === 'groom' || a === 'play' || a === 'fly' || a === 'beg' ? 13 : 5)); for (const k in PZ) PZ[k] += (P[k] - PZ[k]) * (k === 'by' || k === 'hy' || k === 'hz' || k === 'cy' ? Math.min(1, dt * (a === 'wake' ? 16 : 5)) : k === 'fz' ? Math.min(1, dt * 6) : sp); if (st.spin) PZ.cy += (st.cyT - PZ.cy) * Math.min(1, dt * 20);
      const q = PZ; R.body.scale.y *= q.by; const hp = R.head.position, hr = R.head.rotation; hp.x += q.hx; hp.y += q.hy; hp.z += q.hz; hr.x += q.rx; hr.y += q.ry; hr.z += q.rz; if (st.swat <= 0) { R.leg.rotation.x += q.px; R.leg.rotation.z += q.pz; } if (!busy && !st.back) R.cat.rotation.y = q.cy; R.cat.rotation.z = q.fz; R.cat.position.y += q.fz * .27; R.cat.position.x += q.fz * .36; R.tail.rotation.y += Math.sin(t * 5) * .14 * q.tl; R.ear.forEach((g, i) => { g.rotation.z -= (i ? 1 : -1) * q.ear; });
      if (q.lid > .02) for (const y of R.eye) { y.lid.rotation.x = Math.max(y.lid.rotation.x, mix3(-.8, .98, q.lid)); if (q.lid > .6) for (const h of y.h) h.visible = false; } if (q.wide > .1) for (const y of R.eye) y.pu.scale.set(.03 + .05 * q.wide, .07, .048);
      if (q.mo > .02) R.mouth.scale.set(.05 * q.mo, .052 * q.mo, .05 * Math.min(1, q.mo)); R.tong.visible = q.tg > .2; R.tong.scale.set(.03, .016, .05 * q.tg + .002); const Y = R.yarn, dx = yx - Y.position.x; Y.position.x += dx * Math.min(1, dt * 8); Y.position.z += (yz - Y.position.z) * Math.min(1, dt * 5); Y.position.y = .23; Y.rotation.z -= dx * Math.min(1, dt * 8) / .19; if (R.bell) R.bell.rotation.z = Math.sin(t * 11) * .3 * Math.min(1, Math.abs(q.px) + (tc ? .5 : 0));
    }
    function paintEyes(n = 0) { R.ey = n; const EC = [[0x9ccc4a], [0xf0b52e], [0x4fb0e0], [0xcf7a30], [0x35c4ae], [0xaab7c2], [0x4fb0e0, 0xf0b52e]][n] || [0x9ccc4a]; (R.iris || []).forEach((g, k) => { const e1 = hx(EC[k % EC.length]), e2 = e1.clone().multiplyScalar(.45), p = g.attributes.position, c = g.attributes.color, q = new T.Color(); for (let i = 0; i < p.count; i++) { q.copy(e1).lerp(e2, p.getZ(i) < 0 ? 1 : sm(.55, .85, Math.hypot(p.getX(i), p.getY(i)))); c.setXYZ(i, q.r, q.g, q.b); } c.needsUpdate = true; }); }
    // ---- takılar ----
    function accessory(n) {
      if (R.acc) { R.acc.parent.remove(R.acc); R.acc.traverse(o => { if (o.geometry) o.geometry.dispose(); }); } R.acc = null; R.bell = null; R.an = n; if (!n) return; const g = R.acc = new T.Group(), red = flat(0xd9304a, .6), gold = flat(0xf5b82e, .25, { metalness: .5 });
      if (n === 1 || n === 2) { const b = mesh(new T.TorusGeometry(.285, .032, 12, 48), n === 1 ? red : flat(0x2f6fb5, .7), 0, .985, .1, Math.PI / 2 + .22); b.scale.set(1.04, 1, 1); g.add(b); if (n === 1) { const h = R.bell = new T.Group(); h.position.set(0, .925, .43); h.add(mesh(new T.SphereGeometry(.062, 24, 18), gold, 0, -.045, 0), mesh(new T.BoxGeometry(.075, .012, .02), flat(0x6b4300), 0, -.065, .055)); g.add(h); } else { for (const s of [-1, 1]) { const w = mesh(new T.ConeGeometry(.095, .19, 24), flat(0x2f6fb5, .7), s * .11, .925, .535, 0, 0, s * Math.PI / 2); w.scale.z = .5; g.add(w); } g.add(mesh(new T.SphereGeometry(.042, 18, 14), flat(0xf4f7fb, .6), 0, .925, .56)); } g.position.set(0, -1.04, -.08); R.head.add(g); }
      else if (n === 3) { for (let i = 0; i < 9; i++) { const a = -1.25 + i * .3125, f = new T.Group(), c = [0xff8fb5, 0xffffff, 0xffd45a, 0xc9a2e8][i % 4]; f.position.set(Math.sin(a) * .4, .47 + Math.cos(a) * .125, .2); f.rotation.set(.35, 0, -a * .6); for (let k = 0; k < 5; k++) { const p = mesh(new T.SphereGeometry(.036, 12, 8), flat(c, .8), Math.cos(k * 1.257) * .042, Math.sin(k * 1.257) * .042, .045); p.scale.z = .5; f.add(p); } f.add(mesh(new T.SphereGeometry(.026, 12, 8), flat(c === 0xffd45a ? 0xffffff : 0xf5b82e, .7), 0, 0, .06)); g.add(f); } R.head.add(g); }
      else if (n === 5) { const gr = flat(0x3f8f5a, .95), sc = mesh(new T.TorusGeometry(.275, .062, 14, 48), gr, 0, -.05, .02, Math.PI / 2 + .2); sc.scale.set(1.05, 1, 1.1); g.add(sc); for (const [x, r, l] of [[.13, -.12, .3], [.21, -.3, .24]]) { const t = mesh(new T.BoxGeometry(.11, l, .035, 1, 6, 1), gr, x, -.1 - l / 2, .37); t.rotation.set(-.16, 0, r); g.add(t); for (const q of [-.3, .1]) { const w = mesh(new T.BoxGeometry(.114, .03, .039), flat(0xf6e3c4, .95), 0, l * q, 0); t.add(w); } } R.head.add(g); }
      else if (n === 6) { const go = flat(0xf3b62a, .22, { metalness: .65, side: T.DoubleSide }); g.add(mesh(new T.CylinderGeometry(.2, .175, .09, 40, 1, true), go, 0, .62, .1)); for (let i = 0; i < 7; i++) { const a = i / 7 * 6.283, c = mesh(new T.ConeGeometry(.05, .13, 4), go, Math.sin(a) * .195, .72, .1 + Math.cos(a) * .195, 0, a); c.scale.z = .35; g.add(c); g.add(mesh(new T.SphereGeometry(.02, 12, 10), flat([0xe0304a, 0x3f8fd6, 0x4fb56a][i % 3], .15), Math.sin(a) * .2, .62, .1 + Math.cos(a) * .2), mesh(new T.SphereGeometry(.017, 10, 8), go, Math.sin(a) * .2, .795, .1 + Math.cos(a) * .2)); } g.add(mesh(new T.TorusGeometry(.18, .02, 10, 40), flat(0xd9304a, .8), 0, .575, .1, Math.PI / 2)); g.rotation.z = -.07; R.head.add(g); }
      else { const b = mesh(berryGeo(32), flat(0xd9263c, .35), 0, .8, .1, Math.PI); b.scale.set(.27, .22, .27); g.add(b); const lf = flat(0x4f9a3f, .7, { side: T.DoubleSide }); g.add(mesh(new T.CylinderGeometry(.018, .022, .12, 10), lf, 0, 1.01, .1)); for (let i = 0; i < 6; i++) { const l = mesh(leafBlade(.2, .075, .05, 4, 2, .03), lf, 0, .955, .1); l.rotation.set(.35, i * 1.047, 0, 'YXZ'); g.add(l); } for (let i = 0; i < 22; i++) { const a = i * 2.4, y = -.55 + (i % 6) * .24, r = .235 - Math.abs(y) * .05; const d = mesh(new T.SphereGeometry(.011, 8, 6), gold, Math.cos(a) * r, .8 - y * .19, .1 + Math.sin(a) * r); d.scale.y = 1.6; g.add(d); } g.scale.setScalar(.86); g.position.set(-.02, .005, .01); g.rotation.z = -.1; R.head.add(g); }
    }
    function props() { // yumak, kelebek, uyku harfleri
      const yn = flat(0xe9a23b, .95); R.yarn = new T.Group(); R.yarn.position.set(1.12, .23, .35); R.yarn.add(mesh(new T.SphereGeometry(.19, 32, 24), yn)); for (let i = 0; i < 9; i++) R.yarn.add(mesh(new T.TorusGeometry(.188, .013, 6, 40), flat(i % 2 ? 0xf0b04c : 0xd98f2a, .95), 0, 0, 0, i * .7, i * 1.1, 0));
      const wt = tex(128, 128, (c) => { c.clearRect(0, 0, 128, 128); const g = c.createRadialGradient(20, 64, 5, 60, 64, 80); g.addColorStop(0, '#fff0a8'); g.addColorStop(.55, '#ff9d3d'); g.addColorStop(1, '#c23b6a'); c.fillStyle = g; c.beginPath(); c.moveTo(2, 64); c.bezierCurveTo(20, 0, 120, -4, 122, 40); c.bezierCurveTo(122, 62, 80, 64, 60, 66); c.bezierCurveTo(100, 70, 104, 122, 70, 122); c.bezierCurveTo(40, 122, 16, 96, 2, 64); c.fill(); c.fillStyle = '#fff'; for (const [x, y, r] of [[96, 34, 8], [72, 26, 5], [72, 100, 7]]) { c.beginPath(); c.arc(x, y, r, 0, 7); c.fill(); } }); const wm = new T.MeshStandardMaterial({ map: wt, transparent: true, alphaTest: .4, side: T.DoubleSide, roughness: .8 }); R.fly = new T.Group(); for (const s of [1, -1]) { const p = new T.Group(), m = new T.Mesh(new T.PlaneGeometry(.2, .2), wm); m.position.x = s * .1; m.scale.x = s; p.add(m); R.fly.add(p); } R.fly.add(mesh(new T.CapsuleGeometry(.011, .1, 4, 8), flat(0x3a2418))); R.fly.visible = false;
      R.zz = new T.Group(); const zt = tex(64, 64, c => { c.font = '900 54px Nunito, sans-serif'; c.textAlign = 'center'; c.textBaseline = 'middle'; c.lineWidth = 10; c.strokeStyle = '#4b6f9a'; c.strokeText('z', 32, 30); c.fillStyle = '#fff'; c.fillText('z', 32, 30); }); for (let i = 0; i < 3; i++) R.zz.add(new T.Sprite(new T.SpriteMaterial({ map: zt, transparent: true, depthTest: false, toneMapped: false }))); R.zz.visible = false; R.sc.add(R.yarn, R.fly, R.zz);
    }
    // kızınca: kulaklar yatar, tüyler kabarır, kuyruk kamçılanır, dişler görünür; göbekte pati atar
    function anger(dt) {
      const t = st.t, e = (a, b, k) => a + (b - a) * Math.min(1, dt * k); st.mad = Math.max(0, st.mad - dt); st.sulk = Math.max(0, st.sulk - dt); st.swat = Math.max(0, st.swat - dt); const on = st.mad > 0, m = st.mk = e(st.mk || 0, on ? 1 : 0, on ? 16 : 5); uni.uPf.value = FURL() * (1 + m * .75);
      if (st.sulk > 0 || on || st.back) { st.back = st.sulk > 0 || on || Math.abs((st.ry || 0) - (st.turned ? Math.PI : 0)) > .05; R.cat.rotation.y = e(st.ry || 0, st.sulk > 0 && !on ? Math.PI * .86 : st.turned ? Math.PI : 0, 5); } st.ry = R.cat.rotation.y; if (st.swat > 0) { const k = 1 - st.swat / .75, q = Math.sin(Math.min(1, k * 1.15) * Math.PI); R.leg.rotation.x = -1.75 * q; R.leg.rotation.z = Math.sin(k * 9) * .5 * q; }
      if (st.sulk > 0 && !on) R.tail.rotation.y += Math.sin(t * 7) * .12; if (m < .01) { R.fang.forEach(f => f.visible = false); R.eye.forEach(q => { q.lid.rotation.z = 0; }); return; }
      R.tail.rotation.y = R.tail.rotation.y * (1 - m) + Math.sin(t * 15) * .34 * m; R.tail.rotation.z += m * .12; R.cat.position.x += Math.sin(t * 46) * .007 * m; R.cat.position.z -= .12 * m; R.head.position.y -= .05 * m; R.head.rotation.x = R.head.rotation.x * (1 - m) + .16 * m; R.head.rotation.y = R.head.rotation.y * (1 - m) + (st.mz === 'kuyruk' ? .5 : 0) * m; R.ear.forEach((g, i) => { const s = i ? 1 : -1; g.rotation.z = -s * (.3 + .85 * m); g.rotation.x = -.45 * m; });
      R.eye.forEach(q => { q.lid.rotation.x = q.lid.rotation.x * (1 - m) - .12 * m; q.lid.rotation.z = q.s * .52 * m; q.pu.scale.set(.03 - .014 * m, .075, .048); q.h.forEach(h => { h.visible = true; }); }); const o = on ? Math.min(1, st.mad * 2.2) : 0; R.mouth.scale.set(  .001 + .078 * o, .001 + .056 * o, .001 + .058 * o); R.fang.forEach(f => { f.visible = o > .3; });
    }
    // sırt üstü: gövdeyi arkaya yatırır, göbek yukarı ve sana dönük kalır
    const qA = new T.Quaternion(), qB = new T.Quaternion(), yA = new V(0, 1, 0), xA = new V(1, 0, 0), LIE = { yaw: 1.2, roll: -.95 };
    function lie() { const k0 = PZ.bk; if (k0 < .004) return; const k = sm(0, 1, k0), w = Math.sin(st.at * 2.4) * (st.act === 'sirt' ? .13 : 0); qA.setFromAxisAngle(yA, LIE.yaw).multiply(qB.setFromAxisAngle(xA, -Math.PI / 2)).multiply(qB.setFromAxisAngle(yA, LIE.roll + w)); const c = v1.set(0, .72, .02).applyQuaternion(qA), x = -c.x * .96, z = -c.z * .96 + .1; R.cat.quaternion.slerp(qA, k); R.cat.position.x += (x - R.cat.position.x) * k; R.cat.position.z += (z - R.cat.position.z) * k; R.cat.position.y += (.66 - R.cat.position.y) * k + Math.sin(k * Math.PI) * .1; }
    const FURL = () => [1, .5, 1.12, 1.6][seasonIdx()]; // ilkbahar, yaz (kısa), sonbahar, kış (kabarık)
    // göz parlaması yalnız kapağın örtmediği yerde görünür
    const shine = () => { for (const q of R.eye) { const a = q.lid.rotation.x + Math.abs(q.lid.rotation.z) * .6; q.h[0].visible = a < -.52; q.h[1].visible = a < .02; } };
    const mix3 = (a, b, t) => a + (b - a) * t;
    function thin() { R.N = Math.max(8, R.N - 4); uni.uFN.value = R.N - 1; R.cat.traverse(o => { if (o.geometry && o.geometry.isFur) o.geometry.instanceCount = R.N; }); }
    function frame(dt) { if (dt > 0) { R.fn = (R.fn || 0) + 1; R.ft = (R.ft || 0) + dt; if (R.fn >= 40) { if (R.ft / R.fn > .034 && R.N > 8) thin(); R.fn = R.ft = 0; } } if (R.wh !== W + 'x' + H) { R.wh = W + 'x' + H; if (R.lay && api.onsize) api.onsize(); } camStep(dt); R.cat.rotation.set(0, st.ry || 0, 0); R.cat.position.x = R.cat.position.z = 0; step(dt); if (st.pm) { Object.assign(PZ, Z0); st.mad = st.sulk = 0; st.ry = R.cat.rotation.y = 0; R.tong.visible = false; uni.uPf.value = FURL(); R.fang.forEach(f => f.visible = false); playStep(dt); } else { homeStep(dt); mood(dt); anger(dt); lie(); } shine(); rigStep(dt); renderer.shadowMap.needsUpdate = true; const sn = SEA.snow.value; SEA.snow.value = 0; renderer.render(R.sc, R.cm); SEA.snow.value = sn; }
    const api = {
      get on() { return on; }, st, frame, layout, LIE, lying: () => PZ.bk > .5, get area() { return [BX, B0, B1]; },
      open(c, o = {}) { if (!R) { R = { sc: new T.Scene(), cm: new T.PerspectiveCamera(28, 1, .1, 60), N: qn === 'high' ? 18 : qn === 'low' ? 10 : 14 }; uni.uFN.value = R.N - 1; R.fm = furMat(); R.sm = new T.MeshBasicMaterial({ colorWrite: false, depthWrite: false }); room(); props(); props2(); } R.wh = W + 'x' + H; const sk = tex(256, 230, (x, w, h) => { skyArt(x, w, h * .8); x.fillStyle = SKY[seasonIdx()][3]; x.fillRect(0, h * .8 - 8, w, h); }); if (R.win.material.map) R.win.material.map.dispose(); R.win.material.map = sk; R.win.material.needsUpdate = true; if (c !== coat || !R.cat) build(c); accessory(o.acc | 0); paintEyes(o.eye | 0); st.trait = o.trait; st.hungry = o.hungry; st.prev = st.act = ''; Object.assign(PZ, Z0); Object.assign(M, { x: 0, z: 0, ry: 0, std: 0, rk: 0, sc: 1, cf: 1 }); R.ck = 0; st.pm = ''; st.turned = false; st.spin = 0; st.cyT = Math.PI; st.need = o.need || {}; on = true; Object.assign(st, { joy: 0, touch: 0, eat: 0, meow: 0, mad: 0, sulk: 0, swat: 0 }); R.cat.rotation.y = 0; R.bowl.visible = false; if (o.sleep) { setAct('sleep', 1e9); Object.assign(PZ, st.ob ? { bk: 1, lid: 1 } : { by: .62, hy: -.53, hz: .4, rz: .2, lid: 1 }); } else { nextAct(true); if (Math.random() < .2) setAct('sit', 3); } },
      close() { if (st.pm) stopPlay(); on = false; }, play: startPlay, stopPlay, ptr, get G() { return G; }, M, spin(e, dx) { if (e === 'down') { if (st.act === 'sleep' || st.mad > 0 || st.sulk > 0 || st.eat > 0) return false; st.cyT = PZ.cy; st.spin = 1; st.turned = false; setAct('turn', 1e9); return true; } if (!st.spin) return false; if (e === 'move') { st.cyT += dx * .0115; return true; } st.spin = 0; const k = Math.round(st.cyT / Math.PI), odd = Math.abs(k % 2) === 1; PZ.cy -= (odd ? k - 1 : k) * Math.PI; st.cyT = Math.PI; st.turned = odd; setAct(odd ? 'turn' : 'sit', odd ? 1e9 : 5); return odd; }, turnBack(v) { st.cyT = Math.PI; st.spin = 0; st.turned = v; setAct(v ? 'turn' : 'sit', v ? 1e9 : 4); }, sleep() { st.turned = false; setAct('sleep', 1e9); }, wake() { setAct('yawn'); }, startle() { setAct('wake', .5); st.hop = .5; }, get R() { return R; }, setAct, eyes: paintEyes, acc: accessory, yarn(x, y) { if (st.act === 'sleep') return false; nd.set(x / W * 2 - 1, 1 - y / H * 2); rc.setFromCamera(nd, R.cm); if (st.mad > 0 || st.sulk > 0 || st.eat > 0 || rc.ray.distanceToPoint(R.yarn.position) > .3) return false; st.touch = 0; setAct('play'); return true; }, coat(c) { if (c !== coat) { const a = R.an | 0; if (R.acc) accessory(0); build(c); accessory(a); } st.hop = .5; },
      touch(x, y, dx, dy) { const h = hit(x, y); if (!h) return null; const l = Math.hypot(dx, dy) || 1; if (h.z === 'kuyruk' || h.z === 'gobek' && !st.okb && PZ.bk < .5 || st.mad > 0 || st.sulk > 0) return h.z; if (h.z === 'gobek' && (dx || dy) && st.act !== 'sleep' && st.act !== 'sirt' && !st.turned && st.eat <= 0) setAct('sirt', 9); uni.uPt.value.copy(h.p); if (dx || dy) uni.uDr.value.lerp(v1.set(dx / l, -dy / l, .1), .35); st.touch = .35; st.zone = h.z; st.lx = clamp(h.p.x / .45, -1, 1) * .8 + (dx / l) * .2; return h.z; },
      anger(z) { st.mad = 1.7; st.mz = z; st.touch = 0; if (z === 'gobek') st.swat = .75; }, sulk(s) { st.sulk = s; }, eat(f) { for (const k in R.food) R.food[k].visible = k === f; R.bowl.visible = true; st.eat = 2.8; }, meow() { st.meow = .6; }, hop() { st.hop = .5; }
    }; return api;
  })();

  // ---------- KARGALAR ----------
  let crowsA = [], crowP = null;
  function crowModel() {
    if (!crowP) { const B = 0x2a2c36, k = new Kit(); k.add(G.sph(.17, 18), M.paint, B, 0, 0, 0, .25, 0, 0, .85, .85, 1.5); k.add(G.sph(.115, 18), M.paint, B, 0, .15, .23); k.add(new T.ConeGeometry(.036, .17, 12), M.paint, 0x55585f, 0, .135, .39, Math.PI / 2); for (const s of [-1, 1]) { k.add(G.sph(.021, 8), M.paint, 0xffffff, s * .075, .18, .3); k.add(G.sph(.012, 6), M.paint, 0x000000, s * .083, .18, .315); k.add(G.cyl(.01, .01, .16, 6), M.matte, 0x55585f, s * .06, -.2, .02); } for (let i = -1; i <= 1; i++) k.add(leafBlade(.34, .06, .05, 3, 2, .02), M.cloth, B, 0, -.03, -.18, 0, Math.PI + i * .25); const w = new Kit(); for (let i = 0; i < 5; i++) w.add(leafBlade(.5 - i * .055, .075, .08, 4, 2, .05), M.cloth, i % 2 ? 0x343743 : B, 0, 0, .1 - i * .075, 0, Math.PI / 2 + i * .16); crowP = [k.build(), w.build()]; }
    const g = new T.Group(), a = crowP[0].clone(), l = crowP[1].clone(), r = crowP[1].clone(); l.position.set(.1, .06, 0); r.position.set(-.1, .06, 0); r.scale.x = -1; g.add(a, l, r); g.scale.setScalar(1.35); scene.add(g); return { g, l, r };
  }
  const korkOK = i => !nearItem('korkuluk', i), crowTile = () => { const c = []; GAME.farm.forEach((t, i) => { if (t.state === 4 && korkOK(i) && !crowsA.some(q => q.tile === i)) c.push(i); }); return c.length ? c[Math.floor(Math.random() * c.length)] : -1; };
  function sendCrows(n) { let k = 0; for (let i = 0; i < n; i++) { const t = crowTile(); if (t < 0 || (i === 0 && GAME.farm.filter(q => q.state === 4).length < 3)) break; const a = Math.random() * 6.28; crowsA.push({ ...crowModel(), tile: t, st: 'in', x: cam.x + Math.cos(a) * 34, z: cam.z + Math.sin(a) * 34, y: 13 + i, t: 0, eaten: 0, ry: 0 }); k++; } return k; }
  function shoo(c, by) { if (c.st === 'out') return; c.st = 'out'; c.tile = -1; const a = Math.random() * 6.28; c.vx = Math.cos(a) * 8; c.vz = Math.sin(a) * 8; burst(c.x, c.z, [0x2a2c36, 0x50535e], 6, .15); if (by) crowGone(by, cellRect(c.x, c.z)); }
  const cellRect = (x, z) => ({ getBoundingClientRect: () => { const a = project(x, 1.2, z); return { left: a.x - 26, top: a.y }; } });
  function stepCrows(dt) {
    for (let i = crowsA.length - 1; i >= 0; i--) {
      const c = crowsA[i]; let flap = 13, bob = 0; if (c.st !== 'out') { const t = GAME.farm[c.tile]; if (!t || t.state !== 4 || !korkOK(c.tile)) { c.tile = -1; const n = c.eaten < 2 ? crowTile() : -1; if (n < 0) shoo(c); else { c.tile = n; c.st = 'in'; } } }
      if (c.st === 'in') { const t = GAME.farm[c.tile], [x, z] = center(t.cx, t.cz, 1, 1), dx = x - c.x, dz = z - c.z, d = Math.hypot(dx, dz), v = Math.min(11, 2 + d * 1.4), s = Math.min(d, v * dt); if (d > .02) { c.x += dx / d * s; c.z += dz / d * s; c.ry = Math.atan2(dx, dz); } c.y += (.62 + d * .38 - c.y) * Math.min(1, dt * 3.5); if (d < .06 && c.y < .75) { c.st = 'eat'; c.t = 0; } }
      else if (c.st === 'eat') { c.t += dt; flap = 0; bob = Math.max(0, Math.sin(c.t * 6)) * .7; if (c.t > 11) { c.eaten++; const t = c.tile; c.tile = -1; crowAte(t); } }
      else { c.x += c.vx * dt; c.z += c.vz * dt; c.y += 5.5 * dt; c.ry = Math.atan2(c.vx, c.vz); if (c.y > 24) { scene.remove(c.g); crowsA.splice(i, 1); continue; } }
      c.g.position.set(c.x, c.y, c.z); c.g.rotation.set(bob, c.ry, 0, 'YXZ'); const w = flap ? Math.sin(uT.value * flap + i) * .85 + .15 : -1.15; c.l.rotation.z = w; c.r.rotation.z = -w;
    }
    // tok kediler kargaya koşar
    for (const a of actors) if (a.t.slice(0, 3) === 'cat' && (isFed(a.it) || catHeart(a.it) >= 5)) { let b = null, bd = catHeart(a.it) >= 4 ? 24 : 13; for (const c of crowsA) if (c.st === 'eat') { const d = Math.hypot(c.x - a.x, c.z - a.z); if (d < bd) { bd = d; b = c; } } if (b) { a.wait = 0; a.tx = b.x; a.tz = b.z; a.run = 1; if (bd < .8) { shoo(b, 'kedi'); a.wait = 1.5; } } else a.run = 0; }
  }

  // ---------- ŞENLİK SÜSÜ, HAVAİ FİŞEK, FİNAL ----------
  let festG, sparks, spD = [], fin = false, fwT = 0;
  function makeFest() {
    const k = new Kit(), C5 = [0xe53950, 0xffc93c, 0x4fa3e0, 0x8bc34a, 0xff8fb5]; for (const [x, z] of [[-5.1, 2.9], [5.1, 2.9], [-5.1, -2.9], [5.1, -2.9]]) for (let i = 0; i < 5; i++) { const a = i * 1.257, dx = Math.cos(a) * .42, dz = Math.sin(a) * .42, y = 3.1 + (i % 3) * .42; k.add(G.tube([[x, .1, z], [x + dx * .5, y * .5, z + dz * .5], [x + dx, y - .34, z + dz]], .009, 8, 4), M.matte, 0xffffff); k.add(G.lathe([[.001, -.38], [.1, -.3], [.27, 0], [.24, .2], [.001, .34]], 24), M.paint, C5[i], x + dx, y, z + dz); }
    for (let i = 0; i < 18; i++) { const t = i / 17, x = -5 + t * 10; for (const z of [3.1, -3.1]) { k.add(G.sph(.13, 14), M.lamp, C5[i % 5], x, 3.5 - Math.sin(t * Math.PI) * .7, z); } } for (const z of [3.1, -3.1]) { const p = []; for (let i = 0; i <= 12; i++) { const t = i / 12; p.push([-5 + t * 10, 3.62 - Math.sin(t * Math.PI) * .7, z]); } k.add(G.tube(p, .014, 40, 5), M.matte, 0x5a4632); }
    festG = k.build(); festG.visible = false; scene.add(festG); sparks = inst(paintGeo(G.sph(.12, 6), 0xffffff), new T.MeshBasicMaterial({ fog: false }), 320, false); sparks.visible = false; for (let i = 0; i < 320; i++) spD.push({ l: 0 });
  }
  function firework(x, y, z, n = 46, sp = 7) { const c = [0xff5a6e, 0xffd54f, 0x6ec6ff, 0xa5e06a, 0xff9ad0, 0xffffff][Math.floor(Math.random() * 6)]; let k = 0; for (let i = 0; i < 320 && k < n; i++) { const p = spD[i]; if (p.l > 0) continue; k++; const u = Math.random() * 2 - 1, a = Math.random() * 6.283, q = Math.sqrt(1 - u * u), v = sp * (.75 + Math.random() * .3); Object.assign(p, { l: 1.7, x, y, z, vx: q * Math.cos(a) * v, vy: u * v, vz: q * Math.sin(a) * v }); sparks.setColorAt(i, _c.set(k % 5 ? c : 0xffffff)); } if (sparks.instanceColor) sparks.instanceColor.needsUpdate = true; }
  function stepFest(dt) {
    const m = objs.market; festG.visible = festOn() || fin; if (festG.visible) { festG.position.copy(m.g.position); festG.rotation.y = m.g.rotation.y; }
    if (fin) { cam.tyaw = m.g.rotation.y + Math.sin(uT.value * .16) * .55; fwT -= dt; if (fwT <= 0) { fwT = .3 + Math.random() * .35; { const q = W < H ? 5 : 15; firework(m.x + rr(-q, q), rr(8, 14), m.z - 5 + rr(-8, 3), 58, 6.5); } } let i = 0; for (const id of [...Object.keys(FRIENDS_DB), 'kerem']) { const f = getFolk(id); f.g.visible = true; const a = (i - 2.5) * .42 + m.g.rotation.y; f.g.position.set(m.x + Math.sin(a) * 5.4, .06 + Math.abs(Math.sin(uT.value * 3 + i)) * (id === 'kerem' ? 0 : .13), m.z + Math.cos(a) * 5.4 - .4); f.g.rotation.y = a + (i % 2 ? .3 : -.3); i++; } }
    let any = false; spD.forEach((p, i) => { if (p.l <= 0) return; any = true; p.l -= dt; const d = Math.exp(-dt * 1.3); p.vx *= d; p.vz *= d; p.vy = p.vy * d - 2.6 * dt; p.x += p.vx * dt; p.y += p.vy * dt; p.z += p.vz * dt; if (p.l <= 0) sparks.setMatrixAt(i, ZERO); else setM(sparks, i, p.x, p.y, p.z, 0, Math.min(1.3, p.l * 1.4)); }); sparks.visible = any; if (any) sparks.instanceMatrix.needsUpdate = true;
  }
  function setFinale(on) { fin = on; drawTrees(1); document.body.classList.toggle('finale', on); if (on) { const m = objs.market; flyTo(m.x, m.z + 1, W < H ? 28 : 22); if (vis) { vis.g.visible = false; vis = null; } } else for (const id in folk) folk[id].g.visible = false; }
  function look(w) { if (w === 'hazine') { const o = GAME.obstacles.find(o => o.t === 'hazine'); if (o) { const [x, z] = obCenter(o); flyTo(x, z, W < H ? 28 : 22); openOb(o); } return; } if (w === 'visit') flyTo(VX, VZ(VX) - 1, W < H ? 26 : 22); else { const c = crowsA.find(c => c.st !== 'out'); if (c) { const t = GAME.farm[c.tile], [x, z] = t ? center(t.cx, t.cz, 1, 1) : [c.x, c.z]; flyTo(x, z, W < H ? 28 : 22); } } }

  // ---------- ÇİFTÇİ: oyuncunun kendisi ----------
  let me = null; const LOOK = L => { const C2 = k => COLORS[k][1][L[k]]; return { shirt: C2('ust'), pants: C2('alt'), hair: C2('sacR'), skin: C2('ten'), hat: L.sapka === 'hasir' ? 0xe9cf8a : 0, bun: L.sac === 'topuz', long: L.sac === 'uzun', tails: L.sac === 'orgu', glass: L.aks === 'gozluk', split: 1, beard: L.yuz === 'sakal' ? C2('sacR') : 0, under: !['yok', 'cicek', 'tac'].includes(L.sapka) }; };
  // gövde yüzeyi: person() içindeki gövdeyle aynı eğri
  let bodyR = null; function torso(y) { if (!bodyR) { const p = G.lathe([[.001, .5], [.22, .53], [.23, .75], [.21, 1], [.13, 1.16], [.001, 1.2]], 24).attributes.position, m = new Map(); for (let i = 0; i < p.count; i++) { const Y = +p.getY(i).toFixed(4), r = Math.hypot(p.getX(i), p.getZ(i)); m.set(Y, Math.max(r, m.get(Y) || 0)); } bodyR = [...m].sort((a, b) => a[0] - b[0]); } let i = 1; while (i < bodyR.length - 1 && bodyR[i][0] < y) i++; const [a, b] = [bodyR[i - 1], bodyR[i]], t = clamp((y - a[0]) / (b[0] - a[0] || 1), 0, 1); return a[1] + (b[1] - a[1]) * t; }
  const onBody = (a, y, off) => { const r = torso(y); return [Math.sin(a) * (r + off), y, Math.cos(a) * (r * .8 + off)]; };
  // y0-y1 arası, a(t) açı aralığında gövdeyi saran kumaş; kenarları içe kıvrılır
  function bodyShell(y0, y1, fa, off, R = 22, S = 48) {
    const pos = [], idx = [], uv = []; for (let j = 0; j <= R; j++) for (let i = 0; i <= S; i++) { const jj = clamp((j - 1) / (R - 2), 0, 1), ii = clamp((i - 1) / (S - 2), 0, 1), [a0, a1] = fa(jj), full = a1 - a0 > 6.28, e = j === 0 || j === R || (!full && (i === 0 || i === S)); pos.push(...onBody(a0 + (a1 - a0) * (full ? i / S : ii), y0 + (y1 - y0) * jj, e ? -.004 : off)); uv.push(i / S, j / R); }
    for (let j = 0; j < R; j++) for (let i = 0; i < S; i++) { const a = j * (S + 1) + i, b = a + 1, c = a + S + 1, d = c + 1; idx.push(a, b, c, b, d, c); } const g = new T.BufferGeometry(); g.setAttribute('position', new T.Float32BufferAttribute(pos, 3)); g.setAttribute('uv', new T.Float32BufferAttribute(uv, 2)); g.setIndex(idx); g.computeVertexNormals(); return g;
  }
  function apronOn(k, c, d) {
    const wrap = (a, y0, y1, c, off) => k.add(bodyShell(y0, y1, a, off), M.cloth, c), cl = (pts, r, off) => k.add(G.tube(pts.map(([a, y]) => onBody(a, y, off)), r, 26, 7), M.cloth, d);
    wrap(t => [-1.12 + t * .5, 1.12 - t * .5], .5, .98, c, .03); wrap(() => [0, 6.2832], .735, .775, d, .035); wrap(() => [-.42, .42], .58, .69, C(c).multiplyScalar(.9), .038);
    for (const s of [-1, 1]) { cl([[s * .55, .97], [s * .68, 1.07], [s * 1.2, 1.135], [s * 2.2, 1.15], [s * 3.1416, 1.155]], .013, .03); k.add(G.sph(.05, 14), M.cloth, d, s * .055, .757, -.235, 0, 0, s * .35, 1.15, .7, .5); cl([[Math.PI - s * .05, .75], [Math.PI - s * .16, .69], [Math.PI - s * .2, .61]], .013, .045); }
  }
  function farmerModel(L = GAME.look) {
    const o = LOOK(L), k = new Kit(), g = new T.Group(); person(k, o); const S = o.skin;
    { const H = o.hair, Y = L.yuz, hs = (pts, r) => k.add(G.tube(pts, r, 14, 8), M.matte, H);
      if (Y === 'biyik') for (const q of [-1, 1]) hs([[0, 1.366, .196], [q * .03, 1.369, .195], [q * .062, 1.355, .184]], .0125);
      if (Y === 'pala') for (const q of [-1, 1]) hs([[0, 1.366, .197], [q * .045, 1.368, .194], [q * .088, 1.35, .176], [q * .118, 1.366, .16], [q * .124, 1.388, .155]], .0155);
      if (Y === 'cil') for (const q of [-1, 1]) for (const [x, y] of [[.085, 1.385], [.11, 1.375], [.098, 1.36], [.125, 1.39], [.075, 1.365]]) k.add(G.sph(.0062, 8), M.skin, C(S).multiplyScalar(.62), q * x, y, Math.sqrt(Math.max(0, .0365 - x * x - (y - 1.4) ** 2 * .86)));
      if (Y === 'kirpik') for (const q of [-1, 1]) for (let i = 0; i < 3; i++) k.add(G.cap(.0045, .022, 6), M.paint, 0x2a1d18, q * (.078 + i * .013), 1.455 - i * .006, .182 - i * .008, .4, 0, -q * (.35 + i * .4)); }
    if (L.sapka === 'kasket') { // saçın tamamını örter, siperlik kaşların üstünde kalır
      k.add(new T.SphereGeometry(.232, 30, 16, 0, 6.3, 0, 1.52), M.cloth, 0x5a6a72, 0, 1.462, -.022, -.16, 0, 0, 1.02, 1.03, 1.04); k.add(G.tor(.232, .013, 32), M.cloth, 0x46535a, 0, 1.474, -.022, Math.PI / 2 - .16, 0, 0, 1.02, 1.04, 1); k.add(G.sph(.02, 10), M.cloth, 0x46535a, 0, 1.7, -.06);
      k.add(G.sph(.17, 24), M.cloth, 0x46535a, 0, 1.532, .235, .03, 0, 0, 1, .1, .74); }
    if (L.sapka === 'bere') { k.add(new T.SphereGeometry(.226, 26, 14, 0, 6.3, 0, 1.6), M.cloth, 0x2f8f8a, 0, 1.455, -.015, -.18, 0, 0, 1.02, 1.12, 1.03); k.add(G.tor(.224, .036, 32), M.cloth, 0xf3f0e8, 0, 1.468, -.015, Math.PI / 2 - .18); k.add(G.blob(.075, .08, 16), M.cloth, 0xf3f0e8, 0, 1.74, -.06); }
    if (L.sapka === 'kovboy') { k.add(G.lathe([[.44, .05], [.34, 0], [.21, .01], [.2, .15], [.15, .25], [.001, .22]], 30), M.cloth, 0x8a5a34, 0, 1.52, -.01, 0, 0, 0, 1.05, 1, 1); k.add(G.tor(.212, .018, 28), M.cloth, 0x3a2418, 0, 1.56, -.01, Math.PI / 2); }
    if (L.sapka === 'kova') { k.add(G.lathe([[.36, -.06], [.24, .03], [.2, .05], [.19, .2], [.001, .21]], 28), M.cloth, 0x9aa878, 0, 1.52, 0); k.add(G.tube([[.2, 1.58, .04], [.27, 1.56, .09], [.24, 1.52, .14]], .008, 8, 5), M.metal, 0xdddddd); k.add(G.sph(.03, 10), M.paint, 0xe53950, .24, 1.52, .15); }
    if (L.sapka === 'cicek') { k.add(G.tor(.205, .018, 28), M.cloth, 0x5f9a3a, 0, 1.55, -.02, Math.PI / 2 - .12); for (let i = 0; i < 11; i++) { const a = i / 11 * 6.283, x = Math.sin(a) * .21, z = Math.cos(a) * .21 - .02; for (let q = 0; q < 5; q++) k.add(G.sph(.026, 8), M.cloth, [0xff8fb5, 0xffffff, 0xffc93c, 0xc9a2ff][i % 4], x + Math.cos(q * 1.257) * .03, 1.56 + Math.sin(q * 1.257) * .03, z + .012); k.add(G.sph(.018, 8), M.cloth, 0xffd54f, x * 1.09, 1.56, z * 1.09); } }
    if (L.sapka === 'cilek') { const b = new T.SphereGeometry(.235, 28, 16, 0, 6.3, 0, 1.55); k.add(b, M.berry, 0xffffff, 0, 1.45, -.015, -.16, 0, 0, 1.02, 1.18, 1.03); for (let i = 0; i < 7; i++) k.add(leafBlade(.2, .06, .5, 4, 2), M.cloth, 0x4c9a2f, 0, 1.72, -.05, -.1, i * .9); k.add(G.tube([[0, 1.72, -.05], [.01, 1.8, -.06], [.05, 1.86, -.05]], .018, 8), M.cloth, 0x5f9a3a); }
    if (L.sapka === 'tac') { k.add(G.lathe0([[.19, 0], [.2, .1], [.185, .1], [.178, 0]], 32), M.gold, 0xffcf4a, 0, 1.56, -.02); for (let i = 0; i < 7; i++) { const a = i / 7 * 6.283; k.add(new T.ConeGeometry(.045, .13, 14), M.gold, 0xffcf4a, Math.sin(a) * .19, 1.71, Math.cos(a) * .19 - .02); k.add(G.sph(.022, 10), M.glass, i % 2 ? 0xe53950 : 0x3fa3e0, Math.sin(a) * .205, 1.61, Math.cos(a) * .205 - .02); } }
    // --- kıyafetler gövdenin biçimini izler: off = gömlekten uzaklık, böylece katlar iç içe geçmez
    const cl = (pts, r, c, off, mat = M.cloth) => k.add(G.tube(pts.map(([a, y]) => onBody(a, y, off)), r, 34, 8), mat, c), wrap = (a, y0, y1, c, off) => k.add(bodyShell(y0, y1, a, off), M.cloth, c);
    if (L.kesim === 'tulum') { const c = o.pants, dk = C(c).multiplyScalar(.78);
      wrap(() => [0, 6.2832], .5, .8, c, .014); wrap(t => [-.82 + t * .14, .82 - t * .14], .77, 1.02, c, .014); wrap(t => [Math.PI - .7 + t * .22, Math.PI + .7 - t * .22], .77, .96, c, .014); wrap(() => [-.32, .32], .84, .94, dk, .021); cl([[-.32, .942], [0, .942], [.32, .942]], .006, C(c).multiplyScalar(1.35), .019);
      for (const s of [-1, 1]) { cl([[s * .56, 1.0], [s * .66, 1.07], [s * 1.1, 1.125], [s * 1.9, 1.125], [s * 2.5, 1.06], [s * 2.72, .945]], .019, c, .018); const q = onBody(s * .56, .99, .036); k.add(G.sph(.021, 12), M.gold, 0xffd070, ...q, 0, 0, 0, 1, 1, .6); } }
    if (L.kesim === 'yelek') { const v = 0x6b4a2e, e = t => .13 + Math.pow(Math.max(0, t - .45) / .55, 1.3) * .75; wrap(t => [e(t), 6.2832 - e(t)], .52, 1.115, v, .014); for (const s of [-1, 1]) { cl([0, .2, .4, .6, .8, .96].map(t => [s * e(t), .525 + t * .58]), .008, 0x4c321d, .015); } for (const y of [.6, .7, .8]) k.add(G.sph(.014, 10), M.gold, 0xd9b25a, ...onBody(.2, y, .02), 0, 0, 0, 1, 1, .6); }
    if (L.aks === 'onluk') apronOn(k, 0xfff3dc, 0xd9a48a);
    if (L.aks === 'atki') { const c = 0xe59a2f, d = 0xf6d9a0; k.add(G.tor(.128, .05, 30), M.cloth, c, 0, 1.175, 0, Math.PI / 2, 0, 0, 1.08, 1, 1.05); k.add(G.sph(.06, 16), M.cloth, c, .075, 1.13, .145, 0, 0, 0, 1, .9, .7); wrap(() => [.12, .55], .82, 1.12, c, .046); for (const y of [.84, .88]) wrap(() => [.12, .55], y, y + .018, d, .05); for (let i = 0; i < 5; i++) cl([[.16 + i * .087, .825], [.155 + i * .09, .785]], .009, c, .042); }
    if (L.aks === 'sal') { const c = 0xb0456a; k.add(G.lathe([[.365, .79], [.345, .9], [.315, 1.03], [.235, 1.12], [.12, 1.19]], 40), M.cloth, c, 0, 0, -.005, 0, 0, 0, 1, 1, .84); k.add(G.tor(.118, .036, 28), M.cloth, 0xc25a80, 0, 1.18, 0, Math.PI / 2, 0, 0, 1.08, 1.02, 1); k.add(G.sph(.034, 14), M.gold, 0xffd070, 0, 1.135, .15, 0, 0, 0, 1, 1, .5); for (let i = 0; i < 26; i++) { const a = i / 26 * 6.2832; k.add(G.cap(.011, .05, 6), M.cloth, 0xffe9c4, Math.sin(a) * .363, .765, Math.cos(a) * .305 - .005); } }
    if (L.aks === 'sepet') {
      k.add(G.lathe0([[.001, 0], [.14, 0], [.19, .36], [.165, .36], [.13, .04]], 22), M.wood, 0xc08a50, 0, .72, -.345); for (let i = 0; i < 8; i++) k.add(berryGeo(9), M.berry, 0xffffff, Math.cos(i * 2.4) * .09, 1.08 + (i % 3) * .025, -.345 + Math.sin(i * 2.4) * .09, i, i, 0, .07); for (const s of [-1, 1]) cl([[s * 2.75, .8], [s * 2.1, .74], [s * 1.35, .745], [s * .85, .8], [s * .62, .93], [s * .7, 1.06], [s * 1.2, 1.13], [s * 2, 1.13], [s * 2.75, 1.04]], .019, 0x6b4a2e, .036); }
    g.add(k.build()); const limb = (f, x, y) => { const q = new Kit(); f(q); const m = q.build(); m.position.set(x, y, 0); g.add(m); return m; };
    const leg = s => limb(q => { q.add(G.cap(.085, .36, 12), M.cloth, o.pants, 0, -.2, 0); q.add(G.box(.15, .13, .28, .05), M.matte, 0x4a3526, 0, -.48, .045); }, s * .11, .55), arm = s => limb(q => { q.add(G.cap(.062, .3, 12), M.cloth, o.shirt, s * .035, -.17, 0, 0, 0, s * .16); q.add(G.sph(.066, 12), M.skin, S, s * .07, -.38, 0); }, s * .216, 1.055);
    const bs = [.93, 1, 1.07][L.boy === undefined ? 1 : L.boy], ws = [.9, 1, 1.14][L.yapi === undefined ? 1 : L.yapi]; g.scale.set(bs * ws, bs, bs * ws); return { g, L: leg(-1), R: leg(1), A: arm(-1), B: arm(1) };
  }
  function dressFarmer() { const old = me; const m = farmerModel(); toolFor(m); m.g.scale.multiplyScalar(1.12); me = Object.assign(old || { x: 0, z: 0, ry: .3, ph: 0, path: [], act: 0, idle: 0, wave: 0 }, m); if (old && old.root) scene.remove(old.root); me.root = m.g; scene.add(m.g); }
  const walkOK = (x, z) => { if (!inArea(x, z)) return false; const o = occ.get(key(x, z)); return o === undefined || typeof o === 'number' || (isItem(o) && typeOf(o) === 'yol'); };
  // kareler üstünde en kısa yol; hedef doluysa en yakın boş komşuya
  function findPath(x0, z0, x1, z1) {
    let [ax, az] = cellOf(x0, z0), [bx, bz] = cellOf(x1, z1); const D = [[1, 0], [-1, 0], [0, 1], [0, -1], [1, 1], [1, -1], [-1, 1], [-1, -1]]; if (ax === bx && az === bz) return [[x1, z1]]; const prev = new Map([[key(ax, az), null]]), q = [[ax, az]]; let best = [ax, az], bd = Math.hypot(ax - bx, az - bz);
    for (let i = 0; i < q.length; i++) { const [x, z] = q[i], d = Math.hypot(x - bx, z - bz); if (d < bd) { bd = d; best = [x, z]; } if (d === 0) break; for (const [a, b] of D) { const X = x + a, Z = z + b, k = key(X, Z); if (prev.has(k) || !walkOK(X, Z) || (a && b && (!walkOK(X, z) || !walkOK(x, Z)))) continue; prev.set(k, [x, z]); q.push([X, Z]); } }
    const out = []; let c = best; while (c && !(c[0] === ax && c[1] === az)) { out.unshift(center(c[0], c[1], 1, 1)); c = prev.get(key(c[0], c[1])); } if (bd === 0 && out.length) out[out.length - 1] = [x1, z1]; return out;
  }
  function farmerTo(x, z, act) { if (!me) return; me.path = findPath(me.x, me.z, x, z); me.next = act || 0; me.act = 0; me.idle = 0; }
  function farmerTile(i, st, old) { if (dig || helperMode || hush || !me || fin) return; const a = old === 4 && st === 2 ? 1 : old === 2 && st === 3 ? 2 : old === 1 && (st === 2 || st === 5) ? 3 : 0; if (!a) return; const t = GAME.farm[i], [x, z] = center(t.cx, t.cz, 1, 1); const near = Math.hypot(x - me.x, z - me.z) < .9; farmerTo(x, z, a); if (near) { me.path = []; me.act = .55; me.next = 0; } }
  function stepFarmer(dt) {
    if (!me) return; const T0 = uT.value; let sw = 0, y = 0, lean = 0, ar = 0;
    if (fin) { const m = objs.market, a = m.g.rotation.y; me.x = m.x + Math.sin(a) * 7.2; me.z = m.z + Math.cos(a) * 7.2; me.ry = a + Math.PI; me.path = []; ar = -2.3 + Math.sin(T0 * 6) * .3; }
    else if (dig && !me.path.length) { const q = stepDig(dt); if (q) { ar = q.ar; lean = q.lean; } }
    else if (me.act > 0) { me.act -= dt; lean = Math.sin(Math.min(1, (.55 - me.act) / .55) * Math.PI) * .85; ar = -lean * 1.1; }
    else if (me.path.length) { const far = me.path.length > 5 ? 7.6 : 4.6, [x, z] = me.path[0]; if (walkTo(me, x, z, far, dt)) me.path.shift(); sw = Math.sin(me.ph * 3.1) * (far > 5 ? .95 : .7); y = Math.abs(Math.cos(me.ph * 3.1)) * .05; if (!me.path.length && me.next) { me.act = .55; me.next = 0; } me.idle = 0; }
    else { me.idle += dt; const [cx, cz] = cellOf(me.x, me.z), o = occ.get(key(cx, cz)); if (o !== undefined && !walkOK(cx, cz)) { const f = nearestFree(cx, cz, 1, 1); if (f) [me.x, me.z] = center(f[0], f[1], 1, 1); } else if (typeof o === 'number' && me.idle > 1.6 && !place) { const f = nearestFree(cx, cz, 1, 1); if (f) { const [x, z] = center(f[0], f[1], 1, 1); farmerTo(x, z); } } else if (me.idle > 1) { let q = cam.yaw - me.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); me.ry += q * Math.min(1, dt * 2.5); if (me.idle % 14 > 11.6) { me.B.rotation.z = 2.6 + Math.sin(T0 * 9) * .28; me.wave = 1; } else me.wave = 0; } y = Math.sin(T0 * 2) * .008; }
    if (!me.wave || me.path.length || me.act > 0 || fin) me.B.rotation.z = 0; const g = me.g; g.position.set(me.x, .04 + y, me.z); g.rotation.set(lean, me.ry, 0, 'YXZ'); me.L.rotation.x = sw - lean; me.R.rotation.x = -sw - lean; me.A.rotation.x = -sw * .8 + ar; me.B.rotation.x = me.wave && !sw ? 0 : sw * .8 + ar; if (me.axe) { me.axe.visible = !!dig && !isRock(dig); me.pickx.visible = !!dig && isRock(dig); if (dig && me.path.length) me.B.rotation.x = -.5; }
  }
  const farmerOnTile = () => typeof occ.get(key(...cellOf(me.x, me.z))) === 'number';
  function farmerShot(L, yaw = .42) { return snapshot(farmerModel(L).g, new T.Vector3(0, .93, 0), 1.95, yaw, 640); }

  // ---------- ENGELLERİ ÇİFTÇİ KALDIRIR: yanına gider, balta ya da kazmayla vurur; dokundukça hızlanır ----------
  let dig = null; const isRock = o => o.t === 'tas' || o.t === 'kaya' || o.t === 'hazine';
  function toolFor(m) {
    const mk = f => { const k = new Kit(); f(k); const g = k.build(); g.position.set(.07, -.38, 0); g.rotation.x = .75; g.visible = false; m.B.add(g); return g; };
    m.axe = mk(a => { a.add(G.cyl(.024, .028, .86, 10), M.wood, 0xc08a50, 0, 0, .28, Math.PI / 2); a.add(G.box(.05, .28, .17, .02), M.metal, 0xc3ccd3, 0, -.1, .64); a.add(G.box(.07, .11, .13, .02), M.metal, 0xb03a2e, 0, .06, .64); });
    m.pickx = mk(p => { p.add(G.cyl(.024, .028, .84, 10), M.wood, 0xc08a50, 0, 0, .28, Math.PI / 2); p.add(G.tube([[0, .34, .52], [0, .16, .65], [0, 0, .68], [0, -.18, .65], [0, -.38, .5]], .038, 16, 8), M.metal, 0xaeb8c0); });
  }
  const obGap = o => { const [x, z] = obCenter(o), [w, d] = obSize(o); return Math.hypot(Math.max(0, Math.abs(me.x - x) - w * CELL / 2), Math.max(0, Math.abs(me.z - z) - d * CELL / 2)); };
  function digAt(o) {
    closeSheet(); if (!me || fin || place) return; if (o.hp === undefined) o.hp = obNeed(o);
    if (dig === o) { if (!me.path.length && obGap(o) < 2.4) { if (me.sw > .62 || me.sw < .2) me.sw = Math.max(me.sw % 1, .42); if (Date.now() - (me.tapT || 0) > 110) { me.tapT = Date.now(); strike(true); } } else me.hurry = 1; return; }
    dig = o; me.sw = .1; me.hurry = 0; me.act = 0; me.next = 0; playSystemBeep('click'); const [x, z] = obCenter(o); if (obGap(o) > 1.15) me.path = findPath(me.x, me.z, x, z); else me.path = [];
  }
  function strike(tapped) {
    const o = dig; if (!o) return; o.hp--; o.hitT = performance.now(); const [x, z] = obCenter(o), fx = (me.x - x) * .35, fz = (me.z - z) * .35; burst(x + fx, z + fz, isRock(o) ? [0xb3aca2, 0xd8d2c8, 0x8f8880] : [0xdcb27a, 0x8d6544, 0x6fae42], tapped ? 7 : 5, .3); chop(isRock(o)); haptic('nib');
    if (o.hp <= 0) { dig = null; me.idle = 0; obDone(o); }
  }
  // dönüş: kolun açısı, gövde eğimi
  function stepDig(dt) {
    const o = dig; if (GAME.obstacles.indexOf(o) < 0 || place) { dig = null; return null; } const [x, z] = obCenter(o); if (obGap(o) > 2.6) { dig = null; toast('<b>Oraya geçemiyorum</b>Önce yolumdaki engeli kaldıralım'); return null; }
    let q = Math.atan2(x - me.x, z - me.z) - me.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); me.ry += q * Math.min(1, dt * 9); const a = me.sw, b = a + dt * 1.05; me.sw = b % 1; if (a < .6 && b >= .6 && Date.now() - (me.tapT || 0) > 320) strike(false); if (!dig) return null; me.idle = 0;
    const p = me.sw, k = p < .42 ? smooth(0, .42, p) : 1 - smooth(.42, .6, p); return { ar: -.75 - k * 1.95, lean: .24 * (1 - k) };
  }
  // ---------- KEDİYLE KARŞILAŞMA: yanına gidersen bacağına sürtünür, sonra yerde yuvarlanır ----------
  function catGreet(a, dt) {
    const T0 = uT.value, d = me ? Math.hypot(a.x - me.x, a.z - me.z) : 99; a.cool = Math.max(0, (a.cool === undefined ? 2 : a.cool) - dt); a.g.rotation.order = 'YXZ';
    if (!a.gr) { a.g.rotation.z = 0; if (d < 2.7 && a.cool <= 0 && !me.path.length && !dig && !fin && !place && !inTutorial() && me.act <= 0) { a.gr = 'gel'; a.gt = 0; a.run = 0; a.wait = 0; a.an = Math.atan2(a.x - me.x, a.z - me.z); } else return false; }
    if (!me || me.path.length > 1 || fin || place) { a.gr = ''; a.cool = 4; a.tx = a.x; a.tz = a.z; a.wait = 1; a.g.rotation.z = 0; a.g.rotation.x = 0; return false; } a.gt += dt; let y = 0, rz = 0, rx = 0; const say = (k, t) => { if (!a.said || a.said !== k + t) { a.said = k + t; catVoice(a.it, k); } }, heart = n => burst(a.x, a.z, [0xff5f86, 0xff9ab0, 0xffd0dc], n, .45);
    if (a.gr === 'gel') { const R = .52, tx = me.x + Math.sin(a.an) * R, tz = me.z + Math.cos(a.an) * R; y = Math.abs(Math.sin((a.ph || 0) * 3.6)) * .06; if (walkTo(a, tx, tz, 2.4, dt)) { a.gr = 'surt'; a.gt = 0; say('mrrp', T0 | 0); } }
    else if (a.gr === 'surt') { // bacakların çevresinde dolanır, yanını yaslar
      a.an += dt * 1.55; const w = .46 + Math.sin(a.gt * 3.1) * .05; a.x = me.x + Math.sin(a.an) * w; a.z = me.z + Math.cos(a.an) * w; a.ry = a.an + Math.PI / 2; a.ph = (a.ph || 0) + dt * 2; rz = .2 + Math.sin(a.gt * 3.1) * .12; y = Math.abs(Math.sin(a.gt * 7)) * .02; if (a.gt > 1.4 && !a.h1) { a.h1 = 1; heart(7); } if (a.gt > 2.6 && !a.h2) { a.h2 = 1; say('miyav', 1 + (T0 | 0)); }
      if (a.gt > 4.6) { a.gr = 'yat'; a.gt = 0; a.h1 = a.h2 = 0; a.ry = Math.atan2(cam.x - me.x, 1) + cam.yaw + 1.3; const q = cam.yaw + .75; a.px = me.x + Math.sin(q) * 1.02; a.pz = me.z + Math.cos(q) * 1.02; } }
    else { // önüne yatar, göbeğini açıp sağa sola yuvarlanır
      const p = a.gt, in1 = smooth(0, .7, p), out = 1 - smooth(5.2, 5.8, p), k = in1 * out; a.x = lerp(a.x, a.px, Math.min(1, dt * 5)); a.z = lerp(a.z, a.pz, Math.min(1, dt * 5)); rz = k * (Math.PI + Math.sin(p * 2.7) * .85); y = k * .47 + Math.abs(Math.sin(p * 2.7)) * .03 * k; rx = k * Math.sin(p * 5.4) * .06;
      if (p > .8 && !a.h1) { a.h1 = 1; say('mrrp', 5 + (T0 | 0)); heart(8); } if (p > 3 && !a.h2) { a.h2 = 1; say('miyav', 9 + (T0 | 0)); heart(6); } if (p > 5.8) { a.gr = ''; a.h1 = a.h2 = 0; a.cool = 14 + Math.random() * 12; a.tx = a.x; a.tz = a.z; a.wait = 1.5; catMet(a.it); } }
    a.g.position.set(a.x, y, a.z); a.g.rotation.set(rx, a.ry, rz, 'YXZ'); return true;
  }
  // hazine sandığı: topraktan çıkar, kapağı açılır, sonra kaybolur
  let box = null;
  function chest(cx, cz) {
    if (box) scene.remove(box.g); const [x, z] = center(cx, cz, 1, 1), g = new T.Group(), k = new Kit(), l = new Kit(), D = .37, cur = a => { const s = new T.Shape(); s.moveTo(-D, 0); s.lineTo(D, 0); s.absarc(0, 0, D, 0, Math.PI); return s; };
    k.add(G.blob(.72, .04, 26), M.soil, 0x7a4e2c, 0, .02, 0, 0, 0, 0, 1, .3, 1); k.add(G.box(1.1, .5, D * 2, .05), M.wood, 0x8a5226, 0, .33, 0); for (const s of [-.48, 0, .48]) k.add(G.box(.1, .53, D * 2 + .04, .02), M.metal, 0xd9a02a, s, .33, 0);
    for (let i = 0; i < 46; i++) { const a = i * 2.4, r = Math.sqrt(i / 46); k.add(new T.CylinderGeometry(.075, .075, .022, 16), M.gold, 0xffcf4a, Math.cos(a) * r * .44, .6 + (1 - r) * .12, Math.sin(a) * r * .27, Math.sin(i * 7) * .5, 0, Math.cos(i * 5) * .5); }
    const lid = new T.ExtrudeGeometry(cur(), { depth: 1.1, bevelEnabled: false, curveSegments: 18 }); lid.rotateY(Math.PI / 2); lid.translate(-.55, 0, 0); l.add(lid, M.wood, 0x9a5f2e, 0, 0, D); for (const s of [-.48, 0, .48]) { const b = new T.TorusGeometry(D + .01, .03, 8, 20, Math.PI); b.rotateY(Math.PI / 2); l.add(b, M.metal, 0xd9a02a, s, 0, D); } l.add(G.box(.18, .2, .06, .02), M.gold, 0xffcf4a, 0, -.02, D * 2 + .02);
    const L = l.build(); L.position.set(0, .59, -D); g.add(k.build(), L); g.position.set(x, 0, z); g.rotation.y = cam.yaw; scene.add(g); box = { g, L, t: 0 }; burst(x, z, [0xffd54f, 0xfff3c4, 0xffb300], 26, .5);
  }
  function stepChest(dt) { if (!box) return; box.t += dt; const t = box.t, p = Math.min(1, t / .5), q = clamp((t - .45) / .5, 0, 1); box.g.scale.setScalar(t > 13 ? Math.max(.001, 1 - (t - 13) * 2) : p * (1 + .25 * Math.sin(p * Math.PI))); box.L.rotation.x = -1.9 * (1 - Math.pow(1 - q, 3)); if (t > 13.5) { scene.remove(box.g); box = null; } }
  // ---------- KEDİ PANELİ ----------
  function cartShot() { const g = cart.clone(true); g.position.set(0, 0, 0); g.rotation.set(0, 0, 0); g.visible = true; g.traverse(o => { o.visible = true; }); const b = new T.Box3().setFromObject(g), c = b.getCenter(new T.Vector3()); g.position.set(-c.x, 0, -c.z); return snapshot(g, new T.Vector3(0, c.y, 0), b.getSize(new T.Vector3()).length() * .84, .5, 560); }
  function catShot(c) { return snapshot(actorModel(c), new T.Vector3(0, .43, .05), 1.02, .62, 420); }
  function recoat() { for (const a of actors) if (a.t.slice(0, 3) === 'cat') { scene.remove(a.g); const q = catKey(a.it); a.k = a.it.id + q + 0; a.t = q; a.g = actorModel(q); scene.add(a.g); } }
  const catA = it => actors.find(a => a.it === it && a.t.slice(0, 3) === 'cat');
  function catHappy(it) { const a = catA(it); if (a) { a.wait = 2.5; burst(a.x, a.z, [0xff5f86, 0xff9ab0, 0xffd0dc], 12, .2); } }
  function callCat(it) { const a = catA(it); if (!a || !me) return; a.tx = me.x + Math.sin(me.ry + .5) * 1.1; a.tz = me.z + Math.cos(me.ry + .5) * 1.1; a.wait = 0; a.run = 1; if (Math.hypot(a.x - me.x, a.z - me.z) > 9) { a.x = me.x + (a.x - me.x) * .3; a.z = me.z + (a.z - me.z) * .3; } flyTo(me.x, me.z, W < H ? 15 : 12); }
  // ---------- FABRİKA ÇALIŞANLARI ----------
  const staffG = {}, GOODS_C = { jam_factory: 0xc2185b, milk_factory: 0xf6a8c0, juice_bar: 0xf08a2a, bakery: 0xe0a860, icecream_shop: 0xf3e3f0, candy_factory: 0xff6fa5 };
  function staffModel(id, r) { const k = new Kit(); person(k, { ...STAFF[id][r].o, work: 1 }); return k.build(); }
  function staffShot(id, r) { return snapshot(staffModel(id, r), new T.Vector3(0, 1.34, 0), .8, .35, 200); }
  function haul(id) { const s = staffG[id + 't']; if (s) s.load = 1; }
  function stepStaff(dt) {
    for (const id in STAFF) for (const r of ['t', 'p']) {
      const d = GAME.producers[id], o = objs[id], n = id + r; let s = staffG[n]; if (!d || !d.staff || !d.staff[r] || !o || o.x === undefined) { if (s) s.g.visible = false; continue; }
      const p = posOf(id), [w, h] = rot(id, p.r), dep = (p.r % 2 ? w : h) * CELL / 2 + .75, a = o.g.rotation.y, sd = r === 't' ? 1.35 : -1.35, fx = o.x + Math.sin(a) * dep + Math.cos(a) * sd, fz = o.z + Math.cos(a) * dep - Math.sin(a) * sd, sig = o.x + ',' + o.z + ',' + p.r;
      if (!s) { s = staffG[n] = { g: new T.Group(), path: [], ph: 0, ry: a }; s.g.add(staffModel(id, r)); s.g.scale.setScalar(1.05); if (r === 't') { const k = new Kit(); crate(k, 0, .7, .5, 0, GOODS_C[id], .62); s.box = k.build(); s.g.add(s.box); } scene.add(s.g); }
      if (s.sig !== sig) { s.sig = sig; s.x = fx; s.z = fz; s.ry = a; s.path = []; s.go = 0; } s.g.visible = true; let y = 0, lean = 0; const turn = t => { let q = t - s.ry; q = Math.atan2(Math.sin(q), Math.cos(q)); s.ry += q * Math.min(1, dt * 6); };
      if (r === 'p') { const busy = d.auto && d.produceEnd > 0; turn(busy ? a + Math.PI : a); if (busy) { lean = Math.abs(Math.sin(uT.value * 4 + o.x)) * .22; y = Math.abs(Math.sin(uT.value * 4 + o.x)) * .03; } }
      else if (s.path.length) { const [x, z] = s.path[0]; if (walkTo(s, x, z, 4.4 * (1 + .1 * getSkillLevel('staff_speed')), dt)) s.path.shift(); y = Math.abs(Math.sin(s.ph * 2.6)) * .09; if (!s.path.length) { if (s.go === 1) { s.go = 2; s.path = findPath(s.x, s.z, fx, fz); s.path.push([fx, fz]); } else s.go = 0; } }
      else { turn(a); if (s.load && d.autoCollect && !place) { s.load = 0; s.go = 1; const q = objs.house; s.path = findPath(s.x, s.z, q.x, q.z + 3.6); if (!s.path.length) s.go = 0; } }
      if (s.box) s.box.visible = s.go === 1 || (!s.go && d.autoCollect); s.g.position.set(s.x, .05 + y, s.z); s.g.rotation.set(lean, s.ry, 0, 'YXZ');
    }
  }
  function wearShot(c, k) { const L = { ...GAME.look, [c]: k }; if (c !== 'sapka') L.sapka = 'yok'; if (c !== 'aks') L.aks = 'yok'; const f = c === 'sapka' || c === 'sac'; return snapshot(farmerModel(L).g, new T.Vector3(0, f ? 1.42 : .98, 0), f ? (c === 'sac' ? 1 : .98) : 1.1, k === 'sepet' ? 2.5 : c === 'sac' ? .75 : .42, 200); }

  // ---------- KALİTE ve DÖNGÜ ----------
  const Q = { low: { pr: 1, sh: 1024, gr: 3500, ev: 4 }, mid: { pr: 1.5, sh: 2048, gr: 7000, ev: 2 }, high: { pr: 2, sh: 2048, gr: 12000, ev: 1 } }; let q = Q.mid, qn = 'mid', auto = true, fpsN = 0, fpsT = 0;
  function setQuality(v, fromAuto) { if (!fromAuto) { auto = !Q[v]; if (auto) v = matchMedia('(pointer:coarse)').matches ? 'mid' : 'high'; fpsN = fpsT = 0; } qn = v; q = Q[v]; renderer.setPixelRatio(Math.min(window.devicePixelRatio || 1, q.pr)); renderer.setSize(W, H); if (sun.shadow.mapSize.x !== q.sh) { sun.shadow.mapSize.set(q.sh, q.sh); if (sun.shadow.map) { sun.shadow.map.dispose(); sun.shadow.map = null; } } tufts.count = q.gr; F.berry.castShadow = F.weed.castShadow = v === 'high'; F.leaf.castShadow = v !== 'low'; if (ready) refreshGrass(); }
  function resize() { W = window.innerWidth; H = window.innerHeight; camera.aspect = W / H; camera.updateProjectionMatrix(); renderer.setSize(W, H); }
  let last = 0, fr = 0, running = true;
  function frame(dt, skip) {
    uT.value += dt; const now = Date.now(); updateCam(dt); if (dyn.size) { for (const i of [...dyn]) writeTile(i, now); dirtyInst(); } stepPests(dt); stepWorkers(now); drawObs(now); stepArea(dt); stepActors(dt); stepCrew(dt); stepTruck(dt); stepVisit(dt); stepLife(dt); stepFarmer(dt); stepChest(dt); stepStaff(dt); stepCrows(dt); stepFest(dt); stepWeather(dt); stepFx(dt); stepBump(dt); stepClouds(dt); stepCart(dt); stepLabels(dt); if (grid.visible) pad.material.opacity = pads.material.opacity = .45 + Math.sin(uT.value * 5) * .12; edgePan(dt); showRange();
    sun.shadow.needsUpdate = fr++ % q.ev === 0; if (!skip) renderer.render(scene, camera);
  }
  function loop(t) {
    requestAnimationFrame(loop); if (!ready || !running) return; if (window.POND_ON) { last = t; return; } if (catRoom.on) { const d = (t - last) / 1000; last = t; catRoom.frame(Math.min(Math.max(d, 0), .05)); return; } const raw = (t - last) / 1000; last = t; if (raw <= 0) return; if (auto && raw < .5 && uT.value > 3) { fpsN++; fpsT += raw; if (fpsT > 4) { const f = fpsN / fpsT; fpsN = fpsT = 0; if (f < 27 && qn !== 'low') setQuality(qn === 'high' ? 'mid' : 'low', true); } } frame(Math.min(raw, .08));
  }
  function makeSky() {
    const m = skyMat = new T.ShaderMaterial({ uniforms: { uN: { value: 0 }, uD: { value: 0 }, uW: { value: 0 } }, side: T.BackSide, depthWrite: false, fog: false, vertexShader: 'varying vec3 d; void main(){ d = position; gl_Position = projectionMatrix * modelViewMatrix * vec4(position,1.); }',
      fragmentShader: `uniform float uN,uD,uW; varying vec3 d; float h(vec2 p){return fract(sin(dot(p,vec2(41.3,289.1)))*43758.5);} float n(vec2 p){vec2 i=floor(p),f=fract(p);f=f*f*(3.-2.*f);return mix(mix(h(i),h(i+vec2(1,0)),f.x),mix(h(i+vec2(0,1)),h(i+vec2(1,1)),f.x),f.y);} float fb(vec2 p){return n(p)*.5+n(p*2.1)*.27+n(p*4.3)*.15+n(p*8.7)*.08;}
      void main(){ vec3 v=normalize(d); float y=max(v.y,0.); vec3 c=mix(vec3(.72,.85,.93),vec3(.16,.42,.80),pow(y,.55)); if(v.y>.02){ vec2 p=v.xz/(v.y+.18)*1.6; float k=smoothstep(.48,.78,fb(p+3.)); c=mix(c,vec3(1.,.99,.97),k*.85*smoothstep(.02,.2,v.y)); } vec3 s=normalize(vec3(-34.,58.,26.)); float a=max(dot(v,s),0.); c+=vec3(1.,.85,.6)*(pow(a,60.)*.6+pow(a,900.)*6.); if(v.y<0.) c=mix(vec3(.72,.85,.93),vec3(.30,.36,.18),smoothstep(0.,-.25,v.y)); vec3 nc=mix(vec3(.10,.16,.32),vec3(.02,.04,.13),pow(y,.5)); vec2 sp=floor(v.xz/(v.y+.3)*90.); nc+=step(.9965,h(sp))*step(.05,v.y)*.8; c=mix(c,mix(vec3(1.,.62,.38),c*vec3(1.,.72,.68),smoothstep(0.,.5,y)),uD*.8); c=mix(c,nc,uN); c=mix(c,vec3(.50,.56,.61)*(1.-uN*.75),uW*.7); gl_FragColor=vec4(c,1.);
      #include <tonemapping_fragment>
      #include <colorspace_fragment>
      }` }); return new T.Mesh(new T.SphereGeometry(400, 32, 20), m);
  }
  function create() {
    renderer = new T.WebGLRenderer({ canvas: $('scene'), antialias: true, powerPreference: 'high-performance' }); renderer.toneMapping = T.ACESFilmicToneMapping; renderer.toneMappingExposure = 1.02; renderer.shadowMap.enabled = true; renderer.shadowMap.type = T.PCFShadowMap; renderer.shadowMap.autoUpdate = false;
    Object.defineProperty(M, 'leafPaint', { get: () => M.cloth, enumerable: false });
    scene = new T.Scene(); scene.fog = new T.Fog(0xbfd8e6, 60, 220); camera = new T.PerspectiveCamera(38, 1, 1, 700); const sky = makeSky(), es = new T.Scene(); es.add(sky); const pm = new T.PMREMGenerator(renderer); scene.environment = pm.fromScene(es, 0, 1, 1000).texture; scene.environmentIntensity = .62; scene.add(sky); sky.frustumCulled = false;
    hemi = new T.HemisphereLight(0xcfe6ff, 0x7a8a4a, .55); scene.add(hemi); sun = new T.DirectionalLight(0xffe6bd, 3.3); sun.castShadow = true; sun.shadow.autoUpdate = false; Object.assign(sun.shadow.camera, { near: 5, far: 170 }); sun.shadow.bias = -.0006; sun.shadow.normalBias = .045; sun.shadow.radius = 2.5; scene.add(sun, sun.target); renderer.shadowMap.autoUpdate = true;
    makeMaterials(); makeSeasonal(); makeTerrain(); makeForest(); makeGrass(); makeFields(); makeWorkers(); makeObstacles(); makeFx(); makeGhost(); makeStop(); cart = makeCart(); truck = makeTruck(); makeFest(); makeWeather(); bindInput($('scene')); window.addEventListener('resize', resize); resize(); if (W < H) { cam.dist = cam.tdist = 54; } 
  }
  function buildShot(id) { const o = makeModel(id), l = GAME.producers[id] ? GAME.producers[id].level : 1; o.scaf.visible = false; o.lv5.visible = l >= 5; o.lv10.visible = l >= 10; return shot(id, o.g, 230); }
  function shot(t, gx, S = 128) {
    const rt = new T.WebGLRenderTarget(S * 2, S * 2, { colorSpace: T.SRGBColorSpace, samples: 4 }), sc = new T.Scene(), g = gx || (HELPERS_DB[t] ? crewModel(t) : itemModel('new:' + t).g), b = new T.Box3().setFromObject(g), c = b.getCenter(new T.Vector3()), r = b.getSize(new T.Vector3()).length() * (t === 'lamba' ? .2 : gx ? .44 : .52), cm = new T.PerspectiveCamera(26, 1, .1, 100);
    sc.environment = scene.environment; sc.environmentIntensity = .9; const l = new T.DirectionalLight(0xfff0d8, 2.6); l.position.set(-3, 5, 4); sc.add(l, new T.HemisphereLight(0xffffff, 0xb0a080, .8), g); cm.position.set(c.x + r * 1.5, c.y + r * 1.35, c.z + r * 3); cm.lookAt(c); const old = renderer.toneMapping; const po = M.pool.opacity; M.pool.opacity = 0; renderer.setRenderTarget(rt); renderer.setClearColor(0, 0); renderer.clear(); renderer.render(sc, cm); const n = S * 2, px = new Uint8Array(n * n * 4); renderer.readRenderTargetPixels(rt, 0, 0, n, n, px); renderer.setRenderTarget(null); renderer.setClearColor(0, 1); M.pool.opacity = po; rt.dispose();
    const cv = document.createElement('canvas'); cv.width = cv.height = n; const x = cv.getContext('2d'), im = x.createImageData(n, n), G2 = v => v; for (let i = 0; i < n; i++) for (let j = 0; j < n; j++) { const p = ((n - 1 - i) * n + j) * 4, o = (i * n + j) * 4, a = px[p + 3]; for (let q = 0; q < 3; q++) im.data[o + q] = G2(px[p + q]); im.data[o + 3] = a; } x.putImageData(im, 0, 0); return cv.toDataURL('image/png');
  }
  function start(gfx) { stepSeason(0, true); setQuality(gfx || 'auto'); requestAnimationFrame(loop); }

  function treeShot() { return shot('tree', makeModel('tree').g, 170); }
  const spots = () => { const L = [], C = { market: '#e0533f', house: '#d9483a', tree: '#f3a6c8' }; for (const id in objs) if (!isItem(id)) L.push([(objs[id].x + HALF) / CELL, (objs[id].z + HALF) / CELL, C[id] || '#5b86ae']); return L; };
  // satış olunca müşterinin üstünde altın görünür
  let saleT = 0; function sale(i, v) { const n = performance.now(); if (n - saleT < 1100 || cam.dist > 64 || sheetOpenC() || document.hidden) return; const b = (labels.market || { bub: [] }).bub[i]; if (!b || b.style.display === 'none') return; saleT = n; const o = document.createElement('span'); o.className = 'w-sale'; o.innerHTML = '+' + fmtN(v) + COIN; b.appendChild(o); setTimeout(() => o.remove(), 1200); }
  return { flyObj: id => { const o = objs[id]; if (o) flyTo(o.x, o.z + 2, W < H ? 40 : 30); }, labelEl: id => labels[id] && labels[id].e, merchantOpen, repaint, paintShot, lifeSay, undoPlace, sale, spots, cartShot, catRoom, bump, celebrate, intro, popEl: id => labels[id] && labels[id].pop && labels[id].pop.offsetParent ? labels[id].pop : null, makeEl: id => labels[id] && labels[id].mk, treeShot, buildShot, catShot, recoat, catHappy, callCat, staffShot, haul, wearShot, chest, farmerShot, dressFarmer, night: () => night, face: faceShot, crows: sendCrows, crowCount: () => crowsA.filter(c => c.st !== 'out').length, look, finale: setFinale, confetti() { const m = objs.market; for (let i = 0; i < 4; i++) setTimeout(() => firework(m.x + rr(-6, 6), rr(7, 11), m.z + rr(-6, 2), 44, 6), i * 420); }, friendJoy(id) { if (vis && vis.id === id) vis.joy = 1.4; }, inRange, henTo, shot, nearFields, nearItem, dropItem, removeSel, quiet(v) { hush = v; }, expand, addOb, removeOb, closeOb, get obSel() { return obSel; }, obRect(o) { const [x, z] = obCenter(o), a = project(x, 1.2, z); return { getBoundingClientRect: () => ({ left: a.x - 30, top: a.y }) }; }, refreshGrass, create, load, start, tile, cell, addTile, openObj, closeSheet, startLand, startBuild, startEdit, startMove, undoMove, toggleGroup, rotatePlace, confirmPlace, cancelPlace, setQuality, flyTo,
    notify(id, on) { notif[id] = on; }, get focus() { return focus; }, set focus(v) { focus = v; }, get placing() { return !!place; }, setTutTile(v) { tutTile = v; }, focusTile(i) { const t = GAME.farm[i], [x, z] = center(t.cx, t.cz, 1, 1); flyTo(x, z + .6, W < H ? 26 : 22); },
    overview() { flyTo(2, 1, W < H ? 62 : 44); },
    dbg: { life, actors: () => actors, staffG, me: () => me, farmerTo, crowsA: () => crowsA, vis: () => vis, stepSeason, truckAt: () => [truckPh, truckX], crew, actors: () => actors, M, cam, openOb, obCenter, scene: () => scene, objs, frame, project, center, get place() { return place; }, stop() { running = false; }, info: () => renderer.info, occ } };
})();

