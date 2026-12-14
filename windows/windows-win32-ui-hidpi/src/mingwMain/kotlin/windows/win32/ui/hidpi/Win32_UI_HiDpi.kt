@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.hidpi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(29)

val DPI_AWARENESS_CONTEXT_UNAWARE: COpaquePointer? get() = (-1L).toCPointer()

val DPI_AWARENESS_CONTEXT_SYSTEM_AWARE: COpaquePointer? get() = (-2L).toCPointer()

val DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE: COpaquePointer? get() = (-3L).toCPointer()

val DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2: COpaquePointer? get() = (-4L).toCPointer()

val DPI_AWARENESS_CONTEXT_UNAWARE_GDISCALED: COpaquePointer? get() = (-5L).toCPointer()

fun OpenThemeDataForDpi(hwnd: CPointer<*>?, pszClassList: CPointer<*>?, dpi: UInt): Long = proc(procs, 0, "UxTheme.dll", "OpenThemeDataForDpi").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hwnd), address(pszClassList), dpi.toInt())

fun OpenThemeDataForDpi(hwnd: CValuesRef<*>?, pszClassList: CValuesRef<*>?, dpi: UInt): Long = memScoped { OpenThemeDataForDpi(hwnd?.getPointer(this), pszClassList?.getPointer(this), dpi) }

fun SetDialogControlDpiChangeBehavior(hWnd: CPointer<*>?, mask: Int, values: Int): Int = proc(procs, 1, "USER32.dll", "SetDialogControlDpiChangeBehavior").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), mask, values)

fun SetDialogControlDpiChangeBehavior(hWnd: CValuesRef<*>?, mask: Int, values: Int): Int = memScoped { SetDialogControlDpiChangeBehavior(hWnd?.getPointer(this), mask, values) }

fun GetDialogControlDpiChangeBehavior(hWnd: CPointer<*>?): Int = proc(procs, 2, "USER32.dll", "GetDialogControlDpiChangeBehavior").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun GetDialogControlDpiChangeBehavior(hWnd: CValuesRef<*>?): Int = memScoped { GetDialogControlDpiChangeBehavior(hWnd?.getPointer(this)) }

fun SetDialogDpiChangeBehavior(hDlg: CPointer<*>?, mask: Int, values: Int): Int = proc(procs, 3, "USER32.dll", "SetDialogDpiChangeBehavior").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hDlg), mask, values)

fun SetDialogDpiChangeBehavior(hDlg: CValuesRef<*>?, mask: Int, values: Int): Int = memScoped { SetDialogDpiChangeBehavior(hDlg?.getPointer(this), mask, values) }

fun GetDialogDpiChangeBehavior(hDlg: CPointer<*>?): Int = proc(procs, 4, "USER32.dll", "GetDialogDpiChangeBehavior").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDlg))

fun GetDialogDpiChangeBehavior(hDlg: CValuesRef<*>?): Int = memScoped { GetDialogDpiChangeBehavior(hDlg?.getPointer(this)) }

fun GetSystemMetricsForDpi(nIndex: Int, dpi: UInt): Int = proc(procs, 5, "USER32.dll", "GetSystemMetricsForDpi").toCPointer<CFunction<(Int, Int) -> Int>>()!!(nIndex, dpi.toInt())

fun AdjustWindowRectExForDpi(lpRect: CPointer<*>?, dwStyle: UInt, bMenu: Int, dwExStyle: UInt, dpi: UInt): Int = proc(procs, 6, "USER32.dll", "AdjustWindowRectExForDpi").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(lpRect), dwStyle.toInt(), bMenu, dwExStyle.toInt(), dpi.toInt())

fun AdjustWindowRectExForDpi(lpRect: CValuesRef<*>?, dwStyle: UInt, bMenu: Int, dwExStyle: UInt, dpi: UInt): Int = memScoped { AdjustWindowRectExForDpi(lpRect?.getPointer(this), dwStyle, bMenu, dwExStyle, dpi) }

fun LogicalToPhysicalPointForPerMonitorDPI(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 7, "USER32.dll", "LogicalToPhysicalPointForPerMonitorDPI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun LogicalToPhysicalPointForPerMonitorDPI(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { LogicalToPhysicalPointForPerMonitorDPI(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun PhysicalToLogicalPointForPerMonitorDPI(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 8, "USER32.dll", "PhysicalToLogicalPointForPerMonitorDPI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun PhysicalToLogicalPointForPerMonitorDPI(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { PhysicalToLogicalPointForPerMonitorDPI(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun SystemParametersInfoForDpi(uiAction: UInt, uiParam: UInt, pvParam: CPointer<*>?, fWinIni: UInt, dpi: UInt): Int = proc(procs, 9, "USER32.dll", "SystemParametersInfoForDpi").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(uiAction.toInt(), uiParam.toInt(), address(pvParam), fWinIni.toInt(), dpi.toInt())

fun SystemParametersInfoForDpi(uiAction: UInt, uiParam: UInt, pvParam: CValuesRef<*>?, fWinIni: UInt, dpi: UInt): Int = memScoped { SystemParametersInfoForDpi(uiAction, uiParam, pvParam?.getPointer(this), fWinIni, dpi) }

fun SetThreadDpiAwarenessContext(dpiContext: CPointer<*>?): COpaquePointer? = proc(procs, 10, "USER32.dll", "SetThreadDpiAwarenessContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(dpiContext)).toCPointer<COpaque>()

fun SetThreadDpiAwarenessContext(dpiContext: CValuesRef<*>?): COpaquePointer? = memScoped { SetThreadDpiAwarenessContext(dpiContext?.getPointer(this)) }

fun GetThreadDpiAwarenessContext(): COpaquePointer? = proc(procs, 11, "USER32.dll", "GetThreadDpiAwarenessContext").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetWindowDpiAwarenessContext(hwnd: CPointer<*>?): COpaquePointer? = proc(procs, 12, "USER32.dll", "GetWindowDpiAwarenessContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(hwnd)).toCPointer<COpaque>()

fun GetWindowDpiAwarenessContext(hwnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetWindowDpiAwarenessContext(hwnd?.getPointer(this)) }

fun GetAwarenessFromDpiAwarenessContext(value0: CPointer<*>?): Int = proc(procs, 13, "USER32.dll", "GetAwarenessFromDpiAwarenessContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(value0))

fun GetAwarenessFromDpiAwarenessContext(value0: CValuesRef<*>?): Int = memScoped { GetAwarenessFromDpiAwarenessContext(value0?.getPointer(this)) }

fun GetDpiFromDpiAwarenessContext(value0: CPointer<*>?): UInt = proc(procs, 14, "USER32.dll", "GetDpiFromDpiAwarenessContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(value0)).toUInt()

fun GetDpiFromDpiAwarenessContext(value0: CValuesRef<*>?): UInt = memScoped { GetDpiFromDpiAwarenessContext(value0?.getPointer(this)) }

fun AreDpiAwarenessContextsEqual(dpiContextA: CPointer<*>?, dpiContextB: CPointer<*>?): Int = proc(procs, 15, "USER32.dll", "AreDpiAwarenessContextsEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(dpiContextA), address(dpiContextB))

fun AreDpiAwarenessContextsEqual(dpiContextA: CValuesRef<*>?, dpiContextB: CValuesRef<*>?): Int = memScoped { AreDpiAwarenessContextsEqual(dpiContextA?.getPointer(this), dpiContextB?.getPointer(this)) }

fun IsValidDpiAwarenessContext(value0: CPointer<*>?): Int = proc(procs, 16, "USER32.dll", "IsValidDpiAwarenessContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(value0))

fun IsValidDpiAwarenessContext(value0: CValuesRef<*>?): Int = memScoped { IsValidDpiAwarenessContext(value0?.getPointer(this)) }

fun GetDpiForWindow(hwnd: CPointer<*>?): UInt = proc(procs, 17, "USER32.dll", "GetDpiForWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd)).toUInt()

fun GetDpiForWindow(hwnd: CValuesRef<*>?): UInt = memScoped { GetDpiForWindow(hwnd?.getPointer(this)) }

fun GetDpiForSystem(): UInt = proc(procs, 18, "USER32.dll", "GetDpiForSystem").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetSystemDpiForProcess(hProcess: CPointer<*>?): UInt = proc(procs, 19, "USER32.dll", "GetSystemDpiForProcess").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess)).toUInt()

fun GetSystemDpiForProcess(hProcess: CValuesRef<*>?): UInt = memScoped { GetSystemDpiForProcess(hProcess?.getPointer(this)) }

fun EnableNonClientDpiScaling(hwnd: CPointer<*>?): Int = proc(procs, 20, "USER32.dll", "EnableNonClientDpiScaling").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun EnableNonClientDpiScaling(hwnd: CValuesRef<*>?): Int = memScoped { EnableNonClientDpiScaling(hwnd?.getPointer(this)) }

fun SetProcessDpiAwarenessContext(value0: CPointer<*>?): Int = proc(procs, 21, "USER32.dll", "SetProcessDpiAwarenessContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(value0))

fun SetProcessDpiAwarenessContext(value0: CValuesRef<*>?): Int = memScoped { SetProcessDpiAwarenessContext(value0?.getPointer(this)) }

fun GetDpiAwarenessContextForProcess(hProcess: CPointer<*>?): COpaquePointer? = proc(procs, 22, "USER32.dll", "GetDpiAwarenessContextForProcess").toCPointer<CFunction<(Long) -> Long>>()!!(address(hProcess)).toCPointer<COpaque>()

fun GetDpiAwarenessContextForProcess(hProcess: CValuesRef<*>?): COpaquePointer? = memScoped { GetDpiAwarenessContextForProcess(hProcess?.getPointer(this)) }

fun SetThreadDpiHostingBehavior(value0: Int): Int = proc(procs, 23, "USER32.dll", "SetThreadDpiHostingBehavior").toCPointer<CFunction<(Int) -> Int>>()!!(value0)

fun GetThreadDpiHostingBehavior(): Int = proc(procs, 24, "USER32.dll", "GetThreadDpiHostingBehavior").toCPointer<CFunction<() -> Int>>()!!()

fun GetWindowDpiHostingBehavior(hwnd: CPointer<*>?): Int = proc(procs, 25, "USER32.dll", "GetWindowDpiHostingBehavior").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun GetWindowDpiHostingBehavior(hwnd: CValuesRef<*>?): Int = memScoped { GetWindowDpiHostingBehavior(hwnd?.getPointer(this)) }

fun SetProcessDpiAwareness(value0: Int): Int = proc(procs, 26, "api-ms-win-shcore-scaling-l1-1-1.dll", "SetProcessDpiAwareness").toCPointer<CFunction<(Int) -> Int>>()!!(value0)

fun GetProcessDpiAwareness(hprocess: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 27, "api-ms-win-shcore-scaling-l1-1-1.dll", "GetProcessDpiAwareness").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hprocess), address(value0))

fun GetProcessDpiAwareness(hprocess: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetProcessDpiAwareness(hprocess?.getPointer(this), value0?.getPointer(this)) }

fun GetDpiForMonitor(hmonitor: CPointer<*>?, dpiType: Int, dpiX: CPointer<*>?, dpiY: CPointer<*>?): Int = proc(procs, 28, "api-ms-win-shcore-scaling-l1-1-1.dll", "GetDpiForMonitor").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hmonitor), dpiType, address(dpiX), address(dpiY))

fun GetDpiForMonitor(hmonitor: CValuesRef<*>?, dpiType: Int, dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Int = memScoped { GetDpiForMonitor(hmonitor?.getPointer(this), dpiType, dpiX?.getPointer(this), dpiY?.getPointer(this)) }

typealias DIALOG_CONTROL_DPI_CHANGE_BEHAVIORS = Int

const val DCDC_DEFAULT: Int = 0

const val DCDC_DISABLE_FONT_UPDATE: Int = 1

const val DCDC_DISABLE_RELAYOUT: Int = 2

typealias DIALOG_DPI_CHANGE_BEHAVIORS = Int

const val DDC_DEFAULT: Int = 0

const val DDC_DISABLE_ALL: Int = 1

const val DDC_DISABLE_RESIZE: Int = 2

const val DDC_DISABLE_CONTROL_RELAYOUT: Int = 4

typealias DPI_AWARENESS = Int

const val DPI_AWARENESS_INVALID: Int = -1

const val DPI_AWARENESS_UNAWARE: Int = 0

const val DPI_AWARENESS_SYSTEM_AWARE: Int = 1

const val DPI_AWARENESS_PER_MONITOR_AWARE: Int = 2

typealias DPI_AWARENESS_CONTEXT = COpaquePointer?

typealias DPI_HOSTING_BEHAVIOR = Int

const val DPI_HOSTING_BEHAVIOR_INVALID: Int = -1

const val DPI_HOSTING_BEHAVIOR_DEFAULT: Int = 0

const val DPI_HOSTING_BEHAVIOR_MIXED: Int = 1

typealias MONITOR_DPI_TYPE = Int

const val MDT_EFFECTIVE_DPI: Int = 0

const val MDT_ANGULAR_DPI: Int = 1

const val MDT_RAW_DPI: Int = 2

const val MDT_DEFAULT: Int = 0

typealias PROCESS_DPI_AWARENESS = Int

const val PROCESS_DPI_UNAWARE: Int = 0

const val PROCESS_SYSTEM_DPI_AWARE: Int = 1

const val PROCESS_PER_MONITOR_DPI_AWARE: Int = 2

