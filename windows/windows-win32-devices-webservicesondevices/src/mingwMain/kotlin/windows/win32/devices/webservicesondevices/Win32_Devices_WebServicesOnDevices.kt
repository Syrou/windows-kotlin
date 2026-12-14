@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.webservicesondevices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(32)

const val WSD_DEFAULT_HOSTING_ADDRESS: String = "http://*:5357/"

const val WSD_DEFAULT_SECURE_HOSTING_ADDRESS: String = "https://*:5358/"

const val WSD_DEFAULT_EVENTING_ADDRESS: String = "http://*:5357/"

const val WSDAPI_OPTION_MAX_INBOUND_MESSAGE_SIZE: UInt = 0x1u

const val WSDAPI_OPTION_TRACE_XML_TO_DEBUGGER: UInt = 0x2u

const val WSDAPI_OPTION_TRACE_XML_TO_FILE: UInt = 0x3u

const val WSDAPI_SSL_CERT_APPLY_DEFAULT_CHECKS: UInt = 0x0u

const val WSDAPI_SSL_CERT_IGNORE_REVOCATION: UInt = 0x1u

const val WSDAPI_SSL_CERT_IGNORE_EXPIRY: UInt = 0x2u

const val WSDAPI_SSL_CERT_IGNORE_WRONG_USAGE: UInt = 0x4u

const val WSDAPI_SSL_CERT_IGNORE_UNKNOWN_CA: UInt = 0x8u

const val WSDAPI_SSL_CERT_IGNORE_INVALID_CN: UInt = 0x10u

const val WSDAPI_COMPACTSIG_ACCEPT_ALL_MESSAGES: UInt = 0x1u

const val WSD_SECURITY_HTTP_AUTH_SCHEME_NEGOTIATE: UInt = 0x1u

const val WSD_SECURITY_HTTP_AUTH_SCHEME_NTLM: UInt = 0x2u

const val WSDAPI_ADDRESSFAMILY_IPV4: UInt = 0x1u

const val WSDAPI_ADDRESSFAMILY_IPV6: UInt = 0x2u

fun WSDCreateUdpMessageParameters(ppTxParams: CPointer<*>?): Int = proc(procs, 0, "wsdapi.dll", "WSDCreateUdpMessageParameters").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppTxParams))

fun WSDCreateUdpMessageParameters(ppTxParams: CValuesRef<*>?): Int = memScoped { WSDCreateUdpMessageParameters(ppTxParams?.getPointer(this)) }

fun WSDCreateUdpAddress(ppAddress: CPointer<*>?): Int = proc(procs, 1, "wsdapi.dll", "WSDCreateUdpAddress").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppAddress))

fun WSDCreateUdpAddress(ppAddress: CValuesRef<*>?): Int = memScoped { WSDCreateUdpAddress(ppAddress?.getPointer(this)) }

fun WSDCreateHttpMessageParameters(ppTxParams: CPointer<*>?): Int = proc(procs, 2, "wsdapi.dll", "WSDCreateHttpMessageParameters").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppTxParams))

fun WSDCreateHttpMessageParameters(ppTxParams: CValuesRef<*>?): Int = memScoped { WSDCreateHttpMessageParameters(ppTxParams?.getPointer(this)) }

fun WSDCreateHttpAddress(ppAddress: CPointer<*>?): Int = proc(procs, 3, "wsdapi.dll", "WSDCreateHttpAddress").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppAddress))

fun WSDCreateHttpAddress(ppAddress: CValuesRef<*>?): Int = memScoped { WSDCreateHttpAddress(ppAddress?.getPointer(this)) }

fun WSDCreateOutboundAttachment(ppAttachment: CPointer<*>?): Int = proc(procs, 4, "wsdapi.dll", "WSDCreateOutboundAttachment").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppAttachment))

fun WSDCreateOutboundAttachment(ppAttachment: CValuesRef<*>?): Int = memScoped { WSDCreateOutboundAttachment(ppAttachment?.getPointer(this)) }

fun WSDXMLGetNameFromBuiltinNamespace(pszNamespace: CPointer<*>?, pszName: CPointer<*>?, ppName: CPointer<*>?): Int = proc(procs, 5, "wsdapi.dll", "WSDXMLGetNameFromBuiltinNamespace").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszNamespace), address(pszName), address(ppName))

fun WSDXMLGetNameFromBuiltinNamespace(pszNamespace: CValuesRef<*>?, pszName: CValuesRef<*>?, ppName: CValuesRef<*>?): Int = memScoped { WSDXMLGetNameFromBuiltinNamespace(pszNamespace?.getPointer(this), pszName?.getPointer(this), ppName?.getPointer(this)) }

fun WSDXMLCreateContext(ppContext: CPointer<*>?): Int = proc(procs, 6, "wsdapi.dll", "WSDXMLCreateContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppContext))

fun WSDXMLCreateContext(ppContext: CValuesRef<*>?): Int = memScoped { WSDXMLCreateContext(ppContext?.getPointer(this)) }

fun WSDCreateDiscoveryProvider(pContext: CPointer<*>?, ppProvider: CPointer<*>?): Int = proc(procs, 7, "wsdapi.dll", "WSDCreateDiscoveryProvider").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pContext), address(ppProvider))

fun WSDCreateDiscoveryProvider(pContext: CValuesRef<*>?, ppProvider: CValuesRef<*>?): Int = memScoped { WSDCreateDiscoveryProvider(pContext?.getPointer(this), ppProvider?.getPointer(this)) }

fun WSDCreateDiscoveryProvider2(pContext: CPointer<*>?, pConfigParams: CPointer<*>?, dwConfigParamCount: UInt, ppProvider: CPointer<*>?): Int = proc(procs, 8, "wsdapi.dll", "WSDCreateDiscoveryProvider2").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pContext), address(pConfigParams), dwConfigParamCount.toInt(), address(ppProvider))

fun WSDCreateDiscoveryProvider2(pContext: CValuesRef<*>?, pConfigParams: CValuesRef<*>?, dwConfigParamCount: UInt, ppProvider: CValuesRef<*>?): Int = memScoped { WSDCreateDiscoveryProvider2(pContext?.getPointer(this), pConfigParams?.getPointer(this), dwConfigParamCount, ppProvider?.getPointer(this)) }

fun WSDCreateDiscoveryPublisher(pContext: CPointer<*>?, ppPublisher: CPointer<*>?): Int = proc(procs, 9, "wsdapi.dll", "WSDCreateDiscoveryPublisher").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pContext), address(ppPublisher))

fun WSDCreateDiscoveryPublisher(pContext: CValuesRef<*>?, ppPublisher: CValuesRef<*>?): Int = memScoped { WSDCreateDiscoveryPublisher(pContext?.getPointer(this), ppPublisher?.getPointer(this)) }

fun WSDCreateDiscoveryPublisher2(pContext: CPointer<*>?, pConfigParams: CPointer<*>?, dwConfigParamCount: UInt, ppPublisher: CPointer<*>?): Int = proc(procs, 10, "wsdapi.dll", "WSDCreateDiscoveryPublisher2").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pContext), address(pConfigParams), dwConfigParamCount.toInt(), address(ppPublisher))

fun WSDCreateDiscoveryPublisher2(pContext: CValuesRef<*>?, pConfigParams: CValuesRef<*>?, dwConfigParamCount: UInt, ppPublisher: CValuesRef<*>?): Int = memScoped { WSDCreateDiscoveryPublisher2(pContext?.getPointer(this), pConfigParams?.getPointer(this), dwConfigParamCount, ppPublisher?.getPointer(this)) }

fun WSDCreateDeviceProxy(pszDeviceId: CPointer<*>?, pszLocalId: CPointer<*>?, pContext: CPointer<*>?, ppDeviceProxy: CPointer<*>?): Int = proc(procs, 11, "wsdapi.dll", "WSDCreateDeviceProxy").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszDeviceId), address(pszLocalId), address(pContext), address(ppDeviceProxy))

fun WSDCreateDeviceProxy(pszDeviceId: CValuesRef<*>?, pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppDeviceProxy: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceProxy(pszDeviceId?.getPointer(this), pszLocalId?.getPointer(this), pContext?.getPointer(this), ppDeviceProxy?.getPointer(this)) }

fun WSDCreateDeviceProxyAdvanced(pszDeviceId: CPointer<*>?, pDeviceAddress: CPointer<*>?, pszLocalId: CPointer<*>?, pContext: CPointer<*>?, ppDeviceProxy: CPointer<*>?): Int = proc(procs, 12, "wsdapi.dll", "WSDCreateDeviceProxyAdvanced").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pszDeviceId), address(pDeviceAddress), address(pszLocalId), address(pContext), address(ppDeviceProxy))

fun WSDCreateDeviceProxyAdvanced(pszDeviceId: CValuesRef<*>?, pDeviceAddress: CValuesRef<*>?, pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppDeviceProxy: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceProxyAdvanced(pszDeviceId?.getPointer(this), pDeviceAddress?.getPointer(this), pszLocalId?.getPointer(this), pContext?.getPointer(this), ppDeviceProxy?.getPointer(this)) }

fun WSDCreateDeviceProxy2(pszDeviceId: CPointer<*>?, pszLocalId: CPointer<*>?, pContext: CPointer<*>?, pConfigParams: CPointer<*>?, dwConfigParamCount: UInt, ppDeviceProxy: CPointer<*>?): Int = proc(procs, 13, "wsdapi.dll", "WSDCreateDeviceProxy2").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszDeviceId), address(pszLocalId), address(pContext), address(pConfigParams), dwConfigParamCount.toInt(), address(ppDeviceProxy))

fun WSDCreateDeviceProxy2(pszDeviceId: CValuesRef<*>?, pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, pConfigParams: CValuesRef<*>?, dwConfigParamCount: UInt, ppDeviceProxy: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceProxy2(pszDeviceId?.getPointer(this), pszLocalId?.getPointer(this), pContext?.getPointer(this), pConfigParams?.getPointer(this), dwConfigParamCount, ppDeviceProxy?.getPointer(this)) }

fun WSDCreateDeviceHost(pszLocalId: CPointer<*>?, pContext: CPointer<*>?, ppDeviceHost: CPointer<*>?): Int = proc(procs, 14, "wsdapi.dll", "WSDCreateDeviceHost").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszLocalId), address(pContext), address(ppDeviceHost))

fun WSDCreateDeviceHost(pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppDeviceHost: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceHost(pszLocalId?.getPointer(this), pContext?.getPointer(this), ppDeviceHost?.getPointer(this)) }

fun WSDCreateDeviceHostAdvanced(pszLocalId: CPointer<*>?, pContext: CPointer<*>?, ppHostAddresses: CPointer<*>?, dwHostAddressCount: UInt, ppDeviceHost: CPointer<*>?): Int = proc(procs, 15, "wsdapi.dll", "WSDCreateDeviceHostAdvanced").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pszLocalId), address(pContext), address(ppHostAddresses), dwHostAddressCount.toInt(), address(ppDeviceHost))

fun WSDCreateDeviceHostAdvanced(pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppHostAddresses: CValuesRef<*>?, dwHostAddressCount: UInt, ppDeviceHost: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceHostAdvanced(pszLocalId?.getPointer(this), pContext?.getPointer(this), ppHostAddresses?.getPointer(this), dwHostAddressCount, ppDeviceHost?.getPointer(this)) }

fun WSDCreateDeviceHost2(pszLocalId: CPointer<*>?, pContext: CPointer<*>?, pConfigParams: CPointer<*>?, dwConfigParamCount: UInt, ppDeviceHost: CPointer<*>?): Int = proc(procs, 16, "wsdapi.dll", "WSDCreateDeviceHost2").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pszLocalId), address(pContext), address(pConfigParams), dwConfigParamCount.toInt(), address(ppDeviceHost))

fun WSDCreateDeviceHost2(pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, pConfigParams: CValuesRef<*>?, dwConfigParamCount: UInt, ppDeviceHost: CValuesRef<*>?): Int = memScoped { WSDCreateDeviceHost2(pszLocalId?.getPointer(this), pContext?.getPointer(this), pConfigParams?.getPointer(this), dwConfigParamCount, ppDeviceHost?.getPointer(this)) }

fun WSDSetConfigurationOption(dwOption: UInt, pVoid: CPointer<*>?, cbInBuffer: UInt): Int = proc(procs, 17, "wsdapi.dll", "WSDSetConfigurationOption").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwOption.toInt(), address(pVoid), cbInBuffer.toInt())

fun WSDSetConfigurationOption(dwOption: UInt, pVoid: CValuesRef<*>?, cbInBuffer: UInt): Int = memScoped { WSDSetConfigurationOption(dwOption, pVoid?.getPointer(this), cbInBuffer) }

fun WSDGetConfigurationOption(dwOption: UInt, pVoid: CPointer<*>?, cbOutBuffer: UInt): Int = proc(procs, 18, "wsdapi.dll", "WSDGetConfigurationOption").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwOption.toInt(), address(pVoid), cbOutBuffer.toInt())

fun WSDGetConfigurationOption(dwOption: UInt, pVoid: CValuesRef<*>?, cbOutBuffer: UInt): Int = memScoped { WSDGetConfigurationOption(dwOption, pVoid?.getPointer(this), cbOutBuffer) }

fun WSDAllocateLinkedMemory(pParent: CPointer<*>?, cbSize: ULong): COpaquePointer? = proc(procs, 19, "wsdapi.dll", "WSDAllocateLinkedMemory").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pParent), cbSize.toLong()).toCPointer<COpaque>()

fun WSDAllocateLinkedMemory(pParent: CValuesRef<*>?, cbSize: ULong): COpaquePointer? = memScoped { WSDAllocateLinkedMemory(pParent?.getPointer(this), cbSize) }

fun WSDFreeLinkedMemory(pVoid: CPointer<*>?): Unit = proc(procs, 20, "wsdapi.dll", "WSDFreeLinkedMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pVoid))

fun WSDFreeLinkedMemory(pVoid: CValuesRef<*>?): Unit = memScoped { WSDFreeLinkedMemory(pVoid?.getPointer(this)) }

fun WSDAttachLinkedMemory(pParent: CPointer<*>?, pChild: CPointer<*>?): Unit = proc(procs, 21, "wsdapi.dll", "WSDAttachLinkedMemory").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pParent), address(pChild))

fun WSDAttachLinkedMemory(pParent: CValuesRef<*>?, pChild: CValuesRef<*>?): Unit = memScoped { WSDAttachLinkedMemory(pParent?.getPointer(this), pChild?.getPointer(this)) }

fun WSDDetachLinkedMemory(pVoid: CPointer<*>?): Unit = proc(procs, 22, "wsdapi.dll", "WSDDetachLinkedMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pVoid))

fun WSDDetachLinkedMemory(pVoid: CValuesRef<*>?): Unit = memScoped { WSDDetachLinkedMemory(pVoid?.getPointer(this)) }

fun WSDXMLBuildAnyForSingleElement(pElementName: CPointer<*>?, pszText: CPointer<*>?, ppAny: CPointer<*>?): Int = proc(procs, 23, "wsdapi.dll", "WSDXMLBuildAnyForSingleElement").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pElementName), address(pszText), address(ppAny))

fun WSDXMLBuildAnyForSingleElement(pElementName: CValuesRef<*>?, pszText: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { WSDXMLBuildAnyForSingleElement(pElementName?.getPointer(this), pszText?.getPointer(this), ppAny?.getPointer(this)) }

fun WSDXMLGetValueFromAny(pszNamespace: CPointer<*>?, pszName: CPointer<*>?, pAny: CPointer<*>?, ppszValue: CPointer<*>?): Int = proc(procs, 24, "wsdapi.dll", "WSDXMLGetValueFromAny").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszNamespace), address(pszName), address(pAny), address(ppszValue))

fun WSDXMLGetValueFromAny(pszNamespace: CValuesRef<*>?, pszName: CValuesRef<*>?, pAny: CValuesRef<*>?, ppszValue: CValuesRef<*>?): Int = memScoped { WSDXMLGetValueFromAny(pszNamespace?.getPointer(this), pszName?.getPointer(this), pAny?.getPointer(this), ppszValue?.getPointer(this)) }

fun WSDXMLAddSibling(pFirst: CPointer<*>?, pSecond: CPointer<*>?): Int = proc(procs, 25, "wsdapi.dll", "WSDXMLAddSibling").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pFirst), address(pSecond))

fun WSDXMLAddSibling(pFirst: CValuesRef<*>?, pSecond: CValuesRef<*>?): Int = memScoped { WSDXMLAddSibling(pFirst?.getPointer(this), pSecond?.getPointer(this)) }

fun WSDXMLAddChild(pParent: CPointer<*>?, pChild: CPointer<*>?): Int = proc(procs, 26, "wsdapi.dll", "WSDXMLAddChild").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pParent), address(pChild))

fun WSDXMLAddChild(pParent: CValuesRef<*>?, pChild: CValuesRef<*>?): Int = memScoped { WSDXMLAddChild(pParent?.getPointer(this), pChild?.getPointer(this)) }

fun WSDXMLCleanupElement(pAny: CPointer<*>?): Int = proc(procs, 27, "wsdapi.dll", "WSDXMLCleanupElement").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAny))

fun WSDXMLCleanupElement(pAny: CValuesRef<*>?): Int = memScoped { WSDXMLCleanupElement(pAny?.getPointer(this)) }

fun WSDGenerateFault(pszCode: CPointer<*>?, pszSubCode: CPointer<*>?, pszReason: CPointer<*>?, pszDetail: CPointer<*>?, pContext: CPointer<*>?, ppFault: CPointer<*>?): Int = proc(procs, 28, "wsdapi.dll", "WSDGenerateFault").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszCode), address(pszSubCode), address(pszReason), address(pszDetail), address(pContext), address(ppFault))

fun WSDGenerateFault(pszCode: CValuesRef<*>?, pszSubCode: CValuesRef<*>?, pszReason: CValuesRef<*>?, pszDetail: CValuesRef<*>?, pContext: CValuesRef<*>?, ppFault: CValuesRef<*>?): Int = memScoped { WSDGenerateFault(pszCode?.getPointer(this), pszSubCode?.getPointer(this), pszReason?.getPointer(this), pszDetail?.getPointer(this), pContext?.getPointer(this), ppFault?.getPointer(this)) }

fun WSDGenerateFaultEx(pCode: CPointer<*>?, pSubCode: CPointer<*>?, pReasons: CPointer<*>?, pszDetail: CPointer<*>?, ppFault: CPointer<*>?): Int = proc(procs, 29, "wsdapi.dll", "WSDGenerateFaultEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pCode), address(pSubCode), address(pReasons), address(pszDetail), address(ppFault))

fun WSDGenerateFaultEx(pCode: CValuesRef<*>?, pSubCode: CValuesRef<*>?, pReasons: CValuesRef<*>?, pszDetail: CValuesRef<*>?, ppFault: CValuesRef<*>?): Int = memScoped { WSDGenerateFaultEx(pCode?.getPointer(this), pSubCode?.getPointer(this), pReasons?.getPointer(this), pszDetail?.getPointer(this), ppFault?.getPointer(this)) }

fun WSDUriEncode(source: CPointer<*>?, cchSource: UInt, destOut: CPointer<*>?, cchDestOut: CPointer<*>?): Int = proc(procs, 30, "wsdapi.dll", "WSDUriEncode").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(source), cchSource.toInt(), address(destOut), address(cchDestOut))

fun WSDUriEncode(source: CValuesRef<*>?, cchSource: UInt, destOut: CValuesRef<*>?, cchDestOut: CValuesRef<*>?): Int = memScoped { WSDUriEncode(source?.getPointer(this), cchSource, destOut?.getPointer(this), cchDestOut?.getPointer(this)) }

fun WSDUriDecode(source: CPointer<*>?, cchSource: UInt, destOut: CPointer<*>?, cchDestOut: CPointer<*>?): Int = proc(procs, 31, "wsdapi.dll", "WSDUriDecode").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(source), cchSource.toInt(), address(destOut), address(cchDestOut))

fun WSDUriDecode(source: CValuesRef<*>?, cchSource: UInt, destOut: CValuesRef<*>?, cchDestOut: CValuesRef<*>?): Int = memScoped { WSDUriDecode(source?.getPointer(this), cchSource, destOut?.getPointer(this), cchDestOut?.getPointer(this)) }

typealias DeviceDiscoveryMechanism = Int

const val MulticastDiscovery: Int = 0

const val DirectedDiscovery: Int = 1

const val SecureDirectedDiscovery: Int = 2

private fun abiIWSDAddress_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIWSDAddress_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDAddress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Serialize(pszBuffer: CPointer<*>?, cchLength: UInt, fSafe: Int): Int = checkHresult(abiIWSDAddress_3(ptr, pszBuffer, cchLength, fSafe))
    fun Serialize(pszBuffer: CValuesRef<*>?, cchLength: UInt, fSafe: Int): Int = memScoped { Serialize(pszBuffer?.getPointer(this), cchLength, fSafe) }
    fun Deserialize(pszBuffer: CPointer<*>?): Int = checkHresult(abiIWSDAddress_4(ptr, pszBuffer))
    fun Deserialize(pszBuffer: CValuesRef<*>?): Int = memScoped { Deserialize(pszBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)
    }
}

interface IWSDAddressImpl {
    fun Serialize(pszBuffer: COpaquePointer?, cchLength: UInt, fSafe: Int): Int
    fun Deserialize(pszBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWSDAddressImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDAddressImpl).Deserialize(a0) } },
            ))
        }
    }
}

private fun abiIWSDAsyncCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWSDAsyncCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AsyncOperationComplete(pAsyncResult: CPointer<*>?, pAsyncState: CPointer<*>?): Int = checkHresult(abiIWSDAsyncCallback_3(ptr, pAsyncResult, pAsyncState))
    fun AsyncOperationComplete(pAsyncResult: CValuesRef<*>?, pAsyncState: CValuesRef<*>?): Int = memScoped { AsyncOperationComplete(pAsyncResult?.getPointer(this), pAsyncState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa63e109du, 0xce72u, 0x49e2u, 0xba98e845f5ee1666uL)
    }
}

interface IWSDAsyncCallbackImpl {
    fun AsyncOperationComplete(pAsyncResult: COpaquePointer?, pAsyncState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa63e109du, 0xce72u, 0x49e2u, 0xba98e845f5ee1666uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa63e109du, 0xce72u, 0x49e2u, 0xba98e845f5ee1666uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDAsyncCallbackImpl).AsyncOperationComplete(a0, a1) } },
            ))
        }
    }
}

private fun abiIWSDAsyncResult_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDAsyncResult_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDAsyncResult_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDAsyncResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDAsyncResult_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDAsyncResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDAsyncResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDAsyncResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCallback(pCallback: CPointer<*>?, pAsyncState: CPointer<*>?): Int = checkHresult(abiIWSDAsyncResult_3(ptr, pCallback, pAsyncState))
    fun SetCallback(pCallback: CValuesRef<*>?, pAsyncState: CValuesRef<*>?): Int = memScoped { SetCallback(pCallback?.getPointer(this), pAsyncState?.getPointer(this)) }
    fun SetWaitHandle(hWaitHandle: CPointer<*>?): Int = checkHresult(abiIWSDAsyncResult_4(ptr, hWaitHandle))
    fun SetWaitHandle(hWaitHandle: CValuesRef<*>?): Int = memScoped { SetWaitHandle(hWaitHandle?.getPointer(this)) }
    fun HasCompleted(): Int = checkHresult(abiIWSDAsyncResult_5(ptr))
    fun GetAsyncState(ppAsyncState: CPointer<*>?): Int = checkHresult(abiIWSDAsyncResult_6(ptr, ppAsyncState))
    fun GetAsyncState(ppAsyncState: CValuesRef<*>?): Int = memScoped { GetAsyncState(ppAsyncState?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIWSDAsyncResult_7(ptr))
    fun GetEvent(pEvent: CPointer<*>?): Int = checkHresult(abiIWSDAsyncResult_8(ptr, pEvent))
    fun GetEvent(pEvent: CValuesRef<*>?): Int = memScoped { GetEvent(pEvent?.getPointer(this)) }
    fun GetEndpointProxy(ppEndpoint: CPointer<*>?): Int = checkHresult(abiIWSDAsyncResult_9(ptr, ppEndpoint))
    fun GetEndpointProxy(ppEndpoint: CValuesRef<*>?): Int = memScoped { GetEndpointProxy(ppEndpoint?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11a9852au, 0x8dd8u, 0x423eu, 0xb5379356db4fbfb8uL)
    }
}

interface IWSDAsyncResultImpl {
    fun SetCallback(pCallback: COpaquePointer?, pAsyncState: COpaquePointer?): Int
    fun SetWaitHandle(hWaitHandle: COpaquePointer?): Int
    fun HasCompleted(): Int
    fun GetAsyncState(ppAsyncState: COpaquePointer?): Int
    fun Abort(): Int
    fun GetEvent(pEvent: COpaquePointer?): Int
    fun GetEndpointProxy(ppEndpoint: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11a9852au, 0x8dd8u, 0x423eu, 0xb5379356db4fbfb8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11a9852au, 0x8dd8u, 0x423eu, 0xb5379356db4fbfb8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).SetCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).SetWaitHandle(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).HasCompleted() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).GetAsyncState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).Abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).GetEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDAsyncResultImpl).GetEndpointProxy(a0) } },
            ))
        }
    }
}

open class IWSDAttachment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d55a616u, 0x9df8u, 0x4b09u, 0xb1569ba351a48b76uL)
    }
}

interface IWSDAttachmentImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d55a616u, 0x9df8u, 0x4b09u, 0xb1569ba351a48b76uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d55a616u, 0x9df8u, 0x4b09u, 0xb1569ba351a48b76uL)), listOf(
            ))
        }
    }
}

private fun abiIWSDDeviceHost_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIWSDDeviceHost_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIWSDDeviceHost_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDDeviceHost_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDDeviceHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceHost_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWSDDeviceHost_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDDeviceHost_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceHost_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWSDDeviceHost_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceHost_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWSDDeviceHost_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWSDDeviceHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pszLocalId: CPointer<*>?, pContext: CPointer<*>?, ppHostAddresses: CPointer<*>?, dwHostAddressCount: UInt): Int = checkHresult(abiIWSDDeviceHost_3(ptr, pszLocalId, pContext, ppHostAddresses, dwHostAddressCount))
    fun Init(pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, ppHostAddresses: CValuesRef<*>?, dwHostAddressCount: UInt): Int = memScoped { Init(pszLocalId?.getPointer(this), pContext?.getPointer(this), ppHostAddresses?.getPointer(this), dwHostAddressCount) }
    fun Start(ullInstanceId: ULong, pScopeList: CPointer<*>?, pNotificationSink: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_4(ptr, ullInstanceId, pScopeList, pNotificationSink))
    fun Start(ullInstanceId: ULong, pScopeList: CValuesRef<*>?, pNotificationSink: CValuesRef<*>?): Int = memScoped { Start(ullInstanceId, pScopeList?.getPointer(this), pNotificationSink?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIWSDDeviceHost_5(ptr))
    fun Terminate(): Int = checkHresult(abiIWSDDeviceHost_6(ptr))
    fun RegisterPortType(pPortType: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_7(ptr, pPortType))
    fun RegisterPortType(pPortType: CValuesRef<*>?): Int = memScoped { RegisterPortType(pPortType?.getPointer(this)) }
    fun SetMetadata(pThisModelMetadata: CPointer<*>?, pThisDeviceMetadata: CPointer<*>?, pHostMetadata: CPointer<*>?, pCustomMetadata: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_8(ptr, pThisModelMetadata, pThisDeviceMetadata, pHostMetadata, pCustomMetadata))
    fun SetMetadata(pThisModelMetadata: CValuesRef<*>?, pThisDeviceMetadata: CValuesRef<*>?, pHostMetadata: CValuesRef<*>?, pCustomMetadata: CValuesRef<*>?): Int = memScoped { SetMetadata(pThisModelMetadata?.getPointer(this), pThisDeviceMetadata?.getPointer(this), pHostMetadata?.getPointer(this), pCustomMetadata?.getPointer(this)) }
    fun RegisterService(pszServiceId: CPointer<*>?, pService: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_9(ptr, pszServiceId, pService))
    fun RegisterService(pszServiceId: CValuesRef<*>?, pService: CValuesRef<*>?): Int = memScoped { RegisterService(pszServiceId?.getPointer(this), pService?.getPointer(this)) }
    fun RetireService(pszServiceId: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_10(ptr, pszServiceId))
    fun RetireService(pszServiceId: CValuesRef<*>?): Int = memScoped { RetireService(pszServiceId?.getPointer(this)) }
    fun AddDynamicService(pszServiceId: CPointer<*>?, pszEndpointAddress: CPointer<*>?, pPortType: CPointer<*>?, pPortName: CPointer<*>?, pAny: CPointer<*>?, pService: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_11(ptr, pszServiceId, pszEndpointAddress, pPortType, pPortName, pAny, pService))
    fun AddDynamicService(pszServiceId: CValuesRef<*>?, pszEndpointAddress: CValuesRef<*>?, pPortType: CValuesRef<*>?, pPortName: CValuesRef<*>?, pAny: CValuesRef<*>?, pService: CValuesRef<*>?): Int = memScoped { AddDynamicService(pszServiceId?.getPointer(this), pszEndpointAddress?.getPointer(this), pPortType?.getPointer(this), pPortName?.getPointer(this), pAny?.getPointer(this), pService?.getPointer(this)) }
    fun RemoveDynamicService(pszServiceId: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_12(ptr, pszServiceId))
    fun RemoveDynamicService(pszServiceId: CValuesRef<*>?): Int = memScoped { RemoveDynamicService(pszServiceId?.getPointer(this)) }
    fun SetServiceDiscoverable(pszServiceId: CPointer<*>?, fDiscoverable: Int): Int = checkHresult(abiIWSDDeviceHost_13(ptr, pszServiceId, fDiscoverable))
    fun SetServiceDiscoverable(pszServiceId: CValuesRef<*>?, fDiscoverable: Int): Int = memScoped { SetServiceDiscoverable(pszServiceId?.getPointer(this), fDiscoverable) }
    fun SignalEvent(pszServiceId: CPointer<*>?, pBody: CPointer<*>?, pOperation: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHost_14(ptr, pszServiceId, pBody, pOperation))
    fun SignalEvent(pszServiceId: CValuesRef<*>?, pBody: CValuesRef<*>?, pOperation: CValuesRef<*>?): Int = memScoped { SignalEvent(pszServiceId?.getPointer(this), pBody?.getPointer(this), pOperation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x917fe891u, 0x3d13u, 0x4138u, 0x9809934c8abeb12cuL)
    }
}

interface IWSDDeviceHostImpl {
    fun Init(pszLocalId: COpaquePointer?, pContext: COpaquePointer?, ppHostAddresses: COpaquePointer?, dwHostAddressCount: UInt): Int
    fun Start(ullInstanceId: ULong, pScopeList: COpaquePointer?, pNotificationSink: COpaquePointer?): Int
    fun Stop(): Int
    fun Terminate(): Int
    fun RegisterPortType(pPortType: COpaquePointer?): Int
    fun SetMetadata(pThisModelMetadata: COpaquePointer?, pThisDeviceMetadata: COpaquePointer?, pHostMetadata: COpaquePointer?, pCustomMetadata: COpaquePointer?): Int
    fun RegisterService(pszServiceId: COpaquePointer?, pService: COpaquePointer?): Int
    fun RetireService(pszServiceId: COpaquePointer?): Int
    fun AddDynamicService(pszServiceId: COpaquePointer?, pszEndpointAddress: COpaquePointer?, pPortType: COpaquePointer?, pPortName: COpaquePointer?, pAny: COpaquePointer?, pService: COpaquePointer?): Int
    fun RemoveDynamicService(pszServiceId: COpaquePointer?): Int
    fun SetServiceDiscoverable(pszServiceId: COpaquePointer?, fDiscoverable: Int): Int
    fun SignalEvent(pszServiceId: COpaquePointer?, pBody: COpaquePointer?, pOperation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x917fe891u, 0x3d13u, 0x4138u, 0x9809934c8abeb12cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x917fe891u, 0x3d13u, 0x4138u, 0x9809934c8abeb12cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWSDDeviceHostImpl).Init(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).Start(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).Terminate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).RegisterPortType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).SetMetadata(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).RegisterService(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).RetireService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).AddDynamicService(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).RemoveDynamicService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWSDDeviceHostImpl).SetServiceDiscoverable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostImpl).SignalEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWSDDeviceHostNotify_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWSDDeviceHostNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetService(pszServiceId: CPointer<*>?, ppService: CPointer<*>?): Int = checkHresult(abiIWSDDeviceHostNotify_3(ptr, pszServiceId, ppService))
    fun GetService(pszServiceId: CValuesRef<*>?, ppService: CValuesRef<*>?): Int = memScoped { GetService(pszServiceId?.getPointer(this), ppService?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5bee9f9u, 0xeedau, 0x41feu, 0x96f7f45e14990fb0uL)
    }
}

interface IWSDDeviceHostNotifyImpl {
    fun GetService(pszServiceId: COpaquePointer?, ppService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5bee9f9u, 0xeedau, 0x41feu, 0x96f7f45e14990fb0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5bee9f9u, 0xeedau, 0x41feu, 0x96f7f45e14990fb0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDDeviceHostNotifyImpl).GetService(a0, a1) } },
            ))
        }
    }
}

private fun abiIWSDDeviceProxy_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIWSDDeviceProxy_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDDeviceProxy_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDDeviceProxy_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDDeviceProxy_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDDeviceProxy(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(pszDeviceId: CPointer<*>?, pDeviceAddress: CPointer<*>?, pszLocalId: CPointer<*>?, pContext: CPointer<*>?, pSponsor: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_3(ptr, pszDeviceId, pDeviceAddress, pszLocalId, pContext, pSponsor))
    fun Init(pszDeviceId: CValuesRef<*>?, pDeviceAddress: CValuesRef<*>?, pszLocalId: CValuesRef<*>?, pContext: CValuesRef<*>?, pSponsor: CValuesRef<*>?): Int = memScoped { Init(pszDeviceId?.getPointer(this), pDeviceAddress?.getPointer(this), pszLocalId?.getPointer(this), pContext?.getPointer(this), pSponsor?.getPointer(this)) }
    fun BeginGetMetadata(ppResult: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_4(ptr, ppResult))
    fun BeginGetMetadata(ppResult: CValuesRef<*>?): Int = memScoped { BeginGetMetadata(ppResult?.getPointer(this)) }
    fun EndGetMetadata(pResult: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_5(ptr, pResult))
    fun EndGetMetadata(pResult: CValuesRef<*>?): Int = memScoped { EndGetMetadata(pResult?.getPointer(this)) }
    fun GetHostMetadata(ppHostMetadata: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_6(ptr, ppHostMetadata))
    fun GetHostMetadata(ppHostMetadata: CValuesRef<*>?): Int = memScoped { GetHostMetadata(ppHostMetadata?.getPointer(this)) }
    fun GetThisModelMetadata(ppManufacturerMetadata: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_7(ptr, ppManufacturerMetadata))
    fun GetThisModelMetadata(ppManufacturerMetadata: CValuesRef<*>?): Int = memScoped { GetThisModelMetadata(ppManufacturerMetadata?.getPointer(this)) }
    fun GetThisDeviceMetadata(ppThisDeviceMetadata: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_8(ptr, ppThisDeviceMetadata))
    fun GetThisDeviceMetadata(ppThisDeviceMetadata: CValuesRef<*>?): Int = memScoped { GetThisDeviceMetadata(ppThisDeviceMetadata?.getPointer(this)) }
    fun GetAllMetadata(ppMetadata: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_9(ptr, ppMetadata))
    fun GetAllMetadata(ppMetadata: CValuesRef<*>?): Int = memScoped { GetAllMetadata(ppMetadata?.getPointer(this)) }
    fun GetServiceProxyById(pszServiceId: CPointer<*>?, ppServiceProxy: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_10(ptr, pszServiceId, ppServiceProxy))
    fun GetServiceProxyById(pszServiceId: CValuesRef<*>?, ppServiceProxy: CValuesRef<*>?): Int = memScoped { GetServiceProxyById(pszServiceId?.getPointer(this), ppServiceProxy?.getPointer(this)) }
    fun GetServiceProxyByType(pType: CPointer<*>?, ppServiceProxy: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_11(ptr, pType, ppServiceProxy))
    fun GetServiceProxyByType(pType: CValuesRef<*>?, ppServiceProxy: CValuesRef<*>?): Int = memScoped { GetServiceProxyByType(pType?.getPointer(this), ppServiceProxy?.getPointer(this)) }
    fun GetEndpointProxy(ppProxy: CPointer<*>?): Int = checkHresult(abiIWSDDeviceProxy_12(ptr, ppProxy))
    fun GetEndpointProxy(ppProxy: CValuesRef<*>?): Int = memScoped { GetEndpointProxy(ppProxy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeee0c031u, 0xc578u, 0x4c0eu, 0x9a3b973c35f409dbuL)
    }
}

interface IWSDDeviceProxyImpl {
    fun Init(pszDeviceId: COpaquePointer?, pDeviceAddress: COpaquePointer?, pszLocalId: COpaquePointer?, pContext: COpaquePointer?, pSponsor: COpaquePointer?): Int
    fun BeginGetMetadata(ppResult: COpaquePointer?): Int
    fun EndGetMetadata(pResult: COpaquePointer?): Int
    fun GetHostMetadata(ppHostMetadata: COpaquePointer?): Int
    fun GetThisModelMetadata(ppManufacturerMetadata: COpaquePointer?): Int
    fun GetThisDeviceMetadata(ppThisDeviceMetadata: COpaquePointer?): Int
    fun GetAllMetadata(ppMetadata: COpaquePointer?): Int
    fun GetServiceProxyById(pszServiceId: COpaquePointer?, ppServiceProxy: COpaquePointer?): Int
    fun GetServiceProxyByType(pType: COpaquePointer?, ppServiceProxy: COpaquePointer?): Int
    fun GetEndpointProxy(ppProxy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeee0c031u, 0xc578u, 0x4c0eu, 0x9a3b973c35f409dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeee0c031u, 0xc578u, 0x4c0eu, 0x9a3b973c35f409dbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).Init(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).BeginGetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).EndGetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetHostMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetThisModelMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetThisDeviceMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetAllMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetServiceProxyById(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetServiceProxyByType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDDeviceProxyImpl).GetEndpointProxy(a0) } },
            ))
        }
    }
}

private fun abiIWSDEndpointProxy_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDEndpointProxy_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWSDEndpointProxy_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIWSDEndpointProxy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDEndpointProxy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDEndpointProxy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDEndpointProxy_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDEndpointProxy(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendOneWayRequest(pBody: CPointer<*>?, pOperation: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_3(ptr, pBody, pOperation))
    fun SendOneWayRequest(pBody: CValuesRef<*>?, pOperation: CValuesRef<*>?): Int = memScoped { SendOneWayRequest(pBody?.getPointer(this), pOperation?.getPointer(this)) }
    fun SendTwoWayRequest(pBody: CPointer<*>?, pOperation: CPointer<*>?, pResponseContext: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_4(ptr, pBody, pOperation, pResponseContext))
    fun SendTwoWayRequest(pBody: CValuesRef<*>?, pOperation: CValuesRef<*>?, pResponseContext: CValuesRef<*>?): Int = memScoped { SendTwoWayRequest(pBody?.getPointer(this), pOperation?.getPointer(this), pResponseContext?.getPointer(this)) }
    fun SendTwoWayRequestAsync(pBody: CPointer<*>?, pOperation: CPointer<*>?, pAsyncState: CPointer<*>?, pCallback: CPointer<*>?, pResult: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_5(ptr, pBody, pOperation, pAsyncState, pCallback, pResult))
    fun SendTwoWayRequestAsync(pBody: CValuesRef<*>?, pOperation: CValuesRef<*>?, pAsyncState: CValuesRef<*>?, pCallback: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { SendTwoWayRequestAsync(pBody?.getPointer(this), pOperation?.getPointer(this), pAsyncState?.getPointer(this), pCallback?.getPointer(this), pResult?.getPointer(this)) }
    fun AbortAsyncOperation(pAsyncResult: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_6(ptr, pAsyncResult))
    fun AbortAsyncOperation(pAsyncResult: CValuesRef<*>?): Int = memScoped { AbortAsyncOperation(pAsyncResult?.getPointer(this)) }
    fun ProcessFault(pFault: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_7(ptr, pFault))
    fun ProcessFault(pFault: CValuesRef<*>?): Int = memScoped { ProcessFault(pFault?.getPointer(this)) }
    fun GetErrorInfo(ppszErrorInfo: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_8(ptr, ppszErrorInfo))
    fun GetErrorInfo(ppszErrorInfo: CValuesRef<*>?): Int = memScoped { GetErrorInfo(ppszErrorInfo?.getPointer(this)) }
    fun GetFaultInfo(ppFault: CPointer<*>?): Int = checkHresult(abiIWSDEndpointProxy_9(ptr, ppFault))
    fun GetFaultInfo(ppFault: CValuesRef<*>?): Int = memScoped { GetFaultInfo(ppFault?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1860d430u, 0xb24cu, 0x4975u, 0x9f90dbb39baa24ecuL)
    }
}

interface IWSDEndpointProxyImpl {
    fun SendOneWayRequest(pBody: COpaquePointer?, pOperation: COpaquePointer?): Int
    fun SendTwoWayRequest(pBody: COpaquePointer?, pOperation: COpaquePointer?, pResponseContext: COpaquePointer?): Int
    fun SendTwoWayRequestAsync(pBody: COpaquePointer?, pOperation: COpaquePointer?, pAsyncState: COpaquePointer?, pCallback: COpaquePointer?, pResult: COpaquePointer?): Int
    fun AbortAsyncOperation(pAsyncResult: COpaquePointer?): Int
    fun ProcessFault(pFault: COpaquePointer?): Int
    fun GetErrorInfo(ppszErrorInfo: COpaquePointer?): Int
    fun GetFaultInfo(ppFault: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1860d430u, 0xb24cu, 0x4975u, 0x9f90dbb39baa24ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1860d430u, 0xb24cu, 0x4975u, 0x9f90dbb39baa24ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).SendOneWayRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).SendTwoWayRequest(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).SendTwoWayRequestAsync(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).AbortAsyncOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).ProcessFault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).GetErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDEndpointProxyImpl).GetFaultInfo(a0) } },
            ))
        }
    }
}

private fun abiIWSDEventingStatus_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWSDEventingStatus_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWSDEventingStatus_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IWSDEventingStatus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SubscriptionRenewed(pszSubscriptionAction: CPointer<*>?): Unit = abiIWSDEventingStatus_3(ptr, pszSubscriptionAction)
    fun SubscriptionRenewed(pszSubscriptionAction: CValuesRef<*>?): Unit = memScoped { SubscriptionRenewed(pszSubscriptionAction?.getPointer(this)) }
    fun SubscriptionRenewalFailed(pszSubscriptionAction: CPointer<*>?, hr: Int): Unit = abiIWSDEventingStatus_4(ptr, pszSubscriptionAction, hr)
    fun SubscriptionRenewalFailed(pszSubscriptionAction: CValuesRef<*>?, hr: Int): Unit = memScoped { SubscriptionRenewalFailed(pszSubscriptionAction?.getPointer(this), hr) }
    fun SubscriptionEnded(pszSubscriptionAction: CPointer<*>?): Unit = abiIWSDEventingStatus_5(ptr, pszSubscriptionAction)
    fun SubscriptionEnded(pszSubscriptionAction: CValuesRef<*>?): Unit = memScoped { SubscriptionEnded(pszSubscriptionAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49b17f52u, 0x637au, 0x407au, 0xae99fbe82a4d38c0uL)
    }
}

interface IWSDEventingStatusImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49b17f52u, 0x637au, 0x407au, 0xae99fbe82a4d38c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49b17f52u, 0x637au, 0x407au, 0xae99fbe82a4d38c0uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWSDHttpAddress_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDHttpAddress_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWSDHttpAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpAddress_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDHttpAddress(ptr: COpaquePointer) : IWSDTransportAddress(ptr) {
    fun GetSecure(): Int = checkHresult(abiIWSDHttpAddress_10(ptr))
    fun SetSecure(fSecure: Int): Int = checkHresult(abiIWSDHttpAddress_11(ptr, fSecure))
    fun GetPath(ppszPath: CPointer<*>?): Int = checkHresult(abiIWSDHttpAddress_12(ptr, ppszPath))
    fun GetPath(ppszPath: CValuesRef<*>?): Int = memScoped { GetPath(ppszPath?.getPointer(this)) }
    fun SetPath(pszPath: CPointer<*>?): Int = checkHresult(abiIWSDHttpAddress_13(ptr, pszPath))
    fun SetPath(pszPath: CValuesRef<*>?): Int = memScoped { SetPath(pszPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd09ac7bdu, 0x2a3eu, 0x4b85u, 0x86052737ff3e4ea0uL)
    }
}

interface IWSDHttpAddressImpl : IWSDTransportAddressImpl {
    fun GetSecure(): Int
    fun SetSecure(fSecure: Int): Int
    fun GetPath(ppszPath: COpaquePointer?): Int
    fun SetPath(pszPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd09ac7bdu, 0x2a3eu, 0x4b85u, 0x86052737ff3e4ea0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd09ac7bdu, 0x2a3eu, 0x4b85u, 0x86052737ff3e4ea0uL), guidOf(0x70d23498u, 0x4ee6u, 0x4340u, 0xa3dfd845d2235467uL), guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWSDHttpAddressImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).Deserialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWSDHttpAddressImpl).SetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).GetTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).GetTransportAddressEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).SetTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).GetSecure() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWSDHttpAddressImpl).SetSecure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAddressImpl).SetPath(a0) } },
            ))
        }
    }
}

private fun abiIWSDHttpAuthParameters_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpAuthParameters_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDHttpAuthParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClientAccessToken(phToken: CPointer<*>?): Int = checkHresult(abiIWSDHttpAuthParameters_3(ptr, phToken))
    fun GetClientAccessToken(phToken: CValuesRef<*>?): Int = memScoped { GetClientAccessToken(phToken?.getPointer(this)) }
    fun GetAuthType(pAuthType: CPointer<*>?): Int = checkHresult(abiIWSDHttpAuthParameters_4(ptr, pAuthType))
    fun GetAuthType(pAuthType: CValuesRef<*>?): Int = memScoped { GetAuthType(pAuthType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb476df0u, 0x8dacu, 0x480du, 0xb05c99781a5884aauL)
    }
}

interface IWSDHttpAuthParametersImpl {
    fun GetClientAccessToken(phToken: COpaquePointer?): Int
    fun GetAuthType(pAuthType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb476df0u, 0x8dacu, 0x480du, 0xb05c99781a5884aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb476df0u, 0x8dacu, 0x480du, 0xb05c99781a5884aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAuthParametersImpl).GetClientAccessToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpAuthParametersImpl).GetAuthType(a0) } },
            ))
        }
    }
}

private fun abiIWSDHttpMessageParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDHttpMessageParameters_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWSDHttpMessageParameters(ptr: COpaquePointer) : IWSDMessageParameters(ptr) {
    fun SetInboundHttpHeaders(pszHeaders: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_8(ptr, pszHeaders))
    fun SetInboundHttpHeaders(pszHeaders: CValuesRef<*>?): Int = memScoped { SetInboundHttpHeaders(pszHeaders?.getPointer(this)) }
    fun GetInboundHttpHeaders(ppszHeaders: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_9(ptr, ppszHeaders))
    fun GetInboundHttpHeaders(ppszHeaders: CValuesRef<*>?): Int = memScoped { GetInboundHttpHeaders(ppszHeaders?.getPointer(this)) }
    fun SetOutboundHttpHeaders(pszHeaders: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_10(ptr, pszHeaders))
    fun SetOutboundHttpHeaders(pszHeaders: CValuesRef<*>?): Int = memScoped { SetOutboundHttpHeaders(pszHeaders?.getPointer(this)) }
    fun GetOutboundHttpHeaders(ppszHeaders: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_11(ptr, ppszHeaders))
    fun GetOutboundHttpHeaders(ppszHeaders: CValuesRef<*>?): Int = memScoped { GetOutboundHttpHeaders(ppszHeaders?.getPointer(this)) }
    fun SetID(pszId: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_12(ptr, pszId))
    fun SetID(pszId: CValuesRef<*>?): Int = memScoped { SetID(pszId?.getPointer(this)) }
    fun GetID(ppszId: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_13(ptr, ppszId))
    fun GetID(ppszId: CValuesRef<*>?): Int = memScoped { GetID(ppszId?.getPointer(this)) }
    fun SetContext(pContext: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_14(ptr, pContext))
    fun SetContext(pContext: CValuesRef<*>?): Int = memScoped { SetContext(pContext?.getPointer(this)) }
    fun GetContext(ppContext: CPointer<*>?): Int = checkHresult(abiIWSDHttpMessageParameters_15(ptr, ppContext))
    fun GetContext(ppContext: CValuesRef<*>?): Int = memScoped { GetContext(ppContext?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIWSDHttpMessageParameters_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x540bd122u, 0x5c83u, 0x4decu, 0xb396ea62a2697fdfuL)
    }
}

interface IWSDHttpMessageParametersImpl : IWSDMessageParametersImpl {
    fun SetInboundHttpHeaders(pszHeaders: COpaquePointer?): Int
    fun GetInboundHttpHeaders(ppszHeaders: COpaquePointer?): Int
    fun SetOutboundHttpHeaders(pszHeaders: COpaquePointer?): Int
    fun GetOutboundHttpHeaders(ppszHeaders: COpaquePointer?): Int
    fun SetID(pszId: COpaquePointer?): Int
    fun GetID(ppszId: COpaquePointer?): Int
    fun SetContext(pContext: COpaquePointer?): Int
    fun GetContext(ppContext: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x540bd122u, 0x5c83u, 0x4decu, 0xb396ea62a2697fdfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x540bd122u, 0x5c83u, 0x4decu, 0xb396ea62a2697fdfuL), guidOf(0x1fafe8a2u, 0xe6fcu, 0x4b80u, 0xb6cfb7d45c416d7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetLowerParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetInboundHttpHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetInboundHttpHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetOutboundHttpHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetOutboundHttpHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).GetContext(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDHttpMessageParametersImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWSDInboundAttachment_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWSDInboundAttachment_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWSDInboundAttachment(ptr: COpaquePointer) : IWSDAttachment(ptr) {
    fun Read(pBuffer: CPointer<*>?, dwBytesToRead: UInt, pdwNumberOfBytesRead: CPointer<*>?): Int = checkHresult(abiIWSDInboundAttachment_3(ptr, pBuffer, dwBytesToRead, pdwNumberOfBytesRead))
    fun Read(pBuffer: CValuesRef<*>?, dwBytesToRead: UInt, pdwNumberOfBytesRead: CValuesRef<*>?): Int = memScoped { Read(pBuffer?.getPointer(this), dwBytesToRead, pdwNumberOfBytesRead?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWSDInboundAttachment_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bd6ca65u, 0x233cu, 0x4fb8u, 0x9f7a2641619655c9uL)
    }
}

interface IWSDInboundAttachmentImpl : IWSDAttachmentImpl {
    fun Read(pBuffer: COpaquePointer?, dwBytesToRead: UInt, pdwNumberOfBytesRead: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bd6ca65u, 0x233cu, 0x4fb8u, 0x9f7a2641619655c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5bd6ca65u, 0x233cu, 0x4fb8u, 0x9f7a2641619655c9uL), guidOf(0x5d55a616u, 0x9df8u, 0x4b09u, 0xb1569ba351a48b76uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSDInboundAttachmentImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDInboundAttachmentImpl).Close() } },
            ))
        }
    }
}

private fun abiIWSDMessageParameters_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDMessageParameters_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDMessageParameters_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDMessageParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDMessageParameters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDMessageParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLocalAddress(ppAddress: CPointer<*>?): Int = checkHresult(abiIWSDMessageParameters_3(ptr, ppAddress))
    fun GetLocalAddress(ppAddress: CValuesRef<*>?): Int = memScoped { GetLocalAddress(ppAddress?.getPointer(this)) }
    fun SetLocalAddress(pAddress: CPointer<*>?): Int = checkHresult(abiIWSDMessageParameters_4(ptr, pAddress))
    fun SetLocalAddress(pAddress: CValuesRef<*>?): Int = memScoped { SetLocalAddress(pAddress?.getPointer(this)) }
    fun GetRemoteAddress(ppAddress: CPointer<*>?): Int = checkHresult(abiIWSDMessageParameters_5(ptr, ppAddress))
    fun GetRemoteAddress(ppAddress: CValuesRef<*>?): Int = memScoped { GetRemoteAddress(ppAddress?.getPointer(this)) }
    fun SetRemoteAddress(pAddress: CPointer<*>?): Int = checkHresult(abiIWSDMessageParameters_6(ptr, pAddress))
    fun SetRemoteAddress(pAddress: CValuesRef<*>?): Int = memScoped { SetRemoteAddress(pAddress?.getPointer(this)) }
    fun GetLowerParameters(ppTxParams: CPointer<*>?): Int = checkHresult(abiIWSDMessageParameters_7(ptr, ppTxParams))
    fun GetLowerParameters(ppTxParams: CValuesRef<*>?): Int = memScoped { GetLowerParameters(ppTxParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fafe8a2u, 0xe6fcu, 0x4b80u, 0xb6cfb7d45c416d7cuL)
    }
}

interface IWSDMessageParametersImpl {
    fun GetLocalAddress(ppAddress: COpaquePointer?): Int
    fun SetLocalAddress(pAddress: COpaquePointer?): Int
    fun GetRemoteAddress(ppAddress: COpaquePointer?): Int
    fun SetRemoteAddress(pAddress: COpaquePointer?): Int
    fun GetLowerParameters(ppTxParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fafe8a2u, 0xe6fcu, 0x4b80u, 0xb6cfb7d45c416d7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1fafe8a2u, 0xe6fcu, 0x4b80u, 0xb6cfb7d45c416d7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMessageParametersImpl).GetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMessageParametersImpl).SetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMessageParametersImpl).GetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMessageParametersImpl).SetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMessageParametersImpl).GetLowerParameters(a0) } },
            ))
        }
    }
}

private fun abiIWSDMetadataExchange_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDMetadataExchange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMetadata(MetadataOut: CPointer<*>?): Int = checkHresult(abiIWSDMetadataExchange_3(ptr, MetadataOut))
    fun GetMetadata(MetadataOut: CValuesRef<*>?): Int = memScoped { GetMetadata(MetadataOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6996d57u, 0x1d67u, 0x4928u, 0x93073d7833fdb846uL)
    }
}

interface IWSDMetadataExchangeImpl {
    fun GetMetadata(MetadataOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6996d57u, 0x1d67u, 0x4928u, 0x93073d7833fdb846uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6996d57u, 0x1d67u, 0x4928u, 0x93073d7833fdb846uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDMetadataExchangeImpl).GetMetadata(a0) } },
            ))
        }
    }
}

private fun abiIWSDOutboundAttachment_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWSDOutboundAttachment_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDOutboundAttachment_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWSDOutboundAttachment(ptr: COpaquePointer) : IWSDAttachment(ptr) {
    fun Write(pBuffer: CPointer<*>?, dwBytesToWrite: UInt, pdwNumberOfBytesWritten: CPointer<*>?): Int = checkHresult(abiIWSDOutboundAttachment_3(ptr, pBuffer, dwBytesToWrite, pdwNumberOfBytesWritten))
    fun Write(pBuffer: CValuesRef<*>?, dwBytesToWrite: UInt, pdwNumberOfBytesWritten: CValuesRef<*>?): Int = memScoped { Write(pBuffer?.getPointer(this), dwBytesToWrite, pdwNumberOfBytesWritten?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWSDOutboundAttachment_4(ptr))
    fun Abort(): Int = checkHresult(abiIWSDOutboundAttachment_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa302f8du, 0x5a22u, 0x4ba5u, 0xb392aa8486f4c15duL)
    }
}

interface IWSDOutboundAttachmentImpl : IWSDAttachmentImpl {
    fun Write(pBuffer: COpaquePointer?, dwBytesToWrite: UInt, pdwNumberOfBytesWritten: COpaquePointer?): Int
    fun Close(): Int
    fun Abort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa302f8du, 0x5a22u, 0x4ba5u, 0xb392aa8486f4c15duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa302f8du, 0x5a22u, 0x4ba5u, 0xb392aa8486f4c15duL), guidOf(0x5d55a616u, 0x9df8u, 0x4b09u, 0xb1569ba351a48b76uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSDOutboundAttachmentImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDOutboundAttachmentImpl).Close() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDOutboundAttachmentImpl).Abort() } },
            ))
        }
    }
}

private fun abiIWSDSSLClientCertificate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDSSLClientCertificate_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDSSLClientCertificate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClientCertificate(ppCertContext: CPointer<*>?): Int = checkHresult(abiIWSDSSLClientCertificate_3(ptr, ppCertContext))
    fun GetClientCertificate(ppCertContext: CValuesRef<*>?): Int = memScoped { GetClientCertificate(ppCertContext?.getPointer(this)) }
    fun GetMappedAccessToken(phToken: CPointer<*>?): Int = checkHresult(abiIWSDSSLClientCertificate_4(ptr, phToken))
    fun GetMappedAccessToken(phToken: CValuesRef<*>?): Int = memScoped { GetMappedAccessToken(phToken?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde105e87u, 0xa0dau, 0x418eu, 0x98ad27b9eed87bdcuL)
    }
}

interface IWSDSSLClientCertificateImpl {
    fun GetClientCertificate(ppCertContext: COpaquePointer?): Int
    fun GetMappedAccessToken(phToken: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde105e87u, 0xa0dau, 0x418eu, 0x98ad27b9eed87bdcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde105e87u, 0xa0dau, 0x418eu, 0x98ad27b9eed87bdcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDSSLClientCertificateImpl).GetClientCertificate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDSSLClientCertificateImpl).GetMappedAccessToken(a0) } },
            ))
        }
    }
}

private fun abiIWSDScopeMatchingRule_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDScopeMatchingRule_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWSDScopeMatchingRule(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetScopeRule(ppszScopeMatchingRule: CPointer<*>?): Int = checkHresult(abiIWSDScopeMatchingRule_3(ptr, ppszScopeMatchingRule))
    fun GetScopeRule(ppszScopeMatchingRule: CValuesRef<*>?): Int = memScoped { GetScopeRule(ppszScopeMatchingRule?.getPointer(this)) }
    fun MatchScopes(pszScope1: CPointer<*>?, pszScope2: CPointer<*>?, pfMatch: CPointer<*>?): Int = checkHresult(abiIWSDScopeMatchingRule_4(ptr, pszScope1, pszScope2, pfMatch))
    fun MatchScopes(pszScope1: CValuesRef<*>?, pszScope2: CValuesRef<*>?, pfMatch: CValuesRef<*>?): Int = memScoped { MatchScopes(pszScope1?.getPointer(this), pszScope2?.getPointer(this), pfMatch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcafe424u, 0xfef5u, 0x481au, 0xbd9f33ce0574256fuL)
    }
}

interface IWSDScopeMatchingRuleImpl {
    fun GetScopeRule(ppszScopeMatchingRule: COpaquePointer?): Int
    fun MatchScopes(pszScope1: COpaquePointer?, pszScope2: COpaquePointer?, pfMatch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcafe424u, 0xfef5u, 0x481au, 0xbd9f33ce0574256fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcafe424u, 0xfef5u, 0x481au, 0xbd9f33ce0574256fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDScopeMatchingRuleImpl).GetScopeRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDScopeMatchingRuleImpl).MatchScopes(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWSDServiceMessaging_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWSDServiceMessaging_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWSDServiceMessaging(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendResponse(pBody: CPointer<*>?, pOperation: CPointer<*>?, pMessageParameters: CPointer<*>?): Int = checkHresult(abiIWSDServiceMessaging_3(ptr, pBody, pOperation, pMessageParameters))
    fun SendResponse(pBody: CValuesRef<*>?, pOperation: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?): Int = memScoped { SendResponse(pBody?.getPointer(this), pOperation?.getPointer(this), pMessageParameters?.getPointer(this)) }
    fun FaultRequest(pRequestHeader: CPointer<*>?, pMessageParameters: CPointer<*>?, pFault: CPointer<*>?): Int = checkHresult(abiIWSDServiceMessaging_4(ptr, pRequestHeader, pMessageParameters, pFault))
    fun FaultRequest(pRequestHeader: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?, pFault: CValuesRef<*>?): Int = memScoped { FaultRequest(pRequestHeader?.getPointer(this), pMessageParameters?.getPointer(this), pFault?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94974cf4u, 0xcabu, 0x460du, 0xa3f67a0ad623c0e6uL)
    }
}

interface IWSDServiceMessagingImpl {
    fun SendResponse(pBody: COpaquePointer?, pOperation: COpaquePointer?, pMessageParameters: COpaquePointer?): Int
    fun FaultRequest(pRequestHeader: COpaquePointer?, pMessageParameters: COpaquePointer?, pFault: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94974cf4u, 0xcabu, 0x460du, 0xa3f67a0ad623c0e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94974cf4u, 0xcabu, 0x460du, 0xa3f67a0ad623c0e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDServiceMessagingImpl).SendResponse(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDServiceMessagingImpl).FaultRequest(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWSDServiceProxy_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDServiceProxy_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDServiceProxy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDServiceProxy_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWSDServiceProxy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDServiceProxy_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDServiceProxy_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDServiceProxy(ptr: COpaquePointer) : IWSDMetadataExchange(ptr) {
    fun BeginGetMetadata(ppResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_4(ptr, ppResult))
    fun BeginGetMetadata(ppResult: CValuesRef<*>?): Int = memScoped { BeginGetMetadata(ppResult?.getPointer(this)) }
    fun EndGetMetadata(pResult: CPointer<*>?, ppMetadata: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_5(ptr, pResult, ppMetadata))
    fun EndGetMetadata(pResult: CValuesRef<*>?, ppMetadata: CValuesRef<*>?): Int = memScoped { EndGetMetadata(pResult?.getPointer(this), ppMetadata?.getPointer(this)) }
    fun GetServiceMetadata(ppServiceMetadata: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_6(ptr, ppServiceMetadata))
    fun GetServiceMetadata(ppServiceMetadata: CValuesRef<*>?): Int = memScoped { GetServiceMetadata(ppServiceMetadata?.getPointer(this)) }
    fun SubscribeToOperation(pOperation: CPointer<*>?, pUnknown: CPointer<*>?, pAny: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_7(ptr, pOperation, pUnknown, pAny, ppAny))
    fun SubscribeToOperation(pOperation: CValuesRef<*>?, pUnknown: CValuesRef<*>?, pAny: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { SubscribeToOperation(pOperation?.getPointer(this), pUnknown?.getPointer(this), pAny?.getPointer(this), ppAny?.getPointer(this)) }
    fun UnsubscribeToOperation(pOperation: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_8(ptr, pOperation))
    fun UnsubscribeToOperation(pOperation: CValuesRef<*>?): Int = memScoped { UnsubscribeToOperation(pOperation?.getPointer(this)) }
    fun SetEventingStatusCallback(pStatus: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_9(ptr, pStatus))
    fun SetEventingStatusCallback(pStatus: CValuesRef<*>?): Int = memScoped { SetEventingStatusCallback(pStatus?.getPointer(this)) }
    fun GetEndpointProxy(ppProxy: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxy_10(ptr, ppProxy))
    fun GetEndpointProxy(ppProxy: CValuesRef<*>?): Int = memScoped { GetEndpointProxy(ppProxy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4c7fb9cu, 0x3abu, 0x4175u, 0x9d67094fafebf487uL)
    }
}

interface IWSDServiceProxyImpl : IWSDMetadataExchangeImpl {
    fun BeginGetMetadata(ppResult: COpaquePointer?): Int
    fun EndGetMetadata(pResult: COpaquePointer?, ppMetadata: COpaquePointer?): Int
    fun GetServiceMetadata(ppServiceMetadata: COpaquePointer?): Int
    fun SubscribeToOperation(pOperation: COpaquePointer?, pUnknown: COpaquePointer?, pAny: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun UnsubscribeToOperation(pOperation: COpaquePointer?): Int
    fun SetEventingStatusCallback(pStatus: COpaquePointer?): Int
    fun GetEndpointProxy(ppProxy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4c7fb9cu, 0x3abu, 0x4175u, 0x9d67094fafebf487uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4c7fb9cu, 0x3abu, 0x4175u, 0x9d67094fafebf487uL), guidOf(0x6996d57u, 0x1d67u, 0x4928u, 0x93073d7833fdb846uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).BeginGetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).EndGetMetadata(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).GetServiceMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).SubscribeToOperation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).UnsubscribeToOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).SetEventingStatusCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyImpl).GetEndpointProxy(a0) } },
            ))
        }
    }
}

private fun abiIWSDServiceProxyEventing_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWSDServiceProxyEventing_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIWSDServiceProxyEventing_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIWSDServiceProxyEventing_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWSDServiceProxyEventing_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIWSDServiceProxyEventing_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWSDServiceProxyEventing_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIWSDServiceProxyEventing_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWSDServiceProxyEventing_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIWSDServiceProxyEventing_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIWSDServiceProxyEventing_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIWSDServiceProxyEventing_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class IWSDServiceProxyEventing(ptr: COpaquePointer) : IWSDServiceProxy(ptr) {
    fun SubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pUnknown: CPointer<*>?, pExpires: CPointer<*>?, pAny: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_11(ptr, pOperations, dwOperationCount, pUnknown, pExpires, pAny, ppExpires, ppAny))
    fun SubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pUnknown: CValuesRef<*>?, pExpires: CValuesRef<*>?, pAny: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { SubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pUnknown?.getPointer(this), pExpires?.getPointer(this), pAny?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }
    fun BeginSubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pUnknown: CPointer<*>?, pExpires: CPointer<*>?, pAny: CPointer<*>?, pAsyncState: CPointer<*>?, pAsyncCallback: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_12(ptr, pOperations, dwOperationCount, pUnknown, pExpires, pAny, pAsyncState, pAsyncCallback, ppResult))
    fun BeginSubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pUnknown: CValuesRef<*>?, pExpires: CValuesRef<*>?, pAny: CValuesRef<*>?, pAsyncState: CValuesRef<*>?, pAsyncCallback: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { BeginSubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pUnknown?.getPointer(this), pExpires?.getPointer(this), pAny?.getPointer(this), pAsyncState?.getPointer(this), pAsyncCallback?.getPointer(this), ppResult?.getPointer(this)) }
    fun EndSubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pResult: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_13(ptr, pOperations, dwOperationCount, pResult, ppExpires, ppAny))
    fun EndSubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pResult: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { EndSubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pResult?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }
    fun UnsubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_14(ptr, pOperations, dwOperationCount, pAny))
    fun UnsubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pAny: CValuesRef<*>?): Int = memScoped { UnsubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pAny?.getPointer(this)) }
    fun BeginUnsubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pAny: CPointer<*>?, pAsyncState: CPointer<*>?, pAsyncCallback: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_15(ptr, pOperations, dwOperationCount, pAny, pAsyncState, pAsyncCallback, ppResult))
    fun BeginUnsubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pAny: CValuesRef<*>?, pAsyncState: CValuesRef<*>?, pAsyncCallback: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { BeginUnsubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pAny?.getPointer(this), pAsyncState?.getPointer(this), pAsyncCallback?.getPointer(this), ppResult?.getPointer(this)) }
    fun EndUnsubscribeToMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_16(ptr, pOperations, dwOperationCount, pResult))
    fun EndUnsubscribeToMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pResult: CValuesRef<*>?): Int = memScoped { EndUnsubscribeToMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pResult?.getPointer(this)) }
    fun RenewMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pExpires: CPointer<*>?, pAny: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_17(ptr, pOperations, dwOperationCount, pExpires, pAny, ppExpires, ppAny))
    fun RenewMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pExpires: CValuesRef<*>?, pAny: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { RenewMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pExpires?.getPointer(this), pAny?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }
    fun BeginRenewMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pExpires: CPointer<*>?, pAny: CPointer<*>?, pAsyncState: CPointer<*>?, pAsyncCallback: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_18(ptr, pOperations, dwOperationCount, pExpires, pAny, pAsyncState, pAsyncCallback, ppResult))
    fun BeginRenewMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pExpires: CValuesRef<*>?, pAny: CValuesRef<*>?, pAsyncState: CValuesRef<*>?, pAsyncCallback: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { BeginRenewMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pExpires?.getPointer(this), pAny?.getPointer(this), pAsyncState?.getPointer(this), pAsyncCallback?.getPointer(this), ppResult?.getPointer(this)) }
    fun EndRenewMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pResult: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_19(ptr, pOperations, dwOperationCount, pResult, ppExpires, ppAny))
    fun EndRenewMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pResult: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { EndRenewMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pResult?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }
    fun GetStatusForMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pAny: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_20(ptr, pOperations, dwOperationCount, pAny, ppExpires, ppAny))
    fun GetStatusForMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pAny: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { GetStatusForMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pAny?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }
    fun BeginGetStatusForMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pAny: CPointer<*>?, pAsyncState: CPointer<*>?, pAsyncCallback: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_21(ptr, pOperations, dwOperationCount, pAny, pAsyncState, pAsyncCallback, ppResult))
    fun BeginGetStatusForMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pAny: CValuesRef<*>?, pAsyncState: CValuesRef<*>?, pAsyncCallback: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { BeginGetStatusForMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pAny?.getPointer(this), pAsyncState?.getPointer(this), pAsyncCallback?.getPointer(this), ppResult?.getPointer(this)) }
    fun EndGetStatusForMultipleOperations(pOperations: CPointer<*>?, dwOperationCount: UInt, pResult: CPointer<*>?, ppExpires: CPointer<*>?, ppAny: CPointer<*>?): Int = checkHresult(abiIWSDServiceProxyEventing_22(ptr, pOperations, dwOperationCount, pResult, ppExpires, ppAny))
    fun EndGetStatusForMultipleOperations(pOperations: CValuesRef<*>?, dwOperationCount: UInt, pResult: CValuesRef<*>?, ppExpires: CValuesRef<*>?, ppAny: CValuesRef<*>?): Int = memScoped { EndGetStatusForMultipleOperations(pOperations?.getPointer(this), dwOperationCount, pResult?.getPointer(this), ppExpires?.getPointer(this), ppAny?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9279d6du, 0x1012u, 0x4a94u, 0xb8ccfd35d2202bfeuL)
    }
}

interface IWSDServiceProxyEventingImpl : IWSDServiceProxyImpl {
    fun SubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pUnknown: COpaquePointer?, pExpires: COpaquePointer?, pAny: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun BeginSubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pUnknown: COpaquePointer?, pExpires: COpaquePointer?, pAny: COpaquePointer?, pAsyncState: COpaquePointer?, pAsyncCallback: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun EndSubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pResult: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun UnsubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pAny: COpaquePointer?): Int
    fun BeginUnsubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pAny: COpaquePointer?, pAsyncState: COpaquePointer?, pAsyncCallback: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun EndUnsubscribeToMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pResult: COpaquePointer?): Int
    fun RenewMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pExpires: COpaquePointer?, pAny: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun BeginRenewMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pExpires: COpaquePointer?, pAny: COpaquePointer?, pAsyncState: COpaquePointer?, pAsyncCallback: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun EndRenewMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pResult: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun GetStatusForMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pAny: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int
    fun BeginGetStatusForMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pAny: COpaquePointer?, pAsyncState: COpaquePointer?, pAsyncCallback: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun EndGetStatusForMultipleOperations(pOperations: COpaquePointer?, dwOperationCount: UInt, pResult: COpaquePointer?, ppExpires: COpaquePointer?, ppAny: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9279d6du, 0x1012u, 0x4a94u, 0xb8ccfd35d2202bfeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9279d6du, 0x1012u, 0x4a94u, 0xb8ccfd35d2202bfeuL), guidOf(0xd4c7fb9cu, 0x3abu, 0x4175u, 0x9d67094fafebf487uL), guidOf(0x6996d57u, 0x1d67u, 0x4928u, 0x93073d7833fdb846uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).BeginGetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).EndGetMetadata(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).GetServiceMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).SubscribeToOperation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).UnsubscribeToOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).SetEventingStatusCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).GetEndpointProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).SubscribeToMultipleOperations(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).BeginSubscribeToMultipleOperations(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).EndSubscribeToMultipleOperations(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).UnsubscribeToMultipleOperations(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).BeginUnsubscribeToMultipleOperations(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).EndUnsubscribeToMultipleOperations(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).RenewMultipleOperations(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).BeginRenewMultipleOperations(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).EndRenewMultipleOperations(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).GetStatusForMultipleOperations(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).BeginGetStatusForMultipleOperations(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDServiceProxyEventingImpl).EndGetStatusForMultipleOperations(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWSDSignatureProperty_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDSignatureProperty_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDSignatureProperty_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDSignatureProperty_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDSignatureProperty_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWSDSignatureProperty(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsMessageSigned(pbSigned: CPointer<*>?): Int = checkHresult(abiIWSDSignatureProperty_3(ptr, pbSigned))
    fun IsMessageSigned(pbSigned: CValuesRef<*>?): Int = memScoped { IsMessageSigned(pbSigned?.getPointer(this)) }
    fun IsMessageSignatureTrusted(pbSignatureTrusted: CPointer<*>?): Int = checkHresult(abiIWSDSignatureProperty_4(ptr, pbSignatureTrusted))
    fun IsMessageSignatureTrusted(pbSignatureTrusted: CValuesRef<*>?): Int = memScoped { IsMessageSignatureTrusted(pbSignatureTrusted?.getPointer(this)) }
    fun GetKeyInfo(pbKeyInfo: CPointer<*>?, pdwKeyInfoSize: CPointer<*>?): Int = checkHresult(abiIWSDSignatureProperty_5(ptr, pbKeyInfo, pdwKeyInfoSize))
    fun GetKeyInfo(pbKeyInfo: CValuesRef<*>?, pdwKeyInfoSize: CValuesRef<*>?): Int = memScoped { GetKeyInfo(pbKeyInfo?.getPointer(this), pdwKeyInfoSize?.getPointer(this)) }
    fun GetSignature(pbSignature: CPointer<*>?, pdwSignatureSize: CPointer<*>?): Int = checkHresult(abiIWSDSignatureProperty_6(ptr, pbSignature, pdwSignatureSize))
    fun GetSignature(pbSignature: CValuesRef<*>?, pdwSignatureSize: CValuesRef<*>?): Int = memScoped { GetSignature(pbSignature?.getPointer(this), pdwSignatureSize?.getPointer(this)) }
    fun GetSignedInfoHash(pbSignedInfoHash: CPointer<*>?, pdwHashSize: CPointer<*>?): Int = checkHresult(abiIWSDSignatureProperty_7(ptr, pbSignedInfoHash, pdwHashSize))
    fun GetSignedInfoHash(pbSignedInfoHash: CValuesRef<*>?, pdwHashSize: CValuesRef<*>?): Int = memScoped { GetSignedInfoHash(pbSignedInfoHash?.getPointer(this), pdwHashSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ce20aau, 0x71c4u, 0x45e2u, 0xb32e3766c61c790fuL)
    }
}

interface IWSDSignaturePropertyImpl {
    fun IsMessageSigned(pbSigned: COpaquePointer?): Int
    fun IsMessageSignatureTrusted(pbSignatureTrusted: COpaquePointer?): Int
    fun GetKeyInfo(pbKeyInfo: COpaquePointer?, pdwKeyInfoSize: COpaquePointer?): Int
    fun GetSignature(pbSignature: COpaquePointer?, pdwSignatureSize: COpaquePointer?): Int
    fun GetSignedInfoHash(pbSignedInfoHash: COpaquePointer?, pdwHashSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ce20aau, 0x71c4u, 0x45e2u, 0xb32e3766c61c790fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ce20aau, 0x71c4u, 0x45e2u, 0xb32e3766c61c790fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDSignaturePropertyImpl).IsMessageSigned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDSignaturePropertyImpl).IsMessageSignatureTrusted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDSignaturePropertyImpl).GetKeyInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDSignaturePropertyImpl).GetSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDSignaturePropertyImpl).GetSignedInfoHash(a0, a1) } },
            ))
        }
    }
}

private fun abiIWSDTransportAddress_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDTransportAddress_6(self: COpaquePointer?, a0: UShort): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWSDTransportAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDTransportAddress_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWSDTransportAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDTransportAddress(ptr: COpaquePointer) : IWSDAddress(ptr) {
    fun GetPort(pwPort: CPointer<*>?): Int = checkHresult(abiIWSDTransportAddress_5(ptr, pwPort))
    fun GetPort(pwPort: CValuesRef<*>?): Int = memScoped { GetPort(pwPort?.getPointer(this)) }
    fun SetPort(wPort: UShort): Int = checkHresult(abiIWSDTransportAddress_6(ptr, wPort))
    fun GetTransportAddress(ppszAddress: CPointer<*>?): Int = checkHresult(abiIWSDTransportAddress_7(ptr, ppszAddress))
    fun GetTransportAddress(ppszAddress: CValuesRef<*>?): Int = memScoped { GetTransportAddress(ppszAddress?.getPointer(this)) }
    fun GetTransportAddressEx(fSafe: Int, ppszAddress: CPointer<*>?): Int = checkHresult(abiIWSDTransportAddress_8(ptr, fSafe, ppszAddress))
    fun GetTransportAddressEx(fSafe: Int, ppszAddress: CValuesRef<*>?): Int = memScoped { GetTransportAddressEx(fSafe, ppszAddress?.getPointer(this)) }
    fun SetTransportAddress(pszAddress: CPointer<*>?): Int = checkHresult(abiIWSDTransportAddress_9(ptr, pszAddress))
    fun SetTransportAddress(pszAddress: CValuesRef<*>?): Int = memScoped { SetTransportAddress(pszAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70d23498u, 0x4ee6u, 0x4340u, 0xa3dfd845d2235467uL)
    }
}

interface IWSDTransportAddressImpl : IWSDAddressImpl {
    fun GetPort(pwPort: COpaquePointer?): Int
    fun SetPort(wPort: UShort): Int
    fun GetTransportAddress(ppszAddress: COpaquePointer?): Int
    fun GetTransportAddressEx(fSafe: Int, ppszAddress: COpaquePointer?): Int
    fun SetTransportAddress(pszAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70d23498u, 0x4ee6u, 0x4340u, 0xa3dfd845d2235467uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70d23498u, 0x4ee6u, 0x4340u, 0xa3dfd845d2235467uL), guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWSDTransportAddressImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDTransportAddressImpl).Deserialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDTransportAddressImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWSDTransportAddressImpl).SetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDTransportAddressImpl).GetTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWSDTransportAddressImpl).GetTransportAddressEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDTransportAddressImpl).SetTransportAddress(a0) } },
            ))
        }
    }
}

private fun abiIWSDUdpAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpAddress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpAddress_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWSDUdpAddress_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDUdpAddress_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWSDUdpAddress_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpAddress_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWSDUdpAddress_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpAddress_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpAddress_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDUdpAddress(ptr: COpaquePointer) : IWSDTransportAddress(ptr) {
    fun SetSockaddr(pSockAddr: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_10(ptr, pSockAddr))
    fun SetSockaddr(pSockAddr: CValuesRef<*>?): Int = memScoped { SetSockaddr(pSockAddr?.getPointer(this)) }
    fun GetSockaddr(pSockAddr: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_11(ptr, pSockAddr))
    fun GetSockaddr(pSockAddr: CValuesRef<*>?): Int = memScoped { GetSockaddr(pSockAddr?.getPointer(this)) }
    fun SetExclusive(fExclusive: Int): Int = checkHresult(abiIWSDUdpAddress_12(ptr, fExclusive))
    fun GetExclusive(): Int = checkHresult(abiIWSDUdpAddress_13(ptr))
    fun SetMessageType(messageType: Int): Int = checkHresult(abiIWSDUdpAddress_14(ptr, messageType))
    fun GetMessageType(pMessageType: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_15(ptr, pMessageType))
    fun GetMessageType(pMessageType: CValuesRef<*>?): Int = memScoped { GetMessageType(pMessageType?.getPointer(this)) }
    fun SetTTL(dwTTL: UInt): Int = checkHresult(abiIWSDUdpAddress_16(ptr, dwTTL))
    fun GetTTL(pdwTTL: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_17(ptr, pdwTTL))
    fun GetTTL(pdwTTL: CValuesRef<*>?): Int = memScoped { GetTTL(pdwTTL?.getPointer(this)) }
    fun SetAlias(pAlias: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_18(ptr, pAlias))
    fun SetAlias(pAlias: CValuesRef<*>?): Int = memScoped { SetAlias(pAlias?.getPointer(this)) }
    fun GetAlias(pAlias: CPointer<*>?): Int = checkHresult(abiIWSDUdpAddress_19(ptr, pAlias))
    fun GetAlias(pAlias: CValuesRef<*>?): Int = memScoped { GetAlias(pAlias?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74d6124au, 0xa441u, 0x4f78u, 0xa1eb97a8d1996893uL)
    }
}

interface IWSDUdpAddressImpl : IWSDTransportAddressImpl {
    fun SetSockaddr(pSockAddr: COpaquePointer?): Int
    fun GetSockaddr(pSockAddr: COpaquePointer?): Int
    fun SetExclusive(fExclusive: Int): Int
    fun GetExclusive(): Int
    fun SetMessageType(messageType: Int): Int
    fun GetMessageType(pMessageType: COpaquePointer?): Int
    fun SetTTL(dwTTL: UInt): Int
    fun GetTTL(pdwTTL: COpaquePointer?): Int
    fun SetAlias(pAlias: COpaquePointer?): Int
    fun GetAlias(pAlias: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74d6124au, 0xa441u, 0x4f78u, 0xa1eb97a8d1996893uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x74d6124au, 0xa441u, 0x4f78u, 0xa1eb97a8d1996893uL), guidOf(0x70d23498u, 0x4ee6u, 0x4340u, 0xa3dfd845d2235467uL), guidOf(0xb9574c6cu, 0x12a6u, 0x4f74u, 0x93a13318ff605759uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWSDUdpAddressImpl).Serialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).Deserialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWSDUdpAddressImpl).SetPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetTransportAddressEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).SetTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).SetSockaddr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetSockaddr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWSDUdpAddressImpl).SetExclusive(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetExclusive() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWSDUdpAddressImpl).SetMessageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetMessageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWSDUdpAddressImpl).SetTTL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetTTL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).SetAlias(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpAddressImpl).GetAlias(a0) } },
            ))
        }
    }
}

private fun abiIWSDUdpMessageParameters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDUdpMessageParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDUdpMessageParameters(ptr: COpaquePointer) : IWSDMessageParameters(ptr) {
    fun SetRetransmitParams(pParams: CPointer<*>?): Int = checkHresult(abiIWSDUdpMessageParameters_8(ptr, pParams))
    fun SetRetransmitParams(pParams: CValuesRef<*>?): Int = memScoped { SetRetransmitParams(pParams?.getPointer(this)) }
    fun GetRetransmitParams(pParams: CPointer<*>?): Int = checkHresult(abiIWSDUdpMessageParameters_9(ptr, pParams))
    fun GetRetransmitParams(pParams: CValuesRef<*>?): Int = memScoped { GetRetransmitParams(pParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9934149fu, 0x8f0cu, 0x447bu, 0xaa0b73124b0ca7f0uL)
    }
}

interface IWSDUdpMessageParametersImpl : IWSDMessageParametersImpl {
    fun SetRetransmitParams(pParams: COpaquePointer?): Int
    fun GetRetransmitParams(pParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9934149fu, 0x8f0cu, 0x447bu, 0xaa0b73124b0ca7f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9934149fu, 0x8f0cu, 0x447bu, 0xaa0b73124b0ca7f0uL), guidOf(0x1fafe8a2u, 0xe6fcu, 0x4b80u, 0xb6cfb7d45c416d7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).GetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).SetLocalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).GetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).SetRemoteAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).GetLowerParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).SetRetransmitParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDUdpMessageParametersImpl).GetRetransmitParams(a0) } },
            ))
        }
    }
}

private fun abiIWSDXMLContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWSDXMLContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWSDXMLContext_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UByte): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIWSDXMLContext_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class IWSDXMLContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddNamespace(pszUri: CPointer<*>?, pszSuggestedPrefix: CPointer<*>?, ppNamespace: CPointer<*>?): Int = checkHresult(abiIWSDXMLContext_3(ptr, pszUri, pszSuggestedPrefix, ppNamespace))
    fun AddNamespace(pszUri: CValuesRef<*>?, pszSuggestedPrefix: CValuesRef<*>?, ppNamespace: CValuesRef<*>?): Int = memScoped { AddNamespace(pszUri?.getPointer(this), pszSuggestedPrefix?.getPointer(this), ppNamespace?.getPointer(this)) }
    fun AddNameToNamespace(pszUri: CPointer<*>?, pszName: CPointer<*>?, ppName: CPointer<*>?): Int = checkHresult(abiIWSDXMLContext_4(ptr, pszUri, pszName, ppName))
    fun AddNameToNamespace(pszUri: CValuesRef<*>?, pszName: CValuesRef<*>?, ppName: CValuesRef<*>?): Int = memScoped { AddNameToNamespace(pszUri?.getPointer(this), pszName?.getPointer(this), ppName?.getPointer(this)) }
    fun SetNamespaces(pNamespaces: CPointer<*>?, wNamespacesCount: UShort, bLayerNumber: UByte): Int = checkHresult(abiIWSDXMLContext_5(ptr, pNamespaces, wNamespacesCount, bLayerNumber))
    fun SetNamespaces(pNamespaces: CValuesRef<*>?, wNamespacesCount: UShort, bLayerNumber: UByte): Int = memScoped { SetNamespaces(pNamespaces?.getPointer(this), wNamespacesCount, bLayerNumber) }
    fun SetTypes(pTypes: CPointer<*>?, dwTypesCount: UInt, bLayerNumber: UByte): Int = checkHresult(abiIWSDXMLContext_6(ptr, pTypes, dwTypesCount, bLayerNumber))
    fun SetTypes(pTypes: CValuesRef<*>?, dwTypesCount: UInt, bLayerNumber: UByte): Int = memScoped { SetTypes(pTypes?.getPointer(this), dwTypesCount, bLayerNumber) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d8f3eeu, 0x3e5au, 0x43b4u, 0xa15abcf6887460c0uL)
    }
}

interface IWSDXMLContextImpl {
    fun AddNamespace(pszUri: COpaquePointer?, pszSuggestedPrefix: COpaquePointer?, ppNamespace: COpaquePointer?): Int
    fun AddNameToNamespace(pszUri: COpaquePointer?, pszName: COpaquePointer?, ppName: COpaquePointer?): Int
    fun SetNamespaces(pNamespaces: COpaquePointer?, wNamespacesCount: UShort, bLayerNumber: UByte): Int
    fun SetTypes(pTypes: COpaquePointer?, dwTypesCount: UInt, bLayerNumber: UByte): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d8f3eeu, 0x3e5au, 0x43b4u, 0xa15abcf6887460c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75d8f3eeu, 0x3e5au, 0x43b4u, 0xa15abcf6887460c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDXMLContextImpl).AddNamespace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWSDXMLContextImpl).AddNameToNamespace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UByte -> implemented(self) { (it as IWSDXMLContextImpl).SetNamespaces(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UByte -> implemented(self) { (it as IWSDXMLContextImpl).SetTypes(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWSDiscoveredService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDiscoveredService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveredService_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDiscoveredService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEndpointReference(ppEndpointReference: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_3(ptr, ppEndpointReference))
    fun GetEndpointReference(ppEndpointReference: CValuesRef<*>?): Int = memScoped { GetEndpointReference(ppEndpointReference?.getPointer(this)) }
    fun GetTypes(ppTypesList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_4(ptr, ppTypesList))
    fun GetTypes(ppTypesList: CValuesRef<*>?): Int = memScoped { GetTypes(ppTypesList?.getPointer(this)) }
    fun GetScopes(ppScopesList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_5(ptr, ppScopesList))
    fun GetScopes(ppScopesList: CValuesRef<*>?): Int = memScoped { GetScopes(ppScopesList?.getPointer(this)) }
    fun GetXAddrs(ppXAddrsList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_6(ptr, ppXAddrsList))
    fun GetXAddrs(ppXAddrsList: CValuesRef<*>?): Int = memScoped { GetXAddrs(ppXAddrsList?.getPointer(this)) }
    fun GetMetadataVersion(pullMetadataVersion: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_7(ptr, pullMetadataVersion))
    fun GetMetadataVersion(pullMetadataVersion: CValuesRef<*>?): Int = memScoped { GetMetadataVersion(pullMetadataVersion?.getPointer(this)) }
    fun GetExtendedDiscoXML(ppHeaderAny: CPointer<*>?, ppBodyAny: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_8(ptr, ppHeaderAny, ppBodyAny))
    fun GetExtendedDiscoXML(ppHeaderAny: CValuesRef<*>?, ppBodyAny: CValuesRef<*>?): Int = memScoped { GetExtendedDiscoXML(ppHeaderAny?.getPointer(this), ppBodyAny?.getPointer(this)) }
    fun GetProbeResolveTag(ppszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_9(ptr, ppszTag))
    fun GetProbeResolveTag(ppszTag: CValuesRef<*>?): Int = memScoped { GetProbeResolveTag(ppszTag?.getPointer(this)) }
    fun GetRemoteTransportAddress(ppszRemoteTransportAddress: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_10(ptr, ppszRemoteTransportAddress))
    fun GetRemoteTransportAddress(ppszRemoteTransportAddress: CValuesRef<*>?): Int = memScoped { GetRemoteTransportAddress(ppszRemoteTransportAddress?.getPointer(this)) }
    fun GetLocalTransportAddress(ppszLocalTransportAddress: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_11(ptr, ppszLocalTransportAddress))
    fun GetLocalTransportAddress(ppszLocalTransportAddress: CValuesRef<*>?): Int = memScoped { GetLocalTransportAddress(ppszLocalTransportAddress?.getPointer(this)) }
    fun GetLocalInterfaceGUID(pGuid: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_12(ptr, pGuid))
    fun GetLocalInterfaceGUID(pGuid: CValuesRef<*>?): Int = memScoped { GetLocalInterfaceGUID(pGuid?.getPointer(this)) }
    fun GetInstanceId(pullInstanceId: CPointer<*>?): Int = checkHresult(abiIWSDiscoveredService_13(ptr, pullInstanceId))
    fun GetInstanceId(pullInstanceId: CValuesRef<*>?): Int = memScoped { GetInstanceId(pullInstanceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bad8a3bu, 0xb374u, 0x4420u, 0x9632aac945b374aauL)
    }
}

interface IWSDiscoveredServiceImpl {
    fun GetEndpointReference(ppEndpointReference: COpaquePointer?): Int
    fun GetTypes(ppTypesList: COpaquePointer?): Int
    fun GetScopes(ppScopesList: COpaquePointer?): Int
    fun GetXAddrs(ppXAddrsList: COpaquePointer?): Int
    fun GetMetadataVersion(pullMetadataVersion: COpaquePointer?): Int
    fun GetExtendedDiscoXML(ppHeaderAny: COpaquePointer?, ppBodyAny: COpaquePointer?): Int
    fun GetProbeResolveTag(ppszTag: COpaquePointer?): Int
    fun GetRemoteTransportAddress(ppszRemoteTransportAddress: COpaquePointer?): Int
    fun GetLocalTransportAddress(ppszLocalTransportAddress: COpaquePointer?): Int
    fun GetLocalInterfaceGUID(pGuid: COpaquePointer?): Int
    fun GetInstanceId(pullInstanceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bad8a3bu, 0xb374u, 0x4420u, 0x9632aac945b374aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4bad8a3bu, 0xb374u, 0x4420u, 0x9632aac945b374aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetEndpointReference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetScopes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetXAddrs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetMetadataVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetExtendedDiscoXML(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetProbeResolveTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetRemoteTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetLocalTransportAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetLocalInterfaceGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveredServiceImpl).GetInstanceId(a0) } },
            ))
        }
    }
}

private fun abiIWSDiscoveryProvider_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWSDiscoveryProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWSDiscoveryProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDiscoveryProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDiscoveryProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWSDiscoveryProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDiscoveryProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAddressFamily(dwAddressFamily: UInt): Int = checkHresult(abiIWSDiscoveryProvider_3(ptr, dwAddressFamily))
    fun Attach(pSink: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProvider_4(ptr, pSink))
    fun Attach(pSink: CValuesRef<*>?): Int = memScoped { Attach(pSink?.getPointer(this)) }
    fun Detach(): Int = checkHresult(abiIWSDiscoveryProvider_5(ptr))
    fun SearchById(pszId: CPointer<*>?, pszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProvider_6(ptr, pszId, pszTag))
    fun SearchById(pszId: CValuesRef<*>?, pszTag: CValuesRef<*>?): Int = memScoped { SearchById(pszId?.getPointer(this), pszTag?.getPointer(this)) }
    fun SearchByAddress(pszAddress: CPointer<*>?, pszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProvider_7(ptr, pszAddress, pszTag))
    fun SearchByAddress(pszAddress: CValuesRef<*>?, pszTag: CValuesRef<*>?): Int = memScoped { SearchByAddress(pszAddress?.getPointer(this), pszTag?.getPointer(this)) }
    fun SearchByType(pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pszMatchBy: CPointer<*>?, pszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProvider_8(ptr, pTypesList, pScopesList, pszMatchBy, pszTag))
    fun SearchByType(pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pszMatchBy: CValuesRef<*>?, pszTag: CValuesRef<*>?): Int = memScoped { SearchByType(pTypesList?.getPointer(this), pScopesList?.getPointer(this), pszMatchBy?.getPointer(this), pszTag?.getPointer(this)) }
    fun GetXMLContext(ppContext: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProvider_9(ptr, ppContext))
    fun GetXMLContext(ppContext: CValuesRef<*>?): Int = memScoped { GetXMLContext(ppContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ffc8e55u, 0xf0ebu, 0x480fu, 0x88b7b435dd281d45uL)
    }
}

interface IWSDiscoveryProviderImpl {
    fun SetAddressFamily(dwAddressFamily: UInt): Int
    fun Attach(pSink: COpaquePointer?): Int
    fun Detach(): Int
    fun SearchById(pszId: COpaquePointer?, pszTag: COpaquePointer?): Int
    fun SearchByAddress(pszAddress: COpaquePointer?, pszTag: COpaquePointer?): Int
    fun SearchByType(pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pszMatchBy: COpaquePointer?, pszTag: COpaquePointer?): Int
    fun GetXMLContext(ppContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ffc8e55u, 0xf0ebu, 0x480fu, 0x88b7b435dd281d45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ffc8e55u, 0xf0ebu, 0x480fu, 0x88b7b435dd281d45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWSDiscoveryProviderImpl).SetAddressFamily(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).Attach(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).Detach() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).SearchById(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).SearchByAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).SearchByType(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderImpl).GetXMLContext(a0) } },
            ))
        }
    }
}

private fun abiIWSDiscoveryProviderNotify_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryProviderNotify_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryProviderNotify_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWSDiscoveryProviderNotify_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDiscoveryProviderNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(pService: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProviderNotify_3(ptr, pService))
    fun Add(pService: CValuesRef<*>?): Int = memScoped { Add(pService?.getPointer(this)) }
    fun Remove(pService: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProviderNotify_4(ptr, pService))
    fun Remove(pService: CValuesRef<*>?): Int = memScoped { Remove(pService?.getPointer(this)) }
    fun SearchFailed(hr: Int, pszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProviderNotify_5(ptr, hr, pszTag))
    fun SearchFailed(hr: Int, pszTag: CValuesRef<*>?): Int = memScoped { SearchFailed(hr, pszTag?.getPointer(this)) }
    fun SearchComplete(pszTag: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryProviderNotify_6(ptr, pszTag))
    fun SearchComplete(pszTag: CValuesRef<*>?): Int = memScoped { SearchComplete(pszTag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73ee3cedu, 0xb6e6u, 0x4329u, 0xa5463e8ad46563d2uL)
    }
}

interface IWSDiscoveryProviderNotifyImpl {
    fun Add(pService: COpaquePointer?): Int
    fun Remove(pService: COpaquePointer?): Int
    fun SearchFailed(hr: Int, pszTag: COpaquePointer?): Int
    fun SearchComplete(pszTag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73ee3cedu, 0xb6e6u, 0x4329u, 0xa5463e8ad46563d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73ee3cedu, 0xb6e6u, 0x4329u, 0xa5463e8ad46563d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderNotifyImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderNotifyImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderNotifyImpl).SearchFailed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryProviderNotifyImpl).SearchComplete(a0) } },
            ))
        }
    }
}

private fun abiIWSDiscoveryPublisher_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWSDiscoveryPublisher_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryPublisher_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryPublisher_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong(), address(a4), address(a5), address(a6), address(a7))

private fun abiIWSDiscoveryPublisher_7(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), address(a3), address(a4))

private fun abiIWSDiscoveryPublisher_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: ULong, a5: ULong, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), a4.toLong(), a5.toLong(), address(a6), address(a7), address(a8), address(a9))

private fun abiIWSDiscoveryPublisher_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: ULong, a5: ULong, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), a4.toLong(), a5.toLong(), address(a6), address(a7), address(a8), address(a9))

private fun abiIWSDiscoveryPublisher_10(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: ULong, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), a3.toLong(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12))

private fun abiIWSDiscoveryPublisher_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: ULong, a5: ULong, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), a4.toLong(), a5.toLong(), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13), address(a14))

private fun abiIWSDiscoveryPublisher_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: ULong, a5: ULong, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), a4.toLong(), a5.toLong(), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13), address(a14))

private fun abiIWSDiscoveryPublisher_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryPublisher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWSDiscoveryPublisher_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWSDiscoveryPublisher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAddressFamily(dwAddressFamily: UInt): Int = checkHresult(abiIWSDiscoveryPublisher_3(ptr, dwAddressFamily))
    fun RegisterNotificationSink(pSink: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_4(ptr, pSink))
    fun RegisterNotificationSink(pSink: CValuesRef<*>?): Int = memScoped { RegisterNotificationSink(pSink?.getPointer(this)) }
    fun UnRegisterNotificationSink(pSink: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_5(ptr, pSink))
    fun UnRegisterNotificationSink(pSink: CValuesRef<*>?): Int = memScoped { UnRegisterNotificationSink(pSink?.getPointer(this)) }
    fun Publish(pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_6(ptr, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList))
    fun Publish(pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?): Int = memScoped { Publish(pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this)) }
    fun UnPublish(pszId: CPointer<*>?, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pAny: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_7(ptr, pszId, ullInstanceId, ullMessageNumber, pszSessionId, pAny))
    fun UnPublish(pszId: CValuesRef<*>?, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pAny: CValuesRef<*>?): Int = memScoped { UnPublish(pszId?.getPointer(this), ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pAny?.getPointer(this)) }
    fun MatchProbe(pProbeMessage: CPointer<*>?, pMessageParameters: CPointer<*>?, pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_8(ptr, pProbeMessage, pMessageParameters, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList))
    fun MatchProbe(pProbeMessage: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?, pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?): Int = memScoped { MatchProbe(pProbeMessage?.getPointer(this), pMessageParameters?.getPointer(this), pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this)) }
    fun MatchResolve(pResolveMessage: CPointer<*>?, pMessageParameters: CPointer<*>?, pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_9(ptr, pResolveMessage, pMessageParameters, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList))
    fun MatchResolve(pResolveMessage: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?, pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?): Int = memScoped { MatchResolve(pResolveMessage?.getPointer(this), pMessageParameters?.getPointer(this), pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this)) }
    fun PublishEx(pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?, pHeaderAny: CPointer<*>?, pReferenceParameterAny: CPointer<*>?, pPolicyAny: CPointer<*>?, pEndpointReferenceAny: CPointer<*>?, pAny: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_10(ptr, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList, pHeaderAny, pReferenceParameterAny, pPolicyAny, pEndpointReferenceAny, pAny))
    fun PublishEx(pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?, pHeaderAny: CValuesRef<*>?, pReferenceParameterAny: CValuesRef<*>?, pPolicyAny: CValuesRef<*>?, pEndpointReferenceAny: CValuesRef<*>?, pAny: CValuesRef<*>?): Int = memScoped { PublishEx(pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this), pHeaderAny?.getPointer(this), pReferenceParameterAny?.getPointer(this), pPolicyAny?.getPointer(this), pEndpointReferenceAny?.getPointer(this), pAny?.getPointer(this)) }
    fun MatchProbeEx(pProbeMessage: CPointer<*>?, pMessageParameters: CPointer<*>?, pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?, pHeaderAny: CPointer<*>?, pReferenceParameterAny: CPointer<*>?, pPolicyAny: CPointer<*>?, pEndpointReferenceAny: CPointer<*>?, pAny: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_11(ptr, pProbeMessage, pMessageParameters, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList, pHeaderAny, pReferenceParameterAny, pPolicyAny, pEndpointReferenceAny, pAny))
    fun MatchProbeEx(pProbeMessage: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?, pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?, pHeaderAny: CValuesRef<*>?, pReferenceParameterAny: CValuesRef<*>?, pPolicyAny: CValuesRef<*>?, pEndpointReferenceAny: CValuesRef<*>?, pAny: CValuesRef<*>?): Int = memScoped { MatchProbeEx(pProbeMessage?.getPointer(this), pMessageParameters?.getPointer(this), pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this), pHeaderAny?.getPointer(this), pReferenceParameterAny?.getPointer(this), pPolicyAny?.getPointer(this), pEndpointReferenceAny?.getPointer(this), pAny?.getPointer(this)) }
    fun MatchResolveEx(pResolveMessage: CPointer<*>?, pMessageParameters: CPointer<*>?, pszId: CPointer<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CPointer<*>?, pTypesList: CPointer<*>?, pScopesList: CPointer<*>?, pXAddrsList: CPointer<*>?, pHeaderAny: CPointer<*>?, pReferenceParameterAny: CPointer<*>?, pPolicyAny: CPointer<*>?, pEndpointReferenceAny: CPointer<*>?, pAny: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_12(ptr, pResolveMessage, pMessageParameters, pszId, ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId, pTypesList, pScopesList, pXAddrsList, pHeaderAny, pReferenceParameterAny, pPolicyAny, pEndpointReferenceAny, pAny))
    fun MatchResolveEx(pResolveMessage: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?, pszId: CValuesRef<*>?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: CValuesRef<*>?, pTypesList: CValuesRef<*>?, pScopesList: CValuesRef<*>?, pXAddrsList: CValuesRef<*>?, pHeaderAny: CValuesRef<*>?, pReferenceParameterAny: CValuesRef<*>?, pPolicyAny: CValuesRef<*>?, pEndpointReferenceAny: CValuesRef<*>?, pAny: CValuesRef<*>?): Int = memScoped { MatchResolveEx(pResolveMessage?.getPointer(this), pMessageParameters?.getPointer(this), pszId?.getPointer(this), ullMetadataVersion, ullInstanceId, ullMessageNumber, pszSessionId?.getPointer(this), pTypesList?.getPointer(this), pScopesList?.getPointer(this), pXAddrsList?.getPointer(this), pHeaderAny?.getPointer(this), pReferenceParameterAny?.getPointer(this), pPolicyAny?.getPointer(this), pEndpointReferenceAny?.getPointer(this), pAny?.getPointer(this)) }
    fun RegisterScopeMatchingRule(pScopeMatchingRule: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_13(ptr, pScopeMatchingRule))
    fun RegisterScopeMatchingRule(pScopeMatchingRule: CValuesRef<*>?): Int = memScoped { RegisterScopeMatchingRule(pScopeMatchingRule?.getPointer(this)) }
    fun UnRegisterScopeMatchingRule(pScopeMatchingRule: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_14(ptr, pScopeMatchingRule))
    fun UnRegisterScopeMatchingRule(pScopeMatchingRule: CValuesRef<*>?): Int = memScoped { UnRegisterScopeMatchingRule(pScopeMatchingRule?.getPointer(this)) }
    fun GetXMLContext(ppContext: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisher_15(ptr, ppContext))
    fun GetXMLContext(ppContext: CValuesRef<*>?): Int = memScoped { GetXMLContext(ppContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae01e1a8u, 0x3ff9u, 0x4148u, 0x8116057cc616fe13uL)
    }
}

interface IWSDiscoveryPublisherImpl {
    fun SetAddressFamily(dwAddressFamily: UInt): Int
    fun RegisterNotificationSink(pSink: COpaquePointer?): Int
    fun UnRegisterNotificationSink(pSink: COpaquePointer?): Int
    fun Publish(pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?): Int
    fun UnPublish(pszId: COpaquePointer?, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pAny: COpaquePointer?): Int
    fun MatchProbe(pProbeMessage: COpaquePointer?, pMessageParameters: COpaquePointer?, pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?): Int
    fun MatchResolve(pResolveMessage: COpaquePointer?, pMessageParameters: COpaquePointer?, pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?): Int
    fun PublishEx(pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?, pHeaderAny: COpaquePointer?, pReferenceParameterAny: COpaquePointer?, pPolicyAny: COpaquePointer?, pEndpointReferenceAny: COpaquePointer?, pAny: COpaquePointer?): Int
    fun MatchProbeEx(pProbeMessage: COpaquePointer?, pMessageParameters: COpaquePointer?, pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?, pHeaderAny: COpaquePointer?, pReferenceParameterAny: COpaquePointer?, pPolicyAny: COpaquePointer?, pEndpointReferenceAny: COpaquePointer?, pAny: COpaquePointer?): Int
    fun MatchResolveEx(pResolveMessage: COpaquePointer?, pMessageParameters: COpaquePointer?, pszId: COpaquePointer?, ullMetadataVersion: ULong, ullInstanceId: ULong, ullMessageNumber: ULong, pszSessionId: COpaquePointer?, pTypesList: COpaquePointer?, pScopesList: COpaquePointer?, pXAddrsList: COpaquePointer?, pHeaderAny: COpaquePointer?, pReferenceParameterAny: COpaquePointer?, pPolicyAny: COpaquePointer?, pEndpointReferenceAny: COpaquePointer?, pAny: COpaquePointer?): Int
    fun RegisterScopeMatchingRule(pScopeMatchingRule: COpaquePointer?): Int
    fun UnRegisterScopeMatchingRule(pScopeMatchingRule: COpaquePointer?): Int
    fun GetXMLContext(ppContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae01e1a8u, 0x3ff9u, 0x4148u, 0x8116057cc616fe13uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae01e1a8u, 0x3ff9u, 0x4148u, 0x8116057cc616fe13uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWSDiscoveryPublisherImpl).SetAddressFamily(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).RegisterNotificationSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).UnRegisterNotificationSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).Publish(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).UnPublish(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: ULong, a5: ULong, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).MatchProbe(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: ULong, a5: ULong, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).MatchResolve(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: ULong, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).PublishEx(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: ULong, a5: ULong, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).MatchProbeEx(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: ULong, a5: ULong, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).MatchResolveEx(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).RegisterScopeMatchingRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).UnRegisterScopeMatchingRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherImpl).GetXMLContext(a0) } },
            ))
        }
    }
}

private fun abiIWSDiscoveryPublisherNotify_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWSDiscoveryPublisherNotify_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWSDiscoveryPublisherNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProbeHandler(pSoap: CPointer<*>?, pMessageParameters: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisherNotify_3(ptr, pSoap, pMessageParameters))
    fun ProbeHandler(pSoap: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?): Int = memScoped { ProbeHandler(pSoap?.getPointer(this), pMessageParameters?.getPointer(this)) }
    fun ResolveHandler(pSoap: CPointer<*>?, pMessageParameters: CPointer<*>?): Int = checkHresult(abiIWSDiscoveryPublisherNotify_4(ptr, pSoap, pMessageParameters))
    fun ResolveHandler(pSoap: CValuesRef<*>?, pMessageParameters: CValuesRef<*>?): Int = memScoped { ResolveHandler(pSoap?.getPointer(this), pMessageParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe67651b0u, 0x337au, 0x4b3cu, 0x9758733388568251uL)
    }
}

interface IWSDiscoveryPublisherNotifyImpl {
    fun ProbeHandler(pSoap: COpaquePointer?, pMessageParameters: COpaquePointer?): Int
    fun ResolveHandler(pSoap: COpaquePointer?, pMessageParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe67651b0u, 0x337au, 0x4b3cu, 0x9758733388568251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe67651b0u, 0x337au, 0x4b3cu, 0x9758733388568251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherNotifyImpl).ProbeHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWSDiscoveryPublisherNotifyImpl).ResolveHandler(a0, a1) } },
            ))
        }
    }
}

class REQUESTBODY_GetStatus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class REQUESTBODY_Renew(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Expires: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class REQUESTBODY_Subscribe(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var EndTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Delivery: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Expires: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Filter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class REQUESTBODY_Unsubscribe(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class RESPONSEBODY_GetMetadata(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Metadata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class RESPONSEBODY_GetStatus(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var expires: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class RESPONSEBODY_Renew(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var expires: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class RESPONSEBODY_Subscribe(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SubscriptionManager: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var expires: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class RESPONSEBODY_SubscriptionEnd(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SubscriptionManager: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Status: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WSDEventType = Int

const val WSDET_NONE: Int = 0

const val WSDET_INCOMING_MESSAGE: Int = 1

const val WSDET_INCOMING_FAULT: Int = 2

const val WSDET_TRANSMISSION_FAILURE: Int = 3

const val WSDET_RESPONSE_TIMEOUT: Int = 4

typealias WSDUdpMessageType = Int

const val ONE_WAY: Int = 0

const val TWO_WAY: Int = 1

class WSDUdpRetransmitParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulSendDelay: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulRepeat: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulRepeatMinDelay: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulRepeatMaxDelay: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulRepeatUpperDelay: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WSDXML_ATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSDXML_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Node: WSDXML_NODE get() = memberAt(0L)
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FirstAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FirstChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PrefixMappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WSDXML_ELEMENT_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSDXML_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Space: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSDXML_NAMESPACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Uri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var PreferredPrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Names: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NamesCount: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var Encoding: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

class WSDXML_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Parent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WSDXML_OP = Int

const val OpNone: Int = 0

const val OpEndOfTable: Int = 1

const val OpBeginElement_: Int = 2

const val OpBeginAnyElement: Int = 3

const val OpEndElement: Int = 4

const val OpElement_: Int = 5

const val OpAnyElement: Int = 6

const val OpAnyElements: Int = 7

const val OpAnyText: Int = 8

const val OpAttribute_: Int = 9

const val OpBeginChoice: Int = 10

const val OpEndChoice: Int = 11

const val OpBeginSequence: Int = 12

const val OpEndSequence: Int = 13

const val OpBeginAll: Int = 14

const val OpEndAll: Int = 15

const val OpAnything: Int = 16

const val OpAnyNumber: Int = 17

const val OpOneOrMore: Int = 18

const val OpOptional: Int = 19

const val OpFormatBool_: Int = 20

const val OpFormatInt8_: Int = 21

const val OpFormatInt16_: Int = 22

const val OpFormatInt32_: Int = 23

const val OpFormatInt64_: Int = 24

const val OpFormatUInt8_: Int = 25

const val OpFormatUInt16_: Int = 26

const val OpFormatUInt32_: Int = 27

const val OpFormatUInt64_: Int = 28

const val OpFormatUnicodeString_: Int = 29

const val OpFormatDom_: Int = 30

const val OpFormatStruct_: Int = 31

const val OpFormatUri_: Int = 32

const val OpFormatUuidUri_: Int = 33

const val OpFormatName_: Int = 34

const val OpFormatListInsertTail_: Int = 35

const val OpFormatType_: Int = 36

const val OpFormatDynamicType_: Int = 37

const val OpFormatLookupType_: Int = 38

const val OpFormatDuration_: Int = 39

const val OpFormatDateTime_: Int = 40

const val OpFormatFloat_: Int = 41

const val OpFormatDouble_: Int = 42

const val OpProcess_: Int = 43

const val OpQualifiedAttribute_: Int = 44

const val OpFormatXMLDeclaration_: Int = 45

const val OpFormatMax: Int = 46

class WSDXML_PREFIX_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Refs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Space: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Prefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSDXML_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Node: WSDXML_NODE get() = memberAt(0L)
    var Text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSDXML_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Uri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Table: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_APP_SEQUENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InstanceId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SequenceId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MessageNumber: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WSD_BYE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_CONFIG_ADDRESSES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var addresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwAddressCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WSD_CONFIG_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var configParamType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pConfigData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwConfigDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias WSD_CONFIG_PARAM_TYPE = Int

const val WSD_CONFIG_MAX_INBOUND_MESSAGE_SIZE: Int = 1

const val WSD_CONFIG_MAX_OUTBOUND_MESSAGE_SIZE: Int = 2

const val WSD_SECURITY_SSL_CERT_FOR_CLIENT_AUTH: Int = 3

const val WSD_SECURITY_SSL_SERVER_CERT_VALIDATION: Int = 4

const val WSD_SECURITY_SSL_CLIENT_CERT_VALIDATION: Int = 5

const val WSD_SECURITY_SSL_NEGOTIATE_CLIENT_CERT: Int = 6

const val WSD_SECURITY_COMPACTSIG_SIGNING_CERT: Int = 7

const val WSD_SECURITY_COMPACTSIG_VALIDATION: Int = 8

const val WSD_CONFIG_HOSTING_ADDRESSES: Int = 9

const val WSD_CONFIG_DEVICE_ADDRESSES: Int = 10

const val WSD_SECURITY_REQUIRE_HTTP_CLIENT_AUTH: Int = 11

const val WSD_SECURITY_REQUIRE_CLIENT_CERT_OR_HTTP_CLIENT_AUTH: Int = 12

const val WSD_SECURITY_USE_HTTP_CLIENT_AUTH: Int = 13

class WSD_DATETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var isPositive: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var year: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var month: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var day: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var hour: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var minute: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var second: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var millisecond: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TZIsLocal: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var TZIsPositive: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var TZHour: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var TZMinute: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
}

class WSD_DURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var isPositive: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var year: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var month: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var day: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hour: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var minute: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var second: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var millisecond: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WSD_ENDPOINT_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val ReferenceProperties: WSD_REFERENCE_PROPERTIES get() = memberAt(8L)
    val ReferenceParameters: WSD_REFERENCE_PARAMETERS get() = memberAt(16L)
    var PortType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WSD_ENDPOINT_REFERENCE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Hr: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DispatchTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val HandlerContext: WSD_HANDLER_CONTEXT get() = memberAt(16L)
    var Soap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Operation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var MessageParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class WSD_EVENTING_DELIVERY_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Mode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Push: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_EVENTING_DELIVERY_MODE_PUSH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var NotifyTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_EVENTING_EXPIRES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Duration: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DateTime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_EVENTING_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Dialect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FilterAction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_EVENTING_FILTER_ACTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Actions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_HANDLER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Handler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var PVoid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Unknown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_HEADER_RELATESTO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RelationshipType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MessageID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_HELLO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Types: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Scopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var XAddrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var MetadataVersion: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WSD_HOST_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Host: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Hosted: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_LOCALIZED_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lang: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var String: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_LOCALIZED_STRING_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_METADATA_SECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Dialect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Identifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MetadataReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Location: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WSD_METADATA_SECTION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_NAME_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_OPERATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var RequestType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ResponseType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RequestStubFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_PORT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var EncodedName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Operations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProtocolType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WSD_PROBE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Types: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Scopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_PROBE_MATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Types: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Scopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var XAddrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var MetadataVersion: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WSD_PROBE_MATCHES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ProbeMatch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_PROBE_MATCH_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WSD_PROTOCOL_TYPE = Int

const val WSD_PT_NONE: Int = 0

const val WSD_PT_UDP: Int = 1

const val WSD_PT_HTTP: Int = 2

const val WSD_PT_HTTPS: Int = 4

const val WSD_PT_ALL: Int = 255

class WSD_REFERENCE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_REFERENCE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_RELATIONSHIP_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WSD_RESOLVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_RESOLVE_MATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Types: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Scopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var XAddrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var MetadataVersion: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WSD_RESOLVE_MATCHES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ResolveMatch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_SCOPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MatchBy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Scopes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_SECURITY_CERT_VALIDATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var certMatchArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwCertMatchArrayCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hCertMatchStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hCertIssuerStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCertCheckOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pszCNGHashAlgId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pbCertHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwCertHashSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class WSD_SECURITY_CERT_VALIDATION_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var certMatchArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwCertMatchArrayCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hCertMatchStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hCertIssuerStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCertCheckOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WSD_SECURITY_SIGNATURE_VALIDATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var signingCertArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwSigningCertArrayCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hSigningCertStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WSD_SERVICE_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var EndpointReference: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Types: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ServiceId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSD_SERVICE_METADATA_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_SOAP_FAULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Code: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Reason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Node: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Role: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Detail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WSD_SOAP_FAULT_CODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Subcode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_SOAP_FAULT_REASON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_SOAP_FAULT_SUBCODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Subcode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSD_SOAP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var To: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Action: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MessageID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val RelatesTo: WSD_HEADER_RELATESTO get() = memberAt(24L)
    var ReplyTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var From: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var FaultTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var AppSequence: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var AnyHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class WSD_SOAP_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Header: WSD_SOAP_HEADER get() = memberAt(0L)
    var Body: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var BodyType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class WSD_SYNCHRONOUS_RESPONSE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var hr: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var eventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var messageParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var results: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSD_THIS_DEVICE_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FirmwareVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SerialNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSD_THIS_MODEL_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Manufacturer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ManufacturerUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ModelName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ModelNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ModelUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var PresentationUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WSD_UNKNOWN_LOOKUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Any: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WSD_URI_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

