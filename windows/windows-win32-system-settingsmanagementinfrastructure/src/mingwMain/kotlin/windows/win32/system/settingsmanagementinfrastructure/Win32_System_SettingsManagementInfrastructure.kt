@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.settingsmanagementinfrastructure

import kotlinx.cinterop.*
import windows.runtime.*

const val WCM_SETTINGS_ID_NAME: String = "name"

const val WCM_SETTINGS_ID_VERSION: String = "version"

const val WCM_SETTINGS_ID_LANGUAGE: String = "language"

const val WCM_SETTINGS_ID_ARCHITECTURE: String = "architecture"

const val WCM_SETTINGS_ID_TOKEN: String = "token"

const val WCM_SETTINGS_ID_URI: String = "uri"

const val WCM_SETTINGS_ID_VERSION_SCOPE: String = "versionScope"

const val WCM_SETTINGS_ID_FLAG_REFERENCE: UInt = 0x0u

const val WCM_SETTINGS_ID_FLAG_DEFINITION: UInt = 0x1u

const val LINK_STORE_TO_ENGINE_INSTANCE: UInt = 0x1u

const val LIMITED_VALIDATION_MODE: UInt = 0x1u

const val WCM_E_INTERNALERROR: Int = -2145255424

const val WCM_E_STATENODENOTFOUND: Int = -2145255423

const val WCM_E_STATENODENOTALLOWED: Int = -2145255422

const val WCM_E_ATTRIBUTENOTFOUND: Int = -2145255421

const val WCM_E_ATTRIBUTENOTALLOWED: Int = -2145255420

const val WCM_E_INVALIDVALUE: Int = -2145255419

const val WCM_E_INVALIDVALUEFORMAT: Int = -2145255418

const val WCM_E_TYPENOTSPECIFIED: Int = -2145255417

const val WCM_E_INVALIDDATATYPE: Int = -2145255416

const val WCM_E_NOTPOSITIONED: Int = -2145255415

const val WCM_E_READONLYITEM: Int = -2145255414

const val WCM_E_INVALIDPATH: Int = -2145255413

const val WCM_E_WRONGESCAPESTRING: Int = -2145255412

const val WCM_E_INVALIDVERSIONFORMAT: Int = -2145255411

const val WCM_E_INVALIDLANGUAGEFORMAT: Int = -2145255410

const val WCM_E_KEYNOTCHANGEABLE: Int = -2145255409

const val WCM_E_EXPRESSIONNOTFOUND: Int = -2145255408

const val WCM_E_SUBSTITUTIONNOTFOUND: Int = -2145255407

const val WCM_E_USERALREADYREGISTERED: Int = -2145255406

const val WCM_E_USERNOTFOUND: Int = -2145255405

const val WCM_E_NAMESPACENOTFOUND: Int = -2145255404

const val WCM_E_NAMESPACEALREADYREGISTERED: Int = -2145255403

const val WCM_E_STORECORRUPTED: Int = -2145255402

const val WCM_E_INVALIDEXPRESSIONSYNTAX: Int = -2145255401

const val WCM_E_NOTIFICATIONNOTFOUND: Int = -2145255400

const val WCM_E_CONFLICTINGASSERTION: Int = -2145255399

const val WCM_E_ASSERTIONFAILED: Int = -2145255398

const val WCM_E_DUPLICATENAME: Int = -2145255397

const val WCM_E_INVALIDKEY: Int = -2145255396

const val WCM_E_INVALIDSTREAM: Int = -2145255395

const val WCM_E_HANDLERNOTFOUND: Int = -2145255394

const val WCM_E_INVALIDHANDLERSYNTAX: Int = -2145255393

const val WCM_E_VALIDATIONFAILED: Int = -2145255392

const val WCM_E_RESTRICTIONFAILED: Int = -2145255391

const val WCM_E_MANIFESTCOMPILATIONFAILED: Int = -2145255390

const val WCM_E_CYCLICREFERENCE: Int = -2145255389

const val WCM_E_MIXTYPEASSERTION: Int = -2145255388

const val WCM_E_NOTSUPPORTEDFUNCTION: Int = -2145255387

const val WCM_E_VALUETOOBIG: Int = -2145255386

const val WCM_E_INVALIDATTRIBUTECOMBINATION: Int = -2145255385

const val WCM_E_ABORTOPERATION: Int = -2145255384

const val WCM_E_MISSINGCONFIGURATION: Int = -2145255383

const val WCM_E_INVALIDPROCESSORFORMAT: Int = -2145255382

const val WCM_E_SOURCEMANEMPTYVALUE: Int = -2145255381

const val WCM_S_INTERNALERROR: Int = 2232320

const val WCM_S_ATTRIBUTENOTFOUND: Int = 2232321

const val WCM_S_LEGACYSETTINGWARNING: Int = 2232322

const val WCM_S_INVALIDATTRIBUTECOMBINATION: Int = 2232324

const val WCM_S_ATTRIBUTENOTALLOWED: Int = 2232325

const val WCM_S_NAMESPACENOTFOUND: Int = 2232326

const val WCM_E_UNKNOWNRESULT: Int = -2145251325

private fun abiIItemEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIItemEnumerator_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IItemEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Current(Item: CPointer<*>?): Int = checkHresult(abiIItemEnumerator_3(ptr, Item))
    fun Current(Item: CValuesRef<*>?): Int = memScoped { Current(Item?.getPointer(this)) }
    fun MoveNext(ItemValid: CPointer<*>?): Int = checkHresult(abiIItemEnumerator_4(ptr, ItemValid))
    fun MoveNext(ItemValid: CValuesRef<*>?): Int = memScoped { MoveNext(ItemValid?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIItemEnumerator_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb7u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface IItemEnumeratorImpl {
    fun Current(Item: COpaquePointer?): Int
    fun MoveNext(ItemValid: COpaquePointer?): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb7u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bb7u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IItemEnumeratorImpl).Current(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IItemEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IItemEnumeratorImpl).Reset() } },
            ))
        }
    }
}

private fun abiISettingsContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISettingsContext_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsContext_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISettingsContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISettingsContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Serialize(pStream: CPointer<*>?, pTarget: CPointer<*>?): Int = checkHresult(abiISettingsContext_3(ptr, pStream, pTarget))
    fun Serialize(pStream: CValuesRef<*>?, pTarget: CValuesRef<*>?): Int = memScoped { Serialize(pStream?.getPointer(this), pTarget?.getPointer(this)) }
    fun Deserialize(pStream: CPointer<*>?, pTarget: CPointer<*>?, pppResults: CPointer<*>?, pcResultCount: CPointer<*>?): Int = checkHresult(abiISettingsContext_4(ptr, pStream, pTarget, pppResults, pcResultCount))
    fun Deserialize(pStream: CValuesRef<*>?, pTarget: CValuesRef<*>?, pppResults: CValuesRef<*>?, pcResultCount: CValuesRef<*>?): Int = memScoped { Deserialize(pStream?.getPointer(this), pTarget?.getPointer(this), pppResults?.getPointer(this), pcResultCount?.getPointer(this)) }
    fun SetUserData(pUserData: CPointer<*>?): Int = checkHresult(abiISettingsContext_5(ptr, pUserData))
    fun SetUserData(pUserData: CValuesRef<*>?): Int = memScoped { SetUserData(pUserData?.getPointer(this)) }
    fun GetUserData(pUserData: CPointer<*>?): Int = checkHresult(abiISettingsContext_6(ptr, pUserData))
    fun GetUserData(pUserData: CValuesRef<*>?): Int = memScoped { GetUserData(pUserData?.getPointer(this)) }
    fun GetNamespaces(ppNamespaceIds: CPointer<*>?): Int = checkHresult(abiISettingsContext_7(ptr, ppNamespaceIds))
    fun GetNamespaces(ppNamespaceIds: CValuesRef<*>?): Int = memScoped { GetNamespaces(ppNamespaceIds?.getPointer(this)) }
    fun GetStoredSettings(pIdentity: CPointer<*>?, ppAddedSettings: CPointer<*>?, ppModifiedSettings: CPointer<*>?, ppDeletedSettings: CPointer<*>?): Int = checkHresult(abiISettingsContext_8(ptr, pIdentity, ppAddedSettings, ppModifiedSettings, ppDeletedSettings))
    fun GetStoredSettings(pIdentity: CValuesRef<*>?, ppAddedSettings: CValuesRef<*>?, ppModifiedSettings: CValuesRef<*>?, ppDeletedSettings: CValuesRef<*>?): Int = memScoped { GetStoredSettings(pIdentity?.getPointer(this), ppAddedSettings?.getPointer(this), ppModifiedSettings?.getPointer(this), ppDeletedSettings?.getPointer(this)) }
    fun RevertSetting(pIdentity: CPointer<*>?, pwzSetting: CPointer<*>?): Int = checkHresult(abiISettingsContext_9(ptr, pIdentity, pwzSetting))
    fun RevertSetting(pIdentity: CValuesRef<*>?, pwzSetting: CValuesRef<*>?): Int = memScoped { RevertSetting(pIdentity?.getPointer(this), pwzSetting?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbdu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsContextImpl {
    fun Serialize(pStream: COpaquePointer?, pTarget: COpaquePointer?): Int
    fun Deserialize(pStream: COpaquePointer?, pTarget: COpaquePointer?, pppResults: COpaquePointer?, pcResultCount: COpaquePointer?): Int
    fun SetUserData(pUserData: COpaquePointer?): Int
    fun GetUserData(pUserData: COpaquePointer?): Int
    fun GetNamespaces(ppNamespaceIds: COpaquePointer?): Int
    fun GetStoredSettings(pIdentity: COpaquePointer?, ppAddedSettings: COpaquePointer?, ppModifiedSettings: COpaquePointer?, ppDeletedSettings: COpaquePointer?): Int
    fun RevertSetting(pIdentity: COpaquePointer?, pwzSetting: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbdu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bbdu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).Deserialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).SetUserData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).GetUserData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).GetNamespaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).GetStoredSettings(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsContextImpl).RevertSetting(a0, a1) } },
            ))
        }
    }
}

private fun abiISettingsEngine_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISettingsEngine_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISettingsEngine_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISettingsEngine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsEngine_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISettingsEngine_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISettingsEngine_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISettingsEngine_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiISettingsEngine_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsEngine_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISettingsEngine_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISettingsEngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNamespaces(Flags: Int, Reserved: CPointer<*>?, Namespaces: CPointer<*>?): Int = checkHresult(abiISettingsEngine_3(ptr, Flags, Reserved, Namespaces))
    fun GetNamespaces(Flags: Int, Reserved: CValuesRef<*>?, Namespaces: CValuesRef<*>?): Int = memScoped { GetNamespaces(Flags, Reserved?.getPointer(this), Namespaces?.getPointer(this)) }
    fun GetNamespace(SettingsID: CPointer<*>?, Access: Int, Reserved: CPointer<*>?, NamespaceItem: CPointer<*>?): Int = checkHresult(abiISettingsEngine_4(ptr, SettingsID, Access, Reserved, NamespaceItem))
    fun GetNamespace(SettingsID: CValuesRef<*>?, Access: Int, Reserved: CValuesRef<*>?, NamespaceItem: CValuesRef<*>?): Int = memScoped { GetNamespace(SettingsID?.getPointer(this), Access, Reserved?.getPointer(this), NamespaceItem?.getPointer(this)) }
    fun GetErrorDescription(HResult: Int, Message: CPointer<*>?): Int = checkHresult(abiISettingsEngine_5(ptr, HResult, Message))
    fun GetErrorDescription(HResult: Int, Message: CValuesRef<*>?): Int = memScoped { GetErrorDescription(HResult, Message?.getPointer(this)) }
    fun CreateSettingsIdentity(SettingsID: CPointer<*>?): Int = checkHresult(abiISettingsEngine_6(ptr, SettingsID))
    fun CreateSettingsIdentity(SettingsID: CValuesRef<*>?): Int = memScoped { CreateSettingsIdentity(SettingsID?.getPointer(this)) }
    fun GetStoreStatus(Reserved: CPointer<*>?, Status: CPointer<*>?): Int = checkHresult(abiISettingsEngine_7(ptr, Reserved, Status))
    fun GetStoreStatus(Reserved: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { GetStoreStatus(Reserved?.getPointer(this), Status?.getPointer(this)) }
    fun LoadStore(Flags: UInt): Int = checkHresult(abiISettingsEngine_8(ptr, Flags))
    fun UnloadStore(Reserved: CPointer<*>?): Int = checkHresult(abiISettingsEngine_9(ptr, Reserved))
    fun UnloadStore(Reserved: CValuesRef<*>?): Int = memScoped { UnloadStore(Reserved?.getPointer(this)) }
    fun RegisterNamespace(SettingsID: CPointer<*>?, Stream: CPointer<*>?, PushSettings: Int, Results: CPointer<*>?): Int = checkHresult(abiISettingsEngine_10(ptr, SettingsID, Stream, PushSettings, Results))
    fun RegisterNamespace(SettingsID: CValuesRef<*>?, Stream: CValuesRef<*>?, PushSettings: Int, Results: CValuesRef<*>?): Int = memScoped { RegisterNamespace(SettingsID?.getPointer(this), Stream?.getPointer(this), PushSettings, Results?.getPointer(this)) }
    fun UnregisterNamespace(SettingsID: CPointer<*>?, RemoveSettings: Int): Int = checkHresult(abiISettingsEngine_11(ptr, SettingsID, RemoveSettings))
    fun UnregisterNamespace(SettingsID: CValuesRef<*>?, RemoveSettings: Int): Int = memScoped { UnregisterNamespace(SettingsID?.getPointer(this), RemoveSettings) }
    fun CreateTargetInfo(Target: CPointer<*>?): Int = checkHresult(abiISettingsEngine_12(ptr, Target))
    fun CreateTargetInfo(Target: CValuesRef<*>?): Int = memScoped { CreateTargetInfo(Target?.getPointer(this)) }
    fun GetTargetInfo(Target: CPointer<*>?): Int = checkHresult(abiISettingsEngine_13(ptr, Target))
    fun GetTargetInfo(Target: CValuesRef<*>?): Int = memScoped { GetTargetInfo(Target?.getPointer(this)) }
    fun SetTargetInfo(Target: CPointer<*>?): Int = checkHresult(abiISettingsEngine_14(ptr, Target))
    fun SetTargetInfo(Target: CValuesRef<*>?): Int = memScoped { SetTargetInfo(Target?.getPointer(this)) }
    fun CreateSettingsContext(Flags: UInt, Reserved: CPointer<*>?, SettingsContext: CPointer<*>?): Int = checkHresult(abiISettingsEngine_15(ptr, Flags, Reserved, SettingsContext))
    fun CreateSettingsContext(Flags: UInt, Reserved: CValuesRef<*>?, SettingsContext: CValuesRef<*>?): Int = memScoped { CreateSettingsContext(Flags, Reserved?.getPointer(this), SettingsContext?.getPointer(this)) }
    fun SetSettingsContext(SettingsContext: CPointer<*>?): Int = checkHresult(abiISettingsEngine_16(ptr, SettingsContext))
    fun SetSettingsContext(SettingsContext: CValuesRef<*>?): Int = memScoped { SetSettingsContext(SettingsContext?.getPointer(this)) }
    fun ApplySettingsContext(SettingsContext: CPointer<*>?, pppwzIdentities: CPointer<*>?, pcIdentities: CPointer<*>?): Int = checkHresult(abiISettingsEngine_17(ptr, SettingsContext, pppwzIdentities, pcIdentities))
    fun ApplySettingsContext(SettingsContext: CValuesRef<*>?, pppwzIdentities: CValuesRef<*>?, pcIdentities: CValuesRef<*>?): Int = memScoped { ApplySettingsContext(SettingsContext?.getPointer(this), pppwzIdentities?.getPointer(this), pcIdentities?.getPointer(this)) }
    fun GetSettingsContext(SettingsContext: CPointer<*>?): Int = checkHresult(abiISettingsEngine_18(ptr, SettingsContext))
    fun GetSettingsContext(SettingsContext: CValuesRef<*>?): Int = memScoped { GetSettingsContext(SettingsContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb9u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsEngineImpl {
    fun GetNamespaces(Flags: Int, Reserved: COpaquePointer?, Namespaces: COpaquePointer?): Int
    fun GetNamespace(SettingsID: COpaquePointer?, Access: Int, Reserved: COpaquePointer?, NamespaceItem: COpaquePointer?): Int
    fun GetErrorDescription(HResult: Int, Message: COpaquePointer?): Int
    fun CreateSettingsIdentity(SettingsID: COpaquePointer?): Int
    fun GetStoreStatus(Reserved: COpaquePointer?, Status: COpaquePointer?): Int
    fun LoadStore(Flags: UInt): Int
    fun UnloadStore(Reserved: COpaquePointer?): Int
    fun RegisterNamespace(SettingsID: COpaquePointer?, Stream: COpaquePointer?, PushSettings: Int, Results: COpaquePointer?): Int
    fun UnregisterNamespace(SettingsID: COpaquePointer?, RemoveSettings: Int): Int
    fun CreateTargetInfo(Target: COpaquePointer?): Int
    fun GetTargetInfo(Target: COpaquePointer?): Int
    fun SetTargetInfo(Target: COpaquePointer?): Int
    fun CreateSettingsContext(Flags: UInt, Reserved: COpaquePointer?, SettingsContext: COpaquePointer?): Int
    fun SetSettingsContext(SettingsContext: COpaquePointer?): Int
    fun ApplySettingsContext(SettingsContext: COpaquePointer?, pppwzIdentities: COpaquePointer?, pcIdentities: COpaquePointer?): Int
    fun GetSettingsContext(SettingsContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb9u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bb9u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetNamespaces(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetNamespace(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetErrorDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).CreateSettingsIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetStoreStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISettingsEngineImpl).LoadStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).UnloadStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).RegisterNamespace(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISettingsEngineImpl).UnregisterNamespace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).CreateTargetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetTargetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).SetTargetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).CreateSettingsContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).SetSettingsContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).ApplySettingsContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsEngineImpl).GetSettingsContext(a0) } },
            ))
        }
    }
}

private fun abiISettingsIdentity_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISettingsIdentity_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISettingsIdentity_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsIdentity_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISettingsIdentity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAttribute(Reserved: CPointer<*>?, Name: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISettingsIdentity_3(ptr, Reserved, Name, Value))
    fun GetAttribute(Reserved: CValuesRef<*>?, Name: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetAttribute(Reserved?.getPointer(this), Name?.getPointer(this), Value?.getPointer(this)) }
    fun SetAttribute(Reserved: CPointer<*>?, Name: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISettingsIdentity_4(ptr, Reserved, Name, Value))
    fun SetAttribute(Reserved: CValuesRef<*>?, Name: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetAttribute(Reserved?.getPointer(this), Name?.getPointer(this), Value?.getPointer(this)) }
    fun GetFlags(Flags: CPointer<*>?): Int = checkHresult(abiISettingsIdentity_5(ptr, Flags))
    fun GetFlags(Flags: CValuesRef<*>?): Int = memScoped { GetFlags(Flags?.getPointer(this)) }
    fun SetFlags(Flags: UInt): Int = checkHresult(abiISettingsIdentity_6(ptr, Flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb6u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsIdentityImpl {
    fun GetAttribute(Reserved: COpaquePointer?, Name: COpaquePointer?, Value: COpaquePointer?): Int
    fun SetAttribute(Reserved: COpaquePointer?, Name: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetFlags(Flags: COpaquePointer?): Int
    fun SetFlags(Flags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb6u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bb6u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISettingsIdentityImpl).GetAttribute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISettingsIdentityImpl).SetAttribute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsIdentityImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISettingsIdentityImpl).SetFlags(a0) } },
            ))
        }
    }
}

private fun abiISettingsItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiISettingsItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsItem_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISettingsItem_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISettingsItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(Name: CPointer<*>?): Int = checkHresult(abiISettingsItem_3(ptr, Name))
    fun GetName(Name: CValuesRef<*>?): Int = memScoped { GetName(Name?.getPointer(this)) }
    fun GetValue(Value: CPointer<*>?): Int = checkHresult(abiISettingsItem_4(ptr, Value))
    fun GetValue(Value: CValuesRef<*>?): Int = memScoped { GetValue(Value?.getPointer(this)) }
    fun SetValue(Value: CPointer<*>?): Int = checkHresult(abiISettingsItem_5(ptr, Value))
    fun SetValue(Value: CValuesRef<*>?): Int = memScoped { SetValue(Value?.getPointer(this)) }
    fun GetSettingType(Type: CPointer<*>?): Int = checkHresult(abiISettingsItem_6(ptr, Type))
    fun GetSettingType(Type: CValuesRef<*>?): Int = memScoped { GetSettingType(Type?.getPointer(this)) }
    fun GetDataType(Type: CPointer<*>?): Int = checkHresult(abiISettingsItem_7(ptr, Type))
    fun GetDataType(Type: CValuesRef<*>?): Int = memScoped { GetDataType(Type?.getPointer(this)) }
    fun GetValueRaw(Data: CPointer<*>?, DataSize: CPointer<*>?): Int = checkHresult(abiISettingsItem_8(ptr, Data, DataSize))
    fun GetValueRaw(Data: CValuesRef<*>?, DataSize: CValuesRef<*>?): Int = memScoped { GetValueRaw(Data?.getPointer(this), DataSize?.getPointer(this)) }
    fun SetValueRaw(DataType: Int, Data: CPointer<*>?, DataSize: UInt): Int = checkHresult(abiISettingsItem_9(ptr, DataType, Data, DataSize))
    fun SetValueRaw(DataType: Int, Data: CValuesRef<*>?, DataSize: UInt): Int = memScoped { SetValueRaw(DataType, Data?.getPointer(this), DataSize) }
    fun HasChild(ItemHasChild: CPointer<*>?): Int = checkHresult(abiISettingsItem_10(ptr, ItemHasChild))
    fun HasChild(ItemHasChild: CValuesRef<*>?): Int = memScoped { HasChild(ItemHasChild?.getPointer(this)) }
    fun Children(Children: CPointer<*>?): Int = checkHresult(abiISettingsItem_11(ptr, Children))
    fun Children(Children: CValuesRef<*>?): Int = memScoped { Children(Children?.getPointer(this)) }
    fun GetChild(Name: CPointer<*>?, Child: CPointer<*>?): Int = checkHresult(abiISettingsItem_12(ptr, Name, Child))
    fun GetChild(Name: CValuesRef<*>?, Child: CValuesRef<*>?): Int = memScoped { GetChild(Name?.getPointer(this), Child?.getPointer(this)) }
    fun GetSettingByPath(Path: CPointer<*>?, Setting: CPointer<*>?): Int = checkHresult(abiISettingsItem_13(ptr, Path, Setting))
    fun GetSettingByPath(Path: CValuesRef<*>?, Setting: CValuesRef<*>?): Int = memScoped { GetSettingByPath(Path?.getPointer(this), Setting?.getPointer(this)) }
    fun CreateSettingByPath(Path: CPointer<*>?, Setting: CPointer<*>?): Int = checkHresult(abiISettingsItem_14(ptr, Path, Setting))
    fun CreateSettingByPath(Path: CValuesRef<*>?, Setting: CValuesRef<*>?): Int = memScoped { CreateSettingByPath(Path?.getPointer(this), Setting?.getPointer(this)) }
    fun RemoveSettingByPath(Path: CPointer<*>?): Int = checkHresult(abiISettingsItem_15(ptr, Path))
    fun RemoveSettingByPath(Path: CValuesRef<*>?): Int = memScoped { RemoveSettingByPath(Path?.getPointer(this)) }
    fun GetListKeyInformation(KeyName: CPointer<*>?, DataType: CPointer<*>?): Int = checkHresult(abiISettingsItem_16(ptr, KeyName, DataType))
    fun GetListKeyInformation(KeyName: CValuesRef<*>?, DataType: CValuesRef<*>?): Int = memScoped { GetListKeyInformation(KeyName?.getPointer(this), DataType?.getPointer(this)) }
    fun CreateListElement(KeyData: CPointer<*>?, Child: CPointer<*>?): Int = checkHresult(abiISettingsItem_17(ptr, KeyData, Child))
    fun CreateListElement(KeyData: CValuesRef<*>?, Child: CValuesRef<*>?): Int = memScoped { CreateListElement(KeyData?.getPointer(this), Child?.getPointer(this)) }
    fun RemoveListElement(ElementName: CPointer<*>?): Int = checkHresult(abiISettingsItem_18(ptr, ElementName))
    fun RemoveListElement(ElementName: CValuesRef<*>?): Int = memScoped { RemoveListElement(ElementName?.getPointer(this)) }
    fun Attributes(Attributes: CPointer<*>?): Int = checkHresult(abiISettingsItem_19(ptr, Attributes))
    fun Attributes(Attributes: CValuesRef<*>?): Int = memScoped { Attributes(Attributes?.getPointer(this)) }
    fun GetAttribute(Name: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISettingsItem_20(ptr, Name, Value))
    fun GetAttribute(Name: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetAttribute(Name?.getPointer(this), Value?.getPointer(this)) }
    fun GetPath(Path: CPointer<*>?): Int = checkHresult(abiISettingsItem_21(ptr, Path))
    fun GetPath(Path: CValuesRef<*>?): Int = memScoped { GetPath(Path?.getPointer(this)) }
    fun GetRestrictionFacets(RestrictionFacets: CPointer<*>?): Int = checkHresult(abiISettingsItem_22(ptr, RestrictionFacets))
    fun GetRestrictionFacets(RestrictionFacets: CValuesRef<*>?): Int = memScoped { GetRestrictionFacets(RestrictionFacets?.getPointer(this)) }
    fun GetRestriction(RestrictionFacet: Int, FacetData: CPointer<*>?): Int = checkHresult(abiISettingsItem_23(ptr, RestrictionFacet, FacetData))
    fun GetRestriction(RestrictionFacet: Int, FacetData: CValuesRef<*>?): Int = memScoped { GetRestriction(RestrictionFacet, FacetData?.getPointer(this)) }
    fun GetKeyValue(Value: CPointer<*>?): Int = checkHresult(abiISettingsItem_24(ptr, Value))
    fun GetKeyValue(Value: CValuesRef<*>?): Int = memScoped { GetKeyValue(Value?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbbu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsItemImpl {
    fun GetName(Name: COpaquePointer?): Int
    fun GetValue(Value: COpaquePointer?): Int
    fun SetValue(Value: COpaquePointer?): Int
    fun GetSettingType(Type: COpaquePointer?): Int
    fun GetDataType(Type: COpaquePointer?): Int
    fun GetValueRaw(Data: COpaquePointer?, DataSize: COpaquePointer?): Int
    fun SetValueRaw(DataType: Int, Data: COpaquePointer?, DataSize: UInt): Int
    fun HasChild(ItemHasChild: COpaquePointer?): Int
    fun Children(Children: COpaquePointer?): Int
    fun GetChild(Name: COpaquePointer?, Child: COpaquePointer?): Int
    fun GetSettingByPath(Path: COpaquePointer?, Setting: COpaquePointer?): Int
    fun CreateSettingByPath(Path: COpaquePointer?, Setting: COpaquePointer?): Int
    fun RemoveSettingByPath(Path: COpaquePointer?): Int
    fun GetListKeyInformation(KeyName: COpaquePointer?, DataType: COpaquePointer?): Int
    fun CreateListElement(KeyData: COpaquePointer?, Child: COpaquePointer?): Int
    fun RemoveListElement(ElementName: COpaquePointer?): Int
    fun Attributes(Attributes: COpaquePointer?): Int
    fun GetAttribute(Name: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetPath(Path: COpaquePointer?): Int
    fun GetRestrictionFacets(RestrictionFacets: COpaquePointer?): Int
    fun GetRestriction(RestrictionFacet: Int, FacetData: COpaquePointer?): Int
    fun GetKeyValue(Value: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbbu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bbbu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetSettingType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetDataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetValueRaw(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISettingsItemImpl).SetValueRaw(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).HasChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).Children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetSettingByPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).CreateSettingByPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).RemoveSettingByPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetListKeyInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).CreateListElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).RemoveListElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).Attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetRestrictionFacets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetRestriction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsItemImpl).GetKeyValue(a0) } },
            ))
        }
    }
}

private fun abiISettingsNamespace_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsNamespace_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsNamespace_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISettingsNamespace_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsNamespace_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISettingsNamespace_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsNamespace_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISettingsNamespace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdentity(SettingsID: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_3(ptr, SettingsID))
    fun GetIdentity(SettingsID: CValuesRef<*>?): Int = memScoped { GetIdentity(SettingsID?.getPointer(this)) }
    fun Settings(Settings: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_4(ptr, Settings))
    fun Settings(Settings: CValuesRef<*>?): Int = memScoped { Settings(Settings?.getPointer(this)) }
    fun Save(PushSettings: Int, Result: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_5(ptr, PushSettings, Result))
    fun Save(PushSettings: Int, Result: CValuesRef<*>?): Int = memScoped { Save(PushSettings, Result?.getPointer(this)) }
    fun GetSettingByPath(Path: CPointer<*>?, Setting: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_6(ptr, Path, Setting))
    fun GetSettingByPath(Path: CValuesRef<*>?, Setting: CValuesRef<*>?): Int = memScoped { GetSettingByPath(Path?.getPointer(this), Setting?.getPointer(this)) }
    fun CreateSettingByPath(Path: CPointer<*>?, Setting: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_7(ptr, Path, Setting))
    fun CreateSettingByPath(Path: CValuesRef<*>?, Setting: CValuesRef<*>?): Int = memScoped { CreateSettingByPath(Path?.getPointer(this), Setting?.getPointer(this)) }
    fun RemoveSettingByPath(Path: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_8(ptr, Path))
    fun RemoveSettingByPath(Path: CValuesRef<*>?): Int = memScoped { RemoveSettingByPath(Path?.getPointer(this)) }
    fun GetAttribute(Name: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISettingsNamespace_9(ptr, Name, Value))
    fun GetAttribute(Name: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetAttribute(Name?.getPointer(this), Value?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbau, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsNamespaceImpl {
    fun GetIdentity(SettingsID: COpaquePointer?): Int
    fun Settings(Settings: COpaquePointer?): Int
    fun Save(PushSettings: Int, Result: COpaquePointer?): Int
    fun GetSettingByPath(Path: COpaquePointer?, Setting: COpaquePointer?): Int
    fun CreateSettingByPath(Path: COpaquePointer?, Setting: COpaquePointer?): Int
    fun RemoveSettingByPath(Path: COpaquePointer?): Int
    fun GetAttribute(Name: COpaquePointer?, Value: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbau, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bbau, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).GetIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).GetSettingByPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).CreateSettingByPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).RemoveSettingByPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISettingsNamespaceImpl).GetAttribute(a0, a1) } },
            ))
        }
    }
}

private fun abiISettingsResult_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsResult_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsResult_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISettingsResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDescription(description: CPointer<*>?): Int = checkHresult(abiISettingsResult_3(ptr, description))
    fun GetDescription(description: CValuesRef<*>?): Int = memScoped { GetDescription(description?.getPointer(this)) }
    fun GetErrorCode(hrOut: CPointer<*>?): Int = checkHresult(abiISettingsResult_4(ptr, hrOut))
    fun GetErrorCode(hrOut: CValuesRef<*>?): Int = memScoped { GetErrorCode(hrOut?.getPointer(this)) }
    fun GetContextDescription(description: CPointer<*>?): Int = checkHresult(abiISettingsResult_5(ptr, description))
    fun GetContextDescription(description: CValuesRef<*>?): Int = memScoped { GetContextDescription(description?.getPointer(this)) }
    fun GetLine(dwLine: CPointer<*>?): Int = checkHresult(abiISettingsResult_6(ptr, dwLine))
    fun GetLine(dwLine: CValuesRef<*>?): Int = memScoped { GetLine(dwLine?.getPointer(this)) }
    fun GetColumn(dwColumn: CPointer<*>?): Int = checkHresult(abiISettingsResult_7(ptr, dwColumn))
    fun GetColumn(dwColumn: CValuesRef<*>?): Int = memScoped { GetColumn(dwColumn?.getPointer(this)) }
    fun GetSource(file: CPointer<*>?): Int = checkHresult(abiISettingsResult_8(ptr, file))
    fun GetSource(file: CValuesRef<*>?): Int = memScoped { GetSource(file?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbcu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ISettingsResultImpl {
    fun GetDescription(description: COpaquePointer?): Int
    fun GetErrorCode(hrOut: COpaquePointer?): Int
    fun GetContextDescription(description: COpaquePointer?): Int
    fun GetLine(dwLine: COpaquePointer?): Int
    fun GetColumn(dwColumn: COpaquePointer?): Int
    fun GetSource(file: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bbcu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bbcu, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetErrorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetContextDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISettingsResultImpl).GetSource(a0) } },
            ))
        }
    }
}

private fun abiITargetInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITargetInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_8(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiITargetInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITargetInfo_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITargetInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITargetInfo_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITargetInfo_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetInfo_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetInfo_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetInfo_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITargetInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITargetInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTargetMode(TargetMode: CPointer<*>?): Int = checkHresult(abiITargetInfo_3(ptr, TargetMode))
    fun GetTargetMode(TargetMode: CValuesRef<*>?): Int = memScoped { GetTargetMode(TargetMode?.getPointer(this)) }
    fun SetTargetMode(TargetMode: Int): Int = checkHresult(abiITargetInfo_4(ptr, TargetMode))
    fun GetTemporaryStoreLocation(TemporaryStoreLocation: CPointer<*>?): Int = checkHresult(abiITargetInfo_5(ptr, TemporaryStoreLocation))
    fun GetTemporaryStoreLocation(TemporaryStoreLocation: CValuesRef<*>?): Int = memScoped { GetTemporaryStoreLocation(TemporaryStoreLocation?.getPointer(this)) }
    fun SetTemporaryStoreLocation(TemporaryStoreLocation: CPointer<*>?): Int = checkHresult(abiITargetInfo_6(ptr, TemporaryStoreLocation))
    fun SetTemporaryStoreLocation(TemporaryStoreLocation: CValuesRef<*>?): Int = memScoped { SetTemporaryStoreLocation(TemporaryStoreLocation?.getPointer(this)) }
    fun GetTargetID(TargetID: CPointer<*>?): Int = checkHresult(abiITargetInfo_7(ptr, TargetID))
    fun GetTargetID(TargetID: CValuesRef<*>?): Int = memScoped { GetTargetID(TargetID?.getPointer(this)) }
    fun SetTargetID(TargetID: CValue<GUID>): Int = checkHresult(abiITargetInfo_8(ptr, TargetID))
    fun GetTargetProcessorArchitecture(ProcessorArchitecture: CPointer<*>?): Int = checkHresult(abiITargetInfo_9(ptr, ProcessorArchitecture))
    fun GetTargetProcessorArchitecture(ProcessorArchitecture: CValuesRef<*>?): Int = memScoped { GetTargetProcessorArchitecture(ProcessorArchitecture?.getPointer(this)) }
    fun SetTargetProcessorArchitecture(ProcessorArchitecture: CPointer<*>?): Int = checkHresult(abiITargetInfo_10(ptr, ProcessorArchitecture))
    fun SetTargetProcessorArchitecture(ProcessorArchitecture: CValuesRef<*>?): Int = memScoped { SetTargetProcessorArchitecture(ProcessorArchitecture?.getPointer(this)) }
    fun GetProperty(Offline: Int, Property: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiITargetInfo_11(ptr, Offline, Property, Value))
    fun GetProperty(Offline: Int, Property: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetProperty(Offline, Property?.getPointer(this), Value?.getPointer(this)) }
    fun SetProperty(Offline: Int, Property: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiITargetInfo_12(ptr, Offline, Property, Value))
    fun SetProperty(Offline: Int, Property: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetProperty(Offline, Property?.getPointer(this), Value?.getPointer(this)) }
    fun GetEnumerator(Enumerator: CPointer<*>?): Int = checkHresult(abiITargetInfo_13(ptr, Enumerator))
    fun GetEnumerator(Enumerator: CValuesRef<*>?): Int = memScoped { GetEnumerator(Enumerator?.getPointer(this)) }
    fun ExpandTarget(Offline: Int, Location: CPointer<*>?, ExpandedLocation: CPointer<*>?): Int = checkHresult(abiITargetInfo_14(ptr, Offline, Location, ExpandedLocation))
    fun ExpandTarget(Offline: Int, Location: CValuesRef<*>?, ExpandedLocation: CValuesRef<*>?): Int = memScoped { ExpandTarget(Offline, Location?.getPointer(this), ExpandedLocation?.getPointer(this)) }
    fun ExpandTargetPath(Offline: Int, Location: CPointer<*>?, ExpandedLocation: CPointer<*>?): Int = checkHresult(abiITargetInfo_15(ptr, Offline, Location, ExpandedLocation))
    fun ExpandTargetPath(Offline: Int, Location: CValuesRef<*>?, ExpandedLocation: CValuesRef<*>?): Int = memScoped { ExpandTargetPath(Offline, Location?.getPointer(this), ExpandedLocation?.getPointer(this)) }
    fun SetModulePath(Module: CPointer<*>?, Path: CPointer<*>?): Int = checkHresult(abiITargetInfo_16(ptr, Module, Path))
    fun SetModulePath(Module: CValuesRef<*>?, Path: CValuesRef<*>?): Int = memScoped { SetModulePath(Module?.getPointer(this), Path?.getPointer(this)) }
    fun LoadModule(Module: CPointer<*>?, ModuleHandle: CPointer<*>?): Int = checkHresult(abiITargetInfo_17(ptr, Module, ModuleHandle))
    fun LoadModule(Module: CValuesRef<*>?, ModuleHandle: CValuesRef<*>?): Int = memScoped { LoadModule(Module?.getPointer(this), ModuleHandle?.getPointer(this)) }
    fun SetWow64Context(InstallerModule: CPointer<*>?, Wow64Context: CPointer<*>?): Int = checkHresult(abiITargetInfo_18(ptr, InstallerModule, Wow64Context))
    fun SetWow64Context(InstallerModule: CValuesRef<*>?, Wow64Context: CValuesRef<*>?): Int = memScoped { SetWow64Context(InstallerModule?.getPointer(this), Wow64Context?.getPointer(this)) }
    fun TranslateWow64(ClientArchitecture: CPointer<*>?, Value: CPointer<*>?, TranslatedValue: CPointer<*>?): Int = checkHresult(abiITargetInfo_19(ptr, ClientArchitecture, Value, TranslatedValue))
    fun TranslateWow64(ClientArchitecture: CValuesRef<*>?, Value: CValuesRef<*>?, TranslatedValue: CValuesRef<*>?): Int = memScoped { TranslateWow64(ClientArchitecture?.getPointer(this), Value?.getPointer(this), TranslatedValue?.getPointer(this)) }
    fun SetSchemaHiveLocation(pwzHiveDir: CPointer<*>?): Int = checkHresult(abiITargetInfo_20(ptr, pwzHiveDir))
    fun SetSchemaHiveLocation(pwzHiveDir: CValuesRef<*>?): Int = memScoped { SetSchemaHiveLocation(pwzHiveDir?.getPointer(this)) }
    fun GetSchemaHiveLocation(pHiveLocation: CPointer<*>?): Int = checkHresult(abiITargetInfo_21(ptr, pHiveLocation))
    fun GetSchemaHiveLocation(pHiveLocation: CValuesRef<*>?): Int = memScoped { GetSchemaHiveLocation(pHiveLocation?.getPointer(this)) }
    fun SetSchemaHiveMountName(pwzMountName: CPointer<*>?): Int = checkHresult(abiITargetInfo_22(ptr, pwzMountName))
    fun SetSchemaHiveMountName(pwzMountName: CValuesRef<*>?): Int = memScoped { SetSchemaHiveMountName(pwzMountName?.getPointer(this)) }
    fun GetSchemaHiveMountName(pMountName: CPointer<*>?): Int = checkHresult(abiITargetInfo_23(ptr, pMountName))
    fun GetSchemaHiveMountName(pMountName: CValuesRef<*>?): Int = memScoped { GetSchemaHiveMountName(pMountName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb8u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)
    }
}

interface ITargetInfoImpl {
    fun GetTargetMode(TargetMode: COpaquePointer?): Int
    fun SetTargetMode(TargetMode: Int): Int
    fun GetTemporaryStoreLocation(TemporaryStoreLocation: COpaquePointer?): Int
    fun SetTemporaryStoreLocation(TemporaryStoreLocation: COpaquePointer?): Int
    fun GetTargetID(TargetID: COpaquePointer?): Int
    fun GetTargetProcessorArchitecture(ProcessorArchitecture: COpaquePointer?): Int
    fun SetTargetProcessorArchitecture(ProcessorArchitecture: COpaquePointer?): Int
    fun GetProperty(Offline: Int, Property: COpaquePointer?, Value: COpaquePointer?): Int
    fun SetProperty(Offline: Int, Property: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetEnumerator(Enumerator: COpaquePointer?): Int
    fun ExpandTarget(Offline: Int, Location: COpaquePointer?, ExpandedLocation: COpaquePointer?): Int
    fun ExpandTargetPath(Offline: Int, Location: COpaquePointer?, ExpandedLocation: COpaquePointer?): Int
    fun SetModulePath(Module: COpaquePointer?, Path: COpaquePointer?): Int
    fun LoadModule(Module: COpaquePointer?, ModuleHandle: COpaquePointer?): Int
    fun SetWow64Context(InstallerModule: COpaquePointer?, Wow64Context: COpaquePointer?): Int
    fun TranslateWow64(ClientArchitecture: COpaquePointer?, Value: COpaquePointer?, TranslatedValue: COpaquePointer?): Int
    fun SetSchemaHiveLocation(pwzHiveDir: COpaquePointer?): Int
    fun GetSchemaHiveLocation(pHiveLocation: COpaquePointer?): Int
    fun SetSchemaHiveMountName(pwzMountName: COpaquePointer?): Int
    fun GetSchemaHiveMountName(pMountName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f7d7bb8u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f7d7bb8u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetTargetMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITargetInfoImpl).SetTargetMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetTemporaryStoreLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetTemporaryStoreLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetTargetID(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetTargetProcessorArchitecture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetTargetProcessorArchitecture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).ExpandTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).ExpandTargetPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetModulePath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).LoadModule(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetWow64Context(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).TranslateWow64(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetSchemaHiveLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetSchemaHiveLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).SetSchemaHiveMountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITargetInfoImpl).GetSchemaHiveMountName(a0) } },
            ))
        }
    }
}

val SettingsEngine: CValue<GUID> get() = guidOf(0x9f7d7bb5u, 0x20b3u, 0x11dau, 0x81a50030f1642e3cuL)

typealias WcmDataType = Int

const val dataTypeByte: Int = 1

const val dataTypeSByte: Int = 2

const val dataTypeUInt16: Int = 3

const val dataTypeInt16: Int = 4

const val dataTypeUInt32: Int = 5

const val dataTypeInt32: Int = 6

const val dataTypeUInt64: Int = 7

const val dataTypeInt64: Int = 8

const val dataTypeBoolean: Int = 11

const val dataTypeString: Int = 12

const val dataTypeFlagArray: Int = 32768

typealias WcmNamespaceAccess = Int

const val ReadOnlyAccess: Int = 1

const val ReadWriteAccess: Int = 2

typealias WcmNamespaceEnumerationFlags = Int

const val SharedEnumeration: Int = 1

const val UserEnumeration: Int = 2

const val AllEnumeration: Int = 3

typealias WcmRestrictionFacets = Int

const val restrictionFacetMaxLength: Int = 1

const val restrictionFacetEnumeration: Int = 2

const val restrictionFacetMaxInclusive: Int = 4

const val restrictionFacetMinInclusive: Int = 8

typealias WcmSettingType = Int

const val settingTypeScalar: Int = 1

const val settingTypeComplex: Int = 2

const val settingTypeList: Int = 3

typealias WcmTargetMode = Int

const val OfflineMode: Int = 1

const val OnlineMode: Int = 2

typealias WcmUserStatus = Int

const val UnknownStatus: Int = 0

const val UserRegistered: Int = 1

const val UserUnregistered: Int = 2

const val UserLoaded: Int = 3

const val UserUnloaded: Int = 4

