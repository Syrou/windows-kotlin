@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.printing.printticket

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

const val PRINTTICKET_ISTREAM_APIS: UInt = 0x1u

const val S_PT_NO_CONFLICT: UInt = 0x40001u

const val S_PT_CONFLICT_RESOLVED: UInt = 0x40002u

const val E_PRINTTICKET_FORMAT: UInt = 0x80040003u

const val E_PRINTCAPABILITIES_FORMAT: UInt = 0x80040004u

const val E_DELTA_PRINTTICKET_FORMAT: UInt = 0x80040005u

const val E_PRINTDEVICECAPABILITIES_FORMAT: UInt = 0x80040006u

fun PTQuerySchemaVersionSupport(pszPrinterName: CPointer<*>?, pMaxVersion: CPointer<*>?): Int = proc(procs, 0, "prntvpt.dll", "PTQuerySchemaVersionSupport").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszPrinterName), address(pMaxVersion))

fun PTQuerySchemaVersionSupport(pszPrinterName: CValuesRef<*>?, pMaxVersion: CValuesRef<*>?): Int = memScoped { PTQuerySchemaVersionSupport(pszPrinterName?.getPointer(this), pMaxVersion?.getPointer(this)) }

fun PTOpenProvider(pszPrinterName: CPointer<*>?, dwVersion: UInt, phProvider: CPointer<*>?): Int = proc(procs, 1, "prntvpt.dll", "PTOpenProvider").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszPrinterName), dwVersion.toInt(), address(phProvider))

fun PTOpenProvider(pszPrinterName: CValuesRef<*>?, dwVersion: UInt, phProvider: CValuesRef<*>?): Int = memScoped { PTOpenProvider(pszPrinterName?.getPointer(this), dwVersion, phProvider?.getPointer(this)) }

fun PTOpenProviderEx(pszPrinterName: CPointer<*>?, dwMaxVersion: UInt, dwPrefVersion: UInt, phProvider: CPointer<*>?, pUsedVersion: CPointer<*>?): Int = proc(procs, 2, "prntvpt.dll", "PTOpenProviderEx").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pszPrinterName), dwMaxVersion.toInt(), dwPrefVersion.toInt(), address(phProvider), address(pUsedVersion))

fun PTOpenProviderEx(pszPrinterName: CValuesRef<*>?, dwMaxVersion: UInt, dwPrefVersion: UInt, phProvider: CValuesRef<*>?, pUsedVersion: CValuesRef<*>?): Int = memScoped { PTOpenProviderEx(pszPrinterName?.getPointer(this), dwMaxVersion, dwPrefVersion, phProvider?.getPointer(this), pUsedVersion?.getPointer(this)) }

fun PTCloseProvider(hProvider: CPointer<*>?): Int = proc(procs, 3, "prntvpt.dll", "PTCloseProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProvider))

fun PTCloseProvider(hProvider: CValuesRef<*>?): Int = memScoped { PTCloseProvider(hProvider?.getPointer(this)) }

fun PTReleaseMemory(pBuffer: CPointer<*>?): Int = proc(procs, 4, "prntvpt.dll", "PTReleaseMemory").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBuffer))

fun PTReleaseMemory(pBuffer: CValuesRef<*>?): Int = memScoped { PTReleaseMemory(pBuffer?.getPointer(this)) }

fun PTGetPrintCapabilities(hProvider: CPointer<*>?, pPrintTicket: CPointer<*>?, pCapabilities: CPointer<*>?, pbstrErrorMessage: CPointer<*>?): Int = proc(procs, 5, "prntvpt.dll", "PTGetPrintCapabilities").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProvider), address(pPrintTicket), address(pCapabilities), address(pbstrErrorMessage))

fun PTGetPrintCapabilities(hProvider: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?, pCapabilities: CValuesRef<*>?, pbstrErrorMessage: CValuesRef<*>?): Int = memScoped { PTGetPrintCapabilities(hProvider?.getPointer(this), pPrintTicket?.getPointer(this), pCapabilities?.getPointer(this), pbstrErrorMessage?.getPointer(this)) }

fun PTGetPrintDeviceCapabilities(hProvider: CPointer<*>?, pPrintTicket: CPointer<*>?, pDeviceCapabilities: CPointer<*>?, pbstrErrorMessage: CPointer<*>?): Int = proc(procs, 6, "prntvpt.dll", "PTGetPrintDeviceCapabilities").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hProvider), address(pPrintTicket), address(pDeviceCapabilities), address(pbstrErrorMessage))

fun PTGetPrintDeviceCapabilities(hProvider: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?, pDeviceCapabilities: CValuesRef<*>?, pbstrErrorMessage: CValuesRef<*>?): Int = memScoped { PTGetPrintDeviceCapabilities(hProvider?.getPointer(this), pPrintTicket?.getPointer(this), pDeviceCapabilities?.getPointer(this), pbstrErrorMessage?.getPointer(this)) }

fun PTGetPrintDeviceResources(hProvider: CPointer<*>?, pszLocaleName: CPointer<*>?, pPrintTicket: CPointer<*>?, pDeviceResources: CPointer<*>?, pbstrErrorMessage: CPointer<*>?): Int = proc(procs, 7, "prntvpt.dll", "PTGetPrintDeviceResources").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProvider), address(pszLocaleName), address(pPrintTicket), address(pDeviceResources), address(pbstrErrorMessage))

fun PTGetPrintDeviceResources(hProvider: CValuesRef<*>?, pszLocaleName: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?, pDeviceResources: CValuesRef<*>?, pbstrErrorMessage: CValuesRef<*>?): Int = memScoped { PTGetPrintDeviceResources(hProvider?.getPointer(this), pszLocaleName?.getPointer(this), pPrintTicket?.getPointer(this), pDeviceResources?.getPointer(this), pbstrErrorMessage?.getPointer(this)) }

fun PTMergeAndValidatePrintTicket(hProvider: CPointer<*>?, pBaseTicket: CPointer<*>?, pDeltaTicket: CPointer<*>?, scope: Int, pResultTicket: CPointer<*>?, pbstrErrorMessage: CPointer<*>?): Int = proc(procs, 8, "prntvpt.dll", "PTMergeAndValidatePrintTicket").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hProvider), address(pBaseTicket), address(pDeltaTicket), scope, address(pResultTicket), address(pbstrErrorMessage))

fun PTMergeAndValidatePrintTicket(hProvider: CValuesRef<*>?, pBaseTicket: CValuesRef<*>?, pDeltaTicket: CValuesRef<*>?, scope: Int, pResultTicket: CValuesRef<*>?, pbstrErrorMessage: CValuesRef<*>?): Int = memScoped { PTMergeAndValidatePrintTicket(hProvider?.getPointer(this), pBaseTicket?.getPointer(this), pDeltaTicket?.getPointer(this), scope, pResultTicket?.getPointer(this), pbstrErrorMessage?.getPointer(this)) }

fun PTConvertPrintTicketToDevMode(hProvider: CPointer<*>?, pPrintTicket: CPointer<*>?, baseDevmodeType: Int, scope: Int, pcbDevmode: CPointer<*>?, ppDevmode: CPointer<*>?, pbstrErrorMessage: CPointer<*>?): Int = proc(procs, 9, "prntvpt.dll", "PTConvertPrintTicketToDevMode").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hProvider), address(pPrintTicket), baseDevmodeType, scope, address(pcbDevmode), address(ppDevmode), address(pbstrErrorMessage))

fun PTConvertPrintTicketToDevMode(hProvider: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?, baseDevmodeType: Int, scope: Int, pcbDevmode: CValuesRef<*>?, ppDevmode: CValuesRef<*>?, pbstrErrorMessage: CValuesRef<*>?): Int = memScoped { PTConvertPrintTicketToDevMode(hProvider?.getPointer(this), pPrintTicket?.getPointer(this), baseDevmodeType, scope, pcbDevmode?.getPointer(this), ppDevmode?.getPointer(this), pbstrErrorMessage?.getPointer(this)) }

fun PTConvertDevModeToPrintTicket(hProvider: CPointer<*>?, cbDevmode: UInt, pDevmode: CPointer<*>?, scope: Int, pPrintTicket: CPointer<*>?): Int = proc(procs, 10, "prntvpt.dll", "PTConvertDevModeToPrintTicket").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hProvider), cbDevmode.toInt(), address(pDevmode), scope, address(pPrintTicket))

fun PTConvertDevModeToPrintTicket(hProvider: CValuesRef<*>?, cbDevmode: UInt, pDevmode: CValuesRef<*>?, scope: Int, pPrintTicket: CValuesRef<*>?): Int = memScoped { PTConvertDevModeToPrintTicket(hProvider?.getPointer(this), cbDevmode, pDevmode?.getPointer(this), scope, pPrintTicket?.getPointer(this)) }

typealias EDefaultDevmodeType = Int

const val kUserDefaultDevmode: Int = 0

const val kPrinterDefaultDevmode: Int = 1

typealias EPrintTicketScope = Int

const val kPTPageScope: Int = 0

const val kPTDocumentScope: Int = 1

const val kPTJobScope: Int = 2

typealias HPTPROVIDER = COpaquePointer?

