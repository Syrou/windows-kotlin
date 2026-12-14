@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.globalization

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1248)

const val LANG_SYSTEM_DEFAULT: Int = 2048

const val LANG_USER_DEFAULT: Int = 1024

const val LOCALE_SYSTEM_DEFAULT: UInt = 0x800u

const val LOCALE_USER_DEFAULT: UInt = 0x400u

const val LOCALE_CUSTOM_DEFAULT: UInt = 0xc00u

const val LOCALE_CUSTOM_UNSPECIFIED: UInt = 0x1000u

const val LOCALE_CUSTOM_UI_DEFAULT: UInt = 0x1400u

const val LOCALE_NEUTRAL: UInt = 0x0u

const val LOCALE_INVARIANT: UInt = 0x7fu

const val ALL_SERVICE_TYPES: UInt = 0x0u

const val HIGHLEVEL_SERVICE_TYPES: UInt = 0x1u

const val LOWLEVEL_SERVICE_TYPES: UInt = 0x2u

const val ALL_SERVICES: UInt = 0x0u

const val ONLINE_SERVICES: UInt = 0x1u

const val OFFLINE_SERVICES: UInt = 0x2u

const val MAX_LEADBYTES: UInt = 0xcu

const val MAX_DEFAULTCHAR: UInt = 0x2u

const val HIGH_SURROGATE_START: UInt = 0xd800u

const val HIGH_SURROGATE_END: UInt = 0xdbffu

const val LOW_SURROGATE_START: UInt = 0xdc00u

const val LOW_SURROGATE_END: UInt = 0xdfffu

const val WC_COMPOSITECHECK: UInt = 0x200u

const val WC_DISCARDNS: UInt = 0x10u

const val WC_SEPCHARS: UInt = 0x20u

const val WC_DEFAULTCHAR: UInt = 0x40u

const val WC_ERR_INVALID_CHARS: UInt = 0x80u

const val WC_NO_BEST_FIT_CHARS: UInt = 0x400u

const val CT_CTYPE1: UInt = 0x1u

const val CT_CTYPE2: UInt = 0x2u

const val CT_CTYPE3: UInt = 0x4u

const val C1_UPPER: UInt = 0x1u

const val C1_LOWER: UInt = 0x2u

const val C1_DIGIT: UInt = 0x4u

const val C1_SPACE: UInt = 0x8u

const val C1_PUNCT: UInt = 0x10u

const val C1_CNTRL: UInt = 0x20u

const val C1_BLANK: UInt = 0x40u

const val C1_XDIGIT: UInt = 0x80u

const val C1_ALPHA: UInt = 0x100u

const val C1_DEFINED: UInt = 0x200u

const val C2_LEFTTORIGHT: UInt = 0x1u

const val C2_RIGHTTOLEFT: UInt = 0x2u

const val C2_EUROPENUMBER: UInt = 0x3u

const val C2_EUROPESEPARATOR: UInt = 0x4u

const val C2_EUROPETERMINATOR: UInt = 0x5u

const val C2_ARABICNUMBER: UInt = 0x6u

const val C2_COMMONSEPARATOR: UInt = 0x7u

const val C2_BLOCKSEPARATOR: UInt = 0x8u

const val C2_SEGMENTSEPARATOR: UInt = 0x9u

const val C2_WHITESPACE: UInt = 0xau

const val C2_OTHERNEUTRAL: UInt = 0xbu

const val C2_NOTAPPLICABLE: UInt = 0x0u

const val C3_NONSPACING: UInt = 0x1u

const val C3_DIACRITIC: UInt = 0x2u

const val C3_VOWELMARK: UInt = 0x4u

const val C3_SYMBOL: UInt = 0x8u

const val C3_KATAKANA: UInt = 0x10u

const val C3_HIRAGANA: UInt = 0x20u

const val C3_HALFWIDTH: UInt = 0x40u

const val C3_FULLWIDTH: UInt = 0x80u

const val C3_IDEOGRAPH: UInt = 0x100u

const val C3_KASHIDA: UInt = 0x200u

const val C3_LEXICAL: UInt = 0x400u

const val C3_HIGHSURROGATE: UInt = 0x800u

const val C3_LOWSURROGATE: UInt = 0x1000u

const val C3_ALPHA: UInt = 0x8000u

const val C3_NOTAPPLICABLE: UInt = 0x0u

const val LCMAP_LOWERCASE: UInt = 0x100u

const val LCMAP_UPPERCASE: UInt = 0x200u

const val LCMAP_TITLECASE: UInt = 0x300u

const val LCMAP_SORTKEY: UInt = 0x400u

const val LCMAP_BYTEREV: UInt = 0x800u

const val LCMAP_HIRAGANA: UInt = 0x100000u

const val LCMAP_KATAKANA: UInt = 0x200000u

const val LCMAP_HALFWIDTH: UInt = 0x400000u

const val LCMAP_FULLWIDTH: UInt = 0x800000u

const val LCMAP_LINGUISTIC_CASING: UInt = 0x1000000u

const val LCMAP_SIMPLIFIED_CHINESE: UInt = 0x2000000u

const val LCMAP_TRADITIONAL_CHINESE: UInt = 0x4000000u

const val LCMAP_SORTHANDLE: UInt = 0x20000000u

const val LCMAP_HASH: UInt = 0x40000u

const val FIND_STARTSWITH: UInt = 0x100000u

const val FIND_ENDSWITH: UInt = 0x200000u

const val FIND_FROMSTART: UInt = 0x400000u

const val FIND_FROMEND: UInt = 0x800000u

const val LCID_ALTERNATE_SORTS: UInt = 0x4u

const val LOCALE_ALL: UInt = 0x0u

const val LOCALE_WINDOWS: UInt = 0x1u

const val LOCALE_SUPPLEMENTAL: UInt = 0x2u

const val LOCALE_ALTERNATE_SORTS: UInt = 0x4u

const val LOCALE_REPLACEMENT: UInt = 0x8u

const val LOCALE_NEUTRALDATA: UInt = 0x10u

const val LOCALE_SPECIFICDATA: UInt = 0x20u

const val CP_ACP: UInt = 0x0u

const val CP_OEMCP: UInt = 0x1u

const val CP_MACCP: UInt = 0x2u

const val CP_THREAD_ACP: UInt = 0x3u

const val CP_SYMBOL: UInt = 0x2au

const val CP_UTF7: UInt = 0xfde8u

const val CP_UTF8: UInt = 0xfde9u

const val CTRY_DEFAULT: UInt = 0x0u

const val CTRY_ALBANIA: UInt = 0x163u

const val CTRY_ALGERIA: UInt = 0xd5u

const val CTRY_ARGENTINA: UInt = 0x36u

const val CTRY_ARMENIA: UInt = 0x176u

const val CTRY_AUSTRALIA: UInt = 0x3du

const val CTRY_AUSTRIA: UInt = 0x2bu

const val CTRY_AZERBAIJAN: UInt = 0x3e2u

const val CTRY_BAHRAIN: UInt = 0x3cdu

const val CTRY_BELARUS: UInt = 0x177u

const val CTRY_BELGIUM: UInt = 0x20u

const val CTRY_BELIZE: UInt = 0x1f5u

const val CTRY_BOLIVIA: UInt = 0x24fu

const val CTRY_BRAZIL: UInt = 0x37u

const val CTRY_BRUNEI_DARUSSALAM: UInt = 0x2a1u

const val CTRY_BULGARIA: UInt = 0x167u

const val CTRY_CANADA: UInt = 0x2u

const val CTRY_CARIBBEAN: UInt = 0x1u

const val CTRY_CHILE: UInt = 0x38u

const val CTRY_COLOMBIA: UInt = 0x39u

const val CTRY_COSTA_RICA: UInt = 0x1fau

const val CTRY_CROATIA: UInt = 0x181u

const val CTRY_CZECH: UInt = 0x1a4u

const val CTRY_DENMARK: UInt = 0x2du

const val CTRY_DOMINICAN_REPUBLIC: UInt = 0x1u

const val CTRY_ECUADOR: UInt = 0x251u

const val CTRY_EGYPT: UInt = 0x14u

const val CTRY_EL_SALVADOR: UInt = 0x1f7u

const val CTRY_ESTONIA: UInt = 0x174u

const val CTRY_FAEROE_ISLANDS: UInt = 0x12au

const val CTRY_FINLAND: UInt = 0x166u

const val CTRY_FRANCE: UInt = 0x21u

const val CTRY_GEORGIA: UInt = 0x3e3u

const val CTRY_GERMANY: UInt = 0x31u

const val CTRY_GREECE: UInt = 0x1eu

const val CTRY_GUATEMALA: UInt = 0x1f6u

const val CTRY_HONDURAS: UInt = 0x1f8u

const val CTRY_HONG_KONG: UInt = 0x354u

const val CTRY_HUNGARY: UInt = 0x24u

const val CTRY_ICELAND: UInt = 0x162u

const val CTRY_INDIA: UInt = 0x5bu

const val CTRY_INDONESIA: UInt = 0x3eu

const val CTRY_IRAN: UInt = 0x3d5u

const val CTRY_IRAQ: UInt = 0x3c4u

const val CTRY_IRELAND: UInt = 0x161u

const val CTRY_ISRAEL: UInt = 0x3ccu

const val CTRY_ITALY: UInt = 0x27u

const val CTRY_JAMAICA: UInt = 0x1u

const val CTRY_JAPAN: UInt = 0x51u

const val CTRY_JORDAN: UInt = 0x3c2u

const val CTRY_KAZAKSTAN: UInt = 0x7u

const val CTRY_KENYA: UInt = 0xfeu

const val CTRY_KUWAIT: UInt = 0x3c5u

const val CTRY_KYRGYZSTAN: UInt = 0x3e4u

const val CTRY_LATVIA: UInt = 0x173u

const val CTRY_LEBANON: UInt = 0x3c1u

const val CTRY_LIBYA: UInt = 0xdau

const val CTRY_LIECHTENSTEIN: UInt = 0x29u

const val CTRY_LITHUANIA: UInt = 0x172u

const val CTRY_LUXEMBOURG: UInt = 0x160u

const val CTRY_MACAU: UInt = 0x355u

const val CTRY_MACEDONIA: UInt = 0x185u

const val CTRY_MALAYSIA: UInt = 0x3cu

const val CTRY_MALDIVES: UInt = 0x3c0u

const val CTRY_MEXICO: UInt = 0x34u

const val CTRY_MONACO: UInt = 0x21u

const val CTRY_MONGOLIA: UInt = 0x3d0u

const val CTRY_MOROCCO: UInt = 0xd4u

const val CTRY_NETHERLANDS: UInt = 0x1fu

const val CTRY_NEW_ZEALAND: UInt = 0x40u

const val CTRY_NICARAGUA: UInt = 0x1f9u

const val CTRY_NORWAY: UInt = 0x2fu

const val CTRY_OMAN: UInt = 0x3c8u

const val CTRY_PAKISTAN: UInt = 0x5cu

const val CTRY_PANAMA: UInt = 0x1fbu

const val CTRY_PARAGUAY: UInt = 0x253u

const val CTRY_PERU: UInt = 0x33u

const val CTRY_PHILIPPINES: UInt = 0x3fu

const val CTRY_POLAND: UInt = 0x30u

const val CTRY_PORTUGAL: UInt = 0x15fu

const val CTRY_PRCHINA: UInt = 0x56u

const val CTRY_PUERTO_RICO: UInt = 0x1u

const val CTRY_QATAR: UInt = 0x3ceu

const val CTRY_ROMANIA: UInt = 0x28u

const val CTRY_RUSSIA: UInt = 0x7u

const val CTRY_SAUDI_ARABIA: UInt = 0x3c6u

const val CTRY_SERBIA: UInt = 0x17du

const val CTRY_SINGAPORE: UInt = 0x41u

const val CTRY_SLOVAK: UInt = 0x1a5u

const val CTRY_SLOVENIA: UInt = 0x182u

const val CTRY_SOUTH_AFRICA: UInt = 0x1bu

const val CTRY_SOUTH_KOREA: UInt = 0x52u

const val CTRY_SPAIN: UInt = 0x22u

const val CTRY_SWEDEN: UInt = 0x2eu

const val CTRY_SWITZERLAND: UInt = 0x29u

const val CTRY_SYRIA: UInt = 0x3c3u

const val CTRY_TAIWAN: UInt = 0x376u

const val CTRY_TATARSTAN: UInt = 0x7u

const val CTRY_THAILAND: UInt = 0x42u

const val CTRY_TRINIDAD_Y_TOBAGO: UInt = 0x1u

const val CTRY_TUNISIA: UInt = 0xd8u

const val CTRY_TURKEY: UInt = 0x5au

const val CTRY_UAE: UInt = 0x3cbu

const val CTRY_UKRAINE: UInt = 0x17cu

const val CTRY_UNITED_KINGDOM: UInt = 0x2cu

const val CTRY_UNITED_STATES: UInt = 0x1u

const val CTRY_URUGUAY: UInt = 0x256u

const val CTRY_UZBEKISTAN: UInt = 0x7u

const val CTRY_VENEZUELA: UInt = 0x3au

const val CTRY_VIET_NAM: UInt = 0x54u

const val CTRY_YEMEN: UInt = 0x3c7u

const val CTRY_ZIMBABWE: UInt = 0x107u

const val LOCALE_NOUSEROVERRIDE: UInt = 0x80000000u

const val LOCALE_USE_CP_ACP: UInt = 0x40000000u

const val LOCALE_RETURN_NUMBER: UInt = 0x20000000u

const val LOCALE_RETURN_GENITIVE_NAMES: UInt = 0x10000000u

const val LOCALE_ALLOW_NEUTRAL_NAMES: UInt = 0x8000000u

const val LOCALE_SLOCALIZEDDISPLAYNAME: UInt = 0x2u

const val LOCALE_SENGLISHDISPLAYNAME: UInt = 0x72u

const val LOCALE_SNATIVEDISPLAYNAME: UInt = 0x73u

const val LOCALE_SLOCALIZEDLANGUAGENAME: UInt = 0x6fu

const val LOCALE_SENGLISHLANGUAGENAME: UInt = 0x1001u

const val LOCALE_SNATIVELANGUAGENAME: UInt = 0x4u

const val LOCALE_SLOCALIZEDCOUNTRYNAME: UInt = 0x6u

const val LOCALE_SENGLISHCOUNTRYNAME: UInt = 0x1002u

const val LOCALE_SNATIVECOUNTRYNAME: UInt = 0x8u

const val LOCALE_IDIALINGCODE: UInt = 0x5u

const val LOCALE_SLIST: UInt = 0xcu

const val LOCALE_IMEASURE: UInt = 0xdu

const val LOCALE_SDECIMAL: UInt = 0xeu

const val LOCALE_STHOUSAND: UInt = 0xfu

const val LOCALE_SGROUPING: UInt = 0x10u

const val LOCALE_IDIGITS: UInt = 0x11u

const val LOCALE_ILZERO: UInt = 0x12u

const val LOCALE_INEGNUMBER: UInt = 0x1010u

const val LOCALE_SNATIVEDIGITS: UInt = 0x13u

const val LOCALE_SCURRENCY: UInt = 0x14u

const val LOCALE_SINTLSYMBOL: UInt = 0x15u

const val LOCALE_SMONDECIMALSEP: UInt = 0x16u

const val LOCALE_SMONTHOUSANDSEP: UInt = 0x17u

const val LOCALE_SMONGROUPING: UInt = 0x18u

const val LOCALE_ICURRDIGITS: UInt = 0x19u

const val LOCALE_ICURRENCY: UInt = 0x1bu

const val LOCALE_INEGCURR: UInt = 0x1cu

const val LOCALE_SSHORTDATE: UInt = 0x1fu

const val LOCALE_SLONGDATE: UInt = 0x20u

const val LOCALE_STIMEFORMAT: UInt = 0x1003u

const val LOCALE_SAM: UInt = 0x28u

const val LOCALE_SPM: UInt = 0x29u

const val LOCALE_ICALENDARTYPE: UInt = 0x1009u

const val LOCALE_IOPTIONALCALENDAR: UInt = 0x100bu

const val LOCALE_IFIRSTDAYOFWEEK: UInt = 0x100cu

const val LOCALE_IFIRSTWEEKOFYEAR: UInt = 0x100du

const val LOCALE_SDAYNAME1: UInt = 0x2au

const val LOCALE_SDAYNAME2: UInt = 0x2bu

const val LOCALE_SDAYNAME3: UInt = 0x2cu

const val LOCALE_SDAYNAME4: UInt = 0x2du

const val LOCALE_SDAYNAME5: UInt = 0x2eu

const val LOCALE_SDAYNAME6: UInt = 0x2fu

const val LOCALE_SDAYNAME7: UInt = 0x30u

const val LOCALE_SABBREVDAYNAME1: UInt = 0x31u

const val LOCALE_SABBREVDAYNAME2: UInt = 0x32u

const val LOCALE_SABBREVDAYNAME3: UInt = 0x33u

const val LOCALE_SABBREVDAYNAME4: UInt = 0x34u

const val LOCALE_SABBREVDAYNAME5: UInt = 0x35u

const val LOCALE_SABBREVDAYNAME6: UInt = 0x36u

const val LOCALE_SABBREVDAYNAME7: UInt = 0x37u

const val LOCALE_SMONTHNAME1: UInt = 0x38u

const val LOCALE_SMONTHNAME2: UInt = 0x39u

const val LOCALE_SMONTHNAME3: UInt = 0x3au

const val LOCALE_SMONTHNAME4: UInt = 0x3bu

const val LOCALE_SMONTHNAME5: UInt = 0x3cu

const val LOCALE_SMONTHNAME6: UInt = 0x3du

const val LOCALE_SMONTHNAME7: UInt = 0x3eu

const val LOCALE_SMONTHNAME8: UInt = 0x3fu

const val LOCALE_SMONTHNAME9: UInt = 0x40u

const val LOCALE_SMONTHNAME10: UInt = 0x41u

const val LOCALE_SMONTHNAME11: UInt = 0x42u

const val LOCALE_SMONTHNAME12: UInt = 0x43u

const val LOCALE_SMONTHNAME13: UInt = 0x100eu

const val LOCALE_SABBREVMONTHNAME1: UInt = 0x44u

const val LOCALE_SABBREVMONTHNAME2: UInt = 0x45u

const val LOCALE_SABBREVMONTHNAME3: UInt = 0x46u

const val LOCALE_SABBREVMONTHNAME4: UInt = 0x47u

const val LOCALE_SABBREVMONTHNAME5: UInt = 0x48u

const val LOCALE_SABBREVMONTHNAME6: UInt = 0x49u

const val LOCALE_SABBREVMONTHNAME7: UInt = 0x4au

const val LOCALE_SABBREVMONTHNAME8: UInt = 0x4bu

const val LOCALE_SABBREVMONTHNAME9: UInt = 0x4cu

const val LOCALE_SABBREVMONTHNAME10: UInt = 0x4du

const val LOCALE_SABBREVMONTHNAME11: UInt = 0x4eu

const val LOCALE_SABBREVMONTHNAME12: UInt = 0x4fu

const val LOCALE_SABBREVMONTHNAME13: UInt = 0x100fu

const val LOCALE_SPOSITIVESIGN: UInt = 0x50u

const val LOCALE_SNEGATIVESIGN: UInt = 0x51u

const val LOCALE_IPOSSIGNPOSN: UInt = 0x52u

const val LOCALE_INEGSIGNPOSN: UInt = 0x53u

const val LOCALE_IPOSSYMPRECEDES: UInt = 0x54u

const val LOCALE_IPOSSEPBYSPACE: UInt = 0x55u

const val LOCALE_INEGSYMPRECEDES: UInt = 0x56u

const val LOCALE_INEGSEPBYSPACE: UInt = 0x57u

const val LOCALE_FONTSIGNATURE: UInt = 0x58u

const val LOCALE_SISO639LANGNAME: UInt = 0x59u

const val LOCALE_SISO3166CTRYNAME: UInt = 0x5au

const val LOCALE_IPAPERSIZE: UInt = 0x100au

const val LOCALE_SENGCURRNAME: UInt = 0x1007u

const val LOCALE_SNATIVECURRNAME: UInt = 0x1008u

const val LOCALE_SYEARMONTH: UInt = 0x1006u

const val LOCALE_SSORTNAME: UInt = 0x1013u

const val LOCALE_IDIGITSUBSTITUTION: UInt = 0x1014u

const val LOCALE_SNAME: UInt = 0x5cu

const val LOCALE_SDURATION: UInt = 0x5du

const val LOCALE_SSHORTESTDAYNAME1: UInt = 0x60u

const val LOCALE_SSHORTESTDAYNAME2: UInt = 0x61u

const val LOCALE_SSHORTESTDAYNAME3: UInt = 0x62u

const val LOCALE_SSHORTESTDAYNAME4: UInt = 0x63u

const val LOCALE_SSHORTESTDAYNAME5: UInt = 0x64u

const val LOCALE_SSHORTESTDAYNAME6: UInt = 0x65u

const val LOCALE_SSHORTESTDAYNAME7: UInt = 0x66u

const val LOCALE_SISO639LANGNAME2: UInt = 0x67u

const val LOCALE_SISO3166CTRYNAME2: UInt = 0x68u

const val LOCALE_SNAN: UInt = 0x69u

const val LOCALE_SPOSINFINITY: UInt = 0x6au

const val LOCALE_SNEGINFINITY: UInt = 0x6bu

const val LOCALE_SSCRIPTS: UInt = 0x6cu

const val LOCALE_SPARENT: UInt = 0x6du

const val LOCALE_SCONSOLEFALLBACKNAME: UInt = 0x6eu

const val LOCALE_IREADINGLAYOUT: UInt = 0x70u

const val LOCALE_INEUTRAL: UInt = 0x71u

const val LOCALE_INEGATIVEPERCENT: UInt = 0x74u

const val LOCALE_IPOSITIVEPERCENT: UInt = 0x75u

const val LOCALE_SPERCENT: UInt = 0x76u

const val LOCALE_SPERMILLE: UInt = 0x77u

const val LOCALE_SMONTHDAY: UInt = 0x78u

const val LOCALE_SSHORTTIME: UInt = 0x79u

const val LOCALE_SOPENTYPELANGUAGETAG: UInt = 0x7au

const val LOCALE_SSORTLOCALE: UInt = 0x7bu

const val LOCALE_SRELATIVELONGDATE: UInt = 0x7cu

const val LOCALE_ICONSTRUCTEDLOCALE: UInt = 0x7du

const val LOCALE_SSHORTESTAM: UInt = 0x7eu

const val LOCALE_SSHORTESTPM: UInt = 0x7fu

const val LOCALE_IUSEUTF8LEGACYACP: UInt = 0x666u

const val LOCALE_IUSEUTF8LEGACYOEMCP: UInt = 0x999u

const val LOCALE_IDEFAULTCODEPAGE: UInt = 0xbu

const val LOCALE_IDEFAULTANSICODEPAGE: UInt = 0x1004u

const val LOCALE_IDEFAULTMACCODEPAGE: UInt = 0x1011u

const val LOCALE_IDEFAULTEBCDICCODEPAGE: UInt = 0x1012u

const val LOCALE_ILANGUAGE: UInt = 0x1u

const val LOCALE_SABBREVLANGNAME: UInt = 0x3u

const val LOCALE_SABBREVCTRYNAME: UInt = 0x7u

const val LOCALE_IGEOID: UInt = 0x5bu

const val LOCALE_IDEFAULTLANGUAGE: UInt = 0x9u

const val LOCALE_IDEFAULTCOUNTRY: UInt = 0xau

const val LOCALE_IINTLCURRDIGITS: UInt = 0x1au

const val LOCALE_SDATE: UInt = 0x1du

const val LOCALE_STIME: UInt = 0x1eu

const val LOCALE_IDATE: UInt = 0x21u

const val LOCALE_ILDATE: UInt = 0x22u

const val LOCALE_ITIME: UInt = 0x23u

const val LOCALE_ITIMEMARKPOSN: UInt = 0x1005u

const val LOCALE_ICENTURY: UInt = 0x24u

const val LOCALE_ITLZERO: UInt = 0x25u

const val LOCALE_IDAYLZERO: UInt = 0x26u

const val LOCALE_IMONLZERO: UInt = 0x27u

const val LOCALE_SKEYBOARDSTOINSTALL: UInt = 0x5eu

const val LOCALE_SLANGUAGE: UInt = 0x2u

const val LOCALE_SLANGDISPLAYNAME: UInt = 0x6fu

const val LOCALE_SENGLANGUAGE: UInt = 0x1001u

const val LOCALE_SNATIVELANGNAME: UInt = 0x4u

const val LOCALE_SCOUNTRY: UInt = 0x6u

const val LOCALE_SENGCOUNTRY: UInt = 0x1002u

const val LOCALE_SNATIVECTRYNAME: UInt = 0x8u

const val LOCALE_ICOUNTRY: UInt = 0x5u

const val LOCALE_S1159: UInt = 0x28u

const val LOCALE_S2359: UInt = 0x29u

const val CAL_NOUSEROVERRIDE: UInt = 0x80000000u

const val CAL_USE_CP_ACP: UInt = 0x40000000u

const val CAL_RETURN_NUMBER: UInt = 0x20000000u

const val CAL_RETURN_GENITIVE_NAMES: UInt = 0x10000000u

const val CAL_ICALINTVALUE: UInt = 0x1u

const val CAL_SCALNAME: UInt = 0x2u

const val CAL_IYEAROFFSETRANGE: UInt = 0x3u

const val CAL_SERASTRING: UInt = 0x4u

const val CAL_SSHORTDATE: UInt = 0x5u

const val CAL_SLONGDATE: UInt = 0x6u

const val CAL_SDAYNAME1: UInt = 0x7u

const val CAL_SDAYNAME2: UInt = 0x8u

const val CAL_SDAYNAME3: UInt = 0x9u

const val CAL_SDAYNAME4: UInt = 0xau

const val CAL_SDAYNAME5: UInt = 0xbu

const val CAL_SDAYNAME6: UInt = 0xcu

const val CAL_SDAYNAME7: UInt = 0xdu

const val CAL_SABBREVDAYNAME1: UInt = 0xeu

const val CAL_SABBREVDAYNAME2: UInt = 0xfu

const val CAL_SABBREVDAYNAME3: UInt = 0x10u

const val CAL_SABBREVDAYNAME4: UInt = 0x11u

const val CAL_SABBREVDAYNAME5: UInt = 0x12u

const val CAL_SABBREVDAYNAME6: UInt = 0x13u

const val CAL_SABBREVDAYNAME7: UInt = 0x14u

const val CAL_SMONTHNAME1: UInt = 0x15u

const val CAL_SMONTHNAME2: UInt = 0x16u

const val CAL_SMONTHNAME3: UInt = 0x17u

const val CAL_SMONTHNAME4: UInt = 0x18u

const val CAL_SMONTHNAME5: UInt = 0x19u

const val CAL_SMONTHNAME6: UInt = 0x1au

const val CAL_SMONTHNAME7: UInt = 0x1bu

const val CAL_SMONTHNAME8: UInt = 0x1cu

const val CAL_SMONTHNAME9: UInt = 0x1du

const val CAL_SMONTHNAME10: UInt = 0x1eu

const val CAL_SMONTHNAME11: UInt = 0x1fu

const val CAL_SMONTHNAME12: UInt = 0x20u

const val CAL_SMONTHNAME13: UInt = 0x21u

const val CAL_SABBREVMONTHNAME1: UInt = 0x22u

const val CAL_SABBREVMONTHNAME2: UInt = 0x23u

const val CAL_SABBREVMONTHNAME3: UInt = 0x24u

const val CAL_SABBREVMONTHNAME4: UInt = 0x25u

const val CAL_SABBREVMONTHNAME5: UInt = 0x26u

const val CAL_SABBREVMONTHNAME6: UInt = 0x27u

const val CAL_SABBREVMONTHNAME7: UInt = 0x28u

const val CAL_SABBREVMONTHNAME8: UInt = 0x29u

const val CAL_SABBREVMONTHNAME9: UInt = 0x2au

const val CAL_SABBREVMONTHNAME10: UInt = 0x2bu

const val CAL_SABBREVMONTHNAME11: UInt = 0x2cu

const val CAL_SABBREVMONTHNAME12: UInt = 0x2du

const val CAL_SABBREVMONTHNAME13: UInt = 0x2eu

const val CAL_SYEARMONTH: UInt = 0x2fu

const val CAL_ITWODIGITYEARMAX: UInt = 0x30u

const val CAL_SSHORTESTDAYNAME1: UInt = 0x31u

const val CAL_SSHORTESTDAYNAME2: UInt = 0x32u

const val CAL_SSHORTESTDAYNAME3: UInt = 0x33u

const val CAL_SSHORTESTDAYNAME4: UInt = 0x34u

const val CAL_SSHORTESTDAYNAME5: UInt = 0x35u

const val CAL_SSHORTESTDAYNAME6: UInt = 0x36u

const val CAL_SSHORTESTDAYNAME7: UInt = 0x37u

const val CAL_SMONTHDAY: UInt = 0x38u

const val CAL_SABBREVERASTRING: UInt = 0x39u

const val CAL_SRELATIVELONGDATE: UInt = 0x3au

const val CAL_SENGLISHERANAME: UInt = 0x3bu

const val CAL_SENGLISHABBREVERANAME: UInt = 0x3cu

const val CAL_SJAPANESEERAFIRSTYEAR: UInt = 0x3du

const val ENUM_ALL_CALENDARS: UInt = 0xffffffffu

const val CAL_GREGORIAN: UInt = 0x1u

const val CAL_GREGORIAN_US: UInt = 0x2u

const val CAL_JAPAN: UInt = 0x3u

const val CAL_TAIWAN: UInt = 0x4u

const val CAL_KOREA: UInt = 0x5u

const val CAL_HIJRI: UInt = 0x6u

const val CAL_THAI: UInt = 0x7u

const val CAL_HEBREW: UInt = 0x8u

const val CAL_GREGORIAN_ME_FRENCH: UInt = 0x9u

const val CAL_GREGORIAN_ARABIC: UInt = 0xau

const val CAL_GREGORIAN_XLIT_ENGLISH: UInt = 0xbu

const val CAL_GREGORIAN_XLIT_FRENCH: UInt = 0xcu

const val CAL_PERSIAN: UInt = 0x16u

const val CAL_UMALQURA: UInt = 0x17u

const val LGRPID_WESTERN_EUROPE: UInt = 0x1u

const val LGRPID_CENTRAL_EUROPE: UInt = 0x2u

const val LGRPID_BALTIC: UInt = 0x3u

const val LGRPID_GREEK: UInt = 0x4u

const val LGRPID_CYRILLIC: UInt = 0x5u

const val LGRPID_TURKIC: UInt = 0x6u

const val LGRPID_TURKISH: UInt = 0x6u

const val LGRPID_JAPANESE: UInt = 0x7u

const val LGRPID_KOREAN: UInt = 0x8u

const val LGRPID_TRADITIONAL_CHINESE: UInt = 0x9u

const val LGRPID_SIMPLIFIED_CHINESE: UInt = 0xau

const val LGRPID_THAI: UInt = 0xbu

const val LGRPID_HEBREW: UInt = 0xcu

const val LGRPID_ARABIC: UInt = 0xdu

const val LGRPID_VIETNAMESE: UInt = 0xeu

const val LGRPID_INDIC: UInt = 0xfu

const val LGRPID_GEORGIAN: UInt = 0x10u

const val LGRPID_ARMENIAN: UInt = 0x11u

const val MUI_LANGUAGE_ID: UInt = 0x4u

const val MUI_LANGUAGE_NAME: UInt = 0x8u

const val MUI_MERGE_SYSTEM_FALLBACK: UInt = 0x10u

const val MUI_MERGE_USER_FALLBACK: UInt = 0x20u

const val MUI_THREAD_LANGUAGES: UInt = 0x40u

const val MUI_CONSOLE_FILTER: UInt = 0x100u

const val MUI_COMPLEX_SCRIPT_FILTER: UInt = 0x200u

const val MUI_RESET_FILTERS: UInt = 0x1u

const val MUI_USER_PREFERRED_UI_LANGUAGES: UInt = 0x10u

const val MUI_USE_INSTALLED_LANGUAGES: UInt = 0x20u

const val MUI_USE_SEARCH_ALL_LANGUAGES: UInt = 0x40u

const val MUI_LANG_NEUTRAL_PE_FILE: UInt = 0x100u

const val MUI_NON_LANG_NEUTRAL_FILE: UInt = 0x200u

const val MUI_MACHINE_LANGUAGE_SETTINGS: UInt = 0x400u

const val MUI_FILETYPE_NOT_LANGUAGE_NEUTRAL: UInt = 0x1u

const val MUI_FILETYPE_LANGUAGE_NEUTRAL_MAIN: UInt = 0x2u

const val MUI_FILETYPE_LANGUAGE_NEUTRAL_MUI: UInt = 0x4u

const val MUI_QUERY_TYPE: UInt = 0x1u

const val MUI_QUERY_CHECKSUM: UInt = 0x2u

const val MUI_QUERY_LANGUAGE_NAME: UInt = 0x4u

const val MUI_QUERY_RESOURCE_TYPES: UInt = 0x8u

const val MUI_FILEINFO_VERSION: UInt = 0x1u

const val MUI_FULL_LANGUAGE: UInt = 0x1u

const val MUI_PARTIAL_LANGUAGE: UInt = 0x2u

const val MUI_LIP_LANGUAGE: UInt = 0x4u

const val MUI_LANGUAGE_INSTALLED: UInt = 0x20u

const val MUI_LANGUAGE_LICENSED: UInt = 0x40u

const val GEOID_NOT_AVAILABLE: Int = -1

const val SORTING_PARADIGM_NLS: UInt = 0x0u

const val SORTING_PARADIGM_ICU: UInt = 0x1000000u

const val IDN_ALLOW_UNASSIGNED: UInt = 0x1u

const val IDN_USE_STD3_ASCII_RULES: UInt = 0x2u

const val IDN_EMAIL_ADDRESS: UInt = 0x4u

const val IDN_RAW_PUNYCODE: UInt = 0x8u

const val VS_ALLOW_LATIN: UInt = 0x1u

const val GSS_ALLOW_INHERITED_COMMON: UInt = 0x1u

const val MUI_FORMAT_REG_COMPAT: UInt = 0x1u

const val MUI_FORMAT_INF_COMPAT: UInt = 0x2u

const val MUI_VERIFY_FILE_EXISTS: UInt = 0x4u

const val MUI_SKIP_STRING_CACHE: UInt = 0x8u

const val MUI_IMMUTABLE_LOOKUP: UInt = 0x10u

const val LOCALE_NAME_INVARIANT: String = ""

const val LOCALE_NAME_SYSTEM_DEFAULT: String = "!x-sys-default-locale"

const val MIN_SPELLING_NTDDI: UInt = 0x6020000u

const val SCRIPT_UNDEFINED: UInt = 0x0u

const val USP_E_SCRIPT_NOT_IN_FONT: Int = -2147220992

const val SGCM_RTL: UInt = 0x1u

const val SSA_PASSWORD: UInt = 0x1u

const val SSA_TAB: UInt = 0x2u

const val SSA_CLIP: UInt = 0x4u

const val SSA_FIT: UInt = 0x8u

const val SSA_DZWG: UInt = 0x10u

const val SSA_FALLBACK: UInt = 0x20u

const val SSA_BREAK: UInt = 0x40u

const val SSA_GLYPHS: UInt = 0x80u

const val SSA_RTL: UInt = 0x100u

const val SSA_GCP: UInt = 0x200u

const val SSA_HOTKEY: UInt = 0x400u

const val SSA_METAFILE: UInt = 0x800u

const val SSA_LINK: UInt = 0x1000u

const val SSA_HIDEHOTKEY: UInt = 0x2000u

const val SSA_HOTKEYONLY: UInt = 0x2400u

const val SSA_FULLMEASURE: UInt = 0x4000000u

const val SSA_LPKANSIFALLBACK: UInt = 0x8000000u

const val SSA_PIDX: UInt = 0x10000000u

const val SSA_LAYOUTRTL: UInt = 0x20000000u

const val SSA_DONTGLYPH: UInt = 0x40000000u

const val SSA_NOKASHIDA: UInt = 0x80000000u

const val SCRIPT_DIGITSUBSTITUTE_CONTEXT: UInt = 0x0u

const val SCRIPT_DIGITSUBSTITUTE_NONE: UInt = 0x1u

const val SCRIPT_DIGITSUBSTITUTE_NATIONAL: UInt = 0x2u

const val SCRIPT_DIGITSUBSTITUTE_TRADITIONAL: UInt = 0x3u

const val UNISCRIBE_OPENTYPE: UInt = 0x100u

const val SCRIPT_TAG_UNKNOWN: UInt = 0x0u

const val MUI_LANGUAGE_EXACT: UInt = 0x10u

const val NLS_CP_CPINFO: UInt = 0x10000000u

const val NLS_CP_MBTOWC: UInt = 0x40000000u

const val NLS_CP_WCTOMB: UInt = 0x80000000u

const val U_DISABLE_RENAMING: UInt = 0x1u

const val U_SHOW_CPLUSPLUS_API: UInt = 0x0u

const val U_DEFAULT_SHOW_DRAFT: UInt = 0x0u

const val U_HIDE_DRAFT_API: UInt = 0x1u

const val U_HIDE_DEPRECATED_API: UInt = 0x1u

const val U_HIDE_OBSOLETE_API: UInt = 0x1u

const val U_HIDE_INTERNAL_API: UInt = 0x1u

const val U_NO_DEFAULT_INCLUDE_UTF_HEADERS: UInt = 0x1u

const val U_DEBUG: UInt = 0x1u

const val UCLN_NO_AUTO_CLEANUP: UInt = 0x1u

const val U_OVERRIDE_CXX_ALLOCATION: UInt = 0x1u

const val U_ENABLE_TRACING: UInt = 0x0u

const val UCONFIG_ENABLE_PLUGINS: UInt = 0x0u

const val U_ENABLE_DYLOAD: UInt = 0x1u

const val U_CHECK_DYLOAD: UInt = 0x1u

const val U_HAVE_LIB_SUFFIX: UInt = 0x1u

const val U_LIB_SUFFIX_C_NAME_STRING: String = ""

const val UCONFIG_ONLY_COLLATION: UInt = 0x0u

const val UCONFIG_NO_BREAK_ITERATION: UInt = 0x1u

const val UCONFIG_NO_IDNA: UInt = 0x1u

const val UCONFIG_NO_FORMATTING: UInt = 0x1u

const val UCONFIG_NO_TRANSLITERATION: UInt = 0x1u

const val UCONFIG_NO_REGULAR_EXPRESSIONS: UInt = 0x1u

const val UCONFIG_NO_FILE_IO: UInt = 0x0u

const val UCONFIG_NO_CONVERSION: UInt = 0x0u

const val UCONFIG_NO_LEGACY_CONVERSION: UInt = 0x1u

const val UCONFIG_ONLY_HTML_CONVERSION: UInt = 0x0u

const val UCONFIG_NO_NORMALIZATION: UInt = 0x0u

const val UCONFIG_NO_COLLATION: UInt = 0x1u

const val UCONFIG_NO_SERVICE: UInt = 0x0u

const val UCONFIG_HAVE_PARSEALLINPUT: UInt = 0x1u

const val UCONFIG_NO_FILTERED_BREAK_ITERATION: UInt = 0x0u

const val U_PF_UNKNOWN: UInt = 0x0u

const val U_PF_WINDOWS: UInt = 0x3e8u

const val U_PF_MINGW: UInt = 0x708u

const val U_PF_CYGWIN: UInt = 0x76cu

const val U_PF_HPUX: UInt = 0x834u

const val U_PF_SOLARIS: UInt = 0xa28u

const val U_PF_BSD: UInt = 0xbb8u

const val U_PF_AIX: UInt = 0xc1cu

const val U_PF_IRIX: UInt = 0xc80u

const val U_PF_DARWIN: UInt = 0xdacu

const val U_PF_IPHONE: UInt = 0xddeu

const val U_PF_QNX: UInt = 0xe74u

const val U_PF_LINUX: UInt = 0xfa0u

const val U_PF_BROWSER_NATIVE_CLIENT: UInt = 0xfb4u

const val U_PF_ANDROID: UInt = 0xfd2u

const val U_PF_FUCHSIA: UInt = 0x1004u

const val U_PF_EMSCRIPTEN: UInt = 0x1392u

const val U_PF_OS390: UInt = 0x2328u

const val U_PF_OS400: UInt = 0x24b8u

const val U_PLATFORM: UInt = 0x708u

const val U_PLATFORM_USES_ONLY_WIN32_API: UInt = 0x1u

const val U_PLATFORM_HAS_WIN32_API: UInt = 0x1u

const val U_PLATFORM_IMPLEMENTS_POSIX: UInt = 0x0u

const val U_PLATFORM_IS_LINUX_BASED: UInt = 0x1u

const val U_PLATFORM_IS_DARWIN_BASED: UInt = 0x1u

const val U_HAVE_STDINT_H: UInt = 0x1u

const val U_HAVE_INTTYPES_H: UInt = 0x1u

const val U_GCC_MAJOR_MINOR: UInt = 0x0u

const val U_IS_BIG_ENDIAN: UInt = 0x0u

const val U_HAVE_PLACEMENT_NEW: UInt = 0x0u

const val U_HAVE_DEBUG_LOCATION_NEW: UInt = 0x1u

const val U_CPLUSPLUS_VERSION: UInt = 0x0u

const val U_ASCII_FAMILY: UInt = 0x0u

const val U_EBCDIC_FAMILY: UInt = 0x1u

const val U_CHARSET_FAMILY: UInt = 0x1u

const val U_CHARSET_IS_UTF8: UInt = 0x1u

const val U_HAVE_WCHAR_H: UInt = 0x0u

const val U_SIZEOF_WCHAR_T: UInt = 0x1u

const val U_HAVE_WCSCPY: UInt = 0x0u

const val U_HAVE_CHAR16_T: UInt = 0x1u

const val U_DEFINE_FALSE_AND_TRUE: UInt = 0x1u

const val U_SIZEOF_UCHAR: UInt = 0x2u

const val U_CHAR16_IS_TYPEDEF: UInt = 0x1u

const val U_SENTINEL: Int = -1

const val U8_LEAD3_T1_BITS: String = " 000000000000\u001000"

const val U8_LEAD4_T1_BITS: String = "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u001e\u000f\u000f\u000f\u0000\u0000\u0000\u0000"

const val U8_MAX_LENGTH: UInt = 0x4u

const val U16_MAX_LENGTH: UInt = 0x2u

const val U_HIDE_OBSOLETE_UTF_OLD_H: UInt = 0x0u

const val UTF_SIZE: UInt = 0x10u

const val UTF8_ERROR_VALUE_1: UInt = 0x15u

const val UTF8_ERROR_VALUE_2: UInt = 0x9fu

const val UTF_ERROR_VALUE: UInt = 0xffffu

const val UTF8_MAX_CHAR_LENGTH: UInt = 0x4u

const val UTF16_MAX_CHAR_LENGTH: UInt = 0x2u

const val UTF32_MAX_CHAR_LENGTH: UInt = 0x1u

const val UTF_MAX_CHAR_LENGTH: UInt = 0x2u

const val U_COPYRIGHT_STRING_LENGTH: UInt = 0x80u

const val U_MAX_VERSION_LENGTH: UInt = 0x4u

const val U_MAX_VERSION_STRING_LENGTH: UInt = 0x14u

const val U_MILLIS_PER_SECOND: UInt = 0x3e8u

const val U_MILLIS_PER_MINUTE: UInt = 0xea60u

const val U_MILLIS_PER_HOUR: UInt = 0x36ee80u

const val U_MILLIS_PER_DAY: UInt = 0x5265c00u

const val U_COMBINED_IMPLEMENTATION: UInt = 0x1u

const val U_SHAPE_LENGTH_GROW_SHRINK: UInt = 0x0u

const val U_SHAPE_LAMALEF_RESIZE: UInt = 0x0u

const val U_SHAPE_LENGTH_FIXED_SPACES_NEAR: UInt = 0x1u

const val U_SHAPE_LAMALEF_NEAR: UInt = 0x1u

const val U_SHAPE_LENGTH_FIXED_SPACES_AT_END: UInt = 0x2u

const val U_SHAPE_LAMALEF_END: UInt = 0x2u

const val U_SHAPE_LENGTH_FIXED_SPACES_AT_BEGINNING: UInt = 0x3u

const val U_SHAPE_LAMALEF_BEGIN: UInt = 0x3u

const val U_SHAPE_LAMALEF_AUTO: UInt = 0x10000u

const val U_SHAPE_LENGTH_MASK: UInt = 0x10003u

const val U_SHAPE_LAMALEF_MASK: UInt = 0x10003u

const val U_SHAPE_TEXT_DIRECTION_LOGICAL: UInt = 0x0u

const val U_SHAPE_TEXT_DIRECTION_VISUAL_RTL: UInt = 0x0u

const val U_SHAPE_TEXT_DIRECTION_VISUAL_LTR: UInt = 0x4u

const val U_SHAPE_TEXT_DIRECTION_MASK: UInt = 0x4u

const val U_SHAPE_LETTERS_NOOP: UInt = 0x0u

const val U_SHAPE_LETTERS_SHAPE: UInt = 0x8u

const val U_SHAPE_LETTERS_UNSHAPE: UInt = 0x10u

const val U_SHAPE_LETTERS_SHAPE_TASHKEEL_ISOLATED: UInt = 0x18u

const val U_SHAPE_LETTERS_MASK: UInt = 0x18u

const val U_SHAPE_DIGITS_NOOP: UInt = 0x0u

const val U_SHAPE_DIGITS_EN2AN: UInt = 0x20u

const val U_SHAPE_DIGITS_AN2EN: UInt = 0x40u

const val U_SHAPE_DIGITS_ALEN2AN_INIT_LR: UInt = 0x60u

const val U_SHAPE_DIGITS_ALEN2AN_INIT_AL: UInt = 0x80u

const val U_SHAPE_DIGITS_RESERVED: UInt = 0xa0u

const val U_SHAPE_DIGITS_MASK: UInt = 0xe0u

const val U_SHAPE_DIGIT_TYPE_AN: UInt = 0x0u

const val U_SHAPE_DIGIT_TYPE_AN_EXTENDED: UInt = 0x100u

const val U_SHAPE_DIGIT_TYPE_RESERVED: UInt = 0x200u

const val U_SHAPE_DIGIT_TYPE_MASK: UInt = 0x300u

const val U_SHAPE_AGGREGATE_TASHKEEL: UInt = 0x4000u

const val U_SHAPE_AGGREGATE_TASHKEEL_NOOP: UInt = 0x0u

const val U_SHAPE_AGGREGATE_TASHKEEL_MASK: UInt = 0x4000u

const val U_SHAPE_PRESERVE_PRESENTATION: UInt = 0x8000u

const val U_SHAPE_PRESERVE_PRESENTATION_NOOP: UInt = 0x0u

const val U_SHAPE_PRESERVE_PRESENTATION_MASK: UInt = 0x8000u

const val U_SHAPE_SEEN_TWOCELL_NEAR: UInt = 0x200000u

const val U_SHAPE_SEEN_MASK: UInt = 0x700000u

const val U_SHAPE_YEHHAMZA_TWOCELL_NEAR: UInt = 0x1000000u

const val U_SHAPE_YEHHAMZA_MASK: UInt = 0x3800000u

const val U_SHAPE_TASHKEEL_BEGIN: UInt = 0x40000u

const val U_SHAPE_TASHKEEL_END: UInt = 0x60000u

const val U_SHAPE_TASHKEEL_RESIZE: UInt = 0x80000u

const val U_SHAPE_TASHKEEL_REPLACE_BY_TATWEEL: UInt = 0xc0000u

const val U_SHAPE_TASHKEEL_MASK: UInt = 0xe0000u

const val U_SHAPE_SPACES_RELATIVE_TO_TEXT_BEGIN_END: UInt = 0x4000000u

const val U_SHAPE_SPACES_RELATIVE_TO_TEXT_MASK: UInt = 0x4000000u

const val U_SHAPE_TAIL_NEW_UNICODE: UInt = 0x8000000u

const val U_SHAPE_TAIL_TYPE_MASK: UInt = 0x8000000u

const val ULOC_CHINESE: String = "zh"

const val ULOC_ENGLISH: String = "en"

const val ULOC_FRENCH: String = "fr"

const val ULOC_GERMAN: String = "de"

const val ULOC_ITALIAN: String = "it"

const val ULOC_JAPANESE: String = "ja"

const val ULOC_KOREAN: String = "ko"

const val ULOC_SIMPLIFIED_CHINESE: String = "zh_CN"

const val ULOC_TRADITIONAL_CHINESE: String = "zh_TW"

const val ULOC_CANADA: String = "en_CA"

const val ULOC_CANADA_FRENCH: String = "fr_CA"

const val ULOC_CHINA: String = "zh_CN"

const val ULOC_PRC: String = "zh_CN"

const val ULOC_FRANCE: String = "fr_FR"

const val ULOC_GERMANY: String = "de_DE"

const val ULOC_ITALY: String = "it_IT"

const val ULOC_JAPAN: String = "ja_JP"

const val ULOC_KOREA: String = "ko_KR"

const val ULOC_TAIWAN: String = "zh_TW"

const val ULOC_UK: String = "en_GB"

const val ULOC_US: String = "en_US"

const val ULOC_LANG_CAPACITY: UInt = 0xcu

const val ULOC_COUNTRY_CAPACITY: UInt = 0x4u

const val ULOC_FULLNAME_CAPACITY: UInt = 0x9du

const val ULOC_SCRIPT_CAPACITY: UInt = 0x6u

const val ULOC_KEYWORDS_CAPACITY: UInt = 0x60u

const val ULOC_KEYWORD_AND_VALUES_CAPACITY: UInt = 0x64u

const val ULOC_KEYWORD_SEPARATOR_UNICODE: UInt = 0x40u

const val ULOC_KEYWORD_ASSIGN_UNICODE: UInt = 0x3du

const val ULOC_KEYWORD_ITEM_SEPARATOR_UNICODE: UInt = 0x3bu

const val UCNV_SUB_STOP_ON_ILLEGAL: String = "i"

const val UCNV_SKIP_STOP_ON_ILLEGAL: String = "i"

const val UCNV_ESCAPE_JAVA: String = "J"

const val UCNV_ESCAPE_C: String = "C"

const val UCNV_ESCAPE_XML_DEC: String = "D"

const val UCNV_ESCAPE_XML_HEX: String = "X"

const val UCNV_ESCAPE_UNICODE: String = "U"

const val UCNV_ESCAPE_CSS2: String = "S"

const val UCNV_MAX_CONVERTER_NAME_LENGTH: UInt = 0x3cu

const val UCNV_SI: UInt = 0xfu

const val UCNV_SO: UInt = 0xeu

const val UCNV_OPTION_SEP_STRING: String = ","

const val UCNV_VALUE_SEP_STRING: String = "="

const val UCNV_LOCALE_OPTION_STRING: String = ",locale="

const val UCNV_VERSION_OPTION_STRING: String = ",version="

const val UCNV_SWAP_LFNL_OPTION_STRING: String = ",swaplfnl"

const val U_FOLD_CASE_DEFAULT: UInt = 0x0u

const val U_FOLD_CASE_EXCLUDE_SPECIAL_I: UInt = 0x1u

const val U_TITLECASE_WHOLE_STRING: UInt = 0x20u

const val U_TITLECASE_SENTENCES: UInt = 0x40u

const val U_TITLECASE_NO_LOWERCASE: UInt = 0x100u

const val U_TITLECASE_NO_BREAK_ADJUSTMENT: UInt = 0x200u

const val U_TITLECASE_ADJUST_TO_CASED: UInt = 0x400u

const val U_EDITS_NO_RESET: UInt = 0x2000u

const val U_OMIT_UNCHANGED_TEXT: UInt = 0x4000u

const val U_COMPARE_CODE_POINT_ORDER: UInt = 0x8000u

const val U_COMPARE_IGNORE_CASE: UInt = 0x10000u

const val UNORM_INPUT_IS_FCD: UInt = 0x20000u

const val UCHAR_MIN_VALUE: UInt = 0x0u

const val UCHAR_MAX_VALUE: UInt = 0x10ffffu

const val UBIDI_DEFAULT_LTR: UInt = 0xfeu

const val UBIDI_DEFAULT_RTL: UInt = 0xffu

const val UBIDI_MAX_EXPLICIT_LEVEL: UInt = 0x7du

const val UBIDI_LEVEL_OVERRIDE: UInt = 0x80u

const val UBIDI_MAP_NOWHERE: Int = -1

const val UBIDI_KEEP_BASE_COMBINING: UInt = 0x1u

const val UBIDI_DO_MIRRORING: UInt = 0x2u

const val UBIDI_INSERT_LRM_FOR_NUMERIC: UInt = 0x4u

const val UBIDI_REMOVE_BIDI_CONTROLS: UInt = 0x8u

const val UBIDI_OUTPUT_REVERSE: UInt = 0x10u

const val USPREP_DEFAULT: UInt = 0x0u

const val USPREP_ALLOW_UNASSIGNED: UInt = 0x1u

const val U_ICU_VERSION_BUNDLE: String = "icuver"

const val U_ICU_DATA_KEY: String = "DataVersion"

const val UCAL_UNKNOWN_ZONE_ID: String = "Etc/Unknown"

const val UDAT_YEAR: String = "y"

const val UDAT_QUARTER: String = "QQQQ"

const val UDAT_ABBR_QUARTER: String = "QQQ"

const val UDAT_YEAR_QUARTER: String = "yQQQQ"

const val UDAT_YEAR_ABBR_QUARTER: String = "yQQQ"

const val UDAT_MONTH: String = "MMMM"

const val UDAT_ABBR_MONTH: String = "MMM"

const val UDAT_NUM_MONTH: String = "M"

const val UDAT_YEAR_MONTH: String = "yMMMM"

const val UDAT_YEAR_ABBR_MONTH: String = "yMMM"

const val UDAT_YEAR_NUM_MONTH: String = "yM"

const val UDAT_DAY: String = "d"

const val UDAT_YEAR_MONTH_DAY: String = "yMMMMd"

const val UDAT_YEAR_ABBR_MONTH_DAY: String = "yMMMd"

const val UDAT_YEAR_NUM_MONTH_DAY: String = "yMd"

const val UDAT_WEEKDAY: String = "EEEE"

const val UDAT_ABBR_WEEKDAY: String = "E"

const val UDAT_YEAR_MONTH_WEEKDAY_DAY: String = "yMMMMEEEEd"

const val UDAT_YEAR_ABBR_MONTH_WEEKDAY_DAY: String = "yMMMEd"

const val UDAT_YEAR_NUM_MONTH_WEEKDAY_DAY: String = "yMEd"

const val UDAT_MONTH_DAY: String = "MMMMd"

const val UDAT_ABBR_MONTH_DAY: String = "MMMd"

const val UDAT_NUM_MONTH_DAY: String = "Md"

const val UDAT_MONTH_WEEKDAY_DAY: String = "MMMMEEEEd"

const val UDAT_ABBR_MONTH_WEEKDAY_DAY: String = "MMMEd"

const val UDAT_NUM_MONTH_WEEKDAY_DAY: String = "MEd"

const val UDAT_HOUR: String = "j"

const val UDAT_HOUR24: String = "H"

const val UDAT_MINUTE: String = "m"

const val UDAT_HOUR_MINUTE: String = "jm"

const val UDAT_HOUR24_MINUTE: String = "Hm"

const val UDAT_SECOND: String = "s"

const val UDAT_HOUR_MINUTE_SECOND: String = "jms"

const val UDAT_HOUR24_MINUTE_SECOND: String = "Hms"

const val UDAT_MINUTE_SECOND: String = "ms"

const val UDAT_LOCATION_TZ: String = "VVVV"

const val UDAT_GENERIC_TZ: String = "vvvv"

const val UDAT_ABBR_GENERIC_TZ: String = "v"

const val UDAT_SPECIFIC_TZ: String = "zzzz"

const val UDAT_ABBR_SPECIFIC_TZ: String = "z"

const val UDAT_ABBR_UTC_TZ: String = "ZZZZ"

const val USEARCH_DONE: Int = -1

const val U_HAVE_STD_STRING: UInt = 0x0u

const val UCONFIG_FORMAT_FASTPATHS_49: UInt = 0x1u

const val U_PLATFORM_HAS_WINUWP_API: UInt = 0x0u

const val U_IOSTREAM_SOURCE: UInt = 0x30c1fu

const val U_HAVE_RVALUE_REFERENCES: UInt = 0x1u

const val U_USING_ICU_NAMESPACE: UInt = 0x1u

const val U_ICUDATA_TYPE_LETTER: String = "e"

const val U_UNICODE_VERSION: String = "8.0"

const val CANITER_SKIP_ZEROES: UInt = 0x1u

const val NUMSYS_NAME_CAPACITY: UInt = 0x8u

const val U_HAVE_RBNF: UInt = 0x0u

const val MAX_MIMECP_NAME: UInt = 0x40u

const val MAX_MIMECSET_NAME: UInt = 0x32u

const val MAX_MIMEFACE_NAME: UInt = 0x20u

const val MAX_RFC1766_NAME: UInt = 0x6u

const val MAX_LOCALE_NAME: UInt = 0x20u

const val MAX_SCRIPT_NAME: UInt = 0x30u

const val CPIOD_PEEK: Int = 1073741824

const val CPIOD_FORCE_PROMPT: Int = -2147483648

const val UITER_UNKNOWN_INDEX: Int = -2

const val UCPTRIE_FAST_SHIFT: Int = 6

const val UCPTRIE_FAST_DATA_BLOCK_LENGTH: Int = 64

const val UCPTRIE_FAST_DATA_MASK: Int = 63

const val UCPTRIE_SMALL_MAX: Int = 4095

const val UCPTRIE_ERROR_VALUE_NEG_DATA_OFFSET: Int = 1

const val UCPTRIE_HIGH_VALUE_NEG_DATA_OFFSET: Int = 2

const val UTEXT_PROVIDER_LENGTH_IS_EXPENSIVE: Int = 1

const val UTEXT_PROVIDER_STABLE_CHUNKS: Int = 2

const val UTEXT_PROVIDER_WRITABLE: Int = 3

const val UTEXT_PROVIDER_HAS_META_DATA: Int = 4

const val UTEXT_PROVIDER_OWNS_TEXT: Int = 5

const val UTEXT_MAGIC: Int = 878368812

const val USET_IGNORE_SPACE: Int = 1

const val USET_CASE_INSENSITIVE: Int = 2

const val USET_ADD_CASE_MAPPINGS: Int = 4

const val USET_SERIALIZED_STATIC_ARRAY_CAPACITY: Int = 8

const val U_PARSE_CONTEXT_LEN: Int = 16

const val UIDNA_DEFAULT: Int = 0

const val UIDNA_USE_STD3_RULES: Int = 2

const val UIDNA_CHECK_BIDI: Int = 4

const val UIDNA_CHECK_CONTEXTJ: Int = 8

const val UIDNA_NONTRANSITIONAL_TO_ASCII: Int = 16

const val UIDNA_NONTRANSITIONAL_TO_UNICODE: Int = 32

const val UIDNA_CHECK_CONTEXTO: Int = 64

const val UIDNA_ERROR_EMPTY_LABEL: Int = 1

const val UIDNA_ERROR_LABEL_TOO_LONG: Int = 2

const val UIDNA_ERROR_DOMAIN_NAME_TOO_LONG: Int = 4

const val UIDNA_ERROR_LEADING_HYPHEN: Int = 8

const val UIDNA_ERROR_TRAILING_HYPHEN: Int = 16

const val UIDNA_ERROR_HYPHEN_3_4: Int = 32

const val UIDNA_ERROR_LEADING_COMBINING_MARK: Int = 64

const val UIDNA_ERROR_DISALLOWED: Int = 128

const val UIDNA_ERROR_PUNYCODE: Int = 256

const val UIDNA_ERROR_LABEL_HAS_DOT: Int = 512

const val UIDNA_ERROR_INVALID_ACE_LABEL: Int = 1024

const val UIDNA_ERROR_BIDI: Int = 2048

const val UIDNA_ERROR_CONTEXTJ: Int = 4096

const val UIDNA_ERROR_CONTEXTO_PUNCTUATION: Int = 8192

const val UIDNA_ERROR_CONTEXTO_DIGITS: Int = 16384

val ELS_GUID_LANGUAGE_DETECTION: CValue<GUID> get() = guidOf(0xcf7e00b1u, 0x909bu, 0x4d95u, 0xa8f4611f7c377702uL)

val ELS_GUID_SCRIPT_DETECTION: CValue<GUID> get() = guidOf(0x2d64b439u, 0x6cafu, 0x4f6bu, 0xb688e5d0f4faa7d7uL)

val ELS_GUID_TRANSLITERATION_HANT_TO_HANS: CValue<GUID> get() = guidOf(0xa3a8333bu, 0xf4fcu, 0x42f6u, 0xa0c40462fe7317cbuL)

val ELS_GUID_TRANSLITERATION_HANS_TO_HANT: CValue<GUID> get() = guidOf(0x3caccdc8u, 0x5590u, 0x42dcu, 0x9a7bb5a6b5b3b63buL)

val ELS_GUID_TRANSLITERATION_MALAYALAM_TO_LATIN: CValue<GUID> get() = guidOf(0xd8b983b1u, 0xf8bfu, 0x4a2bu, 0xbcd55b5ea20613e1uL)

val ELS_GUID_TRANSLITERATION_DEVANAGARI_TO_LATIN: CValue<GUID> get() = guidOf(0xc4a4dcfeu, 0x2661u, 0x4d02u, 0x9835f48187109803uL)

val ELS_GUID_TRANSLITERATION_CYRILLIC_TO_LATIN: CValue<GUID> get() = guidOf(0x3dd12a98u, 0x5afdu, 0x4903u, 0xa13fe17e6c0bfe01uL)

val ELS_GUID_TRANSLITERATION_BENGALI_TO_LATIN: CValue<GUID> get() = guidOf(0xf4dfd825u, 0x91a4u, 0x489fu, 0x855e9ad9bee55727uL)

val ELS_GUID_TRANSLITERATION_HANGUL_DECOMPOSITION: CValue<GUID> get() = guidOf(0x4ba2a721u, 0xe43du, 0x41b7u, 0xb330536ae1e48863uL)

const val UMSGPAT_ARG_NAME_NOT_NUMBER: Int = -1

const val UMSGPAT_ARG_NAME_NOT_VALID: Int = -2

fun GetTextCharset(hdc: CPointer<*>?): Int = proc(procs, 0, "GDI32.dll", "GetTextCharset").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetTextCharset(hdc: CValuesRef<*>?): Int = memScoped { GetTextCharset(hdc?.getPointer(this)) }

fun GetTextCharsetInfo(hdc: CPointer<*>?, lpSig: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 1, "GDI32.dll", "GetTextCharsetInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lpSig), dwFlags.toInt())

fun GetTextCharsetInfo(hdc: CValuesRef<*>?, lpSig: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetTextCharsetInfo(hdc?.getPointer(this), lpSig?.getPointer(this), dwFlags) }

fun TranslateCharsetInfo(lpSrc: CPointer<*>?, lpCs: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 2, "GDI32.dll", "TranslateCharsetInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSrc), address(lpCs), dwFlags.toInt())

fun TranslateCharsetInfo(lpSrc: CValuesRef<*>?, lpCs: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { TranslateCharsetInfo(lpSrc?.getPointer(this), lpCs?.getPointer(this), dwFlags) }

fun GetDateFormatA(Locale: UInt, dwFlags: UInt, lpDate: CPointer<*>?, lpFormat: CPointer<*>?, lpDateStr: CPointer<*>?, cchDate: Int): Int = proc(procs, 3, "KERNEL32.dll", "GetDateFormatA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpDate), address(lpFormat), address(lpDateStr), cchDate)

fun GetDateFormatA(Locale: UInt, dwFlags: UInt, lpDate: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpDateStr: CValuesRef<*>?, cchDate: Int): Int = memScoped { GetDateFormatA(Locale, dwFlags, lpDate?.getPointer(this), lpFormat?.getPointer(this), lpDateStr?.getPointer(this), cchDate) }

fun GetDateFormatW(Locale: UInt, dwFlags: UInt, lpDate: CPointer<*>?, lpFormat: CPointer<*>?, lpDateStr: CPointer<*>?, cchDate: Int): Int = proc(procs, 4, "KERNEL32.dll", "GetDateFormatW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpDate), address(lpFormat), address(lpDateStr), cchDate)

fun GetDateFormatW(Locale: UInt, dwFlags: UInt, lpDate: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpDateStr: CValuesRef<*>?, cchDate: Int): Int = memScoped { GetDateFormatW(Locale, dwFlags, lpDate?.getPointer(this), lpFormat?.getPointer(this), lpDateStr?.getPointer(this), cchDate) }

fun GetTimeFormatA(Locale: UInt, dwFlags: UInt, lpTime: CPointer<*>?, lpFormat: CPointer<*>?, lpTimeStr: CPointer<*>?, cchTime: Int): Int = proc(procs, 5, "KERNEL32.dll", "GetTimeFormatA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpTime), address(lpFormat), address(lpTimeStr), cchTime)

fun GetTimeFormatA(Locale: UInt, dwFlags: UInt, lpTime: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpTimeStr: CValuesRef<*>?, cchTime: Int): Int = memScoped { GetTimeFormatA(Locale, dwFlags, lpTime?.getPointer(this), lpFormat?.getPointer(this), lpTimeStr?.getPointer(this), cchTime) }

fun GetTimeFormatW(Locale: UInt, dwFlags: UInt, lpTime: CPointer<*>?, lpFormat: CPointer<*>?, lpTimeStr: CPointer<*>?, cchTime: Int): Int = proc(procs, 6, "KERNEL32.dll", "GetTimeFormatW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpTime), address(lpFormat), address(lpTimeStr), cchTime)

fun GetTimeFormatW(Locale: UInt, dwFlags: UInt, lpTime: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpTimeStr: CValuesRef<*>?, cchTime: Int): Int = memScoped { GetTimeFormatW(Locale, dwFlags, lpTime?.getPointer(this), lpFormat?.getPointer(this), lpTimeStr?.getPointer(this), cchTime) }

fun GetTimeFormatEx(lpLocaleName: CPointer<*>?, dwFlags: UInt, lpTime: CPointer<*>?, lpFormat: CPointer<*>?, lpTimeStr: CPointer<*>?, cchTime: Int): Int = proc(procs, 7, "KERNEL32.dll", "GetTimeFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(lpLocaleName), dwFlags.toInt(), address(lpTime), address(lpFormat), address(lpTimeStr), cchTime)

fun GetTimeFormatEx(lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lpTime: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpTimeStr: CValuesRef<*>?, cchTime: Int): Int = memScoped { GetTimeFormatEx(lpLocaleName?.getPointer(this), dwFlags, lpTime?.getPointer(this), lpFormat?.getPointer(this), lpTimeStr?.getPointer(this), cchTime) }

fun GetDateFormatEx(lpLocaleName: CPointer<*>?, dwFlags: UInt, lpDate: CPointer<*>?, lpFormat: CPointer<*>?, lpDateStr: CPointer<*>?, cchDate: Int, lpCalendar: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "GetDateFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpLocaleName), dwFlags.toInt(), address(lpDate), address(lpFormat), address(lpDateStr), cchDate, address(lpCalendar))

fun GetDateFormatEx(lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lpDate: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpDateStr: CValuesRef<*>?, cchDate: Int, lpCalendar: CValuesRef<*>?): Int = memScoped { GetDateFormatEx(lpLocaleName?.getPointer(this), dwFlags, lpDate?.getPointer(this), lpFormat?.getPointer(this), lpDateStr?.getPointer(this), cchDate, lpCalendar?.getPointer(this)) }

fun GetDurationFormatEx(lpLocaleName: CPointer<*>?, dwFlags: UInt, lpDuration: CPointer<*>?, ullDuration: ULong, lpFormat: CPointer<*>?, lpDurationStr: CPointer<*>?, cchDuration: Int): Int = proc(procs, 9, "KERNEL32.dll", "GetDurationFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpLocaleName), dwFlags.toInt(), address(lpDuration), ullDuration.toLong(), address(lpFormat), address(lpDurationStr), cchDuration)

fun GetDurationFormatEx(lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lpDuration: CValuesRef<*>?, ullDuration: ULong, lpFormat: CValuesRef<*>?, lpDurationStr: CValuesRef<*>?, cchDuration: Int): Int = memScoped { GetDurationFormatEx(lpLocaleName?.getPointer(this), dwFlags, lpDuration?.getPointer(this), ullDuration, lpFormat?.getPointer(this), lpDurationStr?.getPointer(this), cchDuration) }

fun CompareStringEx(lpLocaleName: CPointer<*>?, dwCmpFlags: UInt, lpString1: CPointer<*>?, cchCount1: Int, lpString2: CPointer<*>?, cchCount2: Int, lpVersionInformation: CPointer<*>?, lpReserved: CPointer<*>?, lParam: Long): Int = proc(procs, 10, "KERNEL32.dll", "CompareStringEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(lpLocaleName), dwCmpFlags.toInt(), address(lpString1), cchCount1, address(lpString2), cchCount2, address(lpVersionInformation), address(lpReserved), lParam)

fun CompareStringEx(lpLocaleName: CValuesRef<*>?, dwCmpFlags: UInt, lpString1: CValuesRef<*>?, cchCount1: Int, lpString2: CValuesRef<*>?, cchCount2: Int, lpVersionInformation: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lParam: Long): Int = memScoped { CompareStringEx(lpLocaleName?.getPointer(this), dwCmpFlags, lpString1?.getPointer(this), cchCount1, lpString2?.getPointer(this), cchCount2, lpVersionInformation?.getPointer(this), lpReserved?.getPointer(this), lParam) }

fun CompareStringOrdinal(lpString1: CPointer<*>?, cchCount1: Int, lpString2: CPointer<*>?, cchCount2: Int, bIgnoreCase: Int): Int = proc(procs, 11, "KERNEL32.dll", "CompareStringOrdinal").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(lpString1), cchCount1, address(lpString2), cchCount2, bIgnoreCase)

fun CompareStringOrdinal(lpString1: CValuesRef<*>?, cchCount1: Int, lpString2: CValuesRef<*>?, cchCount2: Int, bIgnoreCase: Int): Int = memScoped { CompareStringOrdinal(lpString1?.getPointer(this), cchCount1, lpString2?.getPointer(this), cchCount2, bIgnoreCase) }

fun CompareStringW(Locale: UInt, dwCmpFlags: UInt, lpString1: CPointer<*>?, cchCount1: Int, lpString2: CPointer<*>?, cchCount2: Int): Int = proc(procs, 12, "KERNEL32.dll", "CompareStringW").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(Locale.toInt(), dwCmpFlags.toInt(), address(lpString1), cchCount1, address(lpString2), cchCount2)

fun CompareStringW(Locale: UInt, dwCmpFlags: UInt, lpString1: CValuesRef<*>?, cchCount1: Int, lpString2: CValuesRef<*>?, cchCount2: Int): Int = memScoped { CompareStringW(Locale, dwCmpFlags, lpString1?.getPointer(this), cchCount1, lpString2?.getPointer(this), cchCount2) }

fun FoldStringW(dwMapFlags: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 13, "KERNEL32.dll", "FoldStringW").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwMapFlags.toInt(), address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun FoldStringW(dwMapFlags: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { FoldStringW(dwMapFlags, lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun GetStringTypeExW(Locale: UInt, dwInfoType: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpCharType: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "GetStringTypeExW").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), dwInfoType.toInt(), address(lpSrcStr), cchSrc, address(lpCharType))

fun GetStringTypeExW(Locale: UInt, dwInfoType: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpCharType: CValuesRef<*>?): Int = memScoped { GetStringTypeExW(Locale, dwInfoType, lpSrcStr?.getPointer(this), cchSrc, lpCharType?.getPointer(this)) }

fun GetStringTypeW(dwInfoType: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpCharType: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "GetStringTypeW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dwInfoType.toInt(), address(lpSrcStr), cchSrc, address(lpCharType))

fun GetStringTypeW(dwInfoType: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpCharType: CValuesRef<*>?): Int = memScoped { GetStringTypeW(dwInfoType, lpSrcStr?.getPointer(this), cchSrc, lpCharType?.getPointer(this)) }

fun MultiByteToWideChar(CodePage: UInt, dwFlags: UInt, lpMultiByteStr: CPointer<*>?, cbMultiByte: Int, lpWideCharStr: CPointer<*>?, cchWideChar: Int): Int = proc(procs, 16, "KERNEL32.dll", "MultiByteToWideChar").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(CodePage.toInt(), dwFlags.toInt(), address(lpMultiByteStr), cbMultiByte, address(lpWideCharStr), cchWideChar)

fun MultiByteToWideChar(CodePage: UInt, dwFlags: UInt, lpMultiByteStr: CValuesRef<*>?, cbMultiByte: Int, lpWideCharStr: CValuesRef<*>?, cchWideChar: Int): Int = memScoped { MultiByteToWideChar(CodePage, dwFlags, lpMultiByteStr?.getPointer(this), cbMultiByte, lpWideCharStr?.getPointer(this), cchWideChar) }

fun WideCharToMultiByte(CodePage: UInt, dwFlags: UInt, lpWideCharStr: CPointer<*>?, cchWideChar: Int, lpMultiByteStr: CPointer<*>?, cbMultiByte: Int, lpDefaultChar: CPointer<*>?, lpUsedDefaultChar: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "WideCharToMultiByte").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(CodePage.toInt(), dwFlags.toInt(), address(lpWideCharStr), cchWideChar, address(lpMultiByteStr), cbMultiByte, address(lpDefaultChar), address(lpUsedDefaultChar))

fun WideCharToMultiByte(CodePage: UInt, dwFlags: UInt, lpWideCharStr: CValuesRef<*>?, cchWideChar: Int, lpMultiByteStr: CValuesRef<*>?, cbMultiByte: Int, lpDefaultChar: CValuesRef<*>?, lpUsedDefaultChar: CValuesRef<*>?): Int = memScoped { WideCharToMultiByte(CodePage, dwFlags, lpWideCharStr?.getPointer(this), cchWideChar, lpMultiByteStr?.getPointer(this), cbMultiByte, lpDefaultChar?.getPointer(this), lpUsedDefaultChar?.getPointer(this)) }

fun IsValidCodePage(CodePage: UInt): Int = proc(procs, 18, "KERNEL32.dll", "IsValidCodePage").toCPointer<CFunction<(Int) -> Int>>()!!(CodePage.toInt())

fun GetACP(): UInt = proc(procs, 19, "KERNEL32.dll", "GetACP").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetOEMCP(): UInt = proc(procs, 20, "KERNEL32.dll", "GetOEMCP").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetCPInfo(CodePage: UInt, lpCPInfo: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "GetCPInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(CodePage.toInt(), address(lpCPInfo))

fun GetCPInfo(CodePage: UInt, lpCPInfo: CValuesRef<*>?): Int = memScoped { GetCPInfo(CodePage, lpCPInfo?.getPointer(this)) }

fun GetCPInfoExA(CodePage: UInt, dwFlags: UInt, lpCPInfoEx: CPointer<*>?): Int = proc(procs, 22, "KERNEL32.dll", "GetCPInfoExA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(CodePage.toInt(), dwFlags.toInt(), address(lpCPInfoEx))

fun GetCPInfoExA(CodePage: UInt, dwFlags: UInt, lpCPInfoEx: CValuesRef<*>?): Int = memScoped { GetCPInfoExA(CodePage, dwFlags, lpCPInfoEx?.getPointer(this)) }

fun GetCPInfoExW(CodePage: UInt, dwFlags: UInt, lpCPInfoEx: CPointer<*>?): Int = proc(procs, 23, "KERNEL32.dll", "GetCPInfoExW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(CodePage.toInt(), dwFlags.toInt(), address(lpCPInfoEx))

fun GetCPInfoExW(CodePage: UInt, dwFlags: UInt, lpCPInfoEx: CValuesRef<*>?): Int = memScoped { GetCPInfoExW(CodePage, dwFlags, lpCPInfoEx?.getPointer(this)) }

fun CompareStringA(Locale: UInt, dwCmpFlags: UInt, lpString1: CPointer<*>?, cchCount1: Int, lpString2: CPointer<*>?, cchCount2: Int): Int = proc(procs, 24, "KERNEL32.dll", "CompareStringA").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(Locale.toInt(), dwCmpFlags.toInt(), address(lpString1), cchCount1, address(lpString2), cchCount2)

fun CompareStringA(Locale: UInt, dwCmpFlags: UInt, lpString1: CValuesRef<*>?, cchCount1: Int, lpString2: CValuesRef<*>?, cchCount2: Int): Int = memScoped { CompareStringA(Locale, dwCmpFlags, lpString1?.getPointer(this), cchCount1, lpString2?.getPointer(this), cchCount2) }

fun FindNLSString(Locale: UInt, dwFindNLSStringFlags: UInt, lpStringSource: CPointer<*>?, cchSource: Int, lpStringValue: CPointer<*>?, cchValue: Int, pcchFound: CPointer<*>?): Int = proc(procs, 25, "KERNEL32.dll", "FindNLSString").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), dwFindNLSStringFlags.toInt(), address(lpStringSource), cchSource, address(lpStringValue), cchValue, address(pcchFound))

fun FindNLSString(Locale: UInt, dwFindNLSStringFlags: UInt, lpStringSource: CValuesRef<*>?, cchSource: Int, lpStringValue: CValuesRef<*>?, cchValue: Int, pcchFound: CValuesRef<*>?): Int = memScoped { FindNLSString(Locale, dwFindNLSStringFlags, lpStringSource?.getPointer(this), cchSource, lpStringValue?.getPointer(this), cchValue, pcchFound?.getPointer(this)) }

fun LCMapStringW(Locale: UInt, dwMapFlags: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 26, "KERNEL32.dll", "LCMapStringW").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(Locale.toInt(), dwMapFlags.toInt(), address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun LCMapStringW(Locale: UInt, dwMapFlags: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { LCMapStringW(Locale, dwMapFlags, lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun LCMapStringA(Locale: UInt, dwMapFlags: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 27, "KERNEL32.dll", "LCMapStringA").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(Locale.toInt(), dwMapFlags.toInt(), address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun LCMapStringA(Locale: UInt, dwMapFlags: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { LCMapStringA(Locale, dwMapFlags, lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun GetLocaleInfoW(Locale: UInt, LCType: UInt, lpLCData: CPointer<*>?, cchData: Int): Int = proc(procs, 28, "KERNEL32.dll", "GetLocaleInfoW").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(Locale.toInt(), LCType.toInt(), address(lpLCData), cchData)

fun GetLocaleInfoW(Locale: UInt, LCType: UInt, lpLCData: CValuesRef<*>?, cchData: Int): Int = memScoped { GetLocaleInfoW(Locale, LCType, lpLCData?.getPointer(this), cchData) }

fun GetLocaleInfoA(Locale: UInt, LCType: UInt, lpLCData: CPointer<*>?, cchData: Int): Int = proc(procs, 29, "KERNEL32.dll", "GetLocaleInfoA").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(Locale.toInt(), LCType.toInt(), address(lpLCData), cchData)

fun GetLocaleInfoA(Locale: UInt, LCType: UInt, lpLCData: CValuesRef<*>?, cchData: Int): Int = memScoped { GetLocaleInfoA(Locale, LCType, lpLCData?.getPointer(this), cchData) }

fun SetLocaleInfoA(Locale: UInt, LCType: UInt, lpLCData: CPointer<*>?): Int = proc(procs, 30, "KERNEL32.dll", "SetLocaleInfoA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(Locale.toInt(), LCType.toInt(), address(lpLCData))

fun SetLocaleInfoA(Locale: UInt, LCType: UInt, lpLCData: CValuesRef<*>?): Int = memScoped { SetLocaleInfoA(Locale, LCType, lpLCData?.getPointer(this)) }

fun SetLocaleInfoW(Locale: UInt, LCType: UInt, lpLCData: CPointer<*>?): Int = proc(procs, 31, "KERNEL32.dll", "SetLocaleInfoW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(Locale.toInt(), LCType.toInt(), address(lpLCData))

fun SetLocaleInfoW(Locale: UInt, LCType: UInt, lpLCData: CValuesRef<*>?): Int = memScoped { SetLocaleInfoW(Locale, LCType, lpLCData?.getPointer(this)) }

fun GetCalendarInfoA(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CPointer<*>?, cchData: Int, lpValue: CPointer<*>?): Int = proc(procs, 32, "KERNEL32.dll", "GetCalendarInfoA").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), Calendar.toInt(), CalType.toInt(), address(lpCalData), cchData, address(lpValue))

fun GetCalendarInfoA(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CValuesRef<*>?, cchData: Int, lpValue: CValuesRef<*>?): Int = memScoped { GetCalendarInfoA(Locale, Calendar, CalType, lpCalData?.getPointer(this), cchData, lpValue?.getPointer(this)) }

fun GetCalendarInfoW(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CPointer<*>?, cchData: Int, lpValue: CPointer<*>?): Int = proc(procs, 33, "KERNEL32.dll", "GetCalendarInfoW").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), Calendar.toInt(), CalType.toInt(), address(lpCalData), cchData, address(lpValue))

fun GetCalendarInfoW(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CValuesRef<*>?, cchData: Int, lpValue: CValuesRef<*>?): Int = memScoped { GetCalendarInfoW(Locale, Calendar, CalType, lpCalData?.getPointer(this), cchData, lpValue?.getPointer(this)) }

fun SetCalendarInfoA(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CPointer<*>?): Int = proc(procs, 34, "KERNEL32.dll", "SetCalendarInfoA").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(Locale.toInt(), Calendar.toInt(), CalType.toInt(), address(lpCalData))

fun SetCalendarInfoA(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CValuesRef<*>?): Int = memScoped { SetCalendarInfoA(Locale, Calendar, CalType, lpCalData?.getPointer(this)) }

fun SetCalendarInfoW(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CPointer<*>?): Int = proc(procs, 35, "KERNEL32.dll", "SetCalendarInfoW").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(Locale.toInt(), Calendar.toInt(), CalType.toInt(), address(lpCalData))

fun SetCalendarInfoW(Locale: UInt, Calendar: UInt, CalType: UInt, lpCalData: CValuesRef<*>?): Int = memScoped { SetCalendarInfoW(Locale, Calendar, CalType, lpCalData?.getPointer(this)) }

fun IsDBCSLeadByte(TestChar: UByte): Int = proc(procs, 36, "KERNEL32.dll", "IsDBCSLeadByte").toCPointer<CFunction<(Int) -> Int>>()!!(TestChar.toInt())

fun IsDBCSLeadByteEx(CodePage: UInt, TestChar: UByte): Int = proc(procs, 37, "KERNEL32.dll", "IsDBCSLeadByteEx").toCPointer<CFunction<(Int, Int) -> Int>>()!!(CodePage.toInt(), TestChar.toInt())

fun LocaleNameToLCID(lpName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 38, "KERNEL32.dll", "LocaleNameToLCID").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpName), dwFlags.toInt()).toUInt()

fun LocaleNameToLCID(lpName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { LocaleNameToLCID(lpName?.getPointer(this), dwFlags) }

fun LCIDToLocaleName(Locale: UInt, lpName: CPointer<*>?, cchName: Int, dwFlags: UInt): Int = proc(procs, 39, "KERNEL32.dll", "LCIDToLocaleName").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(Locale.toInt(), address(lpName), cchName, dwFlags.toInt())

fun LCIDToLocaleName(Locale: UInt, lpName: CValuesRef<*>?, cchName: Int, dwFlags: UInt): Int = memScoped { LCIDToLocaleName(Locale, lpName?.getPointer(this), cchName, dwFlags) }

fun GetDurationFormat(Locale: UInt, dwFlags: UInt, lpDuration: CPointer<*>?, ullDuration: ULong, lpFormat: CPointer<*>?, lpDurationStr: CPointer<*>?, cchDuration: Int): Int = proc(procs, 40, "KERNEL32.dll", "GetDurationFormat").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpDuration), ullDuration.toLong(), address(lpFormat), address(lpDurationStr), cchDuration)

fun GetDurationFormat(Locale: UInt, dwFlags: UInt, lpDuration: CValuesRef<*>?, ullDuration: ULong, lpFormat: CValuesRef<*>?, lpDurationStr: CValuesRef<*>?, cchDuration: Int): Int = memScoped { GetDurationFormat(Locale, dwFlags, lpDuration?.getPointer(this), ullDuration, lpFormat?.getPointer(this), lpDurationStr?.getPointer(this), cchDuration) }

fun GetNumberFormatA(Locale: UInt, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpNumberStr: CPointer<*>?, cchNumber: Int): Int = proc(procs, 41, "KERNEL32.dll", "GetNumberFormatA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpNumberStr), cchNumber)

fun GetNumberFormatA(Locale: UInt, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpNumberStr: CValuesRef<*>?, cchNumber: Int): Int = memScoped { GetNumberFormatA(Locale, dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpNumberStr?.getPointer(this), cchNumber) }

fun GetNumberFormatW(Locale: UInt, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpNumberStr: CPointer<*>?, cchNumber: Int): Int = proc(procs, 42, "KERNEL32.dll", "GetNumberFormatW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpNumberStr), cchNumber)

fun GetNumberFormatW(Locale: UInt, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpNumberStr: CValuesRef<*>?, cchNumber: Int): Int = memScoped { GetNumberFormatW(Locale, dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpNumberStr?.getPointer(this), cchNumber) }

fun GetCurrencyFormatA(Locale: UInt, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpCurrencyStr: CPointer<*>?, cchCurrency: Int): Int = proc(procs, 43, "KERNEL32.dll", "GetCurrencyFormatA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpCurrencyStr), cchCurrency)

fun GetCurrencyFormatA(Locale: UInt, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpCurrencyStr: CValuesRef<*>?, cchCurrency: Int): Int = memScoped { GetCurrencyFormatA(Locale, dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpCurrencyStr?.getPointer(this), cchCurrency) }

fun GetCurrencyFormatW(Locale: UInt, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpCurrencyStr: CPointer<*>?, cchCurrency: Int): Int = proc(procs, 44, "KERNEL32.dll", "GetCurrencyFormatW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpCurrencyStr), cchCurrency)

fun GetCurrencyFormatW(Locale: UInt, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpCurrencyStr: CValuesRef<*>?, cchCurrency: Int): Int = memScoped { GetCurrencyFormatW(Locale, dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpCurrencyStr?.getPointer(this), cchCurrency) }

fun EnumCalendarInfoA(lpCalInfoEnumProc: CPointer<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = proc(procs, 45, "KERNEL32.dll", "EnumCalendarInfoA").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(lpCalInfoEnumProc), Locale.toInt(), Calendar.toInt(), CalType.toInt())

fun EnumCalendarInfoA(lpCalInfoEnumProc: CValuesRef<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = memScoped { EnumCalendarInfoA(lpCalInfoEnumProc?.getPointer(this), Locale, Calendar, CalType) }

fun EnumCalendarInfoW(lpCalInfoEnumProc: CPointer<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = proc(procs, 46, "KERNEL32.dll", "EnumCalendarInfoW").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(lpCalInfoEnumProc), Locale.toInt(), Calendar.toInt(), CalType.toInt())

fun EnumCalendarInfoW(lpCalInfoEnumProc: CValuesRef<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = memScoped { EnumCalendarInfoW(lpCalInfoEnumProc?.getPointer(this), Locale, Calendar, CalType) }

fun EnumCalendarInfoExA(lpCalInfoEnumProcEx: CPointer<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = proc(procs, 47, "KERNEL32.dll", "EnumCalendarInfoExA").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(lpCalInfoEnumProcEx), Locale.toInt(), Calendar.toInt(), CalType.toInt())

fun EnumCalendarInfoExA(lpCalInfoEnumProcEx: CValuesRef<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = memScoped { EnumCalendarInfoExA(lpCalInfoEnumProcEx?.getPointer(this), Locale, Calendar, CalType) }

fun EnumCalendarInfoExW(lpCalInfoEnumProcEx: CPointer<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = proc(procs, 48, "KERNEL32.dll", "EnumCalendarInfoExW").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(lpCalInfoEnumProcEx), Locale.toInt(), Calendar.toInt(), CalType.toInt())

fun EnumCalendarInfoExW(lpCalInfoEnumProcEx: CValuesRef<*>?, Locale: UInt, Calendar: UInt, CalType: UInt): Int = memScoped { EnumCalendarInfoExW(lpCalInfoEnumProcEx?.getPointer(this), Locale, Calendar, CalType) }

fun EnumTimeFormatsA(lpTimeFmtEnumProc: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 49, "KERNEL32.dll", "EnumTimeFormatsA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpTimeFmtEnumProc), Locale.toInt(), dwFlags.toInt())

fun EnumTimeFormatsA(lpTimeFmtEnumProc: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumTimeFormatsA(lpTimeFmtEnumProc?.getPointer(this), Locale, dwFlags) }

fun EnumTimeFormatsW(lpTimeFmtEnumProc: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 50, "KERNEL32.dll", "EnumTimeFormatsW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpTimeFmtEnumProc), Locale.toInt(), dwFlags.toInt())

fun EnumTimeFormatsW(lpTimeFmtEnumProc: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumTimeFormatsW(lpTimeFmtEnumProc?.getPointer(this), Locale, dwFlags) }

fun EnumDateFormatsA(lpDateFmtEnumProc: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 51, "KERNEL32.dll", "EnumDateFormatsA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpDateFmtEnumProc), Locale.toInt(), dwFlags.toInt())

fun EnumDateFormatsA(lpDateFmtEnumProc: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumDateFormatsA(lpDateFmtEnumProc?.getPointer(this), Locale, dwFlags) }

fun EnumDateFormatsW(lpDateFmtEnumProc: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 52, "KERNEL32.dll", "EnumDateFormatsW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpDateFmtEnumProc), Locale.toInt(), dwFlags.toInt())

fun EnumDateFormatsW(lpDateFmtEnumProc: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumDateFormatsW(lpDateFmtEnumProc?.getPointer(this), Locale, dwFlags) }

fun EnumDateFormatsExA(lpDateFmtEnumProcEx: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 53, "KERNEL32.dll", "EnumDateFormatsExA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpDateFmtEnumProcEx), Locale.toInt(), dwFlags.toInt())

fun EnumDateFormatsExA(lpDateFmtEnumProcEx: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumDateFormatsExA(lpDateFmtEnumProcEx?.getPointer(this), Locale, dwFlags) }

fun EnumDateFormatsExW(lpDateFmtEnumProcEx: CPointer<*>?, Locale: UInt, dwFlags: UInt): Int = proc(procs, 54, "KERNEL32.dll", "EnumDateFormatsExW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpDateFmtEnumProcEx), Locale.toInt(), dwFlags.toInt())

fun EnumDateFormatsExW(lpDateFmtEnumProcEx: CValuesRef<*>?, Locale: UInt, dwFlags: UInt): Int = memScoped { EnumDateFormatsExW(lpDateFmtEnumProcEx?.getPointer(this), Locale, dwFlags) }

fun IsValidLanguageGroup(LanguageGroup: UInt, dwFlags: UInt): Int = proc(procs, 55, "KERNEL32.dll", "IsValidLanguageGroup").toCPointer<CFunction<(Int, Int) -> Int>>()!!(LanguageGroup.toInt(), dwFlags.toInt())

fun GetNLSVersion(Function: UInt, Locale: UInt, lpVersionInformation: CPointer<*>?): Int = proc(procs, 56, "KERNEL32.dll", "GetNLSVersion").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(Function.toInt(), Locale.toInt(), address(lpVersionInformation))

fun GetNLSVersion(Function: UInt, Locale: UInt, lpVersionInformation: CValuesRef<*>?): Int = memScoped { GetNLSVersion(Function, Locale, lpVersionInformation?.getPointer(this)) }

fun IsValidLocale(Locale: UInt, dwFlags: UInt): Int = proc(procs, 57, "KERNEL32.dll", "IsValidLocale").toCPointer<CFunction<(Int, Int) -> Int>>()!!(Locale.toInt(), dwFlags.toInt())

fun GetGeoInfoA(Location: Int, GeoType: Int, lpGeoData: CPointer<*>?, cchData: Int, LangId: UShort): Int = proc(procs, 58, "KERNEL32.dll", "GetGeoInfoA").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(Location, GeoType, address(lpGeoData), cchData, LangId.toInt())

fun GetGeoInfoA(Location: Int, GeoType: Int, lpGeoData: CValuesRef<*>?, cchData: Int, LangId: UShort): Int = memScoped { GetGeoInfoA(Location, GeoType, lpGeoData?.getPointer(this), cchData, LangId) }

fun GetGeoInfoW(Location: Int, GeoType: Int, lpGeoData: CPointer<*>?, cchData: Int, LangId: UShort): Int = proc(procs, 59, "KERNEL32.dll", "GetGeoInfoW").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(Location, GeoType, address(lpGeoData), cchData, LangId.toInt())

fun GetGeoInfoW(Location: Int, GeoType: Int, lpGeoData: CValuesRef<*>?, cchData: Int, LangId: UShort): Int = memScoped { GetGeoInfoW(Location, GeoType, lpGeoData?.getPointer(this), cchData, LangId) }

fun GetGeoInfoEx(location: CPointer<*>?, geoType: Int, geoData: CPointer<*>?, geoDataCount: Int): Int = proc(procs, 60, "KERNEL32.dll", "GetGeoInfoEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(location), geoType, address(geoData), geoDataCount)

fun GetGeoInfoEx(location: CValuesRef<*>?, geoType: Int, geoData: CValuesRef<*>?, geoDataCount: Int): Int = memScoped { GetGeoInfoEx(location?.getPointer(this), geoType, geoData?.getPointer(this), geoDataCount) }

fun EnumSystemGeoID(GeoClass: UInt, ParentGeoId: Int, lpGeoEnumProc: CPointer<*>?): Int = proc(procs, 61, "KERNEL32.dll", "EnumSystemGeoID").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(GeoClass.toInt(), ParentGeoId, address(lpGeoEnumProc))

fun EnumSystemGeoID(GeoClass: UInt, ParentGeoId: Int, lpGeoEnumProc: CValuesRef<*>?): Int = memScoped { EnumSystemGeoID(GeoClass, ParentGeoId, lpGeoEnumProc?.getPointer(this)) }

fun EnumSystemGeoNames(geoClass: UInt, geoEnumProc: CPointer<*>?, data: Long): Int = proc(procs, 62, "KERNEL32.dll", "EnumSystemGeoNames").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(geoClass.toInt(), address(geoEnumProc), data)

fun EnumSystemGeoNames(geoClass: UInt, geoEnumProc: CValuesRef<*>?, data: Long): Int = memScoped { EnumSystemGeoNames(geoClass, geoEnumProc?.getPointer(this), data) }

fun GetUserGeoID(GeoClass: Int): Int = proc(procs, 63, "KERNEL32.dll", "GetUserGeoID").toCPointer<CFunction<(Int) -> Int>>()!!(GeoClass)

fun GetUserDefaultGeoName(geoName: CPointer<*>?, geoNameCount: Int): Int = proc(procs, 64, "KERNEL32.dll", "GetUserDefaultGeoName").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(geoName), geoNameCount)

fun GetUserDefaultGeoName(geoName: CValuesRef<*>?, geoNameCount: Int): Int = memScoped { GetUserDefaultGeoName(geoName?.getPointer(this), geoNameCount) }

fun SetUserGeoID(GeoId: Int): Int = proc(procs, 65, "KERNEL32.dll", "SetUserGeoID").toCPointer<CFunction<(Int) -> Int>>()!!(GeoId)

fun SetUserGeoName(geoName: CPointer<*>?): Int = proc(procs, 66, "KERNEL32.dll", "SetUserGeoName").toCPointer<CFunction<(Long) -> Int>>()!!(address(geoName))

fun SetUserGeoName(geoName: CValuesRef<*>?): Int = memScoped { SetUserGeoName(geoName?.getPointer(this)) }

fun ConvertDefaultLocale(Locale: UInt): UInt = proc(procs, 67, "KERNEL32.dll", "ConvertDefaultLocale").toCPointer<CFunction<(Int) -> Int>>()!!(Locale.toInt()).toUInt()

fun GetSystemDefaultUILanguage(): UShort = proc(procs, 68, "KERNEL32.dll", "GetSystemDefaultUILanguage").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetThreadLocale(): UInt = proc(procs, 69, "KERNEL32.dll", "GetThreadLocale").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetThreadLocale(Locale: UInt): Int = proc(procs, 70, "KERNEL32.dll", "SetThreadLocale").toCPointer<CFunction<(Int) -> Int>>()!!(Locale.toInt())

fun GetUserDefaultUILanguage(): UShort = proc(procs, 71, "KERNEL32.dll", "GetUserDefaultUILanguage").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetUserDefaultLangID(): UShort = proc(procs, 72, "KERNEL32.dll", "GetUserDefaultLangID").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetSystemDefaultLangID(): UShort = proc(procs, 73, "KERNEL32.dll", "GetSystemDefaultLangID").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetSystemDefaultLCID(): UInt = proc(procs, 74, "KERNEL32.dll", "GetSystemDefaultLCID").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetUserDefaultLCID(): UInt = proc(procs, 75, "KERNEL32.dll", "GetUserDefaultLCID").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetThreadUILanguage(LangId: UShort): UShort = proc(procs, 76, "KERNEL32.dll", "SetThreadUILanguage").toCPointer<CFunction<(Int) -> Int>>()!!(LangId.toInt()).toUShort()

fun GetThreadUILanguage(): UShort = proc(procs, 77, "KERNEL32.dll", "GetThreadUILanguage").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetProcessPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CPointer<*>?, pwszLanguagesBuffer: CPointer<*>?, pcchLanguagesBuffer: CPointer<*>?): Int = proc(procs, 78, "KERNEL32.dll", "GetProcessPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pulNumLanguages), address(pwszLanguagesBuffer), address(pcchLanguagesBuffer))

fun GetProcessPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CValuesRef<*>?, pwszLanguagesBuffer: CValuesRef<*>?, pcchLanguagesBuffer: CValuesRef<*>?): Int = memScoped { GetProcessPreferredUILanguages(dwFlags, pulNumLanguages?.getPointer(this), pwszLanguagesBuffer?.getPointer(this), pcchLanguagesBuffer?.getPointer(this)) }

fun SetProcessPreferredUILanguages(dwFlags: UInt, pwszLanguagesBuffer: CPointer<*>?, pulNumLanguages: CPointer<*>?): Int = proc(procs, 79, "KERNEL32.dll", "SetProcessPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pwszLanguagesBuffer), address(pulNumLanguages))

fun SetProcessPreferredUILanguages(dwFlags: UInt, pwszLanguagesBuffer: CValuesRef<*>?, pulNumLanguages: CValuesRef<*>?): Int = memScoped { SetProcessPreferredUILanguages(dwFlags, pwszLanguagesBuffer?.getPointer(this), pulNumLanguages?.getPointer(this)) }

fun GetUserPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CPointer<*>?, pwszLanguagesBuffer: CPointer<*>?, pcchLanguagesBuffer: CPointer<*>?): Int = proc(procs, 80, "KERNEL32.dll", "GetUserPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pulNumLanguages), address(pwszLanguagesBuffer), address(pcchLanguagesBuffer))

fun GetUserPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CValuesRef<*>?, pwszLanguagesBuffer: CValuesRef<*>?, pcchLanguagesBuffer: CValuesRef<*>?): Int = memScoped { GetUserPreferredUILanguages(dwFlags, pulNumLanguages?.getPointer(this), pwszLanguagesBuffer?.getPointer(this), pcchLanguagesBuffer?.getPointer(this)) }

fun GetSystemPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CPointer<*>?, pwszLanguagesBuffer: CPointer<*>?, pcchLanguagesBuffer: CPointer<*>?): Int = proc(procs, 81, "KERNEL32.dll", "GetSystemPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pulNumLanguages), address(pwszLanguagesBuffer), address(pcchLanguagesBuffer))

fun GetSystemPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CValuesRef<*>?, pwszLanguagesBuffer: CValuesRef<*>?, pcchLanguagesBuffer: CValuesRef<*>?): Int = memScoped { GetSystemPreferredUILanguages(dwFlags, pulNumLanguages?.getPointer(this), pwszLanguagesBuffer?.getPointer(this), pcchLanguagesBuffer?.getPointer(this)) }

fun GetThreadPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CPointer<*>?, pwszLanguagesBuffer: CPointer<*>?, pcchLanguagesBuffer: CPointer<*>?): Int = proc(procs, 82, "KERNEL32.dll", "GetThreadPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pulNumLanguages), address(pwszLanguagesBuffer), address(pcchLanguagesBuffer))

fun GetThreadPreferredUILanguages(dwFlags: UInt, pulNumLanguages: CValuesRef<*>?, pwszLanguagesBuffer: CValuesRef<*>?, pcchLanguagesBuffer: CValuesRef<*>?): Int = memScoped { GetThreadPreferredUILanguages(dwFlags, pulNumLanguages?.getPointer(this), pwszLanguagesBuffer?.getPointer(this), pcchLanguagesBuffer?.getPointer(this)) }

fun SetThreadPreferredUILanguages(dwFlags: UInt, pwszLanguagesBuffer: CPointer<*>?, pulNumLanguages: CPointer<*>?): Int = proc(procs, 83, "KERNEL32.dll", "SetThreadPreferredUILanguages").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pwszLanguagesBuffer), address(pulNumLanguages))

fun SetThreadPreferredUILanguages(dwFlags: UInt, pwszLanguagesBuffer: CValuesRef<*>?, pulNumLanguages: CValuesRef<*>?): Int = memScoped { SetThreadPreferredUILanguages(dwFlags, pwszLanguagesBuffer?.getPointer(this), pulNumLanguages?.getPointer(this)) }

fun GetFileMUIInfo(dwFlags: UInt, pcwszFilePath: CPointer<*>?, pFileMUIInfo: CPointer<*>?, pcbFileMUIInfo: CPointer<*>?): Int = proc(procs, 84, "KERNEL32.dll", "GetFileMUIInfo").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pcwszFilePath), address(pFileMUIInfo), address(pcbFileMUIInfo))

fun GetFileMUIInfo(dwFlags: UInt, pcwszFilePath: CValuesRef<*>?, pFileMUIInfo: CValuesRef<*>?, pcbFileMUIInfo: CValuesRef<*>?): Int = memScoped { GetFileMUIInfo(dwFlags, pcwszFilePath?.getPointer(this), pFileMUIInfo?.getPointer(this), pcbFileMUIInfo?.getPointer(this)) }

fun GetFileMUIPath(dwFlags: UInt, pcwszFilePath: CPointer<*>?, pwszLanguage: CPointer<*>?, pcchLanguage: CPointer<*>?, pwszFileMUIPath: CPointer<*>?, pcchFileMUIPath: CPointer<*>?, pululEnumerator: CPointer<*>?): Int = proc(procs, 85, "KERNEL32.dll", "GetFileMUIPath").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pcwszFilePath), address(pwszLanguage), address(pcchLanguage), address(pwszFileMUIPath), address(pcchFileMUIPath), address(pululEnumerator))

fun GetFileMUIPath(dwFlags: UInt, pcwszFilePath: CValuesRef<*>?, pwszLanguage: CValuesRef<*>?, pcchLanguage: CValuesRef<*>?, pwszFileMUIPath: CValuesRef<*>?, pcchFileMUIPath: CValuesRef<*>?, pululEnumerator: CValuesRef<*>?): Int = memScoped { GetFileMUIPath(dwFlags, pcwszFilePath?.getPointer(this), pwszLanguage?.getPointer(this), pcchLanguage?.getPointer(this), pwszFileMUIPath?.getPointer(this), pcchFileMUIPath?.getPointer(this), pululEnumerator?.getPointer(this)) }

fun GetUILanguageInfo(dwFlags: UInt, pwmszLanguage: CPointer<*>?, pwszFallbackLanguages: CPointer<*>?, pcchFallbackLanguages: CPointer<*>?, pAttributes: CPointer<*>?): Int = proc(procs, 86, "KERNEL32.dll", "GetUILanguageInfo").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pwmszLanguage), address(pwszFallbackLanguages), address(pcchFallbackLanguages), address(pAttributes))

fun GetUILanguageInfo(dwFlags: UInt, pwmszLanguage: CValuesRef<*>?, pwszFallbackLanguages: CValuesRef<*>?, pcchFallbackLanguages: CValuesRef<*>?, pAttributes: CValuesRef<*>?): Int = memScoped { GetUILanguageInfo(dwFlags, pwmszLanguage?.getPointer(this), pwszFallbackLanguages?.getPointer(this), pcchFallbackLanguages?.getPointer(this), pAttributes?.getPointer(this)) }

fun SetThreadPreferredUILanguages2(flags: UInt, languages: CPointer<*>?, numLanguagesSet: CPointer<*>?, snapshot: CPointer<*>?): Int = proc(procs, 87, "KERNEL32.dll", "SetThreadPreferredUILanguages2").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(languages), address(numLanguagesSet), address(snapshot))

fun SetThreadPreferredUILanguages2(flags: UInt, languages: CValuesRef<*>?, numLanguagesSet: CValuesRef<*>?, snapshot: CValuesRef<*>?): Int = memScoped { SetThreadPreferredUILanguages2(flags, languages?.getPointer(this), numLanguagesSet?.getPointer(this), snapshot?.getPointer(this)) }

fun RestoreThreadPreferredUILanguages(snapshot: CPointer<*>?): Unit = proc(procs, 88, "KERNEL32.dll", "RestoreThreadPreferredUILanguages").toCPointer<CFunction<(Long) -> Unit>>()!!(address(snapshot))

fun RestoreThreadPreferredUILanguages(snapshot: CValuesRef<*>?): Unit = memScoped { RestoreThreadPreferredUILanguages(snapshot?.getPointer(this)) }

fun NotifyUILanguageChange(dwFlags: UInt, pcwstrNewLanguage: CPointer<*>?, pcwstrPreviousLanguage: CPointer<*>?, dwReserved: UInt, pdwStatusRtrn: CPointer<*>?): Int = proc(procs, 89, "KERNEL32.dll", "NotifyUILanguageChange").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(pcwstrNewLanguage), address(pcwstrPreviousLanguage), dwReserved.toInt(), address(pdwStatusRtrn))

fun NotifyUILanguageChange(dwFlags: UInt, pcwstrNewLanguage: CValuesRef<*>?, pcwstrPreviousLanguage: CValuesRef<*>?, dwReserved: UInt, pdwStatusRtrn: CValuesRef<*>?): Int = memScoped { NotifyUILanguageChange(dwFlags, pcwstrNewLanguage?.getPointer(this), pcwstrPreviousLanguage?.getPointer(this), dwReserved, pdwStatusRtrn?.getPointer(this)) }

fun GetStringTypeExA(Locale: UInt, dwInfoType: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpCharType: CPointer<*>?): Int = proc(procs, 90, "KERNEL32.dll", "GetStringTypeExA").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), dwInfoType.toInt(), address(lpSrcStr), cchSrc, address(lpCharType))

fun GetStringTypeExA(Locale: UInt, dwInfoType: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpCharType: CValuesRef<*>?): Int = memScoped { GetStringTypeExA(Locale, dwInfoType, lpSrcStr?.getPointer(this), cchSrc, lpCharType?.getPointer(this)) }

fun GetStringTypeA(Locale: UInt, dwInfoType: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpCharType: CPointer<*>?): Int = proc(procs, 91, "KERNEL32.dll", "GetStringTypeA").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Int>>()!!(Locale.toInt(), dwInfoType.toInt(), address(lpSrcStr), cchSrc, address(lpCharType))

fun GetStringTypeA(Locale: UInt, dwInfoType: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpCharType: CValuesRef<*>?): Int = memScoped { GetStringTypeA(Locale, dwInfoType, lpSrcStr?.getPointer(this), cchSrc, lpCharType?.getPointer(this)) }

fun FoldStringA(dwMapFlags: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int): Int = proc(procs, 92, "KERNEL32.dll", "FoldStringA").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwMapFlags.toInt(), address(lpSrcStr), cchSrc, address(lpDestStr), cchDest)

fun FoldStringA(dwMapFlags: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int): Int = memScoped { FoldStringA(dwMapFlags, lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest) }

fun EnumSystemLocalesA(lpLocaleEnumProc: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 93, "KERNEL32.dll", "EnumSystemLocalesA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpLocaleEnumProc), dwFlags.toInt())

fun EnumSystemLocalesA(lpLocaleEnumProc: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumSystemLocalesA(lpLocaleEnumProc?.getPointer(this), dwFlags) }

fun EnumSystemLocalesW(lpLocaleEnumProc: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 94, "KERNEL32.dll", "EnumSystemLocalesW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpLocaleEnumProc), dwFlags.toInt())

fun EnumSystemLocalesW(lpLocaleEnumProc: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumSystemLocalesW(lpLocaleEnumProc?.getPointer(this), dwFlags) }

fun EnumSystemLanguageGroupsA(lpLanguageGroupEnumProc: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 95, "KERNEL32.dll", "EnumSystemLanguageGroupsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpLanguageGroupEnumProc), dwFlags.toInt(), lParam)

fun EnumSystemLanguageGroupsA(lpLanguageGroupEnumProc: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumSystemLanguageGroupsA(lpLanguageGroupEnumProc?.getPointer(this), dwFlags, lParam) }

fun EnumSystemLanguageGroupsW(lpLanguageGroupEnumProc: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 96, "KERNEL32.dll", "EnumSystemLanguageGroupsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpLanguageGroupEnumProc), dwFlags.toInt(), lParam)

fun EnumSystemLanguageGroupsW(lpLanguageGroupEnumProc: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumSystemLanguageGroupsW(lpLanguageGroupEnumProc?.getPointer(this), dwFlags, lParam) }

fun EnumLanguageGroupLocalesA(lpLangGroupLocaleEnumProc: CPointer<*>?, LanguageGroup: UInt, dwFlags: UInt, lParam: Long): Int = proc(procs, 97, "KERNEL32.dll", "EnumLanguageGroupLocalesA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpLangGroupLocaleEnumProc), LanguageGroup.toInt(), dwFlags.toInt(), lParam)

fun EnumLanguageGroupLocalesA(lpLangGroupLocaleEnumProc: CValuesRef<*>?, LanguageGroup: UInt, dwFlags: UInt, lParam: Long): Int = memScoped { EnumLanguageGroupLocalesA(lpLangGroupLocaleEnumProc?.getPointer(this), LanguageGroup, dwFlags, lParam) }

fun EnumLanguageGroupLocalesW(lpLangGroupLocaleEnumProc: CPointer<*>?, LanguageGroup: UInt, dwFlags: UInt, lParam: Long): Int = proc(procs, 98, "KERNEL32.dll", "EnumLanguageGroupLocalesW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpLangGroupLocaleEnumProc), LanguageGroup.toInt(), dwFlags.toInt(), lParam)

fun EnumLanguageGroupLocalesW(lpLangGroupLocaleEnumProc: CValuesRef<*>?, LanguageGroup: UInt, dwFlags: UInt, lParam: Long): Int = memScoped { EnumLanguageGroupLocalesW(lpLangGroupLocaleEnumProc?.getPointer(this), LanguageGroup, dwFlags, lParam) }

fun EnumUILanguagesA(lpUILanguageEnumProc: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 99, "KERNEL32.dll", "EnumUILanguagesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpUILanguageEnumProc), dwFlags.toInt(), lParam)

fun EnumUILanguagesA(lpUILanguageEnumProc: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumUILanguagesA(lpUILanguageEnumProc?.getPointer(this), dwFlags, lParam) }

fun EnumUILanguagesW(lpUILanguageEnumProc: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 100, "KERNEL32.dll", "EnumUILanguagesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpUILanguageEnumProc), dwFlags.toInt(), lParam)

fun EnumUILanguagesW(lpUILanguageEnumProc: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumUILanguagesW(lpUILanguageEnumProc?.getPointer(this), dwFlags, lParam) }

fun EnumSystemCodePagesA(lpCodePageEnumProc: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 101, "KERNEL32.dll", "EnumSystemCodePagesA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCodePageEnumProc), dwFlags.toInt())

fun EnumSystemCodePagesA(lpCodePageEnumProc: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumSystemCodePagesA(lpCodePageEnumProc?.getPointer(this), dwFlags) }

fun EnumSystemCodePagesW(lpCodePageEnumProc: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 102, "KERNEL32.dll", "EnumSystemCodePagesW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCodePageEnumProc), dwFlags.toInt())

fun EnumSystemCodePagesW(lpCodePageEnumProc: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumSystemCodePagesW(lpCodePageEnumProc?.getPointer(this), dwFlags) }

fun IdnToAscii(dwFlags: UInt, lpUnicodeCharStr: CPointer<*>?, cchUnicodeChar: Int, lpASCIICharStr: CPointer<*>?, cchASCIIChar: Int): Int = proc(procs, 103, "NORMALIZ.dll", "IdnToAscii").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpUnicodeCharStr), cchUnicodeChar, address(lpASCIICharStr), cchASCIIChar)

fun IdnToAscii(dwFlags: UInt, lpUnicodeCharStr: CValuesRef<*>?, cchUnicodeChar: Int, lpASCIICharStr: CValuesRef<*>?, cchASCIIChar: Int): Int = memScoped { IdnToAscii(dwFlags, lpUnicodeCharStr?.getPointer(this), cchUnicodeChar, lpASCIICharStr?.getPointer(this), cchASCIIChar) }

fun IdnToUnicode(dwFlags: UInt, lpASCIICharStr: CPointer<*>?, cchASCIIChar: Int, lpUnicodeCharStr: CPointer<*>?, cchUnicodeChar: Int): Int = proc(procs, 104, "NORMALIZ.dll", "IdnToUnicode").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpASCIICharStr), cchASCIIChar, address(lpUnicodeCharStr), cchUnicodeChar)

fun IdnToUnicode(dwFlags: UInt, lpASCIICharStr: CValuesRef<*>?, cchASCIIChar: Int, lpUnicodeCharStr: CValuesRef<*>?, cchUnicodeChar: Int): Int = memScoped { IdnToUnicode(dwFlags, lpASCIICharStr?.getPointer(this), cchASCIIChar, lpUnicodeCharStr?.getPointer(this), cchUnicodeChar) }

fun IdnToNameprepUnicode(dwFlags: UInt, lpUnicodeCharStr: CPointer<*>?, cchUnicodeChar: Int, lpNameprepCharStr: CPointer<*>?, cchNameprepChar: Int): Int = proc(procs, 105, "KERNEL32.dll", "IdnToNameprepUnicode").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpUnicodeCharStr), cchUnicodeChar, address(lpNameprepCharStr), cchNameprepChar)

fun IdnToNameprepUnicode(dwFlags: UInt, lpUnicodeCharStr: CValuesRef<*>?, cchUnicodeChar: Int, lpNameprepCharStr: CValuesRef<*>?, cchNameprepChar: Int): Int = memScoped { IdnToNameprepUnicode(dwFlags, lpUnicodeCharStr?.getPointer(this), cchUnicodeChar, lpNameprepCharStr?.getPointer(this), cchNameprepChar) }

fun NormalizeString(NormForm: Int, lpSrcString: CPointer<*>?, cwSrcLength: Int, lpDstString: CPointer<*>?, cwDstLength: Int): Int = proc(procs, 106, "KERNEL32.dll", "NormalizeString").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(NormForm, address(lpSrcString), cwSrcLength, address(lpDstString), cwDstLength)

fun NormalizeString(NormForm: Int, lpSrcString: CValuesRef<*>?, cwSrcLength: Int, lpDstString: CValuesRef<*>?, cwDstLength: Int): Int = memScoped { NormalizeString(NormForm, lpSrcString?.getPointer(this), cwSrcLength, lpDstString?.getPointer(this), cwDstLength) }

fun IsNormalizedString(NormForm: Int, lpString: CPointer<*>?, cwLength: Int): Int = proc(procs, 107, "KERNEL32.dll", "IsNormalizedString").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(NormForm, address(lpString), cwLength)

fun IsNormalizedString(NormForm: Int, lpString: CValuesRef<*>?, cwLength: Int): Int = memScoped { IsNormalizedString(NormForm, lpString?.getPointer(this), cwLength) }

fun VerifyScripts(dwFlags: UInt, lpLocaleScripts: CPointer<*>?, cchLocaleScripts: Int, lpTestScripts: CPointer<*>?, cchTestScripts: Int): Int = proc(procs, 108, "KERNEL32.dll", "VerifyScripts").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpLocaleScripts), cchLocaleScripts, address(lpTestScripts), cchTestScripts)

fun VerifyScripts(dwFlags: UInt, lpLocaleScripts: CValuesRef<*>?, cchLocaleScripts: Int, lpTestScripts: CValuesRef<*>?, cchTestScripts: Int): Int = memScoped { VerifyScripts(dwFlags, lpLocaleScripts?.getPointer(this), cchLocaleScripts, lpTestScripts?.getPointer(this), cchTestScripts) }

fun GetStringScripts(dwFlags: UInt, lpString: CPointer<*>?, cchString: Int, lpScripts: CPointer<*>?, cchScripts: Int): Int = proc(procs, 109, "KERNEL32.dll", "GetStringScripts").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpString), cchString, address(lpScripts), cchScripts)

fun GetStringScripts(dwFlags: UInt, lpString: CValuesRef<*>?, cchString: Int, lpScripts: CValuesRef<*>?, cchScripts: Int): Int = memScoped { GetStringScripts(dwFlags, lpString?.getPointer(this), cchString, lpScripts?.getPointer(this), cchScripts) }

fun GetLocaleInfoEx(lpLocaleName: CPointer<*>?, LCType: UInt, lpLCData: CPointer<*>?, cchData: Int): Int = proc(procs, 110, "KERNEL32.dll", "GetLocaleInfoEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpLocaleName), LCType.toInt(), address(lpLCData), cchData)

fun GetLocaleInfoEx(lpLocaleName: CValuesRef<*>?, LCType: UInt, lpLCData: CValuesRef<*>?, cchData: Int): Int = memScoped { GetLocaleInfoEx(lpLocaleName?.getPointer(this), LCType, lpLCData?.getPointer(this), cchData) }

fun GetCalendarInfoEx(lpLocaleName: CPointer<*>?, Calendar: UInt, lpReserved: CPointer<*>?, CalType: UInt, lpCalData: CPointer<*>?, cchData: Int, lpValue: CPointer<*>?): Int = proc(procs, 111, "KERNEL32.dll", "GetCalendarInfoEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(lpLocaleName), Calendar.toInt(), address(lpReserved), CalType.toInt(), address(lpCalData), cchData, address(lpValue))

fun GetCalendarInfoEx(lpLocaleName: CValuesRef<*>?, Calendar: UInt, lpReserved: CValuesRef<*>?, CalType: UInt, lpCalData: CValuesRef<*>?, cchData: Int, lpValue: CValuesRef<*>?): Int = memScoped { GetCalendarInfoEx(lpLocaleName?.getPointer(this), Calendar, lpReserved?.getPointer(this), CalType, lpCalData?.getPointer(this), cchData, lpValue?.getPointer(this)) }

fun GetNumberFormatEx(lpLocaleName: CPointer<*>?, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpNumberStr: CPointer<*>?, cchNumber: Int): Int = proc(procs, 112, "KERNEL32.dll", "GetNumberFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(lpLocaleName), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpNumberStr), cchNumber)

fun GetNumberFormatEx(lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpNumberStr: CValuesRef<*>?, cchNumber: Int): Int = memScoped { GetNumberFormatEx(lpLocaleName?.getPointer(this), dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpNumberStr?.getPointer(this), cchNumber) }

fun GetCurrencyFormatEx(lpLocaleName: CPointer<*>?, dwFlags: UInt, lpValue: CPointer<*>?, lpFormat: CPointer<*>?, lpCurrencyStr: CPointer<*>?, cchCurrency: Int): Int = proc(procs, 113, "KERNEL32.dll", "GetCurrencyFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(lpLocaleName), dwFlags.toInt(), address(lpValue), address(lpFormat), address(lpCurrencyStr), cchCurrency)

fun GetCurrencyFormatEx(lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lpValue: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpCurrencyStr: CValuesRef<*>?, cchCurrency: Int): Int = memScoped { GetCurrencyFormatEx(lpLocaleName?.getPointer(this), dwFlags, lpValue?.getPointer(this), lpFormat?.getPointer(this), lpCurrencyStr?.getPointer(this), cchCurrency) }

fun GetUserDefaultLocaleName(lpLocaleName: CPointer<*>?, cchLocaleName: Int): Int = proc(procs, 114, "KERNEL32.dll", "GetUserDefaultLocaleName").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpLocaleName), cchLocaleName)

fun GetUserDefaultLocaleName(lpLocaleName: CValuesRef<*>?, cchLocaleName: Int): Int = memScoped { GetUserDefaultLocaleName(lpLocaleName?.getPointer(this), cchLocaleName) }

fun GetSystemDefaultLocaleName(lpLocaleName: CPointer<*>?, cchLocaleName: Int): Int = proc(procs, 115, "KERNEL32.dll", "GetSystemDefaultLocaleName").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpLocaleName), cchLocaleName)

fun GetSystemDefaultLocaleName(lpLocaleName: CValuesRef<*>?, cchLocaleName: Int): Int = memScoped { GetSystemDefaultLocaleName(lpLocaleName?.getPointer(this), cchLocaleName) }

fun IsNLSDefinedString(Function: UInt, dwFlags: UInt, lpVersionInformation: CPointer<*>?, lpString: CPointer<*>?, cchStr: Int): Int = proc(procs, 116, "KERNEL32.dll", "IsNLSDefinedString").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Int>>()!!(Function.toInt(), dwFlags.toInt(), address(lpVersionInformation), address(lpString), cchStr)

fun IsNLSDefinedString(Function: UInt, dwFlags: UInt, lpVersionInformation: CValuesRef<*>?, lpString: CValuesRef<*>?, cchStr: Int): Int = memScoped { IsNLSDefinedString(Function, dwFlags, lpVersionInformation?.getPointer(this), lpString?.getPointer(this), cchStr) }

fun GetNLSVersionEx(function: UInt, lpLocaleName: CPointer<*>?, lpVersionInformation: CPointer<*>?): Int = proc(procs, 117, "KERNEL32.dll", "GetNLSVersionEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(function.toInt(), address(lpLocaleName), address(lpVersionInformation))

fun GetNLSVersionEx(function: UInt, lpLocaleName: CValuesRef<*>?, lpVersionInformation: CValuesRef<*>?): Int = memScoped { GetNLSVersionEx(function, lpLocaleName?.getPointer(this), lpVersionInformation?.getPointer(this)) }

fun IsValidNLSVersion(function: UInt, lpLocaleName: CPointer<*>?, lpVersionInformation: CPointer<*>?): UInt = proc(procs, 118, "KERNEL32.dll", "IsValidNLSVersion").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(function.toInt(), address(lpLocaleName), address(lpVersionInformation)).toUInt()

fun IsValidNLSVersion(function: UInt, lpLocaleName: CValuesRef<*>?, lpVersionInformation: CValuesRef<*>?): UInt = memScoped { IsValidNLSVersion(function, lpLocaleName?.getPointer(this), lpVersionInformation?.getPointer(this)) }

fun FindNLSStringEx(lpLocaleName: CPointer<*>?, dwFindNLSStringFlags: UInt, lpStringSource: CPointer<*>?, cchSource: Int, lpStringValue: CPointer<*>?, cchValue: Int, pcchFound: CPointer<*>?, lpVersionInformation: CPointer<*>?, lpReserved: CPointer<*>?, sortHandle: Long): Int = proc(procs, 119, "KERNEL32.dll", "FindNLSStringEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(lpLocaleName), dwFindNLSStringFlags.toInt(), address(lpStringSource), cchSource, address(lpStringValue), cchValue, address(pcchFound), address(lpVersionInformation), address(lpReserved), sortHandle)

fun FindNLSStringEx(lpLocaleName: CValuesRef<*>?, dwFindNLSStringFlags: UInt, lpStringSource: CValuesRef<*>?, cchSource: Int, lpStringValue: CValuesRef<*>?, cchValue: Int, pcchFound: CValuesRef<*>?, lpVersionInformation: CValuesRef<*>?, lpReserved: CValuesRef<*>?, sortHandle: Long): Int = memScoped { FindNLSStringEx(lpLocaleName?.getPointer(this), dwFindNLSStringFlags, lpStringSource?.getPointer(this), cchSource, lpStringValue?.getPointer(this), cchValue, pcchFound?.getPointer(this), lpVersionInformation?.getPointer(this), lpReserved?.getPointer(this), sortHandle) }

fun LCMapStringEx(lpLocaleName: CPointer<*>?, dwMapFlags: UInt, lpSrcStr: CPointer<*>?, cchSrc: Int, lpDestStr: CPointer<*>?, cchDest: Int, lpVersionInformation: CPointer<*>?, lpReserved: CPointer<*>?, sortHandle: Long): Int = proc(procs, 120, "KERNEL32.dll", "LCMapStringEx").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(lpLocaleName), dwMapFlags.toInt(), address(lpSrcStr), cchSrc, address(lpDestStr), cchDest, address(lpVersionInformation), address(lpReserved), sortHandle)

fun LCMapStringEx(lpLocaleName: CValuesRef<*>?, dwMapFlags: UInt, lpSrcStr: CValuesRef<*>?, cchSrc: Int, lpDestStr: CValuesRef<*>?, cchDest: Int, lpVersionInformation: CValuesRef<*>?, lpReserved: CValuesRef<*>?, sortHandle: Long): Int = memScoped { LCMapStringEx(lpLocaleName?.getPointer(this), dwMapFlags, lpSrcStr?.getPointer(this), cchSrc, lpDestStr?.getPointer(this), cchDest, lpVersionInformation?.getPointer(this), lpReserved?.getPointer(this), sortHandle) }

fun IsValidLocaleName(lpLocaleName: CPointer<*>?): Int = proc(procs, 121, "KERNEL32.dll", "IsValidLocaleName").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpLocaleName))

fun IsValidLocaleName(lpLocaleName: CValuesRef<*>?): Int = memScoped { IsValidLocaleName(lpLocaleName?.getPointer(this)) }

fun EnumCalendarInfoExEx(pCalInfoEnumProcExEx: CPointer<*>?, lpLocaleName: CPointer<*>?, Calendar: UInt, lpReserved: CPointer<*>?, CalType: UInt, lParam: Long): Int = proc(procs, 122, "KERNEL32.dll", "EnumCalendarInfoExEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pCalInfoEnumProcExEx), address(lpLocaleName), Calendar.toInt(), address(lpReserved), CalType.toInt(), lParam)

fun EnumCalendarInfoExEx(pCalInfoEnumProcExEx: CValuesRef<*>?, lpLocaleName: CValuesRef<*>?, Calendar: UInt, lpReserved: CValuesRef<*>?, CalType: UInt, lParam: Long): Int = memScoped { EnumCalendarInfoExEx(pCalInfoEnumProcExEx?.getPointer(this), lpLocaleName?.getPointer(this), Calendar, lpReserved?.getPointer(this), CalType, lParam) }

fun EnumDateFormatsExEx(lpDateFmtEnumProcExEx: CPointer<*>?, lpLocaleName: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 123, "KERNEL32.dll", "EnumDateFormatsExEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpDateFmtEnumProcExEx), address(lpLocaleName), dwFlags.toInt(), lParam)

fun EnumDateFormatsExEx(lpDateFmtEnumProcExEx: CValuesRef<*>?, lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumDateFormatsExEx(lpDateFmtEnumProcExEx?.getPointer(this), lpLocaleName?.getPointer(this), dwFlags, lParam) }

fun EnumTimeFormatsEx(lpTimeFmtEnumProcEx: CPointer<*>?, lpLocaleName: CPointer<*>?, dwFlags: UInt, lParam: Long): Int = proc(procs, 124, "KERNEL32.dll", "EnumTimeFormatsEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpTimeFmtEnumProcEx), address(lpLocaleName), dwFlags.toInt(), lParam)

fun EnumTimeFormatsEx(lpTimeFmtEnumProcEx: CValuesRef<*>?, lpLocaleName: CValuesRef<*>?, dwFlags: UInt, lParam: Long): Int = memScoped { EnumTimeFormatsEx(lpTimeFmtEnumProcEx?.getPointer(this), lpLocaleName?.getPointer(this), dwFlags, lParam) }

fun EnumSystemLocalesEx(lpLocaleEnumProcEx: CPointer<*>?, dwFlags: UInt, lParam: Long, lpReserved: CPointer<*>?): Int = proc(procs, 125, "KERNEL32.dll", "EnumSystemLocalesEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpLocaleEnumProcEx), dwFlags.toInt(), lParam, address(lpReserved))

fun EnumSystemLocalesEx(lpLocaleEnumProcEx: CValuesRef<*>?, dwFlags: UInt, lParam: Long, lpReserved: CValuesRef<*>?): Int = memScoped { EnumSystemLocalesEx(lpLocaleEnumProcEx?.getPointer(this), dwFlags, lParam, lpReserved?.getPointer(this)) }

fun ResolveLocaleName(lpNameToResolve: CPointer<*>?, lpLocaleName: CPointer<*>?, cchLocaleName: Int): Int = proc(procs, 126, "KERNEL32.dll", "ResolveLocaleName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpNameToResolve), address(lpLocaleName), cchLocaleName)

fun ResolveLocaleName(lpNameToResolve: CValuesRef<*>?, lpLocaleName: CValuesRef<*>?, cchLocaleName: Int): Int = memScoped { ResolveLocaleName(lpNameToResolve?.getPointer(this), lpLocaleName?.getPointer(this), cchLocaleName) }

fun MappingGetServices(pOptions: CPointer<*>?, prgServices: CPointer<*>?, pdwServicesCount: CPointer<*>?): Int = proc(procs, 127, "elscore.dll", "MappingGetServices").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pOptions), address(prgServices), address(pdwServicesCount))

fun MappingGetServices(pOptions: CValuesRef<*>?, prgServices: CValuesRef<*>?, pdwServicesCount: CValuesRef<*>?): Int = memScoped { MappingGetServices(pOptions?.getPointer(this), prgServices?.getPointer(this), pdwServicesCount?.getPointer(this)) }

fun MappingFreeServices(pServiceInfo: CPointer<*>?): Int = proc(procs, 128, "elscore.dll", "MappingFreeServices").toCPointer<CFunction<(Long) -> Int>>()!!(address(pServiceInfo))

fun MappingFreeServices(pServiceInfo: CValuesRef<*>?): Int = memScoped { MappingFreeServices(pServiceInfo?.getPointer(this)) }

fun MappingRecognizeText(pServiceInfo: CPointer<*>?, pszText: CPointer<*>?, dwLength: UInt, dwIndex: UInt, pOptions: CPointer<*>?, pbag: CPointer<*>?): Int = proc(procs, 129, "elscore.dll", "MappingRecognizeText").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pServiceInfo), address(pszText), dwLength.toInt(), dwIndex.toInt(), address(pOptions), address(pbag))

fun MappingRecognizeText(pServiceInfo: CValuesRef<*>?, pszText: CValuesRef<*>?, dwLength: UInt, dwIndex: UInt, pOptions: CValuesRef<*>?, pbag: CValuesRef<*>?): Int = memScoped { MappingRecognizeText(pServiceInfo?.getPointer(this), pszText?.getPointer(this), dwLength, dwIndex, pOptions?.getPointer(this), pbag?.getPointer(this)) }

fun MappingDoAction(pBag: CPointer<*>?, dwRangeIndex: UInt, pszActionId: CPointer<*>?): Int = proc(procs, 130, "elscore.dll", "MappingDoAction").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pBag), dwRangeIndex.toInt(), address(pszActionId))

fun MappingDoAction(pBag: CValuesRef<*>?, dwRangeIndex: UInt, pszActionId: CValuesRef<*>?): Int = memScoped { MappingDoAction(pBag?.getPointer(this), dwRangeIndex, pszActionId?.getPointer(this)) }

fun MappingFreePropertyBag(pBag: CPointer<*>?): Int = proc(procs, 131, "elscore.dll", "MappingFreePropertyBag").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBag))

fun MappingFreePropertyBag(pBag: CValuesRef<*>?): Int = memScoped { MappingFreePropertyBag(pBag?.getPointer(this)) }

fun ScriptFreeCache(psc: CPointer<*>?): Int = proc(procs, 132, "USP10.dll", "ScriptFreeCache").toCPointer<CFunction<(Long) -> Int>>()!!(address(psc))

fun ScriptFreeCache(psc: CValuesRef<*>?): Int = memScoped { ScriptFreeCache(psc?.getPointer(this)) }

fun ScriptItemize(pwcInChars: CPointer<*>?, cInChars: Int, cMaxItems: Int, psControl: CPointer<*>?, psState: CPointer<*>?, pItems: CPointer<*>?, pcItems: CPointer<*>?): Int = proc(procs, 133, "USP10.dll", "ScriptItemize").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pwcInChars), cInChars, cMaxItems, address(psControl), address(psState), address(pItems), address(pcItems))

fun ScriptItemize(pwcInChars: CValuesRef<*>?, cInChars: Int, cMaxItems: Int, psControl: CValuesRef<*>?, psState: CValuesRef<*>?, pItems: CValuesRef<*>?, pcItems: CValuesRef<*>?): Int = memScoped { ScriptItemize(pwcInChars?.getPointer(this), cInChars, cMaxItems, psControl?.getPointer(this), psState?.getPointer(this), pItems?.getPointer(this), pcItems?.getPointer(this)) }

fun ScriptLayout(cRuns: Int, pbLevel: CPointer<*>?, piVisualToLogical: CPointer<*>?, piLogicalToVisual: CPointer<*>?): Int = proc(procs, 134, "USP10.dll", "ScriptLayout").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cRuns, address(pbLevel), address(piVisualToLogical), address(piLogicalToVisual))

fun ScriptLayout(cRuns: Int, pbLevel: CValuesRef<*>?, piVisualToLogical: CValuesRef<*>?, piLogicalToVisual: CValuesRef<*>?): Int = memScoped { ScriptLayout(cRuns, pbLevel?.getPointer(this), piVisualToLogical?.getPointer(this), piLogicalToVisual?.getPointer(this)) }

fun ScriptShape(hdc: CPointer<*>?, psc: CPointer<*>?, pwcChars: CPointer<*>?, cChars: Int, cMaxGlyphs: Int, psa: CPointer<*>?, pwOutGlyphs: CPointer<*>?, pwLogClust: CPointer<*>?, psva: CPointer<*>?, pcGlyphs: CPointer<*>?): Int = proc(procs, 135, "USP10.dll", "ScriptShape").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(pwcChars), cChars, cMaxGlyphs, address(psa), address(pwOutGlyphs), address(pwLogClust), address(psva), address(pcGlyphs))

fun ScriptShape(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, pwcChars: CValuesRef<*>?, cChars: Int, cMaxGlyphs: Int, psa: CValuesRef<*>?, pwOutGlyphs: CValuesRef<*>?, pwLogClust: CValuesRef<*>?, psva: CValuesRef<*>?, pcGlyphs: CValuesRef<*>?): Int = memScoped { ScriptShape(hdc?.getPointer(this), psc?.getPointer(this), pwcChars?.getPointer(this), cChars, cMaxGlyphs, psa?.getPointer(this), pwOutGlyphs?.getPointer(this), pwLogClust?.getPointer(this), psva?.getPointer(this), pcGlyphs?.getPointer(this)) }

fun ScriptPlace(hdc: CPointer<*>?, psc: CPointer<*>?, pwGlyphs: CPointer<*>?, cGlyphs: Int, psva: CPointer<*>?, psa: CPointer<*>?, piAdvance: CPointer<*>?, pGoffset: CPointer<*>?, pABC: CPointer<*>?): Int = proc(procs, 136, "USP10.dll", "ScriptPlace").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(pwGlyphs), cGlyphs, address(psva), address(psa), address(piAdvance), address(pGoffset), address(pABC))

fun ScriptPlace(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, pwGlyphs: CValuesRef<*>?, cGlyphs: Int, psva: CValuesRef<*>?, psa: CValuesRef<*>?, piAdvance: CValuesRef<*>?, pGoffset: CValuesRef<*>?, pABC: CValuesRef<*>?): Int = memScoped { ScriptPlace(hdc?.getPointer(this), psc?.getPointer(this), pwGlyphs?.getPointer(this), cGlyphs, psva?.getPointer(this), psa?.getPointer(this), piAdvance?.getPointer(this), pGoffset?.getPointer(this), pABC?.getPointer(this)) }

fun ScriptTextOut(hdc: CPointer<*>?, psc: CPointer<*>?, x: Int, y: Int, fuOptions: UInt, lprc: CPointer<*>?, psa: CPointer<*>?, pwcReserved: CPointer<*>?, iReserved: Int, pwGlyphs: CPointer<*>?, cGlyphs: Int, piAdvance: CPointer<*>?, piJustify: CPointer<*>?, pGoffset: CPointer<*>?): Int = proc(procs, 137, "USP10.dll", "ScriptTextOut").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), x, y, fuOptions.toInt(), address(lprc), address(psa), address(pwcReserved), iReserved, address(pwGlyphs), cGlyphs, address(piAdvance), address(piJustify), address(pGoffset))

fun ScriptTextOut(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, x: Int, y: Int, fuOptions: UInt, lprc: CValuesRef<*>?, psa: CValuesRef<*>?, pwcReserved: CValuesRef<*>?, iReserved: Int, pwGlyphs: CValuesRef<*>?, cGlyphs: Int, piAdvance: CValuesRef<*>?, piJustify: CValuesRef<*>?, pGoffset: CValuesRef<*>?): Int = memScoped { ScriptTextOut(hdc?.getPointer(this), psc?.getPointer(this), x, y, fuOptions, lprc?.getPointer(this), psa?.getPointer(this), pwcReserved?.getPointer(this), iReserved, pwGlyphs?.getPointer(this), cGlyphs, piAdvance?.getPointer(this), piJustify?.getPointer(this), pGoffset?.getPointer(this)) }

fun ScriptJustify(psva: CPointer<*>?, piAdvance: CPointer<*>?, cGlyphs: Int, iDx: Int, iMinKashida: Int, piJustify: CPointer<*>?): Int = proc(procs, 138, "USP10.dll", "ScriptJustify").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(psva), address(piAdvance), cGlyphs, iDx, iMinKashida, address(piJustify))

fun ScriptJustify(psva: CValuesRef<*>?, piAdvance: CValuesRef<*>?, cGlyphs: Int, iDx: Int, iMinKashida: Int, piJustify: CValuesRef<*>?): Int = memScoped { ScriptJustify(psva?.getPointer(this), piAdvance?.getPointer(this), cGlyphs, iDx, iMinKashida, piJustify?.getPointer(this)) }

fun ScriptBreak(pwcChars: CPointer<*>?, cChars: Int, psa: CPointer<*>?, psla: CPointer<*>?): Int = proc(procs, 139, "USP10.dll", "ScriptBreak").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pwcChars), cChars, address(psa), address(psla))

fun ScriptBreak(pwcChars: CValuesRef<*>?, cChars: Int, psa: CValuesRef<*>?, psla: CValuesRef<*>?): Int = memScoped { ScriptBreak(pwcChars?.getPointer(this), cChars, psa?.getPointer(this), psla?.getPointer(this)) }

fun ScriptCPtoX(iCP: Int, fTrailing: Int, cChars: Int, cGlyphs: Int, pwLogClust: CPointer<*>?, psva: CPointer<*>?, piAdvance: CPointer<*>?, psa: CPointer<*>?, piX: CPointer<*>?): Int = proc(procs, 140, "USP10.dll", "ScriptCPtoX").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(iCP, fTrailing, cChars, cGlyphs, address(pwLogClust), address(psva), address(piAdvance), address(psa), address(piX))

fun ScriptCPtoX(iCP: Int, fTrailing: Int, cChars: Int, cGlyphs: Int, pwLogClust: CValuesRef<*>?, psva: CValuesRef<*>?, piAdvance: CValuesRef<*>?, psa: CValuesRef<*>?, piX: CValuesRef<*>?): Int = memScoped { ScriptCPtoX(iCP, fTrailing, cChars, cGlyphs, pwLogClust?.getPointer(this), psva?.getPointer(this), piAdvance?.getPointer(this), psa?.getPointer(this), piX?.getPointer(this)) }

fun ScriptXtoCP(iX: Int, cChars: Int, cGlyphs: Int, pwLogClust: CPointer<*>?, psva: CPointer<*>?, piAdvance: CPointer<*>?, psa: CPointer<*>?, piCP: CPointer<*>?, piTrailing: CPointer<*>?): Int = proc(procs, 141, "USP10.dll", "ScriptXtoCP").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(iX, cChars, cGlyphs, address(pwLogClust), address(psva), address(piAdvance), address(psa), address(piCP), address(piTrailing))

fun ScriptXtoCP(iX: Int, cChars: Int, cGlyphs: Int, pwLogClust: CValuesRef<*>?, psva: CValuesRef<*>?, piAdvance: CValuesRef<*>?, psa: CValuesRef<*>?, piCP: CValuesRef<*>?, piTrailing: CValuesRef<*>?): Int = memScoped { ScriptXtoCP(iX, cChars, cGlyphs, pwLogClust?.getPointer(this), psva?.getPointer(this), piAdvance?.getPointer(this), psa?.getPointer(this), piCP?.getPointer(this), piTrailing?.getPointer(this)) }

fun ScriptGetLogicalWidths(psa: CPointer<*>?, cChars: Int, cGlyphs: Int, piGlyphWidth: CPointer<*>?, pwLogClust: CPointer<*>?, psva: CPointer<*>?, piDx: CPointer<*>?): Int = proc(procs, 142, "USP10.dll", "ScriptGetLogicalWidths").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(psa), cChars, cGlyphs, address(piGlyphWidth), address(pwLogClust), address(psva), address(piDx))

fun ScriptGetLogicalWidths(psa: CValuesRef<*>?, cChars: Int, cGlyphs: Int, piGlyphWidth: CValuesRef<*>?, pwLogClust: CValuesRef<*>?, psva: CValuesRef<*>?, piDx: CValuesRef<*>?): Int = memScoped { ScriptGetLogicalWidths(psa?.getPointer(this), cChars, cGlyphs, piGlyphWidth?.getPointer(this), pwLogClust?.getPointer(this), psva?.getPointer(this), piDx?.getPointer(this)) }

fun ScriptApplyLogicalWidth(piDx: CPointer<*>?, cChars: Int, cGlyphs: Int, pwLogClust: CPointer<*>?, psva: CPointer<*>?, piAdvance: CPointer<*>?, psa: CPointer<*>?, pABC: CPointer<*>?, piJustify: CPointer<*>?): Int = proc(procs, 143, "USP10.dll", "ScriptApplyLogicalWidth").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(piDx), cChars, cGlyphs, address(pwLogClust), address(psva), address(piAdvance), address(psa), address(pABC), address(piJustify))

fun ScriptApplyLogicalWidth(piDx: CValuesRef<*>?, cChars: Int, cGlyphs: Int, pwLogClust: CValuesRef<*>?, psva: CValuesRef<*>?, piAdvance: CValuesRef<*>?, psa: CValuesRef<*>?, pABC: CValuesRef<*>?, piJustify: CValuesRef<*>?): Int = memScoped { ScriptApplyLogicalWidth(piDx?.getPointer(this), cChars, cGlyphs, pwLogClust?.getPointer(this), psva?.getPointer(this), piAdvance?.getPointer(this), psa?.getPointer(this), pABC?.getPointer(this), piJustify?.getPointer(this)) }

fun ScriptGetCMap(hdc: CPointer<*>?, psc: CPointer<*>?, pwcInChars: CPointer<*>?, cChars: Int, dwFlags: UInt, pwOutGlyphs: CPointer<*>?): Int = proc(procs, 144, "USP10.dll", "ScriptGetCMap").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hdc), address(psc), address(pwcInChars), cChars, dwFlags.toInt(), address(pwOutGlyphs))

fun ScriptGetCMap(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, pwcInChars: CValuesRef<*>?, cChars: Int, dwFlags: UInt, pwOutGlyphs: CValuesRef<*>?): Int = memScoped { ScriptGetCMap(hdc?.getPointer(this), psc?.getPointer(this), pwcInChars?.getPointer(this), cChars, dwFlags, pwOutGlyphs?.getPointer(this)) }

fun ScriptGetGlyphABCWidth(hdc: CPointer<*>?, psc: CPointer<*>?, wGlyph: UShort, pABC: CPointer<*>?): Int = proc(procs, 145, "USP10.dll", "ScriptGetGlyphABCWidth").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(psc), wGlyph.toInt(), address(pABC))

fun ScriptGetGlyphABCWidth(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, wGlyph: UShort, pABC: CValuesRef<*>?): Int = memScoped { ScriptGetGlyphABCWidth(hdc?.getPointer(this), psc?.getPointer(this), wGlyph, pABC?.getPointer(this)) }

fun ScriptGetProperties(ppSp: CPointer<*>?, piNumScripts: CPointer<*>?): Int = proc(procs, 146, "USP10.dll", "ScriptGetProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppSp), address(piNumScripts))

fun ScriptGetProperties(ppSp: CValuesRef<*>?, piNumScripts: CValuesRef<*>?): Int = memScoped { ScriptGetProperties(ppSp?.getPointer(this), piNumScripts?.getPointer(this)) }

fun ScriptGetFontProperties(hdc: CPointer<*>?, psc: CPointer<*>?, sfp: CPointer<*>?): Int = proc(procs, 147, "USP10.dll", "ScriptGetFontProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(sfp))

fun ScriptGetFontProperties(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, sfp: CValuesRef<*>?): Int = memScoped { ScriptGetFontProperties(hdc?.getPointer(this), psc?.getPointer(this), sfp?.getPointer(this)) }

fun ScriptCacheGetHeight(hdc: CPointer<*>?, psc: CPointer<*>?, tmHeight: CPointer<*>?): Int = proc(procs, 148, "USP10.dll", "ScriptCacheGetHeight").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(tmHeight))

fun ScriptCacheGetHeight(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, tmHeight: CValuesRef<*>?): Int = memScoped { ScriptCacheGetHeight(hdc?.getPointer(this), psc?.getPointer(this), tmHeight?.getPointer(this)) }

fun ScriptStringAnalyse(hdc: CPointer<*>?, pString: CPointer<*>?, cString: Int, cGlyphs: Int, iCharset: Int, dwFlags: UInt, iReqWidth: Int, psControl: CPointer<*>?, psState: CPointer<*>?, piDx: CPointer<*>?, pTabdef: CPointer<*>?, pbInClass: CPointer<*>?, pssa: CPointer<*>?): Int = proc(procs, 149, "USP10.dll", "ScriptStringAnalyse").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(pString), cString, cGlyphs, iCharset, dwFlags.toInt(), iReqWidth, address(psControl), address(psState), address(piDx), address(pTabdef), address(pbInClass), address(pssa))

fun ScriptStringAnalyse(hdc: CValuesRef<*>?, pString: CValuesRef<*>?, cString: Int, cGlyphs: Int, iCharset: Int, dwFlags: UInt, iReqWidth: Int, psControl: CValuesRef<*>?, psState: CValuesRef<*>?, piDx: CValuesRef<*>?, pTabdef: CValuesRef<*>?, pbInClass: CValuesRef<*>?, pssa: CValuesRef<*>?): Int = memScoped { ScriptStringAnalyse(hdc?.getPointer(this), pString?.getPointer(this), cString, cGlyphs, iCharset, dwFlags, iReqWidth, psControl?.getPointer(this), psState?.getPointer(this), piDx?.getPointer(this), pTabdef?.getPointer(this), pbInClass?.getPointer(this), pssa?.getPointer(this)) }

fun ScriptStringFree(pssa: CPointer<*>?): Int = proc(procs, 150, "USP10.dll", "ScriptStringFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pssa))

fun ScriptStringFree(pssa: CValuesRef<*>?): Int = memScoped { ScriptStringFree(pssa?.getPointer(this)) }

fun ScriptString_pSize(ssa: CPointer<*>?): COpaquePointer? = proc(procs, 151, "USP10.dll", "ScriptString_pSize").toCPointer<CFunction<(Long) -> Long>>()!!(address(ssa)).toCPointer<COpaque>()

fun ScriptString_pSize(ssa: CValuesRef<*>?): COpaquePointer? = memScoped { ScriptString_pSize(ssa?.getPointer(this)) }

fun ScriptString_pcOutChars(ssa: CPointer<*>?): COpaquePointer? = proc(procs, 152, "USP10.dll", "ScriptString_pcOutChars").toCPointer<CFunction<(Long) -> Long>>()!!(address(ssa)).toCPointer<COpaque>()

fun ScriptString_pcOutChars(ssa: CValuesRef<*>?): COpaquePointer? = memScoped { ScriptString_pcOutChars(ssa?.getPointer(this)) }

fun ScriptString_pLogAttr(ssa: CPointer<*>?): COpaquePointer? = proc(procs, 153, "USP10.dll", "ScriptString_pLogAttr").toCPointer<CFunction<(Long) -> Long>>()!!(address(ssa)).toCPointer<COpaque>()

fun ScriptString_pLogAttr(ssa: CValuesRef<*>?): COpaquePointer? = memScoped { ScriptString_pLogAttr(ssa?.getPointer(this)) }

fun ScriptStringGetOrder(ssa: CPointer<*>?, puOrder: CPointer<*>?): Int = proc(procs, 154, "USP10.dll", "ScriptStringGetOrder").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ssa), address(puOrder))

fun ScriptStringGetOrder(ssa: CValuesRef<*>?, puOrder: CValuesRef<*>?): Int = memScoped { ScriptStringGetOrder(ssa?.getPointer(this), puOrder?.getPointer(this)) }

fun ScriptStringCPtoX(ssa: CPointer<*>?, icp: Int, fTrailing: Int, pX: CPointer<*>?): Int = proc(procs, 155, "USP10.dll", "ScriptStringCPtoX").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ssa), icp, fTrailing, address(pX))

fun ScriptStringCPtoX(ssa: CValuesRef<*>?, icp: Int, fTrailing: Int, pX: CValuesRef<*>?): Int = memScoped { ScriptStringCPtoX(ssa?.getPointer(this), icp, fTrailing, pX?.getPointer(this)) }

fun ScriptStringXtoCP(ssa: CPointer<*>?, iX: Int, piCh: CPointer<*>?, piTrailing: CPointer<*>?): Int = proc(procs, 156, "USP10.dll", "ScriptStringXtoCP").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ssa), iX, address(piCh), address(piTrailing))

fun ScriptStringXtoCP(ssa: CValuesRef<*>?, iX: Int, piCh: CValuesRef<*>?, piTrailing: CValuesRef<*>?): Int = memScoped { ScriptStringXtoCP(ssa?.getPointer(this), iX, piCh?.getPointer(this), piTrailing?.getPointer(this)) }

fun ScriptStringGetLogicalWidths(ssa: CPointer<*>?, piDx: CPointer<*>?): Int = proc(procs, 157, "USP10.dll", "ScriptStringGetLogicalWidths").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ssa), address(piDx))

fun ScriptStringGetLogicalWidths(ssa: CValuesRef<*>?, piDx: CValuesRef<*>?): Int = memScoped { ScriptStringGetLogicalWidths(ssa?.getPointer(this), piDx?.getPointer(this)) }

fun ScriptStringValidate(ssa: CPointer<*>?): Int = proc(procs, 158, "USP10.dll", "ScriptStringValidate").toCPointer<CFunction<(Long) -> Int>>()!!(address(ssa))

fun ScriptStringValidate(ssa: CValuesRef<*>?): Int = memScoped { ScriptStringValidate(ssa?.getPointer(this)) }

fun ScriptStringOut(ssa: CPointer<*>?, iX: Int, iY: Int, uOptions: UInt, prc: CPointer<*>?, iMinSel: Int, iMaxSel: Int, fDisabled: Int): Int = proc(procs, 159, "USP10.dll", "ScriptStringOut").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(ssa), iX, iY, uOptions.toInt(), address(prc), iMinSel, iMaxSel, fDisabled)

fun ScriptStringOut(ssa: CValuesRef<*>?, iX: Int, iY: Int, uOptions: UInt, prc: CValuesRef<*>?, iMinSel: Int, iMaxSel: Int, fDisabled: Int): Int = memScoped { ScriptStringOut(ssa?.getPointer(this), iX, iY, uOptions, prc?.getPointer(this), iMinSel, iMaxSel, fDisabled) }

fun ScriptIsComplex(pwcInChars: CPointer<*>?, cInChars: Int, dwFlags: UInt): Int = proc(procs, 160, "USP10.dll", "ScriptIsComplex").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pwcInChars), cInChars, dwFlags.toInt())

fun ScriptIsComplex(pwcInChars: CValuesRef<*>?, cInChars: Int, dwFlags: UInt): Int = memScoped { ScriptIsComplex(pwcInChars?.getPointer(this), cInChars, dwFlags) }

fun ScriptRecordDigitSubstitution(Locale: UInt, psds: CPointer<*>?): Int = proc(procs, 161, "USP10.dll", "ScriptRecordDigitSubstitution").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Locale.toInt(), address(psds))

fun ScriptRecordDigitSubstitution(Locale: UInt, psds: CValuesRef<*>?): Int = memScoped { ScriptRecordDigitSubstitution(Locale, psds?.getPointer(this)) }

fun ScriptApplyDigitSubstitution(psds: CPointer<*>?, psc: CPointer<*>?, pss: CPointer<*>?): Int = proc(procs, 162, "USP10.dll", "ScriptApplyDigitSubstitution").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(psds), address(psc), address(pss))

fun ScriptApplyDigitSubstitution(psds: CValuesRef<*>?, psc: CValuesRef<*>?, pss: CValuesRef<*>?): Int = memScoped { ScriptApplyDigitSubstitution(psds?.getPointer(this), psc?.getPointer(this), pss?.getPointer(this)) }

fun ScriptShapeOpenType(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, rcRangeChars: CPointer<*>?, rpRangeProperties: CPointer<*>?, cRanges: Int, pwcChars: CPointer<*>?, cChars: Int, cMaxGlyphs: Int, pwLogClust: CPointer<*>?, pCharProps: CPointer<*>?, pwOutGlyphs: CPointer<*>?, pOutGlyphProps: CPointer<*>?, pcGlyphs: CPointer<*>?): Int = proc(procs, 163, "USP10.dll", "ScriptShapeOpenType").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), address(rcRangeChars), address(rpRangeProperties), cRanges, address(pwcChars), cChars, cMaxGlyphs, address(pwLogClust), address(pCharProps), address(pwOutGlyphs), address(pOutGlyphProps), address(pcGlyphs))

fun ScriptShapeOpenType(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, rcRangeChars: CValuesRef<*>?, rpRangeProperties: CValuesRef<*>?, cRanges: Int, pwcChars: CValuesRef<*>?, cChars: Int, cMaxGlyphs: Int, pwLogClust: CValuesRef<*>?, pCharProps: CValuesRef<*>?, pwOutGlyphs: CValuesRef<*>?, pOutGlyphProps: CValuesRef<*>?, pcGlyphs: CValuesRef<*>?): Int = memScoped { ScriptShapeOpenType(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, rcRangeChars?.getPointer(this), rpRangeProperties?.getPointer(this), cRanges, pwcChars?.getPointer(this), cChars, cMaxGlyphs, pwLogClust?.getPointer(this), pCharProps?.getPointer(this), pwOutGlyphs?.getPointer(this), pOutGlyphProps?.getPointer(this), pcGlyphs?.getPointer(this)) }

fun ScriptPlaceOpenType(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, rcRangeChars: CPointer<*>?, rpRangeProperties: CPointer<*>?, cRanges: Int, pwcChars: CPointer<*>?, pwLogClust: CPointer<*>?, pCharProps: CPointer<*>?, cChars: Int, pwGlyphs: CPointer<*>?, pGlyphProps: CPointer<*>?, cGlyphs: Int, piAdvance: CPointer<*>?, pGoffset: CPointer<*>?, pABC: CPointer<*>?): Int = proc(procs, 164, "USP10.dll", "ScriptPlaceOpenType").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Long, Long, Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), address(rcRangeChars), address(rpRangeProperties), cRanges, address(pwcChars), address(pwLogClust), address(pCharProps), cChars, address(pwGlyphs), address(pGlyphProps), cGlyphs, address(piAdvance), address(pGoffset), address(pABC))

fun ScriptPlaceOpenType(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, rcRangeChars: CValuesRef<*>?, rpRangeProperties: CValuesRef<*>?, cRanges: Int, pwcChars: CValuesRef<*>?, pwLogClust: CValuesRef<*>?, pCharProps: CValuesRef<*>?, cChars: Int, pwGlyphs: CValuesRef<*>?, pGlyphProps: CValuesRef<*>?, cGlyphs: Int, piAdvance: CValuesRef<*>?, pGoffset: CValuesRef<*>?, pABC: CValuesRef<*>?): Int = memScoped { ScriptPlaceOpenType(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, rcRangeChars?.getPointer(this), rpRangeProperties?.getPointer(this), cRanges, pwcChars?.getPointer(this), pwLogClust?.getPointer(this), pCharProps?.getPointer(this), cChars, pwGlyphs?.getPointer(this), pGlyphProps?.getPointer(this), cGlyphs, piAdvance?.getPointer(this), pGoffset?.getPointer(this), pABC?.getPointer(this)) }

fun ScriptItemizeOpenType(pwcInChars: CPointer<*>?, cInChars: Int, cMaxItems: Int, psControl: CPointer<*>?, psState: CPointer<*>?, pItems: CPointer<*>?, pScriptTags: CPointer<*>?, pcItems: CPointer<*>?): Int = proc(procs, 165, "USP10.dll", "ScriptItemizeOpenType").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pwcInChars), cInChars, cMaxItems, address(psControl), address(psState), address(pItems), address(pScriptTags), address(pcItems))

fun ScriptItemizeOpenType(pwcInChars: CValuesRef<*>?, cInChars: Int, cMaxItems: Int, psControl: CValuesRef<*>?, psState: CValuesRef<*>?, pItems: CValuesRef<*>?, pScriptTags: CValuesRef<*>?, pcItems: CValuesRef<*>?): Int = memScoped { ScriptItemizeOpenType(pwcInChars?.getPointer(this), cInChars, cMaxItems, psControl?.getPointer(this), psState?.getPointer(this), pItems?.getPointer(this), pScriptTags?.getPointer(this), pcItems?.getPointer(this)) }

fun ScriptGetFontScriptTags(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, cMaxTags: Int, pScriptTags: CPointer<*>?, pcTags: CPointer<*>?): Int = proc(procs, 166, "USP10.dll", "ScriptGetFontScriptTags").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), cMaxTags, address(pScriptTags), address(pcTags))

fun ScriptGetFontScriptTags(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, cMaxTags: Int, pScriptTags: CValuesRef<*>?, pcTags: CValuesRef<*>?): Int = memScoped { ScriptGetFontScriptTags(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), cMaxTags, pScriptTags?.getPointer(this), pcTags?.getPointer(this)) }

fun ScriptGetFontLanguageTags(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, cMaxTags: Int, pLangsysTags: CPointer<*>?, pcTags: CPointer<*>?): Int = proc(procs, 167, "USP10.dll", "ScriptGetFontLanguageTags").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), cMaxTags, address(pLangsysTags), address(pcTags))

fun ScriptGetFontLanguageTags(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, cMaxTags: Int, pLangsysTags: CValuesRef<*>?, pcTags: CValuesRef<*>?): Int = memScoped { ScriptGetFontLanguageTags(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, cMaxTags, pLangsysTags?.getPointer(this), pcTags?.getPointer(this)) }

fun ScriptGetFontFeatureTags(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, cMaxTags: Int, pFeatureTags: CPointer<*>?, pcTags: CPointer<*>?): Int = proc(procs, 168, "USP10.dll", "ScriptGetFontFeatureTags").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), cMaxTags, address(pFeatureTags), address(pcTags))

fun ScriptGetFontFeatureTags(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, cMaxTags: Int, pFeatureTags: CValuesRef<*>?, pcTags: CValuesRef<*>?): Int = memScoped { ScriptGetFontFeatureTags(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, cMaxTags, pFeatureTags?.getPointer(this), pcTags?.getPointer(this)) }

fun ScriptGetFontAlternateGlyphs(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, wGlyphId: UShort, cMaxAlternates: Int, pAlternateGlyphs: CPointer<*>?, pcAlternates: CPointer<*>?): Int = proc(procs, 169, "USP10.dll", "ScriptGetFontAlternateGlyphs").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), tagFeature.toInt(), wGlyphId.toInt(), cMaxAlternates, address(pAlternateGlyphs), address(pcAlternates))

fun ScriptGetFontAlternateGlyphs(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, wGlyphId: UShort, cMaxAlternates: Int, pAlternateGlyphs: CValuesRef<*>?, pcAlternates: CValuesRef<*>?): Int = memScoped { ScriptGetFontAlternateGlyphs(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, tagFeature, wGlyphId, cMaxAlternates, pAlternateGlyphs?.getPointer(this), pcAlternates?.getPointer(this)) }

fun ScriptSubstituteSingleGlyph(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, lParameter: Int, wGlyphId: UShort, pwOutGlyphId: CPointer<*>?): Int = proc(procs, 170, "USP10.dll", "ScriptSubstituteSingleGlyph").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), tagFeature.toInt(), lParameter, wGlyphId.toInt(), address(pwOutGlyphId))

fun ScriptSubstituteSingleGlyph(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, lParameter: Int, wGlyphId: UShort, pwOutGlyphId: CValuesRef<*>?): Int = memScoped { ScriptSubstituteSingleGlyph(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, tagFeature, lParameter, wGlyphId, pwOutGlyphId?.getPointer(this)) }

fun ScriptPositionSingleGlyph(hdc: CPointer<*>?, psc: CPointer<*>?, psa: CPointer<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, lParameter: Int, wGlyphId: UShort, iAdvance: Int, GOffset: CValue<GOFFSET>, piOutAdvance: CPointer<*>?, pOutGoffset: CPointer<*>?): Int = memScoped { proc(procs, 171, "USP10.dll", "ScriptPositionSingleGlyph").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(psc), address(psa), tagScript.toInt(), tagLangSys.toInt(), tagFeature.toInt(), lParameter, wGlyphId.toInt(), iAdvance, byValue(GOffset.getPointer(this), sizeOf<GOFFSET>()), address(piOutAdvance), address(pOutGoffset)) }

fun ScriptPositionSingleGlyph(hdc: CValuesRef<*>?, psc: CValuesRef<*>?, psa: CValuesRef<*>?, tagScript: UInt, tagLangSys: UInt, tagFeature: UInt, lParameter: Int, wGlyphId: UShort, iAdvance: Int, GOffset: CValue<GOFFSET>, piOutAdvance: CValuesRef<*>?, pOutGoffset: CValuesRef<*>?): Int = memScoped { ScriptPositionSingleGlyph(hdc?.getPointer(this), psc?.getPointer(this), psa?.getPointer(this), tagScript, tagLangSys, tagFeature, lParameter, wGlyphId, iAdvance, GOffset, piOutAdvance?.getPointer(this), pOutGoffset?.getPointer(this)) }

fun utf8_nextCharSafeBody(s: CPointer<*>?, pi: CPointer<*>?, length: Int, c: Int, strict: Byte): Int = proc(procs, 172, "icuuc.dll", "utf8_nextCharSafeBody").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(s), address(pi), length, c, strict.toInt())

fun utf8_nextCharSafeBody(s: CValuesRef<*>?, pi: CValuesRef<*>?, length: Int, c: Int, strict: Byte): Int = memScoped { utf8_nextCharSafeBody(s?.getPointer(this), pi?.getPointer(this), length, c, strict) }

fun utf8_appendCharSafeBody(s: CPointer<*>?, i: Int, length: Int, c: Int, pIsError: CPointer<*>?): Int = proc(procs, 173, "icuuc.dll", "utf8_appendCharSafeBody").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(s), i, length, c, address(pIsError))

fun utf8_appendCharSafeBody(s: CValuesRef<*>?, i: Int, length: Int, c: Int, pIsError: CValuesRef<*>?): Int = memScoped { utf8_appendCharSafeBody(s?.getPointer(this), i, length, c, pIsError?.getPointer(this)) }

fun utf8_prevCharSafeBody(s: CPointer<*>?, start: Int, pi: CPointer<*>?, c: Int, strict: Byte): Int = proc(procs, 174, "icuuc.dll", "utf8_prevCharSafeBody").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(s), start, address(pi), c, strict.toInt())

fun utf8_prevCharSafeBody(s: CValuesRef<*>?, start: Int, pi: CValuesRef<*>?, c: Int, strict: Byte): Int = memScoped { utf8_prevCharSafeBody(s?.getPointer(this), start, pi?.getPointer(this), c, strict) }

fun utf8_back1SafeBody(s: CPointer<*>?, start: Int, i: Int): Int = proc(procs, 175, "icuuc.dll", "utf8_back1SafeBody").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(s), start, i)

fun utf8_back1SafeBody(s: CValuesRef<*>?, start: Int, i: Int): Int = memScoped { utf8_back1SafeBody(s?.getPointer(this), start, i) }

fun u_versionFromString(versionArray: CPointer<*>?, versionString: CPointer<*>?): Unit = proc(procs, 176, "icuuc.dll", "u_versionFromString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(versionArray), address(versionString))

fun u_versionFromString(versionArray: CValuesRef<*>?, versionString: CValuesRef<*>?): Unit = memScoped { u_versionFromString(versionArray?.getPointer(this), versionString?.getPointer(this)) }

fun u_versionFromUString(versionArray: CPointer<*>?, versionString: CPointer<*>?): Unit = proc(procs, 177, "icuuc.dll", "u_versionFromUString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(versionArray), address(versionString))

fun u_versionFromUString(versionArray: CValuesRef<*>?, versionString: CValuesRef<*>?): Unit = memScoped { u_versionFromUString(versionArray?.getPointer(this), versionString?.getPointer(this)) }

fun u_versionToString(versionArray: CPointer<*>?, versionString: CPointer<*>?): Unit = proc(procs, 178, "icuuc.dll", "u_versionToString").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(versionArray), address(versionString))

fun u_versionToString(versionArray: CValuesRef<*>?, versionString: CValuesRef<*>?): Unit = memScoped { u_versionToString(versionArray?.getPointer(this), versionString?.getPointer(this)) }

fun u_getVersion(versionArray: CPointer<*>?): Unit = proc(procs, 179, "icuuc.dll", "u_getVersion").toCPointer<CFunction<(Long) -> Unit>>()!!(address(versionArray))

fun u_getVersion(versionArray: CValuesRef<*>?): Unit = memScoped { u_getVersion(versionArray?.getPointer(this)) }

fun u_errorName(code: Int): COpaquePointer? = proc(procs, 180, "icuuc.dll", "u_errorName").toCPointer<CFunction<(Int) -> Long>>()!!(code).toCPointer<COpaque>()

fun utrace_setLevel(traceLevel: Int): Unit = proc(procs, 181, "icuuc.dll", "utrace_setLevel").toCPointer<CFunction<(Int) -> Unit>>()!!(traceLevel)

fun utrace_getLevel(): Int = proc(procs, 182, "icuuc.dll", "utrace_getLevel").toCPointer<CFunction<() -> Int>>()!!()

fun utrace_setFunctions(context: CPointer<*>?, e: CPointer<*>?, x: CPointer<*>?, d: CPointer<*>?): Unit = proc(procs, 183, "icuuc.dll", "utrace_setFunctions").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(context), address(e), address(x), address(d))

fun utrace_setFunctions(context: CValuesRef<*>?, e: CValuesRef<*>?, x: CValuesRef<*>?, d: CValuesRef<*>?): Unit = memScoped { utrace_setFunctions(context?.getPointer(this), e?.getPointer(this), x?.getPointer(this), d?.getPointer(this)) }

fun utrace_getFunctions(context: CPointer<*>?, e: CPointer<*>?, x: CPointer<*>?, d: CPointer<*>?): Unit = proc(procs, 184, "icuuc.dll", "utrace_getFunctions").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(context), address(e), address(x), address(d))

fun utrace_getFunctions(context: CValuesRef<*>?, e: CValuesRef<*>?, x: CValuesRef<*>?, d: CValuesRef<*>?): Unit = memScoped { utrace_getFunctions(context?.getPointer(this), e?.getPointer(this), x?.getPointer(this), d?.getPointer(this)) }

fun utrace_vformat(outBuf: CPointer<*>?, capacity: Int, indent: Int, fmt: CPointer<*>?, args: CPointer<*>?): Int = proc(procs, 185, "icuuc.dll", "utrace_vformat").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(outBuf), capacity, indent, address(fmt), address(args))

fun utrace_vformat(outBuf: CValuesRef<*>?, capacity: Int, indent: Int, fmt: CValuesRef<*>?, args: CValuesRef<*>?): Int = memScoped { utrace_vformat(outBuf?.getPointer(this), capacity, indent, fmt?.getPointer(this), args?.getPointer(this)) }

fun utrace_format(outBuf: CPointer<*>?, capacity: Int, indent: Int, fmt: CPointer<*>?): Int = proc(procs, 186, "icuuc.dll", "utrace_format").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(outBuf), capacity, indent, address(fmt))

fun utrace_format(outBuf: CValuesRef<*>?, capacity: Int, indent: Int, fmt: CValuesRef<*>?): Int = memScoped { utrace_format(outBuf?.getPointer(this), capacity, indent, fmt?.getPointer(this)) }

fun utrace_functionName(fnNumber: Int): COpaquePointer? = proc(procs, 187, "icuuc.dll", "utrace_functionName").toCPointer<CFunction<(Int) -> Long>>()!!(fnNumber).toCPointer<COpaque>()

fun u_shapeArabic(source: CPointer<*>?, sourceLength: Int, dest: CPointer<*>?, destSize: Int, options: UInt, pErrorCode: CPointer<*>?): Int = proc(procs, 188, "icuuc.dll", "u_shapeArabic").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(source), sourceLength, address(dest), destSize, options.toInt(), address(pErrorCode))

fun u_shapeArabic(source: CValuesRef<*>?, sourceLength: Int, dest: CValuesRef<*>?, destSize: Int, options: UInt, pErrorCode: CValuesRef<*>?): Int = memScoped { u_shapeArabic(source?.getPointer(this), sourceLength, dest?.getPointer(this), destSize, options, pErrorCode?.getPointer(this)) }

fun uscript_getCode(nameOrAbbrOrLocale: CPointer<*>?, fillIn: CPointer<*>?, capacity: Int, err: CPointer<*>?): Int = proc(procs, 189, "icuuc.dll", "uscript_getCode").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(nameOrAbbrOrLocale), address(fillIn), capacity, address(err))

fun uscript_getCode(nameOrAbbrOrLocale: CValuesRef<*>?, fillIn: CValuesRef<*>?, capacity: Int, err: CValuesRef<*>?): Int = memScoped { uscript_getCode(nameOrAbbrOrLocale?.getPointer(this), fillIn?.getPointer(this), capacity, err?.getPointer(this)) }

fun uscript_getName(scriptCode: Int): COpaquePointer? = proc(procs, 190, "icuuc.dll", "uscript_getName").toCPointer<CFunction<(Int) -> Long>>()!!(scriptCode).toCPointer<COpaque>()

fun uscript_getShortName(scriptCode: Int): COpaquePointer? = proc(procs, 191, "icuuc.dll", "uscript_getShortName").toCPointer<CFunction<(Int) -> Long>>()!!(scriptCode).toCPointer<COpaque>()

fun uscript_getScript(codepoint: Int, err: CPointer<*>?): Int = proc(procs, 192, "icuuc.dll", "uscript_getScript").toCPointer<CFunction<(Int, Long) -> Int>>()!!(codepoint, address(err))

fun uscript_getScript(codepoint: Int, err: CValuesRef<*>?): Int = memScoped { uscript_getScript(codepoint, err?.getPointer(this)) }

fun uscript_hasScript(c: Int, sc: Int): Byte = proc(procs, 193, "icuuc.dll", "uscript_hasScript").toCPointer<CFunction<(Int, Int) -> Int>>()!!(c, sc).toByte()

fun uscript_getScriptExtensions(c: Int, scripts: CPointer<*>?, capacity: Int, errorCode: CPointer<*>?): Int = proc(procs, 194, "icuuc.dll", "uscript_getScriptExtensions").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(c, address(scripts), capacity, address(errorCode))

fun uscript_getScriptExtensions(c: Int, scripts: CValuesRef<*>?, capacity: Int, errorCode: CValuesRef<*>?): Int = memScoped { uscript_getScriptExtensions(c, scripts?.getPointer(this), capacity, errorCode?.getPointer(this)) }

fun uscript_getSampleString(script: Int, dest: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 195, "icuuc.dll", "uscript_getSampleString").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(script, address(dest), capacity, address(pErrorCode))

fun uscript_getSampleString(script: Int, dest: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uscript_getSampleString(script, dest?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun uscript_getUsage(script: Int): Int = proc(procs, 196, "icuuc.dll", "uscript_getUsage").toCPointer<CFunction<(Int) -> Int>>()!!(script)

fun uscript_isRightToLeft(script: Int): Byte = proc(procs, 197, "icuuc.dll", "uscript_isRightToLeft").toCPointer<CFunction<(Int) -> Int>>()!!(script).toByte()

fun uscript_breaksBetweenLetters(script: Int): Byte = proc(procs, 198, "icuuc.dll", "uscript_breaksBetweenLetters").toCPointer<CFunction<(Int) -> Int>>()!!(script).toByte()

fun uscript_isCased(script: Int): Byte = proc(procs, 199, "icuuc.dll", "uscript_isCased").toCPointer<CFunction<(Int) -> Int>>()!!(script).toByte()

fun uiter_current32(iter: CPointer<*>?): Int = proc(procs, 200, "icuuc.dll", "uiter_current32").toCPointer<CFunction<(Long) -> Int>>()!!(address(iter))

fun uiter_current32(iter: CValuesRef<*>?): Int = memScoped { uiter_current32(iter?.getPointer(this)) }

fun uiter_next32(iter: CPointer<*>?): Int = proc(procs, 201, "icuuc.dll", "uiter_next32").toCPointer<CFunction<(Long) -> Int>>()!!(address(iter))

fun uiter_next32(iter: CValuesRef<*>?): Int = memScoped { uiter_next32(iter?.getPointer(this)) }

fun uiter_previous32(iter: CPointer<*>?): Int = proc(procs, 202, "icuuc.dll", "uiter_previous32").toCPointer<CFunction<(Long) -> Int>>()!!(address(iter))

fun uiter_previous32(iter: CValuesRef<*>?): Int = memScoped { uiter_previous32(iter?.getPointer(this)) }

fun uiter_getState(iter: CPointer<*>?): UInt = proc(procs, 203, "icuuc.dll", "uiter_getState").toCPointer<CFunction<(Long) -> Int>>()!!(address(iter)).toUInt()

fun uiter_getState(iter: CValuesRef<*>?): UInt = memScoped { uiter_getState(iter?.getPointer(this)) }

fun uiter_setState(iter: CPointer<*>?, state: UInt, pErrorCode: CPointer<*>?): Unit = proc(procs, 204, "icuuc.dll", "uiter_setState").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(iter), state.toInt(), address(pErrorCode))

fun uiter_setState(iter: CValuesRef<*>?, state: UInt, pErrorCode: CValuesRef<*>?): Unit = memScoped { uiter_setState(iter?.getPointer(this), state, pErrorCode?.getPointer(this)) }

fun uiter_setString(iter: CPointer<*>?, s: CPointer<*>?, length: Int): Unit = proc(procs, 205, "icuuc.dll", "uiter_setString").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(iter), address(s), length)

fun uiter_setString(iter: CValuesRef<*>?, s: CValuesRef<*>?, length: Int): Unit = memScoped { uiter_setString(iter?.getPointer(this), s?.getPointer(this), length) }

fun uiter_setUTF16BE(iter: CPointer<*>?, s: CPointer<*>?, length: Int): Unit = proc(procs, 206, "icuuc.dll", "uiter_setUTF16BE").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(iter), address(s), length)

fun uiter_setUTF16BE(iter: CValuesRef<*>?, s: CValuesRef<*>?, length: Int): Unit = memScoped { uiter_setUTF16BE(iter?.getPointer(this), s?.getPointer(this), length) }

fun uiter_setUTF8(iter: CPointer<*>?, s: CPointer<*>?, length: Int): Unit = proc(procs, 207, "icuuc.dll", "uiter_setUTF8").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(iter), address(s), length)

fun uiter_setUTF8(iter: CValuesRef<*>?, s: CValuesRef<*>?, length: Int): Unit = memScoped { uiter_setUTF8(iter?.getPointer(this), s?.getPointer(this), length) }

fun uenum_close(en: CPointer<*>?): Unit = proc(procs, 208, "icuuc.dll", "uenum_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(en))

fun uenum_close(en: CValuesRef<*>?): Unit = memScoped { uenum_close(en?.getPointer(this)) }

fun uenum_count(en: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 209, "icuuc.dll", "uenum_count").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(en), address(status))

fun uenum_count(en: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uenum_count(en?.getPointer(this), status?.getPointer(this)) }

fun uenum_unext(en: CPointer<*>?, resultLength: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 210, "icuuc.dll", "uenum_unext").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(en), address(resultLength), address(status)).toCPointer<COpaque>()

fun uenum_unext(en: CValuesRef<*>?, resultLength: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uenum_unext(en?.getPointer(this), resultLength?.getPointer(this), status?.getPointer(this)) }

fun uenum_next(en: CPointer<*>?, resultLength: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 211, "icuuc.dll", "uenum_next").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(en), address(resultLength), address(status)).toCPointer<COpaque>()

fun uenum_next(en: CValuesRef<*>?, resultLength: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uenum_next(en?.getPointer(this), resultLength?.getPointer(this), status?.getPointer(this)) }

fun uenum_reset(en: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 212, "icuuc.dll", "uenum_reset").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(en), address(status))

fun uenum_reset(en: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uenum_reset(en?.getPointer(this), status?.getPointer(this)) }

fun uenum_openUCharStringsEnumeration(strings: CPointer<*>?, count: Int, ec: CPointer<*>?): COpaquePointer? = proc(procs, 213, "icuuc.dll", "uenum_openUCharStringsEnumeration").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(strings), count, address(ec)).toCPointer<COpaque>()

fun uenum_openUCharStringsEnumeration(strings: CValuesRef<*>?, count: Int, ec: CValuesRef<*>?): COpaquePointer? = memScoped { uenum_openUCharStringsEnumeration(strings?.getPointer(this), count, ec?.getPointer(this)) }

fun uenum_openCharStringsEnumeration(strings: CPointer<*>?, count: Int, ec: CPointer<*>?): COpaquePointer? = proc(procs, 214, "icuuc.dll", "uenum_openCharStringsEnumeration").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(strings), count, address(ec)).toCPointer<COpaque>()

fun uenum_openCharStringsEnumeration(strings: CValuesRef<*>?, count: Int, ec: CValuesRef<*>?): COpaquePointer? = memScoped { uenum_openCharStringsEnumeration(strings?.getPointer(this), count, ec?.getPointer(this)) }

fun uloc_getDefault(): COpaquePointer? = proc(procs, 215, "icuuc.dll", "uloc_getDefault").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun uloc_setDefault(localeID: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 216, "icuuc.dll", "uloc_setDefault").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(localeID), address(status))

fun uloc_setDefault(localeID: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uloc_setDefault(localeID?.getPointer(this), status?.getPointer(this)) }

fun uloc_getLanguage(localeID: CPointer<*>?, language: CPointer<*>?, languageCapacity: Int, err: CPointer<*>?): Int = proc(procs, 217, "icuuc.dll", "uloc_getLanguage").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(language), languageCapacity, address(err))

fun uloc_getLanguage(localeID: CValuesRef<*>?, language: CValuesRef<*>?, languageCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getLanguage(localeID?.getPointer(this), language?.getPointer(this), languageCapacity, err?.getPointer(this)) }

fun uloc_getScript(localeID: CPointer<*>?, script: CPointer<*>?, scriptCapacity: Int, err: CPointer<*>?): Int = proc(procs, 218, "icuuc.dll", "uloc_getScript").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(script), scriptCapacity, address(err))

fun uloc_getScript(localeID: CValuesRef<*>?, script: CValuesRef<*>?, scriptCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getScript(localeID?.getPointer(this), script?.getPointer(this), scriptCapacity, err?.getPointer(this)) }

fun uloc_getCountry(localeID: CPointer<*>?, country: CPointer<*>?, countryCapacity: Int, err: CPointer<*>?): Int = proc(procs, 219, "icuuc.dll", "uloc_getCountry").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(country), countryCapacity, address(err))

fun uloc_getCountry(localeID: CValuesRef<*>?, country: CValuesRef<*>?, countryCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getCountry(localeID?.getPointer(this), country?.getPointer(this), countryCapacity, err?.getPointer(this)) }

fun uloc_getVariant(localeID: CPointer<*>?, variant: CPointer<*>?, variantCapacity: Int, err: CPointer<*>?): Int = proc(procs, 220, "icuuc.dll", "uloc_getVariant").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(variant), variantCapacity, address(err))

fun uloc_getVariant(localeID: CValuesRef<*>?, variant: CValuesRef<*>?, variantCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getVariant(localeID?.getPointer(this), variant?.getPointer(this), variantCapacity, err?.getPointer(this)) }

fun uloc_getName(localeID: CPointer<*>?, name: CPointer<*>?, nameCapacity: Int, err: CPointer<*>?): Int = proc(procs, 221, "icuuc.dll", "uloc_getName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(name), nameCapacity, address(err))

fun uloc_getName(localeID: CValuesRef<*>?, name: CValuesRef<*>?, nameCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getName(localeID?.getPointer(this), name?.getPointer(this), nameCapacity, err?.getPointer(this)) }

fun uloc_canonicalize(localeID: CPointer<*>?, name: CPointer<*>?, nameCapacity: Int, err: CPointer<*>?): Int = proc(procs, 222, "icuuc.dll", "uloc_canonicalize").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(name), nameCapacity, address(err))

fun uloc_canonicalize(localeID: CValuesRef<*>?, name: CValuesRef<*>?, nameCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_canonicalize(localeID?.getPointer(this), name?.getPointer(this), nameCapacity, err?.getPointer(this)) }

fun uloc_getISO3Language(localeID: CPointer<*>?): COpaquePointer? = proc(procs, 223, "icuuc.dll", "uloc_getISO3Language").toCPointer<CFunction<(Long) -> Long>>()!!(address(localeID)).toCPointer<COpaque>()

fun uloc_getISO3Language(localeID: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_getISO3Language(localeID?.getPointer(this)) }

fun uloc_getISO3Country(localeID: CPointer<*>?): COpaquePointer? = proc(procs, 224, "icuuc.dll", "uloc_getISO3Country").toCPointer<CFunction<(Long) -> Long>>()!!(address(localeID)).toCPointer<COpaque>()

fun uloc_getISO3Country(localeID: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_getISO3Country(localeID?.getPointer(this)) }

fun uloc_getLCID(localeID: CPointer<*>?): UInt = proc(procs, 225, "icuuc.dll", "uloc_getLCID").toCPointer<CFunction<(Long) -> Int>>()!!(address(localeID)).toUInt()

fun uloc_getLCID(localeID: CValuesRef<*>?): UInt = memScoped { uloc_getLCID(localeID?.getPointer(this)) }

fun uloc_getDisplayLanguage(locale: CPointer<*>?, displayLocale: CPointer<*>?, language: CPointer<*>?, languageCapacity: Int, status: CPointer<*>?): Int = proc(procs, 226, "icuuc.dll", "uloc_getDisplayLanguage").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(locale), address(displayLocale), address(language), languageCapacity, address(status))

fun uloc_getDisplayLanguage(locale: CValuesRef<*>?, displayLocale: CValuesRef<*>?, language: CValuesRef<*>?, languageCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayLanguage(locale?.getPointer(this), displayLocale?.getPointer(this), language?.getPointer(this), languageCapacity, status?.getPointer(this)) }

fun uloc_getDisplayScript(locale: CPointer<*>?, displayLocale: CPointer<*>?, script: CPointer<*>?, scriptCapacity: Int, status: CPointer<*>?): Int = proc(procs, 227, "icuuc.dll", "uloc_getDisplayScript").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(locale), address(displayLocale), address(script), scriptCapacity, address(status))

fun uloc_getDisplayScript(locale: CValuesRef<*>?, displayLocale: CValuesRef<*>?, script: CValuesRef<*>?, scriptCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayScript(locale?.getPointer(this), displayLocale?.getPointer(this), script?.getPointer(this), scriptCapacity, status?.getPointer(this)) }

fun uloc_getDisplayCountry(locale: CPointer<*>?, displayLocale: CPointer<*>?, country: CPointer<*>?, countryCapacity: Int, status: CPointer<*>?): Int = proc(procs, 228, "icuuc.dll", "uloc_getDisplayCountry").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(locale), address(displayLocale), address(country), countryCapacity, address(status))

fun uloc_getDisplayCountry(locale: CValuesRef<*>?, displayLocale: CValuesRef<*>?, country: CValuesRef<*>?, countryCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayCountry(locale?.getPointer(this), displayLocale?.getPointer(this), country?.getPointer(this), countryCapacity, status?.getPointer(this)) }

fun uloc_getDisplayVariant(locale: CPointer<*>?, displayLocale: CPointer<*>?, variant: CPointer<*>?, variantCapacity: Int, status: CPointer<*>?): Int = proc(procs, 229, "icuuc.dll", "uloc_getDisplayVariant").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(locale), address(displayLocale), address(variant), variantCapacity, address(status))

fun uloc_getDisplayVariant(locale: CValuesRef<*>?, displayLocale: CValuesRef<*>?, variant: CValuesRef<*>?, variantCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayVariant(locale?.getPointer(this), displayLocale?.getPointer(this), variant?.getPointer(this), variantCapacity, status?.getPointer(this)) }

fun uloc_getDisplayKeyword(keyword: CPointer<*>?, displayLocale: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 230, "icuuc.dll", "uloc_getDisplayKeyword").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(keyword), address(displayLocale), address(dest), destCapacity, address(status))

fun uloc_getDisplayKeyword(keyword: CValuesRef<*>?, displayLocale: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayKeyword(keyword?.getPointer(this), displayLocale?.getPointer(this), dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uloc_getDisplayKeywordValue(locale: CPointer<*>?, keyword: CPointer<*>?, displayLocale: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 231, "icuuc.dll", "uloc_getDisplayKeywordValue").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(locale), address(keyword), address(displayLocale), address(dest), destCapacity, address(status))

fun uloc_getDisplayKeywordValue(locale: CValuesRef<*>?, keyword: CValuesRef<*>?, displayLocale: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getDisplayKeywordValue(locale?.getPointer(this), keyword?.getPointer(this), displayLocale?.getPointer(this), dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uloc_getDisplayName(localeID: CPointer<*>?, inLocaleID: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, err: CPointer<*>?): Int = proc(procs, 232, "icuuc.dll", "uloc_getDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(inLocaleID), address(result), maxResultSize, address(err))

fun uloc_getDisplayName(localeID: CValuesRef<*>?, inLocaleID: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getDisplayName(localeID?.getPointer(this), inLocaleID?.getPointer(this), result?.getPointer(this), maxResultSize, err?.getPointer(this)) }

fun uloc_getAvailable(n: Int): COpaquePointer? = proc(procs, 233, "icuuc.dll", "uloc_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(n).toCPointer<COpaque>()

fun uloc_countAvailable(): Int = proc(procs, 234, "icuuc.dll", "uloc_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun uloc_openAvailableByType(type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 235, "icu.dll", "uloc_openAvailableByType").toCPointer<CFunction<(Int, Long) -> Long>>()!!(type, address(status)).toCPointer<COpaque>()

fun uloc_openAvailableByType(type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_openAvailableByType(type, status?.getPointer(this)) }

fun uloc_getISOLanguages(): COpaquePointer? = proc(procs, 236, "icuuc.dll", "uloc_getISOLanguages").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun uloc_getISOCountries(): COpaquePointer? = proc(procs, 237, "icuuc.dll", "uloc_getISOCountries").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun uloc_getParent(localeID: CPointer<*>?, parent: CPointer<*>?, parentCapacity: Int, err: CPointer<*>?): Int = proc(procs, 238, "icuuc.dll", "uloc_getParent").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(parent), parentCapacity, address(err))

fun uloc_getParent(localeID: CValuesRef<*>?, parent: CValuesRef<*>?, parentCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getParent(localeID?.getPointer(this), parent?.getPointer(this), parentCapacity, err?.getPointer(this)) }

fun uloc_getBaseName(localeID: CPointer<*>?, name: CPointer<*>?, nameCapacity: Int, err: CPointer<*>?): Int = proc(procs, 239, "icuuc.dll", "uloc_getBaseName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(name), nameCapacity, address(err))

fun uloc_getBaseName(localeID: CValuesRef<*>?, name: CValuesRef<*>?, nameCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_getBaseName(localeID?.getPointer(this), name?.getPointer(this), nameCapacity, err?.getPointer(this)) }

fun uloc_openKeywords(localeID: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 240, "icuuc.dll", "uloc_openKeywords").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(localeID), address(status)).toCPointer<COpaque>()

fun uloc_openKeywords(localeID: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_openKeywords(localeID?.getPointer(this), status?.getPointer(this)) }

fun uloc_getKeywordValue(localeID: CPointer<*>?, keywordName: CPointer<*>?, buffer: CPointer<*>?, bufferCapacity: Int, status: CPointer<*>?): Int = proc(procs, 241, "icuuc.dll", "uloc_getKeywordValue").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(keywordName), address(buffer), bufferCapacity, address(status))

fun uloc_getKeywordValue(localeID: CValuesRef<*>?, keywordName: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getKeywordValue(localeID?.getPointer(this), keywordName?.getPointer(this), buffer?.getPointer(this), bufferCapacity, status?.getPointer(this)) }

fun uloc_setKeywordValue(keywordName: CPointer<*>?, keywordValue: CPointer<*>?, buffer: CPointer<*>?, bufferCapacity: Int, status: CPointer<*>?): Int = proc(procs, 242, "icuuc.dll", "uloc_setKeywordValue").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(keywordName), address(keywordValue), address(buffer), bufferCapacity, address(status))

fun uloc_setKeywordValue(keywordName: CValuesRef<*>?, keywordValue: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_setKeywordValue(keywordName?.getPointer(this), keywordValue?.getPointer(this), buffer?.getPointer(this), bufferCapacity, status?.getPointer(this)) }

fun uloc_isRightToLeft(locale: CPointer<*>?): Byte = proc(procs, 243, "icuuc.dll", "uloc_isRightToLeft").toCPointer<CFunction<(Long) -> Int>>()!!(address(locale)).toByte()

fun uloc_isRightToLeft(locale: CValuesRef<*>?): Byte = memScoped { uloc_isRightToLeft(locale?.getPointer(this)) }

fun uloc_getCharacterOrientation(localeId: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 244, "icuuc.dll", "uloc_getCharacterOrientation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(localeId), address(status))

fun uloc_getCharacterOrientation(localeId: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uloc_getCharacterOrientation(localeId?.getPointer(this), status?.getPointer(this)) }

fun uloc_getLineOrientation(localeId: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 245, "icuuc.dll", "uloc_getLineOrientation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(localeId), address(status))

fun uloc_getLineOrientation(localeId: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uloc_getLineOrientation(localeId?.getPointer(this), status?.getPointer(this)) }

fun uloc_acceptLanguageFromHTTP(result: CPointer<*>?, resultAvailable: Int, outResult: CPointer<*>?, httpAcceptLanguage: CPointer<*>?, availableLocales: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 246, "icuuc.dll", "uloc_acceptLanguageFromHTTP").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(result), resultAvailable, address(outResult), address(httpAcceptLanguage), address(availableLocales), address(status))

fun uloc_acceptLanguageFromHTTP(result: CValuesRef<*>?, resultAvailable: Int, outResult: CValuesRef<*>?, httpAcceptLanguage: CValuesRef<*>?, availableLocales: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uloc_acceptLanguageFromHTTP(result?.getPointer(this), resultAvailable, outResult?.getPointer(this), httpAcceptLanguage?.getPointer(this), availableLocales?.getPointer(this), status?.getPointer(this)) }

fun uloc_acceptLanguage(result: CPointer<*>?, resultAvailable: Int, outResult: CPointer<*>?, acceptList: CPointer<*>?, acceptListCount: Int, availableLocales: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 247, "icuuc.dll", "uloc_acceptLanguage").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(result), resultAvailable, address(outResult), address(acceptList), acceptListCount, address(availableLocales), address(status))

fun uloc_acceptLanguage(result: CValuesRef<*>?, resultAvailable: Int, outResult: CValuesRef<*>?, acceptList: CValuesRef<*>?, acceptListCount: Int, availableLocales: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uloc_acceptLanguage(result?.getPointer(this), resultAvailable, outResult?.getPointer(this), acceptList?.getPointer(this), acceptListCount, availableLocales?.getPointer(this), status?.getPointer(this)) }

fun uloc_getLocaleForLCID(hostID: UInt, locale: CPointer<*>?, localeCapacity: Int, status: CPointer<*>?): Int = proc(procs, 248, "icuuc.dll", "uloc_getLocaleForLCID").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(hostID.toInt(), address(locale), localeCapacity, address(status))

fun uloc_getLocaleForLCID(hostID: UInt, locale: CValuesRef<*>?, localeCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uloc_getLocaleForLCID(hostID, locale?.getPointer(this), localeCapacity, status?.getPointer(this)) }

fun uloc_addLikelySubtags(localeID: CPointer<*>?, maximizedLocaleID: CPointer<*>?, maximizedLocaleIDCapacity: Int, err: CPointer<*>?): Int = proc(procs, 249, "icuuc.dll", "uloc_addLikelySubtags").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(maximizedLocaleID), maximizedLocaleIDCapacity, address(err))

fun uloc_addLikelySubtags(localeID: CValuesRef<*>?, maximizedLocaleID: CValuesRef<*>?, maximizedLocaleIDCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_addLikelySubtags(localeID?.getPointer(this), maximizedLocaleID?.getPointer(this), maximizedLocaleIDCapacity, err?.getPointer(this)) }

fun uloc_minimizeSubtags(localeID: CPointer<*>?, minimizedLocaleID: CPointer<*>?, minimizedLocaleIDCapacity: Int, err: CPointer<*>?): Int = proc(procs, 250, "icuuc.dll", "uloc_minimizeSubtags").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(localeID), address(minimizedLocaleID), minimizedLocaleIDCapacity, address(err))

fun uloc_minimizeSubtags(localeID: CValuesRef<*>?, minimizedLocaleID: CValuesRef<*>?, minimizedLocaleIDCapacity: Int, err: CValuesRef<*>?): Int = memScoped { uloc_minimizeSubtags(localeID?.getPointer(this), minimizedLocaleID?.getPointer(this), minimizedLocaleIDCapacity, err?.getPointer(this)) }

fun uloc_forLanguageTag(langtag: CPointer<*>?, localeID: CPointer<*>?, localeIDCapacity: Int, parsedLength: CPointer<*>?, err: CPointer<*>?): Int = proc(procs, 251, "icuuc.dll", "uloc_forLanguageTag").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(langtag), address(localeID), localeIDCapacity, address(parsedLength), address(err))

fun uloc_forLanguageTag(langtag: CValuesRef<*>?, localeID: CValuesRef<*>?, localeIDCapacity: Int, parsedLength: CValuesRef<*>?, err: CValuesRef<*>?): Int = memScoped { uloc_forLanguageTag(langtag?.getPointer(this), localeID?.getPointer(this), localeIDCapacity, parsedLength?.getPointer(this), err?.getPointer(this)) }

fun uloc_toLanguageTag(localeID: CPointer<*>?, langtag: CPointer<*>?, langtagCapacity: Int, strict: Byte, err: CPointer<*>?): Int = proc(procs, 252, "icuuc.dll", "uloc_toLanguageTag").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(localeID), address(langtag), langtagCapacity, strict.toInt(), address(err))

fun uloc_toLanguageTag(localeID: CValuesRef<*>?, langtag: CValuesRef<*>?, langtagCapacity: Int, strict: Byte, err: CValuesRef<*>?): Int = memScoped { uloc_toLanguageTag(localeID?.getPointer(this), langtag?.getPointer(this), langtagCapacity, strict, err?.getPointer(this)) }

fun uloc_toUnicodeLocaleKey(keyword: CPointer<*>?): COpaquePointer? = proc(procs, 253, "icuuc.dll", "uloc_toUnicodeLocaleKey").toCPointer<CFunction<(Long) -> Long>>()!!(address(keyword)).toCPointer<COpaque>()

fun uloc_toUnicodeLocaleKey(keyword: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_toUnicodeLocaleKey(keyword?.getPointer(this)) }

fun uloc_toUnicodeLocaleType(keyword: CPointer<*>?, value0: CPointer<*>?): COpaquePointer? = proc(procs, 254, "icuuc.dll", "uloc_toUnicodeLocaleType").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(keyword), address(value0)).toCPointer<COpaque>()

fun uloc_toUnicodeLocaleType(keyword: CValuesRef<*>?, value0: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_toUnicodeLocaleType(keyword?.getPointer(this), value0?.getPointer(this)) }

fun uloc_toLegacyKey(keyword: CPointer<*>?): COpaquePointer? = proc(procs, 255, "icuuc.dll", "uloc_toLegacyKey").toCPointer<CFunction<(Long) -> Long>>()!!(address(keyword)).toCPointer<COpaque>()

fun uloc_toLegacyKey(keyword: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_toLegacyKey(keyword?.getPointer(this)) }

fun uloc_toLegacyType(keyword: CPointer<*>?, value0: CPointer<*>?): COpaquePointer? = proc(procs, 256, "icuuc.dll", "uloc_toLegacyType").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(keyword), address(value0)).toCPointer<COpaque>()

fun uloc_toLegacyType(keyword: CValuesRef<*>?, value0: CValuesRef<*>?): COpaquePointer? = memScoped { uloc_toLegacyType(keyword?.getPointer(this), value0?.getPointer(this)) }

fun ures_open(packageName: CPointer<*>?, locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 257, "icuuc.dll", "ures_open").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(packageName), address(locale), address(status)).toCPointer<COpaque>()

fun ures_open(packageName: CValuesRef<*>?, locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_open(packageName?.getPointer(this), locale?.getPointer(this), status?.getPointer(this)) }

fun ures_openDirect(packageName: CPointer<*>?, locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 258, "icuuc.dll", "ures_openDirect").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(packageName), address(locale), address(status)).toCPointer<COpaque>()

fun ures_openDirect(packageName: CValuesRef<*>?, locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_openDirect(packageName?.getPointer(this), locale?.getPointer(this), status?.getPointer(this)) }

fun ures_openU(packageName: CPointer<*>?, locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 259, "icuuc.dll", "ures_openU").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(packageName), address(locale), address(status)).toCPointer<COpaque>()

fun ures_openU(packageName: CValuesRef<*>?, locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_openU(packageName?.getPointer(this), locale?.getPointer(this), status?.getPointer(this)) }

fun ures_close(resourceBundle: CPointer<*>?): Unit = proc(procs, 260, "icuuc.dll", "ures_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(resourceBundle))

fun ures_close(resourceBundle: CValuesRef<*>?): Unit = memScoped { ures_close(resourceBundle?.getPointer(this)) }

fun ures_getVersion(resB: CPointer<*>?, versionInfo: CPointer<*>?): Unit = proc(procs, 261, "icuuc.dll", "ures_getVersion").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(resB), address(versionInfo))

fun ures_getVersion(resB: CValuesRef<*>?, versionInfo: CValuesRef<*>?): Unit = memScoped { ures_getVersion(resB?.getPointer(this), versionInfo?.getPointer(this)) }

fun ures_getLocaleByType(resourceBundle: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 262, "icuuc.dll", "ures_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(resourceBundle), type, address(status)).toCPointer<COpaque>()

fun ures_getLocaleByType(resourceBundle: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getLocaleByType(resourceBundle?.getPointer(this), type, status?.getPointer(this)) }

fun ures_getString(resourceBundle: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 263, "icuuc.dll", "ures_getString").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(len), address(status)).toCPointer<COpaque>()

fun ures_getString(resourceBundle: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getString(resourceBundle?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ures_getUTF8String(resB: CPointer<*>?, dest: CPointer<*>?, length: CPointer<*>?, forceCopy: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 264, "icuuc.dll", "ures_getUTF8String").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Long>>()!!(address(resB), address(dest), address(length), forceCopy.toInt(), address(status)).toCPointer<COpaque>()

fun ures_getUTF8String(resB: CValuesRef<*>?, dest: CValuesRef<*>?, length: CValuesRef<*>?, forceCopy: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getUTF8String(resB?.getPointer(this), dest?.getPointer(this), length?.getPointer(this), forceCopy, status?.getPointer(this)) }

fun ures_getBinary(resourceBundle: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 265, "icuuc.dll", "ures_getBinary").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(len), address(status)).toCPointer<COpaque>()

fun ures_getBinary(resourceBundle: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getBinary(resourceBundle?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ures_getIntVector(resourceBundle: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 266, "icuuc.dll", "ures_getIntVector").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(len), address(status)).toCPointer<COpaque>()

fun ures_getIntVector(resourceBundle: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getIntVector(resourceBundle?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ures_getUInt(resourceBundle: CPointer<*>?, status: CPointer<*>?): UInt = proc(procs, 267, "icuuc.dll", "ures_getUInt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(resourceBundle), address(status)).toUInt()

fun ures_getUInt(resourceBundle: CValuesRef<*>?, status: CValuesRef<*>?): UInt = memScoped { ures_getUInt(resourceBundle?.getPointer(this), status?.getPointer(this)) }

fun ures_getInt(resourceBundle: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 268, "icuuc.dll", "ures_getInt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(resourceBundle), address(status))

fun ures_getInt(resourceBundle: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ures_getInt(resourceBundle?.getPointer(this), status?.getPointer(this)) }

fun ures_getSize(resourceBundle: CPointer<*>?): Int = proc(procs, 269, "icuuc.dll", "ures_getSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(resourceBundle))

fun ures_getSize(resourceBundle: CValuesRef<*>?): Int = memScoped { ures_getSize(resourceBundle?.getPointer(this)) }

fun ures_getType(resourceBundle: CPointer<*>?): Int = proc(procs, 270, "icuuc.dll", "ures_getType").toCPointer<CFunction<(Long) -> Int>>()!!(address(resourceBundle))

fun ures_getType(resourceBundle: CValuesRef<*>?): Int = memScoped { ures_getType(resourceBundle?.getPointer(this)) }

fun ures_getKey(resourceBundle: CPointer<*>?): COpaquePointer? = proc(procs, 271, "icuuc.dll", "ures_getKey").toCPointer<CFunction<(Long) -> Long>>()!!(address(resourceBundle)).toCPointer<COpaque>()

fun ures_getKey(resourceBundle: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getKey(resourceBundle?.getPointer(this)) }

fun ures_resetIterator(resourceBundle: CPointer<*>?): Unit = proc(procs, 272, "icuuc.dll", "ures_resetIterator").toCPointer<CFunction<(Long) -> Unit>>()!!(address(resourceBundle))

fun ures_resetIterator(resourceBundle: CValuesRef<*>?): Unit = memScoped { ures_resetIterator(resourceBundle?.getPointer(this)) }

fun ures_hasNext(resourceBundle: CPointer<*>?): Byte = proc(procs, 273, "icuuc.dll", "ures_hasNext").toCPointer<CFunction<(Long) -> Int>>()!!(address(resourceBundle)).toByte()

fun ures_hasNext(resourceBundle: CValuesRef<*>?): Byte = memScoped { ures_hasNext(resourceBundle?.getPointer(this)) }

fun ures_getNextResource(resourceBundle: CPointer<*>?, fillIn: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 274, "icuuc.dll", "ures_getNextResource").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(fillIn), address(status)).toCPointer<COpaque>()

fun ures_getNextResource(resourceBundle: CValuesRef<*>?, fillIn: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getNextResource(resourceBundle?.getPointer(this), fillIn?.getPointer(this), status?.getPointer(this)) }

fun ures_getNextString(resourceBundle: CPointer<*>?, len: CPointer<*>?, key: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 275, "icuuc.dll", "ures_getNextString").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(len), address(key), address(status)).toCPointer<COpaque>()

fun ures_getNextString(resourceBundle: CValuesRef<*>?, len: CValuesRef<*>?, key: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getNextString(resourceBundle?.getPointer(this), len?.getPointer(this), key?.getPointer(this), status?.getPointer(this)) }

fun ures_getByIndex(resourceBundle: CPointer<*>?, indexR: Int, fillIn: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 276, "icuuc.dll", "ures_getByIndex").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(resourceBundle), indexR, address(fillIn), address(status)).toCPointer<COpaque>()

fun ures_getByIndex(resourceBundle: CValuesRef<*>?, indexR: Int, fillIn: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getByIndex(resourceBundle?.getPointer(this), indexR, fillIn?.getPointer(this), status?.getPointer(this)) }

fun ures_getStringByIndex(resourceBundle: CPointer<*>?, indexS: Int, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 277, "icuuc.dll", "ures_getStringByIndex").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(resourceBundle), indexS, address(len), address(status)).toCPointer<COpaque>()

fun ures_getStringByIndex(resourceBundle: CValuesRef<*>?, indexS: Int, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getStringByIndex(resourceBundle?.getPointer(this), indexS, len?.getPointer(this), status?.getPointer(this)) }

fun ures_getUTF8StringByIndex(resB: CPointer<*>?, stringIndex: Int, dest: CPointer<*>?, pLength: CPointer<*>?, forceCopy: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 278, "icuuc.dll", "ures_getUTF8StringByIndex").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(resB), stringIndex, address(dest), address(pLength), forceCopy.toInt(), address(status)).toCPointer<COpaque>()

fun ures_getUTF8StringByIndex(resB: CValuesRef<*>?, stringIndex: Int, dest: CValuesRef<*>?, pLength: CValuesRef<*>?, forceCopy: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getUTF8StringByIndex(resB?.getPointer(this), stringIndex, dest?.getPointer(this), pLength?.getPointer(this), forceCopy, status?.getPointer(this)) }

fun ures_getByKey(resourceBundle: CPointer<*>?, key: CPointer<*>?, fillIn: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 279, "icuuc.dll", "ures_getByKey").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(resourceBundle), address(key), address(fillIn), address(status)).toCPointer<COpaque>()

fun ures_getByKey(resourceBundle: CValuesRef<*>?, key: CValuesRef<*>?, fillIn: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getByKey(resourceBundle?.getPointer(this), key?.getPointer(this), fillIn?.getPointer(this), status?.getPointer(this)) }

fun ures_getStringByKey(resB: CPointer<*>?, key: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 280, "icuuc.dll", "ures_getStringByKey").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(resB), address(key), address(len), address(status)).toCPointer<COpaque>()

fun ures_getStringByKey(resB: CValuesRef<*>?, key: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getStringByKey(resB?.getPointer(this), key?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ures_getUTF8StringByKey(resB: CPointer<*>?, key: CPointer<*>?, dest: CPointer<*>?, pLength: CPointer<*>?, forceCopy: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 281, "icuuc.dll", "ures_getUTF8StringByKey").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(resB), address(key), address(dest), address(pLength), forceCopy.toInt(), address(status)).toCPointer<COpaque>()

fun ures_getUTF8StringByKey(resB: CValuesRef<*>?, key: CValuesRef<*>?, dest: CValuesRef<*>?, pLength: CValuesRef<*>?, forceCopy: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_getUTF8StringByKey(resB?.getPointer(this), key?.getPointer(this), dest?.getPointer(this), pLength?.getPointer(this), forceCopy, status?.getPointer(this)) }

fun ures_openAvailableLocales(packageName: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 282, "icuuc.dll", "ures_openAvailableLocales").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(packageName), address(status)).toCPointer<COpaque>()

fun ures_openAvailableLocales(packageName: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ures_openAvailableLocales(packageName?.getPointer(this), status?.getPointer(this)) }

fun uldn_open(locale: CPointer<*>?, dialectHandling: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 283, "icuuc.dll", "uldn_open").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(locale), dialectHandling, address(pErrorCode)).toCPointer<COpaque>()

fun uldn_open(locale: CValuesRef<*>?, dialectHandling: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { uldn_open(locale?.getPointer(this), dialectHandling, pErrorCode?.getPointer(this)) }

fun uldn_close(ldn: CPointer<*>?): Unit = proc(procs, 284, "icuuc.dll", "uldn_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ldn))

fun uldn_close(ldn: CValuesRef<*>?): Unit = memScoped { uldn_close(ldn?.getPointer(this)) }

fun uldn_getLocale(ldn: CPointer<*>?): COpaquePointer? = proc(procs, 285, "icuuc.dll", "uldn_getLocale").toCPointer<CFunction<(Long) -> Long>>()!!(address(ldn)).toCPointer<COpaque>()

fun uldn_getLocale(ldn: CValuesRef<*>?): COpaquePointer? = memScoped { uldn_getLocale(ldn?.getPointer(this)) }

fun uldn_getDialectHandling(ldn: CPointer<*>?): Int = proc(procs, 286, "icuuc.dll", "uldn_getDialectHandling").toCPointer<CFunction<(Long) -> Int>>()!!(address(ldn))

fun uldn_getDialectHandling(ldn: CValuesRef<*>?): Int = memScoped { uldn_getDialectHandling(ldn?.getPointer(this)) }

fun uldn_localeDisplayName(ldn: CPointer<*>?, locale: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 287, "icuuc.dll", "uldn_localeDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(locale), address(result), maxResultSize, address(pErrorCode))

fun uldn_localeDisplayName(ldn: CValuesRef<*>?, locale: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_localeDisplayName(ldn?.getPointer(this), locale?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_languageDisplayName(ldn: CPointer<*>?, lang: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 288, "icuuc.dll", "uldn_languageDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(lang), address(result), maxResultSize, address(pErrorCode))

fun uldn_languageDisplayName(ldn: CValuesRef<*>?, lang: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_languageDisplayName(ldn?.getPointer(this), lang?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_scriptDisplayName(ldn: CPointer<*>?, script: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 289, "icuuc.dll", "uldn_scriptDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(script), address(result), maxResultSize, address(pErrorCode))

fun uldn_scriptDisplayName(ldn: CValuesRef<*>?, script: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_scriptDisplayName(ldn?.getPointer(this), script?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_scriptCodeDisplayName(ldn: CPointer<*>?, scriptCode: Int, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 290, "icuuc.dll", "uldn_scriptCodeDisplayName").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ldn), scriptCode, address(result), maxResultSize, address(pErrorCode))

fun uldn_scriptCodeDisplayName(ldn: CValuesRef<*>?, scriptCode: Int, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_scriptCodeDisplayName(ldn?.getPointer(this), scriptCode, result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_regionDisplayName(ldn: CPointer<*>?, region: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 291, "icuuc.dll", "uldn_regionDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(region), address(result), maxResultSize, address(pErrorCode))

fun uldn_regionDisplayName(ldn: CValuesRef<*>?, region: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_regionDisplayName(ldn?.getPointer(this), region?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_variantDisplayName(ldn: CPointer<*>?, variant: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 292, "icuuc.dll", "uldn_variantDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(variant), address(result), maxResultSize, address(pErrorCode))

fun uldn_variantDisplayName(ldn: CValuesRef<*>?, variant: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_variantDisplayName(ldn?.getPointer(this), variant?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_keyDisplayName(ldn: CPointer<*>?, key: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 293, "icuuc.dll", "uldn_keyDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(key), address(result), maxResultSize, address(pErrorCode))

fun uldn_keyDisplayName(ldn: CValuesRef<*>?, key: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_keyDisplayName(ldn?.getPointer(this), key?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_keyValueDisplayName(ldn: CPointer<*>?, key: CPointer<*>?, value0: CPointer<*>?, result: CPointer<*>?, maxResultSize: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 294, "icuuc.dll", "uldn_keyValueDisplayName").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ldn), address(key), address(value0), address(result), maxResultSize, address(pErrorCode))

fun uldn_keyValueDisplayName(ldn: CValuesRef<*>?, key: CValuesRef<*>?, value0: CValuesRef<*>?, result: CValuesRef<*>?, maxResultSize: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_keyValueDisplayName(ldn?.getPointer(this), key?.getPointer(this), value0?.getPointer(this), result?.getPointer(this), maxResultSize, pErrorCode?.getPointer(this)) }

fun uldn_openForContext(locale: CPointer<*>?, contexts: CPointer<*>?, length: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 295, "icuuc.dll", "uldn_openForContext").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(locale), address(contexts), length, address(pErrorCode)).toCPointer<COpaque>()

fun uldn_openForContext(locale: CValuesRef<*>?, contexts: CValuesRef<*>?, length: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { uldn_openForContext(locale?.getPointer(this), contexts?.getPointer(this), length, pErrorCode?.getPointer(this)) }

fun uldn_getContext(ldn: CPointer<*>?, type: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 296, "icuuc.dll", "uldn_getContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ldn), type, address(pErrorCode))

fun uldn_getContext(ldn: CValuesRef<*>?, type: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uldn_getContext(ldn?.getPointer(this), type, pErrorCode?.getPointer(this)) }

fun ucurr_forLocale(locale: CPointer<*>?, buff: CPointer<*>?, buffCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 297, "icuuc.dll", "ucurr_forLocale").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(locale), address(buff), buffCapacity, address(ec))

fun ucurr_forLocale(locale: CValuesRef<*>?, buff: CValuesRef<*>?, buffCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { ucurr_forLocale(locale?.getPointer(this), buff?.getPointer(this), buffCapacity, ec?.getPointer(this)) }

fun ucurr_register(isoCode: CPointer<*>?, locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 298, "icuuc.dll", "ucurr_register").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(isoCode), address(locale), address(status)).toCPointer<COpaque>()

fun ucurr_register(isoCode: CValuesRef<*>?, locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucurr_register(isoCode?.getPointer(this), locale?.getPointer(this), status?.getPointer(this)) }

fun ucurr_unregister(key: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 299, "icuuc.dll", "ucurr_unregister").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(key), address(status)).toByte()

fun ucurr_unregister(key: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { ucurr_unregister(key?.getPointer(this), status?.getPointer(this)) }

fun ucurr_getName(currency: CPointer<*>?, locale: CPointer<*>?, nameStyle: Int, isChoiceFormat: CPointer<*>?, len: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 300, "icuuc.dll", "ucurr_getName").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Long>>()!!(address(currency), address(locale), nameStyle, address(isChoiceFormat), address(len), address(ec)).toCPointer<COpaque>()

fun ucurr_getName(currency: CValuesRef<*>?, locale: CValuesRef<*>?, nameStyle: Int, isChoiceFormat: CValuesRef<*>?, len: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucurr_getName(currency?.getPointer(this), locale?.getPointer(this), nameStyle, isChoiceFormat?.getPointer(this), len?.getPointer(this), ec?.getPointer(this)) }

fun ucurr_getPluralName(currency: CPointer<*>?, locale: CPointer<*>?, isChoiceFormat: CPointer<*>?, pluralCount: CPointer<*>?, len: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 301, "icuuc.dll", "ucurr_getPluralName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Long>>()!!(address(currency), address(locale), address(isChoiceFormat), address(pluralCount), address(len), address(ec)).toCPointer<COpaque>()

fun ucurr_getPluralName(currency: CValuesRef<*>?, locale: CValuesRef<*>?, isChoiceFormat: CValuesRef<*>?, pluralCount: CValuesRef<*>?, len: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucurr_getPluralName(currency?.getPointer(this), locale?.getPointer(this), isChoiceFormat?.getPointer(this), pluralCount?.getPointer(this), len?.getPointer(this), ec?.getPointer(this)) }

fun ucurr_getDefaultFractionDigits(currency: CPointer<*>?, ec: CPointer<*>?): Int = proc(procs, 302, "icuuc.dll", "ucurr_getDefaultFractionDigits").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(currency), address(ec))

fun ucurr_getDefaultFractionDigits(currency: CValuesRef<*>?, ec: CValuesRef<*>?): Int = memScoped { ucurr_getDefaultFractionDigits(currency?.getPointer(this), ec?.getPointer(this)) }

fun ucurr_getDefaultFractionDigitsForUsage(currency: CPointer<*>?, usage: Int, ec: CPointer<*>?): Int = proc(procs, 303, "icuuc.dll", "ucurr_getDefaultFractionDigitsForUsage").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(currency), usage, address(ec))

fun ucurr_getDefaultFractionDigitsForUsage(currency: CValuesRef<*>?, usage: Int, ec: CValuesRef<*>?): Int = memScoped { ucurr_getDefaultFractionDigitsForUsage(currency?.getPointer(this), usage, ec?.getPointer(this)) }

fun ucurr_getRoundingIncrement(currency: CPointer<*>?, ec: CPointer<*>?): Double = proc(procs, 304, "icuuc.dll", "ucurr_getRoundingIncrement").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(currency), address(ec))

fun ucurr_getRoundingIncrement(currency: CValuesRef<*>?, ec: CValuesRef<*>?): Double = memScoped { ucurr_getRoundingIncrement(currency?.getPointer(this), ec?.getPointer(this)) }

fun ucurr_getRoundingIncrementForUsage(currency: CPointer<*>?, usage: Int, ec: CPointer<*>?): Double = proc(procs, 305, "icuuc.dll", "ucurr_getRoundingIncrementForUsage").toCPointer<CFunction<(Long, Int, Long) -> Double>>()!!(address(currency), usage, address(ec))

fun ucurr_getRoundingIncrementForUsage(currency: CValuesRef<*>?, usage: Int, ec: CValuesRef<*>?): Double = memScoped { ucurr_getRoundingIncrementForUsage(currency?.getPointer(this), usage, ec?.getPointer(this)) }

fun ucurr_openISOCurrencies(currType: UInt, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 306, "icuuc.dll", "ucurr_openISOCurrencies").toCPointer<CFunction<(Int, Long) -> Long>>()!!(currType.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun ucurr_openISOCurrencies(currType: UInt, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucurr_openISOCurrencies(currType, pErrorCode?.getPointer(this)) }

fun ucurr_isAvailable(isoCode: CPointer<*>?, from: Double, to: Double, errorCode: CPointer<*>?): Byte = proc(procs, 307, "icuuc.dll", "ucurr_isAvailable").toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(isoCode), from, to, address(errorCode)).toByte()

fun ucurr_isAvailable(isoCode: CValuesRef<*>?, from: Double, to: Double, errorCode: CValuesRef<*>?): Byte = memScoped { ucurr_isAvailable(isoCode?.getPointer(this), from, to, errorCode?.getPointer(this)) }

fun ucurr_countCurrencies(locale: CPointer<*>?, date: Double, ec: CPointer<*>?): Int = proc(procs, 308, "icuuc.dll", "ucurr_countCurrencies").toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(locale), date, address(ec))

fun ucurr_countCurrencies(locale: CValuesRef<*>?, date: Double, ec: CValuesRef<*>?): Int = memScoped { ucurr_countCurrencies(locale?.getPointer(this), date, ec?.getPointer(this)) }

fun ucurr_forLocaleAndDate(locale: CPointer<*>?, date: Double, index: Int, buff: CPointer<*>?, buffCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 309, "icuuc.dll", "ucurr_forLocaleAndDate").toCPointer<CFunction<(Long, Double, Int, Long, Int, Long) -> Int>>()!!(address(locale), date, index, address(buff), buffCapacity, address(ec))

fun ucurr_forLocaleAndDate(locale: CValuesRef<*>?, date: Double, index: Int, buff: CValuesRef<*>?, buffCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { ucurr_forLocaleAndDate(locale?.getPointer(this), date, index, buff?.getPointer(this), buffCapacity, ec?.getPointer(this)) }

fun ucurr_getKeywordValuesForLocale(key: CPointer<*>?, locale: CPointer<*>?, commonlyUsed: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 310, "icuuc.dll", "ucurr_getKeywordValuesForLocale").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(key), address(locale), commonlyUsed.toInt(), address(status)).toCPointer<COpaque>()

fun ucurr_getKeywordValuesForLocale(key: CValuesRef<*>?, locale: CValuesRef<*>?, commonlyUsed: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucurr_getKeywordValuesForLocale(key?.getPointer(this), locale?.getPointer(this), commonlyUsed, status?.getPointer(this)) }

fun ucurr_getNumericCode(currency: CPointer<*>?): Int = proc(procs, 311, "icuuc.dll", "ucurr_getNumericCode").toCPointer<CFunction<(Long) -> Int>>()!!(address(currency))

fun ucurr_getNumericCode(currency: CValuesRef<*>?): Int = memScoped { ucurr_getNumericCode(currency?.getPointer(this)) }

fun ucpmap_get(map: CPointer<*>?, c: Int): UInt = proc(procs, 312, "icu.dll", "ucpmap_get").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(map), c).toUInt()

fun ucpmap_get(map: CValuesRef<*>?, c: Int): UInt = memScoped { ucpmap_get(map?.getPointer(this), c) }

fun ucpmap_getRange(map: CPointer<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CPointer<*>?, context: CPointer<*>?, pValue: CPointer<*>?): Int = proc(procs, 313, "icu.dll", "ucpmap_getRange").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(map), start, option, surrogateValue.toInt(), address(filter), address(context), address(pValue))

fun ucpmap_getRange(map: CValuesRef<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CValuesRef<*>?, context: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { ucpmap_getRange(map?.getPointer(this), start, option, surrogateValue, filter?.getPointer(this), context?.getPointer(this), pValue?.getPointer(this)) }

fun ucptrie_openFromBinary(type: Int, valueWidth: Int, data: CPointer<*>?, length: Int, pActualLength: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 314, "icu.dll", "ucptrie_openFromBinary").toCPointer<CFunction<(Int, Int, Long, Int, Long, Long) -> Long>>()!!(type, valueWidth, address(data), length, address(pActualLength), address(pErrorCode)).toCPointer<COpaque>()

fun ucptrie_openFromBinary(type: Int, valueWidth: Int, data: CValuesRef<*>?, length: Int, pActualLength: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucptrie_openFromBinary(type, valueWidth, data?.getPointer(this), length, pActualLength?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucptrie_close(trie: CPointer<*>?): Unit = proc(procs, 315, "icu.dll", "ucptrie_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(trie))

fun ucptrie_close(trie: CValuesRef<*>?): Unit = memScoped { ucptrie_close(trie?.getPointer(this)) }

fun ucptrie_getType(trie: CPointer<*>?): Int = proc(procs, 316, "icu.dll", "ucptrie_getType").toCPointer<CFunction<(Long) -> Int>>()!!(address(trie))

fun ucptrie_getType(trie: CValuesRef<*>?): Int = memScoped { ucptrie_getType(trie?.getPointer(this)) }

fun ucptrie_getValueWidth(trie: CPointer<*>?): Int = proc(procs, 317, "icu.dll", "ucptrie_getValueWidth").toCPointer<CFunction<(Long) -> Int>>()!!(address(trie))

fun ucptrie_getValueWidth(trie: CValuesRef<*>?): Int = memScoped { ucptrie_getValueWidth(trie?.getPointer(this)) }

fun ucptrie_get(trie: CPointer<*>?, c: Int): UInt = proc(procs, 318, "icu.dll", "ucptrie_get").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(trie), c).toUInt()

fun ucptrie_get(trie: CValuesRef<*>?, c: Int): UInt = memScoped { ucptrie_get(trie?.getPointer(this), c) }

fun ucptrie_getRange(trie: CPointer<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CPointer<*>?, context: CPointer<*>?, pValue: CPointer<*>?): Int = proc(procs, 319, "icu.dll", "ucptrie_getRange").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(trie), start, option, surrogateValue.toInt(), address(filter), address(context), address(pValue))

fun ucptrie_getRange(trie: CValuesRef<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CValuesRef<*>?, context: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { ucptrie_getRange(trie?.getPointer(this), start, option, surrogateValue, filter?.getPointer(this), context?.getPointer(this), pValue?.getPointer(this)) }

fun ucptrie_toBinary(trie: CPointer<*>?, data: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 320, "icu.dll", "ucptrie_toBinary").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(trie), address(data), capacity, address(pErrorCode))

fun ucptrie_toBinary(trie: CValuesRef<*>?, data: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucptrie_toBinary(trie?.getPointer(this), data?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun ucptrie_internalSmallIndex(trie: CPointer<*>?, c: Int): Int = proc(procs, 321, "icu.dll", "ucptrie_internalSmallIndex").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(trie), c)

fun ucptrie_internalSmallIndex(trie: CValuesRef<*>?, c: Int): Int = memScoped { ucptrie_internalSmallIndex(trie?.getPointer(this), c) }

fun ucptrie_internalSmallU8Index(trie: CPointer<*>?, lt1: Int, t2: UByte, t3: UByte): Int = proc(procs, 322, "icu.dll", "ucptrie_internalSmallU8Index").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(trie), lt1, t2.toInt(), t3.toInt())

fun ucptrie_internalSmallU8Index(trie: CValuesRef<*>?, lt1: Int, t2: UByte, t3: UByte): Int = memScoped { ucptrie_internalSmallU8Index(trie?.getPointer(this), lt1, t2, t3) }

fun ucptrie_internalU8PrevIndex(trie: CPointer<*>?, c: Int, start: CPointer<*>?, src: CPointer<*>?): Int = proc(procs, 323, "icu.dll", "ucptrie_internalU8PrevIndex").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(trie), c, address(start), address(src))

fun ucptrie_internalU8PrevIndex(trie: CValuesRef<*>?, c: Int, start: CValuesRef<*>?, src: CValuesRef<*>?): Int = memScoped { ucptrie_internalU8PrevIndex(trie?.getPointer(this), c, start?.getPointer(this), src?.getPointer(this)) }

fun umutablecptrie_open(initialValue: UInt, errorValue: UInt, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 324, "icu.dll", "umutablecptrie_open").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(initialValue.toInt(), errorValue.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun umutablecptrie_open(initialValue: UInt, errorValue: UInt, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { umutablecptrie_open(initialValue, errorValue, pErrorCode?.getPointer(this)) }

fun umutablecptrie_clone(other: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 325, "icu.dll", "umutablecptrie_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(other), address(pErrorCode)).toCPointer<COpaque>()

fun umutablecptrie_clone(other: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { umutablecptrie_clone(other?.getPointer(this), pErrorCode?.getPointer(this)) }

fun umutablecptrie_close(trie: CPointer<*>?): Unit = proc(procs, 326, "icu.dll", "umutablecptrie_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(trie))

fun umutablecptrie_close(trie: CValuesRef<*>?): Unit = memScoped { umutablecptrie_close(trie?.getPointer(this)) }

fun umutablecptrie_fromUCPMap(map: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 327, "icu.dll", "umutablecptrie_fromUCPMap").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(map), address(pErrorCode)).toCPointer<COpaque>()

fun umutablecptrie_fromUCPMap(map: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { umutablecptrie_fromUCPMap(map?.getPointer(this), pErrorCode?.getPointer(this)) }

fun umutablecptrie_fromUCPTrie(trie: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 328, "icu.dll", "umutablecptrie_fromUCPTrie").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(trie), address(pErrorCode)).toCPointer<COpaque>()

fun umutablecptrie_fromUCPTrie(trie: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { umutablecptrie_fromUCPTrie(trie?.getPointer(this), pErrorCode?.getPointer(this)) }

fun umutablecptrie_get(trie: CPointer<*>?, c: Int): UInt = proc(procs, 329, "icu.dll", "umutablecptrie_get").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(trie), c).toUInt()

fun umutablecptrie_get(trie: CValuesRef<*>?, c: Int): UInt = memScoped { umutablecptrie_get(trie?.getPointer(this), c) }

fun umutablecptrie_getRange(trie: CPointer<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CPointer<*>?, context: CPointer<*>?, pValue: CPointer<*>?): Int = proc(procs, 330, "icu.dll", "umutablecptrie_getRange").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(trie), start, option, surrogateValue.toInt(), address(filter), address(context), address(pValue))

fun umutablecptrie_getRange(trie: CValuesRef<*>?, start: Int, option: Int, surrogateValue: UInt, filter: CValuesRef<*>?, context: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { umutablecptrie_getRange(trie?.getPointer(this), start, option, surrogateValue, filter?.getPointer(this), context?.getPointer(this), pValue?.getPointer(this)) }

fun umutablecptrie_set(trie: CPointer<*>?, c: Int, value0: UInt, pErrorCode: CPointer<*>?): Unit = proc(procs, 331, "icu.dll", "umutablecptrie_set").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(trie), c, value0.toInt(), address(pErrorCode))

fun umutablecptrie_set(trie: CValuesRef<*>?, c: Int, value0: UInt, pErrorCode: CValuesRef<*>?): Unit = memScoped { umutablecptrie_set(trie?.getPointer(this), c, value0, pErrorCode?.getPointer(this)) }

fun umutablecptrie_setRange(trie: CPointer<*>?, start: Int, end: Int, value0: UInt, pErrorCode: CPointer<*>?): Unit = proc(procs, 332, "icu.dll", "umutablecptrie_setRange").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Unit>>()!!(address(trie), start, end, value0.toInt(), address(pErrorCode))

fun umutablecptrie_setRange(trie: CValuesRef<*>?, start: Int, end: Int, value0: UInt, pErrorCode: CValuesRef<*>?): Unit = memScoped { umutablecptrie_setRange(trie?.getPointer(this), start, end, value0, pErrorCode?.getPointer(this)) }

fun umutablecptrie_buildImmutable(trie: CPointer<*>?, type: Int, valueWidth: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 333, "icu.dll", "umutablecptrie_buildImmutable").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(trie), type, valueWidth, address(pErrorCode)).toCPointer<COpaque>()

fun umutablecptrie_buildImmutable(trie: CValuesRef<*>?, type: Int, valueWidth: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { umutablecptrie_buildImmutable(trie?.getPointer(this), type, valueWidth, pErrorCode?.getPointer(this)) }

fun UCNV_FROM_U_CALLBACK_STOP(context: CPointer<*>?, fromUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, codePoint: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 334, "icuuc.dll", "UCNV_FROM_U_CALLBACK_STOP").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Unit>>()!!(address(context), address(fromUArgs), address(codeUnits), length, codePoint, reason, address(err))

fun UCNV_FROM_U_CALLBACK_STOP(context: CValuesRef<*>?, fromUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, codePoint: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_FROM_U_CALLBACK_STOP(context?.getPointer(this), fromUArgs?.getPointer(this), codeUnits?.getPointer(this), length, codePoint, reason, err?.getPointer(this)) }

fun UCNV_TO_U_CALLBACK_STOP(context: CPointer<*>?, toUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 335, "icuuc.dll", "UCNV_TO_U_CALLBACK_STOP").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Unit>>()!!(address(context), address(toUArgs), address(codeUnits), length, reason, address(err))

fun UCNV_TO_U_CALLBACK_STOP(context: CValuesRef<*>?, toUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_TO_U_CALLBACK_STOP(context?.getPointer(this), toUArgs?.getPointer(this), codeUnits?.getPointer(this), length, reason, err?.getPointer(this)) }

fun UCNV_FROM_U_CALLBACK_SKIP(context: CPointer<*>?, fromUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, codePoint: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 336, "icuuc.dll", "UCNV_FROM_U_CALLBACK_SKIP").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Unit>>()!!(address(context), address(fromUArgs), address(codeUnits), length, codePoint, reason, address(err))

fun UCNV_FROM_U_CALLBACK_SKIP(context: CValuesRef<*>?, fromUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, codePoint: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_FROM_U_CALLBACK_SKIP(context?.getPointer(this), fromUArgs?.getPointer(this), codeUnits?.getPointer(this), length, codePoint, reason, err?.getPointer(this)) }

fun UCNV_FROM_U_CALLBACK_SUBSTITUTE(context: CPointer<*>?, fromUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, codePoint: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 337, "icuuc.dll", "UCNV_FROM_U_CALLBACK_SUBSTITUTE").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Unit>>()!!(address(context), address(fromUArgs), address(codeUnits), length, codePoint, reason, address(err))

fun UCNV_FROM_U_CALLBACK_SUBSTITUTE(context: CValuesRef<*>?, fromUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, codePoint: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_FROM_U_CALLBACK_SUBSTITUTE(context?.getPointer(this), fromUArgs?.getPointer(this), codeUnits?.getPointer(this), length, codePoint, reason, err?.getPointer(this)) }

fun UCNV_FROM_U_CALLBACK_ESCAPE(context: CPointer<*>?, fromUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, codePoint: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 338, "icuuc.dll", "UCNV_FROM_U_CALLBACK_ESCAPE").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Unit>>()!!(address(context), address(fromUArgs), address(codeUnits), length, codePoint, reason, address(err))

fun UCNV_FROM_U_CALLBACK_ESCAPE(context: CValuesRef<*>?, fromUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, codePoint: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_FROM_U_CALLBACK_ESCAPE(context?.getPointer(this), fromUArgs?.getPointer(this), codeUnits?.getPointer(this), length, codePoint, reason, err?.getPointer(this)) }

fun UCNV_TO_U_CALLBACK_SKIP(context: CPointer<*>?, toUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 339, "icuuc.dll", "UCNV_TO_U_CALLBACK_SKIP").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Unit>>()!!(address(context), address(toUArgs), address(codeUnits), length, reason, address(err))

fun UCNV_TO_U_CALLBACK_SKIP(context: CValuesRef<*>?, toUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_TO_U_CALLBACK_SKIP(context?.getPointer(this), toUArgs?.getPointer(this), codeUnits?.getPointer(this), length, reason, err?.getPointer(this)) }

fun UCNV_TO_U_CALLBACK_SUBSTITUTE(context: CPointer<*>?, toUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 340, "icuuc.dll", "UCNV_TO_U_CALLBACK_SUBSTITUTE").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Unit>>()!!(address(context), address(toUArgs), address(codeUnits), length, reason, address(err))

fun UCNV_TO_U_CALLBACK_SUBSTITUTE(context: CValuesRef<*>?, toUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_TO_U_CALLBACK_SUBSTITUTE(context?.getPointer(this), toUArgs?.getPointer(this), codeUnits?.getPointer(this), length, reason, err?.getPointer(this)) }

fun UCNV_TO_U_CALLBACK_ESCAPE(context: CPointer<*>?, toUArgs: CPointer<*>?, codeUnits: CPointer<*>?, length: Int, reason: Int, err: CPointer<*>?): Unit = proc(procs, 341, "icuuc.dll", "UCNV_TO_U_CALLBACK_ESCAPE").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Unit>>()!!(address(context), address(toUArgs), address(codeUnits), length, reason, address(err))

fun UCNV_TO_U_CALLBACK_ESCAPE(context: CValuesRef<*>?, toUArgs: CValuesRef<*>?, codeUnits: CValuesRef<*>?, length: Int, reason: Int, err: CValuesRef<*>?): Unit = memScoped { UCNV_TO_U_CALLBACK_ESCAPE(context?.getPointer(this), toUArgs?.getPointer(this), codeUnits?.getPointer(this), length, reason, err?.getPointer(this)) }

fun ucnv_compareNames(name1: CPointer<*>?, name2: CPointer<*>?): Int = proc(procs, 342, "icuuc.dll", "ucnv_compareNames").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(name1), address(name2))

fun ucnv_compareNames(name1: CValuesRef<*>?, name2: CValuesRef<*>?): Int = memScoped { ucnv_compareNames(name1?.getPointer(this), name2?.getPointer(this)) }

fun ucnv_open(converterName: CPointer<*>?, err: CPointer<*>?): COpaquePointer? = proc(procs, 343, "icuuc.dll", "ucnv_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(converterName), address(err)).toCPointer<COpaque>()

fun ucnv_open(converterName: CValuesRef<*>?, err: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_open(converterName?.getPointer(this), err?.getPointer(this)) }

fun ucnv_openU(name: CPointer<*>?, err: CPointer<*>?): COpaquePointer? = proc(procs, 344, "icuuc.dll", "ucnv_openU").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(name), address(err)).toCPointer<COpaque>()

fun ucnv_openU(name: CValuesRef<*>?, err: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_openU(name?.getPointer(this), err?.getPointer(this)) }

fun ucnv_openCCSID(codepage: Int, platform: Int, err: CPointer<*>?): COpaquePointer? = proc(procs, 345, "icuuc.dll", "ucnv_openCCSID").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(codepage, platform, address(err)).toCPointer<COpaque>()

fun ucnv_openCCSID(codepage: Int, platform: Int, err: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_openCCSID(codepage, platform, err?.getPointer(this)) }

fun ucnv_openPackage(packageName: CPointer<*>?, converterName: CPointer<*>?, err: CPointer<*>?): COpaquePointer? = proc(procs, 346, "icuuc.dll", "ucnv_openPackage").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(packageName), address(converterName), address(err)).toCPointer<COpaque>()

fun ucnv_openPackage(packageName: CValuesRef<*>?, converterName: CValuesRef<*>?, err: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_openPackage(packageName?.getPointer(this), converterName?.getPointer(this), err?.getPointer(this)) }

fun ucnv_safeClone(cnv: CPointer<*>?, stackBuffer: CPointer<*>?, pBufferSize: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 347, "icuuc.dll", "ucnv_safeClone").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(cnv), address(stackBuffer), address(pBufferSize), address(status)).toCPointer<COpaque>()

fun ucnv_safeClone(cnv: CValuesRef<*>?, stackBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_safeClone(cnv?.getPointer(this), stackBuffer?.getPointer(this), pBufferSize?.getPointer(this), status?.getPointer(this)) }

fun ucnv_clone(cnv: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 348, "icu.dll", "ucnv_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(cnv), address(status)).toCPointer<COpaque>()

fun ucnv_clone(cnv: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_clone(cnv?.getPointer(this), status?.getPointer(this)) }

fun ucnv_close(converter: CPointer<*>?): Unit = proc(procs, 349, "icuuc.dll", "ucnv_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(converter))

fun ucnv_close(converter: CValuesRef<*>?): Unit = memScoped { ucnv_close(converter?.getPointer(this)) }

fun ucnv_getSubstChars(converter: CPointer<*>?, subChars: CPointer<*>?, len: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 350, "icuuc.dll", "ucnv_getSubstChars").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(converter), address(subChars), address(len), address(err))

fun ucnv_getSubstChars(converter: CValuesRef<*>?, subChars: CValuesRef<*>?, len: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_getSubstChars(converter?.getPointer(this), subChars?.getPointer(this), len?.getPointer(this), err?.getPointer(this)) }

fun ucnv_setSubstChars(converter: CPointer<*>?, subChars: CPointer<*>?, len: Byte, err: CPointer<*>?): Unit = proc(procs, 351, "icuuc.dll", "ucnv_setSubstChars").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(converter), address(subChars), len.toInt(), address(err))

fun ucnv_setSubstChars(converter: CValuesRef<*>?, subChars: CValuesRef<*>?, len: Byte, err: CValuesRef<*>?): Unit = memScoped { ucnv_setSubstChars(converter?.getPointer(this), subChars?.getPointer(this), len, err?.getPointer(this)) }

fun ucnv_setSubstString(cnv: CPointer<*>?, s: CPointer<*>?, length: Int, err: CPointer<*>?): Unit = proc(procs, 352, "icuuc.dll", "ucnv_setSubstString").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(cnv), address(s), length, address(err))

fun ucnv_setSubstString(cnv: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_setSubstString(cnv?.getPointer(this), s?.getPointer(this), length, err?.getPointer(this)) }

fun ucnv_getInvalidChars(converter: CPointer<*>?, errBytes: CPointer<*>?, len: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 353, "icuuc.dll", "ucnv_getInvalidChars").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(converter), address(errBytes), address(len), address(err))

fun ucnv_getInvalidChars(converter: CValuesRef<*>?, errBytes: CValuesRef<*>?, len: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_getInvalidChars(converter?.getPointer(this), errBytes?.getPointer(this), len?.getPointer(this), err?.getPointer(this)) }

fun ucnv_getInvalidUChars(converter: CPointer<*>?, errUChars: CPointer<*>?, len: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 354, "icuuc.dll", "ucnv_getInvalidUChars").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(converter), address(errUChars), address(len), address(err))

fun ucnv_getInvalidUChars(converter: CValuesRef<*>?, errUChars: CValuesRef<*>?, len: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_getInvalidUChars(converter?.getPointer(this), errUChars?.getPointer(this), len?.getPointer(this), err?.getPointer(this)) }

fun ucnv_reset(converter: CPointer<*>?): Unit = proc(procs, 355, "icuuc.dll", "ucnv_reset").toCPointer<CFunction<(Long) -> Unit>>()!!(address(converter))

fun ucnv_reset(converter: CValuesRef<*>?): Unit = memScoped { ucnv_reset(converter?.getPointer(this)) }

fun ucnv_resetToUnicode(converter: CPointer<*>?): Unit = proc(procs, 356, "icuuc.dll", "ucnv_resetToUnicode").toCPointer<CFunction<(Long) -> Unit>>()!!(address(converter))

fun ucnv_resetToUnicode(converter: CValuesRef<*>?): Unit = memScoped { ucnv_resetToUnicode(converter?.getPointer(this)) }

fun ucnv_resetFromUnicode(converter: CPointer<*>?): Unit = proc(procs, 357, "icuuc.dll", "ucnv_resetFromUnicode").toCPointer<CFunction<(Long) -> Unit>>()!!(address(converter))

fun ucnv_resetFromUnicode(converter: CValuesRef<*>?): Unit = memScoped { ucnv_resetFromUnicode(converter?.getPointer(this)) }

fun ucnv_getMaxCharSize(converter: CPointer<*>?): Byte = proc(procs, 358, "icuuc.dll", "ucnv_getMaxCharSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(converter)).toByte()

fun ucnv_getMaxCharSize(converter: CValuesRef<*>?): Byte = memScoped { ucnv_getMaxCharSize(converter?.getPointer(this)) }

fun ucnv_getMinCharSize(converter: CPointer<*>?): Byte = proc(procs, 359, "icuuc.dll", "ucnv_getMinCharSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(converter)).toByte()

fun ucnv_getMinCharSize(converter: CValuesRef<*>?): Byte = memScoped { ucnv_getMinCharSize(converter?.getPointer(this)) }

fun ucnv_getDisplayName(converter: CPointer<*>?, displayLocale: CPointer<*>?, displayName: CPointer<*>?, displayNameCapacity: Int, err: CPointer<*>?): Int = proc(procs, 360, "icuuc.dll", "ucnv_getDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(converter), address(displayLocale), address(displayName), displayNameCapacity, address(err))

fun ucnv_getDisplayName(converter: CValuesRef<*>?, displayLocale: CValuesRef<*>?, displayName: CValuesRef<*>?, displayNameCapacity: Int, err: CValuesRef<*>?): Int = memScoped { ucnv_getDisplayName(converter?.getPointer(this), displayLocale?.getPointer(this), displayName?.getPointer(this), displayNameCapacity, err?.getPointer(this)) }

fun ucnv_getName(converter: CPointer<*>?, err: CPointer<*>?): COpaquePointer? = proc(procs, 361, "icuuc.dll", "ucnv_getName").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(converter), address(err)).toCPointer<COpaque>()

fun ucnv_getName(converter: CValuesRef<*>?, err: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_getName(converter?.getPointer(this), err?.getPointer(this)) }

fun ucnv_getCCSID(converter: CPointer<*>?, err: CPointer<*>?): Int = proc(procs, 362, "icuuc.dll", "ucnv_getCCSID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(converter), address(err))

fun ucnv_getCCSID(converter: CValuesRef<*>?, err: CValuesRef<*>?): Int = memScoped { ucnv_getCCSID(converter?.getPointer(this), err?.getPointer(this)) }

fun ucnv_getPlatform(converter: CPointer<*>?, err: CPointer<*>?): Int = proc(procs, 363, "icuuc.dll", "ucnv_getPlatform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(converter), address(err))

fun ucnv_getPlatform(converter: CValuesRef<*>?, err: CValuesRef<*>?): Int = memScoped { ucnv_getPlatform(converter?.getPointer(this), err?.getPointer(this)) }

fun ucnv_getType(converter: CPointer<*>?): Int = proc(procs, 364, "icuuc.dll", "ucnv_getType").toCPointer<CFunction<(Long) -> Int>>()!!(address(converter))

fun ucnv_getType(converter: CValuesRef<*>?): Int = memScoped { ucnv_getType(converter?.getPointer(this)) }

fun ucnv_getStarters(converter: CPointer<*>?, starters: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 365, "icuuc.dll", "ucnv_getStarters").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(converter), address(starters), address(err))

fun ucnv_getStarters(converter: CValuesRef<*>?, starters: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_getStarters(converter?.getPointer(this), starters?.getPointer(this), err?.getPointer(this)) }

fun ucnv_getUnicodeSet(cnv: CPointer<*>?, setFillIn: CPointer<*>?, whichSet: Int, pErrorCode: CPointer<*>?): Unit = proc(procs, 366, "icuuc.dll", "ucnv_getUnicodeSet").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(cnv), address(setFillIn), whichSet, address(pErrorCode))

fun ucnv_getUnicodeSet(cnv: CValuesRef<*>?, setFillIn: CValuesRef<*>?, whichSet: Int, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucnv_getUnicodeSet(cnv?.getPointer(this), setFillIn?.getPointer(this), whichSet, pErrorCode?.getPointer(this)) }

fun ucnv_getToUCallBack(converter: CPointer<*>?, action: CPointer<*>?, context: CPointer<*>?): Unit = proc(procs, 367, "icuuc.dll", "ucnv_getToUCallBack").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(converter), address(action), address(context))

fun ucnv_getToUCallBack(converter: CValuesRef<*>?, action: CValuesRef<*>?, context: CValuesRef<*>?): Unit = memScoped { ucnv_getToUCallBack(converter?.getPointer(this), action?.getPointer(this), context?.getPointer(this)) }

fun ucnv_getFromUCallBack(converter: CPointer<*>?, action: CPointer<*>?, context: CPointer<*>?): Unit = proc(procs, 368, "icuuc.dll", "ucnv_getFromUCallBack").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(converter), address(action), address(context))

fun ucnv_getFromUCallBack(converter: CValuesRef<*>?, action: CValuesRef<*>?, context: CValuesRef<*>?): Unit = memScoped { ucnv_getFromUCallBack(converter?.getPointer(this), action?.getPointer(this), context?.getPointer(this)) }

fun ucnv_setToUCallBack(converter: CPointer<*>?, newAction: CPointer<*>?, newContext: CPointer<*>?, oldAction: CPointer<*>?, oldContext: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 369, "icuuc.dll", "ucnv_setToUCallBack").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(address(converter), address(newAction), address(newContext), address(oldAction), address(oldContext), address(err))

fun ucnv_setToUCallBack(converter: CValuesRef<*>?, newAction: CValuesRef<*>?, newContext: CValuesRef<*>?, oldAction: CValuesRef<*>?, oldContext: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_setToUCallBack(converter?.getPointer(this), newAction?.getPointer(this), newContext?.getPointer(this), oldAction?.getPointer(this), oldContext?.getPointer(this), err?.getPointer(this)) }

fun ucnv_setFromUCallBack(converter: CPointer<*>?, newAction: CPointer<*>?, newContext: CPointer<*>?, oldAction: CPointer<*>?, oldContext: CPointer<*>?, err: CPointer<*>?): Unit = proc(procs, 370, "icuuc.dll", "ucnv_setFromUCallBack").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(address(converter), address(newAction), address(newContext), address(oldAction), address(oldContext), address(err))

fun ucnv_setFromUCallBack(converter: CValuesRef<*>?, newAction: CValuesRef<*>?, newContext: CValuesRef<*>?, oldAction: CValuesRef<*>?, oldContext: CValuesRef<*>?, err: CValuesRef<*>?): Unit = memScoped { ucnv_setFromUCallBack(converter?.getPointer(this), newAction?.getPointer(this), newContext?.getPointer(this), oldAction?.getPointer(this), oldContext?.getPointer(this), err?.getPointer(this)) }

fun ucnv_fromUnicode(converter: CPointer<*>?, target: CPointer<*>?, targetLimit: CPointer<*>?, source: CPointer<*>?, sourceLimit: CPointer<*>?, offsets: CPointer<*>?, flush: Byte, err: CPointer<*>?): Unit = proc(procs, 371, "icuuc.dll", "ucnv_fromUnicode").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(converter), address(target), address(targetLimit), address(source), address(sourceLimit), address(offsets), flush.toInt(), address(err))

fun ucnv_fromUnicode(converter: CValuesRef<*>?, target: CValuesRef<*>?, targetLimit: CValuesRef<*>?, source: CValuesRef<*>?, sourceLimit: CValuesRef<*>?, offsets: CValuesRef<*>?, flush: Byte, err: CValuesRef<*>?): Unit = memScoped { ucnv_fromUnicode(converter?.getPointer(this), target?.getPointer(this), targetLimit?.getPointer(this), source?.getPointer(this), sourceLimit?.getPointer(this), offsets?.getPointer(this), flush, err?.getPointer(this)) }

fun ucnv_toUnicode(converter: CPointer<*>?, target: CPointer<*>?, targetLimit: CPointer<*>?, source: CPointer<*>?, sourceLimit: CPointer<*>?, offsets: CPointer<*>?, flush: Byte, err: CPointer<*>?): Unit = proc(procs, 372, "icuuc.dll", "ucnv_toUnicode").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(converter), address(target), address(targetLimit), address(source), address(sourceLimit), address(offsets), flush.toInt(), address(err))

fun ucnv_toUnicode(converter: CValuesRef<*>?, target: CValuesRef<*>?, targetLimit: CValuesRef<*>?, source: CValuesRef<*>?, sourceLimit: CValuesRef<*>?, offsets: CValuesRef<*>?, flush: Byte, err: CValuesRef<*>?): Unit = memScoped { ucnv_toUnicode(converter?.getPointer(this), target?.getPointer(this), targetLimit?.getPointer(this), source?.getPointer(this), sourceLimit?.getPointer(this), offsets?.getPointer(this), flush, err?.getPointer(this)) }

fun ucnv_fromUChars(cnv: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 373, "icuuc.dll", "ucnv_fromUChars").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(cnv), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucnv_fromUChars(cnv: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucnv_fromUChars(cnv?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucnv_toUChars(cnv: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 374, "icuuc.dll", "ucnv_toUChars").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(cnv), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucnv_toUChars(cnv: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucnv_toUChars(cnv?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucnv_getNextUChar(converter: CPointer<*>?, source: CPointer<*>?, sourceLimit: CPointer<*>?, err: CPointer<*>?): Int = proc(procs, 375, "icuuc.dll", "ucnv_getNextUChar").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(converter), address(source), address(sourceLimit), address(err))

fun ucnv_getNextUChar(converter: CValuesRef<*>?, source: CValuesRef<*>?, sourceLimit: CValuesRef<*>?, err: CValuesRef<*>?): Int = memScoped { ucnv_getNextUChar(converter?.getPointer(this), source?.getPointer(this), sourceLimit?.getPointer(this), err?.getPointer(this)) }

fun ucnv_convertEx(targetCnv: CPointer<*>?, sourceCnv: CPointer<*>?, target: CPointer<*>?, targetLimit: CPointer<*>?, source: CPointer<*>?, sourceLimit: CPointer<*>?, pivotStart: CPointer<*>?, pivotSource: CPointer<*>?, pivotTarget: CPointer<*>?, pivotLimit: CPointer<*>?, reset: Byte, flush: Byte, pErrorCode: CPointer<*>?): Unit = proc(procs, 376, "icuuc.dll", "ucnv_convertEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Unit>>()!!(address(targetCnv), address(sourceCnv), address(target), address(targetLimit), address(source), address(sourceLimit), address(pivotStart), address(pivotSource), address(pivotTarget), address(pivotLimit), reset.toInt(), flush.toInt(), address(pErrorCode))

fun ucnv_convertEx(targetCnv: CValuesRef<*>?, sourceCnv: CValuesRef<*>?, target: CValuesRef<*>?, targetLimit: CValuesRef<*>?, source: CValuesRef<*>?, sourceLimit: CValuesRef<*>?, pivotStart: CValuesRef<*>?, pivotSource: CValuesRef<*>?, pivotTarget: CValuesRef<*>?, pivotLimit: CValuesRef<*>?, reset: Byte, flush: Byte, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucnv_convertEx(targetCnv?.getPointer(this), sourceCnv?.getPointer(this), target?.getPointer(this), targetLimit?.getPointer(this), source?.getPointer(this), sourceLimit?.getPointer(this), pivotStart?.getPointer(this), pivotSource?.getPointer(this), pivotTarget?.getPointer(this), pivotLimit?.getPointer(this), reset, flush, pErrorCode?.getPointer(this)) }

fun ucnv_convert(toConverterName: CPointer<*>?, fromConverterName: CPointer<*>?, target: CPointer<*>?, targetCapacity: Int, source: CPointer<*>?, sourceLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 377, "icuuc.dll", "ucnv_convert").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(toConverterName), address(fromConverterName), address(target), targetCapacity, address(source), sourceLength, address(pErrorCode))

fun ucnv_convert(toConverterName: CValuesRef<*>?, fromConverterName: CValuesRef<*>?, target: CValuesRef<*>?, targetCapacity: Int, source: CValuesRef<*>?, sourceLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucnv_convert(toConverterName?.getPointer(this), fromConverterName?.getPointer(this), target?.getPointer(this), targetCapacity, source?.getPointer(this), sourceLength, pErrorCode?.getPointer(this)) }

fun ucnv_toAlgorithmic(algorithmicType: Int, cnv: CPointer<*>?, target: CPointer<*>?, targetCapacity: Int, source: CPointer<*>?, sourceLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 378, "icuuc.dll", "ucnv_toAlgorithmic").toCPointer<CFunction<(Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(algorithmicType, address(cnv), address(target), targetCapacity, address(source), sourceLength, address(pErrorCode))

fun ucnv_toAlgorithmic(algorithmicType: Int, cnv: CValuesRef<*>?, target: CValuesRef<*>?, targetCapacity: Int, source: CValuesRef<*>?, sourceLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucnv_toAlgorithmic(algorithmicType, cnv?.getPointer(this), target?.getPointer(this), targetCapacity, source?.getPointer(this), sourceLength, pErrorCode?.getPointer(this)) }

fun ucnv_fromAlgorithmic(cnv: CPointer<*>?, algorithmicType: Int, target: CPointer<*>?, targetCapacity: Int, source: CPointer<*>?, sourceLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 379, "icuuc.dll", "ucnv_fromAlgorithmic").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(cnv), algorithmicType, address(target), targetCapacity, address(source), sourceLength, address(pErrorCode))

fun ucnv_fromAlgorithmic(cnv: CValuesRef<*>?, algorithmicType: Int, target: CValuesRef<*>?, targetCapacity: Int, source: CValuesRef<*>?, sourceLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucnv_fromAlgorithmic(cnv?.getPointer(this), algorithmicType, target?.getPointer(this), targetCapacity, source?.getPointer(this), sourceLength, pErrorCode?.getPointer(this)) }

fun ucnv_flushCache(): Int = proc(procs, 380, "icuuc.dll", "ucnv_flushCache").toCPointer<CFunction<() -> Int>>()!!()

fun ucnv_countAvailable(): Int = proc(procs, 381, "icuuc.dll", "ucnv_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun ucnv_getAvailableName(n: Int): COpaquePointer? = proc(procs, 382, "icuuc.dll", "ucnv_getAvailableName").toCPointer<CFunction<(Int) -> Long>>()!!(n).toCPointer<COpaque>()

fun ucnv_openAllNames(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 383, "icuuc.dll", "ucnv_openAllNames").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_openAllNames(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_openAllNames(pErrorCode?.getPointer(this)) }

fun ucnv_countAliases(alias: CPointer<*>?, pErrorCode: CPointer<*>?): UShort = proc(procs, 384, "icuuc.dll", "ucnv_countAliases").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(alias), address(pErrorCode)).toUShort()

fun ucnv_countAliases(alias: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): UShort = memScoped { ucnv_countAliases(alias?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_getAlias(alias: CPointer<*>?, n: UShort, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 385, "icuuc.dll", "ucnv_getAlias").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(alias), n.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_getAlias(alias: CValuesRef<*>?, n: UShort, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_getAlias(alias?.getPointer(this), n, pErrorCode?.getPointer(this)) }

fun ucnv_getAliases(alias: CPointer<*>?, aliases: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 386, "icuuc.dll", "ucnv_getAliases").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(alias), address(aliases), address(pErrorCode))

fun ucnv_getAliases(alias: CValuesRef<*>?, aliases: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucnv_getAliases(alias?.getPointer(this), aliases?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_openStandardNames(convName: CPointer<*>?, standard: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 387, "icuuc.dll", "ucnv_openStandardNames").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(convName), address(standard), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_openStandardNames(convName: CValuesRef<*>?, standard: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_openStandardNames(convName?.getPointer(this), standard?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_countStandards(): UShort = proc(procs, 388, "icuuc.dll", "ucnv_countStandards").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun ucnv_getStandard(n: UShort, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 389, "icuuc.dll", "ucnv_getStandard").toCPointer<CFunction<(Int, Long) -> Long>>()!!(n.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_getStandard(n: UShort, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_getStandard(n, pErrorCode?.getPointer(this)) }

fun ucnv_getStandardName(name: CPointer<*>?, standard: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 390, "icuuc.dll", "ucnv_getStandardName").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(name), address(standard), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_getStandardName(name: CValuesRef<*>?, standard: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_getStandardName(name?.getPointer(this), standard?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_getCanonicalName(alias: CPointer<*>?, standard: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 391, "icuuc.dll", "ucnv_getCanonicalName").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(alias), address(standard), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_getCanonicalName(alias: CValuesRef<*>?, standard: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_getCanonicalName(alias?.getPointer(this), standard?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_getDefaultName(): COpaquePointer? = proc(procs, 392, "icuuc.dll", "ucnv_getDefaultName").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ucnv_setDefaultName(name: CPointer<*>?): Unit = proc(procs, 393, "icuuc.dll", "ucnv_setDefaultName").toCPointer<CFunction<(Long) -> Unit>>()!!(address(name))

fun ucnv_setDefaultName(name: CValuesRef<*>?): Unit = memScoped { ucnv_setDefaultName(name?.getPointer(this)) }

fun ucnv_fixFileSeparator(cnv: CPointer<*>?, source: CPointer<*>?, sourceLen: Int): Unit = proc(procs, 394, "icuuc.dll", "ucnv_fixFileSeparator").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(cnv), address(source), sourceLen)

fun ucnv_fixFileSeparator(cnv: CValuesRef<*>?, source: CValuesRef<*>?, sourceLen: Int): Unit = memScoped { ucnv_fixFileSeparator(cnv?.getPointer(this), source?.getPointer(this), sourceLen) }

fun ucnv_isAmbiguous(cnv: CPointer<*>?): Byte = proc(procs, 395, "icuuc.dll", "ucnv_isAmbiguous").toCPointer<CFunction<(Long) -> Int>>()!!(address(cnv)).toByte()

fun ucnv_isAmbiguous(cnv: CValuesRef<*>?): Byte = memScoped { ucnv_isAmbiguous(cnv?.getPointer(this)) }

fun ucnv_setFallback(cnv: CPointer<*>?, usesFallback: Byte): Unit = proc(procs, 396, "icuuc.dll", "ucnv_setFallback").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(cnv), usesFallback.toInt())

fun ucnv_setFallback(cnv: CValuesRef<*>?, usesFallback: Byte): Unit = memScoped { ucnv_setFallback(cnv?.getPointer(this), usesFallback) }

fun ucnv_usesFallback(cnv: CPointer<*>?): Byte = proc(procs, 397, "icuuc.dll", "ucnv_usesFallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(cnv)).toByte()

fun ucnv_usesFallback(cnv: CValuesRef<*>?): Byte = memScoped { ucnv_usesFallback(cnv?.getPointer(this)) }

fun ucnv_detectUnicodeSignature(source: CPointer<*>?, sourceLength: Int, signatureLength: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 398, "icuuc.dll", "ucnv_detectUnicodeSignature").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(source), sourceLength, address(signatureLength), address(pErrorCode)).toCPointer<COpaque>()

fun ucnv_detectUnicodeSignature(source: CValuesRef<*>?, sourceLength: Int, signatureLength: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucnv_detectUnicodeSignature(source?.getPointer(this), sourceLength, signatureLength?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucnv_fromUCountPending(cnv: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 399, "icuuc.dll", "ucnv_fromUCountPending").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cnv), address(status))

fun ucnv_fromUCountPending(cnv: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucnv_fromUCountPending(cnv?.getPointer(this), status?.getPointer(this)) }

fun ucnv_toUCountPending(cnv: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 400, "icuuc.dll", "ucnv_toUCountPending").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cnv), address(status))

fun ucnv_toUCountPending(cnv: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucnv_toUCountPending(cnv?.getPointer(this), status?.getPointer(this)) }

fun ucnv_isFixedWidth(cnv: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 401, "icuuc.dll", "ucnv_isFixedWidth").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cnv), address(status)).toByte()

fun ucnv_isFixedWidth(cnv: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { ucnv_isFixedWidth(cnv?.getPointer(this), status?.getPointer(this)) }

fun ucnv_cbFromUWriteBytes(args: CPointer<*>?, source: CPointer<*>?, length: Int, offsetIndex: Int, err: CPointer<*>?): Unit = proc(procs, 402, "icuuc.dll", "ucnv_cbFromUWriteBytes").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Unit>>()!!(address(args), address(source), length, offsetIndex, address(err))

fun ucnv_cbFromUWriteBytes(args: CValuesRef<*>?, source: CValuesRef<*>?, length: Int, offsetIndex: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_cbFromUWriteBytes(args?.getPointer(this), source?.getPointer(this), length, offsetIndex, err?.getPointer(this)) }

fun ucnv_cbFromUWriteSub(args: CPointer<*>?, offsetIndex: Int, err: CPointer<*>?): Unit = proc(procs, 403, "icuuc.dll", "ucnv_cbFromUWriteSub").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(args), offsetIndex, address(err))

fun ucnv_cbFromUWriteSub(args: CValuesRef<*>?, offsetIndex: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_cbFromUWriteSub(args?.getPointer(this), offsetIndex, err?.getPointer(this)) }

fun ucnv_cbFromUWriteUChars(args: CPointer<*>?, source: CPointer<*>?, sourceLimit: CPointer<*>?, offsetIndex: Int, err: CPointer<*>?): Unit = proc(procs, 404, "icuuc.dll", "ucnv_cbFromUWriteUChars").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Unit>>()!!(address(args), address(source), address(sourceLimit), offsetIndex, address(err))

fun ucnv_cbFromUWriteUChars(args: CValuesRef<*>?, source: CValuesRef<*>?, sourceLimit: CValuesRef<*>?, offsetIndex: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_cbFromUWriteUChars(args?.getPointer(this), source?.getPointer(this), sourceLimit?.getPointer(this), offsetIndex, err?.getPointer(this)) }

fun ucnv_cbToUWriteUChars(args: CPointer<*>?, source: CPointer<*>?, length: Int, offsetIndex: Int, err: CPointer<*>?): Unit = proc(procs, 405, "icuuc.dll", "ucnv_cbToUWriteUChars").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Unit>>()!!(address(args), address(source), length, offsetIndex, address(err))

fun ucnv_cbToUWriteUChars(args: CValuesRef<*>?, source: CValuesRef<*>?, length: Int, offsetIndex: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_cbToUWriteUChars(args?.getPointer(this), source?.getPointer(this), length, offsetIndex, err?.getPointer(this)) }

fun ucnv_cbToUWriteSub(args: CPointer<*>?, offsetIndex: Int, err: CPointer<*>?): Unit = proc(procs, 406, "icuuc.dll", "ucnv_cbToUWriteSub").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(args), offsetIndex, address(err))

fun ucnv_cbToUWriteSub(args: CValuesRef<*>?, offsetIndex: Int, err: CValuesRef<*>?): Unit = memScoped { ucnv_cbToUWriteSub(args?.getPointer(this), offsetIndex, err?.getPointer(this)) }

fun u_init(status: CPointer<*>?): Unit = proc(procs, 407, "icuuc.dll", "u_init").toCPointer<CFunction<(Long) -> Unit>>()!!(address(status))

fun u_init(status: CValuesRef<*>?): Unit = memScoped { u_init(status?.getPointer(this)) }

fun u_cleanup(): Unit = proc(procs, 408, "icuuc.dll", "u_cleanup").toCPointer<CFunction<() -> Unit>>()!!()

fun u_setMemoryFunctions(context: CPointer<*>?, a: CPointer<*>?, r: CPointer<*>?, f: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 409, "icuuc.dll", "u_setMemoryFunctions").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(context), address(a), address(r), address(f), address(status))

fun u_setMemoryFunctions(context: CValuesRef<*>?, a: CValuesRef<*>?, r: CValuesRef<*>?, f: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { u_setMemoryFunctions(context?.getPointer(this), a?.getPointer(this), r?.getPointer(this), f?.getPointer(this), status?.getPointer(this)) }

fun u_catopen(name: CPointer<*>?, locale: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 410, "icuuc.dll", "u_catopen").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(name), address(locale), address(ec)).toCPointer<COpaque>()

fun u_catopen(name: CValuesRef<*>?, locale: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { u_catopen(name?.getPointer(this), locale?.getPointer(this), ec?.getPointer(this)) }

fun u_catclose(catd: CPointer<*>?): Unit = proc(procs, 411, "icuuc.dll", "u_catclose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(catd))

fun u_catclose(catd: CValuesRef<*>?): Unit = memScoped { u_catclose(catd?.getPointer(this)) }

fun u_catgets(catd: CPointer<*>?, set_num: Int, msg_num: Int, s: CPointer<*>?, len: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 412, "icuuc.dll", "u_catgets").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Long>>()!!(address(catd), set_num, msg_num, address(s), address(len), address(ec)).toCPointer<COpaque>()

fun u_catgets(catd: CValuesRef<*>?, set_num: Int, msg_num: Int, s: CValuesRef<*>?, len: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { u_catgets(catd?.getPointer(this), set_num, msg_num, s?.getPointer(this), len?.getPointer(this), ec?.getPointer(this)) }

fun u_hasBinaryProperty(c: Int, which: Int): Byte = proc(procs, 413, "icuuc.dll", "u_hasBinaryProperty").toCPointer<CFunction<(Int, Int) -> Int>>()!!(c, which).toByte()

fun u_stringHasBinaryProperty(s: CPointer<*>?, length: Int, which: Int): Byte = proc(procs, 414, "icu.dll", "u_stringHasBinaryProperty").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(s), length, which).toByte()

fun u_stringHasBinaryProperty(s: CValuesRef<*>?, length: Int, which: Int): Byte = memScoped { u_stringHasBinaryProperty(s?.getPointer(this), length, which) }

fun u_getBinaryPropertySet(property: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 415, "icu.dll", "u_getBinaryPropertySet").toCPointer<CFunction<(Int, Long) -> Long>>()!!(property, address(pErrorCode)).toCPointer<COpaque>()

fun u_getBinaryPropertySet(property: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_getBinaryPropertySet(property, pErrorCode?.getPointer(this)) }

fun u_isUAlphabetic(c: Int): Byte = proc(procs, 416, "icuuc.dll", "u_isUAlphabetic").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isULowercase(c: Int): Byte = proc(procs, 417, "icuuc.dll", "u_isULowercase").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isUUppercase(c: Int): Byte = proc(procs, 418, "icuuc.dll", "u_isUUppercase").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isUWhiteSpace(c: Int): Byte = proc(procs, 419, "icuuc.dll", "u_isUWhiteSpace").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_getIntPropertyValue(c: Int, which: Int): Int = proc(procs, 420, "icuuc.dll", "u_getIntPropertyValue").toCPointer<CFunction<(Int, Int) -> Int>>()!!(c, which)

fun u_getIntPropertyMinValue(which: Int): Int = proc(procs, 421, "icuuc.dll", "u_getIntPropertyMinValue").toCPointer<CFunction<(Int) -> Int>>()!!(which)

fun u_getIntPropertyMaxValue(which: Int): Int = proc(procs, 422, "icuuc.dll", "u_getIntPropertyMaxValue").toCPointer<CFunction<(Int) -> Int>>()!!(which)

fun u_getIntPropertyMap(property: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 423, "icu.dll", "u_getIntPropertyMap").toCPointer<CFunction<(Int, Long) -> Long>>()!!(property, address(pErrorCode)).toCPointer<COpaque>()

fun u_getIntPropertyMap(property: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_getIntPropertyMap(property, pErrorCode?.getPointer(this)) }

fun u_getNumericValue(c: Int): Double = proc(procs, 424, "icuuc.dll", "u_getNumericValue").toCPointer<CFunction<(Int) -> Double>>()!!(c)

fun u_islower(c: Int): Byte = proc(procs, 425, "icuuc.dll", "u_islower").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isupper(c: Int): Byte = proc(procs, 426, "icuuc.dll", "u_isupper").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_istitle(c: Int): Byte = proc(procs, 427, "icuuc.dll", "u_istitle").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isdigit(c: Int): Byte = proc(procs, 428, "icuuc.dll", "u_isdigit").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isalpha(c: Int): Byte = proc(procs, 429, "icuuc.dll", "u_isalpha").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isalnum(c: Int): Byte = proc(procs, 430, "icuuc.dll", "u_isalnum").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isxdigit(c: Int): Byte = proc(procs, 431, "icuuc.dll", "u_isxdigit").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_ispunct(c: Int): Byte = proc(procs, 432, "icuuc.dll", "u_ispunct").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isgraph(c: Int): Byte = proc(procs, 433, "icuuc.dll", "u_isgraph").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isblank(c: Int): Byte = proc(procs, 434, "icuuc.dll", "u_isblank").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isdefined(c: Int): Byte = proc(procs, 435, "icuuc.dll", "u_isdefined").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isspace(c: Int): Byte = proc(procs, 436, "icuuc.dll", "u_isspace").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isJavaSpaceChar(c: Int): Byte = proc(procs, 437, "icuuc.dll", "u_isJavaSpaceChar").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isWhitespace(c: Int): Byte = proc(procs, 438, "icuuc.dll", "u_isWhitespace").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_iscntrl(c: Int): Byte = proc(procs, 439, "icuuc.dll", "u_iscntrl").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isISOControl(c: Int): Byte = proc(procs, 440, "icuuc.dll", "u_isISOControl").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isprint(c: Int): Byte = proc(procs, 441, "icuuc.dll", "u_isprint").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isbase(c: Int): Byte = proc(procs, 442, "icuuc.dll", "u_isbase").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_charDirection(c: Int): Int = proc(procs, 443, "icuuc.dll", "u_charDirection").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_isMirrored(c: Int): Byte = proc(procs, 444, "icuuc.dll", "u_isMirrored").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_charMirror(c: Int): Int = proc(procs, 445, "icuuc.dll", "u_charMirror").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_getBidiPairedBracket(c: Int): Int = proc(procs, 446, "icuuc.dll", "u_getBidiPairedBracket").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_charType(c: Int): Byte = proc(procs, 447, "icuuc.dll", "u_charType").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_enumCharTypes(enumRange: CPointer<*>?, context: CPointer<*>?): Unit = proc(procs, 448, "icuuc.dll", "u_enumCharTypes").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(enumRange), address(context))

fun u_enumCharTypes(enumRange: CValuesRef<*>?, context: CValuesRef<*>?): Unit = memScoped { u_enumCharTypes(enumRange?.getPointer(this), context?.getPointer(this)) }

fun u_getCombiningClass(c: Int): UByte = proc(procs, 449, "icuuc.dll", "u_getCombiningClass").toCPointer<CFunction<(Int) -> Int>>()!!(c).toUByte()

fun u_charDigitValue(c: Int): Int = proc(procs, 450, "icuuc.dll", "u_charDigitValue").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun ublock_getCode(c: Int): Int = proc(procs, 451, "icuuc.dll", "ublock_getCode").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_charName(code: Int, nameChoice: Int, buffer: CPointer<*>?, bufferLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 452, "icuuc.dll", "u_charName").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Int>>()!!(code, nameChoice, address(buffer), bufferLength, address(pErrorCode))

fun u_charName(code: Int, nameChoice: Int, buffer: CValuesRef<*>?, bufferLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { u_charName(code, nameChoice, buffer?.getPointer(this), bufferLength, pErrorCode?.getPointer(this)) }

fun u_charFromName(nameChoice: Int, name: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 453, "icuuc.dll", "u_charFromName").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(nameChoice, address(name), address(pErrorCode))

fun u_charFromName(nameChoice: Int, name: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { u_charFromName(nameChoice, name?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_enumCharNames(start: Int, limit: Int, fn: CPointer<*>?, context: CPointer<*>?, nameChoice: Int, pErrorCode: CPointer<*>?): Unit = proc(procs, 454, "icuuc.dll", "u_enumCharNames").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long) -> Unit>>()!!(start, limit, address(fn), address(context), nameChoice, address(pErrorCode))

fun u_enumCharNames(start: Int, limit: Int, fn: CValuesRef<*>?, context: CValuesRef<*>?, nameChoice: Int, pErrorCode: CValuesRef<*>?): Unit = memScoped { u_enumCharNames(start, limit, fn?.getPointer(this), context?.getPointer(this), nameChoice, pErrorCode?.getPointer(this)) }

fun u_getPropertyName(property: Int, nameChoice: Int): COpaquePointer? = proc(procs, 455, "icuuc.dll", "u_getPropertyName").toCPointer<CFunction<(Int, Int) -> Long>>()!!(property, nameChoice).toCPointer<COpaque>()

fun u_getPropertyEnum(alias: CPointer<*>?): Int = proc(procs, 456, "icuuc.dll", "u_getPropertyEnum").toCPointer<CFunction<(Long) -> Int>>()!!(address(alias))

fun u_getPropertyEnum(alias: CValuesRef<*>?): Int = memScoped { u_getPropertyEnum(alias?.getPointer(this)) }

fun u_getPropertyValueName(property: Int, value0: Int, nameChoice: Int): COpaquePointer? = proc(procs, 457, "icuuc.dll", "u_getPropertyValueName").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(property, value0, nameChoice).toCPointer<COpaque>()

fun u_getPropertyValueEnum(property: Int, alias: CPointer<*>?): Int = proc(procs, 458, "icuuc.dll", "u_getPropertyValueEnum").toCPointer<CFunction<(Int, Long) -> Int>>()!!(property, address(alias))

fun u_getPropertyValueEnum(property: Int, alias: CValuesRef<*>?): Int = memScoped { u_getPropertyValueEnum(property, alias?.getPointer(this)) }

fun u_isIDStart(c: Int): Byte = proc(procs, 459, "icuuc.dll", "u_isIDStart").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isIDPart(c: Int): Byte = proc(procs, 460, "icuuc.dll", "u_isIDPart").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isIDIgnorable(c: Int): Byte = proc(procs, 461, "icuuc.dll", "u_isIDIgnorable").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isJavaIDStart(c: Int): Byte = proc(procs, 462, "icuuc.dll", "u_isJavaIDStart").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_isJavaIDPart(c: Int): Byte = proc(procs, 463, "icuuc.dll", "u_isJavaIDPart").toCPointer<CFunction<(Int) -> Int>>()!!(c).toByte()

fun u_tolower(c: Int): Int = proc(procs, 464, "icuuc.dll", "u_tolower").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_toupper(c: Int): Int = proc(procs, 465, "icuuc.dll", "u_toupper").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_totitle(c: Int): Int = proc(procs, 466, "icuuc.dll", "u_totitle").toCPointer<CFunction<(Int) -> Int>>()!!(c)

fun u_foldCase(c: Int, options: UInt): Int = proc(procs, 467, "icuuc.dll", "u_foldCase").toCPointer<CFunction<(Int, Int) -> Int>>()!!(c, options.toInt())

fun u_digit(ch: Int, radix: Byte): Int = proc(procs, 468, "icuuc.dll", "u_digit").toCPointer<CFunction<(Int, Int) -> Int>>()!!(ch, radix.toInt())

fun u_forDigit(digit: Int, radix: Byte): Int = proc(procs, 469, "icuuc.dll", "u_forDigit").toCPointer<CFunction<(Int, Int) -> Int>>()!!(digit, radix.toInt())

fun u_charAge(c: Int, versionArray: CPointer<*>?): Unit = proc(procs, 470, "icuuc.dll", "u_charAge").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(c, address(versionArray))

fun u_charAge(c: Int, versionArray: CValuesRef<*>?): Unit = memScoped { u_charAge(c, versionArray?.getPointer(this)) }

fun u_getUnicodeVersion(versionArray: CPointer<*>?): Unit = proc(procs, 471, "icuuc.dll", "u_getUnicodeVersion").toCPointer<CFunction<(Long) -> Unit>>()!!(address(versionArray))

fun u_getUnicodeVersion(versionArray: CValuesRef<*>?): Unit = memScoped { u_getUnicodeVersion(versionArray?.getPointer(this)) }

fun u_getFC_NFKC_Closure(c: Int, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 472, "icuuc.dll", "u_getFC_NFKC_Closure").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(c, address(dest), destCapacity, address(pErrorCode))

fun u_getFC_NFKC_Closure(c: Int, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { u_getFC_NFKC_Closure(c, dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun ubidi_open(): COpaquePointer? = proc(procs, 473, "icuuc.dll", "ubidi_open").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ubidi_openSized(maxLength: Int, maxRunCount: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 474, "icuuc.dll", "ubidi_openSized").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(maxLength, maxRunCount, address(pErrorCode)).toCPointer<COpaque>()

fun ubidi_openSized(maxLength: Int, maxRunCount: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ubidi_openSized(maxLength, maxRunCount, pErrorCode?.getPointer(this)) }

fun ubidi_close(pBiDi: CPointer<*>?): Unit = proc(procs, 475, "icuuc.dll", "ubidi_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pBiDi))

fun ubidi_close(pBiDi: CValuesRef<*>?): Unit = memScoped { ubidi_close(pBiDi?.getPointer(this)) }

fun ubidi_setInverse(pBiDi: CPointer<*>?, isInverse: Byte): Unit = proc(procs, 476, "icuuc.dll", "ubidi_setInverse").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pBiDi), isInverse.toInt())

fun ubidi_setInverse(pBiDi: CValuesRef<*>?, isInverse: Byte): Unit = memScoped { ubidi_setInverse(pBiDi?.getPointer(this), isInverse) }

fun ubidi_isInverse(pBiDi: CPointer<*>?): Byte = proc(procs, 477, "icuuc.dll", "ubidi_isInverse").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi)).toByte()

fun ubidi_isInverse(pBiDi: CValuesRef<*>?): Byte = memScoped { ubidi_isInverse(pBiDi?.getPointer(this)) }

fun ubidi_orderParagraphsLTR(pBiDi: CPointer<*>?, orderParagraphsLTR: Byte): Unit = proc(procs, 478, "icuuc.dll", "ubidi_orderParagraphsLTR").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pBiDi), orderParagraphsLTR.toInt())

fun ubidi_orderParagraphsLTR(pBiDi: CValuesRef<*>?, orderParagraphsLTR: Byte): Unit = memScoped { ubidi_orderParagraphsLTR(pBiDi?.getPointer(this), orderParagraphsLTR) }

fun ubidi_isOrderParagraphsLTR(pBiDi: CPointer<*>?): Byte = proc(procs, 479, "icuuc.dll", "ubidi_isOrderParagraphsLTR").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi)).toByte()

fun ubidi_isOrderParagraphsLTR(pBiDi: CValuesRef<*>?): Byte = memScoped { ubidi_isOrderParagraphsLTR(pBiDi?.getPointer(this)) }

fun ubidi_setReorderingMode(pBiDi: CPointer<*>?, reorderingMode: Int): Unit = proc(procs, 480, "icuuc.dll", "ubidi_setReorderingMode").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pBiDi), reorderingMode)

fun ubidi_setReorderingMode(pBiDi: CValuesRef<*>?, reorderingMode: Int): Unit = memScoped { ubidi_setReorderingMode(pBiDi?.getPointer(this), reorderingMode) }

fun ubidi_getReorderingMode(pBiDi: CPointer<*>?): Int = proc(procs, 481, "icuuc.dll", "ubidi_getReorderingMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_getReorderingMode(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_getReorderingMode(pBiDi?.getPointer(this)) }

fun ubidi_setReorderingOptions(pBiDi: CPointer<*>?, reorderingOptions: UInt): Unit = proc(procs, 482, "icuuc.dll", "ubidi_setReorderingOptions").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pBiDi), reorderingOptions.toInt())

fun ubidi_setReorderingOptions(pBiDi: CValuesRef<*>?, reorderingOptions: UInt): Unit = memScoped { ubidi_setReorderingOptions(pBiDi?.getPointer(this), reorderingOptions) }

fun ubidi_getReorderingOptions(pBiDi: CPointer<*>?): UInt = proc(procs, 483, "icuuc.dll", "ubidi_getReorderingOptions").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi)).toUInt()

fun ubidi_getReorderingOptions(pBiDi: CValuesRef<*>?): UInt = memScoped { ubidi_getReorderingOptions(pBiDi?.getPointer(this)) }

fun ubidi_setContext(pBiDi: CPointer<*>?, prologue: CPointer<*>?, proLength: Int, epilogue: CPointer<*>?, epiLength: Int, pErrorCode: CPointer<*>?): Unit = proc(procs, 484, "icuuc.dll", "ubidi_setContext").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Unit>>()!!(address(pBiDi), address(prologue), proLength, address(epilogue), epiLength, address(pErrorCode))

fun ubidi_setContext(pBiDi: CValuesRef<*>?, prologue: CValuesRef<*>?, proLength: Int, epilogue: CValuesRef<*>?, epiLength: Int, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_setContext(pBiDi?.getPointer(this), prologue?.getPointer(this), proLength, epilogue?.getPointer(this), epiLength, pErrorCode?.getPointer(this)) }

fun ubidi_setPara(pBiDi: CPointer<*>?, text: CPointer<*>?, length: Int, paraLevel: UByte, embeddingLevels: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 485, "icuuc.dll", "ubidi_setPara").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Unit>>()!!(address(pBiDi), address(text), length, paraLevel.toInt(), address(embeddingLevels), address(pErrorCode))

fun ubidi_setPara(pBiDi: CValuesRef<*>?, text: CValuesRef<*>?, length: Int, paraLevel: UByte, embeddingLevels: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_setPara(pBiDi?.getPointer(this), text?.getPointer(this), length, paraLevel, embeddingLevels?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_setLine(pParaBiDi: CPointer<*>?, start: Int, limit: Int, pLineBiDi: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 486, "icuuc.dll", "ubidi_setLine").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Unit>>()!!(address(pParaBiDi), start, limit, address(pLineBiDi), address(pErrorCode))

fun ubidi_setLine(pParaBiDi: CValuesRef<*>?, start: Int, limit: Int, pLineBiDi: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_setLine(pParaBiDi?.getPointer(this), start, limit, pLineBiDi?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getDirection(pBiDi: CPointer<*>?): Int = proc(procs, 487, "icuuc.dll", "ubidi_getDirection").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_getDirection(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_getDirection(pBiDi?.getPointer(this)) }

fun ubidi_getBaseDirection(text: CPointer<*>?, length: Int): Int = proc(procs, 488, "icuuc.dll", "ubidi_getBaseDirection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(text), length)

fun ubidi_getBaseDirection(text: CValuesRef<*>?, length: Int): Int = memScoped { ubidi_getBaseDirection(text?.getPointer(this), length) }

fun ubidi_getText(pBiDi: CPointer<*>?): COpaquePointer? = proc(procs, 489, "icuuc.dll", "ubidi_getText").toCPointer<CFunction<(Long) -> Long>>()!!(address(pBiDi)).toCPointer<COpaque>()

fun ubidi_getText(pBiDi: CValuesRef<*>?): COpaquePointer? = memScoped { ubidi_getText(pBiDi?.getPointer(this)) }

fun ubidi_getLength(pBiDi: CPointer<*>?): Int = proc(procs, 490, "icuuc.dll", "ubidi_getLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_getLength(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_getLength(pBiDi?.getPointer(this)) }

fun ubidi_getParaLevel(pBiDi: CPointer<*>?): UByte = proc(procs, 491, "icuuc.dll", "ubidi_getParaLevel").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi)).toUByte()

fun ubidi_getParaLevel(pBiDi: CValuesRef<*>?): UByte = memScoped { ubidi_getParaLevel(pBiDi?.getPointer(this)) }

fun ubidi_countParagraphs(pBiDi: CPointer<*>?): Int = proc(procs, 492, "icuuc.dll", "ubidi_countParagraphs").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_countParagraphs(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_countParagraphs(pBiDi?.getPointer(this)) }

fun ubidi_getParagraph(pBiDi: CPointer<*>?, charIndex: Int, pParaStart: CPointer<*>?, pParaLimit: CPointer<*>?, pParaLevel: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 493, "icuuc.dll", "ubidi_getParagraph").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pBiDi), charIndex, address(pParaStart), address(pParaLimit), address(pParaLevel), address(pErrorCode))

fun ubidi_getParagraph(pBiDi: CValuesRef<*>?, charIndex: Int, pParaStart: CValuesRef<*>?, pParaLimit: CValuesRef<*>?, pParaLevel: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_getParagraph(pBiDi?.getPointer(this), charIndex, pParaStart?.getPointer(this), pParaLimit?.getPointer(this), pParaLevel?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getParagraphByIndex(pBiDi: CPointer<*>?, paraIndex: Int, pParaStart: CPointer<*>?, pParaLimit: CPointer<*>?, pParaLevel: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 494, "icuuc.dll", "ubidi_getParagraphByIndex").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Unit>>()!!(address(pBiDi), paraIndex, address(pParaStart), address(pParaLimit), address(pParaLevel), address(pErrorCode))

fun ubidi_getParagraphByIndex(pBiDi: CValuesRef<*>?, paraIndex: Int, pParaStart: CValuesRef<*>?, pParaLimit: CValuesRef<*>?, pParaLevel: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_getParagraphByIndex(pBiDi?.getPointer(this), paraIndex, pParaStart?.getPointer(this), pParaLimit?.getPointer(this), pParaLevel?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getLevelAt(pBiDi: CPointer<*>?, charIndex: Int): UByte = proc(procs, 495, "icuuc.dll", "ubidi_getLevelAt").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pBiDi), charIndex).toUByte()

fun ubidi_getLevelAt(pBiDi: CValuesRef<*>?, charIndex: Int): UByte = memScoped { ubidi_getLevelAt(pBiDi?.getPointer(this), charIndex) }

fun ubidi_getLevels(pBiDi: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 496, "icuuc.dll", "ubidi_getLevels").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pBiDi), address(pErrorCode)).toCPointer<COpaque>()

fun ubidi_getLevels(pBiDi: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ubidi_getLevels(pBiDi?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getLogicalRun(pBiDi: CPointer<*>?, logicalPosition: Int, pLogicalLimit: CPointer<*>?, pLevel: CPointer<*>?): Unit = proc(procs, 497, "icuuc.dll", "ubidi_getLogicalRun").toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(address(pBiDi), logicalPosition, address(pLogicalLimit), address(pLevel))

fun ubidi_getLogicalRun(pBiDi: CValuesRef<*>?, logicalPosition: Int, pLogicalLimit: CValuesRef<*>?, pLevel: CValuesRef<*>?): Unit = memScoped { ubidi_getLogicalRun(pBiDi?.getPointer(this), logicalPosition, pLogicalLimit?.getPointer(this), pLevel?.getPointer(this)) }

fun ubidi_countRuns(pBiDi: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 498, "icuuc.dll", "ubidi_countRuns").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBiDi), address(pErrorCode))

fun ubidi_countRuns(pBiDi: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_countRuns(pBiDi?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getVisualRun(pBiDi: CPointer<*>?, runIndex: Int, pLogicalStart: CPointer<*>?, pLength: CPointer<*>?): Int = proc(procs, 499, "icuuc.dll", "ubidi_getVisualRun").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pBiDi), runIndex, address(pLogicalStart), address(pLength))

fun ubidi_getVisualRun(pBiDi: CValuesRef<*>?, runIndex: Int, pLogicalStart: CValuesRef<*>?, pLength: CValuesRef<*>?): Int = memScoped { ubidi_getVisualRun(pBiDi?.getPointer(this), runIndex, pLogicalStart?.getPointer(this), pLength?.getPointer(this)) }

fun ubidi_getVisualIndex(pBiDi: CPointer<*>?, logicalIndex: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 500, "icuuc.dll", "ubidi_getVisualIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pBiDi), logicalIndex, address(pErrorCode))

fun ubidi_getVisualIndex(pBiDi: CValuesRef<*>?, logicalIndex: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_getVisualIndex(pBiDi?.getPointer(this), logicalIndex, pErrorCode?.getPointer(this)) }

fun ubidi_getLogicalIndex(pBiDi: CPointer<*>?, visualIndex: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 501, "icuuc.dll", "ubidi_getLogicalIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pBiDi), visualIndex, address(pErrorCode))

fun ubidi_getLogicalIndex(pBiDi: CValuesRef<*>?, visualIndex: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_getLogicalIndex(pBiDi?.getPointer(this), visualIndex, pErrorCode?.getPointer(this)) }

fun ubidi_getLogicalMap(pBiDi: CPointer<*>?, indexMap: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 502, "icuuc.dll", "ubidi_getLogicalMap").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pBiDi), address(indexMap), address(pErrorCode))

fun ubidi_getLogicalMap(pBiDi: CValuesRef<*>?, indexMap: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_getLogicalMap(pBiDi?.getPointer(this), indexMap?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getVisualMap(pBiDi: CPointer<*>?, indexMap: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 503, "icuuc.dll", "ubidi_getVisualMap").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pBiDi), address(indexMap), address(pErrorCode))

fun ubidi_getVisualMap(pBiDi: CValuesRef<*>?, indexMap: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_getVisualMap(pBiDi?.getPointer(this), indexMap?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_reorderLogical(levels: CPointer<*>?, length: Int, indexMap: CPointer<*>?): Unit = proc(procs, 504, "icuuc.dll", "ubidi_reorderLogical").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(levels), length, address(indexMap))

fun ubidi_reorderLogical(levels: CValuesRef<*>?, length: Int, indexMap: CValuesRef<*>?): Unit = memScoped { ubidi_reorderLogical(levels?.getPointer(this), length, indexMap?.getPointer(this)) }

fun ubidi_reorderVisual(levels: CPointer<*>?, length: Int, indexMap: CPointer<*>?): Unit = proc(procs, 505, "icuuc.dll", "ubidi_reorderVisual").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(levels), length, address(indexMap))

fun ubidi_reorderVisual(levels: CValuesRef<*>?, length: Int, indexMap: CValuesRef<*>?): Unit = memScoped { ubidi_reorderVisual(levels?.getPointer(this), length, indexMap?.getPointer(this)) }

fun ubidi_invertMap(srcMap: CPointer<*>?, destMap: CPointer<*>?, length: Int): Unit = proc(procs, 506, "icuuc.dll", "ubidi_invertMap").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(srcMap), address(destMap), length)

fun ubidi_invertMap(srcMap: CValuesRef<*>?, destMap: CValuesRef<*>?, length: Int): Unit = memScoped { ubidi_invertMap(srcMap?.getPointer(this), destMap?.getPointer(this), length) }

fun ubidi_getProcessedLength(pBiDi: CPointer<*>?): Int = proc(procs, 507, "icuuc.dll", "ubidi_getProcessedLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_getProcessedLength(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_getProcessedLength(pBiDi?.getPointer(this)) }

fun ubidi_getResultLength(pBiDi: CPointer<*>?): Int = proc(procs, 508, "icuuc.dll", "ubidi_getResultLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBiDi))

fun ubidi_getResultLength(pBiDi: CValuesRef<*>?): Int = memScoped { ubidi_getResultLength(pBiDi?.getPointer(this)) }

fun ubidi_getCustomizedClass(pBiDi: CPointer<*>?, c: Int): Int = proc(procs, 509, "icuuc.dll", "ubidi_getCustomizedClass").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pBiDi), c)

fun ubidi_getCustomizedClass(pBiDi: CValuesRef<*>?, c: Int): Int = memScoped { ubidi_getCustomizedClass(pBiDi?.getPointer(this), c) }

fun ubidi_setClassCallback(pBiDi: CPointer<*>?, newFn: CPointer<*>?, newContext: CPointer<*>?, oldFn: CPointer<*>?, oldContext: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 510, "icuuc.dll", "ubidi_setClassCallback").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Unit>>()!!(address(pBiDi), address(newFn), address(newContext), address(oldFn), address(oldContext), address(pErrorCode))

fun ubidi_setClassCallback(pBiDi: CValuesRef<*>?, newFn: CValuesRef<*>?, newContext: CValuesRef<*>?, oldFn: CValuesRef<*>?, oldContext: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ubidi_setClassCallback(pBiDi?.getPointer(this), newFn?.getPointer(this), newContext?.getPointer(this), oldFn?.getPointer(this), oldContext?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubidi_getClassCallback(pBiDi: CPointer<*>?, fn: CPointer<*>?, context: CPointer<*>?): Unit = proc(procs, 511, "icuuc.dll", "ubidi_getClassCallback").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pBiDi), address(fn), address(context))

fun ubidi_getClassCallback(pBiDi: CValuesRef<*>?, fn: CValuesRef<*>?, context: CValuesRef<*>?): Unit = memScoped { ubidi_getClassCallback(pBiDi?.getPointer(this), fn?.getPointer(this), context?.getPointer(this)) }

fun ubidi_writeReordered(pBiDi: CPointer<*>?, dest: CPointer<*>?, destSize: Int, options: UShort, pErrorCode: CPointer<*>?): Int = proc(procs, 512, "icuuc.dll", "ubidi_writeReordered").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pBiDi), address(dest), destSize, options.toInt(), address(pErrorCode))

fun ubidi_writeReordered(pBiDi: CValuesRef<*>?, dest: CValuesRef<*>?, destSize: Int, options: UShort, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_writeReordered(pBiDi?.getPointer(this), dest?.getPointer(this), destSize, options, pErrorCode?.getPointer(this)) }

fun ubidi_writeReverse(src: CPointer<*>?, srcLength: Int, dest: CPointer<*>?, destSize: Int, options: UShort, pErrorCode: CPointer<*>?): Int = proc(procs, 513, "icuuc.dll", "ubidi_writeReverse").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(src), srcLength, address(dest), destSize, options.toInt(), address(pErrorCode))

fun ubidi_writeReverse(src: CValuesRef<*>?, srcLength: Int, dest: CValuesRef<*>?, destSize: Int, options: UShort, pErrorCode: CValuesRef<*>?): Int = memScoped { ubidi_writeReverse(src?.getPointer(this), srcLength, dest?.getPointer(this), destSize, options, pErrorCode?.getPointer(this)) }

fun ubiditransform_transform(pBiDiTransform: CPointer<*>?, src: CPointer<*>?, srcLength: Int, dest: CPointer<*>?, destSize: Int, inParaLevel: UByte, inOrder: Int, outParaLevel: UByte, outOrder: Int, doMirroring: Int, shapingOptions: UInt, pErrorCode: CPointer<*>?): UInt = proc(procs, 514, "icuuc.dll", "ubiditransform_transform").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(pBiDiTransform), address(src), srcLength, address(dest), destSize, inParaLevel.toInt(), inOrder, outParaLevel.toInt(), outOrder, doMirroring, shapingOptions.toInt(), address(pErrorCode)).toUInt()

fun ubiditransform_transform(pBiDiTransform: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, dest: CValuesRef<*>?, destSize: Int, inParaLevel: UByte, inOrder: Int, outParaLevel: UByte, outOrder: Int, doMirroring: Int, shapingOptions: UInt, pErrorCode: CValuesRef<*>?): UInt = memScoped { ubiditransform_transform(pBiDiTransform?.getPointer(this), src?.getPointer(this), srcLength, dest?.getPointer(this), destSize, inParaLevel, inOrder, outParaLevel, outOrder, doMirroring, shapingOptions, pErrorCode?.getPointer(this)) }

fun ubiditransform_open(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 515, "icuuc.dll", "ubiditransform_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun ubiditransform_open(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ubiditransform_open(pErrorCode?.getPointer(this)) }

fun ubiditransform_close(pBidiTransform: CPointer<*>?): Unit = proc(procs, 516, "icuuc.dll", "ubiditransform_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pBidiTransform))

fun ubiditransform_close(pBidiTransform: CValuesRef<*>?): Unit = memScoped { ubiditransform_close(pBidiTransform?.getPointer(this)) }

fun utext_close(ut: CPointer<*>?): COpaquePointer? = proc(procs, 517, "icuuc.dll", "utext_close").toCPointer<CFunction<(Long) -> Long>>()!!(address(ut)).toCPointer<COpaque>()

fun utext_close(ut: CValuesRef<*>?): COpaquePointer? = memScoped { utext_close(ut?.getPointer(this)) }

fun utext_openUTF8(ut: CPointer<*>?, s: CPointer<*>?, length: Long, status: CPointer<*>?): COpaquePointer? = proc(procs, 518, "icuuc.dll", "utext_openUTF8").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(ut), address(s), length, address(status)).toCPointer<COpaque>()

fun utext_openUTF8(ut: CValuesRef<*>?, s: CValuesRef<*>?, length: Long, status: CValuesRef<*>?): COpaquePointer? = memScoped { utext_openUTF8(ut?.getPointer(this), s?.getPointer(this), length, status?.getPointer(this)) }

fun utext_openUChars(ut: CPointer<*>?, s: CPointer<*>?, length: Long, status: CPointer<*>?): COpaquePointer? = proc(procs, 519, "icuuc.dll", "utext_openUChars").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(ut), address(s), length, address(status)).toCPointer<COpaque>()

fun utext_openUChars(ut: CValuesRef<*>?, s: CValuesRef<*>?, length: Long, status: CValuesRef<*>?): COpaquePointer? = memScoped { utext_openUChars(ut?.getPointer(this), s?.getPointer(this), length, status?.getPointer(this)) }

fun utext_clone(dest: CPointer<*>?, src: CPointer<*>?, deep: Byte, readOnly: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 520, "icuuc.dll", "utext_clone").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(address(dest), address(src), deep.toInt(), readOnly.toInt(), address(status)).toCPointer<COpaque>()

fun utext_clone(dest: CValuesRef<*>?, src: CValuesRef<*>?, deep: Byte, readOnly: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { utext_clone(dest?.getPointer(this), src?.getPointer(this), deep, readOnly, status?.getPointer(this)) }

fun utext_equals(a: CPointer<*>?, b: CPointer<*>?): Byte = proc(procs, 521, "icuuc.dll", "utext_equals").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(a), address(b)).toByte()

fun utext_equals(a: CValuesRef<*>?, b: CValuesRef<*>?): Byte = memScoped { utext_equals(a?.getPointer(this), b?.getPointer(this)) }

fun utext_nativeLength(ut: CPointer<*>?): Long = proc(procs, 522, "icuuc.dll", "utext_nativeLength").toCPointer<CFunction<(Long) -> Long>>()!!(address(ut))

fun utext_nativeLength(ut: CValuesRef<*>?): Long = memScoped { utext_nativeLength(ut?.getPointer(this)) }

fun utext_isLengthExpensive(ut: CPointer<*>?): Byte = proc(procs, 523, "icuuc.dll", "utext_isLengthExpensive").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut)).toByte()

fun utext_isLengthExpensive(ut: CValuesRef<*>?): Byte = memScoped { utext_isLengthExpensive(ut?.getPointer(this)) }

fun utext_char32At(ut: CPointer<*>?, nativeIndex: Long): Int = proc(procs, 524, "icuuc.dll", "utext_char32At").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ut), nativeIndex)

fun utext_char32At(ut: CValuesRef<*>?, nativeIndex: Long): Int = memScoped { utext_char32At(ut?.getPointer(this), nativeIndex) }

fun utext_current32(ut: CPointer<*>?): Int = proc(procs, 525, "icuuc.dll", "utext_current32").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut))

fun utext_current32(ut: CValuesRef<*>?): Int = memScoped { utext_current32(ut?.getPointer(this)) }

fun utext_next32(ut: CPointer<*>?): Int = proc(procs, 526, "icuuc.dll", "utext_next32").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut))

fun utext_next32(ut: CValuesRef<*>?): Int = memScoped { utext_next32(ut?.getPointer(this)) }

fun utext_previous32(ut: CPointer<*>?): Int = proc(procs, 527, "icuuc.dll", "utext_previous32").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut))

fun utext_previous32(ut: CValuesRef<*>?): Int = memScoped { utext_previous32(ut?.getPointer(this)) }

fun utext_next32From(ut: CPointer<*>?, nativeIndex: Long): Int = proc(procs, 528, "icuuc.dll", "utext_next32From").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ut), nativeIndex)

fun utext_next32From(ut: CValuesRef<*>?, nativeIndex: Long): Int = memScoped { utext_next32From(ut?.getPointer(this), nativeIndex) }

fun utext_previous32From(ut: CPointer<*>?, nativeIndex: Long): Int = proc(procs, 529, "icuuc.dll", "utext_previous32From").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ut), nativeIndex)

fun utext_previous32From(ut: CValuesRef<*>?, nativeIndex: Long): Int = memScoped { utext_previous32From(ut?.getPointer(this), nativeIndex) }

fun utext_getNativeIndex(ut: CPointer<*>?): Long = proc(procs, 530, "icuuc.dll", "utext_getNativeIndex").toCPointer<CFunction<(Long) -> Long>>()!!(address(ut))

fun utext_getNativeIndex(ut: CValuesRef<*>?): Long = memScoped { utext_getNativeIndex(ut?.getPointer(this)) }

fun utext_setNativeIndex(ut: CPointer<*>?, nativeIndex: Long): Unit = proc(procs, 531, "icuuc.dll", "utext_setNativeIndex").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ut), nativeIndex)

fun utext_setNativeIndex(ut: CValuesRef<*>?, nativeIndex: Long): Unit = memScoped { utext_setNativeIndex(ut?.getPointer(this), nativeIndex) }

fun utext_moveIndex32(ut: CPointer<*>?, delta: Int): Byte = proc(procs, 532, "icuuc.dll", "utext_moveIndex32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ut), delta).toByte()

fun utext_moveIndex32(ut: CValuesRef<*>?, delta: Int): Byte = memScoped { utext_moveIndex32(ut?.getPointer(this), delta) }

fun utext_getPreviousNativeIndex(ut: CPointer<*>?): Long = proc(procs, 533, "icuuc.dll", "utext_getPreviousNativeIndex").toCPointer<CFunction<(Long) -> Long>>()!!(address(ut))

fun utext_getPreviousNativeIndex(ut: CValuesRef<*>?): Long = memScoped { utext_getPreviousNativeIndex(ut?.getPointer(this)) }

fun utext_extract(ut: CPointer<*>?, nativeStart: Long, nativeLimit: Long, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 534, "icuuc.dll", "utext_extract").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ut), nativeStart, nativeLimit, address(dest), destCapacity, address(status))

fun utext_extract(ut: CValuesRef<*>?, nativeStart: Long, nativeLimit: Long, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { utext_extract(ut?.getPointer(this), nativeStart, nativeLimit, dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun utext_isWritable(ut: CPointer<*>?): Byte = proc(procs, 535, "icuuc.dll", "utext_isWritable").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut)).toByte()

fun utext_isWritable(ut: CValuesRef<*>?): Byte = memScoped { utext_isWritable(ut?.getPointer(this)) }

fun utext_hasMetaData(ut: CPointer<*>?): Byte = proc(procs, 536, "icuuc.dll", "utext_hasMetaData").toCPointer<CFunction<(Long) -> Int>>()!!(address(ut)).toByte()

fun utext_hasMetaData(ut: CValuesRef<*>?): Byte = memScoped { utext_hasMetaData(ut?.getPointer(this)) }

fun utext_replace(ut: CPointer<*>?, nativeStart: Long, nativeLimit: Long, replacementText: CPointer<*>?, replacementLength: Int, status: CPointer<*>?): Int = proc(procs, 537, "icuuc.dll", "utext_replace").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ut), nativeStart, nativeLimit, address(replacementText), replacementLength, address(status))

fun utext_replace(ut: CValuesRef<*>?, nativeStart: Long, nativeLimit: Long, replacementText: CValuesRef<*>?, replacementLength: Int, status: CValuesRef<*>?): Int = memScoped { utext_replace(ut?.getPointer(this), nativeStart, nativeLimit, replacementText?.getPointer(this), replacementLength, status?.getPointer(this)) }

fun utext_copy(ut: CPointer<*>?, nativeStart: Long, nativeLimit: Long, destIndex: Long, move: Byte, status: CPointer<*>?): Unit = proc(procs, 538, "icuuc.dll", "utext_copy").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(ut), nativeStart, nativeLimit, destIndex, move.toInt(), address(status))

fun utext_copy(ut: CValuesRef<*>?, nativeStart: Long, nativeLimit: Long, destIndex: Long, move: Byte, status: CValuesRef<*>?): Unit = memScoped { utext_copy(ut?.getPointer(this), nativeStart, nativeLimit, destIndex, move, status?.getPointer(this)) }

fun utext_freeze(ut: CPointer<*>?): Unit = proc(procs, 539, "icuuc.dll", "utext_freeze").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ut))

fun utext_freeze(ut: CValuesRef<*>?): Unit = memScoped { utext_freeze(ut?.getPointer(this)) }

fun utext_setup(ut: CPointer<*>?, extraSpace: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 540, "icuuc.dll", "utext_setup").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(ut), extraSpace, address(status)).toCPointer<COpaque>()

fun utext_setup(ut: CValuesRef<*>?, extraSpace: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { utext_setup(ut?.getPointer(this), extraSpace, status?.getPointer(this)) }

fun uset_openEmpty(): COpaquePointer? = proc(procs, 541, "icuuc.dll", "uset_openEmpty").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun uset_open(start: Int, end: Int): COpaquePointer? = proc(procs, 542, "icuuc.dll", "uset_open").toCPointer<CFunction<(Int, Int) -> Long>>()!!(start, end).toCPointer<COpaque>()

fun uset_openPattern(pattern: CPointer<*>?, patternLength: Int, ec: CPointer<*>?): COpaquePointer? = proc(procs, 543, "icuuc.dll", "uset_openPattern").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pattern), patternLength, address(ec)).toCPointer<COpaque>()

fun uset_openPattern(pattern: CValuesRef<*>?, patternLength: Int, ec: CValuesRef<*>?): COpaquePointer? = memScoped { uset_openPattern(pattern?.getPointer(this), patternLength, ec?.getPointer(this)) }

fun uset_openPatternOptions(pattern: CPointer<*>?, patternLength: Int, options: UInt, ec: CPointer<*>?): COpaquePointer? = proc(procs, 544, "icuuc.dll", "uset_openPatternOptions").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(pattern), patternLength, options.toInt(), address(ec)).toCPointer<COpaque>()

fun uset_openPatternOptions(pattern: CValuesRef<*>?, patternLength: Int, options: UInt, ec: CValuesRef<*>?): COpaquePointer? = memScoped { uset_openPatternOptions(pattern?.getPointer(this), patternLength, options, ec?.getPointer(this)) }

fun uset_close(set: CPointer<*>?): Unit = proc(procs, 545, "icuuc.dll", "uset_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_close(set: CValuesRef<*>?): Unit = memScoped { uset_close(set?.getPointer(this)) }

fun uset_clone(set: CPointer<*>?): COpaquePointer? = proc(procs, 546, "icuuc.dll", "uset_clone").toCPointer<CFunction<(Long) -> Long>>()!!(address(set)).toCPointer<COpaque>()

fun uset_clone(set: CValuesRef<*>?): COpaquePointer? = memScoped { uset_clone(set?.getPointer(this)) }

fun uset_isFrozen(set: CPointer<*>?): Byte = proc(procs, 547, "icuuc.dll", "uset_isFrozen").toCPointer<CFunction<(Long) -> Int>>()!!(address(set)).toByte()

fun uset_isFrozen(set: CValuesRef<*>?): Byte = memScoped { uset_isFrozen(set?.getPointer(this)) }

fun uset_freeze(set: CPointer<*>?): Unit = proc(procs, 548, "icuuc.dll", "uset_freeze").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_freeze(set: CValuesRef<*>?): Unit = memScoped { uset_freeze(set?.getPointer(this)) }

fun uset_cloneAsThawed(set: CPointer<*>?): COpaquePointer? = proc(procs, 549, "icuuc.dll", "uset_cloneAsThawed").toCPointer<CFunction<(Long) -> Long>>()!!(address(set)).toCPointer<COpaque>()

fun uset_cloneAsThawed(set: CValuesRef<*>?): COpaquePointer? = memScoped { uset_cloneAsThawed(set?.getPointer(this)) }

fun uset_set(set: CPointer<*>?, start: Int, end: Int): Unit = proc(procs, 550, "icuuc.dll", "uset_set").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(set), start, end)

fun uset_set(set: CValuesRef<*>?, start: Int, end: Int): Unit = memScoped { uset_set(set?.getPointer(this), start, end) }

fun uset_applyPattern(set: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, options: UInt, status: CPointer<*>?): Int = proc(procs, 551, "icuuc.dll", "uset_applyPattern").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(set), address(pattern), patternLength, options.toInt(), address(status))

fun uset_applyPattern(set: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, options: UInt, status: CValuesRef<*>?): Int = memScoped { uset_applyPattern(set?.getPointer(this), pattern?.getPointer(this), patternLength, options, status?.getPointer(this)) }

fun uset_applyIntPropertyValue(set: CPointer<*>?, prop: Int, value0: Int, ec: CPointer<*>?): Unit = proc(procs, 552, "icuuc.dll", "uset_applyIntPropertyValue").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(set), prop, value0, address(ec))

fun uset_applyIntPropertyValue(set: CValuesRef<*>?, prop: Int, value0: Int, ec: CValuesRef<*>?): Unit = memScoped { uset_applyIntPropertyValue(set?.getPointer(this), prop, value0, ec?.getPointer(this)) }

fun uset_applyPropertyAlias(set: CPointer<*>?, prop: CPointer<*>?, propLength: Int, value0: CPointer<*>?, valueLength: Int, ec: CPointer<*>?): Unit = proc(procs, 553, "icuuc.dll", "uset_applyPropertyAlias").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Unit>>()!!(address(set), address(prop), propLength, address(value0), valueLength, address(ec))

fun uset_applyPropertyAlias(set: CValuesRef<*>?, prop: CValuesRef<*>?, propLength: Int, value0: CValuesRef<*>?, valueLength: Int, ec: CValuesRef<*>?): Unit = memScoped { uset_applyPropertyAlias(set?.getPointer(this), prop?.getPointer(this), propLength, value0?.getPointer(this), valueLength, ec?.getPointer(this)) }

fun uset_resemblesPattern(pattern: CPointer<*>?, patternLength: Int, pos: Int): Byte = proc(procs, 554, "icuuc.dll", "uset_resemblesPattern").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pattern), patternLength, pos).toByte()

fun uset_resemblesPattern(pattern: CValuesRef<*>?, patternLength: Int, pos: Int): Byte = memScoped { uset_resemblesPattern(pattern?.getPointer(this), patternLength, pos) }

fun uset_toPattern(set: CPointer<*>?, result: CPointer<*>?, resultCapacity: Int, escapeUnprintable: Byte, ec: CPointer<*>?): Int = proc(procs, 555, "icuuc.dll", "uset_toPattern").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(set), address(result), resultCapacity, escapeUnprintable.toInt(), address(ec))

fun uset_toPattern(set: CValuesRef<*>?, result: CValuesRef<*>?, resultCapacity: Int, escapeUnprintable: Byte, ec: CValuesRef<*>?): Int = memScoped { uset_toPattern(set?.getPointer(this), result?.getPointer(this), resultCapacity, escapeUnprintable, ec?.getPointer(this)) }

fun uset_add(set: CPointer<*>?, c: Int): Unit = proc(procs, 556, "icuuc.dll", "uset_add").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(set), c)

fun uset_add(set: CValuesRef<*>?, c: Int): Unit = memScoped { uset_add(set?.getPointer(this), c) }

fun uset_addAll(set: CPointer<*>?, additionalSet: CPointer<*>?): Unit = proc(procs, 557, "icuuc.dll", "uset_addAll").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(set), address(additionalSet))

fun uset_addAll(set: CValuesRef<*>?, additionalSet: CValuesRef<*>?): Unit = memScoped { uset_addAll(set?.getPointer(this), additionalSet?.getPointer(this)) }

fun uset_addRange(set: CPointer<*>?, start: Int, end: Int): Unit = proc(procs, 558, "icuuc.dll", "uset_addRange").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(set), start, end)

fun uset_addRange(set: CValuesRef<*>?, start: Int, end: Int): Unit = memScoped { uset_addRange(set?.getPointer(this), start, end) }

fun uset_addString(set: CPointer<*>?, str: CPointer<*>?, strLen: Int): Unit = proc(procs, 559, "icuuc.dll", "uset_addString").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), strLen)

fun uset_addString(set: CValuesRef<*>?, str: CValuesRef<*>?, strLen: Int): Unit = memScoped { uset_addString(set?.getPointer(this), str?.getPointer(this), strLen) }

fun uset_addAllCodePoints(set: CPointer<*>?, str: CPointer<*>?, strLen: Int): Unit = proc(procs, 560, "icuuc.dll", "uset_addAllCodePoints").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), strLen)

fun uset_addAllCodePoints(set: CValuesRef<*>?, str: CValuesRef<*>?, strLen: Int): Unit = memScoped { uset_addAllCodePoints(set?.getPointer(this), str?.getPointer(this), strLen) }

fun uset_remove(set: CPointer<*>?, c: Int): Unit = proc(procs, 561, "icuuc.dll", "uset_remove").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(set), c)

fun uset_remove(set: CValuesRef<*>?, c: Int): Unit = memScoped { uset_remove(set?.getPointer(this), c) }

fun uset_removeRange(set: CPointer<*>?, start: Int, end: Int): Unit = proc(procs, 562, "icuuc.dll", "uset_removeRange").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(set), start, end)

fun uset_removeRange(set: CValuesRef<*>?, start: Int, end: Int): Unit = memScoped { uset_removeRange(set?.getPointer(this), start, end) }

fun uset_removeString(set: CPointer<*>?, str: CPointer<*>?, strLen: Int): Unit = proc(procs, 563, "icuuc.dll", "uset_removeString").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), strLen)

fun uset_removeString(set: CValuesRef<*>?, str: CValuesRef<*>?, strLen: Int): Unit = memScoped { uset_removeString(set?.getPointer(this), str?.getPointer(this), strLen) }

fun uset_removeAllCodePoints(set: CPointer<*>?, str: CPointer<*>?, length: Int): Unit = proc(procs, 564, "icu.dll", "uset_removeAllCodePoints").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), length)

fun uset_removeAllCodePoints(set: CValuesRef<*>?, str: CValuesRef<*>?, length: Int): Unit = memScoped { uset_removeAllCodePoints(set?.getPointer(this), str?.getPointer(this), length) }

fun uset_removeAll(set: CPointer<*>?, removeSet: CPointer<*>?): Unit = proc(procs, 565, "icuuc.dll", "uset_removeAll").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(set), address(removeSet))

fun uset_removeAll(set: CValuesRef<*>?, removeSet: CValuesRef<*>?): Unit = memScoped { uset_removeAll(set?.getPointer(this), removeSet?.getPointer(this)) }

fun uset_retain(set: CPointer<*>?, start: Int, end: Int): Unit = proc(procs, 566, "icuuc.dll", "uset_retain").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(set), start, end)

fun uset_retain(set: CValuesRef<*>?, start: Int, end: Int): Unit = memScoped { uset_retain(set?.getPointer(this), start, end) }

fun uset_retainString(set: CPointer<*>?, str: CPointer<*>?, length: Int): Unit = proc(procs, 567, "icu.dll", "uset_retainString").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), length)

fun uset_retainString(set: CValuesRef<*>?, str: CValuesRef<*>?, length: Int): Unit = memScoped { uset_retainString(set?.getPointer(this), str?.getPointer(this), length) }

fun uset_retainAllCodePoints(set: CPointer<*>?, str: CPointer<*>?, length: Int): Unit = proc(procs, 568, "icu.dll", "uset_retainAllCodePoints").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), length)

fun uset_retainAllCodePoints(set: CValuesRef<*>?, str: CValuesRef<*>?, length: Int): Unit = memScoped { uset_retainAllCodePoints(set?.getPointer(this), str?.getPointer(this), length) }

fun uset_retainAll(set: CPointer<*>?, retain: CPointer<*>?): Unit = proc(procs, 569, "icuuc.dll", "uset_retainAll").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(set), address(retain))

fun uset_retainAll(set: CValuesRef<*>?, retain: CValuesRef<*>?): Unit = memScoped { uset_retainAll(set?.getPointer(this), retain?.getPointer(this)) }

fun uset_compact(set: CPointer<*>?): Unit = proc(procs, 570, "icuuc.dll", "uset_compact").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_compact(set: CValuesRef<*>?): Unit = memScoped { uset_compact(set?.getPointer(this)) }

fun uset_complement(set: CPointer<*>?): Unit = proc(procs, 571, "icuuc.dll", "uset_complement").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_complement(set: CValuesRef<*>?): Unit = memScoped { uset_complement(set?.getPointer(this)) }

fun uset_complementRange(set: CPointer<*>?, start: Int, end: Int): Unit = proc(procs, 572, "icu.dll", "uset_complementRange").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(set), start, end)

fun uset_complementRange(set: CValuesRef<*>?, start: Int, end: Int): Unit = memScoped { uset_complementRange(set?.getPointer(this), start, end) }

fun uset_complementString(set: CPointer<*>?, str: CPointer<*>?, length: Int): Unit = proc(procs, 573, "icu.dll", "uset_complementString").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), length)

fun uset_complementString(set: CValuesRef<*>?, str: CValuesRef<*>?, length: Int): Unit = memScoped { uset_complementString(set?.getPointer(this), str?.getPointer(this), length) }

fun uset_complementAllCodePoints(set: CPointer<*>?, str: CPointer<*>?, length: Int): Unit = proc(procs, 574, "icu.dll", "uset_complementAllCodePoints").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(set), address(str), length)

fun uset_complementAllCodePoints(set: CValuesRef<*>?, str: CValuesRef<*>?, length: Int): Unit = memScoped { uset_complementAllCodePoints(set?.getPointer(this), str?.getPointer(this), length) }

fun uset_complementAll(set: CPointer<*>?, complement: CPointer<*>?): Unit = proc(procs, 575, "icuuc.dll", "uset_complementAll").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(set), address(complement))

fun uset_complementAll(set: CValuesRef<*>?, complement: CValuesRef<*>?): Unit = memScoped { uset_complementAll(set?.getPointer(this), complement?.getPointer(this)) }

fun uset_clear(set: CPointer<*>?): Unit = proc(procs, 576, "icuuc.dll", "uset_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_clear(set: CValuesRef<*>?): Unit = memScoped { uset_clear(set?.getPointer(this)) }

fun uset_closeOver(set: CPointer<*>?, attributes: Int): Unit = proc(procs, 577, "icuuc.dll", "uset_closeOver").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(set), attributes)

fun uset_closeOver(set: CValuesRef<*>?, attributes: Int): Unit = memScoped { uset_closeOver(set?.getPointer(this), attributes) }

fun uset_removeAllStrings(set: CPointer<*>?): Unit = proc(procs, 578, "icuuc.dll", "uset_removeAllStrings").toCPointer<CFunction<(Long) -> Unit>>()!!(address(set))

fun uset_removeAllStrings(set: CValuesRef<*>?): Unit = memScoped { uset_removeAllStrings(set?.getPointer(this)) }

fun uset_isEmpty(set: CPointer<*>?): Byte = proc(procs, 579, "icuuc.dll", "uset_isEmpty").toCPointer<CFunction<(Long) -> Int>>()!!(address(set)).toByte()

fun uset_isEmpty(set: CValuesRef<*>?): Byte = memScoped { uset_isEmpty(set?.getPointer(this)) }

fun uset_hasStrings(set: CPointer<*>?): Byte = proc(procs, 580, "icu.dll", "uset_hasStrings").toCPointer<CFunction<(Long) -> Int>>()!!(address(set)).toByte()

fun uset_hasStrings(set: CValuesRef<*>?): Byte = memScoped { uset_hasStrings(set?.getPointer(this)) }

fun uset_contains(set: CPointer<*>?, c: Int): Byte = proc(procs, 581, "icuuc.dll", "uset_contains").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(set), c).toByte()

fun uset_contains(set: CValuesRef<*>?, c: Int): Byte = memScoped { uset_contains(set?.getPointer(this), c) }

fun uset_containsRange(set: CPointer<*>?, start: Int, end: Int): Byte = proc(procs, 582, "icuuc.dll", "uset_containsRange").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(set), start, end).toByte()

fun uset_containsRange(set: CValuesRef<*>?, start: Int, end: Int): Byte = memScoped { uset_containsRange(set?.getPointer(this), start, end) }

fun uset_containsString(set: CPointer<*>?, str: CPointer<*>?, strLen: Int): Byte = proc(procs, 583, "icuuc.dll", "uset_containsString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(set), address(str), strLen).toByte()

fun uset_containsString(set: CValuesRef<*>?, str: CValuesRef<*>?, strLen: Int): Byte = memScoped { uset_containsString(set?.getPointer(this), str?.getPointer(this), strLen) }

fun uset_indexOf(set: CPointer<*>?, c: Int): Int = proc(procs, 584, "icuuc.dll", "uset_indexOf").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(set), c)

fun uset_indexOf(set: CValuesRef<*>?, c: Int): Int = memScoped { uset_indexOf(set?.getPointer(this), c) }

fun uset_charAt(set: CPointer<*>?, charIndex: Int): Int = proc(procs, 585, "icuuc.dll", "uset_charAt").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(set), charIndex)

fun uset_charAt(set: CValuesRef<*>?, charIndex: Int): Int = memScoped { uset_charAt(set?.getPointer(this), charIndex) }

fun uset_size(set: CPointer<*>?): Int = proc(procs, 586, "icuuc.dll", "uset_size").toCPointer<CFunction<(Long) -> Int>>()!!(address(set))

fun uset_size(set: CValuesRef<*>?): Int = memScoped { uset_size(set?.getPointer(this)) }

fun uset_getRangeCount(set: CPointer<*>?): Int = proc(procs, 587, "icu.dll", "uset_getRangeCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(set))

fun uset_getRangeCount(set: CValuesRef<*>?): Int = memScoped { uset_getRangeCount(set?.getPointer(this)) }

fun uset_getItemCount(set: CPointer<*>?): Int = proc(procs, 588, "icuuc.dll", "uset_getItemCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(set))

fun uset_getItemCount(set: CValuesRef<*>?): Int = memScoped { uset_getItemCount(set?.getPointer(this)) }

fun uset_getItem(set: CPointer<*>?, itemIndex: Int, start: CPointer<*>?, end: CPointer<*>?, str: CPointer<*>?, strCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 589, "icuuc.dll", "uset_getItem").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(set), itemIndex, address(start), address(end), address(str), strCapacity, address(ec))

fun uset_getItem(set: CValuesRef<*>?, itemIndex: Int, start: CValuesRef<*>?, end: CValuesRef<*>?, str: CValuesRef<*>?, strCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { uset_getItem(set?.getPointer(this), itemIndex, start?.getPointer(this), end?.getPointer(this), str?.getPointer(this), strCapacity, ec?.getPointer(this)) }

fun uset_containsAll(set1: CPointer<*>?, set2: CPointer<*>?): Byte = proc(procs, 590, "icuuc.dll", "uset_containsAll").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(set1), address(set2)).toByte()

fun uset_containsAll(set1: CValuesRef<*>?, set2: CValuesRef<*>?): Byte = memScoped { uset_containsAll(set1?.getPointer(this), set2?.getPointer(this)) }

fun uset_containsAllCodePoints(set: CPointer<*>?, str: CPointer<*>?, strLen: Int): Byte = proc(procs, 591, "icuuc.dll", "uset_containsAllCodePoints").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(set), address(str), strLen).toByte()

fun uset_containsAllCodePoints(set: CValuesRef<*>?, str: CValuesRef<*>?, strLen: Int): Byte = memScoped { uset_containsAllCodePoints(set?.getPointer(this), str?.getPointer(this), strLen) }

fun uset_containsNone(set1: CPointer<*>?, set2: CPointer<*>?): Byte = proc(procs, 592, "icuuc.dll", "uset_containsNone").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(set1), address(set2)).toByte()

fun uset_containsNone(set1: CValuesRef<*>?, set2: CValuesRef<*>?): Byte = memScoped { uset_containsNone(set1?.getPointer(this), set2?.getPointer(this)) }

fun uset_containsSome(set1: CPointer<*>?, set2: CPointer<*>?): Byte = proc(procs, 593, "icuuc.dll", "uset_containsSome").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(set1), address(set2)).toByte()

fun uset_containsSome(set1: CValuesRef<*>?, set2: CValuesRef<*>?): Byte = memScoped { uset_containsSome(set1?.getPointer(this), set2?.getPointer(this)) }

fun uset_span(set: CPointer<*>?, s: CPointer<*>?, length: Int, spanCondition: Int): Int = proc(procs, 594, "icuuc.dll", "uset_span").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(set), address(s), length, spanCondition)

fun uset_span(set: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, spanCondition: Int): Int = memScoped { uset_span(set?.getPointer(this), s?.getPointer(this), length, spanCondition) }

fun uset_spanBack(set: CPointer<*>?, s: CPointer<*>?, length: Int, spanCondition: Int): Int = proc(procs, 595, "icuuc.dll", "uset_spanBack").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(set), address(s), length, spanCondition)

fun uset_spanBack(set: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, spanCondition: Int): Int = memScoped { uset_spanBack(set?.getPointer(this), s?.getPointer(this), length, spanCondition) }

fun uset_spanUTF8(set: CPointer<*>?, s: CPointer<*>?, length: Int, spanCondition: Int): Int = proc(procs, 596, "icuuc.dll", "uset_spanUTF8").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(set), address(s), length, spanCondition)

fun uset_spanUTF8(set: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, spanCondition: Int): Int = memScoped { uset_spanUTF8(set?.getPointer(this), s?.getPointer(this), length, spanCondition) }

fun uset_spanBackUTF8(set: CPointer<*>?, s: CPointer<*>?, length: Int, spanCondition: Int): Int = proc(procs, 597, "icuuc.dll", "uset_spanBackUTF8").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(set), address(s), length, spanCondition)

fun uset_spanBackUTF8(set: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, spanCondition: Int): Int = memScoped { uset_spanBackUTF8(set?.getPointer(this), s?.getPointer(this), length, spanCondition) }

fun uset_equals(set1: CPointer<*>?, set2: CPointer<*>?): Byte = proc(procs, 598, "icuuc.dll", "uset_equals").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(set1), address(set2)).toByte()

fun uset_equals(set1: CValuesRef<*>?, set2: CValuesRef<*>?): Byte = memScoped { uset_equals(set1?.getPointer(this), set2?.getPointer(this)) }

fun uset_serialize(set: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 599, "icuuc.dll", "uset_serialize").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(set), address(dest), destCapacity, address(pErrorCode))

fun uset_serialize(set: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { uset_serialize(set?.getPointer(this), dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun uset_getSerializedSet(fillSet: CPointer<*>?, src: CPointer<*>?, srcLength: Int): Byte = proc(procs, 600, "icuuc.dll", "uset_getSerializedSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(fillSet), address(src), srcLength).toByte()

fun uset_getSerializedSet(fillSet: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int): Byte = memScoped { uset_getSerializedSet(fillSet?.getPointer(this), src?.getPointer(this), srcLength) }

fun uset_setSerializedToOne(fillSet: CPointer<*>?, c: Int): Unit = proc(procs, 601, "icuuc.dll", "uset_setSerializedToOne").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(fillSet), c)

fun uset_setSerializedToOne(fillSet: CValuesRef<*>?, c: Int): Unit = memScoped { uset_setSerializedToOne(fillSet?.getPointer(this), c) }

fun uset_serializedContains(set: CPointer<*>?, c: Int): Byte = proc(procs, 602, "icuuc.dll", "uset_serializedContains").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(set), c).toByte()

fun uset_serializedContains(set: CValuesRef<*>?, c: Int): Byte = memScoped { uset_serializedContains(set?.getPointer(this), c) }

fun uset_getSerializedRangeCount(set: CPointer<*>?): Int = proc(procs, 603, "icuuc.dll", "uset_getSerializedRangeCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(set))

fun uset_getSerializedRangeCount(set: CValuesRef<*>?): Int = memScoped { uset_getSerializedRangeCount(set?.getPointer(this)) }

fun uset_getSerializedRange(set: CPointer<*>?, rangeIndex: Int, pStart: CPointer<*>?, pEnd: CPointer<*>?): Byte = proc(procs, 604, "icuuc.dll", "uset_getSerializedRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(set), rangeIndex, address(pStart), address(pEnd)).toByte()

fun uset_getSerializedRange(set: CValuesRef<*>?, rangeIndex: Int, pStart: CValuesRef<*>?, pEnd: CValuesRef<*>?): Byte = memScoped { uset_getSerializedRange(set?.getPointer(this), rangeIndex, pStart?.getPointer(this), pEnd?.getPointer(this)) }

fun unorm2_getNFCInstance(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 605, "icuuc.dll", "unorm2_getNFCInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getNFCInstance(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getNFCInstance(pErrorCode?.getPointer(this)) }

fun unorm2_getNFDInstance(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 606, "icuuc.dll", "unorm2_getNFDInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getNFDInstance(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getNFDInstance(pErrorCode?.getPointer(this)) }

fun unorm2_getNFKCInstance(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 607, "icuuc.dll", "unorm2_getNFKCInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getNFKCInstance(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getNFKCInstance(pErrorCode?.getPointer(this)) }

fun unorm2_getNFKDInstance(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 608, "icuuc.dll", "unorm2_getNFKDInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getNFKDInstance(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getNFKDInstance(pErrorCode?.getPointer(this)) }

fun unorm2_getNFKCCasefoldInstance(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 609, "icuuc.dll", "unorm2_getNFKCCasefoldInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getNFKCCasefoldInstance(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getNFKCCasefoldInstance(pErrorCode?.getPointer(this)) }

fun unorm2_getInstance(packageName: CPointer<*>?, name: CPointer<*>?, mode: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 610, "icuuc.dll", "unorm2_getInstance").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(packageName), address(name), mode, address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_getInstance(packageName: CValuesRef<*>?, name: CValuesRef<*>?, mode: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_getInstance(packageName?.getPointer(this), name?.getPointer(this), mode, pErrorCode?.getPointer(this)) }

fun unorm2_openFiltered(norm2: CPointer<*>?, filterSet: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 611, "icuuc.dll", "unorm2_openFiltered").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(norm2), address(filterSet), address(pErrorCode)).toCPointer<COpaque>()

fun unorm2_openFiltered(norm2: CValuesRef<*>?, filterSet: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { unorm2_openFiltered(norm2?.getPointer(this), filterSet?.getPointer(this), pErrorCode?.getPointer(this)) }

fun unorm2_close(norm2: CPointer<*>?): Unit = proc(procs, 612, "icuuc.dll", "unorm2_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(norm2))

fun unorm2_close(norm2: CValuesRef<*>?): Unit = memScoped { unorm2_close(norm2?.getPointer(this)) }

fun unorm2_normalize(norm2: CPointer<*>?, src: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 613, "icuuc.dll", "unorm2_normalize").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(norm2), address(src), length, address(dest), capacity, address(pErrorCode))

fun unorm2_normalize(norm2: CValuesRef<*>?, src: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_normalize(norm2?.getPointer(this), src?.getPointer(this), length, dest?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun unorm2_normalizeSecondAndAppend(norm2: CPointer<*>?, first: CPointer<*>?, firstLength: Int, firstCapacity: Int, second: CPointer<*>?, secondLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 614, "icuuc.dll", "unorm2_normalizeSecondAndAppend").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(norm2), address(first), firstLength, firstCapacity, address(second), secondLength, address(pErrorCode))

fun unorm2_normalizeSecondAndAppend(norm2: CValuesRef<*>?, first: CValuesRef<*>?, firstLength: Int, firstCapacity: Int, second: CValuesRef<*>?, secondLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_normalizeSecondAndAppend(norm2?.getPointer(this), first?.getPointer(this), firstLength, firstCapacity, second?.getPointer(this), secondLength, pErrorCode?.getPointer(this)) }

fun unorm2_append(norm2: CPointer<*>?, first: CPointer<*>?, firstLength: Int, firstCapacity: Int, second: CPointer<*>?, secondLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 615, "icuuc.dll", "unorm2_append").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(norm2), address(first), firstLength, firstCapacity, address(second), secondLength, address(pErrorCode))

fun unorm2_append(norm2: CValuesRef<*>?, first: CValuesRef<*>?, firstLength: Int, firstCapacity: Int, second: CValuesRef<*>?, secondLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_append(norm2?.getPointer(this), first?.getPointer(this), firstLength, firstCapacity, second?.getPointer(this), secondLength, pErrorCode?.getPointer(this)) }

fun unorm2_getDecomposition(norm2: CPointer<*>?, c: Int, decomposition: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 616, "icuuc.dll", "unorm2_getDecomposition").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(norm2), c, address(decomposition), capacity, address(pErrorCode))

fun unorm2_getDecomposition(norm2: CValuesRef<*>?, c: Int, decomposition: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_getDecomposition(norm2?.getPointer(this), c, decomposition?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun unorm2_getRawDecomposition(norm2: CPointer<*>?, c: Int, decomposition: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 617, "icuuc.dll", "unorm2_getRawDecomposition").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(norm2), c, address(decomposition), capacity, address(pErrorCode))

fun unorm2_getRawDecomposition(norm2: CValuesRef<*>?, c: Int, decomposition: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_getRawDecomposition(norm2?.getPointer(this), c, decomposition?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun unorm2_composePair(norm2: CPointer<*>?, a: Int, b: Int): Int = proc(procs, 618, "icuuc.dll", "unorm2_composePair").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(norm2), a, b)

fun unorm2_composePair(norm2: CValuesRef<*>?, a: Int, b: Int): Int = memScoped { unorm2_composePair(norm2?.getPointer(this), a, b) }

fun unorm2_getCombiningClass(norm2: CPointer<*>?, c: Int): UByte = proc(procs, 619, "icuuc.dll", "unorm2_getCombiningClass").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(norm2), c).toUByte()

fun unorm2_getCombiningClass(norm2: CValuesRef<*>?, c: Int): UByte = memScoped { unorm2_getCombiningClass(norm2?.getPointer(this), c) }

fun unorm2_isNormalized(norm2: CPointer<*>?, s: CPointer<*>?, length: Int, pErrorCode: CPointer<*>?): Byte = proc(procs, 620, "icuuc.dll", "unorm2_isNormalized").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(norm2), address(s), length, address(pErrorCode)).toByte()

fun unorm2_isNormalized(norm2: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, pErrorCode: CValuesRef<*>?): Byte = memScoped { unorm2_isNormalized(norm2?.getPointer(this), s?.getPointer(this), length, pErrorCode?.getPointer(this)) }

fun unorm2_quickCheck(norm2: CPointer<*>?, s: CPointer<*>?, length: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 621, "icuuc.dll", "unorm2_quickCheck").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(norm2), address(s), length, address(pErrorCode))

fun unorm2_quickCheck(norm2: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_quickCheck(norm2?.getPointer(this), s?.getPointer(this), length, pErrorCode?.getPointer(this)) }

fun unorm2_spanQuickCheckYes(norm2: CPointer<*>?, s: CPointer<*>?, length: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 622, "icuuc.dll", "unorm2_spanQuickCheckYes").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(norm2), address(s), length, address(pErrorCode))

fun unorm2_spanQuickCheckYes(norm2: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm2_spanQuickCheckYes(norm2?.getPointer(this), s?.getPointer(this), length, pErrorCode?.getPointer(this)) }

fun unorm2_hasBoundaryBefore(norm2: CPointer<*>?, c: Int): Byte = proc(procs, 623, "icuuc.dll", "unorm2_hasBoundaryBefore").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(norm2), c).toByte()

fun unorm2_hasBoundaryBefore(norm2: CValuesRef<*>?, c: Int): Byte = memScoped { unorm2_hasBoundaryBefore(norm2?.getPointer(this), c) }

fun unorm2_hasBoundaryAfter(norm2: CPointer<*>?, c: Int): Byte = proc(procs, 624, "icuuc.dll", "unorm2_hasBoundaryAfter").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(norm2), c).toByte()

fun unorm2_hasBoundaryAfter(norm2: CValuesRef<*>?, c: Int): Byte = memScoped { unorm2_hasBoundaryAfter(norm2?.getPointer(this), c) }

fun unorm2_isInert(norm2: CPointer<*>?, c: Int): Byte = proc(procs, 625, "icuuc.dll", "unorm2_isInert").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(norm2), c).toByte()

fun unorm2_isInert(norm2: CValuesRef<*>?, c: Int): Byte = memScoped { unorm2_isInert(norm2?.getPointer(this), c) }

fun unorm_compare(s1: CPointer<*>?, length1: Int, s2: CPointer<*>?, length2: Int, options: UInt, pErrorCode: CPointer<*>?): Int = proc(procs, 626, "icuuc.dll", "unorm_compare").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(s1), length1, address(s2), length2, options.toInt(), address(pErrorCode))

fun unorm_compare(s1: CValuesRef<*>?, length1: Int, s2: CValuesRef<*>?, length2: Int, options: UInt, pErrorCode: CValuesRef<*>?): Int = memScoped { unorm_compare(s1?.getPointer(this), length1, s2?.getPointer(this), length2, options, pErrorCode?.getPointer(this)) }

fun ucnvsel_open(converterList: CPointer<*>?, converterListSize: Int, excludedCodePoints: CPointer<*>?, whichSet: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 627, "icuuc.dll", "ucnvsel_open").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(converterList), converterListSize, address(excludedCodePoints), whichSet, address(status)).toCPointer<COpaque>()

fun ucnvsel_open(converterList: CValuesRef<*>?, converterListSize: Int, excludedCodePoints: CValuesRef<*>?, whichSet: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnvsel_open(converterList?.getPointer(this), converterListSize, excludedCodePoints?.getPointer(this), whichSet, status?.getPointer(this)) }

fun ucnvsel_close(sel: CPointer<*>?): Unit = proc(procs, 628, "icuuc.dll", "ucnvsel_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(sel))

fun ucnvsel_close(sel: CValuesRef<*>?): Unit = memScoped { ucnvsel_close(sel?.getPointer(this)) }

fun ucnvsel_openFromSerialized(buffer: CPointer<*>?, length: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 629, "icuuc.dll", "ucnvsel_openFromSerialized").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(buffer), length, address(status)).toCPointer<COpaque>()

fun ucnvsel_openFromSerialized(buffer: CValuesRef<*>?, length: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnvsel_openFromSerialized(buffer?.getPointer(this), length, status?.getPointer(this)) }

fun ucnvsel_serialize(sel: CPointer<*>?, buffer: CPointer<*>?, bufferCapacity: Int, status: CPointer<*>?): Int = proc(procs, 630, "icuuc.dll", "ucnvsel_serialize").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(sel), address(buffer), bufferCapacity, address(status))

fun ucnvsel_serialize(sel: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ucnvsel_serialize(sel?.getPointer(this), buffer?.getPointer(this), bufferCapacity, status?.getPointer(this)) }

fun ucnvsel_selectForString(sel: CPointer<*>?, s: CPointer<*>?, length: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 631, "icuuc.dll", "ucnvsel_selectForString").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(sel), address(s), length, address(status)).toCPointer<COpaque>()

fun ucnvsel_selectForString(sel: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnvsel_selectForString(sel?.getPointer(this), s?.getPointer(this), length, status?.getPointer(this)) }

fun ucnvsel_selectForUTF8(sel: CPointer<*>?, s: CPointer<*>?, length: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 632, "icuuc.dll", "ucnvsel_selectForUTF8").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(sel), address(s), length, address(status)).toCPointer<COpaque>()

fun ucnvsel_selectForUTF8(sel: CValuesRef<*>?, s: CValuesRef<*>?, length: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucnvsel_selectForUTF8(sel?.getPointer(this), s?.getPointer(this), length, status?.getPointer(this)) }

fun u_charsToUChars(cs: CPointer<*>?, us: CPointer<*>?, length: Int): Unit = proc(procs, 633, "icuuc.dll", "u_charsToUChars").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(cs), address(us), length)

fun u_charsToUChars(cs: CValuesRef<*>?, us: CValuesRef<*>?, length: Int): Unit = memScoped { u_charsToUChars(cs?.getPointer(this), us?.getPointer(this), length) }

fun u_UCharsToChars(us: CPointer<*>?, cs: CPointer<*>?, length: Int): Unit = proc(procs, 634, "icuuc.dll", "u_UCharsToChars").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(us), address(cs), length)

fun u_UCharsToChars(us: CValuesRef<*>?, cs: CValuesRef<*>?, length: Int): Unit = memScoped { u_UCharsToChars(us?.getPointer(this), cs?.getPointer(this), length) }

fun u_strlen(s: CPointer<*>?): Int = proc(procs, 635, "icuuc.dll", "u_strlen").toCPointer<CFunction<(Long) -> Int>>()!!(address(s))

fun u_strlen(s: CValuesRef<*>?): Int = memScoped { u_strlen(s?.getPointer(this)) }

fun u_countChar32(s: CPointer<*>?, length: Int): Int = proc(procs, 636, "icuuc.dll", "u_countChar32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(s), length)

fun u_countChar32(s: CValuesRef<*>?, length: Int): Int = memScoped { u_countChar32(s?.getPointer(this), length) }

fun u_strHasMoreChar32Than(s: CPointer<*>?, length: Int, number: Int): Byte = proc(procs, 637, "icuuc.dll", "u_strHasMoreChar32Than").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(s), length, number).toByte()

fun u_strHasMoreChar32Than(s: CValuesRef<*>?, length: Int, number: Int): Byte = memScoped { u_strHasMoreChar32Than(s?.getPointer(this), length, number) }

fun u_strcat(dst: CPointer<*>?, src: CPointer<*>?): COpaquePointer? = proc(procs, 638, "icuuc.dll", "u_strcat").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dst), address(src)).toCPointer<COpaque>()

fun u_strcat(dst: CValuesRef<*>?, src: CValuesRef<*>?): COpaquePointer? = memScoped { u_strcat(dst?.getPointer(this), src?.getPointer(this)) }

fun u_strncat(dst: CPointer<*>?, src: CPointer<*>?, n: Int): COpaquePointer? = proc(procs, 639, "icuuc.dll", "u_strncat").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dst), address(src), n).toCPointer<COpaque>()

fun u_strncat(dst: CValuesRef<*>?, src: CValuesRef<*>?, n: Int): COpaquePointer? = memScoped { u_strncat(dst?.getPointer(this), src?.getPointer(this), n) }

fun u_strstr(s: CPointer<*>?, substring: CPointer<*>?): COpaquePointer? = proc(procs, 640, "icuuc.dll", "u_strstr").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(s), address(substring)).toCPointer<COpaque>()

fun u_strstr(s: CValuesRef<*>?, substring: CValuesRef<*>?): COpaquePointer? = memScoped { u_strstr(s?.getPointer(this), substring?.getPointer(this)) }

fun u_strFindFirst(s: CPointer<*>?, length: Int, substring: CPointer<*>?, subLength: Int): COpaquePointer? = proc(procs, 641, "icuuc.dll", "u_strFindFirst").toCPointer<CFunction<(Long, Int, Long, Int) -> Long>>()!!(address(s), length, address(substring), subLength).toCPointer<COpaque>()

fun u_strFindFirst(s: CValuesRef<*>?, length: Int, substring: CValuesRef<*>?, subLength: Int): COpaquePointer? = memScoped { u_strFindFirst(s?.getPointer(this), length, substring?.getPointer(this), subLength) }

fun u_strchr(s: CPointer<*>?, c: UShort): COpaquePointer? = proc(procs, 642, "icuuc.dll", "u_strchr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(s), c.toInt()).toCPointer<COpaque>()

fun u_strchr(s: CValuesRef<*>?, c: UShort): COpaquePointer? = memScoped { u_strchr(s?.getPointer(this), c) }

fun u_strchr32(s: CPointer<*>?, c: Int): COpaquePointer? = proc(procs, 643, "icuuc.dll", "u_strchr32").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(s), c).toCPointer<COpaque>()

fun u_strchr32(s: CValuesRef<*>?, c: Int): COpaquePointer? = memScoped { u_strchr32(s?.getPointer(this), c) }

fun u_strrstr(s: CPointer<*>?, substring: CPointer<*>?): COpaquePointer? = proc(procs, 644, "icuuc.dll", "u_strrstr").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(s), address(substring)).toCPointer<COpaque>()

fun u_strrstr(s: CValuesRef<*>?, substring: CValuesRef<*>?): COpaquePointer? = memScoped { u_strrstr(s?.getPointer(this), substring?.getPointer(this)) }

fun u_strFindLast(s: CPointer<*>?, length: Int, substring: CPointer<*>?, subLength: Int): COpaquePointer? = proc(procs, 645, "icuuc.dll", "u_strFindLast").toCPointer<CFunction<(Long, Int, Long, Int) -> Long>>()!!(address(s), length, address(substring), subLength).toCPointer<COpaque>()

fun u_strFindLast(s: CValuesRef<*>?, length: Int, substring: CValuesRef<*>?, subLength: Int): COpaquePointer? = memScoped { u_strFindLast(s?.getPointer(this), length, substring?.getPointer(this), subLength) }

fun u_strrchr(s: CPointer<*>?, c: UShort): COpaquePointer? = proc(procs, 646, "icuuc.dll", "u_strrchr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(s), c.toInt()).toCPointer<COpaque>()

fun u_strrchr(s: CValuesRef<*>?, c: UShort): COpaquePointer? = memScoped { u_strrchr(s?.getPointer(this), c) }

fun u_strrchr32(s: CPointer<*>?, c: Int): COpaquePointer? = proc(procs, 647, "icuuc.dll", "u_strrchr32").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(s), c).toCPointer<COpaque>()

fun u_strrchr32(s: CValuesRef<*>?, c: Int): COpaquePointer? = memScoped { u_strrchr32(s?.getPointer(this), c) }

fun u_strpbrk(string: CPointer<*>?, matchSet: CPointer<*>?): COpaquePointer? = proc(procs, 648, "icuuc.dll", "u_strpbrk").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(string), address(matchSet)).toCPointer<COpaque>()

fun u_strpbrk(string: CValuesRef<*>?, matchSet: CValuesRef<*>?): COpaquePointer? = memScoped { u_strpbrk(string?.getPointer(this), matchSet?.getPointer(this)) }

fun u_strcspn(string: CPointer<*>?, matchSet: CPointer<*>?): Int = proc(procs, 649, "icuuc.dll", "u_strcspn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(matchSet))

fun u_strcspn(string: CValuesRef<*>?, matchSet: CValuesRef<*>?): Int = memScoped { u_strcspn(string?.getPointer(this), matchSet?.getPointer(this)) }

fun u_strspn(string: CPointer<*>?, matchSet: CPointer<*>?): Int = proc(procs, 650, "icuuc.dll", "u_strspn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(matchSet))

fun u_strspn(string: CValuesRef<*>?, matchSet: CValuesRef<*>?): Int = memScoped { u_strspn(string?.getPointer(this), matchSet?.getPointer(this)) }

fun u_strtok_r(src: CPointer<*>?, delim: CPointer<*>?, saveState: CPointer<*>?): COpaquePointer? = proc(procs, 651, "icuuc.dll", "u_strtok_r").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(src), address(delim), address(saveState)).toCPointer<COpaque>()

fun u_strtok_r(src: CValuesRef<*>?, delim: CValuesRef<*>?, saveState: CValuesRef<*>?): COpaquePointer? = memScoped { u_strtok_r(src?.getPointer(this), delim?.getPointer(this), saveState?.getPointer(this)) }

fun u_strcmp(s1: CPointer<*>?, s2: CPointer<*>?): Int = proc(procs, 652, "icuuc.dll", "u_strcmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(s1), address(s2))

fun u_strcmp(s1: CValuesRef<*>?, s2: CValuesRef<*>?): Int = memScoped { u_strcmp(s1?.getPointer(this), s2?.getPointer(this)) }

fun u_strcmpCodePointOrder(s1: CPointer<*>?, s2: CPointer<*>?): Int = proc(procs, 653, "icuuc.dll", "u_strcmpCodePointOrder").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(s1), address(s2))

fun u_strcmpCodePointOrder(s1: CValuesRef<*>?, s2: CValuesRef<*>?): Int = memScoped { u_strcmpCodePointOrder(s1?.getPointer(this), s2?.getPointer(this)) }

fun u_strCompare(s1: CPointer<*>?, length1: Int, s2: CPointer<*>?, length2: Int, codePointOrder: Byte): Int = proc(procs, 654, "icuuc.dll", "u_strCompare").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(s1), length1, address(s2), length2, codePointOrder.toInt())

fun u_strCompare(s1: CValuesRef<*>?, length1: Int, s2: CValuesRef<*>?, length2: Int, codePointOrder: Byte): Int = memScoped { u_strCompare(s1?.getPointer(this), length1, s2?.getPointer(this), length2, codePointOrder) }

fun u_strCompareIter(iter1: CPointer<*>?, iter2: CPointer<*>?, codePointOrder: Byte): Int = proc(procs, 655, "icuuc.dll", "u_strCompareIter").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(iter1), address(iter2), codePointOrder.toInt())

fun u_strCompareIter(iter1: CValuesRef<*>?, iter2: CValuesRef<*>?, codePointOrder: Byte): Int = memScoped { u_strCompareIter(iter1?.getPointer(this), iter2?.getPointer(this), codePointOrder) }

fun u_strCaseCompare(s1: CPointer<*>?, length1: Int, s2: CPointer<*>?, length2: Int, options: UInt, pErrorCode: CPointer<*>?): Int = proc(procs, 656, "icuuc.dll", "u_strCaseCompare").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(s1), length1, address(s2), length2, options.toInt(), address(pErrorCode))

fun u_strCaseCompare(s1: CValuesRef<*>?, length1: Int, s2: CValuesRef<*>?, length2: Int, options: UInt, pErrorCode: CValuesRef<*>?): Int = memScoped { u_strCaseCompare(s1?.getPointer(this), length1, s2?.getPointer(this), length2, options, pErrorCode?.getPointer(this)) }

fun u_strncmp(ucs1: CPointer<*>?, ucs2: CPointer<*>?, n: Int): Int = proc(procs, 657, "icuuc.dll", "u_strncmp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ucs1), address(ucs2), n)

fun u_strncmp(ucs1: CValuesRef<*>?, ucs2: CValuesRef<*>?, n: Int): Int = memScoped { u_strncmp(ucs1?.getPointer(this), ucs2?.getPointer(this), n) }

fun u_strncmpCodePointOrder(s1: CPointer<*>?, s2: CPointer<*>?, n: Int): Int = proc(procs, 658, "icuuc.dll", "u_strncmpCodePointOrder").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(s1), address(s2), n)

fun u_strncmpCodePointOrder(s1: CValuesRef<*>?, s2: CValuesRef<*>?, n: Int): Int = memScoped { u_strncmpCodePointOrder(s1?.getPointer(this), s2?.getPointer(this), n) }

fun u_strcasecmp(s1: CPointer<*>?, s2: CPointer<*>?, options: UInt): Int = proc(procs, 659, "icuuc.dll", "u_strcasecmp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(s1), address(s2), options.toInt())

fun u_strcasecmp(s1: CValuesRef<*>?, s2: CValuesRef<*>?, options: UInt): Int = memScoped { u_strcasecmp(s1?.getPointer(this), s2?.getPointer(this), options) }

fun u_strncasecmp(s1: CPointer<*>?, s2: CPointer<*>?, n: Int, options: UInt): Int = proc(procs, 660, "icuuc.dll", "u_strncasecmp").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(s1), address(s2), n, options.toInt())

fun u_strncasecmp(s1: CValuesRef<*>?, s2: CValuesRef<*>?, n: Int, options: UInt): Int = memScoped { u_strncasecmp(s1?.getPointer(this), s2?.getPointer(this), n, options) }

fun u_memcasecmp(s1: CPointer<*>?, s2: CPointer<*>?, length: Int, options: UInt): Int = proc(procs, 661, "icuuc.dll", "u_memcasecmp").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(s1), address(s2), length, options.toInt())

fun u_memcasecmp(s1: CValuesRef<*>?, s2: CValuesRef<*>?, length: Int, options: UInt): Int = memScoped { u_memcasecmp(s1?.getPointer(this), s2?.getPointer(this), length, options) }

fun u_strcpy(dst: CPointer<*>?, src: CPointer<*>?): COpaquePointer? = proc(procs, 662, "icuuc.dll", "u_strcpy").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dst), address(src)).toCPointer<COpaque>()

fun u_strcpy(dst: CValuesRef<*>?, src: CValuesRef<*>?): COpaquePointer? = memScoped { u_strcpy(dst?.getPointer(this), src?.getPointer(this)) }

fun u_strncpy(dst: CPointer<*>?, src: CPointer<*>?, n: Int): COpaquePointer? = proc(procs, 663, "icuuc.dll", "u_strncpy").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dst), address(src), n).toCPointer<COpaque>()

fun u_strncpy(dst: CValuesRef<*>?, src: CValuesRef<*>?, n: Int): COpaquePointer? = memScoped { u_strncpy(dst?.getPointer(this), src?.getPointer(this), n) }

fun u_uastrcpy(dst: CPointer<*>?, src: CPointer<*>?): COpaquePointer? = proc(procs, 664, "icuuc.dll", "u_uastrcpy").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dst), address(src)).toCPointer<COpaque>()

fun u_uastrcpy(dst: CValuesRef<*>?, src: CValuesRef<*>?): COpaquePointer? = memScoped { u_uastrcpy(dst?.getPointer(this), src?.getPointer(this)) }

fun u_uastrncpy(dst: CPointer<*>?, src: CPointer<*>?, n: Int): COpaquePointer? = proc(procs, 665, "icuuc.dll", "u_uastrncpy").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dst), address(src), n).toCPointer<COpaque>()

fun u_uastrncpy(dst: CValuesRef<*>?, src: CValuesRef<*>?, n: Int): COpaquePointer? = memScoped { u_uastrncpy(dst?.getPointer(this), src?.getPointer(this), n) }

fun u_austrcpy(dst: CPointer<*>?, src: CPointer<*>?): COpaquePointer? = proc(procs, 666, "icuuc.dll", "u_austrcpy").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dst), address(src)).toCPointer<COpaque>()

fun u_austrcpy(dst: CValuesRef<*>?, src: CValuesRef<*>?): COpaquePointer? = memScoped { u_austrcpy(dst?.getPointer(this), src?.getPointer(this)) }

fun u_austrncpy(dst: CPointer<*>?, src: CPointer<*>?, n: Int): COpaquePointer? = proc(procs, 667, "icuuc.dll", "u_austrncpy").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dst), address(src), n).toCPointer<COpaque>()

fun u_austrncpy(dst: CValuesRef<*>?, src: CValuesRef<*>?, n: Int): COpaquePointer? = memScoped { u_austrncpy(dst?.getPointer(this), src?.getPointer(this), n) }

fun u_memcpy(dest: CPointer<*>?, src: CPointer<*>?, count: Int): COpaquePointer? = proc(procs, 668, "icuuc.dll", "u_memcpy").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dest), address(src), count).toCPointer<COpaque>()

fun u_memcpy(dest: CValuesRef<*>?, src: CValuesRef<*>?, count: Int): COpaquePointer? = memScoped { u_memcpy(dest?.getPointer(this), src?.getPointer(this), count) }

fun u_memmove(dest: CPointer<*>?, src: CPointer<*>?, count: Int): COpaquePointer? = proc(procs, 669, "icuuc.dll", "u_memmove").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dest), address(src), count).toCPointer<COpaque>()

fun u_memmove(dest: CValuesRef<*>?, src: CValuesRef<*>?, count: Int): COpaquePointer? = memScoped { u_memmove(dest?.getPointer(this), src?.getPointer(this), count) }

fun u_memset(dest: CPointer<*>?, c: UShort, count: Int): COpaquePointer? = proc(procs, 670, "icuuc.dll", "u_memset").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(dest), c.toInt(), count).toCPointer<COpaque>()

fun u_memset(dest: CValuesRef<*>?, c: UShort, count: Int): COpaquePointer? = memScoped { u_memset(dest?.getPointer(this), c, count) }

fun u_memcmp(buf1: CPointer<*>?, buf2: CPointer<*>?, count: Int): Int = proc(procs, 671, "icuuc.dll", "u_memcmp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(buf1), address(buf2), count)

fun u_memcmp(buf1: CValuesRef<*>?, buf2: CValuesRef<*>?, count: Int): Int = memScoped { u_memcmp(buf1?.getPointer(this), buf2?.getPointer(this), count) }

fun u_memcmpCodePointOrder(s1: CPointer<*>?, s2: CPointer<*>?, count: Int): Int = proc(procs, 672, "icuuc.dll", "u_memcmpCodePointOrder").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(s1), address(s2), count)

fun u_memcmpCodePointOrder(s1: CValuesRef<*>?, s2: CValuesRef<*>?, count: Int): Int = memScoped { u_memcmpCodePointOrder(s1?.getPointer(this), s2?.getPointer(this), count) }

fun u_memchr(s: CPointer<*>?, c: UShort, count: Int): COpaquePointer? = proc(procs, 673, "icuuc.dll", "u_memchr").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(s), c.toInt(), count).toCPointer<COpaque>()

fun u_memchr(s: CValuesRef<*>?, c: UShort, count: Int): COpaquePointer? = memScoped { u_memchr(s?.getPointer(this), c, count) }

fun u_memchr32(s: CPointer<*>?, c: Int, count: Int): COpaquePointer? = proc(procs, 674, "icuuc.dll", "u_memchr32").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(s), c, count).toCPointer<COpaque>()

fun u_memchr32(s: CValuesRef<*>?, c: Int, count: Int): COpaquePointer? = memScoped { u_memchr32(s?.getPointer(this), c, count) }

fun u_memrchr(s: CPointer<*>?, c: UShort, count: Int): COpaquePointer? = proc(procs, 675, "icuuc.dll", "u_memrchr").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(s), c.toInt(), count).toCPointer<COpaque>()

fun u_memrchr(s: CValuesRef<*>?, c: UShort, count: Int): COpaquePointer? = memScoped { u_memrchr(s?.getPointer(this), c, count) }

fun u_memrchr32(s: CPointer<*>?, c: Int, count: Int): COpaquePointer? = proc(procs, 676, "icuuc.dll", "u_memrchr32").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(s), c, count).toCPointer<COpaque>()

fun u_memrchr32(s: CValuesRef<*>?, c: Int, count: Int): COpaquePointer? = memScoped { u_memrchr32(s?.getPointer(this), c, count) }

fun u_unescape(src: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int): Int = proc(procs, 677, "icuuc.dll", "u_unescape").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(src), address(dest), destCapacity)

fun u_unescape(src: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int): Int = memScoped { u_unescape(src?.getPointer(this), dest?.getPointer(this), destCapacity) }

fun u_unescapeAt(charAt: CPointer<*>?, offset: CPointer<*>?, length: Int, context: CPointer<*>?): Int = proc(procs, 678, "icuuc.dll", "u_unescapeAt").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(charAt), address(offset), length, address(context))

fun u_unescapeAt(charAt: CValuesRef<*>?, offset: CValuesRef<*>?, length: Int, context: CValuesRef<*>?): Int = memScoped { u_unescapeAt(charAt?.getPointer(this), offset?.getPointer(this), length, context?.getPointer(this)) }

fun u_strToUpper(dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, locale: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 679, "icuuc.dll", "u_strToUpper").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(dest), destCapacity, address(src), srcLength, address(locale), address(pErrorCode))

fun u_strToUpper(dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, locale: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { u_strToUpper(dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, locale?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strToLower(dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, locale: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 680, "icuuc.dll", "u_strToLower").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(dest), destCapacity, address(src), srcLength, address(locale), address(pErrorCode))

fun u_strToLower(dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, locale: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { u_strToLower(dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, locale?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strToTitle(dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, titleIter: CPointer<*>?, locale: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 681, "icuuc.dll", "u_strToTitle").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(dest), destCapacity, address(src), srcLength, address(titleIter), address(locale), address(pErrorCode))

fun u_strToTitle(dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, titleIter: CValuesRef<*>?, locale: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { u_strToTitle(dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, titleIter?.getPointer(this), locale?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strFoldCase(dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, options: UInt, pErrorCode: CPointer<*>?): Int = proc(procs, 682, "icuuc.dll", "u_strFoldCase").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(dest), destCapacity, address(src), srcLength, options.toInt(), address(pErrorCode))

fun u_strFoldCase(dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, options: UInt, pErrorCode: CValuesRef<*>?): Int = memScoped { u_strFoldCase(dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, options, pErrorCode?.getPointer(this)) }

fun u_strToWCS(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 683, "icuuc.dll", "u_strToWCS").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strToWCS(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToWCS(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strFromWCS(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 684, "icuuc.dll", "u_strFromWCS").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromWCS(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromWCS(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strToUTF8(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 685, "icuuc.dll", "u_strToUTF8").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strToUTF8(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToUTF8(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strFromUTF8(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 686, "icuuc.dll", "u_strFromUTF8").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromUTF8(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromUTF8(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strToUTF8WithSub(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 687, "icuuc.dll", "u_strToUTF8WithSub").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, subchar, address(pNumSubstitutions), address(pErrorCode)).toCPointer<COpaque>()

fun u_strToUTF8WithSub(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToUTF8WithSub(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, subchar, pNumSubstitutions?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strFromUTF8WithSub(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 688, "icuuc.dll", "u_strFromUTF8WithSub").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, subchar, address(pNumSubstitutions), address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromUTF8WithSub(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromUTF8WithSub(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, subchar, pNumSubstitutions?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strFromUTF8Lenient(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 689, "icuuc.dll", "u_strFromUTF8Lenient").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromUTF8Lenient(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromUTF8Lenient(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strToUTF32(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 690, "icuuc.dll", "u_strToUTF32").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strToUTF32(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToUTF32(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strFromUTF32(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 691, "icuuc.dll", "u_strFromUTF32").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromUTF32(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromUTF32(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strToUTF32WithSub(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 692, "icuuc.dll", "u_strToUTF32WithSub").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, subchar, address(pNumSubstitutions), address(pErrorCode)).toCPointer<COpaque>()

fun u_strToUTF32WithSub(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToUTF32WithSub(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, subchar, pNumSubstitutions?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strFromUTF32WithSub(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 693, "icuuc.dll", "u_strFromUTF32WithSub").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, subchar, address(pNumSubstitutions), address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromUTF32WithSub(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromUTF32WithSub(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, subchar, pNumSubstitutions?.getPointer(this), pErrorCode?.getPointer(this)) }

fun u_strToJavaModifiedUTF8(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 694, "icuuc.dll", "u_strToJavaModifiedUTF8").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, address(pErrorCode)).toCPointer<COpaque>()

fun u_strToJavaModifiedUTF8(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strToJavaModifiedUTF8(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun u_strFromJavaModifiedUTF8WithSub(dest: CPointer<*>?, destCapacity: Int, pDestLength: CPointer<*>?, src: CPointer<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 695, "icuuc.dll", "u_strFromJavaModifiedUTF8WithSub").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Long) -> Long>>()!!(address(dest), destCapacity, address(pDestLength), address(src), srcLength, subchar, address(pNumSubstitutions), address(pErrorCode)).toCPointer<COpaque>()

fun u_strFromJavaModifiedUTF8WithSub(dest: CValuesRef<*>?, destCapacity: Int, pDestLength: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, subchar: Int, pNumSubstitutions: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { u_strFromJavaModifiedUTF8WithSub(dest?.getPointer(this), destCapacity, pDestLength?.getPointer(this), src?.getPointer(this), srcLength, subchar, pNumSubstitutions?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucasemap_open(locale: CPointer<*>?, options: UInt, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 696, "icuuc.dll", "ucasemap_open").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(locale), options.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun ucasemap_open(locale: CValuesRef<*>?, options: UInt, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { ucasemap_open(locale?.getPointer(this), options, pErrorCode?.getPointer(this)) }

fun ucasemap_close(csm: CPointer<*>?): Unit = proc(procs, 697, "icuuc.dll", "ucasemap_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(csm))

fun ucasemap_close(csm: CValuesRef<*>?): Unit = memScoped { ucasemap_close(csm?.getPointer(this)) }

fun ucasemap_getLocale(csm: CPointer<*>?): COpaquePointer? = proc(procs, 698, "icuuc.dll", "ucasemap_getLocale").toCPointer<CFunction<(Long) -> Long>>()!!(address(csm)).toCPointer<COpaque>()

fun ucasemap_getLocale(csm: CValuesRef<*>?): COpaquePointer? = memScoped { ucasemap_getLocale(csm?.getPointer(this)) }

fun ucasemap_getOptions(csm: CPointer<*>?): UInt = proc(procs, 699, "icuuc.dll", "ucasemap_getOptions").toCPointer<CFunction<(Long) -> Int>>()!!(address(csm)).toUInt()

fun ucasemap_getOptions(csm: CValuesRef<*>?): UInt = memScoped { ucasemap_getOptions(csm?.getPointer(this)) }

fun ucasemap_setLocale(csm: CPointer<*>?, locale: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 700, "icuuc.dll", "ucasemap_setLocale").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(csm), address(locale), address(pErrorCode))

fun ucasemap_setLocale(csm: CValuesRef<*>?, locale: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucasemap_setLocale(csm?.getPointer(this), locale?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucasemap_setOptions(csm: CPointer<*>?, options: UInt, pErrorCode: CPointer<*>?): Unit = proc(procs, 701, "icuuc.dll", "ucasemap_setOptions").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(csm), options.toInt(), address(pErrorCode))

fun ucasemap_setOptions(csm: CValuesRef<*>?, options: UInt, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucasemap_setOptions(csm?.getPointer(this), options, pErrorCode?.getPointer(this)) }

fun ucasemap_getBreakIterator(csm: CPointer<*>?): COpaquePointer? = proc(procs, 702, "icuuc.dll", "ucasemap_getBreakIterator").toCPointer<CFunction<(Long) -> Long>>()!!(address(csm)).toCPointer<COpaque>()

fun ucasemap_getBreakIterator(csm: CValuesRef<*>?): COpaquePointer? = memScoped { ucasemap_getBreakIterator(csm?.getPointer(this)) }

fun ucasemap_setBreakIterator(csm: CPointer<*>?, iterToAdopt: CPointer<*>?, pErrorCode: CPointer<*>?): Unit = proc(procs, 703, "icuuc.dll", "ucasemap_setBreakIterator").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(csm), address(iterToAdopt), address(pErrorCode))

fun ucasemap_setBreakIterator(csm: CValuesRef<*>?, iterToAdopt: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucasemap_setBreakIterator(csm?.getPointer(this), iterToAdopt?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucasemap_toTitle(csm: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 704, "icuuc.dll", "ucasemap_toTitle").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(csm), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucasemap_toTitle(csm: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucasemap_toTitle(csm?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucasemap_utf8ToLower(csm: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 705, "icuuc.dll", "ucasemap_utf8ToLower").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(csm), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucasemap_utf8ToLower(csm: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucasemap_utf8ToLower(csm?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucasemap_utf8ToUpper(csm: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 706, "icuuc.dll", "ucasemap_utf8ToUpper").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(csm), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucasemap_utf8ToUpper(csm: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucasemap_utf8ToUpper(csm?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucasemap_utf8ToTitle(csm: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 707, "icuuc.dll", "ucasemap_utf8ToTitle").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(csm), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucasemap_utf8ToTitle(csm: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucasemap_utf8ToTitle(csm?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun ucasemap_utf8FoldCase(csm: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, src: CPointer<*>?, srcLength: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 708, "icuuc.dll", "ucasemap_utf8FoldCase").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(csm), address(dest), destCapacity, address(src), srcLength, address(pErrorCode))

fun ucasemap_utf8FoldCase(csm: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, src: CValuesRef<*>?, srcLength: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucasemap_utf8FoldCase(csm?.getPointer(this), dest?.getPointer(this), destCapacity, src?.getPointer(this), srcLength, pErrorCode?.getPointer(this)) }

fun usprep_open(path: CPointer<*>?, fileName: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 709, "icuuc.dll", "usprep_open").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(path), address(fileName), address(status)).toCPointer<COpaque>()

fun usprep_open(path: CValuesRef<*>?, fileName: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { usprep_open(path?.getPointer(this), fileName?.getPointer(this), status?.getPointer(this)) }

fun usprep_openByType(type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 710, "icuuc.dll", "usprep_openByType").toCPointer<CFunction<(Int, Long) -> Long>>()!!(type, address(status)).toCPointer<COpaque>()

fun usprep_openByType(type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { usprep_openByType(type, status?.getPointer(this)) }

fun usprep_close(profile: CPointer<*>?): Unit = proc(procs, 711, "icuuc.dll", "usprep_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(profile))

fun usprep_close(profile: CValuesRef<*>?): Unit = memScoped { usprep_close(profile?.getPointer(this)) }

fun usprep_prepare(prep: CPointer<*>?, src: CPointer<*>?, srcLength: Int, dest: CPointer<*>?, destCapacity: Int, options: Int, parseError: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 712, "icuuc.dll", "usprep_prepare").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(prep), address(src), srcLength, address(dest), destCapacity, options, address(parseError), address(status))

fun usprep_prepare(prep: CValuesRef<*>?, src: CValuesRef<*>?, srcLength: Int, dest: CValuesRef<*>?, destCapacity: Int, options: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { usprep_prepare(prep?.getPointer(this), src?.getPointer(this), srcLength, dest?.getPointer(this), destCapacity, options, parseError?.getPointer(this), status?.getPointer(this)) }

fun uidna_openUTS46(options: UInt, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 713, "icuuc.dll", "uidna_openUTS46").toCPointer<CFunction<(Int, Long) -> Long>>()!!(options.toInt(), address(pErrorCode)).toCPointer<COpaque>()

fun uidna_openUTS46(options: UInt, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { uidna_openUTS46(options, pErrorCode?.getPointer(this)) }

fun uidna_close(idna: CPointer<*>?): Unit = proc(procs, 714, "icuuc.dll", "uidna_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(idna))

fun uidna_close(idna: CValuesRef<*>?): Unit = memScoped { uidna_close(idna?.getPointer(this)) }

fun uidna_labelToASCII(idna: CPointer<*>?, label: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 715, "icuuc.dll", "uidna_labelToASCII").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(label), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_labelToASCII(idna: CValuesRef<*>?, label: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_labelToASCII(idna?.getPointer(this), label?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_labelToUnicode(idna: CPointer<*>?, label: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 716, "icuuc.dll", "uidna_labelToUnicode").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(label), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_labelToUnicode(idna: CValuesRef<*>?, label: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_labelToUnicode(idna?.getPointer(this), label?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_nameToASCII(idna: CPointer<*>?, name: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 717, "icuuc.dll", "uidna_nameToASCII").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(name), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_nameToASCII(idna: CValuesRef<*>?, name: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_nameToASCII(idna?.getPointer(this), name?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_nameToUnicode(idna: CPointer<*>?, name: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 718, "icuuc.dll", "uidna_nameToUnicode").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(name), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_nameToUnicode(idna: CValuesRef<*>?, name: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_nameToUnicode(idna?.getPointer(this), name?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_labelToASCII_UTF8(idna: CPointer<*>?, label: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 719, "icuuc.dll", "uidna_labelToASCII_UTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(label), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_labelToASCII_UTF8(idna: CValuesRef<*>?, label: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_labelToASCII_UTF8(idna?.getPointer(this), label?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_labelToUnicodeUTF8(idna: CPointer<*>?, label: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 720, "icuuc.dll", "uidna_labelToUnicodeUTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(label), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_labelToUnicodeUTF8(idna: CValuesRef<*>?, label: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_labelToUnicodeUTF8(idna?.getPointer(this), label?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_nameToASCII_UTF8(idna: CPointer<*>?, name: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 721, "icuuc.dll", "uidna_nameToASCII_UTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(name), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_nameToASCII_UTF8(idna: CValuesRef<*>?, name: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_nameToASCII_UTF8(idna?.getPointer(this), name?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uidna_nameToUnicodeUTF8(idna: CPointer<*>?, name: CPointer<*>?, length: Int, dest: CPointer<*>?, capacity: Int, pInfo: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 722, "icuuc.dll", "uidna_nameToUnicodeUTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(idna), address(name), length, address(dest), capacity, address(pInfo), address(pErrorCode))

fun uidna_nameToUnicodeUTF8(idna: CValuesRef<*>?, name: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, capacity: Int, pInfo: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { uidna_nameToUnicodeUTF8(idna?.getPointer(this), name?.getPointer(this), length, dest?.getPointer(this), capacity, pInfo?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ubrk_open(type: Int, locale: CPointer<*>?, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 723, "icuuc.dll", "ubrk_open").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Long>>()!!(type, address(locale), address(text), textLength, address(status)).toCPointer<COpaque>()

fun ubrk_open(type: Int, locale: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_open(type, locale?.getPointer(this), text?.getPointer(this), textLength, status?.getPointer(this)) }

fun ubrk_openRules(rules: CPointer<*>?, rulesLength: Int, text: CPointer<*>?, textLength: Int, parseErr: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 724, "icuuc.dll", "ubrk_openRules").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Long>>()!!(address(rules), rulesLength, address(text), textLength, address(parseErr), address(status)).toCPointer<COpaque>()

fun ubrk_openRules(rules: CValuesRef<*>?, rulesLength: Int, text: CValuesRef<*>?, textLength: Int, parseErr: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_openRules(rules?.getPointer(this), rulesLength, text?.getPointer(this), textLength, parseErr?.getPointer(this), status?.getPointer(this)) }

fun ubrk_openBinaryRules(binaryRules: CPointer<*>?, rulesLength: Int, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 725, "icuuc.dll", "ubrk_openBinaryRules").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(binaryRules), rulesLength, address(text), textLength, address(status)).toCPointer<COpaque>()

fun ubrk_openBinaryRules(binaryRules: CValuesRef<*>?, rulesLength: Int, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_openBinaryRules(binaryRules?.getPointer(this), rulesLength, text?.getPointer(this), textLength, status?.getPointer(this)) }

fun ubrk_safeClone(bi: CPointer<*>?, stackBuffer: CPointer<*>?, pBufferSize: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 726, "icuuc.dll", "ubrk_safeClone").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(bi), address(stackBuffer), address(pBufferSize), address(status)).toCPointer<COpaque>()

fun ubrk_safeClone(bi: CValuesRef<*>?, stackBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_safeClone(bi?.getPointer(this), stackBuffer?.getPointer(this), pBufferSize?.getPointer(this), status?.getPointer(this)) }

fun ubrk_clone(bi: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 727, "icu.dll", "ubrk_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(bi), address(status)).toCPointer<COpaque>()

fun ubrk_clone(bi: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_clone(bi?.getPointer(this), status?.getPointer(this)) }

fun ubrk_close(bi: CPointer<*>?): Unit = proc(procs, 728, "icuuc.dll", "ubrk_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(bi))

fun ubrk_close(bi: CValuesRef<*>?): Unit = memScoped { ubrk_close(bi?.getPointer(this)) }

fun ubrk_setText(bi: CPointer<*>?, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): Unit = proc(procs, 729, "icuuc.dll", "ubrk_setText").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(bi), address(text), textLength, address(status))

fun ubrk_setText(bi: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): Unit = memScoped { ubrk_setText(bi?.getPointer(this), text?.getPointer(this), textLength, status?.getPointer(this)) }

fun ubrk_setUText(bi: CPointer<*>?, text: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 730, "icuuc.dll", "ubrk_setUText").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(bi), address(text), address(status))

fun ubrk_setUText(bi: CValuesRef<*>?, text: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ubrk_setUText(bi?.getPointer(this), text?.getPointer(this), status?.getPointer(this)) }

fun ubrk_current(bi: CPointer<*>?): Int = proc(procs, 731, "icuuc.dll", "ubrk_current").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_current(bi: CValuesRef<*>?): Int = memScoped { ubrk_current(bi?.getPointer(this)) }

fun ubrk_next(bi: CPointer<*>?): Int = proc(procs, 732, "icuuc.dll", "ubrk_next").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_next(bi: CValuesRef<*>?): Int = memScoped { ubrk_next(bi?.getPointer(this)) }

fun ubrk_previous(bi: CPointer<*>?): Int = proc(procs, 733, "icuuc.dll", "ubrk_previous").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_previous(bi: CValuesRef<*>?): Int = memScoped { ubrk_previous(bi?.getPointer(this)) }

fun ubrk_first(bi: CPointer<*>?): Int = proc(procs, 734, "icuuc.dll", "ubrk_first").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_first(bi: CValuesRef<*>?): Int = memScoped { ubrk_first(bi?.getPointer(this)) }

fun ubrk_last(bi: CPointer<*>?): Int = proc(procs, 735, "icuuc.dll", "ubrk_last").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_last(bi: CValuesRef<*>?): Int = memScoped { ubrk_last(bi?.getPointer(this)) }

fun ubrk_preceding(bi: CPointer<*>?, offset: Int): Int = proc(procs, 736, "icuuc.dll", "ubrk_preceding").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(bi), offset)

fun ubrk_preceding(bi: CValuesRef<*>?, offset: Int): Int = memScoped { ubrk_preceding(bi?.getPointer(this), offset) }

fun ubrk_following(bi: CPointer<*>?, offset: Int): Int = proc(procs, 737, "icuuc.dll", "ubrk_following").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(bi), offset)

fun ubrk_following(bi: CValuesRef<*>?, offset: Int): Int = memScoped { ubrk_following(bi?.getPointer(this), offset) }

fun ubrk_getAvailable(index: Int): COpaquePointer? = proc(procs, 738, "icuuc.dll", "ubrk_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(index).toCPointer<COpaque>()

fun ubrk_countAvailable(): Int = proc(procs, 739, "icuuc.dll", "ubrk_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun ubrk_isBoundary(bi: CPointer<*>?, offset: Int): Byte = proc(procs, 740, "icuuc.dll", "ubrk_isBoundary").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(bi), offset).toByte()

fun ubrk_isBoundary(bi: CValuesRef<*>?, offset: Int): Byte = memScoped { ubrk_isBoundary(bi?.getPointer(this), offset) }

fun ubrk_getRuleStatus(bi: CPointer<*>?): Int = proc(procs, 741, "icuuc.dll", "ubrk_getRuleStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(bi))

fun ubrk_getRuleStatus(bi: CValuesRef<*>?): Int = memScoped { ubrk_getRuleStatus(bi?.getPointer(this)) }

fun ubrk_getRuleStatusVec(bi: CPointer<*>?, fillInVec: CPointer<*>?, capacity: Int, status: CPointer<*>?): Int = proc(procs, 742, "icuuc.dll", "ubrk_getRuleStatusVec").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(bi), address(fillInVec), capacity, address(status))

fun ubrk_getRuleStatusVec(bi: CValuesRef<*>?, fillInVec: CValuesRef<*>?, capacity: Int, status: CValuesRef<*>?): Int = memScoped { ubrk_getRuleStatusVec(bi?.getPointer(this), fillInVec?.getPointer(this), capacity, status?.getPointer(this)) }

fun ubrk_getLocaleByType(bi: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 743, "icuuc.dll", "ubrk_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(bi), type, address(status)).toCPointer<COpaque>()

fun ubrk_getLocaleByType(bi: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ubrk_getLocaleByType(bi?.getPointer(this), type, status?.getPointer(this)) }

fun ubrk_refreshUText(bi: CPointer<*>?, text: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 744, "icuuc.dll", "ubrk_refreshUText").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(bi), address(text), address(status))

fun ubrk_refreshUText(bi: CValuesRef<*>?, text: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ubrk_refreshUText(bi?.getPointer(this), text?.getPointer(this), status?.getPointer(this)) }

fun ubrk_getBinaryRules(bi: CPointer<*>?, binaryRules: CPointer<*>?, rulesCapacity: Int, status: CPointer<*>?): Int = proc(procs, 745, "icuuc.dll", "ubrk_getBinaryRules").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(bi), address(binaryRules), rulesCapacity, address(status))

fun ubrk_getBinaryRules(bi: CValuesRef<*>?, binaryRules: CValuesRef<*>?, rulesCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ubrk_getBinaryRules(bi?.getPointer(this), binaryRules?.getPointer(this), rulesCapacity, status?.getPointer(this)) }

fun u_getDataVersion(dataVersionFillin: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 746, "icuuc.dll", "u_getDataVersion").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(dataVersionFillin), address(status))

fun u_getDataVersion(dataVersionFillin: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { u_getDataVersion(dataVersionFillin?.getPointer(this), status?.getPointer(this)) }

fun ucal_openTimeZoneIDEnumeration(zoneType: Int, region: CPointer<*>?, rawOffset: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 747, "icuin.dll", "ucal_openTimeZoneIDEnumeration").toCPointer<CFunction<(Int, Long, Long, Long) -> Long>>()!!(zoneType, address(region), address(rawOffset), address(ec)).toCPointer<COpaque>()

fun ucal_openTimeZoneIDEnumeration(zoneType: Int, region: CValuesRef<*>?, rawOffset: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_openTimeZoneIDEnumeration(zoneType, region?.getPointer(this), rawOffset?.getPointer(this), ec?.getPointer(this)) }

fun ucal_openTimeZones(ec: CPointer<*>?): COpaquePointer? = proc(procs, 748, "icuin.dll", "ucal_openTimeZones").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun ucal_openTimeZones(ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_openTimeZones(ec?.getPointer(this)) }

fun ucal_openCountryTimeZones(country: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 749, "icuin.dll", "ucal_openCountryTimeZones").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(country), address(ec)).toCPointer<COpaque>()

fun ucal_openCountryTimeZones(country: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_openCountryTimeZones(country?.getPointer(this), ec?.getPointer(this)) }

fun ucal_getDefaultTimeZone(result: CPointer<*>?, resultCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 750, "icuin.dll", "ucal_getDefaultTimeZone").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(result), resultCapacity, address(ec))

fun ucal_getDefaultTimeZone(result: CValuesRef<*>?, resultCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { ucal_getDefaultTimeZone(result?.getPointer(this), resultCapacity, ec?.getPointer(this)) }

fun ucal_setDefaultTimeZone(zoneID: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 751, "icuin.dll", "ucal_setDefaultTimeZone").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(zoneID), address(ec))

fun ucal_setDefaultTimeZone(zoneID: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { ucal_setDefaultTimeZone(zoneID?.getPointer(this), ec?.getPointer(this)) }

fun ucal_getHostTimeZone(result: CPointer<*>?, resultCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 752, "icu.dll", "ucal_getHostTimeZone").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(result), resultCapacity, address(ec))

fun ucal_getHostTimeZone(result: CValuesRef<*>?, resultCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { ucal_getHostTimeZone(result?.getPointer(this), resultCapacity, ec?.getPointer(this)) }

fun ucal_getDSTSavings(zoneID: CPointer<*>?, ec: CPointer<*>?): Int = proc(procs, 753, "icuin.dll", "ucal_getDSTSavings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(zoneID), address(ec))

fun ucal_getDSTSavings(zoneID: CValuesRef<*>?, ec: CValuesRef<*>?): Int = memScoped { ucal_getDSTSavings(zoneID?.getPointer(this), ec?.getPointer(this)) }

fun ucal_getNow(): Double = proc(procs, 754, "icuin.dll", "ucal_getNow").toCPointer<CFunction<() -> Double>>()!!()

fun ucal_open(zoneID: CPointer<*>?, len: Int, locale: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 755, "icuin.dll", "ucal_open").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(zoneID), len, address(locale), type, address(status)).toCPointer<COpaque>()

fun ucal_open(zoneID: CValuesRef<*>?, len: Int, locale: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_open(zoneID?.getPointer(this), len, locale?.getPointer(this), type, status?.getPointer(this)) }

fun ucal_close(cal: CPointer<*>?): Unit = proc(procs, 756, "icuin.dll", "ucal_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(cal))

fun ucal_close(cal: CValuesRef<*>?): Unit = memScoped { ucal_close(cal?.getPointer(this)) }

fun ucal_clone(cal: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 757, "icuin.dll", "ucal_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(cal), address(status)).toCPointer<COpaque>()

fun ucal_clone(cal: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_clone(cal?.getPointer(this), status?.getPointer(this)) }

fun ucal_setTimeZone(cal: CPointer<*>?, zoneID: CPointer<*>?, len: Int, status: CPointer<*>?): Unit = proc(procs, 758, "icuin.dll", "ucal_setTimeZone").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(cal), address(zoneID), len, address(status))

fun ucal_setTimeZone(cal: CValuesRef<*>?, zoneID: CValuesRef<*>?, len: Int, status: CValuesRef<*>?): Unit = memScoped { ucal_setTimeZone(cal?.getPointer(this), zoneID?.getPointer(this), len, status?.getPointer(this)) }

fun ucal_getTimeZoneID(cal: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 759, "icuin.dll", "ucal_getTimeZoneID").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(cal), address(result), resultLength, address(status))

fun ucal_getTimeZoneID(cal: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getTimeZoneID(cal?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun ucal_getTimeZoneDisplayName(cal: CPointer<*>?, type: Int, locale: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 760, "icuin.dll", "ucal_getTimeZoneDisplayName").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(cal), type, address(locale), address(result), resultLength, address(status))

fun ucal_getTimeZoneDisplayName(cal: CValuesRef<*>?, type: Int, locale: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getTimeZoneDisplayName(cal?.getPointer(this), type, locale?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun ucal_inDaylightTime(cal: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 761, "icuin.dll", "ucal_inDaylightTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cal), address(status)).toByte()

fun ucal_inDaylightTime(cal: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { ucal_inDaylightTime(cal?.getPointer(this), status?.getPointer(this)) }

fun ucal_setGregorianChange(cal: CPointer<*>?, date: Double, pErrorCode: CPointer<*>?): Unit = proc(procs, 762, "icuin.dll", "ucal_setGregorianChange").toCPointer<CFunction<(Long, Double, Long) -> Unit>>()!!(address(cal), date, address(pErrorCode))

fun ucal_setGregorianChange(cal: CValuesRef<*>?, date: Double, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucal_setGregorianChange(cal?.getPointer(this), date, pErrorCode?.getPointer(this)) }

fun ucal_getGregorianChange(cal: CPointer<*>?, pErrorCode: CPointer<*>?): Double = proc(procs, 763, "icuin.dll", "ucal_getGregorianChange").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(cal), address(pErrorCode))

fun ucal_getGregorianChange(cal: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Double = memScoped { ucal_getGregorianChange(cal?.getPointer(this), pErrorCode?.getPointer(this)) }

fun ucal_getAttribute(cal: CPointer<*>?, attr: Int): Int = proc(procs, 764, "icuin.dll", "ucal_getAttribute").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(cal), attr)

fun ucal_getAttribute(cal: CValuesRef<*>?, attr: Int): Int = memScoped { ucal_getAttribute(cal?.getPointer(this), attr) }

fun ucal_setAttribute(cal: CPointer<*>?, attr: Int, newValue: Int): Unit = proc(procs, 765, "icuin.dll", "ucal_setAttribute").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(cal), attr, newValue)

fun ucal_setAttribute(cal: CValuesRef<*>?, attr: Int, newValue: Int): Unit = memScoped { ucal_setAttribute(cal?.getPointer(this), attr, newValue) }

fun ucal_getAvailable(localeIndex: Int): COpaquePointer? = proc(procs, 766, "icuin.dll", "ucal_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(localeIndex).toCPointer<COpaque>()

fun ucal_countAvailable(): Int = proc(procs, 767, "icuin.dll", "ucal_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun ucal_getMillis(cal: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 768, "icuin.dll", "ucal_getMillis").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(cal), address(status))

fun ucal_getMillis(cal: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { ucal_getMillis(cal?.getPointer(this), status?.getPointer(this)) }

fun ucal_setMillis(cal: CPointer<*>?, dateTime: Double, status: CPointer<*>?): Unit = proc(procs, 769, "icuin.dll", "ucal_setMillis").toCPointer<CFunction<(Long, Double, Long) -> Unit>>()!!(address(cal), dateTime, address(status))

fun ucal_setMillis(cal: CValuesRef<*>?, dateTime: Double, status: CValuesRef<*>?): Unit = memScoped { ucal_setMillis(cal?.getPointer(this), dateTime, status?.getPointer(this)) }

fun ucal_setDate(cal: CPointer<*>?, year: Int, month: Int, date: Int, status: CPointer<*>?): Unit = proc(procs, 770, "icuin.dll", "ucal_setDate").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Unit>>()!!(address(cal), year, month, date, address(status))

fun ucal_setDate(cal: CValuesRef<*>?, year: Int, month: Int, date: Int, status: CValuesRef<*>?): Unit = memScoped { ucal_setDate(cal?.getPointer(this), year, month, date, status?.getPointer(this)) }

fun ucal_setDateTime(cal: CPointer<*>?, year: Int, month: Int, date: Int, hour: Int, minute: Int, second: Int, status: CPointer<*>?): Unit = proc(procs, 771, "icuin.dll", "ucal_setDateTime").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(address(cal), year, month, date, hour, minute, second, address(status))

fun ucal_setDateTime(cal: CValuesRef<*>?, year: Int, month: Int, date: Int, hour: Int, minute: Int, second: Int, status: CValuesRef<*>?): Unit = memScoped { ucal_setDateTime(cal?.getPointer(this), year, month, date, hour, minute, second, status?.getPointer(this)) }

fun ucal_equivalentTo(cal1: CPointer<*>?, cal2: CPointer<*>?): Byte = proc(procs, 772, "icuin.dll", "ucal_equivalentTo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cal1), address(cal2)).toByte()

fun ucal_equivalentTo(cal1: CValuesRef<*>?, cal2: CValuesRef<*>?): Byte = memScoped { ucal_equivalentTo(cal1?.getPointer(this), cal2?.getPointer(this)) }

fun ucal_add(cal: CPointer<*>?, field: Int, amount: Int, status: CPointer<*>?): Unit = proc(procs, 773, "icuin.dll", "ucal_add").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(cal), field, amount, address(status))

fun ucal_add(cal: CValuesRef<*>?, field: Int, amount: Int, status: CValuesRef<*>?): Unit = memScoped { ucal_add(cal?.getPointer(this), field, amount, status?.getPointer(this)) }

fun ucal_roll(cal: CPointer<*>?, field: Int, amount: Int, status: CPointer<*>?): Unit = proc(procs, 774, "icuin.dll", "ucal_roll").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(cal), field, amount, address(status))

fun ucal_roll(cal: CValuesRef<*>?, field: Int, amount: Int, status: CValuesRef<*>?): Unit = memScoped { ucal_roll(cal?.getPointer(this), field, amount, status?.getPointer(this)) }

fun ucal_get(cal: CPointer<*>?, field: Int, status: CPointer<*>?): Int = proc(procs, 775, "icuin.dll", "ucal_get").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(cal), field, address(status))

fun ucal_get(cal: CValuesRef<*>?, field: Int, status: CValuesRef<*>?): Int = memScoped { ucal_get(cal?.getPointer(this), field, status?.getPointer(this)) }

fun ucal_set(cal: CPointer<*>?, field: Int, value0: Int): Unit = proc(procs, 776, "icuin.dll", "ucal_set").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(cal), field, value0)

fun ucal_set(cal: CValuesRef<*>?, field: Int, value0: Int): Unit = memScoped { ucal_set(cal?.getPointer(this), field, value0) }

fun ucal_isSet(cal: CPointer<*>?, field: Int): Byte = proc(procs, 777, "icuin.dll", "ucal_isSet").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(cal), field).toByte()

fun ucal_isSet(cal: CValuesRef<*>?, field: Int): Byte = memScoped { ucal_isSet(cal?.getPointer(this), field) }

fun ucal_clearField(cal: CPointer<*>?, field: Int): Unit = proc(procs, 778, "icuin.dll", "ucal_clearField").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(cal), field)

fun ucal_clearField(cal: CValuesRef<*>?, field: Int): Unit = memScoped { ucal_clearField(cal?.getPointer(this), field) }

fun ucal_clear(calendar: CPointer<*>?): Unit = proc(procs, 779, "icuin.dll", "ucal_clear").toCPointer<CFunction<(Long) -> Unit>>()!!(address(calendar))

fun ucal_clear(calendar: CValuesRef<*>?): Unit = memScoped { ucal_clear(calendar?.getPointer(this)) }

fun ucal_getLimit(cal: CPointer<*>?, field: Int, type: Int, status: CPointer<*>?): Int = proc(procs, 780, "icuin.dll", "ucal_getLimit").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(cal), field, type, address(status))

fun ucal_getLimit(cal: CValuesRef<*>?, field: Int, type: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getLimit(cal?.getPointer(this), field, type, status?.getPointer(this)) }

fun ucal_getLocaleByType(cal: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 781, "icuin.dll", "ucal_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(cal), type, address(status)).toCPointer<COpaque>()

fun ucal_getLocaleByType(cal: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_getLocaleByType(cal?.getPointer(this), type, status?.getPointer(this)) }

fun ucal_getTZDataVersion(status: CPointer<*>?): COpaquePointer? = proc(procs, 782, "icuin.dll", "ucal_getTZDataVersion").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ucal_getTZDataVersion(status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_getTZDataVersion(status?.getPointer(this)) }

fun ucal_getCanonicalTimeZoneID(id: CPointer<*>?, len: Int, result: CPointer<*>?, resultCapacity: Int, isSystemID: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 783, "icuin.dll", "ucal_getCanonicalTimeZoneID").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(id), len, address(result), resultCapacity, address(isSystemID), address(status))

fun ucal_getCanonicalTimeZoneID(id: CValuesRef<*>?, len: Int, result: CValuesRef<*>?, resultCapacity: Int, isSystemID: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucal_getCanonicalTimeZoneID(id?.getPointer(this), len, result?.getPointer(this), resultCapacity, isSystemID?.getPointer(this), status?.getPointer(this)) }

fun ucal_getType(cal: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 784, "icuin.dll", "ucal_getType").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(cal), address(status)).toCPointer<COpaque>()

fun ucal_getType(cal: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_getType(cal?.getPointer(this), status?.getPointer(this)) }

fun ucal_getKeywordValuesForLocale(key: CPointer<*>?, locale: CPointer<*>?, commonlyUsed: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 785, "icuin.dll", "ucal_getKeywordValuesForLocale").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(key), address(locale), commonlyUsed.toInt(), address(status)).toCPointer<COpaque>()

fun ucal_getKeywordValuesForLocale(key: CValuesRef<*>?, locale: CValuesRef<*>?, commonlyUsed: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucal_getKeywordValuesForLocale(key?.getPointer(this), locale?.getPointer(this), commonlyUsed, status?.getPointer(this)) }

fun ucal_getDayOfWeekType(cal: CPointer<*>?, dayOfWeek: Int, status: CPointer<*>?): Int = proc(procs, 786, "icuin.dll", "ucal_getDayOfWeekType").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(cal), dayOfWeek, address(status))

fun ucal_getDayOfWeekType(cal: CValuesRef<*>?, dayOfWeek: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getDayOfWeekType(cal?.getPointer(this), dayOfWeek, status?.getPointer(this)) }

fun ucal_getWeekendTransition(cal: CPointer<*>?, dayOfWeek: Int, status: CPointer<*>?): Int = proc(procs, 787, "icuin.dll", "ucal_getWeekendTransition").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(cal), dayOfWeek, address(status))

fun ucal_getWeekendTransition(cal: CValuesRef<*>?, dayOfWeek: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getWeekendTransition(cal?.getPointer(this), dayOfWeek, status?.getPointer(this)) }

fun ucal_isWeekend(cal: CPointer<*>?, date: Double, status: CPointer<*>?): Byte = proc(procs, 788, "icuin.dll", "ucal_isWeekend").toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(cal), date, address(status)).toByte()

fun ucal_isWeekend(cal: CValuesRef<*>?, date: Double, status: CValuesRef<*>?): Byte = memScoped { ucal_isWeekend(cal?.getPointer(this), date, status?.getPointer(this)) }

fun ucal_getFieldDifference(cal: CPointer<*>?, target: Double, field: Int, status: CPointer<*>?): Int = proc(procs, 789, "icuin.dll", "ucal_getFieldDifference").toCPointer<CFunction<(Long, Double, Int, Long) -> Int>>()!!(address(cal), target, field, address(status))

fun ucal_getFieldDifference(cal: CValuesRef<*>?, target: Double, field: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getFieldDifference(cal?.getPointer(this), target, field, status?.getPointer(this)) }

fun ucal_getTimeZoneTransitionDate(cal: CPointer<*>?, type: Int, transition: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 790, "icuin.dll", "ucal_getTimeZoneTransitionDate").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(cal), type, address(transition), address(status)).toByte()

fun ucal_getTimeZoneTransitionDate(cal: CValuesRef<*>?, type: Int, transition: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { ucal_getTimeZoneTransitionDate(cal?.getPointer(this), type, transition?.getPointer(this), status?.getPointer(this)) }

fun ucal_getWindowsTimeZoneID(id: CPointer<*>?, len: Int, winid: CPointer<*>?, winidCapacity: Int, status: CPointer<*>?): Int = proc(procs, 791, "icuin.dll", "ucal_getWindowsTimeZoneID").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(id), len, address(winid), winidCapacity, address(status))

fun ucal_getWindowsTimeZoneID(id: CValuesRef<*>?, len: Int, winid: CValuesRef<*>?, winidCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getWindowsTimeZoneID(id?.getPointer(this), len, winid?.getPointer(this), winidCapacity, status?.getPointer(this)) }

fun ucal_getTimeZoneIDForWindowsID(winid: CPointer<*>?, len: Int, region: CPointer<*>?, id: CPointer<*>?, idCapacity: Int, status: CPointer<*>?): Int = proc(procs, 792, "icuin.dll", "ucal_getTimeZoneIDForWindowsID").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(winid), len, address(region), address(id), idCapacity, address(status))

fun ucal_getTimeZoneIDForWindowsID(winid: CValuesRef<*>?, len: Int, region: CValuesRef<*>?, id: CValuesRef<*>?, idCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ucal_getTimeZoneIDForWindowsID(winid?.getPointer(this), len, region?.getPointer(this), id?.getPointer(this), idCapacity, status?.getPointer(this)) }

fun ucal_getTimeZoneOffsetFromLocal(cal: CPointer<*>?, nonExistingTimeOpt: Int, duplicatedTimeOpt: Int, rawOffset: CPointer<*>?, dstOffset: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 793, "icu.dll", "ucal_getTimeZoneOffsetFromLocal").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Unit>>()!!(address(cal), nonExistingTimeOpt, duplicatedTimeOpt, address(rawOffset), address(dstOffset), address(status))

fun ucal_getTimeZoneOffsetFromLocal(cal: CValuesRef<*>?, nonExistingTimeOpt: Int, duplicatedTimeOpt: Int, rawOffset: CValuesRef<*>?, dstOffset: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ucal_getTimeZoneOffsetFromLocal(cal?.getPointer(this), nonExistingTimeOpt, duplicatedTimeOpt, rawOffset?.getPointer(this), dstOffset?.getPointer(this), status?.getPointer(this)) }

fun ucol_open(loc: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 794, "icuin.dll", "ucol_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(loc), address(status)).toCPointer<COpaque>()

fun ucol_open(loc: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_open(loc?.getPointer(this), status?.getPointer(this)) }

fun ucol_openRules(rules: CPointer<*>?, rulesLength: Int, normalizationMode: Int, strength: Int, parseError: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 795, "icuin.dll", "ucol_openRules").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Long>>()!!(address(rules), rulesLength, normalizationMode, strength, address(parseError), address(status)).toCPointer<COpaque>()

fun ucol_openRules(rules: CValuesRef<*>?, rulesLength: Int, normalizationMode: Int, strength: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_openRules(rules?.getPointer(this), rulesLength, normalizationMode, strength, parseError?.getPointer(this), status?.getPointer(this)) }

fun ucol_getContractionsAndExpansions(coll: CPointer<*>?, contractions: CPointer<*>?, expansions: CPointer<*>?, addPrefixes: Byte, status: CPointer<*>?): Unit = proc(procs, 796, "icuin.dll", "ucol_getContractionsAndExpansions").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Unit>>()!!(address(coll), address(contractions), address(expansions), addPrefixes.toInt(), address(status))

fun ucol_getContractionsAndExpansions(coll: CValuesRef<*>?, contractions: CValuesRef<*>?, expansions: CValuesRef<*>?, addPrefixes: Byte, status: CValuesRef<*>?): Unit = memScoped { ucol_getContractionsAndExpansions(coll?.getPointer(this), contractions?.getPointer(this), expansions?.getPointer(this), addPrefixes, status?.getPointer(this)) }

fun ucol_close(coll: CPointer<*>?): Unit = proc(procs, 797, "icuin.dll", "ucol_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(coll))

fun ucol_close(coll: CValuesRef<*>?): Unit = memScoped { ucol_close(coll?.getPointer(this)) }

fun ucol_strcoll(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, target: CPointer<*>?, targetLength: Int): Int = proc(procs, 798, "icuin.dll", "ucol_strcoll").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(coll), address(source), sourceLength, address(target), targetLength)

fun ucol_strcoll(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, target: CValuesRef<*>?, targetLength: Int): Int = memScoped { ucol_strcoll(coll?.getPointer(this), source?.getPointer(this), sourceLength, target?.getPointer(this), targetLength) }

fun ucol_strcollUTF8(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, target: CPointer<*>?, targetLength: Int, status: CPointer<*>?): Int = proc(procs, 799, "icuin.dll", "ucol_strcollUTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(coll), address(source), sourceLength, address(target), targetLength, address(status))

fun ucol_strcollUTF8(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, target: CValuesRef<*>?, targetLength: Int, status: CValuesRef<*>?): Int = memScoped { ucol_strcollUTF8(coll?.getPointer(this), source?.getPointer(this), sourceLength, target?.getPointer(this), targetLength, status?.getPointer(this)) }

fun ucol_greater(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, target: CPointer<*>?, targetLength: Int): Byte = proc(procs, 800, "icuin.dll", "ucol_greater").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(coll), address(source), sourceLength, address(target), targetLength).toByte()

fun ucol_greater(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, target: CValuesRef<*>?, targetLength: Int): Byte = memScoped { ucol_greater(coll?.getPointer(this), source?.getPointer(this), sourceLength, target?.getPointer(this), targetLength) }

fun ucol_greaterOrEqual(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, target: CPointer<*>?, targetLength: Int): Byte = proc(procs, 801, "icuin.dll", "ucol_greaterOrEqual").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(coll), address(source), sourceLength, address(target), targetLength).toByte()

fun ucol_greaterOrEqual(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, target: CValuesRef<*>?, targetLength: Int): Byte = memScoped { ucol_greaterOrEqual(coll?.getPointer(this), source?.getPointer(this), sourceLength, target?.getPointer(this), targetLength) }

fun ucol_equal(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, target: CPointer<*>?, targetLength: Int): Byte = proc(procs, 802, "icuin.dll", "ucol_equal").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(coll), address(source), sourceLength, address(target), targetLength).toByte()

fun ucol_equal(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, target: CValuesRef<*>?, targetLength: Int): Byte = memScoped { ucol_equal(coll?.getPointer(this), source?.getPointer(this), sourceLength, target?.getPointer(this), targetLength) }

fun ucol_strcollIter(coll: CPointer<*>?, sIter: CPointer<*>?, tIter: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 803, "icuin.dll", "ucol_strcollIter").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(coll), address(sIter), address(tIter), address(status))

fun ucol_strcollIter(coll: CValuesRef<*>?, sIter: CValuesRef<*>?, tIter: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucol_strcollIter(coll?.getPointer(this), sIter?.getPointer(this), tIter?.getPointer(this), status?.getPointer(this)) }

fun ucol_getStrength(coll: CPointer<*>?): Int = proc(procs, 804, "icuin.dll", "ucol_getStrength").toCPointer<CFunction<(Long) -> Int>>()!!(address(coll))

fun ucol_getStrength(coll: CValuesRef<*>?): Int = memScoped { ucol_getStrength(coll?.getPointer(this)) }

fun ucol_setStrength(coll: CPointer<*>?, strength: Int): Unit = proc(procs, 805, "icuin.dll", "ucol_setStrength").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(coll), strength)

fun ucol_setStrength(coll: CValuesRef<*>?, strength: Int): Unit = memScoped { ucol_setStrength(coll?.getPointer(this), strength) }

fun ucol_getReorderCodes(coll: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 806, "icuin.dll", "ucol_getReorderCodes").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(coll), address(dest), destCapacity, address(pErrorCode))

fun ucol_getReorderCodes(coll: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucol_getReorderCodes(coll?.getPointer(this), dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun ucol_setReorderCodes(coll: CPointer<*>?, reorderCodes: CPointer<*>?, reorderCodesLength: Int, pErrorCode: CPointer<*>?): Unit = proc(procs, 807, "icuin.dll", "ucol_setReorderCodes").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(coll), address(reorderCodes), reorderCodesLength, address(pErrorCode))

fun ucol_setReorderCodes(coll: CValuesRef<*>?, reorderCodes: CValuesRef<*>?, reorderCodesLength: Int, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucol_setReorderCodes(coll?.getPointer(this), reorderCodes?.getPointer(this), reorderCodesLength, pErrorCode?.getPointer(this)) }

fun ucol_getEquivalentReorderCodes(reorderCode: Int, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 808, "icuin.dll", "ucol_getEquivalentReorderCodes").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(reorderCode, address(dest), destCapacity, address(pErrorCode))

fun ucol_getEquivalentReorderCodes(reorderCode: Int, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { ucol_getEquivalentReorderCodes(reorderCode, dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun ucol_getDisplayName(objLoc: CPointer<*>?, dispLoc: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 809, "icuin.dll", "ucol_getDisplayName").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(objLoc), address(dispLoc), address(result), resultLength, address(status))

fun ucol_getDisplayName(objLoc: CValuesRef<*>?, dispLoc: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { ucol_getDisplayName(objLoc?.getPointer(this), dispLoc?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun ucol_getAvailable(localeIndex: Int): COpaquePointer? = proc(procs, 810, "icuin.dll", "ucol_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(localeIndex).toCPointer<COpaque>()

fun ucol_countAvailable(): Int = proc(procs, 811, "icuin.dll", "ucol_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun ucol_openAvailableLocales(status: CPointer<*>?): COpaquePointer? = proc(procs, 812, "icuin.dll", "ucol_openAvailableLocales").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ucol_openAvailableLocales(status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_openAvailableLocales(status?.getPointer(this)) }

fun ucol_getKeywords(status: CPointer<*>?): COpaquePointer? = proc(procs, 813, "icuin.dll", "ucol_getKeywords").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ucol_getKeywords(status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getKeywords(status?.getPointer(this)) }

fun ucol_getKeywordValues(keyword: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 814, "icuin.dll", "ucol_getKeywordValues").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(keyword), address(status)).toCPointer<COpaque>()

fun ucol_getKeywordValues(keyword: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getKeywordValues(keyword?.getPointer(this), status?.getPointer(this)) }

fun ucol_getKeywordValuesForLocale(key: CPointer<*>?, locale: CPointer<*>?, commonlyUsed: Byte, status: CPointer<*>?): COpaquePointer? = proc(procs, 815, "icuin.dll", "ucol_getKeywordValuesForLocale").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(key), address(locale), commonlyUsed.toInt(), address(status)).toCPointer<COpaque>()

fun ucol_getKeywordValuesForLocale(key: CValuesRef<*>?, locale: CValuesRef<*>?, commonlyUsed: Byte, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getKeywordValuesForLocale(key?.getPointer(this), locale?.getPointer(this), commonlyUsed, status?.getPointer(this)) }

fun ucol_getFunctionalEquivalent(result: CPointer<*>?, resultCapacity: Int, keyword: CPointer<*>?, locale: CPointer<*>?, isAvailable: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 816, "icuin.dll", "ucol_getFunctionalEquivalent").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(result), resultCapacity, address(keyword), address(locale), address(isAvailable), address(status))

fun ucol_getFunctionalEquivalent(result: CValuesRef<*>?, resultCapacity: Int, keyword: CValuesRef<*>?, locale: CValuesRef<*>?, isAvailable: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucol_getFunctionalEquivalent(result?.getPointer(this), resultCapacity, keyword?.getPointer(this), locale?.getPointer(this), isAvailable?.getPointer(this), status?.getPointer(this)) }

fun ucol_getRules(coll: CPointer<*>?, length: CPointer<*>?): COpaquePointer? = proc(procs, 817, "icuin.dll", "ucol_getRules").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(coll), address(length)).toCPointer<COpaque>()

fun ucol_getRules(coll: CValuesRef<*>?, length: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getRules(coll?.getPointer(this), length?.getPointer(this)) }

fun ucol_getSortKey(coll: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, result: CPointer<*>?, resultLength: Int): Int = proc(procs, 818, "icuin.dll", "ucol_getSortKey").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(coll), address(source), sourceLength, address(result), resultLength)

fun ucol_getSortKey(coll: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, result: CValuesRef<*>?, resultLength: Int): Int = memScoped { ucol_getSortKey(coll?.getPointer(this), source?.getPointer(this), sourceLength, result?.getPointer(this), resultLength) }

fun ucol_nextSortKeyPart(coll: CPointer<*>?, iter: CPointer<*>?, state: CPointer<*>?, dest: CPointer<*>?, count: Int, status: CPointer<*>?): Int = proc(procs, 819, "icuin.dll", "ucol_nextSortKeyPart").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(coll), address(iter), address(state), address(dest), count, address(status))

fun ucol_nextSortKeyPart(coll: CValuesRef<*>?, iter: CValuesRef<*>?, state: CValuesRef<*>?, dest: CValuesRef<*>?, count: Int, status: CValuesRef<*>?): Int = memScoped { ucol_nextSortKeyPart(coll?.getPointer(this), iter?.getPointer(this), state?.getPointer(this), dest?.getPointer(this), count, status?.getPointer(this)) }

fun ucol_getBound(source: CPointer<*>?, sourceLength: Int, boundType: Int, noOfLevels: UInt, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 820, "icuin.dll", "ucol_getBound").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(source), sourceLength, boundType, noOfLevels.toInt(), address(result), resultLength, address(status))

fun ucol_getBound(source: CValuesRef<*>?, sourceLength: Int, boundType: Int, noOfLevels: UInt, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { ucol_getBound(source?.getPointer(this), sourceLength, boundType, noOfLevels, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun ucol_getVersion(coll: CPointer<*>?, info: CPointer<*>?): Unit = proc(procs, 821, "icuin.dll", "ucol_getVersion").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(coll), address(info))

fun ucol_getVersion(coll: CValuesRef<*>?, info: CValuesRef<*>?): Unit = memScoped { ucol_getVersion(coll?.getPointer(this), info?.getPointer(this)) }

fun ucol_getUCAVersion(coll: CPointer<*>?, info: CPointer<*>?): Unit = proc(procs, 822, "icuin.dll", "ucol_getUCAVersion").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(coll), address(info))

fun ucol_getUCAVersion(coll: CValuesRef<*>?, info: CValuesRef<*>?): Unit = memScoped { ucol_getUCAVersion(coll?.getPointer(this), info?.getPointer(this)) }

fun ucol_mergeSortkeys(src1: CPointer<*>?, src1Length: Int, src2: CPointer<*>?, src2Length: Int, dest: CPointer<*>?, destCapacity: Int): Int = proc(procs, 823, "icuin.dll", "ucol_mergeSortkeys").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(src1), src1Length, address(src2), src2Length, address(dest), destCapacity)

fun ucol_mergeSortkeys(src1: CValuesRef<*>?, src1Length: Int, src2: CValuesRef<*>?, src2Length: Int, dest: CValuesRef<*>?, destCapacity: Int): Int = memScoped { ucol_mergeSortkeys(src1?.getPointer(this), src1Length, src2?.getPointer(this), src2Length, dest?.getPointer(this), destCapacity) }

fun ucol_setAttribute(coll: CPointer<*>?, attr: Int, value0: Int, status: CPointer<*>?): Unit = proc(procs, 824, "icuin.dll", "ucol_setAttribute").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(coll), attr, value0, address(status))

fun ucol_setAttribute(coll: CValuesRef<*>?, attr: Int, value0: Int, status: CValuesRef<*>?): Unit = memScoped { ucol_setAttribute(coll?.getPointer(this), attr, value0, status?.getPointer(this)) }

fun ucol_getAttribute(coll: CPointer<*>?, attr: Int, status: CPointer<*>?): Int = proc(procs, 825, "icuin.dll", "ucol_getAttribute").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(coll), attr, address(status))

fun ucol_getAttribute(coll: CValuesRef<*>?, attr: Int, status: CValuesRef<*>?): Int = memScoped { ucol_getAttribute(coll?.getPointer(this), attr, status?.getPointer(this)) }

fun ucol_setMaxVariable(coll: CPointer<*>?, group: Int, pErrorCode: CPointer<*>?): Unit = proc(procs, 826, "icuin.dll", "ucol_setMaxVariable").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(coll), group, address(pErrorCode))

fun ucol_setMaxVariable(coll: CValuesRef<*>?, group: Int, pErrorCode: CValuesRef<*>?): Unit = memScoped { ucol_setMaxVariable(coll?.getPointer(this), group, pErrorCode?.getPointer(this)) }

fun ucol_getMaxVariable(coll: CPointer<*>?): Int = proc(procs, 827, "icuin.dll", "ucol_getMaxVariable").toCPointer<CFunction<(Long) -> Int>>()!!(address(coll))

fun ucol_getMaxVariable(coll: CValuesRef<*>?): Int = memScoped { ucol_getMaxVariable(coll?.getPointer(this)) }

fun ucol_getVariableTop(coll: CPointer<*>?, status: CPointer<*>?): UInt = proc(procs, 828, "icuin.dll", "ucol_getVariableTop").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(coll), address(status)).toUInt()

fun ucol_getVariableTop(coll: CValuesRef<*>?, status: CValuesRef<*>?): UInt = memScoped { ucol_getVariableTop(coll?.getPointer(this), status?.getPointer(this)) }

fun ucol_safeClone(coll: CPointer<*>?, stackBuffer: CPointer<*>?, pBufferSize: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 829, "icuin.dll", "ucol_safeClone").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(coll), address(stackBuffer), address(pBufferSize), address(status)).toCPointer<COpaque>()

fun ucol_safeClone(coll: CValuesRef<*>?, stackBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_safeClone(coll?.getPointer(this), stackBuffer?.getPointer(this), pBufferSize?.getPointer(this), status?.getPointer(this)) }

fun ucol_clone(coll: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 830, "icu.dll", "ucol_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(coll), address(status)).toCPointer<COpaque>()

fun ucol_clone(coll: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_clone(coll?.getPointer(this), status?.getPointer(this)) }

fun ucol_getRulesEx(coll: CPointer<*>?, delta: Int, buffer: CPointer<*>?, bufferLen: Int): Int = proc(procs, 831, "icuin.dll", "ucol_getRulesEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(coll), delta, address(buffer), bufferLen)

fun ucol_getRulesEx(coll: CValuesRef<*>?, delta: Int, buffer: CValuesRef<*>?, bufferLen: Int): Int = memScoped { ucol_getRulesEx(coll?.getPointer(this), delta, buffer?.getPointer(this), bufferLen) }

fun ucol_getLocaleByType(coll: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 832, "icuin.dll", "ucol_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(coll), type, address(status)).toCPointer<COpaque>()

fun ucol_getLocaleByType(coll: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getLocaleByType(coll?.getPointer(this), type, status?.getPointer(this)) }

fun ucol_getTailoredSet(coll: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 833, "icuin.dll", "ucol_getTailoredSet").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(coll), address(status)).toCPointer<COpaque>()

fun ucol_getTailoredSet(coll: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_getTailoredSet(coll?.getPointer(this), status?.getPointer(this)) }

fun ucol_cloneBinary(coll: CPointer<*>?, buffer: CPointer<*>?, capacity: Int, status: CPointer<*>?): Int = proc(procs, 834, "icuin.dll", "ucol_cloneBinary").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(coll), address(buffer), capacity, address(status))

fun ucol_cloneBinary(coll: CValuesRef<*>?, buffer: CValuesRef<*>?, capacity: Int, status: CValuesRef<*>?): Int = memScoped { ucol_cloneBinary(coll?.getPointer(this), buffer?.getPointer(this), capacity, status?.getPointer(this)) }

fun ucol_openBinary(bin: CPointer<*>?, length: Int, base: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 835, "icuin.dll", "ucol_openBinary").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(bin), length, address(base), address(status)).toCPointer<COpaque>()

fun ucol_openBinary(bin: CValuesRef<*>?, length: Int, base: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_openBinary(bin?.getPointer(this), length, base?.getPointer(this), status?.getPointer(this)) }

fun ucol_openElements(coll: CPointer<*>?, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 836, "icuin.dll", "ucol_openElements").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(coll), address(text), textLength, address(status)).toCPointer<COpaque>()

fun ucol_openElements(coll: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucol_openElements(coll?.getPointer(this), text?.getPointer(this), textLength, status?.getPointer(this)) }

fun ucol_keyHashCode(key: CPointer<*>?, length: Int): Int = proc(procs, 837, "icuin.dll", "ucol_keyHashCode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(key), length)

fun ucol_keyHashCode(key: CValuesRef<*>?, length: Int): Int = memScoped { ucol_keyHashCode(key?.getPointer(this), length) }

fun ucol_closeElements(elems: CPointer<*>?): Unit = proc(procs, 838, "icuin.dll", "ucol_closeElements").toCPointer<CFunction<(Long) -> Unit>>()!!(address(elems))

fun ucol_closeElements(elems: CValuesRef<*>?): Unit = memScoped { ucol_closeElements(elems?.getPointer(this)) }

fun ucol_reset(elems: CPointer<*>?): Unit = proc(procs, 839, "icuin.dll", "ucol_reset").toCPointer<CFunction<(Long) -> Unit>>()!!(address(elems))

fun ucol_reset(elems: CValuesRef<*>?): Unit = memScoped { ucol_reset(elems?.getPointer(this)) }

fun ucol_next(elems: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 840, "icuin.dll", "ucol_next").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(elems), address(status))

fun ucol_next(elems: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucol_next(elems?.getPointer(this), status?.getPointer(this)) }

fun ucol_previous(elems: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 841, "icuin.dll", "ucol_previous").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(elems), address(status))

fun ucol_previous(elems: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucol_previous(elems?.getPointer(this), status?.getPointer(this)) }

fun ucol_getMaxExpansion(elems: CPointer<*>?, order: Int): Int = proc(procs, 842, "icuin.dll", "ucol_getMaxExpansion").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(elems), order)

fun ucol_getMaxExpansion(elems: CValuesRef<*>?, order: Int): Int = memScoped { ucol_getMaxExpansion(elems?.getPointer(this), order) }

fun ucol_setText(elems: CPointer<*>?, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): Unit = proc(procs, 843, "icuin.dll", "ucol_setText").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(elems), address(text), textLength, address(status))

fun ucol_setText(elems: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): Unit = memScoped { ucol_setText(elems?.getPointer(this), text?.getPointer(this), textLength, status?.getPointer(this)) }

fun ucol_getOffset(elems: CPointer<*>?): Int = proc(procs, 844, "icuin.dll", "ucol_getOffset").toCPointer<CFunction<(Long) -> Int>>()!!(address(elems))

fun ucol_getOffset(elems: CValuesRef<*>?): Int = memScoped { ucol_getOffset(elems?.getPointer(this)) }

fun ucol_setOffset(elems: CPointer<*>?, offset: Int, status: CPointer<*>?): Unit = proc(procs, 845, "icuin.dll", "ucol_setOffset").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(elems), offset, address(status))

fun ucol_setOffset(elems: CValuesRef<*>?, offset: Int, status: CValuesRef<*>?): Unit = memScoped { ucol_setOffset(elems?.getPointer(this), offset, status?.getPointer(this)) }

fun ucol_primaryOrder(order: Int): Int = proc(procs, 846, "icuin.dll", "ucol_primaryOrder").toCPointer<CFunction<(Int) -> Int>>()!!(order)

fun ucol_secondaryOrder(order: Int): Int = proc(procs, 847, "icuin.dll", "ucol_secondaryOrder").toCPointer<CFunction<(Int) -> Int>>()!!(order)

fun ucol_tertiaryOrder(order: Int): Int = proc(procs, 848, "icuin.dll", "ucol_tertiaryOrder").toCPointer<CFunction<(Int) -> Int>>()!!(order)

fun ucsdet_open(status: CPointer<*>?): COpaquePointer? = proc(procs, 849, "icuin.dll", "ucsdet_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ucsdet_open(status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_open(status?.getPointer(this)) }

fun ucsdet_close(ucsd: CPointer<*>?): Unit = proc(procs, 850, "icuin.dll", "ucsdet_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ucsd))

fun ucsdet_close(ucsd: CValuesRef<*>?): Unit = memScoped { ucsdet_close(ucsd?.getPointer(this)) }

fun ucsdet_setText(ucsd: CPointer<*>?, textIn: CPointer<*>?, len: Int, status: CPointer<*>?): Unit = proc(procs, 851, "icuin.dll", "ucsdet_setText").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(ucsd), address(textIn), len, address(status))

fun ucsdet_setText(ucsd: CValuesRef<*>?, textIn: CValuesRef<*>?, len: Int, status: CValuesRef<*>?): Unit = memScoped { ucsdet_setText(ucsd?.getPointer(this), textIn?.getPointer(this), len, status?.getPointer(this)) }

fun ucsdet_setDeclaredEncoding(ucsd: CPointer<*>?, encoding: CPointer<*>?, length: Int, status: CPointer<*>?): Unit = proc(procs, 852, "icuin.dll", "ucsdet_setDeclaredEncoding").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(ucsd), address(encoding), length, address(status))

fun ucsdet_setDeclaredEncoding(ucsd: CValuesRef<*>?, encoding: CValuesRef<*>?, length: Int, status: CValuesRef<*>?): Unit = memScoped { ucsdet_setDeclaredEncoding(ucsd?.getPointer(this), encoding?.getPointer(this), length, status?.getPointer(this)) }

fun ucsdet_detect(ucsd: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 853, "icuin.dll", "ucsdet_detect").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ucsd), address(status)).toCPointer<COpaque>()

fun ucsdet_detect(ucsd: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_detect(ucsd?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_detectAll(ucsd: CPointer<*>?, matchesFound: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 854, "icuin.dll", "ucsdet_detectAll").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ucsd), address(matchesFound), address(status)).toCPointer<COpaque>()

fun ucsdet_detectAll(ucsd: CValuesRef<*>?, matchesFound: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_detectAll(ucsd?.getPointer(this), matchesFound?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_getName(ucsm: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 855, "icuin.dll", "ucsdet_getName").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ucsm), address(status)).toCPointer<COpaque>()

fun ucsdet_getName(ucsm: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_getName(ucsm?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_getConfidence(ucsm: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 856, "icuin.dll", "ucsdet_getConfidence").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ucsm), address(status))

fun ucsdet_getConfidence(ucsm: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ucsdet_getConfidence(ucsm?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_getLanguage(ucsm: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 857, "icuin.dll", "ucsdet_getLanguage").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ucsm), address(status)).toCPointer<COpaque>()

fun ucsdet_getLanguage(ucsm: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_getLanguage(ucsm?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_getUChars(ucsm: CPointer<*>?, buf: CPointer<*>?, cap: Int, status: CPointer<*>?): Int = proc(procs, 858, "icuin.dll", "ucsdet_getUChars").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ucsm), address(buf), cap, address(status))

fun ucsdet_getUChars(ucsm: CValuesRef<*>?, buf: CValuesRef<*>?, cap: Int, status: CValuesRef<*>?): Int = memScoped { ucsdet_getUChars(ucsm?.getPointer(this), buf?.getPointer(this), cap, status?.getPointer(this)) }

fun ucsdet_getAllDetectableCharsets(ucsd: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 859, "icuin.dll", "ucsdet_getAllDetectableCharsets").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ucsd), address(status)).toCPointer<COpaque>()

fun ucsdet_getAllDetectableCharsets(ucsd: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ucsdet_getAllDetectableCharsets(ucsd?.getPointer(this), status?.getPointer(this)) }

fun ucsdet_isInputFilterEnabled(ucsd: CPointer<*>?): Byte = proc(procs, 860, "icuin.dll", "ucsdet_isInputFilterEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(ucsd)).toByte()

fun ucsdet_isInputFilterEnabled(ucsd: CValuesRef<*>?): Byte = memScoped { ucsdet_isInputFilterEnabled(ucsd?.getPointer(this)) }

fun ucsdet_enableInputFilter(ucsd: CPointer<*>?, filter: Byte): Byte = proc(procs, 861, "icuin.dll", "ucsdet_enableInputFilter").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ucsd), filter.toInt()).toByte()

fun ucsdet_enableInputFilter(ucsd: CValuesRef<*>?, filter: Byte): Byte = memScoped { ucsdet_enableInputFilter(ucsd?.getPointer(this), filter) }

fun ufieldpositer_open(status: CPointer<*>?): COpaquePointer? = proc(procs, 862, "icuin.dll", "ufieldpositer_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ufieldpositer_open(status: CValuesRef<*>?): COpaquePointer? = memScoped { ufieldpositer_open(status?.getPointer(this)) }

fun ufieldpositer_close(fpositer: CPointer<*>?): Unit = proc(procs, 863, "icuin.dll", "ufieldpositer_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(fpositer))

fun ufieldpositer_close(fpositer: CValuesRef<*>?): Unit = memScoped { ufieldpositer_close(fpositer?.getPointer(this)) }

fun ufieldpositer_next(fpositer: CPointer<*>?, beginIndex: CPointer<*>?, endIndex: CPointer<*>?): Int = proc(procs, 864, "icuin.dll", "ufieldpositer_next").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(fpositer), address(beginIndex), address(endIndex))

fun ufieldpositer_next(fpositer: CValuesRef<*>?, beginIndex: CValuesRef<*>?, endIndex: CValuesRef<*>?): Int = memScoped { ufieldpositer_next(fpositer?.getPointer(this), beginIndex?.getPointer(this), endIndex?.getPointer(this)) }

fun ufmt_open(status: CPointer<*>?): COpaquePointer? = proc(procs, 865, "icuin.dll", "ufmt_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun ufmt_open(status: CValuesRef<*>?): COpaquePointer? = memScoped { ufmt_open(status?.getPointer(this)) }

fun ufmt_close(fmt: CPointer<*>?): Unit = proc(procs, 866, "icuin.dll", "ufmt_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(fmt))

fun ufmt_close(fmt: CValuesRef<*>?): Unit = memScoped { ufmt_close(fmt?.getPointer(this)) }

fun ufmt_getType(fmt: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 867, "icuin.dll", "ufmt_getType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fmt), address(status))

fun ufmt_getType(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ufmt_getType(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_isNumeric(fmt: CPointer<*>?): Byte = proc(procs, 868, "icuin.dll", "ufmt_isNumeric").toCPointer<CFunction<(Long) -> Int>>()!!(address(fmt)).toByte()

fun ufmt_isNumeric(fmt: CValuesRef<*>?): Byte = memScoped { ufmt_isNumeric(fmt?.getPointer(this)) }

fun ufmt_getDate(fmt: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 869, "icuin.dll", "ufmt_getDate").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(fmt), address(status))

fun ufmt_getDate(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { ufmt_getDate(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getDouble(fmt: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 870, "icuin.dll", "ufmt_getDouble").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(fmt), address(status))

fun ufmt_getDouble(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { ufmt_getDouble(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getLong(fmt: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 871, "icuin.dll", "ufmt_getLong").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fmt), address(status))

fun ufmt_getLong(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ufmt_getLong(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getInt64(fmt: CPointer<*>?, status: CPointer<*>?): Long = proc(procs, 872, "icuin.dll", "ufmt_getInt64").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(fmt), address(status))

fun ufmt_getInt64(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Long = memScoped { ufmt_getInt64(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getObject(fmt: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 873, "icuin.dll", "ufmt_getObject").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(fmt), address(status)).toCPointer<COpaque>()

fun ufmt_getObject(fmt: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ufmt_getObject(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getUChars(fmt: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 874, "icuin.dll", "ufmt_getUChars").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(fmt), address(len), address(status)).toCPointer<COpaque>()

fun ufmt_getUChars(fmt: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ufmt_getUChars(fmt?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getArrayLength(fmt: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 875, "icuin.dll", "ufmt_getArrayLength").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fmt), address(status))

fun ufmt_getArrayLength(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ufmt_getArrayLength(fmt?.getPointer(this), status?.getPointer(this)) }

fun ufmt_getArrayItemByIndex(fmt: CPointer<*>?, n: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 876, "icuin.dll", "ufmt_getArrayItemByIndex").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(fmt), n, address(status)).toCPointer<COpaque>()

fun ufmt_getArrayItemByIndex(fmt: CValuesRef<*>?, n: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ufmt_getArrayItemByIndex(fmt?.getPointer(this), n, status?.getPointer(this)) }

fun ufmt_getDecNumChars(fmt: CPointer<*>?, len: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 877, "icuin.dll", "ufmt_getDecNumChars").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(fmt), address(len), address(status)).toCPointer<COpaque>()

fun ufmt_getDecNumChars(fmt: CValuesRef<*>?, len: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ufmt_getDecNumChars(fmt?.getPointer(this), len?.getPointer(this), status?.getPointer(this)) }

fun ucfpos_open(ec: CPointer<*>?): COpaquePointer? = proc(procs, 878, "icu.dll", "ucfpos_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun ucfpos_open(ec: CValuesRef<*>?): COpaquePointer? = memScoped { ucfpos_open(ec?.getPointer(this)) }

fun ucfpos_reset(ucfpos: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 879, "icu.dll", "ucfpos_reset").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ucfpos), address(ec))

fun ucfpos_reset(ucfpos: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_reset(ucfpos?.getPointer(this), ec?.getPointer(this)) }

fun ucfpos_close(ucfpos: CPointer<*>?): Unit = proc(procs, 880, "icu.dll", "ucfpos_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ucfpos))

fun ucfpos_close(ucfpos: CValuesRef<*>?): Unit = memScoped { ucfpos_close(ucfpos?.getPointer(this)) }

fun ucfpos_constrainCategory(ucfpos: CPointer<*>?, category: Int, ec: CPointer<*>?): Unit = proc(procs, 881, "icu.dll", "ucfpos_constrainCategory").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(ucfpos), category, address(ec))

fun ucfpos_constrainCategory(ucfpos: CValuesRef<*>?, category: Int, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_constrainCategory(ucfpos?.getPointer(this), category, ec?.getPointer(this)) }

fun ucfpos_constrainField(ucfpos: CPointer<*>?, category: Int, field: Int, ec: CPointer<*>?): Unit = proc(procs, 882, "icu.dll", "ucfpos_constrainField").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(ucfpos), category, field, address(ec))

fun ucfpos_constrainField(ucfpos: CValuesRef<*>?, category: Int, field: Int, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_constrainField(ucfpos?.getPointer(this), category, field, ec?.getPointer(this)) }

fun ucfpos_getCategory(ucfpos: CPointer<*>?, ec: CPointer<*>?): Int = proc(procs, 883, "icu.dll", "ucfpos_getCategory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ucfpos), address(ec))

fun ucfpos_getCategory(ucfpos: CValuesRef<*>?, ec: CValuesRef<*>?): Int = memScoped { ucfpos_getCategory(ucfpos?.getPointer(this), ec?.getPointer(this)) }

fun ucfpos_getField(ucfpos: CPointer<*>?, ec: CPointer<*>?): Int = proc(procs, 884, "icu.dll", "ucfpos_getField").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ucfpos), address(ec))

fun ucfpos_getField(ucfpos: CValuesRef<*>?, ec: CValuesRef<*>?): Int = memScoped { ucfpos_getField(ucfpos?.getPointer(this), ec?.getPointer(this)) }

fun ucfpos_getIndexes(ucfpos: CPointer<*>?, pStart: CPointer<*>?, pLimit: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 885, "icu.dll", "ucfpos_getIndexes").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(ucfpos), address(pStart), address(pLimit), address(ec))

fun ucfpos_getIndexes(ucfpos: CValuesRef<*>?, pStart: CValuesRef<*>?, pLimit: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_getIndexes(ucfpos?.getPointer(this), pStart?.getPointer(this), pLimit?.getPointer(this), ec?.getPointer(this)) }

fun ucfpos_getInt64IterationContext(ucfpos: CPointer<*>?, ec: CPointer<*>?): Long = proc(procs, 886, "icu.dll", "ucfpos_getInt64IterationContext").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ucfpos), address(ec))

fun ucfpos_getInt64IterationContext(ucfpos: CValuesRef<*>?, ec: CValuesRef<*>?): Long = memScoped { ucfpos_getInt64IterationContext(ucfpos?.getPointer(this), ec?.getPointer(this)) }

fun ucfpos_setInt64IterationContext(ucfpos: CPointer<*>?, context: Long, ec: CPointer<*>?): Unit = proc(procs, 887, "icu.dll", "ucfpos_setInt64IterationContext").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(ucfpos), context, address(ec))

fun ucfpos_setInt64IterationContext(ucfpos: CValuesRef<*>?, context: Long, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_setInt64IterationContext(ucfpos?.getPointer(this), context, ec?.getPointer(this)) }

fun ucfpos_matchesField(ucfpos: CPointer<*>?, category: Int, field: Int, ec: CPointer<*>?): Byte = proc(procs, 888, "icu.dll", "ucfpos_matchesField").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ucfpos), category, field, address(ec)).toByte()

fun ucfpos_matchesField(ucfpos: CValuesRef<*>?, category: Int, field: Int, ec: CValuesRef<*>?): Byte = memScoped { ucfpos_matchesField(ucfpos?.getPointer(this), category, field, ec?.getPointer(this)) }

fun ucfpos_setState(ucfpos: CPointer<*>?, category: Int, field: Int, start: Int, limit: Int, ec: CPointer<*>?): Unit = proc(procs, 889, "icu.dll", "ucfpos_setState").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Unit>>()!!(address(ucfpos), category, field, start, limit, address(ec))

fun ucfpos_setState(ucfpos: CValuesRef<*>?, category: Int, field: Int, start: Int, limit: Int, ec: CValuesRef<*>?): Unit = memScoped { ucfpos_setState(ucfpos?.getPointer(this), category, field, start, limit, ec?.getPointer(this)) }

fun ufmtval_getString(ufmtval: CPointer<*>?, pLength: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 890, "icu.dll", "ufmtval_getString").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(ufmtval), address(pLength), address(ec)).toCPointer<COpaque>()

fun ufmtval_getString(ufmtval: CValuesRef<*>?, pLength: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ufmtval_getString(ufmtval?.getPointer(this), pLength?.getPointer(this), ec?.getPointer(this)) }

fun ufmtval_nextPosition(ufmtval: CPointer<*>?, ucfpos: CPointer<*>?, ec: CPointer<*>?): Byte = proc(procs, 891, "icu.dll", "ufmtval_nextPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ufmtval), address(ucfpos), address(ec)).toByte()

fun ufmtval_nextPosition(ufmtval: CValuesRef<*>?, ucfpos: CValuesRef<*>?, ec: CValuesRef<*>?): Byte = memScoped { ufmtval_nextPosition(ufmtval?.getPointer(this), ucfpos?.getPointer(this), ec?.getPointer(this)) }

fun udtitvfmt_open(locale: CPointer<*>?, skeleton: CPointer<*>?, skeletonLength: Int, tzID: CPointer<*>?, tzIDLength: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 892, "icuin.dll", "udtitvfmt_open").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Long>>()!!(address(locale), address(skeleton), skeletonLength, address(tzID), tzIDLength, address(status)).toCPointer<COpaque>()

fun udtitvfmt_open(locale: CValuesRef<*>?, skeleton: CValuesRef<*>?, skeletonLength: Int, tzID: CValuesRef<*>?, tzIDLength: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { udtitvfmt_open(locale?.getPointer(this), skeleton?.getPointer(this), skeletonLength, tzID?.getPointer(this), tzIDLength, status?.getPointer(this)) }

fun udtitvfmt_close(formatter: CPointer<*>?): Unit = proc(procs, 893, "icuin.dll", "udtitvfmt_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(formatter))

fun udtitvfmt_close(formatter: CValuesRef<*>?): Unit = memScoped { udtitvfmt_close(formatter?.getPointer(this)) }

fun udtitvfmt_openResult(ec: CPointer<*>?): COpaquePointer? = proc(procs, 894, "icu.dll", "udtitvfmt_openResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun udtitvfmt_openResult(ec: CValuesRef<*>?): COpaquePointer? = memScoped { udtitvfmt_openResult(ec?.getPointer(this)) }

fun udtitvfmt_resultAsValue(uresult: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 895, "icu.dll", "udtitvfmt_resultAsValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uresult), address(ec)).toCPointer<COpaque>()

fun udtitvfmt_resultAsValue(uresult: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { udtitvfmt_resultAsValue(uresult?.getPointer(this), ec?.getPointer(this)) }

fun udtitvfmt_closeResult(uresult: CPointer<*>?): Unit = proc(procs, 896, "icu.dll", "udtitvfmt_closeResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uresult))

fun udtitvfmt_closeResult(uresult: CValuesRef<*>?): Unit = memScoped { udtitvfmt_closeResult(uresult?.getPointer(this)) }

fun udtitvfmt_format(formatter: CPointer<*>?, fromDate: Double, toDate: Double, result: CPointer<*>?, resultCapacity: Int, position: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 897, "icuin.dll", "udtitvfmt_format").toCPointer<CFunction<(Long, Double, Double, Long, Int, Long, Long) -> Int>>()!!(address(formatter), fromDate, toDate, address(result), resultCapacity, address(position), address(status))

fun udtitvfmt_format(formatter: CValuesRef<*>?, fromDate: Double, toDate: Double, result: CValuesRef<*>?, resultCapacity: Int, position: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { udtitvfmt_format(formatter?.getPointer(this), fromDate, toDate, result?.getPointer(this), resultCapacity, position?.getPointer(this), status?.getPointer(this)) }

fun udtitvfmt_formatToResult(formatter: CPointer<*>?, fromDate: Double, toDate: Double, result: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 898, "icu.dll", "udtitvfmt_formatToResult").toCPointer<CFunction<(Long, Double, Double, Long, Long) -> Unit>>()!!(address(formatter), fromDate, toDate, address(result), address(status))

fun udtitvfmt_formatToResult(formatter: CValuesRef<*>?, fromDate: Double, toDate: Double, result: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { udtitvfmt_formatToResult(formatter?.getPointer(this), fromDate, toDate, result?.getPointer(this), status?.getPointer(this)) }

fun udtitvfmt_setContext(formatter: CPointer<*>?, value0: Int, status: CPointer<*>?): Unit = proc(procs, 899, "icu.dll", "udtitvfmt_setContext").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(formatter), value0, address(status))

fun udtitvfmt_setContext(formatter: CValuesRef<*>?, value0: Int, status: CValuesRef<*>?): Unit = memScoped { udtitvfmt_setContext(formatter?.getPointer(this), value0, status?.getPointer(this)) }

fun udtitvfmt_getContext(formatter: CPointer<*>?, type: Int, status: CPointer<*>?): Int = proc(procs, 900, "icu.dll", "udtitvfmt_getContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(formatter), type, address(status))

fun udtitvfmt_getContext(formatter: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): Int = memScoped { udtitvfmt_getContext(formatter?.getPointer(this), type, status?.getPointer(this)) }

fun ugender_getInstance(locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 901, "icuin.dll", "ugender_getInstance").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(locale), address(status)).toCPointer<COpaque>()

fun ugender_getInstance(locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ugender_getInstance(locale?.getPointer(this), status?.getPointer(this)) }

fun ugender_getListGender(genderInfo: CPointer<*>?, genders: CPointer<*>?, size: Int, status: CPointer<*>?): Int = proc(procs, 902, "icuin.dll", "ugender_getListGender").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(genderInfo), address(genders), size, address(status))

fun ugender_getListGender(genderInfo: CValuesRef<*>?, genders: CValuesRef<*>?, size: Int, status: CValuesRef<*>?): Int = memScoped { ugender_getListGender(genderInfo?.getPointer(this), genders?.getPointer(this), size, status?.getPointer(this)) }

fun ulistfmt_open(locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 903, "icuuc.dll", "ulistfmt_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(locale), address(status)).toCPointer<COpaque>()

fun ulistfmt_open(locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ulistfmt_open(locale?.getPointer(this), status?.getPointer(this)) }

fun ulistfmt_openForType(locale: CPointer<*>?, type: Int, width: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 904, "icu.dll", "ulistfmt_openForType").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(locale), type, width, address(status)).toCPointer<COpaque>()

fun ulistfmt_openForType(locale: CValuesRef<*>?, type: Int, width: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ulistfmt_openForType(locale?.getPointer(this), type, width, status?.getPointer(this)) }

fun ulistfmt_close(listfmt: CPointer<*>?): Unit = proc(procs, 905, "icuuc.dll", "ulistfmt_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(listfmt))

fun ulistfmt_close(listfmt: CValuesRef<*>?): Unit = memScoped { ulistfmt_close(listfmt?.getPointer(this)) }

fun ulistfmt_openResult(ec: CPointer<*>?): COpaquePointer? = proc(procs, 906, "icu.dll", "ulistfmt_openResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun ulistfmt_openResult(ec: CValuesRef<*>?): COpaquePointer? = memScoped { ulistfmt_openResult(ec?.getPointer(this)) }

fun ulistfmt_resultAsValue(uresult: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 907, "icu.dll", "ulistfmt_resultAsValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uresult), address(ec)).toCPointer<COpaque>()

fun ulistfmt_resultAsValue(uresult: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ulistfmt_resultAsValue(uresult?.getPointer(this), ec?.getPointer(this)) }

fun ulistfmt_closeResult(uresult: CPointer<*>?): Unit = proc(procs, 908, "icu.dll", "ulistfmt_closeResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uresult))

fun ulistfmt_closeResult(uresult: CValuesRef<*>?): Unit = memScoped { ulistfmt_closeResult(uresult?.getPointer(this)) }

fun ulistfmt_format(listfmt: CPointer<*>?, strings: CPointer<*>?, stringLengths: CPointer<*>?, stringCount: Int, result: CPointer<*>?, resultCapacity: Int, status: CPointer<*>?): Int = proc(procs, 909, "icuuc.dll", "ulistfmt_format").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(listfmt), address(strings), address(stringLengths), stringCount, address(result), resultCapacity, address(status))

fun ulistfmt_format(listfmt: CValuesRef<*>?, strings: CValuesRef<*>?, stringLengths: CValuesRef<*>?, stringCount: Int, result: CValuesRef<*>?, resultCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ulistfmt_format(listfmt?.getPointer(this), strings?.getPointer(this), stringLengths?.getPointer(this), stringCount, result?.getPointer(this), resultCapacity, status?.getPointer(this)) }

fun ulistfmt_formatStringsToResult(listfmt: CPointer<*>?, strings: CPointer<*>?, stringLengths: CPointer<*>?, stringCount: Int, uresult: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 910, "icu.dll", "ulistfmt_formatStringsToResult").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Unit>>()!!(address(listfmt), address(strings), address(stringLengths), stringCount, address(uresult), address(status))

fun ulistfmt_formatStringsToResult(listfmt: CValuesRef<*>?, strings: CValuesRef<*>?, stringLengths: CValuesRef<*>?, stringCount: Int, uresult: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ulistfmt_formatStringsToResult(listfmt?.getPointer(this), strings?.getPointer(this), stringLengths?.getPointer(this), stringCount, uresult?.getPointer(this), status?.getPointer(this)) }

fun ulocdata_open(localeID: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 911, "icuin.dll", "ulocdata_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(localeID), address(status)).toCPointer<COpaque>()

fun ulocdata_open(localeID: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { ulocdata_open(localeID?.getPointer(this), status?.getPointer(this)) }

fun ulocdata_close(uld: CPointer<*>?): Unit = proc(procs, 912, "icuin.dll", "ulocdata_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uld))

fun ulocdata_close(uld: CValuesRef<*>?): Unit = memScoped { ulocdata_close(uld?.getPointer(this)) }

fun ulocdata_setNoSubstitute(uld: CPointer<*>?, setting: Byte): Unit = proc(procs, 913, "icuin.dll", "ulocdata_setNoSubstitute").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(uld), setting.toInt())

fun ulocdata_setNoSubstitute(uld: CValuesRef<*>?, setting: Byte): Unit = memScoped { ulocdata_setNoSubstitute(uld?.getPointer(this), setting) }

fun ulocdata_getNoSubstitute(uld: CPointer<*>?): Byte = proc(procs, 914, "icuin.dll", "ulocdata_getNoSubstitute").toCPointer<CFunction<(Long) -> Int>>()!!(address(uld)).toByte()

fun ulocdata_getNoSubstitute(uld: CValuesRef<*>?): Byte = memScoped { ulocdata_getNoSubstitute(uld?.getPointer(this)) }

fun ulocdata_getExemplarSet(uld: CPointer<*>?, fillIn: CPointer<*>?, options: UInt, extype: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 915, "icuin.dll", "ulocdata_getExemplarSet").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(address(uld), address(fillIn), options.toInt(), extype, address(status)).toCPointer<COpaque>()

fun ulocdata_getExemplarSet(uld: CValuesRef<*>?, fillIn: CValuesRef<*>?, options: UInt, extype: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ulocdata_getExemplarSet(uld?.getPointer(this), fillIn?.getPointer(this), options, extype, status?.getPointer(this)) }

fun ulocdata_getDelimiter(uld: CPointer<*>?, type: Int, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 916, "icuin.dll", "ulocdata_getDelimiter").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(uld), type, address(result), resultLength, address(status))

fun ulocdata_getDelimiter(uld: CValuesRef<*>?, type: Int, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { ulocdata_getDelimiter(uld?.getPointer(this), type, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun ulocdata_getMeasurementSystem(localeID: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 917, "icuin.dll", "ulocdata_getMeasurementSystem").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(localeID), address(status))

fun ulocdata_getMeasurementSystem(localeID: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { ulocdata_getMeasurementSystem(localeID?.getPointer(this), status?.getPointer(this)) }

fun ulocdata_getPaperSize(localeID: CPointer<*>?, height: CPointer<*>?, width: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 918, "icuin.dll", "ulocdata_getPaperSize").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(localeID), address(height), address(width), address(status))

fun ulocdata_getPaperSize(localeID: CValuesRef<*>?, height: CValuesRef<*>?, width: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ulocdata_getPaperSize(localeID?.getPointer(this), height?.getPointer(this), width?.getPointer(this), status?.getPointer(this)) }

fun ulocdata_getCLDRVersion(versionArray: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 919, "icuin.dll", "ulocdata_getCLDRVersion").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(versionArray), address(status))

fun ulocdata_getCLDRVersion(versionArray: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ulocdata_getCLDRVersion(versionArray?.getPointer(this), status?.getPointer(this)) }

fun ulocdata_getLocaleDisplayPattern(uld: CPointer<*>?, pattern: CPointer<*>?, patternCapacity: Int, status: CPointer<*>?): Int = proc(procs, 920, "icuin.dll", "ulocdata_getLocaleDisplayPattern").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uld), address(pattern), patternCapacity, address(status))

fun ulocdata_getLocaleDisplayPattern(uld: CValuesRef<*>?, pattern: CValuesRef<*>?, patternCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ulocdata_getLocaleDisplayPattern(uld?.getPointer(this), pattern?.getPointer(this), patternCapacity, status?.getPointer(this)) }

fun ulocdata_getLocaleSeparator(uld: CPointer<*>?, separator: CPointer<*>?, separatorCapacity: Int, status: CPointer<*>?): Int = proc(procs, 921, "icuin.dll", "ulocdata_getLocaleSeparator").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uld), address(separator), separatorCapacity, address(status))

fun ulocdata_getLocaleSeparator(uld: CValuesRef<*>?, separator: CValuesRef<*>?, separatorCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ulocdata_getLocaleSeparator(uld?.getPointer(this), separator?.getPointer(this), separatorCapacity, status?.getPointer(this)) }

fun u_formatMessage(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 922, "icuin.dll", "u_formatMessage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(locale), address(pattern), patternLength, address(result), resultLength, address(status))

fun u_formatMessage(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { u_formatMessage(locale?.getPointer(this), pattern?.getPointer(this), patternLength, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun u_vformatMessage(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, result: CPointer<*>?, resultLength: Int, ap: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 923, "icuin.dll", "u_vformatMessage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(locale), address(pattern), patternLength, address(result), resultLength, address(ap), address(status))

fun u_vformatMessage(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, result: CValuesRef<*>?, resultLength: Int, ap: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { u_vformatMessage(locale?.getPointer(this), pattern?.getPointer(this), patternLength, result?.getPointer(this), resultLength, ap?.getPointer(this), status?.getPointer(this)) }

fun u_parseMessage(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, source: CPointer<*>?, sourceLength: Int, status: CPointer<*>?): Unit = proc(procs, 924, "icuin.dll", "u_parseMessage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Unit>>()!!(address(locale), address(pattern), patternLength, address(source), sourceLength, address(status))

fun u_parseMessage(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, source: CValuesRef<*>?, sourceLength: Int, status: CValuesRef<*>?): Unit = memScoped { u_parseMessage(locale?.getPointer(this), pattern?.getPointer(this), patternLength, source?.getPointer(this), sourceLength, status?.getPointer(this)) }

fun u_vparseMessage(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, source: CPointer<*>?, sourceLength: Int, ap: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 925, "icuin.dll", "u_vparseMessage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Unit>>()!!(address(locale), address(pattern), patternLength, address(source), sourceLength, address(ap), address(status))

fun u_vparseMessage(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, source: CValuesRef<*>?, sourceLength: Int, ap: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { u_vparseMessage(locale?.getPointer(this), pattern?.getPointer(this), patternLength, source?.getPointer(this), sourceLength, ap?.getPointer(this), status?.getPointer(this)) }

fun u_formatMessageWithError(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, result: CPointer<*>?, resultLength: Int, parseError: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 926, "icuin.dll", "u_formatMessageWithError").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(locale), address(pattern), patternLength, address(result), resultLength, address(parseError), address(status))

fun u_formatMessageWithError(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, result: CValuesRef<*>?, resultLength: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { u_formatMessageWithError(locale?.getPointer(this), pattern?.getPointer(this), patternLength, result?.getPointer(this), resultLength, parseError?.getPointer(this), status?.getPointer(this)) }

fun u_vformatMessageWithError(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, result: CPointer<*>?, resultLength: Int, parseError: CPointer<*>?, ap: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 927, "icuin.dll", "u_vformatMessageWithError").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(locale), address(pattern), patternLength, address(result), resultLength, address(parseError), address(ap), address(status))

fun u_vformatMessageWithError(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, result: CValuesRef<*>?, resultLength: Int, parseError: CValuesRef<*>?, ap: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { u_vformatMessageWithError(locale?.getPointer(this), pattern?.getPointer(this), patternLength, result?.getPointer(this), resultLength, parseError?.getPointer(this), ap?.getPointer(this), status?.getPointer(this)) }

fun u_parseMessageWithError(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, source: CPointer<*>?, sourceLength: Int, parseError: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 928, "icuin.dll", "u_parseMessageWithError").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Unit>>()!!(address(locale), address(pattern), patternLength, address(source), sourceLength, address(parseError), address(status))

fun u_parseMessageWithError(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, source: CValuesRef<*>?, sourceLength: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { u_parseMessageWithError(locale?.getPointer(this), pattern?.getPointer(this), patternLength, source?.getPointer(this), sourceLength, parseError?.getPointer(this), status?.getPointer(this)) }

fun u_vparseMessageWithError(locale: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, source: CPointer<*>?, sourceLength: Int, ap: CPointer<*>?, parseError: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 929, "icuin.dll", "u_vparseMessageWithError").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Unit>>()!!(address(locale), address(pattern), patternLength, address(source), sourceLength, address(ap), address(parseError), address(status))

fun u_vparseMessageWithError(locale: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, source: CValuesRef<*>?, sourceLength: Int, ap: CValuesRef<*>?, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { u_vparseMessageWithError(locale?.getPointer(this), pattern?.getPointer(this), patternLength, source?.getPointer(this), sourceLength, ap?.getPointer(this), parseError?.getPointer(this), status?.getPointer(this)) }

fun umsg_open(pattern: CPointer<*>?, patternLength: Int, locale: CPointer<*>?, parseError: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 930, "icuin.dll", "umsg_open").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(pattern), patternLength, address(locale), address(parseError), address(status)).toCPointer<COpaque>()

fun umsg_open(pattern: CValuesRef<*>?, patternLength: Int, locale: CValuesRef<*>?, parseError: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { umsg_open(pattern?.getPointer(this), patternLength, locale?.getPointer(this), parseError?.getPointer(this), status?.getPointer(this)) }

fun umsg_close(format: CPointer<*>?): Unit = proc(procs, 931, "icuin.dll", "umsg_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(format))

fun umsg_close(format: CValuesRef<*>?): Unit = memScoped { umsg_close(format?.getPointer(this)) }

fun umsg_clone(fmt: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 932, "icuin.dll", "umsg_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(fmt), address(status)).toCPointer<COpaque>()

fun umsg_clone(fmt: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { umsg_clone(fmt?.getPointer(this), status?.getPointer(this)) }

fun umsg_setLocale(fmt: CPointer<*>?, locale: CPointer<*>?): Unit = proc(procs, 933, "icuin.dll", "umsg_setLocale").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(fmt), address(locale))

fun umsg_setLocale(fmt: CValuesRef<*>?, locale: CValuesRef<*>?): Unit = memScoped { umsg_setLocale(fmt?.getPointer(this), locale?.getPointer(this)) }

fun umsg_getLocale(fmt: CPointer<*>?): COpaquePointer? = proc(procs, 934, "icuin.dll", "umsg_getLocale").toCPointer<CFunction<(Long) -> Long>>()!!(address(fmt)).toCPointer<COpaque>()

fun umsg_getLocale(fmt: CValuesRef<*>?): COpaquePointer? = memScoped { umsg_getLocale(fmt?.getPointer(this)) }

fun umsg_applyPattern(fmt: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, parseError: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 935, "icuin.dll", "umsg_applyPattern").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Unit>>()!!(address(fmt), address(pattern), patternLength, address(parseError), address(status))

fun umsg_applyPattern(fmt: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { umsg_applyPattern(fmt?.getPointer(this), pattern?.getPointer(this), patternLength, parseError?.getPointer(this), status?.getPointer(this)) }

fun umsg_toPattern(fmt: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 936, "icuin.dll", "umsg_toPattern").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(fmt), address(result), resultLength, address(status))

fun umsg_toPattern(fmt: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { umsg_toPattern(fmt?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun umsg_format(fmt: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 937, "icuin.dll", "umsg_format").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(fmt), address(result), resultLength, address(status))

fun umsg_format(fmt: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { umsg_format(fmt?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun umsg_vformat(fmt: CPointer<*>?, result: CPointer<*>?, resultLength: Int, ap: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 938, "icuin.dll", "umsg_vformat").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(fmt), address(result), resultLength, address(ap), address(status))

fun umsg_vformat(fmt: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, ap: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { umsg_vformat(fmt?.getPointer(this), result?.getPointer(this), resultLength, ap?.getPointer(this), status?.getPointer(this)) }

fun umsg_parse(fmt: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, count: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 939, "icuin.dll", "umsg_parse").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Unit>>()!!(address(fmt), address(source), sourceLength, address(count), address(status))

fun umsg_parse(fmt: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, count: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { umsg_parse(fmt?.getPointer(this), source?.getPointer(this), sourceLength, count?.getPointer(this), status?.getPointer(this)) }

fun umsg_vparse(fmt: CPointer<*>?, source: CPointer<*>?, sourceLength: Int, count: CPointer<*>?, ap: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 940, "icuin.dll", "umsg_vparse").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Unit>>()!!(address(fmt), address(source), sourceLength, address(count), address(ap), address(status))

fun umsg_vparse(fmt: CValuesRef<*>?, source: CValuesRef<*>?, sourceLength: Int, count: CValuesRef<*>?, ap: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { umsg_vparse(fmt?.getPointer(this), source?.getPointer(this), sourceLength, count?.getPointer(this), ap?.getPointer(this), status?.getPointer(this)) }

fun umsg_autoQuoteApostrophe(pattern: CPointer<*>?, patternLength: Int, dest: CPointer<*>?, destCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 941, "icuin.dll", "umsg_autoQuoteApostrophe").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pattern), patternLength, address(dest), destCapacity, address(ec))

fun umsg_autoQuoteApostrophe(pattern: CValuesRef<*>?, patternLength: Int, dest: CValuesRef<*>?, destCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { umsg_autoQuoteApostrophe(pattern?.getPointer(this), patternLength, dest?.getPointer(this), destCapacity, ec?.getPointer(this)) }

fun unum_open(style: Int, pattern: CPointer<*>?, patternLength: Int, locale: CPointer<*>?, parseErr: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 942, "icuin.dll", "unum_open").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Long>>()!!(style, address(pattern), patternLength, address(locale), address(parseErr), address(status)).toCPointer<COpaque>()

fun unum_open(style: Int, pattern: CValuesRef<*>?, patternLength: Int, locale: CValuesRef<*>?, parseErr: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { unum_open(style, pattern?.getPointer(this), patternLength, locale?.getPointer(this), parseErr?.getPointer(this), status?.getPointer(this)) }

fun unum_close(fmt: CPointer<*>?): Unit = proc(procs, 943, "icuin.dll", "unum_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(fmt))

fun unum_close(fmt: CValuesRef<*>?): Unit = memScoped { unum_close(fmt?.getPointer(this)) }

fun unum_clone(fmt: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 944, "icuin.dll", "unum_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(fmt), address(status)).toCPointer<COpaque>()

fun unum_clone(fmt: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { unum_clone(fmt?.getPointer(this), status?.getPointer(this)) }

fun unum_format(fmt: CPointer<*>?, number: Int, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 945, "icuin.dll", "unum_format").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(fmt), number, address(result), resultLength, address(pos), address(status))

fun unum_format(fmt: CValuesRef<*>?, number: Int, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_format(fmt?.getPointer(this), number, result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_formatInt64(fmt: CPointer<*>?, number: Long, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 946, "icuin.dll", "unum_formatInt64").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(fmt), number, address(result), resultLength, address(pos), address(status))

fun unum_formatInt64(fmt: CValuesRef<*>?, number: Long, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatInt64(fmt?.getPointer(this), number, result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_formatDouble(fmt: CPointer<*>?, number: Double, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 947, "icuin.dll", "unum_formatDouble").toCPointer<CFunction<(Long, Double, Long, Int, Long, Long) -> Int>>()!!(address(fmt), number, address(result), resultLength, address(pos), address(status))

fun unum_formatDouble(fmt: CValuesRef<*>?, number: Double, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatDouble(fmt?.getPointer(this), number, result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_formatDoubleForFields(format: CPointer<*>?, number: Double, result: CPointer<*>?, resultLength: Int, fpositer: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 948, "icuin.dll", "unum_formatDoubleForFields").toCPointer<CFunction<(Long, Double, Long, Int, Long, Long) -> Int>>()!!(address(format), number, address(result), resultLength, address(fpositer), address(status))

fun unum_formatDoubleForFields(format: CValuesRef<*>?, number: Double, result: CValuesRef<*>?, resultLength: Int, fpositer: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatDoubleForFields(format?.getPointer(this), number, result?.getPointer(this), resultLength, fpositer?.getPointer(this), status?.getPointer(this)) }

fun unum_formatDecimal(fmt: CPointer<*>?, number: CPointer<*>?, length: Int, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 949, "icuin.dll", "unum_formatDecimal").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(fmt), address(number), length, address(result), resultLength, address(pos), address(status))

fun unum_formatDecimal(fmt: CValuesRef<*>?, number: CValuesRef<*>?, length: Int, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatDecimal(fmt?.getPointer(this), number?.getPointer(this), length, result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_formatDoubleCurrency(fmt: CPointer<*>?, number: Double, currency: CPointer<*>?, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 950, "icuin.dll", "unum_formatDoubleCurrency").toCPointer<CFunction<(Long, Double, Long, Long, Int, Long, Long) -> Int>>()!!(address(fmt), number, address(currency), address(result), resultLength, address(pos), address(status))

fun unum_formatDoubleCurrency(fmt: CValuesRef<*>?, number: Double, currency: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatDoubleCurrency(fmt?.getPointer(this), number, currency?.getPointer(this), result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_formatUFormattable(fmt: CPointer<*>?, number: CPointer<*>?, result: CPointer<*>?, resultLength: Int, pos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 951, "icuin.dll", "unum_formatUFormattable").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(fmt), address(number), address(result), resultLength, address(pos), address(status))

fun unum_formatUFormattable(fmt: CValuesRef<*>?, number: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_formatUFormattable(fmt?.getPointer(this), number?.getPointer(this), result?.getPointer(this), resultLength, pos?.getPointer(this), status?.getPointer(this)) }

fun unum_parse(fmt: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 952, "icuin.dll", "unum_parse").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(fmt), address(text), textLength, address(parsePos), address(status))

fun unum_parse(fmt: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { unum_parse(fmt?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun unum_parseInt64(fmt: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): Long = proc(procs, 953, "icuin.dll", "unum_parseInt64").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(fmt), address(text), textLength, address(parsePos), address(status))

fun unum_parseInt64(fmt: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): Long = memScoped { unum_parseInt64(fmt?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun unum_parseDouble(fmt: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 954, "icuin.dll", "unum_parseDouble").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Double>>()!!(address(fmt), address(text), textLength, address(parsePos), address(status))

fun unum_parseDouble(fmt: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { unum_parseDouble(fmt?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun unum_parseDecimal(fmt: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, outBuf: CPointer<*>?, outBufLength: Int, status: CPointer<*>?): Int = proc(procs, 955, "icuin.dll", "unum_parseDecimal").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(fmt), address(text), textLength, address(parsePos), address(outBuf), outBufLength, address(status))

fun unum_parseDecimal(fmt: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, outBuf: CValuesRef<*>?, outBufLength: Int, status: CValuesRef<*>?): Int = memScoped { unum_parseDecimal(fmt?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), outBuf?.getPointer(this), outBufLength, status?.getPointer(this)) }

fun unum_parseDoubleCurrency(fmt: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, currency: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 956, "icuin.dll", "unum_parseDoubleCurrency").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Double>>()!!(address(fmt), address(text), textLength, address(parsePos), address(currency), address(status))

fun unum_parseDoubleCurrency(fmt: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, currency: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { unum_parseDoubleCurrency(fmt?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), currency?.getPointer(this), status?.getPointer(this)) }

fun unum_parseToUFormattable(fmt: CPointer<*>?, result: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 957, "icuin.dll", "unum_parseToUFormattable").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Long>>()!!(address(fmt), address(result), address(text), textLength, address(parsePos), address(status)).toCPointer<COpaque>()

fun unum_parseToUFormattable(fmt: CValuesRef<*>?, result: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { unum_parseToUFormattable(fmt?.getPointer(this), result?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun unum_applyPattern(format: CPointer<*>?, localized: Byte, pattern: CPointer<*>?, patternLength: Int, parseError: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 958, "icuin.dll", "unum_applyPattern").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Unit>>()!!(address(format), localized.toInt(), address(pattern), patternLength, address(parseError), address(status))

fun unum_applyPattern(format: CValuesRef<*>?, localized: Byte, pattern: CValuesRef<*>?, patternLength: Int, parseError: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { unum_applyPattern(format?.getPointer(this), localized, pattern?.getPointer(this), patternLength, parseError?.getPointer(this), status?.getPointer(this)) }

fun unum_getAvailable(localeIndex: Int): COpaquePointer? = proc(procs, 959, "icuin.dll", "unum_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(localeIndex).toCPointer<COpaque>()

fun unum_countAvailable(): Int = proc(procs, 960, "icuin.dll", "unum_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun unum_getAttribute(fmt: CPointer<*>?, attr: Int): Int = proc(procs, 961, "icuin.dll", "unum_getAttribute").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(fmt), attr)

fun unum_getAttribute(fmt: CValuesRef<*>?, attr: Int): Int = memScoped { unum_getAttribute(fmt?.getPointer(this), attr) }

fun unum_setAttribute(fmt: CPointer<*>?, attr: Int, newValue: Int): Unit = proc(procs, 962, "icuin.dll", "unum_setAttribute").toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(fmt), attr, newValue)

fun unum_setAttribute(fmt: CValuesRef<*>?, attr: Int, newValue: Int): Unit = memScoped { unum_setAttribute(fmt?.getPointer(this), attr, newValue) }

fun unum_getDoubleAttribute(fmt: CPointer<*>?, attr: Int): Double = proc(procs, 963, "icuin.dll", "unum_getDoubleAttribute").toCPointer<CFunction<(Long, Int) -> Double>>()!!(address(fmt), attr)

fun unum_getDoubleAttribute(fmt: CValuesRef<*>?, attr: Int): Double = memScoped { unum_getDoubleAttribute(fmt?.getPointer(this), attr) }

fun unum_setDoubleAttribute(fmt: CPointer<*>?, attr: Int, newValue: Double): Unit = proc(procs, 964, "icuin.dll", "unum_setDoubleAttribute").toCPointer<CFunction<(Long, Int, Double) -> Unit>>()!!(address(fmt), attr, newValue)

fun unum_setDoubleAttribute(fmt: CValuesRef<*>?, attr: Int, newValue: Double): Unit = memScoped { unum_setDoubleAttribute(fmt?.getPointer(this), attr, newValue) }

fun unum_getTextAttribute(fmt: CPointer<*>?, tag: Int, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 965, "icuin.dll", "unum_getTextAttribute").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(fmt), tag, address(result), resultLength, address(status))

fun unum_getTextAttribute(fmt: CValuesRef<*>?, tag: Int, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { unum_getTextAttribute(fmt?.getPointer(this), tag, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun unum_setTextAttribute(fmt: CPointer<*>?, tag: Int, newValue: CPointer<*>?, newValueLength: Int, status: CPointer<*>?): Unit = proc(procs, 966, "icuin.dll", "unum_setTextAttribute").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Unit>>()!!(address(fmt), tag, address(newValue), newValueLength, address(status))

fun unum_setTextAttribute(fmt: CValuesRef<*>?, tag: Int, newValue: CValuesRef<*>?, newValueLength: Int, status: CValuesRef<*>?): Unit = memScoped { unum_setTextAttribute(fmt?.getPointer(this), tag, newValue?.getPointer(this), newValueLength, status?.getPointer(this)) }

fun unum_toPattern(fmt: CPointer<*>?, isPatternLocalized: Byte, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 967, "icuin.dll", "unum_toPattern").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(fmt), isPatternLocalized.toInt(), address(result), resultLength, address(status))

fun unum_toPattern(fmt: CValuesRef<*>?, isPatternLocalized: Byte, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { unum_toPattern(fmt?.getPointer(this), isPatternLocalized, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun unum_getSymbol(fmt: CPointer<*>?, symbol: Int, buffer: CPointer<*>?, size: Int, status: CPointer<*>?): Int = proc(procs, 968, "icuin.dll", "unum_getSymbol").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(fmt), symbol, address(buffer), size, address(status))

fun unum_getSymbol(fmt: CValuesRef<*>?, symbol: Int, buffer: CValuesRef<*>?, size: Int, status: CValuesRef<*>?): Int = memScoped { unum_getSymbol(fmt?.getPointer(this), symbol, buffer?.getPointer(this), size, status?.getPointer(this)) }

fun unum_setSymbol(fmt: CPointer<*>?, symbol: Int, value0: CPointer<*>?, length: Int, status: CPointer<*>?): Unit = proc(procs, 969, "icuin.dll", "unum_setSymbol").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Unit>>()!!(address(fmt), symbol, address(value0), length, address(status))

fun unum_setSymbol(fmt: CValuesRef<*>?, symbol: Int, value0: CValuesRef<*>?, length: Int, status: CValuesRef<*>?): Unit = memScoped { unum_setSymbol(fmt?.getPointer(this), symbol, value0?.getPointer(this), length, status?.getPointer(this)) }

fun unum_getLocaleByType(fmt: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 970, "icuin.dll", "unum_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(fmt), type, address(status)).toCPointer<COpaque>()

fun unum_getLocaleByType(fmt: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { unum_getLocaleByType(fmt?.getPointer(this), type, status?.getPointer(this)) }

fun unum_setContext(fmt: CPointer<*>?, value0: Int, status: CPointer<*>?): Unit = proc(procs, 971, "icuin.dll", "unum_setContext").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(fmt), value0, address(status))

fun unum_setContext(fmt: CValuesRef<*>?, value0: Int, status: CValuesRef<*>?): Unit = memScoped { unum_setContext(fmt?.getPointer(this), value0, status?.getPointer(this)) }

fun unum_getContext(fmt: CPointer<*>?, type: Int, status: CPointer<*>?): Int = proc(procs, 972, "icuin.dll", "unum_getContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(fmt), type, address(status))

fun unum_getContext(fmt: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): Int = memScoped { unum_getContext(fmt?.getPointer(this), type, status?.getPointer(this)) }

fun udat_toCalendarDateField(field: Int): Int = proc(procs, 973, "icuin.dll", "udat_toCalendarDateField").toCPointer<CFunction<(Int) -> Int>>()!!(field)

fun udat_open(timeStyle: Int, dateStyle: Int, locale: CPointer<*>?, tzID: CPointer<*>?, tzIDLength: Int, pattern: CPointer<*>?, patternLength: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 974, "icuin.dll", "udat_open").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long, Int, Long) -> Long>>()!!(timeStyle, dateStyle, address(locale), address(tzID), tzIDLength, address(pattern), patternLength, address(status)).toCPointer<COpaque>()

fun udat_open(timeStyle: Int, dateStyle: Int, locale: CValuesRef<*>?, tzID: CValuesRef<*>?, tzIDLength: Int, pattern: CValuesRef<*>?, patternLength: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { udat_open(timeStyle, dateStyle, locale?.getPointer(this), tzID?.getPointer(this), tzIDLength, pattern?.getPointer(this), patternLength, status?.getPointer(this)) }

fun udat_close(format: CPointer<*>?): Unit = proc(procs, 975, "icuin.dll", "udat_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(format))

fun udat_close(format: CValuesRef<*>?): Unit = memScoped { udat_close(format?.getPointer(this)) }

fun udat_getBooleanAttribute(fmt: CPointer<*>?, attr: Int, status: CPointer<*>?): Byte = proc(procs, 976, "icuin.dll", "udat_getBooleanAttribute").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(fmt), attr, address(status)).toByte()

fun udat_getBooleanAttribute(fmt: CValuesRef<*>?, attr: Int, status: CValuesRef<*>?): Byte = memScoped { udat_getBooleanAttribute(fmt?.getPointer(this), attr, status?.getPointer(this)) }

fun udat_setBooleanAttribute(fmt: CPointer<*>?, attr: Int, newValue: Byte, status: CPointer<*>?): Unit = proc(procs, 977, "icuin.dll", "udat_setBooleanAttribute").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(fmt), attr, newValue.toInt(), address(status))

fun udat_setBooleanAttribute(fmt: CValuesRef<*>?, attr: Int, newValue: Byte, status: CValuesRef<*>?): Unit = memScoped { udat_setBooleanAttribute(fmt?.getPointer(this), attr, newValue, status?.getPointer(this)) }

fun udat_clone(fmt: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 978, "icuin.dll", "udat_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(fmt), address(status)).toCPointer<COpaque>()

fun udat_clone(fmt: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { udat_clone(fmt?.getPointer(this), status?.getPointer(this)) }

fun udat_format(format: CPointer<*>?, dateToFormat: Double, result: CPointer<*>?, resultLength: Int, position: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 979, "icuin.dll", "udat_format").toCPointer<CFunction<(Long, Double, Long, Int, Long, Long) -> Int>>()!!(address(format), dateToFormat, address(result), resultLength, address(position), address(status))

fun udat_format(format: CValuesRef<*>?, dateToFormat: Double, result: CValuesRef<*>?, resultLength: Int, position: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { udat_format(format?.getPointer(this), dateToFormat, result?.getPointer(this), resultLength, position?.getPointer(this), status?.getPointer(this)) }

fun udat_formatCalendar(format: CPointer<*>?, calendar: CPointer<*>?, result: CPointer<*>?, capacity: Int, position: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 980, "icuin.dll", "udat_formatCalendar").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(format), address(calendar), address(result), capacity, address(position), address(status))

fun udat_formatCalendar(format: CValuesRef<*>?, calendar: CValuesRef<*>?, result: CValuesRef<*>?, capacity: Int, position: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { udat_formatCalendar(format?.getPointer(this), calendar?.getPointer(this), result?.getPointer(this), capacity, position?.getPointer(this), status?.getPointer(this)) }

fun udat_formatForFields(format: CPointer<*>?, dateToFormat: Double, result: CPointer<*>?, resultLength: Int, fpositer: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 981, "icuin.dll", "udat_formatForFields").toCPointer<CFunction<(Long, Double, Long, Int, Long, Long) -> Int>>()!!(address(format), dateToFormat, address(result), resultLength, address(fpositer), address(status))

fun udat_formatForFields(format: CValuesRef<*>?, dateToFormat: Double, result: CValuesRef<*>?, resultLength: Int, fpositer: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { udat_formatForFields(format?.getPointer(this), dateToFormat, result?.getPointer(this), resultLength, fpositer?.getPointer(this), status?.getPointer(this)) }

fun udat_formatCalendarForFields(format: CPointer<*>?, calendar: CPointer<*>?, result: CPointer<*>?, capacity: Int, fpositer: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 982, "icuin.dll", "udat_formatCalendarForFields").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(format), address(calendar), address(result), capacity, address(fpositer), address(status))

fun udat_formatCalendarForFields(format: CValuesRef<*>?, calendar: CValuesRef<*>?, result: CValuesRef<*>?, capacity: Int, fpositer: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { udat_formatCalendarForFields(format?.getPointer(this), calendar?.getPointer(this), result?.getPointer(this), capacity, fpositer?.getPointer(this), status?.getPointer(this)) }

fun udat_parse(format: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 983, "icuin.dll", "udat_parse").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Double>>()!!(address(format), address(text), textLength, address(parsePos), address(status))

fun udat_parse(format: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { udat_parse(format?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun udat_parseCalendar(format: CPointer<*>?, calendar: CPointer<*>?, text: CPointer<*>?, textLength: Int, parsePos: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 984, "icuin.dll", "udat_parseCalendar").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Unit>>()!!(address(format), address(calendar), address(text), textLength, address(parsePos), address(status))

fun udat_parseCalendar(format: CValuesRef<*>?, calendar: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, parsePos: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { udat_parseCalendar(format?.getPointer(this), calendar?.getPointer(this), text?.getPointer(this), textLength, parsePos?.getPointer(this), status?.getPointer(this)) }

fun udat_isLenient(fmt: CPointer<*>?): Byte = proc(procs, 985, "icuin.dll", "udat_isLenient").toCPointer<CFunction<(Long) -> Int>>()!!(address(fmt)).toByte()

fun udat_isLenient(fmt: CValuesRef<*>?): Byte = memScoped { udat_isLenient(fmt?.getPointer(this)) }

fun udat_setLenient(fmt: CPointer<*>?, isLenient: Byte): Unit = proc(procs, 986, "icuin.dll", "udat_setLenient").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(fmt), isLenient.toInt())

fun udat_setLenient(fmt: CValuesRef<*>?, isLenient: Byte): Unit = memScoped { udat_setLenient(fmt?.getPointer(this), isLenient) }

fun udat_getCalendar(fmt: CPointer<*>?): COpaquePointer? = proc(procs, 987, "icuin.dll", "udat_getCalendar").toCPointer<CFunction<(Long) -> Long>>()!!(address(fmt)).toCPointer<COpaque>()

fun udat_getCalendar(fmt: CValuesRef<*>?): COpaquePointer? = memScoped { udat_getCalendar(fmt?.getPointer(this)) }

fun udat_setCalendar(fmt: CPointer<*>?, calendarToSet: CPointer<*>?): Unit = proc(procs, 988, "icuin.dll", "udat_setCalendar").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(fmt), address(calendarToSet))

fun udat_setCalendar(fmt: CValuesRef<*>?, calendarToSet: CValuesRef<*>?): Unit = memScoped { udat_setCalendar(fmt?.getPointer(this), calendarToSet?.getPointer(this)) }

fun udat_getNumberFormat(fmt: CPointer<*>?): COpaquePointer? = proc(procs, 989, "icuin.dll", "udat_getNumberFormat").toCPointer<CFunction<(Long) -> Long>>()!!(address(fmt)).toCPointer<COpaque>()

fun udat_getNumberFormat(fmt: CValuesRef<*>?): COpaquePointer? = memScoped { udat_getNumberFormat(fmt?.getPointer(this)) }

fun udat_getNumberFormatForField(fmt: CPointer<*>?, field: UShort): COpaquePointer? = proc(procs, 990, "icuin.dll", "udat_getNumberFormatForField").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(fmt), field.toInt()).toCPointer<COpaque>()

fun udat_getNumberFormatForField(fmt: CValuesRef<*>?, field: UShort): COpaquePointer? = memScoped { udat_getNumberFormatForField(fmt?.getPointer(this), field) }

fun udat_adoptNumberFormatForFields(fmt: CPointer<*>?, fields: CPointer<*>?, numberFormatToSet: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 991, "icuin.dll", "udat_adoptNumberFormatForFields").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(fmt), address(fields), address(numberFormatToSet), address(status))

fun udat_adoptNumberFormatForFields(fmt: CValuesRef<*>?, fields: CValuesRef<*>?, numberFormatToSet: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { udat_adoptNumberFormatForFields(fmt?.getPointer(this), fields?.getPointer(this), numberFormatToSet?.getPointer(this), status?.getPointer(this)) }

fun udat_setNumberFormat(fmt: CPointer<*>?, numberFormatToSet: CPointer<*>?): Unit = proc(procs, 992, "icuin.dll", "udat_setNumberFormat").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(fmt), address(numberFormatToSet))

fun udat_setNumberFormat(fmt: CValuesRef<*>?, numberFormatToSet: CValuesRef<*>?): Unit = memScoped { udat_setNumberFormat(fmt?.getPointer(this), numberFormatToSet?.getPointer(this)) }

fun udat_adoptNumberFormat(fmt: CPointer<*>?, numberFormatToAdopt: CPointer<*>?): Unit = proc(procs, 993, "icuin.dll", "udat_adoptNumberFormat").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(fmt), address(numberFormatToAdopt))

fun udat_adoptNumberFormat(fmt: CValuesRef<*>?, numberFormatToAdopt: CValuesRef<*>?): Unit = memScoped { udat_adoptNumberFormat(fmt?.getPointer(this), numberFormatToAdopt?.getPointer(this)) }

fun udat_getAvailable(localeIndex: Int): COpaquePointer? = proc(procs, 994, "icuin.dll", "udat_getAvailable").toCPointer<CFunction<(Int) -> Long>>()!!(localeIndex).toCPointer<COpaque>()

fun udat_countAvailable(): Int = proc(procs, 995, "icuin.dll", "udat_countAvailable").toCPointer<CFunction<() -> Int>>()!!()

fun udat_get2DigitYearStart(fmt: CPointer<*>?, status: CPointer<*>?): Double = proc(procs, 996, "icuin.dll", "udat_get2DigitYearStart").toCPointer<CFunction<(Long, Long) -> Double>>()!!(address(fmt), address(status))

fun udat_get2DigitYearStart(fmt: CValuesRef<*>?, status: CValuesRef<*>?): Double = memScoped { udat_get2DigitYearStart(fmt?.getPointer(this), status?.getPointer(this)) }

fun udat_set2DigitYearStart(fmt: CPointer<*>?, d: Double, status: CPointer<*>?): Unit = proc(procs, 997, "icuin.dll", "udat_set2DigitYearStart").toCPointer<CFunction<(Long, Double, Long) -> Unit>>()!!(address(fmt), d, address(status))

fun udat_set2DigitYearStart(fmt: CValuesRef<*>?, d: Double, status: CValuesRef<*>?): Unit = memScoped { udat_set2DigitYearStart(fmt?.getPointer(this), d, status?.getPointer(this)) }

fun udat_toPattern(fmt: CPointer<*>?, localized: Byte, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 998, "icuin.dll", "udat_toPattern").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(fmt), localized.toInt(), address(result), resultLength, address(status))

fun udat_toPattern(fmt: CValuesRef<*>?, localized: Byte, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { udat_toPattern(fmt?.getPointer(this), localized, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun udat_applyPattern(format: CPointer<*>?, localized: Byte, pattern: CPointer<*>?, patternLength: Int): Unit = proc(procs, 999, "icuin.dll", "udat_applyPattern").toCPointer<CFunction<(Long, Int, Long, Int) -> Unit>>()!!(address(format), localized.toInt(), address(pattern), patternLength)

fun udat_applyPattern(format: CValuesRef<*>?, localized: Byte, pattern: CValuesRef<*>?, patternLength: Int): Unit = memScoped { udat_applyPattern(format?.getPointer(this), localized, pattern?.getPointer(this), patternLength) }

fun udat_getSymbols(fmt: CPointer<*>?, type: Int, symbolIndex: Int, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 1000, "icuin.dll", "udat_getSymbols").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(fmt), type, symbolIndex, address(result), resultLength, address(status))

fun udat_getSymbols(fmt: CValuesRef<*>?, type: Int, symbolIndex: Int, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { udat_getSymbols(fmt?.getPointer(this), type, symbolIndex, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun udat_countSymbols(fmt: CPointer<*>?, type: Int): Int = proc(procs, 1001, "icuin.dll", "udat_countSymbols").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(fmt), type)

fun udat_countSymbols(fmt: CValuesRef<*>?, type: Int): Int = memScoped { udat_countSymbols(fmt?.getPointer(this), type) }

fun udat_setSymbols(format: CPointer<*>?, type: Int, symbolIndex: Int, value0: CPointer<*>?, valueLength: Int, status: CPointer<*>?): Unit = proc(procs, 1002, "icuin.dll", "udat_setSymbols").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Unit>>()!!(address(format), type, symbolIndex, address(value0), valueLength, address(status))

fun udat_setSymbols(format: CValuesRef<*>?, type: Int, symbolIndex: Int, value0: CValuesRef<*>?, valueLength: Int, status: CValuesRef<*>?): Unit = memScoped { udat_setSymbols(format?.getPointer(this), type, symbolIndex, value0?.getPointer(this), valueLength, status?.getPointer(this)) }

fun udat_getLocaleByType(fmt: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1003, "icuin.dll", "udat_getLocaleByType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(fmt), type, address(status)).toCPointer<COpaque>()

fun udat_getLocaleByType(fmt: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { udat_getLocaleByType(fmt?.getPointer(this), type, status?.getPointer(this)) }

fun udat_setContext(fmt: CPointer<*>?, value0: Int, status: CPointer<*>?): Unit = proc(procs, 1004, "icuin.dll", "udat_setContext").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(fmt), value0, address(status))

fun udat_setContext(fmt: CValuesRef<*>?, value0: Int, status: CValuesRef<*>?): Unit = memScoped { udat_setContext(fmt?.getPointer(this), value0, status?.getPointer(this)) }

fun udat_getContext(fmt: CPointer<*>?, type: Int, status: CPointer<*>?): Int = proc(procs, 1005, "icuin.dll", "udat_getContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(fmt), type, address(status))

fun udat_getContext(fmt: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): Int = memScoped { udat_getContext(fmt?.getPointer(this), type, status?.getPointer(this)) }

fun udatpg_open(locale: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1006, "icuin.dll", "udatpg_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(locale), address(pErrorCode)).toCPointer<COpaque>()

fun udatpg_open(locale: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_open(locale?.getPointer(this), pErrorCode?.getPointer(this)) }

fun udatpg_openEmpty(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1007, "icuin.dll", "udatpg_openEmpty").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun udatpg_openEmpty(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_openEmpty(pErrorCode?.getPointer(this)) }

fun udatpg_close(dtpg: CPointer<*>?): Unit = proc(procs, 1008, "icuin.dll", "udatpg_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(dtpg))

fun udatpg_close(dtpg: CValuesRef<*>?): Unit = memScoped { udatpg_close(dtpg?.getPointer(this)) }

fun udatpg_clone(dtpg: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1009, "icuin.dll", "udatpg_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dtpg), address(pErrorCode)).toCPointer<COpaque>()

fun udatpg_clone(dtpg: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_clone(dtpg?.getPointer(this), pErrorCode?.getPointer(this)) }

fun udatpg_getBestPattern(dtpg: CPointer<*>?, skeleton: CPointer<*>?, length: Int, bestPattern: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1010, "icuin.dll", "udatpg_getBestPattern").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(dtpg), address(skeleton), length, address(bestPattern), capacity, address(pErrorCode))

fun udatpg_getBestPattern(dtpg: CValuesRef<*>?, skeleton: CValuesRef<*>?, length: Int, bestPattern: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getBestPattern(dtpg?.getPointer(this), skeleton?.getPointer(this), length, bestPattern?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun udatpg_getBestPatternWithOptions(dtpg: CPointer<*>?, skeleton: CPointer<*>?, length: Int, options: Int, bestPattern: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1011, "icuin.dll", "udatpg_getBestPatternWithOptions").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(dtpg), address(skeleton), length, options, address(bestPattern), capacity, address(pErrorCode))

fun udatpg_getBestPatternWithOptions(dtpg: CValuesRef<*>?, skeleton: CValuesRef<*>?, length: Int, options: Int, bestPattern: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getBestPatternWithOptions(dtpg?.getPointer(this), skeleton?.getPointer(this), length, options, bestPattern?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun udatpg_getSkeleton(unusedDtpg: CPointer<*>?, pattern: CPointer<*>?, length: Int, skeleton: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1012, "icuin.dll", "udatpg_getSkeleton").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(unusedDtpg), address(pattern), length, address(skeleton), capacity, address(pErrorCode))

fun udatpg_getSkeleton(unusedDtpg: CValuesRef<*>?, pattern: CValuesRef<*>?, length: Int, skeleton: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getSkeleton(unusedDtpg?.getPointer(this), pattern?.getPointer(this), length, skeleton?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun udatpg_getBaseSkeleton(unusedDtpg: CPointer<*>?, pattern: CPointer<*>?, length: Int, baseSkeleton: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1013, "icuin.dll", "udatpg_getBaseSkeleton").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(unusedDtpg), address(pattern), length, address(baseSkeleton), capacity, address(pErrorCode))

fun udatpg_getBaseSkeleton(unusedDtpg: CValuesRef<*>?, pattern: CValuesRef<*>?, length: Int, baseSkeleton: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getBaseSkeleton(unusedDtpg?.getPointer(this), pattern?.getPointer(this), length, baseSkeleton?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun udatpg_addPattern(dtpg: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, override: Byte, conflictingPattern: CPointer<*>?, capacity: Int, pLength: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 1014, "icuin.dll", "udatpg_addPattern").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(dtpg), address(pattern), patternLength, override.toInt(), address(conflictingPattern), capacity, address(pLength), address(pErrorCode))

fun udatpg_addPattern(dtpg: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, override: Byte, conflictingPattern: CValuesRef<*>?, capacity: Int, pLength: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_addPattern(dtpg?.getPointer(this), pattern?.getPointer(this), patternLength, override, conflictingPattern?.getPointer(this), capacity, pLength?.getPointer(this), pErrorCode?.getPointer(this)) }

fun udatpg_setAppendItemFormat(dtpg: CPointer<*>?, field: Int, value0: CPointer<*>?, length: Int): Unit = proc(procs, 1015, "icuin.dll", "udatpg_setAppendItemFormat").toCPointer<CFunction<(Long, Int, Long, Int) -> Unit>>()!!(address(dtpg), field, address(value0), length)

fun udatpg_setAppendItemFormat(dtpg: CValuesRef<*>?, field: Int, value0: CValuesRef<*>?, length: Int): Unit = memScoped { udatpg_setAppendItemFormat(dtpg?.getPointer(this), field, value0?.getPointer(this), length) }

fun udatpg_getAppendItemFormat(dtpg: CPointer<*>?, field: Int, pLength: CPointer<*>?): COpaquePointer? = proc(procs, 1016, "icuin.dll", "udatpg_getAppendItemFormat").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(dtpg), field, address(pLength)).toCPointer<COpaque>()

fun udatpg_getAppendItemFormat(dtpg: CValuesRef<*>?, field: Int, pLength: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_getAppendItemFormat(dtpg?.getPointer(this), field, pLength?.getPointer(this)) }

fun udatpg_setAppendItemName(dtpg: CPointer<*>?, field: Int, value0: CPointer<*>?, length: Int): Unit = proc(procs, 1017, "icuin.dll", "udatpg_setAppendItemName").toCPointer<CFunction<(Long, Int, Long, Int) -> Unit>>()!!(address(dtpg), field, address(value0), length)

fun udatpg_setAppendItemName(dtpg: CValuesRef<*>?, field: Int, value0: CValuesRef<*>?, length: Int): Unit = memScoped { udatpg_setAppendItemName(dtpg?.getPointer(this), field, value0?.getPointer(this), length) }

fun udatpg_getAppendItemName(dtpg: CPointer<*>?, field: Int, pLength: CPointer<*>?): COpaquePointer? = proc(procs, 1018, "icuin.dll", "udatpg_getAppendItemName").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(dtpg), field, address(pLength)).toCPointer<COpaque>()

fun udatpg_getAppendItemName(dtpg: CValuesRef<*>?, field: Int, pLength: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_getAppendItemName(dtpg?.getPointer(this), field, pLength?.getPointer(this)) }

fun udatpg_getFieldDisplayName(dtpg: CPointer<*>?, field: Int, width: Int, fieldName: CPointer<*>?, capacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1019, "icu.dll", "udatpg_getFieldDisplayName").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(dtpg), field, width, address(fieldName), capacity, address(pErrorCode))

fun udatpg_getFieldDisplayName(dtpg: CValuesRef<*>?, field: Int, width: Int, fieldName: CValuesRef<*>?, capacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getFieldDisplayName(dtpg?.getPointer(this), field, width, fieldName?.getPointer(this), capacity, pErrorCode?.getPointer(this)) }

fun udatpg_setDateTimeFormat(dtpg: CPointer<*>?, dtFormat: CPointer<*>?, length: Int): Unit = proc(procs, 1020, "icuin.dll", "udatpg_setDateTimeFormat").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(dtpg), address(dtFormat), length)

fun udatpg_setDateTimeFormat(dtpg: CValuesRef<*>?, dtFormat: CValuesRef<*>?, length: Int): Unit = memScoped { udatpg_setDateTimeFormat(dtpg?.getPointer(this), dtFormat?.getPointer(this), length) }

fun udatpg_getDateTimeFormat(dtpg: CPointer<*>?, pLength: CPointer<*>?): COpaquePointer? = proc(procs, 1021, "icuin.dll", "udatpg_getDateTimeFormat").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dtpg), address(pLength)).toCPointer<COpaque>()

fun udatpg_getDateTimeFormat(dtpg: CValuesRef<*>?, pLength: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_getDateTimeFormat(dtpg?.getPointer(this), pLength?.getPointer(this)) }

fun udatpg_setDecimal(dtpg: CPointer<*>?, decimal: CPointer<*>?, length: Int): Unit = proc(procs, 1022, "icuin.dll", "udatpg_setDecimal").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(dtpg), address(decimal), length)

fun udatpg_setDecimal(dtpg: CValuesRef<*>?, decimal: CValuesRef<*>?, length: Int): Unit = memScoped { udatpg_setDecimal(dtpg?.getPointer(this), decimal?.getPointer(this), length) }

fun udatpg_getDecimal(dtpg: CPointer<*>?, pLength: CPointer<*>?): COpaquePointer? = proc(procs, 1023, "icuin.dll", "udatpg_getDecimal").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dtpg), address(pLength)).toCPointer<COpaque>()

fun udatpg_getDecimal(dtpg: CValuesRef<*>?, pLength: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_getDecimal(dtpg?.getPointer(this), pLength?.getPointer(this)) }

fun udatpg_replaceFieldTypes(dtpg: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, skeleton: CPointer<*>?, skeletonLength: Int, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1024, "icuin.dll", "udatpg_replaceFieldTypes").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(dtpg), address(pattern), patternLength, address(skeleton), skeletonLength, address(dest), destCapacity, address(pErrorCode))

fun udatpg_replaceFieldTypes(dtpg: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, skeleton: CValuesRef<*>?, skeletonLength: Int, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_replaceFieldTypes(dtpg?.getPointer(this), pattern?.getPointer(this), patternLength, skeleton?.getPointer(this), skeletonLength, dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun udatpg_replaceFieldTypesWithOptions(dtpg: CPointer<*>?, pattern: CPointer<*>?, patternLength: Int, skeleton: CPointer<*>?, skeletonLength: Int, options: Int, dest: CPointer<*>?, destCapacity: Int, pErrorCode: CPointer<*>?): Int = proc(procs, 1025, "icuin.dll", "udatpg_replaceFieldTypesWithOptions").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(dtpg), address(pattern), patternLength, address(skeleton), skeletonLength, options, address(dest), destCapacity, address(pErrorCode))

fun udatpg_replaceFieldTypesWithOptions(dtpg: CValuesRef<*>?, pattern: CValuesRef<*>?, patternLength: Int, skeleton: CValuesRef<*>?, skeletonLength: Int, options: Int, dest: CValuesRef<*>?, destCapacity: Int, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_replaceFieldTypesWithOptions(dtpg?.getPointer(this), pattern?.getPointer(this), patternLength, skeleton?.getPointer(this), skeletonLength, options, dest?.getPointer(this), destCapacity, pErrorCode?.getPointer(this)) }

fun udatpg_openSkeletons(dtpg: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1026, "icuin.dll", "udatpg_openSkeletons").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dtpg), address(pErrorCode)).toCPointer<COpaque>()

fun udatpg_openSkeletons(dtpg: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_openSkeletons(dtpg?.getPointer(this), pErrorCode?.getPointer(this)) }

fun udatpg_openBaseSkeletons(dtpg: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1027, "icuin.dll", "udatpg_openBaseSkeletons").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(dtpg), address(pErrorCode)).toCPointer<COpaque>()

fun udatpg_openBaseSkeletons(dtpg: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_openBaseSkeletons(dtpg?.getPointer(this), pErrorCode?.getPointer(this)) }

fun udatpg_getPatternForSkeleton(dtpg: CPointer<*>?, skeleton: CPointer<*>?, skeletonLength: Int, pLength: CPointer<*>?): COpaquePointer? = proc(procs, 1028, "icuin.dll", "udatpg_getPatternForSkeleton").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(dtpg), address(skeleton), skeletonLength, address(pLength)).toCPointer<COpaque>()

fun udatpg_getPatternForSkeleton(dtpg: CValuesRef<*>?, skeleton: CValuesRef<*>?, skeletonLength: Int, pLength: CValuesRef<*>?): COpaquePointer? = memScoped { udatpg_getPatternForSkeleton(dtpg?.getPointer(this), skeleton?.getPointer(this), skeletonLength, pLength?.getPointer(this)) }

fun udatpg_getDefaultHourCycle(dtpg: CPointer<*>?, pErrorCode: CPointer<*>?): Int = proc(procs, 1029, "icu.dll", "udatpg_getDefaultHourCycle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(dtpg), address(pErrorCode))

fun udatpg_getDefaultHourCycle(dtpg: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): Int = memScoped { udatpg_getDefaultHourCycle(dtpg?.getPointer(this), pErrorCode?.getPointer(this)) }

fun unumf_openForSkeletonAndLocale(skeleton: CPointer<*>?, skeletonLen: Int, locale: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1030, "icu.dll", "unumf_openForSkeletonAndLocale").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(skeleton), skeletonLen, address(locale), address(ec)).toCPointer<COpaque>()

fun unumf_openForSkeletonAndLocale(skeleton: CValuesRef<*>?, skeletonLen: Int, locale: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumf_openForSkeletonAndLocale(skeleton?.getPointer(this), skeletonLen, locale?.getPointer(this), ec?.getPointer(this)) }

fun unumf_openForSkeletonAndLocaleWithError(skeleton: CPointer<*>?, skeletonLen: Int, locale: CPointer<*>?, perror: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1031, "icu.dll", "unumf_openForSkeletonAndLocaleWithError").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(skeleton), skeletonLen, address(locale), address(perror), address(ec)).toCPointer<COpaque>()

fun unumf_openForSkeletonAndLocaleWithError(skeleton: CValuesRef<*>?, skeletonLen: Int, locale: CValuesRef<*>?, perror: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumf_openForSkeletonAndLocaleWithError(skeleton?.getPointer(this), skeletonLen, locale?.getPointer(this), perror?.getPointer(this), ec?.getPointer(this)) }

fun unumf_openResult(ec: CPointer<*>?): COpaquePointer? = proc(procs, 1032, "icu.dll", "unumf_openResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun unumf_openResult(ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumf_openResult(ec?.getPointer(this)) }

fun unumf_formatInt(uformatter: CPointer<*>?, value0: Long, uresult: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1033, "icu.dll", "unumf_formatInt").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(uformatter), value0, address(uresult), address(ec))

fun unumf_formatInt(uformatter: CValuesRef<*>?, value0: Long, uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumf_formatInt(uformatter?.getPointer(this), value0, uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumf_formatDouble(uformatter: CPointer<*>?, value0: Double, uresult: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1034, "icu.dll", "unumf_formatDouble").toCPointer<CFunction<(Long, Double, Long, Long) -> Unit>>()!!(address(uformatter), value0, address(uresult), address(ec))

fun unumf_formatDouble(uformatter: CValuesRef<*>?, value0: Double, uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumf_formatDouble(uformatter?.getPointer(this), value0, uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumf_formatDecimal(uformatter: CPointer<*>?, value0: CPointer<*>?, valueLen: Int, uresult: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1035, "icu.dll", "unumf_formatDecimal").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Unit>>()!!(address(uformatter), address(value0), valueLen, address(uresult), address(ec))

fun unumf_formatDecimal(uformatter: CValuesRef<*>?, value0: CValuesRef<*>?, valueLen: Int, uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumf_formatDecimal(uformatter?.getPointer(this), value0?.getPointer(this), valueLen, uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumf_resultAsValue(uresult: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1036, "icu.dll", "unumf_resultAsValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uresult), address(ec)).toCPointer<COpaque>()

fun unumf_resultAsValue(uresult: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumf_resultAsValue(uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumf_resultToString(uresult: CPointer<*>?, buffer: CPointer<*>?, bufferCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 1037, "icu.dll", "unumf_resultToString").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uresult), address(buffer), bufferCapacity, address(ec))

fun unumf_resultToString(uresult: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { unumf_resultToString(uresult?.getPointer(this), buffer?.getPointer(this), bufferCapacity, ec?.getPointer(this)) }

fun unumf_resultNextFieldPosition(uresult: CPointer<*>?, ufpos: CPointer<*>?, ec: CPointer<*>?): Byte = proc(procs, 1038, "icu.dll", "unumf_resultNextFieldPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(uresult), address(ufpos), address(ec)).toByte()

fun unumf_resultNextFieldPosition(uresult: CValuesRef<*>?, ufpos: CValuesRef<*>?, ec: CValuesRef<*>?): Byte = memScoped { unumf_resultNextFieldPosition(uresult?.getPointer(this), ufpos?.getPointer(this), ec?.getPointer(this)) }

fun unumf_resultGetAllFieldPositions(uresult: CPointer<*>?, ufpositer: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1039, "icu.dll", "unumf_resultGetAllFieldPositions").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(uresult), address(ufpositer), address(ec))

fun unumf_resultGetAllFieldPositions(uresult: CValuesRef<*>?, ufpositer: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumf_resultGetAllFieldPositions(uresult?.getPointer(this), ufpositer?.getPointer(this), ec?.getPointer(this)) }

fun unumf_resultToDecimalNumber(uresult: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 1040, "icu.dll", "unumf_resultToDecimalNumber").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uresult), address(dest), destCapacity, address(ec))

fun unumf_resultToDecimalNumber(uresult: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { unumf_resultToDecimalNumber(uresult?.getPointer(this), dest?.getPointer(this), destCapacity, ec?.getPointer(this)) }

fun unumf_close(uformatter: CPointer<*>?): Unit = proc(procs, 1041, "icu.dll", "unumf_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uformatter))

fun unumf_close(uformatter: CValuesRef<*>?): Unit = memScoped { unumf_close(uformatter?.getPointer(this)) }

fun unumf_closeResult(uresult: CPointer<*>?): Unit = proc(procs, 1042, "icu.dll", "unumf_closeResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uresult))

fun unumf_closeResult(uresult: CValuesRef<*>?): Unit = memScoped { unumf_closeResult(uresult?.getPointer(this)) }

fun unumrf_openForSkeletonWithCollapseAndIdentityFallback(skeleton: CPointer<*>?, skeletonLen: Int, collapse: Int, identityFallback: Int, locale: CPointer<*>?, perror: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1043, "icu.dll", "unumrf_openForSkeletonWithCollapseAndIdentityFallback").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Long>>()!!(address(skeleton), skeletonLen, collapse, identityFallback, address(locale), address(perror), address(ec)).toCPointer<COpaque>()

fun unumrf_openForSkeletonWithCollapseAndIdentityFallback(skeleton: CValuesRef<*>?, skeletonLen: Int, collapse: Int, identityFallback: Int, locale: CValuesRef<*>?, perror: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumrf_openForSkeletonWithCollapseAndIdentityFallback(skeleton?.getPointer(this), skeletonLen, collapse, identityFallback, locale?.getPointer(this), perror?.getPointer(this), ec?.getPointer(this)) }

fun unumrf_openResult(ec: CPointer<*>?): COpaquePointer? = proc(procs, 1044, "icu.dll", "unumrf_openResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun unumrf_openResult(ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumrf_openResult(ec?.getPointer(this)) }

fun unumrf_formatDoubleRange(uformatter: CPointer<*>?, first: Double, second: Double, uresult: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1045, "icu.dll", "unumrf_formatDoubleRange").toCPointer<CFunction<(Long, Double, Double, Long, Long) -> Unit>>()!!(address(uformatter), first, second, address(uresult), address(ec))

fun unumrf_formatDoubleRange(uformatter: CValuesRef<*>?, first: Double, second: Double, uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumrf_formatDoubleRange(uformatter?.getPointer(this), first, second, uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumrf_formatDecimalRange(uformatter: CPointer<*>?, first: CPointer<*>?, firstLen: Int, second: CPointer<*>?, secondLen: Int, uresult: CPointer<*>?, ec: CPointer<*>?): Unit = proc(procs, 1046, "icu.dll", "unumrf_formatDecimalRange").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Unit>>()!!(address(uformatter), address(first), firstLen, address(second), secondLen, address(uresult), address(ec))

fun unumrf_formatDecimalRange(uformatter: CValuesRef<*>?, first: CValuesRef<*>?, firstLen: Int, second: CValuesRef<*>?, secondLen: Int, uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Unit = memScoped { unumrf_formatDecimalRange(uformatter?.getPointer(this), first?.getPointer(this), firstLen, second?.getPointer(this), secondLen, uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumrf_resultAsValue(uresult: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1047, "icu.dll", "unumrf_resultAsValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uresult), address(ec)).toCPointer<COpaque>()

fun unumrf_resultAsValue(uresult: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { unumrf_resultAsValue(uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumrf_resultGetIdentityResult(uresult: CPointer<*>?, ec: CPointer<*>?): Int = proc(procs, 1048, "icu.dll", "unumrf_resultGetIdentityResult").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(uresult), address(ec))

fun unumrf_resultGetIdentityResult(uresult: CValuesRef<*>?, ec: CValuesRef<*>?): Int = memScoped { unumrf_resultGetIdentityResult(uresult?.getPointer(this), ec?.getPointer(this)) }

fun unumrf_resultGetFirstDecimalNumber(uresult: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 1049, "icu.dll", "unumrf_resultGetFirstDecimalNumber").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uresult), address(dest), destCapacity, address(ec))

fun unumrf_resultGetFirstDecimalNumber(uresult: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { unumrf_resultGetFirstDecimalNumber(uresult?.getPointer(this), dest?.getPointer(this), destCapacity, ec?.getPointer(this)) }

fun unumrf_resultGetSecondDecimalNumber(uresult: CPointer<*>?, dest: CPointer<*>?, destCapacity: Int, ec: CPointer<*>?): Int = proc(procs, 1050, "icu.dll", "unumrf_resultGetSecondDecimalNumber").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(uresult), address(dest), destCapacity, address(ec))

fun unumrf_resultGetSecondDecimalNumber(uresult: CValuesRef<*>?, dest: CValuesRef<*>?, destCapacity: Int, ec: CValuesRef<*>?): Int = memScoped { unumrf_resultGetSecondDecimalNumber(uresult?.getPointer(this), dest?.getPointer(this), destCapacity, ec?.getPointer(this)) }

fun unumrf_close(uformatter: CPointer<*>?): Unit = proc(procs, 1051, "icu.dll", "unumrf_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uformatter))

fun unumrf_close(uformatter: CValuesRef<*>?): Unit = memScoped { unumrf_close(uformatter?.getPointer(this)) }

fun unumrf_closeResult(uresult: CPointer<*>?): Unit = proc(procs, 1052, "icu.dll", "unumrf_closeResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uresult))

fun unumrf_closeResult(uresult: CValuesRef<*>?): Unit = memScoped { unumrf_closeResult(uresult?.getPointer(this)) }

fun unumsys_open(locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1053, "icuin.dll", "unumsys_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(locale), address(status)).toCPointer<COpaque>()

fun unumsys_open(locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { unumsys_open(locale?.getPointer(this), status?.getPointer(this)) }

fun unumsys_openByName(name: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1054, "icuin.dll", "unumsys_openByName").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(name), address(status)).toCPointer<COpaque>()

fun unumsys_openByName(name: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { unumsys_openByName(name?.getPointer(this), status?.getPointer(this)) }

fun unumsys_close(unumsys: CPointer<*>?): Unit = proc(procs, 1055, "icuin.dll", "unumsys_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(unumsys))

fun unumsys_close(unumsys: CValuesRef<*>?): Unit = memScoped { unumsys_close(unumsys?.getPointer(this)) }

fun unumsys_openAvailableNames(status: CPointer<*>?): COpaquePointer? = proc(procs, 1056, "icuin.dll", "unumsys_openAvailableNames").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun unumsys_openAvailableNames(status: CValuesRef<*>?): COpaquePointer? = memScoped { unumsys_openAvailableNames(status?.getPointer(this)) }

fun unumsys_getName(unumsys: CPointer<*>?): COpaquePointer? = proc(procs, 1057, "icuin.dll", "unumsys_getName").toCPointer<CFunction<(Long) -> Long>>()!!(address(unumsys)).toCPointer<COpaque>()

fun unumsys_getName(unumsys: CValuesRef<*>?): COpaquePointer? = memScoped { unumsys_getName(unumsys?.getPointer(this)) }

fun unumsys_isAlgorithmic(unumsys: CPointer<*>?): Byte = proc(procs, 1058, "icuin.dll", "unumsys_isAlgorithmic").toCPointer<CFunction<(Long) -> Int>>()!!(address(unumsys)).toByte()

fun unumsys_isAlgorithmic(unumsys: CValuesRef<*>?): Byte = memScoped { unumsys_isAlgorithmic(unumsys?.getPointer(this)) }

fun unumsys_getRadix(unumsys: CPointer<*>?): Int = proc(procs, 1059, "icuin.dll", "unumsys_getRadix").toCPointer<CFunction<(Long) -> Int>>()!!(address(unumsys))

fun unumsys_getRadix(unumsys: CValuesRef<*>?): Int = memScoped { unumsys_getRadix(unumsys?.getPointer(this)) }

fun unumsys_getDescription(unumsys: CPointer<*>?, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 1060, "icuin.dll", "unumsys_getDescription").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(unumsys), address(result), resultLength, address(status))

fun unumsys_getDescription(unumsys: CValuesRef<*>?, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { unumsys_getDescription(unumsys?.getPointer(this), result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun uplrules_open(locale: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1061, "icuin.dll", "uplrules_open").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(locale), address(status)).toCPointer<COpaque>()

fun uplrules_open(locale: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uplrules_open(locale?.getPointer(this), status?.getPointer(this)) }

fun uplrules_openForType(locale: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1062, "icuin.dll", "uplrules_openForType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(locale), type, address(status)).toCPointer<COpaque>()

fun uplrules_openForType(locale: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { uplrules_openForType(locale?.getPointer(this), type, status?.getPointer(this)) }

fun uplrules_close(uplrules: CPointer<*>?): Unit = proc(procs, 1063, "icuin.dll", "uplrules_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(uplrules))

fun uplrules_close(uplrules: CValuesRef<*>?): Unit = memScoped { uplrules_close(uplrules?.getPointer(this)) }

fun uplrules_select(uplrules: CPointer<*>?, number: Double, keyword: CPointer<*>?, capacity: Int, status: CPointer<*>?): Int = proc(procs, 1064, "icuin.dll", "uplrules_select").toCPointer<CFunction<(Long, Double, Long, Int, Long) -> Int>>()!!(address(uplrules), number, address(keyword), capacity, address(status))

fun uplrules_select(uplrules: CValuesRef<*>?, number: Double, keyword: CValuesRef<*>?, capacity: Int, status: CValuesRef<*>?): Int = memScoped { uplrules_select(uplrules?.getPointer(this), number, keyword?.getPointer(this), capacity, status?.getPointer(this)) }

fun uplrules_selectFormatted(uplrules: CPointer<*>?, number: CPointer<*>?, keyword: CPointer<*>?, capacity: Int, status: CPointer<*>?): Int = proc(procs, 1065, "icu.dll", "uplrules_selectFormatted").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(uplrules), address(number), address(keyword), capacity, address(status))

fun uplrules_selectFormatted(uplrules: CValuesRef<*>?, number: CValuesRef<*>?, keyword: CValuesRef<*>?, capacity: Int, status: CValuesRef<*>?): Int = memScoped { uplrules_selectFormatted(uplrules?.getPointer(this), number?.getPointer(this), keyword?.getPointer(this), capacity, status?.getPointer(this)) }

fun uplrules_getKeywords(uplrules: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1066, "icuin.dll", "uplrules_getKeywords").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uplrules), address(status)).toCPointer<COpaque>()

fun uplrules_getKeywords(uplrules: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uplrules_getKeywords(uplrules?.getPointer(this), status?.getPointer(this)) }

fun uregex_open(pattern: CPointer<*>?, patternLength: Int, flags: UInt, pe: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1067, "icuin.dll", "uregex_open").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(pattern), patternLength, flags.toInt(), address(pe), address(status)).toCPointer<COpaque>()

fun uregex_open(pattern: CValuesRef<*>?, patternLength: Int, flags: UInt, pe: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_open(pattern?.getPointer(this), patternLength, flags, pe?.getPointer(this), status?.getPointer(this)) }

fun uregex_openUText(pattern: CPointer<*>?, flags: UInt, pe: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1068, "icuin.dll", "uregex_openUText").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(pattern), flags.toInt(), address(pe), address(status)).toCPointer<COpaque>()

fun uregex_openUText(pattern: CValuesRef<*>?, flags: UInt, pe: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_openUText(pattern?.getPointer(this), flags, pe?.getPointer(this), status?.getPointer(this)) }

fun uregex_openC(pattern: CPointer<*>?, flags: UInt, pe: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1069, "icuin.dll", "uregex_openC").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(pattern), flags.toInt(), address(pe), address(status)).toCPointer<COpaque>()

fun uregex_openC(pattern: CValuesRef<*>?, flags: UInt, pe: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_openC(pattern?.getPointer(this), flags, pe?.getPointer(this), status?.getPointer(this)) }

fun uregex_close(regexp: CPointer<*>?): Unit = proc(procs, 1070, "icuin.dll", "uregex_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(regexp))

fun uregex_close(regexp: CValuesRef<*>?): Unit = memScoped { uregex_close(regexp?.getPointer(this)) }

fun uregex_clone(regexp: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1071, "icuin.dll", "uregex_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(regexp), address(status)).toCPointer<COpaque>()

fun uregex_clone(regexp: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_clone(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_pattern(regexp: CPointer<*>?, patLength: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1072, "icuin.dll", "uregex_pattern").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(regexp), address(patLength), address(status)).toCPointer<COpaque>()

fun uregex_pattern(regexp: CValuesRef<*>?, patLength: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_pattern(regexp?.getPointer(this), patLength?.getPointer(this), status?.getPointer(this)) }

fun uregex_patternUText(regexp: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1073, "icuin.dll", "uregex_patternUText").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(regexp), address(status)).toCPointer<COpaque>()

fun uregex_patternUText(regexp: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_patternUText(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_flags(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1074, "icuin.dll", "uregex_flags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_flags(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_flags(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_setText(regexp: CPointer<*>?, text: CPointer<*>?, textLength: Int, status: CPointer<*>?): Unit = proc(procs, 1075, "icuin.dll", "uregex_setText").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(regexp), address(text), textLength, address(status))

fun uregex_setText(regexp: CValuesRef<*>?, text: CValuesRef<*>?, textLength: Int, status: CValuesRef<*>?): Unit = memScoped { uregex_setText(regexp?.getPointer(this), text?.getPointer(this), textLength, status?.getPointer(this)) }

fun uregex_setUText(regexp: CPointer<*>?, text: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1076, "icuin.dll", "uregex_setUText").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(regexp), address(text), address(status))

fun uregex_setUText(regexp: CValuesRef<*>?, text: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_setUText(regexp?.getPointer(this), text?.getPointer(this), status?.getPointer(this)) }

fun uregex_getText(regexp: CPointer<*>?, textLength: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1077, "icuin.dll", "uregex_getText").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(regexp), address(textLength), address(status)).toCPointer<COpaque>()

fun uregex_getText(regexp: CValuesRef<*>?, textLength: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_getText(regexp?.getPointer(this), textLength?.getPointer(this), status?.getPointer(this)) }

fun uregex_getUText(regexp: CPointer<*>?, dest: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1078, "icuin.dll", "uregex_getUText").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(regexp), address(dest), address(status)).toCPointer<COpaque>()

fun uregex_getUText(regexp: CValuesRef<*>?, dest: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_getUText(regexp?.getPointer(this), dest?.getPointer(this), status?.getPointer(this)) }

fun uregex_refreshUText(regexp: CPointer<*>?, text: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1079, "icuin.dll", "uregex_refreshUText").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(regexp), address(text), address(status))

fun uregex_refreshUText(regexp: CValuesRef<*>?, text: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_refreshUText(regexp?.getPointer(this), text?.getPointer(this), status?.getPointer(this)) }

fun uregex_matches(regexp: CPointer<*>?, startIndex: Int, status: CPointer<*>?): Byte = proc(procs, 1080, "icuin.dll", "uregex_matches").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_matches(regexp: CValuesRef<*>?, startIndex: Int, status: CValuesRef<*>?): Byte = memScoped { uregex_matches(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_matches64(regexp: CPointer<*>?, startIndex: Long, status: CPointer<*>?): Byte = proc(procs, 1081, "icuin.dll", "uregex_matches64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_matches64(regexp: CValuesRef<*>?, startIndex: Long, status: CValuesRef<*>?): Byte = memScoped { uregex_matches64(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_lookingAt(regexp: CPointer<*>?, startIndex: Int, status: CPointer<*>?): Byte = proc(procs, 1082, "icuin.dll", "uregex_lookingAt").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_lookingAt(regexp: CValuesRef<*>?, startIndex: Int, status: CValuesRef<*>?): Byte = memScoped { uregex_lookingAt(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_lookingAt64(regexp: CPointer<*>?, startIndex: Long, status: CPointer<*>?): Byte = proc(procs, 1083, "icuin.dll", "uregex_lookingAt64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_lookingAt64(regexp: CValuesRef<*>?, startIndex: Long, status: CValuesRef<*>?): Byte = memScoped { uregex_lookingAt64(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_find(regexp: CPointer<*>?, startIndex: Int, status: CPointer<*>?): Byte = proc(procs, 1084, "icuin.dll", "uregex_find").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_find(regexp: CValuesRef<*>?, startIndex: Int, status: CValuesRef<*>?): Byte = memScoped { uregex_find(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_find64(regexp: CPointer<*>?, startIndex: Long, status: CPointer<*>?): Byte = proc(procs, 1085, "icuin.dll", "uregex_find64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(regexp), startIndex, address(status)).toByte()

fun uregex_find64(regexp: CValuesRef<*>?, startIndex: Long, status: CValuesRef<*>?): Byte = memScoped { uregex_find64(regexp?.getPointer(this), startIndex, status?.getPointer(this)) }

fun uregex_findNext(regexp: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 1086, "icuin.dll", "uregex_findNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status)).toByte()

fun uregex_findNext(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { uregex_findNext(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_groupCount(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1087, "icuin.dll", "uregex_groupCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_groupCount(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_groupCount(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_groupNumberFromName(regexp: CPointer<*>?, groupName: CPointer<*>?, nameLength: Int, status: CPointer<*>?): Int = proc(procs, 1088, "icuin.dll", "uregex_groupNumberFromName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(regexp), address(groupName), nameLength, address(status))

fun uregex_groupNumberFromName(regexp: CValuesRef<*>?, groupName: CValuesRef<*>?, nameLength: Int, status: CValuesRef<*>?): Int = memScoped { uregex_groupNumberFromName(regexp?.getPointer(this), groupName?.getPointer(this), nameLength, status?.getPointer(this)) }

fun uregex_groupNumberFromCName(regexp: CPointer<*>?, groupName: CPointer<*>?, nameLength: Int, status: CPointer<*>?): Int = proc(procs, 1089, "icuin.dll", "uregex_groupNumberFromCName").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(regexp), address(groupName), nameLength, address(status))

fun uregex_groupNumberFromCName(regexp: CValuesRef<*>?, groupName: CValuesRef<*>?, nameLength: Int, status: CValuesRef<*>?): Int = memScoped { uregex_groupNumberFromCName(regexp?.getPointer(this), groupName?.getPointer(this), nameLength, status?.getPointer(this)) }

fun uregex_group(regexp: CPointer<*>?, groupNum: Int, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1090, "icuin.dll", "uregex_group").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(regexp), groupNum, address(dest), destCapacity, address(status))

fun uregex_group(regexp: CValuesRef<*>?, groupNum: Int, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uregex_group(regexp?.getPointer(this), groupNum, dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uregex_groupUText(regexp: CPointer<*>?, groupNum: Int, dest: CPointer<*>?, groupLength: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1091, "icuin.dll", "uregex_groupUText").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(regexp), groupNum, address(dest), address(groupLength), address(status)).toCPointer<COpaque>()

fun uregex_groupUText(regexp: CValuesRef<*>?, groupNum: Int, dest: CValuesRef<*>?, groupLength: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_groupUText(regexp?.getPointer(this), groupNum, dest?.getPointer(this), groupLength?.getPointer(this), status?.getPointer(this)) }

fun uregex_start(regexp: CPointer<*>?, groupNum: Int, status: CPointer<*>?): Int = proc(procs, 1092, "icuin.dll", "uregex_start").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regexp), groupNum, address(status))

fun uregex_start(regexp: CValuesRef<*>?, groupNum: Int, status: CValuesRef<*>?): Int = memScoped { uregex_start(regexp?.getPointer(this), groupNum, status?.getPointer(this)) }

fun uregex_start64(regexp: CPointer<*>?, groupNum: Int, status: CPointer<*>?): Long = proc(procs, 1093, "icuin.dll", "uregex_start64").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(regexp), groupNum, address(status))

fun uregex_start64(regexp: CValuesRef<*>?, groupNum: Int, status: CValuesRef<*>?): Long = memScoped { uregex_start64(regexp?.getPointer(this), groupNum, status?.getPointer(this)) }

fun uregex_end(regexp: CPointer<*>?, groupNum: Int, status: CPointer<*>?): Int = proc(procs, 1094, "icuin.dll", "uregex_end").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regexp), groupNum, address(status))

fun uregex_end(regexp: CValuesRef<*>?, groupNum: Int, status: CValuesRef<*>?): Int = memScoped { uregex_end(regexp?.getPointer(this), groupNum, status?.getPointer(this)) }

fun uregex_end64(regexp: CPointer<*>?, groupNum: Int, status: CPointer<*>?): Long = proc(procs, 1095, "icuin.dll", "uregex_end64").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(regexp), groupNum, address(status))

fun uregex_end64(regexp: CValuesRef<*>?, groupNum: Int, status: CValuesRef<*>?): Long = memScoped { uregex_end64(regexp?.getPointer(this), groupNum, status?.getPointer(this)) }

fun uregex_reset(regexp: CPointer<*>?, index: Int, status: CPointer<*>?): Unit = proc(procs, 1096, "icuin.dll", "uregex_reset").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(regexp), index, address(status))

fun uregex_reset(regexp: CValuesRef<*>?, index: Int, status: CValuesRef<*>?): Unit = memScoped { uregex_reset(regexp?.getPointer(this), index, status?.getPointer(this)) }

fun uregex_reset64(regexp: CPointer<*>?, index: Long, status: CPointer<*>?): Unit = proc(procs, 1097, "icuin.dll", "uregex_reset64").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(regexp), index, address(status))

fun uregex_reset64(regexp: CValuesRef<*>?, index: Long, status: CValuesRef<*>?): Unit = memScoped { uregex_reset64(regexp?.getPointer(this), index, status?.getPointer(this)) }

fun uregex_setRegion(regexp: CPointer<*>?, regionStart: Int, regionLimit: Int, status: CPointer<*>?): Unit = proc(procs, 1098, "icuin.dll", "uregex_setRegion").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(regexp), regionStart, regionLimit, address(status))

fun uregex_setRegion(regexp: CValuesRef<*>?, regionStart: Int, regionLimit: Int, status: CValuesRef<*>?): Unit = memScoped { uregex_setRegion(regexp?.getPointer(this), regionStart, regionLimit, status?.getPointer(this)) }

fun uregex_setRegion64(regexp: CPointer<*>?, regionStart: Long, regionLimit: Long, status: CPointer<*>?): Unit = proc(procs, 1099, "icuin.dll", "uregex_setRegion64").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), regionStart, regionLimit, address(status))

fun uregex_setRegion64(regexp: CValuesRef<*>?, regionStart: Long, regionLimit: Long, status: CValuesRef<*>?): Unit = memScoped { uregex_setRegion64(regexp?.getPointer(this), regionStart, regionLimit, status?.getPointer(this)) }

fun uregex_setRegionAndStart(regexp: CPointer<*>?, regionStart: Long, regionLimit: Long, startIndex: Long, status: CPointer<*>?): Unit = proc(procs, 1100, "icuin.dll", "uregex_setRegionAndStart").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(regexp), regionStart, regionLimit, startIndex, address(status))

fun uregex_setRegionAndStart(regexp: CValuesRef<*>?, regionStart: Long, regionLimit: Long, startIndex: Long, status: CValuesRef<*>?): Unit = memScoped { uregex_setRegionAndStart(regexp?.getPointer(this), regionStart, regionLimit, startIndex, status?.getPointer(this)) }

fun uregex_regionStart(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1101, "icuin.dll", "uregex_regionStart").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_regionStart(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_regionStart(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_regionStart64(regexp: CPointer<*>?, status: CPointer<*>?): Long = proc(procs, 1102, "icuin.dll", "uregex_regionStart64").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(regexp), address(status))

fun uregex_regionStart64(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Long = memScoped { uregex_regionStart64(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_regionEnd(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1103, "icuin.dll", "uregex_regionEnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_regionEnd(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_regionEnd(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_regionEnd64(regexp: CPointer<*>?, status: CPointer<*>?): Long = proc(procs, 1104, "icuin.dll", "uregex_regionEnd64").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(regexp), address(status))

fun uregex_regionEnd64(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Long = memScoped { uregex_regionEnd64(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_hasTransparentBounds(regexp: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 1105, "icuin.dll", "uregex_hasTransparentBounds").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status)).toByte()

fun uregex_hasTransparentBounds(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { uregex_hasTransparentBounds(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_useTransparentBounds(regexp: CPointer<*>?, b: Byte, status: CPointer<*>?): Unit = proc(procs, 1106, "icuin.dll", "uregex_useTransparentBounds").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(regexp), b.toInt(), address(status))

fun uregex_useTransparentBounds(regexp: CValuesRef<*>?, b: Byte, status: CValuesRef<*>?): Unit = memScoped { uregex_useTransparentBounds(regexp?.getPointer(this), b, status?.getPointer(this)) }

fun uregex_hasAnchoringBounds(regexp: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 1107, "icuin.dll", "uregex_hasAnchoringBounds").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status)).toByte()

fun uregex_hasAnchoringBounds(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { uregex_hasAnchoringBounds(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_useAnchoringBounds(regexp: CPointer<*>?, b: Byte, status: CPointer<*>?): Unit = proc(procs, 1108, "icuin.dll", "uregex_useAnchoringBounds").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(regexp), b.toInt(), address(status))

fun uregex_useAnchoringBounds(regexp: CValuesRef<*>?, b: Byte, status: CValuesRef<*>?): Unit = memScoped { uregex_useAnchoringBounds(regexp?.getPointer(this), b, status?.getPointer(this)) }

fun uregex_hitEnd(regexp: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 1109, "icuin.dll", "uregex_hitEnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status)).toByte()

fun uregex_hitEnd(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { uregex_hitEnd(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_requireEnd(regexp: CPointer<*>?, status: CPointer<*>?): Byte = proc(procs, 1110, "icuin.dll", "uregex_requireEnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status)).toByte()

fun uregex_requireEnd(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Byte = memScoped { uregex_requireEnd(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_replaceAll(regexp: CPointer<*>?, replacementText: CPointer<*>?, replacementLength: Int, destBuf: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1111, "icuin.dll", "uregex_replaceAll").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(regexp), address(replacementText), replacementLength, address(destBuf), destCapacity, address(status))

fun uregex_replaceAll(regexp: CValuesRef<*>?, replacementText: CValuesRef<*>?, replacementLength: Int, destBuf: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uregex_replaceAll(regexp?.getPointer(this), replacementText?.getPointer(this), replacementLength, destBuf?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uregex_replaceAllUText(regexp: CPointer<*>?, replacement: CPointer<*>?, dest: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1112, "icuin.dll", "uregex_replaceAllUText").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(regexp), address(replacement), address(dest), address(status)).toCPointer<COpaque>()

fun uregex_replaceAllUText(regexp: CValuesRef<*>?, replacement: CValuesRef<*>?, dest: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_replaceAllUText(regexp?.getPointer(this), replacement?.getPointer(this), dest?.getPointer(this), status?.getPointer(this)) }

fun uregex_replaceFirst(regexp: CPointer<*>?, replacementText: CPointer<*>?, replacementLength: Int, destBuf: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1113, "icuin.dll", "uregex_replaceFirst").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(regexp), address(replacementText), replacementLength, address(destBuf), destCapacity, address(status))

fun uregex_replaceFirst(regexp: CValuesRef<*>?, replacementText: CValuesRef<*>?, replacementLength: Int, destBuf: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uregex_replaceFirst(regexp?.getPointer(this), replacementText?.getPointer(this), replacementLength, destBuf?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uregex_replaceFirstUText(regexp: CPointer<*>?, replacement: CPointer<*>?, dest: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1114, "icuin.dll", "uregex_replaceFirstUText").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(regexp), address(replacement), address(dest), address(status)).toCPointer<COpaque>()

fun uregex_replaceFirstUText(regexp: CValuesRef<*>?, replacement: CValuesRef<*>?, dest: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_replaceFirstUText(regexp?.getPointer(this), replacement?.getPointer(this), dest?.getPointer(this), status?.getPointer(this)) }

fun uregex_appendReplacement(regexp: CPointer<*>?, replacementText: CPointer<*>?, replacementLength: Int, destBuf: CPointer<*>?, destCapacity: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1115, "icuin.dll", "uregex_appendReplacement").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(regexp), address(replacementText), replacementLength, address(destBuf), address(destCapacity), address(status))

fun uregex_appendReplacement(regexp: CValuesRef<*>?, replacementText: CValuesRef<*>?, replacementLength: Int, destBuf: CValuesRef<*>?, destCapacity: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_appendReplacement(regexp?.getPointer(this), replacementText?.getPointer(this), replacementLength, destBuf?.getPointer(this), destCapacity?.getPointer(this), status?.getPointer(this)) }

fun uregex_appendReplacementUText(regexp: CPointer<*>?, replacementText: CPointer<*>?, dest: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1116, "icuin.dll", "uregex_appendReplacementUText").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), address(replacementText), address(dest), address(status))

fun uregex_appendReplacementUText(regexp: CValuesRef<*>?, replacementText: CValuesRef<*>?, dest: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_appendReplacementUText(regexp?.getPointer(this), replacementText?.getPointer(this), dest?.getPointer(this), status?.getPointer(this)) }

fun uregex_appendTail(regexp: CPointer<*>?, destBuf: CPointer<*>?, destCapacity: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1117, "icuin.dll", "uregex_appendTail").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(regexp), address(destBuf), address(destCapacity), address(status))

fun uregex_appendTail(regexp: CValuesRef<*>?, destBuf: CValuesRef<*>?, destCapacity: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_appendTail(regexp?.getPointer(this), destBuf?.getPointer(this), destCapacity?.getPointer(this), status?.getPointer(this)) }

fun uregex_appendTailUText(regexp: CPointer<*>?, dest: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1118, "icuin.dll", "uregex_appendTailUText").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(regexp), address(dest), address(status)).toCPointer<COpaque>()

fun uregex_appendTailUText(regexp: CValuesRef<*>?, dest: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregex_appendTailUText(regexp?.getPointer(this), dest?.getPointer(this), status?.getPointer(this)) }

fun uregex_split(regexp: CPointer<*>?, destBuf: CPointer<*>?, destCapacity: Int, requiredCapacity: CPointer<*>?, destFields: CPointer<*>?, destFieldsCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1119, "icuin.dll", "uregex_split").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(regexp), address(destBuf), destCapacity, address(requiredCapacity), address(destFields), destFieldsCapacity, address(status))

fun uregex_split(regexp: CValuesRef<*>?, destBuf: CValuesRef<*>?, destCapacity: Int, requiredCapacity: CValuesRef<*>?, destFields: CValuesRef<*>?, destFieldsCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uregex_split(regexp?.getPointer(this), destBuf?.getPointer(this), destCapacity, requiredCapacity?.getPointer(this), destFields?.getPointer(this), destFieldsCapacity, status?.getPointer(this)) }

fun uregex_splitUText(regexp: CPointer<*>?, destFields: CPointer<*>?, destFieldsCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1120, "icuin.dll", "uregex_splitUText").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(regexp), address(destFields), destFieldsCapacity, address(status))

fun uregex_splitUText(regexp: CValuesRef<*>?, destFields: CValuesRef<*>?, destFieldsCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uregex_splitUText(regexp?.getPointer(this), destFields?.getPointer(this), destFieldsCapacity, status?.getPointer(this)) }

fun uregex_setTimeLimit(regexp: CPointer<*>?, limit: Int, status: CPointer<*>?): Unit = proc(procs, 1121, "icuin.dll", "uregex_setTimeLimit").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(regexp), limit, address(status))

fun uregex_setTimeLimit(regexp: CValuesRef<*>?, limit: Int, status: CValuesRef<*>?): Unit = memScoped { uregex_setTimeLimit(regexp?.getPointer(this), limit, status?.getPointer(this)) }

fun uregex_getTimeLimit(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1122, "icuin.dll", "uregex_getTimeLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_getTimeLimit(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_getTimeLimit(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_setStackLimit(regexp: CPointer<*>?, limit: Int, status: CPointer<*>?): Unit = proc(procs, 1123, "icuin.dll", "uregex_setStackLimit").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(regexp), limit, address(status))

fun uregex_setStackLimit(regexp: CValuesRef<*>?, limit: Int, status: CValuesRef<*>?): Unit = memScoped { uregex_setStackLimit(regexp?.getPointer(this), limit, status?.getPointer(this)) }

fun uregex_getStackLimit(regexp: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1124, "icuin.dll", "uregex_getStackLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(regexp), address(status))

fun uregex_getStackLimit(regexp: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uregex_getStackLimit(regexp?.getPointer(this), status?.getPointer(this)) }

fun uregex_setMatchCallback(regexp: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1125, "icuin.dll", "uregex_setMatchCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), address(callback), address(context), address(status))

fun uregex_setMatchCallback(regexp: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_setMatchCallback(regexp?.getPointer(this), callback?.getPointer(this), context?.getPointer(this), status?.getPointer(this)) }

fun uregex_getMatchCallback(regexp: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1126, "icuin.dll", "uregex_getMatchCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), address(callback), address(context), address(status))

fun uregex_getMatchCallback(regexp: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_getMatchCallback(regexp?.getPointer(this), callback?.getPointer(this), context?.getPointer(this), status?.getPointer(this)) }

fun uregex_setFindProgressCallback(regexp: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1127, "icuin.dll", "uregex_setFindProgressCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), address(callback), address(context), address(status))

fun uregex_setFindProgressCallback(regexp: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_setFindProgressCallback(regexp?.getPointer(this), callback?.getPointer(this), context?.getPointer(this), status?.getPointer(this)) }

fun uregex_getFindProgressCallback(regexp: CPointer<*>?, callback: CPointer<*>?, context: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1128, "icuin.dll", "uregex_getFindProgressCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(regexp), address(callback), address(context), address(status))

fun uregex_getFindProgressCallback(regexp: CValuesRef<*>?, callback: CValuesRef<*>?, context: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uregex_getFindProgressCallback(regexp?.getPointer(this), callback?.getPointer(this), context?.getPointer(this), status?.getPointer(this)) }

fun uregion_getRegionFromCode(regionCode: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1129, "icuin.dll", "uregion_getRegionFromCode").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(regionCode), address(status)).toCPointer<COpaque>()

fun uregion_getRegionFromCode(regionCode: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getRegionFromCode(regionCode?.getPointer(this), status?.getPointer(this)) }

fun uregion_getRegionFromNumericCode(code: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1130, "icuin.dll", "uregion_getRegionFromNumericCode").toCPointer<CFunction<(Int, Long) -> Long>>()!!(code, address(status)).toCPointer<COpaque>()

fun uregion_getRegionFromNumericCode(code: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getRegionFromNumericCode(code, status?.getPointer(this)) }

fun uregion_getAvailable(type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1131, "icuin.dll", "uregion_getAvailable").toCPointer<CFunction<(Int, Long) -> Long>>()!!(type, address(status)).toCPointer<COpaque>()

fun uregion_getAvailable(type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getAvailable(type, status?.getPointer(this)) }

fun uregion_areEqual(uregion: CPointer<*>?, otherRegion: CPointer<*>?): Byte = proc(procs, 1132, "icuin.dll", "uregion_areEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(uregion), address(otherRegion)).toByte()

fun uregion_areEqual(uregion: CValuesRef<*>?, otherRegion: CValuesRef<*>?): Byte = memScoped { uregion_areEqual(uregion?.getPointer(this), otherRegion?.getPointer(this)) }

fun uregion_getContainingRegion(uregion: CPointer<*>?): COpaquePointer? = proc(procs, 1133, "icuin.dll", "uregion_getContainingRegion").toCPointer<CFunction<(Long) -> Long>>()!!(address(uregion)).toCPointer<COpaque>()

fun uregion_getContainingRegion(uregion: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getContainingRegion(uregion?.getPointer(this)) }

fun uregion_getContainingRegionOfType(uregion: CPointer<*>?, type: Int): COpaquePointer? = proc(procs, 1134, "icuin.dll", "uregion_getContainingRegionOfType").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(uregion), type).toCPointer<COpaque>()

fun uregion_getContainingRegionOfType(uregion: CValuesRef<*>?, type: Int): COpaquePointer? = memScoped { uregion_getContainingRegionOfType(uregion?.getPointer(this), type) }

fun uregion_getContainedRegions(uregion: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1135, "icuin.dll", "uregion_getContainedRegions").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uregion), address(status)).toCPointer<COpaque>()

fun uregion_getContainedRegions(uregion: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getContainedRegions(uregion?.getPointer(this), status?.getPointer(this)) }

fun uregion_getContainedRegionsOfType(uregion: CPointer<*>?, type: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1136, "icuin.dll", "uregion_getContainedRegionsOfType").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(uregion), type, address(status)).toCPointer<COpaque>()

fun uregion_getContainedRegionsOfType(uregion: CValuesRef<*>?, type: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getContainedRegionsOfType(uregion?.getPointer(this), type, status?.getPointer(this)) }

fun uregion_contains(uregion: CPointer<*>?, otherRegion: CPointer<*>?): Byte = proc(procs, 1137, "icuin.dll", "uregion_contains").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(uregion), address(otherRegion)).toByte()

fun uregion_contains(uregion: CValuesRef<*>?, otherRegion: CValuesRef<*>?): Byte = memScoped { uregion_contains(uregion?.getPointer(this), otherRegion?.getPointer(this)) }

fun uregion_getPreferredValues(uregion: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1138, "icuin.dll", "uregion_getPreferredValues").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(uregion), address(status)).toCPointer<COpaque>()

fun uregion_getPreferredValues(uregion: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getPreferredValues(uregion?.getPointer(this), status?.getPointer(this)) }

fun uregion_getRegionCode(uregion: CPointer<*>?): COpaquePointer? = proc(procs, 1139, "icuin.dll", "uregion_getRegionCode").toCPointer<CFunction<(Long) -> Long>>()!!(address(uregion)).toCPointer<COpaque>()

fun uregion_getRegionCode(uregion: CValuesRef<*>?): COpaquePointer? = memScoped { uregion_getRegionCode(uregion?.getPointer(this)) }

fun uregion_getNumericCode(uregion: CPointer<*>?): Int = proc(procs, 1140, "icuin.dll", "uregion_getNumericCode").toCPointer<CFunction<(Long) -> Int>>()!!(address(uregion))

fun uregion_getNumericCode(uregion: CValuesRef<*>?): Int = memScoped { uregion_getNumericCode(uregion?.getPointer(this)) }

fun uregion_getType(uregion: CPointer<*>?): Int = proc(procs, 1141, "icuin.dll", "uregion_getType").toCPointer<CFunction<(Long) -> Int>>()!!(address(uregion))

fun uregion_getType(uregion: CValuesRef<*>?): Int = memScoped { uregion_getType(uregion?.getPointer(this)) }

fun ureldatefmt_open(locale: CPointer<*>?, nfToAdopt: CPointer<*>?, width: Int, capitalizationContext: Int, status: CPointer<*>?): COpaquePointer? = proc(procs, 1142, "icuin.dll", "ureldatefmt_open").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(address(locale), address(nfToAdopt), width, capitalizationContext, address(status)).toCPointer<COpaque>()

fun ureldatefmt_open(locale: CValuesRef<*>?, nfToAdopt: CValuesRef<*>?, width: Int, capitalizationContext: Int, status: CValuesRef<*>?): COpaquePointer? = memScoped { ureldatefmt_open(locale?.getPointer(this), nfToAdopt?.getPointer(this), width, capitalizationContext, status?.getPointer(this)) }

fun ureldatefmt_close(reldatefmt: CPointer<*>?): Unit = proc(procs, 1143, "icuin.dll", "ureldatefmt_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(reldatefmt))

fun ureldatefmt_close(reldatefmt: CValuesRef<*>?): Unit = memScoped { ureldatefmt_close(reldatefmt?.getPointer(this)) }

fun ureldatefmt_openResult(ec: CPointer<*>?): COpaquePointer? = proc(procs, 1144, "icu.dll", "ureldatefmt_openResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(ec)).toCPointer<COpaque>()

fun ureldatefmt_openResult(ec: CValuesRef<*>?): COpaquePointer? = memScoped { ureldatefmt_openResult(ec?.getPointer(this)) }

fun ureldatefmt_resultAsValue(ufrdt: CPointer<*>?, ec: CPointer<*>?): COpaquePointer? = proc(procs, 1145, "icu.dll", "ureldatefmt_resultAsValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ufrdt), address(ec)).toCPointer<COpaque>()

fun ureldatefmt_resultAsValue(ufrdt: CValuesRef<*>?, ec: CValuesRef<*>?): COpaquePointer? = memScoped { ureldatefmt_resultAsValue(ufrdt?.getPointer(this), ec?.getPointer(this)) }

fun ureldatefmt_closeResult(ufrdt: CPointer<*>?): Unit = proc(procs, 1146, "icu.dll", "ureldatefmt_closeResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ufrdt))

fun ureldatefmt_closeResult(ufrdt: CValuesRef<*>?): Unit = memScoped { ureldatefmt_closeResult(ufrdt?.getPointer(this)) }

fun ureldatefmt_formatNumeric(reldatefmt: CPointer<*>?, offset: Double, unit: Int, result: CPointer<*>?, resultCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1147, "icuin.dll", "ureldatefmt_formatNumeric").toCPointer<CFunction<(Long, Double, Int, Long, Int, Long) -> Int>>()!!(address(reldatefmt), offset, unit, address(result), resultCapacity, address(status))

fun ureldatefmt_formatNumeric(reldatefmt: CValuesRef<*>?, offset: Double, unit: Int, result: CValuesRef<*>?, resultCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ureldatefmt_formatNumeric(reldatefmt?.getPointer(this), offset, unit, result?.getPointer(this), resultCapacity, status?.getPointer(this)) }

fun ureldatefmt_formatNumericToResult(reldatefmt: CPointer<*>?, offset: Double, unit: Int, result: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1148, "icu.dll", "ureldatefmt_formatNumericToResult").toCPointer<CFunction<(Long, Double, Int, Long, Long) -> Unit>>()!!(address(reldatefmt), offset, unit, address(result), address(status))

fun ureldatefmt_formatNumericToResult(reldatefmt: CValuesRef<*>?, offset: Double, unit: Int, result: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ureldatefmt_formatNumericToResult(reldatefmt?.getPointer(this), offset, unit, result?.getPointer(this), status?.getPointer(this)) }

fun ureldatefmt_format(reldatefmt: CPointer<*>?, offset: Double, unit: Int, result: CPointer<*>?, resultCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1149, "icuin.dll", "ureldatefmt_format").toCPointer<CFunction<(Long, Double, Int, Long, Int, Long) -> Int>>()!!(address(reldatefmt), offset, unit, address(result), resultCapacity, address(status))

fun ureldatefmt_format(reldatefmt: CValuesRef<*>?, offset: Double, unit: Int, result: CValuesRef<*>?, resultCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ureldatefmt_format(reldatefmt?.getPointer(this), offset, unit, result?.getPointer(this), resultCapacity, status?.getPointer(this)) }

fun ureldatefmt_formatToResult(reldatefmt: CPointer<*>?, offset: Double, unit: Int, result: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1150, "icu.dll", "ureldatefmt_formatToResult").toCPointer<CFunction<(Long, Double, Int, Long, Long) -> Unit>>()!!(address(reldatefmt), offset, unit, address(result), address(status))

fun ureldatefmt_formatToResult(reldatefmt: CValuesRef<*>?, offset: Double, unit: Int, result: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { ureldatefmt_formatToResult(reldatefmt?.getPointer(this), offset, unit, result?.getPointer(this), status?.getPointer(this)) }

fun ureldatefmt_combineDateAndTime(reldatefmt: CPointer<*>?, relativeDateString: CPointer<*>?, relativeDateStringLen: Int, timeString: CPointer<*>?, timeStringLen: Int, result: CPointer<*>?, resultCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1151, "icuin.dll", "ureldatefmt_combineDateAndTime").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(reldatefmt), address(relativeDateString), relativeDateStringLen, address(timeString), timeStringLen, address(result), resultCapacity, address(status))

fun ureldatefmt_combineDateAndTime(reldatefmt: CValuesRef<*>?, relativeDateString: CValuesRef<*>?, relativeDateStringLen: Int, timeString: CValuesRef<*>?, timeStringLen: Int, result: CValuesRef<*>?, resultCapacity: Int, status: CValuesRef<*>?): Int = memScoped { ureldatefmt_combineDateAndTime(reldatefmt?.getPointer(this), relativeDateString?.getPointer(this), relativeDateStringLen, timeString?.getPointer(this), timeStringLen, result?.getPointer(this), resultCapacity, status?.getPointer(this)) }

fun usearch_open(pattern: CPointer<*>?, patternlength: Int, text: CPointer<*>?, textlength: Int, locale: CPointer<*>?, breakiter: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1152, "icuin.dll", "usearch_open").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Long>>()!!(address(pattern), patternlength, address(text), textlength, address(locale), address(breakiter), address(status)).toCPointer<COpaque>()

fun usearch_open(pattern: CValuesRef<*>?, patternlength: Int, text: CValuesRef<*>?, textlength: Int, locale: CValuesRef<*>?, breakiter: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_open(pattern?.getPointer(this), patternlength, text?.getPointer(this), textlength, locale?.getPointer(this), breakiter?.getPointer(this), status?.getPointer(this)) }

fun usearch_openFromCollator(pattern: CPointer<*>?, patternlength: Int, text: CPointer<*>?, textlength: Int, collator: CPointer<*>?, breakiter: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1153, "icuin.dll", "usearch_openFromCollator").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Long>>()!!(address(pattern), patternlength, address(text), textlength, address(collator), address(breakiter), address(status)).toCPointer<COpaque>()

fun usearch_openFromCollator(pattern: CValuesRef<*>?, patternlength: Int, text: CValuesRef<*>?, textlength: Int, collator: CValuesRef<*>?, breakiter: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_openFromCollator(pattern?.getPointer(this), patternlength, text?.getPointer(this), textlength, collator?.getPointer(this), breakiter?.getPointer(this), status?.getPointer(this)) }

fun usearch_close(searchiter: CPointer<*>?): Unit = proc(procs, 1154, "icuin.dll", "usearch_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(searchiter))

fun usearch_close(searchiter: CValuesRef<*>?): Unit = memScoped { usearch_close(searchiter?.getPointer(this)) }

fun usearch_setOffset(strsrch: CPointer<*>?, position: Int, status: CPointer<*>?): Unit = proc(procs, 1155, "icuin.dll", "usearch_setOffset").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(strsrch), position, address(status))

fun usearch_setOffset(strsrch: CValuesRef<*>?, position: Int, status: CValuesRef<*>?): Unit = memScoped { usearch_setOffset(strsrch?.getPointer(this), position, status?.getPointer(this)) }

fun usearch_getOffset(strsrch: CPointer<*>?): Int = proc(procs, 1156, "icuin.dll", "usearch_getOffset").toCPointer<CFunction<(Long) -> Int>>()!!(address(strsrch))

fun usearch_getOffset(strsrch: CValuesRef<*>?): Int = memScoped { usearch_getOffset(strsrch?.getPointer(this)) }

fun usearch_setAttribute(strsrch: CPointer<*>?, attribute: Int, value0: Int, status: CPointer<*>?): Unit = proc(procs, 1157, "icuin.dll", "usearch_setAttribute").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(strsrch), attribute, value0, address(status))

fun usearch_setAttribute(strsrch: CValuesRef<*>?, attribute: Int, value0: Int, status: CValuesRef<*>?): Unit = memScoped { usearch_setAttribute(strsrch?.getPointer(this), attribute, value0, status?.getPointer(this)) }

fun usearch_getAttribute(strsrch: CPointer<*>?, attribute: Int): Int = proc(procs, 1158, "icuin.dll", "usearch_getAttribute").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(strsrch), attribute)

fun usearch_getAttribute(strsrch: CValuesRef<*>?, attribute: Int): Int = memScoped { usearch_getAttribute(strsrch?.getPointer(this), attribute) }

fun usearch_getMatchedStart(strsrch: CPointer<*>?): Int = proc(procs, 1159, "icuin.dll", "usearch_getMatchedStart").toCPointer<CFunction<(Long) -> Int>>()!!(address(strsrch))

fun usearch_getMatchedStart(strsrch: CValuesRef<*>?): Int = memScoped { usearch_getMatchedStart(strsrch?.getPointer(this)) }

fun usearch_getMatchedLength(strsrch: CPointer<*>?): Int = proc(procs, 1160, "icuin.dll", "usearch_getMatchedLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(strsrch))

fun usearch_getMatchedLength(strsrch: CValuesRef<*>?): Int = memScoped { usearch_getMatchedLength(strsrch?.getPointer(this)) }

fun usearch_getMatchedText(strsrch: CPointer<*>?, result: CPointer<*>?, resultCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1161, "icuin.dll", "usearch_getMatchedText").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(strsrch), address(result), resultCapacity, address(status))

fun usearch_getMatchedText(strsrch: CValuesRef<*>?, result: CValuesRef<*>?, resultCapacity: Int, status: CValuesRef<*>?): Int = memScoped { usearch_getMatchedText(strsrch?.getPointer(this), result?.getPointer(this), resultCapacity, status?.getPointer(this)) }

fun usearch_setBreakIterator(strsrch: CPointer<*>?, breakiter: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1162, "icuin.dll", "usearch_setBreakIterator").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(strsrch), address(breakiter), address(status))

fun usearch_setBreakIterator(strsrch: CValuesRef<*>?, breakiter: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { usearch_setBreakIterator(strsrch?.getPointer(this), breakiter?.getPointer(this), status?.getPointer(this)) }

fun usearch_getBreakIterator(strsrch: CPointer<*>?): COpaquePointer? = proc(procs, 1163, "icuin.dll", "usearch_getBreakIterator").toCPointer<CFunction<(Long) -> Long>>()!!(address(strsrch)).toCPointer<COpaque>()

fun usearch_getBreakIterator(strsrch: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_getBreakIterator(strsrch?.getPointer(this)) }

fun usearch_setText(strsrch: CPointer<*>?, text: CPointer<*>?, textlength: Int, status: CPointer<*>?): Unit = proc(procs, 1164, "icuin.dll", "usearch_setText").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(strsrch), address(text), textlength, address(status))

fun usearch_setText(strsrch: CValuesRef<*>?, text: CValuesRef<*>?, textlength: Int, status: CValuesRef<*>?): Unit = memScoped { usearch_setText(strsrch?.getPointer(this), text?.getPointer(this), textlength, status?.getPointer(this)) }

fun usearch_getText(strsrch: CPointer<*>?, length: CPointer<*>?): COpaquePointer? = proc(procs, 1165, "icuin.dll", "usearch_getText").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(strsrch), address(length)).toCPointer<COpaque>()

fun usearch_getText(strsrch: CValuesRef<*>?, length: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_getText(strsrch?.getPointer(this), length?.getPointer(this)) }

fun usearch_getCollator(strsrch: CPointer<*>?): COpaquePointer? = proc(procs, 1166, "icuin.dll", "usearch_getCollator").toCPointer<CFunction<(Long) -> Long>>()!!(address(strsrch)).toCPointer<COpaque>()

fun usearch_getCollator(strsrch: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_getCollator(strsrch?.getPointer(this)) }

fun usearch_setCollator(strsrch: CPointer<*>?, collator: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1167, "icuin.dll", "usearch_setCollator").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(strsrch), address(collator), address(status))

fun usearch_setCollator(strsrch: CValuesRef<*>?, collator: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { usearch_setCollator(strsrch?.getPointer(this), collator?.getPointer(this), status?.getPointer(this)) }

fun usearch_setPattern(strsrch: CPointer<*>?, pattern: CPointer<*>?, patternlength: Int, status: CPointer<*>?): Unit = proc(procs, 1168, "icuin.dll", "usearch_setPattern").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(strsrch), address(pattern), patternlength, address(status))

fun usearch_setPattern(strsrch: CValuesRef<*>?, pattern: CValuesRef<*>?, patternlength: Int, status: CValuesRef<*>?): Unit = memScoped { usearch_setPattern(strsrch?.getPointer(this), pattern?.getPointer(this), patternlength, status?.getPointer(this)) }

fun usearch_getPattern(strsrch: CPointer<*>?, length: CPointer<*>?): COpaquePointer? = proc(procs, 1169, "icuin.dll", "usearch_getPattern").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(strsrch), address(length)).toCPointer<COpaque>()

fun usearch_getPattern(strsrch: CValuesRef<*>?, length: CValuesRef<*>?): COpaquePointer? = memScoped { usearch_getPattern(strsrch?.getPointer(this), length?.getPointer(this)) }

fun usearch_first(strsrch: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1170, "icuin.dll", "usearch_first").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(strsrch), address(status))

fun usearch_first(strsrch: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { usearch_first(strsrch?.getPointer(this), status?.getPointer(this)) }

fun usearch_following(strsrch: CPointer<*>?, position: Int, status: CPointer<*>?): Int = proc(procs, 1171, "icuin.dll", "usearch_following").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(strsrch), position, address(status))

fun usearch_following(strsrch: CValuesRef<*>?, position: Int, status: CValuesRef<*>?): Int = memScoped { usearch_following(strsrch?.getPointer(this), position, status?.getPointer(this)) }

fun usearch_last(strsrch: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1172, "icuin.dll", "usearch_last").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(strsrch), address(status))

fun usearch_last(strsrch: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { usearch_last(strsrch?.getPointer(this), status?.getPointer(this)) }

fun usearch_preceding(strsrch: CPointer<*>?, position: Int, status: CPointer<*>?): Int = proc(procs, 1173, "icuin.dll", "usearch_preceding").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(strsrch), position, address(status))

fun usearch_preceding(strsrch: CValuesRef<*>?, position: Int, status: CValuesRef<*>?): Int = memScoped { usearch_preceding(strsrch?.getPointer(this), position, status?.getPointer(this)) }

fun usearch_next(strsrch: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1174, "icuin.dll", "usearch_next").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(strsrch), address(status))

fun usearch_next(strsrch: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { usearch_next(strsrch?.getPointer(this), status?.getPointer(this)) }

fun usearch_previous(strsrch: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1175, "icuin.dll", "usearch_previous").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(strsrch), address(status))

fun usearch_previous(strsrch: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { usearch_previous(strsrch?.getPointer(this), status?.getPointer(this)) }

fun usearch_reset(strsrch: CPointer<*>?): Unit = proc(procs, 1176, "icuin.dll", "usearch_reset").toCPointer<CFunction<(Long) -> Unit>>()!!(address(strsrch))

fun usearch_reset(strsrch: CValuesRef<*>?): Unit = memScoped { usearch_reset(strsrch?.getPointer(this)) }

fun uspoof_open(status: CPointer<*>?): COpaquePointer? = proc(procs, 1177, "icuin.dll", "uspoof_open").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun uspoof_open(status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_open(status?.getPointer(this)) }

fun uspoof_openFromSerialized(data: CPointer<*>?, length: Int, pActualLength: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1178, "icuin.dll", "uspoof_openFromSerialized").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(data), length, address(pActualLength), address(pErrorCode)).toCPointer<COpaque>()

fun uspoof_openFromSerialized(data: CValuesRef<*>?, length: Int, pActualLength: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_openFromSerialized(data?.getPointer(this), length, pActualLength?.getPointer(this), pErrorCode?.getPointer(this)) }

fun uspoof_openFromSource(confusables: CPointer<*>?, confusablesLen: Int, confusablesWholeScript: CPointer<*>?, confusablesWholeScriptLen: Int, errType: CPointer<*>?, pe: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1179, "icuin.dll", "uspoof_openFromSource").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Long>>()!!(address(confusables), confusablesLen, address(confusablesWholeScript), confusablesWholeScriptLen, address(errType), address(pe), address(status)).toCPointer<COpaque>()

fun uspoof_openFromSource(confusables: CValuesRef<*>?, confusablesLen: Int, confusablesWholeScript: CValuesRef<*>?, confusablesWholeScriptLen: Int, errType: CValuesRef<*>?, pe: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_openFromSource(confusables?.getPointer(this), confusablesLen, confusablesWholeScript?.getPointer(this), confusablesWholeScriptLen, errType?.getPointer(this), pe?.getPointer(this), status?.getPointer(this)) }

fun uspoof_close(sc: CPointer<*>?): Unit = proc(procs, 1180, "icuin.dll", "uspoof_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(sc))

fun uspoof_close(sc: CValuesRef<*>?): Unit = memScoped { uspoof_close(sc?.getPointer(this)) }

fun uspoof_clone(sc: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1181, "icuin.dll", "uspoof_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(sc), address(status)).toCPointer<COpaque>()

fun uspoof_clone(sc: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_clone(sc?.getPointer(this), status?.getPointer(this)) }

fun uspoof_setChecks(sc: CPointer<*>?, checks: Int, status: CPointer<*>?): Unit = proc(procs, 1182, "icuin.dll", "uspoof_setChecks").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(sc), checks, address(status))

fun uspoof_setChecks(sc: CValuesRef<*>?, checks: Int, status: CValuesRef<*>?): Unit = memScoped { uspoof_setChecks(sc?.getPointer(this), checks, status?.getPointer(this)) }

fun uspoof_getChecks(sc: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1183, "icuin.dll", "uspoof_getChecks").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(sc), address(status))

fun uspoof_getChecks(sc: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_getChecks(sc?.getPointer(this), status?.getPointer(this)) }

fun uspoof_setRestrictionLevel(sc: CPointer<*>?, restrictionLevel: Int): Unit = proc(procs, 1184, "icuin.dll", "uspoof_setRestrictionLevel").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(sc), restrictionLevel)

fun uspoof_setRestrictionLevel(sc: CValuesRef<*>?, restrictionLevel: Int): Unit = memScoped { uspoof_setRestrictionLevel(sc?.getPointer(this), restrictionLevel) }

fun uspoof_getRestrictionLevel(sc: CPointer<*>?): Int = proc(procs, 1185, "icuin.dll", "uspoof_getRestrictionLevel").toCPointer<CFunction<(Long) -> Int>>()!!(address(sc))

fun uspoof_getRestrictionLevel(sc: CValuesRef<*>?): Int = memScoped { uspoof_getRestrictionLevel(sc?.getPointer(this)) }

fun uspoof_setAllowedLocales(sc: CPointer<*>?, localesList: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1186, "icuin.dll", "uspoof_setAllowedLocales").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(sc), address(localesList), address(status))

fun uspoof_setAllowedLocales(sc: CValuesRef<*>?, localesList: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uspoof_setAllowedLocales(sc?.getPointer(this), localesList?.getPointer(this), status?.getPointer(this)) }

fun uspoof_getAllowedLocales(sc: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1187, "icuin.dll", "uspoof_getAllowedLocales").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(sc), address(status)).toCPointer<COpaque>()

fun uspoof_getAllowedLocales(sc: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_getAllowedLocales(sc?.getPointer(this), status?.getPointer(this)) }

fun uspoof_setAllowedChars(sc: CPointer<*>?, chars: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1188, "icuin.dll", "uspoof_setAllowedChars").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(sc), address(chars), address(status))

fun uspoof_setAllowedChars(sc: CValuesRef<*>?, chars: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { uspoof_setAllowedChars(sc?.getPointer(this), chars?.getPointer(this), status?.getPointer(this)) }

fun uspoof_getAllowedChars(sc: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1189, "icuin.dll", "uspoof_getAllowedChars").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(sc), address(status)).toCPointer<COpaque>()

fun uspoof_getAllowedChars(sc: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_getAllowedChars(sc?.getPointer(this), status?.getPointer(this)) }

fun uspoof_check(sc: CPointer<*>?, id: CPointer<*>?, length: Int, position: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1190, "icuin.dll", "uspoof_check").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(sc), address(id), length, address(position), address(status))

fun uspoof_check(sc: CValuesRef<*>?, id: CValuesRef<*>?, length: Int, position: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_check(sc?.getPointer(this), id?.getPointer(this), length, position?.getPointer(this), status?.getPointer(this)) }

fun uspoof_checkUTF8(sc: CPointer<*>?, id: CPointer<*>?, length: Int, position: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1191, "icuin.dll", "uspoof_checkUTF8").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(sc), address(id), length, address(position), address(status))

fun uspoof_checkUTF8(sc: CValuesRef<*>?, id: CValuesRef<*>?, length: Int, position: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_checkUTF8(sc?.getPointer(this), id?.getPointer(this), length, position?.getPointer(this), status?.getPointer(this)) }

fun uspoof_check2(sc: CPointer<*>?, id: CPointer<*>?, length: Int, checkResult: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1192, "icuin.dll", "uspoof_check2").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(sc), address(id), length, address(checkResult), address(status))

fun uspoof_check2(sc: CValuesRef<*>?, id: CValuesRef<*>?, length: Int, checkResult: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_check2(sc?.getPointer(this), id?.getPointer(this), length, checkResult?.getPointer(this), status?.getPointer(this)) }

fun uspoof_check2UTF8(sc: CPointer<*>?, id: CPointer<*>?, length: Int, checkResult: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1193, "icuin.dll", "uspoof_check2UTF8").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(sc), address(id), length, address(checkResult), address(status))

fun uspoof_check2UTF8(sc: CValuesRef<*>?, id: CValuesRef<*>?, length: Int, checkResult: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_check2UTF8(sc?.getPointer(this), id?.getPointer(this), length, checkResult?.getPointer(this), status?.getPointer(this)) }

fun uspoof_openCheckResult(status: CPointer<*>?): COpaquePointer? = proc(procs, 1194, "icuin.dll", "uspoof_openCheckResult").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun uspoof_openCheckResult(status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_openCheckResult(status?.getPointer(this)) }

fun uspoof_closeCheckResult(checkResult: CPointer<*>?): Unit = proc(procs, 1195, "icuin.dll", "uspoof_closeCheckResult").toCPointer<CFunction<(Long) -> Unit>>()!!(address(checkResult))

fun uspoof_closeCheckResult(checkResult: CValuesRef<*>?): Unit = memScoped { uspoof_closeCheckResult(checkResult?.getPointer(this)) }

fun uspoof_getCheckResultChecks(checkResult: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1196, "icuin.dll", "uspoof_getCheckResultChecks").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(checkResult), address(status))

fun uspoof_getCheckResultChecks(checkResult: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_getCheckResultChecks(checkResult?.getPointer(this), status?.getPointer(this)) }

fun uspoof_getCheckResultRestrictionLevel(checkResult: CPointer<*>?, status: CPointer<*>?): Int = proc(procs, 1197, "icuin.dll", "uspoof_getCheckResultRestrictionLevel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(checkResult), address(status))

fun uspoof_getCheckResultRestrictionLevel(checkResult: CValuesRef<*>?, status: CValuesRef<*>?): Int = memScoped { uspoof_getCheckResultRestrictionLevel(checkResult?.getPointer(this), status?.getPointer(this)) }

fun uspoof_getCheckResultNumerics(checkResult: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1198, "icuin.dll", "uspoof_getCheckResultNumerics").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(checkResult), address(status)).toCPointer<COpaque>()

fun uspoof_getCheckResultNumerics(checkResult: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_getCheckResultNumerics(checkResult?.getPointer(this), status?.getPointer(this)) }

fun uspoof_areConfusable(sc: CPointer<*>?, id1: CPointer<*>?, length1: Int, id2: CPointer<*>?, length2: Int, status: CPointer<*>?): Int = proc(procs, 1199, "icuin.dll", "uspoof_areConfusable").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(sc), address(id1), length1, address(id2), length2, address(status))

fun uspoof_areConfusable(sc: CValuesRef<*>?, id1: CValuesRef<*>?, length1: Int, id2: CValuesRef<*>?, length2: Int, status: CValuesRef<*>?): Int = memScoped { uspoof_areConfusable(sc?.getPointer(this), id1?.getPointer(this), length1, id2?.getPointer(this), length2, status?.getPointer(this)) }

fun uspoof_areConfusableUTF8(sc: CPointer<*>?, id1: CPointer<*>?, length1: Int, id2: CPointer<*>?, length2: Int, status: CPointer<*>?): Int = proc(procs, 1200, "icuin.dll", "uspoof_areConfusableUTF8").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(sc), address(id1), length1, address(id2), length2, address(status))

fun uspoof_areConfusableUTF8(sc: CValuesRef<*>?, id1: CValuesRef<*>?, length1: Int, id2: CValuesRef<*>?, length2: Int, status: CValuesRef<*>?): Int = memScoped { uspoof_areConfusableUTF8(sc?.getPointer(this), id1?.getPointer(this), length1, id2?.getPointer(this), length2, status?.getPointer(this)) }

fun uspoof_getSkeleton(sc: CPointer<*>?, type: UInt, id: CPointer<*>?, length: Int, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1201, "icuin.dll", "uspoof_getSkeleton").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(sc), type.toInt(), address(id), length, address(dest), destCapacity, address(status))

fun uspoof_getSkeleton(sc: CValuesRef<*>?, type: UInt, id: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uspoof_getSkeleton(sc?.getPointer(this), type, id?.getPointer(this), length, dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uspoof_getSkeletonUTF8(sc: CPointer<*>?, type: UInt, id: CPointer<*>?, length: Int, dest: CPointer<*>?, destCapacity: Int, status: CPointer<*>?): Int = proc(procs, 1202, "icuin.dll", "uspoof_getSkeletonUTF8").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(sc), type.toInt(), address(id), length, address(dest), destCapacity, address(status))

fun uspoof_getSkeletonUTF8(sc: CValuesRef<*>?, type: UInt, id: CValuesRef<*>?, length: Int, dest: CValuesRef<*>?, destCapacity: Int, status: CValuesRef<*>?): Int = memScoped { uspoof_getSkeletonUTF8(sc?.getPointer(this), type, id?.getPointer(this), length, dest?.getPointer(this), destCapacity, status?.getPointer(this)) }

fun uspoof_getInclusionSet(status: CPointer<*>?): COpaquePointer? = proc(procs, 1203, "icuin.dll", "uspoof_getInclusionSet").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun uspoof_getInclusionSet(status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_getInclusionSet(status?.getPointer(this)) }

fun uspoof_getRecommendedSet(status: CPointer<*>?): COpaquePointer? = proc(procs, 1204, "icuin.dll", "uspoof_getRecommendedSet").toCPointer<CFunction<(Long) -> Long>>()!!(address(status)).toCPointer<COpaque>()

fun uspoof_getRecommendedSet(status: CValuesRef<*>?): COpaquePointer? = memScoped { uspoof_getRecommendedSet(status?.getPointer(this)) }

fun uspoof_serialize(sc: CPointer<*>?, data: CPointer<*>?, capacity: Int, status: CPointer<*>?): Int = proc(procs, 1205, "icuin.dll", "uspoof_serialize").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(sc), address(data), capacity, address(status))

fun uspoof_serialize(sc: CValuesRef<*>?, data: CValuesRef<*>?, capacity: Int, status: CValuesRef<*>?): Int = memScoped { uspoof_serialize(sc?.getPointer(this), data?.getPointer(this), capacity, status?.getPointer(this)) }

fun utmscale_getTimeScaleValue(timeScale: Int, value0: Int, status: CPointer<*>?): Long = proc(procs, 1206, "icuin.dll", "utmscale_getTimeScaleValue").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(timeScale, value0, address(status))

fun utmscale_getTimeScaleValue(timeScale: Int, value0: Int, status: CValuesRef<*>?): Long = memScoped { utmscale_getTimeScaleValue(timeScale, value0, status?.getPointer(this)) }

fun utmscale_fromInt64(otherTime: Long, timeScale: Int, status: CPointer<*>?): Long = proc(procs, 1207, "icuin.dll", "utmscale_fromInt64").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(otherTime, timeScale, address(status))

fun utmscale_fromInt64(otherTime: Long, timeScale: Int, status: CValuesRef<*>?): Long = memScoped { utmscale_fromInt64(otherTime, timeScale, status?.getPointer(this)) }

fun utmscale_toInt64(universalTime: Long, timeScale: Int, status: CPointer<*>?): Long = proc(procs, 1208, "icuin.dll", "utmscale_toInt64").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(universalTime, timeScale, address(status))

fun utmscale_toInt64(universalTime: Long, timeScale: Int, status: CValuesRef<*>?): Long = memScoped { utmscale_toInt64(universalTime, timeScale, status?.getPointer(this)) }

fun utrans_openU(id: CPointer<*>?, idLength: Int, dir: Int, rules: CPointer<*>?, rulesLength: Int, parseError: CPointer<*>?, pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1209, "icuin.dll", "utrans_openU").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Long>>()!!(address(id), idLength, dir, address(rules), rulesLength, address(parseError), address(pErrorCode)).toCPointer<COpaque>()

fun utrans_openU(id: CValuesRef<*>?, idLength: Int, dir: Int, rules: CValuesRef<*>?, rulesLength: Int, parseError: CValuesRef<*>?, pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_openU(id?.getPointer(this), idLength, dir, rules?.getPointer(this), rulesLength, parseError?.getPointer(this), pErrorCode?.getPointer(this)) }

fun utrans_openInverse(trans: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1210, "icuin.dll", "utrans_openInverse").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(trans), address(status)).toCPointer<COpaque>()

fun utrans_openInverse(trans: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_openInverse(trans?.getPointer(this), status?.getPointer(this)) }

fun utrans_clone(trans: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1211, "icuin.dll", "utrans_clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(trans), address(status)).toCPointer<COpaque>()

fun utrans_clone(trans: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_clone(trans?.getPointer(this), status?.getPointer(this)) }

fun utrans_close(trans: CPointer<*>?): Unit = proc(procs, 1212, "icuin.dll", "utrans_close").toCPointer<CFunction<(Long) -> Unit>>()!!(address(trans))

fun utrans_close(trans: CValuesRef<*>?): Unit = memScoped { utrans_close(trans?.getPointer(this)) }

fun utrans_getUnicodeID(trans: CPointer<*>?, resultLength: CPointer<*>?): COpaquePointer? = proc(procs, 1213, "icuin.dll", "utrans_getUnicodeID").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(trans), address(resultLength)).toCPointer<COpaque>()

fun utrans_getUnicodeID(trans: CValuesRef<*>?, resultLength: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_getUnicodeID(trans?.getPointer(this), resultLength?.getPointer(this)) }

fun utrans_register(adoptedTrans: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1214, "icuin.dll", "utrans_register").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(adoptedTrans), address(status))

fun utrans_register(adoptedTrans: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { utrans_register(adoptedTrans?.getPointer(this), status?.getPointer(this)) }

fun utrans_unregisterID(id: CPointer<*>?, idLength: Int): Unit = proc(procs, 1215, "icuin.dll", "utrans_unregisterID").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(id), idLength)

fun utrans_unregisterID(id: CValuesRef<*>?, idLength: Int): Unit = memScoped { utrans_unregisterID(id?.getPointer(this), idLength) }

fun utrans_setFilter(trans: CPointer<*>?, filterPattern: CPointer<*>?, filterPatternLen: Int, status: CPointer<*>?): Unit = proc(procs, 1216, "icuin.dll", "utrans_setFilter").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(trans), address(filterPattern), filterPatternLen, address(status))

fun utrans_setFilter(trans: CValuesRef<*>?, filterPattern: CValuesRef<*>?, filterPatternLen: Int, status: CValuesRef<*>?): Unit = memScoped { utrans_setFilter(trans?.getPointer(this), filterPattern?.getPointer(this), filterPatternLen, status?.getPointer(this)) }

fun utrans_countAvailableIDs(): Int = proc(procs, 1217, "icuin.dll", "utrans_countAvailableIDs").toCPointer<CFunction<() -> Int>>()!!()

fun utrans_openIDs(pErrorCode: CPointer<*>?): COpaquePointer? = proc(procs, 1218, "icuin.dll", "utrans_openIDs").toCPointer<CFunction<(Long) -> Long>>()!!(address(pErrorCode)).toCPointer<COpaque>()

fun utrans_openIDs(pErrorCode: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_openIDs(pErrorCode?.getPointer(this)) }

fun utrans_trans(trans: CPointer<*>?, rep: CPointer<*>?, repFunc: CPointer<*>?, start: Int, limit: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1219, "icuin.dll", "utrans_trans").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Unit>>()!!(address(trans), address(rep), address(repFunc), start, address(limit), address(status))

fun utrans_trans(trans: CValuesRef<*>?, rep: CValuesRef<*>?, repFunc: CValuesRef<*>?, start: Int, limit: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { utrans_trans(trans?.getPointer(this), rep?.getPointer(this), repFunc?.getPointer(this), start, limit?.getPointer(this), status?.getPointer(this)) }

fun utrans_transIncremental(trans: CPointer<*>?, rep: CPointer<*>?, repFunc: CPointer<*>?, pos: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1220, "icuin.dll", "utrans_transIncremental").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(trans), address(rep), address(repFunc), address(pos), address(status))

fun utrans_transIncremental(trans: CValuesRef<*>?, rep: CValuesRef<*>?, repFunc: CValuesRef<*>?, pos: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { utrans_transIncremental(trans?.getPointer(this), rep?.getPointer(this), repFunc?.getPointer(this), pos?.getPointer(this), status?.getPointer(this)) }

fun utrans_transUChars(trans: CPointer<*>?, text: CPointer<*>?, textLength: CPointer<*>?, textCapacity: Int, start: Int, limit: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1221, "icuin.dll", "utrans_transUChars").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Unit>>()!!(address(trans), address(text), address(textLength), textCapacity, start, address(limit), address(status))

fun utrans_transUChars(trans: CValuesRef<*>?, text: CValuesRef<*>?, textLength: CValuesRef<*>?, textCapacity: Int, start: Int, limit: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { utrans_transUChars(trans?.getPointer(this), text?.getPointer(this), textLength?.getPointer(this), textCapacity, start, limit?.getPointer(this), status?.getPointer(this)) }

fun utrans_transIncrementalUChars(trans: CPointer<*>?, text: CPointer<*>?, textLength: CPointer<*>?, textCapacity: Int, pos: CPointer<*>?, status: CPointer<*>?): Unit = proc(procs, 1222, "icuin.dll", "utrans_transIncrementalUChars").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Unit>>()!!(address(trans), address(text), address(textLength), textCapacity, address(pos), address(status))

fun utrans_transIncrementalUChars(trans: CValuesRef<*>?, text: CValuesRef<*>?, textLength: CValuesRef<*>?, textCapacity: Int, pos: CValuesRef<*>?, status: CValuesRef<*>?): Unit = memScoped { utrans_transIncrementalUChars(trans?.getPointer(this), text?.getPointer(this), textLength?.getPointer(this), textCapacity, pos?.getPointer(this), status?.getPointer(this)) }

fun utrans_toRules(trans: CPointer<*>?, escapeUnprintable: Byte, result: CPointer<*>?, resultLength: Int, status: CPointer<*>?): Int = proc(procs, 1223, "icuin.dll", "utrans_toRules").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(trans), escapeUnprintable.toInt(), address(result), resultLength, address(status))

fun utrans_toRules(trans: CValuesRef<*>?, escapeUnprintable: Byte, result: CValuesRef<*>?, resultLength: Int, status: CValuesRef<*>?): Int = memScoped { utrans_toRules(trans?.getPointer(this), escapeUnprintable, result?.getPointer(this), resultLength, status?.getPointer(this)) }

fun utrans_getSourceSet(trans: CPointer<*>?, ignoreFilter: Byte, fillIn: CPointer<*>?, status: CPointer<*>?): COpaquePointer? = proc(procs, 1224, "icuin.dll", "utrans_getSourceSet").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(trans), ignoreFilter.toInt(), address(fillIn), address(status)).toCPointer<COpaque>()

fun utrans_getSourceSet(trans: CValuesRef<*>?, ignoreFilter: Byte, fillIn: CValuesRef<*>?, status: CValuesRef<*>?): COpaquePointer? = memScoped { utrans_getSourceSet(trans?.getPointer(this), ignoreFilter, fillIn?.getPointer(this), status?.getPointer(this)) }

fun GetDistanceOfClosestLanguageInList(pszLanguage: CPointer<*>?, pszLanguagesList: CPointer<*>?, wchListDelimiter: UShort, pClosestDistance: CPointer<*>?): Int = proc(procs, 1225, "bcp47mrm.dll", "GetDistanceOfClosestLanguageInList").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pszLanguage), address(pszLanguagesList), wchListDelimiter.toInt(), address(pClosestDistance))

fun GetDistanceOfClosestLanguageInList(pszLanguage: CValuesRef<*>?, pszLanguagesList: CValuesRef<*>?, wchListDelimiter: UShort, pClosestDistance: CValuesRef<*>?): Int = memScoped { GetDistanceOfClosestLanguageInList(pszLanguage?.getPointer(this), pszLanguagesList?.getPointer(this), wchListDelimiter, pClosestDistance?.getPointer(this)) }

fun IsWellFormedTag(pszTag: CPointer<*>?): UByte = proc(procs, 1226, "bcp47mrm.dll", "IsWellFormedTag").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszTag)).toUByte()

fun IsWellFormedTag(pszTag: CValuesRef<*>?): UByte = memScoped { IsWellFormedTag(pszTag?.getPointer(this)) }

fun GetCalendarSupportedDateRange(Calendar: UInt, lpCalMinDateTime: CPointer<*>?, lpCalMaxDateTime: CPointer<*>?): Int = proc(procs, 1227, "KERNEL32.dll", "GetCalendarSupportedDateRange").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Calendar.toInt(), address(lpCalMinDateTime), address(lpCalMaxDateTime))

fun GetCalendarSupportedDateRange(Calendar: UInt, lpCalMinDateTime: CValuesRef<*>?, lpCalMaxDateTime: CValuesRef<*>?): Int = memScoped { GetCalendarSupportedDateRange(Calendar, lpCalMinDateTime?.getPointer(this), lpCalMaxDateTime?.getPointer(this)) }

fun GetCalendarDateFormatEx(lpszLocale: CPointer<*>?, dwFlags: UInt, lpCalDateTime: CPointer<*>?, lpFormat: CPointer<*>?, lpDateStr: CPointer<*>?, cchDate: Int): Int = proc(procs, 1228, "KERNEL32.dll", "GetCalendarDateFormatEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(lpszLocale), dwFlags.toInt(), address(lpCalDateTime), address(lpFormat), address(lpDateStr), cchDate)

fun GetCalendarDateFormatEx(lpszLocale: CValuesRef<*>?, dwFlags: UInt, lpCalDateTime: CValuesRef<*>?, lpFormat: CValuesRef<*>?, lpDateStr: CValuesRef<*>?, cchDate: Int): Int = memScoped { GetCalendarDateFormatEx(lpszLocale?.getPointer(this), dwFlags, lpCalDateTime?.getPointer(this), lpFormat?.getPointer(this), lpDateStr?.getPointer(this), cchDate) }

fun ConvertSystemTimeToCalDateTime(lpSysTime: CPointer<*>?, calId: UInt, lpCalDateTime: CPointer<*>?): Int = proc(procs, 1229, "KERNEL32.dll", "ConvertSystemTimeToCalDateTime").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpSysTime), calId.toInt(), address(lpCalDateTime))

fun ConvertSystemTimeToCalDateTime(lpSysTime: CValuesRef<*>?, calId: UInt, lpCalDateTime: CValuesRef<*>?): Int = memScoped { ConvertSystemTimeToCalDateTime(lpSysTime?.getPointer(this), calId, lpCalDateTime?.getPointer(this)) }

fun UpdateCalendarDayOfWeek(lpCalDateTime: CPointer<*>?): Int = proc(procs, 1230, "KERNEL32.dll", "UpdateCalendarDayOfWeek").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpCalDateTime))

fun UpdateCalendarDayOfWeek(lpCalDateTime: CValuesRef<*>?): Int = memScoped { UpdateCalendarDayOfWeek(lpCalDateTime?.getPointer(this)) }

fun AdjustCalendarDate(lpCalDateTime: CPointer<*>?, calUnit: Int, amount: Int): Int = proc(procs, 1231, "KERNEL32.dll", "AdjustCalendarDate").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpCalDateTime), calUnit, amount)

fun AdjustCalendarDate(lpCalDateTime: CValuesRef<*>?, calUnit: Int, amount: Int): Int = memScoped { AdjustCalendarDate(lpCalDateTime?.getPointer(this), calUnit, amount) }

fun ConvertCalDateTimeToSystemTime(lpCalDateTime: CPointer<*>?, lpSysTime: CPointer<*>?): Int = proc(procs, 1232, "KERNEL32.dll", "ConvertCalDateTimeToSystemTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpCalDateTime), address(lpSysTime))

fun ConvertCalDateTimeToSystemTime(lpCalDateTime: CValuesRef<*>?, lpSysTime: CValuesRef<*>?): Int = memScoped { ConvertCalDateTimeToSystemTime(lpCalDateTime?.getPointer(this), lpSysTime?.getPointer(this)) }

fun IsCalendarLeapYear(calId: UInt, year: UInt, era: UInt): Int = proc(procs, 1233, "KERNEL32.dll", "IsCalendarLeapYear").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(calId.toInt(), year.toInt(), era.toInt())

fun FindStringOrdinal(dwFindStringOrdinalFlags: UInt, lpStringSource: CPointer<*>?, cchSource: Int, lpStringValue: CPointer<*>?, cchValue: Int, bIgnoreCase: Int): Int = proc(procs, 1234, "KERNEL32.dll", "FindStringOrdinal").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int) -> Int>>()!!(dwFindStringOrdinalFlags.toInt(), address(lpStringSource), cchSource, address(lpStringValue), cchValue, bIgnoreCase)

fun FindStringOrdinal(dwFindStringOrdinalFlags: UInt, lpStringSource: CValuesRef<*>?, cchSource: Int, lpStringValue: CValuesRef<*>?, cchValue: Int, bIgnoreCase: Int): Int = memScoped { FindStringOrdinal(dwFindStringOrdinalFlags, lpStringSource?.getPointer(this), cchSource, lpStringValue?.getPointer(this), cchValue, bIgnoreCase) }

fun lstrcmpA(lpString1: CPointer<*>?, lpString2: CPointer<*>?): Int = proc(procs, 1235, "KERNEL32.dll", "lstrcmpA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpString1), address(lpString2))

fun lstrcmpA(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): Int = memScoped { lstrcmpA(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcmpW(lpString1: CPointer<*>?, lpString2: CPointer<*>?): Int = proc(procs, 1236, "KERNEL32.dll", "lstrcmpW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpString1), address(lpString2))

fun lstrcmpW(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): Int = memScoped { lstrcmpW(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcmpiA(lpString1: CPointer<*>?, lpString2: CPointer<*>?): Int = proc(procs, 1237, "KERNEL32.dll", "lstrcmpiA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpString1), address(lpString2))

fun lstrcmpiA(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): Int = memScoped { lstrcmpiA(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcmpiW(lpString1: CPointer<*>?, lpString2: CPointer<*>?): Int = proc(procs, 1238, "KERNEL32.dll", "lstrcmpiW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpString1), address(lpString2))

fun lstrcmpiW(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): Int = memScoped { lstrcmpiW(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcpynA(lpString1: CPointer<*>?, lpString2: CPointer<*>?, iMaxLength: Int): COpaquePointer? = proc(procs, 1239, "KERNEL32.dll", "lstrcpynA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpString1), address(lpString2), iMaxLength).toCPointer<COpaque>()

fun lstrcpynA(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?, iMaxLength: Int): COpaquePointer? = memScoped { lstrcpynA(lpString1?.getPointer(this), lpString2?.getPointer(this), iMaxLength) }

fun lstrcpynW(lpString1: CPointer<*>?, lpString2: CPointer<*>?, iMaxLength: Int): COpaquePointer? = proc(procs, 1240, "KERNEL32.dll", "lstrcpynW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpString1), address(lpString2), iMaxLength).toCPointer<COpaque>()

fun lstrcpynW(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?, iMaxLength: Int): COpaquePointer? = memScoped { lstrcpynW(lpString1?.getPointer(this), lpString2?.getPointer(this), iMaxLength) }

fun lstrcpyA(lpString1: CPointer<*>?, lpString2: CPointer<*>?): COpaquePointer? = proc(procs, 1241, "KERNEL32.dll", "lstrcpyA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpString1), address(lpString2)).toCPointer<COpaque>()

fun lstrcpyA(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): COpaquePointer? = memScoped { lstrcpyA(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcpyW(lpString1: CPointer<*>?, lpString2: CPointer<*>?): COpaquePointer? = proc(procs, 1242, "KERNEL32.dll", "lstrcpyW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpString1), address(lpString2)).toCPointer<COpaque>()

fun lstrcpyW(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): COpaquePointer? = memScoped { lstrcpyW(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcatA(lpString1: CPointer<*>?, lpString2: CPointer<*>?): COpaquePointer? = proc(procs, 1243, "KERNEL32.dll", "lstrcatA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpString1), address(lpString2)).toCPointer<COpaque>()

fun lstrcatA(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): COpaquePointer? = memScoped { lstrcatA(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrcatW(lpString1: CPointer<*>?, lpString2: CPointer<*>?): COpaquePointer? = proc(procs, 1244, "KERNEL32.dll", "lstrcatW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpString1), address(lpString2)).toCPointer<COpaque>()

fun lstrcatW(lpString1: CValuesRef<*>?, lpString2: CValuesRef<*>?): COpaquePointer? = memScoped { lstrcatW(lpString1?.getPointer(this), lpString2?.getPointer(this)) }

fun lstrlenA(lpString: CPointer<*>?): Int = proc(procs, 1245, "KERNEL32.dll", "lstrlenA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString))

fun lstrlenA(lpString: CValuesRef<*>?): Int = memScoped { lstrlenA(lpString?.getPointer(this)) }

fun lstrlenW(lpString: CPointer<*>?): Int = proc(procs, 1246, "KERNEL32.dll", "lstrlenW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString))

fun lstrlenW(lpString: CValuesRef<*>?): Int = memScoped { lstrlenW(lpString?.getPointer(this)) }

fun IsTextUnicode(lpv: CPointer<*>?, iSize: Int, lpiResult: CPointer<*>?): Int = proc(procs, 1247, "ADVAPI32.dll", "IsTextUnicode").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpv), iSize, address(lpiResult))

fun IsTextUnicode(lpv: CValuesRef<*>?, iSize: Int, lpiResult: CValuesRef<*>?): Int = memScoped { IsTextUnicode(lpv?.getPointer(this), iSize, lpiResult?.getPointer(this)) }

class CALDATETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var CalId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Era: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Year: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Month: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Day: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DayOfWeek: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Hour: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Minute: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Second: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Tick: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias CALDATETIME_DATEUNIT = Int

const val EraUnit: Int = 0

const val YearUnit: Int = 1

const val MonthUnit: Int = 2

const val WeekUnit: Int = 3

const val DayUnit: Int = 4

const val HourUnit: Int = 5

const val MinuteUnit: Int = 6

const val SecondUnit: Int = 7

const val TickUnit: Int = 8

class CHARSETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var ciCharset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ciACP: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val fs: FONTSIGNATURE get() = memberAt(8L)
}

val CMLangConvertCharset: CValue<GUID> get() = guidOf(0xd66d6f99u, 0xcdaau, 0x11d0u, 0xb82200c04fc9b31fuL)

val CMLangString: CValue<GUID> get() = guidOf(0xc04d65cfu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)

val CMultiLanguage: CValue<GUID> get() = guidOf(0x275c23e2u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)

typealias COMPARESTRING_RESULT = Int

const val CSTR_LESS_THAN: Int = 1

const val CSTR_EQUAL: Int = 2

const val CSTR_GREATER_THAN: Int = 3

typealias COMPARE_STRING_FLAGS = UInt

const val LINGUISTIC_IGNORECASE: UInt = 0x10u

const val LINGUISTIC_IGNOREDIACRITIC: UInt = 0x20u

const val NORM_IGNORECASE: UInt = 0x1u

const val NORM_IGNOREKANATYPE: UInt = 0x10000u

const val NORM_IGNORENONSPACE: UInt = 0x2u

const val NORM_IGNORESYMBOLS: UInt = 0x4u

const val NORM_IGNOREWIDTH: UInt = 0x20000u

const val NORM_LINGUISTIC_CASING: UInt = 0x8000000u

const val SORT_DIGITSASNUMBERS: UInt = 0x8u

const val SORT_STRINGSORT: UInt = 0x1000u

typealias CORRECTIVE_ACTION = Int

const val CORRECTIVE_ACTION_NONE: Int = 0

const val CORRECTIVE_ACTION_GET_SUGGESTIONS: Int = 1

const val CORRECTIVE_ACTION_REPLACE: Int = 2

const val CORRECTIVE_ACTION_DELETE: Int = 3

class CPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var MaxCharSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DefaultChar: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val LeadByte: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

class CPINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    var MaxCharSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DefaultChar: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val LeadByte: CPointer<UByteVar> get() = arrayMemberAt(6L)
    var UnicodeDefaultChar: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var CodePage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val CodePageName: CPointer<ByteVar> get() = arrayMemberAt(24L)
}

class CPINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 4)

    var MaxCharSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DefaultChar: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val LeadByte: CPointer<UByteVar> get() = arrayMemberAt(6L)
    var UnicodeDefaultChar: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var CodePage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val CodePageName: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class CURRENCYFMTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NumDigits: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LeadingZero: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Grouping: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpDecimalSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpThousandSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NegativeOrder: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PositiveOrder: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpCurrencySymbol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CURRENCYFMTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NumDigits: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LeadingZero: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Grouping: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpDecimalSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpThousandSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NegativeOrder: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PositiveOrder: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpCurrencySymbol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DetectEncodingInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var nLangID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nCodePage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nDocPercent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var nConfidence: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class ENUMTEXTMETRICA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(488, 4)

    val etmNewTextMetricEx: NEWTEXTMETRICEXA get() = memberAt(0L)
    val etmAxesList: windows.win32.graphics.gdi.AXESLISTA get() = memberAt(96L)
}

class ENUMTEXTMETRICW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(748, 4)

    val etmNewTextMetricEx: NEWTEXTMETRICEXW get() = memberAt(0L)
    val etmAxesList: windows.win32.graphics.gdi.AXESLISTW get() = memberAt(100L)
}

typealias ENUM_DATE_FORMATS_FLAGS = UInt

const val DATE_SHORTDATE: UInt = 0x1u

const val DATE_LONGDATE: UInt = 0x2u

const val DATE_YEARMONTH: UInt = 0x8u

const val DATE_MONTHDAY: UInt = 0x80u

const val DATE_AUTOLAYOUT: UInt = 0x40u

const val DATE_LTRREADING: UInt = 0x10u

const val DATE_RTLREADING: UInt = 0x20u

const val DATE_USE_ALT_CALENDAR: UInt = 0x4u

typealias ENUM_SYSTEM_CODE_PAGES_FLAGS = UInt

const val CP_INSTALLED: UInt = 0x1u

const val CP_SUPPORTED: UInt = 0x2u

typealias ENUM_SYSTEM_LANGUAGE_GROUPS_FLAGS = UInt

const val LGRPID_INSTALLED: UInt = 0x1u

const val LGRPID_SUPPORTED: UInt = 0x2u

class FILEMUIINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFileType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val pChecksum: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val pServiceChecksum: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var dwLanguageNameOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwTypeIDMainSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwTypeIDMainOffset: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwTypeNameMainOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwTypeIDMUISize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwTypeIDMUIOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwTypeNameMUIOffset: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val abBuffer: CPointer<UByteVar> get() = arrayMemberAt(72L)
}

typealias FOLD_STRING_MAP_FLAGS = UInt

const val MAP_COMPOSITE: UInt = 0x40u

const val MAP_EXPAND_LIGATURES: UInt = 0x2000u

const val MAP_FOLDCZONE: UInt = 0x10u

const val MAP_FOLDDIGITS: UInt = 0x80u

const val MAP_PRECOMPOSED: UInt = 0x20u

class FONTSIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val fsUsb: CPointer<UIntVar> get() = arrayMemberAt(0L)
    val fsCsb: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class GOFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var du: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dv: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias HSAVEDUILANGUAGES = COpaquePointer?

private fun abiIComprehensiveSpellCheckProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComprehensiveSpellCheckProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ComprehensiveCheck(text: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIComprehensiveSpellCheckProvider_3(ptr, text, value0))
    fun ComprehensiveCheck(text: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { ComprehensiveCheck(text?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc58f8deu, 0x8e94u, 0x479eu, 0x971770c42c4ad2c3uL)
    }
}

interface IComprehensiveSpellCheckProviderImpl {
    fun ComprehensiveCheck(text: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc58f8deu, 0x8e94u, 0x479eu, 0x971770c42c4ad2c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc58f8deu, 0x8e94u, 0x479eu, 0x971770c42c4ad2c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComprehensiveSpellCheckProviderImpl).ComprehensiveCheck(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnumCodePage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumCodePage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumCodePage_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumCodePage_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumCodePage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumCodePage_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumCodePage_4(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumCodePage_5(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumCodePage_6(ptr, celt))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x275c23e3u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)
    }
}

interface IEnumCodePageImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x275c23e3u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x275c23e3u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumCodePageImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumCodePageImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumCodePageImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumCodePageImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumRfc1766_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumRfc1766_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRfc1766_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRfc1766_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumRfc1766(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumRfc1766_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumRfc1766_4(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumRfc1766_5(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumRfc1766_6(ptr, celt))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dc39d1du, 0xc030u, 0x11d0u, 0xb81b00c04fc9b31fuL)
    }
}

interface IEnumRfc1766Impl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dc39d1du, 0xc030u, 0x11d0u, 0xb81b00c04fc9b31fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3dc39d1du, 0xc030u, 0x11d0u, 0xb81b00c04fc9b31fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRfc1766Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRfc1766Impl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRfc1766Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRfc1766Impl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumScript_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumScript_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumScript_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumScript_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumScript(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumScript_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumScript_4(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumScript_5(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumScript_6(ptr, celt))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae5f1430u, 0x388bu, 0x11d2u, 0x838000c04f8f5da1uL)
    }
}

interface IEnumScriptImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae5f1430u, 0x388bu, 0x11d2u, 0x838000c04f8f5da1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae5f1430u, 0x388bu, 0x11d2u, 0x838000c04f8f5da1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumScriptImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumScriptImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumScriptImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumScriptImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumSpellingError_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSpellingError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(value0: CPointer<*>?): Int = checkHresult(abiIEnumSpellingError_3(ptr, value0))
    fun Next(value0: CValuesRef<*>?): Int = memScoped { Next(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803e3bd4u, 0x2828u, 0x4410u, 0x8290418d1d73c762uL)
    }
}

interface IEnumSpellingErrorImpl {
    fun Next(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803e3bd4u, 0x2828u, 0x4410u, 0x8290418d1d73c762uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x803e3bd4u, 0x2828u, 0x4410u, 0x8290418d1d73c762uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSpellingErrorImpl).Next(a0) } },
            ))
        }
    }
}

private fun abiIMLangCodePages_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLangCodePages_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4))

private fun abiIMLangCodePages_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMLangCodePages_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IMLangCodePages(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCharCodePages(chSrc: UShort, pdwCodePages: CPointer<*>?): Int = checkHresult(abiIMLangCodePages_3(ptr, chSrc, pdwCodePages))
    fun GetCharCodePages(chSrc: UShort, pdwCodePages: CValuesRef<*>?): Int = memScoped { GetCharCodePages(chSrc, pdwCodePages?.getPointer(this)) }
    fun GetStrCodePages(pszSrc: CPointer<*>?, cchSrc: Int, dwPriorityCodePages: UInt, pdwCodePages: CPointer<*>?, pcchCodePages: CPointer<*>?): Int = checkHresult(abiIMLangCodePages_4(ptr, pszSrc, cchSrc, dwPriorityCodePages, pdwCodePages, pcchCodePages))
    fun GetStrCodePages(pszSrc: CValuesRef<*>?, cchSrc: Int, dwPriorityCodePages: UInt, pdwCodePages: CValuesRef<*>?, pcchCodePages: CValuesRef<*>?): Int = memScoped { GetStrCodePages(pszSrc?.getPointer(this), cchSrc, dwPriorityCodePages, pdwCodePages?.getPointer(this), pcchCodePages?.getPointer(this)) }
    fun CodePageToCodePages(uCodePage: UInt, pdwCodePages: CPointer<*>?): Int = checkHresult(abiIMLangCodePages_5(ptr, uCodePage, pdwCodePages))
    fun CodePageToCodePages(uCodePage: UInt, pdwCodePages: CValuesRef<*>?): Int = memScoped { CodePageToCodePages(uCodePage, pdwCodePages?.getPointer(this)) }
    fun CodePagesToCodePage(dwCodePages: UInt, uDefaultCodePage: UInt, puCodePage: CPointer<*>?): Int = checkHresult(abiIMLangCodePages_6(ptr, dwCodePages, uDefaultCodePage, puCodePage))
    fun CodePagesToCodePage(dwCodePages: UInt, uDefaultCodePage: UInt, puCodePage: CValuesRef<*>?): Int = memScoped { CodePagesToCodePage(dwCodePages, uDefaultCodePage, puCodePage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359f3443u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangCodePagesImpl {
    fun GetCharCodePages(chSrc: UShort, pdwCodePages: COpaquePointer?): Int
    fun GetStrCodePages(pszSrc: COpaquePointer?, cchSrc: Int, dwPriorityCodePages: UInt, pdwCodePages: COpaquePointer?, pcchCodePages: COpaquePointer?): Int
    fun CodePageToCodePages(uCodePage: UInt, pdwCodePages: COpaquePointer?): Int
    fun CodePagesToCodePage(dwCodePages: UInt, uDefaultCodePage: UInt, puCodePage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359f3443u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x359f3443u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IMLangCodePagesImpl).GetCharCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangCodePagesImpl).GetStrCodePages(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLangCodePagesImpl).CodePageToCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLangCodePagesImpl).CodePagesToCodePage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMLangConvertCharset_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIMLangConvertCharset_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangConvertCharset_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangConvertCharset_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangConvertCharset_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMLangConvertCharset_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMLangConvertCharset_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IMLangConvertCharset(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt): Int = checkHresult(abiIMLangConvertCharset_3(ptr, uiSrcCodePage, uiDstCodePage, dwProperty))
    fun GetSourceCodePage(puiSrcCodePage: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_4(ptr, puiSrcCodePage))
    fun GetSourceCodePage(puiSrcCodePage: CValuesRef<*>?): Int = memScoped { GetSourceCodePage(puiSrcCodePage?.getPointer(this)) }
    fun GetDestinationCodePage(puiDstCodePage: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_5(ptr, puiDstCodePage))
    fun GetDestinationCodePage(puiDstCodePage: CValuesRef<*>?): Int = memScoped { GetDestinationCodePage(puiDstCodePage?.getPointer(this)) }
    fun GetProperty(pdwProperty: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_6(ptr, pdwProperty))
    fun GetProperty(pdwProperty: CValuesRef<*>?): Int = memScoped { GetProperty(pdwProperty?.getPointer(this)) }
    fun DoConversion(pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_7(ptr, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun DoConversion(pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { DoConversion(pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun DoConversionToUnicode(pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_8(ptr, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun DoConversionToUnicode(pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { DoConversionToUnicode(pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun DoConversionFromUnicode(pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMLangConvertCharset_9(ptr, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun DoConversionFromUnicode(pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { DoConversionFromUnicode(pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd66d6f98u, 0xcdaau, 0x11d0u, 0xb82200c04fc9b31fuL)
    }
}

interface IMLangConvertCharsetImpl {
    fun Initialize(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt): Int
    fun GetSourceCodePage(puiSrcCodePage: COpaquePointer?): Int
    fun GetDestinationCodePage(puiDstCodePage: COpaquePointer?): Int
    fun GetProperty(pdwProperty: COpaquePointer?): Int
    fun DoConversion(pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun DoConversionToUnicode(pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun DoConversionFromUnicode(pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd66d6f98u, 0xcdaau, 0x11d0u, 0xb82200c04fc9b31fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd66d6f98u, 0xcdaau, 0x11d0u, 0xb82200c04fc9b31fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMLangConvertCharsetImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).GetSourceCodePage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).GetDestinationCodePage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).GetProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).DoConversion(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).DoConversionToUnicode(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangConvertCharsetImpl).DoConversionFromUnicode(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMLangFontLink_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMLangFontLink_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMLangFontLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangFontLink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMLangFontLink(ptr: COpaquePointer) : IMLangCodePages(ptr) {
    fun GetFontCodePages(hDC: CPointer<*>?, hFont: CPointer<*>?, pdwCodePages: CPointer<*>?): Int = checkHresult(abiIMLangFontLink_7(ptr, hDC, hFont, pdwCodePages))
    fun GetFontCodePages(hDC: CValuesRef<*>?, hFont: CValuesRef<*>?, pdwCodePages: CValuesRef<*>?): Int = memScoped { GetFontCodePages(hDC?.getPointer(this), hFont?.getPointer(this), pdwCodePages?.getPointer(this)) }
    fun MapFont(hDC: CPointer<*>?, dwCodePages: UInt, hSrcFont: CPointer<*>?, phDestFont: CPointer<*>?): Int = checkHresult(abiIMLangFontLink_8(ptr, hDC, dwCodePages, hSrcFont, phDestFont))
    fun MapFont(hDC: CValuesRef<*>?, dwCodePages: UInt, hSrcFont: CValuesRef<*>?, phDestFont: CValuesRef<*>?): Int = memScoped { MapFont(hDC?.getPointer(this), dwCodePages, hSrcFont?.getPointer(this), phDestFont?.getPointer(this)) }
    fun ReleaseFont(hFont: CPointer<*>?): Int = checkHresult(abiIMLangFontLink_9(ptr, hFont))
    fun ReleaseFont(hFont: CValuesRef<*>?): Int = memScoped { ReleaseFont(hFont?.getPointer(this)) }
    fun ResetFontMapping(): Int = checkHresult(abiIMLangFontLink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359f3441u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangFontLinkImpl : IMLangCodePagesImpl {
    fun GetFontCodePages(hDC: COpaquePointer?, hFont: COpaquePointer?, pdwCodePages: COpaquePointer?): Int
    fun MapFont(hDC: COpaquePointer?, dwCodePages: UInt, hSrcFont: COpaquePointer?, phDestFont: COpaquePointer?): Int
    fun ReleaseFont(hFont: COpaquePointer?): Int
    fun ResetFontMapping(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359f3441u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x359f3441u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL), guidOf(0x359f3443u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).GetCharCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).GetStrCodePages(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).CodePageToCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).CodePagesToCodePage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).GetFontCodePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).MapFont(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).ReleaseFont(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMLangFontLinkImpl).ResetFontMapping() } },
            ))
        }
    }
}

private fun abiIMLangFontLink2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMLangFontLink2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangFontLink2_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMLangFontLink2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UShort, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMLangFontLink2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMLangFontLink2_12(self: COpaquePointer?, a0: UByte, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIMLangFontLink2_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMLangFontLink2(ptr: COpaquePointer) : IMLangCodePages(ptr) {
    fun GetFontCodePages(hDC: CPointer<*>?, hFont: CPointer<*>?, pdwCodePages: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_7(ptr, hDC, hFont, pdwCodePages))
    fun GetFontCodePages(hDC: CValuesRef<*>?, hFont: CValuesRef<*>?, pdwCodePages: CValuesRef<*>?): Int = memScoped { GetFontCodePages(hDC?.getPointer(this), hFont?.getPointer(this), pdwCodePages?.getPointer(this)) }
    fun ReleaseFont(hFont: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_8(ptr, hFont))
    fun ReleaseFont(hFont: CValuesRef<*>?): Int = memScoped { ReleaseFont(hFont?.getPointer(this)) }
    fun ResetFontMapping(): Int = checkHresult(abiIMLangFontLink2_9(ptr))
    fun MapFont(hDC: CPointer<*>?, dwCodePages: UInt, chSrc: UShort, pFont: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_10(ptr, hDC, dwCodePages, chSrc, pFont))
    fun MapFont(hDC: CValuesRef<*>?, dwCodePages: UInt, chSrc: UShort, pFont: CValuesRef<*>?): Int = memScoped { MapFont(hDC?.getPointer(this), dwCodePages, chSrc, pFont?.getPointer(this)) }
    fun GetFontUnicodeRanges(hDC: CPointer<*>?, puiRanges: CPointer<*>?, pUranges: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_11(ptr, hDC, puiRanges, pUranges))
    fun GetFontUnicodeRanges(hDC: CValuesRef<*>?, puiRanges: CValuesRef<*>?, pUranges: CValuesRef<*>?): Int = memScoped { GetFontUnicodeRanges(hDC?.getPointer(this), puiRanges?.getPointer(this), pUranges?.getPointer(this)) }
    fun GetScriptFontInfo(sid: UByte, dwFlags: UInt, puiFonts: CPointer<*>?, pScriptFont: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_12(ptr, sid, dwFlags, puiFonts, pScriptFont))
    fun GetScriptFontInfo(sid: UByte, dwFlags: UInt, puiFonts: CValuesRef<*>?, pScriptFont: CValuesRef<*>?): Int = memScoped { GetScriptFontInfo(sid, dwFlags, puiFonts?.getPointer(this), pScriptFont?.getPointer(this)) }
    fun CodePageToScriptID(uiCodePage: UInt, pSid: CPointer<*>?): Int = checkHresult(abiIMLangFontLink2_13(ptr, uiCodePage, pSid))
    fun CodePageToScriptID(uiCodePage: UInt, pSid: CValuesRef<*>?): Int = memScoped { CodePageToScriptID(uiCodePage, pSid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccfc162u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)
    }
}

interface IMLangFontLink2Impl : IMLangCodePagesImpl {
    fun GetFontCodePages(hDC: COpaquePointer?, hFont: COpaquePointer?, pdwCodePages: COpaquePointer?): Int
    fun ReleaseFont(hFont: COpaquePointer?): Int
    fun ResetFontMapping(): Int
    fun MapFont(hDC: COpaquePointer?, dwCodePages: UInt, chSrc: UShort, pFont: COpaquePointer?): Int
    fun GetFontUnicodeRanges(hDC: COpaquePointer?, puiRanges: COpaquePointer?, pUranges: COpaquePointer?): Int
    fun GetScriptFontInfo(sid: UByte, dwFlags: UInt, puiFonts: COpaquePointer?, pScriptFont: COpaquePointer?): Int
    fun CodePageToScriptID(uiCodePage: UInt, pSid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccfc162u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdccfc162u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL), guidOf(0x359f3443u, 0xbd4au, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).GetCharCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).GetStrCodePages(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).CodePageToCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).CodePagesToCodePage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).GetFontCodePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).ReleaseFont(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).ResetFontMapping() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UShort, a3: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).MapFont(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).GetFontUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).GetScriptFontInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMLangFontLink2Impl).CodePageToScriptID(a0, a1) } },
            ))
        }
    }
}

private fun abiIMLangLineBreakConsole_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5), address(a6))

private fun abiIMLangLineBreakConsole_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3, address(a4), address(a5))

private fun abiIMLangLineBreakConsole_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, a4, address(a5), address(a6))

open class IMLangLineBreakConsole(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BreakLineML(pSrcMLStr: CPointer<*>?, lSrcPos: Int, lSrcLen: Int, cMinColumns: Int, cMaxColumns: Int, plLineLen: CPointer<*>?, plSkipLen: CPointer<*>?): Int = checkHresult(abiIMLangLineBreakConsole_3(ptr, pSrcMLStr, lSrcPos, lSrcLen, cMinColumns, cMaxColumns, plLineLen, plSkipLen))
    fun BreakLineML(pSrcMLStr: CValuesRef<*>?, lSrcPos: Int, lSrcLen: Int, cMinColumns: Int, cMaxColumns: Int, plLineLen: CValuesRef<*>?, plSkipLen: CValuesRef<*>?): Int = memScoped { BreakLineML(pSrcMLStr?.getPointer(this), lSrcPos, lSrcLen, cMinColumns, cMaxColumns, plLineLen?.getPointer(this), plSkipLen?.getPointer(this)) }
    fun BreakLineW(locale: UInt, pszSrc: CPointer<*>?, cchSrc: Int, cMaxColumns: Int, pcchLine: CPointer<*>?, pcchSkip: CPointer<*>?): Int = checkHresult(abiIMLangLineBreakConsole_4(ptr, locale, pszSrc, cchSrc, cMaxColumns, pcchLine, pcchSkip))
    fun BreakLineW(locale: UInt, pszSrc: CValuesRef<*>?, cchSrc: Int, cMaxColumns: Int, pcchLine: CValuesRef<*>?, pcchSkip: CValuesRef<*>?): Int = memScoped { BreakLineW(locale, pszSrc?.getPointer(this), cchSrc, cMaxColumns, pcchLine?.getPointer(this), pcchSkip?.getPointer(this)) }
    fun BreakLineA(locale: UInt, uCodePage: UInt, pszSrc: CPointer<*>?, cchSrc: Int, cMaxColumns: Int, pcchLine: CPointer<*>?, pcchSkip: CPointer<*>?): Int = checkHresult(abiIMLangLineBreakConsole_5(ptr, locale, uCodePage, pszSrc, cchSrc, cMaxColumns, pcchLine, pcchSkip))
    fun BreakLineA(locale: UInt, uCodePage: UInt, pszSrc: CValuesRef<*>?, cchSrc: Int, cMaxColumns: Int, pcchLine: CValuesRef<*>?, pcchSkip: CValuesRef<*>?): Int = memScoped { BreakLineA(locale, uCodePage, pszSrc?.getPointer(this), cchSrc, cMaxColumns, pcchLine?.getPointer(this), pcchSkip?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5be2ee1u, 0xbfd7u, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangLineBreakConsoleImpl {
    fun BreakLineML(pSrcMLStr: COpaquePointer?, lSrcPos: Int, lSrcLen: Int, cMinColumns: Int, cMaxColumns: Int, plLineLen: COpaquePointer?, plSkipLen: COpaquePointer?): Int
    fun BreakLineW(locale: UInt, pszSrc: COpaquePointer?, cchSrc: Int, cMaxColumns: Int, pcchLine: COpaquePointer?, pcchSkip: COpaquePointer?): Int
    fun BreakLineA(locale: UInt, uCodePage: UInt, pszSrc: COpaquePointer?, cchSrc: Int, cMaxColumns: Int, pcchLine: COpaquePointer?, pcchSkip: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5be2ee1u, 0xbfd7u, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5be2ee1u, 0xbfd7u, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMLangLineBreakConsoleImpl).BreakLineML(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMLangLineBreakConsoleImpl).BreakLineW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMLangLineBreakConsoleImpl).BreakLineA(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIMLangString_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMLangString_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMLangString_5(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(self), a0, a1, address(a2), a3, a4)

private fun abiIMLangString_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

open class IMLangString(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Sync(fNoAccess: Int): Int = checkHresult(abiIMLangString_3(ptr, fNoAccess))
    fun GetLength(plLen: CPointer<*>?): Int = checkHresult(abiIMLangString_4(ptr, plLen))
    fun GetLength(plLen: CValuesRef<*>?): Int = memScoped { GetLength(plLen?.getPointer(this)) }
    fun SetMLStr(lDestPos: Int, lDestLen: Int, pSrcMLStr: CPointer<*>?, lSrcPos: Int, lSrcLen: Int): Int = checkHresult(abiIMLangString_5(ptr, lDestPos, lDestLen, pSrcMLStr, lSrcPos, lSrcLen))
    fun SetMLStr(lDestPos: Int, lDestLen: Int, pSrcMLStr: CValuesRef<*>?, lSrcPos: Int, lSrcLen: Int): Int = memScoped { SetMLStr(lDestPos, lDestLen, pSrcMLStr?.getPointer(this), lSrcPos, lSrcLen) }
    fun GetMLStr(lSrcPos: Int, lSrcLen: Int, pUnkOuter: CPointer<*>?, dwClsContext: UInt, piid: CPointer<*>?, ppDestMLStr: CPointer<*>?, plDestPos: CPointer<*>?, plDestLen: CPointer<*>?): Int = checkHresult(abiIMLangString_6(ptr, lSrcPos, lSrcLen, pUnkOuter, dwClsContext, piid, ppDestMLStr, plDestPos, plDestLen))
    fun GetMLStr(lSrcPos: Int, lSrcLen: Int, pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, piid: CValuesRef<*>?, ppDestMLStr: CValuesRef<*>?, plDestPos: CValuesRef<*>?, plDestLen: CValuesRef<*>?): Int = memScoped { GetMLStr(lSrcPos, lSrcLen, pUnkOuter?.getPointer(this), dwClsContext, piid?.getPointer(this), ppDestMLStr?.getPointer(this), plDestPos?.getPointer(this), plDestLen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65ceu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangStringImpl {
    fun Sync(fNoAccess: Int): Int
    fun GetLength(plLen: COpaquePointer?): Int
    fun SetMLStr(lDestPos: Int, lDestLen: Int, pSrcMLStr: COpaquePointer?, lSrcPos: Int, lSrcLen: Int): Int
    fun GetMLStr(lSrcPos: Int, lSrcLen: Int, pUnkOuter: COpaquePointer?, dwClsContext: UInt, piid: COpaquePointer?, ppDestMLStr: COpaquePointer?, plDestPos: COpaquePointer?, plDestLen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65ceu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc04d65ceu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMLangStringImpl).Sync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangStringImpl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IMLangStringImpl).SetMLStr(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMLangStringImpl).GetMLStr(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIMLangStringAStr_7(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), a4, address(a5), address(a6))

private fun abiIMLangStringAStr_8(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIMLangStringAStr_9(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4), a5, address(a6), address(a7))

private fun abiIMLangStringAStr_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIMLangStringAStr_11(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: UInt, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt(), a4, address(a5), address(a6), address(a7), address(a8))

private fun abiIMLangStringAStr_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIMLangStringAStr_13(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

private fun abiIMLangStringAStr_14(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

open class IMLangStringAStr(ptr: COpaquePointer) : IMLangString(ptr) {
    fun SetAStr(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pszSrc: CPointer<*>?, cchSrc: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_7(ptr, lDestPos, lDestLen, uCodePage, pszSrc, cchSrc, pcchActual, plActualLen))
    fun SetAStr(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pszSrc: CValuesRef<*>?, cchSrc: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { SetAStr(lDestPos, lDestLen, uCodePage, pszSrc?.getPointer(this), cchSrc, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun SetStrBufA(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pSrcBuf: CPointer<*>?, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_8(ptr, lDestPos, lDestLen, uCodePage, pSrcBuf, pcchActual, plActualLen))
    fun SetStrBufA(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pSrcBuf: CValuesRef<*>?, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { SetStrBufA(lDestPos, lDestLen, uCodePage, pSrcBuf?.getPointer(this), pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun GetAStr(lSrcPos: Int, lSrcLen: Int, uCodePageIn: UInt, puCodePageOut: CPointer<*>?, pszDest: CPointer<*>?, cchDest: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_9(ptr, lSrcPos, lSrcLen, uCodePageIn, puCodePageOut, pszDest, cchDest, pcchActual, plActualLen))
    fun GetAStr(lSrcPos: Int, lSrcLen: Int, uCodePageIn: UInt, puCodePageOut: CValuesRef<*>?, pszDest: CValuesRef<*>?, cchDest: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { GetAStr(lSrcPos, lSrcLen, uCodePageIn, puCodePageOut?.getPointer(this), pszDest?.getPointer(this), cchDest, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun GetStrBufA(lSrcPos: Int, lSrcMaxLen: Int, puDestCodePage: CPointer<*>?, ppDestBuf: CPointer<*>?, plDestLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_10(ptr, lSrcPos, lSrcMaxLen, puDestCodePage, ppDestBuf, plDestLen))
    fun GetStrBufA(lSrcPos: Int, lSrcMaxLen: Int, puDestCodePage: CValuesRef<*>?, ppDestBuf: CValuesRef<*>?, plDestLen: CValuesRef<*>?): Int = memScoped { GetStrBufA(lSrcPos, lSrcMaxLen, puDestCodePage?.getPointer(this), ppDestBuf?.getPointer(this), plDestLen?.getPointer(this)) }
    fun LockAStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, uCodePageIn: UInt, cchRequest: Int, puCodePageOut: CPointer<*>?, ppszDest: CPointer<*>?, pcchDest: CPointer<*>?, plDestLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_11(ptr, lSrcPos, lSrcLen, lFlags, uCodePageIn, cchRequest, puCodePageOut, ppszDest, pcchDest, plDestLen))
    fun LockAStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, uCodePageIn: UInt, cchRequest: Int, puCodePageOut: CValuesRef<*>?, ppszDest: CValuesRef<*>?, pcchDest: CValuesRef<*>?, plDestLen: CValuesRef<*>?): Int = memScoped { LockAStr(lSrcPos, lSrcLen, lFlags, uCodePageIn, cchRequest, puCodePageOut?.getPointer(this), ppszDest?.getPointer(this), pcchDest?.getPointer(this), plDestLen?.getPointer(this)) }
    fun UnlockAStr(pszSrc: CPointer<*>?, cchSrc: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_12(ptr, pszSrc, cchSrc, pcchActual, plActualLen))
    fun UnlockAStr(pszSrc: CValuesRef<*>?, cchSrc: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { UnlockAStr(pszSrc?.getPointer(this), cchSrc, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun SetLocale(lDestPos: Int, lDestLen: Int, locale: UInt): Int = checkHresult(abiIMLangStringAStr_13(ptr, lDestPos, lDestLen, locale))
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: CPointer<*>?, plLocalePos: CPointer<*>?, plLocaleLen: CPointer<*>?): Int = checkHresult(abiIMLangStringAStr_14(ptr, lSrcPos, lSrcMaxLen, plocale, plLocalePos, plLocaleLen))
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: CValuesRef<*>?, plLocalePos: CValuesRef<*>?, plLocaleLen: CValuesRef<*>?): Int = memScoped { GetLocale(lSrcPos, lSrcMaxLen, plocale?.getPointer(this), plLocalePos?.getPointer(this), plLocaleLen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65d2u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangStringAStrImpl : IMLangStringImpl {
    fun SetAStr(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pszSrc: COpaquePointer?, cchSrc: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun SetStrBufA(lDestPos: Int, lDestLen: Int, uCodePage: UInt, pSrcBuf: COpaquePointer?, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun GetAStr(lSrcPos: Int, lSrcLen: Int, uCodePageIn: UInt, puCodePageOut: COpaquePointer?, pszDest: COpaquePointer?, cchDest: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun GetStrBufA(lSrcPos: Int, lSrcMaxLen: Int, puDestCodePage: COpaquePointer?, ppDestBuf: COpaquePointer?, plDestLen: COpaquePointer?): Int
    fun LockAStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, uCodePageIn: UInt, cchRequest: Int, puCodePageOut: COpaquePointer?, ppszDest: COpaquePointer?, pcchDest: COpaquePointer?, plDestLen: COpaquePointer?): Int
    fun UnlockAStr(pszSrc: COpaquePointer?, cchSrc: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun SetLocale(lDestPos: Int, lDestLen: Int, locale: UInt): Int
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: COpaquePointer?, plLocalePos: COpaquePointer?, plLocaleLen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65d2u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc04d65d2u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL), guidOf(0xc04d65ceu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMLangStringAStrImpl).Sync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IMLangStringAStrImpl).SetMLStr(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).GetMLStr(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).SetAStr(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).SetStrBufA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).GetAStr(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).GetStrBufA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: UInt, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).LockAStr(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).UnlockAStr(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt -> implemented(self) { (it as IMLangStringAStrImpl).SetLocale(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangStringAStrImpl).GetLocale(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMLangStringBufA_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMLangStringBufA_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIMLangStringBufA_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIMLangStringBufA_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMLangStringBufA_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IMLangStringBufA(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(plFlags: CPointer<*>?, pcchBuf: CPointer<*>?): Int = checkHresult(abiIMLangStringBufA_3(ptr, plFlags, pcchBuf))
    fun GetStatus(plFlags: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { GetStatus(plFlags?.getPointer(this), pcchBuf?.getPointer(this)) }
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = checkHresult(abiIMLangStringBufA_4(ptr, cchOffset, cchMaxLock, ppszBuf, pcchBuf))
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { LockBuf(cchOffset, cchMaxLock, ppszBuf?.getPointer(this), pcchBuf?.getPointer(this)) }
    fun UnlockBuf(pszBuf: CPointer<*>?, cchOffset: Int, cchWrite: Int): Int = checkHresult(abiIMLangStringBufA_5(ptr, pszBuf, cchOffset, cchWrite))
    fun UnlockBuf(pszBuf: CValuesRef<*>?, cchOffset: Int, cchWrite: Int): Int = memScoped { UnlockBuf(pszBuf?.getPointer(this), cchOffset, cchWrite) }
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: CPointer<*>?): Int = checkHresult(abiIMLangStringBufA_6(ptr, cchOffset, cchMaxInsert, pcchActual))
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: CValuesRef<*>?): Int = memScoped { Insert(cchOffset, cchMaxInsert, pcchActual?.getPointer(this)) }
    fun Delete(cchOffset: Int, cchDelete: Int): Int = checkHresult(abiIMLangStringBufA_7(ptr, cchOffset, cchDelete))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd24acd23u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangStringBufAImpl {
    fun GetStatus(plFlags: COpaquePointer?, pcchBuf: COpaquePointer?): Int
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: COpaquePointer?, pcchBuf: COpaquePointer?): Int
    fun UnlockBuf(pszBuf: COpaquePointer?, cchOffset: Int, cchWrite: Int): Int
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: COpaquePointer?): Int
    fun Delete(cchOffset: Int, cchDelete: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd24acd23u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd24acd23u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMLangStringBufAImpl).GetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangStringBufAImpl).LockBuf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IMLangStringBufAImpl).UnlockBuf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMLangStringBufAImpl).Insert(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IMLangStringBufAImpl).Delete(a0, a1) } },
            ))
        }
    }
}

private fun abiIMLangStringBufW_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMLangStringBufW_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIMLangStringBufW_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIMLangStringBufW_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMLangStringBufW_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IMLangStringBufW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(plFlags: CPointer<*>?, pcchBuf: CPointer<*>?): Int = checkHresult(abiIMLangStringBufW_3(ptr, plFlags, pcchBuf))
    fun GetStatus(plFlags: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { GetStatus(plFlags?.getPointer(this), pcchBuf?.getPointer(this)) }
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = checkHresult(abiIMLangStringBufW_4(ptr, cchOffset, cchMaxLock, ppszBuf, pcchBuf))
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { LockBuf(cchOffset, cchMaxLock, ppszBuf?.getPointer(this), pcchBuf?.getPointer(this)) }
    fun UnlockBuf(pszBuf: CPointer<*>?, cchOffset: Int, cchWrite: Int): Int = checkHresult(abiIMLangStringBufW_5(ptr, pszBuf, cchOffset, cchWrite))
    fun UnlockBuf(pszBuf: CValuesRef<*>?, cchOffset: Int, cchWrite: Int): Int = memScoped { UnlockBuf(pszBuf?.getPointer(this), cchOffset, cchWrite) }
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: CPointer<*>?): Int = checkHresult(abiIMLangStringBufW_6(ptr, cchOffset, cchMaxInsert, pcchActual))
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: CValuesRef<*>?): Int = memScoped { Insert(cchOffset, cchMaxInsert, pcchActual?.getPointer(this)) }
    fun Delete(cchOffset: Int, cchDelete: Int): Int = checkHresult(abiIMLangStringBufW_7(ptr, cchOffset, cchDelete))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd24acd21u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangStringBufWImpl {
    fun GetStatus(plFlags: COpaquePointer?, pcchBuf: COpaquePointer?): Int
    fun LockBuf(cchOffset: Int, cchMaxLock: Int, ppszBuf: COpaquePointer?, pcchBuf: COpaquePointer?): Int
    fun UnlockBuf(pszBuf: COpaquePointer?, cchOffset: Int, cchWrite: Int): Int
    fun Insert(cchOffset: Int, cchMaxInsert: Int, pcchActual: COpaquePointer?): Int
    fun Delete(cchOffset: Int, cchDelete: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd24acd21u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd24acd21u, 0xba72u, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMLangStringBufWImpl).GetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangStringBufWImpl).LockBuf(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IMLangStringBufWImpl).UnlockBuf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMLangStringBufWImpl).Insert(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IMLangStringBufWImpl).Delete(a0, a1) } },
            ))
        }
    }
}

private fun abiIMLangStringWStr_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, address(a4), address(a5))

private fun abiIMLangStringWStr_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIMLangStringWStr_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, address(a4), address(a5))

private fun abiIMLangStringWStr_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIMLangStringWStr_11(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4), address(a5), address(a6))

private fun abiIMLangStringWStr_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIMLangStringWStr_13(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

private fun abiIMLangStringWStr_14(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

open class IMLangStringWStr(ptr: COpaquePointer) : IMLangString(ptr) {
    fun SetWStr(lDestPos: Int, lDestLen: Int, pszSrc: CPointer<*>?, cchSrc: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_7(ptr, lDestPos, lDestLen, pszSrc, cchSrc, pcchActual, plActualLen))
    fun SetWStr(lDestPos: Int, lDestLen: Int, pszSrc: CValuesRef<*>?, cchSrc: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { SetWStr(lDestPos, lDestLen, pszSrc?.getPointer(this), cchSrc, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun SetStrBufW(lDestPos: Int, lDestLen: Int, pSrcBuf: CPointer<*>?, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_8(ptr, lDestPos, lDestLen, pSrcBuf, pcchActual, plActualLen))
    fun SetStrBufW(lDestPos: Int, lDestLen: Int, pSrcBuf: CValuesRef<*>?, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { SetStrBufW(lDestPos, lDestLen, pSrcBuf?.getPointer(this), pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun GetWStr(lSrcPos: Int, lSrcLen: Int, pszDest: CPointer<*>?, cchDest: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_9(ptr, lSrcPos, lSrcLen, pszDest, cchDest, pcchActual, plActualLen))
    fun GetWStr(lSrcPos: Int, lSrcLen: Int, pszDest: CValuesRef<*>?, cchDest: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { GetWStr(lSrcPos, lSrcLen, pszDest?.getPointer(this), cchDest, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun GetStrBufW(lSrcPos: Int, lSrcMaxLen: Int, ppDestBuf: CPointer<*>?, plDestLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_10(ptr, lSrcPos, lSrcMaxLen, ppDestBuf, plDestLen))
    fun GetStrBufW(lSrcPos: Int, lSrcMaxLen: Int, ppDestBuf: CValuesRef<*>?, plDestLen: CValuesRef<*>?): Int = memScoped { GetStrBufW(lSrcPos, lSrcMaxLen, ppDestBuf?.getPointer(this), plDestLen?.getPointer(this)) }
    fun LockWStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, cchRequest: Int, ppszDest: CPointer<*>?, pcchDest: CPointer<*>?, plDestLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_11(ptr, lSrcPos, lSrcLen, lFlags, cchRequest, ppszDest, pcchDest, plDestLen))
    fun LockWStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, cchRequest: Int, ppszDest: CValuesRef<*>?, pcchDest: CValuesRef<*>?, plDestLen: CValuesRef<*>?): Int = memScoped { LockWStr(lSrcPos, lSrcLen, lFlags, cchRequest, ppszDest?.getPointer(this), pcchDest?.getPointer(this), plDestLen?.getPointer(this)) }
    fun UnlockWStr(pszSrc: CPointer<*>?, cchSrc: Int, pcchActual: CPointer<*>?, plActualLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_12(ptr, pszSrc, cchSrc, pcchActual, plActualLen))
    fun UnlockWStr(pszSrc: CValuesRef<*>?, cchSrc: Int, pcchActual: CValuesRef<*>?, plActualLen: CValuesRef<*>?): Int = memScoped { UnlockWStr(pszSrc?.getPointer(this), cchSrc, pcchActual?.getPointer(this), plActualLen?.getPointer(this)) }
    fun SetLocale(lDestPos: Int, lDestLen: Int, locale: UInt): Int = checkHresult(abiIMLangStringWStr_13(ptr, lDestPos, lDestLen, locale))
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: CPointer<*>?, plLocalePos: CPointer<*>?, plLocaleLen: CPointer<*>?): Int = checkHresult(abiIMLangStringWStr_14(ptr, lSrcPos, lSrcMaxLen, plocale, plLocalePos, plLocaleLen))
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: CValuesRef<*>?, plLocalePos: CValuesRef<*>?, plLocaleLen: CValuesRef<*>?): Int = memScoped { GetLocale(lSrcPos, lSrcMaxLen, plocale?.getPointer(this), plLocalePos?.getPointer(this), plLocaleLen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65d0u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)
    }
}

interface IMLangStringWStrImpl : IMLangStringImpl {
    fun SetWStr(lDestPos: Int, lDestLen: Int, pszSrc: COpaquePointer?, cchSrc: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun SetStrBufW(lDestPos: Int, lDestLen: Int, pSrcBuf: COpaquePointer?, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun GetWStr(lSrcPos: Int, lSrcLen: Int, pszDest: COpaquePointer?, cchDest: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun GetStrBufW(lSrcPos: Int, lSrcMaxLen: Int, ppDestBuf: COpaquePointer?, plDestLen: COpaquePointer?): Int
    fun LockWStr(lSrcPos: Int, lSrcLen: Int, lFlags: Int, cchRequest: Int, ppszDest: COpaquePointer?, pcchDest: COpaquePointer?, plDestLen: COpaquePointer?): Int
    fun UnlockWStr(pszSrc: COpaquePointer?, cchSrc: Int, pcchActual: COpaquePointer?, plActualLen: COpaquePointer?): Int
    fun SetLocale(lDestPos: Int, lDestLen: Int, locale: UInt): Int
    fun GetLocale(lSrcPos: Int, lSrcMaxLen: Int, plocale: COpaquePointer?, plLocalePos: COpaquePointer?, plLocaleLen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc04d65d0u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc04d65d0u, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL), guidOf(0xc04d65ceu, 0xb70du, 0x11d0u, 0xb18800aa0038c969uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMLangStringWStrImpl).Sync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IMLangStringWStrImpl).SetMLStr(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).GetMLStr(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).SetWStr(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).SetStrBufW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).GetWStr(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).GetStrBufW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).LockWStr(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).UnlockWStr(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt -> implemented(self) { (it as IMLangStringWStrImpl).SetLocale(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMLangStringWStrImpl).GetLocale(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMultiLanguage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiLanguage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMultiLanguage_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMultiLanguage_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIMultiLanguage_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMultiLanguage_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMultiLanguage_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMultiLanguage_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMultiLanguage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiLanguage_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class IMultiLanguage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNumberOfCodePageInfo(pcCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_3(ptr, pcCodePage))
    fun GetNumberOfCodePageInfo(pcCodePage: CValuesRef<*>?): Int = memScoped { GetNumberOfCodePageInfo(pcCodePage?.getPointer(this)) }
    fun GetCodePageInfo(uiCodePage: UInt, pCodePageInfo: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_4(ptr, uiCodePage, pCodePageInfo))
    fun GetCodePageInfo(uiCodePage: UInt, pCodePageInfo: CValuesRef<*>?): Int = memScoped { GetCodePageInfo(uiCodePage, pCodePageInfo?.getPointer(this)) }
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_5(ptr, uiCodePage, puiFamilyCodePage))
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: CValuesRef<*>?): Int = memScoped { GetFamilyCodePage(uiCodePage, puiFamilyCodePage?.getPointer(this)) }
    fun EnumCodePages(grfFlags: UInt, ppEnumCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_6(ptr, grfFlags, ppEnumCodePage))
    fun EnumCodePages(grfFlags: UInt, ppEnumCodePage: CValuesRef<*>?): Int = memScoped { EnumCodePages(grfFlags, ppEnumCodePage?.getPointer(this)) }
    fun GetCharsetInfo(Charset: CPointer<*>?, pCharsetInfo: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_7(ptr, Charset, pCharsetInfo))
    fun GetCharsetInfo(Charset: CValuesRef<*>?, pCharsetInfo: CValuesRef<*>?): Int = memScoped { GetCharsetInfo(Charset?.getPointer(this), pCharsetInfo?.getPointer(this)) }
    fun IsConvertible(dwSrcEncoding: UInt, dwDstEncoding: UInt): Int = checkHresult(abiIMultiLanguage_8(ptr, dwSrcEncoding, dwDstEncoding))
    fun ConvertString(pdwMode: CPointer<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_9(ptr, pdwMode, dwSrcEncoding, dwDstEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertString(pdwMode: CValuesRef<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertString(pdwMode?.getPointer(this), dwSrcEncoding, dwDstEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringToUnicode(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_10(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertStringToUnicode(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertStringToUnicode(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringFromUnicode(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_11(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertStringFromUnicode(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertStringFromUnicode(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringReset(): Int = checkHresult(abiIMultiLanguage_12(ptr))
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_13(ptr, Locale, pbstrRfc1766))
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: CValuesRef<*>?): Int = memScoped { GetRfc1766FromLcid(Locale, pbstrRfc1766?.getPointer(this)) }
    fun GetLcidFromRfc1766(pLocale: CPointer<*>?, bstrRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_14(ptr, pLocale, bstrRfc1766))
    fun GetLcidFromRfc1766(pLocale: CValuesRef<*>?, bstrRfc1766: CValuesRef<*>?): Int = memScoped { GetLcidFromRfc1766(pLocale?.getPointer(this), bstrRfc1766?.getPointer(this)) }
    fun EnumRfc1766(ppEnumRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_15(ptr, ppEnumRfc1766))
    fun EnumRfc1766(ppEnumRfc1766: CValuesRef<*>?): Int = memScoped { EnumRfc1766(ppEnumRfc1766?.getPointer(this)) }
    fun GetRfc1766Info(Locale: UInt, pRfc1766Info: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_16(ptr, Locale, pRfc1766Info))
    fun GetRfc1766Info(Locale: UInt, pRfc1766Info: CValuesRef<*>?): Int = memScoped { GetRfc1766Info(Locale, pRfc1766Info?.getPointer(this)) }
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: CPointer<*>?): Int = checkHresult(abiIMultiLanguage_17(ptr, uiSrcCodePage, uiDstCodePage, dwProperty, ppMLangConvertCharset))
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: CValuesRef<*>?): Int = memScoped { CreateConvertCharset(uiSrcCodePage, uiDstCodePage, dwProperty, ppMLangConvertCharset?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x275c23e1u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)
    }
}

interface IMultiLanguageImpl {
    fun GetNumberOfCodePageInfo(pcCodePage: COpaquePointer?): Int
    fun GetCodePageInfo(uiCodePage: UInt, pCodePageInfo: COpaquePointer?): Int
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: COpaquePointer?): Int
    fun EnumCodePages(grfFlags: UInt, ppEnumCodePage: COpaquePointer?): Int
    fun GetCharsetInfo(Charset: COpaquePointer?, pCharsetInfo: COpaquePointer?): Int
    fun IsConvertible(dwSrcEncoding: UInt, dwDstEncoding: UInt): Int
    fun ConvertString(pdwMode: COpaquePointer?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringToUnicode(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringFromUnicode(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringReset(): Int
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: COpaquePointer?): Int
    fun GetLcidFromRfc1766(pLocale: COpaquePointer?, bstrRfc1766: COpaquePointer?): Int
    fun EnumRfc1766(ppEnumRfc1766: COpaquePointer?): Int
    fun GetRfc1766Info(Locale: UInt, pRfc1766Info: COpaquePointer?): Int
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x275c23e1u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x275c23e1u, 0x3747u, 0x11d0u, 0x9fea00aa003f8646uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetNumberOfCodePageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetCodePageInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetFamilyCodePage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).EnumCodePages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetCharsetInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMultiLanguageImpl).IsConvertible(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).ConvertString(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).ConvertStringToUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).ConvertStringFromUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).ConvertStringReset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetRfc1766FromLcid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetLcidFromRfc1766(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).EnumRfc1766(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).GetRfc1766Info(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMultiLanguageImpl).CreateConvertCharset(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMultiLanguage2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiLanguage2_4(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMultiLanguage2_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage2_6(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMultiLanguage2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMultiLanguage2_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMultiLanguage2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIMultiLanguage2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMultiLanguage2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMultiLanguage2_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMultiLanguage2_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMultiLanguage2_15(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage2_16(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMultiLanguage2_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMultiLanguage2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIMultiLanguage2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7))

private fun abiIMultiLanguage2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7))

private fun abiIMultiLanguage2_21(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIMultiLanguage2_22(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMultiLanguage2_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMultiLanguage2_24(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3)

private fun abiIMultiLanguage2_25(self: COpaquePointer?, a0: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMultiLanguage2_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMultiLanguage2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultiLanguage2_28(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMultiLanguage2_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IMultiLanguage2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNumberOfCodePageInfo(pcCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_3(ptr, pcCodePage))
    fun GetNumberOfCodePageInfo(pcCodePage: CValuesRef<*>?): Int = memScoped { GetNumberOfCodePageInfo(pcCodePage?.getPointer(this)) }
    fun GetCodePageInfo(uiCodePage: UInt, LangId: UShort, pCodePageInfo: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_4(ptr, uiCodePage, LangId, pCodePageInfo))
    fun GetCodePageInfo(uiCodePage: UInt, LangId: UShort, pCodePageInfo: CValuesRef<*>?): Int = memScoped { GetCodePageInfo(uiCodePage, LangId, pCodePageInfo?.getPointer(this)) }
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_5(ptr, uiCodePage, puiFamilyCodePage))
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: CValuesRef<*>?): Int = memScoped { GetFamilyCodePage(uiCodePage, puiFamilyCodePage?.getPointer(this)) }
    fun EnumCodePages(grfFlags: UInt, LangId: UShort, ppEnumCodePage: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_6(ptr, grfFlags, LangId, ppEnumCodePage))
    fun EnumCodePages(grfFlags: UInt, LangId: UShort, ppEnumCodePage: CValuesRef<*>?): Int = memScoped { EnumCodePages(grfFlags, LangId, ppEnumCodePage?.getPointer(this)) }
    fun GetCharsetInfo(Charset: CPointer<*>?, pCharsetInfo: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_7(ptr, Charset, pCharsetInfo))
    fun GetCharsetInfo(Charset: CValuesRef<*>?, pCharsetInfo: CValuesRef<*>?): Int = memScoped { GetCharsetInfo(Charset?.getPointer(this), pCharsetInfo?.getPointer(this)) }
    fun IsConvertible(dwSrcEncoding: UInt, dwDstEncoding: UInt): Int = checkHresult(abiIMultiLanguage2_8(ptr, dwSrcEncoding, dwDstEncoding))
    fun ConvertString(pdwMode: CPointer<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_9(ptr, pdwMode, dwSrcEncoding, dwDstEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertString(pdwMode: CValuesRef<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertString(pdwMode?.getPointer(this), dwSrcEncoding, dwDstEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringToUnicode(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_10(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertStringToUnicode(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertStringToUnicode(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringFromUnicode(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_11(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize))
    fun ConvertStringFromUnicode(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?): Int = memScoped { ConvertStringFromUnicode(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this)) }
    fun ConvertStringReset(): Int = checkHresult(abiIMultiLanguage2_12(ptr))
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_13(ptr, Locale, pbstrRfc1766))
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: CValuesRef<*>?): Int = memScoped { GetRfc1766FromLcid(Locale, pbstrRfc1766?.getPointer(this)) }
    fun GetLcidFromRfc1766(pLocale: CPointer<*>?, bstrRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_14(ptr, pLocale, bstrRfc1766))
    fun GetLcidFromRfc1766(pLocale: CValuesRef<*>?, bstrRfc1766: CValuesRef<*>?): Int = memScoped { GetLcidFromRfc1766(pLocale?.getPointer(this), bstrRfc1766?.getPointer(this)) }
    fun EnumRfc1766(LangId: UShort, ppEnumRfc1766: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_15(ptr, LangId, ppEnumRfc1766))
    fun EnumRfc1766(LangId: UShort, ppEnumRfc1766: CValuesRef<*>?): Int = memScoped { EnumRfc1766(LangId, ppEnumRfc1766?.getPointer(this)) }
    fun GetRfc1766Info(Locale: UInt, LangId: UShort, pRfc1766Info: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_16(ptr, Locale, LangId, pRfc1766Info))
    fun GetRfc1766Info(Locale: UInt, LangId: UShort, pRfc1766Info: CValuesRef<*>?): Int = memScoped { GetRfc1766Info(Locale, LangId, pRfc1766Info?.getPointer(this)) }
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_17(ptr, uiSrcCodePage, uiDstCodePage, dwProperty, ppMLangConvertCharset))
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: CValuesRef<*>?): Int = memScoped { CreateConvertCharset(uiSrcCodePage, uiDstCodePage, dwProperty, ppMLangConvertCharset?.getPointer(this)) }
    fun ConvertStringInIStream(pdwMode: CPointer<*>?, dwFlag: UInt, lpFallBack: CPointer<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pstmIn: CPointer<*>?, pstmOut: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_18(ptr, pdwMode, dwFlag, lpFallBack, dwSrcEncoding, dwDstEncoding, pstmIn, pstmOut))
    fun ConvertStringInIStream(pdwMode: CValuesRef<*>?, dwFlag: UInt, lpFallBack: CValuesRef<*>?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pstmIn: CValuesRef<*>?, pstmOut: CValuesRef<*>?): Int = memScoped { ConvertStringInIStream(pdwMode?.getPointer(this), dwFlag, lpFallBack?.getPointer(this), dwSrcEncoding, dwDstEncoding, pstmIn?.getPointer(this), pstmOut?.getPointer(this)) }
    fun ConvertStringToUnicodeEx(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?, dwFlag: UInt, lpFallBack: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_19(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize, dwFlag, lpFallBack))
    fun ConvertStringToUnicodeEx(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?, dwFlag: UInt, lpFallBack: CValuesRef<*>?): Int = memScoped { ConvertStringToUnicodeEx(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this), dwFlag, lpFallBack?.getPointer(this)) }
    fun ConvertStringFromUnicodeEx(pdwMode: CPointer<*>?, dwEncoding: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, pDstStr: CPointer<*>?, pcDstSize: CPointer<*>?, dwFlag: UInt, lpFallBack: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_20(ptr, pdwMode, dwEncoding, pSrcStr, pcSrcSize, pDstStr, pcDstSize, dwFlag, lpFallBack))
    fun ConvertStringFromUnicodeEx(pdwMode: CValuesRef<*>?, dwEncoding: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, pDstStr: CValuesRef<*>?, pcDstSize: CValuesRef<*>?, dwFlag: UInt, lpFallBack: CValuesRef<*>?): Int = memScoped { ConvertStringFromUnicodeEx(pdwMode?.getPointer(this), dwEncoding, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), pDstStr?.getPointer(this), pcDstSize?.getPointer(this), dwFlag, lpFallBack?.getPointer(this)) }
    fun DetectCodepageInIStream(dwFlag: UInt, dwPrefWinCodePage: UInt, pstmIn: CPointer<*>?, lpEncoding: CPointer<*>?, pnScores: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_21(ptr, dwFlag, dwPrefWinCodePage, pstmIn, lpEncoding, pnScores))
    fun DetectCodepageInIStream(dwFlag: UInt, dwPrefWinCodePage: UInt, pstmIn: CValuesRef<*>?, lpEncoding: CValuesRef<*>?, pnScores: CValuesRef<*>?): Int = memScoped { DetectCodepageInIStream(dwFlag, dwPrefWinCodePage, pstmIn?.getPointer(this), lpEncoding?.getPointer(this), pnScores?.getPointer(this)) }
    fun DetectInputCodepage(dwFlag: UInt, dwPrefWinCodePage: UInt, pSrcStr: CPointer<*>?, pcSrcSize: CPointer<*>?, lpEncoding: CPointer<*>?, pnScores: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_22(ptr, dwFlag, dwPrefWinCodePage, pSrcStr, pcSrcSize, lpEncoding, pnScores))
    fun DetectInputCodepage(dwFlag: UInt, dwPrefWinCodePage: UInt, pSrcStr: CValuesRef<*>?, pcSrcSize: CValuesRef<*>?, lpEncoding: CValuesRef<*>?, pnScores: CValuesRef<*>?): Int = memScoped { DetectInputCodepage(dwFlag, dwPrefWinCodePage, pSrcStr?.getPointer(this), pcSrcSize?.getPointer(this), lpEncoding?.getPointer(this), pnScores?.getPointer(this)) }
    fun ValidateCodePage(uiCodePage: UInt, hwnd: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_23(ptr, uiCodePage, hwnd))
    fun ValidateCodePage(uiCodePage: UInt, hwnd: CValuesRef<*>?): Int = memScoped { ValidateCodePage(uiCodePage, hwnd?.getPointer(this)) }
    fun GetCodePageDescription(uiCodePage: UInt, lcid: UInt, lpWideCharStr: CPointer<*>?, cchWideChar: Int): Int = checkHresult(abiIMultiLanguage2_24(ptr, uiCodePage, lcid, lpWideCharStr, cchWideChar))
    fun GetCodePageDescription(uiCodePage: UInt, lcid: UInt, lpWideCharStr: CValuesRef<*>?, cchWideChar: Int): Int = memScoped { GetCodePageDescription(uiCodePage, lcid, lpWideCharStr?.getPointer(this), cchWideChar) }
    fun IsCodePageInstallable(uiCodePage: UInt): Int = checkHresult(abiIMultiLanguage2_25(ptr, uiCodePage))
    fun SetMimeDBSource(dwSource: Int): Int = checkHresult(abiIMultiLanguage2_26(ptr, dwSource))
    fun GetNumberOfScripts(pnScripts: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_27(ptr, pnScripts))
    fun GetNumberOfScripts(pnScripts: CValuesRef<*>?): Int = memScoped { GetNumberOfScripts(pnScripts?.getPointer(this)) }
    fun EnumScripts(dwFlags: UInt, LangId: UShort, ppEnumScript: CPointer<*>?): Int = checkHresult(abiIMultiLanguage2_28(ptr, dwFlags, LangId, ppEnumScript))
    fun EnumScripts(dwFlags: UInt, LangId: UShort, ppEnumScript: CValuesRef<*>?): Int = memScoped { EnumScripts(dwFlags, LangId, ppEnumScript?.getPointer(this)) }
    fun ValidateCodePageEx(uiCodePage: UInt, hwnd: CPointer<*>?, dwfIODControl: UInt): Int = checkHresult(abiIMultiLanguage2_29(ptr, uiCodePage, hwnd, dwfIODControl))
    fun ValidateCodePageEx(uiCodePage: UInt, hwnd: CValuesRef<*>?, dwfIODControl: UInt): Int = memScoped { ValidateCodePageEx(uiCodePage, hwnd?.getPointer(this), dwfIODControl) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccfc164u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)
    }
}

interface IMultiLanguage2Impl {
    fun GetNumberOfCodePageInfo(pcCodePage: COpaquePointer?): Int
    fun GetCodePageInfo(uiCodePage: UInt, LangId: UShort, pCodePageInfo: COpaquePointer?): Int
    fun GetFamilyCodePage(uiCodePage: UInt, puiFamilyCodePage: COpaquePointer?): Int
    fun EnumCodePages(grfFlags: UInt, LangId: UShort, ppEnumCodePage: COpaquePointer?): Int
    fun GetCharsetInfo(Charset: COpaquePointer?, pCharsetInfo: COpaquePointer?): Int
    fun IsConvertible(dwSrcEncoding: UInt, dwDstEncoding: UInt): Int
    fun ConvertString(pdwMode: COpaquePointer?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringToUnicode(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringFromUnicode(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?): Int
    fun ConvertStringReset(): Int
    fun GetRfc1766FromLcid(Locale: UInt, pbstrRfc1766: COpaquePointer?): Int
    fun GetLcidFromRfc1766(pLocale: COpaquePointer?, bstrRfc1766: COpaquePointer?): Int
    fun EnumRfc1766(LangId: UShort, ppEnumRfc1766: COpaquePointer?): Int
    fun GetRfc1766Info(Locale: UInt, LangId: UShort, pRfc1766Info: COpaquePointer?): Int
    fun CreateConvertCharset(uiSrcCodePage: UInt, uiDstCodePage: UInt, dwProperty: UInt, ppMLangConvertCharset: COpaquePointer?): Int
    fun ConvertStringInIStream(pdwMode: COpaquePointer?, dwFlag: UInt, lpFallBack: COpaquePointer?, dwSrcEncoding: UInt, dwDstEncoding: UInt, pstmIn: COpaquePointer?, pstmOut: COpaquePointer?): Int
    fun ConvertStringToUnicodeEx(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?, dwFlag: UInt, lpFallBack: COpaquePointer?): Int
    fun ConvertStringFromUnicodeEx(pdwMode: COpaquePointer?, dwEncoding: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, pDstStr: COpaquePointer?, pcDstSize: COpaquePointer?, dwFlag: UInt, lpFallBack: COpaquePointer?): Int
    fun DetectCodepageInIStream(dwFlag: UInt, dwPrefWinCodePage: UInt, pstmIn: COpaquePointer?, lpEncoding: COpaquePointer?, pnScores: COpaquePointer?): Int
    fun DetectInputCodepage(dwFlag: UInt, dwPrefWinCodePage: UInt, pSrcStr: COpaquePointer?, pcSrcSize: COpaquePointer?, lpEncoding: COpaquePointer?, pnScores: COpaquePointer?): Int
    fun ValidateCodePage(uiCodePage: UInt, hwnd: COpaquePointer?): Int
    fun GetCodePageDescription(uiCodePage: UInt, lcid: UInt, lpWideCharStr: COpaquePointer?, cchWideChar: Int): Int
    fun IsCodePageInstallable(uiCodePage: UInt): Int
    fun SetMimeDBSource(dwSource: Int): Int
    fun GetNumberOfScripts(pnScripts: COpaquePointer?): Int
    fun EnumScripts(dwFlags: UInt, LangId: UShort, ppEnumScript: COpaquePointer?): Int
    fun ValidateCodePageEx(uiCodePage: UInt, hwnd: COpaquePointer?, dwfIODControl: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdccfc164u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdccfc164u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetNumberOfCodePageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetCodePageInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetFamilyCodePage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).EnumCodePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetCharsetInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMultiLanguage2Impl).IsConvertible(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertString(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringToUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringFromUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringReset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetRfc1766FromLcid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetLcidFromRfc1766(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).EnumRfc1766(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetRfc1766Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).CreateConvertCharset(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringInIStream(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringToUnicodeEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ConvertStringFromUnicodeEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).DetectCodepageInIStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).DetectInputCodepage(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).ValidateCodePage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMultiLanguage2Impl).GetCodePageDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMultiLanguage2Impl).IsCodePageInstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMultiLanguage2Impl).SetMimeDBSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).GetNumberOfScripts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage2Impl).EnumScripts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMultiLanguage2Impl).ValidateCodePageEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMultiLanguage3_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiIMultiLanguage3_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

open class IMultiLanguage3(ptr: COpaquePointer) : IMultiLanguage2(ptr) {
    fun DetectOutboundCodePage(dwFlags: UInt, lpWideCharStr: CPointer<*>?, cchWideChar: UInt, puiPreferredCodePages: CPointer<*>?, nPreferredCodePages: UInt, puiDetectedCodePages: CPointer<*>?, pnDetectedCodePages: CPointer<*>?, lpSpecialChar: CPointer<*>?): Int = checkHresult(abiIMultiLanguage3_30(ptr, dwFlags, lpWideCharStr, cchWideChar, puiPreferredCodePages, nPreferredCodePages, puiDetectedCodePages, pnDetectedCodePages, lpSpecialChar))
    fun DetectOutboundCodePage(dwFlags: UInt, lpWideCharStr: CValuesRef<*>?, cchWideChar: UInt, puiPreferredCodePages: CValuesRef<*>?, nPreferredCodePages: UInt, puiDetectedCodePages: CValuesRef<*>?, pnDetectedCodePages: CValuesRef<*>?, lpSpecialChar: CValuesRef<*>?): Int = memScoped { DetectOutboundCodePage(dwFlags, lpWideCharStr?.getPointer(this), cchWideChar, puiPreferredCodePages?.getPointer(this), nPreferredCodePages, puiDetectedCodePages?.getPointer(this), pnDetectedCodePages?.getPointer(this), lpSpecialChar?.getPointer(this)) }
    fun DetectOutboundCodePageInIStream(dwFlags: UInt, pStrIn: CPointer<*>?, puiPreferredCodePages: CPointer<*>?, nPreferredCodePages: UInt, puiDetectedCodePages: CPointer<*>?, pnDetectedCodePages: CPointer<*>?, lpSpecialChar: CPointer<*>?): Int = checkHresult(abiIMultiLanguage3_31(ptr, dwFlags, pStrIn, puiPreferredCodePages, nPreferredCodePages, puiDetectedCodePages, pnDetectedCodePages, lpSpecialChar))
    fun DetectOutboundCodePageInIStream(dwFlags: UInt, pStrIn: CValuesRef<*>?, puiPreferredCodePages: CValuesRef<*>?, nPreferredCodePages: UInt, puiDetectedCodePages: CValuesRef<*>?, pnDetectedCodePages: CValuesRef<*>?, lpSpecialChar: CValuesRef<*>?): Int = memScoped { DetectOutboundCodePageInIStream(dwFlags, pStrIn?.getPointer(this), puiPreferredCodePages?.getPointer(this), nPreferredCodePages, puiDetectedCodePages?.getPointer(this), pnDetectedCodePages?.getPointer(this), lpSpecialChar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5868abu, 0xb157u, 0x4623u, 0x9acc6a1d9caebe04uL)
    }
}

interface IMultiLanguage3Impl : IMultiLanguage2Impl {
    fun DetectOutboundCodePage(dwFlags: UInt, lpWideCharStr: COpaquePointer?, cchWideChar: UInt, puiPreferredCodePages: COpaquePointer?, nPreferredCodePages: UInt, puiDetectedCodePages: COpaquePointer?, pnDetectedCodePages: COpaquePointer?, lpSpecialChar: COpaquePointer?): Int
    fun DetectOutboundCodePageInIStream(dwFlags: UInt, pStrIn: COpaquePointer?, puiPreferredCodePages: COpaquePointer?, nPreferredCodePages: UInt, puiDetectedCodePages: COpaquePointer?, pnDetectedCodePages: COpaquePointer?, lpSpecialChar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5868abu, 0xb157u, 0x4623u, 0x9acc6a1d9caebe04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e5868abu, 0xb157u, 0x4623u, 0x9acc6a1d9caebe04uL), guidOf(0xdccfc164u, 0x2b38u, 0x11d2u, 0xb7ec00c04f8f5d9auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetNumberOfCodePageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetCodePageInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetFamilyCodePage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).EnumCodePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetCharsetInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMultiLanguage3Impl).IsConvertible(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertString(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringToUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringFromUnicode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringReset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetRfc1766FromLcid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetLcidFromRfc1766(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).EnumRfc1766(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetRfc1766Info(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).CreateConvertCharset(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringInIStream(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringToUnicodeEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ConvertStringFromUnicodeEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).DetectCodepageInIStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).DetectInputCodepage(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).ValidateCodePage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IMultiLanguage3Impl).GetCodePageDescription(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMultiLanguage3Impl).IsCodePageInstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMultiLanguage3Impl).SetMimeDBSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).GetNumberOfScripts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).EnumScripts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMultiLanguage3Impl).ValidateCodePageEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).DetectOutboundCodePage(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMultiLanguage3Impl).DetectOutboundCodePageInIStream(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIOptionDescription_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOptionDescription_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOptionDescription_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOptionDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOptionDescription(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Id(value0: CPointer<*>?): Int = checkHresult(abiIOptionDescription_3(ptr, value0))
    fun get_Id(value0: CValuesRef<*>?): Int = memScoped { get_Id(value0?.getPointer(this)) }
    fun get_Heading(value0: CPointer<*>?): Int = checkHresult(abiIOptionDescription_4(ptr, value0))
    fun get_Heading(value0: CValuesRef<*>?): Int = memScoped { get_Heading(value0?.getPointer(this)) }
    fun get_Description(value0: CPointer<*>?): Int = checkHresult(abiIOptionDescription_5(ptr, value0))
    fun get_Description(value0: CValuesRef<*>?): Int = memScoped { get_Description(value0?.getPointer(this)) }
    fun get_Labels(value0: CPointer<*>?): Int = checkHresult(abiIOptionDescription_6(ptr, value0))
    fun get_Labels(value0: CValuesRef<*>?): Int = memScoped { get_Labels(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x432e5f85u, 0x35cfu, 0x4606u, 0xa8016f70277e1d7auL)
    }
}

interface IOptionDescriptionImpl {
    fun get_Id(value0: COpaquePointer?): Int
    fun get_Heading(value0: COpaquePointer?): Int
    fun get_Description(value0: COpaquePointer?): Int
    fun get_Labels(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x432e5f85u, 0x35cfu, 0x4606u, 0xa8016f70277e1d7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x432e5f85u, 0x35cfu, 0x4606u, 0xa8016f70277e1d7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOptionDescriptionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOptionDescriptionImpl).get_Heading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOptionDescriptionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOptionDescriptionImpl).get_Labels(a0) } },
            ))
        }
    }
}

typealias IS_TEXT_UNICODE_RESULT = UInt

const val IS_TEXT_UNICODE_ASCII16: UInt = 0x1u

const val IS_TEXT_UNICODE_REVERSE_ASCII16: UInt = 0x10u

const val IS_TEXT_UNICODE_STATISTICS: UInt = 0x2u

const val IS_TEXT_UNICODE_REVERSE_STATISTICS: UInt = 0x20u

const val IS_TEXT_UNICODE_CONTROLS: UInt = 0x4u

const val IS_TEXT_UNICODE_REVERSE_CONTROLS: UInt = 0x40u

const val IS_TEXT_UNICODE_SIGNATURE: UInt = 0x8u

const val IS_TEXT_UNICODE_REVERSE_SIGNATURE: UInt = 0x80u

const val IS_TEXT_UNICODE_ILLEGAL_CHARS: UInt = 0x100u

const val IS_TEXT_UNICODE_ODD_LENGTH: UInt = 0x200u

const val IS_TEXT_UNICODE_NULL_BYTES: UInt = 0x1000u

const val IS_TEXT_UNICODE_UNICODE_MASK: UInt = 0xfu

const val IS_TEXT_UNICODE_REVERSE_MASK: UInt = 0xf0u

const val IS_TEXT_UNICODE_NOT_UNICODE_MASK: UInt = 0xf00u

const val IS_TEXT_UNICODE_NOT_ASCII_MASK: UInt = 0xf000u

typealias IS_VALID_LOCALE_FLAGS = UInt

const val LCID_INSTALLED: UInt = 0x1u

const val LCID_SUPPORTED: UInt = 0x2u

private fun abiISpellCheckProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpellCheckProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckProvider_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckProvider_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISpellCheckProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_LanguageTag(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_3(ptr, value0))
    fun get_LanguageTag(value0: CValuesRef<*>?): Int = memScoped { get_LanguageTag(value0?.getPointer(this)) }
    fun Check(text: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_4(ptr, text, value0))
    fun Check(text: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { Check(text?.getPointer(this), value0?.getPointer(this)) }
    fun Suggest(word: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_5(ptr, word, value0))
    fun Suggest(word: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { Suggest(word?.getPointer(this), value0?.getPointer(this)) }
    fun GetOptionValue(optionId: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_6(ptr, optionId, value0))
    fun GetOptionValue(optionId: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetOptionValue(optionId?.getPointer(this), value0?.getPointer(this)) }
    fun SetOptionValue(optionId: CPointer<*>?, value0: UByte): Int = checkHresult(abiISpellCheckProvider_7(ptr, optionId, value0))
    fun SetOptionValue(optionId: CValuesRef<*>?, value0: UByte): Int = memScoped { SetOptionValue(optionId?.getPointer(this), value0) }
    fun get_OptionIds(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_8(ptr, value0))
    fun get_OptionIds(value0: CValuesRef<*>?): Int = memScoped { get_OptionIds(value0?.getPointer(this)) }
    fun get_Id(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_9(ptr, value0))
    fun get_Id(value0: CValuesRef<*>?): Int = memScoped { get_Id(value0?.getPointer(this)) }
    fun get_LocalizedName(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_10(ptr, value0))
    fun get_LocalizedName(value0: CValuesRef<*>?): Int = memScoped { get_LocalizedName(value0?.getPointer(this)) }
    fun GetOptionDescription(optionId: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_11(ptr, optionId, value0))
    fun GetOptionDescription(optionId: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetOptionDescription(optionId?.getPointer(this), value0?.getPointer(this)) }
    fun InitializeWordlist(wordlistType: Int, words: CPointer<*>?): Int = checkHresult(abiISpellCheckProvider_12(ptr, wordlistType, words))
    fun InitializeWordlist(wordlistType: Int, words: CValuesRef<*>?): Int = memScoped { InitializeWordlist(wordlistType, words?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73e976e0u, 0x8ed4u, 0x4eb1u, 0x80d71be0a16b0c38uL)
    }
}

interface ISpellCheckProviderImpl {
    fun get_LanguageTag(value0: COpaquePointer?): Int
    fun Check(text: COpaquePointer?, value0: COpaquePointer?): Int
    fun Suggest(word: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetOptionValue(optionId: COpaquePointer?, value0: COpaquePointer?): Int
    fun SetOptionValue(optionId: COpaquePointer?, value0: UByte): Int
    fun get_OptionIds(value0: COpaquePointer?): Int
    fun get_Id(value0: COpaquePointer?): Int
    fun get_LocalizedName(value0: COpaquePointer?): Int
    fun GetOptionDescription(optionId: COpaquePointer?, value0: COpaquePointer?): Int
    fun InitializeWordlist(wordlistType: Int, words: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73e976e0u, 0x8ed4u, 0x4eb1u, 0x80d71be0a16b0c38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73e976e0u, 0x8ed4u, 0x4eb1u, 0x80d71be0a16b0c38uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).get_LanguageTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).Check(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).Suggest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).GetOptionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte -> implemented(self) { (it as ISpellCheckProviderImpl).SetOptionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).get_OptionIds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).get_LocalizedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).GetOptionDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderImpl).InitializeWordlist(a0, a1) } },
            ))
        }
    }
}

private fun abiISpellCheckProviderFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckProviderFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckProviderFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpellCheckProviderFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SupportedLanguages(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProviderFactory_3(ptr, value0))
    fun get_SupportedLanguages(value0: CValuesRef<*>?): Int = memScoped { get_SupportedLanguages(value0?.getPointer(this)) }
    fun IsSupported(languageTag: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProviderFactory_4(ptr, languageTag, value0))
    fun IsSupported(languageTag: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { IsSupported(languageTag?.getPointer(this), value0?.getPointer(this)) }
    fun CreateSpellCheckProvider(languageTag: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckProviderFactory_5(ptr, languageTag, value0))
    fun CreateSpellCheckProvider(languageTag: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { CreateSpellCheckProvider(languageTag?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f671e11u, 0x77d6u, 0x4c92u, 0xaefb615215e3a4beuL)
    }
}

interface ISpellCheckProviderFactoryImpl {
    fun get_SupportedLanguages(value0: COpaquePointer?): Int
    fun IsSupported(languageTag: COpaquePointer?, value0: COpaquePointer?): Int
    fun CreateSpellCheckProvider(languageTag: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f671e11u, 0x77d6u, 0x4c92u, 0xaefb615215e3a4beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f671e11u, 0x77d6u, 0x4c92u, 0xaefb615215e3a4beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderFactoryImpl).get_SupportedLanguages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderFactoryImpl).IsSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckProviderFactoryImpl).CreateSpellCheckProvider(a0, a1) } },
            ))
        }
    }
}

private fun abiISpellChecker_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellChecker_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpellChecker_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellChecker_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpellChecker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_LanguageTag(value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_3(ptr, value0))
    fun get_LanguageTag(value0: CValuesRef<*>?): Int = memScoped { get_LanguageTag(value0?.getPointer(this)) }
    fun Check(text: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_4(ptr, text, value0))
    fun Check(text: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { Check(text?.getPointer(this), value0?.getPointer(this)) }
    fun Suggest(word: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_5(ptr, word, value0))
    fun Suggest(word: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { Suggest(word?.getPointer(this), value0?.getPointer(this)) }
    fun Add(word: CPointer<*>?): Int = checkHresult(abiISpellChecker_6(ptr, word))
    fun Add(word: CValuesRef<*>?): Int = memScoped { Add(word?.getPointer(this)) }
    fun Ignore(word: CPointer<*>?): Int = checkHresult(abiISpellChecker_7(ptr, word))
    fun Ignore(word: CValuesRef<*>?): Int = memScoped { Ignore(word?.getPointer(this)) }
    fun AutoCorrect(from: CPointer<*>?, to: CPointer<*>?): Int = checkHresult(abiISpellChecker_8(ptr, from, to))
    fun AutoCorrect(from: CValuesRef<*>?, to: CValuesRef<*>?): Int = memScoped { AutoCorrect(from?.getPointer(this), to?.getPointer(this)) }
    fun GetOptionValue(optionId: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_9(ptr, optionId, value0))
    fun GetOptionValue(optionId: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetOptionValue(optionId?.getPointer(this), value0?.getPointer(this)) }
    fun get_OptionIds(value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_10(ptr, value0))
    fun get_OptionIds(value0: CValuesRef<*>?): Int = memScoped { get_OptionIds(value0?.getPointer(this)) }
    fun get_Id(value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_11(ptr, value0))
    fun get_Id(value0: CValuesRef<*>?): Int = memScoped { get_Id(value0?.getPointer(this)) }
    fun get_LocalizedName(value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_12(ptr, value0))
    fun get_LocalizedName(value0: CValuesRef<*>?): Int = memScoped { get_LocalizedName(value0?.getPointer(this)) }
    fun add_SpellCheckerChanged(handler0: CPointer<*>?, eventCookie: CPointer<*>?): Int = checkHresult(abiISpellChecker_13(ptr, handler0, eventCookie))
    fun add_SpellCheckerChanged(handler0: CValuesRef<*>?, eventCookie: CValuesRef<*>?): Int = memScoped { add_SpellCheckerChanged(handler0?.getPointer(this), eventCookie?.getPointer(this)) }
    fun remove_SpellCheckerChanged(eventCookie: UInt): Int = checkHresult(abiISpellChecker_14(ptr, eventCookie))
    fun GetOptionDescription(optionId: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_15(ptr, optionId, value0))
    fun GetOptionDescription(optionId: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetOptionDescription(optionId?.getPointer(this), value0?.getPointer(this)) }
    fun ComprehensiveCheck(text: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellChecker_16(ptr, text, value0))
    fun ComprehensiveCheck(text: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { ComprehensiveCheck(text?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6fd0b71u, 0xe2bcu, 0x4653u, 0x8d05f197e412770buL)
    }
}

interface ISpellCheckerImpl {
    fun get_LanguageTag(value0: COpaquePointer?): Int
    fun Check(text: COpaquePointer?, value0: COpaquePointer?): Int
    fun Suggest(word: COpaquePointer?, value0: COpaquePointer?): Int
    fun Add(word: COpaquePointer?): Int
    fun Ignore(word: COpaquePointer?): Int
    fun AutoCorrect(from: COpaquePointer?, to: COpaquePointer?): Int
    fun GetOptionValue(optionId: COpaquePointer?, value0: COpaquePointer?): Int
    fun get_OptionIds(value0: COpaquePointer?): Int
    fun get_Id(value0: COpaquePointer?): Int
    fun get_LocalizedName(value0: COpaquePointer?): Int
    fun add_SpellCheckerChanged(handler0: COpaquePointer?, eventCookie: COpaquePointer?): Int
    fun remove_SpellCheckerChanged(eventCookie: UInt): Int
    fun GetOptionDescription(optionId: COpaquePointer?, value0: COpaquePointer?): Int
    fun ComprehensiveCheck(text: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6fd0b71u, 0xe2bcu, 0x4653u, 0x8d05f197e412770buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6fd0b71u, 0xe2bcu, 0x4653u, 0x8d05f197e412770buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).get_LanguageTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).Check(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).Suggest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).Ignore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).AutoCorrect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).GetOptionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).get_OptionIds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).get_LocalizedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).add_SpellCheckerChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpellCheckerImpl).remove_SpellCheckerChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).GetOptionDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerImpl).ComprehensiveCheck(a0, a1) } },
            ))
        }
    }
}

private fun abiISpellChecker2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpellChecker2(ptr: COpaquePointer) : ISpellChecker(ptr) {
    fun Remove(word: CPointer<*>?): Int = checkHresult(abiISpellChecker2_17(ptr, word))
    fun Remove(word: CValuesRef<*>?): Int = memScoped { Remove(word?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ed1c71u, 0x87f7u, 0x4378u, 0xa840c9200dacee47uL)
    }
}

interface ISpellChecker2Impl : ISpellCheckerImpl {
    fun Remove(word: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ed1c71u, 0x87f7u, 0x4378u, 0xa840c9200dacee47uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7ed1c71u, 0x87f7u, 0x4378u, 0xa840c9200dacee47uL), guidOf(0xb6fd0b71u, 0xe2bcu, 0x4653u, 0x8d05f197e412770buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).get_LanguageTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).Check(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).Suggest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).Ignore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).AutoCorrect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).GetOptionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).get_OptionIds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).get_LocalizedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).add_SpellCheckerChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpellChecker2Impl).remove_SpellCheckerChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).GetOptionDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).ComprehensiveCheck(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellChecker2Impl).Remove(a0) } },
            ))
        }
    }
}

private fun abiISpellCheckerChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpellCheckerChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(sender: CPointer<*>?): Int = checkHresult(abiISpellCheckerChangedEventHandler_3(ptr, sender))
    fun Invoke(sender: CValuesRef<*>?): Int = memScoped { Invoke(sender?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb83a5b0u, 0x792fu, 0x4eabu, 0x9799acf52c5ed08auL)
    }
}

interface ISpellCheckerChangedEventHandlerImpl {
    fun Invoke(sender: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb83a5b0u, 0x792fu, 0x4eabu, 0x9799acf52c5ed08auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb83a5b0u, 0x792fu, 0x4eabu, 0x9799acf52c5ed08auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerChangedEventHandlerImpl).Invoke(a0) } },
            ))
        }
    }
}

private fun abiISpellCheckerFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellCheckerFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpellCheckerFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpellCheckerFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SupportedLanguages(value0: CPointer<*>?): Int = checkHresult(abiISpellCheckerFactory_3(ptr, value0))
    fun get_SupportedLanguages(value0: CValuesRef<*>?): Int = memScoped { get_SupportedLanguages(value0?.getPointer(this)) }
    fun IsSupported(languageTag: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckerFactory_4(ptr, languageTag, value0))
    fun IsSupported(languageTag: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { IsSupported(languageTag?.getPointer(this), value0?.getPointer(this)) }
    fun CreateSpellChecker(languageTag: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiISpellCheckerFactory_5(ptr, languageTag, value0))
    fun CreateSpellChecker(languageTag: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { CreateSpellChecker(languageTag?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e018a9du, 0x2415u, 0x4677u, 0xbf08794ea61f94bbuL)
    }
}

interface ISpellCheckerFactoryImpl {
    fun get_SupportedLanguages(value0: COpaquePointer?): Int
    fun IsSupported(languageTag: COpaquePointer?, value0: COpaquePointer?): Int
    fun CreateSpellChecker(languageTag: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e018a9du, 0x2415u, 0x4677u, 0xbf08794ea61f94bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8e018a9du, 0x2415u, 0x4677u, 0xbf08794ea61f94bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellCheckerFactoryImpl).get_SupportedLanguages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerFactoryImpl).IsSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpellCheckerFactoryImpl).CreateSpellChecker(a0, a1) } },
            ))
        }
    }
}

private fun abiISpellingError_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellingError_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellingError_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpellingError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpellingError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_StartIndex(value0: CPointer<*>?): Int = checkHresult(abiISpellingError_3(ptr, value0))
    fun get_StartIndex(value0: CValuesRef<*>?): Int = memScoped { get_StartIndex(value0?.getPointer(this)) }
    fun get_Length(value0: CPointer<*>?): Int = checkHresult(abiISpellingError_4(ptr, value0))
    fun get_Length(value0: CValuesRef<*>?): Int = memScoped { get_Length(value0?.getPointer(this)) }
    fun get_CorrectiveAction(value0: CPointer<*>?): Int = checkHresult(abiISpellingError_5(ptr, value0))
    fun get_CorrectiveAction(value0: CValuesRef<*>?): Int = memScoped { get_CorrectiveAction(value0?.getPointer(this)) }
    fun get_Replacement(value0: CPointer<*>?): Int = checkHresult(abiISpellingError_6(ptr, value0))
    fun get_Replacement(value0: CValuesRef<*>?): Int = memScoped { get_Replacement(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7c82d61u, 0xfbe8u, 0x4b47u, 0x9b276c0d2e0de0a3uL)
    }
}

interface ISpellingErrorImpl {
    fun get_StartIndex(value0: COpaquePointer?): Int
    fun get_Length(value0: COpaquePointer?): Int
    fun get_CorrectiveAction(value0: COpaquePointer?): Int
    fun get_Replacement(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7c82d61u, 0xfbe8u, 0x4b47u, 0x9b276c0d2e0de0a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7c82d61u, 0xfbe8u, 0x4b47u, 0x9b276c0d2e0de0a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellingErrorImpl).get_StartIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellingErrorImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellingErrorImpl).get_CorrectiveAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpellingErrorImpl).get_Replacement(a0) } },
            ))
        }
    }
}

private fun abiIUserDictionariesRegistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserDictionariesRegistrar_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUserDictionariesRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterUserDictionary(dictionaryPath: CPointer<*>?, languageTag: CPointer<*>?): Int = checkHresult(abiIUserDictionariesRegistrar_3(ptr, dictionaryPath, languageTag))
    fun RegisterUserDictionary(dictionaryPath: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { RegisterUserDictionary(dictionaryPath?.getPointer(this), languageTag?.getPointer(this)) }
    fun UnregisterUserDictionary(dictionaryPath: CPointer<*>?, languageTag: CPointer<*>?): Int = checkHresult(abiIUserDictionariesRegistrar_4(ptr, dictionaryPath, languageTag))
    fun UnregisterUserDictionary(dictionaryPath: CValuesRef<*>?, languageTag: CValuesRef<*>?): Int = memScoped { UnregisterUserDictionary(dictionaryPath?.getPointer(this), languageTag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa176b85u, 0xe12u, 0x4844u, 0x8e1aeef1da77f586uL)
    }
}

interface IUserDictionariesRegistrarImpl {
    fun RegisterUserDictionary(dictionaryPath: COpaquePointer?, languageTag: COpaquePointer?): Int
    fun UnregisterUserDictionary(dictionaryPath: COpaquePointer?, languageTag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa176b85u, 0xe12u, 0x4844u, 0x8e1aeef1da77f586uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa176b85u, 0xe12u, 0x4844u, 0x8e1aeef1da77f586uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserDictionariesRegistrarImpl).RegisterUserDictionary(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUserDictionariesRegistrarImpl).UnregisterUserDictionary(a0, a1) } },
            ))
        }
    }
}

class LOCALESIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val lsUsb: CPointer<UIntVar> get() = arrayMemberAt(0L)
    val lsCsbDefault: CPointer<UIntVar> get() = arrayMemberAt(16L)
    val lsCsbSupported: CPointer<UIntVar> get() = arrayMemberAt(24L)
}

class MAPPING_DATA_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwStartIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEndIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwDescriptionLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwDataSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pszContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var prgActionIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwActionsCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var prgActionDisplayNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class MAPPING_ENUM_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var pszCategory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszInputLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszOutputLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszInputScript: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszOutputScript: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pszInputContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pszOutputContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class MAPPING_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var pszInputLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszOutputLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszInputScript: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszOutputScript: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszInputContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pszOutputContentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pszUILanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnRecognizeCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pRecognizeCallerData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwRecognizeCallerDataSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pfnActionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pActionCallerData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwActionCallerDataSize: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var dwServiceFlag: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class MAPPING_PROPERTY_BAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var prgResultRanges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwRangesCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pServiceData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwServiceDataSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pCallerData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwCallerDataSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class MAPPING_SERVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var pszCopyright: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wMajorVersion: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wMinorVersion: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var wBuildVersion: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var wStepVersion: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var dwInputContentTypesCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var prgInputContentTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwOutputContentTypesCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var prgOutputContentTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwInputLanguagesCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var prgInputLanguages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwOutputLanguagesCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var prgOutputLanguages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwInputScriptsCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var prgInputScripts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwOutputScriptsCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var prgOutputScripts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    val guid: GUID get() = memberAt(120L)
    var pszCategory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var dwPrivateDataSize: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var pPrivateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
}

typealias MIMECONTF = Int

const val MIMECONTF_MAILNEWS: Int = 1

const val MIMECONTF_BROWSER: Int = 2

const val MIMECONTF_MINIMAL: Int = 4

const val MIMECONTF_IMPORT: Int = 8

const val MIMECONTF_SAVABLE_MAILNEWS: Int = 256

const val MIMECONTF_SAVABLE_BROWSER: Int = 512

const val MIMECONTF_EXPORT: Int = 1024

const val MIMECONTF_PRIVCONVERTER: Int = 65536

const val MIMECONTF_VALID: Int = 131072

const val MIMECONTF_VALID_NLS: Int = 262144

const val MIMECONTF_MIME_IE4: Int = 268435456

const val MIMECONTF_MIME_LATEST: Int = 536870912

const val MIMECONTF_MIME_REGISTRY: Int = 1073741824

class MIMECPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(572, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uiCodePage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uiFamilyCodePage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val wszDescription: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val wszWebCharset: CPointer<UShortVar> get() = arrayMemberAt(140L)
    val wszHeaderCharset: CPointer<UShortVar> get() = arrayMemberAt(240L)
    val wszBodyCharset: CPointer<UShortVar> get() = arrayMemberAt(340L)
    val wszFixedWidthFont: CPointer<UShortVar> get() = arrayMemberAt(440L)
    val wszProportionalFont: CPointer<UShortVar> get() = arrayMemberAt(504L)
    var bGDICharset: UByte
        get() = memberAt<UByteVar>(568L).value
        set(value) {
            memberAt<UByteVar>(568L).value = value
        }
}

class MIMECSETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var uiCodePage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uiInternetEncoding: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val wszCharset: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

typealias MLCONVCHAR = Int

const val MLCONVCHARF_AUTODETECT: Int = 1

const val MLCONVCHARF_ENTITIZE: Int = 2

const val MLCONVCHARF_NCR_ENTITIZE: Int = 2

const val MLCONVCHARF_NAME_ENTITIZE: Int = 4

const val MLCONVCHARF_USEDEFCHAR: Int = 8

const val MLCONVCHARF_NOBESTFITCHARS: Int = 16

const val MLCONVCHARF_DETECTJPN: Int = 32

typealias MLCP = Int

const val MLDETECTF_MAILNEWS: Int = 1

const val MLDETECTF_BROWSER: Int = 2

const val MLDETECTF_VALID: Int = 4

const val MLDETECTF_VALID_NLS: Int = 8

const val MLDETECTF_PRESERVE_ORDER: Int = 16

const val MLDETECTF_PREFERRED_ONLY: Int = 32

const val MLDETECTF_FILTER_SPECIALCHAR: Int = 64

const val MLDETECTF_EURO_UTF8: Int = 128

typealias MLDETECTCP = Int

const val MLDETECTCP_NONE: Int = 0

const val MLDETECTCP_7BIT: Int = 1

const val MLDETECTCP_8BIT: Int = 2

const val MLDETECTCP_DBCS: Int = 4

const val MLDETECTCP_HTML: Int = 8

const val MLDETECTCP_NUMBER: Int = 16

typealias MLSTR_FLAGS = Int

const val MLSTR_READ: Int = 1

const val MLSTR_WRITE: Int = 2

typealias MULTI_BYTE_TO_WIDE_CHAR_FLAGS = UInt

const val MB_COMPOSITE: UInt = 0x2u

const val MB_ERR_INVALID_CHARS: UInt = 0x8u

const val MB_PRECOMPOSED: UInt = 0x1u

const val MB_USEGLYPHCHARS: UInt = 0x4u

class NEWTEXTMETRICEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    val ntmTm: windows.win32.graphics.gdi.NEWTEXTMETRICA get() = memberAt(0L)
    val ntmFontSig: FONTSIGNATURE get() = memberAt(72L)
}

class NEWTEXTMETRICEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    val ntmTm: windows.win32.graphics.gdi.NEWTEXTMETRICW get() = memberAt(0L)
    val ntmFontSig: FONTSIGNATURE get() = memberAt(76L)
}

class NLSVERSIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwNLSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNLSVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDefinedVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwEffectiveId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val guidCustomVersion: GUID get() = memberAt(16L)
}

class NLSVERSIONINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwNLSVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNLSVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDefinedVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwEffectiveId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val guidCustomVersion: GUID get() = memberAt(16L)
}

typealias NORM_FORM = Int

const val NormalizationOther: Int = 0

const val NormalizationC: Int = 1

const val NormalizationD: Int = 2

const val NormalizationKC: Int = 5

const val NormalizationKD: Int = 6

class NUMBERFMTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var NumDigits: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LeadingZero: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Grouping: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpDecimalSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpThousandSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NegativeOrder: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NUMBERFMTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var NumDigits: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LeadingZero: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Grouping: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpDecimalSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpThousandSep: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NegativeOrder: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class OPENTYPE_FEATURE_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var tagFeature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lParameter: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class RFC1766INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var lcid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszRfc1766: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszLocaleName: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

typealias SCRIPTCONTF = Int

const val sidDefault: Int = 0

const val sidMerge: Int = 1

const val sidAsciiSym: Int = 2

const val sidAsciiLatin: Int = 3

const val sidLatin: Int = 4

const val sidGreek: Int = 5

const val sidCyrillic: Int = 6

const val sidArmenian: Int = 7

const val sidHebrew: Int = 8

const val sidArabic: Int = 9

const val sidDevanagari: Int = 10

const val sidBengali: Int = 11

const val sidGurmukhi: Int = 12

const val sidGujarati: Int = 13

const val sidOriya: Int = 14

const val sidTamil: Int = 15

const val sidTelugu: Int = 16

const val sidKannada: Int = 17

const val sidMalayalam: Int = 18

const val sidThai: Int = 19

const val sidLao: Int = 20

const val sidTibetan: Int = 21

const val sidGeorgian: Int = 22

const val sidHangul: Int = 23

const val sidKana: Int = 24

const val sidBopomofo: Int = 25

const val sidHan: Int = 26

const val sidEthiopic: Int = 27

const val sidCanSyllabic: Int = 28

const val sidCherokee: Int = 29

const val sidYi: Int = 30

const val sidBraille: Int = 31

const val sidRunic: Int = 32

const val sidOgham: Int = 33

const val sidSinhala: Int = 34

const val sidSyriac: Int = 35

const val sidBurmese: Int = 36

const val sidKhmer: Int = 37

const val sidThaana: Int = 38

const val sidMongolian: Int = 39

const val sidUserDefined: Int = 40

const val sidLim: Int = 41

const val sidFEFirst: Int = 23

const val sidFELast: Int = 26

typealias SCRIPTFONTCONTF = Int

const val SCRIPTCONTF_FIXED_FONT: Int = 1

const val SCRIPTCONTF_PROPORTIONAL_FONT: Int = 2

const val SCRIPTCONTF_SCRIPT_USER: Int = 65536

const val SCRIPTCONTF_SCRIPT_HIDE: Int = 131072

const val SCRIPTCONTF_SCRIPT_SYSTEM: Int = 262144

class SCRIPTFONTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var scripts: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val wszFont: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class SCRIPTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 4)

    var ScriptId: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var uiCodePage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val wszDescription: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val wszFixedWidthFont: CPointer<UShortVar> get() = arrayMemberAt(104L)
    val wszProportionalFont: CPointer<UShortVar> get() = arrayMemberAt(168L)
}

class SCRIPT_ANALYSIS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val s: SCRIPT_STATE get() = memberAt(2L)
}

class SCRIPT_CHARPROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class SCRIPT_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SCRIPT_DIGITSUBSTITUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var _bitfield1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var _bitfield2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SCRIPT_FONTPROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cBytes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var wgBlank: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wgDefault: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wgInvalid: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wgKashida: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var iKashidaWidth: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class SCRIPT_GLYPHPROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    val sva: SCRIPT_VISATTR get() = memberAt(0L)
    var reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias SCRIPT_IS_COMPLEX_FLAGS = UInt

const val SIC_ASCIIDIGIT: UInt = 0x2u

const val SIC_COMPLEX: UInt = 0x1u

const val SIC_NEUTRAL: UInt = 0x4u

class SCRIPT_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iCharPos: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val a: SCRIPT_ANALYSIS get() = memberAt(4L)
}

typealias SCRIPT_JUSTIFY = Int

const val SCRIPT_JUSTIFY_NONE: Int = 0

const val SCRIPT_JUSTIFY_ARABIC_BLANK: Int = 1

const val SCRIPT_JUSTIFY_CHARACTER: Int = 2

const val SCRIPT_JUSTIFY_RESERVED1: Int = 3

const val SCRIPT_JUSTIFY_BLANK: Int = 4

const val SCRIPT_JUSTIFY_RESERVED2: Int = 5

const val SCRIPT_JUSTIFY_RESERVED3: Int = 6

const val SCRIPT_JUSTIFY_ARABIC_NORMAL: Int = 7

const val SCRIPT_JUSTIFY_ARABIC_KASHIDA: Int = 8

const val SCRIPT_JUSTIFY_ARABIC_ALEF: Int = 9

const val SCRIPT_JUSTIFY_ARABIC_HA: Int = 10

const val SCRIPT_JUSTIFY_ARABIC_RA: Int = 11

const val SCRIPT_JUSTIFY_ARABIC_BA: Int = 12

const val SCRIPT_JUSTIFY_ARABIC_BARA: Int = 13

const val SCRIPT_JUSTIFY_ARABIC_SEEN: Int = 14

const val SCRIPT_JUSTIFY_ARABIC_SEEN_M: Int = 15

class SCRIPT_LOGATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class SCRIPT_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var _bitfield1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var _bitfield2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SCRIPT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class SCRIPT_TABDEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cTabStops: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iScale: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pTabStops: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var iTabOrigin: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class SCRIPT_VISATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

typealias SYSGEOCLASS = Int

const val GEOCLASS_NATION: Int = 16

const val GEOCLASS_REGION: Int = 14

const val GEOCLASS_ALL: Int = 0

typealias SYSGEOTYPE = Int

const val GEO_NATION: Int = 1

const val GEO_LATITUDE: Int = 2

const val GEO_LONGITUDE: Int = 3

const val GEO_ISO2: Int = 4

const val GEO_ISO3: Int = 5

const val GEO_RFC1766: Int = 6

const val GEO_LCID: Int = 7

const val GEO_FRIENDLYNAME: Int = 8

const val GEO_OFFICIALNAME: Int = 9

const val GEO_TIMEZONES: Int = 10

const val GEO_OFFICIALLANGUAGES: Int = 11

const val GEO_ISO_UN_NUMBER: Int = 12

const val GEO_PARENT: Int = 13

const val GEO_DIALINGCODE: Int = 14

const val GEO_CURRENCYCODE: Int = 15

const val GEO_CURRENCYSYMBOL: Int = 16

const val GEO_NAME: Int = 17

const val GEO_ID: Int = 18

typealias SYSNLS_FUNCTION = Int

const val COMPARE_STRING: Int = 1

val SpellCheckerFactory: CValue<GUID> get() = guidOf(0x7ab36653u, 0x1796u, 0x484bu, 0xbdfae74f1db7c1dcuL)

class TEXTRANGE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var potfRecords: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cotfRecords: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias TIME_FORMAT_FLAGS = UInt

const val TIME_NOMINUTESORSECONDS: UInt = 0x1u

const val TIME_NOSECONDS: UInt = 0x2u

const val TIME_NOTIMEMARKER: UInt = 0x4u

const val TIME_FORCE24HOURFORMAT: UInt = 0x8u

typealias TRANSLATE_CHARSET_INFO_FLAGS = UInt

const val TCI_SRCCHARSET: UInt = 0x1u

const val TCI_SRCCODEPAGE: UInt = 0x2u

const val TCI_SRCFONTSIG: UInt = 0x3u

const val TCI_SRCLOCALE: UInt = 0x1000u

typealias UAcceptResult = Int

const val ULOC_ACCEPT_FAILED: Int = 0

const val ULOC_ACCEPT_VALID: Int = 1

const val ULOC_ACCEPT_FALLBACK: Int = 2

typealias UAlphabeticIndexLabelType = Int

const val U_ALPHAINDEX_NORMAL: Int = 0

const val U_ALPHAINDEX_UNDERFLOW: Int = 1

const val U_ALPHAINDEX_INFLOW: Int = 2

const val U_ALPHAINDEX_OVERFLOW: Int = 3

typealias UBiDi = Long

typealias UBiDiDirection = Int

const val UBIDI_LTR: Int = 0

const val UBIDI_RTL: Int = 1

const val UBIDI_MIXED: Int = 2

const val UBIDI_NEUTRAL: Int = 3

typealias UBiDiMirroring = Int

const val UBIDI_MIRRORING_OFF: Int = 0

const val UBIDI_MIRRORING_ON: Int = 1

typealias UBiDiOrder = Int

const val UBIDI_LOGICAL: Int = 0

const val UBIDI_VISUAL: Int = 1

typealias UBiDiReorderingMode = Int

const val UBIDI_REORDER_DEFAULT: Int = 0

const val UBIDI_REORDER_NUMBERS_SPECIAL: Int = 1

const val UBIDI_REORDER_GROUP_NUMBERS_WITH_R: Int = 2

const val UBIDI_REORDER_RUNS_ONLY: Int = 3

const val UBIDI_REORDER_INVERSE_NUMBERS_AS_L: Int = 4

const val UBIDI_REORDER_INVERSE_LIKE_DIRECT: Int = 5

const val UBIDI_REORDER_INVERSE_FOR_NUMBERS_SPECIAL: Int = 6

typealias UBiDiReorderingOption = Int

const val UBIDI_OPTION_DEFAULT: Int = 0

const val UBIDI_OPTION_INSERT_MARKS: Int = 1

const val UBIDI_OPTION_REMOVE_CONTROLS: Int = 2

const val UBIDI_OPTION_STREAMING: Int = 4

typealias UBiDiTransform = Long

typealias UBidiPairedBracketType = Int

const val U_BPT_NONE: Int = 0

const val U_BPT_OPEN: Int = 1

const val U_BPT_CLOSE: Int = 2

typealias UBlockCode = Int

const val UBLOCK_NO_BLOCK: Int = 0

const val UBLOCK_BASIC_LATIN: Int = 1

const val UBLOCK_LATIN_1_SUPPLEMENT: Int = 2

const val UBLOCK_LATIN_EXTENDED_A: Int = 3

const val UBLOCK_LATIN_EXTENDED_B: Int = 4

const val UBLOCK_IPA_EXTENSIONS: Int = 5

const val UBLOCK_SPACING_MODIFIER_LETTERS: Int = 6

const val UBLOCK_COMBINING_DIACRITICAL_MARKS: Int = 7

const val UBLOCK_GREEK: Int = 8

const val UBLOCK_CYRILLIC: Int = 9

const val UBLOCK_ARMENIAN: Int = 10

const val UBLOCK_HEBREW: Int = 11

const val UBLOCK_ARABIC: Int = 12

const val UBLOCK_SYRIAC: Int = 13

const val UBLOCK_THAANA: Int = 14

const val UBLOCK_DEVANAGARI: Int = 15

const val UBLOCK_BENGALI: Int = 16

const val UBLOCK_GURMUKHI: Int = 17

const val UBLOCK_GUJARATI: Int = 18

const val UBLOCK_ORIYA: Int = 19

const val UBLOCK_TAMIL: Int = 20

const val UBLOCK_TELUGU: Int = 21

const val UBLOCK_KANNADA: Int = 22

const val UBLOCK_MALAYALAM: Int = 23

const val UBLOCK_SINHALA: Int = 24

const val UBLOCK_THAI: Int = 25

const val UBLOCK_LAO: Int = 26

const val UBLOCK_TIBETAN: Int = 27

const val UBLOCK_MYANMAR: Int = 28

const val UBLOCK_GEORGIAN: Int = 29

const val UBLOCK_HANGUL_JAMO: Int = 30

const val UBLOCK_ETHIOPIC: Int = 31

const val UBLOCK_CHEROKEE: Int = 32

const val UBLOCK_UNIFIED_CANADIAN_ABORIGINAL_SYLLABICS: Int = 33

const val UBLOCK_OGHAM: Int = 34

const val UBLOCK_RUNIC: Int = 35

const val UBLOCK_KHMER: Int = 36

const val UBLOCK_MONGOLIAN: Int = 37

const val UBLOCK_LATIN_EXTENDED_ADDITIONAL: Int = 38

const val UBLOCK_GREEK_EXTENDED: Int = 39

const val UBLOCK_GENERAL_PUNCTUATION: Int = 40

const val UBLOCK_SUPERSCRIPTS_AND_SUBSCRIPTS: Int = 41

const val UBLOCK_CURRENCY_SYMBOLS: Int = 42

const val UBLOCK_COMBINING_MARKS_FOR_SYMBOLS: Int = 43

const val UBLOCK_LETTERLIKE_SYMBOLS: Int = 44

const val UBLOCK_NUMBER_FORMS: Int = 45

const val UBLOCK_ARROWS: Int = 46

const val UBLOCK_MATHEMATICAL_OPERATORS: Int = 47

const val UBLOCK_MISCELLANEOUS_TECHNICAL: Int = 48

const val UBLOCK_CONTROL_PICTURES: Int = 49

const val UBLOCK_OPTICAL_CHARACTER_RECOGNITION: Int = 50

const val UBLOCK_ENCLOSED_ALPHANUMERICS: Int = 51

const val UBLOCK_BOX_DRAWING: Int = 52

const val UBLOCK_BLOCK_ELEMENTS: Int = 53

const val UBLOCK_GEOMETRIC_SHAPES: Int = 54

const val UBLOCK_MISCELLANEOUS_SYMBOLS: Int = 55

const val UBLOCK_DINGBATS: Int = 56

const val UBLOCK_BRAILLE_PATTERNS: Int = 57

const val UBLOCK_CJK_RADICALS_SUPPLEMENT: Int = 58

const val UBLOCK_KANGXI_RADICALS: Int = 59

const val UBLOCK_IDEOGRAPHIC_DESCRIPTION_CHARACTERS: Int = 60

const val UBLOCK_CJK_SYMBOLS_AND_PUNCTUATION: Int = 61

const val UBLOCK_HIRAGANA: Int = 62

const val UBLOCK_KATAKANA: Int = 63

const val UBLOCK_BOPOMOFO: Int = 64

const val UBLOCK_HANGUL_COMPATIBILITY_JAMO: Int = 65

const val UBLOCK_KANBUN: Int = 66

const val UBLOCK_BOPOMOFO_EXTENDED: Int = 67

const val UBLOCK_ENCLOSED_CJK_LETTERS_AND_MONTHS: Int = 68

const val UBLOCK_CJK_COMPATIBILITY: Int = 69

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A: Int = 70

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS: Int = 71

const val UBLOCK_YI_SYLLABLES: Int = 72

const val UBLOCK_YI_RADICALS: Int = 73

const val UBLOCK_HANGUL_SYLLABLES: Int = 74

const val UBLOCK_HIGH_SURROGATES: Int = 75

const val UBLOCK_HIGH_PRIVATE_USE_SURROGATES: Int = 76

const val UBLOCK_LOW_SURROGATES: Int = 77

const val UBLOCK_PRIVATE_USE_AREA: Int = 78

const val UBLOCK_PRIVATE_USE: Int = 78

const val UBLOCK_CJK_COMPATIBILITY_IDEOGRAPHS: Int = 79

const val UBLOCK_ALPHABETIC_PRESENTATION_FORMS: Int = 80

const val UBLOCK_ARABIC_PRESENTATION_FORMS_A: Int = 81

const val UBLOCK_COMBINING_HALF_MARKS: Int = 82

const val UBLOCK_CJK_COMPATIBILITY_FORMS: Int = 83

const val UBLOCK_SMALL_FORM_VARIANTS: Int = 84

const val UBLOCK_ARABIC_PRESENTATION_FORMS_B: Int = 85

const val UBLOCK_SPECIALS: Int = 86

const val UBLOCK_HALFWIDTH_AND_FULLWIDTH_FORMS: Int = 87

const val UBLOCK_OLD_ITALIC: Int = 88

const val UBLOCK_GOTHIC: Int = 89

const val UBLOCK_DESERET: Int = 90

const val UBLOCK_BYZANTINE_MUSICAL_SYMBOLS: Int = 91

const val UBLOCK_MUSICAL_SYMBOLS: Int = 92

const val UBLOCK_MATHEMATICAL_ALPHANUMERIC_SYMBOLS: Int = 93

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B: Int = 94

const val UBLOCK_CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT: Int = 95

const val UBLOCK_TAGS: Int = 96

const val UBLOCK_CYRILLIC_SUPPLEMENT: Int = 97

const val UBLOCK_CYRILLIC_SUPPLEMENTARY: Int = 97

const val UBLOCK_TAGALOG: Int = 98

const val UBLOCK_HANUNOO: Int = 99

const val UBLOCK_BUHID: Int = 100

const val UBLOCK_TAGBANWA: Int = 101

const val UBLOCK_MISCELLANEOUS_MATHEMATICAL_SYMBOLS_A: Int = 102

const val UBLOCK_SUPPLEMENTAL_ARROWS_A: Int = 103

const val UBLOCK_SUPPLEMENTAL_ARROWS_B: Int = 104

const val UBLOCK_MISCELLANEOUS_MATHEMATICAL_SYMBOLS_B: Int = 105

const val UBLOCK_SUPPLEMENTAL_MATHEMATICAL_OPERATORS: Int = 106

const val UBLOCK_KATAKANA_PHONETIC_EXTENSIONS: Int = 107

const val UBLOCK_VARIATION_SELECTORS: Int = 108

const val UBLOCK_SUPPLEMENTARY_PRIVATE_USE_AREA_A: Int = 109

const val UBLOCK_SUPPLEMENTARY_PRIVATE_USE_AREA_B: Int = 110

const val UBLOCK_LIMBU: Int = 111

const val UBLOCK_TAI_LE: Int = 112

const val UBLOCK_KHMER_SYMBOLS: Int = 113

const val UBLOCK_PHONETIC_EXTENSIONS: Int = 114

const val UBLOCK_MISCELLANEOUS_SYMBOLS_AND_ARROWS: Int = 115

const val UBLOCK_YIJING_HEXAGRAM_SYMBOLS: Int = 116

const val UBLOCK_LINEAR_B_SYLLABARY: Int = 117

const val UBLOCK_LINEAR_B_IDEOGRAMS: Int = 118

const val UBLOCK_AEGEAN_NUMBERS: Int = 119

const val UBLOCK_UGARITIC: Int = 120

const val UBLOCK_SHAVIAN: Int = 121

const val UBLOCK_OSMANYA: Int = 122

const val UBLOCK_CYPRIOT_SYLLABARY: Int = 123

const val UBLOCK_TAI_XUAN_JING_SYMBOLS: Int = 124

const val UBLOCK_VARIATION_SELECTORS_SUPPLEMENT: Int = 125

const val UBLOCK_ANCIENT_GREEK_MUSICAL_NOTATION: Int = 126

const val UBLOCK_ANCIENT_GREEK_NUMBERS: Int = 127

const val UBLOCK_ARABIC_SUPPLEMENT: Int = 128

const val UBLOCK_BUGINESE: Int = 129

const val UBLOCK_CJK_STROKES: Int = 130

const val UBLOCK_COMBINING_DIACRITICAL_MARKS_SUPPLEMENT: Int = 131

const val UBLOCK_COPTIC: Int = 132

const val UBLOCK_ETHIOPIC_EXTENDED: Int = 133

const val UBLOCK_ETHIOPIC_SUPPLEMENT: Int = 134

const val UBLOCK_GEORGIAN_SUPPLEMENT: Int = 135

const val UBLOCK_GLAGOLITIC: Int = 136

const val UBLOCK_KHAROSHTHI: Int = 137

const val UBLOCK_MODIFIER_TONE_LETTERS: Int = 138

const val UBLOCK_NEW_TAI_LUE: Int = 139

const val UBLOCK_OLD_PERSIAN: Int = 140

const val UBLOCK_PHONETIC_EXTENSIONS_SUPPLEMENT: Int = 141

const val UBLOCK_SUPPLEMENTAL_PUNCTUATION: Int = 142

const val UBLOCK_SYLOTI_NAGRI: Int = 143

const val UBLOCK_TIFINAGH: Int = 144

const val UBLOCK_VERTICAL_FORMS: Int = 145

const val UBLOCK_NKO: Int = 146

const val UBLOCK_BALINESE: Int = 147

const val UBLOCK_LATIN_EXTENDED_C: Int = 148

const val UBLOCK_LATIN_EXTENDED_D: Int = 149

const val UBLOCK_PHAGS_PA: Int = 150

const val UBLOCK_PHOENICIAN: Int = 151

const val UBLOCK_CUNEIFORM: Int = 152

const val UBLOCK_CUNEIFORM_NUMBERS_AND_PUNCTUATION: Int = 153

const val UBLOCK_COUNTING_ROD_NUMERALS: Int = 154

const val UBLOCK_SUNDANESE: Int = 155

const val UBLOCK_LEPCHA: Int = 156

const val UBLOCK_OL_CHIKI: Int = 157

const val UBLOCK_CYRILLIC_EXTENDED_A: Int = 158

const val UBLOCK_VAI: Int = 159

const val UBLOCK_CYRILLIC_EXTENDED_B: Int = 160

const val UBLOCK_SAURASHTRA: Int = 161

const val UBLOCK_KAYAH_LI: Int = 162

const val UBLOCK_REJANG: Int = 163

const val UBLOCK_CHAM: Int = 164

const val UBLOCK_ANCIENT_SYMBOLS: Int = 165

const val UBLOCK_PHAISTOS_DISC: Int = 166

const val UBLOCK_LYCIAN: Int = 167

const val UBLOCK_CARIAN: Int = 168

const val UBLOCK_LYDIAN: Int = 169

const val UBLOCK_MAHJONG_TILES: Int = 170

const val UBLOCK_DOMINO_TILES: Int = 171

const val UBLOCK_SAMARITAN: Int = 172

const val UBLOCK_UNIFIED_CANADIAN_ABORIGINAL_SYLLABICS_EXTENDED: Int = 173

const val UBLOCK_TAI_THAM: Int = 174

const val UBLOCK_VEDIC_EXTENSIONS: Int = 175

const val UBLOCK_LISU: Int = 176

const val UBLOCK_BAMUM: Int = 177

const val UBLOCK_COMMON_INDIC_NUMBER_FORMS: Int = 178

const val UBLOCK_DEVANAGARI_EXTENDED: Int = 179

const val UBLOCK_HANGUL_JAMO_EXTENDED_A: Int = 180

const val UBLOCK_JAVANESE: Int = 181

const val UBLOCK_MYANMAR_EXTENDED_A: Int = 182

const val UBLOCK_TAI_VIET: Int = 183

const val UBLOCK_MEETEI_MAYEK: Int = 184

const val UBLOCK_HANGUL_JAMO_EXTENDED_B: Int = 185

const val UBLOCK_IMPERIAL_ARAMAIC: Int = 186

const val UBLOCK_OLD_SOUTH_ARABIAN: Int = 187

const val UBLOCK_AVESTAN: Int = 188

const val UBLOCK_INSCRIPTIONAL_PARTHIAN: Int = 189

const val UBLOCK_INSCRIPTIONAL_PAHLAVI: Int = 190

const val UBLOCK_OLD_TURKIC: Int = 191

const val UBLOCK_RUMI_NUMERAL_SYMBOLS: Int = 192

const val UBLOCK_KAITHI: Int = 193

const val UBLOCK_EGYPTIAN_HIEROGLYPHS: Int = 194

const val UBLOCK_ENCLOSED_ALPHANUMERIC_SUPPLEMENT: Int = 195

const val UBLOCK_ENCLOSED_IDEOGRAPHIC_SUPPLEMENT: Int = 196

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_C: Int = 197

const val UBLOCK_MANDAIC: Int = 198

const val UBLOCK_BATAK: Int = 199

const val UBLOCK_ETHIOPIC_EXTENDED_A: Int = 200

const val UBLOCK_BRAHMI: Int = 201

const val UBLOCK_BAMUM_SUPPLEMENT: Int = 202

const val UBLOCK_KANA_SUPPLEMENT: Int = 203

const val UBLOCK_PLAYING_CARDS: Int = 204

const val UBLOCK_MISCELLANEOUS_SYMBOLS_AND_PICTOGRAPHS: Int = 205

const val UBLOCK_EMOTICONS: Int = 206

const val UBLOCK_TRANSPORT_AND_MAP_SYMBOLS: Int = 207

const val UBLOCK_ALCHEMICAL_SYMBOLS: Int = 208

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_D: Int = 209

const val UBLOCK_ARABIC_EXTENDED_A: Int = 210

const val UBLOCK_ARABIC_MATHEMATICAL_ALPHABETIC_SYMBOLS: Int = 211

const val UBLOCK_CHAKMA: Int = 212

const val UBLOCK_MEETEI_MAYEK_EXTENSIONS: Int = 213

const val UBLOCK_MEROITIC_CURSIVE: Int = 214

const val UBLOCK_MEROITIC_HIEROGLYPHS: Int = 215

const val UBLOCK_MIAO: Int = 216

const val UBLOCK_SHARADA: Int = 217

const val UBLOCK_SORA_SOMPENG: Int = 218

const val UBLOCK_SUNDANESE_SUPPLEMENT: Int = 219

const val UBLOCK_TAKRI: Int = 220

const val UBLOCK_BASSA_VAH: Int = 221

const val UBLOCK_CAUCASIAN_ALBANIAN: Int = 222

const val UBLOCK_COPTIC_EPACT_NUMBERS: Int = 223

const val UBLOCK_COMBINING_DIACRITICAL_MARKS_EXTENDED: Int = 224

const val UBLOCK_DUPLOYAN: Int = 225

const val UBLOCK_ELBASAN: Int = 226

const val UBLOCK_GEOMETRIC_SHAPES_EXTENDED: Int = 227

const val UBLOCK_GRANTHA: Int = 228

const val UBLOCK_KHOJKI: Int = 229

const val UBLOCK_KHUDAWADI: Int = 230

const val UBLOCK_LATIN_EXTENDED_E: Int = 231

const val UBLOCK_LINEAR_A: Int = 232

const val UBLOCK_MAHAJANI: Int = 233

const val UBLOCK_MANICHAEAN: Int = 234

const val UBLOCK_MENDE_KIKAKUI: Int = 235

const val UBLOCK_MODI: Int = 236

const val UBLOCK_MRO: Int = 237

const val UBLOCK_MYANMAR_EXTENDED_B: Int = 238

const val UBLOCK_NABATAEAN: Int = 239

const val UBLOCK_OLD_NORTH_ARABIAN: Int = 240

const val UBLOCK_OLD_PERMIC: Int = 241

const val UBLOCK_ORNAMENTAL_DINGBATS: Int = 242

const val UBLOCK_PAHAWH_HMONG: Int = 243

const val UBLOCK_PALMYRENE: Int = 244

const val UBLOCK_PAU_CIN_HAU: Int = 245

const val UBLOCK_PSALTER_PAHLAVI: Int = 246

const val UBLOCK_SHORTHAND_FORMAT_CONTROLS: Int = 247

const val UBLOCK_SIDDHAM: Int = 248

const val UBLOCK_SINHALA_ARCHAIC_NUMBERS: Int = 249

const val UBLOCK_SUPPLEMENTAL_ARROWS_C: Int = 250

const val UBLOCK_TIRHUTA: Int = 251

const val UBLOCK_WARANG_CITI: Int = 252

const val UBLOCK_AHOM: Int = 253

const val UBLOCK_ANATOLIAN_HIEROGLYPHS: Int = 254

const val UBLOCK_CHEROKEE_SUPPLEMENT: Int = 255

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_E: Int = 256

const val UBLOCK_EARLY_DYNASTIC_CUNEIFORM: Int = 257

const val UBLOCK_HATRAN: Int = 258

const val UBLOCK_MULTANI: Int = 259

const val UBLOCK_OLD_HUNGARIAN: Int = 260

const val UBLOCK_SUPPLEMENTAL_SYMBOLS_AND_PICTOGRAPHS: Int = 261

const val UBLOCK_SUTTON_SIGNWRITING: Int = 262

const val UBLOCK_ADLAM: Int = 263

const val UBLOCK_BHAIKSUKI: Int = 264

const val UBLOCK_CYRILLIC_EXTENDED_C: Int = 265

const val UBLOCK_GLAGOLITIC_SUPPLEMENT: Int = 266

const val UBLOCK_IDEOGRAPHIC_SYMBOLS_AND_PUNCTUATION: Int = 267

const val UBLOCK_MARCHEN: Int = 268

const val UBLOCK_MONGOLIAN_SUPPLEMENT: Int = 269

const val UBLOCK_NEWA: Int = 270

const val UBLOCK_OSAGE: Int = 271

const val UBLOCK_TANGUT: Int = 272

const val UBLOCK_TANGUT_COMPONENTS: Int = 273

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_F: Int = 274

const val UBLOCK_KANA_EXTENDED_A: Int = 275

const val UBLOCK_MASARAM_GONDI: Int = 276

const val UBLOCK_NUSHU: Int = 277

const val UBLOCK_SOYOMBO: Int = 278

const val UBLOCK_SYRIAC_SUPPLEMENT: Int = 279

const val UBLOCK_ZANABAZAR_SQUARE: Int = 280

const val UBLOCK_CHESS_SYMBOLS: Int = 281

const val UBLOCK_DOGRA: Int = 282

const val UBLOCK_GEORGIAN_EXTENDED: Int = 283

const val UBLOCK_GUNJALA_GONDI: Int = 284

const val UBLOCK_HANIFI_ROHINGYA: Int = 285

const val UBLOCK_INDIC_SIYAQ_NUMBERS: Int = 286

const val UBLOCK_MAKASAR: Int = 287

const val UBLOCK_MAYAN_NUMERALS: Int = 288

const val UBLOCK_MEDEFAIDRIN: Int = 289

const val UBLOCK_OLD_SOGDIAN: Int = 290

const val UBLOCK_SOGDIAN: Int = 291

const val UBLOCK_EGYPTIAN_HIEROGLYPH_FORMAT_CONTROLS: Int = 292

const val UBLOCK_ELYMAIC: Int = 293

const val UBLOCK_NANDINAGARI: Int = 294

const val UBLOCK_NYIAKENG_PUACHUE_HMONG: Int = 295

const val UBLOCK_OTTOMAN_SIYAQ_NUMBERS: Int = 296

const val UBLOCK_SMALL_KANA_EXTENSION: Int = 297

const val UBLOCK_SYMBOLS_AND_PICTOGRAPHS_EXTENDED_A: Int = 298

const val UBLOCK_TAMIL_SUPPLEMENT: Int = 299

const val UBLOCK_WANCHO: Int = 300

const val UBLOCK_CHORASMIAN: Int = 301

const val UBLOCK_CJK_UNIFIED_IDEOGRAPHS_EXTENSION_G: Int = 302

const val UBLOCK_DIVES_AKURU: Int = 303

const val UBLOCK_KHITAN_SMALL_SCRIPT: Int = 304

const val UBLOCK_LISU_SUPPLEMENT: Int = 305

const val UBLOCK_SYMBOLS_FOR_LEGACY_COMPUTING: Int = 306

const val UBLOCK_TANGUT_SUPPLEMENT: Int = 307

const val UBLOCK_YEZIDI: Int = 308

const val UBLOCK_INVALID_CODE: Int = -1

typealias UBreakIterator = Long

typealias UBreakIteratorType = Int

const val UBRK_CHARACTER: Int = 0

const val UBRK_WORD: Int = 1

const val UBRK_LINE: Int = 2

const val UBRK_SENTENCE: Int = 3

typealias UCPMap = Long

typealias UCPMapRangeOption = Int

const val UCPMAP_RANGE_NORMAL: Int = 0

const val UCPMAP_RANGE_FIXED_LEAD_SURROGATES: Int = 1

const val UCPMAP_RANGE_FIXED_ALL_SURROGATES: Int = 2

class UCPTrie(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var index: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val data: UCPTrieData get() = memberAt(8L)
    var indexLength: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dataLength: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var highStart: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var shifted12HighStart: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var type: Byte
        get() = memberAt<ByteVar>(30L).value
        set(value) {
            memberAt<ByteVar>(30L).value = value
        }
    var valueWidth: Byte
        get() = memberAt<ByteVar>(31L).value
        set(value) {
            memberAt<ByteVar>(31L).value = value
        }
    var reserved32: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var reserved16: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var index3NullOffset: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var dataNullOffset: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var nullValue: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class UCPTrieData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ptr0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ptr16: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ptr32: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ptr8: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias UCPTrieType = Int

const val UCPTRIE_TYPE_ANY: Int = -1

const val UCPTRIE_TYPE_FAST: Int = 0

const val UCPTRIE_TYPE_SMALL: Int = 1

typealias UCPTrieValueWidth = Int

const val UCPTRIE_VALUE_BITS_ANY: Int = -1

const val UCPTRIE_VALUE_BITS_16: Int = 0

const val UCPTRIE_VALUE_BITS_32: Int = 1

const val UCPTRIE_VALUE_BITS_8: Int = 2

typealias UCalendarAMPMs = Int

const val UCAL_AM: Int = 0

const val UCAL_PM: Int = 1

typealias UCalendarAttribute = Int

const val UCAL_LENIENT: Int = 0

const val UCAL_FIRST_DAY_OF_WEEK: Int = 1

const val UCAL_MINIMAL_DAYS_IN_FIRST_WEEK: Int = 2

const val UCAL_REPEATED_WALL_TIME: Int = 3

const val UCAL_SKIPPED_WALL_TIME: Int = 4

typealias UCalendarDateFields = Int

const val UCAL_ERA: Int = 0

const val UCAL_YEAR: Int = 1

const val UCAL_MONTH: Int = 2

const val UCAL_WEEK_OF_YEAR: Int = 3

const val UCAL_WEEK_OF_MONTH: Int = 4

const val UCAL_DATE: Int = 5

const val UCAL_DAY_OF_YEAR: Int = 6

const val UCAL_DAY_OF_WEEK: Int = 7

const val UCAL_DAY_OF_WEEK_IN_MONTH: Int = 8

const val UCAL_AM_PM: Int = 9

const val UCAL_HOUR: Int = 10

const val UCAL_HOUR_OF_DAY: Int = 11

const val UCAL_MINUTE: Int = 12

const val UCAL_SECOND: Int = 13

const val UCAL_MILLISECOND: Int = 14

const val UCAL_ZONE_OFFSET: Int = 15

const val UCAL_DST_OFFSET: Int = 16

const val UCAL_YEAR_WOY: Int = 17

const val UCAL_DOW_LOCAL: Int = 18

const val UCAL_EXTENDED_YEAR: Int = 19

const val UCAL_JULIAN_DAY: Int = 20

const val UCAL_MILLISECONDS_IN_DAY: Int = 21

const val UCAL_IS_LEAP_MONTH: Int = 22

const val UCAL_FIELD_COUNT: Int = 23

const val UCAL_DAY_OF_MONTH: Int = 5

typealias UCalendarDaysOfWeek = Int

const val UCAL_SUNDAY: Int = 1

const val UCAL_MONDAY: Int = 2

const val UCAL_TUESDAY: Int = 3

const val UCAL_WEDNESDAY: Int = 4

const val UCAL_THURSDAY: Int = 5

const val UCAL_FRIDAY: Int = 6

const val UCAL_SATURDAY: Int = 7

typealias UCalendarDisplayNameType = Int

const val UCAL_STANDARD: Int = 0

const val UCAL_SHORT_STANDARD: Int = 1

const val UCAL_DST: Int = 2

const val UCAL_SHORT_DST: Int = 3

typealias UCalendarLimitType = Int

const val UCAL_MINIMUM: Int = 0

const val UCAL_MAXIMUM: Int = 1

const val UCAL_GREATEST_MINIMUM: Int = 2

const val UCAL_LEAST_MAXIMUM: Int = 3

const val UCAL_ACTUAL_MINIMUM: Int = 4

const val UCAL_ACTUAL_MAXIMUM: Int = 5

typealias UCalendarMonths = Int

const val UCAL_JANUARY: Int = 0

const val UCAL_FEBRUARY: Int = 1

const val UCAL_MARCH: Int = 2

const val UCAL_APRIL: Int = 3

const val UCAL_MAY: Int = 4

const val UCAL_JUNE: Int = 5

const val UCAL_JULY: Int = 6

const val UCAL_AUGUST: Int = 7

const val UCAL_SEPTEMBER: Int = 8

const val UCAL_OCTOBER: Int = 9

const val UCAL_NOVEMBER: Int = 10

const val UCAL_DECEMBER: Int = 11

const val UCAL_UNDECIMBER: Int = 12

typealias UCalendarType = Int

const val UCAL_TRADITIONAL: Int = 0

const val UCAL_DEFAULT: Int = 0

const val UCAL_GREGORIAN: Int = 1

typealias UCalendarWallTimeOption = Int

const val UCAL_WALLTIME_LAST: Int = 0

const val UCAL_WALLTIME_FIRST: Int = 1

const val UCAL_WALLTIME_NEXT_VALID: Int = 2

typealias UCalendarWeekdayType = Int

const val UCAL_WEEKDAY: Int = 0

const val UCAL_WEEKEND: Int = 1

const val UCAL_WEEKEND_ONSET: Int = 2

const val UCAL_WEEKEND_CEASE: Int = 3

typealias UCaseMap = Long

typealias UCharCategory = Int

const val U_UNASSIGNED: Int = 0

const val U_GENERAL_OTHER_TYPES: Int = 0

const val U_UPPERCASE_LETTER: Int = 1

const val U_LOWERCASE_LETTER: Int = 2

const val U_TITLECASE_LETTER: Int = 3

const val U_MODIFIER_LETTER: Int = 4

const val U_OTHER_LETTER: Int = 5

const val U_NON_SPACING_MARK: Int = 6

const val U_ENCLOSING_MARK: Int = 7

const val U_COMBINING_SPACING_MARK: Int = 8

const val U_DECIMAL_DIGIT_NUMBER: Int = 9

const val U_LETTER_NUMBER: Int = 10

const val U_OTHER_NUMBER: Int = 11

const val U_SPACE_SEPARATOR: Int = 12

const val U_LINE_SEPARATOR: Int = 13

const val U_PARAGRAPH_SEPARATOR: Int = 14

const val U_CONTROL_CHAR: Int = 15

const val U_FORMAT_CHAR: Int = 16

const val U_PRIVATE_USE_CHAR: Int = 17

const val U_SURROGATE: Int = 18

const val U_DASH_PUNCTUATION: Int = 19

const val U_START_PUNCTUATION: Int = 20

const val U_END_PUNCTUATION: Int = 21

const val U_CONNECTOR_PUNCTUATION: Int = 22

const val U_OTHER_PUNCTUATION: Int = 23

const val U_MATH_SYMBOL: Int = 24

const val U_CURRENCY_SYMBOL: Int = 25

const val U_MODIFIER_SYMBOL: Int = 26

const val U_OTHER_SYMBOL: Int = 27

const val U_INITIAL_PUNCTUATION: Int = 28

const val U_FINAL_PUNCTUATION: Int = 29

const val U_CHAR_CATEGORY_COUNT: Int = 30

typealias UCharDirection = Int

const val U_LEFT_TO_RIGHT: Int = 0

const val U_RIGHT_TO_LEFT: Int = 1

const val U_EUROPEAN_NUMBER: Int = 2

const val U_EUROPEAN_NUMBER_SEPARATOR: Int = 3

const val U_EUROPEAN_NUMBER_TERMINATOR: Int = 4

const val U_ARABIC_NUMBER: Int = 5

const val U_COMMON_NUMBER_SEPARATOR: Int = 6

const val U_BLOCK_SEPARATOR: Int = 7

const val U_SEGMENT_SEPARATOR: Int = 8

const val U_WHITE_SPACE_NEUTRAL: Int = 9

const val U_OTHER_NEUTRAL: Int = 10

const val U_LEFT_TO_RIGHT_EMBEDDING: Int = 11

const val U_LEFT_TO_RIGHT_OVERRIDE: Int = 12

const val U_RIGHT_TO_LEFT_ARABIC: Int = 13

const val U_RIGHT_TO_LEFT_EMBEDDING: Int = 14

const val U_RIGHT_TO_LEFT_OVERRIDE: Int = 15

const val U_POP_DIRECTIONAL_FORMAT: Int = 16

const val U_DIR_NON_SPACING_MARK: Int = 17

const val U_BOUNDARY_NEUTRAL: Int = 18

const val U_FIRST_STRONG_ISOLATE: Int = 19

const val U_LEFT_TO_RIGHT_ISOLATE: Int = 20

const val U_RIGHT_TO_LEFT_ISOLATE: Int = 21

const val U_POP_DIRECTIONAL_ISOLATE: Int = 22

class UCharIterator(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var length: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var start: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var index: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var limit: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var reservedField: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var getIndex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var move: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hasNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hasPrevious: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var current: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var previous: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var reservedFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var getState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var setState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias UCharIteratorOrigin = Int

const val UITER_START: Int = 0

const val UITER_CURRENT: Int = 1

const val UITER_LIMIT: Int = 2

const val UITER_ZERO: Int = 3

const val UITER_LENGTH: Int = 4

typealias UCharNameChoice = Int

const val U_UNICODE_CHAR_NAME: Int = 0

const val U_EXTENDED_CHAR_NAME: Int = 2

const val U_CHAR_NAME_ALIAS: Int = 3

typealias UCharsetDetector = Long

typealias UCharsetMatch = Long

typealias UColAttribute = Int

const val UCOL_FRENCH_COLLATION: Int = 0

const val UCOL_ALTERNATE_HANDLING: Int = 1

const val UCOL_CASE_FIRST: Int = 2

const val UCOL_CASE_LEVEL: Int = 3

const val UCOL_NORMALIZATION_MODE: Int = 4

const val UCOL_DECOMPOSITION_MODE: Int = 4

const val UCOL_STRENGTH: Int = 5

const val UCOL_NUMERIC_COLLATION: Int = 7

const val UCOL_ATTRIBUTE_COUNT: Int = 8

typealias UColAttributeValue = Int

const val UCOL_DEFAULT: Int = -1

const val UCOL_PRIMARY: Int = 0

const val UCOL_SECONDARY: Int = 1

const val UCOL_TERTIARY: Int = 2

const val UCOL_DEFAULT_STRENGTH: Int = 2

const val UCOL_CE_STRENGTH_LIMIT: Int = 3

const val UCOL_QUATERNARY: Int = 3

const val UCOL_IDENTICAL: Int = 15

const val UCOL_STRENGTH_LIMIT: Int = 16

const val UCOL_OFF: Int = 16

const val UCOL_ON: Int = 17

const val UCOL_SHIFTED: Int = 20

const val UCOL_NON_IGNORABLE: Int = 21

const val UCOL_LOWER_FIRST: Int = 24

const val UCOL_UPPER_FIRST: Int = 25

typealias UColBoundMode = Int

const val UCOL_BOUND_LOWER: Int = 0

const val UCOL_BOUND_UPPER: Int = 1

const val UCOL_BOUND_UPPER_LONG: Int = 2

typealias UColReorderCode = Int

const val UCOL_REORDER_CODE_DEFAULT: Int = -1

const val UCOL_REORDER_CODE_NONE: Int = 103

const val UCOL_REORDER_CODE_OTHERS: Int = 103

const val UCOL_REORDER_CODE_SPACE: Int = 4096

const val UCOL_REORDER_CODE_FIRST: Int = 4096

const val UCOL_REORDER_CODE_PUNCTUATION: Int = 4097

const val UCOL_REORDER_CODE_SYMBOL: Int = 4098

const val UCOL_REORDER_CODE_CURRENCY: Int = 4099

const val UCOL_REORDER_CODE_DIGIT: Int = 4100

typealias UColRuleOption = Int

const val UCOL_TAILORING_ONLY: Int = 0

const val UCOL_FULL_RULES: Int = 1

typealias UCollationElements = Long

typealias UCollationResult = Int

const val UCOL_EQUAL: Int = 0

const val UCOL_GREATER: Int = 1

const val UCOL_LESS: Int = -1

typealias UCollator = Long

typealias UConstrainedFieldPosition = Long

typealias UConverter = Long

typealias UConverterCallbackReason = Int

const val UCNV_UNASSIGNED: Int = 0

const val UCNV_ILLEGAL: Int = 1

const val UCNV_IRREGULAR: Int = 2

const val UCNV_RESET: Int = 3

const val UCNV_CLOSE: Int = 4

const val UCNV_CLONE: Int = 5

class UConverterFromUnicodeArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var flush: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var converter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var sourceLimit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var targetLimit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var offsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias UConverterPlatform = Int

const val UCNV_UNKNOWN: Int = -1

const val UCNV_IBM: Int = 0

typealias UConverterSelector = Long

class UConverterToUnicodeArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var flush: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var converter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var sourceLimit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var targetLimit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var offsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias UConverterType = Int

const val UCNV_UNSUPPORTED_CONVERTER: Int = -1

const val UCNV_SBCS: Int = 0

const val UCNV_DBCS: Int = 1

const val UCNV_MBCS: Int = 2

const val UCNV_LATIN_1: Int = 3

const val UCNV_UTF8: Int = 4

const val UCNV_UTF16_BigEndian: Int = 5

const val UCNV_UTF16_LittleEndian: Int = 6

const val UCNV_UTF32_BigEndian: Int = 7

const val UCNV_UTF32_LittleEndian: Int = 8

const val UCNV_EBCDIC_STATEFUL: Int = 9

const val UCNV_ISO_2022: Int = 10

const val UCNV_LMBCS_1: Int = 11

const val UCNV_LMBCS_2: Int = 12

const val UCNV_LMBCS_3: Int = 13

const val UCNV_LMBCS_4: Int = 14

const val UCNV_LMBCS_5: Int = 15

const val UCNV_LMBCS_6: Int = 16

const val UCNV_LMBCS_8: Int = 17

const val UCNV_LMBCS_11: Int = 18

const val UCNV_LMBCS_16: Int = 19

const val UCNV_LMBCS_17: Int = 20

const val UCNV_LMBCS_18: Int = 21

const val UCNV_LMBCS_19: Int = 22

const val UCNV_LMBCS_LAST: Int = 22

const val UCNV_HZ: Int = 23

const val UCNV_SCSU: Int = 24

const val UCNV_ISCII: Int = 25

const val UCNV_US_ASCII: Int = 26

const val UCNV_UTF7: Int = 27

const val UCNV_BOCU1: Int = 28

const val UCNV_UTF16: Int = 29

const val UCNV_UTF32: Int = 30

const val UCNV_CESU8: Int = 31

const val UCNV_IMAP_MAILBOX: Int = 32

const val UCNV_COMPOUND_TEXT: Int = 33

const val UCNV_NUMBER_OF_SUPPORTED_CONVERTER_TYPES: Int = 34

typealias UConverterUnicodeSet = Int

const val UCNV_ROUNDTRIP_SET: Int = 0

const val UCNV_ROUNDTRIP_AND_FALLBACK_SET: Int = 1

typealias UCurrCurrencyType = Int

const val UCURR_ALL: Int = 2147483647

const val UCURR_COMMON: Int = 1

const val UCURR_UNCOMMON: Int = 2

const val UCURR_DEPRECATED: Int = 4

const val UCURR_NON_DEPRECATED: Int = 8

typealias UCurrNameStyle = Int

const val UCURR_SYMBOL_NAME: Int = 0

const val UCURR_LONG_NAME: Int = 1

const val UCURR_NARROW_SYMBOL_NAME: Int = 2

const val UCURR_VARIANT_SYMBOL_NAME: Int = 3

typealias UCurrencySpacing = Int

const val UNUM_CURRENCY_MATCH: Int = 0

const val UNUM_CURRENCY_SURROUNDING_MATCH: Int = 1

const val UNUM_CURRENCY_INSERT: Int = 2

const val UNUM_CURRENCY_SPACING_COUNT: Int = 3

typealias UCurrencyUsage = Int

const val UCURR_USAGE_STANDARD: Int = 0

const val UCURR_USAGE_CASH: Int = 1

typealias UDateAbsoluteUnit = Int

const val UDAT_ABSOLUTE_SUNDAY: Int = 0

const val UDAT_ABSOLUTE_MONDAY: Int = 1

const val UDAT_ABSOLUTE_TUESDAY: Int = 2

const val UDAT_ABSOLUTE_WEDNESDAY: Int = 3

const val UDAT_ABSOLUTE_THURSDAY: Int = 4

const val UDAT_ABSOLUTE_FRIDAY: Int = 5

const val UDAT_ABSOLUTE_SATURDAY: Int = 6

const val UDAT_ABSOLUTE_DAY: Int = 7

const val UDAT_ABSOLUTE_WEEK: Int = 8

const val UDAT_ABSOLUTE_MONTH: Int = 9

const val UDAT_ABSOLUTE_YEAR: Int = 10

const val UDAT_ABSOLUTE_NOW: Int = 11

const val UDAT_ABSOLUTE_UNIT_COUNT: Int = 12

typealias UDateDirection = Int

const val UDAT_DIRECTION_LAST_2: Int = 0

const val UDAT_DIRECTION_LAST: Int = 1

const val UDAT_DIRECTION_THIS: Int = 2

const val UDAT_DIRECTION_NEXT: Int = 3

const val UDAT_DIRECTION_NEXT_2: Int = 4

const val UDAT_DIRECTION_PLAIN: Int = 5

const val UDAT_DIRECTION_COUNT: Int = 6

typealias UDateFormatBooleanAttribute = Int

const val UDAT_PARSE_ALLOW_WHITESPACE: Int = 0

const val UDAT_PARSE_ALLOW_NUMERIC: Int = 1

const val UDAT_PARSE_PARTIAL_LITERAL_MATCH: Int = 2

const val UDAT_PARSE_MULTIPLE_PATTERNS_FOR_MATCH: Int = 3

const val UDAT_BOOLEAN_ATTRIBUTE_COUNT: Int = 4

typealias UDateFormatField = Int

const val UDAT_ERA_FIELD: Int = 0

const val UDAT_YEAR_FIELD: Int = 1

const val UDAT_MONTH_FIELD: Int = 2

const val UDAT_DATE_FIELD: Int = 3

const val UDAT_HOUR_OF_DAY1_FIELD: Int = 4

const val UDAT_HOUR_OF_DAY0_FIELD: Int = 5

const val UDAT_MINUTE_FIELD: Int = 6

const val UDAT_SECOND_FIELD: Int = 7

const val UDAT_FRACTIONAL_SECOND_FIELD: Int = 8

const val UDAT_DAY_OF_WEEK_FIELD: Int = 9

const val UDAT_DAY_OF_YEAR_FIELD: Int = 10

const val UDAT_DAY_OF_WEEK_IN_MONTH_FIELD: Int = 11

const val UDAT_WEEK_OF_YEAR_FIELD: Int = 12

const val UDAT_WEEK_OF_MONTH_FIELD: Int = 13

const val UDAT_AM_PM_FIELD: Int = 14

const val UDAT_HOUR1_FIELD: Int = 15

const val UDAT_HOUR0_FIELD: Int = 16

const val UDAT_TIMEZONE_FIELD: Int = 17

const val UDAT_YEAR_WOY_FIELD: Int = 18

const val UDAT_DOW_LOCAL_FIELD: Int = 19

const val UDAT_EXTENDED_YEAR_FIELD: Int = 20

const val UDAT_JULIAN_DAY_FIELD: Int = 21

const val UDAT_MILLISECONDS_IN_DAY_FIELD: Int = 22

const val UDAT_TIMEZONE_RFC_FIELD: Int = 23

const val UDAT_TIMEZONE_GENERIC_FIELD: Int = 24

const val UDAT_STANDALONE_DAY_FIELD: Int = 25

const val UDAT_STANDALONE_MONTH_FIELD: Int = 26

const val UDAT_QUARTER_FIELD: Int = 27

const val UDAT_STANDALONE_QUARTER_FIELD: Int = 28

const val UDAT_TIMEZONE_SPECIAL_FIELD: Int = 29

const val UDAT_YEAR_NAME_FIELD: Int = 30

const val UDAT_TIMEZONE_LOCALIZED_GMT_OFFSET_FIELD: Int = 31

const val UDAT_TIMEZONE_ISO_FIELD: Int = 32

const val UDAT_TIMEZONE_ISO_LOCAL_FIELD: Int = 33

const val UDAT_AM_PM_MIDNIGHT_NOON_FIELD: Int = 35

const val UDAT_FLEXIBLE_DAY_PERIOD_FIELD: Int = 36

typealias UDateFormatHourCycle = Int

const val UDAT_HOUR_CYCLE_11: Int = 0

const val UDAT_HOUR_CYCLE_12: Int = 1

const val UDAT_HOUR_CYCLE_23: Int = 2

const val UDAT_HOUR_CYCLE_24: Int = 3

typealias UDateFormatStyle = Int

const val UDAT_FULL: Int = 0

const val UDAT_LONG: Int = 1

const val UDAT_MEDIUM: Int = 2

const val UDAT_SHORT: Int = 3

const val UDAT_DEFAULT: Int = 2

const val UDAT_RELATIVE: Int = 128

const val UDAT_FULL_RELATIVE: Int = 128

const val UDAT_LONG_RELATIVE: Int = 129

const val UDAT_MEDIUM_RELATIVE: Int = 130

const val UDAT_SHORT_RELATIVE: Int = 131

const val UDAT_NONE: Int = -1

const val UDAT_PATTERN: Int = -2

typealias UDateFormatSymbolType = Int

const val UDAT_ERAS: Int = 0

const val UDAT_MONTHS: Int = 1

const val UDAT_SHORT_MONTHS: Int = 2

const val UDAT_WEEKDAYS: Int = 3

const val UDAT_SHORT_WEEKDAYS: Int = 4

const val UDAT_AM_PMS: Int = 5

const val UDAT_LOCALIZED_CHARS: Int = 6

const val UDAT_ERA_NAMES: Int = 7

const val UDAT_NARROW_MONTHS: Int = 8

const val UDAT_NARROW_WEEKDAYS: Int = 9

const val UDAT_STANDALONE_MONTHS: Int = 10

const val UDAT_STANDALONE_SHORT_MONTHS: Int = 11

const val UDAT_STANDALONE_NARROW_MONTHS: Int = 12

const val UDAT_STANDALONE_WEEKDAYS: Int = 13

const val UDAT_STANDALONE_SHORT_WEEKDAYS: Int = 14

const val UDAT_STANDALONE_NARROW_WEEKDAYS: Int = 15

const val UDAT_QUARTERS: Int = 16

const val UDAT_SHORT_QUARTERS: Int = 17

const val UDAT_STANDALONE_QUARTERS: Int = 18

const val UDAT_STANDALONE_SHORT_QUARTERS: Int = 19

const val UDAT_SHORTER_WEEKDAYS: Int = 20

const val UDAT_STANDALONE_SHORTER_WEEKDAYS: Int = 21

const val UDAT_CYCLIC_YEARS_WIDE: Int = 22

const val UDAT_CYCLIC_YEARS_ABBREVIATED: Int = 23

const val UDAT_CYCLIC_YEARS_NARROW: Int = 24

const val UDAT_ZODIAC_NAMES_WIDE: Int = 25

const val UDAT_ZODIAC_NAMES_ABBREVIATED: Int = 26

const val UDAT_ZODIAC_NAMES_NARROW: Int = 27

const val UDAT_NARROW_QUARTERS: Int = 28

const val UDAT_STANDALONE_NARROW_QUARTERS: Int = 29

typealias UDateFormatSymbols = Long

typealias UDateIntervalFormat = Long

typealias UDateRelativeDateTimeFormatterStyle = Int

const val UDAT_STYLE_LONG: Int = 0

const val UDAT_STYLE_SHORT: Int = 1

const val UDAT_STYLE_NARROW: Int = 2

typealias UDateRelativeUnit = Int

const val UDAT_RELATIVE_SECONDS: Int = 0

const val UDAT_RELATIVE_MINUTES: Int = 1

const val UDAT_RELATIVE_HOURS: Int = 2

const val UDAT_RELATIVE_DAYS: Int = 3

const val UDAT_RELATIVE_WEEKS: Int = 4

const val UDAT_RELATIVE_MONTHS: Int = 5

const val UDAT_RELATIVE_YEARS: Int = 6

const val UDAT_RELATIVE_UNIT_COUNT: Int = 7

typealias UDateTimePGDisplayWidth = Int

const val UDATPG_WIDE: Int = 0

const val UDATPG_ABBREVIATED: Int = 1

const val UDATPG_NARROW: Int = 2

typealias UDateTimePatternConflict = Int

const val UDATPG_NO_CONFLICT: Int = 0

const val UDATPG_BASE_CONFLICT: Int = 1

const val UDATPG_CONFLICT: Int = 2

typealias UDateTimePatternField = Int

const val UDATPG_ERA_FIELD: Int = 0

const val UDATPG_YEAR_FIELD: Int = 1

const val UDATPG_QUARTER_FIELD: Int = 2

const val UDATPG_MONTH_FIELD: Int = 3

const val UDATPG_WEEK_OF_YEAR_FIELD: Int = 4

const val UDATPG_WEEK_OF_MONTH_FIELD: Int = 5

const val UDATPG_WEEKDAY_FIELD: Int = 6

const val UDATPG_DAY_OF_YEAR_FIELD: Int = 7

const val UDATPG_DAY_OF_WEEK_IN_MONTH_FIELD: Int = 8

const val UDATPG_DAY_FIELD: Int = 9

const val UDATPG_DAYPERIOD_FIELD: Int = 10

const val UDATPG_HOUR_FIELD: Int = 11

const val UDATPG_MINUTE_FIELD: Int = 12

const val UDATPG_SECOND_FIELD: Int = 13

const val UDATPG_FRACTIONAL_SECOND_FIELD: Int = 14

const val UDATPG_ZONE_FIELD: Int = 15

const val UDATPG_FIELD_COUNT: Int = 16

typealias UDateTimePatternMatchOptions = Int

const val UDATPG_MATCH_NO_OPTIONS: Int = 0

const val UDATPG_MATCH_HOUR_FIELD_LENGTH: Int = 2048

const val UDATPG_MATCH_ALL_FIELDS_LENGTH: Int = 65535

typealias UDateTimeScale = Int

const val UDTS_JAVA_TIME: Int = 0

const val UDTS_UNIX_TIME: Int = 1

const val UDTS_ICU4C_TIME: Int = 2

const val UDTS_WINDOWS_FILE_TIME: Int = 3

const val UDTS_DOTNET_DATE_TIME: Int = 4

const val UDTS_MAC_OLD_TIME: Int = 5

const val UDTS_MAC_TIME: Int = 6

const val UDTS_EXCEL_TIME: Int = 7

const val UDTS_DB2_TIME: Int = 8

const val UDTS_UNIX_MICROSECONDS_TIME: Int = 9

typealias UDecompositionType = Int

const val U_DT_NONE: Int = 0

const val U_DT_CANONICAL: Int = 1

const val U_DT_COMPAT: Int = 2

const val U_DT_CIRCLE: Int = 3

const val U_DT_FINAL: Int = 4

const val U_DT_FONT: Int = 5

const val U_DT_FRACTION: Int = 6

const val U_DT_INITIAL: Int = 7

const val U_DT_ISOLATED: Int = 8

const val U_DT_MEDIAL: Int = 9

const val U_DT_NARROW: Int = 10

const val U_DT_NOBREAK: Int = 11

const val U_DT_SMALL: Int = 12

const val U_DT_SQUARE: Int = 13

const val U_DT_SUB: Int = 14

const val U_DT_SUPER: Int = 15

const val U_DT_VERTICAL: Int = 16

const val U_DT_WIDE: Int = 17

typealias UDialectHandling = Int

const val ULDN_STANDARD_NAMES: Int = 0

const val ULDN_DIALECT_NAMES: Int = 1

typealias UDisplayContext = Int

const val UDISPCTX_STANDARD_NAMES: Int = 0

const val UDISPCTX_DIALECT_NAMES: Int = 1

const val UDISPCTX_CAPITALIZATION_NONE: Int = 256

const val UDISPCTX_CAPITALIZATION_FOR_MIDDLE_OF_SENTENCE: Int = 257

const val UDISPCTX_CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE: Int = 258

const val UDISPCTX_CAPITALIZATION_FOR_UI_LIST_OR_MENU: Int = 259

const val UDISPCTX_CAPITALIZATION_FOR_STANDALONE: Int = 260

const val UDISPCTX_LENGTH_FULL: Int = 512

const val UDISPCTX_LENGTH_SHORT: Int = 513

const val UDISPCTX_SUBSTITUTE: Int = 768

const val UDISPCTX_NO_SUBSTITUTE: Int = 769

typealias UDisplayContextType = Int

const val UDISPCTX_TYPE_DIALECT_HANDLING: Int = 0

const val UDISPCTX_TYPE_CAPITALIZATION: Int = 1

const val UDISPCTX_TYPE_DISPLAY_LENGTH: Int = 2

const val UDISPCTX_TYPE_SUBSTITUTE_HANDLING: Int = 3

typealias UEastAsianWidth = Int

const val U_EA_NEUTRAL: Int = 0

const val U_EA_AMBIGUOUS: Int = 1

const val U_EA_HALFWIDTH: Int = 2

const val U_EA_FULLWIDTH: Int = 3

const val U_EA_NARROW: Int = 4

const val U_EA_WIDE: Int = 5

typealias UEnumeration = Long

typealias UErrorCode = Int

const val U_USING_FALLBACK_WARNING: Int = -128

const val U_ERROR_WARNING_START: Int = -128

const val U_USING_DEFAULT_WARNING: Int = -127

const val U_SAFECLONE_ALLOCATED_WARNING: Int = -126

const val U_STATE_OLD_WARNING: Int = -125

const val U_STRING_NOT_TERMINATED_WARNING: Int = -124

const val U_SORT_KEY_TOO_SHORT_WARNING: Int = -123

const val U_AMBIGUOUS_ALIAS_WARNING: Int = -122

const val U_DIFFERENT_UCA_VERSION: Int = -121

const val U_PLUGIN_CHANGED_LEVEL_WARNING: Int = -120

const val U_ZERO_ERROR: Int = 0

const val U_ILLEGAL_ARGUMENT_ERROR: Int = 1

const val U_MISSING_RESOURCE_ERROR: Int = 2

const val U_INVALID_FORMAT_ERROR: Int = 3

const val U_FILE_ACCESS_ERROR: Int = 4

const val U_INTERNAL_PROGRAM_ERROR: Int = 5

const val U_MESSAGE_PARSE_ERROR: Int = 6

const val U_MEMORY_ALLOCATION_ERROR: Int = 7

const val U_INDEX_OUTOFBOUNDS_ERROR: Int = 8

const val U_PARSE_ERROR: Int = 9

const val U_INVALID_CHAR_FOUND: Int = 10

const val U_TRUNCATED_CHAR_FOUND: Int = 11

const val U_ILLEGAL_CHAR_FOUND: Int = 12

const val U_INVALID_TABLE_FORMAT: Int = 13

const val U_INVALID_TABLE_FILE: Int = 14

const val U_BUFFER_OVERFLOW_ERROR: Int = 15

const val U_UNSUPPORTED_ERROR: Int = 16

const val U_RESOURCE_TYPE_MISMATCH: Int = 17

const val U_ILLEGAL_ESCAPE_SEQUENCE: Int = 18

const val U_UNSUPPORTED_ESCAPE_SEQUENCE: Int = 19

const val U_NO_SPACE_AVAILABLE: Int = 20

const val U_CE_NOT_FOUND_ERROR: Int = 21

const val U_PRIMARY_TOO_LONG_ERROR: Int = 22

const val U_STATE_TOO_OLD_ERROR: Int = 23

const val U_TOO_MANY_ALIASES_ERROR: Int = 24

const val U_ENUM_OUT_OF_SYNC_ERROR: Int = 25

const val U_INVARIANT_CONVERSION_ERROR: Int = 26

const val U_INVALID_STATE_ERROR: Int = 27

const val U_COLLATOR_VERSION_MISMATCH: Int = 28

const val U_USELESS_COLLATOR_ERROR: Int = 29

const val U_NO_WRITE_PERMISSION: Int = 30

const val U_INPUT_TOO_LONG_ERROR: Int = 31

const val U_BAD_VARIABLE_DEFINITION: Int = 65536

const val U_PARSE_ERROR_START: Int = 65536

const val U_MALFORMED_RULE: Int = 65537

const val U_MALFORMED_SET: Int = 65538

const val U_MALFORMED_SYMBOL_REFERENCE: Int = 65539

const val U_MALFORMED_UNICODE_ESCAPE: Int = 65540

const val U_MALFORMED_VARIABLE_DEFINITION: Int = 65541

const val U_MALFORMED_VARIABLE_REFERENCE: Int = 65542

const val U_MISMATCHED_SEGMENT_DELIMITERS: Int = 65543

const val U_MISPLACED_ANCHOR_START: Int = 65544

const val U_MISPLACED_CURSOR_OFFSET: Int = 65545

const val U_MISPLACED_QUANTIFIER: Int = 65546

const val U_MISSING_OPERATOR: Int = 65547

const val U_MISSING_SEGMENT_CLOSE: Int = 65548

const val U_MULTIPLE_ANTE_CONTEXTS: Int = 65549

const val U_MULTIPLE_CURSORS: Int = 65550

const val U_MULTIPLE_POST_CONTEXTS: Int = 65551

const val U_TRAILING_BACKSLASH: Int = 65552

const val U_UNDEFINED_SEGMENT_REFERENCE: Int = 65553

const val U_UNDEFINED_VARIABLE: Int = 65554

const val U_UNQUOTED_SPECIAL: Int = 65555

const val U_UNTERMINATED_QUOTE: Int = 65556

const val U_RULE_MASK_ERROR: Int = 65557

const val U_MISPLACED_COMPOUND_FILTER: Int = 65558

const val U_MULTIPLE_COMPOUND_FILTERS: Int = 65559

const val U_INVALID_RBT_SYNTAX: Int = 65560

const val U_INVALID_PROPERTY_PATTERN: Int = 65561

const val U_MALFORMED_PRAGMA: Int = 65562

const val U_UNCLOSED_SEGMENT: Int = 65563

const val U_ILLEGAL_CHAR_IN_SEGMENT: Int = 65564

const val U_VARIABLE_RANGE_EXHAUSTED: Int = 65565

const val U_VARIABLE_RANGE_OVERLAP: Int = 65566

const val U_ILLEGAL_CHARACTER: Int = 65567

const val U_INTERNAL_TRANSLITERATOR_ERROR: Int = 65568

const val U_INVALID_ID: Int = 65569

const val U_INVALID_FUNCTION: Int = 65570

const val U_UNEXPECTED_TOKEN: Int = 65792

const val U_FMT_PARSE_ERROR_START: Int = 65792

const val U_MULTIPLE_DECIMAL_SEPARATORS: Int = 65793

const val U_MULTIPLE_DECIMAL_SEPERATORS: Int = 65793

const val U_MULTIPLE_EXPONENTIAL_SYMBOLS: Int = 65794

const val U_MALFORMED_EXPONENTIAL_PATTERN: Int = 65795

const val U_MULTIPLE_PERCENT_SYMBOLS: Int = 65796

const val U_MULTIPLE_PERMILL_SYMBOLS: Int = 65797

const val U_MULTIPLE_PAD_SPECIFIERS: Int = 65798

const val U_PATTERN_SYNTAX_ERROR: Int = 65799

const val U_ILLEGAL_PAD_POSITION: Int = 65800

const val U_UNMATCHED_BRACES: Int = 65801

const val U_UNSUPPORTED_PROPERTY: Int = 65802

const val U_UNSUPPORTED_ATTRIBUTE: Int = 65803

const val U_ARGUMENT_TYPE_MISMATCH: Int = 65804

const val U_DUPLICATE_KEYWORD: Int = 65805

const val U_UNDEFINED_KEYWORD: Int = 65806

const val U_DEFAULT_KEYWORD_MISSING: Int = 65807

const val U_DECIMAL_NUMBER_SYNTAX_ERROR: Int = 65808

const val U_FORMAT_INEXACT_ERROR: Int = 65809

const val U_NUMBER_ARG_OUTOFBOUNDS_ERROR: Int = 65810

const val U_NUMBER_SKELETON_SYNTAX_ERROR: Int = 65811

const val U_BRK_INTERNAL_ERROR: Int = 66048

const val U_BRK_ERROR_START: Int = 66048

const val U_BRK_HEX_DIGITS_EXPECTED: Int = 66049

const val U_BRK_SEMICOLON_EXPECTED: Int = 66050

const val U_BRK_RULE_SYNTAX: Int = 66051

const val U_BRK_UNCLOSED_SET: Int = 66052

const val U_BRK_ASSIGN_ERROR: Int = 66053

const val U_BRK_VARIABLE_REDFINITION: Int = 66054

const val U_BRK_MISMATCHED_PAREN: Int = 66055

const val U_BRK_NEW_LINE_IN_QUOTED_STRING: Int = 66056

const val U_BRK_UNDEFINED_VARIABLE: Int = 66057

const val U_BRK_INIT_ERROR: Int = 66058

const val U_BRK_RULE_EMPTY_SET: Int = 66059

const val U_BRK_UNRECOGNIZED_OPTION: Int = 66060

const val U_BRK_MALFORMED_RULE_TAG: Int = 66061

const val U_REGEX_INTERNAL_ERROR: Int = 66304

const val U_REGEX_ERROR_START: Int = 66304

const val U_REGEX_RULE_SYNTAX: Int = 66305

const val U_REGEX_INVALID_STATE: Int = 66306

const val U_REGEX_BAD_ESCAPE_SEQUENCE: Int = 66307

const val U_REGEX_PROPERTY_SYNTAX: Int = 66308

const val U_REGEX_UNIMPLEMENTED: Int = 66309

const val U_REGEX_MISMATCHED_PAREN: Int = 66310

const val U_REGEX_NUMBER_TOO_BIG: Int = 66311

const val U_REGEX_BAD_INTERVAL: Int = 66312

const val U_REGEX_MAX_LT_MIN: Int = 66313

const val U_REGEX_INVALID_BACK_REF: Int = 66314

const val U_REGEX_INVALID_FLAG: Int = 66315

const val U_REGEX_LOOK_BEHIND_LIMIT: Int = 66316

const val U_REGEX_SET_CONTAINS_STRING: Int = 66317

const val U_REGEX_MISSING_CLOSE_BRACKET: Int = 66319

const val U_REGEX_INVALID_RANGE: Int = 66320

const val U_REGEX_STACK_OVERFLOW: Int = 66321

const val U_REGEX_TIME_OUT: Int = 66322

const val U_REGEX_STOPPED_BY_CALLER: Int = 66323

const val U_REGEX_PATTERN_TOO_BIG: Int = 66324

const val U_REGEX_INVALID_CAPTURE_GROUP_NAME: Int = 66325

const val U_IDNA_PROHIBITED_ERROR: Int = 66560

const val U_IDNA_ERROR_START: Int = 66560

const val U_IDNA_UNASSIGNED_ERROR: Int = 66561

const val U_IDNA_CHECK_BIDI_ERROR: Int = 66562

const val U_IDNA_STD3_ASCII_RULES_ERROR: Int = 66563

const val U_IDNA_ACE_PREFIX_ERROR: Int = 66564

const val U_IDNA_VERIFICATION_ERROR: Int = 66565

const val U_IDNA_LABEL_TOO_LONG_ERROR: Int = 66566

const val U_IDNA_ZERO_LENGTH_LABEL_ERROR: Int = 66567

const val U_IDNA_DOMAIN_NAME_TOO_LONG_ERROR: Int = 66568

const val U_STRINGPREP_PROHIBITED_ERROR: Int = 66560

const val U_STRINGPREP_UNASSIGNED_ERROR: Int = 66561

const val U_STRINGPREP_CHECK_BIDI_ERROR: Int = 66562

const val U_PLUGIN_ERROR_START: Int = 66816

const val U_PLUGIN_TOO_HIGH: Int = 66816

const val U_PLUGIN_DIDNT_SET_LEVEL: Int = 66817

typealias UFieldCategory = Int

const val UFIELD_CATEGORY_UNDEFINED: Int = 0

const val UFIELD_CATEGORY_DATE: Int = 1

const val UFIELD_CATEGORY_NUMBER: Int = 2

const val UFIELD_CATEGORY_LIST: Int = 3

const val UFIELD_CATEGORY_RELATIVE_DATETIME: Int = 4

const val UFIELD_CATEGORY_DATE_INTERVAL: Int = 5

const val UFIELD_CATEGORY_LIST_SPAN: Int = 4099

const val UFIELD_CATEGORY_DATE_INTERVAL_SPAN: Int = 4101

const val UFIELD_CATEGORY_NUMBER_RANGE_SPAN: Int = 4098

class UFieldPosition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var field: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var beginIndex: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var endIndex: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias UFieldPositionIterator = Long

typealias UFormattableType = Int

const val UFMT_DATE: Int = 0

const val UFMT_DOUBLE: Int = 1

const val UFMT_LONG: Int = 2

const val UFMT_STRING: Int = 3

const val UFMT_ARRAY: Int = 4

const val UFMT_INT64: Int = 5

const val UFMT_OBJECT: Int = 6

typealias UFormattedDateInterval = Long

typealias UFormattedList = Long

typealias UFormattedNumber = Long

typealias UFormattedNumberRange = Long

typealias UFormattedRelativeDateTime = Long

typealias UFormattedValue = Long

typealias UGender = Int

const val UGENDER_MALE: Int = 0

const val UGENDER_FEMALE: Int = 1

const val UGENDER_OTHER: Int = 2

typealias UGenderInfo = Long

typealias UGraphemeClusterBreak = Int

const val U_GCB_OTHER: Int = 0

const val U_GCB_CONTROL: Int = 1

const val U_GCB_CR: Int = 2

const val U_GCB_EXTEND: Int = 3

const val U_GCB_L: Int = 4

const val U_GCB_LF: Int = 5

const val U_GCB_LV: Int = 6

const val U_GCB_LVT: Int = 7

const val U_GCB_T: Int = 8

const val U_GCB_V: Int = 9

const val U_GCB_SPACING_MARK: Int = 10

const val U_GCB_PREPEND: Int = 11

const val U_GCB_REGIONAL_INDICATOR: Int = 12

const val U_GCB_E_BASE: Int = 13

const val U_GCB_E_BASE_GAZ: Int = 14

const val U_GCB_E_MODIFIER: Int = 15

const val U_GCB_GLUE_AFTER_ZWJ: Int = 16

const val U_GCB_ZWJ: Int = 17

typealias UHangulSyllableType = Int

const val U_HST_NOT_APPLICABLE: Int = 0

const val U_HST_LEADING_JAMO: Int = 1

const val U_HST_VOWEL_JAMO: Int = 2

const val U_HST_TRAILING_JAMO: Int = 3

const val U_HST_LV_SYLLABLE: Int = 4

const val U_HST_LVT_SYLLABLE: Int = 5

typealias UHashtable = Long

typealias UIDNA = Long

class UIDNAInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var size: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var isTransitionalDifferent: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var reservedB3: Byte
        get() = memberAt<ByteVar>(3L).value
        set(value) {
            memberAt<ByteVar>(3L).value = value
        }
    var errors: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var reservedI2: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var reservedI3: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias UIndicPositionalCategory = Int

const val U_INPC_NA: Int = 0

const val U_INPC_BOTTOM: Int = 1

const val U_INPC_BOTTOM_AND_LEFT: Int = 2

const val U_INPC_BOTTOM_AND_RIGHT: Int = 3

const val U_INPC_LEFT: Int = 4

const val U_INPC_LEFT_AND_RIGHT: Int = 5

const val U_INPC_OVERSTRUCK: Int = 6

const val U_INPC_RIGHT: Int = 7

const val U_INPC_TOP: Int = 8

const val U_INPC_TOP_AND_BOTTOM: Int = 9

const val U_INPC_TOP_AND_BOTTOM_AND_RIGHT: Int = 10

const val U_INPC_TOP_AND_LEFT: Int = 11

const val U_INPC_TOP_AND_LEFT_AND_RIGHT: Int = 12

const val U_INPC_TOP_AND_RIGHT: Int = 13

const val U_INPC_VISUAL_ORDER_LEFT: Int = 14

const val U_INPC_TOP_AND_BOTTOM_AND_LEFT: Int = 15

typealias UIndicSyllabicCategory = Int

const val U_INSC_OTHER: Int = 0

const val U_INSC_AVAGRAHA: Int = 1

const val U_INSC_BINDU: Int = 2

const val U_INSC_BRAHMI_JOINING_NUMBER: Int = 3

const val U_INSC_CANTILLATION_MARK: Int = 4

const val U_INSC_CONSONANT: Int = 5

const val U_INSC_CONSONANT_DEAD: Int = 6

const val U_INSC_CONSONANT_FINAL: Int = 7

const val U_INSC_CONSONANT_HEAD_LETTER: Int = 8

const val U_INSC_CONSONANT_INITIAL_POSTFIXED: Int = 9

const val U_INSC_CONSONANT_KILLER: Int = 10

const val U_INSC_CONSONANT_MEDIAL: Int = 11

const val U_INSC_CONSONANT_PLACEHOLDER: Int = 12

const val U_INSC_CONSONANT_PRECEDING_REPHA: Int = 13

const val U_INSC_CONSONANT_PREFIXED: Int = 14

const val U_INSC_CONSONANT_SUBJOINED: Int = 15

const val U_INSC_CONSONANT_SUCCEEDING_REPHA: Int = 16

const val U_INSC_CONSONANT_WITH_STACKER: Int = 17

const val U_INSC_GEMINATION_MARK: Int = 18

const val U_INSC_INVISIBLE_STACKER: Int = 19

const val U_INSC_JOINER: Int = 20

const val U_INSC_MODIFYING_LETTER: Int = 21

const val U_INSC_NON_JOINER: Int = 22

const val U_INSC_NUKTA: Int = 23

const val U_INSC_NUMBER: Int = 24

const val U_INSC_NUMBER_JOINER: Int = 25

const val U_INSC_PURE_KILLER: Int = 26

const val U_INSC_REGISTER_SHIFTER: Int = 27

const val U_INSC_SYLLABLE_MODIFIER: Int = 28

const val U_INSC_TONE_LETTER: Int = 29

const val U_INSC_TONE_MARK: Int = 30

const val U_INSC_VIRAMA: Int = 31

const val U_INSC_VISARGA: Int = 32

const val U_INSC_VOWEL: Int = 33

const val U_INSC_VOWEL_DEPENDENT: Int = 34

const val U_INSC_VOWEL_INDEPENDENT: Int = 35

typealias UJoiningGroup = Int

const val U_JG_NO_JOINING_GROUP: Int = 0

const val U_JG_AIN: Int = 1

const val U_JG_ALAPH: Int = 2

const val U_JG_ALEF: Int = 3

const val U_JG_BEH: Int = 4

const val U_JG_BETH: Int = 5

const val U_JG_DAL: Int = 6

const val U_JG_DALATH_RISH: Int = 7

const val U_JG_E: Int = 8

const val U_JG_FEH: Int = 9

const val U_JG_FINAL_SEMKATH: Int = 10

const val U_JG_GAF: Int = 11

const val U_JG_GAMAL: Int = 12

const val U_JG_HAH: Int = 13

const val U_JG_TEH_MARBUTA_GOAL: Int = 14

const val U_JG_HAMZA_ON_HEH_GOAL: Int = 14

const val U_JG_HE: Int = 15

const val U_JG_HEH: Int = 16

const val U_JG_HEH_GOAL: Int = 17

const val U_JG_HETH: Int = 18

const val U_JG_KAF: Int = 19

const val U_JG_KAPH: Int = 20

const val U_JG_KNOTTED_HEH: Int = 21

const val U_JG_LAM: Int = 22

const val U_JG_LAMADH: Int = 23

const val U_JG_MEEM: Int = 24

const val U_JG_MIM: Int = 25

const val U_JG_NOON: Int = 26

const val U_JG_NUN: Int = 27

const val U_JG_PE: Int = 28

const val U_JG_QAF: Int = 29

const val U_JG_QAPH: Int = 30

const val U_JG_REH: Int = 31

const val U_JG_REVERSED_PE: Int = 32

const val U_JG_SAD: Int = 33

const val U_JG_SADHE: Int = 34

const val U_JG_SEEN: Int = 35

const val U_JG_SEMKATH: Int = 36

const val U_JG_SHIN: Int = 37

const val U_JG_SWASH_KAF: Int = 38

const val U_JG_SYRIAC_WAW: Int = 39

const val U_JG_TAH: Int = 40

const val U_JG_TAW: Int = 41

const val U_JG_TEH_MARBUTA: Int = 42

const val U_JG_TETH: Int = 43

const val U_JG_WAW: Int = 44

const val U_JG_YEH: Int = 45

const val U_JG_YEH_BARREE: Int = 46

const val U_JG_YEH_WITH_TAIL: Int = 47

const val U_JG_YUDH: Int = 48

const val U_JG_YUDH_HE: Int = 49

const val U_JG_ZAIN: Int = 50

const val U_JG_FE: Int = 51

const val U_JG_KHAPH: Int = 52

const val U_JG_ZHAIN: Int = 53

const val U_JG_BURUSHASKI_YEH_BARREE: Int = 54

const val U_JG_FARSI_YEH: Int = 55

const val U_JG_NYA: Int = 56

const val U_JG_ROHINGYA_YEH: Int = 57

const val U_JG_MANICHAEAN_ALEPH: Int = 58

const val U_JG_MANICHAEAN_AYIN: Int = 59

const val U_JG_MANICHAEAN_BETH: Int = 60

const val U_JG_MANICHAEAN_DALETH: Int = 61

const val U_JG_MANICHAEAN_DHAMEDH: Int = 62

const val U_JG_MANICHAEAN_FIVE: Int = 63

const val U_JG_MANICHAEAN_GIMEL: Int = 64

const val U_JG_MANICHAEAN_HETH: Int = 65

const val U_JG_MANICHAEAN_HUNDRED: Int = 66

const val U_JG_MANICHAEAN_KAPH: Int = 67

const val U_JG_MANICHAEAN_LAMEDH: Int = 68

const val U_JG_MANICHAEAN_MEM: Int = 69

const val U_JG_MANICHAEAN_NUN: Int = 70

const val U_JG_MANICHAEAN_ONE: Int = 71

const val U_JG_MANICHAEAN_PE: Int = 72

const val U_JG_MANICHAEAN_QOPH: Int = 73

const val U_JG_MANICHAEAN_RESH: Int = 74

const val U_JG_MANICHAEAN_SADHE: Int = 75

const val U_JG_MANICHAEAN_SAMEKH: Int = 76

const val U_JG_MANICHAEAN_TAW: Int = 77

const val U_JG_MANICHAEAN_TEN: Int = 78

const val U_JG_MANICHAEAN_TETH: Int = 79

const val U_JG_MANICHAEAN_THAMEDH: Int = 80

const val U_JG_MANICHAEAN_TWENTY: Int = 81

const val U_JG_MANICHAEAN_WAW: Int = 82

const val U_JG_MANICHAEAN_YODH: Int = 83

const val U_JG_MANICHAEAN_ZAYIN: Int = 84

const val U_JG_STRAIGHT_WAW: Int = 85

const val U_JG_AFRICAN_FEH: Int = 86

const val U_JG_AFRICAN_NOON: Int = 87

const val U_JG_AFRICAN_QAF: Int = 88

const val U_JG_MALAYALAM_BHA: Int = 89

const val U_JG_MALAYALAM_JA: Int = 90

const val U_JG_MALAYALAM_LLA: Int = 91

const val U_JG_MALAYALAM_LLLA: Int = 92

const val U_JG_MALAYALAM_NGA: Int = 93

const val U_JG_MALAYALAM_NNA: Int = 94

const val U_JG_MALAYALAM_NNNA: Int = 95

const val U_JG_MALAYALAM_NYA: Int = 96

const val U_JG_MALAYALAM_RA: Int = 97

const val U_JG_MALAYALAM_SSA: Int = 98

const val U_JG_MALAYALAM_TTA: Int = 99

const val U_JG_HANIFI_ROHINGYA_KINNA_YA: Int = 100

const val U_JG_HANIFI_ROHINGYA_PA: Int = 101

const val U_JG_THIN_YEH: Int = 102

const val U_JG_VERTICAL_TAIL: Int = 103

typealias UJoiningType = Int

const val U_JT_NON_JOINING: Int = 0

const val U_JT_JOIN_CAUSING: Int = 1

const val U_JT_DUAL_JOINING: Int = 2

const val U_JT_LEFT_JOINING: Int = 3

const val U_JT_RIGHT_JOINING: Int = 4

const val U_JT_TRANSPARENT: Int = 5

typealias ULayoutType = Int

const val ULOC_LAYOUT_LTR: Int = 0

const val ULOC_LAYOUT_RTL: Int = 1

const val ULOC_LAYOUT_TTB: Int = 2

const val ULOC_LAYOUT_BTT: Int = 3

const val ULOC_LAYOUT_UNKNOWN: Int = 4

typealias ULineBreak = Int

const val U_LB_UNKNOWN: Int = 0

const val U_LB_AMBIGUOUS: Int = 1

const val U_LB_ALPHABETIC: Int = 2

const val U_LB_BREAK_BOTH: Int = 3

const val U_LB_BREAK_AFTER: Int = 4

const val U_LB_BREAK_BEFORE: Int = 5

const val U_LB_MANDATORY_BREAK: Int = 6

const val U_LB_CONTINGENT_BREAK: Int = 7

const val U_LB_CLOSE_PUNCTUATION: Int = 8

const val U_LB_COMBINING_MARK: Int = 9

const val U_LB_CARRIAGE_RETURN: Int = 10

const val U_LB_EXCLAMATION: Int = 11

const val U_LB_GLUE: Int = 12

const val U_LB_HYPHEN: Int = 13

const val U_LB_IDEOGRAPHIC: Int = 14

const val U_LB_INSEPARABLE: Int = 15

const val U_LB_INSEPERABLE: Int = 15

const val U_LB_INFIX_NUMERIC: Int = 16

const val U_LB_LINE_FEED: Int = 17

const val U_LB_NONSTARTER: Int = 18

const val U_LB_NUMERIC: Int = 19

const val U_LB_OPEN_PUNCTUATION: Int = 20

const val U_LB_POSTFIX_NUMERIC: Int = 21

const val U_LB_PREFIX_NUMERIC: Int = 22

const val U_LB_QUOTATION: Int = 23

const val U_LB_COMPLEX_CONTEXT: Int = 24

const val U_LB_SURROGATE: Int = 25

const val U_LB_SPACE: Int = 26

const val U_LB_BREAK_SYMBOLS: Int = 27

const val U_LB_ZWSPACE: Int = 28

const val U_LB_NEXT_LINE: Int = 29

const val U_LB_WORD_JOINER: Int = 30

const val U_LB_H2: Int = 31

const val U_LB_H3: Int = 32

const val U_LB_JL: Int = 33

const val U_LB_JT: Int = 34

const val U_LB_JV: Int = 35

const val U_LB_CLOSE_PARENTHESIS: Int = 36

const val U_LB_CONDITIONAL_JAPANESE_STARTER: Int = 37

const val U_LB_HEBREW_LETTER: Int = 38

const val U_LB_REGIONAL_INDICATOR: Int = 39

const val U_LB_E_BASE: Int = 40

const val U_LB_E_MODIFIER: Int = 41

const val U_LB_ZWJ: Int = 42

typealias ULineBreakTag = Int

const val UBRK_LINE_SOFT: Int = 0

const val UBRK_LINE_SOFT_LIMIT: Int = 100

const val UBRK_LINE_HARD: Int = 100

const val UBRK_LINE_HARD_LIMIT: Int = 200

typealias UListFormatter = Long

typealias UListFormatterField = Int

const val ULISTFMT_LITERAL_FIELD: Int = 0

const val ULISTFMT_ELEMENT_FIELD: Int = 1

typealias UListFormatterType = Int

const val ULISTFMT_TYPE_AND: Int = 0

const val ULISTFMT_TYPE_OR: Int = 1

const val ULISTFMT_TYPE_UNITS: Int = 2

typealias UListFormatterWidth = Int

const val ULISTFMT_WIDTH_WIDE: Int = 0

const val ULISTFMT_WIDTH_SHORT: Int = 1

const val ULISTFMT_WIDTH_NARROW: Int = 2

typealias ULocAvailableType = Int

const val ULOC_AVAILABLE_DEFAULT: Int = 0

const val ULOC_AVAILABLE_ONLY_LEGACY_ALIASES: Int = 1

const val ULOC_AVAILABLE_WITH_LEGACY_ALIASES: Int = 2

typealias ULocDataLocaleType = Int

const val ULOC_ACTUAL_LOCALE: Int = 0

const val ULOC_VALID_LOCALE: Int = 1

typealias ULocaleData = Long

typealias ULocaleDataDelimiterType = Int

const val ULOCDATA_QUOTATION_START: Int = 0

const val ULOCDATA_QUOTATION_END: Int = 1

const val ULOCDATA_ALT_QUOTATION_START: Int = 2

const val ULOCDATA_ALT_QUOTATION_END: Int = 3

typealias ULocaleDataExemplarSetType = Int

const val ULOCDATA_ES_STANDARD: Int = 0

const val ULOCDATA_ES_AUXILIARY: Int = 1

const val ULOCDATA_ES_INDEX: Int = 2

const val ULOCDATA_ES_PUNCTUATION: Int = 3

typealias ULocaleDisplayNames = Long

typealias UMeasureFormatWidth = Int

const val UMEASFMT_WIDTH_WIDE: Int = 0

const val UMEASFMT_WIDTH_SHORT: Int = 1

const val UMEASFMT_WIDTH_NARROW: Int = 2

const val UMEASFMT_WIDTH_NUMERIC: Int = 3

const val UMEASFMT_WIDTH_COUNT: Int = 4

typealias UMeasurementSystem = Int

const val UMS_SI: Int = 0

const val UMS_US: Int = 1

const val UMS_UK: Int = 2

typealias UMessagePatternApostropheMode = Int

const val UMSGPAT_APOS_DOUBLE_OPTIONAL: Int = 0

const val UMSGPAT_APOS_DOUBLE_REQUIRED: Int = 1

typealias UMessagePatternArgType = Int

const val UMSGPAT_ARG_TYPE_NONE: Int = 0

const val UMSGPAT_ARG_TYPE_SIMPLE: Int = 1

const val UMSGPAT_ARG_TYPE_CHOICE: Int = 2

const val UMSGPAT_ARG_TYPE_PLURAL: Int = 3

const val UMSGPAT_ARG_TYPE_SELECT: Int = 4

const val UMSGPAT_ARG_TYPE_SELECTORDINAL: Int = 5

typealias UMessagePatternPartType = Int

const val UMSGPAT_PART_TYPE_MSG_START: Int = 0

const val UMSGPAT_PART_TYPE_MSG_LIMIT: Int = 1

const val UMSGPAT_PART_TYPE_SKIP_SYNTAX: Int = 2

const val UMSGPAT_PART_TYPE_INSERT_CHAR: Int = 3

const val UMSGPAT_PART_TYPE_REPLACE_NUMBER: Int = 4

const val UMSGPAT_PART_TYPE_ARG_START: Int = 5

const val UMSGPAT_PART_TYPE_ARG_LIMIT: Int = 6

const val UMSGPAT_PART_TYPE_ARG_NUMBER: Int = 7

const val UMSGPAT_PART_TYPE_ARG_NAME: Int = 8

const val UMSGPAT_PART_TYPE_ARG_TYPE: Int = 9

const val UMSGPAT_PART_TYPE_ARG_STYLE: Int = 10

const val UMSGPAT_PART_TYPE_ARG_SELECTOR: Int = 11

const val UMSGPAT_PART_TYPE_ARG_INT: Int = 12

const val UMSGPAT_PART_TYPE_ARG_DOUBLE: Int = 13

typealias UMutableCPTrie = Long

class UNICODERANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wcFrom: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wcTo: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias UNormalization2Mode = Int

const val UNORM2_COMPOSE: Int = 0

const val UNORM2_DECOMPOSE: Int = 1

const val UNORM2_FCD: Int = 2

const val UNORM2_COMPOSE_CONTIGUOUS: Int = 3

typealias UNormalizationCheckResult = Int

const val UNORM_NO: Int = 0

const val UNORM_YES: Int = 1

const val UNORM_MAYBE: Int = 2

typealias UNormalizationMode = Int

const val UNORM_NONE: Int = 1

const val UNORM_NFD: Int = 2

const val UNORM_NFKD: Int = 3

const val UNORM_NFC: Int = 4

const val UNORM_DEFAULT: Int = 4

const val UNORM_NFKC: Int = 5

const val UNORM_FCD: Int = 6

const val UNORM_MODE_COUNT: Int = 7

typealias UNormalizer2 = Long

typealias UNumberCompactStyle = Int

const val UNUM_SHORT: Int = 0

const val UNUM_LONG: Int = 1

typealias UNumberDecimalSeparatorDisplay = Int

const val UNUM_DECIMAL_SEPARATOR_AUTO: Int = 0

const val UNUM_DECIMAL_SEPARATOR_ALWAYS: Int = 1

const val UNUM_DECIMAL_SEPARATOR_COUNT: Int = 2

typealias UNumberFormatAttribute = Int

const val UNUM_PARSE_INT_ONLY: Int = 0

const val UNUM_GROUPING_USED: Int = 1

const val UNUM_DECIMAL_ALWAYS_SHOWN: Int = 2

const val UNUM_MAX_INTEGER_DIGITS: Int = 3

const val UNUM_MIN_INTEGER_DIGITS: Int = 4

const val UNUM_INTEGER_DIGITS: Int = 5

const val UNUM_MAX_FRACTION_DIGITS: Int = 6

const val UNUM_MIN_FRACTION_DIGITS: Int = 7

const val UNUM_FRACTION_DIGITS: Int = 8

const val UNUM_MULTIPLIER: Int = 9

const val UNUM_GROUPING_SIZE: Int = 10

const val UNUM_ROUNDING_MODE: Int = 11

const val UNUM_ROUNDING_INCREMENT: Int = 12

const val UNUM_FORMAT_WIDTH: Int = 13

const val UNUM_PADDING_POSITION: Int = 14

const val UNUM_SECONDARY_GROUPING_SIZE: Int = 15

const val UNUM_SIGNIFICANT_DIGITS_USED: Int = 16

const val UNUM_MIN_SIGNIFICANT_DIGITS: Int = 17

const val UNUM_MAX_SIGNIFICANT_DIGITS: Int = 18

const val UNUM_LENIENT_PARSE: Int = 19

const val UNUM_PARSE_ALL_INPUT: Int = 20

const val UNUM_SCALE: Int = 21

const val UNUM_MINIMUM_GROUPING_DIGITS: Int = 22

const val UNUM_CURRENCY_USAGE: Int = 23

const val UNUM_FORMAT_FAIL_IF_MORE_THAN_MAX_DIGITS: Int = 4096

const val UNUM_PARSE_NO_EXPONENT: Int = 4097

const val UNUM_PARSE_DECIMAL_MARK_REQUIRED: Int = 4098

const val UNUM_PARSE_CASE_SENSITIVE: Int = 4099

const val UNUM_SIGN_ALWAYS_SHOWN: Int = 4100

typealias UNumberFormatAttributeValue = Int

const val UNUM_FORMAT_ATTRIBUTE_VALUE_HIDDEN: Int = 0

typealias UNumberFormatFields = Int

const val UNUM_INTEGER_FIELD: Int = 0

const val UNUM_FRACTION_FIELD: Int = 1

const val UNUM_DECIMAL_SEPARATOR_FIELD: Int = 2

const val UNUM_EXPONENT_SYMBOL_FIELD: Int = 3

const val UNUM_EXPONENT_SIGN_FIELD: Int = 4

const val UNUM_EXPONENT_FIELD: Int = 5

const val UNUM_GROUPING_SEPARATOR_FIELD: Int = 6

const val UNUM_CURRENCY_FIELD: Int = 7

const val UNUM_PERCENT_FIELD: Int = 8

const val UNUM_PERMILL_FIELD: Int = 9

const val UNUM_SIGN_FIELD: Int = 10

const val UNUM_MEASURE_UNIT_FIELD: Int = 11

const val UNUM_COMPACT_FIELD: Int = 12

typealias UNumberFormatMinimumGroupingDigits = Int

const val UNUM_MINIMUM_GROUPING_DIGITS_AUTO: Int = -2

const val UNUM_MINIMUM_GROUPING_DIGITS_MIN2: Int = -3

typealias UNumberFormatPadPosition = Int

const val UNUM_PAD_BEFORE_PREFIX: Int = 0

const val UNUM_PAD_AFTER_PREFIX: Int = 1

const val UNUM_PAD_BEFORE_SUFFIX: Int = 2

const val UNUM_PAD_AFTER_SUFFIX: Int = 3

typealias UNumberFormatRoundingMode = Int

const val UNUM_ROUND_CEILING: Int = 0

const val UNUM_ROUND_FLOOR: Int = 1

const val UNUM_ROUND_DOWN: Int = 2

const val UNUM_ROUND_UP: Int = 3

const val UNUM_ROUND_HALFEVEN: Int = 4

const val UNUM_ROUND_HALFDOWN: Int = 5

const val UNUM_ROUND_HALFUP: Int = 6

const val UNUM_ROUND_UNNECESSARY: Int = 7

const val UNUM_ROUND_HALF_ODD: Int = 8

const val UNUM_ROUND_HALF_CEILING: Int = 9

const val UNUM_ROUND_HALF_FLOOR: Int = 10

typealias UNumberFormatStyle = Int

const val UNUM_PATTERN_DECIMAL: Int = 0

const val UNUM_DECIMAL: Int = 1

const val UNUM_CURRENCY: Int = 2

const val UNUM_PERCENT: Int = 3

const val UNUM_SCIENTIFIC: Int = 4

const val UNUM_SPELLOUT: Int = 5

const val UNUM_ORDINAL: Int = 6

const val UNUM_DURATION: Int = 7

const val UNUM_NUMBERING_SYSTEM: Int = 8

const val UNUM_PATTERN_RULEBASED: Int = 9

const val UNUM_CURRENCY_ISO: Int = 10

const val UNUM_CURRENCY_PLURAL: Int = 11

const val UNUM_CURRENCY_ACCOUNTING: Int = 12

const val UNUM_CASH_CURRENCY: Int = 13

const val UNUM_DECIMAL_COMPACT_SHORT: Int = 14

const val UNUM_DECIMAL_COMPACT_LONG: Int = 15

const val UNUM_CURRENCY_STANDARD: Int = 16

const val UNUM_DEFAULT: Int = 1

const val UNUM_IGNORE: Int = 0

typealias UNumberFormatSymbol = Int

const val UNUM_DECIMAL_SEPARATOR_SYMBOL: Int = 0

const val UNUM_GROUPING_SEPARATOR_SYMBOL: Int = 1

const val UNUM_PATTERN_SEPARATOR_SYMBOL: Int = 2

const val UNUM_PERCENT_SYMBOL: Int = 3

const val UNUM_ZERO_DIGIT_SYMBOL: Int = 4

const val UNUM_DIGIT_SYMBOL: Int = 5

const val UNUM_MINUS_SIGN_SYMBOL: Int = 6

const val UNUM_PLUS_SIGN_SYMBOL: Int = 7

const val UNUM_CURRENCY_SYMBOL: Int = 8

const val UNUM_INTL_CURRENCY_SYMBOL: Int = 9

const val UNUM_MONETARY_SEPARATOR_SYMBOL: Int = 10

const val UNUM_EXPONENTIAL_SYMBOL: Int = 11

const val UNUM_PERMILL_SYMBOL: Int = 12

const val UNUM_PAD_ESCAPE_SYMBOL: Int = 13

const val UNUM_INFINITY_SYMBOL: Int = 14

const val UNUM_NAN_SYMBOL: Int = 15

const val UNUM_SIGNIFICANT_DIGIT_SYMBOL: Int = 16

const val UNUM_MONETARY_GROUPING_SEPARATOR_SYMBOL: Int = 17

const val UNUM_ONE_DIGIT_SYMBOL: Int = 18

const val UNUM_TWO_DIGIT_SYMBOL: Int = 19

const val UNUM_THREE_DIGIT_SYMBOL: Int = 20

const val UNUM_FOUR_DIGIT_SYMBOL: Int = 21

const val UNUM_FIVE_DIGIT_SYMBOL: Int = 22

const val UNUM_SIX_DIGIT_SYMBOL: Int = 23

const val UNUM_SEVEN_DIGIT_SYMBOL: Int = 24

const val UNUM_EIGHT_DIGIT_SYMBOL: Int = 25

const val UNUM_NINE_DIGIT_SYMBOL: Int = 26

const val UNUM_EXPONENT_MULTIPLICATION_SYMBOL: Int = 27

typealias UNumberFormatTextAttribute = Int

const val UNUM_POSITIVE_PREFIX: Int = 0

const val UNUM_POSITIVE_SUFFIX: Int = 1

const val UNUM_NEGATIVE_PREFIX: Int = 2

const val UNUM_NEGATIVE_SUFFIX: Int = 3

const val UNUM_PADDING_CHARACTER: Int = 4

const val UNUM_CURRENCY_CODE: Int = 5

const val UNUM_DEFAULT_RULESET: Int = 6

const val UNUM_PUBLIC_RULESETS: Int = 7

typealias UNumberFormatter = Long

typealias UNumberGroupingStrategy = Int

const val UNUM_GROUPING_OFF: Int = 0

const val UNUM_GROUPING_MIN2: Int = 1

const val UNUM_GROUPING_AUTO: Int = 2

const val UNUM_GROUPING_ON_ALIGNED: Int = 3

const val UNUM_GROUPING_THOUSANDS: Int = 4

typealias UNumberRangeCollapse = Int

const val UNUM_RANGE_COLLAPSE_AUTO: Int = 0

const val UNUM_RANGE_COLLAPSE_NONE: Int = 1

const val UNUM_RANGE_COLLAPSE_UNIT: Int = 2

const val UNUM_RANGE_COLLAPSE_ALL: Int = 3

typealias UNumberRangeFormatter = Long

typealias UNumberRangeIdentityFallback = Int

const val UNUM_IDENTITY_FALLBACK_SINGLE_VALUE: Int = 0

const val UNUM_IDENTITY_FALLBACK_APPROXIMATELY_OR_SINGLE_VALUE: Int = 1

const val UNUM_IDENTITY_FALLBACK_APPROXIMATELY: Int = 2

const val UNUM_IDENTITY_FALLBACK_RANGE: Int = 3

typealias UNumberRangeIdentityResult = Int

const val UNUM_IDENTITY_RESULT_EQUAL_BEFORE_ROUNDING: Int = 0

const val UNUM_IDENTITY_RESULT_EQUAL_AFTER_ROUNDING: Int = 1

const val UNUM_IDENTITY_RESULT_NOT_EQUAL: Int = 2

typealias UNumberSignDisplay = Int

const val UNUM_SIGN_AUTO: Int = 0

const val UNUM_SIGN_ALWAYS: Int = 1

const val UNUM_SIGN_NEVER: Int = 2

const val UNUM_SIGN_ACCOUNTING: Int = 3

const val UNUM_SIGN_ACCOUNTING_ALWAYS: Int = 4

const val UNUM_SIGN_EXCEPT_ZERO: Int = 5

const val UNUM_SIGN_ACCOUNTING_EXCEPT_ZERO: Int = 6

const val UNUM_SIGN_NEGATIVE: Int = 7

const val UNUM_SIGN_ACCOUNTING_NEGATIVE: Int = 8

const val UNUM_SIGN_COUNT: Int = 9

typealias UNumberTrailingZeroDisplay = Int

const val UNUM_TRAILING_ZERO_AUTO: Int = 0

const val UNUM_TRAILING_ZERO_HIDE_IF_WHOLE: Int = 1

typealias UNumberUnitWidth = Int

const val UNUM_UNIT_WIDTH_NARROW: Int = 0

const val UNUM_UNIT_WIDTH_SHORT: Int = 1

const val UNUM_UNIT_WIDTH_FULL_NAME: Int = 2

const val UNUM_UNIT_WIDTH_ISO_CODE: Int = 3

const val UNUM_UNIT_WIDTH_FORMAL: Int = 4

const val UNUM_UNIT_WIDTH_VARIANT: Int = 5

const val UNUM_UNIT_WIDTH_HIDDEN: Int = 6

const val UNUM_UNIT_WIDTH_COUNT: Int = 7

typealias UNumberingSystem = Long

typealias UNumericType = Int

const val U_NT_NONE: Int = 0

const val U_NT_DECIMAL: Int = 1

const val U_NT_DIGIT: Int = 2

const val U_NT_NUMERIC: Int = 3

class UParseError(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var line: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var offset: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val preContext: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val postContext: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

typealias UPluralRules = Long

typealias UPluralType = Int

const val UPLURAL_TYPE_CARDINAL: Int = 0

const val UPLURAL_TYPE_ORDINAL: Int = 1

typealias UProperty = Int

const val UCHAR_ALPHABETIC: Int = 0

const val UCHAR_BINARY_START: Int = 0

const val UCHAR_ASCII_HEX_DIGIT: Int = 1

const val UCHAR_BIDI_CONTROL: Int = 2

const val UCHAR_BIDI_MIRRORED: Int = 3

const val UCHAR_DASH: Int = 4

const val UCHAR_DEFAULT_IGNORABLE_CODE_POINT: Int = 5

const val UCHAR_DEPRECATED: Int = 6

const val UCHAR_DIACRITIC: Int = 7

const val UCHAR_EXTENDER: Int = 8

const val UCHAR_FULL_COMPOSITION_EXCLUSION: Int = 9

const val UCHAR_GRAPHEME_BASE: Int = 10

const val UCHAR_GRAPHEME_EXTEND: Int = 11

const val UCHAR_GRAPHEME_LINK: Int = 12

const val UCHAR_HEX_DIGIT: Int = 13

const val UCHAR_HYPHEN: Int = 14

const val UCHAR_ID_CONTINUE: Int = 15

const val UCHAR_ID_START: Int = 16

const val UCHAR_IDEOGRAPHIC: Int = 17

const val UCHAR_IDS_BINARY_OPERATOR: Int = 18

const val UCHAR_IDS_TRINARY_OPERATOR: Int = 19

const val UCHAR_JOIN_CONTROL: Int = 20

const val UCHAR_LOGICAL_ORDER_EXCEPTION: Int = 21

const val UCHAR_LOWERCASE: Int = 22

const val UCHAR_MATH: Int = 23

const val UCHAR_NONCHARACTER_CODE_POINT: Int = 24

const val UCHAR_QUOTATION_MARK: Int = 25

const val UCHAR_RADICAL: Int = 26

const val UCHAR_SOFT_DOTTED: Int = 27

const val UCHAR_TERMINAL_PUNCTUATION: Int = 28

const val UCHAR_UNIFIED_IDEOGRAPH: Int = 29

const val UCHAR_UPPERCASE: Int = 30

const val UCHAR_WHITE_SPACE: Int = 31

const val UCHAR_XID_CONTINUE: Int = 32

const val UCHAR_XID_START: Int = 33

const val UCHAR_CASE_SENSITIVE: Int = 34

const val UCHAR_S_TERM: Int = 35

const val UCHAR_VARIATION_SELECTOR: Int = 36

const val UCHAR_NFD_INERT: Int = 37

const val UCHAR_NFKD_INERT: Int = 38

const val UCHAR_NFC_INERT: Int = 39

const val UCHAR_NFKC_INERT: Int = 40

const val UCHAR_SEGMENT_STARTER: Int = 41

const val UCHAR_PATTERN_SYNTAX: Int = 42

const val UCHAR_PATTERN_WHITE_SPACE: Int = 43

const val UCHAR_POSIX_ALNUM: Int = 44

const val UCHAR_POSIX_BLANK: Int = 45

const val UCHAR_POSIX_GRAPH: Int = 46

const val UCHAR_POSIX_PRINT: Int = 47

const val UCHAR_POSIX_XDIGIT: Int = 48

const val UCHAR_CASED: Int = 49

const val UCHAR_CASE_IGNORABLE: Int = 50

const val UCHAR_CHANGES_WHEN_LOWERCASED: Int = 51

const val UCHAR_CHANGES_WHEN_UPPERCASED: Int = 52

const val UCHAR_CHANGES_WHEN_TITLECASED: Int = 53

const val UCHAR_CHANGES_WHEN_CASEFOLDED: Int = 54

const val UCHAR_CHANGES_WHEN_CASEMAPPED: Int = 55

const val UCHAR_CHANGES_WHEN_NFKC_CASEFOLDED: Int = 56

const val UCHAR_EMOJI: Int = 57

const val UCHAR_EMOJI_PRESENTATION: Int = 58

const val UCHAR_EMOJI_MODIFIER: Int = 59

const val UCHAR_EMOJI_MODIFIER_BASE: Int = 60

const val UCHAR_EMOJI_COMPONENT: Int = 61

const val UCHAR_REGIONAL_INDICATOR: Int = 62

const val UCHAR_PREPENDED_CONCATENATION_MARK: Int = 63

const val UCHAR_EXTENDED_PICTOGRAPHIC: Int = 64

const val UCHAR_BIDI_CLASS: Int = 4096

const val UCHAR_INT_START: Int = 4096

const val UCHAR_BLOCK: Int = 4097

const val UCHAR_CANONICAL_COMBINING_CLASS: Int = 4098

const val UCHAR_DECOMPOSITION_TYPE: Int = 4099

const val UCHAR_EAST_ASIAN_WIDTH: Int = 4100

const val UCHAR_GENERAL_CATEGORY: Int = 4101

const val UCHAR_JOINING_GROUP: Int = 4102

const val UCHAR_JOINING_TYPE: Int = 4103

const val UCHAR_LINE_BREAK: Int = 4104

const val UCHAR_NUMERIC_TYPE: Int = 4105

const val UCHAR_SCRIPT: Int = 4106

const val UCHAR_HANGUL_SYLLABLE_TYPE: Int = 4107

const val UCHAR_NFD_QUICK_CHECK: Int = 4108

const val UCHAR_NFKD_QUICK_CHECK: Int = 4109

const val UCHAR_NFC_QUICK_CHECK: Int = 4110

const val UCHAR_NFKC_QUICK_CHECK: Int = 4111

const val UCHAR_LEAD_CANONICAL_COMBINING_CLASS: Int = 4112

const val UCHAR_TRAIL_CANONICAL_COMBINING_CLASS: Int = 4113

const val UCHAR_GRAPHEME_CLUSTER_BREAK: Int = 4114

const val UCHAR_SENTENCE_BREAK: Int = 4115

const val UCHAR_WORD_BREAK: Int = 4116

const val UCHAR_BIDI_PAIRED_BRACKET_TYPE: Int = 4117

const val UCHAR_INDIC_POSITIONAL_CATEGORY: Int = 4118

const val UCHAR_INDIC_SYLLABIC_CATEGORY: Int = 4119

const val UCHAR_VERTICAL_ORIENTATION: Int = 4120

const val UCHAR_GENERAL_CATEGORY_MASK: Int = 8192

const val UCHAR_MASK_START: Int = 8192

const val UCHAR_NUMERIC_VALUE: Int = 12288

const val UCHAR_DOUBLE_START: Int = 12288

const val UCHAR_AGE: Int = 16384

const val UCHAR_STRING_START: Int = 16384

const val UCHAR_BIDI_MIRRORING_GLYPH: Int = 16385

const val UCHAR_CASE_FOLDING: Int = 16386

const val UCHAR_LOWERCASE_MAPPING: Int = 16388

const val UCHAR_NAME: Int = 16389

const val UCHAR_SIMPLE_CASE_FOLDING: Int = 16390

const val UCHAR_SIMPLE_LOWERCASE_MAPPING: Int = 16391

const val UCHAR_SIMPLE_TITLECASE_MAPPING: Int = 16392

const val UCHAR_SIMPLE_UPPERCASE_MAPPING: Int = 16393

const val UCHAR_TITLECASE_MAPPING: Int = 16394

const val UCHAR_UPPERCASE_MAPPING: Int = 16396

const val UCHAR_BIDI_PAIRED_BRACKET: Int = 16397

const val UCHAR_SCRIPT_EXTENSIONS: Int = 28672

const val UCHAR_OTHER_PROPERTY_START: Int = 28672

const val UCHAR_INVALID_CODE: Int = -1

typealias UPropertyNameChoice = Int

const val U_SHORT_PROPERTY_NAME: Int = 0

const val U_LONG_PROPERTY_NAME: Int = 1

typealias URegexpFlag = Int

const val UREGEX_CASE_INSENSITIVE: Int = 2

const val UREGEX_COMMENTS: Int = 4

const val UREGEX_DOTALL: Int = 32

const val UREGEX_LITERAL: Int = 16

const val UREGEX_MULTILINE: Int = 8

const val UREGEX_UNIX_LINES: Int = 1

const val UREGEX_UWORD: Int = 256

const val UREGEX_ERROR_ON_UNKNOWN_ESCAPES: Int = 512

typealias URegion = Long

typealias URegionType = Int

const val URGN_UNKNOWN: Int = 0

const val URGN_TERRITORY: Int = 1

const val URGN_WORLD: Int = 2

const val URGN_CONTINENT: Int = 3

const val URGN_SUBCONTINENT: Int = 4

const val URGN_GROUPING: Int = 5

const val URGN_DEPRECATED: Int = 6

typealias URegularExpression = Long

typealias URelativeDateTimeFormatter = Long

typealias URelativeDateTimeFormatterField = Int

const val UDAT_REL_LITERAL_FIELD: Int = 0

const val UDAT_REL_NUMERIC_FIELD: Int = 1

typealias URelativeDateTimeUnit = Int

const val UDAT_REL_UNIT_YEAR: Int = 0

const val UDAT_REL_UNIT_QUARTER: Int = 1

const val UDAT_REL_UNIT_MONTH: Int = 2

const val UDAT_REL_UNIT_WEEK: Int = 3

const val UDAT_REL_UNIT_DAY: Int = 4

const val UDAT_REL_UNIT_HOUR: Int = 5

const val UDAT_REL_UNIT_MINUTE: Int = 6

const val UDAT_REL_UNIT_SECOND: Int = 7

const val UDAT_REL_UNIT_SUNDAY: Int = 8

const val UDAT_REL_UNIT_MONDAY: Int = 9

const val UDAT_REL_UNIT_TUESDAY: Int = 10

const val UDAT_REL_UNIT_WEDNESDAY: Int = 11

const val UDAT_REL_UNIT_THURSDAY: Int = 12

const val UDAT_REL_UNIT_FRIDAY: Int = 13

const val UDAT_REL_UNIT_SATURDAY: Int = 14

class UReplaceableCallbacks(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var length: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var charAt: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var char32At: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var replace: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var extract: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var copy: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

typealias UResType = Int

const val URES_NONE: Int = -1

const val URES_STRING: Int = 0

const val URES_BINARY: Int = 1

const val URES_TABLE: Int = 2

const val URES_ALIAS: Int = 3

const val URES_INT: Int = 7

const val URES_ARRAY: Int = 8

const val URES_INT_VECTOR: Int = 14

typealias UResourceBundle = Long

typealias URestrictionLevel = Int

const val USPOOF_ASCII: Int = 268435456

const val USPOOF_SINGLE_SCRIPT_RESTRICTIVE: Int = 536870912

const val USPOOF_HIGHLY_RESTRICTIVE: Int = 805306368

const val USPOOF_MODERATELY_RESTRICTIVE: Int = 1073741824

const val USPOOF_MINIMALLY_RESTRICTIVE: Int = 1342177280

const val USPOOF_UNRESTRICTIVE: Int = 1610612736

const val USPOOF_RESTRICTION_LEVEL_MASK: Int = 2130706432

typealias UScriptCode = Int

const val USCRIPT_INVALID_CODE: Int = -1

const val USCRIPT_COMMON: Int = 0

const val USCRIPT_INHERITED: Int = 1

const val USCRIPT_ARABIC: Int = 2

const val USCRIPT_ARMENIAN: Int = 3

const val USCRIPT_BENGALI: Int = 4

const val USCRIPT_BOPOMOFO: Int = 5

const val USCRIPT_CHEROKEE: Int = 6

const val USCRIPT_COPTIC: Int = 7

const val USCRIPT_CYRILLIC: Int = 8

const val USCRIPT_DESERET: Int = 9

const val USCRIPT_DEVANAGARI: Int = 10

const val USCRIPT_ETHIOPIC: Int = 11

const val USCRIPT_GEORGIAN: Int = 12

const val USCRIPT_GOTHIC: Int = 13

const val USCRIPT_GREEK: Int = 14

const val USCRIPT_GUJARATI: Int = 15

const val USCRIPT_GURMUKHI: Int = 16

const val USCRIPT_HAN: Int = 17

const val USCRIPT_HANGUL: Int = 18

const val USCRIPT_HEBREW: Int = 19

const val USCRIPT_HIRAGANA: Int = 20

const val USCRIPT_KANNADA: Int = 21

const val USCRIPT_KATAKANA: Int = 22

const val USCRIPT_KHMER: Int = 23

const val USCRIPT_LAO: Int = 24

const val USCRIPT_LATIN: Int = 25

const val USCRIPT_MALAYALAM: Int = 26

const val USCRIPT_MONGOLIAN: Int = 27

const val USCRIPT_MYANMAR: Int = 28

const val USCRIPT_OGHAM: Int = 29

const val USCRIPT_OLD_ITALIC: Int = 30

const val USCRIPT_ORIYA: Int = 31

const val USCRIPT_RUNIC: Int = 32

const val USCRIPT_SINHALA: Int = 33

const val USCRIPT_SYRIAC: Int = 34

const val USCRIPT_TAMIL: Int = 35

const val USCRIPT_TELUGU: Int = 36

const val USCRIPT_THAANA: Int = 37

const val USCRIPT_THAI: Int = 38

const val USCRIPT_TIBETAN: Int = 39

const val USCRIPT_CANADIAN_ABORIGINAL: Int = 40

const val USCRIPT_UCAS: Int = 40

const val USCRIPT_YI: Int = 41

const val USCRIPT_TAGALOG: Int = 42

const val USCRIPT_HANUNOO: Int = 43

const val USCRIPT_BUHID: Int = 44

const val USCRIPT_TAGBANWA: Int = 45

const val USCRIPT_BRAILLE: Int = 46

const val USCRIPT_CYPRIOT: Int = 47

const val USCRIPT_LIMBU: Int = 48

const val USCRIPT_LINEAR_B: Int = 49

const val USCRIPT_OSMANYA: Int = 50

const val USCRIPT_SHAVIAN: Int = 51

const val USCRIPT_TAI_LE: Int = 52

const val USCRIPT_UGARITIC: Int = 53

const val USCRIPT_KATAKANA_OR_HIRAGANA: Int = 54

const val USCRIPT_BUGINESE: Int = 55

const val USCRIPT_GLAGOLITIC: Int = 56

const val USCRIPT_KHAROSHTHI: Int = 57

const val USCRIPT_SYLOTI_NAGRI: Int = 58

const val USCRIPT_NEW_TAI_LUE: Int = 59

const val USCRIPT_TIFINAGH: Int = 60

const val USCRIPT_OLD_PERSIAN: Int = 61

const val USCRIPT_BALINESE: Int = 62

const val USCRIPT_BATAK: Int = 63

const val USCRIPT_BLISSYMBOLS: Int = 64

const val USCRIPT_BRAHMI: Int = 65

const val USCRIPT_CHAM: Int = 66

const val USCRIPT_CIRTH: Int = 67

const val USCRIPT_OLD_CHURCH_SLAVONIC_CYRILLIC: Int = 68

const val USCRIPT_DEMOTIC_EGYPTIAN: Int = 69

const val USCRIPT_HIERATIC_EGYPTIAN: Int = 70

const val USCRIPT_EGYPTIAN_HIEROGLYPHS: Int = 71

const val USCRIPT_KHUTSURI: Int = 72

const val USCRIPT_SIMPLIFIED_HAN: Int = 73

const val USCRIPT_TRADITIONAL_HAN: Int = 74

const val USCRIPT_PAHAWH_HMONG: Int = 75

const val USCRIPT_OLD_HUNGARIAN: Int = 76

const val USCRIPT_HARAPPAN_INDUS: Int = 77

const val USCRIPT_JAVANESE: Int = 78

const val USCRIPT_KAYAH_LI: Int = 79

const val USCRIPT_LATIN_FRAKTUR: Int = 80

const val USCRIPT_LATIN_GAELIC: Int = 81

const val USCRIPT_LEPCHA: Int = 82

const val USCRIPT_LINEAR_A: Int = 83

const val USCRIPT_MANDAIC: Int = 84

const val USCRIPT_MANDAEAN: Int = 84

const val USCRIPT_MAYAN_HIEROGLYPHS: Int = 85

const val USCRIPT_MEROITIC_HIEROGLYPHS: Int = 86

const val USCRIPT_MEROITIC: Int = 86

const val USCRIPT_NKO: Int = 87

const val USCRIPT_ORKHON: Int = 88

const val USCRIPT_OLD_PERMIC: Int = 89

const val USCRIPT_PHAGS_PA: Int = 90

const val USCRIPT_PHOENICIAN: Int = 91

const val USCRIPT_MIAO: Int = 92

const val USCRIPT_PHONETIC_POLLARD: Int = 92

const val USCRIPT_RONGORONGO: Int = 93

const val USCRIPT_SARATI: Int = 94

const val USCRIPT_ESTRANGELO_SYRIAC: Int = 95

const val USCRIPT_WESTERN_SYRIAC: Int = 96

const val USCRIPT_EASTERN_SYRIAC: Int = 97

const val USCRIPT_TENGWAR: Int = 98

const val USCRIPT_VAI: Int = 99

const val USCRIPT_VISIBLE_SPEECH: Int = 100

const val USCRIPT_CUNEIFORM: Int = 101

const val USCRIPT_UNWRITTEN_LANGUAGES: Int = 102

const val USCRIPT_UNKNOWN: Int = 103

const val USCRIPT_CARIAN: Int = 104

const val USCRIPT_JAPANESE: Int = 105

const val USCRIPT_LANNA: Int = 106

const val USCRIPT_LYCIAN: Int = 107

const val USCRIPT_LYDIAN: Int = 108

const val USCRIPT_OL_CHIKI: Int = 109

const val USCRIPT_REJANG: Int = 110

const val USCRIPT_SAURASHTRA: Int = 111

const val USCRIPT_SIGN_WRITING: Int = 112

const val USCRIPT_SUNDANESE: Int = 113

const val USCRIPT_MOON: Int = 114

const val USCRIPT_MEITEI_MAYEK: Int = 115

const val USCRIPT_IMPERIAL_ARAMAIC: Int = 116

const val USCRIPT_AVESTAN: Int = 117

const val USCRIPT_CHAKMA: Int = 118

const val USCRIPT_KOREAN: Int = 119

const val USCRIPT_KAITHI: Int = 120

const val USCRIPT_MANICHAEAN: Int = 121

const val USCRIPT_INSCRIPTIONAL_PAHLAVI: Int = 122

const val USCRIPT_PSALTER_PAHLAVI: Int = 123

const val USCRIPT_BOOK_PAHLAVI: Int = 124

const val USCRIPT_INSCRIPTIONAL_PARTHIAN: Int = 125

const val USCRIPT_SAMARITAN: Int = 126

const val USCRIPT_TAI_VIET: Int = 127

const val USCRIPT_MATHEMATICAL_NOTATION: Int = 128

const val USCRIPT_SYMBOLS: Int = 129

const val USCRIPT_BAMUM: Int = 130

const val USCRIPT_LISU: Int = 131

const val USCRIPT_NAKHI_GEBA: Int = 132

const val USCRIPT_OLD_SOUTH_ARABIAN: Int = 133

const val USCRIPT_BASSA_VAH: Int = 134

const val USCRIPT_DUPLOYAN: Int = 135

const val USCRIPT_ELBASAN: Int = 136

const val USCRIPT_GRANTHA: Int = 137

const val USCRIPT_KPELLE: Int = 138

const val USCRIPT_LOMA: Int = 139

const val USCRIPT_MENDE: Int = 140

const val USCRIPT_MEROITIC_CURSIVE: Int = 141

const val USCRIPT_OLD_NORTH_ARABIAN: Int = 142

const val USCRIPT_NABATAEAN: Int = 143

const val USCRIPT_PALMYRENE: Int = 144

const val USCRIPT_KHUDAWADI: Int = 145

const val USCRIPT_SINDHI: Int = 145

const val USCRIPT_WARANG_CITI: Int = 146

const val USCRIPT_AFAKA: Int = 147

const val USCRIPT_JURCHEN: Int = 148

const val USCRIPT_MRO: Int = 149

const val USCRIPT_NUSHU: Int = 150

const val USCRIPT_SHARADA: Int = 151

const val USCRIPT_SORA_SOMPENG: Int = 152

const val USCRIPT_TAKRI: Int = 153

const val USCRIPT_TANGUT: Int = 154

const val USCRIPT_WOLEAI: Int = 155

const val USCRIPT_ANATOLIAN_HIEROGLYPHS: Int = 156

const val USCRIPT_KHOJKI: Int = 157

const val USCRIPT_TIRHUTA: Int = 158

const val USCRIPT_CAUCASIAN_ALBANIAN: Int = 159

const val USCRIPT_MAHAJANI: Int = 160

const val USCRIPT_AHOM: Int = 161

const val USCRIPT_HATRAN: Int = 162

const val USCRIPT_MODI: Int = 163

const val USCRIPT_MULTANI: Int = 164

const val USCRIPT_PAU_CIN_HAU: Int = 165

const val USCRIPT_SIDDHAM: Int = 166

const val USCRIPT_ADLAM: Int = 167

const val USCRIPT_BHAIKSUKI: Int = 168

const val USCRIPT_MARCHEN: Int = 169

const val USCRIPT_NEWA: Int = 170

const val USCRIPT_OSAGE: Int = 171

const val USCRIPT_HAN_WITH_BOPOMOFO: Int = 172

const val USCRIPT_JAMO: Int = 173

const val USCRIPT_SYMBOLS_EMOJI: Int = 174

const val USCRIPT_MASARAM_GONDI: Int = 175

const val USCRIPT_SOYOMBO: Int = 176

const val USCRIPT_ZANABAZAR_SQUARE: Int = 177

const val USCRIPT_DOGRA: Int = 178

const val USCRIPT_GUNJALA_GONDI: Int = 179

const val USCRIPT_MAKASAR: Int = 180

const val USCRIPT_MEDEFAIDRIN: Int = 181

const val USCRIPT_HANIFI_ROHINGYA: Int = 182

const val USCRIPT_SOGDIAN: Int = 183

const val USCRIPT_OLD_SOGDIAN: Int = 184

const val USCRIPT_ELYMAIC: Int = 185

const val USCRIPT_NYIAKENG_PUACHUE_HMONG: Int = 186

const val USCRIPT_NANDINAGARI: Int = 187

const val USCRIPT_WANCHO: Int = 188

const val USCRIPT_CHORASMIAN: Int = 189

const val USCRIPT_DIVES_AKURU: Int = 190

const val USCRIPT_KHITAN_SMALL_SCRIPT: Int = 191

const val USCRIPT_YEZIDI: Int = 192

typealias UScriptUsage = Int

const val USCRIPT_USAGE_NOT_ENCODED: Int = 0

const val USCRIPT_USAGE_UNKNOWN: Int = 1

const val USCRIPT_USAGE_EXCLUDED: Int = 2

const val USCRIPT_USAGE_LIMITED_USE: Int = 3

const val USCRIPT_USAGE_ASPIRATIONAL: Int = 4

const val USCRIPT_USAGE_RECOMMENDED: Int = 5

typealias USearch = Long

typealias USearchAttribute = Int

const val USEARCH_OVERLAP: Int = 0

const val USEARCH_ELEMENT_COMPARISON: Int = 2

typealias USearchAttributeValue = Int

const val USEARCH_DEFAULT: Int = -1

const val USEARCH_OFF: Int = 0

const val USEARCH_ON: Int = 1

const val USEARCH_STANDARD_ELEMENT_COMPARISON: Int = 2

const val USEARCH_PATTERN_BASE_WEIGHT_IS_WILDCARD: Int = 3

const val USEARCH_ANY_BASE_WEIGHT_IS_WILDCARD: Int = 4

typealias USentenceBreak = Int

const val U_SB_OTHER: Int = 0

const val U_SB_ATERM: Int = 1

const val U_SB_CLOSE: Int = 2

const val U_SB_FORMAT: Int = 3

const val U_SB_LOWER: Int = 4

const val U_SB_NUMERIC: Int = 5

const val U_SB_OLETTER: Int = 6

const val U_SB_SEP: Int = 7

const val U_SB_SP: Int = 8

const val U_SB_STERM: Int = 9

const val U_SB_UPPER: Int = 10

const val U_SB_CR: Int = 11

const val U_SB_EXTEND: Int = 12

const val U_SB_LF: Int = 13

const val U_SB_SCONTINUE: Int = 14

typealias USentenceBreakTag = Int

const val UBRK_SENTENCE_TERM: Int = 0

const val UBRK_SENTENCE_TERM_LIMIT: Int = 100

const val UBRK_SENTENCE_SEP: Int = 100

const val UBRK_SENTENCE_SEP_LIMIT: Int = 200

class USerializedSet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var array: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bmpLength: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var length: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val staticArray: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

typealias USet = Long

typealias USetSpanCondition = Int

const val USET_SPAN_NOT_CONTAINED: Int = 0

const val USET_SPAN_CONTAINED: Int = 1

const val USET_SPAN_SIMPLE: Int = 2

typealias USpoofCheckResult = Long

typealias USpoofChecker = Long

typealias USpoofChecks = Int

const val USPOOF_SINGLE_SCRIPT_CONFUSABLE: Int = 1

const val USPOOF_MIXED_SCRIPT_CONFUSABLE: Int = 2

const val USPOOF_WHOLE_SCRIPT_CONFUSABLE: Int = 4

const val USPOOF_CONFUSABLE: Int = 7

const val USPOOF_RESTRICTION_LEVEL: Int = 16

const val USPOOF_INVISIBLE: Int = 32

const val USPOOF_CHAR_LIMIT: Int = 64

const val USPOOF_MIXED_NUMBERS: Int = 128

const val USPOOF_HIDDEN_OVERLAY: Int = 256

const val USPOOF_ALL_CHECKS: Int = 65535

const val USPOOF_AUX_INFO: Int = 1073741824

typealias UStringPrepProfile = Long

typealias UStringPrepProfileType = Int

const val USPREP_RFC3491_NAMEPREP: Int = 0

const val USPREP_RFC3530_NFS4_CS_PREP: Int = 1

const val USPREP_RFC3530_NFS4_CS_PREP_CI: Int = 2

const val USPREP_RFC3530_NFS4_CIS_PREP: Int = 3

const val USPREP_RFC3530_NFS4_MIXED_PREP_PREFIX: Int = 4

const val USPREP_RFC3530_NFS4_MIXED_PREP_SUFFIX: Int = 5

const val USPREP_RFC3722_ISCSI: Int = 6

const val USPREP_RFC3920_NODEPREP: Int = 7

const val USPREP_RFC3920_RESOURCEPREP: Int = 8

const val USPREP_RFC4011_MIB: Int = 9

const val USPREP_RFC4013_SASLPREP: Int = 10

const val USPREP_RFC4505_TRACE: Int = 11

const val USPREP_RFC4518_LDAP: Int = 12

const val USPREP_RFC4518_LDAP_CI: Int = 13

typealias UStringSearch = Long

typealias UStringTrieBuildOption = Int

const val USTRINGTRIE_BUILD_FAST: Int = 0

const val USTRINGTRIE_BUILD_SMALL: Int = 1

typealias UStringTrieResult = Int

const val USTRINGTRIE_NO_MATCH: Int = 0

const val USTRINGTRIE_NO_VALUE: Int = 1

const val USTRINGTRIE_FINAL_VALUE: Int = 2

const val USTRINGTRIE_INTERMEDIATE_VALUE: Int = 3

typealias USystemTimeZoneType = Int

const val UCAL_ZONE_TYPE_ANY: Int = 0

const val UCAL_ZONE_TYPE_CANONICAL: Int = 1

const val UCAL_ZONE_TYPE_CANONICAL_LOCATION: Int = 2

class UText(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var providerProperties: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var sizeOfStruct: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var chunkNativeLimit: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var extraSize: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var nativeIndexingLimit: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var chunkNativeStart: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var chunkOffset: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var chunkLength: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var chunkContents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pFuncs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pExtra: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var p: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var q: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var r: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var privP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var a: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var b: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var c: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var privA: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var privB: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var privC: Int
        get() = memberAt<IntVar>(140L).value
        set(value) {
            memberAt<IntVar>(140L).value = value
        }
}

class UTextFuncs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var tableSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var reserved1: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var reserved2: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var reserved3: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var clone: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nativeLength: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var access: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var extract: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var replace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var copy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var mapOffsetToNative: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var mapNativeIndexToUTF16: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var close: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var spare1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var spare2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var spare3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias UTimeScaleValue = Int

const val UTSV_UNITS_VALUE: Int = 0

const val UTSV_EPOCH_OFFSET_VALUE: Int = 1

const val UTSV_FROM_MIN_VALUE: Int = 2

const val UTSV_FROM_MAX_VALUE: Int = 3

const val UTSV_TO_MIN_VALUE: Int = 4

const val UTSV_TO_MAX_VALUE: Int = 5

typealias UTimeZoneFormatGMTOffsetPatternType = Int

const val UTZFMT_PAT_POSITIVE_HM: Int = 0

const val UTZFMT_PAT_POSITIVE_HMS: Int = 1

const val UTZFMT_PAT_NEGATIVE_HM: Int = 2

const val UTZFMT_PAT_NEGATIVE_HMS: Int = 3

const val UTZFMT_PAT_POSITIVE_H: Int = 4

const val UTZFMT_PAT_NEGATIVE_H: Int = 5

const val UTZFMT_PAT_COUNT: Int = 6

typealias UTimeZoneFormatParseOption = Int

const val UTZFMT_PARSE_OPTION_NONE: Int = 0

const val UTZFMT_PARSE_OPTION_ALL_STYLES: Int = 1

const val UTZFMT_PARSE_OPTION_TZ_DATABASE_ABBREVIATIONS: Int = 2

typealias UTimeZoneFormatStyle = Int

const val UTZFMT_STYLE_GENERIC_LOCATION: Int = 0

const val UTZFMT_STYLE_GENERIC_LONG: Int = 1

const val UTZFMT_STYLE_GENERIC_SHORT: Int = 2

const val UTZFMT_STYLE_SPECIFIC_LONG: Int = 3

const val UTZFMT_STYLE_SPECIFIC_SHORT: Int = 4

const val UTZFMT_STYLE_LOCALIZED_GMT: Int = 5

const val UTZFMT_STYLE_LOCALIZED_GMT_SHORT: Int = 6

const val UTZFMT_STYLE_ISO_BASIC_SHORT: Int = 7

const val UTZFMT_STYLE_ISO_BASIC_LOCAL_SHORT: Int = 8

const val UTZFMT_STYLE_ISO_BASIC_FIXED: Int = 9

const val UTZFMT_STYLE_ISO_BASIC_LOCAL_FIXED: Int = 10

const val UTZFMT_STYLE_ISO_BASIC_FULL: Int = 11

const val UTZFMT_STYLE_ISO_BASIC_LOCAL_FULL: Int = 12

const val UTZFMT_STYLE_ISO_EXTENDED_FIXED: Int = 13

const val UTZFMT_STYLE_ISO_EXTENDED_LOCAL_FIXED: Int = 14

const val UTZFMT_STYLE_ISO_EXTENDED_FULL: Int = 15

const val UTZFMT_STYLE_ISO_EXTENDED_LOCAL_FULL: Int = 16

const val UTZFMT_STYLE_ZONE_ID: Int = 17

const val UTZFMT_STYLE_ZONE_ID_SHORT: Int = 18

const val UTZFMT_STYLE_EXEMPLAR_LOCATION: Int = 19

typealias UTimeZoneFormatTimeType = Int

const val UTZFMT_TIME_TYPE_UNKNOWN: Int = 0

const val UTZFMT_TIME_TYPE_STANDARD: Int = 1

const val UTZFMT_TIME_TYPE_DAYLIGHT: Int = 2

typealias UTimeZoneLocalOption = Int

const val UCAL_TZ_LOCAL_FORMER: Int = 4

const val UCAL_TZ_LOCAL_LATTER: Int = 12

const val UCAL_TZ_LOCAL_STANDARD_FORMER: Int = 5

const val UCAL_TZ_LOCAL_STANDARD_LATTER: Int = 13

const val UCAL_TZ_LOCAL_DAYLIGHT_FORMER: Int = 7

const val UCAL_TZ_LOCAL_DAYLIGHT_LATTER: Int = 15

typealias UTimeZoneNameType = Int

const val UTZNM_UNKNOWN: Int = 0

const val UTZNM_LONG_GENERIC: Int = 1

const val UTZNM_LONG_STANDARD: Int = 2

const val UTZNM_LONG_DAYLIGHT: Int = 4

const val UTZNM_SHORT_GENERIC: Int = 8

const val UTZNM_SHORT_STANDARD: Int = 16

const val UTZNM_SHORT_DAYLIGHT: Int = 32

const val UTZNM_EXEMPLAR_LOCATION: Int = 64

typealias UTimeZoneTransitionType = Int

const val UCAL_TZ_TRANSITION_NEXT: Int = 0

const val UCAL_TZ_TRANSITION_NEXT_INCLUSIVE: Int = 1

const val UCAL_TZ_TRANSITION_PREVIOUS: Int = 2

const val UCAL_TZ_TRANSITION_PREVIOUS_INCLUSIVE: Int = 3

typealias UTraceFunctionNumber = Int

const val UTRACE_FUNCTION_START: Int = 0

const val UTRACE_U_INIT: Int = 0

const val UTRACE_U_CLEANUP: Int = 1

const val UTRACE_CONVERSION_START: Int = 4096

const val UTRACE_UCNV_OPEN: Int = 4096

const val UTRACE_UCNV_OPEN_PACKAGE: Int = 4097

const val UTRACE_UCNV_OPEN_ALGORITHMIC: Int = 4098

const val UTRACE_UCNV_CLONE: Int = 4099

const val UTRACE_UCNV_CLOSE: Int = 4100

const val UTRACE_UCNV_FLUSH_CACHE: Int = 4101

const val UTRACE_UCNV_LOAD: Int = 4102

const val UTRACE_UCNV_UNLOAD: Int = 4103

const val UTRACE_COLLATION_START: Int = 8192

const val UTRACE_UCOL_OPEN: Int = 8192

const val UTRACE_UCOL_CLOSE: Int = 8193

const val UTRACE_UCOL_STRCOLL: Int = 8194

const val UTRACE_UCOL_GET_SORTKEY: Int = 8195

const val UTRACE_UCOL_GETLOCALE: Int = 8196

const val UTRACE_UCOL_NEXTSORTKEYPART: Int = 8197

const val UTRACE_UCOL_STRCOLLITER: Int = 8198

const val UTRACE_UCOL_OPEN_FROM_SHORT_STRING: Int = 8199

const val UTRACE_UCOL_STRCOLLUTF8: Int = 8200

const val UTRACE_UDATA_START: Int = 12288

const val UTRACE_UDATA_RESOURCE: Int = 12288

const val UTRACE_UDATA_BUNDLE: Int = 12289

const val UTRACE_UDATA_DATA_FILE: Int = 12290

const val UTRACE_UDATA_RES_FILE: Int = 12291

typealias UTraceLevel = Int

const val UTRACE_OFF: Int = -1

const val UTRACE_ERROR: Int = 0

const val UTRACE_WARNING: Int = 3

const val UTRACE_OPEN_CLOSE: Int = 5

const val UTRACE_INFO: Int = 7

const val UTRACE_VERBOSE: Int = 9

typealias UTransDirection = Int

const val UTRANS_FORWARD: Int = 0

const val UTRANS_REVERSE: Int = 1

class UTransPosition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var contextStart: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var contextLimit: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var start: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var limit: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias UVerticalOrientation = Int

const val U_VO_ROTATED: Int = 0

const val U_VO_TRANSFORMED_ROTATED: Int = 1

const val U_VO_TRANSFORMED_UPRIGHT: Int = 2

const val U_VO_UPRIGHT: Int = 3

typealias UWordBreak = Int

const val UBRK_WORD_NONE: Int = 0

const val UBRK_WORD_NONE_LIMIT: Int = 100

const val UBRK_WORD_NUMBER: Int = 100

const val UBRK_WORD_NUMBER_LIMIT: Int = 200

const val UBRK_WORD_LETTER: Int = 200

const val UBRK_WORD_LETTER_LIMIT: Int = 300

const val UBRK_WORD_KANA: Int = 300

const val UBRK_WORD_KANA_LIMIT: Int = 400

const val UBRK_WORD_IDEO: Int = 400

const val UBRK_WORD_IDEO_LIMIT: Int = 500

typealias UWordBreakValues = Int

const val U_WB_OTHER: Int = 0

const val U_WB_ALETTER: Int = 1

const val U_WB_FORMAT: Int = 2

const val U_WB_KATAKANA: Int = 3

const val U_WB_MIDLETTER: Int = 4

const val U_WB_MIDNUM: Int = 5

const val U_WB_NUMERIC: Int = 6

const val U_WB_EXTENDNUMLET: Int = 7

const val U_WB_CR: Int = 8

const val U_WB_EXTEND: Int = 9

const val U_WB_LF: Int = 10

const val U_WB_MIDNUMLET: Int = 11

const val U_WB_NEWLINE: Int = 12

const val U_WB_REGIONAL_INDICATOR: Int = 13

const val U_WB_HEBREW_LETTER: Int = 14

const val U_WB_SINGLE_QUOTE: Int = 15

const val U_WB_DOUBLE_QUOTE: Int = 16

const val U_WB_E_BASE: Int = 17

const val U_WB_E_BASE_GAZ: Int = 18

const val U_WB_E_MODIFIER: Int = 19

const val U_WB_GLUE_AFTER_ZWJ: Int = 20

const val U_WB_ZWJ: Int = 21

const val U_WB_WSEGSPACE: Int = 22

typealias WORDLIST_TYPE = Int

const val WORDLIST_TYPE_IGNORE: Int = 0

const val WORDLIST_TYPE_ADD: Int = 1

const val WORDLIST_TYPE_EXCLUDE: Int = 2

const val WORDLIST_TYPE_AUTOCORRECT: Int = 3

