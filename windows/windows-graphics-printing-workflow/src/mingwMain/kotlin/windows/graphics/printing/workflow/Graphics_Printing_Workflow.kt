@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing.workflow

import kotlinx.cinterop.*
import windows.runtime.*

class IPrintWorkflowObjectModelProvider(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3a9f883u, 0x6a2du, 0x489bu, 0xbc1f7aab44249622uL)
    }
}

object PdlConversionHostBasedProcessingOperations {
    const val None: Int = 0
    const val PageRotation: Int = 1
    const val PageOrdering: Int = 2
    const val Copies: Int = 4
    const val BlankPageInsertion: Int = 8
    const val All: Int = -1
}

object PrintWorkflowAttributesMergePolicy {
    const val MergePreferPrintTicketOnConflict: Int = 0
    const val MergePreferPsaOnConflict: Int = 1
    const val DoNotMergeWithPrintTicket: Int = 2
}

private fun abiIPrintWorkflowBackgroundSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowBackgroundSession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowBackgroundSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSetupRequested(handler: (windows.graphics.printing.workflow.PrintWorkflowBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowBackgroundSetupRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xbb5c0591u, 0x4b11u, 0x511cu, 0x8ef31822cb71427cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowBackgroundSetupRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSubmitted(handler: (windows.graphics.printing.workflow.PrintWorkflowBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowSubmittedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x9ec7b563u, 0x5044u, 0x5df3u, 0x98b53a5643fc59feuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowSubmittedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowBackgroundSession_10(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowBackgroundSession_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b7913bau, 0xc5eu, 0x528au, 0x745886a46cbddc45uL)
    }
}

val IID_IAsyncOperation_WorkflowPrintTicket: CValue<GUID> get() = guidOf(0x26aedf79u, 0x659u, 0x5a5du, 0x9acfb4423eefdebbuL)

private fun abiIPrintWorkflowBackgroundSetupRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowBackgroundSetupRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowBackgroundSetupRequestedEventArgs_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintWorkflowBackgroundSetupRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowBackgroundSetupRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getUserPrintTicketAsync(): windows.graphics.printing.printticket.WorkflowPrintTicket? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowBackgroundSetupRequestedEventArgs_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd486c08du, 0x8e7cu, 0x5f8du, 0x87ab0df7ba06c5e3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
            }
        }
    }
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowBackgroundSetupRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    fun setRequiresUI(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowBackgroundSetupRequestedEventArgs_8(ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowBackgroundSetupRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43e97342u, 0x1750u, 0x59c9u, 0x61fb383748a20362uL)
    }
}

private fun abiIPrintWorkflowConfiguration2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintWorkflowConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    fun abortPrintFlow(reason: Int): Unit = memScoped {
        checkHresult(abiIPrintWorkflowConfiguration2_6(query(this@PrintWorkflowConfiguration.ptr, guidOf(0xde350a50u, 0xa6d4u, 0x5be2u, 0x8b9a09d3d39ea780uL)), reason))
        Unit
    }
    val sourceAppDisplayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val jobTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowConfiguration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sessionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0aac4edu, 0xfd4bu, 0x5df5u, 0x4bb68d0d159ebe3fuL)
    }
}

private fun abiIPrintWorkflowForegroundSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowForegroundSession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowForegroundSession(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSetupRequested(handler: (windows.graphics.printing.workflow.PrintWorkflowForegroundSession?, windows.graphics.printing.workflow.PrintWorkflowForegroundSetupRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd85b48f0u, 0x960bu, 0x5f65u, 0x98b15f9b09feb2f6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowForegroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowForegroundSetupRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onXpsDataAvailable(handler: (windows.graphics.printing.workflow.PrintWorkflowForegroundSession?, windows.graphics.printing.workflow.PrintWorkflowXpsDataAvailableEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x6d38ab29u, 0x2bb3u, 0x5849u, 0x80cdece13a589d13uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowForegroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowXpsDataAvailableEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowForegroundSession_10(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowForegroundSession_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc79b63d0u, 0xf8ecu, 0x4cebu, 0x953ac8876157dd33uL)
    }
}

private fun abiIPrintWorkflowForegroundSetupRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowForegroundSetupRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowForegroundSetupRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowForegroundSetupRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getUserPrintTicketAsync(): windows.graphics.printing.printticket.WorkflowPrintTicket? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowForegroundSetupRequestedEventArgs_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd486c08du, 0x8e7cu, 0x5f8du, 0x87ab0df7ba06c5e3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
            }
        }
    }
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowForegroundSetupRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowForegroundSetupRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbe38247u, 0x9c1bu, 0x4dd3u, 0x9b2bc80468d941b3uL)
    }
}

object PrintWorkflowJobAbortReason {
    const val JobFailed: Int = 0
    const val UserCanceled: Int = 1
}

private fun abiIPrintWorkflowJobActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6_10765(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7_10766(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8_10767(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgsWithUser_6_10768(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowJobActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.graphics.printing.workflow.PrintWorkflowJobUISession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowJobUISession(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_10765(query(this@PrintWorkflowJobActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_10766(query(this@PrintWorkflowJobActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_10767(query(this@PrintWorkflowJobActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_10768(query(this@PrintWorkflowJobActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4bd5e6du, 0x34eu, 0x5e00u, 0xa616f961a033dcc8uL)
    }
}

private fun abiIPrintWorkflowJobBackgroundSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobBackgroundSession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowJobBackgroundSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowJobBackgroundSession_6(ptr, out.ptr))
        out.value
    }
    fun onJobStarting(handler: (windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowJobStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x3d7ca7eu, 0x89du, 0x5ff2u, 0xbae146d664f818afuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowJobStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPdlModificationRequested(handler: (windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowPdlModificationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xc9a3b256u, 0x9f44u, 0x5cd5u, 0xa02e7d5f52e8bd5duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowPdlModificationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowJobBackgroundSession_11(ptr))
        Unit
    }
    fun onJobIssueDetected(handler: (windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowJobIssueDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PrintWorkflowJobBackgroundSession.ptr, guidOf(0x592aadafu, 0xef26u, 0x5a55u, 0xad215f63ffcf8366uL)), 6, 7, delegate2(guidOf(0x241e075cu, 0xdab5u, 0x5dd5u, 0x9f31713910aa28fauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowJobIssueDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onJobStatusChanged(handler: (windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession?, windows.graphics.printing.workflow.PrintWorkflowPrinterJobStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PrintWorkflowJobBackgroundSession.ptr, guidOf(0x5757086cu, 0xedccu, 0x5a94u, 0x90eca0a87c1115e7uL)), 6, 7, delegate2(guidOf(0xbb005e25u, 0xaa8eu, 0x5a3du, 0xaa868bd45b0ab3e1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowPrinterJobStatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5ec6ad8u, 0x20c9u, 0x5d51u, 0x85072734b46f96c5uL)
    }
}

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobIssueDetectedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowJobIssueDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val jobIssueKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    var skipSystemErrorToast: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val printerJob: windows.graphics.printing.workflow.PrintWorkflowPrinterJob? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPrinterJob(it) }
    }
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val uILauncher: windows.graphics.printing.workflow.PrintWorkflowUILauncher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowUILauncher(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobIssueDetectedEventArgs_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde58a46eu, 0xe41eu, 0x550au, 0xa9fb4b1f93fb9d98uL)
    }
}

object PrintWorkflowJobIssueKind {
    const val Other: Int = 0
    const val AttentionRequired: Int = 1
    const val DoorOpen: Int = 2
    const val MarkerSupplyLow: Int = 3
    const val MarkerSupplyEmpty: Int = 4
    const val MediaJam: Int = 5
    const val MediaEmpty: Int = 6
    const val MediaLow: Int = 7
    const val OutputAreaAlmostFull: Int = 8
    const val OutputAreaFull: Int = 9
    const val JobPrintingError: Int = 10
}

private fun abiIPrintWorkflowJobNotificationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobNotificationEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobNotificationEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowJobNotificationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobNotificationEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val printerJob: windows.graphics.printing.workflow.PrintWorkflowPrinterJob? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobNotificationEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPrinterJob(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobNotificationEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae16fbau, 0x5398u, 0x5ebau, 0xb472978650186a9auL)
    }
}

private fun abiIPrintWorkflowJobStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobStartingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobStartingEventArgs_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintWorkflowJobStartingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobStartingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobStartingEventArgs2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintWorkflowJobStartingEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobStartingEventArgs2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PrintWorkflowJobStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobStartingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    fun setSkipSystemRendering(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowJobStartingEventArgs_8(ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobStartingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val isIppCompressionEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintWorkflowJobStartingEventArgs2_6(query(this@PrintWorkflowJobStartingEventArgs.ptr, guidOf(0x7deded67u, 0xd3dcu, 0x5b23u, 0x86904ebfc0f0914auL)), out.ptr))
        out.value.toInt() != 0
    }
    fun disableIppCompressionForJob(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowJobStartingEventArgs2_7(query(this@PrintWorkflowJobStartingEventArgs.ptr, guidOf(0x7deded67u, 0xd3dcu, 0x5b23u, 0x86904ebfc0f0914auL))))
        Unit
    }
    var skipSystemFaxUI: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintWorkflowJobStartingEventArgs2_8(query(this@PrintWorkflowJobStartingEventArgs.ptr, guidOf(0x7deded67u, 0xd3dcu, 0x5b23u, 0x86904ebfc0f0914auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrintWorkflowJobStartingEventArgs2_9(query(this@PrintWorkflowJobStartingEventArgs.ptr, guidOf(0x7deded67u, 0xd3dcu, 0x5b23u, 0x86904ebfc0f0914auL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3d99ba8u, 0x31adu, 0x5e09u, 0xb0d7601b97f161aduL)
    }
}

private fun abiIPrintWorkflowJobTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowJobTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val printWorkflowJobSession: windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowJobTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowJobBackgroundSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff296129u, 0x60e2u, 0x51dbu, 0xba8ce2ccddb516b9uL)
    }
}

private fun abiIPrintWorkflowJobUISession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowJobUISession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowJobUISession(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowJobUISession_6(ptr, out.ptr))
        out.value
    }
    fun onPdlDataAvailable(handler: (windows.graphics.printing.workflow.PrintWorkflowJobUISession?, windows.graphics.printing.workflow.PrintWorkflowPdlDataAvailableEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x5a185747u, 0x96bcu, 0x50eau, 0x8d975a7d9e1c93efuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobUISession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowPdlDataAvailableEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onJobNotification(handler: (windows.graphics.printing.workflow.PrintWorkflowJobUISession?, windows.graphics.printing.workflow.PrintWorkflowJobNotificationEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x91a4746du, 0x7840u, 0x5f88u, 0x97d6ee39c5afb6e0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobUISession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowJobNotificationEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowJobUISession_11(ptr))
        Unit
    }
    fun onVirtualPrinterUIDataAvailable(handler: (windows.graphics.printing.workflow.PrintWorkflowJobUISession?, windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterUIEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PrintWorkflowJobUISession.ptr, guidOf(0xa8529368u, 0x9174u, 0x5c78u, 0x9fdb894a82e92adauL)), 6, 7, delegate2(guidOf(0x8174fe97u, 0x12e1u, 0x5d8au, 0xb02d783dbd7e92a5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowJobUISession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterUIEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8736bu, 0x7637u, 0x5687u, 0xa3020f664d2aac65uL)
    }
}

private fun abiIPrintWorkflowObjectModelSourceFileContentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PrintWorkflowObjectModelSourceFileContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(xpsStream: Inspectable?) : this(newPrintWorkflowObjectModelSourceFileContent0(xpsStream))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc36c8a6au, 0x8a2au, 0x419au, 0xb3c32090e6bfab2fuL)
    }
}

private fun newPrintWorkflowObjectModelSourceFileContent0(xpsStream: Inspectable?): COpaquePointer = memScoped {
    val q0 = xpsStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPrintWorkflowObjectModelSourceFileContentFactory_6(factory("Windows.Graphics.Printing.Workflow.PrintWorkflowObjectModelSourceFileContent", guidOf(0x93b1b903u, 0xf013u, 0x56d6u, 0xb70899ac2ccb12eeuL)), q0, out.ptr))
    out.value!!
}

class PrintWorkflowObjectModelTargetPackage(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d96bc74u, 0x9b54u, 0x4ca1u, 0xad3a979c3d44ddacuL)
    }
}

object PrintWorkflowPdlConversionType {
    const val XpsToPdf: Int = 0
    const val XpsToPwgr: Int = 1
    const val XpsToPclm: Int = 2
    const val XpsToTiff: Int = 3
}

private fun abiIPrintWorkflowPdlConverter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPrintWorkflowPdlConverter2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIPrintWorkflowPdlConverter3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

class PrintWorkflowPdlConverter(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun convertPdlAsync(printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?, inputStream: Inspectable?, outputStream: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowPdlConverter_6(ptr, printTicket?.ptr, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun convertPdlAsync(printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?, inputStream: Inspectable?, outputStream: Inspectable?, hostBasedProcessingOperations: UInt): Unit {
        val operation = memScoped {
            val q1 = inputStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val q2 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowPdlConverter2_6(query(this@PrintWorkflowPdlConverter.ptr, guidOf(0x854ceec1u, 0x7837u, 0x5b93u, 0xb7af57a6998c2f71uL)), printTicket?.ptr, q1, q2, hostBasedProcessingOperations, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun convertPdlFromObjectModelAsync(printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?, objectModelProvider: Inspectable?, outputStream: Inspectable?, hostBasedProcessingOperations: UInt): Unit {
        val operation = memScoped {
            val q1 = objectModelProvider?.let { query(it.ptr, guidOf(0xe3a9f883u, 0x6a2du, 0x489bu, 0xbc1f7aab44249622uL)) }
            val q2 = outputStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowPdlConverter3_6(query(this@PrintWorkflowPdlConverter.ptr, guidOf(0x6b556b4fu, 0x3756u, 0x5da6u, 0xb1f78f9e89f629fbuL)), printTicket?.ptr, q1, q2, hostBasedProcessingOperations, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40604b62u, 0xae4u, 0x51f1u, 0x818f731dc0b005abuL)
    }
}

private fun abiIPrintWorkflowPdlDataAvailableEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlDataAvailableEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlDataAvailableEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlDataAvailableEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowPdlDataAvailableEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlDataAvailableEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val printerJob: windows.graphics.printing.workflow.PrintWorkflowPrinterJob? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlDataAvailableEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPrinterJob(it) }
    }
    val sourceContent: windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlDataAvailableEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlDataAvailableEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4ad6b50u, 0x1547u, 0x5991u, 0xa0efe2ee20211518uL)
    }
}

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)

val IID_IIterator_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0x8a501320u, 0x647u, 0x58a4u, 0x8af88d63936ce48auL)

val IID_IKeyValuePair_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xec09ead6u, 0x6117u, 0x5ae5u, 0x80e32d6bc7f9a955uL)

private fun abiIKeyValuePair_2_6_10806(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_10807(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_10806(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.devices.printers.IppAttributeValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_10807(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec09ead6u, 0x6117u, 0x5ae5u, 0x80e32d6bc7f9a955uL)
    }
}

private fun abiIIterator_1_6_10808(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_10809(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_10810(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterator<windows.graphics.printing.workflow.IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override val current: windows.graphics.printing.workflow.IKeyValuePair_String_IppAttributeValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10808(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IKeyValuePair_String_IppAttributeValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10809(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10810(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a501320u, 0x647u, 0x58a4u, 0x8af88d63936ce48auL)
    }
}

private fun abiIIterable_1_6_10811(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_IppAttributeValue(ptr: COpaquePointer) : ComIterable<windows.graphics.printing.workflow.IKeyValuePair_String_IppAttributeValue?>(ptr) {
    override fun first(): windows.graphics.printing.workflow.IIterator_IKeyValuePair_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10811(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IIterator_IKeyValuePair_String_IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)
    }
}

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4, address(a5))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4, address(a5))

private fun abiIPrintWorkflowPdlModificationRequestedEventArgs3_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowPdlModificationRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val printerJob: windows.graphics.printing.workflow.PrintWorkflowPrinterJob? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPrinterJob(it) }
    }
    val sourceContent: windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent(it) }
    }
    val uILauncher: windows.graphics.printing.workflow.PrintWorkflowUILauncher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowUILauncher(it) }
    }
    fun createJobOnPrinter(targetContentType: String): windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream? = memScoped {
        val h0 = hstringOf(targetContentType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_10(ptr, h0, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream(it) }
    }
    fun createJobOnPrinterWithAttributes(jobAttributes: Inspectable?, targetContentType: String): windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream? = memScoped {
        val q0 = jobAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
        val h1 = hstringOf(targetContentType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_11(ptr, q0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream(it) }
    }
    fun createJobOnPrinterWithAttributesBuffer(jobAttributesBuffer: Inspectable?, targetContentType: String): windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream? = memScoped {
        val q0 = jobAttributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val h1 = hstringOf(targetContentType)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_12(ptr, q0, h1, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream(it) }
    }
    fun getPdlConverter(conversionType: Int): windows.graphics.printing.workflow.PrintWorkflowPdlConverter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_13(ptr, conversionType, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlConverter(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs_14(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    fun createJobOnPrinterWithAttributes(jobAttributes: Inspectable?, targetContentType: String, operationAttributes: Inspectable?, jobAttributesMergePolicy: Int, operationAttributesMergePolicy: Int): windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream? = memScoped {
        val q0 = jobAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
        val h1 = hstringOf(targetContentType)
        val q2 = operationAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs2_6(query(this@PrintWorkflowPdlModificationRequestedEventArgs.ptr, guidOf(0x8d692147u, 0x6c62u, 0x5e31u, 0xa0e7d49f92c111c0uL)), q0, h1, q2, jobAttributesMergePolicy, operationAttributesMergePolicy, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream(it) }
    }
    fun createJobOnPrinterWithAttributesBuffer(jobAttributesBuffer: Inspectable?, targetContentType: String, operationAttributesBuffer: Inspectable?, jobAttributesMergePolicy: Int, operationAttributesMergePolicy: Int): windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream? = memScoped {
        val q0 = jobAttributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val h1 = hstringOf(targetContentType)
        val q2 = operationAttributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs2_7(query(this@PrintWorkflowPdlModificationRequestedEventArgs.ptr, guidOf(0x8d692147u, 0x6c62u, 0x5e31u, 0xa0e7d49f92c111c0uL)), q0, h1, q2, jobAttributesMergePolicy, operationAttributesMergePolicy, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlTargetStream(it) }
    }
    fun disableIppCompressionForJob(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowPdlModificationRequestedEventArgs3_6(query(this@PrintWorkflowPdlModificationRequestedEventArgs.ptr, guidOf(0x1f50a7d4u, 0xdb49u, 0x5d3eu, 0xba27b366cb25cd7euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a339a61u, 0x2e13u, 0x5eddu, 0xa707ceec61d7333buL)
    }
}

private fun abiIPrintWorkflowPdlSourceContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlSourceContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIPrintWorkflowPdlSourceContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowPdlSourceContent(ptr: COpaquePointer) : Inspectable(ptr) {
    val contentType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlSourceContent_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getInputStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlSourceContent_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    suspend fun getContentFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowPdlSourceContent_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92f7fc41u, 0x32b8u, 0x56abu, 0x845eb1e68b3aedd5uL)
    }
}

private fun abiIPrintWorkflowPdlTargetStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPdlTargetStream_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PrintWorkflowPdlTargetStream(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getOutputStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPdlTargetStream_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
    fun completeStreamSubmission(status: Int): Unit = memScoped {
        checkHresult(abiIPrintWorkflowPdlTargetStream_7(ptr, status))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa742dfe5u, 0x1ee3u, 0x52a9u, 0x9f9f2e2043180fd1uL)
    }
}

private fun abiIPrintWorkflowPrinterJob_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10808(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10809(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10810(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.graphics.printing.workflow.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10811(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPrintWorkflowPrinterJob_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMap_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xe7f72ba5u, 0xe881u, 0x550du, 0x939bf54cb31962e8uL)

private fun abiIMap_2_6_10829(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_10830(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_10831(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_IppAttributeValue: CValue<GUID> get() = guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)

private fun abiIMapView_2_6_10832(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_10833(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_10834(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.printers.IppAttributeValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_10832(ptr, h0, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_10833(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_10834(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2379f3eu, 0x733u, 0x5491u, 0x98b808b3134ab23duL)
    }
}

private fun abiIMap_2_9_10835(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_10836(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_10837(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_10838(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_IppAttributeValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.devices.printers.IppAttributeValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_10829(ptr, h0, out.ptr))
        out.value?.let { windows.devices.printers.IppAttributeValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_10830(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_10831(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.graphics.printing.workflow.IMapView_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_10835(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IMapView_String_IppAttributeValue(it) }
    }
    fun insert(key: String, value0: windows.devices.printers.IppAttributeValue?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_10836(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_10837(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_10838(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7f72ba5u, 0xe881u, 0x550du, 0x939bf54cb31962e8uL)
    }
}

private fun abiIPrintWorkflowPrinterJob_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintWorkflowPrinterJob_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintWorkflowPrinterJob_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintWorkflowPrinterJob2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintWorkflowPrinterJob3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJob3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJob3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowPrinterJob(ptr: COpaquePointer) : Inspectable(ptr) {
    val jobId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_6(ptr, out.ptr))
        out.value
    }
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    fun getJobStatus(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_8(ptr, out.ptr))
        out.value
    }
    fun getJobPrintTicket(): windows.graphics.printing.printticket.WorkflowPrintTicket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
    fun getJobAttributesAsBuffer(attributeNames: Inspectable?): windows.storage.streams.IBuffer? = memScoped {
        val q0 = attributeNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_10(ptr, q0, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun getJobAttributes(attributeNames: Inspectable?): windows.graphics.printing.workflow.IMap_String_IppAttributeValue? = memScoped {
        val q0 = attributeNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_11(ptr, q0, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IMap_String_IppAttributeValue(it) }
    }
    fun setJobAttributesFromBuffer(jobAttributesBuffer: Inspectable?): windows.devices.printers.IppSetAttributesResult? = memScoped {
        val q0 = jobAttributesBuffer?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_12(ptr, q0, out.ptr))
        out.value?.let { windows.devices.printers.IppSetAttributesResult(it) }
    }
    fun setJobAttributes(jobAttributes: Inspectable?): windows.devices.printers.IppSetAttributesResult? = memScoped {
        val q0 = jobAttributes?.let { query(it.ptr, guidOf(0x5dcf9ab4u, 0xed4eu, 0x5648u, 0x8bfbf626d5d7c505uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob_13(ptr, q0, out.ptr))
        out.value?.let { windows.devices.printers.IppSetAttributesResult(it) }
    }
    fun convertPrintTicketToJobAttributes(printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?, targetPdlFormat: String): windows.graphics.printing.workflow.IMap_String_IppAttributeValue? = memScoped {
        val h1 = hstringOf(targetPdlFormat)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob2_6(query(this@PrintWorkflowPrinterJob.ptr, guidOf(0x747e21d7u, 0x69a9u, 0x5229u, 0xb8f0874ca1a8871buL)), printTicket?.ptr, h1, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IMap_String_IppAttributeValue(it) }
    }
    val isPassthroughJobWithAttributes: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintWorkflowPrinterJob3_6(query(this@PrintWorkflowPrinterJob.ptr, guidOf(0xf0c8eeecu, 0x66acu, 0x5e14u, 0x89060de610769368uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun getPassthroughJobAttributes(): windows.graphics.printing.workflow.IMap_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob3_7(query(this@PrintWorkflowPrinterJob.ptr, guidOf(0xf0c8eeecu, 0x66acu, 0x5e14u, 0x89060de610769368uL)), out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IMap_String_IppAttributeValue(it) }
    }
    fun getPassthroughJobOperationAttributes(): windows.graphics.printing.workflow.IMap_String_IppAttributeValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJob3_8(query(this@PrintWorkflowPrinterJob.ptr, guidOf(0xf0c8eeecu, 0x66acu, 0x5e14u, 0x89060de610769368uL)), out.ptr))
        out.value?.let { windows.graphics.printing.workflow.IMap_String_IppAttributeValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12009f94u, 0xd14u, 0x5443u, 0xbc09250311ce570buL)
    }
}

object PrintWorkflowPrinterJobStatus {
    const val Error: Int = 0
    const val Aborted: Int = 1
    const val InProgress: Int = 2
    const val Completed: Int = 3
}

private fun abiIPrintWorkflowPrinterJobStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJobStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowPrinterJobStatusChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowPrinterJobStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val printerJob: windows.graphics.printing.workflow.PrintWorkflowPrinterJob? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJobStatusChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPrinterJob(it) }
    }
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJobStatusChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowPrinterJobStatusChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a6275b9u, 0xbe67u, 0x5718u, 0x921a348c56f9d25fuL)
    }
}

object PrintWorkflowSessionStatus {
    const val Started: Int = 0
    const val Completed: Int = 1
    const val Aborted: Int = 2
    const val Closed: Int = 3
    const val PdlDataAvailableForModification: Int = 4
}

private fun abiIPrintWorkflowSourceContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowSourceContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowSourceContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowSourceContent(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getJobPrintTicketAsync(): windows.graphics.printing.printticket.WorkflowPrintTicket? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowSourceContent_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd486c08du, 0x8e7cu, 0x5f8du, 0x87ab0df7ba06c5e3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
            }
        }
    }
    fun getSourceSpoolDataAsStreamContent(): windows.graphics.printing.workflow.PrintWorkflowSpoolStreamContent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSourceContent_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowSpoolStreamContent(it) }
    }
    fun getSourceSpoolDataAsXpsObjectModel(): windows.graphics.printing.workflow.PrintWorkflowObjectModelSourceFileContent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSourceContent_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowObjectModelSourceFileContent(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a28c641u, 0xceb1u, 0x4533u, 0xbb73fbe63eefdb18uL)
    }
}

private fun abiIPrintWorkflowSpoolStreamContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowSpoolStreamContent(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getInputStream(): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSpoolStreamContent_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72e55eceu, 0xe406u, 0x4b74u, 0x84e13ff3fdcdaf70uL)
    }
}

private fun abiIPrintWorkflowStreamTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowStreamTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getOutputStream(): windows.storage.streams.IOutputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowStreamTarget_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb23bba84u, 0x8565u, 0x488bu, 0x98391c9e7c7aa916uL)
    }
}

private fun abiIPrintWorkflowSubmittedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowSubmittedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintWorkflowSubmittedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowSubmittedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.graphics.printing.workflow.PrintWorkflowSubmittedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSubmittedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowSubmittedOperation(it) }
    }
    fun getTarget(jobPrintTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?): windows.graphics.printing.workflow.PrintWorkflowTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSubmittedEventArgs_7(ptr, jobPrintTicket?.ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowTarget(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSubmittedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3add0a41u, 0x3794u, 0x5569u, 0x5c8740e8ff720f83uL)
    }
}

private fun abiIPrintWorkflowSubmittedOperation_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintWorkflowSubmittedOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowSubmittedOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowSubmittedOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(status: Int): Unit = memScoped {
        checkHresult(abiIPrintWorkflowSubmittedOperation_6(ptr, status))
        Unit
    }
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSubmittedOperation_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val xpsContent: windows.graphics.printing.workflow.PrintWorkflowSourceContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowSubmittedOperation_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowSourceContent(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e4e6216u, 0x3be1u, 0x5f0fu, 0x5c81a5a2bd4eab0euL)
    }
}

object PrintWorkflowSubmittedStatus {
    const val Succeeded: Int = 0
    const val Canceled: Int = 1
    const val Failed: Int = 2
}

private fun abiIPrintWorkflowTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    val targetAsStream: windows.graphics.printing.workflow.PrintWorkflowStreamTarget? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowTarget_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowStreamTarget(it) }
    }
    val targetAsXpsObjectModelPackage: windows.graphics.printing.workflow.PrintWorkflowObjectModelTargetPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowTarget_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowObjectModelTargetPackage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29da276cu, 0xa73u, 0x5aedu, 0x4f3d970d3251f057uL)
    }
}

private fun abiIPrintWorkflowTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val printWorkflowSession: windows.graphics.printing.workflow.PrintWorkflowBackgroundSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowBackgroundSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5739d868u, 0x9d86u, 0x4052u, 0xb0cbf310becd59bbuL)
    }
}

private fun abiIPrintWorkflowUIActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowUIActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val printWorkflowSession: windows.graphics.printing.workflow.PrintWorkflowForegroundSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowUIActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowForegroundSession(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_10768(query(this@PrintWorkflowUIActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_10765(query(this@PrintWorkflowUIActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_10766(query(this@PrintWorkflowUIActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_10767(query(this@PrintWorkflowUIActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc8a844du, 0x9ebu, 0x5746u, 0x72a68dc8b5edbe9buL)
    }
}

object PrintWorkflowUICompletionStatus {
    const val Completed: Int = 0
    const val LaunchFailed: Int = 1
    const val JobFailed: Int = 2
    const val UserCanceled: Int = 3
}

private fun abiIPrintWorkflowUILauncher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PrintWorkflowUICompletionStatus: CValue<GUID> get() = guidOf(0xe4312e4bu, 0xc35du, 0x5ccbu, 0xb29072d0c4a808a6uL)

private fun abiIPrintWorkflowUILauncher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowUILauncher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isUILaunchEnabled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintWorkflowUILauncher_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun launchAndCompleteUIAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowUILauncher_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2cf68098u, 0xe07du, 0x5362u, 0xa2ad356551327df2uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64e9e22fu, 0x14ccu, 0x5828u, 0x96fb39163fb6c378uL)
    }
}

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PrintWorkflowVirtualPrinterDataAvailableEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val sourceContent: windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent(it) }
    }
    val uILauncher: windows.graphics.printing.workflow.PrintWorkflowUILauncher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowUILauncher(it) }
    }
    fun getJobPrintTicket(): windows.graphics.printing.printticket.WorkflowPrintTicket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
    fun getPdlConverter(conversionType: Int): windows.graphics.printing.workflow.PrintWorkflowPdlConverter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_10(ptr, conversionType, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlConverter(it) }
    }
    suspend fun getTargetFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    fun completeJob(status: Int): Unit = memScoped {
        checkHresult(abiIPrintWorkflowVirtualPrinterDataAvailableEventArgs_12(ptr, status))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b7d5003u, 0x14a8u, 0x5d52u, 0xa42807330fbab11fuL)
    }
}

private fun abiIPrintWorkflowVirtualPrinterSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterSession_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintWorkflowVirtualPrinterSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterSession_6(ptr, out.ptr))
        out.value
    }
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterSession_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    fun onVirtualPrinterDataAvailable(handler: (windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterSession?, windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterDataAvailableEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd307fc90u, 0xbb1du, 0x54a1u, 0x8678961d92337bcfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterDataAvailableEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintWorkflowVirtualPrinterSession_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa3926f2u, 0x8485u, 0x5c27u, 0xa0169d39e3ba2614uL)
    }
}

private fun abiIPrintWorkflowVirtualPrinterTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowVirtualPrinterTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val virtualPrinterSession: windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowVirtualPrinterSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff8f2297u, 0x727bu, 0x53ecu, 0xb9e0f393f72d4e50uL)
    }
}

private fun abiIPrintWorkflowVirtualPrinterUIEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterUIEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterUIEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterUIEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowVirtualPrinterUIEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowVirtualPrinterUIEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.graphics.printing.workflow.PrintWorkflowConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterUIEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowConfiguration(it) }
    }
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterUIEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    val sourceContent: windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterUIEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowPdlSourceContent(it) }
    }
    fun getJobPrintTicket(): windows.graphics.printing.printticket.WorkflowPrintTicket? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterUIEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowVirtualPrinterUIEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x334dbbcau, 0xbf10u, 0x585fu, 0xb7e058c4aa43a03fuL)
    }
}

private fun abiIPrintWorkflowXpsDataAvailableEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowXpsDataAvailableEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintWorkflowXpsDataAvailableEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val operation: windows.graphics.printing.workflow.PrintWorkflowSubmittedOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowXpsDataAvailableEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.workflow.PrintWorkflowSubmittedOperation(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintWorkflowXpsDataAvailableEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d11c331u, 0x54d1u, 0x434eu, 0xbe0e82c5fa58e5b2uL)
    }
}

class PrintWorkflowXpsObjectModelProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing.Workflow.PrintWorkflowXpsObjectModelProvider"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3a9f883u, 0x6a2du, 0x489bu, 0xbc1f7aab44249622uL)
    }
}

