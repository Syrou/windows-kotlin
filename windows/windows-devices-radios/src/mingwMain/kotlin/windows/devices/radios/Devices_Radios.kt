@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.radios

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_RadioAccessStatus: CValue<GUID> get() = guidOf(0x21fb30efu, 0x72fu, 0x502cu, 0x9898d0c3b2cd9ac5uL)

private fun abiIRadio_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRadio_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadio_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadio_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_Radio: CValue<GUID> get() = guidOf(0x40b54a1u, 0x203eu, 0x58f5u, 0x943fc1cca86bd532uL)

private fun abiIRadioStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_7682(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7683(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Radio(ptr: COpaquePointer) : ComVector<windows.devices.radios.Radio?>(ptr) {
    override operator fun get(index: UInt): windows.devices.radios.Radio? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7682(ptr, index, out.ptr))
        out.value?.let { windows.devices.radios.Radio(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7683(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65066c36u, 0x90bu, 0x5466u, 0xb8e5e7565dc34175uL)
    }
}

private fun abiIRadioStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Radio: CValue<GUID> get() = guidOf(0xeac62c40u, 0x8dbcu, 0x5854u, 0x8ba0b7b9940e7389uL)

private fun abiIRadioStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRadioStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Radio(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun setStateAsync(value0: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadio_6(ptr, value0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbd248e73u, 0xf05fu, 0x574cu, 0xae3d9b95c4bf282auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onStateChanged(handler: (windows.devices.radios.Radio?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xfc6aa329u, 0xb586u, 0x5ebbu, 0x9e853f6b84ebdf18uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.radios.Radio(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRadio_9(ptr, out.ptr))
        out.value
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRadio_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRadio_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x252118dfu, 0xb33eu, 0x416au, 0x875f1cf38ae2d83euL)
        suspend fun getRadiosAsync(): windows.devices.radios.IVectorView_Radio? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRadioStatics_6(factory("Windows.Devices.Radios.Radio", guidOf(0x5fb6a12eu, 0x67cbu, 0x46aeu, 0xaae965919f86eff4uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd30691e6u, 0x60a0u, 0x59c9u, 0x89655bbe282e8208uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.radios.IVectorView_Radio(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRadioStatics_7(factory("Windows.Devices.Radios.Radio", guidOf(0x5fb6a12eu, 0x67cbu, 0x46aeu, 0xaae965919f86eff4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.radios.Radio? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRadioStatics_8(factory("Windows.Devices.Radios.Radio", guidOf(0x5fb6a12eu, 0x67cbu, 0x46aeu, 0xaae965919f86eff4uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8a5c7e3au, 0x80e2u, 0x585bu, 0x86307a8e777f0354uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.radios.Radio(it) }
                }
            }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRadioStatics_9(factory("Windows.Devices.Radios.Radio", guidOf(0x5fb6a12eu, 0x67cbu, 0x46aeu, 0xaae965919f86eff4uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd248e73u, 0xf05fu, 0x574cu, 0xae3d9b95c4bf282auL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

object RadioAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

object RadioKind {
    const val Other: Int = 0
    const val WiFi: Int = 1
    const val MobileBroadband: Int = 2
    const val Bluetooth: Int = 3
    const val FM: Int = 4
}

object RadioState {
    const val Unknown: Int = 0
    const val On: Int = 1
    const val Off: Int = 2
    const val Disabled: Int = 3
}

