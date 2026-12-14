@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.data.xml.xsl

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIXsltProcessor_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXsltProcessor2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXsltProcessorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class XsltProcessor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(document: windows.data.xml.dom.XmlDocument?) : this(newXsltProcessor0(document))
    fun transformToString(inputNode: Inspectable?): String = memScoped {
        val q0 = inputNode?.let { query(it.ptr, guidOf(0x1c741d59u, 0x2122u, 0x47d5u, 0xa85683f3d4214875uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXsltProcessor_6(ptr, q0, out.ptr))
        takeHstring(out.value)
    }
    fun transformToDocument(inputNode: Inspectable?): windows.data.xml.dom.XmlDocument? = memScoped {
        val q0 = inputNode?.let { query(it.ptr, guidOf(0x1c741d59u, 0x2122u, 0x47d5u, 0xa85683f3d4214875uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXsltProcessor2_6(query(this@XsltProcessor.ptr, guidOf(0x8da45c56u, 0x97a5u, 0x44cbu, 0xa8be27d86280c70auL)), q0, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b64703fu, 0x550cu, 0x48c6u, 0xa90f93a5b964518fuL)
    }
}

private fun newXsltProcessor0(document: windows.data.xml.dom.XmlDocument?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIXsltProcessorFactory_6(factory("Windows.Data.Xml.Xsl.XsltProcessor", guidOf(0x274146c0u, 0x9a51u, 0x4663u, 0xbf300ef742146f20uL)), document?.ptr, out.ptr))
    out.value!!
}

