@file:OptIn(ExperimentalForeignApi::class, ExperimentalNativeApi::class, ExperimentalAtomicApi::class)

package windows.runtime

import kotlinx.cinterop.*
import platform.windows.FORMAT_MESSAGE_FROM_SYSTEM
import platform.windows.FORMAT_MESSAGE_IGNORE_INSERTS
import platform.windows.FormatMessageW
import platform.windows.GetProcAddress
import platform.windows.LoadLibraryExW
import platform.windows.TlsAlloc
import platform.windows.TlsGetValue
import platform.windows.TlsSetValue
import kotlin.concurrent.atomics.AtomicInt
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.cancellation.CancellationException
import kotlin.coroutines.coroutineContext
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine
import kotlin.experimental.ExperimentalNativeApi
import kotlin.native.ref.createCleaner

class GUID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    @Suppress("DEPRECATION")
    companion object : CStructVar.Type(16, 4)

    var Data1: UInt
        get() = memberAt<UIntVar>(0).value
        set(value) {
            memberAt<UIntVar>(0).value = value
        }

    var Data2: UShort
        get() = memberAt<UShortVar>(4).value
        set(value) {
            memberAt<UShortVar>(4).value = value
        }

    var Data3: UShort
        get() = memberAt<UShortVar>(6).value
        set(value) {
            memberAt<UShortVar>(6).value = value
        }

    val Data4: CPointer<UByteVar> get() = arrayMemberAt(8)
}

class ComReference(ptr: COpaquePointer?) {
    private val held = AtomicLong(address(ptr))

    val ptr: COpaquePointer? get() = held.load().toCPointer()

    fun release() {
        val p = held.exchange(0L)
        if (p != 0L) releaseRef(p.toCPointer())
    }
}

open class ComObject(ptr: COpaquePointer) {
    private val reference = ComReference(ptr)
    private val cleaner = createCleaner(reference) { it.release() }

    val ptr: COpaquePointer get() = reference.ptr ?: throw IllegalStateException("the COM reference was released")

    val released: Boolean get() = reference.ptr == null

    fun release() = reference.release()

    fun queryInterface(iid: CValue<GUID>): COpaquePointer = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(call2(ptr, 0, address(iid.getPointer(this)), address(out.ptr)))
        out.value!!
    }
}

open class Inspectable(ptr: COpaquePointer) : ComObject(ptr)

abstract class ComVector<T>(ptr: COpaquePointer) : Inspectable(ptr), Iterable<T> {
    abstract val size: UInt

    abstract operator fun get(index: UInt): T

    override fun iterator(): Iterator<T> = object : Iterator<T> {
        private val count = size
        private var index = 0u

        override fun hasNext(): Boolean = index < count

        override fun next(): T {
            if (index >= count) throw NoSuchElementException()
            return get(index++)
        }
    }
}

abstract class ComIterator<T>(ptr: COpaquePointer) : Inspectable(ptr), Iterator<T> {
    abstract val current: T

    abstract val hasCurrent: Boolean

    abstract fun moveNext(): Boolean

    override fun hasNext(): Boolean = hasCurrent

    override fun next(): T {
        if (!hasCurrent) throw NoSuchElementException()
        val item = current
        moveNext()
        return item
    }
}

abstract class ComIterable<T>(ptr: COpaquePointer) : Inspectable(ptr), Iterable<T> {
    abstract fun first(): ComIterator<T>?

    override fun iterator(): Iterator<T> = first() ?: throw IllegalStateException("IIterable.First gave no iterator")
}

class EventToken internal constructor(source: COpaquePointer, private val remove: Int, private val token: Long) : ComObject(source), AutoCloseable {
    override fun close() {
        if (released) return
        val hr = call1(ptr, remove, token)
        release()
        checkHresult(hr)
    }
}

class AsyncCancel : AbstractCoroutineContextElement(AsyncCancel) {
    companion object Key : CoroutineContext.Key<AsyncCancel>

    internal var operation: Inspectable? = null

    fun cancel() {
        val info = operation ?: return
        checkHresult(call0(info.ptr, ASYNC_INFO_CANCEL))
    }
}

const val ASYNC_CANCELED = 2

private const val ASYNC_INFO_CANCEL = 9

@PublishedApi internal const val HANDLER_FAILED = 0x80004005u

private const val NO_INTERFACE = 0x80004002u

private const val NOT_IMPLEMENTED = 0x80004001u

private const val DELEGATE_WORDS = 8

private const val DELEGATE_TARGET = 5

private const val DELEGATE_IID = 6

@PublishedApi internal const val FACE_TARGET = 1

private const val SEARCH_SYSTEM32 = 0x800u

private val runtimeProcs = LongArray(7)

fun proc(procs: LongArray, slot: Int, dll: String, name: String): Long {
    val known = procs[slot]
    if (known != 0L) return known
    val library = LoadLibraryExW(dll, null, SEARCH_SYSTEM32) ?: throw IllegalStateException("System32 has no " + dll)
    val found = address(GetProcAddress(library, name) ?: throw IllegalStateException(dll + " has no " + name))
    procs[slot] = found
    return found
}

fun address(p: CPointer<*>?): Long = p.rawValue.toLong()

inline fun <reified T : CPointed> fieldAt(memory: COpaquePointer, offset: Long): T = (address(memory) + offset).toCPointer<T>()!!.pointed

fun shifted(memory: COpaquePointer, offset: Long): COpaquePointer = (address(memory) + offset).toCPointer<COpaque>()!!

fun byValue(p: CPointer<*>, size: Long): Long = when (size) {
    1L -> p.reinterpret<ByteVar>().pointed.value.toLong()
    2L -> p.reinterpret<ShortVar>().pointed.value.toLong()
    4L -> p.reinterpret<IntVar>().pointed.value.toLong()
    8L -> p.reinterpret<LongVar>().pointed.value
    else -> address(p)
}

fun method(self: COpaquePointer?, slot: Int): Long = self!!.reinterpret<LongVar>().pointed.value.toCPointer<LongVar>()!![slot]

fun call0(self: COpaquePointer?, slot: Int): Int = method(self, slot).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

fun call1(self: COpaquePointer?, slot: Int, a: Long): Int = method(self, slot).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a)

fun call2(self: COpaquePointer?, slot: Int, a: Long, b: Long): Int = method(self, slot).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a, b)

fun releaseRef(p: COpaquePointer?) {
    if (p != null) call0(p, 2)
}

fun addRef(p: COpaquePointer): COpaquePointer {
    call0(p, 1)
    return p
}

private val delegates = AtomicInt(0)

private val objects = AtomicInt(0)

private fun AtomicInt.bump(delta: Int): Int {
    var old = load()
    while (!compareAndSet(old, old + delta)) old = load()
    return old + delta
}

private val unknownIid = guidWords(guidOf(0u, 0u, 0u, 0xc000000000000046uL))

private val agileIid = guidWords(guidOf(0x94ea2b94u, 0xe9ccu, 0x49e0u, 0xc0ffee64ca8f5b90uL))

fun liveDelegates(): Int = delegates.load()

fun liveComObjects(): Int = objects.load()

class ComFace internal constructor(internal val vtable: CPointer<LongVar>, internal val iids: LongArray)

private class ComTarget(val target: Any, val block: CPointer<LongVar>, val faces: Array<out ComFace>) {
    val count = AtomicInt(1)
}

private fun guidWords(iid: CValue<GUID>): LongArray = memScoped {
    val words = iid.getPointer(this).reinterpret<LongVar>()
    longArrayOf(words[0], words[1])
}

private fun matches(iid: CPointer<LongVar>, words: LongArray): Boolean {
    var k = 0
    while (k < words.size) {
        if (iid[0] == words[k] && iid[1] == words[k + 1]) return true
        k += 2
    }
    return false
}

private fun comTarget(self: COpaquePointer?, word: Int): ComTarget = self!!.reinterpret<LongVar>()[word].toCPointer<COpaque>()!!.asStableRef<ComTarget>().get()

@PublishedApi internal fun targetOf(self: COpaquePointer?, word: Int): Any = comTarget(self, word).target

private fun answer(out: COpaquePointer?, found: COpaquePointer?): Int {
    out!!.reinterpret<COpaquePointerVar>().pointed.value = found
    return if (found == null) NO_INTERFACE.toInt() else 0
}

private fun dropRef(self: COpaquePointer?, word: Int, live: AtomicInt): Int {
    val ref = self!!.reinterpret<LongVar>()[word].toCPointer<COpaque>()!!.asStableRef<ComTarget>()
    val target = ref.get()
    val n = target.count.bump(-1)
    if (n == 0) {
        ref.dispose()
        nativeHeap.free(target.block)
        live.bump(-1)
    }
    return n
}

private val delegateQuery = staticCFunction { self: COpaquePointer?, iid: COpaquePointer?, out: COpaquePointer? ->
    val words = iid!!.reinterpret<LongVar>()
    val block = self!!.reinterpret<LongVar>()
    val known = words[0] == block[DELEGATE_IID] && words[1] == block[DELEGATE_IID + 1] || matches(words, unknownIid) || matches(words, agileIid)
    if (known) comTarget(self, DELEGATE_TARGET).count.bump(1)
    answer(out, if (known) self else null)
}

private val delegateAdd = staticCFunction { self: COpaquePointer? -> comTarget(self, DELEGATE_TARGET).count.bump(1) }

private val delegateRelease = staticCFunction { self: COpaquePointer? -> dropRef(self, DELEGATE_TARGET, delegates) }

private val objectQuery = staticCFunction { self: COpaquePointer?, iid: COpaquePointer?, out: COpaquePointer? ->
    val target = comTarget(self, FACE_TARGET)
    val words = iid!!.reinterpret<LongVar>()
    var found: COpaquePointer? = null
    for (i in target.faces.indices) {
        if (found == null && (i == 0 && matches(words, unknownIid) || matches(words, target.faces[i].iids))) found = (target.block + 2 * i)!!.reinterpret<COpaque>()
    }
    if (found != null) target.count.bump(1)
    answer(out, found)
}

private val objectAdd = staticCFunction { self: COpaquePointer? -> comTarget(self, FACE_TARGET).count.bump(1) }

private val objectRelease = staticCFunction { self: COpaquePointer? -> dropRef(self, FACE_TARGET, objects) }

private val notImplemented = staticCFunction { -> NOT_IMPLEMENTED.toInt() }

fun comFace(iids: List<CValue<GUID>>, slots: List<CPointer<*>?>): ComFace {
    val vtable = nativeHeap.allocArray<LongVar>(slots.size + 3)
    vtable[0] = address(objectQuery)
    vtable[1] = address(objectAdd)
    vtable[2] = address(objectRelease)
    for (i in slots.indices) vtable[i + 3] = address(slots[i] ?: notImplemented)
    val words = LongArray(2 * iids.size)
    for (i in iids.indices) guidWords(iids[i]).copyInto(words, 2 * i)
    return ComFace(vtable, words)
}

fun comObject(target: Any, vararg faces: ComFace): COpaquePointer {
    val block = nativeHeap.allocArray<LongVar>(2 * faces.size)
    val ref = address(StableRef.create(ComTarget(target, block, faces)).asCPointer())
    for (i in faces.indices) {
        block[2 * i] = address(faces[i].vtable)
        block[2 * i + FACE_TARGET] = ref
    }
    objects.bump(1)
    return block.reinterpret<COpaque>()
}

inline fun implemented(self: COpaquePointer?, call: (Any) -> Int): Int = try {
    call(targetOf(self, FACE_TARGET))
} catch (e: Throwable) {
    (e as? WindowsException)?.hresult ?: HANDLER_FAILED.toInt()
}

inline fun <T : ComObject> lent(raw: Long, wrap: (COpaquePointer) -> T): T? = raw.toCPointer<COpaque>()?.let { wrap(addRef(it)) }

fun lentHstring(raw: Long): String {
    val h = raw.toCPointer<COpaque>() ?: return ""
    return hstringChars(h)
}

private inline fun invoked(self: COpaquePointer?, call: (Any) -> Unit): Int = try {
    call(targetOf(self, DELEGATE_TARGET))
    0
} catch (e: Throwable) {
    (e as? WindowsException)?.hresult ?: HANDLER_FAILED.toInt()
}

fun delegate(invoke: CPointer<*>, iid: CValue<GUID>, handler: Any): COpaquePointer {
    val block = nativeHeap.allocArray<LongVar>(DELEGATE_WORDS)
    block[0] = address(block + 1)
    block[1] = address(delegateQuery)
    block[2] = address(delegateAdd)
    block[3] = address(delegateRelease)
    block[4] = address(invoke)
    block[DELEGATE_TARGET] = address(StableRef.create(ComTarget(handler, block, emptyArray())).asCPointer())
    iid.place((block + DELEGATE_IID)!!.reinterpret<GUID>())
    delegates.bump(1)
    return block.reinterpret<COpaque>()
}

@Suppress("UNCHECKED_CAST")
fun delegate0(iid: CValue<GUID>, handler: () -> Unit): COpaquePointer =
    delegate(staticCFunction { self: COpaquePointer? -> invoked(self) { (it as () -> Unit)() } }, iid, handler)

@Suppress("UNCHECKED_CAST")
fun delegate1(iid: CValue<GUID>, handler: (Long) -> Unit): COpaquePointer =
    delegate(staticCFunction { self: COpaquePointer?, a0: Long -> invoked(self) { (it as (Long) -> Unit)(a0) } }, iid, handler)

@Suppress("UNCHECKED_CAST")
fun delegate2(iid: CValue<GUID>, handler: (Long, Long) -> Unit): COpaquePointer =
    delegate(staticCFunction { self: COpaquePointer?, a0: Long, a1: Long -> invoked(self) { (it as (Long, Long) -> Unit)(a0, a1) } }, iid, handler)

@Suppress("UNCHECKED_CAST")
fun delegate3(iid: CValue<GUID>, handler: (Long, Long, Long) -> Unit): COpaquePointer =
    delegate(staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: Long -> invoked(self) { (it as (Long, Long, Long) -> Unit)(a0, a1, a2) } }, iid, handler)

fun subscribe(source: COpaquePointer, add: Int, remove: Int, delegate: COpaquePointer): AutoCloseable = memScoped {
    val token = alloc<LongVar>()
    val hr = call2(source, add, address(delegate), address(token.ptr))
    releaseRef(delegate)
    checkHresult(hr)
    EventToken(addRef(source), remove, token.value)
}

suspend fun <T> await(operation: COpaquePointer, completed: Int, handler: CValue<GUID>, results: (COpaquePointer) -> T): T {
    val cancel = coroutineContext[AsyncCancel]
    cancel?.operation = Inspectable(memScoped { addRef(query(operation, guidOf(0x36u, 0u, 0u, 0xc000000000000046uL))) })
    try {
        val status = suspendCoroutine { c: Continuation<Int> ->
            val d = delegate2(handler) { _, status -> c.resume(status.toInt()) }
            val hr = call1(operation, completed, address(d))
            releaseRef(d)
            checkHresult(hr)
        }
        if (status == ASYNC_CANCELED) throw CancellationException("the operation was canceled")
        return results(operation)
    } finally {
        cancel?.operation = null
        releaseRef(operation)
    }
}

fun results(operation: COpaquePointer, slot: Int) {
    checkHresult(call0(operation, slot))
}

class WindowsException(val hresult: Int, message: String) : Exception(message)

fun checkHresult(hr: Int): Int {
    if (hr < 0) throw WindowsException(hr, windowsMessage(hr))
    return hr
}

private fun createString() = proc(runtimeProcs, 0, "combase.dll", "WindowsCreateString")

private fun deleteString() = proc(runtimeProcs, 1, "combase.dll", "WindowsDeleteString")

private fun stringBuffer() = proc(runtimeProcs, 2, "combase.dll", "WindowsGetStringRawBuffer")

private fun roInitialize() = proc(runtimeProcs, 3, "combase.dll", "RoInitialize")

private fun roActivationFactory() = proc(runtimeProcs, 4, "combase.dll", "RoGetActivationFactory")

private fun restrictedErrorInfo() = proc(runtimeProcs, 5, "combase.dll", "GetRestrictedErrorInfo")

private fun freeString() = proc(runtimeProcs, 6, "oleaut32.dll", "SysFreeString")

private val apartmentSlot = TlsAlloc()

fun windowsMessage(hr: Int): String {
    val text = (restrictedMessage() ?: systemMessage(hr)).trim()
    return "0x" + hr.toUInt().toString(16).padStart(8, '0') + if (text.isEmpty()) "" else ": " + text
}

private fun restrictedMessage(): String? = memScoped {
    val info = alloc<COpaquePointerVar>()
    if (restrictedErrorInfo().toCPointer<CFunction<(Long) -> Int>>()!!(address(info.ptr)) != 0) return@memScoped null
    val p = info.value ?: return@memScoped null
    val description = alloc<COpaquePointerVar>()
    val code = alloc<IntVar>()
    val restricted = alloc<COpaquePointerVar>()
    val sid = alloc<COpaquePointerVar>()
    method(p, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(p), address(description.ptr), address(code.ptr), address(restricted.ptr), address(sid.ptr))
    val chosen = restricted.value?.takeIf { it.reinterpret<UShortVar>()[0].toInt() != 0 } ?: description.value
    val text = chosen?.let { wide(it.reinterpret()) }
    val free = freeString().toCPointer<CFunction<(Long) -> Unit>>()!!
    free(address(description.value))
    free(address(restricted.value))
    free(address(sid.value))
    releaseRef(p)
    text?.takeIf { it.isNotEmpty() }
}

private fun systemMessage(hr: Int): String = memScoped {
    val buffer = allocArray<UShortVar>(1024)
    val n = FormatMessageW((FORMAT_MESSAGE_FROM_SYSTEM or FORMAT_MESSAGE_IGNORE_INSERTS).toUInt(), null, hr.toUInt(), 0u, buffer, 1024u, null)
    CharArray(n.toInt()) { buffer[it].toInt().toChar() }.concatToString()
}

private fun wide(p: CPointer<UShortVar>): String {
    var n = 0
    while (p[n].toInt() != 0) n++
    return CharArray(n) { p[it].toInt().toChar() }.concatToString()
}

fun guidOf(data1: UInt, data2: UShort, data3: UShort, data4: ULong): CValue<GUID> = cValue {
    Data1 = data1
    Data2 = data2
    Data3 = data3
    for (i in 0 until 8) Data4[i] = (data4 shr (56 - 8 * i)).toUByte()
}

fun MemScope.hstringOf(s: String): COpaquePointer? {
    val out = alloc<COpaquePointerVar>()
    createString().toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(s.wcstr.getPointer(this)), s.length, address(out.ptr))
    val h = out.value
    defer { deleteHstring(h) }
    return h
}

private fun deleteHstring(h: COpaquePointer?) {
    if (h != null) deleteString().toCPointer<CFunction<(Long) -> Int>>()!!(address(h))
}

private fun hstringChars(h: COpaquePointer): String = memScoped {
    val length = alloc<UIntVar>()
    val chars = stringBuffer().toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(h), address(length.ptr)).toCPointer<UShortVar>()
    if (chars == null) "" else CharArray(length.value.toInt()) { chars[it].toInt().toChar() }.concatToString()
}

fun takeHstring(h: COpaquePointer?): String {
    if (h == null) return ""
    val text = hstringChars(h)
    deleteHstring(h)
    return text
}

fun MemScope.query(p: COpaquePointer, iid: CValue<GUID>): COpaquePointer {
    val out = alloc<COpaquePointerVar>()
    checkHresult(call2(p, 0, address(iid.getPointer(this)), address(out.ptr)))
    val q = out.value!!
    defer { releaseRef(q) }
    return q
}

private fun apartment() {
    if (TlsGetValue(apartmentSlot) != null) return
    roInitialize().toCPointer<CFunction<(Int) -> Int>>()!!(1)
    TlsSetValue(apartmentSlot, 1L.toCPointer<COpaque>())
}

fun activationFactory(runtimeClass: String, iid: CValue<GUID>): COpaquePointer = memScoped {
    apartment()
    val out = alloc<COpaquePointerVar>()
    checkHresult(roActivationFactory().toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hstringOf(runtimeClass)), address(iid.getPointer(this)), address(out.ptr)))
    out.value!!
}

fun MemScope.factory(name: String, iid: CValue<GUID>): COpaquePointer {
    val f = activationFactory(name, iid)
    defer { releaseRef(f) }
    return f
}

fun activate(name: String): COpaquePointer = memScoped {
    val f = factory(name, guidOf(0x35u, 0u, 0u, 0xc000000000000046uL))
    val out = alloc<COpaquePointerVar>()
    checkHresult(call1(f, 6, address(out.ptr)))
    out.value!!
}
