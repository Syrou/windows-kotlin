@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.parentalcontrols

import kotlinx.cinterop.*
import windows.runtime.*

const val ARRAY_SEP_CHAR: UInt = 0x9u

const val WPCCHANNEL: UInt = 0x10u

const val WPC_SETTINGS_LOCATE: UInt = 0x14u

const val WPC_SETTINGS_MODIFY: UInt = 0x15u

const val WPC_APP_LAUNCH: UInt = 0x16u

const val WPC_SYSTEM: UInt = 0x17u

const val WPC_WEB: UInt = 0x18u

const val WPCPROV_TASK_SettingChange: UInt = 0x1u

const val WPCPROV_TASK_GameStart: UInt = 0x2u

const val WPCPROV_TASK_UrlVisit: UInt = 0x3u

const val WPCPROV_TASK_EmailReceived: UInt = 0x4u

const val WPCPROV_TASK_EmailSent: UInt = 0x5u

const val WPCPROV_TASK_MediaPlayback: UInt = 0x6u

const val WPCPROV_TASK_IMInvitation: UInt = 0x7u

const val WPCPROV_TASK_IMJoin: UInt = 0x8u

const val WPCPROV_TASK_IMLeave: UInt = 0x9u

const val WPCPROV_TASK_FileDownload: UInt = 0xau

const val WPCPROV_TASK_IMFeature: UInt = 0xbu

const val WPCPROV_TASK_Custom: UInt = 0xdu

const val WPCPROV_TASK_EmailContact: UInt = 0xeu

const val WPCPROV_TASK_IMContact: UInt = 0xfu

const val WPCPROV_TASK_AppBlocked: UInt = 0x10u

const val WPCPROV_TASK_AppOverride: UInt = 0x11u

const val WPCPROV_TASK_WebOverride: UInt = 0x12u

const val WPCPROV_TASK_WebsiteVisit: UInt = 0x13u

const val WPCPROV_TASK_Application: UInt = 0x14u

const val WPCPROV_TASK_ComputerUsage: UInt = 0x15u

const val WPCPROV_TASK_ContentUsage: UInt = 0x16u

const val WPCPROV_KEYWORD_WPC: UInt = 0x10u

const val WPCPROV_KEYWORD_ThirdParty: UInt = 0x20u

const val WPCEVENT_SYS_SETTINGCHANGE_value: UInt = 0x1u

const val WPCEVENT_GAME_START_value: UInt = 0x2u

const val WPCEVENT_WEB_URLVISIT_value: UInt = 0x3u

const val WPCEVENT_EMAIL_RECEIVED_value: UInt = 0x4u

const val WPCEVENT_EMAIL_SENT_value: UInt = 0x5u

const val WPCEVENT_MEDIA_PLAYBACK_value: UInt = 0x6u

const val WPCEVENT_IM_INVITATION_value: UInt = 0x7u

const val WPCEVENT_IM_JOIN_value: UInt = 0x8u

const val WPCEVENT_IM_LEAVE_value: UInt = 0x9u

const val WPCEVENT_WEB_FILEDOWNLOAD_value: UInt = 0xau

const val WPCEVENT_IM_FEATURE_value: UInt = 0xbu

const val WPCEVENT_CUSTOM_value: UInt = 0xdu

const val WPCEVENT_EMAIL_CONTACT_value: UInt = 0xeu

const val WPCEVENT_IM_CONTACT_value: UInt = 0xfu

const val WPCEVENT_SYSTEM_APPBLOCKED_value: UInt = 0x10u

const val WPCEVENT_APPOVERRIDE_value: UInt = 0x11u

const val WPCEVENT_WEBOVERRIDE_value: UInt = 0x12u

const val WPCEVENT_WEB_WEBSITEVISIT_value: UInt = 0x13u

const val WPCEVENT_APPLICATION_value: UInt = 0x14u

const val WPCEVENT_COMPUTERUSAGE_value: UInt = 0x15u

const val WPCEVENT_CONTENTUSAGE_value: UInt = 0x16u

const val MSG_Keyword_WPC: Int = 268435461

const val MSG_Keyword_ThirdParty: Int = 268435462

const val MSG_Opcode_Locate: Int = 805306388

const val MSG_Opcode_Modify: Int = 805306389

const val MSG_Opcode_Launch: Int = 805306390

const val MSG_Opcode_System: Int = 805306391

const val MSG_Opcode_Web: Int = 805306392

const val MSG_Task_SettingChange: Int = 1879048193

const val MSG_Task_GameStart: Int = 1879048194

const val MSG_Task_UrlVisit: Int = 1879048195

const val MSG_Task_EmailReceived: Int = 1879048196

const val MSG_Task_EmailSent: Int = 1879048197

const val MSG_Task_MediaPlayback: Int = 1879048198

const val MSG_Task_IMInvitation: Int = 1879048199

const val MSG_Task_IMJoin: Int = 1879048200

const val MSG_Task_IMLeave: Int = 1879048201

const val MSG_Task_FileDownload: Int = 1879048202

const val MSG_Task_IMFeature: Int = 1879048203

const val MSG_Task_Custom: Int = 1879048205

const val MSG_Task_EmailContact: Int = 1879048206

const val MSG_Task_IMContact: Int = 1879048207

const val MSG_Task_AppBlocked: Int = 1879048208

const val MSG_Task_AppOverride: Int = 1879048209

const val MSG_Task_WebOverride: Int = 1879048210

const val MSG_Task_WebsiteVisit: Int = 1879048211

const val MSG_Task_Application: Int = 1879048212

const val MSG_Task_ComputerUsage: Int = 1879048213

const val MSG_Task_ContentUsage: Int = 1879048214

const val MSG_Publisher_Name: Int = -1879048191

const val MSG_Event_SettingChange: Int = -1342177279

const val MSG_Event_GameStart: Int = -1342177278

const val MSG_Event_UrlVisit: Int = -1342177277

const val MSG_Event_EmailReceived: Int = -1342177276

const val MSG_Event_EmailSent: Int = -1342177275

const val MSG_Event_MediaPlayback: Int = -1342177274

const val MSG_Event_IMInvitation: Int = -1342177273

const val MSG_Event_IMJoin: Int = -1342177272

const val MSG_Event_IMLeave: Int = -1342177271

const val MSG_Event_FileDownload: Int = -1342177270

const val MSG_Event_IMFeature: Int = -1342177269

const val MSG_Event_Custom: Int = -1342177267

const val MSG_Event_EmailContact: Int = -1342177266

const val MSG_Event_IMContact: Int = -1342177265

const val MSG_Event_AppBlocked: Int = -1342177264

const val MSG_Event_AppOverride: Int = -1342177263

const val MSG_Event_WebOverride: Int = -1342177262

const val MSG_Event_WebsiteVisit: Int = -1342177261

const val MSG_Event_Application: Int = -1342177260

const val MSG_Event_ComputerUsage: Int = -1342177259

const val MSG_Event_ContentUsage: Int = -1342177258

const val FACILITY_WPC: UInt = 0x999u

val WPCPROV: CValue<GUID> get() = guidOf(0x1090065u, 0xb467u, 0x4503u, 0x9b28533766761087uL)

private fun abiIWPCGamesSettings_6(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IWPCGamesSettings(ptr: COpaquePointer) : IWPCSettings(ptr) {
    fun IsBlocked(guidAppID: CValue<GUID>, pdwReasons: CPointer<*>?): Int = checkHresult(abiIWPCGamesSettings_6(ptr, guidAppID, pdwReasons))
    fun IsBlocked(guidAppID: CValue<GUID>, pdwReasons: CValuesRef<*>?): Int = memScoped { IsBlocked(guidAppID, pdwReasons?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e87780u, 0xe158u, 0x489eu, 0xb452bbb850790715uL)
    }
}

interface IWPCGamesSettingsImpl : IWPCSettingsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e87780u, 0xe158u, 0x489eu, 0xb452bbb850790715uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95e87780u, 0xe158u, 0x489eu, 0xb452bbb850790715uL), guidOf(0x8fdf6ca1u, 0x189u, 0x47e4u, 0xb6701a8a4636e340uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCGamesSettingsImpl).IsLoggingRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCGamesSettingsImpl).GetLastSettingsChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCGamesSettingsImpl).GetRestrictions(a0) } },
                null,
            ))
        }
    }
}

private fun abiIWPCProviderConfig_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWPCProviderConfig_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWPCProviderConfig_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IWPCProviderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUserSummary(bstrSID: CPointer<*>?, pbstrUserSummary: CPointer<*>?): Int = checkHresult(abiIWPCProviderConfig_3(ptr, bstrSID, pbstrUserSummary))
    fun GetUserSummary(bstrSID: CValuesRef<*>?, pbstrUserSummary: CValuesRef<*>?): Int = memScoped { GetUserSummary(bstrSID?.getPointer(this), pbstrUserSummary?.getPointer(this)) }
    fun Configure(hWnd: CPointer<*>?, bstrSID: CPointer<*>?): Int = checkHresult(abiIWPCProviderConfig_4(ptr, hWnd, bstrSID))
    fun Configure(hWnd: CValuesRef<*>?, bstrSID: CValuesRef<*>?): Int = memScoped { Configure(hWnd?.getPointer(this), bstrSID?.getPointer(this)) }
    fun RequestOverride(hWnd: CPointer<*>?, bstrPath: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIWPCProviderConfig_5(ptr, hWnd, bstrPath, dwFlags))
    fun RequestOverride(hWnd: CValuesRef<*>?, bstrPath: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { RequestOverride(hWnd?.getPointer(this), bstrPath?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef54196u, 0x2d02u, 0x4a26u, 0xb6e5d65af295d0f1uL)
    }
}

interface IWPCProviderConfigImpl {
    fun GetUserSummary(bstrSID: COpaquePointer?, pbstrUserSummary: COpaquePointer?): Int
    fun Configure(hWnd: COpaquePointer?, bstrSID: COpaquePointer?): Int
    fun RequestOverride(hWnd: COpaquePointer?, bstrPath: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef54196u, 0x2d02u, 0x4a26u, 0xb6e5d65af295d0f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbef54196u, 0x2d02u, 0x4a26u, 0xb6e5d65af295d0f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWPCProviderConfigImpl).GetUserSummary(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWPCProviderConfigImpl).Configure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWPCProviderConfigImpl).RequestOverride(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWPCProviderState_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWPCProviderState_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWPCProviderState(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enable(): Int = checkHresult(abiIWPCProviderState_3(ptr))
    fun Disable(): Int = checkHresult(abiIWPCProviderState_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b6a267u, 0xc4bdu, 0x450bu, 0xadb5759073837c9euL)
    }
}

interface IWPCProviderStateImpl {
    fun Enable(): Int
    fun Disable(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50b6a267u, 0xc4bdu, 0x450bu, 0xadb5759073837c9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50b6a267u, 0xc4bdu, 0x450bu, 0xadb5759073837c9euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWPCProviderStateImpl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWPCProviderStateImpl).Disable() } },
            ))
        }
    }
}

private fun abiIWPCProviderSupport_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWPCProviderSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrent(pguidProvider: CPointer<*>?): Int = checkHresult(abiIWPCProviderSupport_3(ptr, pguidProvider))
    fun GetCurrent(pguidProvider: CValuesRef<*>?): Int = memScoped { GetCurrent(pguidProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41eba572u, 0x23edu, 0x4779u, 0xbec18df96206c44cuL)
    }
}

interface IWPCProviderSupportImpl {
    fun GetCurrent(pguidProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41eba572u, 0x23edu, 0x4779u, 0xbec18df96206c44cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41eba572u, 0x23edu, 0x4779u, 0xbec18df96206c44cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCProviderSupportImpl).GetCurrent(a0) } },
            ))
        }
    }
}

private fun abiIWPCSettings_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWPCSettings_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWPCSettings_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWPCSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsLoggingRequired(pfRequired: CPointer<*>?): Int = checkHresult(abiIWPCSettings_3(ptr, pfRequired))
    fun IsLoggingRequired(pfRequired: CValuesRef<*>?): Int = memScoped { IsLoggingRequired(pfRequired?.getPointer(this)) }
    fun GetLastSettingsChangeTime(pTime: CPointer<*>?): Int = checkHresult(abiIWPCSettings_4(ptr, pTime))
    fun GetLastSettingsChangeTime(pTime: CValuesRef<*>?): Int = memScoped { GetLastSettingsChangeTime(pTime?.getPointer(this)) }
    fun GetRestrictions(pdwRestrictions: CPointer<*>?): Int = checkHresult(abiIWPCSettings_5(ptr, pdwRestrictions))
    fun GetRestrictions(pdwRestrictions: CValuesRef<*>?): Int = memScoped { GetRestrictions(pdwRestrictions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fdf6ca1u, 0x189u, 0x47e4u, 0xb6701a8a4636e340uL)
    }
}

interface IWPCSettingsImpl {
    fun IsLoggingRequired(pfRequired: COpaquePointer?): Int
    fun GetLastSettingsChangeTime(pTime: COpaquePointer?): Int
    fun GetRestrictions(pdwRestrictions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fdf6ca1u, 0x189u, 0x47e4u, 0xb6701a8a4636e340uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fdf6ca1u, 0x189u, 0x47e4u, 0xb6701a8a4636e340uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCSettingsImpl).IsLoggingRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCSettingsImpl).GetLastSettingsChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCSettingsImpl).GetRestrictions(a0) } },
            ))
        }
    }
}

private fun abiIWPCWebSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWPCWebSettings_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

open class IWPCWebSettings(ptr: COpaquePointer) : IWPCSettings(ptr) {
    fun GetSettings(pdwSettings: CPointer<*>?): Int = checkHresult(abiIWPCWebSettings_6(ptr, pdwSettings))
    fun GetSettings(pdwSettings: CValuesRef<*>?): Int = memScoped { GetSettings(pdwSettings?.getPointer(this)) }
    fun RequestURLOverride(hWnd: CPointer<*>?, pcszURL: CPointer<*>?, cURLs: UInt, ppcszSubURLs: CPointer<*>?, pfChanged: CPointer<*>?): Int = checkHresult(abiIWPCWebSettings_7(ptr, hWnd, pcszURL, cURLs, ppcszSubURLs, pfChanged))
    fun RequestURLOverride(hWnd: CValuesRef<*>?, pcszURL: CValuesRef<*>?, cURLs: UInt, ppcszSubURLs: CValuesRef<*>?, pfChanged: CValuesRef<*>?): Int = memScoped { RequestURLOverride(hWnd?.getPointer(this), pcszURL?.getPointer(this), cURLs, ppcszSubURLs?.getPointer(this), pfChanged?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffccbdb8u, 0x992u, 0x4c30u, 0xb0f11cbb09c240aauL)
    }
}

interface IWPCWebSettingsImpl : IWPCSettingsImpl {
    fun GetSettings(pdwSettings: COpaquePointer?): Int
    fun RequestURLOverride(hWnd: COpaquePointer?, pcszURL: COpaquePointer?, cURLs: UInt, ppcszSubURLs: COpaquePointer?, pfChanged: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffccbdb8u, 0x992u, 0x4c30u, 0xb0f11cbb09c240aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xffccbdb8u, 0x992u, 0x4c30u, 0xb0f11cbb09c240aauL), guidOf(0x8fdf6ca1u, 0x189u, 0x47e4u, 0xb6701a8a4636e340uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCWebSettingsImpl).IsLoggingRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCWebSettingsImpl).GetLastSettingsChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCWebSettingsImpl).GetRestrictions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWPCWebSettingsImpl).GetSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWPCWebSettingsImpl).RequestURLOverride(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWindowsParentalControls_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWindowsParentalControls(ptr: COpaquePointer) : IWindowsParentalControlsCore(ptr) {
    fun GetGamesSettings(pcszSID: CPointer<*>?, ppSettings: CPointer<*>?): Int = checkHresult(abiIWindowsParentalControls_7(ptr, pcszSID, ppSettings))
    fun GetGamesSettings(pcszSID: CValuesRef<*>?, ppSettings: CValuesRef<*>?): Int = memScoped { GetGamesSettings(pcszSID?.getPointer(this), ppSettings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b4d88bu, 0xe072u, 0x49e6u, 0x804d26edbe21a7b9uL)
    }
}

interface IWindowsParentalControlsImpl : IWindowsParentalControlsCoreImpl {
    fun GetGamesSettings(pcszSID: COpaquePointer?, ppSettings: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b4d88bu, 0xe072u, 0x49e6u, 0x804d26edbe21a7b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28b4d88bu, 0xe072u, 0x49e6u, 0x804d26edbe21a7b9uL), guidOf(0x4ff40a0fu, 0x3f3bu, 0x4d7cu, 0xa41b4f39d7b44d05uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsImpl).GetVisibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsImpl).GetUserSettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsImpl).GetWebSettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsImpl).GetWebFilterInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsImpl).GetGamesSettings(a0, a1) } },
            ))
        }
    }
}

private fun abiIWindowsParentalControlsCore_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsParentalControlsCore_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsParentalControlsCore_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWindowsParentalControlsCore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWindowsParentalControlsCore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVisibility(peVisibility: CPointer<*>?): Int = checkHresult(abiIWindowsParentalControlsCore_3(ptr, peVisibility))
    fun GetVisibility(peVisibility: CValuesRef<*>?): Int = memScoped { GetVisibility(peVisibility?.getPointer(this)) }
    fun GetUserSettings(pcszSID: CPointer<*>?, ppSettings: CPointer<*>?): Int = checkHresult(abiIWindowsParentalControlsCore_4(ptr, pcszSID, ppSettings))
    fun GetUserSettings(pcszSID: CValuesRef<*>?, ppSettings: CValuesRef<*>?): Int = memScoped { GetUserSettings(pcszSID?.getPointer(this), ppSettings?.getPointer(this)) }
    fun GetWebSettings(pcszSID: CPointer<*>?, ppSettings: CPointer<*>?): Int = checkHresult(abiIWindowsParentalControlsCore_5(ptr, pcszSID, ppSettings))
    fun GetWebSettings(pcszSID: CValuesRef<*>?, ppSettings: CValuesRef<*>?): Int = memScoped { GetWebSettings(pcszSID?.getPointer(this), ppSettings?.getPointer(this)) }
    fun GetWebFilterInfo(pguidID: CPointer<*>?, ppszName: CPointer<*>?): Int = checkHresult(abiIWindowsParentalControlsCore_6(ptr, pguidID, ppszName))
    fun GetWebFilterInfo(pguidID: CValuesRef<*>?, ppszName: CValuesRef<*>?): Int = memScoped { GetWebFilterInfo(pguidID?.getPointer(this), ppszName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff40a0fu, 0x3f3bu, 0x4d7cu, 0xa41b4f39d7b44d05uL)
    }
}

interface IWindowsParentalControlsCoreImpl {
    fun GetVisibility(peVisibility: COpaquePointer?): Int
    fun GetUserSettings(pcszSID: COpaquePointer?, ppSettings: COpaquePointer?): Int
    fun GetWebSettings(pcszSID: COpaquePointer?, ppSettings: COpaquePointer?): Int
    fun GetWebFilterInfo(pguidID: COpaquePointer?, ppszName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff40a0fu, 0x3f3bu, 0x4d7cu, 0xa41b4f39d7b44d05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ff40a0fu, 0x3f3bu, 0x4d7cu, 0xa41b4f39d7b44d05uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsCoreImpl).GetVisibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsCoreImpl).GetUserSettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsCoreImpl).GetWebSettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsParentalControlsCoreImpl).GetWebFilterInfo(a0, a1) } },
            ))
        }
    }
}

typealias WPCFLAG_IM_FEATURE = Int

const val WPCFLAG_IM_FEATURE_NONE: Int = 0

const val WPCFLAG_IM_FEATURE_VIDEO: Int = 1

const val WPCFLAG_IM_FEATURE_AUDIO: Int = 2

const val WPCFLAG_IM_FEATURE_GAME: Int = 4

const val WPCFLAG_IM_FEATURE_SMS: Int = 8

const val WPCFLAG_IM_FEATURE_FILESWAP: Int = 16

const val WPCFLAG_IM_FEATURE_URLSWAP: Int = 32

const val WPCFLAG_IM_FEATURE_SENDING: Int = -2147483648

const val WPCFLAG_IM_FEATURE_ALL: Int = -1

typealias WPCFLAG_IM_LEAVE = Int

const val WPCFLAG_IM_LEAVE_NORMAL: Int = 0

const val WPCFLAG_IM_LEAVE_FORCED: Int = 1

const val WPCFLAG_IM_LEAVE_CONVERSATION_END: Int = 2

typealias WPCFLAG_ISBLOCKED = Int

const val WPCFLAG_ISBLOCKED_NOTBLOCKED: Int = 0

const val WPCFLAG_ISBLOCKED_IMBLOCKED: Int = 1

const val WPCFLAG_ISBLOCKED_EMAILBLOCKED: Int = 2

const val WPCFLAG_ISBLOCKED_MEDIAPLAYBACKBLOCKED: Int = 4

const val WPCFLAG_ISBLOCKED_WEBBLOCKED: Int = 8

const val WPCFLAG_ISBLOCKED_GAMESBLOCKED: Int = 16

const val WPCFLAG_ISBLOCKED_CONTACTBLOCKED: Int = 32

const val WPCFLAG_ISBLOCKED_FEATUREBLOCKED: Int = 64

const val WPCFLAG_ISBLOCKED_DOWNLOADBLOCKED: Int = 128

const val WPCFLAG_ISBLOCKED_RATINGBLOCKED: Int = 256

const val WPCFLAG_ISBLOCKED_DESCRIPTORBLOCKED: Int = 512

const val WPCFLAG_ISBLOCKED_EXPLICITBLOCK: Int = 1024

const val WPCFLAG_ISBLOCKED_BADPASS: Int = 2048

const val WPCFLAG_ISBLOCKED_MAXHOURS: Int = 4096

const val WPCFLAG_ISBLOCKED_SPECHOURS: Int = 8192

const val WPCFLAG_ISBLOCKED_SETTINGSCHANGEBLOCKED: Int = 16384

const val WPCFLAG_ISBLOCKED_ATTACHMENTBLOCKED: Int = 32768

const val WPCFLAG_ISBLOCKED_SENDERBLOCKED: Int = 65536

const val WPCFLAG_ISBLOCKED_RECEIVERBLOCKED: Int = 131072

const val WPCFLAG_ISBLOCKED_NOTEXPLICITLYALLOWED: Int = 262144

const val WPCFLAG_ISBLOCKED_NOTINLIST: Int = 524288

const val WPCFLAG_ISBLOCKED_CATEGORYBLOCKED: Int = 1048576

const val WPCFLAG_ISBLOCKED_CATEGORYNOTINLIST: Int = 2097152

const val WPCFLAG_ISBLOCKED_NOTKIDS: Int = 4194304

const val WPCFLAG_ISBLOCKED_UNRATED: Int = 8388608

const val WPCFLAG_ISBLOCKED_NOACCESS: Int = 16777216

const val WPCFLAG_ISBLOCKED_INTERNALERROR: Int = -1

typealias WPCFLAG_LOGOFF_TYPE = Int

const val WPCFLAG_LOGOFF_TYPE_LOGOUT: Int = 0

const val WPCFLAG_LOGOFF_TYPE_RESTART: Int = 1

const val WPCFLAG_LOGOFF_TYPE_SHUTDOWN: Int = 2

const val WPCFLAG_LOGOFF_TYPE_FUS: Int = 4

const val WPCFLAG_LOGOFF_TYPE_FORCEDFUS: Int = 8

typealias WPCFLAG_OVERRIDE = Int

const val WPCFLAG_APPLICATION: Int = 1

typealias WPCFLAG_RESTRICTION = Int

const val WPCFLAG_NO_RESTRICTION: Int = 0

const val WPCFLAG_LOGGING_REQUIRED: Int = 1

const val WPCFLAG_WEB_FILTERED: Int = 2

const val WPCFLAG_HOURS_RESTRICTED: Int = 4

const val WPCFLAG_GAMES_BLOCKED: Int = 8

const val WPCFLAG_APPS_RESTRICTED: Int = 16

const val WPCFLAG_TIME_ALLOWANCE_RESTRICTED: Int = 32

const val WPCFLAG_GAMES_RESTRICTED: Int = 64

typealias WPCFLAG_VISIBILITY = Int

const val WPCFLAG_WPC_VISIBLE: Int = 0

const val WPCFLAG_WPC_HIDDEN: Int = 1

typealias WPCFLAG_WEB_SETTING = Int

const val WPCFLAG_WEB_SETTING_NOTBLOCKED: Int = 0

const val WPCFLAG_WEB_SETTING_DOWNLOADSBLOCKED: Int = 1

typealias WPC_ARGS_APPLICATIONEVENT = Int

const val WPC_ARGS_APPLICATIONEVENT_SERIALIZEDAPPLICATION: Int = 0

const val WPC_ARGS_APPLICATIONEVENT_DECISION: Int = 1

const val WPC_ARGS_APPLICATIONEVENT_PROCESSID: Int = 2

const val WPC_ARGS_APPLICATIONEVENT_CREATIONTIME: Int = 3

const val WPC_ARGS_APPLICATIONEVENT_TIMEUSED: Int = 4

const val WPC_ARGS_APPLICATIONEVENT_CARGS: Int = 5

typealias WPC_ARGS_APPOVERRIDEEVENT = Int

const val WPC_ARGS_APPOVERRIDEEVENT_USERID: Int = 0

const val WPC_ARGS_APPOVERRIDEEVENT_PATH: Int = 1

const val WPC_ARGS_APPOVERRIDEEVENT_REASON: Int = 2

const val WPC_ARGS_APPOVERRIDEEVENT_CARGS: Int = 3

typealias WPC_ARGS_COMPUTERUSAGEEVENT = Int

const val WPC_ARGS_COMPUTERUSAGEEVENT_ID: Int = 0

const val WPC_ARGS_COMPUTERUSAGEEVENT_TIMEUSED: Int = 1

const val WPC_ARGS_COMPUTERUSAGEEVENT_CARGS: Int = 2

typealias WPC_ARGS_CONTENTUSAGEEVENT = Int

const val WPC_ARGS_CONTENTUSAGEEVENT_CONTENTPROVIDERID: Int = 0

const val WPC_ARGS_CONTENTUSAGEEVENT_CONTENTPROVIDERTITLE: Int = 1

const val WPC_ARGS_CONTENTUSAGEEVENT_ID: Int = 2

const val WPC_ARGS_CONTENTUSAGEEVENT_TITLE: Int = 3

const val WPC_ARGS_CONTENTUSAGEEVENT_CATEGORY: Int = 4

const val WPC_ARGS_CONTENTUSAGEEVENT_RATINGS: Int = 5

const val WPC_ARGS_CONTENTUSAGEEVENT_DECISION: Int = 6

const val WPC_ARGS_CONTENTUSAGEEVENT_CARGS: Int = 7

typealias WPC_ARGS_CONVERSATIONINITEVENT = Int

const val WPC_ARGS_CONVERSATIONINITEVENT_APPNAME: Int = 0

const val WPC_ARGS_CONVERSATIONINITEVENT_APPVERSION: Int = 1

const val WPC_ARGS_CONVERSATIONINITEVENT_ACCOUNTNAME: Int = 2

const val WPC_ARGS_CONVERSATIONINITEVENT_CONVID: Int = 3

const val WPC_ARGS_CONVERSATIONINITEVENT_REQUESTINGIP: Int = 4

const val WPC_ARGS_CONVERSATIONINITEVENT_SENDER: Int = 5

const val WPC_ARGS_CONVERSATIONINITEVENT_REASON: Int = 6

const val WPC_ARGS_CONVERSATIONINITEVENT_RECIPCOUNT: Int = 7

const val WPC_ARGS_CONVERSATIONINITEVENT_RECIPIENT: Int = 8

const val WPC_ARGS_CONVERSATIONINITEVENT_CARGS: Int = 9

typealias WPC_ARGS_CONVERSATIONJOINEVENT = Int

const val WPC_ARGS_CONVERSATIONJOINEVENT_APPNAME: Int = 0

const val WPC_ARGS_CONVERSATIONJOINEVENT_APPVERSION: Int = 1

const val WPC_ARGS_CONVERSATIONJOINEVENT_ACCOUNTNAME: Int = 2

const val WPC_ARGS_CONVERSATIONJOINEVENT_CONVID: Int = 3

const val WPC_ARGS_CONVERSATIONJOINEVENT_JOININGIP: Int = 4

const val WPC_ARGS_CONVERSATIONJOINEVENT_JOININGUSER: Int = 5

const val WPC_ARGS_CONVERSATIONJOINEVENT_REASON: Int = 6

const val WPC_ARGS_CONVERSATIONJOINEVENT_MEMBERCOUNT: Int = 7

const val WPC_ARGS_CONVERSATIONJOINEVENT_MEMBER: Int = 8

const val WPC_ARGS_CONVERSATIONJOINEVENT_SENDER: Int = 9

const val WPC_ARGS_CONVERSATIONJOINEVENT_CARGS: Int = 10

typealias WPC_ARGS_CONVERSATIONLEAVEEVENT = Int

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_APPNAME: Int = 0

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_APPVERSION: Int = 1

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_ACCOUNTNAME: Int = 2

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_CONVID: Int = 3

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_LEAVINGIP: Int = 4

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_LEAVINGUSER: Int = 5

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_REASON: Int = 6

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_MEMBERCOUNT: Int = 7

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_MEMBER: Int = 8

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_FLAGS: Int = 9

const val WPC_ARGS_CONVERSATIONLEAVEEVENT_CARGS: Int = 10

typealias WPC_ARGS_CUSTOMEVENT = Int

const val WPC_ARGS_CUSTOMEVENT_PUBLISHER: Int = 0

const val WPC_ARGS_CUSTOMEVENT_APPNAME: Int = 1

const val WPC_ARGS_CUSTOMEVENT_APPVERSION: Int = 2

const val WPC_ARGS_CUSTOMEVENT_EVENT: Int = 3

const val WPC_ARGS_CUSTOMEVENT_VALUE1: Int = 4

const val WPC_ARGS_CUSTOMEVENT_VALUE2: Int = 5

const val WPC_ARGS_CUSTOMEVENT_VALUE3: Int = 6

const val WPC_ARGS_CUSTOMEVENT_BLOCKED: Int = 7

const val WPC_ARGS_CUSTOMEVENT_REASON: Int = 8

const val WPC_ARGS_CUSTOMEVENT_CARGS: Int = 9

typealias WPC_ARGS_EMAILCONTACTEVENT = Int

const val WPC_ARGS_EMAILCONTACTEVENT_APPNAME: Int = 0

const val WPC_ARGS_EMAILCONTACTEVENT_APPVERSION: Int = 1

const val WPC_ARGS_EMAILCONTACTEVENT_OLDNAME: Int = 2

const val WPC_ARGS_EMAILCONTACTEVENT_OLDID: Int = 3

const val WPC_ARGS_EMAILCONTACTEVENT_NEWNAME: Int = 4

const val WPC_ARGS_EMAILCONTACTEVENT_NEWID: Int = 5

const val WPC_ARGS_EMAILCONTACTEVENT_REASON: Int = 6

const val WPC_ARGS_EMAILCONTACTEVENT_EMAILACCOUNT: Int = 7

const val WPC_ARGS_EMAILCONTACTEVENT_CARGS: Int = 8

typealias WPC_ARGS_EMAILRECEIEVEDEVENT = Int

const val WPC_ARGS_EMAILRECEIEVEDEVENT_SENDER: Int = 0

const val WPC_ARGS_EMAILRECEIEVEDEVENT_APPNAME: Int = 1

const val WPC_ARGS_EMAILRECEIEVEDEVENT_APPVERSION: Int = 2

const val WPC_ARGS_EMAILRECEIEVEDEVENT_SUBJECT: Int = 3

const val WPC_ARGS_EMAILRECEIEVEDEVENT_REASON: Int = 4

const val WPC_ARGS_EMAILRECEIEVEDEVENT_RECIPCOUNT: Int = 5

const val WPC_ARGS_EMAILRECEIEVEDEVENT_RECIPIENT: Int = 6

const val WPC_ARGS_EMAILRECEIEVEDEVENT_ATTACHCOUNT: Int = 7

const val WPC_ARGS_EMAILRECEIEVEDEVENT_ATTACHMENTNAME: Int = 8

const val WPC_ARGS_EMAILRECEIEVEDEVENT_RECEIVEDTIME: Int = 9

const val WPC_ARGS_EMAILRECEIEVEDEVENT_EMAILACCOUNT: Int = 10

const val WPC_ARGS_EMAILRECEIEVEDEVENT_CARGS: Int = 11

typealias WPC_ARGS_EMAILSENTEVENT = Int

const val WPC_ARGS_EMAILSENTEVENT_SENDER: Int = 0

const val WPC_ARGS_EMAILSENTEVENT_APPNAME: Int = 1

const val WPC_ARGS_EMAILSENTEVENT_APPVERSION: Int = 2

const val WPC_ARGS_EMAILSENTEVENT_SUBJECT: Int = 3

const val WPC_ARGS_EMAILSENTEVENT_REASON: Int = 4

const val WPC_ARGS_EMAILSENTEVENT_RECIPCOUNT: Int = 5

const val WPC_ARGS_EMAILSENTEVENT_RECIPIENT: Int = 6

const val WPC_ARGS_EMAILSENTEVENT_ATTACHCOUNT: Int = 7

const val WPC_ARGS_EMAILSENTEVENT_ATTACHMENTNAME: Int = 8

const val WPC_ARGS_EMAILSENTEVENT_EMAILACCOUNT: Int = 9

const val WPC_ARGS_EMAILSENTEVENT_CARGS: Int = 10

typealias WPC_ARGS_FILEDOWNLOADEVENT = Int

const val WPC_ARGS_FILEDOWNLOADEVENT_URL: Int = 0

const val WPC_ARGS_FILEDOWNLOADEVENT_APPNAME: Int = 1

const val WPC_ARGS_FILEDOWNLOADEVENT_VERSION: Int = 2

const val WPC_ARGS_FILEDOWNLOADEVENT_BLOCKED: Int = 3

const val WPC_ARGS_FILEDOWNLOADEVENT_PATH: Int = 4

const val WPC_ARGS_FILEDOWNLOADEVENT_CARGS: Int = 5

typealias WPC_ARGS_GAMESTARTEVENT = Int

const val WPC_ARGS_GAMESTARTEVENT_APPID: Int = 0

const val WPC_ARGS_GAMESTARTEVENT_INSTANCEID: Int = 1

const val WPC_ARGS_GAMESTARTEVENT_APPVERSION: Int = 2

const val WPC_ARGS_GAMESTARTEVENT_PATH: Int = 3

const val WPC_ARGS_GAMESTARTEVENT_RATING: Int = 4

const val WPC_ARGS_GAMESTARTEVENT_RATINGSYSTEM: Int = 5

const val WPC_ARGS_GAMESTARTEVENT_REASON: Int = 6

const val WPC_ARGS_GAMESTARTEVENT_DESCCOUNT: Int = 7

const val WPC_ARGS_GAMESTARTEVENT_DESCRIPTOR: Int = 8

const val WPC_ARGS_GAMESTARTEVENT_PID: Int = 9

const val WPC_ARGS_GAMESTARTEVENT_CARGS: Int = 10

typealias WPC_ARGS_IMCONTACTEVENT = Int

const val WPC_ARGS_IMCONTACTEVENT_APPNAME: Int = 0

const val WPC_ARGS_IMCONTACTEVENT_APPVERSION: Int = 1

const val WPC_ARGS_IMCONTACTEVENT_ACCOUNTNAME: Int = 2

const val WPC_ARGS_IMCONTACTEVENT_OLDNAME: Int = 3

const val WPC_ARGS_IMCONTACTEVENT_OLDID: Int = 4

const val WPC_ARGS_IMCONTACTEVENT_NEWNAME: Int = 5

const val WPC_ARGS_IMCONTACTEVENT_NEWID: Int = 6

const val WPC_ARGS_IMCONTACTEVENT_REASON: Int = 7

const val WPC_ARGS_IMCONTACTEVENT_CARGS: Int = 8

typealias WPC_ARGS_IMFEATUREEVENT = Int

const val WPC_ARGS_IMFEATUREEVENT_APPNAME: Int = 0

const val WPC_ARGS_IMFEATUREEVENT_APPVERSION: Int = 1

const val WPC_ARGS_IMFEATUREEVENT_ACCOUNTNAME: Int = 2

const val WPC_ARGS_IMFEATUREEVENT_CONVID: Int = 3

const val WPC_ARGS_IMFEATUREEVENT_MEDIATYPE: Int = 4

const val WPC_ARGS_IMFEATUREEVENT_REASON: Int = 5

const val WPC_ARGS_IMFEATUREEVENT_RECIPCOUNT: Int = 6

const val WPC_ARGS_IMFEATUREEVENT_RECIPIENT: Int = 7

const val WPC_ARGS_IMFEATUREEVENT_SENDER: Int = 8

const val WPC_ARGS_IMFEATUREEVENT_SENDERIP: Int = 9

const val WPC_ARGS_IMFEATUREEVENT_DATA: Int = 10

const val WPC_ARGS_IMFEATUREEVENT_CARGS: Int = 11

typealias WPC_ARGS_MEDIADOWNLOADEVENT = Int

const val WPC_ARGS_MEDIADOWNLOADEVENT_APPNAME: Int = 0

const val WPC_ARGS_MEDIADOWNLOADEVENT_APPVERSION: Int = 1

const val WPC_ARGS_MEDIADOWNLOADEVENT_MEDIATYPE: Int = 2

const val WPC_ARGS_MEDIADOWNLOADEVENT_PATH: Int = 3

const val WPC_ARGS_MEDIADOWNLOADEVENT_TITLE: Int = 4

const val WPC_ARGS_MEDIADOWNLOADEVENT_PML: Int = 5

const val WPC_ARGS_MEDIADOWNLOADEVENT_ALBUM: Int = 6

const val WPC_ARGS_MEDIADOWNLOADEVENT_EXPLICIT: Int = 7

const val WPC_ARGS_MEDIADOWNLOADEVENT_REASON: Int = 8

const val WPC_ARGS_MEDIADOWNLOADEVENT_CARGS: Int = 9

typealias WPC_ARGS_MEDIAPLAYBACKEVENT = Int

const val WPC_ARGS_MEDIAPLAYBACKEVENT_APPNAME: Int = 0

const val WPC_ARGS_MEDIAPLAYBACKEVENT_APPVERSION: Int = 1

const val WPC_ARGS_MEDIAPLAYBACKEVENT_MEDIATYPE: Int = 2

const val WPC_ARGS_MEDIAPLAYBACKEVENT_PATH: Int = 3

const val WPC_ARGS_MEDIAPLAYBACKEVENT_TITLE: Int = 4

const val WPC_ARGS_MEDIAPLAYBACKEVENT_PML: Int = 5

const val WPC_ARGS_MEDIAPLAYBACKEVENT_ALBUM: Int = 6

const val WPC_ARGS_MEDIAPLAYBACKEVENT_EXPLICIT: Int = 7

const val WPC_ARGS_MEDIAPLAYBACKEVENT_REASON: Int = 8

const val WPC_ARGS_MEDIAPLAYBACKEVENT_CARGS: Int = 9

typealias WPC_ARGS_SAFERAPPBLOCKED = Int

const val WPC_ARGS_SAFERAPPBLOCKED_TIMESTAMP: Int = 0

const val WPC_ARGS_SAFERAPPBLOCKED_USERID: Int = 1

const val WPC_ARGS_SAFERAPPBLOCKED_PATH: Int = 2

const val WPC_ARGS_SAFERAPPBLOCKED_RULEID: Int = 3

const val WPC_ARGS_SAFERAPPBLOCKED_CARGS: Int = 4

typealias WPC_ARGS_SETTINGSCHANGEEVENT = Int

const val WPC_ARGS_SETTINGSCHANGEEVENT_CLASS: Int = 0

const val WPC_ARGS_SETTINGSCHANGEEVENT_SETTING: Int = 1

const val WPC_ARGS_SETTINGSCHANGEEVENT_OWNER: Int = 2

const val WPC_ARGS_SETTINGSCHANGEEVENT_OLDVAL: Int = 3

const val WPC_ARGS_SETTINGSCHANGEEVENT_NEWVAL: Int = 4

const val WPC_ARGS_SETTINGSCHANGEEVENT_REASON: Int = 5

const val WPC_ARGS_SETTINGSCHANGEEVENT_OPTIONAL: Int = 6

const val WPC_ARGS_SETTINGSCHANGEEVENT_CARGS: Int = 7

typealias WPC_ARGS_URLVISITEVENT = Int

const val WPC_ARGS_URLVISITEVENT_URL: Int = 0

const val WPC_ARGS_URLVISITEVENT_APPNAME: Int = 1

const val WPC_ARGS_URLVISITEVENT_VERSION: Int = 2

const val WPC_ARGS_URLVISITEVENT_REASON: Int = 3

const val WPC_ARGS_URLVISITEVENT_RATINGSYSTEMID: Int = 4

const val WPC_ARGS_URLVISITEVENT_CATCOUNT: Int = 5

const val WPC_ARGS_URLVISITEVENT_CATEGORY: Int = 6

const val WPC_ARGS_URLVISITEVENT_CARGS: Int = 7

typealias WPC_ARGS_WEBOVERRIDEEVENT = Int

const val WPC_ARGS_WEBOVERRIDEEVENT_USERID: Int = 0

const val WPC_ARGS_WEBOVERRIDEEVENT_URL: Int = 1

const val WPC_ARGS_WEBOVERRIDEEVENT_REASON: Int = 2

const val WPC_ARGS_WEBOVERRIDEEVENT_CARGS: Int = 3

typealias WPC_ARGS_WEBSITEVISITEVENT = Int

const val WPC_ARGS_WEBSITEVISITEVENT_URL: Int = 0

const val WPC_ARGS_WEBSITEVISITEVENT_DECISION: Int = 1

const val WPC_ARGS_WEBSITEVISITEVENT_CATEGORIES: Int = 2

const val WPC_ARGS_WEBSITEVISITEVENT_BLOCKEDCATEGORIES: Int = 3

const val WPC_ARGS_WEBSITEVISITEVENT_SERIALIZEDAPPLICATION: Int = 4

const val WPC_ARGS_WEBSITEVISITEVENT_TITLE: Int = 5

const val WPC_ARGS_WEBSITEVISITEVENT_CONTENTTYPE: Int = 6

const val WPC_ARGS_WEBSITEVISITEVENT_REFERRER: Int = 7

const val WPC_ARGS_WEBSITEVISITEVENT_TELEMETRY: Int = 8

const val WPC_ARGS_WEBSITEVISITEVENT_CARGS: Int = 9

typealias WPC_MEDIA_EXPLICIT = Int

const val WPC_MEDIA_EXPLICIT_FALSE: Int = 0

const val WPC_MEDIA_EXPLICIT_TRUE: Int = 1

const val WPC_MEDIA_EXPLICIT_UNKNOWN: Int = 2

typealias WPC_MEDIA_TYPE = Int

const val WPC_MEDIA_TYPE_OTHER: Int = 0

const val WPC_MEDIA_TYPE_DVD: Int = 1

const val WPC_MEDIA_TYPE_RECORDED_TV: Int = 2

const val WPC_MEDIA_TYPE_AUDIO_FILE: Int = 3

const val WPC_MEDIA_TYPE_CD_AUDIO: Int = 4

const val WPC_MEDIA_TYPE_VIDEO_FILE: Int = 5

const val WPC_MEDIA_TYPE_PICTURE_FILE: Int = 6

const val WPC_MEDIA_TYPE_MAX: Int = 7

typealias WPC_SETTINGS = Int

const val WPC_SETTINGS_WPC_EXTENSION_PATH: Int = 0

const val WPC_SETTINGS_WPC_EXTENSION_SILO: Int = 1

const val WPC_SETTINGS_WPC_EXTENSION_IMAGE_PATH: Int = 2

const val WPC_SETTINGS_WPC_EXTENSION_DISABLEDIMAGE_PATH: Int = 3

const val WPC_SETTINGS_WPC_EXTENSION_NAME: Int = 4

const val WPC_SETTINGS_WPC_EXTENSION_SUB_TITLE: Int = 5

const val WPC_SETTINGS_SYSTEM_CURRENT_RATING_SYSTEM: Int = 6

const val WPC_SETTINGS_SYSTEM_LAST_LOG_VIEW: Int = 7

const val WPC_SETTINGS_SYSTEM_LOG_VIEW_REMINDER_INTERVAL: Int = 8

const val WPC_SETTINGS_SYSTEM_HTTP_EXEMPTION_LIST: Int = 9

const val WPC_SETTINGS_SYSTEM_URL_EXEMPTION_LIST: Int = 10

const val WPC_SETTINGS_SYSTEM_FILTER_ID: Int = 11

const val WPC_SETTINGS_SYSTEM_FILTER_NAME: Int = 12

const val WPC_SETTINGS_SYSTEM_LOCALE: Int = 13

const val WPC_SETTINGS_ALLOW_BLOCK: Int = 14

const val WPC_SETTINGS_GAME_BLOCKED: Int = 15

const val WPC_SETTINGS_GAME_ALLOW_UNRATED: Int = 16

const val WPC_SETTINGS_GAME_MAX_ALLOWED: Int = 17

const val WPC_SETTINGS_GAME_DENIED_DESCRIPTORS: Int = 18

const val WPC_SETTINGS_USER_WPC_ENABLED: Int = 19

const val WPC_SETTINGS_USER_LOGGING_REQUIRED: Int = 20

const val WPC_SETTINGS_USER_HOURLY_RESTRICTIONS: Int = 21

const val WPC_SETTINGS_USER_OVERRRIDE_REQUESTS: Int = 22

const val WPC_SETTINGS_USER_LOGON_HOURS: Int = 23

const val WPC_SETTINGS_USER_APP_RESTRICTIONS: Int = 24

const val WPC_SETTINGS_WEB_FILTER_ON: Int = 25

const val WPC_SETTINGS_WEB_DOWNLOAD_BLOCKED: Int = 26

const val WPC_SETTINGS_WEB_FILTER_LEVEL: Int = 27

const val WPC_SETTINGS_WEB_BLOCKED_CATEGORY_LIST: Int = 28

const val WPC_SETTINGS_WEB_BLOCK_UNRATED: Int = 29

const val WPC_SETTINGS_WPC_ENABLED: Int = 30

const val WPC_SETTINGS_WPC_LOGGING_REQUIRED: Int = 31

const val WPC_SETTINGS_RATING_SYSTEM_PATH: Int = 32

const val WPC_SETTINGS_WPC_PROVIDER_CURRENT: Int = 33

const val WPC_SETTINGS_USER_TIME_ALLOWANCE: Int = 34

const val WPC_SETTINGS_USER_TIME_ALLOWANCE_RESTRICTIONS: Int = 35

const val WPC_SETTINGS_GAME_RESTRICTED: Int = 36

const val WPC_SETTING_COUNT: Int = 37

val WindowsParentalControls: CValue<GUID> get() = guidOf(0xe77cc89bu, 0x7401u, 0x4c04u, 0x8ced149db35add04uL)

val WpcProviderSupport: CValue<GUID> get() = guidOf(0xbb18c7a0u, 0x2186u, 0x4be0u, 0x97d804847b628e02uL)

val WpcSettingsProvider: CValue<GUID> get() = guidOf(0x355dffaau, 0x3b9fu, 0x435cu, 0xb4285d44290bc5f2uL)

