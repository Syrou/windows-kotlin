@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.payments.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPaymentAppCanMakePaymentTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAppCanMakePaymentTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentAppCanMakePaymentTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.payments.PaymentRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAppCanMakePaymentTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentRequest(it) }
    }
    fun reportCanMakePaymentResult(value0: windows.applicationmodel.payments.PaymentCanMakePaymentResult?): Unit = memScoped {
        checkHresult(abiIPaymentAppCanMakePaymentTriggerDetails_7(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce201f0u, 0x8b93u, 0x4eb6u, 0x8c462e4a6c6a26f6uL)
    }
}

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_3387(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3388(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3389(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3387(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3388(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3389(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_3390(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.payments.provider.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3390(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.provider.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPaymentAppManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentAppManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAppManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentAppManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun registerAsync(supportedPaymentMethodIds: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = supportedPaymentMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentAppManager_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun unregisterAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentAppManager_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe47aa53u, 0x8521u, 0x4969u, 0xa957df2538a3a98fuL)
        val current: windows.applicationmodel.payments.provider.PaymentAppManager? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentAppManagerStatics_6(factory("Windows.ApplicationModel.Payments.Provider.PaymentAppManager", guidOf(0xa341ac28u, 0xfc89u, 0x4406u, 0xb4d934e7fe79dfb6uL)), out.ptr))
            out.value?.let { windows.applicationmodel.payments.provider.PaymentAppManager(it) }
        }
    
    }
}

private fun abiIPaymentTransaction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTransaction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PaymentRequestChangedResult: CValue<GUID> get() = guidOf(0xcc32025u, 0xac67u, 0x57e2u, 0xa0f63a8e116cef4cuL)

private fun abiIPaymentTransaction_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentTransaction_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PaymentTransactionAcceptResult: CValue<GUID> get() = guidOf(0xc645e8efu, 0x863u, 0x55b4u, 0x8aed42bd152d8004uL)

private fun abiIPaymentTransaction_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentTransaction_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_PaymentTransaction: CValue<GUID> get() = guidOf(0xe09a3f7du, 0x6ad0u, 0x58cfu, 0xab4c2e4c9c791873uL)

private fun abiIPaymentTransactionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PaymentTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    val paymentRequest: windows.applicationmodel.payments.PaymentRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentTransaction_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentRequest(it) }
    }
    var payerEmail: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentTransaction_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentTransaction_8(ptr, h0))
        }
    var payerName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentTransaction_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentTransaction_10(ptr, h0))
        }
    var payerPhoneNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentTransaction_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentTransaction_12(ptr, h0))
        }
    suspend fun updateShippingAddressAsync(shippingAddress: windows.applicationmodel.payments.PaymentAddress?): windows.applicationmodel.payments.PaymentRequestChangedResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentTransaction_13(ptr, shippingAddress?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbec8b726u, 0x9056u, 0x5e47u, 0xb22a0da09aa84afeuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.PaymentRequestChangedResult(it) }
            }
        }
    }
    suspend fun updateSelectedShippingOptionAsync(selectedShippingOption: windows.applicationmodel.payments.PaymentShippingOption?): windows.applicationmodel.payments.PaymentRequestChangedResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentTransaction_14(ptr, selectedShippingOption?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbec8b726u, 0x9056u, 0x5e47u, 0xb22a0da09aa84afeuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.PaymentRequestChangedResult(it) }
            }
        }
    }
    suspend fun acceptAsync(paymentToken: windows.applicationmodel.payments.PaymentToken?): windows.applicationmodel.payments.provider.PaymentTransactionAcceptResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentTransaction_15(ptr, paymentToken?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4538f88au, 0x89afu, 0x50b9u, 0x81657e6269639884uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.provider.PaymentTransactionAcceptResult(it) }
            }
        }
    }
    fun reject(): Unit = memScoped {
        checkHresult(abiIPaymentTransaction_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62581da0u, 0x26a5u, 0x4e9bu, 0xa6eb66606cf001d3uL)
        suspend fun fromIdAsync(id: String): windows.applicationmodel.payments.provider.PaymentTransaction? {
            val operation = memScoped {
                val h0 = hstringOf(id)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPaymentTransactionStatics_6(factory("Windows.ApplicationModel.Payments.Provider.PaymentTransaction", guidOf(0x8d639750u, 0xee0au, 0x4df5u, 0x9b1e1c0f9ec59881uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbd5b92e5u, 0x1086u, 0x5c3du, 0x9de19982e776d193uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.payments.provider.PaymentTransaction(it) }
                }
            }
        }
    
    }
}

private fun abiIPaymentTransactionAcceptResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentTransactionAcceptResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentTransactionAcceptResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60e3276u, 0xd30cu, 0x4817u, 0x95a2df7ae9273b56uL)
    }
}

