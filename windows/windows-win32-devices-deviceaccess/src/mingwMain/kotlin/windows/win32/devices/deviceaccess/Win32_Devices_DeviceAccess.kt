@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.deviceaccess

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val ED_BASE: Int = 4096

const val DEV_PORT_SIM: UInt = 0x1u

const val DEV_PORT_COM1: UInt = 0x2u

const val DEV_PORT_COM2: UInt = 0x3u

const val DEV_PORT_COM3: UInt = 0x4u

const val DEV_PORT_COM4: UInt = 0x5u

const val DEV_PORT_DIAQ: UInt = 0x6u

const val DEV_PORT_ARTI: UInt = 0x7u

const val DEV_PORT_1394: UInt = 0x8u

const val DEV_PORT_USB: UInt = 0x9u

const val DEV_PORT_MIN: UInt = 0x1u

const val DEV_PORT_MAX: UInt = 0x9u

const val ED_TOP: UInt = 0x1u

const val ED_MIDDLE: UInt = 0x2u

const val ED_BOTTOM: UInt = 0x4u

const val ED_LEFT: UInt = 0x100u

const val ED_CENTER: UInt = 0x200u

const val ED_RIGHT: UInt = 0x400u

const val ED_AUDIO_ALL: UInt = 0x10000000u

const val ED_AUDIO_1: Int = 1

const val ED_AUDIO_2: Int = 2

const val ED_AUDIO_3: Int = 4

const val ED_AUDIO_4: Int = 8

const val ED_AUDIO_5: Int = 16

const val ED_AUDIO_6: Int = 32

const val ED_AUDIO_7: Int = 64

const val ED_AUDIO_8: Int = 128

const val ED_AUDIO_9: Int = 256

const val ED_AUDIO_10: Int = 512

const val ED_AUDIO_11: Int = 1024

const val ED_AUDIO_12: Int = 2048

const val ED_AUDIO_13: Int = 4096

const val ED_AUDIO_14: Int = 8192

const val ED_AUDIO_15: Int = 16384

const val ED_AUDIO_16: Int = 32768

const val ED_AUDIO_17: Int = 65536

const val ED_AUDIO_18: Int = 131072

const val ED_AUDIO_19: Int = 262144

const val ED_AUDIO_20: Int = 524288

const val ED_AUDIO_21: Int = 1048576

const val ED_AUDIO_22: Int = 2097152

const val ED_AUDIO_23: Int = 4194304

const val ED_AUDIO_24: Int = 8388608

const val ED_VIDEO: Int = 33554432

val CLSID_DeviceIoControl: CValue<GUID> get() = guidOf(0x12d3e372u, 0x874bu, 0x457du, 0x9fdf73977778686cuL)

fun CreateDeviceAccessInstance(deviceInterfacePath: CPointer<*>?, desiredAccess: UInt, createAsync: CPointer<*>?): Int = proc(procs, 0, "deviceaccess.dll", "CreateDeviceAccessInstance").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(deviceInterfacePath), desiredAccess.toInt(), address(createAsync))

fun CreateDeviceAccessInstance(deviceInterfacePath: CValuesRef<*>?, desiredAccess: UInt, createAsync: CValuesRef<*>?): Int = memScoped { CreateDeviceAccessInstance(deviceInterfacePath?.getPointer(this), desiredAccess, createAsync?.getPointer(this)) }

private fun abiICreateDeviceAccessAsync_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICreateDeviceAccessAsync_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateDeviceAccessAsync_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICreateDeviceAccessAsync_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICreateDeviceAccessAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancel(): Int = checkHresult(abiICreateDeviceAccessAsync_3(ptr))
    fun Wait(timeout: UInt): Int = checkHresult(abiICreateDeviceAccessAsync_4(ptr, timeout))
    fun Close(): Int = checkHresult(abiICreateDeviceAccessAsync_5(ptr))
    fun GetResult(riid: CPointer<*>?, deviceAccess: CPointer<*>?): Int = checkHresult(abiICreateDeviceAccessAsync_6(ptr, riid, deviceAccess))
    fun GetResult(riid: CValuesRef<*>?, deviceAccess: CValuesRef<*>?): Int = memScoped { GetResult(riid?.getPointer(this), deviceAccess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3474628fu, 0x683du, 0x42d2u, 0xabcbdb018c6503bcuL)
    }
}

interface ICreateDeviceAccessAsyncImpl {
    fun Cancel(): Int
    fun Wait(timeout: UInt): Int
    fun Close(): Int
    fun GetResult(riid: COpaquePointer?, deviceAccess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3474628fu, 0x683du, 0x42d2u, 0xabcbdb018c6503bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3474628fu, 0x683du, 0x42d2u, 0xabcbdb018c6503bcuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateDeviceAccessAsyncImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateDeviceAccessAsyncImpl).Wait(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateDeviceAccessAsyncImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICreateDeviceAccessAsyncImpl).GetResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIDeviceIoControl_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIDeviceIoControl_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIDeviceIoControl_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IDeviceIoControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeviceIoControlSync(ioControlCode: UInt, inputBuffer: CPointer<*>?, inputBufferSize: UInt, outputBuffer: CPointer<*>?, outputBufferSize: UInt, bytesReturned: CPointer<*>?): Int = checkHresult(abiIDeviceIoControl_3(ptr, ioControlCode, inputBuffer, inputBufferSize, outputBuffer, outputBufferSize, bytesReturned))
    fun DeviceIoControlSync(ioControlCode: UInt, inputBuffer: CValuesRef<*>?, inputBufferSize: UInt, outputBuffer: CValuesRef<*>?, outputBufferSize: UInt, bytesReturned: CValuesRef<*>?): Int = memScoped { DeviceIoControlSync(ioControlCode, inputBuffer?.getPointer(this), inputBufferSize, outputBuffer?.getPointer(this), outputBufferSize, bytesReturned?.getPointer(this)) }
    fun DeviceIoControlAsync(ioControlCode: UInt, inputBuffer: CPointer<*>?, inputBufferSize: UInt, outputBuffer: CPointer<*>?, outputBufferSize: UInt, requestCompletionCallback: CPointer<*>?, cancelContext: CPointer<*>?): Int = checkHresult(abiIDeviceIoControl_4(ptr, ioControlCode, inputBuffer, inputBufferSize, outputBuffer, outputBufferSize, requestCompletionCallback, cancelContext))
    fun DeviceIoControlAsync(ioControlCode: UInt, inputBuffer: CValuesRef<*>?, inputBufferSize: UInt, outputBuffer: CValuesRef<*>?, outputBufferSize: UInt, requestCompletionCallback: CValuesRef<*>?, cancelContext: CValuesRef<*>?): Int = memScoped { DeviceIoControlAsync(ioControlCode, inputBuffer?.getPointer(this), inputBufferSize, outputBuffer?.getPointer(this), outputBufferSize, requestCompletionCallback?.getPointer(this), cancelContext?.getPointer(this)) }
    fun CancelOperation(cancelContext: ULong): Int = checkHresult(abiIDeviceIoControl_5(ptr, cancelContext))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eefe161u, 0x23abu, 0x4f18u, 0x9b49991b586ae970uL)
    }
}

interface IDeviceIoControlImpl {
    fun DeviceIoControlSync(ioControlCode: UInt, inputBuffer: COpaquePointer?, inputBufferSize: UInt, outputBuffer: COpaquePointer?, outputBufferSize: UInt, bytesReturned: COpaquePointer?): Int
    fun DeviceIoControlAsync(ioControlCode: UInt, inputBuffer: COpaquePointer?, inputBufferSize: UInt, outputBuffer: COpaquePointer?, outputBufferSize: UInt, requestCompletionCallback: COpaquePointer?, cancelContext: COpaquePointer?): Int
    fun CancelOperation(cancelContext: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eefe161u, 0x23abu, 0x4f18u, 0x9b49991b586ae970uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9eefe161u, 0x23abu, 0x4f18u, 0x9b49991b586ae970uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDeviceIoControlImpl).DeviceIoControlSync(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDeviceIoControlImpl).DeviceIoControlAsync(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IDeviceIoControlImpl).CancelOperation(a0) } },
            ))
        }
    }
}

private fun abiIDeviceRequestCompletionCallback_3(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IDeviceRequestCompletionCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(requestResult: Int, bytesReturned: UInt): Int = checkHresult(abiIDeviceRequestCompletionCallback_3(ptr, requestResult, bytesReturned))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x999bad24u, 0x9acdu, 0x45bbu, 0x86692a2fc0288b04uL)
    }
}

interface IDeviceRequestCompletionCallbackImpl {
    fun Invoke(requestResult: Int, bytesReturned: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x999bad24u, 0x9acdu, 0x45bbu, 0x86692a2fc0288b04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x999bad24u, 0x9acdu, 0x45bbu, 0x86692a2fc0288b04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IDeviceRequestCompletionCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

