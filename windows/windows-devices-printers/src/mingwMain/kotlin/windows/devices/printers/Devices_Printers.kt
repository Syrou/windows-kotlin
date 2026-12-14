@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.printers

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IMap_IppAttributeGroupKind_IMap_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xdf4a2faau, 0xa987u, 0x5e92u, 0x87f111ed85abc4ecuL)

val IID_IMap_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xe7f72ba5u, 0xe881u, 0x550du, 0x939bf54cb31962e8uL)

private fun abiIMap_2_6_7426(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_7427(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_7428(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)

private fun abiIMapView_2_6_7429(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_7430(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_7431(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.printers.IppAttributeValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_7429(ptr, h0, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7430(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_7431(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)
    }
}

private fun abiIMap_2_9_7432(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_7433(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_7434(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_7435(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.printers.IppAttributeValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_7426(ptr, h0, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_7427(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_7428(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.devices.printers.IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_7432(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IMapView_String_IppAttributeValue(it) }
    }
    fun insert(key: String, value0: windows.devices.printers.IppAttributeValue?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_7433(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_7434(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_7435(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7f72ba5u, 0xe881u, 0x550du, 0x939bf54cb31962e8uL)
    }
}

private fun abiIMap_2_6_7436(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMap_2_8_7437(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IMapView_IppAttributeGroupKind_IMap_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xc8726f93u, 0x15bfu, 0x5e96u, 0xb744d595be3b7536uL)

private fun abiIMapView_2_6_7438(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapView_2_8_7439(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IMapView_IppAttributeGroupKind_IMap_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Int): windows.devices.printers.IMap_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_7438(ptr, key, out.ptr))
        out.value?.let { windows.devices.printers.IMap_String_IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7430(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_7439(ptr, key, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8726f93u, 0x15bfu, 0x5e96u, 0xb744d595be3b7536uL)
    }
}

private fun abiIMap_2_10_7440(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMap_2_11_7441(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IMap_IppAttributeGroupKind_IMap_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Int): windows.devices.printers.IMap_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_7436(ptr, key, out.ptr))
        out.value?.let { windows.devices.printers.IMap_String_IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_7427(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_7437(ptr, key, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.devices.printers.IMapView_IppAttributeGroupKind_IMap_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_7432(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IMapView_IppAttributeGroupKind_IMap_String_IppAttributeValue(it) }
    }
    fun insert(key: Int, value0: Inspectable?): Boolean = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xe7f72ba5u, 0xe881u, 0x550du, 0x939bf54cb31962e8uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_7440(ptr, key, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: Int): Unit = memScoped {
        checkHresult(abiIMap_2_11_7441(ptr, key))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_7435(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf4a2faau, 0xa987u, 0x5e92u, 0x87f111ed85abc4ecuL)
    }
}

private fun abiIIppAttributeConverterStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIIppAttributeConverterStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)

val IID_IIterator_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x8a501320u, 0x647u, 0x58a4u, 0x8af88d63936ce48auL)

val IID_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xec09ead6u, 0x6117u, 0x5ae5u, 0x80e32d6bc7f9a955uL)

private fun abiIKeyValuePair_2_6_7444(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_7445(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_7444(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.devices.printers.IppAttributeValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_7445(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec09ead6u, 0x6117u, 0x5ae5u, 0x80e32d6bc7f9a955uL)
    }
}

private fun abiIIterator_1_6_7446(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_7447(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_7448(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override val current: windows.devices.printers.IKeyValuePair_String_IppAttributeValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IKeyValuePair_String_IppAttributeValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a501320u, 0x647u, 0x58a4u, 0x8af88d63936ce48auL)
    }
}

private fun abiIIterable_1_6_7449(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IKeyValuePair_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IKeyValuePair_String_IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)
    }
}

private fun abiIIppAttributeConverterStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class IppAttributeConverter(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun convertPrintTicketToIppAttributesForPrinter(printerName: String, printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?, targetPdlFormat: String): windows.devices.printers.IMap_IppAttributeGroupKind_IMap_String_IppAttributeValue? = memScoped {
            val h0 = hstringOf(printerName)
            val h2 = hstringOf(targetPdlFormat)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeConverterStatics_6(factory("Windows.Devices.Printers.IppAttributeConverter", guidOf(0x91e368dfu, 0xbfa4u, 0x5ca1u, 0xa92d0793f988e82duL)), h0, printTicket?.ptr, h2, out.ptr))
            out.value?.let { windows.devices.printers.IMap_IppAttributeGroupKind_IMap_String_IppAttributeValue(it) }
        }
    
        fun convertBufferToIppAttributes(attributesBuffer: Inspectable?): windows.devices.printers.IMap_String_IppAttributeValue? = memScoped {
            val q0 = attributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeConverterStatics_7(factory("Windows.Devices.Printers.IppAttributeConverter", guidOf(0x91e368dfu, 0xbfa4u, 0x5ca1u, 0xa92d0793f988e82duL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IMap_String_IppAttributeValue(it) }
        }
    
        fun convertIppAttributesToBuffer(attributes: Inspectable?, attributeGroupKind: Int): windows.storage.streams.IBuffer? = memScoped {
            val q0 = attributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeConverterStatics_8(factory("Windows.Devices.Printers.IppAttributeConverter", guidOf(0x91e368dfu, 0xbfa4u, 0x5ca1u, 0xa92d0793f988e82duL)), q0, attributeGroupKind, out.ptr))
            out.value?.let { windows.storage.streams.IBuffer(it) }
        }
    
    }
}

private fun abiIIppAttributeError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IppAttributeValue: CValue<GUID> get() = guidOf(0xb47b6f27u, 0xef3bu, 0x55c4u, 0x825fa8766d13c725uL)

private fun abiIVectorView_1_6_7453(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7454(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IppAttributeValue(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppAttributeValue?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb47b6f27u, 0xef3bu, 0x55c4u, 0x825fa8766d13c725uL)
    }
}

private fun abiIIppAttributeError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IppAttributeError(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppAttributeError_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIppAttributeError_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    fun getUnsupportedValues(): windows.devices.printers.IVectorView_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeError_8(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x750feda1u, 0x9eefu, 0x5c39u, 0x93e446149bbcef27uL)
    }
}

object IppAttributeErrorReason {
    const val RequestEntityTooLarge: Int = 0
    const val AttributeNotSupported: Int = 1
    const val AttributeValuesNotSupported: Int = 2
    const val AttributeNotSettable: Int = 3
    const val ConflictingAttributes: Int = 4
}

object IppAttributeGroupKind {
    const val Printer: Int = 0
    const val Job: Int = 1
    const val Operation: Int = 2
}

private fun abiIIppAttributeValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Int32: CValue<GUID> get() = guidOf(0xb939af5bu, 0xb45du, 0x5489u, 0x914961442c1905feuL)

private fun abiIVector_1_6_7457(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_7458(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Int32: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)

class IVectorView_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)
    }
}

private fun abiIVector_1_8_7459(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_7460(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_7461(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_7462(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_7463(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_7464(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_7465(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_Int32(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_7460(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_7461(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_7463(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb939af5bu, 0xb45du, 0x5489u, 0x914961442c1905feuL)
    }
}

private fun abiIIppAttributeValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Boolean: CValue<GUID> get() = guidOf(0x6180171du, 0x2ed8u, 0x5e24u, 0x8a5501ecb1009eb2uL)

val IID_IVectorView_Boolean: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)

class IVectorView_Boolean(ptr: COpaquePointer) : ComVector<Boolean>(ptr) {
    override operator fun get(index: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)
    }
}

private fun abiIVector_1_10_7467(self: COpaquePointer?, a0: UInt, a1: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_11_7468(self: COpaquePointer?, a0: UInt, a1: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_13_7469(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IVector_Boolean(ptr: COpaquePointer) : ComVector<Boolean>(ptr) {
    override operator fun get(index: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_Boolean? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_Boolean(it) }
    }
    operator fun set(index: UInt, value0: Boolean): Unit = memScoped {
        checkHresult(abiIVector_1_10_7467(ptr, index, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun insertAt(index: UInt, value0: Boolean): Unit = memScoped {
        checkHresult(abiIVector_1_11_7468(ptr, index, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: Boolean): Unit = memScoped {
        checkHresult(abiIVector_1_13_7469(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6180171du, 0x2ed8u, 0x5e24u, 0x8a5501ecb1009eb2uL)
    }
}

private fun abiIIppAttributeValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IBuffer: CValue<GUID> get() = guidOf(0x308fe894u, 0xcc06u, 0x5007u, 0xbc85cbe94ac1a70cuL)

val IID_IVectorView_IBuffer: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)

class IVectorView_IBuffer(ptr: COpaquePointer) : ComVector<windows.storage.streams.IBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd944562u, 0x11d6u, 0x5eabu, 0xbd72701993b68facuL)
    }
}

private fun abiIVector_1_10_7472(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_7473(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_13_7474(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVector_IBuffer(ptr: COpaquePointer) : ComVector<windows.storage.streams.IBuffer?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IBuffer(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_10_7472(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_11_7473(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_13_7474(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x308fe894u, 0xcc06u, 0x5007u, 0xbc85cbe94ac1a70cuL)
    }
}

private fun abiIIppAttributeValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_DateTime: CValue<GUID> get() = guidOf(0x94390dc5u, 0xe442u, 0x5870u, 0x88b6007e232f902cuL)

val IID_IVectorView_DateTime: CValue<GUID> get() = guidOf(0x135a5f72u, 0xa818u, 0x54a8u, 0xb955dff2593a3bf5uL)

class IVectorView_DateTime(ptr: COpaquePointer) : ComVector<windows.foundation.DateTime>(ptr) {
    override operator fun get(index: UInt): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out))
        windows.foundation.DateTime.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x135a5f72u, 0xa818u, 0x54a8u, 0xb955dff2593a3bf5uL)
    }
}

private fun abiIVector_1_10_7476(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_7477(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_7478(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class IVector_DateTime(ptr: COpaquePointer) : ComVector<windows.foundation.DateTime>(ptr) {
    override operator fun get(index: UInt): windows.foundation.DateTime = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVector_1_6_7457(ptr, index, out))
        windows.foundation.DateTime.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_DateTime? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_DateTime(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.DateTime): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_10_7476(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.DateTime): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_11_7477(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.DateTime): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIVector_1_13_7478(ptr, byValue(s0, 8L)))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94390dc5u, 0xe442u, 0x5870u, 0x88b6007e232f902cuL)
    }
}

private fun abiIIppAttributeValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IppResolution: CValue<GUID> get() = guidOf(0x992f8ca5u, 0xe6cu, 0x5873u, 0xaf3db0927f275a69uL)

val IID_IVectorView_IppResolution: CValue<GUID> get() = guidOf(0x76871adau, 0x42f4u, 0x57d9u, 0x94a2ea406598e705uL)

class IVectorView_IppResolution(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppResolution?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppResolution? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppResolution(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76871adau, 0x42f4u, 0x57d9u, 0x94a2ea406598e705uL)
    }
}

class IVector_IppResolution(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppResolution?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppResolution? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppResolution(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_IppResolution? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IppResolution(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.printers.IppResolution?): Unit = memScoped {
        checkHresult(abiIVector_1_10_7472(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.printers.IppResolution?): Unit = memScoped {
        checkHresult(abiIVector_1_11_7473(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.printers.IppResolution?): Unit = memScoped {
        checkHresult(abiIVector_1_13_7474(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x992f8ca5u, 0xe6cu, 0x5873u, 0xaf3db0927f275a69uL)
    }
}

private fun abiIIppAttributeValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IppIntegerRange: CValue<GUID> get() = guidOf(0xc9cacf28u, 0xef27u, 0x5753u, 0x83827d7df136294duL)

val IID_IVectorView_IppIntegerRange: CValue<GUID> get() = guidOf(0x31e6c2e8u, 0x93b2u, 0x51d3u, 0x9fa256f181602b08uL)

class IVectorView_IppIntegerRange(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppIntegerRange?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppIntegerRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppIntegerRange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31e6c2e8u, 0x93b2u, 0x51d3u, 0x9fa256f181602b08uL)
    }
}

class IVector_IppIntegerRange(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppIntegerRange?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppIntegerRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppIntegerRange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_IppIntegerRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IppIntegerRange(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.printers.IppIntegerRange?): Unit = memScoped {
        checkHresult(abiIVector_1_10_7472(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.printers.IppIntegerRange?): Unit = memScoped {
        checkHresult(abiIVector_1_11_7473(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.printers.IppIntegerRange?): Unit = memScoped {
        checkHresult(abiIVector_1_13_7474(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9cacf28u, 0xef27u, 0x5753u, 0x83827d7df136294duL)
    }
}

private fun abiIIppAttributeValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IMapView_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x1ee3a40eu, 0xe5u, 0x52edu, 0xb2aafb70f99813b7uL)

val IID_IVectorView_IMapView_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x166c0d36u, 0x4165u, 0x5a33u, 0x9d6d6f42c5d73188uL)

class IVectorView_IMapView_String_IppAttributeValue(ptr: COpaquePointer) : ComVector<windows.devices.printers.IMapView_String_IppAttributeValue?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IMapView_String_IppAttributeValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x166c0d36u, 0x4165u, 0x5a33u, 0x9d6d6f42c5d73188uL)
    }
}

class IVector_IMapView_String_IppAttributeValue(ptr: COpaquePointer) : ComVector<windows.devices.printers.IMapView_String_IppAttributeValue?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IMapView_String_IppAttributeValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IMapView_String_IppAttributeValue(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)) }
        checkHresult(abiIVector_1_10_7472(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)) }
        checkHresult(abiIVector_1_11_7473(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)) }
        checkHresult(abiIVector_1_13_7474(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee3a40eu, 0xe5u, 0x52edu, 0xb2aafb70f99813b7uL)
    }
}

private fun abiIIppAttributeValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IppTextWithLanguage: CValue<GUID> get() = guidOf(0xa2e47775u, 0xc458u, 0x53fdu, 0xa85b0fc65f021ea6uL)

val IID_IVectorView_IppTextWithLanguage: CValue<GUID> get() = guidOf(0x84c1fb51u, 0xca7au, 0x5a23u, 0x81930c4a05b13653uL)

class IVectorView_IppTextWithLanguage(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppTextWithLanguage?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppTextWithLanguage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84c1fb51u, 0xca7au, 0x5a23u, 0x81930c4a05b13653uL)
    }
}

class IVector_IppTextWithLanguage(ptr: COpaquePointer) : ComVector<windows.devices.printers.IppTextWithLanguage?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.IppTextWithLanguage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_IppTextWithLanguage(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.printers.IppTextWithLanguage?): Unit = memScoped {
        checkHresult(abiIVector_1_10_7472(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.printers.IppTextWithLanguage?): Unit = memScoped {
        checkHresult(abiIVector_1_11_7473(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.printers.IppTextWithLanguage?): Unit = memScoped {
        checkHresult(abiIVector_1_13_7474(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2e47775u, 0xc458u, 0x53fdu, 0xa85b0fc65f021ea6uL)
    }
}

private fun abiIIppAttributeValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_7472(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_7473(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_7474(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIIppAttributeValue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Uri: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

class IVector_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_Uri(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_10_7472(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_11_7473(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_13_7474(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)
    }
}

private fun abiIIppAttributeValue_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValue_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValueStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValueStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppAttributeValueStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_Int32: CValue<GUID> get() = guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)

val IID_IIterator_Int32: CValue<GUID> get() = guidOf(0xbfea7f78u, 0x50c2u, 0x5f1du, 0xa6ea9e978d2699ffuL)

class IIterator_Int32(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfea7f78u, 0x50c2u, 0x5f1du, 0xa6ea9e978d2699ffuL)
    }
}

class IIterable_Int32(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.devices.printers.IIterator_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_Int32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)
    }
}

private fun abiIIppAttributeValueStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_11(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IIterable_Boolean: CValue<GUID> get() = guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)

val IID_IIterator_Boolean: CValue<GUID> get() = guidOf(0x740a0296u, 0xa535u, 0x572au, 0xbf0b17c18ff71fe6uL)

class IIterator_Boolean(ptr: COpaquePointer) : ComIterator<Boolean>(ptr) {
    override val current: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740a0296u, 0xa535u, 0x572au, 0xbf0b17c18ff71fe6uL)
    }
}

class IIterable_Boolean(ptr: COpaquePointer) : ComIterable<Boolean>(ptr) {
    override fun first(): windows.devices.printers.IIterator_Boolean? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_Boolean(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)
    }
}

private fun abiIIppAttributeValueStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIIppAttributeValueStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IBuffer: CValue<GUID> get() = guidOf(0x902972bfu, 0xa984u, 0x5443u, 0xb1c52f04a99e1fcauL)

val IID_IIterator_IBuffer: CValue<GUID> get() = guidOf(0xafee38e0u, 0xf882u, 0x5f10u, 0x96551fc98cc8cce5uL)

class IIterator_IBuffer(ptr: COpaquePointer) : ComIterator<windows.storage.streams.IBuffer?>(ptr) {
    override val current: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafee38e0u, 0xf882u, 0x5f10u, 0x96551fc98cc8cce5uL)
    }
}

class IIterable_IBuffer(ptr: COpaquePointer) : ComIterable<windows.storage.streams.IBuffer?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x902972bfu, 0xa984u, 0x5443u, 0xb1c52f04a99e1fcauL)
    }
}

private fun abiIIppAttributeValueStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_17(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IIterable_DateTime: CValue<GUID> get() = guidOf(0x576a207du, 0x977cu, 0x5b36u, 0xb54d624ec86c53a3uL)

val IID_IIterator_DateTime: CValue<GUID> get() = guidOf(0xf56158dfu, 0x8947u, 0x5480u, 0x96ed36c1057877eauL)

class IIterator_DateTime(ptr: COpaquePointer) : ComIterator<windows.foundation.DateTime>(ptr) {
    override val current: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_7446(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf56158dfu, 0x8947u, 0x5480u, 0x96ed36c1057877eauL)
    }
}

class IIterable_DateTime(ptr: COpaquePointer) : ComIterable<windows.foundation.DateTime>(ptr) {
    override fun first(): windows.devices.printers.IIterator_DateTime? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x576a207du, 0x977cu, 0x5b36u, 0xb54d624ec86c53a3uL)
    }
}

private fun abiIIppAttributeValueStatics_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IppResolution: CValue<GUID> get() = guidOf(0x60cf8d08u, 0x474eu, 0x54feu, 0xaf666893e8f92575uL)

val IID_IIterator_IppResolution: CValue<GUID> get() = guidOf(0x704428e7u, 0x3e54u, 0x5a3cu, 0x9ce0272b1e4a83c8uL)

class IIterator_IppResolution(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IppResolution?>(ptr) {
    override val current: windows.devices.printers.IppResolution? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppResolution(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x704428e7u, 0x3e54u, 0x5a3cu, 0x9ce0272b1e4a83c8uL)
    }
}

class IIterable_IppResolution(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IppResolution?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IppResolution? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IppResolution(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60cf8d08u, 0x474eu, 0x54feu, 0xaf666893e8f92575uL)
    }
}

private fun abiIIppAttributeValueStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IppIntegerRange: CValue<GUID> get() = guidOf(0xc1ab4df0u, 0x4e73u, 0x5bddu, 0x80d1e32e0264ce41uL)

val IID_IIterator_IppIntegerRange: CValue<GUID> get() = guidOf(0x55f88707u, 0xee5cu, 0x5616u, 0x941d089b69f0b48euL)

class IIterator_IppIntegerRange(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IppIntegerRange?>(ptr) {
    override val current: windows.devices.printers.IppIntegerRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppIntegerRange(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f88707u, 0xee5cu, 0x5616u, 0x941d089b69f0b48euL)
    }
}

class IIterable_IppIntegerRange(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IppIntegerRange?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IppIntegerRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IppIntegerRange(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1ab4df0u, 0x4e73u, 0x5bddu, 0x80d1e32e0264ce41uL)
    }
}

private fun abiIIppAttributeValueStatics_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IIterable_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xe4a5d51bu, 0x47u, 0x5c20u, 0x8a42d265732e8117uL)

val IID_IIterator_IIterable_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x81a06ad8u, 0xf097u, 0x5782u, 0x9d7d0d3d00afaa82uL)

class IIterator_IIterable_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IIterable_IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override val current: windows.devices.printers.IIterable_IKeyValuePair_String_IppAttributeValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterable_IKeyValuePair_String_IppAttributeValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81a06ad8u, 0xf097u, 0x5782u, 0x9d7d0d3d00afaa82uL)
    }
}

class IIterable_IIterable_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IIterable_IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IIterable_IKeyValuePair_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IIterable_IKeyValuePair_String_IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a5d51bu, 0x47u, 0x5c20u, 0x8a42d265732e8117uL)
    }
}

private fun abiIIppAttributeValueStatics_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IppTextWithLanguage: CValue<GUID> get() = guidOf(0xda3d8cb6u, 0x82au, 0x5993u, 0x8640ac246fd71244uL)

val IID_IIterator_IppTextWithLanguage: CValue<GUID> get() = guidOf(0xb5a11414u, 0x5b14u, 0x5ec3u, 0xaf62944f74056613uL)

class IIterator_IppTextWithLanguage(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IppTextWithLanguage?>(ptr) {
    override val current: windows.devices.printers.IppTextWithLanguage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppTextWithLanguage(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5a11414u, 0x5b14u, 0x5ec3u, 0xaf62944f74056613uL)
    }
}

class IIterable_IppTextWithLanguage(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IppTextWithLanguage?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IppTextWithLanguage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda3d8cb6u, 0x82au, 0x5993u, 0x8640ac246fd71244uL)
    }
}

private fun abiIIppAttributeValueStatics_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.devices.printers.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIIppAttributeValueStatics_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Uri: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)

val IID_IIterator_Uri: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)

class IIterator_Uri(ptr: COpaquePointer) : ComIterator<windows.foundation.Uri?>(ptr) {
    override val current: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)
    }
}

class IIterable_Uri(ptr: COpaquePointer) : ComIterable<windows.foundation.Uri?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)
    }
}

private fun abiIIppAttributeValueStatics_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppAttributeValueStatics_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppAttributeValue_6(ptr, out.ptr))
        out.value
    }
    fun getIntegerArray(): windows.devices.printers.IVector_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_Int32(it) }
    }
    fun getBooleanArray(): windows.devices.printers.IVector_Boolean? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_8(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_Boolean(it) }
    }
    fun getEnumArray(): windows.devices.printers.IVector_Int32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_9(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_Int32(it) }
    }
    fun getOctetStringArray(): windows.devices.printers.IVector_IBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_10(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IBuffer(it) }
    }
    fun getDateTimeArray(): windows.devices.printers.IVector_DateTime? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_11(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_DateTime(it) }
    }
    fun getResolutionArray(): windows.devices.printers.IVector_IppResolution? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_12(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IppResolution(it) }
    }
    fun getRangeOfIntegerArray(): windows.devices.printers.IVector_IppIntegerRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_13(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IppIntegerRange(it) }
    }
    fun getCollectionArray(): windows.devices.printers.IVector_IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_14(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IMapView_String_IppAttributeValue(it) }
    }
    fun getTextWithLanguageArray(): windows.devices.printers.IVector_IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_15(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IppTextWithLanguage(it) }
    }
    fun getNameWithLanguageArray(): windows.devices.printers.IVector_IppTextWithLanguage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_16(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_IppTextWithLanguage(it) }
    }
    fun getTextWithoutLanguageArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_17(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getNameWithoutLanguageArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_18(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getKeywordArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_19(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getUriArray(): windows.devices.printers.IVector_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_20(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_Uri(it) }
    }
    fun getUriSchemaArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_21(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getCharsetArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_22(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getNaturalLanguageArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_23(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    fun getMimeMediaTypeArray(): windows.devices.printers.IVector_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppAttributeValue_24(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99407fedu, 0xe2bbu, 0x59a3u, 0x988b28a974052a26uL)
        fun createUnsupported(): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_6(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createUnknown(): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_7(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNoValue(): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_8(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createInteger(value0: Int): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_9(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createIntegerArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_10(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createBoolean(value0: Boolean): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_11(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), (if (value0) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createBooleanArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x30160817u, 0x1d7du, 0x54e9u, 0x99dbd7636266a476uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_12(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createEnum(value0: Int): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_13(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createEnumArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x81a643fbu, 0xf51cu, 0x5565u, 0x83c4f96425777b66uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_14(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createOctetString(value0: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_15(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createOctetStringArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x902972bfu, 0xa984u, 0x5443u, 0xb1c52f04a99e1fcauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_16(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createDateTime(value0: windows.foundation.DateTime): windows.devices.printers.IppAttributeValue? = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_17(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createDateTimeArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x576a207du, 0x977cu, 0x5b36u, 0xb54d624ec86c53a3uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_18(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createResolution(value0: windows.devices.printers.IppResolution?): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_19(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0?.ptr, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createResolutionArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x60cf8d08u, 0x474eu, 0x54feu, 0xaf666893e8f92575uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_20(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createRangeOfInteger(value0: windows.devices.printers.IppIntegerRange?): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_21(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0?.ptr, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createRangeOfIntegerArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xc1ab4df0u, 0x4e73u, 0x5bddu, 0x80d1e32e0264ce41uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_22(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createCollection(memberAttributes: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = memberAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_23(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createCollectionArray(memberAttributesArray: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = memberAttributesArray?.let { query(it.ptr, guidOf(0xe4a5d51bu, 0x47u, 0x5c20u, 0x8a42d265732e8117uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_24(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createTextWithLanguage(value0: windows.devices.printers.IppTextWithLanguage?): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_25(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0?.ptr, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createTextWithLanguageArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xda3d8cb6u, 0x82au, 0x5993u, 0x8640ac246fd71244uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_26(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNameWithLanguage(value0: windows.devices.printers.IppTextWithLanguage?): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_27(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0?.ptr, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNameWithLanguageArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xda3d8cb6u, 0x82au, 0x5993u, 0x8640ac246fd71244uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_28(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createTextWithoutLanguage(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_29(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createTextWithoutLanguageArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_30(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNameWithoutLanguage(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_31(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNameWithoutLanguageArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_32(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createKeyword(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_33(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createKeywordArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_34(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createUri(value0: windows.foundation.Uri?): windows.devices.printers.IppAttributeValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_35(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), value0?.ptr, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createUriArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_36(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createUriSchema(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_37(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createUriSchemaArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_38(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createCharset(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_39(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createCharsetArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_40(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNaturalLanguage(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_41(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createNaturalLanguageArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_42(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createMimeMedia(value0: String): windows.devices.printers.IppAttributeValue? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_43(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
        fun createMimeMediaArray(values: Inspectable?): windows.devices.printers.IppAttributeValue? = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppAttributeValueStatics_44(factory("Windows.Devices.Printers.IppAttributeValue", guidOf(0x10d43942u, 0xdd94u, 0x5998u, 0xb235afafb6fa7935uL)), q0, out.ptr))
            out.value?.let { windows.devices.printers.IppAttributeValue(it) }
        }
    
    }
}

object IppAttributeValueKind {
    const val Unsupported: Int = 0
    const val Unknown: Int = 1
    const val NoValue: Int = 2
    const val Integer: Int = 3
    const val Boolean: Int = 4
    const val Enum: Int = 5
    const val OctetString: Int = 6
    const val DateTime: Int = 7
    const val Resolution: Int = 8
    const val RangeOfInteger: Int = 9
    const val Collection: Int = 10
    const val TextWithLanguage: Int = 11
    const val NameWithLanguage: Int = 12
    const val TextWithoutLanguage: Int = 13
    const val NameWithoutLanguage: Int = 14
    const val Keyword: Int = 15
    const val Uri: Int = 16
    const val UriSchema: Int = 17
    const val Charset: Int = 18
    const val NaturalLanguage: Int = 19
    const val MimeMediaType: Int = 20
}

private fun abiIIppIntegerRange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppIntegerRange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppIntegerRangeFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class IppIntegerRange(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(start: Int, end: Int) : this(newIppIntegerRange0(start, end))
    val start: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppIntegerRange_6(ptr, out.ptr))
        out.value
    }
    val end: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppIntegerRange_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92907346u, 0xc3eau, 0x5ed6u, 0xbdb13752c62c6f7fuL)
    }
}

private fun newIppIntegerRange0(start: Int, end: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIIppIntegerRangeFactory_6(factory("Windows.Devices.Printers.IppIntegerRange", guidOf(0x75d4ecaeu, 0xf87eu, 0x54adu, 0xb5d0465204db7553uL)), start, end, out.ptr))
    out.value!!
}

private fun abiIIppPrintDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDevice4_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIIppPrintDevice4_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDevice5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_7444(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_7445(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.devices.printers.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.devices.printers.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_7446(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_7447(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_7448(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

class IIterable_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterable<windows.devices.printers.IKeyValuePair_String_Object?>(ptr) {
    override fun first(): windows.devices.printers.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_7449(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)
    }
}

private fun abiIIppPrintDevice5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIppPrintDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IppPrintDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val printerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val printerUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    fun getPrinterAttributesAsBuffer(attributeNames: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
        val q0 = attributeNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_8(ptr, q0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun getPrinterAttributes(attributeNames: Inspectable?): windows.devices.printers.IMap_String_IppAttributeValue? = memScoped {
        val q0 = attributeNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_9(ptr, q0, out.ptr))
        out.value?.let { windows.devices.printers.IMap_String_IppAttributeValue(it) }
    }
    fun setPrinterAttributesFromBuffer(printerAttributesBuffer: Inspectable?): windows.devices.printers.IppSetAttributesResult? = memScoped {
        val q0 = printerAttributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_10(ptr, q0, out.ptr))
        out.value?.let { windows.devices.printers.IppSetAttributesResult(it) }
    }
    fun setPrinterAttributes(printerAttributes: Inspectable?): windows.devices.printers.IppSetAttributesResult? = memScoped {
        val q0 = printerAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice_11(ptr, q0, out.ptr))
        out.value?.let { windows.devices.printers.IppSetAttributesResult(it) }
    }
    fun getMaxSupportedPdfSize(): ULong = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIIppPrintDevice2_6(query(this@IppPrintDevice.ptr, guidOf(0xf7c844c9u, 0x9d21u, 0x5c63u, 0xac203676915be2d7uL)), out.ptr))
        out.value
    }
    fun getMaxSupportedPdfVersion(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice2_7(query(this@IppPrintDevice.ptr, guidOf(0xf7c844c9u, 0x9d21u, 0x5c63u, 0xac203676915be2d7uL)), out.ptr))
        takeHstring(out.value)
    }
    fun isPdlPassthroughSupported(pdlContentType: String): Boolean = memScoped {
        val h0 = hstringOf(pdlContentType)
        val out = alloc<UByteVar>()
        checkHresult(abiIIppPrintDevice2_8(query(this@IppPrintDevice.ptr, guidOf(0xf7c844c9u, 0x9d21u, 0x5c63u, 0xac203676915be2d7uL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getPdlPassthroughProvider(): windows.devices.printers.PdlPassthroughProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice2_9(query(this@IppPrintDevice.ptr, guidOf(0xf7c844c9u, 0x9d21u, 0x5c63u, 0xac203676915be2d7uL)), out.ptr))
        out.value?.let { windows.devices.printers.PdlPassthroughProvider(it) }
    }
    val isIppFaxOutPrinter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIppPrintDevice3_6(query(this@IppPrintDevice.ptr, guidOf(0xb6258f6du, 0xa46du, 0x5e37u, 0x80ce5f69d5544712uL)), out.ptr))
        out.value.toInt() != 0
    }
    val deviceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppPrintDevice4_6(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL)), out.ptr))
        out.value
    }
    val canModifyUserDefaultPrintTicket: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIppPrintDevice4_7(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL)), out.ptr))
        out.value.toInt() != 0
    }
    var userDefaultPrintTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice4_8(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL)), out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIIppPrintDevice4_9(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL)), value?.ptr))
        }
    fun refreshPrintDeviceCapabilities(): Unit = memScoped {
        checkHresult(abiIIppPrintDevice4_10(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL))))
        Unit
    }
    fun getMaxSupportedPdlVersion(pdlContentType: String): String = memScoped {
        val h0 = hstringOf(pdlContentType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice4_11(query(this@IppPrintDevice.ptr, guidOf(0x8c48247eu, 0xe869u, 0x59fbu, 0xbc6ddaea0614f93euL)), h0, out.ptr))
        takeHstring(out.value)
    }
    fun getDeviceProperties(): windows.foundation.collections.ValueSet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice5_6(query(this@IppPrintDevice.ptr, guidOf(0xea927fcau, 0xe073u, 0x5db4u, 0x9aee13df714e853auL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    fun replaceDeviceProperties(deviceProperties: Inspectable?): windows.devices.printers.ReplaceDevicePropertiesResult? = memScoped {
        val q0 = deviceProperties?.let { query(it.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDevice5_7(query(this@IppPrintDevice.ptr, guidOf(0xea927fcau, 0xe073u, 0x5db4u, 0x9aee13df714e853auL)), q0, out.ptr))
        out.value?.let { windows.devices.printers.ReplaceDevicePropertiesResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd748ac56u, 0x76f3u, 0x5dc6u, 0xafd4c2a8686b9359uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppPrintDeviceStatics_6(factory("Windows.Devices.Printers.IppPrintDevice", guidOf(0x7dc19f08u, 0x7f20u, 0x52abu, 0x94a7894b83b2a17euL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun fromId(deviceId: String): windows.devices.printers.IppPrintDevice? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppPrintDeviceStatics_7(factory("Windows.Devices.Printers.IppPrintDevice", guidOf(0x7dc19f08u, 0x7f20u, 0x52abu, 0x94a7894b83b2a17euL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppPrintDevice(it) }
        }
    
        fun fromPrinterName(printerName: String): windows.devices.printers.IppPrintDevice? = memScoped {
            val h0 = hstringOf(printerName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIppPrintDeviceStatics_8(factory("Windows.Devices.Printers.IppPrintDevice", guidOf(0x7dc19f08u, 0x7f20u, 0x52abu, 0x94a7894b83b2a17euL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IppPrintDevice(it) }
        }
    
        fun isIppPrinter(printerName: String): Boolean = memScoped {
            val h0 = hstringOf(printerName)
            val out = alloc<UByteVar>()
            checkHresult(abiIIppPrintDeviceStatics_9(factory("Windows.Devices.Printers.IppPrintDevice", guidOf(0x7dc19f08u, 0x7f20u, 0x52abu, 0x94a7894b83b2a17euL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIIppPrintDeviceInstallationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDeviceInstallationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppPrintDeviceInstallationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IppPrintDeviceInstallationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppPrintDeviceInstallationResult_6(ptr, out.ptr))
        out.value
    }
    val installedPrinterName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppPrintDeviceInstallationResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIppPrintDeviceInstallationResult_8(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb102fccu, 0x87beu, 0x57ffu, 0xa08692272148a256uL)
    }
}

object IppPrintDeviceInstallationStatus {
    const val InstallationSucceeded: Int = 0
    const val PrinterAlreadyInstalled: Int = 1
    const val CommunicationError: Int = 2
    const val OtherFailure: Int = 3
}

object IppPrintDeviceKind {
    const val Printer: Int = 0
    const val FaxOut: Int = 1
    const val VirtualPrinter: Int = 2
}

private fun abiIIppPrintDeviceManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IppPrintDeviceInstallationResult: CValue<GUID> get() = guidOf(0x18c9429bu, 0xc8du, 0x565cu, 0xb2c5d61ebde63f31uL)

private fun abiIIppPrintDeviceManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class IppPrintDeviceManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun canInstallIppPrintDevice(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIIppPrintDeviceManagerStatics_6(factory("Windows.Devices.Printers.IppPrintDeviceManager", guidOf(0x8f711a45u, 0xc1b9u, 0x51bbu, 0x80c838969c81f800uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun installIppPrintDeviceAsync(printerUri: windows.foundation.Uri?, printerName: String): windows.devices.printers.IppPrintDeviceInstallationResult? {
            val operation = memScoped {
                val h1 = hstringOf(printerName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIIppPrintDeviceManagerStatics_7(factory("Windows.Devices.Printers.IppPrintDeviceManager", guidOf(0x8f711a45u, 0xc1b9u, 0x51bbu, 0x80c838969c81f800uL)), printerUri?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xd76c8c10u, 0xcd9fu, 0x5f12u, 0xbe2bd4dd5da045c0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.IppPrintDeviceInstallationResult(it) }
                }
            }
        }
    
    }
}

private fun abiIIppResolution_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppResolution_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppResolution_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppResolutionFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

class IppResolution(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(width: Int, height: Int, unit: Int) : this(newIppResolution0(width, height, unit))
    val width: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppResolution_6(ptr, out.ptr))
        out.value
    }
    val height: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppResolution_7(ptr, out.ptr))
        out.value
    }
    val unit: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIppResolution_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb493f86u, 0x6bf3u, 0x56f5u, 0x86ce263d08aead63uL)
    }
}

private fun newIppResolution0(width: Int, height: Int, unit: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIIppResolutionFactory_6(factory("Windows.Devices.Printers.IppResolution", guidOf(0xe481c2aeu, 0x251au, 0x5326u, 0xb17395543ed99a35uL)), width, height, unit, out.ptr))
    out.value!!
}

object IppResolutionUnit {
    const val DotsPerInch: Int = 0
    const val DotsPerCentimeter: Int = 1
}

private fun abiIIppSetAttributesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_IppAttributeError: CValue<GUID> get() = guidOf(0x5f0d875eu, 0x7488u, 0x554fu, 0x9f680dc4952230f2uL)

class IMapView_String_IppAttributeError(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.printers.IppAttributeError? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_7429(ptr, h0, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeError(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7430(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_7431(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f0d875eu, 0x7488u, 0x554fu, 0x9f680dc4952230f2uL)
    }
}

private fun abiIIppSetAttributesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IppSetAttributesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val succeeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIppSetAttributesResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val attributeErrors: windows.devices.printers.IMapView_String_IppAttributeError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppSetAttributesResult_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IMapView_String_IppAttributeError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d1c7f55u, 0xaa9du, 0x58a3u, 0x90e917bdc5281f07uL)
    }
}

private fun abiIIppTextWithLanguage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppTextWithLanguage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIppTextWithLanguageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class IppTextWithLanguage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(language: String, text: String) : this(newIppTextWithLanguage0(language, text))
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppTextWithLanguage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIppTextWithLanguage_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x326447a6u, 0x5149u, 0x5936u, 0x90e80c736036bf77uL)
    }
}

private fun newIppTextWithLanguage0(language: String, text: String): COpaquePointer = memScoped {
    val h0 = hstringOf(language)
    val h1 = hstringOf(text)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIIppTextWithLanguageFactory_6(factory("Windows.Devices.Printers.IppTextWithLanguage", guidOf(0xca4a1e8du, 0x2968u, 0x5775u, 0x997c8a46f1a574eduL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIPageConfigurationSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPageConfigurationSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPageConfigurationSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPageConfigurationSettings_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PageConfigurationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Printers.PageConfigurationSettings"))
    var orientationSource: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPageConfigurationSettings_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPageConfigurationSettings_7(ptr, value))
        }
    var sizeSource: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPageConfigurationSettings_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPageConfigurationSettings_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6fc1e02u, 0x5331u, 0x54ffu, 0x95a01fcb76bb97a9uL)
    }
}

object PageConfigurationSource {
    const val PrintJobConfiguration: Int = 0
    const val PdlContent: Int = 1
}

private fun abiIPdlPassthroughProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdlPassthroughProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIPdlPassthroughProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIPdlPassthroughProvider2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdlPassthroughProvider2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class PdlPassthroughProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val supportedPdlContentTypes: windows.devices.printers.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdlPassthroughProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_String(it) }
    }
    fun startPrintJobWithTaskOptions(jobName: String, pdlContentType: String, taskOptions: windows.graphics.printing.PrintTaskOptions?, pageConfigurationSettings: windows.devices.printers.PageConfigurationSettings?): windows.devices.printers.PdlPassthroughTarget? = memScoped {
        val h0 = hstringOf(jobName)
        val h1 = hstringOf(pdlContentType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdlPassthroughProvider_7(ptr, h0, h1, taskOptions?.ptr, pageConfigurationSettings?.ptr, out.ptr))
        out.value?.let { windows.devices.printers.PdlPassthroughTarget(it) }
    }
    fun startPrintJobWithPrintTicket(jobName: String, pdlContentType: String, printTicket: Inspectable?, pageConfigurationSettings: windows.devices.printers.PageConfigurationSettings?): windows.devices.printers.PdlPassthroughTarget? = memScoped {
        val h0 = hstringOf(jobName)
        val h1 = hstringOf(pdlContentType)
        val q2 = printTicket?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdlPassthroughProvider_8(ptr, h0, h1, q2, pageConfigurationSettings?.ptr, out.ptr))
        out.value?.let { windows.devices.printers.PdlPassthroughTarget(it) }
    }
    val isPassthroughWithJobAttributesSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPdlPassthroughProvider2_6(query(this@PdlPassthroughProvider.ptr, guidOf(0x7330305cu, 0xa17du, 0x52ecu, 0xa1299a4ff9c8f655uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun startPrintJobWithIppJobAttributes(jobName: String, pdlContentType: String, jobAttributes: Inspectable?, operationAttributes: Inspectable?): windows.devices.printers.PdlPassthroughTarget? = memScoped {
        val h0 = hstringOf(jobName)
        val h1 = hstringOf(pdlContentType)
        val q2 = jobAttributes?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val q3 = operationAttributes?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdlPassthroughProvider2_7(query(this@PdlPassthroughProvider.ptr, guidOf(0x7330305cu, 0xa17du, 0x52ecu, 0xa1299a4ff9c8f655uL)), h0, h1, q2, q3, out.ptr))
        out.value?.let { windows.devices.printers.PdlPassthroughTarget(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23c71dd2u, 0x6117u, 0x553fu, 0x9378180af5849a49uL)
    }
}

private fun abiIPdlPassthroughTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdlPassthroughTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdlPassthroughTarget_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClosable_6_7584(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PdlPassthroughTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    val printJobId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPdlPassthroughTarget_6(ptr, out.ptr))
        out.value
    }
    fun getOutputStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdlPassthroughTarget_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun submit(): Unit = memScoped {
        checkHresult(abiIPdlPassthroughTarget_8(ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_7584(query(this@PdlPassthroughTarget.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9840be79u, 0x67f8u, 0x5385u, 0xa5b9e8c96e0fca76uL)
    }
}

private fun abiIPrint3DDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Print3DDevice: CValue<GUID> get() = guidOf(0x7cfc4a8fu, 0x5eb7u, 0x5af7u, 0xbc9f78a7e407cd2euL)

private fun abiIPrint3DDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrint3DDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val printSchema: windows.devices.printers.PrintSchema? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DDevice_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.PrintSchema(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41c3d19u, 0x9713u, 0x42a2u, 0x98137dc3337428d3uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.printers.Print3DDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPrint3DDeviceStatics_6(factory("Windows.Devices.Printers.Print3DDevice", guidOf(0xfde3620au, 0x67cdu, 0x41b7u, 0xa3445150a1fd75b5uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d4b123fu, 0x4343u, 0x5195u, 0xbbc9b99e956e057fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.Print3DDevice(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrint3DDeviceStatics_7(factory("Windows.Devices.Printers.Print3DDevice", guidOf(0xfde3620au, 0x67cdu, 0x41b7u, 0xa3445150a1fd75b5uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIPrintSchema_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchema_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintSchema_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PrintSchema(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getDefaultPrintTicketAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSchema_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }
    suspend fun getCapabilitiesAsync(constrainTicket: Inspectable?): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val q0 = constrainTicket?.let { query(it.ptr, guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSchema_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }
    suspend fun mergeAndValidateWithDefaultPrintTicketAsync(deltaTicket: Inspectable?): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val q0 = deltaTicket?.let { query(it.ptr, guidOf(0xcc254827u, 0x4b3du, 0x438fu, 0x923210c76bc7e038uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSchema_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b98316u, 0x26b8u, 0x4bfbu, 0x81389f962c22a35buL)
    }
}

private fun abiIReplaceDevicePropertiesResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReplaceDevicePropertiesResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ReplaceDevicePropertiesResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReplaceDevicePropertiesResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReplaceDevicePropertiesResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12feca4bu, 0xd973u, 0x57e1u, 0x826bf75b9518a9f1uL)
    }
}

object ReplaceDevicePropertiesStatus {
    const val Succeeded: Int = 0
    const val AccessDenied: Int = 1
    const val OtherFailure: Int = 2
}

private fun abiIVirtualPrinterInstallationParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VirtualPrinterSupportedFormat: CValue<GUID> get() = guidOf(0x3e936ec1u, 0x51eeu, 0x5061u, 0xab5c80e44b8f7102uL)

val IID_IVectorView_VirtualPrinterSupportedFormat: CValue<GUID> get() = guidOf(0xace236a4u, 0x77e7u, 0x5f02u, 0x826f62e8b6a518eauL)

class IVectorView_VirtualPrinterSupportedFormat(ptr: COpaquePointer) : ComVector<windows.devices.printers.VirtualPrinterSupportedFormat?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.VirtualPrinterSupportedFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7453(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.VirtualPrinterSupportedFormat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7454(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xace236a4u, 0x77e7u, 0x5f02u, 0x826f62e8b6a518eauL)
    }
}

class IVector_VirtualPrinterSupportedFormat(ptr: COpaquePointer) : ComVector<windows.devices.printers.VirtualPrinterSupportedFormat?>(ptr) {
    override operator fun get(index: UInt): windows.devices.printers.VirtualPrinterSupportedFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_7457(ptr, index, out.ptr))
        out.value?.let { windows.devices.printers.VirtualPrinterSupportedFormat(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7458(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.printers.IVectorView_VirtualPrinterSupportedFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7459(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVectorView_VirtualPrinterSupportedFormat(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.printers.VirtualPrinterSupportedFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_10_7472(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.printers.VirtualPrinterSupportedFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_11_7473(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7462(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.printers.VirtualPrinterSupportedFormat?): Unit = memScoped {
        checkHresult(abiIVector_1_13_7474(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7464(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7465(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e936ec1u, 0x51eeu, 0x5061u, 0xab5c80e44b8f7102uL)
    }
}

private fun abiIVirtualPrinterInstallationParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVirtualPrinterInstallationParameters_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationParameters_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VirtualPrinterInstallationParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Printers.VirtualPrinterInstallationParameters"))
    var printerName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterInstallationParameters_7(ptr, h0))
        }
    val outputFileExtensions: windows.devices.printers.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_8(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_String(it) }
    }
    val supportedInputFormats: windows.devices.printers.IVector_VirtualPrinterSupportedFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_9(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IVector_VirtualPrinterSupportedFormat(it) }
    }
    var printDeviceCapabilitiesPackageRelativeFilePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterInstallationParameters_11(ptr, h0))
        }
    var printDeviceResourcesPackageRelativeFilePath: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterInstallationParameters_13(ptr, h0))
        }
    var preferredInputFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVirtualPrinterInstallationParameters_15(ptr, value))
        }
    var printerUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_16(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVirtualPrinterInstallationParameters_17(ptr, value?.ptr))
        }
    var entryPoint: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterInstallationParameters_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterInstallationParameters_19(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbc159b3u, 0x12f3u, 0x584cu, 0x8d26b22c0dc83241uL)
    }
}

private fun abiIVirtualPrinterInstallationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterInstallationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VirtualPrinterInstallationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVirtualPrinterInstallationResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVirtualPrinterInstallationResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82defd78u, 0x1601u, 0x5657u, 0x85df75eb691604bduL)
    }
}

object VirtualPrinterInstallationStatus {
    const val InstallationSucceeded: Int = 0
    const val PrinterAlreadyInstalled: Int = 1
    const val PrinterInstallationAccessDenied: Int = 2
    const val PrinterInstallationFailed: Int = 3
}

val IID_IAsyncOperation_VirtualPrinterInstallationResult: CValue<GUID> get() = guidOf(0xb64e99a1u, 0x98ffu, 0x5a12u, 0x8ae34621758e91f6uL)

private fun abiIVirtualPrinterManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVirtualPrinterManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVirtualPrinterManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVirtualPrinterManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVirtualPrinterManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIVirtualPrinterManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVirtualPrinterManagerStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VirtualPrinterManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun installVirtualPrinterAsync(parameters: windows.devices.printers.VirtualPrinterInstallationParameters?): windows.devices.printers.VirtualPrinterInstallationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_6(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), parameters?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9a1a1020u, 0x261fu, 0x54a0u, 0x9054e244621d34bcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.VirtualPrinterInstallationResult(it) }
                }
            }
        }
    
        suspend fun installVirtualPrinterAsync(parameters: windows.devices.printers.VirtualPrinterInstallationParameters?, appPackageFamilyName: String): windows.devices.printers.VirtualPrinterInstallationResult? {
            val operation = memScoped {
                val h1 = hstringOf(appPackageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_7(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), parameters?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9a1a1020u, 0x261fu, 0x54a0u, 0x9054e244621d34bcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.VirtualPrinterInstallationResult(it) }
                }
            }
        }
    
        suspend fun installVirtualPrinterForAllUsersAsync(parameters: windows.devices.printers.VirtualPrinterInstallationParameters?): windows.devices.printers.VirtualPrinterInstallationResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_8(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), parameters?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9a1a1020u, 0x261fu, 0x54a0u, 0x9054e244621d34bcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.VirtualPrinterInstallationResult(it) }
                }
            }
        }
    
        suspend fun installVirtualPrinterForAllUsersAsync(parameters: windows.devices.printers.VirtualPrinterInstallationParameters?, appPackageFamilyName: String): windows.devices.printers.VirtualPrinterInstallationResult? {
            val operation = memScoped {
                val h1 = hstringOf(appPackageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_9(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), parameters?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9a1a1020u, 0x261fu, 0x54a0u, 0x9054e244621d34bcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.printers.VirtualPrinterInstallationResult(it) }
                }
            }
        }
    
        fun findAllVirtualPrinters(): windows.devices.printers.IVectorView_String? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVirtualPrinterManagerStatics_10(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), out.ptr))
            out.value?.let { windows.devices.printers.IVectorView_String(it) }
        }
    
        fun findAllVirtualPrinters(appPackageFamilyName: String): windows.devices.printers.IVectorView_String? = memScoped {
            val h0 = hstringOf(appPackageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVirtualPrinterManagerStatics_11(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), h0, out.ptr))
            out.value?.let { windows.devices.printers.IVectorView_String(it) }
        }
    
        suspend fun removeVirtualPrinterAsync(printerName: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(printerName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_12(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), h0, out.ptr))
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
    
        suspend fun removeVirtualPrinterForAllUsersAsync(printerName: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(printerName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVirtualPrinterManagerStatics_13(factory("Windows.Devices.Printers.VirtualPrinterManager", guidOf(0x141084b6u, 0x6702u, 0x5b5fu, 0x83dac75891657554uL)), h0, out.ptr))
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

object VirtualPrinterPreferredInputFormat {
    const val OpenXps: Int = 0
    const val PostScript: Int = 1
}

private fun abiIVirtualPrinterSupportedFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterSupportedFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterSupportedFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterSupportedFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVirtualPrinterSupportedFormatFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VirtualPrinterSupportedFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(contentType: String, maxSupportedVersion: String) : this(newVirtualPrinterSupportedFormat0(contentType, maxSupportedVersion))
    var contentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterSupportedFormat_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterSupportedFormat_7(ptr, h0))
        }
    var maxSupportedVersion: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVirtualPrinterSupportedFormat_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVirtualPrinterSupportedFormat_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3801fa17u, 0x22b5u, 0x5dabu, 0xad3839e47d6071afuL)
    }
}

private fun newVirtualPrinterSupportedFormat0(contentType: String, maxSupportedVersion: String): COpaquePointer = memScoped {
    val h0 = hstringOf(contentType)
    val h1 = hstringOf(maxSupportedVersion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVirtualPrinterSupportedFormatFactory_6(factory("Windows.Devices.Printers.VirtualPrinterSupportedFormat", guidOf(0x6daaed44u, 0x97a6u, 0x57f4u, 0xbe8b9dbabc587f2duL)), h0, h1, out.ptr))
    out.value!!
}

