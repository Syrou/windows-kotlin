@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.data.xml.xmllite

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(6)

fun CreateXmlReader(riid: CPointer<*>?, ppvObject: CPointer<*>?, pMalloc: CPointer<*>?): Int = proc(procs, 0, "XmlLite.dll", "CreateXmlReader").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(riid), address(ppvObject), address(pMalloc))

fun CreateXmlReader(riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?, pMalloc: CValuesRef<*>?): Int = memScoped { CreateXmlReader(riid?.getPointer(this), ppvObject?.getPointer(this), pMalloc?.getPointer(this)) }

fun CreateXmlReaderInputWithEncodingCodePage(pInputStream: CPointer<*>?, pMalloc: CPointer<*>?, nEncodingCodePage: UInt, fEncodingHint: Int, pwszBaseUri: CPointer<*>?, ppInput: CPointer<*>?): Int = proc(procs, 1, "XmlLite.dll", "CreateXmlReaderInputWithEncodingCodePage").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pInputStream), address(pMalloc), nEncodingCodePage.toInt(), fEncodingHint, address(pwszBaseUri), address(ppInput))

fun CreateXmlReaderInputWithEncodingCodePage(pInputStream: CValuesRef<*>?, pMalloc: CValuesRef<*>?, nEncodingCodePage: UInt, fEncodingHint: Int, pwszBaseUri: CValuesRef<*>?, ppInput: CValuesRef<*>?): Int = memScoped { CreateXmlReaderInputWithEncodingCodePage(pInputStream?.getPointer(this), pMalloc?.getPointer(this), nEncodingCodePage, fEncodingHint, pwszBaseUri?.getPointer(this), ppInput?.getPointer(this)) }

fun CreateXmlReaderInputWithEncodingName(pInputStream: CPointer<*>?, pMalloc: CPointer<*>?, pwszEncodingName: CPointer<*>?, fEncodingHint: Int, pwszBaseUri: CPointer<*>?, ppInput: CPointer<*>?): Int = proc(procs, 2, "XmlLite.dll", "CreateXmlReaderInputWithEncodingName").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pInputStream), address(pMalloc), address(pwszEncodingName), fEncodingHint, address(pwszBaseUri), address(ppInput))

fun CreateXmlReaderInputWithEncodingName(pInputStream: CValuesRef<*>?, pMalloc: CValuesRef<*>?, pwszEncodingName: CValuesRef<*>?, fEncodingHint: Int, pwszBaseUri: CValuesRef<*>?, ppInput: CValuesRef<*>?): Int = memScoped { CreateXmlReaderInputWithEncodingName(pInputStream?.getPointer(this), pMalloc?.getPointer(this), pwszEncodingName?.getPointer(this), fEncodingHint, pwszBaseUri?.getPointer(this), ppInput?.getPointer(this)) }

fun CreateXmlWriter(riid: CPointer<*>?, ppvObject: CPointer<*>?, pMalloc: CPointer<*>?): Int = proc(procs, 3, "XmlLite.dll", "CreateXmlWriter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(riid), address(ppvObject), address(pMalloc))

fun CreateXmlWriter(riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?, pMalloc: CValuesRef<*>?): Int = memScoped { CreateXmlWriter(riid?.getPointer(this), ppvObject?.getPointer(this), pMalloc?.getPointer(this)) }

fun CreateXmlWriterOutputWithEncodingCodePage(pOutputStream: CPointer<*>?, pMalloc: CPointer<*>?, nEncodingCodePage: UInt, ppOutput: CPointer<*>?): Int = proc(procs, 4, "XmlLite.dll", "CreateXmlWriterOutputWithEncodingCodePage").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pOutputStream), address(pMalloc), nEncodingCodePage.toInt(), address(ppOutput))

fun CreateXmlWriterOutputWithEncodingCodePage(pOutputStream: CValuesRef<*>?, pMalloc: CValuesRef<*>?, nEncodingCodePage: UInt, ppOutput: CValuesRef<*>?): Int = memScoped { CreateXmlWriterOutputWithEncodingCodePage(pOutputStream?.getPointer(this), pMalloc?.getPointer(this), nEncodingCodePage, ppOutput?.getPointer(this)) }

fun CreateXmlWriterOutputWithEncodingName(pOutputStream: CPointer<*>?, pMalloc: CPointer<*>?, pwszEncodingName: CPointer<*>?, ppOutput: CPointer<*>?): Int = proc(procs, 5, "XmlLite.dll", "CreateXmlWriterOutputWithEncodingName").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pOutputStream), address(pMalloc), address(pwszEncodingName), address(ppOutput))

fun CreateXmlWriterOutputWithEncodingName(pOutputStream: CValuesRef<*>?, pMalloc: CValuesRef<*>?, pwszEncodingName: CValuesRef<*>?, ppOutput: CValuesRef<*>?): Int = memScoped { CreateXmlWriterOutputWithEncodingName(pOutputStream?.getPointer(this), pMalloc?.getPointer(this), pwszEncodingName?.getPointer(this), ppOutput?.getPointer(this)) }

typealias DtdProcessing = Int

const val DtdProcessing_Prohibit: Int = 0

const val DtdProcessing_Parse: Int = 1

const val _DtdProcessing_Last: Int = 1

private fun abiIXmlReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXmlReader_5(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIXmlReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlReader_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlReader_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlReader_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXmlReader_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlReader_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlReader_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlReader_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlReader_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXmlReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInput(pInput: CPointer<*>?): Int = checkHresult(abiIXmlReader_3(ptr, pInput))
    fun SetInput(pInput: CValuesRef<*>?): Int = memScoped { SetInput(pInput?.getPointer(this)) }
    fun GetProperty(nProperty: UInt, ppValue: CPointer<*>?): Int = checkHresult(abiIXmlReader_4(ptr, nProperty, ppValue))
    fun GetProperty(nProperty: UInt, ppValue: CValuesRef<*>?): Int = memScoped { GetProperty(nProperty, ppValue?.getPointer(this)) }
    fun SetProperty(nProperty: UInt, pValue: Long): Int = checkHresult(abiIXmlReader_5(ptr, nProperty, pValue))
    fun Read(pNodeType: CPointer<*>?): Int = checkHresult(abiIXmlReader_6(ptr, pNodeType))
    fun Read(pNodeType: CValuesRef<*>?): Int = memScoped { Read(pNodeType?.getPointer(this)) }
    fun GetNodeType(pNodeType: CPointer<*>?): Int = checkHresult(abiIXmlReader_7(ptr, pNodeType))
    fun GetNodeType(pNodeType: CValuesRef<*>?): Int = memScoped { GetNodeType(pNodeType?.getPointer(this)) }
    fun MoveToFirstAttribute(): Int = checkHresult(abiIXmlReader_8(ptr))
    fun MoveToNextAttribute(): Int = checkHresult(abiIXmlReader_9(ptr))
    fun MoveToAttributeByName(pwszLocalName: CPointer<*>?, pwszNamespaceUri: CPointer<*>?): Int = checkHresult(abiIXmlReader_10(ptr, pwszLocalName, pwszNamespaceUri))
    fun MoveToAttributeByName(pwszLocalName: CValuesRef<*>?, pwszNamespaceUri: CValuesRef<*>?): Int = memScoped { MoveToAttributeByName(pwszLocalName?.getPointer(this), pwszNamespaceUri?.getPointer(this)) }
    fun MoveToElement(): Int = checkHresult(abiIXmlReader_11(ptr))
    fun GetQualifiedName(ppwszQualifiedName: CPointer<*>?, pcwchQualifiedName: CPointer<*>?): Int = checkHresult(abiIXmlReader_12(ptr, ppwszQualifiedName, pcwchQualifiedName))
    fun GetQualifiedName(ppwszQualifiedName: CValuesRef<*>?, pcwchQualifiedName: CValuesRef<*>?): Int = memScoped { GetQualifiedName(ppwszQualifiedName?.getPointer(this), pcwchQualifiedName?.getPointer(this)) }
    fun GetNamespaceUri(ppwszNamespaceUri: CPointer<*>?, pcwchNamespaceUri: CPointer<*>?): Int = checkHresult(abiIXmlReader_13(ptr, ppwszNamespaceUri, pcwchNamespaceUri))
    fun GetNamespaceUri(ppwszNamespaceUri: CValuesRef<*>?, pcwchNamespaceUri: CValuesRef<*>?): Int = memScoped { GetNamespaceUri(ppwszNamespaceUri?.getPointer(this), pcwchNamespaceUri?.getPointer(this)) }
    fun GetLocalName(ppwszLocalName: CPointer<*>?, pcwchLocalName: CPointer<*>?): Int = checkHresult(abiIXmlReader_14(ptr, ppwszLocalName, pcwchLocalName))
    fun GetLocalName(ppwszLocalName: CValuesRef<*>?, pcwchLocalName: CValuesRef<*>?): Int = memScoped { GetLocalName(ppwszLocalName?.getPointer(this), pcwchLocalName?.getPointer(this)) }
    fun GetPrefix(ppwszPrefix: CPointer<*>?, pcwchPrefix: CPointer<*>?): Int = checkHresult(abiIXmlReader_15(ptr, ppwszPrefix, pcwchPrefix))
    fun GetPrefix(ppwszPrefix: CValuesRef<*>?, pcwchPrefix: CValuesRef<*>?): Int = memScoped { GetPrefix(ppwszPrefix?.getPointer(this), pcwchPrefix?.getPointer(this)) }
    fun GetValue(ppwszValue: CPointer<*>?, pcwchValue: CPointer<*>?): Int = checkHresult(abiIXmlReader_16(ptr, ppwszValue, pcwchValue))
    fun GetValue(ppwszValue: CValuesRef<*>?, pcwchValue: CValuesRef<*>?): Int = memScoped { GetValue(ppwszValue?.getPointer(this), pcwchValue?.getPointer(this)) }
    fun ReadValueChunk(pwchBuffer: CPointer<*>?, cwchChunkSize: UInt, pcwchRead: CPointer<*>?): Int = checkHresult(abiIXmlReader_17(ptr, pwchBuffer, cwchChunkSize, pcwchRead))
    fun ReadValueChunk(pwchBuffer: CValuesRef<*>?, cwchChunkSize: UInt, pcwchRead: CValuesRef<*>?): Int = memScoped { ReadValueChunk(pwchBuffer?.getPointer(this), cwchChunkSize, pcwchRead?.getPointer(this)) }
    fun GetBaseUri(ppwszBaseUri: CPointer<*>?, pcwchBaseUri: CPointer<*>?): Int = checkHresult(abiIXmlReader_18(ptr, ppwszBaseUri, pcwchBaseUri))
    fun GetBaseUri(ppwszBaseUri: CValuesRef<*>?, pcwchBaseUri: CValuesRef<*>?): Int = memScoped { GetBaseUri(ppwszBaseUri?.getPointer(this), pcwchBaseUri?.getPointer(this)) }
    fun IsDefault(): Int = abiIXmlReader_19(ptr)
    fun IsEmptyElement(): Int = abiIXmlReader_20(ptr)
    fun GetLineNumber(pnLineNumber: CPointer<*>?): Int = checkHresult(abiIXmlReader_21(ptr, pnLineNumber))
    fun GetLineNumber(pnLineNumber: CValuesRef<*>?): Int = memScoped { GetLineNumber(pnLineNumber?.getPointer(this)) }
    fun GetLinePosition(pnLinePosition: CPointer<*>?): Int = checkHresult(abiIXmlReader_22(ptr, pnLinePosition))
    fun GetLinePosition(pnLinePosition: CValuesRef<*>?): Int = memScoped { GetLinePosition(pnLinePosition?.getPointer(this)) }
    fun GetAttributeCount(pnAttributeCount: CPointer<*>?): Int = checkHresult(abiIXmlReader_23(ptr, pnAttributeCount))
    fun GetAttributeCount(pnAttributeCount: CValuesRef<*>?): Int = memScoped { GetAttributeCount(pnAttributeCount?.getPointer(this)) }
    fun GetDepth(pnDepth: CPointer<*>?): Int = checkHresult(abiIXmlReader_24(ptr, pnDepth))
    fun GetDepth(pnDepth: CValuesRef<*>?): Int = memScoped { GetDepth(pnDepth?.getPointer(this)) }
    fun IsEOF(): Int = abiIXmlReader_25(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc81u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)
    }
}

interface IXmlReaderImpl {
    fun SetInput(pInput: COpaquePointer?): Int
    fun GetProperty(nProperty: UInt, ppValue: COpaquePointer?): Int
    fun SetProperty(nProperty: UInt, pValue: Long): Int
    fun Read(pNodeType: COpaquePointer?): Int
    fun GetNodeType(pNodeType: COpaquePointer?): Int
    fun MoveToFirstAttribute(): Int
    fun MoveToNextAttribute(): Int
    fun MoveToAttributeByName(pwszLocalName: COpaquePointer?, pwszNamespaceUri: COpaquePointer?): Int
    fun MoveToElement(): Int
    fun GetQualifiedName(ppwszQualifiedName: COpaquePointer?, pcwchQualifiedName: COpaquePointer?): Int
    fun GetNamespaceUri(ppwszNamespaceUri: COpaquePointer?, pcwchNamespaceUri: COpaquePointer?): Int
    fun GetLocalName(ppwszLocalName: COpaquePointer?, pcwchLocalName: COpaquePointer?): Int
    fun GetPrefix(ppwszPrefix: COpaquePointer?, pcwchPrefix: COpaquePointer?): Int
    fun GetValue(ppwszValue: COpaquePointer?, pcwchValue: COpaquePointer?): Int
    fun ReadValueChunk(pwchBuffer: COpaquePointer?, cwchChunkSize: UInt, pcwchRead: COpaquePointer?): Int
    fun GetBaseUri(ppwszBaseUri: COpaquePointer?, pcwchBaseUri: COpaquePointer?): Int
    fun IsDefault(): Int
    fun IsEmptyElement(): Int
    fun GetLineNumber(pnLineNumber: COpaquePointer?): Int
    fun GetLinePosition(pnLinePosition: COpaquePointer?): Int
    fun GetAttributeCount(pnAttributeCount: COpaquePointer?): Int
    fun GetDepth(pnDepth: COpaquePointer?): Int
    fun IsEOF(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc81u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7279fc81u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).SetInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Long -> implemented(self) { (it as IXmlReaderImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).Read(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetNodeType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).MoveToFirstAttribute() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).MoveToNextAttribute() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).MoveToAttributeByName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).MoveToElement() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetQualifiedName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetNamespaceUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetLocalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetPrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).ReadValueChunk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetBaseUri(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).IsDefault() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).IsEmptyElement() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetLinePosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetAttributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).GetDepth(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlReaderImpl).IsEOF() } },
            ))
        }
    }
}

private fun abiIXmlResolver_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IXmlResolver(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResolveUri(pwszBaseUri: CPointer<*>?, pwszPublicIdentifier: CPointer<*>?, pwszSystemIdentifier: CPointer<*>?, ppResolvedInput: CPointer<*>?): Int = checkHresult(abiIXmlResolver_3(ptr, pwszBaseUri, pwszPublicIdentifier, pwszSystemIdentifier, ppResolvedInput))
    fun ResolveUri(pwszBaseUri: CValuesRef<*>?, pwszPublicIdentifier: CValuesRef<*>?, pwszSystemIdentifier: CValuesRef<*>?, ppResolvedInput: CValuesRef<*>?): Int = memScoped { ResolveUri(pwszBaseUri?.getPointer(this), pwszPublicIdentifier?.getPointer(this), pwszSystemIdentifier?.getPointer(this), ppResolvedInput?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc82u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)
    }
}

interface IXmlResolverImpl {
    fun ResolveUri(pwszBaseUri: COpaquePointer?, pwszPublicIdentifier: COpaquePointer?, pwszSystemIdentifier: COpaquePointer?, ppResolvedInput: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc82u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7279fc82u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXmlResolverImpl).ResolveUri(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIXmlWriter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXmlWriter_5(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIXmlWriter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXmlWriter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_9(self: COpaquePointer?, a0: UShort): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXmlWriter_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXmlWriter_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXmlWriter_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlWriter_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlWriter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlWriter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriter_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriter_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlWriter_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlWriter_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriter_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXmlWriter_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXmlWriter_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_29(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXmlWriter_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriter_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXmlWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOutput(pOutput: CPointer<*>?): Int = checkHresult(abiIXmlWriter_3(ptr, pOutput))
    fun SetOutput(pOutput: CValuesRef<*>?): Int = memScoped { SetOutput(pOutput?.getPointer(this)) }
    fun GetProperty(nProperty: UInt, ppValue: CPointer<*>?): Int = checkHresult(abiIXmlWriter_4(ptr, nProperty, ppValue))
    fun GetProperty(nProperty: UInt, ppValue: CValuesRef<*>?): Int = memScoped { GetProperty(nProperty, ppValue?.getPointer(this)) }
    fun SetProperty(nProperty: UInt, pValue: Long): Int = checkHresult(abiIXmlWriter_5(ptr, nProperty, pValue))
    fun WriteAttributes(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriter_6(ptr, pReader, fWriteDefaultAttributes))
    fun WriteAttributes(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteAttributes(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteAttributeString(pwszPrefix: CPointer<*>?, pwszLocalName: CPointer<*>?, pwszNamespaceUri: CPointer<*>?, pwszValue: CPointer<*>?): Int = checkHresult(abiIXmlWriter_7(ptr, pwszPrefix, pwszLocalName, pwszNamespaceUri, pwszValue))
    fun WriteAttributeString(pwszPrefix: CValuesRef<*>?, pwszLocalName: CValuesRef<*>?, pwszNamespaceUri: CValuesRef<*>?, pwszValue: CValuesRef<*>?): Int = memScoped { WriteAttributeString(pwszPrefix?.getPointer(this), pwszLocalName?.getPointer(this), pwszNamespaceUri?.getPointer(this), pwszValue?.getPointer(this)) }
    fun WriteCData(pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriter_8(ptr, pwszText))
    fun WriteCData(pwszText: CValuesRef<*>?): Int = memScoped { WriteCData(pwszText?.getPointer(this)) }
    fun WriteCharEntity(wch: UShort): Int = checkHresult(abiIXmlWriter_9(ptr, wch))
    fun WriteChars(pwch: CPointer<*>?, cwch: UInt): Int = checkHresult(abiIXmlWriter_10(ptr, pwch, cwch))
    fun WriteChars(pwch: CValuesRef<*>?, cwch: UInt): Int = memScoped { WriteChars(pwch?.getPointer(this), cwch) }
    fun WriteComment(pwszComment: CPointer<*>?): Int = checkHresult(abiIXmlWriter_11(ptr, pwszComment))
    fun WriteComment(pwszComment: CValuesRef<*>?): Int = memScoped { WriteComment(pwszComment?.getPointer(this)) }
    fun WriteDocType(pwszName: CPointer<*>?, pwszPublicId: CPointer<*>?, pwszSystemId: CPointer<*>?, pwszSubset: CPointer<*>?): Int = checkHresult(abiIXmlWriter_12(ptr, pwszName, pwszPublicId, pwszSystemId, pwszSubset))
    fun WriteDocType(pwszName: CValuesRef<*>?, pwszPublicId: CValuesRef<*>?, pwszSystemId: CValuesRef<*>?, pwszSubset: CValuesRef<*>?): Int = memScoped { WriteDocType(pwszName?.getPointer(this), pwszPublicId?.getPointer(this), pwszSystemId?.getPointer(this), pwszSubset?.getPointer(this)) }
    fun WriteElementString(pwszPrefix: CPointer<*>?, pwszLocalName: CPointer<*>?, pwszNamespaceUri: CPointer<*>?, pwszValue: CPointer<*>?): Int = checkHresult(abiIXmlWriter_13(ptr, pwszPrefix, pwszLocalName, pwszNamespaceUri, pwszValue))
    fun WriteElementString(pwszPrefix: CValuesRef<*>?, pwszLocalName: CValuesRef<*>?, pwszNamespaceUri: CValuesRef<*>?, pwszValue: CValuesRef<*>?): Int = memScoped { WriteElementString(pwszPrefix?.getPointer(this), pwszLocalName?.getPointer(this), pwszNamespaceUri?.getPointer(this), pwszValue?.getPointer(this)) }
    fun WriteEndDocument(): Int = checkHresult(abiIXmlWriter_14(ptr))
    fun WriteEndElement(): Int = checkHresult(abiIXmlWriter_15(ptr))
    fun WriteEntityRef(pwszName: CPointer<*>?): Int = checkHresult(abiIXmlWriter_16(ptr, pwszName))
    fun WriteEntityRef(pwszName: CValuesRef<*>?): Int = memScoped { WriteEntityRef(pwszName?.getPointer(this)) }
    fun WriteFullEndElement(): Int = checkHresult(abiIXmlWriter_17(ptr))
    fun WriteName(pwszName: CPointer<*>?): Int = checkHresult(abiIXmlWriter_18(ptr, pwszName))
    fun WriteName(pwszName: CValuesRef<*>?): Int = memScoped { WriteName(pwszName?.getPointer(this)) }
    fun WriteNmToken(pwszNmToken: CPointer<*>?): Int = checkHresult(abiIXmlWriter_19(ptr, pwszNmToken))
    fun WriteNmToken(pwszNmToken: CValuesRef<*>?): Int = memScoped { WriteNmToken(pwszNmToken?.getPointer(this)) }
    fun WriteNode(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriter_20(ptr, pReader, fWriteDefaultAttributes))
    fun WriteNode(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteNode(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteNodeShallow(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriter_21(ptr, pReader, fWriteDefaultAttributes))
    fun WriteNodeShallow(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteNodeShallow(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteProcessingInstruction(pwszName: CPointer<*>?, pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriter_22(ptr, pwszName, pwszText))
    fun WriteProcessingInstruction(pwszName: CValuesRef<*>?, pwszText: CValuesRef<*>?): Int = memScoped { WriteProcessingInstruction(pwszName?.getPointer(this), pwszText?.getPointer(this)) }
    fun WriteQualifiedName(pwszLocalName: CPointer<*>?, pwszNamespaceUri: CPointer<*>?): Int = checkHresult(abiIXmlWriter_23(ptr, pwszLocalName, pwszNamespaceUri))
    fun WriteQualifiedName(pwszLocalName: CValuesRef<*>?, pwszNamespaceUri: CValuesRef<*>?): Int = memScoped { WriteQualifiedName(pwszLocalName?.getPointer(this), pwszNamespaceUri?.getPointer(this)) }
    fun WriteRaw(pwszData: CPointer<*>?): Int = checkHresult(abiIXmlWriter_24(ptr, pwszData))
    fun WriteRaw(pwszData: CValuesRef<*>?): Int = memScoped { WriteRaw(pwszData?.getPointer(this)) }
    fun WriteRawChars(pwch: CPointer<*>?, cwch: UInt): Int = checkHresult(abiIXmlWriter_25(ptr, pwch, cwch))
    fun WriteRawChars(pwch: CValuesRef<*>?, cwch: UInt): Int = memScoped { WriteRawChars(pwch?.getPointer(this), cwch) }
    fun WriteStartDocument(standalone: Int): Int = checkHresult(abiIXmlWriter_26(ptr, standalone))
    fun WriteStartElement(pwszPrefix: CPointer<*>?, pwszLocalName: CPointer<*>?, pwszNamespaceUri: CPointer<*>?): Int = checkHresult(abiIXmlWriter_27(ptr, pwszPrefix, pwszLocalName, pwszNamespaceUri))
    fun WriteStartElement(pwszPrefix: CValuesRef<*>?, pwszLocalName: CValuesRef<*>?, pwszNamespaceUri: CValuesRef<*>?): Int = memScoped { WriteStartElement(pwszPrefix?.getPointer(this), pwszLocalName?.getPointer(this), pwszNamespaceUri?.getPointer(this)) }
    fun WriteString(pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriter_28(ptr, pwszText))
    fun WriteString(pwszText: CValuesRef<*>?): Int = memScoped { WriteString(pwszText?.getPointer(this)) }
    fun WriteSurrogateCharEntity(wchLow: UShort, wchHigh: UShort): Int = checkHresult(abiIXmlWriter_29(ptr, wchLow, wchHigh))
    fun WriteWhitespace(pwszWhitespace: CPointer<*>?): Int = checkHresult(abiIXmlWriter_30(ptr, pwszWhitespace))
    fun WriteWhitespace(pwszWhitespace: CValuesRef<*>?): Int = memScoped { WriteWhitespace(pwszWhitespace?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiIXmlWriter_31(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc88u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)
    }
}

interface IXmlWriterImpl {
    fun SetOutput(pOutput: COpaquePointer?): Int
    fun GetProperty(nProperty: UInt, ppValue: COpaquePointer?): Int
    fun SetProperty(nProperty: UInt, pValue: Long): Int
    fun WriteAttributes(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteAttributeString(pwszPrefix: COpaquePointer?, pwszLocalName: COpaquePointer?, pwszNamespaceUri: COpaquePointer?, pwszValue: COpaquePointer?): Int
    fun WriteCData(pwszText: COpaquePointer?): Int
    fun WriteCharEntity(wch: UShort): Int
    fun WriteChars(pwch: COpaquePointer?, cwch: UInt): Int
    fun WriteComment(pwszComment: COpaquePointer?): Int
    fun WriteDocType(pwszName: COpaquePointer?, pwszPublicId: COpaquePointer?, pwszSystemId: COpaquePointer?, pwszSubset: COpaquePointer?): Int
    fun WriteElementString(pwszPrefix: COpaquePointer?, pwszLocalName: COpaquePointer?, pwszNamespaceUri: COpaquePointer?, pwszValue: COpaquePointer?): Int
    fun WriteEndDocument(): Int
    fun WriteEndElement(): Int
    fun WriteEntityRef(pwszName: COpaquePointer?): Int
    fun WriteFullEndElement(): Int
    fun WriteName(pwszName: COpaquePointer?): Int
    fun WriteNmToken(pwszNmToken: COpaquePointer?): Int
    fun WriteNode(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteNodeShallow(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteProcessingInstruction(pwszName: COpaquePointer?, pwszText: COpaquePointer?): Int
    fun WriteQualifiedName(pwszLocalName: COpaquePointer?, pwszNamespaceUri: COpaquePointer?): Int
    fun WriteRaw(pwszData: COpaquePointer?): Int
    fun WriteRawChars(pwch: COpaquePointer?, cwch: UInt): Int
    fun WriteStartDocument(standalone: Int): Int
    fun WriteStartElement(pwszPrefix: COpaquePointer?, pwszLocalName: COpaquePointer?, pwszNamespaceUri: COpaquePointer?): Int
    fun WriteString(pwszText: COpaquePointer?): Int
    fun WriteSurrogateCharEntity(wchLow: UShort, wchHigh: UShort): Int
    fun WriteWhitespace(pwszWhitespace: COpaquePointer?): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7279fc88u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7279fc88u, 0x709du, 0x4095u, 0xb63d69fe4b0d9030uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).SetOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Long -> implemented(self) { (it as IXmlWriterImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterImpl).WriteAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteAttributeString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteCData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IXmlWriterImpl).WriteCharEntity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterImpl).WriteChars(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteDocType(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteElementString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteEndDocument() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteEndElement() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteEntityRef(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteFullEndElement() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteNmToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterImpl).WriteNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterImpl).WriteNodeShallow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteProcessingInstruction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteQualifiedName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteRaw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterImpl).WriteRawChars(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXmlWriterImpl).WriteStartDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteStartElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IXmlWriterImpl).WriteSurrogateCharEntity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).WriteWhitespace(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterImpl).Flush() } },
            ))
        }
    }
}

private fun abiIXmlWriterLite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXmlWriterLite_5(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIXmlWriterLite_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriterLite_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIXmlWriterLite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_9(self: COpaquePointer?, a0: UShort): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXmlWriterLite_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriterLite_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXmlWriterLite_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXmlWriterLite_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXmlWriterLite_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriterLite_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriterLite_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriterLite_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXmlWriterLite_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXmlWriterLite_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriterLite_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXmlWriterLite_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIXmlWriterLite_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_28(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIXmlWriterLite_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXmlWriterLite_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXmlWriterLite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOutput(pOutput: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_3(ptr, pOutput))
    fun SetOutput(pOutput: CValuesRef<*>?): Int = memScoped { SetOutput(pOutput?.getPointer(this)) }
    fun GetProperty(nProperty: UInt, ppValue: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_4(ptr, nProperty, ppValue))
    fun GetProperty(nProperty: UInt, ppValue: CValuesRef<*>?): Int = memScoped { GetProperty(nProperty, ppValue?.getPointer(this)) }
    fun SetProperty(nProperty: UInt, pValue: Long): Int = checkHresult(abiIXmlWriterLite_5(ptr, nProperty, pValue))
    fun WriteAttributes(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriterLite_6(ptr, pReader, fWriteDefaultAttributes))
    fun WriteAttributes(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteAttributes(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteAttributeString(pwszQName: CPointer<*>?, cwszQName: UInt, pwszValue: CPointer<*>?, cwszValue: UInt): Int = checkHresult(abiIXmlWriterLite_7(ptr, pwszQName, cwszQName, pwszValue, cwszValue))
    fun WriteAttributeString(pwszQName: CValuesRef<*>?, cwszQName: UInt, pwszValue: CValuesRef<*>?, cwszValue: UInt): Int = memScoped { WriteAttributeString(pwszQName?.getPointer(this), cwszQName, pwszValue?.getPointer(this), cwszValue) }
    fun WriteCData(pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_8(ptr, pwszText))
    fun WriteCData(pwszText: CValuesRef<*>?): Int = memScoped { WriteCData(pwszText?.getPointer(this)) }
    fun WriteCharEntity(wch: UShort): Int = checkHresult(abiIXmlWriterLite_9(ptr, wch))
    fun WriteChars(pwch: CPointer<*>?, cwch: UInt): Int = checkHresult(abiIXmlWriterLite_10(ptr, pwch, cwch))
    fun WriteChars(pwch: CValuesRef<*>?, cwch: UInt): Int = memScoped { WriteChars(pwch?.getPointer(this), cwch) }
    fun WriteComment(pwszComment: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_11(ptr, pwszComment))
    fun WriteComment(pwszComment: CValuesRef<*>?): Int = memScoped { WriteComment(pwszComment?.getPointer(this)) }
    fun WriteDocType(pwszName: CPointer<*>?, pwszPublicId: CPointer<*>?, pwszSystemId: CPointer<*>?, pwszSubset: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_12(ptr, pwszName, pwszPublicId, pwszSystemId, pwszSubset))
    fun WriteDocType(pwszName: CValuesRef<*>?, pwszPublicId: CValuesRef<*>?, pwszSystemId: CValuesRef<*>?, pwszSubset: CValuesRef<*>?): Int = memScoped { WriteDocType(pwszName?.getPointer(this), pwszPublicId?.getPointer(this), pwszSystemId?.getPointer(this), pwszSubset?.getPointer(this)) }
    fun WriteElementString(pwszQName: CPointer<*>?, cwszQName: UInt, pwszValue: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_13(ptr, pwszQName, cwszQName, pwszValue))
    fun WriteElementString(pwszQName: CValuesRef<*>?, cwszQName: UInt, pwszValue: CValuesRef<*>?): Int = memScoped { WriteElementString(pwszQName?.getPointer(this), cwszQName, pwszValue?.getPointer(this)) }
    fun WriteEndDocument(): Int = checkHresult(abiIXmlWriterLite_14(ptr))
    fun WriteEndElement(pwszQName: CPointer<*>?, cwszQName: UInt): Int = checkHresult(abiIXmlWriterLite_15(ptr, pwszQName, cwszQName))
    fun WriteEndElement(pwszQName: CValuesRef<*>?, cwszQName: UInt): Int = memScoped { WriteEndElement(pwszQName?.getPointer(this), cwszQName) }
    fun WriteEntityRef(pwszName: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_16(ptr, pwszName))
    fun WriteEntityRef(pwszName: CValuesRef<*>?): Int = memScoped { WriteEntityRef(pwszName?.getPointer(this)) }
    fun WriteFullEndElement(pwszQName: CPointer<*>?, cwszQName: UInt): Int = checkHresult(abiIXmlWriterLite_17(ptr, pwszQName, cwszQName))
    fun WriteFullEndElement(pwszQName: CValuesRef<*>?, cwszQName: UInt): Int = memScoped { WriteFullEndElement(pwszQName?.getPointer(this), cwszQName) }
    fun WriteName(pwszName: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_18(ptr, pwszName))
    fun WriteName(pwszName: CValuesRef<*>?): Int = memScoped { WriteName(pwszName?.getPointer(this)) }
    fun WriteNmToken(pwszNmToken: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_19(ptr, pwszNmToken))
    fun WriteNmToken(pwszNmToken: CValuesRef<*>?): Int = memScoped { WriteNmToken(pwszNmToken?.getPointer(this)) }
    fun WriteNode(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriterLite_20(ptr, pReader, fWriteDefaultAttributes))
    fun WriteNode(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteNode(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteNodeShallow(pReader: CPointer<*>?, fWriteDefaultAttributes: Int): Int = checkHresult(abiIXmlWriterLite_21(ptr, pReader, fWriteDefaultAttributes))
    fun WriteNodeShallow(pReader: CValuesRef<*>?, fWriteDefaultAttributes: Int): Int = memScoped { WriteNodeShallow(pReader?.getPointer(this), fWriteDefaultAttributes) }
    fun WriteProcessingInstruction(pwszName: CPointer<*>?, pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_22(ptr, pwszName, pwszText))
    fun WriteProcessingInstruction(pwszName: CValuesRef<*>?, pwszText: CValuesRef<*>?): Int = memScoped { WriteProcessingInstruction(pwszName?.getPointer(this), pwszText?.getPointer(this)) }
    fun WriteRaw(pwszData: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_23(ptr, pwszData))
    fun WriteRaw(pwszData: CValuesRef<*>?): Int = memScoped { WriteRaw(pwszData?.getPointer(this)) }
    fun WriteRawChars(pwch: CPointer<*>?, cwch: UInt): Int = checkHresult(abiIXmlWriterLite_24(ptr, pwch, cwch))
    fun WriteRawChars(pwch: CValuesRef<*>?, cwch: UInt): Int = memScoped { WriteRawChars(pwch?.getPointer(this), cwch) }
    fun WriteStartDocument(standalone: Int): Int = checkHresult(abiIXmlWriterLite_25(ptr, standalone))
    fun WriteStartElement(pwszQName: CPointer<*>?, cwszQName: UInt): Int = checkHresult(abiIXmlWriterLite_26(ptr, pwszQName, cwszQName))
    fun WriteStartElement(pwszQName: CValuesRef<*>?, cwszQName: UInt): Int = memScoped { WriteStartElement(pwszQName?.getPointer(this), cwszQName) }
    fun WriteString(pwszText: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_27(ptr, pwszText))
    fun WriteString(pwszText: CValuesRef<*>?): Int = memScoped { WriteString(pwszText?.getPointer(this)) }
    fun WriteSurrogateCharEntity(wchLow: UShort, wchHigh: UShort): Int = checkHresult(abiIXmlWriterLite_28(ptr, wchLow, wchHigh))
    fun WriteWhitespace(pwszWhitespace: CPointer<*>?): Int = checkHresult(abiIXmlWriterLite_29(ptr, pwszWhitespace))
    fun WriteWhitespace(pwszWhitespace: CValuesRef<*>?): Int = memScoped { WriteWhitespace(pwszWhitespace?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiIXmlWriterLite_30(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x862494c6u, 0x1310u, 0x4aadu, 0xb3cd2dbeebf670d3uL)
    }
}

interface IXmlWriterLiteImpl {
    fun SetOutput(pOutput: COpaquePointer?): Int
    fun GetProperty(nProperty: UInt, ppValue: COpaquePointer?): Int
    fun SetProperty(nProperty: UInt, pValue: Long): Int
    fun WriteAttributes(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteAttributeString(pwszQName: COpaquePointer?, cwszQName: UInt, pwszValue: COpaquePointer?, cwszValue: UInt): Int
    fun WriteCData(pwszText: COpaquePointer?): Int
    fun WriteCharEntity(wch: UShort): Int
    fun WriteChars(pwch: COpaquePointer?, cwch: UInt): Int
    fun WriteComment(pwszComment: COpaquePointer?): Int
    fun WriteDocType(pwszName: COpaquePointer?, pwszPublicId: COpaquePointer?, pwszSystemId: COpaquePointer?, pwszSubset: COpaquePointer?): Int
    fun WriteElementString(pwszQName: COpaquePointer?, cwszQName: UInt, pwszValue: COpaquePointer?): Int
    fun WriteEndDocument(): Int
    fun WriteEndElement(pwszQName: COpaquePointer?, cwszQName: UInt): Int
    fun WriteEntityRef(pwszName: COpaquePointer?): Int
    fun WriteFullEndElement(pwszQName: COpaquePointer?, cwszQName: UInt): Int
    fun WriteName(pwszName: COpaquePointer?): Int
    fun WriteNmToken(pwszNmToken: COpaquePointer?): Int
    fun WriteNode(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteNodeShallow(pReader: COpaquePointer?, fWriteDefaultAttributes: Int): Int
    fun WriteProcessingInstruction(pwszName: COpaquePointer?, pwszText: COpaquePointer?): Int
    fun WriteRaw(pwszData: COpaquePointer?): Int
    fun WriteRawChars(pwch: COpaquePointer?, cwch: UInt): Int
    fun WriteStartDocument(standalone: Int): Int
    fun WriteStartElement(pwszQName: COpaquePointer?, cwszQName: UInt): Int
    fun WriteString(pwszText: COpaquePointer?): Int
    fun WriteSurrogateCharEntity(wchLow: UShort, wchHigh: UShort): Int
    fun WriteWhitespace(pwszWhitespace: COpaquePointer?): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x862494c6u, 0x1310u, 0x4aadu, 0xb3cd2dbeebf670d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x862494c6u, 0x1310u, 0x4aadu, 0xb3cd2dbeebf670d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).SetOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Long -> implemented(self) { (it as IXmlWriterLiteImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterLiteImpl).WriteAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteAttributeString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteCData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IXmlWriterLiteImpl).WriteCharEntity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteChars(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteComment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteDocType(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteElementString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteEndDocument() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteEndElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteEntityRef(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteFullEndElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteNmToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterLiteImpl).WriteNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXmlWriterLiteImpl).WriteNodeShallow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteProcessingInstruction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteRaw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteRawChars(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXmlWriterLiteImpl).WriteStartDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXmlWriterLiteImpl).WriteStartElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IXmlWriterLiteImpl).WriteSurrogateCharEntity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).WriteWhitespace(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXmlWriterLiteImpl).Flush() } },
            ))
        }
    }
}

typealias XmlConformanceLevel = Int

const val XmlConformanceLevel_Auto: Int = 0

const val XmlConformanceLevel_Fragment: Int = 1

const val XmlConformanceLevel_Document: Int = 2

const val _XmlConformanceLevel_Last: Int = 2

typealias XmlError = Int

const val MX_E_MX: Int = -1072894464

const val MX_E_INPUTEND: Int = -1072894463

const val MX_E_ENCODING: Int = -1072894462

const val MX_E_ENCODINGSWITCH: Int = -1072894461

const val MX_E_ENCODINGSIGNATURE: Int = -1072894460

const val WC_E_WC: Int = -1072894432

const val WC_E_WHITESPACE: Int = -1072894431

const val WC_E_SEMICOLON: Int = -1072894430

const val WC_E_GREATERTHAN: Int = -1072894429

const val WC_E_QUOTE: Int = -1072894428

const val WC_E_EQUAL: Int = -1072894427

const val WC_E_LESSTHAN: Int = -1072894426

const val WC_E_HEXDIGIT: Int = -1072894425

const val WC_E_DIGIT: Int = -1072894424

const val WC_E_LEFTBRACKET: Int = -1072894423

const val WC_E_LEFTPAREN: Int = -1072894422

const val WC_E_XMLCHARACTER: Int = -1072894421

const val WC_E_NAMECHARACTER: Int = -1072894420

const val WC_E_SYNTAX: Int = -1072894419

const val WC_E_CDSECT: Int = -1072894418

const val WC_E_COMMENT: Int = -1072894417

const val WC_E_CONDSECT: Int = -1072894416

const val WC_E_DECLATTLIST: Int = -1072894415

const val WC_E_DECLDOCTYPE: Int = -1072894414

const val WC_E_DECLELEMENT: Int = -1072894413

const val WC_E_DECLENTITY: Int = -1072894412

const val WC_E_DECLNOTATION: Int = -1072894411

const val WC_E_NDATA: Int = -1072894410

const val WC_E_PUBLIC: Int = -1072894409

const val WC_E_SYSTEM: Int = -1072894408

const val WC_E_NAME: Int = -1072894407

const val WC_E_ROOTELEMENT: Int = -1072894406

const val WC_E_ELEMENTMATCH: Int = -1072894405

const val WC_E_UNIQUEATTRIBUTE: Int = -1072894404

const val WC_E_TEXTXMLDECL: Int = -1072894403

const val WC_E_LEADINGXML: Int = -1072894402

const val WC_E_TEXTDECL: Int = -1072894401

const val WC_E_XMLDECL: Int = -1072894400

const val WC_E_ENCNAME: Int = -1072894399

const val WC_E_PUBLICID: Int = -1072894398

const val WC_E_PESINTERNALSUBSET: Int = -1072894397

const val WC_E_PESBETWEENDECLS: Int = -1072894396

const val WC_E_NORECURSION: Int = -1072894395

const val WC_E_ENTITYCONTENT: Int = -1072894394

const val WC_E_UNDECLAREDENTITY: Int = -1072894393

const val WC_E_PARSEDENTITY: Int = -1072894392

const val WC_E_NOEXTERNALENTITYREF: Int = -1072894391

const val WC_E_PI: Int = -1072894390

const val WC_E_SYSTEMID: Int = -1072894389

const val WC_E_QUESTIONMARK: Int = -1072894388

const val WC_E_CDSECTEND: Int = -1072894387

const val WC_E_MOREDATA: Int = -1072894386

const val WC_E_DTDPROHIBITED: Int = -1072894385

const val WC_E_INVALIDXMLSPACE: Int = -1072894384

const val NC_E_NC: Int = -1072894368

const val NC_E_QNAMECHARACTER: Int = -1072894367

const val NC_E_QNAMECOLON: Int = -1072894366

const val NC_E_NAMECOLON: Int = -1072894365

const val NC_E_DECLAREDPREFIX: Int = -1072894364

const val NC_E_UNDECLAREDPREFIX: Int = -1072894363

const val NC_E_EMPTYURI: Int = -1072894362

const val NC_E_XMLPREFIXRESERVED: Int = -1072894361

const val NC_E_XMLNSPREFIXRESERVED: Int = -1072894360

const val NC_E_XMLURIRESERVED: Int = -1072894359

const val NC_E_XMLNSURIRESERVED: Int = -1072894358

const val SC_E_SC: Int = -1072894336

const val SC_E_MAXELEMENTDEPTH: Int = -1072894335

const val SC_E_MAXENTITYEXPANSION: Int = -1072894334

const val WR_E_WR: Int = -1072894208

const val WR_E_NONWHITESPACE: Int = -1072894207

const val WR_E_NSPREFIXDECLARED: Int = -1072894206

const val WR_E_NSPREFIXWITHEMPTYNSURI: Int = -1072894205

const val WR_E_DUPLICATEATTRIBUTE: Int = -1072894204

const val WR_E_XMLNSPREFIXDECLARATION: Int = -1072894203

const val WR_E_XMLPREFIXDECLARATION: Int = -1072894202

const val WR_E_XMLURIDECLARATION: Int = -1072894201

const val WR_E_XMLNSURIDECLARATION: Int = -1072894200

const val WR_E_NAMESPACEUNDECLARED: Int = -1072894199

const val WR_E_INVALIDXMLSPACE: Int = -1072894198

const val WR_E_INVALIDACTION: Int = -1072894197

const val WR_E_INVALIDSURROGATEPAIR: Int = -1072894196

const val XML_E_INVALID_DECIMAL: Int = -1072898019

const val XML_E_INVALID_HEXIDECIMAL: Int = -1072898018

const val XML_E_INVALID_UNICODE: Int = -1072898017

const val XML_E_INVALIDENCODING: Int = -1072897938

typealias XmlNodeType = Int

const val XmlNodeType_None: Int = 0

const val XmlNodeType_Element: Int = 1

const val XmlNodeType_Attribute: Int = 2

const val XmlNodeType_Text: Int = 3

const val XmlNodeType_CDATA: Int = 4

const val XmlNodeType_ProcessingInstruction: Int = 7

const val XmlNodeType_Comment: Int = 8

const val XmlNodeType_DocumentType: Int = 10

const val XmlNodeType_Whitespace: Int = 13

const val XmlNodeType_EndElement: Int = 15

const val XmlNodeType_XmlDeclaration: Int = 17

const val _XmlNodeType_Last: Int = 17

typealias XmlReadState = Int

const val XmlReadState_Initial: Int = 0

const val XmlReadState_Interactive: Int = 1

const val XmlReadState_Error: Int = 2

const val XmlReadState_EndOfFile: Int = 3

const val XmlReadState_Closed: Int = 4

typealias XmlReaderProperty = Int

const val XmlReaderProperty_MultiLanguage: Int = 0

const val XmlReaderProperty_ConformanceLevel: Int = 1

const val XmlReaderProperty_RandomAccess: Int = 2

const val XmlReaderProperty_XmlResolver: Int = 3

const val XmlReaderProperty_DtdProcessing: Int = 4

const val XmlReaderProperty_ReadState: Int = 5

const val XmlReaderProperty_MaxElementDepth: Int = 6

const val XmlReaderProperty_MaxEntityExpansion: Int = 7

const val _XmlReaderProperty_Last: Int = 7

typealias XmlStandalone = Int

const val XmlStandalone_Omit: Int = 0

const val XmlStandalone_Yes: Int = 1

const val XmlStandalone_No: Int = 2

const val _XmlStandalone_Last: Int = 2

typealias XmlWriterProperty = Int

const val XmlWriterProperty_MultiLanguage: Int = 0

const val XmlWriterProperty_Indent: Int = 1

const val XmlWriterProperty_ByteOrderMark: Int = 2

const val XmlWriterProperty_OmitXmlDeclaration: Int = 3

const val XmlWriterProperty_ConformanceLevel: Int = 4

const val XmlWriterProperty_CompactEmptyElement: Int = 5

const val _XmlWriterProperty_Last: Int = 5

