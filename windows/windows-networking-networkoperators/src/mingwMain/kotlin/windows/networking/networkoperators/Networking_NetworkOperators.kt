@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.networkoperators

import kotlinx.cinterop.*
import windows.runtime.*

object DataClasses {
    const val None: Int = 0
    const val Gprs: Int = 1
    const val Edge: Int = 2
    const val Umts: Int = 4
    const val Hsdpa: Int = 8
    const val Hsupa: Int = 16
    const val LteAdvanced: Int = 32
    const val NewRadioNonStandalone: Int = 64
    const val NewRadioStandalone: Int = 128
    const val Cdma1xRtt: Int = 65536
    const val Cdma1xEvdo: Int = 131072
    const val Cdma1xEvdoRevA: Int = 262144
    const val Cdma1xEvdv: Int = 524288
    const val Cdma3xRtt: Int = 1048576
    const val Cdma1xEvdoRevB: Int = 2097152
    const val CdmaUmb: Int = 4194304
    const val Custom: Int = -2147483648
}

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

private fun abiIReference_1_6_15741(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_15741(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIESim_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ESimProfile: CValue<GUID> get() = guidOf(0xc776f3a9u, 0x6e7fu, 0x5144u, 0x89f78f5ec1165ba4uL)

private fun abiIVectorView_1_6_15748(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15749(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ESimProfile(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.ESimProfile?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.ESimProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc776f3a9u, 0x6e7fu, 0x5144u, 0x89f78f5ec1165ba4uL)
    }
}

private fun abiIESim_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ESimOperationResult: CValue<GUID> get() = guidOf(0xdd15e279u, 0x1276u, 0x588bu, 0xb9f011b97f270452uL)

private fun abiIESim_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ESimDownloadProfileMetadataResult: CValue<GUID> get() = guidOf(0x5efd6396u, 0x4690u, 0x5e52u, 0x827c1b525d23d898uL)

private fun abiIESim_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIESim_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ESimDiscoverResult: CValue<GUID> get() = guidOf(0x84054849u, 0x4b50u, 0x5635u, 0xbcc976273a3c5007uL)

private fun abiIESim2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESim2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIESim3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESim(ptr: COpaquePointer) : Inspectable(ptr) {
    val availableMemoryInBytes: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val eid: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firmwareVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mobileBroadbandModemDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val policy: windows.networking.networkoperators.ESimPolicy? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimPolicy(it) }
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESim_11(ptr, out.ptr))
        out.value
    }
    fun getProfiles(): windows.networking.networkoperators.IVectorView_ESimProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_ESimProfile(it) }
    }
    suspend fun deleteProfileAsync(profileId: String): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(profileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESim_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun downloadProfileMetadataAsync(activationCode: String): windows.networking.networkoperators.ESimDownloadProfileMetadataResult? {
        val operation = memScoped {
            val h0 = hstringOf(activationCode)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESim_14(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x800d3596u, 0xfb0bu, 0x501au, 0xbda6802409c1ea22uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimDownloadProfileMetadataResult(it) }
            }
        }
    }
    suspend fun resetAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESim_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    fun onProfileChanged(handler: (windows.networking.networkoperators.ESim?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x9ca277dbu, 0xfe42u, 0x53b1u, 0xae3b098e51fa6a9buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESim(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun discover(): windows.networking.networkoperators.ESimDiscoverResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim2_6(query(this@ESim.ptr, guidOf(0xbd4fd0a0u, 0xc68fu, 0x56ebu, 0xb99b8f34b8100299uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimDiscoverResult(it) }
    }
    fun discover(serverAddress: String, matchingId: String): windows.networking.networkoperators.ESimDiscoverResult? = memScoped {
        val h0 = hstringOf(serverAddress)
        val h1 = hstringOf(matchingId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim2_7(query(this@ESim.ptr, guidOf(0xbd4fd0a0u, 0xc68fu, 0x56ebu, 0xb99b8f34b8100299uL)), h0, h1, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimDiscoverResult(it) }
    }
    suspend fun discoverAsync(): windows.networking.networkoperators.ESimDiscoverResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESim2_8(query(this@ESim.ptr, guidOf(0xbd4fd0a0u, 0xc68fu, 0x56ebu, 0xb99b8f34b8100299uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe55a979fu, 0x864u, 0x5a1du, 0xba84583dd484b735uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimDiscoverResult(it) }
            }
        }
    }
    suspend fun discoverAsync(serverAddress: String, matchingId: String): windows.networking.networkoperators.ESimDiscoverResult? {
        val operation = memScoped {
            val h0 = hstringOf(serverAddress)
            val h1 = hstringOf(matchingId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESim2_9(query(this@ESim.ptr, guidOf(0xbd4fd0a0u, 0xc68fu, 0x56ebu, 0xb99b8f34b8100299uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe55a979fu, 0x864u, 0x5a1du, 0xba84583dd484b735uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimDiscoverResult(it) }
            }
        }
    }
    val slotIndex: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESim3_6(query(this@ESim.ptr, guidOf(0xfe1edf45u, 0x1b8u, 0x5d31u, 0xb8d3d9cbebb2b831uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f6e6e26u, 0xf123u, 0x437du, 0x8ceddc1d2bc0c3a9uL)
    }
}

private fun abiIESimAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val eSim: windows.networking.networkoperators.ESim? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESim(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38bd0a58u, 0x4d5au, 0x4d08u, 0x8da7e73eff369ddduL)
    }
}

object ESimAuthenticationPreference {
    const val OnEntry: Int = 0
    const val OnAction: Int = 1
    const val Never: Int = 2
}

private fun abiIESimDiscoverEvent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimDiscoverEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimDiscoverEvent(ptr: COpaquePointer) : Inspectable(ptr) {
    val matchingId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDiscoverEvent_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val rspServerAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDiscoverEvent_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe59ac3e3u, 0x39bcu, 0x5f6fu, 0x93210d4a182d261buL)
    }
}

val IID_IVectorView_ESimDiscoverEvent: CValue<GUID> get() = guidOf(0x21277446u, 0xc556u, 0x5fcfu, 0x8d2df2cd061f2603uL)

class IVectorView_ESimDiscoverEvent(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.ESimDiscoverEvent?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.ESimDiscoverEvent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimDiscoverEvent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21277446u, 0xc556u, 0x5fcfu, 0x8d2df2cd061f2603uL)
    }
}

private fun abiIESimDiscoverResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimDiscoverResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimDiscoverResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimDiscoverResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimDiscoverResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val events: windows.networking.networkoperators.IVectorView_ESimDiscoverEvent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDiscoverResult_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_ESimDiscoverEvent(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimDiscoverResult_7(ptr, out.ptr))
        out.value
    }
    val profileMetadata: windows.networking.networkoperators.ESimProfileMetadata? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDiscoverResult_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimProfileMetadata(it) }
    }
    val result: windows.networking.networkoperators.ESimOperationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDiscoverResult_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56b4bb5eu, 0xab2fu, 0x5ac6u, 0xb359dd5a8e237926uL)
    }
}

object ESimDiscoverResultKind {
    const val None: Int = 0
    const val Events: Int = 1
    const val ProfileMetadata: Int = 2
}

private fun abiIESimDownloadProfileMetadataResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimDownloadProfileMetadataResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimDownloadProfileMetadataResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.networking.networkoperators.ESimOperationResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDownloadProfileMetadataResult_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
    }
    val profileMetadata: windows.networking.networkoperators.ESimProfileMetadata? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimDownloadProfileMetadataResult_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimProfileMetadata(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4234d9eu, 0x5ad6u, 0x426du, 0x8d004434f449afecuL)
    }
}

private fun abiIESimManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val serviceInfo: windows.networking.networkoperators.ESimServiceInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimManagerStatics_6(factory("Windows.Networking.NetworkOperators.ESimManager", guidOf(0xbfa2c0cu, 0xdf88u, 0x4631u, 0xbf04c12e281b3962uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.ESimServiceInfo(it) }
        }
    
        fun tryCreateESimWatcher(): windows.networking.networkoperators.ESimWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimManagerStatics_7(factory("Windows.Networking.NetworkOperators.ESimManager", guidOf(0xbfa2c0cu, 0xdf88u, 0x4631u, 0xbf04c12e281b3962uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.ESimWatcher(it) }
        }
    
        fun onServiceInfoChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Networking.NetworkOperators.ESimManager", guidOf(0xbfa2c0cu, 0xdf88u, 0x4631u, 0xbf04c12e281b3962uL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIESimOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimOperationResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa67b63b1u, 0x309bu, 0x4e77u, 0x9e7ecd93f1ddc7b9uL)
    }
}

object ESimOperationStatus {
    const val Success: Int = 0
    const val NotAuthorized: Int = 1
    const val NotFound: Int = 2
    const val PolicyViolation: Int = 3
    const val InsufficientSpaceOnCard: Int = 4
    const val ServerFailure: Int = 5
    const val ServerNotReachable: Int = 6
    const val TimeoutWaitingForUserConsent: Int = 7
    const val IncorrectConfirmationCode: Int = 8
    const val ConfirmationCodeMaxRetriesExceeded: Int = 9
    const val CardRemoved: Int = 10
    const val CardBusy: Int = 11
    const val Other: Int = 12
    const val CardGeneralFailure: Int = 13
    const val ConfirmationCodeMissing: Int = 14
    const val InvalidMatchingId: Int = 15
    const val NoEligibleProfileForThisDevice: Int = 16
    const val OperationAborted: Int = 17
    const val EidMismatch: Int = 18
    const val ProfileNotAvailableForNewBinding: Int = 19
    const val ProfileNotReleasedByOperator: Int = 20
    const val OperationProhibitedByProfileClass: Int = 21
    const val ProfileNotPresent: Int = 22
    const val NoCorrespondingRequest: Int = 23
    const val TimeoutWaitingForResponse: Int = 24
    const val IccidAlreadyExists: Int = 25
    const val ProfileProcessingError: Int = 26
    const val ServerNotTrusted: Int = 27
    const val ProfileDownloadMaxRetriesExceeded: Int = 28
}

private fun abiIESimPolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimPolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    val shouldEnableManagingUi: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimPolicy_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e1b99du, 0xcf7eu, 0x4315u, 0x882b6f1e74b0d38fuL)
    }
}

private fun abiIESimProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfile_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ESimProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    val `class`: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimProfile_6(ptr, out.ptr))
        out.value
    }
    val nickname: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val policy: windows.networking.networkoperators.ESimProfilePolicy? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimProfilePolicy(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerIcon: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfile_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimProfile_13(ptr, out.ptr))
        out.value
    }
    suspend fun disableAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfile_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun enableAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfile_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun setNicknameAsync(newNickname: String): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(newNickname)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfile_16(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee1e7880u, 0x6a9u, 0x4027u, 0xb4f8ddb23d7810e0uL)
    }
}

object ESimProfileClass {
    const val Operational: Int = 0
    const val Test: Int = 1
    const val Provisioning: Int = 2
}

data class ESimProfileInstallProgress(val totalSizeInBytes: Int, val installedSizeInBytes: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = totalSizeInBytes
        fieldAt<IntVar>(memory, 4L).value = installedSizeInBytes
    }

    companion object {
        fun read(memory: COpaquePointer): ESimProfileInstallProgress = ESimProfileInstallProgress(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

private fun abiIESimProfileMetadata_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_ESimOperationResult_ESimProfileInstallProgress: CValue<GUID> get() = guidOf(0xf1130ddfu, 0x680cu, 0x5594u, 0xa2ecabcb0c521143uL)

private fun abiIESimProfileMetadata_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfileMetadata_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIESimProfileMetadata_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimProfileMetadata(ptr: COpaquePointer) : Inspectable(ptr) {
    val isConfirmationCodeRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimProfileMetadata_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val policy: windows.networking.networkoperators.ESimProfilePolicy? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfileMetadata_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESimProfilePolicy(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfileMetadata_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerIcon: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfileMetadata_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfileMetadata_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val providerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimProfileMetadata_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimProfileMetadata_12(ptr, out.ptr))
        out.value
    }
    suspend fun denyInstallAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfileMetadata_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun confirmInstallAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfileMetadata_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x7b5eac5du, 0xdc91u, 0x5071u, 0xa99f256b4fb56362uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun confirmInstallAsync(confirmationCode: String): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(confirmationCode)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfileMetadata_15(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x7b5eac5du, 0xdc91u, 0x5071u, 0xa99f256b4fb56362uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    suspend fun postponeInstallAsync(): windows.networking.networkoperators.ESimOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIESimProfileMetadata_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x15887528u, 0xfa3fu, 0x5ae2u, 0xbd7f1119e62d85b6uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ESimOperationResult(it) }
            }
        }
    }
    fun onStateChanged(handler: (windows.networking.networkoperators.ESimProfileMetadata?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0xf4586725u, 0xea85u, 0x5ac6u, 0x846ea847e0e45a0buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimProfileMetadata(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed25831fu, 0x90dbu, 0x498du, 0xa7b4ebce807d3c23uL)
    }
}

object ESimProfileMetadataState {
    const val Unknown: Int = 0
    const val WaitingForInstall: Int = 1
    const val Downloading: Int = 2
    const val Installing: Int = 3
    const val Expired: Int = 4
    const val RejectingDownload: Int = 5
    const val NoLongerAvailable: Int = 6
    const val DeniedByPolicy: Int = 7
}

private fun abiIESimProfilePolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfilePolicy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimProfilePolicy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimProfilePolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    val canDelete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimProfilePolicy_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canDisable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimProfilePolicy_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isManagedByEnterprise: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimProfilePolicy_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6dd0f1du, 0x9c5cu, 0x46c5u, 0xa289a948999bf062uL)
    }
}

object ESimProfileState {
    const val Unknown: Int = 0
    const val Disabled: Int = 1
    const val Enabled: Int = 2
    const val Deleted: Int = 3
}

private fun abiIESimRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val eSim: windows.networking.networkoperators.ESim? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESim(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdec5277bu, 0x2fd9u, 0x4ed9u, 0x8376d9b5e41278a3uL)
    }
}

private fun abiIESimServiceInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimServiceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimServiceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val authenticationPreference: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimServiceInfo_6(ptr, out.ptr))
        out.value
    }
    val isESimUiEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIESimServiceInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf16aabcfu, 0x7f59u, 0x4a51u, 0x8494bd89d5ff50eeuL)
    }
}

object ESimState {
    const val Unknown: Int = 0
    const val Idle: Int = 1
    const val Removed: Int = 2
    const val Busy: Int = 3
}

private fun abiIESimUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ESimUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val eSim: windows.networking.networkoperators.ESim? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIESimUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.ESim(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c125cecu, 0x508du, 0x4b88u, 0x83cb68bef8168d12uL)
    }
}

private fun abiIESimWatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIESimWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIESimWatcher_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ESimWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIESimWatcher_6(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIESimWatcher_7(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIESimWatcher_8(ptr))
        Unit
    }
    fun onAdded(handler: (windows.networking.networkoperators.ESimWatcher?, windows.networking.networkoperators.ESimAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xf99b94bau, 0xd4d0u, 0x5c43u, 0xb174ffd7e6e5131cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.ESimAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.networking.networkoperators.ESimWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xb52d4068u, 0x1ddau, 0x5baau, 0xb76ba7bc478db5f2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.networking.networkoperators.ESimWatcher?, windows.networking.networkoperators.ESimRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xa8b7e917u, 0x3ac3u, 0x54e1u, 0x9e2621f83c6097d2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.ESimRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.networking.networkoperators.ESimWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xb52d4068u, 0x1ddau, 0x5baau, 0xb76ba7bc478db5f2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.networking.networkoperators.ESimWatcher?, windows.networking.networkoperators.ESimUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0xe93527e9u, 0xea10u, 0x5aa7u, 0xb8aafea866294704uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.ESimWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.ESimUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1f84cebu, 0xa28du, 0x4fbfu, 0x97716e31b81ccf22uL)
    }
}

object ESimWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
}

private fun abiIHotspotAuthenticationContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotAuthenticationContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotAuthenticationContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotAuthenticationContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotAuthenticationContext_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIHotspotAuthenticationContext_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHotspotAuthenticationContext_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHotspotAuthenticationContext_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_HotspotCredentialsAuthenticationResult: CValue<GUID> get() = guidOf(0x522781d8u, 0x29c8u, 0x5d89u, 0x89371d1c2032f0c8uL)

private fun abiIHotspotAuthenticationContext2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

class HotspotAuthenticationContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAdapter: windows.networking.connectivity.NetworkAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotAuthenticationContext_7(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkAdapter(it) }
    }
    val redirectMessageUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotAuthenticationContext_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val redirectMessageXml: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotAuthenticationContext_9(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    val authenticationUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotAuthenticationContext_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun issueCredentials(userName: String, password: String, extraParameters: String, markAsManualConnectOnFailure: Boolean): Unit = memScoped {
        val h0 = hstringOf(userName)
        val h1 = hstringOf(password)
        val h2 = hstringOf(extraParameters)
        checkHresult(abiIHotspotAuthenticationContext_11(ptr, h0, h1, h2, (if (markAsManualConnectOnFailure) 1 else 0).toUByte()))
        Unit
    }
    fun abortAuthentication(markAsManual: Boolean): Unit = memScoped {
        checkHresult(abiIHotspotAuthenticationContext_12(ptr, (if (markAsManual) 1 else 0).toUByte()))
        Unit
    }
    fun skipAuthentication(): Unit = memScoped {
        checkHresult(abiIHotspotAuthenticationContext_13(ptr))
        Unit
    }
    fun triggerAttentionRequired(packageRelativeApplicationId: String, applicationParameters: String): Unit = memScoped {
        val h0 = hstringOf(packageRelativeApplicationId)
        val h1 = hstringOf(applicationParameters)
        checkHresult(abiIHotspotAuthenticationContext_14(ptr, h0, h1))
        Unit
    }
    suspend fun issueCredentialsAsync(userName: String, password: String, extraParameters: String, markAsManualConnectOnFailure: Boolean): windows.networking.networkoperators.HotspotCredentialsAuthenticationResult? {
        val operation = memScoped {
            val h0 = hstringOf(userName)
            val h1 = hstringOf(password)
            val h2 = hstringOf(extraParameters)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHotspotAuthenticationContext2_6(query(this@HotspotAuthenticationContext.ptr, guidOf(0xe756c791u, 0x1004u, 0x4de5u, 0x83c7de61d88831d0uL)), h0, h1, h2, (if (markAsManualConnectOnFailure) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7f254bebu, 0x471fu, 0x5000u, 0x94ce102cc333055fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.HotspotCredentialsAuthenticationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe756c791u, 0x1003u, 0x4de5u, 0x83c7de61d88831d0uL)
    }
}

private fun abiIHotspotAuthenticationEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HotspotAuthenticationEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val eventToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotAuthenticationEventDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe756c791u, 0x1001u, 0x4de5u, 0x83c7de61d88831d0uL)
    }
}

object HotspotAuthenticationResponseCode {
    const val NoError: Int = 0
    const val LoginSucceeded: Int = 50
    const val LoginFailed: Int = 100
    const val RadiusServerError: Int = 102
    const val NetworkAdministratorError: Int = 105
    const val LoginAborted: Int = 151
    const val AccessGatewayInternalError: Int = 255
}

private fun abiIHotspotCredentialsAuthenticationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotCredentialsAuthenticationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotCredentialsAuthenticationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHotspotCredentialsAuthenticationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HotspotCredentialsAuthenticationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasNetworkErrorOccurred: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHotspotCredentialsAuthenticationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val responseCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHotspotCredentialsAuthenticationResult_7(ptr, out.ptr))
        out.value
    }
    val logoffUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotCredentialsAuthenticationResult_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val authenticationReplyXml: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHotspotCredentialsAuthenticationResult_9(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe756c791u, 0x1005u, 0x4de5u, 0x83c7de61d88831d0uL)
    }
}

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIKnownCSimFilePathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownCSimFilePathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownCSimFilePathsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownCSimFilePaths(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val eFSpn: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCSimFilePathsStatics_6(factory("Windows.Networking.NetworkOperators.KnownCSimFilePaths", guidOf(0xb458aeedu, 0x49f1u, 0x4c22u, 0xb07396d511bf9c35uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid1: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCSimFilePathsStatics_7(factory("Windows.Networking.NetworkOperators.KnownCSimFilePaths", guidOf(0xb458aeedu, 0x49f1u, 0x4c22u, 0xb07396d511bf9c35uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid2: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownCSimFilePathsStatics_8(factory("Windows.Networking.NetworkOperators.KnownCSimFilePaths", guidOf(0xb458aeedu, 0x49f1u, 0x4c22u, 0xb07396d511bf9c35uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
    }
}

private fun abiIKnownRuimFilePathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRuimFilePathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRuimFilePathsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownRuimFilePaths(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val eFSpn: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRuimFilePathsStatics_6(factory("Windows.Networking.NetworkOperators.KnownRuimFilePaths", guidOf(0x3883c8b9u, 0xff24u, 0x4571u, 0xa86709f960426e14uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid1: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRuimFilePathsStatics_7(factory("Windows.Networking.NetworkOperators.KnownRuimFilePaths", guidOf(0x3883c8b9u, 0xff24u, 0x4571u, 0xa86709f960426e14uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid2: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRuimFilePathsStatics_8(factory("Windows.Networking.NetworkOperators.KnownRuimFilePaths", guidOf(0x3883c8b9u, 0xff24u, 0x4571u, 0xa86709f960426e14uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
    }
}

private fun abiIKnownSimFilePathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimFilePathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimFilePathsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimFilePathsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownSimFilePaths(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val eFOns: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSimFilePathsStatics_6(factory("Windows.Networking.NetworkOperators.KnownSimFilePaths", guidOf(0x80cd1a63u, 0x37a5u, 0x43d3u, 0x80a3ccd23e8feceeuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val eFSpn: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSimFilePathsStatics_7(factory("Windows.Networking.NetworkOperators.KnownSimFilePaths", guidOf(0x80cd1a63u, 0x37a5u, 0x43d3u, 0x80a3ccd23e8feceeuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid1: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSimFilePathsStatics_8(factory("Windows.Networking.NetworkOperators.KnownSimFilePaths", guidOf(0x80cd1a63u, 0x37a5u, 0x43d3u, 0x80a3ccd23e8feceeuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid2: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSimFilePathsStatics_9(factory("Windows.Networking.NetworkOperators.KnownSimFilePaths", guidOf(0x80cd1a63u, 0x37a5u, 0x43d3u, 0x80a3ccd23e8feceeuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
    }
}

private fun abiIKnownUSimFilePathsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUSimFilePathsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUSimFilePathsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUSimFilePathsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUSimFilePathsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownUSimFilePaths(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val eFSpn: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUSimFilePathsStatics_6(factory("Windows.Networking.NetworkOperators.KnownUSimFilePaths", guidOf(0x7c34e581u, 0x1f1bu, 0x43f4u, 0x95308b092d32d71fuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val eFOpl: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUSimFilePathsStatics_7(factory("Windows.Networking.NetworkOperators.KnownUSimFilePaths", guidOf(0x7c34e581u, 0x1f1bu, 0x43f4u, 0x95308b092d32d71fuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val eFPnn: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUSimFilePathsStatics_8(factory("Windows.Networking.NetworkOperators.KnownUSimFilePaths", guidOf(0x7c34e581u, 0x1f1bu, 0x43f4u, 0x95308b092d32d71fuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid1: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUSimFilePathsStatics_9(factory("Windows.Networking.NetworkOperators.KnownUSimFilePaths", guidOf(0x7c34e581u, 0x1f1bu, 0x43f4u, 0x95308b092d32d71fuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
        val gid2: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUSimFilePathsStatics_10(factory("Windows.Networking.NetworkOperators.KnownUSimFilePaths", guidOf(0x7c34e581u, 0x1f1bu, 0x43f4u, 0x95308b092d32d71fuL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
        }
    
    }
}

private fun abiIMobileBroadbandAccount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccount_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccount_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ConnectionProfile: CValue<GUID> get() = guidOf(0x6db1b492u, 0x3852u, 0x5df8u, 0xa29d6944002f58d4uL)

class IVectorView_ConnectionProfile(ptr: COpaquePointer) : ComVector<windows.networking.connectivity.ConnectionProfile?>(ptr) {
    override operator fun get(index: UInt): windows.networking.connectivity.ConnectionProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.connectivity.ConnectionProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6db1b492u, 0x3852u, 0x5df8u, 0xa29d6944002f58d4uL)
    }
}

private fun abiIMobileBroadbandAccount2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccount3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIMobileBroadbandAccountStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccountStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MobileBroadbandAccount(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceProviderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currentNetwork: windows.networking.networkoperators.MobileBroadbandNetwork? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandNetwork(it) }
    }
    val currentDeviceInformation: windows.networking.networkoperators.MobileBroadbandDeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceInformation(it) }
    }
    fun getConnectionProfiles(): windows.networking.networkoperators.IVectorView_ConnectionProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount2_6(query(this@MobileBroadbandAccount.ptr, guidOf(0x38f52f1cu, 0x1136u, 0x4257u, 0x959fb658a352b6d4uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_ConnectionProfile(it) }
    }
    val accountExperienceUrl: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccount3_6(query(this@MobileBroadbandAccount.ptr, guidOf(0x92a1e21u, 0x9379u, 0x4b9bu, 0xad31d5fee2f748c6uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36c24ccdu, 0xcee2u, 0x43e0u, 0xa603ee86a36d6570uL)
        val availableNetworkAccountIds: windows.networking.networkoperators.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandAccountStatics_6(factory("Windows.Networking.NetworkOperators.MobileBroadbandAccount", guidOf(0xaa7f4d24u, 0xafc1u, 0x4fc8u, 0xae9aa9175310faaduL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.IVectorView_String(it) }
        }
    
        fun createFromNetworkAccountId(networkAccountId: String): windows.networking.networkoperators.MobileBroadbandAccount? = memScoped {
            val h0 = hstringOf(networkAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandAccountStatics_7(factory("Windows.Networking.NetworkOperators.MobileBroadbandAccount", guidOf(0xaa7f4d24u, 0xafc1u, 0x4fc8u, 0xae9aa9175310faaduL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.MobileBroadbandAccount(it) }
        }
    
    }
}

private fun abiIMobileBroadbandAccountEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandAccountEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccountEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3853c880u, 0x77deu, 0x4c04u, 0xbeada123b08c9f59uL)
    }
}

private fun abiIMobileBroadbandAccountUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccountUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccountUpdatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandAccountUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandAccountUpdatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hasDeviceInformationChanged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandAccountUpdatedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasNetworkChanged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandAccountUpdatedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bc31d88u, 0xa6bdu, 0x49e1u, 0x80ab6b91354a57d4uL)
    }
}

private fun abiIMobileBroadbandAccountWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAccountWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMobileBroadbandAccountWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MobileBroadbandAccountWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.NetworkOperators.MobileBroadbandAccountWatcher"))
    fun onAccountAdded(handler: (windows.networking.networkoperators.MobileBroadbandAccountWatcher?, windows.networking.networkoperators.MobileBroadbandAccountEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x423cc41eu, 0xfe8cu, 0x5a7du, 0x9feeaae04ef85700uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandAccountWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandAccountEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccountUpdated(handler: (windows.networking.networkoperators.MobileBroadbandAccountWatcher?, windows.networking.networkoperators.MobileBroadbandAccountUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xe865096u, 0x1ffau, 0x5792u, 0x8d4f8623e3c77f56uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandAccountWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandAccountUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAccountRemoved(handler: (windows.networking.networkoperators.MobileBroadbandAccountWatcher?, windows.networking.networkoperators.MobileBroadbandAccountEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x423cc41eu, 0xfe8cu, 0x5a7du, 0x9feeaae04ef85700uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandAccountWatcher(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandAccountEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.networking.networkoperators.MobileBroadbandAccountWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe4dc9cfcu, 0xf462u, 0x5afdu, 0x856d04ace229d00euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandAccountWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.networking.networkoperators.MobileBroadbandAccountWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xe4dc9cfcu, 0xf462u, 0x5afdu, 0x856d04ace229d00euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandAccountWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandAccountWatcher_16(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandAccountWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandAccountWatcher_18(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bf3335eu, 0x23b5u, 0x449fu, 0x928d5e0d3e04471duL)
    }
}

object MobileBroadbandAccountWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopped: Int = 3
    const val Aborted: Int = 4
}

private fun abiIMobileBroadbandAntennaSar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAntennaSar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandAntennaSarFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class MobileBroadbandAntennaSar(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(antennaIndex: Int, sarBackoffIndex: Int) : this(newMobileBroadbandAntennaSar0(antennaIndex, sarBackoffIndex))
    val antennaIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandAntennaSar_6(ptr, out.ptr))
        out.value
    }
    val sarBackoffIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandAntennaSar_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9af4b7eu, 0xcbf9u, 0x4109u, 0x90be5c06bfd513b6uL)
    }
}

private fun newMobileBroadbandAntennaSar0(antennaIndex: Int, sarBackoffIndex: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMobileBroadbandAntennaSarFactory_6(factory("Windows.Networking.NetworkOperators.MobileBroadbandAntennaSar", guidOf(0xa91e1716u, 0xc04du, 0x4a21u, 0x86981459dc672c6euL)), antennaIndex, sarBackoffIndex, out.ptr))
    out.value!!
}

private fun abiIMobileBroadbandCellCdma_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellCdma_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_15741(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIMobileBroadbandCellCdma_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellCdma_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15741(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIMobileBroadbandCellCdma_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellCdma_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellCdma_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellCdma_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellCdma(ptr: COpaquePointer) : Inspectable(ptr) {
    val baseStationId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val baseStationPNCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val baseStationLatitude: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val baseStationLongitude: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val baseStationLastBroadcastGpsTime: windows.networking.networkoperators.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_TimeSpan(it) }
    }
    val networkId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_11(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val pilotSignalStrengthInDB: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val systemId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellCdma_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x601b3b4u, 0x411au, 0x4f2eu, 0x828776f5650c60cduL)
    }
}

private fun abiIMobileBroadbandCellGsm_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellGsm_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellGsm(ptr: COpaquePointer) : Inspectable(ptr) {
    val baseStationId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val cellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val channelNumber: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val locationAreaCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val receivedSignalStrengthInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_11(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val timingAdvanceInBitPeriods: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellGsm_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc917f06u, 0x7ee0u, 0x47b8u, 0x9e1fc3b48df9df5buL)
    }
}

private fun abiIMobileBroadbandCellLte_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellLte_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellLte(ptr: COpaquePointer) : Inspectable(ptr) {
    val cellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val channelNumber: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val physicalCellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val referenceSignalReceivedPowerInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val referenceSignalReceivedQualityInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_11(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val timingAdvanceInBitPeriods: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val trackingAreaCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellLte_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9197c87bu, 0x2b78u, 0x456du, 0x8b53aaa25d0af741uL)
    }
}

val IID_IReference_Int64: CValue<GUID> get() = guidOf(0x4dda9e24u, 0xe69fu, 0x5c6au, 0xa0a693427365af2auL)

class IReference_Int64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Long get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiIReference_1_6_15741(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dda9e24u, 0xe69fu, 0x5c6au, 0xa0a693427365af2auL)
    }
}

private fun abiIMobileBroadbandCellNR_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellNR_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellNR(ptr: COpaquePointer) : Inspectable(ptr) {
    val cellId: windows.networking.networkoperators.IReference_Int64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int64(it) }
    }
    val channelNumber: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val physicalCellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val referenceSignalReceivedPowerInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val referenceSignalReceivedQualityInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_11(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val timingAdvanceInNanoseconds: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val trackingAreaCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val signalToNoiseRatioInDB: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellNR_14(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa13f0debu, 0x66fcu, 0x4b4bu, 0x83a9a487a3a5a0a6uL)
    }
}

private fun abiIMobileBroadbandCellTdscdma_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellTdscdma_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellTdscdma(ptr: COpaquePointer) : Inspectable(ptr) {
    val cellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val cellParameterId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val channelNumber: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val locationAreaCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val pathLossInDB: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val receivedSignalCodePowerInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val timingAdvanceInBitPeriods: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellTdscdma_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeda1655u, 0xdb0eu, 0x4182u, 0x8cdacc419a7bde08uL)
    }
}

private fun abiIMobileBroadbandCellUmts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellUmts_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellUmts(ptr: COpaquePointer) : Inspectable(ptr) {
    val cellId: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val channelNumber: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val locationAreaCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val pathLossInDB: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val primaryScramblingCode: windows.networking.networkoperators.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Int32(it) }
    }
    val providerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val receivedSignalCodePowerInDBm: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }
    val signalToNoiseRatioInDB: windows.networking.networkoperators.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellUmts_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b4b5aeu, 0x49c8u, 0x4f15u, 0xb2854c26a7f67215uL)
    }
}

val IID_IVectorView_MobileBroadbandCellCdma: CValue<GUID> get() = guidOf(0x2896bc34u, 0x7401u, 0x5d22u, 0xbf9fdb825d09c951uL)

class IVectorView_MobileBroadbandCellCdma(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellCdma?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellCdma? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellCdma(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2896bc34u, 0x7401u, 0x5d22u, 0xbf9fdb825d09c951uL)
    }
}

private fun abiIMobileBroadbandCellsInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandCellGsm: CValue<GUID> get() = guidOf(0xf77a0168u, 0x396u, 0x5111u, 0xa487a795f24646b7uL)

class IVectorView_MobileBroadbandCellGsm(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellGsm?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellGsm? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellGsm(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf77a0168u, 0x396u, 0x5111u, 0xa487a795f24646b7uL)
    }
}

private fun abiIMobileBroadbandCellsInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandCellLte: CValue<GUID> get() = guidOf(0x2270ad53u, 0x49a0u, 0x55b3u, 0x9356007c3b8c2de3uL)

class IVectorView_MobileBroadbandCellLte(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellLte?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellLte? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellLte(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2270ad53u, 0x49a0u, 0x55b3u, 0x9356007c3b8c2de3uL)
    }
}

private fun abiIMobileBroadbandCellsInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandCellTdscdma: CValue<GUID> get() = guidOf(0x4ae9135fu, 0x6029u, 0x54afu, 0x8ae6432c12afcedfuL)

class IVectorView_MobileBroadbandCellTdscdma(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellTdscdma?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellTdscdma? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellTdscdma(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ae9135fu, 0x6029u, 0x54afu, 0x8ae6432c12afcedfuL)
    }
}

private fun abiIMobileBroadbandCellsInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandCellUmts: CValue<GUID> get() = guidOf(0xb0e94bd2u, 0x2dd2u, 0x532du, 0x960f4d1a8185b021uL)

class IVectorView_MobileBroadbandCellUmts(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellUmts?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellUmts? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellUmts(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0e94bd2u, 0x2dd2u, 0x532du, 0x960f4d1a8185b021uL)
    }
}

private fun abiIMobileBroadbandCellsInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandCellNR: CValue<GUID> get() = guidOf(0x66a9879fu, 0x9612u, 0x5e02u, 0x9c3d943b09db4d35uL)

class IVectorView_MobileBroadbandCellNR(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandCellNR?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandCellNR? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandCellNR(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66a9879fu, 0x9612u, 0x5e02u, 0x9c3d943b09db4d35uL)
    }
}

private fun abiIMobileBroadbandCellsInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandCellsInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCellsInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val neighboringCellsCdma: windows.networking.networkoperators.IVectorView_MobileBroadbandCellCdma? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellCdma(it) }
    }
    val neighboringCellsGsm: windows.networking.networkoperators.IVectorView_MobileBroadbandCellGsm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellGsm(it) }
    }
    val neighboringCellsLte: windows.networking.networkoperators.IVectorView_MobileBroadbandCellLte? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellLte(it) }
    }
    val neighboringCellsTdscdma: windows.networking.networkoperators.IVectorView_MobileBroadbandCellTdscdma? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellTdscdma(it) }
    }
    val neighboringCellsUmts: windows.networking.networkoperators.IVectorView_MobileBroadbandCellUmts? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellUmts(it) }
    }
    val servingCellsCdma: windows.networking.networkoperators.IVectorView_MobileBroadbandCellCdma? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_11(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellCdma(it) }
    }
    val servingCellsGsm: windows.networking.networkoperators.IVectorView_MobileBroadbandCellGsm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_12(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellGsm(it) }
    }
    val servingCellsLte: windows.networking.networkoperators.IVectorView_MobileBroadbandCellLte? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_13(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellLte(it) }
    }
    val servingCellsTdscdma: windows.networking.networkoperators.IVectorView_MobileBroadbandCellTdscdma? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_14(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellTdscdma(it) }
    }
    val servingCellsUmts: windows.networking.networkoperators.IVectorView_MobileBroadbandCellUmts? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo_15(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellUmts(it) }
    }
    val neighboringCellsNR: windows.networking.networkoperators.IVectorView_MobileBroadbandCellNR? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo2_6(query(this@MobileBroadbandCellsInfo.ptr, guidOf(0x66205912u, 0xb89fu, 0x4e12u, 0xbbb6d5cf09a820cauL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellNR(it) }
    }
    val servingCellsNR: windows.networking.networkoperators.IVectorView_MobileBroadbandCellNR? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandCellsInfo2_7(query(this@MobileBroadbandCellsInfo.ptr, guidOf(0x66205912u, 0xb89fu, 0x4e12u, 0xbbb6d5cf09a820cauL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandCellNR(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89a9562au, 0xe472u, 0x4da5u, 0x929cde61711dd261uL)
    }
}

private fun abiIMobileBroadbandCurrentSlotIndexChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandCurrentSlotIndexChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentSlotIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandCurrentSlotIndexChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf718b184u, 0xc370u, 0x5fd4u, 0xa6701846cb9bce47uL)
    }
}

private fun abiIMobileBroadbandDeviceInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceInformation4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkDeviceStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_6(ptr, out.ptr))
        out.value
    }
    val manufacturer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val model: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firmwareInformation: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularClass: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_10(ptr, out.ptr))
        out.value
    }
    val dataClasses: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_11(ptr, out.ptr))
        out.value
    }
    val customDataClass: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val mobileEquipmentId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val telephoneNumbers: windows.networking.networkoperators.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_14(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_String(it) }
    }
    val subscriberId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_17(ptr, out.ptr))
        out.value
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currentRadioState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation_19(ptr, out.ptr))
        out.value
    }
    val pinManager: windows.networking.networkoperators.MobileBroadbandPinManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation2_6(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0x2e467af1u, 0xf932u, 0x4737u, 0xa72203ba72370cb8uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandPinManager(it) }
    }
    val revision: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation2_7(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0x2e467af1u, 0xf932u, 0x4737u, 0xa72203ba72370cb8uL)), out.ptr))
        takeHstring(out.value)
    }
    val serialNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation2_8(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0x2e467af1u, 0xf932u, 0x4737u, 0xa72203ba72370cb8uL)), out.ptr))
        takeHstring(out.value)
    }
    val simSpn: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation3_6(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0xe08bb4bdu, 0x5d30u, 0x4b5au, 0x92ccd54df881d49euL)), out.ptr))
        takeHstring(out.value)
    }
    val simPnn: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation3_7(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0xe08bb4bdu, 0x5d30u, 0x4b5au, 0x92ccd54df881d49euL)), out.ptr))
        takeHstring(out.value)
    }
    val simGid1: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation3_8(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0xe08bb4bdu, 0x5d30u, 0x4b5au, 0x92ccd54df881d49euL)), out.ptr))
        takeHstring(out.value)
    }
    val slotManager: windows.networking.networkoperators.MobileBroadbandSlotManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceInformation4_6(query(this@MobileBroadbandDeviceInformation.ptr, guidOf(0x263f3152u, 0x7b9du, 0x582cu, 0xb17cf80a60b50031uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandSlotManager(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6d08168u, 0xe381u, 0x4c6eu, 0x9be8fe156969a446uL)
    }
}

private fun abiIMobileBroadbandDeviceService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceService(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedCommands: windows.networking.networkoperators.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceService_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_UInt32(it) }
    }
    fun openDataSession(): windows.networking.networkoperators.MobileBroadbandDeviceServiceDataSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceService_8(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceServiceDataSession(it) }
    }
    fun openCommandSession(): windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceService_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22be1a52u, 0xbd80u, 0x40acu, 0x8e1f2e07836a3dbduL)
    }
}

private fun abiIMobileBroadbandDeviceServiceCommandEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceCommandEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceCommandEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceServiceCommandEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceCommandEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val eventId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceCommandEventArgs_8(ptr, out.ptr))
        out.value
    }
    val receivedData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceCommandEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e4338fu, 0xcca4u, 0x5047u, 0xa20c0a6d79acecbauL)
    }
}

private fun abiIMobileBroadbandDeviceServiceCommandResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceCommandResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceServiceCommandResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val statusCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceCommandResult_6(ptr, out.ptr))
        out.value
    }
    val responseData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceCommandResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0f46abbu, 0x94d6u, 0x44b9u, 0xa538f0810b645389uL)
    }
}

val IID_IAsyncOperation_MobileBroadbandDeviceServiceCommandResult: CValue<GUID> get() = guidOf(0x2c673aa8u, 0x6a35u, 0x50fdu, 0x94223615a1c28ccbuL)

private fun abiIMobileBroadbandDeviceServiceCommandSession_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMobileBroadbandDeviceServiceCommandSession_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMobileBroadbandDeviceServiceCommandSession_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MobileBroadbandDeviceServiceCommandSession(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun sendQueryCommandAsync(commandId: UInt, data: Inspectable?): windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandResult? {
        val operation = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandDeviceServiceCommandSession_6(ptr, commandId, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x21f0ce4fu, 0x8f33u, 0x5e71u, 0xa457dda553b0d6bbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandResult(it) }
            }
        }
    }
    suspend fun sendSetCommandAsync(commandId: UInt, data: Inspectable?): windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandResult? {
        val operation = memScoped {
            val q1 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandDeviceServiceCommandSession_7(ptr, commandId, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x21f0ce4fu, 0x8f33u, 0x5e71u, 0xa457dda553b0d6bbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandResult(it) }
            }
        }
    }
    fun closeSession(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandDeviceServiceCommandSession_8(ptr))
        Unit
    }
    fun onCommandReceived(handler: (windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandSession?, windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MobileBroadbandDeviceServiceCommandSession.ptr, guidOf(0xef004861u, 0x2546u, 0x5739u, 0x86e70fdc0e62411cuL)), 6, 7, delegate2(guidOf(0xfb669e9du, 0xa7f8u, 0x5b7au, 0x84fc20a4caddecefuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandSession(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandDeviceServiceCommandEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc098a45u, 0x913bu, 0x4914u, 0xb6c3ae6304593e75uL)
    }
}

private fun abiIMobileBroadbandDeviceServiceDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceServiceDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val receivedData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6aa13deu, 0x1380u, 0x40e3u, 0x861873cbca48138cuL)
    }
}

private fun abiIMobileBroadbandDeviceServiceDataSession_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandDeviceServiceDataSession_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MobileBroadbandDeviceServiceDataSession(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun writeDataAsync(value0: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandDeviceServiceDataSession_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun closeSession(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandDeviceServiceDataSession_7(ptr))
        Unit
    }
    fun onDataReceived(handler: (windows.networking.networkoperators.MobileBroadbandDeviceServiceDataSession?, windows.networking.networkoperators.MobileBroadbandDeviceServiceDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x31f89ca6u, 0xdd7fu, 0x5325u, 0x9020627d8b47ea02uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandDeviceServiceDataSession(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandDeviceServiceDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdad62333u, 0x8bcfu, 0x4289u, 0x8a37045c2169486auL)
    }
}

private fun abiIMobileBroadbandDeviceServiceInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceServiceInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val isDataReadSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceInformation_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDataWriteSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceInformation_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53d69b5bu, 0xc4edu, 0x45f0u, 0x803ad9417a6d9846uL)
    }
}

private fun abiIMobileBroadbandDeviceServiceTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandDeviceServiceTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandDeviceServiceTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val receivedData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val eventId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandDeviceServiceTriggerDetails2_6(query(this@MobileBroadbandDeviceServiceTriggerDetails.ptr, guidOf(0xd83d5f16u, 0x336au, 0x553fu, 0x94bb0cd1a2ff0c81uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a055b70u, 0xb9aeu, 0x4458u, 0x9241a6a5fbf18a0cuL)
    }
}

object MobileBroadbandDeviceType {
    const val Unknown: Int = 0
    const val Embedded: Int = 1
    const val Removable: Int = 2
    const val Remote: Int = 3
}

private fun abiIMobileBroadbandModem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandDeviceServiceInformation: CValue<GUID> get() = guidOf(0xaca7ee14u, 0x414au, 0x509cu, 0x9d63361e6631fc84uL)

class IVectorView_MobileBroadbandDeviceServiceInformation(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandDeviceServiceInformation?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandDeviceServiceInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceServiceInformation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaca7ee14u, 0x414au, 0x509cu, 0x9d63361e6631fc84uL)
    }
}

private fun abiIMobileBroadbandModem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MobileBroadbandModemConfiguration: CValue<GUID> get() = guidOf(0xcdbe0003u, 0xdaaau, 0x5c89u, 0x92e6a47ffc2418a2uL)

private fun abiIMobileBroadbandModem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIMobileBroadbandModem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MobileBroadbandModemStatus: CValue<GUID> get() = guidOf(0xab0d25abu, 0x68cdu, 0x54abu, 0xb19c624711659d3duL)

private fun abiIMobileBroadbandModem2_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_MobileBroadbandPco: CValue<GUID> get() = guidOf(0xae622260u, 0xd4bu, 0x5b39u, 0x976ba7ab610ac185uL)

private fun abiIMobileBroadbandModem3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModem4_6(self: COpaquePointer?, a0: UByte, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIMobileBroadbandModem4_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMobileBroadbandModem4_8(self: COpaquePointer?, a0: UByte, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIMobileBroadbandModem4_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMobileBroadbandModemStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandModemStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandModem(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentAccount: windows.networking.networkoperators.MobileBroadbandAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModem_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandAccount(it) }
    }
    val deviceInformation: windows.networking.networkoperators.MobileBroadbandDeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModem_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandDeviceInformation(it) }
    }
    val maxDeviceServiceCommandSizeInBytes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandModem_8(ptr, out.ptr))
        out.value
    }
    val maxDeviceServiceDataSizeInBytes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandModem_9(ptr, out.ptr))
        out.value
    }
    val deviceServices: windows.networking.networkoperators.IVectorView_MobileBroadbandDeviceServiceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModem_10(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandDeviceServiceInformation(it) }
    }
    val isResetSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandModem_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun resetAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getCurrentConfigurationAsync(): windows.networking.networkoperators.MobileBroadbandModemConfiguration? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc11e0649u, 0x8237u, 0x5c93u, 0xbbdb2eda5216fd3fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandModemConfiguration(it) }
            }
        }
    }
    val currentNetwork: windows.networking.networkoperators.MobileBroadbandNetwork? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModem_15(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandNetwork(it) }
    }
    suspend fun getIsPassthroughEnabledAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem2_6(query(this@MobileBroadbandModem.ptr, guidOf(0x12862b28u, 0xb9ebu, 0x4ee2u, 0xbbe3711f53eea373uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun setIsPassthroughEnabledAsync(value0: Boolean): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem2_7(query(this@MobileBroadbandModem.ptr, guidOf(0x12862b28u, 0xb9ebu, 0x4ee2u, 0xbbe3711f53eea373uL)), (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb8628318u, 0xee4fu, 0x5af4u, 0x9e3baf994fa96c51uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun tryGetPcoAsync(): windows.networking.networkoperators.MobileBroadbandPco? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem3_6(query(this@MobileBroadbandModem.ptr, guidOf(0xe9fec6eau, 0x2f34u, 0x4582u, 0x9102c314d2a87eecuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc7d3fc9eu, 0xc381u, 0x545cu, 0xa8ae6a464edb16a2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPco(it) }
            }
        }
    }
    val isInEmergencyCallMode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandModem3_7(query(this@MobileBroadbandModem.ptr, guidOf(0xe9fec6eau, 0x2f34u, 0x4582u, 0x9102c314d2a87eecuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onIsInEmergencyCallModeChanged(handler: (windows.networking.networkoperators.MobileBroadbandModem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MobileBroadbandModem.ptr, guidOf(0xe9fec6eau, 0x2f34u, 0x4582u, 0x9102c314d2a87eecuL)), 8, 9, delegate2(guidOf(0xf2df3c8fu, 0x20b5u, 0x555cu, 0xa3817e29d5ab51d7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandModem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun setIsPassthroughEnabledAsync(value0: Boolean, slotindex: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem4_6(query(this@MobileBroadbandModem.ptr, guidOf(0x4a0398c2u, 0x91beu, 0x412bu, 0xb569586e9f0030d1uL)), (if (value0) 1 else 0).toUByte(), slotindex, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb8628318u, 0xee4fu, 0x5af4u, 0x9e3baf994fa96c51uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getIsPassthroughEnabledAsync(slotindex: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModem4_7(query(this@MobileBroadbandModem.ptr, guidOf(0x4a0398c2u, 0x91beu, 0x412bu, 0xb569586e9f0030d1uL)), slotindex, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun setIsPassthroughEnabled(value0: Boolean, slotindex: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandModem4_8(query(this@MobileBroadbandModem.ptr, guidOf(0x4a0398c2u, 0x91beu, 0x412bu, 0xb569586e9f0030d1uL)), (if (value0) 1 else 0).toUByte(), slotindex, out.ptr))
        out.value
    }
    fun getIsPassthroughEnabled(slotindex: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandModem4_9(query(this@MobileBroadbandModem.ptr, guidOf(0x4a0398c2u, 0x91beu, 0x412bu, 0xb569586e9f0030d1uL)), slotindex, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0356912u, 0xe9f9u, 0x4f67u, 0xa03d43189a316bf1uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModemStatics_6(factory("Windows.Networking.NetworkOperators.MobileBroadbandModem", guidOf(0xf99ed637u, 0xd6f1u, 0x4a78u, 0x8cbc6421a65063c8uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun fromId(deviceId: String): windows.networking.networkoperators.MobileBroadbandModem? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModemStatics_7(factory("Windows.Networking.NetworkOperators.MobileBroadbandModem", guidOf(0xf99ed637u, 0xd6f1u, 0x4a78u, 0x8cbc6421a65063c8uL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.MobileBroadbandModem(it) }
        }
    
        fun getDefault(): windows.networking.networkoperators.MobileBroadbandModem? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModemStatics_8(factory("Windows.Networking.NetworkOperators.MobileBroadbandModem", guidOf(0xf99ed637u, 0xd6f1u, 0x4a78u, 0x8cbc6421a65063c8uL)), out.ptr))
            out.value?.let { windows.networking.networkoperators.MobileBroadbandModem(it) }
        }
    
    }
}

private fun abiIMobileBroadbandModemConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandModemConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val uicc: windows.networking.networkoperators.MobileBroadbandUicc? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModemConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandUicc(it) }
    }
    val homeProviderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModemConfiguration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val homeProviderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModemConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sarManager: windows.networking.networkoperators.MobileBroadbandSarManager? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandModemConfiguration2_6(query(this@MobileBroadbandModemConfiguration.ptr, guidOf(0x320ff5c5u, 0xe460u, 0x42aeu, 0xaa5169621e7a4477uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandSarManager(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfce035a3u, 0xd6cdu, 0x4320u, 0xb982be9d3ec7890fuL)
    }
}

private fun abiIMobileBroadbandModemIsolation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemIsolation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandModemIsolation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemIsolation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandModemIsolationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MobileBroadbandModemIsolation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(modemDeviceId: String, ruleGroupId: String) : this(newMobileBroadbandModemIsolation0(modemDeviceId, ruleGroupId))
    fun addAllowedHost(host: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIMobileBroadbandModemIsolation_6(ptr, host?.ptr))
        Unit
    }
    fun addAllowedHostRange(first: windows.networking.HostName?, last: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIMobileBroadbandModemIsolation_7(ptr, first?.ptr, last?.ptr))
        Unit
    }
    suspend fun applyConfigurationAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModemIsolation_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearConfigurationAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandModemIsolation_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5618fecu, 0xe661u, 0x4330u, 0x9bb43480212ec354uL)
    }
}

private fun newMobileBroadbandModemIsolation0(modemDeviceId: String, ruleGroupId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(modemDeviceId)
    val h1 = hstringOf(ruleGroupId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMobileBroadbandModemIsolationFactory_6(factory("Windows.Networking.NetworkOperators.MobileBroadbandModemIsolation", guidOf(0x21d7ec58u, 0xc2b1u, 0x4c2fu, 0xa03072820a24ecd9uL)), h0, h1, out.ptr))
    out.value!!
}

object MobileBroadbandModemStatus {
    const val Success: Int = 0
    const val OtherFailure: Int = 1
    const val Busy: Int = 2
    const val NoDeviceSupport: Int = 3
}

private fun abiIMobileBroadbandNetwork_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetwork_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMobileBroadbandNetwork2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandUiccApp: CValue<GUID> get() = guidOf(0xd1e341f3u, 0x4e36u, 0x58c5u, 0x92bfdd33092e390cuL)

class IVectorView_MobileBroadbandUiccApp(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandUiccApp?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandUiccApp? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandUiccApp(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1e341f3u, 0x4e36u, 0x58c5u, 0x92bfdd33092e390cuL)
    }
}

private fun abiIMobileBroadbandNetwork2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MobileBroadbandCellsInfo: CValue<GUID> get() = guidOf(0xba1101d2u, 0x7219u, 0x5421u, 0xa0874cc5f1f25fc4uL)

private fun abiIMobileBroadbandNetwork3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandNetwork(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAdapter: windows.networking.connectivity.NetworkAdapter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetwork_6(ptr, out.ptr))
        out.value?.let { windows.networking.connectivity.NetworkAdapter(it) }
    }
    val networkRegistrationState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandNetwork_7(ptr, out.ptr))
        out.value
    }
    val registrationNetworkError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandNetwork_8(ptr, out.ptr))
        out.value
    }
    val packetAttachNetworkError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandNetwork_9(ptr, out.ptr))
        out.value
    }
    val activationNetworkError: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandNetwork_10(ptr, out.ptr))
        out.value
    }
    val accessPointName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetwork_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val registeredDataClass: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandNetwork_12(ptr, out.ptr))
        out.value
    }
    val registeredProviderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetwork_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val registeredProviderName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetwork_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun showConnectionUI(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandNetwork_15(ptr))
        Unit
    }
    suspend fun getVoiceCallSupportAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandNetwork2_6(query(this@MobileBroadbandNetwork.ptr, guidOf(0x5a55db22u, 0x62f7u, 0x4bddu, 0xba1d477441960ba0uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    val registrationUiccApps: windows.networking.networkoperators.IVectorView_MobileBroadbandUiccApp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetwork2_7(query(this@MobileBroadbandNetwork.ptr, guidOf(0x5a55db22u, 0x62f7u, 0x4bddu, 0xba1d477441960ba0uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandUiccApp(it) }
    }
    suspend fun getCellsInfoAsync(): windows.networking.networkoperators.MobileBroadbandCellsInfo? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandNetwork3_6(query(this@MobileBroadbandNetwork.ptr, guidOf(0x33670a8au, 0xc7efu, 0x444cu, 0xab6cdf7ef7a390feuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x98f9a3f7u, 0x92a2u, 0x5431u, 0x902f9bf01067ab60uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandCellsInfo(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb63928cu, 0x309u, 0x4cb6u, 0xa8c16a5a3c8e1ff6uL)
    }
}

private fun abiIMobileBroadbandNetworkRegistrationStateChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandNetworkRegistrationStateChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandNetworkRegistrationStateChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetworkRegistrationStateChange_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val network: windows.networking.networkoperators.MobileBroadbandNetwork? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetworkRegistrationStateChange_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandNetwork(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeaf94e1u, 0x960fu, 0x49b4u, 0xa08d7d85e968c7ecuL)
    }
}

val IID_IVectorView_MobileBroadbandNetworkRegistrationStateChange: CValue<GUID> get() = guidOf(0x77679f5u, 0x6948u, 0x5328u, 0x8ab472e63a7529bduL)

class IVectorView_MobileBroadbandNetworkRegistrationStateChange(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandNetworkRegistrationStateChange?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandNetworkRegistrationStateChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandNetworkRegistrationStateChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77679f5u, 0x6948u, 0x5328u, 0x8ab472e63a7529bduL)
    }
}

private fun abiIMobileBroadbandNetworkRegistrationStateChangeTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandNetworkRegistrationStateChangeTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkRegistrationStateChanges: windows.networking.networkoperators.IVectorView_MobileBroadbandNetworkRegistrationStateChange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandNetworkRegistrationStateChangeTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandNetworkRegistrationStateChange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89135cffu, 0x28b8u, 0x46aau, 0xb1371c4b0f21edfeuL)
    }
}

private fun abiIMobileBroadbandPco_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPco_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPco_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandPco(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPco_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val isComplete: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandPco_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPco_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4e4fcbeu, 0xe3a3u, 0x43c5u, 0xa87b6c86d229d7fauL)
    }
}

private fun abiIMobileBroadbandPcoDataChangeTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandPcoDataChangeTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val updatedData: windows.networking.networkoperators.MobileBroadbandPco? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPcoDataChangeTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandPco(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x263f5114u, 0x64e0u, 0x4493u, 0x909b2d14a01962b1uL)
    }
}

private fun abiIMobileBroadbandPin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPin_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MobileBroadbandPinOperationResult: CValue<GUID> get() = guidOf(0x2f76661cu, 0x2f74u, 0x5ce2u, 0x99f947d1a3a13633uL)

private fun abiIMobileBroadbandPin_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandPin_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandPin_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandPin_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMobileBroadbandPin_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MobileBroadbandPin(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandPin_6(ptr, out.ptr))
        out.value
    }
    val lockState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandPin_7(ptr, out.ptr))
        out.value
    }
    val format: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandPin_8(ptr, out.ptr))
        out.value
    }
    val enabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandPin_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandPin_10(ptr, out.ptr))
        out.value
    }
    val minLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandPin_11(ptr, out.ptr))
        out.value
    }
    val attemptsRemaining: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandPin_12(ptr, out.ptr))
        out.value
    }
    suspend fun enableAsync(currentPin: String): windows.networking.networkoperators.MobileBroadbandPinOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(currentPin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandPin_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x595ad094u, 0x60e3u, 0x5349u, 0x8fe6ea8ecbbb2541uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPinOperationResult(it) }
            }
        }
    }
    suspend fun disableAsync(currentPin: String): windows.networking.networkoperators.MobileBroadbandPinOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(currentPin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandPin_14(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x595ad094u, 0x60e3u, 0x5349u, 0x8fe6ea8ecbbb2541uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPinOperationResult(it) }
            }
        }
    }
    suspend fun enterAsync(currentPin: String): windows.networking.networkoperators.MobileBroadbandPinOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(currentPin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandPin_15(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x595ad094u, 0x60e3u, 0x5349u, 0x8fe6ea8ecbbb2541uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPinOperationResult(it) }
            }
        }
    }
    suspend fun changeAsync(currentPin: String, newPin: String): windows.networking.networkoperators.MobileBroadbandPinOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(currentPin)
            val h1 = hstringOf(newPin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandPin_16(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x595ad094u, 0x60e3u, 0x5349u, 0x8fe6ea8ecbbb2541uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPinOperationResult(it) }
            }
        }
    }
    suspend fun unblockAsync(pinUnblockKey: String, newPin: String): windows.networking.networkoperators.MobileBroadbandPinOperationResult? {
        val operation = memScoped {
            val h0 = hstringOf(pinUnblockKey)
            val h1 = hstringOf(newPin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandPin_17(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x595ad094u, 0x60e3u, 0x5349u, 0x8fe6ea8ecbbb2541uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandPinOperationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe661d709u, 0xe779u, 0x45bfu, 0x828175323df9e321uL)
    }
}

object MobileBroadbandPinFormat {
    const val Unknown: Int = 0
    const val Numeric: Int = 1
    const val Alphanumeric: Int = 2
}

object MobileBroadbandPinLockState {
    const val Unknown: Int = 0
    const val Unlocked: Int = 1
    const val PinRequired: Int = 2
    const val PinUnblockKeyRequired: Int = 3
}

private fun abiIMobileBroadbandPinLockStateChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPinLockStateChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPinLockStateChange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandPinLockStateChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPinLockStateChange_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val pinType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandPinLockStateChange_7(ptr, out.ptr))
        out.value
    }
    val pinLockState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandPinLockStateChange_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe16673eu, 0x1f04u, 0x4f95u, 0x8b90e7f559dde7e5uL)
    }
}

val IID_IVectorView_MobileBroadbandPinLockStateChange: CValue<GUID> get() = guidOf(0x2078b5f0u, 0x9fa1u, 0x5056u, 0x81c7490246a5bc13uL)

class IVectorView_MobileBroadbandPinLockStateChange(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandPinLockStateChange?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandPinLockStateChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandPinLockStateChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2078b5f0u, 0x9fa1u, 0x5056u, 0x81c7490246a5bc13uL)
    }
}

private fun abiIMobileBroadbandPinLockStateChangeTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandPinLockStateChangeTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinLockStateChanges: windows.networking.networkoperators.IVectorView_MobileBroadbandPinLockStateChange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPinLockStateChangeTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandPinLockStateChange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd338c091u, 0x3e91u, 0x4d38u, 0x9036aee83a6e79aduL)
    }
}

val IID_IVectorView_MobileBroadbandPinType: CValue<GUID> get() = guidOf(0x33394c13u, 0x28cu, 0x553eu, 0x867b3c7c21b6f22duL)

class IVectorView_MobileBroadbandPinType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33394c13u, 0x28cu, 0x553eu, 0x867b3c7c21b6f22duL)
    }
}

private fun abiIMobileBroadbandPinManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPinManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class MobileBroadbandPinManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedPins: windows.networking.networkoperators.IVectorView_MobileBroadbandPinType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPinManager_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandPinType(it) }
    }
    fun getPin(pinType: Int): windows.networking.networkoperators.MobileBroadbandPin? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandPinManager_7(ptr, pinType, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandPin(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83567eddu, 0x6e1fu, 0x4b9bu, 0xa4132b1f50cc36dfuL)
    }
}

private fun abiIMobileBroadbandPinOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandPinOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandPinOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSuccessful: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandPinOperationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val attemptsRemaining: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMobileBroadbandPinOperationResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11dddc32u, 0x31e7u, 0x49f5u, 0xb663123d3bef0362uL)
    }
}

object MobileBroadbandPinType {
    const val None: Int = 0
    const val Custom: Int = 1
    const val Pin1: Int = 2
    const val Pin2: Int = 3
    const val SimPin: Int = 4
    const val FirstSimPin: Int = 5
    const val NetworkPin: Int = 6
    const val NetworkSubsetPin: Int = 7
    const val ServiceProviderPin: Int = 8
    const val CorporatePin: Int = 9
    const val SubsidyLock: Int = 10
}

object MobileBroadbandRadioState {
    const val Off: Int = 0
    const val On: Int = 1
}

private fun abiIMobileBroadbandRadioStateChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandRadioStateChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandRadioStateChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandRadioStateChange_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val radioState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandRadioStateChange_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb054a561u, 0x9833u, 0x4aedu, 0x97174348b21a24b3uL)
    }
}

val IID_IVectorView_MobileBroadbandRadioStateChange: CValue<GUID> get() = guidOf(0xca3d0221u, 0x58c8u, 0x516au, 0xaddfd0a869fbaa49uL)

class IVectorView_MobileBroadbandRadioStateChange(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandRadioStateChange?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandRadioStateChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandRadioStateChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca3d0221u, 0x58c8u, 0x516au, 0xaddfd0a869fbaa49uL)
    }
}

private fun abiIMobileBroadbandRadioStateChangeTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandRadioStateChangeTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val radioStateChanges: windows.networking.networkoperators.IVectorView_MobileBroadbandRadioStateChange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandRadioStateChangeTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandRadioStateChange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71301aceu, 0x93cu, 0x42c6u, 0xb0dbad1f75a65445uL)
    }
}

private fun abiIMobileBroadbandSarManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MobileBroadbandAntennaSar: CValue<GUID> get() = guidOf(0x8a4ad36cu, 0x8b24u, 0x5f2cu, 0xad6f6a936a17bfc6uL)

class IVectorView_MobileBroadbandAntennaSar(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandAntennaSar?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandAntennaSar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandAntennaSar(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a4ad36cu, 0x8b24u, 0x5f2cu, 0xad6f6a936a17bfc6uL)
    }
}

private fun abiIMobileBroadbandSarManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_MobileBroadbandAntennaSar: CValue<GUID> get() = guidOf(0xfd66b9acu, 0x40dcu, 0x5ac7u, 0xaaf12d3403e5fcbbuL)

val IID_IIterator_MobileBroadbandAntennaSar: CValue<GUID> get() = guidOf(0x3327f15u, 0xe40fu, 0x52d1u, 0xbb6cbebbd8155134uL)

private fun abiIIterator_1_6_16031(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16032(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16033(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_MobileBroadbandAntennaSar(ptr: COpaquePointer) : ComIterator<windows.networking.networkoperators.MobileBroadbandAntennaSar?>(ptr) {
    override val current: windows.networking.networkoperators.MobileBroadbandAntennaSar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16031(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandAntennaSar(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16032(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16033(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3327f15u, 0xe40fu, 0x52d1u, 0xbb6cbebbd8155134uL)
    }
}

private fun abiIIterable_1_6_16034(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_MobileBroadbandAntennaSar(ptr: COpaquePointer) : ComIterable<windows.networking.networkoperators.MobileBroadbandAntennaSar?>(ptr) {
    override fun first(): windows.networking.networkoperators.IIterator_MobileBroadbandAntennaSar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16034(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IIterator_MobileBroadbandAntennaSar(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd66b9acu, 0x40dcu, 0x5ac7u, 0xaaf12d3403e5fcbbuL)
    }
}

private fun abiIMobileBroadbandSarManager_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMobileBroadbandSarManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_17(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMobileBroadbandSarManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSarManager_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMobileBroadbandSarManager_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MobileBroadbandSarManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val isBackoffEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandSarManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isWiFiHardwareIntegrated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandSarManager_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSarControlledByHardware: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandSarManager_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val antennas: windows.networking.networkoperators.IVectorView_MobileBroadbandAntennaSar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandSarManager_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandAntennaSar(it) }
    }
    val hysteresisTimerPeriod: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMobileBroadbandSarManager_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun onTransmissionStateChanged(handler: (windows.networking.networkoperators.MobileBroadbandSarManager?, windows.networking.networkoperators.MobileBroadbandTransmissionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x540c4534u, 0xcd85u, 0x5abeu, 0x801313cb140ed18buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandSarManager(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandTransmissionStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun enableBackoffAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun disableBackoffAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setConfigurationAsync(antennas: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = antennas?.let { query(it.ptr, guidOf(0xfd66b9acu, 0x40dcu, 0x5ac7u, 0xaaf12d3403e5fcbbuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_15(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun revertSarToHardwareControlAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setTransmissionStateChangedHysteresisAsync(timerPeriod: windows.foundation.TimeSpan): Unit {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            timerPeriod.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_17(ptr, byValue(s0, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getIsTransmittingAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSarManager_18(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun startTransmissionStateMonitoring(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandSarManager_19(ptr))
        Unit
    }
    fun stopTransmissionStateMonitoring(): Unit = memScoped {
        checkHresult(abiIMobileBroadbandSarManager_20(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b26833u, 0x967eu, 0x40c9u, 0xa48519c0dd209e22uL)
    }
}

private fun abiIMobileBroadbandSlotInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSlotInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSlotInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandSlotInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val index: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandSlotInfo_6(ptr, out.ptr))
        out.value
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandSlotInfo_7(ptr, out.ptr))
        out.value
    }
    val iccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandSlotInfo2_6(query(this@MobileBroadbandSlotInfo.ptr, guidOf(0x393cb039u, 0xca44u, 0x524cu, 0x822d83a3620f0efcuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd350b32u, 0x882eu, 0x542au, 0xb17d0bb1b49bae9euL)
    }
}

private fun abiIMobileBroadbandSlotInfoChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandSlotInfoChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val slotInfo: windows.networking.networkoperators.MobileBroadbandSlotInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandSlotInfoChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandSlotInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3158839fu, 0x950cu, 0x54ceu, 0xa48dba4529b48f0fuL)
    }
}

val IID_IVectorView_MobileBroadbandSlotInfo: CValue<GUID> get() = guidOf(0xc72d12eeu, 0x6a4au, 0x5980u, 0xad008bf7fc854855uL)

class IVectorView_MobileBroadbandSlotInfo(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.MobileBroadbandSlotInfo?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.MobileBroadbandSlotInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.MobileBroadbandSlotInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc72d12eeu, 0x6a4au, 0x5980u, 0xad008bf7fc854855uL)
    }
}

private fun abiIMobileBroadbandSlotManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSlotManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandSlotManager_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMobileBroadbandSlotManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class MobileBroadbandSlotManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val slotInfos: windows.networking.networkoperators.IVectorView_MobileBroadbandSlotInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandSlotManager_6(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandSlotInfo(it) }
    }
    val currentSlotIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandSlotManager_7(ptr, out.ptr))
        out.value
    }
    fun setCurrentSlot(slotIndex: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandSlotManager_8(ptr, slotIndex, out.ptr))
        out.value
    }
    suspend fun setCurrentSlotAsync(slotIndex: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandSlotManager_9(ptr, slotIndex, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb8628318u, 0xee4fu, 0x5af4u, 0x9e3baf994fa96c51uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onSlotInfoChanged(handler: (windows.networking.networkoperators.MobileBroadbandSlotManager?, windows.networking.networkoperators.MobileBroadbandSlotInfoChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe3deb611u, 0x51acu, 0x58c9u, 0x9e72ebffdf149f69uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandSlotManager(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandSlotInfoChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCurrentSlotIndexChanged(handler: (windows.networking.networkoperators.MobileBroadbandSlotManager?, windows.networking.networkoperators.MobileBroadbandCurrentSlotIndexChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x67a52e4eu, 0xa996u, 0x5861u, 0x976a762d06687028uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.networkoperators.MobileBroadbandSlotManager(it) }
            val p1 = lent(a1) { windows.networking.networkoperators.MobileBroadbandCurrentSlotIndexChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba07cd6u, 0x2019u, 0x5f81u, 0xa294cc364a11d0b2uL)
    }
}

object MobileBroadbandSlotState {
    const val Unmanaged: Int = 0
    const val Unknown: Int = 1
    const val OffEmpty: Int = 2
    const val Off: Int = 3
    const val Empty: Int = 4
    const val NotReady: Int = 5
    const val Active: Int = 6
    const val Error: Int = 7
    const val ActiveEsim: Int = 8
    const val ActiveEsimNoProfile: Int = 9
}

private fun abiIMobileBroadbandTransmissionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandTransmissionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTransmitting: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMobileBroadbandTransmissionStateChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x612e3875u, 0x40au, 0x4f99u, 0xa4f961d7c32da129uL)
    }
}

private fun abiIMobileBroadbandUicc_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_MobileBroadbandUiccAppsResult: CValue<GUID> get() = guidOf(0xcf1ce97fu, 0x1a81u, 0x5ce6u, 0x8ad555ff8b0e8d1buL)

private fun abiIMobileBroadbandUicc_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandUicc(ptr: COpaquePointer) : Inspectable(ptr) {
    val simIccId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandUicc_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getUiccAppsAsync(): windows.networking.networkoperators.MobileBroadbandUiccAppsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandUicc_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa12bed56u, 0xc672u, 0x595eu, 0xa67b49abc285addcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandUiccAppsResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe634f691u, 0x525au, 0x4ce2u, 0x8fceaa4162579154uL)
    }
}

private fun abiIMobileBroadbandUiccApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccApp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_UInt32: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)

val IID_IIterator_UInt32: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)

class IIterator_UInt32(ptr: COpaquePointer) : ComIterator<UInt>(ptr) {
    override val current: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIterator_1_6_16031(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16032(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16033(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)
    }
}

class IIterable_UInt32(ptr: COpaquePointer) : ComIterable<UInt>(ptr) {
    override fun first(): windows.networking.networkoperators.IIterator_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16034(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IIterator_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)
    }
}

val IID_IAsyncOperation_MobileBroadbandUiccAppRecordDetailsResult: CValue<GUID> get() = guidOf(0x774f4a6u, 0xbdbeu, 0x59ffu, 0xaa1ca62e3c6f9d37uL)

private fun abiIMobileBroadbandUiccApp_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_MobileBroadbandUiccAppReadRecordResult: CValue<GUID> get() = guidOf(0x27fc8483u, 0x30d8u, 0x5be3u, 0xbc1e8cca0b241df3uL)

private fun abiIMobileBroadbandUiccApp_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MobileBroadbandUiccApp(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandUiccApp_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccApp_7(ptr, out.ptr))
        out.value
    }
    suspend fun getRecordDetailsAsync(uiccFilePath: Inspectable?): windows.networking.networkoperators.MobileBroadbandUiccAppRecordDetailsResult? {
        val operation = memScoped {
            val q0 = uiccFilePath?.let { query(it.ptr, guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandUiccApp_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd0b53858u, 0xe54u, 0x5791u, 0x82ed3313dc75da45uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandUiccAppRecordDetailsResult(it) }
            }
        }
    }
    suspend fun readRecordAsync(uiccFilePath: Inspectable?, recordIndex: Int): windows.networking.networkoperators.MobileBroadbandUiccAppReadRecordResult? {
        val operation = memScoped {
            val q0 = uiccFilePath?.let { query(it.ptr, guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMobileBroadbandUiccApp_9(ptr, q0, recordIndex, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb81892b3u, 0x4ca9u, 0x5ec4u, 0x89712fbc19b56ca9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.MobileBroadbandUiccAppReadRecordResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d170556u, 0x98a1u, 0x43ddu, 0xb2ec50c90cf248dfuL)
    }
}

object MobileBroadbandUiccAppOperationStatus {
    const val Success: Int = 0
    const val InvalidUiccFilePath: Int = 1
    const val AccessConditionNotHeld: Int = 2
    const val UiccBusy: Int = 3
}

private fun abiIMobileBroadbandUiccAppReadRecordResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppReadRecordResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandUiccAppReadRecordResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppReadRecordResult_6(ptr, out.ptr))
        out.value
    }
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandUiccAppReadRecordResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c95285u, 0x358eu, 0x47c5u, 0x8249695f383b2bdbuL)
    }
}

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppRecordDetailsResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandUiccAppRecordDetailsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_6(ptr, out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_7(ptr, out.ptr))
        out.value
    }
    val recordCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_8(ptr, out.ptr))
        out.value
    }
    val recordSize: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_9(ptr, out.ptr))
        out.value
    }
    val readAccessCondition: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_10(ptr, out.ptr))
        out.value
    }
    val writeAccessCondition: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppRecordDetailsResult_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd919682fu, 0xbe14u, 0x4934u, 0x981d2f57b9ed83e6uL)
    }
}

private fun abiIMobileBroadbandUiccAppsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMobileBroadbandUiccAppsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MobileBroadbandUiccAppsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMobileBroadbandUiccAppsResult_6(ptr, out.ptr))
        out.value
    }
    val uiccApps: windows.networking.networkoperators.IVectorView_MobileBroadbandUiccApp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMobileBroadbandUiccAppsResult_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_MobileBroadbandUiccApp(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x744930ebu, 0x8157u, 0x4a41u, 0x84946bf54c9b1d2buL)
    }
}

object NetworkDeviceStatus {
    const val DeviceNotReady: Int = 0
    const val DeviceReady: Int = 1
    const val SimNotInserted: Int = 2
    const val BadSim: Int = 3
    const val DeviceHardwareFailure: Int = 4
    const val AccountNotActivated: Int = 5
    const val DeviceLocked: Int = 6
    const val DeviceBlocked: Int = 7
}

object NetworkOperatorDataUsageNotificationKind {
    const val DataUsageProgress: Int = 0
}

private fun abiINetworkOperatorDataUsageTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkOperatorDataUsageTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val notificationKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorDataUsageTriggerDetails_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50e3126du, 0xa465u, 0x4eebu, 0x931728a167630ceauL)
    }
}

object NetworkOperatorEventMessageType {
    const val Gsm: Int = 0
    const val Cdma: Int = 1
    const val Ussd: Int = 2
    const val DataPlanThresholdReached: Int = 3
    const val DataPlanReset: Int = 4
    const val DataPlanDeleted: Int = 5
    const val ProfileConnected: Int = 6
    const val ProfileDisconnected: Int = 7
    const val RegisteredRoaming: Int = 8
    const val RegisteredHome: Int = 9
    const val TetheringEntitlementCheck: Int = 10
    const val TetheringOperationalStateChanged: Int = 11
    const val TetheringNumberOfClientsChanged: Int = 12
}

private fun abiINetworkOperatorNotificationEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationEventDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationEventDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationEventDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationEventDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorNotificationEventDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringEntitlementCheck_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class NetworkOperatorNotificationEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val notificationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_6(ptr, out.ptr))
        out.value
    }
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val encodingType: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_8(ptr, out.ptr))
        out.value
    }
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val ruleId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val smsMessage: windows.devices.sms.ISmsMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorNotificationEventDetails_11(ptr, out.ptr))
        out.value?.let { windows.devices.sms.ISmsMessage(it) }
    }
    fun authorizeTethering(allow: Boolean, entitlementFailureReason: String): Unit = memScoped {
        val h1 = hstringOf(entitlementFailureReason)
        checkHresult(abiINetworkOperatorTetheringEntitlementCheck_6(query(this@NetworkOperatorNotificationEventDetails.ptr, guidOf(0x108916du, 0x9e9au, 0x4af6u, 0x8da360493b19c204uL)), (if (allow) 1 else 0).toUByte(), h1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc68a9d1u, 0x82e1u, 0x4488u, 0x9f2c1276c2468facuL)
    }
}

private fun abiINetworkOperatorTetheringAccessPointConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringAccessPointConfiguration2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringAccessPointConfiguration2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetworkOperatorTetheringAccessPointConfiguration3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringAccessPointConfiguration3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringAccessPointConfiguration3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringAccessPointConfiguration3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class NetworkOperatorTetheringAccessPointConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.NetworkOperators.NetworkOperatorTetheringAccessPointConfiguration"))
    var ssid: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration_7(ptr, h0))
        }
    var passphrase: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration_9(ptr, h0))
        }
    fun isBandSupported(band: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration2_6(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xb1809142u, 0x7238u, 0x59a0u, 0x928b74ab46fd64b6uL)), band, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun isBandSupportedAsync(band: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration2_7(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xb1809142u, 0x7238u, 0x59a0u, 0x928b74ab46fd64b6uL)), band, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var band: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration2_8(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xb1809142u, 0x7238u, 0x59a0u, 0x928b74ab46fd64b6uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration2_9(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xb1809142u, 0x7238u, 0x59a0u, 0x928b74ab46fd64b6uL)), value))
        }
    fun isAuthenticationKindSupported(authenticationKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration3_6(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xa9bb0081u, 0x9eedu, 0x5d18u, 0xb67624b74a182b8cuL)), authenticationKind, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun isAuthenticationKindSupportedAsync(authenticationKind: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration3_7(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xa9bb0081u, 0x9eedu, 0x5d18u, 0xb67624b74a182b8cuL)), authenticationKind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var authenticationKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration3_8(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xa9bb0081u, 0x9eedu, 0x5d18u, 0xb67624b74a182b8cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINetworkOperatorTetheringAccessPointConfiguration3_9(query(this@NetworkOperatorTetheringAccessPointConfiguration.ptr, guidOf(0xa9bb0081u, 0x9eedu, 0x5d18u, 0xb67624b74a182b8cuL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcc0284u, 0x412eu, 0x403du, 0xacc6b757e34774a4uL)
    }
}

private fun abiINetworkOperatorTetheringClient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HostName: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)

class IVectorView_HostName(ptr: COpaquePointer) : ComVector<windows.networking.HostName?>(ptr) {
    override operator fun get(index: UInt): windows.networking.HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)
    }
}

private fun abiINetworkOperatorTetheringClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkOperatorTetheringClient(ptr: COpaquePointer) : Inspectable(ptr) {
    val macAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringClient_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hostNames: windows.networking.networkoperators.IVectorView_HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringClient_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_HostName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x709d254cu, 0x595fu, 0x4847u, 0xbb30646935542918uL)
    }
}

private fun abiINetworkOperatorTetheringManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_NetworkOperatorTetheringOperationResult: CValue<GUID> get() = guidOf(0x601b30edu, 0x9b7fu, 0x54b6u, 0xb61b24a09bc56304uL)

private fun abiINetworkOperatorTetheringManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_NetworkOperatorTetheringClient: CValue<GUID> get() = guidOf(0xe21d6797u, 0x4ef6u, 0x553fu, 0xb7f95ed74bcebd7euL)

class IVectorView_NetworkOperatorTetheringClient(ptr: COpaquePointer) : ComVector<windows.networking.networkoperators.NetworkOperatorTetheringClient?>(ptr) {
    override operator fun get(index: UInt): windows.networking.networkoperators.NetworkOperatorTetheringClient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15748(ptr, index, out.ptr))
        out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringClient(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe21d6797u, 0x4ef6u, 0x553fu, 0xb7f95ed74bcebd7euL)
    }
}

private fun abiINetworkOperatorTetheringClientManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkOperatorTetheringManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkOperatorTetheringManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkOperatorTetheringManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkOperatorTetheringManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetworkOperatorTetheringManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetworkOperatorTetheringManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManagerStatics4_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetworkOperatorTetheringManagerStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringManagerStatics4_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetworkOperatorTetheringManagerStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkOperatorTetheringManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxClientCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINetworkOperatorTetheringManager_6(ptr, out.ptr))
        out.value
    }
    val clientCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINetworkOperatorTetheringManager_7(ptr, out.ptr))
        out.value
    }
    val tetheringOperationalState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringManager_8(ptr, out.ptr))
        out.value
    }
    fun getCurrentAccessPointConfiguration(): windows.networking.networkoperators.NetworkOperatorTetheringAccessPointConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringManager_9(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringAccessPointConfiguration(it) }
    }
    suspend fun configureAccessPointAsync(configuration: windows.networking.networkoperators.NetworkOperatorTetheringAccessPointConfiguration?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManager_10(ptr, configuration?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startTetheringAsync(): windows.networking.networkoperators.NetworkOperatorTetheringOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManager_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa936b927u, 0x7537u, 0x59c6u, 0x89de33f36a9725abuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringOperationResult(it) }
            }
        }
    }
    suspend fun stopTetheringAsync(): windows.networking.networkoperators.NetworkOperatorTetheringOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManager_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa936b927u, 0x7537u, 0x59c6u, 0x89de33f36a9725abuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringOperationResult(it) }
            }
        }
    }
    fun getTetheringClients(): windows.networking.networkoperators.IVectorView_NetworkOperatorTetheringClient? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringClientManager_6(query(this@NetworkOperatorTetheringManager.ptr, guidOf(0x91b14016u, 0x8dcau, 0x4225u, 0xbbedeef8b8d718d7uL)), out.ptr))
        out.value?.let { windows.networking.networkoperators.IVectorView_NetworkOperatorTetheringClient(it) }
    }
    suspend fun startTetheringAsync(configuration: windows.networking.networkoperators.NetworkOperatorTetheringSessionAccessPointConfiguration?): windows.networking.networkoperators.NetworkOperatorTetheringOperationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManager2_6(query(this@NetworkOperatorTetheringManager.ptr, guidOf(0x7c1a4df2u, 0xb789u, 0x4feau, 0xbc4e1f2b9e76c1f7uL)), configuration?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa936b927u, 0x7537u, 0x59c6u, 0x89de33f36a9725abuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringOperationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45a8da0u, 0xe86u, 0x4d98u, 0x8ba4dd70d4b764d3uL)
        fun getTetheringCapability(networkAccountId: String): Int = memScoped {
            val h0 = hstringOf(networkAccountId)
            val out = alloc<IntVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics_6(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0x3ebcbaccu, 0xf8c3u, 0x405cu, 0x996470a1eeabe194uL)), h0, out.ptr))
            out.value
        }
    
        fun createFromNetworkAccountId(networkAccountId: String): windows.networking.networkoperators.NetworkOperatorTetheringManager? = memScoped {
            val h0 = hstringOf(networkAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics_7(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0x3ebcbaccu, 0xf8c3u, 0x405cu, 0x996470a1eeabe194uL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringManager(it) }
        }
    
        fun getTetheringCapabilityFromConnectionProfile(profile: windows.networking.connectivity.ConnectionProfile?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics2_6(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0x5b235412u, 0x35f0u, 0x49e7u, 0x9b0816d278fbaa42uL)), profile?.ptr, out.ptr))
            out.value
        }
    
        fun createFromConnectionProfile(profile: windows.networking.connectivity.ConnectionProfile?): windows.networking.networkoperators.NetworkOperatorTetheringManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics2_7(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0x5b235412u, 0x35f0u, 0x49e7u, 0x9b0816d278fbaa42uL)), profile?.ptr, out.ptr))
            out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringManager(it) }
        }
    
        fun createFromConnectionProfile(profile: windows.networking.connectivity.ConnectionProfile?, adapter: windows.networking.connectivity.NetworkAdapter?): windows.networking.networkoperators.NetworkOperatorTetheringManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics3_6(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0x8fdaadb6u, 0x4af9u, 0x4f21u, 0x9b58d53e9f24231euL)), profile?.ptr, adapter?.ptr, out.ptr))
            out.value?.let { windows.networking.networkoperators.NetworkOperatorTetheringManager(it) }
        }
    
        fun isNoConnectionsTimeoutEnabled(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiINetworkOperatorTetheringManagerStatics4_6(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0xb3b9f9d0u, 0xebffu, 0x46a4u, 0xa847d663d8b0977euL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun enableNoConnectionsTimeout(): Unit = memScoped {
            checkHresult(abiINetworkOperatorTetheringManagerStatics4_7(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0xb3b9f9d0u, 0xebffu, 0x46a4u, 0xa847d663d8b0977euL))))
            Unit
        }
    
        suspend fun enableNoConnectionsTimeoutAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiINetworkOperatorTetheringManagerStatics4_8(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0xb3b9f9d0u, 0xebffu, 0x46a4u, 0xa847d663d8b0977euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun disableNoConnectionsTimeout(): Unit = memScoped {
            checkHresult(abiINetworkOperatorTetheringManagerStatics4_9(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0xb3b9f9d0u, 0xebffu, 0x46a4u, 0xa847d663d8b0977euL))))
            Unit
        }
    
        suspend fun disableNoConnectionsTimeoutAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiINetworkOperatorTetheringManagerStatics4_10(factory("Windows.Networking.NetworkOperators.NetworkOperatorTetheringManager", guidOf(0xb3b9f9d0u, 0xebffu, 0x46a4u, 0xa847d663d8b0977euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiINetworkOperatorTetheringOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NetworkOperatorTetheringOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringOperationResult_6(ptr, out.ptr))
        out.value
    }
    val additionalErrorMessage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringOperationResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebd203a1u, 0x1bau, 0x476du, 0xb4b3bf3d12c8f80cuL)
    }
}

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetworkOperatorTetheringSessionAccessPointConfiguration_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class NetworkOperatorTetheringSessionAccessPointConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.NetworkOperators.NetworkOperatorTetheringSessionAccessPointConfiguration"))
    var ssid: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_7(ptr, h0))
        }
    var passphrase: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_9(ptr, h0))
        }
    fun isBandSupported(band: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_10(ptr, band, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun isBandSupportedAsync(band: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_11(ptr, band, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var band: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_13(ptr, value))
        }
    fun isAuthenticationKindSupported(authenticationKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_14(ptr, authenticationKind, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun isAuthenticationKindSupportedAsync(authenticationKind: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_15(ptr, authenticationKind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var authenticationKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_17(ptr, value))
        }
    var performancePriority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINetworkOperatorTetheringSessionAccessPointConfiguration_19(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcc1104u, 0x34b7u, 0x5212u, 0x858c59d97404920auL)
    }
}

object NetworkRegistrationState {
    const val None: Int = 0
    const val Deregistered: Int = 1
    const val Searching: Int = 2
    const val Home: Int = 3
    const val Roaming: Int = 4
    const val Partner: Int = 5
    const val Denied: Int = 6
}

object ProfileMediaType {
    const val Wlan: Int = 0
    const val Wwan: Int = 1
}

data class ProfileUsage(val usageInMegabytes: UInt, val lastSyncTime: windows.foundation.DateTime) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = usageInMegabytes
        lastSyncTime.write(shifted(memory, 8L))
    }

    companion object {
        fun read(memory: COpaquePointer): ProfileUsage = ProfileUsage(fieldAt<UIntVar>(memory, 0L).value, windows.foundation.DateTime.read(shifted(memory, 8L)))
    }
}

private fun abiIProvisionFromXmlDocumentResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvisionFromXmlDocumentResults_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProvisionFromXmlDocumentResults(ptr: COpaquePointer) : Inspectable(ptr) {
    val allElementsProvisioned: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProvisionFromXmlDocumentResults_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val provisionResultsXml: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProvisionFromXmlDocumentResults_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217700e0u, 0x8203u, 0x11dfu, 0xadb9f4ce462d9137uL)
    }
}

private fun abiIProvisionedProfile_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProvisionedProfile_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class ProvisionedProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    fun updateCost(value0: Int): Unit = memScoped {
        checkHresult(abiIProvisionedProfile_6(ptr, value0))
        Unit
    }
    fun updateUsage(value0: windows.networking.networkoperators.ProfileUsage): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIProvisionedProfile_7(ptr, byValue(s0, 16L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217700e0u, 0x8202u, 0x11dfu, 0xadb9f4ce462d9137uL)
    }
}

val IID_IAsyncOperation_ProvisionFromXmlDocumentResults: CValue<GUID> get() = guidOf(0x9f8fe338u, 0xc6b1u, 0x5614u, 0xa14f8977a77e17f2uL)

private fun abiIProvisioningAgent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProvisioningAgent_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIProvisioningAgentStaticMethods_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ProvisioningAgent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.NetworkOperators.ProvisioningAgent"))
    suspend fun provisionFromXmlDocumentAsync(provisioningXmlDocument: String): windows.networking.networkoperators.ProvisionFromXmlDocumentResults? {
        val operation = memScoped {
            val h0 = hstringOf(provisioningXmlDocument)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProvisioningAgent_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7a7eee1bu, 0x17f9u, 0x5a41u, 0x861bc30ea127d0f1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.ProvisionFromXmlDocumentResults(it) }
            }
        }
    }
    fun getProvisionedProfile(mediaType: Int, profileName: String): windows.networking.networkoperators.ProvisionedProfile? = memScoped {
        val h1 = hstringOf(profileName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProvisioningAgent_7(ptr, mediaType, h1, out.ptr))
        out.value?.let { windows.networking.networkoperators.ProvisionedProfile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x217700e0u, 0x8201u, 0x11dfu, 0xadb9f4ce462d9137uL)
        fun createFromNetworkAccountId(networkAccountId: String): windows.networking.networkoperators.ProvisioningAgent? = memScoped {
            val h0 = hstringOf(networkAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProvisioningAgentStaticMethods_6(factory("Windows.Networking.NetworkOperators.ProvisioningAgent", guidOf(0x217700e0u, 0x8101u, 0x11dfu, 0xadb9f4ce462d9137uL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.ProvisioningAgent(it) }
        }
    
    }
}

object TetheringCapability {
    const val Enabled: Int = 0
    const val DisabledByGroupPolicy: Int = 1
    const val DisabledByHardwareLimitation: Int = 2
    const val DisabledByOperator: Int = 3
    const val DisabledBySku: Int = 4
    const val DisabledByRequiredAppNotInstalled: Int = 5
    const val DisabledDueToUnknownCause: Int = 6
    const val DisabledBySystemCapability: Int = 7
}

private fun abiITetheringEntitlementCheckTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITetheringEntitlementCheckTriggerDetails_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITetheringEntitlementCheckTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TetheringEntitlementCheckTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val networkAccountId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITetheringEntitlementCheckTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun allowTethering(): Unit = memScoped {
        checkHresult(abiITetheringEntitlementCheckTriggerDetails_7(ptr))
        Unit
    }
    fun denyTethering(entitlementFailureReason: String): Unit = memScoped {
        val h0 = hstringOf(entitlementFailureReason)
        checkHresult(abiITetheringEntitlementCheckTriggerDetails_8(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c65e9du, 0x5926u, 0x41f3u, 0xa94eb50926fc421buL)
    }
}

object TetheringOperationStatus {
    const val Success: Int = 0
    const val Unknown: Int = 1
    const val MobileBroadbandDeviceOff: Int = 2
    const val WiFiDeviceOff: Int = 3
    const val EntitlementCheckTimeout: Int = 4
    const val EntitlementCheckFailure: Int = 5
    const val OperationInProgress: Int = 6
    const val BluetoothDeviceOff: Int = 7
    const val NetworkLimitedConnectivity: Int = 8
    const val AlreadyOn: Int = 9
    const val RadioRestriction: Int = 10
    const val BandInterference: Int = 11
}

object TetheringOperationalState {
    const val Unknown: Int = 0
    const val On: Int = 1
    const val Off: Int = 2
    const val InTransition: Int = 3
}

object TetheringWiFiAuthenticationKind {
    const val Wpa2: Int = 0
    const val Wpa3TransitionMode: Int = 1
    const val Wpa3: Int = 2
}

object TetheringWiFiBand {
    const val Auto: Int = 0
    const val TwoPointFourGigahertz: Int = 1
    const val FiveGigahertz: Int = 2
    const val SixGigahertz: Int = 3
}

object TetheringWiFiPerformancePriority {
    const val Default: Int = 0
    const val TetheringOverStation: Int = 1
}

object UiccAccessCondition {
    const val AlwaysAllowed: Int = 0
    const val Pin1: Int = 1
    const val Pin2: Int = 2
    const val Pin3: Int = 3
    const val Pin4: Int = 4
    const val Administrative5: Int = 5
    const val Administrative6: Int = 6
    const val NeverAllowed: Int = 7
}

object UiccAppKind {
    const val Unknown: Int = 0
    const val MF: Int = 1
    const val MFSim: Int = 2
    const val MFRuim: Int = 3
    const val USim: Int = 4
    const val CSim: Int = 5
    const val ISim: Int = 6
}

object UiccAppRecordKind {
    const val Unknown: Int = 0
    const val Transparent: Int = 1
    const val RecordOriented: Int = 2
}

private fun abiIUssdMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUssdMessage_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUssdMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUssdMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUssdMessageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UssdMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(messageText: String) : this(newUssdMessage0(messageText))
    var dataCodingScheme: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUssdMessage_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIUssdMessage_7(ptr, value))
        }
    var payloadAsText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUssdMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUssdMessage_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f9acf82u, 0x2004u, 0x4d5du, 0xbf812aba1b4be4a8uL)
    }
}

private fun newUssdMessage0(messageText: String): COpaquePointer = memScoped {
    val h0 = hstringOf(messageText)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUssdMessageFactory_6(factory("Windows.Networking.NetworkOperators.UssdMessage", guidOf(0x2f9acf82u, 0x1003u, 0x4d5du, 0xbf812aba1b4be4a8uL)), h0, out.ptr))
    out.value!!
}

private fun abiIUssdReply_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUssdReply_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UssdReply(ptr: COpaquePointer) : Inspectable(ptr) {
    val resultCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUssdReply_6(ptr, out.ptr))
        out.value
    }
    val message: windows.networking.networkoperators.UssdMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUssdReply_7(ptr, out.ptr))
        out.value?.let { windows.networking.networkoperators.UssdMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f9acf82u, 0x2005u, 0x4d5du, 0xbf812aba1b4be4a8uL)
    }
}

object UssdResultCode {
    const val NoActionRequired: Int = 0
    const val ActionRequired: Int = 1
    const val Terminated: Int = 2
    const val OtherLocalClient: Int = 3
    const val OperationNotSupported: Int = 4
    const val NetworkTimeout: Int = 5
}

val IID_IAsyncOperation_UssdReply: CValue<GUID> get() = guidOf(0x9dd0a063u, 0x6153u, 0x5afdu, 0x82888770ddcff2dbuL)

private fun abiIUssdSession_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUssdSession_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUssdSessionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUssdSessionStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UssdSession(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun sendMessageAndGetReplyAsync(message: windows.networking.networkoperators.UssdMessage?): windows.networking.networkoperators.UssdReply? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUssdSession_6(ptr, message?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9385bd8fu, 0x5e14u, 0x557au, 0xa7f163f33d9ecacfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.networkoperators.UssdReply(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIUssdSession_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f9acf82u, 0x2002u, 0x4d5du, 0xbf812aba1b4be4a8uL)
        fun createFromNetworkAccountId(networkAccountId: String): windows.networking.networkoperators.UssdSession? = memScoped {
            val h0 = hstringOf(networkAccountId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUssdSessionStatics_6(factory("Windows.Networking.NetworkOperators.UssdSession", guidOf(0x2f9acf82u, 0x1001u, 0x4d5du, 0xbf812aba1b4be4a8uL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.UssdSession(it) }
        }
    
        fun createFromNetworkInterfaceId(networkInterfaceId: String): windows.networking.networkoperators.UssdSession? = memScoped {
            val h0 = hstringOf(networkInterfaceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUssdSessionStatics_7(factory("Windows.Networking.NetworkOperators.UssdSession", guidOf(0x2f9acf82u, 0x1001u, 0x4d5du, 0xbf812aba1b4be4a8uL)), h0, out.ptr))
            out.value?.let { windows.networking.networkoperators.UssdSession(it) }
        }
    
    }
}

