@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.data.pdf

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPdfDocument_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPdfDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PdfDocument: CValue<GUID> get() = guidOf(0xd6b166ecu, 0x99au, 0x5ee2u, 0xad2ef4c88614aabbuL)

private fun abiIPdfDocumentStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPdfDocumentStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPdfDocumentStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPdfDocumentStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PdfDocument(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getPage(pageIndex: UInt): windows.data.pdf.PdfPage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdfDocument_6(ptr, pageIndex, out.ptr))
        out.value?.let { windows.data.pdf.PdfPage(it) }
    }
    val pageCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPdfDocument_7(ptr, out.ptr))
        out.value
    }
    val isPasswordProtected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPdfDocument_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7ebeddu, 0x80fau, 0x4089u, 0x846e81b77ff5a86cuL)
        suspend fun loadFromFileAsync(file: Inspectable?): windows.data.pdf.PdfDocument? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPdfDocumentStatics_6(factory("Windows.Data.Pdf.PdfDocument", guidOf(0x433a0b5fu, 0xc007u, 0x4788u, 0x90f208143d922599uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d4950b3u, 0x629du, 0x5d7du, 0x84cc04c0dcf7942buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.data.pdf.PdfDocument(it) }
                }
            }
        }
    
        suspend fun loadFromFileAsync(file: Inspectable?, password: String): windows.data.pdf.PdfDocument? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val h1 = hstringOf(password)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPdfDocumentStatics_7(factory("Windows.Data.Pdf.PdfDocument", guidOf(0x433a0b5fu, 0xc007u, 0x4788u, 0x90f208143d922599uL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d4950b3u, 0x629du, 0x5d7du, 0x84cc04c0dcf7942buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.data.pdf.PdfDocument(it) }
                }
            }
        }
    
        suspend fun loadFromStreamAsync(inputStream: Inspectable?): windows.data.pdf.PdfDocument? {
            val operation = memScoped {
                val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPdfDocumentStatics_8(factory("Windows.Data.Pdf.PdfDocument", guidOf(0x433a0b5fu, 0xc007u, 0x4788u, 0x90f208143d922599uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d4950b3u, 0x629du, 0x5d7du, 0x84cc04c0dcf7942buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.data.pdf.PdfDocument(it) }
                }
            }
        }
    
        suspend fun loadFromStreamAsync(inputStream: Inspectable?, password: String): windows.data.pdf.PdfDocument? {
            val operation = memScoped {
                val q0 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val h1 = hstringOf(password)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPdfDocumentStatics_9(factory("Windows.Data.Pdf.PdfDocument", guidOf(0x433a0b5fu, 0xc007u, 0x4788u, 0x90f208143d922599uL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d4950b3u, 0x629du, 0x5d7du, 0x84cc04c0dcf7942buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.data.pdf.PdfDocument(it) }
                }
            }
        }
    
    }
}

private fun abiIPdfPage_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPdfPage_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPdfPage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_4646(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PdfPage(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun renderToStreamAsync(outputStream: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPdfPage_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun renderToStreamAsync(outputStream: Inspectable?, options: windows.data.pdf.PdfPageRenderOptions?): Unit {
        val operation = memScoped {
            val q0 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPdfPage_7(ptr, q0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun preparePageAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPdfPage_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val index: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPdfPage_9(ptr, out.ptr))
        out.value
    }
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPdfPage_10(ptr, out))
        windows.foundation.Size.read(out)
    }
    val dimensions: windows.data.pdf.PdfPageDimensions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPdfPage_11(ptr, out.ptr))
        out.value?.let { windows.data.pdf.PdfPageDimensions(it) }
    }
    val rotation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPdfPage_12(ptr, out.ptr))
        out.value
    }
    val preferredZoom: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPdfPage_13(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4646(query(this@PdfPage.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9db4b0c8u, 0x5320u, 0x4cfcu, 0xad76493fdad0e594uL)
    }
}

private fun abiIPdfPageDimensions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageDimensions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageDimensions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageDimensions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageDimensions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PdfPageDimensions(ptr: COpaquePointer) : Inspectable(ptr) {
    val mediaBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageDimensions_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val cropBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageDimensions_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val bleedBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageDimensions_8(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val trimBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageDimensions_9(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val artBox: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageDimensions_10(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22170471u, 0x313eu, 0x44e8u, 0x835d63a3e7624a10uL)
    }
}

private fun abiIPdfPageRenderOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageRenderOptions_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPdfPageRenderOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageRenderOptions_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPdfPageRenderOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageRenderOptions_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPdfPageRenderOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageRenderOptions_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPdfPageRenderOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPdfPageRenderOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PdfPageRenderOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Data.Pdf.PdfPageRenderOptions"))
    var sourceRect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPdfPageRenderOptions_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIPdfPageRenderOptions_7(ptr, byValue(s0, 16L)))
        }
    var destinationWidth: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPdfPageRenderOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPdfPageRenderOptions_9(ptr, value))
        }
    var destinationHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPdfPageRenderOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPdfPageRenderOptions_11(ptr, value))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPdfPageRenderOptions_12(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPdfPageRenderOptions_13(ptr, byValue(s0, 4L)))
        }
    var isIgnoringHighContrast: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPdfPageRenderOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPdfPageRenderOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c98056fu, 0xb7cfu, 0x4c29u, 0x9a0452d90267f425uL)
    }
}

object PdfPageRotation {
    const val Normal: Int = 0
    const val Rotate90: Int = 1
    const val Rotate180: Int = 2
    const val Rotate270: Int = 3
}

