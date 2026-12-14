@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.foundation.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAsyncCausalityTracerStatics_10(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

class AsyncCausalityTracer(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun traceSynchronousWorkCompletion(traceLevel: Int, source: Int, work: Int): Unit = memScoped {
            checkHresult(abiIAsyncCausalityTracerStatics_10(factory("Windows.Foundation.Diagnostics.AsyncCausalityTracer", guidOf(0x50850b26u, 0x267eu, 0x451bu, 0xa890ab6a370245eeuL)), traceLevel, source, work))
            Unit
        }
    
        fun onTracingStatusChanged(handler: (Inspectable?, windows.foundation.diagnostics.TracingStatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Foundation.Diagnostics.AsyncCausalityTracer", guidOf(0x50850b26u, 0x267eu, 0x451bu, 0xa890ab6a370245eeuL)), 11, 12, delegate2(guidOf(0x2bf27008u, 0x2eb4u, 0x5675u, 0xb1cde9906cc5ce64uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.foundation.diagnostics.TracingStatusChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

object CausalityRelation {
    const val AssignDelegate: Int = 0
    const val Join: Int = 1
    const val Choice: Int = 2
    const val Cancel: Int = 3
    const val Error: Int = 4
}

object CausalitySource {
    const val Application: Int = 0
    const val Library: Int = 1
    const val System: Int = 2
}

object CausalitySynchronousWork {
    const val CompletionNotification: Int = 0
    const val ProgressNotification: Int = 1
    const val Execution: Int = 2
}

object CausalityTraceLevel {
    const val Required: Int = 0
    const val Important: Int = 1
    const val Verbose: Int = 2
}

private fun abiIErrorDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIErrorDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ErrorDetails: CValue<GUID> get() = guidOf(0x9b05106du, 0x77e0u, 0x5c24u, 0x82b09b2dc8f79671uL)

private fun abiIErrorDetailsStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ErrorDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIErrorDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val longDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIErrorDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val helpUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIErrorDetails_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x378cbb01u, 0x2cc9u, 0x428fu, 0x8c552c990d463e8fuL)
        suspend fun createFromHResultAsync(errorCode: Int): windows.foundation.diagnostics.ErrorDetails? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIErrorDetailsStatics_6(factory("Windows.Foundation.Diagnostics.ErrorDetails", guidOf(0xb7703750u, 0xb1du, 0x46c8u, 0xaa0e4b8178e4fce9uL)), errorCode, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa6997f9du, 0x7195u, 0x5972u, 0x8ecd1c73aa5cb312uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.foundation.diagnostics.ErrorDetails(it) }
                }
            }
        }
    
    }
}

object ErrorOptions {
    const val None: Int = 0
    const val SuppressExceptions: Int = 1
    const val ForceExceptions: Int = 2
    const val UseSetErrorInfo: Int = 4
    const val SuppressSetErrorInfo: Int = 8
}

private fun abiIFileLoggingSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileLoggingSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileLoggingSession_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFileLoggingSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIFileLoggingSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_9099(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFileLoggingSessionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FileLoggingSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newFileLoggingSession0(name))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileLoggingSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun addLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_7(ptr, q0))
        Unit
    }
    fun addLoggingChannel(loggingChannel: Inspectable?, maxLevel: Int): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_8(ptr, q0, maxLevel))
        Unit
    }
    fun removeLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_9(ptr, q0))
        Unit
    }
    suspend fun closeAndSaveToFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileLoggingSession_10(ptr, out.ptr))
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
    fun onLogFileGenerated(handler: (windows.foundation.diagnostics.IFileLoggingSession?, windows.foundation.diagnostics.LogFileGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xc6563b0u, 0x9d8bu, 0x5b60u, 0x994bdee1174d1efbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.diagnostics.IFileLoggingSession(it) }
            val p1 = lent(a1) { windows.foundation.diagnostics.LogFileGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9099(query(this@FileLoggingSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24c74216u, 0xfed2u, 0x404cu, 0x895f1f9699cb02f7uL)
    }
}

private fun newFileLoggingSession0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileLoggingSessionFactory_6(factory("Windows.Foundation.Diagnostics.FileLoggingSession", guidOf(0xeea08dceu, 0x8447u, 0x4daau, 0x913312eb46f697d4uL)), h0, out.ptr))
    out.value!!
}

private fun abiIErrorReportingSettings_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIErrorReportingSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IErrorReportingSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setErrorOptions(value0: UInt): Unit = memScoped {
        checkHresult(abiIErrorReportingSettings_6(ptr, value0))
        Unit
    }
    fun getErrorOptions(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIErrorReportingSettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16369792u, 0xb03eu, 0x4ba1u, 0x8bb8d28f4ab4d2c0uL)
    }
}

class IFileLoggingSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileLoggingSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun addLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_7(ptr, q0))
        Unit
    }
    fun addLoggingChannel(loggingChannel: Inspectable?, maxLevel: Int): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_8(ptr, q0, maxLevel))
        Unit
    }
    fun removeLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiIFileLoggingSession_9(ptr, q0))
        Unit
    }
    suspend fun closeAndSaveToFileAsync(): windows.storage.StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFileLoggingSession_10(ptr, out.ptr))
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
    fun onLogFileGenerated(handler: (windows.foundation.diagnostics.IFileLoggingSession?, windows.foundation.diagnostics.LogFileGeneratedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xc6563b0u, 0x9d8bu, 0x5b60u, 0x994bdee1174d1efbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.diagnostics.IFileLoggingSession(it) }
            val p1 = lent(a1) { windows.foundation.diagnostics.LogFileGeneratedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24c74216u, 0xfed2u, 0x404cu, 0x895f1f9699cb02f7uL)
    }
}

private fun abiILoggingChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingChannel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingChannel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingChannel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingChannel_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingChannel_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingChannel_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

class ILoggingChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingChannel_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val enabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingChannel_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val level: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoggingChannel_8(ptr, out.ptr))
        out.value
    }
    fun logMessage(eventString: String): Unit = memScoped {
        val h0 = hstringOf(eventString)
        checkHresult(abiILoggingChannel_9(ptr, h0))
        Unit
    }
    fun logMessage(eventString: String, level: Int): Unit = memScoped {
        val h0 = hstringOf(eventString)
        checkHresult(abiILoggingChannel_10(ptr, h0, level))
        Unit
    }
    fun logValuePair(value1: String, value2: Int): Unit = memScoped {
        val h0 = hstringOf(value1)
        checkHresult(abiILoggingChannel_11(ptr, h0, value2))
        Unit
    }
    fun logValuePair(value1: String, value2: Int, level: Int): Unit = memScoped {
        val h0 = hstringOf(value1)
        checkHresult(abiILoggingChannel_12(ptr, h0, value2, level))
        Unit
    }
    fun onLoggingEnabled(handler: (windows.foundation.diagnostics.ILoggingChannel?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x52c9c2a1u, 0x54a3u, 0x5ef9u, 0x9aff014e7c454655uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.diagnostics.ILoggingChannel(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)
    }
}

private fun abiILoggingSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingSession_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILoggingSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingSession_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILoggingSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun saveToFileAsync(folder: Inspectable?, fileName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = folder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(fileName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoggingSession_7(ptr, q0, h1, out.ptr))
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
    fun addLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_8(ptr, q0))
        Unit
    }
    fun addLoggingChannel(loggingChannel: Inspectable?, maxLevel: Int): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_9(ptr, q0, maxLevel))
        Unit
    }
    fun removeLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_10(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6221f306u, 0x9380u, 0x4ad7u, 0xbaf541ea9310d768uL)
    }
}

private fun abiILoggingTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingTarget_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILoggingTarget_8(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiILoggingTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingTarget_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoggingTarget_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiILoggingTarget_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiILoggingTarget_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoggingTarget_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILoggingTarget_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiILoggingTarget_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

class ILoggingTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    fun isEnabled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_7(ptr, level, out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int, keywords: Long): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_8(ptr, level, keywords, out.ptr))
        out.value.toInt() != 0
    }
    fun logEvent(eventName: String): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_9(ptr, h0))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_10(ptr, h0, fields?.ptr))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_11(ptr, h0, fields?.ptr, level))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_12(ptr, h0, fields?.ptr, level, options?.ptr))
        Unit
    }
    fun startActivity(startEventName: String): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_13(ptr, h0, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_14(ptr, h0, fields?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_15(ptr, h0, fields?.ptr, level, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_16(ptr, h0, fields?.ptr, level, options?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)
    }
}

private fun abiILogFileGeneratedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LogFileGeneratedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILogFileGeneratedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269e976fu, 0xd38u, 0x4c1au, 0xb53fb395d881df84uL)
    }
}

private fun abiILoggingActivity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingActivity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingActivity2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingActivity2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoggingActivity2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILoggingActivityFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILoggingActivityFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

class LoggingActivity(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(activityName: String, loggingChannel: Inspectable?) : this(newLoggingActivity0(activityName, loggingChannel))
    constructor(activityName: String, loggingChannel: Inspectable?, level: Int) : this(newLoggingActivity1(activityName, loggingChannel, level))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingActivity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9099(query(this@LoggingActivity.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val channel: windows.foundation.diagnostics.LoggingChannel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingActivity2_6(query(this@LoggingActivity.ptr, guidOf(0x26c29808u, 0x6322u, 0x456au, 0xaf8280c8642f178buL)), out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingChannel(it) }
    }
    fun stopActivity(stopEventName: String): Unit = memScoped {
        val h0 = hstringOf(stopEventName)
        checkHresult(abiILoggingActivity2_7(query(this@LoggingActivity.ptr, guidOf(0x26c29808u, 0x6322u, 0x456au, 0xaf8280c8642f178buL)), h0))
        Unit
    }
    fun stopActivity(stopEventName: String, fields: windows.foundation.diagnostics.LoggingFields?): Unit = memScoped {
        val h0 = hstringOf(stopEventName)
        checkHresult(abiILoggingActivity2_8(query(this@LoggingActivity.ptr, guidOf(0x26c29808u, 0x6322u, 0x456au, 0xaf8280c8642f178buL)), h0, fields?.ptr))
        Unit
    }
    fun stopActivity(stopEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, options: windows.foundation.diagnostics.LoggingOptions?): Unit = memScoped {
        val h0 = hstringOf(stopEventName)
        checkHresult(abiILoggingActivity2_9(query(this@LoggingActivity.ptr, guidOf(0x26c29808u, 0x6322u, 0x456au, 0xaf8280c8642f178buL)), h0, fields?.ptr, options?.ptr))
        Unit
    }
    fun isEnabled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_6(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_7(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), level, out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int, keywords: Long): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_8(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), level, keywords, out.ptr))
        out.value.toInt() != 0
    }
    fun logEvent(eventName: String): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_9(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_10(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_11(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_12(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, options?.ptr))
        Unit
    }
    fun startActivity(startEventName: String): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_13(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_14(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_15(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_16(query(this@LoggingActivity.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, options?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc032941u, 0xb766u, 0x4cb5u, 0x984897ac6ba6d60cuL)
    }
}

private fun newLoggingActivity0(activityName: String, loggingChannel: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(activityName)
    val q1 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingActivityFactory_6(factory("Windows.Foundation.Diagnostics.LoggingActivity", guidOf(0x6b33b483u, 0xe10au, 0x4c58u, 0x97d510fb451074fbuL)), h0, q1, out.ptr))
    out.value!!
}

private fun newLoggingActivity1(activityName: String, loggingChannel: Inspectable?, level: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(activityName)
    val q1 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingActivityFactory_7(factory("Windows.Foundation.Diagnostics.LoggingActivity", guidOf(0x6b33b483u, 0xe10au, 0x4c58u, 0x97d510fb451074fbuL)), h0, q1, level, out.ptr))
    out.value!!
}

private fun abiILoggingChannelFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoggingChannelFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class LoggingChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newLoggingChannel0(name))
    constructor(name: String, options: windows.foundation.diagnostics.LoggingChannelOptions?) : this(newLoggingChannel0(name, options))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingChannel_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val enabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingChannel_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val level: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoggingChannel_8(ptr, out.ptr))
        out.value
    }
    fun logMessage(eventString: String): Unit = memScoped {
        val h0 = hstringOf(eventString)
        checkHresult(abiILoggingChannel_9(ptr, h0))
        Unit
    }
    fun logMessage(eventString: String, level: Int): Unit = memScoped {
        val h0 = hstringOf(eventString)
        checkHresult(abiILoggingChannel_10(ptr, h0, level))
        Unit
    }
    fun logValuePair(value1: String, value2: Int): Unit = memScoped {
        val h0 = hstringOf(value1)
        checkHresult(abiILoggingChannel_11(ptr, h0, value2))
        Unit
    }
    fun logValuePair(value1: String, value2: Int, level: Int): Unit = memScoped {
        val h0 = hstringOf(value1)
        checkHresult(abiILoggingChannel_12(ptr, h0, value2, level))
        Unit
    }
    fun onLoggingEnabled(handler: (windows.foundation.diagnostics.ILoggingChannel?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x52c9c2a1u, 0x54a3u, 0x5ef9u, 0x9aff014e7c454655uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.foundation.diagnostics.ILoggingChannel(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9099(query(this@LoggingChannel.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun isEnabled(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_6(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_7(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), level, out.ptr))
        out.value.toInt() != 0
    }
    fun isEnabled(level: Int, keywords: Long): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILoggingTarget_8(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), level, keywords, out.ptr))
        out.value.toInt() != 0
    }
    fun logEvent(eventName: String): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_9(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_10(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_11(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level))
        Unit
    }
    fun logEvent(eventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): Unit = memScoped {
        val h0 = hstringOf(eventName)
        checkHresult(abiILoggingTarget_12(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, options?.ptr))
        Unit
    }
    fun startActivity(startEventName: String): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_13(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_14(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_15(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }
    fun startActivity(startEventName: String, fields: windows.foundation.diagnostics.LoggingFields?, level: Int, options: windows.foundation.diagnostics.LoggingOptions?): windows.foundation.diagnostics.LoggingActivity? = memScoped {
        val h0 = hstringOf(startEventName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingTarget_16(query(this@LoggingChannel.ptr, guidOf(0x65f16c35u, 0xe388u, 0x4e26u, 0xb17af51cd3a83916uL)), h0, fields?.ptr, level, options?.ptr, out.ptr))
        out.value?.let { windows.foundation.diagnostics.LoggingActivity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)
    }
}

private fun newLoggingChannel0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingChannelFactory_6(factory("Windows.Foundation.Diagnostics.LoggingChannel", guidOf(0x4edc5b9cu, 0xaf80u, 0x4a9bu, 0xb0dc398f9ae5207buL)), h0, out.ptr))
    out.value!!
}

private fun newLoggingChannel0(name: String, options: windows.foundation.diagnostics.LoggingChannelOptions?): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingChannelFactory2_6(factory("Windows.Foundation.Diagnostics.LoggingChannel", guidOf(0x4c6ef5ddu, 0x3b27u, 0x4dc9u, 0x99f0299c6e4603a1uL)), h0, options?.ptr, out.ptr))
    out.value!!
}

class LoggingChannelOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Foundation.Diagnostics.LoggingChannelOptions"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3e847ffu, 0xebbu, 0x4a53u, 0x8c54dec24926cb2cuL)
    }
}

object LoggingFieldFormat {
    const val Default: Int = 0
    const val Hidden: Int = 1
    const val String: Int = 2
    const val Boolean: Int = 3
    const val Hexadecimal: Int = 4
    const val ProcessId: Int = 5
    const val ThreadId: Int = 6
    const val Port: Int = 7
    const val Ipv4Address: Int = 8
    const val Ipv6Address: Int = 9
    const val SocketAddress: Int = 10
    const val Xml: Int = 11
    const val Json: Int = 12
    const val Win32Error: Int = 13
    const val NTStatus: Int = 14
    const val HResult: Int = 15
    const val FileTime: Int = 16
    const val Signed: Int = 17
    const val Unsigned: Int = 18
}

private fun abiILoggingFields_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILoggingFields_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingFields_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILoggingFields_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingFields_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Int, a3: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: Int, a3: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int, a3: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_37(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_38(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_39(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_43(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_44(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_49(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiILoggingFields_50(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Int): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiILoggingFields_51(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Int, a3: Int): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, a3)

private fun abiILoggingFields_55(self: COpaquePointer?, a0: CPointer<*>?, a1: Float): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_56(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Float, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_57(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Int, a3: Int): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Float, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_61(self: COpaquePointer?, a0: CPointer<*>?, a1: Double): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Double) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_62(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Int): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Double, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_63(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Int, a3: Int): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Double, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_67(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort): Int = method(self, 67).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_68(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_69(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int, a3: Int): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_73(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 73).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILoggingFields_74(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Int): Int = method(self, 74).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiILoggingFields_75(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Int, a3: Int): Int = method(self, 75).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3)

private fun abiILoggingFields_79(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoggingFields_80(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiILoggingFields_81(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 81).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiILoggingFields_91(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_92(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_93(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_97(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 97).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_98(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 98).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_99(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 99).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_103(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 103).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_104(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 104).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_105(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 105).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_109(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 109).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_110(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 110).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_111(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 111).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiILoggingFields_115(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 115).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILoggingFields_116(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 116).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiILoggingFields_117(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int): Int = method(self, 117).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

class LoggingFields(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Foundation.Diagnostics.LoggingFields"))
    fun clear(): Unit = memScoped {
        checkHresult(abiILoggingFields_6(ptr))
        Unit
    }
    fun beginStruct(name: String): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_7(ptr, h0))
        Unit
    }
    fun beginStruct(name: String, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_8(ptr, h0, tags))
        Unit
    }
    fun endStruct(): Unit = memScoped {
        checkHresult(abiILoggingFields_9(ptr))
        Unit
    }
    fun addEmpty(name: String): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_10(ptr, h0))
        Unit
    }
    fun addEmpty(name: String, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_11(ptr, h0, format))
        Unit
    }
    fun addEmpty(name: String, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_12(ptr, h0, format, tags))
        Unit
    }
    fun addUInt8(name: String, value0: UByte): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_13(ptr, h0, value0))
        Unit
    }
    fun addUInt8(name: String, value0: UByte, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_14(ptr, h0, value0, format))
        Unit
    }
    fun addUInt8(name: String, value0: UByte, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_15(ptr, h0, value0, format, tags))
        Unit
    }
    fun addInt16(name: String, value0: Short): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_19(ptr, h0, value0))
        Unit
    }
    fun addInt16(name: String, value0: Short, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_20(ptr, h0, value0, format))
        Unit
    }
    fun addInt16(name: String, value0: Short, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_21(ptr, h0, value0, format, tags))
        Unit
    }
    fun addUInt16(name: String, value0: UShort): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_25(ptr, h0, value0))
        Unit
    }
    fun addUInt16(name: String, value0: UShort, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_26(ptr, h0, value0, format))
        Unit
    }
    fun addUInt16(name: String, value0: UShort, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_27(ptr, h0, value0, format, tags))
        Unit
    }
    fun addInt32(name: String, value0: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_31(ptr, h0, value0))
        Unit
    }
    fun addInt32(name: String, value0: Int, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_32(ptr, h0, value0, format))
        Unit
    }
    fun addInt32(name: String, value0: Int, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_33(ptr, h0, value0, format, tags))
        Unit
    }
    fun addUInt32(name: String, value0: UInt): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_37(ptr, h0, value0))
        Unit
    }
    fun addUInt32(name: String, value0: UInt, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_38(ptr, h0, value0, format))
        Unit
    }
    fun addUInt32(name: String, value0: UInt, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_39(ptr, h0, value0, format, tags))
        Unit
    }
    fun addInt64(name: String, value0: Long): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_43(ptr, h0, value0))
        Unit
    }
    fun addInt64(name: String, value0: Long, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_44(ptr, h0, value0, format))
        Unit
    }
    fun addInt64(name: String, value0: Long, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_45(ptr, h0, value0, format, tags))
        Unit
    }
    fun addUInt64(name: String, value0: ULong): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_49(ptr, h0, value0))
        Unit
    }
    fun addUInt64(name: String, value0: ULong, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_50(ptr, h0, value0, format))
        Unit
    }
    fun addUInt64(name: String, value0: ULong, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_51(ptr, h0, value0, format, tags))
        Unit
    }
    fun addSingle(name: String, value0: Float): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_55(ptr, h0, value0))
        Unit
    }
    fun addSingle(name: String, value0: Float, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_56(ptr, h0, value0, format))
        Unit
    }
    fun addSingle(name: String, value0: Float, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_57(ptr, h0, value0, format, tags))
        Unit
    }
    fun addDouble(name: String, value0: Double): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_61(ptr, h0, value0))
        Unit
    }
    fun addDouble(name: String, value0: Double, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_62(ptr, h0, value0, format))
        Unit
    }
    fun addDouble(name: String, value0: Double, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_63(ptr, h0, value0, format, tags))
        Unit
    }
    fun addChar16(name: String, value0: Char): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_67(ptr, h0, value0.code.toUShort()))
        Unit
    }
    fun addChar16(name: String, value0: Char, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_68(ptr, h0, value0.code.toUShort(), format))
        Unit
    }
    fun addChar16(name: String, value0: Char, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_69(ptr, h0, value0.code.toUShort(), format, tags))
        Unit
    }
    fun addBoolean(name: String, value0: Boolean): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_73(ptr, h0, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun addBoolean(name: String, value0: Boolean, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_74(ptr, h0, (if (value0) 1 else 0).toUByte(), format))
        Unit
    }
    fun addBoolean(name: String, value0: Boolean, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiILoggingFields_75(ptr, h0, (if (value0) 1 else 0).toUByte(), format, tags))
        Unit
    }
    fun addString(name: String, value0: String): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiILoggingFields_79(ptr, h0, h1))
        Unit
    }
    fun addString(name: String, value0: String, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiILoggingFields_80(ptr, h0, h1, format))
        Unit
    }
    fun addString(name: String, value0: String, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(value0)
        checkHresult(abiILoggingFields_81(ptr, h0, h1, format, tags))
        Unit
    }
    fun addDateTime(name: String, value0: windows.foundation.DateTime): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_91(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun addDateTime(name: String, value0: windows.foundation.DateTime, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_92(ptr, h0, byValue(s1, 8L), format))
        Unit
    }
    fun addDateTime(name: String, value0: windows.foundation.DateTime, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_93(ptr, h0, byValue(s1, 8L), format, tags))
        Unit
    }
    fun addTimeSpan(name: String, value0: windows.foundation.TimeSpan): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_97(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun addTimeSpan(name: String, value0: windows.foundation.TimeSpan, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_98(ptr, h0, byValue(s1, 8L), format))
        Unit
    }
    fun addTimeSpan(name: String, value0: windows.foundation.TimeSpan, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_99(ptr, h0, byValue(s1, 8L), format, tags))
        Unit
    }
    fun addPoint(name: String, value0: windows.foundation.Point): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_103(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun addPoint(name: String, value0: windows.foundation.Point, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_104(ptr, h0, byValue(s1, 8L), format))
        Unit
    }
    fun addPoint(name: String, value0: windows.foundation.Point, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_105(ptr, h0, byValue(s1, 8L), format, tags))
        Unit
    }
    fun addSize(name: String, value0: windows.foundation.Size): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_109(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun addSize(name: String, value0: windows.foundation.Size, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_110(ptr, h0, byValue(s1, 8L), format))
        Unit
    }
    fun addSize(name: String, value0: windows.foundation.Size, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiILoggingFields_111(ptr, h0, byValue(s1, 8L), format, tags))
        Unit
    }
    fun addRect(name: String, value0: windows.foundation.Rect): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiILoggingFields_115(ptr, h0, byValue(s1, 16L)))
        Unit
    }
    fun addRect(name: String, value0: windows.foundation.Rect, format: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiILoggingFields_116(ptr, h0, byValue(s1, 16L), format))
        Unit
    }
    fun addRect(name: String, value0: windows.foundation.Rect, format: Int, tags: Int): Unit = memScoped {
        val h0 = hstringOf(name)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiILoggingFields_117(ptr, h0, byValue(s1, 16L), format, tags))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7f6b7afu, 0x762du, 0x4579u, 0x83bd52c23bc333bcuL)
    }
}

object LoggingLevel {
    const val Verbose: Int = 0
    const val Information: Int = 1
    const val Warning: Int = 2
    const val Error: Int = 3
    const val Critical: Int = 4
}

object LoggingOpcode {
    const val Info: Int = 0
    const val Start: Int = 1
    const val Stop: Int = 2
    const val Reply: Int = 6
    const val Resume: Int = 7
    const val Suspend: Int = 8
    const val Send: Int = 9
}

private fun abiILoggingOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingOptions_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILoggingOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILoggingOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingOptions_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILoggingOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoggingOptions_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILoggingOptionsFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class LoggingOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Foundation.Diagnostics.LoggingOptions"))
    constructor(keywords: Long) : this(newLoggingOptions0(keywords))
    var keywords: Long
        get() = memScoped {
        val out = alloc<LongVar>()
        checkHresult(abiILoggingOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoggingOptions_7(ptr, value))
        }
    var tags: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoggingOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoggingOptions_9(ptr, value))
        }
    var task: Short
        get() = memScoped {
        val out = alloc<ShortVar>()
        checkHresult(abiILoggingOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoggingOptions_11(ptr, value))
        }
    var opcode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoggingOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILoggingOptions_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90bc7850u, 0x192u, 0x4f5du, 0xac26006adaca12d8uL)
    }
}

private fun newLoggingOptions0(keywords: Long): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingOptionsFactory_6(factory("Windows.Foundation.Diagnostics.LoggingOptions", guidOf(0xd713c6cbu, 0x98abu, 0x464bu, 0x9f22a3268478368auL)), keywords, out.ptr))
    out.value!!
}

private fun abiILoggingSessionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LoggingSession(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newLoggingSession0(name))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILoggingSession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun saveToFileAsync(folder: Inspectable?, fileName: String): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = folder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(fileName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoggingSession_7(ptr, q0, h1, out.ptr))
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
    fun addLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_8(ptr, q0))
        Unit
    }
    fun addLoggingChannel(loggingChannel: Inspectable?, maxLevel: Int): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_9(ptr, q0, maxLevel))
        Unit
    }
    fun removeLoggingChannel(loggingChannel: Inspectable?): Unit = memScoped {
        val q0 = loggingChannel?.let { query(it.ptr, guidOf(0xe9a50343u, 0x11d7u, 0x4f01u, 0xb5cacf495278c0a8uL)) }
        checkHresult(abiILoggingSession_10(ptr, q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_9099(query(this@LoggingSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6221f306u, 0x9380u, 0x4ad7u, 0xbaf541ea9310d768uL)
    }
}

private fun newLoggingSession0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILoggingSessionFactory_6(factory("Windows.Foundation.Diagnostics.LoggingSession", guidOf(0x4e937ee5u, 0x58fdu, 0x45e0u, 0x8c2fa132eff95c1euL)), h0, out.ptr))
    out.value!!
}

class RuntimeBrokerErrorSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Foundation.Diagnostics.RuntimeBrokerErrorSettings"))
    fun setErrorOptions(value0: UInt): Unit = memScoped {
        checkHresult(abiIErrorReportingSettings_6(ptr, value0))
        Unit
    }
    fun getErrorOptions(): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIErrorReportingSettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16369792u, 0xb03eu, 0x4ba1u, 0x8bb8d28f4ab4d2c0uL)
    }
}

private fun abiITracingStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITracingStatusChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TracingStatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val enabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITracingStatusChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val traceLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITracingStatusChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x410b7711u, 0xff3bu, 0x477fu, 0x9c9ad2efda302dc3uL)
    }
}

