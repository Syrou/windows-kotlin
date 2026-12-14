@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.payments

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPaymentAddress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_3258(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3259(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3258(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3259(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIPaymentAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentAddress_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Payments.PaymentAddress"))
    var country: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_7(ptr, h0))
        }
    var addressLines: windows.applicationmodel.payments.IVectorView_String?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_String(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)) }
            checkHresult(abiIPaymentAddress_9(ptr, q0))
        }
    var region: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_11(ptr, h0))
        }
    var city: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_13(ptr, h0))
        }
    var dependentLocality: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_15(ptr, h0))
        }
    var postalCode: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_17(ptr, h0))
        }
    var sortingCode: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_19(ptr, h0))
        }
    var languageCode: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_20(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_21(ptr, h0))
        }
    var organization: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_22(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_23(ptr, h0))
        }
    var recipient: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_24(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_25(ptr, h0))
        }
    var phoneNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_26(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentAddress_27(ptr, h0))
        }
    val properties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentAddress_28(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f2264e9u, 0x6f3au, 0x4166u, 0xa0180a0b06bb32b5uL)
    }
}

private fun abiIPaymentCanMakePaymentResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCanMakePaymentResultFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PaymentCanMakePaymentResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(value0: Int) : this(newPaymentCanMakePaymentResult0(value0))
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentCanMakePaymentResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7696fe55u, 0xd5d3u, 0x4d3du, 0xb34545591759c510uL)
    }
}

private fun newPaymentCanMakePaymentResult0(value0: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentCanMakePaymentResultFactory_6(factory("Windows.ApplicationModel.Payments.PaymentCanMakePaymentResult", guidOf(0xbbdcaa3eu, 0x7d49u, 0x4f69u, 0xaa532a0f8164b7c9uL)), value0, out.ptr))
    out.value!!
}

object PaymentCanMakePaymentResultStatus {
    const val Unknown: Int = 0
    const val Yes: Int = 1
    const val No: Int = 2
    const val NotAllowed: Int = 3
    const val UserNotSignedIn: Int = 4
    const val SpecifiedPaymentMethodIdsNotSupported: Int = 5
    const val NoQualifyingCardOnFile: Int = 6
}

private fun abiIPaymentCurrencyAmount_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmount_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmount_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmount_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmount_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmount_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentCurrencyAmountFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPaymentCurrencyAmountFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class PaymentCurrencyAmount(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(value0: String, currency: String) : this(newPaymentCurrencyAmount0(value0, currency))
    constructor(value0: String, currency: String, currencySystem: String) : this(newPaymentCurrencyAmount1(value0, currency, currencySystem))
    var currency: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentCurrencyAmount_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentCurrencyAmount_7(ptr, h0))
        }
    var currencySystem: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentCurrencyAmount_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentCurrencyAmount_9(ptr, h0))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentCurrencyAmount_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentCurrencyAmount_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3a3e9e0u, 0xb41fu, 0x4987u, 0xbdcb071331f2daa4uL)
    }
}

private fun newPaymentCurrencyAmount0(value0: String, currency: String): COpaquePointer = memScoped {
    val h0 = hstringOf(value0)
    val h1 = hstringOf(currency)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentCurrencyAmountFactory_6(factory("Windows.ApplicationModel.Payments.PaymentCurrencyAmount", guidOf(0x3257d338u, 0x140cu, 0x4575u, 0x8535f773178c09a7uL)), h0, h1, out.ptr))
    out.value!!
}

private fun newPaymentCurrencyAmount1(value0: String, currency: String, currencySystem: String): COpaquePointer = memScoped {
    val h0 = hstringOf(value0)
    val h1 = hstringOf(currency)
    val h2 = hstringOf(currencySystem)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentCurrencyAmountFactory_7(factory("Windows.ApplicationModel.Payments.PaymentCurrencyAmount", guidOf(0x3257d338u, 0x140cu, 0x4575u, 0x8535f773178c09a7uL)), h0, h1, h2, out.ptr))
    out.value!!
}

private fun abiIPaymentDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PaymentItem: CValue<GUID> get() = guidOf(0x6baf1241u, 0x1fa6u, 0x5c22u, 0x83ef415e93cdf7b1uL)

class IVectorView_PaymentItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.payments.PaymentItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.payments.PaymentItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3258(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3259(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6baf1241u, 0x1fa6u, 0x5c22u, 0x83ef415e93cdf7b1uL)
    }
}

private fun abiIPaymentDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PaymentShippingOption: CValue<GUID> get() = guidOf(0x8c8128ebu, 0x8c33u, 0x56ddu, 0x964839e8040312d4uL)

class IVectorView_PaymentShippingOption(ptr: COpaquePointer) : ComVector<windows.applicationmodel.payments.PaymentShippingOption?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.payments.PaymentShippingOption? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3258(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentShippingOption(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3259(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c8128ebu, 0x8c33u, 0x56ddu, 0x964839e8040312d4uL)
    }
}

private fun abiIPaymentDetails_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetails_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PaymentDetailsModifier: CValue<GUID> get() = guidOf(0xda7e871cu, 0x6e0cu, 0x5e32u, 0xbe4010715a9f75ebuL)

class IVectorView_PaymentDetailsModifier(ptr: COpaquePointer) : ComVector<windows.applicationmodel.payments.PaymentDetailsModifier?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.payments.PaymentDetailsModifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3258(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentDetailsModifier(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3259(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda7e871cu, 0x6e0cu, 0x5e32u, 0xbe4010715a9f75ebuL)
    }
}

private fun abiIPaymentDetails_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetails_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetailsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_PaymentItem: CValue<GUID> get() = guidOf(0xb61b704cu, 0xe5fau, 0x5524u, 0x8b957d03f5d36ae9uL)

val IID_IIterator_PaymentItem: CValue<GUID> get() = guidOf(0x93c12cc3u, 0x6a0bu, 0x5f02u, 0xac74056007472731uL)

private fun abiIIterator_1_6_3300(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3301(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3302(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_PaymentItem(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.payments.PaymentItem?>(ptr) {
    override val current: windows.applicationmodel.payments.PaymentItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3300(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentItem(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3301(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3302(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93c12cc3u, 0x6a0bu, 0x5f02u, 0xac74056007472731uL)
    }
}

private fun abiIIterable_1_6_3303(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_PaymentItem(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.payments.PaymentItem?>(ptr) {
    override fun first(): windows.applicationmodel.payments.IIterator_PaymentItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3303(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IIterator_PaymentItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb61b704cu, 0xe5fau, 0x5524u, 0x8b957d03f5d36ae9uL)
    }
}

private fun abiIPaymentDetailsFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PaymentDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Payments.PaymentDetails"))
    constructor(total: windows.applicationmodel.payments.PaymentItem?) : this(newPaymentDetails0(total))
    constructor(total: windows.applicationmodel.payments.PaymentItem?, displayItems: Inspectable?) : this(newPaymentDetails1(total, displayItems))
    var total: windows.applicationmodel.payments.PaymentItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentItem(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentDetails_7(ptr, value?.ptr))
        }
    var displayItems: windows.applicationmodel.payments.IVectorView_PaymentItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetails_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_PaymentItem(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6baf1241u, 0x1fa6u, 0x5c22u, 0x83ef415e93cdf7b1uL)) }
            checkHresult(abiIPaymentDetails_9(ptr, q0))
        }
    var shippingOptions: windows.applicationmodel.payments.IVectorView_PaymentShippingOption?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetails_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_PaymentShippingOption(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x8c8128ebu, 0x8c33u, 0x56ddu, 0x964839e8040312d4uL)) }
            checkHresult(abiIPaymentDetails_11(ptr, q0))
        }
    var modifiers: windows.applicationmodel.payments.IVectorView_PaymentDetailsModifier?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetails_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_PaymentDetailsModifier(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xda7e871cu, 0x6e0cu, 0x5e32u, 0xbe4010715a9f75ebuL)) }
            checkHresult(abiIPaymentDetails_13(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53bb2d7du, 0xe0ebu, 0x4053u, 0x8eaece7c48e02945uL)
    }
}

private fun newPaymentDetails0(total: windows.applicationmodel.payments.PaymentItem?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentDetailsFactory_6(factory("Windows.ApplicationModel.Payments.PaymentDetails", guidOf(0xcfe8afeeu, 0xc0eau, 0x4ca1u, 0x8bc76de67b1f3763uL)), total?.ptr, out.ptr))
    out.value!!
}

private fun newPaymentDetails1(total: windows.applicationmodel.payments.PaymentItem?, displayItems: Inspectable?): COpaquePointer = memScoped {
    val q1 = displayItems?.let { query(it.ptr, guidOf(0xb61b704cu, 0xe5fau, 0x5524u, 0x8b957d03f5d36ae9uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentDetailsFactory_7(factory("Windows.ApplicationModel.Payments.PaymentDetails", guidOf(0xcfe8afeeu, 0xc0eau, 0x4ca1u, 0x8bc76de67b1f3763uL)), total?.ptr, q1, out.ptr))
    out.value!!
}

private fun abiIPaymentDetailsModifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetailsModifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetailsModifier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentDetailsModifier_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3300(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3301(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3302(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.payments.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3303(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPaymentDetailsModifierFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPaymentDetailsModifierFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPaymentDetailsModifierFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class PaymentDetailsModifier(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?) : this(newPaymentDetailsModifier0(supportedMethodIds, total))
    constructor(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?, additionalDisplayItems: Inspectable?) : this(newPaymentDetailsModifier1(supportedMethodIds, total, additionalDisplayItems))
    constructor(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?, additionalDisplayItems: Inspectable?, jsonData: String) : this(newPaymentDetailsModifier2(supportedMethodIds, total, additionalDisplayItems, jsonData))
    val jsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetailsModifier_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedMethodIds: windows.applicationmodel.payments.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetailsModifier_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_String(it) }
    }
    val total: windows.applicationmodel.payments.PaymentItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetailsModifier_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentItem(it) }
    }
    val additionalDisplayItems: windows.applicationmodel.payments.IVectorView_PaymentItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentDetailsModifier_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_PaymentItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe1c7d65u, 0x4323u, 0x41d7u, 0xb305dfcb765f69deuL)
    }
}

private fun newPaymentDetailsModifier0(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?): COpaquePointer = memScoped {
    val q0 = supportedMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentDetailsModifierFactory_6(factory("Windows.ApplicationModel.Payments.PaymentDetailsModifier", guidOf(0x79005286u, 0x54deu, 0x429cu, 0x9e4f5dce6e10ebceuL)), q0, total?.ptr, out.ptr))
    out.value!!
}

private fun newPaymentDetailsModifier1(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?, additionalDisplayItems: Inspectable?): COpaquePointer = memScoped {
    val q0 = supportedMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val q2 = additionalDisplayItems?.let { query(it.ptr, guidOf(0xb61b704cu, 0xe5fau, 0x5524u, 0x8b957d03f5d36ae9uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentDetailsModifierFactory_7(factory("Windows.ApplicationModel.Payments.PaymentDetailsModifier", guidOf(0x79005286u, 0x54deu, 0x429cu, 0x9e4f5dce6e10ebceuL)), q0, total?.ptr, q2, out.ptr))
    out.value!!
}

private fun newPaymentDetailsModifier2(supportedMethodIds: Inspectable?, total: windows.applicationmodel.payments.PaymentItem?, additionalDisplayItems: Inspectable?, jsonData: String): COpaquePointer = memScoped {
    val q0 = supportedMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val q2 = additionalDisplayItems?.let { query(it.ptr, guidOf(0xb61b704cu, 0xe5fau, 0x5524u, 0x8b957d03f5d36ae9uL)) }
    val h3 = hstringOf(jsonData)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentDetailsModifierFactory_8(factory("Windows.ApplicationModel.Payments.PaymentDetailsModifier", guidOf(0x79005286u, 0x54deu, 0x429cu, 0x9e4f5dce6e10ebceuL)), q0, total?.ptr, q2, h3, out.ptr))
    out.value!!
}

private fun abiIPaymentItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentItem_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPaymentItemFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PaymentItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?) : this(newPaymentItem0(label, amount))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentItem_7(ptr, h0))
        }
    var amount: windows.applicationmodel.payments.PaymentCurrencyAmount?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentCurrencyAmount(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentItem_9(ptr, value?.ptr))
        }
    var pending: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPaymentItem_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentItem_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x685ac88bu, 0x79b2u, 0x4b76u, 0x9e03a876223dfe72uL)
    }
}

private fun newPaymentItem0(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentItemFactory_6(factory("Windows.ApplicationModel.Payments.PaymentItem", guidOf(0xc6ab7ad8u, 0x2503u, 0x4d1du, 0xa77802b2e5927b2cuL)), h0, amount?.ptr, out.ptr))
    out.value!!
}

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiIPaymentMediator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PaymentRequestSubmitResult: CValue<GUID> get() = guidOf(0xcf290debu, 0x5549u, 0x57c3u, 0x8abd53b76c643ccauL)

private fun abiIPaymentMediator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentMediator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_PaymentCanMakePaymentResult: CValue<GUID> get() = guidOf(0xa467410au, 0x11deu, 0x5090u, 0xb90596a562d85de5uL)

private fun abiIPaymentMediator2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PaymentMediator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Payments.PaymentMediator"))
    suspend fun getSupportedMethodIdsAsync(): windows.applicationmodel.payments.IVectorView_String? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentMediator_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.IVectorView_String(it) }
            }
        }
    }
    suspend fun submitPaymentRequestAsync(paymentRequest: windows.applicationmodel.payments.PaymentRequest?): windows.applicationmodel.payments.PaymentRequestSubmitResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentMediator_7(ptr, paymentRequest?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcbcd07a6u, 0xae2au, 0x5a70u, 0xbc0b9120560825d1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.PaymentRequestSubmitResult(it) }
            }
        }
    }
    suspend fun submitPaymentRequestAsync(paymentRequest: windows.applicationmodel.payments.PaymentRequest?, changeHandler: (windows.applicationmodel.payments.PaymentRequest?, windows.applicationmodel.payments.PaymentRequestChangedArgs?) -> Unit): windows.applicationmodel.payments.PaymentRequestSubmitResult? {
        val operation = memScoped {
            val d1 = delegate2(guidOf(0x5078b9e1u, 0xf398u, 0x4f2cu, 0xa27e94d371cf6c7duL)) { a0, a1 ->
                val p0 = lent(a0) { windows.applicationmodel.payments.PaymentRequest(it) }
                val p1 = lent(a1) { windows.applicationmodel.payments.PaymentRequestChangedArgs(it) }
                changeHandler(p0, p1)
                p0?.release()
                p1?.release()
            }
            defer { releaseRef(d1) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentMediator_8(ptr, paymentRequest?.ptr, d1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcbcd07a6u, 0xae2au, 0x5a70u, 0xbc0b9120560825d1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.PaymentRequestSubmitResult(it) }
            }
        }
    }
    suspend fun canMakePaymentAsync(paymentRequest: windows.applicationmodel.payments.PaymentRequest?): windows.applicationmodel.payments.PaymentCanMakePaymentResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentMediator2_6(query(this@PaymentMediator.ptr, guidOf(0xceef98f1u, 0xe407u, 0x4128u, 0x8e73d93d5f822786uL)), paymentRequest?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x89ae5b89u, 0x6d05u, 0x5842u, 0x9cdff4cbf706dc5euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.payments.PaymentCanMakePaymentResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb0ee829u, 0xec0cu, 0x449au, 0x83da7ae3073365a2uL)
    }
}

private fun abiIPaymentMerchantInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentMerchantInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentMerchantInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PaymentMerchantInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Payments.PaymentMerchantInfo"))
    constructor(uri: windows.foundation.Uri?) : this(newPaymentMerchantInfo0(uri))
    val packageFullName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentMerchantInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentMerchantInfo_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63445050u, 0xe94u, 0x4ed6u, 0xaacbe6012bd327a7uL)
    }
}

private fun newPaymentMerchantInfo0(uri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentMerchantInfoFactory_6(factory("Windows.ApplicationModel.Payments.PaymentMerchantInfo", guidOf(0x9e89ced3u, 0xccb7u, 0x4167u, 0xa8ece10ae96dbcd1uL)), uri?.ptr, out.ptr))
    out.value!!
}

private fun abiIPaymentMethodData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentMethodData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentMethodDataFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentMethodDataFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PaymentMethodData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(supportedMethodIds: Inspectable?) : this(newPaymentMethodData0(supportedMethodIds))
    constructor(supportedMethodIds: Inspectable?, jsonData: String) : this(newPaymentMethodData1(supportedMethodIds, jsonData))
    val supportedMethodIds: windows.applicationmodel.payments.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentMethodData_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_String(it) }
    }
    val jsonData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentMethodData_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1d3caf4u, 0xde98u, 0x4129u, 0xb1b7c3ad86237bf4uL)
    }
}

private fun newPaymentMethodData0(supportedMethodIds: Inspectable?): COpaquePointer = memScoped {
    val q0 = supportedMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentMethodDataFactory_6(factory("Windows.ApplicationModel.Payments.PaymentMethodData", guidOf(0x8addd27fu, 0x9baau, 0x4a82u, 0x8342a8210992a36buL)), q0, out.ptr))
    out.value!!
}

private fun newPaymentMethodData1(supportedMethodIds: Inspectable?, jsonData: String): COpaquePointer = memScoped {
    val q0 = supportedMethodIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(jsonData)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentMethodDataFactory_7(factory("Windows.ApplicationModel.Payments.PaymentMethodData", guidOf(0x8addd27fu, 0x9baau, 0x4a82u, 0x8342a8210992a36buL)), q0, h1, out.ptr))
    out.value!!
}

object PaymentOptionPresence {
    const val None: Int = 0
    const val Optional: Int = 1
    const val Required: Int = 2
}

private fun abiIPaymentOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPaymentOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPaymentOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPaymentOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPaymentOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentOptions_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PaymentOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Payments.PaymentOptions"))
    var requestPayerEmail: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentOptions_7(ptr, value))
        }
    var requestPayerName: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentOptions_9(ptr, value))
        }
    var requestPayerPhoneNumber: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentOptions_11(ptr, value))
        }
    var requestShipping: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPaymentOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var shippingType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentOptions_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaa30854u, 0x1f2bu, 0x4365u, 0x825101b58915a5bcuL)
    }
}

private fun abiIPaymentRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PaymentMethodData: CValue<GUID> get() = guidOf(0x1011b9bau, 0x6a05u, 0x5b16u, 0x82cf0175085105e0uL)

class IVectorView_PaymentMethodData(ptr: COpaquePointer) : ComVector<windows.applicationmodel.payments.PaymentMethodData?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.payments.PaymentMethodData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3258(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentMethodData(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3259(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1011b9bau, 0x6a05u, 0x5b16u, 0x82cf0175085105e0uL)
    }
}

private fun abiIPaymentRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequest2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_PaymentMethodData: CValue<GUID> get() = guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)

val IID_IIterator_PaymentMethodData: CValue<GUID> get() = guidOf(0x9666522eu, 0xe5acu, 0x5374u, 0xa5d95cf57c4bf689uL)

class IIterator_PaymentMethodData(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.payments.PaymentMethodData?>(ptr) {
    override val current: windows.applicationmodel.payments.PaymentMethodData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3300(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentMethodData(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3301(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3302(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9666522eu, 0xe5acu, 0x5374u, 0xa5d95cf57c4bf689uL)
    }
}

class IIterable_PaymentMethodData(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.payments.PaymentMethodData?>(ptr) {
    override fun first(): windows.applicationmodel.payments.IIterator_PaymentMethodData? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3303(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IIterator_PaymentMethodData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)
    }
}

private fun abiIPaymentRequestFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIPaymentRequestFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPaymentRequestFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPaymentRequestFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class PaymentRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?, options: windows.applicationmodel.payments.PaymentOptions?, id: String) : this(newPaymentRequest0(details, methodData, merchantInfo, options, id))
    constructor(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?) : this(newPaymentRequest0(details, methodData))
    constructor(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?) : this(newPaymentRequest1(details, methodData, merchantInfo))
    constructor(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?, options: windows.applicationmodel.payments.PaymentOptions?) : this(newPaymentRequest2(details, methodData, merchantInfo, options))
    val merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequest_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentMerchantInfo(it) }
    }
    val details: windows.applicationmodel.payments.PaymentDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequest_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentDetails(it) }
    }
    val methodData: windows.applicationmodel.payments.IVectorView_PaymentMethodData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequest_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.IVectorView_PaymentMethodData(it) }
    }
    val options: windows.applicationmodel.payments.PaymentOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequest_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentOptions(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequest2_6(query(this@PaymentRequest.ptr, guidOf(0xb63ccfb5u, 0x5998u, 0x493eu, 0xa04c67048a50f141uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb74942e1u, 0xed7bu, 0x47ebu, 0xbc0878cc5d6896b6uL)
    }
}

private fun newPaymentRequest0(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?, options: windows.applicationmodel.payments.PaymentOptions?, id: String): COpaquePointer = memScoped {
    val q1 = methodData?.let { query(it.ptr, guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)) }
    val h4 = hstringOf(id)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestFactory2_6(factory("Windows.ApplicationModel.Payments.PaymentRequest", guidOf(0xe6ce1325u, 0xa506u, 0x4372u, 0xb7ef1a031d5662d1uL)), details?.ptr, q1, merchantInfo?.ptr, options?.ptr, h4, out.ptr))
    out.value!!
}

private fun newPaymentRequest0(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?): COpaquePointer = memScoped {
    val q1 = methodData?.let { query(it.ptr, guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestFactory_6(factory("Windows.ApplicationModel.Payments.PaymentRequest", guidOf(0x3e8a79dcu, 0x6b74u, 0x42d3u, 0xb103f0de35fb1848uL)), details?.ptr, q1, out.ptr))
    out.value!!
}

private fun newPaymentRequest1(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?): COpaquePointer = memScoped {
    val q1 = methodData?.let { query(it.ptr, guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestFactory_7(factory("Windows.ApplicationModel.Payments.PaymentRequest", guidOf(0x3e8a79dcu, 0x6b74u, 0x42d3u, 0xb103f0de35fb1848uL)), details?.ptr, q1, merchantInfo?.ptr, out.ptr))
    out.value!!
}

private fun newPaymentRequest2(details: windows.applicationmodel.payments.PaymentDetails?, methodData: Inspectable?, merchantInfo: windows.applicationmodel.payments.PaymentMerchantInfo?, options: windows.applicationmodel.payments.PaymentOptions?): COpaquePointer = memScoped {
    val q1 = methodData?.let { query(it.ptr, guidOf(0x8c9ed87eu, 0x4addu, 0x58a8u, 0xad9a9dfa48ca250auL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestFactory_8(factory("Windows.ApplicationModel.Payments.PaymentRequest", guidOf(0x3e8a79dcu, 0x6b74u, 0x42d3u, 0xb103f0de35fb1848uL)), details?.ptr, q1, merchantInfo?.ptr, options?.ptr, out.ptr))
    out.value!!
}

object PaymentRequestChangeKind {
    const val ShippingOption: Int = 0
    const val ShippingAddress: Int = 1
}

private fun abiIPaymentRequestChangedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentRequestChangedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentRequestChangedArgs_6(ptr, out.ptr))
        out.value
    }
    val shippingAddress: windows.applicationmodel.payments.PaymentAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequestChangedArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentAddress(it) }
    }
    val selectedShippingOption: windows.applicationmodel.payments.PaymentShippingOption? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequestChangedArgs_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentShippingOption(it) }
    }
    fun acknowledge(changeResult: windows.applicationmodel.payments.PaymentRequestChangedResult?): Unit = memScoped {
        checkHresult(abiIPaymentRequestChangedArgs_9(ptr, changeResult?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6145e44u, 0xcd8bu, 0x4be4u, 0xb55527c99194c0c5uL)
    }
}

private fun abiIPaymentRequestChangedResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedResult_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPaymentRequestChangedResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestChangedResultFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPaymentRequestChangedResultFactory_7(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class PaymentRequestChangedResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(changeAcceptedByMerchant: Boolean) : this(newPaymentRequestChangedResult0(changeAcceptedByMerchant))
    constructor(changeAcceptedByMerchant: Boolean, updatedPaymentDetails: windows.applicationmodel.payments.PaymentDetails?) : this(newPaymentRequestChangedResult1(changeAcceptedByMerchant, updatedPaymentDetails))
    var changeAcceptedByMerchant: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPaymentRequestChangedResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentRequestChangedResult_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var message: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequestChangedResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentRequestChangedResult_9(ptr, h0))
        }
    var updatedPaymentDetails: windows.applicationmodel.payments.PaymentDetails?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequestChangedResult_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentDetails(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentRequestChangedResult_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf699e5cu, 0x16c4u, 0x47adu, 0x94018440ec0757dbuL)
    }
}

private fun newPaymentRequestChangedResult0(changeAcceptedByMerchant: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestChangedResultFactory_6(factory("Windows.ApplicationModel.Payments.PaymentRequestChangedResult", guidOf(0x8740f56u, 0x1d33u, 0x4431u, 0x814b67ea24bf21dbuL)), (if (changeAcceptedByMerchant) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun newPaymentRequestChangedResult1(changeAcceptedByMerchant: Boolean, updatedPaymentDetails: windows.applicationmodel.payments.PaymentDetails?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentRequestChangedResultFactory_7(factory("Windows.ApplicationModel.Payments.PaymentRequestChangedResult", guidOf(0x8740f56u, 0x1d33u, 0x4431u, 0x814b67ea24bf21dbuL)), (if (changeAcceptedByMerchant) 1 else 0).toUByte(), updatedPaymentDetails?.ptr, out.ptr))
    out.value!!
}

object PaymentRequestCompletionStatus {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
    const val Unknown: Int = 2
}

object PaymentRequestStatus {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
    const val Canceled: Int = 2
}

private fun abiIPaymentRequestSubmitResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentRequestSubmitResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaymentRequestSubmitResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaymentRequestSubmitResult_6(ptr, out.ptr))
        out.value
    }
    val response: windows.applicationmodel.payments.PaymentResponse? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentRequestSubmitResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentResponse(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b9c3912u, 0x30f2u, 0x4e90u, 0xb2498ce7d78ffe56uL)
    }
}

private fun abiIPaymentResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentResponse_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PaymentResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    val paymentToken: windows.applicationmodel.payments.PaymentToken? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentToken(it) }
    }
    val shippingOption: windows.applicationmodel.payments.PaymentShippingOption? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentShippingOption(it) }
    }
    val shippingAddress: windows.applicationmodel.payments.PaymentAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentAddress(it) }
    }
    val payerEmail: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val payerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val payerPhoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentResponse_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun completeAsync(status: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaymentResponse_12(ptr, status, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1389457u, 0x8bd2u, 0x4888u, 0x9fa897985545108euL)
    }
}

private fun abiIPaymentShippingOption_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentShippingOption_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPaymentShippingOptionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPaymentShippingOptionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIPaymentShippingOptionFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

class PaymentShippingOption(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?) : this(newPaymentShippingOption0(label, amount))
    constructor(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?, selected: Boolean) : this(newPaymentShippingOption1(label, amount, selected))
    constructor(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?, selected: Boolean, tag: String) : this(newPaymentShippingOption2(label, amount, selected, tag))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentShippingOption_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentShippingOption_7(ptr, h0))
        }
    var amount: windows.applicationmodel.payments.PaymentCurrencyAmount?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentShippingOption_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.payments.PaymentCurrencyAmount(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentShippingOption_9(ptr, value?.ptr))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentShippingOption_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPaymentShippingOption_11(ptr, h0))
        }
    var isSelected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPaymentShippingOption_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPaymentShippingOption_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13372adau, 0x9753u, 0x4574u, 0x896693145a76c7f9uL)
    }
}

private fun newPaymentShippingOption0(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentShippingOptionFactory_6(factory("Windows.ApplicationModel.Payments.PaymentShippingOption", guidOf(0x5de5f917u, 0xb2d7u, 0x446bu, 0x9d736123fbca3bc6uL)), h0, amount?.ptr, out.ptr))
    out.value!!
}

private fun newPaymentShippingOption1(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?, selected: Boolean): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentShippingOptionFactory_7(factory("Windows.ApplicationModel.Payments.PaymentShippingOption", guidOf(0x5de5f917u, 0xb2d7u, 0x446bu, 0x9d736123fbca3bc6uL)), h0, amount?.ptr, (if (selected) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

private fun newPaymentShippingOption2(label: String, amount: windows.applicationmodel.payments.PaymentCurrencyAmount?, selected: Boolean, tag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(label)
    val h3 = hstringOf(tag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentShippingOptionFactory_8(factory("Windows.ApplicationModel.Payments.PaymentShippingOption", guidOf(0x5de5f917u, 0xb2d7u, 0x446bu, 0x9d736123fbca3bc6uL)), h0, amount?.ptr, (if (selected) 1 else 0).toUByte(), h3, out.ptr))
    out.value!!
}

object PaymentShippingType {
    const val Shipping: Int = 0
    const val Delivery: Int = 1
    const val Pickup: Int = 2
}

private fun abiIPaymentToken_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentToken_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaymentTokenFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPaymentTokenFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PaymentToken(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(paymentMethodId: String) : this(newPaymentToken0(paymentMethodId))
    constructor(paymentMethodId: String, jsonDetails: String) : this(newPaymentToken1(paymentMethodId, jsonDetails))
    val paymentMethodId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentToken_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val jsonDetails: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPaymentToken_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbcac013u, 0xccd0u, 0x41f2u, 0xb2a10a2e4b5dce25uL)
    }
}

private fun newPaymentToken0(paymentMethodId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(paymentMethodId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentTokenFactory_6(factory("Windows.ApplicationModel.Payments.PaymentToken", guidOf(0x988cd7aau, 0x4753u, 0x4904u, 0x8373dd7b08b995c1uL)), h0, out.ptr))
    out.value!!
}

private fun newPaymentToken1(paymentMethodId: String, jsonDetails: String): COpaquePointer = memScoped {
    val h0 = hstringOf(paymentMethodId)
    val h1 = hstringOf(jsonDetails)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPaymentTokenFactory_7(factory("Windows.ApplicationModel.Payments.PaymentToken", guidOf(0x988cd7aau, 0x4753u, 0x4904u, 0x8373dd7b08b995c1uL)), h0, h1, out.ptr))
    out.value!!
}

