@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.web.http.headers

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_32106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_32106(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIHttpCacheDirectiveHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCacheDirectiveHeaderValueCollection_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVector_1_6_32117(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_32118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HttpNameValueHeaderValue: CValue<GUID> get() = guidOf(0x1ef903c8u, 0x8eefu, 0x5e9eu, 0xb938b9e428a77672uL)

private fun abiIVectorView_1_6_32119(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_32120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HttpNameValueHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpNameValueHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpNameValueHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ef903c8u, 0x8eefu, 0x5e9eu, 0xb938b9e428a77672uL)
    }
}

private fun abiIVector_1_8_32121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_32122(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_32123(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_32124(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_32125(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_32126(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_32127(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_HttpNameValueHeaderValue: CValue<GUID> get() = guidOf(0x3bb0c8fau, 0x5f1fu, 0x5c70u, 0x99505d1d1a703dd4uL)

private fun abiIIterator_1_6_32128(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_32129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_32130(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_HttpNameValueHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpNameValueHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpNameValueHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bb0c8fau, 0x5f1fu, 0x5c70u, 0x99505d1d1a703dd4uL)
    }
}

private fun abiIIterable_1_6_32131(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringable_6_32132(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HttpCacheDirectiveHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpNameValueHeaderValue?>(ptr) {
    var maxAge: windows.web.http.headers.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_7(ptr, q0))
        }
    var maxStale: windows.web.http.headers.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_9(ptr, q0))
        }
    var minFresh: windows.web.http.headers.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_10(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_11(ptr, q0))
        }
    var sharedMaxAge: windows.web.http.headers.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_12(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_13(ptr, q0))
        }
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_14(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCacheDirectiveHeaderValueCollection_15(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpNameValueHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpNameValueHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x5838a126u, 0xb617u, 0x5417u, 0xb32eded2d27d40a3uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpNameValueHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpCacheDirectiveHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a586b89u, 0xd5d0u, 0x4fbeu, 0xbd9db5b3636811b4uL)
    }
}

val IID_IVector_HttpNameValueHeaderValue: CValue<GUID> get() = guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)

class IVector_HttpNameValueHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpNameValueHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpNameValueHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpNameValueHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpNameValueHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(ptr, index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpNameValueHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cf800d4u, 0x35d0u, 0x545cu, 0xab82f6793be74cbauL)
    }
}

private fun abiIHttpChallengeHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpChallengeHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpChallengeHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpChallengeHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpChallengeHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpChallengeHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpChallengeHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(scheme: String) : this(newHttpChallengeHeaderValue0(scheme))
    constructor(scheme: String, token: String) : this(newHttpChallengeHeaderValue1(scheme, token))
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpChallengeHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    val scheme: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpChallengeHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val token: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpChallengeHeaderValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpChallengeHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x393361afu, 0xf7du, 0x4820u, 0x9fdda2b956eeaeabuL)
        fun parse(input: String): windows.web.http.headers.HttpChallengeHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpChallengeHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpChallengeHeaderValue", guidOf(0xf3d38a72u, 0xfc01u, 0x4d01u, 0xa008fcb7c459d635uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpChallengeHeaderValue(it) }
        }
    
    }
}

private fun newHttpChallengeHeaderValue0(scheme: String): COpaquePointer = memScoped {
    val h0 = hstringOf(scheme)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpChallengeHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpChallengeHeaderValue", guidOf(0xc452c451u, 0xd99cu, 0x40aau, 0x939990eeb98fc613uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpChallengeHeaderValue1(scheme: String, token: String): COpaquePointer = memScoped {
    val h0 = hstringOf(scheme)
    val h1 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpChallengeHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpChallengeHeaderValue", guidOf(0xc452c451u, 0xd99cu, 0x40aau, 0x939990eeb98fc613uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpChallengeHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpChallengeHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpChallengeHeaderValue: CValue<GUID> get() = guidOf(0x8b79423fu, 0xb4a3u, 0x501du, 0xbac2b88e78e13a21uL)

class IVectorView_HttpChallengeHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpChallengeHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpChallengeHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpChallengeHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b79423fu, 0xb4a3u, 0x501du, 0xbac2b88e78e13a21uL)
    }
}

val IID_IIterator_HttpChallengeHeaderValue: CValue<GUID> get() = guidOf(0x6bc05705u, 0x2c6fu, 0x57e8u, 0xbf9656a761e90e8fuL)

class IIterator_HttpChallengeHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpChallengeHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpChallengeHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpChallengeHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bc05705u, 0x2c6fu, 0x57e8u, 0xbf9656a761e90e8fuL)
    }
}

class HttpChallengeHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpChallengeHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpChallengeHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpChallengeHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpChallengeHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpChallengeHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpChallengeHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpChallengeHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpChallengeHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpChallengeHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpChallengeHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x3737fc5eu, 0xb27u, 0x52a3u, 0x9e40cbb9844e6ab7uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpChallengeHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x17847e58u, 0xf0cfu, 0x52e7u, 0x81c09d06a081569fuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpChallengeHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpChallengeHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca9e5f81u, 0xaee0u, 0x4353u, 0xa10be625babd64c2uL)
    }
}

private fun abiIHttpConnectionOptionHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpConnectionOptionHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpConnectionOptionHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpConnectionOptionHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(token: String) : this(newHttpConnectionOptionHeaderValue0(token))
    val token: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpConnectionOptionHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpConnectionOptionHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb4af27au, 0x4e90u, 0x45ebu, 0x8dcdfd1408f4c44fuL)
        fun parse(input: String): windows.web.http.headers.HttpConnectionOptionHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpConnectionOptionHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpConnectionOptionHeaderValue", guidOf(0xaaa75d37u, 0xa946u, 0x4b1fu, 0x85af48b68b3c50bduL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValue(it) }
        }
    
    }
}

private fun newHttpConnectionOptionHeaderValue0(token: String): COpaquePointer = memScoped {
    val h0 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpConnectionOptionHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpConnectionOptionHeaderValue", guidOf(0xd93ccc1eu, 0xb7du, 0x4c3fu, 0xa58da2a1bdeabc0auL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpConnectionOptionHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpConnectionOptionHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpConnectionOptionHeaderValue: CValue<GUID> get() = guidOf(0x1beae481u, 0x9d30u, 0x5ac8u, 0x942c49a5f8737adfuL)

class IVectorView_HttpConnectionOptionHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpConnectionOptionHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpConnectionOptionHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1beae481u, 0x9d30u, 0x5ac8u, 0x942c49a5f8737adfuL)
    }
}

val IID_IIterator_HttpConnectionOptionHeaderValue: CValue<GUID> get() = guidOf(0xe95057beu, 0xe8bdu, 0x53dfu, 0xa2f6865a66a07c6buL)

class IIterator_HttpConnectionOptionHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpConnectionOptionHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpConnectionOptionHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe95057beu, 0xe8bdu, 0x53dfu, 0xa2f6865a66a07c6buL)
    }
}

class HttpConnectionOptionHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpConnectionOptionHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpConnectionOptionHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpConnectionOptionHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpConnectionOptionHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpConnectionOptionHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpConnectionOptionHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpConnectionOptionHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpConnectionOptionHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpConnectionOptionHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0xc312da8du, 0xc82fu, 0x51c9u, 0xb7055a26d52fbee6uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpConnectionOptionHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0x1afc512fu, 0xdfa2u, 0x5528u, 0x8aef6e6a37789b3cuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpConnectionOptionHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpConnectionOptionHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4f56c1du, 0x5142u, 0x4e00u, 0x8e0f019509337629uL)
    }
}

private fun abiIHttpContentCodingHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentCodingHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentCodingHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpContentCodingHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(contentCoding: String) : this(newHttpContentCodingHeaderValue0(contentCoding))
    val contentCoding: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentCodingHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentCodingHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcf7f92au, 0x9376u, 0x4d85u, 0xbccc9f4f9acab434uL)
        fun parse(input: String): windows.web.http.headers.HttpContentCodingHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContentCodingHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpContentCodingHeaderValue", guidOf(0x94d8602eu, 0xf9bfu, 0x42f7u, 0xaa46ed272a41e212uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpContentCodingHeaderValue(it) }
        }
    
    }
}

private fun newHttpContentCodingHeaderValue0(contentCoding: String): COpaquePointer = memScoped {
    val h0 = hstringOf(contentCoding)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentCodingHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpContentCodingHeaderValue", guidOf(0xc53d2bd7u, 0x332bu, 0x4350u, 0x85102e67a2289a5auL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpContentCodingHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentCodingHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpContentCodingHeaderValue: CValue<GUID> get() = guidOf(0xdcdf2620u, 0xb6d0u, 0x5835u, 0x8becd3b946a50f55uL)

class IVectorView_HttpContentCodingHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpContentCodingHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpContentCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcdf2620u, 0xb6d0u, 0x5835u, 0x8becd3b946a50f55uL)
    }
}

val IID_IIterator_HttpContentCodingHeaderValue: CValue<GUID> get() = guidOf(0xe21ad0b2u, 0xc893u, 0x5360u, 0xa4fef083b308a9cduL)

class IIterator_HttpContentCodingHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpContentCodingHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpContentCodingHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe21ad0b2u, 0xc893u, 0x5360u, 0xa4fef083b308a9cduL)
    }
}

class HttpContentCodingHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpContentCodingHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpContentCodingHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpContentCodingHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpContentCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpContentCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpContentCodingHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpContentCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpContentCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpContentCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xb94e539fu, 0x44b6u, 0x54c6u, 0x9ad4e2844b3e0be1uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpContentCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0xe8960c2u, 0x76e5u, 0x56c1u, 0x9fe68cd9018a6786uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpContentCodingHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentCodingHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d221721u, 0xa6dbu, 0x436eu, 0x8e8391596192819cuL)
    }
}

private fun abiIHttpContentCodingWithQualityHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_32106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIHttpContentCodingWithQualityHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentCodingWithQualityHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentCodingWithQualityHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentCodingWithQualityHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class HttpContentCodingWithQualityHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(contentCoding: String) : this(newHttpContentCodingWithQualityHeaderValue0(contentCoding))
    constructor(contentCoding: String, quality: Double) : this(newHttpContentCodingWithQualityHeaderValue1(contentCoding, quality))
    val contentCoding: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentCodingWithQualityHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val quality: windows.web.http.headers.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentCodingWithQualityHeaderValue_7(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_Double(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentCodingWithQualityHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94531cd5u, 0x8b13u, 0x4d73u, 0x8651f76b38f88495uL)
        fun parse(input: String): windows.web.http.headers.HttpContentCodingWithQualityHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContentCodingWithQualityHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpContentCodingWithQualityHeaderValue", guidOf(0xe8c9357cu, 0x8f89u, 0x4801u, 0x8e754c9abfc3de71uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpContentCodingWithQualityHeaderValue(it) }
        }
    
    }
}

private fun newHttpContentCodingWithQualityHeaderValue0(contentCoding: String): COpaquePointer = memScoped {
    val h0 = hstringOf(contentCoding)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentCodingWithQualityHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpContentCodingWithQualityHeaderValue", guidOf(0xc45eee1au, 0xc553u, 0x46fcu, 0xade2d75c1d53df7buL)), h0, out.ptr))
    out.value!!
}

private fun newHttpContentCodingWithQualityHeaderValue1(contentCoding: String, quality: Double): COpaquePointer = memScoped {
    val h0 = hstringOf(contentCoding)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentCodingWithQualityHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpContentCodingWithQualityHeaderValue", guidOf(0xc45eee1au, 0xc553u, 0x46fcu, 0xade2d75c1d53df7buL)), h0, quality, out.ptr))
    out.value!!
}

private fun abiIHttpContentCodingWithQualityHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentCodingWithQualityHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpContentCodingWithQualityHeaderValue: CValue<GUID> get() = guidOf(0xeb18569bu, 0xa7abu, 0x58bbu, 0x8880dd022f755b51uL)

class IVectorView_HttpContentCodingWithQualityHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpContentCodingWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb18569bu, 0xa7abu, 0x58bbu, 0x8880dd022f755b51uL)
    }
}

val IID_IIterator_HttpContentCodingWithQualityHeaderValue: CValue<GUID> get() = guidOf(0x3780c808u, 0x8b98u, 0x5327u, 0x84c7055363fe32aduL)

class IIterator_HttpContentCodingWithQualityHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpContentCodingWithQualityHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingWithQualityHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3780c808u, 0x8b98u, 0x5327u, 0x84c7055363fe32aduL)
    }
}

class HttpContentCodingWithQualityHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpContentCodingWithQualityHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpContentCodingWithQualityHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpContentCodingWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpContentCodingWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpContentCodingWithQualityHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpContentCodingWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x33f9653du, 0xeedu, 0x5368u, 0xa51e98385191f86fuL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpContentCodingWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x916e6271u, 0xcef6u, 0x53b8u, 0xb93fdc8dca559e50uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpContentCodingWithQualityHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentCodingWithQualityHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c0d753eu, 0xe899u, 0x4378u, 0xb5c8412d820711ccuL)
    }
}

private fun abiIHttpContentDispositionHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt64: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)

class IReference_UInt64(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIReference_1_6_32106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)
    }
}

private fun abiIHttpContentDispositionHeaderValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValue_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentDispositionHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentDispositionHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpContentDispositionHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(dispositionType: String) : this(newHttpContentDispositionHeaderValue0(dispositionType))
    var dispositionType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpContentDispositionHeaderValue_7(ptr, h0))
        }
    var fileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpContentDispositionHeaderValue_9(ptr, h0))
        }
    var fileNameStar: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpContentDispositionHeaderValue_11(ptr, h0))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpContentDispositionHeaderValue_13(ptr, h0))
        }
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_14(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    var size: windows.web.http.headers.IReference_UInt64?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentDispositionHeaderValue_15(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt64(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)) }
            checkHresult(abiIHttpContentDispositionHeaderValue_16(ptr, q0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentDispositionHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2a2eedcu, 0x2629u, 0x4b49u, 0x990896a168e9365euL)
        fun parse(input: String): windows.web.http.headers.HttpContentDispositionHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContentDispositionHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpContentDispositionHeaderValue", guidOf(0x29c56067u, 0x5a37u, 0x46e4u, 0xb074c5177d69ca66uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpContentDispositionHeaderValue(it) }
        }
    
    }
}

private fun newHttpContentDispositionHeaderValue0(dispositionType: String): COpaquePointer = memScoped {
    val h0 = hstringOf(dispositionType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentDispositionHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpContentDispositionHeaderValue", guidOf(0x9915bbc4u, 0x456cu, 0x4e81u, 0x8295b2ab3cbcf545uL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpContentHeaderCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_32106(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIHttpContentHeaderCollection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentHeaderCollection_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentHeaderCollection_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_6_32191(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_32192(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_32193(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_32194(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_32195(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_32196(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_32194(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_32195(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_32196(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_32197(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_32198(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_32199(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_32200(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

private fun abiIKeyValuePair_2_6_32201(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_32202(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_32201(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_32202(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.web.http.headers.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class HttpContentHeaderCollection(ptr: COpaquePointer) : ComIterable<windows.web.http.headers.IKeyValuePair_String_String?>(ptr) {
    constructor() : this(activate("Windows.Web.Http.Headers.HttpContentHeaderCollection"))
    var contentDisposition: windows.web.http.headers.HttpContentDispositionHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentDispositionHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpContentHeaderCollection_7(ptr, value?.ptr))
        }
    val contentEncoding: windows.web.http.headers.HttpContentCodingHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingHeaderValueCollection(it) }
    }
    val contentLanguage: windows.web.http.headers.HttpLanguageHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_9(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpLanguageHeaderValueCollection(it) }
    }
    var contentLength: windows.web.http.headers.IReference_UInt64?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_10(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt64(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x6755e376u, 0x53bbu, 0x568bu, 0xa11d17239868309euL)) }
            checkHresult(abiIHttpContentHeaderCollection_11(ptr, q0))
        }
    var contentLocation: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpContentHeaderCollection_13(ptr, value?.ptr))
        }
    var contentMD5: windows.storage.streams.IBuffer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_14(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIHttpContentHeaderCollection_15(ptr, q0))
        }
    var contentRange: windows.web.http.headers.HttpContentRangeHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_16(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentRangeHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpContentHeaderCollection_17(ptr, value?.ptr))
        }
    var contentType: windows.web.http.headers.HttpMediaTypeHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_18(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMediaTypeHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpContentHeaderCollection_19(ptr, value?.ptr))
        }
    var expires: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_20(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpContentHeaderCollection_21(ptr, q0))
        }
    var lastModified: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentHeaderCollection_22(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpContentHeaderCollection_23(ptr, q0))
        }
    fun append(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiIHttpContentHeaderCollection_24(ptr, h0, h1))
        Unit
    }
    fun tryAppendWithoutValidation(name: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpContentHeaderCollection_25(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_32191(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_32192(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_32193(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.web.http.headers.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_32197(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_32198(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_32199(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_32200(query(this@HttpContentHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL))))
        Unit
    }
    override fun first(): windows.web.http.headers.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpContentHeaderCollection.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_IKeyValuePair_String_String(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentHeaderCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40612a44u, 0x47aeu, 0x4b7eu, 0x912469628b64aa18uL)
    }
}

private fun abiIHttpContentRangeHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentRangeHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentRangeHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentRangeHeaderValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentRangeHeaderValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpContentRangeHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpContentRangeHeaderValueFactory_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIHttpContentRangeHeaderValueFactory_7(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2))

private fun abiIHttpContentRangeHeaderValueFactory_8(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong(), address(a3))

class HttpContentRangeHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(length: ULong) : this(newHttpContentRangeHeaderValue0(length))
    constructor(from: ULong, to: ULong) : this(newHttpContentRangeHeaderValue1(from, to))
    constructor(from: ULong, to: ULong, length: ULong) : this(newHttpContentRangeHeaderValue2(from, to, length))
    val firstBytePosition: windows.web.http.headers.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentRangeHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt64(it) }
    }
    val lastBytePosition: windows.web.http.headers.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentRangeHeaderValue_7(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt64(it) }
    }
    val length: windows.web.http.headers.IReference_UInt64? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentRangeHeaderValue_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt64(it) }
    }
    var unit: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpContentRangeHeaderValue_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpContentRangeHeaderValue_10(ptr, h0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpContentRangeHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d967d3u, 0xa4f6u, 0x495cu, 0x95308579fcba8aa9uL)
        fun parse(input: String): windows.web.http.headers.HttpContentRangeHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpContentRangeHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpContentRangeHeaderValue", guidOf(0x80a346cau, 0x174cu, 0x4faeu, 0x821c134cd294aa38uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpContentRangeHeaderValue(it) }
        }
    
    }
}

private fun newHttpContentRangeHeaderValue0(length: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentRangeHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpContentRangeHeaderValue", guidOf(0x3f5bd691u, 0xa03cu, 0x4456u, 0x9a6fef27ecd03caeuL)), length, out.ptr))
    out.value!!
}

private fun newHttpContentRangeHeaderValue1(from: ULong, to: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentRangeHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpContentRangeHeaderValue", guidOf(0x3f5bd691u, 0xa03cu, 0x4456u, 0x9a6fef27ecd03caeuL)), from, to, out.ptr))
    out.value!!
}

private fun newHttpContentRangeHeaderValue2(from: ULong, to: ULong, length: ULong): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpContentRangeHeaderValueFactory_8(factory("Windows.Web.Http.Headers.HttpContentRangeHeaderValue", guidOf(0x3f5bd691u, 0xa03cu, 0x4456u, 0x9a6fef27ecd03caeuL)), from, to, length, out.ptr))
    out.value!!
}

private fun abiIHttpCookiePairHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookiePairHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookiePairHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookiePairHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpCookiePairHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpCookiePairHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpCookiePairHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newHttpCookiePairHeaderValue0(name))
    constructor(name: String, value0: String) : this(newHttpCookiePairHeaderValue1(name, value0))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookiePairHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCookiePairHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpCookiePairHeaderValue_8(ptr, h0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpCookiePairHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbd46217u, 0x4b29u, 0x412bu, 0xbd90b3d814ab8e1buL)
        fun parse(input: String): windows.web.http.headers.HttpCookiePairHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpCookiePairHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpCookiePairHeaderValue", guidOf(0x6e866d48u, 0x6afu, 0x4462u, 0x815899388d5dca81uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpCookiePairHeaderValue(it) }
        }
    
    }
}

private fun newHttpCookiePairHeaderValue0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpCookiePairHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpCookiePairHeaderValue", guidOf(0x635e326fu, 0x146fu, 0x4f56u, 0xaa212cb7d6d58b1euL)), h0, out.ptr))
    out.value!!
}

private fun newHttpCookiePairHeaderValue1(name: String, value0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpCookiePairHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpCookiePairHeaderValue", guidOf(0x635e326fu, 0x146fu, 0x4f56u, 0xaa212cb7d6d58b1euL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpCookiePairHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCookiePairHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpCookiePairHeaderValue: CValue<GUID> get() = guidOf(0xad89192du, 0x6ef8u, 0x56b5u, 0xa4dce48d0e85d569uL)

class IVectorView_HttpCookiePairHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpCookiePairHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpCookiePairHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCookiePairHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad89192du, 0x6ef8u, 0x56b5u, 0xa4dce48d0e85d569uL)
    }
}

val IID_IIterator_HttpCookiePairHeaderValue: CValue<GUID> get() = guidOf(0xed3b6323u, 0xb1c3u, 0x558bu, 0x99170826c4a9e8c0uL)

class IIterator_HttpCookiePairHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpCookiePairHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpCookiePairHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCookiePairHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed3b6323u, 0xb1c3u, 0x558bu, 0x99170826c4a9e8c0uL)
    }
}

class HttpCookiePairHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpCookiePairHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpCookiePairHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpCookiePairHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpCookiePairHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCookiePairHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpCookiePairHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpCookiePairHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpCookiePairHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpCookiePairHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpCookiePairHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0xbc196aceu, 0x8a56u, 0x5fd0u, 0x9878c807edd8645auL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpCookiePairHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0x16773244u, 0x5011u, 0x5244u, 0xbb0014db4cf71005uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpCookiePairHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpCookiePairHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3f44350u, 0x581eu, 0x4eccu, 0x9f59e507d04f06e6uL)
    }
}

private fun abiIHttpCredentialsHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCredentialsHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCredentialsHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpCredentialsHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpCredentialsHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIHttpCredentialsHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpCredentialsHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(scheme: String) : this(newHttpCredentialsHeaderValue0(scheme))
    constructor(scheme: String, token: String) : this(newHttpCredentialsHeaderValue1(scheme, token))
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCredentialsHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    val scheme: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCredentialsHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val token: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpCredentialsHeaderValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpCredentialsHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc34cc3cbu, 0x542eu, 0x4177u, 0xa6c7b674ce193fbfuL)
        fun parse(input: String): windows.web.http.headers.HttpCredentialsHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpCredentialsHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpCredentialsHeaderValue", guidOf(0xa69b2be6u, 0xce8cu, 0x4443u, 0xa35a1b727b131036uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpCredentialsHeaderValue(it) }
        }
    
    }
}

private fun newHttpCredentialsHeaderValue0(scheme: String): COpaquePointer = memScoped {
    val h0 = hstringOf(scheme)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpCredentialsHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpCredentialsHeaderValue", guidOf(0xf21d9e91u, 0x4d1cu, 0x4182u, 0xbfd134470a62f950uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpCredentialsHeaderValue1(scheme: String, token: String): COpaquePointer = memScoped {
    val h0 = hstringOf(scheme)
    val h1 = hstringOf(token)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpCredentialsHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpCredentialsHeaderValue", guidOf(0xf21d9e91u, 0x4d1cu, 0x4182u, 0xbfd134470a62f950uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpDateOrDeltaHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDateOrDeltaHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpDateOrDeltaHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpDateOrDeltaHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val date: windows.web.http.headers.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDateOrDeltaHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
    val delta: windows.web.http.headers.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpDateOrDeltaHeaderValue_7(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpDateOrDeltaHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeafcaa6au, 0xc4dcu, 0x49e2u, 0xa27d043adf5867a3uL)
        fun parse(input: String): windows.web.http.headers.HttpDateOrDeltaHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpDateOrDeltaHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpDateOrDeltaHeaderValue", guidOf(0x7c2659a8u, 0x6672u, 0x4e90u, 0x9a9af39766f7f576uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpDateOrDeltaHeaderValue(it) }
        }
    
    }
}

private fun abiIHttpExpectationHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpExpectationHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpExpectationHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpExpectationHeaderValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpExpectationHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpExpectationHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpExpectationHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpExpectationHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newHttpExpectationHeaderValue0(name))
    constructor(name: String, value0: String) : this(newHttpExpectationHeaderValue1(name, value0))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpExpectationHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpExpectationHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpExpectationHeaderValue_8(ptr, h0))
        }
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpExpectationHeaderValue_9(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpExpectationHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce585cdu, 0x3a99u, 0x43afu, 0xa2e6ec232fea9658uL)
        fun parse(input: String): windows.web.http.headers.HttpExpectationHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpExpectationHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpExpectationHeaderValue", guidOf(0x3019abe2u, 0xcfe5u, 0x473bu, 0xa57ffba5b14eb257uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpExpectationHeaderValue(it) }
        }
    
    }
}

private fun newHttpExpectationHeaderValue0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpExpectationHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpExpectationHeaderValue", guidOf(0x4ea275cbu, 0xd53eu, 0x4868u, 0x88561e21a5030dc0uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpExpectationHeaderValue1(name: String, value0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpExpectationHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpExpectationHeaderValue", guidOf(0x4ea275cbu, 0xd53eu, 0x4868u, 0x88561e21a5030dc0uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpExpectationHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpExpectationHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpExpectationHeaderValue: CValue<GUID> get() = guidOf(0x71a22f32u, 0xa3c0u, 0x574bu, 0x87b4127199cc7d5euL)

class IVectorView_HttpExpectationHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpExpectationHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpExpectationHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpExpectationHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71a22f32u, 0xa3c0u, 0x574bu, 0x87b4127199cc7d5euL)
    }
}

val IID_IIterator_HttpExpectationHeaderValue: CValue<GUID> get() = guidOf(0x6b72326au, 0x46b1u, 0x5d80u, 0xa162c5f45be02e2buL)

class IIterator_HttpExpectationHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpExpectationHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpExpectationHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpExpectationHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b72326au, 0x46b1u, 0x5d80u, 0xa162c5f45be02e2buL)
    }
}

class HttpExpectationHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpExpectationHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpExpectationHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpExpectationHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpExpectationHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpExpectationHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpExpectationHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpExpectationHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpExpectationHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpExpectationHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpExpectationHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x18e138eeu, 0xfec7u, 0x527du, 0x8693deebca4f3dcduL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpExpectationHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0xa391c2bu, 0x13c3u, 0x59b8u, 0x866213affb9d1754uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpExpectationHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpExpectationHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe78521b3u, 0xa0e2u, 0x4ac4u, 0x9e6679706cb9fd58uL)
    }
}

private fun abiIHttpLanguageHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpLanguageHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_Language: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)

class IVectorView_Language(ptr: COpaquePointer) : ComVector<windows.globalization.Language?>(ptr) {
    override operator fun get(index: UInt): windows.globalization.Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144b0f3du, 0x2d59u, 0x5dd2u, 0xb012908ec3e06435uL)
    }
}

val IID_IIterator_Language: CValue<GUID> get() = guidOf(0x30e99ae6u, 0xf414u, 0x5243u, 0x8db2aab38ea3f1f1uL)

class IIterator_Language(ptr: COpaquePointer) : ComIterator<windows.globalization.Language?>(ptr) {
    override val current: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30e99ae6u, 0xf414u, 0x5243u, 0x8db2aab38ea3f1f1uL)
    }
}

class HttpLanguageHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.globalization.Language?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpLanguageHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpLanguageHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.globalization.Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), index, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_Language(it) }
    }
    operator fun set(index: UInt, value0: windows.globalization.Language?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.globalization.Language?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), index))
        Unit
    }
    fun append(value0: windows.globalization.Language?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0xdcf2525au, 0x42c0u, 0x501du, 0x9fcb471fae060396uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_Language? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0x48409a10u, 0x61b6u, 0x5db1u, 0xa69d8abc46ac608auL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_Language(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpLanguageHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ebd7ca3u, 0x8219u, 0x44f6u, 0x99028c56dfd3340cuL)
    }
}

private fun abiIHttpLanguageRangeWithQualityHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpLanguageRangeWithQualityHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpLanguageRangeWithQualityHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpLanguageRangeWithQualityHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpLanguageRangeWithQualityHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class HttpLanguageRangeWithQualityHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageRange: String) : this(newHttpLanguageRangeWithQualityHeaderValue0(languageRange))
    constructor(languageRange: String, quality: Double) : this(newHttpLanguageRangeWithQualityHeaderValue1(languageRange, quality))
    val languageRange: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpLanguageRangeWithQualityHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val quality: windows.web.http.headers.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpLanguageRangeWithQualityHeaderValue_7(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_Double(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpLanguageRangeWithQualityHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7256e102u, 0x80u, 0x4db4u, 0xa0837de7b2e5ba4cuL)
        fun parse(input: String): windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpLanguageRangeWithQualityHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpLanguageRangeWithQualityHeaderValue", guidOf(0x2541e146u, 0xf308u, 0x46f5u, 0xb69542f54024ec68uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue(it) }
        }
    
    }
}

private fun newHttpLanguageRangeWithQualityHeaderValue0(languageRange: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageRange)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpLanguageRangeWithQualityHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpLanguageRangeWithQualityHeaderValue", guidOf(0x7bb83970u, 0x780fu, 0x4c83u, 0x9fe4dc3087f6bd55uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpLanguageRangeWithQualityHeaderValue1(languageRange: String, quality: Double): COpaquePointer = memScoped {
    val h0 = hstringOf(languageRange)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpLanguageRangeWithQualityHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpLanguageRangeWithQualityHeaderValue", guidOf(0x7bb83970u, 0x780fu, 0x4c83u, 0x9fe4dc3087f6bd55uL)), h0, quality, out.ptr))
    out.value!!
}

private fun abiIHttpLanguageRangeWithQualityHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpLanguageRangeWithQualityHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpLanguageRangeWithQualityHeaderValue: CValue<GUID> get() = guidOf(0x551fb7fbu, 0xce42u, 0x5ffdu, 0xa2e02a6ce1698070uL)

class IVectorView_HttpLanguageRangeWithQualityHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x551fb7fbu, 0xce42u, 0x5ffdu, 0xa2e02a6ce1698070uL)
    }
}

val IID_IIterator_HttpLanguageRangeWithQualityHeaderValue: CValue<GUID> get() = guidOf(0xa25503deu, 0x4aefu, 0x5ef4u, 0x9f065df4094051beuL)

class IIterator_HttpLanguageRangeWithQualityHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa25503deu, 0x4aefu, 0x5ef4u, 0x9f065df4094051beuL)
    }
}

class HttpLanguageRangeWithQualityHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpLanguageRangeWithQualityHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpLanguageRangeWithQualityHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpLanguageRangeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpLanguageRangeWithQualityHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xb6df6da2u, 0x8d92u, 0x5270u, 0x9584d6a9a931586duL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpLanguageRangeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0xc5a4a0du, 0xdbb7u, 0x5abfu, 0xa5fdc3b98d9c1487uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpLanguageRangeWithQualityHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpLanguageRangeWithQualityHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x885d5abdu, 0x4b4fu, 0x480au, 0x89ce8aedcee6e3a0uL)
    }
}

private fun abiIHttpMediaTypeHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeHeaderValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeHeaderValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpMediaTypeHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpMediaTypeHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(mediaType: String) : this(newHttpMediaTypeHeaderValue0(mediaType))
    var charSet: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpMediaTypeHeaderValue_7(ptr, h0))
        }
    var mediaType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeHeaderValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpMediaTypeHeaderValue_9(ptr, h0))
        }
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeHeaderValue_10(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpMediaTypeHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16b28533u, 0xe728u, 0x4fcbu, 0xbdb008a431a14844uL)
        fun parse(input: String): windows.web.http.headers.HttpMediaTypeHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMediaTypeHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpMediaTypeHeaderValue", guidOf(0xe04d83dfu, 0x1d41u, 0x4d8cu, 0xa2de6fd2ed87399buL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpMediaTypeHeaderValue(it) }
        }
    
    }
}

private fun newHttpMediaTypeHeaderValue0(mediaType: String): COpaquePointer = memScoped {
    val h0 = hstringOf(mediaType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMediaTypeHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpMediaTypeHeaderValue", guidOf(0xbed747a8u, 0xcd17u, 0x42ddu, 0x9367ab9c5b56dd7duL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpMediaTypeWithQualityHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpMediaTypeWithQualityHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpMediaTypeWithQualityHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class HttpMediaTypeWithQualityHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(mediaType: String) : this(newHttpMediaTypeWithQualityHeaderValue0(mediaType))
    constructor(mediaType: String, quality: Double) : this(newHttpMediaTypeWithQualityHeaderValue1(mediaType, quality))
    var charSet: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_7(ptr, h0))
        }
    var mediaType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_9(ptr, h0))
        }
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_10(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    var quality: windows.web.http.headers.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_11(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIHttpMediaTypeWithQualityHeaderValue_12(ptr, q0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpMediaTypeWithQualityHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x188d5e32u, 0x76beu, 0x44a0u, 0xb1cd2074bded2ddeuL)
        fun parse(input: String): windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpMediaTypeWithQualityHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpMediaTypeWithQualityHeaderValue", guidOf(0x5b070cd9u, 0xb560u, 0x4fc8u, 0x98357e6c0a657b24uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue(it) }
        }
    
    }
}

private fun newHttpMediaTypeWithQualityHeaderValue0(mediaType: String): COpaquePointer = memScoped {
    val h0 = hstringOf(mediaType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMediaTypeWithQualityHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpMediaTypeWithQualityHeaderValue", guidOf(0x4c6d20f4u, 0x9457u, 0x44e6u, 0xa323d122b958780buL)), h0, out.ptr))
    out.value!!
}

private fun newHttpMediaTypeWithQualityHeaderValue1(mediaType: String, quality: Double): COpaquePointer = memScoped {
    val h0 = hstringOf(mediaType)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpMediaTypeWithQualityHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpMediaTypeWithQualityHeaderValue", guidOf(0x4c6d20f4u, 0x9457u, 0x44e6u, 0xa323d122b958780buL)), h0, quality, out.ptr))
    out.value!!
}

private fun abiIHttpMediaTypeWithQualityHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMediaTypeWithQualityHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpMediaTypeWithQualityHeaderValue: CValue<GUID> get() = guidOf(0xf1c1e9bdu, 0x1a6u, 0x5bd3u, 0xaf7bc14220a645c0uL)

class IVectorView_HttpMediaTypeWithQualityHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1c1e9bdu, 0x1a6u, 0x5bd3u, 0xaf7bc14220a645c0uL)
    }
}

val IID_IIterator_HttpMediaTypeWithQualityHeaderValue: CValue<GUID> get() = guidOf(0x6a2084a3u, 0x941au, 0x5528u, 0xa2ec28cf1ff9b1a9uL)

class IIterator_HttpMediaTypeWithQualityHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a2084a3u, 0x941au, 0x5528u, 0xa2ec28cf1ff9b1a9uL)
    }
}

class HttpMediaTypeWithQualityHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpMediaTypeWithQualityHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpMediaTypeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpMediaTypeWithQualityHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpMediaTypeWithQualityHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xc18538f7u, 0xc256u, 0x5666u, 0x88682225af3574b6uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpMediaTypeWithQualityHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0xffc7dfdeu, 0x58b8u, 0x51e9u, 0xb33b65a5d6a4e24cuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpMediaTypeWithQualityHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpMediaTypeWithQualityHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c0c6b73u, 0x1342u, 0x4587u, 0xa05618d02ff67165uL)
    }
}

private fun abiIHttpMethodHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMethodHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpMethod: CValue<GUID> get() = guidOf(0xef132fb7u, 0xd286u, 0x5327u, 0xb38abe7d008328feuL)

class IVectorView_HttpMethod(ptr: COpaquePointer) : ComVector<windows.web.http.HttpMethod?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.HttpMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.HttpMethod(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef132fb7u, 0xd286u, 0x5327u, 0xb38abe7d008328feuL)
    }
}

val IID_IIterator_HttpMethod: CValue<GUID> get() = guidOf(0xd13a880fu, 0xd612u, 0x50cfu, 0xa6f9dd96f916f491uL)

class IIterator_HttpMethod(ptr: COpaquePointer) : ComIterator<windows.web.http.HttpMethod?>(ptr) {
    override val current: windows.web.http.HttpMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.HttpMethod(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd13a880fu, 0xd612u, 0x50cfu, 0xa6f9dd96f916f491uL)
    }
}

class HttpMethodHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.HttpMethod?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpMethodHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpMethodHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.HttpMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), index, out.ptr))
        out.value?.let { windows.web.http.HttpMethod(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpMethod(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.HttpMethod?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.HttpMethod?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.HttpMethod?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x228a73a2u, 0xa509u, 0x5a78u, 0xbd7fdb94ba0bef21uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpMethod? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0xc088bb1au, 0xdc61u, 0x57e1u, 0xb96778dab3541da5uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpMethod(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpMethodHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43bc3ff4u, 0x6119u, 0x4adfu, 0x938c34bfffcf92eduL)
    }
}

private fun abiIHttpNameValueHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpNameValueHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpNameValueHeaderValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpNameValueHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpNameValueHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpNameValueHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpNameValueHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newHttpNameValueHeaderValue0(name))
    constructor(name: String, value0: String) : this(newHttpNameValueHeaderValue1(name, value0))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpNameValueHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpNameValueHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpNameValueHeaderValue_8(ptr, h0))
        }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpNameValueHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ba7463u, 0x5b9au, 0x4d1bu, 0x93f9aa5b44ecfddfuL)
        fun parse(input: String): windows.web.http.headers.HttpNameValueHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpNameValueHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpNameValueHeaderValue", guidOf(0xffd4030fu, 0x1130u, 0x4152u, 0x8659256909a9d115uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpNameValueHeaderValue(it) }
        }
    
    }
}

private fun newHttpNameValueHeaderValue0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpNameValueHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpNameValueHeaderValue", guidOf(0x770e2267u, 0xcbf8u, 0x4736u, 0xa92593fbe10c7ca8uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpNameValueHeaderValue1(name: String, value0: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpNameValueHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpNameValueHeaderValue", guidOf(0x770e2267u, 0xcbf8u, 0x4736u, 0xa92593fbe10c7ca8uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpProductHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpProductHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpProductHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpProductHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpProductHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpProductHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(productName: String) : this(newHttpProductHeaderValue0(productName))
    constructor(productName: String, productVersion: String) : this(newHttpProductHeaderValue1(productName, productVersion))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpProductHeaderValue_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val version: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpProductHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpProductHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4feee03u, 0xebd4u, 0x4160u, 0xb9ff807c5183b6e6uL)
        fun parse(input: String): windows.web.http.headers.HttpProductHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpProductHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpProductHeaderValue", guidOf(0x90c33e29u, 0xbefcu, 0x4337u, 0xbe6249f097975f53uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpProductHeaderValue(it) }
        }
    
    }
}

private fun newHttpProductHeaderValue0(productName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(productName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpProductHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpProductHeaderValue", guidOf(0x611aa4f5u, 0x82bcu, 0x42fbu, 0x977bdc00536e5e86uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpProductHeaderValue1(productName: String, productVersion: String): COpaquePointer = memScoped {
    val h0 = hstringOf(productName)
    val h1 = hstringOf(productVersion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpProductHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpProductHeaderValue", guidOf(0x611aa4f5u, 0x82bcu, 0x42fbu, 0x977bdc00536e5e86uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpProductInfoHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpProductInfoHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpProductInfoHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpProductInfoHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpProductInfoHeaderValueFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpProductInfoHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(productComment: String) : this(newHttpProductInfoHeaderValue0(productComment))
    constructor(productName: String, productVersion: String) : this(newHttpProductInfoHeaderValue1(productName, productVersion))
    val product: windows.web.http.headers.HttpProductHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpProductInfoHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpProductHeaderValue(it) }
    }
    val comment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpProductInfoHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpProductInfoHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b1a8732u, 0x4c35u, 0x486au, 0x966f646489198e4duL)
        fun parse(input: String): windows.web.http.headers.HttpProductInfoHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpProductInfoHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpProductInfoHeaderValue", guidOf(0xdb7fd857u, 0x327au, 0x4e73u, 0x81e57059a302b042uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpProductInfoHeaderValue(it) }
        }
    
    }
}

private fun newHttpProductInfoHeaderValue0(productComment: String): COpaquePointer = memScoped {
    val h0 = hstringOf(productComment)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpProductInfoHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpProductInfoHeaderValue", guidOf(0x24220fbeu, 0xeabeu, 0x4464u, 0xb460ec010b7c41e2uL)), h0, out.ptr))
    out.value!!
}

private fun newHttpProductInfoHeaderValue1(productName: String, productVersion: String): COpaquePointer = memScoped {
    val h0 = hstringOf(productName)
    val h1 = hstringOf(productVersion)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpProductInfoHeaderValueFactory_7(factory("Windows.Web.Http.Headers.HttpProductInfoHeaderValue", guidOf(0x24220fbeu, 0xeabeu, 0x4464u, 0xb460ec010b7c41e2uL)), h0, h1, out.ptr))
    out.value!!
}

private fun abiIHttpProductInfoHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpProductInfoHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpProductInfoHeaderValue: CValue<GUID> get() = guidOf(0x82fef9f0u, 0xe283u, 0x5279u, 0xaa50f0b3e5726a86uL)

class IVectorView_HttpProductInfoHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpProductInfoHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpProductInfoHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpProductInfoHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82fef9f0u, 0xe283u, 0x5279u, 0xaa50f0b3e5726a86uL)
    }
}

val IID_IIterator_HttpProductInfoHeaderValue: CValue<GUID> get() = guidOf(0x4f785951u, 0xb59cu, 0x5108u, 0xb0cd1437578af49cuL)

class IIterator_HttpProductInfoHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpProductInfoHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpProductInfoHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpProductInfoHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f785951u, 0xb59cu, 0x5108u, 0xb0cd1437578af49cuL)
    }
}

class HttpProductInfoHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpProductInfoHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpProductInfoHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpProductInfoHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpProductInfoHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpProductInfoHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpProductInfoHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpProductInfoHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpProductInfoHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpProductInfoHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpProductInfoHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x69392060u, 0x6c0fu, 0x5de6u, 0x8cedf14fc1b83376uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpProductInfoHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0xbf97cf99u, 0xe614u, 0x5765u, 0xbad7161ae3a93ae9uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpProductInfoHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpProductInfoHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x877df74au, 0xd69bu, 0x44f8u, 0xad4f453af9c42ed0uL)
    }
}

private fun abiIHttpRequestHeaderCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_32106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIHttpRequestHeaderCollection_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpRequestHeaderCollection_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpRequestHeaderCollection_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpRequestHeaderCollection(ptr: COpaquePointer) : ComIterable<windows.web.http.headers.IKeyValuePair_String_String?>(ptr) {
    val accept: windows.web.http.headers.HttpMediaTypeWithQualityHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMediaTypeWithQualityHeaderValueCollection(it) }
    }
    val acceptEncoding: windows.web.http.headers.HttpContentCodingWithQualityHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_7(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpContentCodingWithQualityHeaderValueCollection(it) }
    }
    val acceptLanguage: windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpLanguageRangeWithQualityHeaderValueCollection(it) }
    }
    var authorization: windows.web.http.headers.HttpCredentialsHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_9(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCredentialsHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestHeaderCollection_10(ptr, value?.ptr))
        }
    val cacheControl: windows.web.http.headers.HttpCacheDirectiveHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_11(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCacheDirectiveHeaderValueCollection(it) }
    }
    val connection: windows.web.http.headers.HttpConnectionOptionHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_12(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValueCollection(it) }
    }
    val cookie: windows.web.http.headers.HttpCookiePairHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_13(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCookiePairHeaderValueCollection(it) }
    }
    var date: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_14(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpRequestHeaderCollection_15(ptr, q0))
        }
    val expect: windows.web.http.headers.HttpExpectationHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_16(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpExpectationHeaderValueCollection(it) }
    }
    var from: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpRequestHeaderCollection_18(ptr, h0))
        }
    var host: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_19(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestHeaderCollection_20(ptr, value?.ptr))
        }
    var ifModifiedSince: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_21(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpRequestHeaderCollection_22(ptr, q0))
        }
    var ifUnmodifiedSince: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_23(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpRequestHeaderCollection_24(ptr, q0))
        }
    var maxForwards: windows.web.http.headers.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_25(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIHttpRequestHeaderCollection_26(ptr, q0))
        }
    var proxyAuthorization: windows.web.http.headers.HttpCredentialsHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_27(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCredentialsHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestHeaderCollection_28(ptr, value?.ptr))
        }
    var referer: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_29(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpRequestHeaderCollection_30(ptr, value?.ptr))
        }
    val transferEncoding: windows.web.http.headers.HttpTransferCodingHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_31(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValueCollection(it) }
    }
    val userAgent: windows.web.http.headers.HttpProductInfoHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpRequestHeaderCollection_32(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpProductInfoHeaderValueCollection(it) }
    }
    fun append(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiIHttpRequestHeaderCollection_33(ptr, h0, h1))
        Unit
    }
    fun tryAppendWithoutValidation(name: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpRequestHeaderCollection_34(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_32191(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_32192(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_32193(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.web.http.headers.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_32197(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_32198(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_32199(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_32200(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL))))
        Unit
    }
    override fun first(): windows.web.http.headers.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpRequestHeaderCollection.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_IKeyValuePair_String_String(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpRequestHeaderCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf40329bu, 0xb544u, 0x469bu, 0x86b9ac3d466fea36uL)
    }
}

private fun abiIHttpResponseHeaderCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpResponseHeaderCollection_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpResponseHeaderCollection_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class HttpResponseHeaderCollection(ptr: COpaquePointer) : ComIterable<windows.web.http.headers.IKeyValuePair_String_String?>(ptr) {
    var age: windows.web.http.headers.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIHttpResponseHeaderCollection_7(ptr, q0))
        }
    val allow: windows.web.http.headers.HttpMethodHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_8(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpMethodHeaderValueCollection(it) }
    }
    val cacheControl: windows.web.http.headers.HttpCacheDirectiveHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_9(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpCacheDirectiveHeaderValueCollection(it) }
    }
    val connection: windows.web.http.headers.HttpConnectionOptionHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_10(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpConnectionOptionHeaderValueCollection(it) }
    }
    var date: windows.web.http.headers.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_11(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIHttpResponseHeaderCollection_12(ptr, q0))
        }
    var location: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseHeaderCollection_14(ptr, value?.ptr))
        }
    val proxyAuthenticate: windows.web.http.headers.HttpChallengeHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_15(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpChallengeHeaderValueCollection(it) }
    }
    var retryAfter: windows.web.http.headers.HttpDateOrDeltaHeaderValue?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_16(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpDateOrDeltaHeaderValue(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIHttpResponseHeaderCollection_17(ptr, value?.ptr))
        }
    val transferEncoding: windows.web.http.headers.HttpTransferCodingHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_18(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValueCollection(it) }
    }
    val wwwAuthenticate: windows.web.http.headers.HttpChallengeHeaderValueCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpResponseHeaderCollection_19(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpChallengeHeaderValueCollection(it) }
    }
    fun append(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiIHttpResponseHeaderCollection_20(ptr, h0, h1))
        Unit
    }
    fun tryAppendWithoutValidation(name: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpResponseHeaderCollection_21(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_32191(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_32192(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_32193(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.web.http.headers.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_32197(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), out.ptr))
        out.value?.let { windows.web.http.headers.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_32198(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_32199(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_32200(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL))))
        Unit
    }
    override fun first(): windows.web.http.headers.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpResponseHeaderCollection.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_IKeyValuePair_String_String(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpResponseHeaderCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a990969u, 0xfa3fu, 0x41edu, 0xaac6bf957975c16buL)
    }
}

private fun abiIHttpTransferCodingHeaderValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpTransferCodingHeaderValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpTransferCodingHeaderValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHttpTransferCodingHeaderValueFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HttpTransferCodingHeaderValue(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(input: String) : this(newHttpTransferCodingHeaderValue0(input))
    val parameters: windows.web.http.headers.IVector_HttpNameValueHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpTransferCodingHeaderValue_6(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.IVector_HttpNameValueHeaderValue(it) }
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpTransferCodingHeaderValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpTransferCodingHeaderValue.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x436f32f9u, 0x3dedu, 0x42bdu, 0xb38a5496a2511ce6uL)
        fun parse(input: String): windows.web.http.headers.HttpTransferCodingHeaderValue? = memScoped {
            val h0 = hstringOf(input)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHttpTransferCodingHeaderValueStatics_6(factory("Windows.Web.Http.Headers.HttpTransferCodingHeaderValue", guidOf(0x6ab8892au, 0x1a98u, 0x4d32u, 0xa9067470a9875ce5uL)), h0, out.ptr))
            out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValue(it) }
        }
    
    }
}

private fun newHttpTransferCodingHeaderValue0(input: String): COpaquePointer = memScoped {
    val h0 = hstringOf(input)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHttpTransferCodingHeaderValueFactory_6(factory("Windows.Web.Http.Headers.HttpTransferCodingHeaderValue", guidOf(0xbb62dffcu, 0xe361u, 0x4f08u, 0x8e4fc9e723de703buL)), h0, out.ptr))
    out.value!!
}

private fun abiIHttpTransferCodingHeaderValueCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpTransferCodingHeaderValueCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_HttpTransferCodingHeaderValue: CValue<GUID> get() = guidOf(0x25c1a8d6u, 0x229bu, 0x5421u, 0xb3b3b7ef078fad7fuL)

class IVectorView_HttpTransferCodingHeaderValue(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpTransferCodingHeaderValue?>(ptr) {
    override operator fun get(index: UInt): windows.web.http.headers.HttpTransferCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_32119(ptr, index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_32120(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25c1a8d6u, 0x229bu, 0x5421u, 0xb3b3b7ef078fad7fuL)
    }
}

val IID_IIterator_HttpTransferCodingHeaderValue: CValue<GUID> get() = guidOf(0x49e58decu, 0xb5cdu, 0x5ba4u, 0xa603365d1588ad4cuL)

class IIterator_HttpTransferCodingHeaderValue(ptr: COpaquePointer) : ComIterator<windows.web.http.headers.HttpTransferCodingHeaderValue?>(ptr) {
    override val current: windows.web.http.headers.HttpTransferCodingHeaderValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_32128(ptr, out.ptr))
        out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_32129(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_32130(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49e58decu, 0xb5cdu, 0x5ba4u, 0xa603365d1588ad4cuL)
    }
}

class HttpTransferCodingHeaderValueCollection(ptr: COpaquePointer) : ComVector<windows.web.http.headers.HttpTransferCodingHeaderValue?>(ptr) {
    fun parseAdd(input: String): Unit = memScoped {
        val h0 = hstringOf(input)
        checkHresult(abiIHttpTransferCodingHeaderValueCollection_6(ptr, h0))
        Unit
    }
    fun tryParseAdd(input: String): Boolean = memScoped {
        val h0 = hstringOf(input)
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpTransferCodingHeaderValueCollection_7(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    override operator fun get(index: UInt): windows.web.http.headers.HttpTransferCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_32117(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), index, out.ptr))
        out.value?.let { windows.web.http.headers.HttpTransferCodingHeaderValue(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_32118(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), out.ptr))
        out.value
    }
    fun getView(): windows.web.http.headers.IVectorView_HttpTransferCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_32121(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IVectorView_HttpTransferCodingHeaderValue(it) }
    }
    operator fun set(index: UInt, value0: windows.web.http.headers.HttpTransferCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_10_32122(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.web.http.headers.HttpTransferCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_11_32123(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_32124(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), index))
        Unit
    }
    fun append(value0: windows.web.http.headers.HttpTransferCodingHeaderValue?): Unit = memScoped {
        checkHresult(abiIVector_1_13_32125(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_32126(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_32127(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x38e72562u, 0xe17cu, 0x5d68u, 0xaad18e8a860b8969uL))))
        Unit
    }
    fun first(): windows.web.http.headers.IIterator_HttpTransferCodingHeaderValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_32131(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x57402048u, 0x38bfu, 0x5055u, 0xacb65c4da765e388uL)), out.ptr))
        out.value?.let { windows.web.http.headers.IIterator_HttpTransferCodingHeaderValue(it) }
    }
    override fun toString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStringable_6_32132(query(this@HttpTransferCodingHeaderValueCollection.ptr, guidOf(0x96369f54u, 0x8eb6u, 0x48f0u, 0xabcec1b211e627c3uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x202c8c34u, 0x2c03u, 0x49b8u, 0x966573e27cb2fc79uL)
    }
}

