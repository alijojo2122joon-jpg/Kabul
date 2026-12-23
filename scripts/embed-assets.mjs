import {readFile,writeFile} from 'node:fs/promises';
let source=await readFile('worker/index.js','utf8');
for(const [name,file] of Object.entries({TITLE_FONT:'title.ttf',BODY_FONT:'body.ttf',CITIZEN_192:'citizen-192.png',CITIZEN_512:'citizen-512.png',ADMIN_192:'admin-192.png',ADMIN_512:'admin-512.png'})){source=source.replace('__'+name+'__',Buffer.from(await readFile('assets/'+file)).toString('base64'));}
await writeFile('dist/server/index.js',source);
