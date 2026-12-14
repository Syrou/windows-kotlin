@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.applicationinstallationandservicing

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(322)

class ACTCTXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wLangId: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var lpAssemblyDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpResourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpApplicationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class ACTCTXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wLangId: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var lpAssemblyDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpResourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpApplicationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias ACTCTX_COMPATIBILITY_ELEMENT_TYPE = Int

const val ACTCTX_COMPATIBILITY_ELEMENT_TYPE_UNKNOWN: Int = 0

const val ACTCTX_COMPATIBILITY_ELEMENT_TYPE_OS: Int = 1

const val ACTCTX_COMPATIBILITY_ELEMENT_TYPE_MITIGATION: Int = 2

const val ACTCTX_COMPATIBILITY_ELEMENT_TYPE_MAXVERSIONTESTED: Int = 3

typealias ACTCTX_REQUESTED_RUN_LEVEL = Int

const val ACTCTX_RUN_LEVEL_UNSPECIFIED: Int = 0

const val ACTCTX_RUN_LEVEL_AS_INVOKER: Int = 1

const val ACTCTX_RUN_LEVEL_HIGHEST_AVAILABLE: Int = 2

const val ACTCTX_RUN_LEVEL_REQUIRE_ADMIN: Int = 3

const val ACTCTX_RUN_LEVEL_NUMBERS: Int = 4

class ACTCTX_SECTION_KEYED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulDataFormatVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpSectionGlobalData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulSectionGlobalDataLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpSectionBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulSectionTotalLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ulAssemblyRosterIndex: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val AssemblyMetadata: windows.win32.system.windowsprogramming.ACTCTX_SECTION_KEYED_DATA_ASSEMBLY_METADATA get() = memberAt(72L)
}

class ACTIVATION_CONTEXT_ASSEMBLY_DETAILED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulEncodedAssemblyIdentityLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulManifestPathType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulManifestPathLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var liManifestLastWriteTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ulPolicyPathType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulPolicyPathLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var liPolicyLastWriteTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var ulMetadataSatelliteRosterIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulManifestVersionMajor: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulManifestVersionMinor: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulPolicyVersionMajor: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulPolicyVersionMinor: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulAssemblyDirectoryNameLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var lpAssemblyEncodedAssemblyIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpAssemblyManifestPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpAssemblyPolicyPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpAssemblyDirectoryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ulFileCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class ACTIVATION_CONTEXT_COMPATIBILITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ElementCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Elements: CPointer<COMPATIBILITY_CONTEXT_ELEMENT> get() = arrayMemberAt(8L)
}

class ACTIVATION_CONTEXT_DETAILED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFormatVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulAssemblyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulRootManifestPathType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulRootManifestPathChars: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulRootConfigurationPathType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulRootConfigurationPathChars: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulAppDirPathType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulAppDirPathChars: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpRootManifestPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpRootConfigurationPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpAppDirPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class ACTIVATION_CONTEXT_QUERY_INDEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulAssemblyIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFileIndexInAssembly: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ACTIVATION_CONTEXT_RUN_LEVEL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RunLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var UiAccess: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ADVERTISEFLAGS = Int

const val ADVERTISEFLAGS_MACHINEASSIGN: Int = 0

const val ADVERTISEFLAGS_USERASSIGN: Int = 1

typealias ASM_BIND_FLAGS = Int

const val ASM_BINDF_FORCE_CACHE_INSTALL: Int = 1

const val ASM_BINDF_RFS_INTEGRITY_CHECK: Int = 2

const val ASM_BINDF_RFS_MODULE_CHECK: Int = 4

const val ASM_BINDF_BINPATH_PROBE_ONLY: Int = 8

const val ASM_BINDF_SHARED_BINPATH_HINT: Int = 16

const val ASM_BINDF_PARENT_ASM_HINT: Int = 32

typealias ASM_CMP_FLAGS = Int

const val ASM_CMPF_NAME: Int = 1

const val ASM_CMPF_MAJOR_VERSION: Int = 2

const val ASM_CMPF_MINOR_VERSION: Int = 4

const val ASM_CMPF_BUILD_NUMBER: Int = 8

const val ASM_CMPF_REVISION_NUMBER: Int = 16

const val ASM_CMPF_PUBLIC_KEY_TOKEN: Int = 32

const val ASM_CMPF_CULTURE: Int = 64

const val ASM_CMPF_CUSTOM: Int = 128

const val ASM_CMPF_ALL: Int = 255

const val ASM_CMPF_DEFAULT: Int = 256

typealias ASM_DISPLAY_FLAGS = Int

const val ASM_DISPLAYF_VERSION: Int = 1

const val ASM_DISPLAYF_CULTURE: Int = 2

const val ASM_DISPLAYF_PUBLIC_KEY_TOKEN: Int = 4

const val ASM_DISPLAYF_PUBLIC_KEY: Int = 8

const val ASM_DISPLAYF_CUSTOM: Int = 16

const val ASM_DISPLAYF_PROCESSORARCHITECTURE: Int = 32

const val ASM_DISPLAYF_LANGUAGEID: Int = 64

typealias ASM_NAME = Int

const val ASM_NAME_PUBLIC_KEY: Int = 0

const val ASM_NAME_PUBLIC_KEY_TOKEN: Int = 1

const val ASM_NAME_HASH_VALUE: Int = 2

const val ASM_NAME_NAME: Int = 3

const val ASM_NAME_MAJOR_VERSION: Int = 4

const val ASM_NAME_MINOR_VERSION: Int = 5

const val ASM_NAME_BUILD_NUMBER: Int = 6

const val ASM_NAME_REVISION_NUMBER: Int = 7

const val ASM_NAME_CULTURE: Int = 8

const val ASM_NAME_PROCESSOR_ID_ARRAY: Int = 9

const val ASM_NAME_OSINFO_ARRAY: Int = 10

const val ASM_NAME_HASH_ALGID: Int = 11

const val ASM_NAME_ALIAS: Int = 12

const val ASM_NAME_CODEBASE_URL: Int = 13

const val ASM_NAME_CODEBASE_LASTMOD: Int = 14

const val ASM_NAME_NULL_PUBLIC_KEY: Int = 15

const val ASM_NAME_NULL_PUBLIC_KEY_TOKEN: Int = 16

const val ASM_NAME_CUSTOM: Int = 17

const val ASM_NAME_NULL_CUSTOM: Int = 18

const val ASM_NAME_MVID: Int = 19

const val ASM_NAME_MAX_PARAMS: Int = 20

class ASSEMBLY_FILE_DETAILED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFilenameLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPathLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpFilePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ASSEMBLY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbAssemblyInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAssemblyFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uliAssemblySizeInKB: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pszCurrentAssemblyPathBuf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchBuf: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

val MSIDBOPEN_READONLY: COpaquePointer? get() = (0L).toCPointer()

val MSIDBOPEN_TRANSACT: COpaquePointer? get() = (1L).toCPointer()

val MSIDBOPEN_DIRECT: COpaquePointer? get() = (2L).toCPointer()

val MSIDBOPEN_CREATE: COpaquePointer? get() = (3L).toCPointer()

val MSIDBOPEN_CREATEDIRECT: COpaquePointer? get() = (4L).toCPointer()

const val MSIDBOPEN_PATCHFILE: Int = 16

const val UIALL: UInt = 0x8000u

const val LOGTOKEN_TYPE_MASK: UInt = 0x3u

const val LOGTOKEN_UNSPECIFIED: UInt = 0x0u

const val LOGTOKEN_NO_LOG: UInt = 0x1u

const val LOGTOKEN_SETUPAPI_APPLOG: UInt = 0x2u

const val LOGTOKEN_SETUPAPI_DEVLOG: UInt = 0x3u

const val TXTLOG_SETUPAPI_DEVLOG: UInt = 0x1u

const val TXTLOG_SETUPAPI_CMDLINE: UInt = 0x2u

const val TXTLOG_SETUPAPI_BITS: UInt = 0x3u

const val TXTLOG_ERROR: UInt = 0x1u

const val TXTLOG_WARNING: UInt = 0x2u

const val TXTLOG_SYSTEM_STATE_CHANGE: UInt = 0x3u

const val TXTLOG_SUMMARY: UInt = 0x4u

const val TXTLOG_DETAILS: UInt = 0x5u

const val TXTLOG_VERBOSE: UInt = 0x6u

const val TXTLOG_VERY_VERBOSE: UInt = 0x7u

const val TXTLOG_RESERVED_FLAGS: UInt = 0xfff0u

const val TXTLOG_TIMESTAMP: UInt = 0x10000u

const val TXTLOG_DEPTH_INCR: UInt = 0x20000u

const val TXTLOG_DEPTH_DECR: UInt = 0x40000u

const val TXTLOG_TAB_1: UInt = 0x80000u

const val TXTLOG_FLUSH_FILE: UInt = 0x100000u

const val TXTLOG_DEVINST: UInt = 0x1u

const val TXTLOG_INF: UInt = 0x2u

const val TXTLOG_FILEQ: UInt = 0x4u

const val TXTLOG_COPYFILES: UInt = 0x8u

const val TXTLOG_SIGVERIF: UInt = 0x20u

const val TXTLOG_BACKUP: UInt = 0x80u

const val TXTLOG_UI: UInt = 0x100u

const val TXTLOG_UTIL: UInt = 0x200u

const val TXTLOG_INFDB: UInt = 0x400u

const val TXTLOG_DRVSETUP: UInt = 0x400000u

const val TXTLOG_POLICY: UInt = 0x800000u

const val TXTLOG_NEWDEV: UInt = 0x1000000u

const val TXTLOG_UMPNPMGR: UInt = 0x2000000u

const val TXTLOG_DRIVER_STORE: UInt = 0x4000000u

const val TXTLOG_SETUP: UInt = 0x8000000u

const val TXTLOG_CMI: UInt = 0x10000000u

const val TXTLOG_DEVMGR: UInt = 0x20000000u

const val TXTLOG_INSTALLER: UInt = 0x40000000u

const val TXTLOG_VENDOR: UInt = 0x80000000u

val CLSID_EvalCom2: CValue<GUID> get() = guidOf(0x6e5e1910u, 0x8053u, 0x4660u, 0xb7956b612e29bc58uL)

const val _WIN32_MSM: UInt = 0x64u

val LIBID_MsmMergeTypeLib: CValue<GUID> get() = guidOf(0xadda82fu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

val CLSID_MsmMerge2: CValue<GUID> get() = guidOf(0xf94985d5u, 0x29f9u, 0x4743u, 0x980599bc3f35b678uL)

const val _WIN32_MSI: UInt = 0x1f4u

const val MAX_GUID_CHARS: UInt = 0x26u

const val MAX_FEATURE_CHARS: UInt = 0x26u

const val INSTALLPROPERTY_PACKAGENAME: String = "PackageName"

const val INSTALLPROPERTY_TRANSFORMS: String = "Transforms"

const val INSTALLPROPERTY_LANGUAGE: String = "Language"

const val INSTALLPROPERTY_PRODUCTNAME: String = "ProductName"

const val INSTALLPROPERTY_ASSIGNMENTTYPE: String = "AssignmentType"

const val INSTALLPROPERTY_INSTANCETYPE: String = "InstanceType"

const val INSTALLPROPERTY_AUTHORIZED_LUA_APP: String = "AuthorizedLUAApp"

const val INSTALLPROPERTY_PACKAGECODE: String = "PackageCode"

const val INSTALLPROPERTY_VERSION: String = "Version"

const val INSTALLPROPERTY_PRODUCTICON: String = "ProductIcon"

const val INSTALLPROPERTY_INSTALLEDPRODUCTNAME: String = "InstalledProductName"

const val INSTALLPROPERTY_VERSIONSTRING: String = "VersionString"

const val INSTALLPROPERTY_HELPLINK: String = "HelpLink"

const val INSTALLPROPERTY_HELPTELEPHONE: String = "HelpTelephone"

const val INSTALLPROPERTY_INSTALLLOCATION: String = "InstallLocation"

const val INSTALLPROPERTY_INSTALLSOURCE: String = "InstallSource"

const val INSTALLPROPERTY_INSTALLDATE: String = "InstallDate"

const val INSTALLPROPERTY_PUBLISHER: String = "Publisher"

const val INSTALLPROPERTY_LOCALPACKAGE: String = "LocalPackage"

const val INSTALLPROPERTY_URLINFOABOUT: String = "URLInfoAbout"

const val INSTALLPROPERTY_URLUPDATEINFO: String = "URLUpdateInfo"

const val INSTALLPROPERTY_VERSIONMINOR: String = "VersionMinor"

const val INSTALLPROPERTY_VERSIONMAJOR: String = "VersionMajor"

const val INSTALLPROPERTY_PRODUCTID: String = "ProductID"

const val INSTALLPROPERTY_REGCOMPANY: String = "RegCompany"

const val INSTALLPROPERTY_REGOWNER: String = "RegOwner"

const val INSTALLPROPERTY_INSTALLEDLANGUAGE: String = "InstalledLanguage"

const val INSTALLPROPERTY_UNINSTALLABLE: String = "Uninstallable"

const val INSTALLPROPERTY_PRODUCTSTATE: String = "State"

const val INSTALLPROPERTY_PATCHSTATE: String = "State"

const val INSTALLPROPERTY_PATCHTYPE: String = "PatchType"

const val INSTALLPROPERTY_LUAENABLED: String = "LUAEnabled"

const val INSTALLPROPERTY_DISPLAYNAME: String = "DisplayName"

const val INSTALLPROPERTY_MOREINFOURL: String = "MoreInfoURL"

const val INSTALLPROPERTY_LASTUSEDSOURCE: String = "LastUsedSource"

const val INSTALLPROPERTY_LASTUSEDTYPE: String = "LastUsedType"

const val INSTALLPROPERTY_MEDIAPACKAGEPATH: String = "MediaPackagePath"

const val INSTALLPROPERTY_DISKPROMPT: String = "DiskPrompt"

const val MSI_INVALID_HASH_IS_FATAL: UInt = 0x1u

const val ERROR_ROLLBACK_DISABLED: UInt = 0x675u

const val MSI_NULL_INTEGER: UInt = 0x80000000u

const val INSTALLMESSAGE_TYPEMASK: Int = -16777216

const val STREAM_FORMAT_COMPLIB_MODULE: UInt = 0x0u

const val STREAM_FORMAT_COMPLIB_MANIFEST: UInt = 0x1u

const val STREAM_FORMAT_WIN32_MODULE: UInt = 0x2u

const val STREAM_FORMAT_WIN32_MANIFEST: UInt = 0x4u

const val IASSEMBLYCACHEITEM_COMMIT_FLAG_REFRESH: UInt = 0x1u

const val ASSEMBLYINFO_FLAG_INSTALLED: UInt = 0x1u

const val ASSEMBLYINFO_FLAG_PAYLOADRESIDENT: UInt = 0x2u

const val IASSEMBLYCACHEITEM_COMMIT_DISPOSITION_INSTALLED: UInt = 0x1u

const val IASSEMBLYCACHEITEM_COMMIT_DISPOSITION_REFRESHED: UInt = 0x2u

const val IASSEMBLYCACHEITEM_COMMIT_DISPOSITION_ALREADY_INSTALLED: UInt = 0x3u

val FUSION_REFCOUNT_UNINSTALL_SUBKEY_GUID: CValue<GUID> get() = guidOf(0x8cedc215u, 0xac4bu, 0x488bu, 0x93c0a50a49cb2fb8uL)

val FUSION_REFCOUNT_FILEPATH_GUID: CValue<GUID> get() = guidOf(0xb02f9d65u, 0xfb77u, 0x4f7au, 0xafa5b391309f11c9uL)

val FUSION_REFCOUNT_OPAQUE_STRING_GUID: CValue<GUID> get() = guidOf(0x2ec93463u, 0xb0c3u, 0x45e1u, 0x8364327e96aea856uL)

const val SFC_DISABLE_NORMAL: UInt = 0x0u

const val SFC_DISABLE_ASK: UInt = 0x1u

const val SFC_DISABLE_ONCE: UInt = 0x2u

const val SFC_DISABLE_SETUP: UInt = 0x3u

const val SFC_DISABLE_NOPOPUPS: UInt = 0x4u

const val SFC_SCAN_NORMAL: UInt = 0x0u

const val SFC_SCAN_ALWAYS: UInt = 0x1u

const val SFC_SCAN_ONCE: UInt = 0x2u

const val SFC_SCAN_IMMEDIATE: UInt = 0x3u

const val SFC_QUOTA_DEFAULT: UInt = 0x32u

const val SFC_IDLE_TRIGGER: String = "WFP_IDLE_TRIGGER"

const val IPROPNAME_PRODUCTNAME: String = "ProductName"

const val IPROPNAME_PRODUCTCODE: String = "ProductCode"

const val IPROPNAME_PRODUCTVERSION: String = "ProductVersion"

const val IPROPNAME_INSTALLLANGUAGE: String = "ProductLanguage"

const val IPROPNAME_MANUFACTURER: String = "Manufacturer"

const val IPROPNAME_UPGRADECODE: String = "UpgradeCode"

const val IPROPNAME_PIDTEMPLATE: String = "PIDTemplate"

const val IPROPNAME_DISKPROMPT: String = "DiskPrompt"

const val IPROPNAME_LEFTUNIT: String = "LeftUnit"

const val IPROPNAME_ADMIN_PROPERTIES: String = "AdminProperties"

const val IPROPNAME_DEFAULTUIFONT: String = "DefaultUIFont"

const val IPROPNAME_ALLOWEDPROPERTIES: String = "SecureCustomProperties"

const val IPROPNAME_ENABLEUSERCONTROL: String = "EnableUserControl"

const val IPROPNAME_HIDDEN_PROPERTIES: String = "MsiHiddenProperties"

const val IPROPNAME_USERNAME: String = "USERNAME"

const val IPROPNAME_COMPANYNAME: String = "COMPANYNAME"

const val IPROPNAME_PIDKEY: String = "PIDKEY"

const val IPROPNAME_PATCH: String = "PATCH"

const val IPROPNAME_MSIPATCHREMOVE: String = "MSIPATCHREMOVE"

const val IPROPNAME_TARGETDIR: String = "TARGETDIR"

const val IPROPNAME_ACTION: String = "ACTION"

const val IPROPNAME_LIMITUI: String = "LIMITUI"

const val IPROPNAME_LOGACTION: String = "LOGACTION"

const val IPROPNAME_ALLUSERS: String = "ALLUSERS"

const val IPROPNAME_INSTALLLEVEL: String = "INSTALLLEVEL"

const val IPROPNAME_REBOOT: String = "REBOOT"

const val IPROPNAME_REBOOTPROMPT: String = "REBOOTPROMPT"

const val IPROPNAME_EXECUTEMODE: String = "EXECUTEMODE"

const val IPROPVALUE_EXECUTEMODE_NONE: String = "NONE"

const val IPROPVALUE_EXECUTEMODE_SCRIPT: String = "SCRIPT"

const val IPROPNAME_EXECUTEACTION: String = "EXECUTEACTION"

const val IPROPNAME_SOURCELIST: String = "SOURCELIST"

const val IPROPNAME_ROOTDRIVE: String = "ROOTDRIVE"

const val IPROPNAME_TRANSFORMS: String = "TRANSFORMS"

const val IPROPNAME_TRANSFORMSATSOURCE: String = "TRANSFORMSATSOURCE"

const val IPROPNAME_TRANSFORMSSECURE: String = "TRANSFORMSSECURE"

const val IPROPNAME_SEQUENCE: String = "SEQUENCE"

const val IPROPNAME_SHORTFILENAMES: String = "SHORTFILENAMES"

const val IPROPNAME_PRIMARYFOLDER: String = "PRIMARYFOLDER"

const val IPROPNAME_AFTERREBOOT: String = "AFTERREBOOT"

const val IPROPNAME_NOCOMPANYNAME: String = "NOCOMPANYNAME"

const val IPROPNAME_NOUSERNAME: String = "NOUSERNAME"

const val IPROPNAME_DISABLEROLLBACK: String = "DISABLEROLLBACK"

const val IPROPNAME_AVAILABLEFREEREG: String = "AVAILABLEFREEREG"

const val IPROPNAME_DISABLEADVTSHORTCUTS: String = "DISABLEADVTSHORTCUTS"

const val IPROPNAME_PATCHNEWPACKAGECODE: String = "PATCHNEWPACKAGECODE"

const val IPROPNAME_PATCHNEWSUMMARYSUBJECT: String = "PATCHNEWSUMMARYSUBJECT"

const val IPROPNAME_PATCHNEWSUMMARYCOMMENTS: String = "PATCHNEWSUMMARYCOMMENTS"

const val IPROPNAME_PRODUCTLANGUAGE: String = "PRODUCTLANGUAGE"

const val IPROPNAME_CHECKCRCS: String = "MSICHECKCRCS"

const val IPROPNAME_MSINODISABLEMEDIA: String = "MSINODISABLEMEDIA"

const val IPROPNAME_CARRYINGNDP: String = "CARRYINGNDP"

const val IPROPVALUE__CARRYINGNDP_URTREINSTALL: String = "URTREINSTALL"

const val IPROPVALUE__CARRYINGNDP_URTUPGRADE: String = "URTUPGRADE"

const val IPROPNAME_ENFORCE_UPGRADE_COMPONENT_RULES: String = "MSIENFORCEUPGRADECOMPONENTRULES"

const val IPROPNAME_MSINEWINSTANCE: String = "MSINEWINSTANCE"

const val IPROPNAME_MSIINSTANCEGUID: String = "MSIINSTANCEGUID"

const val IPROPNAME_MSIPACKAGEDOWNLOADLOCALCOPY: String = "MSIPACKAGEDOWNLOADLOCALCOPY"

const val IPROPNAME_MSIPATCHDOWNLOADLOCALCOPY: String = "MSIPATCHDOWNLOADLOCALCOPY"

const val IPROPNAME_MSIDISABLELUAPATCHING: String = "MSIDISABLELUAPATCHING"

const val IPROPNAME_MSILOGGINGMODE: String = "MsiLogging"

const val IPROPNAME_MSILOGFILELOCATION: String = "MsiLogFileLocation"

const val IPROPNAME_MSI_RM_CONTROL: String = "MSIRESTARTMANAGERCONTROL"

const val IPROPVALUE_MSI_RM_CONTROL_DISABLE: String = "Disable"

const val IPROPVALUE_MSI_RM_CONTROL_DISABLESHUTDOWN: String = "DisableShutdown"

const val IPROPNAME_MSI_RM_SESSION_KEY: String = "MsiRestartManagerSessionKey"

const val IPROPNAME_MSI_REBOOT_PENDING: String = "MsiSystemRebootPending"

const val IPROPNAME_MSI_RM_SHUTDOWN: String = "MSIRMSHUTDOWN"

const val IPROPNAME_MSI_RM_DISABLE_RESTART: String = "MSIDISABLERMRESTART"

const val IPROPNAME_MSI_UAC_DEPLOYMENT_COMPLIANT: String = "MSIDEPLOYMENTCOMPLIANT"

const val IPROPNAME_MSI_USE_REAL_ADMIN_DETECTION: String = "MSIUSEREALADMINDETECTION"

const val IPROPNAME_MSI_UNINSTALL_SUPERSEDED_COMPONENTS: String = "MSIUNINSTALLSUPERSEDEDCOMPONENTS"

const val IPROPNAME_MSIDISABLEEEUI: String = "MSIDISABLEEEUI"

const val IPROPNAME_MSI_FASTINSTALL: String = "MSIFASTINSTALL"

const val IPROPNAME_INSTALLPERUSER: String = "MSIINSTALLPERUSER"

const val IPROPNAME_INTERNALINSTALLEDPERUSER: String = "MSIINTERNALINSTALLEDPERUSER"

const val IPROPNAME_ARPAUTHORIZEDCDFPREFIX: String = "ARPAUTHORIZEDCDFPREFIX"

const val IPROPNAME_ARPCOMMENTS: String = "ARPCOMMENTS"

const val IPROPNAME_ARPCONTACT: String = "ARPCONTACT"

const val IPROPNAME_ARPHELPLINK: String = "ARPHELPLINK"

const val IPROPNAME_ARPHELPTELEPHONE: String = "ARPHELPTELEPHONE"

const val IPROPNAME_ARPINSTALLLOCATION: String = "ARPINSTALLLOCATION"

const val IPROPNAME_ARPNOMODIFY: String = "ARPNOMODIFY"

const val IPROPNAME_ARPNOREMOVE: String = "ARPNOREMOVE"

const val IPROPNAME_ARPNOREPAIR: String = "ARPNOREPAIR"

const val IPROPNAME_ARPREADME: String = "ARPREADME"

const val IPROPNAME_ARPSIZE: String = "ARPSIZE"

const val IPROPNAME_ARPSYSTEMCOMPONENT: String = "ARPSYSTEMCOMPONENT"

const val IPROPNAME_ARPURLINFOABOUT: String = "ARPURLINFOABOUT"

const val IPROPNAME_ARPURLUPDATEINFO: String = "ARPURLUPDATEINFO"

const val IPROPNAME_ARPPRODUCTICON: String = "ARPPRODUCTICON"

const val IPROPNAME_ARPSETTINGSIDENTIFIER: String = "MSIARPSETTINGSIDENTIFIER"

const val IPROPNAME_ARPSHIMFLAGS: String = "SHIMFLAGS"

const val IPROPNAME_ARPSHIMVERSIONNT: String = "SHIMVERSIONNT"

const val IPROPNAME_ARPSHIMSERVICEPACKLEVEL: String = "SHIMSERVICEPACKLEVEL"

const val IPROPNAME_INSTALLED: String = "Installed"

const val IPROPNAME_PRODUCTSTATE: String = "ProductState"

const val IPROPNAME_PRESELECTED: String = "Preselected"

const val IPROPNAME_RESUME: String = "RESUME"

const val IPROPNAME_UPDATESTARTED: String = "UpdateStarted"

const val IPROPNAME_PRODUCTID: String = "ProductID"

const val IPROPNAME_OUTOFDISKSPACE: String = "OutOfDiskSpace"

const val IPROPNAME_OUTOFNORBDISKSPACE: String = "OutOfNoRbDiskSpace"

const val IPROPNAME_COSTINGCOMPLETE: String = "CostingComplete"

const val IPROPNAME_SOURCEDIR: String = "SourceDir"

const val IPROPNAME_REPLACEDINUSEFILES: String = "ReplacedInUseFiles"

const val IPROPNAME_PRIMARYFOLDER_PATH: String = "PrimaryVolumePath"

const val IPROPNAME_PRIMARYFOLDER_SPACEAVAILABLE: String = "PrimaryVolumeSpaceAvailable"

const val IPROPNAME_PRIMARYFOLDER_SPACEREQUIRED: String = "PrimaryVolumeSpaceRequired"

const val IPROPNAME_PRIMARYFOLDER_SPACEREMAINING: String = "PrimaryVolumeSpaceRemaining"

const val IPROPNAME_ISADMINPACKAGE: String = "IsAdminPackage"

const val IPROPNAME_ROLLBACKDISABLED: String = "RollbackDisabled"

const val IPROPNAME_RESTRICTEDUSERCONTROL: String = "RestrictedUserControl"

const val IPROPNAME_SOURCERESONLY: String = "MsiUISourceResOnly"

const val IPROPNAME_HIDECANCEL: String = "MsiUIHideCancel"

const val IPROPNAME_PROGRESSONLY: String = "MsiUIProgressOnly"

const val IPROPNAME_UACONLY: String = "MsiUIUACOnly"

const val IPROPNAME_TIME: String = "Time"

const val IPROPNAME_DATE: String = "Date"

const val IPROPNAME_DATETIME: String = "DateTime"

const val IPROPNAME_ARM: String = "Arm"

const val IPROPNAME_ARM64: String = "Arm64"

const val IPROPNAME_INTEL: String = "Intel"

const val IPROPNAME_TEMPLATE_AMD64: String = "AMD64"

const val IPROPNAME_TEMPLATE_X64: String = "x64"

const val IPROPNAME_MSIAMD64: String = "MsiAMD64"

const val IPROPNAME_MSIX64: String = "Msix64"

const val IPROPNAME_INTEL64: String = "Intel64"

const val IPROPNAME_IA64: String = "IA64"

const val IPROPNAME_TEXTHEIGHT: String = "TextHeight"

const val IPROPNAME_TEXTINTERNALLEADING: String = "TextInternalLeading"

const val IPROPNAME_SCREENX: String = "ScreenX"

const val IPROPNAME_SCREENY: String = "ScreenY"

const val IPROPNAME_CAPTIONHEIGHT: String = "CaptionHeight"

const val IPROPNAME_BORDERTOP: String = "BorderTop"

const val IPROPNAME_BORDERSIDE: String = "BorderSide"

const val IPROPNAME_COLORBITS: String = "ColorBits"

const val IPROPNAME_PHYSICALMEMORY: String = "PhysicalMemory"

const val IPROPNAME_VIRTUALMEMORY: String = "VirtualMemory"

const val IPROPNAME_TEXTHEIGHT_CORRECTION: String = "TextHeightCorrection"

const val IPROPNAME_MSITABLETPC: String = "MsiTabletPC"

const val IPROPNAME_VERSIONNT: String = "VersionNT"

const val IPROPNAME_VERSION9X: String = "Version9X"

const val IPROPNAME_VERSIONNT64: String = "VersionNT64"

const val IPROPNAME_WINDOWSBUILD: String = "WindowsBuild"

const val IPROPNAME_SERVICEPACKLEVEL: String = "ServicePackLevel"

const val IPROPNAME_SERVICEPACKLEVELMINOR: String = "ServicePackLevelMinor"

const val IPROPNAME_SHAREDWINDOWS: String = "SharedWindows"

const val IPROPNAME_COMPUTERNAME: String = "ComputerName"

const val IPROPNAME_SHELLADVTSUPPORT: String = "ShellAdvtSupport"

const val IPROPNAME_OLEADVTSUPPORT: String = "OLEAdvtSupport"

const val IPROPNAME_SYSTEMLANGUAGEID: String = "SystemLanguageID"

const val IPROPNAME_TTCSUPPORT: String = "TTCSupport"

const val IPROPNAME_TERMSERVER: String = "TerminalServer"

const val IPROPNAME_REMOTEADMINTS: String = "RemoteAdminTS"

const val IPROPNAME_REDIRECTEDDLLSUPPORT: String = "RedirectedDllSupport"

const val IPROPNAME_NTPRODUCTTYPE: String = "MsiNTProductType"

const val IPROPNAME_NTSUITEBACKOFFICE: String = "MsiNTSuiteBackOffice"

const val IPROPNAME_NTSUITEDATACENTER: String = "MsiNTSuiteDataCenter"

const val IPROPNAME_NTSUITEENTERPRISE: String = "MsiNTSuiteEnterprise"

const val IPROPNAME_NTSUITESMALLBUSINESS: String = "MsiNTSuiteSmallBusiness"

const val IPROPNAME_NTSUITESMALLBUSINESSRESTRICTED: String = "MsiNTSuiteSmallBusinessRestricted"

const val IPROPNAME_NTSUITEPERSONAL: String = "MsiNTSuitePersonal"

const val IPROPNAME_NTSUITEWEBSERVER: String = "MsiNTSuiteWebServer"

const val IPROPNAME_NETASSEMBLYSUPPORT: String = "MsiNetAssemblySupport"

const val IPROPNAME_WIN32ASSEMBLYSUPPORT: String = "MsiWin32AssemblySupport"

const val IPROPNAME_LOGONUSER: String = "LogonUser"

const val IPROPNAME_USERSID: String = "UserSID"

const val IPROPNAME_ADMINUSER: String = "AdminUser"

const val IPROPNAME_USERLANGUAGEID: String = "UserLanguageID"

const val IPROPNAME_PRIVILEGED: String = "Privileged"

const val IPROPNAME_RUNNINGELEVATED: String = "MsiRunningElevated"

const val IPROPNAME_TRUEADMINUSER: String = "MsiTrueAdminUser"

const val IPROPNAME_WINDOWS_FOLDER: String = "WindowsFolder"

const val IPROPNAME_SYSTEM_FOLDER: String = "SystemFolder"

const val IPROPNAME_SYSTEM16_FOLDER: String = "System16Folder"

const val IPROPNAME_WINDOWS_VOLUME: String = "WindowsVolume"

const val IPROPNAME_TEMP_FOLDER: String = "TempFolder"

const val IPROPNAME_PROGRAMFILES_FOLDER: String = "ProgramFilesFolder"

const val IPROPNAME_COMMONFILES_FOLDER: String = "CommonFilesFolder"

const val IPROPNAME_SYSTEM64_FOLDER: String = "System64Folder"

const val IPROPNAME_PROGRAMFILES64_FOLDER: String = "ProgramFiles64Folder"

const val IPROPNAME_COMMONFILES64_FOLDER: String = "CommonFiles64Folder"

const val IPROPNAME_STARTMENU_FOLDER: String = "StartMenuFolder"

const val IPROPNAME_PROGRAMMENU_FOLDER: String = "ProgramMenuFolder"

const val IPROPNAME_STARTUP_FOLDER: String = "StartupFolder"

const val IPROPNAME_NETHOOD_FOLDER: String = "NetHoodFolder"

const val IPROPNAME_PERSONAL_FOLDER: String = "PersonalFolder"

const val IPROPNAME_SENDTO_FOLDER: String = "SendToFolder"

const val IPROPNAME_DESKTOP_FOLDER: String = "DesktopFolder"

const val IPROPNAME_TEMPLATE_FOLDER: String = "TemplateFolder"

const val IPROPNAME_FONTS_FOLDER: String = "FontsFolder"

const val IPROPNAME_FAVORITES_FOLDER: String = "FavoritesFolder"

const val IPROPNAME_RECENT_FOLDER: String = "RecentFolder"

const val IPROPNAME_APPDATA_FOLDER: String = "AppDataFolder"

const val IPROPNAME_PRINTHOOD_FOLDER: String = "PrintHoodFolder"

const val IPROPNAME_ADMINTOOLS_FOLDER: String = "AdminToolsFolder"

const val IPROPNAME_COMMONAPPDATA_FOLDER: String = "CommonAppDataFolder"

const val IPROPNAME_LOCALAPPDATA_FOLDER: String = "LocalAppDataFolder"

const val IPROPNAME_MYPICTURES_FOLDER: String = "MyPicturesFolder"

const val IPROPNAME_FEATUREADDLOCAL: String = "ADDLOCAL"

const val IPROPNAME_FEATUREADDSOURCE: String = "ADDSOURCE"

const val IPROPNAME_FEATUREADDDEFAULT: String = "ADDDEFAULT"

const val IPROPNAME_FEATUREREMOVE: String = "REMOVE"

const val IPROPNAME_FEATUREADVERTISE: String = "ADVERTISE"

const val IPROPVALUE_FEATURE_ALL: String = "ALL"

const val IPROPNAME_COMPONENTADDLOCAL: String = "COMPADDLOCAL"

const val IPROPNAME_COMPONENTADDSOURCE: String = "COMPADDSOURCE"

const val IPROPNAME_COMPONENTADDDEFAULT: String = "COMPADDDEFAULT"

const val IPROPNAME_FILEADDLOCAL: String = "FILEADDLOCAL"

const val IPROPNAME_FILEADDSOURCE: String = "FILEADDSOURCE"

const val IPROPNAME_FILEADDDEFAULT: String = "FILEADDDEFAULT"

const val IPROPNAME_REINSTALL: String = "REINSTALL"

const val IPROPNAME_REINSTALLMODE: String = "REINSTALLMODE"

const val IPROPNAME_PROMPTROLLBACKCOST: String = "PROMPTROLLBACKCOST"

const val IPROPVALUE_RBCOST_PROMPT: String = "P"

const val IPROPVALUE_RBCOST_SILENT: String = "D"

const val IPROPVALUE_RBCOST_FAIL: String = "F"

const val IPROPNAME_CUSTOMACTIONDATA: String = "CustomActionData"

const val IACTIONNAME_INSTALL: String = "INSTALL"

const val IACTIONNAME_ADVERTISE: String = "ADVERTISE"

const val IACTIONNAME_ADMIN: String = "ADMIN"

const val IACTIONNAME_SEQUENCE: String = "SEQUENCE"

const val IACTIONNAME_COLLECTUSERINFO: String = "CollectUserInfo"

const val IACTIONNAME_FIRSTRUN: String = "FirstRun"

const val PID_TITLE: UInt = 0x2u

const val PID_SUBJECT: UInt = 0x3u

const val PID_AUTHOR: UInt = 0x4u

const val PID_KEYWORDS: UInt = 0x5u

const val PID_COMMENTS: UInt = 0x6u

const val PID_TEMPLATE: UInt = 0x7u

const val PID_LASTAUTHOR: UInt = 0x8u

const val PID_REVNUMBER: UInt = 0x9u

const val PID_EDITTIME: UInt = 0xau

const val PID_LASTPRINTED: UInt = 0xbu

const val PID_CREATE_DTM: UInt = 0xcu

const val PID_LASTSAVE_DTM: UInt = 0xdu

const val PID_PAGECOUNT: UInt = 0xeu

const val PID_WORDCOUNT: UInt = 0xfu

const val PID_CHARCOUNT: UInt = 0x10u

const val PID_THUMBNAIL: UInt = 0x11u

const val PID_APPNAME: UInt = 0x12u

const val PID_MSIVERSION: UInt = 0xeu

const val PID_MSISOURCE: UInt = 0xfu

const val PID_MSIRESTRICT: UInt = 0x10u

const val PATCH_OPTION_USE_BEST: UInt = 0x0u

const val PATCH_OPTION_USE_LZX_BEST: UInt = 0x3u

const val PATCH_OPTION_USE_LZX_A: UInt = 0x1u

const val PATCH_OPTION_USE_LZX_B: UInt = 0x2u

const val PATCH_OPTION_USE_LZX_LARGE: UInt = 0x4u

const val PATCH_OPTION_NO_BINDFIX: UInt = 0x10000u

const val PATCH_OPTION_NO_LOCKFIX: UInt = 0x20000u

const val PATCH_OPTION_NO_REBASE: UInt = 0x40000u

const val PATCH_OPTION_FAIL_IF_SAME_FILE: UInt = 0x80000u

const val PATCH_OPTION_FAIL_IF_BIGGER: UInt = 0x100000u

const val PATCH_OPTION_NO_CHECKSUM: UInt = 0x200000u

const val PATCH_OPTION_NO_RESTIMEFIX: UInt = 0x400000u

const val PATCH_OPTION_NO_TIMESTAMP: UInt = 0x800000u

const val PATCH_OPTION_SIGNATURE_MD5: UInt = 0x1000000u

const val PATCH_OPTION_INTERLEAVE_FILES: UInt = 0x40000000u

const val PATCH_OPTION_RESERVED1: UInt = 0x80000000u

const val PATCH_OPTION_VALID_FLAGS: UInt = 0xc0ff0007u

const val PATCH_SYMBOL_NO_IMAGEHLP: UInt = 0x1u

const val PATCH_SYMBOL_NO_FAILURES: UInt = 0x2u

const val PATCH_SYMBOL_UNDECORATED_TOO: UInt = 0x4u

const val PATCH_SYMBOL_RESERVED1: UInt = 0x80000000u

const val PATCH_TRANSFORM_PE_RESOURCE_2: UInt = 0x100u

const val PATCH_TRANSFORM_PE_IRELOC_2: UInt = 0x200u

const val APPLY_OPTION_FAIL_IF_EXACT: UInt = 0x1u

const val APPLY_OPTION_FAIL_IF_CLOSE: UInt = 0x2u

const val APPLY_OPTION_TEST_ONLY: UInt = 0x4u

const val APPLY_OPTION_VALID_FLAGS: UInt = 0x7u

const val ERROR_PATCH_ENCODE_FAILURE: UInt = 0xc00e3101u

const val ERROR_PATCH_INVALID_OPTIONS: UInt = 0xc00e3102u

const val ERROR_PATCH_SAME_FILE: UInt = 0xc00e3103u

const val ERROR_PATCH_RETAIN_RANGES_DIFFER: UInt = 0xc00e3104u

const val ERROR_PATCH_BIGGER_THAN_COMPRESSED: UInt = 0xc00e3105u

const val ERROR_PATCH_IMAGEHLP_FAILURE: UInt = 0xc00e3106u

const val ERROR_PATCH_DECODE_FAILURE: UInt = 0xc00e4101u

const val ERROR_PATCH_CORRUPT: UInt = 0xc00e4102u

const val ERROR_PATCH_NEWER_FORMAT: UInt = 0xc00e4103u

const val ERROR_PATCH_WRONG_FILE: UInt = 0xc00e4104u

const val ERROR_PATCH_NOT_NECESSARY: UInt = 0xc00e4105u

const val ERROR_PATCH_NOT_AVAILABLE: UInt = 0xc00e4106u

const val ERROR_PCW_BASE: UInt = 0xc00e5101u

const val ERROR_PCW_PCP_DOESNT_EXIST: UInt = 0xc00e5101u

const val ERROR_PCW_PCP_BAD_FORMAT: UInt = 0xc00e5102u

const val ERROR_PCW_CANT_CREATE_TEMP_FOLDER: UInt = 0xc00e5103u

const val ERROR_PCW_MISSING_PATCH_PATH: UInt = 0xc00e5104u

const val ERROR_PCW_CANT_OVERWRITE_PATCH: UInt = 0xc00e5105u

const val ERROR_PCW_CANT_CREATE_PATCH_FILE: UInt = 0xc00e5106u

const val ERROR_PCW_MISSING_PATCH_GUID: UInt = 0xc00e5107u

const val ERROR_PCW_BAD_PATCH_GUID: UInt = 0xc00e5108u

const val ERROR_PCW_BAD_GUIDS_TO_REPLACE: UInt = 0xc00e5109u

const val ERROR_PCW_BAD_TARGET_PRODUCT_CODE_LIST: UInt = 0xc00e510au

const val ERROR_PCW_NO_UPGRADED_IMAGES_TO_PATCH: UInt = 0xc00e510bu

const val ERROR_PCW_BAD_API_PATCHING_SYMBOL_FLAGS: UInt = 0xc00e510du

const val ERROR_PCW_OODS_COPYING_MSI: UInt = 0xc00e510eu

const val ERROR_PCW_UPGRADED_IMAGE_NAME_TOO_LONG: UInt = 0xc00e510fu

const val ERROR_PCW_BAD_UPGRADED_IMAGE_NAME: UInt = 0xc00e5110u

const val ERROR_PCW_DUP_UPGRADED_IMAGE_NAME: UInt = 0xc00e5111u

const val ERROR_PCW_UPGRADED_IMAGE_PATH_TOO_LONG: UInt = 0xc00e5112u

const val ERROR_PCW_UPGRADED_IMAGE_PATH_EMPTY: UInt = 0xc00e5113u

const val ERROR_PCW_UPGRADED_IMAGE_PATH_NOT_EXIST: UInt = 0xc00e5114u

const val ERROR_PCW_UPGRADED_IMAGE_PATH_NOT_MSI: UInt = 0xc00e5115u

const val ERROR_PCW_UPGRADED_IMAGE_COMPRESSED: UInt = 0xc00e5116u

const val ERROR_PCW_TARGET_IMAGE_NAME_TOO_LONG: UInt = 0xc00e5117u

const val ERROR_PCW_BAD_TARGET_IMAGE_NAME: UInt = 0xc00e5118u

const val ERROR_PCW_DUP_TARGET_IMAGE_NAME: UInt = 0xc00e5119u

const val ERROR_PCW_TARGET_IMAGE_PATH_TOO_LONG: UInt = 0xc00e511au

const val ERROR_PCW_TARGET_IMAGE_PATH_EMPTY: UInt = 0xc00e511bu

const val ERROR_PCW_TARGET_IMAGE_PATH_NOT_EXIST: UInt = 0xc00e511cu

const val ERROR_PCW_TARGET_IMAGE_PATH_NOT_MSI: UInt = 0xc00e511du

const val ERROR_PCW_TARGET_IMAGE_COMPRESSED: UInt = 0xc00e511eu

const val ERROR_PCW_TARGET_BAD_PROD_VALIDATE: UInt = 0xc00e511fu

const val ERROR_PCW_TARGET_BAD_PROD_CODE_VAL: UInt = 0xc00e5120u

const val ERROR_PCW_UPGRADED_MISSING_SRC_FILES: UInt = 0xc00e5121u

const val ERROR_PCW_TARGET_MISSING_SRC_FILES: UInt = 0xc00e5122u

const val ERROR_PCW_IMAGE_FAMILY_NAME_TOO_LONG: UInt = 0xc00e5123u

const val ERROR_PCW_BAD_IMAGE_FAMILY_NAME: UInt = 0xc00e5124u

const val ERROR_PCW_DUP_IMAGE_FAMILY_NAME: UInt = 0xc00e5125u

const val ERROR_PCW_BAD_IMAGE_FAMILY_SRC_PROP: UInt = 0xc00e5126u

const val ERROR_PCW_UFILEDATA_LONG_FILE_TABLE_KEY: UInt = 0xc00e5127u

const val ERROR_PCW_UFILEDATA_BLANK_FILE_TABLE_KEY: UInt = 0xc00e5128u

const val ERROR_PCW_UFILEDATA_MISSING_FILE_TABLE_KEY: UInt = 0xc00e5129u

const val ERROR_PCW_EXTFILE_LONG_FILE_TABLE_KEY: UInt = 0xc00e512au

const val ERROR_PCW_EXTFILE_BLANK_FILE_TABLE_KEY: UInt = 0xc00e512bu

const val ERROR_PCW_EXTFILE_BAD_FAMILY_FIELD: UInt = 0xc00e512cu

const val ERROR_PCW_EXTFILE_LONG_PATH_TO_FILE: UInt = 0xc00e512du

const val ERROR_PCW_EXTFILE_BLANK_PATH_TO_FILE: UInt = 0xc00e512eu

const val ERROR_PCW_EXTFILE_MISSING_FILE: UInt = 0xc00e512fu

const val ERROR_PCW_BAD_FILE_SEQUENCE_START: UInt = 0xc00e513au

const val ERROR_PCW_CANT_COPY_FILE_TO_TEMP_FOLDER: UInt = 0xc00e513bu

const val ERROR_PCW_CANT_CREATE_ONE_PATCH_FILE: UInt = 0xc00e513cu

const val ERROR_PCW_BAD_IMAGE_FAMILY_DISKID: UInt = 0xc00e513du

const val ERROR_PCW_BAD_IMAGE_FAMILY_FILESEQSTART: UInt = 0xc00e513eu

const val ERROR_PCW_BAD_UPGRADED_IMAGE_FAMILY: UInt = 0xc00e513fu

const val ERROR_PCW_BAD_TARGET_IMAGE_UPGRADED: UInt = 0xc00e5140u

const val ERROR_PCW_DUP_TARGET_IMAGE_PACKCODE: UInt = 0xc00e5141u

const val ERROR_PCW_UFILEDATA_BAD_UPGRADED_FIELD: UInt = 0xc00e5142u

const val ERROR_PCW_MISMATCHED_PRODUCT_CODES: UInt = 0xc00e5143u

const val ERROR_PCW_MISMATCHED_PRODUCT_VERSIONS: UInt = 0xc00e5144u

const val ERROR_PCW_CANNOT_WRITE_DDF: UInt = 0xc00e5145u

const val ERROR_PCW_CANNOT_RUN_MAKECAB: UInt = 0xc00e5146u

const val ERROR_PCW_WRITE_SUMMARY_PROPERTIES: UInt = 0xc00e514bu

const val ERROR_PCW_TFILEDATA_LONG_FILE_TABLE_KEY: UInt = 0xc00e514cu

const val ERROR_PCW_TFILEDATA_BLANK_FILE_TABLE_KEY: UInt = 0xc00e514du

const val ERROR_PCW_TFILEDATA_MISSING_FILE_TABLE_KEY: UInt = 0xc00e514eu

const val ERROR_PCW_TFILEDATA_BAD_TARGET_FIELD: UInt = 0xc00e514fu

const val ERROR_PCW_UPGRADED_IMAGE_PATCH_PATH_TOO_LONG: UInt = 0xc00e5150u

const val ERROR_PCW_UPGRADED_IMAGE_PATCH_PATH_NOT_EXIST: UInt = 0xc00e5151u

const val ERROR_PCW_UPGRADED_IMAGE_PATCH_PATH_NOT_MSI: UInt = 0xc00e5152u

const val ERROR_PCW_DUP_UPGRADED_IMAGE_PACKCODE: UInt = 0xc00e5153u

const val ERROR_PCW_UFILEIGNORE_BAD_UPGRADED_FIELD: UInt = 0xc00e5154u

const val ERROR_PCW_UFILEIGNORE_LONG_FILE_TABLE_KEY: UInt = 0xc00e5155u

const val ERROR_PCW_UFILEIGNORE_BLANK_FILE_TABLE_KEY: UInt = 0xc00e5156u

const val ERROR_PCW_UFILEIGNORE_BAD_FILE_TABLE_KEY: UInt = 0xc00e5157u

const val ERROR_PCW_FAMILY_RANGE_NAME_TOO_LONG: UInt = 0xc00e5158u

const val ERROR_PCW_BAD_FAMILY_RANGE_NAME: UInt = 0xc00e5159u

const val ERROR_PCW_FAMILY_RANGE_LONG_FILE_TABLE_KEY: UInt = 0xc00e515au

const val ERROR_PCW_FAMILY_RANGE_BLANK_FILE_TABLE_KEY: UInt = 0xc00e515bu

const val ERROR_PCW_FAMILY_RANGE_LONG_RETAIN_OFFSETS: UInt = 0xc00e515cu

const val ERROR_PCW_FAMILY_RANGE_BLANK_RETAIN_OFFSETS: UInt = 0xc00e515du

const val ERROR_PCW_FAMILY_RANGE_BAD_RETAIN_OFFSETS: UInt = 0xc00e515eu

const val ERROR_PCW_FAMILY_RANGE_LONG_RETAIN_LENGTHS: UInt = 0xc00e515fu

const val ERROR_PCW_FAMILY_RANGE_BLANK_RETAIN_LENGTHS: UInt = 0xc00e5160u

const val ERROR_PCW_FAMILY_RANGE_BAD_RETAIN_LENGTHS: UInt = 0xc00e5161u

const val ERROR_PCW_FAMILY_RANGE_COUNT_MISMATCH: UInt = 0xc00e5162u

const val ERROR_PCW_EXTFILE_LONG_IGNORE_OFFSETS: UInt = 0xc00e5163u

const val ERROR_PCW_EXTFILE_BAD_IGNORE_OFFSETS: UInt = 0xc00e5164u

const val ERROR_PCW_EXTFILE_LONG_IGNORE_LENGTHS: UInt = 0xc00e5165u

const val ERROR_PCW_EXTFILE_BAD_IGNORE_LENGTHS: UInt = 0xc00e5166u

const val ERROR_PCW_EXTFILE_IGNORE_COUNT_MISMATCH: UInt = 0xc00e5167u

const val ERROR_PCW_EXTFILE_LONG_RETAIN_OFFSETS: UInt = 0xc00e5168u

const val ERROR_PCW_EXTFILE_BAD_RETAIN_OFFSETS: UInt = 0xc00e5169u

const val ERROR_PCW_TFILEDATA_LONG_IGNORE_OFFSETS: UInt = 0xc00e516bu

const val ERROR_PCW_TFILEDATA_BAD_IGNORE_OFFSETS: UInt = 0xc00e516cu

const val ERROR_PCW_TFILEDATA_LONG_IGNORE_LENGTHS: UInt = 0xc00e516du

const val ERROR_PCW_TFILEDATA_BAD_IGNORE_LENGTHS: UInt = 0xc00e516eu

const val ERROR_PCW_TFILEDATA_IGNORE_COUNT_MISMATCH: UInt = 0xc00e516fu

const val ERROR_PCW_TFILEDATA_LONG_RETAIN_OFFSETS: UInt = 0xc00e5170u

const val ERROR_PCW_TFILEDATA_BAD_RETAIN_OFFSETS: UInt = 0xc00e5171u

const val ERROR_PCW_CANT_GENERATE_TRANSFORM: UInt = 0xc00e5173u

const val ERROR_PCW_CANT_CREATE_SUMMARY_INFO: UInt = 0xc00e5174u

const val ERROR_PCW_CANT_GENERATE_TRANSFORM_POUND: UInt = 0xc00e5175u

const val ERROR_PCW_CANT_CREATE_SUMMARY_INFO_POUND: UInt = 0xc00e5176u

const val ERROR_PCW_BAD_UPGRADED_IMAGE_PRODUCT_CODE: UInt = 0xc00e5177u

const val ERROR_PCW_BAD_UPGRADED_IMAGE_PRODUCT_VERSION: UInt = 0xc00e5178u

const val ERROR_PCW_BAD_UPGRADED_IMAGE_UPGRADE_CODE: UInt = 0xc00e5179u

const val ERROR_PCW_BAD_TARGET_IMAGE_PRODUCT_CODE: UInt = 0xc00e517au

const val ERROR_PCW_BAD_TARGET_IMAGE_PRODUCT_VERSION: UInt = 0xc00e517bu

const val ERROR_PCW_BAD_TARGET_IMAGE_UPGRADE_CODE: UInt = 0xc00e517cu

const val ERROR_PCW_MATCHED_PRODUCT_VERSIONS: UInt = 0xc00e517du

const val ERROR_PCW_OBSOLETION_WITH_SEQUENCE_DATA: UInt = 0xc00e517eu

const val ERROR_PCW_OBSOLETION_WITH_MSI30: UInt = 0xc00e517fu

const val ERROR_PCW_OBSOLETION_WITH_PATCHSEQUENCE: UInt = 0xc00e5180u

const val ERROR_PCW_CANNOT_CREATE_TABLE: UInt = 0xc00e5181u

const val ERROR_PCW_CANT_GENERATE_SEQUENCEINFO_MAJORUPGD: UInt = 0xc00e5182u

const val ERROR_PCW_MAJOR_UPGD_WITHOUT_SEQUENCING: UInt = 0xc00e5183u

const val ERROR_PCW_BAD_PRODUCTVERSION_VALIDATION: UInt = 0xc00e5184u

const val ERROR_PCW_BAD_TRANSFORMSET: UInt = 0xc00e5185u

const val ERROR_PCW_BAD_TGT_UPD_IMAGES: UInt = 0xc00e5186u

const val ERROR_PCW_BAD_SUPERCEDENCE: UInt = 0xc00e5187u

const val ERROR_PCW_BAD_SEQUENCE: UInt = 0xc00e5188u

const val ERROR_PCW_BAD_TARGET: UInt = 0xc00e5189u

const val ERROR_PCW_NULL_PATCHFAMILY: UInt = 0xc00e518au

const val ERROR_PCW_NULL_SEQUENCE_NUMBER: UInt = 0xc00e518bu

const val ERROR_PCW_BAD_VERSION_STRING: UInt = 0xc00e518cu

const val ERROR_PCW_BAD_MAJOR_VERSION: UInt = 0xc00e518du

const val ERROR_PCW_SEQUENCING_BAD_TARGET: UInt = 0xc00e518eu

const val ERROR_PCW_PATCHMETADATA_PROP_NOT_SET: UInt = 0xc00e518fu

const val ERROR_PCW_INVALID_PATCHMETADATA_PROP: UInt = 0xc00e5190u

const val ERROR_PCW_INVALID_SUPERCEDENCE: UInt = 0xc00e5191u

const val ERROR_PCW_DUPLICATE_SEQUENCE_RECORD: UInt = 0xc00e5192u

const val ERROR_PCW_WRONG_PATCHMETADATA_STRD_PROP: UInt = 0xc00e5193u

const val ERROR_PCW_INVALID_PARAMETER: UInt = 0xc00e5194u

const val ERROR_PCW_CREATEFILE_LOG_FAILED: UInt = 0xc00e5195u

const val ERROR_PCW_INVALID_LOG_LEVEL: UInt = 0xc00e5196u

const val ERROR_PCW_INVALID_UI_LEVEL: UInt = 0xc00e5197u

const val ERROR_PCW_ERROR_WRITING_TO_LOG: UInt = 0xc00e5198u

const val ERROR_PCW_OUT_OF_MEMORY: UInt = 0xc00e5199u

const val ERROR_PCW_UNKNOWN_ERROR: UInt = 0xc00e519au

const val ERROR_PCW_UNKNOWN_INFO: UInt = 0xc00e519bu

const val ERROR_PCW_UNKNOWN_WARN: UInt = 0xc00e519cu

const val ERROR_PCW_OPEN_VIEW: UInt = 0xc00e519du

const val ERROR_PCW_EXECUTE_VIEW: UInt = 0xc00e519eu

const val ERROR_PCW_VIEW_FETCH: UInt = 0xc00e519fu

const val ERROR_PCW_FAILED_EXPAND_PATH: UInt = 0xc00e51a0u

const val ERROR_PCW_INTERNAL_ERROR: UInt = 0xc00e5201u

const val ERROR_PCW_INVALID_PCP_PROPERTY: UInt = 0xc00e5202u

const val ERROR_PCW_INVALID_PCP_TARGETIMAGES: UInt = 0xc00e5203u

const val ERROR_PCW_LAX_VALIDATION_FLAGS: UInt = 0xc00e5204u

const val ERROR_PCW_FAILED_CREATE_TRANSFORM: UInt = 0xc00e5205u

const val ERROR_PCW_CANT_DELETE_TEMP_FOLDER: UInt = 0xc00e5206u

const val ERROR_PCW_MISSING_DIRECTORY_TABLE: UInt = 0xc00e5207u

const val ERROR_PCW_INVALID_SUPERSEDENCE_VALUE: UInt = 0xc00e5208u

const val ERROR_PCW_INVALID_PATCH_TYPE_SEQUENCING: UInt = 0xc00e5209u

const val ERROR_PCW_CANT_READ_FILE: UInt = 0xc00e520au

const val ERROR_PCW_TARGET_WRONG_PRODUCT_VERSION_COMP: UInt = 0xc00e520bu

const val ERROR_PCW_INVALID_PCP_UPGRADEDFILESTOIGNORE: UInt = 0xc00e520cu

const val ERROR_PCW_INVALID_PCP_UPGRADEDIMAGES: UInt = 0xc00e520du

const val ERROR_PCW_INVALID_PCP_EXTERNALFILES: UInt = 0xc00e520eu

const val ERROR_PCW_INVALID_PCP_IMAGEFAMILIES: UInt = 0xc00e520fu

const val ERROR_PCW_INVALID_PCP_PATCHSEQUENCE: UInt = 0xc00e5210u

const val ERROR_PCW_INVALID_PCP_TARGETFILES_OPTIONALDATA: UInt = 0xc00e5211u

const val ERROR_PCW_INVALID_PCP_UPGRADEDFILES_OPTIONALDATA: UInt = 0xc00e5212u

const val ERROR_PCW_MISSING_PATCHMETADATA: UInt = 0xc00e5213u

const val ERROR_PCW_IMAGE_PATH_NOT_EXIST: UInt = 0xc00e5214u

const val ERROR_PCW_INVALID_RANGE_ELEMENT: UInt = 0xc00e5215u

const val ERROR_PCW_INVALID_MAJOR_VERSION: UInt = 0xc00e5216u

const val ERROR_PCW_INVALID_PCP_PROPERTIES: UInt = 0xc00e5217u

const val ERROR_PCW_INVALID_PCP_FAMILYFILERANGES: UInt = 0xc00e5218u

const val INFO_BASE: UInt = 0xc00f5101u

const val INFO_PASSED_MAIN_CONTROL: UInt = 0xc00f5101u

const val INFO_ENTERING_PHASE_I_VALIDATION: UInt = 0xc00f5102u

const val INFO_ENTERING_PHASE_I: UInt = 0xc00f5103u

const val INFO_PCP_PATH: UInt = 0xc00f5104u

const val INFO_TEMP_DIR: UInt = 0xc00f5105u

const val INFO_SET_OPTIONS: UInt = 0xc00f5106u

const val INFO_PROPERTY: UInt = 0xc00f5107u

const val INFO_ENTERING_PHASE_II: UInt = 0xc00f5108u

const val INFO_ENTERING_PHASE_III: UInt = 0xc00f5109u

const val INFO_ENTERING_PHASE_IV: UInt = 0xc00f510au

const val INFO_ENTERING_PHASE_V: UInt = 0xc00f510bu

const val INFO_GENERATING_METADATA: UInt = 0xc00f5111u

const val INFO_TEMP_DIR_CLEANUP: UInt = 0xc00f5112u

const val INFO_PATCHCACHE_FILEINFO_FAILURE: UInt = 0xc00f5113u

const val INFO_PATCHCACHE_PCI_READFAILURE: UInt = 0xc00f5114u

const val INFO_PATCHCACHE_PCI_WRITEFAILURE: UInt = 0xc00f5115u

const val INFO_USING_USER_MSI_FOR_PATCH_TABLES: UInt = 0xc00f5116u

const val INFO_SUCCESSFUL_PATCH_CREATION: UInt = 0xc00f5117u

const val WARN_BASE: UInt = 0xc0105101u

const val WARN_MAJOR_UPGRADE_PATCH: UInt = 0xc0105101u

const val WARN_SEQUENCE_DATA_GENERATION_DISABLED: UInt = 0xc0105102u

const val WARN_SEQUENCE_DATA_SUPERSEDENCE_IGNORED: UInt = 0xc0105103u

const val WARN_IMPROPER_TRANSFORM_VALIDATION: UInt = 0xc0105104u

const val WARN_PCW_MISMATCHED_PRODUCT_CODES: UInt = 0xc0105105u

const val WARN_PCW_MISMATCHED_PRODUCT_VERSIONS: UInt = 0xc0105106u

const val WARN_INVALID_TRANSFORM_VALIDATION: UInt = 0xc0105107u

const val WARN_BAD_MAJOR_VERSION: UInt = 0xc0105108u

const val WARN_FILE_VERSION_DOWNREV: UInt = 0xc0105109u

const val WARN_EQUAL_FILE_VERSION: UInt = 0xc010510au

const val WARN_PATCHPROPERTYNOTSET: UInt = 0xc010510bu

const val WARN_OBSOLETION_WITH_SEQUENCE_DATA: UInt = 0xc0105112u

const val WARN_OBSOLETION_WITH_MSI30: UInt = 0xc0105111u

const val WARN_OBSOLETION_WITH_PATCHSEQUENCE: UInt = 0xc0105113u

const val DELTA_MAX_HASH_SIZE: UInt = 0x20u

const val cchMaxInteger: Int = 12

const val LOGNONE: UInt = 0x0u

const val LOGINFO: UInt = 0x1u

const val LOGWARN: UInt = 0x2u

const val LOGERR: UInt = 0x4u

const val LOGPERFMESSAGES: UInt = 0x8u

const val LOGALL: UInt = 0xfu

const val UINONE: UInt = 0x0u

const val UILOGBITS: UInt = 0xfu

const val DEFAULT_MINIMUM_REQUIRED_MSI_VERSION: UInt = 0x64u

const val DEFAULT_FILE_SEQUENCE_START: UInt = 0x2u

const val DEFAULT_DISK_ID: UInt = 0x2u

fun MsiCloseHandle(hAny: UInt): UInt = proc(procs, 0, "msi.dll", "MsiCloseHandle").toCPointer<CFunction<(Int) -> Int>>()!!(hAny.toInt()).toUInt()

fun MsiCloseAllHandles(): UInt = proc(procs, 1, "msi.dll", "MsiCloseAllHandles").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun MsiSetInternalUI(dwUILevel: Int, phWnd: CPointer<*>?): Int = proc(procs, 2, "msi.dll", "MsiSetInternalUI").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwUILevel, address(phWnd))

fun MsiSetInternalUI(dwUILevel: Int, phWnd: CValuesRef<*>?): Int = memScoped { MsiSetInternalUI(dwUILevel, phWnd?.getPointer(this)) }

fun MsiSetExternalUIA(puiHandler: CPointer<*>?, dwMessageFilter: UInt, pvContext: CPointer<*>?): COpaquePointer? = proc(procs, 3, "msi.dll", "MsiSetExternalUIA").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(puiHandler), dwMessageFilter.toInt(), address(pvContext)).toCPointer<COpaque>()

fun MsiSetExternalUIA(puiHandler: CValuesRef<*>?, dwMessageFilter: UInt, pvContext: CValuesRef<*>?): COpaquePointer? = memScoped { MsiSetExternalUIA(puiHandler?.getPointer(this), dwMessageFilter, pvContext?.getPointer(this)) }

fun MsiSetExternalUIW(puiHandler: CPointer<*>?, dwMessageFilter: UInt, pvContext: CPointer<*>?): COpaquePointer? = proc(procs, 4, "msi.dll", "MsiSetExternalUIW").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(puiHandler), dwMessageFilter.toInt(), address(pvContext)).toCPointer<COpaque>()

fun MsiSetExternalUIW(puiHandler: CValuesRef<*>?, dwMessageFilter: UInt, pvContext: CValuesRef<*>?): COpaquePointer? = memScoped { MsiSetExternalUIW(puiHandler?.getPointer(this), dwMessageFilter, pvContext?.getPointer(this)) }

fun MsiSetExternalUIRecord(puiHandler: CPointer<*>?, dwMessageFilter: UInt, pvContext: CPointer<*>?, ppuiPrevHandler: CPointer<*>?): UInt = proc(procs, 5, "msi.dll", "MsiSetExternalUIRecord").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(puiHandler), dwMessageFilter.toInt(), address(pvContext), address(ppuiPrevHandler)).toUInt()

fun MsiSetExternalUIRecord(puiHandler: CValuesRef<*>?, dwMessageFilter: UInt, pvContext: CValuesRef<*>?, ppuiPrevHandler: CValuesRef<*>?): UInt = memScoped { MsiSetExternalUIRecord(puiHandler?.getPointer(this), dwMessageFilter, pvContext?.getPointer(this), ppuiPrevHandler?.getPointer(this)) }

fun MsiEnableLogA(dwLogMode: UInt, szLogFile: CPointer<*>?, dwLogAttributes: UInt): UInt = proc(procs, 6, "msi.dll", "MsiEnableLogA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwLogMode.toInt(), address(szLogFile), dwLogAttributes.toInt()).toUInt()

fun MsiEnableLogA(dwLogMode: UInt, szLogFile: CValuesRef<*>?, dwLogAttributes: UInt): UInt = memScoped { MsiEnableLogA(dwLogMode, szLogFile?.getPointer(this), dwLogAttributes) }

fun MsiEnableLogW(dwLogMode: UInt, szLogFile: CPointer<*>?, dwLogAttributes: UInt): UInt = proc(procs, 7, "msi.dll", "MsiEnableLogW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwLogMode.toInt(), address(szLogFile), dwLogAttributes.toInt()).toUInt()

fun MsiEnableLogW(dwLogMode: UInt, szLogFile: CValuesRef<*>?, dwLogAttributes: UInt): UInt = memScoped { MsiEnableLogW(dwLogMode, szLogFile?.getPointer(this), dwLogAttributes) }

fun MsiQueryProductStateA(szProduct: CPointer<*>?): Int = proc(procs, 8, "msi.dll", "MsiQueryProductStateA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szProduct))

fun MsiQueryProductStateA(szProduct: CValuesRef<*>?): Int = memScoped { MsiQueryProductStateA(szProduct?.getPointer(this)) }

fun MsiQueryProductStateW(szProduct: CPointer<*>?): Int = proc(procs, 9, "msi.dll", "MsiQueryProductStateW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szProduct))

fun MsiQueryProductStateW(szProduct: CValuesRef<*>?): Int = memScoped { MsiQueryProductStateW(szProduct?.getPointer(this)) }

fun MsiGetProductInfoA(szProduct: CPointer<*>?, szAttribute: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 10, "msi.dll", "MsiGetProductInfoA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szAttribute), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetProductInfoA(szProduct: CValuesRef<*>?, szAttribute: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoA(szProduct?.getPointer(this), szAttribute?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetProductInfoW(szProduct: CPointer<*>?, szAttribute: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 11, "msi.dll", "MsiGetProductInfoW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szAttribute), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetProductInfoW(szProduct: CValuesRef<*>?, szAttribute: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoW(szProduct?.getPointer(this), szAttribute?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetProductInfoExA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szProperty: CPointer<*>?, szValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 12, "msi.dll", "MsiGetProductInfoExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szProperty), address(szValue), address(pcchValue)).toUInt()

fun MsiGetProductInfoExA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoExA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szProperty?.getPointer(this), szValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiGetProductInfoExW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szProperty: CPointer<*>?, szValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 13, "msi.dll", "MsiGetProductInfoExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szProperty), address(szValue), address(pcchValue)).toUInt()

fun MsiGetProductInfoExW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoExW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szProperty?.getPointer(this), szValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiInstallProductA(szPackagePath: CPointer<*>?, szCommandLine: CPointer<*>?): UInt = proc(procs, 14, "msi.dll", "MsiInstallProductA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szPackagePath), address(szCommandLine)).toUInt()

fun MsiInstallProductA(szPackagePath: CValuesRef<*>?, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiInstallProductA(szPackagePath?.getPointer(this), szCommandLine?.getPointer(this)) }

fun MsiInstallProductW(szPackagePath: CPointer<*>?, szCommandLine: CPointer<*>?): UInt = proc(procs, 15, "msi.dll", "MsiInstallProductW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szPackagePath), address(szCommandLine)).toUInt()

fun MsiInstallProductW(szPackagePath: CValuesRef<*>?, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiInstallProductW(szPackagePath?.getPointer(this), szCommandLine?.getPointer(this)) }

fun MsiConfigureProductA(szProduct: CPointer<*>?, iInstallLevel: Int, eInstallState: Int): UInt = proc(procs, 16, "msi.dll", "MsiConfigureProductA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(szProduct), iInstallLevel, eInstallState).toUInt()

fun MsiConfigureProductA(szProduct: CValuesRef<*>?, iInstallLevel: Int, eInstallState: Int): UInt = memScoped { MsiConfigureProductA(szProduct?.getPointer(this), iInstallLevel, eInstallState) }

fun MsiConfigureProductW(szProduct: CPointer<*>?, iInstallLevel: Int, eInstallState: Int): UInt = proc(procs, 17, "msi.dll", "MsiConfigureProductW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(szProduct), iInstallLevel, eInstallState).toUInt()

fun MsiConfigureProductW(szProduct: CValuesRef<*>?, iInstallLevel: Int, eInstallState: Int): UInt = memScoped { MsiConfigureProductW(szProduct?.getPointer(this), iInstallLevel, eInstallState) }

fun MsiConfigureProductExA(szProduct: CPointer<*>?, iInstallLevel: Int, eInstallState: Int, szCommandLine: CPointer<*>?): UInt = proc(procs, 18, "msi.dll", "MsiConfigureProductExA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(szProduct), iInstallLevel, eInstallState, address(szCommandLine)).toUInt()

fun MsiConfigureProductExA(szProduct: CValuesRef<*>?, iInstallLevel: Int, eInstallState: Int, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiConfigureProductExA(szProduct?.getPointer(this), iInstallLevel, eInstallState, szCommandLine?.getPointer(this)) }

fun MsiConfigureProductExW(szProduct: CPointer<*>?, iInstallLevel: Int, eInstallState: Int, szCommandLine: CPointer<*>?): UInt = proc(procs, 19, "msi.dll", "MsiConfigureProductExW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(szProduct), iInstallLevel, eInstallState, address(szCommandLine)).toUInt()

fun MsiConfigureProductExW(szProduct: CValuesRef<*>?, iInstallLevel: Int, eInstallState: Int, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiConfigureProductExW(szProduct?.getPointer(this), iInstallLevel, eInstallState, szCommandLine?.getPointer(this)) }

fun MsiReinstallProductA(szProduct: CPointer<*>?, szReinstallMode: UInt): UInt = proc(procs, 20, "msi.dll", "MsiReinstallProductA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(szProduct), szReinstallMode.toInt()).toUInt()

fun MsiReinstallProductA(szProduct: CValuesRef<*>?, szReinstallMode: UInt): UInt = memScoped { MsiReinstallProductA(szProduct?.getPointer(this), szReinstallMode) }

fun MsiReinstallProductW(szProduct: CPointer<*>?, szReinstallMode: UInt): UInt = proc(procs, 21, "msi.dll", "MsiReinstallProductW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(szProduct), szReinstallMode.toInt()).toUInt()

fun MsiReinstallProductW(szProduct: CValuesRef<*>?, szReinstallMode: UInt): UInt = memScoped { MsiReinstallProductW(szProduct?.getPointer(this), szReinstallMode) }

fun MsiAdvertiseProductExA(szPackagePath: CPointer<*>?, szScriptfilePath: CPointer<*>?, szTransforms: CPointer<*>?, lgidLanguage: UShort, dwPlatform: UInt, dwOptions: UInt): UInt = proc(procs, 22, "msi.dll", "MsiAdvertiseProductExA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(szPackagePath), address(szScriptfilePath), address(szTransforms), lgidLanguage.toInt(), dwPlatform.toInt(), dwOptions.toInt()).toUInt()

fun MsiAdvertiseProductExA(szPackagePath: CValuesRef<*>?, szScriptfilePath: CValuesRef<*>?, szTransforms: CValuesRef<*>?, lgidLanguage: UShort, dwPlatform: UInt, dwOptions: UInt): UInt = memScoped { MsiAdvertiseProductExA(szPackagePath?.getPointer(this), szScriptfilePath?.getPointer(this), szTransforms?.getPointer(this), lgidLanguage, dwPlatform, dwOptions) }

fun MsiAdvertiseProductExW(szPackagePath: CPointer<*>?, szScriptfilePath: CPointer<*>?, szTransforms: CPointer<*>?, lgidLanguage: UShort, dwPlatform: UInt, dwOptions: UInt): UInt = proc(procs, 23, "msi.dll", "MsiAdvertiseProductExW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(szPackagePath), address(szScriptfilePath), address(szTransforms), lgidLanguage.toInt(), dwPlatform.toInt(), dwOptions.toInt()).toUInt()

fun MsiAdvertiseProductExW(szPackagePath: CValuesRef<*>?, szScriptfilePath: CValuesRef<*>?, szTransforms: CValuesRef<*>?, lgidLanguage: UShort, dwPlatform: UInt, dwOptions: UInt): UInt = memScoped { MsiAdvertiseProductExW(szPackagePath?.getPointer(this), szScriptfilePath?.getPointer(this), szTransforms?.getPointer(this), lgidLanguage, dwPlatform, dwOptions) }

fun MsiAdvertiseProductA(szPackagePath: CPointer<*>?, szScriptfilePath: CPointer<*>?, szTransforms: CPointer<*>?, lgidLanguage: UShort): UInt = proc(procs, 24, "msi.dll", "MsiAdvertiseProductA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(szPackagePath), address(szScriptfilePath), address(szTransforms), lgidLanguage.toInt()).toUInt()

fun MsiAdvertiseProductA(szPackagePath: CValuesRef<*>?, szScriptfilePath: CValuesRef<*>?, szTransforms: CValuesRef<*>?, lgidLanguage: UShort): UInt = memScoped { MsiAdvertiseProductA(szPackagePath?.getPointer(this), szScriptfilePath?.getPointer(this), szTransforms?.getPointer(this), lgidLanguage) }

fun MsiAdvertiseProductW(szPackagePath: CPointer<*>?, szScriptfilePath: CPointer<*>?, szTransforms: CPointer<*>?, lgidLanguage: UShort): UInt = proc(procs, 25, "msi.dll", "MsiAdvertiseProductW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(szPackagePath), address(szScriptfilePath), address(szTransforms), lgidLanguage.toInt()).toUInt()

fun MsiAdvertiseProductW(szPackagePath: CValuesRef<*>?, szScriptfilePath: CValuesRef<*>?, szTransforms: CValuesRef<*>?, lgidLanguage: UShort): UInt = memScoped { MsiAdvertiseProductW(szPackagePath?.getPointer(this), szScriptfilePath?.getPointer(this), szTransforms?.getPointer(this), lgidLanguage) }

fun MsiProcessAdvertiseScriptA(szScriptFile: CPointer<*>?, szIconFolder: CPointer<*>?, hRegData: CPointer<*>?, fShortcuts: Int, fRemoveItems: Int): UInt = proc(procs, 26, "msi.dll", "MsiProcessAdvertiseScriptA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(szScriptFile), address(szIconFolder), address(hRegData), fShortcuts, fRemoveItems).toUInt()

fun MsiProcessAdvertiseScriptA(szScriptFile: CValuesRef<*>?, szIconFolder: CValuesRef<*>?, hRegData: CValuesRef<*>?, fShortcuts: Int, fRemoveItems: Int): UInt = memScoped { MsiProcessAdvertiseScriptA(szScriptFile?.getPointer(this), szIconFolder?.getPointer(this), hRegData?.getPointer(this), fShortcuts, fRemoveItems) }

fun MsiProcessAdvertiseScriptW(szScriptFile: CPointer<*>?, szIconFolder: CPointer<*>?, hRegData: CPointer<*>?, fShortcuts: Int, fRemoveItems: Int): UInt = proc(procs, 27, "msi.dll", "MsiProcessAdvertiseScriptW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(szScriptFile), address(szIconFolder), address(hRegData), fShortcuts, fRemoveItems).toUInt()

fun MsiProcessAdvertiseScriptW(szScriptFile: CValuesRef<*>?, szIconFolder: CValuesRef<*>?, hRegData: CValuesRef<*>?, fShortcuts: Int, fRemoveItems: Int): UInt = memScoped { MsiProcessAdvertiseScriptW(szScriptFile?.getPointer(this), szIconFolder?.getPointer(this), hRegData?.getPointer(this), fShortcuts, fRemoveItems) }

fun MsiAdvertiseScriptA(szScriptFile: CPointer<*>?, dwFlags: UInt, phRegData: CPointer<*>?, fRemoveItems: Int): UInt = proc(procs, 28, "msi.dll", "MsiAdvertiseScriptA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(szScriptFile), dwFlags.toInt(), address(phRegData), fRemoveItems).toUInt()

fun MsiAdvertiseScriptA(szScriptFile: CValuesRef<*>?, dwFlags: UInt, phRegData: CValuesRef<*>?, fRemoveItems: Int): UInt = memScoped { MsiAdvertiseScriptA(szScriptFile?.getPointer(this), dwFlags, phRegData?.getPointer(this), fRemoveItems) }

fun MsiAdvertiseScriptW(szScriptFile: CPointer<*>?, dwFlags: UInt, phRegData: CPointer<*>?, fRemoveItems: Int): UInt = proc(procs, 29, "msi.dll", "MsiAdvertiseScriptW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(szScriptFile), dwFlags.toInt(), address(phRegData), fRemoveItems).toUInt()

fun MsiAdvertiseScriptW(szScriptFile: CValuesRef<*>?, dwFlags: UInt, phRegData: CValuesRef<*>?, fRemoveItems: Int): UInt = memScoped { MsiAdvertiseScriptW(szScriptFile?.getPointer(this), dwFlags, phRegData?.getPointer(this), fRemoveItems) }

fun MsiGetProductInfoFromScriptA(szScriptFile: CPointer<*>?, lpProductBuf39: CPointer<*>?, plgidLanguage: CPointer<*>?, pdwVersion: CPointer<*>?, lpNameBuf: CPointer<*>?, pcchNameBuf: CPointer<*>?, lpPackageBuf: CPointer<*>?, pcchPackageBuf: CPointer<*>?): UInt = proc(procs, 30, "msi.dll", "MsiGetProductInfoFromScriptA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szScriptFile), address(lpProductBuf39), address(plgidLanguage), address(pdwVersion), address(lpNameBuf), address(pcchNameBuf), address(lpPackageBuf), address(pcchPackageBuf)).toUInt()

fun MsiGetProductInfoFromScriptA(szScriptFile: CValuesRef<*>?, lpProductBuf39: CValuesRef<*>?, plgidLanguage: CValuesRef<*>?, pdwVersion: CValuesRef<*>?, lpNameBuf: CValuesRef<*>?, pcchNameBuf: CValuesRef<*>?, lpPackageBuf: CValuesRef<*>?, pcchPackageBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoFromScriptA(szScriptFile?.getPointer(this), lpProductBuf39?.getPointer(this), plgidLanguage?.getPointer(this), pdwVersion?.getPointer(this), lpNameBuf?.getPointer(this), pcchNameBuf?.getPointer(this), lpPackageBuf?.getPointer(this), pcchPackageBuf?.getPointer(this)) }

fun MsiGetProductInfoFromScriptW(szScriptFile: CPointer<*>?, lpProductBuf39: CPointer<*>?, plgidLanguage: CPointer<*>?, pdwVersion: CPointer<*>?, lpNameBuf: CPointer<*>?, pcchNameBuf: CPointer<*>?, lpPackageBuf: CPointer<*>?, pcchPackageBuf: CPointer<*>?): UInt = proc(procs, 31, "msi.dll", "MsiGetProductInfoFromScriptW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szScriptFile), address(lpProductBuf39), address(plgidLanguage), address(pdwVersion), address(lpNameBuf), address(pcchNameBuf), address(lpPackageBuf), address(pcchPackageBuf)).toUInt()

fun MsiGetProductInfoFromScriptW(szScriptFile: CValuesRef<*>?, lpProductBuf39: CValuesRef<*>?, plgidLanguage: CValuesRef<*>?, pdwVersion: CValuesRef<*>?, lpNameBuf: CValuesRef<*>?, pcchNameBuf: CValuesRef<*>?, lpPackageBuf: CValuesRef<*>?, pcchPackageBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductInfoFromScriptW(szScriptFile?.getPointer(this), lpProductBuf39?.getPointer(this), plgidLanguage?.getPointer(this), pdwVersion?.getPointer(this), lpNameBuf?.getPointer(this), pcchNameBuf?.getPointer(this), lpPackageBuf?.getPointer(this), pcchPackageBuf?.getPointer(this)) }

fun MsiGetProductCodeA(szComponent: CPointer<*>?, lpBuf39: CPointer<*>?): UInt = proc(procs, 32, "msi.dll", "MsiGetProductCodeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szComponent), address(lpBuf39)).toUInt()

fun MsiGetProductCodeA(szComponent: CValuesRef<*>?, lpBuf39: CValuesRef<*>?): UInt = memScoped { MsiGetProductCodeA(szComponent?.getPointer(this), lpBuf39?.getPointer(this)) }

fun MsiGetProductCodeW(szComponent: CPointer<*>?, lpBuf39: CPointer<*>?): UInt = proc(procs, 33, "msi.dll", "MsiGetProductCodeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szComponent), address(lpBuf39)).toUInt()

fun MsiGetProductCodeW(szComponent: CValuesRef<*>?, lpBuf39: CValuesRef<*>?): UInt = memScoped { MsiGetProductCodeW(szComponent?.getPointer(this), lpBuf39?.getPointer(this)) }

fun MsiGetUserInfoA(szProduct: CPointer<*>?, lpUserNameBuf: CPointer<*>?, pcchUserNameBuf: CPointer<*>?, lpOrgNameBuf: CPointer<*>?, pcchOrgNameBuf: CPointer<*>?, lpSerialBuf: CPointer<*>?, pcchSerialBuf: CPointer<*>?): Int = proc(procs, 34, "msi.dll", "MsiGetUserInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(lpUserNameBuf), address(pcchUserNameBuf), address(lpOrgNameBuf), address(pcchOrgNameBuf), address(lpSerialBuf), address(pcchSerialBuf))

fun MsiGetUserInfoA(szProduct: CValuesRef<*>?, lpUserNameBuf: CValuesRef<*>?, pcchUserNameBuf: CValuesRef<*>?, lpOrgNameBuf: CValuesRef<*>?, pcchOrgNameBuf: CValuesRef<*>?, lpSerialBuf: CValuesRef<*>?, pcchSerialBuf: CValuesRef<*>?): Int = memScoped { MsiGetUserInfoA(szProduct?.getPointer(this), lpUserNameBuf?.getPointer(this), pcchUserNameBuf?.getPointer(this), lpOrgNameBuf?.getPointer(this), pcchOrgNameBuf?.getPointer(this), lpSerialBuf?.getPointer(this), pcchSerialBuf?.getPointer(this)) }

fun MsiGetUserInfoW(szProduct: CPointer<*>?, lpUserNameBuf: CPointer<*>?, pcchUserNameBuf: CPointer<*>?, lpOrgNameBuf: CPointer<*>?, pcchOrgNameBuf: CPointer<*>?, lpSerialBuf: CPointer<*>?, pcchSerialBuf: CPointer<*>?): Int = proc(procs, 35, "msi.dll", "MsiGetUserInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(lpUserNameBuf), address(pcchUserNameBuf), address(lpOrgNameBuf), address(pcchOrgNameBuf), address(lpSerialBuf), address(pcchSerialBuf))

fun MsiGetUserInfoW(szProduct: CValuesRef<*>?, lpUserNameBuf: CValuesRef<*>?, pcchUserNameBuf: CValuesRef<*>?, lpOrgNameBuf: CValuesRef<*>?, pcchOrgNameBuf: CValuesRef<*>?, lpSerialBuf: CValuesRef<*>?, pcchSerialBuf: CValuesRef<*>?): Int = memScoped { MsiGetUserInfoW(szProduct?.getPointer(this), lpUserNameBuf?.getPointer(this), pcchUserNameBuf?.getPointer(this), lpOrgNameBuf?.getPointer(this), pcchOrgNameBuf?.getPointer(this), lpSerialBuf?.getPointer(this), pcchSerialBuf?.getPointer(this)) }

fun MsiCollectUserInfoA(szProduct: CPointer<*>?): UInt = proc(procs, 36, "msi.dll", "MsiCollectUserInfoA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szProduct)).toUInt()

fun MsiCollectUserInfoA(szProduct: CValuesRef<*>?): UInt = memScoped { MsiCollectUserInfoA(szProduct?.getPointer(this)) }

fun MsiCollectUserInfoW(szProduct: CPointer<*>?): UInt = proc(procs, 37, "msi.dll", "MsiCollectUserInfoW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szProduct)).toUInt()

fun MsiCollectUserInfoW(szProduct: CValuesRef<*>?): UInt = memScoped { MsiCollectUserInfoW(szProduct?.getPointer(this)) }

fun MsiApplyPatchA(szPatchPackage: CPointer<*>?, szInstallPackage: CPointer<*>?, eInstallType: Int, szCommandLine: CPointer<*>?): UInt = proc(procs, 38, "msi.dll", "MsiApplyPatchA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szPatchPackage), address(szInstallPackage), eInstallType, address(szCommandLine)).toUInt()

fun MsiApplyPatchA(szPatchPackage: CValuesRef<*>?, szInstallPackage: CValuesRef<*>?, eInstallType: Int, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiApplyPatchA(szPatchPackage?.getPointer(this), szInstallPackage?.getPointer(this), eInstallType, szCommandLine?.getPointer(this)) }

fun MsiApplyPatchW(szPatchPackage: CPointer<*>?, szInstallPackage: CPointer<*>?, eInstallType: Int, szCommandLine: CPointer<*>?): UInt = proc(procs, 39, "msi.dll", "MsiApplyPatchW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szPatchPackage), address(szInstallPackage), eInstallType, address(szCommandLine)).toUInt()

fun MsiApplyPatchW(szPatchPackage: CValuesRef<*>?, szInstallPackage: CValuesRef<*>?, eInstallType: Int, szCommandLine: CValuesRef<*>?): UInt = memScoped { MsiApplyPatchW(szPatchPackage?.getPointer(this), szInstallPackage?.getPointer(this), eInstallType, szCommandLine?.getPointer(this)) }

fun MsiGetPatchInfoA(szPatch: CPointer<*>?, szAttribute: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 40, "msi.dll", "MsiGetPatchInfoA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szPatch), address(szAttribute), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetPatchInfoA(szPatch: CValuesRef<*>?, szAttribute: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetPatchInfoA(szPatch?.getPointer(this), szAttribute?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetPatchInfoW(szPatch: CPointer<*>?, szAttribute: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 41, "msi.dll", "MsiGetPatchInfoW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szPatch), address(szAttribute), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetPatchInfoW(szPatch: CValuesRef<*>?, szAttribute: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetPatchInfoW(szPatch?.getPointer(this), szAttribute?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiEnumPatchesA(szProduct: CPointer<*>?, iPatchIndex: UInt, lpPatchBuf: CPointer<*>?, lpTransformsBuf: CPointer<*>?, pcchTransformsBuf: CPointer<*>?): UInt = proc(procs, 42, "msi.dll", "MsiEnumPatchesA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(szProduct), iPatchIndex.toInt(), address(lpPatchBuf), address(lpTransformsBuf), address(pcchTransformsBuf)).toUInt()

fun MsiEnumPatchesA(szProduct: CValuesRef<*>?, iPatchIndex: UInt, lpPatchBuf: CValuesRef<*>?, lpTransformsBuf: CValuesRef<*>?, pcchTransformsBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumPatchesA(szProduct?.getPointer(this), iPatchIndex, lpPatchBuf?.getPointer(this), lpTransformsBuf?.getPointer(this), pcchTransformsBuf?.getPointer(this)) }

fun MsiEnumPatchesW(szProduct: CPointer<*>?, iPatchIndex: UInt, lpPatchBuf: CPointer<*>?, lpTransformsBuf: CPointer<*>?, pcchTransformsBuf: CPointer<*>?): UInt = proc(procs, 43, "msi.dll", "MsiEnumPatchesW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(szProduct), iPatchIndex.toInt(), address(lpPatchBuf), address(lpTransformsBuf), address(pcchTransformsBuf)).toUInt()

fun MsiEnumPatchesW(szProduct: CValuesRef<*>?, iPatchIndex: UInt, lpPatchBuf: CValuesRef<*>?, lpTransformsBuf: CValuesRef<*>?, pcchTransformsBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumPatchesW(szProduct?.getPointer(this), iPatchIndex, lpPatchBuf?.getPointer(this), lpTransformsBuf?.getPointer(this), pcchTransformsBuf?.getPointer(this)) }

fun MsiRemovePatchesA(szPatchList: CPointer<*>?, szProductCode: CPointer<*>?, eUninstallType: Int, szPropertyList: CPointer<*>?): UInt = proc(procs, 44, "msi.dll", "MsiRemovePatchesA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szPatchList), address(szProductCode), eUninstallType, address(szPropertyList)).toUInt()

fun MsiRemovePatchesA(szPatchList: CValuesRef<*>?, szProductCode: CValuesRef<*>?, eUninstallType: Int, szPropertyList: CValuesRef<*>?): UInt = memScoped { MsiRemovePatchesA(szPatchList?.getPointer(this), szProductCode?.getPointer(this), eUninstallType, szPropertyList?.getPointer(this)) }

fun MsiRemovePatchesW(szPatchList: CPointer<*>?, szProductCode: CPointer<*>?, eUninstallType: Int, szPropertyList: CPointer<*>?): UInt = proc(procs, 45, "msi.dll", "MsiRemovePatchesW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szPatchList), address(szProductCode), eUninstallType, address(szPropertyList)).toUInt()

fun MsiRemovePatchesW(szPatchList: CValuesRef<*>?, szProductCode: CValuesRef<*>?, eUninstallType: Int, szPropertyList: CValuesRef<*>?): UInt = memScoped { MsiRemovePatchesW(szPatchList?.getPointer(this), szProductCode?.getPointer(this), eUninstallType, szPropertyList?.getPointer(this)) }

fun MsiExtractPatchXMLDataA(szPatchPath: CPointer<*>?, dwReserved: UInt, szXMLData: CPointer<*>?, pcchXMLData: CPointer<*>?): UInt = proc(procs, 46, "msi.dll", "MsiExtractPatchXMLDataA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szPatchPath), dwReserved.toInt(), address(szXMLData), address(pcchXMLData)).toUInt()

fun MsiExtractPatchXMLDataA(szPatchPath: CValuesRef<*>?, dwReserved: UInt, szXMLData: CValuesRef<*>?, pcchXMLData: CValuesRef<*>?): UInt = memScoped { MsiExtractPatchXMLDataA(szPatchPath?.getPointer(this), dwReserved, szXMLData?.getPointer(this), pcchXMLData?.getPointer(this)) }

fun MsiExtractPatchXMLDataW(szPatchPath: CPointer<*>?, dwReserved: UInt, szXMLData: CPointer<*>?, pcchXMLData: CPointer<*>?): UInt = proc(procs, 47, "msi.dll", "MsiExtractPatchXMLDataW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szPatchPath), dwReserved.toInt(), address(szXMLData), address(pcchXMLData)).toUInt()

fun MsiExtractPatchXMLDataW(szPatchPath: CValuesRef<*>?, dwReserved: UInt, szXMLData: CValuesRef<*>?, pcchXMLData: CValuesRef<*>?): UInt = memScoped { MsiExtractPatchXMLDataW(szPatchPath?.getPointer(this), dwReserved, szXMLData?.getPointer(this), pcchXMLData?.getPointer(this)) }

fun MsiGetPatchInfoExA(szPatchCode: CPointer<*>?, szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szProperty: CPointer<*>?, lpValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 48, "msi.dll", "MsiGetPatchInfoExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(szPatchCode), address(szProductCode), address(szUserSid), dwContext, address(szProperty), address(lpValue), address(pcchValue)).toUInt()

fun MsiGetPatchInfoExA(szPatchCode: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szProperty: CValuesRef<*>?, lpValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiGetPatchInfoExA(szPatchCode?.getPointer(this), szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szProperty?.getPointer(this), lpValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiGetPatchInfoExW(szPatchCode: CPointer<*>?, szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szProperty: CPointer<*>?, lpValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 49, "msi.dll", "MsiGetPatchInfoExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(szPatchCode), address(szProductCode), address(szUserSid), dwContext, address(szProperty), address(lpValue), address(pcchValue)).toUInt()

fun MsiGetPatchInfoExW(szPatchCode: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szProperty: CValuesRef<*>?, lpValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiGetPatchInfoExW(szPatchCode?.getPointer(this), szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szProperty?.getPointer(this), lpValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiApplyMultiplePatchesA(szPatchPackages: CPointer<*>?, szProductCode: CPointer<*>?, szPropertiesList: CPointer<*>?): UInt = proc(procs, 50, "msi.dll", "MsiApplyMultiplePatchesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szPatchPackages), address(szProductCode), address(szPropertiesList)).toUInt()

fun MsiApplyMultiplePatchesA(szPatchPackages: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szPropertiesList: CValuesRef<*>?): UInt = memScoped { MsiApplyMultiplePatchesA(szPatchPackages?.getPointer(this), szProductCode?.getPointer(this), szPropertiesList?.getPointer(this)) }

fun MsiApplyMultiplePatchesW(szPatchPackages: CPointer<*>?, szProductCode: CPointer<*>?, szPropertiesList: CPointer<*>?): UInt = proc(procs, 51, "msi.dll", "MsiApplyMultiplePatchesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szPatchPackages), address(szProductCode), address(szPropertiesList)).toUInt()

fun MsiApplyMultiplePatchesW(szPatchPackages: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szPropertiesList: CValuesRef<*>?): UInt = memScoped { MsiApplyMultiplePatchesW(szPatchPackages?.getPointer(this), szProductCode?.getPointer(this), szPropertiesList?.getPointer(this)) }

fun MsiDeterminePatchSequenceA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, cPatchInfo: UInt, pPatchInfo: CPointer<*>?): UInt = proc(procs, 52, "msi.dll", "MsiDeterminePatchSequenceA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, cPatchInfo.toInt(), address(pPatchInfo)).toUInt()

fun MsiDeterminePatchSequenceA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, cPatchInfo: UInt, pPatchInfo: CValuesRef<*>?): UInt = memScoped { MsiDeterminePatchSequenceA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, cPatchInfo, pPatchInfo?.getPointer(this)) }

fun MsiDeterminePatchSequenceW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, cPatchInfo: UInt, pPatchInfo: CPointer<*>?): UInt = proc(procs, 53, "msi.dll", "MsiDeterminePatchSequenceW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, cPatchInfo.toInt(), address(pPatchInfo)).toUInt()

fun MsiDeterminePatchSequenceW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, cPatchInfo: UInt, pPatchInfo: CValuesRef<*>?): UInt = memScoped { MsiDeterminePatchSequenceW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, cPatchInfo, pPatchInfo?.getPointer(this)) }

fun MsiDetermineApplicablePatchesA(szProductPackagePath: CPointer<*>?, cPatchInfo: UInt, pPatchInfo: CPointer<*>?): UInt = proc(procs, 54, "msi.dll", "MsiDetermineApplicablePatchesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szProductPackagePath), cPatchInfo.toInt(), address(pPatchInfo)).toUInt()

fun MsiDetermineApplicablePatchesA(szProductPackagePath: CValuesRef<*>?, cPatchInfo: UInt, pPatchInfo: CValuesRef<*>?): UInt = memScoped { MsiDetermineApplicablePatchesA(szProductPackagePath?.getPointer(this), cPatchInfo, pPatchInfo?.getPointer(this)) }

fun MsiDetermineApplicablePatchesW(szProductPackagePath: CPointer<*>?, cPatchInfo: UInt, pPatchInfo: CPointer<*>?): UInt = proc(procs, 55, "msi.dll", "MsiDetermineApplicablePatchesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szProductPackagePath), cPatchInfo.toInt(), address(pPatchInfo)).toUInt()

fun MsiDetermineApplicablePatchesW(szProductPackagePath: CValuesRef<*>?, cPatchInfo: UInt, pPatchInfo: CValuesRef<*>?): UInt = memScoped { MsiDetermineApplicablePatchesW(szProductPackagePath?.getPointer(this), cPatchInfo, pPatchInfo?.getPointer(this)) }

fun MsiEnumPatchesExA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwFilter: UInt, dwIndex: UInt, szPatchCode: CPointer<*>?, szTargetProductCode: CPointer<*>?, pdwTargetProductContext: CPointer<*>?, szTargetUserSid: CPointer<*>?, pcchTargetUserSid: CPointer<*>?): UInt = proc(procs, 56, "msi.dll", "MsiEnumPatchesExA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext.toInt(), dwFilter.toInt(), dwIndex.toInt(), address(szPatchCode), address(szTargetProductCode), address(pdwTargetProductContext), address(szTargetUserSid), address(pcchTargetUserSid)).toUInt()

fun MsiEnumPatchesExA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwFilter: UInt, dwIndex: UInt, szPatchCode: CValuesRef<*>?, szTargetProductCode: CValuesRef<*>?, pdwTargetProductContext: CValuesRef<*>?, szTargetUserSid: CValuesRef<*>?, pcchTargetUserSid: CValuesRef<*>?): UInt = memScoped { MsiEnumPatchesExA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwFilter, dwIndex, szPatchCode?.getPointer(this), szTargetProductCode?.getPointer(this), pdwTargetProductContext?.getPointer(this), szTargetUserSid?.getPointer(this), pcchTargetUserSid?.getPointer(this)) }

fun MsiEnumPatchesExW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwFilter: UInt, dwIndex: UInt, szPatchCode: CPointer<*>?, szTargetProductCode: CPointer<*>?, pdwTargetProductContext: CPointer<*>?, szTargetUserSid: CPointer<*>?, pcchTargetUserSid: CPointer<*>?): UInt = proc(procs, 57, "msi.dll", "MsiEnumPatchesExW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext.toInt(), dwFilter.toInt(), dwIndex.toInt(), address(szPatchCode), address(szTargetProductCode), address(pdwTargetProductContext), address(szTargetUserSid), address(pcchTargetUserSid)).toUInt()

fun MsiEnumPatchesExW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwFilter: UInt, dwIndex: UInt, szPatchCode: CValuesRef<*>?, szTargetProductCode: CValuesRef<*>?, pdwTargetProductContext: CValuesRef<*>?, szTargetUserSid: CValuesRef<*>?, pcchTargetUserSid: CValuesRef<*>?): UInt = memScoped { MsiEnumPatchesExW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwFilter, dwIndex, szPatchCode?.getPointer(this), szTargetProductCode?.getPointer(this), pdwTargetProductContext?.getPointer(this), szTargetUserSid?.getPointer(this), pcchTargetUserSid?.getPointer(this)) }

fun MsiQueryFeatureStateA(szProduct: CPointer<*>?, szFeature: CPointer<*>?): Int = proc(procs, 58, "msi.dll", "MsiQueryFeatureStateA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFeature))

fun MsiQueryFeatureStateA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?): Int = memScoped { MsiQueryFeatureStateA(szProduct?.getPointer(this), szFeature?.getPointer(this)) }

fun MsiQueryFeatureStateW(szProduct: CPointer<*>?, szFeature: CPointer<*>?): Int = proc(procs, 59, "msi.dll", "MsiQueryFeatureStateW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFeature))

fun MsiQueryFeatureStateW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?): Int = memScoped { MsiQueryFeatureStateW(szProduct?.getPointer(this), szFeature?.getPointer(this)) }

fun MsiQueryFeatureStateExA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szFeature: CPointer<*>?, pdwState: CPointer<*>?): UInt = proc(procs, 60, "msi.dll", "MsiQueryFeatureStateExA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szFeature), address(pdwState)).toUInt()

fun MsiQueryFeatureStateExA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szFeature: CValuesRef<*>?, pdwState: CValuesRef<*>?): UInt = memScoped { MsiQueryFeatureStateExA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szFeature?.getPointer(this), pdwState?.getPointer(this)) }

fun MsiQueryFeatureStateExW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szFeature: CPointer<*>?, pdwState: CPointer<*>?): UInt = proc(procs, 61, "msi.dll", "MsiQueryFeatureStateExW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szFeature), address(pdwState)).toUInt()

fun MsiQueryFeatureStateExW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szFeature: CValuesRef<*>?, pdwState: CValuesRef<*>?): UInt = memScoped { MsiQueryFeatureStateExW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szFeature?.getPointer(this), pdwState?.getPointer(this)) }

fun MsiUseFeatureA(szProduct: CPointer<*>?, szFeature: CPointer<*>?): Int = proc(procs, 62, "msi.dll", "MsiUseFeatureA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFeature))

fun MsiUseFeatureA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?): Int = memScoped { MsiUseFeatureA(szProduct?.getPointer(this), szFeature?.getPointer(this)) }

fun MsiUseFeatureW(szProduct: CPointer<*>?, szFeature: CPointer<*>?): Int = proc(procs, 63, "msi.dll", "MsiUseFeatureW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFeature))

fun MsiUseFeatureW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?): Int = memScoped { MsiUseFeatureW(szProduct?.getPointer(this), szFeature?.getPointer(this)) }

fun MsiUseFeatureExA(szProduct: CPointer<*>?, szFeature: CPointer<*>?, dwInstallMode: UInt, dwReserved: UInt): Int = proc(procs, 64, "msi.dll", "MsiUseFeatureExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProduct), address(szFeature), dwInstallMode.toInt(), dwReserved.toInt())

fun MsiUseFeatureExA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, dwInstallMode: UInt, dwReserved: UInt): Int = memScoped { MsiUseFeatureExA(szProduct?.getPointer(this), szFeature?.getPointer(this), dwInstallMode, dwReserved) }

fun MsiUseFeatureExW(szProduct: CPointer<*>?, szFeature: CPointer<*>?, dwInstallMode: UInt, dwReserved: UInt): Int = proc(procs, 65, "msi.dll", "MsiUseFeatureExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProduct), address(szFeature), dwInstallMode.toInt(), dwReserved.toInt())

fun MsiUseFeatureExW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, dwInstallMode: UInt, dwReserved: UInt): Int = memScoped { MsiUseFeatureExW(szProduct?.getPointer(this), szFeature?.getPointer(this), dwInstallMode, dwReserved) }

fun MsiGetFeatureUsageA(szProduct: CPointer<*>?, szFeature: CPointer<*>?, pdwUseCount: CPointer<*>?, pwDateUsed: CPointer<*>?): UInt = proc(procs, 66, "msi.dll", "MsiGetFeatureUsageA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szFeature), address(pdwUseCount), address(pwDateUsed)).toUInt()

fun MsiGetFeatureUsageA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, pdwUseCount: CValuesRef<*>?, pwDateUsed: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureUsageA(szProduct?.getPointer(this), szFeature?.getPointer(this), pdwUseCount?.getPointer(this), pwDateUsed?.getPointer(this)) }

fun MsiGetFeatureUsageW(szProduct: CPointer<*>?, szFeature: CPointer<*>?, pdwUseCount: CPointer<*>?, pwDateUsed: CPointer<*>?): UInt = proc(procs, 67, "msi.dll", "MsiGetFeatureUsageW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szFeature), address(pdwUseCount), address(pwDateUsed)).toUInt()

fun MsiGetFeatureUsageW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, pdwUseCount: CValuesRef<*>?, pwDateUsed: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureUsageW(szProduct?.getPointer(this), szFeature?.getPointer(this), pdwUseCount?.getPointer(this), pwDateUsed?.getPointer(this)) }

fun MsiConfigureFeatureA(szProduct: CPointer<*>?, szFeature: CPointer<*>?, eInstallState: Int): UInt = proc(procs, 68, "msi.dll", "MsiConfigureFeatureA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szFeature), eInstallState).toUInt()

fun MsiConfigureFeatureA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, eInstallState: Int): UInt = memScoped { MsiConfigureFeatureA(szProduct?.getPointer(this), szFeature?.getPointer(this), eInstallState) }

fun MsiConfigureFeatureW(szProduct: CPointer<*>?, szFeature: CPointer<*>?, eInstallState: Int): UInt = proc(procs, 69, "msi.dll", "MsiConfigureFeatureW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szFeature), eInstallState).toUInt()

fun MsiConfigureFeatureW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, eInstallState: Int): UInt = memScoped { MsiConfigureFeatureW(szProduct?.getPointer(this), szFeature?.getPointer(this), eInstallState) }

fun MsiReinstallFeatureA(szProduct: CPointer<*>?, szFeature: CPointer<*>?, dwReinstallMode: UInt): UInt = proc(procs, 70, "msi.dll", "MsiReinstallFeatureA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szFeature), dwReinstallMode.toInt()).toUInt()

fun MsiReinstallFeatureA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, dwReinstallMode: UInt): UInt = memScoped { MsiReinstallFeatureA(szProduct?.getPointer(this), szFeature?.getPointer(this), dwReinstallMode) }

fun MsiReinstallFeatureW(szProduct: CPointer<*>?, szFeature: CPointer<*>?, dwReinstallMode: UInt): UInt = proc(procs, 71, "msi.dll", "MsiReinstallFeatureW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szFeature), dwReinstallMode.toInt()).toUInt()

fun MsiReinstallFeatureW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, dwReinstallMode: UInt): UInt = memScoped { MsiReinstallFeatureW(szProduct?.getPointer(this), szFeature?.getPointer(this), dwReinstallMode) }

fun MsiProvideComponentA(szProduct: CPointer<*>?, szFeature: CPointer<*>?, szComponent: CPointer<*>?, dwInstallMode: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 72, "msi.dll", "MsiProvideComponentA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szProduct), address(szFeature), address(szComponent), dwInstallMode.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideComponentA(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, szComponent: CValuesRef<*>?, dwInstallMode: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideComponentA(szProduct?.getPointer(this), szFeature?.getPointer(this), szComponent?.getPointer(this), dwInstallMode, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideComponentW(szProduct: CPointer<*>?, szFeature: CPointer<*>?, szComponent: CPointer<*>?, dwInstallMode: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 73, "msi.dll", "MsiProvideComponentW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szProduct), address(szFeature), address(szComponent), dwInstallMode.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideComponentW(szProduct: CValuesRef<*>?, szFeature: CValuesRef<*>?, szComponent: CValuesRef<*>?, dwInstallMode: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideComponentW(szProduct?.getPointer(this), szFeature?.getPointer(this), szComponent?.getPointer(this), dwInstallMode, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideQualifiedComponentA(szCategory: CPointer<*>?, szQualifier: CPointer<*>?, dwInstallMode: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 74, "msi.dll", "MsiProvideQualifiedComponentA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szCategory), address(szQualifier), dwInstallMode.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideQualifiedComponentA(szCategory: CValuesRef<*>?, szQualifier: CValuesRef<*>?, dwInstallMode: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideQualifiedComponentA(szCategory?.getPointer(this), szQualifier?.getPointer(this), dwInstallMode, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideQualifiedComponentW(szCategory: CPointer<*>?, szQualifier: CPointer<*>?, dwInstallMode: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 75, "msi.dll", "MsiProvideQualifiedComponentW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szCategory), address(szQualifier), dwInstallMode.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideQualifiedComponentW(szCategory: CValuesRef<*>?, szQualifier: CValuesRef<*>?, dwInstallMode: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideQualifiedComponentW(szCategory?.getPointer(this), szQualifier?.getPointer(this), dwInstallMode, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideQualifiedComponentExA(szCategory: CPointer<*>?, szQualifier: CPointer<*>?, dwInstallMode: UInt, szProduct: CPointer<*>?, dwUnused1: UInt, dwUnused2: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 76, "msi.dll", "MsiProvideQualifiedComponentExA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(szCategory), address(szQualifier), dwInstallMode.toInt(), address(szProduct), dwUnused1.toInt(), dwUnused2.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideQualifiedComponentExA(szCategory: CValuesRef<*>?, szQualifier: CValuesRef<*>?, dwInstallMode: UInt, szProduct: CValuesRef<*>?, dwUnused1: UInt, dwUnused2: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideQualifiedComponentExA(szCategory?.getPointer(this), szQualifier?.getPointer(this), dwInstallMode, szProduct?.getPointer(this), dwUnused1, dwUnused2, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideQualifiedComponentExW(szCategory: CPointer<*>?, szQualifier: CPointer<*>?, dwInstallMode: UInt, szProduct: CPointer<*>?, dwUnused1: UInt, dwUnused2: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 77, "msi.dll", "MsiProvideQualifiedComponentExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(szCategory), address(szQualifier), dwInstallMode.toInt(), address(szProduct), dwUnused1.toInt(), dwUnused2.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideQualifiedComponentExW(szCategory: CValuesRef<*>?, szQualifier: CValuesRef<*>?, dwInstallMode: UInt, szProduct: CValuesRef<*>?, dwUnused1: UInt, dwUnused2: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideQualifiedComponentExW(szCategory?.getPointer(this), szQualifier?.getPointer(this), dwInstallMode, szProduct?.getPointer(this), dwUnused1, dwUnused2, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiGetComponentPathA(szProduct: CPointer<*>?, szComponent: CPointer<*>?, lpPathBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 78, "msi.dll", "MsiGetComponentPathA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szComponent), address(lpPathBuf), address(pcchBuf))

fun MsiGetComponentPathA(szProduct: CValuesRef<*>?, szComponent: CValuesRef<*>?, lpPathBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiGetComponentPathA(szProduct?.getPointer(this), szComponent?.getPointer(this), lpPathBuf?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiGetComponentPathW(szProduct: CPointer<*>?, szComponent: CPointer<*>?, lpPathBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 79, "msi.dll", "MsiGetComponentPathW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProduct), address(szComponent), address(lpPathBuf), address(pcchBuf))

fun MsiGetComponentPathW(szProduct: CValuesRef<*>?, szComponent: CValuesRef<*>?, lpPathBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiGetComponentPathW(szProduct?.getPointer(this), szComponent?.getPointer(this), lpPathBuf?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiGetComponentPathExA(szProductCode: CPointer<*>?, szComponentCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, lpOutPathBuffer: CPointer<*>?, pcchOutPathBuffer: CPointer<*>?): Int = proc(procs, 80, "msi.dll", "MsiGetComponentPathExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szComponentCode), address(szUserSid), dwContext, address(lpOutPathBuffer), address(pcchOutPathBuffer))

fun MsiGetComponentPathExA(szProductCode: CValuesRef<*>?, szComponentCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, lpOutPathBuffer: CValuesRef<*>?, pcchOutPathBuffer: CValuesRef<*>?): Int = memScoped { MsiGetComponentPathExA(szProductCode?.getPointer(this), szComponentCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, lpOutPathBuffer?.getPointer(this), pcchOutPathBuffer?.getPointer(this)) }

fun MsiGetComponentPathExW(szProductCode: CPointer<*>?, szComponentCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, lpOutPathBuffer: CPointer<*>?, pcchOutPathBuffer: CPointer<*>?): Int = proc(procs, 81, "msi.dll", "MsiGetComponentPathExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szComponentCode), address(szUserSid), dwContext, address(lpOutPathBuffer), address(pcchOutPathBuffer))

fun MsiGetComponentPathExW(szProductCode: CValuesRef<*>?, szComponentCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, lpOutPathBuffer: CValuesRef<*>?, pcchOutPathBuffer: CValuesRef<*>?): Int = memScoped { MsiGetComponentPathExW(szProductCode?.getPointer(this), szComponentCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, lpOutPathBuffer?.getPointer(this), pcchOutPathBuffer?.getPointer(this)) }

fun MsiProvideAssemblyA(szAssemblyName: CPointer<*>?, szAppContext: CPointer<*>?, dwInstallMode: UInt, dwAssemblyInfo: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 82, "msi.dll", "MsiProvideAssemblyA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(szAssemblyName), address(szAppContext), dwInstallMode.toInt(), dwAssemblyInfo.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideAssemblyA(szAssemblyName: CValuesRef<*>?, szAppContext: CValuesRef<*>?, dwInstallMode: UInt, dwAssemblyInfo: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideAssemblyA(szAssemblyName?.getPointer(this), szAppContext?.getPointer(this), dwInstallMode, dwAssemblyInfo, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiProvideAssemblyW(szAssemblyName: CPointer<*>?, szAppContext: CPointer<*>?, dwInstallMode: UInt, dwAssemblyInfo: UInt, lpPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 83, "msi.dll", "MsiProvideAssemblyW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(szAssemblyName), address(szAppContext), dwInstallMode.toInt(), dwAssemblyInfo.toInt(), address(lpPathBuf), address(pcchPathBuf)).toUInt()

fun MsiProvideAssemblyW(szAssemblyName: CValuesRef<*>?, szAppContext: CValuesRef<*>?, dwInstallMode: UInt, dwAssemblyInfo: UInt, lpPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiProvideAssemblyW(szAssemblyName?.getPointer(this), szAppContext?.getPointer(this), dwInstallMode, dwAssemblyInfo, lpPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiQueryComponentStateA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szComponentCode: CPointer<*>?, pdwState: CPointer<*>?): UInt = proc(procs, 84, "msi.dll", "MsiQueryComponentStateA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szComponentCode), address(pdwState)).toUInt()

fun MsiQueryComponentStateA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szComponentCode: CValuesRef<*>?, pdwState: CValuesRef<*>?): UInt = memScoped { MsiQueryComponentStateA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szComponentCode?.getPointer(this), pdwState?.getPointer(this)) }

fun MsiQueryComponentStateW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, szComponentCode: CPointer<*>?, pdwState: CPointer<*>?): UInt = proc(procs, 85, "msi.dll", "MsiQueryComponentStateW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext, address(szComponentCode), address(pdwState)).toUInt()

fun MsiQueryComponentStateW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, szComponentCode: CValuesRef<*>?, pdwState: CValuesRef<*>?): UInt = memScoped { MsiQueryComponentStateW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, szComponentCode?.getPointer(this), pdwState?.getPointer(this)) }

fun MsiEnumProductsA(iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 86, "msi.dll", "MsiEnumProductsA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumProductsA(iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumProductsA(iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumProductsW(iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 87, "msi.dll", "MsiEnumProductsW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumProductsW(iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumProductsW(iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumProductsExA(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwIndex: UInt, szInstalledProductCode: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 88, "msi.dll", "MsiEnumProductsExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext.toInt(), dwIndex.toInt(), address(szInstalledProductCode), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumProductsExA(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwIndex: UInt, szInstalledProductCode: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumProductsExA(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwIndex, szInstalledProductCode?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumProductsExW(szProductCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwIndex: UInt, szInstalledProductCode: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 89, "msi.dll", "MsiEnumProductsExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szUserSid), dwContext.toInt(), dwIndex.toInt(), address(szInstalledProductCode), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumProductsExW(szProductCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwIndex: UInt, szInstalledProductCode: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumProductsExW(szProductCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwIndex, szInstalledProductCode?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumRelatedProductsA(lpUpgradeCode: CPointer<*>?, dwReserved: UInt, iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 90, "msi.dll", "MsiEnumRelatedProductsA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpUpgradeCode), dwReserved.toInt(), iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumRelatedProductsA(lpUpgradeCode: CValuesRef<*>?, dwReserved: UInt, iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumRelatedProductsA(lpUpgradeCode?.getPointer(this), dwReserved, iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumRelatedProductsW(lpUpgradeCode: CPointer<*>?, dwReserved: UInt, iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 91, "msi.dll", "MsiEnumRelatedProductsW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpUpgradeCode), dwReserved.toInt(), iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumRelatedProductsW(lpUpgradeCode: CValuesRef<*>?, dwReserved: UInt, iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumRelatedProductsW(lpUpgradeCode?.getPointer(this), dwReserved, iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumFeaturesA(szProduct: CPointer<*>?, iFeatureIndex: UInt, lpFeatureBuf: CPointer<*>?, lpParentBuf: CPointer<*>?): UInt = proc(procs, 92, "msi.dll", "MsiEnumFeaturesA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szProduct), iFeatureIndex.toInt(), address(lpFeatureBuf), address(lpParentBuf)).toUInt()

fun MsiEnumFeaturesA(szProduct: CValuesRef<*>?, iFeatureIndex: UInt, lpFeatureBuf: CValuesRef<*>?, lpParentBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumFeaturesA(szProduct?.getPointer(this), iFeatureIndex, lpFeatureBuf?.getPointer(this), lpParentBuf?.getPointer(this)) }

fun MsiEnumFeaturesW(szProduct: CPointer<*>?, iFeatureIndex: UInt, lpFeatureBuf: CPointer<*>?, lpParentBuf: CPointer<*>?): UInt = proc(procs, 93, "msi.dll", "MsiEnumFeaturesW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szProduct), iFeatureIndex.toInt(), address(lpFeatureBuf), address(lpParentBuf)).toUInt()

fun MsiEnumFeaturesW(szProduct: CValuesRef<*>?, iFeatureIndex: UInt, lpFeatureBuf: CValuesRef<*>?, lpParentBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumFeaturesW(szProduct?.getPointer(this), iFeatureIndex, lpFeatureBuf?.getPointer(this), lpParentBuf?.getPointer(this)) }

fun MsiEnumComponentsA(iComponentIndex: UInt, lpComponentBuf: CPointer<*>?): UInt = proc(procs, 94, "msi.dll", "MsiEnumComponentsA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(iComponentIndex.toInt(), address(lpComponentBuf)).toUInt()

fun MsiEnumComponentsA(iComponentIndex: UInt, lpComponentBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentsA(iComponentIndex, lpComponentBuf?.getPointer(this)) }

fun MsiEnumComponentsW(iComponentIndex: UInt, lpComponentBuf: CPointer<*>?): UInt = proc(procs, 95, "msi.dll", "MsiEnumComponentsW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(iComponentIndex.toInt(), address(lpComponentBuf)).toUInt()

fun MsiEnumComponentsW(iComponentIndex: UInt, lpComponentBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentsW(iComponentIndex, lpComponentBuf?.getPointer(this)) }

fun MsiEnumComponentsExA(szUserSid: CPointer<*>?, dwContext: UInt, dwIndex: UInt, szInstalledComponentCode: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 96, "msi.dll", "MsiEnumComponentsExA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szUserSid), dwContext.toInt(), dwIndex.toInt(), address(szInstalledComponentCode), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumComponentsExA(szUserSid: CValuesRef<*>?, dwContext: UInt, dwIndex: UInt, szInstalledComponentCode: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentsExA(szUserSid?.getPointer(this), dwContext, dwIndex, szInstalledComponentCode?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumComponentsExW(szUserSid: CPointer<*>?, dwContext: UInt, dwIndex: UInt, szInstalledComponentCode: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 97, "msi.dll", "MsiEnumComponentsExW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szUserSid), dwContext.toInt(), dwIndex.toInt(), address(szInstalledComponentCode), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumComponentsExW(szUserSid: CValuesRef<*>?, dwContext: UInt, dwIndex: UInt, szInstalledComponentCode: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentsExW(szUserSid?.getPointer(this), dwContext, dwIndex, szInstalledComponentCode?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumClientsA(szComponent: CPointer<*>?, iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 98, "msi.dll", "MsiEnumClientsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szComponent), iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumClientsA(szComponent: CValuesRef<*>?, iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumClientsA(szComponent?.getPointer(this), iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumClientsW(szComponent: CPointer<*>?, iProductIndex: UInt, lpProductBuf: CPointer<*>?): UInt = proc(procs, 99, "msi.dll", "MsiEnumClientsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szComponent), iProductIndex.toInt(), address(lpProductBuf)).toUInt()

fun MsiEnumClientsW(szComponent: CValuesRef<*>?, iProductIndex: UInt, lpProductBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumClientsW(szComponent?.getPointer(this), iProductIndex, lpProductBuf?.getPointer(this)) }

fun MsiEnumClientsExA(szComponent: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwProductIndex: UInt, szProductBuf: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 100, "msi.dll", "MsiEnumClientsExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szComponent), address(szUserSid), dwContext.toInt(), dwProductIndex.toInt(), address(szProductBuf), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumClientsExA(szComponent: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwProductIndex: UInt, szProductBuf: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumClientsExA(szComponent?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwProductIndex, szProductBuf?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumClientsExW(szComponent: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: UInt, dwProductIndex: UInt, szProductBuf: CPointer<*>?, pdwInstalledContext: CPointer<*>?, szSid: CPointer<*>?, pcchSid: CPointer<*>?): UInt = proc(procs, 101, "msi.dll", "MsiEnumClientsExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(szComponent), address(szUserSid), dwContext.toInt(), dwProductIndex.toInt(), address(szProductBuf), address(pdwInstalledContext), address(szSid), address(pcchSid)).toUInt()

fun MsiEnumClientsExW(szComponent: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: UInt, dwProductIndex: UInt, szProductBuf: CValuesRef<*>?, pdwInstalledContext: CValuesRef<*>?, szSid: CValuesRef<*>?, pcchSid: CValuesRef<*>?): UInt = memScoped { MsiEnumClientsExW(szComponent?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwProductIndex, szProductBuf?.getPointer(this), pdwInstalledContext?.getPointer(this), szSid?.getPointer(this), pcchSid?.getPointer(this)) }

fun MsiEnumComponentQualifiersA(szComponent: CPointer<*>?, iIndex: UInt, lpQualifierBuf: CPointer<*>?, pcchQualifierBuf: CPointer<*>?, lpApplicationDataBuf: CPointer<*>?, pcchApplicationDataBuf: CPointer<*>?): UInt = proc(procs, 102, "msi.dll", "MsiEnumComponentQualifiersA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(szComponent), iIndex.toInt(), address(lpQualifierBuf), address(pcchQualifierBuf), address(lpApplicationDataBuf), address(pcchApplicationDataBuf)).toUInt()

fun MsiEnumComponentQualifiersA(szComponent: CValuesRef<*>?, iIndex: UInt, lpQualifierBuf: CValuesRef<*>?, pcchQualifierBuf: CValuesRef<*>?, lpApplicationDataBuf: CValuesRef<*>?, pcchApplicationDataBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentQualifiersA(szComponent?.getPointer(this), iIndex, lpQualifierBuf?.getPointer(this), pcchQualifierBuf?.getPointer(this), lpApplicationDataBuf?.getPointer(this), pcchApplicationDataBuf?.getPointer(this)) }

fun MsiEnumComponentQualifiersW(szComponent: CPointer<*>?, iIndex: UInt, lpQualifierBuf: CPointer<*>?, pcchQualifierBuf: CPointer<*>?, lpApplicationDataBuf: CPointer<*>?, pcchApplicationDataBuf: CPointer<*>?): UInt = proc(procs, 103, "msi.dll", "MsiEnumComponentQualifiersW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(szComponent), iIndex.toInt(), address(lpQualifierBuf), address(pcchQualifierBuf), address(lpApplicationDataBuf), address(pcchApplicationDataBuf)).toUInt()

fun MsiEnumComponentQualifiersW(szComponent: CValuesRef<*>?, iIndex: UInt, lpQualifierBuf: CValuesRef<*>?, pcchQualifierBuf: CValuesRef<*>?, lpApplicationDataBuf: CValuesRef<*>?, pcchApplicationDataBuf: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentQualifiersW(szComponent?.getPointer(this), iIndex, lpQualifierBuf?.getPointer(this), pcchQualifierBuf?.getPointer(this), lpApplicationDataBuf?.getPointer(this), pcchApplicationDataBuf?.getPointer(this)) }

fun MsiOpenProductA(szProduct: CPointer<*>?, hProduct: CPointer<*>?): UInt = proc(procs, 104, "msi.dll", "MsiOpenProductA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(hProduct)).toUInt()

fun MsiOpenProductA(szProduct: CValuesRef<*>?, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenProductA(szProduct?.getPointer(this), hProduct?.getPointer(this)) }

fun MsiOpenProductW(szProduct: CPointer<*>?, hProduct: CPointer<*>?): UInt = proc(procs, 105, "msi.dll", "MsiOpenProductW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(hProduct)).toUInt()

fun MsiOpenProductW(szProduct: CValuesRef<*>?, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenProductW(szProduct?.getPointer(this), hProduct?.getPointer(this)) }

fun MsiOpenPackageA(szPackagePath: CPointer<*>?, hProduct: CPointer<*>?): UInt = proc(procs, 106, "msi.dll", "MsiOpenPackageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szPackagePath), address(hProduct)).toUInt()

fun MsiOpenPackageA(szPackagePath: CValuesRef<*>?, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenPackageA(szPackagePath?.getPointer(this), hProduct?.getPointer(this)) }

fun MsiOpenPackageW(szPackagePath: CPointer<*>?, hProduct: CPointer<*>?): UInt = proc(procs, 107, "msi.dll", "MsiOpenPackageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szPackagePath), address(hProduct)).toUInt()

fun MsiOpenPackageW(szPackagePath: CValuesRef<*>?, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenPackageW(szPackagePath?.getPointer(this), hProduct?.getPointer(this)) }

fun MsiOpenPackageExA(szPackagePath: CPointer<*>?, dwOptions: UInt, hProduct: CPointer<*>?): UInt = proc(procs, 108, "msi.dll", "MsiOpenPackageExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szPackagePath), dwOptions.toInt(), address(hProduct)).toUInt()

fun MsiOpenPackageExA(szPackagePath: CValuesRef<*>?, dwOptions: UInt, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenPackageExA(szPackagePath?.getPointer(this), dwOptions, hProduct?.getPointer(this)) }

fun MsiOpenPackageExW(szPackagePath: CPointer<*>?, dwOptions: UInt, hProduct: CPointer<*>?): UInt = proc(procs, 109, "msi.dll", "MsiOpenPackageExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szPackagePath), dwOptions.toInt(), address(hProduct)).toUInt()

fun MsiOpenPackageExW(szPackagePath: CValuesRef<*>?, dwOptions: UInt, hProduct: CValuesRef<*>?): UInt = memScoped { MsiOpenPackageExW(szPackagePath?.getPointer(this), dwOptions, hProduct?.getPointer(this)) }

fun MsiGetPatchFileListA(szProductCode: CPointer<*>?, szPatchPackages: CPointer<*>?, pcFiles: CPointer<*>?, pphFileRecords: CPointer<*>?): UInt = proc(procs, 110, "msi.dll", "MsiGetPatchFileListA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szPatchPackages), address(pcFiles), address(pphFileRecords)).toUInt()

fun MsiGetPatchFileListA(szProductCode: CValuesRef<*>?, szPatchPackages: CValuesRef<*>?, pcFiles: CValuesRef<*>?, pphFileRecords: CValuesRef<*>?): UInt = memScoped { MsiGetPatchFileListA(szProductCode?.getPointer(this), szPatchPackages?.getPointer(this), pcFiles?.getPointer(this), pphFileRecords?.getPointer(this)) }

fun MsiGetPatchFileListW(szProductCode: CPointer<*>?, szPatchPackages: CPointer<*>?, pcFiles: CPointer<*>?, pphFileRecords: CPointer<*>?): UInt = proc(procs, 111, "msi.dll", "MsiGetPatchFileListW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szProductCode), address(szPatchPackages), address(pcFiles), address(pphFileRecords)).toUInt()

fun MsiGetPatchFileListW(szProductCode: CValuesRef<*>?, szPatchPackages: CValuesRef<*>?, pcFiles: CValuesRef<*>?, pphFileRecords: CValuesRef<*>?): UInt = memScoped { MsiGetPatchFileListW(szProductCode?.getPointer(this), szPatchPackages?.getPointer(this), pcFiles?.getPointer(this), pphFileRecords?.getPointer(this)) }

fun MsiGetProductPropertyA(hProduct: UInt, szProperty: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 112, "msi.dll", "MsiGetProductPropertyA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hProduct.toInt(), address(szProperty), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetProductPropertyA(hProduct: UInt, szProperty: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductPropertyA(hProduct, szProperty?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetProductPropertyW(hProduct: UInt, szProperty: CPointer<*>?, lpValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 113, "msi.dll", "MsiGetProductPropertyW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hProduct.toInt(), address(szProperty), address(lpValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetProductPropertyW(hProduct: UInt, szProperty: CValuesRef<*>?, lpValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetProductPropertyW(hProduct, szProperty?.getPointer(this), lpValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiVerifyPackageA(szPackagePath: CPointer<*>?): UInt = proc(procs, 114, "msi.dll", "MsiVerifyPackageA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szPackagePath)).toUInt()

fun MsiVerifyPackageA(szPackagePath: CValuesRef<*>?): UInt = memScoped { MsiVerifyPackageA(szPackagePath?.getPointer(this)) }

fun MsiVerifyPackageW(szPackagePath: CPointer<*>?): UInt = proc(procs, 115, "msi.dll", "MsiVerifyPackageW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szPackagePath)).toUInt()

fun MsiVerifyPackageW(szPackagePath: CValuesRef<*>?): UInt = memScoped { MsiVerifyPackageW(szPackagePath?.getPointer(this)) }

fun MsiGetFeatureInfoA(hProduct: UInt, szFeature: CPointer<*>?, lpAttributes: CPointer<*>?, lpTitleBuf: CPointer<*>?, pcchTitleBuf: CPointer<*>?, lpHelpBuf: CPointer<*>?, pcchHelpBuf: CPointer<*>?): UInt = proc(procs, 116, "msi.dll", "MsiGetFeatureInfoA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hProduct.toInt(), address(szFeature), address(lpAttributes), address(lpTitleBuf), address(pcchTitleBuf), address(lpHelpBuf), address(pcchHelpBuf)).toUInt()

fun MsiGetFeatureInfoA(hProduct: UInt, szFeature: CValuesRef<*>?, lpAttributes: CValuesRef<*>?, lpTitleBuf: CValuesRef<*>?, pcchTitleBuf: CValuesRef<*>?, lpHelpBuf: CValuesRef<*>?, pcchHelpBuf: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureInfoA(hProduct, szFeature?.getPointer(this), lpAttributes?.getPointer(this), lpTitleBuf?.getPointer(this), pcchTitleBuf?.getPointer(this), lpHelpBuf?.getPointer(this), pcchHelpBuf?.getPointer(this)) }

fun MsiGetFeatureInfoW(hProduct: UInt, szFeature: CPointer<*>?, lpAttributes: CPointer<*>?, lpTitleBuf: CPointer<*>?, pcchTitleBuf: CPointer<*>?, lpHelpBuf: CPointer<*>?, pcchHelpBuf: CPointer<*>?): UInt = proc(procs, 117, "msi.dll", "MsiGetFeatureInfoW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hProduct.toInt(), address(szFeature), address(lpAttributes), address(lpTitleBuf), address(pcchTitleBuf), address(lpHelpBuf), address(pcchHelpBuf)).toUInt()

fun MsiGetFeatureInfoW(hProduct: UInt, szFeature: CValuesRef<*>?, lpAttributes: CValuesRef<*>?, lpTitleBuf: CValuesRef<*>?, pcchTitleBuf: CValuesRef<*>?, lpHelpBuf: CValuesRef<*>?, pcchHelpBuf: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureInfoW(hProduct, szFeature?.getPointer(this), lpAttributes?.getPointer(this), lpTitleBuf?.getPointer(this), pcchTitleBuf?.getPointer(this), lpHelpBuf?.getPointer(this), pcchHelpBuf?.getPointer(this)) }

fun MsiInstallMissingComponentA(szProduct: CPointer<*>?, szComponent: CPointer<*>?, eInstallState: Int): UInt = proc(procs, 118, "msi.dll", "MsiInstallMissingComponentA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szComponent), eInstallState).toUInt()

fun MsiInstallMissingComponentA(szProduct: CValuesRef<*>?, szComponent: CValuesRef<*>?, eInstallState: Int): UInt = memScoped { MsiInstallMissingComponentA(szProduct?.getPointer(this), szComponent?.getPointer(this), eInstallState) }

fun MsiInstallMissingComponentW(szProduct: CPointer<*>?, szComponent: CPointer<*>?, eInstallState: Int): UInt = proc(procs, 119, "msi.dll", "MsiInstallMissingComponentW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szComponent), eInstallState).toUInt()

fun MsiInstallMissingComponentW(szProduct: CValuesRef<*>?, szComponent: CValuesRef<*>?, eInstallState: Int): UInt = memScoped { MsiInstallMissingComponentW(szProduct?.getPointer(this), szComponent?.getPointer(this), eInstallState) }

fun MsiInstallMissingFileA(szProduct: CPointer<*>?, szFile: CPointer<*>?): UInt = proc(procs, 120, "msi.dll", "MsiInstallMissingFileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFile)).toUInt()

fun MsiInstallMissingFileA(szProduct: CValuesRef<*>?, szFile: CValuesRef<*>?): UInt = memScoped { MsiInstallMissingFileA(szProduct?.getPointer(this), szFile?.getPointer(this)) }

fun MsiInstallMissingFileW(szProduct: CPointer<*>?, szFile: CPointer<*>?): UInt = proc(procs, 121, "msi.dll", "MsiInstallMissingFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(szFile)).toUInt()

fun MsiInstallMissingFileW(szProduct: CValuesRef<*>?, szFile: CValuesRef<*>?): UInt = memScoped { MsiInstallMissingFileW(szProduct?.getPointer(this), szFile?.getPointer(this)) }

fun MsiLocateComponentA(szComponent: CPointer<*>?, lpPathBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 122, "msi.dll", "MsiLocateComponentA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szComponent), address(lpPathBuf), address(pcchBuf))

fun MsiLocateComponentA(szComponent: CValuesRef<*>?, lpPathBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiLocateComponentA(szComponent?.getPointer(this), lpPathBuf?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiLocateComponentW(szComponent: CPointer<*>?, lpPathBuf: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 123, "msi.dll", "MsiLocateComponentW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szComponent), address(lpPathBuf), address(pcchBuf))

fun MsiLocateComponentW(szComponent: CValuesRef<*>?, lpPathBuf: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiLocateComponentW(szComponent?.getPointer(this), lpPathBuf?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiSourceListClearAllA(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt): UInt = proc(procs, 124, "msi.dll", "MsiSourceListClearAllA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt()).toUInt()

fun MsiSourceListClearAllA(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt): UInt = memScoped { MsiSourceListClearAllA(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved) }

fun MsiSourceListClearAllW(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt): UInt = proc(procs, 125, "msi.dll", "MsiSourceListClearAllW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt()).toUInt()

fun MsiSourceListClearAllW(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt): UInt = memScoped { MsiSourceListClearAllW(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved) }

fun MsiSourceListAddSourceA(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt, szSource: CPointer<*>?): UInt = proc(procs, 126, "msi.dll", "MsiSourceListAddSourceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt(), address(szSource)).toUInt()

fun MsiSourceListAddSourceA(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt, szSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListAddSourceA(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved, szSource?.getPointer(this)) }

fun MsiSourceListAddSourceW(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt, szSource: CPointer<*>?): UInt = proc(procs, 127, "msi.dll", "MsiSourceListAddSourceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt(), address(szSource)).toUInt()

fun MsiSourceListAddSourceW(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt, szSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListAddSourceW(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved, szSource?.getPointer(this)) }

fun MsiSourceListForceResolutionA(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt): UInt = proc(procs, 128, "msi.dll", "MsiSourceListForceResolutionA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt()).toUInt()

fun MsiSourceListForceResolutionA(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt): UInt = memScoped { MsiSourceListForceResolutionA(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved) }

fun MsiSourceListForceResolutionW(szProduct: CPointer<*>?, szUserName: CPointer<*>?, dwReserved: UInt): UInt = proc(procs, 129, "msi.dll", "MsiSourceListForceResolutionW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(szProduct), address(szUserName), dwReserved.toInt()).toUInt()

fun MsiSourceListForceResolutionW(szProduct: CValuesRef<*>?, szUserName: CValuesRef<*>?, dwReserved: UInt): UInt = memScoped { MsiSourceListForceResolutionW(szProduct?.getPointer(this), szUserName?.getPointer(this), dwReserved) }

fun MsiSourceListAddSourceExA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szSource: CPointer<*>?, dwIndex: UInt): UInt = proc(procs, 130, "msi.dll", "MsiSourceListAddSourceExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szSource), dwIndex.toInt()).toUInt()

fun MsiSourceListAddSourceExA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szSource: CValuesRef<*>?, dwIndex: UInt): UInt = memScoped { MsiSourceListAddSourceExA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szSource?.getPointer(this), dwIndex) }

fun MsiSourceListAddSourceExW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szSource: CPointer<*>?, dwIndex: UInt): UInt = proc(procs, 131, "msi.dll", "MsiSourceListAddSourceExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szSource), dwIndex.toInt()).toUInt()

fun MsiSourceListAddSourceExW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szSource: CValuesRef<*>?, dwIndex: UInt): UInt = memScoped { MsiSourceListAddSourceExW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szSource?.getPointer(this), dwIndex) }

fun MsiSourceListAddMediaDiskA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt, szVolumeLabel: CPointer<*>?, szDiskPrompt: CPointer<*>?): UInt = proc(procs, 132, "msi.dll", "MsiSourceListAddMediaDiskA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwDiskId.toInt(), address(szVolumeLabel), address(szDiskPrompt)).toUInt()

fun MsiSourceListAddMediaDiskA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt, szVolumeLabel: CValuesRef<*>?, szDiskPrompt: CValuesRef<*>?): UInt = memScoped { MsiSourceListAddMediaDiskA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwDiskId, szVolumeLabel?.getPointer(this), szDiskPrompt?.getPointer(this)) }

fun MsiSourceListAddMediaDiskW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt, szVolumeLabel: CPointer<*>?, szDiskPrompt: CPointer<*>?): UInt = proc(procs, 133, "msi.dll", "MsiSourceListAddMediaDiskW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwDiskId.toInt(), address(szVolumeLabel), address(szDiskPrompt)).toUInt()

fun MsiSourceListAddMediaDiskW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt, szVolumeLabel: CValuesRef<*>?, szDiskPrompt: CValuesRef<*>?): UInt = memScoped { MsiSourceListAddMediaDiskW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwDiskId, szVolumeLabel?.getPointer(this), szDiskPrompt?.getPointer(this)) }

fun MsiSourceListClearSourceA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szSource: CPointer<*>?): UInt = proc(procs, 134, "msi.dll", "MsiSourceListClearSourceA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szSource)).toUInt()

fun MsiSourceListClearSourceA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListClearSourceA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szSource?.getPointer(this)) }

fun MsiSourceListClearSourceW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szSource: CPointer<*>?): UInt = proc(procs, 135, "msi.dll", "MsiSourceListClearSourceW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szSource)).toUInt()

fun MsiSourceListClearSourceW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListClearSourceW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szSource?.getPointer(this)) }

fun MsiSourceListClearMediaDiskA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt): UInt = proc(procs, 136, "msi.dll", "MsiSourceListClearMediaDiskA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwDiskId.toInt()).toUInt()

fun MsiSourceListClearMediaDiskA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt): UInt = memScoped { MsiSourceListClearMediaDiskA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwDiskId) }

fun MsiSourceListClearMediaDiskW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt): UInt = proc(procs, 137, "msi.dll", "MsiSourceListClearMediaDiskW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwDiskId.toInt()).toUInt()

fun MsiSourceListClearMediaDiskW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwDiskId: UInt): UInt = memScoped { MsiSourceListClearMediaDiskW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwDiskId) }

fun MsiSourceListClearAllExA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt): UInt = proc(procs, 138, "msi.dll", "MsiSourceListClearAllExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt()).toUInt()

fun MsiSourceListClearAllExA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt): UInt = memScoped { MsiSourceListClearAllExA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions) }

fun MsiSourceListClearAllExW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt): UInt = proc(procs, 139, "msi.dll", "MsiSourceListClearAllExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt()).toUInt()

fun MsiSourceListClearAllExW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt): UInt = memScoped { MsiSourceListClearAllExW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions) }

fun MsiSourceListForceResolutionExA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt): UInt = proc(procs, 140, "msi.dll", "MsiSourceListForceResolutionExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt()).toUInt()

fun MsiSourceListForceResolutionExA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt): UInt = memScoped { MsiSourceListForceResolutionExA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions) }

fun MsiSourceListForceResolutionExW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt): UInt = proc(procs, 141, "msi.dll", "MsiSourceListForceResolutionExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt()).toUInt()

fun MsiSourceListForceResolutionExW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt): UInt = memScoped { MsiSourceListForceResolutionExW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions) }

fun MsiSourceListSetInfoA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szProperty: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 142, "msi.dll", "MsiSourceListSetInfoA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szProperty), address(szValue)).toUInt()

fun MsiSourceListSetInfoA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSourceListSetInfoA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szProperty?.getPointer(this), szValue?.getPointer(this)) }

fun MsiSourceListSetInfoW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szProperty: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 143, "msi.dll", "MsiSourceListSetInfoW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szProperty), address(szValue)).toUInt()

fun MsiSourceListSetInfoW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSourceListSetInfoW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szProperty?.getPointer(this), szValue?.getPointer(this)) }

fun MsiSourceListGetInfoA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szProperty: CPointer<*>?, szValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 144, "msi.dll", "MsiSourceListGetInfoA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szProperty), address(szValue), address(pcchValue)).toUInt()

fun MsiSourceListGetInfoA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiSourceListGetInfoA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szProperty?.getPointer(this), szValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiSourceListGetInfoW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, szProperty: CPointer<*>?, szValue: CPointer<*>?, pcchValue: CPointer<*>?): UInt = proc(procs, 145, "msi.dll", "MsiSourceListGetInfoW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), address(szProperty), address(szValue), address(pcchValue)).toUInt()

fun MsiSourceListGetInfoW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, szProperty: CValuesRef<*>?, szValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): UInt = memScoped { MsiSourceListGetInfoW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, szProperty?.getPointer(this), szValue?.getPointer(this), pcchValue?.getPointer(this)) }

fun MsiSourceListEnumSourcesA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, szSource: CPointer<*>?, pcchSource: CPointer<*>?): UInt = proc(procs, 146, "msi.dll", "MsiSourceListEnumSourcesA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwIndex.toInt(), address(szSource), address(pcchSource)).toUInt()

fun MsiSourceListEnumSourcesA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, szSource: CValuesRef<*>?, pcchSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListEnumSourcesA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwIndex, szSource?.getPointer(this), pcchSource?.getPointer(this)) }

fun MsiSourceListEnumSourcesW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, szSource: CPointer<*>?, pcchSource: CPointer<*>?): UInt = proc(procs, 147, "msi.dll", "MsiSourceListEnumSourcesW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwIndex.toInt(), address(szSource), address(pcchSource)).toUInt()

fun MsiSourceListEnumSourcesW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, szSource: CValuesRef<*>?, pcchSource: CValuesRef<*>?): UInt = memScoped { MsiSourceListEnumSourcesW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwIndex, szSource?.getPointer(this), pcchSource?.getPointer(this)) }

fun MsiSourceListEnumMediaDisksA(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, pdwDiskId: CPointer<*>?, szVolumeLabel: CPointer<*>?, pcchVolumeLabel: CPointer<*>?, szDiskPrompt: CPointer<*>?, pcchDiskPrompt: CPointer<*>?): UInt = proc(procs, 148, "msi.dll", "MsiSourceListEnumMediaDisksA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwIndex.toInt(), address(pdwDiskId), address(szVolumeLabel), address(pcchVolumeLabel), address(szDiskPrompt), address(pcchDiskPrompt)).toUInt()

fun MsiSourceListEnumMediaDisksA(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, pdwDiskId: CValuesRef<*>?, szVolumeLabel: CValuesRef<*>?, pcchVolumeLabel: CValuesRef<*>?, szDiskPrompt: CValuesRef<*>?, pcchDiskPrompt: CValuesRef<*>?): UInt = memScoped { MsiSourceListEnumMediaDisksA(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwIndex, pdwDiskId?.getPointer(this), szVolumeLabel?.getPointer(this), pcchVolumeLabel?.getPointer(this), szDiskPrompt?.getPointer(this), pcchDiskPrompt?.getPointer(this)) }

fun MsiSourceListEnumMediaDisksW(szProductCodeOrPatchCode: CPointer<*>?, szUserSid: CPointer<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, pdwDiskId: CPointer<*>?, szVolumeLabel: CPointer<*>?, pcchVolumeLabel: CPointer<*>?, szDiskPrompt: CPointer<*>?, pcchDiskPrompt: CPointer<*>?): UInt = proc(procs, 149, "msi.dll", "MsiSourceListEnumMediaDisksW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(szProductCodeOrPatchCode), address(szUserSid), dwContext, dwOptions.toInt(), dwIndex.toInt(), address(pdwDiskId), address(szVolumeLabel), address(pcchVolumeLabel), address(szDiskPrompt), address(pcchDiskPrompt)).toUInt()

fun MsiSourceListEnumMediaDisksW(szProductCodeOrPatchCode: CValuesRef<*>?, szUserSid: CValuesRef<*>?, dwContext: Int, dwOptions: UInt, dwIndex: UInt, pdwDiskId: CValuesRef<*>?, szVolumeLabel: CValuesRef<*>?, pcchVolumeLabel: CValuesRef<*>?, szDiskPrompt: CValuesRef<*>?, pcchDiskPrompt: CValuesRef<*>?): UInt = memScoped { MsiSourceListEnumMediaDisksW(szProductCodeOrPatchCode?.getPointer(this), szUserSid?.getPointer(this), dwContext, dwOptions, dwIndex, pdwDiskId?.getPointer(this), szVolumeLabel?.getPointer(this), pcchVolumeLabel?.getPointer(this), szDiskPrompt?.getPointer(this), pcchDiskPrompt?.getPointer(this)) }

fun MsiGetFileVersionA(szFilePath: CPointer<*>?, lpVersionBuf: CPointer<*>?, pcchVersionBuf: CPointer<*>?, lpLangBuf: CPointer<*>?, pcchLangBuf: CPointer<*>?): UInt = proc(procs, 150, "msi.dll", "MsiGetFileVersionA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(szFilePath), address(lpVersionBuf), address(pcchVersionBuf), address(lpLangBuf), address(pcchLangBuf)).toUInt()

fun MsiGetFileVersionA(szFilePath: CValuesRef<*>?, lpVersionBuf: CValuesRef<*>?, pcchVersionBuf: CValuesRef<*>?, lpLangBuf: CValuesRef<*>?, pcchLangBuf: CValuesRef<*>?): UInt = memScoped { MsiGetFileVersionA(szFilePath?.getPointer(this), lpVersionBuf?.getPointer(this), pcchVersionBuf?.getPointer(this), lpLangBuf?.getPointer(this), pcchLangBuf?.getPointer(this)) }

fun MsiGetFileVersionW(szFilePath: CPointer<*>?, lpVersionBuf: CPointer<*>?, pcchVersionBuf: CPointer<*>?, lpLangBuf: CPointer<*>?, pcchLangBuf: CPointer<*>?): UInt = proc(procs, 151, "msi.dll", "MsiGetFileVersionW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(szFilePath), address(lpVersionBuf), address(pcchVersionBuf), address(lpLangBuf), address(pcchLangBuf)).toUInt()

fun MsiGetFileVersionW(szFilePath: CValuesRef<*>?, lpVersionBuf: CValuesRef<*>?, pcchVersionBuf: CValuesRef<*>?, lpLangBuf: CValuesRef<*>?, pcchLangBuf: CValuesRef<*>?): UInt = memScoped { MsiGetFileVersionW(szFilePath?.getPointer(this), lpVersionBuf?.getPointer(this), pcchVersionBuf?.getPointer(this), lpLangBuf?.getPointer(this), pcchLangBuf?.getPointer(this)) }

fun MsiGetFileHashA(szFilePath: CPointer<*>?, dwOptions: UInt, pHash: CPointer<*>?): UInt = proc(procs, 152, "msi.dll", "MsiGetFileHashA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szFilePath), dwOptions.toInt(), address(pHash)).toUInt()

fun MsiGetFileHashA(szFilePath: CValuesRef<*>?, dwOptions: UInt, pHash: CValuesRef<*>?): UInt = memScoped { MsiGetFileHashA(szFilePath?.getPointer(this), dwOptions, pHash?.getPointer(this)) }

fun MsiGetFileHashW(szFilePath: CPointer<*>?, dwOptions: UInt, pHash: CPointer<*>?): UInt = proc(procs, 153, "msi.dll", "MsiGetFileHashW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szFilePath), dwOptions.toInt(), address(pHash)).toUInt()

fun MsiGetFileHashW(szFilePath: CValuesRef<*>?, dwOptions: UInt, pHash: CValuesRef<*>?): UInt = memScoped { MsiGetFileHashW(szFilePath?.getPointer(this), dwOptions, pHash?.getPointer(this)) }

fun MsiGetFileSignatureInformationA(szSignedObjectPath: CPointer<*>?, dwFlags: UInt, ppcCertContext: CPointer<*>?, pbHashData: CPointer<*>?, pcbHashData: CPointer<*>?): Int = proc(procs, 154, "msi.dll", "MsiGetFileSignatureInformationA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(szSignedObjectPath), dwFlags.toInt(), address(ppcCertContext), address(pbHashData), address(pcbHashData))

fun MsiGetFileSignatureInformationA(szSignedObjectPath: CValuesRef<*>?, dwFlags: UInt, ppcCertContext: CValuesRef<*>?, pbHashData: CValuesRef<*>?, pcbHashData: CValuesRef<*>?): Int = memScoped { MsiGetFileSignatureInformationA(szSignedObjectPath?.getPointer(this), dwFlags, ppcCertContext?.getPointer(this), pbHashData?.getPointer(this), pcbHashData?.getPointer(this)) }

fun MsiGetFileSignatureInformationW(szSignedObjectPath: CPointer<*>?, dwFlags: UInt, ppcCertContext: CPointer<*>?, pbHashData: CPointer<*>?, pcbHashData: CPointer<*>?): Int = proc(procs, 155, "msi.dll", "MsiGetFileSignatureInformationW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(szSignedObjectPath), dwFlags.toInt(), address(ppcCertContext), address(pbHashData), address(pcbHashData))

fun MsiGetFileSignatureInformationW(szSignedObjectPath: CValuesRef<*>?, dwFlags: UInt, ppcCertContext: CValuesRef<*>?, pbHashData: CValuesRef<*>?, pcbHashData: CValuesRef<*>?): Int = memScoped { MsiGetFileSignatureInformationW(szSignedObjectPath?.getPointer(this), dwFlags, ppcCertContext?.getPointer(this), pbHashData?.getPointer(this), pcbHashData?.getPointer(this)) }

fun MsiGetShortcutTargetA(szShortcutPath: CPointer<*>?, szProductCode: CPointer<*>?, szFeatureId: CPointer<*>?, szComponentCode: CPointer<*>?): UInt = proc(procs, 156, "msi.dll", "MsiGetShortcutTargetA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szShortcutPath), address(szProductCode), address(szFeatureId), address(szComponentCode)).toUInt()

fun MsiGetShortcutTargetA(szShortcutPath: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szFeatureId: CValuesRef<*>?, szComponentCode: CValuesRef<*>?): UInt = memScoped { MsiGetShortcutTargetA(szShortcutPath?.getPointer(this), szProductCode?.getPointer(this), szFeatureId?.getPointer(this), szComponentCode?.getPointer(this)) }

fun MsiGetShortcutTargetW(szShortcutPath: CPointer<*>?, szProductCode: CPointer<*>?, szFeatureId: CPointer<*>?, szComponentCode: CPointer<*>?): UInt = proc(procs, 157, "msi.dll", "MsiGetShortcutTargetW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szShortcutPath), address(szProductCode), address(szFeatureId), address(szComponentCode)).toUInt()

fun MsiGetShortcutTargetW(szShortcutPath: CValuesRef<*>?, szProductCode: CValuesRef<*>?, szFeatureId: CValuesRef<*>?, szComponentCode: CValuesRef<*>?): UInt = memScoped { MsiGetShortcutTargetW(szShortcutPath?.getPointer(this), szProductCode?.getPointer(this), szFeatureId?.getPointer(this), szComponentCode?.getPointer(this)) }

fun MsiIsProductElevatedA(szProduct: CPointer<*>?, pfElevated: CPointer<*>?): UInt = proc(procs, 158, "msi.dll", "MsiIsProductElevatedA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(pfElevated)).toUInt()

fun MsiIsProductElevatedA(szProduct: CValuesRef<*>?, pfElevated: CValuesRef<*>?): UInt = memScoped { MsiIsProductElevatedA(szProduct?.getPointer(this), pfElevated?.getPointer(this)) }

fun MsiIsProductElevatedW(szProduct: CPointer<*>?, pfElevated: CPointer<*>?): UInt = proc(procs, 159, "msi.dll", "MsiIsProductElevatedW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szProduct), address(pfElevated)).toUInt()

fun MsiIsProductElevatedW(szProduct: CValuesRef<*>?, pfElevated: CValuesRef<*>?): UInt = memScoped { MsiIsProductElevatedW(szProduct?.getPointer(this), pfElevated?.getPointer(this)) }

fun MsiNotifySidChangeA(pOldSid: CPointer<*>?, pNewSid: CPointer<*>?): UInt = proc(procs, 160, "msi.dll", "MsiNotifySidChangeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOldSid), address(pNewSid)).toUInt()

fun MsiNotifySidChangeA(pOldSid: CValuesRef<*>?, pNewSid: CValuesRef<*>?): UInt = memScoped { MsiNotifySidChangeA(pOldSid?.getPointer(this), pNewSid?.getPointer(this)) }

fun MsiNotifySidChangeW(pOldSid: CPointer<*>?, pNewSid: CPointer<*>?): UInt = proc(procs, 161, "msi.dll", "MsiNotifySidChangeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOldSid), address(pNewSid)).toUInt()

fun MsiNotifySidChangeW(pOldSid: CValuesRef<*>?, pNewSid: CValuesRef<*>?): UInt = memScoped { MsiNotifySidChangeW(pOldSid?.getPointer(this), pNewSid?.getPointer(this)) }

fun MsiBeginTransactionA(szName: CPointer<*>?, dwTransactionAttributes: UInt, phTransactionHandle: CPointer<*>?, phChangeOfOwnerEvent: CPointer<*>?): UInt = proc(procs, 162, "msi.dll", "MsiBeginTransactionA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szName), dwTransactionAttributes.toInt(), address(phTransactionHandle), address(phChangeOfOwnerEvent)).toUInt()

fun MsiBeginTransactionA(szName: CValuesRef<*>?, dwTransactionAttributes: UInt, phTransactionHandle: CValuesRef<*>?, phChangeOfOwnerEvent: CValuesRef<*>?): UInt = memScoped { MsiBeginTransactionA(szName?.getPointer(this), dwTransactionAttributes, phTransactionHandle?.getPointer(this), phChangeOfOwnerEvent?.getPointer(this)) }

fun MsiBeginTransactionW(szName: CPointer<*>?, dwTransactionAttributes: UInt, phTransactionHandle: CPointer<*>?, phChangeOfOwnerEvent: CPointer<*>?): UInt = proc(procs, 163, "msi.dll", "MsiBeginTransactionW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szName), dwTransactionAttributes.toInt(), address(phTransactionHandle), address(phChangeOfOwnerEvent)).toUInt()

fun MsiBeginTransactionW(szName: CValuesRef<*>?, dwTransactionAttributes: UInt, phTransactionHandle: CValuesRef<*>?, phChangeOfOwnerEvent: CValuesRef<*>?): UInt = memScoped { MsiBeginTransactionW(szName?.getPointer(this), dwTransactionAttributes, phTransactionHandle?.getPointer(this), phChangeOfOwnerEvent?.getPointer(this)) }

fun MsiEndTransaction(dwTransactionState: UInt): UInt = proc(procs, 164, "msi.dll", "MsiEndTransaction").toCPointer<CFunction<(Int) -> Int>>()!!(dwTransactionState.toInt()).toUInt()

fun MsiJoinTransaction(hTransactionHandle: UInt, dwTransactionAttributes: UInt, phChangeOfOwnerEvent: CPointer<*>?): UInt = proc(procs, 165, "msi.dll", "MsiJoinTransaction").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hTransactionHandle.toInt(), dwTransactionAttributes.toInt(), address(phChangeOfOwnerEvent)).toUInt()

fun MsiJoinTransaction(hTransactionHandle: UInt, dwTransactionAttributes: UInt, phChangeOfOwnerEvent: CValuesRef<*>?): UInt = memScoped { MsiJoinTransaction(hTransactionHandle, dwTransactionAttributes, phChangeOfOwnerEvent?.getPointer(this)) }

fun MsiDatabaseOpenViewA(hDatabase: UInt, szQuery: CPointer<*>?, phView: CPointer<*>?): UInt = proc(procs, 166, "msi.dll", "MsiDatabaseOpenViewA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szQuery), address(phView)).toUInt()

fun MsiDatabaseOpenViewA(hDatabase: UInt, szQuery: CValuesRef<*>?, phView: CValuesRef<*>?): UInt = memScoped { MsiDatabaseOpenViewA(hDatabase, szQuery?.getPointer(this), phView?.getPointer(this)) }

fun MsiDatabaseOpenViewW(hDatabase: UInt, szQuery: CPointer<*>?, phView: CPointer<*>?): UInt = proc(procs, 167, "msi.dll", "MsiDatabaseOpenViewW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szQuery), address(phView)).toUInt()

fun MsiDatabaseOpenViewW(hDatabase: UInt, szQuery: CValuesRef<*>?, phView: CValuesRef<*>?): UInt = memScoped { MsiDatabaseOpenViewW(hDatabase, szQuery?.getPointer(this), phView?.getPointer(this)) }

fun MsiViewGetErrorA(hView: UInt, szColumnNameBuffer: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 168, "msi.dll", "MsiViewGetErrorA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hView.toInt(), address(szColumnNameBuffer), address(pcchBuf))

fun MsiViewGetErrorA(hView: UInt, szColumnNameBuffer: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiViewGetErrorA(hView, szColumnNameBuffer?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiViewGetErrorW(hView: UInt, szColumnNameBuffer: CPointer<*>?, pcchBuf: CPointer<*>?): Int = proc(procs, 169, "msi.dll", "MsiViewGetErrorW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hView.toInt(), address(szColumnNameBuffer), address(pcchBuf))

fun MsiViewGetErrorW(hView: UInt, szColumnNameBuffer: CValuesRef<*>?, pcchBuf: CValuesRef<*>?): Int = memScoped { MsiViewGetErrorW(hView, szColumnNameBuffer?.getPointer(this), pcchBuf?.getPointer(this)) }

fun MsiViewExecute(hView: UInt, hRecord: UInt): UInt = proc(procs, 170, "msi.dll", "MsiViewExecute").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hView.toInt(), hRecord.toInt()).toUInt()

fun MsiViewFetch(hView: UInt, phRecord: CPointer<*>?): UInt = proc(procs, 171, "msi.dll", "MsiViewFetch").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hView.toInt(), address(phRecord)).toUInt()

fun MsiViewFetch(hView: UInt, phRecord: CValuesRef<*>?): UInt = memScoped { MsiViewFetch(hView, phRecord?.getPointer(this)) }

fun MsiViewModify(hView: UInt, eModifyMode: Int, hRecord: UInt): UInt = proc(procs, 172, "msi.dll", "MsiViewModify").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hView.toInt(), eModifyMode, hRecord.toInt()).toUInt()

fun MsiViewGetColumnInfo(hView: UInt, eColumnInfo: Int, phRecord: CPointer<*>?): UInt = proc(procs, 173, "msi.dll", "MsiViewGetColumnInfo").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hView.toInt(), eColumnInfo, address(phRecord)).toUInt()

fun MsiViewGetColumnInfo(hView: UInt, eColumnInfo: Int, phRecord: CValuesRef<*>?): UInt = memScoped { MsiViewGetColumnInfo(hView, eColumnInfo, phRecord?.getPointer(this)) }

fun MsiViewClose(hView: UInt): UInt = proc(procs, 174, "msi.dll", "MsiViewClose").toCPointer<CFunction<(Int) -> Int>>()!!(hView.toInt()).toUInt()

fun MsiDatabaseGetPrimaryKeysA(hDatabase: UInt, szTableName: CPointer<*>?, phRecord: CPointer<*>?): UInt = proc(procs, 175, "msi.dll", "MsiDatabaseGetPrimaryKeysA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName), address(phRecord)).toUInt()

fun MsiDatabaseGetPrimaryKeysA(hDatabase: UInt, szTableName: CValuesRef<*>?, phRecord: CValuesRef<*>?): UInt = memScoped { MsiDatabaseGetPrimaryKeysA(hDatabase, szTableName?.getPointer(this), phRecord?.getPointer(this)) }

fun MsiDatabaseGetPrimaryKeysW(hDatabase: UInt, szTableName: CPointer<*>?, phRecord: CPointer<*>?): UInt = proc(procs, 176, "msi.dll", "MsiDatabaseGetPrimaryKeysW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName), address(phRecord)).toUInt()

fun MsiDatabaseGetPrimaryKeysW(hDatabase: UInt, szTableName: CValuesRef<*>?, phRecord: CValuesRef<*>?): UInt = memScoped { MsiDatabaseGetPrimaryKeysW(hDatabase, szTableName?.getPointer(this), phRecord?.getPointer(this)) }

fun MsiDatabaseIsTablePersistentA(hDatabase: UInt, szTableName: CPointer<*>?): Int = proc(procs, 177, "msi.dll", "MsiDatabaseIsTablePersistentA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName))

fun MsiDatabaseIsTablePersistentA(hDatabase: UInt, szTableName: CValuesRef<*>?): Int = memScoped { MsiDatabaseIsTablePersistentA(hDatabase, szTableName?.getPointer(this)) }

fun MsiDatabaseIsTablePersistentW(hDatabase: UInt, szTableName: CPointer<*>?): Int = proc(procs, 178, "msi.dll", "MsiDatabaseIsTablePersistentW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName))

fun MsiDatabaseIsTablePersistentW(hDatabase: UInt, szTableName: CValuesRef<*>?): Int = memScoped { MsiDatabaseIsTablePersistentW(hDatabase, szTableName?.getPointer(this)) }

fun MsiGetSummaryInformationA(hDatabase: UInt, szDatabasePath: CPointer<*>?, uiUpdateCount: UInt, phSummaryInfo: CPointer<*>?): UInt = proc(procs, 179, "msi.dll", "MsiGetSummaryInformationA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(hDatabase.toInt(), address(szDatabasePath), uiUpdateCount.toInt(), address(phSummaryInfo)).toUInt()

fun MsiGetSummaryInformationA(hDatabase: UInt, szDatabasePath: CValuesRef<*>?, uiUpdateCount: UInt, phSummaryInfo: CValuesRef<*>?): UInt = memScoped { MsiGetSummaryInformationA(hDatabase, szDatabasePath?.getPointer(this), uiUpdateCount, phSummaryInfo?.getPointer(this)) }

fun MsiGetSummaryInformationW(hDatabase: UInt, szDatabasePath: CPointer<*>?, uiUpdateCount: UInt, phSummaryInfo: CPointer<*>?): UInt = proc(procs, 180, "msi.dll", "MsiGetSummaryInformationW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(hDatabase.toInt(), address(szDatabasePath), uiUpdateCount.toInt(), address(phSummaryInfo)).toUInt()

fun MsiGetSummaryInformationW(hDatabase: UInt, szDatabasePath: CValuesRef<*>?, uiUpdateCount: UInt, phSummaryInfo: CValuesRef<*>?): UInt = memScoped { MsiGetSummaryInformationW(hDatabase, szDatabasePath?.getPointer(this), uiUpdateCount, phSummaryInfo?.getPointer(this)) }

fun MsiSummaryInfoGetPropertyCount(hSummaryInfo: UInt, puiPropertyCount: CPointer<*>?): UInt = proc(procs, 181, "msi.dll", "MsiSummaryInfoGetPropertyCount").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hSummaryInfo.toInt(), address(puiPropertyCount)).toUInt()

fun MsiSummaryInfoGetPropertyCount(hSummaryInfo: UInt, puiPropertyCount: CValuesRef<*>?): UInt = memScoped { MsiSummaryInfoGetPropertyCount(hSummaryInfo, puiPropertyCount?.getPointer(this)) }

fun MsiSummaryInfoSetPropertyA(hSummaryInfo: UInt, uiProperty: UInt, uiDataType: UInt, iValue: Int, pftValue: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 182, "msi.dll", "MsiSummaryInfoSetPropertyA").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long) -> Int>>()!!(hSummaryInfo.toInt(), uiProperty.toInt(), uiDataType.toInt(), iValue, address(pftValue), address(szValue)).toUInt()

fun MsiSummaryInfoSetPropertyA(hSummaryInfo: UInt, uiProperty: UInt, uiDataType: UInt, iValue: Int, pftValue: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSummaryInfoSetPropertyA(hSummaryInfo, uiProperty, uiDataType, iValue, pftValue?.getPointer(this), szValue?.getPointer(this)) }

fun MsiSummaryInfoSetPropertyW(hSummaryInfo: UInt, uiProperty: UInt, uiDataType: UInt, iValue: Int, pftValue: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 183, "msi.dll", "MsiSummaryInfoSetPropertyW").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long) -> Int>>()!!(hSummaryInfo.toInt(), uiProperty.toInt(), uiDataType.toInt(), iValue, address(pftValue), address(szValue)).toUInt()

fun MsiSummaryInfoSetPropertyW(hSummaryInfo: UInt, uiProperty: UInt, uiDataType: UInt, iValue: Int, pftValue: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSummaryInfoSetPropertyW(hSummaryInfo, uiProperty, uiDataType, iValue, pftValue?.getPointer(this), szValue?.getPointer(this)) }

fun MsiSummaryInfoGetPropertyA(hSummaryInfo: UInt, uiProperty: UInt, puiDataType: CPointer<*>?, piValue: CPointer<*>?, pftValue: CPointer<*>?, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 184, "msi.dll", "MsiSummaryInfoGetPropertyA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hSummaryInfo.toInt(), uiProperty.toInt(), address(puiDataType), address(piValue), address(pftValue), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiSummaryInfoGetPropertyA(hSummaryInfo: UInt, uiProperty: UInt, puiDataType: CValuesRef<*>?, piValue: CValuesRef<*>?, pftValue: CValuesRef<*>?, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiSummaryInfoGetPropertyA(hSummaryInfo, uiProperty, puiDataType?.getPointer(this), piValue?.getPointer(this), pftValue?.getPointer(this), szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiSummaryInfoGetPropertyW(hSummaryInfo: UInt, uiProperty: UInt, puiDataType: CPointer<*>?, piValue: CPointer<*>?, pftValue: CPointer<*>?, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 185, "msi.dll", "MsiSummaryInfoGetPropertyW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hSummaryInfo.toInt(), uiProperty.toInt(), address(puiDataType), address(piValue), address(pftValue), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiSummaryInfoGetPropertyW(hSummaryInfo: UInt, uiProperty: UInt, puiDataType: CValuesRef<*>?, piValue: CValuesRef<*>?, pftValue: CValuesRef<*>?, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiSummaryInfoGetPropertyW(hSummaryInfo, uiProperty, puiDataType?.getPointer(this), piValue?.getPointer(this), pftValue?.getPointer(this), szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiSummaryInfoPersist(hSummaryInfo: UInt): UInt = proc(procs, 186, "msi.dll", "MsiSummaryInfoPersist").toCPointer<CFunction<(Int) -> Int>>()!!(hSummaryInfo.toInt()).toUInt()

fun MsiOpenDatabaseA(szDatabasePath: CPointer<*>?, szPersist: CPointer<*>?, phDatabase: CPointer<*>?): UInt = proc(procs, 187, "msi.dll", "MsiOpenDatabaseA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDatabasePath), address(szPersist), address(phDatabase)).toUInt()

fun MsiOpenDatabaseA(szDatabasePath: CValuesRef<*>?, szPersist: CValuesRef<*>?, phDatabase: CValuesRef<*>?): UInt = memScoped { MsiOpenDatabaseA(szDatabasePath?.getPointer(this), szPersist?.getPointer(this), phDatabase?.getPointer(this)) }

fun MsiOpenDatabaseW(szDatabasePath: CPointer<*>?, szPersist: CPointer<*>?, phDatabase: CPointer<*>?): UInt = proc(procs, 188, "msi.dll", "MsiOpenDatabaseW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDatabasePath), address(szPersist), address(phDatabase)).toUInt()

fun MsiOpenDatabaseW(szDatabasePath: CValuesRef<*>?, szPersist: CValuesRef<*>?, phDatabase: CValuesRef<*>?): UInt = memScoped { MsiOpenDatabaseW(szDatabasePath?.getPointer(this), szPersist?.getPointer(this), phDatabase?.getPointer(this)) }

fun MsiDatabaseImportA(hDatabase: UInt, szFolderPath: CPointer<*>?, szFileName: CPointer<*>?): UInt = proc(procs, 189, "msi.dll", "MsiDatabaseImportA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szFolderPath), address(szFileName)).toUInt()

fun MsiDatabaseImportA(hDatabase: UInt, szFolderPath: CValuesRef<*>?, szFileName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseImportA(hDatabase, szFolderPath?.getPointer(this), szFileName?.getPointer(this)) }

fun MsiDatabaseImportW(hDatabase: UInt, szFolderPath: CPointer<*>?, szFileName: CPointer<*>?): UInt = proc(procs, 190, "msi.dll", "MsiDatabaseImportW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szFolderPath), address(szFileName)).toUInt()

fun MsiDatabaseImportW(hDatabase: UInt, szFolderPath: CValuesRef<*>?, szFileName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseImportW(hDatabase, szFolderPath?.getPointer(this), szFileName?.getPointer(this)) }

fun MsiDatabaseExportA(hDatabase: UInt, szTableName: CPointer<*>?, szFolderPath: CPointer<*>?, szFileName: CPointer<*>?): UInt = proc(procs, 191, "msi.dll", "MsiDatabaseExportA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName), address(szFolderPath), address(szFileName)).toUInt()

fun MsiDatabaseExportA(hDatabase: UInt, szTableName: CValuesRef<*>?, szFolderPath: CValuesRef<*>?, szFileName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseExportA(hDatabase, szTableName?.getPointer(this), szFolderPath?.getPointer(this), szFileName?.getPointer(this)) }

fun MsiDatabaseExportW(hDatabase: UInt, szTableName: CPointer<*>?, szFolderPath: CPointer<*>?, szFileName: CPointer<*>?): UInt = proc(procs, 192, "msi.dll", "MsiDatabaseExportW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hDatabase.toInt(), address(szTableName), address(szFolderPath), address(szFileName)).toUInt()

fun MsiDatabaseExportW(hDatabase: UInt, szTableName: CValuesRef<*>?, szFolderPath: CValuesRef<*>?, szFileName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseExportW(hDatabase, szTableName?.getPointer(this), szFolderPath?.getPointer(this), szFileName?.getPointer(this)) }

fun MsiDatabaseMergeA(hDatabase: UInt, hDatabaseMerge: UInt, szTableName: CPointer<*>?): UInt = proc(procs, 193, "msi.dll", "MsiDatabaseMergeA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hDatabase.toInt(), hDatabaseMerge.toInt(), address(szTableName)).toUInt()

fun MsiDatabaseMergeA(hDatabase: UInt, hDatabaseMerge: UInt, szTableName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseMergeA(hDatabase, hDatabaseMerge, szTableName?.getPointer(this)) }

fun MsiDatabaseMergeW(hDatabase: UInt, hDatabaseMerge: UInt, szTableName: CPointer<*>?): UInt = proc(procs, 194, "msi.dll", "MsiDatabaseMergeW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hDatabase.toInt(), hDatabaseMerge.toInt(), address(szTableName)).toUInt()

fun MsiDatabaseMergeW(hDatabase: UInt, hDatabaseMerge: UInt, szTableName: CValuesRef<*>?): UInt = memScoped { MsiDatabaseMergeW(hDatabase, hDatabaseMerge, szTableName?.getPointer(this)) }

fun MsiDatabaseGenerateTransformA(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CPointer<*>?, iReserved1: Int, iReserved2: Int): UInt = proc(procs, 195, "msi.dll", "MsiDatabaseGenerateTransformA").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(hDatabase.toInt(), hDatabaseReference.toInt(), address(szTransformFile), iReserved1, iReserved2).toUInt()

fun MsiDatabaseGenerateTransformA(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CValuesRef<*>?, iReserved1: Int, iReserved2: Int): UInt = memScoped { MsiDatabaseGenerateTransformA(hDatabase, hDatabaseReference, szTransformFile?.getPointer(this), iReserved1, iReserved2) }

fun MsiDatabaseGenerateTransformW(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CPointer<*>?, iReserved1: Int, iReserved2: Int): UInt = proc(procs, 196, "msi.dll", "MsiDatabaseGenerateTransformW").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(hDatabase.toInt(), hDatabaseReference.toInt(), address(szTransformFile), iReserved1, iReserved2).toUInt()

fun MsiDatabaseGenerateTransformW(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CValuesRef<*>?, iReserved1: Int, iReserved2: Int): UInt = memScoped { MsiDatabaseGenerateTransformW(hDatabase, hDatabaseReference, szTransformFile?.getPointer(this), iReserved1, iReserved2) }

fun MsiDatabaseApplyTransformA(hDatabase: UInt, szTransformFile: CPointer<*>?, iErrorConditions: Int): UInt = proc(procs, 197, "msi.dll", "MsiDatabaseApplyTransformA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hDatabase.toInt(), address(szTransformFile), iErrorConditions).toUInt()

fun MsiDatabaseApplyTransformA(hDatabase: UInt, szTransformFile: CValuesRef<*>?, iErrorConditions: Int): UInt = memScoped { MsiDatabaseApplyTransformA(hDatabase, szTransformFile?.getPointer(this), iErrorConditions) }

fun MsiDatabaseApplyTransformW(hDatabase: UInt, szTransformFile: CPointer<*>?, iErrorConditions: Int): UInt = proc(procs, 198, "msi.dll", "MsiDatabaseApplyTransformW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hDatabase.toInt(), address(szTransformFile), iErrorConditions).toUInt()

fun MsiDatabaseApplyTransformW(hDatabase: UInt, szTransformFile: CValuesRef<*>?, iErrorConditions: Int): UInt = memScoped { MsiDatabaseApplyTransformW(hDatabase, szTransformFile?.getPointer(this), iErrorConditions) }

fun MsiCreateTransformSummaryInfoA(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CPointer<*>?, iErrorConditions: Int, iValidation: Int): UInt = proc(procs, 199, "msi.dll", "MsiCreateTransformSummaryInfoA").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(hDatabase.toInt(), hDatabaseReference.toInt(), address(szTransformFile), iErrorConditions, iValidation).toUInt()

fun MsiCreateTransformSummaryInfoA(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CValuesRef<*>?, iErrorConditions: Int, iValidation: Int): UInt = memScoped { MsiCreateTransformSummaryInfoA(hDatabase, hDatabaseReference, szTransformFile?.getPointer(this), iErrorConditions, iValidation) }

fun MsiCreateTransformSummaryInfoW(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CPointer<*>?, iErrorConditions: Int, iValidation: Int): UInt = proc(procs, 200, "msi.dll", "MsiCreateTransformSummaryInfoW").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(hDatabase.toInt(), hDatabaseReference.toInt(), address(szTransformFile), iErrorConditions, iValidation).toUInt()

fun MsiCreateTransformSummaryInfoW(hDatabase: UInt, hDatabaseReference: UInt, szTransformFile: CValuesRef<*>?, iErrorConditions: Int, iValidation: Int): UInt = memScoped { MsiCreateTransformSummaryInfoW(hDatabase, hDatabaseReference, szTransformFile?.getPointer(this), iErrorConditions, iValidation) }

fun MsiDatabaseCommit(hDatabase: UInt): UInt = proc(procs, 201, "msi.dll", "MsiDatabaseCommit").toCPointer<CFunction<(Int) -> Int>>()!!(hDatabase.toInt()).toUInt()

fun MsiGetDatabaseState(hDatabase: UInt): Int = proc(procs, 202, "msi.dll", "MsiGetDatabaseState").toCPointer<CFunction<(Int) -> Int>>()!!(hDatabase.toInt())

fun MsiCreateRecord(cParams: UInt): UInt = proc(procs, 203, "msi.dll", "MsiCreateRecord").toCPointer<CFunction<(Int) -> Int>>()!!(cParams.toInt()).toUInt()

fun MsiRecordIsNull(hRecord: UInt, iField: UInt): Int = proc(procs, 204, "msi.dll", "MsiRecordIsNull").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hRecord.toInt(), iField.toInt())

fun MsiRecordDataSize(hRecord: UInt, iField: UInt): UInt = proc(procs, 205, "msi.dll", "MsiRecordDataSize").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hRecord.toInt(), iField.toInt()).toUInt()

fun MsiRecordSetInteger(hRecord: UInt, iField: UInt, iValue: Int): UInt = proc(procs, 206, "msi.dll", "MsiRecordSetInteger").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hRecord.toInt(), iField.toInt(), iValue).toUInt()

fun MsiRecordSetStringA(hRecord: UInt, iField: UInt, szValue: CPointer<*>?): UInt = proc(procs, 207, "msi.dll", "MsiRecordSetStringA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szValue)).toUInt()

fun MsiRecordSetStringA(hRecord: UInt, iField: UInt, szValue: CValuesRef<*>?): UInt = memScoped { MsiRecordSetStringA(hRecord, iField, szValue?.getPointer(this)) }

fun MsiRecordSetStringW(hRecord: UInt, iField: UInt, szValue: CPointer<*>?): UInt = proc(procs, 208, "msi.dll", "MsiRecordSetStringW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szValue)).toUInt()

fun MsiRecordSetStringW(hRecord: UInt, iField: UInt, szValue: CValuesRef<*>?): UInt = memScoped { MsiRecordSetStringW(hRecord, iField, szValue?.getPointer(this)) }

fun MsiRecordGetInteger(hRecord: UInt, iField: UInt): Int = proc(procs, 209, "msi.dll", "MsiRecordGetInteger").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hRecord.toInt(), iField.toInt())

fun MsiRecordGetStringA(hRecord: UInt, iField: UInt, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 210, "msi.dll", "MsiRecordGetStringA").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiRecordGetStringA(hRecord: UInt, iField: UInt, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiRecordGetStringA(hRecord, iField, szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiRecordGetStringW(hRecord: UInt, iField: UInt, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 211, "msi.dll", "MsiRecordGetStringW").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiRecordGetStringW(hRecord: UInt, iField: UInt, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiRecordGetStringW(hRecord, iField, szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiRecordGetFieldCount(hRecord: UInt): UInt = proc(procs, 212, "msi.dll", "MsiRecordGetFieldCount").toCPointer<CFunction<(Int) -> Int>>()!!(hRecord.toInt()).toUInt()

fun MsiRecordSetStreamA(hRecord: UInt, iField: UInt, szFilePath: CPointer<*>?): UInt = proc(procs, 213, "msi.dll", "MsiRecordSetStreamA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szFilePath)).toUInt()

fun MsiRecordSetStreamA(hRecord: UInt, iField: UInt, szFilePath: CValuesRef<*>?): UInt = memScoped { MsiRecordSetStreamA(hRecord, iField, szFilePath?.getPointer(this)) }

fun MsiRecordSetStreamW(hRecord: UInt, iField: UInt, szFilePath: CPointer<*>?): UInt = proc(procs, 214, "msi.dll", "MsiRecordSetStreamW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szFilePath)).toUInt()

fun MsiRecordSetStreamW(hRecord: UInt, iField: UInt, szFilePath: CValuesRef<*>?): UInt = memScoped { MsiRecordSetStreamW(hRecord, iField, szFilePath?.getPointer(this)) }

fun MsiRecordReadStream(hRecord: UInt, iField: UInt, szDataBuf: CPointer<*>?, pcbDataBuf: CPointer<*>?): UInt = proc(procs, 215, "msi.dll", "MsiRecordReadStream").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hRecord.toInt(), iField.toInt(), address(szDataBuf), address(pcbDataBuf)).toUInt()

fun MsiRecordReadStream(hRecord: UInt, iField: UInt, szDataBuf: CValuesRef<*>?, pcbDataBuf: CValuesRef<*>?): UInt = memScoped { MsiRecordReadStream(hRecord, iField, szDataBuf?.getPointer(this), pcbDataBuf?.getPointer(this)) }

fun MsiRecordClearData(hRecord: UInt): UInt = proc(procs, 216, "msi.dll", "MsiRecordClearData").toCPointer<CFunction<(Int) -> Int>>()!!(hRecord.toInt()).toUInt()

fun MsiGetActiveDatabase(hInstall: UInt): UInt = proc(procs, 217, "msi.dll", "MsiGetActiveDatabase").toCPointer<CFunction<(Int) -> Int>>()!!(hInstall.toInt()).toUInt()

fun MsiSetPropertyA(hInstall: UInt, szName: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 218, "msi.dll", "MsiSetPropertyA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szName), address(szValue)).toUInt()

fun MsiSetPropertyA(hInstall: UInt, szName: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSetPropertyA(hInstall, szName?.getPointer(this), szValue?.getPointer(this)) }

fun MsiSetPropertyW(hInstall: UInt, szName: CPointer<*>?, szValue: CPointer<*>?): UInt = proc(procs, 219, "msi.dll", "MsiSetPropertyW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szName), address(szValue)).toUInt()

fun MsiSetPropertyW(hInstall: UInt, szName: CValuesRef<*>?, szValue: CValuesRef<*>?): UInt = memScoped { MsiSetPropertyW(hInstall, szName?.getPointer(this), szValue?.getPointer(this)) }

fun MsiGetPropertyA(hInstall: UInt, szName: CPointer<*>?, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 220, "msi.dll", "MsiGetPropertyA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szName), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetPropertyA(hInstall: UInt, szName: CValuesRef<*>?, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetPropertyA(hInstall, szName?.getPointer(this), szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetPropertyW(hInstall: UInt, szName: CPointer<*>?, szValueBuf: CPointer<*>?, pcchValueBuf: CPointer<*>?): UInt = proc(procs, 221, "msi.dll", "MsiGetPropertyW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szName), address(szValueBuf), address(pcchValueBuf)).toUInt()

fun MsiGetPropertyW(hInstall: UInt, szName: CValuesRef<*>?, szValueBuf: CValuesRef<*>?, pcchValueBuf: CValuesRef<*>?): UInt = memScoped { MsiGetPropertyW(hInstall, szName?.getPointer(this), szValueBuf?.getPointer(this), pcchValueBuf?.getPointer(this)) }

fun MsiGetLanguage(hInstall: UInt): UShort = proc(procs, 222, "msi.dll", "MsiGetLanguage").toCPointer<CFunction<(Int) -> Int>>()!!(hInstall.toInt()).toUShort()

fun MsiGetMode(hInstall: UInt, eRunMode: Int): Int = proc(procs, 223, "msi.dll", "MsiGetMode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hInstall.toInt(), eRunMode)

fun MsiSetMode(hInstall: UInt, eRunMode: Int, fState: Int): UInt = proc(procs, 224, "msi.dll", "MsiSetMode").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hInstall.toInt(), eRunMode, fState).toUInt()

fun MsiFormatRecordA(hInstall: UInt, hRecord: UInt, szResultBuf: CPointer<*>?, pcchResultBuf: CPointer<*>?): UInt = proc(procs, 225, "msi.dll", "MsiFormatRecordA").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hInstall.toInt(), hRecord.toInt(), address(szResultBuf), address(pcchResultBuf)).toUInt()

fun MsiFormatRecordA(hInstall: UInt, hRecord: UInt, szResultBuf: CValuesRef<*>?, pcchResultBuf: CValuesRef<*>?): UInt = memScoped { MsiFormatRecordA(hInstall, hRecord, szResultBuf?.getPointer(this), pcchResultBuf?.getPointer(this)) }

fun MsiFormatRecordW(hInstall: UInt, hRecord: UInt, szResultBuf: CPointer<*>?, pcchResultBuf: CPointer<*>?): UInt = proc(procs, 226, "msi.dll", "MsiFormatRecordW").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hInstall.toInt(), hRecord.toInt(), address(szResultBuf), address(pcchResultBuf)).toUInt()

fun MsiFormatRecordW(hInstall: UInt, hRecord: UInt, szResultBuf: CValuesRef<*>?, pcchResultBuf: CValuesRef<*>?): UInt = memScoped { MsiFormatRecordW(hInstall, hRecord, szResultBuf?.getPointer(this), pcchResultBuf?.getPointer(this)) }

fun MsiDoActionA(hInstall: UInt, szAction: CPointer<*>?): UInt = proc(procs, 227, "msi.dll", "MsiDoActionA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hInstall.toInt(), address(szAction)).toUInt()

fun MsiDoActionA(hInstall: UInt, szAction: CValuesRef<*>?): UInt = memScoped { MsiDoActionA(hInstall, szAction?.getPointer(this)) }

fun MsiDoActionW(hInstall: UInt, szAction: CPointer<*>?): UInt = proc(procs, 228, "msi.dll", "MsiDoActionW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hInstall.toInt(), address(szAction)).toUInt()

fun MsiDoActionW(hInstall: UInt, szAction: CValuesRef<*>?): UInt = memScoped { MsiDoActionW(hInstall, szAction?.getPointer(this)) }

fun MsiSequenceA(hInstall: UInt, szTable: CPointer<*>?, iSequenceMode: Int): UInt = proc(procs, 229, "msi.dll", "MsiSequenceA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szTable), iSequenceMode).toUInt()

fun MsiSequenceA(hInstall: UInt, szTable: CValuesRef<*>?, iSequenceMode: Int): UInt = memScoped { MsiSequenceA(hInstall, szTable?.getPointer(this), iSequenceMode) }

fun MsiSequenceW(hInstall: UInt, szTable: CPointer<*>?, iSequenceMode: Int): UInt = proc(procs, 230, "msi.dll", "MsiSequenceW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szTable), iSequenceMode).toUInt()

fun MsiSequenceW(hInstall: UInt, szTable: CValuesRef<*>?, iSequenceMode: Int): UInt = memScoped { MsiSequenceW(hInstall, szTable?.getPointer(this), iSequenceMode) }

fun MsiProcessMessage(hInstall: UInt, eMessageType: Int, hRecord: UInt): Int = proc(procs, 231, "msi.dll", "MsiProcessMessage").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hInstall.toInt(), eMessageType, hRecord.toInt())

fun MsiEvaluateConditionA(hInstall: UInt, szCondition: CPointer<*>?): Int = proc(procs, 232, "msi.dll", "MsiEvaluateConditionA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hInstall.toInt(), address(szCondition))

fun MsiEvaluateConditionA(hInstall: UInt, szCondition: CValuesRef<*>?): Int = memScoped { MsiEvaluateConditionA(hInstall, szCondition?.getPointer(this)) }

fun MsiEvaluateConditionW(hInstall: UInt, szCondition: CPointer<*>?): Int = proc(procs, 233, "msi.dll", "MsiEvaluateConditionW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hInstall.toInt(), address(szCondition))

fun MsiEvaluateConditionW(hInstall: UInt, szCondition: CValuesRef<*>?): Int = memScoped { MsiEvaluateConditionW(hInstall, szCondition?.getPointer(this)) }

fun MsiGetFeatureStateA(hInstall: UInt, szFeature: CPointer<*>?, piInstalled: CPointer<*>?, piAction: CPointer<*>?): UInt = proc(procs, 234, "msi.dll", "MsiGetFeatureStateA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), address(piInstalled), address(piAction)).toUInt()

fun MsiGetFeatureStateA(hInstall: UInt, szFeature: CValuesRef<*>?, piInstalled: CValuesRef<*>?, piAction: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureStateA(hInstall, szFeature?.getPointer(this), piInstalled?.getPointer(this), piAction?.getPointer(this)) }

fun MsiGetFeatureStateW(hInstall: UInt, szFeature: CPointer<*>?, piInstalled: CPointer<*>?, piAction: CPointer<*>?): UInt = proc(procs, 235, "msi.dll", "MsiGetFeatureStateW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), address(piInstalled), address(piAction)).toUInt()

fun MsiGetFeatureStateW(hInstall: UInt, szFeature: CValuesRef<*>?, piInstalled: CValuesRef<*>?, piAction: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureStateW(hInstall, szFeature?.getPointer(this), piInstalled?.getPointer(this), piAction?.getPointer(this)) }

fun MsiSetFeatureStateA(hInstall: UInt, szFeature: CPointer<*>?, iState: Int): UInt = proc(procs, 236, "msi.dll", "MsiSetFeatureStateA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szFeature), iState).toUInt()

fun MsiSetFeatureStateA(hInstall: UInt, szFeature: CValuesRef<*>?, iState: Int): UInt = memScoped { MsiSetFeatureStateA(hInstall, szFeature?.getPointer(this), iState) }

fun MsiSetFeatureStateW(hInstall: UInt, szFeature: CPointer<*>?, iState: Int): UInt = proc(procs, 237, "msi.dll", "MsiSetFeatureStateW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szFeature), iState).toUInt()

fun MsiSetFeatureStateW(hInstall: UInt, szFeature: CValuesRef<*>?, iState: Int): UInt = memScoped { MsiSetFeatureStateW(hInstall, szFeature?.getPointer(this), iState) }

fun MsiSetFeatureAttributesA(hInstall: UInt, szFeature: CPointer<*>?, dwAttributes: UInt): UInt = proc(procs, 238, "msi.dll", "MsiSetFeatureAttributesA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szFeature), dwAttributes.toInt()).toUInt()

fun MsiSetFeatureAttributesA(hInstall: UInt, szFeature: CValuesRef<*>?, dwAttributes: UInt): UInt = memScoped { MsiSetFeatureAttributesA(hInstall, szFeature?.getPointer(this), dwAttributes) }

fun MsiSetFeatureAttributesW(hInstall: UInt, szFeature: CPointer<*>?, dwAttributes: UInt): UInt = proc(procs, 239, "msi.dll", "MsiSetFeatureAttributesW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szFeature), dwAttributes.toInt()).toUInt()

fun MsiSetFeatureAttributesW(hInstall: UInt, szFeature: CValuesRef<*>?, dwAttributes: UInt): UInt = memScoped { MsiSetFeatureAttributesW(hInstall, szFeature?.getPointer(this), dwAttributes) }

fun MsiGetComponentStateA(hInstall: UInt, szComponent: CPointer<*>?, piInstalled: CPointer<*>?, piAction: CPointer<*>?): UInt = proc(procs, 240, "msi.dll", "MsiGetComponentStateA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szComponent), address(piInstalled), address(piAction)).toUInt()

fun MsiGetComponentStateA(hInstall: UInt, szComponent: CValuesRef<*>?, piInstalled: CValuesRef<*>?, piAction: CValuesRef<*>?): UInt = memScoped { MsiGetComponentStateA(hInstall, szComponent?.getPointer(this), piInstalled?.getPointer(this), piAction?.getPointer(this)) }

fun MsiGetComponentStateW(hInstall: UInt, szComponent: CPointer<*>?, piInstalled: CPointer<*>?, piAction: CPointer<*>?): UInt = proc(procs, 241, "msi.dll", "MsiGetComponentStateW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szComponent), address(piInstalled), address(piAction)).toUInt()

fun MsiGetComponentStateW(hInstall: UInt, szComponent: CValuesRef<*>?, piInstalled: CValuesRef<*>?, piAction: CValuesRef<*>?): UInt = memScoped { MsiGetComponentStateW(hInstall, szComponent?.getPointer(this), piInstalled?.getPointer(this), piAction?.getPointer(this)) }

fun MsiSetComponentStateA(hInstall: UInt, szComponent: CPointer<*>?, iState: Int): UInt = proc(procs, 242, "msi.dll", "MsiSetComponentStateA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szComponent), iState).toUInt()

fun MsiSetComponentStateA(hInstall: UInt, szComponent: CValuesRef<*>?, iState: Int): UInt = memScoped { MsiSetComponentStateA(hInstall, szComponent?.getPointer(this), iState) }

fun MsiSetComponentStateW(hInstall: UInt, szComponent: CPointer<*>?, iState: Int): UInt = proc(procs, 243, "msi.dll", "MsiSetComponentStateW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hInstall.toInt(), address(szComponent), iState).toUInt()

fun MsiSetComponentStateW(hInstall: UInt, szComponent: CValuesRef<*>?, iState: Int): UInt = memScoped { MsiSetComponentStateW(hInstall, szComponent?.getPointer(this), iState) }

fun MsiGetFeatureCostA(hInstall: UInt, szFeature: CPointer<*>?, iCostTree: Int, iState: Int, piCost: CPointer<*>?): UInt = proc(procs, 244, "msi.dll", "MsiGetFeatureCostA").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), iCostTree, iState, address(piCost)).toUInt()

fun MsiGetFeatureCostA(hInstall: UInt, szFeature: CValuesRef<*>?, iCostTree: Int, iState: Int, piCost: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureCostA(hInstall, szFeature?.getPointer(this), iCostTree, iState, piCost?.getPointer(this)) }

fun MsiGetFeatureCostW(hInstall: UInt, szFeature: CPointer<*>?, iCostTree: Int, iState: Int, piCost: CPointer<*>?): UInt = proc(procs, 245, "msi.dll", "MsiGetFeatureCostW").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), iCostTree, iState, address(piCost)).toUInt()

fun MsiGetFeatureCostW(hInstall: UInt, szFeature: CValuesRef<*>?, iCostTree: Int, iState: Int, piCost: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureCostW(hInstall, szFeature?.getPointer(this), iCostTree, iState, piCost?.getPointer(this)) }

fun MsiEnumComponentCostsA(hInstall: UInt, szComponent: CPointer<*>?, dwIndex: UInt, iState: Int, szDriveBuf: CPointer<*>?, pcchDriveBuf: CPointer<*>?, piCost: CPointer<*>?, piTempCost: CPointer<*>?): UInt = proc(procs, 246, "msi.dll", "MsiEnumComponentCostsA").toCPointer<CFunction<(Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szComponent), dwIndex.toInt(), iState, address(szDriveBuf), address(pcchDriveBuf), address(piCost), address(piTempCost)).toUInt()

fun MsiEnumComponentCostsA(hInstall: UInt, szComponent: CValuesRef<*>?, dwIndex: UInt, iState: Int, szDriveBuf: CValuesRef<*>?, pcchDriveBuf: CValuesRef<*>?, piCost: CValuesRef<*>?, piTempCost: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentCostsA(hInstall, szComponent?.getPointer(this), dwIndex, iState, szDriveBuf?.getPointer(this), pcchDriveBuf?.getPointer(this), piCost?.getPointer(this), piTempCost?.getPointer(this)) }

fun MsiEnumComponentCostsW(hInstall: UInt, szComponent: CPointer<*>?, dwIndex: UInt, iState: Int, szDriveBuf: CPointer<*>?, pcchDriveBuf: CPointer<*>?, piCost: CPointer<*>?, piTempCost: CPointer<*>?): UInt = proc(procs, 247, "msi.dll", "MsiEnumComponentCostsW").toCPointer<CFunction<(Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szComponent), dwIndex.toInt(), iState, address(szDriveBuf), address(pcchDriveBuf), address(piCost), address(piTempCost)).toUInt()

fun MsiEnumComponentCostsW(hInstall: UInt, szComponent: CValuesRef<*>?, dwIndex: UInt, iState: Int, szDriveBuf: CValuesRef<*>?, pcchDriveBuf: CValuesRef<*>?, piCost: CValuesRef<*>?, piTempCost: CValuesRef<*>?): UInt = memScoped { MsiEnumComponentCostsW(hInstall, szComponent?.getPointer(this), dwIndex, iState, szDriveBuf?.getPointer(this), pcchDriveBuf?.getPointer(this), piCost?.getPointer(this), piTempCost?.getPointer(this)) }

fun MsiSetInstallLevel(hInstall: UInt, iInstallLevel: Int): UInt = proc(procs, 248, "msi.dll", "MsiSetInstallLevel").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hInstall.toInt(), iInstallLevel).toUInt()

fun MsiGetFeatureValidStatesA(hInstall: UInt, szFeature: CPointer<*>?, lpInstallStates: CPointer<*>?): UInt = proc(procs, 249, "msi.dll", "MsiGetFeatureValidStatesA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), address(lpInstallStates)).toUInt()

fun MsiGetFeatureValidStatesA(hInstall: UInt, szFeature: CValuesRef<*>?, lpInstallStates: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureValidStatesA(hInstall, szFeature?.getPointer(this), lpInstallStates?.getPointer(this)) }

fun MsiGetFeatureValidStatesW(hInstall: UInt, szFeature: CPointer<*>?, lpInstallStates: CPointer<*>?): UInt = proc(procs, 250, "msi.dll", "MsiGetFeatureValidStatesW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFeature), address(lpInstallStates)).toUInt()

fun MsiGetFeatureValidStatesW(hInstall: UInt, szFeature: CValuesRef<*>?, lpInstallStates: CValuesRef<*>?): UInt = memScoped { MsiGetFeatureValidStatesW(hInstall, szFeature?.getPointer(this), lpInstallStates?.getPointer(this)) }

fun MsiGetSourcePathA(hInstall: UInt, szFolder: CPointer<*>?, szPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 251, "msi.dll", "MsiGetSourcePathA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szPathBuf), address(pcchPathBuf)).toUInt()

fun MsiGetSourcePathA(hInstall: UInt, szFolder: CValuesRef<*>?, szPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiGetSourcePathA(hInstall, szFolder?.getPointer(this), szPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiGetSourcePathW(hInstall: UInt, szFolder: CPointer<*>?, szPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 252, "msi.dll", "MsiGetSourcePathW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szPathBuf), address(pcchPathBuf)).toUInt()

fun MsiGetSourcePathW(hInstall: UInt, szFolder: CValuesRef<*>?, szPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiGetSourcePathW(hInstall, szFolder?.getPointer(this), szPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiGetTargetPathA(hInstall: UInt, szFolder: CPointer<*>?, szPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 253, "msi.dll", "MsiGetTargetPathA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szPathBuf), address(pcchPathBuf)).toUInt()

fun MsiGetTargetPathA(hInstall: UInt, szFolder: CValuesRef<*>?, szPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiGetTargetPathA(hInstall, szFolder?.getPointer(this), szPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiGetTargetPathW(hInstall: UInt, szFolder: CPointer<*>?, szPathBuf: CPointer<*>?, pcchPathBuf: CPointer<*>?): UInt = proc(procs, 254, "msi.dll", "MsiGetTargetPathW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szPathBuf), address(pcchPathBuf)).toUInt()

fun MsiGetTargetPathW(hInstall: UInt, szFolder: CValuesRef<*>?, szPathBuf: CValuesRef<*>?, pcchPathBuf: CValuesRef<*>?): UInt = memScoped { MsiGetTargetPathW(hInstall, szFolder?.getPointer(this), szPathBuf?.getPointer(this), pcchPathBuf?.getPointer(this)) }

fun MsiSetTargetPathA(hInstall: UInt, szFolder: CPointer<*>?, szFolderPath: CPointer<*>?): UInt = proc(procs, 255, "msi.dll", "MsiSetTargetPathA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szFolderPath)).toUInt()

fun MsiSetTargetPathA(hInstall: UInt, szFolder: CValuesRef<*>?, szFolderPath: CValuesRef<*>?): UInt = memScoped { MsiSetTargetPathA(hInstall, szFolder?.getPointer(this), szFolderPath?.getPointer(this)) }

fun MsiSetTargetPathW(hInstall: UInt, szFolder: CPointer<*>?, szFolderPath: CPointer<*>?): UInt = proc(procs, 256, "msi.dll", "MsiSetTargetPathW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hInstall.toInt(), address(szFolder), address(szFolderPath)).toUInt()

fun MsiSetTargetPathW(hInstall: UInt, szFolder: CValuesRef<*>?, szFolderPath: CValuesRef<*>?): UInt = memScoped { MsiSetTargetPathW(hInstall, szFolder?.getPointer(this), szFolderPath?.getPointer(this)) }

fun MsiVerifyDiskSpace(hInstall: UInt): UInt = proc(procs, 257, "msi.dll", "MsiVerifyDiskSpace").toCPointer<CFunction<(Int) -> Int>>()!!(hInstall.toInt()).toUInt()

fun MsiEnableUIPreview(hDatabase: UInt, phPreview: CPointer<*>?): UInt = proc(procs, 258, "msi.dll", "MsiEnableUIPreview").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hDatabase.toInt(), address(phPreview)).toUInt()

fun MsiEnableUIPreview(hDatabase: UInt, phPreview: CValuesRef<*>?): UInt = memScoped { MsiEnableUIPreview(hDatabase, phPreview?.getPointer(this)) }

fun MsiPreviewDialogA(hPreview: UInt, szDialogName: CPointer<*>?): UInt = proc(procs, 259, "msi.dll", "MsiPreviewDialogA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hPreview.toInt(), address(szDialogName)).toUInt()

fun MsiPreviewDialogA(hPreview: UInt, szDialogName: CValuesRef<*>?): UInt = memScoped { MsiPreviewDialogA(hPreview, szDialogName?.getPointer(this)) }

fun MsiPreviewDialogW(hPreview: UInt, szDialogName: CPointer<*>?): UInt = proc(procs, 260, "msi.dll", "MsiPreviewDialogW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hPreview.toInt(), address(szDialogName)).toUInt()

fun MsiPreviewDialogW(hPreview: UInt, szDialogName: CValuesRef<*>?): UInt = memScoped { MsiPreviewDialogW(hPreview, szDialogName?.getPointer(this)) }

fun MsiPreviewBillboardA(hPreview: UInt, szControlName: CPointer<*>?, szBillboard: CPointer<*>?): UInt = proc(procs, 261, "msi.dll", "MsiPreviewBillboardA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hPreview.toInt(), address(szControlName), address(szBillboard)).toUInt()

fun MsiPreviewBillboardA(hPreview: UInt, szControlName: CValuesRef<*>?, szBillboard: CValuesRef<*>?): UInt = memScoped { MsiPreviewBillboardA(hPreview, szControlName?.getPointer(this), szBillboard?.getPointer(this)) }

fun MsiPreviewBillboardW(hPreview: UInt, szControlName: CPointer<*>?, szBillboard: CPointer<*>?): UInt = proc(procs, 262, "msi.dll", "MsiPreviewBillboardW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hPreview.toInt(), address(szControlName), address(szBillboard)).toUInt()

fun MsiPreviewBillboardW(hPreview: UInt, szControlName: CValuesRef<*>?, szBillboard: CValuesRef<*>?): UInt = memScoped { MsiPreviewBillboardW(hPreview, szControlName?.getPointer(this), szBillboard?.getPointer(this)) }

fun MsiGetLastErrorRecord(): UInt = proc(procs, 263, "msi.dll", "MsiGetLastErrorRecord").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SfcGetNextProtectedFile(RpcHandle: CPointer<*>?, ProtFileData: CPointer<*>?): Int = proc(procs, 264, "sfc.dll", "SfcGetNextProtectedFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RpcHandle), address(ProtFileData))

fun SfcGetNextProtectedFile(RpcHandle: CValuesRef<*>?, ProtFileData: CValuesRef<*>?): Int = memScoped { SfcGetNextProtectedFile(RpcHandle?.getPointer(this), ProtFileData?.getPointer(this)) }

fun SfcIsFileProtected(RpcHandle: CPointer<*>?, ProtFileName: CPointer<*>?): Int = proc(procs, 265, "sfc.dll", "SfcIsFileProtected").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RpcHandle), address(ProtFileName))

fun SfcIsFileProtected(RpcHandle: CValuesRef<*>?, ProtFileName: CValuesRef<*>?): Int = memScoped { SfcIsFileProtected(RpcHandle?.getPointer(this), ProtFileName?.getPointer(this)) }

fun SfcIsKeyProtected(KeyHandle: CPointer<*>?, SubKeyName: CPointer<*>?, KeySam: UInt): Int = proc(procs, 266, "sfc.dll", "SfcIsKeyProtected").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(KeyHandle), address(SubKeyName), KeySam.toInt())

fun SfcIsKeyProtected(KeyHandle: CValuesRef<*>?, SubKeyName: CValuesRef<*>?, KeySam: UInt): Int = memScoped { SfcIsKeyProtected(KeyHandle?.getPointer(this), SubKeyName?.getPointer(this), KeySam) }

fun SfpVerifyFile(pszFileName: CPointer<*>?, pszError: CPointer<*>?, dwErrSize: UInt): Int = proc(procs, 267, "sfc.dll", "SfpVerifyFile").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszFileName), address(pszError), dwErrSize.toInt())

fun SfpVerifyFile(pszFileName: CValuesRef<*>?, pszError: CValuesRef<*>?, dwErrSize: UInt): Int = memScoped { SfpVerifyFile(pszFileName?.getPointer(this), pszError?.getPointer(this), dwErrSize) }

fun CreatePatchFileA(OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, PatchFileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?): Int = proc(procs, 268, "mspatchc.dll", "CreatePatchFileA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(OldFileName), address(NewFileName), address(PatchFileName), OptionFlags.toInt(), address(OptionData))

fun CreatePatchFileA(OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, PatchFileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?): Int = memScoped { CreatePatchFileA(OldFileName?.getPointer(this), NewFileName?.getPointer(this), PatchFileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this)) }

fun CreatePatchFileW(OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, PatchFileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?): Int = proc(procs, 269, "mspatchc.dll", "CreatePatchFileW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(OldFileName), address(NewFileName), address(PatchFileName), OptionFlags.toInt(), address(OptionData))

fun CreatePatchFileW(OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, PatchFileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?): Int = memScoped { CreatePatchFileW(OldFileName?.getPointer(this), NewFileName?.getPointer(this), PatchFileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this)) }

fun CreatePatchFileByHandles(OldFileHandle: CPointer<*>?, NewFileHandle: CPointer<*>?, PatchFileHandle: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?): Int = proc(procs, 270, "mspatchc.dll", "CreatePatchFileByHandles").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(OldFileHandle), address(NewFileHandle), address(PatchFileHandle), OptionFlags.toInt(), address(OptionData))

fun CreatePatchFileByHandles(OldFileHandle: CValuesRef<*>?, NewFileHandle: CValuesRef<*>?, PatchFileHandle: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?): Int = memScoped { CreatePatchFileByHandles(OldFileHandle?.getPointer(this), NewFileHandle?.getPointer(this), PatchFileHandle?.getPointer(this), OptionFlags, OptionData?.getPointer(this)) }

fun CreatePatchFileExA(OldFileCount: UInt, OldFileInfoArray: CPointer<*>?, NewFileName: CPointer<*>?, PatchFileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 271, "mspatchc.dll", "CreatePatchFileExA").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(OldFileCount.toInt(), address(OldFileInfoArray), address(NewFileName), address(PatchFileName), OptionFlags.toInt(), address(OptionData), address(ProgressCallback), address(CallbackContext))

fun CreatePatchFileExA(OldFileCount: UInt, OldFileInfoArray: CValuesRef<*>?, NewFileName: CValuesRef<*>?, PatchFileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { CreatePatchFileExA(OldFileCount, OldFileInfoArray?.getPointer(this), NewFileName?.getPointer(this), PatchFileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this), ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun CreatePatchFileExW(OldFileCount: UInt, OldFileInfoArray: CPointer<*>?, NewFileName: CPointer<*>?, PatchFileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 272, "mspatchc.dll", "CreatePatchFileExW").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(OldFileCount.toInt(), address(OldFileInfoArray), address(NewFileName), address(PatchFileName), OptionFlags.toInt(), address(OptionData), address(ProgressCallback), address(CallbackContext))

fun CreatePatchFileExW(OldFileCount: UInt, OldFileInfoArray: CValuesRef<*>?, NewFileName: CValuesRef<*>?, PatchFileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { CreatePatchFileExW(OldFileCount, OldFileInfoArray?.getPointer(this), NewFileName?.getPointer(this), PatchFileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this), ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun CreatePatchFileByHandlesEx(OldFileCount: UInt, OldFileInfoArray: CPointer<*>?, NewFileHandle: CPointer<*>?, PatchFileHandle: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 273, "mspatchc.dll", "CreatePatchFileByHandlesEx").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(OldFileCount.toInt(), address(OldFileInfoArray), address(NewFileHandle), address(PatchFileHandle), OptionFlags.toInt(), address(OptionData), address(ProgressCallback), address(CallbackContext))

fun CreatePatchFileByHandlesEx(OldFileCount: UInt, OldFileInfoArray: CValuesRef<*>?, NewFileHandle: CValuesRef<*>?, PatchFileHandle: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { CreatePatchFileByHandlesEx(OldFileCount, OldFileInfoArray?.getPointer(this), NewFileHandle?.getPointer(this), PatchFileHandle?.getPointer(this), OptionFlags, OptionData?.getPointer(this), ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun ExtractPatchHeaderToFileA(PatchFileName: CPointer<*>?, PatchHeaderFileName: CPointer<*>?): Int = proc(procs, 274, "mspatchc.dll", "ExtractPatchHeaderToFileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PatchFileName), address(PatchHeaderFileName))

fun ExtractPatchHeaderToFileA(PatchFileName: CValuesRef<*>?, PatchHeaderFileName: CValuesRef<*>?): Int = memScoped { ExtractPatchHeaderToFileA(PatchFileName?.getPointer(this), PatchHeaderFileName?.getPointer(this)) }

fun ExtractPatchHeaderToFileW(PatchFileName: CPointer<*>?, PatchHeaderFileName: CPointer<*>?): Int = proc(procs, 275, "mspatchc.dll", "ExtractPatchHeaderToFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PatchFileName), address(PatchHeaderFileName))

fun ExtractPatchHeaderToFileW(PatchFileName: CValuesRef<*>?, PatchHeaderFileName: CValuesRef<*>?): Int = memScoped { ExtractPatchHeaderToFileW(PatchFileName?.getPointer(this), PatchHeaderFileName?.getPointer(this)) }

fun ExtractPatchHeaderToFileByHandles(PatchFileHandle: CPointer<*>?, PatchHeaderFileHandle: CPointer<*>?): Int = proc(procs, 276, "mspatchc.dll", "ExtractPatchHeaderToFileByHandles").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PatchFileHandle), address(PatchHeaderFileHandle))

fun ExtractPatchHeaderToFileByHandles(PatchFileHandle: CValuesRef<*>?, PatchHeaderFileHandle: CValuesRef<*>?): Int = memScoped { ExtractPatchHeaderToFileByHandles(PatchFileHandle?.getPointer(this), PatchHeaderFileHandle?.getPointer(this)) }

fun TestApplyPatchToFileA(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 277, "mspatcha.dll", "TestApplyPatchToFileA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(PatchFileName), address(OldFileName), ApplyOptionFlags.toInt())

fun TestApplyPatchToFileA(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { TestApplyPatchToFileA(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), ApplyOptionFlags) }

fun TestApplyPatchToFileW(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 278, "mspatcha.dll", "TestApplyPatchToFileW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(PatchFileName), address(OldFileName), ApplyOptionFlags.toInt())

fun TestApplyPatchToFileW(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { TestApplyPatchToFileW(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), ApplyOptionFlags) }

fun TestApplyPatchToFileByHandles(PatchFileHandle: CPointer<*>?, OldFileHandle: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 279, "mspatcha.dll", "TestApplyPatchToFileByHandles").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(PatchFileHandle), address(OldFileHandle), ApplyOptionFlags.toInt())

fun TestApplyPatchToFileByHandles(PatchFileHandle: CValuesRef<*>?, OldFileHandle: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { TestApplyPatchToFileByHandles(PatchFileHandle?.getPointer(this), OldFileHandle?.getPointer(this), ApplyOptionFlags) }

fun TestApplyPatchToFileByBuffers(PatchFileBuffer: CPointer<*>?, PatchFileSize: UInt, OldFileBuffer: CPointer<*>?, OldFileSize: UInt, NewFileSize: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 280, "mspatcha.dll", "TestApplyPatchToFileByBuffers").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(PatchFileBuffer), PatchFileSize.toInt(), address(OldFileBuffer), OldFileSize.toInt(), address(NewFileSize), ApplyOptionFlags.toInt())

fun TestApplyPatchToFileByBuffers(PatchFileBuffer: CValuesRef<*>?, PatchFileSize: UInt, OldFileBuffer: CValuesRef<*>?, OldFileSize: UInt, NewFileSize: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { TestApplyPatchToFileByBuffers(PatchFileBuffer?.getPointer(this), PatchFileSize, OldFileBuffer?.getPointer(this), OldFileSize, NewFileSize?.getPointer(this), ApplyOptionFlags) }

fun ApplyPatchToFileA(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 281, "mspatcha.dll", "ApplyPatchToFileA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(PatchFileName), address(OldFileName), address(NewFileName), ApplyOptionFlags.toInt())

fun ApplyPatchToFileA(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { ApplyPatchToFileA(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), NewFileName?.getPointer(this), ApplyOptionFlags) }

fun ApplyPatchToFileW(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 282, "mspatcha.dll", "ApplyPatchToFileW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(PatchFileName), address(OldFileName), address(NewFileName), ApplyOptionFlags.toInt())

fun ApplyPatchToFileW(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { ApplyPatchToFileW(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), NewFileName?.getPointer(this), ApplyOptionFlags) }

fun ApplyPatchToFileByHandles(PatchFileHandle: CPointer<*>?, OldFileHandle: CPointer<*>?, NewFileHandle: CPointer<*>?, ApplyOptionFlags: UInt): Int = proc(procs, 283, "mspatcha.dll", "ApplyPatchToFileByHandles").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(PatchFileHandle), address(OldFileHandle), address(NewFileHandle), ApplyOptionFlags.toInt())

fun ApplyPatchToFileByHandles(PatchFileHandle: CValuesRef<*>?, OldFileHandle: CValuesRef<*>?, NewFileHandle: CValuesRef<*>?, ApplyOptionFlags: UInt): Int = memScoped { ApplyPatchToFileByHandles(PatchFileHandle?.getPointer(this), OldFileHandle?.getPointer(this), NewFileHandle?.getPointer(this), ApplyOptionFlags) }

fun ApplyPatchToFileExA(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, ApplyOptionFlags: UInt, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 284, "mspatcha.dll", "ApplyPatchToFileExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(PatchFileName), address(OldFileName), address(NewFileName), ApplyOptionFlags.toInt(), address(ProgressCallback), address(CallbackContext))

fun ApplyPatchToFileExA(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, ApplyOptionFlags: UInt, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { ApplyPatchToFileExA(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), NewFileName?.getPointer(this), ApplyOptionFlags, ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun ApplyPatchToFileExW(PatchFileName: CPointer<*>?, OldFileName: CPointer<*>?, NewFileName: CPointer<*>?, ApplyOptionFlags: UInt, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 285, "mspatcha.dll", "ApplyPatchToFileExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(PatchFileName), address(OldFileName), address(NewFileName), ApplyOptionFlags.toInt(), address(ProgressCallback), address(CallbackContext))

fun ApplyPatchToFileExW(PatchFileName: CValuesRef<*>?, OldFileName: CValuesRef<*>?, NewFileName: CValuesRef<*>?, ApplyOptionFlags: UInt, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { ApplyPatchToFileExW(PatchFileName?.getPointer(this), OldFileName?.getPointer(this), NewFileName?.getPointer(this), ApplyOptionFlags, ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun ApplyPatchToFileByHandlesEx(PatchFileHandle: CPointer<*>?, OldFileHandle: CPointer<*>?, NewFileHandle: CPointer<*>?, ApplyOptionFlags: UInt, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 286, "mspatcha.dll", "ApplyPatchToFileByHandlesEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(PatchFileHandle), address(OldFileHandle), address(NewFileHandle), ApplyOptionFlags.toInt(), address(ProgressCallback), address(CallbackContext))

fun ApplyPatchToFileByHandlesEx(PatchFileHandle: CValuesRef<*>?, OldFileHandle: CValuesRef<*>?, NewFileHandle: CValuesRef<*>?, ApplyOptionFlags: UInt, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { ApplyPatchToFileByHandlesEx(PatchFileHandle?.getPointer(this), OldFileHandle?.getPointer(this), NewFileHandle?.getPointer(this), ApplyOptionFlags, ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun ApplyPatchToFileByBuffers(PatchFileMapped: CPointer<*>?, PatchFileSize: UInt, OldFileMapped: CPointer<*>?, OldFileSize: UInt, NewFileBuffer: CPointer<*>?, NewFileBufferSize: UInt, NewFileActualSize: CPointer<*>?, NewFileTime: CPointer<*>?, ApplyOptionFlags: UInt, ProgressCallback: CPointer<*>?, CallbackContext: CPointer<*>?): Int = proc(procs, 287, "mspatcha.dll", "ApplyPatchToFileByBuffers").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(PatchFileMapped), PatchFileSize.toInt(), address(OldFileMapped), OldFileSize.toInt(), address(NewFileBuffer), NewFileBufferSize.toInt(), address(NewFileActualSize), address(NewFileTime), ApplyOptionFlags.toInt(), address(ProgressCallback), address(CallbackContext))

fun ApplyPatchToFileByBuffers(PatchFileMapped: CValuesRef<*>?, PatchFileSize: UInt, OldFileMapped: CValuesRef<*>?, OldFileSize: UInt, NewFileBuffer: CValuesRef<*>?, NewFileBufferSize: UInt, NewFileActualSize: CValuesRef<*>?, NewFileTime: CValuesRef<*>?, ApplyOptionFlags: UInt, ProgressCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?): Int = memScoped { ApplyPatchToFileByBuffers(PatchFileMapped?.getPointer(this), PatchFileSize, OldFileMapped?.getPointer(this), OldFileSize, NewFileBuffer?.getPointer(this), NewFileBufferSize, NewFileActualSize?.getPointer(this), NewFileTime?.getPointer(this), ApplyOptionFlags, ProgressCallback?.getPointer(this), CallbackContext?.getPointer(this)) }

fun GetFilePatchSignatureA(FileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CPointer<*>?, RetainRangeCount: UInt, RetainRangeArray: CPointer<*>?, SignatureBufferSize: UInt, SignatureBuffer: CPointer<*>?): Int = proc(procs, 288, "mspatcha.dll", "GetFilePatchSignatureA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileName), OptionFlags.toInt(), address(OptionData), IgnoreRangeCount.toInt(), address(IgnoreRangeArray), RetainRangeCount.toInt(), address(RetainRangeArray), SignatureBufferSize.toInt(), address(SignatureBuffer))

fun GetFilePatchSignatureA(FileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CValuesRef<*>?, RetainRangeCount: UInt, RetainRangeArray: CValuesRef<*>?, SignatureBufferSize: UInt, SignatureBuffer: CValuesRef<*>?): Int = memScoped { GetFilePatchSignatureA(FileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this), IgnoreRangeCount, IgnoreRangeArray?.getPointer(this), RetainRangeCount, RetainRangeArray?.getPointer(this), SignatureBufferSize, SignatureBuffer?.getPointer(this)) }

fun GetFilePatchSignatureW(FileName: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CPointer<*>?, RetainRangeCount: UInt, RetainRangeArray: CPointer<*>?, SignatureBufferSize: UInt, SignatureBuffer: CPointer<*>?): Int = proc(procs, 289, "mspatcha.dll", "GetFilePatchSignatureW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileName), OptionFlags.toInt(), address(OptionData), IgnoreRangeCount.toInt(), address(IgnoreRangeArray), RetainRangeCount.toInt(), address(RetainRangeArray), SignatureBufferSize.toInt(), address(SignatureBuffer))

fun GetFilePatchSignatureW(FileName: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CValuesRef<*>?, RetainRangeCount: UInt, RetainRangeArray: CValuesRef<*>?, SignatureBufferSize: UInt, SignatureBuffer: CValuesRef<*>?): Int = memScoped { GetFilePatchSignatureW(FileName?.getPointer(this), OptionFlags, OptionData?.getPointer(this), IgnoreRangeCount, IgnoreRangeArray?.getPointer(this), RetainRangeCount, RetainRangeArray?.getPointer(this), SignatureBufferSize, SignatureBuffer?.getPointer(this)) }

fun GetFilePatchSignatureByHandle(FileHandle: CPointer<*>?, OptionFlags: UInt, OptionData: CPointer<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CPointer<*>?, RetainRangeCount: UInt, RetainRangeArray: CPointer<*>?, SignatureBufferSize: UInt, SignatureBuffer: CPointer<*>?): Int = proc(procs, 290, "mspatcha.dll", "GetFilePatchSignatureByHandle").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileHandle), OptionFlags.toInt(), address(OptionData), IgnoreRangeCount.toInt(), address(IgnoreRangeArray), RetainRangeCount.toInt(), address(RetainRangeArray), SignatureBufferSize.toInt(), address(SignatureBuffer))

fun GetFilePatchSignatureByHandle(FileHandle: CValuesRef<*>?, OptionFlags: UInt, OptionData: CValuesRef<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CValuesRef<*>?, RetainRangeCount: UInt, RetainRangeArray: CValuesRef<*>?, SignatureBufferSize: UInt, SignatureBuffer: CValuesRef<*>?): Int = memScoped { GetFilePatchSignatureByHandle(FileHandle?.getPointer(this), OptionFlags, OptionData?.getPointer(this), IgnoreRangeCount, IgnoreRangeArray?.getPointer(this), RetainRangeCount, RetainRangeArray?.getPointer(this), SignatureBufferSize, SignatureBuffer?.getPointer(this)) }

fun GetFilePatchSignatureByBuffer(FileBufferWritable: CPointer<*>?, FileSize: UInt, OptionFlags: UInt, OptionData: CPointer<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CPointer<*>?, RetainRangeCount: UInt, RetainRangeArray: CPointer<*>?, SignatureBufferSize: UInt, SignatureBuffer: CPointer<*>?): Int = proc(procs, 291, "mspatcha.dll", "GetFilePatchSignatureByBuffer").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileBufferWritable), FileSize.toInt(), OptionFlags.toInt(), address(OptionData), IgnoreRangeCount.toInt(), address(IgnoreRangeArray), RetainRangeCount.toInt(), address(RetainRangeArray), SignatureBufferSize.toInt(), address(SignatureBuffer))

fun GetFilePatchSignatureByBuffer(FileBufferWritable: CValuesRef<*>?, FileSize: UInt, OptionFlags: UInt, OptionData: CValuesRef<*>?, IgnoreRangeCount: UInt, IgnoreRangeArray: CValuesRef<*>?, RetainRangeCount: UInt, RetainRangeArray: CValuesRef<*>?, SignatureBufferSize: UInt, SignatureBuffer: CValuesRef<*>?): Int = memScoped { GetFilePatchSignatureByBuffer(FileBufferWritable?.getPointer(this), FileSize, OptionFlags, OptionData?.getPointer(this), IgnoreRangeCount, IgnoreRangeArray?.getPointer(this), RetainRangeCount, RetainRangeArray?.getPointer(this), SignatureBufferSize, SignatureBuffer?.getPointer(this)) }

fun NormalizeFileForPatchSignature(FileBuffer: CPointer<*>?, FileSize: UInt, OptionFlags: UInt, OptionData: CPointer<*>?, NewFileCoffBase: UInt, NewFileCoffTime: UInt, IgnoreRangeCount: UInt, IgnoreRangeArray: CPointer<*>?, RetainRangeCount: UInt, RetainRangeArray: CPointer<*>?): Int = proc(procs, 292, "mspatcha.dll", "NormalizeFileForPatchSignature").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(FileBuffer), FileSize.toInt(), OptionFlags.toInt(), address(OptionData), NewFileCoffBase.toInt(), NewFileCoffTime.toInt(), IgnoreRangeCount.toInt(), address(IgnoreRangeArray), RetainRangeCount.toInt(), address(RetainRangeArray))

fun NormalizeFileForPatchSignature(FileBuffer: CValuesRef<*>?, FileSize: UInt, OptionFlags: UInt, OptionData: CValuesRef<*>?, NewFileCoffBase: UInt, NewFileCoffTime: UInt, IgnoreRangeCount: UInt, IgnoreRangeArray: CValuesRef<*>?, RetainRangeCount: UInt, RetainRangeArray: CValuesRef<*>?): Int = memScoped { NormalizeFileForPatchSignature(FileBuffer?.getPointer(this), FileSize, OptionFlags, OptionData?.getPointer(this), NewFileCoffBase, NewFileCoffTime, IgnoreRangeCount, IgnoreRangeArray?.getPointer(this), RetainRangeCount, RetainRangeArray?.getPointer(this)) }

fun GetDeltaInfoB(Delta: CValue<DELTA_INPUT>, lpHeaderInfo: CPointer<*>?): Int = memScoped { proc(procs, 293, "msdelta.dll", "GetDeltaInfoB").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(Delta.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpHeaderInfo)) }

fun GetDeltaInfoB(Delta: CValue<DELTA_INPUT>, lpHeaderInfo: CValuesRef<*>?): Int = memScoped { GetDeltaInfoB(Delta, lpHeaderInfo?.getPointer(this)) }

fun GetDeltaInfoA(lpDeltaName: CPointer<*>?, lpHeaderInfo: CPointer<*>?): Int = proc(procs, 294, "msdelta.dll", "GetDeltaInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpDeltaName), address(lpHeaderInfo))

fun GetDeltaInfoA(lpDeltaName: CValuesRef<*>?, lpHeaderInfo: CValuesRef<*>?): Int = memScoped { GetDeltaInfoA(lpDeltaName?.getPointer(this), lpHeaderInfo?.getPointer(this)) }

fun GetDeltaInfoW(lpDeltaName: CPointer<*>?, lpHeaderInfo: CPointer<*>?): Int = proc(procs, 295, "msdelta.dll", "GetDeltaInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpDeltaName), address(lpHeaderInfo))

fun GetDeltaInfoW(lpDeltaName: CValuesRef<*>?, lpHeaderInfo: CValuesRef<*>?): Int = memScoped { GetDeltaInfoW(lpDeltaName?.getPointer(this), lpHeaderInfo?.getPointer(this)) }

fun ApplyDeltaGetReverseB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpReverseFileTime: CPointer<*>?, lpTarget: CPointer<*>?, lpTargetReverse: CPointer<*>?): Int = memScoped { proc(procs, 296, "msdelta.dll", "ApplyDeltaGetReverseB").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(ApplyFlags, byValue(Source.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(Delta.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpReverseFileTime), address(lpTarget), address(lpTargetReverse)) }

fun ApplyDeltaGetReverseB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpReverseFileTime: CValuesRef<*>?, lpTarget: CValuesRef<*>?, lpTargetReverse: CValuesRef<*>?): Int = memScoped { ApplyDeltaGetReverseB(ApplyFlags, Source, Delta, lpReverseFileTime?.getPointer(this), lpTarget?.getPointer(this), lpTargetReverse?.getPointer(this)) }

fun ApplyDeltaB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpTarget: CPointer<*>?): Int = memScoped { proc(procs, 297, "msdelta.dll", "ApplyDeltaB").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(ApplyFlags, byValue(Source.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(Delta.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpTarget)) }

fun ApplyDeltaB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpTarget: CValuesRef<*>?): Int = memScoped { ApplyDeltaB(ApplyFlags, Source, Delta, lpTarget?.getPointer(this)) }

fun ApplyDeltaProvidedB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpTarget: CPointer<*>?, uTargetSize: ULong): Int = memScoped { proc(procs, 298, "msdelta.dll", "ApplyDeltaProvidedB").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(ApplyFlags, byValue(Source.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(Delta.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpTarget), uTargetSize.toLong()) }

fun ApplyDeltaProvidedB(ApplyFlags: Long, Source: CValue<DELTA_INPUT>, Delta: CValue<DELTA_INPUT>, lpTarget: CValuesRef<*>?, uTargetSize: ULong): Int = memScoped { ApplyDeltaProvidedB(ApplyFlags, Source, Delta, lpTarget?.getPointer(this), uTargetSize) }

fun ApplyDeltaA(ApplyFlags: Long, lpSourceName: CPointer<*>?, lpDeltaName: CPointer<*>?, lpTargetName: CPointer<*>?): Int = proc(procs, 299, "msdelta.dll", "ApplyDeltaA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(ApplyFlags, address(lpSourceName), address(lpDeltaName), address(lpTargetName))

fun ApplyDeltaA(ApplyFlags: Long, lpSourceName: CValuesRef<*>?, lpDeltaName: CValuesRef<*>?, lpTargetName: CValuesRef<*>?): Int = memScoped { ApplyDeltaA(ApplyFlags, lpSourceName?.getPointer(this), lpDeltaName?.getPointer(this), lpTargetName?.getPointer(this)) }

fun ApplyDeltaW(ApplyFlags: Long, lpSourceName: CPointer<*>?, lpDeltaName: CPointer<*>?, lpTargetName: CPointer<*>?): Int = proc(procs, 300, "msdelta.dll", "ApplyDeltaW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(ApplyFlags, address(lpSourceName), address(lpDeltaName), address(lpTargetName))

fun ApplyDeltaW(ApplyFlags: Long, lpSourceName: CValuesRef<*>?, lpDeltaName: CValuesRef<*>?, lpTargetName: CValuesRef<*>?): Int = memScoped { ApplyDeltaW(ApplyFlags, lpSourceName?.getPointer(this), lpDeltaName?.getPointer(this), lpTargetName?.getPointer(this)) }

fun CreateDeltaB(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, Source: CValue<DELTA_INPUT>, Target: CValue<DELTA_INPUT>, SourceOptions: CValue<DELTA_INPUT>, TargetOptions: CValue<DELTA_INPUT>, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CPointer<*>?, HashAlgId: UInt, lpDelta: CPointer<*>?): Int = memScoped { proc(procs, 301, "msdelta.dll", "CreateDeltaB").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(FileTypeSet, SetFlags, ResetFlags, byValue(Source.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(Target.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(SourceOptions.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(TargetOptions.getPointer(this), sizeOf<DELTA_INPUT>()), byValue(GlobalOptions.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpTargetFileTime), HashAlgId.toInt(), address(lpDelta)) }

fun CreateDeltaB(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, Source: CValue<DELTA_INPUT>, Target: CValue<DELTA_INPUT>, SourceOptions: CValue<DELTA_INPUT>, TargetOptions: CValue<DELTA_INPUT>, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CValuesRef<*>?, HashAlgId: UInt, lpDelta: CValuesRef<*>?): Int = memScoped { CreateDeltaB(FileTypeSet, SetFlags, ResetFlags, Source, Target, SourceOptions, TargetOptions, GlobalOptions, lpTargetFileTime?.getPointer(this), HashAlgId, lpDelta?.getPointer(this)) }

fun CreateDeltaA(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, lpSourceName: CPointer<*>?, lpTargetName: CPointer<*>?, lpSourceOptionsName: CPointer<*>?, lpTargetOptionsName: CPointer<*>?, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CPointer<*>?, HashAlgId: UInt, lpDeltaName: CPointer<*>?): Int = memScoped { proc(procs, 302, "msdelta.dll", "CreateDeltaA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(FileTypeSet, SetFlags, ResetFlags, address(lpSourceName), address(lpTargetName), address(lpSourceOptionsName), address(lpTargetOptionsName), byValue(GlobalOptions.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpTargetFileTime), HashAlgId.toInt(), address(lpDeltaName)) }

fun CreateDeltaA(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, lpSourceName: CValuesRef<*>?, lpTargetName: CValuesRef<*>?, lpSourceOptionsName: CValuesRef<*>?, lpTargetOptionsName: CValuesRef<*>?, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CValuesRef<*>?, HashAlgId: UInt, lpDeltaName: CValuesRef<*>?): Int = memScoped { CreateDeltaA(FileTypeSet, SetFlags, ResetFlags, lpSourceName?.getPointer(this), lpTargetName?.getPointer(this), lpSourceOptionsName?.getPointer(this), lpTargetOptionsName?.getPointer(this), GlobalOptions, lpTargetFileTime?.getPointer(this), HashAlgId, lpDeltaName?.getPointer(this)) }

fun CreateDeltaW(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, lpSourceName: CPointer<*>?, lpTargetName: CPointer<*>?, lpSourceOptionsName: CPointer<*>?, lpTargetOptionsName: CPointer<*>?, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CPointer<*>?, HashAlgId: UInt, lpDeltaName: CPointer<*>?): Int = memScoped { proc(procs, 303, "msdelta.dll", "CreateDeltaW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(FileTypeSet, SetFlags, ResetFlags, address(lpSourceName), address(lpTargetName), address(lpSourceOptionsName), address(lpTargetOptionsName), byValue(GlobalOptions.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpTargetFileTime), HashAlgId.toInt(), address(lpDeltaName)) }

fun CreateDeltaW(FileTypeSet: Long, SetFlags: Long, ResetFlags: Long, lpSourceName: CValuesRef<*>?, lpTargetName: CValuesRef<*>?, lpSourceOptionsName: CValuesRef<*>?, lpTargetOptionsName: CValuesRef<*>?, GlobalOptions: CValue<DELTA_INPUT>, lpTargetFileTime: CValuesRef<*>?, HashAlgId: UInt, lpDeltaName: CValuesRef<*>?): Int = memScoped { CreateDeltaW(FileTypeSet, SetFlags, ResetFlags, lpSourceName?.getPointer(this), lpTargetName?.getPointer(this), lpSourceOptionsName?.getPointer(this), lpTargetOptionsName?.getPointer(this), GlobalOptions, lpTargetFileTime?.getPointer(this), HashAlgId, lpDeltaName?.getPointer(this)) }

fun GetDeltaSignatureB(FileTypeSet: Long, HashAlgId: UInt, Source: CValue<DELTA_INPUT>, lpHash: CPointer<*>?): Int = memScoped { proc(procs, 304, "msdelta.dll", "GetDeltaSignatureB").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(FileTypeSet, HashAlgId.toInt(), byValue(Source.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpHash)) }

fun GetDeltaSignatureB(FileTypeSet: Long, HashAlgId: UInt, Source: CValue<DELTA_INPUT>, lpHash: CValuesRef<*>?): Int = memScoped { GetDeltaSignatureB(FileTypeSet, HashAlgId, Source, lpHash?.getPointer(this)) }

fun GetDeltaSignatureA(FileTypeSet: Long, HashAlgId: UInt, lpSourceName: CPointer<*>?, lpHash: CPointer<*>?): Int = proc(procs, 305, "msdelta.dll", "GetDeltaSignatureA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(FileTypeSet, HashAlgId.toInt(), address(lpSourceName), address(lpHash))

fun GetDeltaSignatureA(FileTypeSet: Long, HashAlgId: UInt, lpSourceName: CValuesRef<*>?, lpHash: CValuesRef<*>?): Int = memScoped { GetDeltaSignatureA(FileTypeSet, HashAlgId, lpSourceName?.getPointer(this), lpHash?.getPointer(this)) }

fun GetDeltaSignatureW(FileTypeSet: Long, HashAlgId: UInt, lpSourceName: CPointer<*>?, lpHash: CPointer<*>?): Int = proc(procs, 306, "msdelta.dll", "GetDeltaSignatureW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(FileTypeSet, HashAlgId.toInt(), address(lpSourceName), address(lpHash))

fun GetDeltaSignatureW(FileTypeSet: Long, HashAlgId: UInt, lpSourceName: CValuesRef<*>?, lpHash: CValuesRef<*>?): Int = memScoped { GetDeltaSignatureW(FileTypeSet, HashAlgId, lpSourceName?.getPointer(this), lpHash?.getPointer(this)) }

fun DeltaNormalizeProvidedB(FileTypeSet: Long, NormalizeFlags: Long, NormalizeOptions: CValue<DELTA_INPUT>, lpSource: CPointer<*>?, uSourceSize: ULong): Int = memScoped { proc(procs, 307, "msdelta.dll", "DeltaNormalizeProvidedB").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(FileTypeSet, NormalizeFlags, byValue(NormalizeOptions.getPointer(this), sizeOf<DELTA_INPUT>()), address(lpSource), uSourceSize.toLong()) }

fun DeltaNormalizeProvidedB(FileTypeSet: Long, NormalizeFlags: Long, NormalizeOptions: CValue<DELTA_INPUT>, lpSource: CValuesRef<*>?, uSourceSize: ULong): Int = memScoped { DeltaNormalizeProvidedB(FileTypeSet, NormalizeFlags, NormalizeOptions, lpSource?.getPointer(this), uSourceSize) }

fun DeltaFree(lpMemory: CPointer<*>?): Int = proc(procs, 308, "msdelta.dll", "DeltaFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpMemory))

fun DeltaFree(lpMemory: CValuesRef<*>?): Int = memScoped { DeltaFree(lpMemory?.getPointer(this)) }

fun CreateActCtxA(pActCtx: CPointer<*>?): COpaquePointer? = proc(procs, 309, "KERNEL32.dll", "CreateActCtxA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pActCtx)).toCPointer<COpaque>()

fun CreateActCtxA(pActCtx: CValuesRef<*>?): COpaquePointer? = memScoped { CreateActCtxA(pActCtx?.getPointer(this)) }

fun CreateActCtxW(pActCtx: CPointer<*>?): COpaquePointer? = proc(procs, 310, "KERNEL32.dll", "CreateActCtxW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pActCtx)).toCPointer<COpaque>()

fun CreateActCtxW(pActCtx: CValuesRef<*>?): COpaquePointer? = memScoped { CreateActCtxW(pActCtx?.getPointer(this)) }

fun AddRefActCtx(hActCtx: CPointer<*>?): Unit = proc(procs, 311, "KERNEL32.dll", "AddRefActCtx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hActCtx))

fun AddRefActCtx(hActCtx: CValuesRef<*>?): Unit = memScoped { AddRefActCtx(hActCtx?.getPointer(this)) }

fun ReleaseActCtx(hActCtx: CPointer<*>?): Unit = proc(procs, 312, "KERNEL32.dll", "ReleaseActCtx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hActCtx))

fun ReleaseActCtx(hActCtx: CValuesRef<*>?): Unit = memScoped { ReleaseActCtx(hActCtx?.getPointer(this)) }

fun ZombifyActCtx(hActCtx: CPointer<*>?): Int = proc(procs, 313, "KERNEL32.dll", "ZombifyActCtx").toCPointer<CFunction<(Long) -> Int>>()!!(address(hActCtx))

fun ZombifyActCtx(hActCtx: CValuesRef<*>?): Int = memScoped { ZombifyActCtx(hActCtx?.getPointer(this)) }

fun ActivateActCtx(hActCtx: CPointer<*>?, lpCookie: CPointer<*>?): Int = proc(procs, 314, "KERNEL32.dll", "ActivateActCtx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hActCtx), address(lpCookie))

fun ActivateActCtx(hActCtx: CValuesRef<*>?, lpCookie: CValuesRef<*>?): Int = memScoped { ActivateActCtx(hActCtx?.getPointer(this), lpCookie?.getPointer(this)) }

fun DeactivateActCtx(dwFlags: UInt, ulCookie: ULong): Int = proc(procs, 315, "KERNEL32.dll", "DeactivateActCtx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), ulCookie.toLong())

fun GetCurrentActCtx(lphActCtx: CPointer<*>?): Int = proc(procs, 316, "KERNEL32.dll", "GetCurrentActCtx").toCPointer<CFunction<(Long) -> Int>>()!!(address(lphActCtx))

fun GetCurrentActCtx(lphActCtx: CValuesRef<*>?): Int = memScoped { GetCurrentActCtx(lphActCtx?.getPointer(this)) }

fun FindActCtxSectionStringA(dwFlags: UInt, lpExtensionGuid: CPointer<*>?, ulSectionId: UInt, lpStringToFind: CPointer<*>?, ReturnedData: CPointer<*>?): Int = proc(procs, 317, "KERNEL32.dll", "FindActCtxSectionStringA").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpExtensionGuid), ulSectionId.toInt(), address(lpStringToFind), address(ReturnedData))

fun FindActCtxSectionStringA(dwFlags: UInt, lpExtensionGuid: CValuesRef<*>?, ulSectionId: UInt, lpStringToFind: CValuesRef<*>?, ReturnedData: CValuesRef<*>?): Int = memScoped { FindActCtxSectionStringA(dwFlags, lpExtensionGuid?.getPointer(this), ulSectionId, lpStringToFind?.getPointer(this), ReturnedData?.getPointer(this)) }

fun FindActCtxSectionStringW(dwFlags: UInt, lpExtensionGuid: CPointer<*>?, ulSectionId: UInt, lpStringToFind: CPointer<*>?, ReturnedData: CPointer<*>?): Int = proc(procs, 318, "KERNEL32.dll", "FindActCtxSectionStringW").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpExtensionGuid), ulSectionId.toInt(), address(lpStringToFind), address(ReturnedData))

fun FindActCtxSectionStringW(dwFlags: UInt, lpExtensionGuid: CValuesRef<*>?, ulSectionId: UInt, lpStringToFind: CValuesRef<*>?, ReturnedData: CValuesRef<*>?): Int = memScoped { FindActCtxSectionStringW(dwFlags, lpExtensionGuid?.getPointer(this), ulSectionId, lpStringToFind?.getPointer(this), ReturnedData?.getPointer(this)) }

fun FindActCtxSectionGuid(dwFlags: UInt, lpExtensionGuid: CPointer<*>?, ulSectionId: UInt, lpGuidToFind: CPointer<*>?, ReturnedData: CPointer<*>?): Int = proc(procs, 319, "KERNEL32.dll", "FindActCtxSectionGuid").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpExtensionGuid), ulSectionId.toInt(), address(lpGuidToFind), address(ReturnedData))

fun FindActCtxSectionGuid(dwFlags: UInt, lpExtensionGuid: CValuesRef<*>?, ulSectionId: UInt, lpGuidToFind: CValuesRef<*>?, ReturnedData: CValuesRef<*>?): Int = memScoped { FindActCtxSectionGuid(dwFlags, lpExtensionGuid?.getPointer(this), ulSectionId, lpGuidToFind?.getPointer(this), ReturnedData?.getPointer(this)) }

fun QueryActCtxW(dwFlags: UInt, hActCtx: CPointer<*>?, pvSubInstance: CPointer<*>?, ulInfoClass: UInt, pvBuffer: CPointer<*>?, cbBuffer: ULong, pcbWrittenOrRequired: CPointer<*>?): Int = proc(procs, 320, "KERNEL32.dll", "QueryActCtxW").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hActCtx), address(pvSubInstance), ulInfoClass.toInt(), address(pvBuffer), cbBuffer.toLong(), address(pcbWrittenOrRequired))

fun QueryActCtxW(dwFlags: UInt, hActCtx: CValuesRef<*>?, pvSubInstance: CValuesRef<*>?, ulInfoClass: UInt, pvBuffer: CValuesRef<*>?, cbBuffer: ULong, pcbWrittenOrRequired: CValuesRef<*>?): Int = memScoped { QueryActCtxW(dwFlags, hActCtx?.getPointer(this), pvSubInstance?.getPointer(this), ulInfoClass, pvBuffer?.getPointer(this), cbBuffer, pcbWrittenOrRequired?.getPointer(this)) }

fun QueryActCtxSettingsW(dwFlags: UInt, hActCtx: CPointer<*>?, settingsNameSpace: CPointer<*>?, settingName: CPointer<*>?, pvBuffer: CPointer<*>?, dwBuffer: ULong, pdwWrittenOrRequired: CPointer<*>?): Int = proc(procs, 321, "KERNEL32.dll", "QueryActCtxSettingsW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hActCtx), address(settingsNameSpace), address(settingName), address(pvBuffer), dwBuffer.toLong(), address(pdwWrittenOrRequired))

fun QueryActCtxSettingsW(dwFlags: UInt, hActCtx: CValuesRef<*>?, settingsNameSpace: CValuesRef<*>?, settingName: CValuesRef<*>?, pvBuffer: CValuesRef<*>?, dwBuffer: ULong, pdwWrittenOrRequired: CValuesRef<*>?): Int = memScoped { QueryActCtxSettingsW(dwFlags, hActCtx?.getPointer(this), settingsNameSpace?.getPointer(this), settingName?.getPointer(this), pvBuffer?.getPointer(this), dwBuffer, pdwWrittenOrRequired?.getPointer(this)) }

class COMPATIBILITY_CONTEXT_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Id: GUID get() = memberAt(0L)
    var Type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var MaxVersionTested: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias CREATE_ASM_NAME_OBJ_FLAGS = Int

const val CANOF_PARSE_DISPLAY_NAME: Int = 1

const val CANOF_SET_DEFAULT_VALUES: Int = 2

class DELTA_HASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var HashSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HashValue: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DELTA_HEADER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var FileTypeSet: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var FileType: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Flags: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var TargetSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val TargetFileTime: platform.windows.FILETIME get() = memberAt(32L)
    var TargetHashAlgId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val TargetHash: DELTA_HASH get() = memberAt(44L)
}

class DELTA_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lpcStart: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpStart: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var uSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Editable: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DELTA_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var uSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class FUSION_INSTALL_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val guidScheme: GUID get() = memberAt(8L)
    var szIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szNonCannonicalData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias IASSEMBLYCACHE_UNINSTALL_DISPOSITION = UInt

const val IASSEMBLYCACHE_UNINSTALL_DISPOSITION_UNINSTALLED: UInt = 0x1u

const val IASSEMBLYCACHE_UNINSTALL_DISPOSITION_STILL_IN_USE: UInt = 0x2u

const val IASSEMBLYCACHE_UNINSTALL_DISPOSITION_ALREADY_UNINSTALLED: UInt = 0x3u

const val IASSEMBLYCACHE_UNINSTALL_DISPOSITION_DELETE_PENDING: UInt = 0x4u

private fun abiIAssemblyCache_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIAssemblyCache_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIAssemblyCache_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIAssemblyCache_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAssemblyCache_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IAssemblyCache(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UninstallAssembly(dwFlags: UInt, pszAssemblyName: CPointer<*>?, pRefData: CPointer<*>?, pulDisposition: CPointer<*>?): Int = checkHresult(abiIAssemblyCache_3(ptr, dwFlags, pszAssemblyName, pRefData, pulDisposition))
    fun UninstallAssembly(dwFlags: UInt, pszAssemblyName: CValuesRef<*>?, pRefData: CValuesRef<*>?, pulDisposition: CValuesRef<*>?): Int = memScoped { UninstallAssembly(dwFlags, pszAssemblyName?.getPointer(this), pRefData?.getPointer(this), pulDisposition?.getPointer(this)) }
    fun QueryAssemblyInfo(dwFlags: UInt, pszAssemblyName: CPointer<*>?, pAsmInfo: CPointer<*>?): Int = checkHresult(abiIAssemblyCache_4(ptr, dwFlags, pszAssemblyName, pAsmInfo))
    fun QueryAssemblyInfo(dwFlags: UInt, pszAssemblyName: CValuesRef<*>?, pAsmInfo: CValuesRef<*>?): Int = memScoped { QueryAssemblyInfo(dwFlags, pszAssemblyName?.getPointer(this), pAsmInfo?.getPointer(this)) }
    fun CreateAssemblyCacheItem(dwFlags: UInt, pvReserved: CPointer<*>?, ppAsmItem: CPointer<*>?, pszAssemblyName: CPointer<*>?): Int = checkHresult(abiIAssemblyCache_5(ptr, dwFlags, pvReserved, ppAsmItem, pszAssemblyName))
    fun CreateAssemblyCacheItem(dwFlags: UInt, pvReserved: CValuesRef<*>?, ppAsmItem: CValuesRef<*>?, pszAssemblyName: CValuesRef<*>?): Int = memScoped { CreateAssemblyCacheItem(dwFlags, pvReserved?.getPointer(this), ppAsmItem?.getPointer(this), pszAssemblyName?.getPointer(this)) }
    fun Reserved(ppUnk: CPointer<*>?): Int = checkHresult(abiIAssemblyCache_6(ptr, ppUnk))
    fun Reserved(ppUnk: CValuesRef<*>?): Int = memScoped { Reserved(ppUnk?.getPointer(this)) }
    fun InstallAssembly(dwFlags: UInt, pszManifestFilePath: CPointer<*>?, pRefData: CPointer<*>?): Int = checkHresult(abiIAssemblyCache_7(ptr, dwFlags, pszManifestFilePath, pRefData))
    fun InstallAssembly(dwFlags: UInt, pszManifestFilePath: CValuesRef<*>?, pRefData: CValuesRef<*>?): Int = memScoped { InstallAssembly(dwFlags, pszManifestFilePath?.getPointer(this), pRefData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe707dcdeu, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)
    }
}

interface IAssemblyCacheImpl {
    fun UninstallAssembly(dwFlags: UInt, pszAssemblyName: COpaquePointer?, pRefData: COpaquePointer?, pulDisposition: COpaquePointer?): Int
    fun QueryAssemblyInfo(dwFlags: UInt, pszAssemblyName: COpaquePointer?, pAsmInfo: COpaquePointer?): Int
    fun CreateAssemblyCacheItem(dwFlags: UInt, pvReserved: COpaquePointer?, ppAsmItem: COpaquePointer?, pszAssemblyName: COpaquePointer?): Int
    fun Reserved(ppUnk: COpaquePointer?): Int
    fun InstallAssembly(dwFlags: UInt, pszManifestFilePath: COpaquePointer?, pRefData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe707dcdeu, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe707dcdeu, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheImpl).UninstallAssembly(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheImpl).QueryAssemblyInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheImpl).CreateAssemblyCacheItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheImpl).Reserved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheImpl).InstallAssembly(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAssemblyCacheItem_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5))

private fun abiIAssemblyCacheItem_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAssemblyCacheItem_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAssemblyCacheItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateStream(dwFlags: UInt, pszStreamName: CPointer<*>?, dwFormat: UInt, dwFormatFlags: UInt, ppIStream: CPointer<*>?, puliMaxSize: CPointer<*>?): Int = checkHresult(abiIAssemblyCacheItem_3(ptr, dwFlags, pszStreamName, dwFormat, dwFormatFlags, ppIStream, puliMaxSize))
    fun CreateStream(dwFlags: UInt, pszStreamName: CValuesRef<*>?, dwFormat: UInt, dwFormatFlags: UInt, ppIStream: CValuesRef<*>?, puliMaxSize: CValuesRef<*>?): Int = memScoped { CreateStream(dwFlags, pszStreamName?.getPointer(this), dwFormat, dwFormatFlags, ppIStream?.getPointer(this), puliMaxSize?.getPointer(this)) }
    fun Commit(dwFlags: UInt, pulDisposition: CPointer<*>?): Int = checkHresult(abiIAssemblyCacheItem_4(ptr, dwFlags, pulDisposition))
    fun Commit(dwFlags: UInt, pulDisposition: CValuesRef<*>?): Int = memScoped { Commit(dwFlags, pulDisposition?.getPointer(this)) }
    fun AbortItem(): Int = checkHresult(abiIAssemblyCacheItem_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e3aaeb4u, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)
    }
}

interface IAssemblyCacheItemImpl {
    fun CreateStream(dwFlags: UInt, pszStreamName: COpaquePointer?, dwFormat: UInt, dwFormatFlags: UInt, ppIStream: COpaquePointer?, puliMaxSize: COpaquePointer?): Int
    fun Commit(dwFlags: UInt, pulDisposition: COpaquePointer?): Int
    fun AbortItem(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e3aaeb4u, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e3aaeb4u, 0xd1cdu, 0x11d2u, 0xbab900c04f8eceaeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheItemImpl).CreateStream(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheItemImpl).Commit(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAssemblyCacheItemImpl).AbortItem() } },
            ))
        }
    }
}

private fun abiIAssemblyName_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIAssemblyName_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIAssemblyName_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAssemblyName_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIAssemblyName_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Long, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5), a6.toInt(), address(a7))

private fun abiIAssemblyName_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAssemblyName_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAssemblyName_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIAssemblyName_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAssemblyName(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetProperty(PropertyId: UInt, pvProperty: CPointer<*>?, cbProperty: UInt): Int = checkHresult(abiIAssemblyName_3(ptr, PropertyId, pvProperty, cbProperty))
    fun SetProperty(PropertyId: UInt, pvProperty: CValuesRef<*>?, cbProperty: UInt): Int = memScoped { SetProperty(PropertyId, pvProperty?.getPointer(this), cbProperty) }
    fun GetProperty(PropertyId: UInt, pvProperty: CPointer<*>?, pcbProperty: CPointer<*>?): Int = checkHresult(abiIAssemblyName_4(ptr, PropertyId, pvProperty, pcbProperty))
    fun GetProperty(PropertyId: UInt, pvProperty: CValuesRef<*>?, pcbProperty: CValuesRef<*>?): Int = memScoped { GetProperty(PropertyId, pvProperty?.getPointer(this), pcbProperty?.getPointer(this)) }
    fun Finalize(): Int = checkHresult(abiIAssemblyName_5(ptr))
    fun GetDisplayName(szDisplayName: CPointer<*>?, pccDisplayName: CPointer<*>?, dwDisplayFlags: UInt): Int = checkHresult(abiIAssemblyName_6(ptr, szDisplayName, pccDisplayName, dwDisplayFlags))
    fun GetDisplayName(szDisplayName: CValuesRef<*>?, pccDisplayName: CValuesRef<*>?, dwDisplayFlags: UInt): Int = memScoped { GetDisplayName(szDisplayName?.getPointer(this), pccDisplayName?.getPointer(this), dwDisplayFlags) }
    fun Reserved(refIID: CPointer<*>?, pUnkReserved1: CPointer<*>?, pUnkReserved2: CPointer<*>?, szReserved: CPointer<*>?, llReserved: Long, pvReserved: CPointer<*>?, cbReserved: UInt, ppReserved: CPointer<*>?): Int = checkHresult(abiIAssemblyName_7(ptr, refIID, pUnkReserved1, pUnkReserved2, szReserved, llReserved, pvReserved, cbReserved, ppReserved))
    fun Reserved(refIID: CValuesRef<*>?, pUnkReserved1: CValuesRef<*>?, pUnkReserved2: CValuesRef<*>?, szReserved: CValuesRef<*>?, llReserved: Long, pvReserved: CValuesRef<*>?, cbReserved: UInt, ppReserved: CValuesRef<*>?): Int = memScoped { Reserved(refIID?.getPointer(this), pUnkReserved1?.getPointer(this), pUnkReserved2?.getPointer(this), szReserved?.getPointer(this), llReserved, pvReserved?.getPointer(this), cbReserved, ppReserved?.getPointer(this)) }
    fun GetName(lpcwBuffer: CPointer<*>?, pwzName: CPointer<*>?): Int = checkHresult(abiIAssemblyName_8(ptr, lpcwBuffer, pwzName))
    fun GetName(lpcwBuffer: CValuesRef<*>?, pwzName: CValuesRef<*>?): Int = memScoped { GetName(lpcwBuffer?.getPointer(this), pwzName?.getPointer(this)) }
    fun GetVersion(pdwVersionHi: CPointer<*>?, pdwVersionLow: CPointer<*>?): Int = checkHresult(abiIAssemblyName_9(ptr, pdwVersionHi, pdwVersionLow))
    fun GetVersion(pdwVersionHi: CValuesRef<*>?, pdwVersionLow: CValuesRef<*>?): Int = memScoped { GetVersion(pdwVersionHi?.getPointer(this), pdwVersionLow?.getPointer(this)) }
    fun IsEqual(pName: CPointer<*>?, dwCmpFlags: UInt): Int = checkHresult(abiIAssemblyName_10(ptr, pName, dwCmpFlags))
    fun IsEqual(pName: CValuesRef<*>?, dwCmpFlags: UInt): Int = memScoped { IsEqual(pName?.getPointer(this), dwCmpFlags) }
    fun Clone(pName: CPointer<*>?): Int = checkHresult(abiIAssemblyName_11(ptr, pName))
    fun Clone(pName: CValuesRef<*>?): Int = memScoped { Clone(pName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd193bc0u, 0xb4bcu, 0x11d2u, 0x983300c04fc31d2euL)
    }
}

interface IAssemblyNameImpl {
    fun SetProperty(PropertyId: UInt, pvProperty: COpaquePointer?, cbProperty: UInt): Int
    fun GetProperty(PropertyId: UInt, pvProperty: COpaquePointer?, pcbProperty: COpaquePointer?): Int
    fun Finalize(): Int
    fun GetDisplayName(szDisplayName: COpaquePointer?, pccDisplayName: COpaquePointer?, dwDisplayFlags: UInt): Int
    fun Reserved(refIID: COpaquePointer?, pUnkReserved1: COpaquePointer?, pUnkReserved2: COpaquePointer?, szReserved: COpaquePointer?, llReserved: Long, pvReserved: COpaquePointer?, cbReserved: UInt, ppReserved: COpaquePointer?): Int
    fun GetName(lpcwBuffer: COpaquePointer?, pwzName: COpaquePointer?): Int
    fun GetVersion(pdwVersionHi: COpaquePointer?, pdwVersionLow: COpaquePointer?): Int
    fun IsEqual(pName: COpaquePointer?, dwCmpFlags: UInt): Int
    fun Clone(pName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd193bc0u, 0xb4bcu, 0x11d2u, 0x983300c04fc31d2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd193bc0u, 0xb4bcu, 0x11d2u, 0x983300c04fc31d2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IAssemblyNameImpl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).Finalize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IAssemblyNameImpl).GetDisplayName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Long, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).Reserved(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).GetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IAssemblyNameImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAssemblyNameImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumMsmDependency_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumMsmDependency_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumMsmDependency_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumMsmDependency_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumMsmDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFetch: UInt, rgmsmDependencies: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumMsmDependency_3(ptr, cFetch, rgmsmDependencies, pcFetched))
    fun Next(cFetch: UInt, rgmsmDependencies: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFetch, rgmsmDependencies?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cSkip: UInt): Int = checkHresult(abiIEnumMsmDependency_4(ptr, cSkip))
    fun Reset(): Int = checkHresult(abiIEnumMsmDependency_5(ptr))
    fun Clone(pemsmDependencies: CPointer<*>?): Int = checkHresult(abiIEnumMsmDependency_6(ptr, pemsmDependencies))
    fun Clone(pemsmDependencies: CValuesRef<*>?): Int = memScoped { Clone(pemsmDependencies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82cu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IEnumMsmDependencyImpl {
    fun Next(cFetch: UInt, rgmsmDependencies: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cSkip: UInt): Int
    fun Reset(): Int
    fun Clone(pemsmDependencies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82cu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda82cu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumMsmDependencyImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumMsmDependencyImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumMsmDependencyImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumMsmDependencyImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumMsmError_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumMsmError_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumMsmError_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumMsmError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumMsmError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFetch: UInt, rgmsmErrors: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumMsmError_3(ptr, cFetch, rgmsmErrors, pcFetched))
    fun Next(cFetch: UInt, rgmsmErrors: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFetch, rgmsmErrors?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cSkip: UInt): Int = checkHresult(abiIEnumMsmError_4(ptr, cSkip))
    fun Reset(): Int = checkHresult(abiIEnumMsmError_5(ptr))
    fun Clone(pemsmErrors: CPointer<*>?): Int = checkHresult(abiIEnumMsmError_6(ptr, pemsmErrors))
    fun Clone(pemsmErrors: CValuesRef<*>?): Int = memScoped { Clone(pemsmErrors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda829u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IEnumMsmErrorImpl {
    fun Next(cFetch: UInt, rgmsmErrors: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cSkip: UInt): Int
    fun Reset(): Int
    fun Clone(pemsmErrors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda829u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda829u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumMsmErrorImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumMsmErrorImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumMsmErrorImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumMsmErrorImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumMsmString_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumMsmString_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumMsmString_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumMsmString_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumMsmString(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cFetch: UInt, rgbstrStrings: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumMsmString_3(ptr, cFetch, rgbstrStrings, pcFetched))
    fun Next(cFetch: UInt, rgbstrStrings: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cFetch, rgbstrStrings?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cSkip: UInt): Int = checkHresult(abiIEnumMsmString_4(ptr, cSkip))
    fun Reset(): Int = checkHresult(abiIEnumMsmString_5(ptr))
    fun Clone(pemsmStrings: CPointer<*>?): Int = checkHresult(abiIEnumMsmString_6(ptr, pemsmStrings))
    fun Clone(pemsmStrings: CValuesRef<*>?): Int = memScoped { Clone(pemsmStrings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda826u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IEnumMsmStringImpl {
    fun Next(cFetch: UInt, rgbstrStrings: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cSkip: UInt): Int
    fun Reset(): Int
    fun Clone(pemsmStrings: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda826u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda826u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumMsmStringImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumMsmStringImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumMsmStringImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumMsmStringImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIMsmDependencies_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMsmDependencies_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmDependencies_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmDependencies(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Item: Int, Return: CPointer<*>?): Int = checkHresult(abiIMsmDependencies_7(ptr, Item, Return))
    fun get_Item(Item: Int, Return: CValuesRef<*>?): Int = memScoped { get_Item(Item, Return?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIMsmDependencies_8(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIMsmDependencies_9(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82du, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmDependenciesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Item: Int, Return: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82du, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda82du, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependenciesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIMsmDependency_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmDependency_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmDependency_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmDependency(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Module(Module: CPointer<*>?): Int = checkHresult(abiIMsmDependency_7(ptr, Module))
    fun get_Module(Module: CValuesRef<*>?): Int = memScoped { get_Module(Module?.getPointer(this)) }
    fun get_Language(Language: CPointer<*>?): Int = checkHresult(abiIMsmDependency_8(ptr, Language))
    fun get_Language(Language: CValuesRef<*>?): Int = memScoped { get_Language(Language?.getPointer(this)) }
    fun get_Version(Version: CPointer<*>?): Int = checkHresult(abiIMsmDependency_9(ptr, Version))
    fun get_Version(Version: CValuesRef<*>?): Int = memScoped { get_Version(Version?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82bu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmDependencyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Module(Module: COpaquePointer?): Int
    fun get_Language(Language: COpaquePointer?): Int
    fun get_Version(Version: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82bu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda82bu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).get_Module(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).get_Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmDependencyImpl).get_Version(a0) } },
            ))
        }
    }
}

private fun abiIMsmError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmError_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmError(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(ErrorType: CPointer<*>?): Int = checkHresult(abiIMsmError_7(ptr, ErrorType))
    fun get_Type(ErrorType: CValuesRef<*>?): Int = memScoped { get_Type(ErrorType?.getPointer(this)) }
    fun get_Path(ErrorPath: CPointer<*>?): Int = checkHresult(abiIMsmError_8(ptr, ErrorPath))
    fun get_Path(ErrorPath: CValuesRef<*>?): Int = memScoped { get_Path(ErrorPath?.getPointer(this)) }
    fun get_Language(ErrorLanguage: CPointer<*>?): Int = checkHresult(abiIMsmError_9(ptr, ErrorLanguage))
    fun get_Language(ErrorLanguage: CValuesRef<*>?): Int = memScoped { get_Language(ErrorLanguage?.getPointer(this)) }
    fun get_DatabaseTable(ErrorTable: CPointer<*>?): Int = checkHresult(abiIMsmError_10(ptr, ErrorTable))
    fun get_DatabaseTable(ErrorTable: CValuesRef<*>?): Int = memScoped { get_DatabaseTable(ErrorTable?.getPointer(this)) }
    fun get_DatabaseKeys(ErrorKeys: CPointer<*>?): Int = checkHresult(abiIMsmError_11(ptr, ErrorKeys))
    fun get_DatabaseKeys(ErrorKeys: CValuesRef<*>?): Int = memScoped { get_DatabaseKeys(ErrorKeys?.getPointer(this)) }
    fun get_ModuleTable(ErrorTable: CPointer<*>?): Int = checkHresult(abiIMsmError_12(ptr, ErrorTable))
    fun get_ModuleTable(ErrorTable: CValuesRef<*>?): Int = memScoped { get_ModuleTable(ErrorTable?.getPointer(this)) }
    fun get_ModuleKeys(ErrorKeys: CPointer<*>?): Int = checkHresult(abiIMsmError_13(ptr, ErrorKeys))
    fun get_ModuleKeys(ErrorKeys: CValuesRef<*>?): Int = memScoped { get_ModuleKeys(ErrorKeys?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda828u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmErrorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(ErrorType: COpaquePointer?): Int
    fun get_Path(ErrorPath: COpaquePointer?): Int
    fun get_Language(ErrorLanguage: COpaquePointer?): Int
    fun get_DatabaseTable(ErrorTable: COpaquePointer?): Int
    fun get_DatabaseKeys(ErrorKeys: COpaquePointer?): Int
    fun get_ModuleTable(ErrorTable: COpaquePointer?): Int
    fun get_ModuleKeys(ErrorKeys: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda828u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda828u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_DatabaseTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_DatabaseKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_ModuleTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorImpl).get_ModuleKeys(a0) } },
            ))
        }
    }
}

private fun abiIMsmErrors_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMsmErrors_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmErrors_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmErrors(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Item: Int, Return: CPointer<*>?): Int = checkHresult(abiIMsmErrors_7(ptr, Item, Return))
    fun get_Item(Item: Int, Return: CValuesRef<*>?): Int = memScoped { get_Item(Item, Return?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIMsmErrors_8(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIMsmErrors_9(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82au, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmErrorsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Item: Int, Return: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82au, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda82au, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmErrorsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIMsmGetFiles_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmGetFiles(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ModuleFiles(Files: CPointer<*>?): Int = checkHresult(abiIMsmGetFiles_7(ptr, Files))
    fun get_ModuleFiles(Files: CValuesRef<*>?): Int = memScoped { get_ModuleFiles(Files?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7041ae26u, 0x2d78u, 0x11d2u, 0x888a00a0c981b015uL)
    }
}

interface IMsmGetFilesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ModuleFiles(Files: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7041ae26u, 0x2d78u, 0x11d2u, 0x888a00a0c981b015uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7041ae26u, 0x2d78u, 0x11d2u, 0x888a00a0c981b015uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmGetFilesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmGetFilesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmGetFilesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmGetFilesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmGetFilesImpl).get_ModuleFiles(a0) } },
            ))
        }
    }
}

private fun abiIMsmMerge_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMsmMerge_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMsmMerge_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMsmMerge_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMsmMerge_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMsmMerge_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmMerge_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmMerge(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OpenDatabase(Path: CPointer<*>?): Int = checkHresult(abiIMsmMerge_7(ptr, Path))
    fun OpenDatabase(Path: CValuesRef<*>?): Int = memScoped { OpenDatabase(Path?.getPointer(this)) }
    fun OpenModule(Path: CPointer<*>?, Language: Short): Int = checkHresult(abiIMsmMerge_8(ptr, Path, Language))
    fun OpenModule(Path: CValuesRef<*>?, Language: Short): Int = memScoped { OpenModule(Path?.getPointer(this), Language) }
    fun CloseDatabase(Commit: Short): Int = checkHresult(abiIMsmMerge_9(ptr, Commit))
    fun CloseModule(): Int = checkHresult(abiIMsmMerge_10(ptr))
    fun OpenLog(Path: CPointer<*>?): Int = checkHresult(abiIMsmMerge_11(ptr, Path))
    fun OpenLog(Path: CValuesRef<*>?): Int = memScoped { OpenLog(Path?.getPointer(this)) }
    fun CloseLog(): Int = checkHresult(abiIMsmMerge_12(ptr))
    fun Log(Message: CPointer<*>?): Int = checkHresult(abiIMsmMerge_13(ptr, Message))
    fun Log(Message: CValuesRef<*>?): Int = memScoped { Log(Message?.getPointer(this)) }
    fun get_Errors(Errors: CPointer<*>?): Int = checkHresult(abiIMsmMerge_14(ptr, Errors))
    fun get_Errors(Errors: CValuesRef<*>?): Int = memScoped { get_Errors(Errors?.getPointer(this)) }
    fun get_Dependencies(Dependencies: CPointer<*>?): Int = checkHresult(abiIMsmMerge_15(ptr, Dependencies))
    fun get_Dependencies(Dependencies: CValuesRef<*>?): Int = memScoped { get_Dependencies(Dependencies?.getPointer(this)) }
    fun Merge(Feature: CPointer<*>?, RedirectDir: CPointer<*>?): Int = checkHresult(abiIMsmMerge_16(ptr, Feature, RedirectDir))
    fun Merge(Feature: CValuesRef<*>?, RedirectDir: CValuesRef<*>?): Int = memScoped { Merge(Feature?.getPointer(this), RedirectDir?.getPointer(this)) }
    fun Connect(Feature: CPointer<*>?): Int = checkHresult(abiIMsmMerge_17(ptr, Feature))
    fun Connect(Feature: CValuesRef<*>?): Int = memScoped { Connect(Feature?.getPointer(this)) }
    fun ExtractCAB(FileName: CPointer<*>?): Int = checkHresult(abiIMsmMerge_18(ptr, FileName))
    fun ExtractCAB(FileName: CValuesRef<*>?): Int = memScoped { ExtractCAB(FileName?.getPointer(this)) }
    fun ExtractFiles(Path: CPointer<*>?): Int = checkHresult(abiIMsmMerge_19(ptr, Path))
    fun ExtractFiles(Path: CValuesRef<*>?): Int = memScoped { ExtractFiles(Path?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82eu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmMergeImpl : windows.win32.system.com.IDispatchImpl {
    fun OpenDatabase(Path: COpaquePointer?): Int
    fun OpenModule(Path: COpaquePointer?, Language: Short): Int
    fun CloseDatabase(Commit: Short): Int
    fun CloseModule(): Int
    fun OpenLog(Path: COpaquePointer?): Int
    fun CloseLog(): Int
    fun Log(Message: COpaquePointer?): Int
    fun get_Errors(Errors: COpaquePointer?): Int
    fun get_Dependencies(Dependencies: COpaquePointer?): Int
    fun Merge(Feature: COpaquePointer?, RedirectDir: COpaquePointer?): Int
    fun Connect(Feature: COpaquePointer?): Int
    fun ExtractCAB(FileName: COpaquePointer?): Int
    fun ExtractFiles(Path: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda82eu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda82eu, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).OpenDatabase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IMsmMergeImpl).OpenModule(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMsmMergeImpl).CloseDatabase(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).CloseModule() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).OpenLog(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).CloseLog() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).Log(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).get_Errors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).get_Dependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).Merge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).ExtractCAB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmMergeImpl).ExtractFiles(a0) } },
            ))
        }
    }
}

private fun abiIMsmStrings_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMsmStrings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsmStrings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsmStrings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Item: Int, Return: CPointer<*>?): Int = checkHresult(abiIMsmStrings_7(ptr, Item, Return))
    fun get_Item(Item: Int, Return: CValuesRef<*>?): Int = memScoped { get_Item(Item, Return?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIMsmStrings_8(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(NewEnum: CPointer<*>?): Int = checkHresult(abiIMsmStrings_9(ptr, NewEnum))
    fun get__NewEnum(NewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(NewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda827u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)
    }
}

interface IMsmStringsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Item: Int, Return: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(NewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadda827u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xadda827u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMsmStringsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

typealias INSTALLFEATUREATTRIBUTE = Int

const val INSTALLFEATUREATTRIBUTE_FAVORLOCAL: Int = 1

const val INSTALLFEATUREATTRIBUTE_FAVORSOURCE: Int = 2

const val INSTALLFEATUREATTRIBUTE_FOLLOWPARENT: Int = 4

const val INSTALLFEATUREATTRIBUTE_FAVORADVERTISE: Int = 8

const val INSTALLFEATUREATTRIBUTE_DISALLOWADVERTISE: Int = 16

const val INSTALLFEATUREATTRIBUTE_NOUNSUPPORTEDADVERTISE: Int = 32

typealias INSTALLLEVEL = Int

const val INSTALLLEVEL_DEFAULT: Int = 0

const val INSTALLLEVEL_MINIMUM: Int = 1

const val INSTALLLEVEL_MAXIMUM: Int = 65535

typealias INSTALLLOGATTRIBUTES = Int

const val INSTALLLOGATTRIBUTES_APPEND: Int = 1

const val INSTALLLOGATTRIBUTES_FLUSHEACHLINE: Int = 2

typealias INSTALLLOGMODE = Int

const val INSTALLLOGMODE_FATALEXIT: Int = 1

const val INSTALLLOGMODE_ERROR: Int = 2

const val INSTALLLOGMODE_WARNING: Int = 4

const val INSTALLLOGMODE_USER: Int = 8

const val INSTALLLOGMODE_INFO: Int = 16

const val INSTALLLOGMODE_RESOLVESOURCE: Int = 64

const val INSTALLLOGMODE_OUTOFDISKSPACE: Int = 128

const val INSTALLLOGMODE_ACTIONSTART: Int = 256

const val INSTALLLOGMODE_ACTIONDATA: Int = 512

const val INSTALLLOGMODE_COMMONDATA: Int = 2048

const val INSTALLLOGMODE_PROPERTYDUMP: Int = 1024

const val INSTALLLOGMODE_VERBOSE: Int = 4096

const val INSTALLLOGMODE_EXTRADEBUG: Int = 8192

const val INSTALLLOGMODE_LOGONLYONERROR: Int = 16384

const val INSTALLLOGMODE_LOGPERFORMANCE: Int = 32768

const val INSTALLLOGMODE_PROGRESS: Int = 1024

const val INSTALLLOGMODE_INITIALIZE: Int = 4096

const val INSTALLLOGMODE_TERMINATE: Int = 8192

const val INSTALLLOGMODE_SHOWDIALOG: Int = 16384

const val INSTALLLOGMODE_FILESINUSE: Int = 32

const val INSTALLLOGMODE_RMFILESINUSE: Int = 33554432

const val INSTALLLOGMODE_INSTALLSTART: Int = 67108864

const val INSTALLLOGMODE_INSTALLEND: Int = 134217728

typealias INSTALLMESSAGE = Int

const val INSTALLMESSAGE_FATALEXIT: Int = 0

const val INSTALLMESSAGE_ERROR: Int = 16777216

const val INSTALLMESSAGE_WARNING: Int = 33554432

const val INSTALLMESSAGE_USER: Int = 50331648

const val INSTALLMESSAGE_INFO: Int = 67108864

const val INSTALLMESSAGE_FILESINUSE: Int = 83886080

const val INSTALLMESSAGE_RESOLVESOURCE: Int = 100663296

const val INSTALLMESSAGE_OUTOFDISKSPACE: Int = 117440512

const val INSTALLMESSAGE_ACTIONSTART: Int = 134217728

const val INSTALLMESSAGE_ACTIONDATA: Int = 150994944

const val INSTALLMESSAGE_PROGRESS: Int = 167772160

const val INSTALLMESSAGE_COMMONDATA: Int = 184549376

const val INSTALLMESSAGE_INITIALIZE: Int = 201326592

const val INSTALLMESSAGE_TERMINATE: Int = 218103808

const val INSTALLMESSAGE_SHOWDIALOG: Int = 234881024

const val INSTALLMESSAGE_PERFORMANCE: Int = 251658240

const val INSTALLMESSAGE_RMFILESINUSE: Int = 419430400

const val INSTALLMESSAGE_INSTALLSTART: Int = 436207616

const val INSTALLMESSAGE_INSTALLEND: Int = 452984832

typealias INSTALLMODE = Int

const val INSTALLMODE_NODETECTION_ANY: Int = -4

const val INSTALLMODE_NOSOURCERESOLUTION: Int = -3

const val INSTALLMODE_NODETECTION: Int = -2

const val INSTALLMODE_EXISTING: Int = -1

const val INSTALLMODE_DEFAULT: Int = 0

typealias INSTALLSTATE = Int

const val INSTALLSTATE_NOTUSED: Int = -7

const val INSTALLSTATE_BADCONFIG: Int = -6

const val INSTALLSTATE_INCOMPLETE: Int = -5

const val INSTALLSTATE_SOURCEABSENT: Int = -4

const val INSTALLSTATE_MOREDATA: Int = -3

const val INSTALLSTATE_INVALIDARG: Int = -2

const val INSTALLSTATE_UNKNOWN: Int = -1

const val INSTALLSTATE_BROKEN: Int = 0

const val INSTALLSTATE_ADVERTISED: Int = 1

const val INSTALLSTATE_REMOVED: Int = 1

const val INSTALLSTATE_ABSENT: Int = 2

const val INSTALLSTATE_LOCAL: Int = 3

const val INSTALLSTATE_SOURCE: Int = 4

const val INSTALLSTATE_DEFAULT: Int = 5

typealias INSTALLTYPE = Int

const val INSTALLTYPE_DEFAULT: Int = 0

const val INSTALLTYPE_NETWORK_IMAGE: Int = 1

const val INSTALLTYPE_SINGLE_INSTANCE: Int = 2

typealias INSTALLUILEVEL = Int

const val INSTALLUILEVEL_NOCHANGE: Int = 0

const val INSTALLUILEVEL_DEFAULT: Int = 1

const val INSTALLUILEVEL_NONE: Int = 2

const val INSTALLUILEVEL_BASIC: Int = 3

const val INSTALLUILEVEL_REDUCED: Int = 4

const val INSTALLUILEVEL_FULL: Int = 5

const val INSTALLUILEVEL_ENDDIALOG: Int = 128

const val INSTALLUILEVEL_PROGRESSONLY: Int = 64

const val INSTALLUILEVEL_HIDECANCEL: Int = 32

const val INSTALLUILEVEL_SOURCERESONLY: Int = 256

const val INSTALLUILEVEL_UACONLY: Int = 512

private fun abiIPMApplicationInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMApplicationInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMApplicationInfo_56(self: COpaquePointer?, a0: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMApplicationInfo_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMApplicationInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_InstanceID(pInstanceID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_4(ptr, pInstanceID))
    fun get_InstanceID(pInstanceID: CValuesRef<*>?): Int = memScoped { get_InstanceID(pInstanceID?.getPointer(this)) }
    fun get_OfferID(pOfferID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_5(ptr, pOfferID))
    fun get_OfferID(pOfferID: CValuesRef<*>?): Int = memScoped { get_OfferID(pOfferID?.getPointer(this)) }
    fun get_DefaultTask(pDefaultTask: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_6(ptr, pDefaultTask))
    fun get_DefaultTask(pDefaultTask: CValuesRef<*>?): Int = memScoped { get_DefaultTask(pDefaultTask?.getPointer(this)) }
    fun get_AppTitle(pAppTitle: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_7(ptr, pAppTitle))
    fun get_AppTitle(pAppTitle: CValuesRef<*>?): Int = memScoped { get_AppTitle(pAppTitle?.getPointer(this)) }
    fun get_IconPath(pAppIconPath: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_8(ptr, pAppIconPath))
    fun get_IconPath(pAppIconPath: CValuesRef<*>?): Int = memScoped { get_IconPath(pAppIconPath?.getPointer(this)) }
    fun get_NotificationState(pIsNotified: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_9(ptr, pIsNotified))
    fun get_NotificationState(pIsNotified: CValuesRef<*>?): Int = memScoped { get_NotificationState(pIsNotified?.getPointer(this)) }
    fun get_AppInstallType(pAppInstallType: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_10(ptr, pAppInstallType))
    fun get_AppInstallType(pAppInstallType: CValuesRef<*>?): Int = memScoped { get_AppInstallType(pAppInstallType?.getPointer(this)) }
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_11(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }
    fun get_IsRevoked(pIsRevoked: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_12(ptr, pIsRevoked))
    fun get_IsRevoked(pIsRevoked: CValuesRef<*>?): Int = memScoped { get_IsRevoked(pIsRevoked?.getPointer(this)) }
    fun get_UpdateAvailable(pIsUpdateAvailable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_13(ptr, pIsUpdateAvailable))
    fun get_UpdateAvailable(pIsUpdateAvailable: CValuesRef<*>?): Int = memScoped { get_UpdateAvailable(pIsUpdateAvailable?.getPointer(this)) }
    fun get_InstallDate(pInstallDate: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_14(ptr, pInstallDate))
    fun get_InstallDate(pInstallDate: CValuesRef<*>?): Int = memScoped { get_InstallDate(pInstallDate?.getPointer(this)) }
    fun get_IsUninstallable(pIsUninstallable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_15(ptr, pIsUninstallable))
    fun get_IsUninstallable(pIsUninstallable: CValuesRef<*>?): Int = memScoped { get_IsUninstallable(pIsUninstallable?.getPointer(this)) }
    fun get_IsThemable(pIsThemable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_16(ptr, pIsThemable))
    fun get_IsThemable(pIsThemable: CValuesRef<*>?): Int = memScoped { get_IsThemable(pIsThemable?.getPointer(this)) }
    fun get_IsTrial(pIsTrial: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_17(ptr, pIsTrial))
    fun get_IsTrial(pIsTrial: CValuesRef<*>?): Int = memScoped { get_IsTrial(pIsTrial?.getPointer(this)) }
    fun get_InstallPath(pInstallPath: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_18(ptr, pInstallPath))
    fun get_InstallPath(pInstallPath: CValuesRef<*>?): Int = memScoped { get_InstallPath(pInstallPath?.getPointer(this)) }
    fun get_DataRoot(pDataRoot: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_19(ptr, pDataRoot))
    fun get_DataRoot(pDataRoot: CValuesRef<*>?): Int = memScoped { get_DataRoot(pDataRoot?.getPointer(this)) }
    fun get_Genre(pGenre: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_20(ptr, pGenre))
    fun get_Genre(pGenre: CValuesRef<*>?): Int = memScoped { get_Genre(pGenre?.getPointer(this)) }
    fun get_Publisher(pPublisher: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_21(ptr, pPublisher))
    fun get_Publisher(pPublisher: CValuesRef<*>?): Int = memScoped { get_Publisher(pPublisher?.getPointer(this)) }
    fun get_Author(pAuthor: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_22(ptr, pAuthor))
    fun get_Author(pAuthor: CValuesRef<*>?): Int = memScoped { get_Author(pAuthor?.getPointer(this)) }
    fun get_Description(pDescription: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_23(ptr, pDescription))
    fun get_Description(pDescription: CValuesRef<*>?): Int = memScoped { get_Description(pDescription?.getPointer(this)) }
    fun get_Version(pVersion: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_24(ptr, pVersion))
    fun get_Version(pVersion: CValuesRef<*>?): Int = memScoped { get_Version(pVersion?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_25(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }
    fun get_AppPlatMajorVersion(pMajorVer: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_26(ptr, pMajorVer))
    fun get_AppPlatMajorVersion(pMajorVer: CValuesRef<*>?): Int = memScoped { get_AppPlatMajorVersion(pMajorVer?.getPointer(this)) }
    fun get_AppPlatMinorVersion(pMinorVer: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_27(ptr, pMinorVer))
    fun get_AppPlatMinorVersion(pMinorVer: CValuesRef<*>?): Int = memScoped { get_AppPlatMinorVersion(pMinorVer?.getPointer(this)) }
    fun get_PublisherID(pPublisherID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_28(ptr, pPublisherID))
    fun get_PublisherID(pPublisherID: CValuesRef<*>?): Int = memScoped { get_PublisherID(pPublisherID?.getPointer(this)) }
    fun get_IsMultiCore(pIsMultiCore: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_29(ptr, pIsMultiCore))
    fun get_IsMultiCore(pIsMultiCore: CValuesRef<*>?): Int = memScoped { get_IsMultiCore(pIsMultiCore?.getPointer(this)) }
    fun get_SID(pSID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_30(ptr, pSID))
    fun get_SID(pSID: CValuesRef<*>?): Int = memScoped { get_SID(pSID?.getPointer(this)) }
    fun get_AppPlatMajorVersionLightUp(pMajorVer: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_31(ptr, pMajorVer))
    fun get_AppPlatMajorVersionLightUp(pMajorVer: CValuesRef<*>?): Int = memScoped { get_AppPlatMajorVersionLightUp(pMajorVer?.getPointer(this)) }
    fun get_AppPlatMinorVersionLightUp(pMinorVer: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_32(ptr, pMinorVer))
    fun get_AppPlatMinorVersionLightUp(pMinorVer: CValuesRef<*>?): Int = memScoped { get_AppPlatMinorVersionLightUp(pMinorVer?.getPointer(this)) }
    fun set_UpdateAvailable(IsUpdateAvailable: Int): Int = checkHresult(abiIPMApplicationInfo_33(ptr, IsUpdateAvailable))
    fun set_NotificationState(IsNotified: Int): Int = checkHresult(abiIPMApplicationInfo_34(ptr, IsNotified))
    fun set_IconPath(AppIconPath: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_35(ptr, AppIconPath))
    fun set_IconPath(AppIconPath: CValuesRef<*>?): Int = memScoped { set_IconPath(AppIconPath?.getPointer(this)) }
    fun set_UninstallableState(IsUninstallable: Int): Int = checkHresult(abiIPMApplicationInfo_36(ptr, IsUninstallable))
    fun get_IsPinableOnKidZone(pIsPinable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_37(ptr, pIsPinable))
    fun get_IsPinableOnKidZone(pIsPinable: CValuesRef<*>?): Int = memScoped { get_IsPinableOnKidZone(pIsPinable?.getPointer(this)) }
    fun get_IsOriginallyPreInstalled(pIsPreinstalled: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_38(ptr, pIsPreinstalled))
    fun get_IsOriginallyPreInstalled(pIsPreinstalled: CValuesRef<*>?): Int = memScoped { get_IsOriginallyPreInstalled(pIsPreinstalled?.getPointer(this)) }
    fun get_IsInstallOnSD(pIsInstallOnSD: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_39(ptr, pIsInstallOnSD))
    fun get_IsInstallOnSD(pIsInstallOnSD: CValuesRef<*>?): Int = memScoped { get_IsInstallOnSD(pIsInstallOnSD?.getPointer(this)) }
    fun get_IsOptoutOnSD(pIsOptoutOnSD: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_40(ptr, pIsOptoutOnSD))
    fun get_IsOptoutOnSD(pIsOptoutOnSD: CValuesRef<*>?): Int = memScoped { get_IsOptoutOnSD(pIsOptoutOnSD?.getPointer(this)) }
    fun get_IsOptoutBackupRestore(pIsOptoutBackupRestore: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_41(ptr, pIsOptoutBackupRestore))
    fun get_IsOptoutBackupRestore(pIsOptoutBackupRestore: CValuesRef<*>?): Int = memScoped { get_IsOptoutBackupRestore(pIsOptoutBackupRestore?.getPointer(this)) }
    fun set_EnterpriseDisabled(IsDisabled: Int): Int = checkHresult(abiIPMApplicationInfo_42(ptr, IsDisabled))
    fun set_EnterpriseUninstallable(IsUninstallable: Int): Int = checkHresult(abiIPMApplicationInfo_43(ptr, IsUninstallable))
    fun get_EnterpriseDisabled(IsDisabled: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_44(ptr, IsDisabled))
    fun get_EnterpriseDisabled(IsDisabled: CValuesRef<*>?): Int = memScoped { get_EnterpriseDisabled(IsDisabled?.getPointer(this)) }
    fun get_EnterpriseUninstallable(IsUninstallable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_45(ptr, IsUninstallable))
    fun get_EnterpriseUninstallable(IsUninstallable: CValuesRef<*>?): Int = memScoped { get_EnterpriseUninstallable(IsUninstallable?.getPointer(this)) }
    fun get_IsVisibleOnAppList(pIsVisible: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_46(ptr, pIsVisible))
    fun get_IsVisibleOnAppList(pIsVisible: CValuesRef<*>?): Int = memScoped { get_IsVisibleOnAppList(pIsVisible?.getPointer(this)) }
    fun get_IsInboxApp(pIsInboxApp: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_47(ptr, pIsInboxApp))
    fun get_IsInboxApp(pIsInboxApp: CValuesRef<*>?): Int = memScoped { get_IsInboxApp(pIsInboxApp?.getPointer(this)) }
    fun get_StorageID(pStorageID: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_48(ptr, pStorageID))
    fun get_StorageID(pStorageID: CValuesRef<*>?): Int = memScoped { get_StorageID(pStorageID?.getPointer(this)) }
    fun get_StartAppBlob(pBlob: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_49(ptr, pBlob))
    fun get_StartAppBlob(pBlob: CValuesRef<*>?): Int = memScoped { get_StartAppBlob(pBlob?.getPointer(this)) }
    fun get_IsMovable(pIsMovable: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_50(ptr, pIsMovable))
    fun get_IsMovable(pIsMovable: CValuesRef<*>?): Int = memScoped { get_IsMovable(pIsMovable?.getPointer(this)) }
    fun get_DeploymentAppEnumerationHubFilter(HubType: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_51(ptr, HubType))
    fun get_DeploymentAppEnumerationHubFilter(HubType: CValuesRef<*>?): Int = memScoped { get_DeploymentAppEnumerationHubFilter(HubType?.getPointer(this)) }
    fun get_ModifiedDate(pModifiedDate: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_52(ptr, pModifiedDate))
    fun get_ModifiedDate(pModifiedDate: CValuesRef<*>?): Int = memScoped { get_ModifiedDate(pModifiedDate?.getPointer(this)) }
    fun get_IsOriginallyRestored(pIsRestored: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_53(ptr, pIsRestored))
    fun get_IsOriginallyRestored(pIsRestored: CValuesRef<*>?): Int = memScoped { get_IsOriginallyRestored(pIsRestored?.getPointer(this)) }
    fun get_ShouldDeferMdilBind(pfDeferMdilBind: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_54(ptr, pfDeferMdilBind))
    fun get_ShouldDeferMdilBind(pfDeferMdilBind: CValuesRef<*>?): Int = memScoped { get_ShouldDeferMdilBind(pfDeferMdilBind?.getPointer(this)) }
    fun get_IsFullyPreInstall(pfIsFullyPreInstall: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_55(ptr, pfIsFullyPreInstall))
    fun get_IsFullyPreInstall(pfIsFullyPreInstall: CValuesRef<*>?): Int = memScoped { get_IsFullyPreInstall(pfIsFullyPreInstall?.getPointer(this)) }
    fun set_IsMdilMaintenanceNeeded(fIsMdilMaintenanceNeeded: Int): Int = checkHresult(abiIPMApplicationInfo_56(ptr, fIsMdilMaintenanceNeeded))
    fun set_Title(AppTitle: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfo_57(ptr, AppTitle))
    fun set_Title(AppTitle: CValuesRef<*>?): Int = memScoped { set_Title(AppTitle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50afb58au, 0x438cu, 0x4088u, 0x9789f8c4899829c7uL)
    }
}

interface IPMApplicationInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_InstanceID(pInstanceID: COpaquePointer?): Int
    fun get_OfferID(pOfferID: COpaquePointer?): Int
    fun get_DefaultTask(pDefaultTask: COpaquePointer?): Int
    fun get_AppTitle(pAppTitle: COpaquePointer?): Int
    fun get_IconPath(pAppIconPath: COpaquePointer?): Int
    fun get_NotificationState(pIsNotified: COpaquePointer?): Int
    fun get_AppInstallType(pAppInstallType: COpaquePointer?): Int
    fun get_State(pState: COpaquePointer?): Int
    fun get_IsRevoked(pIsRevoked: COpaquePointer?): Int
    fun get_UpdateAvailable(pIsUpdateAvailable: COpaquePointer?): Int
    fun get_InstallDate(pInstallDate: COpaquePointer?): Int
    fun get_IsUninstallable(pIsUninstallable: COpaquePointer?): Int
    fun get_IsThemable(pIsThemable: COpaquePointer?): Int
    fun get_IsTrial(pIsTrial: COpaquePointer?): Int
    fun get_InstallPath(pInstallPath: COpaquePointer?): Int
    fun get_DataRoot(pDataRoot: COpaquePointer?): Int
    fun get_Genre(pGenre: COpaquePointer?): Int
    fun get_Publisher(pPublisher: COpaquePointer?): Int
    fun get_Author(pAuthor: COpaquePointer?): Int
    fun get_Description(pDescription: COpaquePointer?): Int
    fun get_Version(pVersion: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int
    fun get_AppPlatMajorVersion(pMajorVer: COpaquePointer?): Int
    fun get_AppPlatMinorVersion(pMinorVer: COpaquePointer?): Int
    fun get_PublisherID(pPublisherID: COpaquePointer?): Int
    fun get_IsMultiCore(pIsMultiCore: COpaquePointer?): Int
    fun get_SID(pSID: COpaquePointer?): Int
    fun get_AppPlatMajorVersionLightUp(pMajorVer: COpaquePointer?): Int
    fun get_AppPlatMinorVersionLightUp(pMinorVer: COpaquePointer?): Int
    fun set_UpdateAvailable(IsUpdateAvailable: Int): Int
    fun set_NotificationState(IsNotified: Int): Int
    fun set_IconPath(AppIconPath: COpaquePointer?): Int
    fun set_UninstallableState(IsUninstallable: Int): Int
    fun get_IsPinableOnKidZone(pIsPinable: COpaquePointer?): Int
    fun get_IsOriginallyPreInstalled(pIsPreinstalled: COpaquePointer?): Int
    fun get_IsInstallOnSD(pIsInstallOnSD: COpaquePointer?): Int
    fun get_IsOptoutOnSD(pIsOptoutOnSD: COpaquePointer?): Int
    fun get_IsOptoutBackupRestore(pIsOptoutBackupRestore: COpaquePointer?): Int
    fun set_EnterpriseDisabled(IsDisabled: Int): Int
    fun set_EnterpriseUninstallable(IsUninstallable: Int): Int
    fun get_EnterpriseDisabled(IsDisabled: COpaquePointer?): Int
    fun get_EnterpriseUninstallable(IsUninstallable: COpaquePointer?): Int
    fun get_IsVisibleOnAppList(pIsVisible: COpaquePointer?): Int
    fun get_IsInboxApp(pIsInboxApp: COpaquePointer?): Int
    fun get_StorageID(pStorageID: COpaquePointer?): Int
    fun get_StartAppBlob(pBlob: COpaquePointer?): Int
    fun get_IsMovable(pIsMovable: COpaquePointer?): Int
    fun get_DeploymentAppEnumerationHubFilter(HubType: COpaquePointer?): Int
    fun get_ModifiedDate(pModifiedDate: COpaquePointer?): Int
    fun get_IsOriginallyRestored(pIsRestored: COpaquePointer?): Int
    fun get_ShouldDeferMdilBind(pfDeferMdilBind: COpaquePointer?): Int
    fun get_IsFullyPreInstall(pfIsFullyPreInstall: COpaquePointer?): Int
    fun set_IsMdilMaintenanceNeeded(fIsMdilMaintenanceNeeded: Int): Int
    fun set_Title(AppTitle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50afb58au, 0x438cu, 0x4088u, 0x9789f8c4899829c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50afb58au, 0x438cu, 0x4088u, 0x9789f8c4899829c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_InstanceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_OfferID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_DefaultTask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_NotificationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppInstallType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsRevoked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_UpdateAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_InstallDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsThemable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsTrial(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_InstallPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_DataRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_Genre(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_Publisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_InvocationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppPlatMajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppPlatMinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_PublisherID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsMultiCore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_SID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppPlatMajorVersionLightUp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_AppPlatMinorVersionLightUp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_UpdateAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_NotificationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).set_IconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_UninstallableState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsPinableOnKidZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsOriginallyPreInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsInstallOnSD(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsOptoutOnSD(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsOptoutBackupRestore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_EnterpriseDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_EnterpriseUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_EnterpriseDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_EnterpriseUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsVisibleOnAppList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsInboxApp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_StorageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_StartAppBlob(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsMovable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_DeploymentAppEnumerationHubFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_ModifiedDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsOriginallyRestored(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_ShouldDeferMdilBind(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).get_IsFullyPreInstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMApplicationInfoImpl).set_IsMdilMaintenanceNeeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoImpl).set_Title(a0) } },
            ))
        }
    }
}

private fun abiIPMApplicationInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMApplicationInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppAppInfo: CPointer<*>?): Int = checkHresult(abiIPMApplicationInfoEnumerator_3(ptr, ppAppInfo))
    fun get_Next(ppAppInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppAppInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec42a96u, 0x4d46u, 0x4dc6u, 0xa3d9a7acaac0f5fauL)
    }
}

interface IPMApplicationInfoEnumeratorImpl {
    fun get_Next(ppAppInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec42a96u, 0x4d46u, 0x4dc6u, 0xa3d9a7acaac0f5fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec42a96u, 0x4d46u, 0x4dc6u, 0xa3d9a7acaac0f5fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMApplicationInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMBackgroundServiceAgentInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundServiceAgentInfo_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMBackgroundServiceAgentInfo_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPMBackgroundServiceAgentInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_TaskID(pTaskID: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_4(ptr, pTaskID))
    fun get_TaskID(pTaskID: CValuesRef<*>?): Int = memScoped { get_TaskID(pTaskID?.getPointer(this)) }
    fun get_BSAID(pBSAID: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_5(ptr, pBSAID))
    fun get_BSAID(pBSAID: CValuesRef<*>?): Int = memScoped { get_BSAID(pBSAID?.getPointer(this)) }
    fun get_BGSpecifier(pBGSpecifier: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_6(ptr, pBGSpecifier))
    fun get_BGSpecifier(pBGSpecifier: CValuesRef<*>?): Int = memScoped { get_BGSpecifier(pBGSpecifier?.getPointer(this)) }
    fun get_BGName(pBGName: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_7(ptr, pBGName))
    fun get_BGName(pBGName: CValuesRef<*>?): Int = memScoped { get_BGName(pBGName?.getPointer(this)) }
    fun get_BGSource(pBGSource: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_8(ptr, pBGSource))
    fun get_BGSource(pBGSource: CValuesRef<*>?): Int = memScoped { get_BGSource(pBGSource?.getPointer(this)) }
    fun get_BGType(pBGType: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_9(ptr, pBGType))
    fun get_BGType(pBGType: CValuesRef<*>?): Int = memScoped { get_BGType(pBGType?.getPointer(this)) }
    fun get_IsPeriodic(pIsPeriodic: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_10(ptr, pIsPeriodic))
    fun get_IsPeriodic(pIsPeriodic: CValuesRef<*>?): Int = memScoped { get_IsPeriodic(pIsPeriodic?.getPointer(this)) }
    fun get_IsScheduled(pIsScheduled: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_11(ptr, pIsScheduled))
    fun get_IsScheduled(pIsScheduled: CValuesRef<*>?): Int = memScoped { get_IsScheduled(pIsScheduled?.getPointer(this)) }
    fun get_IsScheduleAllowed(pIsScheduleAllowed: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_12(ptr, pIsScheduleAllowed))
    fun get_IsScheduleAllowed(pIsScheduleAllowed: CValuesRef<*>?): Int = memScoped { get_IsScheduleAllowed(pIsScheduleAllowed?.getPointer(this)) }
    fun get_Description(pDescription: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_13(ptr, pDescription))
    fun get_Description(pDescription: CValuesRef<*>?): Int = memScoped { get_Description(pDescription?.getPointer(this)) }
    fun get_IsLaunchOnBoot(pLaunchOnBoot: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_14(ptr, pLaunchOnBoot))
    fun get_IsLaunchOnBoot(pLaunchOnBoot: CValuesRef<*>?): Int = memScoped { get_IsLaunchOnBoot(pLaunchOnBoot?.getPointer(this)) }
    fun set_IsScheduled(IsScheduled: Int): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_15(ptr, IsScheduled))
    fun set_IsScheduleAllowed(IsScheduleAllowed: Int): Int = checkHresult(abiIPMBackgroundServiceAgentInfo_16(ptr, IsScheduleAllowed))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a8b46dau, 0x928cu, 0x4879u, 0x998c09dc96f3d490uL)
    }
}

interface IPMBackgroundServiceAgentInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_TaskID(pTaskID: COpaquePointer?): Int
    fun get_BSAID(pBSAID: COpaquePointer?): Int
    fun get_BGSpecifier(pBGSpecifier: COpaquePointer?): Int
    fun get_BGName(pBGName: COpaquePointer?): Int
    fun get_BGSource(pBGSource: COpaquePointer?): Int
    fun get_BGType(pBGType: COpaquePointer?): Int
    fun get_IsPeriodic(pIsPeriodic: COpaquePointer?): Int
    fun get_IsScheduled(pIsScheduled: COpaquePointer?): Int
    fun get_IsScheduleAllowed(pIsScheduleAllowed: COpaquePointer?): Int
    fun get_Description(pDescription: COpaquePointer?): Int
    fun get_IsLaunchOnBoot(pLaunchOnBoot: COpaquePointer?): Int
    fun set_IsScheduled(IsScheduled: Int): Int
    fun set_IsScheduleAllowed(IsScheduleAllowed: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a8b46dau, 0x928cu, 0x4879u, 0x998c09dc96f3d490uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a8b46dau, 0x928cu, 0x4879u, 0x998c09dc96f3d490uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_TaskID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_BSAID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_BGSpecifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_BGName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_BGSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_BGType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_IsPeriodic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_IsScheduled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_IsScheduleAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).get_IsLaunchOnBoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).set_IsScheduled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMBackgroundServiceAgentInfoImpl).set_IsScheduleAllowed(a0) } },
            ))
        }
    }
}

private fun abiIPMBackgroundServiceAgentInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMBackgroundServiceAgentInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppBSAInfo: CPointer<*>?): Int = checkHresult(abiIPMBackgroundServiceAgentInfoEnumerator_3(ptr, ppBSAInfo))
    fun get_Next(ppBSAInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppBSAInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18eb2072u, 0xab56u, 0x43b3u, 0x872cbeafb7a6b391uL)
    }
}

interface IPMBackgroundServiceAgentInfoEnumeratorImpl {
    fun get_Next(ppBSAInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18eb2072u, 0xab56u, 0x43b3u, 0x872cbeafb7a6b391uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18eb2072u, 0xab56u, 0x43b3u, 0x872cbeafb7a6b391uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundServiceAgentInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMBackgroundWorkerInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundWorkerInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundWorkerInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundWorkerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundWorkerInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMBackgroundWorkerInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMBackgroundWorkerInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_TaskID(pTaskID: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_4(ptr, pTaskID))
    fun get_TaskID(pTaskID: CValuesRef<*>?): Int = memScoped { get_TaskID(pTaskID?.getPointer(this)) }
    fun get_BGName(pBGName: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_5(ptr, pBGName))
    fun get_BGName(pBGName: CValuesRef<*>?): Int = memScoped { get_BGName(pBGName?.getPointer(this)) }
    fun get_MaxStartupLatency(pMaxStartupLatency: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_6(ptr, pMaxStartupLatency))
    fun get_MaxStartupLatency(pMaxStartupLatency: CValuesRef<*>?): Int = memScoped { get_MaxStartupLatency(pMaxStartupLatency?.getPointer(this)) }
    fun get_ExpectedRuntime(pExpectedRuntime: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_7(ptr, pExpectedRuntime))
    fun get_ExpectedRuntime(pExpectedRuntime: CValuesRef<*>?): Int = memScoped { get_ExpectedRuntime(pExpectedRuntime?.getPointer(this)) }
    fun get_IsBootWorker(pIsBootWorker: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfo_8(ptr, pIsBootWorker))
    fun get_IsBootWorker(pIsBootWorker: CValuesRef<*>?): Int = memScoped { get_IsBootWorker(pIsBootWorker?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dd4531bu, 0xd3bfu, 0x4b6bu, 0x94f369c098b1497duL)
    }
}

interface IPMBackgroundWorkerInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_TaskID(pTaskID: COpaquePointer?): Int
    fun get_BGName(pBGName: COpaquePointer?): Int
    fun get_MaxStartupLatency(pMaxStartupLatency: COpaquePointer?): Int
    fun get_ExpectedRuntime(pExpectedRuntime: COpaquePointer?): Int
    fun get_IsBootWorker(pIsBootWorker: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dd4531bu, 0xd3bfu, 0x4b6bu, 0x94f369c098b1497duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7dd4531bu, 0xd3bfu, 0x4b6bu, 0x94f369c098b1497duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_TaskID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_BGName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_MaxStartupLatency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_ExpectedRuntime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoImpl).get_IsBootWorker(a0) } },
            ))
        }
    }
}

private fun abiIPMBackgroundWorkerInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMBackgroundWorkerInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppBWInfo: CPointer<*>?): Int = checkHresult(abiIPMBackgroundWorkerInfoEnumerator_3(ptr, ppBWInfo))
    fun get_Next(ppBWInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppBWInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87f479f8u, 0x90d8u, 0x4ec7u, 0x92b972787e2f636buL)
    }
}

interface IPMBackgroundWorkerInfoEnumeratorImpl {
    fun get_Next(ppBWInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87f479f8u, 0x90d8u, 0x4ec7u, 0x92b972787e2f636buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x87f479f8u, 0x90d8u, 0x4ec7u, 0x92b972787e2f636buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMBackgroundWorkerInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMDeploymentManager_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_4(self: COpaquePointer?, a0: CValue<GUID>, a1: UShort): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

private fun abiIPMDeploymentManager_5(self: COpaquePointer?, a0: CValue<GUID>, a1: Int): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1) }

private fun abiIPMDeploymentManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_10(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: UInt): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), a3.toInt()) }

private fun abiIPMDeploymentManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10))

private fun abiIPMDeploymentManager_15(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIPMDeploymentManager_16(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10)) }

private fun abiIPMDeploymentManager_17(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_18(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIPMDeploymentManager_19(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_20(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIPMDeploymentManager_21(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_22(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIPMDeploymentManager_23(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_24(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPMDeploymentManager_26(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_27(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIPMDeploymentManager_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_29(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMDeploymentManager_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPMDeploymentManager_32(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPMDeploymentManager_33(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

private fun abiIPMDeploymentManager_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPMDeploymentManager_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMDeploymentManager_36(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2.toInt(), address(a3), a4.toInt()) }

private fun abiIPMDeploymentManager_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPMDeploymentManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportDownloadBegin(productID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_3(ptr, productID))
    fun ReportDownloadProgress(productID: CValue<GUID>, usProgress: UShort): Int = checkHresult(abiIPMDeploymentManager_4(ptr, productID, usProgress))
    fun ReportDownloadComplete(productID: CValue<GUID>, hrResult: Int): Int = checkHresult(abiIPMDeploymentManager_5(ptr, productID, hrResult))
    fun BeginInstall(pInstallInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_6(ptr, pInstallInfo))
    fun BeginInstall(pInstallInfo: CValuesRef<*>?): Int = memScoped { BeginInstall(pInstallInfo?.getPointer(this)) }
    fun BeginUpdate(pUpdateInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_7(ptr, pUpdateInfo))
    fun BeginUpdate(pUpdateInfo: CValuesRef<*>?): Int = memScoped { BeginUpdate(pUpdateInfo?.getPointer(this)) }
    fun BeginDeployPackage(pInstallInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_8(ptr, pInstallInfo))
    fun BeginDeployPackage(pInstallInfo: CValuesRef<*>?): Int = memScoped { BeginDeployPackage(pInstallInfo?.getPointer(this)) }
    fun BeginUpdateDeployedPackageLegacy(pUpdateInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_9(ptr, pUpdateInfo))
    fun BeginUpdateDeployedPackageLegacy(pUpdateInfo: CValuesRef<*>?): Int = memScoped { BeginUpdateDeployedPackageLegacy(pUpdateInfo?.getPointer(this)) }
    fun BeginUninstall(productID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_10(ptr, productID))
    fun BeginEnterpriseAppInstall(pInstallInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_11(ptr, pInstallInfo))
    fun BeginEnterpriseAppInstall(pInstallInfo: CValuesRef<*>?): Int = memScoped { BeginEnterpriseAppInstall(pInstallInfo?.getPointer(this)) }
    fun BeginEnterpriseAppUpdate(pUpdateInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_12(ptr, pUpdateInfo))
    fun BeginEnterpriseAppUpdate(pUpdateInfo: CValuesRef<*>?): Int = memScoped { BeginEnterpriseAppUpdate(pUpdateInfo?.getPointer(this)) }
    fun BeginUpdateLicense(productID: CValue<GUID>, offerID: CValue<GUID>, pbLicense: CPointer<*>?, cbLicense: UInt): Int = checkHresult(abiIPMDeploymentManager_13(ptr, productID, offerID, pbLicense, cbLicense))
    fun BeginUpdateLicense(productID: CValue<GUID>, offerID: CValue<GUID>, pbLicense: CValuesRef<*>?, cbLicense: UInt): Int = memScoped { BeginUpdateLicense(productID, offerID, pbLicense?.getPointer(this), cbLicense) }
    fun GetLicenseChallenge(PackagePath: CPointer<*>?, ppbChallenge: CPointer<*>?, pcbChallenge: CPointer<*>?, ppbKID: CPointer<*>?, pcbKID: CPointer<*>?, ppbDeviceID: CPointer<*>?, pcbDeviceID: CPointer<*>?, ppbSaltValue: CPointer<*>?, pcbSaltValue: CPointer<*>?, ppbKGVValue: CPointer<*>?, pcbKGVValue: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_14(ptr, PackagePath, ppbChallenge, pcbChallenge, ppbKID, pcbKID, ppbDeviceID, pcbDeviceID, ppbSaltValue, pcbSaltValue, ppbKGVValue, pcbKGVValue))
    fun GetLicenseChallenge(PackagePath: CValuesRef<*>?, ppbChallenge: CValuesRef<*>?, pcbChallenge: CValuesRef<*>?, ppbKID: CValuesRef<*>?, pcbKID: CValuesRef<*>?, ppbDeviceID: CValuesRef<*>?, pcbDeviceID: CValuesRef<*>?, ppbSaltValue: CValuesRef<*>?, pcbSaltValue: CValuesRef<*>?, ppbKGVValue: CValuesRef<*>?, pcbKGVValue: CValuesRef<*>?): Int = memScoped { GetLicenseChallenge(PackagePath?.getPointer(this), ppbChallenge?.getPointer(this), pcbChallenge?.getPointer(this), ppbKID?.getPointer(this), pcbKID?.getPointer(this), ppbDeviceID?.getPointer(this), pcbDeviceID?.getPointer(this), ppbSaltValue?.getPointer(this), pcbSaltValue?.getPointer(this), ppbKGVValue?.getPointer(this), pcbKGVValue?.getPointer(this)) }
    fun GetLicenseChallengeByProductID(ProductID: CValue<GUID>, ppbChallenge: CPointer<*>?, pcbLicense: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_15(ptr, ProductID, ppbChallenge, pcbLicense))
    fun GetLicenseChallengeByProductID(ProductID: CValue<GUID>, ppbChallenge: CValuesRef<*>?, pcbLicense: CValuesRef<*>?): Int = memScoped { GetLicenseChallengeByProductID(ProductID, ppbChallenge?.getPointer(this), pcbLicense?.getPointer(this)) }
    fun GetLicenseChallengeByProductID2(ProductID: CValue<GUID>, ppbChallenge: CPointer<*>?, pcbLicense: CPointer<*>?, ppbKID: CPointer<*>?, pcbKID: CPointer<*>?, ppbDeviceID: CPointer<*>?, pcbDeviceID: CPointer<*>?, ppbSaltValue: CPointer<*>?, pcbSaltValue: CPointer<*>?, ppbKGVValue: CPointer<*>?, pcbKGVValue: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_16(ptr, ProductID, ppbChallenge, pcbLicense, ppbKID, pcbKID, ppbDeviceID, pcbDeviceID, ppbSaltValue, pcbSaltValue, ppbKGVValue, pcbKGVValue))
    fun GetLicenseChallengeByProductID2(ProductID: CValue<GUID>, ppbChallenge: CValuesRef<*>?, pcbLicense: CValuesRef<*>?, ppbKID: CValuesRef<*>?, pcbKID: CValuesRef<*>?, ppbDeviceID: CValuesRef<*>?, pcbDeviceID: CValuesRef<*>?, ppbSaltValue: CValuesRef<*>?, pcbSaltValue: CValuesRef<*>?, ppbKGVValue: CValuesRef<*>?, pcbKGVValue: CValuesRef<*>?): Int = memScoped { GetLicenseChallengeByProductID2(ProductID, ppbChallenge?.getPointer(this), pcbLicense?.getPointer(this), ppbKID?.getPointer(this), pcbKID?.getPointer(this), ppbDeviceID?.getPointer(this), pcbDeviceID?.getPointer(this), ppbSaltValue?.getPointer(this), pcbSaltValue?.getPointer(this), ppbKGVValue?.getPointer(this), pcbKGVValue?.getPointer(this)) }
    fun RevokeLicense(productID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_17(ptr, productID))
    fun RebindMdilBinaries(ProductID: CValue<GUID>, FileNames: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_18(ptr, ProductID, FileNames))
    fun RebindMdilBinaries(ProductID: CValue<GUID>, FileNames: CValuesRef<*>?): Int = memScoped { RebindMdilBinaries(ProductID, FileNames?.getPointer(this)) }
    fun RebindAllMdilBinaries(ProductID: CValue<GUID>, InstanceID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_19(ptr, ProductID, InstanceID))
    fun RegenerateXbf(ProductID: CValue<GUID>, AssemblyPaths: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_20(ptr, ProductID, AssemblyPaths))
    fun RegenerateXbf(ProductID: CValue<GUID>, AssemblyPaths: CValuesRef<*>?): Int = memScoped { RegenerateXbf(ProductID, AssemblyPaths?.getPointer(this)) }
    fun GenerateXbfForCurrentLocale(ProductID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_21(ptr, ProductID))
    fun BeginProvision(ProductID: CValue<GUID>, XMLpath: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_22(ptr, ProductID, XMLpath))
    fun BeginProvision(ProductID: CValue<GUID>, XMLpath: CValuesRef<*>?): Int = memScoped { BeginProvision(ProductID, XMLpath?.getPointer(this)) }
    fun BeginDeprovision(ProductID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_23(ptr, ProductID))
    fun ReindexSQLCEDatabases(ProductID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_24(ptr, ProductID))
    fun SetApplicationsNeedMaintenance(RequiredMaintenanceOperations: UInt, pcApplications: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_25(ptr, RequiredMaintenanceOperations, pcApplications))
    fun SetApplicationsNeedMaintenance(RequiredMaintenanceOperations: UInt, pcApplications: CValuesRef<*>?): Int = memScoped { SetApplicationsNeedMaintenance(RequiredMaintenanceOperations, pcApplications?.getPointer(this)) }
    fun UpdateChamberProfile(ProductID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_26(ptr, ProductID))
    fun EnterprisePolicyIsApplicationAllowed(productId: CValue<GUID>, publisherName: CPointer<*>?, pIsAllowed: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_27(ptr, productId, publisherName, pIsAllowed))
    fun EnterprisePolicyIsApplicationAllowed(productId: CValue<GUID>, publisherName: CValuesRef<*>?, pIsAllowed: CValuesRef<*>?): Int = memScoped { EnterprisePolicyIsApplicationAllowed(productId, publisherName?.getPointer(this), pIsAllowed?.getPointer(this)) }
    fun BeginUpdateDeployedPackage(pUpdateInfo: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_28(ptr, pUpdateInfo))
    fun BeginUpdateDeployedPackage(pUpdateInfo: CValuesRef<*>?): Int = memScoped { BeginUpdateDeployedPackage(pUpdateInfo?.getPointer(this)) }
    fun ReportRestoreCancelled(productID: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_29(ptr, productID))
    fun ResolveResourceString(resourceString: CPointer<*>?, pResolvedResourceString: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_30(ptr, resourceString, pResolvedResourceString))
    fun ResolveResourceString(resourceString: CValuesRef<*>?, pResolvedResourceString: CValuesRef<*>?): Int = memScoped { ResolveResourceString(resourceString?.getPointer(this), pResolvedResourceString?.getPointer(this)) }
    fun UpdateCapabilitiesForModernApps(): Int = checkHresult(abiIPMDeploymentManager_31(ptr))
    fun ReportDownloadStatusUpdate(productId: CValue<GUID>): Int = checkHresult(abiIPMDeploymentManager_32(ptr, productId))
    fun BeginUninstallWithOptions(productID: CValue<GUID>, removalOptions: UInt): Int = checkHresult(abiIPMDeploymentManager_33(ptr, productID, removalOptions))
    fun BindDeferredMdilBinaries(): Int = checkHresult(abiIPMDeploymentManager_34(ptr))
    fun GenerateXamlLightupXbfForCurrentLocale(PackageFamilyName: CPointer<*>?): Int = checkHresult(abiIPMDeploymentManager_35(ptr, PackageFamilyName))
    fun GenerateXamlLightupXbfForCurrentLocale(PackageFamilyName: CValuesRef<*>?): Int = memScoped { GenerateXamlLightupXbfForCurrentLocale(PackageFamilyName?.getPointer(this)) }
    fun AddLicenseForAppx(productID: CValue<GUID>, pbLicense: CPointer<*>?, cbLicense: UInt, pbPlayReadyHeader: CPointer<*>?, cbPlayReadyHeader: UInt): Int = checkHresult(abiIPMDeploymentManager_36(ptr, productID, pbLicense, cbLicense, pbPlayReadyHeader, cbPlayReadyHeader))
    fun AddLicenseForAppx(productID: CValue<GUID>, pbLicense: CValuesRef<*>?, cbLicense: UInt, pbPlayReadyHeader: CValuesRef<*>?, cbPlayReadyHeader: UInt): Int = memScoped { AddLicenseForAppx(productID, pbLicense?.getPointer(this), cbLicense, pbPlayReadyHeader?.getPointer(this), cbPlayReadyHeader) }
    fun FixJunctionsForAppsOnSDCard(): Int = checkHresult(abiIPMDeploymentManager_37(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35f785fau, 0x1979u, 0x4a8bu, 0xbc8ffd70eb0d1544uL)
    }
}

interface IPMDeploymentManagerImpl {
    fun BeginInstall(pInstallInfo: COpaquePointer?): Int
    fun BeginUpdate(pUpdateInfo: COpaquePointer?): Int
    fun BeginDeployPackage(pInstallInfo: COpaquePointer?): Int
    fun BeginUpdateDeployedPackageLegacy(pUpdateInfo: COpaquePointer?): Int
    fun BeginEnterpriseAppInstall(pInstallInfo: COpaquePointer?): Int
    fun BeginEnterpriseAppUpdate(pUpdateInfo: COpaquePointer?): Int
    fun GetLicenseChallenge(PackagePath: COpaquePointer?, ppbChallenge: COpaquePointer?, pcbChallenge: COpaquePointer?, ppbKID: COpaquePointer?, pcbKID: COpaquePointer?, ppbDeviceID: COpaquePointer?, pcbDeviceID: COpaquePointer?, ppbSaltValue: COpaquePointer?, pcbSaltValue: COpaquePointer?, ppbKGVValue: COpaquePointer?, pcbKGVValue: COpaquePointer?): Int
    fun SetApplicationsNeedMaintenance(RequiredMaintenanceOperations: UInt, pcApplications: COpaquePointer?): Int
    fun BeginUpdateDeployedPackage(pUpdateInfo: COpaquePointer?): Int
    fun ResolveResourceString(resourceString: COpaquePointer?, pResolvedResourceString: COpaquePointer?): Int
    fun UpdateCapabilitiesForModernApps(): Int
    fun BindDeferredMdilBinaries(): Int
    fun GenerateXamlLightupXbfForCurrentLocale(PackageFamilyName: COpaquePointer?): Int
    fun FixJunctionsForAppsOnSDCard(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35f785fau, 0x1979u, 0x4a8bu, 0xbc8ffd70eb0d1544uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35f785fau, 0x1979u, 0x4a8bu, 0xbc8ffd70eb0d1544uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginInstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginDeployPackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginUpdateDeployedPackageLegacy(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginEnterpriseAppInstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginEnterpriseAppUpdate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).GetLicenseChallenge(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).SetApplicationsNeedMaintenance(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BeginUpdateDeployedPackage(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).ResolveResourceString(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).UpdateCapabilitiesForModernApps() } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).BindDeferredMdilBinaries() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).GenerateXamlLightupXbfForCurrentLocale(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPMDeploymentManagerImpl).FixJunctionsForAppsOnSDCard() } },
            ))
        }
    }
}

private fun abiIPMEnumerationManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<PM_ENUM_FILTER>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<PM_ENUM_FILTER>())) }

private fun abiIPMEnumerationManager_9(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIPMEnumerationManager_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIPMEnumerationManager_11(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIPMEnumerationManager_12(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

private fun abiIPMEnumerationManager_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPMEnumerationManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMEnumerationManager_15(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2, address(a3)) }

private fun abiIPMEnumerationManager_16(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIPMEnumerationManager_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPMEnumerationManager_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPMEnumerationManager_19(self: COpaquePointer?, a0: CValue<PM_ENUM_FILTER>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PM_ENUM_FILTER>()), address(a1), address(a2)) }

private fun abiIPMEnumerationManager_20(self: COpaquePointer?, a0: CValue<PM_ENUM_FILTER>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PM_ENUM_FILTER>()), address(a1), address(a2)) }

open class IPMEnumerationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AllApplications(ppAppEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_3(ptr, ppAppEnum, Filter))
    fun get_AllApplications(ppAppEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllApplications(ppAppEnum?.getPointer(this), Filter) }
    fun get_AllTiles(ppTileEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_4(ptr, ppTileEnum, Filter))
    fun get_AllTiles(ppTileEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllTiles(ppTileEnum?.getPointer(this), Filter) }
    fun get_AllTasks(ppTaskEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_5(ptr, ppTaskEnum, Filter))
    fun get_AllTasks(ppTaskEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllTasks(ppTaskEnum?.getPointer(this), Filter) }
    fun get_AllExtensions(ppExtensionEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_6(ptr, ppExtensionEnum, Filter))
    fun get_AllExtensions(ppExtensionEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllExtensions(ppExtensionEnum?.getPointer(this), Filter) }
    fun get_AllBackgroundServiceAgents(ppBSAEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_7(ptr, ppBSAEnum, Filter))
    fun get_AllBackgroundServiceAgents(ppBSAEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllBackgroundServiceAgents(ppBSAEnum?.getPointer(this), Filter) }
    fun get_AllBackgroundWorkers(ppBSWEnum: CPointer<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = checkHresult(abiIPMEnumerationManager_8(ptr, ppBSWEnum, Filter))
    fun get_AllBackgroundWorkers(ppBSWEnum: CValuesRef<*>?, Filter: CValue<PM_ENUM_FILTER>): Int = memScoped { get_AllBackgroundWorkers(ppBSWEnum?.getPointer(this), Filter) }
    fun get_ApplicationInfo(ProductID: CValue<GUID>, ppAppInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_9(ptr, ProductID, ppAppInfo))
    fun get_ApplicationInfo(ProductID: CValue<GUID>, ppAppInfo: CValuesRef<*>?): Int = memScoped { get_ApplicationInfo(ProductID, ppAppInfo?.getPointer(this)) }
    fun get_TileInfo(ProductID: CValue<GUID>, TileID: CPointer<*>?, ppTileInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_10(ptr, ProductID, TileID, ppTileInfo))
    fun get_TileInfo(ProductID: CValue<GUID>, TileID: CValuesRef<*>?, ppTileInfo: CValuesRef<*>?): Int = memScoped { get_TileInfo(ProductID, TileID?.getPointer(this), ppTileInfo?.getPointer(this)) }
    fun get_TaskInfo(ProductID: CValue<GUID>, TaskID: CPointer<*>?, ppTaskInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_11(ptr, ProductID, TaskID, ppTaskInfo))
    fun get_TaskInfo(ProductID: CValue<GUID>, TaskID: CValuesRef<*>?, ppTaskInfo: CValuesRef<*>?): Int = memScoped { get_TaskInfo(ProductID, TaskID?.getPointer(this), ppTaskInfo?.getPointer(this)) }
    fun get_TaskInfoEx(ProductID: CValue<GUID>, TaskID: CPointer<*>?, ppTaskInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_12(ptr, ProductID, TaskID, ppTaskInfo))
    fun get_TaskInfoEx(ProductID: CValue<GUID>, TaskID: CValuesRef<*>?, ppTaskInfo: CValuesRef<*>?): Int = memScoped { get_TaskInfoEx(ProductID, TaskID?.getPointer(this), ppTaskInfo?.getPointer(this)) }
    fun get_BackgroundServiceAgentInfo(BSAID: UInt, ppTaskInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_13(ptr, BSAID, ppTaskInfo))
    fun get_BackgroundServiceAgentInfo(BSAID: UInt, ppTaskInfo: CValuesRef<*>?): Int = memScoped { get_BackgroundServiceAgentInfo(BSAID, ppTaskInfo?.getPointer(this)) }
    fun get_AllLiveTileJobs(ppLiveTileJobEnum: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_14(ptr, ppLiveTileJobEnum))
    fun get_AllLiveTileJobs(ppLiveTileJobEnum: CValuesRef<*>?): Int = memScoped { get_AllLiveTileJobs(ppLiveTileJobEnum?.getPointer(this)) }
    fun get_LiveTileJob(ProductID: CValue<GUID>, TileID: CPointer<*>?, RecurrenceType: Int, ppLiveTileJobInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_15(ptr, ProductID, TileID, RecurrenceType, ppLiveTileJobInfo))
    fun get_LiveTileJob(ProductID: CValue<GUID>, TileID: CValuesRef<*>?, RecurrenceType: Int, ppLiveTileJobInfo: CValuesRef<*>?): Int = memScoped { get_LiveTileJob(ProductID, TileID?.getPointer(this), RecurrenceType, ppLiveTileJobInfo?.getPointer(this)) }
    fun get_ApplicationInfoExternal(ProductID: CValue<GUID>, ppAppInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_16(ptr, ProductID, ppAppInfo))
    fun get_ApplicationInfoExternal(ProductID: CValue<GUID>, ppAppInfo: CValuesRef<*>?): Int = memScoped { get_ApplicationInfoExternal(ProductID, ppAppInfo?.getPointer(this)) }
    fun get_FileHandlerGenericLogo(FileType: CPointer<*>?, LogoSize: Int, pLogo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_17(ptr, FileType, LogoSize, pLogo))
    fun get_FileHandlerGenericLogo(FileType: CValuesRef<*>?, LogoSize: Int, pLogo: CValuesRef<*>?): Int = memScoped { get_FileHandlerGenericLogo(FileType?.getPointer(this), LogoSize, pLogo?.getPointer(this)) }
    fun get_ApplicationInfoFromAccessClaims(SysAppID0: CPointer<*>?, SysAppID1: CPointer<*>?, ppAppInfo: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_18(ptr, SysAppID0, SysAppID1, ppAppInfo))
    fun get_ApplicationInfoFromAccessClaims(SysAppID0: CValuesRef<*>?, SysAppID1: CValuesRef<*>?, ppAppInfo: CValuesRef<*>?): Int = memScoped { get_ApplicationInfoFromAccessClaims(SysAppID0?.getPointer(this), SysAppID1?.getPointer(this), ppAppInfo?.getPointer(this)) }
    fun get_StartTileEnumeratorBlob(Filter: CValue<PM_ENUM_FILTER>, pcTiles: CPointer<*>?, ppTileBlobs: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_19(ptr, Filter, pcTiles, ppTileBlobs))
    fun get_StartTileEnumeratorBlob(Filter: CValue<PM_ENUM_FILTER>, pcTiles: CValuesRef<*>?, ppTileBlobs: CValuesRef<*>?): Int = memScoped { get_StartTileEnumeratorBlob(Filter, pcTiles?.getPointer(this), ppTileBlobs?.getPointer(this)) }
    fun get_StartAppEnumeratorBlob(Filter: CValue<PM_ENUM_FILTER>, pcApps: CPointer<*>?, ppAppBlobs: CPointer<*>?): Int = checkHresult(abiIPMEnumerationManager_20(ptr, Filter, pcApps, ppAppBlobs))
    fun get_StartAppEnumeratorBlob(Filter: CValue<PM_ENUM_FILTER>, pcApps: CValuesRef<*>?, ppAppBlobs: CValuesRef<*>?): Int = memScoped { get_StartAppEnumeratorBlob(Filter, pcApps?.getPointer(this), ppAppBlobs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x698d57c2u, 0x292du, 0x4cf3u, 0xb73cd95a6922ed9auL)
    }
}

interface IPMEnumerationManagerImpl {
    fun get_BackgroundServiceAgentInfo(BSAID: UInt, ppTaskInfo: COpaquePointer?): Int
    fun get_AllLiveTileJobs(ppLiveTileJobEnum: COpaquePointer?): Int
    fun get_FileHandlerGenericLogo(FileType: COpaquePointer?, LogoSize: Int, pLogo: COpaquePointer?): Int
    fun get_ApplicationInfoFromAccessClaims(SysAppID0: COpaquePointer?, SysAppID1: COpaquePointer?, ppAppInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x698d57c2u, 0x292du, 0x4cf3u, 0xb73cd95a6922ed9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x698d57c2u, 0x292du, 0x4cf3u, 0xb73cd95a6922ed9auL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPMEnumerationManagerImpl).get_BackgroundServiceAgentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMEnumerationManagerImpl).get_AllLiveTileJobs(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPMEnumerationManagerImpl).get_FileHandlerGenericLogo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPMEnumerationManagerImpl).get_ApplicationInfoFromAccessClaims(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIPMExtensionCachedFileUpdaterInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMExtensionCachedFileUpdaterInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SupportsUpdates(pSupportsUpdates: CPointer<*>?): Int = checkHresult(abiIPMExtensionCachedFileUpdaterInfo_3(ptr, pSupportsUpdates))
    fun get_SupportsUpdates(pSupportsUpdates: CValuesRef<*>?): Int = memScoped { get_SupportsUpdates(pSupportsUpdates?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2d77509u, 0x4e58u, 0x4ba9u, 0xaf7eb642e370e1b0uL)
    }
}

interface IPMExtensionCachedFileUpdaterInfoImpl {
    fun get_SupportsUpdates(pSupportsUpdates: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2d77509u, 0x4e58u, 0x4ba9u, 0xaf7eb642e370e1b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2d77509u, 0x4e58u, 0x4ba9u, 0xaf7eb642e370e1b0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionCachedFileUpdaterInfoImpl).get_SupportsUpdates(a0) } },
            ))
        }
    }
}

private fun abiIPMExtensionContractInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPMExtensionContractInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_InvocationInfo(pAUMID: CPointer<*>?, pArgs: CPointer<*>?): Int = checkHresult(abiIPMExtensionContractInfo_3(ptr, pAUMID, pArgs))
    fun get_InvocationInfo(pAUMID: CValuesRef<*>?, pArgs: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pAUMID?.getPointer(this), pArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5666373u, 0x7ba1u, 0x467cu, 0xb819b175db1c295buL)
    }
}

interface IPMExtensionContractInfoImpl {
    fun get_InvocationInfo(pAUMID: COpaquePointer?, pArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5666373u, 0x7ba1u, 0x467cu, 0xb819b175db1c295buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5666373u, 0x7ba1u, 0x467cu, 0xb819b175db1c295buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionContractInfoImpl).get_InvocationInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIPMExtensionFileExtensionInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionFileExtensionInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionFileExtensionInfo_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPMExtensionFileExtensionInfo_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionFileExtensionInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionFileExtensionInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionFileExtensionInfo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPMExtensionFileExtensionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_3(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun get_DisplayName(pDisplayName: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_4(ptr, pDisplayName))
    fun get_DisplayName(pDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(pDisplayName?.getPointer(this)) }
    fun get_Logo(LogoSize: Int, pLogo: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_5(ptr, LogoSize, pLogo))
    fun get_Logo(LogoSize: Int, pLogo: CValuesRef<*>?): Int = memScoped { get_Logo(LogoSize, pLogo?.getPointer(this)) }
    fun get_ContentType(FileType: CPointer<*>?, pContentType: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_6(ptr, FileType, pContentType))
    fun get_ContentType(FileType: CValuesRef<*>?, pContentType: CValuesRef<*>?): Int = memScoped { get_ContentType(FileType?.getPointer(this), pContentType?.getPointer(this)) }
    fun get_FileType(ContentType: CPointer<*>?, pFileType: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_7(ptr, ContentType, pFileType))
    fun get_FileType(ContentType: CValuesRef<*>?, pFileType: CValuesRef<*>?): Int = memScoped { get_FileType(ContentType?.getPointer(this), pFileType?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_8(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }
    fun get_AllFileTypes(pcbTypes: CPointer<*>?, ppTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileExtensionInfo_9(ptr, pcbTypes, ppTypes))
    fun get_AllFileTypes(pcbTypes: CValuesRef<*>?, ppTypes: CValuesRef<*>?): Int = memScoped { get_AllFileTypes(pcbTypes?.getPointer(this), ppTypes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b87cb6cu, 0xb88u, 0x4989u, 0xa4ec033714f710d4uL)
    }
}

interface IPMExtensionFileExtensionInfoImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun get_DisplayName(pDisplayName: COpaquePointer?): Int
    fun get_Logo(LogoSize: Int, pLogo: COpaquePointer?): Int
    fun get_ContentType(FileType: COpaquePointer?, pContentType: COpaquePointer?): Int
    fun get_FileType(ContentType: COpaquePointer?, pFileType: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int
    fun get_AllFileTypes(pcbTypes: COpaquePointer?, ppTypes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b87cb6cu, 0xb88u, 0x4989u, 0xa4ec033714f710d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b87cb6cu, 0xb88u, 0x4989u, 0xa4ec033714f710d4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_Logo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_ContentType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_FileType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_InvocationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileExtensionInfoImpl).get_AllFileTypes(a0, a1) } },
            ))
        }
    }
}

private fun abiIPMExtensionFileOpenPickerInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionFileOpenPickerInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMExtensionFileOpenPickerInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AllFileTypes(pcTypes: CPointer<*>?, ppTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileOpenPickerInfo_3(ptr, pcTypes, ppTypes))
    fun get_AllFileTypes(pcTypes: CValuesRef<*>?, ppTypes: CValuesRef<*>?): Int = memScoped { get_AllFileTypes(pcTypes?.getPointer(this), ppTypes?.getPointer(this)) }
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileOpenPickerInfo_4(ptr, pSupportsAllTypes))
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CValuesRef<*>?): Int = memScoped { get_SupportsAllFileTypes(pSupportsAllTypes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dc91d25u, 0x9606u, 0x420cu, 0x9a78e034a3418345uL)
    }
}

interface IPMExtensionFileOpenPickerInfoImpl {
    fun get_AllFileTypes(pcTypes: COpaquePointer?, ppTypes: COpaquePointer?): Int
    fun get_SupportsAllFileTypes(pSupportsAllTypes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dc91d25u, 0x9606u, 0x420cu, 0x9a78e034a3418345uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6dc91d25u, 0x9606u, 0x420cu, 0x9a78e034a3418345uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileOpenPickerInfoImpl).get_AllFileTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileOpenPickerInfoImpl).get_SupportsAllFileTypes(a0) } },
            ))
        }
    }
}

private fun abiIPMExtensionFileSavePickerInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionFileSavePickerInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMExtensionFileSavePickerInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AllFileTypes(pcTypes: CPointer<*>?, ppTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileSavePickerInfo_3(ptr, pcTypes, ppTypes))
    fun get_AllFileTypes(pcTypes: CValuesRef<*>?, ppTypes: CValuesRef<*>?): Int = memScoped { get_AllFileTypes(pcTypes?.getPointer(this), ppTypes?.getPointer(this)) }
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionFileSavePickerInfo_4(ptr, pSupportsAllTypes))
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CValuesRef<*>?): Int = memScoped { get_SupportsAllFileTypes(pSupportsAllTypes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38005cbau, 0xf81au, 0x493eu, 0xa0f8922c8680da43uL)
    }
}

interface IPMExtensionFileSavePickerInfoImpl {
    fun get_AllFileTypes(pcTypes: COpaquePointer?, ppTypes: COpaquePointer?): Int
    fun get_SupportsAllFileTypes(pSupportsAllTypes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38005cbau, 0xf81au, 0x493eu, 0xa0f8922c8680da43uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38005cbau, 0xf81au, 0x493eu, 0xa0f8922c8680da43uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileSavePickerInfoImpl).get_AllFileTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionFileSavePickerInfoImpl).get_SupportsAllFileTypes(a0) } },
            ))
        }
    }
}

private fun abiIPMExtensionInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPMExtensionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_SupplierPID(pSupplierPID: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_3(ptr, pSupplierPID))
    fun get_SupplierPID(pSupplierPID: CValuesRef<*>?): Int = memScoped { get_SupplierPID(pSupplierPID?.getPointer(this)) }
    fun get_SupplierTaskID(pSupplierTID: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_4(ptr, pSupplierTID))
    fun get_SupplierTaskID(pSupplierTID: CValuesRef<*>?): Int = memScoped { get_SupplierTaskID(pSupplierTID?.getPointer(this)) }
    fun get_Title(pTitle: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_5(ptr, pTitle))
    fun get_Title(pTitle: CValuesRef<*>?): Int = memScoped { get_Title(pTitle?.getPointer(this)) }
    fun get_IconPath(pIconPath: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_6(ptr, pIconPath))
    fun get_IconPath(pIconPath: CValuesRef<*>?): Int = memScoped { get_IconPath(pIconPath?.getPointer(this)) }
    fun get_ExtraFile(pFilePath: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_7(ptr, pFilePath))
    fun get_ExtraFile(pFilePath: CValuesRef<*>?): Int = memScoped { get_ExtraFile(pFilePath?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfo_8(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49acde79u, 0x9788u, 0x4d0au, 0x8aa01746afdb9e9duL)
    }
}

interface IPMExtensionInfoImpl {
    fun get_SupplierPID(pSupplierPID: COpaquePointer?): Int
    fun get_SupplierTaskID(pSupplierTID: COpaquePointer?): Int
    fun get_Title(pTitle: COpaquePointer?): Int
    fun get_IconPath(pIconPath: COpaquePointer?): Int
    fun get_ExtraFile(pFilePath: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49acde79u, 0x9788u, 0x4d0au, 0x8aa01746afdb9e9duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49acde79u, 0x9788u, 0x4d0au, 0x8aa01746afdb9e9duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_SupplierPID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_SupplierTaskID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_IconPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_ExtraFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoImpl).get_InvocationInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIPMExtensionInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMExtensionInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppExtensionInfo: CPointer<*>?): Int = checkHresult(abiIPMExtensionInfoEnumerator_3(ptr, ppExtensionInfo))
    fun get_Next(ppExtensionInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppExtensionInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x403b9e82u, 0x1171u, 0x4573u, 0x8e6f6f33f39b83dduL)
    }
}

interface IPMExtensionInfoEnumeratorImpl {
    fun get_Next(ppExtensionInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x403b9e82u, 0x1171u, 0x4573u, 0x8e6f6f33f39b83dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x403b9e82u, 0x1171u, 0x4573u, 0x8e6f6f33f39b83dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMExtensionProtocolInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMExtensionProtocolInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPMExtensionProtocolInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Protocol(pProtocol: CPointer<*>?): Int = checkHresult(abiIPMExtensionProtocolInfo_3(ptr, pProtocol))
    fun get_Protocol(pProtocol: CValuesRef<*>?): Int = memScoped { get_Protocol(pProtocol?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMExtensionProtocolInfo_4(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e3fa036u, 0x51ebu, 0x4453u, 0xbaffb8d8e4b46c8euL)
    }
}

interface IPMExtensionProtocolInfoImpl {
    fun get_Protocol(pProtocol: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e3fa036u, 0x51ebu, 0x4453u, 0xbaffb8d8e4b46c8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e3fa036u, 0x51ebu, 0x4453u, 0xbaffb8d8e4b46c8euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionProtocolInfoImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionProtocolInfoImpl).get_InvocationInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIPMExtensionShareTargetInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionShareTargetInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMExtensionShareTargetInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMExtensionShareTargetInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AllFileTypes(pcTypes: CPointer<*>?, ppTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionShareTargetInfo_3(ptr, pcTypes, ppTypes))
    fun get_AllFileTypes(pcTypes: CValuesRef<*>?, ppTypes: CValuesRef<*>?): Int = memScoped { get_AllFileTypes(pcTypes?.getPointer(this), ppTypes?.getPointer(this)) }
    fun get_AllDataFormats(pcDataFormats: CPointer<*>?, ppDataFormats: CPointer<*>?): Int = checkHresult(abiIPMExtensionShareTargetInfo_4(ptr, pcDataFormats, ppDataFormats))
    fun get_AllDataFormats(pcDataFormats: CValuesRef<*>?, ppDataFormats: CValuesRef<*>?): Int = memScoped { get_AllDataFormats(pcDataFormats?.getPointer(this), ppDataFormats?.getPointer(this)) }
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CPointer<*>?): Int = checkHresult(abiIPMExtensionShareTargetInfo_5(ptr, pSupportsAllTypes))
    fun get_SupportsAllFileTypes(pSupportsAllTypes: CValuesRef<*>?): Int = memScoped { get_SupportsAllFileTypes(pSupportsAllTypes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5471f48bu, 0xc65cu, 0x4656u, 0x8c70242e31195feauL)
    }
}

interface IPMExtensionShareTargetInfoImpl {
    fun get_AllFileTypes(pcTypes: COpaquePointer?, ppTypes: COpaquePointer?): Int
    fun get_AllDataFormats(pcDataFormats: COpaquePointer?, ppDataFormats: COpaquePointer?): Int
    fun get_SupportsAllFileTypes(pSupportsAllTypes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5471f48bu, 0xc65cu, 0x4656u, 0x8c70242e31195feauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5471f48bu, 0xc65cu, 0x4656u, 0x8c70242e31195feauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionShareTargetInfoImpl).get_AllFileTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMExtensionShareTargetInfoImpl).get_AllDataFormats(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMExtensionShareTargetInfoImpl).get_SupportsAllFileTypes(a0) } },
            ))
        }
    }
}

private fun abiIPMLiveTileJobInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_6(self: COpaquePointer?, a0: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiIPMLiveTileJobInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_8(self: COpaquePointer?, a0: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiIPMLiveTileJobInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPMLiveTileJobInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMLiveTileJobInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPMLiveTileJobInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPMLiveTileJobInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPMLiveTileJobInfo_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMLiveTileJobInfo_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPMLiveTileJobInfo_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMLiveTileJobInfo_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPMLiveTileJobInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPMLiveTileJobInfo_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMLiveTileJobInfo_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPMLiveTileJobInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_TileID(pTileID: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_4(ptr, pTileID))
    fun get_TileID(pTileID: CValuesRef<*>?): Int = memScoped { get_TileID(pTileID?.getPointer(this)) }
    fun get_NextSchedule(pNextSchedule: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_5(ptr, pNextSchedule))
    fun get_NextSchedule(pNextSchedule: CValuesRef<*>?): Int = memScoped { get_NextSchedule(pNextSchedule?.getPointer(this)) }
    fun set_NextSchedule(ftNextSchedule: CValue<platform.windows.FILETIME>): Int = checkHresult(abiIPMLiveTileJobInfo_6(ptr, ftNextSchedule))
    fun get_StartSchedule(pStartSchedule: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_7(ptr, pStartSchedule))
    fun get_StartSchedule(pStartSchedule: CValuesRef<*>?): Int = memScoped { get_StartSchedule(pStartSchedule?.getPointer(this)) }
    fun set_StartSchedule(ftStartSchedule: CValue<platform.windows.FILETIME>): Int = checkHresult(abiIPMLiveTileJobInfo_8(ptr, ftStartSchedule))
    fun get_IntervalDuration(pIntervalDuration: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_9(ptr, pIntervalDuration))
    fun get_IntervalDuration(pIntervalDuration: CValuesRef<*>?): Int = memScoped { get_IntervalDuration(pIntervalDuration?.getPointer(this)) }
    fun set_IntervalDuration(ulIntervalDuration: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_10(ptr, ulIntervalDuration))
    fun get_RunForever(IsRunForever: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_11(ptr, IsRunForever))
    fun get_RunForever(IsRunForever: CValuesRef<*>?): Int = memScoped { get_RunForever(IsRunForever?.getPointer(this)) }
    fun set_RunForever(fRunForever: Int): Int = checkHresult(abiIPMLiveTileJobInfo_12(ptr, fRunForever))
    fun get_MaxRunCount(pMaxRunCount: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_13(ptr, pMaxRunCount))
    fun get_MaxRunCount(pMaxRunCount: CValuesRef<*>?): Int = memScoped { get_MaxRunCount(pMaxRunCount?.getPointer(this)) }
    fun set_MaxRunCount(ulMaxRunCount: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_14(ptr, ulMaxRunCount))
    fun get_RunCount(pRunCount: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_15(ptr, pRunCount))
    fun get_RunCount(pRunCount: CValuesRef<*>?): Int = memScoped { get_RunCount(pRunCount?.getPointer(this)) }
    fun set_RunCount(ulRunCount: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_16(ptr, ulRunCount))
    fun get_RecurrenceType(pRecurrenceType: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_17(ptr, pRecurrenceType))
    fun get_RecurrenceType(pRecurrenceType: CValuesRef<*>?): Int = memScoped { get_RecurrenceType(pRecurrenceType?.getPointer(this)) }
    fun set_RecurrenceType(ulRecurrenceType: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_18(ptr, ulRecurrenceType))
    fun get_TileXML(pTileXml: CPointer<*>?, pcbTileXml: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_19(ptr, pTileXml, pcbTileXml))
    fun get_TileXML(pTileXml: CValuesRef<*>?, pcbTileXml: CValuesRef<*>?): Int = memScoped { get_TileXML(pTileXml?.getPointer(this), pcbTileXml?.getPointer(this)) }
    fun set_TileXML(pTileXml: CPointer<*>?, cbTileXml: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_20(ptr, pTileXml, cbTileXml))
    fun set_TileXML(pTileXml: CValuesRef<*>?, cbTileXml: UInt): Int = memScoped { set_TileXML(pTileXml?.getPointer(this), cbTileXml) }
    fun get_UrlXML(pUrlXML: CPointer<*>?, pcbUrlXML: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_21(ptr, pUrlXML, pcbUrlXML))
    fun get_UrlXML(pUrlXML: CValuesRef<*>?, pcbUrlXML: CValuesRef<*>?): Int = memScoped { get_UrlXML(pUrlXML?.getPointer(this), pcbUrlXML?.getPointer(this)) }
    fun set_UrlXML(pUrlXML: CPointer<*>?, cbUrlXML: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_22(ptr, pUrlXML, cbUrlXML))
    fun set_UrlXML(pUrlXML: CValuesRef<*>?, cbUrlXML: UInt): Int = memScoped { set_UrlXML(pUrlXML?.getPointer(this), cbUrlXML) }
    fun get_AttemptCount(pAttemptCount: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_23(ptr, pAttemptCount))
    fun get_AttemptCount(pAttemptCount: CValuesRef<*>?): Int = memScoped { get_AttemptCount(pAttemptCount?.getPointer(this)) }
    fun set_AttemptCount(ulAttemptCount: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_24(ptr, ulAttemptCount))
    fun get_DownloadState(pDownloadState: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfo_25(ptr, pDownloadState))
    fun get_DownloadState(pDownloadState: CValuesRef<*>?): Int = memScoped { get_DownloadState(pDownloadState?.getPointer(this)) }
    fun set_DownloadState(ulDownloadState: UInt): Int = checkHresult(abiIPMLiveTileJobInfo_26(ptr, ulDownloadState))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6009a81fu, 0x4710u, 0x4697u, 0xb5f62208f6057b8euL)
    }
}

interface IPMLiveTileJobInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_TileID(pTileID: COpaquePointer?): Int
    fun get_NextSchedule(pNextSchedule: COpaquePointer?): Int
    fun get_StartSchedule(pStartSchedule: COpaquePointer?): Int
    fun get_IntervalDuration(pIntervalDuration: COpaquePointer?): Int
    fun set_IntervalDuration(ulIntervalDuration: UInt): Int
    fun get_RunForever(IsRunForever: COpaquePointer?): Int
    fun set_RunForever(fRunForever: Int): Int
    fun get_MaxRunCount(pMaxRunCount: COpaquePointer?): Int
    fun set_MaxRunCount(ulMaxRunCount: UInt): Int
    fun get_RunCount(pRunCount: COpaquePointer?): Int
    fun set_RunCount(ulRunCount: UInt): Int
    fun get_RecurrenceType(pRecurrenceType: COpaquePointer?): Int
    fun set_RecurrenceType(ulRecurrenceType: UInt): Int
    fun get_TileXML(pTileXml: COpaquePointer?, pcbTileXml: COpaquePointer?): Int
    fun set_TileXML(pTileXml: COpaquePointer?, cbTileXml: UInt): Int
    fun get_UrlXML(pUrlXML: COpaquePointer?, pcbUrlXML: COpaquePointer?): Int
    fun set_UrlXML(pUrlXML: COpaquePointer?, cbUrlXML: UInt): Int
    fun get_AttemptCount(pAttemptCount: COpaquePointer?): Int
    fun set_AttemptCount(ulAttemptCount: UInt): Int
    fun get_DownloadState(pDownloadState: COpaquePointer?): Int
    fun set_DownloadState(ulDownloadState: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6009a81fu, 0x4710u, 0x4697u, 0xb5f62208f6057b8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6009a81fu, 0x4710u, 0x4697u, 0xb5f62208f6057b8euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_TileID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_NextSchedule(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_StartSchedule(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_IntervalDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_IntervalDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_RunForever(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_RunForever(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_MaxRunCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_MaxRunCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_RunCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_RunCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_RecurrenceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_RecurrenceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_TileXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_TileXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_UrlXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_UrlXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_AttemptCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_AttemptCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoImpl).get_DownloadState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPMLiveTileJobInfoImpl).set_DownloadState(a0) } },
            ))
        }
    }
}

private fun abiIPMLiveTileJobInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMLiveTileJobInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppLiveTileJobInfo: CPointer<*>?): Int = checkHresult(abiIPMLiveTileJobInfoEnumerator_3(ptr, ppLiveTileJobInfo))
    fun get_Next(ppLiveTileJobInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppLiveTileJobInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc042582u, 0x9415u, 0x4f36u, 0x9f9906f104c07c03uL)
    }
}

interface IPMLiveTileJobInfoEnumeratorImpl {
    fun get_Next(ppLiveTileJobInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc042582u, 0x9415u, 0x4f36u, 0x9f9906f104c07c03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc042582u, 0x9415u, 0x4f36u, 0x9f9906f104c07c03uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMLiveTileJobInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMTaskInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMTaskInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMTaskInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTaskInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMTaskInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_TaskID(pTaskID: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_4(ptr, pTaskID))
    fun get_TaskID(pTaskID: CValuesRef<*>?): Int = memScoped { get_TaskID(pTaskID?.getPointer(this)) }
    fun get_NavigationPage(pNavigationPage: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_5(ptr, pNavigationPage))
    fun get_NavigationPage(pNavigationPage: CValuesRef<*>?): Int = memScoped { get_NavigationPage(pNavigationPage?.getPointer(this)) }
    fun get_TaskTransition(pTaskTransition: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_6(ptr, pTaskTransition))
    fun get_TaskTransition(pTaskTransition: CValuesRef<*>?): Int = memScoped { get_TaskTransition(pTaskTransition?.getPointer(this)) }
    fun get_RuntimeType(pRuntimetype: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_7(ptr, pRuntimetype))
    fun get_RuntimeType(pRuntimetype: CValuesRef<*>?): Int = memScoped { get_RuntimeType(pRuntimetype?.getPointer(this)) }
    fun get_ActivationPolicy(pActivationPolicy: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_8(ptr, pActivationPolicy))
    fun get_ActivationPolicy(pActivationPolicy: CValuesRef<*>?): Int = memScoped { get_ActivationPolicy(pActivationPolicy?.getPointer(this)) }
    fun get_TaskType(pTaskType: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_9(ptr, pTaskType))
    fun get_TaskType(pTaskType: CValuesRef<*>?): Int = memScoped { get_TaskType(pTaskType?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_10(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }
    fun get_ImagePath(pImagePath: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_11(ptr, pImagePath))
    fun get_ImagePath(pImagePath: CValuesRef<*>?): Int = memScoped { get_ImagePath(pImagePath?.getPointer(this)) }
    fun get_ImageParams(pImageParams: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_12(ptr, pImageParams))
    fun get_ImageParams(pImageParams: CValuesRef<*>?): Int = memScoped { get_ImageParams(pImageParams?.getPointer(this)) }
    fun get_InstallRootFolder(pInstallRootFolder: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_13(ptr, pInstallRootFolder))
    fun get_InstallRootFolder(pInstallRootFolder: CValuesRef<*>?): Int = memScoped { get_InstallRootFolder(pInstallRootFolder?.getPointer(this)) }
    fun get_DataRootFolder(pDataRootFolder: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_14(ptr, pDataRootFolder))
    fun get_DataRootFolder(pDataRootFolder: CValuesRef<*>?): Int = memScoped { get_DataRootFolder(pDataRootFolder?.getPointer(this)) }
    fun get_IsSingleInstanceHost(pIsSingleInstanceHost: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_15(ptr, pIsSingleInstanceHost))
    fun get_IsSingleInstanceHost(pIsSingleInstanceHost: CValuesRef<*>?): Int = memScoped { get_IsSingleInstanceHost(pIsSingleInstanceHost?.getPointer(this)) }
    fun get_IsInteropEnabled(pIsInteropEnabled: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_16(ptr, pIsInteropEnabled))
    fun get_IsInteropEnabled(pIsInteropEnabled: CValuesRef<*>?): Int = memScoped { get_IsInteropEnabled(pIsInteropEnabled?.getPointer(this)) }
    fun get_ApplicationState(pApplicationState: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_17(ptr, pApplicationState))
    fun get_ApplicationState(pApplicationState: CValuesRef<*>?): Int = memScoped { get_ApplicationState(pApplicationState?.getPointer(this)) }
    fun get_InstallType(pInstallType: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_18(ptr, pInstallType))
    fun get_InstallType(pInstallType: CValuesRef<*>?): Int = memScoped { get_InstallType(pInstallType?.getPointer(this)) }
    fun get_Version(pTargetMajorVersion: CPointer<*>?, pTargetMinorVersion: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_19(ptr, pTargetMajorVersion, pTargetMinorVersion))
    fun get_Version(pTargetMajorVersion: CValuesRef<*>?, pTargetMinorVersion: CValuesRef<*>?): Int = memScoped { get_Version(pTargetMajorVersion?.getPointer(this), pTargetMinorVersion?.getPointer(this)) }
    fun get_BitsPerPixel(pBitsPerPixel: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_20(ptr, pBitsPerPixel))
    fun get_BitsPerPixel(pBitsPerPixel: CValuesRef<*>?): Int = memScoped { get_BitsPerPixel(pBitsPerPixel?.getPointer(this)) }
    fun get_SuppressesDehydration(pSuppressesDehydration: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_21(ptr, pSuppressesDehydration))
    fun get_SuppressesDehydration(pSuppressesDehydration: CValuesRef<*>?): Int = memScoped { get_SuppressesDehydration(pSuppressesDehydration?.getPointer(this)) }
    fun get_BackgroundExecutionAbilities(pBackgroundExecutionAbilities: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_22(ptr, pBackgroundExecutionAbilities))
    fun get_BackgroundExecutionAbilities(pBackgroundExecutionAbilities: CValuesRef<*>?): Int = memScoped { get_BackgroundExecutionAbilities(pBackgroundExecutionAbilities?.getPointer(this)) }
    fun get_IsOptedForExtendedMem(pIsOptedIn: CPointer<*>?): Int = checkHresult(abiIPMTaskInfo_23(ptr, pIsOptedIn))
    fun get_IsOptedForExtendedMem(pIsOptedIn: CValuesRef<*>?): Int = memScoped { get_IsOptedForExtendedMem(pIsOptedIn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf1d8c33u, 0x1bf5u, 0x4ee0u, 0xb5496b9dd3834942uL)
    }
}

interface IPMTaskInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_TaskID(pTaskID: COpaquePointer?): Int
    fun get_NavigationPage(pNavigationPage: COpaquePointer?): Int
    fun get_TaskTransition(pTaskTransition: COpaquePointer?): Int
    fun get_RuntimeType(pRuntimetype: COpaquePointer?): Int
    fun get_ActivationPolicy(pActivationPolicy: COpaquePointer?): Int
    fun get_TaskType(pTaskType: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int
    fun get_ImagePath(pImagePath: COpaquePointer?): Int
    fun get_ImageParams(pImageParams: COpaquePointer?): Int
    fun get_InstallRootFolder(pInstallRootFolder: COpaquePointer?): Int
    fun get_DataRootFolder(pDataRootFolder: COpaquePointer?): Int
    fun get_IsSingleInstanceHost(pIsSingleInstanceHost: COpaquePointer?): Int
    fun get_IsInteropEnabled(pIsInteropEnabled: COpaquePointer?): Int
    fun get_ApplicationState(pApplicationState: COpaquePointer?): Int
    fun get_InstallType(pInstallType: COpaquePointer?): Int
    fun get_Version(pTargetMajorVersion: COpaquePointer?, pTargetMinorVersion: COpaquePointer?): Int
    fun get_BitsPerPixel(pBitsPerPixel: COpaquePointer?): Int
    fun get_SuppressesDehydration(pSuppressesDehydration: COpaquePointer?): Int
    fun get_BackgroundExecutionAbilities(pBackgroundExecutionAbilities: COpaquePointer?): Int
    fun get_IsOptedForExtendedMem(pIsOptedIn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf1d8c33u, 0x1bf5u, 0x4ee0u, 0xb5496b9dd3834942uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf1d8c33u, 0x1bf5u, 0x4ee0u, 0xb5496b9dd3834942uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_TaskID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_NavigationPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_TaskTransition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_RuntimeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_ActivationPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_TaskType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_InvocationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_ImagePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_ImageParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_InstallRootFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_DataRootFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_IsSingleInstanceHost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_IsInteropEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_ApplicationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_InstallType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_Version(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_BitsPerPixel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_SuppressesDehydration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_BackgroundExecutionAbilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoImpl).get_IsOptedForExtendedMem(a0) } },
            ))
        }
    }
}

private fun abiIPMTaskInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMTaskInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppTaskInfo: CPointer<*>?): Int = checkHresult(abiIPMTaskInfoEnumerator_3(ptr, ppTaskInfo))
    fun get_Next(ppTaskInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppTaskInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x630b0f8u, 0xbbcu, 0x4821u, 0xbe74c7995166ed2auL)
    }
}

interface IPMTaskInfoEnumeratorImpl {
    fun get_Next(ppTaskInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x630b0f8u, 0xbbcu, 0x4821u, 0xbe74c7995166ed2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x630b0f8u, 0xbbcu, 0x4821u, 0xbe74c7995166ed2auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTaskInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMTileInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPMTileInfo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPMTileInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPMTileInfo_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMTileInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPMTileInfo_17(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPMTileInfo_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMTileInfo_19(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPMTileInfo_20(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPMTileInfo_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPMTileInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTileInfo_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPMTileInfo_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPMTileInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProductID(pProductID: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_3(ptr, pProductID))
    fun get_ProductID(pProductID: CValuesRef<*>?): Int = memScoped { get_ProductID(pProductID?.getPointer(this)) }
    fun get_TileID(pTileID: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_4(ptr, pTileID))
    fun get_TileID(pTileID: CValuesRef<*>?): Int = memScoped { get_TileID(pTileID?.getPointer(this)) }
    fun get_TemplateType(pTemplateType: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_5(ptr, pTemplateType))
    fun get_TemplateType(pTemplateType: CValuesRef<*>?): Int = memScoped { get_TemplateType(pTemplateType?.getPointer(this)) }
    fun get_HubPinnedState(HubType: Int, pPinned: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_6(ptr, HubType, pPinned))
    fun get_HubPinnedState(HubType: Int, pPinned: CValuesRef<*>?): Int = memScoped { get_HubPinnedState(HubType, pPinned?.getPointer(this)) }
    fun get_HubPosition(HubType: Int, pPosition: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_7(ptr, HubType, pPosition))
    fun get_HubPosition(HubType: Int, pPosition: CValuesRef<*>?): Int = memScoped { get_HubPosition(HubType, pPosition?.getPointer(this)) }
    fun get_IsNotified(pIsNotified: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_8(ptr, pIsNotified))
    fun get_IsNotified(pIsNotified: CValuesRef<*>?): Int = memScoped { get_IsNotified(pIsNotified?.getPointer(this)) }
    fun get_IsDefault(pIsDefault: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_9(ptr, pIsDefault))
    fun get_IsDefault(pIsDefault: CValuesRef<*>?): Int = memScoped { get_IsDefault(pIsDefault?.getPointer(this)) }
    fun get_TaskID(pTaskID: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_10(ptr, pTaskID))
    fun get_TaskID(pTaskID: CValuesRef<*>?): Int = memScoped { get_TaskID(pTaskID?.getPointer(this)) }
    fun get_TileType(pStartTileType: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_11(ptr, pStartTileType))
    fun get_TileType(pStartTileType: CValuesRef<*>?): Int = memScoped { get_TileType(pStartTileType?.getPointer(this)) }
    fun get_IsThemable(pIsThemable: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_12(ptr, pIsThemable))
    fun get_IsThemable(pIsThemable: CValuesRef<*>?): Int = memScoped { get_IsThemable(pIsThemable?.getPointer(this)) }
    fun get_PropertyById(PropID: UInt, ppPropInfo: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_13(ptr, PropID, ppPropInfo))
    fun get_PropertyById(PropID: UInt, ppPropInfo: CValuesRef<*>?): Int = memScoped { get_PropertyById(PropID, ppPropInfo?.getPointer(this)) }
    fun get_InvocationInfo(pImageUrn: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_14(ptr, pImageUrn, pParameters))
    fun get_InvocationInfo(pImageUrn: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { get_InvocationInfo(pImageUrn?.getPointer(this), pParameters?.getPointer(this)) }
    fun get_PropertyEnum(ppTilePropEnum: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_15(ptr, ppTilePropEnum))
    fun get_PropertyEnum(ppTilePropEnum: CValuesRef<*>?): Int = memScoped { get_PropertyEnum(ppTilePropEnum?.getPointer(this)) }
    fun get_HubTileSize(HubType: Int, pSize: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_16(ptr, HubType, pSize))
    fun get_HubTileSize(HubType: Int, pSize: CValuesRef<*>?): Int = memScoped { get_HubTileSize(HubType, pSize?.getPointer(this)) }
    fun set_HubPosition(HubType: Int, Position: UInt): Int = checkHresult(abiIPMTileInfo_17(ptr, HubType, Position))
    fun set_NotifiedState(Notified: Int): Int = checkHresult(abiIPMTileInfo_18(ptr, Notified))
    fun set_HubPinnedState(HubType: Int, Pinned: Int): Int = checkHresult(abiIPMTileInfo_19(ptr, HubType, Pinned))
    fun set_HubTileSize(HubType: Int, Size: Int): Int = checkHresult(abiIPMTileInfo_20(ptr, HubType, Size))
    fun set_InvocationInfo(TaskName: CPointer<*>?, TaskParameters: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_21(ptr, TaskName, TaskParameters))
    fun set_InvocationInfo(TaskName: CValuesRef<*>?, TaskParameters: CValuesRef<*>?): Int = memScoped { set_InvocationInfo(TaskName?.getPointer(this), TaskParameters?.getPointer(this)) }
    fun get_StartTileBlob(pBlob: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_22(ptr, pBlob))
    fun get_StartTileBlob(pBlob: CValuesRef<*>?): Int = memScoped { get_StartTileBlob(pBlob?.getPointer(this)) }
    fun get_IsRestoring(pIsRestoring: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_23(ptr, pIsRestoring))
    fun get_IsRestoring(pIsRestoring: CValuesRef<*>?): Int = memScoped { get_IsRestoring(pIsRestoring?.getPointer(this)) }
    fun get_IsAutoRestoreDisabled(pIsAutoRestoreDisabled: CPointer<*>?): Int = checkHresult(abiIPMTileInfo_24(ptr, pIsAutoRestoreDisabled))
    fun get_IsAutoRestoreDisabled(pIsAutoRestoreDisabled: CValuesRef<*>?): Int = memScoped { get_IsAutoRestoreDisabled(pIsAutoRestoreDisabled?.getPointer(this)) }
    fun set_IsRestoring(Restoring: Int): Int = checkHresult(abiIPMTileInfo_25(ptr, Restoring))
    fun set_IsAutoRestoreDisabled(AutoRestoreDisabled: Int): Int = checkHresult(abiIPMTileInfo_26(ptr, AutoRestoreDisabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1604833u, 0x2b08u, 0x4001u, 0x82cd183ad734f752uL)
    }
}

interface IPMTileInfoImpl {
    fun get_ProductID(pProductID: COpaquePointer?): Int
    fun get_TileID(pTileID: COpaquePointer?): Int
    fun get_TemplateType(pTemplateType: COpaquePointer?): Int
    fun get_HubPinnedState(HubType: Int, pPinned: COpaquePointer?): Int
    fun get_HubPosition(HubType: Int, pPosition: COpaquePointer?): Int
    fun get_IsNotified(pIsNotified: COpaquePointer?): Int
    fun get_IsDefault(pIsDefault: COpaquePointer?): Int
    fun get_TaskID(pTaskID: COpaquePointer?): Int
    fun get_TileType(pStartTileType: COpaquePointer?): Int
    fun get_IsThemable(pIsThemable: COpaquePointer?): Int
    fun get_PropertyById(PropID: UInt, ppPropInfo: COpaquePointer?): Int
    fun get_InvocationInfo(pImageUrn: COpaquePointer?, pParameters: COpaquePointer?): Int
    fun get_PropertyEnum(ppTilePropEnum: COpaquePointer?): Int
    fun get_HubTileSize(HubType: Int, pSize: COpaquePointer?): Int
    fun set_HubPosition(HubType: Int, Position: UInt): Int
    fun set_NotifiedState(Notified: Int): Int
    fun set_HubPinnedState(HubType: Int, Pinned: Int): Int
    fun set_HubTileSize(HubType: Int, Size: Int): Int
    fun set_InvocationInfo(TaskName: COpaquePointer?, TaskParameters: COpaquePointer?): Int
    fun get_StartTileBlob(pBlob: COpaquePointer?): Int
    fun get_IsRestoring(pIsRestoring: COpaquePointer?): Int
    fun get_IsAutoRestoreDisabled(pIsAutoRestoreDisabled: COpaquePointer?): Int
    fun set_IsRestoring(Restoring: Int): Int
    fun set_IsAutoRestoreDisabled(AutoRestoreDisabled: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1604833u, 0x2b08u, 0x4001u, 0x82cd183ad734f752uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1604833u, 0x2b08u, 0x4001u, 0x82cd183ad734f752uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_ProductID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_TileID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_TemplateType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_HubPinnedState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_HubPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_IsNotified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_IsDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_TaskID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_TileType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_IsThemable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_PropertyById(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_InvocationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_PropertyEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_HubTileSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IPMTileInfoImpl).set_HubPosition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMTileInfoImpl).set_NotifiedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IPMTileInfoImpl).set_HubPinnedState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IPMTileInfoImpl).set_HubTileSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).set_InvocationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_StartTileBlob(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_IsRestoring(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoImpl).get_IsAutoRestoreDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMTileInfoImpl).set_IsRestoring(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPMTileInfoImpl).set_IsAutoRestoreDisabled(a0) } },
            ))
        }
    }
}

private fun abiIPMTileInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMTileInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppTileInfo: CPointer<*>?): Int = checkHresult(abiIPMTileInfoEnumerator_3(ptr, ppTileInfo))
    fun get_Next(ppTileInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppTileInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xded83065u, 0xe462u, 0x4b2cu, 0xacb5e39cea61c874uL)
    }
}

interface IPMTileInfoEnumeratorImpl {
    fun get_Next(ppTileInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xded83065u, 0xe462u, 0x4b2cu, 0xacb5e39cea61c874uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xded83065u, 0xe462u, 0x4b2cu, 0xacb5e39cea61c874uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTileInfoEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMTilePropertyEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMTilePropertyEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Next(ppPropInfo: CPointer<*>?): Int = checkHresult(abiIPMTilePropertyEnumerator_3(ptr, ppPropInfo))
    fun get_Next(ppPropInfo: CValuesRef<*>?): Int = memScoped { get_Next(ppPropInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc4cd629u, 0x9047u, 0x4250u, 0xaac8930e47812421uL)
    }
}

interface IPMTilePropertyEnumeratorImpl {
    fun get_Next(ppPropInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc4cd629u, 0x9047u, 0x4250u, 0xaac8930e47812421uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc4cd629u, 0x9047u, 0x4250u, 0xaac8930e47812421uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTilePropertyEnumeratorImpl).get_Next(a0) } },
            ))
        }
    }
}

private fun abiIPMTilePropertyInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTilePropertyInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPMTilePropertyInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPMTilePropertyInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_PropertyID(pPropID: CPointer<*>?): Int = checkHresult(abiIPMTilePropertyInfo_3(ptr, pPropID))
    fun get_PropertyID(pPropID: CValuesRef<*>?): Int = memScoped { get_PropertyID(pPropID?.getPointer(this)) }
    fun get_PropertyValue(pPropValue: CPointer<*>?): Int = checkHresult(abiIPMTilePropertyInfo_4(ptr, pPropValue))
    fun get_PropertyValue(pPropValue: CValuesRef<*>?): Int = memScoped { get_PropertyValue(pPropValue?.getPointer(this)) }
    fun set_Property(PropValue: CPointer<*>?): Int = checkHresult(abiIPMTilePropertyInfo_5(ptr, PropValue))
    fun set_Property(PropValue: CValuesRef<*>?): Int = memScoped { set_Property(PropValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c2b8017u, 0x1efau, 0x42a7u, 0x86c06d4b640bf528uL)
    }
}

interface IPMTilePropertyInfoImpl {
    fun get_PropertyID(pPropID: COpaquePointer?): Int
    fun get_PropertyValue(pPropValue: COpaquePointer?): Int
    fun set_Property(PropValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c2b8017u, 0x1efau, 0x42a7u, 0x86c06d4b640bf528uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c2b8017u, 0x1efau, 0x42a7u, 0x86c06d4b640bf528uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTilePropertyInfoImpl).get_PropertyID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTilePropertyInfoImpl).get_PropertyValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPMTilePropertyInfoImpl).set_Property(a0) } },
            ))
        }
    }
}

private fun abiIValidate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidate_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValidate_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIValidate_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIValidate_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIValidate_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIValidate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IValidate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenDatabase(szDatabase: CPointer<*>?): Int = checkHresult(abiIValidate_3(ptr, szDatabase))
    fun OpenDatabase(szDatabase: CValuesRef<*>?): Int = memScoped { OpenDatabase(szDatabase?.getPointer(this)) }
    fun OpenCUB(szCUBFile: CPointer<*>?): Int = checkHresult(abiIValidate_4(ptr, szCUBFile))
    fun OpenCUB(szCUBFile: CValuesRef<*>?): Int = memScoped { OpenCUB(szCUBFile?.getPointer(this)) }
    fun CloseDatabase(): Int = checkHresult(abiIValidate_5(ptr))
    fun CloseCUB(): Int = checkHresult(abiIValidate_6(ptr))
    fun SetDisplay(pDisplayFunction: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIValidate_7(ptr, pDisplayFunction, pContext))
    fun SetDisplay(pDisplayFunction: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { SetDisplay(pDisplayFunction?.getPointer(this), pContext?.getPointer(this)) }
    fun SetStatus(pStatusFunction: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIValidate_8(ptr, pStatusFunction, pContext))
    fun SetStatus(pStatusFunction: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { SetStatus(pStatusFunction?.getPointer(this), pContext?.getPointer(this)) }
    fun Validate(wzICEs: CPointer<*>?): Int = checkHresult(abiIValidate_9(ptr, wzICEs))
    fun Validate(wzICEs: CValuesRef<*>?): Int = memScoped { Validate(wzICEs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe482e5c6u, 0xe31eu, 0x4143u, 0xa2e6dbc3d8e4b8d3uL)
    }
}

interface IValidateImpl {
    fun OpenDatabase(szDatabase: COpaquePointer?): Int
    fun OpenCUB(szCUBFile: COpaquePointer?): Int
    fun CloseDatabase(): Int
    fun CloseCUB(): Int
    fun SetDisplay(pDisplayFunction: COpaquePointer?, pContext: COpaquePointer?): Int
    fun SetStatus(pStatusFunction: COpaquePointer?, pContext: COpaquePointer?): Int
    fun Validate(wzICEs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe482e5c6u, 0xe31eu, 0x4143u, 0xa2e6dbc3d8e4b8d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe482e5c6u, 0xe31eu, 0x4143u, 0xa2e6dbc3d8e4b8d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValidateImpl).OpenDatabase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValidateImpl).OpenCUB(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IValidateImpl).CloseDatabase() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IValidateImpl).CloseCUB() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IValidateImpl).SetDisplay(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IValidateImpl).SetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValidateImpl).Validate(a0) } },
            ))
        }
    }
}

typealias MSIADVERTISEOPTIONFLAGS = Int

const val MSIADVERTISEOPTIONFLAGS_INSTANCE: Int = 1

typealias MSIARCHITECTUREFLAGS = Int

const val MSIARCHITECTUREFLAGS_X86: Int = 1

const val MSIARCHITECTUREFLAGS_IA64: Int = 2

const val MSIARCHITECTUREFLAGS_AMD64: Int = 4

const val MSIARCHITECTUREFLAGS_ARM: Int = 8

typealias MSIASSEMBLYINFO = UInt

const val MSIASSEMBLYINFO_NETASSEMBLY: UInt = 0x0u

const val MSIASSEMBLYINFO_WIN32ASSEMBLY: UInt = 0x1u

typealias MSICODE = Int

const val MSICODE_PRODUCT: Int = 0

const val MSICODE_PATCH: Int = 1073741824

typealias MSICOLINFO = Int

const val MSICOLINFO_NAMES: Int = 0

const val MSICOLINFO_TYPES: Int = 1

typealias MSICONDITION = Int

const val MSICONDITION_FALSE: Int = 0

const val MSICONDITION_TRUE: Int = 1

const val MSICONDITION_NONE: Int = 2

const val MSICONDITION_ERROR: Int = 3

typealias MSICOSTTREE = Int

const val MSICOSTTREE_SELFONLY: Int = 0

const val MSICOSTTREE_CHILDREN: Int = 1

const val MSICOSTTREE_PARENTS: Int = 2

const val MSICOSTTREE_RESERVED: Int = 3

typealias MSIDBERROR = Int

const val MSIDBERROR_INVALIDARG: Int = -3

const val MSIDBERROR_MOREDATA: Int = -2

const val MSIDBERROR_FUNCTIONERROR: Int = -1

const val MSIDBERROR_NOERROR: Int = 0

const val MSIDBERROR_DUPLICATEKEY: Int = 1

const val MSIDBERROR_REQUIRED: Int = 2

const val MSIDBERROR_BADLINK: Int = 3

const val MSIDBERROR_OVERFLOW: Int = 4

const val MSIDBERROR_UNDERFLOW: Int = 5

const val MSIDBERROR_NOTINSET: Int = 6

const val MSIDBERROR_BADVERSION: Int = 7

const val MSIDBERROR_BADCASE: Int = 8

const val MSIDBERROR_BADGUID: Int = 9

const val MSIDBERROR_BADWILDCARD: Int = 10

const val MSIDBERROR_BADIDENTIFIER: Int = 11

const val MSIDBERROR_BADLANGUAGE: Int = 12

const val MSIDBERROR_BADFILENAME: Int = 13

const val MSIDBERROR_BADPATH: Int = 14

const val MSIDBERROR_BADCONDITION: Int = 15

const val MSIDBERROR_BADFORMATTED: Int = 16

const val MSIDBERROR_BADTEMPLATE: Int = 17

const val MSIDBERROR_BADDEFAULTDIR: Int = 18

const val MSIDBERROR_BADREGPATH: Int = 19

const val MSIDBERROR_BADCUSTOMSOURCE: Int = 20

const val MSIDBERROR_BADPROPERTY: Int = 21

const val MSIDBERROR_MISSINGDATA: Int = 22

const val MSIDBERROR_BADCATEGORY: Int = 23

const val MSIDBERROR_BADKEYTABLE: Int = 24

const val MSIDBERROR_BADMAXMINVALUES: Int = 25

const val MSIDBERROR_BADCABINET: Int = 26

const val MSIDBERROR_BADSHORTCUT: Int = 27

const val MSIDBERROR_STRINGOVERFLOW: Int = 28

const val MSIDBERROR_BADLOCALIZEATTRIB: Int = 29

typealias MSIDBSTATE = Int

const val MSIDBSTATE_ERROR: Int = -1

const val MSIDBSTATE_READ: Int = 0

const val MSIDBSTATE_WRITE: Int = 1

class MSIFILEHASHINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwFileHashInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dwData: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

typealias MSIHANDLE = UInt

typealias MSIINSTALLCONTEXT = Int

const val MSIINSTALLCONTEXT_FIRSTVISIBLE: Int = 0

const val MSIINSTALLCONTEXT_NONE: Int = 0

const val MSIINSTALLCONTEXT_USERMANAGED: Int = 1

const val MSIINSTALLCONTEXT_USERUNMANAGED: Int = 2

const val MSIINSTALLCONTEXT_MACHINE: Int = 4

const val MSIINSTALLCONTEXT_ALL: Int = 7

const val MSIINSTALLCONTEXT_ALLUSERMANAGED: Int = 8

typealias MSIMODIFY = Int

const val MSIMODIFY_SEEK: Int = -1

const val MSIMODIFY_REFRESH: Int = 0

const val MSIMODIFY_INSERT: Int = 1

const val MSIMODIFY_UPDATE: Int = 2

const val MSIMODIFY_ASSIGN: Int = 3

const val MSIMODIFY_REPLACE: Int = 4

const val MSIMODIFY_MERGE: Int = 5

const val MSIMODIFY_DELETE: Int = 6

const val MSIMODIFY_INSERT_TEMPORARY: Int = 7

const val MSIMODIFY_VALIDATE: Int = 8

const val MSIMODIFY_VALIDATE_NEW: Int = 9

const val MSIMODIFY_VALIDATE_FIELD: Int = 10

const val MSIMODIFY_VALIDATE_DELETE: Int = 11

typealias MSIOPENPACKAGEFLAGS = Int

const val MSIOPENPACKAGEFLAGS_IGNOREMACHINESTATE: Int = 1

typealias MSIPATCHDATATYPE = Int

const val MSIPATCH_DATATYPE_PATCHFILE: Int = 0

const val MSIPATCH_DATATYPE_XMLPATH: Int = 1

const val MSIPATCH_DATATYPE_XMLBLOB: Int = 2

class MSIPATCHSEQUENCEINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szPatchData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ePatchDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwOrder: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uStatus: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MSIPATCHSEQUENCEINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szPatchData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ePatchDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwOrder: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uStatus: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias MSIPATCHSTATE = Int

const val MSIPATCHSTATE_INVALID: Int = 0

const val MSIPATCHSTATE_APPLIED: Int = 1

const val MSIPATCHSTATE_SUPERSEDED: Int = 2

const val MSIPATCHSTATE_OBSOLETED: Int = 4

const val MSIPATCHSTATE_REGISTERED: Int = 8

const val MSIPATCHSTATE_ALL: Int = 15

typealias MSIRUNMODE = Int

const val MSIRUNMODE_ADMIN: Int = 0

const val MSIRUNMODE_ADVERTISE: Int = 1

const val MSIRUNMODE_MAINTENANCE: Int = 2

const val MSIRUNMODE_ROLLBACKENABLED: Int = 3

const val MSIRUNMODE_LOGENABLED: Int = 4

const val MSIRUNMODE_OPERATIONS: Int = 5

const val MSIRUNMODE_REBOOTATEND: Int = 6

const val MSIRUNMODE_REBOOTNOW: Int = 7

const val MSIRUNMODE_CABINET: Int = 8

const val MSIRUNMODE_SOURCESHORTNAMES: Int = 9

const val MSIRUNMODE_TARGETSHORTNAMES: Int = 10

const val MSIRUNMODE_RESERVED11: Int = 11

const val MSIRUNMODE_WINDOWS9X: Int = 12

const val MSIRUNMODE_ZAWENABLED: Int = 13

const val MSIRUNMODE_RESERVED14: Int = 14

const val MSIRUNMODE_RESERVED15: Int = 15

const val MSIRUNMODE_SCHEDULED: Int = 16

const val MSIRUNMODE_ROLLBACK: Int = 17

const val MSIRUNMODE_COMMIT: Int = 18

typealias MSISOURCETYPE = Int

const val MSISOURCETYPE_UNKNOWN: Int = 0

const val MSISOURCETYPE_NETWORK: Int = 1

const val MSISOURCETYPE_URL: Int = 2

const val MSISOURCETYPE_MEDIA: Int = 4

typealias MSITRANSACTION = Int

const val MSITRANSACTION_CHAIN_EMBEDDEDUI: Int = 1

const val MSITRANSACTION_JOIN_EXISTING_EMBEDDEDUI: Int = 2

typealias MSITRANSACTIONSTATE = UInt

const val MSITRANSACTIONSTATE_ROLLBACK: UInt = 0x0u

const val MSITRANSACTIONSTATE_COMMIT: UInt = 0x1u

typealias MSITRANSFORM_ERROR = Int

const val MSITRANSFORM_ERROR_ADDEXISTINGROW: Int = 1

const val MSITRANSFORM_ERROR_DELMISSINGROW: Int = 2

const val MSITRANSFORM_ERROR_ADDEXISTINGTABLE: Int = 4

const val MSITRANSFORM_ERROR_DELMISSINGTABLE: Int = 8

const val MSITRANSFORM_ERROR_UPDATEMISSINGROW: Int = 16

const val MSITRANSFORM_ERROR_CHANGECODEPAGE: Int = 32

const val MSITRANSFORM_ERROR_VIEWTRANSFORM: Int = 256

const val MSITRANSFORM_ERROR_NONE: Int = 0

typealias MSITRANSFORM_VALIDATE = Int

const val MSITRANSFORM_VALIDATE_LANGUAGE: Int = 1

const val MSITRANSFORM_VALIDATE_PRODUCT: Int = 2

const val MSITRANSFORM_VALIDATE_PLATFORM: Int = 4

const val MSITRANSFORM_VALIDATE_MAJORVERSION: Int = 8

const val MSITRANSFORM_VALIDATE_MINORVERSION: Int = 16

const val MSITRANSFORM_VALIDATE_UPDATEVERSION: Int = 32

const val MSITRANSFORM_VALIDATE_NEWLESSBASEVERSION: Int = 64

const val MSITRANSFORM_VALIDATE_NEWLESSEQUALBASEVERSION: Int = 128

const val MSITRANSFORM_VALIDATE_NEWEQUALBASEVERSION: Int = 256

const val MSITRANSFORM_VALIDATE_NEWGREATEREQUALBASEVERSION: Int = 512

const val MSITRANSFORM_VALIDATE_NEWGREATERBASEVERSION: Int = 1024

const val MSITRANSFORM_VALIDATE_UPGRADECODE: Int = 2048

val MsmMerge: CValue<GUID> get() = guidOf(0xadda830u, 0x2c26u, 0x11d2u, 0xad6500a0c9af11a6uL)

typealias PACKMAN_RUNTIME = Int

const val PACKMAN_RUNTIME_NATIVE: Int = 1

const val PACKMAN_RUNTIME_SILVERLIGHTMOBILE: Int = 2

const val PACKMAN_RUNTIME_XNA: Int = 3

const val PACKMAN_RUNTIME_MODERN_NATIVE: Int = 4

const val PACKMAN_RUNTIME_JUPITER: Int = 5

const val PACKMAN_RUNTIME_INVALID: Int = 6

class PATCH_IGNORE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var OffsetInOldFile: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LengthInBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PATCH_INTERLEAVE_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        var OldOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OldLength: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var NewLength: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
    }

    var CountRanges: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Range: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(4L)
}

class PATCH_OLD_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var OldFileNameA: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var OldFileNameW: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var OldFileHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var SizeOfThisStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var IgnoreRangeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IgnoreRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RetainRangeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RetainRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PATCH_OLD_FILE_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfThisStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OldFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var IgnoreRangeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IgnoreRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RetainRangeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RetainRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PATCH_OLD_FILE_INFO_H(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfThisStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OldFileHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var IgnoreRangeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IgnoreRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RetainRangeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RetainRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PATCH_OLD_FILE_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SizeOfThisStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OldFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var IgnoreRangeCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IgnoreRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RetainRangeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var RetainRangeArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PATCH_OPTION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SizeOfThisStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SymbolOptionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NewFileSymbolPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OldFileSymbolPathArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ExtendedOptionFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SymLoadCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SymLoadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var InterleaveMapArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var MaxLzxWindowSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class PATCH_RETAIN_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var OffsetInOldFile: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LengthInBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OffsetInNewFile: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PMSIHANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var m_h: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

val PMSvc: CValue<GUID> get() = guidOf(0xb9e511fcu, 0xe364u, 0x497au, 0xa121b7b3612cedceuL)

typealias PM_ACTIVATION_POLICY = Int

const val PM_ACTIVATION_POLICY_RESUME: Int = 0

const val PM_ACTIVATION_POLICY_RESUMESAMEPARAMS: Int = 1

const val PM_ACTIVATION_POLICY_REPLACE: Int = 2

const val PM_ACTIVATION_POLICY_REPLACESAMEPARAMS: Int = 3

const val PM_ACTIVATION_POLICY_MULTISESSION: Int = 4

const val PM_ACTIVATION_POLICY_REPLACE_IGNOREFOREGROUND: Int = 5

const val PM_ACTIVATION_POLICY_UNKNOWN: Int = 6

const val PM_ACTIVATION_POLICY_INVALID: Int = 7

typealias PM_APPLICATION_HUBTYPE = Int

const val PM_APPLICATION_HUBTYPE_NONMUSIC: Int = 0

const val PM_APPLICATION_HUBTYPE_MUSIC: Int = 1

const val PM_APPLICATION_HUBTYPE_INVALID: Int = 2

typealias PM_APPLICATION_INSTALL_TYPE = Int

const val PM_APPLICATION_INSTALL_NORMAL: Int = 0

const val PM_APPLICATION_INSTALL_IN_ROM: Int = 1

const val PM_APPLICATION_INSTALL_PA: Int = 2

const val PM_APPLICATION_INSTALL_DEBUG: Int = 3

const val PM_APPLICATION_INSTALL_ENTERPRISE: Int = 4

const val PM_APPLICATION_INSTALL_INVALID: Int = 5

typealias PM_APPLICATION_STATE = Int

const val PM_APPLICATION_STATE_MIN: Int = 0

const val PM_APPLICATION_STATE_INSTALLED: Int = 1

const val PM_APPLICATION_STATE_INSTALLING: Int = 2

const val PM_APPLICATION_STATE_UPDATING: Int = 3

const val PM_APPLICATION_STATE_UNINSTALLING: Int = 4

const val PM_APPLICATION_STATE_LICENSE_UPDATING: Int = 5

const val PM_APPLICATION_STATE_MOVING: Int = 6

const val PM_APPLICATION_STATE_DISABLED_SD_CARD: Int = 7

const val PM_APPLICATION_STATE_DISABLED_ENTERPRISE: Int = 8

const val PM_APPLICATION_STATE_DISABLED_BACKING_UP: Int = 9

const val PM_APPLICATION_STATE_DISABLED_MDIL_BINDING: Int = 10

const val PM_APPLICATION_STATE_MAX: Int = 10

const val PM_APPLICATION_STATE_INVALID: Int = 11

class PM_APPTASKTYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ProductID: GUID get() = memberAt(0L)
    var TaskType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias PM_APP_GENRE = Int

const val PM_APP_GENRE_GAMES: Int = 0

const val PM_APP_GENRE_OTHER: Int = 1

const val PM_APP_GENRE_INVALID: Int = 2

class PM_BSATASKID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ProductID: GUID get() = memberAt(0L)
    var TaskID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PM_BWTASKID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ProductID: GUID get() = memberAt(0L)
    var TaskID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias PM_ENUM_APP_FILTER = Int

const val PM_APP_FILTER_ALL: Int = 0

const val PM_APP_FILTER_VISIBLE: Int = 1

const val PM_APP_FILTER_GENRE: Int = 2

const val PM_APP_FILTER_NONGAMES: Int = 3

const val PM_APP_FILTER_HUBTYPE: Int = 4

const val PM_APP_FILTER_PINABLEONKIDZONE: Int = 5

const val PM_APP_FILTER_ALL_INCLUDE_MODERN: Int = 6

const val PM_APP_FILTER_FRAMEWORK: Int = 7

const val PM_APP_FILTER_MAX: Int = 8

typealias PM_ENUM_BSA_FILTER = Int

const val PM_ENUM_BSA_FILTER_ALL: Int = 26

const val PM_ENUM_BSA_FILTER_BY_TASKID: Int = 27

const val PM_ENUM_BSA_FILTER_BY_PRODUCTID: Int = 28

const val PM_ENUM_BSA_FILTER_BY_PERIODIC: Int = 29

const val PM_ENUM_BSA_FILTER_BY_ALL_LAUNCHONBOOT: Int = 30

const val PM_ENUM_BSA_FILTER_MAX: Int = 31

typealias PM_ENUM_BW_FILTER = Int

const val PM_ENUM_BW_FILTER_BOOTWORKER_ALL: Int = 31

const val PM_ENUM_BW_FILTER_BY_TASKID: Int = 32

const val PM_ENUM_BW_FILTER_MAX: Int = 33

typealias PM_ENUM_EXTENSION_FILTER = Int

const val PM_ENUM_EXTENSION_FILTER_BY_CONSUMER: Int = 17

const val PM_ENUM_EXTENSION_FILTER_APPCONNECT: Int = 17

const val PM_ENUM_EXTENSION_FILTER_PROTOCOL_ALL: Int = 18

const val PM_ENUM_EXTENSION_FILTER_FTASSOC_FILETYPE_ALL: Int = 19

const val PM_ENUM_EXTENSION_FILTER_FTASSOC_CONTENTTYPE_ALL: Int = 20

const val PM_ENUM_EXTENSION_FILTER_FTASSOC_APPLICATION_ALL: Int = 21

const val PM_ENUM_EXTENSION_FILTER_SHARETARGET_ALL: Int = 22

const val PM_ENUM_EXTENSION_FILTER_FILEOPENPICKER_ALL: Int = 23

const val PM_ENUM_EXTENSION_FILTER_FILESAVEPICKER_ALL: Int = 24

const val PM_ENUM_EXTENSION_FILTER_CACHEDFILEUPDATER_ALL: Int = 25

const val PM_ENUM_EXTENSION_FILTER_MAX: Int = 26

class PM_ENUM_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _FilterParameter_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        var Dummy: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var Genre: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var AppHubType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var HubType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var Tasktype: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val TaskProductID: GUID get() = memberAt(0L)
        val TileProductID: GUID get() = memberAt(0L)
        val AppTaskType: PM_APPTASKTYPE get() = memberAt(0L)
        val Consumer: PM_EXTENSIONCONSUMER get() = memberAt(0L)
        val BSATask: PM_BSATASKID get() = memberAt(0L)
        val BSAProductID: GUID get() = memberAt(0L)
        val BWTask: PM_BWTASKID get() = memberAt(0L)
        var ProtocolName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var FileType: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ContentType: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val AppSupportedFileExtPID: GUID get() = memberAt(0L)
        var ShareTargetFileType: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var FilterType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val FilterParameter: _FilterParameter_e__Union get() = memberAt(8L)
}

typealias PM_ENUM_TASK_FILTER = Int

const val PM_TASK_FILTER_APP_ALL: Int = 12

const val PM_TASK_FILTER_TASK_TYPE: Int = 13

const val PM_TASK_FILTER_DEHYD_SUPRESSING: Int = 14

const val PM_TASK_FILTER_APP_TASK_TYPE: Int = 15

const val PM_TASK_FILTER_BGEXECUTION: Int = 16

const val PM_TASK_FILTER_MAX: Int = 17

typealias PM_ENUM_TILE_FILTER = Int

const val PM_TILE_FILTER_APPLIST: Int = 8

const val PM_TILE_FILTER_PINNED: Int = 9

const val PM_TILE_FILTER_HUBTYPE: Int = 10

const val PM_TILE_FILTER_APP_ALL: Int = 11

const val PM_TILE_FILTER_MAX: Int = 12

class PM_EXTENSIONCONSUMER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ConsumerPID: GUID get() = memberAt(0L)
    var ExtensionID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PM_INSTALLINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val ProductID: GUID get() = memberAt(0L)
    var PackagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val InstanceID: GUID get() = memberAt(24L)
    var pbLicense: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbLicense: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var IsUninstallDisabled: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var DeploymentOptions: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val OfferID: GUID get() = memberAt(60L)
    var MarketplaceAppVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class PM_INVOCATIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var URIBaseOrAUMID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var URIFragmentOrArgs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PM_LIVETILE_RECURRENCE_TYPE = Int

const val PM_LIVETILE_RECURRENCE_TYPE_INSTANT: Int = 0

const val PM_LIVETILE_RECURRENCE_TYPE_ONETIME: Int = 1

const val PM_LIVETILE_RECURRENCE_TYPE_INTERVAL: Int = 2

const val PM_LIVETILE_RECURRENCE_TYPE_MAX: Int = 2

typealias PM_LOGO_SIZE = Int

const val PM_LOGO_SIZE_SMALL: Int = 0

const val PM_LOGO_SIZE_MEDIUM: Int = 1

const val PM_LOGO_SIZE_LARGE: Int = 2

const val PM_LOGO_SIZE_INVALID: Int = 3

class PM_STARTAPPBLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProductID: GUID get() = memberAt(4L)
    var AppTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var IconPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var IsUninstallable: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var AppInstallType: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    val InstanceID: GUID get() = memberAt(48L)
    var State: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var IsModern: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var IsModernLightUp: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var LightUpSupportMask: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
}

class PM_STARTTILEBLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProductID: GUID get() = memberAt(4L)
    var TileID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TemplateType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val HubPosition: CPointer<UIntVar> get() = arrayMemberAt(36L)
    var HubVisibilityBitmask: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var IsDefault: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
    var TileType: Int
        get() = memberAt<IntVar>(172L).value
        set(value) {
            memberAt<IntVar>(172L).value = value
        }
    var pbPropBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var cbPropBlob: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var IsRestoring: Int
        get() = memberAt<IntVar>(188L).value
        set(value) {
            memberAt<IntVar>(188L).value = value
        }
    var IsModern: Int
        get() = memberAt<IntVar>(192L).value
        set(value) {
            memberAt<IntVar>(192L).value = value
        }
    val InvocationInfo: PM_INVOCATIONINFO get() = memberAt(200L)
}

typealias PM_STARTTILE_TYPE = Int

const val PM_STARTTILE_TYPE_PRIMARY: Int = 1

const val PM_STARTTILE_TYPE_SECONDARY: Int = 2

const val PM_STARTTILE_TYPE_APPLIST: Int = 3

const val PM_STARTTILE_TYPE_APPLISTPRIMARY: Int = 4

const val PM_STARTTILE_TYPE_INVALID: Int = 5

typealias PM_TASK_TRANSITION = Int

const val PM_TASK_TRANSITION_DEFAULT: Int = 0

const val PM_TASK_TRANSITION_NONE: Int = 1

const val PM_TASK_TRANSITION_TURNSTILE: Int = 2

const val PM_TASK_TRANSITION_SLIDE: Int = 3

const val PM_TASK_TRANSITION_SWIVEL: Int = 4

const val PM_TASK_TRANSITION_READERBOARD: Int = 5

const val PM_TASK_TRANSITION_CUSTOM: Int = 6

const val PM_TASK_TRANSITION_INVALID: Int = 7

typealias PM_TASK_TYPE = Int

const val PM_TASK_TYPE_NORMAL: Int = 0

const val PM_TASK_TYPE_DEFAULT: Int = 1

const val PM_TASK_TYPE_SETTINGS: Int = 2

const val PM_TASK_TYPE_BACKGROUNDSERVICEAGENT: Int = 3

const val PM_TASK_TYPE_BACKGROUNDWORKER: Int = 4

const val PM_TASK_TYPE_INVALID: Int = 5

typealias PM_TILE_HUBTYPE = Int

const val PM_TILE_HUBTYPE_MUSIC: Int = 1

const val PM_TILE_HUBTYPE_MOSETTINGS: Int = 268435456

const val PM_TILE_HUBTYPE_GAMES: Int = 536870912

const val PM_TILE_HUBTYPE_APPLIST: Int = 1073741824

const val PM_TILE_HUBTYPE_STARTMENU: Int = -2147483648

const val PM_TILE_HUBTYPE_LOCKSCREEN: Int = 16777216

const val PM_TILE_HUBTYPE_KIDZONE: Int = 33554432

const val PM_TILE_HUBTYPE_CACHED: Int = 67108864

const val PM_TILE_HUBTYPE_INVALID: Int = 67108865

typealias PM_TILE_SIZE = Int

const val PM_TILE_SIZE_SMALL: Int = 0

const val PM_TILE_SIZE_MEDIUM: Int = 1

const val PM_TILE_SIZE_LARGE: Int = 2

const val PM_TILE_SIZE_SQUARE310X310: Int = 3

const val PM_TILE_SIZE_TALL150X310: Int = 4

const val PM_TILE_SIZE_INVALID: Int = 5

class PM_UPDATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val ProductID: GUID get() = memberAt(0L)
    var PackagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val InstanceID: GUID get() = memberAt(24L)
    var pbLicense: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbLicense: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MarketplaceAppVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var DeploymentOptions: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class PM_UPDATEINFO_LEGACY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val ProductID: GUID get() = memberAt(0L)
    var PackagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val InstanceID: GUID get() = memberAt(24L)
    var pbLicense: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbLicense: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MarketplaceAppVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class PROTECTED_FILE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    val FileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var FileNumber: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
}

typealias QUERYASMINFO_FLAGS = UInt

const val QUERYASMINFO_FLAG_VALIDATE: UInt = 0x1u

typealias REINSTALLMODE = Int

const val REINSTALLMODE_REPAIR: Int = 1

const val REINSTALLMODE_FILEMISSING: Int = 2

const val REINSTALLMODE_FILEOLDERVERSION: Int = 4

const val REINSTALLMODE_FILEEQUALVERSION: Int = 8

const val REINSTALLMODE_FILEEXACT: Int = 16

const val REINSTALLMODE_FILEVERIFY: Int = 32

const val REINSTALLMODE_FILEREPLACE: Int = 64

const val REINSTALLMODE_MACHINEDATA: Int = 128

const val REINSTALLMODE_USERDATA: Int = 256

const val REINSTALLMODE_SHORTCUT: Int = 512

const val REINSTALLMODE_PACKAGE: Int = 1024

typealias RESULTTYPES = Int

const val ieUnknown: Int = 0

const val ieError: Int = 1

const val ieWarning: Int = 2

const val ieInfo: Int = 3

typealias SCRIPTFLAGS = Int

const val SCRIPTFLAGS_CACHEINFO: Int = 1

const val SCRIPTFLAGS_SHORTCUTS: Int = 4

const val SCRIPTFLAGS_MACHINEASSIGN: Int = 8

const val SCRIPTFLAGS_REGDATA_CNFGINFO: Int = 32

const val SCRIPTFLAGS_VALIDATE_TRANSFORMS_LIST: Int = 64

const val SCRIPTFLAGS_REGDATA_CLASSINFO: Int = 128

const val SCRIPTFLAGS_REGDATA_EXTENSIONINFO: Int = 256

const val SCRIPTFLAGS_REGDATA_APPINFO: Int = 384

const val SCRIPTFLAGS_REGDATA: Int = 416

typealias STATUSTYPES = Int

const val ieStatusGetCUB: Int = 0

const val ieStatusICECount: Int = 1

const val ieStatusMerge: Int = 2

const val ieStatusSummaryInfo: Int = 3

const val ieStatusCreateEngine: Int = 4

const val ieStatusStarting: Int = 5

const val ieStatusRunICE: Int = 6

const val ieStatusShutdown: Int = 7

const val ieStatusSuccess: Int = 8

const val ieStatusFail: Int = 9

const val ieStatusCancel: Int = 10

typealias TILE_TEMPLATE_TYPE = Int

const val TILE_TEMPLATE_INVALID: Int = 0

const val TILE_TEMPLATE_FLIP: Int = 5

const val TILE_TEMPLATE_DEEPLINK: Int = 13

const val TILE_TEMPLATE_CYCLE: Int = 14

const val TILE_TEMPLATE_METROCOUNT: Int = 1

const val TILE_TEMPLATE_AGILESTORE: Int = 2

const val TILE_TEMPLATE_GAMES: Int = 3

const val TILE_TEMPLATE_CALENDAR: Int = 4

const val TILE_TEMPLATE_MUSICVIDEO: Int = 7

const val TILE_TEMPLATE_PEOPLE: Int = 10

const val TILE_TEMPLATE_CONTACT: Int = 11

const val TILE_TEMPLATE_GROUP: Int = 12

const val TILE_TEMPLATE_DEFAULT: Int = 15

const val TILE_TEMPLATE_BADGE: Int = 16

const val TILE_TEMPLATE_BLOCK: Int = 17

const val TILE_TEMPLATE_TEXT01: Int = 18

const val TILE_TEMPLATE_TEXT02: Int = 19

const val TILE_TEMPLATE_TEXT03: Int = 20

const val TILE_TEMPLATE_TEXT04: Int = 21

const val TILE_TEMPLATE_TEXT05: Int = 22

const val TILE_TEMPLATE_TEXT06: Int = 23

const val TILE_TEMPLATE_TEXT07: Int = 24

const val TILE_TEMPLATE_TEXT08: Int = 25

const val TILE_TEMPLATE_TEXT09: Int = 26

const val TILE_TEMPLATE_TEXT10: Int = 27

const val TILE_TEMPLATE_TEXT11: Int = 28

const val TILE_TEMPLATE_IMAGE: Int = 29

const val TILE_TEMPLATE_IMAGECOLLECTION: Int = 30

const val TILE_TEMPLATE_IMAGEANDTEXT01: Int = 31

const val TILE_TEMPLATE_IMAGEANDTEXT02: Int = 32

const val TILE_TEMPLATE_BLOCKANDTEXT01: Int = 33

const val TILE_TEMPLATE_BLOCKANDTEXT02: Int = 34

const val TILE_TEMPLATE_PEEKIMAGEANDTEXT01: Int = 35

const val TILE_TEMPLATE_PEEKIMAGEANDTEXT02: Int = 36

const val TILE_TEMPLATE_PEEKIMAGEANDTEXT03: Int = 37

const val TILE_TEMPLATE_PEEKIMAGEANDTEXT04: Int = 38

const val TILE_TEMPLATE_PEEKIMAGE01: Int = 39

const val TILE_TEMPLATE_PEEKIMAGE02: Int = 40

const val TILE_TEMPLATE_PEEKIMAGE03: Int = 41

const val TILE_TEMPLATE_PEEKIMAGE04: Int = 42

const val TILE_TEMPLATE_PEEKIMAGE05: Int = 43

const val TILE_TEMPLATE_PEEKIMAGE06: Int = 44

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION01: Int = 45

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION02: Int = 46

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION03: Int = 47

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION04: Int = 48

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION05: Int = 49

const val TILE_TEMPLATE_PEEKIMAGECOLLECTION06: Int = 50

const val TILE_TEMPLATE_SMALLIMAGEANDTEXT01: Int = 51

const val TILE_TEMPLATE_SMALLIMAGEANDTEXT02: Int = 52

const val TILE_TEMPLATE_SMALLIMAGEANDTEXT03: Int = 53

const val TILE_TEMPLATE_SMALLIMAGEANDTEXT04: Int = 54

const val TILE_TEMPLATE_SMALLIMAGEANDTEXT05: Int = 55

const val TILE_TEMPLATE_METROCOUNTQUEUE: Int = 56

const val TILE_TEMPLATE_SEARCH: Int = 57

const val TILE_TEMPLATE_TILEFLYOUT01: Int = 58

const val TILE_TEMPLATE_FOLDER: Int = 59

const val TILE_TEMPLATE_ALL: Int = 100

typealias USERINFOSTATE = Int

const val USERINFOSTATE_MOREDATA: Int = -3

const val USERINFOSTATE_INVALIDARG: Int = -2

const val USERINFOSTATE_UNKNOWN: Int = -1

const val USERINFOSTATE_ABSENT: Int = 0

const val USERINFOSTATE_PRESENT: Int = 1

typealias msidbAssemblyAttributes = Int

const val msidbAssemblyAttributesURT: Int = 0

const val msidbAssemblyAttributesWin32: Int = 1

typealias msidbClassAttributes = Int

const val msidbClassAttributesRelativePath: Int = 1

typealias msidbComponentAttributes = Int

const val msidbComponentAttributesLocalOnly: Int = 0

const val msidbComponentAttributesSourceOnly: Int = 1

const val msidbComponentAttributesOptional: Int = 2

const val msidbComponentAttributesRegistryKeyPath: Int = 4

const val msidbComponentAttributesSharedDllRefCount: Int = 8

const val msidbComponentAttributesPermanent: Int = 16

const val msidbComponentAttributesODBCDataSource: Int = 32

const val msidbComponentAttributesTransitive: Int = 64

const val msidbComponentAttributesNeverOverwrite: Int = 128

const val msidbComponentAttributes64bit: Int = 256

const val msidbComponentAttributesDisableRegistryReflection: Int = 512

const val msidbComponentAttributesUninstallOnSupersedence: Int = 1024

const val msidbComponentAttributesShared: Int = 2048

typealias msidbControlAttributes = Int

const val msidbControlAttributesVisible: Int = 1

const val msidbControlAttributesEnabled: Int = 2

const val msidbControlAttributesSunken: Int = 4

const val msidbControlAttributesIndirect: Int = 8

const val msidbControlAttributesInteger: Int = 16

const val msidbControlAttributesRTLRO: Int = 32

const val msidbControlAttributesRightAligned: Int = 64

const val msidbControlAttributesLeftScroll: Int = 128

const val msidbControlAttributesBiDi: Int = 224

const val msidbControlAttributesTransparent: Int = 65536

const val msidbControlAttributesNoPrefix: Int = 131072

const val msidbControlAttributesNoWrap: Int = 262144

const val msidbControlAttributesFormatSize: Int = 524288

const val msidbControlAttributesUsersLanguage: Int = 1048576

const val msidbControlAttributesMultiline: Int = 65536

const val msidbControlAttributesPasswordInput: Int = 2097152

const val msidbControlAttributesProgress95: Int = 65536

const val msidbControlAttributesRemovableVolume: Int = 65536

const val msidbControlAttributesFixedVolume: Int = 131072

const val msidbControlAttributesRemoteVolume: Int = 262144

const val msidbControlAttributesCDROMVolume: Int = 524288

const val msidbControlAttributesRAMDiskVolume: Int = 1048576

const val msidbControlAttributesFloppyVolume: Int = 2097152

const val msidbControlShowRollbackCost: Int = 4194304

const val msidbControlAttributesSorted: Int = 65536

const val msidbControlAttributesComboList: Int = 131072

const val msidbControlAttributesImageHandle: Int = 65536

const val msidbControlAttributesPushLike: Int = 131072

const val msidbControlAttributesBitmap: Int = 262144

const val msidbControlAttributesIcon: Int = 524288

const val msidbControlAttributesFixedSize: Int = 1048576

const val msidbControlAttributesIconSize16: Int = 2097152

const val msidbControlAttributesIconSize32: Int = 4194304

const val msidbControlAttributesIconSize48: Int = 6291456

const val msidbControlAttributesElevationShield: Int = 8388608

const val msidbControlAttributesHasBorder: Int = 16777216

typealias msidbCustomActionType = Int

const val msidbCustomActionTypeDll: Int = 1

const val msidbCustomActionTypeExe: Int = 2

const val msidbCustomActionTypeTextData: Int = 3

const val msidbCustomActionTypeJScript: Int = 5

const val msidbCustomActionTypeVBScript: Int = 6

const val msidbCustomActionTypeInstall: Int = 7

const val msidbCustomActionTypeBinaryData: Int = 0

const val msidbCustomActionTypeSourceFile: Int = 16

const val msidbCustomActionTypeDirectory: Int = 32

const val msidbCustomActionTypeProperty: Int = 48

const val msidbCustomActionTypeContinue: Int = 64

const val msidbCustomActionTypeAsync: Int = 128

const val msidbCustomActionTypeFirstSequence: Int = 256

const val msidbCustomActionTypeOncePerProcess: Int = 512

const val msidbCustomActionTypeClientRepeat: Int = 768

const val msidbCustomActionTypeInScript: Int = 1024

const val msidbCustomActionTypeRollback: Int = 256

const val msidbCustomActionTypeCommit: Int = 512

const val msidbCustomActionTypeNoImpersonate: Int = 2048

const val msidbCustomActionTypeTSAware: Int = 16384

const val msidbCustomActionType64BitScript: Int = 4096

const val msidbCustomActionTypeHideTarget: Int = 8192

const val msidbCustomActionTypePatchUninstall: Int = 32768

typealias msidbDialogAttributes = Int

const val msidbDialogAttributesVisible: Int = 1

const val msidbDialogAttributesModal: Int = 2

const val msidbDialogAttributesMinimize: Int = 4

const val msidbDialogAttributesSysModal: Int = 8

const val msidbDialogAttributesKeepModeless: Int = 16

const val msidbDialogAttributesTrackDiskSpace: Int = 32

const val msidbDialogAttributesUseCustomPalette: Int = 64

const val msidbDialogAttributesRTLRO: Int = 128

const val msidbDialogAttributesRightAligned: Int = 256

const val msidbDialogAttributesLeftScroll: Int = 512

const val msidbDialogAttributesBiDi: Int = 896

const val msidbDialogAttributesError: Int = 65536

typealias msidbEmbeddedUIAttributes = Int

const val msidbEmbeddedUI: Int = 1

const val msidbEmbeddedHandlesBasic: Int = 2

typealias msidbFeatureAttributes = Int

const val msidbFeatureAttributesFavorLocal: Int = 0

const val msidbFeatureAttributesFavorSource: Int = 1

const val msidbFeatureAttributesFollowParent: Int = 2

const val msidbFeatureAttributesFavorAdvertise: Int = 4

const val msidbFeatureAttributesDisallowAdvertise: Int = 8

const val msidbFeatureAttributesUIDisallowAbsent: Int = 16

const val msidbFeatureAttributesNoUnsupportedAdvertise: Int = 32

typealias msidbFileAttributes = Int

const val msidbFileAttributesReadOnly: Int = 1

const val msidbFileAttributesHidden: Int = 2

const val msidbFileAttributesSystem: Int = 4

const val msidbFileAttributesReserved0: Int = 8

const val msidbFileAttributesIsolatedComp: Int = 16

const val msidbFileAttributesReserved1: Int = 64

const val msidbFileAttributesReserved2: Int = 128

const val msidbFileAttributesReserved3: Int = 256

const val msidbFileAttributesVital: Int = 512

const val msidbFileAttributesChecksum: Int = 1024

const val msidbFileAttributesPatchAdded: Int = 4096

const val msidbFileAttributesNoncompressed: Int = 8192

const val msidbFileAttributesCompressed: Int = 16384

const val msidbFileAttributesReserved4: Int = 32768

typealias msidbIniFileAction = Int

const val msidbIniFileActionAddLine: Int = 0

const val msidbIniFileActionCreateLine: Int = 1

const val msidbIniFileActionRemoveLine: Int = 2

const val msidbIniFileActionAddTag: Int = 3

const val msidbIniFileActionRemoveTag: Int = 4

typealias msidbLocatorType = Int

const val msidbLocatorTypeDirectory: Int = 0

const val msidbLocatorTypeFileName: Int = 1

const val msidbLocatorTypeRawValue: Int = 2

const val msidbLocatorType64bit: Int = 16

typealias msidbMoveFileOptions = Int

const val msidbMoveFileOptionsMove: Int = 1

typealias msidbODBCDataSourceRegistration = Int

const val msidbODBCDataSourceRegistrationPerMachine: Int = 0

const val msidbODBCDataSourceRegistrationPerUser: Int = 1

typealias msidbPatchAttributes = Int

const val msidbPatchAttributesNonVital: Int = 1

typealias msidbRegistryRoot = Int

const val msidbRegistryRootClassesRoot: Int = 0

const val msidbRegistryRootCurrentUser: Int = 1

const val msidbRegistryRootLocalMachine: Int = 2

const val msidbRegistryRootUsers: Int = 3

typealias msidbRemoveFileInstallMode = Int

const val msidbRemoveFileInstallModeOnInstall: Int = 1

const val msidbRemoveFileInstallModeOnRemove: Int = 2

const val msidbRemoveFileInstallModeOnBoth: Int = 3

typealias msidbServiceConfigEvent = Int

const val msidbServiceConfigEventInstall: Int = 1

const val msidbServiceConfigEventUninstall: Int = 2

const val msidbServiceConfigEventReinstall: Int = 4

typealias msidbServiceControlEvent = Int

const val msidbServiceControlEventStart: Int = 1

const val msidbServiceControlEventStop: Int = 2

const val msidbServiceControlEventDelete: Int = 8

const val msidbServiceControlEventUninstallStart: Int = 16

const val msidbServiceControlEventUninstallStop: Int = 32

const val msidbServiceControlEventUninstallDelete: Int = 128

typealias msidbServiceInstallErrorControl = Int

const val msidbServiceInstallErrorControlVital: Int = 32768

typealias msidbSumInfoSourceType = Int

const val msidbSumInfoSourceTypeSFN: Int = 1

const val msidbSumInfoSourceTypeCompressed: Int = 2

const val msidbSumInfoSourceTypeAdminImage: Int = 4

const val msidbSumInfoSourceTypeLUAPackage: Int = 8

typealias msidbTextStyleStyleBits = Int

const val msidbTextStyleStyleBitsBold: Int = 1

const val msidbTextStyleStyleBitsItalic: Int = 2

const val msidbTextStyleStyleBitsUnderline: Int = 4

const val msidbTextStyleStyleBitsStrike: Int = 8

typealias msidbUpgradeAttributes = Int

const val msidbUpgradeAttributesMigrateFeatures: Int = 1

const val msidbUpgradeAttributesOnlyDetect: Int = 2

const val msidbUpgradeAttributesIgnoreRemoveFailure: Int = 4

const val msidbUpgradeAttributesVersionMinInclusive: Int = 256

const val msidbUpgradeAttributesVersionMaxInclusive: Int = 512

const val msidbUpgradeAttributesLanguagesExclusive: Int = 1024

typealias msifiFastInstallBits = Int

const val msifiFastInstallNoSR: Int = 1

const val msifiFastInstallQuickCosting: Int = 2

const val msifiFastInstallLessPrgMsg: Int = 4

typealias msirbRebootReason = Int

const val msirbRebootUndeterminedReason: Int = 0

const val msirbRebootInUseFilesReason: Int = 1

const val msirbRebootScheduleRebootReason: Int = 2

const val msirbRebootForceRebootReason: Int = 3

const val msirbRebootCustomActionReason: Int = 4

typealias msirbRebootType = Int

const val msirbRebootImmediate: Int = 1

const val msirbRebootDeferred: Int = 2

typealias msmErrorType = Int

const val msmErrorLanguageUnsupported: Int = 1

const val msmErrorLanguageFailed: Int = 2

const val msmErrorExclusion: Int = 3

const val msmErrorTableMerge: Int = 4

const val msmErrorResequenceMerge: Int = 5

const val msmErrorFileCreate: Int = 6

const val msmErrorDirCreate: Int = 7

const val msmErrorFeatureRequired: Int = 8

