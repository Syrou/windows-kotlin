@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.authentication.identity.provider

import kotlinx.cinterop.*
import windows.runtime.*

typealias ACCOUNT_STATE = Int

const val NOT_CONNECTED: Int = 0

const val CONNECTING: Int = 1

const val CONNECT_COMPLETED: Int = 2

const val IDENTITY_KEYWORD_ASSOCIATED: String = "associated"

const val IDENTITY_KEYWORD_LOCAL: String = "local"

const val IDENTITY_KEYWORD_HOMEGROUP: String = "homegroup"

const val IDENTITY_KEYWORD_CONNECTED: String = "connected"

val OID_OAssociatedIdentityProviderObject: CValue<GUID> get() = guidOf(0x98c5a3ddu, 0xdb68u, 0x4f1au, 0x8d2b9079cdfeaf61uL)

const val STR_OUT_OF_BOX_EXPERIENCE: String = "OutOfBoxExperience"

const val STR_MODERN_SETTINGS_ADD_USER: String = "ModernSettingsAddUser"

const val STR_OUT_OF_BOX_UPGRADE_EXPERIENCE: String = "OutOfBoxUpgradeExperience"

const val STR_COMPLETE_ACCOUNT: String = "CompleteAccount"

const val STR_NTH_USER_FIRST_AUTH: String = "NthUserFirstAuth"

const val STR_USER_NAME: String = "Username"

const val STR_PROPERTY_STORE: String = "PropertyStore"

private fun abiAsyncIAssociatedIdentityProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIAssociatedIdentityProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIAssociatedIdentityProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIAssociatedIdentityProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIAssociatedIdentityProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIAssociatedIdentityProvider_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIAssociatedIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_AssociateIdentity(hwndParent: CPointer<*>?): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_3(ptr, hwndParent))
    fun Begin_AssociateIdentity(hwndParent: CValuesRef<*>?): Int = memScoped { Begin_AssociateIdentity(hwndParent?.getPointer(this)) }
    fun Finish_AssociateIdentity(ppPropertyStore: CPointer<*>?): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_4(ptr, ppPropertyStore))
    fun Finish_AssociateIdentity(ppPropertyStore: CValuesRef<*>?): Int = memScoped { Finish_AssociateIdentity(ppPropertyStore?.getPointer(this)) }
    fun Begin_DisassociateIdentity(hwndParent: CPointer<*>?, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_5(ptr, hwndParent, lpszUniqueID))
    fun Begin_DisassociateIdentity(hwndParent: CValuesRef<*>?, lpszUniqueID: CValuesRef<*>?): Int = memScoped { Begin_DisassociateIdentity(hwndParent?.getPointer(this), lpszUniqueID?.getPointer(this)) }
    fun Finish_DisassociateIdentity(): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_6(ptr))
    fun Begin_ChangeCredential(hwndParent: CPointer<*>?, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_7(ptr, hwndParent, lpszUniqueID))
    fun Begin_ChangeCredential(hwndParent: CValuesRef<*>?, lpszUniqueID: CValuesRef<*>?): Int = memScoped { Begin_ChangeCredential(hwndParent?.getPointer(this), lpszUniqueID?.getPointer(this)) }
    fun Finish_ChangeCredential(): Int = checkHresult(abiAsyncIAssociatedIdentityProvider_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2834d6edu, 0x297eu, 0x4e72u, 0x8a51961e86f05152uL)
    }
}

interface AsyncIAssociatedIdentityProviderImpl {
    fun Begin_AssociateIdentity(hwndParent: COpaquePointer?): Int
    fun Finish_AssociateIdentity(ppPropertyStore: COpaquePointer?): Int
    fun Begin_DisassociateIdentity(hwndParent: COpaquePointer?, lpszUniqueID: COpaquePointer?): Int
    fun Finish_DisassociateIdentity(): Int
    fun Begin_ChangeCredential(hwndParent: COpaquePointer?, lpszUniqueID: COpaquePointer?): Int
    fun Finish_ChangeCredential(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2834d6edu, 0x297eu, 0x4e72u, 0x8a51961e86f05152uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2834d6edu, 0x297eu, 0x4e72u, 0x8a51961e86f05152uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Begin_AssociateIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Finish_AssociateIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Begin_DisassociateIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Finish_DisassociateIdentity() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Begin_ChangeCredential(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIAssociatedIdentityProviderImpl).Finish_ChangeCredential() } },
            ))
        }
    }
}

private fun abiAsyncIConnectedIdentityProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIConnectedIdentityProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIConnectedIdentityProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIConnectedIdentityProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIConnectedIdentityProvider_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIConnectedIdentityProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIConnectedIdentityProvider_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiAsyncIConnectedIdentityProvider_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIConnectedIdentityProvider_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIConnectedIdentityProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIConnectedIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_ConnectIdentity(AuthBuffer: CPointer<*>?, AuthBufferSize: UInt): Int = checkHresult(abiAsyncIConnectedIdentityProvider_3(ptr, AuthBuffer, AuthBufferSize))
    fun Begin_ConnectIdentity(AuthBuffer: CValuesRef<*>?, AuthBufferSize: UInt): Int = memScoped { Begin_ConnectIdentity(AuthBuffer?.getPointer(this), AuthBufferSize) }
    fun Finish_ConnectIdentity(): Int = checkHresult(abiAsyncIConnectedIdentityProvider_4(ptr))
    fun Begin_DisconnectIdentity(): Int = checkHresult(abiAsyncIConnectedIdentityProvider_5(ptr))
    fun Finish_DisconnectIdentity(): Int = checkHresult(abiAsyncIConnectedIdentityProvider_6(ptr))
    fun Begin_IsConnected(): Int = checkHresult(abiAsyncIConnectedIdentityProvider_7(ptr))
    fun Finish_IsConnected(Connected: CPointer<*>?): Int = checkHresult(abiAsyncIConnectedIdentityProvider_8(ptr, Connected))
    fun Finish_IsConnected(Connected: CValuesRef<*>?): Int = memScoped { Finish_IsConnected(Connected?.getPointer(this)) }
    fun Begin_GetUrl(Identifier: Int, Context: CPointer<*>?): Int = checkHresult(abiAsyncIConnectedIdentityProvider_9(ptr, Identifier, Context))
    fun Begin_GetUrl(Identifier: Int, Context: CValuesRef<*>?): Int = memScoped { Begin_GetUrl(Identifier, Context?.getPointer(this)) }
    fun Finish_GetUrl(PostData: CPointer<*>?, Url: CPointer<*>?): Int = checkHresult(abiAsyncIConnectedIdentityProvider_10(ptr, PostData, Url))
    fun Finish_GetUrl(PostData: CValuesRef<*>?, Url: CValuesRef<*>?): Int = memScoped { Finish_GetUrl(PostData?.getPointer(this), Url?.getPointer(this)) }
    fun Begin_GetAccountState(): Int = checkHresult(abiAsyncIConnectedIdentityProvider_11(ptr))
    fun Finish_GetAccountState(pState: CPointer<*>?): Int = checkHresult(abiAsyncIConnectedIdentityProvider_12(ptr, pState))
    fun Finish_GetAccountState(pState: CValuesRef<*>?): Int = memScoped { Finish_GetAccountState(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ce55141u, 0xbce9u, 0x4e15u, 0x824d43d79f512f93uL)
    }
}

interface AsyncIConnectedIdentityProviderImpl {
    fun Begin_ConnectIdentity(AuthBuffer: COpaquePointer?, AuthBufferSize: UInt): Int
    fun Finish_ConnectIdentity(): Int
    fun Begin_DisconnectIdentity(): Int
    fun Finish_DisconnectIdentity(): Int
    fun Begin_IsConnected(): Int
    fun Finish_IsConnected(Connected: COpaquePointer?): Int
    fun Begin_GetUrl(Identifier: Int, Context: COpaquePointer?): Int
    fun Finish_GetUrl(PostData: COpaquePointer?, Url: COpaquePointer?): Int
    fun Begin_GetAccountState(): Int
    fun Finish_GetAccountState(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ce55141u, 0xbce9u, 0x4e15u, 0x824d43d79f512f93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ce55141u, 0xbce9u, 0x4e15u, 0x824d43d79f512f93uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Begin_ConnectIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Finish_ConnectIdentity() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Begin_DisconnectIdentity() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Finish_DisconnectIdentity() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Begin_IsConnected() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Finish_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Begin_GetUrl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Finish_GetUrl(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Begin_GetAccountState() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIConnectedIdentityProviderImpl).Finish_GetAccountState(a0) } },
            ))
        }
    }
}

private fun abiAsyncIIdentityAdvise_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiAsyncIIdentityAdvise_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIIdentityAdvise(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityAdvise_3(ptr, dwIdentityUpdateEvents, lpszUniqueID))
    fun Begin_IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: CValuesRef<*>?): Int = memScoped { Begin_IdentityUpdated(dwIdentityUpdateEvents, lpszUniqueID?.getPointer(this)) }
    fun Finish_IdentityUpdated(): Int = checkHresult(abiAsyncIIdentityAdvise_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ab4c8dau, 0xd038u, 0x4830u, 0x8dd93253c55a127fuL)
    }
}

interface AsyncIIdentityAdviseImpl {
    fun Begin_IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: COpaquePointer?): Int
    fun Finish_IdentityUpdated(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ab4c8dau, 0xd038u, 0x4830u, 0x8dd93253c55a127fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ab4c8dau, 0xd038u, 0x4830u, 0x8dd93253c55a127fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityAdviseImpl).Begin_IdentityUpdated(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityAdviseImpl).Finish_IdentityUpdated() } },
            ))
        }
    }
}

private fun abiAsyncIIdentityAuthentication_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIIdentityAuthentication_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityAuthentication_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiAsyncIIdentityAuthentication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class AsyncIIdentityAuthentication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_SetIdentityCredential(CredBuffer: CPointer<*>?, CredBufferLength: UInt): Int = checkHresult(abiAsyncIIdentityAuthentication_3(ptr, CredBuffer, CredBufferLength))
    fun Begin_SetIdentityCredential(CredBuffer: CValuesRef<*>?, CredBufferLength: UInt): Int = memScoped { Begin_SetIdentityCredential(CredBuffer?.getPointer(this), CredBufferLength) }
    fun Finish_SetIdentityCredential(): Int = checkHresult(abiAsyncIIdentityAuthentication_4(ptr))
    fun Begin_ValidateIdentityCredential(CredBuffer: CPointer<*>?, CredBufferLength: UInt, ppIdentityProperties: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityAuthentication_5(ptr, CredBuffer, CredBufferLength, ppIdentityProperties))
    fun Begin_ValidateIdentityCredential(CredBuffer: CValuesRef<*>?, CredBufferLength: UInt, ppIdentityProperties: CValuesRef<*>?): Int = memScoped { Begin_ValidateIdentityCredential(CredBuffer?.getPointer(this), CredBufferLength, ppIdentityProperties?.getPointer(this)) }
    fun Finish_ValidateIdentityCredential(ppIdentityProperties: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityAuthentication_6(ptr, ppIdentityProperties))
    fun Finish_ValidateIdentityCredential(ppIdentityProperties: CValuesRef<*>?): Int = memScoped { Finish_ValidateIdentityCredential(ppIdentityProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9a2f918u, 0xfecau, 0x4e9cu, 0x963361cbf13ed34duL)
    }
}

interface AsyncIIdentityAuthenticationImpl {
    fun Begin_SetIdentityCredential(CredBuffer: COpaquePointer?, CredBufferLength: UInt): Int
    fun Finish_SetIdentityCredential(): Int
    fun Begin_ValidateIdentityCredential(CredBuffer: COpaquePointer?, CredBufferLength: UInt, ppIdentityProperties: COpaquePointer?): Int
    fun Finish_ValidateIdentityCredential(ppIdentityProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9a2f918u, 0xfecau, 0x4e9cu, 0x963361cbf13ed34duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9a2f918u, 0xfecau, 0x4e9cu, 0x963361cbf13ed34duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIIdentityAuthenticationImpl).Begin_SetIdentityCredential(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityAuthenticationImpl).Finish_SetIdentityCredential() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityAuthenticationImpl).Begin_ValidateIdentityCredential(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityAuthenticationImpl).Finish_ValidateIdentityCredential(a0) } },
            ))
        }
    }
}

private fun abiAsyncIIdentityProvider_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiAsyncIIdentityProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityProvider_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIIdentityProvider_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityProvider_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiAsyncIIdentityProvider_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_GetIdentityEnum(eIdentityType: Int, pFilterkey: CPointer<*>?, pFilterPropVarValue: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_3(ptr, eIdentityType, pFilterkey, pFilterPropVarValue))
    fun Begin_GetIdentityEnum(eIdentityType: Int, pFilterkey: CValuesRef<*>?, pFilterPropVarValue: CValuesRef<*>?): Int = memScoped { Begin_GetIdentityEnum(eIdentityType, pFilterkey?.getPointer(this), pFilterPropVarValue?.getPointer(this)) }
    fun Finish_GetIdentityEnum(ppIdentityEnum: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_4(ptr, ppIdentityEnum))
    fun Finish_GetIdentityEnum(ppIdentityEnum: CValuesRef<*>?): Int = memScoped { Finish_GetIdentityEnum(ppIdentityEnum?.getPointer(this)) }
    fun Begin_Create(lpszUserName: CPointer<*>?, pKeywordsToAdd: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_5(ptr, lpszUserName, pKeywordsToAdd))
    fun Begin_Create(lpszUserName: CValuesRef<*>?, pKeywordsToAdd: CValuesRef<*>?): Int = memScoped { Begin_Create(lpszUserName?.getPointer(this), pKeywordsToAdd?.getPointer(this)) }
    fun Finish_Create(ppPropertyStore: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_6(ptr, ppPropertyStore))
    fun Finish_Create(ppPropertyStore: CValuesRef<*>?): Int = memScoped { Finish_Create(ppPropertyStore?.getPointer(this)) }
    fun Begin_Import(pPropertyStore: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_7(ptr, pPropertyStore))
    fun Begin_Import(pPropertyStore: CValuesRef<*>?): Int = memScoped { Begin_Import(pPropertyStore?.getPointer(this)) }
    fun Finish_Import(): Int = checkHresult(abiAsyncIIdentityProvider_8(ptr))
    fun Begin_Delete(lpszUniqueID: CPointer<*>?, pKeywordsToDelete: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_9(ptr, lpszUniqueID, pKeywordsToDelete))
    fun Begin_Delete(lpszUniqueID: CValuesRef<*>?, pKeywordsToDelete: CValuesRef<*>?): Int = memScoped { Begin_Delete(lpszUniqueID?.getPointer(this), pKeywordsToDelete?.getPointer(this)) }
    fun Finish_Delete(): Int = checkHresult(abiAsyncIIdentityProvider_10(ptr))
    fun Begin_FindByUniqueID(lpszUniqueID: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_11(ptr, lpszUniqueID))
    fun Begin_FindByUniqueID(lpszUniqueID: CValuesRef<*>?): Int = memScoped { Begin_FindByUniqueID(lpszUniqueID?.getPointer(this)) }
    fun Finish_FindByUniqueID(ppPropertyStore: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_12(ptr, ppPropertyStore))
    fun Finish_FindByUniqueID(ppPropertyStore: CValuesRef<*>?): Int = memScoped { Finish_FindByUniqueID(ppPropertyStore?.getPointer(this)) }
    fun Begin_GetProviderPropertyStore(): Int = checkHresult(abiAsyncIIdentityProvider_13(ptr))
    fun Finish_GetProviderPropertyStore(ppPropertyStore: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_14(ptr, ppPropertyStore))
    fun Finish_GetProviderPropertyStore(ppPropertyStore: CValuesRef<*>?): Int = memScoped { Finish_GetProviderPropertyStore(ppPropertyStore?.getPointer(this)) }
    fun Begin_Advise(pIdentityAdvise: CPointer<*>?, dwIdentityUpdateEvents: UInt): Int = checkHresult(abiAsyncIIdentityProvider_15(ptr, pIdentityAdvise, dwIdentityUpdateEvents))
    fun Begin_Advise(pIdentityAdvise: CValuesRef<*>?, dwIdentityUpdateEvents: UInt): Int = memScoped { Begin_Advise(pIdentityAdvise?.getPointer(this), dwIdentityUpdateEvents) }
    fun Finish_Advise(pdwCookie: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityProvider_16(ptr, pdwCookie))
    fun Finish_Advise(pdwCookie: CValuesRef<*>?): Int = memScoped { Finish_Advise(pdwCookie?.getPointer(this)) }
    fun Begin_UnAdvise(dwCookie: UInt): Int = checkHresult(abiAsyncIIdentityProvider_17(ptr, dwCookie))
    fun Finish_UnAdvise(): Int = checkHresult(abiAsyncIIdentityProvider_18(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6fc9901u, 0xc433u, 0x4646u, 0x8f484e4687aae2a0uL)
    }
}

interface AsyncIIdentityProviderImpl {
    fun Begin_GetIdentityEnum(eIdentityType: Int, pFilterkey: COpaquePointer?, pFilterPropVarValue: COpaquePointer?): Int
    fun Finish_GetIdentityEnum(ppIdentityEnum: COpaquePointer?): Int
    fun Begin_Create(lpszUserName: COpaquePointer?, pKeywordsToAdd: COpaquePointer?): Int
    fun Finish_Create(ppPropertyStore: COpaquePointer?): Int
    fun Begin_Import(pPropertyStore: COpaquePointer?): Int
    fun Finish_Import(): Int
    fun Begin_Delete(lpszUniqueID: COpaquePointer?, pKeywordsToDelete: COpaquePointer?): Int
    fun Finish_Delete(): Int
    fun Begin_FindByUniqueID(lpszUniqueID: COpaquePointer?): Int
    fun Finish_FindByUniqueID(ppPropertyStore: COpaquePointer?): Int
    fun Begin_GetProviderPropertyStore(): Int
    fun Finish_GetProviderPropertyStore(ppPropertyStore: COpaquePointer?): Int
    fun Begin_Advise(pIdentityAdvise: COpaquePointer?, dwIdentityUpdateEvents: UInt): Int
    fun Finish_Advise(pdwCookie: COpaquePointer?): Int
    fun Begin_UnAdvise(dwCookie: UInt): Int
    fun Finish_UnAdvise(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6fc9901u, 0xc433u, 0x4646u, 0x8f484e4687aae2a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc6fc9901u, 0xc433u, 0x4646u, 0x8f484e4687aae2a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_GetIdentityEnum(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_GetIdentityEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_Create(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_Create(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_Import(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_Import() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_FindByUniqueID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_FindByUniqueID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_GetProviderPropertyStore() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_GetProviderPropertyStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_Advise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as AsyncIIdentityProviderImpl).Begin_UnAdvise(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityProviderImpl).Finish_UnAdvise() } },
            ))
        }
    }
}

private fun abiAsyncIIdentityStore_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityStore_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityStore_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiAsyncIIdentityStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityStore_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UShort, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiAsyncIIdentityStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityStore_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiAsyncIIdentityStore_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIIdentityStore_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityStore_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIIdentityStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_GetCount(): Int = checkHresult(abiAsyncIIdentityStore_3(ptr))
    fun Finish_GetCount(pdwProviders: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_4(ptr, pdwProviders))
    fun Finish_GetCount(pdwProviders: CValuesRef<*>?): Int = memScoped { Finish_GetCount(pdwProviders?.getPointer(this)) }
    fun Begin_GetAt(dwProvider: UInt, pProvGuid: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_5(ptr, dwProvider, pProvGuid))
    fun Begin_GetAt(dwProvider: UInt, pProvGuid: CValuesRef<*>?): Int = memScoped { Begin_GetAt(dwProvider, pProvGuid?.getPointer(this)) }
    fun Finish_GetAt(pProvGuid: CPointer<*>?, ppIdentityProvider: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_6(ptr, pProvGuid, ppIdentityProvider))
    fun Finish_GetAt(pProvGuid: CValuesRef<*>?, ppIdentityProvider: CValuesRef<*>?): Int = memScoped { Finish_GetAt(pProvGuid?.getPointer(this), ppIdentityProvider?.getPointer(this)) }
    fun Begin_AddToCache(lpszUniqueID: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_7(ptr, lpszUniqueID, ProviderGUID))
    fun Begin_AddToCache(lpszUniqueID: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { Begin_AddToCache(lpszUniqueID?.getPointer(this), ProviderGUID?.getPointer(this)) }
    fun Finish_AddToCache(): Int = checkHresult(abiAsyncIIdentityStore_8(ptr))
    fun Begin_ConvertToSid(lpszUniqueID: CPointer<*>?, ProviderGUID: CPointer<*>?, cbSid: UShort, pSid: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_9(ptr, lpszUniqueID, ProviderGUID, cbSid, pSid))
    fun Begin_ConvertToSid(lpszUniqueID: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?, cbSid: UShort, pSid: CValuesRef<*>?): Int = memScoped { Begin_ConvertToSid(lpszUniqueID?.getPointer(this), ProviderGUID?.getPointer(this), cbSid, pSid?.getPointer(this)) }
    fun Finish_ConvertToSid(pSid: CPointer<*>?, pcbRequiredSid: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_10(ptr, pSid, pcbRequiredSid))
    fun Finish_ConvertToSid(pSid: CValuesRef<*>?, pcbRequiredSid: CValuesRef<*>?): Int = memScoped { Finish_ConvertToSid(pSid?.getPointer(this), pcbRequiredSid?.getPointer(this)) }
    fun Begin_EnumerateIdentities(eIdentityType: Int, pFilterkey: CPointer<*>?, pFilterPropVarValue: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_11(ptr, eIdentityType, pFilterkey, pFilterPropVarValue))
    fun Begin_EnumerateIdentities(eIdentityType: Int, pFilterkey: CValuesRef<*>?, pFilterPropVarValue: CValuesRef<*>?): Int = memScoped { Begin_EnumerateIdentities(eIdentityType, pFilterkey?.getPointer(this), pFilterPropVarValue?.getPointer(this)) }
    fun Finish_EnumerateIdentities(ppIdentityEnum: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStore_12(ptr, ppIdentityEnum))
    fun Finish_EnumerateIdentities(ppIdentityEnum: CValuesRef<*>?): Int = memScoped { Finish_EnumerateIdentities(ppIdentityEnum?.getPointer(this)) }
    fun Begin_Reset(): Int = checkHresult(abiAsyncIIdentityStore_13(ptr))
    fun Finish_Reset(): Int = checkHresult(abiAsyncIIdentityStore_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeefa1616u, 0x48deu, 0x4872u, 0xaa646e6206535a51uL)
    }
}

interface AsyncIIdentityStoreImpl {
    fun Begin_GetCount(): Int
    fun Finish_GetCount(pdwProviders: COpaquePointer?): Int
    fun Begin_GetAt(dwProvider: UInt, pProvGuid: COpaquePointer?): Int
    fun Finish_GetAt(pProvGuid: COpaquePointer?, ppIdentityProvider: COpaquePointer?): Int
    fun Begin_AddToCache(lpszUniqueID: COpaquePointer?, ProviderGUID: COpaquePointer?): Int
    fun Finish_AddToCache(): Int
    fun Begin_ConvertToSid(lpszUniqueID: COpaquePointer?, ProviderGUID: COpaquePointer?, cbSid: UShort, pSid: COpaquePointer?): Int
    fun Finish_ConvertToSid(pSid: COpaquePointer?, pcbRequiredSid: COpaquePointer?): Int
    fun Begin_EnumerateIdentities(eIdentityType: Int, pFilterkey: COpaquePointer?, pFilterPropVarValue: COpaquePointer?): Int
    fun Finish_EnumerateIdentities(ppIdentityEnum: COpaquePointer?): Int
    fun Begin_Reset(): Int
    fun Finish_Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeefa1616u, 0x48deu, 0x4872u, 0xaa646e6206535a51uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeefa1616u, 0x48deu, 0x4872u, 0xaa646e6206535a51uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_GetCount() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_AddToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_AddToCache() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UShort, a3: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_ConvertToSid(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_ConvertToSid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_EnumerateIdentities(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_EnumerateIdentities(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Begin_Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreImpl).Finish_Reset() } },
            ))
        }
    }
}

private fun abiAsyncIIdentityStoreEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiAsyncIIdentityStoreEx_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIIdentityStoreEx_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIIdentityStoreEx_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIIdentityStoreEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_CreateConnectedIdentity(LocalName: CPointer<*>?, ConnectedName: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStoreEx_3(ptr, LocalName, ConnectedName, ProviderGUID))
    fun Begin_CreateConnectedIdentity(LocalName: CValuesRef<*>?, ConnectedName: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { Begin_CreateConnectedIdentity(LocalName?.getPointer(this), ConnectedName?.getPointer(this), ProviderGUID?.getPointer(this)) }
    fun Finish_CreateConnectedIdentity(): Int = checkHresult(abiAsyncIIdentityStoreEx_4(ptr))
    fun Begin_DeleteConnectedIdentity(ConnectedName: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiAsyncIIdentityStoreEx_5(ptr, ConnectedName, ProviderGUID))
    fun Begin_DeleteConnectedIdentity(ConnectedName: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { Begin_DeleteConnectedIdentity(ConnectedName?.getPointer(this), ProviderGUID?.getPointer(this)) }
    fun Finish_DeleteConnectedIdentity(): Int = checkHresult(abiAsyncIIdentityStoreEx_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfca3af9au, 0x8a07u, 0x4eaeu, 0x8632ec3de658a36auL)
    }
}

interface AsyncIIdentityStoreExImpl {
    fun Begin_CreateConnectedIdentity(LocalName: COpaquePointer?, ConnectedName: COpaquePointer?, ProviderGUID: COpaquePointer?): Int
    fun Finish_CreateConnectedIdentity(): Int
    fun Begin_DeleteConnectedIdentity(ConnectedName: COpaquePointer?, ProviderGUID: COpaquePointer?): Int
    fun Finish_DeleteConnectedIdentity(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfca3af9au, 0x8a07u, 0x4eaeu, 0x8632ec3de658a36auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfca3af9au, 0x8a07u, 0x4eaeu, 0x8632ec3de658a36auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreExImpl).Begin_CreateConnectedIdentity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreExImpl).Finish_CreateConnectedIdentity() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreExImpl).Begin_DeleteConnectedIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIIdentityStoreExImpl).Finish_DeleteConnectedIdentity() } },
            ))
        }
    }
}

val CIdentityProfileHandler: CValue<GUID> get() = guidOf(0xecf5bf46u, 0xe3b6u, 0x449au, 0xb56b43f58f867814uL)

val CoClassIdentityStore: CValue<GUID> get() = guidOf(0x30d49246u, 0xd217u, 0x465fu, 0xb00bac9ddd652eb7uL)

private fun abiIAssociatedIdentityProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAssociatedIdentityProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAssociatedIdentityProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAssociatedIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssociateIdentity(hwndParent: CPointer<*>?, ppPropertyStore: CPointer<*>?): Int = checkHresult(abiIAssociatedIdentityProvider_3(ptr, hwndParent, ppPropertyStore))
    fun AssociateIdentity(hwndParent: CValuesRef<*>?, ppPropertyStore: CValuesRef<*>?): Int = memScoped { AssociateIdentity(hwndParent?.getPointer(this), ppPropertyStore?.getPointer(this)) }
    fun DisassociateIdentity(hwndParent: CPointer<*>?, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiIAssociatedIdentityProvider_4(ptr, hwndParent, lpszUniqueID))
    fun DisassociateIdentity(hwndParent: CValuesRef<*>?, lpszUniqueID: CValuesRef<*>?): Int = memScoped { DisassociateIdentity(hwndParent?.getPointer(this), lpszUniqueID?.getPointer(this)) }
    fun ChangeCredential(hwndParent: CPointer<*>?, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiIAssociatedIdentityProvider_5(ptr, hwndParent, lpszUniqueID))
    fun ChangeCredential(hwndParent: CValuesRef<*>?, lpszUniqueID: CValuesRef<*>?): Int = memScoped { ChangeCredential(hwndParent?.getPointer(this), lpszUniqueID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af066b3u, 0x4cbbu, 0x4cbau, 0xa798204b6af68cc0uL)
    }
}

interface IAssociatedIdentityProviderImpl {
    fun AssociateIdentity(hwndParent: COpaquePointer?, ppPropertyStore: COpaquePointer?): Int
    fun DisassociateIdentity(hwndParent: COpaquePointer?, lpszUniqueID: COpaquePointer?): Int
    fun ChangeCredential(hwndParent: COpaquePointer?, lpszUniqueID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2af066b3u, 0x4cbbu, 0x4cbau, 0xa798204b6af68cc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2af066b3u, 0x4cbbu, 0x4cbau, 0xa798204b6af68cc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAssociatedIdentityProviderImpl).AssociateIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAssociatedIdentityProviderImpl).DisassociateIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAssociatedIdentityProviderImpl).ChangeCredential(a0, a1) } },
            ))
        }
    }
}

private fun abiIConnectedIdentityProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIConnectedIdentityProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIConnectedIdentityProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedIdentityProvider_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIConnectedIdentityProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConnectedIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectIdentity(AuthBuffer: CPointer<*>?, AuthBufferSize: UInt): Int = checkHresult(abiIConnectedIdentityProvider_3(ptr, AuthBuffer, AuthBufferSize))
    fun ConnectIdentity(AuthBuffer: CValuesRef<*>?, AuthBufferSize: UInt): Int = memScoped { ConnectIdentity(AuthBuffer?.getPointer(this), AuthBufferSize) }
    fun DisconnectIdentity(): Int = checkHresult(abiIConnectedIdentityProvider_4(ptr))
    fun IsConnected(Connected: CPointer<*>?): Int = checkHresult(abiIConnectedIdentityProvider_5(ptr, Connected))
    fun IsConnected(Connected: CValuesRef<*>?): Int = memScoped { IsConnected(Connected?.getPointer(this)) }
    fun GetUrl(Identifier: Int, Context: CPointer<*>?, PostData: CPointer<*>?, Url: CPointer<*>?): Int = checkHresult(abiIConnectedIdentityProvider_6(ptr, Identifier, Context, PostData, Url))
    fun GetUrl(Identifier: Int, Context: CValuesRef<*>?, PostData: CValuesRef<*>?, Url: CValuesRef<*>?): Int = memScoped { GetUrl(Identifier, Context?.getPointer(this), PostData?.getPointer(this), Url?.getPointer(this)) }
    fun GetAccountState(pState: CPointer<*>?): Int = checkHresult(abiIConnectedIdentityProvider_7(ptr, pState))
    fun GetAccountState(pState: CValuesRef<*>?): Int = memScoped { GetAccountState(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7417b54u, 0xe08cu, 0x429bu, 0x96c8678d1369ecb1uL)
    }
}

interface IConnectedIdentityProviderImpl {
    fun ConnectIdentity(AuthBuffer: COpaquePointer?, AuthBufferSize: UInt): Int
    fun DisconnectIdentity(): Int
    fun IsConnected(Connected: COpaquePointer?): Int
    fun GetUrl(Identifier: Int, Context: COpaquePointer?, PostData: COpaquePointer?, Url: COpaquePointer?): Int
    fun GetAccountState(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7417b54u, 0xe08cu, 0x429bu, 0x96c8678d1369ecb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7417b54u, 0xe08cu, 0x429bu, 0x96c8678d1369ecb1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IConnectedIdentityProviderImpl).ConnectIdentity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IConnectedIdentityProviderImpl).DisconnectIdentity() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectedIdentityProviderImpl).IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IConnectedIdentityProviderImpl).GetUrl(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConnectedIdentityProviderImpl).GetAccountState(a0) } },
            ))
        }
    }
}

typealias IDENTITY_TYPE = Int

const val IDENTITIES_ALL: Int = 0

const val IDENTITIES_ME_ONLY: Int = 1

typealias IDENTITY_URL = Int

const val IDENTITY_URL_CREATE_ACCOUNT_WIZARD: Int = 0

const val IDENTITY_URL_SIGN_IN_WIZARD: Int = 1

const val IDENTITY_URL_CHANGE_PASSWORD_WIZARD: Int = 2

const val IDENTITY_URL_IFEXISTS_WIZARD: Int = 3

const val IDENTITY_URL_ACCOUNT_SETTINGS: Int = 4

const val IDENTITY_URL_RESTORE_WIZARD: Int = 5

const val IDENTITY_URL_CONNECT_WIZARD: Int = 6

private fun abiIIdentityAdvise_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IIdentityAdvise(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: CPointer<*>?): Int = checkHresult(abiIIdentityAdvise_3(ptr, dwIdentityUpdateEvents, lpszUniqueID))
    fun IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: CValuesRef<*>?): Int = memScoped { IdentityUpdated(dwIdentityUpdateEvents, lpszUniqueID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e982fedu, 0xd14bu, 0x440cu, 0xb8d6bb386453d386uL)
    }
}

interface IIdentityAdviseImpl {
    fun IdentityUpdated(dwIdentityUpdateEvents: UInt, lpszUniqueID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e982fedu, 0xd14bu, 0x440cu, 0xb8d6bb386453d386uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e982fedu, 0xd14bu, 0x440cu, 0xb8d6bb386453d386uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IIdentityAdviseImpl).IdentityUpdated(a0, a1) } },
            ))
        }
    }
}

private fun abiIIdentityAuthentication_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIIdentityAuthentication_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IIdentityAuthentication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIdentityCredential(CredBuffer: CPointer<*>?, CredBufferLength: UInt): Int = checkHresult(abiIIdentityAuthentication_3(ptr, CredBuffer, CredBufferLength))
    fun SetIdentityCredential(CredBuffer: CValuesRef<*>?, CredBufferLength: UInt): Int = memScoped { SetIdentityCredential(CredBuffer?.getPointer(this), CredBufferLength) }
    fun ValidateIdentityCredential(CredBuffer: CPointer<*>?, CredBufferLength: UInt, ppIdentityProperties: CPointer<*>?): Int = checkHresult(abiIIdentityAuthentication_4(ptr, CredBuffer, CredBufferLength, ppIdentityProperties))
    fun ValidateIdentityCredential(CredBuffer: CValuesRef<*>?, CredBufferLength: UInt, ppIdentityProperties: CValuesRef<*>?): Int = memScoped { ValidateIdentityCredential(CredBuffer?.getPointer(this), CredBufferLength, ppIdentityProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7ef254u, 0x979fu, 0x43b5u, 0xb74e06e4eb7df0f9uL)
    }
}

interface IIdentityAuthenticationImpl {
    fun SetIdentityCredential(CredBuffer: COpaquePointer?, CredBufferLength: UInt): Int
    fun ValidateIdentityCredential(CredBuffer: COpaquePointer?, CredBufferLength: UInt, ppIdentityProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7ef254u, 0x979fu, 0x43b5u, 0xb74e06e4eb7df0f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e7ef254u, 0x979fu, 0x43b5u, 0xb74e06e4eb7df0f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IIdentityAuthenticationImpl).SetIdentityCredential(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIdentityAuthenticationImpl).ValidateIdentityCredential(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIIdentityProvider_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIIdentityProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIdentityProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdentityProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIdentityProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIdentityProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdentityProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIIdentityProvider_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IIdentityProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdentityEnum(eIdentityType: Int, pFilterkey: CPointer<*>?, pFilterPropVarValue: CPointer<*>?, ppIdentityEnum: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_3(ptr, eIdentityType, pFilterkey, pFilterPropVarValue, ppIdentityEnum))
    fun GetIdentityEnum(eIdentityType: Int, pFilterkey: CValuesRef<*>?, pFilterPropVarValue: CValuesRef<*>?, ppIdentityEnum: CValuesRef<*>?): Int = memScoped { GetIdentityEnum(eIdentityType, pFilterkey?.getPointer(this), pFilterPropVarValue?.getPointer(this), ppIdentityEnum?.getPointer(this)) }
    fun Create(lpszUserName: CPointer<*>?, ppPropertyStore: CPointer<*>?, pKeywordsToAdd: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_4(ptr, lpszUserName, ppPropertyStore, pKeywordsToAdd))
    fun Create(lpszUserName: CValuesRef<*>?, ppPropertyStore: CValuesRef<*>?, pKeywordsToAdd: CValuesRef<*>?): Int = memScoped { Create(lpszUserName?.getPointer(this), ppPropertyStore?.getPointer(this), pKeywordsToAdd?.getPointer(this)) }
    fun Import(pPropertyStore: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_5(ptr, pPropertyStore))
    fun Import(pPropertyStore: CValuesRef<*>?): Int = memScoped { Import(pPropertyStore?.getPointer(this)) }
    fun Delete(lpszUniqueID: CPointer<*>?, pKeywordsToDelete: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_6(ptr, lpszUniqueID, pKeywordsToDelete))
    fun Delete(lpszUniqueID: CValuesRef<*>?, pKeywordsToDelete: CValuesRef<*>?): Int = memScoped { Delete(lpszUniqueID?.getPointer(this), pKeywordsToDelete?.getPointer(this)) }
    fun FindByUniqueID(lpszUniqueID: CPointer<*>?, ppPropertyStore: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_7(ptr, lpszUniqueID, ppPropertyStore))
    fun FindByUniqueID(lpszUniqueID: CValuesRef<*>?, ppPropertyStore: CValuesRef<*>?): Int = memScoped { FindByUniqueID(lpszUniqueID?.getPointer(this), ppPropertyStore?.getPointer(this)) }
    fun GetProviderPropertyStore(ppPropertyStore: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_8(ptr, ppPropertyStore))
    fun GetProviderPropertyStore(ppPropertyStore: CValuesRef<*>?): Int = memScoped { GetProviderPropertyStore(ppPropertyStore?.getPointer(this)) }
    fun Advise(pIdentityAdvise: CPointer<*>?, dwIdentityUpdateEvents: UInt, pdwCookie: CPointer<*>?): Int = checkHresult(abiIIdentityProvider_9(ptr, pIdentityAdvise, dwIdentityUpdateEvents, pdwCookie))
    fun Advise(pIdentityAdvise: CValuesRef<*>?, dwIdentityUpdateEvents: UInt, pdwCookie: CValuesRef<*>?): Int = memScoped { Advise(pIdentityAdvise?.getPointer(this), dwIdentityUpdateEvents, pdwCookie?.getPointer(this)) }
    fun UnAdvise(dwCookie: UInt): Int = checkHresult(abiIIdentityProvider_10(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1b9e0cu, 0xe8bau, 0x4f55u, 0xa81bbce934b948f5uL)
    }
}

interface IIdentityProviderImpl {
    fun GetIdentityEnum(eIdentityType: Int, pFilterkey: COpaquePointer?, pFilterPropVarValue: COpaquePointer?, ppIdentityEnum: COpaquePointer?): Int
    fun Create(lpszUserName: COpaquePointer?, ppPropertyStore: COpaquePointer?, pKeywordsToAdd: COpaquePointer?): Int
    fun Import(pPropertyStore: COpaquePointer?): Int
    fun Delete(lpszUniqueID: COpaquePointer?, pKeywordsToDelete: COpaquePointer?): Int
    fun FindByUniqueID(lpszUniqueID: COpaquePointer?, ppPropertyStore: COpaquePointer?): Int
    fun GetProviderPropertyStore(ppPropertyStore: COpaquePointer?): Int
    fun Advise(pIdentityAdvise: COpaquePointer?, dwIdentityUpdateEvents: UInt, pdwCookie: COpaquePointer?): Int
    fun UnAdvise(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1b9e0cu, 0xe8bau, 0x4f55u, 0xa81bbce934b948f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1b9e0cu, 0xe8bau, 0x4f55u, 0xa81bbce934b948f5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).GetIdentityEnum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).Import(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).FindByUniqueID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).GetProviderPropertyStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IIdentityProviderImpl).Advise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IIdentityProviderImpl).UnAdvise(a0) } },
            ))
        }
    }
}

private fun abiIIdentityStore_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIdentityStore_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIIdentityStore_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIdentityStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UShort, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIIdentityStore_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIIdentityStore_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IIdentityStore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwProviders: CPointer<*>?): Int = checkHresult(abiIIdentityStore_3(ptr, pdwProviders))
    fun GetCount(pdwProviders: CValuesRef<*>?): Int = memScoped { GetCount(pdwProviders?.getPointer(this)) }
    fun GetAt(dwProvider: UInt, pProvGuid: CPointer<*>?, ppIdentityProvider: CPointer<*>?): Int = checkHresult(abiIIdentityStore_4(ptr, dwProvider, pProvGuid, ppIdentityProvider))
    fun GetAt(dwProvider: UInt, pProvGuid: CValuesRef<*>?, ppIdentityProvider: CValuesRef<*>?): Int = memScoped { GetAt(dwProvider, pProvGuid?.getPointer(this), ppIdentityProvider?.getPointer(this)) }
    fun AddToCache(lpszUniqueID: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiIIdentityStore_5(ptr, lpszUniqueID, ProviderGUID))
    fun AddToCache(lpszUniqueID: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { AddToCache(lpszUniqueID?.getPointer(this), ProviderGUID?.getPointer(this)) }
    fun ConvertToSid(lpszUniqueID: CPointer<*>?, ProviderGUID: CPointer<*>?, cbSid: UShort, pSid: CPointer<*>?, pcbRequiredSid: CPointer<*>?): Int = checkHresult(abiIIdentityStore_6(ptr, lpszUniqueID, ProviderGUID, cbSid, pSid, pcbRequiredSid))
    fun ConvertToSid(lpszUniqueID: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?, cbSid: UShort, pSid: CValuesRef<*>?, pcbRequiredSid: CValuesRef<*>?): Int = memScoped { ConvertToSid(lpszUniqueID?.getPointer(this), ProviderGUID?.getPointer(this), cbSid, pSid?.getPointer(this), pcbRequiredSid?.getPointer(this)) }
    fun EnumerateIdentities(eIdentityType: Int, pFilterkey: CPointer<*>?, pFilterPropVarValue: CPointer<*>?, ppIdentityEnum: CPointer<*>?): Int = checkHresult(abiIIdentityStore_7(ptr, eIdentityType, pFilterkey, pFilterPropVarValue, ppIdentityEnum))
    fun EnumerateIdentities(eIdentityType: Int, pFilterkey: CValuesRef<*>?, pFilterPropVarValue: CValuesRef<*>?, ppIdentityEnum: CValuesRef<*>?): Int = memScoped { EnumerateIdentities(eIdentityType, pFilterkey?.getPointer(this), pFilterPropVarValue?.getPointer(this), ppIdentityEnum?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIIdentityStore_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf586fa5u, 0x6f35u, 0x44f1u, 0xb209b38e169772ebuL)
    }
}

interface IIdentityStoreImpl {
    fun GetCount(pdwProviders: COpaquePointer?): Int
    fun GetAt(dwProvider: UInt, pProvGuid: COpaquePointer?, ppIdentityProvider: COpaquePointer?): Int
    fun AddToCache(lpszUniqueID: COpaquePointer?, ProviderGUID: COpaquePointer?): Int
    fun ConvertToSid(lpszUniqueID: COpaquePointer?, ProviderGUID: COpaquePointer?, cbSid: UShort, pSid: COpaquePointer?, pcbRequiredSid: COpaquePointer?): Int
    fun EnumerateIdentities(eIdentityType: Int, pFilterkey: COpaquePointer?, pFilterPropVarValue: COpaquePointer?, ppIdentityEnum: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf586fa5u, 0x6f35u, 0x44f1u, 0xb209b38e169772ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf586fa5u, 0x6f35u, 0x44f1u, 0xb209b38e169772ebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).AddToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UShort, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).ConvertToSid(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).EnumerateIdentities(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IIdentityStoreImpl).Reset() } },
            ))
        }
    }
}

private fun abiIIdentityStoreEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIdentityStoreEx_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IIdentityStoreEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateConnectedIdentity(LocalName: CPointer<*>?, ConnectedName: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiIIdentityStoreEx_3(ptr, LocalName, ConnectedName, ProviderGUID))
    fun CreateConnectedIdentity(LocalName: CValuesRef<*>?, ConnectedName: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { CreateConnectedIdentity(LocalName?.getPointer(this), ConnectedName?.getPointer(this), ProviderGUID?.getPointer(this)) }
    fun DeleteConnectedIdentity(ConnectedName: CPointer<*>?, ProviderGUID: CPointer<*>?): Int = checkHresult(abiIIdentityStoreEx_4(ptr, ConnectedName, ProviderGUID))
    fun DeleteConnectedIdentity(ConnectedName: CValuesRef<*>?, ProviderGUID: CValuesRef<*>?): Int = memScoped { DeleteConnectedIdentity(ConnectedName?.getPointer(this), ProviderGUID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9f9eb98u, 0x8f7fu, 0x4e38u, 0x95776980114ce32buL)
    }
}

interface IIdentityStoreExImpl {
    fun CreateConnectedIdentity(LocalName: COpaquePointer?, ConnectedName: COpaquePointer?, ProviderGUID: COpaquePointer?): Int
    fun DeleteConnectedIdentity(ConnectedName: COpaquePointer?, ProviderGUID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9f9eb98u, 0x8f7fu, 0x4e38u, 0x95776980114ce32buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9f9eb98u, 0x8f7fu, 0x4e38u, 0x95776980114ce32buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IIdentityStoreExImpl).CreateConnectedIdentity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IIdentityStoreExImpl).DeleteConnectedIdentity(a0, a1) } },
            ))
        }
    }
}

typealias IdentityUpdateEvent = Int

const val IDENTITY_ASSOCIATED: Int = 1

const val IDENTITY_DISASSOCIATED: Int = 2

const val IDENTITY_CREATED: Int = 4

const val IDENTITY_IMPORTED: Int = 8

const val IDENTITY_DELETED: Int = 16

const val IDENTITY_PROPCHANGED: Int = 32

const val IDENTITY_CONNECTED: Int = 64

const val IDENTITY_DISCONNECTED: Int = 128

