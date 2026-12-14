@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.directshow.xml

import kotlinx.cinterop.*
import windows.runtime.*

val CLSID_XMLGraphBuilder: CValue<GUID> get() = guidOf(0x1bb05961u, 0x5fbfu, 0x11d2u, 0xa52144df07c10000uL)

private fun abiIXMLGraphBuilder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLGraphBuilder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLGraphBuilder_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IXMLGraphBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BuildFromXML(pGraph: CPointer<*>?, pxml: CPointer<*>?): Int = checkHresult(abiIXMLGraphBuilder_3(ptr, pGraph, pxml))
    fun BuildFromXML(pGraph: CValuesRef<*>?, pxml: CValuesRef<*>?): Int = memScoped { BuildFromXML(pGraph?.getPointer(this), pxml?.getPointer(this)) }
    fun SaveToXML(pGraph: CPointer<*>?, pbstrxml: CPointer<*>?): Int = checkHresult(abiIXMLGraphBuilder_4(ptr, pGraph, pbstrxml))
    fun SaveToXML(pGraph: CValuesRef<*>?, pbstrxml: CValuesRef<*>?): Int = memScoped { SaveToXML(pGraph?.getPointer(this), pbstrxml?.getPointer(this)) }
    fun BuildFromXMLFile(pGraph: CPointer<*>?, wszFileName: CPointer<*>?, wszBaseURL: CPointer<*>?): Int = checkHresult(abiIXMLGraphBuilder_5(ptr, pGraph, wszFileName, wszBaseURL))
    fun BuildFromXMLFile(pGraph: CValuesRef<*>?, wszFileName: CValuesRef<*>?, wszBaseURL: CValuesRef<*>?): Int = memScoped { BuildFromXMLFile(pGraph?.getPointer(this), wszFileName?.getPointer(this), wszBaseURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb05960u, 0x5fbfu, 0x11d2u, 0xa52144df07c10000uL)
    }
}

interface IXMLGraphBuilderImpl {
    fun BuildFromXML(pGraph: COpaquePointer?, pxml: COpaquePointer?): Int
    fun SaveToXML(pGraph: COpaquePointer?, pbstrxml: COpaquePointer?): Int
    fun BuildFromXMLFile(pGraph: COpaquePointer?, wszFileName: COpaquePointer?, wszBaseURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb05960u, 0x5fbfu, 0x11d2u, 0xa52144df07c10000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bb05960u, 0x5fbfu, 0x11d2u, 0xa52144df07c10000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLGraphBuilderImpl).BuildFromXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLGraphBuilderImpl).SaveToXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLGraphBuilderImpl).BuildFromXMLFile(a0, a1, a2) } },
            ))
        }
    }
}

