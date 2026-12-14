@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.registry

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(83)

val HKEY_CLASSES_ROOT: COpaquePointer? get() = (-2147483648L).toCPointer()

val HKEY_CURRENT_USER: COpaquePointer? get() = (-2147483647L).toCPointer()

val HKEY_LOCAL_MACHINE: COpaquePointer? get() = (-2147483646L).toCPointer()

val HKEY_USERS: COpaquePointer? get() = (-2147483645L).toCPointer()

val HKEY_PERFORMANCE_DATA: COpaquePointer? get() = (-2147483644L).toCPointer()

val HKEY_PERFORMANCE_TEXT: COpaquePointer? get() = (-2147483568L).toCPointer()

val HKEY_PERFORMANCE_NLSTEXT: COpaquePointer? get() = (-2147483552L).toCPointer()

val HKEY_CURRENT_CONFIG: COpaquePointer? get() = (-2147483643L).toCPointer()

val HKEY_DYN_DATA: COpaquePointer? get() = (-2147483642L).toCPointer()

val HKEY_CURRENT_USER_LOCAL_SETTINGS: COpaquePointer? get() = (-2147483641L).toCPointer()

const val REG_PROCESS_APPKEY: UInt = 0x1u

const val REG_USE_CURRENT_SECURITY_CONTEXT: UInt = 0x2u

const val PROVIDER_KEEPS_VALUE_LENGTH: UInt = 0x1u

const val REG_MUI_STRING_TRUNCATE: UInt = 0x1u

const val REG_SECURE_CONNECTION: UInt = 0x1u

const val REG_ALLOW_TRANSPORT_FALLBACK: UInt = 0x2u

const val REG_ALLOW_UNSECURE_CONNECTION: UInt = 0x4u

const val REGSTR_KEY_CLASS: String = "Class"

const val REGSTR_KEY_CONFIG: String = "Config"

const val REGSTR_KEY_ENUM: String = "Enum"

const val REGSTR_KEY_ROOTENUM: String = "Root"

const val REGSTR_KEY_BIOSENUM: String = "BIOS"

const val REGSTR_KEY_ACPIENUM: String = "ACPI"

const val REGSTR_KEY_PCMCIAENUM: String = "PCMCIA"

const val REGSTR_KEY_PCIENUM: String = "PCI"

const val REGSTR_KEY_VPOWERDENUM: String = "VPOWERD"

const val REGSTR_KEY_ISAENUM: String = "ISAPnP"

const val REGSTR_KEY_EISAENUM: String = "EISA"

const val REGSTR_KEY_LOGCONFIG: String = "LogConfig"

const val REGSTR_KEY_SYSTEMBOARD: String = "*PNP0C01"

const val REGSTR_KEY_APM: String = "*PNP0C05"

const val REGSTR_KEY_INIUPDATE: String = "IniUpdate"

const val REG_KEY_INSTDEV: String = "Installed"

const val REGSTR_KEY_DOSOPTCDROM: String = "CD-ROM"

const val REGSTR_KEY_DOSOPTMOUSE: String = "MOUSE"

const val REGSTR_KEY_KNOWNDOCKINGSTATES: String = "Hardware Profiles"

const val REGSTR_KEY_DEVICEPARAMETERS: String = "Device Parameters"

const val REGSTR_KEY_DRIVERPARAMETERS: String = "Driver Parameters"

const val REGSTR_DEFAULT_INSTANCE: String = "0000"

const val REGSTR_PATH_SETUP: String = "Software\\Microsoft\\Windows\\CurrentVersion"

const val REGSTR_PATH_DRIVERSIGN: String = "Software\\Microsoft\\Driver Signing"

const val REGSTR_PATH_NONDRIVERSIGN: String = "Software\\Microsoft\\Non-Driver Signing"

const val REGSTR_PATH_DRIVERSIGN_POLICY: String = "Software\\Policies\\Microsoft\\Windows NT\\Driver Signing"

const val REGSTR_PATH_NONDRIVERSIGN_POLICY: String = "Software\\Policies\\Microsoft\\Windows NT\\Non-Driver Signing"

const val REGSTR_PATH_PIFCONVERT: String = "Software\\Microsoft\\Windows\\CurrentVersion\\PIFConvert"

const val REGSTR_PATH_MSDOSOPTS: String = "Software\\Microsoft\\Windows\\CurrentVersion\\MS-DOSOptions"

const val REGSTR_PATH_NOSUGGMSDOS: String = "Software\\Microsoft\\Windows\\CurrentVersion\\NoMSDOSWarn"

const val REGSTR_PATH_NEWDOSBOX: String = "Software\\Microsoft\\Windows\\CurrentVersion\\MS-DOSSpecialConfig"

const val REGSTR_PATH_RUNONCE: String = "Software\\Microsoft\\Windows\\CurrentVersion\\RunOnce"

const val REGSTR_PATH_RUNONCEEX: String = "Software\\Microsoft\\Windows\\CurrentVersion\\RunOnceEx"

const val REGSTR_PATH_RUN: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Run"

const val REGSTR_PATH_RUNSERVICESONCE: String = "Software\\Microsoft\\Windows\\CurrentVersion\\RunServicesOnce"

const val REGSTR_PATH_RUNSERVICES: String = "Software\\Microsoft\\Windows\\CurrentVersion\\RunServices"

const val REGSTR_PATH_EXPLORER: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer"

const val REGSTR_PATH_PROPERTYSYSTEM: String = "Software\\Microsoft\\Windows\\CurrentVersion\\PropertySystem"

const val REGSTR_PATH_DETECT: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Detect"

const val REGSTR_PATH_APPPATHS: String = "Software\\Microsoft\\Windows\\CurrentVersion\\App Paths"

const val REGSTR_PATH_UNINSTALL: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Uninstall"

const val REGSTR_PATH_REALMODENET: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Network\\Real Mode Net"

const val REGSTR_PATH_NETEQUIV: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Network\\Equivalent"

const val REGSTR_PATH_CVNETWORK: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Network"

const val REGSTR_PATH_WMI_SECURITY: String = "System\\CurrentControlSet\\Control\\Wmi\\Security"

const val REGSTR_PATH_RELIABILITY: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Reliability"

const val REGSTR_PATH_RELIABILITY_POLICY: String = "Software\\Policies\\Microsoft\\Windows NT\\Reliability"

const val REGSTR_PATH_RELIABILITY_POLICY_SHUTDOWNREASONUI: String = "ShutdownReasonUI"

const val REGSTR_PATH_RELIABILITY_POLICY_SNAPSHOT: String = "Snapshot"

const val REGSTR_PATH_RELIABILITY_POLICY_REPORTSNAPSHOT: String = "ReportSnapshot"

const val REGSTR_PATH_REINSTALL: String = "SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Reinstall"

const val REGSTR_PATH_NT_CURRENTVERSION: String = "Software\\Microsoft\\Windows NT\\CurrentVersion"

const val REGSTR_PATH_VOLUMECACHE: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\VolumeCaches"

const val REGSTR_VAL_DISPLAY: String = "display"

const val REGSTR_PATH_IDCONFIGDB: String = "System\\CurrentControlSet\\Control\\IDConfigDB"

const val REGSTR_PATH_CRITICALDEVICEDATABASE: String = "System\\CurrentControlSet\\Control\\CriticalDeviceDatabase"

const val REGSTR_PATH_CLASS: String = "System\\CurrentControlSet\\Services\\Class"

const val REGSTR_PATH_DISPLAYSETTINGS: String = "Display\\Settings"

const val REGSTR_PATH_FONTS: String = "Display\\Fonts"

const val REGSTR_PATH_ENUM: String = "Enum"

const val REGSTR_PATH_ROOT: String = "Enum\\Root"

const val REGSTR_PATH_CURRENTCONTROLSET: String = "System\\CurrentControlSet"

const val REGSTR_PATH_SYSTEMENUM: String = "System\\CurrentControlSet\\Enum"

const val REGSTR_PATH_HWPROFILES: String = "System\\CurrentControlSet\\Hardware Profiles"

const val REGSTR_PATH_HWPROFILESCURRENT: String = "System\\CurrentControlSet\\Hardware Profiles\\Current"

const val REGSTR_PATH_CLASS_NT: String = "System\\CurrentControlSet\\Control\\Class"

const val REGSTR_PATH_PER_HW_ID_STORAGE: String = "Software\\Microsoft\\Windows NT\\CurrentVersion\\PerHwIdStorage"

const val REGSTR_PATH_DEVICE_CLASSES: String = "System\\CurrentControlSet\\Control\\DeviceClasses"

const val REGSTR_PATH_CODEVICEINSTALLERS: String = "System\\CurrentControlSet\\Control\\CoDeviceInstallers"

const val REGSTR_PATH_BUSINFORMATION: String = "System\\CurrentControlSet\\Control\\PnP\\BusInformation"

const val REGSTR_PATH_SERVICES: String = "System\\CurrentControlSet\\Services"

const val REGSTR_PATH_VXD: String = "System\\CurrentControlSet\\Services\\VxD"

const val REGSTR_PATH_IOS: String = "System\\CurrentControlSet\\Services\\VxD\\IOS"

const val REGSTR_PATH_VMM: String = "System\\CurrentControlSet\\Services\\VxD\\VMM"

const val REGSTR_PATH_VPOWERD: String = "System\\CurrentControlSet\\Services\\VxD\\VPOWERD"

const val REGSTR_PATH_VNETSUP: String = "System\\CurrentControlSet\\Services\\VxD\\VNETSUP"

const val REGSTR_PATH_NWREDIR: String = "System\\CurrentControlSet\\Services\\VxD\\NWREDIR"

const val REGSTR_PATH_NCPSERVER: String = "System\\CurrentControlSet\\Services\\NcpServer\\Parameters"

const val REGSTR_PATH_VCOMM: String = "System\\CurrentControlSet\\Services\\VxD\\VCOMM"

const val REGSTR_PATH_IOARB: String = "System\\CurrentControlSet\\Services\\Arbitrators\\IOArb"

const val REGSTR_PATH_ADDRARB: String = "System\\CurrentControlSet\\Services\\Arbitrators\\AddrArb"

const val REGSTR_PATH_DMAARB: String = "System\\CurrentControlSet\\Services\\Arbitrators\\DMAArb"

const val REGSTR_PATH_IRQARB: String = "System\\CurrentControlSet\\Services\\Arbitrators\\IRQArb"

const val REGSTR_PATH_CODEPAGE: String = "System\\CurrentControlSet\\Control\\Nls\\Codepage"

const val REGSTR_PATH_FILESYSTEM: String = "System\\CurrentControlSet\\Control\\FileSystem"

const val REGSTR_PATH_FILESYSTEM_NOVOLTRACK: String = "System\\CurrentControlSet\\Control\\FileSystem\\NoVolTrack"

const val REGSTR_PATH_CDFS: String = "System\\CurrentControlSet\\Control\\FileSystem\\CDFS"

const val REGSTR_PATH_WINBOOT: String = "System\\CurrentControlSet\\Control\\WinBoot"

const val REGSTR_PATH_INSTALLEDFILES: String = "System\\CurrentControlSet\\Control\\InstalledFiles"

const val REGSTR_PATH_VMM32FILES: String = "System\\CurrentControlSet\\Control\\VMM32Files"

const val REGSTR_MAX_VALUE_LENGTH: UInt = 0x100u

const val REGSTR_KEY_DEVICE_PROPERTIES: String = "Properties"

const val REGSTR_VAL_SERVICE: String = "Service"

const val REGSTR_VAL_CLASSGUID: String = "ClassGUID"

const val REGSTR_VAL_DISABLECOUNT: String = "DisableCount"

const val REGSTR_VAL_DOCKSTATE: String = "DockState"

const val REGSTR_VAL_DEVICE_INSTANCE: String = "DeviceInstance"

const val REGSTR_VAL_SYMBOLIC_LINK: String = "SymbolicLink"

const val REGSTR_VAL_DEFAULT: String = "Default"

const val REGSTR_VAL_LOWERFILTERS: String = "LowerFilters"

const val REGSTR_VAL_UPPERFILTERS: String = "UpperFilters"

const val REGSTR_VAL_LOCATION_INFORMATION: String = "LocationInformation"

const val REGSTR_VAL_UI_NUMBER: String = "UINumber"

const val REGSTR_VAL_UI_NUMBER_DESC_FORMAT: String = "UINumberDescFormat"

const val REGSTR_VAL_CAPABILITIES: String = "Capabilities"

const val REGSTR_VAL_ADDRESS: String = "Address"

const val REGSTR_VAL_DEVICE_TYPE: String = "DeviceType"

const val REGSTR_VAL_DEVICE_CHARACTERISTICS: String = "DeviceCharacteristics"

const val REGSTR_VAL_DEVICE_SECURITY_DESCRIPTOR: String = "Security"

const val REGSTR_VAL_DEVICE_EXCLUSIVE: String = "Exclusive"

const val REGSTR_VAL_RESOURCE_PICKER_TAGS: String = "ResourcePickerTags"

const val REGSTR_VAL_RESOURCE_PICKER_EXCEPTIONS: String = "ResourcePickerExceptions"

const val REGSTR_VAL_CUSTOM_PROPERTY_CACHE_DATE: String = "CustomPropertyCacheDate"

const val REGSTR_VAL_CUSTOM_PROPERTY_HW_ID_KEY: String = "CustomPropertyHwIdKey"

const val REGSTR_VAL_LAST_UPDATE_TIME: String = "LastUpdateTime"

const val REGSTR_VAL_CONTAINERID: String = "ContainerID"

const val REGSTR_VAL_EJECT_PRIORITY: String = "EjectPriority"

const val REGSTR_KEY_CONTROL: String = "Control"

const val REGSTR_VAL_ACTIVESERVICE: String = "ActiveService"

const val REGSTR_VAL_LINKED: String = "Linked"

const val REGSTR_VAL_PHYSICALDEVICEOBJECT: String = "PhysicalDeviceObject"

const val REGSTR_VAL_REMOVAL_POLICY: String = "RemovalPolicy"

const val REGSTR_KEY_FILTERS: String = "Filters"

const val REGSTR_VAL_LOWER_FILTER_DEFAULT_LEVEL: String = "LowerFilterDefaultLevel"

const val REGSTR_VAL_UPPER_FILTER_DEFAULT_LEVEL: String = "UpperFilterDefaultLevel"

const val REGSTR_KEY_LOWER_FILTER_LEVEL_DEFAULT: String = "*Lower"

const val REGSTR_KEY_UPPER_FILTER_LEVEL_DEFAULT: String = "*Upper"

const val REGSTR_VAL_LOWER_FILTER_LEVELS: String = "LowerFilterLevels"

const val REGSTR_VAL_UPPER_FILTER_LEVELS: String = "UpperFilterLevels"

const val REGSTR_VAL_CURRENT_VERSION: String = "CurrentVersion"

const val REGSTR_VAL_CURRENT_BUILD: String = "CurrentBuildNumber"

const val REGSTR_VAL_CURRENT_CSDVERSION: String = "CSDVersion"

const val REGSTR_VAL_CURRENT_TYPE: String = "CurrentType"

const val REGSTR_VAL_BITSPERPIXEL: String = "BitsPerPixel"

const val REGSTR_VAL_RESOLUTION: String = "Resolution"

const val REGSTR_VAL_DPILOGICALX: String = "DPILogicalX"

const val REGSTR_VAL_DPILOGICALY: String = "DPILogicalY"

const val REGSTR_VAL_DPIPHYSICALX: String = "DPIPhysicalX"

const val REGSTR_VAL_DPIPHYSICALY: String = "DPIPhysicalY"

const val REGSTR_VAL_REFRESHRATE: String = "RefreshRate"

const val REGSTR_VAL_DISPLAYFLAGS: String = "DisplayFlags"

const val REGSTR_PATH_CONTROLPANEL: String = "Control Panel"

const val REGSTR_PATH_CONTROLSFOLDER: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Controls Folder"

const val REGSTR_VAL_DOSCP: String = "OEMCP"

const val REGSTR_VAL_WINCP: String = "ACP"

const val REGSTR_VAL_DONTUSEMEM: String = "DontAllocLastMem"

const val REGSTR_VAL_SYSTEMROOT: String = "SystemRoot"

const val REGSTR_VAL_BOOTCOUNT: String = "BootCount"

const val REGSTR_VAL_REALNETSTART: String = "RealNetStart"

const val REGSTR_VAL_MEDIA: String = "MediaPath"

const val REGSTR_VAL_CONFIG: String = "ConfigPath"

const val REGSTR_VAL_DEVICEPATH: String = "DevicePath"

const val REGSTR_VAL_SRCPATH: String = "SourcePath"

const val REGSTR_VAL_DRIVERCACHEPATH: String = "DriverCachePath"

const val REGSTR_VAL_OLDWINDIR: String = "OldWinDir"

const val REGSTR_VAL_SETUPFLAGS: String = "SetupFlags"

const val REGSTR_VAL_REGOWNER: String = "RegisteredOwner"

const val REGSTR_VAL_REGORGANIZATION: String = "RegisteredOrganization"

const val REGSTR_VAL_LICENSINGINFO: String = "LicensingInfo"

const val REGSTR_VAL_OLDMSDOSVER: String = "OldMSDOSVer"

const val REGSTR_VAL_FIRSTINSTALLDATETIME: String = "FirstInstallDateTime"

const val REGSTR_VAL_INSTALLTYPE: String = "InstallType"

const val IT_COMPACT: UInt = 0x0u

const val IT_TYPICAL: UInt = 0x1u

const val IT_PORTABLE: UInt = 0x2u

const val IT_CUSTOM: UInt = 0x3u

const val REGSTR_VAL_WRAPPER: String = "Wrapper"

const val REGSTR_KEY_RUNHISTORY: String = "RunHistory"

const val REGSTR_VAL_LASTALIVEINTERVAL: String = "TimeStampInterval"

const val REGSTR_VAL_DIRTYSHUTDOWN: String = "DirtyShutdown"

const val REGSTR_VAL_DIRTYSHUTDOWNTIME: String = "DirtyShutdownTime"

const val REGSTR_VAL_BT: String = "6005BT"

const val REGSTR_VAL_LASTCOMPUTERNAME: String = "LastComputerName"

const val REGSTR_VAL_LASTALIVEBT: String = "LastAliveBT"

const val REGSTR_VAL_LASTALIVESTAMP: String = "LastAliveStamp"

const val REGSTR_VAL_LASTALIVESTAMPFORCED: String = "LastAliveStampForced"

const val REGSTR_VAL_LASTALIVESTAMPINTERVAL: String = "LastAliveStampInterval"

const val REGSTR_VAL_LASTALIVESTAMPPOLICYINTERVAL: String = "LastAliveStampPolicyInterval"

const val REGSTR_VAL_LASTALIVEUPTIME: String = "LastAliveUptime"

const val REGSTR_VAL_LASTALIVEPMPOLICY: String = "LastAlivePMPolicy"

const val REGSTR_VAL_REASONCODE: String = "ReasonCode"

const val REGSTR_VAL_COMMENT: String = "Comment"

const val REGSTR_VAL_SHUTDOWNREASON: String = "ShutdownReason"

const val REGSTR_VAL_SHUTDOWNREASON_CODE: String = "ShutdownReasonCode"

const val REGSTR_VAL_SHUTDOWNREASON_COMMENT: String = "ShutdownReasonComment"

const val REGSTR_VAL_SHUTDOWNREASON_PROCESS: String = "ShutdownReasonProcess"

const val REGSTR_VAL_SHUTDOWNREASON_USERNAME: String = "ShutdownReasonUserName"

const val REGSTR_VAL_SHOWREASONUI: String = "ShutdownReasonUI"

const val REGSTR_VAL_SHUTDOWN_IGNORE_PREDEFINED: String = "ShutdownIgnorePredefinedReasons"

const val REGSTR_VAL_SHUTDOWN_STATE_SNAPSHOT: String = "ShutdownStateSnapshot"

const val REGSTR_KEY_SETUP: String = "\\Setup"

const val REGSTR_VAL_BOOTDIR: String = "BootDir"

const val REGSTR_VAL_WINBOOTDIR: String = "WinbootDir"

const val REGSTR_VAL_WINDIR: String = "WinDir"

const val REGSTR_VAL_APPINSTPATH: String = "AppInstallPath"

const val REGSTR_KEY_EBDFILESLOCAL: String = "EBDFilesLocale"

const val REGSTR_KEY_EBDFILESKEYBOARD: String = "EBDFilesKeyboard"

const val REGSTR_KEY_EBDAUTOEXECBATLOCAL: String = "EBDAutoexecBatLocale"

const val REGSTR_KEY_EBDAUTOEXECBATKEYBOARD: String = "EBDAutoexecBatKeyboard"

const val REGSTR_KEY_EBDCONFIGSYSLOCAL: String = "EBDConfigSysLocale"

const val REGSTR_KEY_EBDCONFIGSYSKEYBOARD: String = "EBDConfigSysKeyboard"

const val REGSTR_VAL_POLICY: String = "Policy"

const val REGSTR_VAL_BEHAVIOR_ON_FAILED_VERIFY: String = "BehaviorOnFailedVerify"

const val DRIVERSIGN_NONE: UInt = 0x0u

const val DRIVERSIGN_WARNING: UInt = 0x1u

const val DRIVERSIGN_BLOCKING: UInt = 0x2u

const val REGSTR_VAL_MSDOSMODE: String = "MSDOSMode"

const val REGSTR_VAL_MSDOSMODEDISCARD: String = "Discard"

const val REGSTR_VAL_DOSOPTGLOBALFLAGS: String = "GlobalFlags"

const val DOSOPTGF_DEFCLEAN: Int = 1

const val REGSTR_VAL_DOSOPTFLAGS: String = "Flags"

const val REGSTR_VAL_OPTORDER: String = "Order"

const val REGSTR_VAL_CONFIGSYS: String = "Config.Sys"

const val REGSTR_VAL_AUTOEXEC: String = "Autoexec.Bat"

const val REGSTR_VAL_STDDOSOPTION: String = "StdOption"

const val REGSTR_VAL_DOSOPTTIP: String = "TipText"

const val DOSOPTF_DEFAULT: Int = 1

const val DOSOPTF_SUPPORTED: Int = 2

const val DOSOPTF_ALWAYSUSE: Int = 4

const val DOSOPTF_USESPMODE: Int = 8

const val DOSOPTF_PROVIDESUMB: Int = 16

const val DOSOPTF_NEEDSETUP: Int = 32

const val DOSOPTF_INDOSSTART: Int = 64

const val DOSOPTF_MULTIPLE: Int = 128

const val SUF_FIRSTTIME: Int = 1

const val SUF_EXPRESS: Int = 2

const val SUF_BATCHINF: Int = 4

const val SUF_CLEAN: Int = 8

const val SUF_INSETUP: Int = 16

const val SUF_NETSETUP: Int = 32

const val SUF_NETHDBOOT: Int = 64

const val SUF_NETRPLBOOT: Int = 128

const val SUF_SBSCOPYOK: Int = 256

const val REGSTR_VAL_DOSPAGER: String = "DOSPager"

const val REGSTR_VAL_VXDGROUPS: String = "VXDGroups"

const val REGSTR_VAL_VPOWERDFLAGS: String = "Flags"

const val VPDF_DISABLEPWRMGMT: UInt = 0x1u

const val VPDF_FORCEAPM10MODE: UInt = 0x2u

const val VPDF_SKIPINTELSLCHECK: UInt = 0x4u

const val VPDF_DISABLEPWRSTATUSPOLL: UInt = 0x8u

const val VPDF_DISABLERINGRESUME: UInt = 0x10u

const val VPDF_SHOWMULTIBATT: UInt = 0x20u

const val BIF_SHOWSIMILARDRIVERS: UInt = 0x1u

const val BIF_RAWDEVICENEEDSDRIVER: UInt = 0x2u

const val REGSTR_VAL_WORKGROUP: String = "Workgroup"

const val REGSTR_VAL_DIRECTHOST: String = "DirectHost"

const val REGSTR_VAL_FILESHARING: String = "FileSharing"

const val REGSTR_VAL_PRINTSHARING: String = "PrintSharing"

const val REGSTR_VAL_FIRSTNETDRIVE: String = "FirstNetworkDrive"

const val REGSTR_VAL_MAXCONNECTIONS: String = "MaxConnections"

const val REGSTR_VAL_APISUPPORT: String = "APISupport"

const val REGSTR_VAL_MAXRETRY: String = "MaxRetry"

const val REGSTR_VAL_MINRETRY: String = "MinRetry"

const val REGSTR_VAL_SUPPORTLFN: String = "SupportLFN"

const val REGSTR_VAL_SUPPORTBURST: String = "SupportBurst"

const val REGSTR_VAL_SUPPORTTUNNELLING: String = "SupportTunnelling"

const val REGSTR_VAL_FULLTRACE: String = "FullTrace"

const val REGSTR_VAL_READCACHING: String = "ReadCaching"

const val REGSTR_VAL_SHOWDOTS: String = "ShowDots"

const val REGSTR_VAL_GAPTIME: String = "GapTime"

const val REGSTR_VAL_SEARCHMODE: String = "SearchMode"

const val REGSTR_VAL_SHELLVERSION: String = "ShellVersion"

const val REGSTR_VAL_MAXLIP: String = "MaxLIP"

const val REGSTR_VAL_PRESERVECASE: String = "PreserveCase"

const val REGSTR_VAL_OPTIMIZESFN: String = "OptimizeSFN"

const val REGSTR_VAL_NCP_BROWSEMASTER: String = "BrowseMaster"

const val REGSTR_VAL_NCP_USEPEERBROWSING: String = "Use_PeerBrowsing"

const val REGSTR_VAL_NCP_USESAP: String = "Use_Sap"

const val REGSTR_VAL_PCCARD_POWER: String = "EnablePowerManagement"

const val REGSTR_VAL_WIN31FILESYSTEM: String = "Win31FileSystem"

const val REGSTR_VAL_PRESERVELONGNAMES: String = "PreserveLongNames"

const val REGSTR_VAL_DRIVEWRITEBEHIND: String = "DriveWriteBehind"

const val REGSTR_VAL_ASYNCFILECOMMIT: String = "AsyncFileCommit"

const val REGSTR_VAL_PATHCACHECOUNT: String = "PathCache"

const val REGSTR_VAL_NAMECACHECOUNT: String = "NameCache"

const val REGSTR_VAL_CONTIGFILEALLOC: String = "ContigFileAllocSize"

const val REGSTR_VAL_FREESPACERATIO: String = "FreeSpaceRatio"

const val REGSTR_VAL_VOLIDLETIMEOUT: String = "VolumeIdleTimeout"

const val REGSTR_VAL_BUFFIDLETIMEOUT: String = "BufferIdleTimeout"

const val REGSTR_VAL_BUFFAGETIMEOUT: String = "BufferAgeTimeout"

const val REGSTR_VAL_NAMENUMERICTAIL: String = "NameNumericTail"

const val REGSTR_VAL_READAHEADTHRESHOLD: String = "ReadAheadThreshold"

const val REGSTR_VAL_DOUBLEBUFFER: String = "DoubleBuffer"

const val REGSTR_VAL_SOFTCOMPATMODE: String = "SoftCompatMode"

const val REGSTR_VAL_DRIVESPINDOWN: String = "DriveSpinDown"

const val REGSTR_VAL_FORCEPMIO: String = "ForcePMIO"

const val REGSTR_VAL_FORCERMIO: String = "ForceRMIO"

const val REGSTR_VAL_LASTBOOTPMDRVS: String = "LastBootPMDrvs"

const val REGSTR_VAL_ACSPINDOWNPREVIOUS: String = "ACSpinDownPrevious"

const val REGSTR_VAL_BATSPINDOWNPREVIOUS: String = "BatSpinDownPrevious"

const val REGSTR_VAL_VIRTUALHDIRQ: String = "VirtualHDIRQ"

const val REGSTR_VAL_SRVNAMECACHECOUNT: String = "ServerNameCacheMax"

const val REGSTR_VAL_SRVNAMECACHE: String = "ServerNameCache"

const val REGSTR_VAL_SRVNAMECACHENETPROV: String = "ServerNameCacheNumNets"

const val REGSTR_VAL_AUTOMOUNT: String = "AutoMountDrives"

const val REGSTR_VAL_COMPRESSIONMETHOD: String = "CompressionAlgorithm"

const val REGSTR_VAL_COMPRESSIONTHRESHOLD: String = "CompressionThreshold"

const val REGSTR_VAL_ACDRIVESPINDOWN: String = "ACDriveSpinDown"

const val REGSTR_VAL_BATDRIVESPINDOWN: String = "BatDriveSpinDown"

const val REGSTR_VAL_CDCACHESIZE: String = "CacheSize"

const val REGSTR_VAL_CDPREFETCH: String = "Prefetch"

const val REGSTR_VAL_CDPREFETCHTAIL: String = "PrefetchTail"

const val REGSTR_VAL_CDRAWCACHE: String = "RawCache"

const val REGSTR_VAL_CDEXTERRORS: String = "ExtendedErrors"

const val REGSTR_VAL_CDSVDSENSE: String = "SVDSense"

const val REGSTR_VAL_CDSHOWVERSIONS: String = "ShowVersions"

const val REGSTR_VAL_CDCOMPATNAMES: String = "MSCDEXCompatNames"

const val REGSTR_VAL_CDNOREADAHEAD: String = "NoReadAhead"

const val REGSTR_VAL_SCSI: String = "SCSI\\"

const val REGSTR_VAL_ESDI: String = "ESDI\\"

const val REGSTR_VAL_FLOP: String = "FLOP\\"

const val REGSTR_VAL_DISK: String = "GenDisk"

const val REGSTR_VAL_CDROM: String = "GenCD"

const val REGSTR_VAL_TAPE: String = "TAPE"

const val REGSTR_VAL_SCANNER: String = "SCANNER"

const val REGSTR_VAL_FLOPPY: String = "FLOPPY"

const val REGSTR_VAL_SCSITID: String = "SCSITargetID"

const val REGSTR_VAL_SCSILUN: String = "SCSILUN"

const val REGSTR_VAL_REVLEVEL: String = "RevisionLevel"

const val REGSTR_VAL_PRODUCTID: String = "ProductId"

const val REGSTR_VAL_PRODUCTTYPE: String = "ProductType"

const val REGSTR_VAL_DEVTYPE: String = "DeviceType"

const val REGSTR_VAL_REMOVABLE: String = "Removable"

const val REGSTR_VAL_CURDRVLET: String = "CurrentDriveLetterAssignment"

const val REGSTR_VAL_USRDRVLET: String = "UserDriveLetterAssignment"

const val REGSTR_VAL_SYNCDATAXFER: String = "SyncDataXfer"

const val REGSTR_VAL_AUTOINSNOTE: String = "AutoInsertNotification"

const val REGSTR_VAL_DISCONNECT: String = "Disconnect"

const val REGSTR_VAL_INT13: String = "Int13"

const val REGSTR_VAL_PMODE_INT13: String = "PModeInt13"

const val REGSTR_VAL_USERSETTINGS: String = "AdapterSettings"

const val REGSTR_VAL_NOIDE: String = "NoIDE"

const val REGSTR_VAL_DISKCLASSNAME: String = "DiskDrive"

const val REGSTR_VAL_CDROMCLASSNAME: String = "CDROM"

const val REGSTR_VAL_FORCELOAD: String = "ForceLoadPD"

const val REGSTR_VAL_FORCEFIFO: String = "ForceFIFO"

const val REGSTR_VAL_FORCECL: String = "ForceChangeLine"

const val REGSTR_VAL_NOUSECLASS: String = "NoUseClass"

const val REGSTR_VAL_NOINSTALLCLASS: String = "NoInstallClass"

const val REGSTR_VAL_NODISPLAYCLASS: String = "NoDisplayClass"

const val REGSTR_VAL_SILENTINSTALL: String = "SilentInstall"

const val REGSTR_VAL_FSFILTERCLASS: String = "FSFilterClass"

const val REGSTR_KEY_PCMCIA_CLASS: String = "PCMCIA"

const val REGSTR_KEY_SCSI_CLASS: String = "SCSIAdapter"

const val REGSTR_KEY_PORTS_CLASS: String = "ports"

const val REGSTR_KEY_MEDIA_CLASS: String = "MEDIA"

const val REGSTR_KEY_DISPLAY_CLASS: String = "Display"

const val REGSTR_KEY_KEYBOARD_CLASS: String = "Keyboard"

const val REGSTR_KEY_MOUSE_CLASS: String = "Mouse"

const val REGSTR_KEY_MONITOR_CLASS: String = "Monitor"

const val REGSTR_KEY_MODEM_CLASS: String = "Modem"

const val REGSTR_VAL_PCMCIA_OPT: String = "Options"

const val PCMCIA_OPT_HAVE_SOCKET: Int = 1

const val PCMCIA_OPT_AUTOMEM: Int = 4

const val PCMCIA_OPT_NO_SOUND: Int = 8

const val PCMCIA_OPT_NO_AUDIO: Int = 16

const val PCMCIA_OPT_NO_APMREMOVE: Int = 32

const val REGSTR_VAL_PCMCIA_MEM: String = "Memory"

const val PCMCIA_DEF_MEMBEGIN: UInt = 0xc0000u

const val PCMCIA_DEF_MEMEND: UInt = 0xffffffu

const val PCMCIA_DEF_MEMLEN: UInt = 0x1000u

const val REGSTR_VAL_PCMCIA_ALLOC: String = "AllocMemWin"

const val REGSTR_VAL_PCMCIA_ATAD: String = "ATADelay"

const val REGSTR_VAL_PCMCIA_SIZ: String = "MinRegionSize"

const val PCMCIA_DEF_MIN_REGION: UInt = 0x10000u

const val REGSTR_VAL_P1284MDL: String = "Model"

const val REGSTR_VAL_P1284MFG: String = "Manufacturer"

const val REGSTR_VAL_ISAPNP: String = "ISAPNP"

const val REGSTR_VAL_ISAPNP_RDP_OVERRIDE: String = "RDPOverRide"

const val REGSTR_VAL_PCI: String = "PCI"

const val REGSTR_PCI_OPTIONS: String = "Options"

const val REGSTR_PCI_DUAL_IDE: String = "PCIDualIDE"

const val PCI_OPTIONS_USE_BIOS: Int = 1

const val PCI_OPTIONS_USE_IRQ_STEERING: Int = 2

const val AGP_FLAG_NO_1X_RATE: Int = 1

const val AGP_FLAG_NO_2X_RATE: Int = 2

const val AGP_FLAG_NO_4X_RATE: Int = 4

const val AGP_FLAG_NO_8X_RATE: Int = 8

const val AGP_FLAG_REVERSE_INITIALIZATION: Int = 128

const val AGP_FLAG_NO_SBA_ENABLE: Int = 256

const val AGP_FLAG_NO_FW_ENABLE: Int = 512

const val AGP_FLAG_SPECIAL_TARGET: Int = 1048575

const val AGP_FLAG_SPECIAL_RESERVE: Int = 1015808

const val REGSTR_KEY_CRASHES: String = "Crashes"

const val REGSTR_KEY_DANGERS: String = "Dangers"

const val REGSTR_KEY_DETMODVARS: String = "DetModVars"

const val REGSTR_KEY_NDISINFO: String = "NDISInfo"

const val REGSTR_VAL_PROTINIPATH: String = "ProtIniPath"

const val REGSTR_VAL_RESOURCES: String = "Resources"

const val REGSTR_VAL_CRASHFUNCS: String = "CrashFuncs"

const val REGSTR_VAL_CLASS: String = "Class"

const val REGSTR_VAL_CLASSDESC: String = "ClassDesc"

const val REGSTR_VAL_DEVDESC: String = "DeviceDesc"

const val REGSTR_VAL_BOOTCONFIG: String = "BootConfig"

const val REGSTR_VAL_DETFUNC: String = "DetFunc"

const val REGSTR_VAL_DETFLAGS: String = "DetFlags"

const val REGSTR_VAL_COMPATIBLEIDS: String = "CompatibleIDs"

const val REGSTR_VAL_DETCONFIG: String = "DetConfig"

const val REGSTR_VAL_VERIFYKEY: String = "VerifyKey"

const val REGSTR_VAL_COMINFO: String = "ComInfo"

const val REGSTR_VAL_INFNAME: String = "InfName"

const val REGSTR_VAL_CARDSPECIFIC: String = "CardSpecific"

const val REGSTR_VAL_NETOSTYPE: String = "NetOSType"

const val REGSTR_DATA_NETOS_NDIS: String = "NDIS"

const val REGSTR_DATA_NETOS_ODI: String = "ODI"

const val REGSTR_DATA_NETOS_IPX: String = "IPX"

const val REGSTR_VAL_MFG: String = "Mfg"

const val REGSTR_VAL_SCAN_ONLY_FIRST: String = "ScanOnlyFirstDrive"

const val REGSTR_VAL_SHARE_IRQ: String = "ForceIRQSharing"

const val REGSTR_VAL_NONSTANDARD_ATAPI: String = "NonStandardATAPI"

const val REGSTR_VAL_IDE_FORCE_SERIALIZE: String = "ForceSerialization"

const val REGSTR_VAL_MAX_HCID_LEN: UInt = 0x400u

const val REGSTR_VAL_HWREV: String = "HWRevision"

const val REGSTR_VAL_ENABLEINTS: String = "EnableInts"

const val REGDF_NOTDETIO: UInt = 0x1u

const val REGDF_NOTDETMEM: UInt = 0x2u

const val REGDF_NOTDETIRQ: UInt = 0x4u

const val REGDF_NOTDETDMA: UInt = 0x8u

const val REGDF_NEEDFULLCONFIG: UInt = 0x10u

const val REGDF_GENFORCEDCONFIG: UInt = 0x20u

const val REGDF_NODETCONFIG: UInt = 0x8000u

const val REGDF_CONFLICTIO: UInt = 0x10000u

const val REGDF_CONFLICTMEM: UInt = 0x20000u

const val REGDF_CONFLICTIRQ: UInt = 0x40000u

const val REGDF_CONFLICTDMA: UInt = 0x80000u

const val REGDF_MAPIRQ2TO9: UInt = 0x100000u

const val REGDF_NOTVERIFIED: UInt = 0x80000000u

const val REGSTR_VAL_APMBIOSVER: String = "APMBiosVer"

const val REGSTR_VAL_APMFLAGS: String = "APMFlags"

const val REGSTR_VAL_SLSUPPORT: String = "SLSupport"

const val REGSTR_VAL_MACHINETYPE: String = "MachineType"

const val REGSTR_VAL_SETUPMACHINETYPE: String = "SetupMachineType"

const val REGSTR_MACHTYPE_UNKNOWN: String = "Unknown"

const val REGSTR_MACHTYPE_IBMPC: String = "IBM PC"

const val REGSTR_MACHTYPE_IBMPCJR: String = "IBM PCjr"

const val REGSTR_MACHTYPE_IBMPCCONV: String = "IBM PC Convertible"

const val REGSTR_MACHTYPE_IBMPCXT: String = "IBM PC/XT"

const val REGSTR_MACHTYPE_IBMPCXT_286: String = "IBM PC/XT 286"

const val REGSTR_MACHTYPE_IBMPCAT: String = "IBM PC/AT"

const val REGSTR_MACHTYPE_IBMPS2_25: String = "IBM PS/2-25"

const val REGSTR_MACHTYPE_IBMPS2_30_286: String = "IBM PS/2-30 286"

const val REGSTR_MACHTYPE_IBMPS2_30: String = "IBM PS/2-30"

const val REGSTR_MACHTYPE_IBMPS2_50: String = "IBM PS/2-50"

const val REGSTR_MACHTYPE_IBMPS2_50Z: String = "IBM PS/2-50Z"

const val REGSTR_MACHTYPE_IBMPS2_55SX: String = "IBM PS/2-55SX"

const val REGSTR_MACHTYPE_IBMPS2_60: String = "IBM PS/2-60"

const val REGSTR_MACHTYPE_IBMPS2_65SX: String = "IBM PS/2-65SX"

const val REGSTR_MACHTYPE_IBMPS2_70: String = "IBM PS/2-70"

const val REGSTR_MACHTYPE_IBMPS2_P70: String = "IBM PS/2-P70"

const val REGSTR_MACHTYPE_IBMPS2_70_80: String = "IBM PS/2-70/80"

const val REGSTR_MACHTYPE_IBMPS2_80: String = "IBM PS/2-80"

const val REGSTR_MACHTYPE_IBMPS2_90: String = "IBM PS/2-90"

const val REGSTR_MACHTYPE_IBMPS1: String = "IBM PS/1"

const val REGSTR_MACHTYPE_PHOENIX_PCAT: String = "Phoenix PC/AT Compatible"

const val REGSTR_MACHTYPE_HP_VECTRA: String = "HP Vectra"

const val REGSTR_MACHTYPE_ATT_PC: String = "AT&T PC"

const val REGSTR_MACHTYPE_ZENITH_PC: String = "Zenith PC"

const val REGSTR_VAL_APMMENUSUSPEND: String = "APMMenuSuspend"

const val APMMENUSUSPEND_DISABLED: UInt = 0x0u

const val APMMENUSUSPEND_ENABLED: UInt = 0x1u

const val APMMENUSUSPEND_UNDOCKED: UInt = 0x2u

const val APMMENUSUSPEND_NOCHANGE: UInt = 0x80u

const val REGSTR_VAL_APMACTIMEOUT: String = "APMACTimeout"

const val REGSTR_VAL_APMBATTIMEOUT: String = "APMBatTimeout"

const val APMTIMEOUT_DISABLED: UInt = 0x0u

const val REGSTR_VAL_APMSHUTDOWNPOWER: String = "APMShutDownPower"

const val REGSTR_VAL_BUSTYPE: String = "BusType"

const val REGSTR_VAL_CPU: String = "CPU"

const val REGSTR_VAL_NDP: String = "NDP"

const val REGSTR_VAL_PNPBIOSVER: String = "PnPBIOSVer"

const val REGSTR_VAL_PNPSTRUCOFFSET: String = "PnPStrucOffset"

const val REGSTR_VAL_PCIBIOSVER: String = "PCIBIOSVer"

const val REGSTR_VAL_HWMECHANISM: String = "HWMechanism"

const val REGSTR_VAL_LASTPCIBUSNUM: String = "LastPCIBusNum"

const val REGSTR_VAL_CONVMEM: String = "ConvMem"

const val REGSTR_VAL_EXTMEM: String = "ExtMem"

const val REGSTR_VAL_COMPUTERNAME: String = "ComputerName"

const val REGSTR_VAL_BIOSNAME: String = "BIOSName"

const val REGSTR_VAL_BIOSVERSION: String = "BIOSVersion"

const val REGSTR_VAL_BIOSDATE: String = "BIOSDate"

const val REGSTR_VAL_MODEL: String = "Model"

const val REGSTR_VAL_SUBMODEL: String = "Submodel"

const val REGSTR_VAL_REVISION: String = "Revision"

const val REGSTR_VAL_FIFODEPTH: String = "FIFODepth"

const val REGSTR_VAL_RDINTTHRESHOLD: String = "RDIntThreshold"

const val REGSTR_VAL_WRINTTHRESHOLD: String = "WRIntThreshold"

const val REGSTR_VAL_PRIORITY: String = "Priority"

const val REGSTR_VAL_DRIVER: String = "Driver"

const val REGSTR_VAL_FUNCDESC: String = "FunctionDesc"

const val REGSTR_VAL_FORCEDCONFIG: String = "ForcedConfig"

const val REGSTR_VAL_CONFIGFLAGS: String = "ConfigFlags"

const val REGSTR_VAL_CSCONFIGFLAGS: String = "CSConfigFlags"

const val CSCONFIGFLAG_BITS: UInt = 0x7u

const val CSCONFIGFLAG_DISABLED: UInt = 0x1u

const val CSCONFIGFLAG_DO_NOT_CREATE: UInt = 0x2u

const val CSCONFIGFLAG_DO_NOT_START: UInt = 0x4u

const val DMSTATEFLAG_APPLYTOALL: UInt = 0x1u

const val REGSTR_VAL_ROOT_DEVNODE: String = "HTREE\\ROOT\\0"

const val REGSTR_VAL_RESERVED_DEVNODE: String = "HTREE\\RESERVED\\0"

const val REGSTR_PATH_MULTI_FUNCTION: String = "MF"

const val REGSTR_VAL_RESOURCE_MAP: String = "ResourceMap"

const val REGSTR_PATH_CHILD_PREFIX: String = "Child"

const val NUM_RESOURCE_MAP: UInt = 0x100u

const val REGSTR_VAL_MF_FLAGS: String = "MFFlags"

const val MF_FLAGS_EVEN_IF_NO_RESOURCE: UInt = 0x1u

const val MF_FLAGS_NO_CREATE_IF_NO_RESOURCE: UInt = 0x2u

const val MF_FLAGS_FILL_IN_UNKNOWN_RESOURCE: UInt = 0x4u

const val MF_FLAGS_CREATE_BUT_NO_SHOW_DISABLED: UInt = 0x8u

const val REGSTR_VAL_EISA_RANGES: String = "EISARanges"

const val REGSTR_VAL_EISA_FUNCTIONS: String = "EISAFunctions"

const val REGSTR_VAL_EISA_FUNCTIONS_MASK: String = "EISAFunctionsMask"

const val REGSTR_VAL_EISA_FLAGS: String = "EISAFlags"

const val REGSTR_VAL_EISA_SIMULATE_INT15: String = "EISASimulateInt15"

const val EISAFLAG_NO_IO_MERGE: UInt = 0x1u

const val EISAFLAG_SLOT_IO_FIRST: UInt = 0x2u

const val EISA_NO_MAX_FUNCTION: UInt = 0xffu

const val NUM_EISA_RANGES: UInt = 0x4u

const val REGSTR_VAL_DRVDESC: String = "DriverDesc"

const val REGSTR_VAL_DEVLOADER: String = "DevLoader"

const val REGSTR_VAL_STATICVXD: String = "StaticVxD"

const val REGSTR_VAL_PROPERTIES: String = "Properties"

const val REGSTR_VAL_MANUFACTURER: String = "Manufacturer"

const val REGSTR_VAL_EXISTS: String = "Exists"

const val REGSTR_VAL_CMENUMFLAGS: String = "CMEnumFlags"

const val REGSTR_VAL_CMDRIVFLAGS: String = "CMDrivFlags"

const val REGSTR_VAL_ENUMERATOR: String = "Enumerator"

const val REGSTR_VAL_DEVICEDRIVER: String = "DeviceDriver"

const val REGSTR_VAL_PORTNAME: String = "PortName"

const val REGSTR_VAL_INFPATH: String = "InfPath"

const val REGSTR_VAL_INFSECTION: String = "InfSection"

const val REGSTR_VAL_INFSECTIONEXT: String = "InfSectionExt"

const val REGSTR_VAL_POLLING: String = "Polling"

const val REGSTR_VAL_DONTLOADIFCONFLICT: String = "DontLoadIfConflict"

const val REGSTR_VAL_PORTSUBCLASS: String = "PortSubClass"

const val REGSTR_VAL_NETCLEAN: String = "NetClean"

const val REGSTR_VAL_IDE_NO_SERIALIZE: String = "IDENoSerialize"

const val REGSTR_VAL_NOCMOSORFDPT: String = "NoCMOSorFDPT"

const val REGSTR_VAL_COMVERIFYBASE: String = "COMVerifyBase"

const val REGSTR_VAL_MATCHINGDEVID: String = "MatchingDeviceId"

const val REGSTR_VAL_DRIVERDATE: String = "DriverDate"

const val REGSTR_VAL_DRIVERDATEDATA: String = "DriverDateData"

const val REGSTR_VAL_DRIVERVERSION: String = "DriverVersion"

const val REGSTR_VAL_LOCATION_INFORMATION_OVERRIDE: String = "LocationInformationOverride"

const val REGSTR_KEY_OVERRIDE: String = "Override"

const val REGSTR_VAL_CONFIGMG: String = "CONFIGMG"

const val REGSTR_VAL_SYSDM: String = "SysDM"

const val REGSTR_VAL_SYSDMFUNC: String = "SysDMFunc"

const val REGSTR_VAL_PRIVATE: String = "Private"

const val REGSTR_VAL_PRIVATEFUNC: String = "PrivateFunc"

const val REGSTR_VAL_DETECT: String = "Detect"

const val REGSTR_VAL_DETECTFUNC: String = "DetectFunc"

const val REGSTR_VAL_ASKFORCONFIG: String = "AskForConfig"

const val REGSTR_VAL_ASKFORCONFIGFUNC: String = "AskForConfigFunc"

const val REGSTR_VAL_WAITFORUNDOCK: String = "WaitForUndock"

const val REGSTR_VAL_WAITFORUNDOCKFUNC: String = "WaitForUndockFunc"

const val REGSTR_VAL_REMOVEROMOKAY: String = "RemoveRomOkay"

const val REGSTR_VAL_REMOVEROMOKAYFUNC: String = "RemoveRomOkayFunc"

const val REGSTR_VAL_CURCONFIG: String = "CurrentConfig"

const val REGSTR_VAL_FRIENDLYNAME: String = "FriendlyName"

const val REGSTR_VAL_CURRENTCONFIG: String = "CurrentConfig"

const val REGSTR_VAL_MAP: String = "Map"

const val REGSTR_VAL_ID: String = "CurrentID"

const val REGSTR_VAL_DOCKED: String = "CurrentDockedState"

const val REGSTR_VAL_CHECKSUM: String = "CurrentChecksum"

const val REGSTR_VAL_HWDETECT: String = "HardwareDetect"

const val REGSTR_VAL_INHIBITRESULTS: String = "InhibitResults"

const val REGSTR_VAL_PROFILEFLAGS: String = "ProfileFlags"

const val REGSTR_KEY_PCMCIA: String = "PCMCIA\\"

const val REGSTR_KEY_PCUNKNOWN: String = "UNKNOWN_MANUFACTURER"

const val REGSTR_VAL_PCSSDRIVER: String = "Driver"

const val REGSTR_KEY_PCMTD: String = "MTD-"

const val REGSTR_VAL_PCMTDRIVER: String = "MTD"

const val REGSTR_VAL_HARDWAREID: String = "HardwareID"

const val REGSTR_VAL_INSTALLER: String = "Installer"

const val REGSTR_VAL_INSTALLER_32: String = "Installer32"

const val REGSTR_VAL_INSICON: String = "Icon"

const val REGSTR_VAL_ENUMPROPPAGES: String = "EnumPropPages"

const val REGSTR_VAL_ENUMPROPPAGES_32: String = "EnumPropPages32"

const val REGSTR_VAL_BASICPROPERTIES: String = "BasicProperties"

const val REGSTR_VAL_BASICPROPERTIES_32: String = "BasicProperties32"

const val REGSTR_VAL_COINSTALLERS_32: String = "CoInstallers32"

const val REGSTR_VAL_PRIVATEPROBLEM: String = "PrivateProblem"

const val REGSTR_KEY_CURRENT: String = "Current"

const val REGSTR_KEY_DEFAULT: String = "Default"

const val REGSTR_KEY_MODES: String = "Modes"

const val REGSTR_VAL_MODE: String = "Mode"

const val REGSTR_VAL_BPP: String = "BPP"

const val REGSTR_VAL_HRES: String = "HRes"

const val REGSTR_VAL_VRES: String = "VRes"

const val REGSTR_VAL_FONTSIZE: String = "FontSize"

const val REGSTR_VAL_DRV: String = "drv"

const val REGSTR_VAL_GRB: String = "grb"

const val REGSTR_VAL_VDD: String = "vdd"

const val REGSTR_VAL_VER: String = "Ver"

const val REGSTR_VAL_MAXRES: String = "MaxResolution"

const val REGSTR_VAL_DPMS: String = "DPMS"

const val REGSTR_VAL_RESUMERESET: String = "ResumeReset"

const val REGSTR_KEY_SYSTEM: String = "System"

const val REGSTR_KEY_USER: String = "User"

const val REGSTR_VAL_DPI: String = "dpi"

const val REGSTR_VAL_PCICOPTIONS: String = "PCICOptions"

const val PCIC_DEFAULT_IRQMASK: UInt = 0x4eb8u

const val PCIC_DEFAULT_NUMSOCKETS: UInt = 0x0u

const val REGSTR_VAL_PCICIRQMAP: String = "PCICIRQMap"

const val REGSTR_PATH_APPEARANCE: String = "Control Panel\\Appearance"

const val REGSTR_PATH_LOOKSCHEMES: String = "Control Panel\\Appearance\\Schemes"

const val REGSTR_VAL_CUSTOMCOLORS: String = "CustomColors"

const val REGSTR_PATH_SCREENSAVE: String = "Control Panel\\Desktop"

const val REGSTR_VALUE_USESCRPASSWORD: String = "ScreenSaveUsePassword"

const val REGSTR_VALUE_SCRPASSWORD: String = "ScreenSave_Data"

const val REGSTR_VALUE_LOWPOWERTIMEOUT: String = "ScreenSaveLowPowerTimeout"

const val REGSTR_VALUE_POWEROFFTIMEOUT: String = "ScreenSavePowerOffTimeout"

const val REGSTR_VALUE_LOWPOWERACTIVE: String = "ScreenSaveLowPowerActive"

const val REGSTR_VALUE_POWEROFFACTIVE: String = "ScreenSavePowerOffActive"

const val REGSTR_PATH_WINDOWSAPPLETS: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Applets"

const val REGSTR_PATH_SYSTRAY: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Applets\\SysTray"

const val REGSTR_VAL_SYSTRAYSVCS: String = "Services"

const val REGSTR_VAL_SYSTRAYBATFLAGS: String = "PowerFlags"

const val REGSTR_VAL_SYSTRAYPCCARDFLAGS: String = "PCMCIAFlags"

const val REGSTR_PATH_NETWORK_USERSETTINGS: String = "Network"

const val REGSTR_KEY_NETWORK_PERSISTENT: String = "\\Persistent"

const val REGSTR_KEY_NETWORK_RECENT: String = "\\Recent"

const val REGSTR_VAL_REMOTE_PATH: String = "RemotePath"

const val REGSTR_VAL_USER_NAME: String = "UserName"

const val REGSTR_VAL_PROVIDER_NAME: String = "ProviderName"

const val REGSTR_VAL_CONNECTION_TYPE: String = "ConnectionType"

const val REGSTR_VAL_UPGRADE: String = "Upgrade"

const val REGSTR_KEY_LOGON: String = "\\Logon"

const val REGSTR_VAL_MUSTBEVALIDATED: String = "MustBeValidated"

const val REGSTR_VAL_RUNLOGINSCRIPT: String = "ProcessLoginScript"

const val REGSTR_KEY_NETWORKPROVIDER: String = "\\NetworkProvider"

const val REGSTR_VAL_AUTHENT_AGENT: String = "AuthenticatingAgent"

const val REGSTR_VAL_PREFREDIR: String = "PreferredRedir"

const val REGSTR_VAL_AUTOSTART: String = "AutoStart"

const val REGSTR_VAL_AUTOLOGON: String = "AutoLogon"

const val REGSTR_VAL_NETCARD: String = "Netcard"

const val REGSTR_VAL_TRANSPORT: String = "Transport"

const val REGSTR_VAL_DYNAMIC: String = "Dynamic"

const val REGSTR_VAL_TRANSITION: String = "Transition"

const val REGSTR_VAL_STATICDRIVE: String = "StaticDrive"

const val REGSTR_VAL_LOADHI: String = "LoadHi"

const val REGSTR_VAL_LOADRMDRIVERS: String = "LoadRMDrivers"

const val REGSTR_VAL_SETUPN: String = "SetupN"

const val REGSTR_VAL_SETUPNPATH: String = "SetupNPath"

const val REGSTR_VAL_WRKGRP_FORCEMAPPING: String = "WrkgrpForceMapping"

const val REGSTR_VAL_WRKGRP_REQUIRED: String = "WrkgrpRequired"

const val REGSTR_PATH_CURRENT_CONTROL_SET: String = "System\\CurrentControlSet\\Control"

const val REGSTR_VAL_CURRENT_USER: String = "Current User"

const val REGSTR_PATH_PWDPROVIDER: String = "System\\CurrentControlSet\\Control\\PwdProvider"

const val REGSTR_VAL_PWDPROVIDER_PATH: String = "ProviderPath"

const val REGSTR_VAL_PWDPROVIDER_DESC: String = "Description"

const val REGSTR_VAL_PWDPROVIDER_CHANGEPWD: String = "ChangePassword"

const val REGSTR_VAL_PWDPROVIDER_CHANGEPWDHWND: String = "ChangePasswordHwnd"

const val REGSTR_VAL_PWDPROVIDER_GETPWDSTATUS: String = "GetPasswordStatus"

const val REGSTR_VAL_PWDPROVIDER_ISNP: String = "NetworkProvider"

const val REGSTR_VAL_PWDPROVIDER_CHANGEORDER: String = "ChangeOrder"

const val REGSTR_PATH_POLICIES: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Policies"

const val REGSTR_PATH_UPDATE: String = "System\\CurrentControlSet\\Control\\Update"

const val REGSTR_VALUE_ENABLE: String = "Enable"

const val REGSTR_VALUE_VERBOSE: String = "Verbose"

const val REGSTR_VALUE_NETPATH: String = "NetworkPath"

const val REGSTR_VALUE_DEFAULTLOC: String = "UseDefaultNetLocation"

const val REGSTR_KEY_NETWORK: String = "Network"

const val REGSTR_KEY_PRINTERS: String = "Printers"

const val REGSTR_KEY_WINOLDAPP: String = "WinOldApp"

const val REGSTR_KEY_EXPLORER: String = "Explorer"

const val REGSTR_VAL_NOFILESHARING: String = "NoFileSharing"

const val REGSTR_VAL_NOPRINTSHARING: String = "NoPrintSharing"

const val REGSTR_VAL_NOFILESHARINGCTRL: String = "NoFileSharingControl"

const val REGSTR_VAL_NOPRINTSHARINGCTRL: String = "NoPrintSharingControl"

const val REGSTR_VAL_HIDESHAREPWDS: String = "HideSharePwds"

const val REGSTR_VAL_DISABLEPWDCACHING: String = "DisablePwdCaching"

const val REGSTR_VAL_ALPHANUMPWDS: String = "AlphanumPwds"

const val REGSTR_VAL_NETSETUP_DISABLE: String = "NoNetSetup"

const val REGSTR_VAL_NETSETUP_NOCONFIGPAGE: String = "NoNetSetupConfigPage"

const val REGSTR_VAL_NETSETUP_NOIDPAGE: String = "NoNetSetupIDPage"

const val REGSTR_VAL_NETSETUP_NOSECURITYPAGE: String = "NoNetSetupSecurityPage"

const val REGSTR_VAL_SYSTEMCPL_NOVIRTMEMPAGE: String = "NoVirtMemPage"

const val REGSTR_VAL_SYSTEMCPL_NODEVMGRPAGE: String = "NoDevMgrPage"

const val REGSTR_VAL_SYSTEMCPL_NOCONFIGPAGE: String = "NoConfigPage"

const val REGSTR_VAL_SYSTEMCPL_NOFILESYSPAGE: String = "NoFileSysPage"

const val REGSTR_VAL_DISPCPL_NODISPCPL: String = "NoDispCPL"

const val REGSTR_VAL_DISPCPL_NOBACKGROUNDPAGE: String = "NoDispBackgroundPage"

const val REGSTR_VAL_DISPCPL_NOSCRSAVPAGE: String = "NoDispScrSavPage"

const val REGSTR_VAL_DISPCPL_NOAPPEARANCEPAGE: String = "NoDispAppearancePage"

const val REGSTR_VAL_DISPCPL_NOSETTINGSPAGE: String = "NoDispSettingsPage"

const val REGSTR_VAL_SECCPL_NOSECCPL: String = "NoSecCPL"

const val REGSTR_VAL_SECCPL_NOPWDPAGE: String = "NoPwdPage"

const val REGSTR_VAL_SECCPL_NOADMINPAGE: String = "NoAdminPage"

const val REGSTR_VAL_SECCPL_NOPROFILEPAGE: String = "NoProfilePage"

const val REGSTR_VAL_PRINTERS_HIDETABS: String = "NoPrinterTabs"

const val REGSTR_VAL_PRINTERS_NODELETE: String = "NoDeletePrinter"

const val REGSTR_VAL_PRINTERS_NOADD: String = "NoAddPrinter"

const val REGSTR_VAL_WINOLDAPP_DISABLED: String = "Disabled"

const val REGSTR_VAL_WINOLDAPP_NOREALMODE: String = "NoRealMode"

const val REGSTR_VAL_NOENTIRENETWORK: String = "NoEntireNetwork"

const val REGSTR_VAL_NOWORKGROUPCONTENTS: String = "NoWorkgroupContents"

const val REGSTR_VAL_UNDOCK_WITHOUT_LOGON: String = "UndockWithoutLogon"

const val REGSTR_VAL_MINPWDLEN: String = "MinPwdLen"

const val REGSTR_VAL_PWDEXPIRATION: String = "PwdExpiration"

const val REGSTR_VAL_WIN31PROVIDER: String = "Win31Provider"

const val REGSTR_VAL_DISABLEREGTOOLS: String = "DisableRegistryTools"

const val REGSTR_PATH_WINLOGON: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Winlogon"

const val REGSTR_VAL_LEGALNOTICECAPTION: String = "LegalNoticeCaption"

const val REGSTR_VAL_LEGALNOTICETEXT: String = "LegalNoticeText"

const val REGSTR_VAL_DRIVE_SPINDOWN: String = "NoDispSpinDown"

const val REGSTR_VAL_SHUTDOWN_FLAGS: String = "ShutdownFlags"

const val REGSTR_VAL_RESTRICTRUN: String = "RestrictRun"

const val REGSTR_KEY_POL_USERS: String = "Users"

const val REGSTR_KEY_POL_COMPUTERS: String = "Computers"

const val REGSTR_KEY_POL_USERGROUPS: String = "UserGroups"

const val REGSTR_KEY_POL_DEFAULT: String = ".default"

const val REGSTR_KEY_POL_USERGROUPDATA: String = "GroupData\\UserGroups\\Priority"

const val REGSTR_PATH_TIMEZONE: String = "System\\CurrentControlSet\\Control\\TimeZoneInformation"

const val REGSTR_VAL_TZBIAS: String = "Bias"

const val REGSTR_VAL_TZDLTBIAS: String = "DaylightBias"

const val REGSTR_VAL_TZSTDBIAS: String = "StandardBias"

const val REGSTR_VAL_TZACTBIAS: String = "ActiveTimeBias"

const val REGSTR_VAL_TZDLTFLAG: String = "DaylightFlag"

const val REGSTR_VAL_TZSTDSTART: String = "StandardStart"

const val REGSTR_VAL_TZDLTSTART: String = "DaylightStart"

const val REGSTR_VAL_TZDLTNAME: String = "DaylightName"

const val REGSTR_VAL_TZSTDNAME: String = "StandardName"

const val REGSTR_VAL_TZNOCHANGESTART: String = "NoChangeStart"

const val REGSTR_VAL_TZNOCHANGEEND: String = "NoChangeEnd"

const val REGSTR_VAL_TZNOAUTOTIME: String = "DisableAutoDaylightTimeSet"

const val REGSTR_PATH_FLOATINGPOINTPROCESSOR: String = "HARDWARE\\DESCRIPTION\\System\\FloatingPointProcessor"

const val REGSTR_PATH_FLOATINGPOINTPROCESSOR0: String = "HARDWARE\\DESCRIPTION\\System\\FloatingPointProcessor\\0"

const val REGSTR_PATH_COMPUTRNAME: String = "System\\CurrentControlSet\\Control\\ComputerName\\ComputerName"

const val REGSTR_VAL_COMPUTRNAME: String = "ComputerName"

const val REGSTR_PATH_SHUTDOWN: String = "System\\CurrentControlSet\\Control\\Shutdown"

const val REGSTR_VAL_FORCEREBOOT: String = "ForceReboot"

const val REGSTR_VAL_SETUPPROGRAMRAN: String = "SetupProgramRan"

const val REGSTR_VAL_DOES_POLLING: String = "PollingSupportNeeded"

const val REGSTR_PATH_KNOWNDLLS: String = "System\\CurrentControlSet\\Control\\SessionManager\\KnownDLLs"

const val REGSTR_PATH_KNOWN16DLLS: String = "System\\CurrentControlSet\\Control\\SessionManager\\Known16DLLs"

const val REGSTR_PATH_CHECKVERDLLS: String = "System\\CurrentControlSet\\Control\\SessionManager\\CheckVerDLLs"

const val REGSTR_PATH_WARNVERDLLS: String = "System\\CurrentControlSet\\Control\\SessionManager\\WarnVerDLLs"

const val REGSTR_PATH_HACKINIFILE: String = "System\\CurrentControlSet\\Control\\SessionManager\\HackIniFiles"

const val REGSTR_PATH_CHECKBADAPPS: String = "System\\CurrentControlSet\\Control\\SessionManager\\CheckBadApps"

const val REGSTR_PATH_APPPATCH: String = "System\\CurrentControlSet\\Control\\SessionManager\\AppPatches"

const val REGSTR_PATH_CHECKBADAPPS400: String = "System\\CurrentControlSet\\Control\\SessionManager\\CheckBadApps400"

const val REGSTR_PATH_KNOWNVXDS: String = "System\\CurrentControlSet\\Control\\SessionManager\\KnownVxDs"

const val REGSTR_VAL_UNINSTALLER_DISPLAYNAME: String = "DisplayName"

const val REGSTR_VAL_UNINSTALLER_COMMANDLINE: String = "UninstallString"

const val REGSTR_VAL_REINSTALL_DISPLAYNAME: String = "DisplayName"

const val REGSTR_VAL_REINSTALL_STRING: String = "ReinstallString"

const val REGSTR_VAL_REINSTALL_DEVICEINSTANCEIDS: String = "DeviceInstanceIds"

const val REGSTR_PATH_DESKTOP: String = "Control Panel\\Desktop"

const val REGSTR_PATH_MOUSE: String = "Control Panel\\Mouse"

const val REGSTR_PATH_KEYBOARD: String = "Control Panel\\Keyboard"

const val REGSTR_PATH_COLORS: String = "Control Panel\\Colors"

const val REGSTR_PATH_SOUND: String = "Control Panel\\Sound"

const val REGSTR_PATH_METRICS: String = "Control Panel\\Desktop\\WindowMetrics"

const val REGSTR_PATH_ICONS: String = "Control Panel\\Icons"

const val REGSTR_PATH_CURSORS: String = "Control Panel\\Cursors"

const val REGSTR_PATH_CHECKDISK: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Applets\\Check Drive"

const val REGSTR_PATH_CHECKDISKSET: String = "Settings"

const val REGSTR_PATH_CHECKDISKUDRVS: String = "NoUnknownDDErrDrvs"

const val REGSTR_PATH_FAULT: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Fault"

const val REGSTR_VAL_FAULT_LOGFILE: String = "LogFile"

const val REGSTR_PATH_AEDEBUG: String = "Software\\Microsoft\\Windows NT\\CurrentVersion\\AeDebug"

const val REGSTR_VAL_AEDEBUG_DEBUGGER: String = "Debugger"

const val REGSTR_VAL_AEDEBUG_AUTO: String = "Auto"

const val REGSTR_PATH_GRPCONV: String = "Software\\Microsoft\\Windows\\CurrentVersion\\GrpConv"

const val REGSTR_VAL_REGITEMDELETEMESSAGE: String = "Removal Message"

const val REGSTR_PATH_LASTCHECK: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\LastCheck"

const val REGSTR_PATH_LASTOPTIMIZE: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\LastOptimize"

const val REGSTR_PATH_LASTBACKUP: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\LastBackup"

const val REGSTR_PATH_CHKLASTCHECK: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Applets\\Check Drive\\LastCheck"

const val REGSTR_PATH_CHKLASTSURFAN: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Applets\\Check Drive\\LastSurfaceAnalysis"

const val DTRESULTOK: UInt = 0x0u

const val DTRESULTFIX: UInt = 0x1u

const val DTRESULTPROB: UInt = 0x2u

const val DTRESULTPART: UInt = 0x3u

const val REGSTR_KEY_SHARES: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Network\\LanMan"

const val REGSTR_VAL_SHARES_FLAGS: String = "Flags"

const val REGSTR_VAL_SHARES_TYPE: String = "Type"

const val REGSTR_VAL_SHARES_PATH: String = "Path"

const val REGSTR_VAL_SHARES_REMARK: String = "Remark"

const val REGSTR_VAL_SHARES_RW_PASS: String = "Parm1"

const val REGSTR_VAL_SHARES_RO_PASS: String = "Parm2"

const val REGSTR_PATH_PRINT: String = "System\\CurrentControlSet\\Control\\Print"

const val REGSTR_PATH_PRINTERS: String = "System\\CurrentControlSet\\Control\\Print\\Printers"

const val REGSTR_PATH_PROVIDERS: String = "System\\CurrentControlSet\\Control\\Print\\Providers"

const val REGSTR_PATH_MONITORS: String = "System\\CurrentControlSet\\Control\\Print\\Monitors"

const val REGSTR_PATH_ENVIRONMENTS: String = "System\\CurrentControlSet\\Control\\Print\\Environments"

const val REGSTR_VAL_START_ON_BOOT: String = "StartOnBoot"

const val REGSTR_VAL_PRINTERS_MASK: String = "PrintersMask"

const val REGSTR_VAL_DOS_SPOOL_MASK: String = "DOSSpoolMask"

const val REGSTR_KEY_CURRENT_ENV: String = "\\Windows 4.0"

const val REGSTR_KEY_DRIVERS: String = "\\Drivers"

const val REGSTR_KEY_PRINT_PROC: String = "\\Print Processors"

const val REGSTR_PATH_EVENTLABELS: String = "AppEvents\\EventLabels"

const val REGSTR_PATH_SCHEMES: String = "AppEvents\\Schemes"

const val REGSTR_PATH_MULTIMEDIA_AUDIO: String = "Software\\Microsoft\\Multimedia\\Audio"

const val REGSTR_KEY_JOYCURR: String = "CurrentJoystickSettings"

const val REGSTR_KEY_JOYSETTINGS: String = "JoystickSettings"

const val REGSTR_VAL_JOYUSERVALUES: String = "JoystickUserValues"

const val REGSTR_VAL_JOYCALLOUT: String = "JoystickCallout"

const val REGSTR_VAL_JOYNCONFIG: String = "Joystick%dConfiguration"

const val REGSTR_VAL_JOYNOEMNAME: String = "Joystick%dOEMName"

const val REGSTR_VAL_JOYNOEMCALLOUT: String = "Joystick%dOEMCallout"

const val REGSTR_VAL_JOYOEMCALLOUT: String = "OEMCallout"

const val REGSTR_VAL_JOYOEMNAME: String = "OEMName"

const val REGSTR_VAL_JOYOEMDATA: String = "OEMData"

const val REGSTR_VAL_JOYOEMXYLABEL: String = "OEMXYLabel"

const val REGSTR_VAL_JOYOEMZLABEL: String = "OEMZLabel"

const val REGSTR_VAL_JOYOEMRLABEL: String = "OEMRLabel"

const val REGSTR_VAL_JOYOEMPOVLABEL: String = "OEMPOVLabel"

const val REGSTR_VAL_JOYOEMULABEL: String = "OEMULabel"

const val REGSTR_VAL_JOYOEMVLABEL: String = "OEMVLabel"

const val REGSTR_VAL_JOYOEMTESTMOVEDESC: String = "OEMTestMoveDesc"

const val REGSTR_VAL_JOYOEMTESTBUTTONDESC: String = "OEMTestButtonDesc"

const val REGSTR_VAL_JOYOEMTESTMOVECAP: String = "OEMTestMoveCap"

const val REGSTR_VAL_JOYOEMTESTBUTTONCAP: String = "OEMTestButtonCap"

const val REGSTR_VAL_JOYOEMTESTWINCAP: String = "OEMTestWinCap"

const val REGSTR_VAL_JOYOEMCALCAP: String = "OEMCalCap"

const val REGSTR_VAL_JOYOEMCALWINCAP: String = "OEMCalWinCap"

const val REGSTR_VAL_JOYOEMCAL1: String = "OEMCal1"

const val REGSTR_VAL_JOYOEMCAL2: String = "OEMCal2"

const val REGSTR_VAL_JOYOEMCAL3: String = "OEMCal3"

const val REGSTR_VAL_JOYOEMCAL4: String = "OEMCal4"

const val REGSTR_VAL_JOYOEMCAL5: String = "OEMCal5"

const val REGSTR_VAL_JOYOEMCAL6: String = "OEMCal6"

const val REGSTR_VAL_JOYOEMCAL7: String = "OEMCal7"

const val REGSTR_VAL_JOYOEMCAL8: String = "OEMCal8"

const val REGSTR_VAL_JOYOEMCAL9: String = "OEMCal9"

const val REGSTR_VAL_JOYOEMCAL10: String = "OEMCal10"

const val REGSTR_VAL_JOYOEMCAL11: String = "OEMCal11"

const val REGSTR_VAL_JOYOEMCAL12: String = "OEMCal12"

const val REGSTR_VAL_AUDIO_BITMAP: String = "bitmap"

const val REGSTR_VAL_AUDIO_ICON: String = "icon"

const val REGSTR_PATH_DEVICEINSTALLER: String = "Software\\Microsoft\\Windows\\CurrentVersion\\Device Installer"

const val REGSTR_PATH_DIFX: String = "Software\\Microsoft\\Windows\\CurrentVersion\\DIFX"

const val REGSTR_VAL_SEARCHOPTIONS: String = "SearchOptions"

const val REGSTR_PATH_BIOSINFO: String = "System\\CurrentControlSet\\Control\\BiosInfo"

const val REGSTR_PATH_PCIIR: String = "System\\CurrentControlSet\\Control\\Pnp\\PciIrqRouting"

const val REGSTR_VAL_OPTIONS: String = "Options"

const val REGSTR_VAL_STAT: String = "Status"

const val REGSTR_VAL_TABLE_STAT: String = "TableStatus"

const val REGSTR_VAL_MINIPORT_STAT: String = "MiniportStatus"

const val PIR_OPTION_ENABLED: UInt = 0x1u

const val PIR_OPTION_REGISTRY: UInt = 0x2u

const val PIR_OPTION_MSSPEC: UInt = 0x4u

const val PIR_OPTION_REALMODE: UInt = 0x8u

const val PIR_OPTION_DEFAULT: UInt = 0xfu

const val PIR_STATUS_ERROR: UInt = 0x0u

const val PIR_STATUS_ENABLED: UInt = 0x1u

const val PIR_STATUS_DISABLED: UInt = 0x2u

const val PIR_STATUS_MAX: UInt = 0x3u

const val PIR_STATUS_TABLE_REGISTRY: UInt = 0x0u

const val PIR_STATUS_TABLE_MSSPEC: UInt = 0x1u

const val PIR_STATUS_TABLE_REALMODE: UInt = 0x2u

const val PIR_STATUS_TABLE_NONE: UInt = 0x3u

const val PIR_STATUS_TABLE_ERROR: UInt = 0x4u

const val PIR_STATUS_TABLE_BAD: UInt = 0x5u

const val PIR_STATUS_TABLE_SUCCESS: UInt = 0x6u

const val PIR_STATUS_TABLE_MAX: UInt = 0x7u

const val PIR_STATUS_MINIPORT_NORMAL: UInt = 0x0u

const val PIR_STATUS_MINIPORT_COMPATIBLE: UInt = 0x1u

const val PIR_STATUS_MINIPORT_OVERRIDE: UInt = 0x2u

const val PIR_STATUS_MINIPORT_NONE: UInt = 0x3u

const val PIR_STATUS_MINIPORT_ERROR: UInt = 0x4u

const val PIR_STATUS_MINIPORT_NOKEY: UInt = 0x5u

const val PIR_STATUS_MINIPORT_SUCCESS: UInt = 0x6u

const val PIR_STATUS_MINIPORT_INVALID: UInt = 0x7u

const val PIR_STATUS_MINIPORT_MAX: UInt = 0x8u

const val REGSTR_PATH_LASTGOOD: String = "System\\LastKnownGoodRecovery\\LastGood"

const val REGSTR_PATH_LASTGOODTMP: String = "System\\LastKnownGoodRecovery\\LastGood.Tmp"

const val LASTGOOD_OPERATION: UInt = 0xffu

const val LASTGOOD_OPERATION_NOPOSTPROC: UInt = 0x0u

const val LASTGOOD_OPERATION_DELETE: UInt = 0x1u

fun RegCloseKey(hKey: CPointer<*>?): UInt = proc(procs, 0, "ADVAPI32.dll", "RegCloseKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hKey)).toUInt()

fun RegCloseKey(hKey: CValuesRef<*>?): UInt = memScoped { RegCloseKey(hKey?.getPointer(this)) }

fun RegOverridePredefKey(hKey: CPointer<*>?, hNewHKey: CPointer<*>?): UInt = proc(procs, 1, "ADVAPI32.dll", "RegOverridePredefKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(hNewHKey)).toUInt()

fun RegOverridePredefKey(hKey: CValuesRef<*>?, hNewHKey: CValuesRef<*>?): UInt = memScoped { RegOverridePredefKey(hKey?.getPointer(this), hNewHKey?.getPointer(this)) }

fun RegOpenUserClassesRoot(hToken: CPointer<*>?, dwOptions: UInt, samDesired: UInt, phkResult: CPointer<*>?): UInt = proc(procs, 2, "ADVAPI32.dll", "RegOpenUserClassesRoot").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hToken), dwOptions.toInt(), samDesired.toInt(), address(phkResult)).toUInt()

fun RegOpenUserClassesRoot(hToken: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenUserClassesRoot(hToken?.getPointer(this), dwOptions, samDesired, phkResult?.getPointer(this)) }

fun RegOpenCurrentUser(samDesired: UInt, phkResult: CPointer<*>?): UInt = proc(procs, 3, "ADVAPI32.dll", "RegOpenCurrentUser").toCPointer<CFunction<(Int, Long) -> Int>>()!!(samDesired.toInt(), address(phkResult)).toUInt()

fun RegOpenCurrentUser(samDesired: UInt, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenCurrentUser(samDesired, phkResult?.getPointer(this)) }

fun RegDisablePredefinedCache(): UInt = proc(procs, 4, "ADVAPI32.dll", "RegDisablePredefinedCache").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun RegDisablePredefinedCacheEx(): UInt = proc(procs, 5, "ADVAPI32.dll", "RegDisablePredefinedCacheEx").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun RegConnectRegistryA(lpMachineName: CPointer<*>?, hKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 6, "ADVAPI32.dll", "RegConnectRegistryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpMachineName), address(hKey), address(phkResult)).toUInt()

fun RegConnectRegistryA(lpMachineName: CValuesRef<*>?, hKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegConnectRegistryA(lpMachineName?.getPointer(this), hKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegConnectRegistryW(lpMachineName: CPointer<*>?, hKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 7, "ADVAPI32.dll", "RegConnectRegistryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpMachineName), address(hKey), address(phkResult)).toUInt()

fun RegConnectRegistryW(lpMachineName: CValuesRef<*>?, hKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegConnectRegistryW(lpMachineName?.getPointer(this), hKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegConnectRegistryExA(lpMachineName: CPointer<*>?, hKey: CPointer<*>?, Flags: UInt, phkResult: CPointer<*>?): Int = proc(procs, 8, "ADVAPI32.dll", "RegConnectRegistryExA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpMachineName), address(hKey), Flags.toInt(), address(phkResult))

fun RegConnectRegistryExA(lpMachineName: CValuesRef<*>?, hKey: CValuesRef<*>?, Flags: UInt, phkResult: CValuesRef<*>?): Int = memScoped { RegConnectRegistryExA(lpMachineName?.getPointer(this), hKey?.getPointer(this), Flags, phkResult?.getPointer(this)) }

fun RegConnectRegistryExW(lpMachineName: CPointer<*>?, hKey: CPointer<*>?, Flags: UInt, phkResult: CPointer<*>?): Int = proc(procs, 9, "ADVAPI32.dll", "RegConnectRegistryExW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpMachineName), address(hKey), Flags.toInt(), address(phkResult))

fun RegConnectRegistryExW(lpMachineName: CValuesRef<*>?, hKey: CValuesRef<*>?, Flags: UInt, phkResult: CValuesRef<*>?): Int = memScoped { RegConnectRegistryExW(lpMachineName?.getPointer(this), hKey?.getPointer(this), Flags, phkResult?.getPointer(this)) }

fun RegCreateKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 10, "ADVAPI32.dll", "RegCreateKeyA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(phkResult)).toUInt()

fun RegCreateKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegCreateKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegCreateKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 11, "ADVAPI32.dll", "RegCreateKeyW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(phkResult)).toUInt()

fun RegCreateKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegCreateKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegCreateKeyExA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, Reserved: UInt, lpClass: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?): UInt = proc(procs, 12, "ADVAPI32.dll", "RegCreateKeyExA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), Reserved.toInt(), address(lpClass), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition)).toUInt()

fun RegCreateKeyExA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, Reserved: UInt, lpClass: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?): UInt = memScoped { RegCreateKeyExA(hKey?.getPointer(this), lpSubKey?.getPointer(this), Reserved, lpClass?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this)) }

fun RegCreateKeyExW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, Reserved: UInt, lpClass: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?): UInt = proc(procs, 13, "ADVAPI32.dll", "RegCreateKeyExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), Reserved.toInt(), address(lpClass), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition)).toUInt()

fun RegCreateKeyExW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, Reserved: UInt, lpClass: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?): UInt = memScoped { RegCreateKeyExW(hKey?.getPointer(this), lpSubKey?.getPointer(this), Reserved, lpClass?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this)) }

fun RegCreateKeyTransactedA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, Reserved: UInt, lpClass: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?, hTransaction: CPointer<*>?, pExtendedParemeter: CPointer<*>?): UInt = proc(procs, 14, "ADVAPI32.dll", "RegCreateKeyTransactedA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), Reserved.toInt(), address(lpClass), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition), address(hTransaction), address(pExtendedParemeter)).toUInt()

fun RegCreateKeyTransactedA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, Reserved: UInt, lpClass: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pExtendedParemeter: CValuesRef<*>?): UInt = memScoped { RegCreateKeyTransactedA(hKey?.getPointer(this), lpSubKey?.getPointer(this), Reserved, lpClass?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this), hTransaction?.getPointer(this), pExtendedParemeter?.getPointer(this)) }

fun RegCreateKeyTransactedW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, Reserved: UInt, lpClass: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?, hTransaction: CPointer<*>?, pExtendedParemeter: CPointer<*>?): UInt = proc(procs, 15, "ADVAPI32.dll", "RegCreateKeyTransactedW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), Reserved.toInt(), address(lpClass), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition), address(hTransaction), address(pExtendedParemeter)).toUInt()

fun RegCreateKeyTransactedW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, Reserved: UInt, lpClass: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pExtendedParemeter: CValuesRef<*>?): UInt = memScoped { RegCreateKeyTransactedW(hKey?.getPointer(this), lpSubKey?.getPointer(this), Reserved, lpClass?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this), hTransaction?.getPointer(this), pExtendedParemeter?.getPointer(this)) }

fun RegDeleteKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 16, "ADVAPI32.dll", "RegDeleteKeyA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegDeleteKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegDeleteKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 17, "ADVAPI32.dll", "RegDeleteKeyW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegDeleteKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegDeleteKeyExA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, samDesired: UInt, Reserved: UInt): UInt = proc(procs, 18, "ADVAPI32.dll", "RegDeleteKeyExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hKey), address(lpSubKey), samDesired.toInt(), Reserved.toInt()).toUInt()

fun RegDeleteKeyExA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, samDesired: UInt, Reserved: UInt): UInt = memScoped { RegDeleteKeyExA(hKey?.getPointer(this), lpSubKey?.getPointer(this), samDesired, Reserved) }

fun RegDeleteKeyExW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, samDesired: UInt, Reserved: UInt): UInt = proc(procs, 19, "ADVAPI32.dll", "RegDeleteKeyExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hKey), address(lpSubKey), samDesired.toInt(), Reserved.toInt()).toUInt()

fun RegDeleteKeyExW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, samDesired: UInt, Reserved: UInt): UInt = memScoped { RegDeleteKeyExW(hKey?.getPointer(this), lpSubKey?.getPointer(this), samDesired, Reserved) }

fun RegDeleteKeyTransactedA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, samDesired: UInt, Reserved: UInt, hTransaction: CPointer<*>?, pExtendedParameter: CPointer<*>?): UInt = proc(procs, 20, "ADVAPI32.dll", "RegDeleteKeyTransactedA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), samDesired.toInt(), Reserved.toInt(), address(hTransaction), address(pExtendedParameter)).toUInt()

fun RegDeleteKeyTransactedA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, samDesired: UInt, Reserved: UInt, hTransaction: CValuesRef<*>?, pExtendedParameter: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyTransactedA(hKey?.getPointer(this), lpSubKey?.getPointer(this), samDesired, Reserved, hTransaction?.getPointer(this), pExtendedParameter?.getPointer(this)) }

fun RegDeleteKeyTransactedW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, samDesired: UInt, Reserved: UInt, hTransaction: CPointer<*>?, pExtendedParameter: CPointer<*>?): UInt = proc(procs, 21, "ADVAPI32.dll", "RegDeleteKeyTransactedW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), samDesired.toInt(), Reserved.toInt(), address(hTransaction), address(pExtendedParameter)).toUInt()

fun RegDeleteKeyTransactedW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, samDesired: UInt, Reserved: UInt, hTransaction: CValuesRef<*>?, pExtendedParameter: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyTransactedW(hKey?.getPointer(this), lpSubKey?.getPointer(this), samDesired, Reserved, hTransaction?.getPointer(this), pExtendedParameter?.getPointer(this)) }

fun RegDisableReflectionKey(hBase: CPointer<*>?): UInt = proc(procs, 22, "ADVAPI32.dll", "RegDisableReflectionKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hBase)).toUInt()

fun RegDisableReflectionKey(hBase: CValuesRef<*>?): UInt = memScoped { RegDisableReflectionKey(hBase?.getPointer(this)) }

fun RegEnableReflectionKey(hBase: CPointer<*>?): UInt = proc(procs, 23, "ADVAPI32.dll", "RegEnableReflectionKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hBase)).toUInt()

fun RegEnableReflectionKey(hBase: CValuesRef<*>?): UInt = memScoped { RegEnableReflectionKey(hBase?.getPointer(this)) }

fun RegQueryReflectionKey(hBase: CPointer<*>?, bIsReflectionDisabled: CPointer<*>?): UInt = proc(procs, 24, "ADVAPI32.dll", "RegQueryReflectionKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hBase), address(bIsReflectionDisabled)).toUInt()

fun RegQueryReflectionKey(hBase: CValuesRef<*>?, bIsReflectionDisabled: CValuesRef<*>?): UInt = memScoped { RegQueryReflectionKey(hBase?.getPointer(this), bIsReflectionDisabled?.getPointer(this)) }

fun RegDeleteValueA(hKey: CPointer<*>?, lpValueName: CPointer<*>?): UInt = proc(procs, 25, "ADVAPI32.dll", "RegDeleteValueA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpValueName)).toUInt()

fun RegDeleteValueA(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?): UInt = memScoped { RegDeleteValueA(hKey?.getPointer(this), lpValueName?.getPointer(this)) }

fun RegDeleteValueW(hKey: CPointer<*>?, lpValueName: CPointer<*>?): UInt = proc(procs, 26, "ADVAPI32.dll", "RegDeleteValueW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpValueName)).toUInt()

fun RegDeleteValueW(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?): UInt = memScoped { RegDeleteValueW(hKey?.getPointer(this), lpValueName?.getPointer(this)) }

fun RegEnumKeyA(hKey: CPointer<*>?, dwIndex: UInt, lpName: CPointer<*>?, cchName: UInt): UInt = proc(procs, 27, "ADVAPI32.dll", "RegEnumKeyA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpName), cchName.toInt()).toUInt()

fun RegEnumKeyA(hKey: CValuesRef<*>?, dwIndex: UInt, lpName: CValuesRef<*>?, cchName: UInt): UInt = memScoped { RegEnumKeyA(hKey?.getPointer(this), dwIndex, lpName?.getPointer(this), cchName) }

fun RegEnumKeyW(hKey: CPointer<*>?, dwIndex: UInt, lpName: CPointer<*>?, cchName: UInt): UInt = proc(procs, 28, "ADVAPI32.dll", "RegEnumKeyW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpName), cchName.toInt()).toUInt()

fun RegEnumKeyW(hKey: CValuesRef<*>?, dwIndex: UInt, lpName: CValuesRef<*>?, cchName: UInt): UInt = memScoped { RegEnumKeyW(hKey?.getPointer(this), dwIndex, lpName?.getPointer(this), cchName) }

fun RegEnumKeyExA(hKey: CPointer<*>?, dwIndex: UInt, lpName: CPointer<*>?, lpcchName: CPointer<*>?, lpReserved: CPointer<*>?, lpClass: CPointer<*>?, lpcchClass: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): UInt = proc(procs, 29, "ADVAPI32.dll", "RegEnumKeyExA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpName), address(lpcchName), address(lpReserved), address(lpClass), address(lpcchClass), address(lpftLastWriteTime)).toUInt()

fun RegEnumKeyExA(hKey: CValuesRef<*>?, dwIndex: UInt, lpName: CValuesRef<*>?, lpcchName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpClass: CValuesRef<*>?, lpcchClass: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): UInt = memScoped { RegEnumKeyExA(hKey?.getPointer(this), dwIndex, lpName?.getPointer(this), lpcchName?.getPointer(this), lpReserved?.getPointer(this), lpClass?.getPointer(this), lpcchClass?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun RegEnumKeyExW(hKey: CPointer<*>?, dwIndex: UInt, lpName: CPointer<*>?, lpcchName: CPointer<*>?, lpReserved: CPointer<*>?, lpClass: CPointer<*>?, lpcchClass: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): UInt = proc(procs, 30, "ADVAPI32.dll", "RegEnumKeyExW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpName), address(lpcchName), address(lpReserved), address(lpClass), address(lpcchClass), address(lpftLastWriteTime)).toUInt()

fun RegEnumKeyExW(hKey: CValuesRef<*>?, dwIndex: UInt, lpName: CValuesRef<*>?, lpcchName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpClass: CValuesRef<*>?, lpcchClass: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): UInt = memScoped { RegEnumKeyExW(hKey?.getPointer(this), dwIndex, lpName?.getPointer(this), lpcchName?.getPointer(this), lpReserved?.getPointer(this), lpClass?.getPointer(this), lpcchClass?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun RegEnumValueA(hKey: CPointer<*>?, dwIndex: UInt, lpValueName: CPointer<*>?, lpcchValueName: CPointer<*>?, lpReserved: CPointer<*>?, lpType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 31, "ADVAPI32.dll", "RegEnumValueA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpValueName), address(lpcchValueName), address(lpReserved), address(lpType), address(lpData), address(lpcbData)).toUInt()

fun RegEnumValueA(hKey: CValuesRef<*>?, dwIndex: UInt, lpValueName: CValuesRef<*>?, lpcchValueName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegEnumValueA(hKey?.getPointer(this), dwIndex, lpValueName?.getPointer(this), lpcchValueName?.getPointer(this), lpReserved?.getPointer(this), lpType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegEnumValueW(hKey: CPointer<*>?, dwIndex: UInt, lpValueName: CPointer<*>?, lpcchValueName: CPointer<*>?, lpReserved: CPointer<*>?, lpType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 32, "ADVAPI32.dll", "RegEnumValueW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpValueName), address(lpcchValueName), address(lpReserved), address(lpType), address(lpData), address(lpcbData)).toUInt()

fun RegEnumValueW(hKey: CValuesRef<*>?, dwIndex: UInt, lpValueName: CValuesRef<*>?, lpcchValueName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegEnumValueW(hKey?.getPointer(this), dwIndex, lpValueName?.getPointer(this), lpcchValueName?.getPointer(this), lpReserved?.getPointer(this), lpType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegFlushKey(hKey: CPointer<*>?): UInt = proc(procs, 33, "ADVAPI32.dll", "RegFlushKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hKey)).toUInt()

fun RegFlushKey(hKey: CValuesRef<*>?): UInt = memScoped { RegFlushKey(hKey?.getPointer(this)) }

fun RegGetKeySecurity(hKey: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 34, "ADVAPI32.dll", "RegGetKeySecurity").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hKey), SecurityInformation.toInt(), address(pSecurityDescriptor), address(lpcbSecurityDescriptor)).toUInt()

fun RegGetKeySecurity(hKey: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { RegGetKeySecurity(hKey?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this)) }

fun RegLoadKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpFile: CPointer<*>?): UInt = proc(procs, 35, "ADVAPI32.dll", "RegLoadKeyA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpFile)).toUInt()

fun RegLoadKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpFile: CValuesRef<*>?): UInt = memScoped { RegLoadKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpFile?.getPointer(this)) }

fun RegLoadKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpFile: CPointer<*>?): UInt = proc(procs, 36, "ADVAPI32.dll", "RegLoadKeyW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpFile)).toUInt()

fun RegLoadKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpFile: CValuesRef<*>?): UInt = memScoped { RegLoadKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpFile?.getPointer(this)) }

fun RegNotifyChangeKeyValue(hKey: CPointer<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt, hEvent: CPointer<*>?, fAsynchronous: Int): UInt = proc(procs, 37, "ADVAPI32.dll", "RegNotifyChangeKeyValue").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(hKey), bWatchSubtree, dwNotifyFilter.toInt(), address(hEvent), fAsynchronous).toUInt()

fun RegNotifyChangeKeyValue(hKey: CValuesRef<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt, hEvent: CValuesRef<*>?, fAsynchronous: Int): UInt = memScoped { RegNotifyChangeKeyValue(hKey?.getPointer(this), bWatchSubtree, dwNotifyFilter, hEvent?.getPointer(this), fAsynchronous) }

fun RegOpenKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 38, "ADVAPI32.dll", "RegOpenKeyA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(phkResult)).toUInt()

fun RegOpenKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegOpenKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, phkResult: CPointer<*>?): UInt = proc(procs, 39, "ADVAPI32.dll", "RegOpenKeyW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(phkResult)).toUInt()

fun RegOpenKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this), phkResult?.getPointer(this)) }

fun RegOpenKeyExA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CPointer<*>?): UInt = proc(procs, 40, "ADVAPI32.dll", "RegOpenKeyExA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hKey), address(lpSubKey), ulOptions.toInt(), samDesired.toInt(), address(phkResult)).toUInt()

fun RegOpenKeyExA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenKeyExA(hKey?.getPointer(this), lpSubKey?.getPointer(this), ulOptions, samDesired, phkResult?.getPointer(this)) }

fun RegOpenKeyExW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CPointer<*>?): UInt = proc(procs, 41, "ADVAPI32.dll", "RegOpenKeyExW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hKey), address(lpSubKey), ulOptions.toInt(), samDesired.toInt(), address(phkResult)).toUInt()

fun RegOpenKeyExW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CValuesRef<*>?): UInt = memScoped { RegOpenKeyExW(hKey?.getPointer(this), lpSubKey?.getPointer(this), ulOptions, samDesired, phkResult?.getPointer(this)) }

fun RegOpenKeyTransactedA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CPointer<*>?, hTransaction: CPointer<*>?, pExtendedParemeter: CPointer<*>?): UInt = proc(procs, 42, "ADVAPI32.dll", "RegOpenKeyTransactedA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), ulOptions.toInt(), samDesired.toInt(), address(phkResult), address(hTransaction), address(pExtendedParemeter)).toUInt()

fun RegOpenKeyTransactedA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pExtendedParemeter: CValuesRef<*>?): UInt = memScoped { RegOpenKeyTransactedA(hKey?.getPointer(this), lpSubKey?.getPointer(this), ulOptions, samDesired, phkResult?.getPointer(this), hTransaction?.getPointer(this), pExtendedParemeter?.getPointer(this)) }

fun RegOpenKeyTransactedW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CPointer<*>?, hTransaction: CPointer<*>?, pExtendedParemeter: CPointer<*>?): UInt = proc(procs, 43, "ADVAPI32.dll", "RegOpenKeyTransactedW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), ulOptions.toInt(), samDesired.toInt(), address(phkResult), address(hTransaction), address(pExtendedParemeter)).toUInt()

fun RegOpenKeyTransactedW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, ulOptions: UInt, samDesired: UInt, phkResult: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pExtendedParemeter: CValuesRef<*>?): UInt = memScoped { RegOpenKeyTransactedW(hKey?.getPointer(this), lpSubKey?.getPointer(this), ulOptions, samDesired, phkResult?.getPointer(this), hTransaction?.getPointer(this), pExtendedParemeter?.getPointer(this)) }

fun RegQueryInfoKeyA(hKey: CPointer<*>?, lpClass: CPointer<*>?, lpcchClass: CPointer<*>?, lpReserved: CPointer<*>?, lpcSubKeys: CPointer<*>?, lpcbMaxSubKeyLen: CPointer<*>?, lpcbMaxClassLen: CPointer<*>?, lpcValues: CPointer<*>?, lpcbMaxValueNameLen: CPointer<*>?, lpcbMaxValueLen: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): UInt = proc(procs, 44, "ADVAPI32.dll", "RegQueryInfoKeyA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpClass), address(lpcchClass), address(lpReserved), address(lpcSubKeys), address(lpcbMaxSubKeyLen), address(lpcbMaxClassLen), address(lpcValues), address(lpcbMaxValueNameLen), address(lpcbMaxValueLen), address(lpcbSecurityDescriptor), address(lpftLastWriteTime)).toUInt()

fun RegQueryInfoKeyA(hKey: CValuesRef<*>?, lpClass: CValuesRef<*>?, lpcchClass: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpcSubKeys: CValuesRef<*>?, lpcbMaxSubKeyLen: CValuesRef<*>?, lpcbMaxClassLen: CValuesRef<*>?, lpcValues: CValuesRef<*>?, lpcbMaxValueNameLen: CValuesRef<*>?, lpcbMaxValueLen: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): UInt = memScoped { RegQueryInfoKeyA(hKey?.getPointer(this), lpClass?.getPointer(this), lpcchClass?.getPointer(this), lpReserved?.getPointer(this), lpcSubKeys?.getPointer(this), lpcbMaxSubKeyLen?.getPointer(this), lpcbMaxClassLen?.getPointer(this), lpcValues?.getPointer(this), lpcbMaxValueNameLen?.getPointer(this), lpcbMaxValueLen?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun RegQueryInfoKeyW(hKey: CPointer<*>?, lpClass: CPointer<*>?, lpcchClass: CPointer<*>?, lpReserved: CPointer<*>?, lpcSubKeys: CPointer<*>?, lpcbMaxSubKeyLen: CPointer<*>?, lpcbMaxClassLen: CPointer<*>?, lpcValues: CPointer<*>?, lpcbMaxValueNameLen: CPointer<*>?, lpcbMaxValueLen: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): UInt = proc(procs, 45, "ADVAPI32.dll", "RegQueryInfoKeyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpClass), address(lpcchClass), address(lpReserved), address(lpcSubKeys), address(lpcbMaxSubKeyLen), address(lpcbMaxClassLen), address(lpcValues), address(lpcbMaxValueNameLen), address(lpcbMaxValueLen), address(lpcbSecurityDescriptor), address(lpftLastWriteTime)).toUInt()

fun RegQueryInfoKeyW(hKey: CValuesRef<*>?, lpClass: CValuesRef<*>?, lpcchClass: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpcSubKeys: CValuesRef<*>?, lpcbMaxSubKeyLen: CValuesRef<*>?, lpcbMaxClassLen: CValuesRef<*>?, lpcValues: CValuesRef<*>?, lpcbMaxValueNameLen: CValuesRef<*>?, lpcbMaxValueLen: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): UInt = memScoped { RegQueryInfoKeyW(hKey?.getPointer(this), lpClass?.getPointer(this), lpcchClass?.getPointer(this), lpReserved?.getPointer(this), lpcSubKeys?.getPointer(this), lpcbMaxSubKeyLen?.getPointer(this), lpcbMaxClassLen?.getPointer(this), lpcValues?.getPointer(this), lpcbMaxValueNameLen?.getPointer(this), lpcbMaxValueLen?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun RegQueryValueA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 46, "ADVAPI32.dll", "RegQueryValueA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpData), address(lpcbData)).toUInt()

fun RegQueryValueA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegQueryValueA(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegQueryValueW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 47, "ADVAPI32.dll", "RegQueryValueW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpData), address(lpcbData)).toUInt()

fun RegQueryValueW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegQueryValueW(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegQueryMultipleValuesA(hKey: CPointer<*>?, val_list: CPointer<*>?, num_vals: UInt, lpValueBuf: CPointer<*>?, ldwTotsize: CPointer<*>?): UInt = proc(procs, 48, "ADVAPI32.dll", "RegQueryMultipleValuesA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hKey), address(val_list), num_vals.toInt(), address(lpValueBuf), address(ldwTotsize)).toUInt()

fun RegQueryMultipleValuesA(hKey: CValuesRef<*>?, val_list: CValuesRef<*>?, num_vals: UInt, lpValueBuf: CValuesRef<*>?, ldwTotsize: CValuesRef<*>?): UInt = memScoped { RegQueryMultipleValuesA(hKey?.getPointer(this), val_list?.getPointer(this), num_vals, lpValueBuf?.getPointer(this), ldwTotsize?.getPointer(this)) }

fun RegQueryMultipleValuesW(hKey: CPointer<*>?, val_list: CPointer<*>?, num_vals: UInt, lpValueBuf: CPointer<*>?, ldwTotsize: CPointer<*>?): UInt = proc(procs, 49, "ADVAPI32.dll", "RegQueryMultipleValuesW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hKey), address(val_list), num_vals.toInt(), address(lpValueBuf), address(ldwTotsize)).toUInt()

fun RegQueryMultipleValuesW(hKey: CValuesRef<*>?, val_list: CValuesRef<*>?, num_vals: UInt, lpValueBuf: CValuesRef<*>?, ldwTotsize: CValuesRef<*>?): UInt = memScoped { RegQueryMultipleValuesW(hKey?.getPointer(this), val_list?.getPointer(this), num_vals, lpValueBuf?.getPointer(this), ldwTotsize?.getPointer(this)) }

fun RegQueryValueExA(hKey: CPointer<*>?, lpValueName: CPointer<*>?, lpReserved: CPointer<*>?, lpType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 50, "ADVAPI32.dll", "RegQueryValueExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpValueName), address(lpReserved), address(lpType), address(lpData), address(lpcbData)).toUInt()

fun RegQueryValueExA(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegQueryValueExA(hKey?.getPointer(this), lpValueName?.getPointer(this), lpReserved?.getPointer(this), lpType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegQueryValueExW(hKey: CPointer<*>?, lpValueName: CPointer<*>?, lpReserved: CPointer<*>?, lpType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 51, "ADVAPI32.dll", "RegQueryValueExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpValueName), address(lpReserved), address(lpType), address(lpData), address(lpcbData)).toUInt()

fun RegQueryValueExW(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, lpReserved: CValuesRef<*>?, lpType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { RegQueryValueExW(hKey?.getPointer(this), lpValueName?.getPointer(this), lpReserved?.getPointer(this), lpType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun RegReplaceKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpNewFile: CPointer<*>?, lpOldFile: CPointer<*>?): UInt = proc(procs, 52, "ADVAPI32.dll", "RegReplaceKeyA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpNewFile), address(lpOldFile)).toUInt()

fun RegReplaceKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpNewFile: CValuesRef<*>?, lpOldFile: CValuesRef<*>?): UInt = memScoped { RegReplaceKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpNewFile?.getPointer(this), lpOldFile?.getPointer(this)) }

fun RegReplaceKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpNewFile: CPointer<*>?, lpOldFile: CPointer<*>?): UInt = proc(procs, 53, "ADVAPI32.dll", "RegReplaceKeyW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpNewFile), address(lpOldFile)).toUInt()

fun RegReplaceKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpNewFile: CValuesRef<*>?, lpOldFile: CValuesRef<*>?): UInt = memScoped { RegReplaceKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpNewFile?.getPointer(this), lpOldFile?.getPointer(this)) }

fun RegRestoreKeyA(hKey: CPointer<*>?, lpFile: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 54, "ADVAPI32.dll", "RegRestoreKeyA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hKey), address(lpFile), dwFlags.toInt()).toUInt()

fun RegRestoreKeyA(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { RegRestoreKeyA(hKey?.getPointer(this), lpFile?.getPointer(this), dwFlags) }

fun RegRestoreKeyW(hKey: CPointer<*>?, lpFile: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 55, "ADVAPI32.dll", "RegRestoreKeyW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hKey), address(lpFile), dwFlags.toInt()).toUInt()

fun RegRestoreKeyW(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { RegRestoreKeyW(hKey?.getPointer(this), lpFile?.getPointer(this), dwFlags) }

fun RegRenameKey(hKey: CPointer<*>?, lpSubKeyName: CPointer<*>?, lpNewKeyName: CPointer<*>?): UInt = proc(procs, 56, "ADVAPI32.dll", "RegRenameKey").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKeyName), address(lpNewKeyName)).toUInt()

fun RegRenameKey(hKey: CValuesRef<*>?, lpSubKeyName: CValuesRef<*>?, lpNewKeyName: CValuesRef<*>?): UInt = memScoped { RegRenameKey(hKey?.getPointer(this), lpSubKeyName?.getPointer(this), lpNewKeyName?.getPointer(this)) }

fun RegSaveKeyA(hKey: CPointer<*>?, lpFile: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): UInt = proc(procs, 57, "ADVAPI32.dll", "RegSaveKeyA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpFile), address(lpSecurityAttributes)).toUInt()

fun RegSaveKeyA(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): UInt = memScoped { RegSaveKeyA(hKey?.getPointer(this), lpFile?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun RegSaveKeyW(hKey: CPointer<*>?, lpFile: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): UInt = proc(procs, 58, "ADVAPI32.dll", "RegSaveKeyW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpFile), address(lpSecurityAttributes)).toUInt()

fun RegSaveKeyW(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): UInt = memScoped { RegSaveKeyW(hKey?.getPointer(this), lpFile?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun RegSetKeySecurity(hKey: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 59, "ADVAPI32.dll", "RegSetKeySecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hKey), SecurityInformation.toInt(), address(pSecurityDescriptor)).toUInt()

fun RegSetKeySecurity(hKey: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { RegSetKeySecurity(hKey?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun RegSetValueA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 60, "ADVAPI32.dll", "RegSetValueA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpSubKey), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetValueA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetValueA(hKey?.getPointer(this), lpSubKey?.getPointer(this), dwType, lpData?.getPointer(this), cbData) }

fun RegSetValueW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 61, "ADVAPI32.dll", "RegSetValueW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpSubKey), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetValueW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetValueW(hKey?.getPointer(this), lpSubKey?.getPointer(this), dwType, lpData?.getPointer(this), cbData) }

fun RegSetValueExA(hKey: CPointer<*>?, lpValueName: CPointer<*>?, Reserved: UInt, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 62, "ADVAPI32.dll", "RegSetValueExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpValueName), Reserved.toInt(), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetValueExA(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, Reserved: UInt, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetValueExA(hKey?.getPointer(this), lpValueName?.getPointer(this), Reserved, dwType, lpData?.getPointer(this), cbData) }

fun RegSetValueExW(hKey: CPointer<*>?, lpValueName: CPointer<*>?, Reserved: UInt, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 63, "ADVAPI32.dll", "RegSetValueExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpValueName), Reserved.toInt(), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetValueExW(hKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, Reserved: UInt, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetValueExW(hKey?.getPointer(this), lpValueName?.getPointer(this), Reserved, dwType, lpData?.getPointer(this), cbData) }

fun RegUnLoadKeyA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 64, "ADVAPI32.dll", "RegUnLoadKeyA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegUnLoadKeyA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegUnLoadKeyA(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegUnLoadKeyW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 65, "ADVAPI32.dll", "RegUnLoadKeyW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegUnLoadKeyW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegUnLoadKeyW(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegDeleteKeyValueA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValueName: CPointer<*>?): UInt = proc(procs, 66, "ADVAPI32.dll", "RegDeleteKeyValueA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpValueName)).toUInt()

fun RegDeleteKeyValueA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyValueA(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpValueName?.getPointer(this)) }

fun RegDeleteKeyValueW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValueName: CPointer<*>?): UInt = proc(procs, 67, "ADVAPI32.dll", "RegDeleteKeyValueW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpValueName)).toUInt()

fun RegDeleteKeyValueW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?): UInt = memScoped { RegDeleteKeyValueW(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpValueName?.getPointer(this)) }

fun RegSetKeyValueA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValueName: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 68, "ADVAPI32.dll", "RegSetKeyValueA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpValueName), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetKeyValueA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetKeyValueA(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpValueName?.getPointer(this), dwType, lpData?.getPointer(this), cbData) }

fun RegSetKeyValueW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValueName: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 69, "ADVAPI32.dll", "RegSetKeyValueW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpValueName), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun RegSetKeyValueW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValueName: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { RegSetKeyValueW(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpValueName?.getPointer(this), dwType, lpData?.getPointer(this), cbData) }

fun RegDeleteTreeA(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 70, "ADVAPI32.dll", "RegDeleteTreeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegDeleteTreeA(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegDeleteTreeA(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegDeleteTreeW(hKey: CPointer<*>?, lpSubKey: CPointer<*>?): UInt = proc(procs, 71, "ADVAPI32.dll", "RegDeleteTreeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey)).toUInt()

fun RegDeleteTreeW(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?): UInt = memScoped { RegDeleteTreeW(hKey?.getPointer(this), lpSubKey?.getPointer(this)) }

fun RegCopyTreeA(hKeySrc: CPointer<*>?, lpSubKey: CPointer<*>?, hKeyDest: CPointer<*>?): UInt = proc(procs, 72, "ADVAPI32.dll", "RegCopyTreeA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKeySrc), address(lpSubKey), address(hKeyDest)).toUInt()

fun RegCopyTreeA(hKeySrc: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, hKeyDest: CValuesRef<*>?): UInt = memScoped { RegCopyTreeA(hKeySrc?.getPointer(this), lpSubKey?.getPointer(this), hKeyDest?.getPointer(this)) }

fun RegGetValueA(hkey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValue: CPointer<*>?, dwFlags: UInt, pdwType: CPointer<*>?, pvData: CPointer<*>?, pcbData: CPointer<*>?): UInt = proc(procs, 73, "ADVAPI32.dll", "RegGetValueA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hkey), address(lpSubKey), address(lpValue), dwFlags.toInt(), address(pdwType), address(pvData), address(pcbData)).toUInt()

fun RegGetValueA(hkey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValue: CValuesRef<*>?, dwFlags: UInt, pdwType: CValuesRef<*>?, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): UInt = memScoped { RegGetValueA(hkey?.getPointer(this), lpSubKey?.getPointer(this), lpValue?.getPointer(this), dwFlags, pdwType?.getPointer(this), pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun RegGetValueW(hkey: CPointer<*>?, lpSubKey: CPointer<*>?, lpValue: CPointer<*>?, dwFlags: UInt, pdwType: CPointer<*>?, pvData: CPointer<*>?, pcbData: CPointer<*>?): UInt = proc(procs, 74, "ADVAPI32.dll", "RegGetValueW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hkey), address(lpSubKey), address(lpValue), dwFlags.toInt(), address(pdwType), address(pvData), address(pcbData)).toUInt()

fun RegGetValueW(hkey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpValue: CValuesRef<*>?, dwFlags: UInt, pdwType: CValuesRef<*>?, pvData: CValuesRef<*>?, pcbData: CValuesRef<*>?): UInt = memScoped { RegGetValueW(hkey?.getPointer(this), lpSubKey?.getPointer(this), lpValue?.getPointer(this), dwFlags, pdwType?.getPointer(this), pvData?.getPointer(this), pcbData?.getPointer(this)) }

fun RegCopyTreeW(hKeySrc: CPointer<*>?, lpSubKey: CPointer<*>?, hKeyDest: CPointer<*>?): UInt = proc(procs, 75, "ADVAPI32.dll", "RegCopyTreeW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKeySrc), address(lpSubKey), address(hKeyDest)).toUInt()

fun RegCopyTreeW(hKeySrc: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, hKeyDest: CValuesRef<*>?): UInt = memScoped { RegCopyTreeW(hKeySrc?.getPointer(this), lpSubKey?.getPointer(this), hKeyDest?.getPointer(this)) }

fun RegLoadMUIStringA(hKey: CPointer<*>?, pszValue: CPointer<*>?, pszOutBuf: CPointer<*>?, cbOutBuf: UInt, pcbData: CPointer<*>?, Flags: UInt, pszDirectory: CPointer<*>?): UInt = proc(procs, 76, "ADVAPI32.dll", "RegLoadMUIStringA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hKey), address(pszValue), address(pszOutBuf), cbOutBuf.toInt(), address(pcbData), Flags.toInt(), address(pszDirectory)).toUInt()

fun RegLoadMUIStringA(hKey: CValuesRef<*>?, pszValue: CValuesRef<*>?, pszOutBuf: CValuesRef<*>?, cbOutBuf: UInt, pcbData: CValuesRef<*>?, Flags: UInt, pszDirectory: CValuesRef<*>?): UInt = memScoped { RegLoadMUIStringA(hKey?.getPointer(this), pszValue?.getPointer(this), pszOutBuf?.getPointer(this), cbOutBuf, pcbData?.getPointer(this), Flags, pszDirectory?.getPointer(this)) }

fun RegLoadMUIStringW(hKey: CPointer<*>?, pszValue: CPointer<*>?, pszOutBuf: CPointer<*>?, cbOutBuf: UInt, pcbData: CPointer<*>?, Flags: UInt, pszDirectory: CPointer<*>?): UInt = proc(procs, 77, "ADVAPI32.dll", "RegLoadMUIStringW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hKey), address(pszValue), address(pszOutBuf), cbOutBuf.toInt(), address(pcbData), Flags.toInt(), address(pszDirectory)).toUInt()

fun RegLoadMUIStringW(hKey: CValuesRef<*>?, pszValue: CValuesRef<*>?, pszOutBuf: CValuesRef<*>?, cbOutBuf: UInt, pcbData: CValuesRef<*>?, Flags: UInt, pszDirectory: CValuesRef<*>?): UInt = memScoped { RegLoadMUIStringW(hKey?.getPointer(this), pszValue?.getPointer(this), pszOutBuf?.getPointer(this), cbOutBuf, pcbData?.getPointer(this), Flags, pszDirectory?.getPointer(this)) }

fun RegLoadAppKeyA(lpFile: CPointer<*>?, phkResult: CPointer<*>?, samDesired: UInt, dwOptions: UInt, Reserved: UInt): UInt = proc(procs, 78, "ADVAPI32.dll", "RegLoadAppKeyA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpFile), address(phkResult), samDesired.toInt(), dwOptions.toInt(), Reserved.toInt()).toUInt()

fun RegLoadAppKeyA(lpFile: CValuesRef<*>?, phkResult: CValuesRef<*>?, samDesired: UInt, dwOptions: UInt, Reserved: UInt): UInt = memScoped { RegLoadAppKeyA(lpFile?.getPointer(this), phkResult?.getPointer(this), samDesired, dwOptions, Reserved) }

fun RegLoadAppKeyW(lpFile: CPointer<*>?, phkResult: CPointer<*>?, samDesired: UInt, dwOptions: UInt, Reserved: UInt): UInt = proc(procs, 79, "ADVAPI32.dll", "RegLoadAppKeyW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpFile), address(phkResult), samDesired.toInt(), dwOptions.toInt(), Reserved.toInt()).toUInt()

fun RegLoadAppKeyW(lpFile: CValuesRef<*>?, phkResult: CValuesRef<*>?, samDesired: UInt, dwOptions: UInt, Reserved: UInt): UInt = memScoped { RegLoadAppKeyW(lpFile?.getPointer(this), phkResult?.getPointer(this), samDesired, dwOptions, Reserved) }

fun RegSaveKeyExA(hKey: CPointer<*>?, lpFile: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, Flags: UInt): UInt = proc(procs, 80, "ADVAPI32.dll", "RegSaveKeyExA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hKey), address(lpFile), address(lpSecurityAttributes), Flags.toInt()).toUInt()

fun RegSaveKeyExA(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, Flags: UInt): UInt = memScoped { RegSaveKeyExA(hKey?.getPointer(this), lpFile?.getPointer(this), lpSecurityAttributes?.getPointer(this), Flags) }

fun RegSaveKeyExW(hKey: CPointer<*>?, lpFile: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, Flags: UInt): UInt = proc(procs, 81, "ADVAPI32.dll", "RegSaveKeyExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hKey), address(lpFile), address(lpSecurityAttributes), Flags.toInt()).toUInt()

fun RegSaveKeyExW(hKey: CValuesRef<*>?, lpFile: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, Flags: UInt): UInt = memScoped { RegSaveKeyExW(hKey?.getPointer(this), lpFile?.getPointer(this), lpSecurityAttributes?.getPointer(this), Flags) }

fun GetRegistryValueWithFallbackW(hkeyPrimary: CPointer<*>?, pwszPrimarySubKey: CPointer<*>?, hkeyFallback: CPointer<*>?, pwszFallbackSubKey: CPointer<*>?, pwszValue: CPointer<*>?, dwFlags: UInt, pdwType: CPointer<*>?, pvData: CPointer<*>?, cbDataIn: UInt, pcbDataOut: CPointer<*>?): UInt = proc(procs, 82, "api-ms-win-core-state-helpers-l1-1-0.dll", "GetRegistryValueWithFallbackW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(hkeyPrimary), address(pwszPrimarySubKey), address(hkeyFallback), address(pwszFallbackSubKey), address(pwszValue), dwFlags.toInt(), address(pdwType), address(pvData), cbDataIn.toInt(), address(pcbDataOut)).toUInt()

fun GetRegistryValueWithFallbackW(hkeyPrimary: CValuesRef<*>?, pwszPrimarySubKey: CValuesRef<*>?, hkeyFallback: CValuesRef<*>?, pwszFallbackSubKey: CValuesRef<*>?, pwszValue: CValuesRef<*>?, dwFlags: UInt, pdwType: CValuesRef<*>?, pvData: CValuesRef<*>?, cbDataIn: UInt, pcbDataOut: CValuesRef<*>?): UInt = memScoped { GetRegistryValueWithFallbackW(hkeyPrimary?.getPointer(this), pwszPrimarySubKey?.getPointer(this), hkeyFallback?.getPointer(this), pwszFallbackSubKey?.getPointer(this), pwszValue?.getPointer(this), dwFlags, pdwType?.getPointer(this), pvData?.getPointer(this), cbDataIn, pcbDataOut?.getPointer(this)) }

class DSKTLSYSTEMTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var wYear: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wMonth: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wDayOfWeek: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wDay: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wHour: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wMinute: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wSecond: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wMilliseconds: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var wResult: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

typealias HKEY = COpaquePointer?

class PVALUEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pv_valuename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pv_valuelen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pv_value_context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pv_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class PVALUEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pv_valuename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pv_valuelen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pv_value_context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pv_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias REG_CREATE_KEY_DISPOSITION = UInt

const val REG_CREATED_NEW_KEY: UInt = 0x1u

const val REG_OPENED_EXISTING_KEY: UInt = 0x2u

typealias REG_NOTIFY_FILTER = UInt

const val REG_NOTIFY_CHANGE_NAME: UInt = 0x1u

const val REG_NOTIFY_CHANGE_ATTRIBUTES: UInt = 0x2u

const val REG_NOTIFY_CHANGE_LAST_SET: UInt = 0x4u

const val REG_NOTIFY_CHANGE_SECURITY: UInt = 0x8u

const val REG_NOTIFY_THREAD_AGNOSTIC: UInt = 0x10000000u

typealias REG_OPEN_CREATE_OPTIONS = UInt

const val REG_OPTION_RESERVED: UInt = 0x0u

const val REG_OPTION_NON_VOLATILE: UInt = 0x0u

const val REG_OPTION_VOLATILE: UInt = 0x1u

const val REG_OPTION_CREATE_LINK: UInt = 0x2u

const val REG_OPTION_BACKUP_RESTORE: UInt = 0x4u

const val REG_OPTION_OPEN_LINK: UInt = 0x8u

const val REG_OPTION_DONT_VIRTUALIZE: UInt = 0x10u

class REG_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pi_R0_1val: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pi_R0_allvals: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pi_R3_1val: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pi_R3_allvals: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pi_flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pi_key_context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias REG_RESTORE_KEY_FLAGS = Int

const val REG_FORCE_RESTORE: Int = 8

const val REG_WHOLE_HIVE_VOLATILE: Int = 1

typealias REG_ROUTINE_FLAGS = UInt

const val RRF_RT_DWORD: UInt = 0x18u

const val RRF_RT_QWORD: UInt = 0x48u

const val RRF_RT_REG_NONE: UInt = 0x1u

const val RRF_RT_REG_SZ: UInt = 0x2u

const val RRF_RT_REG_EXPAND_SZ: UInt = 0x4u

const val RRF_RT_REG_BINARY: UInt = 0x8u

const val RRF_RT_REG_DWORD: UInt = 0x10u

const val RRF_RT_REG_MULTI_SZ: UInt = 0x20u

const val RRF_RT_REG_QWORD: UInt = 0x40u

const val RRF_RT_ANY: UInt = 0xffffu

const val RRF_SUBKEY_WOW6464KEY: UInt = 0x10000u

const val RRF_SUBKEY_WOW6432KEY: UInt = 0x20000u

const val RRF_WOW64_MASK: UInt = 0x30000u

const val RRF_NOEXPAND: UInt = 0x10000000u

const val RRF_ZEROONFAILURE: UInt = 0x20000000u

typealias REG_SAM_FLAGS = UInt

const val KEY_QUERY_VALUE: UInt = 0x1u

const val KEY_SET_VALUE: UInt = 0x2u

const val KEY_CREATE_SUB_KEY: UInt = 0x4u

const val KEY_ENUMERATE_SUB_KEYS: UInt = 0x8u

const val KEY_NOTIFY: UInt = 0x10u

const val KEY_CREATE_LINK: UInt = 0x20u

const val KEY_WOW64_32KEY: UInt = 0x200u

const val KEY_WOW64_64KEY: UInt = 0x100u

const val KEY_WOW64_RES: UInt = 0x300u

const val KEY_READ: UInt = 0x20019u

const val KEY_WRITE: UInt = 0x20006u

const val KEY_EXECUTE: UInt = 0x20019u

const val KEY_ALL_ACCESS: UInt = 0xf003fu

typealias REG_SAVE_FORMAT = UInt

const val REG_STANDARD_FORMAT: UInt = 0x1u

const val REG_LATEST_FORMAT: UInt = 0x2u

const val REG_NO_COMPRESSION: UInt = 0x4u

typealias REG_VALUE_TYPE = UInt

const val REG_NONE: UInt = 0x0u

const val REG_SZ: UInt = 0x1u

const val REG_EXPAND_SZ: UInt = 0x2u

const val REG_BINARY: UInt = 0x3u

const val REG_DWORD: UInt = 0x4u

const val REG_DWORD_LITTLE_ENDIAN: UInt = 0x4u

const val REG_DWORD_BIG_ENDIAN: UInt = 0x5u

const val REG_LINK: UInt = 0x6u

const val REG_MULTI_SZ: UInt = 0x7u

const val REG_RESOURCE_LIST: UInt = 0x8u

const val REG_FULL_RESOURCE_DESCRIPTOR: UInt = 0x9u

const val REG_RESOURCE_REQUIREMENTS_LIST: UInt = 0xau

const val REG_QWORD: UInt = 0xbu

const val REG_QWORD_LITTLE_ENDIAN: UInt = 0xbu

class VALENTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ve_valuename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ve_valuelen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ve_valueptr: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ve_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class VALENTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ve_valuename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ve_valuelen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ve_valueptr: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ve_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class val_context(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var valuelen: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var value_context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var val_buff_ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

