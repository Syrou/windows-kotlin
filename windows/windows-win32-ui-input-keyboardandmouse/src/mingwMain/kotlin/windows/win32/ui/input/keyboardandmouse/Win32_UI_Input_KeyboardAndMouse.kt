@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.keyboardandmouse

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(52)

typealias ACTIVATE_KEYBOARD_LAYOUT_FLAGS = UInt

const val KLF_REORDER: UInt = 0x8u

const val KLF_RESET: UInt = 0x40000000u

const val KLF_SETFORPROCESS: UInt = 0x100u

const val KLF_SHIFTLOCK: UInt = 0x10000u

const val KLF_ACTIVATE: UInt = 0x1u

const val KLF_NOTELLSHELL: UInt = 0x80u

const val KLF_REPLACELANG: UInt = 0x10u

const val KLF_SUBSTITUTE_OK: UInt = 0x2u

const val EXTENDED_BIT: UInt = 0x1000000u

const val DONTCARE_BIT: UInt = 0x2000000u

const val FAKE_KEYSTROKE: UInt = 0x2000000u

const val KBDBASE: UInt = 0x0u

const val KBDSHIFT: UInt = 0x1u

const val KBDCTRL: UInt = 0x2u

const val KBDALT: UInt = 0x4u

const val KBDKANA: UInt = 0x8u

const val KBDROYA: UInt = 0x10u

const val KBDLOYA: UInt = 0x20u

const val KBDGRPSELTAP: UInt = 0x80u

const val GRAVE: UInt = 0x300u

const val ACUTE: UInt = 0x301u

const val CIRCUMFLEX: UInt = 0x302u

const val TILDE: UInt = 0x303u

const val MACRON: UInt = 0x304u

const val OVERSCORE: UInt = 0x305u

const val BREVE: UInt = 0x306u

const val DOT_ABOVE: UInt = 0x307u

const val UMLAUT: UInt = 0x308u

const val DIARESIS: UInt = 0x308u

const val HOOK_ABOVE: UInt = 0x309u

const val RING: UInt = 0x30au

const val DOUBLE_ACUTE: UInt = 0x30bu

const val HACEK: UInt = 0x30cu

const val CEDILLA: UInt = 0x327u

const val OGONEK: UInt = 0x328u

const val TONOS: UInt = 0x384u

const val DIARESIS_TONOS: UInt = 0x385u

const val wszGRAVE: String = "̀"

const val wszACUTE: String = "́"

const val wszCIRCUMFLEX: String = "̂"

const val wszTILDE: String = "̃"

const val wszMACRON: String = "̄"

const val wszOVERSCORE: String = "̅"

const val wszBREVE: String = "̆"

const val wszDOT_ABOVE: String = "̇"

const val wszUMLAUT: String = "̈"

const val wszHOOK_ABOVE: String = "̉"

const val wszRING: String = "̊"

const val wszDOUBLE_ACUTE: String = "̋"

const val wszHACEK: String = "̌"

const val wszCEDILLA: String = "̧"

const val wszOGONEK: String = "̨"

const val wszTONOS: String = "΄"

const val wszDIARESIS_TONOS: String = "΅"

const val SHFT_INVALID: UInt = 0xfu

const val WCH_NONE: UInt = 0xf000u

const val WCH_DEAD: UInt = 0xf001u

const val WCH_LGTR: UInt = 0xf002u

const val CAPLOK: UInt = 0x1u

const val SGCAPS: UInt = 0x2u

const val CAPLOKALTGR: UInt = 0x4u

const val KANALOK: UInt = 0x8u

const val GRPSELTAP: UInt = 0x80u

const val DKF_DEAD: UInt = 0x1u

const val KBD_VERSION: UInt = 0x1u

const val KLLF_ALTGR: UInt = 0x1u

const val KLLF_SHIFTLOCK: UInt = 0x2u

const val KLLF_LRM_RLM: UInt = 0x4u

const val KLLF_GLOBAL_ATTRS: UInt = 0x2u

const val KBDTABLE_MULTI_MAX: UInt = 0x8u

const val KEYBOARD_TYPE_GENERIC_101: UInt = 0x4u

const val KEYBOARD_TYPE_JAPAN: UInt = 0x7u

const val KEYBOARD_TYPE_KOREA: UInt = 0x8u

const val KEYBOARD_TYPE_UNKNOWN: UInt = 0x51u

const val NLSKBD_OEM_MICROSOFT: UInt = 0x0u

const val NLSKBD_OEM_AX: UInt = 0x1u

const val NLSKBD_OEM_EPSON: UInt = 0x4u

const val NLSKBD_OEM_FUJITSU: UInt = 0x5u

const val NLSKBD_OEM_IBM: UInt = 0x7u

const val NLSKBD_OEM_MATSUSHITA: UInt = 0xau

const val NLSKBD_OEM_NEC: UInt = 0xdu

const val NLSKBD_OEM_TOSHIBA: UInt = 0x12u

const val NLSKBD_OEM_DEC: UInt = 0x18u

const val MICROSOFT_KBD_101_TYPE: UInt = 0x0u

const val MICROSOFT_KBD_AX_TYPE: UInt = 0x1u

const val MICROSOFT_KBD_106_TYPE: UInt = 0x2u

const val MICROSOFT_KBD_002_TYPE: UInt = 0x3u

const val MICROSOFT_KBD_001_TYPE: UInt = 0x4u

const val MICROSOFT_KBD_FUNC: UInt = 0xcu

const val AX_KBD_DESKTOP_TYPE: UInt = 0x1u

const val FMR_KBD_JIS_TYPE: UInt = 0x0u

const val FMR_KBD_OASYS_TYPE: UInt = 0x1u

const val FMV_KBD_OASYS_TYPE: UInt = 0x2u

const val NEC_KBD_NORMAL_TYPE: UInt = 0x1u

const val NEC_KBD_N_MODE_TYPE: UInt = 0x2u

const val NEC_KBD_H_MODE_TYPE: UInt = 0x3u

const val NEC_KBD_LAPTOP_TYPE: UInt = 0x4u

const val NEC_KBD_106_TYPE: UInt = 0x5u

const val TOSHIBA_KBD_DESKTOP_TYPE: UInt = 0xdu

const val TOSHIBA_KBD_LAPTOP_TYPE: UInt = 0xfu

const val DEC_KBD_ANSI_LAYOUT_TYPE: UInt = 0x1u

const val DEC_KBD_JIS_LAYOUT_TYPE: UInt = 0x2u

const val MICROSOFT_KBD_101A_TYPE: UInt = 0x0u

const val MICROSOFT_KBD_101B_TYPE: UInt = 0x4u

const val MICROSOFT_KBD_101C_TYPE: UInt = 0x5u

const val MICROSOFT_KBD_103_TYPE: UInt = 0x6u

const val NLSKBD_INFO_SEND_IME_NOTIFICATION: UInt = 0x1u

const val NLSKBD_INFO_ACCESSIBILITY_KEYMAP: UInt = 0x2u

const val NLSKBD_INFO_EMURATE_101_KEYBOARD: UInt = 0x10u

const val NLSKBD_INFO_EMURATE_106_KEYBOARD: UInt = 0x20u

const val KBDNLS_TYPE_NULL: UInt = 0x0u

const val KBDNLS_TYPE_NORMAL: UInt = 0x1u

const val KBDNLS_TYPE_TOGGLE: UInt = 0x2u

const val KBDNLS_INDEX_NORMAL: UInt = 0x1u

const val KBDNLS_INDEX_ALT: UInt = 0x2u

const val KBDNLS_NULL: UInt = 0x0u

const val KBDNLS_NOEVENT: UInt = 0x1u

const val KBDNLS_SEND_BASE_VK: UInt = 0x2u

const val KBDNLS_SEND_PARAM_VK: UInt = 0x3u

const val KBDNLS_KANALOCK: UInt = 0x4u

const val KBDNLS_ALPHANUM: UInt = 0x5u

const val KBDNLS_HIRAGANA: UInt = 0x6u

const val KBDNLS_KATAKANA: UInt = 0x7u

const val KBDNLS_SBCSDBCS: UInt = 0x8u

const val KBDNLS_ROMAN: UInt = 0x9u

const val KBDNLS_CODEINPUT: UInt = 0xau

const val KBDNLS_HELP_OR_END: UInt = 0xbu

const val KBDNLS_HOME_OR_CLEAR: UInt = 0xcu

const val KBDNLS_NUMPAD: UInt = 0xdu

const val KBDNLS_KANAEVENT: UInt = 0xeu

const val KBDNLS_CONV_OR_NONCONV: UInt = 0xfu

const val KBD_TYPE: UInt = 0x4u

const val SCANCODE_LSHIFT: UInt = 0x2au

const val SCANCODE_RSHIFT: UInt = 0x36u

const val SCANCODE_CTRL: UInt = 0x1du

const val SCANCODE_ALT: UInt = 0x38u

const val SCANCODE_NUMPAD_FIRST: UInt = 0x47u

const val SCANCODE_NUMPAD_LAST: UInt = 0x52u

const val SCANCODE_LWIN: UInt = 0x5bu

const val SCANCODE_RWIN: UInt = 0x5cu

const val SCANCODE_THAI_LAYOUT_TOGGLE: UInt = 0x29u

fun _TrackMouseEvent(lpEventTrack: CPointer<*>?): Int = proc(procs, 0, "COMCTL32.dll", "_TrackMouseEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpEventTrack))

fun _TrackMouseEvent(lpEventTrack: CValuesRef<*>?): Int = memScoped { _TrackMouseEvent(lpEventTrack?.getPointer(this)) }

fun LoadKeyboardLayoutA(pwszKLID: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 1, "USER32.dll", "LoadKeyboardLayoutA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pwszKLID), Flags.toInt()).toCPointer<COpaque>()

fun LoadKeyboardLayoutA(pwszKLID: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { LoadKeyboardLayoutA(pwszKLID?.getPointer(this), Flags) }

fun LoadKeyboardLayoutW(pwszKLID: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 2, "USER32.dll", "LoadKeyboardLayoutW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pwszKLID), Flags.toInt()).toCPointer<COpaque>()

fun LoadKeyboardLayoutW(pwszKLID: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { LoadKeyboardLayoutW(pwszKLID?.getPointer(this), Flags) }

fun ActivateKeyboardLayout(hkl: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 3, "USER32.dll", "ActivateKeyboardLayout").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hkl), Flags.toInt()).toCPointer<COpaque>()

fun ActivateKeyboardLayout(hkl: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { ActivateKeyboardLayout(hkl?.getPointer(this), Flags) }

fun ToUnicodeEx(wVirtKey: UInt, wScanCode: UInt, lpKeyState: CPointer<*>?, pwszBuff: CPointer<*>?, cchBuff: Int, wFlags: UInt, dwhkl: CPointer<*>?): Int = proc(procs, 4, "USER32.dll", "ToUnicodeEx").toCPointer<CFunction<(Int, Int, Long, Long, Int, Int, Long) -> Int>>()!!(wVirtKey.toInt(), wScanCode.toInt(), address(lpKeyState), address(pwszBuff), cchBuff, wFlags.toInt(), address(dwhkl))

fun ToUnicodeEx(wVirtKey: UInt, wScanCode: UInt, lpKeyState: CValuesRef<*>?, pwszBuff: CValuesRef<*>?, cchBuff: Int, wFlags: UInt, dwhkl: CValuesRef<*>?): Int = memScoped { ToUnicodeEx(wVirtKey, wScanCode, lpKeyState?.getPointer(this), pwszBuff?.getPointer(this), cchBuff, wFlags, dwhkl?.getPointer(this)) }

fun UnloadKeyboardLayout(hkl: CPointer<*>?): Int = proc(procs, 5, "USER32.dll", "UnloadKeyboardLayout").toCPointer<CFunction<(Long) -> Int>>()!!(address(hkl))

fun UnloadKeyboardLayout(hkl: CValuesRef<*>?): Int = memScoped { UnloadKeyboardLayout(hkl?.getPointer(this)) }

fun GetKeyboardLayoutNameA(pwszKLID: CPointer<*>?): Int = proc(procs, 6, "USER32.dll", "GetKeyboardLayoutNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwszKLID))

fun GetKeyboardLayoutNameA(pwszKLID: CValuesRef<*>?): Int = memScoped { GetKeyboardLayoutNameA(pwszKLID?.getPointer(this)) }

fun GetKeyboardLayoutNameW(pwszKLID: CPointer<*>?): Int = proc(procs, 7, "USER32.dll", "GetKeyboardLayoutNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwszKLID))

fun GetKeyboardLayoutNameW(pwszKLID: CValuesRef<*>?): Int = memScoped { GetKeyboardLayoutNameW(pwszKLID?.getPointer(this)) }

fun GetKeyboardLayoutList(nBuff: Int, lpList: CPointer<*>?): Int = proc(procs, 8, "USER32.dll", "GetKeyboardLayoutList").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBuff, address(lpList))

fun GetKeyboardLayoutList(nBuff: Int, lpList: CValuesRef<*>?): Int = memScoped { GetKeyboardLayoutList(nBuff, lpList?.getPointer(this)) }

fun GetKeyboardLayout(idThread: UInt): COpaquePointer? = proc(procs, 9, "USER32.dll", "GetKeyboardLayout").toCPointer<CFunction<(Int) -> Long>>()!!(idThread.toInt()).toCPointer<COpaque>()

fun GetMouseMovePointsEx(cbSize: UInt, lppt: CPointer<*>?, lpptBuf: CPointer<*>?, nBufPoints: Int, resolution: UInt): Int = proc(procs, 10, "USER32.dll", "GetMouseMovePointsEx").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(cbSize.toInt(), address(lppt), address(lpptBuf), nBufPoints, resolution.toInt())

fun GetMouseMovePointsEx(cbSize: UInt, lppt: CValuesRef<*>?, lpptBuf: CValuesRef<*>?, nBufPoints: Int, resolution: UInt): Int = memScoped { GetMouseMovePointsEx(cbSize, lppt?.getPointer(this), lpptBuf?.getPointer(this), nBufPoints, resolution) }

fun TrackMouseEvent(lpEventTrack: CPointer<*>?): Int = proc(procs, 11, "USER32.dll", "TrackMouseEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpEventTrack))

fun TrackMouseEvent(lpEventTrack: CValuesRef<*>?): Int = memScoped { TrackMouseEvent(lpEventTrack?.getPointer(this)) }

fun RegisterHotKey(hWnd: CPointer<*>?, id: Int, fsModifiers: UInt, vk: UInt): Int = proc(procs, 12, "USER32.dll", "RegisterHotKey").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hWnd), id, fsModifiers.toInt(), vk.toInt())

fun RegisterHotKey(hWnd: CValuesRef<*>?, id: Int, fsModifiers: UInt, vk: UInt): Int = memScoped { RegisterHotKey(hWnd?.getPointer(this), id, fsModifiers, vk) }

fun UnregisterHotKey(hWnd: CPointer<*>?, id: Int): Int = proc(procs, 13, "USER32.dll", "UnregisterHotKey").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), id)

fun UnregisterHotKey(hWnd: CValuesRef<*>?, id: Int): Int = memScoped { UnregisterHotKey(hWnd?.getPointer(this), id) }

fun SwapMouseButton(fSwap: Int): Int = proc(procs, 14, "USER32.dll", "SwapMouseButton").toCPointer<CFunction<(Int) -> Int>>()!!(fSwap)

fun GetDoubleClickTime(): UInt = proc(procs, 15, "USER32.dll", "GetDoubleClickTime").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetDoubleClickTime(param0: UInt): Int = proc(procs, 16, "USER32.dll", "SetDoubleClickTime").toCPointer<CFunction<(Int) -> Int>>()!!(param0.toInt())

fun SetFocus(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 17, "USER32.dll", "SetFocus").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun SetFocus(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { SetFocus(hWnd?.getPointer(this)) }

fun GetActiveWindow(): COpaquePointer? = proc(procs, 18, "USER32.dll", "GetActiveWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetFocus(): COpaquePointer? = proc(procs, 19, "USER32.dll", "GetFocus").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetKBCodePage(): UInt = proc(procs, 20, "USER32.dll", "GetKBCodePage").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetKeyState(nVirtKey: Int): Short = proc(procs, 21, "USER32.dll", "GetKeyState").toCPointer<CFunction<(Int) -> Int>>()!!(nVirtKey).toShort()

fun GetAsyncKeyState(vKey: Int): Short = proc(procs, 22, "USER32.dll", "GetAsyncKeyState").toCPointer<CFunction<(Int) -> Int>>()!!(vKey).toShort()

fun GetKeyboardState(lpKeyState: CPointer<*>?): Int = proc(procs, 23, "USER32.dll", "GetKeyboardState").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpKeyState))

fun GetKeyboardState(lpKeyState: CValuesRef<*>?): Int = memScoped { GetKeyboardState(lpKeyState?.getPointer(this)) }

fun SetKeyboardState(lpKeyState: CPointer<*>?): Int = proc(procs, 24, "USER32.dll", "SetKeyboardState").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpKeyState))

fun SetKeyboardState(lpKeyState: CValuesRef<*>?): Int = memScoped { SetKeyboardState(lpKeyState?.getPointer(this)) }

fun GetKeyNameTextA(lParam: Int, lpString: CPointer<*>?, cchSize: Int): Int = proc(procs, 25, "USER32.dll", "GetKeyNameTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lParam, address(lpString), cchSize)

fun GetKeyNameTextA(lParam: Int, lpString: CValuesRef<*>?, cchSize: Int): Int = memScoped { GetKeyNameTextA(lParam, lpString?.getPointer(this), cchSize) }

fun GetKeyNameTextW(lParam: Int, lpString: CPointer<*>?, cchSize: Int): Int = proc(procs, 26, "USER32.dll", "GetKeyNameTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lParam, address(lpString), cchSize)

fun GetKeyNameTextW(lParam: Int, lpString: CValuesRef<*>?, cchSize: Int): Int = memScoped { GetKeyNameTextW(lParam, lpString?.getPointer(this), cchSize) }

fun GetKeyboardType(nTypeFlag: Int): Int = proc(procs, 27, "USER32.dll", "GetKeyboardType").toCPointer<CFunction<(Int) -> Int>>()!!(nTypeFlag)

fun ToAscii(uVirtKey: UInt, uScanCode: UInt, lpKeyState: CPointer<*>?, lpChar: CPointer<*>?, uFlags: UInt): Int = proc(procs, 28, "USER32.dll", "ToAscii").toCPointer<CFunction<(Int, Int, Long, Long, Int) -> Int>>()!!(uVirtKey.toInt(), uScanCode.toInt(), address(lpKeyState), address(lpChar), uFlags.toInt())

fun ToAscii(uVirtKey: UInt, uScanCode: UInt, lpKeyState: CValuesRef<*>?, lpChar: CValuesRef<*>?, uFlags: UInt): Int = memScoped { ToAscii(uVirtKey, uScanCode, lpKeyState?.getPointer(this), lpChar?.getPointer(this), uFlags) }

fun ToAsciiEx(uVirtKey: UInt, uScanCode: UInt, lpKeyState: CPointer<*>?, lpChar: CPointer<*>?, uFlags: UInt, dwhkl: CPointer<*>?): Int = proc(procs, 29, "USER32.dll", "ToAsciiEx").toCPointer<CFunction<(Int, Int, Long, Long, Int, Long) -> Int>>()!!(uVirtKey.toInt(), uScanCode.toInt(), address(lpKeyState), address(lpChar), uFlags.toInt(), address(dwhkl))

fun ToAsciiEx(uVirtKey: UInt, uScanCode: UInt, lpKeyState: CValuesRef<*>?, lpChar: CValuesRef<*>?, uFlags: UInt, dwhkl: CValuesRef<*>?): Int = memScoped { ToAsciiEx(uVirtKey, uScanCode, lpKeyState?.getPointer(this), lpChar?.getPointer(this), uFlags, dwhkl?.getPointer(this)) }

fun ToUnicode(wVirtKey: UInt, wScanCode: UInt, lpKeyState: CPointer<*>?, pwszBuff: CPointer<*>?, cchBuff: Int, wFlags: UInt): Int = proc(procs, 30, "USER32.dll", "ToUnicode").toCPointer<CFunction<(Int, Int, Long, Long, Int, Int) -> Int>>()!!(wVirtKey.toInt(), wScanCode.toInt(), address(lpKeyState), address(pwszBuff), cchBuff, wFlags.toInt())

fun ToUnicode(wVirtKey: UInt, wScanCode: UInt, lpKeyState: CValuesRef<*>?, pwszBuff: CValuesRef<*>?, cchBuff: Int, wFlags: UInt): Int = memScoped { ToUnicode(wVirtKey, wScanCode, lpKeyState?.getPointer(this), pwszBuff?.getPointer(this), cchBuff, wFlags) }

fun OemKeyScan(wOemChar: UShort): UInt = proc(procs, 31, "USER32.dll", "OemKeyScan").toCPointer<CFunction<(Int) -> Int>>()!!(wOemChar.toInt()).toUInt()

fun VkKeyScanA(ch: Byte): Short = proc(procs, 32, "USER32.dll", "VkKeyScanA").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt()).toShort()

fun VkKeyScanW(ch: UShort): Short = proc(procs, 33, "USER32.dll", "VkKeyScanW").toCPointer<CFunction<(Int) -> Int>>()!!(ch.toInt()).toShort()

fun VkKeyScanExA(ch: Byte, dwhkl: CPointer<*>?): Short = proc(procs, 34, "USER32.dll", "VkKeyScanExA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ch.toInt(), address(dwhkl)).toShort()

fun VkKeyScanExA(ch: Byte, dwhkl: CValuesRef<*>?): Short = memScoped { VkKeyScanExA(ch, dwhkl?.getPointer(this)) }

fun VkKeyScanExW(ch: UShort, dwhkl: CPointer<*>?): Short = proc(procs, 35, "USER32.dll", "VkKeyScanExW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ch.toInt(), address(dwhkl)).toShort()

fun VkKeyScanExW(ch: UShort, dwhkl: CValuesRef<*>?): Short = memScoped { VkKeyScanExW(ch, dwhkl?.getPointer(this)) }

fun keybd_event(bVk: UByte, bScan: UByte, dwFlags: UInt, dwExtraInfo: ULong): Unit = proc(procs, 36, "USER32.dll", "keybd_event").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(bVk.toInt(), bScan.toInt(), dwFlags.toInt(), dwExtraInfo.toLong())

fun mouse_event(dwFlags: UInt, dx: Int, dy: Int, dwData: Int, dwExtraInfo: ULong): Unit = proc(procs, 37, "USER32.dll", "mouse_event").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Unit>>()!!(dwFlags.toInt(), dx, dy, dwData, dwExtraInfo.toLong())

fun SendInput(cInputs: UInt, pInputs: CPointer<*>?, cbSize: Int): UInt = proc(procs, 38, "USER32.dll", "SendInput").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(cInputs.toInt(), address(pInputs), cbSize).toUInt()

fun SendInput(cInputs: UInt, pInputs: CValuesRef<*>?, cbSize: Int): UInt = memScoped { SendInput(cInputs, pInputs?.getPointer(this), cbSize) }

fun GetLastInputInfo(plii: CPointer<*>?): Int = proc(procs, 39, "USER32.dll", "GetLastInputInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(plii))

fun GetLastInputInfo(plii: CValuesRef<*>?): Int = memScoped { GetLastInputInfo(plii?.getPointer(this)) }

fun MapVirtualKeyA(uCode: UInt, uMapType: UInt): UInt = proc(procs, 40, "USER32.dll", "MapVirtualKeyA").toCPointer<CFunction<(Int, Int) -> Int>>()!!(uCode.toInt(), uMapType.toInt()).toUInt()

fun MapVirtualKeyW(uCode: UInt, uMapType: UInt): UInt = proc(procs, 41, "USER32.dll", "MapVirtualKeyW").toCPointer<CFunction<(Int, Int) -> Int>>()!!(uCode.toInt(), uMapType.toInt()).toUInt()

fun MapVirtualKeyExA(uCode: UInt, uMapType: UInt, dwhkl: CPointer<*>?): UInt = proc(procs, 42, "USER32.dll", "MapVirtualKeyExA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(uCode.toInt(), uMapType.toInt(), address(dwhkl)).toUInt()

fun MapVirtualKeyExA(uCode: UInt, uMapType: UInt, dwhkl: CValuesRef<*>?): UInt = memScoped { MapVirtualKeyExA(uCode, uMapType, dwhkl?.getPointer(this)) }

fun MapVirtualKeyExW(uCode: UInt, uMapType: UInt, dwhkl: CPointer<*>?): UInt = proc(procs, 43, "USER32.dll", "MapVirtualKeyExW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(uCode.toInt(), uMapType.toInt(), address(dwhkl)).toUInt()

fun MapVirtualKeyExW(uCode: UInt, uMapType: UInt, dwhkl: CValuesRef<*>?): UInt = memScoped { MapVirtualKeyExW(uCode, uMapType, dwhkl?.getPointer(this)) }

fun GetCapture(): COpaquePointer? = proc(procs, 44, "USER32.dll", "GetCapture").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SetCapture(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 45, "USER32.dll", "SetCapture").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun SetCapture(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { SetCapture(hWnd?.getPointer(this)) }

fun ReleaseCapture(): Int = proc(procs, 46, "USER32.dll", "ReleaseCapture").toCPointer<CFunction<() -> Int>>()!!()

fun EnableWindow(hWnd: CPointer<*>?, bEnable: Int): Int = proc(procs, 47, "USER32.dll", "EnableWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hWnd), bEnable)

fun EnableWindow(hWnd: CValuesRef<*>?, bEnable: Int): Int = memScoped { EnableWindow(hWnd?.getPointer(this), bEnable) }

fun IsWindowEnabled(hWnd: CPointer<*>?): Int = proc(procs, 48, "USER32.dll", "IsWindowEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun IsWindowEnabled(hWnd: CValuesRef<*>?): Int = memScoped { IsWindowEnabled(hWnd?.getPointer(this)) }

fun DragDetect(hwnd: CPointer<*>?, pt: CValue<platform.windows.POINT>): Int = memScoped { proc(procs, 49, "USER32.dll", "DragDetect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), byValue(pt.getPointer(this), sizeOf<platform.windows.POINT>())) }

fun DragDetect(hwnd: CValuesRef<*>?, pt: CValue<platform.windows.POINT>): Int = memScoped { DragDetect(hwnd?.getPointer(this), pt) }

fun SetActiveWindow(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 50, "USER32.dll", "SetActiveWindow").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun SetActiveWindow(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { SetActiveWindow(hWnd?.getPointer(this)) }

fun BlockInput(fBlockIt: Int): Int = proc(procs, 51, "USER32.dll", "BlockInput").toCPointer<CFunction<(Int) -> Int>>()!!(fBlockIt)

class DEADKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwBoth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wchComposed: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var uFlags: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias GET_MOUSE_MOVE_POINTS_EX_RESOLUTION = UInt

const val GMMP_USE_DISPLAY_POINTS: UInt = 0x1u

const val GMMP_USE_HIGH_RESOLUTION_POINTS: UInt = 0x2u

class HARDWAREINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uMsg: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wParamL: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wParamH: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias HKL = COpaquePointer?

typealias HOT_KEY_MODIFIERS = UInt

const val MOD_ALT: UInt = 0x1u

const val MOD_CONTROL: UInt = 0x2u

const val MOD_NOREPEAT: UInt = 0x4000u

const val MOD_SHIFT: UInt = 0x4u

const val MOD_WIN: UInt = 0x8u

class INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val mi: MOUSEINPUT get() = memberAt(0L)
        val ki: KEYBDINPUT get() = memberAt(0L)
        val hi: HARDWAREINPUT get() = memberAt(0L)
    }

    var type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias INPUT_TYPE = UInt

const val INPUT_MOUSE: UInt = 0x0u

const val INPUT_KEYBOARD: UInt = 0x1u

const val INPUT_HARDWARE: UInt = 0x2u

class KBDNLSTABLES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var OEMIdentifier: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var LayoutInformation: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var NumOfVkToF: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pVkToF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumOfMouseVKey: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pusMouseVKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class KBDTABLES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var pCharModifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pVkToWcharTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDeadKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pKeyNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pKeyNamesExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pKeyNamesDead: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pusVSCtoVK: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var bMaxVSCtoVK: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
    var pVSCtoVK_E0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pVSCtoVK_E1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var fLocaleFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var nLgMax: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
    var cbLgEntry: UByte
        get() = memberAt<UByteVar>(85L).value
        set(value) {
            memberAt<UByteVar>(85L).value = value
        }
    var pLigature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var dwSubType: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
}

class KBDTABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    val wszDllName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwType: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwSubType: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class KBDTABLE_MULTI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(580, 4)

    var nTables: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aKbdTables: CPointer<KBDTABLE_DESC> get() = arrayMemberAt(4L)
}

class KBD_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSubType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class KEYBDINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var wVk: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wScan: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias KEYBD_EVENT_FLAGS = UInt

const val KEYEVENTF_EXTENDEDKEY: UInt = 0x1u

const val KEYEVENTF_KEYUP: UInt = 0x2u

const val KEYEVENTF_SCANCODE: UInt = 0x8u

const val KEYEVENTF_UNICODE: UInt = 0x4u

class LASTINPUTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class LIGATURE1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModificationNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class LIGATURE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModificationNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class LIGATURE3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModificationNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class LIGATURE4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModificationNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class LIGATURE5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModificationNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias MAP_VIRTUAL_KEY_TYPE = UInt

const val MAPVK_VK_TO_VSC: UInt = 0x0u

const val MAPVK_VSC_TO_VK: UInt = 0x1u

const val MAPVK_VK_TO_CHAR: UInt = 0x2u

const val MAPVK_VSC_TO_VK_EX: UInt = 0x3u

const val MAPVK_VK_TO_VSC_EX: UInt = 0x4u

class MODIFIERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pVkToBit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wMaxModBits: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val ModNumber: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class MOUSEINPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dx: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dy: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var mouseData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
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

class MOUSEMOVEPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var time: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwExtraInfo: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias MOUSE_EVENT_FLAGS = UInt

const val MOUSEEVENTF_ABSOLUTE: UInt = 0x8000u

const val MOUSEEVENTF_LEFTDOWN: UInt = 0x2u

const val MOUSEEVENTF_LEFTUP: UInt = 0x4u

const val MOUSEEVENTF_MIDDLEDOWN: UInt = 0x20u

const val MOUSEEVENTF_MIDDLEUP: UInt = 0x40u

const val MOUSEEVENTF_MOVE: UInt = 0x1u

const val MOUSEEVENTF_RIGHTDOWN: UInt = 0x8u

const val MOUSEEVENTF_RIGHTUP: UInt = 0x10u

const val MOUSEEVENTF_WHEEL: UInt = 0x800u

const val MOUSEEVENTF_XDOWN: UInt = 0x80u

const val MOUSEEVENTF_XUP: UInt = 0x100u

const val MOUSEEVENTF_HWHEEL: UInt = 0x1000u

const val MOUSEEVENTF_MOVE_NOCOALESCE: UInt = 0x2000u

const val MOUSEEVENTF_VIRTUALDESK: UInt = 0x4000u

class TRACKMOUSEEVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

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
    var hwndTrack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwHoverTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias TRACKMOUSEEVENT_FLAGS = UInt

const val TME_CANCEL: UInt = 0x80000000u

const val TME_HOVER: UInt = 0x1u

const val TME_LEAVE: UInt = 0x2u

const val TME_NONCLIENT: UInt = 0x10u

const val TME_QUERY: UInt = 0x40000000u

typealias VIRTUAL_KEY = UShort

const val VK_0: UShort = 48u

const val VK_1: UShort = 49u

const val VK_2: UShort = 50u

const val VK_3: UShort = 51u

const val VK_4: UShort = 52u

const val VK_5: UShort = 53u

const val VK_6: UShort = 54u

const val VK_7: UShort = 55u

const val VK_8: UShort = 56u

const val VK_9: UShort = 57u

const val VK_A: UShort = 65u

const val VK_B: UShort = 66u

const val VK_C: UShort = 67u

const val VK_D: UShort = 68u

const val VK_E: UShort = 69u

const val VK_F_: UShort = 70u

const val VK_G: UShort = 71u

const val VK_H: UShort = 72u

const val VK_I: UShort = 73u

const val VK_J: UShort = 74u

const val VK_K: UShort = 75u

const val VK_L: UShort = 76u

const val VK_M: UShort = 77u

const val VK_N: UShort = 78u

const val VK_O: UShort = 79u

const val VK_P: UShort = 80u

const val VK_Q: UShort = 81u

const val VK_R: UShort = 82u

const val VK_S: UShort = 83u

const val VK_T: UShort = 84u

const val VK_U: UShort = 85u

const val VK_V: UShort = 86u

const val VK_W: UShort = 87u

const val VK_X: UShort = 88u

const val VK_Y: UShort = 89u

const val VK_Z: UShort = 90u

const val VK_ABNT_C1: UShort = 193u

const val VK_ABNT_C2: UShort = 194u

const val VK_DBE_ALPHANUMERIC: UShort = 240u

const val VK_DBE_CODEINPUT: UShort = 250u

const val VK_DBE_DBCSCHAR: UShort = 244u

const val VK_DBE_DETERMINESTRING: UShort = 252u

const val VK_DBE_ENTERDLGCONVERSIONMODE: UShort = 253u

const val VK_DBE_ENTERIMECONFIGMODE: UShort = 248u

const val VK_DBE_ENTERWORDREGISTERMODE: UShort = 247u

const val VK_DBE_FLUSHSTRING: UShort = 249u

const val VK_DBE_HIRAGANA: UShort = 242u

const val VK_DBE_KATAKANA: UShort = 241u

const val VK_DBE_NOCODEINPUT: UShort = 251u

const val VK_DBE_NOROMAN: UShort = 246u

const val VK_DBE_ROMAN: UShort = 245u

const val VK_DBE_SBCSCHAR: UShort = 243u

const val VK__none_: UShort = 255u

const val VK_LBUTTON: UShort = 1u

const val VK_RBUTTON: UShort = 2u

const val VK_CANCEL: UShort = 3u

const val VK_MBUTTON: UShort = 4u

const val VK_XBUTTON1: UShort = 5u

const val VK_XBUTTON2: UShort = 6u

const val VK_BACK: UShort = 8u

const val VK_TAB: UShort = 9u

const val VK_CLEAR: UShort = 12u

const val VK_RETURN: UShort = 13u

const val VK_SHIFT: UShort = 16u

const val VK_CONTROL: UShort = 17u

const val VK_MENU: UShort = 18u

const val VK_PAUSE: UShort = 19u

const val VK_CAPITAL: UShort = 20u

const val VK_KANA: UShort = 21u

const val VK_HANGEUL: UShort = 21u

const val VK_HANGUL: UShort = 21u

const val VK_IME_ON: UShort = 22u

const val VK_JUNJA: UShort = 23u

const val VK_FINAL: UShort = 24u

const val VK_HANJA: UShort = 25u

const val VK_KANJI: UShort = 25u

const val VK_IME_OFF: UShort = 26u

const val VK_ESCAPE: UShort = 27u

const val VK_CONVERT: UShort = 28u

const val VK_NONCONVERT: UShort = 29u

const val VK_ACCEPT: UShort = 30u

const val VK_MODECHANGE: UShort = 31u

const val VK_SPACE: UShort = 32u

const val VK_PRIOR: UShort = 33u

const val VK_NEXT: UShort = 34u

const val VK_END: UShort = 35u

const val VK_HOME: UShort = 36u

const val VK_LEFT: UShort = 37u

const val VK_UP: UShort = 38u

const val VK_RIGHT: UShort = 39u

const val VK_DOWN: UShort = 40u

const val VK_SELECT: UShort = 41u

const val VK_PRINT: UShort = 42u

const val VK_EXECUTE: UShort = 43u

const val VK_SNAPSHOT: UShort = 44u

const val VK_INSERT: UShort = 45u

const val VK_DELETE: UShort = 46u

const val VK_HELP: UShort = 47u

const val VK_LWIN: UShort = 91u

const val VK_RWIN: UShort = 92u

const val VK_APPS: UShort = 93u

const val VK_SLEEP: UShort = 95u

const val VK_NUMPAD0: UShort = 96u

const val VK_NUMPAD1: UShort = 97u

const val VK_NUMPAD2: UShort = 98u

const val VK_NUMPAD3: UShort = 99u

const val VK_NUMPAD4: UShort = 100u

const val VK_NUMPAD5: UShort = 101u

const val VK_NUMPAD6: UShort = 102u

const val VK_NUMPAD7: UShort = 103u

const val VK_NUMPAD8: UShort = 104u

const val VK_NUMPAD9: UShort = 105u

const val VK_MULTIPLY: UShort = 106u

const val VK_ADD: UShort = 107u

const val VK_SEPARATOR: UShort = 108u

const val VK_SUBTRACT: UShort = 109u

const val VK_DECIMAL: UShort = 110u

const val VK_DIVIDE: UShort = 111u

const val VK_F1: UShort = 112u

const val VK_F2: UShort = 113u

const val VK_F3: UShort = 114u

const val VK_F4: UShort = 115u

const val VK_F5: UShort = 116u

const val VK_F6: UShort = 117u

const val VK_F7: UShort = 118u

const val VK_F8: UShort = 119u

const val VK_F9: UShort = 120u

const val VK_F10: UShort = 121u

const val VK_F11: UShort = 122u

const val VK_F12: UShort = 123u

const val VK_F13: UShort = 124u

const val VK_F14: UShort = 125u

const val VK_F15: UShort = 126u

const val VK_F16: UShort = 127u

const val VK_F17: UShort = 128u

const val VK_F18: UShort = 129u

const val VK_F19: UShort = 130u

const val VK_F20: UShort = 131u

const val VK_F21: UShort = 132u

const val VK_F22: UShort = 133u

const val VK_F23: UShort = 134u

const val VK_F24: UShort = 135u

const val VK_NAVIGATION_VIEW: UShort = 136u

const val VK_NAVIGATION_MENU: UShort = 137u

const val VK_NAVIGATION_UP: UShort = 138u

const val VK_NAVIGATION_DOWN: UShort = 139u

const val VK_NAVIGATION_LEFT: UShort = 140u

const val VK_NAVIGATION_RIGHT: UShort = 141u

const val VK_NAVIGATION_ACCEPT: UShort = 142u

const val VK_NAVIGATION_CANCEL: UShort = 143u

const val VK_NUMLOCK: UShort = 144u

const val VK_SCROLL: UShort = 145u

const val VK_OEM_NEC_EQUAL: UShort = 146u

const val VK_OEM_FJ_JISHO: UShort = 146u

const val VK_OEM_FJ_MASSHOU: UShort = 147u

const val VK_OEM_FJ_TOUROKU: UShort = 148u

const val VK_OEM_FJ_LOYA: UShort = 149u

const val VK_OEM_FJ_ROYA: UShort = 150u

const val VK_LSHIFT: UShort = 160u

const val VK_RSHIFT: UShort = 161u

const val VK_LCONTROL: UShort = 162u

const val VK_RCONTROL: UShort = 163u

const val VK_LMENU: UShort = 164u

const val VK_RMENU: UShort = 165u

const val VK_BROWSER_BACK: UShort = 166u

const val VK_BROWSER_FORWARD: UShort = 167u

const val VK_BROWSER_REFRESH: UShort = 168u

const val VK_BROWSER_STOP: UShort = 169u

const val VK_BROWSER_SEARCH: UShort = 170u

const val VK_BROWSER_FAVORITES: UShort = 171u

const val VK_BROWSER_HOME: UShort = 172u

const val VK_VOLUME_MUTE: UShort = 173u

const val VK_VOLUME_DOWN: UShort = 174u

const val VK_VOLUME_UP: UShort = 175u

const val VK_MEDIA_NEXT_TRACK: UShort = 176u

const val VK_MEDIA_PREV_TRACK: UShort = 177u

const val VK_MEDIA_STOP: UShort = 178u

const val VK_MEDIA_PLAY_PAUSE: UShort = 179u

const val VK_LAUNCH_MAIL: UShort = 180u

const val VK_LAUNCH_MEDIA_SELECT: UShort = 181u

const val VK_LAUNCH_APP1: UShort = 182u

const val VK_LAUNCH_APP2: UShort = 183u

const val VK_OEM_1: UShort = 186u

const val VK_OEM_PLUS: UShort = 187u

const val VK_OEM_COMMA: UShort = 188u

const val VK_OEM_MINUS: UShort = 189u

const val VK_OEM_PERIOD: UShort = 190u

const val VK_OEM_2: UShort = 191u

const val VK_OEM_3: UShort = 192u

const val VK_GAMEPAD_A: UShort = 195u

const val VK_GAMEPAD_B: UShort = 196u

const val VK_GAMEPAD_X: UShort = 197u

const val VK_GAMEPAD_Y: UShort = 198u

const val VK_GAMEPAD_RIGHT_SHOULDER: UShort = 199u

const val VK_GAMEPAD_LEFT_SHOULDER: UShort = 200u

const val VK_GAMEPAD_LEFT_TRIGGER: UShort = 201u

const val VK_GAMEPAD_RIGHT_TRIGGER: UShort = 202u

const val VK_GAMEPAD_DPAD_UP: UShort = 203u

const val VK_GAMEPAD_DPAD_DOWN: UShort = 204u

const val VK_GAMEPAD_DPAD_LEFT: UShort = 205u

const val VK_GAMEPAD_DPAD_RIGHT: UShort = 206u

const val VK_GAMEPAD_MENU: UShort = 207u

const val VK_GAMEPAD_VIEW: UShort = 208u

const val VK_GAMEPAD_LEFT_THUMBSTICK_BUTTON: UShort = 209u

const val VK_GAMEPAD_RIGHT_THUMBSTICK_BUTTON: UShort = 210u

const val VK_GAMEPAD_LEFT_THUMBSTICK_UP: UShort = 211u

const val VK_GAMEPAD_LEFT_THUMBSTICK_DOWN: UShort = 212u

const val VK_GAMEPAD_LEFT_THUMBSTICK_RIGHT: UShort = 213u

const val VK_GAMEPAD_LEFT_THUMBSTICK_LEFT: UShort = 214u

const val VK_GAMEPAD_RIGHT_THUMBSTICK_UP: UShort = 215u

const val VK_GAMEPAD_RIGHT_THUMBSTICK_DOWN: UShort = 216u

const val VK_GAMEPAD_RIGHT_THUMBSTICK_RIGHT: UShort = 217u

const val VK_GAMEPAD_RIGHT_THUMBSTICK_LEFT: UShort = 218u

const val VK_OEM_4: UShort = 219u

const val VK_OEM_5: UShort = 220u

const val VK_OEM_6: UShort = 221u

const val VK_OEM_7: UShort = 222u

const val VK_OEM_8: UShort = 223u

const val VK_OEM_AX: UShort = 225u

const val VK_OEM_102: UShort = 226u

const val VK_ICO_HELP: UShort = 227u

const val VK_ICO_00: UShort = 228u

const val VK_PROCESSKEY: UShort = 229u

const val VK_ICO_CLEAR: UShort = 230u

const val VK_PACKET: UShort = 231u

const val VK_OEM_RESET: UShort = 233u

const val VK_OEM_JUMP: UShort = 234u

const val VK_OEM_PA1: UShort = 235u

const val VK_OEM_PA2: UShort = 236u

const val VK_OEM_PA3: UShort = 237u

const val VK_OEM_WSCTRL: UShort = 238u

const val VK_OEM_CUSEL: UShort = 239u

const val VK_OEM_ATTN: UShort = 240u

const val VK_OEM_FINISH: UShort = 241u

const val VK_OEM_COPY: UShort = 242u

const val VK_OEM_AUTO: UShort = 243u

const val VK_OEM_ENLW: UShort = 244u

const val VK_OEM_BACKTAB: UShort = 245u

const val VK_ATTN: UShort = 246u

const val VK_CRSEL: UShort = 247u

const val VK_EXSEL: UShort = 248u

const val VK_EREOF: UShort = 249u

const val VK_PLAY: UShort = 250u

const val VK_ZOOM: UShort = 251u

const val VK_NONAME: UShort = 252u

const val VK_PA1: UShort = 253u

const val VK_OEM_CLEAR: UShort = 254u

class VK_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 4)

    var Vk: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NLSFEProcType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var NLSFEProcCurrent: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var NLSFEProcSwitch: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val NLSFEProc: CPointer<VK_FPARAM> get() = arrayMemberAt(4L)
    val NLSFEProcAlt: CPointer<VK_FPARAM> get() = arrayMemberAt(68L)
}

class VK_FPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NLSFEProcIndex: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NLSFEProcParam: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class VK_TO_BIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Vk: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ModBits: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class VK_TO_WCHARS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS10(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS7(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS8(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHARS9(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var VirtualKey: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Attributes: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wch: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class VK_TO_WCHAR_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pVkToWchars: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nModifications: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var cbSize: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class VK_VSC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Vk: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Vsc: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class VSC_LPWSTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var vsc: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var pwsz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VSC_VK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Vsc: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Vk: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

