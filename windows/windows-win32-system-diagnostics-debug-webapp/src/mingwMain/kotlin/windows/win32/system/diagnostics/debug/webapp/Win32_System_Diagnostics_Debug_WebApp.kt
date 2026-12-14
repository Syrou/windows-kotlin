@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.debug.webapp

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWebApplicationActivation_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWebApplicationActivation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CancelPendingActivation(): Int = checkHresult(abiIWebApplicationActivation_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcdcd0deu, 0x330eu, 0x481bu, 0xb8434898a6a8ebacuL)
    }
}

interface IWebApplicationActivationImpl {
    fun CancelPendingActivation(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcdcd0deu, 0x330eu, 0x481bu, 0xb8434898a6a8ebacuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbcdcd0deu, 0x330eu, 0x481bu, 0xb8434898a6a8ebacuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationActivationImpl).CancelPendingActivation() } },
            ))
        }
    }
}

private fun abiIWebApplicationAuthoringMode_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWebApplicationAuthoringMode(ptr: COpaquePointer) : windows.win32.system.com.IServiceProvider(ptr) {
    fun get_AuthoringClientBinary(designModeDllPath: CPointer<*>?): Int = checkHresult(abiIWebApplicationAuthoringMode_4(ptr, designModeDllPath))
    fun get_AuthoringClientBinary(designModeDllPath: CValuesRef<*>?): Int = memScoped { get_AuthoringClientBinary(designModeDllPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x720aea93u, 0x1964u, 0x4db0u, 0xb00529eb9e2b18a9uL)
    }
}

interface IWebApplicationAuthoringModeImpl : windows.win32.system.com.IServiceProviderImpl {
    fun get_AuthoringClientBinary(designModeDllPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x720aea93u, 0x1964u, 0x4db0u, 0xb00529eb9e2b18a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x720aea93u, 0x1964u, 0x4db0u, 0xb00529eb9e2b18a9uL), guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWebApplicationAuthoringModeImpl).QueryService(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebApplicationAuthoringModeImpl).get_AuthoringClientBinary(a0) } },
            ))
        }
    }
}

private fun abiIWebApplicationHost_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebApplicationHost_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebApplicationHost_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebApplicationHost_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebApplicationHost_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWebApplicationHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_HWND(hwnd: CPointer<*>?): Int = checkHresult(abiIWebApplicationHost_3(ptr, hwnd))
    fun get_HWND(hwnd: CValuesRef<*>?): Int = memScoped { get_HWND(hwnd?.getPointer(this)) }
    fun get_Document(htmlDocument: CPointer<*>?): Int = checkHresult(abiIWebApplicationHost_4(ptr, htmlDocument))
    fun get_Document(htmlDocument: CValuesRef<*>?): Int = memScoped { get_Document(htmlDocument?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIWebApplicationHost_5(ptr))
    fun Advise(interfaceId: CPointer<*>?, callback: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiIWebApplicationHost_6(ptr, interfaceId, callback, cookie))
    fun Advise(interfaceId: CValuesRef<*>?, callback: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { Advise(interfaceId?.getPointer(this), callback?.getPointer(this), cookie?.getPointer(this)) }
    fun Unadvise(cookie: UInt): Int = checkHresult(abiIWebApplicationHost_7(ptr, cookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcecbd2c3u, 0xa3a5u, 0x4749u, 0x968120e9161c6794uL)
    }
}

interface IWebApplicationHostImpl {
    fun get_HWND(hwnd: COpaquePointer?): Int
    fun get_Document(htmlDocument: COpaquePointer?): Int
    fun Refresh(): Int
    fun Advise(interfaceId: COpaquePointer?, callback: COpaquePointer?, cookie: COpaquePointer?): Int
    fun Unadvise(cookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcecbd2c3u, 0xa3a5u, 0x4749u, 0x968120e9161c6794uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcecbd2c3u, 0xa3a5u, 0x4749u, 0x968120e9161c6794uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebApplicationHostImpl).get_HWND(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebApplicationHostImpl).get_Document(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationHostImpl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWebApplicationHostImpl).Advise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWebApplicationHostImpl).Unadvise(a0) } },
            ))
        }
    }
}

private fun abiIWebApplicationNavigationEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIWebApplicationNavigationEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebApplicationNavigationEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIWebApplicationNavigationEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebApplicationNavigationEvents_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebApplicationNavigationEvents_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWebApplicationNavigationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeforeNavigate(htmlWindow: CPointer<*>?, url: CPointer<*>?, navigationFlags: UInt, targetFrameName: CPointer<*>?): Int = checkHresult(abiIWebApplicationNavigationEvents_3(ptr, htmlWindow, url, navigationFlags, targetFrameName))
    fun BeforeNavigate(htmlWindow: CValuesRef<*>?, url: CValuesRef<*>?, navigationFlags: UInt, targetFrameName: CValuesRef<*>?): Int = memScoped { BeforeNavigate(htmlWindow?.getPointer(this), url?.getPointer(this), navigationFlags, targetFrameName?.getPointer(this)) }
    fun NavigateComplete(htmlWindow: CPointer<*>?, url: CPointer<*>?): Int = checkHresult(abiIWebApplicationNavigationEvents_4(ptr, htmlWindow, url))
    fun NavigateComplete(htmlWindow: CValuesRef<*>?, url: CValuesRef<*>?): Int = memScoped { NavigateComplete(htmlWindow?.getPointer(this), url?.getPointer(this)) }
    fun NavigateError(htmlWindow: CPointer<*>?, url: CPointer<*>?, targetFrameName: CPointer<*>?, statusCode: UInt): Int = checkHresult(abiIWebApplicationNavigationEvents_5(ptr, htmlWindow, url, targetFrameName, statusCode))
    fun NavigateError(htmlWindow: CValuesRef<*>?, url: CValuesRef<*>?, targetFrameName: CValuesRef<*>?, statusCode: UInt): Int = memScoped { NavigateError(htmlWindow?.getPointer(this), url?.getPointer(this), targetFrameName?.getPointer(this), statusCode) }
    fun DocumentComplete(htmlWindow: CPointer<*>?, url: CPointer<*>?): Int = checkHresult(abiIWebApplicationNavigationEvents_6(ptr, htmlWindow, url))
    fun DocumentComplete(htmlWindow: CValuesRef<*>?, url: CValuesRef<*>?): Int = memScoped { DocumentComplete(htmlWindow?.getPointer(this), url?.getPointer(this)) }
    fun DownloadBegin(): Int = checkHresult(abiIWebApplicationNavigationEvents_7(ptr))
    fun DownloadComplete(): Int = checkHresult(abiIWebApplicationNavigationEvents_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc22615d2u, 0xd318u, 0x4da2u, 0x84221fcaf77b10e4uL)
    }
}

interface IWebApplicationNavigationEventsImpl {
    fun BeforeNavigate(htmlWindow: COpaquePointer?, url: COpaquePointer?, navigationFlags: UInt, targetFrameName: COpaquePointer?): Int
    fun NavigateComplete(htmlWindow: COpaquePointer?, url: COpaquePointer?): Int
    fun NavigateError(htmlWindow: COpaquePointer?, url: COpaquePointer?, targetFrameName: COpaquePointer?, statusCode: UInt): Int
    fun DocumentComplete(htmlWindow: COpaquePointer?, url: COpaquePointer?): Int
    fun DownloadBegin(): Int
    fun DownloadComplete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc22615d2u, 0xd318u, 0x4da2u, 0x84221fcaf77b10e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc22615d2u, 0xd318u, 0x4da2u, 0x84221fcaf77b10e4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).BeforeNavigate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).NavigateComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).NavigateError(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).DocumentComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).DownloadBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationNavigationEventsImpl).DownloadComplete() } },
            ))
        }
    }
}

private fun abiIWebApplicationScriptEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebApplicationScriptEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

open class IWebApplicationScriptEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeforeScriptExecute(htmlWindow: CPointer<*>?): Int = checkHresult(abiIWebApplicationScriptEvents_3(ptr, htmlWindow))
    fun BeforeScriptExecute(htmlWindow: CValuesRef<*>?): Int = memScoped { BeforeScriptExecute(htmlWindow?.getPointer(this)) }
    fun ScriptError(htmlWindow: CPointer<*>?, scriptError: CPointer<*>?, url: CPointer<*>?, errorHandled: Int): Int = checkHresult(abiIWebApplicationScriptEvents_4(ptr, htmlWindow, scriptError, url, errorHandled))
    fun ScriptError(htmlWindow: CValuesRef<*>?, scriptError: CValuesRef<*>?, url: CValuesRef<*>?, errorHandled: Int): Int = memScoped { ScriptError(htmlWindow?.getPointer(this), scriptError?.getPointer(this), url?.getPointer(this), errorHandled) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c3f6998u, 0x1567u, 0x4bbau, 0xb52b48d32141d613uL)
    }
}

interface IWebApplicationScriptEventsImpl {
    fun BeforeScriptExecute(htmlWindow: COpaquePointer?): Int
    fun ScriptError(htmlWindow: COpaquePointer?, scriptError: COpaquePointer?, url: COpaquePointer?, errorHandled: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c3f6998u, 0x1567u, 0x4bbau, 0xb52b48d32141d613uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c3f6998u, 0x1567u, 0x4bbau, 0xb52b48d32141d613uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebApplicationScriptEventsImpl).BeforeScriptExecute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IWebApplicationScriptEventsImpl).ScriptError(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWebApplicationUIEvents_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWebApplicationUIEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SecurityProblem(securityProblem: UInt, result: CPointer<*>?): Int = checkHresult(abiIWebApplicationUIEvents_3(ptr, securityProblem, result))
    fun SecurityProblem(securityProblem: UInt, result: CValuesRef<*>?): Int = memScoped { SecurityProblem(securityProblem, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b2b3f99u, 0x328cu, 0x41d5u, 0xa6f77483ed8e71dduL)
    }
}

interface IWebApplicationUIEventsImpl {
    fun SecurityProblem(securityProblem: UInt, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b2b3f99u, 0x328cu, 0x41d5u, 0xa6f77483ed8e71dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b2b3f99u, 0x328cu, 0x41d5u, 0xa6f77483ed8e71dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWebApplicationUIEventsImpl).SecurityProblem(a0, a1) } },
            ))
        }
    }
}

private fun abiIWebApplicationUpdateEvents_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWebApplicationUpdateEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWebApplicationUpdateEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPaint(): Int = checkHresult(abiIWebApplicationUpdateEvents_3(ptr))
    fun OnCssChanged(): Int = checkHresult(abiIWebApplicationUpdateEvents_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e59e6b7u, 0xc652u, 0x4dafu, 0xad5e16feb350cde3uL)
    }
}

interface IWebApplicationUpdateEventsImpl {
    fun OnPaint(): Int
    fun OnCssChanged(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e59e6b7u, 0xc652u, 0x4dafu, 0xad5e16feb350cde3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e59e6b7u, 0xc652u, 0x4dafu, 0xad5e16feb350cde3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationUpdateEventsImpl).OnPaint() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWebApplicationUpdateEventsImpl).OnCssChanged() } },
            ))
        }
    }
}

