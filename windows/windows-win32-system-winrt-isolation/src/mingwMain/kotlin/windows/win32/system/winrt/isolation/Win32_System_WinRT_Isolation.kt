@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.isolation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIIsolatedEnvironmentInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IIsolatedEnvironmentInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHostHwndInterop(containerHwnd: CPointer<*>?, hostHwnd: CPointer<*>?): Int = checkHresult(abiIIsolatedEnvironmentInterop_3(ptr, containerHwnd, hostHwnd))
    fun GetHostHwndInterop(containerHwnd: CValuesRef<*>?, hostHwnd: CValuesRef<*>?): Int = memScoped { GetHostHwndInterop(containerHwnd?.getPointer(this), hostHwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85713c2eu, 0x8e62u, 0x46c5u, 0x8de2c647e1d54636uL)
    }
}

interface IIsolatedEnvironmentInteropImpl {
    fun GetHostHwndInterop(containerHwnd: COpaquePointer?, hostHwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85713c2eu, 0x8e62u, 0x46c5u, 0x8de2c647e1d54636uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85713c2eu, 0x8e62u, 0x46c5u, 0x8de2c647e1d54636uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIsolatedEnvironmentInteropImpl).GetHostHwndInterop(a0, a1) } },
            ))
        }
    }
}

