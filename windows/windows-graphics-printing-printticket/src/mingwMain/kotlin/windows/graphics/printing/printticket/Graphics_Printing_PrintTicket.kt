@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing.printticket

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPrintTicketCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketCapabilities_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTicketCapabilities_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PrintTicketCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    val documentBindingFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentCollateFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentDuplexFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentHolePunchFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_12(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentInputBinFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_13(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentNUpFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_14(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentStapleFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_15(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val jobPasscodeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_16(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageBorderlessFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_17(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageMediaSizeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_18(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageMediaTypeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_19(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOrientationFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_20(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOutputColorFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_21(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOutputQualityFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_22(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageResolutionFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_23(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    fun getFeature(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketFeature? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_24(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    fun getParameterDefinition(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketParameterDefinition? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketCapabilities_25(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketParameterDefinition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c45508bu, 0xbbdcu, 0x4256u, 0xa1422fd615ecb416uL)
    }
}

private fun abiIPrintTicketFeature_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IVectorView_PrintTicketOption: CValue<GUID> get() = guidOf(0xc80b48efu, 0x2a4cu, 0x5685u, 0xb7a488cc796ca274uL)

private fun abiIVectorView_1_6_10690(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10691(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PrintTicketOption(ptr: COpaquePointer) : ComVector<windows.graphics.printing.printticket.PrintTicketOption?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.printing.printticket.PrintTicketOption? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10690(ptr, index, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketOption(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10691(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc80b48efu, 0x2a4cu, 0x5685u, 0xb7a488cc796ca274uL)
    }
}

private fun abiIPrintTicketFeature_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketFeature_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTicketFeature(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getOption(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketOption? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_10(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketOption(it) }
    }
    val options: windows.graphics.printing.printticket.IVectorView_PrintTicketOption? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.IVectorView_PrintTicketOption(it) }
    }
    fun getSelectedOption(): windows.graphics.printing.printticket.PrintTicketOption? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketFeature_12(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketOption(it) }
    }
    fun setSelectedOption(value0: windows.graphics.printing.printticket.PrintTicketOption?): Unit = memScoped {
        checkHresult(abiIPrintTicketFeature_13(ptr, value0?.ptr))
        Unit
    }
    val selectionType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketFeature_14(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7607d6au, 0x59f5u, 0x4103u, 0x8858b97710963d39uL)
    }
}

object PrintTicketFeatureSelectionType {
    const val PickOne: Int = 0
    const val PickMany: Int = 1
}

private fun abiIPrintTicketOption_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketOption_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketOption_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketOption_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketOption_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTicketOption_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTicketOption_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintTicketOption_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PrintTicketOption(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getPropertyNode(name: String, xmlNamespace: String): windows.data.xml.dom.IXmlNode? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_10(ptr, h0, h1, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    fun getScoredPropertyNode(name: String, xmlNamespace: String): windows.data.xml.dom.IXmlNode? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_11(ptr, h0, h1, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    fun getPropertyValue(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketValue? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_12(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketValue(it) }
    }
    fun getScoredPropertyValue(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketValue? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketOption_13(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb086cf90u, 0xb367u, 0x4e4bu, 0xbd489c78a0bb31ceuL)
    }
}

object PrintTicketParameterDataType {
    const val Integer: Int = 0
    const val NumericString: Int = 1
    const val String: Int = 2
}

private fun abiIPrintTicketParameterDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTicketParameterDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterDefinition_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterDefinition_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    val dataType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketParameterDefinition_9(ptr, out.ptr))
        out.value
    }
    val unitType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterDefinition_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val rangeMin: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketParameterDefinition_11(ptr, out.ptr))
        out.value
    }
    val rangeMax: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketParameterDefinition_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6bab4e4u, 0x2962u, 0x4c01u, 0xb7f39a9294eb8335uL)
    }
}

private fun abiIPrintTicketParameterInitializer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterInitializer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterInitializer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterInitializer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketParameterInitializer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTicketParameterInitializer(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterInitializer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterInitializer_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterInitializer_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    var value: windows.graphics.printing.printticket.PrintTicketValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketParameterInitializer_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrintTicketParameterInitializer_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e3335bbu, 0xa0a5u, 0x48b1u, 0x9d5c07116ddc597auL)
    }
}

private fun abiIPrintTicketValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTicketValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketValue_6(ptr, out.ptr))
        out.value
    }
    fun getValueAsInteger(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintTicketValue_7(ptr, out.ptr))
        out.value
    }
    fun getValueAsString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTicketValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66b30a32u, 0x244du, 0x4e22u, 0xa98bbb3cf1f2dd91uL)
    }
}

object PrintTicketValueType {
    const val Integer: Int = 0
    const val String: Int = 1
    const val Unknown: Int = 2
}

private fun abiIWorkflowPrintTicket_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWorkflowPrintTicket_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_WorkflowPrintTicketValidationResult: CValue<GUID> get() = guidOf(0xf47c8f81u, 0x23efu, 0x5a68u, 0x8840700747b10999uL)

private fun abiIWorkflowPrintTicket_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicket_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWorkflowPrintTicket_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIWorkflowPrintTicket_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWorkflowPrintTicket_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWorkflowPrintTicketFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WorkflowPrintTicket(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(printerName: String, printTicketStream: Inspectable?) : this(newWorkflowPrintTicket0(printerName, printTicketStream))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNamespace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val xmlNode: windows.data.xml.dom.IXmlNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_8(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.IXmlNode(it) }
    }
    fun getCapabilities(): windows.graphics.printing.printticket.PrintTicketCapabilities? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketCapabilities(it) }
    }
    val documentBindingFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentCollateFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentDuplexFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_12(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentHolePunchFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_13(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentInputBinFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_14(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentNUpFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_15(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val documentStapleFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_16(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val jobPasscodeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_17(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageBorderlessFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_18(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageMediaSizeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_19(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageMediaTypeFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_20(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOrientationFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_21(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOutputColorFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_22(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageOutputQualityFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_23(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    val pageResolutionFeature: windows.graphics.printing.printticket.PrintTicketFeature? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_24(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    fun getFeature(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketFeature? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_25(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketFeature(it) }
    }
    suspend fun notifyXmlChangedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWorkflowPrintTicket_26(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun validateAsync(): windows.graphics.printing.printticket.WorkflowPrintTicketValidationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWorkflowPrintTicket_27(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3b0bfff8u, 0xd4bu, 0x51ebu, 0xb040493de1addab9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicketValidationResult(it) }
            }
        }
    }
    fun getParameterInitializer(name: String, xmlNamespace: String): windows.graphics.printing.printticket.PrintTicketParameterInitializer? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_28(ptr, h0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketParameterInitializer(it) }
    }
    fun setParameterInitializerAsInteger(name: String, xmlNamespace: String, integerValue: Int): windows.graphics.printing.printticket.PrintTicketParameterInitializer? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_29(ptr, h0, h1, integerValue, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketParameterInitializer(it) }
    }
    fun setParameterInitializerAsString(name: String, xmlNamespace: String, stringValue: String): windows.graphics.printing.printticket.PrintTicketParameterInitializer? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(xmlNamespace)
        val h2 = hstringOf(stringValue)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_30(ptr, h0, h1, h2, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.PrintTicketParameterInitializer(it) }
    }
    fun mergeAndValidateTicket(deltaShemaTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?): windows.graphics.printing.printticket.WorkflowPrintTicket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWorkflowPrintTicket_31(ptr, deltaShemaTicket?.ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41d52285u, 0x35e8u, 0x448eu, 0xa8c5e4b6a2cf826cuL)
    }
}

private fun newWorkflowPrintTicket0(printerName: String, printTicketStream: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(printerName)
    val q1 = printTicketStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWorkflowPrintTicketFactory_6(factory("Windows.Graphics.Printing.PrintTicket.WorkflowPrintTicket", guidOf(0x966d1166u, 0xd9c7u, 0x569eu, 0xb7d8f2b341c8f976uL)), h0, q1, out.ptr))
    out.value!!
}

private fun abiIWorkflowPrintTicketValidationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWorkflowPrintTicketValidationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WorkflowPrintTicketValidationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val validated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIWorkflowPrintTicketValidationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWorkflowPrintTicketValidationResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad1f392u, 0xda7bu, 0x4a36u, 0xbf366a99a62e2059uL)
    }
}

