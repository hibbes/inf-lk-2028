import base64, json, os, sys
src, tpl, out = sys.argv[1], sys.argv[2], sys.argv[3]
imgs = {}
for f in sorted(os.listdir(src)):
    if f.endswith('.png'):
        imgs[f[:-4]] = 'data:image/png;base64,' + base64.b64encode(open(os.path.join(src, f), 'rb').read()).decode()
html = open(tpl, encoding='utf-8').read().replace('/*IMG*/', json.dumps(imgs, indent=0))
open(out, 'w', encoding='utf-8').write(html)
print(len(imgs), 'Bilder,', len(html)//1024, 'KB')
