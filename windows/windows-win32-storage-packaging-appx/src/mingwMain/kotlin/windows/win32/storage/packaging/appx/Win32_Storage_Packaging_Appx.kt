@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.packaging.appx

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(73)

typealias APPX_BUNDLE_FOOTPRINT_FILE_TYPE = Int

const val APPX_BUNDLE_FOOTPRINT_FILE_TYPE_FIRST: Int = 0

const val APPX_BUNDLE_FOOTPRINT_FILE_TYPE_MANIFEST: Int = 0

const val APPX_BUNDLE_FOOTPRINT_FILE_TYPE_BLOCKMAP: Int = 1

const val APPX_BUNDLE_FOOTPRINT_FILE_TYPE_SIGNATURE: Int = 2

const val APPX_BUNDLE_FOOTPRINT_FILE_TYPE_LAST: Int = 2

typealias APPX_BUNDLE_PAYLOAD_PACKAGE_TYPE = Int

const val APPX_BUNDLE_PAYLOAD_PACKAGE_TYPE_APPLICATION: Int = 0

const val APPX_BUNDLE_PAYLOAD_PACKAGE_TYPE_RESOURCE: Int = 1

typealias APPX_CAPABILITIES = Int

const val APPX_CAPABILITY_INTERNET_CLIENT: Int = 1

const val APPX_CAPABILITY_INTERNET_CLIENT_SERVER: Int = 2

const val APPX_CAPABILITY_PRIVATE_NETWORK_CLIENT_SERVER: Int = 4

const val APPX_CAPABILITY_DOCUMENTS_LIBRARY: Int = 8

const val APPX_CAPABILITY_PICTURES_LIBRARY: Int = 16

const val APPX_CAPABILITY_VIDEOS_LIBRARY: Int = 32

const val APPX_CAPABILITY_MUSIC_LIBRARY: Int = 64

const val APPX_CAPABILITY_ENTERPRISE_AUTHENTICATION: Int = 128

const val APPX_CAPABILITY_SHARED_USER_CERTIFICATES: Int = 256

const val APPX_CAPABILITY_REMOVABLE_STORAGE: Int = 512

const val APPX_CAPABILITY_APPOINTMENTS: Int = 1024

const val APPX_CAPABILITY_CONTACTS: Int = 2048

typealias APPX_CAPABILITY_CLASS_TYPE = Int

const val APPX_CAPABILITY_CLASS_DEFAULT: Int = 0

const val APPX_CAPABILITY_CLASS_GENERAL: Int = 1

const val APPX_CAPABILITY_CLASS_RESTRICTED: Int = 2

const val APPX_CAPABILITY_CLASS_WINDOWS: Int = 4

const val APPX_CAPABILITY_CLASS_ALL: Int = 7

const val APPX_CAPABILITY_CLASS_CUSTOM: Int = 8

typealias APPX_COMPRESSION_OPTION = Int

const val APPX_COMPRESSION_OPTION_NONE: Int = 0

const val APPX_COMPRESSION_OPTION_NORMAL: Int = 1

const val APPX_COMPRESSION_OPTION_MAXIMUM: Int = 2

const val APPX_COMPRESSION_OPTION_FAST: Int = 3

const val APPX_COMPRESSION_OPTION_SUPERFAST: Int = 4

class APPX_ENCRYPTED_EXEMPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var plainTextFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias APPX_ENCRYPTED_PACKAGE_OPTIONS = Int

const val APPX_ENCRYPTED_PACKAGE_OPTION_NONE: Int = 0

const val APPX_ENCRYPTED_PACKAGE_OPTION_DIFFUSION: Int = 1

const val APPX_ENCRYPTED_PACKAGE_OPTION_PAGE_HASHING: Int = 2

class APPX_ENCRYPTED_PACKAGE_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var keyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var encryptionAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var useDiffusion: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var blockMapHashAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class APPX_ENCRYPTED_PACKAGE_SETTINGS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var keyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var encryptionAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var blockMapHashAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var options: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias APPX_FOOTPRINT_FILE_TYPE = Int

const val APPX_FOOTPRINT_FILE_TYPE_MANIFEST: Int = 0

const val APPX_FOOTPRINT_FILE_TYPE_BLOCKMAP: Int = 1

const val APPX_FOOTPRINT_FILE_TYPE_SIGNATURE: Int = 2

const val APPX_FOOTPRINT_FILE_TYPE_CODEINTEGRITY: Int = 3

const val APPX_FOOTPRINT_FILE_TYPE_CONTENTGROUPMAP: Int = 4

class APPX_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var keyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var keyIdLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var keyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias APPX_PACKAGE_ARCHITECTURE = Int

const val APPX_PACKAGE_ARCHITECTURE_X86: Int = 0

const val APPX_PACKAGE_ARCHITECTURE_ARM: Int = 5

const val APPX_PACKAGE_ARCHITECTURE_X64: Int = 9

const val APPX_PACKAGE_ARCHITECTURE_NEUTRAL: Int = 11

const val APPX_PACKAGE_ARCHITECTURE_ARM64: Int = 12

typealias APPX_PACKAGE_ARCHITECTURE2 = Int

const val APPX_PACKAGE_ARCHITECTURE2_X86: Int = 0

const val APPX_PACKAGE_ARCHITECTURE2_ARM: Int = 5

const val APPX_PACKAGE_ARCHITECTURE2_X64: Int = 9

const val APPX_PACKAGE_ARCHITECTURE2_NEUTRAL: Int = 11

const val APPX_PACKAGE_ARCHITECTURE2_ARM64: Int = 12

const val APPX_PACKAGE_ARCHITECTURE2_X86_ON_ARM64: Int = 14

const val APPX_PACKAGE_ARCHITECTURE2_UNKNOWN: Int = 65535

typealias APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_MANIFEST_OPTIONS = Int

const val APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_MANIFEST_OPTION_NONE: Int = 0

const val APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_MANIFEST_OPTION_SKIP_VALIDATION: Int = 1

const val APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_MANIFEST_OPTION_LOCALIZED: Int = 2

typealias APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_OPTION = Int

const val APPX_PACKAGE_EDITOR_UPDATE_PACKAGE_OPTION_APPEND_DELTA: Int = 0

class APPX_PACKAGE_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var forceZip32: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hashMethod: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class APPX_PACKAGE_WRITER_PAYLOAD_STREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var inputStream: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var contentType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var compressionOption: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias APPX_PACKAGING_CONTEXT_CHANGE_TYPE = Int

const val APPX_PACKAGING_CONTEXT_CHANGE_TYPE_START: Int = 0

const val APPX_PACKAGING_CONTEXT_CHANGE_TYPE_CHANGE: Int = 1

const val APPX_PACKAGING_CONTEXT_CHANGE_TYPE_DETAILS: Int = 2

const val APPX_PACKAGING_CONTEXT_CHANGE_TYPE_END: Int = 3

typealias AddPackageDependencyOptions = Int

const val AddPackageDependencyOptions_None: Int = 0

const val AddPackageDependencyOptions_PrependIfRankCollision: Int = 1

typealias AddPackageDependencyOptions2 = Int

const val AddPackageDependencyOptions2_None: Int = 0

const val AddPackageDependencyOptions2_PrependIfRankCollision: Int = 1

const val AddPackageDependencyOptions2_SpecifiedPackageFamilyOnly: Int = 2

const val PACKAGE_FULL_NAME_MIN_LENGTH: UInt = 0x1eu

const val PACKAGE_FULL_NAME_MAX_LENGTH: UInt = 0x7fu

const val PACKAGE_FAMILY_NAME_MIN_LENGTH: UInt = 0x11u

const val PACKAGE_FAMILY_NAME_MAX_LENGTH: UInt = 0x40u

const val PACKAGE_GRAPH_MAX_SIZE: UInt = 0x281u

const val APPLICATION_USER_MODEL_ID_MIN_LENGTH: UInt = 0x14u

const val APPLICATION_USER_MODEL_ID_MAX_LENGTH: UInt = 0x82u

const val PACKAGE_PROPERTY_FRAMEWORK: UInt = 0x1u

const val PACKAGE_PROPERTY_RESOURCE: UInt = 0x2u

const val PACKAGE_PROPERTY_BUNDLE: UInt = 0x4u

const val PACKAGE_PROPERTY_OPTIONAL: UInt = 0x8u

const val PACKAGE_FILTER_HEAD: UInt = 0x10u

const val PACKAGE_FILTER_DIRECT: UInt = 0x20u

const val PACKAGE_FILTER_RESOURCE: UInt = 0x40u

const val PACKAGE_FILTER_BUNDLE: UInt = 0x80u

const val PACKAGE_INFORMATION_BASIC: UInt = 0x0u

const val PACKAGE_INFORMATION_FULL: UInt = 0x100u

const val PACKAGE_PROPERTY_DEVELOPMENT_MODE: UInt = 0x10000u

const val PACKAGE_FILTER_OPTIONAL: UInt = 0x20000u

const val PACKAGE_PROPERTY_IS_IN_RELATED_SET: UInt = 0x40000u

const val PACKAGE_FILTER_IS_IN_RELATED_SET: UInt = 0x40000u

const val PACKAGE_PROPERTY_STATIC: UInt = 0x80000u

const val PACKAGE_FILTER_STATIC: UInt = 0x80000u

const val PACKAGE_PROPERTY_DYNAMIC: UInt = 0x100000u

const val PACKAGE_FILTER_DYNAMIC: UInt = 0x100000u

const val PACKAGE_PROPERTY_HOSTRUNTIME: UInt = 0x200000u

const val PACKAGE_FILTER_HOSTRUNTIME: UInt = 0x200000u

const val PACKAGE_FILTER_ALL_LOADED: UInt = 0x0u

const val PACKAGE_DEPENDENCY_RANK_DEFAULT: UInt = 0x0u

const val PACKAGE_ARCHITECTURE_MIN_LENGTH: UInt = 0x3u

const val PACKAGE_ARCHITECTURE_MAX_LENGTH: UInt = 0x7u

const val PACKAGE_VERSION_MIN_LENGTH: UInt = 0x7u

const val PACKAGE_VERSION_MAX_LENGTH: UInt = 0x17u

const val PACKAGE_NAME_MIN_LENGTH: UInt = 0x3u

const val PACKAGE_NAME_MAX_LENGTH: UInt = 0x32u

const val PACKAGE_PUBLISHER_MIN_LENGTH: UInt = 0x3u

const val PACKAGE_PUBLISHER_MAX_LENGTH: UInt = 0x2000u

const val PACKAGE_PUBLISHERID_MIN_LENGTH: UInt = 0xdu

const val PACKAGE_PUBLISHERID_MAX_LENGTH: UInt = 0xdu

const val PACKAGE_RESOURCEID_MIN_LENGTH: UInt = 0x0u

const val PACKAGE_RESOURCEID_MAX_LENGTH: UInt = 0x1eu

const val PACKAGE_MIN_DEPENDENCIES: UInt = 0x0u

const val PACKAGE_MAX_DEPENDENCIES: UInt = 0x80u

const val PACKAGE_FAMILY_MIN_RESOURCE_PACKAGES: UInt = 0x0u

const val PACKAGE_FAMILY_MAX_RESOURCE_PACKAGES: UInt = 0x200u

const val PACKAGE_GRAPH_MIN_SIZE: UInt = 0x1u

const val PACKAGE_APPLICATIONS_MIN_COUNT: UInt = 0x0u

const val PACKAGE_APPLICATIONS_MAX_COUNT: UInt = 0x64u

const val PACKAGE_RELATIVE_APPLICATION_ID_MIN_LENGTH: UInt = 0x2u

const val PACKAGE_RELATIVE_APPLICATION_ID_MAX_LENGTH: UInt = 0x41u

fun GetCurrentPackageId(bufferLength: CPointer<*>?, buffer: CPointer<*>?): UInt = proc(procs, 0, "KERNEL32.dll", "GetCurrentPackageId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bufferLength), address(buffer)).toUInt()

fun GetCurrentPackageId(bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?): UInt = memScoped { GetCurrentPackageId(bufferLength?.getPointer(this), buffer?.getPointer(this)) }

fun GetCurrentPackageFullName(packageFullNameLength: CPointer<*>?, packageFullName: CPointer<*>?): UInt = proc(procs, 1, "KERNEL32.dll", "GetCurrentPackageFullName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFullNameLength), address(packageFullName)).toUInt()

fun GetCurrentPackageFullName(packageFullNameLength: CValuesRef<*>?, packageFullName: CValuesRef<*>?): UInt = memScoped { GetCurrentPackageFullName(packageFullNameLength?.getPointer(this), packageFullName?.getPointer(this)) }

fun GetCurrentPackageFamilyName(packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?): UInt = proc(procs, 2, "KERNEL32.dll", "GetCurrentPackageFamilyName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFamilyNameLength), address(packageFamilyName)).toUInt()

fun GetCurrentPackageFamilyName(packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?): UInt = memScoped { GetCurrentPackageFamilyName(packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this)) }

fun GetCurrentPackagePath(pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 3, "KERNEL32.dll", "GetCurrentPackagePath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pathLength), address(path)).toUInt()

fun GetCurrentPackagePath(pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetCurrentPackagePath(pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetPackageId(hProcess: CPointer<*>?, bufferLength: CPointer<*>?, buffer: CPointer<*>?): UInt = proc(procs, 4, "KERNEL32.dll", "GetPackageId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(bufferLength), address(buffer)).toUInt()

fun GetPackageId(hProcess: CValuesRef<*>?, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?): UInt = memScoped { GetPackageId(hProcess?.getPointer(this), bufferLength?.getPointer(this), buffer?.getPointer(this)) }

fun GetPackageFullName(hProcess: CPointer<*>?, packageFullNameLength: CPointer<*>?, packageFullName: CPointer<*>?): UInt = proc(procs, 5, "KERNEL32.dll", "GetPackageFullName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(packageFullNameLength), address(packageFullName)).toUInt()

fun GetPackageFullName(hProcess: CValuesRef<*>?, packageFullNameLength: CValuesRef<*>?, packageFullName: CValuesRef<*>?): UInt = memScoped { GetPackageFullName(hProcess?.getPointer(this), packageFullNameLength?.getPointer(this), packageFullName?.getPointer(this)) }

fun GetPackageFullNameFromToken(token: CPointer<*>?, packageFullNameLength: CPointer<*>?, packageFullName: CPointer<*>?): UInt = proc(procs, 6, "api-ms-win-appmodel-runtime-l1-1-1.dll", "GetPackageFullNameFromToken").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(token), address(packageFullNameLength), address(packageFullName)).toUInt()

fun GetPackageFullNameFromToken(token: CValuesRef<*>?, packageFullNameLength: CValuesRef<*>?, packageFullName: CValuesRef<*>?): UInt = memScoped { GetPackageFullNameFromToken(token?.getPointer(this), packageFullNameLength?.getPointer(this), packageFullName?.getPointer(this)) }

fun GetPackageFamilyName(hProcess: CPointer<*>?, packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?): UInt = proc(procs, 7, "KERNEL32.dll", "GetPackageFamilyName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(packageFamilyNameLength), address(packageFamilyName)).toUInt()

fun GetPackageFamilyName(hProcess: CValuesRef<*>?, packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?): UInt = memScoped { GetPackageFamilyName(hProcess?.getPointer(this), packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this)) }

fun GetPackageFamilyNameFromToken(token: CPointer<*>?, packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?): UInt = proc(procs, 8, "api-ms-win-appmodel-runtime-l1-1-1.dll", "GetPackageFamilyNameFromToken").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(token), address(packageFamilyNameLength), address(packageFamilyName)).toUInt()

fun GetPackageFamilyNameFromToken(token: CValuesRef<*>?, packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?): UInt = memScoped { GetPackageFamilyNameFromToken(token?.getPointer(this), packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this)) }

fun GetPackagePath(packageId: CPointer<*>?, reserved: UInt, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 9, "KERNEL32.dll", "GetPackagePath").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(packageId), reserved.toInt(), address(pathLength), address(path)).toUInt()

fun GetPackagePath(packageId: CValuesRef<*>?, reserved: UInt, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetPackagePath(packageId?.getPointer(this), reserved, pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetPackagePathByFullName(packageFullName: CPointer<*>?, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 10, "KERNEL32.dll", "GetPackagePathByFullName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageFullName), address(pathLength), address(path)).toUInt()

fun GetPackagePathByFullName(packageFullName: CValuesRef<*>?, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetPackagePathByFullName(packageFullName?.getPointer(this), pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetStagedPackagePathByFullName(packageFullName: CPointer<*>?, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 11, "KERNEL32.dll", "GetStagedPackagePathByFullName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageFullName), address(pathLength), address(path)).toUInt()

fun GetStagedPackagePathByFullName(packageFullName: CValuesRef<*>?, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetStagedPackagePathByFullName(packageFullName?.getPointer(this), pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetPackagePathByFullName2(packageFullName: CPointer<*>?, packagePathType: Int, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 12, "api-ms-win-appmodel-runtime-l1-1-3.dll", "GetPackagePathByFullName2").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(packageFullName), packagePathType, address(pathLength), address(path)).toUInt()

fun GetPackagePathByFullName2(packageFullName: CValuesRef<*>?, packagePathType: Int, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetPackagePathByFullName2(packageFullName?.getPointer(this), packagePathType, pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetStagedPackagePathByFullName2(packageFullName: CPointer<*>?, packagePathType: Int, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 13, "api-ms-win-appmodel-runtime-l1-1-3.dll", "GetStagedPackagePathByFullName2").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(packageFullName), packagePathType, address(pathLength), address(path)).toUInt()

fun GetStagedPackagePathByFullName2(packageFullName: CValuesRef<*>?, packagePathType: Int, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetStagedPackagePathByFullName2(packageFullName?.getPointer(this), packagePathType, pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetCurrentPackageInfo2(flags: UInt, packagePathType: Int, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 14, "api-ms-win-appmodel-runtime-l1-1-3.dll", "GetCurrentPackageInfo2").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), packagePathType, address(bufferLength), address(buffer), address(count)).toUInt()

fun GetCurrentPackageInfo2(flags: UInt, packagePathType: Int, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { GetCurrentPackageInfo2(flags, packagePathType, bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

fun GetCurrentPackagePath2(packagePathType: Int, pathLength: CPointer<*>?, path: CPointer<*>?): UInt = proc(procs, 15, "api-ms-win-appmodel-runtime-l1-1-3.dll", "GetCurrentPackagePath2").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(packagePathType, address(pathLength), address(path)).toUInt()

fun GetCurrentPackagePath2(packagePathType: Int, pathLength: CValuesRef<*>?, path: CValuesRef<*>?): UInt = memScoped { GetCurrentPackagePath2(packagePathType, pathLength?.getPointer(this), path?.getPointer(this)) }

fun GetCurrentApplicationUserModelId(applicationUserModelIdLength: CPointer<*>?, applicationUserModelId: CPointer<*>?): UInt = proc(procs, 16, "KERNEL32.dll", "GetCurrentApplicationUserModelId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(applicationUserModelIdLength), address(applicationUserModelId)).toUInt()

fun GetCurrentApplicationUserModelId(applicationUserModelIdLength: CValuesRef<*>?, applicationUserModelId: CValuesRef<*>?): UInt = memScoped { GetCurrentApplicationUserModelId(applicationUserModelIdLength?.getPointer(this), applicationUserModelId?.getPointer(this)) }

fun GetApplicationUserModelId(hProcess: CPointer<*>?, applicationUserModelIdLength: CPointer<*>?, applicationUserModelId: CPointer<*>?): UInt = proc(procs, 17, "KERNEL32.dll", "GetApplicationUserModelId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(applicationUserModelIdLength), address(applicationUserModelId)).toUInt()

fun GetApplicationUserModelId(hProcess: CValuesRef<*>?, applicationUserModelIdLength: CValuesRef<*>?, applicationUserModelId: CValuesRef<*>?): UInt = memScoped { GetApplicationUserModelId(hProcess?.getPointer(this), applicationUserModelIdLength?.getPointer(this), applicationUserModelId?.getPointer(this)) }

fun GetApplicationUserModelIdFromToken(token: CPointer<*>?, applicationUserModelIdLength: CPointer<*>?, applicationUserModelId: CPointer<*>?): UInt = proc(procs, 18, "api-ms-win-appmodel-runtime-l1-1-1.dll", "GetApplicationUserModelIdFromToken").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(token), address(applicationUserModelIdLength), address(applicationUserModelId)).toUInt()

fun GetApplicationUserModelIdFromToken(token: CValuesRef<*>?, applicationUserModelIdLength: CValuesRef<*>?, applicationUserModelId: CValuesRef<*>?): UInt = memScoped { GetApplicationUserModelIdFromToken(token?.getPointer(this), applicationUserModelIdLength?.getPointer(this), applicationUserModelId?.getPointer(this)) }

fun VerifyPackageFullName(packageFullName: CPointer<*>?): UInt = proc(procs, 19, "api-ms-win-appmodel-runtime-l1-1-1.dll", "VerifyPackageFullName").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageFullName)).toUInt()

fun VerifyPackageFullName(packageFullName: CValuesRef<*>?): UInt = memScoped { VerifyPackageFullName(packageFullName?.getPointer(this)) }

fun VerifyPackageFamilyName(packageFamilyName: CPointer<*>?): UInt = proc(procs, 20, "api-ms-win-appmodel-runtime-l1-1-1.dll", "VerifyPackageFamilyName").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageFamilyName)).toUInt()

fun VerifyPackageFamilyName(packageFamilyName: CValuesRef<*>?): UInt = memScoped { VerifyPackageFamilyName(packageFamilyName?.getPointer(this)) }

fun VerifyPackageId(packageId: CPointer<*>?): UInt = proc(procs, 21, "api-ms-win-appmodel-runtime-l1-1-1.dll", "VerifyPackageId").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageId)).toUInt()

fun VerifyPackageId(packageId: CValuesRef<*>?): UInt = memScoped { VerifyPackageId(packageId?.getPointer(this)) }

fun VerifyApplicationUserModelId(applicationUserModelId: CPointer<*>?): UInt = proc(procs, 22, "api-ms-win-appmodel-runtime-l1-1-1.dll", "VerifyApplicationUserModelId").toCPointer<CFunction<(Long) -> Int>>()!!(address(applicationUserModelId)).toUInt()

fun VerifyApplicationUserModelId(applicationUserModelId: CValuesRef<*>?): UInt = memScoped { VerifyApplicationUserModelId(applicationUserModelId?.getPointer(this)) }

fun VerifyPackageRelativeApplicationId(packageRelativeApplicationId: CPointer<*>?): UInt = proc(procs, 23, "api-ms-win-appmodel-runtime-l1-1-1.dll", "VerifyPackageRelativeApplicationId").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageRelativeApplicationId)).toUInt()

fun VerifyPackageRelativeApplicationId(packageRelativeApplicationId: CValuesRef<*>?): UInt = memScoped { VerifyPackageRelativeApplicationId(packageRelativeApplicationId?.getPointer(this)) }

fun PackageIdFromFullName(packageFullName: CPointer<*>?, flags: UInt, bufferLength: CPointer<*>?, buffer: CPointer<*>?): UInt = proc(procs, 24, "KERNEL32.dll", "PackageIdFromFullName").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(packageFullName), flags.toInt(), address(bufferLength), address(buffer)).toUInt()

fun PackageIdFromFullName(packageFullName: CValuesRef<*>?, flags: UInt, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?): UInt = memScoped { PackageIdFromFullName(packageFullName?.getPointer(this), flags, bufferLength?.getPointer(this), buffer?.getPointer(this)) }

fun PackageFullNameFromId(packageId: CPointer<*>?, packageFullNameLength: CPointer<*>?, packageFullName: CPointer<*>?): UInt = proc(procs, 25, "KERNEL32.dll", "PackageFullNameFromId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageId), address(packageFullNameLength), address(packageFullName)).toUInt()

fun PackageFullNameFromId(packageId: CValuesRef<*>?, packageFullNameLength: CValuesRef<*>?, packageFullName: CValuesRef<*>?): UInt = memScoped { PackageFullNameFromId(packageId?.getPointer(this), packageFullNameLength?.getPointer(this), packageFullName?.getPointer(this)) }

fun PackageFamilyNameFromId(packageId: CPointer<*>?, packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?): UInt = proc(procs, 26, "KERNEL32.dll", "PackageFamilyNameFromId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageId), address(packageFamilyNameLength), address(packageFamilyName)).toUInt()

fun PackageFamilyNameFromId(packageId: CValuesRef<*>?, packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?): UInt = memScoped { PackageFamilyNameFromId(packageId?.getPointer(this), packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this)) }

fun PackageFamilyNameFromFullName(packageFullName: CPointer<*>?, packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?): UInt = proc(procs, 27, "KERNEL32.dll", "PackageFamilyNameFromFullName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageFullName), address(packageFamilyNameLength), address(packageFamilyName)).toUInt()

fun PackageFamilyNameFromFullName(packageFullName: CValuesRef<*>?, packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?): UInt = memScoped { PackageFamilyNameFromFullName(packageFullName?.getPointer(this), packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this)) }

fun PackageNameAndPublisherIdFromFamilyName(packageFamilyName: CPointer<*>?, packageNameLength: CPointer<*>?, packageName: CPointer<*>?, packagePublisherIdLength: CPointer<*>?, packagePublisherId: CPointer<*>?): UInt = proc(procs, 28, "KERNEL32.dll", "PackageNameAndPublisherIdFromFamilyName").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(packageFamilyName), address(packageNameLength), address(packageName), address(packagePublisherIdLength), address(packagePublisherId)).toUInt()

fun PackageNameAndPublisherIdFromFamilyName(packageFamilyName: CValuesRef<*>?, packageNameLength: CValuesRef<*>?, packageName: CValuesRef<*>?, packagePublisherIdLength: CValuesRef<*>?, packagePublisherId: CValuesRef<*>?): UInt = memScoped { PackageNameAndPublisherIdFromFamilyName(packageFamilyName?.getPointer(this), packageNameLength?.getPointer(this), packageName?.getPointer(this), packagePublisherIdLength?.getPointer(this), packagePublisherId?.getPointer(this)) }

fun FormatApplicationUserModelId(packageFamilyName: CPointer<*>?, packageRelativeApplicationId: CPointer<*>?, applicationUserModelIdLength: CPointer<*>?, applicationUserModelId: CPointer<*>?): UInt = proc(procs, 29, "KERNEL32.dll", "FormatApplicationUserModelId").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(packageFamilyName), address(packageRelativeApplicationId), address(applicationUserModelIdLength), address(applicationUserModelId)).toUInt()

fun FormatApplicationUserModelId(packageFamilyName: CValuesRef<*>?, packageRelativeApplicationId: CValuesRef<*>?, applicationUserModelIdLength: CValuesRef<*>?, applicationUserModelId: CValuesRef<*>?): UInt = memScoped { FormatApplicationUserModelId(packageFamilyName?.getPointer(this), packageRelativeApplicationId?.getPointer(this), applicationUserModelIdLength?.getPointer(this), applicationUserModelId?.getPointer(this)) }

fun ParseApplicationUserModelId(applicationUserModelId: CPointer<*>?, packageFamilyNameLength: CPointer<*>?, packageFamilyName: CPointer<*>?, packageRelativeApplicationIdLength: CPointer<*>?, packageRelativeApplicationId: CPointer<*>?): UInt = proc(procs, 30, "KERNEL32.dll", "ParseApplicationUserModelId").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(applicationUserModelId), address(packageFamilyNameLength), address(packageFamilyName), address(packageRelativeApplicationIdLength), address(packageRelativeApplicationId)).toUInt()

fun ParseApplicationUserModelId(applicationUserModelId: CValuesRef<*>?, packageFamilyNameLength: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?, packageRelativeApplicationIdLength: CValuesRef<*>?, packageRelativeApplicationId: CValuesRef<*>?): UInt = memScoped { ParseApplicationUserModelId(applicationUserModelId?.getPointer(this), packageFamilyNameLength?.getPointer(this), packageFamilyName?.getPointer(this), packageRelativeApplicationIdLength?.getPointer(this), packageRelativeApplicationId?.getPointer(this)) }

fun GetPackagesByPackageFamily(packageFamilyName: CPointer<*>?, count: CPointer<*>?, packageFullNames: CPointer<*>?, bufferLength: CPointer<*>?, buffer: CPointer<*>?): UInt = proc(procs, 31, "KERNEL32.dll", "GetPackagesByPackageFamily").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(packageFamilyName), address(count), address(packageFullNames), address(bufferLength), address(buffer)).toUInt()

fun GetPackagesByPackageFamily(packageFamilyName: CValuesRef<*>?, count: CValuesRef<*>?, packageFullNames: CValuesRef<*>?, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?): UInt = memScoped { GetPackagesByPackageFamily(packageFamilyName?.getPointer(this), count?.getPointer(this), packageFullNames?.getPointer(this), bufferLength?.getPointer(this), buffer?.getPointer(this)) }

fun FindPackagesByPackageFamily(packageFamilyName: CPointer<*>?, packageFilters: UInt, count: CPointer<*>?, packageFullNames: CPointer<*>?, bufferLength: CPointer<*>?, buffer: CPointer<*>?, packageProperties: CPointer<*>?): UInt = proc(procs, 32, "KERNEL32.dll", "FindPackagesByPackageFamily").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(packageFamilyName), packageFilters.toInt(), address(count), address(packageFullNames), address(bufferLength), address(buffer), address(packageProperties)).toUInt()

fun FindPackagesByPackageFamily(packageFamilyName: CValuesRef<*>?, packageFilters: UInt, count: CValuesRef<*>?, packageFullNames: CValuesRef<*>?, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, packageProperties: CValuesRef<*>?): UInt = memScoped { FindPackagesByPackageFamily(packageFamilyName?.getPointer(this), packageFilters, count?.getPointer(this), packageFullNames?.getPointer(this), bufferLength?.getPointer(this), buffer?.getPointer(this), packageProperties?.getPointer(this)) }

fun GetStagedPackageOrigin(packageFullName: CPointer<*>?, origin: CPointer<*>?): UInt = proc(procs, 33, "api-ms-win-appmodel-runtime-l1-1-1.dll", "GetStagedPackageOrigin").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFullName), address(origin)).toUInt()

fun GetStagedPackageOrigin(packageFullName: CValuesRef<*>?, origin: CValuesRef<*>?): UInt = memScoped { GetStagedPackageOrigin(packageFullName?.getPointer(this), origin?.getPointer(this)) }

fun GetStagedPackageOrigin2(packageFullName: CPointer<*>?, origin: CPointer<*>?): Int = proc(procs, 34, "api-ms-win-appmodel-runtime-l1-1-7.dll", "GetStagedPackageOrigin2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFullName), address(origin))

fun GetStagedPackageOrigin2(packageFullName: CValuesRef<*>?, origin: CValuesRef<*>?): Int = memScoped { GetStagedPackageOrigin2(packageFullName?.getPointer(this), origin?.getPointer(this)) }

fun IsPackageFeatureSupported(feature: Int): Int = proc(procs, 35, "api-ms-win-appmodel-runtime-l1-1-7.dll", "IsPackageFeatureSupported").toCPointer<CFunction<(Int) -> Int>>()!!(feature)

fun GetCurrentPackageInfo(flags: UInt, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 36, "KERNEL32.dll", "GetCurrentPackageInfo").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(bufferLength), address(buffer), address(count)).toUInt()

fun GetCurrentPackageInfo(flags: UInt, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { GetCurrentPackageInfo(flags, bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

fun OpenPackageInfoByFullName(packageFullName: CPointer<*>?, reserved: UInt, packageInfoReference: CPointer<*>?): UInt = proc(procs, 37, "KERNEL32.dll", "OpenPackageInfoByFullName").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(packageFullName), reserved.toInt(), address(packageInfoReference)).toUInt()

fun OpenPackageInfoByFullName(packageFullName: CValuesRef<*>?, reserved: UInt, packageInfoReference: CValuesRef<*>?): UInt = memScoped { OpenPackageInfoByFullName(packageFullName?.getPointer(this), reserved, packageInfoReference?.getPointer(this)) }

fun OpenPackageInfoByFullNameForUser(userSid: CPointer<*>?, packageFullName: CPointer<*>?, reserved: UInt, packageInfoReference: CPointer<*>?): UInt = proc(procs, 38, "api-ms-win-appmodel-runtime-l1-1-1.dll", "OpenPackageInfoByFullNameForUser").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(userSid), address(packageFullName), reserved.toInt(), address(packageInfoReference)).toUInt()

fun OpenPackageInfoByFullNameForUser(userSid: CValuesRef<*>?, packageFullName: CValuesRef<*>?, reserved: UInt, packageInfoReference: CValuesRef<*>?): UInt = memScoped { OpenPackageInfoByFullNameForUser(userSid?.getPointer(this), packageFullName?.getPointer(this), reserved, packageInfoReference?.getPointer(this)) }

fun ClosePackageInfo(packageInfoReference: CPointer<*>?): UInt = proc(procs, 39, "KERNEL32.dll", "ClosePackageInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageInfoReference)).toUInt()

fun ClosePackageInfo(packageInfoReference: CValuesRef<*>?): UInt = memScoped { ClosePackageInfo(packageInfoReference?.getPointer(this)) }

fun GetPackageInfo(packageInfoReference: CPointer<*>?, flags: UInt, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 40, "KERNEL32.dll", "GetPackageInfo").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(packageInfoReference), flags.toInt(), address(bufferLength), address(buffer), address(count)).toUInt()

fun GetPackageInfo(packageInfoReference: CValuesRef<*>?, flags: UInt, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { GetPackageInfo(packageInfoReference?.getPointer(this), flags, bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

fun GetPackageApplicationIds(packageInfoReference: CPointer<*>?, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 41, "KERNEL32.dll", "GetPackageApplicationIds").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(packageInfoReference), address(bufferLength), address(buffer), address(count)).toUInt()

fun GetPackageApplicationIds(packageInfoReference: CValuesRef<*>?, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { GetPackageApplicationIds(packageInfoReference?.getPointer(this), bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

fun GetPackageInfo2(packageInfoReference: CPointer<*>?, flags: UInt, packagePathType: Int, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): UInt = proc(procs, 42, "api-ms-win-appmodel-runtime-l1-1-3.dll", "GetPackageInfo2").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(packageInfoReference), flags.toInt(), packagePathType, address(bufferLength), address(buffer), address(count)).toUInt()

fun GetPackageInfo2(packageInfoReference: CValuesRef<*>?, flags: UInt, packagePathType: Int, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): UInt = memScoped { GetPackageInfo2(packageInfoReference?.getPointer(this), flags, packagePathType, bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

fun CheckIsMSIXPackage(packageFullName: CPointer<*>?, isMSIXPackage: CPointer<*>?): Int = proc(procs, 43, "KERNEL32.dll", "CheckIsMSIXPackage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFullName), address(isMSIXPackage))

fun CheckIsMSIXPackage(packageFullName: CValuesRef<*>?, isMSIXPackage: CValuesRef<*>?): Int = memScoped { CheckIsMSIXPackage(packageFullName?.getPointer(this), isMSIXPackage?.getPointer(this)) }

fun TryCreatePackageDependency(user: CPointer<*>?, packageFamilyName: CPointer<*>?, minVersion: CValue<PACKAGE_VERSION>, packageDependencyProcessorArchitectures: Int, lifetimeKind: Int, lifetimeArtifact: CPointer<*>?, options: Int, packageDependencyId: CPointer<*>?): Int = memScoped { proc(procs, 44, "KERNELBASE.dll", "TryCreatePackageDependency").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(user), address(packageFamilyName), byValue(minVersion.getPointer(this), sizeOf<PACKAGE_VERSION>()), packageDependencyProcessorArchitectures, lifetimeKind, address(lifetimeArtifact), options, address(packageDependencyId)) }

fun TryCreatePackageDependency(user: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?, minVersion: CValue<PACKAGE_VERSION>, packageDependencyProcessorArchitectures: Int, lifetimeKind: Int, lifetimeArtifact: CValuesRef<*>?, options: Int, packageDependencyId: CValuesRef<*>?): Int = memScoped { TryCreatePackageDependency(user?.getPointer(this), packageFamilyName?.getPointer(this), minVersion, packageDependencyProcessorArchitectures, lifetimeKind, lifetimeArtifact?.getPointer(this), options, packageDependencyId?.getPointer(this)) }

fun TryCreatePackageDependency2(user: CPointer<*>?, packageFamilyName: CPointer<*>?, minVersion: CValue<PACKAGE_VERSION>, packageDependencyProcessorArchitectures: Int, lifetimeKind: Int, lifetimeArtifact: CPointer<*>?, options: Int, lifetimeExpiration: CPointer<*>?, packageDependencyId: CPointer<*>?): Int = memScoped { proc(procs, 45, "api-ms-win-appmodel-runtime-l1-1-7.dll", "TryCreatePackageDependency2").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(user), address(packageFamilyName), byValue(minVersion.getPointer(this), sizeOf<PACKAGE_VERSION>()), packageDependencyProcessorArchitectures, lifetimeKind, address(lifetimeArtifact), options, address(lifetimeExpiration), address(packageDependencyId)) }

fun TryCreatePackageDependency2(user: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?, minVersion: CValue<PACKAGE_VERSION>, packageDependencyProcessorArchitectures: Int, lifetimeKind: Int, lifetimeArtifact: CValuesRef<*>?, options: Int, lifetimeExpiration: CValuesRef<*>?, packageDependencyId: CValuesRef<*>?): Int = memScoped { TryCreatePackageDependency2(user?.getPointer(this), packageFamilyName?.getPointer(this), minVersion, packageDependencyProcessorArchitectures, lifetimeKind, lifetimeArtifact?.getPointer(this), options, lifetimeExpiration?.getPointer(this), packageDependencyId?.getPointer(this)) }

fun DeletePackageDependency(packageDependencyId: CPointer<*>?): Int = proc(procs, 46, "KERNELBASE.dll", "DeletePackageDependency").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageDependencyId))

fun DeletePackageDependency(packageDependencyId: CValuesRef<*>?): Int = memScoped { DeletePackageDependency(packageDependencyId?.getPointer(this)) }

fun AddPackageDependency(packageDependencyId: CPointer<*>?, rank: Int, options: Int, packageDependencyContext: CPointer<*>?, packageFullName: CPointer<*>?): Int = proc(procs, 47, "KERNELBASE.dll", "AddPackageDependency").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(packageDependencyId), rank, options, address(packageDependencyContext), address(packageFullName))

fun AddPackageDependency(packageDependencyId: CValuesRef<*>?, rank: Int, options: Int, packageDependencyContext: CValuesRef<*>?, packageFullName: CValuesRef<*>?): Int = memScoped { AddPackageDependency(packageDependencyId?.getPointer(this), rank, options, packageDependencyContext?.getPointer(this), packageFullName?.getPointer(this)) }

fun AddPackageDependency2(packageDependencyId: CPointer<*>?, rank: Int, options: Int, packageDependencyContext: CPointer<*>?, packageFullName: CPointer<*>?): Int = proc(procs, 48, "api-ms-win-appmodel-runtime-l1-1-7.dll", "AddPackageDependency2").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(packageDependencyId), rank, options, address(packageDependencyContext), address(packageFullName))

fun AddPackageDependency2(packageDependencyId: CValuesRef<*>?, rank: Int, options: Int, packageDependencyContext: CValuesRef<*>?, packageFullName: CValuesRef<*>?): Int = memScoped { AddPackageDependency2(packageDependencyId?.getPointer(this), rank, options, packageDependencyContext?.getPointer(this), packageFullName?.getPointer(this)) }

fun RemovePackageDependency(packageDependencyContext: CPointer<*>?): Int = proc(procs, 49, "KERNELBASE.dll", "RemovePackageDependency").toCPointer<CFunction<(Long) -> Int>>()!!(address(packageDependencyContext))

fun RemovePackageDependency(packageDependencyContext: CValuesRef<*>?): Int = memScoped { RemovePackageDependency(packageDependencyContext?.getPointer(this)) }

fun GetResolvedPackageFullNameForPackageDependency(packageDependencyId: CPointer<*>?, packageFullName: CPointer<*>?): Int = proc(procs, 50, "KERNELBASE.dll", "GetResolvedPackageFullNameForPackageDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageDependencyId), address(packageFullName))

fun GetResolvedPackageFullNameForPackageDependency(packageDependencyId: CValuesRef<*>?, packageFullName: CValuesRef<*>?): Int = memScoped { GetResolvedPackageFullNameForPackageDependency(packageDependencyId?.getPointer(this), packageFullName?.getPointer(this)) }

fun GetResolvedPackageFullNameForPackageDependency2(packageDependencyId: CPointer<*>?, packageFullName: CPointer<*>?): Int = proc(procs, 51, "api-ms-win-appmodel-runtime-l1-1-7.dll", "GetResolvedPackageFullNameForPackageDependency2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageDependencyId), address(packageFullName))

fun GetResolvedPackageFullNameForPackageDependency2(packageDependencyId: CValuesRef<*>?, packageFullName: CValuesRef<*>?): Int = memScoped { GetResolvedPackageFullNameForPackageDependency2(packageDependencyId?.getPointer(this), packageFullName?.getPointer(this)) }

fun GetIdForPackageDependencyContext(packageDependencyContext: CPointer<*>?, packageDependencyId: CPointer<*>?): Int = proc(procs, 52, "KERNELBASE.dll", "GetIdForPackageDependencyContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageDependencyContext), address(packageDependencyId))

fun GetIdForPackageDependencyContext(packageDependencyContext: CValuesRef<*>?, packageDependencyId: CValuesRef<*>?): Int = memScoped { GetIdForPackageDependencyContext(packageDependencyContext?.getPointer(this), packageDependencyId?.getPointer(this)) }

fun GetPackageGraphRevisionId(): UInt = proc(procs, 53, "api-ms-win-appmodel-runtime-l1-1-6.dll", "GetPackageGraphRevisionId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun FindPackageDependency(findPackageDependencyCriteria: CPointer<*>?, packageDependencyIdsCount: CPointer<*>?, packageDependencyIds: CPointer<*>?): Int = proc(procs, 54, "api-ms-win-appmodel-runtime-l1-1-7.dll", "FindPackageDependency").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(findPackageDependencyCriteria), address(packageDependencyIdsCount), address(packageDependencyIds))

fun FindPackageDependency(findPackageDependencyCriteria: CValuesRef<*>?, packageDependencyIdsCount: CValuesRef<*>?, packageDependencyIds: CValuesRef<*>?): Int = memScoped { FindPackageDependency(findPackageDependencyCriteria?.getPointer(this), packageDependencyIdsCount?.getPointer(this), packageDependencyIds?.getPointer(this)) }

fun GetPackageDependencyInformation(packageDependencyId: CPointer<*>?, user: CPointer<*>?, packageFamilyName: CPointer<*>?, minVersion: CPointer<*>?, packageDependencyProcessorArchitectures: CPointer<*>?, lifetimeKind: CPointer<*>?, lifetimeArtifact: CPointer<*>?, options: CPointer<*>?, lifetimeExpiration: CPointer<*>?): Int = proc(procs, 55, "api-ms-win-appmodel-runtime-l1-1-7.dll", "GetPackageDependencyInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(packageDependencyId), address(user), address(packageFamilyName), address(minVersion), address(packageDependencyProcessorArchitectures), address(lifetimeKind), address(lifetimeArtifact), address(options), address(lifetimeExpiration))

fun GetPackageDependencyInformation(packageDependencyId: CValuesRef<*>?, user: CValuesRef<*>?, packageFamilyName: CValuesRef<*>?, minVersion: CValuesRef<*>?, packageDependencyProcessorArchitectures: CValuesRef<*>?, lifetimeKind: CValuesRef<*>?, lifetimeArtifact: CValuesRef<*>?, options: CValuesRef<*>?, lifetimeExpiration: CValuesRef<*>?): Int = memScoped { GetPackageDependencyInformation(packageDependencyId?.getPointer(this), user?.getPointer(this), packageFamilyName?.getPointer(this), minVersion?.getPointer(this), packageDependencyProcessorArchitectures?.getPointer(this), lifetimeKind?.getPointer(this), lifetimeArtifact?.getPointer(this), options?.getPointer(this), lifetimeExpiration?.getPointer(this)) }

fun GetProcessesUsingPackageDependency(packageDependencyId: CPointer<*>?, user: CPointer<*>?, scopeIsSystem: Int, processIdsCount: CPointer<*>?, processIds: CPointer<*>?): Int = proc(procs, 56, "api-ms-win-appmodel-runtime-l1-1-7.dll", "GetProcessesUsingPackageDependency").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(packageDependencyId), address(user), scopeIsSystem, address(processIdsCount), address(processIds))

fun GetProcessesUsingPackageDependency(packageDependencyId: CValuesRef<*>?, user: CValuesRef<*>?, scopeIsSystem: Int, processIdsCount: CValuesRef<*>?, processIds: CValuesRef<*>?): Int = memScoped { GetProcessesUsingPackageDependency(packageDependencyId?.getPointer(this), user?.getPointer(this), scopeIsSystem, processIdsCount?.getPointer(this), processIds?.getPointer(this)) }

fun AppPolicyGetLifecycleManagement(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 57, "KERNEL32.dll", "AppPolicyGetLifecycleManagement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetLifecycleManagement(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetLifecycleManagement(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetWindowingModel(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 58, "KERNEL32.dll", "AppPolicyGetWindowingModel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetWindowingModel(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetWindowingModel(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetMediaFoundationCodecLoading(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 59, "KERNEL32.dll", "AppPolicyGetMediaFoundationCodecLoading").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetMediaFoundationCodecLoading(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetMediaFoundationCodecLoading(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetClrCompat(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 60, "KERNEL32.dll", "AppPolicyGetClrCompat").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetClrCompat(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetClrCompat(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetThreadInitializationType(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 61, "KERNEL32.dll", "AppPolicyGetThreadInitializationType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetThreadInitializationType(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetThreadInitializationType(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetShowDeveloperDiagnostic(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 62, "KERNEL32.dll", "AppPolicyGetShowDeveloperDiagnostic").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetShowDeveloperDiagnostic(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetShowDeveloperDiagnostic(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetProcessTerminationMethod(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 63, "KERNEL32.dll", "AppPolicyGetProcessTerminationMethod").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetProcessTerminationMethod(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetProcessTerminationMethod(processToken?.getPointer(this), policy?.getPointer(this)) }

fun AppPolicyGetCreateFileAccess(processToken: CPointer<*>?, policy: CPointer<*>?): UInt = proc(procs, 64, "KERNEL32.dll", "AppPolicyGetCreateFileAccess").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(processToken), address(policy)).toUInt()

fun AppPolicyGetCreateFileAccess(processToken: CValuesRef<*>?, policy: CValuesRef<*>?): UInt = memScoped { AppPolicyGetCreateFileAccess(processToken?.getPointer(this), policy?.getPointer(this)) }

fun CreatePackageVirtualizationContext(packageFamilyName: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 65, "KERNEL32.dll", "CreatePackageVirtualizationContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(packageFamilyName), address(context))

fun CreatePackageVirtualizationContext(packageFamilyName: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { CreatePackageVirtualizationContext(packageFamilyName?.getPointer(this), context?.getPointer(this)) }

fun ActivatePackageVirtualizationContext(context: CPointer<*>?, cookie: CPointer<*>?): Int = proc(procs, 66, "KERNEL32.dll", "ActivatePackageVirtualizationContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(context), address(cookie))

fun ActivatePackageVirtualizationContext(context: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { ActivatePackageVirtualizationContext(context?.getPointer(this), cookie?.getPointer(this)) }

fun ReleasePackageVirtualizationContext(context: CPointer<*>?): Unit = proc(procs, 67, "KERNEL32.dll", "ReleasePackageVirtualizationContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(context))

fun ReleasePackageVirtualizationContext(context: CValuesRef<*>?): Unit = memScoped { ReleasePackageVirtualizationContext(context?.getPointer(this)) }

fun DeactivatePackageVirtualizationContext(cookie: ULong): Unit = proc(procs, 68, "KERNEL32.dll", "DeactivatePackageVirtualizationContext").toCPointer<CFunction<(Long) -> Unit>>()!!(cookie.toLong())

fun DuplicatePackageVirtualizationContext(sourceContext: CPointer<*>?, destContext: CPointer<*>?): Int = proc(procs, 69, "KERNEL32.dll", "DuplicatePackageVirtualizationContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(sourceContext), address(destContext))

fun DuplicatePackageVirtualizationContext(sourceContext: CValuesRef<*>?, destContext: CValuesRef<*>?): Int = memScoped { DuplicatePackageVirtualizationContext(sourceContext?.getPointer(this), destContext?.getPointer(this)) }

fun GetCurrentPackageVirtualizationContext(): COpaquePointer? = proc(procs, 70, "KERNEL32.dll", "GetCurrentPackageVirtualizationContext").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetProcessesInVirtualizationContext(packageFamilyName: CPointer<*>?, count: CPointer<*>?, processes: CPointer<*>?): Int = proc(procs, 71, "KERNEL32.dll", "GetProcessesInVirtualizationContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(packageFamilyName), address(count), address(processes))

fun GetProcessesInVirtualizationContext(packageFamilyName: CValuesRef<*>?, count: CValuesRef<*>?, processes: CValuesRef<*>?): Int = memScoped { GetProcessesInVirtualizationContext(packageFamilyName?.getPointer(this), count?.getPointer(this), processes?.getPointer(this)) }

fun GetCurrentPackageInfo3(flags: UInt, packageInfoType: Int, bufferLength: CPointer<*>?, buffer: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 72, "KERNEL32.dll", "GetCurrentPackageInfo3").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), packageInfoType, address(bufferLength), address(buffer), address(count))

fun GetCurrentPackageInfo3(flags: UInt, packageInfoType: Int, bufferLength: CValuesRef<*>?, buffer: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetCurrentPackageInfo3(flags, packageInfoType, bufferLength?.getPointer(this), buffer?.getPointer(this), count?.getPointer(this)) }

typealias AppModelPackageFeature = Int

const val AppModelPackageFeature_SignedSBOM: Int = 1

typealias AppPolicyClrCompat = Int

const val AppPolicyClrCompat_Other: Int = 0

const val AppPolicyClrCompat_ClassicDesktop: Int = 1

const val AppPolicyClrCompat_Universal: Int = 2

const val AppPolicyClrCompat_PackagedDesktop: Int = 3

typealias AppPolicyCreateFileAccess = Int

const val AppPolicyCreateFileAccess_Full: Int = 0

const val AppPolicyCreateFileAccess_Limited: Int = 1

typealias AppPolicyLifecycleManagement = Int

const val AppPolicyLifecycleManagement_Unmanaged: Int = 0

const val AppPolicyLifecycleManagement_Managed: Int = 1

typealias AppPolicyMediaFoundationCodecLoading = Int

const val AppPolicyMediaFoundationCodecLoading_All: Int = 0

const val AppPolicyMediaFoundationCodecLoading_InboxOnly: Int = 1

typealias AppPolicyProcessTerminationMethod = Int

const val AppPolicyProcessTerminationMethod_ExitProcess: Int = 0

const val AppPolicyProcessTerminationMethod_TerminateProcess: Int = 1

typealias AppPolicyShowDeveloperDiagnostic = Int

const val AppPolicyShowDeveloperDiagnostic_None: Int = 0

const val AppPolicyShowDeveloperDiagnostic_ShowUI: Int = 1

typealias AppPolicyThreadInitializationType = Int

const val AppPolicyThreadInitializationType_None: Int = 0

const val AppPolicyThreadInitializationType_InitializeWinRT: Int = 1

typealias AppPolicyWindowingModel = Int

const val AppPolicyWindowingModel_None: Int = 0

const val AppPolicyWindowingModel_Universal: Int = 1

const val AppPolicyWindowingModel_ClassicDesktop: Int = 2

const val AppPolicyWindowingModel_ClassicPhone: Int = 3

val AppxBundleFactory: CValue<GUID> get() = guidOf(0x378e0446u, 0x5384u, 0x43b7u, 0x8877e7dbdd883446uL)

val AppxEncryptionFactory: CValue<GUID> get() = guidOf(0xdc664fddu, 0xd868u, 0x46eeu, 0x87808d196cb739f7uL)

val AppxFactory: CValue<GUID> get() = guidOf(0x5842a140u, 0xff9fu, 0x4166u, 0x8f5c62f5b7b0c781uL)

val AppxPackageEditor: CValue<GUID> get() = guidOf(0xf004f2cau, 0xaebcu, 0x4b0du, 0xbf58e516d5bcc0abuL)

val AppxPackagingDiagnosticEventSinkManager: CValue<GUID> get() = guidOf(0x50ca0a46u, 0x1588u, 0x4161u, 0x8ed2ef9e469ced5duL)

val AppxPackagingServiceProvider: CValue<GUID> get() = guidOf(0xfb1b3839u, 0x9dau, 0x404fu, 0xb0029cbb8da5ca4fuL)

typealias CreatePackageDependencyOptions = Int

const val CreatePackageDependencyOptions_None: Int = 0

const val CreatePackageDependencyOptions_DoNotVerifyDependencyResolution: Int = 1

const val CreatePackageDependencyOptions_ScopeIsSystem: Int = 2

typealias DX_FEATURE_LEVEL = Int

const val DX_FEATURE_LEVEL_UNSPECIFIED: Int = 0

const val DX_FEATURE_LEVEL_9: Int = 1

const val DX_FEATURE_LEVEL_10: Int = 2

const val DX_FEATURE_LEVEL_11: Int = 3

class FindPackageDependencyCriteria(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScopeIsSystem: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var PackageFamilyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

private fun abiIAppxAppInstallerReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxAppInstallerReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetXmlDom(dom: CPointer<*>?): Int = checkHresult(abiIAppxAppInstallerReader_3(ptr, dom))
    fun GetXmlDom(dom: CValuesRef<*>?): Int = memScoped { GetXmlDom(dom?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf35bc38cu, 0x1d2fu, 0x43dbu, 0xa1f4586430d1fed2uL)
    }
}

interface IAppxAppInstallerReaderImpl {
    fun GetXmlDom(dom: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf35bc38cu, 0x1d2fu, 0x43dbu, 0xa1f4586430d1fed2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf35bc38cu, 0x1d2fu, 0x43dbu, 0xa1f4586430d1fed2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxAppInstallerReaderImpl).GetXmlDom(a0) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapBlock_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxBlockMapBlock_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBlockMapBlock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHash(bufferSize: CPointer<*>?, buffer: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapBlock_3(ptr, bufferSize, buffer))
    fun GetHash(bufferSize: CValuesRef<*>?, buffer: CValuesRef<*>?): Int = memScoped { GetHash(bufferSize?.getPointer(this), buffer?.getPointer(this)) }
    fun GetCompressedSize(size: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapBlock_4(ptr, size))
    fun GetCompressedSize(size: CValuesRef<*>?): Int = memScoped { GetCompressedSize(size?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cf3930u, 0x3244u, 0x4fe0u, 0xa8c8e0bcb270b889uL)
    }
}

interface IAppxBlockMapBlockImpl {
    fun GetHash(bufferSize: COpaquePointer?, buffer: COpaquePointer?): Int
    fun GetCompressedSize(size: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cf3930u, 0x3244u, 0x4fe0u, 0xa8c8e0bcb270b889uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75cf3930u, 0x3244u, 0x4fe0u, 0xa8c8e0bcb270b889uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapBlockImpl).GetHash(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapBlockImpl).GetCompressedSize(a0) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapBlocksEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapBlocksEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapBlocksEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBlockMapBlocksEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(block: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapBlocksEnumerator_3(ptr, block))
    fun GetCurrent(block: CValuesRef<*>?): Int = memScoped { GetCurrent(block?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapBlocksEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapBlocksEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b429b5bu, 0x36efu, 0x479eu, 0xb9eb0c1482b49e16uL)
    }
}

interface IAppxBlockMapBlocksEnumeratorImpl {
    fun GetCurrent(block: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b429b5bu, 0x36efu, 0x479eu, 0xb9eb0c1482b49e16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b429b5bu, 0x36efu, 0x479eu, 0xb9eb0c1482b49e16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapBlocksEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapBlocksEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapBlocksEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapFile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFile_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxBlockMapFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBlocks(blocks: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile_3(ptr, blocks))
    fun GetBlocks(blocks: CValuesRef<*>?): Int = memScoped { GetBlocks(blocks?.getPointer(this)) }
    fun GetLocalFileHeaderSize(lfhSize: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile_4(ptr, lfhSize))
    fun GetLocalFileHeaderSize(lfhSize: CValuesRef<*>?): Int = memScoped { GetLocalFileHeaderSize(lfhSize?.getPointer(this)) }
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile_5(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetUncompressedSize(size: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile_6(ptr, size))
    fun GetUncompressedSize(size: CValuesRef<*>?): Int = memScoped { GetUncompressedSize(size?.getPointer(this)) }
    fun ValidateFileHash(fileStream: CPointer<*>?, isValid: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile_7(ptr, fileStream, isValid))
    fun ValidateFileHash(fileStream: CValuesRef<*>?, isValid: CValuesRef<*>?): Int = memScoped { ValidateFileHash(fileStream?.getPointer(this), isValid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x277672acu, 0x4f63u, 0x42c1u, 0x8abcbeae3600eb59uL)
    }
}

interface IAppxBlockMapFileImpl {
    fun GetBlocks(blocks: COpaquePointer?): Int
    fun GetLocalFileHeaderSize(lfhSize: COpaquePointer?): Int
    fun GetName(name: COpaquePointer?): Int
    fun GetUncompressedSize(size: COpaquePointer?): Int
    fun ValidateFileHash(fileStream: COpaquePointer?, isValid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x277672acu, 0x4f63u, 0x42c1u, 0x8abcbeae3600eb59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x277672acu, 0x4f63u, 0x42c1u, 0x8abcbeae3600eb59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFileImpl).GetBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFileImpl).GetLocalFileHeaderSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFileImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFileImpl).GetUncompressedSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFileImpl).ValidateFileHash(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapFile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBlockMapFile2(ptr: COpaquePointer) : IAppxBlockMapFile(ptr) {
    fun GetBlockSize(blockSize: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFile2_8(ptr, blockSize))
    fun GetBlockSize(blockSize: CValuesRef<*>?): Int = memScoped { GetBlockSize(blockSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54785f78u, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL)
    }
}

interface IAppxBlockMapFile2Impl : IAppxBlockMapFileImpl {
    fun GetBlockSize(blockSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54785f78u, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54785f78u, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL), guidOf(0x277672acu, 0x4f63u, 0x42c1u, 0x8abcbeae3600eb59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).GetBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).GetLocalFileHeaderSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).GetUncompressedSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).ValidateFileHash(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFile2Impl).GetBlockSize(a0) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapFilesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFilesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapFilesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBlockMapFilesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(file: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFilesEnumerator_3(ptr, file))
    fun GetCurrent(file: CValuesRef<*>?): Int = memScoped { GetCurrent(file?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFilesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapFilesEnumerator_5(ptr, hasCurrent))
    fun MoveNext(hasCurrent: CValuesRef<*>?): Int = memScoped { MoveNext(hasCurrent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b856a2u, 0x4262u, 0x4070u, 0xbacb1a8cbbc42305uL)
    }
}

interface IAppxBlockMapFilesEnumeratorImpl {
    fun GetCurrent(file: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasCurrent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b856a2u, 0x4262u, 0x4070u, 0xbacb1a8cbbc42305uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b856a2u, 0x4262u, 0x4070u, 0xbacb1a8cbbc42305uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFilesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFilesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapFilesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxBlockMapReader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxBlockMapReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBlockMapReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBlockMapReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFile(filename: CPointer<*>?, file: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapReader_3(ptr, filename, file))
    fun GetFile(filename: CValuesRef<*>?, file: CValuesRef<*>?): Int = memScoped { GetFile(filename?.getPointer(this), file?.getPointer(this)) }
    fun GetFiles(enumerator: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapReader_4(ptr, enumerator))
    fun GetFiles(enumerator: CValuesRef<*>?): Int = memScoped { GetFiles(enumerator?.getPointer(this)) }
    fun GetHashMethod(hashMethod: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapReader_5(ptr, hashMethod))
    fun GetHashMethod(hashMethod: CValuesRef<*>?): Int = memScoped { GetHashMethod(hashMethod?.getPointer(this)) }
    fun GetStream(blockMapStream: CPointer<*>?): Int = checkHresult(abiIAppxBlockMapReader_6(ptr, blockMapStream))
    fun GetStream(blockMapStream: CValuesRef<*>?): Int = memScoped { GetStream(blockMapStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5efec991u, 0xbca3u, 0x42d1u, 0x9ec2e92d609ec22auL)
    }
}

interface IAppxBlockMapReaderImpl {
    fun GetFile(filename: COpaquePointer?, file: COpaquePointer?): Int
    fun GetFiles(enumerator: COpaquePointer?): Int
    fun GetHashMethod(hashMethod: COpaquePointer?): Int
    fun GetStream(blockMapStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5efec991u, 0xbca3u, 0x42d1u, 0x9ec2e92d609ec22auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5efec991u, 0xbca3u, 0x42d1u, 0x9ec2e92d609ec22auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapReaderImpl).GetFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapReaderImpl).GetFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapReaderImpl).GetHashMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBlockMapReaderImpl).GetStream(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

private fun abiIAppxBundleFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxBundleFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxBundleFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateBundleWriter(outputStream: CPointer<*>?, bundleVersion: ULong, bundleWriter: CPointer<*>?): Int = checkHresult(abiIAppxBundleFactory_3(ptr, outputStream, bundleVersion, bundleWriter))
    fun CreateBundleWriter(outputStream: CValuesRef<*>?, bundleVersion: ULong, bundleWriter: CValuesRef<*>?): Int = memScoped { CreateBundleWriter(outputStream?.getPointer(this), bundleVersion, bundleWriter?.getPointer(this)) }
    fun CreateBundleReader(inputStream: CPointer<*>?, bundleReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleFactory_4(ptr, inputStream, bundleReader))
    fun CreateBundleReader(inputStream: CValuesRef<*>?, bundleReader: CValuesRef<*>?): Int = memScoped { CreateBundleReader(inputStream?.getPointer(this), bundleReader?.getPointer(this)) }
    fun CreateBundleManifestReader(inputStream: CPointer<*>?, manifestReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleFactory_5(ptr, inputStream, manifestReader))
    fun CreateBundleManifestReader(inputStream: CValuesRef<*>?, manifestReader: CValuesRef<*>?): Int = memScoped { CreateBundleManifestReader(inputStream?.getPointer(this), manifestReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbba65864u, 0x965fu, 0x4a5fu, 0x855ff074bdbf3a7buL)
    }
}

interface IAppxBundleFactoryImpl {
    fun CreateBundleWriter(outputStream: COpaquePointer?, bundleVersion: ULong, bundleWriter: COpaquePointer?): Int
    fun CreateBundleReader(inputStream: COpaquePointer?, bundleReader: COpaquePointer?): Int
    fun CreateBundleManifestReader(inputStream: COpaquePointer?, manifestReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbba65864u, 0x965fu, 0x4a5fu, 0x855ff074bdbf3a7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbba65864u, 0x965fu, 0x4a5fu, 0x855ff074bdbf3a7buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IAppxBundleFactoryImpl).CreateBundleWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleFactoryImpl).CreateBundleReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleFactoryImpl).CreateBundleManifestReader(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxBundleFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxBundleFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateBundleReader2(inputStream: CPointer<*>?, expectedDigest: CPointer<*>?, bundleReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleFactory2_3(ptr, inputStream, expectedDigest, bundleReader))
    fun CreateBundleReader2(inputStream: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, bundleReader: CValuesRef<*>?): Int = memScoped { CreateBundleReader2(inputStream?.getPointer(this), expectedDigest?.getPointer(this), bundleReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7325b83du, 0x185u, 0x42c4u, 0x82acbe34ab1a2a8auL)
    }
}

interface IAppxBundleFactory2Impl {
    fun CreateBundleReader2(inputStream: COpaquePointer?, expectedDigest: COpaquePointer?, bundleReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7325b83du, 0x185u, 0x42c4u, 0x82acbe34ab1a2a8auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7325b83du, 0x185u, 0x42c4u, 0x82acbe34ab1a2a8auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxBundleFactory2Impl).CreateBundleReader2(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxBundleFactory3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxBundleFactory3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateBundleReaderFromSourceUri(uri: CPointer<*>?, expectedDigest: CPointer<*>?, bundleReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleFactory3_3(ptr, uri, expectedDigest, bundleReader))
    fun CreateBundleReaderFromSourceUri(uri: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, bundleReader: CValuesRef<*>?): Int = memScoped { CreateBundleReaderFromSourceUri(uri?.getPointer(this), expectedDigest?.getPointer(this), bundleReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd11ea6b6u, 0x3909u, 0x4376u, 0xb7c410d50f5cf3aeuL)
    }
}

interface IAppxBundleFactory3Impl {
    fun CreateBundleReaderFromSourceUri(uri: COpaquePointer?, expectedDigest: COpaquePointer?, bundleReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd11ea6b6u, 0x3909u, 0x4376u, 0xb7c410d50f5cf3aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd11ea6b6u, 0x3909u, 0x4376u, 0xb7c410d50f5cf3aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxBundleFactory3Impl).CreateBundleReaderFromSourceUri(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestOptionalBundleInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestOptionalBundleInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestOptionalBundleInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestOptionalBundleInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageId(packageId: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfo_3(ptr, packageId))
    fun GetPackageId(packageId: CValuesRef<*>?): Int = memScoped { GetPackageId(packageId?.getPointer(this)) }
    fun GetFileName(fileName: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfo_4(ptr, fileName))
    fun GetFileName(fileName: CValuesRef<*>?): Int = memScoped { GetFileName(fileName?.getPointer(this)) }
    fun GetPackageInfoItems(packageInfoItems: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfo_5(ptr, packageInfoItems))
    fun GetPackageInfoItems(packageInfoItems: CValuesRef<*>?): Int = memScoped { GetPackageInfoItems(packageInfoItems?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x515bf2e8u, 0xbcb0u, 0x4d69u, 0x8c48e383147b6e12uL)
    }
}

interface IAppxBundleManifestOptionalBundleInfoImpl {
    fun GetPackageId(packageId: COpaquePointer?): Int
    fun GetFileName(fileName: COpaquePointer?): Int
    fun GetPackageInfoItems(packageInfoItems: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x515bf2e8u, 0xbcb0u, 0x4d69u, 0x8c48e383147b6e12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x515bf2e8u, 0xbcb0u, 0x4d69u, 0x8c48e383147b6e12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoImpl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoImpl).GetFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoImpl).GetPackageInfoItems(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestOptionalBundleInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestOptionalBundleInfoEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestOptionalBundleInfoEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestOptionalBundleInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(optionalBundle: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfoEnumerator_3(ptr, optionalBundle))
    fun GetCurrent(optionalBundle: CValuesRef<*>?): Int = memScoped { GetCurrent(optionalBundle?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfoEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestOptionalBundleInfoEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a178793u, 0xf97eu, 0x46acu, 0xaacadd5ba4c177c8uL)
    }
}

interface IAppxBundleManifestOptionalBundleInfoEnumeratorImpl {
    fun GetCurrent(optionalBundle: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a178793u, 0xf97eu, 0x46acu, 0xaacadd5ba4c177c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a178793u, 0xf97eu, 0x46acu, 0xaacadd5ba4c177c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestOptionalBundleInfoEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestPackageInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestPackageInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageType(packageType: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_3(ptr, packageType))
    fun GetPackageType(packageType: CValuesRef<*>?): Int = memScoped { GetPackageType(packageType?.getPointer(this)) }
    fun GetPackageId(packageId: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_4(ptr, packageId))
    fun GetPackageId(packageId: CValuesRef<*>?): Int = memScoped { GetPackageId(packageId?.getPointer(this)) }
    fun GetFileName(fileName: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_5(ptr, fileName))
    fun GetFileName(fileName: CValuesRef<*>?): Int = memScoped { GetFileName(fileName?.getPointer(this)) }
    fun GetOffset(offset: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_6(ptr, offset))
    fun GetOffset(offset: CValuesRef<*>?): Int = memScoped { GetOffset(offset?.getPointer(this)) }
    fun GetSize(size: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_7(ptr, size))
    fun GetSize(size: CValuesRef<*>?): Int = memScoped { GetSize(size?.getPointer(this)) }
    fun GetResources(resources: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo_8(ptr, resources))
    fun GetResources(resources: CValuesRef<*>?): Int = memScoped { GetResources(resources?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54cd06c1u, 0x268fu, 0x40bbu, 0x8ed2757a9ebaec8duL)
    }
}

interface IAppxBundleManifestPackageInfoImpl {
    fun GetPackageType(packageType: COpaquePointer?): Int
    fun GetPackageId(packageId: COpaquePointer?): Int
    fun GetFileName(fileName: COpaquePointer?): Int
    fun GetOffset(offset: COpaquePointer?): Int
    fun GetSize(size: COpaquePointer?): Int
    fun GetResources(resources: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54cd06c1u, 0x268fu, 0x40bbu, 0x8ed2757a9ebaec8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54cd06c1u, 0x268fu, 0x40bbu, 0x8ed2757a9ebaec8duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetPackageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoImpl).GetResources(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestPackageInfo2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfo2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestPackageInfo2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsPackageReference(isPackageReference: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo2_3(ptr, isPackageReference))
    fun GetIsPackageReference(isPackageReference: CValuesRef<*>?): Int = memScoped { GetIsPackageReference(isPackageReference?.getPointer(this)) }
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo2_4(ptr, isNonQualifiedResourcePackage))
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: CValuesRef<*>?): Int = memScoped { GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage?.getPointer(this)) }
    fun GetIsDefaultApplicablePackage(isDefaultApplicablePackage: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo2_5(ptr, isDefaultApplicablePackage))
    fun GetIsDefaultApplicablePackage(isDefaultApplicablePackage: CValuesRef<*>?): Int = memScoped { GetIsDefaultApplicablePackage(isDefaultApplicablePackage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44c2acbcu, 0xb2cfu, 0x4ccbu, 0xbbdb9c6da8c3bc9euL)
    }
}

interface IAppxBundleManifestPackageInfo2Impl {
    fun GetIsPackageReference(isPackageReference: COpaquePointer?): Int
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: COpaquePointer?): Int
    fun GetIsDefaultApplicablePackage(isDefaultApplicablePackage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44c2acbcu, 0xb2cfu, 0x4ccbu, 0xbbdb9c6da8c3bc9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44c2acbcu, 0xb2cfu, 0x4ccbu, 0xbbdb9c6da8c3bc9euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfo2Impl).GetIsPackageReference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfo2Impl).GetIsNonQualifiedResourcePackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfo2Impl).GetIsDefaultApplicablePackage(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestPackageInfo3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestPackageInfo3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTargetDeviceFamilies(targetDeviceFamilies: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo3_3(ptr, targetDeviceFamilies))
    fun GetTargetDeviceFamilies(targetDeviceFamilies: CValuesRef<*>?): Int = memScoped { GetTargetDeviceFamilies(targetDeviceFamilies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba74b98u, 0xbb74u, 0x4296u, 0x80d05f4256a99675uL)
    }
}

interface IAppxBundleManifestPackageInfo3Impl {
    fun GetTargetDeviceFamilies(targetDeviceFamilies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba74b98u, 0xbb74u, 0x4296u, 0x80d05f4256a99675uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ba74b98u, 0xbb74u, 0x4296u, 0x80d05f4256a99675uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfo3Impl).GetTargetDeviceFamilies(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestPackageInfo4_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestPackageInfo4(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsStub(isStub: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfo4_3(ptr, isStub))
    fun GetIsStub(isStub: CValuesRef<*>?): Int = memScoped { GetIsStub(isStub?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da6f13du, 0xa8a7u, 0x4532u, 0x857c1393d659371duL)
    }
}

interface IAppxBundleManifestPackageInfo4Impl {
    fun GetIsStub(isStub: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da6f13du, 0xa8a7u, 0x4532u, 0x857c1393d659371duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5da6f13du, 0xa8a7u, 0x4532u, 0x857c1393d659371duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfo4Impl).GetIsStub(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestPackageInfoEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfoEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestPackageInfoEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestPackageInfoEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(packageInfo: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfoEnumerator_3(ptr, packageInfo))
    fun GetCurrent(packageInfo: CValuesRef<*>?): Int = memScoped { GetCurrent(packageInfo?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfoEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestPackageInfoEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9b856eeu, 0x49a6u, 0x4e19u, 0xb2b06a2406d63a32uL)
    }
}

interface IAppxBundleManifestPackageInfoEnumeratorImpl {
    fun GetCurrent(packageInfo: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9b856eeu, 0x49a6u, 0x4e19u, 0xb2b06a2406d63a32uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9b856eeu, 0x49a6u, 0x4e19u, 0xb2b06a2406d63a32uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestPackageInfoEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleManifestReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageId(packageId: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestReader_3(ptr, packageId))
    fun GetPackageId(packageId: CValuesRef<*>?): Int = memScoped { GetPackageId(packageId?.getPointer(this)) }
    fun GetPackageInfoItems(packageInfoItems: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestReader_4(ptr, packageInfoItems))
    fun GetPackageInfoItems(packageInfoItems: CValuesRef<*>?): Int = memScoped { GetPackageInfoItems(packageInfoItems?.getPointer(this)) }
    fun GetStream(manifestStream: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestReader_5(ptr, manifestStream))
    fun GetStream(manifestStream: CValuesRef<*>?): Int = memScoped { GetStream(manifestStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf0ebbc1u, 0xcc99u, 0x4106u, 0x91ebe67462e04fb0uL)
    }
}

interface IAppxBundleManifestReaderImpl {
    fun GetPackageId(packageId: COpaquePointer?): Int
    fun GetPackageInfoItems(packageInfoItems: COpaquePointer?): Int
    fun GetStream(manifestStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf0ebbc1u, 0xcc99u, 0x4106u, 0x91ebe67462e04fb0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf0ebbc1u, 0xcc99u, 0x4106u, 0x91ebe67462e04fb0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestReaderImpl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestReaderImpl).GetPackageInfoItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestReaderImpl).GetStream(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleManifestReader2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleManifestReader2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOptionalBundles(optionalBundles: CPointer<*>?): Int = checkHresult(abiIAppxBundleManifestReader2_3(ptr, optionalBundles))
    fun GetOptionalBundles(optionalBundles: CValuesRef<*>?): Int = memScoped { GetOptionalBundles(optionalBundles?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5517df70u, 0x33fu, 0x4af2u, 0x821387d766805c02uL)
    }
}

interface IAppxBundleManifestReader2Impl {
    fun GetOptionalBundles(optionalBundles: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5517df70u, 0x33fu, 0x4af2u, 0x821387d766805c02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5517df70u, 0x33fu, 0x4af2u, 0x821387d766805c02uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleManifestReader2Impl).GetOptionalBundles(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleReader_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppxBundleReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxBundleReader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxBundleReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFootprintFile(fileType: Int, footprintFile: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader_3(ptr, fileType, footprintFile))
    fun GetFootprintFile(fileType: Int, footprintFile: CValuesRef<*>?): Int = memScoped { GetFootprintFile(fileType, footprintFile?.getPointer(this)) }
    fun GetBlockMap(blockMapReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader_4(ptr, blockMapReader))
    fun GetBlockMap(blockMapReader: CValuesRef<*>?): Int = memScoped { GetBlockMap(blockMapReader?.getPointer(this)) }
    fun GetManifest(manifestReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader_5(ptr, manifestReader))
    fun GetManifest(manifestReader: CValuesRef<*>?): Int = memScoped { GetManifest(manifestReader?.getPointer(this)) }
    fun GetPayloadPackages(payloadPackages: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader_6(ptr, payloadPackages))
    fun GetPayloadPackages(payloadPackages: CValuesRef<*>?): Int = memScoped { GetPayloadPackages(payloadPackages?.getPointer(this)) }
    fun GetPayloadPackage(fileName: CPointer<*>?, payloadPackage: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader_7(ptr, fileName, payloadPackage))
    fun GetPayloadPackage(fileName: CValuesRef<*>?, payloadPackage: CValuesRef<*>?): Int = memScoped { GetPayloadPackage(fileName?.getPointer(this), payloadPackage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd75b8c0u, 0xba76u, 0x43b0u, 0xae0f68656a1dc5c8uL)
    }
}

interface IAppxBundleReaderImpl {
    fun GetFootprintFile(fileType: Int, footprintFile: COpaquePointer?): Int
    fun GetBlockMap(blockMapReader: COpaquePointer?): Int
    fun GetManifest(manifestReader: COpaquePointer?): Int
    fun GetPayloadPackages(payloadPackages: COpaquePointer?): Int
    fun GetPayloadPackage(fileName: COpaquePointer?, payloadPackage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd75b8c0u, 0xba76u, 0x43b0u, 0xae0f68656a1dc5c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd75b8c0u, 0xba76u, 0x43b0u, 0xae0f68656a1dc5c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleReaderImpl).GetFootprintFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleReaderImpl).GetBlockMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleReaderImpl).GetManifest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleReaderImpl).GetPayloadPackages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleReaderImpl).GetPayloadPackage(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxBundleReader2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxBundleReader2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPayloadPackageReader(fileName: CPointer<*>?, payloadPackageReader: CPointer<*>?): Int = checkHresult(abiIAppxBundleReader2_3(ptr, fileName, payloadPackageReader))
    fun GetPayloadPackageReader(fileName: CValuesRef<*>?, payloadPackageReader: CValuesRef<*>?): Int = memScoped { GetPayloadPackageReader(fileName?.getPointer(this), payloadPackageReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98262195u, 0xd63au, 0x4c10u, 0xb4cfdd72e061ba87uL)
    }
}

interface IAppxBundleReader2Impl {
    fun GetPayloadPackageReader(fileName: COpaquePointer?, payloadPackageReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98262195u, 0xd63au, 0x4c10u, 0xb4cfdd72e061ba87uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98262195u, 0xd63au, 0x4c10u, 0xb4cfdd72e061ba87uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleReader2Impl).GetPayloadPackageReader(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxBundleWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxBundleWriter_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAppxBundleWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadPackage(fileName: CPointer<*>?, packageStream: CPointer<*>?): Int = checkHresult(abiIAppxBundleWriter_3(ptr, fileName, packageStream))
    fun AddPayloadPackage(fileName: CValuesRef<*>?, packageStream: CValuesRef<*>?): Int = memScoped { AddPayloadPackage(fileName?.getPointer(this), packageStream?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIAppxBundleWriter_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec446fe8u, 0xbfecu, 0x4c64u, 0xab4f49f038f0c6d2uL)
    }
}

interface IAppxBundleWriterImpl {
    fun AddPayloadPackage(fileName: COpaquePointer?, packageStream: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec446fe8u, 0xbfecu, 0x4c64u, 0xab4f49f038f0c6d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec446fe8u, 0xbfecu, 0x4c64u, 0xab4f49f038f0c6d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleWriterImpl).AddPayloadPackage(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAppxBundleWriterImpl).Close() } },
            ))
        }
    }
}

private fun abiIAppxBundleWriter2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxBundleWriter2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddExternalPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?): Int = checkHresult(abiIAppxBundleWriter2_3(ptr, fileName, inputStream))
    fun AddExternalPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?): Int = memScoped { AddExternalPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d8fe971u, 0x1ccu, 0x49a0u, 0xb685233851279962uL)
    }
}

interface IAppxBundleWriter2Impl {
    fun AddExternalPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d8fe971u, 0x1ccu, 0x49a0u, 0xb685233851279962uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d8fe971u, 0x1ccu, 0x49a0u, 0xb685233851279962uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleWriter2Impl).AddExternalPackageReference(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxBundleWriter3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxBundleWriter3_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxBundleWriter3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?): Int = checkHresult(abiIAppxBundleWriter3_3(ptr, fileName, inputStream))
    fun AddPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?): Int = memScoped { AddPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this)) }
    fun Close(hashMethodString: CPointer<*>?): Int = checkHresult(abiIAppxBundleWriter3_4(ptr, hashMethodString))
    fun Close(hashMethodString: CValuesRef<*>?): Int = memScoped { Close(hashMethodString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad711152u, 0xf969u, 0x4193u, 0x82d59ddf2786d21auL)
    }
}

interface IAppxBundleWriter3Impl {
    fun AddPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?): Int
    fun Close(hashMethodString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad711152u, 0xf969u, 0x4193u, 0x82d59ddf2786d21auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad711152u, 0xf969u, 0x4193u, 0x82d59ddf2786d21auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxBundleWriter3Impl).AddPackageReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxBundleWriter3Impl).Close(a0) } },
            ))
        }
    }
}

private fun abiIAppxBundleWriter4_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppxBundleWriter4_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppxBundleWriter4_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IAppxBundleWriter4(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadPackage(fileName: CPointer<*>?, packageStream: CPointer<*>?, isDefaultApplicablePackage: Int): Int = checkHresult(abiIAppxBundleWriter4_3(ptr, fileName, packageStream, isDefaultApplicablePackage))
    fun AddPayloadPackage(fileName: CValuesRef<*>?, packageStream: CValuesRef<*>?, isDefaultApplicablePackage: Int): Int = memScoped { AddPayloadPackage(fileName?.getPointer(this), packageStream?.getPointer(this), isDefaultApplicablePackage) }
    fun AddPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?, isDefaultApplicablePackage: Int): Int = checkHresult(abiIAppxBundleWriter4_4(ptr, fileName, inputStream, isDefaultApplicablePackage))
    fun AddPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?, isDefaultApplicablePackage: Int): Int = memScoped { AddPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this), isDefaultApplicablePackage) }
    fun AddExternalPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?, isDefaultApplicablePackage: Int): Int = checkHresult(abiIAppxBundleWriter4_5(ptr, fileName, inputStream, isDefaultApplicablePackage))
    fun AddExternalPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?, isDefaultApplicablePackage: Int): Int = memScoped { AddExternalPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this), isDefaultApplicablePackage) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cd9d523u, 0x5009u, 0x4c01u, 0x9882dc029fbd47a3uL)
    }
}

interface IAppxBundleWriter4Impl {
    fun AddPayloadPackage(fileName: COpaquePointer?, packageStream: COpaquePointer?, isDefaultApplicablePackage: Int): Int
    fun AddPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?, isDefaultApplicablePackage: Int): Int
    fun AddExternalPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?, isDefaultApplicablePackage: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cd9d523u, 0x5009u, 0x4c01u, 0x9882dc029fbd47a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9cd9d523u, 0x5009u, 0x4c01u, 0x9882dc029fbd47a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxBundleWriter4Impl).AddPayloadPackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxBundleWriter4Impl).AddPackageReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxBundleWriter4Impl).AddExternalPackageReference(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxContentGroup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroup_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxContentGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(groupName: CPointer<*>?): Int = checkHresult(abiIAppxContentGroup_3(ptr, groupName))
    fun GetName(groupName: CValuesRef<*>?): Int = memScoped { GetName(groupName?.getPointer(this)) }
    fun GetFiles(enumerator: CPointer<*>?): Int = checkHresult(abiIAppxContentGroup_4(ptr, enumerator))
    fun GetFiles(enumerator: CValuesRef<*>?): Int = memScoped { GetFiles(enumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x328f6468u, 0xc04fu, 0x4e3cu, 0xb6fa6b8d27f3003auL)
    }
}

interface IAppxContentGroupImpl {
    fun GetName(groupName: COpaquePointer?): Int
    fun GetFiles(enumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x328f6468u, 0xc04fu, 0x4e3cu, 0xb6fa6b8d27f3003auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x328f6468u, 0xc04fu, 0x4e3cu, 0xb6fa6b8d27f3003auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupImpl).GetFiles(a0) } },
            ))
        }
    }
}

private fun abiIAppxContentGroupFilesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupFilesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupFilesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxContentGroupFilesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(file: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupFilesEnumerator_3(ptr, file))
    fun GetCurrent(file: CValuesRef<*>?): Int = memScoped { GetCurrent(file?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupFilesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupFilesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a09a2fdu, 0x7440u, 0x44ebu, 0x8c84848205a6a1ccuL)
    }
}

interface IAppxContentGroupFilesEnumeratorImpl {
    fun GetCurrent(file: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a09a2fdu, 0x7440u, 0x44ebu, 0x8c84848205a6a1ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a09a2fdu, 0x7440u, 0x44ebu, 0x8c84848205a6a1ccuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupFilesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupFilesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupFilesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxContentGroupMapReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupMapReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxContentGroupMapReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRequiredGroup(requiredGroup: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupMapReader_3(ptr, requiredGroup))
    fun GetRequiredGroup(requiredGroup: CValuesRef<*>?): Int = memScoped { GetRequiredGroup(requiredGroup?.getPointer(this)) }
    fun GetAutomaticGroups(automaticGroupsEnumerator: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupMapReader_4(ptr, automaticGroupsEnumerator))
    fun GetAutomaticGroups(automaticGroupsEnumerator: CValuesRef<*>?): Int = memScoped { GetAutomaticGroups(automaticGroupsEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x418726d8u, 0xdd99u, 0x4f5du, 0x9886157add20de01uL)
    }
}

interface IAppxContentGroupMapReaderImpl {
    fun GetRequiredGroup(requiredGroup: COpaquePointer?): Int
    fun GetAutomaticGroups(automaticGroupsEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x418726d8u, 0xdd99u, 0x4f5du, 0x9886157add20de01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x418726d8u, 0xdd99u, 0x4f5du, 0x9886157add20de01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupMapReaderImpl).GetRequiredGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupMapReaderImpl).GetAutomaticGroups(a0) } },
            ))
        }
    }
}

private fun abiIAppxContentGroupMapWriter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupMapWriter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupMapWriter_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAppxContentGroupMapWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddAutomaticGroup(groupName: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupMapWriter_3(ptr, groupName))
    fun AddAutomaticGroup(groupName: CValuesRef<*>?): Int = memScoped { AddAutomaticGroup(groupName?.getPointer(this)) }
    fun AddAutomaticFile(fileName: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupMapWriter_4(ptr, fileName))
    fun AddAutomaticFile(fileName: CValuesRef<*>?): Int = memScoped { AddAutomaticFile(fileName?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIAppxContentGroupMapWriter_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07ab776u, 0xa9deu, 0x4798u, 0x8c143db31e687c78uL)
    }
}

interface IAppxContentGroupMapWriterImpl {
    fun AddAutomaticGroup(groupName: COpaquePointer?): Int
    fun AddAutomaticFile(fileName: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07ab776u, 0xa9deu, 0x4798u, 0x8c143db31e687c78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd07ab776u, 0xa9deu, 0x4798u, 0x8c143db31e687c78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupMapWriterImpl).AddAutomaticGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupMapWriterImpl).AddAutomaticFile(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupMapWriterImpl).Close() } },
            ))
        }
    }
}

private fun abiIAppxContentGroupsEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupsEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxContentGroupsEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxContentGroupsEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(stream: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupsEnumerator_3(ptr, stream))
    fun GetCurrent(stream: CValuesRef<*>?): Int = memScoped { GetCurrent(stream?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupsEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxContentGroupsEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3264e477u, 0x16d1u, 0x4d63u, 0x823e7d2984696634uL)
    }
}

interface IAppxContentGroupsEnumeratorImpl {
    fun GetCurrent(stream: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3264e477u, 0x16d1u, 0x4d63u, 0x823e7d2984696634uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3264e477u, 0x16d1u, 0x4d63u, 0x823e7d2984696634uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupsEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupsEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxContentGroupsEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxDigestProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxDigestProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDigest(digest: CPointer<*>?): Int = checkHresult(abiIAppxDigestProvider_3(ptr, digest))
    fun GetDigest(digest: CValuesRef<*>?): Int = memScoped { GetDigest(digest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fe2702bu, 0x7640u, 0x4659u, 0x8e6c349e43c4cdbduL)
    }
}

interface IAppxDigestProviderImpl {
    fun GetDigest(digest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fe2702bu, 0x7640u, 0x4659u, 0x8e6c349e43c4cdbduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9fe2702bu, 0x7640u, 0x4659u, 0x8e6c349e43c4cdbduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxDigestProviderImpl).GetDigest(a0) } },
            ))
        }
    }
}

private fun abiIAppxEncryptedBundleWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxEncryptedBundleWriter_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAppxEncryptedBundleWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadPackageEncrypted(fileName: CPointer<*>?, packageStream: CPointer<*>?): Int = checkHresult(abiIAppxEncryptedBundleWriter_3(ptr, fileName, packageStream))
    fun AddPayloadPackageEncrypted(fileName: CValuesRef<*>?, packageStream: CValuesRef<*>?): Int = memScoped { AddPayloadPackageEncrypted(fileName?.getPointer(this), packageStream?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIAppxEncryptedBundleWriter_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80b0902fu, 0x7bf0u, 0x4117u, 0xb8c64279ef81ee77uL)
    }
}

interface IAppxEncryptedBundleWriterImpl {
    fun AddPayloadPackageEncrypted(fileName: COpaquePointer?, packageStream: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80b0902fu, 0x7bf0u, 0x4117u, 0xb8c64279ef81ee77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80b0902fu, 0x7bf0u, 0x4117u, 0xb8c64279ef81ee77uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxEncryptedBundleWriterImpl).AddPayloadPackageEncrypted(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAppxEncryptedBundleWriterImpl).Close() } },
            ))
        }
    }
}

private fun abiIAppxEncryptedBundleWriter2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxEncryptedBundleWriter2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddExternalPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?): Int = checkHresult(abiIAppxEncryptedBundleWriter2_3(ptr, fileName, inputStream))
    fun AddExternalPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?): Int = memScoped { AddExternalPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe644be82u, 0xf0fau, 0x42b8u, 0xa9568d1cb48ee379uL)
    }
}

interface IAppxEncryptedBundleWriter2Impl {
    fun AddExternalPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe644be82u, 0xf0fau, 0x42b8u, 0xa9568d1cb48ee379uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe644be82u, 0xf0fau, 0x42b8u, 0xa9568d1cb48ee379uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxEncryptedBundleWriter2Impl).AddExternalPackageReference(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxEncryptedBundleWriter3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppxEncryptedBundleWriter3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IAppxEncryptedBundleWriter3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadPackageEncrypted(fileName: CPointer<*>?, packageStream: CPointer<*>?, isDefaultApplicablePackage: Int): Int = checkHresult(abiIAppxEncryptedBundleWriter3_3(ptr, fileName, packageStream, isDefaultApplicablePackage))
    fun AddPayloadPackageEncrypted(fileName: CValuesRef<*>?, packageStream: CValuesRef<*>?, isDefaultApplicablePackage: Int): Int = memScoped { AddPayloadPackageEncrypted(fileName?.getPointer(this), packageStream?.getPointer(this), isDefaultApplicablePackage) }
    fun AddExternalPackageReference(fileName: CPointer<*>?, inputStream: CPointer<*>?, isDefaultApplicablePackage: Int): Int = checkHresult(abiIAppxEncryptedBundleWriter3_4(ptr, fileName, inputStream, isDefaultApplicablePackage))
    fun AddExternalPackageReference(fileName: CValuesRef<*>?, inputStream: CValuesRef<*>?, isDefaultApplicablePackage: Int): Int = memScoped { AddExternalPackageReference(fileName?.getPointer(this), inputStream?.getPointer(this), isDefaultApplicablePackage) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd34deb3u, 0x5caeu, 0x4dd3u, 0x977c504932a51d31uL)
    }
}

interface IAppxEncryptedBundleWriter3Impl {
    fun AddPayloadPackageEncrypted(fileName: COpaquePointer?, packageStream: COpaquePointer?, isDefaultApplicablePackage: Int): Int
    fun AddExternalPackageReference(fileName: COpaquePointer?, inputStream: COpaquePointer?, isDefaultApplicablePackage: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd34deb3u, 0x5caeu, 0x4dd3u, 0x977c504932a51d31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd34deb3u, 0x5caeu, 0x4dd3u, 0x977c504932a51d31uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxEncryptedBundleWriter3Impl).AddPayloadPackageEncrypted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxEncryptedBundleWriter3Impl).AddExternalPackageReference(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxEncryptedPackageWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAppxEncryptedPackageWriter_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAppxEncryptedPackageWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadFileEncrypted(fileName: CPointer<*>?, compressionOption: Int, inputStream: CPointer<*>?): Int = checkHresult(abiIAppxEncryptedPackageWriter_3(ptr, fileName, compressionOption, inputStream))
    fun AddPayloadFileEncrypted(fileName: CValuesRef<*>?, compressionOption: Int, inputStream: CValuesRef<*>?): Int = memScoped { AddPayloadFileEncrypted(fileName?.getPointer(this), compressionOption, inputStream?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIAppxEncryptedPackageWriter_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf43d0b0bu, 0x1379u, 0x40e2u, 0x9b29682ea2bf42afuL)
    }
}

interface IAppxEncryptedPackageWriterImpl {
    fun AddPayloadFileEncrypted(fileName: COpaquePointer?, compressionOption: Int, inputStream: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf43d0b0bu, 0x1379u, 0x40e2u, 0x9b29682ea2bf42afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf43d0b0bu, 0x1379u, 0x40e2u, 0x9b29682ea2bf42afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAppxEncryptedPackageWriterImpl).AddPayloadFileEncrypted(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAppxEncryptedPackageWriterImpl).Close() } },
            ))
        }
    }
}

private fun abiIAppxEncryptedPackageWriter2_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toLong())

open class IAppxEncryptedPackageWriter2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadFilesEncrypted(fileCount: UInt, payloadFiles: CPointer<*>?, memoryLimit: ULong): Int = checkHresult(abiIAppxEncryptedPackageWriter2_3(ptr, fileCount, payloadFiles, memoryLimit))
    fun AddPayloadFilesEncrypted(fileCount: UInt, payloadFiles: CValuesRef<*>?, memoryLimit: ULong): Int = memScoped { AddPayloadFilesEncrypted(fileCount, payloadFiles?.getPointer(this), memoryLimit) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e475447u, 0x3a25u, 0x40b5u, 0x8ad2f953ae50c92duL)
    }
}

interface IAppxEncryptedPackageWriter2Impl {
    fun AddPayloadFilesEncrypted(fileCount: UInt, payloadFiles: COpaquePointer?, memoryLimit: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e475447u, 0x3a25u, 0x40b5u, 0x8ad2f953ae50c92duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e475447u, 0x3a25u, 0x40b5u, 0x8ad2f953ae50c92duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IAppxEncryptedPackageWriter2Impl).AddPayloadFilesEncrypted(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxEncryptionFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppxEncryptionFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxEncryptionFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppxEncryptionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxEncryptionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppxEncryptionFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxEncryptionFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppxEncryptionFactory_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxEncryptionFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EncryptPackage(inputStream: CPointer<*>?, outputStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_3(ptr, inputStream, outputStream, settings, keyInfo, exemptedFiles))
    fun EncryptPackage(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?): Int = memScoped { EncryptPackage(inputStream?.getPointer(this), outputStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this)) }
    fun DecryptPackage(inputStream: CPointer<*>?, outputStream: CPointer<*>?, keyInfo: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_4(ptr, inputStream, outputStream, keyInfo))
    fun DecryptPackage(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?): Int = memScoped { DecryptPackage(inputStream?.getPointer(this), outputStream?.getPointer(this), keyInfo?.getPointer(this)) }
    fun CreateEncryptedPackageWriter(outputStream: CPointer<*>?, manifestStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_5(ptr, outputStream, manifestStream, settings, keyInfo, exemptedFiles, packageWriter))
    fun CreateEncryptedPackageWriter(outputStream: CValuesRef<*>?, manifestStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreateEncryptedPackageWriter(outputStream?.getPointer(this), manifestStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), packageWriter?.getPointer(this)) }
    fun CreateEncryptedPackageReader(inputStream: CPointer<*>?, keyInfo: CPointer<*>?, packageReader: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_6(ptr, inputStream, keyInfo, packageReader))
    fun CreateEncryptedPackageReader(inputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?, packageReader: CValuesRef<*>?): Int = memScoped { CreateEncryptedPackageReader(inputStream?.getPointer(this), keyInfo?.getPointer(this), packageReader?.getPointer(this)) }
    fun EncryptBundle(inputStream: CPointer<*>?, outputStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_7(ptr, inputStream, outputStream, settings, keyInfo, exemptedFiles))
    fun EncryptBundle(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?): Int = memScoped { EncryptBundle(inputStream?.getPointer(this), outputStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this)) }
    fun DecryptBundle(inputStream: CPointer<*>?, outputStream: CPointer<*>?, keyInfo: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_8(ptr, inputStream, outputStream, keyInfo))
    fun DecryptBundle(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?): Int = memScoped { DecryptBundle(inputStream?.getPointer(this), outputStream?.getPointer(this), keyInfo?.getPointer(this)) }
    fun CreateEncryptedBundleWriter(outputStream: CPointer<*>?, bundleVersion: ULong, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, bundleWriter: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_9(ptr, outputStream, bundleVersion, settings, keyInfo, exemptedFiles, bundleWriter))
    fun CreateEncryptedBundleWriter(outputStream: CValuesRef<*>?, bundleVersion: ULong, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, bundleWriter: CValuesRef<*>?): Int = memScoped { CreateEncryptedBundleWriter(outputStream?.getPointer(this), bundleVersion, settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), bundleWriter?.getPointer(this)) }
    fun CreateEncryptedBundleReader(inputStream: CPointer<*>?, keyInfo: CPointer<*>?, bundleReader: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory_10(ptr, inputStream, keyInfo, bundleReader))
    fun CreateEncryptedBundleReader(inputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?, bundleReader: CValuesRef<*>?): Int = memScoped { CreateEncryptedBundleReader(inputStream?.getPointer(this), keyInfo?.getPointer(this), bundleReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80e8e04du, 0x8c88u, 0x44aeu, 0xa0117cadf6fb2e72uL)
    }
}

interface IAppxEncryptionFactoryImpl {
    fun EncryptPackage(inputStream: COpaquePointer?, outputStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?): Int
    fun DecryptPackage(inputStream: COpaquePointer?, outputStream: COpaquePointer?, keyInfo: COpaquePointer?): Int
    fun CreateEncryptedPackageWriter(outputStream: COpaquePointer?, manifestStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun CreateEncryptedPackageReader(inputStream: COpaquePointer?, keyInfo: COpaquePointer?, packageReader: COpaquePointer?): Int
    fun EncryptBundle(inputStream: COpaquePointer?, outputStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?): Int
    fun DecryptBundle(inputStream: COpaquePointer?, outputStream: COpaquePointer?, keyInfo: COpaquePointer?): Int
    fun CreateEncryptedBundleWriter(outputStream: COpaquePointer?, bundleVersion: ULong, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, bundleWriter: COpaquePointer?): Int
    fun CreateEncryptedBundleReader(inputStream: COpaquePointer?, keyInfo: COpaquePointer?, bundleReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80e8e04du, 0x8c88u, 0x44aeu, 0xa0117cadf6fb2e72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80e8e04du, 0x8c88u, 0x44aeu, 0xa0117cadf6fb2e72uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).EncryptPackage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).DecryptPackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).CreateEncryptedPackageWriter(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).CreateEncryptedPackageReader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).EncryptBundle(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).DecryptBundle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).CreateEncryptedBundleWriter(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactoryImpl).CreateEncryptedBundleReader(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxEncryptionFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IAppxEncryptionFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateEncryptedPackageWriter(outputStream: CPointer<*>?, manifestStream: CPointer<*>?, contentGroupMapStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory2_3(ptr, outputStream, manifestStream, contentGroupMapStream, settings, keyInfo, exemptedFiles, packageWriter))
    fun CreateEncryptedPackageWriter(outputStream: CValuesRef<*>?, manifestStream: CValuesRef<*>?, contentGroupMapStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreateEncryptedPackageWriter(outputStream?.getPointer(this), manifestStream?.getPointer(this), contentGroupMapStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), packageWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1b11eeeu, 0xc4bau, 0x4ab2u, 0xa55dd015fe8ff64fuL)
    }
}

interface IAppxEncryptionFactory2Impl {
    fun CreateEncryptedPackageWriter(outputStream: COpaquePointer?, manifestStream: COpaquePointer?, contentGroupMapStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, packageWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1b11eeeu, 0xc4bau, 0x4ab2u, 0xa55dd015fe8ff64fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc1b11eeeu, 0xc4bau, 0x4ab2u, 0xa55dd015fe8ff64fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory2Impl).CreateEncryptedPackageWriter(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIAppxEncryptionFactory3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppxEncryptionFactory3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIAppxEncryptionFactory3_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppxEncryptionFactory3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), address(a4), address(a5))

open class IAppxEncryptionFactory3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EncryptPackage(inputStream: CPointer<*>?, outputStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory3_3(ptr, inputStream, outputStream, settings, keyInfo, exemptedFiles))
    fun EncryptPackage(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?): Int = memScoped { EncryptPackage(inputStream?.getPointer(this), outputStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this)) }
    fun CreateEncryptedPackageWriter(outputStream: CPointer<*>?, manifestStream: CPointer<*>?, contentGroupMapStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory3_4(ptr, outputStream, manifestStream, contentGroupMapStream, settings, keyInfo, exemptedFiles, packageWriter))
    fun CreateEncryptedPackageWriter(outputStream: CValuesRef<*>?, manifestStream: CValuesRef<*>?, contentGroupMapStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreateEncryptedPackageWriter(outputStream?.getPointer(this), manifestStream?.getPointer(this), contentGroupMapStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), packageWriter?.getPointer(this)) }
    fun EncryptBundle(inputStream: CPointer<*>?, outputStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory3_5(ptr, inputStream, outputStream, settings, keyInfo, exemptedFiles))
    fun EncryptBundle(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?): Int = memScoped { EncryptBundle(inputStream?.getPointer(this), outputStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this)) }
    fun CreateEncryptedBundleWriter(outputStream: CPointer<*>?, bundleVersion: ULong, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, bundleWriter: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory3_6(ptr, outputStream, bundleVersion, settings, keyInfo, exemptedFiles, bundleWriter))
    fun CreateEncryptedBundleWriter(outputStream: CValuesRef<*>?, bundleVersion: ULong, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, bundleWriter: CValuesRef<*>?): Int = memScoped { CreateEncryptedBundleWriter(outputStream?.getPointer(this), bundleVersion, settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), bundleWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9edca37u, 0xcd64u, 0x47d6u, 0xb7e81cb11d4f7e05uL)
    }
}

interface IAppxEncryptionFactory3Impl {
    fun EncryptPackage(inputStream: COpaquePointer?, outputStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?): Int
    fun CreateEncryptedPackageWriter(outputStream: COpaquePointer?, manifestStream: COpaquePointer?, contentGroupMapStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun EncryptBundle(inputStream: COpaquePointer?, outputStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?): Int
    fun CreateEncryptedBundleWriter(outputStream: COpaquePointer?, bundleVersion: ULong, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, bundleWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9edca37u, 0xcd64u, 0x47d6u, 0xb7e81cb11d4f7e05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9edca37u, 0xcd64u, 0x47d6u, 0xb7e81cb11d4f7e05uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory3Impl).EncryptPackage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory3Impl).CreateEncryptedPackageWriter(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory3Impl).EncryptBundle(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory3Impl).CreateEncryptedBundleWriter(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIAppxEncryptionFactory4_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toLong())

open class IAppxEncryptionFactory4(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EncryptPackage(inputStream: CPointer<*>?, outputStream: CPointer<*>?, settings: CPointer<*>?, keyInfo: CPointer<*>?, exemptedFiles: CPointer<*>?, memoryLimit: ULong): Int = checkHresult(abiIAppxEncryptionFactory4_3(ptr, inputStream, outputStream, settings, keyInfo, exemptedFiles, memoryLimit))
    fun EncryptPackage(inputStream: CValuesRef<*>?, outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?, exemptedFiles: CValuesRef<*>?, memoryLimit: ULong): Int = memScoped { EncryptPackage(inputStream?.getPointer(this), outputStream?.getPointer(this), settings?.getPointer(this), keyInfo?.getPointer(this), exemptedFiles?.getPointer(this), memoryLimit) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa879611fu, 0x12fdu, 0x41feu, 0x85d506ae779bbaf5uL)
    }
}

interface IAppxEncryptionFactory4Impl {
    fun EncryptPackage(inputStream: COpaquePointer?, outputStream: COpaquePointer?, settings: COpaquePointer?, keyInfo: COpaquePointer?, exemptedFiles: COpaquePointer?, memoryLimit: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa879611fu, 0x12fdu, 0x41feu, 0x85d506ae779bbaf5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa879611fu, 0x12fdu, 0x41feu, 0x85d506ae779bbaf5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong -> implemented(self) { (it as IAppxEncryptionFactory4Impl).EncryptPackage(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIAppxEncryptionFactory5_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppxEncryptionFactory5_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IAppxEncryptionFactory5(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateEncryptedPackageReader2(inputStream: CPointer<*>?, keyInfo: CPointer<*>?, expectedDigest: CPointer<*>?, packageReader: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory5_3(ptr, inputStream, keyInfo, expectedDigest, packageReader))
    fun CreateEncryptedPackageReader2(inputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, packageReader: CValuesRef<*>?): Int = memScoped { CreateEncryptedPackageReader2(inputStream?.getPointer(this), keyInfo?.getPointer(this), expectedDigest?.getPointer(this), packageReader?.getPointer(this)) }
    fun CreateEncryptedBundleReader2(inputStream: CPointer<*>?, keyInfo: CPointer<*>?, expectedDigest: CPointer<*>?, bundleReader: CPointer<*>?): Int = checkHresult(abiIAppxEncryptionFactory5_4(ptr, inputStream, keyInfo, expectedDigest, bundleReader))
    fun CreateEncryptedBundleReader2(inputStream: CValuesRef<*>?, keyInfo: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, bundleReader: CValuesRef<*>?): Int = memScoped { CreateEncryptedBundleReader2(inputStream?.getPointer(this), keyInfo?.getPointer(this), expectedDigest?.getPointer(this), bundleReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68d6e77au, 0xf446u, 0x480fu, 0xb0f0d91a24c60746uL)
    }
}

interface IAppxEncryptionFactory5Impl {
    fun CreateEncryptedPackageReader2(inputStream: COpaquePointer?, keyInfo: COpaquePointer?, expectedDigest: COpaquePointer?, packageReader: COpaquePointer?): Int
    fun CreateEncryptedBundleReader2(inputStream: COpaquePointer?, keyInfo: COpaquePointer?, expectedDigest: COpaquePointer?, bundleReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68d6e77au, 0xf446u, 0x480fu, 0xb0f0d91a24c60746uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68d6e77au, 0xf446u, 0x480fu, 0xb0f0d91a24c60746uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory5Impl).CreateEncryptedPackageReader2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAppxEncryptionFactory5Impl).CreateEncryptedBundleReader2(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAppxFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePackageWriter(outputStream: CPointer<*>?, settings: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIAppxFactory_3(ptr, outputStream, settings, packageWriter))
    fun CreatePackageWriter(outputStream: CValuesRef<*>?, settings: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreatePackageWriter(outputStream?.getPointer(this), settings?.getPointer(this), packageWriter?.getPointer(this)) }
    fun CreatePackageReader(inputStream: CPointer<*>?, packageReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory_4(ptr, inputStream, packageReader))
    fun CreatePackageReader(inputStream: CValuesRef<*>?, packageReader: CValuesRef<*>?): Int = memScoped { CreatePackageReader(inputStream?.getPointer(this), packageReader?.getPointer(this)) }
    fun CreateManifestReader(inputStream: CPointer<*>?, manifestReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory_5(ptr, inputStream, manifestReader))
    fun CreateManifestReader(inputStream: CValuesRef<*>?, manifestReader: CValuesRef<*>?): Int = memScoped { CreateManifestReader(inputStream?.getPointer(this), manifestReader?.getPointer(this)) }
    fun CreateBlockMapReader(inputStream: CPointer<*>?, blockMapReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory_6(ptr, inputStream, blockMapReader))
    fun CreateBlockMapReader(inputStream: CValuesRef<*>?, blockMapReader: CValuesRef<*>?): Int = memScoped { CreateBlockMapReader(inputStream?.getPointer(this), blockMapReader?.getPointer(this)) }
    fun CreateValidatedBlockMapReader(blockMapStream: CPointer<*>?, signatureFileName: CPointer<*>?, blockMapReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory_7(ptr, blockMapStream, signatureFileName, blockMapReader))
    fun CreateValidatedBlockMapReader(blockMapStream: CValuesRef<*>?, signatureFileName: CValuesRef<*>?, blockMapReader: CValuesRef<*>?): Int = memScoped { CreateValidatedBlockMapReader(blockMapStream?.getPointer(this), signatureFileName?.getPointer(this), blockMapReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeb94909u, 0xe451u, 0x438bu, 0xb5a7d79e767b75d8uL)
    }
}

interface IAppxFactoryImpl {
    fun CreatePackageWriter(outputStream: COpaquePointer?, settings: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun CreatePackageReader(inputStream: COpaquePointer?, packageReader: COpaquePointer?): Int
    fun CreateManifestReader(inputStream: COpaquePointer?, manifestReader: COpaquePointer?): Int
    fun CreateBlockMapReader(inputStream: COpaquePointer?, blockMapReader: COpaquePointer?): Int
    fun CreateValidatedBlockMapReader(blockMapStream: COpaquePointer?, signatureFileName: COpaquePointer?, blockMapReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeb94909u, 0xe451u, 0x438bu, 0xb5a7d79e767b75d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbeb94909u, 0xe451u, 0x438bu, 0xb5a7d79e767b75d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactoryImpl).CreatePackageWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactoryImpl).CreatePackageReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactoryImpl).CreateManifestReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactoryImpl).CreateBlockMapReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactoryImpl).CreateValidatedBlockMapReader(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxFactory2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxFactory2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateContentGroupMapReader(inputStream: CPointer<*>?, contentGroupMapReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory2_3(ptr, inputStream, contentGroupMapReader))
    fun CreateContentGroupMapReader(inputStream: CValuesRef<*>?, contentGroupMapReader: CValuesRef<*>?): Int = memScoped { CreateContentGroupMapReader(inputStream?.getPointer(this), contentGroupMapReader?.getPointer(this)) }
    fun CreateSourceContentGroupMapReader(inputStream: CPointer<*>?, reader: CPointer<*>?): Int = checkHresult(abiIAppxFactory2_4(ptr, inputStream, reader))
    fun CreateSourceContentGroupMapReader(inputStream: CValuesRef<*>?, reader: CValuesRef<*>?): Int = memScoped { CreateSourceContentGroupMapReader(inputStream?.getPointer(this), reader?.getPointer(this)) }
    fun CreateContentGroupMapWriter(stream: CPointer<*>?, contentGroupMapWriter: CPointer<*>?): Int = checkHresult(abiIAppxFactory2_5(ptr, stream, contentGroupMapWriter))
    fun CreateContentGroupMapWriter(stream: CValuesRef<*>?, contentGroupMapWriter: CValuesRef<*>?): Int = memScoped { CreateContentGroupMapWriter(stream?.getPointer(this), contentGroupMapWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1346df2u, 0xc282u, 0x4e22u, 0xb918743a929a8d55uL)
    }
}

interface IAppxFactory2Impl {
    fun CreateContentGroupMapReader(inputStream: COpaquePointer?, contentGroupMapReader: COpaquePointer?): Int
    fun CreateSourceContentGroupMapReader(inputStream: COpaquePointer?, reader: COpaquePointer?): Int
    fun CreateContentGroupMapWriter(stream: COpaquePointer?, contentGroupMapWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1346df2u, 0xc282u, 0x4e22u, 0xb918743a929a8d55uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1346df2u, 0xc282u, 0x4e22u, 0xb918743a929a8d55uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactory2Impl).CreateContentGroupMapReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactory2Impl).CreateSourceContentGroupMapReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxFactory2Impl).CreateContentGroupMapWriter(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxFactory3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxFactory3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxFactory3_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxFactory3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePackageReader2(inputStream: CPointer<*>?, expectedDigest: CPointer<*>?, packageReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory3_3(ptr, inputStream, expectedDigest, packageReader))
    fun CreatePackageReader2(inputStream: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, packageReader: CValuesRef<*>?): Int = memScoped { CreatePackageReader2(inputStream?.getPointer(this), expectedDigest?.getPointer(this), packageReader?.getPointer(this)) }
    fun CreateManifestReader2(inputStream: CPointer<*>?, expectedDigest: CPointer<*>?, manifestReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory3_4(ptr, inputStream, expectedDigest, manifestReader))
    fun CreateManifestReader2(inputStream: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, manifestReader: CValuesRef<*>?): Int = memScoped { CreateManifestReader2(inputStream?.getPointer(this), expectedDigest?.getPointer(this), manifestReader?.getPointer(this)) }
    fun CreateAppInstallerReader(inputStream: CPointer<*>?, expectedDigest: CPointer<*>?, appInstallerReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory3_5(ptr, inputStream, expectedDigest, appInstallerReader))
    fun CreateAppInstallerReader(inputStream: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, appInstallerReader: CValuesRef<*>?): Int = memScoped { CreateAppInstallerReader(inputStream?.getPointer(this), expectedDigest?.getPointer(this), appInstallerReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x776b2c05u, 0xe21du, 0x4e24u, 0xba1acd529a8bfdbbuL)
    }
}

interface IAppxFactory3Impl {
    fun CreatePackageReader2(inputStream: COpaquePointer?, expectedDigest: COpaquePointer?, packageReader: COpaquePointer?): Int
    fun CreateManifestReader2(inputStream: COpaquePointer?, expectedDigest: COpaquePointer?, manifestReader: COpaquePointer?): Int
    fun CreateAppInstallerReader(inputStream: COpaquePointer?, expectedDigest: COpaquePointer?, appInstallerReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x776b2c05u, 0xe21du, 0x4e24u, 0xba1acd529a8bfdbbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x776b2c05u, 0xe21du, 0x4e24u, 0xba1acd529a8bfdbbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactory3Impl).CreatePackageReader2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactory3Impl).CreateManifestReader2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactory3Impl).CreateAppInstallerReader(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxFactory4_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAppxFactory4(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePackageReaderFromSourceUri(uri: CPointer<*>?, expectedDigest: CPointer<*>?, packageReader: CPointer<*>?): Int = checkHresult(abiIAppxFactory4_3(ptr, uri, expectedDigest, packageReader))
    fun CreatePackageReaderFromSourceUri(uri: CValuesRef<*>?, expectedDigest: CValuesRef<*>?, packageReader: CValuesRef<*>?): Int = memScoped { CreatePackageReaderFromSourceUri(uri?.getPointer(this), expectedDigest?.getPointer(this), packageReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92e50000u, 0x6934u, 0x4c8du, 0xb472229d431daddfuL)
    }
}

interface IAppxFactory4Impl {
    fun CreatePackageReaderFromSourceUri(uri: COpaquePointer?, expectedDigest: COpaquePointer?, packageReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92e50000u, 0x6934u, 0x4c8du, 0xb472229d431daddfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92e50000u, 0x6934u, 0x4c8du, 0xb472229d431daddfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxFactory4Impl).CreatePackageReaderFromSourceUri(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxFile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCompressionOption(compressionOption: CPointer<*>?): Int = checkHresult(abiIAppxFile_3(ptr, compressionOption))
    fun GetCompressionOption(compressionOption: CValuesRef<*>?): Int = memScoped { GetCompressionOption(compressionOption?.getPointer(this)) }
    fun GetContentType(contentType: CPointer<*>?): Int = checkHresult(abiIAppxFile_4(ptr, contentType))
    fun GetContentType(contentType: CValuesRef<*>?): Int = memScoped { GetContentType(contentType?.getPointer(this)) }
    fun GetName(fileName: CPointer<*>?): Int = checkHresult(abiIAppxFile_5(ptr, fileName))
    fun GetName(fileName: CValuesRef<*>?): Int = memScoped { GetName(fileName?.getPointer(this)) }
    fun GetSize(size: CPointer<*>?): Int = checkHresult(abiIAppxFile_6(ptr, size))
    fun GetSize(size: CValuesRef<*>?): Int = memScoped { GetSize(size?.getPointer(this)) }
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIAppxFile_7(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91df827bu, 0x94fdu, 0x468fu, 0x827b57f41b2f6f2euL)
    }
}

interface IAppxFileImpl {
    fun GetCompressionOption(compressionOption: COpaquePointer?): Int
    fun GetContentType(contentType: COpaquePointer?): Int
    fun GetName(fileName: COpaquePointer?): Int
    fun GetSize(size: COpaquePointer?): Int
    fun GetStream(stream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91df827bu, 0x94fdu, 0x468fu, 0x827b57f41b2f6f2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91df827bu, 0x94fdu, 0x468fu, 0x827b57f41b2f6f2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFileImpl).GetCompressionOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFileImpl).GetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFileImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFileImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFileImpl).GetStream(a0) } },
            ))
        }
    }
}

private fun abiIAppxFile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxFile2(ptr: COpaquePointer) : IAppxFile(ptr) {
    fun GetBlockSize(blockSize: CPointer<*>?): Int = checkHresult(abiIAppxFile2_8(ptr, blockSize))
    fun GetBlockSize(blockSize: CValuesRef<*>?): Int = memScoped { GetBlockSize(blockSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc830b3cu, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL)
    }
}

interface IAppxFile2Impl : IAppxFileImpl {
    fun GetBlockSize(blockSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc830b3cu, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc830b3cu, 0x40e9u, 0x11eeu, 0xbe560242ac120002uL), guidOf(0x91df827bu, 0x94fdu, 0x468fu, 0x827b57f41b2f6f2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetCompressionOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFile2Impl).GetBlockSize(a0) } },
            ))
        }
    }
}

private fun abiIAppxFilesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFilesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxFilesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxFilesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(file: CPointer<*>?): Int = checkHresult(abiIAppxFilesEnumerator_3(ptr, file))
    fun GetCurrent(file: CValuesRef<*>?): Int = memScoped { GetCurrent(file?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxFilesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxFilesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf007eeafu, 0x9831u, 0x411cu, 0x9847917cdc62d1feuL)
    }
}

interface IAppxFilesEnumeratorImpl {
    fun GetCurrent(file: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf007eeafu, 0x9831u, 0x411cu, 0x9847917cdc62d1feuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf007eeafu, 0x9831u, 0x411cu, 0x9847917cdc62d1feuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFilesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFilesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxFilesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestApplication_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxManifestApplication_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestApplication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStringValue(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIAppxManifestApplication_3(ptr, name, value0))
    fun GetStringValue(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetStringValue(name?.getPointer(this), value0?.getPointer(this)) }
    fun GetAppUserModelId(appUserModelId: CPointer<*>?): Int = checkHresult(abiIAppxManifestApplication_4(ptr, appUserModelId))
    fun GetAppUserModelId(appUserModelId: CValuesRef<*>?): Int = memScoped { GetAppUserModelId(appUserModelId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da89bf4u, 0x3773u, 0x46beu, 0xb6507e744863b7e8uL)
    }
}

interface IAppxManifestApplicationImpl {
    fun GetStringValue(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetAppUserModelId(appUserModelId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da89bf4u, 0x3773u, 0x46beu, 0xb6507e744863b7e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5da89bf4u, 0x3773u, 0x46beu, 0xb6507e744863b7e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestApplicationImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestApplicationImpl).GetAppUserModelId(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestApplicationsEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestApplicationsEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestApplicationsEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestApplicationsEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(application: CPointer<*>?): Int = checkHresult(abiIAppxManifestApplicationsEnumerator_3(ptr, application))
    fun GetCurrent(application: CValuesRef<*>?): Int = memScoped { GetCurrent(application?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestApplicationsEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestApplicationsEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eb8a55au, 0xf04bu, 0x4d0du, 0x808d686185d4847auL)
    }
}

interface IAppxManifestApplicationsEnumeratorImpl {
    fun GetCurrent(application: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eb8a55au, 0xf04bu, 0x4d0du, 0x808d686185d4847auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9eb8a55au, 0xf04bu, 0x4d0du, 0x808d686185d4847auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestApplicationsEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestApplicationsEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestApplicationsEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestCapabilitiesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestCapabilitiesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestCapabilitiesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestCapabilitiesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(capability: CPointer<*>?): Int = checkHresult(abiIAppxManifestCapabilitiesEnumerator_3(ptr, capability))
    fun GetCurrent(capability: CValuesRef<*>?): Int = memScoped { GetCurrent(capability?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestCapabilitiesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestCapabilitiesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d22258u, 0xf470u, 0x42c1u, 0xb2918361c5437e41uL)
    }
}

interface IAppxManifestCapabilitiesEnumeratorImpl {
    fun GetCurrent(capability: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11d22258u, 0xf470u, 0x42c1u, 0xb2918361c5437e41uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11d22258u, 0xf470u, 0x42c1u, 0xb2918361c5437e41uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestCapabilitiesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestCapabilitiesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestCapabilitiesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestDeviceCapabilitiesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDeviceCapabilitiesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDeviceCapabilitiesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestDeviceCapabilitiesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(deviceCapability: CPointer<*>?): Int = checkHresult(abiIAppxManifestDeviceCapabilitiesEnumerator_3(ptr, deviceCapability))
    fun GetCurrent(deviceCapability: CValuesRef<*>?): Int = memScoped { GetCurrent(deviceCapability?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestDeviceCapabilitiesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestDeviceCapabilitiesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30204541u, 0x427bu, 0x4a1cu, 0xbacf655bf463a540uL)
    }
}

interface IAppxManifestDeviceCapabilitiesEnumeratorImpl {
    fun GetCurrent(deviceCapability: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30204541u, 0x427bu, 0x4a1cu, 0xbacf655bf463a540uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30204541u, 0x427bu, 0x4a1cu, 0xbacf655bf463a540uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDeviceCapabilitiesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDeviceCapabilitiesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDeviceCapabilitiesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestDriverConstraint_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverConstraint_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverConstraint_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestDriverConstraint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraint_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetMinVersion(minVersion: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraint_4(ptr, minVersion))
    fun GetMinVersion(minVersion: CValuesRef<*>?): Int = memScoped { GetMinVersion(minVersion?.getPointer(this)) }
    fun GetMinDate(minDate: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraint_5(ptr, minDate))
    fun GetMinDate(minDate: CValuesRef<*>?): Int = memScoped { GetMinDate(minDate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc031bee4u, 0xbbccu, 0x48eau, 0xa237c34045c80a07uL)
    }
}

interface IAppxManifestDriverConstraintImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetMinVersion(minVersion: COpaquePointer?): Int
    fun GetMinDate(minDate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc031bee4u, 0xbbccu, 0x48eau, 0xa237c34045c80a07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc031bee4u, 0xbbccu, 0x48eau, 0xa237c34045c80a07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintImpl).GetMinVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintImpl).GetMinDate(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestDriverConstraintsEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverConstraintsEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverConstraintsEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestDriverConstraintsEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(driverConstraint: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraintsEnumerator_3(ptr, driverConstraint))
    fun GetCurrent(driverConstraint: CValuesRef<*>?): Int = memScoped { GetCurrent(driverConstraint?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraintsEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverConstraintsEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd402b2d1u, 0xf600u, 0x49e0u, 0x95e6975d8da13d89uL)
    }
}

interface IAppxManifestDriverConstraintsEnumeratorImpl {
    fun GetCurrent(driverConstraint: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd402b2d1u, 0xf600u, 0x49e0u, 0x95e6975d8da13d89uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd402b2d1u, 0xf600u, 0x49e0u, 0x95e6975d8da13d89uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintsEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintsEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverConstraintsEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestDriverDependenciesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverDependenciesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestDriverDependenciesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestDriverDependenciesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(driverDependency: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverDependenciesEnumerator_3(ptr, driverDependency))
    fun GetCurrent(driverDependency: CValuesRef<*>?): Int = memScoped { GetCurrent(driverDependency?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverDependenciesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverDependenciesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe039db2u, 0x467fu, 0x4755u, 0x84048f5eb6865b33uL)
    }
}

interface IAppxManifestDriverDependenciesEnumeratorImpl {
    fun GetCurrent(driverDependency: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe039db2u, 0x467fu, 0x4755u, 0x84048f5eb6865b33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfe039db2u, 0x467fu, 0x4755u, 0x84048f5eb6865b33uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverDependenciesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverDependenciesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverDependenciesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestDriverDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestDriverDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDriverConstraints(driverConstraints: CPointer<*>?): Int = checkHresult(abiIAppxManifestDriverDependency_3(ptr, driverConstraints))
    fun GetDriverConstraints(driverConstraints: CValuesRef<*>?): Int = memScoped { GetDriverConstraints(driverConstraints?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1210cb94u, 0x5a92u, 0x4602u, 0xbe2479f318af4af9uL)
    }
}

interface IAppxManifestDriverDependencyImpl {
    fun GetDriverConstraints(driverConstraints: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1210cb94u, 0x5a92u, 0x4602u, 0xbe2479f318af4af9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1210cb94u, 0x5a92u, 0x4602u, 0xbe2479f318af4af9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestDriverDependencyImpl).GetDriverConstraints(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestHostRuntimeDependenciesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestHostRuntimeDependenciesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestHostRuntimeDependenciesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestHostRuntimeDependenciesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(hostRuntimeDependency: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependenciesEnumerator_3(ptr, hostRuntimeDependency))
    fun GetCurrent(hostRuntimeDependency: CValuesRef<*>?): Int = memScoped { GetCurrent(hostRuntimeDependency?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependenciesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependenciesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6427a646u, 0x7f49u, 0x433eu, 0xb1a60da309f6885auL)
    }
}

interface IAppxManifestHostRuntimeDependenciesEnumeratorImpl {
    fun GetCurrent(hostRuntimeDependency: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6427a646u, 0x7f49u, 0x433eu, 0xb1a60da309f6885auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6427a646u, 0x7f49u, 0x433eu, 0xb1a60da309f6885auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependenciesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependenciesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependenciesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestHostRuntimeDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestHostRuntimeDependency_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestHostRuntimeDependency_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestHostRuntimeDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependency_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetPublisher(publisher: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependency_4(ptr, publisher))
    fun GetPublisher(publisher: CValuesRef<*>?): Int = memScoped { GetPublisher(publisher?.getPointer(this)) }
    fun GetMinVersion(minVersion: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependency_5(ptr, minVersion))
    fun GetMinVersion(minVersion: CValuesRef<*>?): Int = memScoped { GetMinVersion(minVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3455d234u, 0x8414u, 0x410du, 0x95c77b35255b8391uL)
    }
}

interface IAppxManifestHostRuntimeDependencyImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetPublisher(publisher: COpaquePointer?): Int
    fun GetMinVersion(minVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3455d234u, 0x8414u, 0x410du, 0x95c77b35255b8391uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3455d234u, 0x8414u, 0x410du, 0x95c77b35255b8391uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependencyImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependencyImpl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependencyImpl).GetMinVersion(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestHostRuntimeDependency2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestHostRuntimeDependency2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageFamilyName(packageFamilyName: CPointer<*>?): Int = checkHresult(abiIAppxManifestHostRuntimeDependency2_3(ptr, packageFamilyName))
    fun GetPackageFamilyName(packageFamilyName: CValuesRef<*>?): Int = memScoped { GetPackageFamilyName(packageFamilyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc26f23a8u, 0xee10u, 0x4ad6u, 0xb8982b4d7aebfe6auL)
    }
}

interface IAppxManifestHostRuntimeDependency2Impl {
    fun GetPackageFamilyName(packageFamilyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc26f23a8u, 0xee10u, 0x4ad6u, 0xb8982b4d7aebfe6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc26f23a8u, 0xee10u, 0x4ad6u, 0xb8982b4d7aebfe6auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestHostRuntimeDependency2Impl).GetPackageFamilyName(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestMainPackageDependenciesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestMainPackageDependenciesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestMainPackageDependenciesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestMainPackageDependenciesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(mainPackageDependency: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependenciesEnumerator_3(ptr, mainPackageDependency))
    fun GetCurrent(mainPackageDependency: CValuesRef<*>?): Int = memScoped { GetCurrent(mainPackageDependency?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependenciesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependenciesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa99c4f00u, 0x51d2u, 0x4f0fu, 0xba467ed5255ebdffuL)
    }
}

interface IAppxManifestMainPackageDependenciesEnumeratorImpl {
    fun GetCurrent(mainPackageDependency: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa99c4f00u, 0x51d2u, 0x4f0fu, 0xba467ed5255ebdffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa99c4f00u, 0x51d2u, 0x4f0fu, 0xba467ed5255ebdffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependenciesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependenciesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependenciesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestMainPackageDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestMainPackageDependency_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestMainPackageDependency_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestMainPackageDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependency_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetPublisher(publisher: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependency_4(ptr, publisher))
    fun GetPublisher(publisher: CValuesRef<*>?): Int = memScoped { GetPublisher(publisher?.getPointer(this)) }
    fun GetPackageFamilyName(packageFamilyName: CPointer<*>?): Int = checkHresult(abiIAppxManifestMainPackageDependency_5(ptr, packageFamilyName))
    fun GetPackageFamilyName(packageFamilyName: CValuesRef<*>?): Int = memScoped { GetPackageFamilyName(packageFamilyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d0611cu, 0xbc29u, 0x46d5u, 0x97e284b9c79bd8aeuL)
    }
}

interface IAppxManifestMainPackageDependencyImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetPublisher(publisher: COpaquePointer?): Int
    fun GetPackageFamilyName(packageFamilyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d0611cu, 0xbc29u, 0x46d5u, 0x97e284b9c79bd8aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d0611cu, 0xbc29u, 0x46d5u, 0x97e284b9c79bd8aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependencyImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependencyImpl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestMainPackageDependencyImpl).GetPackageFamilyName(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestOSPackageDependenciesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestOSPackageDependenciesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestOSPackageDependenciesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestOSPackageDependenciesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(osPackageDependency: CPointer<*>?): Int = checkHresult(abiIAppxManifestOSPackageDependenciesEnumerator_3(ptr, osPackageDependency))
    fun GetCurrent(osPackageDependency: CValuesRef<*>?): Int = memScoped { GetCurrent(osPackageDependency?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestOSPackageDependenciesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestOSPackageDependenciesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb84e2fc3u, 0xf8ecu, 0x4bc1u, 0x8ae2156346f5ffeauL)
    }
}

interface IAppxManifestOSPackageDependenciesEnumeratorImpl {
    fun GetCurrent(osPackageDependency: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb84e2fc3u, 0xf8ecu, 0x4bc1u, 0x8ae2156346f5ffeauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb84e2fc3u, 0xf8ecu, 0x4bc1u, 0x8ae2156346f5ffeauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOSPackageDependenciesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOSPackageDependenciesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOSPackageDependenciesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestOSPackageDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestOSPackageDependency_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestOSPackageDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestOSPackageDependency_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetVersion(version: CPointer<*>?): Int = checkHresult(abiIAppxManifestOSPackageDependency_4(ptr, version))
    fun GetVersion(version: CValuesRef<*>?): Int = memScoped { GetVersion(version?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x154995eeu, 0x54a6u, 0x4f14u, 0xac97d8cf0519644buL)
    }
}

interface IAppxManifestOSPackageDependencyImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetVersion(version: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x154995eeu, 0x54a6u, 0x4f14u, 0xac97d8cf0519644buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x154995eeu, 0x54a6u, 0x4f14u, 0xac97d8cf0519644buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOSPackageDependencyImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOSPackageDependencyImpl).GetVersion(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestOptionalPackageInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestOptionalPackageInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestOptionalPackageInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsOptionalPackage(isOptionalPackage: CPointer<*>?): Int = checkHresult(abiIAppxManifestOptionalPackageInfo_3(ptr, isOptionalPackage))
    fun GetIsOptionalPackage(isOptionalPackage: CValuesRef<*>?): Int = memScoped { GetIsOptionalPackage(isOptionalPackage?.getPointer(this)) }
    fun GetMainPackageName(mainPackageName: CPointer<*>?): Int = checkHresult(abiIAppxManifestOptionalPackageInfo_4(ptr, mainPackageName))
    fun GetMainPackageName(mainPackageName: CValuesRef<*>?): Int = memScoped { GetMainPackageName(mainPackageName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2634847du, 0x5b5du, 0x4fe5u, 0xa243002ff95edc7euL)
    }
}

interface IAppxManifestOptionalPackageInfoImpl {
    fun GetIsOptionalPackage(isOptionalPackage: COpaquePointer?): Int
    fun GetMainPackageName(mainPackageName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2634847du, 0x5b5du, 0x4fe5u, 0xa243002ff95edc7euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2634847du, 0x5b5du, 0x4fe5u, 0xa243002ff95edc7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOptionalPackageInfoImpl).GetIsOptionalPackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestOptionalPackageInfoImpl).GetMainPackageName(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageDependenciesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageDependenciesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageDependenciesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageDependenciesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(dependency: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependenciesEnumerator_3(ptr, dependency))
    fun GetCurrent(dependency: CValuesRef<*>?): Int = memScoped { GetCurrent(dependency?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependenciesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependenciesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb43bbcf9u, 0x65a6u, 0x42ddu, 0xbac08c6741e7f5a4uL)
    }
}

interface IAppxManifestPackageDependenciesEnumeratorImpl {
    fun GetCurrent(dependency: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb43bbcf9u, 0x65a6u, 0x42ddu, 0xbac08c6741e7f5a4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb43bbcf9u, 0x65a6u, 0x42ddu, 0xbac08c6741e7f5a4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependenciesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependenciesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependenciesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageDependency_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageDependency_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageDependency_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageDependency(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependency_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetPublisher(publisher: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependency_4(ptr, publisher))
    fun GetPublisher(publisher: CValuesRef<*>?): Int = memScoped { GetPublisher(publisher?.getPointer(this)) }
    fun GetMinVersion(minVersion: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependency_5(ptr, minVersion))
    fun GetMinVersion(minVersion: CValuesRef<*>?): Int = memScoped { GetMinVersion(minVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4946b59u, 0x733eu, 0x43f0u, 0xa7243bde4c1285a0uL)
    }
}

interface IAppxManifestPackageDependencyImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetPublisher(publisher: COpaquePointer?): Int
    fun GetMinVersion(minVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4946b59u, 0x733eu, 0x43f0u, 0xa7243bde4c1285a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4946b59u, 0x733eu, 0x43f0u, 0xa7243bde4c1285a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependencyImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependencyImpl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependencyImpl).GetMinVersion(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageDependency2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageDependency2(ptr: COpaquePointer) : IAppxManifestPackageDependency(ptr) {
    fun GetMaxMajorVersionTested(maxMajorVersionTested: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependency2_6(ptr, maxMajorVersionTested))
    fun GetMaxMajorVersionTested(maxMajorVersionTested: CValuesRef<*>?): Int = memScoped { GetMaxMajorVersionTested(maxMajorVersionTested?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdda0b713u, 0xf3ffu, 0x49d3u, 0x898a2786780c5d98uL)
    }
}

interface IAppxManifestPackageDependency2Impl : IAppxManifestPackageDependencyImpl {
    fun GetMaxMajorVersionTested(maxMajorVersionTested: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdda0b713u, 0xf3ffu, 0x49d3u, 0x898a2786780c5d98uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdda0b713u, 0xf3ffu, 0x49d3u, 0x898a2786780c5d98uL), guidOf(0xe4946b59u, 0x733eu, 0x43f0u, 0xa7243bde4c1285a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependency2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependency2Impl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependency2Impl).GetMinVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependency2Impl).GetMaxMajorVersionTested(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageDependency3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageDependency3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsOptional(isOptional: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageDependency3_3(ptr, isOptional))
    fun GetIsOptional(isOptional: CValuesRef<*>?): Int = memScoped { GetIsOptional(isOptional?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ac56374u, 0x6198u, 0x4d6bu, 0x92e4749d5ab8a895uL)
    }
}

interface IAppxManifestPackageDependency3Impl {
    fun GetIsOptional(isOptional: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ac56374u, 0x6198u, 0x4d6bu, 0x92e4749d5ab8a895uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ac56374u, 0x6198u, 0x4d6bu, 0x92e4749d5ab8a895uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageDependency3Impl).GetIsOptional(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageId_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxManifestPackageId_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestPackageId_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageId(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetArchitecture(architecture: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_4(ptr, architecture))
    fun GetArchitecture(architecture: CValuesRef<*>?): Int = memScoped { GetArchitecture(architecture?.getPointer(this)) }
    fun GetPublisher(publisher: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_5(ptr, publisher))
    fun GetPublisher(publisher: CValuesRef<*>?): Int = memScoped { GetPublisher(publisher?.getPointer(this)) }
    fun GetVersion(packageVersion: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_6(ptr, packageVersion))
    fun GetVersion(packageVersion: CValuesRef<*>?): Int = memScoped { GetVersion(packageVersion?.getPointer(this)) }
    fun GetResourceId(resourceId: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_7(ptr, resourceId))
    fun GetResourceId(resourceId: CValuesRef<*>?): Int = memScoped { GetResourceId(resourceId?.getPointer(this)) }
    fun ComparePublisher(other: CPointer<*>?, isSame: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_8(ptr, other, isSame))
    fun ComparePublisher(other: CValuesRef<*>?, isSame: CValuesRef<*>?): Int = memScoped { ComparePublisher(other?.getPointer(this), isSame?.getPointer(this)) }
    fun GetPackageFullName(packageFullName: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_9(ptr, packageFullName))
    fun GetPackageFullName(packageFullName: CValuesRef<*>?): Int = memScoped { GetPackageFullName(packageFullName?.getPointer(this)) }
    fun GetPackageFamilyName(packageFamilyName: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId_10(ptr, packageFamilyName))
    fun GetPackageFamilyName(packageFamilyName: CValuesRef<*>?): Int = memScoped { GetPackageFamilyName(packageFamilyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x283ce2d7u, 0x7153u, 0x4a91u, 0x96497a0f7240945fuL)
    }
}

interface IAppxManifestPackageIdImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetArchitecture(architecture: COpaquePointer?): Int
    fun GetPublisher(publisher: COpaquePointer?): Int
    fun GetVersion(packageVersion: COpaquePointer?): Int
    fun GetResourceId(resourceId: COpaquePointer?): Int
    fun ComparePublisher(other: COpaquePointer?, isSame: COpaquePointer?): Int
    fun GetPackageFullName(packageFullName: COpaquePointer?): Int
    fun GetPackageFamilyName(packageFamilyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x283ce2d7u, 0x7153u, 0x4a91u, 0x96497a0f7240945fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x283ce2d7u, 0x7153u, 0x4a91u, 0x96497a0f7240945fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetArchitecture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetResourceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).ComparePublisher(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetPackageFullName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageIdImpl).GetPackageFamilyName(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestPackageId2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestPackageId2(ptr: COpaquePointer) : IAppxManifestPackageId(ptr) {
    fun GetArchitecture2(architecture: CPointer<*>?): Int = checkHresult(abiIAppxManifestPackageId2_11(ptr, architecture))
    fun GetArchitecture2(architecture: CValuesRef<*>?): Int = memScoped { GetArchitecture2(architecture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2256999du, 0xd617u, 0x42f1u, 0x880e0ba4542319d5uL)
    }
}

interface IAppxManifestPackageId2Impl : IAppxManifestPackageIdImpl {
    fun GetArchitecture2(architecture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2256999du, 0xd617u, 0x42f1u, 0x880e0ba4542319d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2256999du, 0xd617u, 0x42f1u, 0x880e0ba4542319d5uL), guidOf(0x283ce2d7u, 0x7153u, 0x4a91u, 0x96497a0f7240945fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetArchitecture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetPublisher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetResourceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).ComparePublisher(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetPackageFullName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetPackageFamilyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestPackageId2Impl).GetArchitecture2(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxManifestProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxManifestProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBoolValue(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIAppxManifestProperties_3(ptr, name, value0))
    fun GetBoolValue(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetBoolValue(name?.getPointer(this), value0?.getPointer(this)) }
    fun GetStringValue(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIAppxManifestProperties_4(ptr, name, value0))
    fun GetStringValue(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetStringValue(name?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3faf64du, 0xf26fu, 0x4b2cu, 0xaaf78fe7789b8bcauL)
    }
}

interface IAppxManifestPropertiesImpl {
    fun GetBoolValue(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetStringValue(name: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3faf64du, 0xf26fu, 0x4b2cu, 0xaaf78fe7789b8bcauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3faf64du, 0xf26fu, 0x4b2cu, 0xaaf78fe7789b8bcauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestPropertiesImpl).GetBoolValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestPropertiesImpl).GetStringValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxManifestQualifiedResource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestQualifiedResource_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestQualifiedResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestQualifiedResource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLanguage(language: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResource_3(ptr, language))
    fun GetLanguage(language: CValuesRef<*>?): Int = memScoped { GetLanguage(language?.getPointer(this)) }
    fun GetScale(scale: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResource_4(ptr, scale))
    fun GetScale(scale: CValuesRef<*>?): Int = memScoped { GetScale(scale?.getPointer(this)) }
    fun GetDXFeatureLevel(dxFeatureLevel: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResource_5(ptr, dxFeatureLevel))
    fun GetDXFeatureLevel(dxFeatureLevel: CValuesRef<*>?): Int = memScoped { GetDXFeatureLevel(dxFeatureLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b53a497u, 0x3c5cu, 0x48d1u, 0x9ea3bb7eac8cd7d4uL)
    }
}

interface IAppxManifestQualifiedResourceImpl {
    fun GetLanguage(language: COpaquePointer?): Int
    fun GetScale(scale: COpaquePointer?): Int
    fun GetDXFeatureLevel(dxFeatureLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b53a497u, 0x3c5cu, 0x48d1u, 0x9ea3bb7eac8cd7d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b53a497u, 0x3c5cu, 0x48d1u, 0x9ea3bb7eac8cd7d4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourceImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourceImpl).GetScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourceImpl).GetDXFeatureLevel(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestQualifiedResourcesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestQualifiedResourcesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestQualifiedResourcesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestQualifiedResourcesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(resource: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResourcesEnumerator_3(ptr, resource))
    fun GetCurrent(resource: CValuesRef<*>?): Int = memScoped { GetCurrent(resource?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResourcesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestQualifiedResourcesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ef6adfeu, 0x3762u, 0x4a8fu, 0x93732fc5d444c8d2uL)
    }
}

interface IAppxManifestQualifiedResourcesEnumeratorImpl {
    fun GetCurrent(resource: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ef6adfeu, 0x3762u, 0x4a8fu, 0x93732fc5d444c8d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ef6adfeu, 0x3762u, 0x4a8fu, 0x93732fc5d444c8d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourcesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourcesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestQualifiedResourcesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxManifestReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageId(packageId: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_3(ptr, packageId))
    fun GetPackageId(packageId: CValuesRef<*>?): Int = memScoped { GetPackageId(packageId?.getPointer(this)) }
    fun GetProperties(packageProperties: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_4(ptr, packageProperties))
    fun GetProperties(packageProperties: CValuesRef<*>?): Int = memScoped { GetProperties(packageProperties?.getPointer(this)) }
    fun GetPackageDependencies(dependencies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_5(ptr, dependencies))
    fun GetPackageDependencies(dependencies: CValuesRef<*>?): Int = memScoped { GetPackageDependencies(dependencies?.getPointer(this)) }
    fun GetCapabilities(capabilities: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_6(ptr, capabilities))
    fun GetCapabilities(capabilities: CValuesRef<*>?): Int = memScoped { GetCapabilities(capabilities?.getPointer(this)) }
    fun GetResources(resources: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_7(ptr, resources))
    fun GetResources(resources: CValuesRef<*>?): Int = memScoped { GetResources(resources?.getPointer(this)) }
    fun GetDeviceCapabilities(deviceCapabilities: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_8(ptr, deviceCapabilities))
    fun GetDeviceCapabilities(deviceCapabilities: CValuesRef<*>?): Int = memScoped { GetDeviceCapabilities(deviceCapabilities?.getPointer(this)) }
    fun GetPrerequisite(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_9(ptr, name, value0))
    fun GetPrerequisite(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetPrerequisite(name?.getPointer(this), value0?.getPointer(this)) }
    fun GetApplications(applications: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_10(ptr, applications))
    fun GetApplications(applications: CValuesRef<*>?): Int = memScoped { GetApplications(applications?.getPointer(this)) }
    fun GetStream(manifestStream: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader_11(ptr, manifestStream))
    fun GetStream(manifestStream: CValuesRef<*>?): Int = memScoped { GetStream(manifestStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)
    }
}

interface IAppxManifestReaderImpl {
    fun GetPackageId(packageId: COpaquePointer?): Int
    fun GetProperties(packageProperties: COpaquePointer?): Int
    fun GetPackageDependencies(dependencies: COpaquePointer?): Int
    fun GetCapabilities(capabilities: COpaquePointer?): Int
    fun GetResources(resources: COpaquePointer?): Int
    fun GetDeviceCapabilities(deviceCapabilities: COpaquePointer?): Int
    fun GetPrerequisite(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetApplications(applications: COpaquePointer?): Int
    fun GetStream(manifestStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetPackageDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetDeviceCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetPrerequisite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetApplications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReaderImpl).GetStream(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader2(ptr: COpaquePointer) : IAppxManifestReader(ptr) {
    fun GetQualifiedResources(resources: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader2_12(ptr, resources))
    fun GetQualifiedResources(resources: CValuesRef<*>?): Int = memScoped { GetQualifiedResources(resources?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd06f67bcu, 0xb31du, 0x4ebau, 0xa8af638e73e77b4duL)
    }
}

interface IAppxManifestReader2Impl : IAppxManifestReaderImpl {
    fun GetQualifiedResources(resources: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd06f67bcu, 0xb31du, 0x4ebau, 0xa8af638e73e77b4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd06f67bcu, 0xb31du, 0x4ebau, 0xa8af638e73e77b4duL), guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetPackageDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetDeviceCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetPrerequisite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetApplications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader2Impl).GetQualifiedResources(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader3_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppxManifestReader3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader3(ptr: COpaquePointer) : IAppxManifestReader2(ptr) {
    fun GetCapabilitiesByCapabilityClass(capabilityClass: Int, capabilities: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader3_13(ptr, capabilityClass, capabilities))
    fun GetCapabilitiesByCapabilityClass(capabilityClass: Int, capabilities: CValuesRef<*>?): Int = memScoped { GetCapabilitiesByCapabilityClass(capabilityClass, capabilities?.getPointer(this)) }
    fun GetTargetDeviceFamilies(targetDeviceFamilies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader3_14(ptr, targetDeviceFamilies))
    fun GetTargetDeviceFamilies(targetDeviceFamilies: CValuesRef<*>?): Int = memScoped { GetTargetDeviceFamilies(targetDeviceFamilies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc43825abu, 0x69b7u, 0x400au, 0x9709cc37f5a72d24uL)
    }
}

interface IAppxManifestReader3Impl : IAppxManifestReader2Impl {
    fun GetCapabilitiesByCapabilityClass(capabilityClass: Int, capabilities: COpaquePointer?): Int
    fun GetTargetDeviceFamilies(targetDeviceFamilies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc43825abu, 0x69b7u, 0x400au, 0x9709cc37f5a72d24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc43825abu, 0x69b7u, 0x400au, 0x9709cc37f5a72d24uL), guidOf(0xd06f67bcu, 0xb31du, 0x4ebau, 0xa8af638e73e77b4duL), guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetPackageDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetDeviceCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetPrerequisite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetApplications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetQualifiedResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetCapabilitiesByCapabilityClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader3Impl).GetTargetDeviceFamilies(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader4(ptr: COpaquePointer) : IAppxManifestReader3(ptr) {
    fun GetOptionalPackageInfo(optionalPackageInfo: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader4_15(ptr, optionalPackageInfo))
    fun GetOptionalPackageInfo(optionalPackageInfo: CValuesRef<*>?): Int = memScoped { GetOptionalPackageInfo(optionalPackageInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4579bb7cu, 0x741du, 0x4161u, 0xb5a147bd3b78ad9buL)
    }
}

interface IAppxManifestReader4Impl : IAppxManifestReader3Impl {
    fun GetOptionalPackageInfo(optionalPackageInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4579bb7cu, 0x741du, 0x4161u, 0xb5a147bd3b78ad9buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4579bb7cu, 0x741du, 0x4161u, 0xb5a147bd3b78ad9buL), guidOf(0xc43825abu, 0x69b7u, 0x400au, 0x9709cc37f5a72d24uL), guidOf(0xd06f67bcu, 0xb31du, 0x4ebau, 0xa8af638e73e77b4duL), guidOf(0x4e1bd148u, 0x55a0u, 0x4480u, 0xa3d115544710637cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetPackageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetPackageDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetDeviceCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetPrerequisite(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetApplications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetQualifiedResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetCapabilitiesByCapabilityClass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetTargetDeviceFamilies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader4Impl).GetOptionalPackageInfo(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader5_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader5(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMainPackageDependencies(mainPackageDependencies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader5_3(ptr, mainPackageDependencies))
    fun GetMainPackageDependencies(mainPackageDependencies: CValuesRef<*>?): Int = memScoped { GetMainPackageDependencies(mainPackageDependencies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d7ae132u, 0xa690u, 0x4c00u, 0xb75a6aae1feaac80uL)
    }
}

interface IAppxManifestReader5Impl {
    fun GetMainPackageDependencies(mainPackageDependencies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d7ae132u, 0xa690u, 0x4c00u, 0xb75a6aae1feaac80uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d7ae132u, 0xa690u, 0x4c00u, 0xb75a6aae1feaac80uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader5Impl).GetMainPackageDependencies(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader6_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader6(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader6_3(ptr, isNonQualifiedResourcePackage))
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: CValuesRef<*>?): Int = memScoped { GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34deaca4u, 0xd3c0u, 0x4e3eu, 0xb312e42625e3807euL)
    }
}

interface IAppxManifestReader6Impl {
    fun GetIsNonQualifiedResourcePackage(isNonQualifiedResourcePackage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34deaca4u, 0xd3c0u, 0x4e3eu, 0xb312e42625e3807euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34deaca4u, 0xd3c0u, 0x4e3eu, 0xb312e42625e3807euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader6Impl).GetIsNonQualifiedResourcePackage(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestReader7_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader7_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestReader7_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestReader7(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDriverDependencies(driverDependencies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader7_3(ptr, driverDependencies))
    fun GetDriverDependencies(driverDependencies: CValuesRef<*>?): Int = memScoped { GetDriverDependencies(driverDependencies?.getPointer(this)) }
    fun GetOSPackageDependencies(osPackageDependencies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader7_4(ptr, osPackageDependencies))
    fun GetOSPackageDependencies(osPackageDependencies: CValuesRef<*>?): Int = memScoped { GetOSPackageDependencies(osPackageDependencies?.getPointer(this)) }
    fun GetHostRuntimeDependencies(hostRuntimeDependencies: CPointer<*>?): Int = checkHresult(abiIAppxManifestReader7_5(ptr, hostRuntimeDependencies))
    fun GetHostRuntimeDependencies(hostRuntimeDependencies: CValuesRef<*>?): Int = memScoped { GetHostRuntimeDependencies(hostRuntimeDependencies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8efe6f27u, 0xce0u, 0x4988u, 0xb32d738eb63db3b7uL)
    }
}

interface IAppxManifestReader7Impl {
    fun GetDriverDependencies(driverDependencies: COpaquePointer?): Int
    fun GetOSPackageDependencies(osPackageDependencies: COpaquePointer?): Int
    fun GetHostRuntimeDependencies(hostRuntimeDependencies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8efe6f27u, 0xce0u, 0x4988u, 0xb32d738eb63db3b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8efe6f27u, 0xce0u, 0x4988u, 0xb32d738eb63db3b7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader7Impl).GetDriverDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader7Impl).GetOSPackageDependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestReader7Impl).GetHostRuntimeDependencies(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestResourcesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestResourcesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestResourcesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestResourcesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(resource: CPointer<*>?): Int = checkHresult(abiIAppxManifestResourcesEnumerator_3(ptr, resource))
    fun GetCurrent(resource: CValuesRef<*>?): Int = memScoped { GetCurrent(resource?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestResourcesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestResourcesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde4dfbbdu, 0x881au, 0x48bbu, 0x858cd6f2baeae6eduL)
    }
}

interface IAppxManifestResourcesEnumeratorImpl {
    fun GetCurrent(resource: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde4dfbbdu, 0x881au, 0x48bbu, 0x858cd6f2baeae6eduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde4dfbbdu, 0x881au, 0x48bbu, 0x858cd6f2baeae6eduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestResourcesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestResourcesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestResourcesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestTargetDeviceFamiliesEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestTargetDeviceFamiliesEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestTargetDeviceFamiliesEnumerator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestTargetDeviceFamiliesEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(targetDeviceFamily: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamiliesEnumerator_3(ptr, targetDeviceFamily))
    fun GetCurrent(targetDeviceFamily: CValuesRef<*>?): Int = memScoped { GetCurrent(targetDeviceFamily?.getPointer(this)) }
    fun GetHasCurrent(hasCurrent: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamiliesEnumerator_4(ptr, hasCurrent))
    fun GetHasCurrent(hasCurrent: CValuesRef<*>?): Int = memScoped { GetHasCurrent(hasCurrent?.getPointer(this)) }
    fun MoveNext(hasNext: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamiliesEnumerator_5(ptr, hasNext))
    fun MoveNext(hasNext: CValuesRef<*>?): Int = memScoped { MoveNext(hasNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36537f36u, 0x27a4u, 0x4788u, 0x88c0733819575017uL)
    }
}

interface IAppxManifestTargetDeviceFamiliesEnumeratorImpl {
    fun GetCurrent(targetDeviceFamily: COpaquePointer?): Int
    fun GetHasCurrent(hasCurrent: COpaquePointer?): Int
    fun MoveNext(hasNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36537f36u, 0x27a4u, 0x4788u, 0x88c0733819575017uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36537f36u, 0x27a4u, 0x4788u, 0x88c0733819575017uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamiliesEnumeratorImpl).GetCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamiliesEnumeratorImpl).GetHasCurrent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamiliesEnumeratorImpl).MoveNext(a0) } },
            ))
        }
    }
}

private fun abiIAppxManifestTargetDeviceFamily_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestTargetDeviceFamily_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxManifestTargetDeviceFamily_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxManifestTargetDeviceFamily(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamily_3(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun GetMinVersion(minVersion: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamily_4(ptr, minVersion))
    fun GetMinVersion(minVersion: CValuesRef<*>?): Int = memScoped { GetMinVersion(minVersion?.getPointer(this)) }
    fun GetMaxVersionTested(maxVersionTested: CPointer<*>?): Int = checkHresult(abiIAppxManifestTargetDeviceFamily_5(ptr, maxVersionTested))
    fun GetMaxVersionTested(maxVersionTested: CValuesRef<*>?): Int = memScoped { GetMaxVersionTested(maxVersionTested?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9091b09bu, 0xc8d5u, 0x4f31u, 0x8687a338259faefbuL)
    }
}

interface IAppxManifestTargetDeviceFamilyImpl {
    fun GetName(name: COpaquePointer?): Int
    fun GetMinVersion(minVersion: COpaquePointer?): Int
    fun GetMaxVersionTested(maxVersionTested: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9091b09bu, 0xc8d5u, 0x4f31u, 0x8687a338259faefbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9091b09bu, 0xc8d5u, 0x4f31u, 0x8687a338259faefbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamilyImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamilyImpl).GetMinVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxManifestTargetDeviceFamilyImpl).GetMaxVersionTested(a0) } },
            ))
        }
    }
}

private fun abiIAppxPackageEditor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxPackageEditor_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppxPackageEditor_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppxPackageEditor_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIAppxPackageEditor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiIAppxPackageEditor_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class IAppxPackageEditor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetWorkingDirectory(workingDirectory: CPointer<*>?): Int = checkHresult(abiIAppxPackageEditor_3(ptr, workingDirectory))
    fun SetWorkingDirectory(workingDirectory: CValuesRef<*>?): Int = memScoped { SetWorkingDirectory(workingDirectory?.getPointer(this)) }
    fun CreateDeltaPackage(updatedPackageStream: CPointer<*>?, baselinePackageStream: CPointer<*>?, deltaPackageStream: CPointer<*>?): Int = checkHresult(abiIAppxPackageEditor_4(ptr, updatedPackageStream, baselinePackageStream, deltaPackageStream))
    fun CreateDeltaPackage(updatedPackageStream: CValuesRef<*>?, baselinePackageStream: CValuesRef<*>?, deltaPackageStream: CValuesRef<*>?): Int = memScoped { CreateDeltaPackage(updatedPackageStream?.getPointer(this), baselinePackageStream?.getPointer(this), deltaPackageStream?.getPointer(this)) }
    fun CreateDeltaPackageUsingBaselineBlockMap(updatedPackageStream: CPointer<*>?, baselineBlockMapStream: CPointer<*>?, baselinePackageFullName: CPointer<*>?, deltaPackageStream: CPointer<*>?): Int = checkHresult(abiIAppxPackageEditor_5(ptr, updatedPackageStream, baselineBlockMapStream, baselinePackageFullName, deltaPackageStream))
    fun CreateDeltaPackageUsingBaselineBlockMap(updatedPackageStream: CValuesRef<*>?, baselineBlockMapStream: CValuesRef<*>?, baselinePackageFullName: CValuesRef<*>?, deltaPackageStream: CValuesRef<*>?): Int = memScoped { CreateDeltaPackageUsingBaselineBlockMap(updatedPackageStream?.getPointer(this), baselineBlockMapStream?.getPointer(this), baselinePackageFullName?.getPointer(this), deltaPackageStream?.getPointer(this)) }
    fun UpdatePackage(baselinePackageStream: CPointer<*>?, deltaPackageStream: CPointer<*>?, updateOption: Int): Int = checkHresult(abiIAppxPackageEditor_6(ptr, baselinePackageStream, deltaPackageStream, updateOption))
    fun UpdatePackage(baselinePackageStream: CValuesRef<*>?, deltaPackageStream: CValuesRef<*>?, updateOption: Int): Int = memScoped { UpdatePackage(baselinePackageStream?.getPointer(this), deltaPackageStream?.getPointer(this), updateOption) }
    fun UpdateEncryptedPackage(baselineEncryptedPackageStream: CPointer<*>?, deltaPackageStream: CPointer<*>?, updateOption: Int, settings: CPointer<*>?, keyInfo: CPointer<*>?): Int = checkHresult(abiIAppxPackageEditor_7(ptr, baselineEncryptedPackageStream, deltaPackageStream, updateOption, settings, keyInfo))
    fun UpdateEncryptedPackage(baselineEncryptedPackageStream: CValuesRef<*>?, deltaPackageStream: CValuesRef<*>?, updateOption: Int, settings: CValuesRef<*>?, keyInfo: CValuesRef<*>?): Int = memScoped { UpdateEncryptedPackage(baselineEncryptedPackageStream?.getPointer(this), deltaPackageStream?.getPointer(this), updateOption, settings?.getPointer(this), keyInfo?.getPointer(this)) }
    fun UpdatePackageManifest(packageStream: CPointer<*>?, updatedManifestStream: CPointer<*>?, isPackageEncrypted: Int, options: Int): Int = checkHresult(abiIAppxPackageEditor_8(ptr, packageStream, updatedManifestStream, isPackageEncrypted, options))
    fun UpdatePackageManifest(packageStream: CValuesRef<*>?, updatedManifestStream: CValuesRef<*>?, isPackageEncrypted: Int, options: Int): Int = memScoped { UpdatePackageManifest(packageStream?.getPointer(this), updatedManifestStream?.getPointer(this), isPackageEncrypted, options) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2adb6dcu, 0x5e71u, 0x4416u, 0x86b686e5f5291a6buL)
    }
}

interface IAppxPackageEditorImpl {
    fun SetWorkingDirectory(workingDirectory: COpaquePointer?): Int
    fun CreateDeltaPackage(updatedPackageStream: COpaquePointer?, baselinePackageStream: COpaquePointer?, deltaPackageStream: COpaquePointer?): Int
    fun CreateDeltaPackageUsingBaselineBlockMap(updatedPackageStream: COpaquePointer?, baselineBlockMapStream: COpaquePointer?, baselinePackageFullName: COpaquePointer?, deltaPackageStream: COpaquePointer?): Int
    fun UpdatePackage(baselinePackageStream: COpaquePointer?, deltaPackageStream: COpaquePointer?, updateOption: Int): Int
    fun UpdateEncryptedPackage(baselineEncryptedPackageStream: COpaquePointer?, deltaPackageStream: COpaquePointer?, updateOption: Int, settings: COpaquePointer?, keyInfo: COpaquePointer?): Int
    fun UpdatePackageManifest(packageStream: COpaquePointer?, updatedManifestStream: COpaquePointer?, isPackageEncrypted: Int, options: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2adb6dcu, 0x5e71u, 0x4416u, 0x86b686e5f5291a6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2adb6dcu, 0x5e71u, 0x4416u, 0x86b686e5f5291a6buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackageEditorImpl).SetWorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAppxPackageEditorImpl).CreateDeltaPackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAppxPackageEditorImpl).CreateDeltaPackageUsingBaselineBlockMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IAppxPackageEditorImpl).UpdatePackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxPackageEditorImpl).UpdateEncryptedPackage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IAppxPackageEditorImpl).UpdatePackageManifest(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAppxPackageReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxPackageReader_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppxPackageReader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppxPackageReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxPackageReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxPackageReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBlockMap(blockMapReader: CPointer<*>?): Int = checkHresult(abiIAppxPackageReader_3(ptr, blockMapReader))
    fun GetBlockMap(blockMapReader: CValuesRef<*>?): Int = memScoped { GetBlockMap(blockMapReader?.getPointer(this)) }
    fun GetFootprintFile(type: Int, file: CPointer<*>?): Int = checkHresult(abiIAppxPackageReader_4(ptr, type, file))
    fun GetFootprintFile(type: Int, file: CValuesRef<*>?): Int = memScoped { GetFootprintFile(type, file?.getPointer(this)) }
    fun GetPayloadFile(fileName: CPointer<*>?, file: CPointer<*>?): Int = checkHresult(abiIAppxPackageReader_5(ptr, fileName, file))
    fun GetPayloadFile(fileName: CValuesRef<*>?, file: CValuesRef<*>?): Int = memScoped { GetPayloadFile(fileName?.getPointer(this), file?.getPointer(this)) }
    fun GetPayloadFiles(filesEnumerator: CPointer<*>?): Int = checkHresult(abiIAppxPackageReader_6(ptr, filesEnumerator))
    fun GetPayloadFiles(filesEnumerator: CValuesRef<*>?): Int = memScoped { GetPayloadFiles(filesEnumerator?.getPointer(this)) }
    fun GetManifest(manifestReader: CPointer<*>?): Int = checkHresult(abiIAppxPackageReader_7(ptr, manifestReader))
    fun GetManifest(manifestReader: CValuesRef<*>?): Int = memScoped { GetManifest(manifestReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5c49650u, 0x99bcu, 0x481cu, 0x9a343d53a4106708uL)
    }
}

interface IAppxPackageReaderImpl {
    fun GetBlockMap(blockMapReader: COpaquePointer?): Int
    fun GetFootprintFile(type: Int, file: COpaquePointer?): Int
    fun GetPayloadFile(fileName: COpaquePointer?, file: COpaquePointer?): Int
    fun GetPayloadFiles(filesEnumerator: COpaquePointer?): Int
    fun GetManifest(manifestReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5c49650u, 0x99bcu, 0x481cu, 0x9a343d53a4106708uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5c49650u, 0x99bcu, 0x481cu, 0x9a343d53a4106708uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackageReaderImpl).GetBlockMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAppxPackageReaderImpl).GetFootprintFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxPackageReaderImpl).GetPayloadFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackageReaderImpl).GetPayloadFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackageReaderImpl).GetManifest(a0) } },
            ))
        }
    }
}

private fun abiIAppxPackageWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIAppxPackageWriter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxPackageWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadFile(fileName: CPointer<*>?, contentType: CPointer<*>?, compressionOption: Int, inputStream: CPointer<*>?): Int = checkHresult(abiIAppxPackageWriter_3(ptr, fileName, contentType, compressionOption, inputStream))
    fun AddPayloadFile(fileName: CValuesRef<*>?, contentType: CValuesRef<*>?, compressionOption: Int, inputStream: CValuesRef<*>?): Int = memScoped { AddPayloadFile(fileName?.getPointer(this), contentType?.getPointer(this), compressionOption, inputStream?.getPointer(this)) }
    fun Close(manifest: CPointer<*>?): Int = checkHresult(abiIAppxPackageWriter_4(ptr, manifest))
    fun Close(manifest: CValuesRef<*>?): Int = memScoped { Close(manifest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9099e33bu, 0x246fu, 0x41e4u, 0x881a008eb613f858uL)
    }
}

interface IAppxPackageWriterImpl {
    fun AddPayloadFile(fileName: COpaquePointer?, contentType: COpaquePointer?, compressionOption: Int, inputStream: COpaquePointer?): Int
    fun Close(manifest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9099e33bu, 0x246fu, 0x41e4u, 0x881a008eb613f858uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9099e33bu, 0x246fu, 0x41e4u, 0x881a008eb613f858uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IAppxPackageWriterImpl).AddPayloadFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackageWriterImpl).Close(a0) } },
            ))
        }
    }
}

private fun abiIAppxPackageWriter2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAppxPackageWriter2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Close(manifest: CPointer<*>?, contentGroupMap: CPointer<*>?): Int = checkHresult(abiIAppxPackageWriter2_3(ptr, manifest, contentGroupMap))
    fun Close(manifest: CValuesRef<*>?, contentGroupMap: CValuesRef<*>?): Int = memScoped { Close(manifest?.getPointer(this), contentGroupMap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cf5c4fdu, 0xe54cu, 0x4ea5u, 0xba4ef8c4b105a8c8uL)
    }
}

interface IAppxPackageWriter2Impl {
    fun Close(manifest: COpaquePointer?, contentGroupMap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cf5c4fdu, 0xe54cu, 0x4ea5u, 0xba4ef8c4b105a8c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cf5c4fdu, 0xe54cu, 0x4ea5u, 0xba4ef8c4b105a8c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAppxPackageWriter2Impl).Close(a0, a1) } },
            ))
        }
    }
}

private fun abiIAppxPackageWriter3_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toLong())

open class IAppxPackageWriter3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPayloadFiles(fileCount: UInt, payloadFiles: CPointer<*>?, memoryLimit: ULong): Int = checkHresult(abiIAppxPackageWriter3_3(ptr, fileCount, payloadFiles, memoryLimit))
    fun AddPayloadFiles(fileCount: UInt, payloadFiles: CValuesRef<*>?, memoryLimit: ULong): Int = memScoped { AddPayloadFiles(fileCount, payloadFiles?.getPointer(this), memoryLimit) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa83aacd3u, 0x41c0u, 0x4501u, 0xb8a374164f50b2fduL)
    }
}

interface IAppxPackageWriter3Impl {
    fun AddPayloadFiles(fileCount: UInt, payloadFiles: COpaquePointer?, memoryLimit: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa83aacd3u, 0x41c0u, 0x4501u, 0xb8a374164f50b2fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa83aacd3u, 0x41c0u, 0x4501u, 0xb8a374164f50b2fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IAppxPackageWriter3Impl).AddPayloadFiles(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAppxPackagingDiagnosticEventSink_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIAppxPackagingDiagnosticEventSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxPackagingDiagnosticEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportContextChange(changeType: Int, contextId: Int, contextName: CPointer<*>?, contextMessage: CPointer<*>?, detailsMessage: CPointer<*>?): Int = checkHresult(abiIAppxPackagingDiagnosticEventSink_3(ptr, changeType, contextId, contextName, contextMessage, detailsMessage))
    fun ReportContextChange(changeType: Int, contextId: Int, contextName: CValuesRef<*>?, contextMessage: CValuesRef<*>?, detailsMessage: CValuesRef<*>?): Int = memScoped { ReportContextChange(changeType, contextId, contextName?.getPointer(this), contextMessage?.getPointer(this), detailsMessage?.getPointer(this)) }
    fun ReportError(errorMessage: CPointer<*>?): Int = checkHresult(abiIAppxPackagingDiagnosticEventSink_4(ptr, errorMessage))
    fun ReportError(errorMessage: CValuesRef<*>?): Int = memScoped { ReportError(errorMessage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17239d47u, 0x6adbu, 0x45d2u, 0x80f6f9cbc3bf059duL)
    }
}

interface IAppxPackagingDiagnosticEventSinkImpl {
    fun ReportContextChange(changeType: Int, contextId: Int, contextName: COpaquePointer?, contextMessage: COpaquePointer?, detailsMessage: COpaquePointer?): Int
    fun ReportError(errorMessage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17239d47u, 0x6adbu, 0x45d2u, 0x80f6f9cbc3bf059duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17239d47u, 0x6adbu, 0x45d2u, 0x80f6f9cbc3bf059duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAppxPackagingDiagnosticEventSinkImpl).ReportContextChange(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackagingDiagnosticEventSinkImpl).ReportError(a0) } },
            ))
        }
    }
}

private fun abiIAppxPackagingDiagnosticEventSinkManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxPackagingDiagnosticEventSinkManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSinkForProcess(sink: CPointer<*>?): Int = checkHresult(abiIAppxPackagingDiagnosticEventSinkManager_3(ptr, sink))
    fun SetSinkForProcess(sink: CValuesRef<*>?): Int = memScoped { SetSinkForProcess(sink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x369648fau, 0xa7ebu, 0x4909u, 0xa15d6954a078f18auL)
    }
}

interface IAppxPackagingDiagnosticEventSinkManagerImpl {
    fun SetSinkForProcess(sink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x369648fau, 0xa7ebu, 0x4909u, 0xa15d6954a078f18auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x369648fau, 0xa7ebu, 0x4909u, 0xa15d6954a078f18auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxPackagingDiagnosticEventSinkManagerImpl).SetSinkForProcess(a0) } },
            ))
        }
    }
}

private fun abiIAppxSourceContentGroupMapReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppxSourceContentGroupMapReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAppxSourceContentGroupMapReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRequiredGroup(requiredGroup: CPointer<*>?): Int = checkHresult(abiIAppxSourceContentGroupMapReader_3(ptr, requiredGroup))
    fun GetRequiredGroup(requiredGroup: CValuesRef<*>?): Int = memScoped { GetRequiredGroup(requiredGroup?.getPointer(this)) }
    fun GetAutomaticGroups(automaticGroupsEnumerator: CPointer<*>?): Int = checkHresult(abiIAppxSourceContentGroupMapReader_4(ptr, automaticGroupsEnumerator))
    fun GetAutomaticGroups(automaticGroupsEnumerator: CValuesRef<*>?): Int = memScoped { GetAutomaticGroups(automaticGroupsEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf329791du, 0x540bu, 0x4a9fu, 0xbc753282b7d73193uL)
    }
}

interface IAppxSourceContentGroupMapReaderImpl {
    fun GetRequiredGroup(requiredGroup: COpaquePointer?): Int
    fun GetAutomaticGroups(automaticGroupsEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf329791du, 0x540bu, 0x4a9fu, 0xbc753282b7d73193uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf329791du, 0x540bu, 0x4a9fu, 0xbc753282b7d73193uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxSourceContentGroupMapReaderImpl).GetRequiredGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAppxSourceContentGroupMapReaderImpl).GetAutomaticGroups(a0) } },
            ))
        }
    }
}

typealias PACKAGEDEPENDENCY_CONTEXT = COpaquePointer?

class PACKAGE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var reserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var processorArchitecture: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val version: PACKAGE_VERSION get() = memberAt(8L)
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var publisher: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var resourceId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var publisherId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PACKAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var reserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var packageFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var packageFamilyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val packageId: PACKAGE_ID get() = memberAt(32L)
}

class PACKAGE_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 2)

            var Revision: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var Build: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var Minor: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var Major: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
        }

        var Version: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias PACKAGE_VIRTUALIZATION_CONTEXT_HANDLE = COpaquePointer?

typealias PackageDependencyLifetimeKind = Int

const val PackageDependencyLifetimeKind_Process: Int = 0

const val PackageDependencyLifetimeKind_FilePath: Int = 1

const val PackageDependencyLifetimeKind_RegistryKey: Int = 2

typealias PackageDependencyProcessorArchitectures = Int

const val PackageDependencyProcessorArchitectures_None: Int = 0

const val PackageDependencyProcessorArchitectures_Neutral: Int = 1

const val PackageDependencyProcessorArchitectures_X86: Int = 2

const val PackageDependencyProcessorArchitectures_X64: Int = 4

const val PackageDependencyProcessorArchitectures_Arm: Int = 8

const val PackageDependencyProcessorArchitectures_Arm64: Int = 16

const val PackageDependencyProcessorArchitectures_X86A64: Int = 32

typealias PackageInfo3Type = Int

const val PackageInfo3Type_PackageInfoGeneration: Int = 16

typealias PackageOrigin = Int

const val PackageOrigin_Unknown: Int = 0

const val PackageOrigin_Unsigned: Int = 1

const val PackageOrigin_Inbox: Int = 2

const val PackageOrigin_Store: Int = 3

const val PackageOrigin_DeveloperUnsigned: Int = 4

const val PackageOrigin_DeveloperSigned: Int = 5

const val PackageOrigin_LineOfBusiness: Int = 6

const val PackageOrigin_SignedSBOM: Int = 7

typealias PackageOrigin2 = Int

const val PackageOrigin2_Unknown: Int = 0

const val PackageOrigin2_Unsigned: Int = 1

const val PackageOrigin2_Inbox: Int = 2

const val PackageOrigin2_Store: Int = 3

const val PackageOrigin2_DeveloperUnsigned: Int = 4

const val PackageOrigin2_DeveloperSigned: Int = 5

const val PackageOrigin2_LineOfBusiness: Int = 6

const val PackageOrigin2_SignedSBOM: Int = 7

typealias PackagePathType = Int

const val PackagePathType_Install: Int = 0

const val PackagePathType_Mutable: Int = 1

const val PackagePathType_Effective: Int = 2

const val PackagePathType_MachineExternal: Int = 3

const val PackagePathType_UserExternal: Int = 4

const val PackagePathType_EffectiveExternal: Int = 5

class _PACKAGE_INFO_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

