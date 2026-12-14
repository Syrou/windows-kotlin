@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.uiautomation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAutomationConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val isRemoteSystem: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationConnection_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationConnection_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val executableFileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationConnection_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaad262edu, 0xef4u, 0x5d43u, 0x97bea834e27b65b9uL)
    }
}

private fun abiIAutomationConnectionBoundObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationConnectionBoundObject(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.ui.uiautomation.AutomationConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationConnectionBoundObject_6(ptr, out.ptr))
        out.value?.let { windows.ui.uiautomation.AutomationConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e8558fbu, 0xca52u, 0x5b65u, 0x9830dd2905816093uL)
    }
}

private fun abiIAutomationElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AutomationElement(ptr: COpaquePointer) : Inspectable(ptr) {
    val isRemoteSystem: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationElement_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationElement_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val executableFileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationElement_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1898370u, 0x2c07u, 0x56fdu, 0x993f61a72a08058cuL)
    }
}

class AutomationTextRange(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e101b65u, 0x40d3u, 0x5994u, 0x85a90a0cb9a4ec98uL)
    }
}

