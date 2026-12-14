@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.web.internetexplorer

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(57)

typealias ADDURL_FLAG = Int

const val ADDURL_FIRST: Int = 0

const val ADDURL_ADDTOHISTORYANDCACHE: Int = 0

const val ADDURL_ADDTOCACHE: Int = 1

const val ADDURL_Max: Int = 2147483647

val AnchorClick: CValue<GUID> get() = guidOf(0x13d5413cu, 0x33b9u, 0x11d2u, 0x95a700c04f8ecb02uL)

const val DISPID_AMBIENT_OFFLINEIFNOTCONNECTED: Int = -5501

const val DISPID_AMBIENT_SILENT: Int = -5502

const val DISPID_BEFORENAVIGATE: UInt = 0x64u

const val DISPID_NAVIGATECOMPLETE: UInt = 0x65u

const val DISPID_STATUSTEXTCHANGE: UInt = 0x66u

const val DISPID_QUIT: UInt = 0x67u

const val DISPID_DOWNLOADCOMPLETE: UInt = 0x68u

const val DISPID_COMMANDSTATECHANGE: UInt = 0x69u

const val DISPID_DOWNLOADBEGIN: UInt = 0x6au

const val DISPID_NEWWINDOW: UInt = 0x6bu

const val DISPID_PROGRESSCHANGE: UInt = 0x6cu

const val DISPID_WINDOWMOVE: UInt = 0x6du

const val DISPID_WINDOWRESIZE: UInt = 0x6eu

const val DISPID_WINDOWACTIVATE: UInt = 0x6fu

const val DISPID_PROPERTYCHANGE: UInt = 0x70u

const val DISPID_TITLECHANGE: UInt = 0x71u

const val DISPID_TITLEICONCHANGE: UInt = 0x72u

const val DISPID_FRAMEBEFORENAVIGATE: UInt = 0xc8u

const val DISPID_FRAMENAVIGATECOMPLETE: UInt = 0xc9u

const val DISPID_FRAMENEWWINDOW: UInt = 0xccu

const val DISPID_BEFORENAVIGATE2: UInt = 0xfau

const val DISPID_NEWWINDOW2: UInt = 0xfbu

const val DISPID_NAVIGATECOMPLETE2: UInt = 0xfcu

const val DISPID_ONQUIT: UInt = 0xfdu

const val DISPID_ONVISIBLE: UInt = 0xfeu

const val DISPID_ONTOOLBAR: UInt = 0xffu

const val DISPID_ONMENUBAR: UInt = 0x100u

const val DISPID_ONSTATUSBAR: UInt = 0x101u

const val DISPID_ONFULLSCREEN: UInt = 0x102u

const val DISPID_DOCUMENTCOMPLETE: UInt = 0x103u

const val DISPID_ONTHEATERMODE: UInt = 0x104u

const val DISPID_ONADDRESSBAR: UInt = 0x105u

const val DISPID_WINDOWSETRESIZABLE: UInt = 0x106u

const val DISPID_WINDOWCLOSING: UInt = 0x107u

const val DISPID_WINDOWSETLEFT: UInt = 0x108u

const val DISPID_WINDOWSETTOP: UInt = 0x109u

const val DISPID_WINDOWSETWIDTH: UInt = 0x10au

const val DISPID_WINDOWSETHEIGHT: UInt = 0x10bu

const val DISPID_CLIENTTOHOSTWINDOW: UInt = 0x10cu

const val DISPID_SETSECURELOCKICON: UInt = 0x10du

const val DISPID_FILEDOWNLOAD: UInt = 0x10eu

const val DISPID_NAVIGATEERROR: UInt = 0x10fu

const val DISPID_PRIVACYIMPACTEDSTATECHANGE: UInt = 0x110u

const val DISPID_NEWWINDOW3: UInt = 0x111u

const val DISPID_VIEWUPDATE: UInt = 0x119u

const val DISPID_SETPHISHINGFILTERSTATUS: UInt = 0x11au

const val DISPID_WINDOWSTATECHANGED: UInt = 0x11bu

const val DISPID_NEWPROCESS: UInt = 0x11cu

const val DISPID_THIRDPARTYURLBLOCKED: UInt = 0x11du

const val DISPID_REDIRECTXDOMAINBLOCKED: UInt = 0x11eu

const val DISPID_WEBWORKERSTARTED: UInt = 0x120u

const val DISPID_WEBWORKERFINISHED: UInt = 0x121u

const val DISPID_BEFORESCRIPTEXECUTE: UInt = 0x122u

const val DISPID_PRINTTEMPLATEINSTANTIATION: UInt = 0xe1u

const val DISPID_PRINTTEMPLATETEARDOWN: UInt = 0xe2u

const val DISPID_UPDATEPAGESTATUS: UInt = 0xe3u

const val DISPID_WINDOWREGISTERED: UInt = 0xc8u

const val DISPID_WINDOWREVOKED: UInt = 0xc9u

const val DISPID_RESETFIRSTBOOTMODE: UInt = 0x1u

const val DISPID_RESETSAFEMODE: UInt = 0x2u

const val DISPID_REFRESHOFFLINEDESKTOP: UInt = 0x3u

const val DISPID_ADDFAVORITE: UInt = 0x4u

const val DISPID_ADDCHANNEL: UInt = 0x5u

const val DISPID_ADDDESKTOPCOMPONENT: UInt = 0x6u

const val DISPID_ISSUBSCRIBED: UInt = 0x7u

const val DISPID_NAVIGATEANDFIND: UInt = 0x8u

const val DISPID_IMPORTEXPORTFAVORITES: UInt = 0x9u

const val DISPID_AUTOCOMPLETESAVEFORM: UInt = 0xau

const val DISPID_AUTOSCAN: UInt = 0xbu

const val DISPID_AUTOCOMPLETEATTACH: UInt = 0xcu

const val DISPID_SHOWBROWSERUI: UInt = 0xdu

const val DISPID_ADDSEARCHPROVIDER: UInt = 0xeu

const val DISPID_RUNONCESHOWN: UInt = 0xfu

const val DISPID_SKIPRUNONCE: UInt = 0x10u

const val DISPID_CUSTOMIZESETTINGS: UInt = 0x11u

const val DISPID_SQMENABLED: UInt = 0x12u

const val DISPID_PHISHINGENABLED: UInt = 0x13u

const val DISPID_BRANDIMAGEURI: UInt = 0x14u

const val DISPID_SKIPTABSWELCOME: UInt = 0x15u

const val DISPID_DIAGNOSECONNECTION: UInt = 0x16u

const val DISPID_CUSTOMIZECLEARTYPE: UInt = 0x17u

const val DISPID_ISSEARCHPROVIDERINSTALLED: UInt = 0x18u

const val DISPID_ISSEARCHMIGRATED: UInt = 0x19u

const val DISPID_DEFAULTSEARCHPROVIDER: UInt = 0x1au

const val DISPID_RUNONCEREQUIREDSETTINGSCOMPLETE: UInt = 0x1bu

const val DISPID_RUNONCEHASSHOWN: UInt = 0x1cu

const val DISPID_SEARCHGUIDEURL: UInt = 0x1du

const val DISPID_ADDSERVICE: UInt = 0x1eu

const val DISPID_ISSERVICEINSTALLED: UInt = 0x1fu

const val DISPID_ADDTOFAVORITESBAR: UInt = 0x20u

const val DISPID_BUILDNEWTABPAGE: UInt = 0x21u

const val DISPID_SETRECENTLYCLOSEDVISIBLE: UInt = 0x22u

const val DISPID_SETACTIVITIESVISIBLE: UInt = 0x23u

const val DISPID_CONTENTDISCOVERYRESET: UInt = 0x24u

const val DISPID_INPRIVATEFILTERINGENABLED: UInt = 0x25u

const val DISPID_SUGGESTEDSITESENABLED: UInt = 0x26u

const val DISPID_ENABLESUGGESTEDSITES: UInt = 0x27u

const val DISPID_NAVIGATETOSUGGESTEDSITES: UInt = 0x28u

const val DISPID_SHOWTABSHELP: UInt = 0x29u

const val DISPID_SHOWINPRIVATEHELP: UInt = 0x2au

const val DISPID_ISSITEMODE: UInt = 0x2bu

const val DISPID_SETSITEMODEICONOVERLAY: UInt = 0x2cu

const val DISPID_CLEARSITEMODEICONOVERLAY: UInt = 0x2du

const val DISPID_UPDATETHUMBNAILBUTTON: UInt = 0x2eu

const val DISPID_SETTHUMBNAILBUTTONS: UInt = 0x2fu

const val DISPID_ADDTHUMBNAILBUTTONS: UInt = 0x30u

const val DISPID_ADDSITEMODE: UInt = 0x31u

const val DISPID_SETSITEMODEPROPERTIES: UInt = 0x32u

const val DISPID_SITEMODECREATEJUMPLIST: UInt = 0x33u

const val DISPID_SITEMODEADDJUMPLISTITEM: UInt = 0x34u

const val DISPID_SITEMODECLEARJUMPLIST: UInt = 0x35u

const val DISPID_SITEMODEADDBUTTONSTYLE: UInt = 0x36u

const val DISPID_SITEMODESHOWBUTTONSTYLE: UInt = 0x37u

const val DISPID_SITEMODESHOWJUMPLIST: UInt = 0x38u

const val DISPID_ADDTRACKINGPROTECTIONLIST: UInt = 0x39u

const val DISPID_SITEMODEACTIVATE: UInt = 0x3au

const val DISPID_ISSITEMODEFIRSTRUN: UInt = 0x3bu

const val DISPID_TRACKINGPROTECTIONENABLED: UInt = 0x3cu

const val DISPID_ACTIVEXFILTERINGENABLED: UInt = 0x3du

const val DISPID_PROVISIONNETWORKS: UInt = 0x3eu

const val DISPID_REPORTSAFEURL: UInt = 0x3fu

const val DISPID_SITEMODEREFRESHBADGE: UInt = 0x40u

const val DISPID_SITEMODECLEARBADGE: UInt = 0x41u

const val DISPID_DIAGNOSECONNECTIONUILESS: UInt = 0x42u

const val DISPID_LAUNCHNETWORKCLIENTHELP: UInt = 0x43u

const val DISPID_CHANGEDEFAULTBROWSER: UInt = 0x44u

const val DISPID_STOPPERIODICUPDATE: UInt = 0x45u

const val DISPID_STARTPERIODICUPDATE: UInt = 0x46u

const val DISPID_CLEARNOTIFICATION: UInt = 0x47u

const val DISPID_ENABLENOTIFICATIONQUEUE: UInt = 0x48u

const val DISPID_PINNEDSITESTATE: UInt = 0x49u

const val DISPID_LAUNCHINTERNETOPTIONS: UInt = 0x4au

const val DISPID_STARTPERIODICUPDATEBATCH: UInt = 0x4bu

const val DISPID_ENABLENOTIFICATIONQUEUESQUARE: UInt = 0x4cu

const val DISPID_ENABLENOTIFICATIONQUEUEWIDE: UInt = 0x4du

const val DISPID_ENABLENOTIFICATIONQUEUELARGE: UInt = 0x4eu

const val DISPID_SCHEDULEDTILENOTIFICATION: UInt = 0x4fu

const val DISPID_REMOVESCHEDULEDTILENOTIFICATION: UInt = 0x50u

const val DISPID_STARTBADGEUPDATE: UInt = 0x51u

const val DISPID_STOPBADGEUPDATE: UInt = 0x52u

const val DISPID_ISMETAREFERRERAVAILABLE: UInt = 0x53u

const val DISPID_SETEXPERIMENTALFLAG: UInt = 0x54u

const val DISPID_GETEXPERIMENTALFLAG: UInt = 0x55u

const val DISPID_SETEXPERIMENTALVALUE: UInt = 0x56u

const val DISPID_GETEXPERIMENTALVALUE: UInt = 0x57u

const val DISPID_HASNEEDIEAUTOLAUNCHFLAG: UInt = 0x58u

const val DISPID_GETNEEDIEAUTOLAUNCHFLAG: UInt = 0x59u

const val DISPID_SETNEEDIEAUTOLAUNCHFLAG: UInt = 0x5au

const val DISPID_LAUNCHIE: UInt = 0x5bu

const val DISPID_RESETEXPERIMENTALFLAGS: UInt = 0x5cu

const val DISPID_GETCVLISTDATA: UInt = 0x5du

const val DISPID_GETCVLISTLOCALDATA: UInt = 0x5eu

const val DISPID_GETEMIELISTDATA: UInt = 0x5fu

const val DISPID_GETEMIELISTLOCALDATA: UInt = 0x60u

const val DISPID_OPENFAVORITESPANE: UInt = 0x61u

const val DISPID_OPENFAVORITESSETTINGS: UInt = 0x62u

const val DISPID_LAUNCHINHVSI: UInt = 0x63u

const val DISPID_GETNEEDHVSIAUTOLAUNCHFLAG: UInt = 0x64u

const val DISPID_SETNEEDHVSIAUTOLAUNCHFLAG: UInt = 0x65u

const val DISPID_HASNEEDHVSIAUTOLAUNCHFLAG: UInt = 0x66u

const val DISPID_GETOSSKU: UInt = 0x67u

const val DISPID_SETMSDEFAULTS: UInt = 0x68u

const val DISPID_SHELLUIHELPERLAST: UInt = 0x69u

const val DISPID_ADVANCEERROR: UInt = 0xau

const val DISPID_RETREATERROR: UInt = 0xbu

const val DISPID_CANADVANCEERROR: UInt = 0xcu

const val DISPID_CANRETREATERROR: UInt = 0xdu

const val DISPID_GETERRORLINE: UInt = 0xeu

const val DISPID_GETERRORCHAR: UInt = 0xfu

const val DISPID_GETERRORCODE: UInt = 0x10u

const val DISPID_GETERRORMSG: UInt = 0x11u

const val DISPID_GETERRORURL: UInt = 0x12u

const val DISPID_GETDETAILSSTATE: UInt = 0x13u

const val DISPID_SETDETAILSSTATE: UInt = 0x14u

const val DISPID_GETPERERRSTATE: UInt = 0x15u

const val DISPID_SETPERERRSTATE: UInt = 0x16u

const val DISPID_GETALWAYSSHOWLOCKSTATE: UInt = 0x17u

const val DISPID_FAVSELECTIONCHANGE: UInt = 0x1u

const val DISPID_SELECTIONCHANGE: UInt = 0x2u

const val DISPID_DOUBLECLICK: UInt = 0x3u

const val DISPID_INITIALIZED: UInt = 0x4u

const val DISPID_MOVESELECTIONUP: UInt = 0x1u

const val DISPID_MOVESELECTIONDOWN: UInt = 0x2u

const val DISPID_RESETSORT: UInt = 0x3u

const val DISPID_NEWFOLDER: UInt = 0x4u

const val DISPID_SYNCHRONIZE: UInt = 0x5u

const val DISPID_IMPORT: UInt = 0x6u

const val DISPID_EXPORT: UInt = 0x7u

const val DISPID_INVOKECONTEXTMENU: UInt = 0x8u

const val DISPID_MOVESELECTIONTO: UInt = 0x9u

const val DISPID_SUBSCRIPTIONSENABLED: UInt = 0xau

const val DISPID_CREATESUBSCRIPTION: UInt = 0xbu

const val DISPID_DELETESUBSCRIPTION: UInt = 0xcu

const val DISPID_SETROOT: UInt = 0xdu

const val DISPID_ENUMOPTIONS: UInt = 0xeu

const val DISPID_SELECTEDITEM: UInt = 0xfu

const val DISPID_ROOT: UInt = 0x10u

const val DISPID_DEPTH: UInt = 0x11u

const val DISPID_MODE: UInt = 0x12u

const val DISPID_FLAGS: UInt = 0x13u

const val DISPID_TVFLAGS: UInt = 0x14u

const val DISPID_NSCOLUMNS: UInt = 0x15u

const val DISPID_COUNTVIEWTYPES: UInt = 0x16u

const val DISPID_SETVIEWTYPE: UInt = 0x17u

const val DISPID_SELECTEDITEMS: UInt = 0x18u

const val DISPID_EXPAND: UInt = 0x19u

const val DISPID_UNSELECTALL: UInt = 0x1au

const val TF_NAVIGATE: UInt = 0x7faeabacu

const val TARGET_NOTIFY_OBJECT_NAME: String = "863a99a0-21bc-11d0-82b4-00a0c90c29c5"

const val IEPROCESS_MODULE_NAME: String = "IERtUtil.dll"

const val IEGetProcessModule_PROC_NAME: String = "IEGetProcessModule"

const val IEGetTabWindowExports_PROC_NAME: String = "IEGetTabWindowExports"

const val TSZMICROSOFTPATH: String = "Software\\Microsoft"

const val SZ_IE_MAIN: String = "Main"

const val REGSTR_VAL_SMOOTHSCROLL: String = "SmoothScroll"

const val REGSTR_VAL_SMOOTHSCROLL_DEF: UInt = 0x1u

const val REGSTR_VAL_SHOWTOOLBAR: String = "Show_ToolBar"

const val REGSTR_VAL_SHOWADDRESSBAR: String = "Show_URLToolBar"

const val REGSTR_VAL_STARTPAGE: String = "Start Page"

const val REGSTRA_VAL_STARTPAGE: String = "Start Page"

const val REGSTR_VAL_SEARCHPAGE: String = "Search Page"

const val REGSTR_VAL_LOCALPAGE: String = "Local Page"

const val REGSTR_VAL_USESTYLESHEETS: String = "Use Stylesheets"

const val REGSTR_VAL_USESTYLESHEETS_DEF: String = "yes"

const val REGSTR_VAL_USEICM: String = "UseICM"

const val REGSTR_VAL_USEICM_DEF: UInt = 0x0u

const val REGSTR_VAL_SHOWFOCUS: String = "Tabstop - MouseDown"

const val REGSTR_VAL_SHOWFOCUS_DEF: String = "no"

const val REGSTR_VAL_LOADIMAGES: String = "Display Inline Images"

const val REGSTR_VAL_PLAYSOUNDS: String = "Play_Background_Sounds"

const val REGSTR_VAL_PLAYVIDEOS: String = "Display Inline Videos"

const val REGSTR_VAL_ANCHORUNDERLINE: String = "Anchor Underline"

const val REGSTR_VAL_USEDLGCOLORS: String = "Use_DlgBox_Colors"

const val REGSTR_VAL_CHECKASSOC: String = "Check_Associations"

const val REGSTR_VAL_SHOWFULLURLS: String = "Show_FullURL"

const val REGSTR_VAL_AUTOSEARCH: String = "Do404Search"

const val REGSTR_VAL_AUTONAVIGATE: String = "SearchForExtensions"

const val REGSTR_VAL_HTTP_ERRORS: String = "Friendly http errors"

const val REGSTR_VAL_USEIBAR: String = "UseBar"

const val SZ_IE_SETTINGS: String = "Settings"

const val REGSTR_VAL_IE_CUSTOMCOLORS: String = "Custom Colors"

const val REGSTR_VAL_ANCHORCOLOR: String = "Anchor Color"

const val REGSTR_VAL_ANCHORCOLORVISITED: String = "Anchor Color Visited"

const val REGSTR_VAL_BACKGROUNDCOLOR: String = "Background Color"

const val REGSTR_VAL_TEXTCOLOR: String = "Text Color"

const val REGSTR_VAL_ANCHORCOLORHOVER: String = "Anchor Color Hover"

const val REGSTR_VAL_USEHOVERCOLOR: String = "Use Anchor Hover Color"

const val SZ_IE_SECURITY: String = "Security"

const val REGSTR_VAL_SAFETYWARNINGLEVEL: String = "Safety Warning Level"

const val SZ_IE_DEFAULT_HTML_EDITOR: String = "Default HTML Editor"

const val REGSTR_VAL_USEAUTOAPPEND: String = "Append Completion"

const val REGSTR_VAL_USEAUTOSUGGEST: String = "AutoSuggest"

const val REGSTR_VAL_USEAUTOCOMPLETE: String = "Use AutoComplete"

const val SZ_IE_IBAR: String = "Bar"

const val SZ_IE_IBAR_BANDS: String = "Bands"

const val REGSTR_VAL_USERAGENT: String = "User Agent"

const val REGSTR_VAL_INTERNETENTRY: String = "InternetProfile"

const val REGSTR_VAL_INTERNETPROFILE: String = "InternetProfile"

const val REGSTR_VAL_INTERNETENTRYBKUP: String = "BackupInternetProfile"

const val REGSTR_VAL_CODEDOWNLOAD: String = "Code Download"

const val REGSTR_VAL_CODEDOWNLOAD_DEF: String = "yes"

const val REGSTR_PATH_INETCPL_RESTRICTIONS: String = "Software\\Policies\\Microsoft\\Internet Explorer\\Control Panel"

const val REGSTR_VAL_INETCPL_GENERALTAB: String = "GeneralTab"

const val REGSTR_VAL_INETCPL_SECURITYTAB: String = "SecurityTab"

const val REGSTR_VAL_INETCPL_CONTENTTAB: String = "ContentTab"

const val REGSTR_VAL_INETCPL_CONNECTIONSTAB: String = "ConnectionsTab"

const val REGSTR_VAL_INETCPL_PROGRAMSTAB: String = "ProgramsTab"

const val REGSTR_VAL_INETCPL_ADVANCEDTAB: String = "AdvancedTab"

const val REGSTR_VAL_INETCPL_PRIVACYTAB: String = "PrivacyTab"

const val REGSTR_VAL_INETCPL_IEAK: String = "IEAKContext"

const val REGSTR_VAL_DIRECTORY: String = "Directory"

const val REGSTR_VAL_NEWDIRECTORY: String = "NewDirectory"

const val REGSTR_VAL_CACHEPREFIX: String = "CachePrefix"

const val SZ_IE_SEARCHSTRINGS: String = "UrlTemplate"

const val MAX_SEARCH_FORMAT_STRING: UInt = 0xffu

const val SZ_IE_THRESHOLDS: String = "ErrorThresholds"

const val REGSTR_VAL_ACCESSMEDIUM: String = "AccessMedium"

const val REGSTR_VAL_ACCESSTYPE: String = "AccessType"

const val REGSTR_VAL_AUTODIALDLLNAME: String = "AutodialDllName"

const val REGSTR_VAL_AUTODIALFCNNAME: String = "AutodialFcnName"

const val REGSTR_VAL_AUTODIAL_MONITORCLASSNAME: String = "MS_AutodialMonitor"

const val REGSTR_VAL_AUTODIAL_TRYONLYONCE: String = "TryAutodialOnce"

const val REGSTR_PATH_REMOTEACCESS: String = "RemoteAccess"

const val REGSTR_PATH_REMOTEACESS: String = "RemoteAccess"

const val REGSTR_VAL_RNAINSTALLED: String = "Installed"

const val REGSTR_VAL_ENABLEAUTODIAL: String = "EnableAutodial"

const val REGSTR_VAL_ENABLEUNATTENDED: String = "EnableUnattended"

const val REGSTR_VAL_NONETAUTODIAL: String = "NoNetAutodial"

const val REGSTR_VAL_REDIALATTEMPTS: String = "RedialAttempts"

const val REGSTR_VAL_REDIALINTERVAL: String = "RedialWait"

const val REGSTR_VAL_ENABLEAUTODIALDISCONNECT: String = "EnableAutodisconnect"

const val REGSTR_VAL_ENABLEAUTODISCONNECT: String = "EnableAutodisconnect"

const val REGSTR_VAL_ENABLEEXITDISCONNECT: String = "EnableExitDisconnect"

const val REGSTR_VAL_ENABLESECURITYCHECK: String = "EnableSecurityCheck"

const val REGSTR_VAL_COVEREXCLUDE: String = "CoverExclude"

const val REGSTR_VAL_DISCONNECTIDLETIME: String = "DisconnectIdleTime"

const val REGSTR_VAL_MOSDISCONNECT: String = "DisconnectTimeout"

const val REGSTR_VAL_PROXYENABLE: String = "ProxyEnable"

const val REGSTR_VAL_PROXYSERVER: String = "ProxyServer"

const val REGSTR_VAL_PROXYOVERRIDE: String = "ProxyOverride"

const val REGSTR_VAL_BYPASSAUTOCONFIG: String = "BypassAutoconfig"

const val SZTRUSTWARNLEVEL: String = "Trust Warning Level"

const val REGSTR_VAL_TRUSTWARNINGLEVEL_HIGH: String = "High"

const val REGSTR_VAL_TRUSTWARNINGLEVEL_MED: String = "Medium"

const val REGSTR_VAL_TRUSTWARNINGLEVEL_LOW: String = "No Security"

const val REGSTR_VAL_SECURITYWARNONSEND: String = "WarnOnPost"

const val REGSTR_VAL_SECURITYWARNONSEND_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYWARNONSENDALWAYS: String = "WarnAlwaysOnPost"

const val REGSTR_VAL_SECURITYWARNONSENDALWAYS_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYWARNONVIEW: String = "WarnOnView"

const val REGSTR_VAL_SECURITYWARNONVIEW_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYALLOWCOOKIES: String = "AllowCookies"

const val REGSTR_VAL_SECURITYALLOWCOOKIES_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYWARNONZONECROSSING: String = "WarnOnZoneCrossing"

const val REGSTR_VAL_SECURITYWARNONZONECROSSING_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYWARNONBADCERTVIEWING: String = "WarnOnBadCertRecving"

const val REGSTR_VAL_SECURITYWARNONBADCERTVIEWING_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYWARNONBADCERTSENDING: String = "WarnOnBadCertSending"

const val REGSTR_VAL_SECURITYWARNONBADCERTSENDING_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYDISABLECACHINGOFSSLPAGES: String = "DisableCachingOfSSLPages"

const val REGSTR_VAL_SECURITYDISABLECACHINGOFSSLPAGES_DEF: UInt = 0x0u

const val REGSTR_VAL_SECURITYACTIVEX: String = "Security_RunActiveXControls"

const val REGSTR_VAL_SECURITYACTIVEX_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYACTICEXSCRIPTS: String = "Security_RunScripts"

const val REGSTR_VAL_SECURITYACTICEXSCRIPTS_DEF: UInt = 0x1u

const val REGSTR_VAL_SECURITYJAVA: String = "Security_RunJavaApplets"

const val REGSTR_VAL_SECURITYJAVA_DEF: UInt = 0x1u

const val SZJAVAVMPATH: String = "\\Java VM"

const val REGSTR_VAL_JAVAJIT: String = "EnableJIT"

const val REGSTR_VAL_JAVAJIT_DEF: UInt = 0x0u

const val REGSTR_VAL_JAVALOGGING: String = "EnableLogging"

const val REGSTR_VAL_JAVALOGGING_DEF: UInt = 0x0u

const val SZTOOLBAR: String = "\\Toolbar"

const val REGSTR_VAL_DAYSTOKEEP: String = "DaysToKeep"

const val SZNOTEXT: String = "NoText"

const val SZVISIBLE: String = "VisibleBands"

const val REGSTR_VAL_VISIBLEBANDS: String = "VisibleBands"

const val REGSTR_VAL_VISIBLEBANDS_DEF: UInt = 0x7u

const val TOOLSBAND: UInt = 0x1u

const val ADDRESSBAND: UInt = 0x2u

const val LINKSBAND: UInt = 0x4u

const val SZBACKBITMAP: String = "BackBitmap"

const val REGSTR_VAL_BACKBITMAP: String = "BackBitmap"

const val REGSTR_SHIFTQUICKSUFFIX: String = "ShiftQuickCompleteSuffix"

const val TSZSCHANNELPATH: String = "SYSTEM\\CurrentControlSet\\Control\\SecurityProviders\\SCHANNEL"

const val REGSTR_VAL_SCHANNELENABLEPROTOCOL: String = "Enabled"

const val REGSTR_VAL_SCHANNELENABLEPROTOCOL_DEF: UInt = 0x1u

const val TSZINTERNETCLIENTSPATH: String = "Software\\Microsoft\\Internet Explorer\\Unix"

const val REGSTR_PATH_DEFAULT: String = "default"

const val REGSTR_PATH_CURRENT: String = "current"

const val IE_USE_OE_PRESENT_HKEY: Int = -2147483646

const val IE_USE_OE_PRESENT_KEY: String = "Software\\Microsoft\\Windows\\CurrentVersion\\app.paths\\msimn.exe"

const val IE_USE_OE_MAIL_HKEY: Int = -2147483647

const val IE_USE_OE_MAIL_KEY: String = "Software\\Microsoft\\Internet Explorer\\Mail"

const val IE_USE_OE_MAIL_VALUE: String = "Use Outlook Express"

const val IE_USE_OE_NEWS_HKEY: Int = -2147483647

const val IE_USE_OE_NEWS_KEY: String = "Software\\Microsoft\\Internet Explorer\\News"

const val IE_USE_OE_NEWS_VALUE: String = "Use Outlook Express"

const val TSZPROTOCOLSPATH: String = "Protocols\\"

const val TSZMAILTOPROTOCOL: String = "mailto"

const val TSZNEWSPROTOCOL: String = "news"

const val TSZCALLTOPROTOCOL: String = "callto"

const val TSZLDAPPROTOCOL: String = "ldap"

const val TSZCALENDARPROTOCOL: String = "unk"

const val TSZVSOURCEPROTOCOL: String = "view source"

const val REGSTR_VAL_DEFAULT_CODEPAGE: String = "Default_CodePage"

const val REGSTR_VAL_DEFAULT_SCRIPT: String = "Default_Script"

const val REGSTR_VAL_ACCEPT_LANGUAGE: String = "AcceptLanguage"

const val REGSTR_VAL_FONT_SCRIPTS: String = "Scripts"

const val REGSTR_VAL_FONT_SCRIPT: String = "Script"

const val REGSTR_VAL_FONT_SCRIPT_NAME: String = "Script"

const val REGSTR_VAL_DEF_ENCODING: String = "Default_Encoding"

const val REGSTR_VAL_DEF_INETENCODING: String = "Default_InternetEncoding"

const val REGSTR_VAL_FIXED_FONT: String = "IEFixedFontName"

const val REGSTR_VAL_SCRIPT_FIXED_FONT: String = "IEFixedFontName"

const val REGSTR_VAL_PROP_FONT: String = "IEPropFontName"

const val REGSTR_VAL_SCRIPT_PROP_FONT: String = "IEPropFontName"

const val REGSTR_VAL_FONT_SIZE: String = "IEFontSize"

const val REGSTR_VAL_FONT_SIZE_DEF: UInt = 0x2u

const val REGSTR_VAL_AUTODETECT: String = "AutoDetect"

const val REGSTR_PATH_MIME_DATABASE: String = "MIME\\Database"

const val REGSTR_VAL_CODEPAGE: String = "CodePage"

const val REGSTR_VAL_INETENCODING: String = "InternetEncoding"

const val REGSTR_VAL_FAMILY: String = "Family"

const val REGSTR_VAL_LEVEL: String = "Level"

const val REGSTR_VAL_ALIASTO: String = "AliasForCharset"

const val REGSTR_VAL_ENCODENAME: String = "EncodingName"

const val REGSTR_VAL_DESCRIPTION: String = "Description"

const val REGSTR_VAL_WEBCHARSET: String = "WebCharset"

const val REGSTR_VAL_BODYCHARSET: String = "BodyCharset"

const val REGSTR_VAL_HEADERCHARSET: String = "HeaderCharset"

const val REGSTR_VAL_FIXEDWIDTHFONT: String = "FixedWidthFont"

const val REGSTR_VAL_PROPORTIONALFONT: String = "ProportionalFont"

const val REGSTR_VAL_PRIVCONVERTER: String = "PrivConverter"

const val IECMDID_CLEAR_AUTOCOMPLETE_FOR_FORMS: UInt = 0x0u

const val IECMDID_SETID_AUTOCOMPLETE_FOR_FORMS: UInt = 0x1u

const val IECMDID_BEFORENAVIGATE_GETSHELLBROWSE: UInt = 0x2u

const val IECMDID_BEFORENAVIGATE_DOEXTERNALBROWSE: UInt = 0x3u

const val IECMDID_BEFORENAVIGATE_GETIDLIST: UInt = 0x4u

const val IECMDID_SET_INVOKE_DEFAULT_BROWSER_ON_NEW_WINDOW: UInt = 0x5u

const val IECMDID_GET_INVOKE_DEFAULT_BROWSER_ON_NEW_WINDOW: UInt = 0x6u

const val IECMDID_ARG_CLEAR_FORMS_ALL: UInt = 0x0u

const val IECMDID_ARG_CLEAR_FORMS_ALL_BUT_PASSWORDS: UInt = 0x1u

const val IECMDID_ARG_CLEAR_FORMS_PASSWORDS_ONLY: UInt = 0x2u

val CATID_MSOfficeAntiVirus: CValue<GUID> get() = guidOf(0x56ffcc30u, 0xd398u, 0x11d0u, 0xb2ae00a0c908fa49uL)

const val msoedmEnable: UInt = 0x1u

const val msoedmDisable: UInt = 0x2u

const val msoedmDontOpen: UInt = 0x3u

const val msoslUndefined: UInt = 0x0u

const val msoslNone: UInt = 0x1u

const val msoslMedium: UInt = 0x2u

const val msoslHigh: UInt = 0x3u

const val msodsvNoMacros: UInt = 0x0u

const val msodsvUnsigned: UInt = 0x1u

const val msodsvPassedTrusted: UInt = 0x2u

const val msodsvFailed: UInt = 0x3u

const val msodsvLowSecurityLevel: UInt = 0x4u

const val msodsvPassedTrustedCert: UInt = 0x5u

const val STATURL_QUERYFLAG_ISCACHED: UInt = 0x10000u

const val STATURL_QUERYFLAG_NOURL: UInt = 0x20000u

const val STATURL_QUERYFLAG_NOTITLE: UInt = 0x40000u

const val STATURL_QUERYFLAG_TOPLEVEL: UInt = 0x80000u

const val STATURLFLAG_ISCACHED: UInt = 0x1u

const val STATURLFLAG_ISTOPLEVEL: UInt = 0x2u

const val SURFACE_LOCK_EXCLUSIVE: UInt = 0x1u

const val SURFACE_LOCK_ALLOW_DISCARD: UInt = 0x2u

const val SURFACE_LOCK_WAIT: UInt = 0x4u

const val E_SURFACE_NOSURFACE: Int = -2147434496

const val E_SURFACE_UNKNOWN_FORMAT: Int = -2147434495

const val E_SURFACE_NOTMYPOINTER: Int = -2147434494

const val E_SURFACE_DISCARDED: Int = -2147434493

const val E_SURFACE_NODC: Int = -2147434492

const val E_SURFACE_NOTMYDC: Int = -2147434491

const val S_SURFACE_DISCARDED: Int = 49155

const val COLOR_NO_TRANSPARENT: UInt = 0xffffffffu

const val IMGDECODE_EVENT_PROGRESS: UInt = 0x1u

const val IMGDECODE_EVENT_PALETTE: UInt = 0x2u

const val IMGDECODE_EVENT_BEGINBITS: UInt = 0x4u

const val IMGDECODE_EVENT_BITSCOMPLETE: UInt = 0x8u

const val IMGDECODE_EVENT_USEDDRAW: UInt = 0x10u

const val IMGDECODE_HINT_TOPDOWN: UInt = 0x1u

const val IMGDECODE_HINT_BOTTOMUP: UInt = 0x2u

const val IMGDECODE_HINT_FULLWIDTH: UInt = 0x4u

const val MAPMIME_DEFAULT: UInt = 0x0u

const val MAPMIME_CLSID: UInt = 0x1u

const val MAPMIME_DISABLE: UInt = 0x2u

const val MAPMIME_DEFAULT_ALWAYS: UInt = 0x3u

const val TIMERMODE_NORMAL: UInt = 0x0u

const val TIMERMODE_VISIBILITYAWARE: UInt = 0x1u

fun IEAssociateThreadWithTab(dwTabThreadID: UInt, dwAssociatedThreadID: UInt): Int = proc(procs, 0, "Ieframe.dll", "IEAssociateThreadWithTab").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwTabThreadID.toInt(), dwAssociatedThreadID.toInt())

fun IEDisassociateThreadWithTab(dwTabThreadID: UInt, dwAssociatedThreadID: UInt): Int = proc(procs, 1, "Ieframe.dll", "IEDisassociateThreadWithTab").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwTabThreadID.toInt(), dwAssociatedThreadID.toInt())

fun IEIsInPrivateBrowsing(): Int = proc(procs, 2, "Ieframe.dll", "IEIsInPrivateBrowsing").toCPointer<CFunction<() -> Int>>()!!()

fun IEInPrivateFilteringEnabled(): Int = proc(procs, 3, "Ieframe.dll", "IEInPrivateFilteringEnabled").toCPointer<CFunction<() -> Int>>()!!()

fun IETrackingProtectionEnabled(): Int = proc(procs, 4, "Ieframe.dll", "IETrackingProtectionEnabled").toCPointer<CFunction<() -> Int>>()!!()

fun IESaveFile(hState: CPointer<*>?, lpwstrSourceFile: CPointer<*>?): Int = proc(procs, 5, "Ieframe.dll", "IESaveFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hState), address(lpwstrSourceFile))

fun IESaveFile(hState: CValuesRef<*>?, lpwstrSourceFile: CValuesRef<*>?): Int = memScoped { IESaveFile(hState?.getPointer(this), lpwstrSourceFile?.getPointer(this)) }

fun IECancelSaveFile(hState: CPointer<*>?): Int = proc(procs, 6, "Ieframe.dll", "IECancelSaveFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hState))

fun IECancelSaveFile(hState: CValuesRef<*>?): Int = memScoped { IECancelSaveFile(hState?.getPointer(this)) }

fun IEShowSaveFileDialog(hwnd: CPointer<*>?, lpwstrInitialFileName: CPointer<*>?, lpwstrInitialDir: CPointer<*>?, lpwstrFilter: CPointer<*>?, lpwstrDefExt: CPointer<*>?, dwFilterIndex: UInt, dwFlags: UInt, lppwstrDestinationFilePath: CPointer<*>?, phState: CPointer<*>?): Int = proc(procs, 7, "Ieframe.dll", "IEShowSaveFileDialog").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hwnd), address(lpwstrInitialFileName), address(lpwstrInitialDir), address(lpwstrFilter), address(lpwstrDefExt), dwFilterIndex.toInt(), dwFlags.toInt(), address(lppwstrDestinationFilePath), address(phState))

fun IEShowSaveFileDialog(hwnd: CValuesRef<*>?, lpwstrInitialFileName: CValuesRef<*>?, lpwstrInitialDir: CValuesRef<*>?, lpwstrFilter: CValuesRef<*>?, lpwstrDefExt: CValuesRef<*>?, dwFilterIndex: UInt, dwFlags: UInt, lppwstrDestinationFilePath: CValuesRef<*>?, phState: CValuesRef<*>?): Int = memScoped { IEShowSaveFileDialog(hwnd?.getPointer(this), lpwstrInitialFileName?.getPointer(this), lpwstrInitialDir?.getPointer(this), lpwstrFilter?.getPointer(this), lpwstrDefExt?.getPointer(this), dwFilterIndex, dwFlags, lppwstrDestinationFilePath?.getPointer(this), phState?.getPointer(this)) }

fun IEShowOpenFileDialog(hwnd: CPointer<*>?, lpwstrFileName: CPointer<*>?, cchMaxFileName: UInt, lpwstrInitialDir: CPointer<*>?, lpwstrFilter: CPointer<*>?, lpwstrDefExt: CPointer<*>?, dwFilterIndex: UInt, dwFlags: UInt, phFile: CPointer<*>?): Int = proc(procs, 8, "Ieframe.dll", "IEShowOpenFileDialog").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hwnd), address(lpwstrFileName), cchMaxFileName.toInt(), address(lpwstrInitialDir), address(lpwstrFilter), address(lpwstrDefExt), dwFilterIndex.toInt(), dwFlags.toInt(), address(phFile))

fun IEShowOpenFileDialog(hwnd: CValuesRef<*>?, lpwstrFileName: CValuesRef<*>?, cchMaxFileName: UInt, lpwstrInitialDir: CValuesRef<*>?, lpwstrFilter: CValuesRef<*>?, lpwstrDefExt: CValuesRef<*>?, dwFilterIndex: UInt, dwFlags: UInt, phFile: CValuesRef<*>?): Int = memScoped { IEShowOpenFileDialog(hwnd?.getPointer(this), lpwstrFileName?.getPointer(this), cchMaxFileName, lpwstrInitialDir?.getPointer(this), lpwstrFilter?.getPointer(this), lpwstrDefExt?.getPointer(this), dwFilterIndex, dwFlags, phFile?.getPointer(this)) }

fun IEGetWriteableLowHKCU(pHKey: CPointer<*>?): Int = proc(procs, 9, "Ieframe.dll", "IEGetWriteableLowHKCU").toCPointer<CFunction<(Long) -> Int>>()!!(address(pHKey))

fun IEGetWriteableLowHKCU(pHKey: CValuesRef<*>?): Int = memScoped { IEGetWriteableLowHKCU(pHKey?.getPointer(this)) }

fun IEGetWriteableFolderPath(clsidFolderID: CPointer<*>?, lppwstrPath: CPointer<*>?): Int = proc(procs, 10, "Ieframe.dll", "IEGetWriteableFolderPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidFolderID), address(lppwstrPath))

fun IEGetWriteableFolderPath(clsidFolderID: CValuesRef<*>?, lppwstrPath: CValuesRef<*>?): Int = memScoped { IEGetWriteableFolderPath(clsidFolderID?.getPointer(this), lppwstrPath?.getPointer(this)) }

fun IEIsProtectedModeProcess(pbResult: CPointer<*>?): Int = proc(procs, 11, "Ieframe.dll", "IEIsProtectedModeProcess").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbResult))

fun IEIsProtectedModeProcess(pbResult: CValuesRef<*>?): Int = memScoped { IEIsProtectedModeProcess(pbResult?.getPointer(this)) }

fun IEIsProtectedModeURL(lpwstrUrl: CPointer<*>?): Int = proc(procs, 12, "Ieframe.dll", "IEIsProtectedModeURL").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpwstrUrl))

fun IEIsProtectedModeURL(lpwstrUrl: CValuesRef<*>?): Int = memScoped { IEIsProtectedModeURL(lpwstrUrl?.getPointer(this)) }

fun IELaunchURL(lpwstrUrl: CPointer<*>?, lpProcInfo: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 13, "Ieframe.dll", "IELaunchURL").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpwstrUrl), address(lpProcInfo), address(lpInfo))

fun IELaunchURL(lpwstrUrl: CValuesRef<*>?, lpProcInfo: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { IELaunchURL(lpwstrUrl?.getPointer(this), lpProcInfo?.getPointer(this), lpInfo?.getPointer(this)) }

fun IERefreshElevationPolicy(): Int = proc(procs, 14, "Ieframe.dll", "IERefreshElevationPolicy").toCPointer<CFunction<() -> Int>>()!!()

fun IEGetProtectedModeCookie(lpszURL: CPointer<*>?, lpszCookieName: CPointer<*>?, lpszCookieData: CPointer<*>?, pcchCookieData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 15, "Ieframe.dll", "IEGetProtectedModeCookie").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpszURL), address(lpszCookieName), address(lpszCookieData), address(pcchCookieData), dwFlags.toInt())

fun IEGetProtectedModeCookie(lpszURL: CValuesRef<*>?, lpszCookieName: CValuesRef<*>?, lpszCookieData: CValuesRef<*>?, pcchCookieData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { IEGetProtectedModeCookie(lpszURL?.getPointer(this), lpszCookieName?.getPointer(this), lpszCookieData?.getPointer(this), pcchCookieData?.getPointer(this), dwFlags) }

fun IESetProtectedModeCookie(lpszURL: CPointer<*>?, lpszCookieName: CPointer<*>?, lpszCookieData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 16, "Ieframe.dll", "IESetProtectedModeCookie").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpszURL), address(lpszCookieName), address(lpszCookieData), dwFlags.toInt())

fun IESetProtectedModeCookie(lpszURL: CValuesRef<*>?, lpszCookieName: CValuesRef<*>?, lpszCookieData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { IESetProtectedModeCookie(lpszURL?.getPointer(this), lpszCookieName?.getPointer(this), lpszCookieData?.getPointer(this), dwFlags) }

fun IERegisterWritableRegistryKey(guid: CValue<GUID>, lpSubkey: CPointer<*>?, fSubkeyAllowed: Int): Int = memScoped { proc(procs, 17, "Ieframe.dll", "IERegisterWritableRegistryKey").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(byValue(guid.getPointer(this), sizeOf<GUID>()), address(lpSubkey), fSubkeyAllowed) }

fun IERegisterWritableRegistryKey(guid: CValue<GUID>, lpSubkey: CValuesRef<*>?, fSubkeyAllowed: Int): Int = memScoped { IERegisterWritableRegistryKey(guid, lpSubkey?.getPointer(this), fSubkeyAllowed) }

fun IERegisterWritableRegistryValue(guid: CValue<GUID>, lpPath: CPointer<*>?, lpValueName: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbMaxData: UInt): Int = memScoped { proc(procs, 18, "Ieframe.dll", "IERegisterWritableRegistryValue").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(byValue(guid.getPointer(this), sizeOf<GUID>()), address(lpPath), address(lpValueName), dwType.toInt(), address(lpData), cbMaxData.toInt()) }

fun IERegisterWritableRegistryValue(guid: CValue<GUID>, lpPath: CValuesRef<*>?, lpValueName: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbMaxData: UInt): Int = memScoped { IERegisterWritableRegistryValue(guid, lpPath?.getPointer(this), lpValueName?.getPointer(this), dwType, lpData?.getPointer(this), cbMaxData) }

fun IEUnregisterWritableRegistry(guid: CValue<GUID>): Int = memScoped { proc(procs, 19, "Ieframe.dll", "IEUnregisterWritableRegistry").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(guid.getPointer(this), sizeOf<GUID>())) }

fun IERegCreateKeyEx(lpSubKey: CPointer<*>?, Reserved: UInt, lpClass: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?): Int = proc(procs, 20, "Ieframe.dll", "IERegCreateKeyEx").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(lpSubKey), Reserved.toInt(), address(lpClass), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition))

fun IERegCreateKeyEx(lpSubKey: CValuesRef<*>?, Reserved: UInt, lpClass: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?): Int = memScoped { IERegCreateKeyEx(lpSubKey?.getPointer(this), Reserved, lpClass?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this)) }

fun IERegSetValueEx(lpSubKey: CPointer<*>?, lpValueName: CPointer<*>?, Reserved: UInt, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): Int = proc(procs, 21, "Ieframe.dll", "IERegSetValueEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(lpSubKey), address(lpValueName), Reserved.toInt(), dwType.toInt(), address(lpData), cbData.toInt())

fun IERegSetValueEx(lpSubKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, Reserved: UInt, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): Int = memScoped { IERegSetValueEx(lpSubKey?.getPointer(this), lpValueName?.getPointer(this), Reserved, dwType, lpData?.getPointer(this), cbData) }

fun IECreateFile(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?): COpaquePointer? = proc(procs, 22, "Ieframe.dll", "IECreateFile").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile)).toCPointer<COpaque>()

fun IECreateFile(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?): COpaquePointer? = memScoped { IECreateFile(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this)) }

fun IEDeleteFile(lpFileName: CPointer<*>?): Int = proc(procs, 23, "Ieframe.dll", "IEDeleteFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun IEDeleteFile(lpFileName: CValuesRef<*>?): Int = memScoped { IEDeleteFile(lpFileName?.getPointer(this)) }

fun IERemoveDirectory(lpPathName: CPointer<*>?): Int = proc(procs, 24, "Ieframe.dll", "IERemoveDirectory").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun IERemoveDirectory(lpPathName: CValuesRef<*>?): Int = memScoped { IERemoveDirectory(lpPathName?.getPointer(this)) }

fun IEMoveFileEx(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 25, "Ieframe.dll", "IEMoveFileEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), dwFlags.toInt())

fun IEMoveFileEx(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { IEMoveFileEx(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), dwFlags) }

fun IECreateDirectory(lpPathName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 26, "Ieframe.dll", "IECreateDirectory").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(lpSecurityAttributes))

fun IECreateDirectory(lpPathName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { IECreateDirectory(lpPathName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun IEGetFileAttributesEx(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?): Int = proc(procs, 27, "Ieframe.dll", "IEGetFileAttributesEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation))

fun IEGetFileAttributesEx(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?): Int = memScoped { IEGetFileAttributesEx(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this)) }

fun IEFindFirstFile(lpFileName: CPointer<*>?, lpFindFileData: CPointer<*>?): COpaquePointer? = proc(procs, 28, "Ieframe.dll", "IEFindFirstFile").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpFileName), address(lpFindFileData)).toCPointer<COpaque>()

fun IEFindFirstFile(lpFileName: CValuesRef<*>?, lpFindFileData: CValuesRef<*>?): COpaquePointer? = memScoped { IEFindFirstFile(lpFileName?.getPointer(this), lpFindFileData?.getPointer(this)) }

fun RatingEnable(hwndParent: CPointer<*>?, pszUsername: CPointer<*>?, fEnable: Int): Int = proc(procs, 29, "MSRATING.dll", "RatingEnable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwndParent), address(pszUsername), fEnable)

fun RatingEnable(hwndParent: CValuesRef<*>?, pszUsername: CValuesRef<*>?, fEnable: Int): Int = memScoped { RatingEnable(hwndParent?.getPointer(this), pszUsername?.getPointer(this), fEnable) }

fun RatingEnableW(hwndParent: CPointer<*>?, pszUsername: CPointer<*>?, fEnable: Int): Int = proc(procs, 30, "MSRATING.dll", "RatingEnableW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwndParent), address(pszUsername), fEnable)

fun RatingEnableW(hwndParent: CValuesRef<*>?, pszUsername: CValuesRef<*>?, fEnable: Int): Int = memScoped { RatingEnableW(hwndParent?.getPointer(this), pszUsername?.getPointer(this), fEnable) }

fun RatingCheckUserAccess(pszUsername: CPointer<*>?, pszURL: CPointer<*>?, pszRatingInfo: CPointer<*>?, pData: CPointer<*>?, cbData: UInt, ppRatingDetails: CPointer<*>?): Int = proc(procs, 31, "MSRATING.dll", "RatingCheckUserAccess").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszUsername), address(pszURL), address(pszRatingInfo), address(pData), cbData.toInt(), address(ppRatingDetails))

fun RatingCheckUserAccess(pszUsername: CValuesRef<*>?, pszURL: CValuesRef<*>?, pszRatingInfo: CValuesRef<*>?, pData: CValuesRef<*>?, cbData: UInt, ppRatingDetails: CValuesRef<*>?): Int = memScoped { RatingCheckUserAccess(pszUsername?.getPointer(this), pszURL?.getPointer(this), pszRatingInfo?.getPointer(this), pData?.getPointer(this), cbData, ppRatingDetails?.getPointer(this)) }

fun RatingCheckUserAccessW(pszUsername: CPointer<*>?, pszURL: CPointer<*>?, pszRatingInfo: CPointer<*>?, pData: CPointer<*>?, cbData: UInt, ppRatingDetails: CPointer<*>?): Int = proc(procs, 32, "MSRATING.dll", "RatingCheckUserAccessW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszUsername), address(pszURL), address(pszRatingInfo), address(pData), cbData.toInt(), address(ppRatingDetails))

fun RatingCheckUserAccessW(pszUsername: CValuesRef<*>?, pszURL: CValuesRef<*>?, pszRatingInfo: CValuesRef<*>?, pData: CValuesRef<*>?, cbData: UInt, ppRatingDetails: CValuesRef<*>?): Int = memScoped { RatingCheckUserAccessW(pszUsername?.getPointer(this), pszURL?.getPointer(this), pszRatingInfo?.getPointer(this), pData?.getPointer(this), cbData, ppRatingDetails?.getPointer(this)) }

fun RatingAccessDeniedDialog(hDlg: CPointer<*>?, pszUsername: CPointer<*>?, pszContentDescription: CPointer<*>?, pRatingDetails: CPointer<*>?): Int = proc(procs, 33, "MSRATING.dll", "RatingAccessDeniedDialog").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername), address(pszContentDescription), address(pRatingDetails))

fun RatingAccessDeniedDialog(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pszContentDescription: CValuesRef<*>?, pRatingDetails: CValuesRef<*>?): Int = memScoped { RatingAccessDeniedDialog(hDlg?.getPointer(this), pszUsername?.getPointer(this), pszContentDescription?.getPointer(this), pRatingDetails?.getPointer(this)) }

fun RatingAccessDeniedDialogW(hDlg: CPointer<*>?, pszUsername: CPointer<*>?, pszContentDescription: CPointer<*>?, pRatingDetails: CPointer<*>?): Int = proc(procs, 34, "MSRATING.dll", "RatingAccessDeniedDialogW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername), address(pszContentDescription), address(pRatingDetails))

fun RatingAccessDeniedDialogW(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pszContentDescription: CValuesRef<*>?, pRatingDetails: CValuesRef<*>?): Int = memScoped { RatingAccessDeniedDialogW(hDlg?.getPointer(this), pszUsername?.getPointer(this), pszContentDescription?.getPointer(this), pRatingDetails?.getPointer(this)) }

fun RatingAccessDeniedDialog2(hDlg: CPointer<*>?, pszUsername: CPointer<*>?, pRatingDetails: CPointer<*>?): Int = proc(procs, 35, "MSRATING.dll", "RatingAccessDeniedDialog2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername), address(pRatingDetails))

fun RatingAccessDeniedDialog2(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pRatingDetails: CValuesRef<*>?): Int = memScoped { RatingAccessDeniedDialog2(hDlg?.getPointer(this), pszUsername?.getPointer(this), pRatingDetails?.getPointer(this)) }

fun RatingAccessDeniedDialog2W(hDlg: CPointer<*>?, pszUsername: CPointer<*>?, pRatingDetails: CPointer<*>?): Int = proc(procs, 36, "MSRATING.dll", "RatingAccessDeniedDialog2W").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername), address(pRatingDetails))

fun RatingAccessDeniedDialog2W(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?, pRatingDetails: CValuesRef<*>?): Int = memScoped { RatingAccessDeniedDialog2W(hDlg?.getPointer(this), pszUsername?.getPointer(this), pRatingDetails?.getPointer(this)) }

fun RatingFreeDetails(pRatingDetails: CPointer<*>?): Int = proc(procs, 37, "MSRATING.dll", "RatingFreeDetails").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRatingDetails))

fun RatingFreeDetails(pRatingDetails: CValuesRef<*>?): Int = memScoped { RatingFreeDetails(pRatingDetails?.getPointer(this)) }

fun RatingObtainCancel(hRatingObtainQuery: CPointer<*>?): Int = proc(procs, 38, "MSRATING.dll", "RatingObtainCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRatingObtainQuery))

fun RatingObtainCancel(hRatingObtainQuery: CValuesRef<*>?): Int = memScoped { RatingObtainCancel(hRatingObtainQuery?.getPointer(this)) }

fun RatingObtainQuery(pszTargetUrl: CPointer<*>?, dwUserData: UInt, fCallback: Long, phRatingObtainQuery: CPointer<*>?): Int = proc(procs, 39, "MSRATING.dll", "RatingObtainQuery").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pszTargetUrl), dwUserData.toInt(), fCallback, address(phRatingObtainQuery))

fun RatingObtainQuery(pszTargetUrl: CValuesRef<*>?, dwUserData: UInt, fCallback: Long, phRatingObtainQuery: CValuesRef<*>?): Int = memScoped { RatingObtainQuery(pszTargetUrl?.getPointer(this), dwUserData, fCallback, phRatingObtainQuery?.getPointer(this)) }

fun RatingObtainQueryW(pszTargetUrl: CPointer<*>?, dwUserData: UInt, fCallback: Long, phRatingObtainQuery: CPointer<*>?): Int = proc(procs, 40, "MSRATING.dll", "RatingObtainQueryW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pszTargetUrl), dwUserData.toInt(), fCallback, address(phRatingObtainQuery))

fun RatingObtainQueryW(pszTargetUrl: CValuesRef<*>?, dwUserData: UInt, fCallback: Long, phRatingObtainQuery: CValuesRef<*>?): Int = memScoped { RatingObtainQueryW(pszTargetUrl?.getPointer(this), dwUserData, fCallback, phRatingObtainQuery?.getPointer(this)) }

fun RatingSetupUI(hDlg: CPointer<*>?, pszUsername: CPointer<*>?): Int = proc(procs, 41, "MSRATING.dll", "RatingSetupUI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername))

fun RatingSetupUI(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?): Int = memScoped { RatingSetupUI(hDlg?.getPointer(this), pszUsername?.getPointer(this)) }

fun RatingSetupUIW(hDlg: CPointer<*>?, pszUsername: CPointer<*>?): Int = proc(procs, 42, "MSRATING.dll", "RatingSetupUIW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), address(pszUsername))

fun RatingSetupUIW(hDlg: CValuesRef<*>?, pszUsername: CValuesRef<*>?): Int = memScoped { RatingSetupUIW(hDlg?.getPointer(this), pszUsername?.getPointer(this)) }

fun RatingAddToApprovedSites(hDlg: CPointer<*>?, cbPasswordBlob: UInt, pbPasswordBlob: CPointer<*>?, lpszUrl: CPointer<*>?, fAlwaysNever: Int, fSitePage: Int, fApprovedSitesEnforced: Int): Int = proc(procs, 43, "MSRATING.dll", "RatingAddToApprovedSites").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Int) -> Int>>()!!(address(hDlg), cbPasswordBlob.toInt(), address(pbPasswordBlob), address(lpszUrl), fAlwaysNever, fSitePage, fApprovedSitesEnforced)

fun RatingAddToApprovedSites(hDlg: CValuesRef<*>?, cbPasswordBlob: UInt, pbPasswordBlob: CValuesRef<*>?, lpszUrl: CValuesRef<*>?, fAlwaysNever: Int, fSitePage: Int, fApprovedSitesEnforced: Int): Int = memScoped { RatingAddToApprovedSites(hDlg?.getPointer(this), cbPasswordBlob, pbPasswordBlob?.getPointer(this), lpszUrl?.getPointer(this), fAlwaysNever, fSitePage, fApprovedSitesEnforced) }

fun RatingClickedOnPRFInternal(hWndOwner: CPointer<*>?, param1: CPointer<*>?, lpszFileName: CPointer<*>?, nShow: Int): Int = proc(procs, 44, "MSRATING.dll", "RatingClickedOnPRFInternal").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWndOwner), address(param1), address(lpszFileName), nShow)

fun RatingClickedOnPRFInternal(hWndOwner: CValuesRef<*>?, param1: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, nShow: Int): Int = memScoped { RatingClickedOnPRFInternal(hWndOwner?.getPointer(this), param1?.getPointer(this), lpszFileName?.getPointer(this), nShow) }

fun RatingClickedOnRATInternal(hWndOwner: CPointer<*>?, param1: CPointer<*>?, lpszFileName: CPointer<*>?, nShow: Int): Int = proc(procs, 45, "MSRATING.dll", "RatingClickedOnRATInternal").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWndOwner), address(param1), address(lpszFileName), nShow)

fun RatingClickedOnRATInternal(hWndOwner: CValuesRef<*>?, param1: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, nShow: Int): Int = memScoped { RatingClickedOnRATInternal(hWndOwner?.getPointer(this), param1?.getPointer(this), lpszFileName?.getPointer(this), nShow) }

fun RatingEnabledQuery(): Int = proc(procs, 46, "MSRATING.dll", "RatingEnabledQuery").toCPointer<CFunction<() -> Int>>()!!()

fun RatingInit(): Int = proc(procs, 47, "MSRATING.dll", "RatingInit").toCPointer<CFunction<() -> Int>>()!!()

fun CreateMIMEMap(ppMap: CPointer<*>?): Int = proc(procs, 48, "ImgUtil.dll", "CreateMIMEMap").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppMap))

fun CreateMIMEMap(ppMap: CValuesRef<*>?): Int = memScoped { CreateMIMEMap(ppMap?.getPointer(this)) }

fun DecodeImage(pStream: CPointer<*>?, pMap: CPointer<*>?, pEventSink: CPointer<*>?): Int = proc(procs, 49, "ImgUtil.dll", "DecodeImage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStream), address(pMap), address(pEventSink))

fun DecodeImage(pStream: CValuesRef<*>?, pMap: CValuesRef<*>?, pEventSink: CValuesRef<*>?): Int = memScoped { DecodeImage(pStream?.getPointer(this), pMap?.getPointer(this), pEventSink?.getPointer(this)) }

fun SniffStream(pInStream: CPointer<*>?, pnFormat: CPointer<*>?, ppOutStream: CPointer<*>?): Int = proc(procs, 50, "ImgUtil.dll", "SniffStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pInStream), address(pnFormat), address(ppOutStream))

fun SniffStream(pInStream: CValuesRef<*>?, pnFormat: CValuesRef<*>?, ppOutStream: CValuesRef<*>?): Int = memScoped { SniffStream(pInStream?.getPointer(this), pnFormat?.getPointer(this), ppOutStream?.getPointer(this)) }

fun GetMaxMIMEIDBytes(pnMaxBytes: CPointer<*>?): Int = proc(procs, 51, "ImgUtil.dll", "GetMaxMIMEIDBytes").toCPointer<CFunction<(Long) -> Int>>()!!(address(pnMaxBytes))

fun GetMaxMIMEIDBytes(pnMaxBytes: CValuesRef<*>?): Int = memScoped { GetMaxMIMEIDBytes(pnMaxBytes?.getPointer(this)) }

fun IdentifyMIMEType(pbBytes: CPointer<*>?, nBytes: UInt, pnFormat: CPointer<*>?): Int = proc(procs, 52, "ImgUtil.dll", "IdentifyMIMEType").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pbBytes), nBytes.toInt(), address(pnFormat))

fun IdentifyMIMEType(pbBytes: CValuesRef<*>?, nBytes: UInt, pnFormat: CValuesRef<*>?): Int = memScoped { IdentifyMIMEType(pbBytes?.getPointer(this), nBytes, pnFormat?.getPointer(this)) }

fun ComputeInvCMAP(pRGBColors: CPointer<*>?, nColors: UInt, pInvTable: CPointer<*>?, cbTable: UInt): Int = proc(procs, 53, "ImgUtil.dll", "ComputeInvCMAP").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pRGBColors), nColors.toInt(), address(pInvTable), cbTable.toInt())

fun ComputeInvCMAP(pRGBColors: CValuesRef<*>?, nColors: UInt, pInvTable: CValuesRef<*>?, cbTable: UInt): Int = memScoped { ComputeInvCMAP(pRGBColors?.getPointer(this), nColors, pInvTable?.getPointer(this), cbTable) }

fun DitherTo8(pDestBits: CPointer<*>?, nDestPitch: Int, pSrcBits: CPointer<*>?, nSrcPitch: Int, bfidSrc: CPointer<*>?, prgbDestColors: CPointer<*>?, prgbSrcColors: CPointer<*>?, pbDestInvMap: CPointer<*>?, x: Int, y: Int, cx: Int, cy: Int, lDestTrans: Int, lSrcTrans: Int): Int = proc(procs, 54, "ImgUtil.dll", "DitherTo8").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(pDestBits), nDestPitch, address(pSrcBits), nSrcPitch, address(bfidSrc), address(prgbDestColors), address(prgbSrcColors), address(pbDestInvMap), x, y, cx, cy, lDestTrans, lSrcTrans)

fun DitherTo8(pDestBits: CValuesRef<*>?, nDestPitch: Int, pSrcBits: CValuesRef<*>?, nSrcPitch: Int, bfidSrc: CValuesRef<*>?, prgbDestColors: CValuesRef<*>?, prgbSrcColors: CValuesRef<*>?, pbDestInvMap: CValuesRef<*>?, x: Int, y: Int, cx: Int, cy: Int, lDestTrans: Int, lSrcTrans: Int): Int = memScoped { DitherTo8(pDestBits?.getPointer(this), nDestPitch, pSrcBits?.getPointer(this), nSrcPitch, bfidSrc?.getPointer(this), prgbDestColors?.getPointer(this), prgbSrcColors?.getPointer(this), pbDestInvMap?.getPointer(this), x, y, cx, cy, lDestTrans, lSrcTrans) }

fun CreateDDrawSurfaceOnDIB(hbmDib: CPointer<*>?, ppSurface: CPointer<*>?): Int = proc(procs, 55, "ImgUtil.dll", "CreateDDrawSurfaceOnDIB").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hbmDib), address(ppSurface))

fun CreateDDrawSurfaceOnDIB(hbmDib: CValuesRef<*>?, ppSurface: CValuesRef<*>?): Int = memScoped { CreateDDrawSurfaceOnDIB(hbmDib?.getPointer(this), ppSurface?.getPointer(this)) }

fun DecodeImageEx(pStream: CPointer<*>?, pMap: CPointer<*>?, pEventSink: CPointer<*>?, pszMIMETypeParam: CPointer<*>?): Int = proc(procs, 56, "ImgUtil.dll", "DecodeImageEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pStream), address(pMap), address(pEventSink), address(pszMIMETypeParam))

fun DecodeImageEx(pStream: CValuesRef<*>?, pMap: CValuesRef<*>?, pEventSink: CValuesRef<*>?, pszMIMETypeParam: CValuesRef<*>?): Int = memScoped { DecodeImageEx(pStream?.getPointer(this), pMap?.getPointer(this), pEventSink?.getPointer(this), pszMIMETypeParam?.getPointer(this)) }

val CDeviceRect: CValue<GUID> get() = guidOf(0x3050f6d4u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CDownloadBehavior: CValue<GUID> get() = guidOf(0x3050f5beu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CHeaderFooter: CValue<GUID> get() = guidOf(0x3050f6cdu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CLayoutRect: CValue<GUID> get() = guidOf(0x3050f664u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CPersistDataPeer: CValue<GUID> get() = guidOf(0x3050f487u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CPersistHistory: CValue<GUID> get() = guidOf(0x3050f4c8u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CPersistShortcut: CValue<GUID> get() = guidOf(0x3050f4c6u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CPersistSnapshot: CValue<GUID> get() = guidOf(0x3050f4c9u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CPersistUserData: CValue<GUID> get() = guidOf(0x3050f48eu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

val CoDitherToRGB8: CValue<GUID> get() = guidOf(0xa860ce50u, 0x3910u, 0x11d0u, 0x86fc00a0c913f750uL)

val CoMapMIMEToCLSID: CValue<GUID> get() = guidOf(0x30c3b080u, 0x30fbu, 0x11d0u, 0xb72400aa006c1a01uL)

val CoSniffStream: CValue<GUID> get() = guidOf(0x6a01fda0u, 0x30dfu, 0x11d0u, 0xb72400aa006c1a01uL)

typealias ExtensionValidationContexts = Int

const val ExtensionValidationContextNone: Int = 0

const val ExtensionValidationContextDynamic: Int = 1

const val ExtensionValidationContextParsed: Int = 2

typealias ExtensionValidationResults = Int

const val ExtensionValidationResultNone: Int = 0

const val ExtensionValidationResultDoNotInstantiate: Int = 1

const val ExtensionValidationResultArrestPageLoad: Int = 2

typealias FINDFRAME_FLAGS = Int

const val FINDFRAME_NONE: Int = 0

const val FINDFRAME_JUSTTESTEXISTENCE: Int = 1

const val FINDFRAME_INTERNAL: Int = -2147483648

typealias FRAMEOPTIONS_FLAGS = Int

const val FRAMEOPTIONS_SCROLL_YES: Int = 1

const val FRAMEOPTIONS_SCROLL_NO: Int = 2

const val FRAMEOPTIONS_SCROLL_AUTO: Int = 4

const val FRAMEOPTIONS_NORESIZE: Int = 8

const val FRAMEOPTIONS_NO3DBORDER: Int = 16

const val FRAMEOPTIONS_DESKTOP: Int = 32

const val FRAMEOPTIONS_BROWSERBAND: Int = 64

val HomePage: CValue<GUID> get() = guidOf(0x766bf2aeu, 0xd650u, 0x11d1u, 0x981100c04fc31d2euL)

val HomePageSetting: CValue<GUID> get() = guidOf(0x374cede0u, 0x873au, 0x4c4fu, 0xbc86bcc8cf5116a3uL)

private fun abiIActiveXUIHandlerSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveXUIHandlerSite_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IActiveXUIHandlerSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateScrollableContextMenu(scrollableContextMenu: CPointer<*>?): Int = checkHresult(abiIActiveXUIHandlerSite_3(ptr, scrollableContextMenu))
    fun CreateScrollableContextMenu(scrollableContextMenu: CValuesRef<*>?): Int = memScoped { CreateScrollableContextMenu(scrollableContextMenu?.getPointer(this)) }
    fun PickFileAndGetResult(filePicker: CPointer<*>?, allowMultipleSelections: Int, result: CPointer<*>?): Int = checkHresult(abiIActiveXUIHandlerSite_4(ptr, filePicker, allowMultipleSelections, result))
    fun PickFileAndGetResult(filePicker: CValuesRef<*>?, allowMultipleSelections: Int, result: CValuesRef<*>?): Int = memScoped { PickFileAndGetResult(filePicker?.getPointer(this), allowMultipleSelections, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510853u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IActiveXUIHandlerSiteImpl {
    fun CreateScrollableContextMenu(scrollableContextMenu: COpaquePointer?): Int
    fun PickFileAndGetResult(filePicker: COpaquePointer?, allowMultipleSelections: Int, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510853u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510853u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveXUIHandlerSiteImpl).CreateScrollableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IActiveXUIHandlerSiteImpl).PickFileAndGetResult(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIActiveXUIHandlerSite2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveXUIHandlerSite2_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IActiveXUIHandlerSite2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddSuspensionExemption(pullCookie: CPointer<*>?): Int = checkHresult(abiIActiveXUIHandlerSite2_3(ptr, pullCookie))
    fun AddSuspensionExemption(pullCookie: CValuesRef<*>?): Int = memScoped { AddSuspensionExemption(pullCookie?.getPointer(this)) }
    fun RemoveSuspensionExemption(ullCookie: ULong): Int = checkHresult(abiIActiveXUIHandlerSite2_4(ptr, ullCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e3707b2u, 0xd087u, 0x4542u, 0xac1fa0d2fcd080fduL)
    }
}

interface IActiveXUIHandlerSite2Impl {
    fun AddSuspensionExemption(pullCookie: COpaquePointer?): Int
    fun RemoveSuspensionExemption(ullCookie: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e3707b2u, 0xd087u, 0x4542u, 0xac1fa0d2fcd080fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e3707b2u, 0xd087u, 0x4542u, 0xac1fa0d2fcd080fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveXUIHandlerSite2Impl).AddSuspensionExemption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IActiveXUIHandlerSite2Impl).RemoveSuspensionExemption(a0) } },
            ))
        }
    }
}

private fun abiIActiveXUIHandlerSite3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

open class IActiveXUIHandlerSite3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MessageBoxW(hwnd: CPointer<*>?, text: CPointer<*>?, caption: CPointer<*>?, type: UInt, result: CPointer<*>?): Int = checkHresult(abiIActiveXUIHandlerSite3_3(ptr, hwnd, text, caption, type, result))
    fun MessageBoxW(hwnd: CValuesRef<*>?, text: CValuesRef<*>?, caption: CValuesRef<*>?, type: UInt, result: CValuesRef<*>?): Int = memScoped { MessageBoxW(hwnd?.getPointer(this), text?.getPointer(this), caption?.getPointer(this), type, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7904009au, 0x1238u, 0x47f4u, 0x901c871375c34608uL)
    }
}

interface IActiveXUIHandlerSite3Impl {
    fun MessageBoxW(hwnd: COpaquePointer?, text: COpaquePointer?, caption: COpaquePointer?, type: UInt, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7904009au, 0x1238u, 0x47f4u, 0x901c871375c34608uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7904009au, 0x1238u, 0x47f4u, 0x901c871375c34608uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IActiveXUIHandlerSite3Impl).MessageBoxW(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIAnchorClick_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAnchorClick(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ProcOnClick(): Int = checkHresult(abiIAnchorClick_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d5413bu, 0x33b9u, 0x11d2u, 0x95a700c04f8ecb02uL)
    }
}

interface IAnchorClickImpl : windows.win32.system.com.IDispatchImpl {
    fun ProcOnClick(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d5413bu, 0x33b9u, 0x11d2u, 0x95a700c04f8ecb02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13d5413bu, 0x33b9u, 0x11d2u, 0x95a700c04f8ecb02uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnchorClickImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAnchorClickImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAnchorClickImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAnchorClickImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAnchorClickImpl).ProcOnClick() } },
            ))
        }
    }
}

private fun abiIAudioSessionSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioSessionSite_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioSessionSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAudioSessionGuid(audioSessionGuid: CPointer<*>?): Int = checkHresult(abiIAudioSessionSite_3(ptr, audioSessionGuid))
    fun GetAudioSessionGuid(audioSessionGuid: CValuesRef<*>?): Int = memScoped { GetAudioSessionGuid(audioSessionGuid?.getPointer(this)) }
    fun OnAudioStreamCreated(endpointID: CPointer<*>?): Int = checkHresult(abiIAudioSessionSite_4(ptr, endpointID))
    fun OnAudioStreamCreated(endpointID: CValuesRef<*>?): Int = memScoped { OnAudioStreamCreated(endpointID?.getPointer(this)) }
    fun OnAudioStreamDestroyed(endpointID: CPointer<*>?): Int = checkHresult(abiIAudioSessionSite_5(ptr, endpointID))
    fun OnAudioStreamDestroyed(endpointID: CValuesRef<*>?): Int = memScoped { OnAudioStreamDestroyed(endpointID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d8b684u, 0xd02du, 0x4517u, 0xb6b719e3dfe29c45uL)
    }
}

interface IAudioSessionSiteImpl {
    fun GetAudioSessionGuid(audioSessionGuid: COpaquePointer?): Int
    fun OnAudioStreamCreated(endpointID: COpaquePointer?): Int
    fun OnAudioStreamDestroyed(endpointID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d8b684u, 0xd02du, 0x4517u, 0xb6b719e3dfe29c45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d8b684u, 0xd02du, 0x4517u, 0xb6b719e3dfe29c45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionSiteImpl).GetAudioSessionGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionSiteImpl).OnAudioStreamCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioSessionSiteImpl).OnAudioStreamDestroyed(a0) } },
            ))
        }
    }
}

private fun abiICaretPositionProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICaretPositionProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCaretPosition(pptCaret: CPointer<*>?, pflHeight: CPointer<*>?): Int = checkHresult(abiICaretPositionProvider_3(ptr, pptCaret, pflHeight))
    fun GetCaretPosition(pptCaret: CValuesRef<*>?, pflHeight: CValuesRef<*>?): Int = memScoped { GetCaretPosition(pptCaret?.getPointer(this), pflHeight?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58da43a2u, 0x108eu, 0x4d5bu, 0x9f75e5f74f93fff5uL)
    }
}

interface ICaretPositionProviderImpl {
    fun GetCaretPosition(pptCaret: COpaquePointer?, pflHeight: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58da43a2u, 0x108eu, 0x4d5bu, 0x9f75e5f74f93fff5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58da43a2u, 0x108eu, 0x4d5bu, 0x9f75e5f74f93fff5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICaretPositionProviderImpl).GetCaretPosition(a0, a1) } },
            ))
        }
    }
}

open class IDeviceRect(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6d5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IDeviceRectImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6d5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f6d5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceRectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDeviceRectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDeviceRectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDeviceRectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDithererImpl_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDithererImpl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDithererImpl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDestColorTable(nColors: UInt, prgbColors: CPointer<*>?): Int = checkHresult(abiIDithererImpl_3(ptr, nColors, prgbColors))
    fun SetDestColorTable(nColors: UInt, prgbColors: CValuesRef<*>?): Int = memScoped { SetDestColorTable(nColors, prgbColors?.getPointer(this)) }
    fun SetEventSink(pEventSink: CPointer<*>?): Int = checkHresult(abiIDithererImpl_4(ptr, pEventSink))
    fun SetEventSink(pEventSink: CValuesRef<*>?): Int = memScoped { SetEventSink(pEventSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c48e840u, 0x3910u, 0x11d0u, 0x86fc00a0c913f750uL)
    }
}

interface IDithererImplImpl {
    fun SetDestColorTable(nColors: UInt, prgbColors: COpaquePointer?): Int
    fun SetEventSink(pEventSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c48e840u, 0x3910u, 0x11d0u, 0x86fc00a0c913f750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c48e840u, 0x3910u, 0x11d0u, 0x86fc00a0c913f750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDithererImplImpl).SetDestColorTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDithererImplImpl).SetEventSink(a0) } },
            ))
        }
    }
}

private fun abiIDocObjectService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6), a7, address(a8))

private fun abiIDocObjectService_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDocObjectService_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDocObjectService_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDocObjectService_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDocObjectService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocObjectService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocObjectService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocObjectService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDocObjectService_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDocObjectService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FireBeforeNavigate2(pDispatch: CPointer<*>?, lpszUrl: CPointer<*>?, dwFlags: UInt, lpszFrameName: CPointer<*>?, pPostData: CPointer<*>?, cbPostData: UInt, lpszHeaders: CPointer<*>?, fPlayNavSound: Int, pfCancel: CPointer<*>?): Int = checkHresult(abiIDocObjectService_3(ptr, pDispatch, lpszUrl, dwFlags, lpszFrameName, pPostData, cbPostData, lpszHeaders, fPlayNavSound, pfCancel))
    fun FireBeforeNavigate2(pDispatch: CValuesRef<*>?, lpszUrl: CValuesRef<*>?, dwFlags: UInt, lpszFrameName: CValuesRef<*>?, pPostData: CValuesRef<*>?, cbPostData: UInt, lpszHeaders: CValuesRef<*>?, fPlayNavSound: Int, pfCancel: CValuesRef<*>?): Int = memScoped { FireBeforeNavigate2(pDispatch?.getPointer(this), lpszUrl?.getPointer(this), dwFlags, lpszFrameName?.getPointer(this), pPostData?.getPointer(this), cbPostData, lpszHeaders?.getPointer(this), fPlayNavSound, pfCancel?.getPointer(this)) }
    fun FireNavigateComplete2(pHTMLWindow2: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDocObjectService_4(ptr, pHTMLWindow2, dwFlags))
    fun FireNavigateComplete2(pHTMLWindow2: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FireNavigateComplete2(pHTMLWindow2?.getPointer(this), dwFlags) }
    fun FireDownloadBegin(): Int = checkHresult(abiIDocObjectService_5(ptr))
    fun FireDownloadComplete(): Int = checkHresult(abiIDocObjectService_6(ptr))
    fun FireDocumentComplete(pHTMLWindow: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDocObjectService_7(ptr, pHTMLWindow, dwFlags))
    fun FireDocumentComplete(pHTMLWindow: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { FireDocumentComplete(pHTMLWindow?.getPointer(this), dwFlags) }
    fun UpdateDesktopComponent(pHTMLWindow: CPointer<*>?): Int = checkHresult(abiIDocObjectService_8(ptr, pHTMLWindow))
    fun UpdateDesktopComponent(pHTMLWindow: CValuesRef<*>?): Int = memScoped { UpdateDesktopComponent(pHTMLWindow?.getPointer(this)) }
    fun GetPendingUrl(pbstrPendingUrl: CPointer<*>?): Int = checkHresult(abiIDocObjectService_9(ptr, pbstrPendingUrl))
    fun GetPendingUrl(pbstrPendingUrl: CValuesRef<*>?): Int = memScoped { GetPendingUrl(pbstrPendingUrl?.getPointer(this)) }
    fun ActiveElementChanged(pHTMLElement: CPointer<*>?): Int = checkHresult(abiIDocObjectService_10(ptr, pHTMLElement))
    fun ActiveElementChanged(pHTMLElement: CValuesRef<*>?): Int = memScoped { ActiveElementChanged(pHTMLElement?.getPointer(this)) }
    fun GetUrlSearchComponent(pbstrSearch: CPointer<*>?): Int = checkHresult(abiIDocObjectService_11(ptr, pbstrSearch))
    fun GetUrlSearchComponent(pbstrSearch: CValuesRef<*>?): Int = memScoped { GetUrlSearchComponent(pbstrSearch?.getPointer(this)) }
    fun IsErrorUrl(lpszUrl: CPointer<*>?, pfIsError: CPointer<*>?): Int = checkHresult(abiIDocObjectService_12(ptr, lpszUrl, pfIsError))
    fun IsErrorUrl(lpszUrl: CValuesRef<*>?, pfIsError: CValuesRef<*>?): Int = memScoped { IsErrorUrl(lpszUrl?.getPointer(this), pfIsError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f801u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IDocObjectServiceImpl {
    fun FireBeforeNavigate2(pDispatch: COpaquePointer?, lpszUrl: COpaquePointer?, dwFlags: UInt, lpszFrameName: COpaquePointer?, pPostData: COpaquePointer?, cbPostData: UInt, lpszHeaders: COpaquePointer?, fPlayNavSound: Int, pfCancel: COpaquePointer?): Int
    fun FireNavigateComplete2(pHTMLWindow2: COpaquePointer?, dwFlags: UInt): Int
    fun FireDownloadBegin(): Int
    fun FireDownloadComplete(): Int
    fun FireDocumentComplete(pHTMLWindow: COpaquePointer?, dwFlags: UInt): Int
    fun UpdateDesktopComponent(pHTMLWindow: COpaquePointer?): Int
    fun GetPendingUrl(pbstrPendingUrl: COpaquePointer?): Int
    fun ActiveElementChanged(pHTMLElement: COpaquePointer?): Int
    fun GetUrlSearchComponent(pbstrSearch: COpaquePointer?): Int
    fun IsErrorUrl(lpszUrl: COpaquePointer?, pfIsError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f801u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f801u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).FireBeforeNavigate2(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDocObjectServiceImpl).FireNavigateComplete2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).FireDownloadBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).FireDownloadComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDocObjectServiceImpl).FireDocumentComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).UpdateDesktopComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).GetPendingUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).ActiveElementChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).GetUrlSearchComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDocObjectServiceImpl).IsErrorUrl(a0, a1) } },
            ))
        }
    }
}

private fun abiIDownloadBehavior_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDownloadBehavior(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun startDownload(bstrUrl: CPointer<*>?, pdispCallback: CPointer<*>?): Int = checkHresult(abiIDownloadBehavior_7(ptr, bstrUrl, pdispCallback))
    fun startDownload(bstrUrl: CValuesRef<*>?, pdispCallback: CValuesRef<*>?): Int = memScoped { startDownload(bstrUrl?.getPointer(this), pdispCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f5bdu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IDownloadBehaviorImpl : windows.win32.system.com.IDispatchImpl {
    fun startDownload(bstrUrl: COpaquePointer?, pdispCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f5bdu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f5bdu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadBehaviorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadBehaviorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadBehaviorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadBehaviorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDownloadBehaviorImpl).startDownload(a0, a1) } },
            ))
        }
    }
}

private fun abiIDownloadManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4), address(a5), address(a6), a7.toInt())

open class IDownloadManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Download(pmk: CPointer<*>?, pbc: CPointer<*>?, dwBindVerb: UInt, grfBINDF: Int, pBindInfo: CPointer<*>?, pszHeaders: CPointer<*>?, pszRedir: CPointer<*>?, uiCP: UInt): Int = checkHresult(abiIDownloadManager_3(ptr, pmk, pbc, dwBindVerb, grfBINDF, pBindInfo, pszHeaders, pszRedir, uiCP))
    fun Download(pmk: CValuesRef<*>?, pbc: CValuesRef<*>?, dwBindVerb: UInt, grfBINDF: Int, pBindInfo: CValuesRef<*>?, pszHeaders: CValuesRef<*>?, pszRedir: CValuesRef<*>?, uiCP: UInt): Int = memScoped { Download(pmk?.getPointer(this), pbc?.getPointer(this), dwBindVerb, grfBINDF, pBindInfo?.getPointer(this), pszHeaders?.getPointer(this), pszRedir?.getPointer(this), uiCP) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x988934a4u, 0x64bu, 0x11d3u, 0xbb8000104b35e7f9uL)
    }
}

interface IDownloadManagerImpl {
    fun Download(pmk: COpaquePointer?, pbc: COpaquePointer?, dwBindVerb: UInt, grfBINDF: Int, pBindInfo: COpaquePointer?, pszHeaders: COpaquePointer?, pszRedir: COpaquePointer?, uiCP: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x988934a4u, 0x64bu, 0x11d3u, 0xbb8000104b35e7f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x988934a4u, 0x64bu, 0x11d3u, 0xbb8000104b35e7f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt -> implemented(self) { (it as IDownloadManagerImpl).Download(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

typealias IELAUNCHOPTION_FLAGS = Int

const val IELAUNCHOPTION_SCRIPTDEBUG: Int = 1

const val IELAUNCHOPTION_FORCE_COMPAT: Int = 2

const val IELAUNCHOPTION_FORCE_EDGE: Int = 4

const val IELAUNCHOPTION_LOCK_ENGINE: Int = 8

class IELAUNCHURLINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCreationFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLaunchOptionFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

val IEWebDriverManager: CValue<GUID> get() = guidOf(0x90314af2u, 0x5250u, 0x47b3u, 0x89d86295fc23bc22uL)

private fun abiIEnumManagerFrames_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumManagerFrames_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumManagerFrames_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumManagerFrames_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumManagerFrames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumManagerFrames(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppWindows: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumManagerFrames_3(ptr, celt, ppWindows, pceltFetched))
    fun Next(celt: UInt, ppWindows: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppWindows?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Count(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumManagerFrames_4(ptr, pcelt))
    fun Count(pcelt: CValuesRef<*>?): Int = memScoped { Count(pcelt?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumManagerFrames_5(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumManagerFrames_6(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumManagerFrames_7(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3caa826au, 0x9b1fu, 0x4a79u, 0xbc81f0430ded1648uL)
    }
}

interface IEnumManagerFramesImpl {
    fun Next(celt: UInt, ppWindows: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Count(pcelt: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3caa826au, 0x9b1fu, 0x4a79u, 0xbc81f0430ded1648uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3caa826au, 0x9b1fu, 0x4a79u, 0xbc81f0430ded1648uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumManagerFramesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumManagerFramesImpl).Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumManagerFramesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumManagerFramesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumManagerFramesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumOpenServiceActivity_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOpenServiceActivity_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOpenServiceActivity_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOpenServiceActivity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOpenServiceActivity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOpenServiceActivity_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumOpenServiceActivity_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumOpenServiceActivity_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumOpenServiceActivity_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa436d7d2u, 0x17c3u, 0x4ef4u, 0xa1e85c86faff26c0uL)
    }
}

interface IEnumOpenServiceActivityImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa436d7d2u, 0x17c3u, 0x4ef4u, 0xa1e85c86faff26c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa436d7d2u, 0x17c3u, 0x4ef4u, 0xa1e85c86faff26c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOpenServiceActivityImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumOpenServiceActivityCategory_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOpenServiceActivityCategory_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOpenServiceActivityCategory_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOpenServiceActivityCategory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOpenServiceActivityCategory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOpenServiceActivityCategory_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumOpenServiceActivityCategory_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumOpenServiceActivityCategory_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumOpenServiceActivityCategory_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33627a56u, 0x8c9au, 0x4430u, 0x8fd1b5f5c771afb6uL)
    }
}

interface IEnumOpenServiceActivityCategoryImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33627a56u, 0x8c9au, 0x4430u, 0x8fd1b5f5c771afb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33627a56u, 0x8c9au, 0x4430u, 0x8fd1b5f5c771afb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityCategoryImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOpenServiceActivityCategoryImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityCategoryImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOpenServiceActivityCategoryImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumSTATURL_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSTATURL_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSTATURL_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSTATURL_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumSTATURL_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IEnumSTATURL(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSTATURL_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSTATURL_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSTATURL_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumSTATURL_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun SetFilter(poszFilter: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIEnumSTATURL_7(ptr, poszFilter, dwFlags))
    fun SetFilter(poszFilter: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetFilter(poszFilter?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c374a42u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)
    }
}

interface IEnumSTATURLImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun SetFilter(poszFilter: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c374a42u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c374a42u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSTATURLImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSTATURLImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSTATURLImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSTATURLImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IEnumSTATURLImpl).SetFilter(a0, a1) } },
            ))
        }
    }
}

private fun abiIExtensionValidation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), a7, address(a8))

private fun abiIExtensionValidation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IExtensionValidation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Validate(extensionGuid: CPointer<*>?, extensionModulePath: CPointer<*>?, extensionFileVersionMS: UInt, extensionFileVersionLS: UInt, htmlDocumentTop: CPointer<*>?, htmlDocumentSubframe: CPointer<*>?, htmlElement: CPointer<*>?, contexts: Int, results: CPointer<*>?): Int = checkHresult(abiIExtensionValidation_3(ptr, extensionGuid, extensionModulePath, extensionFileVersionMS, extensionFileVersionLS, htmlDocumentTop, htmlDocumentSubframe, htmlElement, contexts, results))
    fun Validate(extensionGuid: CValuesRef<*>?, extensionModulePath: CValuesRef<*>?, extensionFileVersionMS: UInt, extensionFileVersionLS: UInt, htmlDocumentTop: CValuesRef<*>?, htmlDocumentSubframe: CValuesRef<*>?, htmlElement: CValuesRef<*>?, contexts: Int, results: CValuesRef<*>?): Int = memScoped { Validate(extensionGuid?.getPointer(this), extensionModulePath?.getPointer(this), extensionFileVersionMS, extensionFileVersionLS, htmlDocumentTop?.getPointer(this), htmlDocumentSubframe?.getPointer(this), htmlElement?.getPointer(this), contexts, results?.getPointer(this)) }
    fun DisplayName(displayName: CPointer<*>?): Int = checkHresult(abiIExtensionValidation_4(ptr, displayName))
    fun DisplayName(displayName: CValuesRef<*>?): Int = memScoped { DisplayName(displayName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d33f73du, 0x8525u, 0x4e0fu, 0x87db830288baff44uL)
    }
}

interface IExtensionValidationImpl {
    fun Validate(extensionGuid: COpaquePointer?, extensionModulePath: COpaquePointer?, extensionFileVersionMS: UInt, extensionFileVersionLS: UInt, htmlDocumentTop: COpaquePointer?, htmlDocumentSubframe: COpaquePointer?, htmlElement: COpaquePointer?, contexts: Int, results: COpaquePointer?): Int
    fun DisplayName(displayName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d33f73du, 0x8525u, 0x4e0fu, 0x87db830288baff44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d33f73du, 0x8525u, 0x4e0fu, 0x87db830288baff44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IExtensionValidationImpl).Validate(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExtensionValidationImpl).DisplayName(a0) } },
            ))
        }
    }
}

private fun abiIHTMLPersistData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHTMLPersistData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHTMLPersistData_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IHTMLPersistData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun save(pUnk: CPointer<*>?, lType: Int, fContinueBroacast: CPointer<*>?): Int = checkHresult(abiIHTMLPersistData_3(ptr, pUnk, lType, fContinueBroacast))
    fun save(pUnk: CValuesRef<*>?, lType: Int, fContinueBroacast: CValuesRef<*>?): Int = memScoped { save(pUnk?.getPointer(this), lType, fContinueBroacast?.getPointer(this)) }
    fun load(pUnk: CPointer<*>?, lType: Int, fDoDefault: CPointer<*>?): Int = checkHresult(abiIHTMLPersistData_4(ptr, pUnk, lType, fDoDefault))
    fun load(pUnk: CValuesRef<*>?, lType: Int, fDoDefault: CValuesRef<*>?): Int = memScoped { load(pUnk?.getPointer(this), lType, fDoDefault?.getPointer(this)) }
    fun queryType(lType: Int, pfSupportsType: CPointer<*>?): Int = checkHresult(abiIHTMLPersistData_5(ptr, lType, pfSupportsType))
    fun queryType(lType: Int, pfSupportsType: CValuesRef<*>?): Int = memScoped { queryType(lType, pfSupportsType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f4c5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IHTMLPersistDataImpl {
    fun save(pUnk: COpaquePointer?, lType: Int, fContinueBroacast: COpaquePointer?): Int
    fun load(pUnk: COpaquePointer?, lType: Int, fDoDefault: COpaquePointer?): Int
    fun queryType(lType: Int, pfSupportsType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f4c5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f4c5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataImpl).save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataImpl).load(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataImpl).queryType(a0, a1) } },
            ))
        }
    }
}

private fun abiIHTMLPersistDataOM_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLPersistDataOM_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHTMLPersistDataOM_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIHTMLPersistDataOM_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHTMLPersistDataOM(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_XMLDocument(p: CPointer<*>?): Int = checkHresult(abiIHTMLPersistDataOM_7(ptr, p))
    fun get_XMLDocument(p: CValuesRef<*>?): Int = memScoped { get_XMLDocument(p?.getPointer(this)) }
    fun getAttribute(name: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIHTMLPersistDataOM_8(ptr, name, pValue))
    fun getAttribute(name: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { getAttribute(name?.getPointer(this), pValue?.getPointer(this)) }
    fun setAttribute(name: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIHTMLPersistDataOM_9(ptr, name, value0))
    fun setAttribute(name: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setAttribute(name?.getPointer(this), value0) }
    fun removeAttribute(name: CPointer<*>?): Int = checkHresult(abiIHTMLPersistDataOM_10(ptr, name))
    fun removeAttribute(name: CValuesRef<*>?): Int = memScoped { removeAttribute(name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f4c0u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IHTMLPersistDataOMImpl : windows.win32.system.com.IDispatchImpl {
    fun get_XMLDocument(p: COpaquePointer?): Int
    fun getAttribute(name: COpaquePointer?, pValue: COpaquePointer?): Int
    fun removeAttribute(name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f4c0u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f4c0u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).get_XMLDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).getAttribute(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLPersistDataOMImpl).removeAttribute(a0) } },
            ))
        }
    }
}

private fun abiIHTMLUserDataOM_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLUserDataOM_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLUserDataOM_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLUserDataOM_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHTMLUserDataOM_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIHTMLUserDataOM_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLUserDataOM_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHTMLUserDataOM_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHTMLUserDataOM(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_XMLDocument(p: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_7(ptr, p))
    fun get_XMLDocument(p: CValuesRef<*>?): Int = memScoped { get_XMLDocument(p?.getPointer(this)) }
    fun save(strName: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_8(ptr, strName))
    fun save(strName: CValuesRef<*>?): Int = memScoped { save(strName?.getPointer(this)) }
    fun load(strName: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_9(ptr, strName))
    fun load(strName: CValuesRef<*>?): Int = memScoped { load(strName?.getPointer(this)) }
    fun getAttribute(name: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_10(ptr, name, pValue))
    fun getAttribute(name: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { getAttribute(name?.getPointer(this), pValue?.getPointer(this)) }
    fun setAttribute(name: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIHTMLUserDataOM_11(ptr, name, value0))
    fun setAttribute(name: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setAttribute(name?.getPointer(this), value0) }
    fun removeAttribute(name: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_12(ptr, name))
    fun removeAttribute(name: CValuesRef<*>?): Int = memScoped { removeAttribute(name?.getPointer(this)) }
    fun put_expires(bstr: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_13(ptr, bstr))
    fun put_expires(bstr: CValuesRef<*>?): Int = memScoped { put_expires(bstr?.getPointer(this)) }
    fun get_expires(pbstr: CPointer<*>?): Int = checkHresult(abiIHTMLUserDataOM_14(ptr, pbstr))
    fun get_expires(pbstr: CValuesRef<*>?): Int = memScoped { get_expires(pbstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f48fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IHTMLUserDataOMImpl : windows.win32.system.com.IDispatchImpl {
    fun get_XMLDocument(p: COpaquePointer?): Int
    fun save(strName: COpaquePointer?): Int
    fun load(strName: COpaquePointer?): Int
    fun getAttribute(name: COpaquePointer?, pValue: COpaquePointer?): Int
    fun removeAttribute(name: COpaquePointer?): Int
    fun put_expires(bstr: COpaquePointer?): Int
    fun get_expires(pbstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f48fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f48fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).get_XMLDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).save(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).getAttribute(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).removeAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).put_expires(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHTMLUserDataOMImpl).get_expires(a0) } },
            ))
        }
    }
}

private fun abiIHeaderFooter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHeaderFooter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHeaderFooter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHeaderFooter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_htmlHead(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_7(ptr, p))
    fun get_htmlHead(p: CValuesRef<*>?): Int = memScoped { get_htmlHead(p?.getPointer(this)) }
    fun get_htmlFoot(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_8(ptr, p))
    fun get_htmlFoot(p: CValuesRef<*>?): Int = memScoped { get_htmlFoot(p?.getPointer(this)) }
    fun put_textHead(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_9(ptr, v))
    fun put_textHead(v: CValuesRef<*>?): Int = memScoped { put_textHead(v?.getPointer(this)) }
    fun get_textHead(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_10(ptr, p))
    fun get_textHead(p: CValuesRef<*>?): Int = memScoped { get_textHead(p?.getPointer(this)) }
    fun put_textFoot(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_11(ptr, v))
    fun put_textFoot(v: CValuesRef<*>?): Int = memScoped { put_textFoot(v?.getPointer(this)) }
    fun get_textFoot(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_12(ptr, p))
    fun get_textFoot(p: CValuesRef<*>?): Int = memScoped { get_textFoot(p?.getPointer(this)) }
    fun put_page(v: UInt): Int = checkHresult(abiIHeaderFooter_13(ptr, v))
    fun get_page(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_14(ptr, p))
    fun get_page(p: CValuesRef<*>?): Int = memScoped { get_page(p?.getPointer(this)) }
    fun put_pageTotal(v: UInt): Int = checkHresult(abiIHeaderFooter_15(ptr, v))
    fun get_pageTotal(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_16(ptr, p))
    fun get_pageTotal(p: CValuesRef<*>?): Int = memScoped { get_pageTotal(p?.getPointer(this)) }
    fun put_URL(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_17(ptr, v))
    fun put_URL(v: CValuesRef<*>?): Int = memScoped { put_URL(v?.getPointer(this)) }
    fun get_URL(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_18(ptr, p))
    fun get_URL(p: CValuesRef<*>?): Int = memScoped { get_URL(p?.getPointer(this)) }
    fun put_title(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_19(ptr, v))
    fun put_title(v: CValuesRef<*>?): Int = memScoped { put_title(v?.getPointer(this)) }
    fun get_title(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_20(ptr, p))
    fun get_title(p: CValuesRef<*>?): Int = memScoped { get_title(p?.getPointer(this)) }
    fun put_dateShort(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_21(ptr, v))
    fun put_dateShort(v: CValuesRef<*>?): Int = memScoped { put_dateShort(v?.getPointer(this)) }
    fun get_dateShort(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_22(ptr, p))
    fun get_dateShort(p: CValuesRef<*>?): Int = memScoped { get_dateShort(p?.getPointer(this)) }
    fun put_dateLong(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_23(ptr, v))
    fun put_dateLong(v: CValuesRef<*>?): Int = memScoped { put_dateLong(v?.getPointer(this)) }
    fun get_dateLong(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_24(ptr, p))
    fun get_dateLong(p: CValuesRef<*>?): Int = memScoped { get_dateLong(p?.getPointer(this)) }
    fun put_timeShort(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_25(ptr, v))
    fun put_timeShort(v: CValuesRef<*>?): Int = memScoped { put_timeShort(v?.getPointer(this)) }
    fun get_timeShort(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_26(ptr, p))
    fun get_timeShort(p: CValuesRef<*>?): Int = memScoped { get_timeShort(p?.getPointer(this)) }
    fun put_timeLong(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_27(ptr, v))
    fun put_timeLong(v: CValuesRef<*>?): Int = memScoped { put_timeLong(v?.getPointer(this)) }
    fun get_timeLong(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter_28(ptr, p))
    fun get_timeLong(p: CValuesRef<*>?): Int = memScoped { get_timeLong(p?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6ceu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IHeaderFooterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_htmlHead(p: COpaquePointer?): Int
    fun get_htmlFoot(p: COpaquePointer?): Int
    fun put_textHead(v: COpaquePointer?): Int
    fun get_textHead(p: COpaquePointer?): Int
    fun put_textFoot(v: COpaquePointer?): Int
    fun get_textFoot(p: COpaquePointer?): Int
    fun put_page(v: UInt): Int
    fun get_page(p: COpaquePointer?): Int
    fun put_pageTotal(v: UInt): Int
    fun get_pageTotal(p: COpaquePointer?): Int
    fun put_URL(v: COpaquePointer?): Int
    fun get_URL(p: COpaquePointer?): Int
    fun put_title(v: COpaquePointer?): Int
    fun get_title(p: COpaquePointer?): Int
    fun put_dateShort(v: COpaquePointer?): Int
    fun get_dateShort(p: COpaquePointer?): Int
    fun put_dateLong(v: COpaquePointer?): Int
    fun get_dateLong(p: COpaquePointer?): Int
    fun put_timeShort(v: COpaquePointer?): Int
    fun get_timeShort(p: COpaquePointer?): Int
    fun put_timeLong(v: COpaquePointer?): Int
    fun get_timeLong(p: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6ceu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f6ceu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_htmlHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_htmlFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_textHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_textHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_textFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_textFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHeaderFooterImpl).put_page(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_page(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHeaderFooterImpl).put_pageTotal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_pageTotal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_dateShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_dateShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_dateLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_dateLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_timeShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_timeShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).put_timeLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooterImpl).get_timeLong(a0) } },
            ))
        }
    }
}

private fun abiIHeaderFooter2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeaderFooter2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IHeaderFooter2(ptr: COpaquePointer) : IHeaderFooter(ptr) {
    fun put_font(v: CPointer<*>?): Int = checkHresult(abiIHeaderFooter2_29(ptr, v))
    fun put_font(v: CValuesRef<*>?): Int = memScoped { put_font(v?.getPointer(this)) }
    fun get_font(p: CPointer<*>?): Int = checkHresult(abiIHeaderFooter2_30(ptr, p))
    fun get_font(p: CValuesRef<*>?): Int = memScoped { get_font(p?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305104a5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IHeaderFooter2Impl : IHeaderFooterImpl {
    fun put_font(v: COpaquePointer?): Int
    fun get_font(p: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305104a5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x305104a5u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x3050f6ceu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_htmlHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_htmlFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_textHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_textHead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_textFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_textFoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHeaderFooter2Impl).put_page(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_page(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHeaderFooter2Impl).put_pageTotal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_pageTotal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_dateShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_dateShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_dateLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_dateLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_timeShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_timeShort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_timeLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_timeLong(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).put_font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHeaderFooter2Impl).get_font(a0) } },
            ))
        }
    }
}

private fun abiIHomePage_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHomePage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHomePage_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IHomePage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun navigateHomePage(): Int = checkHresult(abiIHomePage_7(ptr))
    fun setHomePage(bstrURL: CPointer<*>?): Int = checkHresult(abiIHomePage_8(ptr, bstrURL))
    fun setHomePage(bstrURL: CValuesRef<*>?): Int = memScoped { setHomePage(bstrURL?.getPointer(this)) }
    fun isHomePage(bstrURL: CPointer<*>?, p: CPointer<*>?): Int = checkHresult(abiIHomePage_9(ptr, bstrURL, p))
    fun isHomePage(bstrURL: CValuesRef<*>?, p: CValuesRef<*>?): Int = memScoped { isHomePage(bstrURL?.getPointer(this), p?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x766bf2afu, 0xd650u, 0x11d1u, 0x981100c04fc31d2euL)
    }
}

interface IHomePageImpl : windows.win32.system.com.IDispatchImpl {
    fun navigateHomePage(): Int
    fun setHomePage(bstrURL: COpaquePointer?): Int
    fun isHomePage(bstrURL: COpaquePointer?, p: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x766bf2afu, 0xd650u, 0x11d1u, 0x981100c04fc31d2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x766bf2afu, 0xd650u, 0x11d1u, 0x981100c04fc31d2euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).navigateHomePage() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).setHomePage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHomePageImpl).isHomePage(a0, a1) } },
            ))
        }
    }
}

private fun abiIHomePageSetting_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHomePageSetting_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHomePageSetting_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IHomePageSetting(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHomePage(hwnd: CPointer<*>?, homePageUri: CPointer<*>?, brandingMessage: CPointer<*>?): Int = checkHresult(abiIHomePageSetting_3(ptr, hwnd, homePageUri, brandingMessage))
    fun SetHomePage(hwnd: CValuesRef<*>?, homePageUri: CValuesRef<*>?, brandingMessage: CValuesRef<*>?): Int = memScoped { SetHomePage(hwnd?.getPointer(this), homePageUri?.getPointer(this), brandingMessage?.getPointer(this)) }
    fun IsHomePage(uri: CPointer<*>?, isDefault: CPointer<*>?): Int = checkHresult(abiIHomePageSetting_4(ptr, uri, isDefault))
    fun IsHomePage(uri: CValuesRef<*>?, isDefault: CValuesRef<*>?): Int = memScoped { IsHomePage(uri?.getPointer(this), isDefault?.getPointer(this)) }
    fun SetHomePageToBrowserDefault(): Int = checkHresult(abiIHomePageSetting_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdfc244fu, 0x18fau, 0x4ff2u, 0xb08e1d618f3ffbe4uL)
    }
}

interface IHomePageSettingImpl {
    fun SetHomePage(hwnd: COpaquePointer?, homePageUri: COpaquePointer?, brandingMessage: COpaquePointer?): Int
    fun IsHomePage(uri: COpaquePointer?, isDefault: COpaquePointer?): Int
    fun SetHomePageToBrowserDefault(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdfc244fu, 0x18fau, 0x4ff2u, 0xb08e1d618f3ffbe4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfdfc244fu, 0x18fau, 0x4ff2u, 0xb08e1d618f3ffbe4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IHomePageSettingImpl).SetHomePage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHomePageSettingImpl).IsHomePage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IHomePageSettingImpl).SetHomePageToBrowserDefault() } },
            ))
        }
    }
}

private fun abiIIEWebDriverManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IIEWebDriverManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ExecuteCommand(command: CPointer<*>?, response: CPointer<*>?): Int = checkHresult(abiIIEWebDriverManager_7(ptr, command, response))
    fun ExecuteCommand(command: CValuesRef<*>?, response: CValuesRef<*>?): Int = memScoped { ExecuteCommand(command?.getPointer(this), response?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd1dc630u, 0x6590u, 0x4ca2u, 0xa2936bc72b2438d8uL)
    }
}

interface IIEWebDriverManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun ExecuteCommand(command: COpaquePointer?, response: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd1dc630u, 0x6590u, 0x4ca2u, 0xa2936bc72b2438d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd1dc630u, 0x6590u, 0x4ca2u, 0xa2936bc72b2438d8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIEWebDriverManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIEWebDriverManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIEWebDriverManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIEWebDriverManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIEWebDriverManagerImpl).ExecuteCommand(a0, a1) } },
            ))
        }
    }
}

private fun abiIIEWebDriverSite_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIIEWebDriverSite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIEWebDriverSite_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IIEWebDriverSite(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun WindowOperation(operationCode: UInt, hWnd: UInt): Int = checkHresult(abiIIEWebDriverSite_7(ptr, operationCode, hWnd))
    fun DetachWebdriver(pUnkWD: CPointer<*>?): Int = checkHresult(abiIIEWebDriverSite_8(ptr, pUnkWD))
    fun DetachWebdriver(pUnkWD: CValuesRef<*>?): Int = memScoped { DetachWebdriver(pUnkWD?.getPointer(this)) }
    fun GetCapabilityValue(pUnkWD: CPointer<*>?, capName: CPointer<*>?, capValue: CPointer<*>?): Int = checkHresult(abiIIEWebDriverSite_9(ptr, pUnkWD, capName, capValue))
    fun GetCapabilityValue(pUnkWD: CValuesRef<*>?, capName: CValuesRef<*>?, capValue: CValuesRef<*>?): Int = memScoped { GetCapabilityValue(pUnkWD?.getPointer(this), capName?.getPointer(this), capValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffb84444u, 0x453du, 0x4fbcu, 0x9f9d8db5c471ec75uL)
    }
}

interface IIEWebDriverSiteImpl : windows.win32.system.com.IDispatchImpl {
    fun WindowOperation(operationCode: UInt, hWnd: UInt): Int
    fun DetachWebdriver(pUnkWD: COpaquePointer?): Int
    fun GetCapabilityValue(pUnkWD: COpaquePointer?, capName: COpaquePointer?, capValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffb84444u, 0x453du, 0x4fbcu, 0x9f9d8db5c471ec75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xffb84444u, 0x453du, 0x4fbcu, 0x9f9d8db5c471ec75uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IIEWebDriverSiteImpl).WindowOperation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).DetachWebdriver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIEWebDriverSiteImpl).GetCapabilityValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIImageDecodeEventSink_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt(), a4.toInt(), address(a5))

private fun abiIImageDecodeEventSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIImageDecodeEventSink_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIImageDecodeEventSink_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageDecodeEventSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIImageDecodeEventSink_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IImageDecodeEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSurface(nWidth: Int, nHeight: Int, bfid: CPointer<*>?, nPasses: UInt, dwHints: UInt, ppSurface: CPointer<*>?): Int = checkHresult(abiIImageDecodeEventSink_3(ptr, nWidth, nHeight, bfid, nPasses, dwHints, ppSurface))
    fun GetSurface(nWidth: Int, nHeight: Int, bfid: CValuesRef<*>?, nPasses: UInt, dwHints: UInt, ppSurface: CValuesRef<*>?): Int = memScoped { GetSurface(nWidth, nHeight, bfid?.getPointer(this), nPasses, dwHints, ppSurface?.getPointer(this)) }
    fun OnBeginDecode(pdwEvents: CPointer<*>?, pnFormats: CPointer<*>?, ppFormats: CPointer<*>?): Int = checkHresult(abiIImageDecodeEventSink_4(ptr, pdwEvents, pnFormats, ppFormats))
    fun OnBeginDecode(pdwEvents: CValuesRef<*>?, pnFormats: CValuesRef<*>?, ppFormats: CValuesRef<*>?): Int = memScoped { OnBeginDecode(pdwEvents?.getPointer(this), pnFormats?.getPointer(this), ppFormats?.getPointer(this)) }
    fun OnBitsComplete(): Int = checkHresult(abiIImageDecodeEventSink_5(ptr))
    fun OnDecodeComplete(hrStatus: Int): Int = checkHresult(abiIImageDecodeEventSink_6(ptr, hrStatus))
    fun OnPalette(): Int = checkHresult(abiIImageDecodeEventSink_7(ptr))
    fun OnProgress(pBounds: CPointer<*>?, bComplete: Int): Int = checkHresult(abiIImageDecodeEventSink_8(ptr, pBounds, bComplete))
    fun OnProgress(pBounds: CValuesRef<*>?, bComplete: Int): Int = memScoped { OnProgress(pBounds?.getPointer(this), bComplete) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaa342a0u, 0x2dedu, 0x11d0u, 0x86f400a0c913f750uL)
    }
}

interface IImageDecodeEventSinkImpl {
    fun GetSurface(nWidth: Int, nHeight: Int, bfid: COpaquePointer?, nPasses: UInt, dwHints: UInt, ppSurface: COpaquePointer?): Int
    fun OnBeginDecode(pdwEvents: COpaquePointer?, pnFormats: COpaquePointer?, ppFormats: COpaquePointer?): Int
    fun OnBitsComplete(): Int
    fun OnDecodeComplete(hrStatus: Int): Int
    fun OnPalette(): Int
    fun OnProgress(pBounds: COpaquePointer?, bComplete: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaa342a0u, 0x2dedu, 0x11d0u, 0x86f400a0c913f750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbaa342a0u, 0x2dedu, 0x11d0u, 0x86f400a0c913f750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSinkImpl).GetSurface(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSinkImpl).OnBeginDecode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSinkImpl).OnBitsComplete() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageDecodeEventSinkImpl).OnDecodeComplete(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSinkImpl).OnPalette() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IImageDecodeEventSinkImpl).OnProgress(a0, a1) } },
            ))
        }
    }
}

private fun abiIImageDecodeEventSink2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IImageDecodeEventSink2(ptr: COpaquePointer) : IImageDecodeEventSink(ptr) {
    fun IsAlphaPremultRequired(pfPremultAlpha: CPointer<*>?): Int = checkHresult(abiIImageDecodeEventSink2_9(ptr, pfPremultAlpha))
    fun IsAlphaPremultRequired(pfPremultAlpha: CValuesRef<*>?): Int = memScoped { IsAlphaPremultRequired(pfPremultAlpha?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ebd8a57u, 0x8a96u, 0x48c9u, 0x84a6962e2db9c931uL)
    }
}

interface IImageDecodeEventSink2Impl : IImageDecodeEventSinkImpl {
    fun IsAlphaPremultRequired(pfPremultAlpha: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ebd8a57u, 0x8a96u, 0x48c9u, 0x84a6962e2db9c931uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ebd8a57u, 0x8a96u, 0x48c9u, 0x84a6962e2db9c931uL), guidOf(0xbaa342a0u, 0x2dedu, 0x11d0u, 0x86f400a0c913f750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSink2Impl).GetSurface(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSink2Impl).OnBeginDecode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSink2Impl).OnBitsComplete() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageDecodeEventSink2Impl).OnDecodeComplete(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSink2Impl).OnPalette() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IImageDecodeEventSink2Impl).OnProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageDecodeEventSink2Impl).IsAlphaPremultRequired(a0) } },
            ))
        }
    }
}

private fun abiIImageDecodeFilter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageDecodeFilter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageDecodeFilter_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IImageDecodeFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pEventSink: CPointer<*>?): Int = checkHresult(abiIImageDecodeFilter_3(ptr, pEventSink))
    fun Initialize(pEventSink: CValuesRef<*>?): Int = memScoped { Initialize(pEventSink?.getPointer(this)) }
    fun Process(pStream: CPointer<*>?): Int = checkHresult(abiIImageDecodeFilter_4(ptr, pStream))
    fun Process(pStream: CValuesRef<*>?): Int = memScoped { Process(pStream?.getPointer(this)) }
    fun Terminate(hrStatus: Int): Int = checkHresult(abiIImageDecodeFilter_5(ptr, hrStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3ccedf3u, 0x2de2u, 0x11d0u, 0x86f400a0c913f750uL)
    }
}

interface IImageDecodeFilterImpl {
    fun Initialize(pEventSink: COpaquePointer?): Int
    fun Process(pStream: COpaquePointer?): Int
    fun Terminate(hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3ccedf3u, 0x2de2u, 0x11d0u, 0x86f400a0c913f750uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3ccedf3u, 0x2de2u, 0x11d0u, 0x86f400a0c913f750uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageDecodeFilterImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageDecodeFilterImpl).Process(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageDecodeFilterImpl).Terminate(a0) } },
            ))
        }
    }
}

private fun abiIIntelliForms_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIntelliForms_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IIntelliForms(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_enabled(pVal: CPointer<*>?): Int = checkHresult(abiIIntelliForms_7(ptr, pVal))
    fun get_enabled(pVal: CValuesRef<*>?): Int = memScoped { get_enabled(pVal?.getPointer(this)) }
    fun put_enabled(bVal: Short): Int = checkHresult(abiIIntelliForms_8(ptr, bVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b9f68e6u, 0x1aaau, 0x11d2u, 0xbca500c04fd929dbuL)
    }
}

interface IIntelliFormsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_enabled(pVal: COpaquePointer?): Int
    fun put_enabled(bVal: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b9f68e6u, 0x1aaau, 0x11d2u, 0xbca500c04fd929dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b9f68e6u, 0x1aaau, 0x11d2u, 0xbca500c04fd929dbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIntelliFormsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIntelliFormsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IIntelliFormsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IIntelliFormsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIntelliFormsImpl).get_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IIntelliFormsImpl).put_enabled(a0) } },
            ))
        }
    }
}

private fun abiIInternetExplorerManager_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IInternetExplorerManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateObject(dwConfig: UInt, pszURL: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIInternetExplorerManager_3(ptr, dwConfig, pszURL, riid, ppv))
    fun CreateObject(dwConfig: UInt, pszURL: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateObject(dwConfig, pszURL?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacc84351u, 0x4ffu, 0x44f9u, 0xb23f655ed168c6d5uL)
    }
}

interface IInternetExplorerManagerImpl {
    fun CreateObject(dwConfig: UInt, pszURL: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacc84351u, 0x4ffu, 0x44f9u, 0xb23f655ed168c6d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacc84351u, 0x4ffu, 0x44f9u, 0xb23f655ed168c6d5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IInternetExplorerManagerImpl).CreateObject(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIInternetExplorerManager2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInternetExplorerManager2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumFrameWindows(ppEnum: CPointer<*>?): Int = checkHresult(abiIInternetExplorerManager2_3(ptr, ppEnum))
    fun EnumFrameWindows(ppEnum: CValuesRef<*>?): Int = memScoped { EnumFrameWindows(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfbb5136u, 0x9259u, 0x4895u, 0xb4a7c1934429919auL)
    }
}

interface IInternetExplorerManager2Impl {
    fun EnumFrameWindows(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfbb5136u, 0x9259u, 0x4895u, 0xb4a7c1934429919auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdfbb5136u, 0x9259u, 0x4895u, 0xb4a7c1934429919auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInternetExplorerManager2Impl).EnumFrameWindows(a0) } },
            ))
        }
    }
}

private fun abiILayoutRect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiILayoutRect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILayoutRect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILayoutRect_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayoutRect_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILayoutRect(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_nextRect(bstrElementId: CPointer<*>?): Int = checkHresult(abiILayoutRect_7(ptr, bstrElementId))
    fun put_nextRect(bstrElementId: CValuesRef<*>?): Int = memScoped { put_nextRect(bstrElementId?.getPointer(this)) }
    fun get_nextRect(pbstrElementId: CPointer<*>?): Int = checkHresult(abiILayoutRect_8(ptr, pbstrElementId))
    fun get_nextRect(pbstrElementId: CValuesRef<*>?): Int = memScoped { get_nextRect(pbstrElementId?.getPointer(this)) }
    fun put_contentSrc(varContentSrc: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiILayoutRect_9(ptr, varContentSrc))
    fun get_contentSrc(pvarContentSrc: CPointer<*>?): Int = checkHresult(abiILayoutRect_10(ptr, pvarContentSrc))
    fun get_contentSrc(pvarContentSrc: CValuesRef<*>?): Int = memScoped { get_contentSrc(pvarContentSrc?.getPointer(this)) }
    fun put_honorPageBreaks(v: Short): Int = checkHresult(abiILayoutRect_11(ptr, v))
    fun get_honorPageBreaks(p: CPointer<*>?): Int = checkHresult(abiILayoutRect_12(ptr, p))
    fun get_honorPageBreaks(p: CValuesRef<*>?): Int = memScoped { get_honorPageBreaks(p?.getPointer(this)) }
    fun put_honorPageRules(v: Short): Int = checkHresult(abiILayoutRect_13(ptr, v))
    fun get_honorPageRules(p: CPointer<*>?): Int = checkHresult(abiILayoutRect_14(ptr, p))
    fun get_honorPageRules(p: CValuesRef<*>?): Int = memScoped { get_honorPageRules(p?.getPointer(this)) }
    fun put_nextRectElement(pElem: CPointer<*>?): Int = checkHresult(abiILayoutRect_15(ptr, pElem))
    fun put_nextRectElement(pElem: CValuesRef<*>?): Int = memScoped { put_nextRectElement(pElem?.getPointer(this)) }
    fun get_nextRectElement(ppElem: CPointer<*>?): Int = checkHresult(abiILayoutRect_16(ptr, ppElem))
    fun get_nextRectElement(ppElem: CValuesRef<*>?): Int = memScoped { get_nextRectElement(ppElem?.getPointer(this)) }
    fun get_contentDocument(pDoc: CPointer<*>?): Int = checkHresult(abiILayoutRect_17(ptr, pDoc))
    fun get_contentDocument(pDoc: CValuesRef<*>?): Int = memScoped { get_contentDocument(pDoc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f665u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ILayoutRectImpl : windows.win32.system.com.IDispatchImpl {
    fun put_nextRect(bstrElementId: COpaquePointer?): Int
    fun get_nextRect(pbstrElementId: COpaquePointer?): Int
    fun get_contentSrc(pvarContentSrc: COpaquePointer?): Int
    fun put_honorPageBreaks(v: Short): Int
    fun get_honorPageBreaks(p: COpaquePointer?): Int
    fun put_honorPageRules(v: Short): Int
    fun get_honorPageRules(p: COpaquePointer?): Int
    fun put_nextRectElement(pElem: COpaquePointer?): Int
    fun get_nextRectElement(ppElem: COpaquePointer?): Int
    fun get_contentDocument(pDoc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f665u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f665u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).put_nextRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_nextRect(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_contentSrc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ILayoutRectImpl).put_honorPageBreaks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_honorPageBreaks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ILayoutRectImpl).put_honorPageRules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_honorPageRules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).put_nextRectElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_nextRectElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILayoutRectImpl).get_contentDocument(a0) } },
            ))
        }
    }
}

private fun abiIMapMIMEToCLSID_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapMIMEToCLSID_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapMIMEToCLSID_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IMapMIMEToCLSID(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnableDefaultMappings(bEnable: Int): Int = checkHresult(abiIMapMIMEToCLSID_3(ptr, bEnable))
    fun MapMIMEToCLSID(pszMIMEType: CPointer<*>?, pCLSID: CPointer<*>?): Int = checkHresult(abiIMapMIMEToCLSID_4(ptr, pszMIMEType, pCLSID))
    fun MapMIMEToCLSID(pszMIMEType: CValuesRef<*>?, pCLSID: CValuesRef<*>?): Int = memScoped { MapMIMEToCLSID(pszMIMEType?.getPointer(this), pCLSID?.getPointer(this)) }
    fun SetMapping(pszMIMEType: CPointer<*>?, dwMapMode: UInt, clsid: CPointer<*>?): Int = checkHresult(abiIMapMIMEToCLSID_5(ptr, pszMIMEType, dwMapMode, clsid))
    fun SetMapping(pszMIMEType: CValuesRef<*>?, dwMapMode: UInt, clsid: CValuesRef<*>?): Int = memScoped { SetMapping(pszMIMEType?.getPointer(this), dwMapMode, clsid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9e89500u, 0x30fau, 0x11d0u, 0xb72400aa006c1a01uL)
    }
}

interface IMapMIMEToCLSIDImpl {
    fun EnableDefaultMappings(bEnable: Int): Int
    fun MapMIMEToCLSID(pszMIMEType: COpaquePointer?, pCLSID: COpaquePointer?): Int
    fun SetMapping(pszMIMEType: COpaquePointer?, dwMapMode: UInt, clsid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9e89500u, 0x30fau, 0x11d0u, 0xb72400aa006c1a01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd9e89500u, 0x30fau, 0x11d0u, 0xb72400aa006c1a01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMapMIMEToCLSIDImpl).EnableDefaultMappings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMapMIMEToCLSIDImpl).MapMIMEToCLSID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMapMIMEToCLSIDImpl).SetMapping(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMediaActivityNotifySite_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMediaActivityNotifySite_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IMediaActivityNotifySite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnMediaActivityStarted(mediaActivityType: Int): Int = checkHresult(abiIMediaActivityNotifySite_3(ptr, mediaActivityType))
    fun OnMediaActivityStopped(mediaActivityType: Int): Int = checkHresult(abiIMediaActivityNotifySite_4(ptr, mediaActivityType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8165cfefu, 0x179du, 0x46c2u, 0xbc713fa726dc1f8duL)
    }
}

interface IMediaActivityNotifySiteImpl {
    fun OnMediaActivityStarted(mediaActivityType: Int): Int
    fun OnMediaActivityStopped(mediaActivityType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8165cfefu, 0x179du, 0x46c2u, 0xbc713fa726dc1f8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8165cfefu, 0x179du, 0x46c2u, 0xbc713fa726dc1f8duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMediaActivityNotifySiteImpl).OnMediaActivityStarted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMediaActivityNotifySiteImpl).OnMediaActivityStopped(a0) } },
            ))
        }
    }
}

typealias INTERNETEXPLORERCONFIGURATION = Int

const val INTERNETEXPLORERCONFIGURATION_HOST: Int = 1

const val INTERNETEXPLORERCONFIGURATION_WEB_DRIVER: Int = 2

const val INTERNETEXPLORERCONFIGURATION_WEB_DRIVER_EDGE: Int = 4

private fun abiIOpenService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenService_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOpenService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpenService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsDefault(pfIsDefault: CPointer<*>?): Int = checkHresult(abiIOpenService_3(ptr, pfIsDefault))
    fun IsDefault(pfIsDefault: CValuesRef<*>?): Int = memScoped { IsDefault(pfIsDefault?.getPointer(this)) }
    fun SetDefault(fDefault: Int, hwnd: CPointer<*>?): Int = checkHresult(abiIOpenService_4(ptr, fDefault, hwnd))
    fun SetDefault(fDefault: Int, hwnd: CValuesRef<*>?): Int = memScoped { SetDefault(fDefault, hwnd?.getPointer(this)) }
    fun GetID(pbstrID: CPointer<*>?): Int = checkHresult(abiIOpenService_5(ptr, pbstrID))
    fun GetID(pbstrID: CValuesRef<*>?): Int = memScoped { GetID(pbstrID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2952ed1u, 0x6a89u, 0x4606u, 0x925f1ed8b4be0630uL)
    }
}

interface IOpenServiceImpl {
    fun IsDefault(pfIsDefault: COpaquePointer?): Int
    fun SetDefault(fDefault: Int, hwnd: COpaquePointer?): Int
    fun GetID(pbstrID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2952ed1u, 0x6a89u, 0x4606u, 0x925f1ed8b4be0630uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2952ed1u, 0x6a89u, 0x4606u, 0x925f1ed8b4be0630uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceImpl).IsDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceImpl).SetDefault(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceImpl).GetID(a0) } },
            ))
        }
    }
}

private fun abiIOpenServiceActivity_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceActivity_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpenServiceActivity_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOpenServiceActivity_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceActivity_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpenServiceActivity_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOpenServiceActivity_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceActivity_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOpenServiceActivity_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivity_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOpenServiceActivity(ptr: COpaquePointer) : IOpenService(ptr) {
    fun Execute(pInput: CPointer<*>?, pOutput: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_6(ptr, pInput, pOutput))
    fun Execute(pInput: CValuesRef<*>?, pOutput: CValuesRef<*>?): Int = memScoped { Execute(pInput?.getPointer(this), pOutput?.getPointer(this)) }
    fun CanExecute(pInput: CPointer<*>?, pOutput: CPointer<*>?, pfCanExecute: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_7(ptr, pInput, pOutput, pfCanExecute))
    fun CanExecute(pInput: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfCanExecute: CValuesRef<*>?): Int = memScoped { CanExecute(pInput?.getPointer(this), pOutput?.getPointer(this), pfCanExecute?.getPointer(this)) }
    fun CanExecuteType(type: Int, pfCanExecute: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_8(ptr, type, pfCanExecute))
    fun CanExecuteType(type: Int, pfCanExecute: CValuesRef<*>?): Int = memScoped { CanExecuteType(type, pfCanExecute?.getPointer(this)) }
    fun Preview(pInput: CPointer<*>?, pOutput: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_9(ptr, pInput, pOutput))
    fun Preview(pInput: CValuesRef<*>?, pOutput: CValuesRef<*>?): Int = memScoped { Preview(pInput?.getPointer(this), pOutput?.getPointer(this)) }
    fun CanPreview(pInput: CPointer<*>?, pOutput: CPointer<*>?, pfCanPreview: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_10(ptr, pInput, pOutput, pfCanPreview))
    fun CanPreview(pInput: CValuesRef<*>?, pOutput: CValuesRef<*>?, pfCanPreview: CValuesRef<*>?): Int = memScoped { CanPreview(pInput?.getPointer(this), pOutput?.getPointer(this), pfCanPreview?.getPointer(this)) }
    fun CanPreviewType(type: Int, pfCanPreview: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_11(ptr, type, pfCanPreview))
    fun CanPreviewType(type: Int, pfCanPreview: CValuesRef<*>?): Int = memScoped { CanPreviewType(type, pfCanPreview?.getPointer(this)) }
    fun GetStatusText(pInput: CPointer<*>?, pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_12(ptr, pInput, pbstrStatusText))
    fun GetStatusText(pInput: CValuesRef<*>?, pbstrStatusText: CValuesRef<*>?): Int = memScoped { GetStatusText(pInput?.getPointer(this), pbstrStatusText?.getPointer(this)) }
    fun GetHomepageUrl(pbstrHomepageUrl: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_13(ptr, pbstrHomepageUrl))
    fun GetHomepageUrl(pbstrHomepageUrl: CValuesRef<*>?): Int = memScoped { GetHomepageUrl(pbstrHomepageUrl?.getPointer(this)) }
    fun GetDisplayName(pbstrDisplayName: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_14(ptr, pbstrDisplayName))
    fun GetDisplayName(pbstrDisplayName: CValuesRef<*>?): Int = memScoped { GetDisplayName(pbstrDisplayName?.getPointer(this)) }
    fun GetDescription(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_15(ptr, pbstrDescription))
    fun GetDescription(pbstrDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDescription?.getPointer(this)) }
    fun GetCategoryName(pbstrCategoryName: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_16(ptr, pbstrCategoryName))
    fun GetCategoryName(pbstrCategoryName: CValuesRef<*>?): Int = memScoped { GetCategoryName(pbstrCategoryName?.getPointer(this)) }
    fun GetIconPath(pbstrIconPath: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_17(ptr, pbstrIconPath))
    fun GetIconPath(pbstrIconPath: CValuesRef<*>?): Int = memScoped { GetIconPath(pbstrIconPath?.getPointer(this)) }
    fun GetIcon(fSmallIcon: Int, phIcon: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_18(ptr, fSmallIcon, phIcon))
    fun GetIcon(fSmallIcon: Int, phIcon: CValuesRef<*>?): Int = memScoped { GetIcon(fSmallIcon, phIcon?.getPointer(this)) }
    fun GetDescriptionFilePath(pbstrXmlPath: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_19(ptr, pbstrXmlPath))
    fun GetDescriptionFilePath(pbstrXmlPath: CValuesRef<*>?): Int = memScoped { GetDescriptionFilePath(pbstrXmlPath?.getPointer(this)) }
    fun GetDownloadUrl(pbstrXmlUri: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_20(ptr, pbstrXmlUri))
    fun GetDownloadUrl(pbstrXmlUri: CValuesRef<*>?): Int = memScoped { GetDownloadUrl(pbstrXmlUri?.getPointer(this)) }
    fun GetInstallUrl(pbstrInstallUri: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_21(ptr, pbstrInstallUri))
    fun GetInstallUrl(pbstrInstallUri: CValuesRef<*>?): Int = memScoped { GetInstallUrl(pbstrInstallUri?.getPointer(this)) }
    fun IsEnabled(pfIsEnabled: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivity_22(ptr, pfIsEnabled))
    fun IsEnabled(pfIsEnabled: CValuesRef<*>?): Int = memScoped { IsEnabled(pfIsEnabled?.getPointer(this)) }
    fun SetEnabled(fEnable: Int): Int = checkHresult(abiIOpenServiceActivity_23(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13645c88u, 0x221au, 0x4905u, 0x8ed14f5112cfc108uL)
    }
}

interface IOpenServiceActivityImpl : IOpenServiceImpl {
    fun Execute(pInput: COpaquePointer?, pOutput: COpaquePointer?): Int
    fun CanExecute(pInput: COpaquePointer?, pOutput: COpaquePointer?, pfCanExecute: COpaquePointer?): Int
    fun CanExecuteType(type: Int, pfCanExecute: COpaquePointer?): Int
    fun Preview(pInput: COpaquePointer?, pOutput: COpaquePointer?): Int
    fun CanPreview(pInput: COpaquePointer?, pOutput: COpaquePointer?, pfCanPreview: COpaquePointer?): Int
    fun CanPreviewType(type: Int, pfCanPreview: COpaquePointer?): Int
    fun GetStatusText(pInput: COpaquePointer?, pbstrStatusText: COpaquePointer?): Int
    fun GetHomepageUrl(pbstrHomepageUrl: COpaquePointer?): Int
    fun GetDisplayName(pbstrDisplayName: COpaquePointer?): Int
    fun GetDescription(pbstrDescription: COpaquePointer?): Int
    fun GetCategoryName(pbstrCategoryName: COpaquePointer?): Int
    fun GetIconPath(pbstrIconPath: COpaquePointer?): Int
    fun GetIcon(fSmallIcon: Int, phIcon: COpaquePointer?): Int
    fun GetDescriptionFilePath(pbstrXmlPath: COpaquePointer?): Int
    fun GetDownloadUrl(pbstrXmlUri: COpaquePointer?): Int
    fun GetInstallUrl(pbstrInstallUri: COpaquePointer?): Int
    fun IsEnabled(pfIsEnabled: COpaquePointer?): Int
    fun SetEnabled(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13645c88u, 0x221au, 0x4905u, 0x8ed14f5112cfc108uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13645c88u, 0x221au, 0x4905u, 0x8ed14f5112cfc108uL), guidOf(0xc2952ed1u, 0x6a89u, 0x4606u, 0x925f1ed8b4be0630uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).IsDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).SetDefault(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).Execute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).CanExecute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).CanExecuteType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).Preview(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).CanPreview(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).CanPreviewType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetStatusText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetHomepageUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetCategoryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetIconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetIcon(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetDescriptionFilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetDownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).GetInstallUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityImpl).IsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOpenServiceActivityImpl).SetEnabled(a0) } },
            ))
        }
    }
}

private fun abiIOpenServiceActivityCategory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivityCategory_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivityCategory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceActivityCategory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceActivityCategory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IOpenServiceActivityCategory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HasDefaultActivity(pfHasDefaultActivity: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityCategory_3(ptr, pfHasDefaultActivity))
    fun HasDefaultActivity(pfHasDefaultActivity: CValuesRef<*>?): Int = memScoped { HasDefaultActivity(pfHasDefaultActivity?.getPointer(this)) }
    fun GetDefaultActivity(ppDefaultActivity: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityCategory_4(ptr, ppDefaultActivity))
    fun GetDefaultActivity(ppDefaultActivity: CValuesRef<*>?): Int = memScoped { GetDefaultActivity(ppDefaultActivity?.getPointer(this)) }
    fun SetDefaultActivity(pActivity: CPointer<*>?, hwnd: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityCategory_5(ptr, pActivity, hwnd))
    fun SetDefaultActivity(pActivity: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { SetDefaultActivity(pActivity?.getPointer(this), hwnd?.getPointer(this)) }
    fun GetName(pbstrName: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityCategory_6(ptr, pbstrName))
    fun GetName(pbstrName: CValuesRef<*>?): Int = memScoped { GetName(pbstrName?.getPointer(this)) }
    fun GetActivityEnumerator(pInput: CPointer<*>?, pOutput: CPointer<*>?, ppEnumActivity: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityCategory_7(ptr, pInput, pOutput, ppEnumActivity))
    fun GetActivityEnumerator(pInput: CValuesRef<*>?, pOutput: CValuesRef<*>?, ppEnumActivity: CValuesRef<*>?): Int = memScoped { GetActivityEnumerator(pInput?.getPointer(this), pOutput?.getPointer(this), ppEnumActivity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x850af9d6u, 0x7309u, 0x40b5u, 0xbdb8786c106b2153uL)
    }
}

interface IOpenServiceActivityCategoryImpl {
    fun HasDefaultActivity(pfHasDefaultActivity: COpaquePointer?): Int
    fun GetDefaultActivity(ppDefaultActivity: COpaquePointer?): Int
    fun SetDefaultActivity(pActivity: COpaquePointer?, hwnd: COpaquePointer?): Int
    fun GetName(pbstrName: COpaquePointer?): Int
    fun GetActivityEnumerator(pInput: COpaquePointer?, pOutput: COpaquePointer?, ppEnumActivity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x850af9d6u, 0x7309u, 0x40b5u, 0xbdb8786c106b2153uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x850af9d6u, 0x7309u, 0x40b5u, 0xbdb8786c106b2153uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityCategoryImpl).HasDefaultActivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityCategoryImpl).GetDefaultActivity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityCategoryImpl).SetDefaultActivity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityCategoryImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityCategoryImpl).GetActivityEnumerator(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOpenServiceActivityInput_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpenServiceActivityInput_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpenServiceActivityInput_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpenServiceActivityInput(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVariable(pwzVariableName: CPointer<*>?, pwzVariableType: CPointer<*>?, pbstrVariableContent: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityInput_3(ptr, pwzVariableName, pwzVariableType, pbstrVariableContent))
    fun GetVariable(pwzVariableName: CValuesRef<*>?, pwzVariableType: CValuesRef<*>?, pbstrVariableContent: CValuesRef<*>?): Int = memScoped { GetVariable(pwzVariableName?.getPointer(this), pwzVariableType?.getPointer(this), pbstrVariableContent?.getPointer(this)) }
    fun HasVariable(pwzVariableName: CPointer<*>?, pwzVariableType: CPointer<*>?, pfHasVariable: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityInput_4(ptr, pwzVariableName, pwzVariableType, pfHasVariable))
    fun HasVariable(pwzVariableName: CValuesRef<*>?, pwzVariableType: CValuesRef<*>?, pfHasVariable: CValuesRef<*>?): Int = memScoped { HasVariable(pwzVariableName?.getPointer(this), pwzVariableType?.getPointer(this), pfHasVariable?.getPointer(this)) }
    fun GetType(pType: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityInput_5(ptr, pType))
    fun GetType(pType: CValuesRef<*>?): Int = memScoped { GetType(pType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cb4db9u, 0x6da0u, 0x4da3u, 0x83ce422b6a433346uL)
    }
}

interface IOpenServiceActivityInputImpl {
    fun GetVariable(pwzVariableName: COpaquePointer?, pwzVariableType: COpaquePointer?, pbstrVariableContent: COpaquePointer?): Int
    fun HasVariable(pwzVariableName: COpaquePointer?, pwzVariableType: COpaquePointer?, pfHasVariable: COpaquePointer?): Int
    fun GetType(pType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cb4db9u, 0x6da0u, 0x4da3u, 0x83ce422b6a433346uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75cb4db9u, 0x6da0u, 0x4da3u, 0x83ce422b6a433346uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityInputImpl).GetVariable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityInputImpl).HasVariable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityInputImpl).GetType(a0) } },
            ))
        }
    }
}

private fun abiIOpenServiceActivityManager_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOpenServiceActivityManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceActivityManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOpenServiceActivityManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOpenServiceActivityManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCategoryEnumerator(eType: Int, ppEnum: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityManager_3(ptr, eType, ppEnum))
    fun GetCategoryEnumerator(eType: Int, ppEnum: CValuesRef<*>?): Int = memScoped { GetCategoryEnumerator(eType, ppEnum?.getPointer(this)) }
    fun GetActivityByID(pwzActivityID: CPointer<*>?, ppActivity: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityManager_4(ptr, pwzActivityID, ppActivity))
    fun GetActivityByID(pwzActivityID: CValuesRef<*>?, ppActivity: CValuesRef<*>?): Int = memScoped { GetActivityByID(pwzActivityID?.getPointer(this), ppActivity?.getPointer(this)) }
    fun GetActivityByHomepageAndCategory(pwzHomepage: CPointer<*>?, pwzCategory: CPointer<*>?, ppActivity: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityManager_5(ptr, pwzHomepage, pwzCategory, ppActivity))
    fun GetActivityByHomepageAndCategory(pwzHomepage: CValuesRef<*>?, pwzCategory: CValuesRef<*>?, ppActivity: CValuesRef<*>?): Int = memScoped { GetActivityByHomepageAndCategory(pwzHomepage?.getPointer(this), pwzCategory?.getPointer(this), ppActivity?.getPointer(this)) }
    fun GetVersionCookie(pdwVersionCookie: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityManager_6(ptr, pdwVersionCookie))
    fun GetVersionCookie(pdwVersionCookie: CValuesRef<*>?): Int = memScoped { GetVersionCookie(pdwVersionCookie?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a2d0a9du, 0xe920u, 0x4bdcu, 0xa291d30f650bc4f1uL)
    }
}

interface IOpenServiceActivityManagerImpl {
    fun GetCategoryEnumerator(eType: Int, ppEnum: COpaquePointer?): Int
    fun GetActivityByID(pwzActivityID: COpaquePointer?, ppActivity: COpaquePointer?): Int
    fun GetActivityByHomepageAndCategory(pwzHomepage: COpaquePointer?, pwzCategory: COpaquePointer?, ppActivity: COpaquePointer?): Int
    fun GetVersionCookie(pdwVersionCookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a2d0a9du, 0xe920u, 0x4bdcu, 0xa291d30f650bc4f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a2d0a9du, 0xe920u, 0x4bdcu, 0xa291d30f650bc4f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityManagerImpl).GetCategoryEnumerator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityManagerImpl).GetActivityByID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityManagerImpl).GetActivityByHomepageAndCategory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityManagerImpl).GetVersionCookie(a0) } },
            ))
        }
    }
}

private fun abiIOpenServiceActivityOutputContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIOpenServiceActivityOutputContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IOpenServiceActivityOutputContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Navigate(pwzUri: CPointer<*>?, pwzMethod: CPointer<*>?, pwzHeaders: CPointer<*>?, pPostData: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityOutputContext_3(ptr, pwzUri, pwzMethod, pwzHeaders, pPostData))
    fun Navigate(pwzUri: CValuesRef<*>?, pwzMethod: CValuesRef<*>?, pwzHeaders: CValuesRef<*>?, pPostData: CValuesRef<*>?): Int = memScoped { Navigate(pwzUri?.getPointer(this), pwzMethod?.getPointer(this), pwzHeaders?.getPointer(this), pPostData?.getPointer(this)) }
    fun CanNavigate(pwzUri: CPointer<*>?, pwzMethod: CPointer<*>?, pwzHeaders: CPointer<*>?, pPostData: CPointer<*>?, pfCanNavigate: CPointer<*>?): Int = checkHresult(abiIOpenServiceActivityOutputContext_4(ptr, pwzUri, pwzMethod, pwzHeaders, pPostData, pfCanNavigate))
    fun CanNavigate(pwzUri: CValuesRef<*>?, pwzMethod: CValuesRef<*>?, pwzHeaders: CValuesRef<*>?, pPostData: CValuesRef<*>?, pfCanNavigate: CValuesRef<*>?): Int = memScoped { CanNavigate(pwzUri?.getPointer(this), pwzMethod?.getPointer(this), pwzHeaders?.getPointer(this), pPostData?.getPointer(this), pfCanNavigate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe289deabu, 0xf709u, 0x49a9u, 0xb99e282364074571uL)
    }
}

interface IOpenServiceActivityOutputContextImpl {
    fun Navigate(pwzUri: COpaquePointer?, pwzMethod: COpaquePointer?, pwzHeaders: COpaquePointer?, pPostData: COpaquePointer?): Int
    fun CanNavigate(pwzUri: COpaquePointer?, pwzMethod: COpaquePointer?, pwzHeaders: COpaquePointer?, pPostData: COpaquePointer?, pfCanNavigate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe289deabu, 0xf709u, 0x49a9u, 0xb99e282364074571uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe289deabu, 0xf709u, 0x49a9u, 0xb99e282364074571uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityOutputContextImpl).Navigate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOpenServiceActivityOutputContextImpl).CanNavigate(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIOpenServiceManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOpenServiceManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpenServiceManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOpenServiceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InstallService(pwzServiceUrl: CPointer<*>?, ppService: CPointer<*>?): Int = checkHresult(abiIOpenServiceManager_3(ptr, pwzServiceUrl, ppService))
    fun InstallService(pwzServiceUrl: CValuesRef<*>?, ppService: CValuesRef<*>?): Int = memScoped { InstallService(pwzServiceUrl?.getPointer(this), ppService?.getPointer(this)) }
    fun UninstallService(pService: CPointer<*>?): Int = checkHresult(abiIOpenServiceManager_4(ptr, pService))
    fun UninstallService(pService: CValuesRef<*>?): Int = memScoped { UninstallService(pService?.getPointer(this)) }
    fun GetServiceByID(pwzID: CPointer<*>?, ppService: CPointer<*>?): Int = checkHresult(abiIOpenServiceManager_5(ptr, pwzID, ppService))
    fun GetServiceByID(pwzID: CValuesRef<*>?, ppService: CValuesRef<*>?): Int = memScoped { GetServiceByID(pwzID?.getPointer(this), ppService?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5664125fu, 0x4e10u, 0x4e90u, 0x98e4e4513d955a14uL)
    }
}

interface IOpenServiceManagerImpl {
    fun InstallService(pwzServiceUrl: COpaquePointer?, ppService: COpaquePointer?): Int
    fun UninstallService(pService: COpaquePointer?): Int
    fun GetServiceByID(pwzID: COpaquePointer?, ppService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5664125fu, 0x4e10u, 0x4e90u, 0x98e4e4513d955a14uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5664125fu, 0x4e10u, 0x4e90u, 0x98e4e4513d955a14uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceManagerImpl).InstallService(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOpenServiceManagerImpl).UninstallService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOpenServiceManagerImpl).GetServiceByID(a0, a1) } },
            ))
        }
    }
}

open class IPeerFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6663f9d3u, 0xb482u, 0x11d1u, 0x89c600c04fb6bfc4uL)
    }
}

interface IPeerFactoryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6663f9d3u, 0xb482u, 0x11d1u, 0x89c600c04fb6bfc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6663f9d3u, 0xb482u, 0x11d1u, 0x89c600c04fb6bfc4uL)), listOf(
            ))
        }
    }
}

private fun abiIPersistHistory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPersistHistory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPersistHistory_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPersistHistory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPersistHistory(ptr: COpaquePointer) : windows.win32.system.com.IPersist(ptr) {
    fun LoadHistory(pStream: CPointer<*>?, pbc: CPointer<*>?): Int = checkHresult(abiIPersistHistory_4(ptr, pStream, pbc))
    fun LoadHistory(pStream: CValuesRef<*>?, pbc: CValuesRef<*>?): Int = memScoped { LoadHistory(pStream?.getPointer(this), pbc?.getPointer(this)) }
    fun SaveHistory(pStream: CPointer<*>?): Int = checkHresult(abiIPersistHistory_5(ptr, pStream))
    fun SaveHistory(pStream: CValuesRef<*>?): Int = memScoped { SaveHistory(pStream?.getPointer(this)) }
    fun SetPositionCookie(dwPositioncookie: UInt): Int = checkHresult(abiIPersistHistory_6(ptr, dwPositioncookie))
    fun GetPositionCookie(pdwPositioncookie: CPointer<*>?): Int = checkHresult(abiIPersistHistory_7(ptr, pdwPositioncookie))
    fun GetPositionCookie(pdwPositioncookie: CValuesRef<*>?): Int = memScoped { GetPositionCookie(pdwPositioncookie?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91a565c1u, 0xe38fu, 0x11d0u, 0x94bf00a0c9055cbfuL)
    }
}

interface IPersistHistoryImpl : windows.win32.system.com.IPersistImpl {
    fun LoadHistory(pStream: COpaquePointer?, pbc: COpaquePointer?): Int
    fun SaveHistory(pStream: COpaquePointer?): Int
    fun SetPositionCookie(dwPositioncookie: UInt): Int
    fun GetPositionCookie(pdwPositioncookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91a565c1u, 0xe38fu, 0x11d0u, 0x94bf00a0c9055cbfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91a565c1u, 0xe38fu, 0x11d0u, 0x94bf00a0c9055cbfuL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistHistoryImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistHistoryImpl).LoadHistory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistHistoryImpl).SaveHistory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPersistHistoryImpl).SetPositionCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistHistoryImpl).GetPositionCookie(a0) } },
            ))
        }
    }
}

private fun abiIPrintTaskRequestFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintTaskRequestFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePrintTaskRequest(pPrintTaskRequestHandler: CPointer<*>?): Int = checkHresult(abiIPrintTaskRequestFactory_3(ptr, pPrintTaskRequestHandler))
    fun CreatePrintTaskRequest(pPrintTaskRequestHandler: CValuesRef<*>?): Int = memScoped { CreatePrintTaskRequest(pPrintTaskRequestHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb516745u, 0x8c34u, 0x4f8bu, 0x9605684dcb144be5uL)
    }
}

interface IPrintTaskRequestFactoryImpl {
    fun CreatePrintTaskRequest(pPrintTaskRequestHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb516745u, 0x8c34u, 0x4f8bu, 0x9605684dcb144be5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb516745u, 0x8c34u, 0x4f8bu, 0x9605684dcb144be5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTaskRequestFactoryImpl).CreatePrintTaskRequest(a0) } },
            ))
        }
    }
}

private fun abiIPrintTaskRequestHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintTaskRequestHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandlePrintTaskRequest(pPrintTaskRequest: CPointer<*>?): Int = checkHresult(abiIPrintTaskRequestHandler_3(ptr, pPrintTaskRequest))
    fun HandlePrintTaskRequest(pPrintTaskRequest: CValuesRef<*>?): Int = memScoped { HandlePrintTaskRequest(pPrintTaskRequest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x191cd340u, 0xcf36u, 0x44ffu, 0xbd53d1b701799d9buL)
    }
}

interface IPrintTaskRequestHandlerImpl {
    fun HandlePrintTaskRequest(pPrintTaskRequest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x191cd340u, 0xcf36u, 0x44ffu, 0xbd53d1b701799d9buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x191cd340u, 0xcf36u, 0x44ffu, 0xbd53d1b701799d9buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTaskRequestHandlerImpl).HandlePrintTaskRequest(a0) } },
            ))
        }
    }
}

private fun abiIScrollableContextMenu_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIScrollableContextMenu_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IScrollableContextMenu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddItem(itemText: CPointer<*>?, cmdID: UInt): Int = checkHresult(abiIScrollableContextMenu_3(ptr, itemText, cmdID))
    fun AddItem(itemText: CValuesRef<*>?, cmdID: UInt): Int = memScoped { AddItem(itemText?.getPointer(this), cmdID) }
    fun ShowModal(x: Int, y: Int, cmdID: CPointer<*>?): Int = checkHresult(abiIScrollableContextMenu_4(ptr, x, y, cmdID))
    fun ShowModal(x: Int, y: Int, cmdID: CValuesRef<*>?): Int = memScoped { ShowModal(x, y, cmdID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510854u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IScrollableContextMenuImpl {
    fun AddItem(itemText: COpaquePointer?, cmdID: UInt): Int
    fun ShowModal(x: Int, y: Int, cmdID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510854u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510854u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IScrollableContextMenuImpl).AddItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IScrollableContextMenuImpl).ShowModal(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIScrollableContextMenu2_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScrollableContextMenu2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IScrollableContextMenu2(ptr: COpaquePointer) : IScrollableContextMenu(ptr) {
    fun AddSeparator(): Int = checkHresult(abiIScrollableContextMenu2_5(ptr))
    fun SetPlacement(scmp: Int): Int = checkHresult(abiIScrollableContextMenu2_6(ptr, scmp))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf77e9056u, 0x8674u, 0x4936u, 0x924c0e4a06fa634auL)
    }
}

interface IScrollableContextMenu2Impl : IScrollableContextMenuImpl {
    fun AddSeparator(): Int
    fun SetPlacement(scmp: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf77e9056u, 0x8674u, 0x4936u, 0x924c0e4a06fa634auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf77e9056u, 0x8674u, 0x4936u, 0x924c0e4a06fa634auL), guidOf(0x30510854u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IScrollableContextMenu2Impl).AddItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IScrollableContextMenu2Impl).ShowModal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScrollableContextMenu2Impl).AddSeparator() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IScrollableContextMenu2Impl).SetPlacement(a0) } },
            ))
        }
    }
}

private fun abiISniffStream_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISniffStream_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ISniffStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pStream: CPointer<*>?): Int = checkHresult(abiISniffStream_3(ptr, pStream))
    fun Init(pStream: CValuesRef<*>?): Int = memScoped { Init(pStream?.getPointer(this)) }
    fun Peek(pBuffer: CPointer<*>?, nBytes: UInt, pnBytesRead: CPointer<*>?): Int = checkHresult(abiISniffStream_4(ptr, pBuffer, nBytes, pnBytesRead))
    fun Peek(pBuffer: CValuesRef<*>?, nBytes: UInt, pnBytesRead: CValuesRef<*>?): Int = memScoped { Peek(pBuffer?.getPointer(this), nBytes, pnBytesRead?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef17940u, 0x30e0u, 0x11d0u, 0xb72400aa006c1a01uL)
    }
}

interface ISniffStreamImpl {
    fun Init(pStream: COpaquePointer?): Int
    fun Peek(pBuffer: COpaquePointer?, nBytes: UInt, pnBytesRead: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef17940u, 0x30e0u, 0x11d0u, 0xb72400aa006c1a01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ef17940u, 0x30e0u, 0x11d0u, 0xb72400aa006c1a01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISniffStreamImpl).Init(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISniffStreamImpl).Peek(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISurfacePresenterFlip_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISurfacePresenterFlip_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ISurfacePresenterFlip(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Present(): Int = checkHresult(abiISurfacePresenterFlip_3(ptr))
    fun GetBuffer(backBufferIndex: UInt, riid: CPointer<*>?, ppBuffer: CPointer<*>?): Int = checkHresult(abiISurfacePresenterFlip_4(ptr, backBufferIndex, riid, ppBuffer))
    fun GetBuffer(backBufferIndex: UInt, riid: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { GetBuffer(backBufferIndex, riid?.getPointer(this), ppBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510848u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ISurfacePresenterFlipImpl {
    fun Present(): Int
    fun GetBuffer(backBufferIndex: UInt, riid: COpaquePointer?, ppBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510848u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510848u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfacePresenterFlipImpl).Present() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISurfacePresenterFlipImpl).GetBuffer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISurfacePresenterFlip2_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISurfacePresenterFlip2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetRotation(dxgiRotation: Int): Int = checkHresult(abiISurfacePresenterFlip2_3(ptr, dxgiRotation))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510865u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ISurfacePresenterFlip2Impl {
    fun SetRotation(dxgiRotation: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510865u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510865u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISurfacePresenterFlip2Impl).SetRotation(a0) } },
            ))
        }
    }
}

private fun abiISurfacePresenterFlipBuffer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISurfacePresenterFlipBuffer_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISurfacePresenterFlipBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginDraw(riid: CPointer<*>?, ppBuffer: CPointer<*>?): Int = checkHresult(abiISurfacePresenterFlipBuffer_3(ptr, riid, ppBuffer))
    fun BeginDraw(riid: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { BeginDraw(riid?.getPointer(this), ppBuffer?.getPointer(this)) }
    fun EndDraw(): Int = checkHresult(abiISurfacePresenterFlipBuffer_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe43f4a08u, 0x8bbcu, 0x4665u, 0xac92c55ce61fd7e7uL)
    }
}

interface ISurfacePresenterFlipBufferImpl {
    fun BeginDraw(riid: COpaquePointer?, ppBuffer: COpaquePointer?): Int
    fun EndDraw(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe43f4a08u, 0x8bbcu, 0x4665u, 0xac92c55ce61fd7e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe43f4a08u, 0x8bbcu, 0x4665u, 0xac92c55ce61fd7e7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISurfacePresenterFlipBufferImpl).BeginDraw(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISurfacePresenterFlipBufferImpl).EndDraw() } },
            ))
        }
    }
}

private fun abiITargetContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetContainer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetContainer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFrameUrl(ppszFrameSrc: CPointer<*>?): Int = checkHresult(abiITargetContainer_3(ptr, ppszFrameSrc))
    fun GetFrameUrl(ppszFrameSrc: CValuesRef<*>?): Int = memScoped { GetFrameUrl(ppszFrameSrc?.getPointer(this)) }
    fun GetFramesContainer(ppContainer: CPointer<*>?): Int = checkHresult(abiITargetContainer_4(ptr, ppContainer))
    fun GetFramesContainer(ppContainer: CValuesRef<*>?): Int = memScoped { GetFramesContainer(ppContainer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7847ec01u, 0x2becu, 0x11d0u, 0x82b400a0c90c29c5uL)
    }
}

interface ITargetContainerImpl {
    fun GetFrameUrl(ppszFrameSrc: COpaquePointer?): Int
    fun GetFramesContainer(ppContainer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7847ec01u, 0x2becu, 0x11d0u, 0x82b400a0c90c29c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7847ec01u, 0x2becu, 0x11d0u, 0x82b400a0c90c29c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetContainerImpl).GetFrameUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetContainerImpl).GetFramesContainer(a0) } },
            ))
        }
    }
}

private fun abiITargetEmbedding_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetEmbedding(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTargetFrame(ppTargetFrame: CPointer<*>?): Int = checkHresult(abiITargetEmbedding_3(ptr, ppTargetFrame))
    fun GetTargetFrame(ppTargetFrame: CValuesRef<*>?): Int = memScoped { GetTargetFrame(ppTargetFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548793c0u, 0x9e74u, 0x11cfu, 0x965500a0c9034923uL)
    }
}

interface ITargetEmbeddingImpl {
    fun GetTargetFrame(ppTargetFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548793c0u, 0x9e74u, 0x11cfu, 0x965500a0c9034923uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x548793c0u, 0x9e74u, 0x11cfu, 0x965500a0c9034923uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetEmbeddingImpl).GetTargetFrame(a0) } },
            ))
        }
    }
}

private fun abiITargetFrame_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiITargetFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITargetFrame_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_12(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiITargetFrame_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetFrame_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITargetFrame_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetFrame(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFrameName(pszFrameName: CPointer<*>?): Int = checkHresult(abiITargetFrame_3(ptr, pszFrameName))
    fun SetFrameName(pszFrameName: CValuesRef<*>?): Int = memScoped { SetFrameName(pszFrameName?.getPointer(this)) }
    fun GetFrameName(ppszFrameName: CPointer<*>?): Int = checkHresult(abiITargetFrame_4(ptr, ppszFrameName))
    fun GetFrameName(ppszFrameName: CValuesRef<*>?): Int = memScoped { GetFrameName(ppszFrameName?.getPointer(this)) }
    fun GetParentFrame(ppunkParent: CPointer<*>?): Int = checkHresult(abiITargetFrame_5(ptr, ppunkParent))
    fun GetParentFrame(ppunkParent: CValuesRef<*>?): Int = memScoped { GetParentFrame(ppunkParent?.getPointer(this)) }
    fun FindFrame(pszTargetName: CPointer<*>?, ppunkContextFrame: CPointer<*>?, dwFlags: UInt, ppunkTargetFrame: CPointer<*>?): Int = checkHresult(abiITargetFrame_6(ptr, pszTargetName, ppunkContextFrame, dwFlags, ppunkTargetFrame))
    fun FindFrame(pszTargetName: CValuesRef<*>?, ppunkContextFrame: CValuesRef<*>?, dwFlags: UInt, ppunkTargetFrame: CValuesRef<*>?): Int = memScoped { FindFrame(pszTargetName?.getPointer(this), ppunkContextFrame?.getPointer(this), dwFlags, ppunkTargetFrame?.getPointer(this)) }
    fun SetFrameSrc(pszFrameSrc: CPointer<*>?): Int = checkHresult(abiITargetFrame_7(ptr, pszFrameSrc))
    fun SetFrameSrc(pszFrameSrc: CValuesRef<*>?): Int = memScoped { SetFrameSrc(pszFrameSrc?.getPointer(this)) }
    fun GetFrameSrc(ppszFrameSrc: CPointer<*>?): Int = checkHresult(abiITargetFrame_8(ptr, ppszFrameSrc))
    fun GetFrameSrc(ppszFrameSrc: CValuesRef<*>?): Int = memScoped { GetFrameSrc(ppszFrameSrc?.getPointer(this)) }
    fun GetFramesContainer(ppContainer: CPointer<*>?): Int = checkHresult(abiITargetFrame_9(ptr, ppContainer))
    fun GetFramesContainer(ppContainer: CValuesRef<*>?): Int = memScoped { GetFramesContainer(ppContainer?.getPointer(this)) }
    fun SetFrameOptions(dwFlags: UInt): Int = checkHresult(abiITargetFrame_10(ptr, dwFlags))
    fun GetFrameOptions(pdwFlags: CPointer<*>?): Int = checkHresult(abiITargetFrame_11(ptr, pdwFlags))
    fun GetFrameOptions(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFrameOptions(pdwFlags?.getPointer(this)) }
    fun SetFrameMargins(dwWidth: UInt, dwHeight: UInt): Int = checkHresult(abiITargetFrame_12(ptr, dwWidth, dwHeight))
    fun GetFrameMargins(pdwWidth: CPointer<*>?, pdwHeight: CPointer<*>?): Int = checkHresult(abiITargetFrame_13(ptr, pdwWidth, pdwHeight))
    fun GetFrameMargins(pdwWidth: CValuesRef<*>?, pdwHeight: CValuesRef<*>?): Int = memScoped { GetFrameMargins(pdwWidth?.getPointer(this), pdwHeight?.getPointer(this)) }
    fun RemoteNavigate(cLength: UInt, pulData: CPointer<*>?): Int = checkHresult(abiITargetFrame_14(ptr, cLength, pulData))
    fun RemoteNavigate(cLength: UInt, pulData: CValuesRef<*>?): Int = memScoped { RemoteNavigate(cLength, pulData?.getPointer(this)) }
    fun OnChildFrameActivate(pUnkChildFrame: CPointer<*>?): Int = checkHresult(abiITargetFrame_15(ptr, pUnkChildFrame))
    fun OnChildFrameActivate(pUnkChildFrame: CValuesRef<*>?): Int = memScoped { OnChildFrameActivate(pUnkChildFrame?.getPointer(this)) }
    fun OnChildFrameDeactivate(pUnkChildFrame: CPointer<*>?): Int = checkHresult(abiITargetFrame_16(ptr, pUnkChildFrame))
    fun OnChildFrameDeactivate(pUnkChildFrame: CValuesRef<*>?): Int = memScoped { OnChildFrameDeactivate(pUnkChildFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f78c80u, 0x5252u, 0x11cfu, 0x90fa00aa0042106euL)
    }
}

interface ITargetFrameImpl {
    fun SetFrameName(pszFrameName: COpaquePointer?): Int
    fun GetFrameName(ppszFrameName: COpaquePointer?): Int
    fun GetParentFrame(ppunkParent: COpaquePointer?): Int
    fun FindFrame(pszTargetName: COpaquePointer?, ppunkContextFrame: COpaquePointer?, dwFlags: UInt, ppunkTargetFrame: COpaquePointer?): Int
    fun SetFrameSrc(pszFrameSrc: COpaquePointer?): Int
    fun GetFrameSrc(ppszFrameSrc: COpaquePointer?): Int
    fun GetFramesContainer(ppContainer: COpaquePointer?): Int
    fun SetFrameOptions(dwFlags: UInt): Int
    fun GetFrameOptions(pdwFlags: COpaquePointer?): Int
    fun SetFrameMargins(dwWidth: UInt, dwHeight: UInt): Int
    fun GetFrameMargins(pdwWidth: COpaquePointer?, pdwHeight: COpaquePointer?): Int
    fun RemoteNavigate(cLength: UInt, pulData: COpaquePointer?): Int
    fun OnChildFrameActivate(pUnkChildFrame: COpaquePointer?): Int
    fun OnChildFrameDeactivate(pUnkChildFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f78c80u, 0x5252u, 0x11cfu, 0x90fa00aa0042106euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f78c80u, 0x5252u, 0x11cfu, 0x90fa00aa0042106euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).SetFrameName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetFrameName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetParentFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).FindFrame(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).SetFrameSrc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetFrameSrc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetFramesContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITargetFrameImpl).SetFrameOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetFrameOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ITargetFrameImpl).SetFrameMargins(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).GetFrameMargins(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).RemoteNavigate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).OnChildFrameActivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrameImpl).OnChildFrameDeactivate(a0) } },
            ))
        }
    }
}

private fun abiITargetFrame2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITargetFrame2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFrame2_11(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiITargetFrame2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetFrame2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITargetFrame2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITargetFrame2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFrameName(pszFrameName: CPointer<*>?): Int = checkHresult(abiITargetFrame2_3(ptr, pszFrameName))
    fun SetFrameName(pszFrameName: CValuesRef<*>?): Int = memScoped { SetFrameName(pszFrameName?.getPointer(this)) }
    fun GetFrameName(ppszFrameName: CPointer<*>?): Int = checkHresult(abiITargetFrame2_4(ptr, ppszFrameName))
    fun GetFrameName(ppszFrameName: CValuesRef<*>?): Int = memScoped { GetFrameName(ppszFrameName?.getPointer(this)) }
    fun GetParentFrame(ppunkParent: CPointer<*>?): Int = checkHresult(abiITargetFrame2_5(ptr, ppunkParent))
    fun GetParentFrame(ppunkParent: CValuesRef<*>?): Int = memScoped { GetParentFrame(ppunkParent?.getPointer(this)) }
    fun SetFrameSrc(pszFrameSrc: CPointer<*>?): Int = checkHresult(abiITargetFrame2_6(ptr, pszFrameSrc))
    fun SetFrameSrc(pszFrameSrc: CValuesRef<*>?): Int = memScoped { SetFrameSrc(pszFrameSrc?.getPointer(this)) }
    fun GetFrameSrc(ppszFrameSrc: CPointer<*>?): Int = checkHresult(abiITargetFrame2_7(ptr, ppszFrameSrc))
    fun GetFrameSrc(ppszFrameSrc: CValuesRef<*>?): Int = memScoped { GetFrameSrc(ppszFrameSrc?.getPointer(this)) }
    fun GetFramesContainer(ppContainer: CPointer<*>?): Int = checkHresult(abiITargetFrame2_8(ptr, ppContainer))
    fun GetFramesContainer(ppContainer: CValuesRef<*>?): Int = memScoped { GetFramesContainer(ppContainer?.getPointer(this)) }
    fun SetFrameOptions(dwFlags: UInt): Int = checkHresult(abiITargetFrame2_9(ptr, dwFlags))
    fun GetFrameOptions(pdwFlags: CPointer<*>?): Int = checkHresult(abiITargetFrame2_10(ptr, pdwFlags))
    fun GetFrameOptions(pdwFlags: CValuesRef<*>?): Int = memScoped { GetFrameOptions(pdwFlags?.getPointer(this)) }
    fun SetFrameMargins(dwWidth: UInt, dwHeight: UInt): Int = checkHresult(abiITargetFrame2_11(ptr, dwWidth, dwHeight))
    fun GetFrameMargins(pdwWidth: CPointer<*>?, pdwHeight: CPointer<*>?): Int = checkHresult(abiITargetFrame2_12(ptr, pdwWidth, pdwHeight))
    fun GetFrameMargins(pdwWidth: CValuesRef<*>?, pdwHeight: CValuesRef<*>?): Int = memScoped { GetFrameMargins(pdwWidth?.getPointer(this), pdwHeight?.getPointer(this)) }
    fun FindFrame(pszTargetName: CPointer<*>?, dwFlags: UInt, ppunkTargetFrame: CPointer<*>?): Int = checkHresult(abiITargetFrame2_13(ptr, pszTargetName, dwFlags, ppunkTargetFrame))
    fun FindFrame(pszTargetName: CValuesRef<*>?, dwFlags: UInt, ppunkTargetFrame: CValuesRef<*>?): Int = memScoped { FindFrame(pszTargetName?.getPointer(this), dwFlags, ppunkTargetFrame?.getPointer(this)) }
    fun GetTargetAlias(pszTargetName: CPointer<*>?, ppszTargetAlias: CPointer<*>?): Int = checkHresult(abiITargetFrame2_14(ptr, pszTargetName, ppszTargetAlias))
    fun GetTargetAlias(pszTargetName: CValuesRef<*>?, ppszTargetAlias: CValuesRef<*>?): Int = memScoped { GetTargetAlias(pszTargetName?.getPointer(this), ppszTargetAlias?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86d52e11u, 0x94a8u, 0x11d0u, 0x82af00c04fd5ae38uL)
    }
}

interface ITargetFrame2Impl {
    fun SetFrameName(pszFrameName: COpaquePointer?): Int
    fun GetFrameName(ppszFrameName: COpaquePointer?): Int
    fun GetParentFrame(ppunkParent: COpaquePointer?): Int
    fun SetFrameSrc(pszFrameSrc: COpaquePointer?): Int
    fun GetFrameSrc(ppszFrameSrc: COpaquePointer?): Int
    fun GetFramesContainer(ppContainer: COpaquePointer?): Int
    fun SetFrameOptions(dwFlags: UInt): Int
    fun GetFrameOptions(pdwFlags: COpaquePointer?): Int
    fun SetFrameMargins(dwWidth: UInt, dwHeight: UInt): Int
    fun GetFrameMargins(pdwWidth: COpaquePointer?, pdwHeight: COpaquePointer?): Int
    fun FindFrame(pszTargetName: COpaquePointer?, dwFlags: UInt, ppunkTargetFrame: COpaquePointer?): Int
    fun GetTargetAlias(pszTargetName: COpaquePointer?, ppszTargetAlias: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86d52e11u, 0x94a8u, 0x11d0u, 0x82af00c04fd5ae38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86d52e11u, 0x94a8u, 0x11d0u, 0x82af00c04fd5ae38uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).SetFrameName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetFrameName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetParentFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).SetFrameSrc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetFrameSrc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetFramesContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITargetFrame2Impl).SetFrameOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetFrameOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ITargetFrame2Impl).SetFrameMargins(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetFrameMargins(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).FindFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetFrame2Impl).GetTargetAlias(a0, a1) } },
            ))
        }
    }
}

private fun abiITargetFramePriv_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITargetFramePriv_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiITargetFramePriv_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFramePriv_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetFramePriv_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiITargetFramePriv_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ITargetFramePriv(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFrameDownwards(pszTargetName: CPointer<*>?, dwFlags: UInt, ppunkTargetFrame: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_3(ptr, pszTargetName, dwFlags, ppunkTargetFrame))
    fun FindFrameDownwards(pszTargetName: CValuesRef<*>?, dwFlags: UInt, ppunkTargetFrame: CValuesRef<*>?): Int = memScoped { FindFrameDownwards(pszTargetName?.getPointer(this), dwFlags, ppunkTargetFrame?.getPointer(this)) }
    fun FindFrameInContext(pszTargetName: CPointer<*>?, punkContextFrame: CPointer<*>?, dwFlags: UInt, ppunkTargetFrame: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_4(ptr, pszTargetName, punkContextFrame, dwFlags, ppunkTargetFrame))
    fun FindFrameInContext(pszTargetName: CValuesRef<*>?, punkContextFrame: CValuesRef<*>?, dwFlags: UInt, ppunkTargetFrame: CValuesRef<*>?): Int = memScoped { FindFrameInContext(pszTargetName?.getPointer(this), punkContextFrame?.getPointer(this), dwFlags, ppunkTargetFrame?.getPointer(this)) }
    fun OnChildFrameActivate(pUnkChildFrame: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_5(ptr, pUnkChildFrame))
    fun OnChildFrameActivate(pUnkChildFrame: CValuesRef<*>?): Int = memScoped { OnChildFrameActivate(pUnkChildFrame?.getPointer(this)) }
    fun OnChildFrameDeactivate(pUnkChildFrame: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_6(ptr, pUnkChildFrame))
    fun OnChildFrameDeactivate(pUnkChildFrame: CValuesRef<*>?): Int = memScoped { OnChildFrameDeactivate(pUnkChildFrame?.getPointer(this)) }
    fun NavigateHack(grfHLNF: UInt, pbc: CPointer<*>?, pibsc: CPointer<*>?, pszTargetName: CPointer<*>?, pszUrl: CPointer<*>?, pszLocation: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_7(ptr, grfHLNF, pbc, pibsc, pszTargetName, pszUrl, pszLocation))
    fun NavigateHack(grfHLNF: UInt, pbc: CValuesRef<*>?, pibsc: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pszUrl: CValuesRef<*>?, pszLocation: CValuesRef<*>?): Int = memScoped { NavigateHack(grfHLNF, pbc?.getPointer(this), pibsc?.getPointer(this), pszTargetName?.getPointer(this), pszUrl?.getPointer(this), pszLocation?.getPointer(this)) }
    fun FindBrowserByIndex(dwID: UInt, ppunkBrowser: CPointer<*>?): Int = checkHresult(abiITargetFramePriv_8(ptr, dwID, ppunkBrowser))
    fun FindBrowserByIndex(dwID: UInt, ppunkBrowser: CValuesRef<*>?): Int = memScoped { FindBrowserByIndex(dwID, ppunkBrowser?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9216e421u, 0x2bf5u, 0x11d0u, 0x82b400a0c90c29c5uL)
    }
}

interface ITargetFramePrivImpl {
    fun FindFrameDownwards(pszTargetName: COpaquePointer?, dwFlags: UInt, ppunkTargetFrame: COpaquePointer?): Int
    fun FindFrameInContext(pszTargetName: COpaquePointer?, punkContextFrame: COpaquePointer?, dwFlags: UInt, ppunkTargetFrame: COpaquePointer?): Int
    fun OnChildFrameActivate(pUnkChildFrame: COpaquePointer?): Int
    fun OnChildFrameDeactivate(pUnkChildFrame: COpaquePointer?): Int
    fun NavigateHack(grfHLNF: UInt, pbc: COpaquePointer?, pibsc: COpaquePointer?, pszTargetName: COpaquePointer?, pszUrl: COpaquePointer?, pszLocation: COpaquePointer?): Int
    fun FindBrowserByIndex(dwID: UInt, ppunkBrowser: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9216e421u, 0x2bf5u, 0x11d0u, 0x82b400a0c90c29c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9216e421u, 0x2bf5u, 0x11d0u, 0x82b400a0c90c29c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).FindFrameDownwards(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).FindFrameInContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).OnChildFrameActivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).OnChildFrameDeactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).NavigateHack(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITargetFramePrivImpl).FindBrowserByIndex(a0, a1) } },
            ))
        }
    }
}

private fun abiITargetFramePriv2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

open class ITargetFramePriv2(ptr: COpaquePointer) : ITargetFramePriv(ptr) {
    fun AggregatedNavigation2(grfHLNF: UInt, pbc: CPointer<*>?, pibsc: CPointer<*>?, pszTargetName: CPointer<*>?, pUri: CPointer<*>?, pszLocation: CPointer<*>?): Int = checkHresult(abiITargetFramePriv2_9(ptr, grfHLNF, pbc, pibsc, pszTargetName, pUri, pszLocation))
    fun AggregatedNavigation2(grfHLNF: UInt, pbc: CValuesRef<*>?, pibsc: CValuesRef<*>?, pszTargetName: CValuesRef<*>?, pUri: CValuesRef<*>?, pszLocation: CValuesRef<*>?): Int = memScoped { AggregatedNavigation2(grfHLNF, pbc?.getPointer(this), pibsc?.getPointer(this), pszTargetName?.getPointer(this), pUri?.getPointer(this), pszLocation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2c867e6u, 0x69d6u, 0x46f2u, 0xa611ded9a4bd7fefuL)
    }
}

interface ITargetFramePriv2Impl : ITargetFramePrivImpl {
    fun AggregatedNavigation2(grfHLNF: UInt, pbc: COpaquePointer?, pibsc: COpaquePointer?, pszTargetName: COpaquePointer?, pUri: COpaquePointer?, pszLocation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2c867e6u, 0x69d6u, 0x46f2u, 0xa611ded9a4bd7fefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2c867e6u, 0x69d6u, 0x46f2u, 0xa611ded9a4bd7fefuL), guidOf(0x9216e421u, 0x2bf5u, 0x11d0u, 0x82b400a0c90c29c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).FindFrameDownwards(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).FindFrameInContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).OnChildFrameActivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).OnChildFrameDeactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).NavigateHack(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).FindBrowserByIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITargetFramePriv2Impl).AggregatedNavigation2(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiITargetNotify_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITargetNotify_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCreate(pUnkDestination: CPointer<*>?, cbCookie: UInt): Int = checkHresult(abiITargetNotify_3(ptr, pUnkDestination, cbCookie))
    fun OnCreate(pUnkDestination: CValuesRef<*>?, cbCookie: UInt): Int = memScoped { OnCreate(pUnkDestination?.getPointer(this), cbCookie) }
    fun OnReuse(pUnkDestination: CPointer<*>?): Int = checkHresult(abiITargetNotify_4(ptr, pUnkDestination))
    fun OnReuse(pUnkDestination: CValuesRef<*>?): Int = memScoped { OnReuse(pUnkDestination?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x863a99a0u, 0x21bcu, 0x11d0u, 0x82b400a0c90c29c5uL)
    }
}

interface ITargetNotifyImpl {
    fun OnCreate(pUnkDestination: COpaquePointer?, cbCookie: UInt): Int
    fun OnReuse(pUnkDestination: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x863a99a0u, 0x21bcu, 0x11d0u, 0x82b400a0c90c29c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x863a99a0u, 0x21bcu, 0x11d0u, 0x82b400a0c90c29c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITargetNotifyImpl).OnCreate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetNotifyImpl).OnReuse(a0) } },
            ))
        }
    }
}

private fun abiITargetNotify2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetNotify2(ptr: COpaquePointer) : ITargetNotify(ptr) {
    fun GetOptionString(pbstrOptions: CPointer<*>?): Int = checkHresult(abiITargetNotify2_5(ptr, pbstrOptions))
    fun GetOptionString(pbstrOptions: CValuesRef<*>?): Int = memScoped { GetOptionString(pbstrOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6b1u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITargetNotify2Impl : ITargetNotifyImpl {
    fun GetOptionString(pbstrOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f6b1u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f6b1u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x863a99a0u, 0x21bcu, 0x11d0u, 0x82b400a0c90c29c5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITargetNotify2Impl).OnCreate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetNotify2Impl).OnReuse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetNotify2Impl).GetOptionString(a0) } },
            ))
        }
    }
}

private fun abiITimer_3(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a3.toInt(), address(a4), address(a5)) }

private fun abiITimer_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimer_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITimer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Advise(vtimeMin: CValue<windows.win32.system.variant.VARIANT>, vtimeMax: CValue<windows.win32.system.variant.VARIANT>, vtimeInterval: CValue<windows.win32.system.variant.VARIANT>, dwFlags: UInt, pTimerSink: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiITimer_3(ptr, vtimeMin, vtimeMax, vtimeInterval, dwFlags, pTimerSink, pdwCookie))
    fun Advise(vtimeMin: CValue<windows.win32.system.variant.VARIANT>, vtimeMax: CValue<windows.win32.system.variant.VARIANT>, vtimeInterval: CValue<windows.win32.system.variant.VARIANT>, dwFlags: UInt, pTimerSink: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { Advise(vtimeMin, vtimeMax, vtimeInterval, dwFlags, pTimerSink?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun Unadvise(dwCookie: UInt): Int = checkHresult(abiITimer_4(ptr, dwCookie))
    fun Freeze(fFreeze: Int): Int = checkHresult(abiITimer_5(ptr, fFreeze))
    fun GetTime(pvtime: CPointer<*>?): Int = checkHresult(abiITimer_6(ptr, pvtime))
    fun GetTime(pvtime: CValuesRef<*>?): Int = memScoped { GetTime(pvtime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f360u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITimerImpl {
    fun Unadvise(dwCookie: UInt): Int
    fun Freeze(fFreeze: Int): Int
    fun GetTime(pvtime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f360u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f360u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITimerImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITimerImpl).Freeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimerImpl).GetTime(a0) } },
            ))
        }
    }
}

private fun abiITimerEx_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ITimerEx(ptr: COpaquePointer) : ITimer(ptr) {
    fun SetMode(dwMode: UInt): Int = checkHresult(abiITimerEx_7(ptr, dwMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510414u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITimerExImpl : ITimerImpl {
    fun SetMode(dwMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510414u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510414u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL), guidOf(0x3050f360u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITimerExImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITimerExImpl).Freeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITimerExImpl).GetTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITimerExImpl).SetMode(a0) } },
            ))
        }
    }
}

private fun abiITimerService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITimerService_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITimerService_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITimerService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTimer(pReferenceTimer: CPointer<*>?, ppNewTimer: CPointer<*>?): Int = checkHresult(abiITimerService_3(ptr, pReferenceTimer, ppNewTimer))
    fun CreateTimer(pReferenceTimer: CValuesRef<*>?, ppNewTimer: CValuesRef<*>?): Int = memScoped { CreateTimer(pReferenceTimer?.getPointer(this), ppNewTimer?.getPointer(this)) }
    fun GetNamedTimer(rguidName: CPointer<*>?, ppTimer: CPointer<*>?): Int = checkHresult(abiITimerService_4(ptr, rguidName, ppTimer))
    fun GetNamedTimer(rguidName: CValuesRef<*>?, ppTimer: CValuesRef<*>?): Int = memScoped { GetNamedTimer(rguidName?.getPointer(this), ppTimer?.getPointer(this)) }
    fun SetNamedTimerReference(rguidName: CPointer<*>?, pReferenceTimer: CPointer<*>?): Int = checkHresult(abiITimerService_5(ptr, rguidName, pReferenceTimer))
    fun SetNamedTimerReference(rguidName: CValuesRef<*>?, pReferenceTimer: CValuesRef<*>?): Int = memScoped { SetNamedTimerReference(rguidName?.getPointer(this), pReferenceTimer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f35fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITimerServiceImpl {
    fun CreateTimer(pReferenceTimer: COpaquePointer?, ppNewTimer: COpaquePointer?): Int
    fun GetNamedTimer(rguidName: COpaquePointer?, ppTimer: COpaquePointer?): Int
    fun SetNamedTimerReference(rguidName: COpaquePointer?, pReferenceTimer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f35fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f35fu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITimerServiceImpl).CreateTimer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITimerServiceImpl).GetNamedTimer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITimerServiceImpl).SetNamedTimerReference(a0, a1) } },
            ))
        }
    }
}

private fun abiITimerSink_3(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ITimerSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTimer(vtimeAdvise: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiITimerSink_3(ptr, vtimeAdvise))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f361u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITimerSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3050f361u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3050f361u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                null,
            ))
        }
    }
}

private fun abiITridentTouchInput_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

open class ITridentTouchInput(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPointerMessage(msg: UInt, wParam: ULong, lParam: Long, pfAllowManipulations: CPointer<*>?): Int = checkHresult(abiITridentTouchInput_3(ptr, msg, wParam, lParam, pfAllowManipulations))
    fun OnPointerMessage(msg: UInt, wParam: ULong, lParam: Long, pfAllowManipulations: CValuesRef<*>?): Int = memScoped { OnPointerMessage(msg, wParam, lParam, pfAllowManipulations?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510850u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITridentTouchInputImpl {
    fun OnPointerMessage(msg: UInt, wParam: ULong, lParam: Long, pfAllowManipulations: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510850u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510850u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as ITridentTouchInputImpl).OnPointerMessage(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITridentTouchInputSite_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITridentTouchInputSite_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class ITridentTouchInputSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetManipulationMode(msTouchAction: Int): Int = checkHresult(abiITridentTouchInputSite_3(ptr, msTouchAction))
    fun ZoomToPoint(x: Int, y: Int): Int = checkHresult(abiITridentTouchInputSite_4(ptr, x, y))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510849u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface ITridentTouchInputSiteImpl {
    fun SetManipulationMode(msTouchAction: Int): Int
    fun ZoomToPoint(x: Int, y: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510849u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510849u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITridentTouchInputSiteImpl).SetManipulationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITridentTouchInputSiteImpl).ZoomToPoint(a0, a1) } },
            ))
        }
    }
}

open class IUrlHistoryNotify(ptr: COpaquePointer) : windows.win32.system.ole.IOleCommandTarget(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc40bec1u, 0xc493u, 0x11d0u, 0x831b00c04fd5ae38uL)
    }
}

interface IUrlHistoryNotifyImpl : windows.win32.system.ole.IOleCommandTargetImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc40bec1u, 0xc493u, 0x11d0u, 0x831b00c04fd5ae38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc40bec1u, 0xc493u, 0x11d0u, 0x831b00c04fd5ae38uL), guidOf(0xb722bccbu, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUrlHistoryNotifyImpl).QueryStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUrlHistoryNotifyImpl).Exec(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIUrlHistoryStg_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIUrlHistoryStg_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUrlHistoryStg_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUrlHistoryStg_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUrlHistoryStg_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUrlHistoryStg(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddUrl(pocsUrl: CPointer<*>?, pocsTitle: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIUrlHistoryStg_3(ptr, pocsUrl, pocsTitle, dwFlags))
    fun AddUrl(pocsUrl: CValuesRef<*>?, pocsTitle: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddUrl(pocsUrl?.getPointer(this), pocsTitle?.getPointer(this), dwFlags) }
    fun DeleteUrl(pocsUrl: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIUrlHistoryStg_4(ptr, pocsUrl, dwFlags))
    fun DeleteUrl(pocsUrl: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DeleteUrl(pocsUrl?.getPointer(this), dwFlags) }
    fun QueryUrl(pocsUrl: CPointer<*>?, dwFlags: UInt, lpSTATURL: CPointer<*>?): Int = checkHresult(abiIUrlHistoryStg_5(ptr, pocsUrl, dwFlags, lpSTATURL))
    fun QueryUrl(pocsUrl: CValuesRef<*>?, dwFlags: UInt, lpSTATURL: CValuesRef<*>?): Int = memScoped { QueryUrl(pocsUrl?.getPointer(this), dwFlags, lpSTATURL?.getPointer(this)) }
    fun BindToObject(pocsUrl: CPointer<*>?, riid: CPointer<*>?, ppvOut: CPointer<*>?): Int = checkHresult(abiIUrlHistoryStg_6(ptr, pocsUrl, riid, ppvOut))
    fun BindToObject(pocsUrl: CValuesRef<*>?, riid: CValuesRef<*>?, ppvOut: CValuesRef<*>?): Int = memScoped { BindToObject(pocsUrl?.getPointer(this), riid?.getPointer(this), ppvOut?.getPointer(this)) }
    fun EnumUrls(ppEnum: CPointer<*>?): Int = checkHresult(abiIUrlHistoryStg_7(ptr, ppEnum))
    fun EnumUrls(ppEnum: CValuesRef<*>?): Int = memScoped { EnumUrls(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c374a41u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)
    }
}

interface IUrlHistoryStgImpl {
    fun AddUrl(pocsUrl: COpaquePointer?, pocsTitle: COpaquePointer?, dwFlags: UInt): Int
    fun DeleteUrl(pocsUrl: COpaquePointer?, dwFlags: UInt): Int
    fun QueryUrl(pocsUrl: COpaquePointer?, dwFlags: UInt, lpSTATURL: COpaquePointer?): Int
    fun BindToObject(pocsUrl: COpaquePointer?, riid: COpaquePointer?, ppvOut: COpaquePointer?): Int
    fun EnumUrls(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c374a41u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c374a41u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUrlHistoryStgImpl).AddUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUrlHistoryStgImpl).DeleteUrl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStgImpl).QueryUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStgImpl).BindToObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStgImpl).EnumUrls(a0) } },
            ))
        }
    }
}

private fun abiIUrlHistoryStg2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4), address(a5))

private fun abiIUrlHistoryStg2_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUrlHistoryStg2(ptr: COpaquePointer) : IUrlHistoryStg(ptr) {
    fun AddUrlAndNotify(pocsUrl: CPointer<*>?, pocsTitle: CPointer<*>?, dwFlags: UInt, fWriteHistory: Int, poctNotify: CPointer<*>?, punkISFolder: CPointer<*>?): Int = checkHresult(abiIUrlHistoryStg2_8(ptr, pocsUrl, pocsTitle, dwFlags, fWriteHistory, poctNotify, punkISFolder))
    fun AddUrlAndNotify(pocsUrl: CValuesRef<*>?, pocsTitle: CValuesRef<*>?, dwFlags: UInt, fWriteHistory: Int, poctNotify: CValuesRef<*>?, punkISFolder: CValuesRef<*>?): Int = memScoped { AddUrlAndNotify(pocsUrl?.getPointer(this), pocsTitle?.getPointer(this), dwFlags, fWriteHistory, poctNotify?.getPointer(this), punkISFolder?.getPointer(this)) }
    fun ClearHistory(): Int = checkHresult(abiIUrlHistoryStg2_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafa0dc11u, 0xc313u, 0x11d0u, 0x831a00c04fd5ae38uL)
    }
}

interface IUrlHistoryStg2Impl : IUrlHistoryStgImpl {
    fun AddUrlAndNotify(pocsUrl: COpaquePointer?, pocsTitle: COpaquePointer?, dwFlags: UInt, fWriteHistory: Int, poctNotify: COpaquePointer?, punkISFolder: COpaquePointer?): Int
    fun ClearHistory(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafa0dc11u, 0xc313u, 0x11d0u, 0x831a00c04fd5ae38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xafa0dc11u, 0xc313u, 0x11d0u, 0x831a00c04fd5ae38uL), guidOf(0x3c374a41u, 0xbae4u, 0x11cfu, 0xbf7d00aa006946eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUrlHistoryStg2Impl).AddUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUrlHistoryStg2Impl).DeleteUrl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStg2Impl).QueryUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStg2Impl).BindToObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStg2Impl).EnumUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStg2Impl).AddUrlAndNotify(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUrlHistoryStg2Impl).ClearHistory() } },
            ))
        }
    }
}

private fun abiIViewObjectPresentFlip_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIViewObjectPresentFlip_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewObjectPresentFlip_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IViewObjectPresentFlip(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifyRender(fRecreatePresenter: Int): Int = checkHresult(abiIViewObjectPresentFlip_3(ptr, fRecreatePresenter))
    fun RenderObjectToBitmap(pBitmap: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlip_4(ptr, pBitmap))
    fun RenderObjectToBitmap(pBitmap: CValuesRef<*>?): Int = memScoped { RenderObjectToBitmap(pBitmap?.getPointer(this)) }
    fun RenderObjectToSharedBuffer(pBuffer: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlip_5(ptr, pBuffer))
    fun RenderObjectToSharedBuffer(pBuffer: CValuesRef<*>?): Int = memScoped { RenderObjectToSharedBuffer(pBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510847u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IViewObjectPresentFlipImpl {
    fun NotifyRender(fRecreatePresenter: Int): Int
    fun RenderObjectToBitmap(pBitmap: COpaquePointer?): Int
    fun RenderObjectToSharedBuffer(pBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510847u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510847u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IViewObjectPresentFlipImpl).NotifyRender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipImpl).RenderObjectToBitmap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipImpl).RenderObjectToSharedBuffer(a0) } },
            ))
        }
    }
}

private fun abiIViewObjectPresentFlip2_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IViewObjectPresentFlip2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifyLeavingView(): Int = checkHresult(abiIViewObjectPresentFlip2_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510856u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IViewObjectPresentFlip2Impl {
    fun NotifyLeavingView(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510856u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510856u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlip2Impl).NotifyLeavingView() } },
            ))
        }
    }
}

private fun abiIViewObjectPresentFlipSite_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4, a5, address(a6))

private fun abiIViewObjectPresentFlipSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewObjectPresentFlipSite_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIViewObjectPresentFlipSite_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIViewObjectPresentFlipSite_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewObjectPresentFlipSite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewObjectPresentFlipSite_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIViewObjectPresentFlipSite_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IViewObjectPresentFlipSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSurfacePresenterFlip(pDevice: CPointer<*>?, width: UInt, height: UInt, backBufferCount: UInt, format: Int, mode: Int, ppSPFlip: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_3(ptr, pDevice, width, height, backBufferCount, format, mode, ppSPFlip))
    fun CreateSurfacePresenterFlip(pDevice: CValuesRef<*>?, width: UInt, height: UInt, backBufferCount: UInt, format: Int, mode: Int, ppSPFlip: CValuesRef<*>?): Int = memScoped { CreateSurfacePresenterFlip(pDevice?.getPointer(this), width, height, backBufferCount, format, mode, ppSPFlip?.getPointer(this)) }
    fun GetDeviceLuid(pLuid: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_4(ptr, pLuid))
    fun GetDeviceLuid(pLuid: CValuesRef<*>?): Int = memScoped { GetDeviceLuid(pLuid?.getPointer(this)) }
    fun EnterFullScreen(): Int = checkHresult(abiIViewObjectPresentFlipSite_5(ptr))
    fun ExitFullScreen(): Int = checkHresult(abiIViewObjectPresentFlipSite_6(ptr))
    fun IsFullScreen(pfFullScreen: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_7(ptr, pfFullScreen))
    fun IsFullScreen(pfFullScreen: CValuesRef<*>?): Int = memScoped { IsFullScreen(pfFullScreen?.getPointer(this)) }
    fun GetBoundingRect(pRect: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_8(ptr, pRect))
    fun GetBoundingRect(pRect: CValuesRef<*>?): Int = memScoped { GetBoundingRect(pRect?.getPointer(this)) }
    fun GetMetrics(pPos: CPointer<*>?, pSize: CPointer<*>?, pScaleX: CPointer<*>?, pScaleY: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_9(ptr, pPos, pSize, pScaleX, pScaleY))
    fun GetMetrics(pPos: CValuesRef<*>?, pSize: CValuesRef<*>?, pScaleX: CValuesRef<*>?, pScaleY: CValuesRef<*>?): Int = memScoped { GetMetrics(pPos?.getPointer(this), pSize?.getPointer(this), pScaleX?.getPointer(this), pScaleY?.getPointer(this)) }
    fun GetFullScreenSize(pSize: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite_10(ptr, pSize))
    fun GetFullScreenSize(pSize: CValuesRef<*>?): Int = memScoped { GetFullScreenSize(pSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510846u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)
    }
}

interface IViewObjectPresentFlipSiteImpl {
    fun CreateSurfacePresenterFlip(pDevice: COpaquePointer?, width: UInt, height: UInt, backBufferCount: UInt, format: Int, mode: Int, ppSPFlip: COpaquePointer?): Int
    fun GetDeviceLuid(pLuid: COpaquePointer?): Int
    fun EnterFullScreen(): Int
    fun ExitFullScreen(): Int
    fun IsFullScreen(pfFullScreen: COpaquePointer?): Int
    fun GetBoundingRect(pRect: COpaquePointer?): Int
    fun GetMetrics(pPos: COpaquePointer?, pSize: COpaquePointer?, pScaleX: COpaquePointer?, pScaleY: COpaquePointer?): Int
    fun GetFullScreenSize(pSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30510846u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30510846u, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).CreateSurfacePresenterFlip(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).GetDeviceLuid(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).EnterFullScreen() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).ExitFullScreen() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).IsFullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).GetBoundingRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).GetMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSiteImpl).GetFullScreenSize(a0) } },
            ))
        }
    }
}

private fun abiIViewObjectPresentFlipSite2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IViewObjectPresentFlipSite2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRotationForCurrentOutput(pDxgiRotation: CPointer<*>?): Int = checkHresult(abiIViewObjectPresentFlipSite2_3(ptr, pDxgiRotation))
    fun GetRotationForCurrentOutput(pDxgiRotation: CValuesRef<*>?): Int = memScoped { GetRotationForCurrentOutput(pDxgiRotation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaad0cbf1u, 0xe7fdu, 0x4f12u, 0x8902c78132a8e01duL)
    }
}

interface IViewObjectPresentFlipSite2Impl {
    fun GetRotationForCurrentOutput(pDxgiRotation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaad0cbf1u, 0xe7fdu, 0x4f12u, 0x8902c78132a8e01duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaad0cbf1u, 0xe7fdu, 0x4f12u, 0x8902c78132a8e01duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectPresentFlipSite2Impl).GetRotationForCurrentOutput(a0) } },
            ))
        }
    }
}

private fun abiIWebBrowserEventsService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebBrowserEventsService_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebBrowserEventsService_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebBrowserEventsService_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebBrowserEventsService_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWebBrowserEventsService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FireBeforeNavigate2Event(pfCancel: CPointer<*>?): Int = checkHresult(abiIWebBrowserEventsService_3(ptr, pfCancel))
    fun FireBeforeNavigate2Event(pfCancel: CValuesRef<*>?): Int = memScoped { FireBeforeNavigate2Event(pfCancel?.getPointer(this)) }
    fun FireNavigateComplete2Event(): Int = checkHresult(abiIWebBrowserEventsService_4(ptr))
    fun FireDownloadBeginEvent(): Int = checkHresult(abiIWebBrowserEventsService_5(ptr))
    fun FireDownloadCompleteEvent(): Int = checkHresult(abiIWebBrowserEventsService_6(ptr))
    fun FireDocumentCompleteEvent(): Int = checkHresult(abiIWebBrowserEventsService_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54a8f188u, 0x9ebdu, 0x4795u, 0xad169b4945119636uL)
    }
}

interface IWebBrowserEventsServiceImpl {
    fun FireBeforeNavigate2Event(pfCancel: COpaquePointer?): Int
    fun FireNavigateComplete2Event(): Int
    fun FireDownloadBeginEvent(): Int
    fun FireDownloadCompleteEvent(): Int
    fun FireDocumentCompleteEvent(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54a8f188u, 0x9ebdu, 0x4795u, 0xad169b4945119636uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54a8f188u, 0x9ebdu, 0x4795u, 0xad169b4945119636uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsServiceImpl).FireBeforeNavigate2Event(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsServiceImpl).FireNavigateComplete2Event() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsServiceImpl).FireDownloadBeginEvent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsServiceImpl).FireDownloadCompleteEvent() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsServiceImpl).FireDocumentCompleteEvent() } },
            ))
        }
    }
}

private fun abiIWebBrowserEventsUrlService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWebBrowserEventsUrlService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUrlForEvents(pUrl: CPointer<*>?): Int = checkHresult(abiIWebBrowserEventsUrlService_3(ptr, pUrl))
    fun GetUrlForEvents(pUrl: CValuesRef<*>?): Int = memScoped { GetUrlForEvents(pUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87cc5d04u, 0xeafau, 0x4833u, 0x98208f986530cc00uL)
    }
}

interface IWebBrowserEventsUrlServiceImpl {
    fun GetUrlForEvents(pUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87cc5d04u, 0xeafau, 0x4833u, 0x98208f986530cc00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87cc5d04u, 0xeafau, 0x4833u, 0x98208f986530cc00uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebBrowserEventsUrlServiceImpl).GetUrlForEvents(a0) } },
            ))
        }
    }
}

val IntelliForms: CValue<GUID> get() = guidOf(0x613ab92eu, 0x16bfu, 0x11d2u, 0xbca500c04fd929dbuL)

val InternetExplorerManager: CValue<GUID> get() = guidOf(0xdf4fcc34u, 0x67au, 0x4e0au, 0x83524a1a5095346euL)

private fun abiIwfolders_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIwfolders_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIwfolders_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class Iwfolders(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun navigate(bstrUrl: CPointer<*>?, pbstrRetVal: CPointer<*>?): Int = checkHresult(abiIwfolders_7(ptr, bstrUrl, pbstrRetVal))
    fun navigate(bstrUrl: CValuesRef<*>?, pbstrRetVal: CValuesRef<*>?): Int = memScoped { navigate(bstrUrl?.getPointer(this), pbstrRetVal?.getPointer(this)) }
    fun navigateFrame(bstrUrl: CPointer<*>?, bstrTargetFrame: CPointer<*>?, pbstrRetVal: CPointer<*>?): Int = checkHresult(abiIwfolders_8(ptr, bstrUrl, bstrTargetFrame, pbstrRetVal))
    fun navigateFrame(bstrUrl: CValuesRef<*>?, bstrTargetFrame: CValuesRef<*>?, pbstrRetVal: CValuesRef<*>?): Int = memScoped { navigateFrame(bstrUrl?.getPointer(this), bstrTargetFrame?.getPointer(this), pbstrRetVal?.getPointer(this)) }
    fun navigateNoSite(bstrUrl: CPointer<*>?, bstrTargetFrame: CPointer<*>?, dwhwnd: UInt, pwb: CPointer<*>?): Int = checkHresult(abiIwfolders_9(ptr, bstrUrl, bstrTargetFrame, dwhwnd, pwb))
    fun navigateNoSite(bstrUrl: CValuesRef<*>?, bstrTargetFrame: CValuesRef<*>?, dwhwnd: UInt, pwb: CValuesRef<*>?): Int = memScoped { navigateNoSite(bstrUrl?.getPointer(this), bstrTargetFrame?.getPointer(this), dwhwnd, pwb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae31f98u, 0x1b81u, 0x11d2u, 0xa97a00c04f8ecb02uL)
    }
}

interface IwfoldersImpl : windows.win32.system.com.IDispatchImpl {
    fun navigate(bstrUrl: COpaquePointer?, pbstrRetVal: COpaquePointer?): Int
    fun navigateFrame(bstrUrl: COpaquePointer?, bstrTargetFrame: COpaquePointer?, pbstrRetVal: COpaquePointer?): Int
    fun navigateNoSite(bstrUrl: COpaquePointer?, bstrTargetFrame: COpaquePointer?, dwhwnd: UInt, pwb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae31f98u, 0x1b81u, 0x11d2u, 0xa97a00c04f8ecb02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbae31f98u, 0x1b81u, 0x11d2u, 0xa97a00c04f8ecb02uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).navigate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).navigateFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IwfoldersImpl).navigateNoSite(a0, a1, a2, a3) } },
            ))
        }
    }
}

typealias MEDIA_ACTIVITY_NOTIFY_TYPE = Int

const val MediaPlayback: Int = 0

const val MediaRecording: Int = 1

const val MediaCasting: Int = 2

class NAVIGATEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulTarget: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulURL: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulRefURL: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPostData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias NAVIGATEFRAME_FLAGS = Int

const val NAVIGATEFRAME_FL_RECORD: Int = 1

const val NAVIGATEFRAME_FL_POST: Int = 2

const val NAVIGATEFRAME_FL_NO_DOC_CACHE: Int = 4

const val NAVIGATEFRAME_FL_NO_IMAGE_CACHE: Int = 8

const val NAVIGATEFRAME_FL_AUTH_FAIL_CACHE_OK: Int = 16

const val NAVIGATEFRAME_FL_SENDING_FROM_FORM: Int = 32

const val NAVIGATEFRAME_FL_REALLY_SENDING_FROM_FORM: Int = 64

typealias OpenServiceActivityContentType = Int

const val ActivityContentNone: Int = -1

const val ActivityContentDocument: Int = 0

const val ActivityContentSelection: Int = 1

const val ActivityContentLink: Int = 2

const val ActivityContentCount: Int = 3

val OpenServiceActivityManager: CValue<GUID> get() = guidOf(0xc5efd803u, 0x50f8u, 0x43cdu, 0x9ab8aafc1394c9e0uL)

typealias OpenServiceErrors = Int

const val OS_E_NOTFOUND: Int = -2147287038

const val OS_E_NOTSUPPORTED: Int = -2147467231

const val OS_E_CANCELLED: Int = -2147471631

const val OS_E_GPDISABLED: Int = -1072886820

val OpenServiceManager: CValue<GUID> get() = guidOf(0x98870b6u, 0x39eau, 0x480bu, 0xb8b5dd0167c4db59uL)

val PeerFactory: CValue<GUID> get() = guidOf(0x3050f4cfu, 0x98b5u, 0x11cfu, 0xbb8200aa00bdce0buL)

typealias SCROLLABLECONTEXTMENU_PLACEMENT = Int

const val SCMP_TOP: Int = 0

const val SCMP_BOTTOM: Int = 1

const val SCMP_LEFT: Int = 2

const val SCMP_RIGHT: Int = 3

const val SCMP_FULL: Int = 4

class STATURL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwcsUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwcsTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val ftLastVisited: platform.windows.FILETIME get() = memberAt(24L)
    val ftLastUpdated: platform.windows.FILETIME get() = memberAt(32L)
    val ftExpires: platform.windows.FILETIME get() = memberAt(40L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

val wfolders: CValue<GUID> get() = guidOf(0xbae31f9au, 0x1b81u, 0x11d2u, 0xa97a00c04f8ecb02uL)

