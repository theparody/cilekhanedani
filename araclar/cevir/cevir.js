// 3D/oyun.js içindeki oyun kurallarını Kotlin'e çevirir. Ekran, çizim ve ses işlevleri çevrilmez; Kotlin tarafında Ekran üzerinden çağrılır.
const fs = require('fs'), path = require('path'), acorn = require(process.env.ACORN || 'acorn');
const oyunJs = fs.readFileSync(path.join(__dirname, '../../3D/oyun.js'), 'utf8'), src = oyunJs + (process.env.EK ? '\n' + fs.readFileSync(process.env.EK, 'utf8') : ''), out = process.argv[2], pkg = 'tr.com.febihub.cilek.kural';
const ekran = new Set(fs.readFileSync(path.join(__dirname, 'ekran.txt'), 'utf8').split(/\s+/).filter(Boolean));
const ast = acorn.parse(src, { ecmaVersion: 2023 });
const KW = new Set('in is as fun val var when object typealias interface package null this true false class try return typeof super throw while for if else do break continue'.split(' ')), nm = s => /^_+$/.test(s) ? 'alt' + s.length : KW.has(s) ? s + '_' : s.replace(/\$/g, 'S_');
const str = s => '"' + [...String(s)].map(c => c === '\\' ? '\\\\' : c === '"' ? '\\"' : c === '$' ? '\\$' : c === '\n' ? '\\n' : c === '\r' ? '' : c === '\t' ? '\\t' : c).join('') + '"';
const num = v => Number.isInteger(v) && Math.abs(v) < 1e15 ? v + '.0' : String(v).replace('e+', 'e');
let uid = 0, scopes = [], fnl = [], top = {}; const N = c => ({ c, t: 'N' }), B = c => ({ c, t: 'B' }), S = c => ({ c, t: 'S' }), A = c => ({ c, t: 'A' });
const find = n => { for (let i = scopes.length - 1; i >= 0; i--) if (scopes[i].has(n)) return scopes[i].get(n); return null; }, decl = (n, k) => { scopes[scopes.length - 1].set(n, k || { c: nm(n) }); return nm(n); };
const un = e => /^\(.*\)$/.test(e) ? e : e, n = e => { const x = ex(e); return x.t === 'N' ? x.c : `say(${x.c})`; }, s = e => { const x = ex(e); return x.t === 'S' ? x.c : `yaz(${x.c})`; }, a = e => ex(e).c;
function b(e) { // doğru/yanlış bağlamı
  if (e.type === 'LogicalExpression' && e.operator !== '??') return `(${b(e.left)} ${e.operator} ${b(e.right)})`; if (e.type === 'UnaryExpression' && e.operator === '!') return `!${b(e.argument)}`;
  const x = ex(e); return x.t === 'B' ? (/^[\w.]+(\(.*\))?$/.test(x.c) || x.c[0] === '(' ? x.c : `(${x.c})`) : `dogru(${x.c})`;
}
const has = (node, f) => { let r = false; (function w(x) { if (r || !x || typeof x !== 'object') return; if (Array.isArray(x)) return x.forEach(w); if (x.type && f(x)) { r = true; return; } for (const k in x) if (k !== 'start' && k !== 'end') w(x[k]); })(node); return r; };
const isFn = x => /Function/.test(x.type);
function pat(p, v, how) { // yapı bozma: how(name, code)
  if (!p) return []; if (p.type === 'Identifier') return [how(p.name, v)]; if (p.type === 'MemberExpression') return [`ata(${a(p.object)}, ${key(p)}, ${v})`]; if (p.type === 'AssignmentPattern') { const t = 'p' + ++uid; return [`val ${t} = ${v}`, ...pat(p.left, `if (${t} === Yok) ${a(p.right)} else ${t}`, how)]; }
  const t = 'p' + ++uid, o = [`val ${t}: Any? = ${v}`];
  if (p.type === 'ArrayPattern') p.elements.forEach((e, i) => { if (e) o.push(...(e.type === 'RestElement' ? pat(e.argument, `cm(${t}, "slice", ${num(i)})`, how) : pat(e, `sira(${t}, ${i})`, how))); });
  else for (const q of p.properties) o.push(...pat(q.value, `ob(${t}, ${q.computed ? a(q.key) : str(q.key.name ?? q.key.value)})`, how)); return o;
}
const names = p => !p ? [] : p.type === 'Identifier' ? [p.name] : p.type === 'AssignmentPattern' ? names(p.left) : p.type === 'RestElement' ? names(p.argument) : p.type === 'ArrayPattern' ? p.elements.flatMap(names) : p.type === 'ObjectPattern' ? p.properties.flatMap(q => names(q.value)) : [];
const key = m => m.computed ? a(m.property) : str(m.property.name);
function params(ps, get) { const o = []; ps.forEach((p, i) => { if (p.type === 'RestElement') { o.push(`var ${decl(p.argument.name)}: Any? = kalan(a_, ${i})`); return; } const L = p.type === 'AssignmentPattern' ? p.left : p, v = p.type === 'AssignmentPattern' ? `(if (${get(i)} === Yok) ${a(p.right)} else ${get(i)})` : get(i); if (L.type === 'Identifier' && v === nm(L.name) && false) return; names(L).forEach(x => decl(x)); o.push(...pat(L, v, (x, c) => `var ${nm(x)}: Any? = ${c}`)); }); return o; }
function lam(f) { const l = 'f' + ++uid; scopes.push(new Map()); fnl.push(l); const p = params(f.params, i => `a_.al(${i})`), body = f.body.type === 'BlockStatement' ? block(f.body.body) : [`return@${l} ${a(f.body)}`]; fnl.pop(); scopes.pop(); const t = [...p, ...body]; return `Fn ${l}@{ a_ -> ${t.length ? '\n' + t.join('\n') + '\n' : ''}Yok }`; }
const args = L => L.map(x => x.type === 'SpreadElement' ? `Yay(${a(x.argument)})` : a(x)).join(', '), M1 = { floor: 'floor', ceil: 'ceil', abs: 'abs', sqrt: 'sqrt', sin: 'sin', cos: 'cos', tan: 'tan', exp: 'exp', log: 'ln', log10: 'log10', atan2: 'atan2', hypot: 'hypot', atan: 'atan', asin: 'asin', acos: 'acos', trunc: 'truncate' };
function call(e) {
  const c = e.callee, L = e.arguments, sp = L.some(x => x.type === 'SpreadElement');
  if (c.type === 'MemberExpression' && !c.computed) {
    const o = c.object, m = c.property.name;
    if (o.type === 'Identifier' && !find(o.name)) {
      if (o.name === 'Math') { if (m === 'random') return N('rastgele()'); if (m === 'round') return N(`yuvarla(${n(L[0])})`); if (m === 'max' || m === 'min') return N(!sp && L.length === 2 ? `${m === 'max' ? 'enb' : 'enk'}(${n(L[0])}, ${n(L[1])})` : `${m === 'max' ? 'enbL' : 'enkL'}(${args(L)})`); if (m === 'pow') return N(`us(${n(L[0])}, ${n(L[1])})`); if (m === 'sign') return N(`isaret(${n(L[0])})`); if (M1[m]) return N(`kotlin.math.${M1[m]}(${L.map(n).join(', ')})`); throw Error('Math.' + m); }
      if (o.name === 'Date' && m === 'now') return N('simdi()'); if (['Object', 'Array', 'JSON', 'String', 'Number', 'Promise'].includes(o.name)) return A(`genel("${o.name}.${m}"${L.length ? ', ' + args(L) : ''})`); if (o.name === 'console') return A('Yok');
    }
    if (c.optional || e.optional) { const t = 'o' + ++uid; return A(`(${a(o)}).let { ${t} -> if (${t} == null || ${t} === Yok) Yok else cm(${t}, ${str(m)}${L.length ? ', ' + args(L) : ''}) }`); }
    return A(`cm(${a(o)}, ${str(m)}${L.length ? ', ' + args(L) : ''})`);
  }
  if (c.type === 'MemberExpression') return A(`cm(${a(c.object)}, ${a(c.property)}${L.length ? ', ' + args(L) : ''})`);
  if (c.type === 'Identifier' && !find(c.name)) {
    const T = top[c.name]; if (T && T.fn) { if (sp || T.rest) return A(`${nm(c.name)}_f.cagir(${args(L)})`); T.used = 1; return A(`${nm(c.name)}(${L.slice(0, T.n).map(a).join(', ')})`); }
    if (!T) { if (c.name === 'setTimeout' || c.name === 'setInterval') return A(`${c.name === 'setTimeout' ? 'sonra' : 'surekli'}(${args(L)})`); if (/^(clearTimeout|clearInterval)$/.test(c.name)) return A(`iptal(${args(L)})`); if (c.name === 'requestAnimationFrame') return A(`sonra(${a(L[0])}, 16.0)`); if (c.name === 'cancelAnimationFrame') return A(`iptal(${args(L)})`); if (c.name === 'parseInt') return N(`tamSayi(${a(L[0])})`); if (c.name === 'parseFloat' || c.name === 'Number') return N(`say(${a(L[0])})`); if (c.name === 'String') return S(`yaz(${a(L[0])})`); if (c.name === 'isNaN') return B(`(${n(L[0])}).isNaN()`); if (c.name === 'Boolean') return B(b(L[0])); }
  }
  return A(`cal(${a(c)}${L.length ? ', ' + args(L) : ''})`);
}
const pure = x => x.type === 'Identifier' || x.type === 'Literal' || x.type === 'ThisExpression' || x.type === 'MemberExpression' && pure(x.object) && (!x.computed || pure(x.property));
function setv(l, v) { return l.type === 'Identifier' ? [`${ref(l.name)} = ${v}`, ref(l.name)] : null; }
function ref(x) { const f = find(x); if (f) return f.c; const T = top[x]; if (T) return T.fn ? nm(x) + '_f' : nm(x); if (x === 'undefined') return 'Yok'; if (x === 'NaN') return 'Double.NaN'; if (x === 'Infinity') return 'Double.POSITIVE_INFINITY'; if (['document', 'window', 'navigator', 'localStorage', 'location', 'World', 'performance', 'Object', 'Array', 'Boolean', 'String', 'Number', 'Image', 'Audio', 'innerWidth', 'innerHeight', 'audioCtx', 'screen', 'matchMedia'].includes(x)) return 'G_' + x; throw Error('bilinmeyen ad: ' + x); }
const assignOp = (op, l, r) => { const L = { type: 'X', x: l }; if (op === '+') { return l.t === 'S' ? S(`${l.c} + ${s(r)}`) : (() => { const q = ex(r); return l.t === 'N' && q.t === 'N' ? N(`${l.c} + ${q.c}`) : A(`art(${l.c}, ${q.c})`); })(); } const ln = l.t === 'N' ? l.c : `say(${l.c})`; if (op === '**') return N(`us(${ln}, ${n(r)})`); if (op === '||') return A(`veya(${l.c}) { ${a(r)} }`); if (op === '&&') return A(`ve(${l.c}) { ${a(r)} }`); if (op === '??') return A(`yoksa(${l.c}) { ${a(r)} }`); if ('|&^'.includes(op) || op === '<<' || op === '>>') return N(`bit("${op}", ${ln}, ${n(r)})`); return N(`${ln} ${op} (${n(r)})`); };
function assign(e, st) {
  const l = e.left, op = e.operator.slice(0, -1);
  if (/Pattern/.test(l.type)) { const L = pat(l, a(e.right), (x, c) => `${ref(x)} = ${c}`); return A(st ? L.join('\n') : `run { ${L.join('; ')}; Yok }`); }
  if (l.type === 'Identifier') { const r = ref(l.name), v = op ? assignOp(op, A(r), e.right).c : a(e.right); return A(st ? `${r} = ${v}` : `(${v}).also { it_ -> ${r} = it_ }`.replace(/it_/g, 'q' + ++uid)); }
  if (!op) return A(`ata(${a(l.object)}, ${key(l)}, ${a(e.right)})`);
  if (pure(l)) return A(`ata(${a(l.object)}, ${key(l)}, ${assignOp(op, A(`ob(${a(l.object)}, ${key(l)})`), e.right).c})`);
  const t = 'o' + ++uid; return A(`run { val ${t} = ${a(l.object)}; val ${t}k: Any? = ${key(l)}; ata(${t}, ${t}k, ${assignOp(op, A(`ob(${t}, ${t}k)`), e.right).c}) }`);
}
function upd(e, st) {
  const d = e.operator === '++' ? '1.0' : '-1.0', l = e.argument; if (l.type === 'Identifier') { const r = ref(l.name); if (st) return A(`${r} = say(${r}) + ${d}`); const q = 'q' + ++uid; return N(e.prefix ? `(say(${r}) + ${d}).also { ${q} -> ${r} = ${q} }` : `say(${r}).also { ${q} -> ${r} = ${q} + ${d} }`); }
  return N(`arttir(${a(l.object)}, ${key(l)}, ${d}, ${e.prefix})`);
}
function ex(e) {
  switch (e.type) {
    case 'Literal': if (e.regex) return A(`Duzen(${str(e.regex.pattern)}, "${e.regex.flags}")`); return typeof e.value === 'number' ? N(num(e.value)) : typeof e.value === 'string' ? S(str(e.value)) : typeof e.value === 'boolean' ? B(String(e.value)) : A('null');
    case 'TemplateLiteral': { const o = []; e.quasis.forEach((q, i) => { if (q.value.cooked || !i) o.push(str(q.value.cooked)); if (e.expressions[i]) o.push(s(e.expressions[i])); }); return S('(' + o.join(' + ') + ')'); }
    case 'Identifier': return A(ref(e.name)); case 'ThisExpression': return A('Yok');
    case 'ArrayExpression': return A(`diz(${e.elements.map(x => !x ? 'Yok' : x.type === 'SpreadElement' ? `Yay(${a(x.argument)})` : a(x)).join(', ')})`);
    case 'ObjectExpression': return A(`nes(${e.properties.map(p => p.type === 'SpreadElement' ? `Yay(${a(p.argument)}), null` : p.kind === 'set' ? '"_", Yok' : p.kind === 'get' ? `${str(p.key.name)}, Oku(${a(p.value)})` : `${p.computed ? s(p.key) : str(p.key.name ?? p.key.value)}, ${a(p.value)}`).join(', ')})`);
    case 'ArrowFunctionExpression': case 'FunctionExpression': return A(lam(e));
    case 'UnaryExpression': { const o = e.operator, x = e.argument; if (o === '!') return B(b(e)); if (o === '-') return N(`(-${n(x)})`); if (o === '+') return N(n(x)); if (o === 'typeof') return S(x.type === 'Identifier' && !find(x.name) && !top[x.name] && !/^(document|window|navigator|World)$/.test(x.name) ? '"undefined"' : `turu(${a(x)})`); if (o === 'void') return A('Yok'); if (o === 'delete') return B(`sil(${a(x.object)}, ${key(x)})`); if (o === '~') return N(`bit("^", ${n(x)}, -1.0)`); throw Error(o); }
    case 'UpdateExpression': return upd(e); case 'AssignmentExpression': return assign(e);
    case 'LogicalExpression': { if (e.operator === '??') return A(`yoksa(${a(e.left)}) { ${a(e.right)} }`); const l = ex(e.left), r = ex(e.right); if (l.t === 'B' && r.t === 'B') return B(b(e)); return A(`${e.operator === '&&' ? 've' : 'veya'}(${l.c}) { ${r.c} }`); }
    case 'ConditionalExpression': { const x = ex(e.consequent), y = ex(e.alternate); return { c: `(if (${b(e.test)}) ${x.c} else ${y.c})`, t: x.t === y.t ? x.t : 'A' }; }
    case 'BinaryExpression': { const o = e.operator, l = e.left, r = e.right; if (o === '+') { const x = ex(l), y = ex(r); if (x.t === 'N' && y.t === 'N') return N(`(${x.c} + ${y.c})`); if (x.t === 'S' || y.t === 'S') return S(`(${x.t === 'S' ? x.c : `yaz(${x.c})`} + ${y.t === 'S' ? y.c : `yaz(${y.c})`})`); return A(`art(${x.c}, ${y.c})`); }
      if ('-*/%'.includes(o)) return N(`(${n(l)} ${o} ${n(r)})`); if (o === '**') return N(`us(${n(l)}, ${n(r)})`); if (['<', '>', '<=', '>='].includes(o)) { const x = ex(l), y = ex(r); return x.t === 'N' || y.t === 'N' ? B(`(${x.t === 'N' ? x.c : `say(${x.c})`} ${o} ${y.t === 'N' ? y.c : `say(${y.c})`})`) : B(`kiyas("${o}", ${x.c}, ${y.c})`); }
      if (o === '===' || o === '!==') return B(`${o === '!==' ? '!' : ''}es(${a(l)}, ${a(r)})`); if (o === '==' || o === '!=') return B(`${o === '!=' ? '!' : ''}benzer(${a(l)}, ${a(r)})`); if (o === 'in') return B(`varMi(${s(l)}, ${a(r)})`); if (o === 'instanceof') return B('false'); return N(`bit("${o}", ${n(l)}, ${n(r)})`); }
    case 'SequenceExpression': { const L = e.expressions; return A(`run { ${L.slice(0, -1).map(x => stx(x).join('; ')).join('; ')}; ${a(L[L.length - 1])} }`); }
    case 'MemberExpression': { const o = e.object; if (o.type === 'Identifier' && o.name === 'Math' && !find('Math')) return N(e.property.name === 'PI' ? 'Math.PI' : 'Math.E'); if (e.optional) { const t = 'o' + ++uid; return A(`(${a(o)}).let { ${t} -> if (${t} == null || ${t} === Yok) Yok else ob(${t}, ${key(e)}) }`); } if (!e.computed && e.property.name === 'length') return N(`say(ob(${a(o)}, "length"))`); return A(`ob(${a(o)}, ${key(e)})`); }
    case 'ChainExpression': return ex(e.expression); case 'CallExpression': return call(e); case 'AwaitExpression': return ex(e.argument);
    case 'NewExpression': { const c = e.callee.name; if (c === 'Date') return A(`Tarih(${args(e.arguments)})`); if (c === 'Set') return A(`Kume(${args(e.arguments)})`); if (c === 'Map') return A(`Harita(${args(e.arguments)})`); if (c === 'Error') return A(`nes("message", ${args(e.arguments)})`); return A(`bos()`); }
  } throw Error('ifade: ' + e.type);
}
function stx(e) { // ifade cümlesi
  if (e.type === 'AssignmentExpression') return [assign(e, true).c]; if (e.type === 'UpdateExpression') return [upd(e, true).c]; if (e.type === 'SequenceExpression') return e.expressions.flatMap(stx); if (e.type === 'ConditionalExpression') return [`if (${b(e.test)}) {\n${stx(e.consequent).join('\n')}\n} else {\n${stx(e.alternate).join('\n')}\n}`];
  if (e.type === 'LogicalExpression') return [`if (${e.operator === '||' ? '!' : ''}${e.operator === '??' ? `yokMu(${a(e.left)})` : b(e.left)}) {\n${stx(e.right).join('\n')}\n}`]; if (e.type === 'Literal' || e.type === 'Identifier') return []; if (e.type === 'UnaryExpression' && e.operator === 'void') return stx(e.argument); return [ex(e).c];
}
let loops = []; const blk = x => { scopes.push(new Map()); const r = x.type === 'BlockStatement' ? block(x.body) : st(x); scopes.pop(); return '{\n' + r.join('\n') + '\n}'; };
function block(L) { const o = []; for (const x of L) if (x.type === 'FunctionDeclaration') o.push(`var ${decl(x.id.name)}: Any? = Yok`); for (const x of L) if (x.type === 'FunctionDeclaration') o.push(`${nm(x.id.name)} = ${lam(x)}`); for (const x of L) if (x.type === 'VariableDeclaration') for (const d of x.declarations) names(d.id).forEach(q => decl(q)); for (const x of L) if (x.type !== 'FunctionDeclaration') { o.push(...st(x)); if (/^(Return|Throw|Break|Continue)/.test(x.type)) break; } return o; }
function vars(x) { const o = []; for (const d of x.declarations) { const N0 = names(d.id); N0.forEach(q => decl(q)); if (!d.init) { N0.forEach(q => o.push(`var ${nm(q)}: Any? = Yok`)); continue; } if (d.id.type === 'Identifier') { if (has(d.init, isFn)) o.push(`var ${nm(d.id.name)}: Any? = Yok`, `${nm(d.id.name)} = ${a(d.init)}`); else o.push(`var ${nm(d.id.name)}: Any? = ${a(d.init)}`); } else o.push(...pat(d.id, a(d.init), (q, c) => `var ${nm(q)}: Any? = ${c}`)); } return o; }
function st(x) {
  switch (x.type) {
    case 'ExpressionStatement': return stx(x.expression); case 'VariableDeclaration': return vars(x); case 'EmptyStatement': return []; case 'BlockStatement': return ['run ' + blk(x)];
    case 'ReturnStatement': return [`return${fnl.length && fnl[fnl.length - 1] ? '@' + fnl[fnl.length - 1] : ''} ${x.argument ? a(x.argument) : 'Yok'}`];
    case 'IfStatement': return [`if (${b(x.test)}) ${blk(x.consequent)}${x.alternate ? ` else ${blk(x.alternate)}` : ''}`];
    case 'ForOfStatement': case 'ForInStatement': { const l = 'd' + ++uid, t = 'e' + uid; const r = a(x.right); scopes.push(new Map()); const d = x.left.declarations[0].id; names(d).forEach(q => decl(q)); const h = pat(d, t, (q, c) => `var ${nm(q)}: Any? = ${c}`); loops.push([l]); const bd = x.body.type === 'BlockStatement' ? block(x.body.body) : st(x.body); loops.pop(); scopes.pop(); return [`${l}@ for (${t} in ${x.type === 'ForInStatement' ? 'anahtarlar' : 'yinele'}(${r})) {\n${[...h, ...bd].join('\n')}\n}`]; }
    case 'ForStatement': { const l = 'd' + ++uid; scopes.push(new Map()); const o = x.init ? (x.init.type === 'VariableDeclaration' ? vars(x.init) : stx(x.init)) : [], V = x.init && x.init.type === 'VariableDeclaration' ? x.init.declarations.flatMap(d => names(d.id)) : []; const cond = x.test ? b(x.test) : 'true', up = x.update ? stx(x.update) : []; const wr = q => has(x.body, y => y.type === 'AssignmentExpression' && y.left.name === q || y.type === 'UpdateExpression' && y.argument.name === q), cp = has(x.body, isFn) ? V.filter(q => !wr(q)) : []; scopes.push(new Map()); cp.forEach(q => scopes[scopes.length - 1].set(q, { c: nm(q) + '_' + l })); const cont = has(x.body, y => y.type === 'ContinueStatement'); loops.push([l, cont && up.length ? 'g' + l : 0]); const bd = x.body.type === 'BlockStatement' ? block(x.body.body) : st(x.body); loops.pop(); scopes.pop(); scopes.pop(); const c2 = cp.map(q => `val ${nm(q)}_${l}: Any? = ${nm(q)}`); return [`run {\n${o.join('\n')}\n${l}@ while (${cond}) {\n${cont && up.length ? `run g${l}@{\n${[...c2, ...bd].join('\n')}\n}` : [...c2, ...bd].join('\n')}\n${up.join('\n')}\n}\n}`]; }
    case 'WhileStatement': { const l = 'd' + ++uid; loops.push([l]); const r = [`${l}@ while (${b(x.test)}) ${blk(x.body)}`]; loops.pop(); return r; } case 'DoWhileStatement': { const l = 'd' + ++uid; loops.push([l]); const r = [`${l}@ do ${blk(x.body)} while (${b(x.test)})`]; loops.pop(); return r; }
    case 'BreakStatement': return [`break@${loops[loops.length - 1][0]}`]; case 'ContinueStatement': { const q = loops[loops.length - 1]; return [q[1] ? `return@${q[1]}` : `continue@${q[0]}`]; }
    case 'TryStatement': return [`try ${blk(x.block)}${x.handler ? (() => { scopes.push(new Map()); const t = 'h' + ++uid; const p = x.handler.param ? names(x.handler.param).map(q => `val ${decl(q)}: Any? = hata(${t})`) : [`hata(${t})`]; const r = ` catch (${t}: Exception) {\n${[...p, ...block(x.handler.body.body)].join('\n')}\n}`; scopes.pop(); return r; })() : ''}${x.finalizer ? ` finally ${blk(x.finalizer)}` : ''}`];
    case 'ThrowStatement': return [`throw JsHata(${a(x.argument)})`]; case 'FunctionDeclaration': return []; case 'LabeledStatement': return st(x.body);
  } throw Error('cümle: ' + x.type);
}
// ---- üst düzey ----
const yeniden = new Set(); (function w(x, d) { if (!x || typeof x !== 'object') return; if (Array.isArray(x)) return x.forEach(w); if (x.type === 'AssignmentExpression' && x.left.type === 'Identifier') yeniden.add(x.left.name); for (const k in x) if (k !== 'start' && k !== 'end') w(x[k]); })(ast);
const D = []; for (const x of ast.body) { if (x.type === 'FunctionDeclaration') D.push({ n: x.id.name, f: x, s: x.start }); else if (x.type === 'VariableDeclaration') for (const d of x.declarations) { if (d.id.type === 'Identifier' && d.init && isFn(d.init) && !yeniden.has(d.id.name)) D.push({ n: d.id.name, f: d.init, s: x.start }); else D.push({ d, n: names(d.id)[0], all: names(d.id), s: x.start }); } else if (x.type === 'ExpressionStatement' || x.type === 'ForInStatement' || x.type === 'ForOfStatement') D.push({ e: x, s: x.start }); }
for (const q of D) if (q.f) top[q.n] = { fn: 1, n: q.f.params.length, rest: q.f.params.some(p => p.type === 'RestElement') }; else if (q.d) q.all.forEach(z => top[z] = {});
const F = [], I = [], V = [], ekF = [], ekI = [], ekV = []; const hedef = q => q.s >= oyunJs.length; let atla = 0;
const HT = [];
for (const q of D) { try {
  uid = uid; scopes = [new Map()]; fnl = []; loops = [];
  if (q.e) { const t = src.slice(q.e.start, q.e.end); if (/document|window|addEventListener|init\(\)|setInterval|requestAnimation/.test(t)) { atla++; continue; } (hedef(q) ? ekI : I).push(st(q.e.type === 'ExpressionStatement' ? q.e : q.e).join('\n')); continue; }
  if (q.f) { const e = nm(q.n), P = q.f.params, ek = ekran.has(q.n); let bd; scopes = [new Map()]; if (ek) bd = [`return Ekran.cagir(${str(q.n)}, a_)`]; else { fnl.push(''); bd = [...params(P, i => top[q.n].rest ? `a_.al(${i})` : `a${i}_`), ...(q.f.body.type === 'BlockStatement' ? block(q.f.body.body) : [`return ${a(q.f.body)}`])]; if (!/^return/.test(bd[bd.length - 1] || '')) bd.push('return Yok'); fnl.pop(); }
    const sig = P.map((p, i) => `a${i}_: Any? = Yok`).join(', '); if (ek) (hedef(q) ? ekF : F).push(`fun ${e}(${sig}): Any? = Ekran.cagir(${str(q.n)}${P.map((p, i) => `, a${i}_`).join('')})\nval ${e}_f = Fn { a_ -> ${e}(${P.map((p, i) => `a_.al(${i})`).join(', ')}) }`);
    else if (top[q.n].rest) (hedef(q) ? ekF : F).push(`val ${e}_f = Fn ff@{ a_ -> \n${bd.join('\n').replace(/^return /gm, 'return@ff ')}\n}`); else (hedef(q) ? ekF : F).push(`fun ${e}(${sig}): Any? {\n${bd.join('\n')}\n}\nval ${e}_f = Fn { a_ -> ${e}(${P.map((p, i) => `a_.al(${i})`).join(', ')}) }`); continue; }
  q.all.forEach(z => (hedef(q) ? ekV : V).push(`var ${nm(z)}: Any? = Yok`)); if (ekran.has(q.n)) { atla++; continue; } if (q.d.init) (hedef(q) ? ekI : I).push(pat(q.d.id, a(q.d.init), (z, c) => `${nm(z)} = ${c}`).join('\n'));
} catch (h) { HT.push((q.n || 'cümle') + ': ' + h.message); } }
if (HT.length) { console.log('ÇEVRİLEMEDİ\n' + HT.join('\n')); process.exitCode = 1; }
fs.rmSync(out, { recursive: true, force: true }); fs.mkdirSync(out, { recursive: true }); const bas = `// araclar/cevir/cevir.js ile 3D/oyun.js'ten üretildi; elle değiştirme.\n@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "NAME_SHADOWING", "UNREACHABLE_CODE", "UNUSED_EXPRESSION", "UNUSED_VALUE", "ASSIGNED_BUT_NEVER_ACCESSED_VARIABLE", "UNUSED_ANONYMOUS_PARAMETER", "USELESS_IS_CHECK", "SENSELESS_COMPARISON", "REDUNDANT_LABEL_WARNING", "VARIABLE_WITH_REDUNDANT_INITIALIZER", "FunctionName", "ObjectPropertyName", "LocalVariableName", "SpellCheckingInspection")\npackage ${pkg}\n\n`;
const w = (f, t) => fs.writeFileSync(path.join(out, f), bas + t + '\n'); w('Degiskenler.kt', V.join('\n')); let i = 0, p = [], sz = 0; const flush = () => { if (p.length) { w(`Kurallar${++i}.kt`, p.join('\n\n')); p = []; sz = 0; } }; for (const f of F) { p.push(f); sz += f.length; if (sz > 45000) flush(); } flush();
let j = 0; const parts = []; let cur = [], cs = 0; const fl2 = () => { if (cur.length) { parts.push(++j); w(`Veri${j}.kt`, `internal fun veri${j}() {\n${cur.join('\n')}\n}`); cur = []; cs = 0; } }; for (const c of I) { cur.push(c); cs += c.length; if (cs > 14000) fl2(); } fl2(); w('Baslat.kt', `/** Tabloları ve durumu HTML oyunundaki sırayla kurar. */\nfun kurallariKur() {\n${parts.map(q => `veri${q}()`).join('; ')}\n}`);
console.log('işlev', F.length, 'veri', I.length, 'atlanan', atla, 'dosya', i + j + 2);
if (process.env.EK) { fs.mkdirSync(process.env.EK_CIKTI, { recursive: true }); fs.writeFileSync(path.join(process.env.EK_CIKTI, 'Ek.kt'), bas + [...ekV, ...ekF, `fun ekKur() {\n${ekI.join('\n')}\n}`].join('\n\n') + '\n'); }
