@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.speechrecognition

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpeechRecognitionConstraint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionConstraint_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechRecognitionConstraint_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionConstraint_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionConstraint_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionConstraint_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionConstraint_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ISpeechRecognitionConstraint(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognitionConstraint_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionConstraint_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognitionConstraint_9(ptr, h0))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_10(ptr, out.ptr))
        out.value
    }
    var probability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_12(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)
    }
}

private fun abiISpeechContinuousRecognitionCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechContinuousRecognitionCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechContinuousRecognitionCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3d069bbu, 0xe30cu, 0x5e18u, 0x424b7fbe81f8fbd0uL)
    }
}

object SpeechContinuousRecognitionMode {
    const val Default: Int = 0
    const val PauseOnRecognition: Int = 1
}

private fun abiISpeechContinuousRecognitionResultGeneratedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechContinuousRecognitionResultGeneratedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val result: windows.media.speechrecognition.SpeechRecognitionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechContinuousRecognitionResultGeneratedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19091e1eu, 0x6e7eu, 0x5a46u, 0x40fb76594f786504uL)
    }
}

private fun abiISpeechContinuousRecognitionSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechContinuousRecognitionSession_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpeechContinuousRecognitionSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechContinuousRecognitionSession_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechContinuousRecognitionSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechContinuousRecognitionSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechContinuousRecognitionSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechContinuousRecognitionSession_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SpeechContinuousRecognitionSession(ptr: COpaquePointer) : Inspectable(ptr) {
    var autoStopSilenceTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechContinuousRecognitionSession_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpeechContinuousRecognitionSession_7(ptr, byValue(s0, 8L)))
        }
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechContinuousRecognitionSession_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun startAsync(mode: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechContinuousRecognitionSession_9(ptr, mode, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechContinuousRecognitionSession_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun cancelAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechContinuousRecognitionSession_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun pauseAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechContinuousRecognitionSession_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiISpeechContinuousRecognitionSession_13(ptr))
        Unit
    }
    fun onCompleted(handler: (windows.media.speechrecognition.SpeechContinuousRecognitionSession?, windows.media.speechrecognition.SpeechContinuousRecognitionCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x8103c018u, 0x7952u, 0x59f9u, 0x9f4123b17d6e452duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.speechrecognition.SpeechContinuousRecognitionSession(it) }
            val p1 = lent(a1) { windows.media.speechrecognition.SpeechContinuousRecognitionCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onResultGenerated(handler: (windows.media.speechrecognition.SpeechContinuousRecognitionSession?, windows.media.speechrecognition.SpeechContinuousRecognitionResultGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x26192073u, 0xa2c9u, 0x527du, 0x9bd3911c05e0011euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.speechrecognition.SpeechContinuousRecognitionSession(it) }
            val p1 = lent(a1) { windows.media.speechrecognition.SpeechContinuousRecognitionResultGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a213c04u, 0x6614u, 0x49f8u, 0x99a2b5e9b3a085c8uL)
    }
}

object SpeechRecognitionAudioProblem {
    const val None: Int = 0
    const val TooNoisy: Int = 1
    const val NoSignal: Int = 2
    const val TooLoud: Int = 3
    const val TooQuiet: Int = 4
    const val TooFast: Int = 5
    const val TooSlow: Int = 6
}

private fun abiISpeechRecognitionCompilationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionCompilationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionCompilationResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x407e6c5du, 0x6ac7u, 0x4da4u, 0x9cc12fce32cf7489uL)
    }
}

object SpeechRecognitionConfidence {
    const val High: Int = 0
    const val Medium: Int = 1
    const val Low: Int = 2
    const val Rejected: Int = 3
}

object SpeechRecognitionConstraintProbability {
    const val Default: Int = 0
    const val Min: Int = 1
    const val Max: Int = 2
}

object SpeechRecognitionConstraintType {
    const val Topic: Int = 0
    const val List: Int = 1
    const val Grammar: Int = 2
    const val VoiceCommandDefinition: Int = 3
}

private fun abiISpeechRecognitionGrammarFileConstraint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionGrammarFileConstraintFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechRecognitionGrammarFileConstraintFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SpeechRecognitionGrammarFileConstraint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(file: windows.storage.StorageFile?) : this(newSpeechRecognitionGrammarFileConstraint0(file))
    constructor(file: windows.storage.StorageFile?, tag: String) : this(newSpeechRecognitionGrammarFileConstraint1(file, tag))
    val grammarFile: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionGrammarFileConstraint_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognitionConstraint_6(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_7(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), (if (value) 1 else 0).toUByte()))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionConstraint_8(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognitionConstraint_9(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), h0))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_10(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
    var probability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_11(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_12(query(this@SpeechRecognitionGrammarFileConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5031a8fu, 0x85cau, 0x4fa4u, 0xb11a474fc41b3835uL)
    }
}

private fun newSpeechRecognitionGrammarFileConstraint0(file: windows.storage.StorageFile?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionGrammarFileConstraintFactory_6(factory("Windows.Media.SpeechRecognition.SpeechRecognitionGrammarFileConstraint", guidOf(0x3da770ebu, 0xc479u, 0x4c27u, 0x9f1989974ef392d1uL)), file?.ptr, out.ptr))
    out.value!!
}

private fun newSpeechRecognitionGrammarFileConstraint1(file: windows.storage.StorageFile?, tag: String): COpaquePointer = memScoped {
    val h1 = hstringOf(tag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionGrammarFileConstraintFactory_7(factory("Windows.Media.SpeechRecognition.SpeechRecognitionGrammarFileConstraint", guidOf(0x3da770ebu, 0xc479u, 0x4c27u, 0x9f1989974ef392d1uL)), file?.ptr, h1, out.ptr))
    out.value!!
}

private fun abiISpeechRecognitionHypothesis_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionHypothesis(ptr: COpaquePointer) : Inspectable(ptr) {
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionHypothesis_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a7b25b0u, 0x99c5u, 0x4f7du, 0xbf8410aa1302b634uL)
    }
}

private fun abiISpeechRecognitionHypothesisGeneratedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionHypothesisGeneratedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val hypothesis: windows.media.speechrecognition.SpeechRecognitionHypothesis? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionHypothesisGeneratedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionHypothesis(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55161a7au, 0x8023u, 0x5866u, 0x411d1213bb271476uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_15202(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_15203(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_15204(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15205(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15204(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15205(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_15206(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_15207(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_15208(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_15209(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_15210(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_15211(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_15212(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15202(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15203(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.speechrecognition.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15206(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_15207(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_15208(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15209(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_15210(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15211(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15212(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiISpeechRecognitionListConstraint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_15214(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_15215(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_15216(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15214(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15215(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15216(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_15217(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.media.speechrecognition.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15217(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiISpeechRecognitionListConstraintFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechRecognitionListConstraintFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SpeechRecognitionListConstraint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(commands: Inspectable?) : this(newSpeechRecognitionListConstraint0(commands))
    constructor(commands: Inspectable?, tag: String) : this(newSpeechRecognitionListConstraint1(commands, tag))
    val commands: windows.media.speechrecognition.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionListConstraint_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVector_String(it) }
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognitionConstraint_6(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_7(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), (if (value) 1 else 0).toUByte()))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionConstraint_8(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognitionConstraint_9(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), h0))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_10(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
    var probability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_11(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_12(query(this@SpeechRecognitionListConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c487e9u, 0xe4adu, 0x4526u, 0x81f24946fb481d98uL)
    }
}

private fun newSpeechRecognitionListConstraint0(commands: Inspectable?): COpaquePointer = memScoped {
    val q0 = commands?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionListConstraintFactory_6(factory("Windows.Media.SpeechRecognition.SpeechRecognitionListConstraint", guidOf(0x40f3cdc7u, 0x562au, 0x426au, 0x9f3b3b4e282be1d5uL)), q0, out.ptr))
    out.value!!
}

private fun newSpeechRecognitionListConstraint1(commands: Inspectable?, tag: String): COpaquePointer = memScoped {
    val q0 = commands?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val h1 = hstringOf(tag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionListConstraintFactory_7(factory("Windows.Media.SpeechRecognition.SpeechRecognitionListConstraint", guidOf(0x40f3cdc7u, 0x562au, 0x426au, 0x9f3b3b4e282be1d5uL)), q0, h1, out.ptr))
    out.value!!
}

private fun abiISpeechRecognitionQualityDegradingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionQualityDegradingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val problem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionQualityDegradingEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fe24105u, 0x8c3au, 0x4c7eu, 0x8d0a5bd4f5b14ad8uL)
    }
}

private fun abiISpeechRecognitionResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SpeechRecognitionResult: CValue<GUID> get() = guidOf(0xe37810fu, 0x1de6u, 0x5199u, 0x833f5a6b0bd91e23uL)

class IVectorView_SpeechRecognitionResult(ptr: COpaquePointer) : ComVector<windows.media.speechrecognition.SpeechRecognitionResult?>(ptr) {
    override operator fun get(index: UInt): windows.media.speechrecognition.SpeechRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15204(ptr, index, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15205(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe37810fu, 0x1de6u, 0x5199u, 0x833f5a6b0bd91e23uL)
    }
}

private fun abiISpeechRecognitionResult_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpeechRecognitionResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionResult2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionResult_6(ptr, out.ptr))
        out.value
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionResult_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val confidence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionResult_8(ptr, out.ptr))
        out.value
    }
    val semanticInterpretation: windows.media.speechrecognition.SpeechRecognitionSemanticInterpretation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionResult_9(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionSemanticInterpretation(it) }
    }
    fun getAlternates(maxAlternates: UInt): windows.media.speechrecognition.IVectorView_SpeechRecognitionResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionResult_10(ptr, maxAlternates, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVectorView_SpeechRecognitionResult(it) }
    }
    val constraint: windows.media.speechrecognition.ISpeechRecognitionConstraint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionResult_11(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.ISpeechRecognitionConstraint(it) }
    }
    val rulePath: windows.media.speechrecognition.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionResult_12(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVectorView_String(it) }
    }
    val rawConfidence: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpeechRecognitionResult_13(ptr, out.ptr))
        out.value
    }
    val phraseStartTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechRecognitionResult2_6(query(this@SpeechRecognitionResult.ptr, guidOf(0xaf7ed1bau, 0x451bu, 0x4166u, 0xa0c11ffe84032d03uL)), out))
        windows.foundation.DateTime.read(out)
    }
    val phraseDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechRecognitionResult2_7(query(this@SpeechRecognitionResult.ptr, guidOf(0xaf7ed1bau, 0x451bu, 0x4166u, 0xa0c11ffe84032d03uL)), out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e303157u, 0x34eu, 0x4652u, 0x857ed0454cc4beecuL)
    }
}

object SpeechRecognitionResultStatus {
    const val Success: Int = 0
    const val TopicLanguageNotSupported: Int = 1
    const val GrammarLanguageMismatch: Int = 2
    const val GrammarCompilationFailure: Int = 3
    const val AudioQualityFailure: Int = 4
    const val UserCanceled: Int = 5
    const val Unknown: Int = 6
    const val TimeoutExceeded: Int = 7
    const val PauseLimitExceeded: Int = 8
    const val NetworkFailure: Int = 9
    const val MicrophoneUnavailable: Int = 10
}

object SpeechRecognitionScenario {
    const val WebSearch: Int = 0
    const val Dictation: Int = 1
    const val FormFilling: Int = 2
}

val IID_IMapView_String_IVectorView_String: CValue<GUID> get() = guidOf(0x2843d34fu, 0xd3e5u, 0x5fcau, 0x9fdcb568dd5c1e64uL)

private fun abiIMapView_2_6_15231(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_15232(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_15233(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IVectorView_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.media.speechrecognition.IVectorView_String? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_15231(ptr, h0, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVectorView_String(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_15232(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_15233(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2843d34fu, 0xd3e5u, 0x5fcau, 0x9fdcb568dd5c1e64uL)
    }
}

private fun abiISpeechRecognitionSemanticInterpretation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognitionSemanticInterpretation(ptr: COpaquePointer) : Inspectable(ptr) {
    val properties: windows.media.speechrecognition.IMapView_String_IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionSemanticInterpretation_6(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IMapView_String_IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaae1da9bu, 0x7e32u, 0x4c1fu, 0x89fe0c65f486f52euL)
    }
}

private fun abiISpeechRecognitionTopicConstraint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionTopicConstraint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognitionTopicConstraintFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISpeechRecognitionTopicConstraintFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

class SpeechRecognitionTopicConstraint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(scenario: Int, topicHint: String) : this(newSpeechRecognitionTopicConstraint0(scenario, topicHint))
    constructor(scenario: Int, topicHint: String, tag: String) : this(newSpeechRecognitionTopicConstraint1(scenario, topicHint, tag))
    val scenario: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionTopicConstraint_6(ptr, out.ptr))
        out.value
    }
    val topicHint: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionTopicConstraint_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognitionConstraint_6(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_7(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), (if (value) 1 else 0).toUByte()))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionConstraint_8(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognitionConstraint_9(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), h0))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_10(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
    var probability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_11(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_12(query(this@SpeechRecognitionTopicConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf6fdf19u, 0x825du, 0x4e69u, 0xa68136e48cf1c93euL)
    }
}

private fun newSpeechRecognitionTopicConstraint0(scenario: Int, topicHint: String): COpaquePointer = memScoped {
    val h1 = hstringOf(topicHint)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionTopicConstraintFactory_6(factory("Windows.Media.SpeechRecognition.SpeechRecognitionTopicConstraint", guidOf(0x6e6863dfu, 0xec05u, 0x47d7u, 0xa5df56a3431e58d2uL)), scenario, h1, out.ptr))
    out.value!!
}

private fun newSpeechRecognitionTopicConstraint1(scenario: Int, topicHint: String, tag: String): COpaquePointer = memScoped {
    val h1 = hstringOf(topicHint)
    val h2 = hstringOf(tag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognitionTopicConstraintFactory_7(factory("Windows.Media.SpeechRecognition.SpeechRecognitionTopicConstraint", guidOf(0x6e6863dfu, 0xec05u, 0x47d7u, 0xa5df56a3431e58d2uL)), scenario, h1, h2, out.ptr))
    out.value!!
}

class SpeechRecognitionVoiceCommandDefinitionConstraint(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognitionConstraint_6(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_7(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), (if (value) 1 else 0).toUByte()))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognitionConstraint_8(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognitionConstraint_9(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), h0))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_10(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
    var probability: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognitionConstraint_11(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognitionConstraint_12(query(this@SpeechRecognitionVoiceCommandDefinitionConstraint.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2791c2bu, 0x1ef4u, 0x4ae7u, 0x9d77b6ff10b8a3c2uL)
    }
}

private fun abiISpeechRecognizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ISpeechRecognitionConstraint: CValue<GUID> get() = guidOf(0x2691d763u, 0x561eu, 0x5060u, 0xbbc97b07361acc95uL)

val IID_IVectorView_ISpeechRecognitionConstraint: CValue<GUID> get() = guidOf(0x341dee1du, 0x6ac2u, 0x5d06u, 0x9026b30ada205665uL)

class IVectorView_ISpeechRecognitionConstraint(ptr: COpaquePointer) : ComVector<windows.media.speechrecognition.ISpeechRecognitionConstraint?>(ptr) {
    override operator fun get(index: UInt): windows.media.speechrecognition.ISpeechRecognitionConstraint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15204(ptr, index, out.ptr))
        out.value?.let { windows.media.speechrecognition.ISpeechRecognitionConstraint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15205(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x341dee1du, 0x6ac2u, 0x5d06u, 0x9026b30ada205665uL)
    }
}

class IVector_ISpeechRecognitionConstraint(ptr: COpaquePointer) : ComVector<windows.media.speechrecognition.ISpeechRecognitionConstraint?>(ptr) {
    override operator fun get(index: UInt): windows.media.speechrecognition.ISpeechRecognitionConstraint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15202(ptr, index, out.ptr))
        out.value?.let { windows.media.speechrecognition.ISpeechRecognitionConstraint(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15203(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.speechrecognition.IVectorView_ISpeechRecognitionConstraint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15206(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVectorView_ISpeechRecognitionConstraint(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)) }
        checkHresult(abiIVector_1_10_15207(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)) }
        checkHresult(abiIVector_1_11_15208(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15209(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x79ac1628u, 0x4d68u, 0x43c4u, 0x891140dc4101b55buL)) }
        checkHresult(abiIVector_1_13_15210(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15211(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15212(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2691d763u, 0x561eu, 0x5060u, 0xbbc97b07361acc95uL)
    }
}

private fun abiISpeechRecognizer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SpeechRecognitionCompilationResult: CValue<GUID> get() = guidOf(0xa392249au, 0xe28au, 0x564au, 0x9e731dda63ca643cuL)

private fun abiISpeechRecognizer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SpeechRecognitionResult: CValue<GUID> get() = guidOf(0xba3eebe8u, 0x8d7cu, 0x51f2u, 0x9ed4ebafe3674db4uL)

private fun abiISpeechRecognizer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_15246(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechRecognizer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Language: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)

class IVectorView_Language(ptr: COpaquePointer) : ComVector<windows.globalization.Language?>(ptr) {
    override operator fun get(index: UInt): windows.globalization.Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15204(ptr, index, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15205(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)
    }
}

private fun abiISpeechRecognizerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISpeechRecognizerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpeechRecognizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(language: windows.globalization.Language?) : this(newSpeechRecognizer0(language))
    constructor() : this(activate("Windows.Media.SpeechRecognition.SpeechRecognizer"))
    val currentLanguage: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizer_6(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    val constraints: windows.media.speechrecognition.IVector_ISpeechRecognitionConstraint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizer_7(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.IVector_ISpeechRecognitionConstraint(it) }
    }
    val timeouts: windows.media.speechrecognition.SpeechRecognizerTimeouts? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizer_8(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognizerTimeouts(it) }
    }
    val uIOptions: windows.media.speechrecognition.SpeechRecognizerUIOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizer_9(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognizerUIOptions(it) }
    }
    suspend fun compileConstraintsAsync(): windows.media.speechrecognition.SpeechRecognitionCompilationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizer_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x78c859bdu, 0x14d4u, 0x5c40u, 0xabff490616d5e92duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.speechrecognition.SpeechRecognitionCompilationResult(it) }
            }
        }
    }
    suspend fun recognizeAsync(): windows.media.speechrecognition.SpeechRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizer_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc2195c7du, 0xdcc2u, 0x5c6du, 0x9162c8df66528762uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
            }
        }
    }
    suspend fun recognizeWithUIAsync(): windows.media.speechrecognition.SpeechRecognitionResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizer_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc2195c7du, 0xdcc2u, 0x5c6du, 0x9162c8df66528762uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
            }
        }
    }
    fun onRecognitionQualityDegrading(handler: (windows.media.speechrecognition.SpeechRecognizer?, windows.media.speechrecognition.SpeechRecognitionQualityDegradingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x15ca7918u, 0x61d2u, 0x57b2u, 0xb93344063e8bb662uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.speechrecognition.SpeechRecognizer(it) }
            val p1 = lent(a1) { windows.media.speechrecognition.SpeechRecognitionQualityDegradingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStateChanged(handler: (windows.media.speechrecognition.SpeechRecognizer?, windows.media.speechrecognition.SpeechRecognizerStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xd1185e92u, 0x5c30u, 0x5561u, 0xb3e2e82ddbd872c3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.speechrecognition.SpeechRecognizer(it) }
            val p1 = lent(a1) { windows.media.speechrecognition.SpeechRecognizerStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_15246(query(this@SpeechRecognizer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val continuousRecognitionSession: windows.media.speechrecognition.SpeechContinuousRecognitionSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizer2_6(query(this@SpeechRecognizer.ptr, guidOf(0x63c9baf1u, 0x91e3u, 0x4ea4u, 0x86a17c3867d084a6uL)), out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechContinuousRecognitionSession(it) }
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognizer2_7(query(this@SpeechRecognizer.ptr, guidOf(0x63c9baf1u, 0x91e3u, 0x4ea4u, 0x86a17c3867d084a6uL)), out.ptr))
        out.value
    }
    suspend fun stopRecognitionAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizer2_8(query(this@SpeechRecognizer.ptr, guidOf(0x63c9baf1u, 0x91e3u, 0x4ea4u, 0x86a17c3867d084a6uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onHypothesisGenerated(handler: (windows.media.speechrecognition.SpeechRecognizer?, windows.media.speechrecognition.SpeechRecognitionHypothesisGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SpeechRecognizer.ptr, guidOf(0x63c9baf1u, 0x91e3u, 0x4ea4u, 0x86a17c3867d084a6uL)), 9, 10, delegate2(guidOf(0x4cb45abau, 0x7573u, 0x545au, 0xb29ae9be35bd4682uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.speechrecognition.SpeechRecognizer(it) }
            val p1 = lent(a1) { windows.media.speechrecognition.SpeechRecognitionHypothesisGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc3c9cbu, 0xc26au, 0x40f2u, 0xaeb58096b2e48073uL)
        val systemSpeechLanguage: windows.globalization.Language? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizerStatics_6(factory("Windows.Media.SpeechRecognition.SpeechRecognizer", guidOf(0x87a35eacu, 0xa7dcu, 0x4b0bu, 0xbcc924f47c0b7ebfuL)), out.ptr))
            out.value?.let { windows.globalization.Language(it) }
        }
    
        val supportedTopicLanguages: windows.media.speechrecognition.IVectorView_Language? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizerStatics_7(factory("Windows.Media.SpeechRecognition.SpeechRecognizer", guidOf(0x87a35eacu, 0xa7dcu, 0x4b0bu, 0xbcc924f47c0b7ebfuL)), out.ptr))
            out.value?.let { windows.media.speechrecognition.IVectorView_Language(it) }
        }
    
        val supportedGrammarLanguages: windows.media.speechrecognition.IVectorView_Language? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpeechRecognizerStatics_8(factory("Windows.Media.SpeechRecognition.SpeechRecognizer", guidOf(0x87a35eacu, 0xa7dcu, 0x4b0bu, 0xbcc924f47c0b7ebfuL)), out.ptr))
            out.value?.let { windows.media.speechrecognition.IVectorView_Language(it) }
        }
    
        suspend fun trySetSystemSpeechLanguageAsync(speechLanguage: windows.globalization.Language?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpeechRecognizerStatics2_6(factory("Windows.Media.SpeechRecognition.SpeechRecognizer", guidOf(0x1d1b0d95u, 0x7565u, 0x4ef9u, 0xa2f3ba15162a96cfuL)), speechLanguage?.ptr, out.ptr))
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

private fun newSpeechRecognizer0(language: windows.globalization.Language?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpeechRecognizerFactory_6(factory("Windows.Media.SpeechRecognition.SpeechRecognizer", guidOf(0x60c488ddu, 0x7fb8u, 0x4033u, 0xac70d046f64818e1uL)), language?.ptr, out.ptr))
    out.value!!
}

object SpeechRecognizerState {
    const val Idle: Int = 0
    const val Capturing: Int = 1
    const val Processing: Int = 2
    const val SoundStarted: Int = 3
    const val SoundEnded: Int = 4
    const val SpeechDetected: Int = 5
    const val Paused: Int = 6
}

private fun abiISpeechRecognizerStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpeechRecognizerStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpeechRecognizerStateChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x563d4f09u, 0xba03u, 0x4badu, 0xad81ddc6c4dab0c3uL)
    }
}

private fun abiISpeechRecognizerTimeouts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerTimeouts_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecognizerTimeouts_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerTimeouts_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecognizerTimeouts_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerTimeouts_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SpeechRecognizerTimeouts(ptr: COpaquePointer) : Inspectable(ptr) {
    var initialSilenceTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechRecognizerTimeouts_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpeechRecognizerTimeouts_7(ptr, byValue(s0, 8L)))
        }
    var endSilenceTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechRecognizerTimeouts_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpeechRecognizerTimeouts_9(ptr, byValue(s0, 8L)))
        }
    var babbleTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpeechRecognizerTimeouts_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpeechRecognizerTimeouts_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ef76fcau, 0x6a3cu, 0x4dcau, 0xa153df1bc88a79afuL)
    }
}

private fun abiISpeechRecognizerUIOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechRecognizerUIOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerUIOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SpeechRecognizerUIOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var exampleText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizerUIOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognizerUIOptions_7(ptr, h0))
        }
    var audiblePrompt: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpeechRecognizerUIOptions_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISpeechRecognizerUIOptions_9(ptr, h0))
        }
    var isReadBackEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognizerUIOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognizerUIOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var showConfirmation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpeechRecognizerUIOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpeechRecognizerUIOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7888d641u, 0xb92bu, 0x44bau, 0xa25fd1864630641fuL)
    }
}

