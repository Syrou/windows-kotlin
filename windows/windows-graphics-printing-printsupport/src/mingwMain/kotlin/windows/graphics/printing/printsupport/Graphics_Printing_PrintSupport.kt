@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.printing.printsupport

import kotlinx.cinterop.*
import windows.runtime.*

object IppCommunicationErrorKind {
    const val Other: Int = 0
    const val Timeout: Int = 1
    const val ConnectionError: Int = 2
    const val AccessDenied: Int = 3
}

object IppPrinterCommunicationKind {
    const val Network: Int = 0
    const val Usb: Int = 1
    const val PrinterConnection: Int = 2
    const val UniversalPrint: Int = 3
    const val VirtualPrinter: Int = 4
}

object PrintSupportAppContracts {
    const val None: Int = 0
    const val JobBackgroundSession: Int = 1
    const val SettingsUI: Int = 2
    const val Extension: Int = 4
    const val JobUI: Int = 8
    const val VirtualPrinterBackgroundSession: Int = 16
    const val EnterpriseManagementUI: Int = 32
}

private fun abiIPrintSupportAppInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportAppInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

private fun abiIReference_1_6_10583(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_10583(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIPrintSupportAppInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintSupportAppInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PrintSupportAppInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val appInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportAppInfo_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    val supportedContracts: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintSupportAppInfo_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x913cd9e0u, 0xcb44u, 0x5ae4u, 0xb984f6e80e872320uL)
        fun getPrintJobShowsUI(printerName: String, printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?): windows.graphics.printing.printsupport.IReference_Boolean? = memScoped {
            val h0 = hstringOf(printerName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSupportAppInfoStatics_6(factory("Windows.Graphics.Printing.PrintSupport.PrintSupportAppInfo", guidOf(0x3246a41du, 0x2757u, 0x544du, 0xaafab38461896270uL)), h0, printTicket?.ptr, out.ptr))
            out.value?.let { windows.graphics.printing.printsupport.IReference_Boolean(it) }
        }
    
        fun fromPrinterName(printerName: String): windows.graphics.printing.printsupport.PrintSupportAppInfo? = memScoped {
            val h0 = hstringOf(printerName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSupportAppInfoStatics_7(factory("Windows.Graphics.Printing.PrintSupport.PrintSupportAppInfo", guidOf(0x3246a41du, 0x2757u, 0x544du, 0xaafab38461896270uL)), h0, out.ptr))
            out.value?.let { windows.graphics.printing.printsupport.PrintSupportAppInfo(it) }
        }
    
    }
}

private fun abiIPrintSupportCommunicationErrorDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportCommunicationErrorDetectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportCommunicationErrorDetectedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportCommunicationErrorDetectedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportCommunicationErrorDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportCommunicationErrorDetectedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintSupportCommunicationErrorDetectedEventArgs_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val communicationConfiguration: windows.graphics.printing.printsupport.PrintSupportIppCommunicationConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportCommunicationErrorDetectedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportIppCommunicationConfiguration(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportCommunicationErrorDetectedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c90151eu, 0xad1bu, 0x5081u, 0xa4914a2d94244f2duL)
    }
}

private fun abiIPrintSupportEnterpriseManagementUIEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6_10591(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7_10592(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8_10593(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgsWithUser_6_10594(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportEnterpriseManagementUIEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportEnterpriseManagementUIEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_10591(query(this@PrintSupportEnterpriseManagementUIEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_10592(query(this@PrintSupportEnterpriseManagementUIEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_10593(query(this@PrintSupportEnterpriseManagementUIEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_10594(query(this@PrintSupportEnterpriseManagementUIEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b1c2850u, 0x4bf7u, 0x5894u, 0x89fae89d9ea4eb2euL)
    }
}

private fun abiIPrintSupportExtensionSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportExtensionSession_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PrintSupportExtensionSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportExtensionSession_6(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }
    fun onPrintTicketValidationRequested(handler: (windows.graphics.printing.printsupport.PrintSupportExtensionSession?, windows.graphics.printing.printsupport.PrintSupportPrintTicketValidationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xad13135au, 0x1c8fu, 0x5ebdu, 0xa426eb7434639d11uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.printsupport.PrintSupportExtensionSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.printsupport.PrintSupportPrintTicketValidationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPrintDeviceCapabilitiesChanged(handler: (windows.graphics.printing.printsupport.PrintSupportExtensionSession?, windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xf9203731u, 0x8ec4u, 0x5001u, 0xa5b7b67fee4ca00buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.printsupport.PrintSupportExtensionSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPrintSupportExtensionSession_11(ptr))
        Unit
    }
    fun onPrinterSelected(handler: (windows.graphics.printing.printsupport.PrintSupportExtensionSession?, windows.graphics.printing.printsupport.PrintSupportPrinterSelectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PrintSupportExtensionSession.ptr, guidOf(0x10fa8c11u, 0x6de8u, 0x5765u, 0x8fcfe716e0f27ed1uL)), 6, 7, delegate2(guidOf(0xcff2f5cu, 0x9b0du, 0x56d5u, 0xafe8c213f2b3793duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.printsupport.PrintSupportExtensionSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.printsupport.PrintSupportPrinterSelectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCommunicationErrorDetected(handler: (windows.graphics.printing.printsupport.PrintSupportExtensionSession?, windows.graphics.printing.printsupport.PrintSupportCommunicationErrorDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@PrintSupportExtensionSession.ptr, guidOf(0xd1b755du, 0x1273u, 0x5e14u, 0x81d3b6bb582b9ed8uL)), 6, 7, delegate2(guidOf(0xcee7c5eau, 0x81e8u, 0x54a0u, 0x93c69f926e1eeb3duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.printing.printsupport.PrintSupportExtensionSession(it) }
            val p1 = lent(a1) { windows.graphics.printing.printsupport.PrintSupportCommunicationErrorDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea45f1au, 0xf4c6u, 0x54b3u, 0xa0b8a559839aa4c3uL)
    }
}

private fun abiIPrintSupportExtensionTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportExtensionTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.graphics.printing.printsupport.PrintSupportExtensionSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportExtensionTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportExtensionSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae083711u, 0x9b09u, 0x55d1u, 0xa0ae2a14c5f83d6auL)
    }
}

private fun abiIPrintSupportIppCommunicationConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportIppCommunicationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val communicationKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportIppCommunicationConfiguration_6(ptr, out.ptr))
        out.value
    }
    val canModifyTimeouts: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPrintSupportIppCommunicationConfiguration_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val ippAttributeTimeouts: windows.graphics.printing.printsupport.PrintSupportIppCommunicationTimeouts? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportIppCommunicationConfiguration_8(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportIppCommunicationTimeouts(it) }
    }
    val ippJobTimeouts: windows.graphics.printing.printsupport.PrintSupportIppCommunicationTimeouts? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportIppCommunicationConfiguration_9(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportIppCommunicationTimeouts(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbc36e0bu, 0x2d90u, 0x53b9u, 0x90d293faf30dafdduL)
    }
}

private fun abiIPrintSupportIppCommunicationTimeouts_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationTimeouts_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportIppCommunicationTimeouts_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationTimeouts_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportIppCommunicationTimeouts_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportIppCommunicationTimeouts_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class PrintSupportIppCommunicationTimeouts(ptr: COpaquePointer) : Inspectable(ptr) {
    var connectTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintSupportIppCommunicationTimeouts_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrintSupportIppCommunicationTimeouts_7(ptr, byValue(s0, 8L)))
        }
    var sendTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintSupportIppCommunicationTimeouts_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrintSupportIppCommunicationTimeouts_9(ptr, byValue(s0, 8L)))
        }
    var receiveTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintSupportIppCommunicationTimeouts_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPrintSupportIppCommunicationTimeouts_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3b2de71u, 0x564cu, 0x5806u, 0xa1a9c6043ca5d373uL)
    }
}

private fun abiIPrintSupportMxdcImageQualityConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportMxdcImageQualityConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportMxdcImageQualityConfiguration_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class PrintSupportMxdcImageQualityConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var normalOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_7(ptr, value))
        }
    var draftOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_9(ptr, value))
        }
    var highOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_11(ptr, value))
        }
    var photographicOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_13(ptr, value))
        }
    var textOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_15(ptr, value))
        }
    var automaticOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_17(ptr, value))
        }
    var faxOutputQuality: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportMxdcImageQualityConfiguration_19(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0d0b86u, 0xd202u, 0x58a3u, 0xa1ed2ef9dbc0f291uL)
    }
}

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_10625(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_10626(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_10627(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10625(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10626(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10627(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_10628(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.graphics.printing.printsupport.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10628(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs5_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PrintSupportPrintDeviceCapabilitiesChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentPrintDeviceCapabilities(): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    fun updatePrintDeviceCapabilities(updatedPdc: windows.data.xml.dom.XmlDocument?): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_7(ptr, updatedPdc?.ptr))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    fun setSupportedPdlPassthroughContentTypes(supportedPdlContentTypes: Inspectable?): Unit = memScoped {
        val q0 = supportedPdlContentTypes?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_6(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x469df9e7u, 0xfd07u, 0x5eebu, 0xa07d9fcc67f089bauL)), q0))
        Unit
    }
    val resourceLanguage: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_7(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x469df9e7u, 0xfd07u, 0x5eebu, 0xa07d9fcc67f089bauL)), out.ptr))
        takeHstring(out.value)
    }
    fun getCurrentPrintDeviceResources(): windows.data.xml.dom.XmlDocument? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_8(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x469df9e7u, 0xfd07u, 0x5eebu, 0xa07d9fcc67f089bauL)), out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    fun updatePrintDeviceResources(updatedPdr: windows.data.xml.dom.XmlDocument?): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_9(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x469df9e7u, 0xfd07u, 0x5eebu, 0xa07d9fcc67f089bauL)), updatedPdr?.ptr))
        Unit
    }
    fun setPrintDeviceCapabilitiesUpdatePolicy(updatePolicy: windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy?): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs2_10(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x469df9e7u, 0xfd07u, 0x5eebu, 0xa07d9fcc67f089bauL)), updatePolicy?.ptr))
        Unit
    }
    val communicationConfiguration: windows.graphics.printing.printsupport.PrintSupportIppCommunicationConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs3_6(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0xd4e9b3fcu, 0x8094u, 0x5cb6u, 0xa343ce7a97187b45uL)), out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportIppCommunicationConfiguration(it) }
    }
    val mxdcImageQualityConfiguration: windows.graphics.printing.printsupport.PrintSupportMxdcImageQualityConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs4_6(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0x31734ad5u, 0x9bfbu, 0x5bfbu, 0xbdef8476258e3390uL)), out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportMxdcImageQualityConfiguration(it) }
    }
    fun setPdlPassthroughWithJobAttributesSupported(supported: Boolean): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintDeviceCapabilitiesChangedEventArgs5_6(query(this@PrintSupportPrintDeviceCapabilitiesChangedEventArgs.ptr, guidOf(0xbc72f631u, 0x8177u, 0x5ef0u, 0x94c1929080525b5auL)), (if (supported) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15969bf0u, 0x9028u, 0x5722u, 0x8a377d7c34b41dd6uL)
    }
}

private fun abiIPrintSupportPrintDeviceCapabilitiesUpdatePolicyStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrintSupportPrintDeviceCapabilitiesUpdatePolicyStatics_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class PrintSupportPrintDeviceCapabilitiesUpdatePolicy(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f5fc025u, 0x8c35u, 0x5529u, 0x80388cdc3634bbcduL)
        fun createPeriodicRefresh(updatePeriod: windows.foundation.TimeSpan): windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy? = memScoped {
            val s0 = allocArray<LongVar>(1)
            updatePeriod.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSupportPrintDeviceCapabilitiesUpdatePolicyStatics_6(factory("Windows.Graphics.Printing.PrintSupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy", guidOf(0x3d9e1a70u, 0x7c39u, 0x551fu, 0xaa1ff8ca35b3119euL)), byValue(s0, 8L), out.ptr))
            out.value?.let { windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy(it) }
        }
    
        fun createPrintJobRefresh(numberOfJobs: UInt): windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPrintSupportPrintDeviceCapabilitiesUpdatePolicyStatics_7(factory("Windows.Graphics.Printing.PrintSupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy", guidOf(0x3d9e1a70u, 0x7c39u, 0x551fu, 0xaa1ff8ca35b3119euL)), numberOfJobs, out.ptr))
            out.value?.let { windows.graphics.printing.printsupport.PrintSupportPrintDeviceCapabilitiesUpdatePolicy(it) }
        }
    
    }
}

private fun abiIPrintSupportPrintTicketElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintTicketElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintTicketElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintTicketElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportPrintTicketElement(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Graphics.Printing.PrintSupport.PrintSupportPrintTicketElement"))
    var localName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintTicketElement_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintSupportPrintTicketElement_7(ptr, h0))
        }
    var namespaceUri: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintTicketElement_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPrintSupportPrintTicketElement_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b2a4489u, 0x730du, 0x5be7u, 0x80e68332941abf13uL)
    }
}

private fun abiIPrintSupportPrintTicketValidationRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintTicketValidationRequestedEventArgs_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintSupportPrintTicketValidationRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrintTicketValidationRequestedEventArgs2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PrintSupportPrintTicketValidationRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintTicketValidationRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
    fun setPrintTicketValidationStatus(status: Int): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintTicketValidationRequestedEventArgs_7(ptr, status))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrintTicketValidationRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    fun setPrintJobShowsUI(showsUI: Boolean): Unit = memScoped {
        checkHresult(abiIPrintSupportPrintTicketValidationRequestedEventArgs2_6(query(this@PrintSupportPrintTicketValidationRequestedEventArgs.ptr, guidOf(0x39749075u, 0xd02du, 0x5fd1u, 0x9c4b46bb8db7316buL)), (if (showsUI) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338e4e69u, 0xdb55u, 0x55c7u, 0x8338ef64680a8f90uL)
    }
}

private fun abiIPrintSupportPrinterSelectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_PrintSupportPrintTicketElement: CValue<GUID> get() = guidOf(0x8e4a9120u, 0xda3eu, 0x5f31u, 0x8739405a3b2dbfb5uL)

val IID_IIterator_PrintSupportPrintTicketElement: CValue<GUID> get() = guidOf(0x33a97a91u, 0x9bf9u, 0x59a7u, 0x9da7b639e45f0647uL)

class IIterator_PrintSupportPrintTicketElement(ptr: COpaquePointer) : ComIterator<windows.graphics.printing.printsupport.PrintSupportPrintTicketElement?>(ptr) {
    override val current: windows.graphics.printing.printsupport.PrintSupportPrintTicketElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_10625(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportPrintTicketElement(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_10626(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_10627(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a97a91u, 0x9bf9u, 0x59a7u, 0x9da7b639e45f0647uL)
    }
}

class IIterable_PrintSupportPrintTicketElement(ptr: COpaquePointer) : ComIterable<windows.graphics.printing.printsupport.PrintSupportPrintTicketElement?>(ptr) {
    override fun first(): windows.graphics.printing.printsupport.IIterator_PrintSupportPrintTicketElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_10628(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.IIterator_PrintSupportPrintTicketElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e4a9120u, 0xda3eu, 0x5f31u, 0x8739405a3b2dbfb5uL)
    }
}

private fun abiIPrintSupportPrinterSelectedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportPrinterSelectedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportPrinterSelectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceAppInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    var printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPrintSupportPrinterSelectedEventArgs_8(ptr, value?.ptr))
        }
    fun setAdditionalFeatures(features: Inspectable?): Unit = memScoped {
        val q0 = features?.let { query(it.ptr, guidOf(0x8e4a9120u, 0xda3eu, 0x5f31u, 0x8739405a3b2dbfb5uL)) }
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_9(ptr, q0))
        Unit
    }
    fun setAdditionalParameters(parameters: Inspectable?): Unit = memScoped {
        val q0 = parameters?.let { query(it.ptr, guidOf(0x8e4a9120u, 0xda3eu, 0x5f31u, 0x8739405a3b2dbfb5uL)) }
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_10(ptr, q0))
        Unit
    }
    val allowedAdditionalFeaturesAndParametersCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_11(ptr, out.ptr))
        out.value
    }
    fun setAdaptiveCard(adaptiveCard: Inspectable?): Unit = memScoped {
        val q0 = adaptiveCard?.let { query(it.ptr, guidOf(0x72d0568cu, 0xa274u, 0x41cdu, 0x82a8989d40b9b05euL)) }
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_12(ptr, q0))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportPrinterSelectedEventArgs_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b1cb7d9u, 0xa8a4u, 0x5c09u, 0xadb266165f817977uL)
    }
}

private fun abiIPrintSupportSessionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSessionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportSessionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceAppInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSessionInfo_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    val printer: windows.devices.printers.IppPrintDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSessionInfo_7(ptr, out.ptr))
        out.value?.let { windows.devices.printers.IppPrintDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x852149afu, 0x777du, 0x53e9u, 0x9ee945d3f4b5be9cuL)
    }
}

private fun abiIPrintSupportSettingsActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsActivatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportSettingsActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.graphics.printing.printsupport.PrintSupportSettingsUISession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSettingsActivatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportSettingsUISession(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSettingsActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val ownerWindowId: windows.ui.WindowId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPrintSupportSettingsActivatedEventArgs2_6(query(this@PrintSupportSettingsActivatedEventArgs.ptr, guidOf(0xabe45f6eu, 0xdc9du, 0x5403u, 0x8107c864d9276367uL)), out))
        windows.ui.WindowId.read(out)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_10591(query(this@PrintSupportSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_10592(query(this@PrintSupportSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_10593(query(this@PrintSupportSettingsActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_10594(query(this@PrintSupportSettingsActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e1b565eu, 0xa013u, 0x55eau, 0x9b8ceea39d9fb6c1uL)
    }
}

private fun abiIPrintSupportSettingsUISession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsUISession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsUISession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsUISession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSupportSettingsUISession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PrintSupportSettingsUISession(ptr: COpaquePointer) : Inspectable(ptr) {
    val sessionPrintTicket: windows.graphics.printing.printticket.WorkflowPrintTicket? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSettingsUISession_6(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printticket.WorkflowPrintTicket(it) }
    }
    val documentTitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSettingsUISession_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val launchKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPrintSupportSettingsUISession_8(ptr, out.ptr))
        out.value
    }
    fun updatePrintTicket(printTicket: windows.graphics.printing.printticket.WorkflowPrintTicket?): Unit = memScoped {
        checkHresult(abiIPrintSupportSettingsUISession_9(ptr, printTicket?.ptr))
        Unit
    }
    val sessionInfo: windows.graphics.printing.printsupport.PrintSupportSessionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPrintSupportSettingsUISession_10(ptr, out.ptr))
        out.value?.let { windows.graphics.printing.printsupport.PrintSupportSessionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6da2251u, 0x83c3u, 0x55e4u, 0xa0f85de8b062adbfuL)
    }
}

object SettingsLaunchKind {
    const val JobPrintTicket: Int = 0
    const val UserDefaultPrintTicket: Int = 1
}

object WorkflowPrintTicketValidationStatus {
    const val Resolved: Int = 0
    const val Conflicting: Int = 1
    const val Invalid: Int = 2
}

object XpsImageQuality {
    const val JpegHighCompression: Int = 0
    const val JpegMediumCompression: Int = 1
    const val JpegLowCompression: Int = 2
    const val Png: Int = 3
}

