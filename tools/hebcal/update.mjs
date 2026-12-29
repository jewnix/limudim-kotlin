// Writes the library's tables, and the answers its tests compare with, from the version of Hebcal in package.json.
import {mkdirSync, writeFileSync} from 'node:fs';
import {HDate} from '@hebcal/hdate';
import amudim from '@hebcal/learning/amudim.json';
import mishnayot from '@hebcal/learning/mishnayot.json';
import mishnehTorah from '@hebcal/learning/mishnehTorah.json';
import poAshkenazi from '@hebcal/learning/ashkenazi.po';
import poHe from '@hebcal/learning/he.po';
import {dirshuAmudYomiStart} from '@hebcal/learning/dirshuAmudYomiBase';
import {DirshuAmudYomiEvent} from '@hebcal/learning/DirshuAmudYomiEvent';
import {MishnaYomiIndex, mishnaYomiStart} from '@hebcal/learning/mishnaYomiBase';
import {MishnaYomiEvent} from '@hebcal/learning/MishnaYomiEvent';
import {dailyRambam1, rambam1Start} from '@hebcal/learning/rambam1Base';
import {DailyRambamEvent} from '@hebcal/learning/DailyRambamEvent';
import {dailyRambam3} from '@hebcal/learning/rambam3Base';
import {DailyRambam3Event} from '@hebcal/learning/DailyRambam3Event';

const root = new URL('../../', import.meta.url);

const map = (name, type, entries) => `
internal val ${name}: Map<String, ${type}> = mapOf(
${entries.map(([key, value]) => `    "${key}" to ${value},\n`).join('')})
`;

const names = [...new Set([amudim, mishnayot, mishnehTorah].flatMap(Object.keys))];
const translations = po =>
  names.filter(name => po.contexts[''][name]).map(name => [name, `"${po.contexts[''][name][0]}"`]);

writeFileSync(
  new URL('src/commonMain/kotlin/io/github/jewnix/limudim/HebcalTables.kt', root),
  `// Written by tools/hebcal/update.mjs from @hebcal/learning. Do not edit.
package io.github.jewnix.limudim
${map('shas', 'Int', Object.entries(amudim))}${map(
    'mishnayot',
    'List<Int>',
    Object.entries(mishnayot).map(([name, perakim]) => [name, `listOf(${perakim.join(', ')})`])
  )}${map('mishnehTorah', 'Int', Object.entries(mishnehTorah))}${map(
    'poAshkenazi',
    'String',
    translations(poAshkenazi)
  )}${map('poHe', 'String', translations(poHe))}`
);

const isoDate = hd => hd.greg().toISOString().slice(0, 10);

/** Every day of the first cycle and ten days of the next, then the first of every month until 2100. */
function writeAnswers(file, start, cycleLength, makeEvent) {
  const answers = [];
  for (let day = start; ; day++) {
    const hd = new HDate(day);
    const date = isoDate(hd);
    if (date >= '2100') break;
    if (day >= start + cycleLength + 10 && !date.endsWith('-01')) continue;
    const event = makeEvent(hd);
    const texts = ['en', 'ashkenazi', 'he-x-NoNikud'].flatMap(it => [event.render(it), event.renderBrief(it)]);
    answers.push([date, ...texts].join('\t'));
  }
  const folder = new URL('src/jvmTest/resources/hebcal/', root);
  mkdirSync(folder, {recursive: true});
  writeFileSync(new URL(file, folder), answers.join('\n') + '\n');
}

const mishnaYomi = new MishnaYomiIndex();
writeAnswers('dirshuAmudYomi.tsv', dirshuAmudYomiStart, 5406, hd => new DirshuAmudYomiEvent(hd));
writeAnswers('mishnaYomi.tsv', mishnaYomiStart, 2096, hd => new MishnaYomiEvent(hd, mishnaYomi.lookup(hd)));
writeAnswers('rambam1.tsv', rambam1Start, 1017, hd => new DailyRambamEvent(hd, dailyRambam1(hd)));
writeAnswers('rambam3.tsv', rambam1Start, 339, hd => new DailyRambam3Event(hd, dailyRambam3(hd)));
