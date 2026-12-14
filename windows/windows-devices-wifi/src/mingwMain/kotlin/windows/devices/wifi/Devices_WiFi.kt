@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.wifi

import kotlinx.cinterop.*
import windows.runtime.*

object WiFiAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

private fun abiIWiFiAdapter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAdapter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAdapter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WiFiConnectionResult: CValue<GUID> get() = guidOf(0xffa41f49u, 0x4c30u, 0x50d3u, 0x9549e4f055b417b4uL)

private fun abiIWiFiAdapter_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiFiAdapter_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWiFiAdapter_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWiFiAdapter_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_WiFiWpsConfigurationResult: CValue<GUID> get() = guidOf(0x4b721d74u, 0x289u, 0x583cu, 0xa81df3be03ea596duL)

private fun abiIWiFiAdapter2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiFiAdapter2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4, address(a5))

val IID_IAsyncOperation_IVectorView_WiFiAdapter: CValue<GUID> get() = guidOf(0x3140802bu, 0x987cu, 0x5c56u, 0xa43090fbc1898ddauL)

private fun abiIWiFiAdapterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_8812(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8813(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WiFiAdapter(ptr: COpaquePointer) : ComVector<windows.devices.wifi.WiFiAdapter?>(ptr) {
    override operator fun get(index: UInt): windows.devices.wifi.WiFiAdapter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8812(ptr, index, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiAdapter(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8813(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x670a3c41u, 0xecc8u, 0x55c2u, 0x84d451864496a328uL)
    }
}

private fun abiIWiFiAdapterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WiFiAdapter: CValue<GUID> get() = guidOf(0x1dcf739du, 0x10b7u, 0x59e9u, 0xab478b0277e20193uL)

private fun abiIWiFiAdapterStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_WiFiAccessStatus: CValue<GUID> get() = guidOf(0xf8c75a3au, 0x739au, 0x57aau, 0x986d1f7604d7e386uL)

private fun abiIWiFiAdapterStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiAdapter(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAdapter: windows.networking.connectivity.NetworkAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiAdapter_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkAdapter(it) }
    }
    suspend fun scanAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val networkReport: windows.devices.wifi.WiFiNetworkReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiAdapter_8(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiNetworkReport(it) }
    }
    fun onAvailableNetworksChanged(handler: (windows.devices.wifi.WiFiAdapter?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xf6c02d1bu, 0x43e8u, 0x5fc8u, 0x8e8eee7b8094b683uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.wifi.WiFiAdapter(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun connectAsync(availableNetwork: windows.devices.wifi.WiFiAvailableNetwork?, reconnectionKind: Int): windows.devices.wifi.WiFiConnectionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter_11(ptr, availableNetwork?.ptr, reconnectionKind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf380eb8du, 0x1e52u, 0x5350u, 0xa288861c963a84f0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiConnectionResult(it) }
            }
        }
    }
    suspend fun connectAsync(availableNetwork: windows.devices.wifi.WiFiAvailableNetwork?, reconnectionKind: Int, passwordCredential: windows.security.credentials.PasswordCredential?): windows.devices.wifi.WiFiConnectionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter_12(ptr, availableNetwork?.ptr, reconnectionKind, passwordCredential?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf380eb8du, 0x1e52u, 0x5350u, 0xa288861c963a84f0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiConnectionResult(it) }
            }
        }
    }
    suspend fun connectAsync(availableNetwork: windows.devices.wifi.WiFiAvailableNetwork?, reconnectionKind: Int, passwordCredential: windows.security.credentials.PasswordCredential?, ssid: String): windows.devices.wifi.WiFiConnectionResult? {
        val operation = memScoped {
            val h3 = hstringOf(ssid)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter_13(ptr, availableNetwork?.ptr, reconnectionKind, passwordCredential?.ptr, h3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf380eb8du, 0x1e52u, 0x5350u, 0xa288861c963a84f0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiConnectionResult(it) }
            }
        }
    }
    fun disconnect(): Unit = memScoped {
        checkHresult(abiIWiFiAdapter_14(ptr))
        Unit
    }
    suspend fun getWpsConfigurationAsync(availableNetwork: windows.devices.wifi.WiFiAvailableNetwork?): windows.devices.wifi.WiFiWpsConfigurationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter2_6(query(this@WiFiAdapter.ptr, guidOf(0x5bc4501du, 0x81e4u, 0x453du, 0x94301fcafbadd6b6uL)), availableNetwork?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x33fa345bu, 0x28cdu, 0x58a8u, 0xbcfcbe4cfd108e91uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiWpsConfigurationResult(it) }
            }
        }
    }
    suspend fun connectAsync(availableNetwork: windows.devices.wifi.WiFiAvailableNetwork?, reconnectionKind: Int, passwordCredential: windows.security.credentials.PasswordCredential?, ssid: String, connectionMethod: Int): windows.devices.wifi.WiFiConnectionResult? {
        val operation = memScoped {
            val h3 = hstringOf(ssid)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapter2_7(query(this@WiFiAdapter.ptr, guidOf(0x5bc4501du, 0x81e4u, 0x453du, 0x94301fcafbadd6b6uL)), availableNetwork?.ptr, reconnectionKind, passwordCredential?.ptr, h3, connectionMethod, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf380eb8du, 0x1e52u, 0x5350u, 0xa288861c963a84f0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiConnectionResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6c4e423u, 0x3d75u, 0x43a4u, 0xb9de11e26b72d9b0uL)
        suspend fun findAllAdaptersAsync(): windows.devices.wifi.IVectorView_WiFiAdapter? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiAdapterStatics_6(factory("Windows.Devices.WiFi.WiFiAdapter", guidOf(0xda25fdddu, 0xd24cu, 0x43e3u, 0xaabdc4659f730f99uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x92902a07u, 0x2f18u, 0x56e9u, 0x87fb24fe19f70688uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.wifi.IVectorView_WiFiAdapter(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiAdapterStatics_7(factory("Windows.Devices.WiFi.WiFiAdapter", guidOf(0xda25fdddu, 0xd24cu, 0x43e3u, 0xaabdc4659f730f99uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.wifi.WiFiAdapter? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiAdapterStatics_8(factory("Windows.Devices.WiFi.WiFiAdapter", guidOf(0xda25fdddu, 0xd24cu, 0x43e3u, 0xaabdc4659f730f99uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x35362f75u, 0x6aaeu, 0x560du, 0xb3d03fae9c7260a8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.wifi.WiFiAdapter(it) }
                }
            }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWiFiAdapterStatics_9(factory("Windows.Devices.WiFi.WiFiAdapter", guidOf(0xda25fdddu, 0xd24cu, 0x43e3u, 0xaabdc4659f730f99uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x65e889cau, 0xf6c9u, 0x5c75u, 0xbef905ab88a49a54uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIWiFiAvailableNetwork_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiAvailableNetwork_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiAvailableNetwork(ptr: COpaquePointer) : Inspectable(ptr) {
    val uptime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWiFiAvailableNetwork_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val ssid: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiAvailableNetwork_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val bssid: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiAvailableNetwork_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val channelCenterFrequencyInKilohertz: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiAvailableNetwork_9(ptr, out.ptr))
        out.value
    }
    val networkRssiInDecibelMilliwatts: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIWiFiAvailableNetwork_10(ptr, out.ptr))
        out.value
    }
    val signalBars: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiAvailableNetwork_11(ptr, out.ptr))
        out.value
    }
    val networkKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiAvailableNetwork_12(ptr, out.ptr))
        out.value
    }
    val phyKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiAvailableNetwork_13(ptr, out.ptr))
        out.value
    }
    val securitySettings: windows.networking.connectivity.NetworkSecuritySettings? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiAvailableNetwork_14(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkSecuritySettings(it) }
    }
    val beaconInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWiFiAvailableNetwork_15(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val isWiFiDirect: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiAvailableNetwork_16(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26e96246u, 0x183eu, 0x4704u, 0x982671b4a2f0f668uL)
    }
}

object WiFiConnectionMethod {
    const val Default: Int = 0
    const val WpsPin: Int = 1
    const val WpsPushButton: Int = 2
}

private fun abiIWiFiConnectionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiConnectionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiConnectionResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x143bdfd9u, 0xc37du, 0x40beu, 0xa5c8857bce85a931uL)
    }
}

object WiFiConnectionStatus {
    const val UnspecifiedFailure: Int = 0
    const val Success: Int = 1
    const val AccessRevoked: Int = 2
    const val InvalidCredential: Int = 3
    const val NetworkNotAvailable: Int = 4
    const val Timeout: Int = 5
    const val UnsupportedAuthenticationProtocol: Int = 6
}

object WiFiNetworkKind {
    const val Any: Int = 0
    const val Infrastructure: Int = 1
    const val Adhoc: Int = 2
}

private fun abiIWiFiNetworkReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WiFiAvailableNetwork: CValue<GUID> get() = guidOf(0x7c65d286u, 0x7285u, 0x5d63u, 0xbdea5ef951bdf618uL)

class IVectorView_WiFiAvailableNetwork(ptr: COpaquePointer) : ComVector<windows.devices.wifi.WiFiAvailableNetwork?>(ptr) {
    override operator fun get(index: UInt): windows.devices.wifi.WiFiAvailableNetwork? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8812(ptr, index, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiAvailableNetwork(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8813(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c65d286u, 0x7285u, 0x5d63u, 0xbdea5ef951bdf618uL)
    }
}

private fun abiIWiFiNetworkReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiNetworkReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWiFiNetworkReport_6(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val availableNetworks: windows.devices.wifi.IVectorView_WiFiAvailableNetwork? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiNetworkReport_7(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.IVectorView_WiFiAvailableNetwork(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9524ded2u, 0x5911u, 0x445eu, 0x8194be4f1a704895uL)
    }
}

object WiFiOnDemandHotspotAvailability {
    const val Available: Int = 0
    const val Unavailable: Int = 1
}

object WiFiOnDemandHotspotCellularBars {
    const val ZeroBars: Int = 0
    const val OneBar: Int = 1
    const val TwoBars: Int = 2
    const val ThreeBars: Int = 3
    const val FourBars: Int = 4
    const val FiveBars: Int = 5
}

object WiFiOnDemandHotspotConnectStatus {
    const val UnspecifiedFailure: Int = 0
    const val Success: Int = 1
    const val AppTimedOut: Int = 2
    const val InvalidCredential: Int = 3
    const val NetworkNotAvailable: Int = 4
    const val UnsupportedAuthenticationProtocol: Int = 5
    const val BluetoothConnectFailed: Int = 6
    const val BluetoothTransmissionError: Int = 7
    const val OperationCanceledByUser: Int = 8
    const val EntitlementCheckFailed: Int = 9
    const val NoCellularSignal: Int = 10
    const val CellularDataTurnedOff: Int = 11
    const val WlanConnectFailed: Int = 12
    const val WlanNotVisible: Int = 13
    const val AccessPointCannotConnect: Int = 14
    const val CellularConnectTimedOut: Int = 15
    const val RoamingNotAllowed: Int = 16
    const val PairingRequired: Int = 17
    const val DataLimitReached: Int = 18
}

private fun abiIWiFiOnDemandHotspotConnectTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotConnectTriggerDetails_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_WiFiOnDemandHotspotConnectionResult: CValue<GUID> get() = guidOf(0x81ec4b01u, 0x3e45u, 0x5a39u, 0xbaec0bda4ab1e3aeuL)

private fun abiIWiFiOnDemandHotspotConnectTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotConnectTriggerDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiOnDemandHotspotConnectTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedNetwork: windows.devices.wifi.WiFiOnDemandHotspotNetwork? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotConnectTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiOnDemandHotspotNetwork(it) }
    }
    fun reportError(status: Int): Unit = memScoped {
        checkHresult(abiIWiFiOnDemandHotspotConnectTriggerDetails_7(ptr, status))
        Unit
    }
    suspend fun connectAsync(): windows.devices.wifi.WiFiOnDemandHotspotConnectionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWiFiOnDemandHotspotConnectTriggerDetails_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x60e43845u, 0xd589u, 0x5456u, 0xbdbaf0cd24a5237euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.wifi.WiFiOnDemandHotspotConnectionResult(it) }
            }
        }
    }
    fun connect(): windows.devices.wifi.WiFiOnDemandHotspotConnectionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotConnectTriggerDetails_9(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiOnDemandHotspotConnectionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa268eb58u, 0x68f5u, 0x59cfu, 0x8d3835bf44b097efuL)
    }
}

private fun abiIWiFiOnDemandHotspotConnectionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiOnDemandHotspotConnectionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiOnDemandHotspotConnectionResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x911794a1u, 0x6c82u, 0x5de3u, 0x8a4af9ff22a4957auL)
    }
}

private fun abiIWiFiOnDemandHotspotNetwork_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiOnDemandHotspotNetwork(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getProperties(): windows.devices.wifi.WiFiOnDemandHotspotNetworkProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetwork_6(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.WiFiOnDemandHotspotNetworkProperties(it) }
    }
    fun updateProperties(newProperties: windows.devices.wifi.WiFiOnDemandHotspotNetworkProperties?): Unit = memScoped {
        checkHresult(abiIWiFiOnDemandHotspotNetwork_7(ptr, newProperties?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18dc7115u, 0xa04eu, 0x507cu, 0xbbafb78369d29fa7uL)
    }
}

private fun abiIWiFiOnDemandHotspotNetworkProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_8842(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_8842(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIWiFiOnDemandHotspotNetworkProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_WiFiOnDemandHotspotCellularBars: CValue<GUID> get() = guidOf(0xd5cc7e52u, 0x2520u, 0x5460u, 0x84e68258c83d0c68uL)

class IReference_WiFiOnDemandHotspotCellularBars(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_8842(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5cc7e52u, 0x2520u, 0x5460u, 0x84e68258c83d0c68uL)
    }
}

private fun abiIWiFiOnDemandHotspotNetworkProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiFiOnDemandHotspotNetworkProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiFiOnDemandHotspotNetworkProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiOnDemandHotspotNetworkProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_7(ptr, h0))
        }
    var availability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_9(ptr, value))
        }
    var remainingBatteryPercent: windows.devices.wifi.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_10(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_11(ptr, q0))
        }
    var cellularBars: windows.devices.wifi.IReference_WiFiOnDemandHotspotCellularBars?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_12(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.IReference_WiFiOnDemandHotspotCellularBars(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xd5cc7e52u, 0x2520u, 0x5460u, 0x84e68258c83d0c68uL)) }
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_13(ptr, q0))
        }
    var isMetered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var ssid: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_17(ptr, h0))
        }
    var password: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_18(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWiFiOnDemandHotspotNetworkProperties_19(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc810a1f2u, 0xc81du, 0x5852u, 0xbe50e4bd4d81e98duL)
    }
}

object WiFiPhyKind {
    const val Unknown: Int = 0
    const val Fhss: Int = 1
    const val Dsss: Int = 2
    const val IRBaseband: Int = 3
    const val Ofdm: Int = 4
    const val Hrdsss: Int = 5
    const val Erp: Int = 6
    const val HT: Int = 7
    const val Vht: Int = 8
    const val Dmg: Int = 9
    const val HE: Int = 10
    const val Eht: Int = 11
}

object WiFiReconnectionKind {
    const val Automatic: Int = 0
    const val Manual: Int = 1
}

private fun abiIWiFiWpsConfigurationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WiFiWpsKind: CValue<GUID> get() = guidOf(0xaae7e5e5u, 0x27f0u, 0x5b28u, 0x8c589039356d3dc7uL)

class IVectorView_WiFiWpsKind(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8812(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8813(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaae7e5e5u, 0x27f0u, 0x5b28u, 0x8c589039356d3dc7uL)
    }
}

private fun abiIWiFiWpsConfigurationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WiFiWpsConfigurationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWiFiWpsConfigurationResult_6(ptr, out.ptr))
        out.value
    }
    val supportedWpsKinds: windows.devices.wifi.IVectorView_WiFiWpsKind? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWiFiWpsConfigurationResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.wifi.IVectorView_WiFiWpsKind(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67b49871u, 0x17eeu, 0x42d1u, 0xb14f5a11f1226fb5uL)
    }
}

object WiFiWpsConfigurationStatus {
    const val UnspecifiedFailure: Int = 0
    const val Success: Int = 1
    const val Timeout: Int = 2
}

object WiFiWpsKind {
    const val Unknown: Int = 0
    const val Pin: Int = 1
    const val PushButton: Int = 2
    const val Nfc: Int = 3
    const val Ethernet: Int = 4
    const val Usb: Int = 5
}

