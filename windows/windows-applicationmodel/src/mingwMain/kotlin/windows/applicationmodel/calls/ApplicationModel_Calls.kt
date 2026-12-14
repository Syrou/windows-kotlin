@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.calls

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAcceptedVoipPhoneCallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcceptedVoipPhoneCallOptions_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_1237(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_1238(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_1239(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_1240(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1239(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1240(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_1241(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_1242(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_1243(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_1244(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_1245(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_1246(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_1247(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1237(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1238(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.calls.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1241(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_1242(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_1243(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1244(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_1245(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1246(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1247(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIAcceptedVoipPhoneCallOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_1249(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_1250(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_1251(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_1249(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_1250(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_1251(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_1252(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.calls.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_1252(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIAcceptedVoipPhoneCallOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AcceptedVoipPhoneCallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(associatedDeviceIds: Inspectable?) : this(newAcceptedVoipPhoneCallOptions0(associatedDeviceIds))
    constructor() : this(activate("Windows.ApplicationModel.Calls.AcceptedVoipPhoneCallOptions"))
    var context: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAcceptedVoipPhoneCallOptions_7(ptr, h0))
        }
    var contactName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAcceptedVoipPhoneCallOptions_9(ptr, h0))
        }
    var contactNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAcceptedVoipPhoneCallOptions_11(ptr, h0))
        }
    var serviceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAcceptedVoipPhoneCallOptions_13(ptr, h0))
        }
    var media: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAcceptedVoipPhoneCallOptions_15(ptr, value))
        }
    val associatedDeviceIds: windows.applicationmodel.calls.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcceptedVoipPhoneCallOptions_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe519c726u, 0xb86fu, 0x5addu, 0x8ae20f46acd9232duL)
    }
}

private fun newAcceptedVoipPhoneCallOptions0(associatedDeviceIds: Inspectable?): COpaquePointer = memScoped {
    val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAcceptedVoipPhoneCallOptionsFactory_6(factory("Windows.ApplicationModel.Calls.AcceptedVoipPhoneCallOptions", guidOf(0x6cf8a79bu, 0xacc1u, 0x54ceu, 0xa75dcc78d17690c8uL)), q0, out.ptr))
    out.value!!
}

private fun abiIAppInitiatedVoipPhoneCallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptions_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInitiatedVoipPhoneCallOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInitiatedVoipPhoneCallOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppInitiatedVoipPhoneCallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(associatedDeviceIds: Inspectable?) : this(newAppInitiatedVoipPhoneCallOptions0(associatedDeviceIds))
    constructor() : this(activate("Windows.ApplicationModel.Calls.AppInitiatedVoipPhoneCallOptions"))
    var context: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInitiatedVoipPhoneCallOptions_7(ptr, h0))
        }
    var contactName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInitiatedVoipPhoneCallOptions_9(ptr, h0))
        }
    var contactNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInitiatedVoipPhoneCallOptions_11(ptr, h0))
        }
    var serviceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInitiatedVoipPhoneCallOptions_13(ptr, h0))
        }
    var media: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInitiatedVoipPhoneCallOptions_15(ptr, value))
        }
    val associatedDeviceIds: windows.applicationmodel.calls.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInitiatedVoipPhoneCallOptions_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86bebf63u, 0xff5au, 0x57fdu, 0x84c62d2cf18302f8uL)
    }
}

private fun newAppInitiatedVoipPhoneCallOptions0(associatedDeviceIds: Inspectable?): COpaquePointer = memScoped {
    val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAppInitiatedVoipPhoneCallOptionsFactory_6(factory("Windows.ApplicationModel.Calls.AppInitiatedVoipPhoneCallOptions", guidOf(0xca46c30cu, 0xf779u, 0x5f3bu, 0x8ebca635e7f652b5uL)), q0, out.ptr))
    out.value!!
}

private fun abiICallAnswerEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICallAnswerEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CallAnswerEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val acceptedMedia: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICallAnswerEventArgs_6(ptr, out.ptr))
        out.value
    }
    val sourceDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICallAnswerEventArgs2_6(query(this@CallAnswerEventArgs.ptr, guidOf(0x408208f7u, 0xc3f7u, 0x579au, 0x800d541082cba051uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd789617u, 0x2dd7u, 0x4c8cu, 0xb2bd95d17a5bb733uL)
    }
}

private fun abiICallRejectEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CallRejectEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val rejectReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICallRejectEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda47fad7u, 0x13d4u, 0x4d92u, 0xa1c2b77811ee37ecuL)
    }
}

private fun abiICallStateChangeEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CallStateChangeEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICallStateChangeEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeab2349eu, 0x66f5u, 0x47f9u, 0x9fb5459c5198c720uL)
    }
}

object CellularDtmfMode {
    const val Continuous: Int = 0
    const val Burst: Int = 1
}

object DtmfKey {
    const val D0: Int = 0
    const val D1: Int = 1
    const val D2: Int = 2
    const val D3: Int = 3
    const val D4: Int = 4
    const val D5: Int = 5
    const val D6: Int = 6
    const val D7: Int = 7
    const val D8: Int = 8
    const val D9: Int = 9
    const val Star: Int = 10
    const val Pound: Int = 11
}

object DtmfToneAudioPlayback {
    const val Play: Int = 0
    const val DoNotPlay: Int = 1
}

private fun abiIIncomingVoipPhoneCallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIncomingVoipPhoneCallOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIIncomingVoipPhoneCallOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptions_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIncomingVoipPhoneCallOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IncomingVoipPhoneCallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Calls.IncomingVoipPhoneCallOptions"))
    constructor(associatedDeviceIds: Inspectable?) : this(newIncomingVoipPhoneCallOptions0(associatedDeviceIds))
    var context: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_7(ptr, h0))
        }
    var contactName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_9(ptr, h0))
        }
    var contactNumber: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_11(ptr, h0))
        }
    var contactImage: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIIncomingVoipPhoneCallOptions_13(ptr, value?.ptr))
        }
    var serviceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_15(ptr, h0))
        }
    var brandingImage: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_16(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIIncomingVoipPhoneCallOptions_17(ptr, value?.ptr))
        }
    var callDetails: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_19(ptr, h0))
        }
    var ringtone: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_20(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIIncomingVoipPhoneCallOptions_21(ptr, value?.ptr))
        }
    var media: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIncomingVoipPhoneCallOptions_23(ptr, value))
        }
    var ringTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIncomingVoipPhoneCallOptions_24(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIIncomingVoipPhoneCallOptions_25(ptr, byValue(s0, 8L)))
        }
    var contactRemoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_26(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIncomingVoipPhoneCallOptions_27(ptr, h0))
        }
    val associatedDeviceIds: windows.applicationmodel.calls.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIncomingVoipPhoneCallOptions_28(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4379fcd6u, 0xddd0u, 0x5e9bu, 0x81d85110495764aeuL)
    }
}

private fun newIncomingVoipPhoneCallOptions0(associatedDeviceIds: Inspectable?): COpaquePointer = memScoped {
    val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIIncomingVoipPhoneCallOptionsFactory_6(factory("Windows.ApplicationModel.Calls.IncomingVoipPhoneCallOptions", guidOf(0x74062de4u, 0x8f0u, 0x5649u, 0xbd8089ea87185c78uL)), q0, out.ptr))
    out.value!!
}

private fun abiILockScreenCallEndCallDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class LockScreenCallEndCallDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiILockScreenCallEndCallDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dd7ed0du, 0x98edu, 0x4041u, 0x963250ff812b773fuL)
    }
}

private fun abiILockScreenCallEndRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenCallEndRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LockScreenCallEndRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.calls.LockScreenCallEndCallDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenCallEndRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.LockScreenCallEndCallDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILockScreenCallEndRequestedEventArgs_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8190a363u, 0x6f27u, 0x46e9u, 0xaeb6c0ae83e47dc7uL)
    }
}

private fun abiILockScreenCallUI_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILockScreenCallUI_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenCallUI_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LockScreenCallUI(ptr: COpaquePointer) : Inspectable(ptr) {
    fun dismiss(): Unit = memScoped {
        checkHresult(abiILockScreenCallUI_6(ptr))
        Unit
    }
    fun onEndRequested(handler: (windows.applicationmodel.calls.LockScreenCallUI?, windows.applicationmodel.calls.LockScreenCallEndRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x92f7c40eu, 0xe7b9u, 0x5f68u, 0x98f056fb89015806uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.LockScreenCallUI(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.LockScreenCallEndRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.applicationmodel.calls.LockScreenCallUI?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xaddada2au, 0xe5a7u, 0x5921u, 0xb7e017323adf7382uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.LockScreenCallUI(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var callTitle: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenCallUI_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILockScreenCallUI_12(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc596fd8du, 0x73c9u, 0x4a14u, 0xb021ec1c50a3b727uL)
    }
}

private fun abiIMuteChangeEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MuteChangeEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val muted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMuteChangeEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8585e159u, 0xc41u, 0x432cu, 0x814dc5f1fdf530beuL)
    }
}

private fun abiIOutgoingVoipPhoneCallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptions_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOutgoingVoipPhoneCallOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOutgoingVoipPhoneCallOptionsFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class OutgoingVoipPhoneCallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(associatedDeviceIds: Inspectable?) : this(newOutgoingVoipPhoneCallOptions0(associatedDeviceIds))
    constructor() : this(activate("Windows.ApplicationModel.Calls.OutgoingVoipPhoneCallOptions"))
    var context: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOutgoingVoipPhoneCallOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIOutgoingVoipPhoneCallOptions_7(ptr, h0))
        }
    var contactName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOutgoingVoipPhoneCallOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIOutgoingVoipPhoneCallOptions_9(ptr, h0))
        }
    var serviceName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOutgoingVoipPhoneCallOptions_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIOutgoingVoipPhoneCallOptions_11(ptr, h0))
        }
    var media: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIOutgoingVoipPhoneCallOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIOutgoingVoipPhoneCallOptions_13(ptr, value))
        }
    val associatedDeviceIds: windows.applicationmodel.calls.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOutgoingVoipPhoneCallOptions_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6c59b57u, 0x57beu, 0x524fu, 0x9dc1f2c12e5d1bccuL)
    }
}

private fun newOutgoingVoipPhoneCallOptions0(associatedDeviceIds: Inspectable?): COpaquePointer = memScoped {
    val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIOutgoingVoipPhoneCallOptionsFactory_6(factory("Windows.ApplicationModel.Calls.OutgoingVoipPhoneCallOptions", guidOf(0x2ea2c6f4u, 0xb7au, 0x5789u, 0x9d33fe3271fdefa8uL)), q0, out.ptr))
    out.value!!
}

object PhoneAudioRoutingEndpoint {
    const val Default: Int = 0
    const val Bluetooth: Int = 1
    const val Speakerphone: Int = 2
}

private fun abiIPhoneCall_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PhoneCallInfo: CValue<GUID> get() = guidOf(0x5b8546d0u, 0xf662u, 0x55f1u, 0xbd47bf33a7f63fa9uL)

private fun abiIPhoneCall_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PhoneCallOperationStatus: CValue<GUID> get() = guidOf(0x286df3a1u, 0x2f43u, 0x5b7au, 0x984f66b8a43b9876uL)

private fun abiIPhoneCall_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_20(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIPhoneCall_21(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIPhoneCall_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCall_34(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhoneCall_35(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhoneCallStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneCall(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onStatusChanged(handler: (windows.applicationmodel.calls.PhoneCall?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x6dde6f30u, 0x654au, 0x5faeu, 0x994d8200049bd6dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneCall(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAudioDeviceChanged(handler: (windows.applicationmodel.calls.PhoneCall?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x6dde6f30u, 0x654au, 0x5faeu, 0x994d8200049bd6dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneCall(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onIsMutedChanged(handler: (windows.applicationmodel.calls.PhoneCall?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x6dde6f30u, 0x654au, 0x5faeu, 0x994d8200049bd6dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneCall(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val callId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCall_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isMuted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCall_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_14(ptr, out.ptr))
        out.value
    }
    val audioDevice: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_15(ptr, out.ptr))
        out.value
    }
    fun getPhoneCallInfo(): windows.applicationmodel.calls.PhoneCallInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCall_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallInfo(it) }
    }
    suspend fun getPhoneCallInfoAsync(): windows.applicationmodel.calls.PhoneCallInfo? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x29a6debdu, 0xbfe0u, 0x5e5du, 0x958de77db3079a79uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.PhoneCallInfo(it) }
            }
        }
    }
    fun end(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_18(ptr, out.ptr))
        out.value
    }
    suspend fun endAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun sendDtmfKey(key: Int, dtmfToneAudioPlayback: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_20(ptr, key, dtmfToneAudioPlayback, out.ptr))
        out.value
    }
    suspend fun sendDtmfKeyAsync(key: Int, dtmfToneAudioPlayback: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_21(ptr, key, dtmfToneAudioPlayback, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun acceptIncoming(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_22(ptr, out.ptr))
        out.value
    }
    suspend fun acceptIncomingAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun hold(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_24(ptr, out.ptr))
        out.value
    }
    suspend fun holdAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_25(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun resumeFromHold(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_26(ptr, out.ptr))
        out.value
    }
    suspend fun resumeFromHoldAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_27(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun mute(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_28(ptr, out.ptr))
        out.value
    }
    suspend fun muteAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_29(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun unmute(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_30(ptr, out.ptr))
        out.value
    }
    suspend fun unmuteAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_31(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun rejectIncoming(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_32(ptr, out.ptr))
        out.value
    }
    suspend fun rejectIncomingAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_33(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun changeAudioDevice(endpoint: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCall_34(ptr, endpoint, out.ptr))
        out.value
    }
    suspend fun changeAudioDeviceAsync(endpoint: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCall_35(ptr, endpoint, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6e80ae96u, 0x2731u, 0x51f9u, 0x837553e6c5e2ad8auL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc14ed0f8u, 0xc17du, 0x59d2u, 0x962866e545b6cd21uL)
        fun getFromId(callId: String): windows.applicationmodel.calls.PhoneCall? = memScoped {
            val h0 = hstringOf(callId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallStatics_6(factory("Windows.ApplicationModel.Calls.PhoneCall", guidOf(0x2218eeabu, 0xf60bu, 0x53e7u, 0xba135aeafbc22957uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.calls.PhoneCall(it) }
        }
    
    }
}

object PhoneCallAudioDevice {
    const val Unknown: Int = 0
    const val LocalDevice: Int = 1
    const val RemoteDevice: Int = 2
}

private fun abiIPhoneCallBlockingStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallBlockingStatics_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallBlockingStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallBlockingStatics_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPhoneCallBlockingStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneCallBlocking(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        var blockUnknownNumbers: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallBlockingStatics_6(factory("Windows.ApplicationModel.Calls.PhoneCallBlocking", guidOf(0x19646f84u, 0x2b79u, 0x26f1u, 0xa46f694be043f313uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIPhoneCallBlockingStatics_7(factory("Windows.ApplicationModel.Calls.PhoneCallBlocking", guidOf(0x19646f84u, 0x2b79u, 0x26f1u, 0xa46f694be043f313uL)), (if (value) 1 else 0).toUByte()))
            }
    
        var blockPrivateNumbers: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallBlockingStatics_8(factory("Windows.ApplicationModel.Calls.PhoneCallBlocking", guidOf(0x19646f84u, 0x2b79u, 0x26f1u, 0xa46f694be043f313uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiIPhoneCallBlockingStatics_9(factory("Windows.ApplicationModel.Calls.PhoneCallBlocking", guidOf(0x19646f84u, 0x2b79u, 0x26f1u, 0xa46f694be043f313uL)), (if (value) 1 else 0).toUByte()))
            }
    
        suspend fun setCallBlockingListAsync(phoneNumberList: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = phoneNumberList?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhoneCallBlockingStatics_10(factory("Windows.ApplicationModel.Calls.PhoneCallBlocking", guidOf(0x19646f84u, 0x2b79u, 0x26f1u, 0xa46f694be043f313uL)), q0, out.ptr))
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

object PhoneCallDirection {
    const val Unknown: Int = 0
    const val Incoming: Int = 1
    const val Outgoing: Int = 2
}

private fun abiIPhoneCallHistoryEntry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_1344(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_1344(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIPhoneCallHistoryEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_18(self: COpaquePointer?, a0: UByte): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_26(self: COpaquePointer?, a0: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntry_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhoneCallHistoryEntry_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhoneCallHistoryEntry_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhoneCallHistoryEntry_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntry_39(self: COpaquePointer?, a0: Long): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class PhoneCallHistoryEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Calls.PhoneCallHistoryEntry"))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var address: windows.applicationmodel.calls.PhoneCallHistoryEntryAddress?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntryAddress(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_8(ptr, value?.ptr))
        }
    var duration: windows.applicationmodel.calls.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_9(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIPhoneCallHistoryEntry_10(ptr, q0))
        }
    var isCallerIdBlocked: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_12(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isEmergency: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_14(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isIncoming: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isMissed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_18(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRinging: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isSeen: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isSuppressed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_24(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isVoicemail: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallHistoryEntry_25(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_26(ptr, (if (value) 1 else 0).toUByte()))
        }
    var media: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallHistoryEntry_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_28(ptr, value))
        }
    var otherAppReadAccess: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallHistoryEntry_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_30(ptr, value))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_31(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallHistoryEntry_32(ptr, h0))
        }
    val sourceDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_33(ptr, out.ptr))
        takeHstring(out.value)
    }
    var sourceId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntry_34(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallHistoryEntry_35(ptr, h0))
        }
    var sourceIdKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallHistoryEntry_36(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntry_37(ptr, value))
        }
    var startTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhoneCallHistoryEntry_38(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPhoneCallHistoryEntry_39(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfab0e129u, 0x32a4u, 0x4b85u, 0x83d1f90d8c23a857uL)
    }
}

private fun abiIPhoneCallHistoryEntryAddress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryAddress_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhoneCallHistoryEntryAddressFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class PhoneCallHistoryEntryAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(rawAddress: String, rawAddressKind: Int) : this(newPhoneCallHistoryEntryAddress0(rawAddress, rawAddressKind))
    constructor() : this(activate("Windows.ApplicationModel.Calls.PhoneCallHistoryEntryAddress"))
    var contactId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntryAddress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallHistoryEntryAddress_7(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntryAddress_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallHistoryEntryAddress_9(ptr, h0))
        }
    var rawAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntryAddress_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneCallHistoryEntryAddress_11(ptr, h0))
        }
    var rawAddressKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallHistoryEntryAddress_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntryAddress_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30f159dau, 0x3955u, 0x4042u, 0x84e666eebf82e67fuL)
    }
}

private fun newPhoneCallHistoryEntryAddress0(rawAddress: String, rawAddressKind: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(rawAddress)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPhoneCallHistoryEntryAddressFactory_6(factory("Windows.ApplicationModel.Calls.PhoneCallHistoryEntryAddress", guidOf(0xfb0fadbau, 0xc7f0u, 0x4bb6u, 0x9f6bba5d73209acauL)), h0, rawAddressKind, out.ptr))
    out.value!!
}

object PhoneCallHistoryEntryMedia {
    const val Audio: Int = 0
    const val Video: Int = 1
}

object PhoneCallHistoryEntryOtherAppReadAccess {
    const val Full: Int = 0
    const val SystemOnly: Int = 1
}

object PhoneCallHistoryEntryQueryDesiredMedia {
    const val None: Int = 0
    const val Audio: Int = 1
    const val Video: Int = 2
    const val All: Int = -1
}

private fun abiIPhoneCallHistoryEntryQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryEntryQueryOptions_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneCallHistoryEntryQueryOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallHistoryEntryQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Calls.PhoneCallHistoryEntryQueryOptions"))
    var desiredMedia: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhoneCallHistoryEntryQueryOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneCallHistoryEntryQueryOptions_7(ptr, value))
        }
    val sourceIds: windows.applicationmodel.calls.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryEntryQueryOptions_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c5fe15cu, 0x8bedu, 0x40cau, 0xb06ec4ca8eae5c87uL)
    }
}

object PhoneCallHistoryEntryRawAddressKind {
    const val PhoneNumber: Int = 0
    const val Custom: Int = 1
}

val IID_IAsyncOperation_IVectorView_PhoneCallHistoryEntry: CValue<GUID> get() = guidOf(0x2258b912u, 0xeb70u, 0x5361u, 0xb20a731e15bb9097uL)

private fun abiIPhoneCallHistoryEntryReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PhoneCallHistoryEntry(ptr: COpaquePointer) : ComVector<windows.applicationmodel.calls.PhoneCallHistoryEntry?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.calls.PhoneCallHistoryEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1239(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1240(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x452ce6edu, 0xa06du, 0x58fbu, 0xbe06cb4330b7f5c7uL)
    }
}

class PhoneCallHistoryEntryReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.calls.IVectorView_PhoneCallHistoryEntry? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryEntryReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1ef6a805u, 0xfd84u, 0x5756u, 0xa180353dd72db275uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.IVectorView_PhoneCallHistoryEntry(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61ece4beu, 0x8d86u, 0x479fu, 0x8404a9846920fee6uL)
    }
}

private fun abiIPhoneCallHistoryManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PhoneCallHistoryStore: CValue<GUID> get() = guidOf(0xd9a97b0u, 0x8796u, 0x52bfu, 0x80dab1435fe64a26uL)

private fun abiIPhoneCallHistoryManagerStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PhoneCallHistoryManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getForUser(user: windows.system.User?): windows.applicationmodel.calls.PhoneCallHistoryManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryManagerStatics2_6(factory("Windows.ApplicationModel.Calls.PhoneCallHistoryManager", guidOf(0xefd474f0u, 0xa2dbu, 0x4188u, 0x9e92bc3cfa6813cfuL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryManagerForUser(it) }
        }
    
        suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.calls.PhoneCallHistoryStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhoneCallHistoryManagerStatics_6(factory("Windows.ApplicationModel.Calls.PhoneCallHistoryManager", guidOf(0xf5a6da39u, 0xb31fu, 0x4f45u, 0xac8e1b08893c1b50uL)), accessType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x226a138bu, 0x79eau, 0x56d3u, 0xadc2a40db8d8c9b0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryStore(it) }
                }
            }
        }
    
    }
}

private fun abiIPhoneCallHistoryManagerForUser_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhoneCallHistoryManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallHistoryManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestStoreAsync(accessType: Int): windows.applicationmodel.calls.PhoneCallHistoryStore? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryManagerForUser_6(ptr, accessType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x226a138bu, 0x79eau, 0x56d3u, 0xadc2a40db8d8c9b0uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryStore(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryManagerForUser_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd925c523u, 0xf55fu, 0x4353u, 0x9db40205a5265a55uL)
    }
}

object PhoneCallHistorySourceIdKind {
    const val CellularPhoneLineId: Int = 0
    const val PackageFamilyName: Int = 1
}

val IID_IAsyncOperation_PhoneCallHistoryEntry: CValue<GUID> get() = guidOf(0x785e7ccau, 0x90e2u, 0x5d03u, 0x8f23b3358d09c951uL)

private fun abiIPhoneCallHistoryStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_PhoneCallHistoryEntry: CValue<GUID> get() = guidOf(0xa3f93eeau, 0xc846u, 0x52c7u, 0xaa5a3306707f6369uL)

val IID_IIterator_PhoneCallHistoryEntry: CValue<GUID> get() = guidOf(0xc1cf3870u, 0x64au, 0x54d5u, 0xafabd1dc4ee26ccbuL)

class IIterator_PhoneCallHistoryEntry(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.calls.PhoneCallHistoryEntry?>(ptr) {
    override val current: windows.applicationmodel.calls.PhoneCallHistoryEntry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_1249(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntry(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_1250(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_1251(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1cf3870u, 0x64au, 0x54d5u, 0xafabd1dc4ee26ccbuL)
    }
}

class IIterable_PhoneCallHistoryEntry(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.calls.PhoneCallHistoryEntry?>(ptr) {
    override fun first(): windows.applicationmodel.calls.IIterator_PhoneCallHistoryEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_1252(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IIterator_PhoneCallHistoryEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3f93eeau, 0xc846u, 0x52c7u, 0xaa5a3306707f6369uL)
    }
}

private fun abiIPhoneCallHistoryStore_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIPhoneCallHistoryStore_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryStore_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallHistoryStore_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallHistoryStore_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneCallHistoryStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getEntryAsync(callHistoryEntryId: String): windows.applicationmodel.calls.PhoneCallHistoryEntry? {
        val operation = memScoped {
            val h0 = hstringOf(callHistoryEntryId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3234244bu, 0xabeeu, 0x561du, 0xb24779b832822055uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntry(it) }
            }
        }
    }
    fun getEntryReader(): windows.applicationmodel.calls.PhoneCallHistoryEntryReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryStore_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntryReader(it) }
    }
    fun getEntryReader(queryOptions: windows.applicationmodel.calls.PhoneCallHistoryEntryQueryOptions?): windows.applicationmodel.calls.PhoneCallHistoryEntryReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallHistoryStore_8(ptr, queryOptions?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallHistoryEntryReader(it) }
    }
    suspend fun saveEntryAsync(callHistoryEntry: windows.applicationmodel.calls.PhoneCallHistoryEntry?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_9(ptr, callHistoryEntry?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteEntryAsync(callHistoryEntry: windows.applicationmodel.calls.PhoneCallHistoryEntry?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_10(ptr, callHistoryEntry?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteEntriesAsync(callHistoryEntries: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = callHistoryEntries?.let { query(it.ptr, guidOf(0xa3f93eeau, 0xc846u, 0x52c7u, 0xaa5a3306707f6369uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markEntryAsSeenAsync(callHistoryEntry: windows.applicationmodel.calls.PhoneCallHistoryEntry?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_12(ptr, callHistoryEntry?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markEntriesAsSeenAsync(callHistoryEntries: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = callHistoryEntries?.let { query(it.ptr, guidOf(0xa3f93eeau, 0xc846u, 0x52c7u, 0xaa5a3306707f6369uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_13(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getUnseenCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_14(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun markAllAsSeenAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getSourcesUnseenCountAsync(sourceIds: Inspectable?): UInt {
        val operation = memScoped {
            val q0 = sourceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun markSourcesAsSeenAsync(sourceIds: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = sourceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallHistoryStore_17(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f907db8u, 0xb40eu, 0x422bu, 0x8545cb1910a61c52uL)
    }
}

object PhoneCallHistoryStoreAccessType {
    const val AppEntriesReadWrite: Int = 0
    const val AllEntriesLimitedReadWrite: Int = 1
    const val AllEntriesReadWrite: Int = 2
}

private fun abiIPhoneCallInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val isHoldSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhoneCallInfo_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val callDirection: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallInfo_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22b42577u, 0x3e4du, 0x5dc6u, 0x89c2469fe5ffc189uL)
    }
}

private fun abiIPhoneCallManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneCallManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallManagerStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallManagerStatics2_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_PhoneCallStore: CValue<GUID> get() = guidOf(0x871cad28u, 0x1e8u, 0x53b5u, 0xa14b30316df65907uL)

private fun abiIPhoneCallManagerStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun showPhoneCallUI(phoneNumber: String, displayName: String): Unit = memScoped {
            val h0 = hstringOf(phoneNumber)
            val h1 = hstringOf(displayName)
            checkHresult(abiIPhoneCallManagerStatics_6(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0x60edac78u, 0x78a6u, 0x4872u, 0xa3ef98325ec8b843uL)), h0, h1))
            Unit
        }
    
        fun onCallStateChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0xc7e3c8bcu, 0x2370u, 0x431cu, 0x98fd43be5f03086duL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val isCallActive: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallManagerStatics2_8(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0xc7e3c8bcu, 0x2370u, 0x431cu, 0x98fd43be5f03086duL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isCallIncoming: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPhoneCallManagerStatics2_9(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0xc7e3c8bcu, 0x2370u, 0x431cu, 0x98fd43be5f03086duL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showPhoneCallSettingsUI(): Unit = memScoped {
            checkHresult(abiIPhoneCallManagerStatics2_10(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0xc7e3c8bcu, 0x2370u, 0x431cu, 0x98fd43be5f03086duL))))
            Unit
        }
    
        suspend fun requestStoreAsync(): windows.applicationmodel.calls.PhoneCallStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhoneCallManagerStatics2_11(factory("Windows.ApplicationModel.Calls.PhoneCallManager", guidOf(0xc7e3c8bcu, 0x2370u, 0x431cu, 0x98fd43be5f03086duL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x27b63bb3u, 0xd008u, 0x58f5u, 0x854dddae65a020b9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.calls.PhoneCallStore(it) }
                }
            }
        }
    
    }
}

object PhoneCallMedia {
    const val Audio: Int = 0
    const val AudioAndVideo: Int = 1
    const val AudioAndRealTimeText: Int = 2
}

object PhoneCallOperationStatus {
    const val Succeeded: Int = 0
    const val OtherFailure: Int = 1
    const val TimedOut: Int = 2
    const val ConnectionLost: Int = 3
    const val InvalidCallState: Int = 4
}

object PhoneCallStatus {
    const val Lost: Int = 0
    const val Incoming: Int = 1
    const val Dialing: Int = 2
    const val Talking: Int = 3
    const val Held: Int = 4
    const val Ended: Int = 5
}

private fun abiIPhoneCallStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Guid: CValue<GUID> get() = guidOf(0x6607bc41u, 0x294bu, 0x5975u, 0x9c3f4b49836d0916uL)

private fun abiIPhoneCallStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneCallStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun isEmergencyPhoneNumberAsync(number: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(number)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneCallStore_6(ptr, h0, out.ptr))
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
    fun requestLineWatcher(): windows.applicationmodel.calls.PhoneLineWatcher? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallStore_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneLineWatcher(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f610748u, 0x18a6u, 0x4173u, 0x86d128be9dc62dbauL)
    }
}

private fun abiIPhoneCallVideoCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallVideoCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isVideoCallingCapable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneCallVideoCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2382786u, 0xb16au, 0x4fdbu, 0xbe3bc4240e13ad0duL)
    }
}

val IID_IAsyncOperation_PhoneCallVideoCapabilities: CValue<GUID> get() = guidOf(0x7b4b280au, 0xe312u, 0x5f06u, 0xb9537e482b67cfcfuL)

private fun abiIPhoneCallVideoCapabilitiesManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhoneCallVideoCapabilitiesManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getCapabilitiesAsync(phoneNumber: String): windows.applicationmodel.calls.PhoneCallVideoCapabilities? {
            val operation = memScoped {
                val h0 = hstringOf(phoneNumber)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhoneCallVideoCapabilitiesManagerStatics_6(factory("Windows.ApplicationModel.Calls.PhoneCallVideoCapabilitiesManager", guidOf(0xf3c64b56u, 0xf00bu, 0x4a1cu, 0xa0c6ee1910749ce7uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe50fc826u, 0x3ef3u, 0x5669u, 0xaa14eb95903793a5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.calls.PhoneCallVideoCapabilities(it) }
                }
            }
        }
    
    }
}

private fun abiIPhoneCallsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PhoneCall: CValue<GUID> get() = guidOf(0x2c1d6d88u, 0x1ba7u, 0x5459u, 0x9d9ceb835c55cc4cuL)

class IVectorView_PhoneCall(ptr: COpaquePointer) : ComVector<windows.applicationmodel.calls.PhoneCall?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.calls.PhoneCall? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1239(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCall(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1240(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c1d6d88u, 0x1ba7u, 0x5459u, 0x9d9ceb835c55cc4cuL)
    }
}

private fun abiIPhoneCallsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneCallsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val operationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneCallsResult_6(ptr, out.ptr))
        out.value
    }
    val allActivePhoneCalls: windows.applicationmodel.calls.IVectorView_PhoneCall? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneCallsResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVectorView_PhoneCall(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bfad365u, 0x57cfu, 0x57ddu, 0x986db057c91eac33uL)
    }
}

private fun abiIPhoneDialOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhoneDialOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneDialOptions_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PhoneDialOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Calls.PhoneDialOptions"))
    var number: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneDialOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneDialOptions_7(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneDialOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhoneDialOptions_9(ptr, h0))
        }
    var contact: windows.applicationmodel.contacts.Contact?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneDialOptions_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.Contact(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneDialOptions_11(ptr, value?.ptr))
        }
    var contactPhone: windows.applicationmodel.contacts.ContactPhone?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneDialOptions_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.contacts.ContactPhone(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneDialOptions_13(ptr, value?.ptr))
        }
    var media: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneDialOptions_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneDialOptions_15(ptr, value))
        }
    var audioEndpoint: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneDialOptions_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhoneDialOptions_17(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb639c4b8u, 0xf06fu, 0x36cbu, 0xa863823742b5f2d4uL)
    }
}

private fun abiIPhoneLine_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneLine_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneLine_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhoneLine2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLine3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_PhoneLineDialResult: CValue<GUID> get() = guidOf(0x95a1388cu, 0xca33u, 0x5530u, 0xbcc03fc16394f548uL)

private fun abiIPhoneLine3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPhoneLine3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PhoneCallsResult: CValue<GUID> get() = guidOf(0xca0b576fu, 0xee68u, 0x5b56u, 0x92e0e4ee9b563462uL)

private fun abiIPhoneLine3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneLine(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onLineChanged(handler: (windows.applicationmodel.calls.PhoneLine?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7c5f5192u, 0x9fc0u, 0x5543u, 0x9bc4411482e4ea93uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLine(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val displayColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhoneLine_9(ptr, out))
        windows.ui.Color.read(out)
    }
    val networkState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLine_10(ptr, out.ptr))
        out.value
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val voicemail: windows.applicationmodel.calls.PhoneVoicemail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneVoicemail(it) }
    }
    val networkName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val cellularDetails: windows.applicationmodel.calls.PhoneLineCellularDetails? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneLineCellularDetails(it) }
    }
    val transport: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLine_15(ptr, out.ptr))
        out.value
    }
    val canDial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLine_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportsTile: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLine_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val videoCallingCapabilities: windows.applicationmodel.calls.PhoneCallVideoCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_18(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallVideoCapabilities(it) }
    }
    val lineConfiguration: windows.applicationmodel.calls.PhoneLineConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine_19(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneLineConfiguration(it) }
    }
    suspend fun isImmediateDialNumberAsync(number: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(number)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLine_20(ptr, h0, out.ptr))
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
    fun dial(number: String, displayName: String): Unit = memScoped {
        val h0 = hstringOf(number)
        val h1 = hstringOf(displayName)
        checkHresult(abiIPhoneLine_21(ptr, h0, h1))
        Unit
    }
    fun dialWithOptions(options: windows.applicationmodel.calls.PhoneDialOptions?): Unit = memScoped {
        checkHresult(abiIPhoneLine_22(ptr, options?.ptr))
        Unit
    }
    fun enableTextReply(value0: Boolean): Unit = memScoped {
        checkHresult(abiIPhoneLine2_6(query(this@PhoneLine.ptr, guidOf(0x167f56au, 0x5344u, 0x5d64u, 0x8af3a31a950e916auL)), (if (value0) 1 else 0).toUByte()))
        Unit
    }
    val transportDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine2_7(query(this@PhoneLine.ptr, guidOf(0x167f56au, 0x5344u, 0x5d64u, 0x8af3a31a950e916auL)), out.ptr))
        takeHstring(out.value)
    }
    fun dialWithResult(number: String, displayName: String): windows.applicationmodel.calls.PhoneLineDialResult? = memScoped {
        val h0 = hstringOf(number)
        val h1 = hstringOf(displayName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine3_6(query(this@PhoneLine.ptr, guidOf(0xe2e33cf7u, 0x2406u, 0x57f3u, 0x826ae5a5f40d6fb5uL)), h0, h1, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneLineDialResult(it) }
    }
    suspend fun dialWithResultAsync(number: String, displayName: String): windows.applicationmodel.calls.PhoneLineDialResult? {
        val operation = memScoped {
            val h0 = hstringOf(number)
            val h1 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLine3_7(query(this@PhoneLine.ptr, guidOf(0xe2e33cf7u, 0x2406u, 0x57f3u, 0x826ae5a5f40d6fb5uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7a3ba455u, 0x27c8u, 0x5dadu, 0xb8fd3fe9d8746a15uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.PhoneLineDialResult(it) }
            }
        }
    }
    fun getAllActivePhoneCalls(): windows.applicationmodel.calls.PhoneCallsResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLine3_8(query(this@PhoneLine.ptr, guidOf(0xe2e33cf7u, 0x2406u, 0x57f3u, 0x826ae5a5f40d6fb5uL)), out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCallsResult(it) }
    }
    suspend fun getAllActivePhoneCallsAsync(): windows.applicationmodel.calls.PhoneCallsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLine3_9(query(this@PhoneLine.ptr, guidOf(0xe2e33cf7u, 0x2406u, 0x57f3u, 0x826ae5a5f40d6fb5uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe024b1abu, 0x29e6u, 0x569au, 0xa26ed1ca9474271auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.calls.PhoneCallsResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27c66f30u, 0x6a69u, 0x34cau, 0xa2ba65302530c311uL)
    }
}

private fun abiIPhoneLineCellularDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineCellularDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineCellularDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineCellularDetails_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineCellularDetails_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PhoneLineCellularDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val simState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineCellularDetails_6(ptr, out.ptr))
        out.value
    }
    val simSlotIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineCellularDetails_7(ptr, out.ptr))
        out.value
    }
    val isModemOn: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineCellularDetails_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val registrationRejectCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineCellularDetails_9(ptr, out.ptr))
        out.value
    }
    fun getNetworkOperatorDisplayText(location: Int): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLineCellularDetails_10(ptr, location, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192601d5u, 0x147cu, 0x4769u, 0xb67398a5ec8426cbuL)
    }
}

private fun abiIPhoneLineConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_1460(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_1461(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_1462(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_1460(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1461(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_1462(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIPhoneLineConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneLineConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val isVideoCallingEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedProperties: windows.applicationmodel.calls.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLineConfiguration_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe265862u, 0xf64fu, 0x4312u, 0xb2a84e257721aa95uL)
    }
}

private fun abiIPhoneLineDialResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineDialResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneLineDialResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val dialCallStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineDialResult_6(ptr, out.ptr))
        out.value
    }
    val dialedCall: windows.applicationmodel.calls.PhoneCall? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLineDialResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.PhoneCall(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe825a30au, 0x5c7fu, 0x546fu, 0xb9183ad2fe70fb34uL)
    }
}

object PhoneLineNetworkOperatorDisplayTextLocation {
    const val Default: Int = 0
    const val Tile: Int = 1
    const val Dialer: Int = 2
    const val InCallUI: Int = 3
}

object PhoneLineOperationStatus {
    const val Succeeded: Int = 0
    const val OtherFailure: Int = 1
    const val TimedOut: Int = 2
    const val ConnectionLost: Int = 3
    const val InvalidCallState: Int = 4
}

object PhoneLineTransport {
    const val Cellular: Int = 0
    const val VoipApp: Int = 1
    const val Bluetooth: Int = 2
}

private fun abiIPhoneLineTransportDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DeviceAccessStatus: CValue<GUID> get() = guidOf(0xc00bc2f2u, 0xa7f8u, 0x5f3fu, 0x80d12808ef6bca10uL)

private fun abiIPhoneLineTransportDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhoneLineTransportDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhoneLineTransportDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDevice2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhoneLineTransportDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneLineTransportDeviceStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PhoneLineTransportDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneLineTransportDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val transport: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineTransportDevice_7(ptr, out.ptr))
        out.value
    }
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLineTransportDevice_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xee154d83u, 0x805bu, 0x53e8u, 0x846990715036d013uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun registerApp(): Unit = memScoped {
        checkHresult(abiIPhoneLineTransportDevice_9(ptr))
        Unit
    }
    fun registerAppForUser(user: windows.system.User?): Unit = memScoped {
        checkHresult(abiIPhoneLineTransportDevice_10(ptr, user?.ptr))
        Unit
    }
    fun unregisterApp(): Unit = memScoped {
        checkHresult(abiIPhoneLineTransportDevice_11(ptr))
        Unit
    }
    fun unregisterAppForUser(user: windows.system.User?): Unit = memScoped {
        checkHresult(abiIPhoneLineTransportDevice_12(ptr, user?.ptr))
        Unit
    }
    fun isRegistered(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineTransportDevice_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun connect(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineTransportDevice_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun connectAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLineTransportDevice_15(ptr, out.ptr))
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
    val audioRoutingStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineTransportDevice2_6(query(this@PhoneLineTransportDevice.ptr, guidOf(0x64c885f2u, 0xecf4u, 0x5761u, 0x8c043c248ce61690uL)), out.ptr))
        out.value
    }
    fun onAudioRoutingStatusChanged(handler: (windows.applicationmodel.calls.PhoneLineTransportDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PhoneLineTransportDevice.ptr, guidOf(0x64c885f2u, 0xecf4u, 0x5761u, 0x8c043c248ce61690uL)), 7, 8, delegate2(guidOf(0xb20415a7u, 0xef40u, 0x50dbu, 0x9340ef10915d76f9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineTransportDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val inBandRingingEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhoneLineTransportDevice2_9(query(this@PhoneLineTransportDevice.ptr, guidOf(0x64c885f2u, 0xecf4u, 0x5761u, 0x8c043c248ce61690uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onInBandRingingEnabledChanged(handler: (windows.applicationmodel.calls.PhoneLineTransportDevice?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PhoneLineTransportDevice.ptr, guidOf(0x64c885f2u, 0xecf4u, 0x5761u, 0x8c043c248ce61690uL)), 10, 11, delegate2(guidOf(0xb20415a7u, 0xef40u, 0x50dbu, 0x9340ef10915d76f9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineTransportDevice(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa8f889u, 0xcffau, 0x59f4u, 0x97e474705b7dc490uL)
        fun fromId(id: String): windows.applicationmodel.calls.PhoneLineTransportDevice? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLineTransportDeviceStatics_6(factory("Windows.ApplicationModel.Calls.PhoneLineTransportDevice", guidOf(0xf3121acu, 0xd609u, 0x51a1u, 0x96f3fb00d1819252uL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.calls.PhoneLineTransportDevice(it) }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLineTransportDeviceStatics_7(factory("Windows.ApplicationModel.Calls.PhoneLineTransportDevice", guidOf(0xf3121acu, 0xd609u, 0x51a1u, 0x96f3fb00d1819252uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(transport: Int): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneLineTransportDeviceStatics_8(factory("Windows.ApplicationModel.Calls.PhoneLineTransportDevice", guidOf(0xf3121acu, 0xd609u, 0x51a1u, 0x96f3fb00d1819252uL)), transport, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPhoneLineWatcher_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhoneLineWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhoneLineWatcher_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneLineWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIPhoneLineWatcher_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPhoneLineWatcher_7(ptr))
        Unit
    }
    fun onLineAdded(handler: (windows.applicationmodel.calls.PhoneLineWatcher?, windows.applicationmodel.calls.PhoneLineWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x727cff26u, 0xa887u, 0x5361u, 0x892495f7bab4e25duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.PhoneLineWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLineRemoved(handler: (windows.applicationmodel.calls.PhoneLineWatcher?, windows.applicationmodel.calls.PhoneLineWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x727cff26u, 0xa887u, 0x5361u, 0x892495f7bab4e25duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.PhoneLineWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLineUpdated(handler: (windows.applicationmodel.calls.PhoneLineWatcher?, windows.applicationmodel.calls.PhoneLineWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x727cff26u, 0xa887u, 0x5361u, 0x892495f7bab4e25duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineWatcher(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.PhoneLineWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.applicationmodel.calls.PhoneLineWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd55ce56au, 0x23acu, 0x5185u, 0xbf762808ec83c78buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.applicationmodel.calls.PhoneLineWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xd55ce56au, 0x23acu, 0x5185u, 0xbf762808ec83c78buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.PhoneLineWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneLineWatcher_18(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a45cd0au, 0x6323u, 0x44e0u, 0xa6f69f21f64dc90auL)
    }
}

class PhoneLineWatcherEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07c753eu, 0x9e12u, 0x4a37u, 0x82b7ad535dad6a67uL)
    }
}

object PhoneLineWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopped: Int = 3
}

object PhoneNetworkState {
    const val Unknown: Int = 0
    const val NoSignal: Int = 1
    const val Deregistered: Int = 2
    const val Denied: Int = 3
    const val Searching: Int = 4
    const val Home: Int = 5
    const val RoamingInternational: Int = 6
    const val RoamingDomestic: Int = 7
}

object PhoneSimState {
    const val Unknown: Int = 0
    const val PinNotRequired: Int = 1
    const val PinUnlocked: Int = 2
    const val PinLocked: Int = 3
    const val PukLocked: Int = 4
    const val NotInserted: Int = 5
    const val Invalid: Int = 6
    const val Disabled: Int = 7
}

private fun abiIPhoneVoicemail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneVoicemail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneVoicemail_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhoneVoicemail_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhoneVoicemail(ptr: COpaquePointer) : Inspectable(ptr) {
    val number: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhoneVoicemail_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val messageCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneVoicemail_7(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhoneVoicemail_8(ptr, out.ptr))
        out.value
    }
    suspend fun dialVoicemailAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhoneVoicemail_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9ce77f6u, 0x6e9fu, 0x3a8bu, 0xb7276e0cf6998224uL)
    }
}

object PhoneVoicemailType {
    const val None: Int = 0
    const val Traditional: Int = 1
    const val Visual: Int = 2
}

object TransportDeviceAudioRoutingStatus {
    const val Unknown: Int = 0
    const val CanRouteToLocalDevice: Int = 1
    const val CannotRouteToLocalDevice: Int = 2
}

object VoipCallControlDeviceKind {
    const val Bluetooth: Int = 0
    const val Usb: Int = 1
}

val IID_IAsyncOperation_VoipPhoneCallResourceReservationStatus: CValue<GUID> get() = guidOf(0x8528be80u, 0x7ce9u, 0x5668u, 0x8e48469ae5ba9eaduL)

private fun abiIVoipCallCoordinator_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoipCallCoordinator_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: Long, a10: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), a8.toInt(), a9, address(a10))

private fun abiIVoipCallCoordinator_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIVoipCallCoordinator_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipCallCoordinator_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipCallCoordinator_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: Long, a9: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), a8, address(a9))

private fun abiIVoipCallCoordinator2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIVoipCallCoordinator3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIVoipCallCoordinator3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: Long, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), a8.toInt(), a9, address(a10), address(a11))

private fun abiIVoipCallCoordinator4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipCallCoordinator5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoipCallCoordinator5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoipCallCoordinator5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoipCallCoordinator5_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoipCallCoordinatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipCallCoordinatorStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVoipCallCoordinatorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoipCallCoordinator(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reserveCallResourcesAsync(taskEntryPoint: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(taskEntryPoint)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoipCallCoordinator_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7a27b20fu, 0x647au, 0x53fcu, 0x80f0a79d083ce531uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onMuteStateChanged(handler: (windows.applicationmodel.calls.VoipCallCoordinator?, windows.applicationmodel.calls.MuteChangeEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xecafec77u, 0x4bf6u, 0x57b7u, 0x86c6e2feca5b5aeeuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipCallCoordinator(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.MuteChangeEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun requestNewIncomingCall(context: String, contactName: String, contactNumber: String, contactImage: windows.foundation.Uri?, serviceName: String, brandingImage: windows.foundation.Uri?, callDetails: String, ringtone: windows.foundation.Uri?, media: UInt, ringTimeout: windows.foundation.TimeSpan): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(contactNumber)
        val h4 = hstringOf(serviceName)
        val h6 = hstringOf(callDetails)
        val s9 = allocArray<LongVar>(1)
        ringTimeout.write(s9)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator_9(ptr, h0, h1, h2, contactImage?.ptr, h4, brandingImage?.ptr, h6, ringtone?.ptr, media, byValue(s9, 8L), out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun requestNewOutgoingCall(context: String, contactName: String, serviceName: String, media: UInt): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(serviceName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator_10(ptr, h0, h1, h2, media, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun notifyMuted(): Unit = memScoped {
        checkHresult(abiIVoipCallCoordinator_11(ptr))
        Unit
    }
    fun notifyUnmuted(): Unit = memScoped {
        checkHresult(abiIVoipCallCoordinator_12(ptr))
        Unit
    }
    fun requestIncomingUpgradeToVideoCall(context: String, contactName: String, contactNumber: String, contactImage: windows.foundation.Uri?, serviceName: String, brandingImage: windows.foundation.Uri?, callDetails: String, ringtone: windows.foundation.Uri?, ringTimeout: windows.foundation.TimeSpan): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(contactNumber)
        val h4 = hstringOf(serviceName)
        val h6 = hstringOf(callDetails)
        val s8 = allocArray<LongVar>(1)
        ringTimeout.write(s8)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator_14(ptr, h0, h1, h2, contactImage?.ptr, h4, brandingImage?.ptr, h6, ringtone?.ptr, byValue(s8, 8L), out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun setupNewAcceptedCall(context: String, contactName: String, contactNumber: String, serviceName: String, media: UInt): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(contactNumber)
        val h3 = hstringOf(serviceName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator2_6(query(this@VoipCallCoordinator.ptr, guidOf(0xbeb4a9f3u, 0xc704u, 0x4234u, 0x89cee88cc0d28fbeuL)), h0, h1, h2, h3, media, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun requestNewAppInitiatedCall(context: String, contactName: String, contactNumber: String, serviceName: String, media: UInt): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(contactNumber)
        val h3 = hstringOf(serviceName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator3_6(query(this@VoipCallCoordinator.ptr, guidOf(0x338d0cbfu, 0x9b55u, 0x4021u, 0x87cae64b9bd666c7uL)), h0, h1, h2, h3, media, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun requestNewIncomingCall(context: String, contactName: String, contactNumber: String, contactImage: windows.foundation.Uri?, serviceName: String, brandingImage: windows.foundation.Uri?, callDetails: String, ringtone: windows.foundation.Uri?, media: UInt, ringTimeout: windows.foundation.TimeSpan, contactRemoteId: String): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val h0 = hstringOf(context)
        val h1 = hstringOf(contactName)
        val h2 = hstringOf(contactNumber)
        val h4 = hstringOf(serviceName)
        val h6 = hstringOf(callDetails)
        val s9 = allocArray<LongVar>(1)
        ringTimeout.write(s9)
        val h10 = hstringOf(contactRemoteId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator3_7(query(this@VoipCallCoordinator.ptr, guidOf(0x338d0cbfu, 0x9b55u, 0x4021u, 0x87cae64b9bd666c7uL)), h0, h1, h2, contactImage?.ptr, h4, brandingImage?.ptr, h6, ringtone?.ptr, media, byValue(s9, 8L), h10, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    suspend fun reserveCallResourcesAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoipCallCoordinator4_6(query(this@VoipCallCoordinator.ptr, guidOf(0x83737239u, 0x9311u, 0x468fu, 0xbb4947e0dfb5d93euL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7a27b20fu, 0x647au, 0x53fcu, 0x80f0a79d083ce531uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun requestNewIncomingCallWithOptions(callOptions: windows.applicationmodel.calls.IncomingVoipPhoneCallOptions?): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator5_6(query(this@VoipCallCoordinator.ptr, guidOf(0xd4f79017u, 0xd1c1u, 0x5820u, 0x955e7a1676355d00uL)), callOptions?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun requestNewOutgoingCallWithOptions(callOptions: windows.applicationmodel.calls.OutgoingVoipPhoneCallOptions?): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator5_7(query(this@VoipCallCoordinator.ptr, guidOf(0xd4f79017u, 0xd1c1u, 0x5820u, 0x955e7a1676355d00uL)), callOptions?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun setupNewAcceptedCallWithOptions(callOptions: windows.applicationmodel.calls.AcceptedVoipPhoneCallOptions?): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator5_8(query(this@VoipCallCoordinator.ptr, guidOf(0xd4f79017u, 0xd1c1u, 0x5820u, 0x955e7a1676355d00uL)), callOptions?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }
    fun requestNewAppInitiatedCallWithOptions(callOptions: windows.applicationmodel.calls.AppInitiatedVoipPhoneCallOptions?): windows.applicationmodel.calls.VoipPhoneCall? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipCallCoordinator5_9(query(this@VoipCallCoordinator.ptr, guidOf(0xd4f79017u, 0xd1c1u, 0x5820u, 0x955e7a1676355d00uL)), callOptions?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.calls.VoipPhoneCall(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f118bcfu, 0xe8efu, 0x4434u, 0x9c5fa8d893fafe79uL)
        fun getDefault(): windows.applicationmodel.calls.VoipCallCoordinator? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoipCallCoordinatorStatics_6(factory("Windows.ApplicationModel.Calls.VoipCallCoordinator", guidOf(0x7f5d1f2bu, 0xe04au, 0x4d10u, 0xb31aa55c922cc2fbuL)), out.ptr))
            out.value?.let { windows.applicationmodel.calls.VoipCallCoordinator(it) }
        }
    
        fun isCallControlDeviceKindSupportedForAssociation(kind: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIVoipCallCoordinatorStatics2_6(factory("Windows.ApplicationModel.Calls.VoipCallCoordinator", guidOf(0xb8d0288bu, 0x1eau, 0x5478u, 0x8404a1fb06f2b83buL)), kind, out.ptr))
            out.value.toInt() != 0
        }
    
        fun getDeviceSelectorForCallControl(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoipCallCoordinatorStatics2_7(factory("Windows.ApplicationModel.Calls.VoipCallCoordinator", guidOf(0xb8d0288bu, 0x1eau, 0x5478u, 0x8404a1fb06f2b83buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIVoipPhoneCall_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipPhoneCall_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipPhoneCall_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipPhoneCall_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall_22(self: COpaquePointer?, a0: Long): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVoipPhoneCall_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVoipPhoneCall_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipPhoneCall2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVoipPhoneCall3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVoipPhoneCall4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoipPhoneCall4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoipPhoneCall(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onEndRequested(handler: (windows.applicationmodel.calls.VoipPhoneCall?, windows.applicationmodel.calls.CallStateChangeEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x1e00c6ccu, 0xe14cu, 0x51ceu, 0x93f30a0a9a3f3eecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipPhoneCall(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.CallStateChangeEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHoldRequested(handler: (windows.applicationmodel.calls.VoipPhoneCall?, windows.applicationmodel.calls.CallStateChangeEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x1e00c6ccu, 0xe14cu, 0x51ceu, 0x93f30a0a9a3f3eecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipPhoneCall(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.CallStateChangeEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResumeRequested(handler: (windows.applicationmodel.calls.VoipPhoneCall?, windows.applicationmodel.calls.CallStateChangeEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1e00c6ccu, 0xe14cu, 0x51ceu, 0x93f30a0a9a3f3eecuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipPhoneCall(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.CallStateChangeEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAnswerRequested(handler: (windows.applicationmodel.calls.VoipPhoneCall?, windows.applicationmodel.calls.CallAnswerEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xd47be4dau, 0xc00cu, 0x5faau, 0xbfa51b11e0c3ccc1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipPhoneCall(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.CallAnswerEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRejectRequested(handler: (windows.applicationmodel.calls.VoipPhoneCall?, windows.applicationmodel.calls.CallRejectEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd06255ceu, 0x967u, 0x5441u, 0x8fe6ed2e7008197euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.calls.VoipPhoneCall(it) }
            val p1 = lent(a1) { windows.applicationmodel.calls.CallRejectEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun notifyCallHeld(): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall_16(ptr))
        Unit
    }
    fun notifyCallActive(): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall_17(ptr))
        Unit
    }
    fun notifyCallEnded(): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall_18(ptr))
        Unit
    }
    var contactName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipPhoneCall_19(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoipPhoneCall_20(ptr, h0))
        }
    var startTime: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVoipPhoneCall_21(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVoipPhoneCall_22(ptr, byValue(s0, 8L)))
        }
    var callMedia: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVoipPhoneCall_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVoipPhoneCall_24(ptr, value))
        }
    fun notifyCallReady(): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall_25(ptr))
        Unit
    }
    fun tryShowAppUI(): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall2_6(query(this@VoipPhoneCall.ptr, guidOf(0x741b46e1u, 0x245fu, 0x41f3u, 0x93993141d25b52e3uL))))
        Unit
    }
    fun notifyCallAccepted(media: UInt): Unit = memScoped {
        checkHresult(abiIVoipPhoneCall3_6(query(this@VoipPhoneCall.ptr, guidOf(0xd891522u, 0xe258u, 0x4aa9u, 0x907a1aa413c25523uL)), media))
        Unit
    }
    val isUsingAssociatedDevicesList: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVoipPhoneCall4_6(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun notifyCallActive(associatedDeviceIds: Inspectable?): Unit = memScoped {
        val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiIVoipPhoneCall4_7(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), q0))
        Unit
    }
    fun addAssociatedCallControlDevice(deviceId: String): Unit = memScoped {
        val h0 = hstringOf(deviceId)
        checkHresult(abiIVoipPhoneCall4_8(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), h0))
        Unit
    }
    fun removeAssociatedCallControlDevice(deviceId: String): Unit = memScoped {
        val h0 = hstringOf(deviceId)
        checkHresult(abiIVoipPhoneCall4_9(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), h0))
        Unit
    }
    fun setAssociatedCallControlDevices(associatedDeviceIds: Inspectable?): Unit = memScoped {
        val q0 = associatedDeviceIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiIVoipPhoneCall4_10(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), q0))
        Unit
    }
    fun getAssociatedCallControlDevices(): windows.applicationmodel.calls.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoipPhoneCall4_11(query(this@VoipPhoneCall.ptr, guidOf(0xeba66290u, 0xad6du, 0x5899u, 0xbdda81bfe9f999a1uL)), out.ptr))
        out.value?.let { windows.applicationmodel.calls.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cf1f19au, 0x7794u, 0x4a5au, 0x8c68ae87947a6990uL)
    }
}

object VoipPhoneCallMedia {
    const val None: Int = 0
    const val Audio: Int = 1
    const val Video: Int = 2
}

object VoipPhoneCallRejectReason {
    const val UserIgnored: Int = 0
    const val TimedOut: Int = 1
    const val OtherIncomingCall: Int = 2
    const val EmergencyCallExists: Int = 3
    const val InvalidCallState: Int = 4
}

object VoipPhoneCallResourceReservationStatus {
    const val Success: Int = 0
    const val ResourcesNotAvailable: Int = 1
}

object VoipPhoneCallState {
    const val Ended: Int = 0
    const val Held: Int = 1
    const val Active: Int = 2
    const val Incoming: Int = 3
    const val Outgoing: Int = 4
}

