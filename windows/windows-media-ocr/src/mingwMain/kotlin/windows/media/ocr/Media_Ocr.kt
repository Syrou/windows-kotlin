@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.ocr

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_OcrResult: CValue<GUID> get() = guidOf(0xc7d7118eu, 0xae36u, 0x59c0u, 0xac767badee711c8buL)

private fun abiIOcrEngine_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOcrEngine_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOcrEngineStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Language: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)

private fun abiIVectorView_1_6_14662(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14663(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Language(ptr: COpaquePointer) : ComVector<windows.globalization.Language?>(ptr) {
    override operator fun get(index: UInt): windows.globalization.Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14662(ptr, index, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14663(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)
    }
}

private fun abiIOcrEngineStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOcrEngineStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOcrEngineStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOcrEngineStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OcrEngine(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun recognizeAsync(bitmap: windows.graphics.imaging.SoftwareBitmap?): windows.media.ocr.OcrResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOcrEngine_6(ptr, bitmap?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x989c1371u, 0x444au, 0x5e7eu, 0xb1979eaaf9d2829auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.ocr.OcrResult(it) }
            }
        }
    }
    val recognizerLanguage: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrEngine_7(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a14bc41u, 0x5b76u, 0x3140u, 0xb6808825562683acuL)
        val maxImageDimension: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIOcrEngineStatics_6(factory("Windows.Media.Ocr.OcrEngine", guidOf(0x5bffa85au, 0x3384u, 0x3540u, 0x9940699120d428a8uL)), out.ptr))
            out.value
        }
    
        val availableRecognizerLanguages: windows.media.ocr.IVectorView_Language? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOcrEngineStatics_7(factory("Windows.Media.Ocr.OcrEngine", guidOf(0x5bffa85au, 0x3384u, 0x3540u, 0x9940699120d428a8uL)), out.ptr))
            out.value?.let { windows.media.ocr.IVectorView_Language(it) }
        }
    
        fun isLanguageSupported(language: windows.globalization.Language?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIOcrEngineStatics_8(factory("Windows.Media.Ocr.OcrEngine", guidOf(0x5bffa85au, 0x3384u, 0x3540u, 0x9940699120d428a8uL)), language?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun tryCreateFromLanguage(language: windows.globalization.Language?): windows.media.ocr.OcrEngine? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOcrEngineStatics_9(factory("Windows.Media.Ocr.OcrEngine", guidOf(0x5bffa85au, 0x3384u, 0x3540u, 0x9940699120d428a8uL)), language?.ptr, out.ptr))
            out.value?.let { windows.media.ocr.OcrEngine(it) }
        }
    
        fun tryCreateFromUserProfileLanguages(): windows.media.ocr.OcrEngine? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOcrEngineStatics_10(factory("Windows.Media.Ocr.OcrEngine", guidOf(0x5bffa85au, 0x3384u, 0x3540u, 0x9940699120d428a8uL)), out.ptr))
            out.value?.let { windows.media.ocr.OcrEngine(it) }
        }
    
    }
}

val IID_IVectorView_OcrWord: CValue<GUID> get() = guidOf(0x805a60c7u, 0xdf4fu, 0x527cu, 0x86b2e29e439a83d2uL)

class IVectorView_OcrWord(ptr: COpaquePointer) : ComVector<windows.media.ocr.OcrWord?>(ptr) {
    override operator fun get(index: UInt): windows.media.ocr.OcrWord? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14662(ptr, index, out.ptr))
        out.value?.let { windows.media.ocr.OcrWord(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14663(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x805a60c7u, 0xdf4fu, 0x527cu, 0x86b2e29e439a83d2uL)
    }
}

private fun abiIOcrLine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOcrLine_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OcrLine(ptr: COpaquePointer) : Inspectable(ptr) {
    val words: windows.media.ocr.IVectorView_OcrWord? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrLine_6(ptr, out.ptr))
        out.value?.let { windows.media.ocr.IVectorView_OcrWord(it) }
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrLine_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43a16fu, 0xe31fu, 0x3a24u, 0x899cd444bd088124uL)
    }
}

val IID_IVectorView_OcrLine: CValue<GUID> get() = guidOf(0x60c76eacu, 0x8875u, 0x5ddbu, 0xa19b65a3936279eauL)

class IVectorView_OcrLine(ptr: COpaquePointer) : ComVector<windows.media.ocr.OcrLine?>(ptr) {
    override operator fun get(index: UInt): windows.media.ocr.OcrLine? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14662(ptr, index, out.ptr))
        out.value?.let { windows.media.ocr.OcrLine(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14663(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60c76eacu, 0x8875u, 0x5ddbu, 0xa19b65a3936279eauL)
    }
}

private fun abiIOcrResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_14671(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_14671(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIOcrResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOcrResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OcrResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val lines: windows.media.ocr.IVectorView_OcrLine? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrResult_6(ptr, out.ptr))
        out.value?.let { windows.media.ocr.IVectorView_OcrLine(it) }
    }
    val textAngle: windows.media.ocr.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrResult_7(ptr, out.ptr))
        out.value?.let { windows.media.ocr.IReference_Double(it) }
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrResult_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bd235b2u, 0x175bu, 0x3d6au, 0x92e2388c206e2f63uL)
    }
}

private fun abiIOcrWord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOcrWord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OcrWord(ptr: COpaquePointer) : Inspectable(ptr) {
    val boundingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIOcrWord_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOcrWord_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c2a477au, 0x5cd9u, 0x3525u, 0xba2a23d1e0a68a1duL)
    }
}

