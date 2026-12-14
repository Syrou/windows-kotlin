@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.deployment.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIClassicAppManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClassicAppManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun findInstalledApp(appUninstallKey: String): windows.management.deployment.preview.InstalledClassicAppInfo? = memScoped {
            val h0 = hstringOf(appUninstallKey)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClassicAppManagerStatics_6(factory("Windows.Management.Deployment.Preview.ClassicAppManager", guidOf(0xe2fad668u, 0x882cu, 0x4f33u, 0xb0350df7b90d67e6uL)), h0, out.ptr))
            out.value?.let { windows.management.deployment.preview.InstalledClassicAppInfo(it) }
        }
    
    }
}

private fun abiIInstalledClassicAppInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledClassicAppInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InstalledClassicAppInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledClassicAppInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledClassicAppInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7d3da3u, 0x65d0u, 0x4086u, 0x80d60610d760207duL)
    }
}

