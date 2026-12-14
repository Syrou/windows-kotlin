@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.console

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(136)

typealias ALLOC_CONSOLE_MODE = Int

const val ALLOC_CONSOLE_MODE_DEFAULT: Int = 0

const val ALLOC_CONSOLE_MODE_NEW_WINDOW: Int = 1

const val ALLOC_CONSOLE_MODE_NO_WINDOW: Int = 2

class ALLOC_CONSOLE_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var mode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var useShowWindow: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var showWindow: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

typealias ALLOC_CONSOLE_RESULT = Int

const val ALLOC_CONSOLE_RESULT_NO_CONSOLE: Int = 0

const val ALLOC_CONSOLE_RESULT_NEW_CONSOLE: Int = 1

const val ALLOC_CONSOLE_RESULT_EXISTING_CONSOLE: Int = 2

class APPKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Modifier: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ScanCode: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

const val CONSOLE_TEXTMODE_BUFFER: UInt = 0x1u

const val CONSOLE_SELECTION_INVERTED: UInt = 0x10u

const val VDM_HIDE_WINDOW: UInt = 0x1u

const val VDM_IS_ICONIC: UInt = 0x2u

const val VDM_CLIENT_RECT: UInt = 0x3u

const val VDM_CLIENT_TO_SCREEN: UInt = 0x4u

const val VDM_SCREEN_TO_CLIENT: UInt = 0x5u

const val VDM_IS_HIDDEN: UInt = 0x6u

const val VDM_FULLSCREEN_NOPAINT: UInt = 0x7u

const val VDM_SET_VIDEO_MODE: UInt = 0x8u

const val CONSOLE_UNREGISTER_VDM: UInt = 0x0u

const val CONSOLE_REGISTER_VDM: UInt = 0x1u

const val CONSOLE_REGISTER_WOW: UInt = 0x2u

const val CONSOLE_NOSHORTCUTKEY: UInt = 0x0u

const val CONSOLE_ALTTAB: UInt = 0x1u

const val CONSOLE_ALTESC: UInt = 0x2u

const val CONSOLE_ALTSPACE: UInt = 0x4u

const val CONSOLE_ALTENTER: UInt = 0x8u

const val CONSOLE_ALTPRTSC: UInt = 0x10u

const val CONSOLE_PRTSC: UInt = 0x20u

const val CONSOLE_CTRLESC: UInt = 0x40u

const val CONSOLE_MODIFIER_SHIFT: UInt = 0x3u

const val CONSOLE_MODIFIER_CONTROL: UInt = 0x4u

const val CONSOLE_MODIFIER_ALT: UInt = 0x8u

const val CHAR_TYPE_SBCS: UInt = 0x0u

const val CHAR_TYPE_LEADING: UInt = 0x2u

const val CHAR_TYPE_TRAILING: UInt = 0x3u

const val CONSOLE_HANDLE_SIGNATURE: UInt = 0x3u

const val CONSOLE_HANDLE_NEVERSET: UInt = 0x10000000u

const val CONSOLE_INPUT_STRING: String = "CONIN\$"

const val CONSOLE_OUTPUT_STRING: String = "CONOUT\$"

const val CONSOLE_GENERIC: String = "CON"

const val PID_CONSOLE_FORCEV2: UInt = 0x1u

const val PID_CONSOLE_WRAPTEXT: UInt = 0x2u

const val PID_CONSOLE_FILTERONPASTE: UInt = 0x3u

const val PID_CONSOLE_CTRLKEYSDISABLED: UInt = 0x4u

const val PID_CONSOLE_LINESELECTION: UInt = 0x5u

const val PID_CONSOLE_WINDOWTRANSPARENCY: UInt = 0x6u

const val PID_CONSOLE_WINDOWMAXIMIZED: UInt = 0x7u

const val PID_CONSOLE_CURSOR_TYPE: UInt = 0x8u

const val PID_CONSOLE_CURSOR_COLOR: UInt = 0x9u

const val PID_CONSOLE_INTERCEPT_COPY_PASTE: UInt = 0xau

const val PID_CONSOLE_DEFAULTFOREGROUND: UInt = 0xbu

const val PID_CONSOLE_DEFAULTBACKGROUND: UInt = 0xcu

const val PID_CONSOLE_TERMINALSCROLLING: UInt = 0xdu

const val ATTACH_PARENT_PROCESS: UInt = 0xffffffffu

const val CTRL_C_EVENT: UInt = 0x0u

const val CTRL_BREAK_EVENT: UInt = 0x1u

const val CTRL_CLOSE_EVENT: UInt = 0x2u

const val CTRL_LOGOFF_EVENT: UInt = 0x5u

const val CTRL_SHUTDOWN_EVENT: UInt = 0x6u

const val PSEUDOCONSOLE_INHERIT_CURSOR: UInt = 0x1u

const val CONSOLE_NO_SELECTION: UInt = 0x0u

const val CONSOLE_SELECTION_IN_PROGRESS: UInt = 0x1u

const val CONSOLE_SELECTION_NOT_EMPTY: UInt = 0x2u

const val CONSOLE_MOUSE_SELECTION: UInt = 0x4u

const val CONSOLE_MOUSE_DOWN: UInt = 0x8u

const val HISTORY_NO_DUP_FLAG: UInt = 0x1u

const val CONSOLE_FULLSCREEN: UInt = 0x1u

const val CONSOLE_FULLSCREEN_HARDWARE: UInt = 0x2u

const val CONSOLE_FULLSCREEN_MODE: UInt = 0x1u

const val CONSOLE_WINDOWED_MODE: UInt = 0x2u

const val RIGHT_ALT_PRESSED: UInt = 0x1u

const val LEFT_ALT_PRESSED: UInt = 0x2u

const val RIGHT_CTRL_PRESSED: UInt = 0x4u

const val LEFT_CTRL_PRESSED: UInt = 0x8u

const val SHIFT_PRESSED: UInt = 0x10u

const val NUMLOCK_ON: UInt = 0x20u

const val SCROLLLOCK_ON: UInt = 0x40u

const val CAPSLOCK_ON: UInt = 0x80u

const val ENHANCED_KEY: UInt = 0x100u

const val NLS_DBCSCHAR: UInt = 0x10000u

const val NLS_ALPHANUMERIC: UInt = 0x0u

const val NLS_KATAKANA: UInt = 0x20000u

const val NLS_HIRAGANA: UInt = 0x40000u

const val NLS_ROMAN: UInt = 0x400000u

const val NLS_IME_CONVERSION: UInt = 0x800000u

const val ALTNUMPAD_BIT: UInt = 0x4000000u

const val NLS_IME_DISABLE: UInt = 0x20000000u

const val FROM_LEFT_1ST_BUTTON_PRESSED: UInt = 0x1u

const val RIGHTMOST_BUTTON_PRESSED: UInt = 0x2u

const val FROM_LEFT_2ND_BUTTON_PRESSED: UInt = 0x4u

const val FROM_LEFT_3RD_BUTTON_PRESSED: UInt = 0x8u

const val FROM_LEFT_4TH_BUTTON_PRESSED: UInt = 0x10u

const val MOUSE_MOVED: UInt = 0x1u

const val DOUBLE_CLICK: UInt = 0x2u

const val MOUSE_WHEELED: UInt = 0x4u

const val MOUSE_HWHEELED: UInt = 0x8u

const val KEY_EVENT: UInt = 0x1u

const val MOUSE_EVENT: UInt = 0x2u

const val WINDOW_BUFFER_SIZE_EVENT: UInt = 0x4u

const val MENU_EVENT: UInt = 0x8u

const val FOCUS_EVENT: UInt = 0x10u

fun AllocConsole(): Int = proc(procs, 0, "KERNEL32.dll", "AllocConsole").toCPointer<CFunction<() -> Int>>()!!()

fun AllocConsoleWithOptions(options: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "AllocConsoleWithOptions").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(options), address(result))

fun AllocConsoleWithOptions(options: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { AllocConsoleWithOptions(options?.getPointer(this), result?.getPointer(this)) }

fun FreeConsole(): Int = proc(procs, 2, "KERNEL32.dll", "FreeConsole").toCPointer<CFunction<() -> Int>>()!!()

fun AttachConsole(dwProcessId: UInt): Int = proc(procs, 3, "KERNEL32.dll", "AttachConsole").toCPointer<CFunction<(Int) -> Int>>()!!(dwProcessId.toInt())

fun GetConsoleCP(): UInt = proc(procs, 4, "KERNEL32.dll", "GetConsoleCP").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetConsoleOutputCP(): UInt = proc(procs, 5, "KERNEL32.dll", "GetConsoleOutputCP").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetConsoleMode(hConsoleHandle: CPointer<*>?, lpMode: CPointer<*>?): Int = proc(procs, 6, "KERNEL32.dll", "GetConsoleMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleHandle), address(lpMode))

fun GetConsoleMode(hConsoleHandle: CValuesRef<*>?, lpMode: CValuesRef<*>?): Int = memScoped { GetConsoleMode(hConsoleHandle?.getPointer(this), lpMode?.getPointer(this)) }

fun SetConsoleMode(hConsoleHandle: CPointer<*>?, dwMode: UInt): Int = proc(procs, 7, "KERNEL32.dll", "SetConsoleMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hConsoleHandle), dwMode.toInt())

fun SetConsoleMode(hConsoleHandle: CValuesRef<*>?, dwMode: UInt): Int = memScoped { SetConsoleMode(hConsoleHandle?.getPointer(this), dwMode) }

fun GetNumberOfConsoleInputEvents(hConsoleInput: CPointer<*>?, lpNumberOfEvents: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "GetNumberOfConsoleInputEvents").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleInput), address(lpNumberOfEvents))

fun GetNumberOfConsoleInputEvents(hConsoleInput: CValuesRef<*>?, lpNumberOfEvents: CValuesRef<*>?): Int = memScoped { GetNumberOfConsoleInputEvents(hConsoleInput?.getPointer(this), lpNumberOfEvents?.getPointer(this)) }

fun ReadConsoleInputA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "ReadConsoleInputA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead))

fun ReadConsoleInputA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?): Int = memScoped { ReadConsoleInputA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this)) }

fun ReadConsoleInputW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "ReadConsoleInputW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead))

fun ReadConsoleInputW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?): Int = memScoped { ReadConsoleInputW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this)) }

fun PeekConsoleInputA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "PeekConsoleInputA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead))

fun PeekConsoleInputA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?): Int = memScoped { PeekConsoleInputA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this)) }

fun PeekConsoleInputW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "PeekConsoleInputW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead))

fun PeekConsoleInputW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?): Int = memScoped { PeekConsoleInputW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this)) }

fun ReadConsoleA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfCharsToRead: UInt, lpNumberOfCharsRead: CPointer<*>?, pInputControl: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "ReadConsoleA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nNumberOfCharsToRead.toInt(), address(lpNumberOfCharsRead), address(pInputControl))

fun ReadConsoleA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfCharsToRead: UInt, lpNumberOfCharsRead: CValuesRef<*>?, pInputControl: CValuesRef<*>?): Int = memScoped { ReadConsoleA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfCharsToRead, lpNumberOfCharsRead?.getPointer(this), pInputControl?.getPointer(this)) }

fun ReadConsoleW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfCharsToRead: UInt, lpNumberOfCharsRead: CPointer<*>?, pInputControl: CPointer<*>?): Int = proc(procs, 14, "KERNEL32.dll", "ReadConsoleW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nNumberOfCharsToRead.toInt(), address(lpNumberOfCharsRead), address(pInputControl))

fun ReadConsoleW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfCharsToRead: UInt, lpNumberOfCharsRead: CValuesRef<*>?, pInputControl: CValuesRef<*>?): Int = memScoped { ReadConsoleW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfCharsToRead, lpNumberOfCharsRead?.getPointer(this), pInputControl?.getPointer(this)) }

fun WriteConsoleA(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfCharsToWrite: UInt, lpNumberOfCharsWritten: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 15, "KERNEL32.dll", "WriteConsoleA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), nNumberOfCharsToWrite.toInt(), address(lpNumberOfCharsWritten), address(lpReserved))

fun WriteConsoleA(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfCharsToWrite: UInt, lpNumberOfCharsWritten: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { WriteConsoleA(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfCharsToWrite, lpNumberOfCharsWritten?.getPointer(this), lpReserved?.getPointer(this)) }

fun WriteConsoleW(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfCharsToWrite: UInt, lpNumberOfCharsWritten: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 16, "KERNEL32.dll", "WriteConsoleW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), nNumberOfCharsToWrite.toInt(), address(lpNumberOfCharsWritten), address(lpReserved))

fun WriteConsoleW(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfCharsToWrite: UInt, lpNumberOfCharsWritten: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { WriteConsoleW(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfCharsToWrite, lpNumberOfCharsWritten?.getPointer(this), lpReserved?.getPointer(this)) }

fun SetConsoleCtrlHandler(HandlerRoutine: CPointer<*>?, Add: Int): Int = proc(procs, 17, "KERNEL32.dll", "SetConsoleCtrlHandler").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(HandlerRoutine), Add)

fun SetConsoleCtrlHandler(HandlerRoutine: CValuesRef<*>?, Add: Int): Int = memScoped { SetConsoleCtrlHandler(HandlerRoutine?.getPointer(this), Add) }

fun CreatePseudoConsole(size: CValue<COORD>, hInput: CPointer<*>?, hOutput: CPointer<*>?, dwFlags: UInt, phPC: CPointer<*>?): Int = memScoped { proc(procs, 18, "KERNEL32.dll", "CreatePseudoConsole").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(byValue(size.getPointer(this), sizeOf<COORD>()), address(hInput), address(hOutput), dwFlags.toInt(), address(phPC)) }

fun CreatePseudoConsole(size: CValue<COORD>, hInput: CValuesRef<*>?, hOutput: CValuesRef<*>?, dwFlags: UInt, phPC: CValuesRef<*>?): Int = memScoped { CreatePseudoConsole(size, hInput?.getPointer(this), hOutput?.getPointer(this), dwFlags, phPC?.getPointer(this)) }

fun ResizePseudoConsole(hPC: Long, size: CValue<COORD>): Int = memScoped { proc(procs, 19, "KERNEL32.dll", "ResizePseudoConsole").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPC, byValue(size.getPointer(this), sizeOf<COORD>())) }

fun ClosePseudoConsole(hPC: Long): Unit = proc(procs, 20, "KERNEL32.dll", "ClosePseudoConsole").toCPointer<CFunction<(Long) -> Unit>>()!!(hPC)

fun ReleasePseudoConsole(hPC: Long): Int = proc(procs, 21, "KERNEL32.dll", "ReleasePseudoConsole").toCPointer<CFunction<(Long) -> Int>>()!!(hPC)

fun FillConsoleOutputCharacterA(hConsoleOutput: CPointer<*>?, cCharacter: Byte, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CPointer<*>?): Int = memScoped { proc(procs, 22, "KERNEL32.dll", "FillConsoleOutputCharacterA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), cCharacter.toInt(), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsWritten)) }

fun FillConsoleOutputCharacterA(hConsoleOutput: CValuesRef<*>?, cCharacter: Byte, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CValuesRef<*>?): Int = memScoped { FillConsoleOutputCharacterA(hConsoleOutput?.getPointer(this), cCharacter, nLength, dwWriteCoord, lpNumberOfCharsWritten?.getPointer(this)) }

fun FillConsoleOutputCharacterW(hConsoleOutput: CPointer<*>?, cCharacter: UShort, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CPointer<*>?): Int = memScoped { proc(procs, 23, "KERNEL32.dll", "FillConsoleOutputCharacterW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), cCharacter.toInt(), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsWritten)) }

fun FillConsoleOutputCharacterW(hConsoleOutput: CValuesRef<*>?, cCharacter: UShort, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CValuesRef<*>?): Int = memScoped { FillConsoleOutputCharacterW(hConsoleOutput?.getPointer(this), cCharacter, nLength, dwWriteCoord, lpNumberOfCharsWritten?.getPointer(this)) }

fun FillConsoleOutputAttribute(hConsoleOutput: CPointer<*>?, wAttribute: UShort, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfAttrsWritten: CPointer<*>?): Int = memScoped { proc(procs, 24, "KERNEL32.dll", "FillConsoleOutputAttribute").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), wAttribute.toInt(), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfAttrsWritten)) }

fun FillConsoleOutputAttribute(hConsoleOutput: CValuesRef<*>?, wAttribute: UShort, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfAttrsWritten: CValuesRef<*>?): Int = memScoped { FillConsoleOutputAttribute(hConsoleOutput?.getPointer(this), wAttribute, nLength, dwWriteCoord, lpNumberOfAttrsWritten?.getPointer(this)) }

fun GenerateConsoleCtrlEvent(dwCtrlEvent: UInt, dwProcessGroupId: UInt): Int = proc(procs, 25, "KERNEL32.dll", "GenerateConsoleCtrlEvent").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwCtrlEvent.toInt(), dwProcessGroupId.toInt())

fun CreateConsoleScreenBuffer(dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwFlags: UInt, lpScreenBufferData: CPointer<*>?): COpaquePointer? = proc(procs, 26, "KERNEL32.dll", "CreateConsoleScreenBuffer").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwFlags.toInt(), address(lpScreenBufferData)).toCPointer<COpaque>()

fun CreateConsoleScreenBuffer(dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwFlags: UInt, lpScreenBufferData: CValuesRef<*>?): COpaquePointer? = memScoped { CreateConsoleScreenBuffer(dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwFlags, lpScreenBufferData?.getPointer(this)) }

fun SetConsoleActiveScreenBuffer(hConsoleOutput: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "SetConsoleActiveScreenBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConsoleOutput))

fun SetConsoleActiveScreenBuffer(hConsoleOutput: CValuesRef<*>?): Int = memScoped { SetConsoleActiveScreenBuffer(hConsoleOutput?.getPointer(this)) }

fun FlushConsoleInputBuffer(hConsoleInput: CPointer<*>?): Int = proc(procs, 28, "KERNEL32.dll", "FlushConsoleInputBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConsoleInput))

fun FlushConsoleInputBuffer(hConsoleInput: CValuesRef<*>?): Int = memScoped { FlushConsoleInputBuffer(hConsoleInput?.getPointer(this)) }

fun SetConsoleCP(wCodePageID: UInt): Int = proc(procs, 29, "KERNEL32.dll", "SetConsoleCP").toCPointer<CFunction<(Int) -> Int>>()!!(wCodePageID.toInt())

fun SetConsoleOutputCP(wCodePageID: UInt): Int = proc(procs, 30, "KERNEL32.dll", "SetConsoleOutputCP").toCPointer<CFunction<(Int) -> Int>>()!!(wCodePageID.toInt())

fun GetConsoleCursorInfo(hConsoleOutput: CPointer<*>?, lpConsoleCursorInfo: CPointer<*>?): Int = proc(procs, 31, "KERNEL32.dll", "GetConsoleCursorInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpConsoleCursorInfo))

fun GetConsoleCursorInfo(hConsoleOutput: CValuesRef<*>?, lpConsoleCursorInfo: CValuesRef<*>?): Int = memScoped { GetConsoleCursorInfo(hConsoleOutput?.getPointer(this), lpConsoleCursorInfo?.getPointer(this)) }

fun SetConsoleCursorInfo(hConsoleOutput: CPointer<*>?, lpConsoleCursorInfo: CPointer<*>?): Int = proc(procs, 32, "KERNEL32.dll", "SetConsoleCursorInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpConsoleCursorInfo))

fun SetConsoleCursorInfo(hConsoleOutput: CValuesRef<*>?, lpConsoleCursorInfo: CValuesRef<*>?): Int = memScoped { SetConsoleCursorInfo(hConsoleOutput?.getPointer(this), lpConsoleCursorInfo?.getPointer(this)) }

fun GetConsoleScreenBufferInfo(hConsoleOutput: CPointer<*>?, lpConsoleScreenBufferInfo: CPointer<*>?): Int = proc(procs, 33, "KERNEL32.dll", "GetConsoleScreenBufferInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpConsoleScreenBufferInfo))

fun GetConsoleScreenBufferInfo(hConsoleOutput: CValuesRef<*>?, lpConsoleScreenBufferInfo: CValuesRef<*>?): Int = memScoped { GetConsoleScreenBufferInfo(hConsoleOutput?.getPointer(this), lpConsoleScreenBufferInfo?.getPointer(this)) }

fun GetConsoleScreenBufferInfoEx(hConsoleOutput: CPointer<*>?, lpConsoleScreenBufferInfoEx: CPointer<*>?): Int = proc(procs, 34, "KERNEL32.dll", "GetConsoleScreenBufferInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpConsoleScreenBufferInfoEx))

fun GetConsoleScreenBufferInfoEx(hConsoleOutput: CValuesRef<*>?, lpConsoleScreenBufferInfoEx: CValuesRef<*>?): Int = memScoped { GetConsoleScreenBufferInfoEx(hConsoleOutput?.getPointer(this), lpConsoleScreenBufferInfoEx?.getPointer(this)) }

fun SetConsoleScreenBufferInfoEx(hConsoleOutput: CPointer<*>?, lpConsoleScreenBufferInfoEx: CPointer<*>?): Int = proc(procs, 35, "KERNEL32.dll", "SetConsoleScreenBufferInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpConsoleScreenBufferInfoEx))

fun SetConsoleScreenBufferInfoEx(hConsoleOutput: CValuesRef<*>?, lpConsoleScreenBufferInfoEx: CValuesRef<*>?): Int = memScoped { SetConsoleScreenBufferInfoEx(hConsoleOutput?.getPointer(this), lpConsoleScreenBufferInfoEx?.getPointer(this)) }

fun SetConsoleScreenBufferSize(hConsoleOutput: CPointer<*>?, dwSize: CValue<COORD>): Int = memScoped { proc(procs, 36, "KERNEL32.dll", "SetConsoleScreenBufferSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), byValue(dwSize.getPointer(this), sizeOf<COORD>())) }

fun SetConsoleScreenBufferSize(hConsoleOutput: CValuesRef<*>?, dwSize: CValue<COORD>): Int = memScoped { SetConsoleScreenBufferSize(hConsoleOutput?.getPointer(this), dwSize) }

fun SetConsoleCursorPosition(hConsoleOutput: CPointer<*>?, dwCursorPosition: CValue<COORD>): Int = memScoped { proc(procs, 37, "KERNEL32.dll", "SetConsoleCursorPosition").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), byValue(dwCursorPosition.getPointer(this), sizeOf<COORD>())) }

fun SetConsoleCursorPosition(hConsoleOutput: CValuesRef<*>?, dwCursorPosition: CValue<COORD>): Int = memScoped { SetConsoleCursorPosition(hConsoleOutput?.getPointer(this), dwCursorPosition) }

fun SetConsoleTextAttribute(hConsoleOutput: CPointer<*>?, wAttributes: UShort): Int = proc(procs, 38, "KERNEL32.dll", "SetConsoleTextAttribute").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hConsoleOutput), wAttributes.toInt())

fun SetConsoleTextAttribute(hConsoleOutput: CValuesRef<*>?, wAttributes: UShort): Int = memScoped { SetConsoleTextAttribute(hConsoleOutput?.getPointer(this), wAttributes) }

fun SetConsoleWindowInfo(hConsoleOutput: CPointer<*>?, bAbsolute: Int, lpConsoleWindow: CPointer<*>?): Int = proc(procs, 39, "KERNEL32.dll", "SetConsoleWindowInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConsoleOutput), bAbsolute, address(lpConsoleWindow))

fun SetConsoleWindowInfo(hConsoleOutput: CValuesRef<*>?, bAbsolute: Int, lpConsoleWindow: CValuesRef<*>?): Int = memScoped { SetConsoleWindowInfo(hConsoleOutput?.getPointer(this), bAbsolute, lpConsoleWindow?.getPointer(this)) }

fun WriteConsoleOutputCharacterA(hConsoleOutput: CPointer<*>?, lpCharacter: CPointer<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CPointer<*>?): Int = memScoped { proc(procs, 40, "KERNEL32.dll", "WriteConsoleOutputCharacterA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpCharacter), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsWritten)) }

fun WriteConsoleOutputCharacterA(hConsoleOutput: CValuesRef<*>?, lpCharacter: CValuesRef<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleOutputCharacterA(hConsoleOutput?.getPointer(this), lpCharacter?.getPointer(this), nLength, dwWriteCoord, lpNumberOfCharsWritten?.getPointer(this)) }

fun WriteConsoleOutputCharacterW(hConsoleOutput: CPointer<*>?, lpCharacter: CPointer<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CPointer<*>?): Int = memScoped { proc(procs, 41, "KERNEL32.dll", "WriteConsoleOutputCharacterW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpCharacter), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsWritten)) }

fun WriteConsoleOutputCharacterW(hConsoleOutput: CValuesRef<*>?, lpCharacter: CValuesRef<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfCharsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleOutputCharacterW(hConsoleOutput?.getPointer(this), lpCharacter?.getPointer(this), nLength, dwWriteCoord, lpNumberOfCharsWritten?.getPointer(this)) }

fun WriteConsoleOutputAttribute(hConsoleOutput: CPointer<*>?, lpAttribute: CPointer<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfAttrsWritten: CPointer<*>?): Int = memScoped { proc(procs, 42, "KERNEL32.dll", "WriteConsoleOutputAttribute").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpAttribute), nLength.toInt(), byValue(dwWriteCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfAttrsWritten)) }

fun WriteConsoleOutputAttribute(hConsoleOutput: CValuesRef<*>?, lpAttribute: CValuesRef<*>?, nLength: UInt, dwWriteCoord: CValue<COORD>, lpNumberOfAttrsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleOutputAttribute(hConsoleOutput?.getPointer(this), lpAttribute?.getPointer(this), nLength, dwWriteCoord, lpNumberOfAttrsWritten?.getPointer(this)) }

fun ReadConsoleOutputCharacterA(hConsoleOutput: CPointer<*>?, lpCharacter: CPointer<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfCharsRead: CPointer<*>?): Int = memScoped { proc(procs, 43, "KERNEL32.dll", "ReadConsoleOutputCharacterA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpCharacter), nLength.toInt(), byValue(dwReadCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsRead)) }

fun ReadConsoleOutputCharacterA(hConsoleOutput: CValuesRef<*>?, lpCharacter: CValuesRef<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfCharsRead: CValuesRef<*>?): Int = memScoped { ReadConsoleOutputCharacterA(hConsoleOutput?.getPointer(this), lpCharacter?.getPointer(this), nLength, dwReadCoord, lpNumberOfCharsRead?.getPointer(this)) }

fun ReadConsoleOutputCharacterW(hConsoleOutput: CPointer<*>?, lpCharacter: CPointer<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfCharsRead: CPointer<*>?): Int = memScoped { proc(procs, 44, "KERNEL32.dll", "ReadConsoleOutputCharacterW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpCharacter), nLength.toInt(), byValue(dwReadCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfCharsRead)) }

fun ReadConsoleOutputCharacterW(hConsoleOutput: CValuesRef<*>?, lpCharacter: CValuesRef<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfCharsRead: CValuesRef<*>?): Int = memScoped { ReadConsoleOutputCharacterW(hConsoleOutput?.getPointer(this), lpCharacter?.getPointer(this), nLength, dwReadCoord, lpNumberOfCharsRead?.getPointer(this)) }

fun ReadConsoleOutputAttribute(hConsoleOutput: CPointer<*>?, lpAttribute: CPointer<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfAttrsRead: CPointer<*>?): Int = memScoped { proc(procs, 45, "KERNEL32.dll", "ReadConsoleOutputAttribute").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpAttribute), nLength.toInt(), byValue(dwReadCoord.getPointer(this), sizeOf<COORD>()), address(lpNumberOfAttrsRead)) }

fun ReadConsoleOutputAttribute(hConsoleOutput: CValuesRef<*>?, lpAttribute: CValuesRef<*>?, nLength: UInt, dwReadCoord: CValue<COORD>, lpNumberOfAttrsRead: CValuesRef<*>?): Int = memScoped { ReadConsoleOutputAttribute(hConsoleOutput?.getPointer(this), lpAttribute?.getPointer(this), nLength, dwReadCoord, lpNumberOfAttrsRead?.getPointer(this)) }

fun WriteConsoleInputA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsWritten: CPointer<*>?): Int = proc(procs, 46, "KERNEL32.dll", "WriteConsoleInputA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsWritten))

fun WriteConsoleInputA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleInputA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsWritten?.getPointer(this)) }

fun WriteConsoleInputW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsWritten: CPointer<*>?): Int = proc(procs, 47, "KERNEL32.dll", "WriteConsoleInputW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsWritten))

fun WriteConsoleInputW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleInputW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsWritten?.getPointer(this)) }

fun ScrollConsoleScreenBufferA(hConsoleOutput: CPointer<*>?, lpScrollRectangle: CPointer<*>?, lpClipRectangle: CPointer<*>?, dwDestinationOrigin: CValue<COORD>, lpFill: CPointer<*>?): Int = memScoped { proc(procs, 48, "KERNEL32.dll", "ScrollConsoleScreenBufferA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpScrollRectangle), address(lpClipRectangle), byValue(dwDestinationOrigin.getPointer(this), sizeOf<COORD>()), address(lpFill)) }

fun ScrollConsoleScreenBufferA(hConsoleOutput: CValuesRef<*>?, lpScrollRectangle: CValuesRef<*>?, lpClipRectangle: CValuesRef<*>?, dwDestinationOrigin: CValue<COORD>, lpFill: CValuesRef<*>?): Int = memScoped { ScrollConsoleScreenBufferA(hConsoleOutput?.getPointer(this), lpScrollRectangle?.getPointer(this), lpClipRectangle?.getPointer(this), dwDestinationOrigin, lpFill?.getPointer(this)) }

fun ScrollConsoleScreenBufferW(hConsoleOutput: CPointer<*>?, lpScrollRectangle: CPointer<*>?, lpClipRectangle: CPointer<*>?, dwDestinationOrigin: CValue<COORD>, lpFill: CPointer<*>?): Int = memScoped { proc(procs, 49, "KERNEL32.dll", "ScrollConsoleScreenBufferW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpScrollRectangle), address(lpClipRectangle), byValue(dwDestinationOrigin.getPointer(this), sizeOf<COORD>()), address(lpFill)) }

fun ScrollConsoleScreenBufferW(hConsoleOutput: CValuesRef<*>?, lpScrollRectangle: CValuesRef<*>?, lpClipRectangle: CValuesRef<*>?, dwDestinationOrigin: CValue<COORD>, lpFill: CValuesRef<*>?): Int = memScoped { ScrollConsoleScreenBufferW(hConsoleOutput?.getPointer(this), lpScrollRectangle?.getPointer(this), lpClipRectangle?.getPointer(this), dwDestinationOrigin, lpFill?.getPointer(this)) }

fun WriteConsoleOutputA(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpWriteRegion: CPointer<*>?): Int = memScoped { proc(procs, 50, "KERNEL32.dll", "WriteConsoleOutputA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), byValue(dwBufferSize.getPointer(this), sizeOf<COORD>()), byValue(dwBufferCoord.getPointer(this), sizeOf<COORD>()), address(lpWriteRegion)) }

fun WriteConsoleOutputA(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpWriteRegion: CValuesRef<*>?): Int = memScoped { WriteConsoleOutputA(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), dwBufferSize, dwBufferCoord, lpWriteRegion?.getPointer(this)) }

fun WriteConsoleOutputW(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpWriteRegion: CPointer<*>?): Int = memScoped { proc(procs, 51, "KERNEL32.dll", "WriteConsoleOutputW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), byValue(dwBufferSize.getPointer(this), sizeOf<COORD>()), byValue(dwBufferCoord.getPointer(this), sizeOf<COORD>()), address(lpWriteRegion)) }

fun WriteConsoleOutputW(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpWriteRegion: CValuesRef<*>?): Int = memScoped { WriteConsoleOutputW(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), dwBufferSize, dwBufferCoord, lpWriteRegion?.getPointer(this)) }

fun ReadConsoleOutputA(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpReadRegion: CPointer<*>?): Int = memScoped { proc(procs, 52, "KERNEL32.dll", "ReadConsoleOutputA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), byValue(dwBufferSize.getPointer(this), sizeOf<COORD>()), byValue(dwBufferCoord.getPointer(this), sizeOf<COORD>()), address(lpReadRegion)) }

fun ReadConsoleOutputA(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpReadRegion: CValuesRef<*>?): Int = memScoped { ReadConsoleOutputA(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), dwBufferSize, dwBufferCoord, lpReadRegion?.getPointer(this)) }

fun ReadConsoleOutputW(hConsoleOutput: CPointer<*>?, lpBuffer: CPointer<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpReadRegion: CPointer<*>?): Int = memScoped { proc(procs, 53, "KERNEL32.dll", "ReadConsoleOutputW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpBuffer), byValue(dwBufferSize.getPointer(this), sizeOf<COORD>()), byValue(dwBufferCoord.getPointer(this), sizeOf<COORD>()), address(lpReadRegion)) }

fun ReadConsoleOutputW(hConsoleOutput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, dwBufferSize: CValue<COORD>, dwBufferCoord: CValue<COORD>, lpReadRegion: CValuesRef<*>?): Int = memScoped { ReadConsoleOutputW(hConsoleOutput?.getPointer(this), lpBuffer?.getPointer(this), dwBufferSize, dwBufferCoord, lpReadRegion?.getPointer(this)) }

fun GetConsoleTitleA(lpConsoleTitle: CPointer<*>?, nSize: UInt): UInt = proc(procs, 54, "KERNEL32.dll", "GetConsoleTitleA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpConsoleTitle), nSize.toInt()).toUInt()

fun GetConsoleTitleA(lpConsoleTitle: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetConsoleTitleA(lpConsoleTitle?.getPointer(this), nSize) }

fun GetConsoleTitleW(lpConsoleTitle: CPointer<*>?, nSize: UInt): UInt = proc(procs, 55, "KERNEL32.dll", "GetConsoleTitleW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpConsoleTitle), nSize.toInt()).toUInt()

fun GetConsoleTitleW(lpConsoleTitle: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetConsoleTitleW(lpConsoleTitle?.getPointer(this), nSize) }

fun GetConsoleOriginalTitleA(lpConsoleTitle: CPointer<*>?, nSize: UInt): UInt = proc(procs, 56, "KERNEL32.dll", "GetConsoleOriginalTitleA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpConsoleTitle), nSize.toInt()).toUInt()

fun GetConsoleOriginalTitleA(lpConsoleTitle: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetConsoleOriginalTitleA(lpConsoleTitle?.getPointer(this), nSize) }

fun GetConsoleOriginalTitleW(lpConsoleTitle: CPointer<*>?, nSize: UInt): UInt = proc(procs, 57, "KERNEL32.dll", "GetConsoleOriginalTitleW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpConsoleTitle), nSize.toInt()).toUInt()

fun GetConsoleOriginalTitleW(lpConsoleTitle: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetConsoleOriginalTitleW(lpConsoleTitle?.getPointer(this), nSize) }

fun SetConsoleTitleA(lpConsoleTitle: CPointer<*>?): Int = proc(procs, 58, "KERNEL32.dll", "SetConsoleTitleA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConsoleTitle))

fun SetConsoleTitleA(lpConsoleTitle: CValuesRef<*>?): Int = memScoped { SetConsoleTitleA(lpConsoleTitle?.getPointer(this)) }

fun SetConsoleTitleW(lpConsoleTitle: CPointer<*>?): Int = proc(procs, 59, "KERNEL32.dll", "SetConsoleTitleW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConsoleTitle))

fun SetConsoleTitleW(lpConsoleTitle: CValuesRef<*>?): Int = memScoped { SetConsoleTitleW(lpConsoleTitle?.getPointer(this)) }

fun GetNumberOfConsoleMouseButtons(lpNumberOfMouseButtons: CPointer<*>?): Int = proc(procs, 60, "KERNEL32.dll", "GetNumberOfConsoleMouseButtons").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpNumberOfMouseButtons))

fun GetNumberOfConsoleMouseButtons(lpNumberOfMouseButtons: CValuesRef<*>?): Int = memScoped { GetNumberOfConsoleMouseButtons(lpNumberOfMouseButtons?.getPointer(this)) }

fun GetCurrentConsoleFont(hConsoleOutput: CPointer<*>?, bMaximumWindow: Int, lpConsoleCurrentFont: CPointer<*>?): Int = proc(procs, 61, "KERNEL32.dll", "GetCurrentConsoleFont").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConsoleOutput), bMaximumWindow, address(lpConsoleCurrentFont))

fun GetCurrentConsoleFont(hConsoleOutput: CValuesRef<*>?, bMaximumWindow: Int, lpConsoleCurrentFont: CValuesRef<*>?): Int = memScoped { GetCurrentConsoleFont(hConsoleOutput?.getPointer(this), bMaximumWindow, lpConsoleCurrentFont?.getPointer(this)) }

fun GetCurrentConsoleFontEx(hConsoleOutput: CPointer<*>?, bMaximumWindow: Int, lpConsoleCurrentFontEx: CPointer<*>?): Int = proc(procs, 62, "KERNEL32.dll", "GetCurrentConsoleFontEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConsoleOutput), bMaximumWindow, address(lpConsoleCurrentFontEx))

fun GetCurrentConsoleFontEx(hConsoleOutput: CValuesRef<*>?, bMaximumWindow: Int, lpConsoleCurrentFontEx: CValuesRef<*>?): Int = memScoped { GetCurrentConsoleFontEx(hConsoleOutput?.getPointer(this), bMaximumWindow, lpConsoleCurrentFontEx?.getPointer(this)) }

fun SetCurrentConsoleFontEx(hConsoleOutput: CPointer<*>?, bMaximumWindow: Int, lpConsoleCurrentFontEx: CPointer<*>?): Int = proc(procs, 63, "KERNEL32.dll", "SetCurrentConsoleFontEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConsoleOutput), bMaximumWindow, address(lpConsoleCurrentFontEx))

fun SetCurrentConsoleFontEx(hConsoleOutput: CValuesRef<*>?, bMaximumWindow: Int, lpConsoleCurrentFontEx: CValuesRef<*>?): Int = memScoped { SetCurrentConsoleFontEx(hConsoleOutput?.getPointer(this), bMaximumWindow, lpConsoleCurrentFontEx?.getPointer(this)) }

fun GetConsoleSelectionInfo(lpConsoleSelectionInfo: CPointer<*>?): Int = proc(procs, 64, "KERNEL32.dll", "GetConsoleSelectionInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConsoleSelectionInfo))

fun GetConsoleSelectionInfo(lpConsoleSelectionInfo: CValuesRef<*>?): Int = memScoped { GetConsoleSelectionInfo(lpConsoleSelectionInfo?.getPointer(this)) }

fun GetConsoleHistoryInfo(lpConsoleHistoryInfo: CPointer<*>?): Int = proc(procs, 65, "KERNEL32.dll", "GetConsoleHistoryInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConsoleHistoryInfo))

fun GetConsoleHistoryInfo(lpConsoleHistoryInfo: CValuesRef<*>?): Int = memScoped { GetConsoleHistoryInfo(lpConsoleHistoryInfo?.getPointer(this)) }

fun SetConsoleHistoryInfo(lpConsoleHistoryInfo: CPointer<*>?): Int = proc(procs, 66, "KERNEL32.dll", "SetConsoleHistoryInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConsoleHistoryInfo))

fun SetConsoleHistoryInfo(lpConsoleHistoryInfo: CValuesRef<*>?): Int = memScoped { SetConsoleHistoryInfo(lpConsoleHistoryInfo?.getPointer(this)) }

fun GetConsoleDisplayMode(lpModeFlags: CPointer<*>?): Int = proc(procs, 67, "KERNEL32.dll", "GetConsoleDisplayMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpModeFlags))

fun GetConsoleDisplayMode(lpModeFlags: CValuesRef<*>?): Int = memScoped { GetConsoleDisplayMode(lpModeFlags?.getPointer(this)) }

fun SetConsoleDisplayMode(hConsoleOutput: CPointer<*>?, dwFlags: UInt, lpNewScreenBufferDimensions: CPointer<*>?): Int = proc(procs, 68, "KERNEL32.dll", "SetConsoleDisplayMode").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hConsoleOutput), dwFlags.toInt(), address(lpNewScreenBufferDimensions))

fun SetConsoleDisplayMode(hConsoleOutput: CValuesRef<*>?, dwFlags: UInt, lpNewScreenBufferDimensions: CValuesRef<*>?): Int = memScoped { SetConsoleDisplayMode(hConsoleOutput?.getPointer(this), dwFlags, lpNewScreenBufferDimensions?.getPointer(this)) }

fun GetConsoleWindow(): COpaquePointer? = proc(procs, 69, "KERNEL32.dll", "GetConsoleWindow").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun AddConsoleAliasA(Source: CPointer<*>?, Target: CPointer<*>?, ExeName: CPointer<*>?): Int = proc(procs, 70, "KERNEL32.dll", "AddConsoleAliasA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Source), address(Target), address(ExeName))

fun AddConsoleAliasA(Source: CValuesRef<*>?, Target: CValuesRef<*>?, ExeName: CValuesRef<*>?): Int = memScoped { AddConsoleAliasA(Source?.getPointer(this), Target?.getPointer(this), ExeName?.getPointer(this)) }

fun AddConsoleAliasW(Source: CPointer<*>?, Target: CPointer<*>?, ExeName: CPointer<*>?): Int = proc(procs, 71, "KERNEL32.dll", "AddConsoleAliasW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Source), address(Target), address(ExeName))

fun AddConsoleAliasW(Source: CValuesRef<*>?, Target: CValuesRef<*>?, ExeName: CValuesRef<*>?): Int = memScoped { AddConsoleAliasW(Source?.getPointer(this), Target?.getPointer(this), ExeName?.getPointer(this)) }

fun GetConsoleAliasA(Source: CPointer<*>?, TargetBuffer: CPointer<*>?, TargetBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 72, "KERNEL32.dll", "GetConsoleAliasA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Source), address(TargetBuffer), TargetBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleAliasA(Source: CValuesRef<*>?, TargetBuffer: CValuesRef<*>?, TargetBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasA(Source?.getPointer(this), TargetBuffer?.getPointer(this), TargetBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleAliasW(Source: CPointer<*>?, TargetBuffer: CPointer<*>?, TargetBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 73, "KERNEL32.dll", "GetConsoleAliasW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Source), address(TargetBuffer), TargetBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleAliasW(Source: CValuesRef<*>?, TargetBuffer: CValuesRef<*>?, TargetBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasW(Source?.getPointer(this), TargetBuffer?.getPointer(this), TargetBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleAliasesLengthA(ExeName: CPointer<*>?): UInt = proc(procs, 74, "KERNEL32.dll", "GetConsoleAliasesLengthA").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName)).toUInt()

fun GetConsoleAliasesLengthA(ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasesLengthA(ExeName?.getPointer(this)) }

fun GetConsoleAliasesLengthW(ExeName: CPointer<*>?): UInt = proc(procs, 75, "KERNEL32.dll", "GetConsoleAliasesLengthW").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName)).toUInt()

fun GetConsoleAliasesLengthW(ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasesLengthW(ExeName?.getPointer(this)) }

fun GetConsoleAliasExesLengthA(): UInt = proc(procs, 76, "KERNEL32.dll", "GetConsoleAliasExesLengthA").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetConsoleAliasExesLengthW(): UInt = proc(procs, 77, "KERNEL32.dll", "GetConsoleAliasExesLengthW").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetConsoleAliasesA(AliasBuffer: CPointer<*>?, AliasBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 78, "KERNEL32.dll", "GetConsoleAliasesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(AliasBuffer), AliasBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleAliasesA(AliasBuffer: CValuesRef<*>?, AliasBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasesA(AliasBuffer?.getPointer(this), AliasBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleAliasesW(AliasBuffer: CPointer<*>?, AliasBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 79, "KERNEL32.dll", "GetConsoleAliasesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(AliasBuffer), AliasBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleAliasesW(AliasBuffer: CValuesRef<*>?, AliasBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleAliasesW(AliasBuffer?.getPointer(this), AliasBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleAliasExesA(ExeNameBuffer: CPointer<*>?, ExeNameBufferLength: UInt): UInt = proc(procs, 80, "KERNEL32.dll", "GetConsoleAliasExesA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ExeNameBuffer), ExeNameBufferLength.toInt()).toUInt()

fun GetConsoleAliasExesA(ExeNameBuffer: CValuesRef<*>?, ExeNameBufferLength: UInt): UInt = memScoped { GetConsoleAliasExesA(ExeNameBuffer?.getPointer(this), ExeNameBufferLength) }

fun GetConsoleAliasExesW(ExeNameBuffer: CPointer<*>?, ExeNameBufferLength: UInt): UInt = proc(procs, 81, "KERNEL32.dll", "GetConsoleAliasExesW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ExeNameBuffer), ExeNameBufferLength.toInt()).toUInt()

fun GetConsoleAliasExesW(ExeNameBuffer: CValuesRef<*>?, ExeNameBufferLength: UInt): UInt = memScoped { GetConsoleAliasExesW(ExeNameBuffer?.getPointer(this), ExeNameBufferLength) }

fun ExpungeConsoleCommandHistoryA(ExeName: CPointer<*>?): Unit = proc(procs, 82, "KERNEL32.dll", "ExpungeConsoleCommandHistoryA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ExeName))

fun ExpungeConsoleCommandHistoryA(ExeName: CValuesRef<*>?): Unit = memScoped { ExpungeConsoleCommandHistoryA(ExeName?.getPointer(this)) }

fun ExpungeConsoleCommandHistoryW(ExeName: CPointer<*>?): Unit = proc(procs, 83, "KERNEL32.dll", "ExpungeConsoleCommandHistoryW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ExeName))

fun ExpungeConsoleCommandHistoryW(ExeName: CValuesRef<*>?): Unit = memScoped { ExpungeConsoleCommandHistoryW(ExeName?.getPointer(this)) }

fun SetConsoleNumberOfCommandsA(Number: UInt, ExeName: CPointer<*>?): Int = proc(procs, 84, "KERNEL32.dll", "SetConsoleNumberOfCommandsA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Number.toInt(), address(ExeName))

fun SetConsoleNumberOfCommandsA(Number: UInt, ExeName: CValuesRef<*>?): Int = memScoped { SetConsoleNumberOfCommandsA(Number, ExeName?.getPointer(this)) }

fun SetConsoleNumberOfCommandsW(Number: UInt, ExeName: CPointer<*>?): Int = proc(procs, 85, "KERNEL32.dll", "SetConsoleNumberOfCommandsW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Number.toInt(), address(ExeName))

fun SetConsoleNumberOfCommandsW(Number: UInt, ExeName: CValuesRef<*>?): Int = memScoped { SetConsoleNumberOfCommandsW(Number, ExeName?.getPointer(this)) }

fun GetConsoleCommandHistoryLengthA(ExeName: CPointer<*>?): UInt = proc(procs, 86, "KERNEL32.dll", "GetConsoleCommandHistoryLengthA").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName)).toUInt()

fun GetConsoleCommandHistoryLengthA(ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleCommandHistoryLengthA(ExeName?.getPointer(this)) }

fun GetConsoleCommandHistoryLengthW(ExeName: CPointer<*>?): UInt = proc(procs, 87, "KERNEL32.dll", "GetConsoleCommandHistoryLengthW").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExeName)).toUInt()

fun GetConsoleCommandHistoryLengthW(ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleCommandHistoryLengthW(ExeName?.getPointer(this)) }

fun GetConsoleCommandHistoryA(Commands: CPointer<*>?, CommandBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 88, "KERNEL32.dll", "GetConsoleCommandHistoryA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Commands), CommandBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleCommandHistoryA(Commands: CValuesRef<*>?, CommandBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleCommandHistoryA(Commands?.getPointer(this), CommandBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleCommandHistoryW(Commands: CPointer<*>?, CommandBufferLength: UInt, ExeName: CPointer<*>?): UInt = proc(procs, 89, "KERNEL32.dll", "GetConsoleCommandHistoryW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Commands), CommandBufferLength.toInt(), address(ExeName)).toUInt()

fun GetConsoleCommandHistoryW(Commands: CValuesRef<*>?, CommandBufferLength: UInt, ExeName: CValuesRef<*>?): UInt = memScoped { GetConsoleCommandHistoryW(Commands?.getPointer(this), CommandBufferLength, ExeName?.getPointer(this)) }

fun GetConsoleProcessList(lpdwProcessList: CPointer<*>?, dwProcessCount: UInt): UInt = proc(procs, 90, "KERNEL32.dll", "GetConsoleProcessList").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpdwProcessList), dwProcessCount.toInt()).toUInt()

fun GetConsoleProcessList(lpdwProcessList: CValuesRef<*>?, dwProcessCount: UInt): UInt = memScoped { GetConsoleProcessList(lpdwProcessList?.getPointer(this), dwProcessCount) }

fun GetConsoleKeyboardLayoutNameA(pszLayout: CPointer<*>?): Int = proc(procs, 91, "user32.dll", "GetConsoleKeyboardLayoutNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszLayout))

fun GetConsoleKeyboardLayoutNameA(pszLayout: CValuesRef<*>?): Int = memScoped { GetConsoleKeyboardLayoutNameA(pszLayout?.getPointer(this)) }

fun GetConsoleKeyboardLayoutNameW(pszLayout: CPointer<*>?): Int = proc(procs, 92, "user32.dll", "GetConsoleKeyboardLayoutNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszLayout))

fun GetConsoleKeyboardLayoutNameW(pszLayout: CValuesRef<*>?): Int = memScoped { GetConsoleKeyboardLayoutNameW(pszLayout?.getPointer(this)) }

fun InvalidateConsoleDIBits(hConsoleOutput: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 93, "KERNEL32.dll", "InvalidateConsoleDIBits").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpRect))

fun InvalidateConsoleDIBits(hConsoleOutput: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { InvalidateConsoleDIBits(hConsoleOutput?.getPointer(this), lpRect?.getPointer(this)) }

fun SetLastConsoleEventActive(): Unit = proc(procs, 94, "KERNEL32.dll", "SetLastConsoleEventActive").toCPointer<CFunction<() -> Unit>>()!!()

fun VDMConsoleOperation(iFunction: UInt, lpData: CPointer<*>?): Int = proc(procs, 95, "KERNEL32.dll", "VDMConsoleOperation").toCPointer<CFunction<(Int, Long) -> Int>>()!!(iFunction.toInt(), address(lpData))

fun VDMConsoleOperation(iFunction: UInt, lpData: CValuesRef<*>?): Int = memScoped { VDMConsoleOperation(iFunction, lpData?.getPointer(this)) }

fun SetConsoleIcon(hIcon: CPointer<*>?): Int = proc(procs, 96, "KERNEL32.dll", "SetConsoleIcon").toCPointer<CFunction<(Long) -> Int>>()!!(address(hIcon))

fun SetConsoleIcon(hIcon: CValuesRef<*>?): Int = memScoped { SetConsoleIcon(hIcon?.getPointer(this)) }

fun SetConsoleFont(hConsoleOutput: CPointer<*>?, nFont: UInt): Int = proc(procs, 97, "KERNEL32.dll", "SetConsoleFont").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hConsoleOutput), nFont.toInt())

fun SetConsoleFont(hConsoleOutput: CValuesRef<*>?, nFont: UInt): Int = memScoped { SetConsoleFont(hConsoleOutput?.getPointer(this), nFont) }

fun GetConsoleFontInfo(hConsoleOutput: CPointer<*>?, bMaximumWindow: Int, nLength: UInt, lpConsoleFontInfo: CPointer<*>?): UInt = proc(procs, 98, "KERNEL32.dll", "GetConsoleFontInfo").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hConsoleOutput), bMaximumWindow, nLength.toInt(), address(lpConsoleFontInfo)).toUInt()

fun GetConsoleFontInfo(hConsoleOutput: CValuesRef<*>?, bMaximumWindow: Int, nLength: UInt, lpConsoleFontInfo: CValuesRef<*>?): UInt = memScoped { GetConsoleFontInfo(hConsoleOutput?.getPointer(this), bMaximumWindow, nLength, lpConsoleFontInfo?.getPointer(this)) }

fun GetNumberOfConsoleFonts(): UInt = proc(procs, 99, "KERNEL32.dll", "GetNumberOfConsoleFonts").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetConsoleCursor(hConsoleOutput: CPointer<*>?, hCursor: CPointer<*>?): Int = proc(procs, 100, "KERNEL32.dll", "SetConsoleCursor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsoleOutput), address(hCursor))

fun SetConsoleCursor(hConsoleOutput: CValuesRef<*>?, hCursor: CValuesRef<*>?): Int = memScoped { SetConsoleCursor(hConsoleOutput?.getPointer(this), hCursor?.getPointer(this)) }

fun ShowConsoleCursor(hConsoleOutput: CPointer<*>?, bShow: Int): Int = proc(procs, 101, "KERNEL32.dll", "ShowConsoleCursor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hConsoleOutput), bShow)

fun ShowConsoleCursor(hConsoleOutput: CValuesRef<*>?, bShow: Int): Int = memScoped { ShowConsoleCursor(hConsoleOutput?.getPointer(this), bShow) }

fun ConsoleMenuControl(hConsoleOutput: CPointer<*>?, dwCommandIdLow: UInt, dwCommandIdHigh: UInt): COpaquePointer? = proc(procs, 102, "KERNEL32.dll", "ConsoleMenuControl").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(hConsoleOutput), dwCommandIdLow.toInt(), dwCommandIdHigh.toInt()).toCPointer<COpaque>()

fun ConsoleMenuControl(hConsoleOutput: CValuesRef<*>?, dwCommandIdLow: UInt, dwCommandIdHigh: UInt): COpaquePointer? = memScoped { ConsoleMenuControl(hConsoleOutput?.getPointer(this), dwCommandIdLow, dwCommandIdHigh) }

fun SetConsolePalette(hConsoleOutput: CPointer<*>?, hPalette: CPointer<*>?, dwUsage: UInt): Int = proc(procs, 103, "KERNEL32.dll", "SetConsolePalette").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hConsoleOutput), address(hPalette), dwUsage.toInt())

fun SetConsolePalette(hConsoleOutput: CValuesRef<*>?, hPalette: CValuesRef<*>?, dwUsage: UInt): Int = memScoped { SetConsolePalette(hConsoleOutput?.getPointer(this), hPalette?.getPointer(this), dwUsage) }

fun RegisterConsoleVDM(dwRegisterFlags: UInt, hStartHardwareEvent: CPointer<*>?, hEndHardwareEvent: CPointer<*>?, hErrorhardwareEvent: CPointer<*>?, Reserved: UInt, lpStateLength: CPointer<*>?, lpState: CPointer<*>?, VDMBufferSize: CValue<COORD>, lpVDMBuffer: CPointer<*>?): Int = memScoped { proc(procs, 104, "KERNEL32.dll", "RegisterConsoleVDM").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(dwRegisterFlags.toInt(), address(hStartHardwareEvent), address(hEndHardwareEvent), address(hErrorhardwareEvent), Reserved.toInt(), address(lpStateLength), address(lpState), byValue(VDMBufferSize.getPointer(this), sizeOf<COORD>()), address(lpVDMBuffer)) }

fun RegisterConsoleVDM(dwRegisterFlags: UInt, hStartHardwareEvent: CValuesRef<*>?, hEndHardwareEvent: CValuesRef<*>?, hErrorhardwareEvent: CValuesRef<*>?, Reserved: UInt, lpStateLength: CValuesRef<*>?, lpState: CValuesRef<*>?, VDMBufferSize: CValue<COORD>, lpVDMBuffer: CValuesRef<*>?): Int = memScoped { RegisterConsoleVDM(dwRegisterFlags, hStartHardwareEvent?.getPointer(this), hEndHardwareEvent?.getPointer(this), hErrorhardwareEvent?.getPointer(this), Reserved, lpStateLength?.getPointer(this), lpState?.getPointer(this), VDMBufferSize, lpVDMBuffer?.getPointer(this)) }

fun GetConsoleHardwareState(hConsoleOutput: CPointer<*>?, lpResolution: CPointer<*>?, lpFontSize: CPointer<*>?): Int = proc(procs, 105, "KERNEL32.dll", "GetConsoleHardwareState").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), address(lpResolution), address(lpFontSize))

fun GetConsoleHardwareState(hConsoleOutput: CValuesRef<*>?, lpResolution: CValuesRef<*>?, lpFontSize: CValuesRef<*>?): Int = memScoped { GetConsoleHardwareState(hConsoleOutput?.getPointer(this), lpResolution?.getPointer(this), lpFontSize?.getPointer(this)) }

fun SetConsoleHardwareState(hConsoleOutput: CPointer<*>?, dwResolution: CValue<COORD>, dwFontSize: CValue<COORD>): Int = memScoped { proc(procs, 106, "KERNEL32.dll", "SetConsoleHardwareState").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hConsoleOutput), byValue(dwResolution.getPointer(this), sizeOf<COORD>()), byValue(dwFontSize.getPointer(this), sizeOf<COORD>())) }

fun SetConsoleHardwareState(hConsoleOutput: CValuesRef<*>?, dwResolution: CValue<COORD>, dwFontSize: CValue<COORD>): Int = memScoped { SetConsoleHardwareState(hConsoleOutput?.getPointer(this), dwResolution, dwFontSize) }

fun SetConsoleKeyShortcuts(bSet: Int, bReserveKeys: UByte, lpAppKeys: CPointer<*>?, dwNumAppKeys: UInt): Int = proc(procs, 107, "KERNEL32.dll", "SetConsoleKeyShortcuts").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(bSet, bReserveKeys.toInt(), address(lpAppKeys), dwNumAppKeys.toInt())

fun SetConsoleKeyShortcuts(bSet: Int, bReserveKeys: UByte, lpAppKeys: CValuesRef<*>?, dwNumAppKeys: UInt): Int = memScoped { SetConsoleKeyShortcuts(bSet, bReserveKeys, lpAppKeys?.getPointer(this), dwNumAppKeys) }

fun SetConsoleMenuClose(bEnable: Int): Int = proc(procs, 108, "KERNEL32.dll", "SetConsoleMenuClose").toCPointer<CFunction<(Int) -> Int>>()!!(bEnable)

fun GetConsoleInputExeNameA(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 109, "KERNEL32.dll", "GetConsoleInputExeNameA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetConsoleInputExeNameA(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetConsoleInputExeNameA(nBufferLength, lpBuffer?.getPointer(this)) }

fun GetConsoleInputExeNameW(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 110, "KERNEL32.dll", "GetConsoleInputExeNameW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetConsoleInputExeNameW(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetConsoleInputExeNameW(nBufferLength, lpBuffer?.getPointer(this)) }

fun SetConsoleInputExeNameA(lpExeName: CPointer<*>?): Int = proc(procs, 111, "KERNEL32.dll", "SetConsoleInputExeNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpExeName))

fun SetConsoleInputExeNameA(lpExeName: CValuesRef<*>?): Int = memScoped { SetConsoleInputExeNameA(lpExeName?.getPointer(this)) }

fun SetConsoleInputExeNameW(lpExeName: CPointer<*>?): Int = proc(procs, 112, "KERNEL32.dll", "SetConsoleInputExeNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpExeName))

fun SetConsoleInputExeNameW(lpExeName: CValuesRef<*>?): Int = memScoped { SetConsoleInputExeNameW(lpExeName?.getPointer(this)) }

fun ReadConsoleInputExA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?, wFlags: UShort): Int = proc(procs, 113, "KERNEL32.dll", "ReadConsoleInputExA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead), wFlags.toInt())

fun ReadConsoleInputExA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?, wFlags: UShort): Int = memScoped { ReadConsoleInputExA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this), wFlags) }

fun ReadConsoleInputExW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsRead: CPointer<*>?, wFlags: UShort): Int = proc(procs, 114, "KERNEL32.dll", "ReadConsoleInputExW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsRead), wFlags.toInt())

fun ReadConsoleInputExW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsRead: CValuesRef<*>?, wFlags: UShort): Int = memScoped { ReadConsoleInputExW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsRead?.getPointer(this), wFlags) }

fun WriteConsoleInputVDMA(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsWritten: CPointer<*>?): Int = proc(procs, 115, "KERNEL32.dll", "WriteConsoleInputVDMA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsWritten))

fun WriteConsoleInputVDMA(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleInputVDMA(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsWritten?.getPointer(this)) }

fun WriteConsoleInputVDMW(hConsoleInput: CPointer<*>?, lpBuffer: CPointer<*>?, nLength: UInt, lpNumberOfEventsWritten: CPointer<*>?): Int = proc(procs, 116, "KERNEL32.dll", "WriteConsoleInputVDMW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hConsoleInput), address(lpBuffer), nLength.toInt(), address(lpNumberOfEventsWritten))

fun WriteConsoleInputVDMW(hConsoleInput: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nLength: UInt, lpNumberOfEventsWritten: CValuesRef<*>?): Int = memScoped { WriteConsoleInputVDMW(hConsoleInput?.getPointer(this), lpBuffer?.getPointer(this), nLength, lpNumberOfEventsWritten?.getPointer(this)) }

fun GetConsoleNlsMode(hConsole: CPointer<*>?, lpdwNlsMode: CPointer<*>?): Int = proc(procs, 117, "KERNEL32.dll", "GetConsoleNlsMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hConsole), address(lpdwNlsMode))

fun GetConsoleNlsMode(hConsole: CValuesRef<*>?, lpdwNlsMode: CValuesRef<*>?): Int = memScoped { GetConsoleNlsMode(hConsole?.getPointer(this), lpdwNlsMode?.getPointer(this)) }

fun SetConsoleNlsMode(hConsole: CPointer<*>?, fdwNlsMode: UInt): Int = proc(procs, 118, "KERNEL32.dll", "SetConsoleNlsMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hConsole), fdwNlsMode.toInt())

fun SetConsoleNlsMode(hConsole: CValuesRef<*>?, fdwNlsMode: UInt): Int = memScoped { SetConsoleNlsMode(hConsole?.getPointer(this), fdwNlsMode) }

fun GetConsoleCharType(hConsole: CPointer<*>?, coordCheck: CValue<COORD>, pdwType: CPointer<*>?): Int = memScoped { proc(procs, 119, "KERNEL32.dll", "GetConsoleCharType").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hConsole), byValue(coordCheck.getPointer(this), sizeOf<COORD>()), address(pdwType)) }

fun GetConsoleCharType(hConsole: CValuesRef<*>?, coordCheck: CValue<COORD>, pdwType: CValuesRef<*>?): Int = memScoped { GetConsoleCharType(hConsole?.getPointer(this), coordCheck, pdwType?.getPointer(this)) }

fun SetConsoleLocalEUDC(hConsoleHandle: CPointer<*>?, wCodePoint: UShort, cFontSize: CValue<COORD>, lpSB: CPointer<*>?): Int = memScoped { proc(procs, 120, "KERNEL32.dll", "SetConsoleLocalEUDC").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hConsoleHandle), wCodePoint.toInt(), byValue(cFontSize.getPointer(this), sizeOf<COORD>()), address(lpSB)) }

fun SetConsoleLocalEUDC(hConsoleHandle: CValuesRef<*>?, wCodePoint: UShort, cFontSize: CValue<COORD>, lpSB: CValuesRef<*>?): Int = memScoped { SetConsoleLocalEUDC(hConsoleHandle?.getPointer(this), wCodePoint, cFontSize, lpSB?.getPointer(this)) }

fun SetConsoleCursorMode(hConsoleHandle: CPointer<*>?, Blink: Int, DBEnable: Int): Int = proc(procs, 121, "KERNEL32.dll", "SetConsoleCursorMode").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hConsoleHandle), Blink, DBEnable)

fun SetConsoleCursorMode(hConsoleHandle: CValuesRef<*>?, Blink: Int, DBEnable: Int): Int = memScoped { SetConsoleCursorMode(hConsoleHandle?.getPointer(this), Blink, DBEnable) }

fun GetConsoleCursorMode(hConsoleHandle: CPointer<*>?, pbBlink: CPointer<*>?, pbDBEnable: CPointer<*>?): Int = proc(procs, 122, "KERNEL32.dll", "GetConsoleCursorMode").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hConsoleHandle), address(pbBlink), address(pbDBEnable))

fun GetConsoleCursorMode(hConsoleHandle: CValuesRef<*>?, pbBlink: CValuesRef<*>?, pbDBEnable: CValuesRef<*>?): Int = memScoped { GetConsoleCursorMode(hConsoleHandle?.getPointer(this), pbBlink?.getPointer(this), pbDBEnable?.getPointer(this)) }

fun RegisterConsoleOS2(fOs2Register: Int): Int = proc(procs, 123, "KERNEL32.dll", "RegisterConsoleOS2").toCPointer<CFunction<(Int) -> Int>>()!!(fOs2Register)

fun SetConsoleOS2OemFormat(fOs2OemFormat: Int): Int = proc(procs, 124, "KERNEL32.dll", "SetConsoleOS2OemFormat").toCPointer<CFunction<(Int) -> Int>>()!!(fOs2OemFormat)

fun RegisterConsoleIME(hWndConsoleIME: CPointer<*>?, lpdwConsoleThreadId: CPointer<*>?): Int = proc(procs, 125, "KERNEL32.dll", "RegisterConsoleIME").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWndConsoleIME), address(lpdwConsoleThreadId))

fun RegisterConsoleIME(hWndConsoleIME: CValuesRef<*>?, lpdwConsoleThreadId: CValuesRef<*>?): Int = memScoped { RegisterConsoleIME(hWndConsoleIME?.getPointer(this), lpdwConsoleThreadId?.getPointer(this)) }

fun UnregisterConsoleIME(): Int = proc(procs, 126, "KERNEL32.dll", "UnregisterConsoleIME").toCPointer<CFunction<() -> Int>>()!!()

fun OpenConsoleW(lpConsoleDevice: CPointer<*>?, dwDesiredAccess: UInt, bInheritHandle: Int, dwShareMode: UInt): COpaquePointer? = proc(procs, 127, "KERNEL32.dll", "OpenConsoleW").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(lpConsoleDevice), dwDesiredAccess.toInt(), bInheritHandle, dwShareMode.toInt()).toCPointer<COpaque>()

fun OpenConsoleW(lpConsoleDevice: CValuesRef<*>?, dwDesiredAccess: UInt, bInheritHandle: Int, dwShareMode: UInt): COpaquePointer? = memScoped { OpenConsoleW(lpConsoleDevice?.getPointer(this), dwDesiredAccess, bInheritHandle, dwShareMode) }

fun DuplicateConsoleHandle(hSourceHandle: CPointer<*>?, dwDesiredAccess: UInt, bInheritHandle: Int, dwOptions: UInt): COpaquePointer? = proc(procs, 128, "KERNEL32.dll", "DuplicateConsoleHandle").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(hSourceHandle), dwDesiredAccess.toInt(), bInheritHandle, dwOptions.toInt()).toCPointer<COpaque>()

fun DuplicateConsoleHandle(hSourceHandle: CValuesRef<*>?, dwDesiredAccess: UInt, bInheritHandle: Int, dwOptions: UInt): COpaquePointer? = memScoped { DuplicateConsoleHandle(hSourceHandle?.getPointer(this), dwDesiredAccess, bInheritHandle, dwOptions) }

fun CloseConsoleHandle(hConsole: CPointer<*>?): Int = proc(procs, 129, "KERNEL32.dll", "CloseConsoleHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hConsole))

fun CloseConsoleHandle(hConsole: CValuesRef<*>?): Int = memScoped { CloseConsoleHandle(hConsole?.getPointer(this)) }

fun VerifyConsoleIoHandle(hIoHandle: CPointer<*>?): Int = proc(procs, 130, "KERNEL32.dll", "VerifyConsoleIoHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hIoHandle))

fun VerifyConsoleIoHandle(hIoHandle: CValuesRef<*>?): Int = memScoped { VerifyConsoleIoHandle(hIoHandle?.getPointer(this)) }

fun GetConsoleInputWaitHandle(): COpaquePointer? = proc(procs, 131, "KERNEL32.dll", "GetConsoleInputWaitHandle").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ConsoleControl(Command: Int, ConsoleInformation: CPointer<*>?, ConsoleInformationLength: UInt): Int = proc(procs, 132, "USER32.dll", "ConsoleControl").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(Command, address(ConsoleInformation), ConsoleInformationLength.toInt())

fun ConsoleControl(Command: Int, ConsoleInformation: CValuesRef<*>?, ConsoleInformationLength: UInt): Int = memScoped { ConsoleControl(Command, ConsoleInformation?.getPointer(this), ConsoleInformationLength) }

fun GetStdHandle(nStdHandle: UInt): COpaquePointer? = proc(procs, 133, "KERNEL32.dll", "GetStdHandle").toCPointer<CFunction<(Int) -> Long>>()!!(nStdHandle.toInt()).toCPointer<COpaque>()

fun SetStdHandle(nStdHandle: UInt, hHandle: CPointer<*>?): Int = proc(procs, 134, "KERNEL32.dll", "SetStdHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nStdHandle.toInt(), address(hHandle))

fun SetStdHandle(nStdHandle: UInt, hHandle: CValuesRef<*>?): Int = memScoped { SetStdHandle(nStdHandle, hHandle?.getPointer(this)) }

fun SetStdHandleEx(nStdHandle: UInt, hHandle: CPointer<*>?, phPrevValue: CPointer<*>?): Int = proc(procs, 135, "KERNEL32.dll", "SetStdHandleEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(nStdHandle.toInt(), address(hHandle), address(phPrevValue))

fun SetStdHandleEx(nStdHandle: UInt, hHandle: CValuesRef<*>?, phPrevValue: CValuesRef<*>?): Int = memScoped { SetStdHandleEx(nStdHandle, hHandle?.getPointer(this), phPrevValue?.getPointer(this)) }

class CHAR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    class _Char_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var UnicodeChar: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var AsciiChar: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
    }

    val Char: _Char_e__Union get() = memberAt(0L)
    var Attributes: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias CONSOLECONTROL = Int

const val Reserved1: Int = 0

const val ConsoleNotifyConsoleApplication: Int = 1

const val Reserved2: Int = 2

const val ConsoleSetCaretInfo: Int = 3

const val Reserved3: Int = 4

const val ConsoleSetForeground: Int = 5

const val ConsoleSetWindowOwner: Int = 6

const val ConsoleEndTask: Int = 7

class CONSOLEENDTASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ProcessId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ConsoleEventCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ConsoleFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class CONSOLESETFOREGROUND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bForeground: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CONSOLEWINDOWOWNER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ThreadId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CONSOLE_CARET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(8L)
}

typealias CONSOLE_CHARACTER_ATTRIBUTES = UShort

const val FOREGROUND_BLUE: UShort = 1u

const val FOREGROUND_GREEN: UShort = 2u

const val FOREGROUND_RED: UShort = 4u

const val FOREGROUND_INTENSITY: UShort = 8u

const val BACKGROUND_BLUE: UShort = 16u

const val BACKGROUND_GREEN: UShort = 32u

const val BACKGROUND_RED: UShort = 64u

const val BACKGROUND_INTENSITY: UShort = 128u

const val COMMON_LVB_LEADING_BYTE: UShort = 256u

const val COMMON_LVB_TRAILING_BYTE: UShort = 512u

const val COMMON_LVB_GRID_HORIZONTAL: UShort = 1024u

const val COMMON_LVB_GRID_LVERTICAL: UShort = 2048u

const val COMMON_LVB_GRID_RVERTICAL: UShort = 4096u

const val COMMON_LVB_REVERSE_VIDEO: UShort = 16384u

const val COMMON_LVB_UNDERSCORE: UShort = 32768u

const val COMMON_LVB_SBCSDBCS: UShort = 768u

class CONSOLE_CURSOR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bVisible: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class CONSOLE_FONT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nFont: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dwFontSize: COORD get() = memberAt(4L)
}

class CONSOLE_FONT_INFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nFont: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwFontSize: COORD get() = memberAt(8L)
    var FontFamily: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FontWeight: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val FaceName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class CONSOLE_GRAPHICS_BUFFER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwBitMapInfoLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpBitMapInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwUsage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hMutex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpBitMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CONSOLE_HISTORY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HistoryBufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfHistoryBuffers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias CONSOLE_MODE = UInt

const val ENABLE_PROCESSED_INPUT: UInt = 0x1u

const val ENABLE_LINE_INPUT: UInt = 0x2u

const val ENABLE_ECHO_INPUT: UInt = 0x4u

const val ENABLE_WINDOW_INPUT: UInt = 0x8u

const val ENABLE_MOUSE_INPUT: UInt = 0x10u

const val ENABLE_INSERT_MODE: UInt = 0x20u

const val ENABLE_QUICK_EDIT_MODE: UInt = 0x40u

const val ENABLE_EXTENDED_FLAGS: UInt = 0x80u

const val ENABLE_AUTO_POSITION: UInt = 0x100u

const val ENABLE_VIRTUAL_TERMINAL_INPUT: UInt = 0x200u

const val ENABLE_PROCESSED_OUTPUT: UInt = 0x1u

const val ENABLE_WRAP_AT_EOL_OUTPUT: UInt = 0x2u

const val ENABLE_VIRTUAL_TERMINAL_PROCESSING: UInt = 0x4u

const val DISABLE_NEWLINE_AUTO_RETURN: UInt = 0x8u

const val ENABLE_LVB_GRID_WORLDWIDE: UInt = 0x10u

class CONSOLE_PROCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwProcessID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CONSOLE_READCONSOLE_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var nLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nInitialChars: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCtrlWakeupMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwControlKeyState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CONSOLE_SCREEN_BUFFER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 2)

    val dwSize: COORD get() = memberAt(0L)
    val dwCursorPosition: COORD get() = memberAt(4L)
    var wAttributes: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val srWindow: SMALL_RECT get() = memberAt(10L)
    val dwMaximumWindowSize: COORD get() = memberAt(18L)
}

class CONSOLE_SCREEN_BUFFER_INFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dwSize: COORD get() = memberAt(4L)
    val dwCursorPosition: COORD get() = memberAt(8L)
    var wAttributes: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val srWindow: SMALL_RECT get() = memberAt(14L)
    val dwMaximumWindowSize: COORD get() = memberAt(22L)
    var wPopupAttributes: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var bFullscreenSupported: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val ColorTable: CPointer<UIntVar> get() = arrayMemberAt(32L)
}

class CONSOLE_SELECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dwSelectionAnchor: COORD get() = memberAt(4L)
    val srSelection: SMALL_RECT get() = memberAt(8L)
}

class COORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var X: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Y: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class ExtKeyDef(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    val keys: CPointer<ExtKeySubst> get() = arrayMemberAt(0L)
}

class ExtKeyDefBuf(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(476, 2)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCheckSum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val table: CPointer<ExtKeyDef> get() = arrayMemberAt(8L)
}

class ExtKeySubst(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var wMod: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wVirKey: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wUnicodeChar: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class FOCUS_EVENT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var bSetFocus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias HPCON = Long

class INPUT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Event_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val KeyEvent: KEY_EVENT_RECORD get() = memberAt(0L)
        val MouseEvent: MOUSE_EVENT_RECORD get() = memberAt(0L)
        val WindowBufferSizeEvent: WINDOW_BUFFER_SIZE_RECORD get() = memberAt(0L)
        val MenuEvent: MENU_EVENT_RECORD get() = memberAt(0L)
        val FocusEvent: FOCUS_EVENT_RECORD get() = memberAt(0L)
    }

    var EventType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Event: _Event_e__Union get() = memberAt(4L)
}

class KEY_EVENT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _uChar_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var UnicodeChar: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var AsciiChar: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
    }

    var bKeyDown: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var wRepeatCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wVirtualKeyCode: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wVirtualScanCode: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val uChar: _uChar_e__Union get() = memberAt(10L)
    var dwControlKeyState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MENU_EVENT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwCommandId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MOUSE_EVENT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val dwMousePosition: COORD get() = memberAt(0L)
    var dwButtonState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlKeyState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwEventFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SMALL_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Left: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Top: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var Right: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var Bottom: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
}

typealias STD_HANDLE = UInt

const val STD_INPUT_HANDLE: UInt = 0xfffffff6u

const val STD_OUTPUT_HANDLE: UInt = 0xfffffff5u

const val STD_ERROR_HANDLE: UInt = 0xfffffff4u

class WINDOW_BUFFER_SIZE_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    val dwSize: COORD get() = memberAt(0L)
}

