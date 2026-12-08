<script>
window.__errs = [];
window.addEventListener('error', e => { window.__errs.push(e.message); document.title = 'ERR ' + e.message; });
const key = code => window.dispatchEvent(new KeyboardEvent('keydown', {code, bubbles: true}));
const waitGame = f => { const t = setInterval(() => { if (window.__game) { clearInterval(t); f(window.__game); } }, 20); };
waitGame(g => {
  const sc = location.hash.slice(1) || 'title';
  const ticks = n => { for (let i = 0; i < n; i++) g.doOnTick(); };
  if (sc !== 'title') { key('Enter'); ticks(100); }
  if (sc === 'play') { key('ArrowUp'); ticks(4); }
  if (sc === 'boxes') { key('ArrowUp'); ticks(12); key('KeyH'); }
  if (sc === 'hit') { let i = 0; while (g.state === 1 && i++ < 4000) { if (!g.frog.isHopping()) key('ArrowUp'); g.doOnTick(); } ticks(6); }
  if (sc === 'level') { g.padFilled.fill(true); g.padFilled[4] = false; g.gos = [g.frog]; g.frog.place(g.constructor && 844, 64); key('ArrowUp'); ticks(60); }
  if (sc === 'over') { g.lives = 1; let i = 0; while (g.state !== 4 && i++ < 20000) { if (!g.frog.isHopping() && g.state === 1) key('ArrowUp'); g.doOnTick(); } ticks(10); }
  if (sc === 'pause') { key('KeyP'); }
  // Dauerlauf auf Fehler: 30000 Schritte mit Zufallstasten
  if (sc === 'soak') { const k = ['ArrowUp','ArrowUp','ArrowLeft','ArrowRight','ArrowDown','Enter']; for (let i = 0; i < 30000; i++) { if (i % 7 === 0) key(k[i % 6]); g.doOnTick(); if (i % 500 === 0) g.paint(); } }
  document.title = 'OK ' + sc + ' state=' + g.state + ' score=' + g.score + ' lives=' + g.lives + ' level=' + g.level + ' errs=' + window.__errs.length;
});
</script>
