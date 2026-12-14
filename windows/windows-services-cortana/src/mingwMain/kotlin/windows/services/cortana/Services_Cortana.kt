@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.cortana

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICortanaActionableInsights_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICortanaActionableInsights_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaActionableInsights_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICortanaActionableInsights_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICortanaActionableInsights_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICortanaActionableInsights_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICortanaActionableInsights_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICortanaActionableInsights_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICortanaActionableInsightsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaActionableInsightsStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CortanaActionableInsights(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICortanaActionableInsights_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun isAvailableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_7(ptr, out.ptr))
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
    suspend fun showInsightsForImageAsync(imageStream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = imageStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showInsightsForImageAsync(imageStream: Inspectable?, options: windows.services.cortana.CortanaActionableInsightsOptions?): Unit {
        val operation = memScoped {
            val q0 = imageStream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_9(ptr, q0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showInsightsForTextAsync(text: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_10(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showInsightsForTextAsync(text: String, options: windows.services.cortana.CortanaActionableInsightsOptions?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_11(ptr, h0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showInsightsAsync(datapackage: windows.applicationmodel.datatransfer.DataPackage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_12(ptr, datapackage?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showInsightsAsync(datapackage: windows.applicationmodel.datatransfer.DataPackage?, options: windows.services.cortana.CortanaActionableInsightsOptions?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsights_13(ptr, datapackage?.ptr, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x951ec6b1u, 0xfc83u, 0x586du, 0x8b842452c8981625uL)
        fun getDefault(): windows.services.cortana.CortanaActionableInsights? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsightsStatics_6(factory("Windows.Services.Cortana.CortanaActionableInsights", guidOf(0xb5ded412u, 0x9d2fu, 0x5cb5u, 0x9b05356a0b836c10uL)), out.ptr))
            out.value?.let { windows.services.cortana.CortanaActionableInsights(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.services.cortana.CortanaActionableInsights? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaActionableInsightsStatics_7(factory("Windows.Services.Cortana.CortanaActionableInsights", guidOf(0xb5ded412u, 0x9d2fu, 0x5cb5u, 0x9b05356a0b836c10uL)), user?.ptr, out.ptr))
            out.value?.let { windows.services.cortana.CortanaActionableInsights(it) }
        }
    
    }
}

private fun abiICortanaActionableInsightsOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaActionableInsightsOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaActionableInsightsOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaActionableInsightsOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CortanaActionableInsightsOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Services.Cortana.CortanaActionableInsightsOptions"))
    var contentSourceWebLink: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICortanaActionableInsightsOptions_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICortanaActionableInsightsOptions_7(ptr, value?.ptr))
        }
    var surroundingText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICortanaActionableInsightsOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICortanaActionableInsightsOptions_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaac2bbcfu, 0x9782u, 0x5420u, 0xb81e7ae56af31815uL)
    }
}

object CortanaPermission {
    const val BrowsingHistory: Int = 0
    const val Calendar: Int = 1
    const val CallHistory: Int = 2
    const val Contacts: Int = 3
    const val Email: Int = 4
    const val InputPersonalization: Int = 5
    const val Location: Int = 6
    const val Messaging: Int = 7
    const val Microphone: Int = 8
    const val Personalization: Int = 9
    const val PhoneCall: Int = 10
}

object CortanaPermissionsChangeResult {
    const val Success: Int = 0
    const val Unavailable: Int = 1
    const val DisabledByPolicy: Int = 2
}

private fun abiICortanaPermissionsManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_CortanaPermission: CValue<GUID> get() = guidOf(0x36a12eaeu, 0x2e24u, 0x5e07u, 0xbfd0344a92990916uL)

val IID_IIterator_CortanaPermission: CValue<GUID> get() = guidOf(0xf1ac33cu, 0x511au, 0x52e8u, 0xaf09d89f7004e8c5uL)

private fun abiIIterator_1_6_18045(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_18046(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_18047(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_CortanaPermission(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_18045(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18046(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18047(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1ac33cu, 0x511au, 0x52e8u, 0xaf09d89f7004e8c5uL)
    }
}

private fun abiIIterable_1_6_18048(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_CortanaPermission(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.services.cortana.IIterator_CortanaPermission? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18048(ptr, out.ptr))
        out.value?.let { windows.services.cortana.IIterator_CortanaPermission(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36a12eaeu, 0x2e24u, 0x5e07u, 0xbfd0344a92990916uL)
    }
}

private fun abiICortanaPermissionsManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_CortanaPermissionsChangeResult: CValue<GUID> get() = guidOf(0x838a3dd0u, 0xf0a3u, 0x508fu, 0x846ad3c19e4fe7a0uL)

private fun abiICortanaPermissionsManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICortanaPermissionsManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICortanaPermissionsManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CortanaPermissionsManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isSupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICortanaPermissionsManager_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun arePermissionsGrantedAsync(permissions: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = permissions?.let { query(it.ptr, guidOf(0x36a12eaeu, 0x2e24u, 0x5e07u, 0xbfd0344a92990916uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaPermissionsManager_7(ptr, q0, out.ptr))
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
    suspend fun grantPermissionsAsync(permissions: Inspectable?): Int {
        val operation = memScoped {
            val q0 = permissions?.let { query(it.ptr, guidOf(0x36a12eaeu, 0x2e24u, 0x5e07u, 0xbfd0344a92990916uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaPermissionsManager_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xec1c6586u, 0x5e0du, 0x5bc0u, 0xb84f20052c5ac7a9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun revokePermissionsAsync(permissions: Inspectable?): Int {
        val operation = memScoped {
            val q0 = permissions?.let { query(it.ptr, guidOf(0x36a12eaeu, 0x2e24u, 0x5e07u, 0xbfd0344a92990916uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaPermissionsManager_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xec1c6586u, 0x5e0du, 0x5bc0u, 0xb84f20052c5ac7a9uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x191330e0u, 0x8695u, 0x438au, 0x95453da4e822ddb4uL)
        fun getDefault(): windows.services.cortana.CortanaPermissionsManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaPermissionsManagerStatics_6(factory("Windows.Services.Cortana.CortanaPermissionsManager", guidOf(0x76b1e67au, 0xb045u, 0x4414u, 0x9d6d2ad3a5fe3a7euL)), out.ptr))
            out.value?.let { windows.services.cortana.CortanaPermissionsManager(it) }
        }
    
    }
}

private fun abiICortanaSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaSettings_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICortanaSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICortanaSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CortanaSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasUserConsentToVoiceActivation: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICortanaSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isVoiceActivationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICortanaSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICortanaSettings_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54d571a7u, 0x8062u, 0x40f4u, 0xabe7dedfd697b019uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiICortanaSettingsStatics_6(factory("Windows.Services.Cortana.CortanaSettings", guidOf(0x8b2ccd7eu, 0x2ec0u, 0x446du, 0x928533f07ce8ac04uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getDefault(): windows.services.cortana.CortanaSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICortanaSettingsStatics_7(factory("Windows.Services.Cortana.CortanaSettings", guidOf(0x8b2ccd7eu, 0x2ec0u, 0x446du, 0x928533f07ce8ac04uL)), out.ptr))
            out.value?.let { windows.services.cortana.CortanaSettings(it) }
        }
    
    }
}

