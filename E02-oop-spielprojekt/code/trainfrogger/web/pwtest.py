import sys, subprocess, time
from playwright.sync_api import sync_playwright
ROOT = sys.argv[1]; OUT = sys.argv[2]
srv = subprocess.Popen([sys.executable, '-m', 'http.server', '8765', '-d', ROOT, '-b', '127.0.0.1'], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
time.sleep(1)
URL = 'http://127.0.0.1:8765/index.html'
NO_FS = "delete Element.prototype.requestFullscreen; delete Element.prototype.webkitRequestFullscreen; delete Element.prototype.webkitRequestFullScreen;"
def run(browser, name, vp, no_fs):
    ctx = browser.new_context(viewport=vp, device_scale_factor=2, is_mobile=True, has_touch=True)
    if no_fs: ctx.add_init_script(NO_FS)
    page = ctx.new_page(); errs = []
    page.on('pageerror', lambda e: errs.append(str(e)))
    page.on('console', lambda m: m.type == 'error' and errs.append(m.text))
    page.goto(URL); page.wait_for_function('window.__game')
    info = page.evaluate("({req: !!(Element.prototype.requestFullscreen||Element.prototype.webkitRequestFullscreen), coarse: matchMedia('(pointer:coarse)').matches})")
    page.tap('#bFull'); page.wait_for_timeout(600)
    page.tap('#c'); page.wait_for_timeout(300)
    page.tap('#pad .u'); page.wait_for_timeout(250); page.tap('#pad .u'); page.wait_for_timeout(400)
    st = page.evaluate("({full: document.querySelector('.cab').classList.contains('full'), fsEl: !!(document.fullscreenElement||document.webkitFullscreenElement), btn: document.getElementById('bFull').textContent, state: __game.state, row: __game.frog.y, scrollY: scrollY, canvas: (r => [Math.round(r.x), Math.round(r.y), Math.round(r.width), Math.round(r.height)])(document.getElementById('c').getBoundingClientRect()), pad: (r => [Math.round(r.x), Math.round(r.y), Math.round(r.width), Math.round(r.height)])(document.getElementById('pad').getBoundingClientRect()), vis: [...document.querySelectorAll('.bar button')].filter(b => b.offsetParent).map(b => b.textContent)})")
    page.screenshot(path=f'{OUT}/{name}.png')
    page.tap('#bFull'); page.wait_for_timeout(500)
    st2 = page.evaluate("({full: document.querySelector('.cab').classList.contains('full'), btn: document.getElementById('bFull').textContent, fsEl: !!(document.fullscreenElement||document.webkitFullscreenElement)})")
    print(name, info, st, '| danach', st2, '| Fehler', [e for e in errs if 'manifest' not in e.lower()][:3]); ctx.close()
with sync_playwright() as p:
    wk = p.webkit.launch()
    run(wk, 'wk-iphone-hoch', {'width': 390, 'height': 664}, True)
    run(wk, 'wk-iphone-quer', {'width': 844, 'height': 340}, True)
    run(wk, 'wk-ipad-quer', {'width': 1180, 'height': 760}, False)
    wk.close()
    ch = p.chromium.launch(executable_path='/usr/bin/google-chrome-stable')
    run(ch, 'ch-android-quer', {'width': 800, 'height': 360}, False)
    run(ch, 'ch-android-hoch', {'width': 360, 'height': 740}, False)
    ch.close()
srv.terminate()
