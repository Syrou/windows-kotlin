@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.printers.extensions

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPrint3DWorkflow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DWorkflow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DWorkflow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DWorkflow_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class Print3DWorkflow(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceID: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflow_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun getPrintModelPackage(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflow_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    var isPrintReady: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrint3DWorkflow_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPrint3DWorkflow_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onPrintRequested(handler: (windows.devices.printers.extensions.Print3DWorkflow?, windows.devices.printers.extensions.Print3DWorkflowPrintRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x5f4c6603u, 0x5512u, 0x59aau, 0x8d96b1389d8b5796uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.printers.extensions.Print3DWorkflow(it) }
            val p1 = lent(a1) { windows.devices.printers.extensions.Print3DWorkflowPrintRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPrinterChanged(handler: (windows.devices.printers.extensions.Print3DWorkflow?, windows.devices.printers.extensions.Print3DWorkflowPrinterChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Print3DWorkflow.ptr, guidOf(0xa2a6c54fu, 0x8ac1u, 0x4918u, 0x9741e34f3004239euL)), 6, 7, delegate2(guidOf(0xb4b5ddc2u, 0x1a74u, 0x5905u, 0x9fc5ddaae9a3ab93uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.printers.extensions.Print3DWorkflow(it) }
            val p1 = lent(a1) { windows.devices.printers.extensions.Print3DWorkflowPrinterChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc56f74bdu, 0x3669u, 0x4a66u, 0xab42c8151930cd34uL)
    }
}

object Print3DWorkflowDetail {
    const val Unknown: Int = 0
    const val ModelExceedsPrintBed: Int = 1
    const val UploadFailed: Int = 2
    const val InvalidMaterialSelection: Int = 3
    const val InvalidModel: Int = 4
    const val ModelNotManifold: Int = 5
    const val InvalidPrintTicket: Int = 6
}

private fun abiIPrint3DWorkflowPrintRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DWorkflowPrintRequestedEventArgs_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrint3DWorkflowPrintRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrint3DWorkflowPrintRequestedEventArgs_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class Print3DWorkflowPrintRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrint3DWorkflowPrintRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun setExtendedStatus(value0: Int): Unit = memScoped {
        checkHresult(abiIPrint3DWorkflowPrintRequestedEventArgs_7(ptr, value0))
        Unit
    }
    fun setSource(source: Inspectable?): Unit = memScoped {
        checkHresult(abiIPrint3DWorkflowPrintRequestedEventArgs_8(ptr, source?.ptr))
        Unit
    }
    fun setSourceChanged(value0: Boolean): Unit = memScoped {
        checkHresult(abiIPrint3DWorkflowPrintRequestedEventArgs_9(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f8c858u, 0x5ac8u, 0x4b55u, 0x8a5fe61567dafb4duL)
    }
}

private fun abiIPrint3DWorkflowPrinterChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Print3DWorkflowPrinterChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val newDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrint3DWorkflowPrinterChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45226402u, 0x95fcu, 0x4847u, 0x93b3134dbf5c60f7uL)
    }
}

object Print3DWorkflowStatus {
    const val Abandoned: Int = 0
    const val Canceled: Int = 1
    const val Failed: Int = 2
    const val Slicing: Int = 3
    const val Submitted: Int = 4
}

private fun abiIPrintExtensionContextStatic_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PrintExtensionContext(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun fromDeviceId(deviceId: String): Inspectable? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintExtensionContextStatic_6(factory("Windows.Devices.Printers.Extensions.PrintExtensionContext", guidOf(0xe70d9fc1u, 0xff79u, 0x4aa4u, 0x8c9b0c93aedfde8auL)), h0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
    }
}

private fun abiIPrintNotificationEventDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintNotificationEventDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintNotificationEventDetails_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintNotificationEventDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val printerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintNotificationEventDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var eventData: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintNotificationEventDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintNotificationEventDetails_8(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe00e4c8au, 0x4828u, 0x4da1u, 0x8bb88672df8515e7uL)
    }
}

private fun abiIPrintTaskConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val printerExtensionContext: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskConfiguration_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun onSaveRequested(handler: (windows.devices.printers.extensions.PrintTaskConfiguration?, windows.devices.printers.extensions.PrintTaskConfigurationSaveRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x363f57au, 0xb7a2u, 0x5e20u, 0xa156253423e7ee40uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.printers.extensions.PrintTaskConfiguration(it) }
            val p1 = lent(a1) { windows.devices.printers.extensions.PrintTaskConfigurationSaveRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3c22451u, 0x3aa4u, 0x4885u, 0x9240311f5f8fbe9duL)
    }
}

private fun abiIPrintTaskConfigurationSaveRequest_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintTaskConfigurationSaveRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskConfigurationSaveRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTaskConfigurationSaveRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskConfigurationSaveRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    fun cancel(): Unit = memScoped {
        checkHresult(abiIPrintTaskConfigurationSaveRequest_6(ptr))
        Unit
    }
    fun save(printerExtensionContext: Inspectable?): Unit = memScoped {
        checkHresult(abiIPrintTaskConfigurationSaveRequest_7(ptr, printerExtensionContext?.ptr))
        Unit
    }
    fun getDeferral(): windows.devices.printers.extensions.PrintTaskConfigurationSaveRequestedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskConfigurationSaveRequest_8(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.PrintTaskConfigurationSaveRequestedDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintTaskConfigurationSaveRequest_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeaf2fcbu, 0x621eu, 0x4b62u, 0xac77b281cce08d60uL)
    }
}

private fun abiIPrintTaskConfigurationSaveRequestedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintTaskConfigurationSaveRequestedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIPrintTaskConfigurationSaveRequestedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe959d568u, 0xf729u, 0x44a4u, 0x871dbd0628696a33uL)
    }
}

private fun abiIPrintTaskConfigurationSaveRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintTaskConfigurationSaveRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.printers.extensions.PrintTaskConfigurationSaveRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintTaskConfigurationSaveRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.extensions.PrintTaskConfigurationSaveRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe06c2879u, 0xd61u, 0x4938u, 0x91d096a45bee8479uL)
    }
}

