@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.power.thermal

import kotlinx.cinterop.*
import windows.runtime.*

object PowerThermalBackEndStatus {
    const val Stopped: Int = 0
    const val Started: Int = 1
}

private fun abiIPowerThermalChannelConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerThermalChannelConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val configurationString: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPowerThermalChannelConfiguration_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad8383fau, 0x172du, 0x5d82u, 0xb29d81d93710fb45uL)
    }
}

val IID_IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration: CValue<GUID> get() = guidOf(0x610ce963u, 0x2546u, 0x5e6fu, 0x8cf151dd64a32781uL)

private fun abiIMapView_2_7_20043(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_20043(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x610ce963u, 0x2546u, 0x5e6fu, 0x8cf151dd64a32781uL)
    }
}

private fun abiIPowerThermalChannelDataConsumer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerThermalChannelDataConsumer_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPowerThermalChannelDataConsumer_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPowerThermalChannelDataConsumer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_20048(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PowerThermalChannelDataConsumer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getChannelConfigurations(): windows.system.power.thermal.IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPowerThermalChannelDataConsumer_7(ptr, out.ptr))
        out.value?.let { windows.system.power.thermal.IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPowerThermalChannelDataConsumer_8(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPowerThermalChannelDataConsumer_9(ptr))
        Unit
    }
    fun onChannelDataReceived(handler: (windows.system.power.thermal.PowerThermalChannelDataConsumer?, windows.system.power.thermal.PowerThermalChannelDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xb59910adu, 0xa826u, 0x5040u, 0x885bc89fc0ad2cf3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.power.thermal.PowerThermalChannelDataConsumer(it) }
            val p1 = lent(a1) { windows.system.power.thermal.PowerThermalChannelDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val backEndStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPowerThermalChannelDataConsumer_12(ptr, out.ptr))
        out.value
    }
    fun onBackEndStatusChanged(handler: (windows.system.power.thermal.PowerThermalChannelDataConsumer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xfb816e05u, 0xb649u, 0x5bafu, 0xbb41c1a7051773f0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.power.thermal.PowerThermalChannelDataConsumer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20048(query(this@PowerThermalChannelDataConsumer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47cca211u, 0x7348u, 0x5026u, 0x898cb1873123760duL)
    }
}

private fun abiIPowerThermalChannelDataProducer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerThermalChannelDataProducer_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPowerThermalChannelDataProducer_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPowerThermalChannelDataProducer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerThermalChannelDataProducer(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getChannelConfigurations(): windows.system.power.thermal.IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPowerThermalChannelDataProducer_7(ptr, out.ptr))
        out.value?.let { windows.system.power.thermal.IMapView_PowerThermalChannelId_PowerThermalChannelConfiguration(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPowerThermalChannelDataProducer_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPowerThermalChannelDataProducer_10(ptr))
        Unit
    }
    val backEndStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPowerThermalChannelDataProducer_12(ptr, out.ptr))
        out.value
    }
    fun onBackEndStatusChanged(handler: (windows.system.power.thermal.PowerThermalChannelDataProducer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x790afc3fu, 0x625eu, 0x52acu, 0x8769fbb5b0ba7386uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.power.thermal.PowerThermalChannelDataProducer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20048(query(this@PowerThermalChannelDataProducer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa935f244u, 0x1a7du, 0x55d5u, 0x9c698adc1cd1d993uL)
    }
}

class PowerThermalChannelDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b643e0u, 0x6ab6u, 0x5683u, 0xa8fc5ed65ee20dc5uL)
    }
}

private fun abiIPowerThermalChannelDiagnosticsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerThermalChannelDiagnostics(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x628fd5c4u, 0x49b7u, 0x508fu, 0xad9f2309b1168aaduL)
        val current: windows.system.power.thermal.PowerThermalChannelDiagnostics? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPowerThermalChannelDiagnosticsStatics_6(factory("Windows.System.Power.Thermal.PowerThermalChannelDiagnostics", guidOf(0xa86ec393u, 0xb684u, 0x5633u, 0xa6cadfa1c7eecf87uL)), out.ptr))
            out.value?.let { windows.system.power.thermal.PowerThermalChannelDiagnostics(it) }
        }
    
    }
}

class PowerThermalChannelFinder(ptr: COpaquePointer) : Inspectable(ptr) {
}

