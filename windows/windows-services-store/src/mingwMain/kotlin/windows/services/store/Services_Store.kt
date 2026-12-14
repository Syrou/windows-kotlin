@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.store

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIStoreAcquireLicenseResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAcquireLicenseResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreAcquireLicenseResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val storePackageLicense: windows.services.store.StorePackageLicense? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAcquireLicenseResult_6(ptr, out.ptr))
        out.value?.let { windows.services.store.StorePackageLicense(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreAcquireLicenseResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbd7946du, 0xf040u, 0x4cb3u, 0x9a3929bcecdbe22duL)
    }
}

private fun abiIStoreAppLicense_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_StoreLicense: CValue<GUID> get() = guidOf(0x7d0d74f5u, 0x4020u, 0x54aau, 0x9f3d0f17127acddfuL)

private fun abiIMapView_2_6_18316(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_18317(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_18318(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_StoreLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.services.store.StoreLicense? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18316(ptr, h0, out.ptr))
        out.value?.let { windows.services.store.StoreLicense(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18317(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18318(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d0d74f5u, 0x4020u, 0x54aau, 0x9f3d0f17127acddfuL)
    }
}

private fun abiIStoreAppLicense_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAppLicense2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreAppLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    val skuStoreId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAppLicense_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreAppLicense_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTrial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreAppLicense_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreAppLicense_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAppLicense_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val addOnLicenses: windows.services.store.IMapView_String_StoreLicense? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAppLicense_11(ptr, out.ptr))
        out.value?.let { windows.services.store.IMapView_String_StoreLicense(it) }
    }
    val trialTimeRemaining: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreAppLicense_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val isTrialOwnedByThisUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreAppLicense_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val trialUniqueId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAppLicense_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isDiscLicense: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreAppLicense2_6(query(this@StoreAppLicense.ptr, guidOf(0xb4666e91u, 0x4443u, 0x40b3u, 0x993f28904435bdc6uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf389f9deu, 0x73c0u, 0x45ceu, 0x9babb2fe3e5eafd3uL)
    }
}

private fun abiIStoreAvailability_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAvailability_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAvailability_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAvailability_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorePurchaseResult: CValue<GUID> get() = guidOf(0x33d8cc30u, 0x78f5u, 0x5f81u, 0xaa2da4fa2a3b1c68uL)

private fun abiIStoreAvailability_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreAvailability_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StoreAvailability(ptr: COpaquePointer) : Inspectable(ptr) {
    val storeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAvailability_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val endDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreAvailability_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val price: windows.services.store.StorePrice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAvailability_8(ptr, out.ptr))
        out.value?.let { windows.services.store.StorePrice(it) }
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreAvailability_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun requestPurchaseAsync(): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreAvailability_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    suspend fun requestPurchaseAsync(storePurchaseProperties: windows.services.store.StorePurchaseProperties?): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreAvailability_11(ptr, storePurchaseProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa060325u, 0xffdu, 0x4493u, 0xad43f1f9918f69fauL)
    }
}

private fun abiIStoreCanAcquireLicenseResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCanAcquireLicenseResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCanAcquireLicenseResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreCanAcquireLicenseResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreCanAcquireLicenseResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val licensableSku: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreCanAcquireLicenseResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreCanAcquireLicenseResult_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a693db3u, 0x88u, 0x482fu, 0x86d5bd46522663aduL)
    }
}

object StoreCanLicenseStatus {
    const val NotLicensableToUser: Int = 0
    const val Licensable: Int = 1
    const val LicenseActionNotApplicableToProduct: Int = 2
    const val NetworkError: Int = 3
    const val ServerError: Int = 4
}

private fun abiIStoreCollectionData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreCollectionData_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreCollectionData(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTrial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreCollectionData_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val campaignId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreCollectionData_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val developerOfferId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreCollectionData_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val acquiredDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreCollectionData_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val startDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreCollectionData_10(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val endDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreCollectionData_11(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val trialTimeRemaining: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreCollectionData_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreCollectionData_13(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8aa4c3b3u, 0x5bb3u, 0x441au, 0x2ab44dab73d5ce67uL)
    }
}

private fun abiIStoreConsumableResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConsumableResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConsumableResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreConsumableResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreConsumableResult_6(ptr, out.ptr))
        out.value
    }
    val balanceRemaining: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreConsumableResult_8(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreConsumableResult_9(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea5dab72u, 0x6a00u, 0x4052u, 0xbe5bbfdab4433352uL)
    }
}

object StoreConsumableStatus {
    const val Succeeded: Int = 0
    const val InsufficentQuantity: Int = 1
    const val NetworkError: Int = 2
    const val ServerError: Int = 3
}

private fun abiIStoreContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIStoreContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStoreContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_StoreAppLicense: CValue<GUID> get() = guidOf(0x3866370bu, 0xafc6u, 0x5d01u, 0x84c24574628de539uL)

private fun abiIStoreContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StoreProductResult: CValue<GUID> get() = guidOf(0x9e61e86bu, 0x6afbu, 0x50aeu, 0xafc1c59f545108dduL)

private fun abiIStoreContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_18349(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_18350(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_18351(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18349(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18350(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18351(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_18352(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.services.store.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18352(ptr, out.ptr))
        out.value?.let { windows.services.store.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_StoreProductQueryResult: CValue<GUID> get() = guidOf(0x9699e7bbu, 0xea1fu, 0x5e03u, 0x9439c80e6977b711uL)

private fun abiIStoreContext_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStoreContext_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StoreProductPagedQueryResult: CValue<GUID> get() = guidOf(0x3079e7dbu, 0x1ba4u, 0x5b9eu, 0x856a6576bf7f9c8auL)

private fun abiIStoreContext_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIStoreContext_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IAsyncOperation_StoreConsumableResult: CValue<GUID> get() = guidOf(0x873c497bu, 0xc3f7u, 0x5657u, 0xb9213e58ce48ee50uL)

private fun abiIStoreContext_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StoreAcquireLicenseResult: CValue<GUID> get() = guidOf(0xdd6c4705u, 0xa76cu, 0x528eu, 0x99a5cdd13197d4cfuL)

private fun abiIStoreContext_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_StorePackageUpdate: CValue<GUID> get() = guidOf(0xac66c33u, 0x45b8u, 0x546bu, 0xaaafd58d62a4c5c5uL)

private fun abiIStoreContext_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_18363(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18364(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorePackageUpdate(ptr: COpaquePointer) : ComVector<windows.services.store.StorePackageUpdate?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StorePackageUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StorePackageUpdate(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x971c3ea6u, 0x4388u, 0x5a38u, 0xae134929b6d6d780uL)
    }
}

val IID_IIterable_StorePackageUpdate: CValue<GUID> get() = guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)

val IID_IIterator_StorePackageUpdate: CValue<GUID> get() = guidOf(0xb75dd77bu, 0x87cau, 0x5956u, 0x890284e9ffc97d83uL)

class IIterator_StorePackageUpdate(ptr: COpaquePointer) : ComIterator<windows.services.store.StorePackageUpdate?>(ptr) {
    override val current: windows.services.store.StorePackageUpdate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18349(ptr, out.ptr))
        out.value?.let { windows.services.store.StorePackageUpdate(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18350(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18351(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb75dd77bu, 0x87cau, 0x5956u, 0x890284e9ffc97d83uL)
    }
}

class IIterable_StorePackageUpdate(ptr: COpaquePointer) : ComIterable<windows.services.store.StorePackageUpdate?>(ptr) {
    override fun first(): windows.services.store.IIterator_StorePackageUpdate? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18352(ptr, out.ptr))
        out.value?.let { windows.services.store.IIterator_StorePackageUpdate(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)
    }
}

val IID_IAsyncOperationWithProgress_StorePackageUpdateResult_StorePackageUpdateStatus: CValue<GUID> get() = guidOf(0x42c436cau, 0x51f7u, 0x50b2u, 0x8fe47b754062e6ebuL)

private fun abiIStoreContext_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStoreContext3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreContext3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StoreCanAcquireLicenseResult: CValue<GUID> get() = guidOf(0x71ae9f6eu, 0xd10u, 0x5bdbu, 0xb4419312e3d2efc2uL)

private fun abiIStoreContext3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_IVectorView_StoreQueueItem: CValue<GUID> get() = guidOf(0x1346377du, 0x4d6fu, 0x5999u, 0x9a6e9c8fbf6f38a2uL)

private fun abiIStoreContext3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StoreQueueItem(ptr: COpaquePointer) : ComVector<windows.services.store.StoreQueueItem?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StoreQueueItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StoreQueueItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2d3e99fu, 0xd3acu, 0x577du, 0xb977fdb667d20defuL)
    }
}

private fun abiIStoreContext3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIStoreContext3_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StoreUninstallStorePackageResult: CValue<GUID> get() = guidOf(0x55aa82fdu, 0xce55u, 0x550au, 0x95ec0554b1915208uL)

private fun abiIStoreContext3_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_StoreRateAndReviewResult: CValue<GUID> get() = guidOf(0x844673ecu, 0x3402u, 0x5a20u, 0xbecfe92c3f9681eauL)

private fun abiIStoreContext4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_StoreQueueItem: CValue<GUID> get() = guidOf(0x68eb92e6u, 0x3cc6u, 0x5259u, 0x9a05bd7f8d9fb8dauL)

val IID_IIterator_StoreQueueItem: CValue<GUID> get() = guidOf(0x907dd469u, 0x85b9u, 0x52e7u, 0xb52f7310a44745efuL)

class IIterator_StoreQueueItem(ptr: COpaquePointer) : ComIterator<windows.services.store.StoreQueueItem?>(ptr) {
    override val current: windows.services.store.StoreQueueItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18349(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreQueueItem(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18350(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18351(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x907dd469u, 0x85b9u, 0x52e7u, 0xb52f7310a44745efuL)
    }
}

class IIterable_StoreQueueItem(ptr: COpaquePointer) : ComIterable<windows.services.store.StoreQueueItem?>(ptr) {
    override fun first(): windows.services.store.IIterator_StoreQueueItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18352(ptr, out.ptr))
        out.value?.let { windows.services.store.IIterator_StoreQueueItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68eb92e6u, 0x3cc6u, 0x5259u, 0x9a05bd7f8d9fb8dauL)
    }
}

private fun abiIStoreContext4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContext5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreContextStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreContextStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StoreContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreContext_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun onOfflineLicensesChanged(handler: (windows.services.store.StoreContext?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xd5a00ac7u, 0x82du, 0x547cu, 0xa04b2540c1cde97auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.store.StoreContext(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getCustomerPurchaseIdAsync(serviceTicket: String, publisherUserId: String): String {
        val operation = memScoped {
            val h0 = hstringOf(serviceTicket)
            val h1 = hstringOf(publisherUserId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_9(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getCustomerCollectionsIdAsync(serviceTicket: String, publisherUserId: String): String {
        val operation = memScoped {
            val h0 = hstringOf(serviceTicket)
            val h1 = hstringOf(publisherUserId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_10(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                takeHstring(out.value)
            }
        }
    }
    suspend fun getAppLicenseAsync(): windows.services.store.StoreAppLicense? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xceff1e09u, 0xe506u, 0x50adu, 0xa90852038c256552uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreAppLicense(it) }
            }
        }
    }
    suspend fun getStoreProductForCurrentAppAsync(): windows.services.store.StoreProductResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeb93e936u, 0xd515u, 0x5414u, 0x9d15f050c0b8f521uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductResult(it) }
            }
        }
    }
    suspend fun getStoreProductsAsync(productKinds: Inspectable?, storeIds: Inspectable?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q1 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_13(ptr, q0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun getAssociatedStoreProductsAsync(productKinds: Inspectable?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun getAssociatedStoreProductsWithPagingAsync(productKinds: Inspectable?, maxItemsToRetrievePerPage: UInt): windows.services.store.StoreProductPagedQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_15(ptr, q0, maxItemsToRetrievePerPage, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe786321fu, 0xb791u, 0x5e38u, 0x8bc498cb287d1085uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductPagedQueryResult(it) }
            }
        }
    }
    suspend fun getUserCollectionAsync(productKinds: Inspectable?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun getUserCollectionWithPagingAsync(productKinds: Inspectable?, maxItemsToRetrievePerPage: UInt): windows.services.store.StoreProductPagedQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_17(ptr, q0, maxItemsToRetrievePerPage, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe786321fu, 0xb791u, 0x5e38u, 0x8bc498cb287d1085uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductPagedQueryResult(it) }
            }
        }
    }
    suspend fun getConsumableBalanceRemainingAsync(productStoreId: String): windows.services.store.StoreConsumableResult? {
        val operation = memScoped {
            val h0 = hstringOf(productStoreId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_19(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3f2bb178u, 0x3c4eu, 0x56edu, 0x86a5ad13797cfbfduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreConsumableResult(it) }
            }
        }
    }
    suspend fun acquireStoreLicenseForOptionalPackageAsync(optionalPackage: windows.applicationmodel.Package?): windows.services.store.StoreAcquireLicenseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_20(ptr, optionalPackage?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6987c97cu, 0x2c19u, 0x5f44u, 0xb5ac37393f3c1a4auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreAcquireLicenseResult(it) }
            }
        }
    }
    suspend fun requestPurchaseAsync(storeId: String): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_21(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    suspend fun requestPurchaseAsync(storeId: String, storePurchaseProperties: windows.services.store.StorePurchaseProperties?): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_22(ptr, h0, storePurchaseProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    suspend fun getAppAndOptionalStorePackageUpdatesAsync(): windows.services.store.IVectorView_StorePackageUpdate? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf8491bcdu, 0x2db5u, 0x58e0u, 0x8c4744e6eb10c12duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.IVectorView_StorePackageUpdate(it) }
            }
        }
    }
    suspend fun requestDownloadStorePackageUpdatesAsync(storePackageUpdates: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storePackageUpdates?.let { query(it.ptr, guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_24(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun requestDownloadAndInstallStorePackageUpdatesAsync(storePackageUpdates: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storePackageUpdates?.let { query(it.ptr, guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_25(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun requestDownloadAndInstallStorePackagesAsync(storeIds: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext_26(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun findStoreProductForPackageAsync(productKinds: Inspectable?, `package`: windows.applicationmodel.Package?): windows.services.store.StoreProductResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext2_6(query(this@StoreContext.ptr, guidOf(0x18bc54dau, 0x7bd9u, 0x452cu, 0x91163bbd06ffc63auL)), q0, `package`?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xeb93e936u, 0xd515u, 0x5414u, 0x9d15f050c0b8f521uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductResult(it) }
            }
        }
    }
    val canSilentlyDownloadStorePackageUpdates: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreContext3_6(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), out.ptr))
        out.value.toInt() != 0
    }
    suspend fun trySilentDownloadStorePackageUpdatesAsync(storePackageUpdates: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storePackageUpdates?.let { query(it.ptr, guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_7(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun trySilentDownloadAndInstallStorePackageUpdatesAsync(storePackageUpdates: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storePackageUpdates?.let { query(it.ptr, guidOf(0x6b076c51u, 0x849eu, 0x5ec5u, 0xaed59b0585591902uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_8(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun canAcquireStoreLicenseForOptionalPackageAsync(optionalPackage: windows.applicationmodel.Package?): windows.services.store.StoreCanAcquireLicenseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_9(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), optionalPackage?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x572a21d0u, 0x7150u, 0x50bau, 0xa558d91dffec1a24uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreCanAcquireLicenseResult(it) }
            }
        }
    }
    suspend fun canAcquireStoreLicenseAsync(productStoreId: String): windows.services.store.StoreCanAcquireLicenseResult? {
        val operation = memScoped {
            val h0 = hstringOf(productStoreId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_10(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x572a21d0u, 0x7150u, 0x50bau, 0xa558d91dffec1a24uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreCanAcquireLicenseResult(it) }
            }
        }
    }
    suspend fun getStoreProductsAsync(productKinds: Inspectable?, storeIds: Inspectable?, storeProductOptions: windows.services.store.StoreProductOptions?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val q1 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_11(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, q1, storeProductOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun getAssociatedStoreQueueItemsAsync(): windows.services.store.IVectorView_StoreQueueItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_12(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x776b0864u, 0xb93du, 0x5669u, 0xa75d70a29325e919uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.IVectorView_StoreQueueItem(it) }
            }
        }
    }
    suspend fun getStoreQueueItemsAsync(storeIds: Inspectable?): windows.services.store.IVectorView_StoreQueueItem? {
        val operation = memScoped {
            val q0 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_13(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x776b0864u, 0xb93du, 0x5669u, 0xa75d70a29325e919uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.IVectorView_StoreQueueItem(it) }
            }
        }
    }
    suspend fun requestDownloadAndInstallStorePackagesAsync(storeIds: Inspectable?, storePackageInstallOptions: windows.services.store.StorePackageInstallOptions?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_14(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, storePackageInstallOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun downloadAndInstallStorePackagesAsync(storeIds: Inspectable?): windows.services.store.StorePackageUpdateResult? {
        val operation = memScoped {
            val q0 = storeIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_15(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xb3be0c8bu, 0xef1du, 0x56dcu, 0x85474da06ea563dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.services.store.StorePackageUpdateResult(it) }
            }
        }
    }
    suspend fun requestUninstallStorePackageAsync(`package`: windows.applicationmodel.Package?): windows.services.store.StoreUninstallStorePackageResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_16(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), `package`?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc4de9fb6u, 0x1fd9u, 0x5229u, 0x8818ba65751db046uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreUninstallStorePackageResult(it) }
            }
        }
    }
    suspend fun requestUninstallStorePackageByStoreIdAsync(storeId: String): windows.services.store.StoreUninstallStorePackageResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_17(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc4de9fb6u, 0x1fd9u, 0x5229u, 0x8818ba65751db046uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreUninstallStorePackageResult(it) }
            }
        }
    }
    suspend fun uninstallStorePackageAsync(`package`: windows.applicationmodel.Package?): windows.services.store.StoreUninstallStorePackageResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_18(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), `package`?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc4de9fb6u, 0x1fd9u, 0x5229u, 0x8818ba65751db046uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreUninstallStorePackageResult(it) }
            }
        }
    }
    suspend fun uninstallStorePackageByStoreIdAsync(storeId: String): windows.services.store.StoreUninstallStorePackageResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext3_19(query(this@StoreContext.ptr, guidOf(0xe26226cau, 0x1a01u, 0x4730u, 0x85a6ecc896e4ae38uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc4de9fb6u, 0x1fd9u, 0x5229u, 0x8818ba65751db046uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreUninstallStorePackageResult(it) }
            }
        }
    }
    suspend fun requestRateAndReviewAppAsync(): windows.services.store.StoreRateAndReviewResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext4_6(query(this@StoreContext.ptr, guidOf(0xaf9c6f69u, 0xbea1u, 0x4bf4u, 0x8e74ae03e206c6b0uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee12d599u, 0x9dbdu, 0x5e46u, 0xa46f0223b8492761uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreRateAndReviewResult(it) }
            }
        }
    }
    suspend fun setInstallOrderForAssociatedStoreQueueItemsAsync(items: Inspectable?): windows.services.store.IVectorView_StoreQueueItem? {
        val operation = memScoped {
            val q0 = items?.let { query(it.ptr, guidOf(0x68eb92e6u, 0x3cc6u, 0x5259u, 0x9a05bd7f8d9fb8dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext4_7(query(this@StoreContext.ptr, guidOf(0xaf9c6f69u, 0xbea1u, 0x4bf4u, 0x8e74ae03e206c6b0uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x776b0864u, 0xb93du, 0x5669u, 0xa75d70a29325e919uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.IVectorView_StoreQueueItem(it) }
            }
        }
    }
    suspend fun getUserPurchaseHistoryAsync(productKinds: Inspectable?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = productKinds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext5_6(query(this@StoreContext.ptr, guidOf(0x6de6c52bu, 0xc43au, 0x5953u, 0xb39a71643c57d96euL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun getAssociatedStoreProductsByInAppOfferTokenAsync(inAppOfferTokens: Inspectable?): windows.services.store.StoreProductQueryResult? {
        val operation = memScoped {
            val q0 = inAppOfferTokens?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext5_7(query(this@StoreContext.ptr, guidOf(0x6de6c52bu, 0xc43au, 0x5953u, 0xb39a71643c57d96euL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2f4a42cu, 0x458u, 0x58d6u, 0x923cb44ba8ef2222uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductQueryResult(it) }
            }
        }
    }
    suspend fun requestPurchaseByInAppOfferTokenAsync(inAppOfferToken: String): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val h0 = hstringOf(inAppOfferToken)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContext5_8(query(this@StoreContext.ptr, guidOf(0x6de6c52bu, 0xc43au, 0x5953u, 0xb39a71643c57d96euL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac98b6beu, 0xf4fdu, 0x4912u, 0xbabd5035e5e8bcabuL)
        fun getDefault(): windows.services.store.StoreContext? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContextStatics_6(factory("Windows.Services.Store.StoreContext", guidOf(0x9c06ee5fu, 0x15c0u, 0x4e72u, 0x9330d6191cebd19cuL)), out.ptr))
            out.value?.let { windows.services.store.StoreContext(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.services.store.StoreContext? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreContextStatics_7(factory("Windows.Services.Store.StoreContext", guidOf(0x9c06ee5fu, 0x15c0u, 0x4e72u, 0x9330d6191cebd19cuL)), user?.ptr, out.ptr))
            out.value?.let { windows.services.store.StoreContext(it) }
        }
    
    }
}

object StoreDurationUnit {
    const val Minute: Int = 0
    const val Hour: Int = 1
    const val Day: Int = 2
    const val Week: Int = 3
    const val Month: Int = 4
    const val Year: Int = 5
}

private fun abiIStoreImage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreImage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreImage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreImage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreImage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreImage(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreImage_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val imagePurposeTag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreImage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreImage_8(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreImage_9(ptr, out.ptr))
        out.value
    }
    val caption: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreImage_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81fd248u, 0xadb4u, 0x4b64u, 0xa993784789926ed5uL)
    }
}

private fun abiIStoreLicense_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreLicense_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreLicense_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreLicense_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreLicense_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    val skuStoreId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreLicense_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreLicense_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreLicense_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreLicense_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val inAppOfferToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreLicense_10(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26dc9579u, 0x4c4fu, 0x4f30u, 0xbc89649f60e36055uL)
    }
}

private fun abiIStorePackageInstallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePackageInstallOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class StorePackageInstallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Services.Store.StorePackageInstallOptions"))
    var allowForcedAppRestart: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorePackageInstallOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStorePackageInstallOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d3d630cu, 0xccdu, 0x44ddu, 0x8c5980810a729973uL)
    }
}

private fun abiIStorePackageLicense_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePackageLicense_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePackageLicense_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_18405(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class StorePackageLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onLicenseLost(handler: (windows.services.store.StorePackageLicense?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x6c59d637u, 0x2970u, 0x5f64u, 0x9511d39ac245bc94uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.store.StorePackageLicense(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePackageLicense_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val isValid: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorePackageLicense_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun releaseLicense(): Unit = memScoped {
        checkHresult(abiIStorePackageLicense_10(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_18405(query(this@StorePackageLicense.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc465714u, 0x14e1u, 0x4973u, 0xbd14f77724271e99uL)
    }
}

private fun abiIStorePackageUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePackageUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePackageUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    val `package`: windows.applicationmodel.Package? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePackageUpdate_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.Package(it) }
    }
    val mandatory: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorePackageUpdate_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x140fa150u, 0x3cbfu, 0x4a35u, 0xb91f48271c31b072uL)
    }
}

private fun abiIStorePackageUpdateResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StorePackageUpdateStatus: CValue<GUID> get() = guidOf(0x68e2f036u, 0x4982u, 0x55e3u, 0x8c0f9bf4e69aa45auL)

class IVectorView_StorePackageUpdateStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68e2f036u, 0x4982u, 0x55e3u, 0x8c0f9bf4e69aa45auL)
    }
}

private fun abiIStorePackageUpdateResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StoreQueueItem: CValue<GUID> get() = guidOf(0xb2d3e99fu, 0xd3acu, 0x577du, 0xb977fdb667d20defuL)

private fun abiIStorePackageUpdateResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePackageUpdateResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val overallState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorePackageUpdateResult_6(ptr, out.ptr))
        out.value
    }
    val storePackageUpdateStatuses: windows.services.store.IVectorView_StorePackageUpdateStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePackageUpdateResult_7(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StorePackageUpdateStatus(it) }
    }
    val storeQueueItems: windows.services.store.IVectorView_StoreQueueItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePackageUpdateResult2_6(query(this@StorePackageUpdateResult.ptr, guidOf(0x71d012eu, 0xbc62u, 0x4f2eu, 0x87ea99d801aeaf98uL)), out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreQueueItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79142edu, 0x61f9u, 0x4893u, 0xb4fecf191603af7buL)
    }
}

object StorePackageUpdateState {
    const val Pending: Int = 0
    const val Downloading: Int = 1
    const val Deploying: Int = 2
    const val Completed: Int = 3
    const val Canceled: Int = 4
    const val OtherError: Int = 5
    const val ErrorLowBattery: Int = 6
    const val ErrorWiFiRecommended: Int = 7
    const val ErrorWiFiRequired: Int = 8
}

private fun abiIStorePrice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePrice2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePrice(ptr: COpaquePointer) : Inspectable(ptr) {
    val formattedBasePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val formattedPrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isOnSale: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorePrice_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val saleEndDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorePrice_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val currencyCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val formattedRecurrencePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val unformattedBasePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice2_6(query(this@StorePrice.ptr, guidOf(0xf711573cu, 0x40e6u, 0x5641u, 0xb063f1df42b2b12auL)), out.ptr))
        takeHstring(out.value)
    }
    val unformattedPrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice2_7(query(this@StorePrice.ptr, guidOf(0xf711573cu, 0x40e6u, 0x5641u, 0xb063f1df42b2b12auL)), out.ptr))
        takeHstring(out.value)
    }
    val unformattedRecurrencePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePrice2_8(query(this@StorePrice.ptr, guidOf(0xf711573cu, 0x40e6u, 0x5641u, 0xb063f1df42b2b12auL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55ba94c4u, 0x15f1u, 0x407cu, 0x8f06006380f4df0buL)
    }
}

private fun abiIStoreProduct_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIStoreProduct_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StoreImage: CValue<GUID> get() = guidOf(0x7e1ceaceu, 0x82bdu, 0x5db3u, 0x8f359bf0c88ef839uL)

class IVectorView_StoreImage(ptr: COpaquePointer) : ComVector<windows.services.store.StoreImage?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StoreImage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StoreImage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e1ceaceu, 0x82bdu, 0x5db3u, 0x8f359bf0c88ef839uL)
    }
}

private fun abiIStoreProduct_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StoreVideo: CValue<GUID> get() = guidOf(0x6e31fca5u, 0x119eu, 0x5799u, 0xa51bcd6addecd870uL)

class IVectorView_StoreVideo(ptr: COpaquePointer) : ComVector<windows.services.store.StoreVideo?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StoreVideo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StoreVideo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e31fca5u, 0x119eu, 0x5799u, 0xa51bcd6addecd870uL)
    }
}

private fun abiIStoreProduct_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StoreSku: CValue<GUID> get() = guidOf(0x407c4593u, 0x63du, 0x5c9bu, 0xb8e0949fe1387963uL)

class IVectorView_StoreSku(ptr: COpaquePointer) : ComVector<windows.services.store.StoreSku?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StoreSku? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StoreSku(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x407c4593u, 0x63du, 0x5c9bu, 0xb8e0949fe1387963uL)
    }
}

private fun abiIStoreProduct_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIStoreProduct_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProduct_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreProduct_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreProduct(ptr: COpaquePointer) : Inspectable(ptr) {
    val storeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val productKind: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hasDigitalDownload: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreProduct_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val keywords: windows.services.store.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_12(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_String(it) }
    }
    val images: windows.services.store.IVectorView_StoreImage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_13(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreImage(it) }
    }
    val videos: windows.services.store.IVectorView_StoreVideo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_14(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreVideo(it) }
    }
    val skus: windows.services.store.IVectorView_StoreSku? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_15(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreSku(it) }
    }
    val isInUserCollection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreProduct_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val price: windows.services.store.StorePrice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_17(ptr, out.ptr))
        out.value?.let { windows.services.store.StorePrice(it) }
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val linkUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_19(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    suspend fun getIsAnySkuInstalledAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreProduct_20(ptr, out.ptr))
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
    suspend fun requestPurchaseAsync(): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreProduct_21(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    suspend fun requestPurchaseAsync(storePurchaseProperties: windows.services.store.StorePurchaseProperties?): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreProduct_22(ptr, storePurchaseProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    val inAppOfferToken: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProduct_23(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x320e2c52u, 0xd760u, 0x450au, 0xa42b67d1e901ac90uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_18438(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_18439(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_8_18440(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_18441(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_18442(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_18443(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_18444(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_18445(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_18446(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_18438(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_18439(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.services.store.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_18440(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_18441(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_18442(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_18443(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_18444(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_18445(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_18446(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIStoreProductOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreProductOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Services.Store.StoreProductOptions"))
    val actionFilters: windows.services.store.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProductOptions_6(ptr, out.ptr))
        out.value?.let { windows.services.store.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b34a0f9u, 0xa113u, 0x4811u, 0x832616199c927f31uL)
    }
}

val IID_IMapView_String_StoreProduct: CValue<GUID> get() = guidOf(0xdbaac6e5u, 0x61a4u, 0x5c88u, 0xb5d83a3e161c3e4auL)

class IMapView_String_StoreProduct(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.services.store.StoreProduct? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18316(ptr, h0, out.ptr))
        out.value?.let { windows.services.store.StoreProduct(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18317(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18318(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbaac6e5u, 0x61a4u, 0x5c88u, 0xb5d83a3e161c3e4auL)
    }
}

private fun abiIStoreProductPagedQueryResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProductPagedQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProductPagedQueryResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProductPagedQueryResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreProductPagedQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val products: windows.services.store.IMapView_String_StoreProduct? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProductPagedQueryResult_6(ptr, out.ptr))
        out.value?.let { windows.services.store.IMapView_String_StoreProduct(it) }
    }
    val hasMoreResults: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreProductPagedQueryResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreProductPagedQueryResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }
    suspend fun getNextAsync(): windows.services.store.StoreProductPagedQueryResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreProductPagedQueryResult_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe786321fu, 0xb791u, 0x5e38u, 0x8bc498cb287d1085uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StoreProductPagedQueryResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc92718c5u, 0x4dd5u, 0x4869u, 0xa462ecc6872e43c5uL)
    }
}

private fun abiIStoreProductQueryResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProductQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreProductQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val products: windows.services.store.IMapView_String_StoreProduct? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProductQueryResult_6(ptr, out.ptr))
        out.value?.let { windows.services.store.IMapView_String_StoreProduct(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreProductQueryResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd805e6c5u, 0xd456u, 0x4ff6u, 0x80499076d5165f73uL)
    }
}

private fun abiIStoreProductResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreProductResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreProductResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val product: windows.services.store.StoreProduct? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreProductResult_6(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreProduct(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreProductResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7674f73u, 0x3c87u, 0x4ee1u, 0x8201f428359bd3afuL)
    }
}

private fun abiIStorePurchaseProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePurchaseProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePurchaseProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePurchaseProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePurchasePropertiesFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StorePurchaseProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newStorePurchaseProperties0(name))
    constructor() : this(activate("Windows.Services.Store.StorePurchaseProperties"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePurchaseProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorePurchaseProperties_7(ptr, h0))
        }
    var extendedJsonData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePurchaseProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIStorePurchaseProperties_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x836278f3u, 0xff87u, 0x4364u, 0xa5b4fd2153ebe43buL)
    }
}

private fun newStorePurchaseProperties0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStorePurchasePropertiesFactory_6(factory("Windows.Services.Store.StorePurchaseProperties", guidOf(0xa768f59eu, 0xfefdu, 0x489fu, 0x9a1722a593e68b9duL)), h0, out.ptr))
    out.value!!
}

private fun abiIStorePurchaseResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePurchaseResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePurchaseResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorePurchaseResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStorePurchaseResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadd28552u, 0xf96au, 0x463du, 0xa7bbc20b4fca6952uL)
    }
}

object StorePurchaseStatus {
    const val Succeeded: Int = 0
    const val AlreadyPurchased: Int = 1
    const val NotPurchased: Int = 2
    const val NetworkError: Int = 3
    const val ServerError: Int = 4
}

private fun abiIStoreQueueItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItem2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreQueueItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreQueueItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreQueueItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val installKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreQueueItem_8(ptr, out.ptr))
        out.value
    }
    fun getCurrentStatus(): windows.services.store.StoreQueueItemStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreQueueItem_9(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreQueueItemStatus(it) }
    }
    fun onCompleted(handler: (windows.services.store.StoreQueueItem?, windows.services.store.StoreQueueItemCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x2bac2880u, 0x78fdu, 0x5cbeu, 0x82717d583e4ec2c4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.store.StoreQueueItem(it) }
            val p1 = lent(a1) { windows.services.store.StoreQueueItemCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStatusChanged(handler: (windows.services.store.StoreQueueItem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xf8ae3690u, 0xf9dbu, 0x57e8u, 0x843e244c0a6a13e0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.store.StoreQueueItem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun cancelInstallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreQueueItem2_6(query(this@StoreQueueItem.ptr, guidOf(0x69491ca8u, 0x1ad4u, 0x447cu, 0xad8ca95035f64d82uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun pauseInstallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreQueueItem2_7(query(this@StoreQueueItem.ptr, guidOf(0x69491ca8u, 0x1ad4u, 0x447cu, 0xad8ca95035f64d82uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun resumeInstallAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreQueueItem2_8(query(this@StoreQueueItem.ptr, guidOf(0x69491ca8u, 0x1ad4u, 0x447cu, 0xad8ca95035f64d82uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56d5c32bu, 0xf830u, 0x4293u, 0x9188cad2dcde7357uL)
    }
}

private fun abiIStoreQueueItemCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreQueueItemCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: windows.services.store.StoreQueueItemStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreQueueItemCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreQueueItemStatus(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1247df6cu, 0xb44au, 0x439bu, 0xbb071d3003d005c2uL)
    }
}

object StoreQueueItemExtendedState {
    const val ActivePending: Int = 0
    const val ActiveStarting: Int = 1
    const val ActiveAcquiringLicense: Int = 2
    const val ActiveDownloading: Int = 3
    const val ActiveRestoringData: Int = 4
    const val ActiveInstalling: Int = 5
    const val Completed: Int = 6
    const val Canceled: Int = 7
    const val Paused: Int = 8
    const val Error: Int = 9
    const val PausedPackagesInUse: Int = 10
    const val PausedLowBattery: Int = 11
    const val PausedWiFiRecommended: Int = 12
    const val PausedWiFiRequired: Int = 13
    const val PausedReadyToInstall: Int = 14
}

object StoreQueueItemKind {
    const val Install: Int = 0
    const val Update: Int = 1
    const val Repair: Int = 2
}

object StoreQueueItemState {
    const val Active: Int = 0
    const val Completed: Int = 1
    const val Canceled: Int = 2
    const val Error: Int = 3
    const val Paused: Int = 4
}

private fun abiIStoreQueueItemStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItemStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreQueueItemStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreQueueItemStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val packageInstallState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreQueueItemStatus_6(ptr, out.ptr))
        out.value
    }
    val packageInstallExtendedState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreQueueItemStatus_7(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreQueueItemStatus_9(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bd6796fu, 0x9cc3u, 0x4ec3u, 0xb2ef7be433b30174uL)
    }
}

private fun abiIStoreRateAndReviewResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreRateAndReviewResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreRateAndReviewResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreRateAndReviewResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreRateAndReviewResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreRateAndReviewResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreRateAndReviewResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val wasUpdated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreRateAndReviewResult_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreRateAndReviewResult_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d209d56u, 0xa6b5u, 0x4121u, 0x9b61ee6d0fbdbdbbuL)
    }
}

object StoreRateAndReviewStatus {
    const val Succeeded: Int = 0
    const val CanceledByUser: Int = 1
    const val NetworkError: Int = 2
    const val Error: Int = 3
}

val IID_IAsyncOperation_StoreSendRequestResult: CValue<GUID> get() = guidOf(0x2acdffe8u, 0x259cu, 0x5eaeu, 0x93c113a23c74dfeeuL)

private fun abiIStoreRequestHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

class StoreRequestHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun sendRequestAsync(context: windows.services.store.StoreContext?, requestKind: UInt, parametersAsJson: String): windows.services.store.StoreSendRequestResult? {
            val operation = memScoped {
                val h2 = hstringOf(parametersAsJson)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStoreRequestHelperStatics_6(factory("Windows.Services.Store.StoreRequestHelper", guidOf(0x6ce5e5f9u, 0xa0c9u, 0x4b2cu, 0x96a6a171c630038duL)), context?.ptr, requestKind, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7800b2a3u, 0xbbbcu, 0x5a11u, 0x8c35d2bde5489e81uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.store.StoreSendRequestResult(it) }
                }
            }
        }
    
    }
}

private fun abiIStoreSendRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSendRequestResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSendRequestResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreSendRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val response: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSendRequestResult_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreSendRequestResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val httpStatusCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreSendRequestResult2_6(query(this@StoreSendRequestResult.ptr, guidOf(0x2901296fu, 0xc0b0u, 0x49d0u, 0x8e8daa940af9c10buL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc73abe60u, 0x8272u, 0x4502u, 0x8a696e75153a4299uL)
    }
}

private fun abiIStoreSku_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StoreAvailability: CValue<GUID> get() = guidOf(0x1e5f751u, 0x8c50u, 0x52cbu, 0xabc2e9862402c78auL)

class IVectorView_StoreAvailability(ptr: COpaquePointer) : ComVector<windows.services.store.StoreAvailability?>(ptr) {
    override operator fun get(index: UInt): windows.services.store.StoreAvailability? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18363(ptr, index, out.ptr))
        out.value?.let { windows.services.store.StoreAvailability(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18364(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e5f751u, 0x8c50u, 0x52cbu, 0xabc2e9862402c78auL)
    }
}

private fun abiIStoreSku_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreSku_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSku_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreSku(ptr: COpaquePointer) : Inspectable(ptr) {
    val storeId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isTrial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreSku_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val customDeveloperData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val images: windows.services.store.IVectorView_StoreImage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_12(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreImage(it) }
    }
    val videos: windows.services.store.IVectorView_StoreVideo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_13(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreVideo(it) }
    }
    val availabilities: windows.services.store.IVectorView_StoreAvailability? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_14(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_StoreAvailability(it) }
    }
    val price: windows.services.store.StorePrice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_15(ptr, out.ptr))
        out.value?.let { windows.services.store.StorePrice(it) }
    }
    val extendedJsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isInUserCollection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreSku_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val bundledSkus: windows.services.store.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_18(ptr, out.ptr))
        out.value?.let { windows.services.store.IVectorView_String(it) }
    }
    val collectionData: windows.services.store.StoreCollectionData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_19(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreCollectionData(it) }
    }
    suspend fun getIsInstalledAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreSku_20(ptr, out.ptr))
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
    suspend fun requestPurchaseAsync(): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreSku_21(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    suspend fun requestPurchaseAsync(storePurchaseProperties: windows.services.store.StorePurchaseProperties?): windows.services.store.StorePurchaseResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreSku_22(ptr, storePurchaseProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1d9f89eeu, 0x2fceu, 0x54e6u, 0xa0a952d00c52cc3auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.store.StorePurchaseResult(it) }
            }
        }
    }
    val isSubscription: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreSku_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val subscriptionInfo: windows.services.store.StoreSubscriptionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreSku_24(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreSubscriptionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x397e6f55u, 0x4440u, 0x4f03u, 0x863c91f3fec83d79uL)
    }
}

private fun abiIStoreSubscriptionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSubscriptionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSubscriptionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSubscriptionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreSubscriptionInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreSubscriptionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val billingPeriod: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreSubscriptionInfo_6(ptr, out.ptr))
        out.value
    }
    val billingPeriodUnit: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreSubscriptionInfo_7(ptr, out.ptr))
        out.value
    }
    val hasTrialPeriod: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStoreSubscriptionInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val trialPeriod: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreSubscriptionInfo_9(ptr, out.ptr))
        out.value
    }
    val trialPeriodUnit: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreSubscriptionInfo_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4189776au, 0x559u, 0x43acu, 0xa9c63ab0011fb8ebuL)
    }
}

private fun abiIStoreUninstallStorePackageResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreUninstallStorePackageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreUninstallStorePackageResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoreUninstallStorePackageResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoreUninstallStorePackageResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fca39fdu, 0x126fu, 0x4cdau, 0xb8011346b8d0a260uL)
    }
}

object StoreUninstallStorePackageStatus {
    const val Succeeded: Int = 0
    const val CanceledByUser: Int = 1
    const val NetworkError: Int = 2
    const val UninstallNotApplicable: Int = 3
    const val Error: Int = 4
}

private fun abiIStoreVideo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreVideo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreVideo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreVideo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreVideo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreVideo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreVideo(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreVideo_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val videoPurposeTag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreVideo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreVideo_8(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIStoreVideo_9(ptr, out.ptr))
        out.value
    }
    val caption: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreVideo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val previewImage: windows.services.store.StoreImage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreVideo_11(ptr, out.ptr))
        out.value?.let { windows.services.store.StoreImage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf26cb184u, 0x6f5eu, 0x4dc2u, 0x886c3c63083c2f94uL)
    }
}

