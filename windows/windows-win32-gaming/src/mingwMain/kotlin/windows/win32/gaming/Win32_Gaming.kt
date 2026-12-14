@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.gaming

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(36)

const val ID_GDF_XML_STR: String = "__GDF_XML"

const val ID_GDF_THUMBNAIL_STR: String = "__GDF_THUMBNAIL"

fun HasExpandedResources(hasExpandedResources: CPointer<*>?): Int = proc(procs, 0, "api-ms-win-gaming-expandedresources-l1-1-0.dll", "HasExpandedResources").toCPointer<CFunction<(Long) -> Int>>()!!(address(hasExpandedResources))

fun HasExpandedResources(hasExpandedResources: CValuesRef<*>?): Int = memScoped { HasExpandedResources(hasExpandedResources?.getPointer(this)) }

fun GetExpandedResourceExclusiveCpuCount(exclusiveCpuCount: CPointer<*>?): Int = proc(procs, 1, "api-ms-win-gaming-expandedresources-l1-1-0.dll", "GetExpandedResourceExclusiveCpuCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(exclusiveCpuCount))

fun GetExpandedResourceExclusiveCpuCount(exclusiveCpuCount: CValuesRef<*>?): Int = memScoped { GetExpandedResourceExclusiveCpuCount(exclusiveCpuCount?.getPointer(this)) }

fun ReleaseExclusiveCpuSets(): Int = proc(procs, 2, "api-ms-win-gaming-expandedresources-l1-1-0.dll", "ReleaseExclusiveCpuSets").toCPointer<CFunction<() -> Int>>()!!()

fun IsGamingFullScreenExperienceSupported(): Int = proc(procs, 3, "api-ms-win-gaming-experience-l1-1-0.dll", "IsGamingFullScreenExperienceSupported").toCPointer<CFunction<() -> Int>>()!!()

fun IsGamingFullScreenExperienceActive(): Int = proc(procs, 4, "api-ms-win-gaming-experience-l1-1-0.dll", "IsGamingFullScreenExperienceActive").toCPointer<CFunction<() -> Int>>()!!()

fun CanSetGamingFullScreenExperience(): Int = proc(procs, 5, "api-ms-win-gaming-experience-l1-1-0.dll", "CanSetGamingFullScreenExperience").toCPointer<CFunction<() -> Int>>()!!()

fun SetGamingFullScreenExperience(active: Int): Int = proc(procs, 6, "api-ms-win-gaming-experience-l1-1-0.dll", "SetGamingFullScreenExperience").toCPointer<CFunction<(Int) -> Int>>()!!(active)

fun RegisterGamingFullScreenExperienceChangeNotification(routine: CPointer<*>?, context: CPointer<*>?, registration: CPointer<*>?): Int = proc(procs, 7, "api-ms-win-gaming-experience-l1-1-0.dll", "RegisterGamingFullScreenExperienceChangeNotification").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(routine), address(context), address(registration))

fun RegisterGamingFullScreenExperienceChangeNotification(routine: CValuesRef<*>?, context: CValuesRef<*>?, registration: CValuesRef<*>?): Int = memScoped { RegisterGamingFullScreenExperienceChangeNotification(routine?.getPointer(this), context?.getPointer(this), registration?.getPointer(this)) }

fun UnregisterGamingFullScreenExperienceChangeNotification(registration: CPointer<*>?): Unit = proc(procs, 8, "api-ms-win-gaming-experience-l1-1-0.dll", "UnregisterGamingFullScreenExperienceChangeNotification").toCPointer<CFunction<(Long) -> Unit>>()!!(address(registration))

fun UnregisterGamingFullScreenExperienceChangeNotification(registration: CValuesRef<*>?): Unit = memScoped { UnregisterGamingFullScreenExperienceChangeNotification(registration?.getPointer(this)) }

fun GetGamingDeviceModelInformation(information: CPointer<*>?): Int = proc(procs, 9, "api-ms-win-gaming-deviceinformation-l1-1-0.dll", "GetGamingDeviceModelInformation").toCPointer<CFunction<(Long) -> Int>>()!!(address(information))

fun GetGamingDeviceModelInformation(information: CValuesRef<*>?): Int = memScoped { GetGamingDeviceModelInformation(information?.getPointer(this)) }

fun ShowGameInviteUI(serviceConfigurationId: CPointer<*>?, sessionTemplateName: CPointer<*>?, sessionId: CPointer<*>?, invitationDisplayText: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 10, "api-ms-win-gaming-tcui-l1-1-0.dll", "ShowGameInviteUI").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(serviceConfigurationId), address(sessionTemplateName), address(sessionId), address(invitationDisplayText), address(completionRoutine), address(context))

fun ShowGameInviteUI(serviceConfigurationId: CValuesRef<*>?, sessionTemplateName: CValuesRef<*>?, sessionId: CValuesRef<*>?, invitationDisplayText: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInviteUI(serviceConfigurationId?.getPointer(this), sessionTemplateName?.getPointer(this), sessionId?.getPointer(this), invitationDisplayText?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowPlayerPickerUI(promptDisplayText: CPointer<*>?, xuids: CPointer<*>?, xuidsCount: ULong, preSelectedXuids: CPointer<*>?, preSelectedXuidsCount: ULong, minSelectionCount: ULong, maxSelectionCount: ULong, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 11, "api-ms-win-gaming-tcui-l1-1-0.dll", "ShowPlayerPickerUI").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(promptDisplayText), address(xuids), xuidsCount.toLong(), address(preSelectedXuids), preSelectedXuidsCount.toLong(), minSelectionCount.toLong(), maxSelectionCount.toLong(), address(completionRoutine), address(context))

fun ShowPlayerPickerUI(promptDisplayText: CValuesRef<*>?, xuids: CValuesRef<*>?, xuidsCount: ULong, preSelectedXuids: CValuesRef<*>?, preSelectedXuidsCount: ULong, minSelectionCount: ULong, maxSelectionCount: ULong, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowPlayerPickerUI(promptDisplayText?.getPointer(this), xuids?.getPointer(this), xuidsCount, preSelectedXuids?.getPointer(this), preSelectedXuidsCount, minSelectionCount, maxSelectionCount, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowProfileCardUI(targetUserXuid: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 12, "api-ms-win-gaming-tcui-l1-1-0.dll", "ShowProfileCardUI").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(targetUserXuid), address(completionRoutine), address(context))

fun ShowProfileCardUI(targetUserXuid: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowProfileCardUI(targetUserXuid?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowChangeFriendRelationshipUI(targetUserXuid: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 13, "api-ms-win-gaming-tcui-l1-1-0.dll", "ShowChangeFriendRelationshipUI").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(targetUserXuid), address(completionRoutine), address(context))

fun ShowChangeFriendRelationshipUI(targetUserXuid: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowChangeFriendRelationshipUI(targetUserXuid?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowTitleAchievementsUI(titleId: UInt, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 14, "api-ms-win-gaming-tcui-l1-1-0.dll", "ShowTitleAchievementsUI").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(titleId.toInt(), address(completionRoutine), address(context))

fun ShowTitleAchievementsUI(titleId: UInt, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowTitleAchievementsUI(titleId, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ProcessPendingGameUI(waitForCompletion: Int): Int = proc(procs, 15, "api-ms-win-gaming-tcui-l1-1-0.dll", "ProcessPendingGameUI").toCPointer<CFunction<(Int) -> Int>>()!!(waitForCompletion)

fun TryCancelPendingGameUI(): Int = proc(procs, 16, "api-ms-win-gaming-tcui-l1-1-0.dll", "TryCancelPendingGameUI").toCPointer<CFunction<() -> Int>>()!!()

fun CheckGamingPrivilegeWithUI(privilegeId: UInt, scope: CPointer<*>?, policy: CPointer<*>?, friendlyMessage: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 17, "api-ms-win-gaming-tcui-l1-1-1.dll", "CheckGamingPrivilegeWithUI").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(privilegeId.toInt(), address(scope), address(policy), address(friendlyMessage), address(completionRoutine), address(context))

fun CheckGamingPrivilegeWithUI(privilegeId: UInt, scope: CValuesRef<*>?, policy: CValuesRef<*>?, friendlyMessage: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { CheckGamingPrivilegeWithUI(privilegeId, scope?.getPointer(this), policy?.getPointer(this), friendlyMessage?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun CheckGamingPrivilegeSilently(privilegeId: UInt, scope: CPointer<*>?, policy: CPointer<*>?, hasPrivilege: CPointer<*>?): Int = proc(procs, 18, "api-ms-win-gaming-tcui-l1-1-1.dll", "CheckGamingPrivilegeSilently").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(privilegeId.toInt(), address(scope), address(policy), address(hasPrivilege))

fun CheckGamingPrivilegeSilently(privilegeId: UInt, scope: CValuesRef<*>?, policy: CValuesRef<*>?, hasPrivilege: CValuesRef<*>?): Int = memScoped { CheckGamingPrivilegeSilently(privilegeId, scope?.getPointer(this), policy?.getPointer(this), hasPrivilege?.getPointer(this)) }

fun ShowGameInviteUIForUser(user: CPointer<*>?, serviceConfigurationId: CPointer<*>?, sessionTemplateName: CPointer<*>?, sessionId: CPointer<*>?, invitationDisplayText: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 19, "api-ms-win-gaming-tcui-l1-1-2.dll", "ShowGameInviteUIForUser").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(user), address(serviceConfigurationId), address(sessionTemplateName), address(sessionId), address(invitationDisplayText), address(completionRoutine), address(context))

fun ShowGameInviteUIForUser(user: CValuesRef<*>?, serviceConfigurationId: CValuesRef<*>?, sessionTemplateName: CValuesRef<*>?, sessionId: CValuesRef<*>?, invitationDisplayText: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInviteUIForUser(user?.getPointer(this), serviceConfigurationId?.getPointer(this), sessionTemplateName?.getPointer(this), sessionId?.getPointer(this), invitationDisplayText?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowPlayerPickerUIForUser(user: CPointer<*>?, promptDisplayText: CPointer<*>?, xuids: CPointer<*>?, xuidsCount: ULong, preSelectedXuids: CPointer<*>?, preSelectedXuidsCount: ULong, minSelectionCount: ULong, maxSelectionCount: ULong, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 20, "api-ms-win-gaming-tcui-l1-1-2.dll", "ShowPlayerPickerUIForUser").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(user), address(promptDisplayText), address(xuids), xuidsCount.toLong(), address(preSelectedXuids), preSelectedXuidsCount.toLong(), minSelectionCount.toLong(), maxSelectionCount.toLong(), address(completionRoutine), address(context))

fun ShowPlayerPickerUIForUser(user: CValuesRef<*>?, promptDisplayText: CValuesRef<*>?, xuids: CValuesRef<*>?, xuidsCount: ULong, preSelectedXuids: CValuesRef<*>?, preSelectedXuidsCount: ULong, minSelectionCount: ULong, maxSelectionCount: ULong, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowPlayerPickerUIForUser(user?.getPointer(this), promptDisplayText?.getPointer(this), xuids?.getPointer(this), xuidsCount, preSelectedXuids?.getPointer(this), preSelectedXuidsCount, minSelectionCount, maxSelectionCount, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowProfileCardUIForUser(user: CPointer<*>?, targetUserXuid: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 21, "api-ms-win-gaming-tcui-l1-1-2.dll", "ShowProfileCardUIForUser").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(user), address(targetUserXuid), address(completionRoutine), address(context))

fun ShowProfileCardUIForUser(user: CValuesRef<*>?, targetUserXuid: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowProfileCardUIForUser(user?.getPointer(this), targetUserXuid?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowChangeFriendRelationshipUIForUser(user: CPointer<*>?, targetUserXuid: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 22, "api-ms-win-gaming-tcui-l1-1-2.dll", "ShowChangeFriendRelationshipUIForUser").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(user), address(targetUserXuid), address(completionRoutine), address(context))

fun ShowChangeFriendRelationshipUIForUser(user: CValuesRef<*>?, targetUserXuid: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowChangeFriendRelationshipUIForUser(user?.getPointer(this), targetUserXuid?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowTitleAchievementsUIForUser(user: CPointer<*>?, titleId: UInt, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 23, "api-ms-win-gaming-tcui-l1-1-2.dll", "ShowTitleAchievementsUIForUser").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(user), titleId.toInt(), address(completionRoutine), address(context))

fun ShowTitleAchievementsUIForUser(user: CValuesRef<*>?, titleId: UInt, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowTitleAchievementsUIForUser(user?.getPointer(this), titleId, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun CheckGamingPrivilegeWithUIForUser(user: CPointer<*>?, privilegeId: UInt, scope: CPointer<*>?, policy: CPointer<*>?, friendlyMessage: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 24, "api-ms-win-gaming-tcui-l1-1-2.dll", "CheckGamingPrivilegeWithUIForUser").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(user), privilegeId.toInt(), address(scope), address(policy), address(friendlyMessage), address(completionRoutine), address(context))

fun CheckGamingPrivilegeWithUIForUser(user: CValuesRef<*>?, privilegeId: UInt, scope: CValuesRef<*>?, policy: CValuesRef<*>?, friendlyMessage: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { CheckGamingPrivilegeWithUIForUser(user?.getPointer(this), privilegeId, scope?.getPointer(this), policy?.getPointer(this), friendlyMessage?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun CheckGamingPrivilegeSilentlyForUser(user: CPointer<*>?, privilegeId: UInt, scope: CPointer<*>?, policy: CPointer<*>?, hasPrivilege: CPointer<*>?): Int = proc(procs, 25, "api-ms-win-gaming-tcui-l1-1-2.dll", "CheckGamingPrivilegeSilentlyForUser").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(user), privilegeId.toInt(), address(scope), address(policy), address(hasPrivilege))

fun CheckGamingPrivilegeSilentlyForUser(user: CValuesRef<*>?, privilegeId: UInt, scope: CValuesRef<*>?, policy: CValuesRef<*>?, hasPrivilege: CValuesRef<*>?): Int = memScoped { CheckGamingPrivilegeSilentlyForUser(user?.getPointer(this), privilegeId, scope?.getPointer(this), policy?.getPointer(this), hasPrivilege?.getPointer(this)) }

fun ShowGameInviteUIWithContext(serviceConfigurationId: CPointer<*>?, sessionTemplateName: CPointer<*>?, sessionId: CPointer<*>?, invitationDisplayText: CPointer<*>?, customActivationContext: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 26, "api-ms-win-gaming-tcui-l1-1-3.dll", "ShowGameInviteUIWithContext").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(serviceConfigurationId), address(sessionTemplateName), address(sessionId), address(invitationDisplayText), address(customActivationContext), address(completionRoutine), address(context))

fun ShowGameInviteUIWithContext(serviceConfigurationId: CValuesRef<*>?, sessionTemplateName: CValuesRef<*>?, sessionId: CValuesRef<*>?, invitationDisplayText: CValuesRef<*>?, customActivationContext: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInviteUIWithContext(serviceConfigurationId?.getPointer(this), sessionTemplateName?.getPointer(this), sessionId?.getPointer(this), invitationDisplayText?.getPointer(this), customActivationContext?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowGameInviteUIWithContextForUser(user: CPointer<*>?, serviceConfigurationId: CPointer<*>?, sessionTemplateName: CPointer<*>?, sessionId: CPointer<*>?, invitationDisplayText: CPointer<*>?, customActivationContext: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 27, "api-ms-win-gaming-tcui-l1-1-3.dll", "ShowGameInviteUIWithContextForUser").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(user), address(serviceConfigurationId), address(sessionTemplateName), address(sessionId), address(invitationDisplayText), address(customActivationContext), address(completionRoutine), address(context))

fun ShowGameInviteUIWithContextForUser(user: CValuesRef<*>?, serviceConfigurationId: CValuesRef<*>?, sessionTemplateName: CValuesRef<*>?, sessionId: CValuesRef<*>?, invitationDisplayText: CValuesRef<*>?, customActivationContext: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInviteUIWithContextForUser(user?.getPointer(this), serviceConfigurationId?.getPointer(this), sessionTemplateName?.getPointer(this), sessionId?.getPointer(this), invitationDisplayText?.getPointer(this), customActivationContext?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowGameInfoUI(titleId: UInt, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 28, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowGameInfoUI").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(titleId.toInt(), address(completionRoutine), address(context))

fun ShowGameInfoUI(titleId: UInt, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInfoUI(titleId, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowGameInfoUIForUser(user: CPointer<*>?, titleId: UInt, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 29, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowGameInfoUIForUser").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(user), titleId.toInt(), address(completionRoutine), address(context))

fun ShowGameInfoUIForUser(user: CValuesRef<*>?, titleId: UInt, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowGameInfoUIForUser(user?.getPointer(this), titleId, completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowFindFriendsUI(completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 30, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowFindFriendsUI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(completionRoutine), address(context))

fun ShowFindFriendsUI(completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowFindFriendsUI(completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowFindFriendsUIForUser(user: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 31, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowFindFriendsUIForUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(user), address(completionRoutine), address(context))

fun ShowFindFriendsUIForUser(user: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowFindFriendsUIForUser(user?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowCustomizeUserProfileUI(completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 32, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowCustomizeUserProfileUI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(completionRoutine), address(context))

fun ShowCustomizeUserProfileUI(completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowCustomizeUserProfileUI(completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowCustomizeUserProfileUIForUser(user: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 33, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowCustomizeUserProfileUIForUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(user), address(completionRoutine), address(context))

fun ShowCustomizeUserProfileUIForUser(user: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowCustomizeUserProfileUIForUser(user?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowUserSettingsUI(completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 34, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowUserSettingsUI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(completionRoutine), address(context))

fun ShowUserSettingsUI(completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowUserSettingsUI(completionRoutine?.getPointer(this), context?.getPointer(this)) }

fun ShowUserSettingsUIForUser(user: CPointer<*>?, completionRoutine: CPointer<*>?, context: CPointer<*>?): Int = proc(procs, 35, "api-ms-win-gaming-tcui-l1-1-4.dll", "ShowUserSettingsUIForUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(user), address(completionRoutine), address(context))

fun ShowUserSettingsUIForUser(user: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, context: CValuesRef<*>?): Int = memScoped { ShowUserSettingsUIForUser(user?.getPointer(this), completionRoutine?.getPointer(this), context?.getPointer(this)) }

typealias GAMESTATS_OPEN_RESULT = Int

const val GAMESTATS_OPEN_CREATED: Int = 0

const val GAMESTATS_OPEN_OPENED: Int = 1

typealias GAMESTATS_OPEN_TYPE = Int

const val GAMESTATS_OPEN_OPENORCREATE: Int = 0

const val GAMESTATS_OPEN_OPENONLY: Int = 1

typealias GAME_INSTALL_SCOPE = Int

const val GIS_NOT_INSTALLED: Int = 1

const val GIS_CURRENT_USER: Int = 2

const val GIS_ALL_USERS: Int = 3

typealias GAMING_DEVICE_DEVICE_ID = Int

const val GAMING_DEVICE_DEVICE_ID_NONE: Int = 0

const val GAMING_DEVICE_DEVICE_ID_XBOX_ONE: Int = 1988865574

const val GAMING_DEVICE_DEVICE_ID_XBOX_ONE_S: Int = 712204761

const val GAMING_DEVICE_DEVICE_ID_XBOX_ONE_X: Int = 1523980231

const val GAMING_DEVICE_DEVICE_ID_XBOX_ONE_X_DEVKIT: Int = 284675555

const val GAMING_DEVICE_DEVICE_ID_XBOX_SERIES_S: Int = 489159355

const val GAMING_DEVICE_DEVICE_ID_XBOX_SERIES_X: Int = 796540415

const val GAMING_DEVICE_DEVICE_ID_XBOX_SERIES_X_DEVKIT: Int = -561359263

class GAMING_DEVICE_MODEL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var vendorId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var deviceId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias GAMING_DEVICE_VENDOR_ID = Int

const val GAMING_DEVICE_VENDOR_ID_NONE: Int = 0

const val GAMING_DEVICE_VENDOR_ID_MICROSOFT: Int = -1024700366

typealias GAMING_FULL_SCREEN_EXPERIENCE_REGISTRATION = COpaquePointer?

val GameExplorer: CValue<GUID> get() = guidOf(0x9a5ea990u, 0x3034u, 0x4d6fu, 0x912801f3c61022bcuL)

val GameStatistics: CValue<GUID> get() = guidOf(0xdbc85a2cu, 0xc0dcu, 0x4961u, 0xb6e2d28b62c11ad4uL)

private fun abiIGameExplorer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIGameExplorer_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIGameExplorer_5(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIGameExplorer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGameExplorer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddGame(bstrGDFBinaryPath: CPointer<*>?, bstrGameInstallDirectory: CPointer<*>?, installScope: Int, pguidInstanceID: CPointer<*>?): Int = checkHresult(abiIGameExplorer_3(ptr, bstrGDFBinaryPath, bstrGameInstallDirectory, installScope, pguidInstanceID))
    fun AddGame(bstrGDFBinaryPath: CValuesRef<*>?, bstrGameInstallDirectory: CValuesRef<*>?, installScope: Int, pguidInstanceID: CValuesRef<*>?): Int = memScoped { AddGame(bstrGDFBinaryPath?.getPointer(this), bstrGameInstallDirectory?.getPointer(this), installScope, pguidInstanceID?.getPointer(this)) }
    fun RemoveGame(guidInstanceID: CValue<GUID>): Int = checkHresult(abiIGameExplorer_4(ptr, guidInstanceID))
    fun UpdateGame(guidInstanceID: CValue<GUID>): Int = checkHresult(abiIGameExplorer_5(ptr, guidInstanceID))
    fun VerifyAccess(bstrGDFBinaryPath: CPointer<*>?, pfHasAccess: CPointer<*>?): Int = checkHresult(abiIGameExplorer_6(ptr, bstrGDFBinaryPath, pfHasAccess))
    fun VerifyAccess(bstrGDFBinaryPath: CValuesRef<*>?, pfHasAccess: CValuesRef<*>?): Int = memScoped { VerifyAccess(bstrGDFBinaryPath?.getPointer(this), pfHasAccess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7b2fb72u, 0xd728u, 0x49b3u, 0xa5f218ebf5f1349euL)
    }
}

interface IGameExplorerImpl {
    fun AddGame(bstrGDFBinaryPath: COpaquePointer?, bstrGameInstallDirectory: COpaquePointer?, installScope: Int, pguidInstanceID: COpaquePointer?): Int
    fun VerifyAccess(bstrGDFBinaryPath: COpaquePointer?, pfHasAccess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7b2fb72u, 0xd728u, 0x49b3u, 0xa5f218ebf5f1349euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7b2fb72u, 0xd728u, 0x49b3u, 0xa5f218ebf5f1349euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IGameExplorerImpl).AddGame(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameExplorerImpl).VerifyAccess(a0, a1) } },
            ))
        }
    }
}

private fun abiIGameExplorer2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIGameExplorer2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameExplorer2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGameExplorer2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InstallGame(binaryGDFPath: CPointer<*>?, installDirectory: CPointer<*>?, installScope: Int): Int = checkHresult(abiIGameExplorer2_3(ptr, binaryGDFPath, installDirectory, installScope))
    fun InstallGame(binaryGDFPath: CValuesRef<*>?, installDirectory: CValuesRef<*>?, installScope: Int): Int = memScoped { InstallGame(binaryGDFPath?.getPointer(this), installDirectory?.getPointer(this), installScope) }
    fun UninstallGame(binaryGDFPath: CPointer<*>?): Int = checkHresult(abiIGameExplorer2_4(ptr, binaryGDFPath))
    fun UninstallGame(binaryGDFPath: CValuesRef<*>?): Int = memScoped { UninstallGame(binaryGDFPath?.getPointer(this)) }
    fun CheckAccess(binaryGDFPath: CPointer<*>?, pHasAccess: CPointer<*>?): Int = checkHresult(abiIGameExplorer2_5(ptr, binaryGDFPath, pHasAccess))
    fun CheckAccess(binaryGDFPath: CValuesRef<*>?, pHasAccess: CValuesRef<*>?): Int = memScoped { CheckAccess(binaryGDFPath?.getPointer(this), pHasAccess?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86874aa7u, 0xa1edu, 0x450du, 0xa7ebb89e20b2fff3uL)
    }
}

interface IGameExplorer2Impl {
    fun InstallGame(binaryGDFPath: COpaquePointer?, installDirectory: COpaquePointer?, installScope: Int): Int
    fun UninstallGame(binaryGDFPath: COpaquePointer?): Int
    fun CheckAccess(binaryGDFPath: COpaquePointer?, pHasAccess: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86874aa7u, 0xa1edu, 0x450du, 0xa7ebb89e20b2fff3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86874aa7u, 0xa1edu, 0x450du, 0xa7ebb89e20b2fff3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IGameExplorer2Impl).InstallGame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameExplorer2Impl).UninstallGame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameExplorer2Impl).CheckAccess(a0, a1) } },
            ))
        }
    }
}

private fun abiIGameStatistics_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameStatistics_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameStatistics_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameStatistics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameStatistics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameStatistics_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGameStatistics_9(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGameStatistics_10(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIGameStatistics_11(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIGameStatistics_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGameStatistics_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGameStatistics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGameStatistics(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMaxCategoryLength(cch: CPointer<*>?): Int = checkHresult(abiIGameStatistics_3(ptr, cch))
    fun GetMaxCategoryLength(cch: CValuesRef<*>?): Int = memScoped { GetMaxCategoryLength(cch?.getPointer(this)) }
    fun GetMaxNameLength(cch: CPointer<*>?): Int = checkHresult(abiIGameStatistics_4(ptr, cch))
    fun GetMaxNameLength(cch: CValuesRef<*>?): Int = memScoped { GetMaxNameLength(cch?.getPointer(this)) }
    fun GetMaxValueLength(cch: CPointer<*>?): Int = checkHresult(abiIGameStatistics_5(ptr, cch))
    fun GetMaxValueLength(cch: CValuesRef<*>?): Int = memScoped { GetMaxValueLength(cch?.getPointer(this)) }
    fun GetMaxCategories(pMax: CPointer<*>?): Int = checkHresult(abiIGameStatistics_6(ptr, pMax))
    fun GetMaxCategories(pMax: CValuesRef<*>?): Int = memScoped { GetMaxCategories(pMax?.getPointer(this)) }
    fun GetMaxStatsPerCategory(pMax: CPointer<*>?): Int = checkHresult(abiIGameStatistics_7(ptr, pMax))
    fun GetMaxStatsPerCategory(pMax: CValuesRef<*>?): Int = memScoped { GetMaxStatsPerCategory(pMax?.getPointer(this)) }
    fun SetCategoryTitle(categoryIndex: UShort, title: CPointer<*>?): Int = checkHresult(abiIGameStatistics_8(ptr, categoryIndex, title))
    fun SetCategoryTitle(categoryIndex: UShort, title: CValuesRef<*>?): Int = memScoped { SetCategoryTitle(categoryIndex, title?.getPointer(this)) }
    fun GetCategoryTitle(categoryIndex: UShort, pTitle: CPointer<*>?): Int = checkHresult(abiIGameStatistics_9(ptr, categoryIndex, pTitle))
    fun GetCategoryTitle(categoryIndex: UShort, pTitle: CValuesRef<*>?): Int = memScoped { GetCategoryTitle(categoryIndex, pTitle?.getPointer(this)) }
    fun GetStatistic(categoryIndex: UShort, statIndex: UShort, pName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIGameStatistics_10(ptr, categoryIndex, statIndex, pName, pValue))
    fun GetStatistic(categoryIndex: UShort, statIndex: UShort, pName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetStatistic(categoryIndex, statIndex, pName?.getPointer(this), pValue?.getPointer(this)) }
    fun SetStatistic(categoryIndex: UShort, statIndex: UShort, name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIGameStatistics_11(ptr, categoryIndex, statIndex, name, value0))
    fun SetStatistic(categoryIndex: UShort, statIndex: UShort, name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetStatistic(categoryIndex, statIndex, name?.getPointer(this), value0?.getPointer(this)) }
    fun Save(trackChanges: Int): Int = checkHresult(abiIGameStatistics_12(ptr, trackChanges))
    fun SetLastPlayedCategory(categoryIndex: UInt): Int = checkHresult(abiIGameStatistics_13(ptr, categoryIndex))
    fun GetLastPlayedCategory(pCategoryIndex: CPointer<*>?): Int = checkHresult(abiIGameStatistics_14(ptr, pCategoryIndex))
    fun GetLastPlayedCategory(pCategoryIndex: CValuesRef<*>?): Int = memScoped { GetLastPlayedCategory(pCategoryIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3887c9cau, 0x4a0u, 0x42aeu, 0xbc4c5fa6c7721145uL)
    }
}

interface IGameStatisticsImpl {
    fun GetMaxCategoryLength(cch: COpaquePointer?): Int
    fun GetMaxNameLength(cch: COpaquePointer?): Int
    fun GetMaxValueLength(cch: COpaquePointer?): Int
    fun GetMaxCategories(pMax: COpaquePointer?): Int
    fun GetMaxStatsPerCategory(pMax: COpaquePointer?): Int
    fun SetCategoryTitle(categoryIndex: UShort, title: COpaquePointer?): Int
    fun GetCategoryTitle(categoryIndex: UShort, pTitle: COpaquePointer?): Int
    fun GetStatistic(categoryIndex: UShort, statIndex: UShort, pName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetStatistic(categoryIndex: UShort, statIndex: UShort, name: COpaquePointer?, value0: COpaquePointer?): Int
    fun Save(trackChanges: Int): Int
    fun SetLastPlayedCategory(categoryIndex: UInt): Int
    fun GetLastPlayedCategory(pCategoryIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3887c9cau, 0x4a0u, 0x42aeu, 0xbc4c5fa6c7721145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3887c9cau, 0x4a0u, 0x42aeu, 0xbc4c5fa6c7721145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetMaxCategoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetMaxNameLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetMaxValueLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetMaxCategories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetMaxStatsPerCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).SetCategoryTitle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetCategoryTitle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetStatistic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).SetStatistic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGameStatisticsImpl).Save(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IGameStatisticsImpl).SetLastPlayedCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsImpl).GetLastPlayedCategory(a0) } },
            ))
        }
    }
}

private fun abiIGameStatisticsMgr_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIGameStatisticsMgr_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGameStatisticsMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGameStatistics(GDFBinaryPath: CPointer<*>?, openType: Int, pOpenResult: CPointer<*>?, ppiStats: CPointer<*>?): Int = checkHresult(abiIGameStatisticsMgr_3(ptr, GDFBinaryPath, openType, pOpenResult, ppiStats))
    fun GetGameStatistics(GDFBinaryPath: CValuesRef<*>?, openType: Int, pOpenResult: CValuesRef<*>?, ppiStats: CValuesRef<*>?): Int = memScoped { GetGameStatistics(GDFBinaryPath?.getPointer(this), openType, pOpenResult?.getPointer(this), ppiStats?.getPointer(this)) }
    fun RemoveGameStatistics(GDFBinaryPath: CPointer<*>?): Int = checkHresult(abiIGameStatisticsMgr_4(ptr, GDFBinaryPath))
    fun RemoveGameStatistics(GDFBinaryPath: CValuesRef<*>?): Int = memScoped { RemoveGameStatistics(GDFBinaryPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaff3ea11u, 0xe70eu, 0x407du, 0x95dd35e612c41ce2uL)
    }
}

interface IGameStatisticsMgrImpl {
    fun GetGameStatistics(GDFBinaryPath: COpaquePointer?, openType: Int, pOpenResult: COpaquePointer?, ppiStats: COpaquePointer?): Int
    fun RemoveGameStatistics(GDFBinaryPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaff3ea11u, 0xe70eu, 0x407du, 0x95dd35e612c41ce2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaff3ea11u, 0xe70eu, 0x407du, 0x95dd35e612c41ce2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameStatisticsMgrImpl).GetGameStatistics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameStatisticsMgrImpl).RemoveGameStatistics(a0) } },
            ))
        }
    }
}

private fun abiIXblIdpAuthManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXblIdpAuthManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXblIdpAuthManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXblIdpAuthManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: Int, a10: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), a8.toInt(), a9, address(a10))

open class IXblIdpAuthManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGamerAccount(msaAccountId: CPointer<*>?, xuid: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_3(ptr, msaAccountId, xuid))
    fun SetGamerAccount(msaAccountId: CValuesRef<*>?, xuid: CValuesRef<*>?): Int = memScoped { SetGamerAccount(msaAccountId?.getPointer(this), xuid?.getPointer(this)) }
    fun GetGamerAccount(msaAccountId: CPointer<*>?, xuid: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_4(ptr, msaAccountId, xuid))
    fun GetGamerAccount(msaAccountId: CValuesRef<*>?, xuid: CValuesRef<*>?): Int = memScoped { GetGamerAccount(msaAccountId?.getPointer(this), xuid?.getPointer(this)) }
    fun SetAppViewInitialized(appSid: CPointer<*>?, msaAccountId: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_5(ptr, appSid, msaAccountId))
    fun SetAppViewInitialized(appSid: CValuesRef<*>?, msaAccountId: CValuesRef<*>?): Int = memScoped { SetAppViewInitialized(appSid?.getPointer(this), msaAccountId?.getPointer(this)) }
    fun GetEnvironment(environment: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_6(ptr, environment))
    fun GetEnvironment(environment: CValuesRef<*>?): Int = memScoped { GetEnvironment(environment?.getPointer(this)) }
    fun GetSandbox(sandbox: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_7(ptr, sandbox))
    fun GetSandbox(sandbox: CValuesRef<*>?): Int = memScoped { GetSandbox(sandbox?.getPointer(this)) }
    fun GetTokenAndSignatureWithTokenResult(msaAccountId: CPointer<*>?, appSid: CPointer<*>?, msaTarget: CPointer<*>?, msaPolicy: CPointer<*>?, httpMethod: CPointer<*>?, uri: CPointer<*>?, headers: CPointer<*>?, body: CPointer<*>?, bodySize: UInt, forceRefresh: Int, result: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager_8(ptr, msaAccountId, appSid, msaTarget, msaPolicy, httpMethod, uri, headers, body, bodySize, forceRefresh, result))
    fun GetTokenAndSignatureWithTokenResult(msaAccountId: CValuesRef<*>?, appSid: CValuesRef<*>?, msaTarget: CValuesRef<*>?, msaPolicy: CValuesRef<*>?, httpMethod: CValuesRef<*>?, uri: CValuesRef<*>?, headers: CValuesRef<*>?, body: CValuesRef<*>?, bodySize: UInt, forceRefresh: Int, result: CValuesRef<*>?): Int = memScoped { GetTokenAndSignatureWithTokenResult(msaAccountId?.getPointer(this), appSid?.getPointer(this), msaTarget?.getPointer(this), msaPolicy?.getPointer(this), httpMethod?.getPointer(this), uri?.getPointer(this), headers?.getPointer(this), body?.getPointer(this), bodySize, forceRefresh, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb5ddb08u, 0x8bbfu, 0x449bu, 0xac21b02ddeb3b136uL)
    }
}

interface IXblIdpAuthManagerImpl {
    fun SetGamerAccount(msaAccountId: COpaquePointer?, xuid: COpaquePointer?): Int
    fun GetGamerAccount(msaAccountId: COpaquePointer?, xuid: COpaquePointer?): Int
    fun SetAppViewInitialized(appSid: COpaquePointer?, msaAccountId: COpaquePointer?): Int
    fun GetEnvironment(environment: COpaquePointer?): Int
    fun GetSandbox(sandbox: COpaquePointer?): Int
    fun GetTokenAndSignatureWithTokenResult(msaAccountId: COpaquePointer?, appSid: COpaquePointer?, msaTarget: COpaquePointer?, msaPolicy: COpaquePointer?, httpMethod: COpaquePointer?, uri: COpaquePointer?, headers: COpaquePointer?, body: COpaquePointer?, bodySize: UInt, forceRefresh: Int, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb5ddb08u, 0x8bbfu, 0x449bu, 0xac21b02ddeb3b136uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb5ddb08u, 0x8bbfu, 0x449bu, 0xac21b02ddeb3b136uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).SetGamerAccount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).GetGamerAccount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).SetAppViewInitialized(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).GetEnvironment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).GetSandbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt, a9: Int, a10: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManagerImpl).GetTokenAndSignatureWithTokenResult(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIXblIdpAuthManager2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: Int, a9: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), a7.toInt(), a8, address(a9))

open class IXblIdpAuthManager2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUserlessTokenAndSignatureWithTokenResult(appSid: CPointer<*>?, msaTarget: CPointer<*>?, msaPolicy: CPointer<*>?, httpMethod: CPointer<*>?, uri: CPointer<*>?, headers: CPointer<*>?, body: CPointer<*>?, bodySize: UInt, forceRefresh: Int, result: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthManager2_3(ptr, appSid, msaTarget, msaPolicy, httpMethod, uri, headers, body, bodySize, forceRefresh, result))
    fun GetUserlessTokenAndSignatureWithTokenResult(appSid: CValuesRef<*>?, msaTarget: CValuesRef<*>?, msaPolicy: CValuesRef<*>?, httpMethod: CValuesRef<*>?, uri: CValuesRef<*>?, headers: CValuesRef<*>?, body: CValuesRef<*>?, bodySize: UInt, forceRefresh: Int, result: CValuesRef<*>?): Int = memScoped { GetUserlessTokenAndSignatureWithTokenResult(appSid?.getPointer(this), msaTarget?.getPointer(this), msaPolicy?.getPointer(this), httpMethod?.getPointer(this), uri?.getPointer(this), headers?.getPointer(this), body?.getPointer(this), bodySize, forceRefresh, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf8c0950u, 0x8389u, 0x43ddu, 0x9a76a19728ec5dc5uL)
    }
}

interface IXblIdpAuthManager2Impl {
    fun GetUserlessTokenAndSignatureWithTokenResult(appSid: COpaquePointer?, msaTarget: COpaquePointer?, msaPolicy: COpaquePointer?, httpMethod: COpaquePointer?, uri: COpaquePointer?, headers: COpaquePointer?, body: COpaquePointer?, bodySize: UInt, forceRefresh: Int, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf8c0950u, 0x8389u, 0x43ddu, 0x9a76a19728ec5dc5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf8c0950u, 0x8389u, 0x43ddu, 0x9a76a19728ec5dc5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: Int, a9: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthManager2Impl).GetUserlessTokenAndSignatureWithTokenResult(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIXblIdpAuthTokenResult_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXblIdpAuthTokenResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_3(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun GetErrorCode(errorCode: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_4(ptr, errorCode))
    fun GetErrorCode(errorCode: CValuesRef<*>?): Int = memScoped { GetErrorCode(errorCode?.getPointer(this)) }
    fun GetToken(token: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_5(ptr, token))
    fun GetToken(token: CValuesRef<*>?): Int = memScoped { GetToken(token?.getPointer(this)) }
    fun GetSignature(signature: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_6(ptr, signature))
    fun GetSignature(signature: CValuesRef<*>?): Int = memScoped { GetSignature(signature?.getPointer(this)) }
    fun GetSandbox(sandbox: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_7(ptr, sandbox))
    fun GetSandbox(sandbox: CValuesRef<*>?): Int = memScoped { GetSandbox(sandbox?.getPointer(this)) }
    fun GetEnvironment(environment: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_8(ptr, environment))
    fun GetEnvironment(environment: CValuesRef<*>?): Int = memScoped { GetEnvironment(environment?.getPointer(this)) }
    fun GetMsaAccountId(msaAccountId: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_9(ptr, msaAccountId))
    fun GetMsaAccountId(msaAccountId: CValuesRef<*>?): Int = memScoped { GetMsaAccountId(msaAccountId?.getPointer(this)) }
    fun GetXuid(xuid: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_10(ptr, xuid))
    fun GetXuid(xuid: CValuesRef<*>?): Int = memScoped { GetXuid(xuid?.getPointer(this)) }
    fun GetGamertag(gamertag: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_11(ptr, gamertag))
    fun GetGamertag(gamertag: CValuesRef<*>?): Int = memScoped { GetGamertag(gamertag?.getPointer(this)) }
    fun GetAgeGroup(ageGroup: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_12(ptr, ageGroup))
    fun GetAgeGroup(ageGroup: CValuesRef<*>?): Int = memScoped { GetAgeGroup(ageGroup?.getPointer(this)) }
    fun GetPrivileges(privileges: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_13(ptr, privileges))
    fun GetPrivileges(privileges: CValuesRef<*>?): Int = memScoped { GetPrivileges(privileges?.getPointer(this)) }
    fun GetMsaTarget(msaTarget: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_14(ptr, msaTarget))
    fun GetMsaTarget(msaTarget: CValuesRef<*>?): Int = memScoped { GetMsaTarget(msaTarget?.getPointer(this)) }
    fun GetMsaPolicy(msaPolicy: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_15(ptr, msaPolicy))
    fun GetMsaPolicy(msaPolicy: CValuesRef<*>?): Int = memScoped { GetMsaPolicy(msaPolicy?.getPointer(this)) }
    fun GetMsaAppId(msaAppId: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_16(ptr, msaAppId))
    fun GetMsaAppId(msaAppId: CValuesRef<*>?): Int = memScoped { GetMsaAppId(msaAppId?.getPointer(this)) }
    fun GetRedirect(redirect: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_17(ptr, redirect))
    fun GetRedirect(redirect: CValuesRef<*>?): Int = memScoped { GetRedirect(redirect?.getPointer(this)) }
    fun GetMessage(message: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_18(ptr, message))
    fun GetMessage(message: CValuesRef<*>?): Int = memScoped { GetMessage(message?.getPointer(this)) }
    fun GetHelpId(helpId: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_19(ptr, helpId))
    fun GetHelpId(helpId: CValuesRef<*>?): Int = memScoped { GetHelpId(helpId?.getPointer(this)) }
    fun GetEnforcementBans(enforcementBans: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_20(ptr, enforcementBans))
    fun GetEnforcementBans(enforcementBans: CValuesRef<*>?): Int = memScoped { GetEnforcementBans(enforcementBans?.getPointer(this)) }
    fun GetRestrictions(restrictions: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_21(ptr, restrictions))
    fun GetRestrictions(restrictions: CValuesRef<*>?): Int = memScoped { GetRestrictions(restrictions?.getPointer(this)) }
    fun GetTitleRestrictions(titleRestrictions: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult_22(ptr, titleRestrictions))
    fun GetTitleRestrictions(titleRestrictions: CValuesRef<*>?): Int = memScoped { GetTitleRestrictions(titleRestrictions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ce0225u, 0xf267u, 0x4d68u, 0xb299b2762552dec1uL)
    }
}

interface IXblIdpAuthTokenResultImpl {
    fun GetStatus(status: COpaquePointer?): Int
    fun GetErrorCode(errorCode: COpaquePointer?): Int
    fun GetToken(token: COpaquePointer?): Int
    fun GetSignature(signature: COpaquePointer?): Int
    fun GetSandbox(sandbox: COpaquePointer?): Int
    fun GetEnvironment(environment: COpaquePointer?): Int
    fun GetMsaAccountId(msaAccountId: COpaquePointer?): Int
    fun GetXuid(xuid: COpaquePointer?): Int
    fun GetGamertag(gamertag: COpaquePointer?): Int
    fun GetAgeGroup(ageGroup: COpaquePointer?): Int
    fun GetPrivileges(privileges: COpaquePointer?): Int
    fun GetMsaTarget(msaTarget: COpaquePointer?): Int
    fun GetMsaPolicy(msaPolicy: COpaquePointer?): Int
    fun GetMsaAppId(msaAppId: COpaquePointer?): Int
    fun GetRedirect(redirect: COpaquePointer?): Int
    fun GetMessage(message: COpaquePointer?): Int
    fun GetHelpId(helpId: COpaquePointer?): Int
    fun GetEnforcementBans(enforcementBans: COpaquePointer?): Int
    fun GetRestrictions(restrictions: COpaquePointer?): Int
    fun GetTitleRestrictions(titleRestrictions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ce0225u, 0xf267u, 0x4d68u, 0xb299b2762552dec1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46ce0225u, 0xf267u, 0x4d68u, 0xb299b2762552dec1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetErrorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetSandbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetEnvironment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetMsaAccountId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetXuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetGamertag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetAgeGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetPrivileges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetMsaTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetMsaPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetMsaAppId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetRedirect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetHelpId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetEnforcementBans(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetRestrictions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResultImpl).GetTitleRestrictions(a0) } },
            ))
        }
    }
}

private fun abiIXblIdpAuthTokenResult2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXblIdpAuthTokenResult2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXblIdpAuthTokenResult2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetModernGamertag(value0: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult2_3(ptr, value0))
    fun GetModernGamertag(value0: CValuesRef<*>?): Int = memScoped { GetModernGamertag(value0?.getPointer(this)) }
    fun GetModernGamertagSuffix(value0: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult2_4(ptr, value0))
    fun GetModernGamertagSuffix(value0: CValuesRef<*>?): Int = memScoped { GetModernGamertagSuffix(value0?.getPointer(this)) }
    fun GetUniqueModernGamertag(value0: CPointer<*>?): Int = checkHresult(abiIXblIdpAuthTokenResult2_5(ptr, value0))
    fun GetUniqueModernGamertag(value0: CValuesRef<*>?): Int = memScoped { GetUniqueModernGamertag(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d760b0u, 0x60b9u, 0x412du, 0x994f26b2cd5f7812uL)
    }
}

interface IXblIdpAuthTokenResult2Impl {
    fun GetModernGamertag(value0: COpaquePointer?): Int
    fun GetModernGamertagSuffix(value0: COpaquePointer?): Int
    fun GetUniqueModernGamertag(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d760b0u, 0x60b9u, 0x412du, 0x994f26b2cd5f7812uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75d760b0u, 0x60b9u, 0x412du, 0x994f26b2cd5f7812uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResult2Impl).GetModernGamertag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResult2Impl).GetModernGamertagSuffix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXblIdpAuthTokenResult2Impl).GetUniqueModernGamertag(a0) } },
            ))
        }
    }
}

typealias KnownGamingPrivileges = Int

const val XPRIVILEGE_BROADCAST: Int = 190

const val XPRIVILEGE_VIEW_FRIENDS_LIST: Int = 197

const val XPRIVILEGE_GAME_DVR: Int = 198

const val XPRIVILEGE_SHARE_KINECT_CONTENT: Int = 199

const val XPRIVILEGE_MULTIPLAYER_PARTIES: Int = 203

const val XPRIVILEGE_COMMUNICATION_VOICE_INGAME: Int = 205

const val XPRIVILEGE_COMMUNICATION_VOICE_SKYPE: Int = 206

const val XPRIVILEGE_CLOUD_GAMING_MANAGE_SESSION: Int = 207

const val XPRIVILEGE_CLOUD_GAMING_JOIN_SESSION: Int = 208

const val XPRIVILEGE_CLOUD_SAVED_GAMES: Int = 209

const val XPRIVILEGE_SHARE_CONTENT: Int = 211

const val XPRIVILEGE_PREMIUM_CONTENT: Int = 214

const val XPRIVILEGE_SUBSCRIPTION_CONTENT: Int = 219

const val XPRIVILEGE_SOCIAL_NETWORK_SHARING: Int = 220

const val XPRIVILEGE_PREMIUM_VIDEO: Int = 224

const val XPRIVILEGE_VIDEO_COMMUNICATIONS: Int = 235

const val XPRIVILEGE_PURCHASE_CONTENT: Int = 245

const val XPRIVILEGE_USER_CREATED_CONTENT: Int = 247

const val XPRIVILEGE_PROFILE_VIEWING: Int = 249

const val XPRIVILEGE_COMMUNICATIONS: Int = 252

const val XPRIVILEGE_MULTIPLAYER_SESSIONS: Int = 254

const val XPRIVILEGE_ADD_FRIEND: Int = 255

typealias XBL_IDP_AUTH_TOKEN_STATUS = Int

const val XBL_IDP_AUTH_TOKEN_STATUS_SUCCESS: Int = 0

const val XBL_IDP_AUTH_TOKEN_STATUS_OFFLINE_SUCCESS: Int = 1

const val XBL_IDP_AUTH_TOKEN_STATUS_NO_ACCOUNT_SET: Int = 2

const val XBL_IDP_AUTH_TOKEN_STATUS_LOAD_MSA_ACCOUNT_FAILED: Int = 3

const val XBL_IDP_AUTH_TOKEN_STATUS_XBOX_VETO: Int = 4

const val XBL_IDP_AUTH_TOKEN_STATUS_MSA_INTERRUPT: Int = 5

const val XBL_IDP_AUTH_TOKEN_STATUS_OFFLINE_NO_CONSENT: Int = 6

const val XBL_IDP_AUTH_TOKEN_STATUS_VIEW_NOT_SET: Int = 7

const val XBL_IDP_AUTH_TOKEN_STATUS_UNKNOWN: Int = -1

val XblIdpAuthManager: CValue<GUID> get() = guidOf(0xce23534bu, 0x56d8u, 0x4978u, 0x86a27ee570640468uL)

val XblIdpAuthTokenResult: CValue<GUID> get() = guidOf(0x9f493441u, 0x744au, 0x410cu, 0xae2b9a22f7c7731fuL)

