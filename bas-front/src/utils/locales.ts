import { de, enUS, es, fr, it, ja, ko, ru, zhCN } from 'date-fns/locale';

import deBAS from './lang/de.json';
import enBAS from './lang/en.json';
import esBAS from './lang/es.json';
import frBAS from './lang/fr.json';
import itBAS from './lang/it.json';
import jaBAS from './lang/ja.json';
import koBAS from './lang/ko.json';
import ruBAS from './lang/ru.json';
import zhBAS from './lang/zh.json';

export type LanguageCode = 'de' | 'en' | 'es' | 'fr' | 'it' | 'ja' | 'ko' | 'ru' | 'zh';

// BAS Supported Local Language
export const basLocaleMap: Record<LanguageCode, Record<string, string>> = {
  de: deBAS,
  en: enBAS,
  es: esBAS,
  fr: frBAS,
  it: itBAS,
  ja: jaBAS,
  ko: koBAS,
  ru: ruBAS,
  zh: zhBAS,
};

// Date-fns locale map
export const dateFnsLocaleMap = {
  de,
  en: enUS,
  es,
  fr,
  it,
  ja,
  ko,
  ru,
  zh: zhCN,
};

// Moment locale map
export const momentMap: Record<LanguageCode, string> = {
  de: 'de-de',
  en: 'en-us',
  es: 'es-es',
  fr: 'fr-fr',
  it: 'it-it',
  ja: 'ja-jp',
  ko: 'ko-kr',
  ru: 'ru-ru',
  zh: 'zh-cn',
};
