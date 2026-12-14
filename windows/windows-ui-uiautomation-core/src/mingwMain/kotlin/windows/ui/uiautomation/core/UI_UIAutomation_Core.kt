@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.uiautomation.core

import kotlinx.cinterop.*
import windows.runtime.*

data class AutomationAnnotationTypeRegistration(val localId: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = localId
    }

    companion object {
        fun read(memory: COpaquePointer): AutomationAnnotationTypeRegistration = AutomationAnnotationTypeRegistration(fieldAt<IntVar>(memory, 0L).value)
    }
}

data class AutomationRemoteOperationOperandId(val value: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): AutomationRemoteOperationOperandId = AutomationRemoteOperationOperandId(fieldAt<IntVar>(memory, 0L).value)
    }
}

private fun abiIAutomationRemoteOperationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationRemoteOperationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationRemoteOperationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomationRemoteOperationResult_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAutomationRemoteOperationResult_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class AutomationRemoteOperationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationRemoteOperationResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAutomationRemoteOperationResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val errorLocation: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAutomationRemoteOperationResult_8(ptr, out.ptr))
        out.value
    }
    fun hasOperand(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId): Boolean = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        val out = alloc<UByteVar>()
        checkHresult(abiIAutomationRemoteOperationResult_9(ptr, byValue(s0, 4L), out.ptr))
        out.value.toInt() != 0
    }
    fun getOperand(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId): Inspectable? = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAutomationRemoteOperationResult_10(ptr, byValue(s0, 4L), out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0f80c42u, 0x4a67u, 0x5534u, 0xbf5a09e8a99b36b1uL)
    }
}

object AutomationRemoteOperationStatus {
    const val Success: Int = 0
    const val MalformedBytecode: Int = 1
    const val InstructionLimitExceeded: Int = 2
    const val UnhandledException: Int = 3
    const val ExecutionFailure: Int = 4
}

private fun abiICoreAutomationRegistrarStatics_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CoreAutomationRegistrar(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun unregisterAnnotationType(registration: windows.ui.uiautomation.core.AutomationAnnotationTypeRegistration): Unit = memScoped {
            val s0 = allocArray<LongVar>(1)
            registration.write(s0)
            checkHresult(abiICoreAutomationRegistrarStatics_7(factory("Windows.UI.UIAutomation.Core.CoreAutomationRegistrar", guidOf(0x3e50129bu, 0xd6dcu, 0x5680u, 0xb580ffff78300304uL)), byValue(s0, 4L)))
            Unit
        }
    
    }
}

private fun abiICoreAutomationRemoteOperation_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICoreAutomationRemoteOperation_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreAutomationRemoteOperation_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreAutomationRemoteOperation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICoreAutomationRemoteOperation2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class CoreAutomationRemoteOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.UIAutomation.Core.CoreAutomationRemoteOperation"))
    fun isOpcodeSupported(opcode: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreAutomationRemoteOperation_6(ptr, opcode, out.ptr))
        out.value.toInt() != 0
    }
    fun importElement(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId, element: windows.ui.uiautomation.AutomationElement?): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        checkHresult(abiICoreAutomationRemoteOperation_7(ptr, byValue(s0, 4L), element?.ptr))
        Unit
    }
    fun importTextRange(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId, textRange: windows.ui.uiautomation.AutomationTextRange?): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        checkHresult(abiICoreAutomationRemoteOperation_8(ptr, byValue(s0, 4L), textRange?.ptr))
        Unit
    }
    fun addToResults(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        checkHresult(abiICoreAutomationRemoteOperation_9(ptr, byValue(s0, 4L)))
        Unit
    }
    fun importConnectionBoundObject(operandId: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId, connectionBoundObject: windows.ui.uiautomation.AutomationConnectionBoundObject?): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        operandId.write(s0)
        checkHresult(abiICoreAutomationRemoteOperation2_6(query(this@CoreAutomationRemoteOperation.ptr, guidOf(0xeefaf86fu, 0xe953u, 0x5099u, 0x8ce9dca813482ba0uL)), byValue(s0, 4L), connectionBoundObject?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ac656f4u, 0xe2bcu, 0x5c6eu, 0xb8e7b224fb74b060uL)
    }
}

private fun abiICoreAutomationRemoteOperationContext_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreAutomationRemoteOperationContext_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class CoreAutomationRemoteOperationContext(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getOperand(id: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId): Inspectable? = memScoped {
        val s0 = allocArray<LongVar>(1)
        id.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreAutomationRemoteOperationContext_6(ptr, byValue(s0, 4L), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setOperand(id: windows.ui.uiautomation.core.AutomationRemoteOperationOperandId, operand: Inspectable?): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        id.write(s0)
        checkHresult(abiICoreAutomationRemoteOperationContext_7(ptr, byValue(s0, 4L), operand?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9af9cbbu, 0x3d3eu, 0x5918u, 0xa16b7861626a3aebuL)
    }
}

private fun abiICoreAutomationConnectionBoundObjectProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICoreAutomationConnectionBoundObjectProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val isComThreadingRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreAutomationConnectionBoundObjectProvider_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x620bb64u, 0x9616u, 0x5593u, 0xbe3aeb8e6daeb3fauL)
    }
}

class ICoreAutomationRemoteOperationExtensionProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88f53e67u, 0xdc69u, 0x553bu, 0xa0aa70477e724da8uL)
    }
}

private fun abiIRemoteAutomationClientSession_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRemoteAutomationClientSession_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_RemoteAutomationWindow: CValue<GUID> get() = guidOf(0x3dc07f97u, 0x215cu, 0x5ad9u, 0x8f225c522d0f09ecuL)

private fun abiIRemoteAutomationClientSession_8(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiIRemoteAutomationClientSessionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RemoteAutomationClientSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newRemoteAutomationClientSession0(name))
    fun start(): Unit = memScoped {
        checkHresult(abiIRemoteAutomationClientSession_6(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIRemoteAutomationClientSession_7(ptr))
        Unit
    }
    suspend fun createWindowAsync(remoteWindowId: ULong, remoteProcessId: UInt, parentAutomationElement: Inspectable?): windows.ui.uiautomation.core.RemoteAutomationWindow? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteAutomationClientSession_8(ptr, remoteWindowId, remoteProcessId, parentAutomationElement?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9d069343u, 0x252u, 0x551au, 0x9abce234c736501fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.uiautomation.core.RemoteAutomationWindow(it) }
            }
        }
    }
    fun onConnectionRequested(handler: (windows.ui.uiautomation.core.RemoteAutomationClientSession?, windows.ui.uiautomation.core.RemoteAutomationConnectionRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x1b0eb0d9u, 0xb29bu, 0x52f6u, 0x9d79fffe5a280299uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.uiautomation.core.RemoteAutomationClientSession(it) }
            val p1 = lent(a1) { windows.ui.uiautomation.core.RemoteAutomationConnectionRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisconnected(handler: (windows.ui.uiautomation.core.RemoteAutomationClientSession?, windows.ui.uiautomation.core.RemoteAutomationDisconnectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x7007e98au, 0x48edu, 0x52c8u, 0xa5b9e1918b3f2709uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.uiautomation.core.RemoteAutomationClientSession(it) }
            val p1 = lent(a1) { windows.ui.uiautomation.core.RemoteAutomationDisconnectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c8a091du, 0x94ccu, 0x5b33u, 0xafdb678cded2bd54uL)
    }
}

private fun newRemoteAutomationClientSession0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIRemoteAutomationClientSessionFactory_6(factory("Windows.UI.UIAutomation.Core.RemoteAutomationClientSession", guidOf(0xf250263du, 0x6057u, 0x5373u, 0xa5a5ed7265fe0376uL)), h0, out.ptr))
    out.value!!
}

private fun abiIRemoteAutomationConnectionRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteAutomationConnectionRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteAutomationConnectionRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val localPipeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteAutomationConnectionRequestedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val remoteProcessId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIRemoteAutomationConnectionRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea3319a8u, 0xe3a8u, 0x5dc6u, 0xadf8044e46b14af5uL)
    }
}

private fun abiIRemoteAutomationDisconnectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteAutomationDisconnectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val localPipeName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteAutomationDisconnectedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbb33a3du, 0x5d90u, 0x5c38u, 0x9eb2dd9dcc1b2e3fuL)
    }
}

class RemoteAutomationServer(ptr: COpaquePointer) : Inspectable(ptr) {
}

private fun abiIRemoteAutomationWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteAutomationWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteAutomationWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    val automationProvider: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteAutomationWindow_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    suspend fun unregisterAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRemoteAutomationWindow_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c607689u, 0x496du, 0x512au, 0x9bd5c050cfaf1428uL)
    }
}

