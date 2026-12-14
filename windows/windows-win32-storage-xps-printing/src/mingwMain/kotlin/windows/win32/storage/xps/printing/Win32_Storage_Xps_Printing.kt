@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.xps.printing

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

val ID_DOCUMENTPACKAGETARGET_MSXPS: CValue<GUID> get() = guidOf(0x9cae40a8u, 0xded1u, 0x41c9u, 0xa9fdd735ef33aedauL)

val ID_DOCUMENTPACKAGETARGET_OPENXPS: CValue<GUID> get() = guidOf(0x56bb72u, 0x8c9cu, 0x4612u, 0xbd0f93012a87099duL)

val ID_DOCUMENTPACKAGETARGET_OPENXPS_WITH_3D: CValue<GUID> get() = guidOf(0x63dbd720u, 0x8b14u, 0x4577u, 0xb0747bb11b596d28uL)

fun StartXpsPrintJob(printerName: CPointer<*>?, jobName: CPointer<*>?, outputFileName: CPointer<*>?, progressEvent: CPointer<*>?, completionEvent: CPointer<*>?, printablePagesOn: CPointer<*>?, printablePagesOnCount: UInt, xpsPrintJob: CPointer<*>?, documentStream: CPointer<*>?, printTicketStream: CPointer<*>?): Int = proc(procs, 0, "XPSPRINT.dll", "StartXpsPrintJob").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(printerName), address(jobName), address(outputFileName), address(progressEvent), address(completionEvent), address(printablePagesOn), printablePagesOnCount.toInt(), address(xpsPrintJob), address(documentStream), address(printTicketStream))

fun StartXpsPrintJob(printerName: CValuesRef<*>?, jobName: CValuesRef<*>?, outputFileName: CValuesRef<*>?, progressEvent: CValuesRef<*>?, completionEvent: CValuesRef<*>?, printablePagesOn: CValuesRef<*>?, printablePagesOnCount: UInt, xpsPrintJob: CValuesRef<*>?, documentStream: CValuesRef<*>?, printTicketStream: CValuesRef<*>?): Int = memScoped { StartXpsPrintJob(printerName?.getPointer(this), jobName?.getPointer(this), outputFileName?.getPointer(this), progressEvent?.getPointer(this), completionEvent?.getPointer(this), printablePagesOn?.getPointer(this), printablePagesOnCount, xpsPrintJob?.getPointer(this), documentStream?.getPointer(this), printTicketStream?.getPointer(this)) }

fun StartXpsPrintJob1(printerName: CPointer<*>?, jobName: CPointer<*>?, outputFileName: CPointer<*>?, progressEvent: CPointer<*>?, completionEvent: CPointer<*>?, xpsPrintJob: CPointer<*>?, printContentReceiver: CPointer<*>?): Int = proc(procs, 1, "XPSPRINT.dll", "StartXpsPrintJob1").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(printerName), address(jobName), address(outputFileName), address(progressEvent), address(completionEvent), address(xpsPrintJob), address(printContentReceiver))

fun StartXpsPrintJob1(printerName: CValuesRef<*>?, jobName: CValuesRef<*>?, outputFileName: CValuesRef<*>?, progressEvent: CValuesRef<*>?, completionEvent: CValuesRef<*>?, xpsPrintJob: CValuesRef<*>?, printContentReceiver: CValuesRef<*>?): Int = memScoped { StartXpsPrintJob1(printerName?.getPointer(this), jobName?.getPointer(this), outputFileName?.getPointer(this), progressEvent?.getPointer(this), completionEvent?.getPointer(this), xpsPrintJob?.getPointer(this), printContentReceiver?.getPointer(this)) }

private fun abiIPrintDocumentPackageStatusEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintDocumentPackageStatusEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun PackageStatusUpdated(packageStatus: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageStatusEvent_7(ptr, packageStatus))
    fun PackageStatusUpdated(packageStatus: CValuesRef<*>?): Int = memScoped { PackageStatusUpdated(packageStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed90c8adu, 0x5c34u, 0x4d05u, 0xa1ec0e8a9b3ad7afuL)
    }
}

interface IPrintDocumentPackageStatusEventImpl : windows.win32.system.com.IDispatchImpl {
    fun PackageStatusUpdated(packageStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed90c8adu, 0x5c34u, 0x4d05u, 0xa1ec0e8a9b3ad7afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed90c8adu, 0x5c34u, 0x4d05u, 0xa1ec0e8a9b3ad7afuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageStatusEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageStatusEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageStatusEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageStatusEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageStatusEventImpl).PackageStatusUpdated(a0) } },
            ))
        }
    }
}

private fun abiIPrintDocumentPackageTarget_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintDocumentPackageTarget_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintDocumentPackageTarget_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintDocumentPackageTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPackageTargetTypes(targetCount: CPointer<*>?, targetTypes: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageTarget_3(ptr, targetCount, targetTypes))
    fun GetPackageTargetTypes(targetCount: CValuesRef<*>?, targetTypes: CValuesRef<*>?): Int = memScoped { GetPackageTargetTypes(targetCount?.getPointer(this), targetTypes?.getPointer(this)) }
    fun GetPackageTarget(guidTargetType: CPointer<*>?, riid: CPointer<*>?, ppvTarget: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageTarget_4(ptr, guidTargetType, riid, ppvTarget))
    fun GetPackageTarget(guidTargetType: CValuesRef<*>?, riid: CValuesRef<*>?, ppvTarget: CValuesRef<*>?): Int = memScoped { GetPackageTarget(guidTargetType?.getPointer(this), riid?.getPointer(this), ppvTarget?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPrintDocumentPackageTarget_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b8efec4u, 0x3019u, 0x4c27u, 0x964e367202156906uL)
    }
}

interface IPrintDocumentPackageTargetImpl {
    fun GetPackageTargetTypes(targetCount: COpaquePointer?, targetTypes: COpaquePointer?): Int
    fun GetPackageTarget(guidTargetType: COpaquePointer?, riid: COpaquePointer?, ppvTarget: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b8efec4u, 0x3019u, 0x4c27u, 0x964e367202156906uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b8efec4u, 0x3019u, 0x4c27u, 0x964e367202156906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTargetImpl).GetPackageTargetTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTargetImpl).GetPackageTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTargetImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPrintDocumentPackageTarget2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintDocumentPackageTarget2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrintDocumentPackageTarget2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIsTargetIppPrinter(isIppPrinter: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageTarget2_3(ptr, isIppPrinter))
    fun GetIsTargetIppPrinter(isIppPrinter: CValuesRef<*>?): Int = memScoped { GetIsTargetIppPrinter(isIppPrinter?.getPointer(this)) }
    fun GetTargetIppPrintDevice(riid: CPointer<*>?, ppvTarget: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageTarget2_4(ptr, riid, ppvTarget))
    fun GetTargetIppPrintDevice(riid: CValuesRef<*>?, ppvTarget: CValuesRef<*>?): Int = memScoped { GetTargetIppPrintDevice(riid?.getPointer(this), ppvTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc560298au, 0x535cu, 0x48f9u, 0x866a632540660cb4uL)
    }
}

interface IPrintDocumentPackageTarget2Impl {
    fun GetIsTargetIppPrinter(isIppPrinter: COpaquePointer?): Int
    fun GetTargetIppPrintDevice(riid: COpaquePointer?, ppvTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc560298au, 0x535cu, 0x48f9u, 0x866a632540660cb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc560298au, 0x535cu, 0x48f9u, 0x866a632540660cb4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTarget2Impl).GetIsTargetIppPrinter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTarget2Impl).GetTargetIppPrintDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintDocumentPackageTargetFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IPrintDocumentPackageTargetFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateDocumentPackageTargetForPrintJob(printerName: CPointer<*>?, jobName: CPointer<*>?, jobOutputStream: CPointer<*>?, jobPrintTicketStream: CPointer<*>?, docPackageTarget: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPackageTargetFactory_3(ptr, printerName, jobName, jobOutputStream, jobPrintTicketStream, docPackageTarget))
    fun CreateDocumentPackageTargetForPrintJob(printerName: CValuesRef<*>?, jobName: CValuesRef<*>?, jobOutputStream: CValuesRef<*>?, jobPrintTicketStream: CValuesRef<*>?, docPackageTarget: CValuesRef<*>?): Int = memScoped { CreateDocumentPackageTargetForPrintJob(printerName?.getPointer(this), jobName?.getPointer(this), jobOutputStream?.getPointer(this), jobPrintTicketStream?.getPointer(this), docPackageTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2959bf7u, 0xb31bu, 0x4a3du, 0x9600712eb1335ba4uL)
    }
}

interface IPrintDocumentPackageTargetFactoryImpl {
    fun CreateDocumentPackageTargetForPrintJob(printerName: COpaquePointer?, jobName: COpaquePointer?, jobOutputStream: COpaquePointer?, jobPrintTicketStream: COpaquePointer?, docPackageTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2959bf7u, 0xb31bu, 0x4a3du, 0x9600712eb1335ba4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2959bf7u, 0xb31bu, 0x4a3du, 0x9600712eb1335ba4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPackageTargetFactoryImpl).CreateDocumentPackageTargetForPrintJob(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIXpsPrintJob_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsPrintJob_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsPrintJob(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancel(): Int = checkHresult(abiIXpsPrintJob_3(ptr))
    fun GetJobStatus(jobStatus: CPointer<*>?): Int = checkHresult(abiIXpsPrintJob_4(ptr, jobStatus))
    fun GetJobStatus(jobStatus: CValuesRef<*>?): Int = memScoped { GetJobStatus(jobStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ab89b06u, 0x8194u, 0x425fu, 0xab3bd7a96e350161uL)
    }
}

interface IXpsPrintJobImpl {
    fun Cancel(): Int
    fun GetJobStatus(jobStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ab89b06u, 0x8194u, 0x425fu, 0xab3bd7a96e350161uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ab89b06u, 0x8194u, 0x425fu, 0xab3bd7a96e350161uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsPrintJobImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsPrintJobImpl).GetJobStatus(a0) } },
            ))
        }
    }
}

private fun abiIXpsPrintJobStream_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXpsPrintJobStream(ptr: COpaquePointer) : windows.win32.system.com.ISequentialStream(ptr) {
    fun Close(): Int = checkHresult(abiIXpsPrintJobStream_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a77dc5fu, 0x45d6u, 0x4dffu, 0x9307d8cb846347cauL)
    }
}

interface IXpsPrintJobStreamImpl : windows.win32.system.com.ISequentialStreamImpl {
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a77dc5fu, 0x45d6u, 0x4dffu, 0x9307d8cb846347cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a77dc5fu, 0x45d6u, 0x4dffu, 0x9307d8cb846347cauL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXpsPrintJobStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXpsPrintJobStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsPrintJobStreamImpl).Close() } },
            ))
        }
    }
}

typealias PrintDocumentPackageCompletion = Int

const val PrintDocumentPackageCompletion_InProgress: Int = 0

const val PrintDocumentPackageCompletion_Completed: Int = 1

const val PrintDocumentPackageCompletion_Canceled: Int = 2

const val PrintDocumentPackageCompletion_Failed: Int = 3

class PrintDocumentPackageStatus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CurrentDocument: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var CurrentPage: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var CurrentPageTotal: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Completion: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PackageStatus: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

val PrintDocumentPackageTarget: CValue<GUID> get() = guidOf(0x4842669eu, 0x9947u, 0x46eau, 0x8ba2d8cce432c2cauL)

val PrintDocumentPackageTargetFactory: CValue<GUID> get() = guidOf(0x348ef17du, 0x6c81u, 0x4982u, 0x92b4ee188a43867auL)

typealias XPS_JOB_COMPLETION = Int

const val XPS_JOB_IN_PROGRESS: Int = 0

const val XPS_JOB_COMPLETED: Int = 1

const val XPS_JOB_CANCELLED: Int = 2

const val XPS_JOB_FAILED: Int = 3

class XPS_JOB_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var jobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var currentDocument: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var currentPage: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var currentPageTotal: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var completion: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var jobStatus: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

