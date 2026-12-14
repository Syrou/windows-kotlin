@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.inventory

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIInstalledDesktopApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledDesktopApp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledDesktopApp_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstalledDesktopApp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringable_6_20011(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_InstalledDesktopApp: CValue<GUID> get() = guidOf(0x9ffdaf80u, 0x6d25u, 0x5e34u, 0x98862b5d541d8324uL)

private fun abiIInstalledDesktopAppStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_20013(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20014(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_InstalledDesktopApp(ptr: COpaquePointer) : ComVector<windows.system.inventory.InstalledDesktopApp?>(ptr) {
    override operator fun get(index: UInt): windows.system.inventory.InstalledDesktopApp? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20013(ptr, index, out.ptr))
        out.value?.let { windows.system.inventory.InstalledDesktopApp(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20014(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba3a2146u, 0x42ddu, 0x5fa8u, 0xa7f036b6973803b5uL)
    }
}

class InstalledDesktopApp(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledDesktopApp_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledDesktopApp_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val publisher: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledDesktopApp_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInstalledDesktopApp_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_20011(query(this@InstalledDesktopApp.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75eab8edu, 0xc0bcu, 0x5364u, 0x4c28166e0545167auL)
        suspend fun getInventoryAsync(): windows.system.inventory.IVectorView_InstalledDesktopApp? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIInstalledDesktopAppStatics_6(factory("Windows.System.Inventory.InstalledDesktopApp", guidOf(0x264cf74eu, 0x21cdu, 0x5f9bu, 0x60567866ad72489auL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeb945c7cu, 0x7eddu, 0x565au, 0x8bcc82baf4ea17b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.inventory.IVectorView_InstalledDesktopApp(it) }
                }
            }
        }
    
    }
}

