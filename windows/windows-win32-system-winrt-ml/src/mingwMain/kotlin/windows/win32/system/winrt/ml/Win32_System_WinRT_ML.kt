@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.ml

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILearningModelDeviceFactoryNative_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ILearningModelDeviceFactoryNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateFromD3D12CommandQueue(value0: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiILearningModelDeviceFactoryNative_3(ptr, value0, result))
    fun CreateFromD3D12CommandQueue(value0: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { CreateFromD3D12CommandQueue(value0?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e9b31a1u, 0x662eu, 0x4ae0u, 0xaf67f63bb337e634uL)
    }
}

interface ILearningModelDeviceFactoryNativeImpl {
    fun CreateFromD3D12CommandQueue(value0: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e9b31a1u, 0x662eu, 0x4ae0u, 0xaf67f63bb337e634uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e9b31a1u, 0x662eu, 0x4ae0u, 0xaf67f63bb337e634uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILearningModelDeviceFactoryNativeImpl).CreateFromD3D12CommandQueue(a0, a1) } },
            ))
        }
    }
}

private fun abiILearningModelOperatorProviderNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILearningModelOperatorProviderNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRegistry(ppOperatorRegistry: CPointer<*>?): Int = checkHresult(abiILearningModelOperatorProviderNative_3(ptr, ppOperatorRegistry))
    fun GetRegistry(ppOperatorRegistry: CValuesRef<*>?): Int = memScoped { GetRegistry(ppOperatorRegistry?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1adaa23au, 0xeb67u, 0x41f3u, 0xaad85d984e9bacd4uL)
    }
}

interface ILearningModelOperatorProviderNativeImpl {
    fun GetRegistry(ppOperatorRegistry: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1adaa23au, 0xeb67u, 0x41f3u, 0xaad85d984e9bacd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1adaa23au, 0xeb67u, 0x41f3u, 0xaad85d984e9bacd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILearningModelOperatorProviderNativeImpl).GetRegistry(a0) } },
            ))
        }
    }
}

private fun abiILearningModelSessionOptionsNative_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ILearningModelSessionOptionsNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIntraOpNumThreadsOverride(intraOpNumThreads: UInt): Int = checkHresult(abiILearningModelSessionOptionsNative_3(ptr, intraOpNumThreads))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc71e953fu, 0x37b4u, 0x4564u, 0x8658d8396866db0duL)
    }
}

interface ILearningModelSessionOptionsNativeImpl {
    fun SetIntraOpNumThreadsOverride(intraOpNumThreads: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc71e953fu, 0x37b4u, 0x4564u, 0x8658d8396866db0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc71e953fu, 0x37b4u, 0x4564u, 0x8658d8396866db0duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILearningModelSessionOptionsNativeImpl).SetIntraOpNumThreadsOverride(a0) } },
            ))
        }
    }
}

private fun abiILearningModelSessionOptionsNative1_3(self: COpaquePointer?, a0: UByte): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ILearningModelSessionOptionsNative1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIntraOpThreadSpinning(allowSpinning: UByte): Int = checkHresult(abiILearningModelSessionOptionsNative1_3(ptr, allowSpinning))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da37a26u, 0x526u, 0x414bu, 0x91e42a0fa3ddba40uL)
    }
}

interface ILearningModelSessionOptionsNative1Impl {
    fun SetIntraOpThreadSpinning(allowSpinning: UByte): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5da37a26u, 0x526u, 0x414bu, 0x91e42a0fa3ddba40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5da37a26u, 0x526u, 0x414bu, 0x91e42a0fa3ddba40uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as ILearningModelSessionOptionsNative1Impl).SetIntraOpThreadSpinning(a0) } },
            ))
        }
    }
}

private fun abiITensorNative_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITensorNative_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITensorNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBuffer(value0: CPointer<*>?, capacity: CPointer<*>?): Int = checkHresult(abiITensorNative_3(ptr, value0, capacity))
    fun GetBuffer(value0: CValuesRef<*>?, capacity: CValuesRef<*>?): Int = memScoped { GetBuffer(value0?.getPointer(this), capacity?.getPointer(this)) }
    fun GetD3D12Resource(result: CPointer<*>?): Int = checkHresult(abiITensorNative_4(ptr, result))
    fun GetD3D12Resource(result: CValuesRef<*>?): Int = memScoped { GetD3D12Resource(result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52f547efu, 0x5b03u, 0x49b5u, 0x82d6565f1ee0dd49uL)
    }
}

interface ITensorNativeImpl {
    fun GetBuffer(value0: COpaquePointer?, capacity: COpaquePointer?): Int
    fun GetD3D12Resource(result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52f547efu, 0x5b03u, 0x49b5u, 0x82d6565f1ee0dd49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52f547efu, 0x5b03u, 0x49b5u, 0x82d6565f1ee0dd49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITensorNativeImpl).GetBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITensorNativeImpl).GetD3D12Resource(a0) } },
            ))
        }
    }
}

private fun abiITensorStaticsNative_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

open class ITensorStaticsNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateFromD3D12Resource(value0: CPointer<*>?, shape: CPointer<*>?, shapeCount: Int, result: CPointer<*>?): Int = checkHresult(abiITensorStaticsNative_3(ptr, value0, shape, shapeCount, result))
    fun CreateFromD3D12Resource(value0: CValuesRef<*>?, shape: CValuesRef<*>?, shapeCount: Int, result: CValuesRef<*>?): Int = memScoped { CreateFromD3D12Resource(value0?.getPointer(this), shape?.getPointer(this), shapeCount, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39d055a4u, 0x66f6u, 0x4ebcu, 0x95d97a29ebe7690auL)
    }
}

interface ITensorStaticsNativeImpl {
    fun CreateFromD3D12Resource(value0: COpaquePointer?, shape: COpaquePointer?, shapeCount: Int, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39d055a4u, 0x66f6u, 0x4ebcu, 0x95d97a29ebe7690auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39d055a4u, 0x66f6u, 0x4ebcu, 0x95d97a29ebe7690auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITensorStaticsNativeImpl).CreateFromD3D12Resource(a0, a1, a2, a3) } },
            ))
        }
    }
}

