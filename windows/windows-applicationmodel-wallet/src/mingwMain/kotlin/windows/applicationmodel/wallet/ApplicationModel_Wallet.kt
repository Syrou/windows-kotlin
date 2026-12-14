@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.wallet

import kotlinx.cinterop.*
import windows.runtime.*

object WalletActionKind {
    const val OpenItem: Int = 0
    const val Transaction: Int = 1
    const val MoreTransactions: Int = 2
    const val Message: Int = 3
    const val Verb: Int = 4
}

private fun abiIWalletBarcode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletBarcode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStreamReference: CValue<GUID> get() = guidOf(0x65178d50u, 0xe6a2u, 0x5d16u, 0xb24465e9725e5a0cuL)

private fun abiIWalletBarcode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletBarcodeFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWalletBarcodeFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WalletBarcode(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(symbology: Int, value0: String) : this(newWalletBarcode0(symbology, value0))
    constructor(streamToBarcodeImage: Inspectable?) : this(newWalletBarcode1(streamToBarcodeImage))
    val symbology: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletBarcode_6(ptr, out.ptr))
        out.value
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletBarcode_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getImageAsync(): windows.storage.streams.IRandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletBarcode_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x60847289u, 0xea0bu, 0x5df6u, 0x89dff2c62cba9693uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f857b29u, 0xde80u, 0x4ea4u, 0xa1cd81cd084dac27uL)
    }
}

private fun newWalletBarcode0(symbology: Int, value0: String): COpaquePointer = memScoped {
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWalletBarcodeFactory_6(factory("Windows.ApplicationModel.Wallet.WalletBarcode", guidOf(0x30117161u, 0xed9cu, 0x469eu, 0xbbfd306c95ea7108uL)), symbology, h1, out.ptr))
    out.value!!
}

private fun newWalletBarcode1(streamToBarcodeImage: Inspectable?): COpaquePointer = memScoped {
    val q0 = streamToBarcodeImage?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWalletBarcodeFactory_7(factory("Windows.ApplicationModel.Wallet.WalletBarcode", guidOf(0x30117161u, 0xed9cu, 0x469eu, 0xbbfd306c95ea7108uL)), q0, out.ptr))
    out.value!!
}

object WalletBarcodeSymbology {
    const val Invalid: Int = 0
    const val Upca: Int = 1
    const val Upce: Int = 2
    const val Ean13: Int = 3
    const val Ean8: Int = 4
    const val Itf: Int = 5
    const val Code39: Int = 6
    const val Code128: Int = 7
    const val Qr: Int = 8
    const val Pdf417: Int = 9
    const val Aztec: Int = 10
    const val Custom: Int = 100000
}

object WalletDetailViewPosition {
    const val Hidden: Int = 0
    const val HeaderField1: Int = 1
    const val HeaderField2: Int = 2
    const val PrimaryField1: Int = 3
    const val PrimaryField2: Int = 4
    const val SecondaryField1: Int = 5
    const val SecondaryField2: Int = 6
    const val SecondaryField3: Int = 7
    const val SecondaryField4: Int = 8
    const val SecondaryField5: Int = 9
    const val CenterField1: Int = 10
    const val FooterField1: Int = 11
    const val FooterField2: Int = 12
    const val FooterField3: Int = 13
    const val FooterField4: Int = 14
}

private fun abiIWalletItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWalletItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_4461(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_4461(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIWalletItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_29(self: COpaquePointer?, a0: UByte): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWalletItem_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_33(self: COpaquePointer?, a0: Long): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWalletItem_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_35(self: COpaquePointer?, a0: Long): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWalletItem_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_37(self: COpaquePointer?, a0: Long): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWalletItem_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_39(self: COpaquePointer?, a0: Long): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWalletItem_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_WalletTransaction: CValue<GUID> get() = guidOf(0x3ef47bcfu, 0x8328u, 0x5245u, 0x8c91f0ab4c399027uL)

private fun abiIMap_2_6_4501(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_4502(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_4503(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_WalletTransaction: CValue<GUID> get() = guidOf(0x5b768c4u, 0xc95u, 0x5305u, 0x9b44ef006b53300fuL)

private fun abiIMapView_2_6_4504(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_4505(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_4506(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_WalletTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletTransaction? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4504(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletTransaction(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4505(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4506(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b768c4u, 0xc95u, 0x5305u, 0x9b44ef006b53300fuL)
    }
}

private fun abiIMap_2_9_4507(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_4508(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_4509(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_4510(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_WalletTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletTransaction? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_4501(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletTransaction(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_4502(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_4503(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.wallet.IMapView_String_WalletTransaction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_4507(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMapView_String_WalletTransaction(it) }
    }
    fun insert(key: String, value0: windows.applicationmodel.wallet.WalletTransaction?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_4508(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_4509(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_4510(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ef47bcfu, 0x8328u, 0x5245u, 0x8c91f0ab4c399027uL)
    }
}

private fun abiIWalletItem_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_WalletRelevantLocation: CValue<GUID> get() = guidOf(0x9378c55au, 0x852du, 0x5ddfu, 0xb01b9cc3d47ec52duL)

val IID_IMapView_String_WalletRelevantLocation: CValue<GUID> get() = guidOf(0xb5622af3u, 0x7c67u, 0x5158u, 0xb39a4323488e6f87uL)

class IMapView_String_WalletRelevantLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletRelevantLocation? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4504(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletRelevantLocation(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4505(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4506(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5622af3u, 0x7c67u, 0x5158u, 0xb39a4323488e6f87uL)
    }
}

class IMap_String_WalletRelevantLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletRelevantLocation? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_4501(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletRelevantLocation(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_4502(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_4503(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.wallet.IMapView_String_WalletRelevantLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_4507(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMapView_String_WalletRelevantLocation(it) }
    }
    fun insert(key: String, value0: windows.applicationmodel.wallet.WalletRelevantLocation?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_4508(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_4509(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_4510(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9378c55au, 0x852du, 0x5ddfu, 0xb01b9cc3d47ec52duL)
    }
}

private fun abiIWalletItem_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItem_55(self: COpaquePointer?, a0: UByte): Int = method(self, 55).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IMap_String_WalletItemCustomProperty: CValue<GUID> get() = guidOf(0x5cc135b0u, 0x29f3u, 0x5113u, 0xa09725e41a32e473uL)

val IID_IMapView_String_WalletItemCustomProperty: CValue<GUID> get() = guidOf(0x338f0d64u, 0xdd4eu, 0x5614u, 0xb16f0bd08d19fe02uL)

class IMapView_String_WalletItemCustomProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletItemCustomProperty? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4504(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletItemCustomProperty(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4505(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4506(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338f0d64u, 0xdd4eu, 0x5614u, 0xb16f0bd08d19fe02uL)
    }
}

class IMap_String_WalletItemCustomProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletItemCustomProperty? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_4501(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletItemCustomProperty(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_4502(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_4503(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.wallet.IMapView_String_WalletItemCustomProperty? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_4507(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMapView_String_WalletItemCustomProperty(it) }
    }
    fun insert(key: String, value0: windows.applicationmodel.wallet.WalletItemCustomProperty?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_4508(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_4509(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_4510(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cc135b0u, 0x29f3u, 0x5113u, 0xa09725e41a32e473uL)
    }
}

private fun abiIWalletItem_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_WalletVerb: CValue<GUID> get() = guidOf(0xbda656b0u, 0x1139u, 0x5fd3u, 0x9dfdd24dbb910509uL)

val IID_IMapView_String_WalletVerb: CValue<GUID> get() = guidOf(0x93ca6ab8u, 0xa827u, 0x5e28u, 0xb21e01a597457c3euL)

class IMapView_String_WalletVerb(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletVerb? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4504(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletVerb(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4505(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4506(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93ca6ab8u, 0xa827u, 0x5e28u, 0xb21e01a597457c3euL)
    }
}

class IMap_String_WalletVerb(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.wallet.WalletVerb? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_4501(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletVerb(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_4502(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_4503(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.applicationmodel.wallet.IMapView_String_WalletVerb? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_4507(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMapView_String_WalletVerb(it) }
    }
    fun insert(key: String, value0: windows.applicationmodel.wallet.WalletVerb?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_4508(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_4509(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_4510(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbda656b0u, 0x1139u, 0x5fd3u, 0x9dfdd24dbb910509uL)
    }
}

private fun abiIWalletItem_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class WalletItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(kind: Int, displayName: String) : this(newWalletItem0(kind, displayName))
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItem_7(ptr, h0))
        }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    var isAcknowledged: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletItem_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItem_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var issuerDisplayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItem_12(ptr, h0))
        }
    var lastUpdated: windows.applicationmodel.wallet.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIWalletItem_14(ptr, q0))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletItem_15(ptr, out.ptr))
        out.value
    }
    var barcode: windows.applicationmodel.wallet.WalletBarcode?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletBarcode(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItem_17(ptr, value?.ptr))
        }
    var expirationDate: windows.applicationmodel.wallet.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIWalletItem_19(ptr, q0))
        }
    var logo159x159: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_20(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_21(ptr, q0))
        }
    var logo336x336: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_22(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_23(ptr, q0))
        }
    var logo99x99: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_24(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_25(ptr, q0))
        }
    var displayMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_26(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItem_27(ptr, h0))
        }
    var isDisplayMessageLaunchable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletItem_28(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItem_29(ptr, (if (value) 1 else 0).toUByte()))
        }
    var logoText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_30(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItem_31(ptr, h0))
        }
    var headerColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWalletItem_32(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWalletItem_33(ptr, byValue(s0, 4L)))
        }
    var bodyColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWalletItem_34(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWalletItem_35(ptr, byValue(s0, 4L)))
        }
    var headerFontColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWalletItem_36(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWalletItem_37(ptr, byValue(s0, 4L)))
        }
    var bodyFontColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWalletItem_38(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIWalletItem_39(ptr, byValue(s0, 4L)))
        }
    var headerBackgroundImage: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_40(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_41(ptr, q0))
        }
    var bodyBackgroundImage: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_42(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_43(ptr, q0))
        }
    var logoImage: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_44(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_45(ptr, q0))
        }
    var promotionalImage: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_46(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIWalletItem_47(ptr, q0))
        }
    var relevantDate: windows.applicationmodel.wallet.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_48(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIWalletItem_49(ptr, q0))
        }
    var relevantDateDisplayMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_50(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItem_51(ptr, h0))
        }
    val transactionHistory: windows.applicationmodel.wallet.IMap_String_WalletTransaction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_52(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMap_String_WalletTransaction(it) }
    }
    val relevantLocations: windows.applicationmodel.wallet.IMap_String_WalletRelevantLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_53(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMap_String_WalletRelevantLocation(it) }
    }
    var isMoreTransactionHistoryLaunchable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletItem_54(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItem_55(ptr, (if (value) 1 else 0).toUByte()))
        }
    val displayProperties: windows.applicationmodel.wallet.IMap_String_WalletItemCustomProperty? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_56(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMap_String_WalletItemCustomProperty(it) }
    }
    val verbs: windows.applicationmodel.wallet.IMap_String_WalletVerb? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItem_57(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IMap_String_WalletVerb(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20b54be8u, 0x118du, 0x4ec4u, 0x996cb963e7bd3e74uL)
    }
}

private fun newWalletItem0(kind: Int, displayName: String): COpaquePointer = memScoped {
    val h1 = hstringOf(displayName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWalletItemFactory_6(factory("Windows.ApplicationModel.Wallet.WalletItem", guidOf(0x53e27470u, 0x4f0bu, 0x4a3eu, 0x99e50bbb1eab38d4uL)), kind, h1, out.ptr))
    out.value!!
}

private fun abiIWalletItemCustomProperty_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWalletItemCustomProperty_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWalletItemCustomProperty_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemCustomProperty_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWalletItemCustomPropertyFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WalletItemCustomProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String, value0: String) : this(newWalletItemCustomProperty0(name, value0))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItemCustomProperty_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItemCustomProperty_7(ptr, h0))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletItemCustomProperty_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletItemCustomProperty_9(ptr, h0))
        }
    var autoDetectLinks: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletItemCustomProperty_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItemCustomProperty_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var detailViewPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletItemCustomProperty_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItemCustomProperty_13(ptr, value))
        }
    var summaryViewPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletItemCustomProperty_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIWalletItemCustomProperty_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb94b40f3u, 0xfa00u, 0x40fdu, 0x98dc9de46697f1e7uL)
    }
}

private fun newWalletItemCustomProperty0(name: String, value0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWalletItemCustomPropertyFactory_6(factory("Windows.ApplicationModel.Wallet.WalletItemCustomProperty", guidOf(0xd0046a44u, 0x61a1u, 0x41aau, 0xb259a5610ab5d575uL)), h0, h1, out.ptr))
    out.value!!
}

object WalletItemKind {
    const val Invalid: Int = 0
    const val Deal: Int = 1
    const val General: Int = 2
    const val PaymentInstrument: Int = 3
    const val Ticket: Int = 4
    const val BoardingPass: Int = 5
    const val MembershipCard: Int = 6
}

private fun abiIWalletItemStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWalletItemStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WalletItem: CValue<GUID> get() = guidOf(0x8e64ddb0u, 0xea5cu, 0x5593u, 0xa1f30b8209df3905uL)

private fun abiIWalletItemStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_WalletItem: CValue<GUID> get() = guidOf(0x23540dddu, 0x166fu, 0x5b93u, 0x8669e340b5e1820duL)

private fun abiIWalletItemStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_4533(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4534(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WalletItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.wallet.WalletItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.wallet.WalletItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4533(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4534(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dc89188u, 0x2b5bu, 0x591au, 0xbb3dd7d57ff7312cuL)
    }
}

private fun abiIWalletItemStore_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWalletItemStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWalletItemStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWalletItemStore_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletItemStore_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWalletItemStore_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WalletItemStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun addAsync(id: String, item: windows.applicationmodel.wallet.WalletItem?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_6(ptr, h0, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun clearAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getWalletItemAsync(id: String): windows.applicationmodel.wallet.WalletItem? {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x88b0349fu, 0x503du, 0x5786u, 0xa26755bb37a8a1b1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.WalletItem(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.applicationmodel.wallet.IVectorView_WalletItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9302d49eu, 0xdda3u, 0x5971u, 0xb48adfdf02c572afuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.IVectorView_WalletItem(it) }
            }
        }
    }
    suspend fun getItemsAsync(kind: Int): windows.applicationmodel.wallet.IVectorView_WalletItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_10(ptr, kind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9302d49eu, 0xdda3u, 0x5971u, 0xb48adfdf02c572afuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.IVectorView_WalletItem(it) }
            }
        }
    }
    suspend fun importItemAsync(stream: Inspectable?): windows.applicationmodel.wallet.WalletItem? {
        val operation = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x88b0349fu, 0x503du, 0x5786u, 0xa26755bb37a8a1b1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.WalletItem(it) }
            }
        }
    }
    suspend fun deleteAsync(id: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_12(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun showAsync(id: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_14(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun updateAsync(item: windows.applicationmodel.wallet.WalletItem?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemStore_15(ptr, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7160484bu, 0x6d49u, 0x48f8u, 0x91a940a1d0f13ef4uL)
    }
}

val IID_IAsyncOperation_WalletItemStore: CValue<GUID> get() = guidOf(0x9664f3bau, 0x49u, 0x5cbfu, 0x845f8f0bcad2b14cuL)

private fun abiIWalletManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WalletManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestStoreAsync(): windows.applicationmodel.wallet.WalletItemStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWalletManagerStatics_6(factory("Windows.ApplicationModel.Wallet.WalletManager", guidOf(0x5111d6b8u, 0xc9a4u, 0x4c64u, 0xb4dde1e548001c0duL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5334975eu, 0x205au, 0x5b6cu, 0x96fd896fb93949bduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.wallet.WalletItemStore(it) }
                }
            }
        }
    
    }
}

private fun abiIWalletRelevantLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletRelevantLocation_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWalletRelevantLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletRelevantLocation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WalletRelevantLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Wallet.WalletRelevantLocation"))
    var position: windows.devices.geolocation.BasicGeoposition
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIWalletRelevantLocation_6(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiIWalletRelevantLocation_7(ptr, byValue(s0, 24L)))
        }
    var displayMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletRelevantLocation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletRelevantLocation_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fd8782au, 0xe3f9u, 0x4de1u, 0xbab3bb192e46b3f3uL)
    }
}

object WalletSummaryViewPosition {
    const val Hidden: Int = 0
    const val Field1: Int = 1
    const val Field2: Int = 2
}

private fun abiIWalletTransaction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWalletTransaction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletTransaction_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class WalletTransaction(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Wallet.WalletTransaction"))
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletTransaction_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletTransaction_7(ptr, h0))
        }
    var displayAmount: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletTransaction_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletTransaction_9(ptr, h0))
        }
    var ignoreTimeOfDay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletTransaction_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletTransaction_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var displayLocation: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletTransaction_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletTransaction_13(ptr, h0))
        }
    var transactionDate: windows.applicationmodel.wallet.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletTransaction_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIWalletTransaction_15(ptr, q0))
        }
    var isLaunchable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWalletTransaction_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIWalletTransaction_17(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40e1e940u, 0x2606u, 0x4519u, 0x81cbbff1c60d1f79uL)
    }
}

private fun abiIWalletVerb_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletVerb_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWalletVerbFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WalletVerb(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newWalletVerb0(name))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWalletVerb_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIWalletVerb_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17b826d6u, 0xe3c1u, 0x4c74u, 0x8a94217aadbc4884uL)
    }
}

private fun newWalletVerb0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWalletVerbFactory_6(factory("Windows.ApplicationModel.Wallet.WalletVerb", guidOf(0x76012771u, 0xbe58u, 0x4d5eu, 0x83ed58b1669c7ad9uL)), h0, out.ptr))
    out.value!!
}

