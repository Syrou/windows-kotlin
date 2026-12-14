@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.management.workplace

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMdmPolicyStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAllowPolicyStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAllowPolicyStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAllowPolicyStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMdmAllowPolicyStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MdmPolicy(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getMessagingSyncPolicy(): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMdmPolicyStatics2_6(factory("Windows.Management.Workplace.MdmPolicy", guidOf(0xc99c7526u, 0x3d4u, 0x49f9u, 0xa99343efccd265c4uL)), out.ptr))
            out.value
        }
    
        fun isBrowserAllowed(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMdmAllowPolicyStatics_6(factory("Windows.Management.Workplace.MdmPolicy", guidOf(0xc39709e7u, 0x741cu, 0x41f2u, 0xa4b6314c31502586uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isCameraAllowed(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMdmAllowPolicyStatics_7(factory("Windows.Management.Workplace.MdmPolicy", guidOf(0xc39709e7u, 0x741cu, 0x41f2u, 0xa4b6314c31502586uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isMicrosoftAccountAllowed(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMdmAllowPolicyStatics_8(factory("Windows.Management.Workplace.MdmPolicy", guidOf(0xc39709e7u, 0x741cu, 0x41f2u, 0xa4b6314c31502586uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isStoreAllowed(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMdmAllowPolicyStatics_9(factory("Windows.Management.Workplace.MdmPolicy", guidOf(0xc39709e7u, 0x741cu, 0x41f2u, 0xa4b6314c31502586uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object MessagingSyncPolicy {
    const val Disallowed: Int = 0
    const val Allowed: Int = 1
    const val Required: Int = 2
}

private fun abiIWorkplaceSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WorkplaceSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isMicrosoftAccountOptional: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWorkplaceSettingsStatics_6(factory("Windows.Management.Workplace.WorkplaceSettings", guidOf(0xe4676ffdu, 0x2d92u, 0x4c08u, 0xbad4f6590b54a6d3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

