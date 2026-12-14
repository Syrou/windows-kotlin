@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.capture.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIVariablePhotoCapturedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoCapturedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_12869(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_12869(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIVariablePhotoCapturedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoCapturedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VariablePhotoCapturedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.capture.CapturedFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoCapturedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrame(it) }
    }
    val captureTimeOffset: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVariablePhotoCapturedEventArgs_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val usedFrameControllerIndex: windows.media.capture.core.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoCapturedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.media.capture.core.IReference_UInt32(it) }
    }
    val capturedFrameControlValues: windows.media.capture.CapturedFrameControlValues? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVariablePhotoCapturedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.media.capture.CapturedFrameControlValues(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1eb4c5cu, 0x1b53u, 0x4e4au, 0x8b5cdb7887ac949buL)
    }
}

private fun abiIVariablePhotoSequenceCapture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceCapture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceCapture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVariablePhotoSequenceCapture2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VariablePhotoSequenceCapture(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVariablePhotoSequenceCapture_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVariablePhotoSequenceCapture_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun finishAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVariablePhotoSequenceCapture_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onPhotoCaptured(handler: (windows.media.capture.core.VariablePhotoSequenceCapture?, windows.media.capture.core.VariablePhotoCapturedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xbab30230u, 0x3dcdu, 0x58e2u, 0xaac5a45f3e6f8097uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.core.VariablePhotoSequenceCapture(it) }
            val p1 = lent(a1) { windows.media.capture.core.VariablePhotoCapturedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.media.capture.core.VariablePhotoSequenceCapture?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x2210a640u, 0xe7bu, 0x5e8fu, 0xa6172cbb10314a5auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.capture.core.VariablePhotoSequenceCapture(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun updateSettingsAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVariablePhotoSequenceCapture2_6(query(this@VariablePhotoSequenceCapture.ptr, guidOf(0xfe2c62bcu, 0x50b0u, 0x43e3u, 0x917ce3b92798942fuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0112d1du, 0x31eu, 0x4041u, 0xa6d6bd742476a8eeuL)
    }
}

