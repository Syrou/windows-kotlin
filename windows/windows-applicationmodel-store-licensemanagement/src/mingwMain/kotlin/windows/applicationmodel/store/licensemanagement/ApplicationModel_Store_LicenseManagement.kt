@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.store.licensemanagement

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILicenseManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILicenseManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_3811(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3812(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3813(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3811(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3812(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3813(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_3814(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.store.licensemanagement.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3814(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.licensemanagement.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_LicenseSatisfactionResult: CValue<GUID> get() = guidOf(0xb8447bc9u, 0xa9f8u, 0x5867u, 0x8b30cd34720edc31uL)

private fun abiILicenseManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class LicenseManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun refreshLicensesAsync(refreshOption: Int): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILicenseManagerStatics2_6(factory("Windows.ApplicationModel.Store.LicenseManagement.LicenseManager", guidOf(0xab2ec47bu, 0x1f79u, 0x4480u, 0xb87e2c499e601ba3uL)), refreshOption, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun addLicenseAsync(license: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = license?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILicenseManagerStatics_6(factory("Windows.ApplicationModel.Store.LicenseManagement.LicenseManager", guidOf(0xb5ac3ae0u, 0xda47u, 0x4f20u, 0x9a2309182c9476ffuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun getSatisfactionInfosAsync(contentIds: Inspectable?, keyIds: Inspectable?): windows.applicationmodel.store.licensemanagement.LicenseSatisfactionResult? {
            val operation = memScoped {
                val q0 = contentIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val q1 = keyIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILicenseManagerStatics_7(factory("Windows.ApplicationModel.Store.LicenseManagement.LicenseManager", guidOf(0xb5ac3ae0u, 0xda47u, 0x4f20u, 0x9a2309182c9476ffuL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x936e8471u, 0x252fu, 0x5339u, 0x89c39428412086cauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.licensemanagement.LicenseSatisfactionResult(it) }
                }
            }
        }
    
    }
}

object LicenseRefreshOption {
    const val RunningLicenses: Int = 0
    const val AllLicenses: Int = 1
}

private fun abiILicenseSatisfactionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LicenseSatisfactionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val satisfiedByDevice: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val satisfiedByOpenLicense: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val satisfiedByTrial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val satisfiedByPass: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val satisfiedByInstallMedia: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val satisfiedBySignedInUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSatisfied: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseSatisfactionInfo_12(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ccbb08fu, 0xdb31u, 0x48d5u, 0x8384fa17c81474e2uL)
    }
}

val IID_IMapView_String_LicenseSatisfactionInfo: CValue<GUID> get() = guidOf(0x19df5e64u, 0xc2b2u, 0x5bfdu, 0xa259f02c23574cd3uL)

private fun abiIMapView_2_6_3823(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_3824(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_3825(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_LicenseSatisfactionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.store.licensemanagement.LicenseSatisfactionInfo? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3823(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.store.licensemanagement.LicenseSatisfactionInfo(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3824(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3825(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19df5e64u, 0xc2b2u, 0x5bfdu, 0xa259f02c23574cd3uL)
    }
}

private fun abiILicenseSatisfactionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseSatisfactionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LicenseSatisfactionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val licenseSatisfactionInfos: windows.applicationmodel.store.licensemanagement.IMapView_String_LicenseSatisfactionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILicenseSatisfactionResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.licensemanagement.IMapView_String_LicenseSatisfactionInfo(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILicenseSatisfactionResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c674f73u, 0x3c87u, 0x4ee1u, 0x8201f428359bd3afuL)
    }
}

