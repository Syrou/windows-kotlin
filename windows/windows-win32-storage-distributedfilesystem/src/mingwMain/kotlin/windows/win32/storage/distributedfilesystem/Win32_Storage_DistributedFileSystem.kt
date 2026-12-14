@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.distributedfilesystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(22)

const val FSCTL_DFS_BASE: UInt = 0x6u

const val DFS_VOLUME_STATES: UInt = 0xfu

const val DFS_VOLUME_STATE_OK: UInt = 0x1u

const val DFS_VOLUME_STATE_INCONSISTENT: UInt = 0x2u

const val DFS_VOLUME_STATE_OFFLINE: UInt = 0x3u

const val DFS_VOLUME_STATE_ONLINE: UInt = 0x4u

const val DFS_VOLUME_STATE_RESYNCHRONIZE: UInt = 0x10u

const val DFS_VOLUME_STATE_STANDBY: UInt = 0x20u

const val DFS_VOLUME_STATE_FORCE_SYNC: UInt = 0x40u

const val DFS_VOLUME_FLAVORS: UInt = 0x300u

const val DFS_VOLUME_FLAVOR_UNUSED1: UInt = 0x0u

const val DFS_VOLUME_FLAVOR_STANDALONE: UInt = 0x100u

const val DFS_VOLUME_FLAVOR_AD_BLOB: UInt = 0x200u

const val DFS_STORAGE_FLAVOR_UNUSED2: UInt = 0x300u

const val DFS_STORAGE_STATES: UInt = 0xfu

const val DFS_STORAGE_STATE_OFFLINE: UInt = 0x1u

const val DFS_STORAGE_STATE_ONLINE: UInt = 0x2u

const val DFS_STORAGE_STATE_ACTIVE: UInt = 0x4u

const val DFS_PROPERTY_FLAG_INSITE_REFERRALS: UInt = 0x1u

const val DFS_PROPERTY_FLAG_ROOT_SCALABILITY: UInt = 0x2u

const val DFS_PROPERTY_FLAG_SITE_COSTING: UInt = 0x4u

const val DFS_PROPERTY_FLAG_TARGET_FAILBACK: UInt = 0x8u

const val DFS_PROPERTY_FLAG_CLUSTER_ENABLED: UInt = 0x10u

const val DFS_PROPERTY_FLAG_ABDE: UInt = 0x20u

const val DFS_ADD_VOLUME: UInt = 0x1u

const val DFS_RESTORE_VOLUME: UInt = 0x2u

const val NET_DFS_SETDC_FLAGS: UInt = 0x0u

const val NET_DFS_SETDC_TIMEOUT: UInt = 0x1u

const val NET_DFS_SETDC_INITPKT: UInt = 0x2u

const val DFS_SITE_PRIMARY: UInt = 0x1u

const val DFS_MOVE_FLAG_REPLACE_IF_EXISTS: UInt = 0x1u

const val DFS_FORCE_REMOVE: UInt = 0x80000000u

const val FSCTL_DFS_GET_PKT_ENTRY_STATE: UInt = 0x61fbcu

fun NetDfsAdd(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?, Comment: CPointer<*>?, Flags: UInt): UInt = proc(procs, 0, "NETAPI32.dll", "NetDfsAdd").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName), address(Comment), Flags.toInt()).toUInt()

fun NetDfsAdd(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?, Comment: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsAdd(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this), Comment?.getPointer(this), Flags) }

fun NetDfsAddStdRoot(ServerName: CPointer<*>?, RootShare: CPointer<*>?, Comment: CPointer<*>?, Flags: UInt): UInt = proc(procs, 1, "NETAPI32.dll", "NetDfsAddStdRoot").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ServerName), address(RootShare), address(Comment), Flags.toInt()).toUInt()

fun NetDfsAddStdRoot(ServerName: CValuesRef<*>?, RootShare: CValuesRef<*>?, Comment: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsAddStdRoot(ServerName?.getPointer(this), RootShare?.getPointer(this), Comment?.getPointer(this), Flags) }

fun NetDfsRemoveStdRoot(ServerName: CPointer<*>?, RootShare: CPointer<*>?, Flags: UInt): UInt = proc(procs, 2, "NETAPI32.dll", "NetDfsRemoveStdRoot").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ServerName), address(RootShare), Flags.toInt()).toUInt()

fun NetDfsRemoveStdRoot(ServerName: CValuesRef<*>?, RootShare: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsRemoveStdRoot(ServerName?.getPointer(this), RootShare?.getPointer(this), Flags) }

fun NetDfsAddFtRoot(ServerName: CPointer<*>?, RootShare: CPointer<*>?, FtDfsName: CPointer<*>?, Comment: CPointer<*>?, Flags: UInt): UInt = proc(procs, 3, "NETAPI32.dll", "NetDfsAddFtRoot").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(ServerName), address(RootShare), address(FtDfsName), address(Comment), Flags.toInt()).toUInt()

fun NetDfsAddFtRoot(ServerName: CValuesRef<*>?, RootShare: CValuesRef<*>?, FtDfsName: CValuesRef<*>?, Comment: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsAddFtRoot(ServerName?.getPointer(this), RootShare?.getPointer(this), FtDfsName?.getPointer(this), Comment?.getPointer(this), Flags) }

fun NetDfsRemoveFtRoot(ServerName: CPointer<*>?, RootShare: CPointer<*>?, FtDfsName: CPointer<*>?, Flags: UInt): UInt = proc(procs, 4, "NETAPI32.dll", "NetDfsRemoveFtRoot").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ServerName), address(RootShare), address(FtDfsName), Flags.toInt()).toUInt()

fun NetDfsRemoveFtRoot(ServerName: CValuesRef<*>?, RootShare: CValuesRef<*>?, FtDfsName: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsRemoveFtRoot(ServerName?.getPointer(this), RootShare?.getPointer(this), FtDfsName?.getPointer(this), Flags) }

fun NetDfsRemoveFtRootForced(DomainName: CPointer<*>?, ServerName: CPointer<*>?, RootShare: CPointer<*>?, FtDfsName: CPointer<*>?, Flags: UInt): UInt = proc(procs, 5, "NETAPI32.dll", "NetDfsRemoveFtRootForced").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DomainName), address(ServerName), address(RootShare), address(FtDfsName), Flags.toInt()).toUInt()

fun NetDfsRemoveFtRootForced(DomainName: CValuesRef<*>?, ServerName: CValuesRef<*>?, RootShare: CValuesRef<*>?, FtDfsName: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsRemoveFtRootForced(DomainName?.getPointer(this), ServerName?.getPointer(this), RootShare?.getPointer(this), FtDfsName?.getPointer(this), Flags) }

fun NetDfsRemove(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?): UInt = proc(procs, 6, "NETAPI32.dll", "NetDfsRemove").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName)).toUInt()

fun NetDfsRemove(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?): UInt = memScoped { NetDfsRemove(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this)) }

fun NetDfsEnum(DfsName: CPointer<*>?, Level: UInt, PrefMaxLen: UInt, Buffer: CPointer<*>?, EntriesRead: CPointer<*>?, ResumeHandle: CPointer<*>?): UInt = proc(procs, 7, "NETAPI32.dll", "NetDfsEnum").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(DfsName), Level.toInt(), PrefMaxLen.toInt(), address(Buffer), address(EntriesRead), address(ResumeHandle)).toUInt()

fun NetDfsEnum(DfsName: CValuesRef<*>?, Level: UInt, PrefMaxLen: UInt, Buffer: CValuesRef<*>?, EntriesRead: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?): UInt = memScoped { NetDfsEnum(DfsName?.getPointer(this), Level, PrefMaxLen, Buffer?.getPointer(this), EntriesRead?.getPointer(this), ResumeHandle?.getPointer(this)) }

fun NetDfsGetInfo(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?, Level: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 8, "NETAPI32.dll", "NetDfsGetInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName), Level.toInt(), address(Buffer)).toUInt()

fun NetDfsGetInfo(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?, Level: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetDfsGetInfo(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this), Level, Buffer?.getPointer(this)) }

fun NetDfsSetInfo(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?, Level: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 9, "NETAPI32.dll", "NetDfsSetInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName), Level.toInt(), address(Buffer)).toUInt()

fun NetDfsSetInfo(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?, Level: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetDfsSetInfo(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this), Level, Buffer?.getPointer(this)) }

fun NetDfsGetClientInfo(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?, Level: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 10, "NETAPI32.dll", "NetDfsGetClientInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName), Level.toInt(), address(Buffer)).toUInt()

fun NetDfsGetClientInfo(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?, Level: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetDfsGetClientInfo(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this), Level, Buffer?.getPointer(this)) }

fun NetDfsSetClientInfo(DfsEntryPath: CPointer<*>?, ServerName: CPointer<*>?, ShareName: CPointer<*>?, Level: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 11, "NETAPI32.dll", "NetDfsSetClientInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(DfsEntryPath), address(ServerName), address(ShareName), Level.toInt(), address(Buffer)).toUInt()

fun NetDfsSetClientInfo(DfsEntryPath: CValuesRef<*>?, ServerName: CValuesRef<*>?, ShareName: CValuesRef<*>?, Level: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetDfsSetClientInfo(DfsEntryPath?.getPointer(this), ServerName?.getPointer(this), ShareName?.getPointer(this), Level, Buffer?.getPointer(this)) }

fun NetDfsMove(OldDfsEntryPath: CPointer<*>?, NewDfsEntryPath: CPointer<*>?, Flags: UInt): UInt = proc(procs, 12, "NETAPI32.dll", "NetDfsMove").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(OldDfsEntryPath), address(NewDfsEntryPath), Flags.toInt()).toUInt()

fun NetDfsMove(OldDfsEntryPath: CValuesRef<*>?, NewDfsEntryPath: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsMove(OldDfsEntryPath?.getPointer(this), NewDfsEntryPath?.getPointer(this), Flags) }

fun NetDfsAddRootTarget(pDfsPath: CPointer<*>?, pTargetPath: CPointer<*>?, MajorVersion: UInt, pComment: CPointer<*>?, Flags: UInt): UInt = proc(procs, 13, "NETAPI32.dll", "NetDfsAddRootTarget").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(pDfsPath), address(pTargetPath), MajorVersion.toInt(), address(pComment), Flags.toInt()).toUInt()

fun NetDfsAddRootTarget(pDfsPath: CValuesRef<*>?, pTargetPath: CValuesRef<*>?, MajorVersion: UInt, pComment: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsAddRootTarget(pDfsPath?.getPointer(this), pTargetPath?.getPointer(this), MajorVersion, pComment?.getPointer(this), Flags) }

fun NetDfsRemoveRootTarget(pDfsPath: CPointer<*>?, pTargetPath: CPointer<*>?, Flags: UInt): UInt = proc(procs, 14, "NETAPI32.dll", "NetDfsRemoveRootTarget").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pDfsPath), address(pTargetPath), Flags.toInt()).toUInt()

fun NetDfsRemoveRootTarget(pDfsPath: CValuesRef<*>?, pTargetPath: CValuesRef<*>?, Flags: UInt): UInt = memScoped { NetDfsRemoveRootTarget(pDfsPath?.getPointer(this), pTargetPath?.getPointer(this), Flags) }

fun NetDfsGetSecurity(DfsEntryPath: CPointer<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 15, "NETAPI32.dll", "NetDfsGetSecurity").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(DfsEntryPath), SecurityInformation.toInt(), address(ppSecurityDescriptor), address(lpcbSecurityDescriptor)).toUInt()

fun NetDfsGetSecurity(DfsEntryPath: CValuesRef<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsGetSecurity(DfsEntryPath?.getPointer(this), SecurityInformation, ppSecurityDescriptor?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this)) }

fun NetDfsSetSecurity(DfsEntryPath: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 16, "NETAPI32.dll", "NetDfsSetSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(DfsEntryPath), SecurityInformation.toInt(), address(pSecurityDescriptor)).toUInt()

fun NetDfsSetSecurity(DfsEntryPath: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsSetSecurity(DfsEntryPath?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun NetDfsGetStdContainerSecurity(MachineName: CPointer<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 17, "NETAPI32.dll", "NetDfsGetStdContainerSecurity").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(MachineName), SecurityInformation.toInt(), address(ppSecurityDescriptor), address(lpcbSecurityDescriptor)).toUInt()

fun NetDfsGetStdContainerSecurity(MachineName: CValuesRef<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsGetStdContainerSecurity(MachineName?.getPointer(this), SecurityInformation, ppSecurityDescriptor?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this)) }

fun NetDfsSetStdContainerSecurity(MachineName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 18, "NETAPI32.dll", "NetDfsSetStdContainerSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(MachineName), SecurityInformation.toInt(), address(pSecurityDescriptor)).toUInt()

fun NetDfsSetStdContainerSecurity(MachineName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsSetStdContainerSecurity(MachineName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun NetDfsGetFtContainerSecurity(DomainName: CPointer<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 19, "NETAPI32.dll", "NetDfsGetFtContainerSecurity").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(DomainName), SecurityInformation.toInt(), address(ppSecurityDescriptor), address(lpcbSecurityDescriptor)).toUInt()

fun NetDfsGetFtContainerSecurity(DomainName: CValuesRef<*>?, SecurityInformation: UInt, ppSecurityDescriptor: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsGetFtContainerSecurity(DomainName?.getPointer(this), SecurityInformation, ppSecurityDescriptor?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this)) }

fun NetDfsSetFtContainerSecurity(DomainName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 20, "NETAPI32.dll", "NetDfsSetFtContainerSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(DomainName), SecurityInformation.toInt(), address(pSecurityDescriptor)).toUInt()

fun NetDfsSetFtContainerSecurity(DomainName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { NetDfsSetFtContainerSecurity(DomainName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun NetDfsGetSupportedNamespaceVersion(Origin: Int, pName: CPointer<*>?, ppVersionInfo: CPointer<*>?): UInt = proc(procs, 21, "NETAPI32.dll", "NetDfsGetSupportedNamespaceVersion").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Origin, address(pName), address(ppVersionInfo)).toUInt()

fun NetDfsGetSupportedNamespaceVersion(Origin: Int, pName: CValuesRef<*>?, ppVersionInfo: CValuesRef<*>?): UInt = memScoped { NetDfsGetSupportedNamespaceVersion(Origin, pName?.getPointer(this), ppVersionInfo?.getPointer(this)) }

class DFS_GET_PKT_ENTRY_STATE_ARG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var DfsEntryPathLen: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ServerNameLen: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ShareNameLen: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Level: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Buffer: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class DFS_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DFS_INFO_100(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DFS_INFO_101(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DFS_INFO_102(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Timeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DFS_INFO_103(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PropertyFlagMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DFS_INFO_104(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val TargetPriority: DFS_TARGET_PRIORITY get() = memberAt(0L)
}

class DFS_INFO_105(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PropertyFlagMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DFS_INFO_106(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TargetPriority: DFS_TARGET_PRIORITY get() = memberAt(4L)
}

class DFS_INFO_107(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PropertyFlagMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SdLengthReserved: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DFS_INFO_150(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SdLengthReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DFS_INFO_1_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var EntryPath: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DFS_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DFS_INFO_200(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var FtDfsName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DFS_INFO_2_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var EntryPath: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Comment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DFS_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Storage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DFS_INFO_300(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DfsName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DFS_INFO_3_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var EntryPath: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Comment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Storage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DFS_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Guid: GUID get() = memberAt(24L)
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Storage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class DFS_INFO_4_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var EntryPath: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Comment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Guid: GUID get() = memberAt(16L)
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Storage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DFS_INFO_5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Guid: GUID get() = memberAt(24L)
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MetadataSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DFS_INFO_50(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NamespaceMajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NamespaceMinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NamespaceCapabilities: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class DFS_INFO_6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Guid: GUID get() = memberAt(24L)
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MetadataSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Storage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DFS_INFO_7(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val GenerationGuid: GUID get() = memberAt(0L)
}

class DFS_INFO_8(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Guid: GUID get() = memberAt(24L)
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MetadataSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var SdLengthReserved: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class DFS_INFO_9(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var EntryPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Guid: GUID get() = memberAt(24L)
    var PropertyFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MetadataSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var SdLengthReserved: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var NumberOfStorages: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Storage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias DFS_NAMESPACE_VERSION_ORIGIN = Int

const val DFS_NAMESPACE_VERSION_ORIGIN_COMBINED: Int = 0

const val DFS_NAMESPACE_VERSION_ORIGIN_SERVER: Int = 1

const val DFS_NAMESPACE_VERSION_ORIGIN_DOMAIN: Int = 2

class DFS_SITELIST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cSites: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Site: CPointer<DFS_SITENAME_INFO> get() = arrayMemberAt(8L)
}

class DFS_SITENAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SiteFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DFS_STORAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ShareName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DFS_STORAGE_INFO_0_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerName: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ShareName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DFS_STORAGE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ShareName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val TargetPriority: DFS_TARGET_PRIORITY get() = memberAt(24L)
}

class DFS_SUPPORTED_NAMESPACE_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DomainDfsMajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DomainDfsMinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DomainDfsCapabilities: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var StandaloneDfsMajorVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var StandaloneDfsMinorVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var StandaloneDfsCapabilities: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class DFS_TARGET_PRIORITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TargetPriorityClass: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TargetPriorityRank: UShort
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

typealias DFS_TARGET_PRIORITY_CLASS = Int

const val DfsInvalidPriorityClass: Int = -1

const val DfsSiteCostNormalPriorityClass: Int = 0

const val DfsGlobalHighPriorityClass: Int = 1

const val DfsSiteCostHighPriorityClass: Int = 2

const val DfsSiteCostLowPriorityClass: Int = 3

const val DfsGlobalLowPriorityClass: Int = 4

