@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.wifidirect

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVector_WiFiDirectInformationElement: CValue<GUID> get() = guidOf(0xb8c55492u, 0xe4deu, 0x5ba7u, 0x8476d3bab557cdd6uL)

private fun abiIVector_1_6_8855(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_8856(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WiFiDirectInformationElement: CValue<GUID> get() = guidOf(0x6dcffadbu, 0x4c5u, 0x535eu, 0xadd41389b3be6ecauL)

private fun abiIVectorView_1_6_8857(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8858(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WiFiDirectInformationElement(ptr: COpaquePointer) : ComVector<windows.devices.wifidirect.WiFiDirectInformationElement?>(ptr) {
    override operator fun get(index: UInt): windows.devices.wifidirect.WiFiDirectInformationElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8857(ptr, index, out.ptr))
        out.value?.let { windows.devices.wifidirect.WiFiDirectInformationElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8858(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dcffadbu, 0x4c5u, 0x535eu, 0xadd41389b3be6ecauL)
    }
}

private fun abiIVector_1_8_8859(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_8860(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_8861(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_8862(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_8863(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_8864(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_8865(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_WiFiDirectInformationElement(ptr: COpaquePointer) : ComVector<windows.devices.wifidirect.WiFiDirectInformationElement?>(ptr) {
    override operator fun get(index: UInt): windows.devices.wifidirect.WiFiDirectInformationElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_8855(ptr, index, out.ptr))
        out.value?.let { windows.devices.wifidirect.WiFiDirectInformationElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8856(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.wifidirect.IVectorView_WiFiDirectInformationElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8859(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.IVectorView_WiFiDirectInformationElement(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.wifidirect.WiFiDirectInformationElement?): Unit = memScoped {
        checkHresult(abiIVector_1_10_8860(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.wifidirect.WiFiDirectInformationElement?): Unit = memScoped {
        checkHresult(abiIVector_1_11_8861(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8862(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.wifidirect.WiFiDirectInformationElement?): Unit = memScoped {
        checkHresult(abiIVector_1_13_8863(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8864(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8865(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8c55492u, 0xe4deu, 0x5ba7u, 0x8476d3bab557cdd6uL)
    }
}

private fun abiIWiFiDirectAdvertisement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisement_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiFiDirectAdvertisement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisement_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectAdvertisement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_WiFiDirectConfigurationMethod: CValue<GUID> get() = guidOf(0x9b498bc0u, 0xb474u, 0x5587u, 0xb65ce600965f8fd0uL)

val IID_IVectorView_WiFiDirectConfigurationMethod: CValue<GUID> get() = guidOf(0x61a32670u, 0x4d3u, 0x551du, 0xad66bd04e9ef5c78uL)

class IVectorView_WiFiDirectConfigurationMethod(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8857(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8858(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61a32670u, 0x4d3u, 0x551du, 0xad66bd04e9ef5c78uL)
    }
}

private fun abiIVector_1_10_8873(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_8874(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_8875(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_WiFiDirectConfigurationMethod(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_8855(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8856(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.wifidirect.IVectorView_WiFiDirectConfigurationMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8859(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.IVectorView_WiFiDirectConfigurationMethod(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_8873(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_8874(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8862(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_8875(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8864(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8865(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b498bc0u, 0xb474u, 0x5587u, 0xb65ce600965f8fd0uL)
    }
}

private fun abiIWiFiDirectAdvertisement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectAdvertisement(ptr: COpaquePointer) : Inspectable(ptr) {
    var informationElements: windows.devices.wifidirect.IVector_WiFiDirectInformationElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectAdvertisement_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.IVector_WiFiDirectInformationElement(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb8c55492u, 0xe4deu, 0x5ba7u, 0x8476d3bab557cdd6uL)) }
            checkHresult(abiIWiFiDirectAdvertisement_7(ptr, q0))
        }
    var listenStateDiscoverability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectAdvertisement_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectAdvertisement_9(ptr, value))
        }
    var isAutonomousGroupOwnerEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectAdvertisement_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectAdvertisement_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    val legacySettings: windows.devices.wifidirect.WiFiDirectLegacySettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectAdvertisement_12(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.WiFiDirectLegacySettings(it) }
    }
    val supportedConfigurationMethods: windows.devices.wifidirect.IVector_WiFiDirectConfigurationMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectAdvertisement2_6(query(this@WiFiDirectAdvertisement.ptr, guidOf(0xb759aa46u, 0xd816u, 0x491bu, 0x917ab40d7dc403a2uL)), out.ptr))
        out.value?.let { windows.devices.wifidirect.IVector_WiFiDirectConfigurationMethod(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab511a2du, 0x2a06u, 0x49a1u, 0xa58461435c7905a6uL)
    }
}

object WiFiDirectAdvertisementListenStateDiscoverability {
    const val None: Int = 0
    const val Normal: Int = 1
    const val Intensive: Int = 2
}

private fun abiIWiFiDirectAdvertisementPublisher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisementPublisher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisementPublisher_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiFiDirectAdvertisementPublisher_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WiFiDirectAdvertisementPublisher(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.WiFiDirect.WiFiDirectAdvertisementPublisher"))
    val advertisement: windows.devices.wifidirect.WiFiDirectAdvertisement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectAdvertisementPublisher_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.WiFiDirectAdvertisement(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectAdvertisementPublisher_7(ptr, out.ptr))
        out.value
    }
    fun onStatusChanged(handler: (windows.devices.wifidirect.WiFiDirectAdvertisementPublisher?, windows.devices.wifidirect.WiFiDirectAdvertisementPublisherStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xde73cba7u, 0x370du, 0x550cu, 0xb23a53dd0b4e480duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.WiFiDirectAdvertisementPublisher(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.WiFiDirectAdvertisementPublisherStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIWiFiDirectAdvertisementPublisher_10(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIWiFiDirectAdvertisementPublisher_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb35a2d1au, 0x9b1fu, 0x45d9u, 0x925a694d66df68efuL)
    }
}

object WiFiDirectAdvertisementPublisherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val Stopped: Int = 2
    const val Aborted: Int = 3
}

private fun abiIWiFiDirectAdvertisementPublisherStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectAdvertisementPublisherStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectAdvertisementPublisherStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectAdvertisementPublisherStatusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectAdvertisementPublisherStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaafde53cu, 0x5481u, 0x46e6u, 0x90dd32116518f192uL)
    }
}

object WiFiDirectConfigurationMethod {
    const val ProvidePin: Int = 0
    const val DisplayPin: Int = 1
    const val PushButton: Int = 2
}

class WiFiDirectConnectionListener(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.WiFiDirect.WiFiDirectConnectionListener"))
    fun onConnectionRequested(handler: (windows.devices.wifidirect.WiFiDirectConnectionListener?, windows.devices.wifidirect.WiFiDirectConnectionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd04b0403u, 0x1fe2u, 0x532fu, 0x8e474823a14e624fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.WiFiDirectConnectionListener(it) }
            val p1 = lent(a1) { windows.devices.wifidirect.WiFiDirectConnectionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x699c1b0du, 0x8d13u, 0x4ee9u, 0xb9ec9c72f8251f7duL)
    }
}

private fun abiIWiFiDirectConnectionParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectConnectionParameters_7(self: COpaquePointer?, a0: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectConnectionParameters2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectConnectionParameters2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectConnectionParameters2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiFiDirectConnectionParametersStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class WiFiDirectConnectionParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.WiFiDirect.WiFiDirectConnectionParameters"))
    var groupOwnerIntent: Short
        get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiIWiFiDirectConnectionParameters_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectConnectionParameters_7(ptr, value))
        }
    val preferenceOrderedConfigurationMethods: windows.devices.wifidirect.IVector_WiFiDirectConfigurationMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectConnectionParameters2_6(query(this@WiFiDirectConnectionParameters.ptr, guidOf(0xab3b0fbeu, 0xaa82u, 0x44b4u, 0x88c8e3056b89801duL)), out.ptr))
        out.value?.let { windows.devices.wifidirect.IVector_WiFiDirectConfigurationMethod(it) }
    }
    var preferredPairingProcedure: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectConnectionParameters2_7(query(this@WiFiDirectConnectionParameters.ptr, guidOf(0xab3b0fbeu, 0xaa82u, 0x44b4u, 0x88c8e3056b89801duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectConnectionParameters2_8(query(this@WiFiDirectConnectionParameters.ptr, guidOf(0xab3b0fbeu, 0xaa82u, 0x44b4u, 0x88c8e3056b89801duL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2e55405u, 0x5702u, 0x4b16u, 0xa02cbbcd21ef6098uL)
        fun getDevicePairingKinds(configurationMethod: Int): UInt = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIWiFiDirectConnectionParametersStatics_6(factory("Windows.Devices.WiFiDirect.WiFiDirectConnectionParameters", guidOf(0x598af493u, 0x7642u, 0x456fu, 0xb9d8e8a9eb1f401auL)), configurationMethod, out.ptr))
            out.value
        }
    
    }
}

private fun abiIWiFiDirectConnectionRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_8890(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class WiFiDirectConnectionRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceInformation: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectConnectionRequest_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8890(query(this@WiFiDirectConnectionRequest.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8eb99605u, 0x914fu, 0x49c3u, 0xa614d18dc5b19b43uL)
    }
}

private fun abiIWiFiDirectConnectionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectConnectionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getConnectionRequest(): windows.devices.wifidirect.WiFiDirectConnectionRequest? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectConnectionRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.WiFiDirectConnectionRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf99d20beu, 0xd38du, 0x484fu, 0x8215e7b65abf244cuL)
    }
}

object WiFiDirectConnectionStatus {
    const val Disconnected: Int = 0
    const val Connected: Int = 1
}

private fun abiIWiFiDirectDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_EndpointPair: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)

class IVectorView_EndpointPair(ptr: COpaquePointer) : ComVector<windows.networking.EndpointPair?>(ptr) {
    override operator fun get(index: UInt): windows.networking.EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8857(ptr, index, out.ptr))
        out.value?.let { windows.networking.EndpointPair(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8858(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8780a851u, 0x6d48u, 0x5006u, 0x928881f3d7045a96uL)
    }
}

private fun abiIWiFiDirectDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectDeviceStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_WiFiDirectDevice: CValue<GUID> get() = guidOf(0xdad01b61u, 0xa82du, 0x566cu, 0xba82224c11500669uL)

private fun abiIWiFiDirectDeviceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWiFiDirectDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WiFiDirectDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiDirectDevice_6(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectDevice_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun onConnectionStatusChanged(handler: (windows.devices.wifidirect.WiFiDirectDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x9208929au, 0x2a3cu, 0x50adu, 0xaa08a0a986edbabeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifidirect.WiFiDirectDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getConnectionEndpointPairs(): windows.devices.wifidirect.IVectorView_EndpointPair? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectDevice_10(ptr, out.ptr))
        out.value?.let { windows.devices.wifidirect.IVectorView_EndpointPair(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8890(query(this@WiFiDirectDevice.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72deaaa8u, 0x72ebu, 0x4daeu, 0x8a288513355d2777uL)
        fun getDeviceSelector(type: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectDeviceStatics2_6(factory("Windows.Devices.WiFiDirect.WiFiDirectDevice", guidOf(0x1a953e49u, 0xb103u, 0x437eu, 0x9226ab67971342f9uL)), type, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String, connectionParameters: windows.devices.wifidirect.WiFiDirectConnectionParameters?): windows.devices.wifidirect.WiFiDirectDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiDirectDeviceStatics2_7(factory("Windows.Devices.WiFiDirect.WiFiDirectDevice", guidOf(0x1a953e49u, 0xb103u, 0x437eu, 0x9226ab67971342f9uL)), h0, connectionParameters?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd34abe17u, 0xfb19u, 0x57beu, 0xbc410eb83dea151cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.wifidirect.WiFiDirectDevice(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectDeviceStatics_6(factory("Windows.Devices.WiFiDirect.WiFiDirectDevice", guidOf(0xe86cb57cu, 0x3aacu, 0x4851u, 0xa792482aaf931b04uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.wifidirect.WiFiDirectDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiDirectDeviceStatics_7(factory("Windows.Devices.WiFiDirect.WiFiDirectDevice", guidOf(0xe86cb57cu, 0x3aacu, 0x4851u, 0xa792482aaf931b04uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd34abe17u, 0xfb19u, 0x57beu, 0xbc410eb83dea151cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.wifidirect.WiFiDirectDevice(it) }
                }
            }
        }
    
    }
}

object WiFiDirectDeviceSelectorType {
    const val DeviceInterface: Int = 0
    const val AssociationEndpoint: Int = 1
}

object WiFiDirectError {
    const val Success: Int = 0
    const val RadioNotAvailable: Int = 1
    const val ResourceInUse: Int = 2
}

private fun abiIWiFiDirectInformationElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectInformationElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectInformationElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectInformationElement_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectInformationElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectInformationElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectInformationElementStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiDirectInformationElementStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WiFiDirectInformationElement(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.WiFiDirect.WiFiDirectInformationElement"))
    var oui: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectInformationElement_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIWiFiDirectInformationElement_7(ptr, q0))
        }
    var ouiType: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectInformationElement_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectInformationElement_9(ptr, value))
        }
    var value: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectInformationElement_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIWiFiDirectInformationElement_11(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaffb72d6u, 0x76bbu, 0x497eu, 0xac8bdc72838bc309uL)
        fun createFromBuffer(buffer: Inspectable?): windows.devices.wifidirect.IVector_WiFiDirectInformationElement? = memScoped {
            val q0 = buffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectInformationElementStatics_6(factory("Windows.Devices.WiFiDirect.WiFiDirectInformationElement", guidOf(0xdbd02f16u, 0x11a5u, 0x4e60u, 0x8caa34772148378auL)), q0, out.ptr))
            out.value?.let { windows.devices.wifidirect.IVector_WiFiDirectInformationElement(it) }
        }
    
        fun createFromDeviceInformation(deviceInformation: windows.devices.enumeration.DeviceInformation?): windows.devices.wifidirect.IVector_WiFiDirectInformationElement? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiDirectInformationElementStatics_7(factory("Windows.Devices.WiFiDirect.WiFiDirectInformationElement", guidOf(0xdbd02f16u, 0x11a5u, 0x4e60u, 0x8caa34772148378auL)), deviceInformation?.ptr, out.ptr))
            out.value?.let { windows.devices.wifidirect.IVector_WiFiDirectInformationElement(it) }
        }
    
    }
}

private fun abiIWiFiDirectLegacySettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectLegacySettings_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiDirectLegacySettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectLegacySettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectLegacySettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiDirectLegacySettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiDirectLegacySettings(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiDirectLegacySettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectLegacySettings_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var ssid: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectLegacySettings_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWiFiDirectLegacySettings_9(ptr, h0))
        }
    var passphrase: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiDirectLegacySettings_10(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiDirectLegacySettings_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa64fdbbau, 0xf2fdu, 0x4567u, 0xa91bf5c2f5321057uL)
    }
}

object WiFiDirectPairingProcedure {
    const val GroupOwnerNegotiation: Int = 0
    const val Invitation: Int = 1
}

