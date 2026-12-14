@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception.automation.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICorePerceptionAutomationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CorePerceptionAutomation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun setActivationFactoryProvider(provider: Inspectable?): Unit = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0x4edb8ee2u, 0x96ddu, 0x49a7u, 0x94f74607ddab8e3cuL)) }
            checkHresult(abiICorePerceptionAutomationStatics_6(factory("Windows.Perception.Automation.Core.CorePerceptionAutomation", guidOf(0xbb04541u, 0x4ce2u, 0x4923u, 0x9a768187ecc59112uL)), q0))
            Unit
        }
    
    }
}

