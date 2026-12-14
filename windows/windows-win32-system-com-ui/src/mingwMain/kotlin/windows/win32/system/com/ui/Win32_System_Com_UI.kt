@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.ui

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDummyHICONIncluder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDummyHICONIncluder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Dummy(h1: CPointer<*>?, h2: CPointer<*>?): Int = checkHresult(abiIDummyHICONIncluder_3(ptr, h1, h2))
    fun Dummy(h1: CValuesRef<*>?, h2: CValuesRef<*>?): Int = memScoped { Dummy(h1?.getPointer(this), h2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x947990deu, 0xcc28u, 0x11d2u, 0xa0f700805f858fb1uL)
    }
}

interface IDummyHICONIncluderImpl {
    fun Dummy(h1: COpaquePointer?, h2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x947990deu, 0xcc28u, 0x11d2u, 0xa0f700805f858fb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x947990deu, 0xcc28u, 0x11d2u, 0xa0f700805f858fb1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDummyHICONIncluderImpl).Dummy(a0, a1) } },
            ))
        }
    }
}

private fun abiIThumbnailExtractor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIThumbnailExtractor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IThumbnailExtractor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ExtractThumbnail(pStg: CPointer<*>?, ulLength: UInt, ulHeight: UInt, pulOutputLength: CPointer<*>?, pulOutputHeight: CPointer<*>?, phOutputBitmap: CPointer<*>?): Int = checkHresult(abiIThumbnailExtractor_3(ptr, pStg, ulLength, ulHeight, pulOutputLength, pulOutputHeight, phOutputBitmap))
    fun ExtractThumbnail(pStg: CValuesRef<*>?, ulLength: UInt, ulHeight: UInt, pulOutputLength: CValuesRef<*>?, pulOutputHeight: CValuesRef<*>?, phOutputBitmap: CValuesRef<*>?): Int = memScoped { ExtractThumbnail(pStg?.getPointer(this), ulLength, ulHeight, pulOutputLength?.getPointer(this), pulOutputHeight?.getPointer(this), phOutputBitmap?.getPointer(this)) }
    fun OnFileUpdated(pStg: CPointer<*>?): Int = checkHresult(abiIThumbnailExtractor_4(ptr, pStg))
    fun OnFileUpdated(pStg: CValuesRef<*>?): Int = memScoped { OnFileUpdated(pStg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x969dc708u, 0x5c76u, 0x11d1u, 0x8d860000f804b057uL)
    }
}

interface IThumbnailExtractorImpl {
    fun ExtractThumbnail(pStg: COpaquePointer?, ulLength: UInt, ulHeight: UInt, pulOutputLength: COpaquePointer?, pulOutputHeight: COpaquePointer?, phOutputBitmap: COpaquePointer?): Int
    fun OnFileUpdated(pStg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x969dc708u, 0x5c76u, 0x11d1u, 0x8d860000f804b057uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x969dc708u, 0x5c76u, 0x11d1u, 0x8d860000f804b057uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IThumbnailExtractorImpl).ExtractThumbnail(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IThumbnailExtractorImpl).OnFileUpdated(a0) } },
            ))
        }
    }
}

