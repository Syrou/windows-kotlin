@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIApplicationDataManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ApplicationDataManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74d10432u, 0x2e99u, 0x4000u, 0x9a3a64307e858129uL)
        fun createForPackageFamily(packageFamilyName: String): windows.storage.ApplicationData? = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIApplicationDataManagerStatics_6(factory("Windows.Management.Core.ApplicationDataManager", guidOf(0x1e1862e3u, 0x698eu, 0x49a1u, 0x9752dee94925b9b3uL)), h0, out.ptr))
            out.value?.let { windows.storage.ApplicationData(it) }
        }
    
    }
}

