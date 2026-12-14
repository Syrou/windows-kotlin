@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.data.text

import kotlinx.cinterop.*
import windows.runtime.*

object AlternateNormalizationFormat {
    const val NotNormalized: Int = 0
    const val Number: Int = 1
    const val Currency: Int = 3
    const val Date: Int = 4
    const val Time: Int = 5
}

private fun abiIAlternateWordForm_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class TextSegment(val startPosition: UInt, val length: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = startPosition
        fieldAt<UIntVar>(memory, 4L).value = length
    }

    companion object {
        fun read(memory: COpaquePointer): TextSegment = TextSegment(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiIAlternateWordForm_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlternateWordForm_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AlternateWordForm(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceTextSegment: windows.data.text.TextSegment get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAlternateWordForm_6(ptr, out))
        windows.data.text.TextSegment.read(out)
    }
    val alternateText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAlternateWordForm_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val normalizationFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAlternateWordForm_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47396c1eu, 0x51b9u, 0x4207u, 0x9146248e636a1d1duL)
    }
}

private fun abiISelectableWordSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectableWordSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SelectableWordSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectableWordSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sourceTextSegment: windows.data.text.TextSegment get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISelectableWordSegment_7(ptr, out))
        windows.data.text.TextSegment.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x916a4cb7u, 0x8aa7u, 0x4c78u, 0xb3745dedb752e60buL)
    }
}

private fun abiISelectableWordsSegmenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectableWordsSegmenter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IVectorView_SelectableWordSegment: CValue<GUID> get() = guidOf(0x33f90a72u, 0x86f4u, 0x5027u, 0xb50a6939a1f9d560uL)

private fun abiIVectorView_1_6_4669(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4670(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SelectableWordSegment(ptr: COpaquePointer) : ComVector<windows.data.text.SelectableWordSegment?>(ptr) {
    override operator fun get(index: UInt): windows.data.text.SelectableWordSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out.ptr))
        out.value?.let { windows.data.text.SelectableWordSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33f90a72u, 0x86f4u, 0x5027u, 0xb50a6939a1f9d560uL)
    }
}

private fun abiISelectableWordsSegmenter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterator_SelectableWordSegment: CValue<GUID> get() = guidOf(0xa5842459u, 0x147du, 0x5a88u, 0x8f23a3398afd8a85uL)

private fun abiIIterator_1_6_4672(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_4673(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_4674(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_SelectableWordSegment(ptr: COpaquePointer) : ComIterator<windows.data.text.SelectableWordSegment?>(ptr) {
    override val current: windows.data.text.SelectableWordSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4672(ptr, out.ptr))
        out.value?.let { windows.data.text.SelectableWordSegment(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4673(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4674(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5842459u, 0x147du, 0x5a88u, 0x8f23a3398afd8a85uL)
    }
}

private fun abiIIterable_1_6_4675(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_SelectableWordSegment(ptr: COpaquePointer) : ComIterable<windows.data.text.SelectableWordSegment?>(ptr) {
    override fun first(): windows.data.text.IIterator_SelectableWordSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4675(ptr, out.ptr))
        out.value?.let { windows.data.text.IIterator_SelectableWordSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784b0cecu, 0x1348u, 0x5334u, 0x91e52e013294e211uL)
    }
}

private fun abiISelectableWordsSegmenter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISelectableWordsSegmenterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SelectableWordsSegmenter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(language: String) : this(newSelectableWordsSegmenter0(language))
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectableWordsSegmenter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getTokenAt(text: String, startIndex: UInt): windows.data.text.SelectableWordSegment? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectableWordsSegmenter_7(ptr, h0, startIndex, out.ptr))
        out.value?.let { windows.data.text.SelectableWordSegment(it) }
    }
    fun getTokens(text: String): windows.data.text.IVectorView_SelectableWordSegment? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISelectableWordsSegmenter_8(ptr, h0, out.ptr))
        out.value?.let { windows.data.text.IVectorView_SelectableWordSegment(it) }
    }
    fun tokenize(text: String, startIndex: UInt, handler0: (windows.data.text.IIterable_SelectableWordSegment?, windows.data.text.IIterable_SelectableWordSegment?) -> Unit): Unit = memScoped {
        val h0 = hstringOf(text)
        val d2 = delegate2(guidOf(0x3a3dfc9cu, 0xaedeu, 0x4dc7u, 0x9e6c41c044bd3592uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.data.text.IIterable_SelectableWordSegment(it) }
            val p1 = lent(a1) { windows.data.text.IIterable_SelectableWordSegment(it) }
            handler0(p0, p1)
            p0?.release()
            p1?.release()
        }
        defer { releaseRef(d2) }
        checkHresult(abiISelectableWordsSegmenter_9(ptr, h0, startIndex, d2))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6dc31e7u, 0x4b13u, 0x45c5u, 0x88977d71269e085duL)
    }
}

private fun newSelectableWordsSegmenter0(language: String): COpaquePointer = memScoped {
    val h0 = hstringOf(language)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISelectableWordsSegmenterFactory_6(factory("Windows.Data.Text.SelectableWordsSegmenter", guidOf(0x8c7a7648u, 0x6057u, 0x4339u, 0xbc70f210010a4150uL)), h0, out.ptr))
    out.value!!
}

val IID_IVectorView_TextSegment: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)

class IVectorView_TextSegment(ptr: COpaquePointer) : ComVector<windows.data.text.TextSegment>(ptr) {
    override operator fun get(index: UInt): windows.data.text.TextSegment = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out))
        windows.data.text.TextSegment.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)
    }
}

private fun abiISemanticTextQuery_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISemanticTextQuery_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISemanticTextQueryFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISemanticTextQueryFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SemanticTextQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(aqsFilter: String) : this(newSemanticTextQuery0(aqsFilter))
    constructor(aqsFilter: String, filterLanguage: String) : this(newSemanticTextQuery1(aqsFilter, filterLanguage))
    fun find(content: String): windows.data.text.IVectorView_TextSegment? = memScoped {
        val h0 = hstringOf(content)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISemanticTextQuery_6(ptr, h0, out.ptr))
        out.value?.let { windows.data.text.IVectorView_TextSegment(it) }
    }
    fun findInProperty(propertyContent: String, propertyName: String): windows.data.text.IVectorView_TextSegment? = memScoped {
        val h0 = hstringOf(propertyContent)
        val h1 = hstringOf(propertyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISemanticTextQuery_7(ptr, h0, h1, out.ptr))
        out.value?.let { windows.data.text.IVectorView_TextSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a1cab51u, 0x1fb2u, 0x4909u, 0x80b835731a2b3e7fuL)
    }
}

private fun newSemanticTextQuery0(aqsFilter: String): COpaquePointer = memScoped {
    val h0 = hstringOf(aqsFilter)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISemanticTextQueryFactory_6(factory("Windows.Data.Text.SemanticTextQuery", guidOf(0x238c0503u, 0xf995u, 0x4587u, 0x8777a2b7d80acfefuL)), h0, out.ptr))
    out.value!!
}

private fun newSemanticTextQuery1(aqsFilter: String, filterLanguage: String): COpaquePointer = memScoped {
    val h0 = hstringOf(aqsFilter)
    val h1 = hstringOf(filterLanguage)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISemanticTextQueryFactory_7(factory("Windows.Data.Text.SemanticTextQuery", guidOf(0x238c0503u, 0xf995u, 0x4587u, 0x8777a2b7d80acfefuL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiITextConversionGenerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConversionGenerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_String: CValue<GUID> get() = guidOf(0x2f92b529u, 0x119bu, 0x575au, 0xa4193904b4e41af2uL)

private fun abiITextConversionGenerator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiITextConversionGenerator_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiITextConversionGeneratorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TextConversionGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageTag: String) : this(newTextConversionGenerator0(languageTag))
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextConversionGenerator_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val languageAvailableButNotInstalled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextConversionGenerator_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getCandidatesAsync(input: String): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextConversionGenerator_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }
    suspend fun getCandidatesAsync(input: String, maxCandidates: UInt): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextConversionGenerator_9(ptr, h0, maxCandidates, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3606a5eu, 0x2aa9u, 0x4ab6u, 0xaf8ba562b63a8992uL)
    }
}

private fun newTextConversionGenerator0(languageTag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageTag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITextConversionGeneratorFactory_6(factory("Windows.Data.Text.TextConversionGenerator", guidOf(0xfcaa3781u, 0x3083u, 0x49abu, 0xbe1556dfbbb74d6fuL)), h0, out.ptr))
    out.value!!
}

private fun abiITextPhoneme_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPhoneme_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextPhoneme(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPhoneme_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val readingText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPhoneme_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9362a40au, 0x9b7au, 0x4569u, 0x94cfd84f2f38cf9buL)
    }
}

private fun abiITextPredictionGenerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPredictionGenerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPredictionGenerator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextPredictionGenerator_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4672(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4673(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4674(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.data.text.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4675(ptr, out.ptr))
        out.value?.let { windows.data.text.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiITextPredictionGenerator2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiITextPredictionGenerator2_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiITextPredictionGenerator2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPredictionGenerator2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPredictionGeneratorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TextPredictionGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageTag: String) : this(newTextPredictionGenerator0(languageTag))
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextPredictionGenerator_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val languageAvailableButNotInstalled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextPredictionGenerator_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun getCandidatesAsync(input: String): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextPredictionGenerator_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }
    suspend fun getCandidatesAsync(input: String, maxCandidates: UInt): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextPredictionGenerator_9(ptr, h0, maxCandidates, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }
    suspend fun getCandidatesAsync(input: String, maxCandidates: UInt, predictionOptions: UInt, previousStrings: Inspectable?): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val q3 = previousStrings?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextPredictionGenerator2_6(query(this@TextPredictionGenerator.ptr, guidOf(0xb84723b8u, 0x2c77u, 0x486au, 0x900aa3453eedc15duL)), h0, maxCandidates, predictionOptions, q3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }
    suspend fun getNextWordCandidatesAsync(maxCandidates: UInt, previousStrings: Inspectable?): windows.data.text.IVectorView_String? {
        val operation = memScoped {
            val q1 = previousStrings?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextPredictionGenerator2_7(query(this@TextPredictionGenerator.ptr, guidOf(0xb84723b8u, 0x2c77u, 0x486au, 0x900aa3453eedc15duL)), maxCandidates, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7c7899beu, 0x5f2eu, 0x5bf3u, 0xade5ad98b772c7cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_String(it) }
            }
        }
    }
    var inputScope: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextPredictionGenerator2_8(query(this@TextPredictionGenerator.ptr, guidOf(0xb84723b8u, 0x2c77u, 0x486au, 0x900aa3453eedc15duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextPredictionGenerator2_9(query(this@TextPredictionGenerator.ptr, guidOf(0xb84723b8u, 0x2c77u, 0x486au, 0x900aa3453eedc15duL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eacab07u, 0xabf1u, 0x4cb6u, 0x9d9e326f2b468756uL)
    }
}

private fun newTextPredictionGenerator0(languageTag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageTag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITextPredictionGeneratorFactory_6(factory("Windows.Data.Text.TextPredictionGenerator", guidOf(0x7257b416u, 0x8ba2u, 0x4751u, 0x9d309d85435653a2uL)), h0, out.ptr))
    out.value!!
}

object TextPredictionOptions {
    const val None: Int = 0
    const val Predictions: Int = 1
    const val Corrections: Int = 2
}

private fun abiITextReverseConversionGenerator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextReverseConversionGenerator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiITextReverseConversionGenerator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_TextPhoneme: CValue<GUID> get() = guidOf(0x6bc3019du, 0xdd10u, 0x5510u, 0xb164808c232b7d64uL)

private fun abiITextReverseConversionGenerator2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_TextPhoneme(ptr: COpaquePointer) : ComVector<windows.data.text.TextPhoneme?>(ptr) {
    override operator fun get(index: UInt): windows.data.text.TextPhoneme? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out.ptr))
        out.value?.let { windows.data.text.TextPhoneme(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfc6e66du, 0x5e2au, 0x582du, 0x8b6dfbf71cf3d0ebuL)
    }
}

private fun abiITextReverseConversionGeneratorFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TextReverseConversionGenerator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageTag: String) : this(newTextReverseConversionGenerator0(languageTag))
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextReverseConversionGenerator_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val languageAvailableButNotInstalled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextReverseConversionGenerator_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun convertBackAsync(input: String): String {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextReverseConversionGenerator_8(ptr, h0, out.ptr))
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
    suspend fun getPhonemesAsync(input: String): windows.data.text.IVectorView_TextPhoneme? {
        val operation = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITextReverseConversionGenerator2_6(query(this@TextReverseConversionGenerator.ptr, guidOf(0x1aafd2ecu, 0x85d6u, 0x46fdu, 0x828a3a4830fa6e18uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x83e14307u, 0xbe1u, 0x5560u, 0x8bfc291095cf6d30uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.data.text.IVectorView_TextPhoneme(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51e7f514u, 0x9c51u, 0x4d86u, 0xae1bb498fbad8313uL)
    }
}

private fun newTextReverseConversionGenerator0(languageTag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageTag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITextReverseConversionGeneratorFactory_6(factory("Windows.Data.Text.TextReverseConversionGenerator", guidOf(0x63bed326u, 0x1fdau, 0x41f6u, 0x89d523ddea3c729auL)), h0, out.ptr))
    out.value!!
}

private fun abiIUnicodeCharactersStatics_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIUnicodeCharactersStatics_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUnicodeCharactersStatics_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class UnicodeCharacters(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getCodepointFromSurrogatePair(highSurrogate: UInt, lowSurrogate: UInt): UInt = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIUnicodeCharactersStatics_6(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), highSurrogate, lowSurrogate, out.ptr))
            out.value
        }
    
        fun isHighSurrogate(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_8(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isLowSurrogate(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_9(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isSupplementary(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_10(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isNoncharacter(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_11(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isWhitespace(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_12(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isAlphabetic(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_13(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isCased(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_14(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isUppercase(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_15(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isLowercase(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_16(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isIdStart(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_17(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isIdContinue(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_18(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isGraphemeBase(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_19(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isGraphemeExtend(codepoint: UInt): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUnicodeCharactersStatics_20(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value.toInt() != 0
        }
    
        fun getNumericType(codepoint: UInt): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIUnicodeCharactersStatics_21(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value
        }
    
        fun getGeneralCategory(codepoint: UInt): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIUnicodeCharactersStatics_22(factory("Windows.Data.Text.UnicodeCharacters", guidOf(0x97909e87u, 0x9291u, 0x4f91u, 0xb6c8b6e359d7a7fbuL)), codepoint, out.ptr))
            out.value
        }
    
    }
}

object UnicodeGeneralCategory {
    const val UppercaseLetter: Int = 0
    const val LowercaseLetter: Int = 1
    const val TitlecaseLetter: Int = 2
    const val ModifierLetter: Int = 3
    const val OtherLetter: Int = 4
    const val NonspacingMark: Int = 5
    const val SpacingCombiningMark: Int = 6
    const val EnclosingMark: Int = 7
    const val DecimalDigitNumber: Int = 8
    const val LetterNumber: Int = 9
    const val OtherNumber: Int = 10
    const val SpaceSeparator: Int = 11
    const val LineSeparator: Int = 12
    const val ParagraphSeparator: Int = 13
    const val Control: Int = 14
    const val Format: Int = 15
    const val Surrogate: Int = 16
    const val PrivateUse: Int = 17
    const val ConnectorPunctuation: Int = 18
    const val DashPunctuation: Int = 19
    const val OpenPunctuation: Int = 20
    const val ClosePunctuation: Int = 21
    const val InitialQuotePunctuation: Int = 22
    const val FinalQuotePunctuation: Int = 23
    const val OtherPunctuation: Int = 24
    const val MathSymbol: Int = 25
    const val CurrencySymbol: Int = 26
    const val ModifierSymbol: Int = 27
    const val OtherSymbol: Int = 28
    const val NotAssigned: Int = 29
}

object UnicodeNumericType {
    const val None: Int = 0
    const val Decimal: Int = 1
    const val Digit: Int = 2
    const val Numeric: Int = 3
}

private fun abiIWordSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWordSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AlternateWordForm: CValue<GUID> get() = guidOf(0x6b742ff2u, 0x746au, 0x5545u, 0xa6ed3bba453cf5d9uL)

class IVectorView_AlternateWordForm(ptr: COpaquePointer) : ComVector<windows.data.text.AlternateWordForm?>(ptr) {
    override operator fun get(index: UInt): windows.data.text.AlternateWordForm? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out.ptr))
        out.value?.let { windows.data.text.AlternateWordForm(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b742ff2u, 0x746au, 0x5545u, 0xa6ed3bba453cf5d9uL)
    }
}

private fun abiIWordSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WordSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWordSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sourceTextSegment: windows.data.text.TextSegment get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIWordSegment_7(ptr, out))
        windows.data.text.TextSegment.read(out)
    }
    val alternateForms: windows.data.text.IVectorView_AlternateWordForm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWordSegment_8(ptr, out.ptr))
        out.value?.let { windows.data.text.IVectorView_AlternateWordForm(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2d4ba6du, 0x987cu, 0x4cc0u, 0xb6bdd49a11b38f9auL)
    }
}

private fun abiIWordsSegmenter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWordsSegmenter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IVectorView_WordSegment: CValue<GUID> get() = guidOf(0xc706749au, 0xe11du, 0x5e07u, 0x85342bd23ec210f9uL)

class IVectorView_WordSegment(ptr: COpaquePointer) : ComVector<windows.data.text.WordSegment?>(ptr) {
    override operator fun get(index: UInt): windows.data.text.WordSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4669(ptr, index, out.ptr))
        out.value?.let { windows.data.text.WordSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4670(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc706749au, 0xe11du, 0x5e07u, 0x85342bd23ec210f9uL)
    }
}

private fun abiIWordsSegmenter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterator_WordSegment: CValue<GUID> get() = guidOf(0xaeb846b3u, 0x664bu, 0x545eu, 0xab93f5fc66d24e32uL)

class IIterator_WordSegment(ptr: COpaquePointer) : ComIterator<windows.data.text.WordSegment?>(ptr) {
    override val current: windows.data.text.WordSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4672(ptr, out.ptr))
        out.value?.let { windows.data.text.WordSegment(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4673(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4674(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaeb846b3u, 0x664bu, 0x545eu, 0xab93f5fc66d24e32uL)
    }
}

class IIterable_WordSegment(ptr: COpaquePointer) : ComIterable<windows.data.text.WordSegment?>(ptr) {
    override fun first(): windows.data.text.IIterator_WordSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4675(ptr, out.ptr))
        out.value?.let { windows.data.text.IIterator_WordSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd14dc94au, 0xa311u, 0x5ddcu, 0xbf8bd58795d87d6duL)
    }
}

private fun abiIWordsSegmenter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWordsSegmenterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WordsSegmenter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(language: String) : this(newWordsSegmenter0(language))
    val resolvedLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWordsSegmenter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getTokenAt(text: String, startIndex: UInt): windows.data.text.WordSegment? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWordsSegmenter_7(ptr, h0, startIndex, out.ptr))
        out.value?.let { windows.data.text.WordSegment(it) }
    }
    fun getTokens(text: String): windows.data.text.IVectorView_WordSegment? = memScoped {
        val h0 = hstringOf(text)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWordsSegmenter_8(ptr, h0, out.ptr))
        out.value?.let { windows.data.text.IVectorView_WordSegment(it) }
    }
    fun tokenize(text: String, startIndex: UInt, handler0: (windows.data.text.IIterable_WordSegment?, windows.data.text.IIterable_WordSegment?) -> Unit): Unit = memScoped {
        val h0 = hstringOf(text)
        val d2 = delegate2(guidOf(0xa5dd6357u, 0xbf2au, 0x4c4fu, 0xa31f29e71c6f8b35uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.data.text.IIterable_WordSegment(it) }
            val p1 = lent(a1) { windows.data.text.IIterable_WordSegment(it) }
            handler0(p0, p1)
            p0?.release()
            p1?.release()
        }
        defer { releaseRef(d2) }
        checkHresult(abiIWordsSegmenter_9(ptr, h0, startIndex, d2))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86b4d4d1u, 0xb2feu, 0x4e34u, 0xa81d66640300454fuL)
    }
}

private fun newWordsSegmenter0(language: String): COpaquePointer = memScoped {
    val h0 = hstringOf(language)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWordsSegmenterFactory_6(factory("Windows.Data.Text.WordsSegmenter", guidOf(0xe6977274u, 0xfc35u, 0x455cu, 0x8bfb6d7f4653ca97uL)), h0, out.ptr))
    out.value!!
}

