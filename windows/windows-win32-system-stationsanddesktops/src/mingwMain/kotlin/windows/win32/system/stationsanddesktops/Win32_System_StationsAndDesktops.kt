@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.stationsanddesktops

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(31)

fun CreateDesktopA(lpszDesktop: CPointer<*>?, lpszDevice: CPointer<*>?, pDevmode: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?): COpaquePointer? = proc(procs, 0, "USER32.dll", "CreateDesktopA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(lpszDesktop), address(lpszDevice), address(pDevmode), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa)).toCPointer<COpaque>()

fun CreateDesktopA(lpszDesktop: CValuesRef<*>?, lpszDevice: CValuesRef<*>?, pDevmode: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDesktopA(lpszDesktop?.getPointer(this), lpszDevice?.getPointer(this), pDevmode?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this)) }

fun CreateDesktopW(lpszDesktop: CPointer<*>?, lpszDevice: CPointer<*>?, pDevmode: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?): COpaquePointer? = proc(procs, 1, "USER32.dll", "CreateDesktopW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(lpszDesktop), address(lpszDevice), address(pDevmode), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa)).toCPointer<COpaque>()

fun CreateDesktopW(lpszDesktop: CValuesRef<*>?, lpszDevice: CValuesRef<*>?, pDevmode: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDesktopW(lpszDesktop?.getPointer(this), lpszDevice?.getPointer(this), pDevmode?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this)) }

fun CreateDesktopExA(lpszDesktop: CPointer<*>?, lpszDevice: CPointer<*>?, pDevmode: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?, ulHeapSize: UInt, pvoid: CPointer<*>?): COpaquePointer? = proc(procs, 2, "USER32.dll", "CreateDesktopExA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Long>>()!!(address(lpszDesktop), address(lpszDevice), address(pDevmode), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa), ulHeapSize.toInt(), address(pvoid)).toCPointer<COpaque>()

fun CreateDesktopExA(lpszDesktop: CValuesRef<*>?, lpszDevice: CValuesRef<*>?, pDevmode: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?, ulHeapSize: UInt, pvoid: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDesktopExA(lpszDesktop?.getPointer(this), lpszDevice?.getPointer(this), pDevmode?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this), ulHeapSize, pvoid?.getPointer(this)) }

fun CreateDesktopExW(lpszDesktop: CPointer<*>?, lpszDevice: CPointer<*>?, pDevmode: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?, ulHeapSize: UInt, pvoid: CPointer<*>?): COpaquePointer? = proc(procs, 3, "USER32.dll", "CreateDesktopExW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Long>>()!!(address(lpszDesktop), address(lpszDevice), address(pDevmode), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa), ulHeapSize.toInt(), address(pvoid)).toCPointer<COpaque>()

fun CreateDesktopExW(lpszDesktop: CValuesRef<*>?, lpszDevice: CValuesRef<*>?, pDevmode: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?, ulHeapSize: UInt, pvoid: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDesktopExW(lpszDesktop?.getPointer(this), lpszDevice?.getPointer(this), pDevmode?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this), ulHeapSize, pvoid?.getPointer(this)) }

fun OpenDesktopA(lpszDesktop: CPointer<*>?, dwFlags: UInt, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 4, "USER32.dll", "OpenDesktopA").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(lpszDesktop), dwFlags.toInt(), fInherit, dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenDesktopA(lpszDesktop: CValuesRef<*>?, dwFlags: UInt, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenDesktopA(lpszDesktop?.getPointer(this), dwFlags, fInherit, dwDesiredAccess) }

fun OpenDesktopW(lpszDesktop: CPointer<*>?, dwFlags: UInt, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 5, "USER32.dll", "OpenDesktopW").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(lpszDesktop), dwFlags.toInt(), fInherit, dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenDesktopW(lpszDesktop: CValuesRef<*>?, dwFlags: UInt, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenDesktopW(lpszDesktop?.getPointer(this), dwFlags, fInherit, dwDesiredAccess) }

fun OpenInputDesktop(dwFlags: UInt, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 6, "USER32.dll", "OpenInputDesktop").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(dwFlags.toInt(), fInherit, dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun EnumDesktopsA(hwinsta: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 7, "USER32.dll", "EnumDesktopsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwinsta), address(lpEnumFunc), lParam)

fun EnumDesktopsA(hwinsta: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumDesktopsA(hwinsta?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumDesktopsW(hwinsta: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 8, "USER32.dll", "EnumDesktopsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwinsta), address(lpEnumFunc), lParam)

fun EnumDesktopsW(hwinsta: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumDesktopsW(hwinsta?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumDesktopWindows(hDesktop: CPointer<*>?, lpfn: CPointer<*>?, lParam: Long): Int = proc(procs, 9, "USER32.dll", "EnumDesktopWindows").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDesktop), address(lpfn), lParam)

fun EnumDesktopWindows(hDesktop: CValuesRef<*>?, lpfn: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumDesktopWindows(hDesktop?.getPointer(this), lpfn?.getPointer(this), lParam) }

fun SwitchDesktop(hDesktop: CPointer<*>?): Int = proc(procs, 10, "USER32.dll", "SwitchDesktop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDesktop))

fun SwitchDesktop(hDesktop: CValuesRef<*>?): Int = memScoped { SwitchDesktop(hDesktop?.getPointer(this)) }

fun SetThreadDesktop(hDesktop: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "SetThreadDesktop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDesktop))

fun SetThreadDesktop(hDesktop: CValuesRef<*>?): Int = memScoped { SetThreadDesktop(hDesktop?.getPointer(this)) }

fun CloseDesktop(hDesktop: CPointer<*>?): Int = proc(procs, 12, "USER32.dll", "CloseDesktop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDesktop))

fun CloseDesktop(hDesktop: CValuesRef<*>?): Int = memScoped { CloseDesktop(hDesktop?.getPointer(this)) }

fun GetThreadDesktop(dwThreadId: UInt): COpaquePointer? = proc(procs, 13, "USER32.dll", "GetThreadDesktop").toCPointer<CFunction<(Int) -> Long>>()!!(dwThreadId.toInt()).toCPointer<COpaque>()

fun CreateWindowStationA(lpwinsta: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?): COpaquePointer? = proc(procs, 14, "USER32.dll", "CreateWindowStationA").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpwinsta), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa)).toCPointer<COpaque>()

fun CreateWindowStationA(lpwinsta: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWindowStationA(lpwinsta?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this)) }

fun CreateWindowStationW(lpwinsta: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CPointer<*>?): COpaquePointer? = proc(procs, 15, "USER32.dll", "CreateWindowStationW").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpwinsta), dwFlags.toInt(), dwDesiredAccess.toInt(), address(lpsa)).toCPointer<COpaque>()

fun CreateWindowStationW(lpwinsta: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt, lpsa: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWindowStationW(lpwinsta?.getPointer(this), dwFlags, dwDesiredAccess, lpsa?.getPointer(this)) }

fun OpenWindowStationA(lpszWinSta: CPointer<*>?, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 16, "USER32.dll", "OpenWindowStationA").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(lpszWinSta), fInherit, dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenWindowStationA(lpszWinSta: CValuesRef<*>?, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenWindowStationA(lpszWinSta?.getPointer(this), fInherit, dwDesiredAccess) }

fun OpenWindowStationW(lpszWinSta: CPointer<*>?, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 17, "USER32.dll", "OpenWindowStationW").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(lpszWinSta), fInherit, dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun OpenWindowStationW(lpszWinSta: CValuesRef<*>?, fInherit: Int, dwDesiredAccess: UInt): COpaquePointer? = memScoped { OpenWindowStationW(lpszWinSta?.getPointer(this), fInherit, dwDesiredAccess) }

fun EnumWindowStationsA(lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 18, "USER32.dll", "EnumWindowStationsA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpEnumFunc), lParam)

fun EnumWindowStationsA(lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumWindowStationsA(lpEnumFunc?.getPointer(this), lParam) }

fun EnumWindowStationsW(lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 19, "USER32.dll", "EnumWindowStationsW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpEnumFunc), lParam)

fun EnumWindowStationsW(lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumWindowStationsW(lpEnumFunc?.getPointer(this), lParam) }

fun CloseWindowStation(hWinSta: CPointer<*>?): Int = proc(procs, 20, "USER32.dll", "CloseWindowStation").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWinSta))

fun CloseWindowStation(hWinSta: CValuesRef<*>?): Int = memScoped { CloseWindowStation(hWinSta?.getPointer(this)) }

fun SetProcessWindowStation(hWinSta: CPointer<*>?): Int = proc(procs, 21, "USER32.dll", "SetProcessWindowStation").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWinSta))

fun SetProcessWindowStation(hWinSta: CValuesRef<*>?): Int = memScoped { SetProcessWindowStation(hWinSta?.getPointer(this)) }

fun GetProcessWindowStation(): COpaquePointer? = proc(procs, 22, "USER32.dll", "GetProcessWindowStation").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetUserObjectInformationA(hObj: CPointer<*>?, nIndex: Int, pvInfo: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 23, "USER32.dll", "GetUserObjectInformationA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hObj), nIndex, address(pvInfo), nLength.toInt(), address(lpnLengthNeeded))

fun GetUserObjectInformationA(hObj: CValuesRef<*>?, nIndex: Int, pvInfo: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetUserObjectInformationA(hObj?.getPointer(this), nIndex, pvInfo?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun GetUserObjectInformationW(hObj: CPointer<*>?, nIndex: Int, pvInfo: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 24, "USER32.dll", "GetUserObjectInformationW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hObj), nIndex, address(pvInfo), nLength.toInt(), address(lpnLengthNeeded))

fun GetUserObjectInformationW(hObj: CValuesRef<*>?, nIndex: Int, pvInfo: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetUserObjectInformationW(hObj?.getPointer(this), nIndex, pvInfo?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun SetUserObjectInformationA(hObj: CPointer<*>?, nIndex: Int, pvInfo: CPointer<*>?, nLength: UInt): Int = proc(procs, 25, "USER32.dll", "SetUserObjectInformationA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hObj), nIndex, address(pvInfo), nLength.toInt())

fun SetUserObjectInformationA(hObj: CValuesRef<*>?, nIndex: Int, pvInfo: CValuesRef<*>?, nLength: UInt): Int = memScoped { SetUserObjectInformationA(hObj?.getPointer(this), nIndex, pvInfo?.getPointer(this), nLength) }

fun SetUserObjectInformationW(hObj: CPointer<*>?, nIndex: Int, pvInfo: CPointer<*>?, nLength: UInt): Int = proc(procs, 26, "USER32.dll", "SetUserObjectInformationW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hObj), nIndex, address(pvInfo), nLength.toInt())

fun SetUserObjectInformationW(hObj: CValuesRef<*>?, nIndex: Int, pvInfo: CValuesRef<*>?, nLength: UInt): Int = memScoped { SetUserObjectInformationW(hObj?.getPointer(this), nIndex, pvInfo?.getPointer(this), nLength) }

fun BroadcastSystemMessageExA(flags: UInt, lpInfo: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, pbsmInfo: CPointer<*>?): Int = proc(procs, 27, "USER32.dll", "BroadcastSystemMessageExA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(lpInfo), Msg.toInt(), wParam.toLong(), lParam, address(pbsmInfo))

fun BroadcastSystemMessageExA(flags: UInt, lpInfo: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, pbsmInfo: CValuesRef<*>?): Int = memScoped { BroadcastSystemMessageExA(flags, lpInfo?.getPointer(this), Msg, wParam, lParam, pbsmInfo?.getPointer(this)) }

fun BroadcastSystemMessageExW(flags: UInt, lpInfo: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, pbsmInfo: CPointer<*>?): Int = proc(procs, 28, "USER32.dll", "BroadcastSystemMessageExW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(lpInfo), Msg.toInt(), wParam.toLong(), lParam, address(pbsmInfo))

fun BroadcastSystemMessageExW(flags: UInt, lpInfo: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, pbsmInfo: CValuesRef<*>?): Int = memScoped { BroadcastSystemMessageExW(flags, lpInfo?.getPointer(this), Msg, wParam, lParam, pbsmInfo?.getPointer(this)) }

fun BroadcastSystemMessageA(flags: UInt, lpInfo: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 29, "USER32.dll", "BroadcastSystemMessageA").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(flags.toInt(), address(lpInfo), Msg.toInt(), wParam.toLong(), lParam)

fun BroadcastSystemMessageA(flags: UInt, lpInfo: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { BroadcastSystemMessageA(flags, lpInfo?.getPointer(this), Msg, wParam, lParam) }

fun BroadcastSystemMessageW(flags: UInt, lpInfo: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 30, "USER32.dll", "BroadcastSystemMessageW").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(flags.toInt(), address(lpInfo), Msg.toInt(), wParam.toLong(), lParam)

fun BroadcastSystemMessageW(flags: UInt, lpInfo: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { BroadcastSystemMessageW(flags, lpInfo?.getPointer(this), Msg, wParam, lParam) }

typealias BROADCAST_SYSTEM_MESSAGE_FLAGS = UInt

const val BSF_ALLOWSFW: UInt = 0x80u

const val BSF_FLUSHDISK: UInt = 0x4u

const val BSF_FORCEIFHUNG: UInt = 0x20u

const val BSF_IGNORECURRENTTASK: UInt = 0x2u

const val BSF_NOHANG: UInt = 0x8u

const val BSF_NOTIMEOUTIFNOTHUNG: UInt = 0x40u

const val BSF_POSTMESSAGE: UInt = 0x10u

const val BSF_QUERY: UInt = 0x1u

const val BSF_SENDNOTIFYMESSAGE: UInt = 0x100u

const val BSF_LUID: UInt = 0x400u

const val BSF_RETURNHDESK: UInt = 0x200u

typealias BROADCAST_SYSTEM_MESSAGE_INFO = UInt

const val BSM_ALLCOMPONENTS: UInt = 0x0u

const val BSM_ALLDESKTOPS: UInt = 0x10u

const val BSM_APPLICATIONS: UInt = 0x8u

class BSMINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hdesk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val luid: platform.windows.LUID get() = memberAt(24L)
}

typealias DESKTOP_ACCESS_FLAGS = UInt

const val DESKTOP_DELETE: UInt = 0x10000u

const val DESKTOP_READ_CONTROL: UInt = 0x20000u

const val DESKTOP_WRITE_DAC: UInt = 0x40000u

const val DESKTOP_WRITE_OWNER: UInt = 0x80000u

const val DESKTOP_SYNCHRONIZE: UInt = 0x100000u

const val DESKTOP_READOBJECTS: UInt = 0x1u

const val DESKTOP_CREATEWINDOW: UInt = 0x2u

const val DESKTOP_CREATEMENU: UInt = 0x4u

const val DESKTOP_HOOKCONTROL: UInt = 0x8u

const val DESKTOP_JOURNALRECORD: UInt = 0x10u

const val DESKTOP_JOURNALPLAYBACK: UInt = 0x20u

const val DESKTOP_ENUMERATE: UInt = 0x40u

const val DESKTOP_WRITEOBJECTS: UInt = 0x80u

const val DESKTOP_SWITCHDESKTOP: UInt = 0x100u

typealias DESKTOP_CONTROL_FLAGS = UInt

const val DF_ALLOWOTHERACCOUNTHOOK: UInt = 0x1u

typealias HDESK = COpaquePointer?

typealias HWINSTA = COpaquePointer?

class USEROBJECTFLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fInherit: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fReserved: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias USER_OBJECT_INFORMATION_INDEX = Int

const val UOI_FLAGS: Int = 1

const val UOI_HEAPSIZE: Int = 5

const val UOI_IO: Int = 6

const val UOI_NAME: Int = 2

const val UOI_TYPE: Int = 3

const val UOI_USER_SID: Int = 4

