@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.printing

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPrintDocumentPageSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintDocumentPageSource_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrintDocumentPageSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPreviewPageCollection(docPackageTarget: CPointer<*>?, docPageCollection: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPageSource_3(ptr, docPackageTarget, docPageCollection))
    fun GetPreviewPageCollection(docPackageTarget: CValuesRef<*>?, docPageCollection: CValuesRef<*>?): Int = memScoped { GetPreviewPageCollection(docPackageTarget?.getPointer(this), docPageCollection?.getPointer(this)) }
    fun MakeDocument(printTaskOptions: CPointer<*>?, docPackageTarget: CPointer<*>?): Int = checkHresult(abiIPrintDocumentPageSource_4(ptr, printTaskOptions, docPackageTarget))
    fun MakeDocument(printTaskOptions: CValuesRef<*>?, docPackageTarget: CValuesRef<*>?): Int = memScoped { MakeDocument(printTaskOptions?.getPointer(this), docPackageTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa96bb1dbu, 0x172eu, 0x4667u, 0x82b5ad97a252318fuL)
    }
}

interface IPrintDocumentPageSourceImpl {
    fun GetPreviewPageCollection(docPackageTarget: COpaquePointer?, docPageCollection: COpaquePointer?): Int
    fun MakeDocument(printTaskOptions: COpaquePointer?, docPackageTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa96bb1dbu, 0x172eu, 0x4667u, 0x82b5ad97a252318fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa96bb1dbu, 0x172eu, 0x4667u, 0x82b5ad97a252318fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPageSourceImpl).GetPreviewPageCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDocumentPageSourceImpl).MakeDocument(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintManagerInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintManagerInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, printManager: CPointer<*>?): Int = checkHresult(abiIPrintManagerInterop_6(ptr, appWindow, riid, printManager))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, printManager: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), printManager?.getPointer(this)) }
    fun ShowPrintUIForWindowAsync(appWindow: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIPrintManagerInterop_7(ptr, appWindow, riid, asyncOperation))
    fun ShowPrintUIForWindowAsync(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { ShowPrintUIForWindowAsync(appWindow?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5435a42u, 0x8d43u, 0x4e7bu, 0xa68aef311e392087uL)
    }
}

interface IPrintManagerInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, printManager: COpaquePointer?): Int
    fun ShowPrintUIForWindowAsync(appWindow: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5435a42u, 0x8d43u, 0x4e7bu, 0xa68aef311e392087uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5435a42u, 0x8d43u, 0x4e7bu, 0xa68aef311e392087uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintManagerInteropImpl).GetForWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintManagerInteropImpl).ShowPrintUIForWindowAsync(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintPreviewPageCollection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrintPreviewPageCollection_4(self: COpaquePointer?, a0: UInt, a1: Float, a2: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

open class IPrintPreviewPageCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Paginate(currentJobPage: UInt, printTaskOptions: CPointer<*>?): Int = checkHresult(abiIPrintPreviewPageCollection_3(ptr, currentJobPage, printTaskOptions))
    fun Paginate(currentJobPage: UInt, printTaskOptions: CValuesRef<*>?): Int = memScoped { Paginate(currentJobPage, printTaskOptions?.getPointer(this)) }
    fun MakePage(desiredJobPage: UInt, width: Float, height: Float): Int = checkHresult(abiIPrintPreviewPageCollection_4(ptr, desiredJobPage, width, height))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb31cc62u, 0xd7ecu, 0x4747u, 0x9d6ef2537d870f2buL)
    }
}

interface IPrintPreviewPageCollectionImpl {
    fun Paginate(currentJobPage: UInt, printTaskOptions: COpaquePointer?): Int
    fun MakePage(desiredJobPage: UInt, width: Float, height: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb31cc62u, 0xd7ecu, 0x4747u, 0x9d6ef2537d870f2buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb31cc62u, 0xd7ecu, 0x4747u, 0x9d6ef2537d870f2buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintPreviewPageCollectionImpl).Paginate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: Float -> implemented(self) { (it as IPrintPreviewPageCollectionImpl).MakePage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintWorkflowConfigurationNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowConfigurationNative_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowConfigurationNative_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintWorkflowConfigurationNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_PrinterQueue(value0: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowConfigurationNative_3(ptr, value0))
    fun get_PrinterQueue(value0: CValuesRef<*>?): Int = memScoped { get_PrinterQueue(value0?.getPointer(this)) }
    fun get_DriverProperties(value0: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowConfigurationNative_4(ptr, value0))
    fun get_DriverProperties(value0: CValuesRef<*>?): Int = memScoped { get_DriverProperties(value0?.getPointer(this)) }
    fun get_UserProperties(value0: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowConfigurationNative_5(ptr, value0))
    fun get_UserProperties(value0: CValuesRef<*>?): Int = memScoped { get_UserProperties(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc056be0au, 0x9ee2u, 0x450au, 0x9823964f0006f2bbuL)
    }
}

interface IPrintWorkflowConfigurationNativeImpl {
    fun get_PrinterQueue(value0: COpaquePointer?): Int
    fun get_DriverProperties(value0: COpaquePointer?): Int
    fun get_UserProperties(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc056be0au, 0x9ee2u, 0x450au, 0x9823964f0006f2bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc056be0au, 0x9ee2u, 0x450au, 0x9823964f0006f2bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowConfigurationNativeImpl).get_PrinterQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowConfigurationNativeImpl).get_DriverProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowConfigurationNativeImpl).get_UserProperties(a0) } },
            ))
        }
    }
}

private fun abiIPrintWorkflowObjectModelSourceFileContentNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowObjectModelSourceFileContentNative_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintWorkflowObjectModelSourceFileContentNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartXpsOMGeneration(receiver: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowObjectModelSourceFileContentNative_3(ptr, receiver))
    fun StartXpsOMGeneration(receiver: CValuesRef<*>?): Int = memScoped { StartXpsOMGeneration(receiver?.getPointer(this)) }
    fun get_ObjectFactory(value0: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowObjectModelSourceFileContentNative_4(ptr, value0))
    fun get_ObjectFactory(value0: CValuesRef<*>?): Int = memScoped { get_ObjectFactory(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68c9e477u, 0x993eu, 0x4052u, 0x8ac6454eff58db9duL)
    }
}

interface IPrintWorkflowObjectModelSourceFileContentNativeImpl {
    fun StartXpsOMGeneration(receiver: COpaquePointer?): Int
    fun get_ObjectFactory(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68c9e477u, 0x993eu, 0x4052u, 0x8ac6454eff58db9duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68c9e477u, 0x993eu, 0x4052u, 0x8ac6454eff58db9duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowObjectModelSourceFileContentNativeImpl).StartXpsOMGeneration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowObjectModelSourceFileContentNativeImpl).get_ObjectFactory(a0) } },
            ))
        }
    }
}

private fun abiIPrintWorkflowXpsObjectModelTargetPackageNative_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintWorkflowXpsObjectModelTargetPackageNative(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_DocumentPackageTarget(value0: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowXpsObjectModelTargetPackageNative_3(ptr, value0))
    fun get_DocumentPackageTarget(value0: CValuesRef<*>?): Int = memScoped { get_DocumentPackageTarget(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d96bc74u, 0x9b54u, 0x4ca1u, 0xad3a979c3d44ddacuL)
    }
}

interface IPrintWorkflowXpsObjectModelTargetPackageNativeImpl {
    fun get_DocumentPackageTarget(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d96bc74u, 0x9b54u, 0x4ca1u, 0xad3a979c3d44ddacuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d96bc74u, 0x9b54u, 0x4ca1u, 0xad3a979c3d44ddacuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsObjectModelTargetPackageNativeImpl).get_DocumentPackageTarget(a0) } },
            ))
        }
    }
}

private fun abiIPrintWorkflowXpsReceiver_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowXpsReceiver_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintWorkflowXpsReceiver_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPrintWorkflowXpsReceiver_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIPrintWorkflowXpsReceiver_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintWorkflowXpsReceiver(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDocumentSequencePrintTicket(documentSequencePrintTicket: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowXpsReceiver_3(ptr, documentSequencePrintTicket))
    fun SetDocumentSequencePrintTicket(documentSequencePrintTicket: CValuesRef<*>?): Int = memScoped { SetDocumentSequencePrintTicket(documentSequencePrintTicket?.getPointer(this)) }
    fun SetDocumentSequenceUri(documentSequenceUri: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowXpsReceiver_4(ptr, documentSequenceUri))
    fun SetDocumentSequenceUri(documentSequenceUri: CValuesRef<*>?): Int = memScoped { SetDocumentSequenceUri(documentSequenceUri?.getPointer(this)) }
    fun AddDocumentData(documentId: UInt, documentPrintTicket: CPointer<*>?, documentUri: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowXpsReceiver_5(ptr, documentId, documentPrintTicket, documentUri))
    fun AddDocumentData(documentId: UInt, documentPrintTicket: CValuesRef<*>?, documentUri: CValuesRef<*>?): Int = memScoped { AddDocumentData(documentId, documentPrintTicket?.getPointer(this), documentUri?.getPointer(this)) }
    fun AddPage(documentId: UInt, pageId: UInt, pageReference: CPointer<*>?, pageUri: CPointer<*>?): Int = checkHresult(abiIPrintWorkflowXpsReceiver_6(ptr, documentId, pageId, pageReference, pageUri))
    fun AddPage(documentId: UInt, pageId: UInt, pageReference: CValuesRef<*>?, pageUri: CValuesRef<*>?): Int = memScoped { AddPage(documentId, pageId, pageReference?.getPointer(this), pageUri?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIPrintWorkflowXpsReceiver_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4097374u, 0x77b8u, 0x47f6u, 0x8167aae29d4cf84buL)
    }
}

interface IPrintWorkflowXpsReceiverImpl {
    fun SetDocumentSequencePrintTicket(documentSequencePrintTicket: COpaquePointer?): Int
    fun SetDocumentSequenceUri(documentSequenceUri: COpaquePointer?): Int
    fun AddDocumentData(documentId: UInt, documentPrintTicket: COpaquePointer?, documentUri: COpaquePointer?): Int
    fun AddPage(documentId: UInt, pageId: UInt, pageReference: COpaquePointer?, pageUri: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4097374u, 0x77b8u, 0x47f6u, 0x8167aae29d4cf84buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4097374u, 0x77b8u, 0x47f6u, 0x8167aae29d4cf84buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiverImpl).SetDocumentSequencePrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiverImpl).SetDocumentSequenceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiverImpl).AddDocumentData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiverImpl).AddPage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiverImpl).Close() } },
            ))
        }
    }
}

private fun abiIPrintWorkflowXpsReceiver2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPrintWorkflowXpsReceiver2(ptr: COpaquePointer) : IPrintWorkflowXpsReceiver(ptr) {
    fun Failed(XpsError: Int): Int = checkHresult(abiIPrintWorkflowXpsReceiver2_8(ptr, XpsError))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23bcc0cu, 0xdfabu, 0x4a61u, 0xb074490c6995580duL)
    }
}

interface IPrintWorkflowXpsReceiver2Impl : IPrintWorkflowXpsReceiverImpl {
    fun Failed(XpsError: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23bcc0cu, 0xdfabu, 0x4a61u, 0xb074490c6995580duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23bcc0cu, 0xdfabu, 0x4a61u, 0xb074490c6995580duL), guidOf(0x4097374u, 0x77b8u, 0x47f6u, 0x8167aae29d4cf84buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).SetDocumentSequencePrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).SetDocumentSequenceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).AddDocumentData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).AddPage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrintWorkflowXpsReceiver2Impl).Failed(a0) } },
            ))
        }
    }
}

private fun abiIPrinting3DManagerInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrinting3DManagerInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrinting3DManagerInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetForWindow(appWindow: CPointer<*>?, riid: CPointer<*>?, printManager: CPointer<*>?): Int = checkHresult(abiIPrinting3DManagerInterop_6(ptr, appWindow, riid, printManager))
    fun GetForWindow(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, printManager: CValuesRef<*>?): Int = memScoped { GetForWindow(appWindow?.getPointer(this), riid?.getPointer(this), printManager?.getPointer(this)) }
    fun ShowPrintUIForWindowAsync(appWindow: CPointer<*>?, riid: CPointer<*>?, asyncOperation: CPointer<*>?): Int = checkHresult(abiIPrinting3DManagerInterop_7(ptr, appWindow, riid, asyncOperation))
    fun ShowPrintUIForWindowAsync(appWindow: CValuesRef<*>?, riid: CValuesRef<*>?, asyncOperation: CValuesRef<*>?): Int = memScoped { ShowPrintUIForWindowAsync(appWindow?.getPointer(this), riid?.getPointer(this), asyncOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ca31010u, 0x1484u, 0x4587u, 0xb26bdddf9f9caecduL)
    }
}

interface IPrinting3DManagerInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetForWindow(appWindow: COpaquePointer?, riid: COpaquePointer?, printManager: COpaquePointer?): Int
    fun ShowPrintUIForWindowAsync(appWindow: COpaquePointer?, riid: COpaquePointer?, asyncOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ca31010u, 0x1484u, 0x4587u, 0xb26bdddf9f9caecduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ca31010u, 0x1484u, 0x4587u, 0xb26bdddf9f9caecduL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinting3DManagerInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinting3DManagerInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinting3DManagerInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrinting3DManagerInteropImpl).GetForWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrinting3DManagerInteropImpl).ShowPrintUIForWindowAsync(a0, a1, a2) } },
            ))
        }
    }
}

