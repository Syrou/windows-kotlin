@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.systemservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

typealias ACCESS_REASON_TYPE = Int

const val AccessReasonNone: Int = 0

const val AccessReasonAllowedAce: Int = 65536

const val AccessReasonDeniedAce: Int = 131072

const val AccessReasonAllowedParentAce: Int = 196608

const val AccessReasonDeniedParentAce: Int = 262144

const val AccessReasonNotGrantedByCape: Int = 327680

const val AccessReasonNotGrantedByParentCape: Int = 393216

const val AccessReasonNotGrantedToAppContainer: Int = 458752

const val AccessReasonMissingPrivilege: Int = 1048576

const val AccessReasonFromPrivilege: Int = 2097152

const val AccessReasonIntegrityLevel: Int = 3145728

const val AccessReasonOwnership: Int = 4194304

const val AccessReasonNullDacl: Int = 5242880

const val AccessReasonEmptyDacl: Int = 6291456

const val AccessReasonNoSD: Int = 7340032

const val AccessReasonNoGrant: Int = 8388608

const val AccessReasonTrustLabel: Int = 9437184

const val AccessReasonFilterAce: Int = 10485760

typealias ACTIVATION_CONTEXT_INFO_CLASS = Int

const val ActivationContextBasicInformation: Int = 1

const val ActivationContextDetailedInformation: Int = 2

const val AssemblyDetailedInformationInActivationContext: Int = 3

const val FileInformationInAssemblyOfAssemblyInActivationContext: Int = 4

const val RunlevelInformationInActivationContext: Int = 5

const val CompatibilityInformationInActivationContext: Int = 6

const val ActivationContextManifestResourceName: Int = 7

const val MaxActivationContextInfoClass: Int = 8

const val AssemblyDetailedInformationInActivationContxt: Int = 3

const val FileInformationInAssemblyOfAssemblyInActivationContxt: Int = 4

typealias ALERT_SYSTEM_SEV = UInt

const val ALERT_SYSTEM_INFORMATIONAL: UInt = 0x1u

const val ALERT_SYSTEM_WARNING: UInt = 0x2u

const val ALERT_SYSTEM_ERROR: UInt = 0x3u

const val ALERT_SYSTEM_QUERY: UInt = 0x4u

const val ALERT_SYSTEM_CRITICAL: UInt = 0x5u

class ANON_OBJECT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Sig1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Sig2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ClassID: GUID get() = memberAt(12L)
    var SizeOfData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class ANON_OBJECT_HEADER_BIGOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var Sig1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Sig2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ClassID: GUID get() = memberAt(12L)
    var SizeOfData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MetaDataSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MetaDataOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var NumberOfSections: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PointerToSymbolTable: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var NumberOfSymbols: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class ANON_OBJECT_HEADER_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var Sig1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Sig2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ClassID: GUID get() = memberAt(12L)
    var SizeOfData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MetaDataSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MetaDataOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias APPCOMMAND_ID = UInt

const val APPCOMMAND_BROWSER_BACKWARD: UInt = 0x1u

const val APPCOMMAND_BROWSER_FORWARD: UInt = 0x2u

const val APPCOMMAND_BROWSER_REFRESH: UInt = 0x3u

const val APPCOMMAND_BROWSER_STOP: UInt = 0x4u

const val APPCOMMAND_BROWSER_SEARCH: UInt = 0x5u

const val APPCOMMAND_BROWSER_FAVORITES: UInt = 0x6u

const val APPCOMMAND_BROWSER_HOME: UInt = 0x7u

const val APPCOMMAND_VOLUME_MUTE: UInt = 0x8u

const val APPCOMMAND_VOLUME_DOWN: UInt = 0x9u

const val APPCOMMAND_VOLUME_UP: UInt = 0xau

const val APPCOMMAND_MEDIA_NEXTTRACK: UInt = 0xbu

const val APPCOMMAND_MEDIA_PREVIOUSTRACK: UInt = 0xcu

const val APPCOMMAND_MEDIA_STOP: UInt = 0xdu

const val APPCOMMAND_MEDIA_PLAY_PAUSE: UInt = 0xeu

const val APPCOMMAND_LAUNCH_MAIL: UInt = 0xfu

const val APPCOMMAND_LAUNCH_MEDIA_SELECT: UInt = 0x10u

const val APPCOMMAND_LAUNCH_APP1: UInt = 0x11u

const val APPCOMMAND_LAUNCH_APP2: UInt = 0x12u

const val APPCOMMAND_BASS_DOWN: UInt = 0x13u

const val APPCOMMAND_BASS_BOOST: UInt = 0x14u

const val APPCOMMAND_BASS_UP: UInt = 0x15u

const val APPCOMMAND_TREBLE_DOWN: UInt = 0x16u

const val APPCOMMAND_TREBLE_UP: UInt = 0x17u

const val APPCOMMAND_MICROPHONE_VOLUME_MUTE: UInt = 0x18u

const val APPCOMMAND_MICROPHONE_VOLUME_DOWN: UInt = 0x19u

const val APPCOMMAND_MICROPHONE_VOLUME_UP: UInt = 0x1au

const val APPCOMMAND_HELP: UInt = 0x1bu

const val APPCOMMAND_FIND: UInt = 0x1cu

const val APPCOMMAND_NEW: UInt = 0x1du

const val APPCOMMAND_OPEN: UInt = 0x1eu

const val APPCOMMAND_CLOSE: UInt = 0x1fu

const val APPCOMMAND_SAVE: UInt = 0x20u

const val APPCOMMAND_PRINT: UInt = 0x21u

const val APPCOMMAND_UNDO: UInt = 0x22u

const val APPCOMMAND_REDO: UInt = 0x23u

const val APPCOMMAND_COPY: UInt = 0x24u

const val APPCOMMAND_CUT: UInt = 0x25u

const val APPCOMMAND_PASTE: UInt = 0x26u

const val APPCOMMAND_REPLY_TO_MAIL: UInt = 0x27u

const val APPCOMMAND_FORWARD_MAIL: UInt = 0x28u

const val APPCOMMAND_SEND_MAIL: UInt = 0x29u

const val APPCOMMAND_SPELL_CHECK: UInt = 0x2au

const val APPCOMMAND_DICTATE_OR_COMMAND_CONTROL_TOGGLE: UInt = 0x2bu

const val APPCOMMAND_MIC_ON_OFF_TOGGLE: UInt = 0x2cu

const val APPCOMMAND_CORRECTION_LIST: UInt = 0x2du

const val APPCOMMAND_MEDIA_PLAY: UInt = 0x2eu

const val APPCOMMAND_MEDIA_PAUSE: UInt = 0x2fu

const val APPCOMMAND_MEDIA_RECORD: UInt = 0x30u

const val APPCOMMAND_MEDIA_FAST_FORWARD: UInt = 0x31u

const val APPCOMMAND_MEDIA_REWIND: UInt = 0x32u

const val APPCOMMAND_MEDIA_CHANNEL_UP: UInt = 0x33u

const val APPCOMMAND_MEDIA_CHANNEL_DOWN: UInt = 0x34u

const val APPCOMMAND_DELETE: UInt = 0x35u

const val APPCOMMAND_DWM_FLIP3D: UInt = 0x36u

class APPLICATIONLAUNCH_SETTING_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ActivationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ButtonInstanceID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias ARM64_FNPDATA_CR = Int

const val PdataCrUnchained: Int = 0

const val PdataCrUnchainedSavedLr: Int = 1

const val PdataCrChainedWithPac: Int = 2

const val PdataCrChained: Int = 3

typealias ARM64_FNPDATA_FLAGS = Int

const val PdataRefToFullXdata: Int = 0

const val PdataPackedUnwindFunction: Int = 1

const val PdataPackedUnwindFragment: Int = 2

class ARM64_TPIDR2_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ZaSaveBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NumZaSaveSlices: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias ATF_FLAGS = UInt

const val ATF_TIMEOUTON: UInt = 0x1u

const val ATF_ONOFFFEEDBACK: UInt = 0x2u

class ATTRIBUTES_AND_SID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Attributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

const val _MM_HINT_T0: UInt = 0x1u

const val _MM_HINT_T1: UInt = 0x2u

const val _MM_HINT_T2: UInt = 0x3u

const val _MM_HINT_NTA: UInt = 0x0u

const val ANYSIZE_ARRAY: UInt = 0x1u

const val MEMORY_ALLOCATION_ALIGNMENT: UInt = 0x10u

const val X86_CACHE_ALIGNMENT_SIZE: UInt = 0x40u

const val ARM_CACHE_ALIGNMENT_SIZE: UInt = 0x80u

const val SYSTEM_CACHE_ALIGNMENT_SIZE: UInt = 0x40u

const val PRAGMA_DEPRECATED_DDK: UInt = 0x1u

const val UCSCHAR_INVALID_CHARACTER: UInt = 0xffffffffu

const val MIN_UCSCHAR: UInt = 0x0u

const val MAX_UCSCHAR: UInt = 0x10ffffu

const val MAXIMUM_PROC_PER_GROUP: UInt = 0x40u

const val MAXIMUM_PROCESSORS: UInt = 0x40u

const val APPLICATION_ERROR_MASK: UInt = 0x20000000u

const val ERROR_SEVERITY_SUCCESS: UInt = 0x0u

const val ERROR_SEVERITY_INFORMATIONAL: UInt = 0x40000000u

const val ERROR_SEVERITY_WARNING: UInt = 0x80000000u

const val ERROR_SEVERITY_ERROR: UInt = 0xc0000000u

const val MAXLONGLONG: ULong = 0x7fffffffffffffffuL

const val UNICODE_STRING_MAX_CHARS: UInt = 0x7fffu

const val MINCHAR: UInt = 0x80u

const val MAXCHAR: UInt = 0x7fu

const val MINSHORT: UInt = 0x8000u

const val MAXSHORT: UInt = 0x7fffu

const val MINLONG: UInt = 0x80000000u

const val MAXLONG: UInt = 0x7fffffffu

const val MAXBYTE: UInt = 0xffu

const val MAXWORD: UInt = 0xffffu

const val MAXDWORD: UInt = 0xffffffffu

const val ENCLAVE_SHORT_ID_LENGTH: UInt = 0x10u

const val ENCLAVE_LONG_ID_LENGTH: UInt = 0x20u

const val VER_SERVER_NT: UInt = 0x80000000u

const val VER_WORKSTATION_NT: UInt = 0x40000000u

const val VER_SUITE_SMALLBUSINESS: UInt = 0x1u

const val VER_SUITE_ENTERPRISE: UInt = 0x2u

const val VER_SUITE_BACKOFFICE: UInt = 0x4u

const val VER_SUITE_COMMUNICATIONS: UInt = 0x8u

const val VER_SUITE_TERMINAL: UInt = 0x10u

const val VER_SUITE_SMALLBUSINESS_RESTRICTED: UInt = 0x20u

const val VER_SUITE_EMBEDDEDNT: UInt = 0x40u

const val VER_SUITE_DATACENTER: UInt = 0x80u

const val VER_SUITE_SINGLEUSERTS: UInt = 0x100u

const val VER_SUITE_PERSONAL: UInt = 0x200u

const val VER_SUITE_BLADE: UInt = 0x400u

const val VER_SUITE_EMBEDDED_RESTRICTED: UInt = 0x800u

const val VER_SUITE_SECURITY_APPLIANCE: UInt = 0x1000u

const val VER_SUITE_STORAGE_SERVER: UInt = 0x2000u

const val VER_SUITE_COMPUTE_SERVER: UInt = 0x4000u

const val VER_SUITE_WH_SERVER: UInt = 0x8000u

const val VER_SUITE_MULTIUSERTS: UInt = 0x20000u

const val LANG_NEUTRAL: UInt = 0x0u

const val LANG_INVARIANT: UInt = 0x7fu

const val LANG_AFRIKAANS: UInt = 0x36u

const val LANG_ALBANIAN: UInt = 0x1cu

const val LANG_ALSATIAN: UInt = 0x84u

const val LANG_AMHARIC: UInt = 0x5eu

const val LANG_ARABIC: UInt = 0x1u

const val LANG_ARMENIAN: UInt = 0x2bu

const val LANG_ASSAMESE: UInt = 0x4du

const val LANG_AZERI: UInt = 0x2cu

const val LANG_AZERBAIJANI: UInt = 0x2cu

const val LANG_BANGLA: UInt = 0x45u

const val LANG_BASHKIR: UInt = 0x6du

const val LANG_BASQUE: UInt = 0x2du

const val LANG_BELARUSIAN: UInt = 0x23u

const val LANG_BENGALI: UInt = 0x45u

const val LANG_BRETON: UInt = 0x7eu

const val LANG_BOSNIAN: UInt = 0x1au

const val LANG_BOSNIAN_NEUTRAL: UInt = 0x781au

const val LANG_BULGARIAN: UInt = 0x2u

const val LANG_CATALAN: UInt = 0x3u

const val LANG_CENTRAL_KURDISH: UInt = 0x92u

const val LANG_CHEROKEE: UInt = 0x5cu

const val LANG_CHINESE: UInt = 0x4u

const val LANG_CHINESE_SIMPLIFIED: UInt = 0x4u

const val LANG_CHINESE_TRADITIONAL: UInt = 0x7c04u

const val LANG_CORSICAN: UInt = 0x83u

const val LANG_CROATIAN: UInt = 0x1au

const val LANG_CZECH: UInt = 0x5u

const val LANG_DANISH: UInt = 0x6u

const val LANG_DARI: UInt = 0x8cu

const val LANG_DIVEHI: UInt = 0x65u

const val LANG_DUTCH: UInt = 0x13u

const val LANG_ENGLISH: UInt = 0x9u

const val LANG_ESTONIAN: UInt = 0x25u

const val LANG_FAEROESE: UInt = 0x38u

const val LANG_FARSI: UInt = 0x29u

const val LANG_FILIPINO: UInt = 0x64u

const val LANG_FINNISH: UInt = 0xbu

const val LANG_FRENCH: UInt = 0xcu

const val LANG_FRISIAN: UInt = 0x62u

const val LANG_FULAH: UInt = 0x67u

const val LANG_GALICIAN: UInt = 0x56u

const val LANG_GEORGIAN: UInt = 0x37u

const val LANG_GERMAN: UInt = 0x7u

const val LANG_GREEK: UInt = 0x8u

const val LANG_GREENLANDIC: UInt = 0x6fu

const val LANG_GUJARATI: UInt = 0x47u

const val LANG_HAUSA: UInt = 0x68u

const val LANG_HAWAIIAN: UInt = 0x75u

const val LANG_HEBREW: UInt = 0xdu

const val LANG_HINDI: UInt = 0x39u

const val LANG_HUNGARIAN: UInt = 0xeu

const val LANG_ICELANDIC: UInt = 0xfu

const val LANG_IGBO: UInt = 0x70u

const val LANG_INDONESIAN: UInt = 0x21u

const val LANG_INUKTITUT: UInt = 0x5du

const val LANG_IRISH: UInt = 0x3cu

const val LANG_ITALIAN: UInt = 0x10u

const val LANG_JAPANESE: UInt = 0x11u

const val LANG_KANNADA: UInt = 0x4bu

const val LANG_KASHMIRI: UInt = 0x60u

const val LANG_KAZAK: UInt = 0x3fu

const val LANG_KHMER: UInt = 0x53u

const val LANG_KICHE: UInt = 0x86u

const val LANG_KINYARWANDA: UInt = 0x87u

const val LANG_KONKANI: UInt = 0x57u

const val LANG_KOREAN: UInt = 0x12u

const val LANG_KYRGYZ: UInt = 0x40u

const val LANG_LAO: UInt = 0x54u

const val LANG_LATVIAN: UInt = 0x26u

const val LANG_LITHUANIAN: UInt = 0x27u

const val LANG_LOWER_SORBIAN: UInt = 0x2eu

const val LANG_LUXEMBOURGISH: UInt = 0x6eu

const val LANG_MACEDONIAN: UInt = 0x2fu

const val LANG_MALAY: UInt = 0x3eu

const val LANG_MALAYALAM: UInt = 0x4cu

const val LANG_MALTESE: UInt = 0x3au

const val LANG_MANIPURI: UInt = 0x58u

const val LANG_MAORI: UInt = 0x81u

const val LANG_MAPUDUNGUN: UInt = 0x7au

const val LANG_MARATHI: UInt = 0x4eu

const val LANG_MOHAWK: UInt = 0x7cu

const val LANG_MONGOLIAN: UInt = 0x50u

const val LANG_NEPALI: UInt = 0x61u

const val LANG_NORWEGIAN: UInt = 0x14u

const val LANG_OCCITAN: UInt = 0x82u

const val LANG_ODIA: UInt = 0x48u

const val LANG_ORIYA: UInt = 0x48u

const val LANG_PASHTO: UInt = 0x63u

const val LANG_PERSIAN: UInt = 0x29u

const val LANG_POLISH: UInt = 0x15u

const val LANG_PORTUGUESE: UInt = 0x16u

const val LANG_PULAR: UInt = 0x67u

const val LANG_PUNJABI: UInt = 0x46u

const val LANG_QUECHUA: UInt = 0x6bu

const val LANG_ROMANIAN: UInt = 0x18u

const val LANG_ROMANSH: UInt = 0x17u

const val LANG_RUSSIAN: UInt = 0x19u

const val LANG_SAKHA: UInt = 0x85u

const val LANG_SAMI: UInt = 0x3bu

const val LANG_SANSKRIT: UInt = 0x4fu

const val LANG_SCOTTISH_GAELIC: UInt = 0x91u

const val LANG_SERBIAN: UInt = 0x1au

const val LANG_SERBIAN_NEUTRAL: UInt = 0x7c1au

const val LANG_SINDHI: UInt = 0x59u

const val LANG_SINHALESE: UInt = 0x5bu

const val LANG_SLOVAK: UInt = 0x1bu

const val LANG_SLOVENIAN: UInt = 0x24u

const val LANG_SOTHO: UInt = 0x6cu

const val LANG_SPANISH: UInt = 0xau

const val LANG_SWAHILI: UInt = 0x41u

const val LANG_SWEDISH: UInt = 0x1du

const val LANG_SYRIAC: UInt = 0x5au

const val LANG_TAJIK: UInt = 0x28u

const val LANG_TAMAZIGHT: UInt = 0x5fu

const val LANG_TAMIL: UInt = 0x49u

const val LANG_TATAR: UInt = 0x44u

const val LANG_TELUGU: UInt = 0x4au

const val LANG_THAI: UInt = 0x1eu

const val LANG_TIBETAN: UInt = 0x51u

const val LANG_TIGRIGNA: UInt = 0x73u

const val LANG_TIGRINYA: UInt = 0x73u

const val LANG_TSWANA: UInt = 0x32u

const val LANG_TURKISH: UInt = 0x1fu

const val LANG_TURKMEN: UInt = 0x42u

const val LANG_UIGHUR: UInt = 0x80u

const val LANG_UKRAINIAN: UInt = 0x22u

const val LANG_UPPER_SORBIAN: UInt = 0x2eu

const val LANG_URDU: UInt = 0x20u

const val LANG_UZBEK: UInt = 0x43u

const val LANG_VALENCIAN: UInt = 0x3u

const val LANG_VIETNAMESE: UInt = 0x2au

const val LANG_WELSH: UInt = 0x52u

const val LANG_WOLOF: UInt = 0x88u

const val LANG_XHOSA: UInt = 0x34u

const val LANG_YAKUT: UInt = 0x85u

const val LANG_YI: UInt = 0x78u

const val LANG_YORUBA: UInt = 0x6au

const val LANG_ZULU: UInt = 0x35u

const val SUBLANG_NEUTRAL: UInt = 0x0u

const val SUBLANG_DEFAULT: UInt = 0x1u

const val SUBLANG_SYS_DEFAULT: UInt = 0x2u

const val SUBLANG_CUSTOM_DEFAULT: UInt = 0x3u

const val SUBLANG_CUSTOM_UNSPECIFIED: UInt = 0x4u

const val SUBLANG_UI_CUSTOM_DEFAULT: UInt = 0x5u

const val SUBLANG_AFRIKAANS_SOUTH_AFRICA: UInt = 0x1u

const val SUBLANG_ALBANIAN_ALBANIA: UInt = 0x1u

const val SUBLANG_ALSATIAN_FRANCE: UInt = 0x1u

const val SUBLANG_AMHARIC_ETHIOPIA: UInt = 0x1u

const val SUBLANG_ARABIC_SAUDI_ARABIA: UInt = 0x1u

const val SUBLANG_ARABIC_IRAQ: UInt = 0x2u

const val SUBLANG_ARABIC_EGYPT: UInt = 0x3u

const val SUBLANG_ARABIC_LIBYA: UInt = 0x4u

const val SUBLANG_ARABIC_ALGERIA: UInt = 0x5u

const val SUBLANG_ARABIC_MOROCCO: UInt = 0x6u

const val SUBLANG_ARABIC_TUNISIA: UInt = 0x7u

const val SUBLANG_ARABIC_OMAN: UInt = 0x8u

const val SUBLANG_ARABIC_YEMEN: UInt = 0x9u

const val SUBLANG_ARABIC_SYRIA: UInt = 0xau

const val SUBLANG_ARABIC_JORDAN: UInt = 0xbu

const val SUBLANG_ARABIC_LEBANON: UInt = 0xcu

const val SUBLANG_ARABIC_KUWAIT: UInt = 0xdu

const val SUBLANG_ARABIC_UAE: UInt = 0xeu

const val SUBLANG_ARABIC_BAHRAIN: UInt = 0xfu

const val SUBLANG_ARABIC_QATAR: UInt = 0x10u

const val SUBLANG_ARMENIAN_ARMENIA: UInt = 0x1u

const val SUBLANG_ASSAMESE_INDIA: UInt = 0x1u

const val SUBLANG_AZERI_LATIN: UInt = 0x1u

const val SUBLANG_AZERI_CYRILLIC: UInt = 0x2u

const val SUBLANG_AZERBAIJANI_AZERBAIJAN_LATIN: UInt = 0x1u

const val SUBLANG_AZERBAIJANI_AZERBAIJAN_CYRILLIC: UInt = 0x2u

const val SUBLANG_BANGLA_INDIA: UInt = 0x1u

const val SUBLANG_BANGLA_BANGLADESH: UInt = 0x2u

const val SUBLANG_BASHKIR_RUSSIA: UInt = 0x1u

const val SUBLANG_BASQUE_BASQUE: UInt = 0x1u

const val SUBLANG_BELARUSIAN_BELARUS: UInt = 0x1u

const val SUBLANG_BENGALI_INDIA: UInt = 0x1u

const val SUBLANG_BENGALI_BANGLADESH: UInt = 0x2u

const val SUBLANG_BOSNIAN_BOSNIA_HERZEGOVINA_LATIN: UInt = 0x5u

const val SUBLANG_BOSNIAN_BOSNIA_HERZEGOVINA_CYRILLIC: UInt = 0x8u

const val SUBLANG_BRETON_FRANCE: UInt = 0x1u

const val SUBLANG_BULGARIAN_BULGARIA: UInt = 0x1u

const val SUBLANG_CATALAN_CATALAN: UInt = 0x1u

const val SUBLANG_CENTRAL_KURDISH_IRAQ: UInt = 0x1u

const val SUBLANG_CHEROKEE_CHEROKEE: UInt = 0x1u

const val SUBLANG_CHINESE_TRADITIONAL: UInt = 0x1u

const val SUBLANG_CHINESE_SIMPLIFIED: UInt = 0x2u

const val SUBLANG_CHINESE_HONGKONG: UInt = 0x3u

const val SUBLANG_CHINESE_SINGAPORE: UInt = 0x4u

const val SUBLANG_CHINESE_MACAU: UInt = 0x5u

const val SUBLANG_CORSICAN_FRANCE: UInt = 0x1u

const val SUBLANG_CZECH_CZECH_REPUBLIC: UInt = 0x1u

const val SUBLANG_CROATIAN_CROATIA: UInt = 0x1u

const val SUBLANG_CROATIAN_BOSNIA_HERZEGOVINA_LATIN: UInt = 0x4u

const val SUBLANG_DANISH_DENMARK: UInt = 0x1u

const val SUBLANG_DARI_AFGHANISTAN: UInt = 0x1u

const val SUBLANG_DIVEHI_MALDIVES: UInt = 0x1u

const val SUBLANG_DUTCH: UInt = 0x1u

const val SUBLANG_DUTCH_BELGIAN: UInt = 0x2u

const val SUBLANG_ENGLISH_US: UInt = 0x1u

const val SUBLANG_ENGLISH_UK: UInt = 0x2u

const val SUBLANG_ENGLISH_AUS: UInt = 0x3u

const val SUBLANG_ENGLISH_CAN: UInt = 0x4u

const val SUBLANG_ENGLISH_NZ: UInt = 0x5u

const val SUBLANG_ENGLISH_EIRE: UInt = 0x6u

const val SUBLANG_ENGLISH_SOUTH_AFRICA: UInt = 0x7u

const val SUBLANG_ENGLISH_JAMAICA: UInt = 0x8u

const val SUBLANG_ENGLISH_CARIBBEAN: UInt = 0x9u

const val SUBLANG_ENGLISH_BELIZE: UInt = 0xau

const val SUBLANG_ENGLISH_TRINIDAD: UInt = 0xbu

const val SUBLANG_ENGLISH_ZIMBABWE: UInt = 0xcu

const val SUBLANG_ENGLISH_PHILIPPINES: UInt = 0xdu

const val SUBLANG_ENGLISH_INDIA: UInt = 0x10u

const val SUBLANG_ENGLISH_MALAYSIA: UInt = 0x11u

const val SUBLANG_ENGLISH_SINGAPORE: UInt = 0x12u

const val SUBLANG_ESTONIAN_ESTONIA: UInt = 0x1u

const val SUBLANG_FAEROESE_FAROE_ISLANDS: UInt = 0x1u

const val SUBLANG_FILIPINO_PHILIPPINES: UInt = 0x1u

const val SUBLANG_FINNISH_FINLAND: UInt = 0x1u

const val SUBLANG_FRENCH: UInt = 0x1u

const val SUBLANG_FRENCH_BELGIAN: UInt = 0x2u

const val SUBLANG_FRENCH_CANADIAN: UInt = 0x3u

const val SUBLANG_FRENCH_SWISS: UInt = 0x4u

const val SUBLANG_FRENCH_LUXEMBOURG: UInt = 0x5u

const val SUBLANG_FRENCH_MONACO: UInt = 0x6u

const val SUBLANG_FRISIAN_NETHERLANDS: UInt = 0x1u

const val SUBLANG_FULAH_SENEGAL: UInt = 0x2u

const val SUBLANG_GALICIAN_GALICIAN: UInt = 0x1u

const val SUBLANG_GEORGIAN_GEORGIA: UInt = 0x1u

const val SUBLANG_GERMAN: UInt = 0x1u

const val SUBLANG_GERMAN_SWISS: UInt = 0x2u

const val SUBLANG_GERMAN_AUSTRIAN: UInt = 0x3u

const val SUBLANG_GERMAN_LUXEMBOURG: UInt = 0x4u

const val SUBLANG_GERMAN_LIECHTENSTEIN: UInt = 0x5u

const val SUBLANG_GREEK_GREECE: UInt = 0x1u

const val SUBLANG_GREENLANDIC_GREENLAND: UInt = 0x1u

const val SUBLANG_GUJARATI_INDIA: UInt = 0x1u

const val SUBLANG_HAUSA_NIGERIA_LATIN: UInt = 0x1u

const val SUBLANG_HAWAIIAN_US: UInt = 0x1u

const val SUBLANG_HEBREW_ISRAEL: UInt = 0x1u

const val SUBLANG_HINDI_INDIA: UInt = 0x1u

const val SUBLANG_HUNGARIAN_HUNGARY: UInt = 0x1u

const val SUBLANG_ICELANDIC_ICELAND: UInt = 0x1u

const val SUBLANG_IGBO_NIGERIA: UInt = 0x1u

const val SUBLANG_INDONESIAN_INDONESIA: UInt = 0x1u

const val SUBLANG_INUKTITUT_CANADA: UInt = 0x1u

const val SUBLANG_INUKTITUT_CANADA_LATIN: UInt = 0x2u

const val SUBLANG_IRISH_IRELAND: UInt = 0x2u

const val SUBLANG_ITALIAN: UInt = 0x1u

const val SUBLANG_ITALIAN_SWISS: UInt = 0x2u

const val SUBLANG_JAPANESE_JAPAN: UInt = 0x1u

const val SUBLANG_KANNADA_INDIA: UInt = 0x1u

const val SUBLANG_KASHMIRI_SASIA: UInt = 0x2u

const val SUBLANG_KASHMIRI_INDIA: UInt = 0x2u

const val SUBLANG_KAZAK_KAZAKHSTAN: UInt = 0x1u

const val SUBLANG_KHMER_CAMBODIA: UInt = 0x1u

const val SUBLANG_KICHE_GUATEMALA: UInt = 0x1u

const val SUBLANG_KINYARWANDA_RWANDA: UInt = 0x1u

const val SUBLANG_KONKANI_INDIA: UInt = 0x1u

const val SUBLANG_KOREAN: UInt = 0x1u

const val SUBLANG_KYRGYZ_KYRGYZSTAN: UInt = 0x1u

const val SUBLANG_LAO_LAO: UInt = 0x1u

const val SUBLANG_LATVIAN_LATVIA: UInt = 0x1u

const val SUBLANG_LITHUANIAN: UInt = 0x1u

const val SUBLANG_LOWER_SORBIAN_GERMANY: UInt = 0x2u

const val SUBLANG_LUXEMBOURGISH_LUXEMBOURG: UInt = 0x1u

const val SUBLANG_MACEDONIAN_MACEDONIA: UInt = 0x1u

const val SUBLANG_MALAY_MALAYSIA: UInt = 0x1u

const val SUBLANG_MALAY_BRUNEI_DARUSSALAM: UInt = 0x2u

const val SUBLANG_MALAYALAM_INDIA: UInt = 0x1u

const val SUBLANG_MALTESE_MALTA: UInt = 0x1u

const val SUBLANG_MAORI_NEW_ZEALAND: UInt = 0x1u

const val SUBLANG_MAPUDUNGUN_CHILE: UInt = 0x1u

const val SUBLANG_MARATHI_INDIA: UInt = 0x1u

const val SUBLANG_MOHAWK_MOHAWK: UInt = 0x1u

const val SUBLANG_MONGOLIAN_CYRILLIC_MONGOLIA: UInt = 0x1u

const val SUBLANG_MONGOLIAN_PRC: UInt = 0x2u

const val SUBLANG_NEPALI_INDIA: UInt = 0x2u

const val SUBLANG_NEPALI_NEPAL: UInt = 0x1u

const val SUBLANG_NORWEGIAN_BOKMAL: UInt = 0x1u

const val SUBLANG_NORWEGIAN_NYNORSK: UInt = 0x2u

const val SUBLANG_OCCITAN_FRANCE: UInt = 0x1u

const val SUBLANG_ODIA_INDIA: UInt = 0x1u

const val SUBLANG_ORIYA_INDIA: UInt = 0x1u

const val SUBLANG_PASHTO_AFGHANISTAN: UInt = 0x1u

const val SUBLANG_PERSIAN_IRAN: UInt = 0x1u

const val SUBLANG_POLISH_POLAND: UInt = 0x1u

const val SUBLANG_PORTUGUESE: UInt = 0x2u

const val SUBLANG_PORTUGUESE_BRAZILIAN: UInt = 0x1u

const val SUBLANG_PULAR_SENEGAL: UInt = 0x2u

const val SUBLANG_PUNJABI_INDIA: UInt = 0x1u

const val SUBLANG_PUNJABI_PAKISTAN: UInt = 0x2u

const val SUBLANG_QUECHUA_BOLIVIA: UInt = 0x1u

const val SUBLANG_QUECHUA_ECUADOR: UInt = 0x2u

const val SUBLANG_QUECHUA_PERU: UInt = 0x3u

const val SUBLANG_ROMANIAN_ROMANIA: UInt = 0x1u

const val SUBLANG_ROMANSH_SWITZERLAND: UInt = 0x1u

const val SUBLANG_RUSSIAN_RUSSIA: UInt = 0x1u

const val SUBLANG_SAKHA_RUSSIA: UInt = 0x1u

const val SUBLANG_SAMI_NORTHERN_NORWAY: UInt = 0x1u

const val SUBLANG_SAMI_NORTHERN_SWEDEN: UInt = 0x2u

const val SUBLANG_SAMI_NORTHERN_FINLAND: UInt = 0x3u

const val SUBLANG_SAMI_LULE_NORWAY: UInt = 0x4u

const val SUBLANG_SAMI_LULE_SWEDEN: UInt = 0x5u

const val SUBLANG_SAMI_SOUTHERN_NORWAY: UInt = 0x6u

const val SUBLANG_SAMI_SOUTHERN_SWEDEN: UInt = 0x7u

const val SUBLANG_SAMI_SKOLT_FINLAND: UInt = 0x8u

const val SUBLANG_SAMI_INARI_FINLAND: UInt = 0x9u

const val SUBLANG_SANSKRIT_INDIA: UInt = 0x1u

const val SUBLANG_SCOTTISH_GAELIC: UInt = 0x1u

const val SUBLANG_SERBIAN_BOSNIA_HERZEGOVINA_LATIN: UInt = 0x6u

const val SUBLANG_SERBIAN_BOSNIA_HERZEGOVINA_CYRILLIC: UInt = 0x7u

const val SUBLANG_SERBIAN_MONTENEGRO_LATIN: UInt = 0xbu

const val SUBLANG_SERBIAN_MONTENEGRO_CYRILLIC: UInt = 0xcu

const val SUBLANG_SERBIAN_SERBIA_LATIN: UInt = 0x9u

const val SUBLANG_SERBIAN_SERBIA_CYRILLIC: UInt = 0xau

const val SUBLANG_SERBIAN_CROATIA: UInt = 0x1u

const val SUBLANG_SERBIAN_LATIN: UInt = 0x2u

const val SUBLANG_SERBIAN_CYRILLIC: UInt = 0x3u

const val SUBLANG_SINDHI_INDIA: UInt = 0x1u

const val SUBLANG_SINDHI_PAKISTAN: UInt = 0x2u

const val SUBLANG_SINDHI_AFGHANISTAN: UInt = 0x2u

const val SUBLANG_SINHALESE_SRI_LANKA: UInt = 0x1u

const val SUBLANG_SOTHO_NORTHERN_SOUTH_AFRICA: UInt = 0x1u

const val SUBLANG_SLOVAK_SLOVAKIA: UInt = 0x1u

const val SUBLANG_SLOVENIAN_SLOVENIA: UInt = 0x1u

const val SUBLANG_SPANISH: UInt = 0x1u

const val SUBLANG_SPANISH_MEXICAN: UInt = 0x2u

const val SUBLANG_SPANISH_MODERN: UInt = 0x3u

const val SUBLANG_SPANISH_GUATEMALA: UInt = 0x4u

const val SUBLANG_SPANISH_COSTA_RICA: UInt = 0x5u

const val SUBLANG_SPANISH_PANAMA: UInt = 0x6u

const val SUBLANG_SPANISH_DOMINICAN_REPUBLIC: UInt = 0x7u

const val SUBLANG_SPANISH_VENEZUELA: UInt = 0x8u

const val SUBLANG_SPANISH_COLOMBIA: UInt = 0x9u

const val SUBLANG_SPANISH_PERU: UInt = 0xau

const val SUBLANG_SPANISH_ARGENTINA: UInt = 0xbu

const val SUBLANG_SPANISH_ECUADOR: UInt = 0xcu

const val SUBLANG_SPANISH_CHILE: UInt = 0xdu

const val SUBLANG_SPANISH_URUGUAY: UInt = 0xeu

const val SUBLANG_SPANISH_PARAGUAY: UInt = 0xfu

const val SUBLANG_SPANISH_BOLIVIA: UInt = 0x10u

const val SUBLANG_SPANISH_EL_SALVADOR: UInt = 0x11u

const val SUBLANG_SPANISH_HONDURAS: UInt = 0x12u

const val SUBLANG_SPANISH_NICARAGUA: UInt = 0x13u

const val SUBLANG_SPANISH_PUERTO_RICO: UInt = 0x14u

const val SUBLANG_SPANISH_US: UInt = 0x15u

const val SUBLANG_SWAHILI_KENYA: UInt = 0x1u

const val SUBLANG_SWEDISH: UInt = 0x1u

const val SUBLANG_SWEDISH_FINLAND: UInt = 0x2u

const val SUBLANG_SYRIAC_SYRIA: UInt = 0x1u

const val SUBLANG_TAJIK_TAJIKISTAN: UInt = 0x1u

const val SUBLANG_TAMAZIGHT_ALGERIA_LATIN: UInt = 0x2u

const val SUBLANG_TAMAZIGHT_MOROCCO_TIFINAGH: UInt = 0x4u

const val SUBLANG_TAMIL_INDIA: UInt = 0x1u

const val SUBLANG_TAMIL_SRI_LANKA: UInt = 0x2u

const val SUBLANG_TATAR_RUSSIA: UInt = 0x1u

const val SUBLANG_TELUGU_INDIA: UInt = 0x1u

const val SUBLANG_THAI_THAILAND: UInt = 0x1u

const val SUBLANG_TIBETAN_PRC: UInt = 0x1u

const val SUBLANG_TIGRIGNA_ERITREA: UInt = 0x2u

const val SUBLANG_TIGRINYA_ERITREA: UInt = 0x2u

const val SUBLANG_TIGRINYA_ETHIOPIA: UInt = 0x1u

const val SUBLANG_TSWANA_BOTSWANA: UInt = 0x2u

const val SUBLANG_TSWANA_SOUTH_AFRICA: UInt = 0x1u

const val SUBLANG_TURKISH_TURKEY: UInt = 0x1u

const val SUBLANG_TURKMEN_TURKMENISTAN: UInt = 0x1u

const val SUBLANG_UIGHUR_PRC: UInt = 0x1u

const val SUBLANG_UKRAINIAN_UKRAINE: UInt = 0x1u

const val SUBLANG_UPPER_SORBIAN_GERMANY: UInt = 0x1u

const val SUBLANG_URDU_PAKISTAN: UInt = 0x1u

const val SUBLANG_URDU_INDIA: UInt = 0x2u

const val SUBLANG_UZBEK_LATIN: UInt = 0x1u

const val SUBLANG_UZBEK_CYRILLIC: UInt = 0x2u

const val SUBLANG_VALENCIAN_VALENCIA: UInt = 0x2u

const val SUBLANG_VIETNAMESE_VIETNAM: UInt = 0x1u

const val SUBLANG_WELSH_UNITED_KINGDOM: UInt = 0x1u

const val SUBLANG_WOLOF_SENEGAL: UInt = 0x1u

const val SUBLANG_XHOSA_SOUTH_AFRICA: UInt = 0x1u

const val SUBLANG_YAKUT_RUSSIA: UInt = 0x1u

const val SUBLANG_YI_PRC: UInt = 0x1u

const val SUBLANG_YORUBA_NIGERIA: UInt = 0x1u

const val SUBLANG_ZULU_SOUTH_AFRICA: UInt = 0x1u

const val SORT_DEFAULT: UInt = 0x0u

const val SORT_INVARIANT_MATH: UInt = 0x1u

const val SORT_JAPANESE_XJIS: UInt = 0x0u

const val SORT_JAPANESE_UNICODE: UInt = 0x1u

const val SORT_JAPANESE_RADICALSTROKE: UInt = 0x4u

const val SORT_CHINESE_BIG5: UInt = 0x0u

const val SORT_CHINESE_PRCP: UInt = 0x0u

const val SORT_CHINESE_UNICODE: UInt = 0x1u

const val SORT_CHINESE_PRC: UInt = 0x2u

const val SORT_CHINESE_BOPOMOFO: UInt = 0x3u

const val SORT_CHINESE_RADICALSTROKE: UInt = 0x4u

const val SORT_KOREAN_KSC: UInt = 0x0u

const val SORT_KOREAN_UNICODE: UInt = 0x1u

const val SORT_GERMAN_PHONE_BOOK: UInt = 0x1u

const val SORT_HUNGARIAN_DEFAULT: UInt = 0x0u

const val SORT_HUNGARIAN_TECHNICAL: UInt = 0x1u

const val SORT_GEORGIAN_TRADITIONAL: UInt = 0x0u

const val SORT_GEORGIAN_MODERN: UInt = 0x1u

const val NLS_VALID_LOCALE_MASK: UInt = 0xfffffu

const val LOCALE_NAME_MAX_LENGTH: UInt = 0x55u

const val LOCALE_TRANSIENT_KEYBOARD1: UInt = 0x2000u

const val LOCALE_TRANSIENT_KEYBOARD2: UInt = 0x2400u

const val LOCALE_TRANSIENT_KEYBOARD3: UInt = 0x2800u

const val LOCALE_TRANSIENT_KEYBOARD4: UInt = 0x2c00u

const val LOCALE_UNASSIGNED_LCID: UInt = 0x1000u

const val MAXIMUM_WAIT_OBJECTS: UInt = 0x40u

const val MAXIMUM_SUSPEND_COUNT: UInt = 0x7fu

const val XSTATE_CONTEXT_FLAG_LOOKASIDE: UInt = 0x1u

const val PF_TEMPORAL_LEVEL_1: UInt = 0x1u

const val PF_TEMPORAL_LEVEL_2: UInt = 0x2u

const val PF_TEMPORAL_LEVEL_3: UInt = 0x3u

const val PF_NON_TEMPORAL_LEVEL_ALL: UInt = 0x0u

const val EXCEPTION_READ_FAULT: UInt = 0x0u

const val EXCEPTION_WRITE_FAULT: UInt = 0x1u

const val EXCEPTION_EXECUTE_FAULT: UInt = 0x8u

const val INITIAL_MXCSR: UInt = 0x1f80u

const val INITIAL_FPCSR: UInt = 0x27fu

const val RUNTIME_FUNCTION_INDIRECT: UInt = 0x1u

const val UNW_FLAG_NO_EPILOGUE: UInt = 0x80000000u

const val UNWIND_CHAIN_LIMIT: UInt = 0x20u

const val OUT_OF_PROCESS_FUNCTION_TABLE_CALLBACK_EXPORT_NAME: String = "OutOfProcessFunctionTableCallback"

const val INITIAL_CPSR: UInt = 0x10u

const val INITIAL_FPSCR: UInt = 0x0u

const val ARM_MAX_BREAKPOINTS: UInt = 0x8u

const val ARM_MAX_WATCHPOINTS: UInt = 0x1u

const val ARM64_PREFETCH_PLD: UInt = 0x0u

const val ARM64_PREFETCH_PLI: UInt = 0x8u

const val ARM64_PREFETCH_PST: UInt = 0x10u

const val ARM64_PREFETCH_L1: UInt = 0x0u

const val ARM64_PREFETCH_L2: UInt = 0x2u

const val ARM64_PREFETCH_L3: UInt = 0x4u

const val ARM64_PREFETCH_KEEP: UInt = 0x0u

const val ARM64_PREFETCH_STRM: UInt = 0x1u

const val ARM64_SVCR_SM: ULong = 0x1uL

const val ARM64_SVCR_ZA: ULong = 0x2uL

const val _ARM64_MULT_INTRINS_SUPPORTED: UInt = 0x0u

const val ARM64_MAX_BREAKPOINTS: UInt = 0x8u

const val ARM64_MAX_WATCHPOINTS: UInt = 0x2u

const val NONVOL_INT_NUMREG_ARM64: UInt = 0xbu

const val NONVOL_FP_NUMREG_ARM64: UInt = 0x8u

const val ARM64_TPIDR2_BLOCK_ALIGN: UInt = 0x10u

const val BREAK_DEBUG_BASE: UInt = 0x80000u

const val ASSERT_BREAKPOINT: UInt = 0x80003u

const val SIZE_OF_80387_REGISTERS: UInt = 0x50u

const val MAXIMUM_SUPPORTED_EXTENSION: UInt = 0x200u

const val EXCEPTION_NONCONTINUABLE: UInt = 0x1u

const val EXCEPTION_UNWINDING: UInt = 0x2u

const val EXCEPTION_EXIT_UNWIND: UInt = 0x4u

const val EXCEPTION_STACK_INVALID: UInt = 0x8u

const val EXCEPTION_NESTED_CALL: UInt = 0x10u

const val EXCEPTION_TARGET_UNWIND: UInt = 0x20u

const val EXCEPTION_COLLIDED_UNWIND: UInt = 0x40u

const val EXCEPTION_SOFTWARE_ORIGINATE: UInt = 0x80u

const val EXCEPTION_MAXIMUM_PARAMETERS: UInt = 0xfu

const val ACCESS_SYSTEM_SECURITY: UInt = 0x1000000u

const val MAXIMUM_ALLOWED: UInt = 0x2000000u

const val SID_REVISION: UInt = 0x1u

const val SID_MAX_SUB_AUTHORITIES: UInt = 0xfu

const val SID_RECOMMENDED_SUB_AUTHORITIES: UInt = 0x1u

const val SID_HASH_SIZE: UInt = 0x20u

const val SECURITY_NULL_RID: Int = 0

const val SECURITY_WORLD_RID: Int = 0

const val SECURITY_LOCAL_RID: Int = 0

const val SECURITY_LOCAL_LOGON_RID: Int = 1

const val SECURITY_CREATOR_OWNER_RID: Int = 0

const val SECURITY_CREATOR_GROUP_RID: Int = 1

const val SECURITY_CREATOR_OWNER_SERVER_RID: Int = 2

const val SECURITY_CREATOR_GROUP_SERVER_RID: Int = 3

const val SECURITY_CREATOR_OWNER_RIGHTS_RID: Int = 4

const val SECURITY_DIALUP_RID: Int = 1

const val SECURITY_NETWORK_RID: Int = 2

const val SECURITY_BATCH_RID: Int = 3

const val SECURITY_INTERACTIVE_RID: Int = 4

const val SECURITY_LOGON_IDS_RID: Int = 5

const val SECURITY_LOGON_IDS_RID_COUNT: Int = 3

const val SECURITY_SERVICE_RID: Int = 6

const val SECURITY_ANONYMOUS_LOGON_RID: Int = 7

const val SECURITY_PROXY_RID: Int = 8

const val SECURITY_ENTERPRISE_CONTROLLERS_RID: Int = 9

const val SECURITY_SERVER_LOGON_RID: Int = 9

const val SECURITY_PRINCIPAL_SELF_RID: Int = 10

const val SECURITY_AUTHENTICATED_USER_RID: Int = 11

const val SECURITY_RESTRICTED_CODE_RID: Int = 12

const val SECURITY_TERMINAL_SERVER_RID: Int = 13

const val SECURITY_REMOTE_LOGON_RID: Int = 14

const val SECURITY_THIS_ORGANIZATION_RID: Int = 15

const val SECURITY_IUSER_RID: Int = 17

const val SECURITY_LOCAL_SYSTEM_RID: Int = 18

const val SECURITY_LOCAL_SERVICE_RID: Int = 19

const val SECURITY_NETWORK_SERVICE_RID: Int = 20

const val SECURITY_NT_NON_UNIQUE: Int = 21

const val SECURITY_NT_NON_UNIQUE_SUB_AUTH_COUNT: Int = 3

const val SECURITY_ENTERPRISE_READONLY_CONTROLLERS_RID: Int = 22

const val SECURITY_BUILTIN_DOMAIN_RID: Int = 32

const val SECURITY_WRITE_RESTRICTED_CODE_RID: Int = 33

const val SECURITY_PACKAGE_BASE_RID: Int = 64

const val SECURITY_PACKAGE_RID_COUNT: Int = 2

const val SECURITY_PACKAGE_NTLM_RID: Int = 10

const val SECURITY_PACKAGE_SCHANNEL_RID: Int = 14

const val SECURITY_PACKAGE_DIGEST_RID: Int = 21

const val SECURITY_CRED_TYPE_BASE_RID: Int = 65

const val SECURITY_CRED_TYPE_RID_COUNT: Int = 2

const val SECURITY_CRED_TYPE_THIS_ORG_CERT_RID: Int = 1

const val SECURITY_MIN_BASE_RID: Int = 80

const val SECURITY_SERVICE_ID_BASE_RID: Int = 80

const val SECURITY_SERVICE_ID_RID_COUNT: Int = 6

const val SECURITY_RESERVED_ID_BASE_RID: Int = 81

const val SECURITY_APPPOOL_ID_BASE_RID: Int = 82

const val SECURITY_APPPOOL_ID_RID_COUNT: Int = 6

const val SECURITY_VIRTUALSERVER_ID_BASE_RID: Int = 83

const val SECURITY_VIRTUALSERVER_ID_RID_COUNT: Int = 6

const val SECURITY_USERMODEDRIVERHOST_ID_BASE_RID: Int = 84

const val SECURITY_USERMODEDRIVERHOST_ID_RID_COUNT: Int = 6

const val SECURITY_CLOUD_INFRASTRUCTURE_SERVICES_ID_BASE_RID: Int = 85

const val SECURITY_CLOUD_INFRASTRUCTURE_SERVICES_ID_RID_COUNT: Int = 6

const val SECURITY_WMIHOST_ID_BASE_RID: Int = 86

const val SECURITY_WMIHOST_ID_RID_COUNT: Int = 6

const val SECURITY_TASK_ID_BASE_RID: Int = 87

const val SECURITY_NFS_ID_BASE_RID: Int = 88

const val SECURITY_COM_ID_BASE_RID: Int = 89

const val SECURITY_WINDOW_MANAGER_BASE_RID: Int = 90

const val SECURITY_RDV_GFX_BASE_RID: Int = 91

const val SECURITY_DASHOST_ID_BASE_RID: Int = 92

const val SECURITY_DASHOST_ID_RID_COUNT: Int = 6

const val SECURITY_USERMANAGER_ID_BASE_RID: Int = 93

const val SECURITY_USERMANAGER_ID_RID_COUNT: Int = 6

const val SECURITY_WINRM_ID_BASE_RID: Int = 94

const val SECURITY_WINRM_ID_RID_COUNT: Int = 6

const val SECURITY_CCG_ID_BASE_RID: Int = 95

const val SECURITY_UMFD_BASE_RID: Int = 96

const val SECURITY_UNIQUIFIED_SERVICE_BASE_RID: Int = 97

const val SECURITY_VIRTUALACCOUNT_ID_RID_COUNT: Int = 6

const val SECURITY_EDGE_CLOUD_INFRASTRUCTURE_SERVICE_ID_BASE_RID: Int = 98

const val SECURITY_RESTRICTED_SERVICES_BASE_RID: Int = 99

const val SECURITY_RESTRICTED_SERVICES_RID_COUNT: Int = 6

const val SECURITY_SHADOWADMINACCOUNT_RID: Int = 100

const val SECURITY_AGENTIC_PLATFORM_BASE_RID: Int = 101

const val SECURITY_MAX_BASE_RID: Int = 111

const val SECURITY_MAX_ALWAYS_FILTERED: Int = 999

const val SECURITY_MIN_NEVER_FILTERED: Int = 1000

const val SECURITY_OTHER_ORGANIZATION_RID: Int = 1000

const val SECURITY_WINDOWSMOBILE_ID_BASE_RID: Int = 112

const val SECURITY_INSTALLER_GROUP_CAPABILITY_BASE: UInt = 0x20u

const val SECURITY_INSTALLER_GROUP_CAPABILITY_RID_COUNT: UInt = 0x9u

const val SECURITY_INSTALLER_CAPABILITY_RID_COUNT: UInt = 0xau

const val SECURITY_LOCAL_ACCOUNT_RID: Int = 113

const val SECURITY_LOCAL_ACCOUNT_AND_ADMIN_RID: Int = 114

const val DOMAIN_GROUP_RID_AUTHORIZATION_DATA_IS_COMPOUNDED: Int = 496

const val DOMAIN_GROUP_RID_AUTHORIZATION_DATA_CONTAINS_CLAIMS: Int = 497

const val DOMAIN_GROUP_RID_ENTERPRISE_READONLY_DOMAIN_CONTROLLERS: Int = 498

const val FOREST_USER_RID_MAX: Int = 499

const val DOMAIN_USER_RID_ADMIN: Int = 500

const val DOMAIN_USER_RID_GUEST: Int = 501

const val DOMAIN_USER_RID_KRBTGT: Int = 502

const val DOMAIN_USER_RID_DEFAULT_ACCOUNT: Int = 503

const val DOMAIN_USER_RID_WDAG_ACCOUNT: Int = 504

const val DOMAIN_USER_RID_MAX: Int = 999

const val DOMAIN_GROUP_RID_ADMINS: Int = 512

const val DOMAIN_GROUP_RID_USERS: Int = 513

const val DOMAIN_GROUP_RID_GUESTS: Int = 514

const val DOMAIN_GROUP_RID_COMPUTERS: Int = 515

const val DOMAIN_GROUP_RID_CONTROLLERS: Int = 516

const val DOMAIN_GROUP_RID_CERT_ADMINS: Int = 517

const val DOMAIN_GROUP_RID_SCHEMA_ADMINS: Int = 518

const val DOMAIN_GROUP_RID_ENTERPRISE_ADMINS: Int = 519

const val DOMAIN_GROUP_RID_POLICY_ADMINS: Int = 520

const val DOMAIN_GROUP_RID_READONLY_CONTROLLERS: Int = 521

const val DOMAIN_GROUP_RID_CLONEABLE_CONTROLLERS: Int = 522

const val DOMAIN_GROUP_RID_CDC_RESERVED: Int = 524

const val DOMAIN_GROUP_RID_PROTECTED_USERS: Int = 525

const val DOMAIN_GROUP_RID_KEY_ADMINS: Int = 526

const val DOMAIN_GROUP_RID_ENTERPRISE_KEY_ADMINS: Int = 527

const val DOMAIN_GROUP_RID_FOREST_TRUSTS: Int = 528

const val DOMAIN_GROUP_RID_EXTERNAL_TRUSTS: Int = 529

const val DOMAIN_ALIAS_RID_ADMINS: Int = 544

const val DOMAIN_ALIAS_RID_USERS: Int = 545

const val DOMAIN_ALIAS_RID_GUESTS: Int = 546

const val DOMAIN_ALIAS_RID_POWER_USERS: Int = 547

const val DOMAIN_ALIAS_RID_ACCOUNT_OPS: Int = 548

const val DOMAIN_ALIAS_RID_SYSTEM_OPS: Int = 549

const val DOMAIN_ALIAS_RID_PRINT_OPS: Int = 550

const val DOMAIN_ALIAS_RID_BACKUP_OPS: Int = 551

const val DOMAIN_ALIAS_RID_REPLICATOR: Int = 552

const val DOMAIN_ALIAS_RID_RAS_SERVERS: Int = 553

const val DOMAIN_ALIAS_RID_PREW2KCOMPACCESS: Int = 554

const val DOMAIN_ALIAS_RID_REMOTE_DESKTOP_USERS: Int = 555

const val DOMAIN_ALIAS_RID_NETWORK_CONFIGURATION_OPS: Int = 556

const val DOMAIN_ALIAS_RID_INCOMING_FOREST_TRUST_BUILDERS: Int = 557

const val DOMAIN_ALIAS_RID_MONITORING_USERS: Int = 558

const val DOMAIN_ALIAS_RID_LOGGING_USERS: Int = 559

const val DOMAIN_ALIAS_RID_AUTHORIZATIONACCESS: Int = 560

const val DOMAIN_ALIAS_RID_TS_LICENSE_SERVERS: Int = 561

const val DOMAIN_ALIAS_RID_DCOM_USERS: Int = 562

const val DOMAIN_ALIAS_RID_IUSERS: Int = 568

const val DOMAIN_ALIAS_RID_CRYPTO_OPERATORS: Int = 569

const val DOMAIN_ALIAS_RID_CACHEABLE_PRINCIPALS_GROUP: Int = 571

const val DOMAIN_ALIAS_RID_NON_CACHEABLE_PRINCIPALS_GROUP: Int = 572

const val DOMAIN_ALIAS_RID_EVENT_LOG_READERS_GROUP: Int = 573

const val DOMAIN_ALIAS_RID_CERTSVC_DCOM_ACCESS_GROUP: Int = 574

const val DOMAIN_ALIAS_RID_RDS_REMOTE_ACCESS_SERVERS: Int = 575

const val DOMAIN_ALIAS_RID_RDS_ENDPOINT_SERVERS: Int = 576

const val DOMAIN_ALIAS_RID_RDS_MANAGEMENT_SERVERS: Int = 577

const val DOMAIN_ALIAS_RID_HYPER_V_ADMINS: Int = 578

const val DOMAIN_ALIAS_RID_ACCESS_CONTROL_ASSISTANCE_OPS: Int = 579

const val DOMAIN_ALIAS_RID_REMOTE_MANAGEMENT_USERS: Int = 580

const val DOMAIN_ALIAS_RID_DEFAULT_ACCOUNT: Int = 581

const val DOMAIN_ALIAS_RID_STORAGE_REPLICA_ADMINS: Int = 582

const val DOMAIN_ALIAS_RID_DEVICE_OWNERS: Int = 583

const val DOMAIN_ALIAS_RID_USER_MODE_HARDWARE_OPERATORS: Int = 584

const val DOMAIN_ALIAS_RID_OPENSSH_USERS: Int = 585

const val DOMAIN_ALIAS_RID_CUA_USERS: Int = 586

const val SECURITY_APP_PACKAGE_BASE_RID: Int = 2

const val SECURITY_BUILTIN_APP_PACKAGE_RID_COUNT: Int = 2

const val SECURITY_APP_PACKAGE_RID_COUNT: Int = 8

const val SECURITY_CAPABILITY_BASE_RID: Int = 3

const val SECURITY_CAPABILITY_APP_RID: Int = 1024

const val SECURITY_CAPABILITY_APP_SILO_RID: Int = 65536

const val SECURITY_BUILTIN_CAPABILITY_RID_COUNT: Int = 2

const val SECURITY_CAPABILITY_RID_COUNT: Int = 5

const val SECURITY_PARENT_PACKAGE_RID_COUNT: Int = 8

const val SECURITY_CHILD_PACKAGE_RID_COUNT: Int = 12

const val SECURITY_BUILTIN_PACKAGE_ANY_PACKAGE: Int = 1

const val SECURITY_BUILTIN_PACKAGE_ANY_RESTRICTED_PACKAGE: Int = 2

const val SECURITY_CAPABILITY_INTERNET_CLIENT: Int = 1

const val SECURITY_CAPABILITY_INTERNET_CLIENT_SERVER: Int = 2

const val SECURITY_CAPABILITY_PRIVATE_NETWORK_CLIENT_SERVER: Int = 3

const val SECURITY_CAPABILITY_PICTURES_LIBRARY: Int = 4

const val SECURITY_CAPABILITY_VIDEOS_LIBRARY: Int = 5

const val SECURITY_CAPABILITY_MUSIC_LIBRARY: Int = 6

const val SECURITY_CAPABILITY_DOCUMENTS_LIBRARY: Int = 7

const val SECURITY_CAPABILITY_ENTERPRISE_AUTHENTICATION: Int = 8

const val SECURITY_CAPABILITY_SHARED_USER_CERTIFICATES: Int = 9

const val SECURITY_CAPABILITY_REMOVABLE_STORAGE: Int = 10

const val SECURITY_CAPABILITY_APPOINTMENTS: Int = 11

const val SECURITY_CAPABILITY_CONTACTS: Int = 12

const val SECURITY_CAPABILITY_INTERNET_EXPLORER: Int = 4096

const val SECURITY_MANDATORY_UNTRUSTED_RID: Int = 0

const val SECURITY_MANDATORY_LOW_RID: Int = 4096

const val SECURITY_MANDATORY_MEDIUM_RID: Int = 8192

const val SECURITY_MANDATORY_MEDIUM_PLUS_RID: UInt = 0x2100u

const val SECURITY_MANDATORY_HIGH_RID: Int = 12288

const val SECURITY_MANDATORY_SYSTEM_RID: Int = 16384

const val SECURITY_MANDATORY_PROTECTED_PROCESS_RID: Int = 20480

const val SECURITY_MANDATORY_MEDIUM_PLUS_CREDUI_RID: UInt = 0x200au

const val SECURITY_MANDATORY_MAXIMUM_USER_RID: Int = 16384

const val SECURITY_AUTHENTICATION_AUTHORITY_RID_COUNT: Int = 1

const val SECURITY_AUTHENTICATION_AUTHORITY_ASSERTED_RID: Int = 1

const val SECURITY_AUTHENTICATION_SERVICE_ASSERTED_RID: Int = 2

const val SECURITY_AUTHENTICATION_FRESH_KEY_AUTH_RID: Int = 3

const val SECURITY_AUTHENTICATION_KEY_TRUST_RID: Int = 4

const val SECURITY_AUTHENTICATION_KEY_PROPERTY_MFA_RID: Int = 5

const val SECURITY_AUTHENTICATION_KEY_PROPERTY_ATTESTATION_RID: Int = 6

const val SECURITY_PROCESS_TRUST_AUTHORITY_RID_COUNT: Int = 2

const val SECURITY_PROCESS_PROTECTION_TYPE_FULL_RID: Int = 1024

const val SECURITY_PROCESS_PROTECTION_TYPE_LITE_RID: Int = 512

const val SECURITY_PROCESS_PROTECTION_TYPE_NONE_RID: Int = 0

const val SECURITY_PROCESS_PROTECTION_LEVEL_WINTCB_RID: Int = 8192

const val SECURITY_PROCESS_PROTECTION_LEVEL_WINDOWS_RID: Int = 4096

const val SECURITY_PROCESS_PROTECTION_LEVEL_APP_RID: Int = 2048

const val SECURITY_PROCESS_PROTECTION_LEVEL_ANTIMALWARE_RID: Int = 1536

const val SECURITY_PROCESS_PROTECTION_LEVEL_AUTHENTICODE_RID: Int = 1024

const val SECURITY_PROCESS_PROTECTION_LEVEL_NONE_RID: Int = 0

const val SECURITY_TRUSTED_INSTALLER_RID1: UInt = 0x38fb89b5u

const val SECURITY_TRUSTED_INSTALLER_RID2: UInt = 0xcbc28419u

const val SECURITY_TRUSTED_INSTALLER_RID3: UInt = 0x6d236c5cu

const val SECURITY_TRUSTED_INSTALLER_RID4: UInt = 0x6e770057u

const val SECURITY_TRUSTED_INSTALLER_RID5: UInt = 0x876402c0u

const val SE_GROUP_MANDATORY: Int = 1

const val SE_GROUP_ENABLED_BY_DEFAULT: Int = 2

const val SE_GROUP_ENABLED: Int = 4

const val SE_GROUP_OWNER: Int = 8

const val SE_GROUP_USE_FOR_DENY_ONLY: Int = 16

const val SE_GROUP_INTEGRITY: Int = 32

const val SE_GROUP_INTEGRITY_ENABLED: Int = 64

const val SE_GROUP_LOGON_ID: Int = -1073741824

const val SE_GROUP_RESOURCE: Int = 536870912

const val ACL_REVISION1: UInt = 0x1u

const val ACL_REVISION2: UInt = 0x2u

const val ACL_REVISION3: UInt = 0x3u

const val ACL_REVISION4: UInt = 0x4u

const val MAX_ACL_REVISION: UInt = 0x4u

const val ACCESS_MIN_MS_ACE_TYPE: UInt = 0x0u

const val ACCESS_ALLOWED_ACE_TYPE: UInt = 0x0u

const val ACCESS_DENIED_ACE_TYPE: UInt = 0x1u

const val SYSTEM_AUDIT_ACE_TYPE: UInt = 0x2u

const val SYSTEM_ALARM_ACE_TYPE: UInt = 0x3u

const val ACCESS_MAX_MS_V2_ACE_TYPE: UInt = 0x3u

const val ACCESS_ALLOWED_COMPOUND_ACE_TYPE: UInt = 0x4u

const val ACCESS_MAX_MS_V3_ACE_TYPE: UInt = 0x4u

const val ACCESS_MIN_MS_OBJECT_ACE_TYPE: UInt = 0x5u

const val ACCESS_ALLOWED_OBJECT_ACE_TYPE: UInt = 0x5u

const val ACCESS_DENIED_OBJECT_ACE_TYPE: UInt = 0x6u

const val SYSTEM_AUDIT_OBJECT_ACE_TYPE: UInt = 0x7u

const val SYSTEM_ALARM_OBJECT_ACE_TYPE: UInt = 0x8u

const val ACCESS_MAX_MS_OBJECT_ACE_TYPE: UInt = 0x8u

const val ACCESS_MAX_MS_V4_ACE_TYPE: UInt = 0x8u

const val ACCESS_MAX_MS_ACE_TYPE: UInt = 0x8u

const val ACCESS_ALLOWED_CALLBACK_ACE_TYPE: UInt = 0x9u

const val ACCESS_DENIED_CALLBACK_ACE_TYPE: UInt = 0xau

const val ACCESS_ALLOWED_CALLBACK_OBJECT_ACE_TYPE: UInt = 0xbu

const val ACCESS_DENIED_CALLBACK_OBJECT_ACE_TYPE: UInt = 0xcu

const val SYSTEM_AUDIT_CALLBACK_ACE_TYPE: UInt = 0xdu

const val SYSTEM_ALARM_CALLBACK_ACE_TYPE: UInt = 0xeu

const val SYSTEM_AUDIT_CALLBACK_OBJECT_ACE_TYPE: UInt = 0xfu

const val SYSTEM_ALARM_CALLBACK_OBJECT_ACE_TYPE: UInt = 0x10u

const val SYSTEM_MANDATORY_LABEL_ACE_TYPE: UInt = 0x11u

const val SYSTEM_RESOURCE_ATTRIBUTE_ACE_TYPE: UInt = 0x12u

const val SYSTEM_SCOPED_POLICY_ID_ACE_TYPE: UInt = 0x13u

const val SYSTEM_PROCESS_TRUST_LABEL_ACE_TYPE: UInt = 0x14u

const val SYSTEM_ACCESS_FILTER_ACE_TYPE: UInt = 0x15u

const val ACCESS_MAX_MS_V5_ACE_TYPE: UInt = 0x15u

const val VALID_INHERIT_FLAGS: UInt = 0x1fu

const val CRITICAL_ACE_FLAG: UInt = 0x20u

const val TRUST_PROTECTED_FILTER_ACE_FLAG: UInt = 0x40u

const val SYSTEM_MANDATORY_LABEL_NO_WRITE_UP: UInt = 0x1u

const val SYSTEM_MANDATORY_LABEL_NO_READ_UP: UInt = 0x2u

const val SYSTEM_MANDATORY_LABEL_NO_EXECUTE_UP: UInt = 0x4u

const val SYSTEM_PROCESS_TRUST_LABEL_VALID_MASK: UInt = 0xffffffu

const val SYSTEM_PROCESS_TRUST_NOCONSTRAINT_MASK: UInt = 0xffffffffu

const val SYSTEM_ACCESS_FILTER_VALID_MASK: UInt = 0xffffffu

const val SYSTEM_ACCESS_FILTER_NOCONSTRAINT_MASK: UInt = 0xffffffffu

const val SECURITY_DESCRIPTOR_REVISION: UInt = 0x1u

const val SECURITY_DESCRIPTOR_REVISION1: UInt = 0x1u

const val ACCESS_OBJECT_GUID: UInt = 0x0u

const val ACCESS_PROPERTY_SET_GUID: UInt = 0x1u

const val ACCESS_PROPERTY_GUID: UInt = 0x2u

const val ACCESS_MAX_LEVEL: UInt = 0x4u

const val AUDIT_ALLOW_NO_PRIVILEGE: UInt = 0x1u

const val ACCESS_DS_SOURCE_A: String = "DS"

const val ACCESS_DS_SOURCE_W: String = "DS"

const val ACCESS_DS_OBJECT_TYPE_NAME_A: String = "Directory Service Object"

const val ACCESS_DS_OBJECT_TYPE_NAME_W: String = "Directory Service Object"

const val PRIVILEGE_SET_ALL_NECESSARY: UInt = 0x1u

const val ACCESS_REASON_TYPE_MASK: UInt = 0xff0000u

const val ACCESS_REASON_DATA_MASK: UInt = 0xffffu

const val ACCESS_REASON_STAGING_MASK: UInt = 0x80000000u

const val ACCESS_REASON_EXDATA_MASK: UInt = 0x7f000000u

const val SE_SECURITY_DESCRIPTOR_FLAG_NO_OWNER_ACE: UInt = 0x1u

const val SE_SECURITY_DESCRIPTOR_FLAG_NO_LABEL_ACE: UInt = 0x2u

const val SE_SECURITY_DESCRIPTOR_FLAG_NO_ACCESS_FILTER_ACE: UInt = 0x4u

const val SE_SECURITY_DESCRIPTOR_VALID_FLAGS: UInt = 0x7u

const val SE_ACCESS_CHECK_FLAG_NO_LEARNING_MODE_LOGGING: UInt = 0x8u

const val SE_ACCESS_CHECK_VALID_FLAGS: UInt = 0x8u

const val SE_ACTIVATE_AS_USER_CAPABILITY: String = "activateAsUser"

const val SE_CONSTRAINED_IMPERSONATION_CAPABILITY: String = "constrainedImpersonation"

const val SE_SESSION_IMPERSONATION_CAPABILITY: String = "sessionImpersonation"

const val SE_MUMA_CAPABILITY: String = "muma"

const val SE_DEVELOPMENT_MODE_NETWORK_CAPABILITY: String = "developmentModeNetwork"

const val SE_LEARNING_MODE_LOGGING_CAPABILITY: String = "learningModeLogging"

const val SE_PERMISSIVE_LEARNING_MODE_CAPABILITY: String = "permissiveLearningMode"

const val SE_APP_SILO_VOLUME_ROOT_MINIMAL_CAPABILITY: String = "isolatedWin32-volumeRootMinimal"

const val SE_APP_SILO_PROFILES_ROOT_MINIMAL_CAPABILITY: String = "isolatedWin32-profilesRootMinimal"

const val SE_APP_SILO_USER_PROFILE_MINIMAL_CAPABILITY: String = "isolatedWin32-userProfileMinimal"

const val SE_APP_SILO_PROMPT_FOR_ACCESS_CAPABILITY: String = "isolatedWin32-promptForAccess"

const val SE_APP_SILO_ACCESS_TO_PUBLISHER_DIRECTORY_CAPABILITY: String = "isolatedWin32-accessToPublisherDirectory"

const val SE_APP_SILO_PRINT_CAPABILITY: String = "isolatedWin32-print"

const val SE_APP_SILO_SCANNER_CAPABILITY: String = "isolatedWin32-scanner"

const val POLICY_AUDIT_SUBCATEGORY_COUNT: UInt = 0x3cu

const val TOKEN_SOURCE_LENGTH: UInt = 0x8u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_INVALID: UInt = 0x0u

const val CLAIM_SECURITY_ATTRIBUTE_CUSTOM_FLAGS: UInt = 0xffff0000u

const val CLAIM_SECURITY_ATTRIBUTES_INFORMATION_VERSION_V1: UInt = 0x1u

const val CLAIM_SECURITY_ATTRIBUTES_INFORMATION_VERSION: UInt = 0x1u

const val PROCESS_TRUST_LABEL_SECURITY_INFORMATION: Int = 128

const val ACCESS_FILTER_SECURITY_INFORMATION: Int = 256

const val SE_SIGNING_LEVEL_UNCHECKED: UInt = 0x0u

const val SE_SIGNING_LEVEL_UNSIGNED: UInt = 0x1u

const val SE_SIGNING_LEVEL_ENTERPRISE: UInt = 0x2u

const val SE_SIGNING_LEVEL_CUSTOM_1: UInt = 0x3u

const val SE_SIGNING_LEVEL_DEVELOPER: UInt = 0x3u

const val SE_SIGNING_LEVEL_AUTHENTICODE: UInt = 0x4u

const val SE_SIGNING_LEVEL_CUSTOM_2: UInt = 0x5u

const val SE_SIGNING_LEVEL_STORE: UInt = 0x6u

const val SE_SIGNING_LEVEL_CUSTOM_3: UInt = 0x7u

const val SE_SIGNING_LEVEL_ANTIMALWARE: UInt = 0x7u

const val SE_SIGNING_LEVEL_MICROSOFT: UInt = 0x8u

const val SE_SIGNING_LEVEL_CUSTOM_4: UInt = 0x9u

const val SE_SIGNING_LEVEL_CUSTOM_5: UInt = 0xau

const val SE_SIGNING_LEVEL_DYNAMIC_CODEGEN: UInt = 0xbu

const val SE_SIGNING_LEVEL_WINDOWS: UInt = 0xcu

const val SE_SIGNING_LEVEL_CUSTOM_7: UInt = 0xdu

const val SE_SIGNING_LEVEL_WINDOWS_TCB: UInt = 0xeu

const val SE_SIGNING_LEVEL_CUSTOM_6: UInt = 0xfu

const val JOB_OBJECT_ASSIGN_PROCESS: UInt = 0x1u

const val JOB_OBJECT_SET_ATTRIBUTES: UInt = 0x2u

const val JOB_OBJECT_QUERY: UInt = 0x4u

const val JOB_OBJECT_TERMINATE: UInt = 0x8u

const val JOB_OBJECT_SET_SECURITY_ATTRIBUTES: UInt = 0x10u

const val JOB_OBJECT_IMPERSONATE: UInt = 0x20u

const val FLS_MAXIMUM_AVAILABLE: UInt = 0xff0u

const val TLS_MINIMUM_AVAILABLE: UInt = 0x40u

const val THREAD_DYNAMIC_CODE_ALLOW: UInt = 0x1u

const val THREAD_BASE_PRIORITY_LOWRT: UInt = 0xfu

const val THREAD_BASE_PRIORITY_MAX: UInt = 0x2u

const val THREAD_BASE_PRIORITY_MIN: Int = -2

const val THREAD_BASE_PRIORITY_IDLE: Int = -15

const val COMPONENT_KTM: UInt = 0x1u

const val COMPONENT_VALID_FLAGS: UInt = 0x1u

const val MEMORY_PRIORITY_LOWEST: UInt = 0x0u

const val DYNAMIC_EH_CONTINUATION_TARGET_ADD: UInt = 0x1u

const val DYNAMIC_EH_CONTINUATION_TARGET_PROCESSED: UInt = 0x2u

const val DYNAMIC_ENFORCED_ADDRESS_RANGE_ADD: UInt = 0x1u

const val DYNAMIC_ENFORCED_ADDRESS_RANGE_PROCESSED: UInt = 0x2u

const val QUOTA_LIMITS_USE_DEFAULT_LIMITS: UInt = 0x10u

const val MAX_HW_COUNTERS: UInt = 0x10u

const val THREAD_PROFILING_FLAG_DISPATCH: UInt = 0x1u

const val JOB_OBJECT_NET_RATE_CONTROL_MAX_DSCP_TAG: UInt = 0x40u

const val JOB_OBJECT_MSG_END_OF_JOB_TIME: UInt = 0x1u

const val JOB_OBJECT_MSG_END_OF_PROCESS_TIME: UInt = 0x2u

const val JOB_OBJECT_MSG_ACTIVE_PROCESS_LIMIT: UInt = 0x3u

const val JOB_OBJECT_MSG_ACTIVE_PROCESS_ZERO: UInt = 0x4u

const val JOB_OBJECT_MSG_NEW_PROCESS: UInt = 0x6u

const val JOB_OBJECT_MSG_EXIT_PROCESS: UInt = 0x7u

const val JOB_OBJECT_MSG_ABNORMAL_EXIT_PROCESS: UInt = 0x8u

const val JOB_OBJECT_MSG_PROCESS_MEMORY_LIMIT: UInt = 0x9u

const val JOB_OBJECT_MSG_JOB_MEMORY_LIMIT: UInt = 0xau

const val JOB_OBJECT_MSG_NOTIFICATION_LIMIT: UInt = 0xbu

const val JOB_OBJECT_MSG_JOB_CYCLE_TIME_LIMIT: UInt = 0xcu

const val JOB_OBJECT_MSG_SILO_TERMINATED: UInt = 0xdu

const val JOB_OBJECT_MSG_MINIMUM: UInt = 0x1u

const val JOB_OBJECT_MSG_MAXIMUM: UInt = 0xdu

const val JOB_OBJECT_UILIMIT_IME: UInt = 0x100u

const val JOB_OBJECT_UILIMIT_INJECTION: UInt = 0x200u

const val JOB_OBJECT_UILIMIT_ALL: UInt = 0x3ffu

const val JOB_OBJECT_UI_VALID_FLAGS: UInt = 0x3ffu

const val JOB_OBJECT_CPU_RATE_CONTROL_PER_PROCESSOR_CAPS: UInt = 0x20u

const val MEMORY_PARTITION_QUERY_ACCESS: UInt = 0x1u

const val MEMORY_PARTITION_MODIFY_ACCESS: UInt = 0x2u

const val MUTANT_QUERY_STATE: UInt = 0x1u

const val TIME_ZONE_ID_UNKNOWN: UInt = 0x0u

const val TIME_ZONE_ID_STANDARD: UInt = 0x1u

const val TIME_ZONE_ID_DAYLIGHT: UInt = 0x2u

const val LTP_PC_SMT: UInt = 0x1u

const val CACHE_FULLY_ASSOCIATIVE: UInt = 0xffu

const val PROCESSOR_INTEL_386: UInt = 0x182u

const val PROCESSOR_INTEL_486: UInt = 0x1e6u

const val PROCESSOR_INTEL_PENTIUM: UInt = 0x24au

const val PROCESSOR_INTEL_IA64: UInt = 0x898u

const val PROCESSOR_AMD_X8664: UInt = 0x21d8u

const val PROCESSOR_MIPS_R4000: UInt = 0xfa0u

const val PROCESSOR_ALPHA_21064: UInt = 0x5248u

const val PROCESSOR_PPC_601: UInt = 0x259u

const val PROCESSOR_PPC_603: UInt = 0x25bu

const val PROCESSOR_PPC_604: UInt = 0x25cu

const val PROCESSOR_PPC_620: UInt = 0x26cu

const val PROCESSOR_HITACHI_SH3: UInt = 0x2713u

const val PROCESSOR_HITACHI_SH3E: UInt = 0x2714u

const val PROCESSOR_HITACHI_SH4: UInt = 0x2715u

const val PROCESSOR_MOTOROLA_821: UInt = 0x335u

const val PROCESSOR_SHx_SH3: UInt = 0x67u

const val PROCESSOR_SHx_SH4: UInt = 0x68u

const val PROCESSOR_STRONGARM: UInt = 0xa11u

const val PROCESSOR_ARM720: UInt = 0x720u

const val PROCESSOR_ARM820: UInt = 0x820u

const val PROCESSOR_ARM920: UInt = 0x920u

const val PROCESSOR_ARM_7TDMI: UInt = 0x11171u

const val PROCESSOR_OPTIL: UInt = 0x494fu

const val XSTATE_LEGACY_FLOATING_POINT: UInt = 0x0u

const val XSTATE_LEGACY_SSE: UInt = 0x1u

const val XSTATE_GSSE: UInt = 0x2u

const val XSTATE_AVX: UInt = 0x2u

const val XSTATE_MPX_BNDREGS: UInt = 0x3u

const val XSTATE_MPX_BNDCSR: UInt = 0x4u

const val XSTATE_AVX512_KMASK: UInt = 0x5u

const val XSTATE_AVX512_ZMM_H: UInt = 0x6u

const val XSTATE_AVX512_ZMM: UInt = 0x7u

const val XSTATE_IPT: UInt = 0x8u

const val XSTATE_PASID: UInt = 0xau

const val XSTATE_CET_U: UInt = 0xbu

const val XSTATE_CET_S: UInt = 0xcu

const val XSTATE_AMX_TILE_CONFIG: UInt = 0x11u

const val XSTATE_AMX_TILE_DATA: UInt = 0x12u

const val XSTATE_LWP: UInt = 0x3eu

const val MAXIMUM_XSTATE_FEATURES: UInt = 0x40u

const val XSTATE_ARM64_SVE: UInt = 0x2u

const val XSTATE_ARM64_SME_ZA: UInt = 0x3u

const val XSTATE_ARM64_SME_TPIDR2: UInt = 0x4u

const val XSTATE_ARM64_SME_ZT: UInt = 0x5u

const val XSTATE_FIRST_NON_LEGACY_FEATURE: UInt = 0x2u

const val XSTATE_COMPACTION_ENABLE: UInt = 0x3fu

const val XSTATE_ALIGN_BIT: UInt = 0x1u

const val XSTATE_XFD_BIT: UInt = 0x2u

const val XSTATE_CONTROLFLAG_XSAVEOPT_MASK: UInt = 0x1u

const val XSTATE_CONTROLFLAG_XSAVEC_MASK: UInt = 0x2u

const val XSTATE_CONTROLFLAG_XFD_MASK: UInt = 0x4u

const val RUNTIME_REPORT_PACKAGE_MAGIC: UInt = 0x52545250u

const val RUNTIME_REPORT_PACKAGE_VERSION_CURRENT: UInt = 0x1u

const val RUNTIME_REPORT_NONCE_SIZE: UInt = 0x20u

const val RUNTIME_REPORT_DIGEST_MAX_SIZE: UInt = 0x40u

const val RUNTIME_REPORT_SIGNATURE_SCHEME_SHA512_RSA_PSS_SHA512: UInt = 0x1u

const val DRIVER_REPORT_DIGEST_MAX_SIZE: UInt = 0x40u

const val DRIVER_REPORT_NAME_MAX_LENGTH: UInt = 0x20u

const val CODE_INTEGRITY_REPORT_GENERATION_VERSION_CURRENT: UInt = 0x1u

const val CODE_INTEGRITY_REPORT_RECORD_VERSION_CURRENT: UInt = 0x1u

const val CFG_CALL_TARGET_VALID: UInt = 0x1u

const val CFG_CALL_TARGET_PROCESSED: UInt = 0x2u

const val CFG_CALL_TARGET_CONVERT_EXPORT_SUPPRESSED_TO_VALID: UInt = 0x4u

const val CFG_CALL_TARGET_VALID_XFG: UInt = 0x8u

const val CFG_CALL_TARGET_CONVERT_XFG_TO_CFG: UInt = 0x10u

const val SESSION_QUERY_ACCESS: UInt = 0x1u

const val SESSION_MODIFY_ACCESS: UInt = 0x2u

const val MEM_TOP_DOWN: UInt = 0x100000u

const val MEM_WRITE_WATCH: UInt = 0x200000u

const val MEM_PHYSICAL: UInt = 0x400000u

const val MEM_ROTATE: UInt = 0x800000u

const val MEM_DIFFERENT_IMAGE_BASE_OK: UInt = 0x800000u

const val MEM_4MB_PAGES: UInt = 0x80000000u

const val MEM_COALESCE_PLACEHOLDERS: UInt = 0x1u

const val MEM_EXTENDED_PARAMETER_GRAPHICS: UInt = 0x1u

const val MEM_EXTENDED_PARAMETER_NONPAGED: UInt = 0x2u

const val MEM_EXTENDED_PARAMETER_ZERO_PAGES_OPTIONAL: UInt = 0x4u

const val MEM_EXTENDED_PARAMETER_NONPAGED_LARGE: UInt = 0x8u

const val MEM_EXTENDED_PARAMETER_NONPAGED_HUGE: UInt = 0x10u

const val MEM_EXTENDED_PARAMETER_SOFT_FAULT_PAGES: UInt = 0x20u

const val MEM_EXTENDED_PARAMETER_EC_CODE: UInt = 0x40u

const val MEM_EXTENDED_PARAMETER_SECURE_PAGES: UInt = 0x80u

const val MEM_EXTENDED_PARAMETER_TAGGED: UInt = 0x100u

const val MEM_EXTENDED_PARAMETER_TYPE_BITS: UInt = 0x8u

const val SEC_HUGE_PAGES: UInt = 0x20000u

const val MEM_SECTION_ATTRIBUTE_SECURE_PAGES: UInt = 0x1u

const val WRITE_WATCH_FLAG_RESET: UInt = 0x1u

const val VM_PREFETCH_TO_WORKING_SET: UInt = 0x1u

const val ENCLAVE_TYPE_SGX: UInt = 0x1u

const val ENCLAVE_TYPE_SGX2: UInt = 0x2u

const val ENCLAVE_TYPE_VBS: UInt = 0x10u

const val ENCLAVE_VBS_FLAG_DEBUG: UInt = 0x1u

const val ENCLAVE_TYPE_VBS_BASIC: UInt = 0x11u

const val VBS_BASIC_PAGE_MEASURED_DATA: UInt = 0x1u

const val VBS_BASIC_PAGE_UNMEASURED_DATA: UInt = 0x2u

const val VBS_BASIC_PAGE_ZERO_FILL: UInt = 0x3u

const val VBS_BASIC_PAGE_THREAD_DESCRIPTOR: UInt = 0x4u

const val VBS_BASIC_PAGE_SYSTEM_CALL: UInt = 0x5u

const val DEDICATED_MEMORY_CACHE_ELIGIBLE: UInt = 0x1u

const val TREE_CONNECT_ATTRIBUTE_PRIVACY: UInt = 0x4000u

const val TREE_CONNECT_ATTRIBUTE_INTEGRITY: UInt = 0x8000u

const val TREE_CONNECT_ATTRIBUTE_GLOBAL: UInt = 0x4u

const val TREE_CONNECT_ATTRIBUTE_PINNED: UInt = 0x2u

const val FILE_ATTRIBUTE_STRICTLY_SEQUENTIAL: UInt = 0x20000000u

const val MAILSLOT_NO_MESSAGE: UInt = 0xffffffffu

const val MAILSLOT_WAIT_FOREVER: UInt = 0xffffffffu

const val FILE_CASE_SENSITIVE_SEARCH: UInt = 0x1u

const val FILE_CASE_PRESERVED_NAMES: UInt = 0x2u

const val FILE_UNICODE_ON_DISK: UInt = 0x4u

const val FILE_PERSISTENT_ACLS: UInt = 0x8u

const val FILE_FILE_COMPRESSION: UInt = 0x10u

const val FILE_VOLUME_QUOTAS: UInt = 0x20u

const val FILE_SUPPORTS_SPARSE_FILES: UInt = 0x40u

const val FILE_SUPPORTS_REPARSE_POINTS: UInt = 0x80u

const val FILE_SUPPORTS_REMOTE_STORAGE: UInt = 0x100u

const val FILE_RETURNS_CLEANUP_RESULT_INFO: UInt = 0x200u

const val FILE_SUPPORTS_POSIX_UNLINK_RENAME: UInt = 0x400u

const val FILE_SUPPORTS_BYPASS_IO: UInt = 0x800u

const val FILE_SUPPORTS_STREAM_SNAPSHOTS: UInt = 0x1000u

const val FILE_SUPPORTS_CASE_SENSITIVE_DIRS: UInt = 0x2000u

const val FILE_VOLUME_IS_COMPRESSED: UInt = 0x8000u

const val FILE_SUPPORTS_OBJECT_IDS: UInt = 0x10000u

const val FILE_SUPPORTS_ENCRYPTION: UInt = 0x20000u

const val FILE_NAMED_STREAMS: UInt = 0x40000u

const val FILE_READ_ONLY_VOLUME: UInt = 0x80000u

const val FILE_SEQUENTIAL_WRITE_ONCE: UInt = 0x100000u

const val FILE_SUPPORTS_TRANSACTIONS: UInt = 0x200000u

const val FILE_SUPPORTS_HARD_LINKS: UInt = 0x400000u

const val FILE_SUPPORTS_EXTENDED_ATTRIBUTES: UInt = 0x800000u

const val FILE_SUPPORTS_OPEN_BY_FILE_ID: UInt = 0x1000000u

const val FILE_SUPPORTS_USN_JOURNAL: UInt = 0x2000000u

const val FILE_SUPPORTS_INTEGRITY_STREAMS: UInt = 0x4000000u

const val FILE_SUPPORTS_BLOCK_REFCOUNTING: UInt = 0x8000000u

const val FILE_SUPPORTS_SPARSE_VDL: UInt = 0x10000000u

const val FILE_DAX_VOLUME: UInt = 0x20000000u

const val FILE_SUPPORTS_GHOSTING: UInt = 0x40000000u

const val FILE_NAME_FLAG_HARDLINK: UInt = 0x0u

const val FILE_NAME_FLAG_NTFS: UInt = 0x1u

const val FILE_NAME_FLAG_DOS: UInt = 0x2u

const val FILE_NAME_FLAG_BOTH: UInt = 0x3u

const val FILE_NAME_FLAGS_UNSPECIFIED: UInt = 0x80u

const val LX_FILE_METADATA_HAS_UID: UInt = 0x1u

const val LX_FILE_METADATA_HAS_GID: UInt = 0x2u

const val LX_FILE_METADATA_HAS_MODE: UInt = 0x4u

const val LX_FILE_METADATA_HAS_DEVICE_ID: UInt = 0x8u

const val LX_FILE_CASE_SENSITIVE_DIR: UInt = 0x10u

const val FILE_CS_FLAG_CASE_SENSITIVE_DIR: UInt = 0x1u

const val FLUSH_FLAGS_FILE_DATA_ONLY: UInt = 0x1u

const val FLUSH_FLAGS_NO_SYNC: UInt = 0x2u

const val FLUSH_FLAGS_FILE_DATA_SYNC_ONLY: UInt = 0x4u

const val FLUSH_FLAGS_FLUSH_AND_PURGE: UInt = 0x8u

const val IO_REPARSE_TAG_RESERVED_ZERO: UInt = 0x0u

const val IO_REPARSE_TAG_RESERVED_ONE: UInt = 0x1u

const val IO_REPARSE_TAG_RESERVED_TWO: UInt = 0x2u

const val IO_REPARSE_TAG_RESERVED_RANGE: UInt = 0x2u

const val IO_REPARSE_TAG_RESERVED_INVALID: Int = -1073709056

const val IO_REPARSE_TAG_MOUNT_POINT: UInt = 0xa0000003u

const val IO_REPARSE_TAG_HSM: UInt = 0xc0000004u

const val IO_REPARSE_TAG_HSM2: UInt = 0x80000006u

const val IO_REPARSE_TAG_SIS: UInt = 0x80000007u

const val IO_REPARSE_TAG_WIM: UInt = 0x80000008u

const val IO_REPARSE_TAG_CSV: UInt = 0x80000009u

const val IO_REPARSE_TAG_DFS: UInt = 0x8000000au

const val IO_REPARSE_TAG_SYMLINK: UInt = 0xa000000cu

const val IO_REPARSE_TAG_DFSR: UInt = 0x80000012u

const val IO_REPARSE_TAG_DEDUP: UInt = 0x80000013u

const val IO_REPARSE_TAG_NFS: UInt = 0x80000014u

const val IO_REPARSE_TAG_FILE_PLACEHOLDER: UInt = 0x80000015u

const val IO_REPARSE_TAG_WOF: UInt = 0x80000017u

const val IO_REPARSE_TAG_WCI: UInt = 0x80000018u

const val IO_REPARSE_TAG_WCI_1: UInt = 0x90001018u

const val IO_REPARSE_TAG_GLOBAL_REPARSE: UInt = 0xa0000019u

const val IO_REPARSE_TAG_CLOUD: UInt = 0x9000001au

const val IO_REPARSE_TAG_CLOUD_1: UInt = 0x9000101au

const val IO_REPARSE_TAG_CLOUD_2: UInt = 0x9000201au

const val IO_REPARSE_TAG_CLOUD_3: UInt = 0x9000301au

const val IO_REPARSE_TAG_CLOUD_4: UInt = 0x9000401au

const val IO_REPARSE_TAG_CLOUD_5: UInt = 0x9000501au

const val IO_REPARSE_TAG_CLOUD_6: UInt = 0x9000601au

const val IO_REPARSE_TAG_CLOUD_7: UInt = 0x9000701au

const val IO_REPARSE_TAG_CLOUD_8: UInt = 0x9000801au

const val IO_REPARSE_TAG_CLOUD_9: UInt = 0x9000901au

const val IO_REPARSE_TAG_CLOUD_A: UInt = 0x9000a01au

const val IO_REPARSE_TAG_CLOUD_B: UInt = 0x9000b01au

const val IO_REPARSE_TAG_CLOUD_C: UInt = 0x9000c01au

const val IO_REPARSE_TAG_CLOUD_D: UInt = 0x9000d01au

const val IO_REPARSE_TAG_CLOUD_E: UInt = 0x9000e01au

const val IO_REPARSE_TAG_CLOUD_F: UInt = 0x9000f01au

const val IO_REPARSE_TAG_CLOUD_MASK: UInt = 0xf000u

const val IO_REPARSE_TAG_APPEXECLINK: UInt = 0x8000001bu

const val IO_REPARSE_TAG_PROJFS: UInt = 0x9000001cu

const val IO_REPARSE_TAG_STORAGE_SYNC: UInt = 0x8000001eu

const val IO_REPARSE_TAG_WCI_TOMBSTONE: UInt = 0xa000001fu

const val IO_REPARSE_TAG_UNHANDLED: UInt = 0x80000020u

const val IO_REPARSE_TAG_ONEDRIVE: UInt = 0x80000021u

const val IO_REPARSE_TAG_PROJFS_TOMBSTONE: UInt = 0xa0000022u

const val IO_REPARSE_TAG_AF_UNIX: UInt = 0x80000023u

const val IO_REPARSE_TAG_STORAGE_SYNC_FOLDER: Int = -1879048153

const val IO_REPARSE_TAG_WCI_LINK: UInt = 0xa0000027u

const val IO_REPARSE_TAG_WCI_LINK_1: UInt = 0xa0001027u

const val IO_REPARSE_TAG_DATALESS_CIM: UInt = 0xa0000028u

const val SCRUB_DATA_INPUT_FLAG_RESUME: UInt = 0x1u

const val SCRUB_DATA_INPUT_FLAG_SKIP_IN_SYNC: UInt = 0x2u

const val SCRUB_DATA_INPUT_FLAG_SKIP_NON_INTEGRITY_DATA: UInt = 0x4u

const val SCRUB_DATA_INPUT_FLAG_IGNORE_REDUNDANCY: UInt = 0x8u

const val SCRUB_DATA_INPUT_FLAG_SKIP_DATA: UInt = 0x10u

const val SCRUB_DATA_INPUT_FLAG_SCRUB_BY_OBJECT_ID: UInt = 0x20u

const val SCRUB_DATA_INPUT_FLAG_OPLOCK_NOT_ACQUIRED: UInt = 0x40u

const val SCRUB_DATA_OUTPUT_FLAG_INCOMPLETE: UInt = 0x1u

const val SCRUB_DATA_OUTPUT_FLAG_NON_USER_DATA_RANGE: UInt = 0x10000u

const val SCRUB_DATA_OUTPUT_FLAG_PARITY_EXTENT_DATA_RETURNED: UInt = 0x20000u

const val SCRUB_DATA_OUTPUT_FLAG_RESUME_CONTEXT_LENGTH_SPECIFIED: UInt = 0x40000u

const val SHUFFLE_FILE_FLAG_SKIP_INITIALIZING_NEW_CLUSTERS: UInt = 0x1u

const val IO_COMPLETION_MODIFY_STATE: UInt = 0x2u

const val SMB_CCF_APP_INSTANCE_EA_NAME: String = "ClusteredApplicationInstance"

const val NETWORK_APP_INSTANCE_CSV_FLAGS_VALID_ONLY_IF_CSV_COORDINATOR: UInt = 0x1u

val GUID_MAX_POWER_SAVINGS: CValue<GUID> get() = guidOf(0xa1841308u, 0x3541u, 0x4fabu, 0xbc81f71556f20b4auL)

val GUID_MIN_POWER_SAVINGS: CValue<GUID> get() = guidOf(0x8c5e7fdau, 0xe8bfu, 0x4a96u, 0x9a85a6e23a8c635cuL)

val GUID_TYPICAL_POWER_SAVINGS: CValue<GUID> get() = guidOf(0x381b4222u, 0xf694u, 0x41f0u, 0x9685ff5bb260df2euL)

val NO_SUBGROUP_GUID: CValue<GUID> get() = guidOf(0xfea3413eu, 0x7e05u, 0x4911u, 0x9a71700331f1c294uL)

val ALL_POWERSCHEMES_GUID: CValue<GUID> get() = guidOf(0x68a1e95eu, 0x13eau, 0x41e1u, 0x80110c496ca490b0uL)

val GUID_POWERSCHEME_PERSONALITY: CValue<GUID> get() = guidOf(0x245d8541u, 0x3943u, 0x4422u, 0xb02513a784f679b7uL)

val GUID_ACTIVE_POWERSCHEME: CValue<GUID> get() = guidOf(0x31f9f286u, 0x5084u, 0x42feu, 0xb7202b0264993763uL)

val GUID_POWER_MODE_BEST_EFFICIENCY: CValue<GUID> get() = guidOf(0x961cc777u, 0x2547u, 0x4f9du, 0x81747d86181b8a7auL)

val GUID_POWER_MODE_NONE: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val GUID_POWER_MODE_PERFORMANCE: CValue<GUID> get() = guidOf(0x3af9b8d9u, 0x7c97u, 0x431du, 0xad7834a8bfea439fuL)

val GUID_POWER_MODE_BEST_PERFORMANCE: CValue<GUID> get() = guidOf(0xded574b5u, 0x45a0u, 0x4f42u, 0x873746345c09c238uL)

val GUID_IDLE_RESILIENCY_SUBGROUP: CValue<GUID> get() = guidOf(0x2e601130u, 0x5351u, 0x4d9du, 0x8e04252966bad054uL)

val GUID_IDLE_RESILIENCY_PERIOD: CValue<GUID> get() = guidOf(0xc42b79aau, 0xaa3au, 0x484bu, 0xa98f2cf32aa90a28uL)

val GUID_DEEP_SLEEP_ENABLED: CValue<GUID> get() = guidOf(0xd502f7eeu, 0x1dc7u, 0x4efdu, 0xa55df04b6f5c0545uL)

val GUID_DEEP_SLEEP_PLATFORM_STATE: CValue<GUID> get() = guidOf(0xd23f2fb8u, 0x9536u, 0x4038u, 0x9c941ce02e5c2152uL)

val GUID_DISK_COALESCING_POWERDOWN_TIMEOUT: CValue<GUID> get() = guidOf(0xc36f0eb4u, 0x2988u, 0x4a70u, 0x8eee0884fc2c2433uL)

val GUID_EXECUTION_REQUIRED_REQUEST_TIMEOUT: CValue<GUID> get() = guidOf(0x3166bc41u, 0x7e98u, 0x4e03u, 0xb34eec0f5f2b218euL)

val GUID_VIDEO_SUBGROUP: CValue<GUID> get() = guidOf(0x7516b95fu, 0xf776u, 0x4464u, 0x8c5306167f40cc99uL)

val GUID_VIDEO_POWERDOWN_TIMEOUT: CValue<GUID> get() = guidOf(0x3c0bc021u, 0xc8a8u, 0x4e07u, 0xa9736b14cbcb2b7euL)

val GUID_VIDEO_ANNOYANCE_TIMEOUT: CValue<GUID> get() = guidOf(0x82dbcf2du, 0xcd67u, 0x40c5u, 0xbfdc9f1a5ccd4663uL)

val GUID_VIDEO_ADAPTIVE_PERCENT_INCREASE: CValue<GUID> get() = guidOf(0xeed904dfu, 0xb142u, 0x4183u, 0xb10b5a1197a37864uL)

val GUID_VIDEO_DIM_TIMEOUT: CValue<GUID> get() = guidOf(0x17aaa29bu, 0x8b43u, 0x4b94u, 0xaafe35f64daaf1eeuL)

val GUID_VIDEO_ADAPTIVE_POWERDOWN: CValue<GUID> get() = guidOf(0x90959d22u, 0xd6a1u, 0x49b9u, 0xaf93bce885ad335buL)

val GUID_MONITOR_POWER_ON: CValue<GUID> get() = guidOf(0x2731015u, 0x4510u, 0x4526u, 0x99e6e5a17ebd1aeauL)

val GUID_DEVICE_POWER_POLICY_VIDEO_BRIGHTNESS: CValue<GUID> get() = guidOf(0xaded5e82u, 0xb909u, 0x4619u, 0x9949f5d71dac0bcbuL)

val GUID_DEVICE_POWER_POLICY_VIDEO_DIM_BRIGHTNESS: CValue<GUID> get() = guidOf(0xf1fbfde2u, 0xa960u, 0x4165u, 0x9f8850667911ce96uL)

val GUID_VIDEO_CURRENT_MONITOR_BRIGHTNESS: CValue<GUID> get() = guidOf(0x8ffee2c6u, 0x2d01u, 0x46beu, 0xadb9398addc5b4ffuL)

val GUID_VIDEO_ADAPTIVE_DISPLAY_BRIGHTNESS: CValue<GUID> get() = guidOf(0xfbd9aa66u, 0x9553u, 0x4097u, 0xba44ed6e9d65eab8uL)

val GUID_CONSOLE_DISPLAY_STATE: CValue<GUID> get() = guidOf(0x6fe69556u, 0x704au, 0x47a0u, 0x8f24c28d936fda47uL)

val GUID_ALLOW_DISPLAY_REQUIRED: CValue<GUID> get() = guidOf(0xa9ceb8dau, 0xcd46u, 0x44fbu, 0xa98b02af69de4623uL)

val GUID_VIDEO_CONSOLE_LOCK_TIMEOUT: CValue<GUID> get() = guidOf(0x8ec4b3a5u, 0x6868u, 0x48c2u, 0xbe754f3044be88a7uL)

val GUID_ADVANCED_COLOR_QUALITY_BIAS: CValue<GUID> get() = guidOf(0x684c3e69u, 0xa4f7u, 0x4014u, 0x8754d45179a56167uL)

val GUID_ADAPTIVE_POWER_BEHAVIOR_SUBGROUP: CValue<GUID> get() = guidOf(0x8619b916u, 0xe004u, 0x4dd8u, 0x9b66dae86f806698uL)

val GUID_NON_ADAPTIVE_INPUT_TIMEOUT: CValue<GUID> get() = guidOf(0x5adbbfbcu, 0x74eu, 0x4da1u, 0xba38db8b36b2c8f3uL)

val GUID_ADAPTIVE_INPUT_CONTROLLER_STATE: CValue<GUID> get() = guidOf(0xe98fae9u, 0xf45au, 0x4de1u, 0xa7576031f197f6eauL)

val GUID_DISK_SUBGROUP: CValue<GUID> get() = guidOf(0x12ee47u, 0x9041u, 0x4b5du, 0x9b77535fba8b1442uL)

val GUID_DISK_MAX_POWER: CValue<GUID> get() = guidOf(0x51dea550u, 0xbb38u, 0x4bc4u, 0x991beacf37be5ec8uL)

val GUID_DISK_POWERDOWN_TIMEOUT: CValue<GUID> get() = guidOf(0x6738e2c4u, 0xe8a5u, 0x4a42u, 0xb16ae040e769756euL)

val GUID_DISK_IDLE_TIMEOUT: CValue<GUID> get() = guidOf(0x58e39ba8u, 0xb8e6u, 0x4ef6u, 0x90d089ae32b258d6uL)

val GUID_DISK_BURST_IGNORE_THRESHOLD: CValue<GUID> get() = guidOf(0x80e3c60eu, 0xbb94u, 0x4ad8u, 0xbbe00d3195efc663uL)

val GUID_DISK_ADAPTIVE_POWERDOWN: CValue<GUID> get() = guidOf(0x396a32e1u, 0x499au, 0x40b2u, 0x9124a96afe707667uL)

val GUID_DISK_NVME_NOPPME: CValue<GUID> get() = guidOf(0xfc7372b6u, 0xab2du, 0x43eeu, 0x879715e9841f2ccauL)

val GUID_SLEEP_SUBGROUP: CValue<GUID> get() = guidOf(0x238c9fa8u, 0xaadu, 0x41edu, 0x83f497be242c8f20uL)

val GUID_SLEEP_IDLE_THRESHOLD: CValue<GUID> get() = guidOf(0x81cd32e0u, 0x7833u, 0x44f3u, 0x87377081f38d1f70uL)

val GUID_STANDBY_TIMEOUT: CValue<GUID> get() = guidOf(0x29f6c1dbu, 0x86dau, 0x48c5u, 0x9fdbf2b67b1f44dauL)

val GUID_UNATTEND_SLEEP_TIMEOUT: CValue<GUID> get() = guidOf(0x7bc4a2f9u, 0xd8fcu, 0x4469u, 0xb07b33eb785aaca0uL)

val GUID_HIBERNATE_TIMEOUT: CValue<GUID> get() = guidOf(0x9d7815a6u, 0x7ee4u, 0x497eu, 0x8888515a05f02364uL)

val GUID_HIBERNATE_FASTS4_POLICY: CValue<GUID> get() = guidOf(0x94ac6d29u, 0x73ceu, 0x41a6u, 0x809f6363ba21b47euL)

val GUID_CRITICAL_POWER_TRANSITION: CValue<GUID> get() = guidOf(0xb7a27025u, 0xe569u, 0x46c2u, 0xa5042b96cad225a1uL)

val GUID_SYSTEM_AWAYMODE: CValue<GUID> get() = guidOf(0x98a7f580u, 0x1f7u, 0x48aau, 0x9c0f44352c29e5c0uL)

val GUID_ALLOW_AWAYMODE: CValue<GUID> get() = guidOf(0x25dfa149u, 0x5dd1u, 0x4736u, 0xb5abe8a37b5b8187uL)

val GUID_USER_PRESENCE_PREDICTION: CValue<GUID> get() = guidOf(0x82011705u, 0xfb95u, 0x4d46u, 0x8d354042b1d20defuL)

val GUID_STANDBY_BUDGET_GRACE_PERIOD: CValue<GUID> get() = guidOf(0x60c07fe1u, 0x556u, 0x45cfu, 0x9903d56e32210242uL)

val GUID_STANDBY_BUDGET_PERCENT: CValue<GUID> get() = guidOf(0x9fe527beu, 0x1b70u, 0x48dau, 0x930d7bcf17b44990uL)

val GUID_STANDBY_BUDGET_REFRESH_COUNT: CValue<GUID> get() = guidOf(0xaca8648eu, 0xc4b1u, 0x4baau, 0x8cce9390ad647f8cuL)

val GUID_STANDBY_BUDGET_REFRESH_INTERVAL: CValue<GUID> get() = guidOf(0x61f45dfeu, 0x1919u, 0x4180u, 0xbb468cc70e0b38f1uL)

val GUID_STANDBY_RESERVE_GRACE_PERIOD: CValue<GUID> get() = guidOf(0xc763ee92u, 0x71e8u, 0x4127u, 0x84ebf6ed043a3e3duL)

val GUID_STANDBY_RESERVE_TIME: CValue<GUID> get() = guidOf(0x468fe7e5u, 0x1158u, 0x46ecu, 0x88bc5b96c9e44fd0uL)

val GUID_STANDBY_RESET_PERCENT: CValue<GUID> get() = guidOf(0x49cb11a5u, 0x56e2u, 0x4afbu, 0x9d383df47872e21buL)

val GUID_HUPR_ADAPTIVE_AWAY_DISPLAY_TIMEOUT: CValue<GUID> get() = guidOf(0xa7d6ab6u, 0xac83u, 0x4ad1u, 0x8282eca5b58308f3uL)

val GUID_HUPR_ADAPTIVE_INATTENTIVE_DIM_TIMEOUT: CValue<GUID> get() = guidOf(0xcf8c6097u, 0x12b8u, 0x4279u, 0xbbdd44601ee5209duL)

val GUID_HUPR_ADAPTIVE_INATTENTIVE_DISPLAY_TIMEOUT: CValue<GUID> get() = guidOf(0xee16691eu, 0x6ab3u, 0x4619u, 0xbb481c77c9357e5auL)

val GUID_HUPR_ADAPTIVE_AWAY_DIM_TIMEOUT: CValue<GUID> get() = guidOf(0xa79c8e0eu, 0xf271u, 0x482du, 0x8f8a5db9a18312deuL)

val GUID_ALLOW_STANDBY_STATES: CValue<GUID> get() = guidOf(0xabfc2519u, 0x3608u, 0x4c2au, 0x94ea171b0ed546abuL)

val GUID_ALLOW_RTC_WAKE: CValue<GUID> get() = guidOf(0xbd3b718au, 0x680u, 0x4d9du, 0x8ab2e1d2b4ac806duL)

val GUID_LEGACY_RTC_MITIGATION: CValue<GUID> get() = guidOf(0x1a34bdc3u, 0x7e6bu, 0x442eu, 0xa9d064b6ef378e84uL)

val GUID_ALLOW_SYSTEM_REQUIRED: CValue<GUID> get() = guidOf(0xa4b195f5u, 0x8225u, 0x47d8u, 0x80129d41369786e2uL)

val GUID_POWER_SAVING_STATUS: CValue<GUID> get() = guidOf(0xe00958c0u, 0xc213u, 0x4aceu, 0xac77fecced2eeea5uL)

val GUID_ENERGY_SAVER_STATUS: CValue<GUID> get() = guidOf(0x550e8400u, 0xe29bu, 0x41d4u, 0xa716446655440000uL)

val GUID_ENERGY_SAVER_SUBGROUP: CValue<GUID> get() = guidOf(0xde830923u, 0xa562u, 0x41afu, 0xa086e3a2c6bad2dauL)

val GUID_ENERGY_SAVER_BATTERY_THRESHOLD: CValue<GUID> get() = guidOf(0xe69653cau, 0xcf7fu, 0x4f05u, 0xaa73cb833fa90ad4uL)

val GUID_ENERGY_SAVER_BRIGHTNESS: CValue<GUID> get() = guidOf(0x13d09884u, 0xf74eu, 0x474au, 0xa852b6bde8ad03a8uL)

val GUID_ENERGY_SAVER_POLICY: CValue<GUID> get() = guidOf(0x5c5bb349u, 0xad29u, 0x4ee2u, 0x9d0b2b25270f7a81uL)

val GUID_SYSTEM_BUTTON_SUBGROUP: CValue<GUID> get() = guidOf(0x4f971e89u, 0xeebdu, 0x4455u, 0xa8de9e59040e7347uL)

const val POWERBUTTON_ACTION_INDEX_NOTHING: UInt = 0x0u

const val POWERBUTTON_ACTION_INDEX_SLEEP: UInt = 0x1u

const val POWERBUTTON_ACTION_INDEX_HIBERNATE: UInt = 0x2u

const val POWERBUTTON_ACTION_INDEX_SHUTDOWN: UInt = 0x3u

const val POWERBUTTON_ACTION_INDEX_TURN_OFF_THE_DISPLAY: UInt = 0x4u

const val POWERBUTTON_ACTION_VALUE_NOTHING: UInt = 0x0u

const val POWERBUTTON_ACTION_VALUE_SLEEP: UInt = 0x2u

const val POWERBUTTON_ACTION_VALUE_HIBERNATE: UInt = 0x3u

const val POWERBUTTON_ACTION_VALUE_SHUTDOWN: UInt = 0x6u

const val POWERBUTTON_ACTION_VALUE_TURN_OFF_THE_DISPLAY: UInt = 0x8u

val GUID_POWERBUTTON_ACTION: CValue<GUID> get() = guidOf(0x7648efa3u, 0xdd9cu, 0x4e3eu, 0xb56650f929386280uL)

val GUID_SLEEPBUTTON_ACTION: CValue<GUID> get() = guidOf(0x96996bc0u, 0xad50u, 0x47ecu, 0x923b6f41874dd9ebuL)

val GUID_USERINTERFACEBUTTON_ACTION: CValue<GUID> get() = guidOf(0xa7066653u, 0x8d6cu, 0x40a8u, 0x910ea1f54b84c7e5uL)

val GUID_LIDCLOSE_ACTION: CValue<GUID> get() = guidOf(0x5ca83367u, 0x6e45u, 0x459fu, 0xa27b476b1d01c936uL)

val GUID_LIDOPEN_POWERSTATE: CValue<GUID> get() = guidOf(0x99ff10e7u, 0x23b1u, 0x4c07u, 0xa9d15c3206d741b4uL)

val GUID_BATTERY_SUBGROUP: CValue<GUID> get() = guidOf(0xe73a048du, 0xbf27u, 0x4f12u, 0x97318b2076e8891fuL)

val GUID_BATTERY_DISCHARGE_ACTION_0: CValue<GUID> get() = guidOf(0x637ea02fu, 0xbbcbu, 0x4015u, 0x8e2ca1c7b9c0b546uL)

val GUID_BATTERY_DISCHARGE_LEVEL_0: CValue<GUID> get() = guidOf(0x9a66d8d7u, 0x4ff7u, 0x4ef9u, 0xb5a25a326ca2a469uL)

val GUID_BATTERY_DISCHARGE_FLAGS_0: CValue<GUID> get() = guidOf(0x5dbb7c9fu, 0x38e9u, 0x40d2u, 0x97494f8a0e9f640fuL)

val GUID_BATTERY_DISCHARGE_ACTION_1: CValue<GUID> get() = guidOf(0xd8742dcbu, 0x3e6au, 0x4b3cu, 0xb3fe374623cdcf06uL)

val GUID_BATTERY_DISCHARGE_LEVEL_1: CValue<GUID> get() = guidOf(0x8183ba9au, 0xe910u, 0x48dau, 0x876914ae6dc1170auL)

val GUID_BATTERY_DISCHARGE_FLAGS_1: CValue<GUID> get() = guidOf(0xbcded951u, 0x187bu, 0x4d05u, 0xbcccf7e51960c258uL)

val GUID_BATTERY_DISCHARGE_ACTION_2: CValue<GUID> get() = guidOf(0x421cba38u, 0x1a8eu, 0x4881u, 0xac89e33a8b04ece4uL)

val GUID_BATTERY_DISCHARGE_LEVEL_2: CValue<GUID> get() = guidOf(0x7a07ca2u, 0xadafu, 0x40d7u, 0xb077533aaded1bfauL)

val GUID_BATTERY_DISCHARGE_FLAGS_2: CValue<GUID> get() = guidOf(0x7fd2f0c4u, 0xfeb7u, 0x4da3u, 0x8117e3fbedc46582uL)

val GUID_BATTERY_DISCHARGE_ACTION_3: CValue<GUID> get() = guidOf(0x80472613u, 0x9780u, 0x455eu, 0xb30872d3003cf2f8uL)

val GUID_BATTERY_DISCHARGE_LEVEL_3: CValue<GUID> get() = guidOf(0x58afd5a6u, 0xc2ddu, 0x47d2u, 0x9fbfef70cc5c5965uL)

val GUID_BATTERY_DISCHARGE_FLAGS_3: CValue<GUID> get() = guidOf(0x73613ccfu, 0xdbfau, 0x4279u, 0x83564935f6bf62f3uL)

val GUID_PROCESSOR_SETTINGS_SUBGROUP: CValue<GUID> get() = guidOf(0x54533251u, 0x82beu, 0x4824u, 0x96c147b60b740d00uL)

val GUID_PROCESSOR_THROTTLE_POLICY: CValue<GUID> get() = guidOf(0x57027304u, 0x4af6u, 0x4104u, 0x9260e3d95248fc36uL)

const val PERFSTATE_POLICY_CHANGE_IDEAL: UInt = 0x0u

const val PERFSTATE_POLICY_CHANGE_SINGLE: UInt = 0x1u

const val PERFSTATE_POLICY_CHANGE_ROCKET: UInt = 0x2u

const val PERFSTATE_POLICY_CHANGE_IDEAL_AGGRESSIVE: UInt = 0x3u

const val PERFSTATE_POLICY_CHANGE_DECREASE_MAX: UInt = 0x2u

const val PERFSTATE_POLICY_CHANGE_INCREASE_MAX: UInt = 0x3u

val GUID_PROCESSOR_THROTTLE_MAXIMUM: CValue<GUID> get() = guidOf(0xbc5038f7u, 0x23e0u, 0x4960u, 0x96da33abaf5935ecuL)

val GUID_PROCESSOR_THROTTLE_MAXIMUM_1: CValue<GUID> get() = guidOf(0xbc5038f7u, 0x23e0u, 0x4960u, 0x96da33abaf5935eduL)

val GUID_PROCESSOR_THROTTLE_MAXIMUM_2: CValue<GUID> get() = guidOf(0xbc5038f7u, 0x23e0u, 0x4960u, 0x96da33abaf5935eeuL)

val GUID_PROCESSOR_THROTTLE_MINIMUM: CValue<GUID> get() = guidOf(0x893dee8eu, 0x2befu, 0x41e0u, 0x89c6b55d0929964cuL)

val GUID_PROCESSOR_THROTTLE_MINIMUM_1: CValue<GUID> get() = guidOf(0x893dee8eu, 0x2befu, 0x41e0u, 0x89c6b55d0929964duL)

val GUID_PROCESSOR_THROTTLE_MINIMUM_2: CValue<GUID> get() = guidOf(0x893dee8eu, 0x2befu, 0x41e0u, 0x89c6b55d0929964euL)

val GUID_PROCESSOR_FREQUENCY_LIMIT: CValue<GUID> get() = guidOf(0x75b0ae3fu, 0xbce0u, 0x45a7u, 0x8c89c9611c25e100uL)

val GUID_PROCESSOR_FREQUENCY_LIMIT_1: CValue<GUID> get() = guidOf(0x75b0ae3fu, 0xbce0u, 0x45a7u, 0x8c89c9611c25e101uL)

val GUID_PROCESSOR_FREQUENCY_LIMIT_2: CValue<GUID> get() = guidOf(0x75b0ae3fu, 0xbce0u, 0x45a7u, 0x8c89c9611c25e102uL)

val GUID_PROCESSOR_FREQUENCY_MINIMUM: CValue<GUID> get() = guidOf(0x2ac92ceau, 0x5efau, 0x4a1bu, 0xbed51a2bd9aa0b94uL)

val GUID_PROCESSOR_FREQUENCY_MINIMUM_1: CValue<GUID> get() = guidOf(0x2ac92ceau, 0x5efau, 0x4a1bu, 0xbed51a2bd9aa0b95uL)

val GUID_PROCESSOR_FREQUENCY_MINIMUM_2: CValue<GUID> get() = guidOf(0x2ac92ceau, 0x5efau, 0x4a1bu, 0xbed51a2bd9aa0b96uL)

val GUID_PROCESSOR_ALLOW_THROTTLING: CValue<GUID> get() = guidOf(0x3b04d4fdu, 0x1cc7u, 0x4f23u, 0xab1cd1337819c4bbuL)

const val PROCESSOR_THROTTLE_DISABLED: UInt = 0x0u

const val PROCESSOR_THROTTLE_ENABLED: UInt = 0x1u

const val PROCESSOR_THROTTLE_AUTOMATIC: UInt = 0x2u

val GUID_PROCESSOR_IDLESTATE_POLICY: CValue<GUID> get() = guidOf(0x68f262a7u, 0xf621u, 0x4069u, 0xb9a54874169be23cuL)

val GUID_PROCESSOR_PERFSTATE_POLICY: CValue<GUID> get() = guidOf(0xbbdc3814u, 0x18e9u, 0x4463u, 0x8a55d197327c45c0uL)

val GUID_PROCESSOR_PERF_INCREASE_THRESHOLD: CValue<GUID> get() = guidOf(0x6cadf0eu, 0x64edu, 0x448au, 0x8927ce7bf90eb35duL)

val GUID_PROCESSOR_PERF_INCREASE_THRESHOLD_1: CValue<GUID> get() = guidOf(0x6cadf0eu, 0x64edu, 0x448au, 0x8927ce7bf90eb35euL)

val GUID_PROCESSOR_PERF_DECREASE_THRESHOLD: CValue<GUID> get() = guidOf(0x12a0ab44u, 0xfe28u, 0x4fa9u, 0xb3bd4b64f44960a6uL)

val GUID_PROCESSOR_PERF_DECREASE_THRESHOLD_1: CValue<GUID> get() = guidOf(0x12a0ab44u, 0xfe28u, 0x4fa9u, 0xb3bd4b64f44960a7uL)

val GUID_PROCESSOR_PERF_INCREASE_POLICY: CValue<GUID> get() = guidOf(0x465e1f50u, 0xb610u, 0x473au, 0xab5800d1077dc418uL)

val GUID_PROCESSOR_PERF_INCREASE_POLICY_1: CValue<GUID> get() = guidOf(0x465e1f50u, 0xb610u, 0x473au, 0xab5800d1077dc419uL)

val GUID_PROCESSOR_PERF_DECREASE_POLICY: CValue<GUID> get() = guidOf(0x40fbefc7u, 0x2e9du, 0x4d25u, 0xa1850cfd8574bac6uL)

val GUID_PROCESSOR_PERF_DECREASE_POLICY_1: CValue<GUID> get() = guidOf(0x40fbefc7u, 0x2e9du, 0x4d25u, 0xa1850cfd8574bac7uL)

val GUID_PROCESSOR_PERF_INCREASE_TIME: CValue<GUID> get() = guidOf(0x984cf492u, 0x3bedu, 0x4488u, 0xa8f94286c97bf5aauL)

val GUID_PROCESSOR_PERF_INCREASE_TIME_1: CValue<GUID> get() = guidOf(0x984cf492u, 0x3bedu, 0x4488u, 0xa8f94286c97bf5abuL)

val GUID_PROCESSOR_PERF_DECREASE_TIME: CValue<GUID> get() = guidOf(0xd8edeb9bu, 0x95cfu, 0x4f95u, 0xa73cb061973693c8uL)

val GUID_PROCESSOR_PERF_DECREASE_TIME_1: CValue<GUID> get() = guidOf(0xd8edeb9bu, 0x95cfu, 0x4f95u, 0xa73cb061973693c9uL)

val GUID_PROCESSOR_PERF_TIME_CHECK: CValue<GUID> get() = guidOf(0x4d2b0152u, 0x7d5cu, 0x498bu, 0x88e234345392a2c5uL)

val GUID_PROCESSOR_PERF_BOOST_POLICY: CValue<GUID> get() = guidOf(0x45bcc044u, 0xd885u, 0x43e2u, 0x8605ee0ec6e96b59uL)

const val PROCESSOR_PERF_BOOST_POLICY_DISABLED: UInt = 0x0u

const val PROCESSOR_PERF_BOOST_POLICY_MAX: UInt = 0x64u

val GUID_PROCESSOR_PERF_BOOST_MODE: CValue<GUID> get() = guidOf(0xbe337238u, 0xd82u, 0x4146u, 0xa9604f3749d470c7uL)

const val PROCESSOR_PERF_BOOST_MODE_DISABLED: UInt = 0x0u

const val PROCESSOR_PERF_BOOST_MODE_ENABLED: UInt = 0x1u

const val PROCESSOR_PERF_BOOST_MODE_AGGRESSIVE: UInt = 0x2u

const val PROCESSOR_PERF_BOOST_MODE_EFFICIENT_ENABLED: UInt = 0x3u

const val PROCESSOR_PERF_BOOST_MODE_EFFICIENT_AGGRESSIVE: UInt = 0x4u

const val PROCESSOR_PERF_BOOST_MODE_AGGRESSIVE_AT_GUARANTEED: UInt = 0x5u

const val PROCESSOR_PERF_BOOST_MODE_EFFICIENT_AGGRESSIVE_AT_GUARANTEED: UInt = 0x6u

const val PROCESSOR_PERF_BOOST_MODE_MAX: UInt = 0x6u

val GUID_PROCESSOR_PERF_AUTONOMOUS_MODE: CValue<GUID> get() = guidOf(0x8baa4a8au, 0x14c6u, 0x4451u, 0x8e8b14bdbd197537uL)

const val PROCESSOR_PERF_AUTONOMOUS_MODE_DISABLED: UInt = 0x0u

const val PROCESSOR_PERF_AUTONOMOUS_MODE_ENABLED: UInt = 0x1u

val GUID_PROCESSOR_PERF_ENERGY_PERFORMANCE_PREFERENCE: CValue<GUID> get() = guidOf(0x36687f9eu, 0xe3a5u, 0x4dbfu, 0xb1dc15eb381c6863uL)

val GUID_PROCESSOR_PERF_ENERGY_PERFORMANCE_PREFERENCE_1: CValue<GUID> get() = guidOf(0x36687f9eu, 0xe3a5u, 0x4dbfu, 0xb1dc15eb381c6864uL)

val GUID_PROCESSOR_PERF_ENERGY_PERFORMANCE_PREFERENCE_2: CValue<GUID> get() = guidOf(0x36687f9eu, 0xe3a5u, 0x4dbfu, 0xb1dc15eb381c6865uL)

const val PROCESSOR_PERF_PERFORMANCE_PREFERENCE: UInt = 0xffu

const val PROCESSOR_PERF_ENERGY_PREFERENCE: UInt = 0x0u

val GUID_PROCESSOR_PERF_AUTONOMOUS_ACTIVITY_WINDOW: CValue<GUID> get() = guidOf(0xcfeda3d0u, 0x7697u, 0x4566u, 0xa922a9086cd49dfauL)

const val PROCESSOR_PERF_MINIMUM_ACTIVITY_WINDOW: UInt = 0x0u

const val PROCESSOR_PERF_MAXIMUM_ACTIVITY_WINDOW: UInt = 0x4bb2a980u

val GUID_PROCESSOR_DUTY_CYCLING: CValue<GUID> get() = guidOf(0x4e4450b3u, 0x6179u, 0x4e91u, 0xb8f15bb9938f81a1uL)

const val PROCESSOR_DUTY_CYCLING_DISABLED: UInt = 0x0u

const val PROCESSOR_DUTY_CYCLING_ENABLED: UInt = 0x1u

val GUID_PROCESSOR_IDLE_ALLOW_SCALING: CValue<GUID> get() = guidOf(0x6c2993b0u, 0x8f48u, 0x481fu, 0xbcc600dd2742aa06uL)

val GUID_PROCESSOR_IDLE_DISABLE: CValue<GUID> get() = guidOf(0x5d76a2cau, 0xe8c0u, 0x402fu, 0xa1332158492d58aduL)

val GUID_PROCESSOR_IDLE_STATE_MAXIMUM: CValue<GUID> get() = guidOf(0x9943e905u, 0x9a30u, 0x4ec1u, 0x9b9944dd3b76f7a2uL)

val GUID_PROCESSOR_IDLE_TIME_CHECK: CValue<GUID> get() = guidOf(0xc4581c31u, 0x89abu, 0x4597u, 0x8e2b9c9cab440e6buL)

val GUID_PROCESSOR_IDLE_DEMOTE_THRESHOLD: CValue<GUID> get() = guidOf(0x4b92d758u, 0x5a24u, 0x4851u, 0xa470815d78aee119uL)

val GUID_PROCESSOR_IDLE_PROMOTE_THRESHOLD: CValue<GUID> get() = guidOf(0x7b224883u, 0xb3ccu, 0x4d79u, 0x819f8374152cbe7cuL)

val GUID_PROCESSOR_CORE_PARKING_INCREASE_THRESHOLD: CValue<GUID> get() = guidOf(0xdf142941u, 0x20f3u, 0x4edfu, 0x9a4a9c83d3d717d1uL)

val GUID_PROCESSOR_CORE_PARKING_DECREASE_THRESHOLD: CValue<GUID> get() = guidOf(0x68dd2f27u, 0xa4ceu, 0x4e11u, 0x84873794e4135dfauL)

val GUID_PROCESSOR_CORE_PARKING_INCREASE_POLICY: CValue<GUID> get() = guidOf(0xc7be0679u, 0x2817u, 0x4d69u, 0x9d02519a537ed0c6uL)

const val CORE_PARKING_POLICY_CHANGE_IDEAL: UInt = 0x0u

const val CORE_PARKING_POLICY_CHANGE_SINGLE: UInt = 0x1u

const val CORE_PARKING_POLICY_CHANGE_ROCKET: UInt = 0x2u

const val CORE_PARKING_POLICY_CHANGE_MULTISTEP: UInt = 0x3u

const val CORE_PARKING_POLICY_CHANGE_MAX: UInt = 0x3u

val GUID_PROCESSOR_CORE_PARKING_DECREASE_POLICY: CValue<GUID> get() = guidOf(0x71021b41u, 0xc749u, 0x4d21u, 0xbe74a00f335d582buL)

val GUID_PROCESSOR_CORE_PARKING_MAX_CORES: CValue<GUID> get() = guidOf(0xea062031u, 0xe34u, 0x4ff1u, 0x9b6deb1059334028uL)

val GUID_PROCESSOR_CORE_PARKING_MAX_CORES_1: CValue<GUID> get() = guidOf(0xea062031u, 0xe34u, 0x4ff1u, 0x9b6deb1059334029uL)

val GUID_PROCESSOR_CORE_PARKING_MIN_CORES: CValue<GUID> get() = guidOf(0xcc5b647u, 0xc1dfu, 0x4637u, 0x891adec35c318583uL)

val GUID_PROCESSOR_CORE_PARKING_MIN_CORES_1: CValue<GUID> get() = guidOf(0xcc5b647u, 0xc1dfu, 0x4637u, 0x891adec35c318584uL)

val GUID_PROCESSOR_CORE_PARKING_INCREASE_TIME: CValue<GUID> get() = guidOf(0x2ddd5a84u, 0x5a71u, 0x437eu, 0x912adb0b8c788732uL)

val GUID_PROCESSOR_CORE_PARKING_DECREASE_TIME: CValue<GUID> get() = guidOf(0xdfd10d17u, 0xd5ebu, 0x45ddu, 0x877a9a34ddd15c82uL)

val GUID_PROCESSOR_CORE_PARKING_AFFINITY_HISTORY_DECREASE_FACTOR: CValue<GUID> get() = guidOf(0x8f7b45e3u, 0xc393u, 0x480au, 0x878cf67ac3d07082uL)

val GUID_PROCESSOR_CORE_PARKING_AFFINITY_HISTORY_THRESHOLD: CValue<GUID> get() = guidOf(0x5b33697bu, 0xe89du, 0x4d38u, 0xaa469e7dfb7cd2f9uL)

val GUID_PROCESSOR_CORE_PARKING_AFFINITY_WEIGHTING: CValue<GUID> get() = guidOf(0xe70867f1u, 0xfa2fu, 0x4f4eu, 0xaea14d8a0ba23b20uL)

val GUID_PROCESSOR_CORE_PARKING_OVER_UTILIZATION_HISTORY_DECREASE_FACTOR: CValue<GUID> get() = guidOf(0x1299023cu, 0xbc28u, 0x4f0au, 0x81ecd3295a8d815duL)

val GUID_PROCESSOR_CORE_PARKING_OVER_UTILIZATION_HISTORY_THRESHOLD: CValue<GUID> get() = guidOf(0x9ac18e92u, 0xaa3cu, 0x4e27u, 0xb30701ae37307129uL)

val GUID_PROCESSOR_CORE_PARKING_OVER_UTILIZATION_WEIGHTING: CValue<GUID> get() = guidOf(0x8809c2d8u, 0xb155u, 0x42d4u, 0xbcda0d345651b1dbuL)

val GUID_PROCESSOR_CORE_PARKING_OVER_UTILIZATION_THRESHOLD: CValue<GUID> get() = guidOf(0x943c8cb6u, 0x6f93u, 0x4227u, 0xad87e9a3feec08d1uL)

val GUID_PROCESSOR_PACKAGE_C6_POLICY: CValue<GUID> get() = guidOf(0xfc1b015cu, 0xeb75u, 0x496au, 0xab47028b0459c8f8uL)

val GUID_PROCESSOR_PARKING_CORE_OVERRIDE: CValue<GUID> get() = guidOf(0xa55612aau, 0xf624u, 0x42c6u, 0xa4437397d064c04fuL)

val GUID_PROCESSOR_PARKING_PERF_STATE: CValue<GUID> get() = guidOf(0x447235c7u, 0x6a8du, 0x4cc0u, 0x8e249eaf70b96e2buL)

val GUID_PROCESSOR_PARKING_PERF_STATE_1: CValue<GUID> get() = guidOf(0x447235c7u, 0x6a8du, 0x4cc0u, 0x8e249eaf70b96e2cuL)

val GUID_PROCESSOR_PARKING_CONCURRENCY_THRESHOLD: CValue<GUID> get() = guidOf(0x2430ab6fu, 0xa520u, 0x44a2u, 0x9601f7f23b5134b1uL)

val GUID_PROCESSOR_PARKING_HEADROOM_THRESHOLD: CValue<GUID> get() = guidOf(0xf735a673u, 0x2066u, 0x4f80u, 0xa0c5ddee0cf1bf5duL)

val GUID_PROCESSOR_PARKING_DISTRIBUTION_THRESHOLD: CValue<GUID> get() = guidOf(0x4bdaf4e9u, 0xd103u, 0x46d7u, 0xa5f06280121616efuL)

val GUID_PROCESSOR_SOFT_PARKING_LATENCY: CValue<GUID> get() = guidOf(0x97cfac41u, 0x2217u, 0x47ebu, 0x992d618b1977c907uL)

val GUID_PROCESSOR_PERF_HISTORY: CValue<GUID> get() = guidOf(0x7d24baa7u, 0xb84u, 0x480fu, 0x840c1b0743c00f5fuL)

val GUID_PROCESSOR_PERF_HISTORY_1: CValue<GUID> get() = guidOf(0x7d24baa7u, 0xb84u, 0x480fu, 0x840c1b0743c00f60uL)

val GUID_PROCESSOR_PERF_INCREASE_HISTORY: CValue<GUID> get() = guidOf(0x99b3ef01u, 0x752fu, 0x46a1u, 0x80fb7730011f2354uL)

val GUID_PROCESSOR_PERF_DECREASE_HISTORY: CValue<GUID> get() = guidOf(0x300f6f8u, 0xabd6u, 0x45a9u, 0xb74f4908691a40b5uL)

val GUID_PROCESSOR_PERF_CORE_PARKING_HISTORY: CValue<GUID> get() = guidOf(0x77d7f282u, 0x8f1au, 0x42cdu, 0x853745450a839be8uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT: CValue<GUID> get() = guidOf(0x822df31u, 0x9c83u, 0x441cu, 0xa0790de4cf009c7buL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_PERF: CValue<GUID> get() = guidOf(0x619b7505u, 0x3bu, 0x4e82u, 0xb7a64dd29c300971uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_PERF_1: CValue<GUID> get() = guidOf(0x619b7505u, 0x3bu, 0x4e82u, 0xb7a64dd29c300972uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_PERF_2: CValue<GUID> get() = guidOf(0x619b7505u, 0x3bu, 0x4e82u, 0xb7a64dd29c300973uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_FREQ: CValue<GUID> get() = guidOf(0x81202931u, 0xacbbu, 0x405cu, 0xa7ee3e2ba4866f6fuL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_FREQ_1: CValue<GUID> get() = guidOf(0x81202931u, 0xacbbu, 0x405cu, 0xa7ee3e2ba4866f70uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_FREQ_2: CValue<GUID> get() = guidOf(0x81202931u, 0xacbbu, 0x405cu, 0xa7ee3e2ba4866f71uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_EPP: CValue<GUID> get() = guidOf(0x4b70f900u, 0xcdd9u, 0x4e66u, 0xaa26ae8417f98173uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_EPP_1: CValue<GUID> get() = guidOf(0x4b70f900u, 0xcdd9u, 0x4e66u, 0xaa26ae8417f98174uL)

val GUID_PROCESSOR_PERF_LATENCY_HINT_EPP_2: CValue<GUID> get() = guidOf(0x4b70f900u, 0xcdd9u, 0x4e66u, 0xaa26ae8417f98175uL)

val GUID_PROCESSOR_LATENCY_HINT_MIN_UNPARK: CValue<GUID> get() = guidOf(0x616cdaa5u, 0x695eu, 0x4545u, 0x97ad97dc2d1bdd88uL)

val GUID_PROCESSOR_LATENCY_HINT_MIN_UNPARK_1: CValue<GUID> get() = guidOf(0x616cdaa5u, 0x695eu, 0x4545u, 0x97ad97dc2d1bdd89uL)

val GUID_PROCESSOR_MODULE_PARKING_POLICY: CValue<GUID> get() = guidOf(0xb0deaf6bu, 0x59c0u, 0x4523u, 0x8a45ca7f40244114uL)

val GUID_PROCESSOR_COMPLEX_PARKING_POLICY: CValue<GUID> get() = guidOf(0xb669a5e9u, 0x7b1du, 0x4132u, 0xbaaa49190abcfeb6uL)

const val PARKING_TOPOLOGY_POLICY_DISABLED: UInt = 0x0u

const val PARKING_TOPOLOGY_POLICY_ROUNDROBIN: UInt = 0x1u

const val PARKING_TOPOLOGY_POLICY_SEQUENTIAL: UInt = 0x2u

const val PARKING_TOPOLOGY_POLICY_ROUNDROBIN_P_ROUNDROBIN_E: UInt = 0x3u

const val PARKING_TOPOLOGY_POLICY_SEQUENTIAL_P_SEQUENTIAL_E: UInt = 0x4u

const val PARKING_TOPOLOGY_POLICY_ROUNDROBIN_P_SEQUENTIAL_E: UInt = 0x5u

const val PARKING_TOPOLOGY_POLICY_SEQUENTIAL_P_ROUNDROBIN_E: UInt = 0x6u

val GUID_PROCESSOR_SMT_UNPARKING_POLICY: CValue<GUID> get() = guidOf(0xb28a6829u, 0xc5f7u, 0x444eu, 0x8f6110e24e85c532uL)

const val SMT_UNPARKING_POLICY_CORE: UInt = 0x0u

const val SMT_UNPARKING_POLICY_CORE_PER_THREAD: UInt = 0x1u

const val SMT_UNPARKING_POLICY_LP_ROUNDROBIN: UInt = 0x2u

const val SMT_UNPARKING_POLICY_LP_SEQUENTIAL: UInt = 0x3u

val GUID_PROCESSOR_RESTRICTION_COUNT: CValue<GUID> get() = guidOf(0x1a98ad09u, 0xaf22u, 0x42cau, 0x8e61f0a5802c270auL)

val GUID_PROCESSOR_DISTRIBUTE_UTILITY: CValue<GUID> get() = guidOf(0xe0007330u, 0xf589u, 0x42edu, 0xa4015ddb10e785d3uL)

val GUID_PROCESSOR_RESOURCE_PRIORITY: CValue<GUID> get() = guidOf(0x603fe9ceu, 0x8d01u, 0x4b48u, 0xa9681d706c28fd5cuL)

val GUID_PROCESSOR_RESOURCE_PRIORITY_1: CValue<GUID> get() = guidOf(0x603fe9ceu, 0x8d01u, 0x4b48u, 0xa9681d706c28fd5duL)

val GUID_PROCESSOR_RESOURCE_PRIORITY_2: CValue<GUID> get() = guidOf(0x603fe9ceu, 0x8d01u, 0x4b48u, 0xa9681d706c28fd5euL)

val GUID_PROCESSOR_HETEROGENEOUS_POLICY: CValue<GUID> get() = guidOf(0x7f2f5cfau, 0xf10cu, 0x4823u, 0xb5e1e93ae85f46b5uL)

val GUID_PROCESSOR_HETERO_DECREASE_TIME: CValue<GUID> get() = guidOf(0x7f2492b6u, 0x60b1u, 0x45e5u, 0xae55773f8cd5caecuL)

val GUID_PROCESSOR_HETERO_INCREASE_TIME: CValue<GUID> get() = guidOf(0x4009efa7u, 0xe72du, 0x4cbau, 0x9edf91084ea8cbc3uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_DECREASE_TIME: CValue<GUID> get() = guidOf(0x6ff13aebu, 0x7897u, 0x4356u, 0x9999dd9930af065fuL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_INCREASE_TIME: CValue<GUID> get() = guidOf(0x64fcee6bu, 0x5b1fu, 0x45a4u, 0xa76a19b2c36ee290uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_EFFICIENCY_THRESHOLD: CValue<GUID> get() = guidOf(0x69439b22u, 0x221bu, 0x4830u, 0xbd34f7bcece24583uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_HYBRID_THRESHOLD: CValue<GUID> get() = guidOf(0x6788488bu, 0x1b90u, 0x4d11u, 0x8fa7973e470dff47uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_POLICY: CValue<GUID> get() = guidOf(0x60fbe21bu, 0xefd9u, 0x49f2u, 0xb0668674d8e9f423uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_EFFICIENCY_IMP_UTIL_THRESHOLD: CValue<GUID> get() = guidOf(0x6ece9e1fu, 0xb6ddu, 0x42bfu, 0xb1b75a512b10c092uL)

val GUID_PROCESSOR_HETERO_CONTAINMENT_HYBRID_IMP_UTIL_THRESHOLD: CValue<GUID> get() = guidOf(0x12fd031fu, 0x53d2u, 0x4bf4u, 0xac6dc699fc9538c7uL)

val GUID_PROCESSOR_WPS_MIN_EFFICIENCY_THRESHOLD: CValue<GUID> get() = guidOf(0x5ba7419au, 0x295cu, 0x4b02u, 0x841b66799388d6dauL)

val GUID_PROCESSOR_HETERO_DECREASE_THRESHOLD: CValue<GUID> get() = guidOf(0xf8861c27u, 0x95e7u, 0x475cu, 0x865b13c0cb3f9d6buL)

val GUID_PROCESSOR_HETERO_DECREASE_THRESHOLD_1: CValue<GUID> get() = guidOf(0xf8861c27u, 0x95e7u, 0x475cu, 0x865b13c0cb3f9d6cuL)

val GUID_PROCESSOR_HETERO_INCREASE_THRESHOLD: CValue<GUID> get() = guidOf(0xb000397du, 0x9b0bu, 0x483du, 0x98c9692a6060cfbfuL)

val GUID_PROCESSOR_HETERO_INCREASE_THRESHOLD_1: CValue<GUID> get() = guidOf(0xb000397du, 0x9b0bu, 0x483du, 0x98c9692a6060cfc0uL)

val GUID_PROCESSOR_CLASS0_FLOOR_PERF: CValue<GUID> get() = guidOf(0xfddc842bu, 0x8364u, 0x4edcu, 0x94cfc17f60de1c80uL)

val GUID_PROCESSOR_CLASS1_INITIAL_PERF: CValue<GUID> get() = guidOf(0x1facfc65u, 0xa930u, 0x4bc5u, 0x9f38504ec097bbc0uL)

val GUID_PROCESSOR_THREAD_SCHEDULING_POLICY: CValue<GUID> get() = guidOf(0x93b8b6dcu, 0x698u, 0x4d1cu, 0x9ee40644e900c85duL)

val GUID_PROCESSOR_SHORT_THREAD_SCHEDULING_POLICY: CValue<GUID> get() = guidOf(0xbae08b81u, 0x2d5eu, 0x4688u, 0xad6a13243356654buL)

val GUID_PROCESSOR_SHORT_THREAD_RUNTIME_THRESHOLD: CValue<GUID> get() = guidOf(0xd92998c2u, 0x6a48u, 0x49cau, 0x85d48cceec294570uL)

val GUID_PROCESSOR_SHORT_THREAD_ARCH_CLASS_UPPER_THRESHOLD: CValue<GUID> get() = guidOf(0x828423ebu, 0x8662u, 0x4344u, 0x90f752bf15870f5auL)

val GUID_PROCESSOR_SHORT_THREAD_ARCH_CLASS_LOWER_THRESHOLD: CValue<GUID> get() = guidOf(0x53824d46u, 0x87bdu, 0x4739u, 0xaa1baa793fac36d6uL)

val GUID_PROCESSOR_LONG_THREAD_ARCH_CLASS_UPPER_THRESHOLD: CValue<GUID> get() = guidOf(0xbf903d33u, 0x9d24u, 0x49d3u, 0xa468e65e0325046auL)

val GUID_PROCESSOR_LONG_THREAD_ARCH_CLASS_LOWER_THRESHOLD: CValue<GUID> get() = guidOf(0x43f278bcu, 0xf8au, 0x46d0u, 0x8b319a23e615d713uL)

val GUID_SYSTEM_COOLING_POLICY: CValue<GUID> get() = guidOf(0x94d3a615u, 0xa899u, 0x4ac5u, 0xae2be4d8f634367fuL)

val GUID_PROCESSOR_RESPONSIVENESS_DISABLE_THRESHOLD: CValue<GUID> get() = guidOf(0x38b8383du, 0xcce0u, 0x4c79u, 0x9e3e56a4f17cc480uL)

val GUID_PROCESSOR_RESPONSIVENESS_DISABLE_THRESHOLD_1: CValue<GUID> get() = guidOf(0x38b8383du, 0xcce0u, 0x4c79u, 0x9e3e56a4f17cc481uL)

val GUID_PROCESSOR_RESPONSIVENESS_ENABLE_THRESHOLD: CValue<GUID> get() = guidOf(0x3d44e256u, 0x7222u, 0x4415u, 0xa9ed9c45fa3dd830uL)

val GUID_PROCESSOR_RESPONSIVENESS_ENABLE_THRESHOLD_1: CValue<GUID> get() = guidOf(0x3d44e256u, 0x7222u, 0x4415u, 0xa9ed9c45fa3dd831uL)

val GUID_PROCESSOR_RESPONSIVENESS_DISABLE_TIME: CValue<GUID> get() = guidOf(0xf565999fu, 0x3fb0u, 0x411au, 0xa2263f0198dec130uL)

val GUID_PROCESSOR_RESPONSIVENESS_DISABLE_TIME_1: CValue<GUID> get() = guidOf(0xf565999fu, 0x3fb0u, 0x411au, 0xa2263f0198dec131uL)

val GUID_PROCESSOR_RESPONSIVENESS_ENABLE_TIME: CValue<GUID> get() = guidOf(0x3d915188u, 0x7830u, 0x49aeu, 0xa79a0fb0a1e5a200uL)

val GUID_PROCESSOR_RESPONSIVENESS_ENABLE_TIME_1: CValue<GUID> get() = guidOf(0x3d915188u, 0x7830u, 0x49aeu, 0xa79a0fb0a1e5a201uL)

val GUID_PROCESSOR_RESPONSIVENESS_EPP_CEILING: CValue<GUID> get() = guidOf(0x4427c73bu, 0x9756u, 0x4a5cu, 0xb84bc7bda79c7320uL)

val GUID_PROCESSOR_RESPONSIVENESS_EPP_CEILING_1: CValue<GUID> get() = guidOf(0x4427c73bu, 0x9756u, 0x4a5cu, 0xb84bc7bda79c7321uL)

val GUID_PROCESSOR_RESPONSIVENESS_PERF_FLOOR: CValue<GUID> get() = guidOf(0xce8e92eeu, 0x6a86u, 0x4572u, 0xbfe020c21d03cd40uL)

val GUID_PROCESSOR_RESPONSIVENESS_PERF_FLOOR_1: CValue<GUID> get() = guidOf(0xce8e92eeu, 0x6a86u, 0x4572u, 0xbfe020c21d03cd41uL)

val GUID_LOCK_CONSOLE_ON_WAKE: CValue<GUID> get() = guidOf(0xe796bdbu, 0x100du, 0x47d6u, 0xa2d5f7d2daa51f51uL)

val GUID_DEVICE_IDLE_POLICY: CValue<GUID> get() = guidOf(0x4faab71au, 0x92e5u, 0x4726u, 0xb531224559672d19uL)

const val POWER_DEVICE_IDLE_POLICY_PERFORMANCE: UInt = 0x0u

const val POWER_DEVICE_IDLE_POLICY_CONSERVATIVE: UInt = 0x1u

val GUID_CONNECTIVITY_IN_STANDBY: CValue<GUID> get() = guidOf(0xf15576e8u, 0x98b7u, 0x4186u, 0xb944eafa664402d9uL)

const val POWER_CONNECTIVITY_IN_STANDBY_DISABLED: UInt = 0x0u

const val POWER_CONNECTIVITY_IN_STANDBY_ENABLED: UInt = 0x1u

const val POWER_CONNECTIVITY_IN_STANDBY_SYSTEM_MANAGED: UInt = 0x2u

val GUID_DISCONNECTED_STANDBY_MODE: CValue<GUID> get() = guidOf(0x68afb2d9u, 0xee95u, 0x47a8u, 0x8f504115088073b1uL)

const val POWER_DISCONNECTED_STANDBY_MODE_NORMAL: UInt = 0x0u

const val POWER_DISCONNECTED_STANDBY_MODE_AGGRESSIVE: UInt = 0x1u

val GUID_ACDC_POWER_SOURCE: CValue<GUID> get() = guidOf(0x5d3e9a59u, 0xe9d5u, 0x4b00u, 0xa6bdff34ff516548uL)

val GUID_LIDSWITCH_STATE_CHANGE: CValue<GUID> get() = guidOf(0xba3e0f4du, 0xb817u, 0x4094u, 0xa2d1d56379e6a0f3uL)

val GUID_LIDSWITCH_STATE_RELIABILITY: CValue<GUID> get() = guidOf(0xae4c4ff1u, 0xd361u, 0x43f4u, 0x80aabbb6eb03de94uL)

val GUID_BATTERY_PERCENTAGE_REMAINING: CValue<GUID> get() = guidOf(0xa7ad8041u, 0xb45au, 0x4caeu, 0x87a3eecbb468a9e1uL)

val GUID_BATTERY_COUNT: CValue<GUID> get() = guidOf(0x7d263f15u, 0xfca4u, 0x49e5u, 0x854ba9f2bfbd5c24uL)

val GUID_GLOBAL_USER_PRESENCE: CValue<GUID> get() = guidOf(0x786e8a1du, 0xb427u, 0x4344u, 0x920709e70bdcbea9uL)

val GUID_SESSION_DISPLAY_STATUS: CValue<GUID> get() = guidOf(0x2b84c20eu, 0xad23u, 0x4ddfu, 0x93db05ffbd7efca5uL)

val GUID_SESSION_USER_PRESENCE: CValue<GUID> get() = guidOf(0x3c0f4548u, 0xc03fu, 0x4c4du, 0xb9f2237ede686376uL)

val GUID_IDLE_BACKGROUND_TASK: CValue<GUID> get() = guidOf(0x515c31d8u, 0xf734u, 0x163du, 0xa0fd11a08c91e8f1uL)

val GUID_BACKGROUND_TASK_NOTIFICATION: CValue<GUID> get() = guidOf(0xcf23f240u, 0x2a54u, 0x48d8u, 0xb114de1518ff052euL)

val GUID_APPLAUNCH_BUTTON: CValue<GUID> get() = guidOf(0x1a689231u, 0x7399u, 0x4e9au, 0x8f99b71f999db3fauL)

val GUID_PCIEXPRESS_SETTINGS_SUBGROUP: CValue<GUID> get() = guidOf(0x501a4d13u, 0x42afu, 0x4429u, 0x9fd1a8218c268e20uL)

val GUID_PCIEXPRESS_ASPM_POLICY: CValue<GUID> get() = guidOf(0xee12f906u, 0xd277u, 0x404bu, 0xb6dae5fa1a576df5uL)

val GUID_ENABLE_SWITCH_FORCED_SHUTDOWN: CValue<GUID> get() = guidOf(0x833a6b62u, 0xdfa4u, 0x46d1u, 0x82f8e09e34d029d6uL)

val GUID_INTSTEER_SUBGROUP: CValue<GUID> get() = guidOf(0x48672f38u, 0x7a9au, 0x4bb2u, 0x8bf83d85be19de4euL)

val GUID_INTSTEER_MODE: CValue<GUID> get() = guidOf(0x2bfc24f9u, 0x5ea2u, 0x4801u, 0x82133dbae01aa39duL)

val GUID_INTSTEER_LOAD_PER_PROC_TRIGGER: CValue<GUID> get() = guidOf(0x73cde64du, 0xd720u, 0x4bb2u, 0xa860c755afe77ef2uL)

val GUID_INTSTEER_TIME_UNPARK_TRIGGER: CValue<GUID> get() = guidOf(0xd6ba4903u, 0x386fu, 0x4c2cu, 0x8adb5c21b3328d25uL)

val GUID_GRAPHICS_SUBGROUP: CValue<GUID> get() = guidOf(0x5fb4938du, 0x1ee8u, 0x4b0fu, 0x9a3c5036b0ab995cuL)

val GUID_GPU_PREFERENCE_POLICY: CValue<GUID> get() = guidOf(0xdd848b2au, 0x8a5du, 0x4451u, 0x9ae239cd41658f6cuL)

val GUID_MIXED_REALITY_MODE: CValue<GUID> get() = guidOf(0x1e626b4eu, 0xcf04u, 0x4f8du, 0x9cc7c97c5b0f2391uL)

val GUID_SPR_ACTIVE_SESSION_CHANGE: CValue<GUID> get() = guidOf(0xe24ce38u, 0xc393u, 0x4742u, 0xbdb1744f4b9ee08euL)

const val POWER_SYSTEM_MAXIMUM: UInt = 0x7u

const val DIAGNOSTIC_REASON_VERSION: UInt = 0x0u

const val DIAGNOSTIC_REASON_SIMPLE_STRING: UInt = 0x1u

const val DIAGNOSTIC_REASON_DETAILED_STRING: UInt = 0x2u

const val DIAGNOSTIC_REASON_NOT_SPECIFIED: UInt = 0x80000000u

const val POWER_REQUEST_CONTEXT_VERSION: UInt = 0x0u

const val POWER_SETTING_VALUE_VERSION: UInt = 0x1u

const val PROC_IDLE_BUCKET_COUNT: UInt = 0x6u

const val PROC_IDLE_BUCKET_COUNT_EX: UInt = 0x10u

const val ACPI_PPM_SOFTWARE_ALL: UInt = 0xfcu

const val ACPI_PPM_SOFTWARE_ANY: UInt = 0xfdu

const val ACPI_PPM_HARDWARE_ALL: UInt = 0xfeu

const val MS_PPM_SOFTWARE_ALL: UInt = 0x1u

const val POWER_ACTION_QUERY_ALLOWED: UInt = 0x1u

const val POWER_ACTION_UI_ALLOWED: UInt = 0x2u

const val POWER_ACTION_OVERRIDE_APPS: UInt = 0x4u

const val POWER_ACTION_HIBERBOOT: UInt = 0x8u

const val POWER_ACTION_USER_NOTIFY: UInt = 0x10u

const val POWER_ACTION_DOZE_TO_HIBERNATE: UInt = 0x20u

const val POWER_ACTION_ACPI_CRITICAL: UInt = 0x1000000u

const val POWER_ACTION_ACPI_USER_NOTIFY: UInt = 0x2000000u

const val POWER_ACTION_DIRECTED_DRIPS: UInt = 0x4000000u

const val POWER_ACTION_PSEUDO_TRANSITION: UInt = 0x8000000u

const val POWER_ACTION_LIGHTEST_FIRST: UInt = 0x10000000u

const val POWER_ACTION_LOCK_CONSOLE: UInt = 0x20000000u

const val POWER_ACTION_DISABLE_WAKES: UInt = 0x40000000u

const val POWER_ACTION_CRITICAL: UInt = 0x80000000u

const val POWER_USER_NOTIFY_FORCED_SHUTDOWN: UInt = 0x20u

const val BATTERY_DISCHARGE_FLAGS_EVENTCODE_MASK: UInt = 0x7u

const val BATTERY_DISCHARGE_FLAGS_ENABLE: UInt = 0x80000000u

const val NUM_DISCHARGE_POLICIES: UInt = 0x4u

const val DISCHARGE_POLICY_CRITICAL: UInt = 0x0u

const val DISCHARGE_POLICY_LOW: UInt = 0x1u

const val PROCESSOR_IDLESTATE_POLICY_COUNT: UInt = 0x3u

const val PO_THROTTLE_NONE: UInt = 0x0u

const val PO_THROTTLE_CONSTANT: UInt = 0x1u

const val PO_THROTTLE_DEGRADE: UInt = 0x2u

const val PO_THROTTLE_ADAPTIVE: UInt = 0x3u

const val PO_THROTTLE_MAXIMUM: UInt = 0x4u

const val HIBERFILE_TYPE_NONE: UInt = 0x0u

const val HIBERFILE_TYPE_REDUCED: UInt = 0x1u

const val HIBERFILE_TYPE_FULL: UInt = 0x2u

const val HIBERFILE_TYPE_MAX: UInt = 0x3u

const val IMAGE_DOS_SIGNATURE: UShort = 23117u

const val IMAGE_OS2_SIGNATURE: UShort = 17742u

const val IMAGE_OS2_SIGNATURE_LE: UShort = 17740u

const val IMAGE_VXD_SIGNATURE: UShort = 17740u

const val IMAGE_NT_SIGNATURE: UInt = 0x4550u

const val IMAGE_SIZEOF_FILE_HEADER: UInt = 0x14u

const val IMAGE_NUMBEROF_DIRECTORY_ENTRIES: UInt = 0x10u

const val IMAGE_SIZEOF_SHORT_NAME: UInt = 0x8u

const val IMAGE_SIZEOF_SECTION_HEADER: UInt = 0x28u

const val IMAGE_SIZEOF_SYMBOL: UInt = 0x12u

const val IMAGE_SYM_SECTION_MAX: UInt = 0xfeffu

const val IMAGE_SYM_SECTION_MAX_EX: UInt = 0x7fffffffu

const val IMAGE_SYM_TYPE_NULL: UInt = 0x0u

const val IMAGE_SYM_TYPE_VOID: UInt = 0x1u

const val IMAGE_SYM_TYPE_CHAR: UInt = 0x2u

const val IMAGE_SYM_TYPE_SHORT: UInt = 0x3u

const val IMAGE_SYM_TYPE_INT: UInt = 0x4u

const val IMAGE_SYM_TYPE_LONG: UInt = 0x5u

const val IMAGE_SYM_TYPE_FLOAT: UInt = 0x6u

const val IMAGE_SYM_TYPE_DOUBLE: UInt = 0x7u

const val IMAGE_SYM_TYPE_STRUCT: UInt = 0x8u

const val IMAGE_SYM_TYPE_UNION: UInt = 0x9u

const val IMAGE_SYM_TYPE_ENUM: UInt = 0xau

const val IMAGE_SYM_TYPE_MOE: UInt = 0xbu

const val IMAGE_SYM_TYPE_BYTE: UInt = 0xcu

const val IMAGE_SYM_TYPE_WORD: UInt = 0xdu

const val IMAGE_SYM_TYPE_UINT: UInt = 0xeu

const val IMAGE_SYM_TYPE_DWORD: UInt = 0xfu

const val IMAGE_SYM_TYPE_PCODE: UInt = 0x8000u

const val IMAGE_SYM_DTYPE_NULL: UInt = 0x0u

const val IMAGE_SYM_DTYPE_POINTER: UInt = 0x1u

const val IMAGE_SYM_DTYPE_FUNCTION: UInt = 0x2u

const val IMAGE_SYM_DTYPE_ARRAY: UInt = 0x3u

const val IMAGE_SYM_CLASS_NULL: UInt = 0x0u

const val IMAGE_SYM_CLASS_AUTOMATIC: UInt = 0x1u

const val IMAGE_SYM_CLASS_EXTERNAL: UInt = 0x2u

const val IMAGE_SYM_CLASS_STATIC: UInt = 0x3u

const val IMAGE_SYM_CLASS_REGISTER: UInt = 0x4u

const val IMAGE_SYM_CLASS_EXTERNAL_DEF: UInt = 0x5u

const val IMAGE_SYM_CLASS_LABEL: UInt = 0x6u

const val IMAGE_SYM_CLASS_UNDEFINED_LABEL: UInt = 0x7u

const val IMAGE_SYM_CLASS_MEMBER_OF_STRUCT: UInt = 0x8u

const val IMAGE_SYM_CLASS_ARGUMENT: UInt = 0x9u

const val IMAGE_SYM_CLASS_STRUCT_TAG: UInt = 0xau

const val IMAGE_SYM_CLASS_MEMBER_OF_UNION: UInt = 0xbu

const val IMAGE_SYM_CLASS_UNION_TAG: UInt = 0xcu

const val IMAGE_SYM_CLASS_TYPE_DEFINITION: UInt = 0xdu

const val IMAGE_SYM_CLASS_UNDEFINED_STATIC: UInt = 0xeu

const val IMAGE_SYM_CLASS_ENUM_TAG: UInt = 0xfu

const val IMAGE_SYM_CLASS_MEMBER_OF_ENUM: UInt = 0x10u

const val IMAGE_SYM_CLASS_REGISTER_PARAM: UInt = 0x11u

const val IMAGE_SYM_CLASS_BIT_FIELD: UInt = 0x12u

const val IMAGE_SYM_CLASS_FAR_EXTERNAL: UInt = 0x44u

const val IMAGE_SYM_CLASS_BLOCK: UInt = 0x64u

const val IMAGE_SYM_CLASS_FUNCTION: UInt = 0x65u

const val IMAGE_SYM_CLASS_END_OF_STRUCT: UInt = 0x66u

const val IMAGE_SYM_CLASS_FILE: UInt = 0x67u

const val IMAGE_SYM_CLASS_SECTION: UInt = 0x68u

const val IMAGE_SYM_CLASS_WEAK_EXTERNAL: UInt = 0x69u

const val IMAGE_SYM_CLASS_CLR_TOKEN: UInt = 0x6bu

const val N_BTMASK: UInt = 0xfu

const val N_TMASK: UInt = 0x30u

const val N_TMASK1: UInt = 0xc0u

const val N_TMASK2: UInt = 0xf0u

const val N_BTSHFT: UInt = 0x4u

const val N_TSHIFT: UInt = 0x2u

const val IMAGE_COMDAT_SELECT_NODUPLICATES: UInt = 0x1u

const val IMAGE_COMDAT_SELECT_ANY: UInt = 0x2u

const val IMAGE_COMDAT_SELECT_SAME_SIZE: UInt = 0x3u

const val IMAGE_COMDAT_SELECT_EXACT_MATCH: UInt = 0x4u

const val IMAGE_COMDAT_SELECT_ASSOCIATIVE: UInt = 0x5u

const val IMAGE_COMDAT_SELECT_LARGEST: UInt = 0x6u

const val IMAGE_COMDAT_SELECT_NEWEST: UInt = 0x7u

const val IMAGE_WEAK_EXTERN_SEARCH_NOLIBRARY: UInt = 0x1u

const val IMAGE_WEAK_EXTERN_SEARCH_LIBRARY: UInt = 0x2u

const val IMAGE_WEAK_EXTERN_SEARCH_ALIAS: UInt = 0x3u

const val IMAGE_WEAK_EXTERN_ANTI_DEPENDENCY: UInt = 0x4u

const val IMAGE_REL_I386_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_I386_DIR16: UInt = 0x1u

const val IMAGE_REL_I386_REL16: UInt = 0x2u

const val IMAGE_REL_I386_DIR32: UInt = 0x6u

const val IMAGE_REL_I386_DIR32NB: UInt = 0x7u

const val IMAGE_REL_I386_SEG12: UInt = 0x9u

const val IMAGE_REL_I386_SECTION: UInt = 0xau

const val IMAGE_REL_I386_SECREL: UInt = 0xbu

const val IMAGE_REL_I386_TOKEN: UInt = 0xcu

const val IMAGE_REL_I386_SECREL7: UInt = 0xdu

const val IMAGE_REL_I386_REL32: UInt = 0x14u

const val IMAGE_REL_MIPS_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_MIPS_REFHALF: UInt = 0x1u

const val IMAGE_REL_MIPS_REFWORD: UInt = 0x2u

const val IMAGE_REL_MIPS_JMPADDR: UInt = 0x3u

const val IMAGE_REL_MIPS_REFHI: UInt = 0x4u

const val IMAGE_REL_MIPS_REFLO: UInt = 0x5u

const val IMAGE_REL_MIPS_GPREL: UInt = 0x6u

const val IMAGE_REL_MIPS_LITERAL: UInt = 0x7u

const val IMAGE_REL_MIPS_SECTION: UInt = 0xau

const val IMAGE_REL_MIPS_SECREL: UInt = 0xbu

const val IMAGE_REL_MIPS_SECRELLO: UInt = 0xcu

const val IMAGE_REL_MIPS_SECRELHI: UInt = 0xdu

const val IMAGE_REL_MIPS_TOKEN: UInt = 0xeu

const val IMAGE_REL_MIPS_JMPADDR16: UInt = 0x10u

const val IMAGE_REL_MIPS_REFWORDNB: UInt = 0x22u

const val IMAGE_REL_MIPS_PAIR: UInt = 0x25u

const val IMAGE_REL_ALPHA_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_ALPHA_REFLONG: UInt = 0x1u

const val IMAGE_REL_ALPHA_REFQUAD: UInt = 0x2u

const val IMAGE_REL_ALPHA_GPREL32: UInt = 0x3u

const val IMAGE_REL_ALPHA_LITERAL: UInt = 0x4u

const val IMAGE_REL_ALPHA_LITUSE: UInt = 0x5u

const val IMAGE_REL_ALPHA_GPDISP: UInt = 0x6u

const val IMAGE_REL_ALPHA_BRADDR: UInt = 0x7u

const val IMAGE_REL_ALPHA_HINT: UInt = 0x8u

const val IMAGE_REL_ALPHA_INLINE_REFLONG: UInt = 0x9u

const val IMAGE_REL_ALPHA_REFHI: UInt = 0xau

const val IMAGE_REL_ALPHA_REFLO: UInt = 0xbu

const val IMAGE_REL_ALPHA_PAIR: UInt = 0xcu

const val IMAGE_REL_ALPHA_MATCH: UInt = 0xdu

const val IMAGE_REL_ALPHA_SECTION: UInt = 0xeu

const val IMAGE_REL_ALPHA_SECREL: UInt = 0xfu

const val IMAGE_REL_ALPHA_REFLONGNB: UInt = 0x10u

const val IMAGE_REL_ALPHA_SECRELLO: UInt = 0x11u

const val IMAGE_REL_ALPHA_SECRELHI: UInt = 0x12u

const val IMAGE_REL_ALPHA_REFQ3: UInt = 0x13u

const val IMAGE_REL_ALPHA_REFQ2: UInt = 0x14u

const val IMAGE_REL_ALPHA_REFQ1: UInt = 0x15u

const val IMAGE_REL_ALPHA_GPRELLO: UInt = 0x16u

const val IMAGE_REL_ALPHA_GPRELHI: UInt = 0x17u

const val IMAGE_REL_PPC_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_PPC_ADDR64: UInt = 0x1u

const val IMAGE_REL_PPC_ADDR32: UInt = 0x2u

const val IMAGE_REL_PPC_ADDR24: UInt = 0x3u

const val IMAGE_REL_PPC_ADDR16: UInt = 0x4u

const val IMAGE_REL_PPC_ADDR14: UInt = 0x5u

const val IMAGE_REL_PPC_REL24: UInt = 0x6u

const val IMAGE_REL_PPC_REL14: UInt = 0x7u

const val IMAGE_REL_PPC_TOCREL16: UInt = 0x8u

const val IMAGE_REL_PPC_TOCREL14: UInt = 0x9u

const val IMAGE_REL_PPC_ADDR32NB: UInt = 0xau

const val IMAGE_REL_PPC_SECREL: UInt = 0xbu

const val IMAGE_REL_PPC_SECTION: UInt = 0xcu

const val IMAGE_REL_PPC_IFGLUE: UInt = 0xdu

const val IMAGE_REL_PPC_IMGLUE: UInt = 0xeu

const val IMAGE_REL_PPC_SECREL16: UInt = 0xfu

const val IMAGE_REL_PPC_REFHI: UInt = 0x10u

const val IMAGE_REL_PPC_REFLO: UInt = 0x11u

const val IMAGE_REL_PPC_PAIR: UInt = 0x12u

const val IMAGE_REL_PPC_SECRELLO: UInt = 0x13u

const val IMAGE_REL_PPC_SECRELHI: UInt = 0x14u

const val IMAGE_REL_PPC_GPREL: UInt = 0x15u

const val IMAGE_REL_PPC_TOKEN: UInt = 0x16u

const val IMAGE_REL_PPC_TYPEMASK: UInt = 0xffu

const val IMAGE_REL_PPC_NEG: UInt = 0x100u

const val IMAGE_REL_PPC_BRTAKEN: UInt = 0x200u

const val IMAGE_REL_PPC_BRNTAKEN: UInt = 0x400u

const val IMAGE_REL_PPC_TOCDEFN: UInt = 0x800u

const val IMAGE_REL_SH3_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_SH3_DIRECT16: UInt = 0x1u

const val IMAGE_REL_SH3_DIRECT32: UInt = 0x2u

const val IMAGE_REL_SH3_DIRECT8: UInt = 0x3u

const val IMAGE_REL_SH3_DIRECT8_WORD: UInt = 0x4u

const val IMAGE_REL_SH3_DIRECT8_LONG: UInt = 0x5u

const val IMAGE_REL_SH3_DIRECT4: UInt = 0x6u

const val IMAGE_REL_SH3_DIRECT4_WORD: UInt = 0x7u

const val IMAGE_REL_SH3_DIRECT4_LONG: UInt = 0x8u

const val IMAGE_REL_SH3_PCREL8_WORD: UInt = 0x9u

const val IMAGE_REL_SH3_PCREL8_LONG: UInt = 0xau

const val IMAGE_REL_SH3_PCREL12_WORD: UInt = 0xbu

const val IMAGE_REL_SH3_STARTOF_SECTION: UInt = 0xcu

const val IMAGE_REL_SH3_SIZEOF_SECTION: UInt = 0xdu

const val IMAGE_REL_SH3_SECTION: UInt = 0xeu

const val IMAGE_REL_SH3_SECREL: UInt = 0xfu

const val IMAGE_REL_SH3_DIRECT32_NB: UInt = 0x10u

const val IMAGE_REL_SH3_GPREL4_LONG: UInt = 0x11u

const val IMAGE_REL_SH3_TOKEN: UInt = 0x12u

const val IMAGE_REL_SHM_PCRELPT: UInt = 0x13u

const val IMAGE_REL_SHM_REFLO: UInt = 0x14u

const val IMAGE_REL_SHM_REFHALF: UInt = 0x15u

const val IMAGE_REL_SHM_RELLO: UInt = 0x16u

const val IMAGE_REL_SHM_RELHALF: UInt = 0x17u

const val IMAGE_REL_SHM_PAIR: UInt = 0x18u

const val IMAGE_REL_SH_NOMODE: UInt = 0x8000u

const val IMAGE_REL_ARM_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_ARM_ADDR32: UInt = 0x1u

const val IMAGE_REL_ARM_ADDR32NB: UInt = 0x2u

const val IMAGE_REL_ARM_BRANCH24: UInt = 0x3u

const val IMAGE_REL_ARM_BRANCH11: UInt = 0x4u

const val IMAGE_REL_ARM_TOKEN: UInt = 0x5u

const val IMAGE_REL_ARM_GPREL12: UInt = 0x6u

const val IMAGE_REL_ARM_GPREL7: UInt = 0x7u

const val IMAGE_REL_ARM_BLX24: UInt = 0x8u

const val IMAGE_REL_ARM_BLX11: UInt = 0x9u

const val IMAGE_REL_ARM_SECTION: UInt = 0xeu

const val IMAGE_REL_ARM_SECREL: UInt = 0xfu

const val IMAGE_REL_ARM_MOV32A: UInt = 0x10u

const val IMAGE_REL_ARM_MOV32: UInt = 0x10u

const val IMAGE_REL_ARM_MOV32T: UInt = 0x11u

const val IMAGE_REL_THUMB_MOV32: UInt = 0x11u

const val IMAGE_REL_ARM_BRANCH20T: UInt = 0x12u

const val IMAGE_REL_THUMB_BRANCH20: UInt = 0x12u

const val IMAGE_REL_ARM_BRANCH24T: UInt = 0x14u

const val IMAGE_REL_THUMB_BRANCH24: UInt = 0x14u

const val IMAGE_REL_ARM_BLX23T: UInt = 0x15u

const val IMAGE_REL_THUMB_BLX23: UInt = 0x15u

const val IMAGE_REL_AM_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_AM_ADDR32: UInt = 0x1u

const val IMAGE_REL_AM_ADDR32NB: UInt = 0x2u

const val IMAGE_REL_AM_CALL32: UInt = 0x3u

const val IMAGE_REL_AM_FUNCINFO: UInt = 0x4u

const val IMAGE_REL_AM_REL32_1: UInt = 0x5u

const val IMAGE_REL_AM_REL32_2: UInt = 0x6u

const val IMAGE_REL_AM_SECREL: UInt = 0x7u

const val IMAGE_REL_AM_SECTION: UInt = 0x8u

const val IMAGE_REL_AM_TOKEN: UInt = 0x9u

const val IMAGE_REL_ARM64_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_ARM64_ADDR32: UInt = 0x1u

const val IMAGE_REL_ARM64_ADDR32NB: UInt = 0x2u

const val IMAGE_REL_ARM64_BRANCH26: UInt = 0x3u

const val IMAGE_REL_ARM64_PAGEBASE_REL21: UInt = 0x4u

const val IMAGE_REL_ARM64_REL21: UInt = 0x5u

const val IMAGE_REL_ARM64_PAGEOFFSET_12A: UInt = 0x6u

const val IMAGE_REL_ARM64_PAGEOFFSET_12L: UInt = 0x7u

const val IMAGE_REL_ARM64_SECREL: UInt = 0x8u

const val IMAGE_REL_ARM64_SECREL_LOW12A: UInt = 0x9u

const val IMAGE_REL_ARM64_SECREL_HIGH12A: UInt = 0xau

const val IMAGE_REL_ARM64_SECREL_LOW12L: UInt = 0xbu

const val IMAGE_REL_ARM64_TOKEN: UInt = 0xcu

const val IMAGE_REL_ARM64_SECTION: UInt = 0xdu

const val IMAGE_REL_ARM64_ADDR64: UInt = 0xeu

const val IMAGE_REL_ARM64_BRANCH19: UInt = 0xfu

const val IMAGE_REL_AMD64_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_AMD64_ADDR64: UInt = 0x1u

const val IMAGE_REL_AMD64_ADDR32: UInt = 0x2u

const val IMAGE_REL_AMD64_ADDR32NB: UInt = 0x3u

const val IMAGE_REL_AMD64_REL32: UInt = 0x4u

const val IMAGE_REL_AMD64_REL32_1: UInt = 0x5u

const val IMAGE_REL_AMD64_REL32_2: UInt = 0x6u

const val IMAGE_REL_AMD64_REL32_3: UInt = 0x7u

const val IMAGE_REL_AMD64_REL32_4: UInt = 0x8u

const val IMAGE_REL_AMD64_REL32_5: UInt = 0x9u

const val IMAGE_REL_AMD64_SECTION: UInt = 0xau

const val IMAGE_REL_AMD64_SECREL: UInt = 0xbu

const val IMAGE_REL_AMD64_SECREL7: UInt = 0xcu

const val IMAGE_REL_AMD64_TOKEN: UInt = 0xdu

const val IMAGE_REL_AMD64_SREL32: UInt = 0xeu

const val IMAGE_REL_AMD64_PAIR: UInt = 0xfu

const val IMAGE_REL_AMD64_SSPAN32: UInt = 0x10u

const val IMAGE_REL_AMD64_EHANDLER: UInt = 0x11u

const val IMAGE_REL_AMD64_IMPORT_BR: UInt = 0x12u

const val IMAGE_REL_AMD64_IMPORT_CALL: UInt = 0x13u

const val IMAGE_REL_AMD64_CFG_BR: UInt = 0x14u

const val IMAGE_REL_AMD64_CFG_BR_REX: UInt = 0x15u

const val IMAGE_REL_AMD64_CFG_CALL: UInt = 0x16u

const val IMAGE_REL_AMD64_INDIR_BR: UInt = 0x17u

const val IMAGE_REL_AMD64_INDIR_BR_REX: UInt = 0x18u

const val IMAGE_REL_AMD64_INDIR_CALL: UInt = 0x19u

const val IMAGE_REL_AMD64_INDIR_BR_SWITCHTABLE_FIRST: UInt = 0x20u

const val IMAGE_REL_AMD64_INDIR_BR_SWITCHTABLE_LAST: UInt = 0x2fu

const val IMAGE_REL_IA64_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_IA64_IMM14: UInt = 0x1u

const val IMAGE_REL_IA64_IMM22: UInt = 0x2u

const val IMAGE_REL_IA64_IMM64: UInt = 0x3u

const val IMAGE_REL_IA64_DIR32: UInt = 0x4u

const val IMAGE_REL_IA64_DIR64: UInt = 0x5u

const val IMAGE_REL_IA64_PCREL21B: UInt = 0x6u

const val IMAGE_REL_IA64_PCREL21M: UInt = 0x7u

const val IMAGE_REL_IA64_PCREL21F: UInt = 0x8u

const val IMAGE_REL_IA64_GPREL22: UInt = 0x9u

const val IMAGE_REL_IA64_LTOFF22: UInt = 0xau

const val IMAGE_REL_IA64_SECTION: UInt = 0xbu

const val IMAGE_REL_IA64_SECREL22: UInt = 0xcu

const val IMAGE_REL_IA64_SECREL64I: UInt = 0xdu

const val IMAGE_REL_IA64_SECREL32: UInt = 0xeu

const val IMAGE_REL_IA64_DIR32NB: UInt = 0x10u

const val IMAGE_REL_IA64_SREL14: UInt = 0x11u

const val IMAGE_REL_IA64_SREL22: UInt = 0x12u

const val IMAGE_REL_IA64_SREL32: UInt = 0x13u

const val IMAGE_REL_IA64_UREL32: UInt = 0x14u

const val IMAGE_REL_IA64_PCREL60X: UInt = 0x15u

const val IMAGE_REL_IA64_PCREL60B: UInt = 0x16u

const val IMAGE_REL_IA64_PCREL60F: UInt = 0x17u

const val IMAGE_REL_IA64_PCREL60I: UInt = 0x18u

const val IMAGE_REL_IA64_PCREL60M: UInt = 0x19u

const val IMAGE_REL_IA64_IMMGPREL64: UInt = 0x1au

const val IMAGE_REL_IA64_TOKEN: UInt = 0x1bu

const val IMAGE_REL_IA64_GPREL32: UInt = 0x1cu

const val IMAGE_REL_IA64_ADDEND: UInt = 0x1fu

const val IMAGE_REL_CEF_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_CEF_ADDR32: UInt = 0x1u

const val IMAGE_REL_CEF_ADDR64: UInt = 0x2u

const val IMAGE_REL_CEF_ADDR32NB: UInt = 0x3u

const val IMAGE_REL_CEF_SECTION: UInt = 0x4u

const val IMAGE_REL_CEF_SECREL: UInt = 0x5u

const val IMAGE_REL_CEF_TOKEN: UInt = 0x6u

const val IMAGE_REL_CEE_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_CEE_ADDR32: UInt = 0x1u

const val IMAGE_REL_CEE_ADDR64: UInt = 0x2u

const val IMAGE_REL_CEE_ADDR32NB: UInt = 0x3u

const val IMAGE_REL_CEE_SECTION: UInt = 0x4u

const val IMAGE_REL_CEE_SECREL: UInt = 0x5u

const val IMAGE_REL_CEE_TOKEN: UInt = 0x6u

const val IMAGE_REL_M32R_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_M32R_ADDR32: UInt = 0x1u

const val IMAGE_REL_M32R_ADDR32NB: UInt = 0x2u

const val IMAGE_REL_M32R_ADDR24: UInt = 0x3u

const val IMAGE_REL_M32R_GPREL16: UInt = 0x4u

const val IMAGE_REL_M32R_PCREL24: UInt = 0x5u

const val IMAGE_REL_M32R_PCREL16: UInt = 0x6u

const val IMAGE_REL_M32R_PCREL8: UInt = 0x7u

const val IMAGE_REL_M32R_REFHALF: UInt = 0x8u

const val IMAGE_REL_M32R_REFHI: UInt = 0x9u

const val IMAGE_REL_M32R_REFLO: UInt = 0xau

const val IMAGE_REL_M32R_PAIR: UInt = 0xbu

const val IMAGE_REL_M32R_SECTION: UInt = 0xcu

const val IMAGE_REL_M32R_SECREL32: UInt = 0xdu

const val IMAGE_REL_M32R_TOKEN: UInt = 0xeu

const val IMAGE_REL_EBC_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_EBC_ADDR32NB: UInt = 0x1u

const val IMAGE_REL_EBC_REL32: UInt = 0x2u

const val IMAGE_REL_EBC_SECTION: UInt = 0x3u

const val IMAGE_REL_EBC_SECREL: UInt = 0x4u

const val EMARCH_ENC_I17_IMM7B_INST_WORD_X: UInt = 0x3u

const val EMARCH_ENC_I17_IMM7B_SIZE_X: UInt = 0x7u

const val EMARCH_ENC_I17_IMM7B_INST_WORD_POS_X: UInt = 0x4u

const val EMARCH_ENC_I17_IMM7B_VAL_POS_X: UInt = 0x0u

const val EMARCH_ENC_I17_IMM9D_INST_WORD_X: UInt = 0x3u

const val EMARCH_ENC_I17_IMM9D_SIZE_X: UInt = 0x9u

const val EMARCH_ENC_I17_IMM9D_INST_WORD_POS_X: UInt = 0x12u

const val EMARCH_ENC_I17_IMM9D_VAL_POS_X: UInt = 0x7u

const val EMARCH_ENC_I17_IMM5C_INST_WORD_X: UInt = 0x3u

const val EMARCH_ENC_I17_IMM5C_SIZE_X: UInt = 0x5u

const val EMARCH_ENC_I17_IMM5C_INST_WORD_POS_X: UInt = 0xdu

const val EMARCH_ENC_I17_IMM5C_VAL_POS_X: UInt = 0x10u

const val EMARCH_ENC_I17_IC_INST_WORD_X: UInt = 0x3u

const val EMARCH_ENC_I17_IC_SIZE_X: UInt = 0x1u

const val EMARCH_ENC_I17_IC_INST_WORD_POS_X: UInt = 0xcu

const val EMARCH_ENC_I17_IC_VAL_POS_X: UInt = 0x15u

const val EMARCH_ENC_I17_IMM41a_INST_WORD_X: UInt = 0x1u

const val EMARCH_ENC_I17_IMM41a_SIZE_X: UInt = 0xau

const val EMARCH_ENC_I17_IMM41a_INST_WORD_POS_X: UInt = 0xeu

const val EMARCH_ENC_I17_IMM41a_VAL_POS_X: UInt = 0x16u

const val EMARCH_ENC_I17_IMM41b_INST_WORD_X: UInt = 0x1u

const val EMARCH_ENC_I17_IMM41b_SIZE_X: UInt = 0x8u

const val EMARCH_ENC_I17_IMM41b_INST_WORD_POS_X: UInt = 0x18u

const val EMARCH_ENC_I17_IMM41b_VAL_POS_X: UInt = 0x20u

const val EMARCH_ENC_I17_IMM41c_INST_WORD_X: UInt = 0x2u

const val EMARCH_ENC_I17_IMM41c_SIZE_X: UInt = 0x17u

const val EMARCH_ENC_I17_IMM41c_INST_WORD_POS_X: UInt = 0x0u

const val EMARCH_ENC_I17_IMM41c_VAL_POS_X: UInt = 0x28u

const val EMARCH_ENC_I17_SIGN_INST_WORD_X: UInt = 0x3u

const val EMARCH_ENC_I17_SIGN_SIZE_X: UInt = 0x1u

const val EMARCH_ENC_I17_SIGN_INST_WORD_POS_X: UInt = 0x1bu

const val EMARCH_ENC_I17_SIGN_VAL_POS_X: UInt = 0x3fu

const val X3_OPCODE_INST_WORD_X: UInt = 0x3u

const val X3_OPCODE_SIZE_X: UInt = 0x4u

const val X3_OPCODE_INST_WORD_POS_X: UInt = 0x1cu

const val X3_OPCODE_SIGN_VAL_POS_X: UInt = 0x0u

const val X3_I_INST_WORD_X: UInt = 0x3u

const val X3_I_SIZE_X: UInt = 0x1u

const val X3_I_INST_WORD_POS_X: UInt = 0x1bu

const val X3_I_SIGN_VAL_POS_X: UInt = 0x3bu

const val X3_D_WH_INST_WORD_X: UInt = 0x3u

const val X3_D_WH_SIZE_X: UInt = 0x3u

const val X3_D_WH_INST_WORD_POS_X: UInt = 0x18u

const val X3_D_WH_SIGN_VAL_POS_X: UInt = 0x0u

const val X3_IMM20_INST_WORD_X: UInt = 0x3u

const val X3_IMM20_SIZE_X: UInt = 0x14u

const val X3_IMM20_INST_WORD_POS_X: UInt = 0x4u

const val X3_IMM20_SIGN_VAL_POS_X: UInt = 0x0u

const val X3_IMM39_1_INST_WORD_X: UInt = 0x2u

const val X3_IMM39_1_SIZE_X: UInt = 0x17u

const val X3_IMM39_1_INST_WORD_POS_X: UInt = 0x0u

const val X3_IMM39_1_SIGN_VAL_POS_X: UInt = 0x24u

const val X3_IMM39_2_INST_WORD_X: UInt = 0x1u

const val X3_IMM39_2_SIZE_X: UInt = 0x10u

const val X3_IMM39_2_INST_WORD_POS_X: UInt = 0x10u

const val X3_IMM39_2_SIGN_VAL_POS_X: UInt = 0x14u

const val X3_P_INST_WORD_X: UInt = 0x3u

const val X3_P_SIZE_X: UInt = 0x4u

const val X3_P_INST_WORD_POS_X: UInt = 0x0u

const val X3_P_SIGN_VAL_POS_X: UInt = 0x0u

const val X3_TMPLT_INST_WORD_X: UInt = 0x0u

const val X3_TMPLT_SIZE_X: UInt = 0x4u

const val X3_TMPLT_INST_WORD_POS_X: UInt = 0x0u

const val X3_TMPLT_SIGN_VAL_POS_X: UInt = 0x0u

const val X3_BTYPE_QP_INST_WORD_X: UInt = 0x2u

const val X3_BTYPE_QP_SIZE_X: UInt = 0x9u

const val X3_BTYPE_QP_INST_WORD_POS_X: UInt = 0x17u

const val X3_BTYPE_QP_INST_VAL_POS_X: UInt = 0x0u

const val X3_EMPTY_INST_WORD_X: UInt = 0x1u

const val X3_EMPTY_SIZE_X: UInt = 0x2u

const val X3_EMPTY_INST_WORD_POS_X: UInt = 0xeu

const val X3_EMPTY_INST_VAL_POS_X: UInt = 0x0u

const val IMAGE_REL_BASED_ABSOLUTE: UInt = 0x0u

const val IMAGE_REL_BASED_HIGH: UInt = 0x1u

const val IMAGE_REL_BASED_LOW: UInt = 0x2u

const val IMAGE_REL_BASED_HIGHLOW: UInt = 0x3u

const val IMAGE_REL_BASED_HIGHADJ: UInt = 0x4u

const val IMAGE_REL_BASED_MACHINE_SPECIFIC_5: UInt = 0x5u

const val IMAGE_REL_BASED_RESERVED: UInt = 0x6u

const val IMAGE_REL_BASED_MACHINE_SPECIFIC_7: UInt = 0x7u

const val IMAGE_REL_BASED_MACHINE_SPECIFIC_8: UInt = 0x8u

const val IMAGE_REL_BASED_MACHINE_SPECIFIC_9: UInt = 0x9u

const val IMAGE_REL_BASED_DIR64: UInt = 0xau

const val IMAGE_REL_BASED_IA64_IMM64: UInt = 0x9u

const val IMAGE_REL_BASED_MIPS_JMPADDR: UInt = 0x5u

const val IMAGE_REL_BASED_MIPS_JMPADDR16: UInt = 0x9u

const val IMAGE_REL_BASED_ARM_MOV32: UInt = 0x5u

const val IMAGE_REL_BASED_THUMB_MOV32: UInt = 0x7u

const val IMAGE_ARCHIVE_START_SIZE: UInt = 0x8u

const val IMAGE_ARCHIVE_START: String = "!<arch>\n"

const val IMAGE_ARCHIVE_END: String = "`\n"

const val IMAGE_ARCHIVE_PAD: String = "\n"

const val IMAGE_ARCHIVE_LINKER_MEMBER: String = "/               "

const val IMAGE_ARCHIVE_LONGNAMES_MEMBER: String = "//              "

const val IMAGE_ARCHIVE_HYBRIDMAP_MEMBER: String = "/<HYBRIDMAP>/   "

const val IMAGE_SIZEOF_ARCHIVE_MEMBER_HDR: UInt = 0x3cu

const val IMAGE_ORDINAL_FLAG64: ULong = 0x8000000000000000uL

const val IMAGE_ORDINAL_FLAG32: UInt = 0x80000000u

const val IMAGE_RESOURCE_NAME_IS_STRING: UInt = 0x80000000u

const val IMAGE_RESOURCE_DATA_IS_DIRECTORY: UInt = 0x80000000u

const val IMAGE_DYNAMIC_RELOCATION_GUARD_RF_PROLOGUE: UInt = 0x1u

const val IMAGE_DYNAMIC_RELOCATION_GUARD_RF_EPILOGUE: UInt = 0x2u

const val IMAGE_DYNAMIC_RELOCATION_GUARD_IMPORT_CONTROL_TRANSFER: UInt = 0x3u

const val IMAGE_DYNAMIC_RELOCATION_GUARD_INDIR_CONTROL_TRANSFER: UInt = 0x4u

const val IMAGE_DYNAMIC_RELOCATION_GUARD_SWITCHTABLE_BRANCH: UInt = 0x5u

const val IMAGE_DYNAMIC_RELOCATION_FUNCTION_OVERRIDE: UInt = 0x7u

const val IMAGE_DYNAMIC_RELOCATION_ARM64_KERNEL_IMPORT_CALL_TRANSFER: UInt = 0x8u

const val IMAGE_DYNAMIC_RELOCATION_IMPORT_CONTROL_TRANSFER: UInt = 0x3u

const val IMAGE_FUNCTION_OVERRIDE_INVALID: UInt = 0x0u

const val IMAGE_FUNCTION_OVERRIDE_X64_REL32: UInt = 0x1u

const val IMAGE_FUNCTION_OVERRIDE_ARM64_BRANCH26: UInt = 0x2u

const val IMAGE_FUNCTION_OVERRIDE_ARM64_THUNK: UInt = 0x3u

const val IMAGE_HOT_PATCH_INFO_FLAG_PATCHORDERCRITICAL: UInt = 0x1u

const val IMAGE_HOT_PATCH_INFO_FLAG_HOTSWAP: UInt = 0x2u

const val IMAGE_HOT_PATCH_BASE_OBLIGATORY: UInt = 0x1u

const val IMAGE_HOT_PATCH_BASE_CAN_ROLL_BACK: UInt = 0x2u

const val IMAGE_HOT_PATCH_BASE_MACHINE_I386: UInt = 0x4u

const val IMAGE_HOT_PATCH_BASE_MACHINE_ARM64: UInt = 0x8u

const val IMAGE_HOT_PATCH_BASE_MACHINE_AMD64: UInt = 0x10u

const val IMAGE_HOT_PATCH_CHUNK_INVERSE: UInt = 0x80000000u

const val IMAGE_HOT_PATCH_CHUNK_OBLIGATORY: UInt = 0x40000000u

const val IMAGE_HOT_PATCH_CHUNK_RESERVED: UInt = 0x3ff03000u

const val IMAGE_HOT_PATCH_CHUNK_TYPE: UInt = 0xfc000u

const val IMAGE_HOT_PATCH_CHUNK_SOURCE_RVA: UInt = 0x8000u

const val IMAGE_HOT_PATCH_CHUNK_TARGET_RVA: UInt = 0x4000u

const val IMAGE_HOT_PATCH_CHUNK_SIZE: UInt = 0xfffu

const val IMAGE_HOT_PATCH_NONE: UInt = 0x0u

const val IMAGE_HOT_PATCH_FUNCTION: UInt = 0x1c000u

const val IMAGE_HOT_PATCH_ABSOLUTE: UInt = 0x2c000u

const val IMAGE_HOT_PATCH_REL32: UInt = 0x3c000u

const val IMAGE_HOT_PATCH_CALL_TARGET: UInt = 0x44000u

const val IMAGE_HOT_PATCH_INDIRECT: UInt = 0x5c000u

const val IMAGE_HOT_PATCH_NO_CALL_TARGET: UInt = 0x64000u

const val IMAGE_HOT_PATCH_DYNAMIC_VALUE: UInt = 0x78000u

const val IMAGE_HOTSWAP_ENDPOINT_TABLE_SECTION: String = ".shsept"

const val IMAGE_HOTSWAP_ENDPOINT_INFO_V2: UInt = 0x2u

const val IMAGE_GUARD_CF_INSTRUMENTED: UInt = 0x100u

const val IMAGE_GUARD_CFW_INSTRUMENTED: UInt = 0x200u

const val IMAGE_GUARD_CF_FUNCTION_TABLE_PRESENT: UInt = 0x400u

const val IMAGE_GUARD_SECURITY_COOKIE_UNUSED: UInt = 0x800u

const val IMAGE_GUARD_PROTECT_DELAYLOAD_IAT: UInt = 0x1000u

const val IMAGE_GUARD_DELAYLOAD_IAT_IN_ITS_OWN_SECTION: UInt = 0x2000u

const val IMAGE_GUARD_CF_EXPORT_SUPPRESSION_INFO_PRESENT: UInt = 0x4000u

const val IMAGE_GUARD_CF_ENABLE_EXPORT_SUPPRESSION: UInt = 0x8000u

const val IMAGE_GUARD_CF_LONGJUMP_TABLE_PRESENT: UInt = 0x10000u

const val IMAGE_GUARD_RF_INSTRUMENTED: UInt = 0x20000u

const val IMAGE_GUARD_RF_ENABLE: UInt = 0x40000u

const val IMAGE_GUARD_RF_STRICT: UInt = 0x80000u

const val IMAGE_GUARD_RETPOLINE_PRESENT: UInt = 0x100000u

const val IMAGE_GUARD_EH_CONTINUATION_TABLE_PRESENT: UInt = 0x400000u

const val IMAGE_GUARD_XFG_ENABLED: UInt = 0x800000u

const val IMAGE_GUARD_CASTGUARD_PRESENT: UInt = 0x1000000u

const val IMAGE_GUARD_MEMCPY_PRESENT: UInt = 0x2000000u

const val IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_MASK: UInt = 0xf0000000u

const val IMAGE_GUARD_CF_FUNCTION_TABLE_SIZE_SHIFT: UInt = 0x1cu

const val IMAGE_GUARD_FLAG_FID_SUPPRESSED: UInt = 0x1u

const val IMAGE_GUARD_FLAG_EXPORT_SUPPRESSED: UInt = 0x2u

const val IMAGE_GUARD_FLAG_FID_LANGEXCPTHANDLER: UInt = 0x4u

const val IMAGE_GUARD_FLAG_FID_XFG: UInt = 0x8u

const val IMAGE_ENCLAVE_LONG_ID_LENGTH: UInt = 0x20u

const val IMAGE_ENCLAVE_SHORT_ID_LENGTH: UInt = 0x10u

const val IMAGE_ENCLAVE_POLICY_DEBUGGABLE: UInt = 0x1u

const val IMAGE_ENCLAVE_POLICY_STRICT_MEMORY: UInt = 0x2u

const val IMAGE_ENCLAVE_FLAG_PRIMARY_IMAGE: UInt = 0x1u

const val IMAGE_ENCLAVE_IMPORT_MATCH_NONE: UInt = 0x0u

const val IMAGE_ENCLAVE_IMPORT_MATCH_UNIQUE_ID: UInt = 0x1u

const val IMAGE_ENCLAVE_IMPORT_MATCH_AUTHOR_ID: UInt = 0x2u

const val IMAGE_ENCLAVE_IMPORT_MATCH_FAMILY_ID: UInt = 0x3u

const val IMAGE_ENCLAVE_IMPORT_MATCH_IMAGE_ID: UInt = 0x4u

const val IMAGE_DEBUG_TYPE_OMAP_TO_SRC: UInt = 0x7u

const val IMAGE_DEBUG_TYPE_OMAP_FROM_SRC: UInt = 0x8u

const val IMAGE_DEBUG_TYPE_RESERVED10: UInt = 0xau

const val IMAGE_DEBUG_TYPE_BBT: UInt = 0xau

const val IMAGE_DEBUG_TYPE_CLSID: UInt = 0xbu

const val IMAGE_DEBUG_TYPE_VC_FEATURE: UInt = 0xcu

const val IMAGE_DEBUG_TYPE_POGO: UInt = 0xdu

const val IMAGE_DEBUG_TYPE_ILTCG: UInt = 0xeu

const val IMAGE_DEBUG_TYPE_MPX: UInt = 0xfu

const val IMAGE_DEBUG_TYPE_REPRO: UInt = 0x10u

const val IMAGE_DEBUG_TYPE_SPGO: UInt = 0x12u

const val IMAGE_DEBUG_TYPE_EX_DLLCHARACTERISTICS: UInt = 0x14u

const val FRAME_FPO: UInt = 0x0u

const val FRAME_TRAP: UInt = 0x1u

const val FRAME_TSS: UInt = 0x2u

const val FRAME_NONFPO: UInt = 0x3u

const val SIZEOF_RFPO_DATA: UInt = 0x10u

const val IMAGE_DEBUG_MISC_EXENAME: UInt = 0x1u

const val IMAGE_SEPARATE_DEBUG_SIGNATURE: UInt = 0x4944u

const val NON_PAGED_DEBUG_SIGNATURE: UInt = 0x494eu

const val IMAGE_SEPARATE_DEBUG_FLAGS_MASK: UInt = 0x8000u

const val IMAGE_SEPARATE_DEBUG_MISMATCH: UInt = 0x8000u

const val IMPORT_OBJECT_HDR_SIG2: UInt = 0xffffu

const val UNWIND_HISTORY_TABLE_SIZE: UInt = 0xcu

const val FAST_FAIL_LEGACY_GS_VIOLATION: UInt = 0x0u

const val FAST_FAIL_VTGUARD_CHECK_FAILURE: UInt = 0x1u

const val FAST_FAIL_STACK_COOKIE_CHECK_FAILURE: UInt = 0x2u

const val FAST_FAIL_CORRUPT_LIST_ENTRY: UInt = 0x3u

const val FAST_FAIL_INCORRECT_STACK: UInt = 0x4u

const val FAST_FAIL_INVALID_ARG: UInt = 0x5u

const val FAST_FAIL_GS_COOKIE_INIT: UInt = 0x6u

const val FAST_FAIL_FATAL_APP_EXIT: UInt = 0x7u

const val FAST_FAIL_RANGE_CHECK_FAILURE: UInt = 0x8u

const val FAST_FAIL_UNSAFE_REGISTRY_ACCESS: UInt = 0x9u

const val FAST_FAIL_GUARD_ICALL_CHECK_FAILURE: UInt = 0xau

const val FAST_FAIL_GUARD_WRITE_CHECK_FAILURE: UInt = 0xbu

const val FAST_FAIL_INVALID_FIBER_SWITCH: UInt = 0xcu

const val FAST_FAIL_INVALID_SET_OF_CONTEXT: UInt = 0xdu

const val FAST_FAIL_INVALID_REFERENCE_COUNT: UInt = 0xeu

const val FAST_FAIL_INVALID_JUMP_BUFFER: UInt = 0x12u

const val FAST_FAIL_MRDATA_MODIFIED: UInt = 0x13u

const val FAST_FAIL_CERTIFICATION_FAILURE: UInt = 0x14u

const val FAST_FAIL_INVALID_EXCEPTION_CHAIN: UInt = 0x15u

const val FAST_FAIL_CRYPTO_LIBRARY: UInt = 0x16u

const val FAST_FAIL_INVALID_CALL_IN_DLL_CALLOUT: UInt = 0x17u

const val FAST_FAIL_INVALID_IMAGE_BASE: UInt = 0x18u

const val FAST_FAIL_DLOAD_PROTECTION_FAILURE: UInt = 0x19u

const val FAST_FAIL_UNSAFE_EXTENSION_CALL: UInt = 0x1au

const val FAST_FAIL_DEPRECATED_SERVICE_INVOKED: UInt = 0x1bu

const val FAST_FAIL_INVALID_BUFFER_ACCESS: UInt = 0x1cu

const val FAST_FAIL_INVALID_BALANCED_TREE: UInt = 0x1du

const val FAST_FAIL_INVALID_NEXT_THREAD: UInt = 0x1eu

const val FAST_FAIL_GUARD_ICALL_CHECK_SUPPRESSED: UInt = 0x1fu

const val FAST_FAIL_APCS_DISABLED: UInt = 0x20u

const val FAST_FAIL_INVALID_IDLE_STATE: UInt = 0x21u

const val FAST_FAIL_MRDATA_PROTECTION_FAILURE: UInt = 0x22u

const val FAST_FAIL_UNEXPECTED_HEAP_EXCEPTION: UInt = 0x23u

const val FAST_FAIL_INVALID_LOCK_STATE: UInt = 0x24u

const val FAST_FAIL_GUARD_JUMPTABLE: UInt = 0x25u

const val FAST_FAIL_INVALID_LONGJUMP_TARGET: UInt = 0x26u

const val FAST_FAIL_INVALID_DISPATCH_CONTEXT: UInt = 0x27u

const val FAST_FAIL_INVALID_THREAD: UInt = 0x28u

const val FAST_FAIL_INVALID_SYSCALL_NUMBER: UInt = 0x29u

const val FAST_FAIL_INVALID_FILE_OPERATION: UInt = 0x2au

const val FAST_FAIL_LPAC_ACCESS_DENIED: UInt = 0x2bu

const val FAST_FAIL_GUARD_SS_FAILURE: UInt = 0x2cu

const val FAST_FAIL_LOADER_CONTINUITY_FAILURE: UInt = 0x2du

const val FAST_FAIL_GUARD_EXPORT_SUPPRESSION_FAILURE: UInt = 0x2eu

const val FAST_FAIL_INVALID_CONTROL_STACK: UInt = 0x2fu

const val FAST_FAIL_SET_CONTEXT_DENIED: UInt = 0x30u

const val FAST_FAIL_INVALID_IAT: UInt = 0x31u

const val FAST_FAIL_HEAP_METADATA_CORRUPTION: UInt = 0x32u

const val FAST_FAIL_PAYLOAD_RESTRICTION_VIOLATION: UInt = 0x33u

const val FAST_FAIL_LOW_LABEL_ACCESS_DENIED: UInt = 0x34u

const val FAST_FAIL_ENCLAVE_CALL_FAILURE: UInt = 0x35u

const val FAST_FAIL_UNHANDLED_LSS_EXCEPTON: UInt = 0x36u

const val FAST_FAIL_ADMINLESS_ACCESS_DENIED: UInt = 0x37u

const val FAST_FAIL_UNEXPECTED_CALL: UInt = 0x38u

const val FAST_FAIL_CONTROL_INVALID_RETURN_ADDRESS: UInt = 0x39u

const val FAST_FAIL_UNEXPECTED_HOST_BEHAVIOR: UInt = 0x3au

const val FAST_FAIL_FLAGS_CORRUPTION: UInt = 0x3bu

const val FAST_FAIL_VEH_CORRUPTION: UInt = 0x3cu

const val FAST_FAIL_ETW_CORRUPTION: UInt = 0x3du

const val FAST_FAIL_RIO_ABORT: UInt = 0x3eu

const val FAST_FAIL_INVALID_PFN: UInt = 0x3fu

const val FAST_FAIL_GUARD_ICALL_CHECK_FAILURE_XFG: UInt = 0x40u

const val FAST_FAIL_CAST_GUARD: UInt = 0x41u

const val FAST_FAIL_HOST_VISIBILITY_CHANGE: UInt = 0x42u

const val FAST_FAIL_KERNEL_CET_SHADOW_STACK_ASSIST: UInt = 0x43u

const val FAST_FAIL_PATCH_CALLBACK_FAILED: UInt = 0x44u

const val FAST_FAIL_NTDLL_PATCH_FAILED: UInt = 0x45u

const val FAST_FAIL_INVALID_FLS_DATA: UInt = 0x46u

const val FAST_FAIL_ASAN_ERROR: UInt = 0x47u

const val FAST_FAIL_CLR_EXCEPTION_AOT: UInt = 0x48u

const val FAST_FAIL_POINTER_AUTH_INVALID_RETURN_ADDRESS: UInt = 0x49u

const val FAST_FAIL_INVALID_THREAD_STATE: UInt = 0x4au

const val FAST_FAIL_CORRUPT_WOW64_STATE: UInt = 0x4bu

const val FAST_FAIL_INVALID_EXTENDED_STATE: UInt = 0x4cu

const val FAST_FAIL_KERNEL_POINTER_EXPECTED: UInt = 0x4du

const val FAST_FAIL_INVALID_SME_STATE: UInt = 0x4eu

const val FAST_FAIL_INVALID_FAST_FAIL_CODE: UInt = 0xffffffffu

const val IS_TEXT_UNICODE_DBCS_LEADBYTE: UInt = 0x400u

const val IS_TEXT_UNICODE_UTF8: UInt = 0x800u

const val COMPRESSION_ENGINE_STANDARD: UInt = 0x0u

const val COMPRESSION_ENGINE_MAXIMUM: UInt = 0x100u

const val COMPRESSION_ENGINE_HIBER: UInt = 0x200u

const val SEF_AI_USE_EXTRA_PARAMS: UInt = 0x800u

const val SEF_FORCE_USER_MODE: UInt = 0x2000u

const val SEF_NORMALIZE_OUTPUT_DESCRIPTOR: UInt = 0x4000u

const val MESSAGE_RESOURCE_UNICODE: UInt = 0x1u

const val MESSAGE_RESOURCE_UTF8: UInt = 0x2u

const val VER_EQUAL: UInt = 0x1u

const val VER_GREATER: UInt = 0x2u

const val VER_GREATER_EQUAL: UInt = 0x3u

const val VER_LESS: UInt = 0x4u

const val VER_LESS_EQUAL: UInt = 0x5u

const val VER_AND: UInt = 0x6u

const val VER_OR: UInt = 0x7u

const val VER_CONDITION_MASK: UInt = 0x7u

const val VER_NUM_BITS_PER_CONDITION_MASK: UInt = 0x3u

const val VER_NT_WORKSTATION: UInt = 0x1u

const val VER_NT_DOMAIN_CONTROLLER: UInt = 0x2u

const val VER_NT_SERVER: UInt = 0x3u

const val RTL_UMS_VERSION: UInt = 0x100u

const val VRL_PREDEFINED_CLASS_BEGIN: UInt = 0x1u

const val VRL_CUSTOM_CLASS_BEGIN: UInt = 0x100u

const val VRL_ENABLE_KERNEL_BREAKS: UInt = 0x80000000u

const val CTMF_INCLUDE_APPCONTAINER: UInt = 0x1u

const val CTMF_INCLUDE_LPAC: UInt = 0x2u

const val FLUSH_NV_MEMORY_IN_FLAG_NO_DRAIN: UInt = 0x1u

const val WRITE_NV_MEMORY_FLAG_FLUSH: UInt = 0x1u

const val WRITE_NV_MEMORY_FLAG_NON_TEMPORAL: UInt = 0x2u

const val WRITE_NV_MEMORY_FLAG_NO_DRAIN: UInt = 0x100u

const val FILL_NV_MEMORY_FLAG_FLUSH: UInt = 0x1u

const val FILL_NV_MEMORY_FLAG_NON_TEMPORAL: UInt = 0x2u

const val FILL_NV_MEMORY_FLAG_NO_DRAIN: UInt = 0x100u

const val IMAGE_POLICY_METADATA_VERSION: UInt = 0x1u

const val IMAGE_POLICY_SECTION_NAME: String = ".tPolicy"

const val RTL_VIRTUAL_UNWIND2_VALIDATE_PAC: UInt = 0x1u

const val HEAP_OPTIMIZE_RESOURCES_CURRENT_VERSION: UInt = 0x1u

const val HEAP_MEMORY_USAGE_INFO_CURRENT_VERSION: UInt = 0x1u

const val WT_EXECUTEINUITHREAD: UInt = 0x2u

const val WT_EXECUTEINPERSISTENTIOTHREAD: UInt = 0x40u

const val WT_EXECUTEINLONGTHREAD: UInt = 0x10u

const val WT_EXECUTEDELETEWAIT: UInt = 0x8u

const val ACTIVATION_CONTEXT_PATH_TYPE_NONE: UInt = 0x1u

const val ACTIVATION_CONTEXT_PATH_TYPE_WIN32_FILE: UInt = 0x2u

const val ACTIVATION_CONTEXT_PATH_TYPE_URL: UInt = 0x3u

const val ACTIVATION_CONTEXT_PATH_TYPE_ASSEMBLYREF: UInt = 0x4u

const val CREATE_BOUNDARY_DESCRIPTOR_ADD_APPCONTAINER_SID: UInt = 0x1u

const val PERFORMANCE_DATA_VERSION: UInt = 0x1u

const val READ_THREAD_PROFILING_FLAG_DISPATCHING: UInt = 0x1u

const val READ_THREAD_PROFILING_FLAG_HARDWARE_COUNTERS: UInt = 0x2u

const val UNIFIEDBUILDREVISION_KEY: String = "\\Registry\\Machine\\Software\\Microsoft\\Windows NT\\CurrentVersion"

const val UNIFIEDBUILDREVISION_VALUE: String = "UBR"

const val UNIFIEDBUILDREVISION_MIN: UInt = 0x0u

const val DEVICEFAMILYDEVICEFORM_KEY: String = "\\Registry\\Machine\\Software\\Microsoft\\Windows NT\\CurrentVersion\\OEM"

const val DEVICEFAMILYDEVICEFORM_VALUE: String = "DeviceForm"

const val DLL_PROCESS_ATTACH: UInt = 0x1u

const val DLL_THREAD_ATTACH: UInt = 0x2u

const val DLL_THREAD_DETACH: UInt = 0x3u

const val DLL_PROCESS_DETACH: UInt = 0x0u

const val EVENTLOG_START_PAIRED_EVENT: UInt = 0x1u

const val EVENTLOG_END_PAIRED_EVENT: UInt = 0x2u

const val EVENTLOG_END_ALL_PAIRED_EVENTS: UInt = 0x4u

const val EVENTLOG_PAIRED_EVENT_ACTIVE: UInt = 0x8u

const val EVENTLOG_PAIRED_EVENT_INACTIVE: UInt = 0x10u

const val MAXLOGICALLOGNAMESIZE: UInt = 0x100u

const val REG_REFRESH_HIVE: Int = 2

const val REG_NO_LAZY_FLUSH: Int = 4

const val REG_APP_HIVE: Int = 16

const val REG_PROCESS_PRIVATE: Int = 32

const val REG_START_JOURNAL: Int = 64

const val REG_HIVE_EXACT_FILE_GROWTH: Int = 128

const val REG_HIVE_NO_RM: Int = 256

const val REG_HIVE_SINGLE_LOG: Int = 512

const val REG_BOOT_HIVE: Int = 1024

const val REG_LOAD_HIVE_OPEN_HANDLE: Int = 2048

const val REG_FLUSH_HIVE_FILE_GROWTH: Int = 4096

const val REG_OPEN_READ_ONLY: Int = 8192

const val REG_IMMUTABLE: Int = 16384

const val REG_NO_IMPERSONATION_FALLBACK: Int = 32768

const val REG_APP_HIVE_OPEN_READ_ONLY: Int = 8192

const val REG_FORCE_UNLOAD: UInt = 0x1u

const val REG_UNLOAD_LEGAL_FLAGS: UInt = 0x1u

const val SERVICE_USER_SERVICE: UInt = 0x40u

const val SERVICE_USERSERVICE_INSTANCE: UInt = 0x80u

const val SERVICE_INTERACTIVE_PROCESS: UInt = 0x100u

const val SERVICE_PKG_SERVICE: UInt = 0x200u

const val CM_SERVICE_NETWORK_BOOT_LOAD: UInt = 0x1u

const val CM_SERVICE_VIRTUAL_DISK_BOOT_LOAD: UInt = 0x2u

const val CM_SERVICE_USB_DISK_BOOT_LOAD: UInt = 0x4u

const val CM_SERVICE_SD_DISK_BOOT_LOAD: UInt = 0x8u

const val CM_SERVICE_USB3_DISK_BOOT_LOAD: UInt = 0x10u

const val CM_SERVICE_MEASURED_BOOT_LOAD: UInt = 0x20u

const val CM_SERVICE_VERIFIER_BOOT_LOAD: UInt = 0x40u

const val CM_SERVICE_WINPE_BOOT_LOAD: UInt = 0x80u

const val CM_SERVICE_RAM_DISK_BOOT_LOAD: UInt = 0x100u

const val TAPE_PSEUDO_LOGICAL_POSITION: Int = 2

const val TAPE_PSEUDO_LOGICAL_BLOCK: Int = 3

const val TAPE_DRIVE_FIXED: UInt = 0x1u

const val TAPE_DRIVE_SELECT: UInt = 0x2u

const val TAPE_DRIVE_INITIATOR: UInt = 0x4u

const val TAPE_DRIVE_ERASE_SHORT: UInt = 0x10u

const val TAPE_DRIVE_ERASE_LONG: UInt = 0x20u

const val TAPE_DRIVE_ERASE_BOP_ONLY: UInt = 0x40u

const val TAPE_DRIVE_ERASE_IMMEDIATE: UInt = 0x80u

const val TAPE_DRIVE_TAPE_CAPACITY: UInt = 0x100u

const val TAPE_DRIVE_TAPE_REMAINING: UInt = 0x200u

const val TAPE_DRIVE_FIXED_BLOCK: UInt = 0x400u

const val TAPE_DRIVE_VARIABLE_BLOCK: UInt = 0x800u

const val TAPE_DRIVE_WRITE_PROTECT: UInt = 0x1000u

const val TAPE_DRIVE_EOT_WZ_SIZE: UInt = 0x2000u

const val TAPE_DRIVE_ECC: UInt = 0x10000u

const val TAPE_DRIVE_COMPRESSION: UInt = 0x20000u

const val TAPE_DRIVE_PADDING: UInt = 0x40000u

const val TAPE_DRIVE_REPORT_SMKS: UInt = 0x80000u

const val TAPE_DRIVE_GET_ABSOLUTE_BLK: UInt = 0x100000u

const val TAPE_DRIVE_GET_LOGICAL_BLK: UInt = 0x200000u

const val TAPE_DRIVE_SET_EOT_WZ_SIZE: UInt = 0x400000u

const val TAPE_DRIVE_EJECT_MEDIA: UInt = 0x1000000u

const val TAPE_DRIVE_CLEAN_REQUESTS: UInt = 0x2000000u

const val TAPE_DRIVE_SET_CMP_BOP_ONLY: UInt = 0x4000000u

const val TAPE_DRIVE_RESERVED_BIT: UInt = 0x80000000u

const val TAPE_DRIVE_FORMAT: UInt = 0xa0000000u

const val TAPE_DRIVE_FORMAT_IMMEDIATE: UInt = 0xc0000000u

const val TAPE_DRIVE_HIGH_FEATURES: UInt = 0x80000000u

const val TAPE_QUERY_DRIVE_PARAMETERS: Int = 0

const val TAPE_QUERY_MEDIA_CAPACITY: Int = 1

const val TAPE_CHECK_FOR_DRIVE_PROBLEM: Int = 2

const val TAPE_QUERY_IO_ERROR_DATA: Int = 3

const val TAPE_QUERY_DEVICE_ERROR_DATA: Int = 4

const val TRANSACTIONMANAGER_QUERY_INFORMATION: UInt = 0x1u

const val TRANSACTIONMANAGER_SET_INFORMATION: UInt = 0x2u

const val TRANSACTIONMANAGER_RECOVER: UInt = 0x4u

const val TRANSACTIONMANAGER_RENAME: UInt = 0x8u

const val TRANSACTIONMANAGER_CREATE_RM: UInt = 0x10u

const val TRANSACTIONMANAGER_BIND_TRANSACTION: UInt = 0x20u

const val TRANSACTION_QUERY_INFORMATION: UInt = 0x1u

const val TRANSACTION_SET_INFORMATION: UInt = 0x2u

const val TRANSACTION_ENLIST: UInt = 0x4u

const val TRANSACTION_COMMIT: UInt = 0x8u

const val TRANSACTION_ROLLBACK: UInt = 0x10u

const val TRANSACTION_PROPAGATE: UInt = 0x20u

const val TRANSACTION_RIGHT_RESERVED1: UInt = 0x40u

const val RESOURCEMANAGER_QUERY_INFORMATION: UInt = 0x1u

const val RESOURCEMANAGER_SET_INFORMATION: UInt = 0x2u

const val RESOURCEMANAGER_RECOVER: UInt = 0x4u

const val RESOURCEMANAGER_ENLIST: UInt = 0x8u

const val RESOURCEMANAGER_GET_NOTIFICATION: UInt = 0x10u

const val RESOURCEMANAGER_REGISTER_PROTOCOL: UInt = 0x20u

const val RESOURCEMANAGER_COMPLETE_PROPAGATION: UInt = 0x40u

const val ENLISTMENT_QUERY_INFORMATION: UInt = 0x1u

const val ENLISTMENT_SET_INFORMATION: UInt = 0x2u

const val ENLISTMENT_RECOVER: UInt = 0x4u

const val ENLISTMENT_SUBORDINATE_RIGHTS: UInt = 0x8u

const val ENLISTMENT_SUPERIOR_RIGHTS: UInt = 0x10u

const val PcTeb: UInt = 0x18u

const val ACTIVATION_CONTEXT_SECTION_ASSEMBLY_INFORMATION: UInt = 0x1u

const val ACTIVATION_CONTEXT_SECTION_DLL_REDIRECTION: UInt = 0x2u

const val ACTIVATION_CONTEXT_SECTION_WINDOW_CLASS_REDIRECTION: UInt = 0x3u

const val ACTIVATION_CONTEXT_SECTION_COM_SERVER_REDIRECTION: UInt = 0x4u

const val ACTIVATION_CONTEXT_SECTION_COM_INTERFACE_REDIRECTION: UInt = 0x5u

const val ACTIVATION_CONTEXT_SECTION_COM_TYPE_LIBRARY_REDIRECTION: UInt = 0x6u

const val ACTIVATION_CONTEXT_SECTION_COM_PROGID_REDIRECTION: UInt = 0x7u

const val ACTIVATION_CONTEXT_SECTION_GLOBAL_OBJECT_RENAME_TABLE: UInt = 0x8u

const val ACTIVATION_CONTEXT_SECTION_CLR_SURROGATES: UInt = 0x9u

const val ACTIVATION_CONTEXT_SECTION_APPLICATION_SETTINGS: UInt = 0xau

const val ACTIVATION_CONTEXT_SECTION_COMPATIBILITY_INFO: UInt = 0xbu

const val ACTIVATION_CONTEXT_SECTION_WINRT_ACTIVATABLE_CLASSES: UInt = 0xcu

const val ROT_COMPARE_MAX: UInt = 0x800u

const val WDT_INPROC_CALL: UInt = 0x48746457u

const val WDT_REMOTE_CALL: UInt = 0x52746457u

const val WDT_INPROC64_CALL: UInt = 0x50746457u

const val DECIMAL_NEG: UByte = 128u

const val PROCESS_HEAP_REGION: UInt = 0x1u

const val PROCESS_HEAP_UNCOMMITTED_RANGE: UInt = 0x2u

const val PROCESS_HEAP_ENTRY_BUSY: UInt = 0x4u

const val PROCESS_HEAP_SEG_ALLOC: UInt = 0x8u

const val PROCESS_HEAP_ENTRY_MOVEABLE: UInt = 0x10u

const val PROCESS_HEAP_ENTRY_DDESHARE: UInt = 0x20u

const val LMEM_NOCOMPACT: UInt = 0x10u

const val LMEM_NODISCARD: UInt = 0x20u

const val LMEM_MODIFY: UInt = 0x80u

const val LMEM_DISCARDABLE: UInt = 0xf00u

const val LMEM_VALID_FLAGS: UInt = 0xf72u

const val LMEM_INVALID_HANDLE: UInt = 0x8000u

const val LMEM_DISCARDED: UInt = 0x4000u

const val LMEM_LOCKCOUNT: UInt = 0xffu

const val NUMA_NO_PREFERRED_NODE: UInt = 0xffffffffu

const val REDBOOK_DIGITAL_AUDIO_EXTRACTION_INFO_VERSION: UInt = 0x1u

fun RtlGetImageFileMachines(DosFileName: CPointer<*>?, MachineTypeFlags: CPointer<*>?): UInt = proc(procs, 0, "ntdll.dll", "RtlGetImageFileMachines").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(DosFileName), address(MachineTypeFlags)).toUInt()

fun RtlGetImageFileMachines(DosFileName: CValuesRef<*>?, MachineTypeFlags: CValuesRef<*>?): UInt = memScoped { RtlGetImageFileMachines(DosFileName?.getPointer(this), MachineTypeFlags?.getPointer(this)) }

typealias CFE_UNDERLINE = UInt

const val CFU_CF1UNDERLINE: UInt = 0xffu

const val CFU_INVERT: UInt = 0xfeu

const val CFU_UNDERLINETHICKLONGDASH: UInt = 0x12u

const val CFU_UNDERLINETHICKDOTTED: UInt = 0x11u

const val CFU_UNDERLINETHICKDASHDOTDOT: UInt = 0x10u

const val CFU_UNDERLINETHICKDASHDOT: UInt = 0xfu

const val CFU_UNDERLINETHICKDASH: UInt = 0xeu

const val CFU_UNDERLINELONGDASH: UInt = 0xdu

const val CFU_UNDERLINEHEAVYWAVE: UInt = 0xcu

const val CFU_UNDERLINEDOUBLEWAVE: UInt = 0xbu

const val CFU_UNDERLINEHAIRLINE: UInt = 0xau

const val CFU_UNDERLINETHICK: UInt = 0x9u

const val CFU_UNDERLINEWAVE: UInt = 0x8u

const val CFU_UNDERLINEDASHDOTDOT: UInt = 0x7u

const val CFU_UNDERLINEDASHDOT: UInt = 0x6u

const val CFU_UNDERLINEDASH: UInt = 0x5u

const val CFU_UNDERLINEDOTTED: UInt = 0x4u

const val CFU_UNDERLINEDOUBLE: UInt = 0x3u

const val CFU_UNDERLINEWORD: UInt = 0x2u

const val CFU_UNDERLINE: UInt = 0x1u

const val CFU_UNDERLINENONE: UInt = 0x0u

class CODE_INTEGRITY_REPORT_GENERATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RecordSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CommitTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class CODE_INTEGRITY_REPORT_RECORD_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RecordSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SipaEventCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CODE_INTEGRITY_RUNTIME_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: RUNTIME_REPORT_HEADER get() = memberAt(0L)
    var CurrentGeneration: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var NumberOfGenerations: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class COMPONENT_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ComponentFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DISPATCHER_CONTEXT_NONVOLREG_ARM64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(152, 8)

        val GpNvRegs: CPointer<ULongVar> get() = arrayMemberAt(0L)
        val FpNvRegs: CPointer<DoubleVar> get() = arrayMemberAt(88L)
    }

    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class DRIVER_INFO_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUInt16: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val InternalName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var ImageHashAlgorithm: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var PublisherThumbprintHashAlgorithm: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var ImageHashOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PublisherThumbprintOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var NumberOfLoadingTimes: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var OemNameSize: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var OemNameOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(52L)
    var Padding: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
}

class DRIVER_RUNTIME_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUInt16: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Header: RUNTIME_REPORT_HEADER get() = memberAt(0L)
    var NumberOfDrivers: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(10L)
    val DriverEntries: CPointer<DRIVER_INFO_ENTRY> get() = arrayMemberAt(12L)
}

typealias ENERGY_SAVER_STATUS = Int

const val ENERGY_SAVER_OFF: Int = 0

const val ENERGY_SAVER_STANDARD: Int = 1

const val ENERGY_SAVER_HIGH_SAVINGS: Int = 2

class ENLISTMENT_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val EnlistmentId: GUID get() = memberAt(0L)
    val TransactionId: GUID get() = memberAt(16L)
    val ResourceManagerId: GUID get() = memberAt(32L)
}

class ENLISTMENT_CRM_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val CrmTransactionManagerId: GUID get() = memberAt(0L)
    val CrmResourceManagerId: GUID get() = memberAt(16L)
    val CrmEnlistmentId: GUID get() = memberAt(32L)
}

typealias ENLISTMENT_INFORMATION_CLASS = Int

const val EnlistmentBasicInformation: Int = 0

const val EnlistmentRecoveryInformation: Int = 1

const val EnlistmentCrmInformation: Int = 2

class FILE_CASE_SENSITIVE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class FILE_NOTIFY_FULL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ReparsePointTag: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EaSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Action: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastModificationTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastChangeTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AllocatedLength: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var FileSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(60L)
    var FileId: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var ParentFileId: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var FileNameLength: UShort
        get() = memberAt<UShortVar>(80L).value
        set(value) {
            memberAt<UShortVar>(80L).value = value
        }
    var FileNameFlags: UByte
        get() = memberAt<UByteVar>(82L).value
        set(value) {
            memberAt<UByteVar>(82L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(83L).value
        set(value) {
            memberAt<UByteVar>(83L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(84L)
}

class FILE_STAT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var FileId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ReparseTag: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var NumberOfLinks: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var EffectiveAccess: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class FILE_STAT_LX_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var FileId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ReparseTag: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var NumberOfLinks: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var EffectiveAccess: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var LxFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var LxUid: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var LxGid: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var LxMode: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var LxDeviceIdMajor: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var LxDeviceIdMinor: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class GDI_NONREMOTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

typealias GESTURECONFIG_FLAGS = UInt

const val GC_ALLGESTURES: UInt = 0x1u

const val GC_ZOOM: UInt = 0x1u

const val GC_PAN: UInt = 0x1u

const val GC_PAN_WITH_SINGLE_FINGER_VERTICALLY: UInt = 0x2u

const val GC_PAN_WITH_SINGLE_FINGER_HORIZONTALLY: UInt = 0x4u

const val GC_PAN_WITH_GUTTER: UInt = 0x8u

const val GC_PAN_WITH_INERTIA: UInt = 0x10u

const val GC_ROTATE: UInt = 0x1u

const val GC_TWOFINGERTAP: UInt = 0x1u

const val GC_PRESSANDTAP: UInt = 0x1u

const val GC_ROLLOVER: UInt = 0x1u

class HEAP_MEMORY_USAGE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var HeapHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var TotalCommittedBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TotalReservedBytes: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class HEAP_MEMORY_USAGE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var EntryCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Entries: CPointer<HEAP_MEMORY_USAGE_ENTRY> get() = arrayMemberAt(16L)
}

class HEAP_OPTIMIZE_RESOURCES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HIBERFILE_BUCKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MaxPhysicalMemory: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val PhysicalMemoryPercent: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

typealias HIBERFILE_BUCKET_SIZE = Int

const val HiberFileBucket1GB: Int = 0

const val HiberFileBucket2GB: Int = 1

const val HiberFileBucket4GB: Int = 2

const val HiberFileBucket8GB: Int = 3

const val HiberFileBucket16GB: Int = 4

const val HiberFileBucket32GB: Int = 5

const val HiberFileBucketUnlimited: Int = 6

const val HiberFileBucketMax: Int = 7

typealias IGP_ID = UInt

const val IGP_GETIMEVERSION: UInt = 0xfffffffcu

const val IGP_PROPERTY: UInt = 0x4u

const val IGP_CONVERSION: UInt = 0x8u

const val IGP_SENTENCE: UInt = 0xcu

const val IGP_UI: UInt = 0x10u

const val IGP_SETCOMPSTR: UInt = 0x14u

const val IGP_SELECT: UInt = 0x18u

class IMAGE_ALPHA64_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var BeginAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var EndAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ExceptionHandler: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var HandlerData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PrologEndAddress: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class IMAGE_ALPHA_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var BeginAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ExceptionHandler: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HandlerData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PrologEndAddress: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IMAGE_ARCHITECTURE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FixupInstRVA: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NewInst: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_ARCHITECTURE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstEntryRVA: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_ARCHIVE_MEMBER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 1)

    val Name: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Date: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val UserID: CPointer<UByteVar> get() = arrayMemberAt(28L)
    val GroupID: CPointer<UByteVar> get() = arrayMemberAt(34L)
    val Mode: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val Size: CPointer<UByteVar> get() = arrayMemberAt(48L)
    val EndHeader: CPointer<UByteVar> get() = arrayMemberAt(58L)
}

class IMAGE_ARM64_RUNTIME_FUNCTION_ENTRY_XDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var HeaderData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class IMAGE_ARM64_RUNTIME_FUNCTION_ENTRY_XDATA_EPILOG_SCOPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var EpilogScopeData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class IMAGE_ARM64_RUNTIME_FUNCTION_ENTRY_XDATA_EXTENDED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ExtendedHeaderData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class IMAGE_ARM_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var UnwindData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var BeginAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class IMAGE_AUX_SYMBOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    class _Sym_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(18, 2)

        class _Misc_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            class _LnSz_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 2)

                var Linenumber: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
                var Size: UShort
                    get() = memberAt<UShortVar>(2L).value
                    set(value) {
                        memberAt<UShortVar>(2L).value = value
                    }
            }

            val LnSz: _LnSz_e__Struct get() = memberAt(0L)
            var TotalSize: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _FcnAry_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 2)

            class _Function_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 2)

                var PointerToLinenumber: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var PointerToNextFunction: UInt
                    get() = memberAt<UIntVar>(4L).value
                    set(value) {
                        memberAt<UIntVar>(4L).value = value
                    }
            }

            class _Array_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 2)

                val Dimension: CPointer<UShortVar> get() = arrayMemberAt(0L)
            }

            val Function: _Function_e__Struct get() = memberAt(0L)
            val Array: _Array_e__Struct get() = memberAt(0L)
        }

        var TagIndex: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Misc: _Misc_e__Union get() = memberAt(4L)
        val FcnAry: _FcnAry_e__Union get() = memberAt(8L)
        var TvIndex: UShort
            get() = memberAt<UShortVar>(16L).value
            set(value) {
                memberAt<UShortVar>(16L).value = value
            }
    }

    class _File_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(18, 1)

        val Name: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    class _Section_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(18, 2)

        var Length: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var NumberOfRelocations: UShort
            get() = memberAt<UShortVar>(4L).value
            set(value) {
                memberAt<UShortVar>(4L).value = value
            }
        var NumberOfLinenumbers: UShort
            get() = memberAt<UShortVar>(6L).value
            set(value) {
                memberAt<UShortVar>(6L).value = value
            }
        var CheckSum: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var Number: Short
            get() = memberAt<ShortVar>(12L).value
            set(value) {
                memberAt<ShortVar>(12L).value = value
            }
        var Selection: UByte
            get() = memberAt<UByteVar>(14L).value
            set(value) {
                memberAt<UByteVar>(14L).value = value
            }
        var bReserved: UByte
            get() = memberAt<UByteVar>(15L).value
            set(value) {
                memberAt<UByteVar>(15L).value = value
            }
        var HighNumber: Short
            get() = memberAt<ShortVar>(16L).value
            set(value) {
                memberAt<ShortVar>(16L).value = value
            }
    }

    class _CRC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(18, 2)

        var crc: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(4L)
    }

    val Sym: _Sym_e__Struct get() = memberAt(0L)
    val File: _File_e__Struct get() = memberAt(0L)
    val Section: _Section_e__Struct get() = memberAt(0L)
    val TokenDef: IMAGE_AUX_SYMBOL_TOKEN_DEF get() = memberAt(0L)
    val CRC: _CRC_e__Struct get() = memberAt(0L)
}

class IMAGE_AUX_SYMBOL_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    class _Sym_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 2)

        var WeakDefaultSymIndex: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var WeakSearchType: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(8L)
    }

    class _File_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 1)

        val Name: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    class _Section_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 2)

        var Length: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var NumberOfRelocations: UShort
            get() = memberAt<UShortVar>(4L).value
            set(value) {
                memberAt<UShortVar>(4L).value = value
            }
        var NumberOfLinenumbers: UShort
            get() = memberAt<UShortVar>(6L).value
            set(value) {
                memberAt<UShortVar>(6L).value = value
            }
        var CheckSum: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var Number: Short
            get() = memberAt<ShortVar>(12L).value
            set(value) {
                memberAt<ShortVar>(12L).value = value
            }
        var Selection: UByte
            get() = memberAt<UByteVar>(14L).value
            set(value) {
                memberAt<UByteVar>(14L).value = value
            }
        var bReserved: UByte
            get() = memberAt<UByteVar>(15L).value
            set(value) {
                memberAt<UByteVar>(15L).value = value
            }
        var HighNumber: Short
            get() = memberAt<ShortVar>(16L).value
            set(value) {
                memberAt<ShortVar>(16L).value = value
            }
        val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(18L)
    }

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 2)

        val TokenDef: IMAGE_AUX_SYMBOL_TOKEN_DEF get() = memberAt(0L)
        val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(18L)
    }

    class _CRC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 2)

        var crc: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(4L)
    }

    val Sym: _Sym_e__Struct get() = memberAt(0L)
    val File: _File_e__Struct get() = memberAt(0L)
    val Section: _Section_e__Struct get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val CRC: _CRC_e__Struct get() = memberAt(0L)
}

class IMAGE_AUX_SYMBOL_TOKEN_DEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var bAuxType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SymbolTableIndex: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

typealias IMAGE_AUX_SYMBOL_TYPE = Int

const val IMAGE_AUX_SYMBOL_TYPE_TOKEN_DEF: Int = 1

class IMAGE_BASE_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var VirtualAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfBlock: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_BDD_DYNAMIC_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Left: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Right: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Value: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_BDD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BDDSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_BOUND_FORWARDER_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OffsetModuleName: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class IMAGE_BOUND_IMPORT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OffsetModuleName: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var NumberOfModuleForwarderRefs: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class IMAGE_CE_RUNTIME_FUNCTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FuncStart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_DEBUG_MISC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var DataType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Unicode: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(9L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class IMAGE_DOS_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 2)

    var e_magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var e_cblp: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var e_cp: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var e_crlc: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var e_cparhdr: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var e_minalloc: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var e_maxalloc: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var e_ss: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var e_sp: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var e_csum: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var e_ip: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var e_cs: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var e_lfarlc: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var e_ovno: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    val e_res: CPointer<UShortVar> get() = arrayMemberAt(28L)
    var e_oemid: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var e_oeminfo: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    val e_res2: CPointer<UShortVar> get() = arrayMemberAt(40L)
    var e_lfanew: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class IMAGE_DYNAMIC_RELOCATION32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Symbol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BaseRelocSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_DYNAMIC_RELOCATION32_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var HeaderSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FixupInfoSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Symbol: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SymbolGroup: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IMAGE_DYNAMIC_RELOCATION64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var Symbol: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BaseRelocSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IMAGE_DYNAMIC_RELOCATION64_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var HeaderSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FixupInfoSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Symbol: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SymbolGroup: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class IMAGE_DYNAMIC_RELOCATION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_EPILOGUE_DYNAMIC_RELOCATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var EpilogueCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EpilogueByteCount: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var BranchDescriptorElementSize: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var BranchDescriptorCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class IMAGE_EXPORT_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Characteristics: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Name: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Base: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumberOfFunctions: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var NumberOfNames: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AddressOfFunctions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var AddressOfNames: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var AddressOfNameOrdinals: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class IMAGE_FILE_MACHINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class IMAGE_FUNCTION_OVERRIDE_DYNAMIC_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var OriginalRva: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BDDOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RvaSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BaseRelocSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class IMAGE_FUNCTION_OVERRIDE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var FuncOverrideSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias IMAGE_HOTSWAP_ARM64_ENDPOINT_INFO_CC_RETURN = Int

const val EndpointReturnTypeNone: Int = 0

const val EndpointReturnTypeX0: Int = 1

const val EndpointReturnTypeX0_X1: Int = 2

const val EndpointReturnTypeX0_X2: Int = 3

const val EndpointReturnTypeX0_X3: Int = 4

const val EndpointReturnTypeQ0: Int = 5

const val EndpointReturnTypeQ0_Q1: Int = 6

const val EndpointReturnTypeQ0_Q2: Int = 7

const val EndpointReturnTypeQ0_Q3: Int = 8

const val EndpointReturnTypeX8: Int = 9

class IMAGE_HOTSWAP_ARM64_ENDPOINT_INFO_ENTRY_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val Common: IMAGE_HOTSWAP_ENDPOINT_INFO_ENTRY_COMMON get() = memberAt(0L)
    var IntArgs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FloatArgs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ArgStackSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ReturnType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val Name: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class IMAGE_HOTSWAP_ENDPOINT_INFO_ENTRY_COMMON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Rva: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NameSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NameOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class IMAGE_HOTSWAP_ENDPOINT_INFO_HEADER_COMMON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMAGE_HOTSWAP_ENDPOINT_INFO_HEADER_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Common: IMAGE_HOTSWAP_ENDPOINT_INFO_HEADER_COMMON get() = memberAt(0L)
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias IMAGE_HOTSWAP_X64_ENDPOINT_INFO_CC_REG = Int

const val EndpointParamRegNone: Int = 0

const val EndpointParamRegRAX: Int = 1

const val EndpointParamRegRCX: Int = 2

const val EndpointParamRegRDX: Int = 3

const val EndpointParamRegR8: Int = 9

const val EndpointParamRegR9: Int = 10

const val EndpointParamRegXMM0: Int = 200

const val EndpointParamRegXMM1: Int = 201

const val EndpointParamRegXMM2: Int = 202

const val EndpointParamRegXMM3: Int = 203

class IMAGE_HOTSWAP_X64_ENDPOINT_INFO_ENTRY_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val Common: IMAGE_HOTSWAP_ENDPOINT_INFO_ENTRY_COMMON get() = memberAt(0L)
    val ArgRegs: CPointer<IntVar> get() = arrayMemberAt(16L)
    var ArgStackSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RetReg: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val Name: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class IMAGE_HOT_PATCH_BASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var SequenceNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OriginalTimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OriginalCheckSum: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CodeIntegrityInfo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CodeIntegritySize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PatchTable: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BufferOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class IMAGE_HOT_PATCH_HASHES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 1)

    val SHA256: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val SHA1: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class IMAGE_HOT_PATCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SequenceNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BaseImageList: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BaseImageCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BufferOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ExtraPatchSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MinSequenceNumber: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class IMAGE_HOT_PATCH_MACHINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class IMAGE_IMPORT_BY_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Hint: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Name: CPointer<ByteVar> get() = arrayMemberAt(2L)
}

class IMAGE_IMPORT_CONTROL_TRANSFER_ARM64_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class IMAGE_IMPORT_CONTROL_TRANSFER_DYNAMIC_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class IMAGE_IMPORT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var Characteristics: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OriginalFirstThunk: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ForwarderChain: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Name: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FirstThunk: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IMAGE_INDIR_CONTROL_TRANSFER_DYNAMIC_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class IMAGE_LINENUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    class _Type_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var SymbolTableIndex: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var VirtualAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Type: _Type_e__Union get() = memberAt(0L)
    var Linenumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class IMAGE_OS2_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 2)

    var ne_magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ne_ver: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var ne_rev: Byte
        get() = memberAt<ByteVar>(3L).value
        set(value) {
            memberAt<ByteVar>(3L).value = value
        }
    var ne_enttab: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ne_cbenttab: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ne_crc: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ne_flags: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var ne_autodata: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var ne_heap: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var ne_stack: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var ne_csip: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ne_sssp: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ne_cseg: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var ne_cmod: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var ne_cbnrestab: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var ne_segtab: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var ne_rsrctab: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var ne_restab: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var ne_modtab: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var ne_imptab: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var ne_nrestab: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ne_cmovent: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var ne_align: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var ne_cres: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var ne_exetyp: UByte
        get() = memberAt<UByteVar>(54L).value
        set(value) {
            memberAt<UByteVar>(54L).value = value
        }
    var ne_flagsothers: UByte
        get() = memberAt<UByteVar>(55L).value
        set(value) {
            memberAt<UByteVar>(55L).value = value
        }
    var ne_pretthunks: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var ne_psegrefbytes: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var ne_swaparea: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var ne_expver: UShort
        get() = memberAt<UShortVar>(62L).value
        set(value) {
            memberAt<UShortVar>(62L).value = value
        }
}

class IMAGE_POLICY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var None: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var BoolValue: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Int8Value: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
        var UInt8Value: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Int16Value: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var UInt16Value: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Int32Value: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var UInt32Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Int64Value: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var UInt64Value: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var AnsiStringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var UnicodeStringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PolicyId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

typealias IMAGE_POLICY_ENTRY_TYPE = Int

const val ImagePolicyEntryTypeNone: Int = 0

const val ImagePolicyEntryTypeBool: Int = 1

const val ImagePolicyEntryTypeInt8: Int = 2

const val ImagePolicyEntryTypeUInt8: Int = 3

const val ImagePolicyEntryTypeInt16: Int = 4

const val ImagePolicyEntryTypeUInt16: Int = 5

const val ImagePolicyEntryTypeInt32: Int = 6

const val ImagePolicyEntryTypeUInt32: Int = 7

const val ImagePolicyEntryTypeInt64: Int = 8

const val ImagePolicyEntryTypeUInt64: Int = 9

const val ImagePolicyEntryTypeAnsiString: Int = 10

const val ImagePolicyEntryTypeUnicodeString: Int = 11

const val ImagePolicyEntryTypeOverride: Int = 12

const val ImagePolicyEntryTypeMaximum: Int = 13

typealias IMAGE_POLICY_ID = Int

const val ImagePolicyIdNone: Int = 0

const val ImagePolicyIdEtw: Int = 1

const val ImagePolicyIdDebug: Int = 2

const val ImagePolicyIdCrashDump: Int = 3

const val ImagePolicyIdCrashDumpKey: Int = 4

const val ImagePolicyIdCrashDumpKeyGuid: Int = 5

const val ImagePolicyIdParentSd: Int = 6

const val ImagePolicyIdParentSdRev: Int = 7

const val ImagePolicyIdSvn: Int = 8

const val ImagePolicyIdDeviceId: Int = 9

const val ImagePolicyIdCapability: Int = 10

const val ImagePolicyIdScenarioId: Int = 11

const val ImagePolicyIdCapabilityOverridable: Int = 12

const val ImagePolicyIdTrustletIdOverridable: Int = 13

const val ImagePolicyIdMaximum: Int = 14

class IMAGE_POLICY_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var ApplicationId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Policies: CPointer<IMAGE_POLICY_ENTRY> get() = arrayMemberAt(16L)
}

class IMAGE_PROLOGUE_DYNAMIC_RELOCATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var PrologueByteCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class IMAGE_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var VirtualAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var RelocCount: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var SymbolTableIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class IMAGE_RESOURCE_DATA_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var OffsetToData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CodePage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class IMAGE_RESOURCE_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Characteristics: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var NumberOfNamedEntries: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var NumberOfIdEntries: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class IMAGE_RESOURCE_DIRECTORY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Name: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Id: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var OffsetToData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(4L)
}

class IMAGE_RESOURCE_DIRECTORY_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val NameString: CPointer<ByteVar> get() = arrayMemberAt(2L)
}

class IMAGE_RESOURCE_DIR_STRING_U(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val NameString: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class IMAGE_SEPARATE_DEBUG_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var Signature: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Characteristics: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ImageBase: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var NumberOfSections: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ExportedNamesSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DebugDirectorySize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SectionAlignment: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(40L)
}

class IMAGE_SWITCHTABLE_BRANCH_DYNAMIC_RELOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class IMAGE_SYMBOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    class _N_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 2)

        class _Name_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 2)

            var Short: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Long: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val ShortName: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Name: _Name_e__Struct get() = memberAt(0L)
        val LongName: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    val N: _N_e__Union get() = memberAt(0L)
    var Value: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SectionNumber: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var StorageClass: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var NumberOfAuxSymbols: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class IMAGE_SYMBOL_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    class _N_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 2)

        class _Name_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 2)

            var Short: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Long: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val ShortName: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Name: _Name_e__Struct get() = memberAt(0L)
        val LongName: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    val N: _N_e__Union get() = memberAt(0L)
    var Value: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SectionNumber: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var StorageClass: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var NumberOfAuxSymbols: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
}

class IMAGE_TLS_DIRECTORY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Characteristics: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var StartAddressOfRawData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndAddressOfRawData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AddressOfIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AddressOfCallBacks: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SizeOfZeroFill: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class IMAGE_TLS_DIRECTORY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Characteristics: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var StartAddressOfRawData: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var EndAddressOfRawData: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var AddressOfIndex: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var AddressOfCallBacks: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SizeOfZeroFill: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(36L)
}

class IMAGE_VXD_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 2)

    var e32_magic: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var e32_border: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var e32_worder: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var e32_level: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var e32_cpu: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var e32_os: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var e32_ver: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var e32_mflags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var e32_mpages: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var e32_startobj: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var e32_eip: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var e32_stackobj: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var e32_esp: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var e32_pagesize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var e32_lastpagesize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var e32_fixupsize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var e32_fixupsum: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var e32_ldrsize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var e32_ldrsum: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var e32_objtab: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var e32_objcnt: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var e32_objmap: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var e32_itermap: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var e32_rsrctab: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var e32_rsrccnt: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var e32_restab: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var e32_enttab: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var e32_dirtab: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var e32_dircnt: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var e32_fpagetab: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var e32_frectab: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var e32_impmod: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var e32_impmodcnt: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var e32_impproc: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var e32_pagesum: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var e32_datapage: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var e32_preload: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var e32_nrestab: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var e32_cbnrestab: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var e32_nressum: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var e32_autodata: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var e32_debuginfo: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var e32_debuglen: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var e32_instpreload: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var e32_instdemand: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var e32_heapsize: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    val e32_res3: CPointer<UByteVar> get() = arrayMemberAt(172L)
    var e32_winresoff: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var e32_winreslen: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var e32_devid: UShort
        get() = memberAt<UShortVar>(192L).value
        set(value) {
            memberAt<UShortVar>(192L).value = value
        }
    var e32_ddkver: UShort
        get() = memberAt<UShortVar>(194L).value
        set(value) {
            memberAt<UShortVar>(194L).value = value
        }
}

class IMPORT_OBJECT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var Ordinal: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Hint: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var Sig1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Sig2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SizeOfData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var _bitfield: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

typealias IMPORT_OBJECT_NAME_TYPE = Int

const val IMPORT_OBJECT_ORDINAL: Int = 0

const val IMPORT_OBJECT_NAME: Int = 1

const val IMPORT_OBJECT_NAME_NO_PREFIX: Int = 2

const val IMPORT_OBJECT_NAME_UNDECORATE: Int = 3

const val IMPORT_OBJECT_NAME_EXPORTAS: Int = 4

typealias IMPORT_OBJECT_TYPE = Int

const val IMPORT_OBJECT_CODE: Int = 0

const val IMPORT_OBJECT_DATA: Int = 1

const val IMPORT_OBJECT_CONST: Int = 2

class JOBOBJECT_NETWORK_ACCOUNTING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DataBytesIn: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var DataBytesOut: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class KERNEL_CET_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var AllFlags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Ssp: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rip: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SegCs: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(18L)
    val Fill: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class KTMOBJECT_CURSOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val LastQuery: GUID get() = memberAt(0L)
    var ObjectIdCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ObjectIds: CPointer<GUID> get() = arrayMemberAt(20L)
}

typealias KTMOBJECT_TYPE = Int

const val KTMOBJECT_TRANSACTION: Int = 0

const val KTMOBJECT_TRANSACTION_MANAGER: Int = 1

const val KTMOBJECT_RESOURCE_MANAGER: Int = 2

const val KTMOBJECT_ENLISTMENT: Int = 3

const val KTMOBJECT_INVALID: Int = 4

class MAXVERSIONTESTED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var MaxVersionTested: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias MODIFIERKEYS_FLAGS = UInt

const val MK_LBUTTON: UInt = 0x1u

const val MK_RBUTTON: UInt = 0x2u

const val MK_SHIFT: UInt = 0x4u

const val MK_CONTROL: UInt = 0x8u

const val MK_MBUTTON: UInt = 0x10u

const val MK_XBUTTON1: UInt = 0x20u

const val MK_XBUTTON2: UInt = 0x40u

typealias MONITOR_DISPLAY_STATE = Int

const val PowerMonitorOff: Int = 0

const val PowerMonitorOn: Int = 1

const val PowerMonitorDim: Int = 2

class NETWORK_APP_INSTANCE_EA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val AppInstanceID: GUID get() = memberAt(0L)
    var CsvFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NON_PAGED_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Signature: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Machine: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Characteristics: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var TimeDateStamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CheckSum: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SizeOfImage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ImageBase: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class NOTIFY_USER_POWER_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Guid: GUID get() = memberAt(0L)
}

class NT_TIB32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var FiberData: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ExceptionList: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StackBase: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StackLimit: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SubSystemTib: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var ArbitraryUserPointer: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Self: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class NT_TIB64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var FiberData: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ExceptionList: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StackBase: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var StackLimit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var SubSystemTib: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
    var ArbitraryUserPointer: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var Self: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

class PACKEDEVENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulNumEventsForLogFile: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ulOffsets: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class POWER_LIMIT_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DomainId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MinTimeParameter: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaxTimeParameter: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DefaultACValue: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DefaultDCValue: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(32L)
}

typealias POWER_LIMIT_TYPES = Int

const val PowerLimitContinuous: Int = 0

const val PowerLimitType1: Int = 0

const val PowerLimitBurst: Int = 1

const val PowerLimitType2: Int = 1

const val PowerLimitRapid: Int = 2

const val PowerLimitType3: Int = 2

const val PowerLimitPreemptive: Int = 3

const val PowerLimitType4: Int = 3

const val PowerLimitPreemptiveOffset: Int = 4

const val PowerLimitTypeMax: Int = 5

class POWER_LIMIT_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DomainId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeParameter: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class PROCESSOR_IDLESTATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TimeCheck: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DemotePercent: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PromotePercent: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val Spare: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

class PROCESSOR_IDLESTATE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var AsWORD: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Revision: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(2L)
    var PolicyCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Policy: CPointer<PROCESSOR_IDLESTATE_INFO> get() = arrayMemberAt(8L)
}

class PROCESSOR_PERFSTATE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(1, 1)

                var _bitfield: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
            }

            var AsBYTE: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        }

        var Spare: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Flags: _Flags_e__Union get() = memberAt(0L)
    }

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxThrottle: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var MinThrottle: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var BusyAdjThreshold: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(7L)
    var TimeCheck: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IncreaseTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DecreaseTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IncreasePercent: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DecreasePercent: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias PROCESSOR_SHARED_COMPUTE_UNIT_TYPE = Int

const val SharedComputeUnitArm64SMCU: Int = 0

class PROCESS_MITIGATION_ASLR_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_BINARY_SIGNATURE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_CHILD_PROCESS_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_CONTROL_FLOW_GUARD_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_DEP_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Permanent: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class PROCESS_MITIGATION_DYNAMIC_CODE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_EXTENSION_POINT_DISABLE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_FONT_DISABLE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_IMAGE_LOAD_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_PAYLOAD_RESTRICTION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_REDIRECTION_TRUST_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_SEHOP_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_SIDE_CHANNEL_ISOLATION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_STRICT_HANDLE_CHECK_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_SYSTEM_CALL_DISABLE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_SYSTEM_CALL_FILTER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_USER_POINTER_AUTH_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_MITIGATION_USER_SHADOW_STACK_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PROCESS_NETWORK_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BytesIn: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BytesOut: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class QUOTA_LIMITS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var PagedPoolLimit: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NonPagedPoolLimit: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MinimumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MaximumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PagefileLimit: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var TimeLimit: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var WorkingSetLimit: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Reserved3: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var Reserved4: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val CpuRateLimit: RATE_QUOTA_LIMIT get() = memberAt(84L)
}

class RATE_QUOTA_LIMIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var RateData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class REARRANGE_FILE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SourceStartingOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TargetOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SourceFileHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class REARRANGE_FILE_DATA32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SourceStartingOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TargetOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SourceFileHandle: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias RECO_FLAGS = UInt

const val RECO_PASTE: UInt = 0x0u

const val RECO_DROP: UInt = 0x1u

const val RECO_COPY: UInt = 0x2u

const val RECO_CUT: UInt = 0x3u

const val RECO_DRAG: UInt = 0x4u

class REDBOOK_DIGITAL_AUDIO_EXTRACTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Accurate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Supported: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AccurateMask0: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RESOURCEMANAGER_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val ResourceManagerId: GUID get() = memberAt(0L)
    var DescriptionLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class RESOURCEMANAGER_COMPLETION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var IoCompletionPortHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CompletionKey: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias RESOURCEMANAGER_INFORMATION_CLASS = Int

const val ResourceManagerBasicInformation: Int = 0

const val ResourceManagerCompletionInformation: Int = 1

typealias RTL_UMS_SCHEDULER_REASON = Int

const val UmsSchedulerStartup: Int = 0

const val UmsSchedulerThreadBlocked: Int = 1

const val UmsSchedulerThreadYield: Int = 2

class RUNTIME_REPORT_DIGEST_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 2)

    var ReportType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val ReportDigest: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RUNTIME_REPORT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ReportType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ReportSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RUNTIME_REPORT_PACKAGE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Magic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PackageVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var NumberOfReports: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ReportTypesBitmap: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PackageSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ReportDigestType: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var TotalReportDigestsSize: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var SignatureScheme: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var SignatureSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var TotalAuthenticatedReportsSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias RUNTIME_REPORT_TYPE = Int

const val RuntimeReportTypeDriver: Int = 0

const val RuntimeReportTypeCodeIntegrity: Int = 1

const val RuntimeReportTypeMax: Int = 2

class RemHBITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RemHBRUSH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RemHENHMETAFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RemHGLOBAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fNullHGlobal: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class RemHMETAFILEPICT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var mm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var xExt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var yExt: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class RemHPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RemotableHandle(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(4L)
}

typealias ReplacesCorHdrNumericDefines = Int

const val COMIMAGE_FLAGS_ILONLY: Int = 1

const val COMIMAGE_FLAGS_32BITREQUIRED: Int = 2

const val COMIMAGE_FLAGS_IL_LIBRARY: Int = 4

const val COMIMAGE_FLAGS_STRONGNAMESIGNED: Int = 8

const val COMIMAGE_FLAGS_NATIVE_ENTRYPOINT: Int = 16

const val COMIMAGE_FLAGS_TRACKDEBUGDATA: Int = 65536

const val COMIMAGE_FLAGS_32BITPREFERRED: Int = 131072

const val COR_VERSION_MAJOR_V2: Int = 2

const val COR_VERSION_MAJOR: Int = 2

const val COR_VERSION_MINOR: Int = 5

const val COR_DELETED_NAME_LENGTH: Int = 8

const val COR_VTABLEGAP_NAME_LENGTH: Int = 8

const val NATIVE_TYPE_MAX_CB: Int = 1

const val COR_ILMETHOD_SECT_SMALL_MAX_DATASIZE: Int = 255

const val IMAGE_COR_MIH_METHODRVA: Int = 1

const val IMAGE_COR_MIH_EHRVA: Int = 2

const val IMAGE_COR_MIH_BASICBLOCK: Int = 8

const val COR_VTABLE_32BIT: Int = 1

const val COR_VTABLE_64BIT: Int = 2

const val COR_VTABLE_FROM_UNMANAGED: Int = 4

const val COR_VTABLE_FROM_UNMANAGED_RETAIN_APPDOMAIN: Int = 8

const val COR_VTABLE_CALL_MOST_DERIVED: Int = 16

const val IMAGE_COR_EATJ_THUNK_SIZE: Int = 32

const val MAX_CLASS_NAME: Int = 1024

const val MAX_PACKAGE_NAME: Int = 1024

class SCOPE_TABLE_AMD64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var BeginAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EndAddress: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var HandlerAddress: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var JumpTarget: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
    }

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ScopeRecord: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(4L)
}

class SCOPE_TABLE_ARM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var BeginAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EndAddress: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var HandlerAddress: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var JumpTarget: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
    }

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ScopeRecord: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(4L)
}

class SCOPE_TABLE_ARM64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var BeginAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EndAddress: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var HandlerAddress: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var JumpTarget: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
    }

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ScopeRecord: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(4L)
}

class SCRUB_DATA_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1232, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaximumIos: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectId: CPointer<UIntVar> get() = arrayMemberAt(12L)
    var StartingByteOffset: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ByteCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(48L)
    val ResumeContext: CPointer<UByteVar> get() = arrayMemberAt(192L)
}

class SCRUB_DATA_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1232, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrorFileOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ErrorLength: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var NumberOfBytesRepaired: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var NumberOfBytesFailed: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var InternalFileReference: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ResumeContextLength: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var ParityExtentDataOffset: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var NextStartingByteOffset: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ValidDataLength: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(80L)
    var NumberOfMetadataBytesProcessed: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var NumberOfDataBytesProcessed: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var TotalNumberOfMetadataBytesInUse: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var TotalNumberOfDataBytesInUse: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var DataBytesSkippedDueToNoAllocation: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var DataBytesSkippedDueToInvalidRun: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var DataBytesSkippedDueToIntegrityStream: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var DataBytesSkippedDueToRegionBeingClean: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    var DataBytesSkippedDueToLockConflict: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var DataBytesSkippedDueToNoScrubDataFlag: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
    var DataBytesSkippedDueToNoScrubNonIntegrityStreamFlag: ULong
        get() = memberAt<ULongVar>(176L).value
        set(value) {
            memberAt<ULongVar>(176L).value = value
        }
    var DataBytesScrubbed: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    val ResumeContext: CPointer<UByteVar> get() = arrayMemberAt(192L)
}

class SCRUB_PARITY_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Offset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SCRUB_PARITY_EXTENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var NumberOfParityExtents: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MaximumNumberOfParityExtents: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val ParityExtents: CPointer<SCRUB_PARITY_EXTENT> get() = arrayMemberAt(8L)
}

class SECURITY_CONTAINMENT_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    var ExistingTokenHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val SecurityCapabilities: windows.win32.security.SECURITY_CAPABILITIES get() = memberAt(16L)
    var AppContainerIntegrityLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SECURITY_OBJECT_AI_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConstraintMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SERVERSILO_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ServiceSessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ExitStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ApiSetSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var HostApiSetSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ContainerBuildNumber: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var HostBuildNumber: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class SERVERSILO_DIAGNOSTIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val ReportId: GUID get() = memberAt(0L)
    var ExitStatus: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val CriticalProcessName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

typealias SERVERSILO_STATE = Int

const val SERVERSILO_INITING: Int = 0

const val SERVERSILO_STARTED: Int = 1

const val SERVERSILO_SHUTTING_DOWN: Int = 2

const val SERVERSILO_TERMINATING: Int = 3

const val SERVERSILO_TERMINATED: Int = 4

typealias SERVICE_ERROR_TYPE = Int

const val IgnoreError: Int = 0

const val NormalError: Int = 1

const val SevereError: Int = 2

const val CriticalError: Int = 3

typealias SERVICE_LOAD_TYPE = Int

const val BootLoad: Int = 0

const val SystemLoad: Int = 1

const val AutoLoad: Int = 2

const val DemandLoad: Int = 3

const val DisableLoad: Int = 4

typealias SERVICE_NODE_TYPE = Int

const val DriverType: Int = 1

const val FileSystemType: Int = 2

const val Win32ServiceOwnProcess: Int = 16

const val Win32ServiceShareProcess: Int = 32

const val AdapterType: Int = 4

const val RecognizerType: Int = 8

typealias SE_IMAGE_SIGNATURE_TYPE = Int

const val SeImageSignatureNone: Int = 0

const val SeImageSignatureEmbedded: Int = 1

const val SeImageSignatureCache: Int = 2

const val SeImageSignatureCatalogCached: Int = 3

const val SeImageSignatureCatalogNotCached: Int = 4

const val SeImageSignatureCatalogHint: Int = 5

const val SeImageSignaturePackageCatalog: Int = 6

const val SeImageSignaturePplMitigated: Int = 7

class SE_TOKEN_USER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val TokenUser: windows.win32.security.TOKEN_USER get() = memberAt(0L)
        val User: windows.win32.security.SID_AND_ATTRIBUTES get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(68, 4)

        val Sid: windows.win32.security.SID get() = memberAt(0L)
        val Buffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
}

typealias SFGAO_FLAGS = UInt

const val SFGAO_CANCOPY: UInt = 0x1u

const val SFGAO_CANMOVE: UInt = 0x2u

const val SFGAO_CANLINK: UInt = 0x4u

const val SFGAO_STORAGE: UInt = 0x8u

const val SFGAO_CANRENAME: UInt = 0x10u

const val SFGAO_CANDELETE: UInt = 0x20u

const val SFGAO_HASPROPSHEET: UInt = 0x40u

const val SFGAO_DROPTARGET: UInt = 0x100u

const val SFGAO_CAPABILITYMASK: UInt = 0x177u

const val SFGAO_PLACEHOLDER: UInt = 0x800u

const val SFGAO_SYSTEM: UInt = 0x1000u

const val SFGAO_ENCRYPTED: UInt = 0x2000u

const val SFGAO_ISSLOW: UInt = 0x4000u

const val SFGAO_GHOSTED: UInt = 0x8000u

const val SFGAO_LINK: UInt = 0x10000u

const val SFGAO_SHARE: UInt = 0x20000u

const val SFGAO_READONLY: UInt = 0x40000u

const val SFGAO_HIDDEN: UInt = 0x80000u

const val SFGAO_DISPLAYATTRMASK: UInt = 0xfc000u

const val SFGAO_FILESYSANCESTOR: UInt = 0x10000000u

const val SFGAO_FOLDER: UInt = 0x20000000u

const val SFGAO_FILESYSTEM: UInt = 0x40000000u

const val SFGAO_HASSUBFOLDER: UInt = 0x80000000u

const val SFGAO_CONTENTSMASK: UInt = 0x80000000u

const val SFGAO_VALIDATE: UInt = 0x1000000u

const val SFGAO_REMOVABLE: UInt = 0x2000000u

const val SFGAO_COMPRESSED: UInt = 0x4000000u

const val SFGAO_BROWSABLE: UInt = 0x8000000u

const val SFGAO_NONENUMERATED: UInt = 0x100000u

const val SFGAO_NEWCONTENT: UInt = 0x200000u

const val SFGAO_CANMONIKER: UInt = 0x400000u

const val SFGAO_HASSTORAGE: UInt = 0x400000u

const val SFGAO_STREAM: UInt = 0x400000u

const val SFGAO_STORAGEANCESTOR: UInt = 0x800000u

const val SFGAO_STORAGECAPMASK: UInt = 0x70c50008u

const val SFGAO_PKEYSFGAOMASK: UInt = 0x81044000u

class SHARED_COMPUTE_UNIT_RELATIONSHIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ComputeUnitCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var GroupCount: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    val GroupMasks: CPointer<windows.win32.system.systeminformation.GROUP_AFFINITY> get() = arrayMemberAt(24L)
}

class SHARED_VIRTUAL_DISK_SUPPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var SharedVirtualDiskSupport: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var HandleState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SHUFFLE_FILE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var StartingOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Length: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SILOOBJECT_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var SiloId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SiloParentId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfProcesses: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IsInServerSilo: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(13L)
}

typealias STATIC_STYLES = UInt

const val SS_LEFT: UInt = 0x0u

const val SS_CENTER: UInt = 0x1u

const val SS_RIGHT: UInt = 0x2u

const val SS_ICON: UInt = 0x3u

const val SS_BLACKRECT: UInt = 0x4u

const val SS_GRAYRECT: UInt = 0x5u

const val SS_WHITERECT: UInt = 0x6u

const val SS_BLACKFRAME: UInt = 0x7u

const val SS_GRAYFRAME: UInt = 0x8u

const val SS_WHITEFRAME: UInt = 0x9u

const val SS_USERITEM: UInt = 0xau

const val SS_SIMPLE: UInt = 0xbu

const val SS_LEFTNOWORDWRAP: UInt = 0xcu

const val SS_OWNERDRAW: UInt = 0xdu

const val SS_BITMAP: UInt = 0xeu

const val SS_ENHMETAFILE: UInt = 0xfu

const val SS_ETCHEDHORZ: UInt = 0x10u

const val SS_ETCHEDVERT: UInt = 0x11u

const val SS_ETCHEDFRAME: UInt = 0x12u

const val SS_TYPEMASK: UInt = 0x1fu

const val SS_REALSIZECONTROL: UInt = 0x40u

const val SS_NOPREFIX: UInt = 0x80u

const val SS_NOTIFY: UInt = 0x100u

const val SS_CENTERIMAGE: UInt = 0x200u

const val SS_RIGHTJUST: UInt = 0x400u

const val SS_REALSIZEIMAGE: UInt = 0x800u

const val SS_SUNKEN: UInt = 0x1000u

const val SS_EDITCONTROL: UInt = 0x2000u

const val SS_ENDELLIPSIS: UInt = 0x4000u

const val SS_PATHELLIPSIS: UInt = 0x8000u

const val SS_WORDELLIPSIS: UInt = 0xc000u

const val SS_ELLIPSISMASK: UInt = 0xc000u

class SUPPORTED_OS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var MajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class SYSTEM_POWER_SOURCE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    val BatteryState: windows.win32.system.power.SYSTEM_BATTERY_STATE get() = memberAt(0L)
    var InstantaneousPeakPower: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var InstantaneousPeakPeriod: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var SustainablePeakPower: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var SustainablePeakPeriod: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PeakPower: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MaxOutputPower: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaxInputPower: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BatteryRateInCurrent: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var BatteryVoltage: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias SharedVirtualDiskHandleState = Int

const val SharedVirtualDiskHandleStateNone: Int = 0

const val SharedVirtualDiskHandleStateFileShared: Int = 1

const val SharedVirtualDiskHandleStateHandleShared: Int = 3

typealias SharedVirtualDiskSupportType = Int

const val SharedVirtualDisksUnsupported: Int = 0

const val SharedVirtualDisksSupported: Int = 1

const val SharedVirtualDiskSnapshotsSupported: Int = 3

const val SharedVirtualDiskCDPSnapshotsSupported: Int = 7

class TAPE_CREATE_PARTITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Method: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias TAPE_DRIVE_PROBLEM_TYPE = Int

const val TapeDriveProblemNone: Int = 0

const val TapeDriveReadWriteWarning: Int = 1

const val TapeDriveReadWriteError: Int = 2

const val TapeDriveReadWarning: Int = 3

const val TapeDriveWriteWarning: Int = 4

const val TapeDriveReadError: Int = 5

const val TapeDriveWriteError: Int = 6

const val TapeDriveHardwareError: Int = 7

const val TapeDriveUnsupportedMedia: Int = 8

const val TapeDriveScsiConnectionError: Int = 9

const val TapeDriveTimetoClean: Int = 10

const val TapeDriveCleanDriveNow: Int = 11

const val TapeDriveMediaLifeExpired: Int = 12

const val TapeDriveSnappedTape: Int = 13

class TAPE_GET_DRIVE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var ECC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Compression: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var DataPadding: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ReportSetmarks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var DefaultBlockSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaximumBlockSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinimumBlockSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaximumPartitionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FeaturesLow: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var FeaturesHigh: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var EOTWarningZoneSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias TAPE_GET_DRIVE_PARAMETERS_FEATURES_HIGH = UInt

const val TAPE_DRIVE_ABS_BLK_IMMED: UInt = 0x80002000u

const val TAPE_DRIVE_ABSOLUTE_BLK: UInt = 0x80001000u

const val TAPE_DRIVE_END_OF_DATA: UInt = 0x80010000u

const val TAPE_DRIVE_FILEMARKS: UInt = 0x80040000u

const val TAPE_DRIVE_LOAD_UNLOAD: UInt = 0x80000001u

const val TAPE_DRIVE_LOAD_UNLD_IMMED: UInt = 0x80000020u

const val TAPE_DRIVE_LOCK_UNLOCK: UInt = 0x80000004u

const val TAPE_DRIVE_LOCK_UNLK_IMMED: UInt = 0x80000080u

const val TAPE_DRIVE_LOG_BLK_IMMED: UInt = 0x80008000u

const val TAPE_DRIVE_LOGICAL_BLK: UInt = 0x80004000u

const val TAPE_DRIVE_RELATIVE_BLKS: UInt = 0x80020000u

const val TAPE_DRIVE_REVERSE_POSITION: UInt = 0x80400000u

const val TAPE_DRIVE_REWIND_IMMEDIATE: UInt = 0x80000008u

const val TAPE_DRIVE_SEQUENTIAL_FMKS: UInt = 0x80080000u

const val TAPE_DRIVE_SEQUENTIAL_SMKS: UInt = 0x80200000u

const val TAPE_DRIVE_SET_BLOCK_SIZE: UInt = 0x80000010u

const val TAPE_DRIVE_SET_COMPRESSION: UInt = 0x80000200u

const val TAPE_DRIVE_SET_ECC: UInt = 0x80000100u

const val TAPE_DRIVE_SET_PADDING: UInt = 0x80000400u

const val TAPE_DRIVE_SET_REPORT_SMKS: UInt = 0x80000800u

const val TAPE_DRIVE_SETMARKS: UInt = 0x80100000u

const val TAPE_DRIVE_SPACE_IMMEDIATE: UInt = 0x80800000u

const val TAPE_DRIVE_TENSION: UInt = 0x80000002u

const val TAPE_DRIVE_TENSION_IMMED: UInt = 0x80000040u

const val TAPE_DRIVE_WRITE_FILEMARKS: UInt = 0x82000000u

const val TAPE_DRIVE_WRITE_LONG_FMKS: UInt = 0x88000000u

const val TAPE_DRIVE_WRITE_MARK_IMMED: UInt = 0x90000000u

const val TAPE_DRIVE_WRITE_SETMARKS: UInt = 0x81000000u

const val TAPE_DRIVE_WRITE_SHORT_FMKS: UInt = 0x84000000u

class TAPE_GET_MEDIA_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Capacity: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Remaining: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var BlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PartitionCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var WriteProtected: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
}

class TAPE_SET_DRIVE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ECC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Compression: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var DataPadding: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ReportSetmarks: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var EOTWarningZoneSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TAPE_SET_MEDIA_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var BlockSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class TAPE_WMI_OPERATIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Method: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DataBufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DataBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TOKEN_BNO_ISOLATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var IsolationPrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IsolationEnabled: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class TOKEN_LOGGING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var TokenType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val TokenElevation: windows.win32.security.TOKEN_ELEVATION get() = memberAt(4L)
    var TokenElevationType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var IntegrityLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val User: windows.win32.security.SID_AND_ATTRIBUTES get() = memberAt(24L)
    var TrustLevelSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var AppContainerNumber: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val AuthenticationId: platform.windows.LUID get() = memberAt(56L)
    var GroupCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var GroupsLength: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Groups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class TOKEN_SID_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TRANSACTIONMANAGER_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val TmIdentity: GUID get() = memberAt(0L)
    var VirtualClock: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias TRANSACTIONMANAGER_INFORMATION_CLASS = Int

const val TransactionManagerBasicInformation: Int = 0

const val TransactionManagerLogInformation: Int = 1

const val TransactionManagerLogPathInformation: Int = 2

const val TransactionManagerRecoveryInformation: Int = 4

const val TransactionManagerOnlineProbeInformation: Int = 3

const val TransactionManagerOldestTransactionInformation: Int = 5

class TRANSACTIONMANAGER_LOGPATH_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var LogPathLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LogPath: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class TRANSACTIONMANAGER_LOG_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val LogIdentity: GUID get() = memberAt(0L)
}

class TRANSACTIONMANAGER_OLDEST_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val OldestTransactionGuid: GUID get() = memberAt(0L)
}

class TRANSACTIONMANAGER_RECOVERY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var LastRecoveredLsn: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class TRANSACTION_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val TransactionId: GUID get() = memberAt(0L)
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Outcome: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class TRANSACTION_BIND_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var TmHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TRANSACTION_ENLISTMENTS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var NumberOfEnlistments: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EnlistmentPair: CPointer<TRANSACTION_ENLISTMENT_PAIR> get() = arrayMemberAt(4L)
}

class TRANSACTION_ENLISTMENT_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val EnlistmentId: GUID get() = memberAt(0L)
    val ResourceManagerId: GUID get() = memberAt(16L)
}

typealias TRANSACTION_INFORMATION_CLASS = Int

const val TransactionBasicInformation: Int = 0

const val TransactionPropertiesInformation: Int = 1

const val TransactionEnlistmentInformation: Int = 2

const val TransactionSuperiorEnlistmentInformation: Int = 3

const val TransactionBindInformation: Int = 4

const val TransactionDTCPrivateInformation: Int = 5

class TRANSACTION_LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val UOW: GUID get() = memberAt(0L)
}

class TRANSACTION_LIST_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var NumberOfTransactions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TransactionInformation: CPointer<TRANSACTION_LIST_ENTRY> get() = arrayMemberAt(4L)
}

class TRANSACTION_PROPERTIES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var IsolationLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IsolationFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Timeout: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Outcome: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DescriptionLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

typealias TRANSACTION_STATE = Int

const val TransactionStateNormal: Int = 1

const val TransactionStateIndoubt: Int = 2

const val TransactionStateCommittedNotify: Int = 3

class TRANSACTION_SUPERIOR_ENLISTMENT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val SuperiorEnlistmentPair: TRANSACTION_ENLISTMENT_PAIR get() = memberAt(0L)
}

class UMS_CREATE_THREAD_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var UmsVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UmsContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UmsCompletionList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WORD_WHEEL_OPEN_FLAGS = UInt

const val ITWW_OPEN_CONNECT: UInt = 0x0u

class XSAVE_ARM64_SME_TPIDR2_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class XSAVE_ARM64_SME_ZA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var VectorLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class XSAVE_ARM64_SME_ZT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var RegisterCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class XSAVE_ARM64_SVE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var VectorLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VectorRegisterOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PredicateRegisterOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class XSAVE_CET_U_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Ia32CetUMsr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Ia32Pl3SspMsr: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class remoteMETAFILEPICT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var mm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var xExt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var yExt: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var hMF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class userBITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var bmType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bmWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bmHeight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bmWidthBytes: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bmPlanes: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var bmBitsPixel: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var cbSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val pBuffer: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class userCLIPFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var dwValue: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pwszName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHBITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHENHMETAFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHGLOBAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHMETAFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHMETAFILEPICT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class userHPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hInproc: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var hRemote: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hInproc64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var fContext: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

