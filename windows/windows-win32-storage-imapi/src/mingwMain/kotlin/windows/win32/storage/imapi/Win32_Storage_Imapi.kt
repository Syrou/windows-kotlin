@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.imapi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(6)

const val IMAPI_SECTOR_SIZE: UInt = 0x800u

const val IMAPI2_DEFAULT_COMMAND_TIMEOUT: UInt = 0xau

const val DISPID_DDISCMASTER2EVENTS_DEVICEADDED: UInt = 0x100u

const val DISPID_DDISCMASTER2EVENTS_DEVICEREMOVED: UInt = 0x101u

const val DISPID_IDISCRECORDER2_EJECTMEDIA: UInt = 0x100u

const val DISPID_IDISCRECORDER2_CLOSETRAY: UInt = 0x101u

const val DISPID_IDISCRECORDER2_ACQUIREEXCLUSIVEACCESS: UInt = 0x102u

const val DISPID_IDISCRECORDER2_RELEASEEXCLUSIVEACCESS: UInt = 0x103u

const val DISPID_IDISCRECORDER2_DISABLEMCN: UInt = 0x104u

const val DISPID_IDISCRECORDER2_ENABLEMCN: UInt = 0x105u

const val DISPID_IDISCRECORDER2_INITIALIZEDISCRECORDER: UInt = 0x106u

const val DISPID_IDISCRECORDER2_ACTIVEDISCRECORDER: UInt = 0x0u

const val DISPID_IDISCRECORDER2_VENDORID: UInt = 0x201u

const val DISPID_IDISCRECORDER2_PRODUCTID: UInt = 0x202u

const val DISPID_IDISCRECORDER2_PRODUCTREVISION: UInt = 0x203u

const val DISPID_IDISCRECORDER2_VOLUMENAME: UInt = 0x204u

const val DISPID_IDISCRECORDER2_VOLUMEPATHNAMES: UInt = 0x205u

const val DISPID_IDISCRECORDER2_DEVICECANLOADMEDIA: UInt = 0x206u

const val DISPID_IDISCRECORDER2_LEGACYDEVICENUMBER: UInt = 0x207u

const val DISPID_IDISCRECORDER2_SUPPORTEDFEATUREPAGES: UInt = 0x208u

const val DISPID_IDISCRECORDER2_CURRENTFEATUREPAGES: UInt = 0x209u

const val DISPID_IDISCRECORDER2_SUPPORTEDPROFILES: UInt = 0x20au

const val DISPID_IDISCRECORDER2_CURRENTPROFILES: UInt = 0x20bu

const val DISPID_IDISCRECORDER2_SUPPORTEDMODEPAGES: UInt = 0x20cu

const val DISPID_IDISCRECORDER2_EXCLUSIVEACCESSOWNER: UInt = 0x20du

const val DISPID_IWRITEENGINE2_WRITESECTION: UInt = 0x200u

const val DISPID_IWRITEENGINE2_CANCELWRITE: UInt = 0x201u

const val DISPID_IWRITEENGINE2_DISCRECORDER: UInt = 0x100u

const val DISPID_IWRITEENGINE2_USESTREAMINGWRITE12: UInt = 0x101u

const val DISPID_IWRITEENGINE2_STARTINGSECTORSPERSECOND: UInt = 0x102u

const val DISPID_IWRITEENGINE2_ENDINGSECTORSPERSECOND: UInt = 0x103u

const val DISPID_IWRITEENGINE2_BYTESPERSECTOR: UInt = 0x104u

const val DISPID_IWRITEENGINE2_WRITEINPROGRESS: UInt = 0x105u

const val DISPID_IWRITEENGINE2EVENTARGS_STARTLBA: UInt = 0x100u

const val DISPID_IWRITEENGINE2EVENTARGS_SECTORCOUNT: UInt = 0x101u

const val DISPID_IWRITEENGINE2EVENTARGS_LASTREADLBA: UInt = 0x102u

const val DISPID_IWRITEENGINE2EVENTARGS_LASTWRITTENLBA: UInt = 0x103u

const val DISPID_IWRITEENGINE2EVENTARGS_TOTALDEVICEBUFFER: UInt = 0x104u

const val DISPID_IWRITEENGINE2EVENTARGS_USEDDEVICEBUFFER: UInt = 0x105u

const val DISPID_IWRITEENGINE2EVENTARGS_TOTALSYSTEMBUFFER: UInt = 0x106u

const val DISPID_IWRITEENGINE2EVENTARGS_USEDSYSTEMBUFFER: UInt = 0x107u

const val DISPID_IWRITEENGINE2EVENTARGS_FREESYSTEMBUFFER: UInt = 0x108u

const val DISPID_DWRITEENGINE2EVENTS_UPDATE: UInt = 0x100u

const val DISPID_IDISCFORMAT2_RECORDERSUPPORTED: UInt = 0x800u

const val DISPID_IDISCFORMAT2_MEDIASUPPORTED: UInt = 0x801u

const val DISPID_IDISCFORMAT2_MEDIAPHYSICALLYBLANK: UInt = 0x700u

const val DISPID_IDISCFORMAT2_MEDIAHEURISTICALLYBLANK: UInt = 0x701u

const val DISPID_IDISCFORMAT2_SUPPORTEDMEDIATYPES: UInt = 0x702u

const val DISPID_IDISCFORMAT2ERASE_RECORDER: UInt = 0x100u

const val DISPID_IDISCFORMAT2ERASE_FULLERASE: UInt = 0x101u

const val DISPID_IDISCFORMAT2ERASE_MEDIATYPE: UInt = 0x102u

const val DISPID_IDISCFORMAT2ERASE_CLIENTNAME: UInt = 0x103u

const val DISPID_IDISCFORMAT2ERASE_ERASEMEDIA: UInt = 0x201u

const val DISPID_IDISCFORMAT2ERASEEVENTS_UPDATE: UInt = 0x200u

const val DISPID_IDISCFORMAT2DATA_RECORDER: UInt = 0x100u

const val DISPID_IDISCFORMAT2DATA_BUFFERUNDERRUNFREEDISABLED: UInt = 0x101u

const val DISPID_IDISCFORMAT2DATA_POSTGAPALREADYINIMAGE: UInt = 0x104u

const val DISPID_IDISCFORMAT2DATA_CURRENTMEDIASTATUS: UInt = 0x106u

const val DISPID_IDISCFORMAT2DATA_WRITEPROTECTSTATUS: UInt = 0x107u

const val DISPID_IDISCFORMAT2DATA_TOTALSECTORS: UInt = 0x108u

const val DISPID_IDISCFORMAT2DATA_FREESECTORS: UInt = 0x109u

const val DISPID_IDISCFORMAT2DATA_NEXTWRITABLEADDRESS: UInt = 0x10au

const val DISPID_IDISCFORMAT2DATA_STARTSECTOROFPREVIOUSSESSION: UInt = 0x10bu

const val DISPID_IDISCFORMAT2DATA_LASTSECTOROFPREVIOUSSESSION: UInt = 0x10cu

const val DISPID_IDISCFORMAT2DATA_FORCEMEDIATOBECLOSED: UInt = 0x10du

const val DISPID_IDISCFORMAT2DATA_DISABLEDVDCOMPATIBILITYMODE: UInt = 0x10eu

const val DISPID_IDISCFORMAT2DATA_CURRENTMEDIATYPE: UInt = 0x10fu

const val DISPID_IDISCFORMAT2DATA_CLIENTNAME: UInt = 0x110u

const val DISPID_IDISCFORMAT2DATA_REQUESTEDWRITESPEED: UInt = 0x111u

const val DISPID_IDISCFORMAT2DATA_REQUESTEDROTATIONTYPEISPURECAV: UInt = 0x112u

const val DISPID_IDISCFORMAT2DATA_CURRENTWRITESPEED: UInt = 0x113u

const val DISPID_IDISCFORMAT2DATA_CURRENTROTATIONTYPEISPURECAV: UInt = 0x114u

const val DISPID_IDISCFORMAT2DATA_SUPPORTEDWRITESPEEDS: UInt = 0x115u

const val DISPID_IDISCFORMAT2DATA_SUPPORTEDWRITESPEEDDESCRIPTORS: UInt = 0x116u

const val DISPID_IDISCFORMAT2DATA_FORCEOVERWRITE: UInt = 0x117u

const val DISPID_IDISCFORMAT2DATA_MUTLISESSIONINTERFACES: UInt = 0x118u

const val DISPID_IDISCFORMAT2DATA_WRITE: UInt = 0x200u

const val DISPID_IDISCFORMAT2DATA_CANCELWRITE: UInt = 0x201u

const val DISPID_IDISCFORMAT2DATA_SETWRITESPEED: UInt = 0x202u

const val DISPID_DDISCFORMAT2DATAEVENTS_UPDATE: UInt = 0x200u

const val DISPID_IDISCFORMAT2DATAEVENTARGS_ELAPSEDTIME: UInt = 0x300u

const val DISPID_IDISCFORMAT2DATAEVENTARGS_ESTIMATEDREMAININGTIME: UInt = 0x301u

const val DISPID_IDISCFORMAT2DATAEVENTARGS_ESTIMATEDTOTALTIME: UInt = 0x302u

const val DISPID_IDISCFORMAT2DATAEVENTARGS_CURRENTACTION: UInt = 0x303u

const val DISPID_IDISCFORMAT2TAO_RECORDER: UInt = 0x100u

const val DISPID_IDISCFORMAT2TAO_BUFFERUNDERRUNFREEDISABLED: UInt = 0x102u

const val DISPID_IDISCFORMAT2TAO_NUMBEROFEXISTINGTRACKS: UInt = 0x103u

const val DISPID_IDISCFORMAT2TAO_TOTALSECTORSONMEDIA: UInt = 0x104u

const val DISPID_IDISCFORMAT2TAO_FREESECTORSONMEDIA: UInt = 0x105u

const val DISPID_IDISCFORMAT2TAO_USEDSECTORSONMEDIA: UInt = 0x106u

const val DISPID_IDISCFORMAT2TAO_DONOTFINALIZEMEDIA: UInt = 0x107u

const val DISPID_IDISCFORMAT2TAO_EXPECTEDTABLEOFCONTENTS: UInt = 0x10au

const val DISPID_IDISCFORMAT2TAO_CURRENTMEDIATYPE: UInt = 0x10bu

const val DISPID_IDISCFORMAT2TAO_CLIENTNAME: UInt = 0x10eu

const val DISPID_IDISCFORMAT2TAO_REQUESTEDWRITESPEED: UInt = 0x10fu

const val DISPID_IDISCFORMAT2TAO_REQUESTEDROTATIONTYPEISPURECAV: UInt = 0x110u

const val DISPID_IDISCFORMAT2TAO_CURRENTWRITESPEED: UInt = 0x111u

const val DISPID_IDISCFORMAT2TAO_CURRENTROTATIONTYPEISPURECAV: UInt = 0x112u

const val DISPID_IDISCFORMAT2TAO_SUPPORTEDWRITESPEEDS: UInt = 0x113u

const val DISPID_IDISCFORMAT2TAO_SUPPORTEDWRITESPEEDDESCRIPTORS: UInt = 0x114u

const val DISPID_IDISCFORMAT2TAO_PREPAREMEDIA: UInt = 0x200u

const val DISPID_IDISCFORMAT2TAO_ADDAUDIOTRACK: UInt = 0x201u

const val DISPID_IDISCFORMAT2TAO_CANCELADDTRACK: UInt = 0x202u

const val DISPID_IDISCFORMAT2TAO_FINISHMEDIA: UInt = 0x203u

const val DISPID_IDISCFORMAT2TAO_SETWRITESPEED: UInt = 0x204u

const val DISPID_DDISCFORMAT2TAOEVENTS_UPDATE: UInt = 0x200u

const val DISPID_IDISCFORMAT2TAOEVENTARGS_CURRENTTRACKNUMBER: UInt = 0x300u

const val DISPID_IDISCFORMAT2TAOEVENTARGS_CURRENTACTION: UInt = 0x301u

const val DISPID_IDISCFORMAT2TAOEVENTARGS_ELAPSEDTIME: UInt = 0x302u

const val DISPID_IDISCFORMAT2TAOEVENTARGS_ESTIMATEDREMAININGTIME: UInt = 0x303u

const val DISPID_IDISCFORMAT2TAOEVENTARGS_ESTIMATEDTOTALTIME: UInt = 0x304u

const val DISPID_IDISCFORMAT2RAWCD_RECORDER: UInt = 0x100u

const val DISPID_IDISCFORMAT2RAWCD_BUFFERUNDERRUNFREEDISABLED: UInt = 0x102u

const val DISPID_IDISCFORMAT2RAWCD_STARTOFNEXTSESSION: UInt = 0x103u

const val DISPID_IDISCFORMAT2RAWCD_LASTPOSSIBLESTARTOFLEADOUT: UInt = 0x104u

const val DISPID_IDISCFORMAT2RAWCD_CURRENTMEDIATYPE: UInt = 0x105u

const val DISPID_IDISCFORMAT2RAWCD_SUPPORTEDDATASECTORTYPES: UInt = 0x108u

const val DISPID_IDISCFORMAT2RAWCD_REQUESTEDDATASECTORTYPE: UInt = 0x109u

const val DISPID_IDISCFORMAT2RAWCD_CLIENTNAME: UInt = 0x10au

const val DISPID_IDISCFORMAT2RAWCD_REQUESTEDWRITESPEED: UInt = 0x10bu

const val DISPID_IDISCFORMAT2RAWCD_REQUESTEDROTATIONTYPEISPURECAV: UInt = 0x10cu

const val DISPID_IDISCFORMAT2RAWCD_CURRENTWRITESPEED: UInt = 0x10du

const val DISPID_IDISCFORMAT2RAWCD_CURRENTROTATIONTYPEISPURECAV: UInt = 0x10eu

const val DISPID_IDISCFORMAT2RAWCD_SUPPORTEDWRITESPEEDS: UInt = 0x10fu

const val DISPID_IDISCFORMAT2RAWCD_SUPPORTEDWRITESPEEDDESCRIPTORS: UInt = 0x110u

const val DISPID_IDISCFORMAT2RAWCD_PREPAREMEDIA: UInt = 0x200u

const val DISPID_IDISCFORMAT2RAWCD_WRITEMEDIA: UInt = 0x201u

const val DISPID_IDISCFORMAT2RAWCD_WRITEMEDIAWITHVALIDATION: UInt = 0x202u

const val DISPID_IDISCFORMAT2RAWCD_CANCELWRITE: UInt = 0x203u

const val DISPID_IDISCFORMAT2RAWCD_RELEASEMEDIA: UInt = 0x204u

const val DISPID_IDISCFORMAT2RAWCD_SETWRITESPEED: UInt = 0x205u

const val DISPID_DDISCFORMAT2RAWCDEVENTS_UPDATE: UInt = 0x200u

const val DISPID_IDISCFORMAT2RAWCDEVENTARGS_CURRENTTRACKNUMBER: UInt = 0x300u

const val DISPID_IDISCFORMAT2RAWCDEVENTARGS_CURRENTACTION: UInt = 0x301u

const val DISPID_IDISCFORMAT2RAWCDEVENTARGS_ELAPSEDTIME: UInt = 0x300u

const val DISPID_IDISCFORMAT2RAWCDEVENTARGS_ESTIMATEDREMAININGTIME: UInt = 0x301u

const val DISPID_IDISCFORMAT2RAWCDEVENTARGS_ESTIMATEDTOTALTIME: UInt = 0x302u

const val IMAPI_SECTORS_PER_SECOND_AT_1X_CD: UInt = 0x4bu

const val IMAPI_SECTORS_PER_SECOND_AT_1X_DVD: UInt = 0x2a8u

const val IMAPI_SECTORS_PER_SECOND_AT_1X_BD: UInt = 0x893u

const val IMAPI_SECTORS_PER_SECOND_AT_1X_HD_DVD: UInt = 0x11d8u

const val DISPID_IMULTISESSION_SUPPORTEDONCURRENTMEDIA: UInt = 0x100u

const val DISPID_IMULTISESSION_INUSE: UInt = 0x101u

const val DISPID_IMULTISESSION_IMPORTRECORDER: UInt = 0x102u

const val DISPID_IMULTISESSION_FIRSTDATASESSION: UInt = 0x200u

const val DISPID_IMULTISESSION_STARTSECTOROFPREVIOUSSESSION: UInt = 0x201u

const val DISPID_IMULTISESSION_LASTSECTOROFPREVIOUSSESSION: UInt = 0x202u

const val DISPID_IMULTISESSION_NEXTWRITABLEADDRESS: UInt = 0x203u

const val DISPID_IMULTISESSION_FREESECTORS: UInt = 0x204u

const val DISPID_IMULTISESSION_WRITEUNITSIZE: UInt = 0x205u

const val DISPID_IMULTISESSION_LASTWRITTENADDRESS: UInt = 0x206u

const val DISPID_IMULTISESSION_SECTORSONMEDIA: UInt = 0x207u

const val DISPID_IRAWCDIMAGECREATOR_CREATERESULTIMAGE: UInt = 0x200u

const val DISPID_IRAWCDIMAGECREATOR_ADDTRACK: UInt = 0x201u

const val DISPID_IRAWCDIMAGECREATOR_ADDSPECIALPREGAP: UInt = 0x202u

const val DISPID_IRAWCDIMAGECREATOR_ADDSUBCODERWGENERATOR: UInt = 0x203u

const val DISPID_IRAWCDIMAGECREATOR_RESULTINGIMAGETYPE: UInt = 0x100u

const val DISPID_IRAWCDIMAGECREATOR_STARTOFLEADOUT: UInt = 0x101u

const val DISPID_IRAWCDIMAGECREATOR_STARTOFLEADOUTLIMIT: UInt = 0x102u

const val DISPID_IRAWCDIMAGECREATOR_DISABLEGAPLESSAUDIO: UInt = 0x103u

const val DISPID_IRAWCDIMAGECREATOR_MEDIACATALOGNUMBER: UInt = 0x104u

const val DISPID_IRAWCDIMAGECREATOR_STARTINGTRACKNUMBER: UInt = 0x105u

const val DISPID_IRAWCDIMAGECREATOR_TRACKINFO: UInt = 0x106u

const val DISPID_IRAWCDIMAGECREATOR_NUMBEROFEXISTINGTRACKS: UInt = 0x107u

const val DISPID_IRAWCDIMAGECREATOR_USEDSECTORSONDISC: UInt = 0x108u

const val DISPID_IRAWCDIMAGECREATOR_EXPECTEDTABLEOFCONTENTS: UInt = 0x109u

const val DISPID_IRAWCDTRACKINFO_STARTINGLBA: UInt = 0x100u

const val DISPID_IRAWCDTRACKINFO_SECTORCOUNT: UInt = 0x101u

const val DISPID_IRAWCDTRACKINFO_TRACKNUMBER: UInt = 0x102u

const val DISPID_IRAWCDTRACKINFO_SECTORTYPE: UInt = 0x103u

const val DISPID_IRAWCDTRACKINFO_ISRC: UInt = 0x104u

const val DISPID_IRAWCDTRACKINFO_DIGITALAUDIOCOPYSETTING: UInt = 0x105u

const val DISPID_IRAWCDTRACKINFO_AUDIOHASPREEMPHASIS: UInt = 0x106u

const val DISPID_IBLOCKRANGE_STARTLBA: UInt = 0x100u

const val DISPID_IBLOCKRANGE_ENDLBA: UInt = 0x101u

const val DISPID_IBLOCKRANGELIST_BLOCKRANGES: UInt = 0x100u

const val IMAPILib2_MajorVersion: UInt = 0x1u

const val IMAPILib2_MinorVersion: UInt = 0x0u

const val IMAPI2FS_BOOT_ENTRY_COUNT_MAX: UInt = 0x20u

const val DISPID_DFILESYSTEMIMAGEEVENTS_UPDATE: UInt = 0x100u

const val DISPID_DFILESYSTEMIMAGEIMPORTEVENTS_UPDATEIMPORT: UInt = 0x101u

const val IMAPI2FS_MajorVersion: UInt = 0x1u

const val IMAPI2FS_MinorVersion: UInt = 0x0u

const val IMAPI2FS_FullVersion_STR: String = "1.0"

const val IMAPI2FS_FullVersion_WSTR: String = "1.0"

const val MP_MSGCLASS_SYSTEM: UInt = 0x1u

const val MP_MSGCLASS_REPLICATION: UInt = 0x2u

const val MP_MSGCLASS_DELIVERY_REPORT: UInt = 0x3u

const val MP_MSGCLASS_NONDELIVERY_REPORT: UInt = 0x4u

const val MP_STATUS_SUCCESS: UInt = 0x0u

const val MP_STATUS_RETRY: UInt = 0x1u

const val MP_STATUS_ABORT_DELIVERY: UInt = 0x2u

const val MP_STATUS_BAD_MAIL: UInt = 0x3u

const val MP_STATUS_SUBMITTED: UInt = 0x4u

const val MP_STATUS_CATEGORIZED: UInt = 0x5u

const val MP_STATUS_ABANDON_DELIVERY: UInt = 0x6u

const val RP_RECIP_FLAGS_RESERVED: UInt = 0xfu

const val RP_DSN_NOTIFY_SUCCESS: UInt = 0x1000000u

const val RP_DSN_NOTIFY_FAILURE: UInt = 0x2000000u

const val RP_DSN_NOTIFY_DELAY: UInt = 0x4000000u

const val RP_DSN_NOTIFY_NEVER: UInt = 0x8000000u

const val RP_DSN_NOTIFY_MASK: UInt = 0xf000000u

const val RP_HANDLED: UInt = 0x10u

const val RP_GENERAL_FAILURE: UInt = 0x20u

const val RP_DSN_HANDLED: UInt = 0x40u

const val RP_DELIVERED: UInt = 0x110u

const val RP_DSN_SENT_NDR: UInt = 0x450u

const val RP_FAILED: UInt = 0x830u

const val RP_UNRESOLVED: UInt = 0x1030u

const val RP_ENPANDED: UInt = 0x2010u

const val RP_EXPANDED: UInt = 0x2010u

const val RP_DSN_SENT_DELAYED: UInt = 0x4000u

const val RP_DSN_SENT_EXPANDED: UInt = 0x8040u

const val RP_DSN_SENT_RELAYED: UInt = 0x10040u

const val RP_DSN_SENT_DELIVERED: UInt = 0x20040u

const val RP_REMOTE_MTA_NO_DSN: UInt = 0x80000u

const val RP_ERROR_CONTEXT_STORE: UInt = 0x100000u

const val RP_ERROR_CONTEXT_CAT: UInt = 0x200000u

const val RP_ERROR_CONTEXT_MTA: UInt = 0x400000u

const val RP_VOLATILE_FLAGS_MASK: UInt = 0xf0000000u

const val RP_DSN_NOTIFY_INVALID: UInt = 0x0u

const val MPV_INBOUND_CUTOFF_EXCEEDED: UInt = 0x1u

const val MPV_WRITE_CONTENT: UInt = 0x2u

const val NMP_PROCESS_POST: UInt = 0x1u

const val NMP_PROCESS_CONTROL: UInt = 0x2u

const val NMP_PROCESS_MODERATOR: UInt = 0x4u

val GUID_SMTP_SOURCE_TYPE: CValue<GUID> get() = guidOf(0xfb65c4dcu, 0xe468u, 0x11d1u, 0xaa6700c04fa345f6uL)

val GUID_SMTPSVC_SOURCE: CValue<GUID> get() = guidOf(0x1b3c0666u, 0xe470u, 0x11d1u, 0xaa6700c04fa345f6uL)

val CATID_SMTP_ON_INBOUND_COMMAND: CValue<GUID> get() = guidOf(0xf6628c8du, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_SERVER_RESPONSE: CValue<GUID> get() = guidOf(0xf6628c8eu, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_SESSION_START: CValue<GUID> get() = guidOf(0xf6628c8fu, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_MESSAGE_START: CValue<GUID> get() = guidOf(0xf6628c90u, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_PER_RECIPIENT: CValue<GUID> get() = guidOf(0xf6628c91u, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_BEFORE_DATA: CValue<GUID> get() = guidOf(0xf6628c92u, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_ON_SESSION_END: CValue<GUID> get() = guidOf(0xf6628c93u, 0xd5eu, 0x11d2u, 0xaa6800c04fa35b82uL)

val CATID_SMTP_STORE_DRIVER: CValue<GUID> get() = guidOf(0x59175850u, 0xe533u, 0x11d1u, 0xaa6700c04fa345f6uL)

val CATID_SMTP_TRANSPORT_SUBMISSION: CValue<GUID> get() = guidOf(0xff3caa23u, 0xb9u, 0x11d2u, 0x9dfb00c04fa322bauL)

val CATID_SMTP_TRANSPORT_PRECATEGORIZE: CValue<GUID> get() = guidOf(0xa3acfb0du, 0x83ffu, 0x11d2u, 0x9e1400c04fa322bauL)

val CATID_SMTP_TRANSPORT_CATEGORIZE: CValue<GUID> get() = guidOf(0x960252a3u, 0xa3au, 0x11d2u, 0x9e0000c04fa322bauL)

val CATID_SMTP_TRANSPORT_POSTCATEGORIZE: CValue<GUID> get() = guidOf(0x76719654u, 0x5a6u, 0x11d2u, 0x9dfd00c04fa322bauL)

val CATID_SMTP_TRANSPORT_ROUTER: CValue<GUID> get() = guidOf(0x283430c9u, 0x1850u, 0x11d2u, 0x9e0300c04fa322bauL)

val CATID_SMTP_MSGTRACKLOG: CValue<GUID> get() = guidOf(0xc6df52aau, 0x7db0u, 0x11d2u, 0x94f400c04f79f1d6uL)

val CATID_SMTP_DNSRESOLVERRECORDSINK: CValue<GUID> get() = guidOf(0xbd0b4366u, 0x8e03u, 0x11d2u, 0x94f600c04f79f1d6uL)

val CATID_SMTP_MAXMSGSIZE: CValue<GUID> get() = guidOf(0xebf159deu, 0xa67eu, 0x11d2u, 0x94f700c04f79f1d6uL)

val CATID_SMTP_LOG: CValue<GUID> get() = guidOf(0x93d0a538u, 0x2c1eu, 0x4b68u, 0xa7c9d73a8aa6ee97uL)

val CATID_SMTP_GET_AUX_DOMAIN_INFO_FLAGS: CValue<GUID> get() = guidOf(0x84ff368au, 0xfab3u, 0x43d7u, 0xbcdf692c5b46e6b1uL)

val CLSID_SmtpCat: CValue<GUID> get() = guidOf(0xb23c35b7u, 0x9219u, 0x11d2u, 0x9e1700c04fa322bauL)

val CATID_SMTP_DSN: CValue<GUID> get() = guidOf(0x22b55731u, 0xf5f8u, 0x4d23u, 0xbd8f87b52371a73auL)

const val SZ_PROGID_SMTPCAT: String = "Smtp.Cat"

const val IMAPI_S_PROPERTIESIGNORED: Int = 262656

const val IMAPI_S_BUFFER_TO_SMALL: Int = 262657

const val IMAPI_E_NOTOPENED: Int = -2147220981

const val IMAPI_E_NOTINITIALIZED: Int = -2147220980

const val IMAPI_E_USERABORT: Int = -2147220979

const val IMAPI_E_GENERIC: Int = -2147220978

const val IMAPI_E_MEDIUM_NOTPRESENT: Int = -2147220977

const val IMAPI_E_MEDIUM_INVALIDTYPE: Int = -2147220976

const val IMAPI_E_DEVICE_NOPROPERTIES: Int = -2147220975

const val IMAPI_E_DEVICE_NOTACCESSIBLE: Int = -2147220974

const val IMAPI_E_DEVICE_NOTPRESENT: Int = -2147220973

const val IMAPI_E_DEVICE_INVALIDTYPE: Int = -2147220972

const val IMAPI_E_INITIALIZE_WRITE: Int = -2147220971

const val IMAPI_E_INITIALIZE_ENDWRITE: Int = -2147220970

const val IMAPI_E_FILESYSTEM: Int = -2147220969

const val IMAPI_E_FILEACCESS: Int = -2147220968

const val IMAPI_E_DISCINFO: Int = -2147220967

const val IMAPI_E_TRACKNOTOPEN: Int = -2147220966

const val IMAPI_E_TRACKOPEN: Int = -2147220965

const val IMAPI_E_DISCFULL: Int = -2147220964

const val IMAPI_E_BADJOLIETNAME: Int = -2147220963

const val IMAPI_E_INVALIDIMAGE: Int = -2147220962

const val IMAPI_E_NOACTIVEFORMAT: Int = -2147220961

const val IMAPI_E_NOACTIVERECORDER: Int = -2147220960

const val IMAPI_E_WRONGFORMAT: Int = -2147220959

const val IMAPI_E_ALREADYOPEN: Int = -2147220958

const val IMAPI_E_WRONGDISC: Int = -2147220957

const val IMAPI_E_FILEEXISTS: Int = -2147220956

const val IMAPI_E_STASHINUSE: Int = -2147220955

const val IMAPI_E_DEVICE_STILL_IN_USE: Int = -2147220954

const val IMAPI_E_LOSS_OF_STREAMING: Int = -2147220953

const val IMAPI_E_COMPRESSEDSTASH: Int = -2147220952

const val IMAPI_E_ENCRYPTEDSTASH: Int = -2147220951

const val IMAPI_E_NOTENOUGHDISKFORSTASH: Int = -2147220950

const val IMAPI_E_REMOVABLESTASH: Int = -2147220949

const val IMAPI_E_CANNOT_WRITE_TO_MEDIA: Int = -2147220948

const val IMAPI_E_TRACK_NOT_BIG_ENOUGH: Int = -2147220947

const val IMAPI_E_BOOTIMAGE_AND_NONBLANK_DISC: Int = -2147220946

fun OpenIMsgSession(lpMalloc: CPointer<*>?, ulFlags: UInt, lppMsgSess: CPointer<*>?): Int = proc(procs, 0, "MAPI32.dll", "OpenIMsgSession").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpMalloc), ulFlags.toInt(), address(lppMsgSess))

fun OpenIMsgSession(lpMalloc: CValuesRef<*>?, ulFlags: UInt, lppMsgSess: CValuesRef<*>?): Int = memScoped { OpenIMsgSession(lpMalloc?.getPointer(this), ulFlags, lppMsgSess?.getPointer(this)) }

fun CloseIMsgSession(lpMsgSess: Long): Unit = proc(procs, 1, "MAPI32.dll", "CloseIMsgSession").toCPointer<CFunction<(Long) -> Unit>>()!!(lpMsgSess)

fun OpenIMsgOnIStg(lpMsgSess: Long, lpAllocateBuffer: CPointer<*>?, lpAllocateMore: CPointer<*>?, lpFreeBuffer: CPointer<*>?, lpMalloc: CPointer<*>?, lpMapiSup: CPointer<*>?, lpStg: CPointer<*>?, lpfMsgCallRelease: CPointer<*>?, ulCallerData: UInt, ulFlags: UInt, lppMsg: CPointer<*>?): Int = proc(procs, 2, "MAPI32.dll", "OpenIMsgOnIStg").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(lpMsgSess, address(lpAllocateBuffer), address(lpAllocateMore), address(lpFreeBuffer), address(lpMalloc), address(lpMapiSup), address(lpStg), address(lpfMsgCallRelease), ulCallerData.toInt(), ulFlags.toInt(), address(lppMsg))

fun OpenIMsgOnIStg(lpMsgSess: Long, lpAllocateBuffer: CValuesRef<*>?, lpAllocateMore: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, lpMalloc: CValuesRef<*>?, lpMapiSup: CValuesRef<*>?, lpStg: CValuesRef<*>?, lpfMsgCallRelease: CValuesRef<*>?, ulCallerData: UInt, ulFlags: UInt, lppMsg: CValuesRef<*>?): Int = memScoped { OpenIMsgOnIStg(lpMsgSess, lpAllocateBuffer?.getPointer(this), lpAllocateMore?.getPointer(this), lpFreeBuffer?.getPointer(this), lpMalloc?.getPointer(this), lpMapiSup?.getPointer(this), lpStg?.getPointer(this), lpfMsgCallRelease?.getPointer(this), ulCallerData, ulFlags, lppMsg?.getPointer(this)) }

fun GetAttribIMsgOnIStg(lpObject: CPointer<*>?, lpPropTagArray: CPointer<*>?, lppPropAttrArray: CPointer<*>?): Int = proc(procs, 3, "MAPI32.dll", "GetAttribIMsgOnIStg").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpObject), address(lpPropTagArray), address(lppPropAttrArray))

fun GetAttribIMsgOnIStg(lpObject: CValuesRef<*>?, lpPropTagArray: CValuesRef<*>?, lppPropAttrArray: CValuesRef<*>?): Int = memScoped { GetAttribIMsgOnIStg(lpObject?.getPointer(this), lpPropTagArray?.getPointer(this), lppPropAttrArray?.getPointer(this)) }

fun SetAttribIMsgOnIStg(lpObject: CPointer<*>?, lpPropTags: CPointer<*>?, lpPropAttrs: CPointer<*>?, lppPropProblems: CPointer<*>?): Int = proc(procs, 4, "MAPI32.dll", "SetAttribIMsgOnIStg").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpObject), address(lpPropTags), address(lpPropAttrs), address(lppPropProblems))

fun SetAttribIMsgOnIStg(lpObject: CValuesRef<*>?, lpPropTags: CValuesRef<*>?, lpPropAttrs: CValuesRef<*>?, lppPropProblems: CValuesRef<*>?): Int = memScoped { SetAttribIMsgOnIStg(lpObject?.getPointer(this), lpPropTags?.getPointer(this), lpPropAttrs?.getPointer(this), lppPropProblems?.getPointer(this)) }

fun MapStorageSCode(StgSCode: Int): Int = proc(procs, 5, "MAPI32.dll", "MapStorageSCode").toCPointer<CFunction<(Int) -> Int>>()!!(StgSCode)

val BlockRange: CValue<GUID> get() = guidOf(0xb507ca27u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

val BlockRangeList: CValue<GUID> get() = guidOf(0xb507ca28u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

val BootOptions: CValue<GUID> get() = guidOf(0x2c941fceu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

private fun abiDDiscFormat2DataEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class DDiscFormat2DataEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, progress: CPointer<*>?): Int = checkHresult(abiDDiscFormat2DataEvents_7(ptr, `object`, progress))
    fun Update(`object`: CValuesRef<*>?, progress: CValuesRef<*>?): Int = memScoped { Update(`object`?.getPointer(this), progress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413cu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DDiscFormat2DataEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, progress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413cu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2735413cu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DDiscFormat2DataEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DDiscFormat2DataEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DDiscFormat2DataEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DDiscFormat2DataEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DDiscFormat2DataEventsImpl).Update(a0, a1) } },
            ))
        }
    }
}

private fun abiDDiscFormat2EraseEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class DDiscFormat2EraseEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, elapsedSeconds: Int, estimatedTotalSeconds: Int): Int = checkHresult(abiDDiscFormat2EraseEvents_7(ptr, `object`, elapsedSeconds, estimatedTotalSeconds))
    fun Update(`object`: CValuesRef<*>?, elapsedSeconds: Int, estimatedTotalSeconds: Int): Int = memScoped { Update(`object`?.getPointer(this), elapsedSeconds, estimatedTotalSeconds) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413au, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DDiscFormat2EraseEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, elapsedSeconds: Int, estimatedTotalSeconds: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413au, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2735413au, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DDiscFormat2EraseEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DDiscFormat2EraseEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DDiscFormat2EraseEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DDiscFormat2EraseEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as DDiscFormat2EraseEventsImpl).Update(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiDDiscFormat2RawCDEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class DDiscFormat2RawCDEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, progress: CPointer<*>?): Int = checkHresult(abiDDiscFormat2RawCDEvents_7(ptr, `object`, progress))
    fun Update(`object`: CValuesRef<*>?, progress: CValuesRef<*>?): Int = memScoped { Update(`object`?.getPointer(this), progress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354142u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DDiscFormat2RawCDEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, progress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354142u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354142u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DDiscFormat2RawCDEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DDiscFormat2RawCDEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DDiscFormat2RawCDEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DDiscFormat2RawCDEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DDiscFormat2RawCDEventsImpl).Update(a0, a1) } },
            ))
        }
    }
}

private fun abiDDiscFormat2TrackAtOnceEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class DDiscFormat2TrackAtOnceEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, progress: CPointer<*>?): Int = checkHresult(abiDDiscFormat2TrackAtOnceEvents_7(ptr, `object`, progress))
    fun Update(`object`: CValuesRef<*>?, progress: CValuesRef<*>?): Int = memScoped { Update(`object`?.getPointer(this), progress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413fu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DDiscFormat2TrackAtOnceEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, progress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413fu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2735413fu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DDiscFormat2TrackAtOnceEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DDiscFormat2TrackAtOnceEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DDiscFormat2TrackAtOnceEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DDiscFormat2TrackAtOnceEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DDiscFormat2TrackAtOnceEventsImpl).Update(a0, a1) } },
            ))
        }
    }
}

private fun abiDDiscMaster2Events_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiDDiscMaster2Events_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class DDiscMaster2Events(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun NotifyDeviceAdded(`object`: CPointer<*>?, uniqueId: CPointer<*>?): Int = checkHresult(abiDDiscMaster2Events_7(ptr, `object`, uniqueId))
    fun NotifyDeviceAdded(`object`: CValuesRef<*>?, uniqueId: CValuesRef<*>?): Int = memScoped { NotifyDeviceAdded(`object`?.getPointer(this), uniqueId?.getPointer(this)) }
    fun NotifyDeviceRemoved(`object`: CPointer<*>?, uniqueId: CPointer<*>?): Int = checkHresult(abiDDiscMaster2Events_8(ptr, `object`, uniqueId))
    fun NotifyDeviceRemoved(`object`: CValuesRef<*>?, uniqueId: CValuesRef<*>?): Int = memScoped { NotifyDeviceRemoved(`object`?.getPointer(this), uniqueId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354131u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DDiscMaster2EventsImpl : windows.win32.system.com.IDispatchImpl {
    fun NotifyDeviceAdded(`object`: COpaquePointer?, uniqueId: COpaquePointer?): Int
    fun NotifyDeviceRemoved(`object`: COpaquePointer?, uniqueId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354131u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354131u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).NotifyDeviceAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DDiscMaster2EventsImpl).NotifyDeviceRemoved(a0, a1) } },
            ))
        }
    }
}

private fun abiDFileSystemImageEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class DFileSystemImageEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, currentFile: CPointer<*>?, copiedSectors: Int, totalSectors: Int): Int = checkHresult(abiDFileSystemImageEvents_7(ptr, `object`, currentFile, copiedSectors, totalSectors))
    fun Update(`object`: CValuesRef<*>?, currentFile: CValuesRef<*>?, copiedSectors: Int, totalSectors: Int): Int = memScoped { Update(`object`?.getPointer(this), currentFile?.getPointer(this), copiedSectors, totalSectors) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdfu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface DFileSystemImageEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, currentFile: COpaquePointer?, copiedSectors: Int, totalSectors: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdfu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fdfu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DFileSystemImageEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DFileSystemImageEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DFileSystemImageEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DFileSystemImageEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as DFileSystemImageEventsImpl).Update(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiDFileSystemImageImportEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: Int, a5: Int, a6: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, a4, a5, a6)

open class DFileSystemImageImportEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun UpdateImport(`object`: CPointer<*>?, fileSystem: Int, currentItem: CPointer<*>?, importedDirectoryItems: Int, totalDirectoryItems: Int, importedFileItems: Int, totalFileItems: Int): Int = checkHresult(abiDFileSystemImageImportEvents_7(ptr, `object`, fileSystem, currentItem, importedDirectoryItems, totalDirectoryItems, importedFileItems, totalFileItems))
    fun UpdateImport(`object`: CValuesRef<*>?, fileSystem: Int, currentItem: CValuesRef<*>?, importedDirectoryItems: Int, totalDirectoryItems: Int, importedFileItems: Int, totalFileItems: Int): Int = memScoped { UpdateImport(`object`?.getPointer(this), fileSystem, currentItem?.getPointer(this), importedDirectoryItems, totalDirectoryItems, importedFileItems, totalFileItems) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd25c30f9u, 0x4087u, 0x4366u, 0x9e24e55be286424buL)
    }
}

interface DFileSystemImageImportEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun UpdateImport(`object`: COpaquePointer?, fileSystem: Int, currentItem: COpaquePointer?, importedDirectoryItems: Int, totalDirectoryItems: Int, importedFileItems: Int, totalFileItems: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd25c30f9u, 0x4087u, 0x4366u, 0x9e24e55be286424buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd25c30f9u, 0x4087u, 0x4366u, 0x9e24e55be286424buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DFileSystemImageImportEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DFileSystemImageImportEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DFileSystemImageImportEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DFileSystemImageImportEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: Int, a5: Int, a6: Int -> implemented(self) { (it as DFileSystemImageImportEventsImpl).UpdateImport(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

typealias DISC_RECORDER_STATE_FLAGS = UInt

const val RECORDER_BURNING: UInt = 0x2u

const val RECORDER_DOING_NOTHING: UInt = 0x0u

const val RECORDER_OPENED: UInt = 0x1u

private fun abiDWriteEngine2Events_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class DWriteEngine2Events(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Update(`object`: CPointer<*>?, progress: CPointer<*>?): Int = checkHresult(abiDWriteEngine2Events_7(ptr, `object`, progress))
    fun Update(`object`: CValuesRef<*>?, progress: CValuesRef<*>?): Int = memScoped { Update(`object`?.getPointer(this), progress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354137u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface DWriteEngine2EventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Update(`object`: COpaquePointer?, progress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354137u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354137u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DWriteEngine2EventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DWriteEngine2EventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DWriteEngine2EventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DWriteEngine2EventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as DWriteEngine2EventsImpl).Update(a0, a1) } },
            ))
        }
    }
}

typealias EmulationType = Int

const val EmulationNone: Int = 0

const val Emulation12MFloppy: Int = 1

const val Emulation144MFloppy: Int = 2

const val Emulation288MFloppy: Int = 3

const val EmulationHardDisk: Int = 4

val EnumFsiItems: CValue<GUID> get() = guidOf(0x2c941fc6u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val EnumProgressItems: CValue<GUID> get() = guidOf(0x2c941fcau, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val FileSystemImageResult: CValue<GUID> get() = guidOf(0x2c941fccu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val FsiDirectoryItem: CValue<GUID> get() = guidOf(0x2c941fc8u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val FsiFileItem: CValue<GUID> get() = guidOf(0x2c941fc7u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

typealias FsiFileSystems = Int

const val FsiFileSystemNone: Int = 0

const val FsiFileSystemISO9660: Int = 1

const val FsiFileSystemJoliet: Int = 2

const val FsiFileSystemUDF: Int = 4

const val FsiFileSystemUnknown: Int = 1073741824

typealias FsiItemType = Int

const val FsiItemNotFound: Int = 0

const val FsiItemDirectory: Int = 1

const val FsiItemFile: Int = 2

val FsiNamedStreams: CValue<GUID> get() = guidOf(0xc6b6f8edu, 0x6d19u, 0x44b4u, 0xb539b159b793a32duL)

val FsiStream: CValue<GUID> get() = guidOf(0x2c941fcdu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

private fun abiIBlockRange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBlockRange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBlockRange(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StartLba(value0: CPointer<*>?): Int = checkHresult(abiIBlockRange_7(ptr, value0))
    fun get_StartLba(value0: CValuesRef<*>?): Int = memScoped { get_StartLba(value0?.getPointer(this)) }
    fun get_EndLba(value0: CPointer<*>?): Int = checkHresult(abiIBlockRange_8(ptr, value0))
    fun get_EndLba(value0: CValuesRef<*>?): Int = memScoped { get_EndLba(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca25u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)
    }
}

interface IBlockRangeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StartLba(value0: COpaquePointer?): Int
    fun get_EndLba(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca25u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb507ca25u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).get_StartLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBlockRangeImpl).get_EndLba(a0) } },
            ))
        }
    }
}

private fun abiIBlockRangeList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBlockRangeList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BlockRanges(value0: CPointer<*>?): Int = checkHresult(abiIBlockRangeList_7(ptr, value0))
    fun get_BlockRanges(value0: CValuesRef<*>?): Int = memScoped { get_BlockRanges(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca26u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)
    }
}

interface IBlockRangeListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BlockRanges(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca26u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb507ca26u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBlockRangeListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBlockRangeListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBlockRangeListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBlockRangeListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBlockRangeListImpl).get_BlockRanges(a0) } },
            ))
        }
    }
}

private fun abiIBootOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBootOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBootOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBootOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBootOptions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BootImage(pVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_7(ptr, pVal))
    fun get_BootImage(pVal: CValuesRef<*>?): Int = memScoped { get_BootImage(pVal?.getPointer(this)) }
    fun get_Manufacturer(pVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_8(ptr, pVal))
    fun get_Manufacturer(pVal: CValuesRef<*>?): Int = memScoped { get_Manufacturer(pVal?.getPointer(this)) }
    fun put_Manufacturer(newVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_9(ptr, newVal))
    fun put_Manufacturer(newVal: CValuesRef<*>?): Int = memScoped { put_Manufacturer(newVal?.getPointer(this)) }
    fun get_PlatformId(pVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_10(ptr, pVal))
    fun get_PlatformId(pVal: CValuesRef<*>?): Int = memScoped { get_PlatformId(pVal?.getPointer(this)) }
    fun put_PlatformId(newVal: Int): Int = checkHresult(abiIBootOptions_11(ptr, newVal))
    fun get_Emulation(pVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_12(ptr, pVal))
    fun get_Emulation(pVal: CValuesRef<*>?): Int = memScoped { get_Emulation(pVal?.getPointer(this)) }
    fun put_Emulation(newVal: Int): Int = checkHresult(abiIBootOptions_13(ptr, newVal))
    fun get_ImageSize(pVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_14(ptr, pVal))
    fun get_ImageSize(pVal: CValuesRef<*>?): Int = memScoped { get_ImageSize(pVal?.getPointer(this)) }
    fun AssignBootImage(newVal: CPointer<*>?): Int = checkHresult(abiIBootOptions_15(ptr, newVal))
    fun AssignBootImage(newVal: CValuesRef<*>?): Int = memScoped { AssignBootImage(newVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd4u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IBootOptionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BootImage(pVal: COpaquePointer?): Int
    fun get_Manufacturer(pVal: COpaquePointer?): Int
    fun put_Manufacturer(newVal: COpaquePointer?): Int
    fun get_PlatformId(pVal: COpaquePointer?): Int
    fun put_PlatformId(newVal: Int): Int
    fun get_Emulation(pVal: COpaquePointer?): Int
    fun put_Emulation(newVal: Int): Int
    fun get_ImageSize(pVal: COpaquePointer?): Int
    fun AssignBootImage(newVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd4u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd4u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).get_BootImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).get_Manufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).put_Manufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).get_PlatformId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBootOptionsImpl).put_PlatformId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).get_Emulation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBootOptionsImpl).put_Emulation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).get_ImageSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBootOptionsImpl).AssignBootImage(a0) } },
            ))
        }
    }
}

private fun abiIBurnVerification_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBurnVerification_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBurnVerification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_BurnVerificationLevel(value0: Int): Int = checkHresult(abiIBurnVerification_3(ptr, value0))
    fun get_BurnVerificationLevel(value0: CPointer<*>?): Int = checkHresult(abiIBurnVerification_4(ptr, value0))
    fun get_BurnVerificationLevel(value0: CValuesRef<*>?): Int = memScoped { get_BurnVerificationLevel(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ffd834u, 0x958bu, 0x426du, 0x84702a13879c6a91uL)
    }
}

interface IBurnVerificationImpl {
    fun put_BurnVerificationLevel(value0: Int): Int
    fun get_BurnVerificationLevel(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2ffd834u, 0x958bu, 0x426du, 0x84702a13879c6a91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2ffd834u, 0x958bu, 0x426du, 0x84702a13879c6a91uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBurnVerificationImpl).put_BurnVerificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBurnVerificationImpl).get_BurnVerificationLevel(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscFormat2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscFormat2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun IsRecorderSupported(recorder: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2_7(ptr, recorder, value0))
    fun IsRecorderSupported(recorder: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { IsRecorderSupported(recorder?.getPointer(this), value0?.getPointer(this)) }
    fun IsCurrentMediaSupported(recorder: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2_8(ptr, recorder, value0))
    fun IsCurrentMediaSupported(recorder: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { IsCurrentMediaSupported(recorder?.getPointer(this), value0?.getPointer(this)) }
    fun get_MediaPhysicallyBlank(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2_9(ptr, value0))
    fun get_MediaPhysicallyBlank(value0: CValuesRef<*>?): Int = memScoped { get_MediaPhysicallyBlank(value0?.getPointer(this)) }
    fun get_MediaHeuristicallyBlank(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2_10(ptr, value0))
    fun get_MediaHeuristicallyBlank(value0: CValuesRef<*>?): Int = memScoped { get_MediaHeuristicallyBlank(value0?.getPointer(this)) }
    fun get_SupportedMediaTypes(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2_11(ptr, value0))
    fun get_SupportedMediaTypes(value0: CValuesRef<*>?): Int = memScoped { get_SupportedMediaTypes(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2Impl : windows.win32.system.com.IDispatchImpl {
    fun IsRecorderSupported(recorder: COpaquePointer?, value0: COpaquePointer?): Int
    fun IsCurrentMediaSupported(recorder: COpaquePointer?, value0: COpaquePointer?): Int
    fun get_MediaPhysicallyBlank(value0: COpaquePointer?): Int
    fun get_MediaHeuristicallyBlank(value0: COpaquePointer?): Int
    fun get_SupportedMediaTypes(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).IsRecorderSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).IsCurrentMediaSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).get_MediaPhysicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).get_MediaHeuristicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2Impl).get_SupportedMediaTypes(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2Data_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Data_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Data_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Data_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Data_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_38(self: COpaquePointer?, a0: Short): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Data_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Data_42(self: COpaquePointer?): Int = method(self, 42).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2Data_43(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IDiscFormat2Data(ptr: COpaquePointer) : IDiscFormat2(ptr) {
    fun put_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_12(ptr, value0))
    fun put_Recorder(value0: CValuesRef<*>?): Int = memScoped { put_Recorder(value0?.getPointer(this)) }
    fun get_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_13(ptr, value0))
    fun get_Recorder(value0: CValuesRef<*>?): Int = memScoped { get_Recorder(value0?.getPointer(this)) }
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int = checkHresult(abiIDiscFormat2Data_14(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_15(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CValuesRef<*>?): Int = memScoped { get_BufferUnderrunFreeDisabled(value0?.getPointer(this)) }
    fun put_PostgapAlreadyInImage(value0: Short): Int = checkHresult(abiIDiscFormat2Data_16(ptr, value0))
    fun get_PostgapAlreadyInImage(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_17(ptr, value0))
    fun get_PostgapAlreadyInImage(value0: CValuesRef<*>?): Int = memScoped { get_PostgapAlreadyInImage(value0?.getPointer(this)) }
    fun get_CurrentMediaStatus(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_18(ptr, value0))
    fun get_CurrentMediaStatus(value0: CValuesRef<*>?): Int = memScoped { get_CurrentMediaStatus(value0?.getPointer(this)) }
    fun get_WriteProtectStatus(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_19(ptr, value0))
    fun get_WriteProtectStatus(value0: CValuesRef<*>?): Int = memScoped { get_WriteProtectStatus(value0?.getPointer(this)) }
    fun get_TotalSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_20(ptr, value0))
    fun get_TotalSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_TotalSectorsOnMedia(value0?.getPointer(this)) }
    fun get_FreeSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_21(ptr, value0))
    fun get_FreeSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_FreeSectorsOnMedia(value0?.getPointer(this)) }
    fun get_NextWritableAddress(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_22(ptr, value0))
    fun get_NextWritableAddress(value0: CValuesRef<*>?): Int = memScoped { get_NextWritableAddress(value0?.getPointer(this)) }
    fun get_StartAddressOfPreviousSession(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_23(ptr, value0))
    fun get_StartAddressOfPreviousSession(value0: CValuesRef<*>?): Int = memScoped { get_StartAddressOfPreviousSession(value0?.getPointer(this)) }
    fun get_LastWrittenAddressOfPreviousSession(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_24(ptr, value0))
    fun get_LastWrittenAddressOfPreviousSession(value0: CValuesRef<*>?): Int = memScoped { get_LastWrittenAddressOfPreviousSession(value0?.getPointer(this)) }
    fun put_ForceMediaToBeClosed(value0: Short): Int = checkHresult(abiIDiscFormat2Data_25(ptr, value0))
    fun get_ForceMediaToBeClosed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_26(ptr, value0))
    fun get_ForceMediaToBeClosed(value0: CValuesRef<*>?): Int = memScoped { get_ForceMediaToBeClosed(value0?.getPointer(this)) }
    fun put_DisableConsumerDvdCompatibilityMode(value0: Short): Int = checkHresult(abiIDiscFormat2Data_27(ptr, value0))
    fun get_DisableConsumerDvdCompatibilityMode(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_28(ptr, value0))
    fun get_DisableConsumerDvdCompatibilityMode(value0: CValuesRef<*>?): Int = memScoped { get_DisableConsumerDvdCompatibilityMode(value0?.getPointer(this)) }
    fun get_CurrentPhysicalMediaType(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_29(ptr, value0))
    fun get_CurrentPhysicalMediaType(value0: CValuesRef<*>?): Int = memScoped { get_CurrentPhysicalMediaType(value0?.getPointer(this)) }
    fun put_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_30(ptr, value0))
    fun put_ClientName(value0: CValuesRef<*>?): Int = memScoped { put_ClientName(value0?.getPointer(this)) }
    fun get_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_31(ptr, value0))
    fun get_ClientName(value0: CValuesRef<*>?): Int = memScoped { get_ClientName(value0?.getPointer(this)) }
    fun get_RequestedWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_32(ptr, value0))
    fun get_RequestedWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_RequestedWriteSpeed(value0?.getPointer(this)) }
    fun get_RequestedRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_33(ptr, value0))
    fun get_RequestedRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_RequestedRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_CurrentWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_34(ptr, value0))
    fun get_CurrentWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_CurrentWriteSpeed(value0?.getPointer(this)) }
    fun get_CurrentRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_35(ptr, value0))
    fun get_CurrentRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_CurrentRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_SupportedWriteSpeeds(supportedSpeeds: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_36(ptr, supportedSpeeds))
    fun get_SupportedWriteSpeeds(supportedSpeeds: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeeds(supportedSpeeds?.getPointer(this)) }
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_37(ptr, supportedSpeedDescriptors))
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors?.getPointer(this)) }
    fun put_ForceOverwrite(value0: Short): Int = checkHresult(abiIDiscFormat2Data_38(ptr, value0))
    fun get_ForceOverwrite(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_39(ptr, value0))
    fun get_ForceOverwrite(value0: CValuesRef<*>?): Int = memScoped { get_ForceOverwrite(value0?.getPointer(this)) }
    fun get_MultisessionInterfaces(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_40(ptr, value0))
    fun get_MultisessionInterfaces(value0: CValuesRef<*>?): Int = memScoped { get_MultisessionInterfaces(value0?.getPointer(this)) }
    fun Write(data: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Data_41(ptr, data))
    fun Write(data: CValuesRef<*>?): Int = memScoped { Write(data?.getPointer(this)) }
    fun CancelWrite(): Int = checkHresult(abiIDiscFormat2Data_42(ptr))
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int = checkHresult(abiIDiscFormat2Data_43(ptr, RequestedSectorsPerSecond, RotationTypeIsPureCAV))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354153u, 0x9f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2DataImpl : IDiscFormat2Impl {
    fun put_Recorder(value0: COpaquePointer?): Int
    fun get_Recorder(value0: COpaquePointer?): Int
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int
    fun get_BufferUnderrunFreeDisabled(value0: COpaquePointer?): Int
    fun put_PostgapAlreadyInImage(value0: Short): Int
    fun get_PostgapAlreadyInImage(value0: COpaquePointer?): Int
    fun get_CurrentMediaStatus(value0: COpaquePointer?): Int
    fun get_WriteProtectStatus(value0: COpaquePointer?): Int
    fun get_TotalSectorsOnMedia(value0: COpaquePointer?): Int
    fun get_FreeSectorsOnMedia(value0: COpaquePointer?): Int
    fun get_NextWritableAddress(value0: COpaquePointer?): Int
    fun get_StartAddressOfPreviousSession(value0: COpaquePointer?): Int
    fun get_LastWrittenAddressOfPreviousSession(value0: COpaquePointer?): Int
    fun put_ForceMediaToBeClosed(value0: Short): Int
    fun get_ForceMediaToBeClosed(value0: COpaquePointer?): Int
    fun put_DisableConsumerDvdCompatibilityMode(value0: Short): Int
    fun get_DisableConsumerDvdCompatibilityMode(value0: COpaquePointer?): Int
    fun get_CurrentPhysicalMediaType(value0: COpaquePointer?): Int
    fun put_ClientName(value0: COpaquePointer?): Int
    fun get_ClientName(value0: COpaquePointer?): Int
    fun get_RequestedWriteSpeed(value0: COpaquePointer?): Int
    fun get_RequestedRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_CurrentWriteSpeed(value0: COpaquePointer?): Int
    fun get_CurrentRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_SupportedWriteSpeeds(supportedSpeeds: COpaquePointer?): Int
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: COpaquePointer?): Int
    fun put_ForceOverwrite(value0: Short): Int
    fun get_ForceOverwrite(value0: COpaquePointer?): Int
    fun get_MultisessionInterfaces(value0: COpaquePointer?): Int
    fun Write(data: COpaquePointer?): Int
    fun CancelWrite(): Int
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354153u, 0x9f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354153u, 0x9f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).IsRecorderSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).IsCurrentMediaSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_MediaPhysicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_MediaHeuristicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_SupportedMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).put_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2DataImpl).put_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2DataImpl).put_PostgapAlreadyInImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_PostgapAlreadyInImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_CurrentMediaStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_WriteProtectStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_TotalSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_FreeSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_NextWritableAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_StartAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_LastWrittenAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2DataImpl).put_ForceMediaToBeClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_ForceMediaToBeClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2DataImpl).put_DisableConsumerDvdCompatibilityMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_DisableConsumerDvdCompatibilityMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_CurrentPhysicalMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).put_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_RequestedWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_RequestedRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_CurrentWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_CurrentRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_SupportedWriteSpeeds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_SupportedWriteSpeedDescriptors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2DataImpl).put_ForceOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_ForceOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).get_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).Write(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataImpl).CancelWrite() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IDiscFormat2DataImpl).SetWriteSpeed(a0, a1) } },
            ))
        }
    }
}

private fun abiIDiscFormat2DataEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2DataEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2DataEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2DataEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2DataEventArgs(ptr: COpaquePointer) : IWriteEngine2EventArgs(ptr) {
    fun get_ElapsedTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2DataEventArgs_14(ptr, value0))
    fun get_ElapsedTime(value0: CValuesRef<*>?): Int = memScoped { get_ElapsedTime(value0?.getPointer(this)) }
    fun get_RemainingTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2DataEventArgs_15(ptr, value0))
    fun get_RemainingTime(value0: CValuesRef<*>?): Int = memScoped { get_RemainingTime(value0?.getPointer(this)) }
    fun get_TotalTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2DataEventArgs_16(ptr, value0))
    fun get_TotalTime(value0: CValuesRef<*>?): Int = memScoped { get_TotalTime(value0?.getPointer(this)) }
    fun get_CurrentAction(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2DataEventArgs_17(ptr, value0))
    fun get_CurrentAction(value0: CValuesRef<*>?): Int = memScoped { get_CurrentAction(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413du, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2DataEventArgsImpl : IWriteEngine2EventArgsImpl {
    fun get_ElapsedTime(value0: COpaquePointer?): Int
    fun get_RemainingTime(value0: COpaquePointer?): Int
    fun get_TotalTime(value0: COpaquePointer?): Int
    fun get_CurrentAction(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2735413du, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2735413du, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_StartLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_SectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_LastReadLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_LastWrittenLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_TotalSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_UsedSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_FreeSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_ElapsedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_RemainingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_TotalTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2DataEventArgsImpl).get_CurrentAction(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2Erase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2Erase_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2Erase_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDiscFormat2Erase(ptr: COpaquePointer) : IDiscFormat2(ptr) {
    fun put_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_12(ptr, value0))
    fun put_Recorder(value0: CValuesRef<*>?): Int = memScoped { put_Recorder(value0?.getPointer(this)) }
    fun get_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_13(ptr, value0))
    fun get_Recorder(value0: CValuesRef<*>?): Int = memScoped { get_Recorder(value0?.getPointer(this)) }
    fun put_FullErase(value0: Short): Int = checkHresult(abiIDiscFormat2Erase_14(ptr, value0))
    fun get_FullErase(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_15(ptr, value0))
    fun get_FullErase(value0: CValuesRef<*>?): Int = memScoped { get_FullErase(value0?.getPointer(this)) }
    fun get_CurrentPhysicalMediaType(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_16(ptr, value0))
    fun get_CurrentPhysicalMediaType(value0: CValuesRef<*>?): Int = memScoped { get_CurrentPhysicalMediaType(value0?.getPointer(this)) }
    fun put_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_17(ptr, value0))
    fun put_ClientName(value0: CValuesRef<*>?): Int = memScoped { put_ClientName(value0?.getPointer(this)) }
    fun get_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2Erase_18(ptr, value0))
    fun get_ClientName(value0: CValuesRef<*>?): Int = memScoped { get_ClientName(value0?.getPointer(this)) }
    fun EraseMedia(): Int = checkHresult(abiIDiscFormat2Erase_19(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354156u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2EraseImpl : IDiscFormat2Impl {
    fun put_Recorder(value0: COpaquePointer?): Int
    fun get_Recorder(value0: COpaquePointer?): Int
    fun put_FullErase(value0: Short): Int
    fun get_FullErase(value0: COpaquePointer?): Int
    fun get_CurrentPhysicalMediaType(value0: COpaquePointer?): Int
    fun put_ClientName(value0: COpaquePointer?): Int
    fun get_ClientName(value0: COpaquePointer?): Int
    fun EraseMedia(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354156u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354156u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).IsRecorderSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).IsCurrentMediaSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_MediaPhysicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_MediaHeuristicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_SupportedMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).put_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2EraseImpl).put_FullErase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_FullErase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_CurrentPhysicalMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).put_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2EraseImpl).EraseMedia() } },
            ))
        }
    }
}

private fun abiIDiscFormat2RawCD_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2RawCD_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDiscFormat2RawCD_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2RawCD_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2RawCD_17(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDiscFormat2RawCD_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2RawCD_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDiscFormat2RawCD_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCD_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2RawCD(ptr: COpaquePointer) : IDiscFormat2(ptr) {
    fun PrepareMedia(): Int = checkHresult(abiIDiscFormat2RawCD_12(ptr))
    fun WriteMedia(data: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_13(ptr, data))
    fun WriteMedia(data: CValuesRef<*>?): Int = memScoped { WriteMedia(data?.getPointer(this)) }
    fun WriteMedia2(data: CPointer<*>?, streamLeadInSectors: Int): Int = checkHresult(abiIDiscFormat2RawCD_14(ptr, data, streamLeadInSectors))
    fun WriteMedia2(data: CValuesRef<*>?, streamLeadInSectors: Int): Int = memScoped { WriteMedia2(data?.getPointer(this), streamLeadInSectors) }
    fun CancelWrite(): Int = checkHresult(abiIDiscFormat2RawCD_15(ptr))
    fun ReleaseMedia(): Int = checkHresult(abiIDiscFormat2RawCD_16(ptr))
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int = checkHresult(abiIDiscFormat2RawCD_17(ptr, RequestedSectorsPerSecond, RotationTypeIsPureCAV))
    fun put_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_18(ptr, value0))
    fun put_Recorder(value0: CValuesRef<*>?): Int = memScoped { put_Recorder(value0?.getPointer(this)) }
    fun get_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_19(ptr, value0))
    fun get_Recorder(value0: CValuesRef<*>?): Int = memScoped { get_Recorder(value0?.getPointer(this)) }
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int = checkHresult(abiIDiscFormat2RawCD_20(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_21(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CValuesRef<*>?): Int = memScoped { get_BufferUnderrunFreeDisabled(value0?.getPointer(this)) }
    fun get_StartOfNextSession(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_22(ptr, value0))
    fun get_StartOfNextSession(value0: CValuesRef<*>?): Int = memScoped { get_StartOfNextSession(value0?.getPointer(this)) }
    fun get_LastPossibleStartOfLeadout(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_23(ptr, value0))
    fun get_LastPossibleStartOfLeadout(value0: CValuesRef<*>?): Int = memScoped { get_LastPossibleStartOfLeadout(value0?.getPointer(this)) }
    fun get_CurrentPhysicalMediaType(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_24(ptr, value0))
    fun get_CurrentPhysicalMediaType(value0: CValuesRef<*>?): Int = memScoped { get_CurrentPhysicalMediaType(value0?.getPointer(this)) }
    fun get_SupportedSectorTypes(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_25(ptr, value0))
    fun get_SupportedSectorTypes(value0: CValuesRef<*>?): Int = memScoped { get_SupportedSectorTypes(value0?.getPointer(this)) }
    fun put_RequestedSectorType(value0: Int): Int = checkHresult(abiIDiscFormat2RawCD_26(ptr, value0))
    fun get_RequestedSectorType(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_27(ptr, value0))
    fun get_RequestedSectorType(value0: CValuesRef<*>?): Int = memScoped { get_RequestedSectorType(value0?.getPointer(this)) }
    fun put_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_28(ptr, value0))
    fun put_ClientName(value0: CValuesRef<*>?): Int = memScoped { put_ClientName(value0?.getPointer(this)) }
    fun get_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_29(ptr, value0))
    fun get_ClientName(value0: CValuesRef<*>?): Int = memScoped { get_ClientName(value0?.getPointer(this)) }
    fun get_RequestedWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_30(ptr, value0))
    fun get_RequestedWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_RequestedWriteSpeed(value0?.getPointer(this)) }
    fun get_RequestedRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_31(ptr, value0))
    fun get_RequestedRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_RequestedRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_CurrentWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_32(ptr, value0))
    fun get_CurrentWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_CurrentWriteSpeed(value0?.getPointer(this)) }
    fun get_CurrentRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_33(ptr, value0))
    fun get_CurrentRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_CurrentRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_SupportedWriteSpeeds(supportedSpeeds: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_34(ptr, supportedSpeeds))
    fun get_SupportedWriteSpeeds(supportedSpeeds: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeeds(supportedSpeeds?.getPointer(this)) }
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCD_35(ptr, supportedSpeedDescriptors))
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354155u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2RawCDImpl : IDiscFormat2Impl {
    fun PrepareMedia(): Int
    fun WriteMedia(data: COpaquePointer?): Int
    fun WriteMedia2(data: COpaquePointer?, streamLeadInSectors: Int): Int
    fun CancelWrite(): Int
    fun ReleaseMedia(): Int
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int
    fun put_Recorder(value0: COpaquePointer?): Int
    fun get_Recorder(value0: COpaquePointer?): Int
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int
    fun get_BufferUnderrunFreeDisabled(value0: COpaquePointer?): Int
    fun get_StartOfNextSession(value0: COpaquePointer?): Int
    fun get_LastPossibleStartOfLeadout(value0: COpaquePointer?): Int
    fun get_CurrentPhysicalMediaType(value0: COpaquePointer?): Int
    fun get_SupportedSectorTypes(value0: COpaquePointer?): Int
    fun put_RequestedSectorType(value0: Int): Int
    fun get_RequestedSectorType(value0: COpaquePointer?): Int
    fun put_ClientName(value0: COpaquePointer?): Int
    fun get_ClientName(value0: COpaquePointer?): Int
    fun get_RequestedWriteSpeed(value0: COpaquePointer?): Int
    fun get_RequestedRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_CurrentWriteSpeed(value0: COpaquePointer?): Int
    fun get_CurrentRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_SupportedWriteSpeeds(supportedSpeeds: COpaquePointer?): Int
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354155u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354155u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).IsRecorderSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).IsCurrentMediaSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_MediaPhysicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_MediaHeuristicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_SupportedMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).PrepareMedia() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).WriteMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDiscFormat2RawCDImpl).WriteMedia2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).CancelWrite() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).ReleaseMedia() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IDiscFormat2RawCDImpl).SetWriteSpeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).put_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2RawCDImpl).put_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_StartOfNextSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_LastPossibleStartOfLeadout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_CurrentPhysicalMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_SupportedSectorTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDiscFormat2RawCDImpl).put_RequestedSectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_RequestedSectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).put_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_RequestedWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_RequestedRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_CurrentWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_CurrentRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_SupportedWriteSpeeds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDImpl).get_SupportedWriteSpeedDescriptors(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2RawCDEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCDEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2RawCDEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2RawCDEventArgs(ptr: COpaquePointer) : IWriteEngine2EventArgs(ptr) {
    fun get_CurrentAction(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCDEventArgs_14(ptr, value0))
    fun get_CurrentAction(value0: CValuesRef<*>?): Int = memScoped { get_CurrentAction(value0?.getPointer(this)) }
    fun get_ElapsedTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCDEventArgs_15(ptr, value0))
    fun get_ElapsedTime(value0: CValuesRef<*>?): Int = memScoped { get_ElapsedTime(value0?.getPointer(this)) }
    fun get_RemainingTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2RawCDEventArgs_16(ptr, value0))
    fun get_RemainingTime(value0: CValuesRef<*>?): Int = memScoped { get_RemainingTime(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354143u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2RawCDEventArgsImpl : IWriteEngine2EventArgsImpl {
    fun get_CurrentAction(value0: COpaquePointer?): Int
    fun get_ElapsedTime(value0: COpaquePointer?): Int
    fun get_RemainingTime(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354143u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354143u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_StartLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_SectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_LastReadLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_LastWrittenLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_TotalSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_UsedSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_FreeSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_CurrentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_ElapsedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2RawCDEventArgsImpl).get_RemainingTime(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2TrackAtOnce_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2TrackAtOnce_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2TrackAtOnce_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscFormat2TrackAtOnce_16(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDiscFormat2TrackAtOnce_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_19(self: COpaquePointer?, a0: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2TrackAtOnce_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscFormat2TrackAtOnce_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnce_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2TrackAtOnce(ptr: COpaquePointer) : IDiscFormat2(ptr) {
    fun PrepareMedia(): Int = checkHresult(abiIDiscFormat2TrackAtOnce_12(ptr))
    fun AddAudioTrack(data: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_13(ptr, data))
    fun AddAudioTrack(data: CValuesRef<*>?): Int = memScoped { AddAudioTrack(data?.getPointer(this)) }
    fun CancelAddTrack(): Int = checkHresult(abiIDiscFormat2TrackAtOnce_14(ptr))
    fun ReleaseMedia(): Int = checkHresult(abiIDiscFormat2TrackAtOnce_15(ptr))
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int = checkHresult(abiIDiscFormat2TrackAtOnce_16(ptr, RequestedSectorsPerSecond, RotationTypeIsPureCAV))
    fun put_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_17(ptr, value0))
    fun put_Recorder(value0: CValuesRef<*>?): Int = memScoped { put_Recorder(value0?.getPointer(this)) }
    fun get_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_18(ptr, value0))
    fun get_Recorder(value0: CValuesRef<*>?): Int = memScoped { get_Recorder(value0?.getPointer(this)) }
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int = checkHresult(abiIDiscFormat2TrackAtOnce_19(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_20(ptr, value0))
    fun get_BufferUnderrunFreeDisabled(value0: CValuesRef<*>?): Int = memScoped { get_BufferUnderrunFreeDisabled(value0?.getPointer(this)) }
    fun get_NumberOfExistingTracks(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_21(ptr, value0))
    fun get_NumberOfExistingTracks(value0: CValuesRef<*>?): Int = memScoped { get_NumberOfExistingTracks(value0?.getPointer(this)) }
    fun get_TotalSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_22(ptr, value0))
    fun get_TotalSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_TotalSectorsOnMedia(value0?.getPointer(this)) }
    fun get_FreeSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_23(ptr, value0))
    fun get_FreeSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_FreeSectorsOnMedia(value0?.getPointer(this)) }
    fun get_UsedSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_24(ptr, value0))
    fun get_UsedSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_UsedSectorsOnMedia(value0?.getPointer(this)) }
    fun put_DoNotFinalizeMedia(value0: Short): Int = checkHresult(abiIDiscFormat2TrackAtOnce_25(ptr, value0))
    fun get_DoNotFinalizeMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_26(ptr, value0))
    fun get_DoNotFinalizeMedia(value0: CValuesRef<*>?): Int = memScoped { get_DoNotFinalizeMedia(value0?.getPointer(this)) }
    fun get_ExpectedTableOfContents(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_27(ptr, value0))
    fun get_ExpectedTableOfContents(value0: CValuesRef<*>?): Int = memScoped { get_ExpectedTableOfContents(value0?.getPointer(this)) }
    fun get_CurrentPhysicalMediaType(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_28(ptr, value0))
    fun get_CurrentPhysicalMediaType(value0: CValuesRef<*>?): Int = memScoped { get_CurrentPhysicalMediaType(value0?.getPointer(this)) }
    fun put_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_29(ptr, value0))
    fun put_ClientName(value0: CValuesRef<*>?): Int = memScoped { put_ClientName(value0?.getPointer(this)) }
    fun get_ClientName(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_30(ptr, value0))
    fun get_ClientName(value0: CValuesRef<*>?): Int = memScoped { get_ClientName(value0?.getPointer(this)) }
    fun get_RequestedWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_31(ptr, value0))
    fun get_RequestedWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_RequestedWriteSpeed(value0?.getPointer(this)) }
    fun get_RequestedRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_32(ptr, value0))
    fun get_RequestedRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_RequestedRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_CurrentWriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_33(ptr, value0))
    fun get_CurrentWriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_CurrentWriteSpeed(value0?.getPointer(this)) }
    fun get_CurrentRotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_34(ptr, value0))
    fun get_CurrentRotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_CurrentRotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_SupportedWriteSpeeds(supportedSpeeds: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_35(ptr, supportedSpeeds))
    fun get_SupportedWriteSpeeds(supportedSpeeds: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeeds(supportedSpeeds?.getPointer(this)) }
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnce_36(ptr, supportedSpeedDescriptors))
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: CValuesRef<*>?): Int = memScoped { get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354154u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2TrackAtOnceImpl : IDiscFormat2Impl {
    fun PrepareMedia(): Int
    fun AddAudioTrack(data: COpaquePointer?): Int
    fun CancelAddTrack(): Int
    fun ReleaseMedia(): Int
    fun SetWriteSpeed(RequestedSectorsPerSecond: Int, RotationTypeIsPureCAV: Short): Int
    fun put_Recorder(value0: COpaquePointer?): Int
    fun get_Recorder(value0: COpaquePointer?): Int
    fun put_BufferUnderrunFreeDisabled(value0: Short): Int
    fun get_BufferUnderrunFreeDisabled(value0: COpaquePointer?): Int
    fun get_NumberOfExistingTracks(value0: COpaquePointer?): Int
    fun get_TotalSectorsOnMedia(value0: COpaquePointer?): Int
    fun get_FreeSectorsOnMedia(value0: COpaquePointer?): Int
    fun get_UsedSectorsOnMedia(value0: COpaquePointer?): Int
    fun put_DoNotFinalizeMedia(value0: Short): Int
    fun get_DoNotFinalizeMedia(value0: COpaquePointer?): Int
    fun get_ExpectedTableOfContents(value0: COpaquePointer?): Int
    fun get_CurrentPhysicalMediaType(value0: COpaquePointer?): Int
    fun put_ClientName(value0: COpaquePointer?): Int
    fun get_ClientName(value0: COpaquePointer?): Int
    fun get_RequestedWriteSpeed(value0: COpaquePointer?): Int
    fun get_RequestedRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_CurrentWriteSpeed(value0: COpaquePointer?): Int
    fun get_CurrentRotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_SupportedWriteSpeeds(supportedSpeeds: COpaquePointer?): Int
    fun get_SupportedWriteSpeedDescriptors(supportedSpeedDescriptors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354154u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354154u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354152u, 0x8f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).IsRecorderSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).IsCurrentMediaSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_MediaPhysicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_MediaHeuristicallyBlank(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_SupportedMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).PrepareMedia() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).AddAudioTrack(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).CancelAddTrack() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).ReleaseMedia() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).SetWriteSpeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).put_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).put_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_BufferUnderrunFreeDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_NumberOfExistingTracks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_TotalSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_FreeSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_UsedSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).put_DoNotFinalizeMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_DoNotFinalizeMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_ExpectedTableOfContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_CurrentPhysicalMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).put_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_RequestedWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_RequestedRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_CurrentWriteSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_CurrentRotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_SupportedWriteSpeeds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceImpl).get_SupportedWriteSpeedDescriptors(a0) } },
            ))
        }
    }
}

private fun abiIDiscFormat2TrackAtOnceEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnceEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnceEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscFormat2TrackAtOnceEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscFormat2TrackAtOnceEventArgs(ptr: COpaquePointer) : IWriteEngine2EventArgs(ptr) {
    fun get_CurrentTrackNumber(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnceEventArgs_14(ptr, value0))
    fun get_CurrentTrackNumber(value0: CValuesRef<*>?): Int = memScoped { get_CurrentTrackNumber(value0?.getPointer(this)) }
    fun get_CurrentAction(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnceEventArgs_15(ptr, value0))
    fun get_CurrentAction(value0: CValuesRef<*>?): Int = memScoped { get_CurrentAction(value0?.getPointer(this)) }
    fun get_ElapsedTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnceEventArgs_16(ptr, value0))
    fun get_ElapsedTime(value0: CValuesRef<*>?): Int = memScoped { get_ElapsedTime(value0?.getPointer(this)) }
    fun get_RemainingTime(value0: CPointer<*>?): Int = checkHresult(abiIDiscFormat2TrackAtOnceEventArgs_17(ptr, value0))
    fun get_RemainingTime(value0: CValuesRef<*>?): Int = memScoped { get_RemainingTime(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354140u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscFormat2TrackAtOnceEventArgsImpl : IWriteEngine2EventArgsImpl {
    fun get_CurrentTrackNumber(value0: COpaquePointer?): Int
    fun get_CurrentAction(value0: COpaquePointer?): Int
    fun get_ElapsedTime(value0: COpaquePointer?): Int
    fun get_RemainingTime(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354140u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354140u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_StartLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_SectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_LastReadLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_LastWrittenLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_TotalSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_UsedSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_FreeSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_CurrentTrackNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_CurrentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_ElapsedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscFormat2TrackAtOnceEventArgsImpl).get_RemainingTime(a0) } },
            ))
        }
    }
}

private fun abiIDiscMaster_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscMaster_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscMaster_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscMaster_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscMaster_12(self: COpaquePointer?, a0: ULong): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIDiscMaster_13(self: COpaquePointer?, a0: UByte, a1: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDiscMaster_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDiscMaster(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(): Int = checkHresult(abiIDiscMaster_3(ptr))
    fun EnumDiscMasterFormats(ppEnum: CPointer<*>?): Int = checkHresult(abiIDiscMaster_4(ptr, ppEnum))
    fun EnumDiscMasterFormats(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDiscMasterFormats(ppEnum?.getPointer(this)) }
    fun GetActiveDiscMasterFormat(lpiid: CPointer<*>?): Int = checkHresult(abiIDiscMaster_5(ptr, lpiid))
    fun GetActiveDiscMasterFormat(lpiid: CValuesRef<*>?): Int = memScoped { GetActiveDiscMasterFormat(lpiid?.getPointer(this)) }
    fun SetActiveDiscMasterFormat(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIDiscMaster_6(ptr, riid, ppUnk))
    fun SetActiveDiscMasterFormat(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { SetActiveDiscMasterFormat(riid?.getPointer(this), ppUnk?.getPointer(this)) }
    fun EnumDiscRecorders(ppEnum: CPointer<*>?): Int = checkHresult(abiIDiscMaster_7(ptr, ppEnum))
    fun EnumDiscRecorders(ppEnum: CValuesRef<*>?): Int = memScoped { EnumDiscRecorders(ppEnum?.getPointer(this)) }
    fun GetActiveDiscRecorder(ppRecorder: CPointer<*>?): Int = checkHresult(abiIDiscMaster_8(ptr, ppRecorder))
    fun GetActiveDiscRecorder(ppRecorder: CValuesRef<*>?): Int = memScoped { GetActiveDiscRecorder(ppRecorder?.getPointer(this)) }
    fun SetActiveDiscRecorder(pRecorder: CPointer<*>?): Int = checkHresult(abiIDiscMaster_9(ptr, pRecorder))
    fun SetActiveDiscRecorder(pRecorder: CValuesRef<*>?): Int = memScoped { SetActiveDiscRecorder(pRecorder?.getPointer(this)) }
    fun ClearFormatContent(): Int = checkHresult(abiIDiscMaster_10(ptr))
    fun ProgressAdvise(pEvents: CPointer<*>?, pvCookie: CPointer<*>?): Int = checkHresult(abiIDiscMaster_11(ptr, pEvents, pvCookie))
    fun ProgressAdvise(pEvents: CValuesRef<*>?, pvCookie: CValuesRef<*>?): Int = memScoped { ProgressAdvise(pEvents?.getPointer(this), pvCookie?.getPointer(this)) }
    fun ProgressUnadvise(vCookie: ULong): Int = checkHresult(abiIDiscMaster_12(ptr, vCookie))
    fun RecordDisc(bSimulate: UByte, bEjectAfterBurn: UByte): Int = checkHresult(abiIDiscMaster_13(ptr, bSimulate, bEjectAfterBurn))
    fun Close(): Int = checkHresult(abiIDiscMaster_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520cca62u, 0x51a5u, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IDiscMasterImpl {
    fun Open(): Int
    fun EnumDiscMasterFormats(ppEnum: COpaquePointer?): Int
    fun GetActiveDiscMasterFormat(lpiid: COpaquePointer?): Int
    fun SetActiveDiscMasterFormat(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun EnumDiscRecorders(ppEnum: COpaquePointer?): Int
    fun GetActiveDiscRecorder(ppRecorder: COpaquePointer?): Int
    fun SetActiveDiscRecorder(pRecorder: COpaquePointer?): Int
    fun ClearFormatContent(): Int
    fun ProgressAdvise(pEvents: COpaquePointer?, pvCookie: COpaquePointer?): Int
    fun ProgressUnadvise(vCookie: ULong): Int
    fun RecordDisc(bSimulate: UByte, bEjectAfterBurn: UByte): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520cca62u, 0x51a5u, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x520cca62u, 0x51a5u, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).Open() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).EnumDiscMasterFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).GetActiveDiscMasterFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).SetActiveDiscMasterFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).EnumDiscRecorders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).GetActiveDiscRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).SetActiveDiscRecorder(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).ClearFormatContent() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).ProgressAdvise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDiscMasterImpl).ProgressUnadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: UByte -> implemented(self) { (it as IDiscMasterImpl).RecordDisc(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscMasterImpl).Close() } },
            ))
        }
    }
}

private fun abiIDiscMaster2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDiscMaster2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMaster2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscMaster2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppunk: CPointer<*>?): Int = checkHresult(abiIDiscMaster2_7(ptr, ppunk))
    fun get__NewEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppunk?.getPointer(this)) }
    fun get_Item(index: Int, value0: CPointer<*>?): Int = checkHresult(abiIDiscMaster2_8(ptr, index, value0))
    fun get_Item(index: Int, value0: CValuesRef<*>?): Int = memScoped { get_Item(index, value0?.getPointer(this)) }
    fun get_Count(value0: CPointer<*>?): Int = checkHresult(abiIDiscMaster2_9(ptr, value0))
    fun get_Count(value0: CValuesRef<*>?): Int = memScoped { get_Count(value0?.getPointer(this)) }
    fun get_IsSupportedEnvironment(value0: CPointer<*>?): Int = checkHresult(abiIDiscMaster2_10(ptr, value0))
    fun get_IsSupportedEnvironment(value0: CValuesRef<*>?): Int = memScoped { get_IsSupportedEnvironment(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354130u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscMaster2Impl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppunk: COpaquePointer?): Int
    fun get_Item(index: Int, value0: COpaquePointer?): Int
    fun get_Count(value0: COpaquePointer?): Int
    fun get_IsSupportedEnvironment(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354130u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354130u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMaster2Impl).get_IsSupportedEnvironment(a0) } },
            ))
        }
    }
}

private fun abiIDiscMasterProgressEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscMasterProgressEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscMasterProgressEvents_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDiscMasterProgressEvents_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDiscMasterProgressEvents_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDiscMasterProgressEvents_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDiscMasterProgressEvents_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDiscMasterProgressEvents_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDiscMasterProgressEvents_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDiscMasterProgressEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryCancel(pbCancel: CPointer<*>?): Int = checkHresult(abiIDiscMasterProgressEvents_3(ptr, pbCancel))
    fun QueryCancel(pbCancel: CValuesRef<*>?): Int = memScoped { QueryCancel(pbCancel?.getPointer(this)) }
    fun NotifyPnPActivity(): Int = checkHresult(abiIDiscMasterProgressEvents_4(ptr))
    fun NotifyAddProgress(nCompletedSteps: Int, nTotalSteps: Int): Int = checkHresult(abiIDiscMasterProgressEvents_5(ptr, nCompletedSteps, nTotalSteps))
    fun NotifyBlockProgress(nCompleted: Int, nTotal: Int): Int = checkHresult(abiIDiscMasterProgressEvents_6(ptr, nCompleted, nTotal))
    fun NotifyTrackProgress(nCurrentTrack: Int, nTotalTracks: Int): Int = checkHresult(abiIDiscMasterProgressEvents_7(ptr, nCurrentTrack, nTotalTracks))
    fun NotifyPreparingBurn(nEstimatedSeconds: Int): Int = checkHresult(abiIDiscMasterProgressEvents_8(ptr, nEstimatedSeconds))
    fun NotifyClosingDisc(nEstimatedSeconds: Int): Int = checkHresult(abiIDiscMasterProgressEvents_9(ptr, nEstimatedSeconds))
    fun NotifyBurnComplete(status: Int): Int = checkHresult(abiIDiscMasterProgressEvents_10(ptr, status))
    fun NotifyEraseComplete(status: Int): Int = checkHresult(abiIDiscMasterProgressEvents_11(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec9e51c1u, 0x4e5du, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IDiscMasterProgressEventsImpl {
    fun QueryCancel(pbCancel: COpaquePointer?): Int
    fun NotifyPnPActivity(): Int
    fun NotifyAddProgress(nCompletedSteps: Int, nTotalSteps: Int): Int
    fun NotifyBlockProgress(nCompleted: Int, nTotal: Int): Int
    fun NotifyTrackProgress(nCurrentTrack: Int, nTotalTracks: Int): Int
    fun NotifyPreparingBurn(nEstimatedSeconds: Int): Int
    fun NotifyClosingDisc(nEstimatedSeconds: Int): Int
    fun NotifyBurnComplete(status: Int): Int
    fun NotifyEraseComplete(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec9e51c1u, 0x4e5du, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec9e51c1u, 0x4e5du, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscMasterProgressEventsImpl).QueryCancel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyPnPActivity() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyAddProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyBlockProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyTrackProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyPreparingBurn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyClosingDisc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyBurnComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDiscMasterProgressEventsImpl).NotifyEraseComplete(a0) } },
            ))
        }
    }
}

private fun abiIDiscRecorder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIDiscRecorder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDiscRecorder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDiscRecorder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscRecorder_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDiscRecorder_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiscRecorder_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDiscRecorder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pbyUniqueID: CPointer<*>?, nulIDSize: UInt, nulDriveNumber: UInt): Int = checkHresult(abiIDiscRecorder_3(ptr, pbyUniqueID, nulIDSize, nulDriveNumber))
    fun Init(pbyUniqueID: CValuesRef<*>?, nulIDSize: UInt, nulDriveNumber: UInt): Int = memScoped { Init(pbyUniqueID?.getPointer(this), nulIDSize, nulDriveNumber) }
    fun GetRecorderGUID(pbyUniqueID: CPointer<*>?, ulBufferSize: UInt, pulReturnSizeRequired: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_4(ptr, pbyUniqueID, ulBufferSize, pulReturnSizeRequired))
    fun GetRecorderGUID(pbyUniqueID: CValuesRef<*>?, ulBufferSize: UInt, pulReturnSizeRequired: CValuesRef<*>?): Int = memScoped { GetRecorderGUID(pbyUniqueID?.getPointer(this), ulBufferSize, pulReturnSizeRequired?.getPointer(this)) }
    fun GetRecorderType(fTypeCode: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_5(ptr, fTypeCode))
    fun GetRecorderType(fTypeCode: CValuesRef<*>?): Int = memScoped { GetRecorderType(fTypeCode?.getPointer(this)) }
    fun GetDisplayNames(pbstrVendorID: CPointer<*>?, pbstrProductID: CPointer<*>?, pbstrRevision: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_6(ptr, pbstrVendorID, pbstrProductID, pbstrRevision))
    fun GetDisplayNames(pbstrVendorID: CValuesRef<*>?, pbstrProductID: CValuesRef<*>?, pbstrRevision: CValuesRef<*>?): Int = memScoped { GetDisplayNames(pbstrVendorID?.getPointer(this), pbstrProductID?.getPointer(this), pbstrRevision?.getPointer(this)) }
    fun GetBasePnPID(pbstrBasePnPID: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_7(ptr, pbstrBasePnPID))
    fun GetBasePnPID(pbstrBasePnPID: CValuesRef<*>?): Int = memScoped { GetBasePnPID(pbstrBasePnPID?.getPointer(this)) }
    fun GetPath(pbstrPath: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_8(ptr, pbstrPath))
    fun GetPath(pbstrPath: CValuesRef<*>?): Int = memScoped { GetPath(pbstrPath?.getPointer(this)) }
    fun GetRecorderProperties(ppPropStg: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_9(ptr, ppPropStg))
    fun GetRecorderProperties(ppPropStg: CValuesRef<*>?): Int = memScoped { GetRecorderProperties(ppPropStg?.getPointer(this)) }
    fun SetRecorderProperties(pPropStg: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_10(ptr, pPropStg))
    fun SetRecorderProperties(pPropStg: CValuesRef<*>?): Int = memScoped { SetRecorderProperties(pPropStg?.getPointer(this)) }
    fun GetRecorderState(pulDevStateFlags: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_11(ptr, pulDevStateFlags))
    fun GetRecorderState(pulDevStateFlags: CValuesRef<*>?): Int = memScoped { GetRecorderState(pulDevStateFlags?.getPointer(this)) }
    fun OpenExclusive(): Int = checkHresult(abiIDiscRecorder_12(ptr))
    fun QueryMediaType(fMediaType: CPointer<*>?, fMediaFlags: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_13(ptr, fMediaType, fMediaFlags))
    fun QueryMediaType(fMediaType: CValuesRef<*>?, fMediaFlags: CValuesRef<*>?): Int = memScoped { QueryMediaType(fMediaType?.getPointer(this), fMediaFlags?.getPointer(this)) }
    fun QueryMediaInfo(pbSessions: CPointer<*>?, pbLastTrack: CPointer<*>?, ulStartAddress: CPointer<*>?, ulNextWritable: CPointer<*>?, ulFreeBlocks: CPointer<*>?): Int = checkHresult(abiIDiscRecorder_14(ptr, pbSessions, pbLastTrack, ulStartAddress, ulNextWritable, ulFreeBlocks))
    fun QueryMediaInfo(pbSessions: CValuesRef<*>?, pbLastTrack: CValuesRef<*>?, ulStartAddress: CValuesRef<*>?, ulNextWritable: CValuesRef<*>?, ulFreeBlocks: CValuesRef<*>?): Int = memScoped { QueryMediaInfo(pbSessions?.getPointer(this), pbLastTrack?.getPointer(this), ulStartAddress?.getPointer(this), ulNextWritable?.getPointer(this), ulFreeBlocks?.getPointer(this)) }
    fun Eject(): Int = checkHresult(abiIDiscRecorder_15(ptr))
    fun Erase(bFullErase: UByte): Int = checkHresult(abiIDiscRecorder_16(ptr, bFullErase))
    fun Close(): Int = checkHresult(abiIDiscRecorder_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ac9776u, 0xca88u, 0x4cf2u, 0x894e09598c078a41uL)
    }
}

interface IDiscRecorderImpl {
    fun Init(pbyUniqueID: COpaquePointer?, nulIDSize: UInt, nulDriveNumber: UInt): Int
    fun GetRecorderGUID(pbyUniqueID: COpaquePointer?, ulBufferSize: UInt, pulReturnSizeRequired: COpaquePointer?): Int
    fun GetRecorderType(fTypeCode: COpaquePointer?): Int
    fun GetDisplayNames(pbstrVendorID: COpaquePointer?, pbstrProductID: COpaquePointer?, pbstrRevision: COpaquePointer?): Int
    fun GetBasePnPID(pbstrBasePnPID: COpaquePointer?): Int
    fun GetPath(pbstrPath: COpaquePointer?): Int
    fun GetRecorderProperties(ppPropStg: COpaquePointer?): Int
    fun SetRecorderProperties(pPropStg: COpaquePointer?): Int
    fun GetRecorderState(pulDevStateFlags: COpaquePointer?): Int
    fun OpenExclusive(): Int
    fun QueryMediaType(fMediaType: COpaquePointer?, fMediaFlags: COpaquePointer?): Int
    fun QueryMediaInfo(pbSessions: COpaquePointer?, pbLastTrack: COpaquePointer?, ulStartAddress: COpaquePointer?, ulNextWritable: COpaquePointer?, ulFreeBlocks: COpaquePointer?): Int
    fun Eject(): Int
    fun Erase(bFullErase: UByte): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ac9776u, 0xca88u, 0x4cf2u, 0x894e09598c078a41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85ac9776u, 0xca88u, 0x4cf2u, 0x894e09598c078a41uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IDiscRecorderImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetRecorderGUID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetRecorderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetDisplayNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetBasePnPID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetRecorderProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).SetRecorderProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).GetRecorderState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).OpenExclusive() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).QueryMediaType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).QueryMediaInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).Eject() } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IDiscRecorderImpl).Erase(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorderImpl).Close() } },
            ))
        }
    }
}

private fun abiIDiscRecorder2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder2_9(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDiscRecorder2_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder2_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder2_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiscRecorder2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscRecorder2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun EjectMedia(): Int = checkHresult(abiIDiscRecorder2_7(ptr))
    fun CloseTray(): Int = checkHresult(abiIDiscRecorder2_8(ptr))
    fun AcquireExclusiveAccess(force: Short, __MIDL__IDiscRecorder20000: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_9(ptr, force, __MIDL__IDiscRecorder20000))
    fun AcquireExclusiveAccess(force: Short, __MIDL__IDiscRecorder20000: CValuesRef<*>?): Int = memScoped { AcquireExclusiveAccess(force, __MIDL__IDiscRecorder20000?.getPointer(this)) }
    fun ReleaseExclusiveAccess(): Int = checkHresult(abiIDiscRecorder2_10(ptr))
    fun DisableMcn(): Int = checkHresult(abiIDiscRecorder2_11(ptr))
    fun EnableMcn(): Int = checkHresult(abiIDiscRecorder2_12(ptr))
    fun InitializeDiscRecorder(recorderUniqueId: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_13(ptr, recorderUniqueId))
    fun InitializeDiscRecorder(recorderUniqueId: CValuesRef<*>?): Int = memScoped { InitializeDiscRecorder(recorderUniqueId?.getPointer(this)) }
    fun get_ActiveDiscRecorder(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_14(ptr, value0))
    fun get_ActiveDiscRecorder(value0: CValuesRef<*>?): Int = memScoped { get_ActiveDiscRecorder(value0?.getPointer(this)) }
    fun get_VendorId(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_15(ptr, value0))
    fun get_VendorId(value0: CValuesRef<*>?): Int = memScoped { get_VendorId(value0?.getPointer(this)) }
    fun get_ProductId(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_16(ptr, value0))
    fun get_ProductId(value0: CValuesRef<*>?): Int = memScoped { get_ProductId(value0?.getPointer(this)) }
    fun get_ProductRevision(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_17(ptr, value0))
    fun get_ProductRevision(value0: CValuesRef<*>?): Int = memScoped { get_ProductRevision(value0?.getPointer(this)) }
    fun get_VolumeName(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_18(ptr, value0))
    fun get_VolumeName(value0: CValuesRef<*>?): Int = memScoped { get_VolumeName(value0?.getPointer(this)) }
    fun get_VolumePathNames(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_19(ptr, value0))
    fun get_VolumePathNames(value0: CValuesRef<*>?): Int = memScoped { get_VolumePathNames(value0?.getPointer(this)) }
    fun get_DeviceCanLoadMedia(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_20(ptr, value0))
    fun get_DeviceCanLoadMedia(value0: CValuesRef<*>?): Int = memScoped { get_DeviceCanLoadMedia(value0?.getPointer(this)) }
    fun get_LegacyDeviceNumber(legacyDeviceNumber: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_21(ptr, legacyDeviceNumber))
    fun get_LegacyDeviceNumber(legacyDeviceNumber: CValuesRef<*>?): Int = memScoped { get_LegacyDeviceNumber(legacyDeviceNumber?.getPointer(this)) }
    fun get_SupportedFeaturePages(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_22(ptr, value0))
    fun get_SupportedFeaturePages(value0: CValuesRef<*>?): Int = memScoped { get_SupportedFeaturePages(value0?.getPointer(this)) }
    fun get_CurrentFeaturePages(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_23(ptr, value0))
    fun get_CurrentFeaturePages(value0: CValuesRef<*>?): Int = memScoped { get_CurrentFeaturePages(value0?.getPointer(this)) }
    fun get_SupportedProfiles(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_24(ptr, value0))
    fun get_SupportedProfiles(value0: CValuesRef<*>?): Int = memScoped { get_SupportedProfiles(value0?.getPointer(this)) }
    fun get_CurrentProfiles(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_25(ptr, value0))
    fun get_CurrentProfiles(value0: CValuesRef<*>?): Int = memScoped { get_CurrentProfiles(value0?.getPointer(this)) }
    fun get_SupportedModePages(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_26(ptr, value0))
    fun get_SupportedModePages(value0: CValuesRef<*>?): Int = memScoped { get_SupportedModePages(value0?.getPointer(this)) }
    fun get_ExclusiveAccessOwner(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2_27(ptr, value0))
    fun get_ExclusiveAccessOwner(value0: CValuesRef<*>?): Int = memScoped { get_ExclusiveAccessOwner(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354133u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscRecorder2Impl : windows.win32.system.com.IDispatchImpl {
    fun EjectMedia(): Int
    fun CloseTray(): Int
    fun AcquireExclusiveAccess(force: Short, __MIDL__IDiscRecorder20000: COpaquePointer?): Int
    fun ReleaseExclusiveAccess(): Int
    fun DisableMcn(): Int
    fun EnableMcn(): Int
    fun InitializeDiscRecorder(recorderUniqueId: COpaquePointer?): Int
    fun get_ActiveDiscRecorder(value0: COpaquePointer?): Int
    fun get_VendorId(value0: COpaquePointer?): Int
    fun get_ProductId(value0: COpaquePointer?): Int
    fun get_ProductRevision(value0: COpaquePointer?): Int
    fun get_VolumeName(value0: COpaquePointer?): Int
    fun get_VolumePathNames(value0: COpaquePointer?): Int
    fun get_DeviceCanLoadMedia(value0: COpaquePointer?): Int
    fun get_LegacyDeviceNumber(legacyDeviceNumber: COpaquePointer?): Int
    fun get_SupportedFeaturePages(value0: COpaquePointer?): Int
    fun get_CurrentFeaturePages(value0: COpaquePointer?): Int
    fun get_SupportedProfiles(value0: COpaquePointer?): Int
    fun get_CurrentProfiles(value0: COpaquePointer?): Int
    fun get_SupportedModePages(value0: COpaquePointer?): Int
    fun get_ExclusiveAccessOwner(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354133u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354133u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).EjectMedia() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).CloseTray() } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).AcquireExclusiveAccess(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).ReleaseExclusiveAccess() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).DisableMcn() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).EnableMcn() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).InitializeDiscRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_ActiveDiscRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_VendorId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_ProductId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_ProductRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_VolumePathNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_DeviceCanLoadMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_LegacyDeviceNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_SupportedFeaturePages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_CurrentFeaturePages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_SupportedProfiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_CurrentProfiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_SupportedModePages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2Impl).get_ExclusiveAccessOwner(a0) } },
            ))
        }
    }
}

private fun abiIDiscRecorder2Ex_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIDiscRecorder2Ex_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIDiscRecorder2Ex_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6))

private fun abiIDiscRecorder2Ex_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5))

private fun abiIDiscRecorder2Ex_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIDiscRecorder2Ex_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscRecorder2Ex_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscRecorder2Ex_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiscRecorder2Ex_11(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIDiscRecorder2Ex_12(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIDiscRecorder2Ex_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIDiscRecorder2Ex_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIDiscRecorder2Ex_15(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDiscRecorder2Ex_16(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDiscRecorder2Ex_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDiscRecorder2Ex_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2Ex_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiscRecorder2Ex_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiscRecorder2Ex(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendCommandNoData(Cdb: CPointer<*>?, CdbSize: UInt, SenseBuffer: CPointer<*>?, Timeout: UInt): Int = checkHresult(abiIDiscRecorder2Ex_3(ptr, Cdb, CdbSize, SenseBuffer, Timeout))
    fun SendCommandNoData(Cdb: CValuesRef<*>?, CdbSize: UInt, SenseBuffer: CValuesRef<*>?, Timeout: UInt): Int = memScoped { SendCommandNoData(Cdb?.getPointer(this), CdbSize, SenseBuffer?.getPointer(this), Timeout) }
    fun SendCommandSendDataToDevice(Cdb: CPointer<*>?, CdbSize: UInt, SenseBuffer: CPointer<*>?, Timeout: UInt, Buffer: CPointer<*>?, BufferSize: UInt): Int = checkHresult(abiIDiscRecorder2Ex_4(ptr, Cdb, CdbSize, SenseBuffer, Timeout, Buffer, BufferSize))
    fun SendCommandSendDataToDevice(Cdb: CValuesRef<*>?, CdbSize: UInt, SenseBuffer: CValuesRef<*>?, Timeout: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt): Int = memScoped { SendCommandSendDataToDevice(Cdb?.getPointer(this), CdbSize, SenseBuffer?.getPointer(this), Timeout, Buffer?.getPointer(this), BufferSize) }
    fun SendCommandGetDataFromDevice(Cdb: CPointer<*>?, CdbSize: UInt, SenseBuffer: CPointer<*>?, Timeout: UInt, Buffer: CPointer<*>?, BufferSize: UInt, BufferFetched: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_5(ptr, Cdb, CdbSize, SenseBuffer, Timeout, Buffer, BufferSize, BufferFetched))
    fun SendCommandGetDataFromDevice(Cdb: CValuesRef<*>?, CdbSize: UInt, SenseBuffer: CValuesRef<*>?, Timeout: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt, BufferFetched: CValuesRef<*>?): Int = memScoped { SendCommandGetDataFromDevice(Cdb?.getPointer(this), CdbSize, SenseBuffer?.getPointer(this), Timeout, Buffer?.getPointer(this), BufferSize, BufferFetched?.getPointer(this)) }
    fun ReadDvdStructure(format: UInt, address0: UInt, layer: UInt, agid: UInt, data: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_6(ptr, format, address0, layer, agid, data, count))
    fun ReadDvdStructure(format: UInt, address0: UInt, layer: UInt, agid: UInt, data: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { ReadDvdStructure(format, address0, layer, agid, data?.getPointer(this), count?.getPointer(this)) }
    fun SendDvdStructure(format: UInt, data: CPointer<*>?, count: UInt): Int = checkHresult(abiIDiscRecorder2Ex_7(ptr, format, data, count))
    fun SendDvdStructure(format: UInt, data: CValuesRef<*>?, count: UInt): Int = memScoped { SendDvdStructure(format, data?.getPointer(this), count) }
    fun GetAdapterDescriptor(data: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_8(ptr, data, byteSize))
    fun GetAdapterDescriptor(data: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetAdapterDescriptor(data?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetDeviceDescriptor(data: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_9(ptr, data, byteSize))
    fun GetDeviceDescriptor(data: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetDeviceDescriptor(data?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetDiscInformation(discInformation: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_10(ptr, discInformation, byteSize))
    fun GetDiscInformation(discInformation: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetDiscInformation(discInformation?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetTrackInformation(address0: UInt, addressType: Int, trackInformation: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_11(ptr, address0, addressType, trackInformation, byteSize))
    fun GetTrackInformation(address0: UInt, addressType: Int, trackInformation: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetTrackInformation(address0, addressType, trackInformation?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetFeaturePage(requestedFeature: Int, currentFeatureOnly: UByte, featureData: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_12(ptr, requestedFeature, currentFeatureOnly, featureData, byteSize))
    fun GetFeaturePage(requestedFeature: Int, currentFeatureOnly: UByte, featureData: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetFeaturePage(requestedFeature, currentFeatureOnly, featureData?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetModePage(requestedModePage: Int, requestType: Int, modePageData: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_13(ptr, requestedModePage, requestType, modePageData, byteSize))
    fun GetModePage(requestedModePage: Int, requestType: Int, modePageData: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetModePage(requestedModePage, requestType, modePageData?.getPointer(this), byteSize?.getPointer(this)) }
    fun SetModePage(requestType: Int, data: CPointer<*>?, byteSize: UInt): Int = checkHresult(abiIDiscRecorder2Ex_14(ptr, requestType, data, byteSize))
    fun SetModePage(requestType: Int, data: CValuesRef<*>?, byteSize: UInt): Int = memScoped { SetModePage(requestType, data?.getPointer(this), byteSize) }
    fun GetSupportedFeaturePages(currentFeatureOnly: UByte, featureData: CPointer<*>?, byteSize: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_15(ptr, currentFeatureOnly, featureData, byteSize))
    fun GetSupportedFeaturePages(currentFeatureOnly: UByte, featureData: CValuesRef<*>?, byteSize: CValuesRef<*>?): Int = memScoped { GetSupportedFeaturePages(currentFeatureOnly, featureData?.getPointer(this), byteSize?.getPointer(this)) }
    fun GetSupportedProfiles(currentOnly: UByte, profileTypes: CPointer<*>?, validProfiles: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_16(ptr, currentOnly, profileTypes, validProfiles))
    fun GetSupportedProfiles(currentOnly: UByte, profileTypes: CValuesRef<*>?, validProfiles: CValuesRef<*>?): Int = memScoped { GetSupportedProfiles(currentOnly, profileTypes?.getPointer(this), validProfiles?.getPointer(this)) }
    fun GetSupportedModePages(requestType: Int, modePageTypes: CPointer<*>?, validPages: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_17(ptr, requestType, modePageTypes, validPages))
    fun GetSupportedModePages(requestType: Int, modePageTypes: CValuesRef<*>?, validPages: CValuesRef<*>?): Int = memScoped { GetSupportedModePages(requestType, modePageTypes?.getPointer(this), validPages?.getPointer(this)) }
    fun GetByteAlignmentMask(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_18(ptr, value0))
    fun GetByteAlignmentMask(value0: CValuesRef<*>?): Int = memScoped { GetByteAlignmentMask(value0?.getPointer(this)) }
    fun GetMaximumNonPageAlignedTransferSize(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_19(ptr, value0))
    fun GetMaximumNonPageAlignedTransferSize(value0: CValuesRef<*>?): Int = memScoped { GetMaximumNonPageAlignedTransferSize(value0?.getPointer(this)) }
    fun GetMaximumPageAlignedTransferSize(value0: CPointer<*>?): Int = checkHresult(abiIDiscRecorder2Ex_20(ptr, value0))
    fun GetMaximumPageAlignedTransferSize(value0: CValuesRef<*>?): Int = memScoped { GetMaximumPageAlignedTransferSize(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354132u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IDiscRecorder2ExImpl {
    fun SendCommandNoData(Cdb: COpaquePointer?, CdbSize: UInt, SenseBuffer: COpaquePointer?, Timeout: UInt): Int
    fun SendCommandSendDataToDevice(Cdb: COpaquePointer?, CdbSize: UInt, SenseBuffer: COpaquePointer?, Timeout: UInt, Buffer: COpaquePointer?, BufferSize: UInt): Int
    fun SendCommandGetDataFromDevice(Cdb: COpaquePointer?, CdbSize: UInt, SenseBuffer: COpaquePointer?, Timeout: UInt, Buffer: COpaquePointer?, BufferSize: UInt, BufferFetched: COpaquePointer?): Int
    fun ReadDvdStructure(format: UInt, address0: UInt, layer: UInt, agid: UInt, data: COpaquePointer?, count: COpaquePointer?): Int
    fun SendDvdStructure(format: UInt, data: COpaquePointer?, count: UInt): Int
    fun GetAdapterDescriptor(data: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetDeviceDescriptor(data: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetDiscInformation(discInformation: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetTrackInformation(address0: UInt, addressType: Int, trackInformation: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetFeaturePage(requestedFeature: Int, currentFeatureOnly: UByte, featureData: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetModePage(requestedModePage: Int, requestType: Int, modePageData: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun SetModePage(requestType: Int, data: COpaquePointer?, byteSize: UInt): Int
    fun GetSupportedFeaturePages(currentFeatureOnly: UByte, featureData: COpaquePointer?, byteSize: COpaquePointer?): Int
    fun GetSupportedProfiles(currentOnly: UByte, profileTypes: COpaquePointer?, validProfiles: COpaquePointer?): Int
    fun GetSupportedModePages(requestType: Int, modePageTypes: COpaquePointer?, validPages: COpaquePointer?): Int
    fun GetByteAlignmentMask(value0: COpaquePointer?): Int
    fun GetMaximumNonPageAlignedTransferSize(value0: COpaquePointer?): Int
    fun GetMaximumPageAlignedTransferSize(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354132u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354132u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDiscRecorder2ExImpl).SendCommandNoData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IDiscRecorder2ExImpl).SendCommandSendDataToDevice(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).SendCommandGetDataFromDevice(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).ReadDvdStructure(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDiscRecorder2ExImpl).SendDvdStructure(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetAdapterDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetDeviceDescriptor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetDiscInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetTrackInformation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UByte, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetFeaturePage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetModePage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDiscRecorder2ExImpl).SetModePage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetSupportedFeaturePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetSupportedProfiles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetSupportedModePages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetByteAlignmentMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetMaximumNonPageAlignedTransferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiscRecorder2ExImpl).GetMaximumPageAlignedTransferSize(a0) } },
            ))
        }
    }
}

private fun abiIEnumDiscMasterFormats_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDiscMasterFormats_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDiscMasterFormats_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDiscMasterFormats_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDiscMasterFormats(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFormats: UInt, lpiidFormatID: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumDiscMasterFormats_3(ptr, cFormats, lpiidFormatID, pcFetched))
    fun Next(cFormats: UInt, lpiidFormatID: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFormats, lpiidFormatID?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cFormats: UInt): Int = checkHresult(abiIEnumDiscMasterFormats_4(ptr, cFormats))
    fun Reset(): Int = checkHresult(abiIEnumDiscMasterFormats_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDiscMasterFormats_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddf445e1u, 0x54bau, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IEnumDiscMasterFormatsImpl {
    fun Next(cFormats: UInt, lpiidFormatID: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cFormats: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddf445e1u, 0x54bau, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xddf445e1u, 0x54bau, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDiscMasterFormatsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDiscMasterFormatsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDiscMasterFormatsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDiscMasterFormatsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDiscRecorders_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDiscRecorders_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDiscRecorders_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDiscRecorders_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDiscRecorders(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cRecorders: UInt, ppRecorder: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumDiscRecorders_3(ptr, cRecorders, ppRecorder, pcFetched))
    fun Next(cRecorders: UInt, ppRecorder: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cRecorders, ppRecorder?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cRecorders: UInt): Int = checkHresult(abiIEnumDiscRecorders_4(ptr, cRecorders))
    fun Reset(): Int = checkHresult(abiIEnumDiscRecorders_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDiscRecorders_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b1921e1u, 0x54acu, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IEnumDiscRecordersImpl {
    fun Next(cRecorders: UInt, ppRecorder: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cRecorders: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b1921e1u, 0x54acu, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b1921e1u, 0x54acu, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDiscRecordersImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDiscRecordersImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDiscRecordersImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDiscRecordersImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumFsiItems_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumFsiItems_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumFsiItems_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumFsiItems_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumFsiItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumFsiItems_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumFsiItems_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumFsiItems_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumFsiItems_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdau, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IEnumFsiItemsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdau, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fdau, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumFsiItemsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumFsiItemsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumFsiItemsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumFsiItemsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumProgressItems_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumProgressItems_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumProgressItems_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumProgressItems_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumProgressItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumProgressItems_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumProgressItems_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumProgressItems_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumProgressItems_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd6u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IEnumProgressItemsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd6u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd6u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumProgressItemsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumProgressItemsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumProgressItemsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumProgressItemsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIFileSystemImage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFileSystemImage_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFileSystemImage_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileSystemImage_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileSystemImage_43(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFileSystemImage_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_46(self: COpaquePointer?, a0: Int): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFileSystemImage_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFileSystemImage_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileSystemImage_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileSystemImage_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_54(self: COpaquePointer?, a0: Short): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFileSystemImage_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFileSystemImage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Root(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_7(ptr, pVal))
    fun get_Root(pVal: CValuesRef<*>?): Int = memScoped { get_Root(pVal?.getPointer(this)) }
    fun get_SessionStartBlock(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_8(ptr, pVal))
    fun get_SessionStartBlock(pVal: CValuesRef<*>?): Int = memScoped { get_SessionStartBlock(pVal?.getPointer(this)) }
    fun put_SessionStartBlock(newVal: Int): Int = checkHresult(abiIFileSystemImage_9(ptr, newVal))
    fun get_FreeMediaBlocks(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_10(ptr, pVal))
    fun get_FreeMediaBlocks(pVal: CValuesRef<*>?): Int = memScoped { get_FreeMediaBlocks(pVal?.getPointer(this)) }
    fun put_FreeMediaBlocks(newVal: Int): Int = checkHresult(abiIFileSystemImage_11(ptr, newVal))
    fun SetMaxMediaBlocksFromDevice(discRecorder: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_12(ptr, discRecorder))
    fun SetMaxMediaBlocksFromDevice(discRecorder: CValuesRef<*>?): Int = memScoped { SetMaxMediaBlocksFromDevice(discRecorder?.getPointer(this)) }
    fun get_UsedBlocks(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_13(ptr, pVal))
    fun get_UsedBlocks(pVal: CValuesRef<*>?): Int = memScoped { get_UsedBlocks(pVal?.getPointer(this)) }
    fun get_VolumeName(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_14(ptr, pVal))
    fun get_VolumeName(pVal: CValuesRef<*>?): Int = memScoped { get_VolumeName(pVal?.getPointer(this)) }
    fun put_VolumeName(newVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_15(ptr, newVal))
    fun put_VolumeName(newVal: CValuesRef<*>?): Int = memScoped { put_VolumeName(newVal?.getPointer(this)) }
    fun get_ImportedVolumeName(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_16(ptr, pVal))
    fun get_ImportedVolumeName(pVal: CValuesRef<*>?): Int = memScoped { get_ImportedVolumeName(pVal?.getPointer(this)) }
    fun get_BootImageOptions(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_17(ptr, pVal))
    fun get_BootImageOptions(pVal: CValuesRef<*>?): Int = memScoped { get_BootImageOptions(pVal?.getPointer(this)) }
    fun put_BootImageOptions(newVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_18(ptr, newVal))
    fun put_BootImageOptions(newVal: CValuesRef<*>?): Int = memScoped { put_BootImageOptions(newVal?.getPointer(this)) }
    fun get_FileCount(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_19(ptr, pVal))
    fun get_FileCount(pVal: CValuesRef<*>?): Int = memScoped { get_FileCount(pVal?.getPointer(this)) }
    fun get_DirectoryCount(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_20(ptr, pVal))
    fun get_DirectoryCount(pVal: CValuesRef<*>?): Int = memScoped { get_DirectoryCount(pVal?.getPointer(this)) }
    fun get_WorkingDirectory(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_21(ptr, pVal))
    fun get_WorkingDirectory(pVal: CValuesRef<*>?): Int = memScoped { get_WorkingDirectory(pVal?.getPointer(this)) }
    fun put_WorkingDirectory(newVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_22(ptr, newVal))
    fun put_WorkingDirectory(newVal: CValuesRef<*>?): Int = memScoped { put_WorkingDirectory(newVal?.getPointer(this)) }
    fun get_ChangePoint(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_23(ptr, pVal))
    fun get_ChangePoint(pVal: CValuesRef<*>?): Int = memScoped { get_ChangePoint(pVal?.getPointer(this)) }
    fun get_StrictFileSystemCompliance(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_24(ptr, pVal))
    fun get_StrictFileSystemCompliance(pVal: CValuesRef<*>?): Int = memScoped { get_StrictFileSystemCompliance(pVal?.getPointer(this)) }
    fun put_StrictFileSystemCompliance(newVal: Short): Int = checkHresult(abiIFileSystemImage_25(ptr, newVal))
    fun get_UseRestrictedCharacterSet(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_26(ptr, pVal))
    fun get_UseRestrictedCharacterSet(pVal: CValuesRef<*>?): Int = memScoped { get_UseRestrictedCharacterSet(pVal?.getPointer(this)) }
    fun put_UseRestrictedCharacterSet(newVal: Short): Int = checkHresult(abiIFileSystemImage_27(ptr, newVal))
    fun get_FileSystemsToCreate(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_28(ptr, pVal))
    fun get_FileSystemsToCreate(pVal: CValuesRef<*>?): Int = memScoped { get_FileSystemsToCreate(pVal?.getPointer(this)) }
    fun put_FileSystemsToCreate(newVal: Int): Int = checkHresult(abiIFileSystemImage_29(ptr, newVal))
    fun get_FileSystemsSupported(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_30(ptr, pVal))
    fun get_FileSystemsSupported(pVal: CValuesRef<*>?): Int = memScoped { get_FileSystemsSupported(pVal?.getPointer(this)) }
    fun put_UDFRevision(newVal: Int): Int = checkHresult(abiIFileSystemImage_31(ptr, newVal))
    fun get_UDFRevision(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_32(ptr, pVal))
    fun get_UDFRevision(pVal: CValuesRef<*>?): Int = memScoped { get_UDFRevision(pVal?.getPointer(this)) }
    fun get_UDFRevisionsSupported(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_33(ptr, pVal))
    fun get_UDFRevisionsSupported(pVal: CValuesRef<*>?): Int = memScoped { get_UDFRevisionsSupported(pVal?.getPointer(this)) }
    fun ChooseImageDefaults(discRecorder: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_34(ptr, discRecorder))
    fun ChooseImageDefaults(discRecorder: CValuesRef<*>?): Int = memScoped { ChooseImageDefaults(discRecorder?.getPointer(this)) }
    fun ChooseImageDefaultsForMediaType(value0: Int): Int = checkHresult(abiIFileSystemImage_35(ptr, value0))
    fun put_ISO9660InterchangeLevel(newVal: Int): Int = checkHresult(abiIFileSystemImage_36(ptr, newVal))
    fun get_ISO9660InterchangeLevel(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_37(ptr, pVal))
    fun get_ISO9660InterchangeLevel(pVal: CValuesRef<*>?): Int = memScoped { get_ISO9660InterchangeLevel(pVal?.getPointer(this)) }
    fun get_ISO9660InterchangeLevelsSupported(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_38(ptr, pVal))
    fun get_ISO9660InterchangeLevelsSupported(pVal: CValuesRef<*>?): Int = memScoped { get_ISO9660InterchangeLevelsSupported(pVal?.getPointer(this)) }
    fun CreateResultImage(resultStream: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_39(ptr, resultStream))
    fun CreateResultImage(resultStream: CValuesRef<*>?): Int = memScoped { CreateResultImage(resultStream?.getPointer(this)) }
    fun Exists(fullPath: CPointer<*>?, itemType: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_40(ptr, fullPath, itemType))
    fun Exists(fullPath: CValuesRef<*>?, itemType: CValuesRef<*>?): Int = memScoped { Exists(fullPath?.getPointer(this), itemType?.getPointer(this)) }
    fun CalculateDiscIdentifier(discIdentifier: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_41(ptr, discIdentifier))
    fun CalculateDiscIdentifier(discIdentifier: CValuesRef<*>?): Int = memScoped { CalculateDiscIdentifier(discIdentifier?.getPointer(this)) }
    fun IdentifyFileSystemsOnDisc(discRecorder: CPointer<*>?, fileSystems: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_42(ptr, discRecorder, fileSystems))
    fun IdentifyFileSystemsOnDisc(discRecorder: CValuesRef<*>?, fileSystems: CValuesRef<*>?): Int = memScoped { IdentifyFileSystemsOnDisc(discRecorder?.getPointer(this), fileSystems?.getPointer(this)) }
    fun GetDefaultFileSystemForImport(fileSystems: Int, importDefault: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_43(ptr, fileSystems, importDefault))
    fun GetDefaultFileSystemForImport(fileSystems: Int, importDefault: CValuesRef<*>?): Int = memScoped { GetDefaultFileSystemForImport(fileSystems, importDefault?.getPointer(this)) }
    fun ImportFileSystem(importedFileSystem: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_44(ptr, importedFileSystem))
    fun ImportFileSystem(importedFileSystem: CValuesRef<*>?): Int = memScoped { ImportFileSystem(importedFileSystem?.getPointer(this)) }
    fun ImportSpecificFileSystem(fileSystemToUse: Int): Int = checkHresult(abiIFileSystemImage_45(ptr, fileSystemToUse))
    fun RollbackToChangePoint(changePoint: Int): Int = checkHresult(abiIFileSystemImage_46(ptr, changePoint))
    fun LockInChangePoint(): Int = checkHresult(abiIFileSystemImage_47(ptr))
    fun CreateDirectoryItem(name: CPointer<*>?, newItem: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_48(ptr, name, newItem))
    fun CreateDirectoryItem(name: CValuesRef<*>?, newItem: CValuesRef<*>?): Int = memScoped { CreateDirectoryItem(name?.getPointer(this), newItem?.getPointer(this)) }
    fun CreateFileItem(name: CPointer<*>?, newItem: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_49(ptr, name, newItem))
    fun CreateFileItem(name: CValuesRef<*>?, newItem: CValuesRef<*>?): Int = memScoped { CreateFileItem(name?.getPointer(this), newItem?.getPointer(this)) }
    fun get_VolumeNameUDF(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_50(ptr, pVal))
    fun get_VolumeNameUDF(pVal: CValuesRef<*>?): Int = memScoped { get_VolumeNameUDF(pVal?.getPointer(this)) }
    fun get_VolumeNameJoliet(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_51(ptr, pVal))
    fun get_VolumeNameJoliet(pVal: CValuesRef<*>?): Int = memScoped { get_VolumeNameJoliet(pVal?.getPointer(this)) }
    fun get_VolumeNameISO9660(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_52(ptr, pVal))
    fun get_VolumeNameISO9660(pVal: CValuesRef<*>?): Int = memScoped { get_VolumeNameISO9660(pVal?.getPointer(this)) }
    fun get_StageFiles(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_53(ptr, pVal))
    fun get_StageFiles(pVal: CValuesRef<*>?): Int = memScoped { get_StageFiles(pVal?.getPointer(this)) }
    fun put_StageFiles(newVal: Short): Int = checkHresult(abiIFileSystemImage_54(ptr, newVal))
    fun get_MultisessionInterfaces(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_55(ptr, pVal))
    fun get_MultisessionInterfaces(pVal: CValuesRef<*>?): Int = memScoped { get_MultisessionInterfaces(pVal?.getPointer(this)) }
    fun put_MultisessionInterfaces(newVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage_56(ptr, newVal))
    fun put_MultisessionInterfaces(newVal: CValuesRef<*>?): Int = memScoped { put_MultisessionInterfaces(newVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fe1u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IFileSystemImageImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Root(pVal: COpaquePointer?): Int
    fun get_SessionStartBlock(pVal: COpaquePointer?): Int
    fun put_SessionStartBlock(newVal: Int): Int
    fun get_FreeMediaBlocks(pVal: COpaquePointer?): Int
    fun put_FreeMediaBlocks(newVal: Int): Int
    fun SetMaxMediaBlocksFromDevice(discRecorder: COpaquePointer?): Int
    fun get_UsedBlocks(pVal: COpaquePointer?): Int
    fun get_VolumeName(pVal: COpaquePointer?): Int
    fun put_VolumeName(newVal: COpaquePointer?): Int
    fun get_ImportedVolumeName(pVal: COpaquePointer?): Int
    fun get_BootImageOptions(pVal: COpaquePointer?): Int
    fun put_BootImageOptions(newVal: COpaquePointer?): Int
    fun get_FileCount(pVal: COpaquePointer?): Int
    fun get_DirectoryCount(pVal: COpaquePointer?): Int
    fun get_WorkingDirectory(pVal: COpaquePointer?): Int
    fun put_WorkingDirectory(newVal: COpaquePointer?): Int
    fun get_ChangePoint(pVal: COpaquePointer?): Int
    fun get_StrictFileSystemCompliance(pVal: COpaquePointer?): Int
    fun put_StrictFileSystemCompliance(newVal: Short): Int
    fun get_UseRestrictedCharacterSet(pVal: COpaquePointer?): Int
    fun put_UseRestrictedCharacterSet(newVal: Short): Int
    fun get_FileSystemsToCreate(pVal: COpaquePointer?): Int
    fun put_FileSystemsToCreate(newVal: Int): Int
    fun get_FileSystemsSupported(pVal: COpaquePointer?): Int
    fun put_UDFRevision(newVal: Int): Int
    fun get_UDFRevision(pVal: COpaquePointer?): Int
    fun get_UDFRevisionsSupported(pVal: COpaquePointer?): Int
    fun ChooseImageDefaults(discRecorder: COpaquePointer?): Int
    fun ChooseImageDefaultsForMediaType(value0: Int): Int
    fun put_ISO9660InterchangeLevel(newVal: Int): Int
    fun get_ISO9660InterchangeLevel(pVal: COpaquePointer?): Int
    fun get_ISO9660InterchangeLevelsSupported(pVal: COpaquePointer?): Int
    fun CreateResultImage(resultStream: COpaquePointer?): Int
    fun Exists(fullPath: COpaquePointer?, itemType: COpaquePointer?): Int
    fun CalculateDiscIdentifier(discIdentifier: COpaquePointer?): Int
    fun IdentifyFileSystemsOnDisc(discRecorder: COpaquePointer?, fileSystems: COpaquePointer?): Int
    fun GetDefaultFileSystemForImport(fileSystems: Int, importDefault: COpaquePointer?): Int
    fun ImportFileSystem(importedFileSystem: COpaquePointer?): Int
    fun ImportSpecificFileSystem(fileSystemToUse: Int): Int
    fun RollbackToChangePoint(changePoint: Int): Int
    fun LockInChangePoint(): Int
    fun CreateDirectoryItem(name: COpaquePointer?, newItem: COpaquePointer?): Int
    fun CreateFileItem(name: COpaquePointer?, newItem: COpaquePointer?): Int
    fun get_VolumeNameUDF(pVal: COpaquePointer?): Int
    fun get_VolumeNameJoliet(pVal: COpaquePointer?): Int
    fun get_VolumeNameISO9660(pVal: COpaquePointer?): Int
    fun get_StageFiles(pVal: COpaquePointer?): Int
    fun put_StageFiles(newVal: Short): Int
    fun get_MultisessionInterfaces(pVal: COpaquePointer?): Int
    fun put_MultisessionInterfaces(newVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fe1u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fe1u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_Root(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).put_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).put_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).SetMaxMediaBlocksFromDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_UsedBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).put_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_ImportedVolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).put_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_FileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_DirectoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).put_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_ChangePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImageImpl).put_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImageImpl).put_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).put_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_FileSystemsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).put_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_UDFRevisionsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).ChooseImageDefaults(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).ChooseImageDefaultsForMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).put_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_ISO9660InterchangeLevelsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).CreateResultImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).Exists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).CalculateDiscIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).IdentifyFileSystemsOnDisc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).GetDefaultFileSystemForImport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).ImportFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).ImportSpecificFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImageImpl).RollbackToChangePoint(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).LockInChangePoint() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).CreateDirectoryItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).CreateFileItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_VolumeNameUDF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_VolumeNameJoliet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_VolumeNameISO9660(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImageImpl).put_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).get_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageImpl).put_MultisessionInterfaces(a0) } },
            ))
        }
    }
}

private fun abiIFileSystemImage2_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage2_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFileSystemImage2(ptr: COpaquePointer) : IFileSystemImage(ptr) {
    fun get_BootImageOptionsArray(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage2_57(ptr, pVal))
    fun get_BootImageOptionsArray(pVal: CValuesRef<*>?): Int = memScoped { get_BootImageOptionsArray(pVal?.getPointer(this)) }
    fun put_BootImageOptionsArray(newVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage2_58(ptr, newVal))
    fun put_BootImageOptionsArray(newVal: CValuesRef<*>?): Int = memScoped { put_BootImageOptionsArray(newVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7644b2cu, 0x1537u, 0x4767u, 0xb62ff1387b02ddfduL)
    }
}

interface IFileSystemImage2Impl : IFileSystemImageImpl {
    fun get_BootImageOptionsArray(pVal: COpaquePointer?): Int
    fun put_BootImageOptionsArray(newVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7644b2cu, 0x1537u, 0x4767u, 0xb62ff1387b02ddfduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7644b2cu, 0x1537u, 0x4767u, 0xb62ff1387b02ddfduL), guidOf(0x2c941fe1u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_Root(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).put_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).put_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).SetMaxMediaBlocksFromDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_UsedBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).put_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_ImportedVolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).put_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_FileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_DirectoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).put_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_ChangePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage2Impl).put_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage2Impl).put_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).put_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_FileSystemsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).put_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_UDFRevisionsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).ChooseImageDefaults(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).ChooseImageDefaultsForMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).put_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_ISO9660InterchangeLevelsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).CreateResultImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).Exists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).CalculateDiscIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).IdentifyFileSystemsOnDisc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).GetDefaultFileSystemForImport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).ImportFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).ImportSpecificFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage2Impl).RollbackToChangePoint(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).LockInChangePoint() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).CreateDirectoryItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).CreateFileItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_VolumeNameUDF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_VolumeNameJoliet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_VolumeNameISO9660(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage2Impl).put_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).put_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).get_BootImageOptionsArray(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage2Impl).put_BootImageOptionsArray(a0) } },
            ))
        }
    }
}

private fun abiIFileSystemImage3_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImage3_60(self: COpaquePointer?, a0: Short): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFileSystemImage3_61(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFileSystemImage3(ptr: COpaquePointer) : IFileSystemImage2(ptr) {
    fun get_CreateRedundantUdfMetadataFiles(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImage3_59(ptr, pVal))
    fun get_CreateRedundantUdfMetadataFiles(pVal: CValuesRef<*>?): Int = memScoped { get_CreateRedundantUdfMetadataFiles(pVal?.getPointer(this)) }
    fun put_CreateRedundantUdfMetadataFiles(newVal: Short): Int = checkHresult(abiIFileSystemImage3_60(ptr, newVal))
    fun ProbeSpecificFileSystem(fileSystemToProbe: Int, isAppendable: CPointer<*>?): Int = checkHresult(abiIFileSystemImage3_61(ptr, fileSystemToProbe, isAppendable))
    fun ProbeSpecificFileSystem(fileSystemToProbe: Int, isAppendable: CValuesRef<*>?): Int = memScoped { ProbeSpecificFileSystem(fileSystemToProbe, isAppendable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cff842cu, 0x7e97u, 0x4807u, 0x8304910dd8f7c051uL)
    }
}

interface IFileSystemImage3Impl : IFileSystemImage2Impl {
    fun get_CreateRedundantUdfMetadataFiles(pVal: COpaquePointer?): Int
    fun put_CreateRedundantUdfMetadataFiles(newVal: Short): Int
    fun ProbeSpecificFileSystem(fileSystemToProbe: Int, isAppendable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cff842cu, 0x7e97u, 0x4807u, 0x8304910dd8f7c051uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cff842cu, 0x7e97u, 0x4807u, 0x8304910dd8f7c051uL), guidOf(0xd7644b2cu, 0x1537u, 0x4767u, 0xb62ff1387b02ddfduL), guidOf(0x2c941fe1u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_Root(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).put_SessionStartBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).put_FreeMediaBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).SetMaxMediaBlocksFromDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_UsedBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).put_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_ImportedVolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).put_BootImageOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_FileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_DirectoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).put_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_ChangePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage3Impl).put_StrictFileSystemCompliance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage3Impl).put_UseRestrictedCharacterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).put_FileSystemsToCreate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_FileSystemsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).put_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_UDFRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_UDFRevisionsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).ChooseImageDefaults(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).ChooseImageDefaultsForMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).put_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_ISO9660InterchangeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_ISO9660InterchangeLevelsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).CreateResultImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).Exists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).CalculateDiscIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).IdentifyFileSystemsOnDisc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).GetDefaultFileSystemForImport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).ImportFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).ImportSpecificFileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFileSystemImage3Impl).RollbackToChangePoint(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).LockInChangePoint() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).CreateDirectoryItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).CreateFileItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_VolumeNameUDF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_VolumeNameJoliet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_VolumeNameISO9660(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage3Impl).put_StageFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).put_MultisessionInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_BootImageOptionsArray(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).put_BootImageOptionsArray(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).get_CreateRedundantUdfMetadataFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFileSystemImage3Impl).put_CreateRedundantUdfMetadataFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFileSystemImage3Impl).ProbeSpecificFileSystem(a0, a1) } },
            ))
        }
    }
}

private fun abiIFileSystemImageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImageResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImageResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImageResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileSystemImageResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFileSystemImageResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ImageStream(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult_7(ptr, pVal))
    fun get_ImageStream(pVal: CValuesRef<*>?): Int = memScoped { get_ImageStream(pVal?.getPointer(this)) }
    fun get_ProgressItems(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult_8(ptr, pVal))
    fun get_ProgressItems(pVal: CValuesRef<*>?): Int = memScoped { get_ProgressItems(pVal?.getPointer(this)) }
    fun get_TotalBlocks(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult_9(ptr, pVal))
    fun get_TotalBlocks(pVal: CValuesRef<*>?): Int = memScoped { get_TotalBlocks(pVal?.getPointer(this)) }
    fun get_BlockSize(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult_10(ptr, pVal))
    fun get_BlockSize(pVal: CValuesRef<*>?): Int = memScoped { get_BlockSize(pVal?.getPointer(this)) }
    fun get_DiscId(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult_11(ptr, pVal))
    fun get_DiscId(pVal: CValuesRef<*>?): Int = memScoped { get_DiscId(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd8u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IFileSystemImageResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ImageStream(pVal: COpaquePointer?): Int
    fun get_ProgressItems(pVal: COpaquePointer?): Int
    fun get_TotalBlocks(pVal: COpaquePointer?): Int
    fun get_BlockSize(pVal: COpaquePointer?): Int
    fun get_DiscId(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd8u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd8u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).get_ImageStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).get_ProgressItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).get_TotalBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).get_BlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResultImpl).get_DiscId(a0) } },
            ))
        }
    }
}

private fun abiIFileSystemImageResult2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFileSystemImageResult2(ptr: COpaquePointer) : IFileSystemImageResult(ptr) {
    fun get_ModifiedBlocks(pVal: CPointer<*>?): Int = checkHresult(abiIFileSystemImageResult2_12(ptr, pVal))
    fun get_ModifiedBlocks(pVal: CValuesRef<*>?): Int = memScoped { get_ModifiedBlocks(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca29u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)
    }
}

interface IFileSystemImageResult2Impl : IFileSystemImageResultImpl {
    fun get_ModifiedBlocks(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca29u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb507ca29u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL), guidOf(0x2c941fd8u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_ImageStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_ProgressItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_TotalBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_BlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_DiscId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFileSystemImageResult2Impl).get_ModifiedBlocks(a0) } },
            ))
        }
    }
}

private fun abiIFsiDirectoryItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsiDirectoryItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsiDirectoryItem_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIFsiDirectoryItem_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiDirectoryItem_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsiDirectoryItem(ptr: COpaquePointer) : IFsiItem(ptr) {
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_19(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }
    fun get_Item(path: CPointer<*>?, item: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_20(ptr, path, item))
    fun get_Item(path: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { get_Item(path?.getPointer(this), item?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_21(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get_EnumFsiItems(NewEnum: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_22(ptr, NewEnum))
    fun get_EnumFsiItems(NewEnum: CValuesRef<*>?): Int = memScoped { get_EnumFsiItems(NewEnum?.getPointer(this)) }
    fun AddDirectory(path: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_23(ptr, path))
    fun AddDirectory(path: CValuesRef<*>?): Int = memScoped { AddDirectory(path?.getPointer(this)) }
    fun AddFile(path: CPointer<*>?, fileData: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_24(ptr, path, fileData))
    fun AddFile(path: CValuesRef<*>?, fileData: CValuesRef<*>?): Int = memScoped { AddFile(path?.getPointer(this), fileData?.getPointer(this)) }
    fun AddTree(sourceDirectory: CPointer<*>?, includeBaseDirectory: Short): Int = checkHresult(abiIFsiDirectoryItem_25(ptr, sourceDirectory, includeBaseDirectory))
    fun AddTree(sourceDirectory: CValuesRef<*>?, includeBaseDirectory: Short): Int = memScoped { AddTree(sourceDirectory?.getPointer(this), includeBaseDirectory) }
    fun Add(item: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_26(ptr, item))
    fun Add(item: CValuesRef<*>?): Int = memScoped { Add(item?.getPointer(this)) }
    fun Remove(path: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_27(ptr, path))
    fun Remove(path: CValuesRef<*>?): Int = memScoped { Remove(path?.getPointer(this)) }
    fun RemoveTree(path: CPointer<*>?): Int = checkHresult(abiIFsiDirectoryItem_28(ptr, path))
    fun RemoveTree(path: CValuesRef<*>?): Int = memScoped { RemoveTree(path?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdcu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IFsiDirectoryItemImpl : IFsiItemImpl {
    fun get__NewEnum(NewEnum: COpaquePointer?): Int
    fun get_Item(path: COpaquePointer?, item: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun get_EnumFsiItems(NewEnum: COpaquePointer?): Int
    fun AddDirectory(path: COpaquePointer?): Int
    fun AddFile(path: COpaquePointer?, fileData: COpaquePointer?): Int
    fun AddTree(sourceDirectory: COpaquePointer?, includeBaseDirectory: Short): Int
    fun Add(item: COpaquePointer?): Int
    fun Remove(path: COpaquePointer?): Int
    fun RemoveTree(path: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdcu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fdcu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_FullPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItemImpl).put_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItemImpl).put_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItemImpl).put_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiDirectoryItemImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).FileSystemName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).FileSystemPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).get_EnumFsiItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).AddDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IFsiDirectoryItemImpl).AddTree(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItemImpl).RemoveTree(a0) } },
            ))
        }
    }
}

private fun abiIFsiDirectoryItem2_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IFsiDirectoryItem2(ptr: COpaquePointer) : IFsiDirectoryItem(ptr) {
    fun AddTreeWithNamedStreams(sourceDirectory: CPointer<*>?, includeBaseDirectory: Short): Int = checkHresult(abiIFsiDirectoryItem2_29(ptr, sourceDirectory, includeBaseDirectory))
    fun AddTreeWithNamedStreams(sourceDirectory: CValuesRef<*>?, includeBaseDirectory: Short): Int = memScoped { AddTreeWithNamedStreams(sourceDirectory?.getPointer(this), includeBaseDirectory) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7fb4b9bu, 0x6d96u, 0x4d7bu, 0x9115201b144811efuL)
    }
}

interface IFsiDirectoryItem2Impl : IFsiDirectoryItemImpl {
    fun AddTreeWithNamedStreams(sourceDirectory: COpaquePointer?, includeBaseDirectory: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7fb4b9bu, 0x6d96u, 0x4d7bu, 0x9115201b144811efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7fb4b9bu, 0x6d96u, 0x4d7bu, 0x9115201b144811efuL), guidOf(0x2c941fdcu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_FullPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItem2Impl).put_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItem2Impl).put_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiDirectoryItem2Impl).put_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiDirectoryItem2Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).FileSystemName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).FileSystemPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).get_EnumFsiItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).AddDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IFsiDirectoryItem2Impl).AddTree(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiDirectoryItem2Impl).RemoveTree(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IFsiDirectoryItem2Impl).AddTreeWithNamedStreams(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsiFileItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsiFileItem(ptr: COpaquePointer) : IFsiItem(ptr) {
    fun get_DataSize(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem_19(ptr, pVal))
    fun get_DataSize(pVal: CValuesRef<*>?): Int = memScoped { get_DataSize(pVal?.getPointer(this)) }
    fun get_DataSize32BitLow(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem_20(ptr, pVal))
    fun get_DataSize32BitLow(pVal: CValuesRef<*>?): Int = memScoped { get_DataSize32BitLow(pVal?.getPointer(this)) }
    fun get_DataSize32BitHigh(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem_21(ptr, pVal))
    fun get_DataSize32BitHigh(pVal: CValuesRef<*>?): Int = memScoped { get_DataSize32BitHigh(pVal?.getPointer(this)) }
    fun get_Data(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem_22(ptr, pVal))
    fun get_Data(pVal: CValuesRef<*>?): Int = memScoped { get_Data(pVal?.getPointer(this)) }
    fun put_Data(newVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem_23(ptr, newVal))
    fun put_Data(newVal: CValuesRef<*>?): Int = memScoped { put_Data(newVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdbu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IFsiFileItemImpl : IFsiItemImpl {
    fun get_DataSize(pVal: COpaquePointer?): Int
    fun get_DataSize32BitLow(pVal: COpaquePointer?): Int
    fun get_DataSize32BitHigh(pVal: COpaquePointer?): Int
    fun get_Data(pVal: COpaquePointer?): Int
    fun put_Data(newVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fdbu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fdbu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_FullPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItemImpl).put_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItemImpl).put_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItemImpl).put_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiFileItemImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).FileSystemName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).FileSystemPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_DataSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_DataSize32BitLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_DataSize32BitHigh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItemImpl).put_Data(a0) } },
            ))
        }
    }
}

private fun abiIFsiFileItem2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsiFileItem2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiFileItem2_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsiFileItem2(ptr: COpaquePointer) : IFsiFileItem(ptr) {
    fun get_FsiNamedStreams(streams: CPointer<*>?): Int = checkHresult(abiIFsiFileItem2_24(ptr, streams))
    fun get_FsiNamedStreams(streams: CValuesRef<*>?): Int = memScoped { get_FsiNamedStreams(streams?.getPointer(this)) }
    fun get_IsNamedStream(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem2_25(ptr, pVal))
    fun get_IsNamedStream(pVal: CValuesRef<*>?): Int = memScoped { get_IsNamedStream(pVal?.getPointer(this)) }
    fun AddStream(name: CPointer<*>?, streamData: CPointer<*>?): Int = checkHresult(abiIFsiFileItem2_26(ptr, name, streamData))
    fun AddStream(name: CValuesRef<*>?, streamData: CValuesRef<*>?): Int = memScoped { AddStream(name?.getPointer(this), streamData?.getPointer(this)) }
    fun RemoveStream(name: CPointer<*>?): Int = checkHresult(abiIFsiFileItem2_27(ptr, name))
    fun RemoveStream(name: CValuesRef<*>?): Int = memScoped { RemoveStream(name?.getPointer(this)) }
    fun get_IsRealTime(pVal: CPointer<*>?): Int = checkHresult(abiIFsiFileItem2_28(ptr, pVal))
    fun get_IsRealTime(pVal: CValuesRef<*>?): Int = memScoped { get_IsRealTime(pVal?.getPointer(this)) }
    fun put_IsRealTime(newVal: Short): Int = checkHresult(abiIFsiFileItem2_29(ptr, newVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x199d0c19u, 0x11e1u, 0x40ebu, 0x8ec2c8c822a07792uL)
    }
}

interface IFsiFileItem2Impl : IFsiFileItemImpl {
    fun get_FsiNamedStreams(streams: COpaquePointer?): Int
    fun get_IsNamedStream(pVal: COpaquePointer?): Int
    fun AddStream(name: COpaquePointer?, streamData: COpaquePointer?): Int
    fun RemoveStream(name: COpaquePointer?): Int
    fun get_IsRealTime(pVal: COpaquePointer?): Int
    fun put_IsRealTime(newVal: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x199d0c19u, 0x11e1u, 0x40ebu, 0x8ec2c8c822a07792uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x199d0c19u, 0x11e1u, 0x40ebu, 0x8ec2c8c822a07792uL), guidOf(0x2c941fdbu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_FullPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItem2Impl).put_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItem2Impl).put_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiFileItem2Impl).put_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiFileItem2Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).FileSystemName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).FileSystemPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_DataSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_DataSize32BitLow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_DataSize32BitHigh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_FsiNamedStreams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_IsNamedStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).AddStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiFileItem2Impl).get_IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiFileItem2Impl).put_IsRealTime(a0) } },
            ))
        }
    }
}

private fun abiIFsiItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFsiItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFsiItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_14(self: COpaquePointer?, a0: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFsiItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiItem_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsiItem_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsiItem_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFsiItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_7(ptr, pVal))
    fun get_Name(pVal: CValuesRef<*>?): Int = memScoped { get_Name(pVal?.getPointer(this)) }
    fun get_FullPath(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_8(ptr, pVal))
    fun get_FullPath(pVal: CValuesRef<*>?): Int = memScoped { get_FullPath(pVal?.getPointer(this)) }
    fun get_CreationTime(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_9(ptr, pVal))
    fun get_CreationTime(pVal: CValuesRef<*>?): Int = memScoped { get_CreationTime(pVal?.getPointer(this)) }
    fun put_CreationTime(newVal: Double): Int = checkHresult(abiIFsiItem_10(ptr, newVal))
    fun get_LastAccessedTime(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_11(ptr, pVal))
    fun get_LastAccessedTime(pVal: CValuesRef<*>?): Int = memScoped { get_LastAccessedTime(pVal?.getPointer(this)) }
    fun put_LastAccessedTime(newVal: Double): Int = checkHresult(abiIFsiItem_12(ptr, newVal))
    fun get_LastModifiedTime(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_13(ptr, pVal))
    fun get_LastModifiedTime(pVal: CValuesRef<*>?): Int = memScoped { get_LastModifiedTime(pVal?.getPointer(this)) }
    fun put_LastModifiedTime(newVal: Double): Int = checkHresult(abiIFsiItem_14(ptr, newVal))
    fun get_IsHidden(pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_15(ptr, pVal))
    fun get_IsHidden(pVal: CValuesRef<*>?): Int = memScoped { get_IsHidden(pVal?.getPointer(this)) }
    fun put_IsHidden(newVal: Short): Int = checkHresult(abiIFsiItem_16(ptr, newVal))
    fun FileSystemName(fileSystem: Int, pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_17(ptr, fileSystem, pVal))
    fun FileSystemName(fileSystem: Int, pVal: CValuesRef<*>?): Int = memScoped { FileSystemName(fileSystem, pVal?.getPointer(this)) }
    fun FileSystemPath(fileSystem: Int, pVal: CPointer<*>?): Int = checkHresult(abiIFsiItem_18(ptr, fileSystem, pVal))
    fun FileSystemPath(fileSystem: Int, pVal: CValuesRef<*>?): Int = memScoped { FileSystemPath(fileSystem, pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IFsiItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pVal: COpaquePointer?): Int
    fun get_FullPath(pVal: COpaquePointer?): Int
    fun get_CreationTime(pVal: COpaquePointer?): Int
    fun put_CreationTime(newVal: Double): Int
    fun get_LastAccessedTime(pVal: COpaquePointer?): Int
    fun put_LastAccessedTime(newVal: Double): Int
    fun get_LastModifiedTime(pVal: COpaquePointer?): Int
    fun put_LastModifiedTime(newVal: Double): Int
    fun get_IsHidden(pVal: COpaquePointer?): Int
    fun put_IsHidden(newVal: Short): Int
    fun FileSystemName(fileSystem: Int, pVal: COpaquePointer?): Int
    fun FileSystemPath(fileSystem: Int, pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_FullPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiItemImpl).put_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiItemImpl).put_LastAccessedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsiItemImpl).put_LastModifiedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsiItemImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).FileSystemName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiItemImpl).FileSystemPath(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsiNamedStreams_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiNamedStreams_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsiNamedStreams_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsiNamedStreams_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsiNamedStreams(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIFsiNamedStreams_7(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }
    fun get_Item(index: Int, item: CPointer<*>?): Int = checkHresult(abiIFsiNamedStreams_8(ptr, index, item))
    fun get_Item(index: Int, item: CValuesRef<*>?): Int = memScoped { get_Item(index, item?.getPointer(this)) }
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIFsiNamedStreams_9(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun get_EnumNamedStreams(NewEnum: CPointer<*>?): Int = checkHresult(abiIFsiNamedStreams_10(ptr, NewEnum))
    fun get_EnumNamedStreams(NewEnum: CValuesRef<*>?): Int = memScoped { get_EnumNamedStreams(NewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed79ba56u, 0x5294u, 0x4250u, 0x8d46f9aecee23459uL)
    }
}

interface IFsiNamedStreamsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(NewEnum: COpaquePointer?): Int
    fun get_Item(index: Int, item: COpaquePointer?): Int
    fun get_Count(count: COpaquePointer?): Int
    fun get_EnumNamedStreams(NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed79ba56u, 0x5294u, 0x4250u, 0x8d46f9aecee23459uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed79ba56u, 0x5294u, 0x4250u, 0x8d46f9aecee23459uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsiNamedStreamsImpl).get_EnumNamedStreams(a0) } },
            ))
        }
    }
}

private fun abiIIsoImageManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoImageManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoImageManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoImageManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsoImageManager_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IIsoImageManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Path(pVal: CPointer<*>?): Int = checkHresult(abiIIsoImageManager_7(ptr, pVal))
    fun get_Path(pVal: CValuesRef<*>?): Int = memScoped { get_Path(pVal?.getPointer(this)) }
    fun get_Stream(data: CPointer<*>?): Int = checkHresult(abiIIsoImageManager_8(ptr, data))
    fun get_Stream(data: CValuesRef<*>?): Int = memScoped { get_Stream(data?.getPointer(this)) }
    fun SetPath(Val: CPointer<*>?): Int = checkHresult(abiIIsoImageManager_9(ptr, Val))
    fun SetPath(Val: CValuesRef<*>?): Int = memScoped { SetPath(Val?.getPointer(this)) }
    fun SetStream(data: CPointer<*>?): Int = checkHresult(abiIIsoImageManager_10(ptr, data))
    fun SetStream(data: CValuesRef<*>?): Int = memScoped { SetStream(data?.getPointer(this)) }
    fun Validate(): Int = checkHresult(abiIIsoImageManager_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ca38be5u, 0xfbbbu, 0x4800u, 0x95a1a438865eb0d4uL)
    }
}

interface IIsoImageManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Path(pVal: COpaquePointer?): Int
    fun get_Stream(data: COpaquePointer?): Int
    fun SetPath(Val: COpaquePointer?): Int
    fun SetStream(data: COpaquePointer?): Int
    fun Validate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ca38be5u, 0xfbbbu, 0x4800u, 0x95a1a438865eb0d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ca38be5u, 0xfbbbu, 0x4800u, 0x95a1a438865eb0d4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).get_Stream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).SetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).SetStream(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IIsoImageManagerImpl).Validate() } },
            ))
        }
    }
}

private fun abiIJolietDiscMaster_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJolietDiscMaster_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJolietDiscMaster_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJolietDiscMaster_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIJolietDiscMaster_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJolietDiscMaster_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IJolietDiscMaster(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTotalDataBlocks(pnBlocks: CPointer<*>?): Int = checkHresult(abiIJolietDiscMaster_3(ptr, pnBlocks))
    fun GetTotalDataBlocks(pnBlocks: CValuesRef<*>?): Int = memScoped { GetTotalDataBlocks(pnBlocks?.getPointer(this)) }
    fun GetUsedDataBlocks(pnBlocks: CPointer<*>?): Int = checkHresult(abiIJolietDiscMaster_4(ptr, pnBlocks))
    fun GetUsedDataBlocks(pnBlocks: CValuesRef<*>?): Int = memScoped { GetUsedDataBlocks(pnBlocks?.getPointer(this)) }
    fun GetDataBlockSize(pnBlockBytes: CPointer<*>?): Int = checkHresult(abiIJolietDiscMaster_5(ptr, pnBlockBytes))
    fun GetDataBlockSize(pnBlockBytes: CValuesRef<*>?): Int = memScoped { GetDataBlockSize(pnBlockBytes?.getPointer(this)) }
    fun AddData(pStorage: CPointer<*>?, lFileOverwrite: Int): Int = checkHresult(abiIJolietDiscMaster_6(ptr, pStorage, lFileOverwrite))
    fun AddData(pStorage: CValuesRef<*>?, lFileOverwrite: Int): Int = memScoped { AddData(pStorage?.getPointer(this), lFileOverwrite) }
    fun GetJolietProperties(ppPropStg: CPointer<*>?): Int = checkHresult(abiIJolietDiscMaster_7(ptr, ppPropStg))
    fun GetJolietProperties(ppPropStg: CValuesRef<*>?): Int = memScoped { GetJolietProperties(ppPropStg?.getPointer(this)) }
    fun SetJolietProperties(pPropStg: CPointer<*>?): Int = checkHresult(abiIJolietDiscMaster_8(ptr, pPropStg))
    fun SetJolietProperties(pPropStg: CValuesRef<*>?): Int = memScoped { SetJolietProperties(pPropStg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bc42ceu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IJolietDiscMasterImpl {
    fun GetTotalDataBlocks(pnBlocks: COpaquePointer?): Int
    fun GetUsedDataBlocks(pnBlocks: COpaquePointer?): Int
    fun GetDataBlockSize(pnBlockBytes: COpaquePointer?): Int
    fun AddData(pStorage: COpaquePointer?, lFileOverwrite: Int): Int
    fun GetJolietProperties(ppPropStg: COpaquePointer?): Int
    fun SetJolietProperties(pPropStg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bc42ceu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3bc42ceu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJolietDiscMasterImpl).GetTotalDataBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJolietDiscMasterImpl).GetUsedDataBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJolietDiscMasterImpl).GetDataBlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IJolietDiscMasterImpl).AddData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJolietDiscMasterImpl).GetJolietProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IJolietDiscMasterImpl).SetJolietProperties(a0) } },
            ))
        }
    }
}

typealias IMAPI_BURN_VERIFICATION_LEVEL = Int

const val IMAPI_BURN_VERIFICATION_NONE: Int = 0

const val IMAPI_BURN_VERIFICATION_QUICK: Int = 1

const val IMAPI_BURN_VERIFICATION_FULL: Int = 2

typealias IMAPI_CD_SECTOR_TYPE = Int

const val IMAPI_CD_SECTOR_AUDIO: Int = 0

const val IMAPI_CD_SECTOR_MODE_ZERO: Int = 1

const val IMAPI_CD_SECTOR_MODE1: Int = 2

const val IMAPI_CD_SECTOR_MODE2FORM0: Int = 3

const val IMAPI_CD_SECTOR_MODE2FORM1: Int = 4

const val IMAPI_CD_SECTOR_MODE2FORM2: Int = 5

const val IMAPI_CD_SECTOR_MODE1RAW: Int = 6

const val IMAPI_CD_SECTOR_MODE2FORM0RAW: Int = 7

const val IMAPI_CD_SECTOR_MODE2FORM1RAW: Int = 8

const val IMAPI_CD_SECTOR_MODE2FORM2RAW: Int = 9

typealias IMAPI_CD_TRACK_DIGITAL_COPY_SETTING = Int

const val IMAPI_CD_TRACK_DIGITAL_COPY_PERMITTED: Int = 0

const val IMAPI_CD_TRACK_DIGITAL_COPY_PROHIBITED: Int = 1

const val IMAPI_CD_TRACK_DIGITAL_COPY_SCMS: Int = 2

typealias IMAPI_FEATURE_PAGE_TYPE = Int

const val IMAPI_FEATURE_PAGE_TYPE_PROFILE_LIST: Int = 0

const val IMAPI_FEATURE_PAGE_TYPE_CORE: Int = 1

const val IMAPI_FEATURE_PAGE_TYPE_MORPHING: Int = 2

const val IMAPI_FEATURE_PAGE_TYPE_REMOVABLE_MEDIUM: Int = 3

const val IMAPI_FEATURE_PAGE_TYPE_WRITE_PROTECT: Int = 4

const val IMAPI_FEATURE_PAGE_TYPE_RANDOMLY_READABLE: Int = 16

const val IMAPI_FEATURE_PAGE_TYPE_CD_MULTIREAD: Int = 29

const val IMAPI_FEATURE_PAGE_TYPE_CD_READ: Int = 30

const val IMAPI_FEATURE_PAGE_TYPE_DVD_READ: Int = 31

const val IMAPI_FEATURE_PAGE_TYPE_RANDOMLY_WRITABLE: Int = 32

const val IMAPI_FEATURE_PAGE_TYPE_INCREMENTAL_STREAMING_WRITABLE: Int = 33

const val IMAPI_FEATURE_PAGE_TYPE_SECTOR_ERASABLE: Int = 34

const val IMAPI_FEATURE_PAGE_TYPE_FORMATTABLE: Int = 35

const val IMAPI_FEATURE_PAGE_TYPE_HARDWARE_DEFECT_MANAGEMENT: Int = 36

const val IMAPI_FEATURE_PAGE_TYPE_WRITE_ONCE: Int = 37

const val IMAPI_FEATURE_PAGE_TYPE_RESTRICTED_OVERWRITE: Int = 38

const val IMAPI_FEATURE_PAGE_TYPE_CDRW_CAV_WRITE: Int = 39

const val IMAPI_FEATURE_PAGE_TYPE_MRW: Int = 40

const val IMAPI_FEATURE_PAGE_TYPE_ENHANCED_DEFECT_REPORTING: Int = 41

const val IMAPI_FEATURE_PAGE_TYPE_DVD_PLUS_RW: Int = 42

const val IMAPI_FEATURE_PAGE_TYPE_DVD_PLUS_R: Int = 43

const val IMAPI_FEATURE_PAGE_TYPE_RIGID_RESTRICTED_OVERWRITE: Int = 44

const val IMAPI_FEATURE_PAGE_TYPE_CD_TRACK_AT_ONCE: Int = 45

const val IMAPI_FEATURE_PAGE_TYPE_CD_MASTERING: Int = 46

const val IMAPI_FEATURE_PAGE_TYPE_DVD_DASH_WRITE: Int = 47

const val IMAPI_FEATURE_PAGE_TYPE_DOUBLE_DENSITY_CD_READ: Int = 48

const val IMAPI_FEATURE_PAGE_TYPE_DOUBLE_DENSITY_CD_R_WRITE: Int = 49

const val IMAPI_FEATURE_PAGE_TYPE_DOUBLE_DENSITY_CD_RW_WRITE: Int = 50

const val IMAPI_FEATURE_PAGE_TYPE_LAYER_JUMP_RECORDING: Int = 51

const val IMAPI_FEATURE_PAGE_TYPE_CD_RW_MEDIA_WRITE_SUPPORT: Int = 55

const val IMAPI_FEATURE_PAGE_TYPE_BD_PSEUDO_OVERWRITE: Int = 56

const val IMAPI_FEATURE_PAGE_TYPE_DVD_PLUS_R_DUAL_LAYER: Int = 59

const val IMAPI_FEATURE_PAGE_TYPE_BD_READ: Int = 64

const val IMAPI_FEATURE_PAGE_TYPE_BD_WRITE: Int = 65

const val IMAPI_FEATURE_PAGE_TYPE_HD_DVD_READ: Int = 80

const val IMAPI_FEATURE_PAGE_TYPE_HD_DVD_WRITE: Int = 81

const val IMAPI_FEATURE_PAGE_TYPE_POWER_MANAGEMENT: Int = 256

const val IMAPI_FEATURE_PAGE_TYPE_SMART: Int = 257

const val IMAPI_FEATURE_PAGE_TYPE_EMBEDDED_CHANGER: Int = 258

const val IMAPI_FEATURE_PAGE_TYPE_CD_ANALOG_PLAY: Int = 259

const val IMAPI_FEATURE_PAGE_TYPE_MICROCODE_UPDATE: Int = 260

const val IMAPI_FEATURE_PAGE_TYPE_TIMEOUT: Int = 261

const val IMAPI_FEATURE_PAGE_TYPE_DVD_CSS: Int = 262

const val IMAPI_FEATURE_PAGE_TYPE_REAL_TIME_STREAMING: Int = 263

const val IMAPI_FEATURE_PAGE_TYPE_LOGICAL_UNIT_SERIAL_NUMBER: Int = 264

const val IMAPI_FEATURE_PAGE_TYPE_MEDIA_SERIAL_NUMBER: Int = 265

const val IMAPI_FEATURE_PAGE_TYPE_DISC_CONTROL_BLOCKS: Int = 266

const val IMAPI_FEATURE_PAGE_TYPE_DVD_CPRM: Int = 267

const val IMAPI_FEATURE_PAGE_TYPE_FIRMWARE_INFORMATION: Int = 268

const val IMAPI_FEATURE_PAGE_TYPE_AACS: Int = 269

const val IMAPI_FEATURE_PAGE_TYPE_VCPS: Int = 272

typealias IMAPI_FORMAT2_DATA_MEDIA_STATE = Int

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_UNKNOWN: Int = 0

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_INFORMATIONAL_MASK: Int = 15

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_UNSUPPORTED_MASK: Int = 64512

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_OVERWRITE_ONLY: Int = 1

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_RANDOMLY_WRITABLE: Int = 1

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_BLANK: Int = 2

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_APPENDABLE: Int = 4

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_FINAL_SESSION: Int = 8

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_DAMAGED: Int = 1024

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_ERASE_REQUIRED: Int = 2048

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_NON_EMPTY_SESSION: Int = 4096

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_WRITE_PROTECTED: Int = 8192

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_FINALIZED: Int = 16384

const val IMAPI_FORMAT2_DATA_MEDIA_STATE_UNSUPPORTED_MEDIA: Int = 32768

typealias IMAPI_FORMAT2_DATA_WRITE_ACTION = Int

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_VALIDATING_MEDIA: Int = 0

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_FORMATTING_MEDIA: Int = 1

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_INITIALIZING_HARDWARE: Int = 2

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_CALIBRATING_POWER: Int = 3

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_WRITING_DATA: Int = 4

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_FINALIZATION: Int = 5

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_COMPLETED: Int = 6

const val IMAPI_FORMAT2_DATA_WRITE_ACTION_VERIFYING: Int = 7

typealias IMAPI_FORMAT2_RAW_CD_DATA_SECTOR_TYPE = Int

const val IMAPI_FORMAT2_RAW_CD_SUBCODE_PQ_ONLY: Int = 1

const val IMAPI_FORMAT2_RAW_CD_SUBCODE_IS_COOKED: Int = 2

const val IMAPI_FORMAT2_RAW_CD_SUBCODE_IS_RAW: Int = 3

typealias IMAPI_FORMAT2_RAW_CD_WRITE_ACTION = Int

const val IMAPI_FORMAT2_RAW_CD_WRITE_ACTION_UNKNOWN: Int = 0

const val IMAPI_FORMAT2_RAW_CD_WRITE_ACTION_PREPARING: Int = 1

const val IMAPI_FORMAT2_RAW_CD_WRITE_ACTION_WRITING: Int = 2

const val IMAPI_FORMAT2_RAW_CD_WRITE_ACTION_FINISHING: Int = 3

typealias IMAPI_FORMAT2_TAO_WRITE_ACTION = Int

const val IMAPI_FORMAT2_TAO_WRITE_ACTION_UNKNOWN: Int = 0

const val IMAPI_FORMAT2_TAO_WRITE_ACTION_PREPARING: Int = 1

const val IMAPI_FORMAT2_TAO_WRITE_ACTION_WRITING: Int = 2

const val IMAPI_FORMAT2_TAO_WRITE_ACTION_FINISHING: Int = 3

const val IMAPI_FORMAT2_TAO_WRITE_ACTION_VERIFYING: Int = 4

typealias IMAPI_MEDIA_PHYSICAL_TYPE = Int

const val IMAPI_MEDIA_TYPE_UNKNOWN: Int = 0

const val IMAPI_MEDIA_TYPE_CDROM: Int = 1

const val IMAPI_MEDIA_TYPE_CDR: Int = 2

const val IMAPI_MEDIA_TYPE_CDRW: Int = 3

const val IMAPI_MEDIA_TYPE_DVDROM: Int = 4

const val IMAPI_MEDIA_TYPE_DVDRAM: Int = 5

const val IMAPI_MEDIA_TYPE_DVDPLUSR: Int = 6

const val IMAPI_MEDIA_TYPE_DVDPLUSRW: Int = 7

const val IMAPI_MEDIA_TYPE_DVDPLUSR_DUALLAYER: Int = 8

const val IMAPI_MEDIA_TYPE_DVDDASHR: Int = 9

const val IMAPI_MEDIA_TYPE_DVDDASHRW: Int = 10

const val IMAPI_MEDIA_TYPE_DVDDASHR_DUALLAYER: Int = 11

const val IMAPI_MEDIA_TYPE_DISK: Int = 12

const val IMAPI_MEDIA_TYPE_DVDPLUSRW_DUALLAYER: Int = 13

const val IMAPI_MEDIA_TYPE_HDDVDROM: Int = 14

const val IMAPI_MEDIA_TYPE_HDDVDR: Int = 15

const val IMAPI_MEDIA_TYPE_HDDVDRAM: Int = 16

const val IMAPI_MEDIA_TYPE_BDROM: Int = 17

const val IMAPI_MEDIA_TYPE_BDR: Int = 18

const val IMAPI_MEDIA_TYPE_BDRE: Int = 19

const val IMAPI_MEDIA_TYPE_MAX: Int = 19

typealias IMAPI_MEDIA_WRITE_PROTECT_STATE = Int

const val IMAPI_WRITEPROTECTED_UNTIL_POWERDOWN: Int = 1

const val IMAPI_WRITEPROTECTED_BY_CARTRIDGE: Int = 2

const val IMAPI_WRITEPROTECTED_BY_MEDIA_SPECIFIC_REASON: Int = 4

const val IMAPI_WRITEPROTECTED_BY_SOFTWARE_WRITE_PROTECT: Int = 8

const val IMAPI_WRITEPROTECTED_BY_DISC_CONTROL_BLOCK: Int = 16

const val IMAPI_WRITEPROTECTED_READ_ONLY_MEDIA: Int = 16384

typealias IMAPI_MODE_PAGE_REQUEST_TYPE = Int

const val IMAPI_MODE_PAGE_REQUEST_TYPE_CURRENT_VALUES: Int = 0

const val IMAPI_MODE_PAGE_REQUEST_TYPE_CHANGEABLE_VALUES: Int = 1

const val IMAPI_MODE_PAGE_REQUEST_TYPE_DEFAULT_VALUES: Int = 2

const val IMAPI_MODE_PAGE_REQUEST_TYPE_SAVED_VALUES: Int = 3

typealias IMAPI_MODE_PAGE_TYPE = Int

const val IMAPI_MODE_PAGE_TYPE_READ_WRITE_ERROR_RECOVERY: Int = 1

const val IMAPI_MODE_PAGE_TYPE_MRW: Int = 3

const val IMAPI_MODE_PAGE_TYPE_WRITE_PARAMETERS: Int = 5

const val IMAPI_MODE_PAGE_TYPE_CACHING: Int = 8

const val IMAPI_MODE_PAGE_TYPE_INFORMATIONAL_EXCEPTIONS: Int = 28

const val IMAPI_MODE_PAGE_TYPE_TIMEOUT_AND_PROTECT: Int = 29

const val IMAPI_MODE_PAGE_TYPE_POWER_CONDITION: Int = 26

const val IMAPI_MODE_PAGE_TYPE_LEGACY_CAPABILITIES: Int = 42

typealias IMAPI_PROFILE_TYPE = Int

const val IMAPI_PROFILE_TYPE_INVALID: Int = 0

const val IMAPI_PROFILE_TYPE_NON_REMOVABLE_DISK: Int = 1

const val IMAPI_PROFILE_TYPE_REMOVABLE_DISK: Int = 2

const val IMAPI_PROFILE_TYPE_MO_ERASABLE: Int = 3

const val IMAPI_PROFILE_TYPE_MO_WRITE_ONCE: Int = 4

const val IMAPI_PROFILE_TYPE_AS_MO: Int = 5

const val IMAPI_PROFILE_TYPE_CDROM: Int = 8

const val IMAPI_PROFILE_TYPE_CD_RECORDABLE: Int = 9

const val IMAPI_PROFILE_TYPE_CD_REWRITABLE: Int = 10

const val IMAPI_PROFILE_TYPE_DVDROM: Int = 16

const val IMAPI_PROFILE_TYPE_DVD_DASH_RECORDABLE: Int = 17

const val IMAPI_PROFILE_TYPE_DVD_RAM: Int = 18

const val IMAPI_PROFILE_TYPE_DVD_DASH_REWRITABLE: Int = 19

const val IMAPI_PROFILE_TYPE_DVD_DASH_RW_SEQUENTIAL: Int = 20

const val IMAPI_PROFILE_TYPE_DVD_DASH_R_DUAL_SEQUENTIAL: Int = 21

const val IMAPI_PROFILE_TYPE_DVD_DASH_R_DUAL_LAYER_JUMP: Int = 22

const val IMAPI_PROFILE_TYPE_DVD_PLUS_RW: Int = 26

const val IMAPI_PROFILE_TYPE_DVD_PLUS_R: Int = 27

const val IMAPI_PROFILE_TYPE_DDCDROM: Int = 32

const val IMAPI_PROFILE_TYPE_DDCD_RECORDABLE: Int = 33

const val IMAPI_PROFILE_TYPE_DDCD_REWRITABLE: Int = 34

const val IMAPI_PROFILE_TYPE_DVD_PLUS_RW_DUAL: Int = 42

const val IMAPI_PROFILE_TYPE_DVD_PLUS_R_DUAL: Int = 43

const val IMAPI_PROFILE_TYPE_BD_ROM: Int = 64

const val IMAPI_PROFILE_TYPE_BD_R_SEQUENTIAL: Int = 65

const val IMAPI_PROFILE_TYPE_BD_R_RANDOM_RECORDING: Int = 66

const val IMAPI_PROFILE_TYPE_BD_REWRITABLE: Int = 67

const val IMAPI_PROFILE_TYPE_HD_DVD_ROM: Int = 80

const val IMAPI_PROFILE_TYPE_HD_DVD_RECORDABLE: Int = 81

const val IMAPI_PROFILE_TYPE_HD_DVD_RAM: Int = 82

const val IMAPI_PROFILE_TYPE_NON_STANDARD: Int = 65535

typealias IMAPI_READ_TRACK_ADDRESS_TYPE = Int

const val IMAPI_READ_TRACK_ADDRESS_TYPE_LBA: Int = 0

const val IMAPI_READ_TRACK_ADDRESS_TYPE_TRACK: Int = 1

const val IMAPI_READ_TRACK_ADDRESS_TYPE_SESSION: Int = 2

typealias IMMPID_CPV_ENUM = Int

const val IMMPID_CPV_BEFORE__: Int = 32767

const val IMMPID_CP_START: Int = 32768

const val IMMPID_CPV_AFTER__: Int = 32769

typealias IMMPID_MPV_ENUM = Int

const val IMMPID_MPV_BEFORE__: Int = 12287

const val IMMPID_MPV_STORE_DRIVER_HANDLE: Int = 12288

const val IMMPID_MPV_MESSAGE_CREATION_FLAGS: Int = 12289

const val IMMPID_MPV_MESSAGE_OPEN_HANDLES: Int = 12290

const val IMMPID_MPV_TOTAL_OPEN_HANDLES: Int = 12291

const val IMMPID_MPV_TOTAL_OPEN_PROPERTY_STREAM_HANDLES: Int = 12292

const val IMMPID_MPV_TOTAL_OPEN_CONTENT_HANDLES: Int = 12293

const val IMMPID_MPV_AFTER__: Int = 12294

typealias IMMPID_MP_ENUM = Int

const val IMMPID_MP_BEFORE__: Int = 4095

const val IMMPID_MP_RECIPIENT_LIST: Int = 4096

const val IMMPID_MP_CONTENT_FILE_NAME: Int = 4097

const val IMMPID_MP_SENDER_ADDRESS_SMTP: Int = 4098

const val IMMPID_MP_SENDER_ADDRESS_X500: Int = 4099

const val IMMPID_MP_SENDER_ADDRESS_X400: Int = 4100

const val IMMPID_MP_SENDER_ADDRESS_LEGACY_EX_DN: Int = 4101

const val IMMPID_MP_DOMAIN_LIST: Int = 4102

const val IMMPID_MP_PICKUP_FILE_NAME: Int = 4103

const val IMMPID_MP_AUTHENTICATED_USER_NAME: Int = 4104

const val IMMPID_MP_CONNECTION_IP_ADDRESS: Int = 4105

const val IMMPID_MP_HELO_DOMAIN: Int = 4106

const val IMMPID_MP_EIGHTBIT_MIME_OPTION: Int = 4107

const val IMMPID_MP_CHUNKING_OPTION: Int = 4108

const val IMMPID_MP_BINARYMIME_OPTION: Int = 4109

const val IMMPID_MP_REMOTE_AUTHENTICATION_TYPE: Int = 4110

const val IMMPID_MP_ERROR_CODE: Int = 4111

const val IMMPID_MP_DSN_ENVID_VALUE: Int = 4112

const val IMMPID_MP_DSN_RET_VALUE: Int = 4113

const val IMMPID_MP_REMOTE_SERVER_DSN_CAPABLE: Int = 4114

const val IMMPID_MP_ARRIVAL_TIME: Int = 4115

const val IMMPID_MP_MESSAGE_STATUS: Int = 4116

const val IMMPID_MP_EXPIRE_DELAY: Int = 4117

const val IMMPID_MP_EXPIRE_NDR: Int = 4118

const val IMMPID_MP_LOCAL_EXPIRE_DELAY: Int = 4119

const val IMMPID_MP_LOCAL_EXPIRE_NDR: Int = 4120

const val IMMPID_MP_ARRIVAL_FILETIME: Int = 4121

const val IMMPID_MP_HR_CAT_STATUS: Int = 4122

const val IMMPID_MP_MSG_GUID: Int = 4123

const val IMMPID_MP_SUPERSEDES_MSG_GUID: Int = 4124

const val IMMPID_MP_SCANNED_FOR_CRLF_DOT_CRLF: Int = 4125

const val IMMPID_MP_FOUND_EMBEDDED_CRLF_DOT_CRLF: Int = 4126

const val IMMPID_MP_MSG_SIZE_HINT: Int = 4127

const val IMMPID_MP_RFC822_MSG_ID: Int = 4128

const val IMMPID_MP_RFC822_MSG_SUBJECT: Int = 4129

const val IMMPID_MP_RFC822_FROM_ADDRESS: Int = 4130

const val IMMPID_MP_RFC822_TO_ADDRESS: Int = 4131

const val IMMPID_MP_RFC822_CC_ADDRESS: Int = 4132

const val IMMPID_MP_RFC822_BCC_ADDRESS: Int = 4133

const val IMMPID_MP_CONNECTION_SERVER_IP_ADDRESS: Int = 4134

const val IMMPID_MP_SERVER_NAME: Int = 4135

const val IMMPID_MP_SERVER_VERSION: Int = 4136

const val IMMPID_MP_NUM_RECIPIENTS: Int = 4137

const val IMMPID_MP_X_PRIORITY: Int = 4138

const val IMMPID_MP_FROM_ADDRESS: Int = 4139

const val IMMPID_MP_SENDER_ADDRESS: Int = 4140

const val IMMPID_MP_DEFERRED_DELIVERY_FILETIME: Int = 4141

const val IMMPID_MP_SENDER_ADDRESS_OTHER: Int = 4142

const val IMMPID_MP_ORIGINAL_ARRIVAL_TIME: Int = 4143

const val IMMPID_MP_MSGCLASS: Int = 4144

const val IMMPID_MP_CONTENT_TYPE: Int = 4145

const val IMMPID_MP_ENCRYPTION_TYPE: Int = 4146

const val IMMPID_MP_CONNECTION_SERVER_PORT: Int = 4147

const val IMMPID_MP_CLIENT_AUTH_USER: Int = 4148

const val IMMPID_MP_CLIENT_AUTH_TYPE: Int = 4149

const val IMMPID_MP_CRC_GLOBAL: Int = 4150

const val IMMPID_MP_CRC_RECIPS: Int = 4151

const val IMMPID_MP_INBOUND_MAIL_FROM_AUTH: Int = 4152

const val IMMPID_MP_AFTER__: Int = 4153

typealias IMMPID_NMP_ENUM = Int

const val IMMPID_NMP_BEFORE__: Int = 24575

const val IMMPID_NMP_SECONDARY_GROUPS: Int = 24576

const val IMMPID_NMP_SECONDARY_ARTNUM: Int = 24577

const val IMMPID_NMP_PRIMARY_GROUP: Int = 24578

const val IMMPID_NMP_PRIMARY_ARTID: Int = 24579

const val IMMPID_NMP_POST_TOKEN: Int = 24580

const val IMMPID_NMP_NEWSGROUP_LIST: Int = 24581

const val IMMPID_NMP_HEADERS: Int = 24582

const val IMMPID_NMP_NNTP_PROCESSING: Int = 24583

const val IMMPID_NMP_NNTP_APPROVED_HEADER: Int = 24584

const val IMMPID_NMP_AFTER__: Int = 24585

typealias IMMPID_RPV_ENUM = Int

const val IMMPID_RPV_BEFORE__: Int = 16383

const val IMMPID_RPV_DONT_DELIVER: Int = 16384

const val IMMPID_RPV_NO_NAME_COLLISIONS: Int = 16385

const val IMMPID_RPV_AFTER__: Int = 16386

typealias IMMPID_RP_ENUM = Int

const val IMMPID_RP_BEFORE__: Int = 8191

const val IMMPID_RP_DSN_NOTIFY_SUCCESS: Int = 8192

const val IMMPID_RP_DSN_NOTIFY_INVALID: Int = 8193

const val IMMPID_RP_ADDRESS_TYPE: Int = 8194

const val IMMPID_RP_ADDRESS: Int = 8195

const val IMMPID_RP_ADDRESS_TYPE_SMTP: Int = 8196

const val IMMPID_RP_ERROR_CODE: Int = 8197

const val IMMPID_RP_ERROR_STRING: Int = 8198

const val IMMPID_RP_DSN_NOTIFY_VALUE: Int = 8199

const val IMMPID_RP_DSN_ORCPT_VALUE: Int = 8200

const val IMMPID_RP_ADDRESS_SMTP: Int = 8201

const val IMMPID_RP_ADDRESS_X400: Int = 8202

const val IMMPID_RP_ADDRESS_X500: Int = 8203

const val IMMPID_RP_LEGACY_EX_DN: Int = 8204

const val IMMPID_RP_RECIPIENT_FLAGS: Int = 8205

const val IMMPID_RP_SMTP_STATUS_STRING: Int = 8206

const val IMMPID_RP_DSN_PRE_CAT_ADDRESS: Int = 8207

const val IMMPID_RP_MDB_GUID: Int = 8208

const val IMMPID_RP_USER_GUID: Int = 8209

const val IMMPID_RP_DOMAIN: Int = 8210

const val IMMPID_RP_ADDRESS_OTHER: Int = 8211

const val IMMPID_RP_DISPLAY_NAME: Int = 8212

const val IMMPID_RP_AFTER__: Int = 8213

class IMMP_MPV_STORE_DRIVER_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val guidSignature: GUID get() = memberAt(0L)
}

private fun abiIMultisession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisession_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMultisession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMultisession(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_IsSupportedOnCurrentMediaState(value0: CPointer<*>?): Int = checkHresult(abiIMultisession_7(ptr, value0))
    fun get_IsSupportedOnCurrentMediaState(value0: CValuesRef<*>?): Int = memScoped { get_IsSupportedOnCurrentMediaState(value0?.getPointer(this)) }
    fun put_InUse(value0: Short): Int = checkHresult(abiIMultisession_8(ptr, value0))
    fun get_InUse(value0: CPointer<*>?): Int = checkHresult(abiIMultisession_9(ptr, value0))
    fun get_InUse(value0: CValuesRef<*>?): Int = memScoped { get_InUse(value0?.getPointer(this)) }
    fun get_ImportRecorder(value0: CPointer<*>?): Int = checkHresult(abiIMultisession_10(ptr, value0))
    fun get_ImportRecorder(value0: CValuesRef<*>?): Int = memScoped { get_ImportRecorder(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IMultisessionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_IsSupportedOnCurrentMediaState(value0: COpaquePointer?): Int
    fun put_InUse(value0: Short): Int
    fun get_InUse(value0: COpaquePointer?): Int
    fun get_ImportRecorder(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).get_IsSupportedOnCurrentMediaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMultisessionImpl).put_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).get_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionImpl).get_ImportRecorder(a0) } },
            ))
        }
    }
}

private fun abiIMultisessionRandomWrite_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionRandomWrite_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionRandomWrite_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMultisessionRandomWrite(ptr: COpaquePointer) : IMultisession(ptr) {
    fun get_WriteUnitSize(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionRandomWrite_11(ptr, value0))
    fun get_WriteUnitSize(value0: CValuesRef<*>?): Int = memScoped { get_WriteUnitSize(value0?.getPointer(this)) }
    fun get_LastWrittenAddress(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionRandomWrite_12(ptr, value0))
    fun get_LastWrittenAddress(value0: CValuesRef<*>?): Int = memScoped { get_LastWrittenAddress(value0?.getPointer(this)) }
    fun get_TotalSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionRandomWrite_13(ptr, value0))
    fun get_TotalSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_TotalSectorsOnMedia(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca23u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)
    }
}

interface IMultisessionRandomWriteImpl : IMultisessionImpl {
    fun get_WriteUnitSize(value0: COpaquePointer?): Int
    fun get_LastWrittenAddress(value0: COpaquePointer?): Int
    fun get_TotalSectorsOnMedia(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca23u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb507ca23u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL), guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_IsSupportedOnCurrentMediaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMultisessionRandomWriteImpl).put_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_ImportRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_WriteUnitSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_LastWrittenAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionRandomWriteImpl).get_TotalSectorsOnMedia(a0) } },
            ))
        }
    }
}

private fun abiIMultisessionSequential_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionSequential_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionSequential_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionSequential_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultisessionSequential_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMultisessionSequential(ptr: COpaquePointer) : IMultisession(ptr) {
    fun get_IsFirstDataSession(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential_11(ptr, value0))
    fun get_IsFirstDataSession(value0: CValuesRef<*>?): Int = memScoped { get_IsFirstDataSession(value0?.getPointer(this)) }
    fun get_StartAddressOfPreviousSession(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential_12(ptr, value0))
    fun get_StartAddressOfPreviousSession(value0: CValuesRef<*>?): Int = memScoped { get_StartAddressOfPreviousSession(value0?.getPointer(this)) }
    fun get_LastWrittenAddressOfPreviousSession(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential_13(ptr, value0))
    fun get_LastWrittenAddressOfPreviousSession(value0: CValuesRef<*>?): Int = memScoped { get_LastWrittenAddressOfPreviousSession(value0?.getPointer(this)) }
    fun get_NextWritableAddress(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential_14(ptr, value0))
    fun get_NextWritableAddress(value0: CValuesRef<*>?): Int = memScoped { get_NextWritableAddress(value0?.getPointer(this)) }
    fun get_FreeSectorsOnMedia(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential_15(ptr, value0))
    fun get_FreeSectorsOnMedia(value0: CValuesRef<*>?): Int = memScoped { get_FreeSectorsOnMedia(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354151u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IMultisessionSequentialImpl : IMultisessionImpl {
    fun get_IsFirstDataSession(value0: COpaquePointer?): Int
    fun get_StartAddressOfPreviousSession(value0: COpaquePointer?): Int
    fun get_LastWrittenAddressOfPreviousSession(value0: COpaquePointer?): Int
    fun get_NextWritableAddress(value0: COpaquePointer?): Int
    fun get_FreeSectorsOnMedia(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354151u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354151u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_IsSupportedOnCurrentMediaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMultisessionSequentialImpl).put_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_ImportRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_IsFirstDataSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_StartAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_LastWrittenAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_NextWritableAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequentialImpl).get_FreeSectorsOnMedia(a0) } },
            ))
        }
    }
}

private fun abiIMultisessionSequential2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMultisessionSequential2(ptr: COpaquePointer) : IMultisessionSequential(ptr) {
    fun get_WriteUnitSize(value0: CPointer<*>?): Int = checkHresult(abiIMultisessionSequential2_16(ptr, value0))
    fun get_WriteUnitSize(value0: CValuesRef<*>?): Int = memScoped { get_WriteUnitSize(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca22u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)
    }
}

interface IMultisessionSequential2Impl : IMultisessionSequentialImpl {
    fun get_WriteUnitSize(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb507ca22u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb507ca22u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL), guidOf(0x27354151u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x27354150u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_IsSupportedOnCurrentMediaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMultisessionSequential2Impl).put_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_InUse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_ImportRecorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_IsFirstDataSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_StartAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_LastWrittenAddressOfPreviousSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_NextWritableAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_FreeSectorsOnMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultisessionSequential2Impl).get_WriteUnitSize(a0) } },
            ))
        }
    }
}

private fun abiIProgressItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProgressItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Description(desc: CPointer<*>?): Int = checkHresult(abiIProgressItem_7(ptr, desc))
    fun get_Description(desc: CValuesRef<*>?): Int = memScoped { get_Description(desc?.getPointer(this)) }
    fun get_FirstBlock(block: CPointer<*>?): Int = checkHresult(abiIProgressItem_8(ptr, block))
    fun get_FirstBlock(block: CValuesRef<*>?): Int = memScoped { get_FirstBlock(block?.getPointer(this)) }
    fun get_LastBlock(block: CPointer<*>?): Int = checkHresult(abiIProgressItem_9(ptr, block))
    fun get_LastBlock(block: CValuesRef<*>?): Int = memScoped { get_LastBlock(block?.getPointer(this)) }
    fun get_BlockCount(blocks: CPointer<*>?): Int = checkHresult(abiIProgressItem_10(ptr, blocks))
    fun get_BlockCount(blocks: CValuesRef<*>?): Int = memScoped { get_BlockCount(blocks?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd5u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IProgressItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Description(desc: COpaquePointer?): Int
    fun get_FirstBlock(block: COpaquePointer?): Int
    fun get_LastBlock(block: COpaquePointer?): Int
    fun get_BlockCount(blocks: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd5u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd5u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).get_FirstBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).get_LastBlock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemImpl).get_BlockCount(a0) } },
            ))
        }
    }
}

private fun abiIProgressItems_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressItems_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIProgressItems_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProgressItems_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIProgressItems_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProgressItems_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProgressItems(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIProgressItems_7(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }
    fun get_Item(Index: Int, item: CPointer<*>?): Int = checkHresult(abiIProgressItems_8(ptr, Index, item))
    fun get_Item(Index: Int, item: CValuesRef<*>?): Int = memScoped { get_Item(Index, item?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIProgressItems_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun ProgressItemFromBlock(block: UInt, item: CPointer<*>?): Int = checkHresult(abiIProgressItems_10(ptr, block, item))
    fun ProgressItemFromBlock(block: UInt, item: CValuesRef<*>?): Int = memScoped { ProgressItemFromBlock(block, item?.getPointer(this)) }
    fun ProgressItemFromDescription(description: CPointer<*>?, item: CPointer<*>?): Int = checkHresult(abiIProgressItems_11(ptr, description, item))
    fun ProgressItemFromDescription(description: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { ProgressItemFromDescription(description?.getPointer(this), item?.getPointer(this)) }
    fun get_EnumProgressItems(NewEnum: CPointer<*>?): Int = checkHresult(abiIProgressItems_12(ptr, NewEnum))
    fun get_EnumProgressItems(NewEnum: CValuesRef<*>?): Int = memScoped { get_EnumProgressItems(NewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd7u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)
    }
}

interface IProgressItemsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(NewEnum: COpaquePointer?): Int
    fun get_Item(Index: Int, item: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun ProgressItemFromBlock(block: UInt, item: COpaquePointer?): Int
    fun ProgressItemFromDescription(description: COpaquePointer?, item: COpaquePointer?): Int
    fun get_EnumProgressItems(NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c941fd7u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c941fd7u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).ProgressItemFromBlock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).ProgressItemFromDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProgressItemsImpl).get_EnumProgressItems(a0) } },
            ))
        }
    }
}

private fun abiIRawCDImageCreator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIRawCDImageCreator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRawCDImageCreator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRawCDImageCreator_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRawCDImageCreator_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRawCDImageCreator_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawCDImageCreator_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageCreator_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawCDImageCreator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateResultImage(resultStream: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_7(ptr, resultStream))
    fun CreateResultImage(resultStream: CValuesRef<*>?): Int = memScoped { CreateResultImage(resultStream?.getPointer(this)) }
    fun AddTrack(dataType: Int, data: CPointer<*>?, trackIndex: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_8(ptr, dataType, data, trackIndex))
    fun AddTrack(dataType: Int, data: CValuesRef<*>?, trackIndex: CValuesRef<*>?): Int = memScoped { AddTrack(dataType, data?.getPointer(this), trackIndex?.getPointer(this)) }
    fun AddSpecialPregap(data: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_9(ptr, data))
    fun AddSpecialPregap(data: CValuesRef<*>?): Int = memScoped { AddSpecialPregap(data?.getPointer(this)) }
    fun AddSubcodeRWGenerator(subcode: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_10(ptr, subcode))
    fun AddSubcodeRWGenerator(subcode: CValuesRef<*>?): Int = memScoped { AddSubcodeRWGenerator(subcode?.getPointer(this)) }
    fun put_ResultingImageType(value0: Int): Int = checkHresult(abiIRawCDImageCreator_11(ptr, value0))
    fun get_ResultingImageType(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_12(ptr, value0))
    fun get_ResultingImageType(value0: CValuesRef<*>?): Int = memScoped { get_ResultingImageType(value0?.getPointer(this)) }
    fun get_StartOfLeadout(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_13(ptr, value0))
    fun get_StartOfLeadout(value0: CValuesRef<*>?): Int = memScoped { get_StartOfLeadout(value0?.getPointer(this)) }
    fun put_StartOfLeadoutLimit(value0: Int): Int = checkHresult(abiIRawCDImageCreator_14(ptr, value0))
    fun get_StartOfLeadoutLimit(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_15(ptr, value0))
    fun get_StartOfLeadoutLimit(value0: CValuesRef<*>?): Int = memScoped { get_StartOfLeadoutLimit(value0?.getPointer(this)) }
    fun put_DisableGaplessAudio(value0: Short): Int = checkHresult(abiIRawCDImageCreator_16(ptr, value0))
    fun get_DisableGaplessAudio(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_17(ptr, value0))
    fun get_DisableGaplessAudio(value0: CValuesRef<*>?): Int = memScoped { get_DisableGaplessAudio(value0?.getPointer(this)) }
    fun put_MediaCatalogNumber(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_18(ptr, value0))
    fun put_MediaCatalogNumber(value0: CValuesRef<*>?): Int = memScoped { put_MediaCatalogNumber(value0?.getPointer(this)) }
    fun get_MediaCatalogNumber(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_19(ptr, value0))
    fun get_MediaCatalogNumber(value0: CValuesRef<*>?): Int = memScoped { get_MediaCatalogNumber(value0?.getPointer(this)) }
    fun put_StartingTrackNumber(value0: Int): Int = checkHresult(abiIRawCDImageCreator_20(ptr, value0))
    fun get_StartingTrackNumber(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_21(ptr, value0))
    fun get_StartingTrackNumber(value0: CValuesRef<*>?): Int = memScoped { get_StartingTrackNumber(value0?.getPointer(this)) }
    fun get_TrackInfo(trackIndex: Int, value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_22(ptr, trackIndex, value0))
    fun get_TrackInfo(trackIndex: Int, value0: CValuesRef<*>?): Int = memScoped { get_TrackInfo(trackIndex, value0?.getPointer(this)) }
    fun get_NumberOfExistingTracks(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_23(ptr, value0))
    fun get_NumberOfExistingTracks(value0: CValuesRef<*>?): Int = memScoped { get_NumberOfExistingTracks(value0?.getPointer(this)) }
    fun get_LastUsedUserSectorInImage(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_24(ptr, value0))
    fun get_LastUsedUserSectorInImage(value0: CValuesRef<*>?): Int = memScoped { get_LastUsedUserSectorInImage(value0?.getPointer(this)) }
    fun get_ExpectedTableOfContents(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageCreator_25(ptr, value0))
    fun get_ExpectedTableOfContents(value0: CValuesRef<*>?): Int = memScoped { get_ExpectedTableOfContents(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25983550u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL)
    }
}

interface IRawCDImageCreatorImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateResultImage(resultStream: COpaquePointer?): Int
    fun AddTrack(dataType: Int, data: COpaquePointer?, trackIndex: COpaquePointer?): Int
    fun AddSpecialPregap(data: COpaquePointer?): Int
    fun AddSubcodeRWGenerator(subcode: COpaquePointer?): Int
    fun put_ResultingImageType(value0: Int): Int
    fun get_ResultingImageType(value0: COpaquePointer?): Int
    fun get_StartOfLeadout(value0: COpaquePointer?): Int
    fun put_StartOfLeadoutLimit(value0: Int): Int
    fun get_StartOfLeadoutLimit(value0: COpaquePointer?): Int
    fun put_DisableGaplessAudio(value0: Short): Int
    fun get_DisableGaplessAudio(value0: COpaquePointer?): Int
    fun put_MediaCatalogNumber(value0: COpaquePointer?): Int
    fun get_MediaCatalogNumber(value0: COpaquePointer?): Int
    fun put_StartingTrackNumber(value0: Int): Int
    fun get_StartingTrackNumber(value0: COpaquePointer?): Int
    fun get_TrackInfo(trackIndex: Int, value0: COpaquePointer?): Int
    fun get_NumberOfExistingTracks(value0: COpaquePointer?): Int
    fun get_LastUsedUserSectorInImage(value0: COpaquePointer?): Int
    fun get_ExpectedTableOfContents(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25983550u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25983550u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).CreateResultImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).AddTrack(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).AddSpecialPregap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).AddSubcodeRWGenerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageCreatorImpl).put_ResultingImageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_ResultingImageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_StartOfLeadout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageCreatorImpl).put_StartOfLeadoutLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_StartOfLeadoutLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRawCDImageCreatorImpl).put_DisableGaplessAudio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_DisableGaplessAudio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).put_MediaCatalogNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_MediaCatalogNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageCreatorImpl).put_StartingTrackNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_StartingTrackNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_TrackInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_NumberOfExistingTracks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_LastUsedUserSectorInImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageCreatorImpl).get_ExpectedTableOfContents(a0) } },
            ))
        }
    }
}

private fun abiIRawCDImageTrackInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRawCDImageTrackInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRawCDImageTrackInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawCDImageTrackInfo_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRawCDImageTrackInfo_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRawCDImageTrackInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StartingLba(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_7(ptr, value0))
    fun get_StartingLba(value0: CValuesRef<*>?): Int = memScoped { get_StartingLba(value0?.getPointer(this)) }
    fun get_SectorCount(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_8(ptr, value0))
    fun get_SectorCount(value0: CValuesRef<*>?): Int = memScoped { get_SectorCount(value0?.getPointer(this)) }
    fun get_TrackNumber(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_9(ptr, value0))
    fun get_TrackNumber(value0: CValuesRef<*>?): Int = memScoped { get_TrackNumber(value0?.getPointer(this)) }
    fun get_SectorType(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_10(ptr, value0))
    fun get_SectorType(value0: CValuesRef<*>?): Int = memScoped { get_SectorType(value0?.getPointer(this)) }
    fun get_ISRC(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_11(ptr, value0))
    fun get_ISRC(value0: CValuesRef<*>?): Int = memScoped { get_ISRC(value0?.getPointer(this)) }
    fun put_ISRC(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_12(ptr, value0))
    fun put_ISRC(value0: CValuesRef<*>?): Int = memScoped { put_ISRC(value0?.getPointer(this)) }
    fun get_DigitalAudioCopySetting(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_13(ptr, value0))
    fun get_DigitalAudioCopySetting(value0: CValuesRef<*>?): Int = memScoped { get_DigitalAudioCopySetting(value0?.getPointer(this)) }
    fun put_DigitalAudioCopySetting(value0: Int): Int = checkHresult(abiIRawCDImageTrackInfo_14(ptr, value0))
    fun get_AudioHasPreemphasis(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_15(ptr, value0))
    fun get_AudioHasPreemphasis(value0: CValuesRef<*>?): Int = memScoped { get_AudioHasPreemphasis(value0?.getPointer(this)) }
    fun put_AudioHasPreemphasis(value0: Short): Int = checkHresult(abiIRawCDImageTrackInfo_16(ptr, value0))
    fun get_TrackIndexes(value0: CPointer<*>?): Int = checkHresult(abiIRawCDImageTrackInfo_17(ptr, value0))
    fun get_TrackIndexes(value0: CValuesRef<*>?): Int = memScoped { get_TrackIndexes(value0?.getPointer(this)) }
    fun AddTrackIndex(lbaOffset: Int): Int = checkHresult(abiIRawCDImageTrackInfo_18(ptr, lbaOffset))
    fun ClearTrackIndex(lbaOffset: Int): Int = checkHresult(abiIRawCDImageTrackInfo_19(ptr, lbaOffset))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25983551u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL)
    }
}

interface IRawCDImageTrackInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StartingLba(value0: COpaquePointer?): Int
    fun get_SectorCount(value0: COpaquePointer?): Int
    fun get_TrackNumber(value0: COpaquePointer?): Int
    fun get_SectorType(value0: COpaquePointer?): Int
    fun get_ISRC(value0: COpaquePointer?): Int
    fun put_ISRC(value0: COpaquePointer?): Int
    fun get_DigitalAudioCopySetting(value0: COpaquePointer?): Int
    fun put_DigitalAudioCopySetting(value0: Int): Int
    fun get_AudioHasPreemphasis(value0: COpaquePointer?): Int
    fun put_AudioHasPreemphasis(value0: Short): Int
    fun get_TrackIndexes(value0: COpaquePointer?): Int
    fun AddTrackIndex(lbaOffset: Int): Int
    fun ClearTrackIndex(lbaOffset: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25983551u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25983551u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_StartingLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_SectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_TrackNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_SectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_ISRC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).put_ISRC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_DigitalAudioCopySetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageTrackInfoImpl).put_DigitalAudioCopySetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_AudioHasPreemphasis(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRawCDImageTrackInfoImpl).put_AudioHasPreemphasis(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawCDImageTrackInfoImpl).get_TrackIndexes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageTrackInfoImpl).AddTrackIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRawCDImageTrackInfoImpl).ClearTrackIndex(a0) } },
            ))
        }
    }
}

private fun abiIRedbookDiscMaster_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedbookDiscMaster_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedbookDiscMaster_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedbookDiscMaster_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedbookDiscMaster_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedbookDiscMaster_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRedbookDiscMaster_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRedbookDiscMaster_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRedbookDiscMaster(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTotalAudioTracks(pnTracks: CPointer<*>?): Int = checkHresult(abiIRedbookDiscMaster_3(ptr, pnTracks))
    fun GetTotalAudioTracks(pnTracks: CValuesRef<*>?): Int = memScoped { GetTotalAudioTracks(pnTracks?.getPointer(this)) }
    fun GetTotalAudioBlocks(pnBlocks: CPointer<*>?): Int = checkHresult(abiIRedbookDiscMaster_4(ptr, pnBlocks))
    fun GetTotalAudioBlocks(pnBlocks: CValuesRef<*>?): Int = memScoped { GetTotalAudioBlocks(pnBlocks?.getPointer(this)) }
    fun GetUsedAudioBlocks(pnBlocks: CPointer<*>?): Int = checkHresult(abiIRedbookDiscMaster_5(ptr, pnBlocks))
    fun GetUsedAudioBlocks(pnBlocks: CValuesRef<*>?): Int = memScoped { GetUsedAudioBlocks(pnBlocks?.getPointer(this)) }
    fun GetAvailableAudioTrackBlocks(pnBlocks: CPointer<*>?): Int = checkHresult(abiIRedbookDiscMaster_6(ptr, pnBlocks))
    fun GetAvailableAudioTrackBlocks(pnBlocks: CValuesRef<*>?): Int = memScoped { GetAvailableAudioTrackBlocks(pnBlocks?.getPointer(this)) }
    fun GetAudioBlockSize(pnBlockBytes: CPointer<*>?): Int = checkHresult(abiIRedbookDiscMaster_7(ptr, pnBlockBytes))
    fun GetAudioBlockSize(pnBlockBytes: CValuesRef<*>?): Int = memScoped { GetAudioBlockSize(pnBlockBytes?.getPointer(this)) }
    fun CreateAudioTrack(nBlocks: Int): Int = checkHresult(abiIRedbookDiscMaster_8(ptr, nBlocks))
    fun AddAudioTrackBlocks(pby: CPointer<*>?, cb: Int): Int = checkHresult(abiIRedbookDiscMaster_9(ptr, pby, cb))
    fun AddAudioTrackBlocks(pby: CValuesRef<*>?, cb: Int): Int = memScoped { AddAudioTrackBlocks(pby?.getPointer(this), cb) }
    fun CloseAudioTrack(): Int = checkHresult(abiIRedbookDiscMaster_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bc42cdu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)
    }
}

interface IRedbookDiscMasterImpl {
    fun GetTotalAudioTracks(pnTracks: COpaquePointer?): Int
    fun GetTotalAudioBlocks(pnBlocks: COpaquePointer?): Int
    fun GetUsedAudioBlocks(pnBlocks: COpaquePointer?): Int
    fun GetAvailableAudioTrackBlocks(pnBlocks: COpaquePointer?): Int
    fun GetAudioBlockSize(pnBlockBytes: COpaquePointer?): Int
    fun CreateAudioTrack(nBlocks: Int): Int
    fun AddAudioTrackBlocks(pby: COpaquePointer?, cb: Int): Int
    fun CloseAudioTrack(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bc42cdu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3bc42cdu, 0x4e5cu, 0x11d3u, 0x914400104ba11c5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).GetTotalAudioTracks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).GetTotalAudioBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).GetUsedAudioBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).GetAvailableAudioTrackBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).GetAudioBlockSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRedbookDiscMasterImpl).CreateAudioTrack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRedbookDiscMasterImpl).AddAudioTrackBlocks(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRedbookDiscMasterImpl).CloseAudioTrack() } },
            ))
        }
    }
}

private fun abiIStreamConcatenate_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreamConcatenate_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStreamConcatenate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamConcatenate_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IStreamConcatenate(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun Initialize(stream1: CPointer<*>?, stream2: CPointer<*>?): Int = checkHresult(abiIStreamConcatenate_14(ptr, stream1, stream2))
    fun Initialize(stream1: CValuesRef<*>?, stream2: CValuesRef<*>?): Int = memScoped { Initialize(stream1?.getPointer(this), stream2?.getPointer(this)) }
    fun Initialize2(streams: CPointer<*>?, streamCount: UInt): Int = checkHresult(abiIStreamConcatenate_15(ptr, streams, streamCount))
    fun Initialize2(streams: CValuesRef<*>?, streamCount: UInt): Int = memScoped { Initialize2(streams?.getPointer(this), streamCount) }
    fun Append(stream: CPointer<*>?): Int = checkHresult(abiIStreamConcatenate_16(ptr, stream))
    fun Append(stream: CValuesRef<*>?): Int = memScoped { Append(stream?.getPointer(this)) }
    fun Append2(streams: CPointer<*>?, streamCount: UInt): Int = checkHresult(abiIStreamConcatenate_17(ptr, streams, streamCount))
    fun Append2(streams: CValuesRef<*>?, streamCount: UInt): Int = memScoped { Append2(streams?.getPointer(this), streamCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354146u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IStreamConcatenateImpl : windows.win32.system.com.IStreamImpl {
    fun Initialize(stream1: COpaquePointer?, stream2: COpaquePointer?): Int
    fun Initialize2(streams: COpaquePointer?, streamCount: UInt): Int
    fun Append(stream: COpaquePointer?): Int
    fun Append2(streams: COpaquePointer?, streamCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354146u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354146u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IStreamConcatenateImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStreamConcatenateImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamConcatenateImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamConcatenateImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamConcatenateImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamConcatenateImpl).Initialize2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamConcatenateImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamConcatenateImpl).Append2(a0, a1) } },
            ))
        }
    }
}

private fun abiIStreamInterleave_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IStreamInterleave(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun Initialize(streams: CPointer<*>?, interleaveSizes: CPointer<*>?, streamCount: UInt): Int = checkHresult(abiIStreamInterleave_14(ptr, streams, interleaveSizes, streamCount))
    fun Initialize(streams: CValuesRef<*>?, interleaveSizes: CValuesRef<*>?, streamCount: UInt): Int = memScoped { Initialize(streams?.getPointer(this), interleaveSizes?.getPointer(this), streamCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354147u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IStreamInterleaveImpl : windows.win32.system.com.IStreamImpl {
    fun Initialize(streams: COpaquePointer?, interleaveSizes: COpaquePointer?, streamCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354147u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354147u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IStreamInterleaveImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStreamInterleaveImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamInterleaveImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamInterleaveImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamInterleaveImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamInterleaveImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IStreamInterleaveImpl).Initialize(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIStreamPseudoRandomBased_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreamPseudoRandomBased_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreamPseudoRandomBased_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStreamPseudoRandomBased_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IStreamPseudoRandomBased(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun put_Seed(value0: UInt): Int = checkHresult(abiIStreamPseudoRandomBased_14(ptr, value0))
    fun get_Seed(value0: CPointer<*>?): Int = checkHresult(abiIStreamPseudoRandomBased_15(ptr, value0))
    fun get_Seed(value0: CValuesRef<*>?): Int = memScoped { get_Seed(value0?.getPointer(this)) }
    fun put_ExtendedSeed(values: CPointer<*>?, eCount: UInt): Int = checkHresult(abiIStreamPseudoRandomBased_16(ptr, values, eCount))
    fun put_ExtendedSeed(values: CValuesRef<*>?, eCount: UInt): Int = memScoped { put_ExtendedSeed(values?.getPointer(this), eCount) }
    fun get_ExtendedSeed(values: CPointer<*>?, eCount: CPointer<*>?): Int = checkHresult(abiIStreamPseudoRandomBased_17(ptr, values, eCount))
    fun get_ExtendedSeed(values: CValuesRef<*>?, eCount: CValuesRef<*>?): Int = memScoped { get_ExtendedSeed(values?.getPointer(this), eCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354145u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IStreamPseudoRandomBasedImpl : windows.win32.system.com.IStreamImpl {
    fun put_Seed(value0: UInt): Int
    fun get_Seed(value0: COpaquePointer?): Int
    fun put_ExtendedSeed(values: COpaquePointer?, eCount: UInt): Int
    fun get_ExtendedSeed(values: COpaquePointer?, eCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354145u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354145u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).put_Seed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).get_Seed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).put_ExtendedSeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStreamPseudoRandomBasedImpl).get_ExtendedSeed(a0, a1) } },
            ))
        }
    }
}

private fun abiIWriteEngine2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIWriteEngine2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWriteEngine2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWriteEngine2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWriteEngine2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWriteEngine2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWriteEngine2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWriteEngine2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun WriteSection(data: CPointer<*>?, startingBlockAddress: Int, numberOfBlocks: Int): Int = checkHresult(abiIWriteEngine2_7(ptr, data, startingBlockAddress, numberOfBlocks))
    fun WriteSection(data: CValuesRef<*>?, startingBlockAddress: Int, numberOfBlocks: Int): Int = memScoped { WriteSection(data?.getPointer(this), startingBlockAddress, numberOfBlocks) }
    fun CancelWrite(): Int = checkHresult(abiIWriteEngine2_8(ptr))
    fun put_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_9(ptr, value0))
    fun put_Recorder(value0: CValuesRef<*>?): Int = memScoped { put_Recorder(value0?.getPointer(this)) }
    fun get_Recorder(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_10(ptr, value0))
    fun get_Recorder(value0: CValuesRef<*>?): Int = memScoped { get_Recorder(value0?.getPointer(this)) }
    fun put_UseStreamingWrite12(value0: Short): Int = checkHresult(abiIWriteEngine2_11(ptr, value0))
    fun get_UseStreamingWrite12(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_12(ptr, value0))
    fun get_UseStreamingWrite12(value0: CValuesRef<*>?): Int = memScoped { get_UseStreamingWrite12(value0?.getPointer(this)) }
    fun put_StartingSectorsPerSecond(value0: Int): Int = checkHresult(abiIWriteEngine2_13(ptr, value0))
    fun get_StartingSectorsPerSecond(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_14(ptr, value0))
    fun get_StartingSectorsPerSecond(value0: CValuesRef<*>?): Int = memScoped { get_StartingSectorsPerSecond(value0?.getPointer(this)) }
    fun put_EndingSectorsPerSecond(value0: Int): Int = checkHresult(abiIWriteEngine2_15(ptr, value0))
    fun get_EndingSectorsPerSecond(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_16(ptr, value0))
    fun get_EndingSectorsPerSecond(value0: CValuesRef<*>?): Int = memScoped { get_EndingSectorsPerSecond(value0?.getPointer(this)) }
    fun put_BytesPerSector(value0: Int): Int = checkHresult(abiIWriteEngine2_17(ptr, value0))
    fun get_BytesPerSector(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_18(ptr, value0))
    fun get_BytesPerSector(value0: CValuesRef<*>?): Int = memScoped { get_BytesPerSector(value0?.getPointer(this)) }
    fun get_WriteInProgress(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2_19(ptr, value0))
    fun get_WriteInProgress(value0: CValuesRef<*>?): Int = memScoped { get_WriteInProgress(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354135u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IWriteEngine2Impl : windows.win32.system.com.IDispatchImpl {
    fun WriteSection(data: COpaquePointer?, startingBlockAddress: Int, numberOfBlocks: Int): Int
    fun CancelWrite(): Int
    fun put_Recorder(value0: COpaquePointer?): Int
    fun get_Recorder(value0: COpaquePointer?): Int
    fun put_UseStreamingWrite12(value0: Short): Int
    fun get_UseStreamingWrite12(value0: COpaquePointer?): Int
    fun put_StartingSectorsPerSecond(value0: Int): Int
    fun get_StartingSectorsPerSecond(value0: COpaquePointer?): Int
    fun put_EndingSectorsPerSecond(value0: Int): Int
    fun get_EndingSectorsPerSecond(value0: COpaquePointer?): Int
    fun put_BytesPerSector(value0: Int): Int
    fun get_BytesPerSector(value0: COpaquePointer?): Int
    fun get_WriteInProgress(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354135u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354135u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IWriteEngine2Impl).WriteSection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).CancelWrite() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).put_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_Recorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWriteEngine2Impl).put_UseStreamingWrite12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_UseStreamingWrite12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWriteEngine2Impl).put_StartingSectorsPerSecond(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_StartingSectorsPerSecond(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWriteEngine2Impl).put_EndingSectorsPerSecond(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_EndingSectorsPerSecond(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWriteEngine2Impl).put_BytesPerSector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_BytesPerSector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2Impl).get_WriteInProgress(a0) } },
            ))
        }
    }
}

private fun abiIWriteEngine2EventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteEngine2EventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWriteEngine2EventArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StartLba(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_7(ptr, value0))
    fun get_StartLba(value0: CValuesRef<*>?): Int = memScoped { get_StartLba(value0?.getPointer(this)) }
    fun get_SectorCount(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_8(ptr, value0))
    fun get_SectorCount(value0: CValuesRef<*>?): Int = memScoped { get_SectorCount(value0?.getPointer(this)) }
    fun get_LastReadLba(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_9(ptr, value0))
    fun get_LastReadLba(value0: CValuesRef<*>?): Int = memScoped { get_LastReadLba(value0?.getPointer(this)) }
    fun get_LastWrittenLba(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_10(ptr, value0))
    fun get_LastWrittenLba(value0: CValuesRef<*>?): Int = memScoped { get_LastWrittenLba(value0?.getPointer(this)) }
    fun get_TotalSystemBuffer(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_11(ptr, value0))
    fun get_TotalSystemBuffer(value0: CValuesRef<*>?): Int = memScoped { get_TotalSystemBuffer(value0?.getPointer(this)) }
    fun get_UsedSystemBuffer(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_12(ptr, value0))
    fun get_UsedSystemBuffer(value0: CValuesRef<*>?): Int = memScoped { get_UsedSystemBuffer(value0?.getPointer(this)) }
    fun get_FreeSystemBuffer(value0: CPointer<*>?): Int = checkHresult(abiIWriteEngine2EventArgs_13(ptr, value0))
    fun get_FreeSystemBuffer(value0: CValuesRef<*>?): Int = memScoped { get_FreeSystemBuffer(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IWriteEngine2EventArgsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StartLba(value0: COpaquePointer?): Int
    fun get_SectorCount(value0: COpaquePointer?): Int
    fun get_LastReadLba(value0: COpaquePointer?): Int
    fun get_LastWrittenLba(value0: COpaquePointer?): Int
    fun get_TotalSystemBuffer(value0: COpaquePointer?): Int
    fun get_UsedSystemBuffer(value0: COpaquePointer?): Int
    fun get_FreeSystemBuffer(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354136u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_StartLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_SectorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_LastReadLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_LastWrittenLba(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_TotalSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_UsedSystemBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteEngine2EventArgsImpl).get_FreeSystemBuffer(a0) } },
            ))
        }
    }
}

private fun abiIWriteSpeedDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteSpeedDescriptor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWriteSpeedDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWriteSpeedDescriptor(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_MediaType(value0: CPointer<*>?): Int = checkHresult(abiIWriteSpeedDescriptor_7(ptr, value0))
    fun get_MediaType(value0: CValuesRef<*>?): Int = memScoped { get_MediaType(value0?.getPointer(this)) }
    fun get_RotationTypeIsPureCAV(value0: CPointer<*>?): Int = checkHresult(abiIWriteSpeedDescriptor_8(ptr, value0))
    fun get_RotationTypeIsPureCAV(value0: CValuesRef<*>?): Int = memScoped { get_RotationTypeIsPureCAV(value0?.getPointer(this)) }
    fun get_WriteSpeed(value0: CPointer<*>?): Int = checkHresult(abiIWriteSpeedDescriptor_9(ptr, value0))
    fun get_WriteSpeed(value0: CValuesRef<*>?): Int = memScoped { get_WriteSpeed(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354144u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)
    }
}

interface IWriteSpeedDescriptorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_MediaType(value0: COpaquePointer?): Int
    fun get_RotationTypeIsPureCAV(value0: COpaquePointer?): Int
    fun get_WriteSpeed(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27354144u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27354144u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).get_MediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).get_RotationTypeIsPureCAV(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWriteSpeedDescriptorImpl).get_WriteSpeed(a0) } },
            ))
        }
    }
}

typealias LPMSGSESS = Long

typealias MEDIA_FLAGS = Int

const val MEDIA_BLANK: Int = 1

const val MEDIA_RW: Int = 2

const val MEDIA_WRITABLE: Int = 4

const val MEDIA_FORMAT_UNUSABLE_BY_IMAPI: Int = 8

typealias MEDIA_TYPES = Int

const val MEDIA_CDDA_CDROM: Int = 1

const val MEDIA_CD_ROM_XA: Int = 2

const val MEDIA_CD_I: Int = 3

const val MEDIA_CD_EXTRA: Int = 4

const val MEDIA_CD_OTHER: Int = 5

const val MEDIA_SPECIAL: Int = 6

val MSDiscMasterObj: CValue<GUID> get() = guidOf(0x520cca63u, 0x51a5u, 0x11d3u, 0x914400104ba11c5euL)

val MSDiscRecorderObj: CValue<GUID> get() = guidOf(0x520cca61u, 0x51a5u, 0x11d3u, 0x914400104ba11c5euL)

val MSEnumDiscRecordersObj: CValue<GUID> get() = guidOf(0x8a03567au, 0x63cbu, 0x4ba8u, 0xbaf652119816d1efuL)

val MsftDiscFormat2Data: CValue<GUID> get() = guidOf(0x2735412au, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftDiscFormat2Erase: CValue<GUID> get() = guidOf(0x2735412bu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftDiscFormat2RawCD: CValue<GUID> get() = guidOf(0x27354128u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftDiscFormat2TrackAtOnce: CValue<GUID> get() = guidOf(0x27354129u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftDiscMaster2: CValue<GUID> get() = guidOf(0x2735412eu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftDiscRecorder2: CValue<GUID> get() = guidOf(0x2735412du, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftFileSystemImage: CValue<GUID> get() = guidOf(0x2c941fc5u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val MsftIsoImageManager: CValue<GUID> get() = guidOf(0xceee3b62u, 0x8f56u, 0x4056u, 0x869bef16917e3efcuL)

val MsftMultisessionRandomWrite: CValue<GUID> get() = guidOf(0xb507ca24u, 0x2204u, 0x11ddu, 0x966a001aa01bbc58uL)

val MsftMultisessionSequential: CValue<GUID> get() = guidOf(0x27354122u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftRawCDImageCreator: CValue<GUID> get() = guidOf(0x25983561u, 0x9d65u, 0x49ceu, 0xb33540630d901227uL)

val MsftStreamConcatenate: CValue<GUID> get() = guidOf(0x27354125u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftStreamInterleave: CValue<GUID> get() = guidOf(0x27354124u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftStreamPrng001: CValue<GUID> get() = guidOf(0x27354126u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftStreamZero: CValue<GUID> get() = guidOf(0x27354127u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftWriteEngine2: CValue<GUID> get() = guidOf(0x2735412cu, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

val MsftWriteSpeedDescriptor: CValue<GUID> get() = guidOf(0x27354123u, 0x7f64u, 0x5b0fu, 0x8f005d77afbe261euL)

typealias PlatformId = Int

const val PlatformX86: Int = 0

const val PlatformPowerPC: Int = 1

const val PlatformMac: Int = 2

const val PlatformEFI: Int = 239

val ProgressItem: CValue<GUID> get() = guidOf(0x2c941fcbu, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

val ProgressItems: CValue<GUID> get() = guidOf(0x2c941fc9u, 0x975bu, 0x59beu, 0xa9609a2a262853a5uL)

typealias RECORDER_TYPES = Int

const val RECORDER_CDR: Int = 1

const val RECORDER_CDRW: Int = 2

class SPropAttrArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aPropAttr: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

val tagIMMPID_CPV_STRUCT: CValue<GUID> get() = guidOf(0xa2a76b2au, 0xe52du, 0x11d1u, 0xaa6400c04fa35b82uL)

class tagIMMPID_GUIDLIST_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwLast: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

val tagIMMPID_MPV_STRUCT: CValue<GUID> get() = guidOf(0xcbe69706u, 0xc9bdu, 0x11d1u, 0x9ff200c04fa37348uL)

val tagIMMPID_MP_STRUCT: CValue<GUID> get() = guidOf(0x13384cf0u, 0xb3c4u, 0x11d1u, 0xaa9200aa006bc80buL)

val tagIMMPID_NMP_STRUCT: CValue<GUID> get() = guidOf(0x7433a9aau, 0x20e2u, 0x11d2u, 0x94d600c04fa379f1uL)

val tagIMMPID_RPV_STRUCT: CValue<GUID> get() = guidOf(0x79e82049u, 0xd320u, 0x11d1u, 0x9ff400c04fa37348uL)

val tagIMMPID_RP_STRUCT: CValue<GUID> get() = guidOf(0x79e82048u, 0xd320u, 0x11d1u, 0x9ff400c04fa37348uL)

