@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.input.custom

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGameControllerFactoryManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGameControllerFactoryManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UShort): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIGameControllerFactoryManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

class GameControllerFactoryManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun tryGetFactoryControllerFromGameController(factory: Inspectable?, gameController: Inspectable?): windows.gaming.input.IGameController? = memScoped {
            val q0 = factory?.let { query(it.ptr, guidOf(0x69a0ae5eu, 0x758eu, 0x4cbeu, 0xace662155fe9126fuL)) }
            val q1 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameControllerFactoryManagerStatics2_6(factory("Windows.Gaming.Input.Custom.GameControllerFactoryManager", guidOf(0xeace5644u, 0x19dfu, 0x4115u, 0xb32a2793e2aea3bbuL)), q0, q1, out.ptr))
            out.value?.let { windows.gaming.input.IGameController(it) }
        }
    
        fun registerCustomFactoryForHardwareId(factory: Inspectable?, hardwareVendorId: UShort, hardwareProductId: UShort): Unit = memScoped {
            val q0 = factory?.let { query(it.ptr, guidOf(0x69a0ae5eu, 0x758eu, 0x4cbeu, 0xace662155fe9126fuL)) }
            checkHresult(abiIGameControllerFactoryManagerStatics_7(factory("Windows.Gaming.Input.Custom.GameControllerFactoryManager", guidOf(0x36cb66e3u, 0xd0a1u, 0x4986u, 0xa24c40b137deba9euL)), q0, hardwareVendorId, hardwareProductId))
            Unit
        }
    
        fun registerCustomFactoryForXusbType(factory: Inspectable?, xusbType: Int, xusbSubtype: Int): Unit = memScoped {
            val q0 = factory?.let { query(it.ptr, guidOf(0x69a0ae5eu, 0x758eu, 0x4cbeu, 0xace662155fe9126fuL)) }
            checkHresult(abiIGameControllerFactoryManagerStatics_8(factory("Windows.Gaming.Input.Custom.GameControllerFactoryManager", guidOf(0x36cb66e3u, 0xd0a1u, 0x4986u, 0xa24c40b137deba9euL)), q0, xusbType, xusbSubtype))
            Unit
        }
    
    }
}

data class GameControllerVersionInfo(val major: UShort, val minor: UShort, val build: UShort, val revision: UShort) {
    fun write(memory: COpaquePointer) {
        fieldAt<UShortVar>(memory, 0L).value = major
        fieldAt<UShortVar>(memory, 2L).value = minor
        fieldAt<UShortVar>(memory, 4L).value = build
        fieldAt<UShortVar>(memory, 6L).value = revision
    }

    companion object {
        fun read(memory: COpaquePointer): GameControllerVersionInfo = GameControllerVersionInfo(fieldAt<UShortVar>(memory, 0L).value, fieldAt<UShortVar>(memory, 2L).value, fieldAt<UShortVar>(memory, 4L).value, fieldAt<UShortVar>(memory, 6L).value)
    }
}

data class GipFirmwareUpdateProgress(val percentCompleted: Double, val currentComponentId: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = percentCompleted
        fieldAt<UIntVar>(memory, 8L).value = currentComponentId
    }

    companion object {
        fun read(memory: COpaquePointer): GipFirmwareUpdateProgress = GipFirmwareUpdateProgress(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value)
    }
}

private fun abiIGipFirmwareUpdateResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGipFirmwareUpdateResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGipFirmwareUpdateResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GipFirmwareUpdateResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedErrorCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGipFirmwareUpdateResult_6(ptr, out.ptr))
        out.value
    }
    val finalComponentId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGipFirmwareUpdateResult_7(ptr, out.ptr))
        out.value
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGipFirmwareUpdateResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b794d32u, 0x8553u, 0x4292u, 0x8e03e16651a2f8bcuL)
    }
}

object GipFirmwareUpdateStatus {
    const val Completed: Int = 0
    const val UpToDate: Int = 1
    const val Failed: Int = 2
}

val IID_IAsyncOperationWithProgress_GipFirmwareUpdateResult_GipFirmwareUpdateProgress: CValue<GUID> get() = guidOf(0xbfaa48bdu, 0x155fu, 0x5112u, 0xbd86e01d6f7cd405uL)

private fun abiIGipGameControllerProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameControllerProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameControllerProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameControllerProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameControllerProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GipGameControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun updateFirmwareAsync(firmwareImage: Inspectable?): windows.gaming.input.custom.GipFirmwareUpdateResult? {
        val operation = memScoped {
            val q0 = firmwareImage?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGipGameControllerProvider_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x61b95949u, 0xa027u, 0x51d8u, 0x9f3337927451502buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.gaming.input.custom.GipFirmwareUpdateResult(it) }
            }
        }
    }
    val firmwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_6(query(this@GipGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_7(query(this@GipGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_8(query(this@GipGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_9(query(this@GipGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameControllerProvider_10(query(this@GipGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbcf1e19u, 0x1af5u, 0x45a8u, 0xbf02a0ee50c823fcuL)
    }
}

object GipMessageClass {
    const val Command: Int = 0
    const val LowLatency: Int = 1
    const val StandardLatency: Int = 2
}

private fun abiIHidGameControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHidGameControllerProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HidGameControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val usageId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidGameControllerProvider_6(ptr, out.ptr))
        out.value
    }
    val usagePage: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIHidGameControllerProvider_7(ptr, out.ptr))
        out.value
    }
    val firmwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_6(query(this@HidGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_7(query(this@HidGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_8(query(this@HidGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_9(query(this@HidGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameControllerProvider_10(query(this@HidGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95ce3af4u, 0xabf0u, 0x4b68u, 0xa0813b7de73ff0e7uL)
    }
}

private fun abiICustomGameControllerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICustomGameControllerFactory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICustomGameControllerFactory_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICustomGameControllerFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createGameController(provider: Inspectable?): Inspectable? = memScoped {
        val q0 = provider?.let { query(it.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICustomGameControllerFactory_6(ptr, q0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun onGameControllerAdded(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
        checkHresult(abiICustomGameControllerFactory_7(ptr, q0))
        Unit
    }
    fun onGameControllerRemoved(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
        checkHresult(abiICustomGameControllerFactory_8(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69a0ae5eu, 0x758eu, 0x4cbeu, 0xace662155fe9126fuL)
    }
}

private fun abiIGameControllerInputSink_6(self: COpaquePointer?, a0: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIGameControllerInputSink_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

class IGameControllerInputSink(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onInputResumed(timestamp: ULong): Unit = memScoped {
        checkHresult(abiIGameControllerInputSink_6(ptr, timestamp))
        Unit
    }
    fun onInputSuspended(timestamp: ULong): Unit = memScoped {
        checkHresult(abiIGameControllerInputSink_7(ptr, timestamp))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ff6f922u, 0xc640u, 0x4c78u, 0xa8209a715c558bcbuL)
    }
}

class IGameControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val firmwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_6(ptr, out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_7(ptr, out.ptr))
        out.value
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_8(ptr, out.ptr))
        out.value
    }
    val hardwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_9(ptr, out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameControllerProvider_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)
    }
}

private fun abiIGipGameControllerInputSink_6(self: COpaquePointer?, a0: ULong, a1: UByte, a2: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), a2.toInt())

class IGipGameControllerInputSink(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onKeyReceived(timestamp: ULong, keyCode: UByte, isPressed: Boolean): Unit = memScoped {
        checkHresult(abiIGipGameControllerInputSink_6(ptr, timestamp, keyCode, (if (isPressed) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2108abfu, 0x9f1u, 0x43bcu, 0xa14080f899ec36fbuL)
    }
}

class IHidGameControllerInputSink(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf754c322u, 0x182du, 0x40e4u, 0xa126fcee4ffa1e31uL)
    }
}

class IXusbGameControllerInputSink(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2ac1d95u, 0x6ecbu, 0x42b3u, 0x8aab025401ca4712uL)
    }
}

object XusbDeviceSubtype {
    const val Unknown: Int = 0
    const val Gamepad: Int = 1
    const val ArcadePad: Int = 2
    const val ArcadeStick: Int = 3
    const val FlightStick: Int = 4
    const val Wheel: Int = 5
    const val Guitar: Int = 6
    const val GuitarAlternate: Int = 7
    const val GuitarBass: Int = 8
    const val DrumKit: Int = 9
    const val DancePad: Int = 10
}

object XusbDeviceType {
    const val Unknown: Int = 0
    const val Gamepad: Int = 1
}

private fun abiIXusbGameControllerProvider_6(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

class XusbGameControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setVibration(lowFrequencyMotorSpeed: Double, highFrequencyMotorSpeed: Double): Unit = memScoped {
        checkHresult(abiIXusbGameControllerProvider_6(ptr, lowFrequencyMotorSpeed, highFrequencyMotorSpeed))
        Unit
    }
    val firmwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_6(query(this@XusbGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_7(query(this@XusbGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIGameControllerProvider_8(query(this@XusbGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value
    }
    val hardwareVersionInfo: windows.gaming.input.custom.GameControllerVersionInfo get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGameControllerProvider_9(query(this@XusbGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out))
        windows.gaming.input.custom.GameControllerVersionInfo.read(out)
    }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameControllerProvider_10(query(this@XusbGameControllerProvider.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e2971ebu, 0xefbu, 0x48b4u, 0x808b837643b2f216uL)
    }
}

