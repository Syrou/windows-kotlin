@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.windowsandmessaging

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(428)

class ACCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var fVirt: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var key: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var cmd: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

typealias ACCEL_VIRT_FLAGS = UByte

const val FVIRTKEY: UByte = 1u

const val FNOINVERT: UByte = 2u

const val FSHIFT: UByte = 4u

const val FCONTROL: UByte = 8u

const val FALT: UByte = 16u

class ALTTABINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cItems: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cColumns: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cRows: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iColFocus: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iRowFocus: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cxItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cyItem: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val ptStart: platform.windows.POINT get() = memberAt(32L)
}

typealias ANIMATE_WINDOW_FLAGS = UInt

const val AW_ACTIVATE: UInt = 0x20000u

const val AW_BLEND: UInt = 0x80000u

const val AW_CENTER: UInt = 0x10u

const val AW_HIDE: UInt = 0x10000u

const val AW_HOR_POSITIVE: UInt = 0x1u

const val AW_HOR_NEGATIVE: UInt = 0x2u

const val AW_SLIDE: UInt = 0x40000u

const val AW_VER_POSITIVE: UInt = 0x4u

const val AW_VER_NEGATIVE: UInt = 0x8u

class ANIMATIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iMinAnimate: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class AUDIODESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Enabled: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Locale: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

const val WM_CONTEXTMENU: UInt = 0x7bu

const val WM_UNICHAR: UInt = 0x109u

const val WM_PRINTCLIENT: UInt = 0x318u

const val WM_NOTIFY: UInt = 0x4eu

val GUID_IO_VOLUME_CHANGE: CValue<GUID> get() = guidOf(0x7373654au, 0x812au, 0x11d0u, 0xbec708002be2092fuL)

val GUID_IO_VOLUME_DISMOUNT: CValue<GUID> get() = guidOf(0xd16a55e8u, 0x1059u, 0x11d2u, 0x8ffd00a0c9a06d32uL)

val GUID_IO_VOLUME_DISMOUNT_FAILED: CValue<GUID> get() = guidOf(0xe3c5b178u, 0x105du, 0x11d2u, 0x8ffd00a0c9a06d32uL)

val GUID_IO_VOLUME_MOUNT: CValue<GUID> get() = guidOf(0xb5804878u, 0x1a96u, 0x11d2u, 0x8ffd00a0c9a06d32uL)

val GUID_IO_VOLUME_LOCK: CValue<GUID> get() = guidOf(0x50708874u, 0xc9afu, 0x11d1u, 0x8fef00a0c9a06d32uL)

val GUID_IO_VOLUME_LOCK_FAILED: CValue<GUID> get() = guidOf(0xae2eed10u, 0xba8u, 0x11d2u, 0x8ffb00a0c9a06d32uL)

val GUID_IO_VOLUME_UNLOCK: CValue<GUID> get() = guidOf(0x9a8c3d68u, 0xd0cbu, 0x11d1u, 0x8fef00a0c9a06d32uL)

val GUID_IO_VOLUME_NAME_CHANGE: CValue<GUID> get() = guidOf(0x2de97f83u, 0x4c06u, 0x11d2u, 0xa53200609713055auL)

val GUID_IO_VOLUME_NEED_CHKDSK: CValue<GUID> get() = guidOf(0x799a0960u, 0xa0bu, 0x4e03u, 0xad882fa7c6ce748auL)

val GUID_IO_VOLUME_WORM_NEAR_FULL: CValue<GUID> get() = guidOf(0xf3bfff82u, 0xf3deu, 0x48d2u, 0xaf95457f80b763f2uL)

val GUID_IO_VOLUME_WEARING_OUT: CValue<GUID> get() = guidOf(0x873113cau, 0x1486u, 0x4508u, 0x82acc3b2e5297aaauL)

val GUID_IO_VOLUME_FORCE_CLOSED: CValue<GUID> get() = guidOf(0x411ad84fu, 0x433eu, 0x4dc2u, 0xa5ae4a2d1a2de654uL)

val GUID_IO_VOLUME_INFO_MAKE_COMPAT: CValue<GUID> get() = guidOf(0x3ab9a0d2u, 0xef80u, 0x45cfu, 0x8cdccbe02a212906uL)

val GUID_IO_VOLUME_PREPARING_EJECT: CValue<GUID> get() = guidOf(0xc79eb16eu, 0xdacu, 0x4e7au, 0xa86cb25ceeaa88f6uL)

val GUID_IO_VOLUME_BACKGROUND_FORMAT: CValue<GUID> get() = guidOf(0xa2e5fc86u, 0xd5cdu, 0x4038u, 0xb2e34445065c2377uL)

val GUID_IO_VOLUME_PHYSICAL_CONFIGURATION_CHANGE: CValue<GUID> get() = guidOf(0x2de97f84u, 0x4c06u, 0x11d2u, 0xa53200609713055auL)

val GUID_IO_VOLUME_PREPARE_DELETE: CValue<GUID> get() = guidOf(0xac0707fbu, 0x4a9au, 0x4c81u, 0x9e2e385b79a8fd28uL)

val GUID_IO_VOLUME_UNIQUE_ID_CHANGE: CValue<GUID> get() = guidOf(0xaf39da42u, 0x6622u, 0x41f5u, 0x970b139d092fa3d9uL)

val GUID_IO_VOLUME_FVE_STATUS_CHANGE: CValue<GUID> get() = guidOf(0x62998b2u, 0xee1fu, 0x4b6au, 0xb857e76cbbe9a6dauL)

val GUID_IO_VOLUME_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0x53f5630du, 0xb6bfu, 0x11d0u, 0x94f200a0c91efb8buL)

val GUID_IO_VOLUME_CHANGE_SIZE: CValue<GUID> get() = guidOf(0x3a1625beu, 0xad03u, 0x49f1u, 0x8ef86bbac182d1fduL)

val GUID_IO_MEDIA_ARRIVAL: CValue<GUID> get() = guidOf(0xd07433c0u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_MEDIA_REMOVAL: CValue<GUID> get() = guidOf(0xd07433c1u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_CDROM_EXCLUSIVE_LOCK: CValue<GUID> get() = guidOf(0xbc56c139u, 0x7a10u, 0x47eeu, 0xa2944c6a38f0149auL)

val GUID_IO_CDROM_EXCLUSIVE_UNLOCK: CValue<GUID> get() = guidOf(0xa3b6d27du, 0x5e35u, 0x4885u, 0x81e5ee18c00ed779uL)

val GUID_IO_DEVICE_BECOMING_READY: CValue<GUID> get() = guidOf(0xd07433f0u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_DEVICE_EXTERNAL_REQUEST: CValue<GUID> get() = guidOf(0xd07433d0u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_MEDIA_EJECT_REQUEST: CValue<GUID> get() = guidOf(0xd07433d1u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_DRIVE_REQUIRES_CLEANING: CValue<GUID> get() = guidOf(0x7207877cu, 0x90edu, 0x44e5u, 0xa00081428d4c79bbuL)

val GUID_IO_TAPE_ERASE: CValue<GUID> get() = guidOf(0x852d11ebu, 0x4bb8u, 0x4507u, 0x9d9b417cc2b1b438uL)

val GUID_DEVICE_EVENT_RBC: CValue<GUID> get() = guidOf(0xd0744792u, 0xa98eu, 0x11d2u, 0x917a00a0c9068ff3uL)

val GUID_IO_DISK_CLONE_ARRIVAL: CValue<GUID> get() = guidOf(0x6a61885bu, 0x7c39u, 0x43ddu, 0x9b56b8ac22a549aauL)

val GUID_IO_DISK_LAYOUT_CHANGE: CValue<GUID> get() = guidOf(0x11dff54cu, 0x8469u, 0x41f9u, 0xb3deef836487c54auL)

val GUID_IO_DISK_HEALTH_NOTIFICATION: CValue<GUID> get() = guidOf(0xf1bd644u, 0x3916u, 0x49c5u, 0xb063991940118fb2uL)

const val STRSAFE_USE_SECURE_CRT: UInt = 0x0u

const val STRSAFE_MAX_CCH: UInt = 0x7fffffffu

const val STRSAFE_MAX_LENGTH: UInt = 0x7ffffffeu

const val STRSAFE_IGNORE_NULLS: UInt = 0x100u

const val STRSAFE_FILL_BEHIND_NULL: UInt = 0x200u

const val STRSAFE_FILL_ON_FAILURE: UInt = 0x400u

const val STRSAFE_NULL_ON_FAILURE: UInt = 0x800u

const val STRSAFE_NO_TRUNCATION: UInt = 0x1000u

const val STRSAFE_E_INSUFFICIENT_BUFFER: Int = -2147024774

const val STRSAFE_E_INVALID_PARAMETER: Int = -2147024809

const val STRSAFE_E_END_OF_FILE: Int = -2147024858

const val __WARNING_CYCLOMATIC_COMPLEXITY: UInt = 0x703eu

const val __WARNING_USING_UNINIT_VAR: UInt = 0x1771u

const val __WARNING_RETURN_UNINIT_VAR: UInt = 0x17d5u

const val __WARNING_DEREF_NULL_PTR: UInt = 0x177bu

const val __WARNING_MISSING_ZERO_TERMINATION2: UInt = 0x17a6u

const val __WARNING_WRITE_OVERRUN: UInt = 0x18f2u

const val __WARNING_INVALID_PARAM_VALUE_1: UInt = 0x18f3u

const val __WARNING_UNSAFE_STRING_FUNCTION: UInt = 0x61c1u

const val __WARNING_INCORRECT_ANNOTATION: UInt = 0x6597u

const val __WARNING_POTENTIAL_BUFFER_OVERFLOW_HIGH_PRIORITY: UInt = 0x659fu

const val __WARNING_PRECONDITION_NULLTERMINATION_VIOLATION: UInt = 0x65b3u

const val __WARNING_POSTCONDITION_NULLTERMINATION_VIOLATION: UInt = 0x65b4u

const val __WARNING_HIGH_PRIORITY_OVERFLOW_POSTCONDITION: UInt = 0x65bdu

const val __WARNING_RANGE_POSTCONDITION_VIOLATION: UInt = 0x65cdu

const val __WARNING_POTENTIAL_RANGE_POSTCONDITION_VIOLATION: UInt = 0x65d7u

const val __WARNING_INVALID_PARAM_VALUE_3: UInt = 0x6e17u

const val __WARNING_RETURNING_BAD_RESULT: UInt = 0x6e24u

const val __WARNING_BANNED_API_USAGE: UInt = 0x702fu

const val __WARNING_POST_EXPECTED: UInt = 0x6e32u

const val WM_DEVICECHANGE: UInt = 0x219u

const val BSF_MSGSRV32ISOK: UInt = 0x80000000u

const val BSF_MSGSRV32ISOK_BIT: UInt = 0x1fu

const val BSM_VXDS: UInt = 0x1u

const val BSM_NETDRIVER: UInt = 0x2u

const val BSM_INSTALLABLEDRIVERS: UInt = 0x4u

const val DBT_APPYBEGIN: UInt = 0x0u

const val DBT_APPYEND: UInt = 0x1u

const val DBT_DEVNODES_CHANGED: UInt = 0x7u

const val DBT_QUERYCHANGECONFIG: UInt = 0x17u

const val DBT_CONFIGCHANGED: UInt = 0x18u

const val DBT_CONFIGCHANGECANCELED: UInt = 0x19u

const val DBT_MONITORCHANGE: UInt = 0x1bu

const val DBT_SHELLLOGGEDON: UInt = 0x20u

const val DBT_CONFIGMGAPI32: UInt = 0x22u

const val DBT_VXDINITCOMPLETE: UInt = 0x23u

const val DBT_VOLLOCKQUERYLOCK: UInt = 0x8041u

const val DBT_VOLLOCKLOCKTAKEN: UInt = 0x8042u

const val DBT_VOLLOCKLOCKFAILED: UInt = 0x8043u

const val DBT_VOLLOCKQUERYUNLOCK: UInt = 0x8044u

const val DBT_VOLLOCKLOCKRELEASED: UInt = 0x8045u

const val DBT_VOLLOCKUNLOCKFAILED: UInt = 0x8046u

const val LOCKP_ALLOW_WRITES: UInt = 0x1u

const val LOCKP_FAIL_WRITES: UInt = 0x0u

const val LOCKP_FAIL_MEM_MAPPING: UInt = 0x2u

const val LOCKP_ALLOW_MEM_MAPPING: UInt = 0x0u

const val LOCKP_USER_MASK: UInt = 0x3u

const val LOCKP_LOCK_FOR_FORMAT: UInt = 0x4u

const val LOCKF_LOGICAL_LOCK: UInt = 0x0u

const val LOCKF_PHYSICAL_LOCK: UInt = 0x1u

const val DBT_NO_DISK_SPACE: UInt = 0x47u

const val DBT_LOW_DISK_SPACE: UInt = 0x48u

const val DBT_CONFIGMGPRIVATE: UInt = 0x7fffu

const val DBT_DEVICEARRIVAL: UInt = 0x8000u

const val DBT_DEVICEQUERYREMOVE: UInt = 0x8001u

const val DBT_DEVICEQUERYREMOVEFAILED: UInt = 0x8002u

const val DBT_DEVICEREMOVEPENDING: UInt = 0x8003u

const val DBT_DEVICEREMOVECOMPLETE: UInt = 0x8004u

const val DBT_DEVICETYPESPECIFIC: UInt = 0x8005u

const val DBT_CUSTOMEVENT: UInt = 0x8006u

const val DBT_DEVTYP_DEVNODE: UInt = 0x1u

const val DBT_DEVTYP_NET: UInt = 0x4u

const val DBTF_RESOURCE: UInt = 0x1u

const val DBTF_XPORT: UInt = 0x2u

const val DBTF_SLOWNET: UInt = 0x4u

const val DBT_VPOWERDAPI: UInt = 0x8100u

const val DBT_USERDEFINED: UInt = 0xffffu

val RT_CURSOR: COpaquePointer? get() = (1L).toCPointer()

val RT_BITMAP: COpaquePointer? get() = (2L).toCPointer()

val RT_ICON: COpaquePointer? get() = (3L).toCPointer()

val RT_MENU: COpaquePointer? get() = (4L).toCPointer()

val RT_DIALOG: COpaquePointer? get() = (5L).toCPointer()

val RT_FONTDIR: COpaquePointer? get() = (7L).toCPointer()

val RT_FONT: COpaquePointer? get() = (8L).toCPointer()

val RT_ACCELERATOR: COpaquePointer? get() = (9L).toCPointer()

val RT_MESSAGETABLE: COpaquePointer? get() = (11L).toCPointer()

const val DIFFERENCE: UInt = 0xbu

val RT_VERSION: COpaquePointer? get() = (16L).toCPointer()

val RT_DLGINCLUDE: COpaquePointer? get() = (17L).toCPointer()

val RT_PLUGPLAY: COpaquePointer? get() = (19L).toCPointer()

val RT_VXD: COpaquePointer? get() = (20L).toCPointer()

val RT_ANICURSOR: COpaquePointer? get() = (21L).toCPointer()

val RT_ANIICON: COpaquePointer? get() = (22L).toCPointer()

val RT_HTML: COpaquePointer? get() = (23L).toCPointer()

const val CREATEPROCESS_MANIFEST_RESOURCE_ID: UInt = 0x1u

const val ISOLATIONAWARE_MANIFEST_RESOURCE_ID: UInt = 0x2u

const val ISOLATIONAWARE_NOSTATICIMPORT_MANIFEST_RESOURCE_ID: UInt = 0x3u

const val ISOLATIONPOLICY_MANIFEST_RESOURCE_ID: UInt = 0x4u

const val ISOLATIONPOLICY_BROWSER_MANIFEST_RESOURCE_ID: UInt = 0x5u

const val MINIMUM_RESERVED_MANIFEST_RESOURCE_ID: UInt = 0x1u

const val MAXIMUM_RESERVED_MANIFEST_RESOURCE_ID: UInt = 0x10u

const val SB_MIN: UInt = 0x0u

const val HIDE_WINDOW: UInt = 0x0u

const val SHOW_OPENWINDOW: UInt = 0x1u

const val SHOW_ICONWINDOW: UInt = 0x2u

const val SHOW_FULLSCREEN: UInt = 0x3u

const val SHOW_OPENNOACTIVATE: UInt = 0x4u

const val KF_EXTENDED: UInt = 0x100u

const val KF_DLGMODE: UInt = 0x800u

const val KF_MENUMODE: UInt = 0x1000u

const val KF_ALTDOWN: UInt = 0x2000u

const val KF_REPEAT: UInt = 0x4000u

const val KF_UP: UInt = 0x8000u

const val WH_MIN: Int = -1

const val WH_HARDWARE: UInt = 0x8u

const val WH_MAX: UInt = 0xeu

const val WH_MINHOOK: Int = -1

const val WH_MAXHOOK: UInt = 0xeu

const val HC_ACTION: UInt = 0x0u

const val HC_GETNEXT: UInt = 0x1u

const val HC_SKIP: UInt = 0x2u

const val HC_NOREMOVE: UInt = 0x3u

const val HC_NOREM: UInt = 0x3u

const val HC_SYSMODALON: UInt = 0x4u

const val HC_SYSMODALOFF: UInt = 0x5u

const val HCBT_MOVESIZE: UInt = 0x0u

const val HCBT_MINMAX: UInt = 0x1u

const val HCBT_QS: UInt = 0x2u

const val HCBT_CREATEWND: UInt = 0x3u

const val HCBT_DESTROYWND: UInt = 0x4u

const val HCBT_ACTIVATE: UInt = 0x5u

const val HCBT_CLICKSKIPPED: UInt = 0x6u

const val HCBT_KEYSKIPPED: UInt = 0x7u

const val HCBT_SYSCOMMAND: UInt = 0x8u

const val HCBT_SETFOCUS: UInt = 0x9u

const val WTS_CONSOLE_CONNECT: UInt = 0x1u

const val WTS_CONSOLE_DISCONNECT: UInt = 0x2u

const val WTS_REMOTE_CONNECT: UInt = 0x3u

const val WTS_REMOTE_DISCONNECT: UInt = 0x4u

const val WTS_SESSION_LOGON: UInt = 0x5u

const val WTS_SESSION_LOGOFF: UInt = 0x6u

const val WTS_SESSION_LOCK: UInt = 0x7u

const val WTS_SESSION_UNLOCK: UInt = 0x8u

const val WTS_SESSION_REMOTE_CONTROL: UInt = 0x9u

const val WTS_SESSION_CREATE: UInt = 0xau

const val WTS_SESSION_TERMINATE: UInt = 0xbu

const val WTS_SESSION_DESKTOP_READY: UInt = 0xfu

const val MSGF_DIALOGBOX: UInt = 0x0u

const val MSGF_MESSAGEBOX: UInt = 0x1u

const val MSGF_MENU: UInt = 0x2u

const val MSGF_SCROLLBAR: UInt = 0x5u

const val MSGF_NEXTWINDOW: UInt = 0x6u

const val MSGF_MAX: UInt = 0x8u

const val MSGF_USER: UInt = 0x1000u

const val HSHELL_WINDOWCREATED: UInt = 0x1u

const val HSHELL_WINDOWDESTROYED: UInt = 0x2u

const val HSHELL_ACTIVATESHELLWINDOW: UInt = 0x3u

const val HSHELL_WINDOWACTIVATED: UInt = 0x4u

const val HSHELL_GETMINRECT: UInt = 0x5u

const val HSHELL_REDRAW: UInt = 0x6u

const val HSHELL_TASKMAN: UInt = 0x7u

const val HSHELL_LANGUAGE: UInt = 0x8u

const val HSHELL_SYSMENU: UInt = 0x9u

const val HSHELL_ENDTASK: UInt = 0xau

const val HSHELL_ACCESSIBILITYSTATE: UInt = 0xbu

const val HSHELL_APPCOMMAND: UInt = 0xcu

const val HSHELL_WINDOWREPLACED: UInt = 0xdu

const val HSHELL_WINDOWREPLACING: UInt = 0xeu

const val HSHELL_MONITORCHANGED: UInt = 0x10u

const val HSHELL_HIGHBIT: UInt = 0x8000u

const val FAPPCOMMAND_MOUSE: UInt = 0x8000u

const val FAPPCOMMAND_KEY: UInt = 0x0u

const val FAPPCOMMAND_OEM: UInt = 0x1000u

const val FAPPCOMMAND_MASK: UInt = 0xf000u

const val LLMHF_INJECTED: UInt = 0x1u

const val LLMHF_LOWER_IL_INJECTED: UInt = 0x2u

const val HKL_PREV: UInt = 0x0u

const val HKL_NEXT: UInt = 0x1u

const val INPUTLANGCHANGE_SYSCHARSET: UInt = 0x1u

const val INPUTLANGCHANGE_FORWARD: UInt = 0x2u

const val INPUTLANGCHANGE_BACKWARD: UInt = 0x4u

const val KL_NAMELENGTH: UInt = 0x9u

const val WINSTA_ENUMDESKTOPS: Int = 1

const val WINSTA_READATTRIBUTES: Int = 2

const val WINSTA_ACCESSCLIPBOARD: Int = 4

const val WINSTA_CREATEDESKTOP: Int = 8

const val WINSTA_WRITEATTRIBUTES: Int = 16

const val WINSTA_ACCESSGLOBALATOMS: Int = 32

const val WINSTA_EXITWINDOWS: Int = 64

const val WINSTA_ENUMERATE: Int = 256

const val WINSTA_READSCREEN: Int = 512

const val CWF_CREATE_ONLY: UInt = 0x1u

const val WSF_VISIBLE: Int = 1

const val UOI_TIMERPROC_EXCEPTION_SUPPRESSION: UInt = 0x7u

const val WM_NULL: UInt = 0x0u

const val WM_CREATE: UInt = 0x1u

const val WM_DESTROY: UInt = 0x2u

const val WM_MOVE: UInt = 0x3u

const val WM_SIZE: UInt = 0x5u

const val WM_ACTIVATE: UInt = 0x6u

const val WA_INACTIVE: UInt = 0x0u

const val WA_ACTIVE: UInt = 0x1u

const val WA_CLICKACTIVE: UInt = 0x2u

const val WM_SETFOCUS: UInt = 0x7u

const val WM_KILLFOCUS: UInt = 0x8u

const val WM_ENABLE: UInt = 0xau

const val WM_SETREDRAW: UInt = 0xbu

const val WM_SETTEXT: UInt = 0xcu

const val WM_GETTEXT: UInt = 0xdu

const val WM_GETTEXTLENGTH: UInt = 0xeu

const val WM_PAINT: UInt = 0xfu

const val WM_CLOSE: UInt = 0x10u

const val WM_QUERYENDSESSION: UInt = 0x11u

const val WM_QUERYOPEN: UInt = 0x13u

const val WM_ENDSESSION: UInt = 0x16u

const val WM_QUIT: UInt = 0x12u

const val WM_ERASEBKGND: UInt = 0x14u

const val WM_SYSCOLORCHANGE: UInt = 0x15u

const val WM_SHOWWINDOW: UInt = 0x18u

const val WM_WININICHANGE: UInt = 0x1au

const val WM_SETTINGCHANGE: UInt = 0x1au

const val WM_DEVMODECHANGE: UInt = 0x1bu

const val WM_ACTIVATEAPP: UInt = 0x1cu

const val WM_FONTCHANGE: UInt = 0x1du

const val WM_TIMECHANGE: UInt = 0x1eu

const val WM_CANCELMODE: UInt = 0x1fu

const val WM_SETCURSOR: UInt = 0x20u

const val WM_MOUSEACTIVATE: UInt = 0x21u

const val WM_CHILDACTIVATE: UInt = 0x22u

const val WM_QUEUESYNC: UInt = 0x23u

const val WM_GETMINMAXINFO: UInt = 0x24u

const val WM_PAINTICON: UInt = 0x26u

const val WM_ICONERASEBKGND: UInt = 0x27u

const val WM_NEXTDLGCTL: UInt = 0x28u

const val WM_SPOOLERSTATUS: UInt = 0x2au

const val WM_DRAWITEM: UInt = 0x2bu

const val WM_MEASUREITEM: UInt = 0x2cu

const val WM_DELETEITEM: UInt = 0x2du

const val WM_VKEYTOITEM: UInt = 0x2eu

const val WM_CHARTOITEM: UInt = 0x2fu

const val WM_SETFONT: UInt = 0x30u

const val WM_GETFONT: UInt = 0x31u

const val WM_SETHOTKEY: UInt = 0x32u

const val WM_GETHOTKEY: UInt = 0x33u

const val WM_QUERYDRAGICON: UInt = 0x37u

const val WM_COMPAREITEM: UInt = 0x39u

const val WM_GETOBJECT: UInt = 0x3du

const val WM_COMPACTING: UInt = 0x41u

const val WM_COMMNOTIFY: UInt = 0x44u

const val WM_WINDOWPOSCHANGING: UInt = 0x46u

const val WM_WINDOWPOSCHANGED: UInt = 0x47u

const val WM_POWER: UInt = 0x48u

const val PWR_OK: UInt = 0x1u

const val PWR_FAIL: Int = -1

const val PWR_SUSPENDREQUEST: UInt = 0x1u

const val PWR_SUSPENDRESUME: UInt = 0x2u

const val PWR_CRITICALRESUME: UInt = 0x3u

const val WM_COPYDATA: UInt = 0x4au

const val WM_CANCELJOURNAL: UInt = 0x4bu

const val WM_INPUTLANGCHANGEREQUEST: UInt = 0x50u

const val WM_INPUTLANGCHANGE: UInt = 0x51u

const val WM_TCARD: UInt = 0x52u

const val WM_HELP: UInt = 0x53u

const val WM_USERCHANGED: UInt = 0x54u

const val WM_NOTIFYFORMAT: UInt = 0x55u

const val NFR_ANSI: UInt = 0x1u

const val NFR_UNICODE: UInt = 0x2u

const val NF_QUERY: UInt = 0x3u

const val NF_REQUERY: UInt = 0x4u

const val WM_STYLECHANGING: UInt = 0x7cu

const val WM_STYLECHANGED: UInt = 0x7du

const val WM_DISPLAYCHANGE: UInt = 0x7eu

const val WM_GETICON: UInt = 0x7fu

const val WM_SETICON: UInt = 0x80u

const val WM_NCCREATE: UInt = 0x81u

const val WM_NCDESTROY: UInt = 0x82u

const val WM_NCCALCSIZE: UInt = 0x83u

const val WM_NCHITTEST: UInt = 0x84u

const val WM_NCPAINT: UInt = 0x85u

const val WM_NCACTIVATE: UInt = 0x86u

const val WM_GETDLGCODE: UInt = 0x87u

const val WM_SYNCPAINT: UInt = 0x88u

const val WM_NCMOUSEMOVE: UInt = 0xa0u

const val WM_NCLBUTTONDOWN: UInt = 0xa1u

const val WM_NCLBUTTONUP: UInt = 0xa2u

const val WM_NCLBUTTONDBLCLK: UInt = 0xa3u

const val WM_NCRBUTTONDOWN: UInt = 0xa4u

const val WM_NCRBUTTONUP: UInt = 0xa5u

const val WM_NCRBUTTONDBLCLK: UInt = 0xa6u

const val WM_NCMBUTTONDOWN: UInt = 0xa7u

const val WM_NCMBUTTONUP: UInt = 0xa8u

const val WM_NCMBUTTONDBLCLK: UInt = 0xa9u

const val WM_NCXBUTTONDOWN: UInt = 0xabu

const val WM_NCXBUTTONUP: UInt = 0xacu

const val WM_NCXBUTTONDBLCLK: UInt = 0xadu

const val WM_INPUT_DEVICE_CHANGE: UInt = 0xfeu

const val WM_INPUT: UInt = 0xffu

const val WM_KEYFIRST: UInt = 0x100u

const val WM_KEYDOWN: UInt = 0x100u

const val WM_KEYUP: UInt = 0x101u

const val WM_CHAR: UInt = 0x102u

const val WM_DEADCHAR: UInt = 0x103u

const val WM_SYSKEYDOWN: UInt = 0x104u

const val WM_SYSKEYUP: UInt = 0x105u

const val WM_SYSCHAR: UInt = 0x106u

const val WM_SYSDEADCHAR: UInt = 0x107u

const val WM_KEYLAST: UInt = 0x109u

const val UNICODE_NOCHAR: UInt = 0xffffu

const val WM_IME_STARTCOMPOSITION: UInt = 0x10du

const val WM_IME_ENDCOMPOSITION: UInt = 0x10eu

const val WM_IME_COMPOSITION: UInt = 0x10fu

const val WM_IME_KEYLAST: UInt = 0x10fu

const val WM_INITDIALOG: UInt = 0x110u

const val WM_COMMAND: UInt = 0x111u

const val WM_SYSCOMMAND: UInt = 0x112u

const val WM_TIMER: UInt = 0x113u

const val WM_HSCROLL: UInt = 0x114u

const val WM_VSCROLL: UInt = 0x115u

const val WM_INITMENU: UInt = 0x116u

const val WM_INITMENUPOPUP: UInt = 0x117u

const val WM_GESTURE: UInt = 0x119u

const val WM_GESTURENOTIFY: UInt = 0x11au

const val WM_MENUSELECT: UInt = 0x11fu

const val WM_MENUCHAR: UInt = 0x120u

const val WM_ENTERIDLE: UInt = 0x121u

const val WM_MENURBUTTONUP: UInt = 0x122u

const val WM_MENUDRAG: UInt = 0x123u

const val WM_MENUGETOBJECT: UInt = 0x124u

const val WM_UNINITMENUPOPUP: UInt = 0x125u

const val WM_MENUCOMMAND: UInt = 0x126u

const val WM_CHANGEUISTATE: UInt = 0x127u

const val WM_UPDATEUISTATE: UInt = 0x128u

const val WM_QUERYUISTATE: UInt = 0x129u

const val UIS_SET: UInt = 0x1u

const val UIS_CLEAR: UInt = 0x2u

const val UIS_INITIALIZE: UInt = 0x3u

const val UISF_HIDEFOCUS: UInt = 0x1u

const val UISF_HIDEACCEL: UInt = 0x2u

const val UISF_ACTIVE: UInt = 0x4u

const val WM_CTLCOLORMSGBOX: UInt = 0x132u

const val WM_CTLCOLOREDIT: UInt = 0x133u

const val WM_CTLCOLORLISTBOX: UInt = 0x134u

const val WM_CTLCOLORBTN: UInt = 0x135u

const val WM_CTLCOLORDLG: UInt = 0x136u

const val WM_CTLCOLORSCROLLBAR: UInt = 0x137u

const val WM_CTLCOLORSTATIC: UInt = 0x138u

const val MN_GETHMENU: UInt = 0x1e1u

const val WM_MOUSEFIRST: UInt = 0x200u

const val WM_MOUSEMOVE: UInt = 0x200u

const val WM_LBUTTONDOWN: UInt = 0x201u

const val WM_LBUTTONUP: UInt = 0x202u

const val WM_LBUTTONDBLCLK: UInt = 0x203u

const val WM_RBUTTONDOWN: UInt = 0x204u

const val WM_RBUTTONUP: UInt = 0x205u

const val WM_RBUTTONDBLCLK: UInt = 0x206u

const val WM_MBUTTONDOWN: UInt = 0x207u

const val WM_MBUTTONUP: UInt = 0x208u

const val WM_MBUTTONDBLCLK: UInt = 0x209u

const val WM_MOUSEWHEEL: UInt = 0x20au

const val WM_XBUTTONDOWN: UInt = 0x20bu

const val WM_XBUTTONUP: UInt = 0x20cu

const val WM_XBUTTONDBLCLK: UInt = 0x20du

const val WM_MOUSEHWHEEL: UInt = 0x20eu

const val WM_MOUSELAST: UInt = 0x20eu

const val WHEEL_DELTA: UInt = 0x78u

const val XBUTTON1: UShort = 1u

const val XBUTTON2: UShort = 2u

const val WM_PARENTNOTIFY: UInt = 0x210u

const val WM_ENTERMENULOOP: UInt = 0x211u

const val WM_EXITMENULOOP: UInt = 0x212u

const val WM_NEXTMENU: UInt = 0x213u

const val WM_SIZING: UInt = 0x214u

const val WM_CAPTURECHANGED: UInt = 0x215u

const val WM_MOVING: UInt = 0x216u

const val WM_POWERBROADCAST: UInt = 0x218u

const val PBT_APMQUERYSUSPEND: UInt = 0x0u

const val PBT_APMQUERYSTANDBY: UInt = 0x1u

const val PBT_APMQUERYSUSPENDFAILED: UInt = 0x2u

const val PBT_APMQUERYSTANDBYFAILED: UInt = 0x3u

const val PBT_APMSUSPEND: UInt = 0x4u

const val PBT_APMSTANDBY: UInt = 0x5u

const val PBT_APMRESUMECRITICAL: UInt = 0x6u

const val PBT_APMRESUMESUSPEND: UInt = 0x7u

const val PBT_APMRESUMESTANDBY: UInt = 0x8u

const val PBTF_APMRESUMEFROMFAILURE: UInt = 0x1u

const val PBT_APMBATTERYLOW: UInt = 0x9u

const val PBT_APMPOWERSTATUSCHANGE: UInt = 0xau

const val PBT_APMOEMEVENT: UInt = 0xbu

const val PBT_APMRESUMEAUTOMATIC: UInt = 0x12u

const val PBT_POWERSETTINGCHANGE: UInt = 0x8013u

const val WM_MDICREATE: UInt = 0x220u

const val WM_MDIDESTROY: UInt = 0x221u

const val WM_MDIACTIVATE: UInt = 0x222u

const val WM_MDIRESTORE: UInt = 0x223u

const val WM_MDINEXT: UInt = 0x224u

const val WM_MDIMAXIMIZE: UInt = 0x225u

const val WM_MDITILE: UInt = 0x226u

const val WM_MDICASCADE: UInt = 0x227u

const val WM_MDIICONARRANGE: UInt = 0x228u

const val WM_MDIGETACTIVE: UInt = 0x229u

const val WM_MDISETMENU: UInt = 0x230u

const val WM_ENTERSIZEMOVE: UInt = 0x231u

const val WM_EXITSIZEMOVE: UInt = 0x232u

const val WM_DROPFILES: UInt = 0x233u

const val WM_MDIREFRESHMENU: UInt = 0x234u

const val WM_POINTERDEVICECHANGE: UInt = 0x238u

const val WM_POINTERDEVICEINRANGE: UInt = 0x239u

const val WM_POINTERDEVICEOUTOFRANGE: UInt = 0x23au

const val WM_STOPINERTIA: UInt = 0x23bu

const val WM_ENDINERTIA: UInt = 0x23cu

const val WM_TOUCH: UInt = 0x240u

const val WM_NCPOINTERUPDATE: UInt = 0x241u

const val WM_NCPOINTERDOWN: UInt = 0x242u

const val WM_NCPOINTERUP: UInt = 0x243u

const val WM_POINTERUPDATE: UInt = 0x245u

const val WM_POINTERDOWN: UInt = 0x246u

const val WM_POINTERUP: UInt = 0x247u

const val WM_POINTERENTER: UInt = 0x249u

const val WM_POINTERLEAVE: UInt = 0x24au

const val WM_POINTERACTIVATE: UInt = 0x24bu

const val WM_POINTERCAPTURECHANGED: UInt = 0x24cu

const val WM_TOUCHHITTESTING: UInt = 0x24du

const val WM_POINTERWHEEL: UInt = 0x24eu

const val WM_POINTERHWHEEL: UInt = 0x24fu

const val DM_POINTERHITTEST: UInt = 0x250u

const val WM_POINTERROUTEDTO: UInt = 0x251u

const val WM_POINTERROUTEDAWAY: UInt = 0x252u

const val WM_POINTERROUTEDRELEASED: UInt = 0x253u

const val WM_IME_SETCONTEXT: UInt = 0x281u

const val WM_IME_NOTIFY: UInt = 0x282u

const val WM_IME_CONTROL: UInt = 0x283u

const val WM_IME_COMPOSITIONFULL: UInt = 0x284u

const val WM_IME_SELECT: UInt = 0x285u

const val WM_IME_CHAR: UInt = 0x286u

const val WM_IME_REQUEST: UInt = 0x288u

const val WM_IME_KEYDOWN: UInt = 0x290u

const val WM_IME_KEYUP: UInt = 0x291u

const val WM_NCMOUSEHOVER: UInt = 0x2a0u

const val WM_NCMOUSELEAVE: UInt = 0x2a2u

const val WM_WTSSESSION_CHANGE: UInt = 0x2b1u

const val WM_TABLET_FIRST: UInt = 0x2c0u

const val WM_TABLET_LAST: UInt = 0x2dfu

const val WM_DPICHANGED: UInt = 0x2e0u

const val WM_DPICHANGED_BEFOREPARENT: UInt = 0x2e2u

const val WM_DPICHANGED_AFTERPARENT: UInt = 0x2e3u

const val WM_GETDPISCALEDSIZE: UInt = 0x2e4u

const val WM_CUT: UInt = 0x300u

const val WM_COPY: UInt = 0x301u

const val WM_PASTE: UInt = 0x302u

const val WM_CLEAR: UInt = 0x303u

const val WM_UNDO: UInt = 0x304u

const val WM_RENDERFORMAT: UInt = 0x305u

const val WM_RENDERALLFORMATS: UInt = 0x306u

const val WM_DESTROYCLIPBOARD: UInt = 0x307u

const val WM_DRAWCLIPBOARD: UInt = 0x308u

const val WM_PAINTCLIPBOARD: UInt = 0x309u

const val WM_VSCROLLCLIPBOARD: UInt = 0x30au

const val WM_SIZECLIPBOARD: UInt = 0x30bu

const val WM_ASKCBFORMATNAME: UInt = 0x30cu

const val WM_CHANGECBCHAIN: UInt = 0x30du

const val WM_HSCROLLCLIPBOARD: UInt = 0x30eu

const val WM_QUERYNEWPALETTE: UInt = 0x30fu

const val WM_PALETTEISCHANGING: UInt = 0x310u

const val WM_PALETTECHANGED: UInt = 0x311u

const val WM_HOTKEY: UInt = 0x312u

const val WM_PRINT: UInt = 0x317u

const val WM_APPCOMMAND: UInt = 0x319u

const val WM_THEMECHANGED: UInt = 0x31au

const val WM_CLIPBOARDUPDATE: UInt = 0x31du

const val WM_DWMCOMPOSITIONCHANGED: UInt = 0x31eu

const val WM_DWMNCRENDERINGCHANGED: UInt = 0x31fu

const val WM_DWMCOLORIZATIONCOLORCHANGED: UInt = 0x320u

const val WM_DWMWINDOWMAXIMIZEDCHANGE: UInt = 0x321u

const val WM_DWMSENDICONICTHUMBNAIL: UInt = 0x323u

const val WM_DWMSENDICONICLIVEPREVIEWBITMAP: UInt = 0x326u

const val WM_GETTITLEBARINFOEX: UInt = 0x33fu

const val WM_HANDHELDFIRST: UInt = 0x358u

const val WM_HANDHELDLAST: UInt = 0x35fu

const val WM_AFXFIRST: UInt = 0x360u

const val WM_AFXLAST: UInt = 0x37fu

const val WM_PENWINFIRST: UInt = 0x380u

const val WM_PENWINLAST: UInt = 0x38fu

const val WM_APP: UInt = 0x8000u

const val WM_USER: UInt = 0x400u

const val WMSZ_LEFT: UInt = 0x1u

const val WMSZ_RIGHT: UInt = 0x2u

const val WMSZ_TOP: UInt = 0x3u

const val WMSZ_TOPLEFT: UInt = 0x4u

const val WMSZ_TOPRIGHT: UInt = 0x5u

const val WMSZ_BOTTOM: UInt = 0x6u

const val WMSZ_BOTTOMLEFT: UInt = 0x7u

const val WMSZ_BOTTOMRIGHT: UInt = 0x8u

const val HTERROR: Int = -2

const val HTTRANSPARENT: Int = -1

const val HTNOWHERE: UInt = 0x0u

const val HTCLIENT: UInt = 0x1u

const val HTCAPTION: UInt = 0x2u

const val HTSYSMENU: UInt = 0x3u

const val HTGROWBOX: UInt = 0x4u

const val HTSIZE: UInt = 0x4u

const val HTMENU: UInt = 0x5u

const val HTHSCROLL: UInt = 0x6u

const val HTVSCROLL: UInt = 0x7u

const val HTMINBUTTON: UInt = 0x8u

const val HTMAXBUTTON: UInt = 0x9u

const val HTLEFT: UInt = 0xau

const val HTRIGHT: UInt = 0xbu

const val HTTOP: UInt = 0xcu

const val HTTOPLEFT: UInt = 0xdu

const val HTTOPRIGHT: UInt = 0xeu

const val HTBOTTOM: UInt = 0xfu

const val HTBOTTOMLEFT: UInt = 0x10u

const val HTBOTTOMRIGHT: UInt = 0x11u

const val HTBORDER: UInt = 0x12u

const val HTREDUCE: UInt = 0x8u

const val HTZOOM: UInt = 0x9u

const val HTSIZEFIRST: UInt = 0xau

const val HTSIZELAST: UInt = 0x11u

const val HTOBJECT: UInt = 0x13u

const val HTCLOSE: UInt = 0x14u

const val HTHELP: UInt = 0x15u

const val MA_ACTIVATE: UInt = 0x1u

const val MA_ACTIVATEANDEAT: UInt = 0x2u

const val MA_NOACTIVATE: UInt = 0x3u

const val MA_NOACTIVATEANDEAT: UInt = 0x4u

const val ICON_SMALL: UInt = 0x0u

const val ICON_BIG: UInt = 0x1u

const val ICON_SMALL2: UInt = 0x2u

const val SIZE_RESTORED: UInt = 0x0u

const val SIZE_MINIMIZED: UInt = 0x1u

const val SIZE_MAXIMIZED: UInt = 0x2u

const val SIZE_MAXSHOW: UInt = 0x3u

const val SIZE_MAXHIDE: UInt = 0x4u

const val SIZENORMAL: UInt = 0x0u

const val SIZEICONIC: UInt = 0x1u

const val SIZEFULLSCREEN: UInt = 0x2u

const val SIZEZOOMSHOW: UInt = 0x3u

const val SIZEZOOMHIDE: UInt = 0x4u

const val WVR_ALIGNTOP: UInt = 0x10u

const val WVR_ALIGNLEFT: UInt = 0x20u

const val WVR_ALIGNBOTTOM: UInt = 0x40u

const val WVR_ALIGNRIGHT: UInt = 0x80u

const val WVR_HREDRAW: UInt = 0x100u

const val WVR_VREDRAW: UInt = 0x200u

const val WVR_VALIDRECTS: UInt = 0x400u

const val PRF_CHECKVISIBLE: Int = 1

const val PRF_NONCLIENT: Int = 2

const val PRF_CLIENT: Int = 4

const val PRF_ERASEBKGND: Int = 8

const val PRF_CHILDREN: Int = 16

const val PRF_OWNED: Int = 32

const val IDANI_OPEN: UInt = 0x1u

const val IDANI_CAPTION: UInt = 0x3u

const val IDHOT_SNAPWINDOW: Int = -1

const val IDHOT_SNAPDESKTOP: Int = -2

const val ENDSESSION_CLOSEAPP: UInt = 0x1u

const val ENDSESSION_CRITICAL: UInt = 0x40000000u

const val ENDSESSION_LOGOFF: UInt = 0x80000000u

const val BROADCAST_QUERY_DENY: UInt = 0x424d5144u

val HWND_BROADCAST: COpaquePointer? get() = (65535L).toCPointer()

val HWND_MESSAGE: COpaquePointer? get() = (-3L).toCPointer()

const val ISMEX_NOSEND: UInt = 0x0u

const val ISMEX_SEND: UInt = 0x1u

const val ISMEX_NOTIFY: UInt = 0x2u

const val ISMEX_CALLBACK: UInt = 0x4u

const val ISMEX_REPLIED: UInt = 0x8u

val HWND_DESKTOP: COpaquePointer? get() = (0L).toCPointer()

const val PW_RENDERFULLCONTENT: UInt = 0x2u

const val SWP_NONE: UInt = 0x0u

val HWND_TOP: COpaquePointer? get() = (0L).toCPointer()

val HWND_BOTTOM: COpaquePointer? get() = (1L).toCPointer()

val HWND_TOPMOST: COpaquePointer? get() = (-1L).toCPointer()

val HWND_NOTOPMOST: COpaquePointer? get() = (-2L).toCPointer()

const val DLGWINDOWEXTRA: UInt = 0x1eu

const val POINTER_MOD_SHIFT: UInt = 0x4u

const val POINTER_MOD_CTRL: UInt = 0x8u

const val TOUCH_FLAG_NONE: UInt = 0x0u

const val TOUCH_MASK_NONE: UInt = 0x0u

const val TOUCH_MASK_CONTACTAREA: UInt = 0x1u

const val TOUCH_MASK_ORIENTATION: UInt = 0x2u

const val TOUCH_MASK_PRESSURE: UInt = 0x4u

const val PEN_FLAG_NONE: UInt = 0x0u

const val PEN_FLAG_BARREL: UInt = 0x1u

const val PEN_FLAG_INVERTED: UInt = 0x2u

const val PEN_FLAG_ERASER: UInt = 0x4u

const val PEN_MASK_NONE: UInt = 0x0u

const val PEN_MASK_PRESSURE: UInt = 0x1u

const val PEN_MASK_ROTATION: UInt = 0x2u

const val PEN_MASK_TILT_X: UInt = 0x4u

const val PEN_MASK_TILT_Y: UInt = 0x8u

const val POINTER_MESSAGE_FLAG_NEW: UInt = 0x1u

const val POINTER_MESSAGE_FLAG_INRANGE: UInt = 0x2u

const val POINTER_MESSAGE_FLAG_INCONTACT: UInt = 0x4u

const val POINTER_MESSAGE_FLAG_FIRSTBUTTON: UInt = 0x10u

const val POINTER_MESSAGE_FLAG_SECONDBUTTON: UInt = 0x20u

const val POINTER_MESSAGE_FLAG_THIRDBUTTON: UInt = 0x40u

const val POINTER_MESSAGE_FLAG_FOURTHBUTTON: UInt = 0x80u

const val POINTER_MESSAGE_FLAG_FIFTHBUTTON: UInt = 0x100u

const val POINTER_MESSAGE_FLAG_PRIMARY: UInt = 0x2000u

const val POINTER_MESSAGE_FLAG_CONFIDENCE: UInt = 0x4000u

const val POINTER_MESSAGE_FLAG_CANCELED: UInt = 0x8000u

const val PA_ACTIVATE: UInt = 0x1u

const val PA_NOACTIVATE: UInt = 0x3u

const val MAX_TOUCH_COUNT: UInt = 0x100u

const val TOUCH_HIT_TESTING_DEFAULT: UInt = 0x0u

const val TOUCH_HIT_TESTING_CLIENT: UInt = 0x1u

const val TOUCH_HIT_TESTING_NONE: UInt = 0x2u

const val TOUCH_HIT_TESTING_PROXIMITY_CLOSEST: UInt = 0x0u

const val TOUCH_HIT_TESTING_PROXIMITY_FARTHEST: UInt = 0xfffu

const val GWFS_INCLUDE_ANCESTORS: UInt = 0x1u

const val QS_TOUCH: UInt = 0x800u

const val QS_POINTER: UInt = 0x1000u

const val USER_TIMER_MAXIMUM: UInt = 0x7fffffffu

const val USER_TIMER_MINIMUM: UInt = 0xau

const val TIMERV_DEFAULT_COALESCING: UInt = 0x0u

const val TIMERV_NO_COALESCING: UInt = 0xffffffffu

const val TIMERV_COALESCING_MIN: UInt = 0x1u

const val TIMERV_COALESCING_MAX: UInt = 0x7ffffff5u

const val SM_RESERVED1: UInt = 0x18u

const val SM_RESERVED2: UInt = 0x19u

const val SM_RESERVED3: UInt = 0x1au

const val SM_RESERVED4: UInt = 0x1bu

const val SM_CMETRICS: UInt = 0x4cu

const val SM_CARETBLINKINGENABLED: UInt = 0x2002u

const val MENU_GET_ITEM_INFO: UInt = 0x1u

const val MENU_GET_ITEM_DATA: UInt = 0x2u

const val MENU_GET_SUBMENU: UInt = 0x4u

const val MENU_INSERT_MENU: UInt = 0x8u

const val MENU_INSERT_ITEM: UInt = 0x10u

const val MENU_DELETE_MENU: UInt = 0x20u

const val MENU_SET_ITEM_INFO: UInt = 0x40u

const val MENU_ENABLE_ITEM: UInt = 0x80u

const val MENU_CHECK_ITEM: UInt = 0x100u

const val MENU_SET_DEFAULT_ITEM: UInt = 0x200u

const val MENU_SET_ITEM_DATA: UInt = 0x400u

const val MENU_SET_SUBMENU: UInt = 0x800u

const val PMB_ACTIVE: UInt = 0x1u

const val MNC_IGNORE: UInt = 0x0u

const val MNC_CLOSE: UInt = 0x1u

const val MNC_EXECUTE: UInt = 0x2u

const val MNC_SELECT: UInt = 0x3u

const val MND_CONTINUE: UInt = 0x0u

const val MND_ENDMENU: UInt = 0x1u

const val MNGO_NOINTERFACE: UInt = 0x0u

const val MNGO_NOERROR: UInt = 0x1u

const val DOF_EXECUTABLE: UInt = 0x8001u

const val DOF_DOCUMENT: UInt = 0x8002u

const val DOF_DIRECTORY: UInt = 0x8003u

const val DOF_MULTIPLE: UInt = 0x8004u

const val DOF_PROGMAN: UInt = 0x1u

const val DOF_SHELLDATA: UInt = 0x2u

const val DO_DROPFILE: Int = 1162627398

const val DO_PRINTFILE: Int = 1414419024

const val ASFW_ANY: UInt = 0xffffffffu

const val DCX_EXCLUDEUPDATE: Int = 256

const val CTLCOLOR_MSGBOX: UInt = 0x0u

const val CTLCOLOR_EDIT: UInt = 0x1u

const val CTLCOLOR_LISTBOX: UInt = 0x2u

const val CTLCOLOR_BTN: UInt = 0x3u

const val CTLCOLOR_DLG: UInt = 0x4u

const val CTLCOLOR_SCROLLBAR: UInt = 0x5u

const val CTLCOLOR_STATIC: UInt = 0x6u

const val CTLCOLOR_MAX: UInt = 0x7u

const val GW_MAX: UInt = 0x5u

const val SC_SIZE: UInt = 0xf000u

const val SC_MOVE: UInt = 0xf010u

const val SC_MINIMIZE: UInt = 0xf020u

const val SC_MAXIMIZE: UInt = 0xf030u

const val SC_NEXTWINDOW: UInt = 0xf040u

const val SC_PREVWINDOW: UInt = 0xf050u

const val SC_CLOSE: UInt = 0xf060u

const val SC_VSCROLL: UInt = 0xf070u

const val SC_HSCROLL: UInt = 0xf080u

const val SC_MOUSEMENU: UInt = 0xf090u

const val SC_KEYMENU: UInt = 0xf100u

const val SC_ARRANGE: UInt = 0xf110u

const val SC_RESTORE: UInt = 0xf120u

const val SC_TASKLIST: UInt = 0xf130u

const val SC_HOTKEY: UInt = 0xf150u

const val SC_DEFAULT: UInt = 0xf160u

const val SC_MONITORPOWER: UInt = 0xf170u

const val SC_CONTEXTHELP: UInt = 0xf180u

const val SC_SEPARATOR: UInt = 0xf00fu

const val SCF_ISSECURE: UInt = 0x1u

const val SC_ICON: UInt = 0xf020u

const val SC_ZOOM: UInt = 0xf030u

val IDC_ARROW: COpaquePointer? get() = (32512L).toCPointer()

val IDC_IBEAM: COpaquePointer? get() = (32513L).toCPointer()

val IDC_WAIT: COpaquePointer? get() = (32514L).toCPointer()

val IDC_CROSS: COpaquePointer? get() = (32515L).toCPointer()

val IDC_UPARROW: COpaquePointer? get() = (32516L).toCPointer()

val IDC_SIZE: COpaquePointer? get() = (32640L).toCPointer()

val IDC_ICON: COpaquePointer? get() = (32641L).toCPointer()

val IDC_SIZENWSE: COpaquePointer? get() = (32642L).toCPointer()

val IDC_SIZENESW: COpaquePointer? get() = (32643L).toCPointer()

val IDC_SIZEWE: COpaquePointer? get() = (32644L).toCPointer()

val IDC_SIZENS: COpaquePointer? get() = (32645L).toCPointer()

val IDC_SIZEALL: COpaquePointer? get() = (32646L).toCPointer()

val IDC_NO: COpaquePointer? get() = (32648L).toCPointer()

val IDC_HAND: COpaquePointer? get() = (32649L).toCPointer()

val IDC_APPSTARTING: COpaquePointer? get() = (32650L).toCPointer()

val IDC_HELP: COpaquePointer? get() = (32651L).toCPointer()

val IDC_PIN: COpaquePointer? get() = (32671L).toCPointer()

val IDC_PERSON: COpaquePointer? get() = (32672L).toCPointer()

const val CURSOR_CREATION_SCALING_NONE: UInt = 0x1u

const val CURSOR_CREATION_SCALING_DEFAULT: UInt = 0x2u

const val IMAGE_ENHMETAFILE: UInt = 0x3u

const val LR_COLOR: UInt = 0x2u

const val RES_ICON: UInt = 0x1u

const val RES_CURSOR: UInt = 0x2u

const val OBM_CLOSE: UInt = 0x7ff2u

const val OBM_UPARROW: UInt = 0x7ff1u

const val OBM_DNARROW: UInt = 0x7ff0u

const val OBM_RGARROW: UInt = 0x7fefu

const val OBM_LFARROW: UInt = 0x7feeu

const val OBM_REDUCE: UInt = 0x7fedu

const val OBM_ZOOM: UInt = 0x7fecu

const val OBM_RESTORE: UInt = 0x7febu

const val OBM_REDUCED: UInt = 0x7feau

const val OBM_ZOOMD: UInt = 0x7fe9u

const val OBM_RESTORED: UInt = 0x7fe8u

const val OBM_UPARROWD: UInt = 0x7fe7u

const val OBM_DNARROWD: UInt = 0x7fe6u

const val OBM_RGARROWD: UInt = 0x7fe5u

const val OBM_LFARROWD: UInt = 0x7fe4u

const val OBM_MNARROW: UInt = 0x7fe3u

const val OBM_COMBO: UInt = 0x7fe2u

const val OBM_UPARROWI: UInt = 0x7fe1u

const val OBM_DNARROWI: UInt = 0x7fe0u

const val OBM_RGARROWI: UInt = 0x7fdfu

const val OBM_LFARROWI: UInt = 0x7fdeu

const val OBM_OLD_CLOSE: UInt = 0x7fffu

const val OBM_SIZE: UInt = 0x7ffeu

const val OBM_OLD_UPARROW: UInt = 0x7ffdu

const val OBM_OLD_DNARROW: UInt = 0x7ffcu

const val OBM_OLD_RGARROW: UInt = 0x7ffbu

const val OBM_OLD_LFARROW: UInt = 0x7ffau

const val OBM_BTSIZE: UInt = 0x7ff9u

const val OBM_CHECK: UInt = 0x7ff8u

const val OBM_CHECKBOXES: UInt = 0x7ff7u

const val OBM_BTNCORNERS: UInt = 0x7ff6u

const val OBM_OLD_REDUCE: UInt = 0x7ff5u

const val OBM_OLD_ZOOM: UInt = 0x7ff4u

const val OBM_OLD_RESTORE: UInt = 0x7ff3u

const val OCR_SIZE: UInt = 0x7f80u

const val OCR_ICON: UInt = 0x7f81u

const val OCR_ICOCUR: UInt = 0x7f87u

const val OIC_SAMPLE: UInt = 0x7f00u

const val OIC_HAND: UInt = 0x7f01u

const val OIC_QUES: UInt = 0x7f02u

const val OIC_BANG: UInt = 0x7f03u

const val OIC_NOTE: UInt = 0x7f04u

const val OIC_WINLOGO: UInt = 0x7f05u

const val OIC_WARNING: UInt = 0x7f03u

const val OIC_ERROR: UInt = 0x7f01u

const val OIC_INFORMATION: UInt = 0x7f04u

const val OIC_SHIELD: UInt = 0x7f06u

const val ORD_LANGDRIVER: UInt = 0x1u

val IDI_APPLICATION: COpaquePointer? get() = (32512L).toCPointer()

val IDI_HAND: COpaquePointer? get() = (32513L).toCPointer()

val IDI_QUESTION: COpaquePointer? get() = (32514L).toCPointer()

val IDI_EXCLAMATION: COpaquePointer? get() = (32515L).toCPointer()

val IDI_ASTERISK: COpaquePointer? get() = (32516L).toCPointer()

val IDI_WINLOGO: COpaquePointer? get() = (32517L).toCPointer()

val IDI_SHIELD: COpaquePointer? get() = (32518L).toCPointer()

val IDI_WARNING: COpaquePointer? get() = (32515L).toCPointer()

val IDI_ERROR: COpaquePointer? get() = (32513L).toCPointer()

val IDI_INFORMATION: COpaquePointer? get() = (32516L).toCPointer()

const val ES_LEFT: Int = 0

const val ES_CENTER: Int = 1

const val ES_RIGHT: Int = 2

const val ES_MULTILINE: Int = 4

const val ES_UPPERCASE: Int = 8

const val ES_LOWERCASE: Int = 16

const val ES_PASSWORD: Int = 32

const val ES_AUTOVSCROLL: Int = 64

const val ES_AUTOHSCROLL: Int = 128

const val ES_NOHIDESEL: Int = 256

const val ES_OEMCONVERT: Int = 1024

const val ES_READONLY: Int = 2048

const val ES_WANTRETURN: Int = 4096

const val ES_NUMBER: Int = 8192

const val EN_SETFOCUS: UInt = 0x100u

const val EN_KILLFOCUS: UInt = 0x200u

const val EN_CHANGE: UInt = 0x300u

const val EN_UPDATE: UInt = 0x400u

const val EN_ERRSPACE: UInt = 0x500u

const val EN_MAXTEXT: UInt = 0x501u

const val EN_HSCROLL: UInt = 0x601u

const val EN_VSCROLL: UInt = 0x602u

const val EN_ALIGN_LTR_EC: UInt = 0x700u

const val EN_ALIGN_RTL_EC: UInt = 0x701u

const val EN_BEFORE_PASTE: UInt = 0x800u

const val EN_AFTER_PASTE: UInt = 0x801u

const val EC_LEFTMARGIN: UInt = 0x1u

const val EC_RIGHTMARGIN: UInt = 0x2u

const val EC_USEFONTINFO: UInt = 0xffffu

const val EMSIS_COMPOSITIONSTRING: UInt = 0x1u

const val EIMES_GETCOMPSTRATONCE: UInt = 0x1u

const val EIMES_CANCELCOMPSTRINFOCUS: UInt = 0x2u

const val EIMES_COMPLETECOMPSTRKILLFOCUS: UInt = 0x4u

const val BS_PUSHBUTTON: Int = 0

const val BS_DEFPUSHBUTTON: Int = 1

const val BS_CHECKBOX: Int = 2

const val BS_AUTOCHECKBOX: Int = 3

const val BS_RADIOBUTTON: Int = 4

const val BS_3STATE: Int = 5

const val BS_AUTO3STATE: Int = 6

const val BS_GROUPBOX: Int = 7

const val BS_USERBUTTON: Int = 8

const val BS_AUTORADIOBUTTON: Int = 9

const val BS_PUSHBOX: Int = 10

const val BS_OWNERDRAW: Int = 11

const val BS_TYPEMASK: Int = 15

const val BS_LEFTTEXT: Int = 32

const val BS_TEXT: Int = 0

const val BS_ICON: Int = 64

const val BS_BITMAP: Int = 128

const val BS_LEFT: Int = 256

const val BS_RIGHT: Int = 512

const val BS_CENTER: Int = 768

const val BS_TOP: Int = 1024

const val BS_BOTTOM: Int = 2048

const val BS_VCENTER: Int = 3072

const val BS_PUSHLIKE: Int = 4096

const val BS_MULTILINE: Int = 8192

const val BS_NOTIFY: Int = 16384

const val BS_FLAT: Int = 32768

const val BS_RIGHTBUTTON: Int = 32

const val BN_CLICKED: UInt = 0x0u

const val BN_PAINT: UInt = 0x1u

const val BN_HILITE: UInt = 0x2u

const val BN_UNHILITE: UInt = 0x3u

const val BN_DISABLE: UInt = 0x4u

const val BN_DOUBLECLICKED: UInt = 0x5u

const val BN_PUSHED: UInt = 0x2u

const val BN_UNPUSHED: UInt = 0x3u

const val BN_DBLCLK: UInt = 0x5u

const val BN_SETFOCUS: UInt = 0x6u

const val BN_KILLFOCUS: UInt = 0x7u

const val BM_GETCHECK: UInt = 0xf0u

const val BM_SETCHECK: UInt = 0xf1u

const val BM_GETSTATE: UInt = 0xf2u

const val BM_SETSTATE: UInt = 0xf3u

const val BM_SETSTYLE: UInt = 0xf4u

const val BM_CLICK: UInt = 0xf5u

const val BM_GETIMAGE: UInt = 0xf6u

const val BM_SETIMAGE: UInt = 0xf7u

const val BM_SETDONTCLICK: UInt = 0xf8u

const val BST_PUSHED: UInt = 0x4u

const val BST_FOCUS: UInt = 0x8u

const val STM_SETICON: UInt = 0x170u

const val STM_GETICON: UInt = 0x171u

const val STM_SETIMAGE: UInt = 0x172u

const val STM_GETIMAGE: UInt = 0x173u

const val STN_CLICKED: UInt = 0x0u

const val STN_DBLCLK: UInt = 0x1u

const val STN_ENABLE: UInt = 0x2u

const val STN_DISABLE: UInt = 0x3u

const val STM_MSGMAX: UInt = 0x174u

const val DWL_MSGRESULT: UInt = 0x0u

const val DWL_DLGPROC: UInt = 0x4u

const val DWL_USER: UInt = 0x8u

const val DWLP_MSGRESULT: UInt = 0x0u

const val DS_ABSALIGN: Int = 1

const val DS_SYSMODAL: Int = 2

const val DS_LOCALEDIT: Int = 32

const val DS_SETFONT: Int = 64

const val DS_MODALFRAME: Int = 128

const val DS_NOIDLEMSG: Int = 256

const val DS_SETFOREGROUND: Int = 512

const val DS_3DLOOK: Int = 4

const val DS_FIXEDSYS: Int = 8

const val DS_NOFAILCREATE: Int = 16

const val DS_CONTROL: Int = 1024

const val DS_CENTER: Int = 2048

const val DS_CENTERMOUSE: Int = 4096

const val DS_CONTEXTHELP: Int = 8192

const val DS_USEPIXELS: Int = 32768

const val DM_GETDEFID: UInt = 0x400u

const val DM_SETDEFID: UInt = 0x401u

const val DM_REPOSITION: UInt = 0x402u

const val DC_HASDEFID: UInt = 0x534bu

const val DLGC_WANTARROWS: UInt = 0x1u

const val DLGC_WANTTAB: UInt = 0x2u

const val DLGC_WANTALLKEYS: UInt = 0x4u

const val DLGC_WANTMESSAGE: UInt = 0x4u

const val DLGC_HASSETSEL: UInt = 0x8u

const val DLGC_DEFPUSHBUTTON: UInt = 0x10u

const val DLGC_UNDEFPUSHBUTTON: UInt = 0x20u

const val DLGC_RADIOBUTTON: UInt = 0x40u

const val DLGC_WANTCHARS: UInt = 0x80u

const val DLGC_STATIC: UInt = 0x100u

const val DLGC_BUTTON: UInt = 0x2000u

const val LB_CTLCODE: Int = 0

const val LB_OKAY: UInt = 0x0u

const val LB_ERR: Int = -1

const val LB_ERRSPACE: Int = -2

const val LBN_ERRSPACE: Int = -2

const val LBN_SELCHANGE: UInt = 0x1u

const val LBN_DBLCLK: UInt = 0x2u

const val LBN_SELCANCEL: UInt = 0x3u

const val LBN_SETFOCUS: UInt = 0x4u

const val LBN_KILLFOCUS: UInt = 0x5u

const val LB_ADDSTRING: UInt = 0x180u

const val LB_INSERTSTRING: UInt = 0x181u

const val LB_DELETESTRING: UInt = 0x182u

const val LB_SELITEMRANGEEX: UInt = 0x183u

const val LB_RESETCONTENT: UInt = 0x184u

const val LB_SETSEL: UInt = 0x185u

const val LB_SETCURSEL: UInt = 0x186u

const val LB_GETSEL: UInt = 0x187u

const val LB_GETCURSEL: UInt = 0x188u

const val LB_GETTEXT: UInt = 0x189u

const val LB_GETTEXTLEN: UInt = 0x18au

const val LB_GETCOUNT: UInt = 0x18bu

const val LB_SELECTSTRING: UInt = 0x18cu

const val LB_DIR: UInt = 0x18du

const val LB_GETTOPINDEX: UInt = 0x18eu

const val LB_FINDSTRING: UInt = 0x18fu

const val LB_GETSELCOUNT: UInt = 0x190u

const val LB_GETSELITEMS: UInt = 0x191u

const val LB_SETTABSTOPS: UInt = 0x192u

const val LB_GETHORIZONTALEXTENT: UInt = 0x193u

const val LB_SETHORIZONTALEXTENT: UInt = 0x194u

const val LB_SETCOLUMNWIDTH: UInt = 0x195u

const val LB_ADDFILE: UInt = 0x196u

const val LB_SETTOPINDEX: UInt = 0x197u

const val LB_GETITEMRECT: UInt = 0x198u

const val LB_GETITEMDATA: UInt = 0x199u

const val LB_SETITEMDATA: UInt = 0x19au

const val LB_SELITEMRANGE: UInt = 0x19bu

const val LB_SETANCHORINDEX: UInt = 0x19cu

const val LB_GETANCHORINDEX: UInt = 0x19du

const val LB_SETCARETINDEX: UInt = 0x19eu

const val LB_GETCARETINDEX: UInt = 0x19fu

const val LB_SETITEMHEIGHT: UInt = 0x1a0u

const val LB_GETITEMHEIGHT: UInt = 0x1a1u

const val LB_FINDSTRINGEXACT: UInt = 0x1a2u

const val LB_SETLOCALE: UInt = 0x1a5u

const val LB_GETLOCALE: UInt = 0x1a6u

const val LB_SETCOUNT: UInt = 0x1a7u

const val LB_INITSTORAGE: UInt = 0x1a8u

const val LB_ITEMFROMPOINT: UInt = 0x1a9u

const val LB_MULTIPLEADDSTRING: UInt = 0x1b1u

const val LB_GETLISTBOXINFO: UInt = 0x1b2u

const val LB_MSGMAX: UInt = 0x1b3u

const val LBS_NOTIFY: Int = 1

const val LBS_SORT: Int = 2

const val LBS_NOREDRAW: Int = 4

const val LBS_MULTIPLESEL: Int = 8

const val LBS_OWNERDRAWFIXED: Int = 16

const val LBS_OWNERDRAWVARIABLE: Int = 32

const val LBS_HASSTRINGS: Int = 64

const val LBS_USETABSTOPS: Int = 128

const val LBS_NOINTEGRALHEIGHT: Int = 256

const val LBS_MULTICOLUMN: Int = 512

const val LBS_WANTKEYBOARDINPUT: Int = 1024

const val LBS_EXTENDEDSEL: Int = 2048

const val LBS_DISABLENOSCROLL: Int = 4096

const val LBS_NODATA: Int = 8192

const val LBS_NOSEL: Int = 16384

const val LBS_COMBOBOX: Int = 32768

const val CB_OKAY: UInt = 0x0u

const val CB_ERR: Int = -1

const val CB_ERRSPACE: Int = -2

const val CBN_ERRSPACE: Int = -1

const val CBN_SELCHANGE: UInt = 0x1u

const val CBN_DBLCLK: UInt = 0x2u

const val CBN_SETFOCUS: UInt = 0x3u

const val CBN_KILLFOCUS: UInt = 0x4u

const val CBN_EDITCHANGE: UInt = 0x5u

const val CBN_EDITUPDATE: UInt = 0x6u

const val CBN_DROPDOWN: UInt = 0x7u

const val CBN_CLOSEUP: UInt = 0x8u

const val CBN_SELENDOK: UInt = 0x9u

const val CBN_SELENDCANCEL: UInt = 0xau

const val CBS_SIMPLE: Int = 1

const val CBS_DROPDOWN: Int = 2

const val CBS_DROPDOWNLIST: Int = 3

const val CBS_OWNERDRAWFIXED: Int = 16

const val CBS_OWNERDRAWVARIABLE: Int = 32

const val CBS_AUTOHSCROLL: Int = 64

const val CBS_OEMCONVERT: Int = 128

const val CBS_SORT: Int = 256

const val CBS_HASSTRINGS: Int = 512

const val CBS_NOINTEGRALHEIGHT: Int = 1024

const val CBS_DISABLENOSCROLL: Int = 2048

const val CBS_UPPERCASE: Int = 8192

const val CBS_LOWERCASE: Int = 16384

const val CB_GETEDITSEL: UInt = 0x140u

const val CB_LIMITTEXT: UInt = 0x141u

const val CB_SETEDITSEL: UInt = 0x142u

const val CB_ADDSTRING: UInt = 0x143u

const val CB_DELETESTRING: UInt = 0x144u

const val CB_DIR: UInt = 0x145u

const val CB_GETCOUNT: UInt = 0x146u

const val CB_GETCURSEL: UInt = 0x147u

const val CB_GETLBTEXT: UInt = 0x148u

const val CB_GETLBTEXTLEN: UInt = 0x149u

const val CB_INSERTSTRING: UInt = 0x14au

const val CB_RESETCONTENT: UInt = 0x14bu

const val CB_FINDSTRING: UInt = 0x14cu

const val CB_SELECTSTRING: UInt = 0x14du

const val CB_SETCURSEL: UInt = 0x14eu

const val CB_SHOWDROPDOWN: UInt = 0x14fu

const val CB_GETITEMDATA: UInt = 0x150u

const val CB_SETITEMDATA: UInt = 0x151u

const val CB_GETDROPPEDCONTROLRECT: UInt = 0x152u

const val CB_SETITEMHEIGHT: UInt = 0x153u

const val CB_GETITEMHEIGHT: UInt = 0x154u

const val CB_SETEXTENDEDUI: UInt = 0x155u

const val CB_GETEXTENDEDUI: UInt = 0x156u

const val CB_GETDROPPEDSTATE: UInt = 0x157u

const val CB_FINDSTRINGEXACT: UInt = 0x158u

const val CB_SETLOCALE: UInt = 0x159u

const val CB_GETLOCALE: UInt = 0x15au

const val CB_GETTOPINDEX: UInt = 0x15bu

const val CB_SETTOPINDEX: UInt = 0x15cu

const val CB_GETHORIZONTALEXTENT: UInt = 0x15du

const val CB_SETHORIZONTALEXTENT: UInt = 0x15eu

const val CB_GETDROPPEDWIDTH: UInt = 0x15fu

const val CB_SETDROPPEDWIDTH: UInt = 0x160u

const val CB_INITSTORAGE: UInt = 0x161u

const val CB_MULTIPLEADDSTRING: UInt = 0x163u

const val CB_GETCOMBOBOXINFO: UInt = 0x164u

const val CB_MSGMAX: UInt = 0x165u

const val SBS_HORZ: Int = 0

const val SBS_VERT: Int = 1

const val SBS_TOPALIGN: Int = 2

const val SBS_LEFTALIGN: Int = 2

const val SBS_BOTTOMALIGN: Int = 4

const val SBS_RIGHTALIGN: Int = 4

const val SBS_SIZEBOXTOPLEFTALIGN: Int = 2

const val SBS_SIZEBOXBOTTOMRIGHTALIGN: Int = 4

const val SBS_SIZEBOX: Int = 8

const val SBS_SIZEGRIP: Int = 16

const val SBM_SETPOS: UInt = 0xe0u

const val SBM_GETPOS: UInt = 0xe1u

const val SBM_SETRANGE: UInt = 0xe2u

const val SBM_SETRANGEREDRAW: UInt = 0xe6u

const val SBM_GETRANGE: UInt = 0xe3u

const val SBM_ENABLE_ARROWS: UInt = 0xe4u

const val SBM_SETSCROLLINFO: UInt = 0xe9u

const val SBM_GETSCROLLINFO: UInt = 0xeau

const val SBM_GETSCROLLBARINFO: UInt = 0xebu

const val MDIS_ALLCHILDSTYLES: UInt = 0x1u

const val HELP_CONTEXT: Int = 1

const val HELP_QUIT: Int = 2

const val HELP_INDEX: Int = 3

const val HELP_CONTENTS: Int = 3

const val HELP_HELPONHELP: Int = 4

const val HELP_SETINDEX: Int = 5

const val HELP_SETCONTENTS: Int = 5

const val HELP_CONTEXTPOPUP: Int = 8

const val HELP_FORCEFILE: Int = 9

const val HELP_KEY: Int = 257

const val HELP_COMMAND: Int = 258

const val HELP_PARTIALKEY: Int = 261

const val HELP_MULTIKEY: Int = 513

const val HELP_SETWINPOS: Int = 515

const val HELP_CONTEXTMENU: UInt = 0xau

const val HELP_FINDER: UInt = 0xbu

const val HELP_WM_HELP: UInt = 0xcu

const val HELP_SETPOPUP_POS: UInt = 0xdu

const val HELP_TCARD: UInt = 0x8000u

const val HELP_TCARD_DATA: UInt = 0x10u

const val HELP_TCARD_OTHER_CALLER: UInt = 0x11u

const val IDH_NO_HELP: UInt = 0x6f18u

const val IDH_MISSING_CONTEXT: UInt = 0x6f19u

const val IDH_GENERIC_HELP_BUTTON: UInt = 0x6f1au

const val IDH_OK: UInt = 0x6f1bu

const val IDH_CANCEL: UInt = 0x6f1cu

const val IDH_HELP: UInt = 0x6f1du

const val MAX_TOUCH_PREDICTION_FILTER_TAPS: UInt = 0x3u

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_LATENCY: UInt = 0x8u

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_SAMPLETIME: UInt = 0x8u

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_USE_HW_TIMESTAMP: UInt = 0x1u

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_RLS_DELTA: Float = 0.001f

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_RLS_LAMBDA_MIN: Float = 0.9f

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_RLS_LAMBDA_MAX: Float = 0.999f

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_RLS_LAMBDA_LEARNING_RATE: Float = 0.001f

const val TOUCHPREDICTIONPARAMETERS_DEFAULT_RLS_EXPO_SMOOTH_ALPHA: Float = 0.99f

const val MAX_LOGICALDPIOVERRIDE: UInt = 0x2u

const val MIN_LOGICALDPIOVERRIDE: Int = -2

const val FE_FONTSMOOTHINGSTANDARD: UInt = 0x1u

const val FE_FONTSMOOTHINGCLEARTYPE: UInt = 0x2u

const val FE_FONTSMOOTHINGORIENTATIONBGR: UInt = 0x0u

const val FE_FONTSMOOTHINGORIENTATIONRGB: UInt = 0x1u

const val CONTACTVISUALIZATION_OFF: UInt = 0x0u

const val CONTACTVISUALIZATION_ON: UInt = 0x1u

const val CONTACTVISUALIZATION_PRESENTATIONMODE: UInt = 0x2u

const val GESTUREVISUALIZATION_OFF: UInt = 0x0u

const val GESTUREVISUALIZATION_ON: UInt = 0x1fu

const val GESTUREVISUALIZATION_TAP: UInt = 0x1u

const val GESTUREVISUALIZATION_DOUBLETAP: UInt = 0x2u

const val GESTUREVISUALIZATION_PRESSANDTAP: UInt = 0x4u

const val GESTUREVISUALIZATION_PRESSANDHOLD: UInt = 0x8u

const val GESTUREVISUALIZATION_RIGHTTAP: UInt = 0x10u

const val MOUSEWHEEL_ROUTING_FOCUS: UInt = 0x0u

const val MOUSEWHEEL_ROUTING_HYBRID: UInt = 0x1u

const val MOUSEWHEEL_ROUTING_MOUSE_POS: UInt = 0x2u

const val PENVISUALIZATION_ON: UInt = 0x23u

const val PENVISUALIZATION_OFF: UInt = 0x0u

const val PENVISUALIZATION_TAP: UInt = 0x1u

const val PENVISUALIZATION_DOUBLETAP: UInt = 0x2u

const val PENVISUALIZATION_CURSOR: UInt = 0x20u

const val PENARBITRATIONTYPE_NONE: UInt = 0x0u

const val PENARBITRATIONTYPE_WIN8: UInt = 0x1u

const val PENARBITRATIONTYPE_FIS: UInt = 0x2u

const val PENARBITRATIONTYPE_SPT: UInt = 0x3u

const val PENARBITRATIONTYPE_MAX: UInt = 0x4u

const val METRICS_USEDEFAULT: Int = -1

const val ARW_STARTMASK: Int = 3

const val ARW_STARTRIGHT: Int = 1

const val ARW_STARTTOP: Int = 2

const val ARW_LEFT: Int = 0

const val ARW_RIGHT: Int = 0

const val ARW_UP: Int = 4

const val ARW_DOWN: Int = 4

const val ARW_HIDE: Int = 8

const val HCF_LOGONDESKTOP: UInt = 0x100u

const val HCF_DEFAULTDESKTOP: UInt = 0x200u

const val EDD_GET_DEVICE_INTERFACE_NAME: UInt = 0x1u

const val FKF_FILTERKEYSON: UInt = 0x1u

const val FKF_AVAILABLE: UInt = 0x2u

const val FKF_HOTKEYACTIVE: UInt = 0x4u

const val FKF_CONFIRMHOTKEY: UInt = 0x8u

const val FKF_HOTKEYSOUND: UInt = 0x10u

const val FKF_INDICATOR: UInt = 0x20u

const val FKF_CLICKON: UInt = 0x40u

const val MKF_MOUSEKEYSON: UInt = 0x1u

const val MKF_AVAILABLE: UInt = 0x2u

const val MKF_HOTKEYACTIVE: UInt = 0x4u

const val MKF_CONFIRMHOTKEY: UInt = 0x8u

const val MKF_HOTKEYSOUND: UInt = 0x10u

const val MKF_INDICATOR: UInt = 0x20u

const val MKF_MODIFIERS: UInt = 0x40u

const val MKF_REPLACENUMBERS: UInt = 0x80u

const val MKF_LEFTBUTTONSEL: UInt = 0x10000000u

const val MKF_RIGHTBUTTONSEL: UInt = 0x20000000u

const val MKF_LEFTBUTTONDOWN: UInt = 0x1000000u

const val MKF_RIGHTBUTTONDOWN: UInt = 0x2000000u

const val MKF_MOUSEMODE: UInt = 0x80000000u

const val TKF_TOGGLEKEYSON: UInt = 0x1u

const val TKF_AVAILABLE: UInt = 0x2u

const val TKF_HOTKEYACTIVE: UInt = 0x4u

const val TKF_CONFIRMHOTKEY: UInt = 0x8u

const val TKF_HOTKEYSOUND: UInt = 0x10u

const val TKF_INDICATOR: UInt = 0x20u

const val MONITORINFOF_PRIMARY: UInt = 0x1u

const val WINEVENT_OUTOFCONTEXT: UInt = 0x0u

const val WINEVENT_SKIPOWNTHREAD: UInt = 0x1u

const val WINEVENT_SKIPOWNPROCESS: UInt = 0x2u

const val WINEVENT_INCONTEXT: UInt = 0x4u

const val CHILDID_SELF: UInt = 0x0u

const val INDEXID_OBJECT: UInt = 0x0u

const val INDEXID_CONTAINER: UInt = 0x0u

const val EVENT_MIN: UInt = 0x1u

const val EVENT_MAX: UInt = 0x7fffffffu

const val EVENT_SYSTEM_SOUND: UInt = 0x1u

const val EVENT_SYSTEM_ALERT: UInt = 0x2u

const val EVENT_SYSTEM_FOREGROUND: UInt = 0x3u

const val EVENT_SYSTEM_MENUSTART: UInt = 0x4u

const val EVENT_SYSTEM_MENUEND: UInt = 0x5u

const val EVENT_SYSTEM_MENUPOPUPSTART: UInt = 0x6u

const val EVENT_SYSTEM_MENUPOPUPEND: UInt = 0x7u

const val EVENT_SYSTEM_CAPTURESTART: UInt = 0x8u

const val EVENT_SYSTEM_CAPTUREEND: UInt = 0x9u

const val EVENT_SYSTEM_MOVESIZESTART: UInt = 0xau

const val EVENT_SYSTEM_MOVESIZEEND: UInt = 0xbu

const val EVENT_SYSTEM_CONTEXTHELPSTART: UInt = 0xcu

const val EVENT_SYSTEM_CONTEXTHELPEND: UInt = 0xdu

const val EVENT_SYSTEM_DRAGDROPSTART: UInt = 0xeu

const val EVENT_SYSTEM_DRAGDROPEND: UInt = 0xfu

const val EVENT_SYSTEM_DIALOGSTART: UInt = 0x10u

const val EVENT_SYSTEM_DIALOGEND: UInt = 0x11u

const val EVENT_SYSTEM_SCROLLINGSTART: UInt = 0x12u

const val EVENT_SYSTEM_SCROLLINGEND: UInt = 0x13u

const val EVENT_SYSTEM_SWITCHSTART: UInt = 0x14u

const val EVENT_SYSTEM_SWITCHEND: UInt = 0x15u

const val EVENT_SYSTEM_MINIMIZESTART: UInt = 0x16u

const val EVENT_SYSTEM_MINIMIZEEND: UInt = 0x17u

const val EVENT_SYSTEM_DESKTOPSWITCH: UInt = 0x20u

const val EVENT_SYSTEM_SWITCHER_APPGRABBED: UInt = 0x24u

const val EVENT_SYSTEM_SWITCHER_APPOVERTARGET: UInt = 0x25u

const val EVENT_SYSTEM_SWITCHER_APPDROPPED: UInt = 0x26u

const val EVENT_SYSTEM_SWITCHER_CANCELLED: UInt = 0x27u

const val EVENT_SYSTEM_IME_KEY_NOTIFICATION: UInt = 0x29u

const val EVENT_SYSTEM_END: UInt = 0xffu

const val EVENT_OEM_DEFINED_START: UInt = 0x101u

const val EVENT_OEM_DEFINED_END: UInt = 0x1ffu

const val EVENT_UIA_EVENTID_START: UInt = 0x4e00u

const val EVENT_UIA_EVENTID_END: UInt = 0x4effu

const val EVENT_UIA_PROPID_START: UInt = 0x7500u

const val EVENT_UIA_PROPID_END: UInt = 0x75ffu

const val EVENT_CONSOLE_CARET: UInt = 0x4001u

const val EVENT_CONSOLE_UPDATE_REGION: UInt = 0x4002u

const val EVENT_CONSOLE_UPDATE_SIMPLE: UInt = 0x4003u

const val EVENT_CONSOLE_UPDATE_SCROLL: UInt = 0x4004u

const val EVENT_CONSOLE_LAYOUT: UInt = 0x4005u

const val EVENT_CONSOLE_START_APPLICATION: UInt = 0x4006u

const val EVENT_CONSOLE_END_APPLICATION: UInt = 0x4007u

const val CONSOLE_APPLICATION_16BIT: UInt = 0x0u

const val CONSOLE_CARET_SELECTION: UInt = 0x1u

const val CONSOLE_CARET_VISIBLE: UInt = 0x2u

const val EVENT_CONSOLE_END: UInt = 0x40ffu

const val EVENT_OBJECT_CREATE: UInt = 0x8000u

const val EVENT_OBJECT_DESTROY: UInt = 0x8001u

const val EVENT_OBJECT_SHOW: UInt = 0x8002u

const val EVENT_OBJECT_HIDE: UInt = 0x8003u

const val EVENT_OBJECT_REORDER: UInt = 0x8004u

const val EVENT_OBJECT_FOCUS: UInt = 0x8005u

const val EVENT_OBJECT_SELECTION: UInt = 0x8006u

const val EVENT_OBJECT_SELECTIONADD: UInt = 0x8007u

const val EVENT_OBJECT_SELECTIONREMOVE: UInt = 0x8008u

const val EVENT_OBJECT_SELECTIONWITHIN: UInt = 0x8009u

const val EVENT_OBJECT_STATECHANGE: UInt = 0x800au

const val EVENT_OBJECT_LOCATIONCHANGE: UInt = 0x800bu

const val EVENT_OBJECT_NAMECHANGE: UInt = 0x800cu

const val EVENT_OBJECT_DESCRIPTIONCHANGE: UInt = 0x800du

const val EVENT_OBJECT_VALUECHANGE: UInt = 0x800eu

const val EVENT_OBJECT_PARENTCHANGE: UInt = 0x800fu

const val EVENT_OBJECT_HELPCHANGE: UInt = 0x8010u

const val EVENT_OBJECT_DEFACTIONCHANGE: UInt = 0x8011u

const val EVENT_OBJECT_ACCELERATORCHANGE: UInt = 0x8012u

const val EVENT_OBJECT_INVOKED: UInt = 0x8013u

const val EVENT_OBJECT_TEXTSELECTIONCHANGED: UInt = 0x8014u

const val EVENT_OBJECT_CONTENTSCROLLED: UInt = 0x8015u

const val EVENT_SYSTEM_ARRANGMENTPREVIEW: UInt = 0x8016u

const val EVENT_OBJECT_CLOAKED: UInt = 0x8017u

const val EVENT_OBJECT_UNCLOAKED: UInt = 0x8018u

const val EVENT_OBJECT_LIVEREGIONCHANGED: UInt = 0x8019u

const val EVENT_OBJECT_HOSTEDOBJECTSINVALIDATED: UInt = 0x8020u

const val EVENT_OBJECT_DRAGSTART: UInt = 0x8021u

const val EVENT_OBJECT_DRAGCANCEL: UInt = 0x8022u

const val EVENT_OBJECT_DRAGCOMPLETE: UInt = 0x8023u

const val EVENT_OBJECT_DRAGENTER: UInt = 0x8024u

const val EVENT_OBJECT_DRAGLEAVE: UInt = 0x8025u

const val EVENT_OBJECT_DRAGDROPPED: UInt = 0x8026u

const val EVENT_OBJECT_IME_SHOW: UInt = 0x8027u

const val EVENT_OBJECT_IME_HIDE: UInt = 0x8028u

const val EVENT_OBJECT_IME_CHANGE: UInt = 0x8029u

const val EVENT_OBJECT_TEXTEDIT_CONVERSIONTARGETCHANGED: UInt = 0x8030u

const val EVENT_OBJECT_END: UInt = 0x80ffu

const val EVENT_AIA_START: UInt = 0xa000u

const val EVENT_AIA_END: UInt = 0xafffu

const val SOUND_SYSTEM_STARTUP: UInt = 0x1u

const val SOUND_SYSTEM_SHUTDOWN: UInt = 0x2u

const val SOUND_SYSTEM_BEEP: UInt = 0x3u

const val SOUND_SYSTEM_ERROR: UInt = 0x4u

const val SOUND_SYSTEM_QUESTION: UInt = 0x5u

const val SOUND_SYSTEM_WARNING: UInt = 0x6u

const val SOUND_SYSTEM_INFORMATION: UInt = 0x7u

const val SOUND_SYSTEM_MAXIMIZE: UInt = 0x8u

const val SOUND_SYSTEM_MINIMIZE: UInt = 0x9u

const val SOUND_SYSTEM_RESTOREUP: UInt = 0xau

const val SOUND_SYSTEM_RESTOREDOWN: UInt = 0xbu

const val SOUND_SYSTEM_APPSTART: UInt = 0xcu

const val SOUND_SYSTEM_FAULT: UInt = 0xdu

const val SOUND_SYSTEM_APPEND: UInt = 0xeu

const val SOUND_SYSTEM_MENUCOMMAND: UInt = 0xfu

const val SOUND_SYSTEM_MENUPOPUP: UInt = 0x10u

const val CSOUND_SYSTEM: UInt = 0x10u

const val CALERT_SYSTEM: UInt = 0x6u

const val GUI_16BITTASK: UInt = 0x0u

const val USER_DEFAULT_SCREEN_DPI: UInt = 0x60u

const val STATE_SYSTEM_SELECTED: UInt = 0x2u

const val STATE_SYSTEM_FOCUSED: UInt = 0x4u

const val STATE_SYSTEM_CHECKED: UInt = 0x10u

const val STATE_SYSTEM_MIXED: UInt = 0x20u

const val STATE_SYSTEM_INDETERMINATE: UInt = 0x20u

const val STATE_SYSTEM_READONLY: UInt = 0x40u

const val STATE_SYSTEM_HOTTRACKED: UInt = 0x80u

const val STATE_SYSTEM_DEFAULT: UInt = 0x100u

const val STATE_SYSTEM_EXPANDED: UInt = 0x200u

const val STATE_SYSTEM_COLLAPSED: UInt = 0x400u

const val STATE_SYSTEM_BUSY: UInt = 0x800u

const val STATE_SYSTEM_FLOATING: UInt = 0x1000u

const val STATE_SYSTEM_MARQUEED: UInt = 0x2000u

const val STATE_SYSTEM_ANIMATED: UInt = 0x4000u

const val STATE_SYSTEM_SIZEABLE: UInt = 0x20000u

const val STATE_SYSTEM_MOVEABLE: UInt = 0x40000u

const val STATE_SYSTEM_SELFVOICING: UInt = 0x80000u

const val STATE_SYSTEM_SELECTABLE: UInt = 0x200000u

const val STATE_SYSTEM_LINKED: UInt = 0x400000u

const val STATE_SYSTEM_TRAVERSED: UInt = 0x800000u

const val STATE_SYSTEM_MULTISELECTABLE: UInt = 0x1000000u

const val STATE_SYSTEM_EXTSELECTABLE: UInt = 0x2000000u

const val STATE_SYSTEM_ALERT_LOW: UInt = 0x4000000u

const val STATE_SYSTEM_ALERT_MEDIUM: UInt = 0x8000000u

const val STATE_SYSTEM_ALERT_HIGH: UInt = 0x10000000u

const val STATE_SYSTEM_PROTECTED: UInt = 0x20000000u

const val STATE_SYSTEM_VALID: UInt = 0x3fffffffu

const val CCHILDREN_TITLEBAR: UInt = 0x5u

const val CCHILDREN_SCROLLBAR: UInt = 0x5u

const val CURSOR_INVISIBLE: UInt = 0x0u

const val RIM_INPUT: UInt = 0x0u

const val RIM_INPUTSINK: UInt = 0x1u

const val RIM_TYPEMAX: UInt = 0x2u

const val RI_MOUSE_LEFT_BUTTON_DOWN: UInt = 0x1u

const val RI_MOUSE_LEFT_BUTTON_UP: UInt = 0x2u

const val RI_MOUSE_RIGHT_BUTTON_DOWN: UInt = 0x4u

const val RI_MOUSE_RIGHT_BUTTON_UP: UInt = 0x8u

const val RI_MOUSE_MIDDLE_BUTTON_DOWN: UInt = 0x10u

const val RI_MOUSE_MIDDLE_BUTTON_UP: UInt = 0x20u

const val RI_MOUSE_BUTTON_1_DOWN: UInt = 0x1u

const val RI_MOUSE_BUTTON_1_UP: UInt = 0x2u

const val RI_MOUSE_BUTTON_2_DOWN: UInt = 0x4u

const val RI_MOUSE_BUTTON_2_UP: UInt = 0x8u

const val RI_MOUSE_BUTTON_3_DOWN: UInt = 0x10u

const val RI_MOUSE_BUTTON_3_UP: UInt = 0x20u

const val RI_MOUSE_BUTTON_4_DOWN: UInt = 0x40u

const val RI_MOUSE_BUTTON_4_UP: UInt = 0x80u

const val RI_MOUSE_BUTTON_5_DOWN: UInt = 0x100u

const val RI_MOUSE_BUTTON_5_UP: UInt = 0x200u

const val RI_MOUSE_WHEEL: UInt = 0x400u

const val RI_MOUSE_HWHEEL: UInt = 0x800u

const val RI_KEY_MAKE: UInt = 0x0u

const val RI_KEY_BREAK: UInt = 0x1u

const val RI_KEY_E0: UInt = 0x2u

const val RI_KEY_E1: UInt = 0x4u

const val RI_KEY_TERMSRV_SET_LED: UInt = 0x8u

const val RI_KEY_TERMSRV_SHADOW: UInt = 0x10u

const val RIDEV_EXMODEMASK: UInt = 0xf0u

const val GIDC_ARRIVAL: UInt = 0x1u

const val GIDC_REMOVAL: UInt = 0x2u

const val POINTER_DEVICE_PRODUCT_STRING_MAX: UInt = 0x208u

const val PDC_ARRIVAL: UInt = 0x1u

const val PDC_REMOVAL: UInt = 0x2u

const val PDC_ORIENTATION_0: UInt = 0x4u

const val PDC_ORIENTATION_90: UInt = 0x8u

const val PDC_ORIENTATION_180: UInt = 0x10u

const val PDC_ORIENTATION_270: UInt = 0x20u

const val PDC_MODE_DEFAULT: UInt = 0x40u

const val PDC_MODE_CENTERED: UInt = 0x80u

const val PDC_MAPPING_CHANGE: UInt = 0x100u

const val PDC_RESOLUTION: UInt = 0x200u

const val PDC_ORIGIN: UInt = 0x400u

const val PDC_MODE_ASPECTRATIOPRESERVED: UInt = 0x800u

const val TOUCHPAD_PARAMETERS_VERSION_1: UInt = 0x1u

const val TOUCHPAD_PARAMETERS_VERSION_2: UInt = 0x2u

const val GF_BEGIN: UInt = 0x1u

const val GF_INERTIA: UInt = 0x2u

const val GF_END: UInt = 0x4u

const val GESTURECONFIGMAXCOUNT: UInt = 0x100u

const val GCF_INCLUDE_ANCESTORS: UInt = 0x1u

const val NID_INTEGRATED_TOUCH: UInt = 0x1u

const val NID_EXTERNAL_TOUCH: UInt = 0x2u

const val NID_INTEGRATED_PEN: UInt = 0x4u

const val NID_EXTERNAL_PEN: UInt = 0x8u

const val NID_MULTI_INPUT: UInt = 0x40u

const val NID_READY: UInt = 0x80u

const val MAX_STR_BLOCKREASON: UInt = 0x100u

const val WM_INTERCEPTED_WINDOW_ACTION: UInt = 0x346u

const val WM_TOOLTIPDISMISS: UInt = 0x345u

const val INVALID_MONITOR_TOPOLOGY_ID: UInt = 0x0u

const val WM_CLOAKED_STATE_CHANGED: UInt = 0x347u

val HBMMENU_CALLBACK: COpaquePointer? get() = (-1L).toCPointer()

val HBMMENU_SYSTEM: COpaquePointer? get() = (1L).toCPointer()

val HBMMENU_MBAR_RESTORE: COpaquePointer? get() = (2L).toCPointer()

val HBMMENU_MBAR_MINIMIZE: COpaquePointer? get() = (3L).toCPointer()

val HBMMENU_MBAR_CLOSE: COpaquePointer? get() = (5L).toCPointer()

val HBMMENU_MBAR_CLOSE_D: COpaquePointer? get() = (6L).toCPointer()

val HBMMENU_MBAR_MINIMIZE_D: COpaquePointer? get() = (7L).toCPointer()

val HBMMENU_POPUP_CLOSE: COpaquePointer? get() = (8L).toCPointer()

val HBMMENU_POPUP_RESTORE: COpaquePointer? get() = (9L).toCPointer()

val HBMMENU_POPUP_MAXIMIZE: COpaquePointer? get() = (10L).toCPointer()

val HBMMENU_POPUP_MINIMIZE: COpaquePointer? get() = (11L).toCPointer()

const val CW_USEDEFAULT: Int = -2147483648

const val LBS_STANDARD: Int = 10485763

const val WINSTA_ALL_ACCESS: Int = 895

const val WVR_REDRAW: UInt = 0x300u

val RT_GROUP_CURSOR: COpaquePointer? get() = (12L).toCPointer()

val RT_GROUP_ICON: COpaquePointer? get() = (14L).toCPointer()

val RT_MANIFEST: COpaquePointer? get() = (24L).toCPointer()

const val IDC_STATIC: Int = -1

fun LoadStringA(hInstance: CPointer<*>?, uID: UInt, lpBuffer: CPointer<*>?, cchBufferMax: Int): Int = proc(procs, 0, "USER32.dll", "LoadStringA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hInstance), uID.toInt(), address(lpBuffer), cchBufferMax)

fun LoadStringA(hInstance: CValuesRef<*>?, uID: UInt, lpBuffer: CValuesRef<*>?, cchBufferMax: Int): Int = memScoped { LoadStringA(hInstance?.getPointer(this), uID, lpBuffer?.getPointer(this), cchBufferMax) }

fun LoadStringW(hInstance: CPointer<*>?, uID: UInt, lpBuffer: CPointer<*>?, cchBufferMax: Int): Int = proc(procs, 1, "USER32.dll", "LoadStringW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hInstance), uID.toInt(), address(lpBuffer), cchBufferMax)

fun LoadStringW(hInstance: CValuesRef<*>?, uID: UInt, lpBuffer: CValuesRef<*>?, cchBufferMax: Int): Int = memScoped { LoadStringW(hInstance?.getPointer(this), uID, lpBuffer?.getPointer(this), cchBufferMax) }

fun GetWindowLongPtrA(hWnd: CPointer<*>?, nIndex: Int): Long = proc(procs, 2, "USER32.dll", "GetWindowLongPtrA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), nIndex)

fun GetWindowLongPtrA(hWnd: CValuesRef<*>?, nIndex: Int): Long = memScoped { GetWindowLongPtrA(hWnd?.getPointer(this), nIndex) }

fun GetWindowLongPtrW(hWnd: CPointer<*>?, nIndex: Int): Long = proc(procs, 3, "USER32.dll", "GetWindowLongPtrW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), nIndex)

fun GetWindowLongPtrW(hWnd: CValuesRef<*>?, nIndex: Int): Long = memScoped { GetWindowLongPtrW(hWnd?.getPointer(this), nIndex) }

fun SetWindowLongPtrA(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Long): Long = proc(procs, 4, "USER32.dll", "SetWindowLongPtrA").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hWnd), nIndex, dwNewLong)

fun SetWindowLongPtrA(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Long): Long = memScoped { SetWindowLongPtrA(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun SetWindowLongPtrW(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Long): Long = proc(procs, 5, "USER32.dll", "SetWindowLongPtrW").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hWnd), nIndex, dwNewLong)

fun SetWindowLongPtrW(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Long): Long = memScoped { SetWindowLongPtrW(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun GetClassLongPtrA(hWnd: CPointer<*>?, nIndex: Int): ULong = proc(procs, 6, "USER32.dll", "GetClassLongPtrA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), nIndex).toULong()

fun GetClassLongPtrA(hWnd: CValuesRef<*>?, nIndex: Int): ULong = memScoped { GetClassLongPtrA(hWnd?.getPointer(this), nIndex) }

fun GetClassLongPtrW(hWnd: CPointer<*>?, nIndex: Int): ULong = proc(procs, 7, "USER32.dll", "GetClassLongPtrW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), nIndex).toULong()

fun GetClassLongPtrW(hWnd: CValuesRef<*>?, nIndex: Int): ULong = memScoped { GetClassLongPtrW(hWnd?.getPointer(this), nIndex) }

fun SetClassLongPtrA(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Long): ULong = proc(procs, 8, "USER32.dll", "SetClassLongPtrA").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hWnd), nIndex, dwNewLong).toULong()

fun SetClassLongPtrA(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Long): ULong = memScoped { SetClassLongPtrA(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun SetClassLongPtrW(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Long): ULong = proc(procs, 9, "USER32.dll", "SetClassLongPtrW").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(hWnd), nIndex, dwNewLong).toULong()

fun SetClassLongPtrW(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Long): ULong = memScoped { SetClassLongPtrW(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun wvsprintfA(param0: CPointer<*>?, param1: CPointer<*>?, arglist: CPointer<*>?): Int = proc(procs, 10, "USER32.dll", "wvsprintfA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(arglist))

fun wvsprintfA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, arglist: CValuesRef<*>?): Int = memScoped { wvsprintfA(param0?.getPointer(this), param1?.getPointer(this), arglist?.getPointer(this)) }

fun wvsprintfW(param0: CPointer<*>?, param1: CPointer<*>?, arglist: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "wvsprintfW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(arglist))

fun wvsprintfW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, arglist: CValuesRef<*>?): Int = memScoped { wvsprintfW(param0?.getPointer(this), param1?.getPointer(this), arglist?.getPointer(this)) }

fun wsprintfA(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 12, "USER32.dll", "wsprintfA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun wsprintfA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { wsprintfA(param0?.getPointer(this), param1?.getPointer(this)) }

fun wsprintfW(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 13, "USER32.dll", "wsprintfW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun wsprintfW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { wsprintfW(param0?.getPointer(this), param1?.getPointer(this)) }

fun IsHungAppWindow(hwnd: CPointer<*>?): Int = proc(procs, 14, "USER32.dll", "IsHungAppWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun IsHungAppWindow(hwnd: CValuesRef<*>?): Int = memScoped { IsHungAppWindow(hwnd?.getPointer(this)) }

fun DisableProcessWindowsGhosting(): Unit = proc(procs, 15, "USER32.dll", "DisableProcessWindowsGhosting").toCPointer<CFunction<() -> Unit>>()!!()

fun RegisterWindowMessageA(lpString: CPointer<*>?): UInt = proc(procs, 16, "USER32.dll", "RegisterWindowMessageA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUInt()

fun RegisterWindowMessageA(lpString: CValuesRef<*>?): UInt = memScoped { RegisterWindowMessageA(lpString?.getPointer(this)) }

fun RegisterWindowMessageW(lpString: CPointer<*>?): UInt = proc(procs, 17, "USER32.dll", "RegisterWindowMessageW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpString)).toUInt()

fun RegisterWindowMessageW(lpString: CValuesRef<*>?): UInt = memScoped { RegisterWindowMessageW(lpString?.getPointer(this)) }

fun GetMessageA(lpMsg: CPointer<*>?, hWnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt): Int = proc(procs, 18, "USER32.dll", "GetMessageA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(lpMsg), address(hWnd), wMsgFilterMin.toInt(), wMsgFilterMax.toInt())

fun GetMessageA(lpMsg: CValuesRef<*>?, hWnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt): Int = memScoped { GetMessageA(lpMsg?.getPointer(this), hWnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax) }

fun GetMessageW(lpMsg: CPointer<*>?, hWnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt): Int = proc(procs, 19, "USER32.dll", "GetMessageW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(lpMsg), address(hWnd), wMsgFilterMin.toInt(), wMsgFilterMax.toInt())

fun GetMessageW(lpMsg: CValuesRef<*>?, hWnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt): Int = memScoped { GetMessageW(lpMsg?.getPointer(this), hWnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax) }

fun TranslateMessage(lpMsg: CPointer<*>?): Int = proc(procs, 20, "USER32.dll", "TranslateMessage").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpMsg))

fun TranslateMessage(lpMsg: CValuesRef<*>?): Int = memScoped { TranslateMessage(lpMsg?.getPointer(this)) }

fun DispatchMessageA(lpMsg: CPointer<*>?): Long = proc(procs, 21, "USER32.dll", "DispatchMessageA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpMsg))

fun DispatchMessageA(lpMsg: CValuesRef<*>?): Long = memScoped { DispatchMessageA(lpMsg?.getPointer(this)) }

fun DispatchMessageW(lpMsg: CPointer<*>?): Long = proc(procs, 22, "USER32.dll", "DispatchMessageW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpMsg))

fun DispatchMessageW(lpMsg: CValuesRef<*>?): Long = memScoped { DispatchMessageW(lpMsg?.getPointer(this)) }

fun SetMessageQueue(cMessagesMax: Int): Int = proc(procs, 23, "USER32.dll", "SetMessageQueue").toCPointer<CFunction<(Int) -> Int>>()!!(cMessagesMax)

fun PeekMessageA(lpMsg: CPointer<*>?, hWnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt): Int = proc(procs, 24, "USER32.dll", "PeekMessageA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMsg), address(hWnd), wMsgFilterMin.toInt(), wMsgFilterMax.toInt(), wRemoveMsg.toInt())

fun PeekMessageA(lpMsg: CValuesRef<*>?, hWnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt): Int = memScoped { PeekMessageA(lpMsg?.getPointer(this), hWnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, wRemoveMsg) }

fun PeekMessageW(lpMsg: CPointer<*>?, hWnd: CPointer<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt): Int = proc(procs, 25, "USER32.dll", "PeekMessageW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(lpMsg), address(hWnd), wMsgFilterMin.toInt(), wMsgFilterMax.toInt(), wRemoveMsg.toInt())

fun PeekMessageW(lpMsg: CValuesRef<*>?, hWnd: CValuesRef<*>?, wMsgFilterMin: UInt, wMsgFilterMax: UInt, wRemoveMsg: UInt): Int = memScoped { PeekMessageW(lpMsg?.getPointer(this), hWnd?.getPointer(this), wMsgFilterMin, wMsgFilterMax, wRemoveMsg) }

fun GetMessagePos(): UInt = proc(procs, 26, "USER32.dll", "GetMessagePos").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetMessageTime(): Int = proc(procs, 27, "USER32.dll", "GetMessageTime").toCPointer<CFunction<() -> Int>>()!!()

fun GetMessageExtraInfo(): Long = proc(procs, 28, "USER32.dll", "GetMessageExtraInfo").toCPointer<CFunction<() -> Long>>()!!()

fun IsWow64Message(): Int = proc(procs, 29, "USER32.dll", "IsWow64Message").toCPointer<CFunction<() -> Int>>()!!()

fun SetMessageExtraInfo(lParam: Long): Long = proc(procs, 30, "USER32.dll", "SetMessageExtraInfo").toCPointer<CFunction<(Long) -> Long>>()!!(lParam)

fun SendMessageA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 31, "USER32.dll", "SendMessageA").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun SendMessageA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { SendMessageA(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun SendMessageW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 32, "USER32.dll", "SendMessageW").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun SendMessageW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { SendMessageW(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun SendMessageTimeoutA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, fuFlags: UInt, uTimeout: UInt, lpdwResult: CPointer<*>?): Long = proc(procs, 33, "USER32.dll", "SendMessageTimeoutA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam, fuFlags.toInt(), uTimeout.toInt(), address(lpdwResult))

fun SendMessageTimeoutA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, fuFlags: UInt, uTimeout: UInt, lpdwResult: CValuesRef<*>?): Long = memScoped { SendMessageTimeoutA(hWnd?.getPointer(this), Msg, wParam, lParam, fuFlags, uTimeout, lpdwResult?.getPointer(this)) }

fun SendMessageTimeoutW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, fuFlags: UInt, uTimeout: UInt, lpdwResult: CPointer<*>?): Long = proc(procs, 34, "USER32.dll", "SendMessageTimeoutW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam, fuFlags.toInt(), uTimeout.toInt(), address(lpdwResult))

fun SendMessageTimeoutW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, fuFlags: UInt, uTimeout: UInt, lpdwResult: CValuesRef<*>?): Long = memScoped { SendMessageTimeoutW(hWnd?.getPointer(this), Msg, wParam, lParam, fuFlags, uTimeout, lpdwResult?.getPointer(this)) }

fun SendNotifyMessageA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 35, "USER32.dll", "SendNotifyMessageA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun SendNotifyMessageA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { SendNotifyMessageA(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun SendNotifyMessageW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 36, "USER32.dll", "SendNotifyMessageW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun SendNotifyMessageW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { SendNotifyMessageW(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun SendMessageCallbackA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, lpResultCallBack: CPointer<*>?, dwData: ULong): Int = proc(procs, 37, "USER32.dll", "SendMessageCallbackA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam, address(lpResultCallBack), dwData.toLong())

fun SendMessageCallbackA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, lpResultCallBack: CValuesRef<*>?, dwData: ULong): Int = memScoped { SendMessageCallbackA(hWnd?.getPointer(this), Msg, wParam, lParam, lpResultCallBack?.getPointer(this), dwData) }

fun SendMessageCallbackW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, lpResultCallBack: CPointer<*>?, dwData: ULong): Int = proc(procs, 38, "USER32.dll", "SendMessageCallbackW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam, address(lpResultCallBack), dwData.toLong())

fun SendMessageCallbackW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, lpResultCallBack: CValuesRef<*>?, dwData: ULong): Int = memScoped { SendMessageCallbackW(hWnd?.getPointer(this), Msg, wParam, lParam, lpResultCallBack?.getPointer(this), dwData) }

fun RegisterDeviceNotificationA(hRecipient: CPointer<*>?, NotificationFilter: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 39, "USER32.dll", "RegisterDeviceNotificationA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hRecipient), address(NotificationFilter), Flags.toInt()).toCPointer<COpaque>()

fun RegisterDeviceNotificationA(hRecipient: CValuesRef<*>?, NotificationFilter: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { RegisterDeviceNotificationA(hRecipient?.getPointer(this), NotificationFilter?.getPointer(this), Flags) }

fun RegisterDeviceNotificationW(hRecipient: CPointer<*>?, NotificationFilter: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 40, "USER32.dll", "RegisterDeviceNotificationW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hRecipient), address(NotificationFilter), Flags.toInt()).toCPointer<COpaque>()

fun RegisterDeviceNotificationW(hRecipient: CValuesRef<*>?, NotificationFilter: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { RegisterDeviceNotificationW(hRecipient?.getPointer(this), NotificationFilter?.getPointer(this), Flags) }

fun UnregisterDeviceNotification(Handle: CPointer<*>?): Int = proc(procs, 41, "USER32.dll", "UnregisterDeviceNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle))

fun UnregisterDeviceNotification(Handle: CValuesRef<*>?): Int = memScoped { UnregisterDeviceNotification(Handle?.getPointer(this)) }

fun PostMessageA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 42, "USER32.dll", "PostMessageA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun PostMessageA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { PostMessageA(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun PostMessageW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 43, "USER32.dll", "PostMessageW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun PostMessageW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { PostMessageW(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun PostThreadMessageA(idThread: UInt, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 44, "USER32.dll", "PostThreadMessageA").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(idThread.toInt(), Msg.toInt(), wParam.toLong(), lParam)

fun PostThreadMessageW(idThread: UInt, Msg: UInt, wParam: ULong, lParam: Long): Int = proc(procs, 45, "USER32.dll", "PostThreadMessageW").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(idThread.toInt(), Msg.toInt(), wParam.toLong(), lParam)

fun ReplyMessage(lResult: Long): Int = proc(procs, 46, "USER32.dll", "ReplyMessage").toCPointer<CFunction<(Long) -> Int>>()!!(lResult)

fun WaitMessage(): Int = proc(procs, 47, "USER32.dll", "WaitMessage").toCPointer<CFunction<() -> Int>>()!!()

fun DefWindowProcA(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 48, "USER32.dll", "DefWindowProcA").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun DefWindowProcA(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefWindowProcA(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun DefWindowProcW(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 49, "USER32.dll", "DefWindowProcW").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun DefWindowProcW(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefWindowProcW(hWnd?.getPointer(this), Msg, wParam, lParam) }

fun PostQuitMessage(nExitCode: Int): Unit = proc(procs, 50, "USER32.dll", "PostQuitMessage").toCPointer<CFunction<(Int) -> Unit>>()!!(nExitCode)

fun CallWindowProcA(lpPrevWndFunc: CPointer<*>?, hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 51, "USER32.dll", "CallWindowProcA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(lpPrevWndFunc), address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun CallWindowProcA(lpPrevWndFunc: CValuesRef<*>?, hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { CallWindowProcA(lpPrevWndFunc?.getPointer(this), hWnd?.getPointer(this), Msg, wParam, lParam) }

fun CallWindowProcW(lpPrevWndFunc: CPointer<*>?, hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 52, "USER32.dll", "CallWindowProcW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(lpPrevWndFunc), address(hWnd), Msg.toInt(), wParam.toLong(), lParam)

fun CallWindowProcW(lpPrevWndFunc: CValuesRef<*>?, hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { CallWindowProcW(lpPrevWndFunc?.getPointer(this), hWnd?.getPointer(this), Msg, wParam, lParam) }

fun InSendMessage(): Int = proc(procs, 53, "USER32.dll", "InSendMessage").toCPointer<CFunction<() -> Int>>()!!()

fun InSendMessageEx(lpReserved: CPointer<*>?): UInt = proc(procs, 54, "USER32.dll", "InSendMessageEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpReserved)).toUInt()

fun InSendMessageEx(lpReserved: CValuesRef<*>?): UInt = memScoped { InSendMessageEx(lpReserved?.getPointer(this)) }

fun RegisterClassA(lpWndClass: CPointer<*>?): UShort = proc(procs, 55, "USER32.dll", "RegisterClassA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpWndClass)).toUShort()

fun RegisterClassA(lpWndClass: CValuesRef<*>?): UShort = memScoped { RegisterClassA(lpWndClass?.getPointer(this)) }

fun RegisterClassW(lpWndClass: CPointer<*>?): UShort = proc(procs, 56, "USER32.dll", "RegisterClassW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpWndClass)).toUShort()

fun RegisterClassW(lpWndClass: CValuesRef<*>?): UShort = memScoped { RegisterClassW(lpWndClass?.getPointer(this)) }

fun UnregisterClassA(lpClassName: CPointer<*>?, hInstance: CPointer<*>?): Int = proc(procs, 57, "USER32.dll", "UnregisterClassA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpClassName), address(hInstance))

fun UnregisterClassA(lpClassName: CValuesRef<*>?, hInstance: CValuesRef<*>?): Int = memScoped { UnregisterClassA(lpClassName?.getPointer(this), hInstance?.getPointer(this)) }

fun UnregisterClassW(lpClassName: CPointer<*>?, hInstance: CPointer<*>?): Int = proc(procs, 58, "USER32.dll", "UnregisterClassW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpClassName), address(hInstance))

fun UnregisterClassW(lpClassName: CValuesRef<*>?, hInstance: CValuesRef<*>?): Int = memScoped { UnregisterClassW(lpClassName?.getPointer(this), hInstance?.getPointer(this)) }

fun GetClassInfoA(hInstance: CPointer<*>?, lpClassName: CPointer<*>?, lpWndClass: CPointer<*>?): Int = proc(procs, 59, "USER32.dll", "GetClassInfoA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hInstance), address(lpClassName), address(lpWndClass))

fun GetClassInfoA(hInstance: CValuesRef<*>?, lpClassName: CValuesRef<*>?, lpWndClass: CValuesRef<*>?): Int = memScoped { GetClassInfoA(hInstance?.getPointer(this), lpClassName?.getPointer(this), lpWndClass?.getPointer(this)) }

fun GetClassInfoW(hInstance: CPointer<*>?, lpClassName: CPointer<*>?, lpWndClass: CPointer<*>?): Int = proc(procs, 60, "USER32.dll", "GetClassInfoW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hInstance), address(lpClassName), address(lpWndClass))

fun GetClassInfoW(hInstance: CValuesRef<*>?, lpClassName: CValuesRef<*>?, lpWndClass: CValuesRef<*>?): Int = memScoped { GetClassInfoW(hInstance?.getPointer(this), lpClassName?.getPointer(this), lpWndClass?.getPointer(this)) }

fun RegisterClassExA(param0: CPointer<*>?): UShort = proc(procs, 61, "USER32.dll", "RegisterClassExA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUShort()

fun RegisterClassExA(param0: CValuesRef<*>?): UShort = memScoped { RegisterClassExA(param0?.getPointer(this)) }

fun RegisterClassExW(param0: CPointer<*>?): UShort = proc(procs, 62, "USER32.dll", "RegisterClassExW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUShort()

fun RegisterClassExW(param0: CValuesRef<*>?): UShort = memScoped { RegisterClassExW(param0?.getPointer(this)) }

fun GetClassInfoExA(hInstance: CPointer<*>?, lpszClass: CPointer<*>?, lpwcx: CPointer<*>?): Int = proc(procs, 63, "USER32.dll", "GetClassInfoExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hInstance), address(lpszClass), address(lpwcx))

fun GetClassInfoExA(hInstance: CValuesRef<*>?, lpszClass: CValuesRef<*>?, lpwcx: CValuesRef<*>?): Int = memScoped { GetClassInfoExA(hInstance?.getPointer(this), lpszClass?.getPointer(this), lpwcx?.getPointer(this)) }

fun GetClassInfoExW(hInstance: CPointer<*>?, lpszClass: CPointer<*>?, lpwcx: CPointer<*>?): Int = proc(procs, 64, "USER32.dll", "GetClassInfoExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hInstance), address(lpszClass), address(lpwcx))

fun GetClassInfoExW(hInstance: CValuesRef<*>?, lpszClass: CValuesRef<*>?, lpwcx: CValuesRef<*>?): Int = memScoped { GetClassInfoExW(hInstance?.getPointer(this), lpszClass?.getPointer(this), lpwcx?.getPointer(this)) }

fun CreateWindowExA(dwExStyle: UInt, lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CPointer<*>?, hMenu: CPointer<*>?, hInstance: CPointer<*>?, lpParam: CPointer<*>?): COpaquePointer? = proc(procs, 65, "USER32.dll", "CreateWindowExA").toCPointer<CFunction<(Int, Long, Long, Int, Int, Int, Int, Int, Long, Long, Long, Long) -> Long>>()!!(dwExStyle.toInt(), address(lpClassName), address(lpWindowName), dwStyle.toInt(), X, Y, nWidth, nHeight, address(hWndParent), address(hMenu), address(hInstance), address(lpParam)).toCPointer<COpaque>()

fun CreateWindowExA(dwExStyle: UInt, lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CValuesRef<*>?, hMenu: CValuesRef<*>?, hInstance: CValuesRef<*>?, lpParam: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWindowExA(dwExStyle, lpClassName?.getPointer(this), lpWindowName?.getPointer(this), dwStyle, X, Y, nWidth, nHeight, hWndParent?.getPointer(this), hMenu?.getPointer(this), hInstance?.getPointer(this), lpParam?.getPointer(this)) }

fun CreateWindowExW(dwExStyle: UInt, lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CPointer<*>?, hMenu: CPointer<*>?, hInstance: CPointer<*>?, lpParam: CPointer<*>?): COpaquePointer? = proc(procs, 66, "USER32.dll", "CreateWindowExW").toCPointer<CFunction<(Int, Long, Long, Int, Int, Int, Int, Int, Long, Long, Long, Long) -> Long>>()!!(dwExStyle.toInt(), address(lpClassName), address(lpWindowName), dwStyle.toInt(), X, Y, nWidth, nHeight, address(hWndParent), address(hMenu), address(hInstance), address(lpParam)).toCPointer<COpaque>()

fun CreateWindowExW(dwExStyle: UInt, lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CValuesRef<*>?, hMenu: CValuesRef<*>?, hInstance: CValuesRef<*>?, lpParam: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWindowExW(dwExStyle, lpClassName?.getPointer(this), lpWindowName?.getPointer(this), dwStyle, X, Y, nWidth, nHeight, hWndParent?.getPointer(this), hMenu?.getPointer(this), hInstance?.getPointer(this), lpParam?.getPointer(this)) }

fun IsWindow(hWnd: CPointer<*>?): Int = proc(procs, 67, "USER32.dll", "IsWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsWindow(hWnd: CValuesRef<*>?): Int = memScoped { IsWindow(hWnd?.getPointer(this)) }

fun IsMenu(hMenu: CPointer<*>?): Int = proc(procs, 68, "USER32.dll", "IsMenu").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMenu))

fun IsMenu(hMenu: CValuesRef<*>?): Int = memScoped { IsMenu(hMenu?.getPointer(this)) }

fun IsChild(hWndParent: CPointer<*>?, hWnd: CPointer<*>?): Int = proc(procs, 69, "USER32.dll", "IsChild").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWndParent), address(hWnd))

fun IsChild(hWndParent: CValuesRef<*>?, hWnd: CValuesRef<*>?): Int = memScoped { IsChild(hWndParent?.getPointer(this), hWnd?.getPointer(this)) }

fun DestroyWindow(hWnd: CPointer<*>?): Int = proc(procs, 70, "USER32.dll", "DestroyWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun DestroyWindow(hWnd: CValuesRef<*>?): Int = memScoped { DestroyWindow(hWnd?.getPointer(this)) }

fun ShowWindow(hWnd: CPointer<*>?, nCmdShow: Int): Int = proc(procs, 71, "USER32.dll", "ShowWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nCmdShow)

fun ShowWindow(hWnd: CValuesRef<*>?, nCmdShow: Int): Int = memScoped { ShowWindow(hWnd?.getPointer(this), nCmdShow) }

fun AnimateWindow(hWnd: CPointer<*>?, dwTime: UInt, dwFlags: UInt): Int = proc(procs, 72, "USER32.dll", "AnimateWindow").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), dwTime.toInt(), dwFlags.toInt())

fun AnimateWindow(hWnd: CValuesRef<*>?, dwTime: UInt, dwFlags: UInt): Int = memScoped { AnimateWindow(hWnd?.getPointer(this), dwTime, dwFlags) }

fun UpdateLayeredWindow(hWnd: CPointer<*>?, hdcDst: CPointer<*>?, pptDst: CPointer<*>?, psize: CPointer<*>?, hdcSrc: CPointer<*>?, pptSrc: CPointer<*>?, crKey: UInt, pblend: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 73, "USER32.dll", "UpdateLayeredWindow").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hWnd), address(hdcDst), address(pptDst), address(psize), address(hdcSrc), address(pptSrc), crKey.toInt(), address(pblend), dwFlags.toInt())

fun UpdateLayeredWindow(hWnd: CValuesRef<*>?, hdcDst: CValuesRef<*>?, pptDst: CValuesRef<*>?, psize: CValuesRef<*>?, hdcSrc: CValuesRef<*>?, pptSrc: CValuesRef<*>?, crKey: UInt, pblend: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { UpdateLayeredWindow(hWnd?.getPointer(this), hdcDst?.getPointer(this), pptDst?.getPointer(this), psize?.getPointer(this), hdcSrc?.getPointer(this), pptSrc?.getPointer(this), crKey, pblend?.getPointer(this), dwFlags) }

fun UpdateLayeredWindowIndirect(hWnd: CPointer<*>?, pULWInfo: CPointer<*>?): Int = proc(procs, 74, "USER32.dll", "UpdateLayeredWindowIndirect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(pULWInfo))

fun UpdateLayeredWindowIndirect(hWnd: CValuesRef<*>?, pULWInfo: CValuesRef<*>?): Int = memScoped { UpdateLayeredWindowIndirect(hWnd?.getPointer(this), pULWInfo?.getPointer(this)) }

fun GetLayeredWindowAttributes(hwnd: CPointer<*>?, pcrKey: CPointer<*>?, pbAlpha: CPointer<*>?, pdwFlags: CPointer<*>?): Int = proc(procs, 75, "USER32.dll", "GetLayeredWindowAttributes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hwnd), address(pcrKey), address(pbAlpha), address(pdwFlags))

fun GetLayeredWindowAttributes(hwnd: CValuesRef<*>?, pcrKey: CValuesRef<*>?, pbAlpha: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { GetLayeredWindowAttributes(hwnd?.getPointer(this), pcrKey?.getPointer(this), pbAlpha?.getPointer(this), pdwFlags?.getPointer(this)) }

fun SetLayeredWindowAttributes(hwnd: CPointer<*>?, crKey: UInt, bAlpha: UByte, dwFlags: UInt): Int = proc(procs, 76, "USER32.dll", "SetLayeredWindowAttributes").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hwnd), crKey.toInt(), bAlpha.toInt(), dwFlags.toInt())

fun SetLayeredWindowAttributes(hwnd: CValuesRef<*>?, crKey: UInt, bAlpha: UByte, dwFlags: UInt): Int = memScoped { SetLayeredWindowAttributes(hwnd?.getPointer(this), crKey, bAlpha, dwFlags) }

fun ShowWindowAsync(hWnd: CPointer<*>?, nCmdShow: Int): Int = proc(procs, 77, "USER32.dll", "ShowWindowAsync").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nCmdShow)

fun ShowWindowAsync(hWnd: CValuesRef<*>?, nCmdShow: Int): Int = memScoped { ShowWindowAsync(hWnd?.getPointer(this), nCmdShow) }

fun FlashWindow(hWnd: CPointer<*>?, bInvert: Int): Int = proc(procs, 78, "USER32.dll", "FlashWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), bInvert)

fun FlashWindow(hWnd: CValuesRef<*>?, bInvert: Int): Int = memScoped { FlashWindow(hWnd?.getPointer(this), bInvert) }

fun FlashWindowEx(pfwi: CPointer<*>?): Int = proc(procs, 79, "USER32.dll", "FlashWindowEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfwi))

fun FlashWindowEx(pfwi: CValuesRef<*>?): Int = memScoped { FlashWindowEx(pfwi?.getPointer(this)) }

fun ShowOwnedPopups(hWnd: CPointer<*>?, fShow: Int): Int = proc(procs, 80, "USER32.dll", "ShowOwnedPopups").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), fShow)

fun ShowOwnedPopups(hWnd: CValuesRef<*>?, fShow: Int): Int = memScoped { ShowOwnedPopups(hWnd?.getPointer(this), fShow) }

fun OpenIcon(hWnd: CPointer<*>?): Int = proc(procs, 81, "USER32.dll", "OpenIcon").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun OpenIcon(hWnd: CValuesRef<*>?): Int = memScoped { OpenIcon(hWnd?.getPointer(this)) }

fun CloseWindow(hWnd: CPointer<*>?): Int = proc(procs, 82, "USER32.dll", "CloseWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun CloseWindow(hWnd: CValuesRef<*>?): Int = memScoped { CloseWindow(hWnd?.getPointer(this)) }

fun MoveWindow(hWnd: CPointer<*>?, X: Int, Y: Int, nWidth: Int, nHeight: Int, bRepaint: Int): Int = proc(procs, 83, "USER32.dll", "MoveWindow").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hWnd), X, Y, nWidth, nHeight, bRepaint)

fun MoveWindow(hWnd: CValuesRef<*>?, X: Int, Y: Int, nWidth: Int, nHeight: Int, bRepaint: Int): Int = memScoped { MoveWindow(hWnd?.getPointer(this), X, Y, nWidth, nHeight, bRepaint) }

fun SetWindowPos(hWnd: CPointer<*>?, hWndInsertAfter: CPointer<*>?, X: Int, Y: Int, cx: Int, cy: Int, uFlags: UInt): Int = proc(procs, 84, "USER32.dll", "SetWindowPos").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hWnd), address(hWndInsertAfter), X, Y, cx, cy, uFlags.toInt())

fun SetWindowPos(hWnd: CValuesRef<*>?, hWndInsertAfter: CValuesRef<*>?, X: Int, Y: Int, cx: Int, cy: Int, uFlags: UInt): Int = memScoped { SetWindowPos(hWnd?.getPointer(this), hWndInsertAfter?.getPointer(this), X, Y, cx, cy, uFlags) }

fun GetWindowPlacement(hWnd: CPointer<*>?, lpwndpl: CPointer<*>?): Int = proc(procs, 85, "USER32.dll", "GetWindowPlacement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpwndpl))

fun GetWindowPlacement(hWnd: CValuesRef<*>?, lpwndpl: CValuesRef<*>?): Int = memScoped { GetWindowPlacement(hWnd?.getPointer(this), lpwndpl?.getPointer(this)) }

fun SetWindowPlacement(hWnd: CPointer<*>?, lpwndpl: CPointer<*>?): Int = proc(procs, 86, "USER32.dll", "SetWindowPlacement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpwndpl))

fun SetWindowPlacement(hWnd: CValuesRef<*>?, lpwndpl: CValuesRef<*>?): Int = memScoped { SetWindowPlacement(hWnd?.getPointer(this), lpwndpl?.getPointer(this)) }

fun GetWindowDisplayAffinity(hWnd: CPointer<*>?, pdwAffinity: CPointer<*>?): Int = proc(procs, 87, "USER32.dll", "GetWindowDisplayAffinity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(pdwAffinity))

fun GetWindowDisplayAffinity(hWnd: CValuesRef<*>?, pdwAffinity: CValuesRef<*>?): Int = memScoped { GetWindowDisplayAffinity(hWnd?.getPointer(this), pdwAffinity?.getPointer(this)) }

fun SetWindowDisplayAffinity(hWnd: CPointer<*>?, dwAffinity: UInt): Int = proc(procs, 88, "USER32.dll", "SetWindowDisplayAffinity").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), dwAffinity.toInt())

fun SetWindowDisplayAffinity(hWnd: CValuesRef<*>?, dwAffinity: UInt): Int = memScoped { SetWindowDisplayAffinity(hWnd?.getPointer(this), dwAffinity) }

fun BeginDeferWindowPos(nNumWindows: Int): COpaquePointer? = proc(procs, 89, "USER32.dll", "BeginDeferWindowPos").toCPointer<CFunction<(Int) -> Long>>()!!(nNumWindows).toCPointer<COpaque>()

fun DeferWindowPos(hWinPosInfo: CPointer<*>?, hWnd: CPointer<*>?, hWndInsertAfter: CPointer<*>?, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): COpaquePointer? = proc(procs, 90, "USER32.dll", "DeferWindowPos").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int) -> Long>>()!!(address(hWinPosInfo), address(hWnd), address(hWndInsertAfter), x, y, cx, cy, uFlags.toInt()).toCPointer<COpaque>()

fun DeferWindowPos(hWinPosInfo: CValuesRef<*>?, hWnd: CValuesRef<*>?, hWndInsertAfter: CValuesRef<*>?, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): COpaquePointer? = memScoped { DeferWindowPos(hWinPosInfo?.getPointer(this), hWnd?.getPointer(this), hWndInsertAfter?.getPointer(this), x, y, cx, cy, uFlags) }

fun EndDeferWindowPos(hWinPosInfo: CPointer<*>?): Int = proc(procs, 91, "USER32.dll", "EndDeferWindowPos").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWinPosInfo))

fun EndDeferWindowPos(hWinPosInfo: CValuesRef<*>?): Int = memScoped { EndDeferWindowPos(hWinPosInfo?.getPointer(this)) }

fun IsWindowVisible(hWnd: CPointer<*>?): Int = proc(procs, 92, "USER32.dll", "IsWindowVisible").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsWindowVisible(hWnd: CValuesRef<*>?): Int = memScoped { IsWindowVisible(hWnd?.getPointer(this)) }

fun IsIconic(hWnd: CPointer<*>?): Int = proc(procs, 93, "USER32.dll", "IsIconic").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsIconic(hWnd: CValuesRef<*>?): Int = memScoped { IsIconic(hWnd?.getPointer(this)) }

fun AnyPopup(): Int = proc(procs, 94, "USER32.dll", "AnyPopup").toCPointer<CFunction<() -> Int>>()!!()

fun BringWindowToTop(hWnd: CPointer<*>?): Int = proc(procs, 95, "USER32.dll", "BringWindowToTop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun BringWindowToTop(hWnd: CValuesRef<*>?): Int = memScoped { BringWindowToTop(hWnd?.getPointer(this)) }

fun IsZoomed(hWnd: CPointer<*>?): Int = proc(procs, 96, "USER32.dll", "IsZoomed").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsZoomed(hWnd: CValuesRef<*>?): Int = memScoped { IsZoomed(hWnd?.getPointer(this)) }

fun CreateDialogParamA(hInstance: CPointer<*>?, lpTemplateName: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): COpaquePointer? = proc(procs, 97, "USER32.dll", "CreateDialogParamA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplateName), address(hWndParent), address(lpDialogFunc), dwInitParam).toCPointer<COpaque>()

fun CreateDialogParamA(hInstance: CValuesRef<*>?, lpTemplateName: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): COpaquePointer? = memScoped { CreateDialogParamA(hInstance?.getPointer(this), lpTemplateName?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun CreateDialogParamW(hInstance: CPointer<*>?, lpTemplateName: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): COpaquePointer? = proc(procs, 98, "USER32.dll", "CreateDialogParamW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplateName), address(hWndParent), address(lpDialogFunc), dwInitParam).toCPointer<COpaque>()

fun CreateDialogParamW(hInstance: CValuesRef<*>?, lpTemplateName: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): COpaquePointer? = memScoped { CreateDialogParamW(hInstance?.getPointer(this), lpTemplateName?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun CreateDialogIndirectParamA(hInstance: CPointer<*>?, lpTemplate: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): COpaquePointer? = proc(procs, 99, "USER32.dll", "CreateDialogIndirectParamA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplate), address(hWndParent), address(lpDialogFunc), dwInitParam).toCPointer<COpaque>()

fun CreateDialogIndirectParamA(hInstance: CValuesRef<*>?, lpTemplate: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): COpaquePointer? = memScoped { CreateDialogIndirectParamA(hInstance?.getPointer(this), lpTemplate?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun CreateDialogIndirectParamW(hInstance: CPointer<*>?, lpTemplate: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): COpaquePointer? = proc(procs, 100, "USER32.dll", "CreateDialogIndirectParamW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplate), address(hWndParent), address(lpDialogFunc), dwInitParam).toCPointer<COpaque>()

fun CreateDialogIndirectParamW(hInstance: CValuesRef<*>?, lpTemplate: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): COpaquePointer? = memScoped { CreateDialogIndirectParamW(hInstance?.getPointer(this), lpTemplate?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun DialogBoxParamA(hInstance: CPointer<*>?, lpTemplateName: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): Long = proc(procs, 101, "USER32.dll", "DialogBoxParamA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplateName), address(hWndParent), address(lpDialogFunc), dwInitParam)

fun DialogBoxParamA(hInstance: CValuesRef<*>?, lpTemplateName: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): Long = memScoped { DialogBoxParamA(hInstance?.getPointer(this), lpTemplateName?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun DialogBoxParamW(hInstance: CPointer<*>?, lpTemplateName: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): Long = proc(procs, 102, "USER32.dll", "DialogBoxParamW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(lpTemplateName), address(hWndParent), address(lpDialogFunc), dwInitParam)

fun DialogBoxParamW(hInstance: CValuesRef<*>?, lpTemplateName: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): Long = memScoped { DialogBoxParamW(hInstance?.getPointer(this), lpTemplateName?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun DialogBoxIndirectParamA(hInstance: CPointer<*>?, hDialogTemplate: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): Long = proc(procs, 103, "USER32.dll", "DialogBoxIndirectParamA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(hDialogTemplate), address(hWndParent), address(lpDialogFunc), dwInitParam)

fun DialogBoxIndirectParamA(hInstance: CValuesRef<*>?, hDialogTemplate: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): Long = memScoped { DialogBoxIndirectParamA(hInstance?.getPointer(this), hDialogTemplate?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun DialogBoxIndirectParamW(hInstance: CPointer<*>?, hDialogTemplate: CPointer<*>?, hWndParent: CPointer<*>?, lpDialogFunc: CPointer<*>?, dwInitParam: Long): Long = proc(procs, 104, "USER32.dll", "DialogBoxIndirectParamW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(hInstance), address(hDialogTemplate), address(hWndParent), address(lpDialogFunc), dwInitParam)

fun DialogBoxIndirectParamW(hInstance: CValuesRef<*>?, hDialogTemplate: CValuesRef<*>?, hWndParent: CValuesRef<*>?, lpDialogFunc: CValuesRef<*>?, dwInitParam: Long): Long = memScoped { DialogBoxIndirectParamW(hInstance?.getPointer(this), hDialogTemplate?.getPointer(this), hWndParent?.getPointer(this), lpDialogFunc?.getPointer(this), dwInitParam) }

fun EndDialog(hDlg: CPointer<*>?, nResult: Long): Int = proc(procs, 105, "USER32.dll", "EndDialog").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), nResult)

fun EndDialog(hDlg: CValuesRef<*>?, nResult: Long): Int = memScoped { EndDialog(hDlg?.getPointer(this), nResult) }

fun GetDlgItem(hDlg: CPointer<*>?, nIDDlgItem: Int): COpaquePointer? = proc(procs, 106, "USER32.dll", "GetDlgItem").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hDlg), nIDDlgItem).toCPointer<COpaque>()

fun GetDlgItem(hDlg: CValuesRef<*>?, nIDDlgItem: Int): COpaquePointer? = memScoped { GetDlgItem(hDlg?.getPointer(this), nIDDlgItem) }

fun SetDlgItemInt(hDlg: CPointer<*>?, nIDDlgItem: Int, uValue: UInt, bSigned: Int): Int = proc(procs, 107, "USER32.dll", "SetDlgItemInt").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hDlg), nIDDlgItem, uValue.toInt(), bSigned)

fun SetDlgItemInt(hDlg: CValuesRef<*>?, nIDDlgItem: Int, uValue: UInt, bSigned: Int): Int = memScoped { SetDlgItemInt(hDlg?.getPointer(this), nIDDlgItem, uValue, bSigned) }

fun GetDlgItemInt(hDlg: CPointer<*>?, nIDDlgItem: Int, lpTranslated: CPointer<*>?, bSigned: Int): UInt = proc(procs, 108, "USER32.dll", "GetDlgItemInt").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hDlg), nIDDlgItem, address(lpTranslated), bSigned).toUInt()

fun GetDlgItemInt(hDlg: CValuesRef<*>?, nIDDlgItem: Int, lpTranslated: CValuesRef<*>?, bSigned: Int): UInt = memScoped { GetDlgItemInt(hDlg?.getPointer(this), nIDDlgItem, lpTranslated?.getPointer(this), bSigned) }

fun SetDlgItemTextA(hDlg: CPointer<*>?, nIDDlgItem: Int, lpString: CPointer<*>?): Int = proc(procs, 109, "USER32.dll", "SetDlgItemTextA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDlg), nIDDlgItem, address(lpString))

fun SetDlgItemTextA(hDlg: CValuesRef<*>?, nIDDlgItem: Int, lpString: CValuesRef<*>?): Int = memScoped { SetDlgItemTextA(hDlg?.getPointer(this), nIDDlgItem, lpString?.getPointer(this)) }

fun SetDlgItemTextW(hDlg: CPointer<*>?, nIDDlgItem: Int, lpString: CPointer<*>?): Int = proc(procs, 110, "USER32.dll", "SetDlgItemTextW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDlg), nIDDlgItem, address(lpString))

fun SetDlgItemTextW(hDlg: CValuesRef<*>?, nIDDlgItem: Int, lpString: CValuesRef<*>?): Int = memScoped { SetDlgItemTextW(hDlg?.getPointer(this), nIDDlgItem, lpString?.getPointer(this)) }

fun GetDlgItemTextA(hDlg: CPointer<*>?, nIDDlgItem: Int, lpString: CPointer<*>?, cchMax: Int): UInt = proc(procs, 111, "USER32.dll", "GetDlgItemTextA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hDlg), nIDDlgItem, address(lpString), cchMax).toUInt()

fun GetDlgItemTextA(hDlg: CValuesRef<*>?, nIDDlgItem: Int, lpString: CValuesRef<*>?, cchMax: Int): UInt = memScoped { GetDlgItemTextA(hDlg?.getPointer(this), nIDDlgItem, lpString?.getPointer(this), cchMax) }

fun GetDlgItemTextW(hDlg: CPointer<*>?, nIDDlgItem: Int, lpString: CPointer<*>?, cchMax: Int): UInt = proc(procs, 112, "USER32.dll", "GetDlgItemTextW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hDlg), nIDDlgItem, address(lpString), cchMax).toUInt()

fun GetDlgItemTextW(hDlg: CValuesRef<*>?, nIDDlgItem: Int, lpString: CValuesRef<*>?, cchMax: Int): UInt = memScoped { GetDlgItemTextW(hDlg?.getPointer(this), nIDDlgItem, lpString?.getPointer(this), cchMax) }

fun SendDlgItemMessageA(hDlg: CPointer<*>?, nIDDlgItem: Int, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 113, "USER32.dll", "SendDlgItemMessageA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(hDlg), nIDDlgItem, Msg.toInt(), wParam.toLong(), lParam)

fun SendDlgItemMessageA(hDlg: CValuesRef<*>?, nIDDlgItem: Int, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { SendDlgItemMessageA(hDlg?.getPointer(this), nIDDlgItem, Msg, wParam, lParam) }

fun SendDlgItemMessageW(hDlg: CPointer<*>?, nIDDlgItem: Int, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 114, "USER32.dll", "SendDlgItemMessageW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(hDlg), nIDDlgItem, Msg.toInt(), wParam.toLong(), lParam)

fun SendDlgItemMessageW(hDlg: CValuesRef<*>?, nIDDlgItem: Int, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { SendDlgItemMessageW(hDlg?.getPointer(this), nIDDlgItem, Msg, wParam, lParam) }

fun GetNextDlgGroupItem(hDlg: CPointer<*>?, hCtl: CPointer<*>?, bPrevious: Int): COpaquePointer? = proc(procs, 115, "USER32.dll", "GetNextDlgGroupItem").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hDlg), address(hCtl), bPrevious).toCPointer<COpaque>()

fun GetNextDlgGroupItem(hDlg: CValuesRef<*>?, hCtl: CValuesRef<*>?, bPrevious: Int): COpaquePointer? = memScoped { GetNextDlgGroupItem(hDlg?.getPointer(this), hCtl?.getPointer(this), bPrevious) }

fun GetNextDlgTabItem(hDlg: CPointer<*>?, hCtl: CPointer<*>?, bPrevious: Int): COpaquePointer? = proc(procs, 116, "USER32.dll", "GetNextDlgTabItem").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hDlg), address(hCtl), bPrevious).toCPointer<COpaque>()

fun GetNextDlgTabItem(hDlg: CValuesRef<*>?, hCtl: CValuesRef<*>?, bPrevious: Int): COpaquePointer? = memScoped { GetNextDlgTabItem(hDlg?.getPointer(this), hCtl?.getPointer(this), bPrevious) }

fun GetDlgCtrlID(hWnd: CPointer<*>?): Int = proc(procs, 117, "USER32.dll", "GetDlgCtrlID").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun GetDlgCtrlID(hWnd: CValuesRef<*>?): Int = memScoped { GetDlgCtrlID(hWnd?.getPointer(this)) }

fun GetDialogBaseUnits(): Int = proc(procs, 118, "USER32.dll", "GetDialogBaseUnits").toCPointer<CFunction<() -> Int>>()!!()

fun DefDlgProcA(hDlg: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 119, "USER32.dll", "DefDlgProcA").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hDlg), Msg.toInt(), wParam.toLong(), lParam)

fun DefDlgProcA(hDlg: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefDlgProcA(hDlg?.getPointer(this), Msg, wParam, lParam) }

fun DefDlgProcW(hDlg: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 120, "USER32.dll", "DefDlgProcW").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hDlg), Msg.toInt(), wParam.toLong(), lParam)

fun DefDlgProcW(hDlg: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefDlgProcW(hDlg?.getPointer(this), Msg, wParam, lParam) }

fun CallMsgFilterA(lpMsg: CPointer<*>?, nCode: Int): Int = proc(procs, 121, "USER32.dll", "CallMsgFilterA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpMsg), nCode)

fun CallMsgFilterA(lpMsg: CValuesRef<*>?, nCode: Int): Int = memScoped { CallMsgFilterA(lpMsg?.getPointer(this), nCode) }

fun CallMsgFilterW(lpMsg: CPointer<*>?, nCode: Int): Int = proc(procs, 122, "USER32.dll", "CallMsgFilterW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpMsg), nCode)

fun CallMsgFilterW(lpMsg: CValuesRef<*>?, nCode: Int): Int = memScoped { CallMsgFilterW(lpMsg?.getPointer(this), nCode) }

fun CharToOemA(pSrc: CPointer<*>?, pDst: CPointer<*>?): Int = proc(procs, 123, "USER32.dll", "CharToOemA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSrc), address(pDst))

fun CharToOemA(pSrc: CValuesRef<*>?, pDst: CValuesRef<*>?): Int = memScoped { CharToOemA(pSrc?.getPointer(this), pDst?.getPointer(this)) }

fun CharToOemW(pSrc: CPointer<*>?, pDst: CPointer<*>?): Int = proc(procs, 124, "USER32.dll", "CharToOemW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSrc), address(pDst))

fun CharToOemW(pSrc: CValuesRef<*>?, pDst: CValuesRef<*>?): Int = memScoped { CharToOemW(pSrc?.getPointer(this), pDst?.getPointer(this)) }

fun OemToCharA(pSrc: CPointer<*>?, pDst: CPointer<*>?): Int = proc(procs, 125, "USER32.dll", "OemToCharA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSrc), address(pDst))

fun OemToCharA(pSrc: CValuesRef<*>?, pDst: CValuesRef<*>?): Int = memScoped { OemToCharA(pSrc?.getPointer(this), pDst?.getPointer(this)) }

fun OemToCharW(pSrc: CPointer<*>?, pDst: CPointer<*>?): Int = proc(procs, 126, "USER32.dll", "OemToCharW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSrc), address(pDst))

fun OemToCharW(pSrc: CValuesRef<*>?, pDst: CValuesRef<*>?): Int = memScoped { OemToCharW(pSrc?.getPointer(this), pDst?.getPointer(this)) }

fun CharToOemBuffA(lpszSrc: CPointer<*>?, lpszDst: CPointer<*>?, cchDstLength: UInt): Int = proc(procs, 127, "USER32.dll", "CharToOemBuffA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszSrc), address(lpszDst), cchDstLength.toInt())

fun CharToOemBuffA(lpszSrc: CValuesRef<*>?, lpszDst: CValuesRef<*>?, cchDstLength: UInt): Int = memScoped { CharToOemBuffA(lpszSrc?.getPointer(this), lpszDst?.getPointer(this), cchDstLength) }

fun CharToOemBuffW(lpszSrc: CPointer<*>?, lpszDst: CPointer<*>?, cchDstLength: UInt): Int = proc(procs, 128, "USER32.dll", "CharToOemBuffW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszSrc), address(lpszDst), cchDstLength.toInt())

fun CharToOemBuffW(lpszSrc: CValuesRef<*>?, lpszDst: CValuesRef<*>?, cchDstLength: UInt): Int = memScoped { CharToOemBuffW(lpszSrc?.getPointer(this), lpszDst?.getPointer(this), cchDstLength) }

fun OemToCharBuffA(lpszSrc: CPointer<*>?, lpszDst: CPointer<*>?, cchDstLength: UInt): Int = proc(procs, 129, "USER32.dll", "OemToCharBuffA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszSrc), address(lpszDst), cchDstLength.toInt())

fun OemToCharBuffA(lpszSrc: CValuesRef<*>?, lpszDst: CValuesRef<*>?, cchDstLength: UInt): Int = memScoped { OemToCharBuffA(lpszSrc?.getPointer(this), lpszDst?.getPointer(this), cchDstLength) }

fun OemToCharBuffW(lpszSrc: CPointer<*>?, lpszDst: CPointer<*>?, cchDstLength: UInt): Int = proc(procs, 130, "USER32.dll", "OemToCharBuffW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszSrc), address(lpszDst), cchDstLength.toInt())

fun OemToCharBuffW(lpszSrc: CValuesRef<*>?, lpszDst: CValuesRef<*>?, cchDstLength: UInt): Int = memScoped { OemToCharBuffW(lpszSrc?.getPointer(this), lpszDst?.getPointer(this), cchDstLength) }

fun CharUpperA(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 131, "USER32.dll", "CharUpperA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharUpperA(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharUpperA(lpsz?.getPointer(this)) }

fun CharUpperW(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 132, "USER32.dll", "CharUpperW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharUpperW(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharUpperW(lpsz?.getPointer(this)) }

fun CharUpperBuffA(lpsz: CPointer<*>?, cchLength: UInt): UInt = proc(procs, 133, "USER32.dll", "CharUpperBuffA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpsz), cchLength.toInt()).toUInt()

fun CharUpperBuffA(lpsz: CValuesRef<*>?, cchLength: UInt): UInt = memScoped { CharUpperBuffA(lpsz?.getPointer(this), cchLength) }

fun CharUpperBuffW(lpsz: CPointer<*>?, cchLength: UInt): UInt = proc(procs, 134, "USER32.dll", "CharUpperBuffW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpsz), cchLength.toInt()).toUInt()

fun CharUpperBuffW(lpsz: CValuesRef<*>?, cchLength: UInt): UInt = memScoped { CharUpperBuffW(lpsz?.getPointer(this), cchLength) }

fun CharLowerA(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 135, "USER32.dll", "CharLowerA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharLowerA(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharLowerA(lpsz?.getPointer(this)) }

fun CharLowerW(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 136, "USER32.dll", "CharLowerW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharLowerW(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharLowerW(lpsz?.getPointer(this)) }

fun CharLowerBuffA(lpsz: CPointer<*>?, cchLength: UInt): UInt = proc(procs, 137, "USER32.dll", "CharLowerBuffA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpsz), cchLength.toInt()).toUInt()

fun CharLowerBuffA(lpsz: CValuesRef<*>?, cchLength: UInt): UInt = memScoped { CharLowerBuffA(lpsz?.getPointer(this), cchLength) }

fun CharLowerBuffW(lpsz: CPointer<*>?, cchLength: UInt): UInt = proc(procs, 138, "USER32.dll", "CharLowerBuffW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpsz), cchLength.toInt()).toUInt()

fun CharLowerBuffW(lpsz: CValuesRef<*>?, cchLength: UInt): UInt = memScoped { CharLowerBuffW(lpsz?.getPointer(this), cchLength) }

fun CharNextA(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 139, "USER32.dll", "CharNextA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharNextA(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharNextA(lpsz?.getPointer(this)) }

fun CharNextW(lpsz: CPointer<*>?): COpaquePointer? = proc(procs, 140, "USER32.dll", "CharNextW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpsz)).toCPointer<COpaque>()

fun CharNextW(lpsz: CValuesRef<*>?): COpaquePointer? = memScoped { CharNextW(lpsz?.getPointer(this)) }

fun CharPrevA(lpszStart: CPointer<*>?, lpszCurrent: CPointer<*>?): COpaquePointer? = proc(procs, 141, "USER32.dll", "CharPrevA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpszStart), address(lpszCurrent)).toCPointer<COpaque>()

fun CharPrevA(lpszStart: CValuesRef<*>?, lpszCurrent: CValuesRef<*>?): COpaquePointer? = memScoped { CharPrevA(lpszStart?.getPointer(this), lpszCurrent?.getPointer(this)) }

fun CharPrevW(lpszStart: CPointer<*>?, lpszCurrent: CPointer<*>?): COpaquePointer? = proc(procs, 142, "USER32.dll", "CharPrevW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpszStart), address(lpszCurrent)).toCPointer<COpaque>()

fun CharPrevW(lpszStart: CValuesRef<*>?, lpszCurrent: CValuesRef<*>?): COpaquePointer? = memScoped { CharPrevW(lpszStart?.getPointer(this), lpszCurrent?.getPointer(this)) }

fun CharNextExA(CodePage: UShort, lpCurrentChar: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 143, "USER32.dll", "CharNextExA").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(CodePage.toInt(), address(lpCurrentChar), dwFlags.toInt()).toCPointer<COpaque>()

fun CharNextExA(CodePage: UShort, lpCurrentChar: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { CharNextExA(CodePage, lpCurrentChar?.getPointer(this), dwFlags) }

fun CharPrevExA(CodePage: UShort, lpStart: CPointer<*>?, lpCurrentChar: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 144, "USER32.dll", "CharPrevExA").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(CodePage.toInt(), address(lpStart), address(lpCurrentChar), dwFlags.toInt()).toCPointer<COpaque>()

fun CharPrevExA(CodePage: UShort, lpStart: CValuesRef<*>?, lpCurrentChar: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { CharPrevExA(CodePage, lpStart?.getPointer(this), lpCurrentChar?.getPointer(this), dwFlags) }

fun IsCharAlphaA(ch: Byte): Int = proc(procs, 145, "USER32.dll", "IsCharAlphaA").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharAlphaW(ch: UShort): Int = proc(procs, 146, "USER32.dll", "IsCharAlphaW").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharAlphaNumericA(ch: Byte): Int = proc(procs, 147, "USER32.dll", "IsCharAlphaNumericA").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharAlphaNumericW(ch: UShort): Int = proc(procs, 148, "USER32.dll", "IsCharAlphaNumericW").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharUpperA(ch: Byte): Int = proc(procs, 149, "USER32.dll", "IsCharUpperA").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharUpperW(ch: UShort): Int = proc(procs, 150, "USER32.dll", "IsCharUpperW").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharLowerA(ch: Byte): Int = proc(procs, 151, "USER32.dll", "IsCharLowerA").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun IsCharLowerW(ch: UShort): Int = proc(procs, 152, "USER32.dll", "IsCharLowerW").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt())

fun ReportWindowContentInertia(hWnd: CPointer<*>?, bStartInertia: Int): Int = proc(procs, 153, "USER32.dll", "ReportWindowContentInertia").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), bStartInertia)

fun ReportWindowContentInertia(hWnd: CValuesRef<*>?, bStartInertia: Int): Int = memScoped { ReportWindowContentInertia(hWnd?.getPointer(this), bStartInertia) }

fun GetInputState(): Int = proc(procs, 154, "USER32.dll", "GetInputState").toCPointer<CFunction<() -> Int>>()!!()

fun GetQueueStatus(flags: UInt): UInt = proc(procs, 155, "USER32.dll", "GetQueueStatus").toCPointer<CFunction<(Int) -> Int>>()!!(flags.toInt()).toUInt()

fun MsgWaitForMultipleObjects(nCount: UInt, pHandles: CPointer<*>?, fWaitAll: Int, dwMilliseconds: UInt, dwWakeMask: UInt): UInt = proc(procs, 156, "USER32.dll", "MsgWaitForMultipleObjects").toCPointer<CFunction<(Int, Long, Int, Int, Int) -> Int>>()!!(nCount.toInt(), address(pHandles), fWaitAll, dwMilliseconds.toInt(), dwWakeMask.toInt()).toUInt()

fun MsgWaitForMultipleObjects(nCount: UInt, pHandles: CValuesRef<*>?, fWaitAll: Int, dwMilliseconds: UInt, dwWakeMask: UInt): UInt = memScoped { MsgWaitForMultipleObjects(nCount, pHandles?.getPointer(this), fWaitAll, dwMilliseconds, dwWakeMask) }

fun MsgWaitForMultipleObjectsEx(nCount: UInt, pHandles: CPointer<*>?, dwMilliseconds: UInt, dwWakeMask: UInt, dwFlags: UInt): UInt = proc(procs, 157, "USER32.dll", "MsgWaitForMultipleObjectsEx").toCPointer<CFunction<(Int, Long, Int, Int, Int) -> Int>>()!!(nCount.toInt(), address(pHandles), dwMilliseconds.toInt(), dwWakeMask.toInt(), dwFlags.toInt()).toUInt()

fun MsgWaitForMultipleObjectsEx(nCount: UInt, pHandles: CValuesRef<*>?, dwMilliseconds: UInt, dwWakeMask: UInt, dwFlags: UInt): UInt = memScoped { MsgWaitForMultipleObjectsEx(nCount, pHandles?.getPointer(this), dwMilliseconds, dwWakeMask, dwFlags) }

fun SetTimer(hWnd: CPointer<*>?, nIDEvent: ULong, uElapse: UInt, lpTimerFunc: CPointer<*>?): ULong = proc(procs, 158, "USER32.dll", "SetTimer").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(hWnd), nIDEvent.toLong(), uElapse.toInt(), address(lpTimerFunc)).toULong()

fun SetTimer(hWnd: CValuesRef<*>?, nIDEvent: ULong, uElapse: UInt, lpTimerFunc: CValuesRef<*>?): ULong = memScoped { SetTimer(hWnd?.getPointer(this), nIDEvent, uElapse, lpTimerFunc?.getPointer(this)) }

fun SetCoalescableTimer(hWnd: CPointer<*>?, nIDEvent: ULong, uElapse: UInt, lpTimerFunc: CPointer<*>?, uToleranceDelay: UInt): ULong = proc(procs, 159, "USER32.dll", "SetCoalescableTimer").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Long>>()!!(address(hWnd), nIDEvent.toLong(), uElapse.toInt(), address(lpTimerFunc), uToleranceDelay.toInt()).toULong()

fun SetCoalescableTimer(hWnd: CValuesRef<*>?, nIDEvent: ULong, uElapse: UInt, lpTimerFunc: CValuesRef<*>?, uToleranceDelay: UInt): ULong = memScoped { SetCoalescableTimer(hWnd?.getPointer(this), nIDEvent, uElapse, lpTimerFunc?.getPointer(this), uToleranceDelay) }

fun KillTimer(hWnd: CPointer<*>?, uIDEvent: ULong): Int = proc(procs, 160, "USER32.dll", "KillTimer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), uIDEvent.toLong())

fun KillTimer(hWnd: CValuesRef<*>?, uIDEvent: ULong): Int = memScoped { KillTimer(hWnd?.getPointer(this), uIDEvent) }

fun IsWindowUnicode(hWnd: CPointer<*>?): Int = proc(procs, 161, "USER32.dll", "IsWindowUnicode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsWindowUnicode(hWnd: CValuesRef<*>?): Int = memScoped { IsWindowUnicode(hWnd?.getPointer(this)) }

fun LoadAcceleratorsA(hInstance: CPointer<*>?, lpTableName: CPointer<*>?): COpaquePointer? = proc(procs, 162, "USER32.dll", "LoadAcceleratorsA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpTableName)).toCPointer<COpaque>()

fun LoadAcceleratorsA(hInstance: CValuesRef<*>?, lpTableName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadAcceleratorsA(hInstance?.getPointer(this), lpTableName?.getPointer(this)) }

fun LoadAcceleratorsW(hInstance: CPointer<*>?, lpTableName: CPointer<*>?): COpaquePointer? = proc(procs, 163, "USER32.dll", "LoadAcceleratorsW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpTableName)).toCPointer<COpaque>()

fun LoadAcceleratorsW(hInstance: CValuesRef<*>?, lpTableName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadAcceleratorsW(hInstance?.getPointer(this), lpTableName?.getPointer(this)) }

fun CreateAcceleratorTableA(paccel: CPointer<*>?, cAccel: Int): COpaquePointer? = proc(procs, 164, "USER32.dll", "CreateAcceleratorTableA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(paccel), cAccel).toCPointer<COpaque>()

fun CreateAcceleratorTableA(paccel: CValuesRef<*>?, cAccel: Int): COpaquePointer? = memScoped { CreateAcceleratorTableA(paccel?.getPointer(this), cAccel) }

fun CreateAcceleratorTableW(paccel: CPointer<*>?, cAccel: Int): COpaquePointer? = proc(procs, 165, "USER32.dll", "CreateAcceleratorTableW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(paccel), cAccel).toCPointer<COpaque>()

fun CreateAcceleratorTableW(paccel: CValuesRef<*>?, cAccel: Int): COpaquePointer? = memScoped { CreateAcceleratorTableW(paccel?.getPointer(this), cAccel) }

fun DestroyAcceleratorTable(hAccel: CPointer<*>?): Int = proc(procs, 166, "USER32.dll", "DestroyAcceleratorTable").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAccel))

fun DestroyAcceleratorTable(hAccel: CValuesRef<*>?): Int = memScoped { DestroyAcceleratorTable(hAccel?.getPointer(this)) }

fun CopyAcceleratorTableA(hAccelSrc: CPointer<*>?, lpAccelDst: CPointer<*>?, cAccelEntries: Int): Int = proc(procs, 167, "USER32.dll", "CopyAcceleratorTableA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hAccelSrc), address(lpAccelDst), cAccelEntries)

fun CopyAcceleratorTableA(hAccelSrc: CValuesRef<*>?, lpAccelDst: CValuesRef<*>?, cAccelEntries: Int): Int = memScoped { CopyAcceleratorTableA(hAccelSrc?.getPointer(this), lpAccelDst?.getPointer(this), cAccelEntries) }

fun CopyAcceleratorTableW(hAccelSrc: CPointer<*>?, lpAccelDst: CPointer<*>?, cAccelEntries: Int): Int = proc(procs, 168, "USER32.dll", "CopyAcceleratorTableW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hAccelSrc), address(lpAccelDst), cAccelEntries)

fun CopyAcceleratorTableW(hAccelSrc: CValuesRef<*>?, lpAccelDst: CValuesRef<*>?, cAccelEntries: Int): Int = memScoped { CopyAcceleratorTableW(hAccelSrc?.getPointer(this), lpAccelDst?.getPointer(this), cAccelEntries) }

fun TranslateAcceleratorA(hWnd: CPointer<*>?, hAccTable: CPointer<*>?, lpMsg: CPointer<*>?): Int = proc(procs, 169, "USER32.dll", "TranslateAcceleratorA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(hAccTable), address(lpMsg))

fun TranslateAcceleratorA(hWnd: CValuesRef<*>?, hAccTable: CValuesRef<*>?, lpMsg: CValuesRef<*>?): Int = memScoped { TranslateAcceleratorA(hWnd?.getPointer(this), hAccTable?.getPointer(this), lpMsg?.getPointer(this)) }

fun TranslateAcceleratorW(hWnd: CPointer<*>?, hAccTable: CPointer<*>?, lpMsg: CPointer<*>?): Int = proc(procs, 170, "USER32.dll", "TranslateAcceleratorW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(hAccTable), address(lpMsg))

fun TranslateAcceleratorW(hWnd: CValuesRef<*>?, hAccTable: CValuesRef<*>?, lpMsg: CValuesRef<*>?): Int = memScoped { TranslateAcceleratorW(hWnd?.getPointer(this), hAccTable?.getPointer(this), lpMsg?.getPointer(this)) }

fun GetSystemMetrics(nIndex: Int): Int = proc(procs, 171, "USER32.dll", "GetSystemMetrics").toCPointer<CFunction<(Int) -> Int>>()!!(nIndex)

fun LoadMenuA(hInstance: CPointer<*>?, lpMenuName: CPointer<*>?): COpaquePointer? = proc(procs, 172, "USER32.dll", "LoadMenuA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpMenuName)).toCPointer<COpaque>()

fun LoadMenuA(hInstance: CValuesRef<*>?, lpMenuName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadMenuA(hInstance?.getPointer(this), lpMenuName?.getPointer(this)) }

fun LoadMenuW(hInstance: CPointer<*>?, lpMenuName: CPointer<*>?): COpaquePointer? = proc(procs, 173, "USER32.dll", "LoadMenuW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpMenuName)).toCPointer<COpaque>()

fun LoadMenuW(hInstance: CValuesRef<*>?, lpMenuName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadMenuW(hInstance?.getPointer(this), lpMenuName?.getPointer(this)) }

fun LoadMenuIndirectA(lpMenuTemplate: CPointer<*>?): COpaquePointer? = proc(procs, 174, "USER32.dll", "LoadMenuIndirectA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpMenuTemplate)).toCPointer<COpaque>()

fun LoadMenuIndirectA(lpMenuTemplate: CValuesRef<*>?): COpaquePointer? = memScoped { LoadMenuIndirectA(lpMenuTemplate?.getPointer(this)) }

fun LoadMenuIndirectW(lpMenuTemplate: CPointer<*>?): COpaquePointer? = proc(procs, 175, "USER32.dll", "LoadMenuIndirectW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpMenuTemplate)).toCPointer<COpaque>()

fun LoadMenuIndirectW(lpMenuTemplate: CValuesRef<*>?): COpaquePointer? = memScoped { LoadMenuIndirectW(lpMenuTemplate?.getPointer(this)) }

fun GetMenu(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 176, "USER32.dll", "GetMenu").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetMenu(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetMenu(hWnd?.getPointer(this)) }

fun SetMenu(hWnd: CPointer<*>?, hMenu: CPointer<*>?): Int = proc(procs, 177, "USER32.dll", "SetMenu").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(hMenu))

fun SetMenu(hWnd: CValuesRef<*>?, hMenu: CValuesRef<*>?): Int = memScoped { SetMenu(hWnd?.getPointer(this), hMenu?.getPointer(this)) }

fun ChangeMenuA(hMenu: CPointer<*>?, cmd: UInt, lpszNewItem: CPointer<*>?, cmdInsert: UInt, flags: UInt): Int = proc(procs, 178, "USER32.dll", "ChangeMenuA").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hMenu), cmd.toInt(), address(lpszNewItem), cmdInsert.toInt(), flags.toInt())

fun ChangeMenuA(hMenu: CValuesRef<*>?, cmd: UInt, lpszNewItem: CValuesRef<*>?, cmdInsert: UInt, flags: UInt): Int = memScoped { ChangeMenuA(hMenu?.getPointer(this), cmd, lpszNewItem?.getPointer(this), cmdInsert, flags) }

fun ChangeMenuW(hMenu: CPointer<*>?, cmd: UInt, lpszNewItem: CPointer<*>?, cmdInsert: UInt, flags: UInt): Int = proc(procs, 179, "USER32.dll", "ChangeMenuW").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hMenu), cmd.toInt(), address(lpszNewItem), cmdInsert.toInt(), flags.toInt())

fun ChangeMenuW(hMenu: CValuesRef<*>?, cmd: UInt, lpszNewItem: CValuesRef<*>?, cmdInsert: UInt, flags: UInt): Int = memScoped { ChangeMenuW(hMenu?.getPointer(this), cmd, lpszNewItem?.getPointer(this), cmdInsert, flags) }

fun HiliteMenuItem(hWnd: CPointer<*>?, hMenu: CPointer<*>?, uIDHiliteItem: UInt, uHilite: UInt): Int = proc(procs, 180, "USER32.dll", "HiliteMenuItem").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hWnd), address(hMenu), uIDHiliteItem.toInt(), uHilite.toInt())

fun HiliteMenuItem(hWnd: CValuesRef<*>?, hMenu: CValuesRef<*>?, uIDHiliteItem: UInt, uHilite: UInt): Int = memScoped { HiliteMenuItem(hWnd?.getPointer(this), hMenu?.getPointer(this), uIDHiliteItem, uHilite) }

fun GetMenuStringA(hMenu: CPointer<*>?, uIDItem: UInt, lpString: CPointer<*>?, cchMax: Int, flags: UInt): Int = proc(procs, 181, "USER32.dll", "GetMenuStringA").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hMenu), uIDItem.toInt(), address(lpString), cchMax, flags.toInt())

fun GetMenuStringA(hMenu: CValuesRef<*>?, uIDItem: UInt, lpString: CValuesRef<*>?, cchMax: Int, flags: UInt): Int = memScoped { GetMenuStringA(hMenu?.getPointer(this), uIDItem, lpString?.getPointer(this), cchMax, flags) }

fun GetMenuStringW(hMenu: CPointer<*>?, uIDItem: UInt, lpString: CPointer<*>?, cchMax: Int, flags: UInt): Int = proc(procs, 182, "USER32.dll", "GetMenuStringW").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hMenu), uIDItem.toInt(), address(lpString), cchMax, flags.toInt())

fun GetMenuStringW(hMenu: CValuesRef<*>?, uIDItem: UInt, lpString: CValuesRef<*>?, cchMax: Int, flags: UInt): Int = memScoped { GetMenuStringW(hMenu?.getPointer(this), uIDItem, lpString?.getPointer(this), cchMax, flags) }

fun GetMenuState(hMenu: CPointer<*>?, uId: UInt, uFlags: UInt): UInt = proc(procs, 183, "USER32.dll", "GetMenuState").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uId.toInt(), uFlags.toInt()).toUInt()

fun GetMenuState(hMenu: CValuesRef<*>?, uId: UInt, uFlags: UInt): UInt = memScoped { GetMenuState(hMenu?.getPointer(this), uId, uFlags) }

fun DrawMenuBar(hWnd: CPointer<*>?): Int = proc(procs, 184, "USER32.dll", "DrawMenuBar").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun DrawMenuBar(hWnd: CValuesRef<*>?): Int = memScoped { DrawMenuBar(hWnd?.getPointer(this)) }

fun GetSystemMenu(hWnd: CPointer<*>?, bRevert: Int): COpaquePointer? = proc(procs, 185, "USER32.dll", "GetSystemMenu").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), bRevert).toCPointer<COpaque>()

fun GetSystemMenu(hWnd: CValuesRef<*>?, bRevert: Int): COpaquePointer? = memScoped { GetSystemMenu(hWnd?.getPointer(this), bRevert) }

fun CreateMenu(): COpaquePointer? = proc(procs, 186, "USER32.dll", "CreateMenu").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun CreatePopupMenu(): COpaquePointer? = proc(procs, 187, "USER32.dll", "CreatePopupMenu").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun DestroyMenu(hMenu: CPointer<*>?): Int = proc(procs, 188, "USER32.dll", "DestroyMenu").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMenu))

fun DestroyMenu(hMenu: CValuesRef<*>?): Int = memScoped { DestroyMenu(hMenu?.getPointer(this)) }

fun CheckMenuItem(hMenu: CPointer<*>?, uIDCheckItem: UInt, uCheck: UInt): UInt = proc(procs, 189, "USER32.dll", "CheckMenuItem").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uIDCheckItem.toInt(), uCheck.toInt()).toUInt()

fun CheckMenuItem(hMenu: CValuesRef<*>?, uIDCheckItem: UInt, uCheck: UInt): UInt = memScoped { CheckMenuItem(hMenu?.getPointer(this), uIDCheckItem, uCheck) }

fun EnableMenuItem(hMenu: CPointer<*>?, uIDEnableItem: UInt, uEnable: UInt): Int = proc(procs, 190, "USER32.dll", "EnableMenuItem").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uIDEnableItem.toInt(), uEnable.toInt())

fun EnableMenuItem(hMenu: CValuesRef<*>?, uIDEnableItem: UInt, uEnable: UInt): Int = memScoped { EnableMenuItem(hMenu?.getPointer(this), uIDEnableItem, uEnable) }

fun GetSubMenu(hMenu: CPointer<*>?, nPos: Int): COpaquePointer? = proc(procs, 191, "USER32.dll", "GetSubMenu").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hMenu), nPos).toCPointer<COpaque>()

fun GetSubMenu(hMenu: CValuesRef<*>?, nPos: Int): COpaquePointer? = memScoped { GetSubMenu(hMenu?.getPointer(this), nPos) }

fun GetMenuItemID(hMenu: CPointer<*>?, nPos: Int): UInt = proc(procs, 192, "USER32.dll", "GetMenuItemID").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMenu), nPos).toUInt()

fun GetMenuItemID(hMenu: CValuesRef<*>?, nPos: Int): UInt = memScoped { GetMenuItemID(hMenu?.getPointer(this), nPos) }

fun GetMenuItemCount(hMenu: CPointer<*>?): Int = proc(procs, 193, "USER32.dll", "GetMenuItemCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMenu))

fun GetMenuItemCount(hMenu: CValuesRef<*>?): Int = memScoped { GetMenuItemCount(hMenu?.getPointer(this)) }

fun InsertMenuA(hMenu: CPointer<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 194, "USER32.dll", "InsertMenuA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hMenu), uPosition.toInt(), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun InsertMenuA(hMenu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { InsertMenuA(hMenu?.getPointer(this), uPosition, uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun InsertMenuW(hMenu: CPointer<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 195, "USER32.dll", "InsertMenuW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hMenu), uPosition.toInt(), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun InsertMenuW(hMenu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { InsertMenuW(hMenu?.getPointer(this), uPosition, uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun AppendMenuA(hMenu: CPointer<*>?, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 196, "USER32.dll", "AppendMenuA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hMenu), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun AppendMenuA(hMenu: CValuesRef<*>?, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { AppendMenuA(hMenu?.getPointer(this), uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun AppendMenuW(hMenu: CPointer<*>?, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 197, "USER32.dll", "AppendMenuW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hMenu), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun AppendMenuW(hMenu: CValuesRef<*>?, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { AppendMenuW(hMenu?.getPointer(this), uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun ModifyMenuA(hMnu: CPointer<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 198, "USER32.dll", "ModifyMenuA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hMnu), uPosition.toInt(), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun ModifyMenuA(hMnu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { ModifyMenuA(hMnu?.getPointer(this), uPosition, uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun ModifyMenuW(hMnu: CPointer<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CPointer<*>?): Int = proc(procs, 199, "USER32.dll", "ModifyMenuW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hMnu), uPosition.toInt(), uFlags.toInt(), uIDNewItem.toLong(), address(lpNewItem))

fun ModifyMenuW(hMnu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt, uIDNewItem: ULong, lpNewItem: CValuesRef<*>?): Int = memScoped { ModifyMenuW(hMnu?.getPointer(this), uPosition, uFlags, uIDNewItem, lpNewItem?.getPointer(this)) }

fun RemoveMenu(hMenu: CPointer<*>?, uPosition: UInt, uFlags: UInt): Int = proc(procs, 200, "USER32.dll", "RemoveMenu").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uPosition.toInt(), uFlags.toInt())

fun RemoveMenu(hMenu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt): Int = memScoped { RemoveMenu(hMenu?.getPointer(this), uPosition, uFlags) }

fun DeleteMenu(hMenu: CPointer<*>?, uPosition: UInt, uFlags: UInt): Int = proc(procs, 201, "USER32.dll", "DeleteMenu").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uPosition.toInt(), uFlags.toInt())

fun DeleteMenu(hMenu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt): Int = memScoped { DeleteMenu(hMenu?.getPointer(this), uPosition, uFlags) }

fun SetMenuItemBitmaps(hMenu: CPointer<*>?, uPosition: UInt, uFlags: UInt, hBitmapUnchecked: CPointer<*>?, hBitmapChecked: CPointer<*>?): Int = proc(procs, 202, "USER32.dll", "SetMenuItemBitmaps").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hMenu), uPosition.toInt(), uFlags.toInt(), address(hBitmapUnchecked), address(hBitmapChecked))

fun SetMenuItemBitmaps(hMenu: CValuesRef<*>?, uPosition: UInt, uFlags: UInt, hBitmapUnchecked: CValuesRef<*>?, hBitmapChecked: CValuesRef<*>?): Int = memScoped { SetMenuItemBitmaps(hMenu?.getPointer(this), uPosition, uFlags, hBitmapUnchecked?.getPointer(this), hBitmapChecked?.getPointer(this)) }

fun GetMenuCheckMarkDimensions(): Int = proc(procs, 203, "USER32.dll", "GetMenuCheckMarkDimensions").toCPointer<CFunction<() -> Int>>()!!()

fun TrackPopupMenu(hMenu: CPointer<*>?, uFlags: UInt, x: Int, y: Int, nReserved: Int, hWnd: CPointer<*>?, prcRect: CPointer<*>?): Int = proc(procs, 204, "USER32.dll", "TrackPopupMenu").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hMenu), uFlags.toInt(), x, y, nReserved, address(hWnd), address(prcRect))

fun TrackPopupMenu(hMenu: CValuesRef<*>?, uFlags: UInt, x: Int, y: Int, nReserved: Int, hWnd: CValuesRef<*>?, prcRect: CValuesRef<*>?): Int = memScoped { TrackPopupMenu(hMenu?.getPointer(this), uFlags, x, y, nReserved, hWnd?.getPointer(this), prcRect?.getPointer(this)) }

fun TrackPopupMenuEx(hMenu: CPointer<*>?, uFlags: UInt, x: Int, y: Int, hwnd: CPointer<*>?, lptpm: CPointer<*>?): Int = proc(procs, 205, "USER32.dll", "TrackPopupMenuEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hMenu), uFlags.toInt(), x, y, address(hwnd), address(lptpm))

fun TrackPopupMenuEx(hMenu: CValuesRef<*>?, uFlags: UInt, x: Int, y: Int, hwnd: CValuesRef<*>?, lptpm: CValuesRef<*>?): Int = memScoped { TrackPopupMenuEx(hMenu?.getPointer(this), uFlags, x, y, hwnd?.getPointer(this), lptpm?.getPointer(this)) }

fun CalculatePopupWindowPosition(anchorPoint: CPointer<*>?, windowSize: CPointer<*>?, flags: UInt, excludeRect: CPointer<*>?, popupWindowPosition: CPointer<*>?): Int = proc(procs, 206, "USER32.dll", "CalculatePopupWindowPosition").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(anchorPoint), address(windowSize), flags.toInt(), address(excludeRect), address(popupWindowPosition))

fun CalculatePopupWindowPosition(anchorPoint: CValuesRef<*>?, windowSize: CValuesRef<*>?, flags: UInt, excludeRect: CValuesRef<*>?, popupWindowPosition: CValuesRef<*>?): Int = memScoped { CalculatePopupWindowPosition(anchorPoint?.getPointer(this), windowSize?.getPointer(this), flags, excludeRect?.getPointer(this), popupWindowPosition?.getPointer(this)) }

fun GetMenuInfo(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 207, "USER32.dll", "GetMenuInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun GetMenuInfo(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { GetMenuInfo(param0?.getPointer(this), param1?.getPointer(this)) }

fun SetMenuInfo(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 208, "USER32.dll", "SetMenuInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun SetMenuInfo(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { SetMenuInfo(param0?.getPointer(this), param1?.getPointer(this)) }

fun EndMenu(): Int = proc(procs, 209, "USER32.dll", "EndMenu").toCPointer<CFunction<() -> Int>>()!!()

fun InsertMenuItemA(hmenu: CPointer<*>?, item: UInt, fByPosition: Int, lpmi: CPointer<*>?): Int = proc(procs, 210, "USER32.dll", "InsertMenuItemA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPosition, address(lpmi))

fun InsertMenuItemA(hmenu: CValuesRef<*>?, item: UInt, fByPosition: Int, lpmi: CValuesRef<*>?): Int = memScoped { InsertMenuItemA(hmenu?.getPointer(this), item, fByPosition, lpmi?.getPointer(this)) }

fun InsertMenuItemW(hmenu: CPointer<*>?, item: UInt, fByPosition: Int, lpmi: CPointer<*>?): Int = proc(procs, 211, "USER32.dll", "InsertMenuItemW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPosition, address(lpmi))

fun InsertMenuItemW(hmenu: CValuesRef<*>?, item: UInt, fByPosition: Int, lpmi: CValuesRef<*>?): Int = memScoped { InsertMenuItemW(hmenu?.getPointer(this), item, fByPosition, lpmi?.getPointer(this)) }

fun GetMenuItemInfoA(hmenu: CPointer<*>?, item: UInt, fByPosition: Int, lpmii: CPointer<*>?): Int = proc(procs, 212, "USER32.dll", "GetMenuItemInfoA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPosition, address(lpmii))

fun GetMenuItemInfoA(hmenu: CValuesRef<*>?, item: UInt, fByPosition: Int, lpmii: CValuesRef<*>?): Int = memScoped { GetMenuItemInfoA(hmenu?.getPointer(this), item, fByPosition, lpmii?.getPointer(this)) }

fun GetMenuItemInfoW(hmenu: CPointer<*>?, item: UInt, fByPosition: Int, lpmii: CPointer<*>?): Int = proc(procs, 213, "USER32.dll", "GetMenuItemInfoW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPosition, address(lpmii))

fun GetMenuItemInfoW(hmenu: CValuesRef<*>?, item: UInt, fByPosition: Int, lpmii: CValuesRef<*>?): Int = memScoped { GetMenuItemInfoW(hmenu?.getPointer(this), item, fByPosition, lpmii?.getPointer(this)) }

fun SetMenuItemInfoA(hmenu: CPointer<*>?, item: UInt, fByPositon: Int, lpmii: CPointer<*>?): Int = proc(procs, 214, "USER32.dll", "SetMenuItemInfoA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPositon, address(lpmii))

fun SetMenuItemInfoA(hmenu: CValuesRef<*>?, item: UInt, fByPositon: Int, lpmii: CValuesRef<*>?): Int = memScoped { SetMenuItemInfoA(hmenu?.getPointer(this), item, fByPositon, lpmii?.getPointer(this)) }

fun SetMenuItemInfoW(hmenu: CPointer<*>?, item: UInt, fByPositon: Int, lpmii: CPointer<*>?): Int = proc(procs, 215, "USER32.dll", "SetMenuItemInfoW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hmenu), item.toInt(), fByPositon, address(lpmii))

fun SetMenuItemInfoW(hmenu: CValuesRef<*>?, item: UInt, fByPositon: Int, lpmii: CValuesRef<*>?): Int = memScoped { SetMenuItemInfoW(hmenu?.getPointer(this), item, fByPositon, lpmii?.getPointer(this)) }

fun GetMenuDefaultItem(hMenu: CPointer<*>?, fByPos: UInt, gmdiFlags: UInt): UInt = proc(procs, 216, "USER32.dll", "GetMenuDefaultItem").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), fByPos.toInt(), gmdiFlags.toInt()).toUInt()

fun GetMenuDefaultItem(hMenu: CValuesRef<*>?, fByPos: UInt, gmdiFlags: UInt): UInt = memScoped { GetMenuDefaultItem(hMenu?.getPointer(this), fByPos, gmdiFlags) }

fun SetMenuDefaultItem(hMenu: CPointer<*>?, uItem: UInt, fByPos: UInt): Int = proc(procs, 217, "USER32.dll", "SetMenuDefaultItem").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMenu), uItem.toInt(), fByPos.toInt())

fun SetMenuDefaultItem(hMenu: CValuesRef<*>?, uItem: UInt, fByPos: UInt): Int = memScoped { SetMenuDefaultItem(hMenu?.getPointer(this), uItem, fByPos) }

fun GetMenuItemRect(hWnd: CPointer<*>?, hMenu: CPointer<*>?, uItem: UInt, lprcItem: CPointer<*>?): Int = proc(procs, 218, "USER32.dll", "GetMenuItemRect").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hWnd), address(hMenu), uItem.toInt(), address(lprcItem))

fun GetMenuItemRect(hWnd: CValuesRef<*>?, hMenu: CValuesRef<*>?, uItem: UInt, lprcItem: CValuesRef<*>?): Int = memScoped { GetMenuItemRect(hWnd?.getPointer(this), hMenu?.getPointer(this), uItem, lprcItem?.getPointer(this)) }

fun MenuItemFromPoint(hWnd: CPointer<*>?, hMenu: CPointer<*>?, ptScreen: CValue<platform.windows.POINT>): Int = memScoped { proc(procs, 219, "USER32.dll", "MenuItemFromPoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(hMenu), byValue(ptScreen.getPointer(this), sizeOf<platform.windows.POINT>())) }

fun MenuItemFromPoint(hWnd: CValuesRef<*>?, hMenu: CValuesRef<*>?, ptScreen: CValue<platform.windows.POINT>): Int = memScoped { MenuItemFromPoint(hWnd?.getPointer(this), hMenu?.getPointer(this), ptScreen) }

fun DragObject(hwndParent: CPointer<*>?, hwndFrom: CPointer<*>?, fmt: UInt, data: ULong, hcur: CPointer<*>?): UInt = proc(procs, 220, "USER32.dll", "DragObject").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hwndParent), address(hwndFrom), fmt.toInt(), data.toLong(), address(hcur)).toUInt()

fun DragObject(hwndParent: CValuesRef<*>?, hwndFrom: CValuesRef<*>?, fmt: UInt, data: ULong, hcur: CValuesRef<*>?): UInt = memScoped { DragObject(hwndParent?.getPointer(this), hwndFrom?.getPointer(this), fmt, data, hcur?.getPointer(this)) }

fun DrawIcon(hDC: CPointer<*>?, X: Int, Y: Int, hIcon: CPointer<*>?): Int = proc(procs, 221, "USER32.dll", "DrawIcon").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hDC), X, Y, address(hIcon))

fun DrawIcon(hDC: CValuesRef<*>?, X: Int, Y: Int, hIcon: CValuesRef<*>?): Int = memScoped { DrawIcon(hDC?.getPointer(this), X, Y, hIcon?.getPointer(this)) }

fun GetForegroundWindow(): COpaquePointer? = proc(procs, 222, "USER32.dll", "GetForegroundWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SwitchToThisWindow(hwnd: CPointer<*>?, fUnknown: Int): Unit = proc(procs, 223, "USER32.dll", "SwitchToThisWindow").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(hwnd), fUnknown)

fun SwitchToThisWindow(hwnd: CValuesRef<*>?, fUnknown: Int): Unit = memScoped { SwitchToThisWindow(hwnd?.getPointer(this), fUnknown) }

fun SetForegroundWindow(hWnd: CPointer<*>?): Int = proc(procs, 224, "USER32.dll", "SetForegroundWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun SetForegroundWindow(hWnd: CValuesRef<*>?): Int = memScoped { SetForegroundWindow(hWnd?.getPointer(this)) }

fun AllowSetForegroundWindow(dwProcessId: UInt): Int = proc(procs, 225, "USER32.dll", "AllowSetForegroundWindow").toCPointer<CFunction<(Int) -> Int>>()!!(dwProcessId.toInt())

fun LockSetForegroundWindow(uLockCode: UInt): Int = proc(procs, 226, "USER32.dll", "LockSetForegroundWindow").toCPointer<CFunction<(Int) -> Int>>()!!(uLockCode.toInt())

fun ScrollWindow(hWnd: CPointer<*>?, XAmount: Int, YAmount: Int, lpRect: CPointer<*>?, lpClipRect: CPointer<*>?): Int = proc(procs, 227, "USER32.dll", "ScrollWindow").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hWnd), XAmount, YAmount, address(lpRect), address(lpClipRect))

fun ScrollWindow(hWnd: CValuesRef<*>?, XAmount: Int, YAmount: Int, lpRect: CValuesRef<*>?, lpClipRect: CValuesRef<*>?): Int = memScoped { ScrollWindow(hWnd?.getPointer(this), XAmount, YAmount, lpRect?.getPointer(this), lpClipRect?.getPointer(this)) }

fun ScrollDC(hDC: CPointer<*>?, dx: Int, dy: Int, lprcScroll: CPointer<*>?, lprcClip: CPointer<*>?, hrgnUpdate: CPointer<*>?, lprcUpdate: CPointer<*>?): Int = proc(procs, 228, "USER32.dll", "ScrollDC").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(hDC), dx, dy, address(lprcScroll), address(lprcClip), address(hrgnUpdate), address(lprcUpdate))

fun ScrollDC(hDC: CValuesRef<*>?, dx: Int, dy: Int, lprcScroll: CValuesRef<*>?, lprcClip: CValuesRef<*>?, hrgnUpdate: CValuesRef<*>?, lprcUpdate: CValuesRef<*>?): Int = memScoped { ScrollDC(hDC?.getPointer(this), dx, dy, lprcScroll?.getPointer(this), lprcClip?.getPointer(this), hrgnUpdate?.getPointer(this), lprcUpdate?.getPointer(this)) }

fun ScrollWindowEx(hWnd: CPointer<*>?, dx: Int, dy: Int, prcScroll: CPointer<*>?, prcClip: CPointer<*>?, hrgnUpdate: CPointer<*>?, prcUpdate: CPointer<*>?, flags: UInt): Int = proc(procs, 229, "USER32.dll", "ScrollWindowEx").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), dx, dy, address(prcScroll), address(prcClip), address(hrgnUpdate), address(prcUpdate), flags.toInt())

fun ScrollWindowEx(hWnd: CValuesRef<*>?, dx: Int, dy: Int, prcScroll: CValuesRef<*>?, prcClip: CValuesRef<*>?, hrgnUpdate: CValuesRef<*>?, prcUpdate: CValuesRef<*>?, flags: UInt): Int = memScoped { ScrollWindowEx(hWnd?.getPointer(this), dx, dy, prcScroll?.getPointer(this), prcClip?.getPointer(this), hrgnUpdate?.getPointer(this), prcUpdate?.getPointer(this), flags) }

fun GetScrollPos(hWnd: CPointer<*>?, nBar: Int): Int = proc(procs, 230, "USER32.dll", "GetScrollPos").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nBar)

fun GetScrollPos(hWnd: CValuesRef<*>?, nBar: Int): Int = memScoped { GetScrollPos(hWnd?.getPointer(this), nBar) }

fun GetScrollRange(hWnd: CPointer<*>?, nBar: Int, lpMinPos: CPointer<*>?, lpMaxPos: CPointer<*>?): Int = proc(procs, 231, "USER32.dll", "GetScrollRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWnd), nBar, address(lpMinPos), address(lpMaxPos))

fun GetScrollRange(hWnd: CValuesRef<*>?, nBar: Int, lpMinPos: CValuesRef<*>?, lpMaxPos: CValuesRef<*>?): Int = memScoped { GetScrollRange(hWnd?.getPointer(this), nBar, lpMinPos?.getPointer(this), lpMaxPos?.getPointer(this)) }

fun SetPropA(hWnd: CPointer<*>?, lpString: CPointer<*>?, hData: CPointer<*>?): Int = proc(procs, 232, "USER32.dll", "SetPropA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(lpString), address(hData))

fun SetPropA(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?, hData: CValuesRef<*>?): Int = memScoped { SetPropA(hWnd?.getPointer(this), lpString?.getPointer(this), hData?.getPointer(this)) }

fun SetPropW(hWnd: CPointer<*>?, lpString: CPointer<*>?, hData: CPointer<*>?): Int = proc(procs, 233, "USER32.dll", "SetPropW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(lpString), address(hData))

fun SetPropW(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?, hData: CValuesRef<*>?): Int = memScoped { SetPropW(hWnd?.getPointer(this), lpString?.getPointer(this), hData?.getPointer(this)) }

fun GetPropA(hWnd: CPointer<*>?, lpString: CPointer<*>?): COpaquePointer? = proc(procs, 234, "USER32.dll", "GetPropA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWnd), address(lpString)).toCPointer<COpaque>()

fun GetPropA(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): COpaquePointer? = memScoped { GetPropA(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun GetPropW(hWnd: CPointer<*>?, lpString: CPointer<*>?): COpaquePointer? = proc(procs, 235, "USER32.dll", "GetPropW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWnd), address(lpString)).toCPointer<COpaque>()

fun GetPropW(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): COpaquePointer? = memScoped { GetPropW(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun RemovePropA(hWnd: CPointer<*>?, lpString: CPointer<*>?): COpaquePointer? = proc(procs, 236, "USER32.dll", "RemovePropA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWnd), address(lpString)).toCPointer<COpaque>()

fun RemovePropA(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): COpaquePointer? = memScoped { RemovePropA(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun RemovePropW(hWnd: CPointer<*>?, lpString: CPointer<*>?): COpaquePointer? = proc(procs, 237, "USER32.dll", "RemovePropW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWnd), address(lpString)).toCPointer<COpaque>()

fun RemovePropW(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): COpaquePointer? = memScoped { RemovePropW(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun EnumPropsExA(hWnd: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 238, "USER32.dll", "EnumPropsExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(lpEnumFunc), lParam)

fun EnumPropsExA(hWnd: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumPropsExA(hWnd?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumPropsExW(hWnd: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 239, "USER32.dll", "EnumPropsExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), address(lpEnumFunc), lParam)

fun EnumPropsExW(hWnd: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumPropsExW(hWnd?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumPropsA(hWnd: CPointer<*>?, lpEnumFunc: CPointer<*>?): Int = proc(procs, 240, "USER32.dll", "EnumPropsA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpEnumFunc))

fun EnumPropsA(hWnd: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?): Int = memScoped { EnumPropsA(hWnd?.getPointer(this), lpEnumFunc?.getPointer(this)) }

fun EnumPropsW(hWnd: CPointer<*>?, lpEnumFunc: CPointer<*>?): Int = proc(procs, 241, "USER32.dll", "EnumPropsW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpEnumFunc))

fun EnumPropsW(hWnd: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?): Int = memScoped { EnumPropsW(hWnd?.getPointer(this), lpEnumFunc?.getPointer(this)) }

fun SetWindowTextA(hWnd: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 242, "USER32.dll", "SetWindowTextA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpString))

fun SetWindowTextA(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { SetWindowTextA(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun SetWindowTextW(hWnd: CPointer<*>?, lpString: CPointer<*>?): Int = proc(procs, 243, "USER32.dll", "SetWindowTextW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpString))

fun SetWindowTextW(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?): Int = memScoped { SetWindowTextW(hWnd?.getPointer(this), lpString?.getPointer(this)) }

fun GetWindowTextA(hWnd: CPointer<*>?, lpString: CPointer<*>?, nMaxCount: Int): Int = proc(procs, 244, "USER32.dll", "GetWindowTextA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpString), nMaxCount)

fun GetWindowTextA(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?, nMaxCount: Int): Int = memScoped { GetWindowTextA(hWnd?.getPointer(this), lpString?.getPointer(this), nMaxCount) }

fun GetWindowTextW(hWnd: CPointer<*>?, lpString: CPointer<*>?, nMaxCount: Int): Int = proc(procs, 245, "USER32.dll", "GetWindowTextW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpString), nMaxCount)

fun GetWindowTextW(hWnd: CValuesRef<*>?, lpString: CValuesRef<*>?, nMaxCount: Int): Int = memScoped { GetWindowTextW(hWnd?.getPointer(this), lpString?.getPointer(this), nMaxCount) }

fun GetWindowTextLengthA(hWnd: CPointer<*>?): Int = proc(procs, 246, "USER32.dll", "GetWindowTextLengthA").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun GetWindowTextLengthA(hWnd: CValuesRef<*>?): Int = memScoped { GetWindowTextLengthA(hWnd?.getPointer(this)) }

fun GetWindowTextLengthW(hWnd: CPointer<*>?): Int = proc(procs, 247, "USER32.dll", "GetWindowTextLengthW").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun GetWindowTextLengthW(hWnd: CValuesRef<*>?): Int = memScoped { GetWindowTextLengthW(hWnd?.getPointer(this)) }

fun GetClientRect(hWnd: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 248, "USER32.dll", "GetClientRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpRect))

fun GetClientRect(hWnd: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { GetClientRect(hWnd?.getPointer(this), lpRect?.getPointer(this)) }

fun GetWindowRect(hWnd: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 249, "USER32.dll", "GetWindowRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpRect))

fun GetWindowRect(hWnd: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { GetWindowRect(hWnd?.getPointer(this), lpRect?.getPointer(this)) }

fun AdjustWindowRect(lpRect: CPointer<*>?, dwStyle: UInt, bMenu: Int): Int = proc(procs, 250, "USER32.dll", "AdjustWindowRect").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpRect), dwStyle.toInt(), bMenu)

fun AdjustWindowRect(lpRect: CValuesRef<*>?, dwStyle: UInt, bMenu: Int): Int = memScoped { AdjustWindowRect(lpRect?.getPointer(this), dwStyle, bMenu) }

fun AdjustWindowRectEx(lpRect: CPointer<*>?, dwStyle: UInt, bMenu: Int, dwExStyle: UInt): Int = proc(procs, 251, "USER32.dll", "AdjustWindowRectEx").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(lpRect), dwStyle.toInt(), bMenu, dwExStyle.toInt())

fun AdjustWindowRectEx(lpRect: CValuesRef<*>?, dwStyle: UInt, bMenu: Int, dwExStyle: UInt): Int = memScoped { AdjustWindowRectEx(lpRect?.getPointer(this), dwStyle, bMenu, dwExStyle) }

fun MessageBoxA(hWnd: CPointer<*>?, lpText: CPointer<*>?, lpCaption: CPointer<*>?, uType: UInt): Int = proc(procs, 252, "USER32.dll", "MessageBoxA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpText), address(lpCaption), uType.toInt())

fun MessageBoxA(hWnd: CValuesRef<*>?, lpText: CValuesRef<*>?, lpCaption: CValuesRef<*>?, uType: UInt): Int = memScoped { MessageBoxA(hWnd?.getPointer(this), lpText?.getPointer(this), lpCaption?.getPointer(this), uType) }

fun MessageBoxW(hWnd: CPointer<*>?, lpText: CPointer<*>?, lpCaption: CPointer<*>?, uType: UInt): Int = proc(procs, 253, "USER32.dll", "MessageBoxW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpText), address(lpCaption), uType.toInt())

fun MessageBoxW(hWnd: CValuesRef<*>?, lpText: CValuesRef<*>?, lpCaption: CValuesRef<*>?, uType: UInt): Int = memScoped { MessageBoxW(hWnd?.getPointer(this), lpText?.getPointer(this), lpCaption?.getPointer(this), uType) }

fun MessageBoxExA(hWnd: CPointer<*>?, lpText: CPointer<*>?, lpCaption: CPointer<*>?, uType: UInt, wLanguageId: UShort): Int = proc(procs, 254, "USER32.dll", "MessageBoxExA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hWnd), address(lpText), address(lpCaption), uType.toInt(), wLanguageId.toInt())

fun MessageBoxExA(hWnd: CValuesRef<*>?, lpText: CValuesRef<*>?, lpCaption: CValuesRef<*>?, uType: UInt, wLanguageId: UShort): Int = memScoped { MessageBoxExA(hWnd?.getPointer(this), lpText?.getPointer(this), lpCaption?.getPointer(this), uType, wLanguageId) }

fun MessageBoxExW(hWnd: CPointer<*>?, lpText: CPointer<*>?, lpCaption: CPointer<*>?, uType: UInt, wLanguageId: UShort): Int = proc(procs, 255, "USER32.dll", "MessageBoxExW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hWnd), address(lpText), address(lpCaption), uType.toInt(), wLanguageId.toInt())

fun MessageBoxExW(hWnd: CValuesRef<*>?, lpText: CValuesRef<*>?, lpCaption: CValuesRef<*>?, uType: UInt, wLanguageId: UShort): Int = memScoped { MessageBoxExW(hWnd?.getPointer(this), lpText?.getPointer(this), lpCaption?.getPointer(this), uType, wLanguageId) }

fun MessageBoxIndirectA(lpmbp: CPointer<*>?): Int = proc(procs, 256, "USER32.dll", "MessageBoxIndirectA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpmbp))

fun MessageBoxIndirectA(lpmbp: CValuesRef<*>?): Int = memScoped { MessageBoxIndirectA(lpmbp?.getPointer(this)) }

fun MessageBoxIndirectW(lpmbp: CPointer<*>?): Int = proc(procs, 257, "USER32.dll", "MessageBoxIndirectW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpmbp))

fun MessageBoxIndirectW(lpmbp: CValuesRef<*>?): Int = memScoped { MessageBoxIndirectW(lpmbp?.getPointer(this)) }

fun ShowCursor(bShow: Int): Int = proc(procs, 258, "USER32.dll", "ShowCursor").toCPointer<CFunction<(Int) -> Int>>()!!(bShow)

fun SetCursorPos(X: Int, Y: Int): Int = proc(procs, 259, "USER32.dll", "SetCursorPos").toCPointer<CFunction<(Int, Int) -> Int>>()!!(X, Y)

fun SetPhysicalCursorPos(X: Int, Y: Int): Int = proc(procs, 260, "USER32.dll", "SetPhysicalCursorPos").toCPointer<CFunction<(Int, Int) -> Int>>()!!(X, Y)

fun SetCursor(hCursor: CPointer<*>?): COpaquePointer? = proc(procs, 261, "USER32.dll", "SetCursor").toCPointer<CFunction<(Long) -> Long>>()!!(address(hCursor)).toCPointer<COpaque>()

fun SetCursor(hCursor: CValuesRef<*>?): COpaquePointer? = memScoped { SetCursor(hCursor?.getPointer(this)) }

fun GetCursorPos(lpPoint: CPointer<*>?): Int = proc(procs, 262, "USER32.dll", "GetCursorPos").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPoint))

fun GetCursorPos(lpPoint: CValuesRef<*>?): Int = memScoped { GetCursorPos(lpPoint?.getPointer(this)) }

fun GetPhysicalCursorPos(lpPoint: CPointer<*>?): Int = proc(procs, 263, "USER32.dll", "GetPhysicalCursorPos").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPoint))

fun GetPhysicalCursorPos(lpPoint: CValuesRef<*>?): Int = memScoped { GetPhysicalCursorPos(lpPoint?.getPointer(this)) }

fun GetClipCursor(lpRect: CPointer<*>?): Int = proc(procs, 264, "USER32.dll", "GetClipCursor").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpRect))

fun GetClipCursor(lpRect: CValuesRef<*>?): Int = memScoped { GetClipCursor(lpRect?.getPointer(this)) }

fun GetCursor(): COpaquePointer? = proc(procs, 265, "USER32.dll", "GetCursor").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun CreateCaret(hWnd: CPointer<*>?, hBitmap: CPointer<*>?, nWidth: Int, nHeight: Int): Int = proc(procs, 266, "USER32.dll", "CreateCaret").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hWnd), address(hBitmap), nWidth, nHeight)

fun CreateCaret(hWnd: CValuesRef<*>?, hBitmap: CValuesRef<*>?, nWidth: Int, nHeight: Int): Int = memScoped { CreateCaret(hWnd?.getPointer(this), hBitmap?.getPointer(this), nWidth, nHeight) }

fun GetCaretBlinkTime(): UInt = proc(procs, 267, "USER32.dll", "GetCaretBlinkTime").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetCaretBlinkTime(uMSeconds: UInt): Int = proc(procs, 268, "USER32.dll", "SetCaretBlinkTime").toCPointer<CFunction<(Int) -> Int>>()!!(uMSeconds.toInt())

fun DestroyCaret(): Int = proc(procs, 269, "USER32.dll", "DestroyCaret").toCPointer<CFunction<() -> Int>>()!!()

fun HideCaret(hWnd: CPointer<*>?): Int = proc(procs, 270, "USER32.dll", "HideCaret").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun HideCaret(hWnd: CValuesRef<*>?): Int = memScoped { HideCaret(hWnd?.getPointer(this)) }

fun ShowCaret(hWnd: CPointer<*>?): Int = proc(procs, 271, "USER32.dll", "ShowCaret").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun ShowCaret(hWnd: CValuesRef<*>?): Int = memScoped { ShowCaret(hWnd?.getPointer(this)) }

fun SetCaretPos(X: Int, Y: Int): Int = proc(procs, 272, "USER32.dll", "SetCaretPos").toCPointer<CFunction<(Int, Int) -> Int>>()!!(X, Y)

fun GetCaretPos(lpPoint: CPointer<*>?): Int = proc(procs, 273, "USER32.dll", "GetCaretPos").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPoint))

fun GetCaretPos(lpPoint: CValuesRef<*>?): Int = memScoped { GetCaretPos(lpPoint?.getPointer(this)) }

fun LogicalToPhysicalPoint(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 274, "USER32.dll", "LogicalToPhysicalPoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun LogicalToPhysicalPoint(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { LogicalToPhysicalPoint(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun PhysicalToLogicalPoint(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 275, "USER32.dll", "PhysicalToLogicalPoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun PhysicalToLogicalPoint(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { PhysicalToLogicalPoint(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun WindowFromPoint(Point: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { proc(procs, 276, "USER32.dll", "WindowFromPoint").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(Point.getPointer(this), sizeOf<platform.windows.POINT>())).toCPointer<COpaque>() }

fun WindowFromPhysicalPoint(Point: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { proc(procs, 277, "USER32.dll", "WindowFromPhysicalPoint").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(Point.getPointer(this), sizeOf<platform.windows.POINT>())).toCPointer<COpaque>() }

fun ChildWindowFromPoint(hWndParent: CPointer<*>?, Point: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { proc(procs, 278, "USER32.dll", "ChildWindowFromPoint").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWndParent), byValue(Point.getPointer(this), sizeOf<platform.windows.POINT>())).toCPointer<COpaque>() }

fun ChildWindowFromPoint(hWndParent: CValuesRef<*>?, Point: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { ChildWindowFromPoint(hWndParent?.getPointer(this), Point) }

fun ClipCursor(lpRect: CPointer<*>?): Int = proc(procs, 279, "USER32.dll", "ClipCursor").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpRect))

fun ClipCursor(lpRect: CValuesRef<*>?): Int = memScoped { ClipCursor(lpRect?.getPointer(this)) }

fun ChildWindowFromPointEx(hwnd: CPointer<*>?, pt: CValue<platform.windows.POINT>, flags: UInt): COpaquePointer? = memScoped { proc(procs, 280, "USER32.dll", "ChildWindowFromPointEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hwnd), byValue(pt.getPointer(this), sizeOf<platform.windows.POINT>()), flags.toInt()).toCPointer<COpaque>() }

fun ChildWindowFromPointEx(hwnd: CValuesRef<*>?, pt: CValue<platform.windows.POINT>, flags: UInt): COpaquePointer? = memScoped { ChildWindowFromPointEx(hwnd?.getPointer(this), pt, flags) }

fun GetWindowWord(hWnd: CPointer<*>?, nIndex: Int): UShort = proc(procs, 281, "USER32.dll", "GetWindowWord").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex).toUShort()

fun GetWindowWord(hWnd: CValuesRef<*>?, nIndex: Int): UShort = memScoped { GetWindowWord(hWnd?.getPointer(this), nIndex) }

fun SetWindowWord(hWnd: CPointer<*>?, nIndex: Int, wNewWord: UShort): UShort = proc(procs, 282, "USER32.dll", "SetWindowWord").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, wNewWord.toInt()).toUShort()

fun SetWindowWord(hWnd: CValuesRef<*>?, nIndex: Int, wNewWord: UShort): UShort = memScoped { SetWindowWord(hWnd?.getPointer(this), nIndex, wNewWord) }

fun GetWindowLongA(hWnd: CPointer<*>?, nIndex: Int): Int = proc(procs, 283, "USER32.dll", "GetWindowLongA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex)

fun GetWindowLongA(hWnd: CValuesRef<*>?, nIndex: Int): Int = memScoped { GetWindowLongA(hWnd?.getPointer(this), nIndex) }

fun GetWindowLongW(hWnd: CPointer<*>?, nIndex: Int): Int = proc(procs, 284, "USER32.dll", "GetWindowLongW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex)

fun GetWindowLongW(hWnd: CValuesRef<*>?, nIndex: Int): Int = memScoped { GetWindowLongW(hWnd?.getPointer(this), nIndex) }

fun SetWindowLongA(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Int): Int = proc(procs, 285, "USER32.dll", "SetWindowLongA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, dwNewLong)

fun SetWindowLongA(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Int): Int = memScoped { SetWindowLongA(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun SetWindowLongW(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Int): Int = proc(procs, 286, "USER32.dll", "SetWindowLongW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, dwNewLong)

fun SetWindowLongW(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Int): Int = memScoped { SetWindowLongW(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun GetClassWord(hWnd: CPointer<*>?, nIndex: Int): UShort = proc(procs, 287, "USER32.dll", "GetClassWord").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex).toUShort()

fun GetClassWord(hWnd: CValuesRef<*>?, nIndex: Int): UShort = memScoped { GetClassWord(hWnd?.getPointer(this), nIndex) }

fun SetClassWord(hWnd: CPointer<*>?, nIndex: Int, wNewWord: UShort): UShort = proc(procs, 288, "USER32.dll", "SetClassWord").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, wNewWord.toInt()).toUShort()

fun SetClassWord(hWnd: CValuesRef<*>?, nIndex: Int, wNewWord: UShort): UShort = memScoped { SetClassWord(hWnd?.getPointer(this), nIndex, wNewWord) }

fun GetClassLongA(hWnd: CPointer<*>?, nIndex: Int): UInt = proc(procs, 289, "USER32.dll", "GetClassLongA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex).toUInt()

fun GetClassLongA(hWnd: CValuesRef<*>?, nIndex: Int): UInt = memScoped { GetClassLongA(hWnd?.getPointer(this), nIndex) }

fun GetClassLongW(hWnd: CPointer<*>?, nIndex: Int): UInt = proc(procs, 290, "USER32.dll", "GetClassLongW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), nIndex).toUInt()

fun GetClassLongW(hWnd: CValuesRef<*>?, nIndex: Int): UInt = memScoped { GetClassLongW(hWnd?.getPointer(this), nIndex) }

fun SetClassLongA(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Int): UInt = proc(procs, 291, "USER32.dll", "SetClassLongA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, dwNewLong).toUInt()

fun SetClassLongA(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Int): UInt = memScoped { SetClassLongA(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun SetClassLongW(hWnd: CPointer<*>?, nIndex: Int, dwNewLong: Int): UInt = proc(procs, 292, "USER32.dll", "SetClassLongW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), nIndex, dwNewLong).toUInt()

fun SetClassLongW(hWnd: CValuesRef<*>?, nIndex: Int, dwNewLong: Int): UInt = memScoped { SetClassLongW(hWnd?.getPointer(this), nIndex, dwNewLong) }

fun GetProcessDefaultLayout(pdwDefaultLayout: CPointer<*>?): Int = proc(procs, 293, "USER32.dll", "GetProcessDefaultLayout").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdwDefaultLayout))

fun GetProcessDefaultLayout(pdwDefaultLayout: CValuesRef<*>?): Int = memScoped { GetProcessDefaultLayout(pdwDefaultLayout?.getPointer(this)) }

fun SetProcessDefaultLayout(dwDefaultLayout: UInt): Int = proc(procs, 294, "USER32.dll", "SetProcessDefaultLayout").toCPointer<CFunction<(Int) -> Int>>()!!(dwDefaultLayout.toInt())

fun GetDesktopWindow(): COpaquePointer? = proc(procs, 295, "USER32.dll", "GetDesktopWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetParent(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 296, "USER32.dll", "GetParent").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetParent(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetParent(hWnd?.getPointer(this)) }

fun SetParent(hWndChild: CPointer<*>?, hWndNewParent: CPointer<*>?): COpaquePointer? = proc(procs, 297, "USER32.dll", "SetParent").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWndChild), address(hWndNewParent)).toCPointer<COpaque>()

fun SetParent(hWndChild: CValuesRef<*>?, hWndNewParent: CValuesRef<*>?): COpaquePointer? = memScoped { SetParent(hWndChild?.getPointer(this), hWndNewParent?.getPointer(this)) }

fun EnumChildWindows(hWndParent: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 298, "USER32.dll", "EnumChildWindows").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWndParent), address(lpEnumFunc), lParam)

fun EnumChildWindows(hWndParent: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumChildWindows(hWndParent?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun FindWindowA(lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?): COpaquePointer? = proc(procs, 299, "USER32.dll", "FindWindowA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpClassName), address(lpWindowName)).toCPointer<COpaque>()

fun FindWindowA(lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?): COpaquePointer? = memScoped { FindWindowA(lpClassName?.getPointer(this), lpWindowName?.getPointer(this)) }

fun FindWindowW(lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?): COpaquePointer? = proc(procs, 300, "USER32.dll", "FindWindowW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpClassName), address(lpWindowName)).toCPointer<COpaque>()

fun FindWindowW(lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?): COpaquePointer? = memScoped { FindWindowW(lpClassName?.getPointer(this), lpWindowName?.getPointer(this)) }

fun FindWindowExA(hWndParent: CPointer<*>?, hWndChildAfter: CPointer<*>?, lpszClass: CPointer<*>?, lpszWindow: CPointer<*>?): COpaquePointer? = proc(procs, 301, "USER32.dll", "FindWindowExA").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hWndParent), address(hWndChildAfter), address(lpszClass), address(lpszWindow)).toCPointer<COpaque>()

fun FindWindowExA(hWndParent: CValuesRef<*>?, hWndChildAfter: CValuesRef<*>?, lpszClass: CValuesRef<*>?, lpszWindow: CValuesRef<*>?): COpaquePointer? = memScoped { FindWindowExA(hWndParent?.getPointer(this), hWndChildAfter?.getPointer(this), lpszClass?.getPointer(this), lpszWindow?.getPointer(this)) }

fun FindWindowExW(hWndParent: CPointer<*>?, hWndChildAfter: CPointer<*>?, lpszClass: CPointer<*>?, lpszWindow: CPointer<*>?): COpaquePointer? = proc(procs, 302, "USER32.dll", "FindWindowExW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hWndParent), address(hWndChildAfter), address(lpszClass), address(lpszWindow)).toCPointer<COpaque>()

fun FindWindowExW(hWndParent: CValuesRef<*>?, hWndChildAfter: CValuesRef<*>?, lpszClass: CValuesRef<*>?, lpszWindow: CValuesRef<*>?): COpaquePointer? = memScoped { FindWindowExW(hWndParent?.getPointer(this), hWndChildAfter?.getPointer(this), lpszClass?.getPointer(this), lpszWindow?.getPointer(this)) }

fun GetShellWindow(): COpaquePointer? = proc(procs, 303, "USER32.dll", "GetShellWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun RegisterShellHookWindow(hwnd: CPointer<*>?): Int = proc(procs, 304, "USER32.dll", "RegisterShellHookWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun RegisterShellHookWindow(hwnd: CValuesRef<*>?): Int = memScoped { RegisterShellHookWindow(hwnd?.getPointer(this)) }

fun DeregisterShellHookWindow(hwnd: CPointer<*>?): Int = proc(procs, 305, "USER32.dll", "DeregisterShellHookWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun DeregisterShellHookWindow(hwnd: CValuesRef<*>?): Int = memScoped { DeregisterShellHookWindow(hwnd?.getPointer(this)) }

fun EnumWindows(lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 306, "USER32.dll", "EnumWindows").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpEnumFunc), lParam)

fun EnumWindows(lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumWindows(lpEnumFunc?.getPointer(this), lParam) }

fun EnumThreadWindows(dwThreadId: UInt, lpfn: CPointer<*>?, lParam: Long): Int = proc(procs, 307, "USER32.dll", "EnumThreadWindows").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwThreadId.toInt(), address(lpfn), lParam)

fun EnumThreadWindows(dwThreadId: UInt, lpfn: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumThreadWindows(dwThreadId, lpfn?.getPointer(this), lParam) }

fun GetClassNameA(hWnd: CPointer<*>?, lpClassName: CPointer<*>?, nMaxCount: Int): Int = proc(procs, 308, "USER32.dll", "GetClassNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpClassName), nMaxCount)

fun GetClassNameA(hWnd: CValuesRef<*>?, lpClassName: CValuesRef<*>?, nMaxCount: Int): Int = memScoped { GetClassNameA(hWnd?.getPointer(this), lpClassName?.getPointer(this), nMaxCount) }

fun GetClassNameW(hWnd: CPointer<*>?, lpClassName: CPointer<*>?, nMaxCount: Int): Int = proc(procs, 309, "USER32.dll", "GetClassNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpClassName), nMaxCount)

fun GetClassNameW(hWnd: CValuesRef<*>?, lpClassName: CValuesRef<*>?, nMaxCount: Int): Int = memScoped { GetClassNameW(hWnd?.getPointer(this), lpClassName?.getPointer(this), nMaxCount) }

fun GetTopWindow(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 310, "USER32.dll", "GetTopWindow").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetTopWindow(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetTopWindow(hWnd?.getPointer(this)) }

fun GetWindowThreadProcessId(hWnd: CPointer<*>?, lpdwProcessId: CPointer<*>?): UInt = proc(procs, 311, "USER32.dll", "GetWindowThreadProcessId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpdwProcessId)).toUInt()

fun GetWindowThreadProcessId(hWnd: CValuesRef<*>?, lpdwProcessId: CValuesRef<*>?): UInt = memScoped { GetWindowThreadProcessId(hWnd?.getPointer(this), lpdwProcessId?.getPointer(this)) }

fun IsGUIThread(bConvert: Int): Int = proc(procs, 312, "USER32.dll", "IsGUIThread").toCPointer<CFunction<(Int) -> Int>>()!!(bConvert)

fun GetLastActivePopup(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 313, "USER32.dll", "GetLastActivePopup").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetLastActivePopup(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetLastActivePopup(hWnd?.getPointer(this)) }

fun GetWindow(hWnd: CPointer<*>?, uCmd: UInt): COpaquePointer? = proc(procs, 314, "USER32.dll", "GetWindow").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), uCmd.toInt()).toCPointer<COpaque>()

fun GetWindow(hWnd: CValuesRef<*>?, uCmd: UInt): COpaquePointer? = memScoped { GetWindow(hWnd?.getPointer(this), uCmd) }

fun SetWindowsHookA(nFilterType: Int, pfnFilterProc: CPointer<*>?): COpaquePointer? = proc(procs, 315, "USER32.dll", "SetWindowsHookA").toCPointer<CFunction<(Int, Long) -> Long>>()!!(nFilterType, address(pfnFilterProc)).toCPointer<COpaque>()

fun SetWindowsHookA(nFilterType: Int, pfnFilterProc: CValuesRef<*>?): COpaquePointer? = memScoped { SetWindowsHookA(nFilterType, pfnFilterProc?.getPointer(this)) }

fun SetWindowsHookW(nFilterType: Int, pfnFilterProc: CPointer<*>?): COpaquePointer? = proc(procs, 316, "USER32.dll", "SetWindowsHookW").toCPointer<CFunction<(Int, Long) -> Long>>()!!(nFilterType, address(pfnFilterProc)).toCPointer<COpaque>()

fun SetWindowsHookW(nFilterType: Int, pfnFilterProc: CValuesRef<*>?): COpaquePointer? = memScoped { SetWindowsHookW(nFilterType, pfnFilterProc?.getPointer(this)) }

fun UnhookWindowsHook(nCode: Int, pfnFilterProc: CPointer<*>?): Int = proc(procs, 317, "USER32.dll", "UnhookWindowsHook").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nCode, address(pfnFilterProc))

fun UnhookWindowsHook(nCode: Int, pfnFilterProc: CValuesRef<*>?): Int = memScoped { UnhookWindowsHook(nCode, pfnFilterProc?.getPointer(this)) }

fun SetWindowsHookExA(idHook: Int, lpfn: CPointer<*>?, hmod: CPointer<*>?, dwThreadId: UInt): COpaquePointer? = proc(procs, 318, "USER32.dll", "SetWindowsHookExA").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(idHook, address(lpfn), address(hmod), dwThreadId.toInt()).toCPointer<COpaque>()

fun SetWindowsHookExA(idHook: Int, lpfn: CValuesRef<*>?, hmod: CValuesRef<*>?, dwThreadId: UInt): COpaquePointer? = memScoped { SetWindowsHookExA(idHook, lpfn?.getPointer(this), hmod?.getPointer(this), dwThreadId) }

fun SetWindowsHookExW(idHook: Int, lpfn: CPointer<*>?, hmod: CPointer<*>?, dwThreadId: UInt): COpaquePointer? = proc(procs, 319, "USER32.dll", "SetWindowsHookExW").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(idHook, address(lpfn), address(hmod), dwThreadId.toInt()).toCPointer<COpaque>()

fun SetWindowsHookExW(idHook: Int, lpfn: CValuesRef<*>?, hmod: CValuesRef<*>?, dwThreadId: UInt): COpaquePointer? = memScoped { SetWindowsHookExW(idHook, lpfn?.getPointer(this), hmod?.getPointer(this), dwThreadId) }

fun UnhookWindowsHookEx(hhk: CPointer<*>?): Int = proc(procs, 320, "USER32.dll", "UnhookWindowsHookEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(hhk))

fun UnhookWindowsHookEx(hhk: CValuesRef<*>?): Int = memScoped { UnhookWindowsHookEx(hhk?.getPointer(this)) }

fun CallNextHookEx(hhk: CPointer<*>?, nCode: Int, wParam: ULong, lParam: Long): Long = proc(procs, 321, "USER32.dll", "CallNextHookEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hhk), nCode, wParam.toLong(), lParam)

fun CallNextHookEx(hhk: CValuesRef<*>?, nCode: Int, wParam: ULong, lParam: Long): Long = memScoped { CallNextHookEx(hhk?.getPointer(this), nCode, wParam, lParam) }

fun CheckMenuRadioItem(hmenu: CPointer<*>?, first: UInt, last: UInt, check: UInt, flags: UInt): Int = proc(procs, 322, "USER32.dll", "CheckMenuRadioItem").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hmenu), first.toInt(), last.toInt(), check.toInt(), flags.toInt())

fun CheckMenuRadioItem(hmenu: CValuesRef<*>?, first: UInt, last: UInt, check: UInt, flags: UInt): Int = memScoped { CheckMenuRadioItem(hmenu?.getPointer(this), first, last, check, flags) }

fun LoadCursorA(hInstance: CPointer<*>?, lpCursorName: CPointer<*>?): COpaquePointer? = proc(procs, 323, "USER32.dll", "LoadCursorA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpCursorName)).toCPointer<COpaque>()

fun LoadCursorA(hInstance: CValuesRef<*>?, lpCursorName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadCursorA(hInstance?.getPointer(this), lpCursorName?.getPointer(this)) }

fun LoadCursorW(hInstance: CPointer<*>?, lpCursorName: CPointer<*>?): COpaquePointer? = proc(procs, 324, "USER32.dll", "LoadCursorW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpCursorName)).toCPointer<COpaque>()

fun LoadCursorW(hInstance: CValuesRef<*>?, lpCursorName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadCursorW(hInstance?.getPointer(this), lpCursorName?.getPointer(this)) }

fun LoadCursorFromFileA(lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 325, "USER32.dll", "LoadCursorFromFileA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpFileName)).toCPointer<COpaque>()

fun LoadCursorFromFileA(lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadCursorFromFileA(lpFileName?.getPointer(this)) }

fun LoadCursorFromFileW(lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 326, "USER32.dll", "LoadCursorFromFileW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpFileName)).toCPointer<COpaque>()

fun LoadCursorFromFileW(lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadCursorFromFileW(lpFileName?.getPointer(this)) }

fun CreateCursor(hInst: CPointer<*>?, xHotSpot: Int, yHotSpot: Int, nWidth: Int, nHeight: Int, pvANDPlane: CPointer<*>?, pvXORPlane: CPointer<*>?): COpaquePointer? = proc(procs, 327, "USER32.dll", "CreateCursor").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Long>>()!!(address(hInst), xHotSpot, yHotSpot, nWidth, nHeight, address(pvANDPlane), address(pvXORPlane)).toCPointer<COpaque>()

fun CreateCursor(hInst: CValuesRef<*>?, xHotSpot: Int, yHotSpot: Int, nWidth: Int, nHeight: Int, pvANDPlane: CValuesRef<*>?, pvXORPlane: CValuesRef<*>?): COpaquePointer? = memScoped { CreateCursor(hInst?.getPointer(this), xHotSpot, yHotSpot, nWidth, nHeight, pvANDPlane?.getPointer(this), pvXORPlane?.getPointer(this)) }

fun DestroyCursor(hCursor: CPointer<*>?): Int = proc(procs, 328, "USER32.dll", "DestroyCursor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCursor))

fun DestroyCursor(hCursor: CValuesRef<*>?): Int = memScoped { DestroyCursor(hCursor?.getPointer(this)) }

fun SetSystemCursor(hcur: CPointer<*>?, id: UInt): Int = proc(procs, 329, "USER32.dll", "SetSystemCursor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hcur), id.toInt())

fun SetSystemCursor(hcur: CValuesRef<*>?, id: UInt): Int = memScoped { SetSystemCursor(hcur?.getPointer(this), id) }

fun LoadIconA(hInstance: CPointer<*>?, lpIconName: CPointer<*>?): COpaquePointer? = proc(procs, 330, "USER32.dll", "LoadIconA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpIconName)).toCPointer<COpaque>()

fun LoadIconA(hInstance: CValuesRef<*>?, lpIconName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadIconA(hInstance?.getPointer(this), lpIconName?.getPointer(this)) }

fun LoadIconW(hInstance: CPointer<*>?, lpIconName: CPointer<*>?): COpaquePointer? = proc(procs, 331, "USER32.dll", "LoadIconW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpIconName)).toCPointer<COpaque>()

fun LoadIconW(hInstance: CValuesRef<*>?, lpIconName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadIconW(hInstance?.getPointer(this), lpIconName?.getPointer(this)) }

fun PrivateExtractIconsA(szFileName: CPointer<*>?, nIconIndex: Int, cxIcon: Int, cyIcon: Int, phicon: CPointer<*>?, piconid: CPointer<*>?, nIcons: UInt, flags: UInt): UInt = proc(procs, 332, "USER32.dll", "PrivateExtractIconsA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Int) -> Int>>()!!(address(szFileName), nIconIndex, cxIcon, cyIcon, address(phicon), address(piconid), nIcons.toInt(), flags.toInt()).toUInt()

fun PrivateExtractIconsA(szFileName: CValuesRef<*>?, nIconIndex: Int, cxIcon: Int, cyIcon: Int, phicon: CValuesRef<*>?, piconid: CValuesRef<*>?, nIcons: UInt, flags: UInt): UInt = memScoped { PrivateExtractIconsA(szFileName?.getPointer(this), nIconIndex, cxIcon, cyIcon, phicon?.getPointer(this), piconid?.getPointer(this), nIcons, flags) }

fun PrivateExtractIconsW(szFileName: CPointer<*>?, nIconIndex: Int, cxIcon: Int, cyIcon: Int, phicon: CPointer<*>?, piconid: CPointer<*>?, nIcons: UInt, flags: UInt): UInt = proc(procs, 333, "USER32.dll", "PrivateExtractIconsW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Int) -> Int>>()!!(address(szFileName), nIconIndex, cxIcon, cyIcon, address(phicon), address(piconid), nIcons.toInt(), flags.toInt()).toUInt()

fun PrivateExtractIconsW(szFileName: CValuesRef<*>?, nIconIndex: Int, cxIcon: Int, cyIcon: Int, phicon: CValuesRef<*>?, piconid: CValuesRef<*>?, nIcons: UInt, flags: UInt): UInt = memScoped { PrivateExtractIconsW(szFileName?.getPointer(this), nIconIndex, cxIcon, cyIcon, phicon?.getPointer(this), piconid?.getPointer(this), nIcons, flags) }

fun CreateIcon(hInstance: CPointer<*>?, nWidth: Int, nHeight: Int, cPlanes: UByte, cBitsPixel: UByte, lpbANDbits: CPointer<*>?, lpbXORbits: CPointer<*>?): COpaquePointer? = proc(procs, 334, "USER32.dll", "CreateIcon").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Long>>()!!(address(hInstance), nWidth, nHeight, cPlanes.toInt(), cBitsPixel.toInt(), address(lpbANDbits), address(lpbXORbits)).toCPointer<COpaque>()

fun CreateIcon(hInstance: CValuesRef<*>?, nWidth: Int, nHeight: Int, cPlanes: UByte, cBitsPixel: UByte, lpbANDbits: CValuesRef<*>?, lpbXORbits: CValuesRef<*>?): COpaquePointer? = memScoped { CreateIcon(hInstance?.getPointer(this), nWidth, nHeight, cPlanes, cBitsPixel, lpbANDbits?.getPointer(this), lpbXORbits?.getPointer(this)) }

fun DestroyIcon(hIcon: CPointer<*>?): Int = proc(procs, 335, "USER32.dll", "DestroyIcon").toCPointer<CFunction<(Long) -> Int>>()!!(address(hIcon))

fun DestroyIcon(hIcon: CValuesRef<*>?): Int = memScoped { DestroyIcon(hIcon?.getPointer(this)) }

fun LookupIconIdFromDirectory(presbits: CPointer<*>?, fIcon: Int): Int = proc(procs, 336, "USER32.dll", "LookupIconIdFromDirectory").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(presbits), fIcon)

fun LookupIconIdFromDirectory(presbits: CValuesRef<*>?, fIcon: Int): Int = memScoped { LookupIconIdFromDirectory(presbits?.getPointer(this), fIcon) }

fun LookupIconIdFromDirectoryEx(presbits: CPointer<*>?, fIcon: Int, cxDesired: Int, cyDesired: Int, Flags: UInt): Int = proc(procs, 337, "USER32.dll", "LookupIconIdFromDirectoryEx").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(presbits), fIcon, cxDesired, cyDesired, Flags.toInt())

fun LookupIconIdFromDirectoryEx(presbits: CValuesRef<*>?, fIcon: Int, cxDesired: Int, cyDesired: Int, Flags: UInt): Int = memScoped { LookupIconIdFromDirectoryEx(presbits?.getPointer(this), fIcon, cxDesired, cyDesired, Flags) }

fun CreateIconFromResource(presbits: CPointer<*>?, dwResSize: UInt, fIcon: Int, dwVer: UInt): COpaquePointer? = proc(procs, 338, "USER32.dll", "CreateIconFromResource").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(presbits), dwResSize.toInt(), fIcon, dwVer.toInt()).toCPointer<COpaque>()

fun CreateIconFromResource(presbits: CValuesRef<*>?, dwResSize: UInt, fIcon: Int, dwVer: UInt): COpaquePointer? = memScoped { CreateIconFromResource(presbits?.getPointer(this), dwResSize, fIcon, dwVer) }

fun CreateIconFromResourceEx(presbits: CPointer<*>?, dwResSize: UInt, fIcon: Int, dwVer: UInt, cxDesired: Int, cyDesired: Int, Flags: UInt): COpaquePointer? = proc(procs, 339, "USER32.dll", "CreateIconFromResourceEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int) -> Long>>()!!(address(presbits), dwResSize.toInt(), fIcon, dwVer.toInt(), cxDesired, cyDesired, Flags.toInt()).toCPointer<COpaque>()

fun CreateIconFromResourceEx(presbits: CValuesRef<*>?, dwResSize: UInt, fIcon: Int, dwVer: UInt, cxDesired: Int, cyDesired: Int, Flags: UInt): COpaquePointer? = memScoped { CreateIconFromResourceEx(presbits?.getPointer(this), dwResSize, fIcon, dwVer, cxDesired, cyDesired, Flags) }

fun LoadImageA(hInst: CPointer<*>?, name: CPointer<*>?, type: UInt, cx: Int, cy: Int, fuLoad: UInt): COpaquePointer? = proc(procs, 340, "USER32.dll", "LoadImageA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Long>>()!!(address(hInst), address(name), type.toInt(), cx, cy, fuLoad.toInt()).toCPointer<COpaque>()

fun LoadImageA(hInst: CValuesRef<*>?, name: CValuesRef<*>?, type: UInt, cx: Int, cy: Int, fuLoad: UInt): COpaquePointer? = memScoped { LoadImageA(hInst?.getPointer(this), name?.getPointer(this), type, cx, cy, fuLoad) }

fun LoadImageW(hInst: CPointer<*>?, name: CPointer<*>?, type: UInt, cx: Int, cy: Int, fuLoad: UInt): COpaquePointer? = proc(procs, 341, "USER32.dll", "LoadImageW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Long>>()!!(address(hInst), address(name), type.toInt(), cx, cy, fuLoad.toInt()).toCPointer<COpaque>()

fun LoadImageW(hInst: CValuesRef<*>?, name: CValuesRef<*>?, type: UInt, cx: Int, cy: Int, fuLoad: UInt): COpaquePointer? = memScoped { LoadImageW(hInst?.getPointer(this), name?.getPointer(this), type, cx, cy, fuLoad) }

fun CopyImage(h: CPointer<*>?, type: UInt, cx: Int, cy: Int, flags: UInt): COpaquePointer? = proc(procs, 342, "USER32.dll", "CopyImage").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Long>>()!!(address(h), type.toInt(), cx, cy, flags.toInt()).toCPointer<COpaque>()

fun CopyImage(h: CValuesRef<*>?, type: UInt, cx: Int, cy: Int, flags: UInt): COpaquePointer? = memScoped { CopyImage(h?.getPointer(this), type, cx, cy, flags) }

fun DrawIconEx(hdc: CPointer<*>?, xLeft: Int, yTop: Int, hIcon: CPointer<*>?, cxWidth: Int, cyWidth: Int, istepIfAniCur: UInt, hbrFlickerFreeDraw: CPointer<*>?, diFlags: UInt): Int = proc(procs, 343, "USER32.dll", "DrawIconEx").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(hdc), xLeft, yTop, address(hIcon), cxWidth, cyWidth, istepIfAniCur.toInt(), address(hbrFlickerFreeDraw), diFlags.toInt())

fun DrawIconEx(hdc: CValuesRef<*>?, xLeft: Int, yTop: Int, hIcon: CValuesRef<*>?, cxWidth: Int, cyWidth: Int, istepIfAniCur: UInt, hbrFlickerFreeDraw: CValuesRef<*>?, diFlags: UInt): Int = memScoped { DrawIconEx(hdc?.getPointer(this), xLeft, yTop, hIcon?.getPointer(this), cxWidth, cyWidth, istepIfAniCur, hbrFlickerFreeDraw?.getPointer(this), diFlags) }

fun CreateIconIndirect(piconinfo: CPointer<*>?): COpaquePointer? = proc(procs, 344, "USER32.dll", "CreateIconIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(piconinfo)).toCPointer<COpaque>()

fun CreateIconIndirect(piconinfo: CValuesRef<*>?): COpaquePointer? = memScoped { CreateIconIndirect(piconinfo?.getPointer(this)) }

fun CopyIcon(hIcon: CPointer<*>?): COpaquePointer? = proc(procs, 345, "USER32.dll", "CopyIcon").toCPointer<CFunction<(Long) -> Long>>()!!(address(hIcon)).toCPointer<COpaque>()

fun CopyIcon(hIcon: CValuesRef<*>?): COpaquePointer? = memScoped { CopyIcon(hIcon?.getPointer(this)) }

fun GetIconInfo(hIcon: CPointer<*>?, piconinfo: CPointer<*>?): Int = proc(procs, 346, "USER32.dll", "GetIconInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hIcon), address(piconinfo))

fun GetIconInfo(hIcon: CValuesRef<*>?, piconinfo: CValuesRef<*>?): Int = memScoped { GetIconInfo(hIcon?.getPointer(this), piconinfo?.getPointer(this)) }

fun GetIconInfoExA(hicon: CPointer<*>?, piconinfo: CPointer<*>?): Int = proc(procs, 347, "USER32.dll", "GetIconInfoExA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hicon), address(piconinfo))

fun GetIconInfoExA(hicon: CValuesRef<*>?, piconinfo: CValuesRef<*>?): Int = memScoped { GetIconInfoExA(hicon?.getPointer(this), piconinfo?.getPointer(this)) }

fun GetIconInfoExW(hicon: CPointer<*>?, piconinfo: CPointer<*>?): Int = proc(procs, 348, "USER32.dll", "GetIconInfoExW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hicon), address(piconinfo))

fun GetIconInfoExW(hicon: CValuesRef<*>?, piconinfo: CValuesRef<*>?): Int = memScoped { GetIconInfoExW(hicon?.getPointer(this), piconinfo?.getPointer(this)) }

fun IsDialogMessageA(hDlg: CPointer<*>?, lpMsg: CPointer<*>?): Int = proc(procs, 349, "USER32.dll", "IsDialogMessageA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), address(lpMsg))

fun IsDialogMessageA(hDlg: CValuesRef<*>?, lpMsg: CValuesRef<*>?): Int = memScoped { IsDialogMessageA(hDlg?.getPointer(this), lpMsg?.getPointer(this)) }

fun IsDialogMessageW(hDlg: CPointer<*>?, lpMsg: CPointer<*>?): Int = proc(procs, 350, "USER32.dll", "IsDialogMessageW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), address(lpMsg))

fun IsDialogMessageW(hDlg: CValuesRef<*>?, lpMsg: CValuesRef<*>?): Int = memScoped { IsDialogMessageW(hDlg?.getPointer(this), lpMsg?.getPointer(this)) }

fun MapDialogRect(hDlg: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 351, "USER32.dll", "MapDialogRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), address(lpRect))

fun MapDialogRect(hDlg: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { MapDialogRect(hDlg?.getPointer(this), lpRect?.getPointer(this)) }

fun GetScrollInfo(hwnd: CPointer<*>?, nBar: Int, lpsi: CPointer<*>?): Int = proc(procs, 352, "USER32.dll", "GetScrollInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hwnd), nBar, address(lpsi))

fun GetScrollInfo(hwnd: CValuesRef<*>?, nBar: Int, lpsi: CValuesRef<*>?): Int = memScoped { GetScrollInfo(hwnd?.getPointer(this), nBar, lpsi?.getPointer(this)) }

fun DefFrameProcA(hWnd: CPointer<*>?, hWndMDIClient: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 353, "USER32.dll", "DefFrameProcA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(hWnd), address(hWndMDIClient), uMsg.toInt(), wParam.toLong(), lParam)

fun DefFrameProcA(hWnd: CValuesRef<*>?, hWndMDIClient: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefFrameProcA(hWnd?.getPointer(this), hWndMDIClient?.getPointer(this), uMsg, wParam, lParam) }

fun DefFrameProcW(hWnd: CPointer<*>?, hWndMDIClient: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 354, "USER32.dll", "DefFrameProcW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(hWnd), address(hWndMDIClient), uMsg.toInt(), wParam.toLong(), lParam)

fun DefFrameProcW(hWnd: CValuesRef<*>?, hWndMDIClient: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefFrameProcW(hWnd?.getPointer(this), hWndMDIClient?.getPointer(this), uMsg, wParam, lParam) }

fun DefMDIChildProcA(hWnd: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 355, "USER32.dll", "DefMDIChildProcA").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), uMsg.toInt(), wParam.toLong(), lParam)

fun DefMDIChildProcA(hWnd: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefMDIChildProcA(hWnd?.getPointer(this), uMsg, wParam, lParam) }

fun DefMDIChildProcW(hWnd: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = proc(procs, 356, "USER32.dll", "DefMDIChildProcW").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), uMsg.toInt(), wParam.toLong(), lParam)

fun DefMDIChildProcW(hWnd: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long): Long = memScoped { DefMDIChildProcW(hWnd?.getPointer(this), uMsg, wParam, lParam) }

fun TranslateMDISysAccel(hWndClient: CPointer<*>?, lpMsg: CPointer<*>?): Int = proc(procs, 357, "USER32.dll", "TranslateMDISysAccel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWndClient), address(lpMsg))

fun TranslateMDISysAccel(hWndClient: CValuesRef<*>?, lpMsg: CValuesRef<*>?): Int = memScoped { TranslateMDISysAccel(hWndClient?.getPointer(this), lpMsg?.getPointer(this)) }

fun ArrangeIconicWindows(hWnd: CPointer<*>?): UInt = proc(procs, 358, "USER32.dll", "ArrangeIconicWindows").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd)).toUInt()

fun ArrangeIconicWindows(hWnd: CValuesRef<*>?): UInt = memScoped { ArrangeIconicWindows(hWnd?.getPointer(this)) }

fun CreateMDIWindowA(lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CPointer<*>?, hInstance: CPointer<*>?, lParam: Long): COpaquePointer? = proc(procs, 359, "USER32.dll", "CreateMDIWindowA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long, Long, Long) -> Long>>()!!(address(lpClassName), address(lpWindowName), dwStyle.toInt(), X, Y, nWidth, nHeight, address(hWndParent), address(hInstance), lParam).toCPointer<COpaque>()

fun CreateMDIWindowA(lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CValuesRef<*>?, hInstance: CValuesRef<*>?, lParam: Long): COpaquePointer? = memScoped { CreateMDIWindowA(lpClassName?.getPointer(this), lpWindowName?.getPointer(this), dwStyle, X, Y, nWidth, nHeight, hWndParent?.getPointer(this), hInstance?.getPointer(this), lParam) }

fun CreateMDIWindowW(lpClassName: CPointer<*>?, lpWindowName: CPointer<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CPointer<*>?, hInstance: CPointer<*>?, lParam: Long): COpaquePointer? = proc(procs, 360, "USER32.dll", "CreateMDIWindowW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long, Long, Long) -> Long>>()!!(address(lpClassName), address(lpWindowName), dwStyle.toInt(), X, Y, nWidth, nHeight, address(hWndParent), address(hInstance), lParam).toCPointer<COpaque>()

fun CreateMDIWindowW(lpClassName: CValuesRef<*>?, lpWindowName: CValuesRef<*>?, dwStyle: UInt, X: Int, Y: Int, nWidth: Int, nHeight: Int, hWndParent: CValuesRef<*>?, hInstance: CValuesRef<*>?, lParam: Long): COpaquePointer? = memScoped { CreateMDIWindowW(lpClassName?.getPointer(this), lpWindowName?.getPointer(this), dwStyle, X, Y, nWidth, nHeight, hWndParent?.getPointer(this), hInstance?.getPointer(this), lParam) }

fun TileWindows(hwndParent: CPointer<*>?, wHow: UInt, lpRect: CPointer<*>?, cKids: UInt, lpKids: CPointer<*>?): UShort = proc(procs, 361, "USER32.dll", "TileWindows").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), wHow.toInt(), address(lpRect), cKids.toInt(), address(lpKids)).toUShort()

fun TileWindows(hwndParent: CValuesRef<*>?, wHow: UInt, lpRect: CValuesRef<*>?, cKids: UInt, lpKids: CValuesRef<*>?): UShort = memScoped { TileWindows(hwndParent?.getPointer(this), wHow, lpRect?.getPointer(this), cKids, lpKids?.getPointer(this)) }

fun CascadeWindows(hwndParent: CPointer<*>?, wHow: UInt, lpRect: CPointer<*>?, cKids: UInt, lpKids: CPointer<*>?): UShort = proc(procs, 362, "USER32.dll", "CascadeWindows").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), wHow.toInt(), address(lpRect), cKids.toInt(), address(lpKids)).toUShort()

fun CascadeWindows(hwndParent: CValuesRef<*>?, wHow: UInt, lpRect: CValuesRef<*>?, cKids: UInt, lpKids: CValuesRef<*>?): UShort = memScoped { CascadeWindows(hwndParent?.getPointer(this), wHow, lpRect?.getPointer(this), cKids, lpKids?.getPointer(this)) }

fun SystemParametersInfoA(uiAction: UInt, uiParam: UInt, pvParam: CPointer<*>?, fWinIni: UInt): Int = proc(procs, 363, "USER32.dll", "SystemParametersInfoA").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(uiAction.toInt(), uiParam.toInt(), address(pvParam), fWinIni.toInt())

fun SystemParametersInfoA(uiAction: UInt, uiParam: UInt, pvParam: CValuesRef<*>?, fWinIni: UInt): Int = memScoped { SystemParametersInfoA(uiAction, uiParam, pvParam?.getPointer(this), fWinIni) }

fun SystemParametersInfoW(uiAction: UInt, uiParam: UInt, pvParam: CPointer<*>?, fWinIni: UInt): Int = proc(procs, 364, "USER32.dll", "SystemParametersInfoW").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(uiAction.toInt(), uiParam.toInt(), address(pvParam), fWinIni.toInt())

fun SystemParametersInfoW(uiAction: UInt, uiParam: UInt, pvParam: CValuesRef<*>?, fWinIni: UInt): Int = memScoped { SystemParametersInfoW(uiAction, uiParam, pvParam?.getPointer(this), fWinIni) }

fun SoundSentry(): Int = proc(procs, 365, "USER32.dll", "SoundSentry").toCPointer<CFunction<() -> Int>>()!!()

fun SetDebugErrorLevel(dwLevel: UInt): Unit = proc(procs, 366, "USER32.dll", "SetDebugErrorLevel").toCPointer<CFunction<(Int) -> Unit>>()!!(dwLevel.toInt())

fun InternalGetWindowText(hWnd: CPointer<*>?, pString: CPointer<*>?, cchMaxCount: Int): Int = proc(procs, 367, "USER32.dll", "InternalGetWindowText").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(pString), cchMaxCount)

fun InternalGetWindowText(hWnd: CValuesRef<*>?, pString: CValuesRef<*>?, cchMaxCount: Int): Int = memScoped { InternalGetWindowText(hWnd?.getPointer(this), pString?.getPointer(this), cchMaxCount) }

fun CancelShutdown(): Int = proc(procs, 368, "USER32.dll", "CancelShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun GetGUIThreadInfo(idThread: UInt, pgui: CPointer<*>?): Int = proc(procs, 369, "USER32.dll", "GetGUIThreadInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(idThread.toInt(), address(pgui))

fun GetGUIThreadInfo(idThread: UInt, pgui: CValuesRef<*>?): Int = memScoped { GetGUIThreadInfo(idThread, pgui?.getPointer(this)) }

fun SetProcessDPIAware(): Int = proc(procs, 370, "USER32.dll", "SetProcessDPIAware").toCPointer<CFunction<() -> Int>>()!!()

fun IsProcessDPIAware(): Int = proc(procs, 371, "USER32.dll", "IsProcessDPIAware").toCPointer<CFunction<() -> Int>>()!!()

fun InheritWindowMonitor(hwnd: CPointer<*>?, hwndInherit: CPointer<*>?): Int = proc(procs, 372, "USER32.dll", "InheritWindowMonitor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(hwndInherit))

fun InheritWindowMonitor(hwnd: CValuesRef<*>?, hwndInherit: CValuesRef<*>?): Int = memScoped { InheritWindowMonitor(hwnd?.getPointer(this), hwndInherit?.getPointer(this)) }

fun GetWindowModuleFileNameA(hwnd: CPointer<*>?, pszFileName: CPointer<*>?, cchFileNameMax: UInt): UInt = proc(procs, 373, "USER32.dll", "GetWindowModuleFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(pszFileName), cchFileNameMax.toInt()).toUInt()

fun GetWindowModuleFileNameA(hwnd: CValuesRef<*>?, pszFileName: CValuesRef<*>?, cchFileNameMax: UInt): UInt = memScoped { GetWindowModuleFileNameA(hwnd?.getPointer(this), pszFileName?.getPointer(this), cchFileNameMax) }

fun GetWindowModuleFileNameW(hwnd: CPointer<*>?, pszFileName: CPointer<*>?, cchFileNameMax: UInt): UInt = proc(procs, 374, "USER32.dll", "GetWindowModuleFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(pszFileName), cchFileNameMax.toInt()).toUInt()

fun GetWindowModuleFileNameW(hwnd: CValuesRef<*>?, pszFileName: CValuesRef<*>?, cchFileNameMax: UInt): UInt = memScoped { GetWindowModuleFileNameW(hwnd?.getPointer(this), pszFileName?.getPointer(this), cchFileNameMax) }

fun GetCursorInfo(pci: CPointer<*>?): Int = proc(procs, 375, "USER32.dll", "GetCursorInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pci))

fun GetCursorInfo(pci: CValuesRef<*>?): Int = memScoped { GetCursorInfo(pci?.getPointer(this)) }

fun GetWindowInfo(hwnd: CPointer<*>?, pwi: CPointer<*>?): Int = proc(procs, 376, "USER32.dll", "GetWindowInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pwi))

fun GetWindowInfo(hwnd: CValuesRef<*>?, pwi: CValuesRef<*>?): Int = memScoped { GetWindowInfo(hwnd?.getPointer(this), pwi?.getPointer(this)) }

fun GetTitleBarInfo(hwnd: CPointer<*>?, pti: CPointer<*>?): Int = proc(procs, 377, "USER32.dll", "GetTitleBarInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pti))

fun GetTitleBarInfo(hwnd: CValuesRef<*>?, pti: CValuesRef<*>?): Int = memScoped { GetTitleBarInfo(hwnd?.getPointer(this), pti?.getPointer(this)) }

fun GetMenuBarInfo(hwnd: CPointer<*>?, idObject: Int, idItem: Int, pmbi: CPointer<*>?): Int = proc(procs, 378, "USER32.dll", "GetMenuBarInfo").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hwnd), idObject, idItem, address(pmbi))

fun GetMenuBarInfo(hwnd: CValuesRef<*>?, idObject: Int, idItem: Int, pmbi: CValuesRef<*>?): Int = memScoped { GetMenuBarInfo(hwnd?.getPointer(this), idObject, idItem, pmbi?.getPointer(this)) }

fun GetScrollBarInfo(hwnd: CPointer<*>?, idObject: Int, psbi: CPointer<*>?): Int = proc(procs, 379, "USER32.dll", "GetScrollBarInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hwnd), idObject, address(psbi))

fun GetScrollBarInfo(hwnd: CValuesRef<*>?, idObject: Int, psbi: CValuesRef<*>?): Int = memScoped { GetScrollBarInfo(hwnd?.getPointer(this), idObject, psbi?.getPointer(this)) }

fun GetAncestor(hwnd: CPointer<*>?, gaFlags: UInt): COpaquePointer? = proc(procs, 380, "USER32.dll", "GetAncestor").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hwnd), gaFlags.toInt()).toCPointer<COpaque>()

fun GetAncestor(hwnd: CValuesRef<*>?, gaFlags: UInt): COpaquePointer? = memScoped { GetAncestor(hwnd?.getPointer(this), gaFlags) }

fun RealChildWindowFromPoint(hwndParent: CPointer<*>?, ptParentClientCoords: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { proc(procs, 381, "USER32.dll", "RealChildWindowFromPoint").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hwndParent), byValue(ptParentClientCoords.getPointer(this), sizeOf<platform.windows.POINT>())).toCPointer<COpaque>() }

fun RealChildWindowFromPoint(hwndParent: CValuesRef<*>?, ptParentClientCoords: CValue<platform.windows.POINT>): COpaquePointer? = memScoped { RealChildWindowFromPoint(hwndParent?.getPointer(this), ptParentClientCoords) }

fun RealGetWindowClassA(hwnd: CPointer<*>?, ptszClassName: CPointer<*>?, cchClassNameMax: UInt): UInt = proc(procs, 382, "USER32.dll", "RealGetWindowClassA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(ptszClassName), cchClassNameMax.toInt()).toUInt()

fun RealGetWindowClassA(hwnd: CValuesRef<*>?, ptszClassName: CValuesRef<*>?, cchClassNameMax: UInt): UInt = memScoped { RealGetWindowClassA(hwnd?.getPointer(this), ptszClassName?.getPointer(this), cchClassNameMax) }

fun RealGetWindowClassW(hwnd: CPointer<*>?, ptszClassName: CPointer<*>?, cchClassNameMax: UInt): UInt = proc(procs, 383, "USER32.dll", "RealGetWindowClassW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(ptszClassName), cchClassNameMax.toInt()).toUInt()

fun RealGetWindowClassW(hwnd: CValuesRef<*>?, ptszClassName: CValuesRef<*>?, cchClassNameMax: UInt): UInt = memScoped { RealGetWindowClassW(hwnd?.getPointer(this), ptszClassName?.getPointer(this), cchClassNameMax) }

fun GetAltTabInfoA(hwnd: CPointer<*>?, iItem: Int, pati: CPointer<*>?, pszItemText: CPointer<*>?, cchItemText: UInt): Int = proc(procs, 384, "USER32.dll", "GetAltTabInfoA").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(hwnd), iItem, address(pati), address(pszItemText), cchItemText.toInt())

fun GetAltTabInfoA(hwnd: CValuesRef<*>?, iItem: Int, pati: CValuesRef<*>?, pszItemText: CValuesRef<*>?, cchItemText: UInt): Int = memScoped { GetAltTabInfoA(hwnd?.getPointer(this), iItem, pati?.getPointer(this), pszItemText?.getPointer(this), cchItemText) }

fun GetAltTabInfoW(hwnd: CPointer<*>?, iItem: Int, pati: CPointer<*>?, pszItemText: CPointer<*>?, cchItemText: UInt): Int = proc(procs, 385, "USER32.dll", "GetAltTabInfoW").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(hwnd), iItem, address(pati), address(pszItemText), cchItemText.toInt())

fun GetAltTabInfoW(hwnd: CValuesRef<*>?, iItem: Int, pati: CValuesRef<*>?, pszItemText: CValuesRef<*>?, cchItemText: UInt): Int = memScoped { GetAltTabInfoW(hwnd?.getPointer(this), iItem, pati?.getPointer(this), pszItemText?.getPointer(this), cchItemText) }

fun RegisterTouchpadCapableWindow(hWnd: CPointer<*>?, fEnable: Int): Int = proc(procs, 386, "USER32.dll", "RegisterTouchpadCapableWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), fEnable)

fun RegisterTouchpadCapableWindow(hWnd: CValuesRef<*>?, fEnable: Int): Int = memScoped { RegisterTouchpadCapableWindow(hWnd?.getPointer(this), fEnable) }

fun RegisterTouchpadCapableThread(fEnable: Int): Int = proc(procs, 387, "USER32.dll", "RegisterTouchpadCapableThread").toCPointer<CFunction<(Int) -> Int>>()!!(fEnable)

fun SetMaxTouchpadSensitivity(maxSensitivity: Int): Int = proc(procs, 388, "USER32.dll", "SetMaxTouchpadSensitivity").toCPointer<CFunction<(Int) -> Int>>()!!(maxSensitivity)

fun ChangeWindowMessageFilter(message: UInt, dwFlag: UInt): Int = proc(procs, 389, "USER32.dll", "ChangeWindowMessageFilter").toCPointer<CFunction<(Int, Int) -> Int>>()!!(message.toInt(), dwFlag.toInt())

fun ChangeWindowMessageFilterEx(hwnd: CPointer<*>?, message: UInt, action: UInt, pChangeFilterStruct: CPointer<*>?): Int = proc(procs, 390, "USER32.dll", "ChangeWindowMessageFilterEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hwnd), message.toInt(), action.toInt(), address(pChangeFilterStruct))

fun ChangeWindowMessageFilterEx(hwnd: CValuesRef<*>?, message: UInt, action: UInt, pChangeFilterStruct: CValuesRef<*>?): Int = memScoped { ChangeWindowMessageFilterEx(hwnd?.getPointer(this), message, action, pChangeFilterStruct?.getPointer(this)) }

fun ConvertToInterceptWindow(topLevelWindow: CPointer<*>?): Int = proc(procs, 391, "USER32.dll", "ConvertToInterceptWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(topLevelWindow))

fun ConvertToInterceptWindow(topLevelWindow: CValuesRef<*>?): Int = memScoped { ConvertToInterceptWindow(topLevelWindow?.getPointer(this)) }

fun IsInterceptWindow(topLevelWindow: CPointer<*>?, isIntercept: CPointer<*>?): Int = proc(procs, 392, "USER32.dll", "IsInterceptWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(topLevelWindow), address(isIntercept))

fun IsInterceptWindow(topLevelWindow: CValuesRef<*>?, isIntercept: CValuesRef<*>?): Int = memScoped { IsInterceptWindow(topLevelWindow?.getPointer(this), isIntercept?.getPointer(this)) }

fun ApplyWindowAction(hwnd: CPointer<*>?, pAction: CPointer<*>?): Int = proc(procs, 393, "USER32.dll", "ApplyWindowAction").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pAction))

fun ApplyWindowAction(hwnd: CValuesRef<*>?, pAction: CValuesRef<*>?): Int = memScoped { ApplyWindowAction(hwnd?.getPointer(this), pAction?.getPointer(this)) }

fun SetAdditionalForegroundBoostProcesses(topLevelWindow: CPointer<*>?, processHandleCount: UInt, processHandleArray: CPointer<*>?): Int = proc(procs, 394, "USER32.dll", "SetAdditionalForegroundBoostProcesses").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(topLevelWindow), processHandleCount.toInt(), address(processHandleArray))

fun SetAdditionalForegroundBoostProcesses(topLevelWindow: CValuesRef<*>?, processHandleCount: UInt, processHandleArray: CValuesRef<*>?): Int = memScoped { SetAdditionalForegroundBoostProcesses(topLevelWindow?.getPointer(this), processHandleCount, processHandleArray?.getPointer(this)) }

fun RegisterForTooltipDismissNotification(hWnd: CPointer<*>?, tdFlags: Int): Int = proc(procs, 395, "USER32.dll", "RegisterForTooltipDismissNotification").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), tdFlags)

fun RegisterForTooltipDismissNotification(hWnd: CValuesRef<*>?, tdFlags: Int): Int = memScoped { RegisterForTooltipDismissNotification(hWnd?.getPointer(this), tdFlags) }

fun ConvertPrimaryPointerToMouseDrag(): Int = proc(procs, 396, "USER32.dll", "ConvertPrimaryPointerToMouseDrag").toCPointer<CFunction<() -> Int>>()!!()

fun IsWindowArranged(hwnd: CPointer<*>?): Int = proc(procs, 397, "USER32.dll", "IsWindowArranged").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun IsWindowArranged(hwnd: CValuesRef<*>?): Int = memScoped { IsWindowArranged(hwnd?.getPointer(this)) }

fun GetCurrentMonitorTopologyId(): UInt = proc(procs, 398, "USER32.dll", "GetCurrentMonitorTopologyId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun RegisterCloakedNotification(hwnd: CPointer<*>?, fRegister: Int): Int = proc(procs, 399, "USER32.dll", "RegisterCloakedNotification").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), fRegister)

fun RegisterCloakedNotification(hwnd: CValuesRef<*>?, fRegister: Int): Int = memScoped { RegisterCloakedNotification(hwnd?.getPointer(this), fRegister) }

fun EnterMoveSizeLoop(hwnd: CPointer<*>?, ptCursor: CValue<platform.windows.POINT>, moveSizeCode: Int): Int = memScoped { proc(procs, 400, "USER32.dll", "EnterMoveSizeLoop").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), byValue(ptCursor.getPointer(this), sizeOf<platform.windows.POINT>()), moveSizeCode) }

fun EnterMoveSizeLoop(hwnd: CValuesRef<*>?, ptCursor: CValue<platform.windows.POINT>, moveSizeCode: Int): Int = memScoped { EnterMoveSizeLoop(hwnd?.getPointer(this), ptCursor, moveSizeCode) }

fun CreateResourceIndexer(projectRoot: CPointer<*>?, extensionDllPath: CPointer<*>?, ppResourceIndexer: CPointer<*>?): Int = proc(procs, 401, "MrmSupport.dll", "CreateResourceIndexer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(projectRoot), address(extensionDllPath), address(ppResourceIndexer))

fun CreateResourceIndexer(projectRoot: CValuesRef<*>?, extensionDllPath: CValuesRef<*>?, ppResourceIndexer: CValuesRef<*>?): Int = memScoped { CreateResourceIndexer(projectRoot?.getPointer(this), extensionDllPath?.getPointer(this), ppResourceIndexer?.getPointer(this)) }

fun DestroyResourceIndexer(resourceIndexer: CPointer<*>?): Unit = proc(procs, 402, "MrmSupport.dll", "DestroyResourceIndexer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(resourceIndexer))

fun DestroyResourceIndexer(resourceIndexer: CValuesRef<*>?): Unit = memScoped { DestroyResourceIndexer(resourceIndexer?.getPointer(this)) }

fun IndexFilePath(resourceIndexer: CPointer<*>?, filePath: CPointer<*>?, ppResourceUri: CPointer<*>?, pQualifierCount: CPointer<*>?, ppQualifiers: CPointer<*>?): Int = proc(procs, 403, "MrmSupport.dll", "IndexFilePath").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(resourceIndexer), address(filePath), address(ppResourceUri), address(pQualifierCount), address(ppQualifiers))

fun IndexFilePath(resourceIndexer: CValuesRef<*>?, filePath: CValuesRef<*>?, ppResourceUri: CValuesRef<*>?, pQualifierCount: CValuesRef<*>?, ppQualifiers: CValuesRef<*>?): Int = memScoped { IndexFilePath(resourceIndexer?.getPointer(this), filePath?.getPointer(this), ppResourceUri?.getPointer(this), pQualifierCount?.getPointer(this), ppQualifiers?.getPointer(this)) }

fun DestroyIndexedResults(resourceUri: CPointer<*>?, qualifierCount: UInt, qualifiers: CPointer<*>?): Unit = proc(procs, 404, "MrmSupport.dll", "DestroyIndexedResults").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(resourceUri), qualifierCount.toInt(), address(qualifiers))

fun DestroyIndexedResults(resourceUri: CValuesRef<*>?, qualifierCount: UInt, qualifiers: CValuesRef<*>?): Unit = memScoped { DestroyIndexedResults(resourceUri?.getPointer(this), qualifierCount, qualifiers?.getPointer(this)) }

fun MrmCreateResourceIndexer(packageFamilyName: CPointer<*>?, projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, indexer: CPointer<*>?): Int = proc(procs, 405, "MrmSupport.dll", "MrmCreateResourceIndexer").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(packageFamilyName), address(projectRoot), platformVersion, address(defaultQualifiers), address(indexer))

fun MrmCreateResourceIndexer(packageFamilyName: CValuesRef<*>?, projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexer(packageFamilyName?.getPointer(this), projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), indexer?.getPointer(this)) }

fun MrmCreateResourceIndexerFromPreviousSchemaFile(projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, schemaFile: CPointer<*>?, indexer: CPointer<*>?): Int = proc(procs, 406, "MrmSupport.dll", "MrmCreateResourceIndexerFromPreviousSchemaFile").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(projectRoot), platformVersion, address(defaultQualifiers), address(schemaFile), address(indexer))

fun MrmCreateResourceIndexerFromPreviousSchemaFile(projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, schemaFile: CValuesRef<*>?, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexerFromPreviousSchemaFile(projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), schemaFile?.getPointer(this), indexer?.getPointer(this)) }

fun MrmCreateResourceIndexerFromPreviousPriFile(projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, priFile: CPointer<*>?, indexer: CPointer<*>?): Int = proc(procs, 407, "MrmSupport.dll", "MrmCreateResourceIndexerFromPreviousPriFile").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(projectRoot), platformVersion, address(defaultQualifiers), address(priFile), address(indexer))

fun MrmCreateResourceIndexerFromPreviousPriFile(projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, priFile: CValuesRef<*>?, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexerFromPreviousPriFile(projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), priFile?.getPointer(this), indexer?.getPointer(this)) }

fun MrmCreateResourceIndexerFromPreviousSchemaData(projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, schemaXmlData: CPointer<*>?, schemaXmlSize: UInt, indexer: CPointer<*>?): Int = proc(procs, 408, "MrmSupport.dll", "MrmCreateResourceIndexerFromPreviousSchemaData").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(projectRoot), platformVersion, address(defaultQualifiers), address(schemaXmlData), schemaXmlSize.toInt(), address(indexer))

fun MrmCreateResourceIndexerFromPreviousSchemaData(projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, schemaXmlData: CValuesRef<*>?, schemaXmlSize: UInt, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexerFromPreviousSchemaData(projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), schemaXmlData?.getPointer(this), schemaXmlSize, indexer?.getPointer(this)) }

fun MrmCreateResourceIndexerFromPreviousPriData(projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, priData: CPointer<*>?, priSize: UInt, indexer: CPointer<*>?): Int = proc(procs, 409, "MrmSupport.dll", "MrmCreateResourceIndexerFromPreviousPriData").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(projectRoot), platformVersion, address(defaultQualifiers), address(priData), priSize.toInt(), address(indexer))

fun MrmCreateResourceIndexerFromPreviousPriData(projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, priData: CValuesRef<*>?, priSize: UInt, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexerFromPreviousPriData(projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), priData?.getPointer(this), priSize, indexer?.getPointer(this)) }

fun MrmCreateResourceIndexerWithFlags(packageFamilyName: CPointer<*>?, projectRoot: CPointer<*>?, platformVersion: Int, defaultQualifiers: CPointer<*>?, flags: Int, indexer: CPointer<*>?): Int = proc(procs, 410, "MrmSupport.dll", "MrmCreateResourceIndexerWithFlags").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(packageFamilyName), address(projectRoot), platformVersion, address(defaultQualifiers), flags, address(indexer))

fun MrmCreateResourceIndexerWithFlags(packageFamilyName: CValuesRef<*>?, projectRoot: CValuesRef<*>?, platformVersion: Int, defaultQualifiers: CValuesRef<*>?, flags: Int, indexer: CValuesRef<*>?): Int = memScoped { MrmCreateResourceIndexerWithFlags(packageFamilyName?.getPointer(this), projectRoot?.getPointer(this), platformVersion, defaultQualifiers?.getPointer(this), flags, indexer?.getPointer(this)) }

fun MrmIndexString(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CPointer<*>?, resourceString: CPointer<*>?, qualifiers: CPointer<*>?): Int = memScoped { proc(procs, 411, "MrmSupport.dll", "MrmIndexString").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(resourceUri), address(resourceString), address(qualifiers)) }

fun MrmIndexString(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CValuesRef<*>?, resourceString: CValuesRef<*>?, qualifiers: CValuesRef<*>?): Int = memScoped { MrmIndexString(indexer, resourceUri?.getPointer(this), resourceString?.getPointer(this), qualifiers?.getPointer(this)) }

fun MrmIndexEmbeddedData(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CPointer<*>?, embeddedData: CPointer<*>?, embeddedDataSize: UInt, qualifiers: CPointer<*>?): Int = memScoped { proc(procs, 412, "MrmSupport.dll", "MrmIndexEmbeddedData").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(resourceUri), address(embeddedData), embeddedDataSize.toInt(), address(qualifiers)) }

fun MrmIndexEmbeddedData(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CValuesRef<*>?, embeddedData: CValuesRef<*>?, embeddedDataSize: UInt, qualifiers: CValuesRef<*>?): Int = memScoped { MrmIndexEmbeddedData(indexer, resourceUri?.getPointer(this), embeddedData?.getPointer(this), embeddedDataSize, qualifiers?.getPointer(this)) }

fun MrmIndexFile(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CPointer<*>?, filePath: CPointer<*>?, qualifiers: CPointer<*>?): Int = memScoped { proc(procs, 413, "MrmSupport.dll", "MrmIndexFile").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(resourceUri), address(filePath), address(qualifiers)) }

fun MrmIndexFile(indexer: CValue<MrmResourceIndexerHandle>, resourceUri: CValuesRef<*>?, filePath: CValuesRef<*>?, qualifiers: CValuesRef<*>?): Int = memScoped { MrmIndexFile(indexer, resourceUri?.getPointer(this), filePath?.getPointer(this), qualifiers?.getPointer(this)) }

fun MrmIndexFileAutoQualifiers(indexer: CValue<MrmResourceIndexerHandle>, filePath: CPointer<*>?): Int = memScoped { proc(procs, 414, "MrmSupport.dll", "MrmIndexFileAutoQualifiers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(filePath)) }

fun MrmIndexFileAutoQualifiers(indexer: CValue<MrmResourceIndexerHandle>, filePath: CValuesRef<*>?): Int = memScoped { MrmIndexFileAutoQualifiers(indexer, filePath?.getPointer(this)) }

fun MrmIndexResourceContainerAutoQualifiers(indexer: CValue<MrmResourceIndexerHandle>, containerPath: CPointer<*>?): Int = memScoped { proc(procs, 415, "MrmSupport.dll", "MrmIndexResourceContainerAutoQualifiers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(containerPath)) }

fun MrmIndexResourceContainerAutoQualifiers(indexer: CValue<MrmResourceIndexerHandle>, containerPath: CValuesRef<*>?): Int = memScoped { MrmIndexResourceContainerAutoQualifiers(indexer, containerPath?.getPointer(this)) }

fun MrmCreateResourceFile(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, outputDirectory: CPointer<*>?): Int = memScoped { proc(procs, 416, "MrmSupport.dll", "MrmCreateResourceFile").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), packagingMode, packagingOptions, address(outputDirectory)) }

fun MrmCreateResourceFile(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, outputDirectory: CValuesRef<*>?): Int = memScoped { MrmCreateResourceFile(indexer, packagingMode, packagingOptions, outputDirectory?.getPointer(this)) }

fun MrmCreateResourceFileWithChecksum(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, checksum: UInt, outputDirectory: CPointer<*>?): Int = memScoped { proc(procs, 417, "MrmSupport.dll", "MrmCreateResourceFileWithChecksum").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), packagingMode, packagingOptions, checksum.toInt(), address(outputDirectory)) }

fun MrmCreateResourceFileWithChecksum(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, checksum: UInt, outputDirectory: CValuesRef<*>?): Int = memScoped { MrmCreateResourceFileWithChecksum(indexer, packagingMode, packagingOptions, checksum, outputDirectory?.getPointer(this)) }

fun MrmCreateResourceFileInMemory(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, outputPriData: CPointer<*>?, outputPriSize: CPointer<*>?): Int = memScoped { proc(procs, 418, "MrmSupport.dll", "MrmCreateResourceFileInMemory").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), packagingMode, packagingOptions, address(outputPriData), address(outputPriSize)) }

fun MrmCreateResourceFileInMemory(indexer: CValue<MrmResourceIndexerHandle>, packagingMode: Int, packagingOptions: Int, outputPriData: CValuesRef<*>?, outputPriSize: CValuesRef<*>?): Int = memScoped { MrmCreateResourceFileInMemory(indexer, packagingMode, packagingOptions, outputPriData?.getPointer(this), outputPriSize?.getPointer(this)) }

fun MrmPeekResourceIndexerMessages(handle: CValue<MrmResourceIndexerHandle>, messages: CPointer<*>?, numMsgs: CPointer<*>?): Int = memScoped { proc(procs, 419, "MrmSupport.dll", "MrmPeekResourceIndexerMessages").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(handle.getPointer(this), sizeOf<MrmResourceIndexerHandle>()), address(messages), address(numMsgs)) }

fun MrmPeekResourceIndexerMessages(handle: CValue<MrmResourceIndexerHandle>, messages: CValuesRef<*>?, numMsgs: CValuesRef<*>?): Int = memScoped { MrmPeekResourceIndexerMessages(handle, messages?.getPointer(this), numMsgs?.getPointer(this)) }

fun MrmDestroyIndexerAndMessages(indexer: CValue<MrmResourceIndexerHandle>): Int = memScoped { proc(procs, 420, "MrmSupport.dll", "MrmDestroyIndexerAndMessages").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(indexer.getPointer(this), sizeOf<MrmResourceIndexerHandle>())) }

fun MrmFreeMemory(data: CPointer<*>?): Int = proc(procs, 421, "MrmSupport.dll", "MrmFreeMemory").toCPointer<CFunction<(Long) -> Int>>()!!(address(data))

fun MrmFreeMemory(data: CValuesRef<*>?): Int = memScoped { MrmFreeMemory(data?.getPointer(this)) }

fun MrmDumpPriFile(indexFileName: CPointer<*>?, schemaPriFile: CPointer<*>?, dumpType: Int, outputXmlFile: CPointer<*>?): Int = proc(procs, 422, "MrmSupport.dll", "MrmDumpPriFile").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(indexFileName), address(schemaPriFile), dumpType, address(outputXmlFile))

fun MrmDumpPriFile(indexFileName: CValuesRef<*>?, schemaPriFile: CValuesRef<*>?, dumpType: Int, outputXmlFile: CValuesRef<*>?): Int = memScoped { MrmDumpPriFile(indexFileName?.getPointer(this), schemaPriFile?.getPointer(this), dumpType, outputXmlFile?.getPointer(this)) }

fun MrmDumpPriFileInMemory(indexFileName: CPointer<*>?, schemaPriFile: CPointer<*>?, dumpType: Int, outputXmlData: CPointer<*>?, outputXmlSize: CPointer<*>?): Int = proc(procs, 423, "MrmSupport.dll", "MrmDumpPriFileInMemory").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(indexFileName), address(schemaPriFile), dumpType, address(outputXmlData), address(outputXmlSize))

fun MrmDumpPriFileInMemory(indexFileName: CValuesRef<*>?, schemaPriFile: CValuesRef<*>?, dumpType: Int, outputXmlData: CValuesRef<*>?, outputXmlSize: CValuesRef<*>?): Int = memScoped { MrmDumpPriFileInMemory(indexFileName?.getPointer(this), schemaPriFile?.getPointer(this), dumpType, outputXmlData?.getPointer(this), outputXmlSize?.getPointer(this)) }

fun MrmDumpPriDataInMemory(inputPriData: CPointer<*>?, inputPriSize: UInt, schemaPriData: CPointer<*>?, schemaPriSize: UInt, dumpType: Int, outputXmlData: CPointer<*>?, outputXmlSize: CPointer<*>?): Int = proc(procs, 424, "MrmSupport.dll", "MrmDumpPriDataInMemory").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(inputPriData), inputPriSize.toInt(), address(schemaPriData), schemaPriSize.toInt(), dumpType, address(outputXmlData), address(outputXmlSize))

fun MrmDumpPriDataInMemory(inputPriData: CValuesRef<*>?, inputPriSize: UInt, schemaPriData: CValuesRef<*>?, schemaPriSize: UInt, dumpType: Int, outputXmlData: CValuesRef<*>?, outputXmlSize: CValuesRef<*>?): Int = memScoped { MrmDumpPriDataInMemory(inputPriData?.getPointer(this), inputPriSize, schemaPriData?.getPointer(this), schemaPriSize, dumpType, outputXmlData?.getPointer(this), outputXmlSize?.getPointer(this)) }

fun MrmCreateConfig(platformVersion: Int, defaultQualifiers: CPointer<*>?, outputXmlFile: CPointer<*>?): Int = proc(procs, 425, "MrmSupport.dll", "MrmCreateConfig").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(platformVersion, address(defaultQualifiers), address(outputXmlFile))

fun MrmCreateConfig(platformVersion: Int, defaultQualifiers: CValuesRef<*>?, outputXmlFile: CValuesRef<*>?): Int = memScoped { MrmCreateConfig(platformVersion, defaultQualifiers?.getPointer(this), outputXmlFile?.getPointer(this)) }

fun MrmCreateConfigInMemory(platformVersion: Int, defaultQualifiers: CPointer<*>?, outputXmlData: CPointer<*>?, outputXmlSize: CPointer<*>?): Int = proc(procs, 426, "MrmSupport.dll", "MrmCreateConfigInMemory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(platformVersion, address(defaultQualifiers), address(outputXmlData), address(outputXmlSize))

fun MrmCreateConfigInMemory(platformVersion: Int, defaultQualifiers: CValuesRef<*>?, outputXmlData: CValuesRef<*>?, outputXmlSize: CValuesRef<*>?): Int = memScoped { MrmCreateConfigInMemory(platformVersion, defaultQualifiers?.getPointer(this), outputXmlData?.getPointer(this), outputXmlSize?.getPointer(this)) }

fun MrmGetPriFileContentChecksum(priFile: CPointer<*>?, checksum: CPointer<*>?): Int = proc(procs, 427, "MrmSupport.dll", "MrmGetPriFileContentChecksum").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(priFile), address(checksum))

fun MrmGetPriFileContentChecksum(priFile: CValuesRef<*>?, checksum: CValuesRef<*>?): Int = memScoped { MrmGetPriFileContentChecksum(priFile?.getPointer(this), checksum?.getPointer(this)) }

typealias CASCADE_WINDOWS_HOW = UInt

const val MDITILE_SKIPDISABLED: UInt = 0x2u

const val MDITILE_ZORDER: UInt = 0x4u

class CBTACTIVATESTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fMouse: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hWndActive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CBT_CREATEWNDA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpcs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hwndInsertAfter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CBT_CREATEWNDW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpcs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hwndInsertAfter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CHANGEFILTERSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExtStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias CHANGE_WINDOW_MESSAGE_FILTER_FLAGS = UInt

const val MSGFLT_ADD: UInt = 0x1u

const val MSGFLT_REMOVE: UInt = 0x2u

class CLIENTCREATESTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hWindowMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var idFirstChild: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CREATESTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lpCreateParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var style: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwExStyle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class CREATESTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lpCreateParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var style: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwExStyle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class CURSORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hCursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ptScreenPos: platform.windows.POINT get() = memberAt(16L)
}

typealias CURSORINFO_FLAGS = UInt

const val CURSOR_SHOWING: UInt = 0x1u

const val CURSOR_SUPPRESSED: UInt = 0x2u

class CURSORSHAPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var xHotSpot: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var yHotSpot: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbWidth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Planes: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var BitsPixel: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
}

class CWPRETSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lResult: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var message: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CWPSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lParam: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var message: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias CWP_FLAGS = UInt

const val CWP_ALL: UInt = 0x0u

const val CWP_SKIPINVISIBLE: UInt = 0x1u

const val CWP_SKIPDISABLED: UInt = 0x2u

const val CWP_SKIPTRANSPARENT: UInt = 0x4u

class DEBUGHOOKINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var idThread: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var idThreadInstaller: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var code: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DEVICE_EVENT_BECOMING_READY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Estimated100msToReady: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DEVICE_EVENT_EXTERNAL_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceClass: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ButtonStatus: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Request: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var SystemTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class DEVICE_EVENT_GENERIC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var EventNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DEVICE_EVENT_MOUNT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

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
    var FileSystemNameLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FileSystemNameOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DEVICE_EVENT_RBC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var EventNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SenseQualifier: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var SenseCode: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var SenseKey: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var Information: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DEV_BROADCAST_DEVICEINTERFACE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dbcc_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcc_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcc_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dbcc_classguid: GUID get() = memberAt(12L)
    val dbcc_name: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class DEV_BROADCAST_DEVICEINTERFACE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dbcc_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcc_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcc_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dbcc_classguid: GUID get() = memberAt(12L)
    val dbcc_name: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class DEV_BROADCAST_DEVNODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dbcd_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcd_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcd_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbcd_devnode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DEV_BROADCAST_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dbch_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbch_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbch_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbch_handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dbch_hdevnotify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val dbch_eventguid: GUID get() = memberAt(32L)
    var dbch_nameoffset: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val dbch_data: CPointer<UByteVar> get() = arrayMemberAt(52L)
}

class DEV_BROADCAST_HANDLE32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var dbch_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbch_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbch_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbch_handle: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dbch_hdevnotify: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val dbch_eventguid: GUID get() = memberAt(20L)
    var dbch_nameoffset: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val dbch_data: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class DEV_BROADCAST_HANDLE64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dbch_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbch_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbch_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbch_handle: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dbch_hdevnotify: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val dbch_eventguid: GUID get() = memberAt(32L)
    var dbch_nameoffset: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val dbch_data: CPointer<UByteVar> get() = arrayMemberAt(52L)
}

class DEV_BROADCAST_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dbch_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbch_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbch_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias DEV_BROADCAST_HDR_DEVICE_TYPE = UInt

const val DBT_DEVTYP_DEVICEINTERFACE: UInt = 0x5u

const val DBT_DEVTYP_HANDLE: UInt = 0x6u

const val DBT_DEVTYP_OEM: UInt = 0x0u

const val DBT_DEVTYP_PORT: UInt = 0x3u

const val DBT_DEVTYP_VOLUME: UInt = 0x2u

class DEV_BROADCAST_NET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dbcn_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcn_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcn_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbcn_resource: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dbcn_flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DEV_BROADCAST_OEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dbco_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbco_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbco_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbco_identifier: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dbco_suppfunc: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DEV_BROADCAST_PORT_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dbcp_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcp_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcp_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dbcp_name: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class DEV_BROADCAST_PORT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dbcp_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcp_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcp_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dbcp_name: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class DEV_BROADCAST_VOLUME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dbcv_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcv_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcv_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dbcv_unitmask: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dbcv_flags: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

typealias DEV_BROADCAST_VOLUME_FLAGS = UShort

const val DBTF_MEDIA: UShort = 1u

const val DBTF_NET: UShort = 2u

class DISK_HEALTH_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val DeviceGuid: GUID get() = memberAt(0L)
}

typealias DI_FLAGS = UInt

const val DI_MASK: UInt = 0x1u

const val DI_IMAGE: UInt = 0x2u

const val DI_NORMAL: UInt = 0x3u

const val DI_COMPAT: UInt = 0x4u

const val DI_DEFAULTSIZE: UInt = 0x8u

const val DI_NOMIRROR: UInt = 0x10u

class DLGITEMTEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var style: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwExtendedStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var x: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var y: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    var cx: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var cy: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var id: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class DLGTEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var style: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwExtendedStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cdit: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var x: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    var y: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var cx: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var cy: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
}

class DROPSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hwndSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hwndSink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wFmt: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val ptDrop: platform.windows.POINT get() = memberAt(32L)
    var dwControlData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias EDIT_CONTROL_FEATURE = Int

const val EDIT_CONTROL_FEATURE_ENTERPRISE_DATA_PROTECTION_PASTE_SUPPORT: Int = 0

const val EDIT_CONTROL_FEATURE_PASTE_NOTIFICATIONS: Int = 1

class EVENTMSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var message: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var paramL: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var paramH: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class FLASHWINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias FLASHWINFO_FLAGS = UInt

const val FLASHW_ALL: UInt = 0x3u

const val FLASHW_CAPTION: UInt = 0x1u

const val FLASHW_STOP: UInt = 0x0u

const val FLASHW_TIMER: UInt = 0x4u

const val FLASHW_TIMERNOFG: UInt = 0xcu

const val FLASHW_TRAY: UInt = 0x2u

typealias FOREGROUND_WINDOW_LOCK_CODE = UInt

const val LSFW_LOCK: UInt = 0x1u

const val LSFW_UNLOCK: UInt = 0x2u

class FRAME_MARGIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var left: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var right: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var top: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var bottom: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
}

typealias GDI_IMAGE_TYPE = UInt

const val IMAGE_BITMAP: UInt = 0x0u

const val IMAGE_CURSOR: UInt = 0x2u

const val IMAGE_ICON: UInt = 0x1u

class GETCLIPBMETADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IsDelayRendered: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var IsSynthetic: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias GET_ANCESTOR_FLAGS = UInt

const val GA_PARENT: UInt = 0x1u

const val GA_ROOT: UInt = 0x2u

const val GA_ROOTOWNER: UInt = 0x3u

typealias GET_CLASS_LONG_INDEX = Int

const val GCW_ATOM: Int = -32

const val GCL_CBCLSEXTRA: Int = -20

const val GCL_CBWNDEXTRA: Int = -18

const val GCL_HBRBACKGROUND: Int = -10

const val GCL_HCURSOR: Int = -12

const val GCL_HICON: Int = -14

const val GCL_HICONSM: Int = -34

const val GCL_HMODULE: Int = -16

const val GCL_MENUNAME: Int = -8

const val GCL_STYLE: Int = -26

const val GCL_WNDPROC: Int = -24

const val GCLP_HBRBACKGROUND: Int = -10

const val GCLP_HCURSOR: Int = -12

const val GCLP_HICON: Int = -14

const val GCLP_HICONSM: Int = -34

const val GCLP_HMODULE: Int = -16

const val GCLP_MENUNAME: Int = -8

const val GCLP_WNDPROC: Int = -24

typealias GET_MENU_DEFAULT_ITEM_FLAGS = UInt

const val GMDI_GOINTOPOPUPS: UInt = 0x2u

const val GMDI_USEDISABLED: UInt = 0x1u

typealias GET_WINDOW_CMD = UInt

const val GW_CHILD: UInt = 0x5u

const val GW_ENABLEDPOPUP: UInt = 0x6u

const val GW_HWNDFIRST: UInt = 0x0u

const val GW_HWNDLAST: UInt = 0x1u

const val GW_HWNDNEXT: UInt = 0x2u

const val GW_HWNDPREV: UInt = 0x3u

const val GW_OWNER: UInt = 0x4u

class GUID_IO_DISK_CLONE_ARRIVAL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var DiskNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class GUITHREADINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndActive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hwndFocus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hwndCapture: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hwndMenuOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hwndMoveSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hwndCaret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val rcCaret: platform.windows.RECT get() = memberAt(56L)
}

typealias GUITHREADINFO_FLAGS = UInt

const val GUI_CARETBLINKING: UInt = 0x1u

const val GUI_INMENUMODE: UInt = 0x4u

const val GUI_INMOVESIZE: UInt = 0x2u

const val GUI_POPUPMENUMODE: UInt = 0x10u

const val GUI_SYSTEMMENUMODE: UInt = 0x8u

typealias HACCEL = COpaquePointer?

typealias HANDEDNESS = Int

const val HANDEDNESS_LEFT: Int = 0

const val HANDEDNESS_RIGHT: Int = 1

class HARDWAREHOOKSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var message: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias HCURSOR = COpaquePointer?

typealias HDEVNOTIFY = COpaquePointer?

typealias HDWP = COpaquePointer?

typealias HHOOK = COpaquePointer?

typealias HICON = COpaquePointer?

typealias HMENU = COpaquePointer?

class ICONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var fIcon: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var xHotspot: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var yHotspot: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hbmMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hbmColor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ICONINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fIcon: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var xHotspot: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var yHotspot: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hbmMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hbmColor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wResID: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    val szModName: CPointer<ByteVar> get() = arrayMemberAt(34L)
    val szResName: CPointer<ByteVar> get() = arrayMemberAt(294L)
}

class ICONINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fIcon: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var xHotspot: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var yHotspot: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hbmMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hbmColor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wResID: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    val szModName: CPointer<UShortVar> get() = arrayMemberAt(34L)
    val szResName: CPointer<UShortVar> get() = arrayMemberAt(554L)
}

class ICONMETRICSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iHorzSpacing: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iVertSpacing: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iTitleWrap: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val lfFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(16L)
}

class ICONMETRICSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iHorzSpacing: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iVertSpacing: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iTitleWrap: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val lfFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(16L)
}

typealias IMAGE_FLAGS = UInt

const val LR_CREATEDIBSECTION: UInt = 0x2000u

const val LR_DEFAULTCOLOR: UInt = 0x0u

const val LR_DEFAULTSIZE: UInt = 0x40u

const val LR_LOADFROMFILE: UInt = 0x10u

const val LR_LOADMAP3DCOLORS: UInt = 0x1000u

const val LR_LOADTRANSPARENT: UInt = 0x20u

const val LR_MONOCHROME: UInt = 0x1u

const val LR_SHARED: UInt = 0x8000u

const val LR_VGACOLOR: UInt = 0x80u

const val LR_COPYDELETEORG: UInt = 0x8u

const val LR_COPYFROMRESOURCE: UInt = 0x4000u

const val LR_COPYRETURNORG: UInt = 0x4u

class IndexedResourceQualifier(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class KBDLLHOOKSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var vkCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var scanCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias KBDLLHOOKSTRUCT_FLAGS = UInt

const val LLKHF_EXTENDED: UInt = 0x1u

const val LLKHF_ALTDOWN: UInt = 0x20u

const val LLKHF_UP: UInt = 0x80u

const val LLKHF_INJECTED: UInt = 0x10u

const val LLKHF_LOWER_IL_INJECTED: UInt = 0x2u

typealias LAYERED_WINDOW_ATTRIBUTES_FLAGS = UInt

const val LWA_ALPHA: UInt = 0x2u

const val LWA_COLORKEY: UInt = 0x1u

typealias LEGACY_TOUCHPAD_FEATURES = Int

const val LEGACY_TOUCHPAD_FEATURE_NONE: Int = 0

const val LEGACY_TOUCHPAD_FEATURE_ENABLE_DISABLE: Int = 1

const val LEGACY_TOUCHPAD_FEATURE_REVERSE_SCROLL_DIRECTION: Int = 4

class MDICREATESTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var szClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var style: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class MDICREATESTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var szClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var style: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class MDINEXTMENU(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hmenuIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hmenuNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hwndNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MENUBARINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcBar: platform.windows.RECT get() = memberAt(4L)
    var hMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hwndMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var _bitfield: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class MENUEX_TEMPLATE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var wVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwHelpId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MENUEX_TEMPLATE_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val szText: CPointer<UShortVar> get() = arrayMemberAt(14L)
}

class MENUGETOBJECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uPos: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hmenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var riid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias MENUGETOBJECTINFO_FLAGS = UInt

const val MNGOF_BOTTOMGAP: UInt = 0x2u

const val MNGOF_TOPGAP: UInt = 0x1u

class MENUINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cyMax: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hbrBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwContextHelpID: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwMenuData: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias MENUINFO_MASK = UInt

const val MIM_APPLYTOSUBMENUS: UInt = 0x80000000u

const val MIM_BACKGROUND: UInt = 0x2u

const val MIM_HELPID: UInt = 0x4u

const val MIM_MAXHEIGHT: UInt = 0x1u

const val MIM_MENUDATA: UInt = 0x8u

const val MIM_STYLE: UInt = 0x10u

typealias MENUINFO_STYLE = UInt

const val MNS_AUTODISMISS: UInt = 0x10000000u

const val MNS_CHECKORBMP: UInt = 0x4000000u

const val MNS_DRAGDROP: UInt = 0x20000000u

const val MNS_MODELESS: UInt = 0x40000000u

const val MNS_NOCHECK: UInt = 0x80000000u

const val MNS_NOTIFYBYPOS: UInt = 0x8000000u

class MENUITEMINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hSubMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hbmpChecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hbmpUnchecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwItemData: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var dwTypeData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cch: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var hbmpItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class MENUITEMINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hSubMenu: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hbmpChecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hbmpUnchecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwItemData: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var dwTypeData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cch: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var hbmpItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class MENUITEMTEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var mtOption: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var mtID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val mtString: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class MENUITEMTEMPLATEHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var versionNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var offset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class MENUTEMPLATEEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        class _Menu_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(10, 2)

            val mitHeader: MENUITEMTEMPLATEHEADER get() = memberAt(0L)
            val miTemplate: CPointer<MENUITEMTEMPLATE> get() = arrayMemberAt(4L)
        }

        class _MenuEx_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val mexHeader: MENUEX_TEMPLATE_HEADER get() = memberAt(0L)
            val mexItem: CPointer<MENUEX_TEMPLATE_ITEM> get() = arrayMemberAt(8L)
        }

        val Menu: _Menu_e__Struct get() = memberAt(0L)
        val MenuEx: _MenuEx_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias MENU_ITEM_FLAGS = UInt

const val MF_BYCOMMAND: UInt = 0x0u

const val MF_BYPOSITION: UInt = 0x400u

const val MF_BITMAP: UInt = 0x4u

const val MF_CHECKED: UInt = 0x8u

const val MF_DISABLED: UInt = 0x2u

const val MF_ENABLED: UInt = 0x0u

const val MF_GRAYED: UInt = 0x1u

const val MF_MENUBARBREAK: UInt = 0x20u

const val MF_MENUBREAK: UInt = 0x40u

const val MF_OWNERDRAW: UInt = 0x100u

const val MF_POPUP: UInt = 0x10u

const val MF_SEPARATOR: UInt = 0x800u

const val MF_STRING: UInt = 0x0u

const val MF_UNCHECKED: UInt = 0x0u

const val MF_INSERT: UInt = 0x0u

const val MF_CHANGE: UInt = 0x80u

const val MF_APPEND: UInt = 0x100u

const val MF_DELETE: UInt = 0x200u

const val MF_REMOVE: UInt = 0x1000u

const val MF_USECHECKBITMAPS: UInt = 0x200u

const val MF_UNHILITE: UInt = 0x0u

const val MF_HILITE: UInt = 0x80u

const val MF_DEFAULT: UInt = 0x1000u

const val MF_SYSMENU: UInt = 0x2000u

const val MF_HELP: UInt = 0x4000u

const val MF_RIGHTJUSTIFY: UInt = 0x4000u

const val MF_MOUSESELECT: UInt = 0x8000u

const val MF_END: UInt = 0x80u

typealias MENU_ITEM_MASK = UInt

const val MIIM_BITMAP: UInt = 0x80u

const val MIIM_CHECKMARKS: UInt = 0x8u

const val MIIM_DATA: UInt = 0x20u

const val MIIM_FTYPE: UInt = 0x100u

const val MIIM_ID: UInt = 0x2u

const val MIIM_STATE: UInt = 0x1u

const val MIIM_STRING: UInt = 0x40u

const val MIIM_SUBMENU: UInt = 0x4u

const val MIIM_TYPE: UInt = 0x10u

typealias MENU_ITEM_STATE = UInt

const val MFS_GRAYED: UInt = 0x3u

const val MFS_DISABLED: UInt = 0x3u

const val MFS_CHECKED: UInt = 0x8u

const val MFS_HILITE: UInt = 0x80u

const val MFS_ENABLED: UInt = 0x0u

const val MFS_UNCHECKED: UInt = 0x0u

const val MFS_UNHILITE: UInt = 0x0u

const val MFS_DEFAULT: UInt = 0x1000u

typealias MENU_ITEM_TYPE = UInt

const val MFT_BITMAP: UInt = 0x4u

const val MFT_MENUBARBREAK: UInt = 0x20u

const val MFT_MENUBREAK: UInt = 0x40u

const val MFT_OWNERDRAW: UInt = 0x100u

const val MFT_RADIOCHECK: UInt = 0x200u

const val MFT_RIGHTJUSTIFY: UInt = 0x4000u

const val MFT_RIGHTORDER: UInt = 0x2000u

const val MFT_SEPARATOR: UInt = 0x800u

const val MFT_STRING: UInt = 0x0u

typealias MESSAGEBOX_RESULT = Int

const val IDOK: Int = 1

const val IDCANCEL: Int = 2

const val IDABORT: Int = 3

const val IDRETRY: Int = 4

const val IDIGNORE: Int = 5

const val IDYES: Int = 6

const val IDNO: Int = 7

const val IDCLOSE: Int = 8

const val IDHELP: Int = 9

const val IDTRYAGAIN: Int = 10

const val IDCONTINUE: Int = 11

const val IDASYNC: Int = 32001

const val IDTIMEOUT: Int = 32000

typealias MESSAGEBOX_STYLE = UInt

const val MB_ABORTRETRYIGNORE: UInt = 0x2u

const val MB_CANCELTRYCONTINUE: UInt = 0x6u

const val MB_HELP: UInt = 0x4000u

const val MB_OK: UInt = 0x0u

const val MB_OKCANCEL: UInt = 0x1u

const val MB_RETRYCANCEL: UInt = 0x5u

const val MB_YESNO: UInt = 0x4u

const val MB_YESNOCANCEL: UInt = 0x3u

const val MB_ICONHAND: UInt = 0x10u

const val MB_ICONQUESTION: UInt = 0x20u

const val MB_ICONEXCLAMATION: UInt = 0x30u

const val MB_ICONASTERISK: UInt = 0x40u

const val MB_USERICON: UInt = 0x80u

const val MB_ICONWARNING: UInt = 0x30u

const val MB_ICONERROR: UInt = 0x10u

const val MB_ICONINFORMATION: UInt = 0x40u

const val MB_ICONSTOP: UInt = 0x10u

const val MB_DEFBUTTON1: UInt = 0x0u

const val MB_DEFBUTTON2: UInt = 0x100u

const val MB_DEFBUTTON3: UInt = 0x200u

const val MB_DEFBUTTON4: UInt = 0x300u

const val MB_APPLMODAL: UInt = 0x0u

const val MB_SYSTEMMODAL: UInt = 0x1000u

const val MB_TASKMODAL: UInt = 0x2000u

const val MB_NOFOCUS: UInt = 0x8000u

const val MB_SETFOREGROUND: UInt = 0x10000u

const val MB_DEFAULT_DESKTOP_ONLY: UInt = 0x20000u

const val MB_TOPMOST: UInt = 0x40000u

const val MB_RIGHT: UInt = 0x80000u

const val MB_RTLREADING: UInt = 0x100000u

const val MB_SERVICE_NOTIFICATION: UInt = 0x200000u

const val MB_SERVICE_NOTIFICATION_NT3X: UInt = 0x40000u

const val MB_TYPEMASK: UInt = 0xfu

const val MB_ICONMASK: UInt = 0xf0u

const val MB_DEFMASK: UInt = 0xf00u

const val MB_MODEMASK: UInt = 0x3000u

const val MB_MISCMASK: UInt = 0xc000u

class MESSAGE_RESOURCE_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var LowId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HighId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OffsetToEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MESSAGE_RESOURCE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NumberOfBlocks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Blocks: CPointer<MESSAGE_RESOURCE_BLOCK> get() = arrayMemberAt(4L)
}

class MESSAGE_RESOURCE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Text: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class MINIMIZEDMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iHorzGap: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iVertGap: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iArrange: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias MINIMIZEDMETRICS_ARRANGE = Int

const val ARW_BOTTOMLEFT: Int = 0

const val ARW_BOTTOMRIGHT: Int = 1

const val ARW_TOPLEFT: Int = 2

const val ARW_TOPRIGHT: Int = 3

class MINMAXINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val ptReserved: platform.windows.POINT get() = memberAt(0L)
    val ptMaxSize: platform.windows.POINT get() = memberAt(8L)
    val ptMaxPosition: platform.windows.POINT get() = memberAt(16L)
    val ptMinTrackSize: platform.windows.POINT get() = memberAt(24L)
    val ptMaxTrackSize: platform.windows.POINT get() = memberAt(32L)
}

class MOUSEHOOKSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wHitTestCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class MOUSEHOOKSTRUCTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: MOUSEHOOKSTRUCT get() = memberAt(0L)
    var mouseData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias MOVESIZE_OPERATION = Int

const val MSO_SIZE_LEFT: Int = 1

const val MSO_SIZE_RIGHT: Int = 2

const val MSO_SIZE_TOP: Int = 3

const val MSO_SIZE_TOPLEFT: Int = 4

const val MSO_SIZE_TOPRIGHT: Int = 5

const val MSO_SIZE_BOTTOM: Int = 6

const val MSO_SIZE_BOTTOMLEFT: Int = 7

const val MSO_SIZE_BOTTOMRIGHT: Int = 8

const val MSO_MOVE: Int = 9

class MSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var message: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(36L)
}

class MSGBOXPARAMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpszIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwContextHelpId: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var lpfnMsgBoxCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwLanguageId: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class MSGBOXPARAMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpszIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwContextHelpId: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var lpfnMsgBoxCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwLanguageId: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias MSGFLTINFO_STATUS = UInt

const val MSGFLTINFO_NONE: UInt = 0x0u

const val MSGFLTINFO_ALLOWED_HIGHER: UInt = 0x3u

const val MSGFLTINFO_ALREADYALLOWED_FORWND: UInt = 0x1u

const val MSGFLTINFO_ALREADYDISALLOWED_FORWND: UInt = 0x2u

typealias MSG_WAIT_FOR_MULTIPLE_OBJECTS_EX_FLAGS = UInt

const val MWMO_NONE: UInt = 0x0u

const val MWMO_ALERTABLE: UInt = 0x2u

const val MWMO_INPUTAVAILABLE: UInt = 0x4u

const val MWMO_WAITALL: UInt = 0x1u

class MSLLHOOKSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var mouseData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias MrmDumpType = Int

const val MrmDumpType_Basic: Int = 0

const val MrmDumpType_Detailed: Int = 1

const val MrmDumpType_Schema: Int = 2

typealias MrmIndexerFlags = Int

const val MrmIndexerFlagsNone: Int = 0

const val MrmIndexerFlagsAutoMerge: Int = 1

const val MrmIndexerFlagsCreateContentChecksum: Int = 2

typealias MrmPackagingMode = Int

const val MrmPackagingModeStandaloneFile: Int = 0

const val MrmPackagingModeAutoSplit: Int = 1

const val MrmPackagingModeResourcePack: Int = 2

typealias MrmPackagingOptions = Int

const val MrmPackagingOptionsNone: Int = 0

const val MrmPackagingOptionsOmitSchemaFromResourcePacks: Int = 1

const val MrmPackagingOptionsSplitLanguageVariants: Int = 2

typealias MrmPlatformVersion = Int

const val MrmPlatformVersion_Default: Int = 0

const val MrmPlatformVersion_Windows10_0_0_0: Int = 17432576

const val MrmPlatformVersion_Windows10_0_0_5: Int = 17432581

class MrmResourceIndexerHandle(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MrmResourceIndexerMessage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var severity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var id: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MrmResourceIndexerMessageSeverity = Int

const val MrmResourceIndexerMessageSeverityVerbose: Int = 0

const val MrmResourceIndexerMessageSeverityInfo: Int = 1

const val MrmResourceIndexerMessageSeverityWarning: Int = 2

const val MrmResourceIndexerMessageSeverityError: Int = 3

class NCCALCSIZE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val rgrc: CPointer<platform.windows.RECT> get() = arrayMemberAt(0L)
    var lppos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class NONCLIENTMETRICSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iBorderWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iScrollWidth: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iScrollHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iCaptionWidth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iCaptionHeight: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val lfCaptionFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(24L)
    var iSmCaptionWidth: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var iSmCaptionHeight: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    val lfSmCaptionFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(92L)
    var iMenuWidth: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var iMenuHeight: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
    val lfMenuFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(160L)
    val lfStatusFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(220L)
    val lfMessageFont: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(280L)
    var iPaddedBorderWidth: Int
        get() = memberAt<IntVar>(340L).value
        set(value) {
            memberAt<IntVar>(340L).value = value
        }
}

class NONCLIENTMETRICSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(504, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iBorderWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iScrollWidth: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iScrollHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iCaptionWidth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iCaptionHeight: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val lfCaptionFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(24L)
    var iSmCaptionWidth: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var iSmCaptionHeight: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    val lfSmCaptionFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(124L)
    var iMenuWidth: Int
        get() = memberAt<IntVar>(216L).value
        set(value) {
            memberAt<IntVar>(216L).value = value
        }
    var iMenuHeight: Int
        get() = memberAt<IntVar>(220L).value
        set(value) {
            memberAt<IntVar>(220L).value = value
        }
    val lfMenuFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(224L)
    val lfStatusFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(316L)
    val lfMessageFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(408L)
    var iPaddedBorderWidth: Int
        get() = memberAt<IntVar>(500L).value
        set(value) {
            memberAt<IntVar>(500L).value = value
        }
}

typealias OBJECT_IDENTIFIER = Int

const val OBJID_WINDOW: Int = 0

const val OBJID_SYSMENU: Int = -1

const val OBJID_TITLEBAR: Int = -2

const val OBJID_MENU: Int = -3

const val OBJID_CLIENT: Int = -4

const val OBJID_VSCROLL: Int = -5

const val OBJID_HSCROLL: Int = -6

const val OBJID_SIZEGRIP: Int = -7

const val OBJID_CARET: Int = -8

const val OBJID_CURSOR: Int = -9

const val OBJID_ALERT: Int = -10

const val OBJID_SOUND: Int = -11

const val OBJID_QUERYCLASSNAMEIDX: Int = -12

const val OBJID_NATIVEOM: Int = -16

typealias PEEK_MESSAGE_REMOVE_TYPE = UInt

const val PM_NOREMOVE: UInt = 0x0u

const val PM_REMOVE: UInt = 0x1u

const val PM_NOYIELD: UInt = 0x2u

const val PM_QS_INPUT: UInt = 0x4070000u

const val PM_QS_POSTMESSAGE: UInt = 0x980000u

const val PM_QS_PAINT: UInt = 0x200000u

const val PM_QS_SENDMESSAGE: UInt = 0x400000u

typealias POINTER_INPUT_TYPE = Int

const val PT_POINTER: Int = 1

const val PT_TOUCH: Int = 2

const val PT_PEN: Int = 3

const val PT_MOUSE: Int = 4

const val PT_TOUCHPAD: Int = 5

typealias QUEUE_STATUS_FLAGS = UInt

const val QS_ALLEVENTS: UInt = 0x4bfu

const val QS_ALLINPUT: UInt = 0x4ffu

const val QS_ALLPOSTMESSAGE: UInt = 0x100u

const val QS_HOTKEY: UInt = 0x80u

const val QS_INPUT: UInt = 0x407u

const val QS_KEY: UInt = 0x1u

const val QS_MOUSE: UInt = 0x6u

const val QS_MOUSEBUTTON: UInt = 0x4u

const val QS_MOUSEMOVE: UInt = 0x2u

const val QS_PAINT: UInt = 0x20u

const val QS_POSTMESSAGE: UInt = 0x8u

const val QS_RAWINPUT: UInt = 0x400u

const val QS_SENDMESSAGE: UInt = 0x40u

const val QS_TIMER: UInt = 0x10u

typealias REGISTER_NOTIFICATION_FLAGS = UInt

const val DEVICE_NOTIFY_SERVICE_HANDLE: UInt = 0x1u

const val DEVICE_NOTIFY_CALLBACK: UInt = 0x2u

const val DEVICE_NOTIFY_WINDOW_HANDLE: UInt = 0x0u

const val DEVICE_NOTIFY_ALL_INTERFACE_CLASSES: UInt = 0x4u

class SCROLLBARINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcScrollBar: platform.windows.RECT get() = memberAt(4L)
    var dxyLineButton: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var xyThumbTop: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var xyThumbBottom: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var reserved: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val rgstate: CPointer<UIntVar> get() = arrayMemberAt(36L)
}

typealias SCROLLBAR_COMMAND = Int

const val SB_LINEUP: Int = 0

const val SB_LINELEFT: Int = 0

const val SB_LINEDOWN: Int = 1

const val SB_LINERIGHT: Int = 1

const val SB_PAGEUP: Int = 2

const val SB_PAGELEFT: Int = 2

const val SB_PAGEDOWN: Int = 3

const val SB_PAGERIGHT: Int = 3

const val SB_THUMBPOSITION: Int = 4

const val SB_THUMBTRACK: Int = 5

const val SB_TOP: Int = 6

const val SB_LEFT: Int = 6

const val SB_RIGHT: Int = 7

const val SB_BOTTOM: Int = 7

const val SB_ENDSCROLL: Int = 8

typealias SCROLLBAR_CONSTANTS = Int

const val SB_CTL: Int = 2

const val SB_HORZ: Int = 0

const val SB_VERT: Int = 1

const val SB_BOTH: Int = 3

class SCROLLINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nMin: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var nMax: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var nPage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var nPos: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var nTrackPos: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias SCROLLINFO_MASK = UInt

const val SIF_ALL: UInt = 0x17u

const val SIF_DISABLENOSCROLL: UInt = 0x8u

const val SIF_PAGE: UInt = 0x2u

const val SIF_POS: UInt = 0x4u

const val SIF_RANGE: UInt = 0x1u

const val SIF_TRACKPOS: UInt = 0x10u

typealias SCROLL_WINDOW_FLAGS = UInt

const val SW_SCROLLCHILDREN: UInt = 0x1u

const val SW_INVALIDATE: UInt = 0x2u

const val SW_ERASE: UInt = 0x4u

const val SW_SMOOTHSCROLL: UInt = 0x10u

typealias SEND_MESSAGE_TIMEOUT_FLAGS = UInt

const val SMTO_ABORTIFHUNG: UInt = 0x2u

const val SMTO_BLOCK: UInt = 0x1u

const val SMTO_NORMAL: UInt = 0x0u

const val SMTO_NOTIMEOUTIFNOTHUNG: UInt = 0x8u

const val SMTO_ERRORONEXIT: UInt = 0x20u

typealias SET_WINDOW_POS_FLAGS = UInt

const val SWP_ASYNCWINDOWPOS: UInt = 0x4000u

const val SWP_DEFERERASE: UInt = 0x2000u

const val SWP_DRAWFRAME: UInt = 0x20u

const val SWP_FRAMECHANGED: UInt = 0x20u

const val SWP_HIDEWINDOW: UInt = 0x80u

const val SWP_NOACTIVATE: UInt = 0x10u

const val SWP_NOCOPYBITS: UInt = 0x100u

const val SWP_NOMOVE: UInt = 0x2u

const val SWP_NOOWNERZORDER: UInt = 0x200u

const val SWP_NOREDRAW: UInt = 0x8u

const val SWP_NOREPOSITION: UInt = 0x200u

const val SWP_NOSENDCHANGING: UInt = 0x400u

const val SWP_NOSIZE: UInt = 0x1u

const val SWP_NOZORDER: UInt = 0x4u

const val SWP_SHOWWINDOW: UInt = 0x40u

class SHELLHOOKINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
}

typealias SHOW_WINDOW_CMD = Int

const val SW_HIDE: Int = 0

const val SW_SHOWNORMAL: Int = 1

const val SW_NORMAL: Int = 1

const val SW_SHOWMINIMIZED: Int = 2

const val SW_SHOWMAXIMIZED: Int = 3

const val SW_MAXIMIZE: Int = 3

const val SW_SHOWNOACTIVATE: Int = 4

const val SW_SHOW: Int = 5

const val SW_MINIMIZE: Int = 6

const val SW_SHOWMINNOACTIVE: Int = 7

const val SW_SHOWNA: Int = 8

const val SW_RESTORE: Int = 9

const val SW_SHOWDEFAULT: Int = 10

const val SW_FORCEMINIMIZE: Int = 11

const val SW_MAX: Int = 11

typealias SHOW_WINDOW_STATUS = UInt

const val SW_PARENTCLOSING: UInt = 0x1u

const val SW_OTHERZOOM: UInt = 0x2u

const val SW_PARENTOPENING: UInt = 0x3u

const val SW_OTHERUNZOOM: UInt = 0x4u

class STYLESTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var styleOld: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var styleNew: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SYSTEM_CURSOR_ID = UInt

const val OCR_APPSTARTING: UInt = 0x7f8au

const val OCR_NORMAL: UInt = 0x7f00u

const val OCR_CROSS: UInt = 0x7f03u

const val OCR_HAND: UInt = 0x7f89u

const val OCR_HELP: UInt = 0x7f8bu

const val OCR_IBEAM: UInt = 0x7f01u

const val OCR_NO: UInt = 0x7f88u

const val OCR_SIZEALL: UInt = 0x7f86u

const val OCR_SIZENESW: UInt = 0x7f83u

const val OCR_SIZENS: UInt = 0x7f85u

const val OCR_SIZENWSE: UInt = 0x7f82u

const val OCR_SIZEWE: UInt = 0x7f84u

const val OCR_UP: UInt = 0x7f04u

const val OCR_WAIT: UInt = 0x7f02u

typealias SYSTEM_METRICS_INDEX = Int

const val SM_ARRANGE: Int = 56

const val SM_CLEANBOOT: Int = 67

const val SM_CMONITORS: Int = 80

const val SM_CMOUSEBUTTONS: Int = 43

const val SM_CONVERTIBLESLATEMODE: Int = 8195

const val SM_CXBORDER: Int = 5

const val SM_CXCURSOR: Int = 13

const val SM_CXDLGFRAME: Int = 7

const val SM_CXDOUBLECLK: Int = 36

const val SM_CXDRAG: Int = 68

const val SM_CXEDGE: Int = 45

const val SM_CXFIXEDFRAME: Int = 7

const val SM_CXFOCUSBORDER: Int = 83

const val SM_CXFRAME: Int = 32

const val SM_CXFULLSCREEN: Int = 16

const val SM_CXHSCROLL: Int = 21

const val SM_CXHTHUMB: Int = 10

const val SM_CXICON: Int = 11

const val SM_CXICONSPACING: Int = 38

const val SM_CXMAXIMIZED: Int = 61

const val SM_CXMAXTRACK: Int = 59

const val SM_CXMENUCHECK: Int = 71

const val SM_CXMENUSIZE: Int = 54

const val SM_CXMIN: Int = 28

const val SM_CXMINIMIZED: Int = 57

const val SM_CXMINSPACING: Int = 47

const val SM_CXMINTRACK: Int = 34

const val SM_CXPADDEDBORDER: Int = 92

const val SM_CXSCREEN: Int = 0

const val SM_CXSIZE: Int = 30

const val SM_CXSIZEFRAME: Int = 32

const val SM_CXSMICON: Int = 49

const val SM_CXSMSIZE: Int = 52

const val SM_CXVIRTUALSCREEN: Int = 78

const val SM_CXVSCROLL: Int = 2

const val SM_CYBORDER: Int = 6

const val SM_CYCAPTION: Int = 4

const val SM_CYCURSOR: Int = 14

const val SM_CYDLGFRAME: Int = 8

const val SM_CYDOUBLECLK: Int = 37

const val SM_CYDRAG: Int = 69

const val SM_CYEDGE: Int = 46

const val SM_CYFIXEDFRAME: Int = 8

const val SM_CYFOCUSBORDER: Int = 84

const val SM_CYFRAME: Int = 33

const val SM_CYFULLSCREEN: Int = 17

const val SM_CYHSCROLL: Int = 3

const val SM_CYICON: Int = 12

const val SM_CYICONSPACING: Int = 39

const val SM_CYKANJIWINDOW: Int = 18

const val SM_CYMAXIMIZED: Int = 62

const val SM_CYMAXTRACK: Int = 60

const val SM_CYMENU: Int = 15

const val SM_CYMENUCHECK: Int = 72

const val SM_CYMENUSIZE: Int = 55

const val SM_CYMIN: Int = 29

const val SM_CYMINIMIZED: Int = 58

const val SM_CYMINSPACING: Int = 48

const val SM_CYMINTRACK: Int = 35

const val SM_CYSCREEN: Int = 1

const val SM_CYSIZE: Int = 31

const val SM_CYSIZEFRAME: Int = 33

const val SM_CYSMCAPTION: Int = 51

const val SM_CYSMICON: Int = 50

const val SM_CYSMSIZE: Int = 53

const val SM_CYVIRTUALSCREEN: Int = 79

const val SM_CYVSCROLL: Int = 20

const val SM_CYVTHUMB: Int = 9

const val SM_DBCSENABLED: Int = 42

const val SM_DEBUG: Int = 22

const val SM_DIGITIZER: Int = 94

const val SM_IMMENABLED: Int = 82

const val SM_MAXIMUMTOUCHES: Int = 95

const val SM_MEDIACENTER: Int = 87

const val SM_MENUDROPALIGNMENT: Int = 40

const val SM_MIDEASTENABLED: Int = 74

const val SM_MOUSEPRESENT: Int = 19

const val SM_MOUSEHORIZONTALWHEELPRESENT: Int = 91

const val SM_MOUSEWHEELPRESENT: Int = 75

const val SM_NETWORK: Int = 63

const val SM_PENWINDOWS: Int = 41

const val SM_REMOTECONTROL: Int = 8193

const val SM_REMOTESESSION: Int = 4096

const val SM_SAMEDISPLAYFORMAT: Int = 81

const val SM_SECURE: Int = 44

const val SM_SERVERR2: Int = 89

const val SM_SHOWSOUNDS: Int = 70

const val SM_SHUTTINGDOWN: Int = 8192

const val SM_SLOWMACHINE: Int = 73

const val SM_STARTER: Int = 88

const val SM_SWAPBUTTON: Int = 23

const val SM_SYSTEMDOCKED: Int = 8196

const val SM_TABLETPC: Int = 86

const val SM_XVIRTUALSCREEN: Int = 76

const val SM_YVIRTUALSCREEN: Int = 77

typealias SYSTEM_PARAMETERS_INFO_ACTION = UInt

const val SPI_GETBEEP: UInt = 0x1u

const val SPI_SETBEEP: UInt = 0x2u

const val SPI_GETMOUSE: UInt = 0x3u

const val SPI_SETMOUSE: UInt = 0x4u

const val SPI_GETBORDER: UInt = 0x5u

const val SPI_SETBORDER: UInt = 0x6u

const val SPI_GETKEYBOARDSPEED: UInt = 0xau

const val SPI_SETKEYBOARDSPEED: UInt = 0xbu

const val SPI_LANGDRIVER: UInt = 0xcu

const val SPI_ICONHORIZONTALSPACING: UInt = 0xdu

const val SPI_GETSCREENSAVETIMEOUT: UInt = 0xeu

const val SPI_SETSCREENSAVETIMEOUT: UInt = 0xfu

const val SPI_GETSCREENSAVEACTIVE: UInt = 0x10u

const val SPI_SETSCREENSAVEACTIVE: UInt = 0x11u

const val SPI_GETGRIDGRANULARITY: UInt = 0x12u

const val SPI_SETGRIDGRANULARITY: UInt = 0x13u

const val SPI_SETDESKWALLPAPER: UInt = 0x14u

const val SPI_SETDESKPATTERN: UInt = 0x15u

const val SPI_GETKEYBOARDDELAY: UInt = 0x16u

const val SPI_SETKEYBOARDDELAY: UInt = 0x17u

const val SPI_ICONVERTICALSPACING: UInt = 0x18u

const val SPI_GETICONTITLEWRAP: UInt = 0x19u

const val SPI_SETICONTITLEWRAP: UInt = 0x1au

const val SPI_GETMENUDROPALIGNMENT: UInt = 0x1bu

const val SPI_SETMENUDROPALIGNMENT: UInt = 0x1cu

const val SPI_SETDOUBLECLKWIDTH: UInt = 0x1du

const val SPI_SETDOUBLECLKHEIGHT: UInt = 0x1eu

const val SPI_GETICONTITLELOGFONT: UInt = 0x1fu

const val SPI_SETDOUBLECLICKTIME: UInt = 0x20u

const val SPI_SETMOUSEBUTTONSWAP: UInt = 0x21u

const val SPI_SETICONTITLELOGFONT: UInt = 0x22u

const val SPI_GETFASTTASKSWITCH: UInt = 0x23u

const val SPI_SETFASTTASKSWITCH: UInt = 0x24u

const val SPI_SETDRAGFULLWINDOWS: UInt = 0x25u

const val SPI_GETDRAGFULLWINDOWS: UInt = 0x26u

const val SPI_GETNONCLIENTMETRICS: UInt = 0x29u

const val SPI_SETNONCLIENTMETRICS: UInt = 0x2au

const val SPI_GETMINIMIZEDMETRICS: UInt = 0x2bu

const val SPI_SETMINIMIZEDMETRICS: UInt = 0x2cu

const val SPI_GETICONMETRICS: UInt = 0x2du

const val SPI_SETICONMETRICS: UInt = 0x2eu

const val SPI_SETWORKAREA: UInt = 0x2fu

const val SPI_GETWORKAREA: UInt = 0x30u

const val SPI_SETPENWINDOWS: UInt = 0x31u

const val SPI_GETHIGHCONTRAST: UInt = 0x42u

const val SPI_SETHIGHCONTRAST: UInt = 0x43u

const val SPI_GETKEYBOARDPREF: UInt = 0x44u

const val SPI_SETKEYBOARDPREF: UInt = 0x45u

const val SPI_GETSCREENREADER: UInt = 0x46u

const val SPI_SETSCREENREADER: UInt = 0x47u

const val SPI_GETANIMATION: UInt = 0x48u

const val SPI_SETANIMATION: UInt = 0x49u

const val SPI_GETFONTSMOOTHING: UInt = 0x4au

const val SPI_SETFONTSMOOTHING: UInt = 0x4bu

const val SPI_SETDRAGWIDTH: UInt = 0x4cu

const val SPI_SETDRAGHEIGHT: UInt = 0x4du

const val SPI_SETHANDHELD: UInt = 0x4eu

const val SPI_GETLOWPOWERTIMEOUT: UInt = 0x4fu

const val SPI_GETPOWEROFFTIMEOUT: UInt = 0x50u

const val SPI_SETLOWPOWERTIMEOUT: UInt = 0x51u

const val SPI_SETPOWEROFFTIMEOUT: UInt = 0x52u

const val SPI_GETLOWPOWERACTIVE: UInt = 0x53u

const val SPI_GETPOWEROFFACTIVE: UInt = 0x54u

const val SPI_SETLOWPOWERACTIVE: UInt = 0x55u

const val SPI_SETPOWEROFFACTIVE: UInt = 0x56u

const val SPI_SETCURSORS: UInt = 0x57u

const val SPI_SETICONS: UInt = 0x58u

const val SPI_GETDEFAULTINPUTLANG: UInt = 0x59u

const val SPI_SETDEFAULTINPUTLANG: UInt = 0x5au

const val SPI_SETLANGTOGGLE: UInt = 0x5bu

const val SPI_GETWINDOWSEXTENSION: UInt = 0x5cu

const val SPI_SETMOUSETRAILS: UInt = 0x5du

const val SPI_GETMOUSETRAILS: UInt = 0x5eu

const val SPI_SETSCREENSAVERRUNNING: UInt = 0x61u

const val SPI_SCREENSAVERRUNNING: UInt = 0x61u

const val SPI_GETFILTERKEYS: UInt = 0x32u

const val SPI_SETFILTERKEYS: UInt = 0x33u

const val SPI_GETTOGGLEKEYS: UInt = 0x34u

const val SPI_SETTOGGLEKEYS: UInt = 0x35u

const val SPI_GETMOUSEKEYS: UInt = 0x36u

const val SPI_SETMOUSEKEYS: UInt = 0x37u

const val SPI_GETSHOWSOUNDS: UInt = 0x38u

const val SPI_SETSHOWSOUNDS: UInt = 0x39u

const val SPI_GETSTICKYKEYS: UInt = 0x3au

const val SPI_SETSTICKYKEYS: UInt = 0x3bu

const val SPI_GETACCESSTIMEOUT: UInt = 0x3cu

const val SPI_SETACCESSTIMEOUT: UInt = 0x3du

const val SPI_GETSERIALKEYS: UInt = 0x3eu

const val SPI_SETSERIALKEYS: UInt = 0x3fu

const val SPI_GETSOUNDSENTRY: UInt = 0x40u

const val SPI_SETSOUNDSENTRY: UInt = 0x41u

const val SPI_GETSNAPTODEFBUTTON: UInt = 0x5fu

const val SPI_SETSNAPTODEFBUTTON: UInt = 0x60u

const val SPI_GETMOUSEHOVERWIDTH: UInt = 0x62u

const val SPI_SETMOUSEHOVERWIDTH: UInt = 0x63u

const val SPI_GETMOUSEHOVERHEIGHT: UInt = 0x64u

const val SPI_SETMOUSEHOVERHEIGHT: UInt = 0x65u

const val SPI_GETMOUSEHOVERTIME: UInt = 0x66u

const val SPI_SETMOUSEHOVERTIME: UInt = 0x67u

const val SPI_GETWHEELSCROLLLINES: UInt = 0x68u

const val SPI_SETWHEELSCROLLLINES: UInt = 0x69u

const val SPI_GETMENUSHOWDELAY: UInt = 0x6au

const val SPI_SETMENUSHOWDELAY: UInt = 0x6bu

const val SPI_GETWHEELSCROLLCHARS: UInt = 0x6cu

const val SPI_SETWHEELSCROLLCHARS: UInt = 0x6du

const val SPI_GETSHOWIMEUI: UInt = 0x6eu

const val SPI_SETSHOWIMEUI: UInt = 0x6fu

const val SPI_GETMOUSESPEED: UInt = 0x70u

const val SPI_SETMOUSESPEED: UInt = 0x71u

const val SPI_GETSCREENSAVERRUNNING: UInt = 0x72u

const val SPI_GETDESKWALLPAPER: UInt = 0x73u

const val SPI_GETAUDIODESCRIPTION: UInt = 0x74u

const val SPI_SETAUDIODESCRIPTION: UInt = 0x75u

const val SPI_GETSCREENSAVESECURE: UInt = 0x76u

const val SPI_SETSCREENSAVESECURE: UInt = 0x77u

const val SPI_GETHUNGAPPTIMEOUT: UInt = 0x78u

const val SPI_SETHUNGAPPTIMEOUT: UInt = 0x79u

const val SPI_GETWAITTOKILLTIMEOUT: UInt = 0x7au

const val SPI_SETWAITTOKILLTIMEOUT: UInt = 0x7bu

const val SPI_GETWAITTOKILLSERVICETIMEOUT: UInt = 0x7cu

const val SPI_SETWAITTOKILLSERVICETIMEOUT: UInt = 0x7du

const val SPI_GETMOUSEDOCKTHRESHOLD: UInt = 0x7eu

const val SPI_SETMOUSEDOCKTHRESHOLD: UInt = 0x7fu

const val SPI_GETPENDOCKTHRESHOLD: UInt = 0x80u

const val SPI_SETPENDOCKTHRESHOLD: UInt = 0x81u

const val SPI_GETWINARRANGING: UInt = 0x82u

const val SPI_SETWINARRANGING: UInt = 0x83u

const val SPI_GETMOUSEDRAGOUTTHRESHOLD: UInt = 0x84u

const val SPI_SETMOUSEDRAGOUTTHRESHOLD: UInt = 0x85u

const val SPI_GETPENDRAGOUTTHRESHOLD: UInt = 0x86u

const val SPI_SETPENDRAGOUTTHRESHOLD: UInt = 0x87u

const val SPI_GETMOUSESIDEMOVETHRESHOLD: UInt = 0x88u

const val SPI_SETMOUSESIDEMOVETHRESHOLD: UInt = 0x89u

const val SPI_GETPENSIDEMOVETHRESHOLD: UInt = 0x8au

const val SPI_SETPENSIDEMOVETHRESHOLD: UInt = 0x8bu

const val SPI_GETDRAGFROMMAXIMIZE: UInt = 0x8cu

const val SPI_SETDRAGFROMMAXIMIZE: UInt = 0x8du

const val SPI_GETSNAPSIZING: UInt = 0x8eu

const val SPI_SETSNAPSIZING: UInt = 0x8fu

const val SPI_GETDOCKMOVING: UInt = 0x90u

const val SPI_SETDOCKMOVING: UInt = 0x91u

const val SPI_GETTOUCHPREDICTIONPARAMETERS: UInt = 0x9cu

const val SPI_SETTOUCHPREDICTIONPARAMETERS: UInt = 0x9du

const val SPI_GETLOGICALDPIOVERRIDE: UInt = 0x9eu

const val SPI_SETLOGICALDPIOVERRIDE: UInt = 0x9fu

const val SPI_GETMENURECT: UInt = 0xa2u

const val SPI_SETMENURECT: UInt = 0xa3u

const val SPI_GETTOUCHPADPARAMETERS: UInt = 0xaeu

const val SPI_SETTOUCHPADPARAMETERS: UInt = 0xafu

const val SPI_GETACTIVEWINDOWTRACKING: UInt = 0x1000u

const val SPI_SETACTIVEWINDOWTRACKING: UInt = 0x1001u

const val SPI_GETMENUANIMATION: UInt = 0x1002u

const val SPI_SETMENUANIMATION: UInt = 0x1003u

const val SPI_GETCOMBOBOXANIMATION: UInt = 0x1004u

const val SPI_SETCOMBOBOXANIMATION: UInt = 0x1005u

const val SPI_GETLISTBOXSMOOTHSCROLLING: UInt = 0x1006u

const val SPI_SETLISTBOXSMOOTHSCROLLING: UInt = 0x1007u

const val SPI_GETGRADIENTCAPTIONS: UInt = 0x1008u

const val SPI_SETGRADIENTCAPTIONS: UInt = 0x1009u

const val SPI_GETKEYBOARDCUES: UInt = 0x100au

const val SPI_SETKEYBOARDCUES: UInt = 0x100bu

const val SPI_GETMENUUNDERLINES: UInt = 0x100au

const val SPI_SETMENUUNDERLINES: UInt = 0x100bu

const val SPI_GETACTIVEWNDTRKZORDER: UInt = 0x100cu

const val SPI_SETACTIVEWNDTRKZORDER: UInt = 0x100du

const val SPI_GETHOTTRACKING: UInt = 0x100eu

const val SPI_SETHOTTRACKING: UInt = 0x100fu

const val SPI_GETMENUFADE: UInt = 0x1012u

const val SPI_SETMENUFADE: UInt = 0x1013u

const val SPI_GETSELECTIONFADE: UInt = 0x1014u

const val SPI_SETSELECTIONFADE: UInt = 0x1015u

const val SPI_GETTOOLTIPANIMATION: UInt = 0x1016u

const val SPI_SETTOOLTIPANIMATION: UInt = 0x1017u

const val SPI_GETTOOLTIPFADE: UInt = 0x1018u

const val SPI_SETTOOLTIPFADE: UInt = 0x1019u

const val SPI_GETCURSORSHADOW: UInt = 0x101au

const val SPI_SETCURSORSHADOW: UInt = 0x101bu

const val SPI_GETMOUSESONAR: UInt = 0x101cu

const val SPI_SETMOUSESONAR: UInt = 0x101du

const val SPI_GETMOUSECLICKLOCK: UInt = 0x101eu

const val SPI_SETMOUSECLICKLOCK: UInt = 0x101fu

const val SPI_GETMOUSEVANISH: UInt = 0x1020u

const val SPI_SETMOUSEVANISH: UInt = 0x1021u

const val SPI_GETFLATMENU: UInt = 0x1022u

const val SPI_SETFLATMENU: UInt = 0x1023u

const val SPI_GETDROPSHADOW: UInt = 0x1024u

const val SPI_SETDROPSHADOW: UInt = 0x1025u

const val SPI_GETBLOCKSENDINPUTRESETS: UInt = 0x1026u

const val SPI_SETBLOCKSENDINPUTRESETS: UInt = 0x1027u

const val SPI_GETUIEFFECTS: UInt = 0x103eu

const val SPI_SETUIEFFECTS: UInt = 0x103fu

const val SPI_GETDISABLEOVERLAPPEDCONTENT: UInt = 0x1040u

const val SPI_SETDISABLEOVERLAPPEDCONTENT: UInt = 0x1041u

const val SPI_GETCLIENTAREAANIMATION: UInt = 0x1042u

const val SPI_SETCLIENTAREAANIMATION: UInt = 0x1043u

const val SPI_GETCLEARTYPE: UInt = 0x1048u

const val SPI_SETCLEARTYPE: UInt = 0x1049u

const val SPI_GETSPEECHRECOGNITION: UInt = 0x104au

const val SPI_SETSPEECHRECOGNITION: UInt = 0x104bu

const val SPI_GETCARETBROWSING: UInt = 0x104cu

const val SPI_SETCARETBROWSING: UInt = 0x104du

const val SPI_GETTHREADLOCALINPUTSETTINGS: UInt = 0x104eu

const val SPI_SETTHREADLOCALINPUTSETTINGS: UInt = 0x104fu

const val SPI_GETSYSTEMLANGUAGEBAR: UInt = 0x1050u

const val SPI_SETSYSTEMLANGUAGEBAR: UInt = 0x1051u

const val SPI_GETFOREGROUNDLOCKTIMEOUT: UInt = 0x2000u

const val SPI_SETFOREGROUNDLOCKTIMEOUT: UInt = 0x2001u

const val SPI_GETACTIVEWNDTRKTIMEOUT: UInt = 0x2002u

const val SPI_SETACTIVEWNDTRKTIMEOUT: UInt = 0x2003u

const val SPI_GETFOREGROUNDFLASHCOUNT: UInt = 0x2004u

const val SPI_SETFOREGROUNDFLASHCOUNT: UInt = 0x2005u

const val SPI_GETCARETWIDTH: UInt = 0x2006u

const val SPI_SETCARETWIDTH: UInt = 0x2007u

const val SPI_GETMOUSECLICKLOCKTIME: UInt = 0x2008u

const val SPI_SETMOUSECLICKLOCKTIME: UInt = 0x2009u

const val SPI_GETFONTSMOOTHINGTYPE: UInt = 0x200au

const val SPI_SETFONTSMOOTHINGTYPE: UInt = 0x200bu

const val SPI_GETFONTSMOOTHINGCONTRAST: UInt = 0x200cu

const val SPI_SETFONTSMOOTHINGCONTRAST: UInt = 0x200du

const val SPI_GETFOCUSBORDERWIDTH: UInt = 0x200eu

const val SPI_SETFOCUSBORDERWIDTH: UInt = 0x200fu

const val SPI_GETFOCUSBORDERHEIGHT: UInt = 0x2010u

const val SPI_SETFOCUSBORDERHEIGHT: UInt = 0x2011u

const val SPI_GETFONTSMOOTHINGORIENTATION: UInt = 0x2012u

const val SPI_SETFONTSMOOTHINGORIENTATION: UInt = 0x2013u

const val SPI_GETMINIMUMHITRADIUS: UInt = 0x2014u

const val SPI_SETMINIMUMHITRADIUS: UInt = 0x2015u

const val SPI_GETMESSAGEDURATION: UInt = 0x2016u

const val SPI_SETMESSAGEDURATION: UInt = 0x2017u

const val SPI_GETCONTACTVISUALIZATION: UInt = 0x2018u

const val SPI_SETCONTACTVISUALIZATION: UInt = 0x2019u

const val SPI_GETGESTUREVISUALIZATION: UInt = 0x201au

const val SPI_SETGESTUREVISUALIZATION: UInt = 0x201bu

const val SPI_GETMOUSEWHEELROUTING: UInt = 0x201cu

const val SPI_SETMOUSEWHEELROUTING: UInt = 0x201du

const val SPI_GETPENVISUALIZATION: UInt = 0x201eu

const val SPI_SETPENVISUALIZATION: UInt = 0x201fu

const val SPI_GETPENARBITRATIONTYPE: UInt = 0x2020u

const val SPI_SETPENARBITRATIONTYPE: UInt = 0x2021u

const val SPI_GETCARETTIMEOUT: UInt = 0x2022u

const val SPI_SETCARETTIMEOUT: UInt = 0x2023u

const val SPI_GETHANDEDNESS: UInt = 0x2024u

const val SPI_SETHANDEDNESS: UInt = 0x2025u

typealias SYSTEM_PARAMETERS_INFO_UPDATE_FLAGS = UInt

const val SPIF_UPDATEINIFILE: UInt = 0x1u

const val SPIF_SENDCHANGE: UInt = 0x2u

const val SPIF_SENDWININICHANGE: UInt = 0x2u

typealias TILE_WINDOWS_HOW = UInt

const val MDITILE_HORIZONTAL: UInt = 0x1u

const val MDITILE_VERTICAL: UInt = 0x0u

class TITLEBARINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcTitleBar: platform.windows.RECT get() = memberAt(4L)
    val rgstate: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class TITLEBARINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcTitleBar: platform.windows.RECT get() = memberAt(4L)
    val rgstate: CPointer<UIntVar> get() = arrayMemberAt(20L)
    val rgrect: CPointer<platform.windows.RECT> get() = arrayMemberAt(44L)
}

typealias TOOLTIP_DISMISS_FLAGS = Int

const val TDF_REGISTER: Int = 1

const val TDF_UNREGISTER: Int = 2

class TOUCHPAD_PARAMETERS_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var versionNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxSupportedContacts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var legacyTouchpadFeatures: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var _bitfield1: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var _bitfield2: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var sensitivityLevel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cursorSpeed: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var feedbackIntensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var clickForceSensitivity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rightClickZoneWidth: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var rightClickZoneHeight: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class TOUCHPAD_PARAMETERS_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Base: TOUCHPAD_PARAMETERS_V1 get() = memberAt(0L)
    var _bitfield: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

typealias TOUCHPAD_SENSITIVITY_LEVEL = Int

const val TOUCHPAD_SENSITIVITY_LEVEL_MOST_SENSITIVE: Int = 0

const val TOUCHPAD_SENSITIVITY_LEVEL_HIGH_SENSITIVITY: Int = 1

const val TOUCHPAD_SENSITIVITY_LEVEL_MEDIUM_SENSITIVITY: Int = 2

const val TOUCHPAD_SENSITIVITY_LEVEL_LOW_SENSITIVITY: Int = 3

const val TOUCHPAD_SENSITIVITY_LEVEL_LEAST_SENSITIVE: Int = 4

class TOUCHPREDICTIONPARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLatency: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSampleTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bUseHWTimeStamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class TPMPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcExclude: platform.windows.RECT get() = memberAt(4L)
}

typealias TRACK_POPUP_MENU_FLAGS = UInt

const val TPM_LEFTBUTTON: UInt = 0x0u

const val TPM_RIGHTBUTTON: UInt = 0x2u

const val TPM_LEFTALIGN: UInt = 0x0u

const val TPM_CENTERALIGN: UInt = 0x4u

const val TPM_RIGHTALIGN: UInt = 0x8u

const val TPM_TOPALIGN: UInt = 0x0u

const val TPM_VCENTERALIGN: UInt = 0x10u

const val TPM_BOTTOMALIGN: UInt = 0x20u

const val TPM_HORIZONTAL: UInt = 0x0u

const val TPM_VERTICAL: UInt = 0x40u

const val TPM_NONOTIFY: UInt = 0x80u

const val TPM_RETURNCMD: UInt = 0x100u

const val TPM_RECURSE: UInt = 0x1u

const val TPM_HORPOSANIMATION: UInt = 0x400u

const val TPM_HORNEGANIMATION: UInt = 0x800u

const val TPM_VERPOSANIMATION: UInt = 0x1000u

const val TPM_VERNEGANIMATION: UInt = 0x2000u

const val TPM_NOANIMATION: UInt = 0x4000u

const val TPM_LAYOUTRTL: UInt = 0x8000u

const val TPM_WORKAREA: UInt = 0x10000u

class UPDATELAYEREDWINDOWINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hdcDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pptDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var psize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hdcSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pptSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var crKey: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pblend: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var prcDirty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias UPDATE_LAYERED_WINDOW_FLAGS = UInt

const val ULW_ALPHA: UInt = 0x2u

const val ULW_COLORKEY: UInt = 0x1u

const val ULW_OPAQUE: UInt = 0x4u

const val ULW_EX_NORESIZE: UInt = 0x8u

class VolLockBroadcast(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val vlb_dbh: DEV_BROADCAST_HDR get() = memberAt(0L)
    var vlb_owner: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var vlb_perms: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var vlb_lockType: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var vlb_drive: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var vlb_flags: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
}

class WINDOWINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcWindow: platform.windows.RECT get() = memberAt(4L)
    val rcClient: platform.windows.RECT get() = memberAt(20L)
    var dwStyle: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwExStyle: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwWindowStatus: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var cxWindowBorders: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cyWindowBorders: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var atomWindowType: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var wCreatorVersion: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
}

class WINDOWPLACEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var showCmd: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ptMinPosition: platform.windows.POINT get() = memberAt(12L)
    val ptMaxPosition: platform.windows.POINT get() = memberAt(20L)
    val rcNormalPosition: platform.windows.RECT get() = memberAt(28L)
}

typealias WINDOWPLACEMENT_FLAGS = UInt

const val WPF_ASYNCWINDOWPLACEMENT: UInt = 0x4u

const val WPF_RESTORETOMAXIMIZED: UInt = 0x2u

const val WPF_SETMINPOSITION: UInt = 0x1u

class WINDOWPOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hwndInsertAfter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias WINDOWS_HOOK_ID = Int

const val WH_CALLWNDPROC: Int = 4

const val WH_CALLWNDPROCRET: Int = 12

const val WH_CBT: Int = 5

const val WH_DEBUG: Int = 9

const val WH_FOREGROUNDIDLE: Int = 11

const val WH_GETMESSAGE: Int = 3

const val WH_JOURNALPLAYBACK: Int = 1

const val WH_JOURNALRECORD: Int = 0

const val WH_KEYBOARD: Int = 2

const val WH_KEYBOARD_LL: Int = 13

const val WH_MOUSE: Int = 7

const val WH_MOUSE_LL: Int = 14

const val WH_MSGFILTER: Int = -1

const val WH_SHELL: Int = 10

const val WH_SYSMSGFILTER: Int = 6

class WINDOW_ACTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var kinds: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var modifiers: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var visible: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val position: platform.windows.POINT get() = memberAt(12L)
    val size: platform.windows.SIZE get() = memberAt(20L)
    var insertAfter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var placementState: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val normalRect: platform.windows.RECT get() = memberAt(44L)
    val workArea: platform.windows.RECT get() = memberAt(60L)
    var dpi: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val pointOnMonitor: platform.windows.POINT get() = memberAt(80L)
    var monitorTopologyId: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

typealias WINDOW_ACTION_KINDS = Int

const val WAK_NONE: Int = 0

const val WAK_VISIBILITY: Int = 1

const val WAK_POSITION: Int = 2

const val WAK_SIZE: Int = 4

const val WAK_INSERT_AFTER: Int = 8

const val WAK_ACTIVATE: Int = 16

const val WAK_PLACEMENT_STATE: Int = 32

const val WAK_NORMAL_RECT: Int = 64

const val WAK_MOVE_TO_MONITOR: Int = 128

const val WAK_FIT_TO_MONITOR: Int = 256

const val WAK_DISPLAY_CHANGE: Int = 512

const val WAK_SYSTEM_OPERATION: Int = 1024

const val WAK_COALESCEABLE: Int = 31

typealias WINDOW_ACTION_MODIFIERS = Int

const val WAM_NONE: Int = 0

const val WAM_FRAME_BOUNDS: Int = 1

const val WAM_ACTIVATE_FOREGROUND: Int = 2

const val WAM_ACTIVATE_INPUT: Int = 4

const val WAM_ACTIVATE_NO_ZORDER: Int = 8

const val WAM_INSERT_AFTER_NO_OWNER: Int = 16

const val WAM_RESTORE_TO_NORMAL: Int = 32

const val WAM_RESTORE_TO_MAXIMIZED: Int = 64

const val WAM_RESTORE_TO_ARRANGED: Int = 128

const val WAM_WORK_AREA: Int = 256

const val WAM_DPI: Int = 512

const val WAM_SCALED_TO_MONITOR: Int = 1024

typealias WINDOW_DISPLAY_AFFINITY = UInt

const val WDA_NONE: UInt = 0x0u

const val WDA_MONITOR: UInt = 0x1u

const val WDA_EXCLUDEFROMCAPTURE: UInt = 0x11u

typealias WINDOW_EX_STYLE = UInt

const val WS_EX_DLGMODALFRAME: UInt = 0x1u

const val WS_EX_NOPARENTNOTIFY: UInt = 0x4u

const val WS_EX_TOPMOST: UInt = 0x8u

const val WS_EX_ACCEPTFILES: UInt = 0x10u

const val WS_EX_TRANSPARENT: UInt = 0x20u

const val WS_EX_MDICHILD: UInt = 0x40u

const val WS_EX_TOOLWINDOW: UInt = 0x80u

const val WS_EX_WINDOWEDGE: UInt = 0x100u

const val WS_EX_CLIENTEDGE: UInt = 0x200u

const val WS_EX_CONTEXTHELP: UInt = 0x400u

const val WS_EX_RIGHT: UInt = 0x1000u

const val WS_EX_LEFT: UInt = 0x0u

const val WS_EX_RTLREADING: UInt = 0x2000u

const val WS_EX_LTRREADING: UInt = 0x0u

const val WS_EX_LEFTSCROLLBAR: UInt = 0x4000u

const val WS_EX_RIGHTSCROLLBAR: UInt = 0x0u

const val WS_EX_CONTROLPARENT: UInt = 0x10000u

const val WS_EX_STATICEDGE: UInt = 0x20000u

const val WS_EX_APPWINDOW: UInt = 0x40000u

const val WS_EX_OVERLAPPEDWINDOW: UInt = 0x300u

const val WS_EX_PALETTEWINDOW: UInt = 0x188u

const val WS_EX_LAYERED: UInt = 0x80000u

const val WS_EX_NOINHERITLAYOUT: UInt = 0x100000u

const val WS_EX_NOREDIRECTIONBITMAP: UInt = 0x200000u

const val WS_EX_LAYOUTRTL: UInt = 0x400000u

const val WS_EX_COMPOSITED: UInt = 0x2000000u

const val WS_EX_NOACTIVATE: UInt = 0x8000000u

typealias WINDOW_LONG_PTR_INDEX = Int

const val GWL_EXSTYLE: Int = -20

const val GWLP_HINSTANCE: Int = -6

const val GWLP_HWNDPARENT: Int = -8

const val GWLP_ID: Int = -12

const val GWL_STYLE: Int = -16

const val GWLP_USERDATA: Int = -21

const val GWLP_WNDPROC: Int = -4

const val GWL_HINSTANCE: Int = -6

const val GWL_ID: Int = -12

const val GWL_USERDATA: Int = -21

const val GWL_WNDPROC: Int = -4

const val GWL_HWNDPARENT: Int = -8

typealias WINDOW_MESSAGE_FILTER_ACTION = UInt

const val MSGFLT_ALLOW: UInt = 0x1u

const val MSGFLT_DISALLOW: UInt = 0x2u

const val MSGFLT_RESET: UInt = 0x0u

typealias WINDOW_PLACEMENT_STATE = Int

const val WPS_NORMAL: Int = 0

const val WPS_MAXIMIZED: Int = 1

const val WPS_MINIMIZED: Int = 2

const val WPS_ARRANGED: Int = 3

typealias WINDOW_STYLE = UInt

const val WS_OVERLAPPED: UInt = 0x0u

const val WS_POPUP: UInt = 0x80000000u

const val WS_CHILD: UInt = 0x40000000u

const val WS_MINIMIZE: UInt = 0x20000000u

const val WS_VISIBLE: UInt = 0x10000000u

const val WS_DISABLED: UInt = 0x8000000u

const val WS_CLIPSIBLINGS: UInt = 0x4000000u

const val WS_CLIPCHILDREN: UInt = 0x2000000u

const val WS_MAXIMIZE: UInt = 0x1000000u

const val WS_CAPTION: UInt = 0xc00000u

const val WS_BORDER: UInt = 0x800000u

const val WS_DLGFRAME: UInt = 0x400000u

const val WS_VSCROLL: UInt = 0x200000u

const val WS_HSCROLL: UInt = 0x100000u

const val WS_SYSMENU: UInt = 0x80000u

const val WS_THICKFRAME: UInt = 0x40000u

const val WS_GROUP: UInt = 0x20000u

const val WS_TABSTOP: UInt = 0x10000u

const val WS_MINIMIZEBOX: UInt = 0x20000u

const val WS_MAXIMIZEBOX: UInt = 0x10000u

const val WS_TILED: UInt = 0x0u

const val WS_ICONIC: UInt = 0x20000000u

const val WS_SIZEBOX: UInt = 0x40000u

const val WS_TILEDWINDOW: UInt = 0xcf0000u

const val WS_OVERLAPPEDWINDOW: UInt = 0xcf0000u

const val WS_POPUPWINDOW: UInt = 0x80880000u

const val WS_CHILDWINDOW: UInt = 0x40000000u

const val WS_ACTIVECAPTION: UInt = 0x1u

class WNDCLASSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var style: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpfnWndProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClsExtra: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbWndExtra: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hbrBackground: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszMenuName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WNDCLASSEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var style: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpfnWndProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClsExtra: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbWndExtra: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hbrBackground: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszMenuName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hIconSm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WNDCLASSEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var style: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpfnWndProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClsExtra: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbWndExtra: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hbrBackground: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszMenuName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hIconSm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WNDCLASSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var style: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpfnWndProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbClsExtra: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbWndExtra: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCursor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hbrBackground: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszMenuName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias WNDCLASS_STYLES = UInt

const val CS_VREDRAW: UInt = 0x1u

const val CS_HREDRAW: UInt = 0x2u

const val CS_DBLCLKS: UInt = 0x8u

const val CS_OWNDC: UInt = 0x20u

const val CS_CLASSDC: UInt = 0x40u

const val CS_PARENTDC: UInt = 0x80u

const val CS_NOCLOSE: UInt = 0x200u

const val CS_SAVEBITS: UInt = 0x800u

const val CS_BYTEALIGNCLIENT: UInt = 0x1000u

const val CS_BYTEALIGNWINDOW: UInt = 0x2000u

const val CS_GLOBALCLASS: UInt = 0x4000u

const val CS_IME: UInt = 0x10000u

const val CS_DROPSHADOW: UInt = 0x20000u

class _DEV_BROADCAST_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dbcd_size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dbcd_devicetype: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dbcd_reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class _DEV_BROADCAST_USERDEFINED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val dbud_dbh: DEV_BROADCAST_HDR get() = memberAt(0L)
    val dbud_szName: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

