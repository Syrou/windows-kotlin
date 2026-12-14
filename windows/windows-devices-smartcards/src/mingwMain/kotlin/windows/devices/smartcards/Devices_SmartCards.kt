@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.smartcards

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICardAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CardAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val smartCard: windows.devices.smartcards.SmartCard? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICardAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCard(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18bbef98u, 0xf18bu, 0x4dd3u, 0xb118dfb2c8e23cc6uL)
    }
}

private fun abiICardRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CardRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val smartCard: windows.devices.smartcards.SmartCard? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICardRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCard(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15331aafu, 0x22d7u, 0x4945u, 0xafc903b46f42a6cduL)
    }
}

private fun abiIKnownSmartCardAppletIds_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSmartCardAppletIds_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownSmartCardAppletIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val paymentSystemEnvironment: windows.storage.streams.IBuffer? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSmartCardAppletIds_6(factory("Windows.Devices.SmartCards.KnownSmartCardAppletIds", guidOf(0x7b04d8d8u, 0x95b4u, 0x4c88u, 0x8cea411e55511efcuL)), out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
        val proximityPaymentSystemEnvironment: windows.storage.streams.IBuffer? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownSmartCardAppletIds_7(factory("Windows.Devices.SmartCards.KnownSmartCardAppletIds", guidOf(0x7b04d8d8u, 0x95b4u, 0x4c88u, 0x8cea411e55511efcuL)), out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
    }
}

private fun abiISmartCard_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardStatus: CValue<GUID> get() = guidOf(0xe2223376u, 0x8cf6u, 0x51bdu, 0x99071344aa665e5duL)

private fun abiISmartCard_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiISmartCard_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardConnection: CValue<GUID> get() = guidOf(0x779bbc5bu, 0xa75cu, 0x5988u, 0x978f34dbc629d576uL)

private fun abiISmartCardConnect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCard(ptr: COpaquePointer) : Inspectable(ptr) {
    val reader: windows.devices.smartcards.SmartCardReader? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCard_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardReader(it) }
    }
    suspend fun getStatusAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCard_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbdaf4a41u, 0x3b4au, 0x56b0u, 0xaeecfee71cc7f328uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getAnswerToResetAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCard_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun connectAsync(): windows.devices.smartcards.SmartCardConnection? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardConnect_6(query(this@SmartCard.ptr, guidOf(0x2fdf87e5u, 0x28du, 0x491eu, 0xa0583382c3986f40uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc71f00e6u, 0xaf26u, 0x5e5cu, 0x913d0efeb7d08ef7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardConnection(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b718871u, 0x6434u, 0x43f4u, 0xb55a6a29623870aauL)
    }
}

object SmartCardActivationPolicyChangeResult {
    const val Denied: Int = 0
    const val Allowed: Int = 1
}

private fun abiISmartCardAppletIdGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IBuffer: CValue<GUID> get() = guidOf(0x308fe894u, 0xcc06u, 0x5007u, 0xbc85cbe94ac1a70cuL)

private fun abiIVector_1_6_8240(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_8241(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IBuffer: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)

private fun abiIVectorView_1_6_8242(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_8243(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IBuffer(ptr: COpaquePointer) : ComVector<windows.storage.streams.IBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)
    }
}

private fun abiIVector_1_8_8244(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_8245(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_8246(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_8247(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_8248(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_8249(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_8250(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IBuffer(ptr: COpaquePointer) : ComVector<windows.storage.streams.IBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_8240(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_8241(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.smartcards.IVectorView_IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_8244(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_IBuffer(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_10_8245(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_11_8246(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_8247(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_13_8248(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_8249(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_8250(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x308fe894u, 0xcc06u, 0x5007u, 0xbc85cbe94ac1a70cuL)
    }
}

private fun abiISmartCardAppletIdGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardAppletIdGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardAppletIdGroup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardAppletIdGroup2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroup2_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardAppletIdGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroupFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

class SmartCardAppletIdGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardAppletIdGroup"))
    constructor(displayName: String, appletIds: Inspectable?, emulationCategory: Int, emulationType: Int) : this(newSmartCardAppletIdGroup0(displayName, appletIds, emulationCategory, emulationType))
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmartCardAppletIdGroup_7(ptr, h0))
        }
    val appletIds: windows.devices.smartcards.IVector_IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroup_8(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVector_IBuffer(it) }
    }
    var smartCardEmulationCategory: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardAppletIdGroup_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAppletIdGroup_10(ptr, value))
        }
    var smartCardEmulationType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardAppletIdGroup_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAppletIdGroup_12(ptr, value))
        }
    var automaticEnablement: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmartCardAppletIdGroup_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAppletIdGroup_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var logo: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroup2_6(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiISmartCardAppletIdGroup2_7(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), q0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroup2_8(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmartCardAppletIdGroup2_9(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), h0))
        }
    val properties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroup2_10(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    var secureUserAuthenticationRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmartCardAppletIdGroup2_11(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAppletIdGroup2_12(query(this@SmartCardAppletIdGroup.ptr, guidOf(0x6b0ef9dcu, 0x9956u, 0x4a62u, 0x8d4ed37a68ebc3a6uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7db165e6u, 0x6264u, 0x56f4u, 0x5e03c86385395eb1uL)
        val maxAppletIds: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiISmartCardAppletIdGroupStatics_6(factory("Windows.Devices.SmartCards.SmartCardAppletIdGroup", guidOf(0xab2899a9u, 0xe76cu, 0x45cfu, 0xbf1d90eaa6205927uL)), out.ptr))
            out.value
        }
    
    }
}

private fun newSmartCardAppletIdGroup0(displayName: String, appletIds: Inspectable?, emulationCategory: Int, emulationType: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(displayName)
    val q1 = appletIds?.let { query(it.ptr, guidOf(0x308fe894u, 0xcc06u, 0x5007u, 0xbc85cbe94ac1a70cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmartCardAppletIdGroupFactory_6(factory("Windows.Devices.SmartCards.SmartCardAppletIdGroup", guidOf(0x9105eb4du, 0x4a65u, 0x4e41u, 0x8061cbe83f3695e5uL)), h0, q1, emulationCategory, emulationType, out.ptr))
    out.value!!
}

object SmartCardAppletIdGroupActivationPolicy {
    const val Disabled: Int = 0
    const val ForegroundOverride: Int = 1
    const val Enabled: Int = 2
}

private fun abiISmartCardAppletIdGroupRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroupRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardActivationPolicyChangeResult: CValue<GUID> get() = guidOf(0xb8f15d35u, 0x2f3du, 0x53aau, 0xb5c6faca4c7ff16euL)

private fun abiISmartCardAppletIdGroupRegistration_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_SmartCardAutomaticResponseApdu: CValue<GUID> get() = guidOf(0xdb52d376u, 0x27eu, 0x5270u, 0xa457fb8b4ae8958cuL)

val IID_IIterator_SmartCardAutomaticResponseApdu: CValue<GUID> get() = guidOf(0x78eb5c52u, 0x9dd2u, 0x5e35u, 0xa868f64919eba6b6uL)

private fun abiIIterator_1_6_8270(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_8271(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_8272(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_SmartCardAutomaticResponseApdu(ptr: COpaquePointer) : ComIterator<windows.devices.smartcards.SmartCardAutomaticResponseApdu?>(ptr) {
    override val current: windows.devices.smartcards.SmartCardAutomaticResponseApdu? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_8270(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardAutomaticResponseApdu(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_8271(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_8272(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78eb5c52u, 0x9dd2u, 0x5e35u, 0xa868f64919eba6b6uL)
    }
}

private fun abiIIterable_1_6_8273(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_SmartCardAutomaticResponseApdu(ptr: COpaquePointer) : ComIterable<windows.devices.smartcards.SmartCardAutomaticResponseApdu?>(ptr) {
    override fun first(): windows.devices.smartcards.IIterator_SmartCardAutomaticResponseApdu? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_8273(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IIterator_SmartCardAutomaticResponseApdu(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb52d376u, 0x27eu, 0x5270u, 0xa457fb8b4ae8958cuL)
    }
}

private fun abiISmartCardAppletIdGroupRegistration_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardAppletIdGroupRegistration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAppletIdGroupRegistration2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmartCardAppletIdGroupRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val activationPolicy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardAppletIdGroupRegistration_6(ptr, out.ptr))
        out.value
    }
    val appletIdGroup: windows.devices.smartcards.SmartCardAppletIdGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroupRegistration_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardAppletIdGroup(it) }
    }
    suspend fun requestActivationPolicyChangeAsync(policy: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardAppletIdGroupRegistration_8(ptr, policy, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9528f94bu, 0x47bu, 0x5e2au, 0x8fc07017f5daddffuL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun setAutomaticResponseApdusAsync(apdus: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = apdus?.let { query(it.ptr, guidOf(0xdb52d376u, 0x27eu, 0x5270u, 0xa457fb8b4ae8958cuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardAppletIdGroupRegistration_10(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val smartCardReaderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAppletIdGroupRegistration2_6(query(this@SmartCardAppletIdGroupRegistration.ptr, guidOf(0x5f5508d8u, 0x98a7u, 0x4f2eu, 0x91d96cfcceda407fuL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun setPropertiesAsync(props: windows.foundation.collections.ValueSet?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardAppletIdGroupRegistration2_7(query(this@SmartCardAppletIdGroupRegistration.ptr, guidOf(0x5f5508d8u, 0x98a7u, 0x4f2eu, 0x91d96cfcceda407fuL)), props?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf1208d1u, 0x31bbu, 0x5596u, 0x43b16d69a0257b3auL)
    }
}

private fun abiISmartCardAutomaticResponseApdu_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardAutomaticResponseApdu_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_8287(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_8287(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiISmartCardAutomaticResponseApdu2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardAutomaticResponseApdu3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardAutomaticResponseApduFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SmartCardAutomaticResponseApdu(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(commandApdu: Inspectable?, responseApdu: Inspectable?) : this(newSmartCardAutomaticResponseApdu0(commandApdu, responseApdu))
    var commandApdu: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu_7(ptr, q0))
        }
    var commandApduBitMask: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu_9(ptr, q0))
        }
    var shouldMatchLength: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAutomaticResponseApdu_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var appletId: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu_12(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu_13(ptr, q0))
        }
    var responseApdu: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu_14(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu_15(ptr, q0))
        }
    var inputState: windows.devices.smartcards.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu2_6(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0x44aebb14u, 0x559du, 0x4531u, 0x4e5189db6fa8a57auL)), out.ptr))
        out.value?.let { windows.devices.smartcards.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu2_7(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0x44aebb14u, 0x559du, 0x4531u, 0x4e5189db6fa8a57auL)), q0))
        }
    var outputState: windows.devices.smartcards.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu2_8(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0x44aebb14u, 0x559du, 0x4531u, 0x4e5189db6fa8a57auL)), out.ptr))
        out.value?.let { windows.devices.smartcards.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiISmartCardAutomaticResponseApdu2_9(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0x44aebb14u, 0x559du, 0x4531u, 0x4e5189db6fa8a57auL)), q0))
        }
    var allowWhenCryptogramGeneratorNotPrepared: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmartCardAutomaticResponseApdu3_6(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0xbf43da74u, 0x6576u, 0x4392u, 0x9367fe3bc9e2d496uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardAutomaticResponseApdu3_7(query(this@SmartCardAutomaticResponseApdu.ptr, guidOf(0xbf43da74u, 0x6576u, 0x4392u, 0x9367fe3bc9e2d496uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52152babu, 0xc63eu, 0x4531u, 0xa857d756d99b986auL)
    }
}

private fun newSmartCardAutomaticResponseApdu0(commandApdu: Inspectable?, responseApdu: Inspectable?): COpaquePointer = memScoped {
    val q0 = commandApdu?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val q1 = responseApdu?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISmartCardAutomaticResponseApduFactory_6(factory("Windows.Devices.SmartCards.SmartCardAutomaticResponseApdu", guidOf(0xe97ea2fau, 0xd02cu, 0x4c55u, 0xb02a8cff7fa9f05buL)), q0, q1, out.ptr))
    out.value!!
}

object SmartCardAutomaticResponseStatus {
    const val None: Int = 0
    const val Success: Int = 1
    const val UnknownError: Int = 2
}

private fun abiISmartCardChallengeContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISmartCardChallengeContext_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardChallengeContext_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISmartCardChallengeContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClosable_6_8299(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SmartCardChallengeContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val challenge: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardChallengeContext_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    suspend fun verifyResponseAsync(response: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = response?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardChallengeContext_7(ptr, q0, out.ptr))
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
    suspend fun provisionAsync(response: Inspectable?, formatCard: Boolean): Unit {
        val operation = memScoped {
            val q0 = response?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardChallengeContext_8(ptr, q0, (if (formatCard) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun changeAdministrativeKeyAsync(response: Inspectable?, newAdministrativeKey: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = response?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = newAdministrativeKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardChallengeContext_10(ptr, q0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8299(query(this@SmartCardChallengeContext.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192a5319u, 0xc9c4u, 0x4947u, 0x81cc44794a61ef91uL)
    }
}

private fun abiISmartCardConnection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmartCardConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun transmitAsync(command: Inspectable?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = command?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardConnection_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_8299(query(this@SmartCardConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7edb991au, 0xa81au, 0x47bcu, 0xa649156be6b7f231uL)
    }
}

object SmartCardCryptogramAlgorithm {
    const val None: Int = 0
    const val CbcMac: Int = 1
    const val Cvc3Umd: Int = 2
    const val DecimalizedMsd: Int = 3
    const val Cvc3MD: Int = 4
    const val Sha1: Int = 5
    const val SignedDynamicApplicationData: Int = 6
    const val RsaPkcs1: Int = 7
    const val Sha256Hmac: Int = 8
}

val IID_IVectorView_SmartCardCryptogramMaterialType: CValue<GUID> get() = guidOf(0x394bc0ccu, 0xc621u, 0x5ba3u, 0xb4f0712fcf591392uL)

class IVectorView_SmartCardCryptogramMaterialType(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x394bc0ccu, 0xc621u, 0x5ba3u, 0xb4f0712fcf591392uL)
    }
}

private fun abiISmartCardCryptogramGenerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramAlgorithm: CValue<GUID> get() = guidOf(0xa9df831cu, 0xc22bu, 0x5d30u, 0xa86c5a31fe192433uL)

class IVectorView_SmartCardCryptogramAlgorithm(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9df831cu, 0xc22bu, 0x5d30u, 0xa86c5a31fe192433uL)
    }
}

private fun abiISmartCardCryptogramGenerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramMaterialPackageFormat: CValue<GUID> get() = guidOf(0xb7cce3f2u, 0x9889u, 0x586cu, 0xbeb168feddb7cb15uL)

class IVectorView_SmartCardCryptogramMaterialPackageFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7cce3f2u, 0x9889u, 0x586cu, 0xbeb168feddb7cb15uL)
    }
}

private fun abiISmartCardCryptogramGenerator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat: CValue<GUID> get() = guidOf(0x3a4176a2u, 0xd221u, 0x5a9fu, 0xa4c2a5b8736da2d8uL)

class IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a4176a2u, 0xd221u, 0x5a9fu, 0xa4c2a5b8736da2d8uL)
    }
}

private fun abiISmartCardCryptogramGenerator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramStorageKeyCapabilities: CValue<GUID> get() = guidOf(0x9c0dfca0u, 0x4b62u, 0x56a8u, 0x8af38376898a15bcuL)

class IVectorView_SmartCardCryptogramStorageKeyCapabilities(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c0dfca0u, 0x4b62u, 0x56a8u, 0x8af38376898a15bcuL)
    }
}

private fun abiISmartCardCryptogramGenerator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardCryptogramGeneratorOperationStatus: CValue<GUID> get() = guidOf(0xf5b0e1b0u, 0x57a7u, 0x5ab3u, 0xaeaad6b635257866uL)

private fun abiISmartCardCryptogramGenerator_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardCryptogramGenerator_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, a3.toInt(), address(a4))

val IID_IAsyncOperation_SmartCardCryptogramStorageKeyInfo: CValue<GUID> get() = guidOf(0x2187f5a4u, 0x691cu, 0x50e1u, 0xbf4fddedc3e684b8uL)

private fun abiISmartCardCryptogramGenerator_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiISmartCardCryptogramGenerator_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

val IID_IAsyncOperation_SmartCardCryptogramMaterialPossessionProof: CValue<GUID> get() = guidOf(0x6f2eea36u, 0xde40u, 0x55b4u, 0x90c3255673f71b2euL)

private fun abiISmartCardCryptogramGenerator_15(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4), address(a5))

private fun abiISmartCardCryptogramGenerator_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISmartCardCryptogramGenerator_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_SmartCardCryptogramPlacementStep: CValue<GUID> get() = guidOf(0x234ab631u, 0xed5fu, 0x51bcu, 0x8a8ad5f3495f32deuL)

val IID_IIterator_SmartCardCryptogramPlacementStep: CValue<GUID> get() = guidOf(0x81a62a70u, 0x8acdu, 0x598cu, 0x8d0aa27d23e6cb1euL)

class IIterator_SmartCardCryptogramPlacementStep(ptr: COpaquePointer) : ComIterator<windows.devices.smartcards.SmartCardCryptogramPlacementStep?>(ptr) {
    override val current: windows.devices.smartcards.SmartCardCryptogramPlacementStep? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_8270(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardCryptogramPlacementStep(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_8271(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_8272(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81a62a70u, 0x8acdu, 0x598cu, 0x8d0aa27d23e6cb1euL)
    }
}

class IIterable_SmartCardCryptogramPlacementStep(ptr: COpaquePointer) : ComIterable<windows.devices.smartcards.SmartCardCryptogramPlacementStep?>(ptr) {
    override fun first(): windows.devices.smartcards.IIterator_SmartCardCryptogramPlacementStep? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_8273(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IIterator_SmartCardCryptogramPlacementStep(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x234ab631u, 0xed5fu, 0x51bcu, 0x8a8ad5f3495f32deuL)
    }
}

private fun abiISmartCardCryptogramGenerator2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

val IID_IAsyncOperation_SmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult: CValue<GUID> get() = guidOf(0x8110f6e1u, 0x3520u, 0x5cd2u, 0xbab50831185d2c2euL)

private fun abiISmartCardCryptogramGenerator2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult: CValue<GUID> get() = guidOf(0x2cab81a8u, 0x3c29u, 0x50d1u, 0x97615f3927c96dcauL)

private fun abiISmartCardCryptogramGenerator2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramGenerator2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult: CValue<GUID> get() = guidOf(0x1a0095u, 0x2adcu, 0x54c2u, 0x85943a36ba16fd86uL)

private fun abiISmartCardCryptogramGenerator2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISmartCardCryptogramGeneratorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardCryptogramGenerator: CValue<GUID> get() = guidOf(0x5dfde47du, 0x9770u, 0x5f44u, 0xa983f2fee430768euL)

private fun abiISmartCardCryptogramGeneratorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedCryptogramMaterialTypes: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGenerator_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialType(it) }
    }
    val supportedCryptogramAlgorithms: windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGenerator_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm(it) }
    }
    val supportedCryptogramMaterialPackageFormats: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGenerator_8(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageFormat(it) }
    }
    val supportedCryptogramMaterialPackageConfirmationResponseFormats: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGenerator_9(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat(it) }
    }
    val supportedSmartCardCryptogramStorageKeyCapabilities: windows.devices.smartcards.IVectorView_SmartCardCryptogramStorageKeyCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGenerator_10(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramStorageKeyCapabilities(it) }
    }
    suspend fun deleteCryptogramMaterialStorageKeyAsync(storageKeyName: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(storageKeyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun createCryptogramMaterialStorageKeyAsync(promptingBehavior: Int, storageKeyName: String, algorithm: Int, capabilities: UInt): Int {
        val operation = memScoped {
            val h1 = hstringOf(storageKeyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_12(ptr, promptingBehavior, h1, algorithm, capabilities, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun requestCryptogramMaterialStorageKeyInfoAsync(promptingBehavior: Int, storageKeyName: String, format: Int): windows.devices.smartcards.SmartCardCryptogramStorageKeyInfo? {
        val operation = memScoped {
            val h1 = hstringOf(storageKeyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_13(ptr, promptingBehavior, h1, format, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3f34e667u, 0xa36u, 0x5414u, 0x88ab6371d1b3b07euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramStorageKeyInfo(it) }
            }
        }
    }
    suspend fun importCryptogramMaterialPackageAsync(format: Int, storageKeyName: String, materialPackageName: String, cryptogramMaterialPackage: Inspectable?): Int {
        val operation = memScoped {
            val h1 = hstringOf(storageKeyName)
            val h2 = hstringOf(materialPackageName)
            val q3 = cryptogramMaterialPackage?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_14(ptr, format, h1, h2, q3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun tryProvePossessionOfCryptogramMaterialPackageAsync(promptingBehavior: Int, responseFormat: Int, materialPackageName: String, materialName: String, challenge: Inspectable?): windows.devices.smartcards.SmartCardCryptogramMaterialPossessionProof? {
        val operation = memScoped {
            val h2 = hstringOf(materialPackageName)
            val h3 = hstringOf(materialName)
            val q4 = challenge?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_15(ptr, promptingBehavior, responseFormat, h2, h3, q4, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcaf2474eu, 0x8810u, 0x5b17u, 0x95d681758ae51985uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramMaterialPossessionProof(it) }
            }
        }
    }
    suspend fun requestUnlockCryptogramMaterialForUseAsync(promptingBehavior: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_16(ptr, promptingBehavior, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun deleteCryptogramMaterialPackageAsync(materialPackageName: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(materialPackageName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator_17(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun validateRequestApduAsync(promptingBehavior: Int, apduToValidate: Inspectable?, cryptogramPlacementSteps: Inspectable?): Int {
        val operation = memScoped {
            val q1 = apduToValidate?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = cryptogramPlacementSteps?.let { query(it.ptr, guidOf(0x234ab631u, 0xed5fu, 0x51bcu, 0x8a8ad5f3495f32deuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator2_6(query(this@SmartCardCryptogramGenerator.ptr, guidOf(0x7116aa34u, 0x5d6du, 0x4b4au, 0x96a3efa47d2a7e25uL)), promptingBehavior, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getAllCryptogramStorageKeyCharacteristicsAsync(): windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator2_7(query(this@SmartCardCryptogramGenerator.ptr, guidOf(0x7116aa34u, 0x5d6du, 0x4b4au, 0x96a3efa47d2a7e25uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc960993du, 0xb328u, 0x5e86u, 0xb0a325f09f7e45dfuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult(it) }
            }
        }
    }
    suspend fun getAllCryptogramMaterialPackageCharacteristicsAsync(): windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator2_8(query(this@SmartCardCryptogramGenerator.ptr, guidOf(0x7116aa34u, 0x5d6du, 0x4b4au, 0x96a3efa47d2a7e25uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcd50ac04u, 0xe836u, 0x5525u, 0x9edb066d6205a2a7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult(it) }
            }
        }
    }
    suspend fun getAllCryptogramMaterialPackageCharacteristicsAsync(storageKeyName: String): windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult? {
        val operation = memScoped {
            val h0 = hstringOf(storageKeyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator2_9(query(this@SmartCardCryptogramGenerator.ptr, guidOf(0x7116aa34u, 0x5d6du, 0x4b4au, 0x96a3efa47d2a7e25uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcd50ac04u, 0xe836u, 0x5525u, 0x9edb066d6205a2a7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult(it) }
            }
        }
    }
    suspend fun getAllCryptogramMaterialCharacteristicsAsync(promptingBehavior: Int, materialPackageName: String): windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult? {
        val operation = memScoped {
            val h1 = hstringOf(materialPackageName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardCryptogramGenerator2_10(query(this@SmartCardCryptogramGenerator.ptr, guidOf(0x7116aa34u, 0x5d6du, 0x4b4au, 0x96a3efa47d2a7e25uL)), promptingBehavior, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x45cffa0au, 0xb354u, 0x50c3u, 0x8f243dd4f1677fbeuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe39f587bu, 0xedd3u, 0x4e49u, 0xb5940ff5e4d0c76fuL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISmartCardCryptogramGeneratorStatics2_6(factory("Windows.Devices.SmartCards.SmartCardCryptogramGenerator", guidOf(0x9bdf5e5u, 0xb4bdu, 0x4e23u, 0xa58874469204c128uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun getSmartCardCryptogramGeneratorAsync(): windows.devices.smartcards.SmartCardCryptogramGenerator? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardCryptogramGeneratorStatics_6(factory("Windows.Devices.SmartCards.SmartCardCryptogramGenerator", guidOf(0x9933910u, 0xcb9cu, 0x4015u, 0x967d5234f3b02900uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x25cc9462u, 0x46a1u, 0x50a6u, 0xad149a9718372005uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardCryptogramGenerator(it) }
                }
            }
        }
    
    }
}

object SmartCardCryptogramGeneratorOperationStatus {
    const val Success: Int = 0
    const val AuthorizationFailed: Int = 1
    const val AuthorizationCanceled: Int = 2
    const val AuthorizationRequired: Int = 3
    const val CryptogramMaterialPackageStorageKeyExists: Int = 4
    const val NoCryptogramMaterialPackageStorageKey: Int = 5
    const val NoCryptogramMaterialPackage: Int = 6
    const val UnsupportedCryptogramMaterialPackage: Int = 7
    const val UnknownCryptogramMaterialName: Int = 8
    const val InvalidCryptogramMaterialUsage: Int = 9
    const val ApduResponseNotSent: Int = 10
    const val OtherError: Int = 11
    const val ValidationFailed: Int = 12
    const val NotSupported: Int = 13
}

private fun abiISmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramMaterialCharacteristics: CValue<GUID> get() = guidOf(0x6e5e4447u, 0x1552u, 0x591bu, 0xafa0387b26b7ac93uL)

class IVectorView_SmartCardCryptogramMaterialCharacteristics(ptr: COpaquePointer) : ComVector<windows.devices.smartcards.SmartCardCryptogramMaterialCharacteristics?>(ptr) {
    override operator fun get(index: UInt): windows.devices.smartcards.SmartCardCryptogramMaterialCharacteristics? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardCryptogramMaterialCharacteristics(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e5e4447u, 0x1552u, 0x591bu, 0xafa0387b26b7ac93uL)
    }
}

private fun abiISmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult"))
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult_6(ptr, out.ptr))
        out.value
    }
    val characteristics: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialCharacteristics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramMaterialCharacteristicsResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialCharacteristics(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2798e029u, 0xd687u, 0x4c92u, 0x86c6399e9a0ecb09uL)
    }
}

private fun abiISmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramMaterialPackageCharacteristics: CValue<GUID> get() = guidOf(0x94d937e9u, 0xedcu, 0x5dadu, 0xa3adb2eb5ab88671uL)

class IVectorView_SmartCardCryptogramMaterialPackageCharacteristics(ptr: COpaquePointer) : ComVector<windows.devices.smartcards.SmartCardCryptogramMaterialPackageCharacteristics?>(ptr) {
    override operator fun get(index: UInt): windows.devices.smartcards.SmartCardCryptogramMaterialPackageCharacteristics? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardCryptogramMaterialPackageCharacteristics(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d937e9u, 0xedcu, 0x5dadu, 0xa3adb2eb5ab88671uL)
    }
}

private fun abiISmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult"))
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult_6(ptr, out.ptr))
        out.value
    }
    val characteristics: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageCharacteristics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramMaterialPackageCharacteristicsResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageCharacteristics(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e6a8a5cu, 0x9773u, 0x46c4u, 0xa32fb1e543159e04uL)
    }
}

private fun abiISmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SmartCardCryptogramStorageKeyCharacteristics: CValue<GUID> get() = guidOf(0xf14872b9u, 0x7f4cu, 0x58f8u, 0x8bfaaf767f58971auL)

class IVectorView_SmartCardCryptogramStorageKeyCharacteristics(ptr: COpaquePointer) : ComVector<windows.devices.smartcards.SmartCardCryptogramStorageKeyCharacteristics?>(ptr) {
    override operator fun get(index: UInt): windows.devices.smartcards.SmartCardCryptogramStorageKeyCharacteristics? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardCryptogramStorageKeyCharacteristics(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf14872b9u, 0x7f4cu, 0x58f8u, 0x8bfaaf767f58971auL)
    }
}

private fun abiISmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult"))
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult_6(ptr, out.ptr))
        out.value
    }
    val characteristics: windows.devices.smartcards.IVectorView_SmartCardCryptogramStorageKeyCharacteristics? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramGetAllCryptogramStorageKeyCharacteristicsResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramStorageKeyCharacteristics(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c7ce857u, 0xa7e7u, 0x489du, 0xb9d6368061515012uL)
    }
}

private fun abiISmartCardCryptogramMaterialCharacteristics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialCharacteristics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramMaterialCharacteristics(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramMaterialCharacteristics"))
    val materialName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val allowedAlgorithms: windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm(it) }
    }
    val allowedProofOfPossessionAlgorithms: windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_8(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramMaterialPackageConfirmationResponseFormat(it) }
    }
    val allowedValidations: windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_9(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.IVectorView_SmartCardCryptogramAlgorithm(it) }
    }
    val materialType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_10(ptr, out.ptr))
        out.value
    }
    val protectionMethod: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_11(ptr, out.ptr))
        out.value
    }
    val protectionVersion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_12(ptr, out.ptr))
        out.value
    }
    val materialLength: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialCharacteristics_13(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc9ac5ccu, 0xc1d7u, 0x4153u, 0x923ba2d43c6c8d49uL)
    }
}

private fun abiISmartCardCryptogramMaterialPackageCharacteristics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialPackageCharacteristics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialPackageCharacteristics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialPackageCharacteristics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramMaterialPackageCharacteristics(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramMaterialPackageCharacteristics"))
    val packageName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialPackageCharacteristics_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val storageKeyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialPackageCharacteristics_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dateImported: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmartCardCryptogramMaterialPackageCharacteristics_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val packageFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialPackageCharacteristics_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffb58e1fu, 0x692u, 0x4c47u, 0x93cf34d91f9dcd00uL)
    }
}

object SmartCardCryptogramMaterialPackageConfirmationResponseFormat {
    const val None: Int = 0
    const val VisaHmac: Int = 1
}

object SmartCardCryptogramMaterialPackageFormat {
    const val None: Int = 0
    const val JweRsaPki: Int = 1
}

private fun abiISmartCardCryptogramMaterialPossessionProof_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramMaterialPossessionProof_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramMaterialPossessionProof(ptr: COpaquePointer) : Inspectable(ptr) {
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramMaterialPossessionProof_6(ptr, out.ptr))
        out.value
    }
    val proof: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramMaterialPossessionProof_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b9ab8cu, 0xa141u, 0x4135u, 0x9addb0d2e3aa1fc9uL)
    }
}

object SmartCardCryptogramMaterialProtectionMethod {
    const val None: Int = 0
    const val WhiteBoxing: Int = 1
}

object SmartCardCryptogramMaterialType {
    const val None: Int = 0
    const val StaticDataAuthentication: Int = 1
    const val TripleDes112: Int = 2
    const val Aes: Int = 3
    const val RsaPkcs1: Int = 4
}

object SmartCardCryptogramPlacementOptions {
    const val None: Int = 0
    const val UnitsAreInNibbles: Int = 1
    const val ChainOutput: Int = 2
}

private fun abiISmartCardCryptogramPlacementStep_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardCryptogramPlacementStep_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardCryptogramPlacementStep_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardCryptogramPlacementStep_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardCryptogramPlacementStep_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardCryptogramPlacementStep_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramPlacementStep_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramPlacementStep(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramPlacementStep"))
    var algorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_7(ptr, value))
        }
    var sourceData: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiISmartCardCryptogramPlacementStep_9(ptr, q0))
        }
    var cryptogramMaterialPackageName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmartCardCryptogramPlacementStep_11(ptr, h0))
        }
    var cryptogramMaterialName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISmartCardCryptogramPlacementStep_13(ptr, h0))
        }
    var templateOffset: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_15(ptr, value))
        }
    var cryptogramOffset: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_17(ptr, value))
        }
    var cryptogramLength: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_19(ptr, value))
        }
    var cryptogramPlacementOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_21(ptr, value))
        }
    var chainedOutputStep: windows.devices.smartcards.SmartCardCryptogramPlacementStep?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramPlacementStep_22(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardCryptogramPlacementStep(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardCryptogramPlacementStep_23(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x947b03ebu, 0x8342u, 0x4792u, 0xa2e5925636378a53uL)
    }
}

object SmartCardCryptogramStorageKeyAlgorithm {
    const val None: Int = 0
    const val Rsa2048: Int = 1
}

object SmartCardCryptogramStorageKeyCapabilities {
    const val None: Int = 0
    const val HardwareProtection: Int = 1
    const val UnlockPrompt: Int = 2
}

private fun abiISmartCardCryptogramStorageKeyCharacteristics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyCharacteristics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyCharacteristics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyCharacteristics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramStorageKeyCharacteristics(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardCryptogramStorageKeyCharacteristics"))
    val storageKeyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyCharacteristics_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dateCreated: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmartCardCryptogramStorageKeyCharacteristics_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val algorithm: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyCharacteristics_8(ptr, out.ptr))
        out.value
    }
    val capabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyCharacteristics_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8552546eu, 0x4457u, 0x4825u, 0xb464635471a39f5cuL)
    }
}

private fun abiISmartCardCryptogramStorageKeyInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardCryptogramStorageKeyInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardCryptogramStorageKeyInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_6(ptr, out.ptr))
        out.value
    }
    val publicKeyBlobType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_7(ptr, out.ptr))
        out.value
    }
    val publicKey: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val attestationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_9(ptr, out.ptr))
        out.value
    }
    val attestation: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val attestationCertificateChain: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_11(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val capabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo_12(ptr, out.ptr))
        out.value
    }
    val operationalRequirements: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardCryptogramStorageKeyInfo2_6(query(this@SmartCardCryptogramStorageKeyInfo.ptr, guidOf(0x440f9u, 0xf7fdu, 0x417du, 0x89e1fbb0382adc4duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77b0f00du, 0xb097u, 0x4f61u, 0xa26a9561639c9c3auL)
    }
}

object SmartCardCryptographicKeyAttestationStatus {
    const val NoAttestation: Int = 0
    const val SoftwareKeyWithoutTpm: Int = 1
    const val SoftwareKeyWithTpm: Int = 2
    const val TpmKeyUnknownAttestationStatus: Int = 3
    const val TpmKeyWithoutAttestationCapability: Int = 4
    const val TpmKeyWithTemporaryAttestationFailure: Int = 5
    const val TpmKeyWithLongTermAttestationFailure: Int = 6
    const val TpmKeyWithAttestation: Int = 7
}

object SmartCardEmulationCategory {
    const val Other: Int = 0
    const val Payment: Int = 1
}

object SmartCardEmulationType {
    const val Host: Int = 0
    const val Uicc: Int = 1
    const val EmbeddedSE: Int = 2
}

private fun abiISmartCardEmulator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulator2_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISmartCardEmulator2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardEmulator: CValue<GUID> get() = guidOf(0x1dd898f0u, 0xc825u, 0x5bf3u, 0x95644708932f955fuL)

private fun abiISmartCardEmulatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_SmartCardAppletIdGroupRegistration: CValue<GUID> get() = guidOf(0x45e34b9u, 0xf153u, 0x5920u, 0x99deed912ea38b1auL)

private fun abiISmartCardEmulatorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SmartCardAppletIdGroupRegistration(ptr: COpaquePointer) : ComVector<windows.devices.smartcards.SmartCardAppletIdGroupRegistration?>(ptr) {
    override operator fun get(index: UInt): windows.devices.smartcards.SmartCardAppletIdGroupRegistration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardAppletIdGroupRegistration(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb24324bau, 0x192bu, 0x568bu, 0x81cf9ac383406ed9uL)
    }
}

val IID_IAsyncOperation_SmartCardAppletIdGroupRegistration: CValue<GUID> get() = guidOf(0xd8030032u, 0x5f3cu, 0x50e8u, 0x91b8691c454609e8uL)

private fun abiISmartCardEmulatorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardEmulatorStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardEmulatorStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardEmulator(ptr: COpaquePointer) : Inspectable(ptr) {
    val enablementPolicy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardEmulator_6(ptr, out.ptr))
        out.value
    }
    fun onApduReceived(handler: (windows.devices.smartcards.SmartCardEmulator?, windows.devices.smartcards.SmartCardEmulatorApduReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SmartCardEmulator.ptr, guidOf(0xfe3fc0b8u, 0x8529u, 0x411au, 0x807b48edc2a0ab44uL)), 6, 7, delegate2(guidOf(0x146f9403u, 0x42f4u, 0x59a2u, 0xa85a8294af3e3e78uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.smartcards.SmartCardEmulator(it) }
            val p1 = lent(a1) { windows.devices.smartcards.SmartCardEmulatorApduReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onConnectionDeactivated(handler: (windows.devices.smartcards.SmartCardEmulator?, windows.devices.smartcards.SmartCardEmulatorConnectionDeactivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SmartCardEmulator.ptr, guidOf(0xfe3fc0b8u, 0x8529u, 0x411au, 0x807b48edc2a0ab44uL)), 8, 9, delegate2(guidOf(0xcb9840cbu, 0xcc46u, 0x5c37u, 0xab00dd23d77b263buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.smartcards.SmartCardEmulator(it) }
            val p1 = lent(a1) { windows.devices.smartcards.SmartCardEmulatorConnectionDeactivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiISmartCardEmulator2_10(query(this@SmartCardEmulator.ptr, guidOf(0xfe3fc0b8u, 0x8529u, 0x411au, 0x807b48edc2a0ab44uL))))
        Unit
    }
    fun isHostCardEmulationSupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISmartCardEmulator2_11(query(this@SmartCardEmulator.ptr, guidOf(0xfe3fc0b8u, 0x8529u, 0x411au, 0x807b48edc2a0ab44uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfb906b2u, 0x875eu, 0x47e5u, 0x8077e8bff1b1c6fbuL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISmartCardEmulatorStatics3_6(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x59ea142au, 0x9f09u, 0x43f5u, 0x8565cfa8148e4cb2uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun getDefaultAsync(): windows.devices.smartcards.SmartCardEmulator? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardEmulatorStatics_6(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x7a9bfc4bu, 0xc4d3u, 0x494fu, 0xb8a26215d81e85b2uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4982e406u, 0x52cu, 0x5782u, 0xa57d54f9f44f8412uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardEmulator(it) }
                }
            }
        }
    
        suspend fun getAppletIdGroupRegistrationsAsync(): windows.devices.smartcards.IVectorView_SmartCardAppletIdGroupRegistration? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardEmulatorStatics2_6(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x69ae9f8au, 0xb775u, 0x488bu, 0x84366c1e28ed731fuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdddeb324u, 0x2853u, 0x5e3cu, 0xa4d91ca8c577c02euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.IVectorView_SmartCardAppletIdGroupRegistration(it) }
                }
            }
        }
    
        suspend fun registerAppletIdGroupAsync(appletIdGroup: windows.devices.smartcards.SmartCardAppletIdGroup?): windows.devices.smartcards.SmartCardAppletIdGroupRegistration? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardEmulatorStatics2_7(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x69ae9f8au, 0xb775u, 0x488bu, 0x84366c1e28ed731fuL)), appletIdGroup?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x371045fbu, 0x4994u, 0x5413u, 0x89beba4e97ad82a0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardAppletIdGroupRegistration(it) }
                }
            }
        }
    
        suspend fun unregisterAppletIdGroupAsync(registration: windows.devices.smartcards.SmartCardAppletIdGroupRegistration?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardEmulatorStatics2_8(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x69ae9f8au, 0xb775u, 0x488bu, 0x84366c1e28ed731fuL)), registration?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        val maxAppletIdGroupRegistrations: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiISmartCardEmulatorStatics2_9(factory("Windows.Devices.SmartCards.SmartCardEmulator", guidOf(0x69ae9f8au, 0xb775u, 0x488bu, 0x84366c1e28ed731fuL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiISmartCardEmulatorApduReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorApduReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorApduReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardEmulatorApduReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorApduReceivedEventArgsWithCryptograms_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISmartCardEmulatorApduReceivedEventArgsWithCryptograms_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISmartCardEmulatorApduReceivedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorApduReceivedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SmartCardEmulatorApduReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val commandApdu: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardEmulatorApduReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val connectionProperties: windows.devices.smartcards.SmartCardEmulatorConnectionProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardEmulatorApduReceivedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardEmulatorConnectionProperties(it) }
    }
    suspend fun tryRespondAsync(responseApdu: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = responseApdu?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardEmulatorApduReceivedEventArgs_8(ptr, q0, out.ptr))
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
    val automaticResponseStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardEmulatorApduReceivedEventArgs_9(ptr, out.ptr))
        out.value
    }
    suspend fun tryRespondWithCryptogramsAsync(responseTemplate: Inspectable?, cryptogramPlacementSteps: Inspectable?): Int {
        val operation = memScoped {
            val q0 = responseTemplate?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = cryptogramPlacementSteps?.let { query(it.ptr, guidOf(0x234ab631u, 0xed5fu, 0x51bcu, 0x8a8ad5f3495f32deuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardEmulatorApduReceivedEventArgsWithCryptograms_6(query(this@SmartCardEmulatorApduReceivedEventArgs.ptr, guidOf(0xd550bac7u, 0xb7bfu, 0x4e29u, 0x92940c4ac3c941bduL)), q0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun tryRespondWithCryptogramsAsync(responseTemplate: Inspectable?, cryptogramPlacementSteps: Inspectable?, nextState: Inspectable?): Int {
        val operation = memScoped {
            val q0 = responseTemplate?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = cryptogramPlacementSteps?.let { query(it.ptr, guidOf(0x234ab631u, 0xed5fu, 0x51bcu, 0x8a8ad5f3495f32deuL)) }
            val q2 = nextState?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardEmulatorApduReceivedEventArgsWithCryptograms_7(query(this@SmartCardEmulatorApduReceivedEventArgs.ptr, guidOf(0xd550bac7u, 0xb7bfu, 0x4e29u, 0x92940c4ac3c941bduL)), q0, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc6c447c7u, 0xa60du, 0x500au, 0x9bfe59f25c33e979uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val state: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardEmulatorApduReceivedEventArgs2_6(query(this@SmartCardEmulatorApduReceivedEventArgs.ptr, guidOf(0x8bf93df0u, 0x22e1u, 0x4238u, 0x861094ce4a965425uL)), out.ptr))
        out.value
    }
    suspend fun tryRespondAsync(responseApdu: Inspectable?, nextState: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = responseApdu?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q1 = nextState?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardEmulatorApduReceivedEventArgs2_7(query(this@SmartCardEmulatorApduReceivedEventArgs.ptr, guidOf(0x8bf93df0u, 0x22e1u, 0x4238u, 0x861094ce4a965425uL)), q0, q1, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd55d1576u, 0x69d2u, 0x5333u, 0x5b5ff8c0d6e9f09fuL)
    }
}

private fun abiISmartCardEmulatorConnectionDeactivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardEmulatorConnectionDeactivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardEmulatorConnectionDeactivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val connectionProperties: windows.devices.smartcards.SmartCardEmulatorConnectionProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardEmulatorConnectionDeactivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardEmulatorConnectionProperties(it) }
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardEmulatorConnectionDeactivatedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2186d8d3u, 0xc5ebu, 0x5262u, 0x43df62a0a1b55557uL)
    }
}

object SmartCardEmulatorConnectionDeactivatedReason {
    const val ConnectionLost: Int = 0
    const val ConnectionRedirected: Int = 1
}

private fun abiISmartCardEmulatorConnectionProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardEmulatorConnectionProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardEmulatorConnectionProperties_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e2ca5eeu, 0xf969u, 0x507du, 0x6cf934e2d18df311uL)
    }
}

object SmartCardEmulatorConnectionSource {
    const val Unknown: Int = 0
    const val NfcReader: Int = 1
}

object SmartCardEmulatorEnablementPolicy {
    const val Never: Int = 0
    const val Always: Int = 1
    const val ScreenOn: Int = 2
    const val ScreenUnlocked: Int = 3
}

object SmartCardLaunchBehavior {
    const val Default: Int = 0
    const val AboveLock: Int = 1
}

object SmartCardPinCharacterPolicyOption {
    const val Allow: Int = 0
    const val RequireAtLeastOne: Int = 1
    const val Disallow: Int = 2
}

private fun abiISmartCardPinPolicy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardPinPolicy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISmartCardPinPolicy_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardPinPolicy_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardPinPolicy_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISmartCardPinPolicy_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinPolicy_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class SmartCardPinPolicy(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.SmartCards.SmartCardPinPolicy"))
    var minLength: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardPinPolicy_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_7(ptr, value))
        }
    var maxLength: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISmartCardPinPolicy_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_9(ptr, value))
        }
    var uppercaseLetters: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardPinPolicy_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_11(ptr, value))
        }
    var lowercaseLetters: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardPinPolicy_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_13(ptr, value))
        }
    var digits: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardPinPolicy_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_15(ptr, value))
        }
    var specialCharacters: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardPinPolicy_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISmartCardPinPolicy_17(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x183ce184u, 0x4db6u, 0x4841u, 0xac9e2ac1f39b7304uL)
    }
}

private fun abiISmartCardPinResetDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SmartCardPinResetDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiISmartCardPinResetDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18c94aacu, 0x7805u, 0x4004u, 0x85e4bbefac8f6884uL)
    }
}

private fun abiISmartCardPinResetRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinResetRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinResetRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardPinResetRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardPinResetRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val challenge: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardPinResetRequest_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISmartCardPinResetRequest_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun getDeferral(): windows.devices.smartcards.SmartCardPinResetDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardPinResetRequest_8(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardPinResetDeferral(it) }
    }
    fun setResponse(response: Inspectable?): Unit = memScoped {
        val q0 = response?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiISmartCardPinResetRequest_9(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12fe3c4du, 0x5fb9u, 0x4e8eu, 0x9ff661f475124fefuL)
    }
}

private fun abiISmartCardProvisioning_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Guid: CValue<GUID> get() = guidOf(0x6607bc41u, 0x294bu, 0x5975u, 0x9c3f4b49836d0916uL)

private fun abiISmartCardProvisioning_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiISmartCardProvisioning_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardChallengeContext: CValue<GUID> get() = guidOf(0x1c650663u, 0x3f68u, 0x599bu, 0xb9d4c350f13ee4e4uL)

private fun abiISmartCardProvisioning_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardProvisioning_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardProvisioning_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardProvisioning2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardProvisioning: CValue<GUID> get() = guidOf(0x6184fc80u, 0xb752u, 0x5ce8u, 0xa136f57174bb9309uL)

private fun abiISmartCardProvisioningStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISmartCardProvisioningStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardProvisioningStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISmartCardProvisioningStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmartCardProvisioning(ptr: COpaquePointer) : Inspectable(ptr) {
    val smartCard: windows.devices.smartcards.SmartCard? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardProvisioning_6(ptr, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCard(it) }
    }
    suspend fun getNameAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardProvisioning_8(ptr, out.ptr))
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
    suspend fun getChallengeContextAsync(): windows.devices.smartcards.SmartCardChallengeContext? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardProvisioning_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x96b172f6u, 0xdedbu, 0x5f3eu, 0xaf907b0f10219352uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.SmartCardChallengeContext(it) }
            }
        }
    }
    suspend fun requestPinChangeAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardProvisioning_10(ptr, out.ptr))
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
    suspend fun requestPinResetAsync(handler0: (windows.devices.smartcards.SmartCardProvisioning?, windows.devices.smartcards.SmartCardPinResetRequest?) -> Unit): Boolean {
        val operation = memScoped {
            val d0 = delegate2(guidOf(0x138d5e40u, 0xf3bcu, 0x4a5cu, 0xb41d4b4ef684e237uL)) { a0, a1 ->
                val p0 = lent(a0) { windows.devices.smartcards.SmartCardProvisioning(it) }
                val p1 = lent(a1) { windows.devices.smartcards.SmartCardPinResetRequest(it) }
                handler0(p0, p1)
                p0?.release()
                p1?.release()
            }
            defer { releaseRef(d0) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardProvisioning_11(ptr, d0, out.ptr))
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
    suspend fun getAuthorityKeyContainerNameAsync(): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardProvisioning2_6(query(this@SmartCardProvisioning.ptr, guidOf(0x10fd28ebu, 0x3f79u, 0x4b66u, 0x9b7c11c149b7d0bcuL)), out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19eeedbdu, 0x1fabu, 0x477cu, 0xb7121a2c5af1fd6euL)
        suspend fun requestAttestedVirtualSmartCardCreationAsync(friendlyName: String, administrativeKey: Inspectable?, pinPolicy: windows.devices.smartcards.SmartCardPinPolicy?): windows.devices.smartcards.SmartCardProvisioning? {
            val operation = memScoped {
                val h0 = hstringOf(friendlyName)
                val q1 = administrativeKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardProvisioningStatics2_6(factory("Windows.Devices.SmartCards.SmartCardProvisioning", guidOf(0x3447c6a8u, 0xc9a0u, 0x4bd6u, 0xb50d251f4e8d3a62uL)), h0, q1, pinPolicy?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7a2e58dcu, 0x22eeu, 0x5cb8u, 0x83cca7a61b9dcd2cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardProvisioning(it) }
                }
            }
        }
    
        suspend fun fromSmartCardAsync(card: windows.devices.smartcards.SmartCard?): windows.devices.smartcards.SmartCardProvisioning? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardProvisioningStatics_6(factory("Windows.Devices.SmartCards.SmartCardProvisioning", guidOf(0x13882848u, 0xd13u, 0x4e70u, 0x973551daeca5254fuL)), card?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7a2e58dcu, 0x22eeu, 0x5cb8u, 0x83cca7a61b9dcd2cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardProvisioning(it) }
                }
            }
        }
    
        suspend fun requestVirtualSmartCardCreationAsync(friendlyName: String, administrativeKey: Inspectable?, pinPolicy: windows.devices.smartcards.SmartCardPinPolicy?): windows.devices.smartcards.SmartCardProvisioning? {
            val operation = memScoped {
                val h0 = hstringOf(friendlyName)
                val q1 = administrativeKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardProvisioningStatics_7(factory("Windows.Devices.SmartCards.SmartCardProvisioning", guidOf(0x13882848u, 0xd13u, 0x4e70u, 0x973551daeca5254fuL)), h0, q1, pinPolicy?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7a2e58dcu, 0x22eeu, 0x5cb8u, 0x83cca7a61b9dcd2cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardProvisioning(it) }
                }
            }
        }
    
        suspend fun requestVirtualSmartCardDeletionAsync(card: windows.devices.smartcards.SmartCard?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardProvisioningStatics_9(factory("Windows.Devices.SmartCards.SmartCardProvisioning", guidOf(0x13882848u, 0xd13u, 0x4e70u, 0x973551daeca5254fuL)), card?.ptr, out.ptr))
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
    
    }
}

private fun abiISmartCardReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SmartCardReaderStatus: CValue<GUID> get() = guidOf(0x5ae402fau, 0x1f22u, 0x5570u, 0xa0c8b2320adedb81uL)

private fun abiISmartCardReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_SmartCard: CValue<GUID> get() = guidOf(0x3b2691b2u, 0xfc5eu, 0x59ffu, 0x8c6fe6dd29a967fcuL)

private fun abiISmartCardReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SmartCard(ptr: COpaquePointer) : ComVector<windows.devices.smartcards.SmartCard?>(ptr) {
    override operator fun get(index: UInt): windows.devices.smartcards.SmartCard? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_8242(ptr, index, out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCard(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_8243(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bee6991u, 0x3508u, 0x5f03u, 0xa2f490a5ddb26bd8uL)
    }
}

private fun abiISmartCardReaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardReaderStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_SmartCardReader: CValue<GUID> get() = guidOf(0x36a830du, 0xbbcau, 0x5cb9u, 0x977fb29ea3042149uL)

private fun abiISmartCardReaderStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SmartCardReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardReader_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardReader_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardReader_8(ptr, out.ptr))
        out.value
    }
    suspend fun getStatusAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardReader_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3d7e6ea9u, 0xe739u, 0x555cu, 0x9c0207396c5321f5uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun findAllCardsAsync(): windows.devices.smartcards.IVectorView_SmartCard? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardReader_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xbfea3fadu, 0x411eu, 0x5721u, 0x88f592c9b9fbbe14uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.smartcards.IVectorView_SmartCard(it) }
            }
        }
    }
    fun onCardAdded(handler: (windows.devices.smartcards.SmartCardReader?, windows.devices.smartcards.CardAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xd36f2db9u, 0x5674u, 0x5f74u, 0x9f693cdc4559999fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.smartcards.SmartCardReader(it) }
            val p1 = lent(a1) { windows.devices.smartcards.CardAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCardRemoved(handler: (windows.devices.smartcards.SmartCardReader?, windows.devices.smartcards.CardRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x69da07c6u, 0xb266u, 0x5a1cu, 0x937cd82b4a8232c6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.smartcards.SmartCardReader(it) }
            val p1 = lent(a1) { windows.devices.smartcards.CardRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1074b4e0u, 0x54c2u, 0x4df0u, 0x817a14c14378f06cuL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardReaderStatics_6(factory("Windows.Devices.SmartCards.SmartCardReader", guidOf(0x103c04e1u, 0xa1cau, 0x48f2u, 0xa2815b6f669af107uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(kind: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardReaderStatics_7(factory("Windows.Devices.SmartCards.SmartCardReader", guidOf(0x103c04e1u, 0xa1cau, 0x48f2u, 0xa2815b6f669af107uL)), kind, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.smartcards.SmartCardReader? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISmartCardReaderStatics_8(factory("Windows.Devices.SmartCards.SmartCardReader", guidOf(0x103c04e1u, 0xa1cau, 0x48f2u, 0xa2815b6f669af107uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x20d3244du, 0x375au, 0x5f7du, 0x8944164fdfed4239uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.smartcards.SmartCardReader(it) }
                }
            }
        }
    
    }
}

object SmartCardReaderKind {
    const val Any: Int = 0
    const val Generic: Int = 1
    const val Tpm: Int = 2
    const val Nfc: Int = 3
    const val Uicc: Int = 4
    const val EmbeddedSE: Int = 5
}

object SmartCardReaderStatus {
    const val Disconnected: Int = 0
    const val Ready: Int = 1
    const val Exclusive: Int = 2
}

object SmartCardStatus {
    const val Disconnected: Int = 0
    const val Ready: Int = 1
    const val Shared: Int = 2
    const val Exclusive: Int = 3
    const val Unresponsive: Int = 4
}

private fun abiISmartCardTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardTriggerDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISmartCardTriggerDetails2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISmartCardTriggerDetails2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISmartCardTriggerDetails3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartCardTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val triggerType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISmartCardTriggerDetails_6(ptr, out.ptr))
        out.value
    }
    val sourceAppletId: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val triggerData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardTriggerDetails_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val emulator: windows.devices.smartcards.SmartCardEmulator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardTriggerDetails2_6(query(this@SmartCardTriggerDetails.ptr, guidOf(0x2945c569u, 0x8975u, 0x4a51u, 0x9e1a5f8a76ee51afuL)), out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCardEmulator(it) }
    }
    suspend fun tryLaunchCurrentAppAsync(arguments: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardTriggerDetails2_7(query(this@SmartCardTriggerDetails.ptr, guidOf(0x2945c569u, 0x8975u, 0x4a51u, 0x9e1a5f8a76ee51afuL)), h0, out.ptr))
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
    suspend fun tryLaunchCurrentAppAsync(arguments: String, behavior: Int): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISmartCardTriggerDetails2_8(query(this@SmartCardTriggerDetails.ptr, guidOf(0x2945c569u, 0x8975u, 0x4a51u, 0x9e1a5f8a76ee51afuL)), h0, behavior, out.ptr))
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
    val smartCard: windows.devices.smartcards.SmartCard? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISmartCardTriggerDetails3_6(query(this@SmartCardTriggerDetails.ptr, guidOf(0xb3e2c27du, 0x18c6u, 0x4ba8u, 0x8376ef03d4912666uL)), out.ptr))
        out.value?.let { windows.devices.smartcards.SmartCard(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f9bf11eu, 0x39efu, 0x4f2bu, 0xb44f0a9155b177bcuL)
    }
}

object SmartCardTriggerType {
    const val EmulatorTransaction: Int = 0
    const val EmulatorNearFieldEntry: Int = 1
    const val EmulatorNearFieldExit: Int = 2
    const val EmulatorHostApplicationActivated: Int = 3
    const val EmulatorAppletIdGroupRegistrationChanged: Int = 4
    const val ReaderCardAdded: Int = 5
}

object SmartCardUnlockPromptingBehavior {
    const val AllowUnlockPrompt: Int = 0
    const val RequireUnlockPrompt: Int = 1
    const val PreventUnlockPrompt: Int = 2
}

