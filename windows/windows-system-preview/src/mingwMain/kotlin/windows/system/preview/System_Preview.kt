@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.preview

import kotlinx.cinterop.*
import windows.runtime.*

object HingeState {
    const val Unknown: Int = 0
    const val Closed: Int = 1
    const val Concave: Int = 2
    const val Flat: Int = 3
    const val Convex: Int = 4
    const val Full: Int = 5
}

val IID_IAsyncOperation_TwoPanelHingedDevicePosturePreviewReading: CValue<GUID> get() = guidOf(0x2286a430u, 0xa059u, 0x5998u, 0x810c25ba16017c9euL)

private fun abiITwoPanelHingedDevicePosturePreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_TwoPanelHingedDevicePosturePreview: CValue<GUID> get() = guidOf(0xb9620919u, 0xe111u, 0x520fu, 0x80978e9b275391b5uL)

private fun abiITwoPanelHingedDevicePosturePreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TwoPanelHingedDevicePosturePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getCurrentPostureAsync(): windows.system.preview.TwoPanelHingedDevicePosturePreviewReading? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITwoPanelHingedDevicePosturePreview_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4b1218adu, 0xd399u, 0x5762u, 0x8202c5d0d4b6eb54uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.preview.TwoPanelHingedDevicePosturePreviewReading(it) }
            }
        }
    }
    fun onPostureChanged(handler: (windows.system.preview.TwoPanelHingedDevicePosturePreview?, windows.system.preview.TwoPanelHingedDevicePosturePreviewReadingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x3fc92c27u, 0x176du, 0x58aau, 0xa748be82c378df41uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.preview.TwoPanelHingedDevicePosturePreview(it) }
            val p1 = lent(a1) { windows.system.preview.TwoPanelHingedDevicePosturePreviewReadingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72245c31u, 0x4b39u, 0x42a6u, 0x8e737235ade16853uL)
        suspend fun getDefaultAsync(): windows.system.preview.TwoPanelHingedDevicePosturePreview? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiITwoPanelHingedDevicePosturePreviewStatics_6(factory("Windows.System.Preview.TwoPanelHingedDevicePosturePreview", guidOf(0xc4733d2u, 0x57e0u, 0x4180u, 0xbd5ef31a2138423euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf2f2c54eu, 0xdf52u, 0x5a7fu, 0x8610e579fd8593d8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.preview.TwoPanelHingedDevicePosturePreview(it) }
                }
            }
        }
    
    }
}

private fun abiITwoPanelHingedDevicePosturePreviewReading_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITwoPanelHingedDevicePosturePreviewReading_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITwoPanelHingedDevicePosturePreviewReading_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITwoPanelHingedDevicePosturePreviewReading_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITwoPanelHingedDevicePosturePreviewReading_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITwoPanelHingedDevicePosturePreviewReading_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TwoPanelHingedDevicePosturePreviewReading(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val hingeState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_7(ptr, out.ptr))
        out.value
    }
    val panel1Orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_8(ptr, out.ptr))
        out.value
    }
    val panel1Id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val panel2Orientation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_10(ptr, out.ptr))
        out.value
    }
    val panel2Id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReading_11(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0251452u, 0x4ad6u, 0x4b38u, 0x8426c59a15493a7duL)
    }
}

private fun abiITwoPanelHingedDevicePosturePreviewReadingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TwoPanelHingedDevicePosturePreviewReadingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reading: windows.system.preview.TwoPanelHingedDevicePosturePreviewReading? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITwoPanelHingedDevicePosturePreviewReadingChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.preview.TwoPanelHingedDevicePosturePreviewReading(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d2d1bc6u, 0x2ceu, 0x474au, 0xa556a75b1cf93a03uL)
    }
}

